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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kb3 extends q4f {
    public static void l0(String str, StringBuilder sb) {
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

    @Override // q4f, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // q4f
    public final CharSequence i0() {
        return ki6.M0(2131751569, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x098e  */
    @Override // q4f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j0(d3f d3fVar, View view) {
        boolean z;
        long j;
        Long l;
        long j2;
        int i = yv7.u1;
        int i2 = d3fVar.d;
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
                getUserConfig().Y = true;
                getUserConfig().u(false);
                getContactsController().l();
                if (d3fVar.a == 4) {
                    this.a.j3.O(z);
                    break;
                }
                break;
            case 2:
                getContactsController().A(0L, false);
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 3:
                getContactsController().K();
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 4:
                getMessagesController().B0();
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 5:
                xl7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new nj7(messagesStorage, -1, b2));
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 6:
                y21.a = !y21.a;
                a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", y21.a).commit();
                if (y21.a) {
                    vs8.r(a.s, new StringBuilder("app start time = "));
                    try {
                        tg4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                    } catch (Exception e) {
                        z = true;
                        tg4.g(e, true);
                    }
                }
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 7:
                fna.t0 = !fna.t0;
                SharedPreferences.Editor edit = gj7.g1().edit();
                edit.putBoolean("inappCamera", fna.t0);
                edit.apply();
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 8:
                xl7 messagesStorage2 = getMessagesStorage();
                messagesStorage2.a.b(new lj7(messagesStorage2, b));
                sg2 e2 = sg2.e(this.currentAccount);
                e2.c = 0L;
                e2.d = 0L;
                e2.f().edit().clear().apply();
                getMessagesController().d4.edit().remove("peerColors").remove("profilePeerColors").apply();
                DictationLid.b();
                cth.a();
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 9:
                yhf.i(getParentActivity());
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 10:
                z = true;
                ((LaunchActivity) getParentActivity()).A(true);
                if (d3fVar.a == 4) {
                }
                break;
            case 11:
                z = true;
                fna.T = !fna.T;
                SharedPreferences.Editor edit2 = gj7.g1().edit();
                edit2.putBoolean("disableVoiceAudioEffects", fna.T);
                edit2.apply();
                if (d3fVar.a == 4) {
                }
                break;
            case 12:
                fna.f1 = null;
                fna.z();
                yv7.e().k(yv7.Z4, new Object[0]);
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 13:
                Set set = getMessagesController().A3;
                set.add("VALIDATE_PHONE_NUMBER");
                set.add("VALIDATE_PASSWORD");
                getNotificationCenter().k(i, new Object[0]);
                z = true;
                if (d3fVar.a == 4) {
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
                if (d3fVar.a == 4) {
                }
                break;
            case 15:
                CookieManager cookieManager = CookieManager.getInstance();
                cookieManager.removeAllCookies(null);
                cookieManager.flush();
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 16:
                fna.L();
                Toast.makeText(getParentActivity(), ki6.M0(fna.F0 ? 2131751541 : 2131751542, null), 0).show();
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 17:
                fna.U = !fna.U;
                SharedPreferences.Editor edit3 = gj7.g1().edit();
                edit3.putBoolean("forceDisableTabletMode", fna.U);
                edit3.apply();
                Activity parentActivity = getParentActivity();
                if (parentActivity != null) {
                    Intent launchIntentForPackage = parentActivity.getPackageManager().getLaunchIntentForPackage(parentActivity.getPackageName());
                    parentActivity.finishAffinity();
                    parentActivity.startActivity(launchIntentForPackage);
                }
                System.exit(0);
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 18:
                dlh.a((LaunchActivity) getParentActivity(), !fna.t1, true);
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 19:
                getMessagesController().e3(true);
                tud tudVar = new tud();
                tudVar.suggestion = "VALIDATE_PHONE_NUMBER";
                tudVar.peer = new x5c();
                getConnectionsManager().sendRequest(tudVar, new hb3(this, (byte) 0));
                z = true;
                if (d3fVar.a == 4) {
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
                    Long l1 = nm.l1(sb2.toString());
                    Long l12 = nm.l1("/sys/devices/system/cpu/cpu" + i6 + "/cpufreq/cpuinfo_cur_freq");
                    Long l13 = nm.l1("/sys/devices/system/cpu/cpu" + i6 + "/cpufreq/cpuinfo_max_freq");
                    Long l14 = nm.l1("/sys/devices/system/cpu/cpu" + i6 + "/cpu_capacity");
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
                String m1 = nm.m1("/sys/kernel/gpu/gpu_model");
                if (m1 != null) {
                    sb3.append("GPU: ");
                    sb3.append(m1);
                    Long l15 = nm.l1("/sys/kernel/gpu/gpu_min_clock");
                    Long l16 = nm.l1("/sys/kernel/gpu/gpu_mm_min_clock");
                    Long l17 = nm.l1("/sys/kernel/gpu/gpu_max_clock");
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
                sb3.append(nm.j0(memoryClass << 20, false, false));
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) a.b.getSystemService("activity")).getMemoryInfo(memoryInfo);
                sb3.append(", total=");
                sb3.append(nm.j0(memoryInfo.totalMem, false, false));
                sb3.append(", avail=");
                sb3.append(nm.j0(memoryInfo.availMem, false, false));
                sb3.append(", low?=");
                sb3.append(memoryInfo.lowMemory);
                sb3.append(" (threshold=");
                sb3.append(nm.j0(memoryInfo.threshold, false, false));
                sb3.append(")\nCurrent class: ");
                sb3.append(fna.w(fna.o()));
                sb3.append(", measured: ");
                sb3.append(fna.w(fna.u()));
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
                l0("video/avc", sb3);
                l0("video/hevc", sb3);
                l0("video/x-vnd.on2.vp8", sb3);
                l0("video/x-vnd.on2.vp9", sb3);
                showDialog(new jb3(this, getParentActivity(), sb3.toString()));
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 21:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                alertDialog$Builder.a.V = "Force performance class";
                int o = fna.o();
                int u = fna.u();
                alertDialog$Builder.e(new CharSequence[]{nm.X2((o == 2 ? "**HIGH**" : "HIGH").concat(u == 2 ? " (measured)" : "")), nm.X2((o == 1 ? "**AVERAGE**" : "AVERAGE").concat(u == 1 ? " (measured)" : "")), nm.X2((o == 0 ? "**LOW**" : "LOW").concat(u == 0 ? " (measured)" : ""))}, new ib3(u, (byte) 0));
                vs8.z(null, 2131752532, alertDialog$Builder, null);
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 23:
                boolean g0 = pv3.g0(getParentActivity());
                gj7.g1().edit().putBoolean("dual_available", !g0).apply();
                try {
                    Toast.makeText(getParentActivity(), ki6.M0(!g0 ? 2131751556 : 2131751558, null), 0).show();
                } catch (Exception unused2) {
                }
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 24:
                fna.O();
                while (b3 < getParentLayout().getFragmentStack().size()) {
                    ((e) getParentLayout().getFragmentStack().get(b3)).clearSheets();
                    b3++;
                }
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 25:
                fna.N();
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 26:
                fna.M();
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 27:
                getMediaDataController().I0(false, true, null);
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 29:
                qq0.a();
                ps0.b();
                ir0.a();
                uka.c();
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case yv7.S /* 30 */:
                qqg.a();
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 32:
                fna.K();
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 33:
                fna.N0 = !fna.N0;
                SharedPreferences.Editor edit4 = gj7.g1().edit();
                edit4.putBoolean("debugVideoQualities", fna.N0);
                edit4.apply();
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 34:
                fna.R0 = !fna.R0;
                nm.a = null;
                SharedPreferences.Editor edit5 = gj7.g1().edit();
                edit5.putBoolean("useSystemBoldFont", fna.R0);
                edit5.apply();
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 35:
                gj7.w1(this.currentAccount).e3(true);
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 36:
                fna.m = !fna.m;
                SharedPreferences.Editor edit6 = gj7.g1().edit();
                edit6.putBoolean("forceForumTabs", fna.m);
                edit6.apply();
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 37:
                tg4.j();
                tg4.c(true);
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 39:
                fna.n = !fna.n;
                SharedPreferences.Editor edit7 = gj7.g1().edit();
                edit7.putBoolean("frameMetricsEnabled", fna.n);
                edit7.apply();
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity != null) {
                    launchActivity.C();
                }
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 41:
                SharedPreferences.Editor edit8 = a.b.getSharedPreferences("mainconfig", 0).edit();
                boolean z2 = !fna.c1;
                fna.c1 = z2;
                edit8.putBoolean("debugViewMetrics", z2).apply();
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 43:
                for (int i8 = 0; i8 < 4; i8++) {
                    if (b6f.h(i8).o()) {
                        xl7 b0 = xl7.b0(i8);
                        b0.a.b(new lj7(b0, b3));
                    }
                }
                u41.b0(this).Q(R.raw.done, 36, "Widget heights cleared").j();
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 44:
                fna.G0 = !fna.G0;
                gj7.g1().edit().putBoolean("widgetStaticLayers", fna.G0).apply();
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 45:
                fna.E(false);
                ss6.j(ss6.j(ss6.j(ss6.j(ss6.j(ss6.j(ss6.j(ss6.j(ss6.j(ss6.j(gj7.g1().edit().remove("archivehint").remove("proximityhint").remove("archivehint_l").remove("searchpostsnew"), "speedhint", "gifhint", "reminderhint", "soundHint"), "themehint", "bganimationhint", "filterhint", "n_0"), "storyprvhint", "storyhint", "storyhint2", "storydualhint"), "storysvddualhint", "stories_camera", "dualcam", "dualmatrix"), "dual_available", "archivehint", "askNotificationsAfter", "askNotificationsDuration"), "viewoncehint", "voicepausehint", "taptostorysoundhint", "nothanos"), "voiceoncehint", "savedhint", "savedsearchhint", "savedsearchtaghint"), "newppsms", "monetizationadshint", "seekSpeedHintShowed", "unsupport_video/av01"), "statusgiftpage", "multistorieshint", "trimvoicehint", "taptostoryhighlighthint"), "proxycheckstatusip", "callmiconstart", "showchattagsinfo", "language_showed2").remove("aihintshown").remove("savedmsgschatshint").remove("walletcardstickerhint").apply();
                hnh.a();
                DictationLid.b();
                cth.a();
                nxh.a(this.currentAccount);
                gj7.w1(this.currentAccount).e4.edit().remove("featured_hidden").remove("emoji_featured_hidden").commit();
                gj7.h1().edit().remove("disable_sharing_learn").remove("askedAboutFSILockscreen").apply();
                fna.H = 0;
                fna.M = 0;
                fna.P = false;
                fna.N = false;
                fna.O = false;
                fna.Y0 = 3;
                fna.Z0 = 3;
                fna.a1 = 3;
                fna.r1 = 3;
                fna.Z = 2;
                fna.R(2);
                fna.I(false);
                fna.H(false);
                fna.D(false);
                getNotificationCenter().k(i, new Object[0]);
                gm9.i0();
                nf8.e(this.currentAccount).a();
                SharedPreferences sharedPreferences = getMessagesController().d4;
                SharedPreferences.Editor edit9 = sharedPreferences.edit();
                edit9.remove("boostingappearance").remove("bizbothint").remove("movecaptionhint");
                for (String str : sharedPreferences.getAll().keySet()) {
                    if (str.contains("show_gift_for_") || str.contains("bdayhint_") || str.contains("bdayanim_") || str.startsWith("ask_paid_message_") || str.startsWith("topicssidetabs")) {
                        edit9.remove(str);
                    }
                }
                edit9.apply();
                SharedPreferences.Editor edit10 = gj7.w1(this.currentAccount).c4.edit();
                for (String str2 : gj7.w1(this.currentAccount).c4.getAll().keySet()) {
                    if (str2.startsWith("dialog_bar_botver")) {
                        edit10.remove(str2);
                    }
                }
                edit10.apply();
                z = true;
                if (d3fVar.a == 4) {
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
                if (d3fVar.a == 4) {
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
                if (d3fVar.a == 4) {
                }
                break;
            case 49:
                nm.h3(new lj7(xl7.b0(this.currentAccount), b2));
                u41.b0(this).Q(R.raw.info, 36, "Go back to the chat list: the hint stays for 15 seconds").j();
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case yv7.n0 /* 51 */:
                presentFragment(new px9(bundle, b3));
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case yv7.o0 /* 52 */:
                presentFragment(new px9(bundle, b4));
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case yv7.p0 /* 53 */:
                am5 am5Var = new am5();
                am5Var.e = true;
                presentFragment(am5Var);
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case yv7.r0 /* 55 */:
                ysa.m0(this, new sd((byte) 10));
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
            case 56:
            case yv7.t0 /* 57 */:
            case yv7.u0 /* 58 */:
                int i11 = i2 != 57 ? i2 == 58 ? 2 : 1 : 0;
                String str3 = i11 == 0 ? "Matched" : i11 == 2 ? "Number mismatch" : "SIM missing";
                eta n = eta.n(this.currentAccount);
                if (n.r()) {
                    Utilities.d.b(new kg4(n, new av1(this, str3, b), i11, b));
                } else {
                    u41.b0(this).Q(R.raw.info, 36, "This session is not the SIM binding primary: nothing is reported").j();
                }
                z = true;
                if (d3fVar.a == 4) {
                }
                break;
        }
    }

    @Override // q4f
    public final boolean k0(d3f d3fVar, View view) {
        return false;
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
