// default package

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ConfigurationInfo;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Set;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.messenger.voip.GroupCallEngine;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class kb3 extends nfc {
    public static void d0(String str, StringBuilder sb) {
        String[] supportedTypes;
        try {
            int codecCount = MediaCodecList.getCodecCount();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < codecCount; i++) {
                MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                if (codecInfoAt != null && (supportedTypes = codecInfoAt.getSupportedTypes()) != null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= supportedTypes.length) {
                            break;
                        } else if (supportedTypes[i2].equals(str)) {
                            (codecInfoAt.isEncoder() ? arrayList2 : arrayList).add(Integer.valueOf(i));
                        } else {
                            i2++;
                        }
                    }
                }
            }
            if (arrayList.isEmpty() && arrayList2.isEmpty()) {
                return;
            }
            sb.append("\n");
            sb.append(arrayList.size());
            sb.append("+");
            sb.append(arrayList2.size());
            sb.append(" ");
            sb.append(str.substring(6));
            sb.append(" codecs:\n");
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (i3 > 0) {
                    sb.append("\n");
                }
                MediaCodecInfo codecInfoAt2 = MediaCodecList.getCodecInfoAt(((Integer) arrayList.get(i3)).intValue());
                sb.append("{d} ");
                sb.append(codecInfoAt2.getName());
                sb.append(" (");
                if (Build.VERSION.SDK_INT >= 29) {
                    if (codecInfoAt2.isHardwareAccelerated()) {
                        sb.append("gpu");
                    }
                    if (codecInfoAt2.isSoftwareOnly()) {
                        sb.append("cpu");
                    }
                    if (codecInfoAt2.isVendor()) {
                        sb.append(", v");
                    }
                }
                MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt2.getCapabilitiesForType(str);
                sb.append("; mi=");
                sb.append(capabilitiesForType.getMaxSupportedInstances());
                sb.append(")");
            }
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (i4 > 0 || !arrayList.isEmpty()) {
                    sb.append("\n");
                }
                MediaCodecInfo codecInfoAt3 = MediaCodecList.getCodecInfoAt(((Integer) arrayList2.get(i4)).intValue());
                sb.append("{e} ");
                sb.append(codecInfoAt3.getName());
                sb.append(" (");
                if (Build.VERSION.SDK_INT >= 29) {
                    if (codecInfoAt3.isHardwareAccelerated()) {
                        sb.append("gpu");
                    }
                    if (codecInfoAt3.isSoftwareOnly()) {
                        sb.append("cpu");
                    }
                    if (codecInfoAt3.isVendor()) {
                        sb.append(", v");
                    }
                }
                MediaCodecInfo.CodecCapabilities capabilitiesForType2 = codecInfoAt3.getCapabilitiesForType(str);
                sb.append("; mi=");
                sb.append(capabilitiesForType2.getMaxSupportedInstances());
                sb.append(")");
            }
            sb.append("\n");
        } catch (Exception unused) {
        }
    }

    @Override // nfc
    public final CharSequence a0() {
        return qf6.M0(2131751603, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0968  */
    @Override // nfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(cec cecVar, View view) {
        boolean z;
        String str;
        byte b = 3;
        byte b2 = 4;
        int i = 0;
        byte b3 = 1;
        switch (cecVar.d) {
            case 1:
                z = true;
                getUserConfig().V = true;
                getUserConfig().u(false);
                getContactsController().l();
                if (cecVar.a == 4) {
                    this.a.g3.O(z);
                    return;
                }
                return;
            case 2:
                getContactsController().A(0L, false);
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 3:
                getContactsController().K();
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 4:
                getMessagesController().A0();
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 5:
                pj7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new fh7(messagesStorage, -1, b));
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 6:
                e21.a = !e21.a;
                a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", e21.a).commit();
                if (e21.a) {
                    op8.q(a.s, new StringBuilder("app start time = "));
                    try {
                        ve4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                    } catch (Exception e) {
                        z = true;
                        ve4.g(e, true);
                    }
                }
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 7:
                mka.u0 = !mka.u0;
                SharedPreferences.Editor edit = ah7.e1().edit();
                edit.putBoolean("inappCamera", mka.u0);
                edit.apply();
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 8:
                pj7 messagesStorage2 = getMessagesStorage();
                messagesStorage2.a.b(new mh7(messagesStorage2, (byte) 14));
                rg2 e2 = rg2.e(this.currentAccount);
                e2.c = 0L;
                e2.d = 0L;
                e2.f().edit().clear().apply();
                getMessagesController().a4.edit().remove("peerColors").remove("profilePeerColors").apply();
                DictationLid.b();
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 9:
                brc.i(getParentActivity());
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 10:
                z = true;
                ((LaunchActivity) getParentActivity()).A(true);
                if (cecVar.a == 4) {
                }
                break;
            case 11:
                z = true;
                mka.T = !mka.T;
                SharedPreferences.Editor edit2 = ah7.e1().edit();
                edit2.putBoolean("disableVoiceAudioEffects", mka.T);
                edit2.apply();
                if (cecVar.a == 4) {
                }
                break;
            case 12:
                mka.e1 = null;
                mka.x();
                es7.e().k(es7.T4, new Object[0]);
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 13:
                Set set = getMessagesController().x3;
                set.add("VALIDATE_PHONE_NUMBER");
                set.add("VALIDATE_PASSWORD");
                getNotificationCenter().k(es7.s1, new Object[0]);
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 14:
                a.b.deleteDatabase("webview.db");
                a.b.deleteDatabase("webviewCache.db");
                WebStorage.getInstance().deleteAllData();
                try {
                    WebView webView = new WebView(a.b);
                    webView.clearHistory();
                    webView.destroy();
                } catch (Exception unused) {
                }
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 15:
                CookieManager cookieManager = CookieManager.getInstance();
                cookieManager.removeAllCookies(null);
                cookieManager.flush();
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 16:
                mka.J();
                Toast.makeText(getParentActivity(), qf6.M0(mka.E0 ? 2131751575 : 2131751576, null), 0).show();
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 17:
                mka.U = !mka.U;
                SharedPreferences.Editor edit3 = ah7.e1().edit();
                edit3.putBoolean("forceDisableTabletMode", mka.U);
                edit3.apply();
                Activity parentActivity = getParentActivity();
                if (parentActivity != null) {
                    Intent launchIntentForPackage = parentActivity.getPackageManager().getLaunchIntentForPackage(parentActivity.getPackageName());
                    parentActivity.finishAffinity();
                    parentActivity.startActivity(launchIntentForPackage);
                }
                System.exit(0);
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 18:
                rse.a((LaunchActivity) getParentActivity(), !mka.s1, true);
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 19:
                getMessagesController().a3(true);
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PHONE_NUMBER";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new hb3(this, (byte) 0));
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 20:
                String str2 = "/sys/devices/system/cpu/cpu";
                int i2 = ConnectionsManager.CPU_COUNT;
                int memoryClass = ((ActivityManager) a.b.getSystemService("activity")).getMemoryClass();
                StringBuilder sb = new StringBuilder();
                int i3 = 0;
                long j = 0;
                long j2 = 0;
                long j3 = 0;
                long j4 = 0;
                long j5 = 0;
                long j6 = 0;
                long j7 = 0;
                long j8 = 0;
                while (i3 < i2) {
                    Long j1 = pl.j1(str2 + i3 + "/cpufreq/cpuinfo_min_freq");
                    Long j12 = pl.j1(str2 + i3 + "/cpufreq/cpuinfo_cur_freq");
                    Long j13 = pl.j1(str2 + i3 + "/cpufreq/cpuinfo_max_freq");
                    Long j14 = pl.j1(str2 + i3 + "/cpu_capacity");
                    sb.append("#");
                    sb.append(i3);
                    sb.append(" ");
                    if (j1 != null) {
                        sb.append("min=");
                        str = str2;
                        sb.append(j1.longValue() / 1000);
                        sb.append(" ");
                        j = (j1.longValue() / 1000) + j;
                        j2++;
                    } else {
                        str = str2;
                    }
                    if (j12 != null) {
                        sb.append("cur=");
                        sb.append(j12.longValue() / 1000);
                        sb.append(" ");
                        j3 = (j12.longValue() / 1000) + j3;
                        j4++;
                    }
                    if (j13 != null) {
                        sb.append("max=");
                        sb.append(j13.longValue() / 1000);
                        sb.append(" ");
                        j5 = (j13.longValue() / 1000) + j5;
                        j6++;
                    }
                    if (j14 != null) {
                        sb.append("cpc=");
                        sb.append(j14);
                        sb.append(" ");
                        j7 = j14.longValue() + j7;
                        j8++;
                    }
                    sb.append("\n");
                    i3++;
                    str2 = str;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(Build.MANUFACTURER);
                sb2.append(", ");
                sb2.append(Build.MODEL);
                sb2.append(" (");
                sb2.append(Build.PRODUCT);
                sb2.append(", ");
                sb2.append(Build.DEVICE);
                sb2.append(")  (android ");
                int i4 = Build.VERSION.SDK_INT;
                sb2.append(i4);
                sb2.append(")\n");
                if (i4 >= 31) {
                    sb2.append("SoC: ");
                    sb2.append(Build.SOC_MANUFACTURER);
                    sb2.append(", ");
                    sb2.append(Build.SOC_MODEL);
                    sb2.append("\n");
                }
                String k1 = pl.k1("/sys/kernel/gpu/gpu_model");
                if (k1 != null) {
                    sb2.append("GPU: ");
                    sb2.append(k1);
                    Long j15 = pl.j1("/sys/kernel/gpu/gpu_min_clock");
                    Long j16 = pl.j1("/sys/kernel/gpu/gpu_mm_min_clock");
                    Long j17 = pl.j1("/sys/kernel/gpu/gpu_max_clock");
                    if (j15 != null) {
                        sb2.append(", min=");
                        sb2.append(j15.longValue() / 1000);
                    }
                    if (j16 != null) {
                        sb2.append(", mmin=");
                        sb2.append(j16.longValue() / 1000);
                    }
                    if (j17 != null) {
                        sb2.append(", max=");
                        sb2.append(j17.longValue() / 1000);
                    }
                    sb2.append("\n");
                }
                ConfigurationInfo deviceConfigurationInfo = ((ActivityManager) a.b.getSystemService("activity")).getDeviceConfigurationInfo();
                sb2.append("GLES Version: ");
                sb2.append(deviceConfigurationInfo.getGlEsVersion());
                sb2.append("\nMemory: class=");
                sb2.append(pl.j0(memoryClass << 20, false, false));
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) a.b.getSystemService("activity")).getMemoryInfo(memoryInfo);
                sb2.append(", total=");
                sb2.append(pl.j0(memoryInfo.totalMem, false, false));
                sb2.append(", avail=");
                sb2.append(pl.j0(memoryInfo.availMem, false, false));
                sb2.append(", low?=");
                sb2.append(memoryInfo.lowMemory);
                sb2.append(" (threshold=");
                sb2.append(pl.j0(memoryInfo.threshold, false, false));
                sb2.append(")\nCurrent class: ");
                sb2.append(mka.w(mka.o()));
                sb2.append(", measured: ");
                sb2.append(mka.w(mka.u()));
                if (i4 >= 31) {
                    sb2.append(", suggest=");
                    sb2.append(Build.VERSION.MEDIA_PERFORMANCE_CLASS);
                }
                sb2.append("\n");
                sb2.append(i2);
                sb2.append(" CPUs");
                if (j2 > 0) {
                    sb2.append(", avgMinFreq=");
                    sb2.append(j / j2);
                }
                if (j4 > 0) {
                    sb2.append(", avgCurFreq=");
                    sb2.append(j3 / j4);
                }
                if (j6 > 0) {
                    sb2.append(", avgMaxFreq=");
                    sb2.append(j5 / j6);
                }
                if (j8 > 0) {
                    sb2.append(", avgCapacity=");
                    sb2.append(j7 / j8);
                }
                sb2.append("\n");
                sb2.append((CharSequence) sb);
                d0("video/avc", sb2);
                d0("video/hevc", sb2);
                d0("video/x-vnd.on2.vp8", sb2);
                d0("video/x-vnd.on2.vp9", sb2);
                showDialog(new jb3(this, getParentActivity(), sb2.toString()));
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 21:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                alertDialog$Builder.a.S = "Force performance class";
                int o = mka.o();
                int u = mka.u();
                alertDialog$Builder.e(new CharSequence[]{pl.U2((o == 2 ? "**HIGH**" : "HIGH").concat(u == 2 ? " (measured)" : "")), pl.U2((o == 1 ? "**AVERAGE**" : "AVERAGE").concat(u == 1 ? " (measured)" : "")), pl.U2((o == 0 ? "**LOW**" : "LOW").concat(u == 0 ? " (measured)" : ""))}, new ib3(u, (byte) 0));
                op8.y(null, 2131752562, alertDialog$Builder, null);
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 22:
            case 28:
            case 38:
            case 40:
            default:
                return;
            case 23:
                boolean g0 = du3.g0(getParentActivity());
                ah7.e1().edit().putBoolean("dual_available", !g0).apply();
                try {
                    Toast.makeText(getParentActivity(), qf6.M0(!g0 ? 2131751590 : 2131751592, null), 0).show();
                } catch (Exception unused2) {
                }
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 24:
                mka.M();
                while (i < getParentLayout().getFragmentStack().size()) {
                    ((e) getParentLayout().getFragmentStack().get(i)).clearSheets();
                    i++;
                }
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 25:
                mka.L();
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 26:
                mka.K();
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 27:
                getMediaDataController().H0(false, true, null);
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 29:
                sp0.a();
                rr0.b();
                kq0.a();
                bia.c();
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case es7.S /* 30 */:
                o50.a();
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 31:
                mka.O();
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 32:
                mka.I();
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 33:
                mka.M0 = !mka.M0;
                SharedPreferences.Editor edit4 = ah7.e1().edit();
                edit4.putBoolean("debugVideoQualities", mka.M0);
                edit4.apply();
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 34:
                mka.Q0 = !mka.Q0;
                pl.a = null;
                SharedPreferences.Editor edit5 = ah7.e1().edit();
                edit5.putBoolean("useSystemBoldFont", mka.Q0);
                edit5.apply();
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 35:
                ah7.s1(this.currentAccount).a3(true);
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 36:
                mka.m = !mka.m;
                SharedPreferences.Editor edit6 = ah7.e1().edit();
                edit6.putBoolean("forceForumTabs", mka.m);
                edit6.apply();
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 37:
                ve4.j();
                ve4.c(true);
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 39:
                mka.n = !mka.n;
                SharedPreferences.Editor edit7 = ah7.e1().edit();
                edit7.putBoolean("frameMetricsEnabled", mka.n);
                edit7.apply();
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity != null) {
                    launchActivity.C();
                }
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 41:
                SharedPreferences.Editor edit8 = a.b.getSharedPreferences("mainconfig", 0).edit();
                boolean z2 = !mka.b1;
                mka.b1 = z2;
                edit8.putBoolean("debugViewMetrics", z2).apply();
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 42:
                gn0 gn0Var = kod.a;
                synchronized (gn0Var) {
                    if (!gn0Var.b) {
                        SharedPreferences sharedPreferences = mha.a;
                        gn0Var.c = sharedPreferences.contains("experimental_settings_allowed");
                        gn0Var.d = sharedPreferences.getBoolean("experimental_settings_allowed", true);
                        gn0Var.b = true;
                    }
                    boolean z3 = !gn0Var.d;
                    gn0Var.d = z3;
                    gn0Var.c = true;
                    gn0Var.b = true;
                    mha.a.edit().putBoolean("experimental_settings_allowed", z3).apply();
                }
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 43:
                while (i < 4) {
                    if (ygc.h(i).o()) {
                        pj7 a0 = pj7.a0(i);
                        a0.a.b(new mh7(a0, b2));
                    }
                    i++;
                }
                c41.b0(this).Q(R.raw.done, 36, "Widget heights cleared").j();
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 44:
                mka.F0 = !mka.F0;
                ah7.e1().edit().putBoolean("widgetStaticLayers", mka.F0).apply();
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 45:
                mka.C(false);
                x07.i(x07.i(x07.i(x07.i(x07.i(x07.i(x07.i(x07.i(x07.i(x07.i(ah7.e1().edit().remove("archivehint").remove("proximityhint").remove("archivehint_l").remove("searchpostsnew"), "speedhint", "gifhint", "reminderhint", "soundHint"), "themehint", "bganimationhint", "filterhint", "n_0"), "storyprvhint", "storyhint", "storyhint2", "storydualhint"), "storysvddualhint", "stories_camera", "dualcam", "dualmatrix"), "dual_available", "archivehint", "askNotificationsAfter", "askNotificationsDuration"), "viewoncehint", "voicepausehint", "taptostorysoundhint", "nothanos"), "voiceoncehint", "savedhint", "savedsearchhint", "savedsearchtaghint"), "newppsms", "monetizationadshint", "seekSpeedHintShowed", "unsupport_video/av01"), "statusgiftpage", "multistorieshint", "trimvoicehint", "taptostoryhighlighthint"), "proxycheckstatusip", "callmiconstart", "showchattagsinfo", "language_showed2").remove("aihintshown").remove("savedmsgschatshint").remove("walletcardstickerhint").apply();
                gve.a();
                DictationLid.b();
                p5f.a(this.currentAccount);
                ah7.s1(this.currentAccount).b4.edit().remove("featured_hidden").remove("emoji_featured_hidden").commit();
                ah7.f1().edit().remove("disable_sharing_learn").remove("askedAboutFSILockscreen").apply();
                mka.H = 0;
                mka.M = 0;
                mka.P = false;
                mka.N = false;
                mka.O = false;
                mka.X0 = 3;
                mka.Y0 = 3;
                mka.Z0 = 3;
                mka.q1 = 3;
                mka.a0 = 2;
                mka.Q(2);
                mka.G(false);
                mka.F(false);
                mka.B(false);
                getNotificationCenter().k(es7.s1, new Object[0]);
                pj9.a0();
                ac8.e(this.currentAccount).a();
                SharedPreferences sharedPreferences2 = getMessagesController().a4;
                SharedPreferences.Editor edit9 = sharedPreferences2.edit();
                edit9.remove("boostingappearance").remove("bizbothint").remove("movecaptionhint");
                for (String str3 : sharedPreferences2.getAll().keySet()) {
                    if (str3.contains("show_gift_for_") || str3.contains("bdayhint_") || str3.contains("bdayanim_") || str3.startsWith("ask_paid_message_") || str3.startsWith("topicssidetabs")) {
                        edit9.remove(str3);
                    }
                }
                edit9.apply();
                SharedPreferences.Editor edit10 = ah7.s1(this.currentAccount).Z3.edit();
                for (String str4 : ah7.s1(this.currentAccount).Z3.getAll().keySet()) {
                    if (str4.startsWith("dialog_bar_botver")) {
                        edit10.remove(str4);
                    }
                }
                edit10.apply();
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 46:
                mka.C0 = !mka.C0;
                SharedPreferences.Editor edit11 = ah7.e1().edit();
                edit11.putBoolean("compactMode", mka.C0);
                edit11.apply();
                wtb.j(false, false);
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 47:
                String[] strArr = {"", CallAudioDevice.NAME_JAVA, CallAudioDevice.NAME_OPENSLES, CallAudioDevice.NAME_AUTO};
                String debugOverride = CallAudioDevice.getDebugOverride();
                int i5 = 0;
                while (true) {
                    if (i5 < 4) {
                        if (strArr[i5].equals(debugOverride)) {
                            i = i5;
                        } else {
                            i5++;
                        }
                    }
                }
                CallAudioDevice.setDebugOverride(strArr[(i + 1) % 4]);
                this.a.g3.O(true);
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 48:
                String[] strArr2 = {"", GroupCallEngine.NAME_REFERENCE, GroupCallEngine.NAME_CUSTOM};
                String debugOverride2 = GroupCallEngine.getDebugOverride();
                int i6 = 0;
                while (true) {
                    if (i6 < 3) {
                        if (strArr2[i6].equals(debugOverride2)) {
                            i = i6;
                        } else {
                            i6++;
                        }
                    }
                }
                GroupCallEngine.setDebugOverride(strArr2[(i + 1) % 3]);
                this.a.g3.O(true);
                z = true;
                if (cecVar.a == 4) {
                }
                break;
            case 49:
                pl.e3(new mh7(pj7.a0(this.currentAccount), b3));
                c41.b0(this).Q(R.raw.info, 36, "Go back to the chat list: the hint stays for 15 seconds").j();
                z = true;
                if (cecVar.a == 4) {
                }
                break;
        }
    }

    @Override // nfc
    public final boolean c0(cec cecVar, View view) {
        return false;
    }

    @Override // nfc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mc9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        DictationLid.b();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
