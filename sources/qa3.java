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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class qa3 extends sec {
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

    @Override // sec
    public final CharSequence a0() {
        return ue6.M0(2131751603, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:18:0x09a4  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    @Override // sec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(hdc hdcVar, View view) {
        boolean z;
        int i;
        int i2;
        Long l;
        boolean z2;
        byte b = 3;
        byte b2 = 4;
        int i3 = 0;
        byte b3 = 1;
        switch (hdcVar.d) {
            case 1:
                z = true;
                getUserConfig().V = true;
                getUserConfig().u(false);
                getContactsController().l();
                if (hdcVar.a == 4) {
                    this.a.g3.O(z);
                    return;
                }
                return;
            case 2:
                getContactsController().A(0L, false);
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 3:
                getContactsController().K();
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 4:
                getMessagesController().A0();
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 5:
                vi7 messagesStorage = getMessagesStorage();
                messagesStorage.a.c(new kg7(messagesStorage, -1, b));
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 6:
                r11.a = !r11.a;
                a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", r11.a).commit();
                if (r11.a) {
                    zo8.q(a.s, new StringBuilder("app start time = "));
                    try {
                        zd4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                    } catch (Exception e) {
                        z = true;
                        zd4.g(e, true);
                    }
                }
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 7:
                wja.v0 = !wja.v0;
                SharedPreferences.Editor edit = fg7.e1().edit();
                edit.putBoolean("inappCamera", wja.v0);
                edit.apply();
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 8:
                vi7 messagesStorage2 = getMessagesStorage();
                messagesStorage2.a.c(new rg7(messagesStorage2, (byte) 13));
                dg2 e2 = dg2.e(this.currentAccount);
                e2.c = 0L;
                e2.d = 0L;
                e2.f().edit().clear().apply();
                getMessagesController().Y3.edit().remove("peerColors").remove("profilePeerColors").apply();
                DictationLid.b();
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 9:
                gqc.i(getParentActivity());
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 10:
                z = true;
                ((LaunchActivity) getParentActivity()).A(true);
                if (hdcVar.a == 4) {
                }
                break;
            case 11:
                z = true;
                wja.U = !wja.U;
                SharedPreferences.Editor edit2 = fg7.e1().edit();
                edit2.putBoolean("disableVoiceAudioEffects", wja.U);
                edit2.apply();
                if (hdcVar.a == 4) {
                }
                break;
            case 12:
                wja.f1 = null;
                wja.x();
                or7.e().k(or7.T4, new Object[0]);
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 13:
                Set set = getMessagesController().v3;
                set.add("VALIDATE_PHONE_NUMBER");
                set.add("VALIDATE_PASSWORD");
                getNotificationCenter().k(or7.s1, new Object[0]);
                z = true;
                if (hdcVar.a == 4) {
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
                if (hdcVar.a == 4) {
                }
                break;
            case 15:
                CookieManager cookieManager = CookieManager.getInstance();
                cookieManager.removeAllCookies(null);
                cookieManager.flush();
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 16:
                wja.J();
                Toast.makeText(getParentActivity(), ue6.M0(wja.F0 ? 2131751575 : 2131751576, null), 0).show();
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 17:
                wja.V = !wja.V;
                SharedPreferences.Editor edit3 = fg7.e1().edit();
                edit3.putBoolean("forceDisableTabletMode", wja.V);
                edit3.apply();
                Activity parentActivity = getParentActivity();
                if (parentActivity != null) {
                    Intent launchIntentForPackage = parentActivity.getPackageManager().getLaunchIntentForPackage(parentActivity.getPackageName());
                    parentActivity.finishAffinity();
                    parentActivity.startActivity(launchIntentForPackage);
                }
                System.exit(0);
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 18:
                z = true;
                tre.a((LaunchActivity) getParentActivity(), !wja.t1, true);
                if (hdcVar.a == 4) {
                }
                break;
            case 19:
                getMessagesController().a3(true);
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PHONE_NUMBER";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new na3(this, (byte) 0));
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 20:
                String str = "/sys/devices/system/cpu/cpu";
                int i4 = ConnectionsManager.CPU_COUNT;
                int memoryClass = ((ActivityManager) a.b.getSystemService("activity")).getMemoryClass();
                StringBuilder sb = new StringBuilder();
                int i5 = 0;
                long j = 0;
                long j2 = 0;
                long j3 = 0;
                long j4 = 0;
                long j5 = 0;
                long j6 = 0;
                long j7 = 0;
                long j8 = 0;
                while (i5 < i4) {
                    Long i1 = gl.i1(str + i5 + "/cpufreq/cpuinfo_min_freq");
                    Long i12 = gl.i1(str + i5 + "/cpufreq/cpuinfo_cur_freq");
                    Long i13 = gl.i1(str + i5 + "/cpufreq/cpuinfo_max_freq");
                    StringBuilder sb2 = new StringBuilder(str);
                    sb2.append(i5);
                    String str2 = str;
                    sb2.append("/cpu_capacity");
                    Long i14 = gl.i1(sb2.toString());
                    sb.append("#");
                    sb.append(i5);
                    sb.append(" ");
                    if (i1 != null) {
                        sb.append("min=");
                        i2 = i5;
                        l = i12;
                        sb.append(i1.longValue() / 1000);
                        sb.append(" ");
                        j2++;
                        j = (i1.longValue() / 1000) + j;
                    } else {
                        i2 = i5;
                        l = i12;
                    }
                    if (l != null) {
                        sb.append("cur=");
                        sb.append(l.longValue() / 1000);
                        sb.append(" ");
                        j4++;
                        j3 = (l.longValue() / 1000) + j3;
                    }
                    if (i13 != null) {
                        sb.append("max=");
                        sb.append(i13.longValue() / 1000);
                        sb.append(" ");
                        j6++;
                        j5 = (i13.longValue() / 1000) + j5;
                    }
                    if (i14 != null) {
                        sb.append("cpc=");
                        sb.append(i14);
                        sb.append(" ");
                        j8++;
                        j7 = i14.longValue() + j7;
                    }
                    sb.append("\n");
                    i5 = i2 + 1;
                    str = str2;
                }
                StringBuilder sb3 = new StringBuilder();
                sb3.append(Build.MANUFACTURER);
                sb3.append(", ");
                sb3.append(Build.MODEL);
                sb3.append(" (");
                sb3.append(Build.PRODUCT);
                sb3.append(", ");
                sb3.append(Build.DEVICE);
                sb3.append(")  (android ");
                int i6 = Build.VERSION.SDK_INT;
                sb3.append(i6);
                sb3.append(")\n");
                if (i6 >= 31) {
                    sb3.append("SoC: ");
                    sb3.append(Build.SOC_MANUFACTURER);
                    sb3.append(", ");
                    sb3.append(Build.SOC_MODEL);
                    sb3.append("\n");
                }
                String j1 = gl.j1("/sys/kernel/gpu/gpu_model");
                if (j1 != null) {
                    sb3.append("GPU: ");
                    sb3.append(j1);
                    Long i15 = gl.i1("/sys/kernel/gpu/gpu_min_clock");
                    Long i16 = gl.i1("/sys/kernel/gpu/gpu_mm_min_clock");
                    Long i17 = gl.i1("/sys/kernel/gpu/gpu_max_clock");
                    if (i15 != null) {
                        sb3.append(", min=");
                        long longValue = i15.longValue();
                        i = memoryClass;
                        sb3.append(longValue / 1000);
                    } else {
                        i = memoryClass;
                    }
                    if (i16 != null) {
                        sb3.append(", mmin=");
                        sb3.append(i16.longValue() / 1000);
                    }
                    if (i17 != null) {
                        sb3.append(", max=");
                        sb3.append(i17.longValue() / 1000);
                    }
                    sb3.append("\n");
                } else {
                    i = memoryClass;
                }
                ConfigurationInfo deviceConfigurationInfo = ((ActivityManager) a.b.getSystemService("activity")).getDeviceConfigurationInfo();
                sb3.append("GLES Version: ");
                sb3.append(deviceConfigurationInfo.getGlEsVersion());
                sb3.append("\nMemory: class=");
                sb3.append(gl.j0(i << 20, false, false));
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) a.b.getSystemService("activity")).getMemoryInfo(memoryInfo);
                sb3.append(", total=");
                sb3.append(gl.j0(memoryInfo.totalMem, false, false));
                sb3.append(", avail=");
                sb3.append(gl.j0(memoryInfo.availMem, false, false));
                sb3.append(", low?=");
                sb3.append(memoryInfo.lowMemory);
                sb3.append(" (threshold=");
                sb3.append(gl.j0(memoryInfo.threshold, false, false));
                sb3.append(")\nCurrent class: ");
                sb3.append(wja.w(wja.o()));
                sb3.append(", measured: ");
                sb3.append(wja.w(wja.u()));
                if (i6 >= 31) {
                    sb3.append(", suggest=");
                    sb3.append(Build.VERSION.MEDIA_PERFORMANCE_CLASS);
                }
                sb3.append("\n");
                sb3.append(i4);
                sb3.append(" CPUs");
                if (j2 > 0) {
                    sb3.append(", avgMinFreq=");
                    sb3.append(j / j2);
                }
                if (j4 > 0) {
                    sb3.append(", avgCurFreq=");
                    sb3.append(j3 / j4);
                }
                if (j6 > 0) {
                    sb3.append(", avgMaxFreq=");
                    sb3.append(j5 / j6);
                }
                if (j8 > 0) {
                    sb3.append(", avgCapacity=");
                    sb3.append(j7 / j8);
                }
                sb3.append("\n");
                sb3.append((CharSequence) sb);
                d0("video/avc", sb3);
                d0("video/hevc", sb3);
                d0("video/x-vnd.on2.vp8", sb3);
                d0("video/x-vnd.on2.vp9", sb3);
                showDialog(new pa3(this, getParentActivity(), sb3.toString()));
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 21:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                alertDialog$Builder.a.S = "Force performance class";
                int o = wja.o();
                int u = wja.u();
                alertDialog$Builder.e(new CharSequence[]{gl.T2((o == 2 ? "**HIGH**" : "HIGH").concat(u == 2 ? " (measured)" : "")), gl.T2((o == 1 ? "**AVERAGE**" : "AVERAGE").concat(u == 1 ? " (measured)" : "")), gl.T2((o == 0 ? "**LOW**" : "LOW").concat(u == 0 ? " (measured)" : ""))}, new oa3(u, (byte) 0));
                zo8.y(null, 2131752562, alertDialog$Builder, null);
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 22:
            case 28:
            case 40:
            default:
                return;
            case 23:
                boolean g0 = it3.g0(getParentActivity());
                fg7.e1().edit().putBoolean("dual_available", !g0).apply();
                try {
                    Toast.makeText(getParentActivity(), ue6.M0(!g0 ? 2131751590 : 2131751592, null), 0).show();
                } catch (Exception unused2) {
                }
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 24:
                wja.M();
                while (i3 < getParentLayout().getFragmentStack().size()) {
                    ((e) getParentLayout().getFragmentStack().get(i3)).clearSheets();
                    i3++;
                }
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 25:
                wja.L();
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 26:
                wja.K();
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 27:
                getMediaDataController().H0(false, true, null);
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 29:
                fp0.a();
                er0.b();
                xp0.a();
                mha.c();
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case or7.S /* 30 */:
                a50.a();
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 31:
                wja.O();
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 32:
                wja.I();
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 33:
                wja.N0 = !wja.N0;
                SharedPreferences.Editor edit4 = fg7.e1().edit();
                edit4.putBoolean("debugVideoQualities", wja.N0);
                edit4.apply();
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 34:
                wja.R0 = !wja.R0;
                gl.a = null;
                SharedPreferences.Editor edit5 = fg7.e1().edit();
                edit5.putBoolean("useSystemBoldFont", wja.R0);
                edit5.apply();
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 35:
                fg7.s1(this.currentAccount).a3(true);
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 36:
                wja.m = !wja.m;
                SharedPreferences.Editor edit6 = fg7.e1().edit();
                edit6.putBoolean("forceForumTabs", wja.m);
                edit6.apply();
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 37:
                zd4.j();
                zd4.c(true);
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 38:
                wja.n = !wja.n;
                SharedPreferences.Editor edit7 = fg7.e1().edit();
                edit7.putBoolean("fastWallpaperDisabled", wja.n);
                edit7.apply();
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 39:
                wja.o = !wja.o;
                SharedPreferences.Editor edit8 = fg7.e1().edit();
                edit8.putBoolean("frameMetricsEnabled", wja.o);
                edit8.apply();
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity != null) {
                    launchActivity.C();
                }
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 41:
                SharedPreferences.Editor edit9 = a.b.getSharedPreferences("mainconfig", 0).edit();
                boolean z3 = !wja.c1;
                wja.c1 = z3;
                edit9.putBoolean("debugViewMetrics", z3).apply();
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 42:
                lnd.a.b();
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 43:
                while (i3 < 4) {
                    if (dgc.h(i3).o()) {
                        vi7 a0 = vi7.a0(i3);
                        a0.a.c(new rg7(a0, b2));
                    }
                    i3++;
                }
                p31.b0(this).Q(R.raw.done, 36, "Widget heights cleared").j();
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 44:
                wja.G0 = !wja.G0;
                fg7.e1().edit().putBoolean("widgetStaticLayers", wja.G0).apply();
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 45:
                wja.C(false);
                rw6.i(rw6.i(rw6.i(rw6.i(rw6.i(rw6.i(rw6.i(rw6.i(rw6.i(rw6.i(fg7.e1().edit().remove("archivehint").remove("proximityhint").remove("archivehint_l").remove("searchpostsnew"), "speedhint", "gifhint", "reminderhint", "soundHint"), "themehint", "bganimationhint", "filterhint", "n_0"), "storyprvhint", "storyhint", "storyhint2", "storydualhint"), "storysvddualhint", "stories_camera", "dualcam", "dualmatrix"), "dual_available", "archivehint", "askNotificationsAfter", "askNotificationsDuration"), "viewoncehint", "voicepausehint", "taptostorysoundhint", "nothanos"), "voiceoncehint", "savedhint", "savedsearchhint", "savedsearchtaghint"), "newppsms", "monetizationadshint", "seekSpeedHintShowed", "unsupport_video/av01"), "statusgiftpage", "multistorieshint", "trimvoicehint", "taptostoryhighlighthint"), "proxycheckstatusip", "callmiconstart", "showchattagsinfo", "language_showed2").remove("aihintshown").remove("savedmsgschatshint").remove("walletcardstickerhint").apply();
                jue.a();
                DictationLid.b();
                s4f.a(this.currentAccount);
                fg7.s1(this.currentAccount).Z3.edit().remove("featured_hidden").remove("emoji_featured_hidden").commit();
                fg7.f1().edit().remove("disable_sharing_learn").remove("askedAboutFSILockscreen").apply();
                wja.I = 0;
                wja.N = 0;
                wja.Q = false;
                wja.O = false;
                wja.P = false;
                wja.Y0 = 3;
                wja.Z0 = 3;
                wja.a1 = 3;
                wja.r1 = 3;
                wja.b0 = 2;
                wja.Q(2);
                wja.G(false);
                wja.F(false);
                wja.B(false);
                getNotificationCenter().k(or7.s1, new Object[0]);
                zi9.a0();
                kb8.e(this.currentAccount).a();
                SharedPreferences sharedPreferences = getMessagesController().Y3;
                SharedPreferences.Editor edit10 = sharedPreferences.edit();
                edit10.remove("boostingappearance").remove("bizbothint").remove("movecaptionhint");
                for (String str3 : sharedPreferences.getAll().keySet()) {
                    if (str3.contains("show_gift_for_") || str3.contains("bdayhint_") || str3.contains("bdayanim_") || str3.startsWith("ask_paid_message_") || str3.startsWith("topicssidetabs")) {
                        edit10.remove(str3);
                    }
                }
                edit10.apply();
                SharedPreferences.Editor edit11 = fg7.s1(this.currentAccount).X3.edit();
                for (String str4 : fg7.s1(this.currentAccount).X3.getAll().keySet()) {
                    if (str4.startsWith("dialog_bar_botver")) {
                        edit11.remove(str4);
                    }
                }
                edit11.apply();
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 46:
                wja.D0 = !wja.D0;
                SharedPreferences.Editor edit12 = fg7.e1().edit();
                edit12.putBoolean("compactMode", wja.D0);
                edit12.apply();
                etb.j(false, false);
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 47:
                String[] strArr = {"", CallAudioDevice.NAME_JAVA, CallAudioDevice.NAME_OPENSLES, CallAudioDevice.NAME_AUTO};
                String debugOverride = CallAudioDevice.getDebugOverride();
                int i7 = 0;
                while (true) {
                    if (i7 < 4) {
                        if (strArr[i7].equals(debugOverride)) {
                            i3 = i7;
                        } else {
                            i7++;
                        }
                    }
                }
                CallAudioDevice.setDebugOverride(strArr[(i3 + 1) % 4]);
                this.a.g3.O(true);
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 48:
                String[] strArr2 = {"", GroupCallEngine.NAME_REFERENCE, GroupCallEngine.NAME_CUSTOM};
                String debugOverride2 = GroupCallEngine.getDebugOverride();
                int i8 = 0;
                while (true) {
                    if (i8 < 3) {
                        if (strArr2[i8].equals(debugOverride2)) {
                            i3 = i8;
                        } else {
                            i8++;
                        }
                    }
                }
                GroupCallEngine.setDebugOverride(strArr2[(i3 + 1) % 3]);
                this.a.g3.O(true);
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 49:
                gl.d3(new rg7(vi7.a0(this.currentAccount), b3));
                p31.b0(this).Q(R.raw.info, 36, "Go back to the chat list: the hint stays for 15 seconds").j();
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
            case 50:
                tm0 tm0Var = lnd.l;
                synchronized (tm0Var) {
                    if (!tm0Var.c) {
                        SharedPreferences sharedPreferences2 = xga.a;
                        tm0Var.d = sharedPreferences2.contains("mtproto_rust_engine");
                        tm0Var.e = sharedPreferences2.getBoolean("mtproto_rust_engine", false);
                        tm0Var.c = true;
                    }
                    z2 = tm0Var.e;
                    boolean z4 = !z2;
                    tm0Var.e = z4;
                    tm0Var.d = true;
                    tm0Var.c = true;
                    xga.a.edit().putBoolean("mtproto_rust_engine", z4).apply();
                }
                p31.b0(this).Q(R.raw.info, 36, !z2 ? "Rust MTProto engine after a restart" : "tgnet sessions after a restart").j();
                z = true;
                if (hdcVar.a == 4) {
                }
                break;
        }
    }

    @Override // sec
    public final boolean c0(hdc hdcVar, View view) {
        return false;
    }

    @Override // sec, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.x1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ub9 getListViewForSimpleGlass() {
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
