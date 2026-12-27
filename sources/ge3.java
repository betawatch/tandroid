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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ge3 extends mce {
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

    @Override // mce, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // mce
    public final void h0(ArrayList arrayList, kce kceVar) {
        arrayList.add(zae.v("Contacts and chats"));
        arrayList.add(zae.e(1, oo6.M0(2131751552, null)));
        arrayList.add(zae.e(2, oo6.M0(2131751546, null)));
        arrayList.add(zae.e(3, oo6.M0(2131751545, null)));
        arrayList.add(zae.e(4, oo6.M0(2131751544, null)));
        arrayList.add(zae.e(5, oo6.M0(2131751547, null)));
        arrayList.add(zae.E(null));
        arrayList.add(zae.v("Data"));
        arrayList.add(zae.e(8, oo6.M0(2131751566, null)));
        arrayList.add(zae.e(45, "Forget all hints"));
        arrayList.add(zae.e(35, "Reload app config"));
        boolean z = z31.a;
        arrayList.add(zae.e(29, "Clear Mini Apps Permissions and Files"));
        arrayList.add(zae.E(null));
        arrayList.add(zae.v("App"));
        a.t();
        a.m();
        arrayList.add(zae.e(10, oo6.M0(2131751567, null)));
        arrayList.add(zae.e(37, "Make Memory Dump"));
        arrayList.add(zae.E(null));
        arrayList.add(zae.v(oo6.M0(2131745039, null)));
        arrayList.add(zae.e(51, oo6.M0(2131745546, null)));
        arrayList.add(zae.e(52, oo6.M0(2131753872, null)));
        arrayList.add(zae.e(53, oo6.M0(2131748972, null)));
        arrayList.add(zae.E(null));
        arrayList.add(zae.v("Interface"));
        an.T1();
        if (Build.VERSION.SDK_INT >= 28) {
            zae i = zae.i(34, oo6.M0(2131751543, null));
            i.N(pwa.R0);
            arrayList.add(i);
        }
        zae i2 = zae.i(36, "Force Forum Tabs");
        i2.N(pwa.m);
        arrayList.add(i2);
        zae i3 = zae.i(39, "Frame metrics");
        i3.N(pwa.n);
        arrayList.add(i3);
        arrayList.add(zae.E(null));
        arrayList.add(zae.v("Camera and media"));
        zae i4 = zae.i(7, oo6.M0(2131751555, null));
        i4.N(pwa.t0);
        arrayList.add(i4);
        zae i5 = zae.i(23, oo6.M0(2131751557, null));
        i5.N(py3.g0(getParentActivity()));
        arrayList.add(i5);
        zae i6 = zae.i(24, "SurfaceView in stories");
        i6.N(pwa.W);
        arrayList.add(i6);
        zae i7 = zae.i(33, "Video qualities debug");
        i7.N(pwa.N0);
        arrayList.add(i7);
        arrayList.add(zae.E(null));
        arrayList.add(zae.v("Calls"));
        arrayList.add(zae.e(9, oo6.M0(2131751568, null)));
        arrayList.add(zae.E(null));
        arrayList.add(zae.v("WebView"));
        arrayList.add(zae.e(15, oo6.M0(2131751564, null)));
        zae i8 = zae.i(16, oo6.M0(2131751553, null));
        i8.N(pwa.F0);
        arrayList.add(i8);
        zae i9 = zae.i(32, "Adaptive browser colors");
        i9.N(pwa.q0);
        arrayList.add(i9);
        zae i10 = zae.i(26, "Invoice Payment");
        i10.N(pwa.Y);
        arrayList.add(i10);
        arrayList.add(zae.E(null));
    }

    @Override // mce
    public final CharSequence i0() {
        return oo6.M0(2131751569, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x098d  */
    @Override // mce
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j0(zae zaeVar, View view) {
        boolean z;
        long j;
        Long l;
        long j2;
        int i = q28.u1;
        int i2 = zaeVar.d;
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
                if (zaeVar.a == 4) {
                    this.a.j3.O(z);
                    break;
                }
                break;
            case 2:
                getContactsController().A(0L, false);
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 3:
                getContactsController().K();
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 4:
                getMessagesController().B0();
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 5:
                ms7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new dq7(messagesStorage, -1, b2));
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 6:
                z31.a = !z31.a;
                a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", z31.a).commit();
                if (z31.a) {
                    g09.r(a.s, new StringBuilder("app start time = "));
                    try {
                        lk4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                    } catch (Exception e) {
                        z = true;
                        lk4.g(e, true);
                    }
                }
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 7:
                pwa.t0 = !pwa.t0;
                SharedPreferences.Editor edit = wp7.g1().edit();
                edit.putBoolean("inappCamera", pwa.t0);
                edit.apply();
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 8:
                ms7 messagesStorage2 = getMessagesStorage();
                messagesStorage2.a.b(new iq7(messagesStorage2, b));
                ej2 e2 = ej2.e(this.currentAccount);
                e2.c = 0L;
                e2.d = 0L;
                e2.f().edit().clear().apply();
                getMessagesController().d4.edit().remove("peerColors").remove("profilePeerColors").apply();
                DictationLid.b();
                w0h.a();
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 9:
                wpe.i(getParentActivity());
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 10:
                z = true;
                ((LaunchActivity) getParentActivity()).A(true);
                if (zaeVar.a == 4) {
                }
                break;
            case 11:
                z = true;
                pwa.T = !pwa.T;
                SharedPreferences.Editor edit2 = wp7.g1().edit();
                edit2.putBoolean("disableVoiceAudioEffects", pwa.T);
                edit2.apply();
                if (zaeVar.a == 4) {
                }
                break;
            case 12:
                pwa.f1 = null;
                pwa.z();
                q28.e().k(q28.Z4, new Object[0]);
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 13:
                Set set = getMessagesController().A3;
                set.add("VALIDATE_PHONE_NUMBER");
                set.add("VALIDATE_PASSWORD");
                getNotificationCenter().k(i, new Object[0]);
                z = true;
                if (zaeVar.a == 4) {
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
                if (zaeVar.a == 4) {
                }
                break;
            case 15:
                CookieManager cookieManager = CookieManager.getInstance();
                cookieManager.removeAllCookies(null);
                cookieManager.flush();
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 16:
                pwa.L();
                Toast.makeText(getParentActivity(), oo6.M0(pwa.F0 ? 2131751541 : 2131751542, null), 0).show();
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 17:
                pwa.U = !pwa.U;
                SharedPreferences.Editor edit3 = wp7.g1().edit();
                edit3.putBoolean("forceDisableTabletMode", pwa.U);
                edit3.apply();
                Activity parentActivity = getParentActivity();
                if (parentActivity != null) {
                    Intent launchIntentForPackage = parentActivity.getPackageManager().getLaunchIntentForPackage(parentActivity.getPackageName());
                    parentActivity.finishAffinity();
                    parentActivity.startActivity(launchIntentForPackage);
                }
                System.exit(0);
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 18:
                btg.a((LaunchActivity) getParentActivity(), !pwa.t1, true);
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 19:
                getMessagesController().e3(true);
                i1d i1dVar = new i1d();
                i1dVar.suggestion = "VALIDATE_PHONE_NUMBER";
                i1dVar.peer = new TLRPC.TL_inputPeerEmpty();
                getConnectionsManager().sendRequest(i1dVar, new de3(this, (byte) 0));
                z = true;
                if (zaeVar.a == 4) {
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
                    Long l1 = an.l1(sb2.toString());
                    Long l12 = an.l1("/sys/devices/system/cpu/cpu" + i6 + "/cpufreq/cpuinfo_cur_freq");
                    Long l13 = an.l1("/sys/devices/system/cpu/cpu" + i6 + "/cpufreq/cpuinfo_max_freq");
                    Long l14 = an.l1("/sys/devices/system/cpu/cpu" + i6 + "/cpu_capacity");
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
                String m1 = an.m1("/sys/kernel/gpu/gpu_model");
                if (m1 != null) {
                    sb3.append("GPU: ");
                    sb3.append(m1);
                    Long l15 = an.l1("/sys/kernel/gpu/gpu_min_clock");
                    Long l16 = an.l1("/sys/kernel/gpu/gpu_mm_min_clock");
                    Long l17 = an.l1("/sys/kernel/gpu/gpu_max_clock");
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
                sb3.append(an.j0(memoryClass << 20, false, false));
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) a.b.getSystemService("activity")).getMemoryInfo(memoryInfo);
                sb3.append(", total=");
                sb3.append(an.j0(memoryInfo.totalMem, false, false));
                sb3.append(", avail=");
                sb3.append(an.j0(memoryInfo.availMem, false, false));
                sb3.append(", low?=");
                sb3.append(memoryInfo.lowMemory);
                sb3.append(" (threshold=");
                sb3.append(an.j0(memoryInfo.threshold, false, false));
                sb3.append(")\nCurrent class: ");
                sb3.append(pwa.w(pwa.o()));
                sb3.append(", measured: ");
                sb3.append(pwa.w(pwa.u()));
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
                showDialog(new fe3(this, getParentActivity(), sb3.toString()));
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 21:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                alertDialog$Builder.a.V = "Force performance class";
                int o = pwa.o();
                int u = pwa.u();
                alertDialog$Builder.e(new CharSequence[]{an.X2((o == 2 ? "**HIGH**" : "HIGH").concat(u == 2 ? " (measured)" : "")), an.X2((o == 1 ? "**AVERAGE**" : "AVERAGE").concat(u == 1 ? " (measured)" : "")), an.X2((o == 0 ? "**LOW**" : "LOW").concat(u == 0 ? " (measured)" : ""))}, new ee3(u, (byte) 0));
                g09.z(null, 2131752532, alertDialog$Builder, null);
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 23:
                boolean g0 = py3.g0(getParentActivity());
                wp7.g1().edit().putBoolean("dual_available", !g0).apply();
                try {
                    Toast.makeText(getParentActivity(), oo6.M0(!g0 ? 2131751556 : 2131751558, null), 0).show();
                } catch (Exception unused2) {
                }
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 24:
                pwa.O();
                for (int i8 = 0; i8 < getParentLayout().getFragmentStack().size(); i8++) {
                    ((e) getParentLayout().getFragmentStack().get(i8)).clearSheets();
                }
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 25:
                pwa.N();
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 26:
                pwa.M();
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 27:
                getMediaDataController().I0(false, true, null);
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 29:
                or0.a();
                nt0.b();
                gs0.a();
                eua.c();
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case q28.S /* 30 */:
                i70.a();
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 32:
                pwa.K();
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 33:
                pwa.N0 = !pwa.N0;
                SharedPreferences.Editor edit4 = wp7.g1().edit();
                edit4.putBoolean("debugVideoQualities", pwa.N0);
                edit4.apply();
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 34:
                pwa.R0 = !pwa.R0;
                an.a = null;
                SharedPreferences.Editor edit5 = wp7.g1().edit();
                edit5.putBoolean("useSystemBoldFont", pwa.R0);
                edit5.apply();
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 35:
                wp7.w1(this.currentAccount).e3(true);
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 36:
                pwa.m = !pwa.m;
                SharedPreferences.Editor edit6 = wp7.g1().edit();
                edit6.putBoolean("forceForumTabs", pwa.m);
                edit6.apply();
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 37:
                lk4.j();
                lk4.c(true);
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 39:
                pwa.n = !pwa.n;
                SharedPreferences.Editor edit7 = wp7.g1().edit();
                edit7.putBoolean("frameMetricsEnabled", pwa.n);
                edit7.apply();
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity != null) {
                    launchActivity.C();
                }
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 41:
                SharedPreferences.Editor edit8 = a.b.getSharedPreferences("mainconfig", 0).edit();
                boolean z2 = !pwa.c1;
                pwa.c1 = z2;
                edit8.putBoolean("debugViewMetrics", z2).apply();
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 43:
                while (true) {
                    byte b5 = 4;
                    if (b3 < 4) {
                        if (aee.h(b3).o()) {
                            ms7 b0 = ms7.b0(b3);
                            b0.a.b(new iq7(b0, b5));
                        }
                        b3++;
                    } else {
                        w51.b0(this).Q(R.raw.done, 36, "Widget heights cleared").j();
                        z = true;
                        if (zaeVar.a == 4) {
                        }
                    }
                }
                break;
            case 44:
                pwa.G0 = !pwa.G0;
                wp7.g1().edit().putBoolean("widgetStaticLayers", pwa.G0).apply();
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 45:
                pwa.E(false);
                cz6.i(cz6.i(cz6.i(cz6.i(cz6.i(cz6.i(cz6.i(cz6.i(cz6.i(cz6.i(wp7.g1().edit().remove("archivehint").remove("proximityhint").remove("archivehint_l").remove("searchpostsnew"), "speedhint", "gifhint", "reminderhint", "soundHint"), "themehint", "bganimationhint", "filterhint", "n_0"), "storyprvhint", "storyhint", "storyhint2", "storydualhint"), "storysvddualhint", "stories_camera", "dualcam", "dualmatrix"), "dual_available", "archivehint", "askNotificationsAfter", "askNotificationsDuration"), "viewoncehint", "voicepausehint", "taptostorysoundhint", "nothanos"), "voiceoncehint", "savedhint", "savedsearchhint", "savedsearchtaghint"), "newppsms", "monetizationadshint", "seekSpeedHintShowed", "unsupport_video/av01"), "statusgiftpage", "multistorieshint", "trimvoicehint", "taptostoryhighlighthint"), "proxycheckstatusip", "callmiconstart", "showchattagsinfo", "language_showed2").remove("aihintshown").remove("savedmsgschatshint").remove("walletcardstickerhint").apply();
                dvg.a();
                DictationLid.b();
                w0h.a();
                k5h.a(this.currentAccount);
                wp7.w1(this.currentAccount).e4.edit().remove("featured_hidden").remove("emoji_featured_hidden").commit();
                wp7.h1().edit().remove("disable_sharing_learn").remove("askedAboutFSILockscreen").apply();
                pwa.H = 0;
                pwa.M = 0;
                pwa.P = false;
                pwa.N = false;
                pwa.O = false;
                pwa.Y0 = 3;
                pwa.Z0 = 3;
                pwa.a1 = 3;
                pwa.r1 = 3;
                pwa.Z = 2;
                pwa.R(2);
                pwa.I(false);
                pwa.H(false);
                pwa.D(false);
                getNotificationCenter().k(i, new Object[0]);
                nu9.i0();
                rm8.e(this.currentAccount).a();
                SharedPreferences sharedPreferences = getMessagesController().d4;
                SharedPreferences.Editor edit9 = sharedPreferences.edit();
                edit9.remove("boostingappearance").remove("bizbothint").remove("movecaptionhint");
                for (String str : sharedPreferences.getAll().keySet()) {
                    if (str.contains("show_gift_for_") || str.contains("bdayhint_") || str.contains("bdayanim_") || str.startsWith("ask_paid_message_") || str.startsWith("topicssidetabs")) {
                        edit9.remove(str);
                    }
                }
                edit9.apply();
                SharedPreferences.Editor edit10 = wp7.w1(this.currentAccount).c4.edit();
                for (String str2 : wp7.w1(this.currentAccount).c4.getAll().keySet()) {
                    if (str2.startsWith("dialog_bar_botver")) {
                        edit10.remove(str2);
                    }
                }
                edit10.apply();
                z = true;
                if (zaeVar.a == 4) {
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
                if (zaeVar.a == 4) {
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
                if (zaeVar.a == 4) {
                }
                break;
            case 49:
                an.h3(new iq7(ms7.b0(this.currentAccount), b4));
                w51.b0(this).Q(R.raw.info, 36, "Go back to the chat list: the hint stays for 15 seconds").j();
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case q28.n0 /* 51 */:
                presentFragment(new z5a(bundle, b3));
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case q28.o0 /* 52 */:
                presentFragment(new z5a(bundle, b4));
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case q28.p0 /* 53 */:
                nr5 nr5Var = new nr5();
                nr5Var.e = true;
                presentFragment(nr5Var);
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case q28.r0 /* 55 */:
                x2b.m0(this, new wd((byte) 10));
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
            case 56:
            case q28.t0 /* 57 */:
            case q28.u0 /* 58 */:
                int i11 = i2 != 57 ? i2 == 58 ? 2 : 1 : 0;
                String str3 = i11 == 0 ? "Matched" : i11 == 2 ? "Number mismatch" : "SIM missing";
                d3b n = d3b.n(this.currentAccount);
                if (n.r()) {
                    Utilities.d.b(new bk4(n, new ow1(this, str3, b), i11, b));
                } else {
                    w51.b0(this).Q(R.raw.info, 36, "This session is not the SIM binding primary: nothing is reported").j();
                }
                z = true;
                if (zaeVar.a == 4) {
                }
                break;
        }
    }

    @Override // mce
    public final boolean k0(zae zaeVar, View view) {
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
