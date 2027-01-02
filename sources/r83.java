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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class r83 extends lgf {
    public static void j0(String str, StringBuilder sb) {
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

    @Override // lgf, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // lgf
    public final CharSequence g0() {
        return md6.M0(2131751569, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x099a  */
    @Override // lgf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h0(zef zefVar, View view) {
        boolean z;
        long j;
        Long l;
        long j2;
        int i = jq7.u1;
        int i2 = zefVar.d;
        byte b = 15;
        byte b2 = 3;
        Bundle bundle = null;
        byte b3 = 0;
        int i3 = 0;
        int i4 = 0;
        byte b4 = 1;
        switch (i2) {
            case 1:
                z = true;
                getUserConfig().Y = true;
                getUserConfig().u(false);
                getContactsController().l();
                if (zefVar.a != 4) {
                    this.a.j3.O(z);
                    break;
                }
                break;
            case 2:
                getContactsController().A(0L, false);
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 3:
                getContactsController().K();
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 4:
                getMessagesController().B0();
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 5:
                hg7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new xd7(messagesStorage, -1, (byte) 2));
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 6:
                i21.a = !i21.a;
                a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", i21.a).commit();
                if (i21.a) {
                    qm8.r(a.s, new StringBuilder("app start time = "));
                    try {
                        xc4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                    } catch (Exception e) {
                        z = true;
                        xc4.g(e, true);
                    }
                }
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 7:
                yda.t0 = !yda.t0;
                SharedPreferences.Editor edit = rd7.g1().edit();
                edit.putBoolean("inappCamera", yda.t0);
                edit.apply();
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 8:
                hg7 messagesStorage2 = getMessagesStorage();
                messagesStorage2.a.b(new de7(messagesStorage2, b));
                le2 e2 = le2.e(this.currentAccount);
                e2.c = 0L;
                e2.d = 0L;
                e2.f().edit().clear().apply();
                getMessagesController().d4.edit().remove("peerColors").remove("profilePeerColors").apply();
                DictationLid.b();
                k5i.a();
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 9:
                efi.i(getParentActivity());
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 10:
                z = true;
                ((LaunchActivity) getParentActivity()).A(true);
                if (zefVar.a != 4) {
                }
                break;
            case 11:
                z = true;
                yda.T = !yda.T;
                SharedPreferences.Editor edit2 = rd7.g1().edit();
                edit2.putBoolean("disableVoiceAudioEffects", yda.T);
                edit2.apply();
                if (zefVar.a != 4) {
                }
                break;
            case 12:
                yda.f1 = null;
                yda.z();
                jq7.e().k(jq7.Z4, new Object[0]);
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 13:
                Set set = getMessagesController().A3;
                set.add("VALIDATE_PHONE_NUMBER");
                set.add("VALIDATE_PASSWORD");
                getNotificationCenter().k(i, new Object[0]);
                z = true;
                if (zefVar.a != 4) {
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
                if (zefVar.a != 4) {
                }
                break;
            case 15:
                CookieManager cookieManager = CookieManager.getInstance();
                cookieManager.removeAllCookies(null);
                cookieManager.flush();
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 16:
                yda.L();
                Toast.makeText(getParentActivity(), md6.M0(yda.F0 ? 2131751541 : 2131751542, null), 0).show();
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 17:
                yda.U = !yda.U;
                SharedPreferences.Editor edit3 = rd7.g1().edit();
                edit3.putBoolean("forceDisableTabletMode", yda.U);
                edit3.apply();
                Activity parentActivity = getParentActivity();
                if (parentActivity != null) {
                    Intent launchIntentForPackage = parentActivity.getPackageManager().getLaunchIntentForPackage(parentActivity.getPackageName());
                    parentActivity.finishAffinity();
                    parentActivity.startActivity(launchIntentForPackage);
                }
                System.exit(0);
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 18:
                hxh.a((LaunchActivity) getParentActivity(), !yda.t1, true);
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 19:
                getMessagesController().c3(true);
                v6e v6eVar = new v6e();
                v6eVar.suggestion = "VALIDATE_PHONE_NUMBER";
                v6eVar.peer = new z2c();
                getConnectionsManager().sendRequest(v6eVar, new p83(this, (byte) 0));
                z = true;
                if (zefVar.a != 4) {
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
                    Long l1 = pm.l1(sb2.toString());
                    Long l12 = pm.l1("/sys/devices/system/cpu/cpu" + i6 + "/cpufreq/cpuinfo_cur_freq");
                    Long l13 = pm.l1("/sys/devices/system/cpu/cpu" + i6 + "/cpufreq/cpuinfo_max_freq");
                    Long l14 = pm.l1("/sys/devices/system/cpu/cpu" + i6 + "/cpu_capacity");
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
                String m1 = pm.m1("/sys/kernel/gpu/gpu_model");
                if (m1 != null) {
                    sb3.append("GPU: ");
                    sb3.append(m1);
                    Long l15 = pm.l1("/sys/kernel/gpu/gpu_min_clock");
                    Long l16 = pm.l1("/sys/kernel/gpu/gpu_mm_min_clock");
                    Long l17 = pm.l1("/sys/kernel/gpu/gpu_max_clock");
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
                sb3.append(pm.j0(memoryClass << 20, false, false));
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) a.b.getSystemService("activity")).getMemoryInfo(memoryInfo);
                sb3.append(", total=");
                sb3.append(pm.j0(memoryInfo.totalMem, false, false));
                sb3.append(", avail=");
                sb3.append(pm.j0(memoryInfo.availMem, false, false));
                sb3.append(", low?=");
                sb3.append(memoryInfo.lowMemory);
                sb3.append(" (threshold=");
                sb3.append(pm.j0(memoryInfo.threshold, false, false));
                sb3.append(")\nCurrent class: ");
                sb3.append(yda.w(yda.o()));
                sb3.append(", measured: ");
                sb3.append(yda.w(yda.u()));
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
                j0("video/avc", sb3);
                j0("video/hevc", sb3);
                j0("video/x-vnd.on2.vp8", sb3);
                j0("video/x-vnd.on2.vp9", sb3);
                showDialog(new v(this, getParentActivity(), sb3.toString(), (byte) 2));
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 21:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                alertDialog$Builder.a.V = "Force performance class";
                int o = yda.o();
                int u = yda.u();
                alertDialog$Builder.e(new CharSequence[]{pm.X2((o == 2 ? "**HIGH**" : "HIGH").concat(u == 2 ? " (measured)" : "")), pm.X2((o == 1 ? "**AVERAGE**" : "AVERAGE").concat(u == 1 ? " (measured)" : "")), pm.X2((o == 0 ? "**LOW**" : "LOW").concat(u == 0 ? " (measured)" : ""))}, new q83(u, (byte) 0));
                qm8.z(null, 2131752532, alertDialog$Builder, null);
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 23:
                boolean g0 = qs3.g0(getParentActivity());
                rd7.g1().edit().putBoolean("dual_available", !g0).apply();
                try {
                    Toast.makeText(getParentActivity(), md6.M0(!g0 ? 2131751556 : 2131751558, null), 0).show();
                } catch (Exception unused2) {
                }
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 24:
                yda.O();
                for (int i8 = 0; i8 < getParentLayout().getFragmentStack().size(); i8++) {
                    ((e) getParentLayout().getFragmentStack().get(i8)).clearSheets();
                }
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 25:
                yda.N();
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 26:
                yda.M();
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 27:
                getMediaDataController().I0(false, true, null);
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 29:
                fq0.a();
                ds0.b();
                xq0.a();
                tai.c();
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case jq7.S /* 30 */:
                s1h.a();
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 32:
                yda.K();
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 33:
                yda.N0 = !yda.N0;
                SharedPreferences.Editor edit4 = rd7.g1().edit();
                edit4.putBoolean("debugVideoQualities", yda.N0);
                edit4.apply();
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 34:
                yda.R0 = !yda.R0;
                pm.a = null;
                SharedPreferences.Editor edit5 = rd7.g1().edit();
                edit5.putBoolean("useSystemBoldFont", yda.R0);
                edit5.apply();
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 35:
                rd7.w1(this.currentAccount).c3(true);
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 36:
                yda.m = !yda.m;
                SharedPreferences.Editor edit6 = rd7.g1().edit();
                edit6.putBoolean("forceForumTabs", yda.m);
                edit6.apply();
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 37:
                xc4.j();
                xc4.c(true);
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 39:
                yda.n = !yda.n;
                SharedPreferences.Editor edit7 = rd7.g1().edit();
                edit7.putBoolean("frameMetricsEnabled", yda.n);
                edit7.apply();
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity != null) {
                    launchActivity.C();
                }
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 41:
                SharedPreferences.Editor edit8 = a.b.getSharedPreferences("mainconfig", 0).edit();
                boolean z2 = !yda.c1;
                yda.c1 = z2;
                edit8.putBoolean("debugViewMetrics", z2).apply();
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 43:
                while (b3 < 4) {
                    if (yhf.h(b3).o()) {
                        hg7 c0 = hg7.c0(b3);
                        c0.a.b(new de7(c0, b2));
                    }
                    b3++;
                }
                d41.b0(this).Q(R.raw.done, 36, "Widget heights cleared").j();
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 44:
                yda.G0 = !yda.G0;
                rd7.g1().edit().putBoolean("widgetStaticLayers", yda.G0).apply();
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 45:
                yda.E(false);
                tm6.l(tm6.l(tm6.l(tm6.l(tm6.l(tm6.l(tm6.l(tm6.l(tm6.l(tm6.l(rd7.g1().edit().remove("archivehint").remove("proximityhint").remove("archivehint_l").remove("searchpostsnew"), "speedhint", "gifhint", "reminderhint", "soundHint"), "themehint", "bganimationhint", "filterhint", "n_0"), "storyprvhint", "storyhint", "storyhint2", "storydualhint"), "storysvddualhint", "stories_camera", "dualcam", "dualmatrix"), "dual_available", "archivehint", "askNotificationsAfter", "askNotificationsDuration"), "viewoncehint", "voicepausehint", "taptostorysoundhint", "nothanos"), "voiceoncehint", "savedhint", "savedsearchhint", "savedsearchtaghint"), "newppsms", "monetizationadshint", "seekSpeedHintShowed", "unsupport_video/av01"), "statusgiftpage", "multistorieshint", "trimvoicehint", "taptostoryhighlighthint"), "proxycheckstatusip", "callmiconstart", "showchattagsinfo", "language_showed2").remove("aihintshown").remove("savedmsgschatshint").remove("walletcardstickerhint").apply();
                ezh.a();
                DictationLid.b();
                k5i.a();
                xai.a(this.currentAccount);
                rd7.w1(this.currentAccount).e4.edit().remove("featured_hidden").remove("emoji_featured_hidden").commit();
                rd7.h1().edit().remove("disable_sharing_learn").remove("askedAboutFSILockscreen").apply();
                yda.H = 0;
                yda.M = 0;
                yda.P = false;
                yda.N = false;
                yda.O = false;
                yda.Y0 = 3;
                yda.Z0 = 3;
                yda.a1 = 3;
                yda.r1 = 3;
                yda.Z = 2;
                yda.R(2);
                yda.I(false);
                yda.H(false);
                yda.D(false);
                getNotificationCenter().k(i, new Object[0]);
                re9.g0();
                r98.e(this.currentAccount).a();
                SharedPreferences sharedPreferences = getMessagesController().d4;
                SharedPreferences.Editor edit9 = sharedPreferences.edit();
                edit9.remove("boostingappearance").remove("bizbothint").remove("movecaptionhint");
                for (String str : sharedPreferences.getAll().keySet()) {
                    if (str.contains("show_gift_for_") || str.contains("bdayhint_") || str.contains("bdayanim_") || str.startsWith("ask_paid_message_") || str.startsWith("topicssidetabs")) {
                        edit9.remove(str);
                    }
                }
                edit9.apply();
                SharedPreferences.Editor edit10 = rd7.w1(this.currentAccount).c4.edit();
                for (String str2 : rd7.w1(this.currentAccount).c4.getAll().keySet()) {
                    if (str2.startsWith("dialog_bar_botver")) {
                        edit10.remove(str2);
                    }
                }
                edit10.apply();
                z = true;
                if (zefVar.a != 4) {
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
                this.a.j3.O(true);
                z = true;
                if (zefVar.a != 4) {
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
                this.a.j3.O(true);
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 49:
                pm.h3(new de7(hg7.c0(this.currentAccount), b4));
                d41.b0(this).Q(R.raw.info, 36, "Go back to the chat list: the hint stays for 15 seconds").j();
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case jq7.n0 /* 51 */:
                presentFragment(new cp9(bundle, b3));
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case jq7.o0 /* 52 */:
                presentFragment(new cp9(bundle, b4));
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case jq7.p0 /* 53 */:
                ch5 ch5Var = new ch5();
                ch5Var.e = true;
                presentFragment(ch5Var);
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case jq7.q0 /* 54 */:
                presentFragment(new iu7());
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case jq7.r0 /* 55 */:
                eja.k0(this, new ud((byte) 10));
                z = true;
                if (zefVar.a != 4) {
                }
                break;
            case 56:
            case jq7.t0 /* 57 */:
            case jq7.u0 /* 58 */:
                int i11 = i2 != 57 ? i2 == 58 ? 2 : 1 : 0;
                String str3 = i11 == 0 ? "Matched" : i11 == 2 ? "Number mismatch" : "SIM missing";
                lja n = lja.n(this.currentAccount);
                if (n.r()) {
                    Utilities.d.b(new oc4(n, new aw1(this, str3, (byte) 14), i11, b));
                } else {
                    d41.b0(this).Q(R.raw.info, 36, "This session is not the SIM binding primary: nothing is reported").j();
                }
                z = true;
                if (zefVar.a != 4) {
                }
                break;
        }
    }

    @Override // lgf
    public final boolean i0(zef zefVar, View view) {
        return false;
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
