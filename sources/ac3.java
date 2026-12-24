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
import android.os.Bundle;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Set;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.messenger.voip.GroupCallEngine;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_help_dismissSuggestion;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ac3 extends lmc {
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

    @Override // lmc
    public final CharSequence a0() {
        return wi6.M0(2131751602, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0998  */
    @Override // lmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(ykc ykcVar, View view) {
        boolean z;
        long j;
        Long l;
        long j2;
        int i = xw7.u1;
        int i2 = ykcVar.d;
        byte b = 15;
        byte b2 = 2;
        Bundle bundle = null;
        byte b3 = 0;
        int i3 = 0;
        int i4 = 0;
        byte b4 = 1;
        switch (i2) {
            case 1:
                z = true;
                getUserConfig().V = true;
                getUserConfig().u(false);
                getContactsController().l();
                if (ykcVar.a != 4) {
                    this.a.g3.O(z);
                    break;
                }
                break;
            case 2:
                getContactsController().A(0L, false);
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 3:
                getContactsController().K();
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 4:
                getMessagesController().A0();
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 5:
                en7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new wk7(messagesStorage, -1, b2));
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 6:
                l21.a = !l21.a;
                a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", l21.a).commit();
                if (l21.a) {
                    vu8.r(a.s, new StringBuilder("app start time = "));
                    try {
                        zf4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                    } catch (Exception e) {
                        z = true;
                        zf4.g(e, true);
                    }
                }
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 7:
                hqa.t0 = !hqa.t0;
                SharedPreferences.Editor edit = pk7.e1().edit();
                edit.putBoolean("inappCamera", hqa.t0);
                edit.apply();
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 8:
                en7 messagesStorage2 = getMessagesStorage();
                messagesStorage2.a.b(new bl7(messagesStorage2, b));
                hh2 e2 = hh2.e(this.currentAccount);
                e2.c = 0L;
                e2.d = 0L;
                e2.f().edit().clear().apply();
                getMessagesController().a4.edit().remove("peerColors").remove("profilePeerColors").apply();
                DictationLid.b();
                d9f.a();
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 9:
                syc.i(getParentActivity());
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 10:
                z = true;
                ((LaunchActivity) getParentActivity()).A(true);
                if (ykcVar.a != 4) {
                }
                break;
            case 11:
                z = true;
                hqa.T = !hqa.T;
                SharedPreferences.Editor edit2 = pk7.e1().edit();
                edit2.putBoolean("disableVoiceAudioEffects", hqa.T);
                edit2.apply();
                if (ykcVar.a != 4) {
                }
                break;
            case 12:
                hqa.g1 = null;
                hqa.z();
                xw7.e().k(xw7.Y4, new Object[0]);
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 13:
                Set set = getMessagesController().x3;
                set.add("VALIDATE_PHONE_NUMBER");
                set.add("VALIDATE_PASSWORD");
                getNotificationCenter().k(i, new Object[0]);
                z = true;
                if (ykcVar.a != 4) {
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
                if (ykcVar.a != 4) {
                }
                break;
            case 15:
                CookieManager cookieManager = CookieManager.getInstance();
                cookieManager.removeAllCookies(null);
                cookieManager.flush();
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 16:
                hqa.L();
                Toast.makeText(getParentActivity(), wi6.M0(hqa.G0 ? 2131751574 : 2131751575, null), 0).show();
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 17:
                hqa.U = !hqa.U;
                SharedPreferences.Editor edit3 = pk7.e1().edit();
                edit3.putBoolean("forceDisableTabletMode", hqa.U);
                edit3.apply();
                Activity parentActivity = getParentActivity();
                if (parentActivity != null) {
                    Intent launchIntentForPackage = parentActivity.getPackageManager().getLaunchIntentForPackage(parentActivity.getPackageName());
                    parentActivity.finishAffinity();
                    parentActivity.startActivity(launchIntentForPackage);
                }
                System.exit(0);
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 18:
                i0f.a((LaunchActivity) getParentActivity(), !hqa.u1, true);
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 19:
                getMessagesController().b3(true);
                TLMethod_help_dismissSuggestion tLMethod_help_dismissSuggestion = new TLMethod_help_dismissSuggestion();
                tLMethod_help_dismissSuggestion.suggestion = "VALIDATE_PHONE_NUMBER";
                tLMethod_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                getConnectionsManager().sendRequest(tLMethod_help_dismissSuggestion, new xb3(this, (byte) 0));
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 20:
                int i5 = ConnectionsManager.CPU_COUNT;
                int memoryClass = ((ActivityManager) a.b.getSystemService("activity")).getMemoryClass();
                StringBuilder sb = new StringBuilder();
                int i6 = 0;
                long j3 = 0;
                long j4 = 0;
                long j5 = 0;
                long j6 = 0;
                long j7 = 0;
                long j8 = 0;
                long j9 = 0;
                long j10 = 0;
                while (i6 < i5) {
                    StringBuilder sb2 = new StringBuilder("/sys/devices/system/cpu/cpu");
                    sb2.append(i6);
                    long j11 = j3;
                    sb2.append("/cpufreq/cpuinfo_min_freq");
                    Long l1 = bm.l1(sb2.toString());
                    Long l12 = bm.l1("/sys/devices/system/cpu/cpu" + i6 + "/cpufreq/cpuinfo_cur_freq");
                    Long l13 = bm.l1("/sys/devices/system/cpu/cpu" + i6 + "/cpufreq/cpuinfo_max_freq");
                    Long l14 = bm.l1("/sys/devices/system/cpu/cpu" + i6 + "/cpu_capacity");
                    sb.append("#");
                    sb.append(i6);
                    sb.append(" ");
                    if (l1 != null) {
                        sb.append("min=");
                        l = l12;
                        sb.append(l1.longValue() / 1000);
                        sb.append(" ");
                        j2 = (l1.longValue() / 1000) + j11;
                        j4++;
                    } else {
                        l = l12;
                        j2 = j11;
                    }
                    long j12 = j2;
                    if (l != null) {
                        sb.append("cur=");
                        sb.append(l.longValue() / 1000);
                        sb.append(" ");
                        j6++;
                        j5 = (l.longValue() / 1000) + j5;
                    }
                    if (l13 != null) {
                        sb.append("max=");
                        sb.append(l13.longValue() / 1000);
                        sb.append(" ");
                        j8++;
                        j7 = (l13.longValue() / 1000) + j7;
                    }
                    if (l14 != null) {
                        sb.append("cpc=");
                        sb.append(l14);
                        sb.append(" ");
                        j10++;
                        j9 = l14.longValue() + j9;
                    }
                    sb.append("\n");
                    i6++;
                    j3 = j12;
                }
                long j13 = j3;
                StringBuilder sb3 = new StringBuilder();
                sb3.append(Build.MANUFACTURER);
                sb3.append(", ");
                sb3.append(Build.MODEL);
                sb3.append(" (");
                sb3.append(Build.PRODUCT);
                sb3.append(", ");
                sb3.append(Build.DEVICE);
                sb3.append(")  (android ");
                int i7 = Build.VERSION.SDK_INT;
                sb3.append(i7);
                sb3.append(")\n");
                if (i7 >= 31) {
                    sb3.append("SoC: ");
                    sb3.append(Build.SOC_MANUFACTURER);
                    sb3.append(", ");
                    sb3.append(Build.SOC_MODEL);
                    sb3.append("\n");
                }
                String m1 = bm.m1("/sys/kernel/gpu/gpu_model");
                if (m1 != null) {
                    sb3.append("GPU: ");
                    sb3.append(m1);
                    Long l15 = bm.l1("/sys/kernel/gpu/gpu_min_clock");
                    Long l16 = bm.l1("/sys/kernel/gpu/gpu_mm_min_clock");
                    Long l17 = bm.l1("/sys/kernel/gpu/gpu_max_clock");
                    if (l15 != null) {
                        sb3.append(", min=");
                        j = j4;
                        sb3.append(l15.longValue() / 1000);
                    } else {
                        j = j4;
                    }
                    if (l16 != null) {
                        sb3.append(", mmin=");
                        sb3.append(l16.longValue() / 1000);
                    }
                    if (l17 != null) {
                        sb3.append(", max=");
                        sb3.append(l17.longValue() / 1000);
                    }
                    sb3.append("\n");
                } else {
                    j = j4;
                }
                ConfigurationInfo deviceConfigurationInfo = ((ActivityManager) a.b.getSystemService("activity")).getDeviceConfigurationInfo();
                sb3.append("GLES Version: ");
                sb3.append(deviceConfigurationInfo.getGlEsVersion());
                sb3.append("\nMemory: class=");
                sb3.append(bm.j0(memoryClass << 20, false, false));
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) a.b.getSystemService("activity")).getMemoryInfo(memoryInfo);
                sb3.append(", total=");
                sb3.append(bm.j0(memoryInfo.totalMem, false, false));
                sb3.append(", avail=");
                sb3.append(bm.j0(memoryInfo.availMem, false, false));
                sb3.append(", low?=");
                sb3.append(memoryInfo.lowMemory);
                sb3.append(" (threshold=");
                sb3.append(bm.j0(memoryInfo.threshold, false, false));
                sb3.append(")\nCurrent class: ");
                sb3.append(hqa.w(hqa.o()));
                sb3.append(", measured: ");
                sb3.append(hqa.w(hqa.u()));
                if (i7 >= 31) {
                    sb3.append(", suggest=");
                    sb3.append(Build.VERSION.MEDIA_PERFORMANCE_CLASS);
                }
                sb3.append("\n");
                sb3.append(i5);
                sb3.append(" CPUs");
                if (j > 0) {
                    sb3.append(", avgMinFreq=");
                    sb3.append(j13 / j);
                }
                if (j6 > 0) {
                    sb3.append(", avgCurFreq=");
                    sb3.append(j5 / j6);
                }
                if (j8 > 0) {
                    sb3.append(", avgMaxFreq=");
                    sb3.append(j7 / j8);
                }
                if (j10 > 0) {
                    sb3.append(", avgCapacity=");
                    sb3.append(j9 / j10);
                }
                sb3.append("\n");
                sb3.append((CharSequence) sb);
                d0("video/avc", sb3);
                d0("video/hevc", sb3);
                d0("video/x-vnd.on2.vp8", sb3);
                d0("video/x-vnd.on2.vp9", sb3);
                showDialog(new zb3(this, getParentActivity(), sb3.toString()));
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 21:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                alertDialog$Builder.a.S = "Force performance class";
                int o = hqa.o();
                int u = hqa.u();
                alertDialog$Builder.e(new CharSequence[]{bm.W2((o == 2 ? "**HIGH**" : "HIGH").concat(u == 2 ? " (measured)" : "")), bm.W2((o == 1 ? "**AVERAGE**" : "AVERAGE").concat(u == 1 ? " (measured)" : "")), bm.W2((o == 0 ? "**LOW**" : "LOW").concat(u == 0 ? " (measured)" : ""))}, new yb3(u, (byte) 0));
                vu8.z(null, 2131752564, alertDialog$Builder, null);
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 23:
                boolean g0 = cv3.g0(getParentActivity());
                pk7.e1().edit().putBoolean("dual_available", !g0).apply();
                try {
                    Toast.makeText(getParentActivity(), wi6.M0(!g0 ? 2131751589 : 2131751591, null), 0).show();
                } catch (Exception unused2) {
                }
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 24:
                hqa.O();
                for (int i8 = 0; i8 < getParentLayout().getFragmentStack().size(); i8++) {
                    ((e) getParentLayout().getFragmentStack().get(i8)).clearSheets();
                }
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 25:
                hqa.N();
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 26:
                hqa.M();
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 27:
                getMediaDataController().I0(false, true, null);
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 29:
                bq0.a();
                as0.b();
                tq0.a();
                wna.c();
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case xw7.S /* 30 */:
                z50.a();
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 32:
                hqa.K();
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 33:
                hqa.O0 = !hqa.O0;
                SharedPreferences.Editor edit4 = pk7.e1().edit();
                edit4.putBoolean("debugVideoQualities", hqa.O0);
                edit4.apply();
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 34:
                hqa.S0 = !hqa.S0;
                bm.a = null;
                SharedPreferences.Editor edit5 = pk7.e1().edit();
                edit5.putBoolean("useSystemBoldFont", hqa.S0);
                edit5.apply();
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 35:
                pk7.u1(this.currentAccount).b3(true);
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 36:
                hqa.m = !hqa.m;
                SharedPreferences.Editor edit6 = pk7.e1().edit();
                edit6.putBoolean("forceForumTabs", hqa.m);
                edit6.apply();
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 37:
                zf4.j();
                zf4.c(true);
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 39:
                hqa.n = !hqa.n;
                SharedPreferences.Editor edit7 = pk7.e1().edit();
                edit7.putBoolean("frameMetricsEnabled", hqa.n);
                edit7.apply();
                LaunchActivity launchActivity = LaunchActivity.L1;
                if (launchActivity != null) {
                    launchActivity.C();
                }
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 41:
                SharedPreferences.Editor edit8 = a.b.getSharedPreferences("mainconfig", 0).edit();
                boolean z2 = !hqa.d1;
                hqa.d1 = z2;
                edit8.putBoolean("debugViewMetrics", z2).apply();
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 43:
                while (true) {
                    byte b5 = 4;
                    if (b3 < 4) {
                        if (znc.h(b3).o()) {
                            en7 a0 = en7.a0(b3);
                            a0.a.b(new bl7(a0, b5));
                        }
                        b3++;
                    } else {
                        j41.b0(this).Q(R.raw.done, 36, "Widget heights cleared").j();
                        z = true;
                        if (ykcVar.a != 4) {
                        }
                    }
                }
                break;
            case 44:
                hqa.H0 = !hqa.H0;
                pk7.e1().edit().putBoolean("widgetStaticLayers", hqa.H0).apply();
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 45:
                hqa.E(false);
                j47.i(j47.i(j47.i(j47.i(j47.i(j47.i(j47.i(j47.i(j47.i(j47.i(pk7.e1().edit().remove("archivehint").remove("proximityhint").remove("archivehint_l").remove("searchpostsnew"), "speedhint", "gifhint", "reminderhint", "soundHint"), "themehint", "bganimationhint", "filterhint", "n_0"), "storyprvhint", "storyhint", "storyhint2", "storydualhint"), "storysvddualhint", "stories_camera", "dualcam", "dualmatrix"), "dual_available", "archivehint", "askNotificationsAfter", "askNotificationsDuration"), "viewoncehint", "voicepausehint", "taptostorysoundhint", "nothanos"), "voiceoncehint", "savedhint", "savedsearchhint", "savedsearchtaghint"), "newppsms", "monetizationadshint", "seekSpeedHintShowed", "unsupport_video/av01"), "statusgiftpage", "multistorieshint", "trimvoicehint", "taptostoryhighlighthint"), "proxycheckstatusip", "callmiconstart", "showchattagsinfo", "language_showed2").remove("aihintshown").remove("savedmsgschatshint").remove("walletcardstickerhint").apply();
                b3f.a();
                DictationLid.b();
                d9f.a();
                odf.a(this.currentAccount);
                pk7.u1(this.currentAccount).b4.edit().remove("featured_hidden").remove("emoji_featured_hidden").commit();
                pk7.f1().edit().remove("disable_sharing_learn").remove("askedAboutFSILockscreen").apply();
                hqa.H = 0;
                hqa.M = 0;
                hqa.P = false;
                hqa.N = false;
                hqa.O = false;
                hqa.Z0 = 3;
                hqa.a1 = 3;
                hqa.b1 = 3;
                hqa.s1 = 3;
                hqa.Z = 2;
                hqa.R(2);
                hqa.I(false);
                hqa.H(false);
                hqa.D(false);
                getNotificationCenter().k(i, new Object[0]);
                yo9.a0();
                hh8.e(this.currentAccount).a();
                SharedPreferences sharedPreferences = getMessagesController().a4;
                SharedPreferences.Editor edit9 = sharedPreferences.edit();
                edit9.remove("boostingappearance").remove("bizbothint").remove("movecaptionhint");
                for (String str : sharedPreferences.getAll().keySet()) {
                    if (str.contains("show_gift_for_") || str.contains("bdayhint_") || str.contains("bdayanim_") || str.startsWith("ask_paid_message_") || str.startsWith("topicssidetabs")) {
                        edit9.remove(str);
                    }
                }
                edit9.apply();
                SharedPreferences.Editor edit10 = pk7.u1(this.currentAccount).Z3.edit();
                for (String str2 : pk7.u1(this.currentAccount).Z3.getAll().keySet()) {
                    if (str2.startsWith("dialog_bar_botver")) {
                        edit10.remove(str2);
                    }
                }
                edit10.apply();
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 47:
                String[] strArr = {"", CallAudioDevice.NAME_JAVA, CallAudioDevice.NAME_OPENSLES, CallAudioDevice.NAME_AUTO};
                String debugOverride = CallAudioDevice.getDebugOverride();
                int i9 = 0;
                while (true) {
                    if (i9 < 4) {
                        if (strArr[i9].equals(debugOverride)) {
                            i4 = i9;
                        } else {
                            i9++;
                        }
                    }
                }
                CallAudioDevice.setDebugOverride(strArr[(i4 + 1) % 4]);
                this.a.g3.O(true);
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 48:
                String[] strArr2 = {"", GroupCallEngine.NAME_REFERENCE, GroupCallEngine.NAME_CUSTOM};
                String debugOverride2 = GroupCallEngine.getDebugOverride();
                int i10 = 0;
                while (true) {
                    if (i10 < 3) {
                        if (strArr2[i10].equals(debugOverride2)) {
                            i3 = i10;
                        } else {
                            i10++;
                        }
                    }
                }
                GroupCallEngine.setDebugOverride(strArr2[(i3 + 1) % 3]);
                this.a.g3.O(true);
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 49:
                bm.g3(new bl7(en7.a0(this.currentAccount), b4));
                j41.b0(this).Q(R.raw.info, 36, "Go back to the chat list: the hint stays for 15 seconds").j();
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case xw7.n0 /* 51 */:
                presentFragment(new f0a(bundle, b3));
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case xw7.o0 /* 52 */:
                presentFragment(new f0a(bundle, b4));
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case xw7.p0 /* 53 */:
                km5 km5Var = new km5();
                km5Var.e = true;
                presentFragment(km5Var);
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case xw7.q0 /* 54 */:
                presentFragment(new y08());
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case xw7.r0 /* 55 */:
                mwa.e0(this, new vc((byte) 10));
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
            case 56:
            case xw7.t0 /* 57 */:
            case xw7.u0 /* 58 */:
                int i11 = i2 != 57 ? i2 == 58 ? 2 : 1 : 0;
                String str3 = i11 == 0 ? "Matched" : i11 == 2 ? "Number mismatch" : "SIM missing";
                swa n = swa.n(this.currentAccount);
                if (n.r()) {
                    Utilities.d.b(new pf4(n, new nx1(this, str3, (byte) 14), i11, b));
                } else {
                    j41.b0(this).Q(R.raw.info, 36, "This session is not the SIM binding primary: nothing is reported").j();
                }
                z = true;
                if (ykcVar.a != 4) {
                }
                break;
        }
    }

    @Override // lmc
    public final boolean c0(ykc ykcVar, View view) {
        return false;
    }

    @Override // lmc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bi9 getListViewForSimpleGlass() {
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
