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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class he3 extends yde {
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

    @Override // yde, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // yde
    public final void h0(ArrayList arrayList, wde wdeVar) {
        arrayList.add(lce.v("Contacts and chats"));
        arrayList.add(lce.e(1, qo6.M0(2131751552, null)));
        arrayList.add(lce.e(2, qo6.M0(2131751546, null)));
        arrayList.add(lce.e(3, qo6.M0(2131751545, null)));
        arrayList.add(lce.e(4, qo6.M0(2131751544, null)));
        arrayList.add(lce.e(5, qo6.M0(2131751547, null)));
        arrayList.add(lce.E(null));
        arrayList.add(lce.v("Data"));
        arrayList.add(lce.e(8, qo6.M0(2131751566, null)));
        arrayList.add(lce.e(45, "Forget all hints"));
        arrayList.add(lce.e(35, "Reload app config"));
        boolean z = a41.a;
        arrayList.add(lce.e(29, "Clear Mini Apps Permissions and Files"));
        arrayList.add(lce.E(null));
        arrayList.add(lce.v("App"));
        a.t();
        a.m();
        arrayList.add(lce.e(10, qo6.M0(2131751567, null)));
        arrayList.add(lce.e(37, "Make Memory Dump"));
        arrayList.add(lce.E(null));
        arrayList.add(lce.v(qo6.M0(2131745039, null)));
        arrayList.add(lce.e(51, qo6.M0(2131745546, null)));
        arrayList.add(lce.e(52, qo6.M0(2131753872, null)));
        arrayList.add(lce.e(53, qo6.M0(2131748972, null)));
        arrayList.add(lce.e(54, "Offline map"));
        arrayList.add(lce.E(null));
        arrayList.add(lce.v("Interface"));
        an.T1();
        if (Build.VERSION.SDK_INT >= 28) {
            lce i = lce.i(34, qo6.M0(2131751543, null));
            i.N(pxa.R0);
            arrayList.add(i);
        }
        lce i2 = lce.i(36, "Force Forum Tabs");
        i2.N(pxa.m);
        arrayList.add(i2);
        lce i3 = lce.i(39, "Frame metrics");
        i3.N(pxa.n);
        arrayList.add(i3);
        arrayList.add(lce.E(null));
        arrayList.add(lce.v("Camera and media"));
        lce i4 = lce.i(7, qo6.M0(2131751555, null));
        i4.N(pxa.t0);
        arrayList.add(i4);
        lce i5 = lce.i(23, qo6.M0(2131751557, null));
        i5.N(qy3.g0(getParentActivity()));
        arrayList.add(i5);
        lce i6 = lce.i(24, "SurfaceView in stories");
        i6.N(pxa.W);
        arrayList.add(i6);
        lce i7 = lce.i(33, "Video qualities debug");
        i7.N(pxa.N0);
        arrayList.add(i7);
        arrayList.add(lce.E(null));
        arrayList.add(lce.v("Calls"));
        arrayList.add(lce.e(9, qo6.M0(2131751568, null)));
        arrayList.add(lce.E(null));
        arrayList.add(lce.v("WebView"));
        arrayList.add(lce.e(15, qo6.M0(2131751564, null)));
        lce i8 = lce.i(16, qo6.M0(2131751553, null));
        i8.N(pxa.F0);
        arrayList.add(i8);
        lce i9 = lce.i(32, "Adaptive browser colors");
        i9.N(pxa.q0);
        arrayList.add(i9);
        lce i10 = lce.i(26, "Invoice Payment");
        i10.N(pxa.Y);
        arrayList.add(i10);
        arrayList.add(lce.E(null));
    }

    @Override // yde
    public final CharSequence i0() {
        return qo6.M0(2131751569, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0996  */
    @Override // yde
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j0(lce lceVar, View view) {
        boolean z;
        long j;
        Long l;
        long j2;
        int i = e38.u1;
        int i2 = lceVar.d;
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
                if (lceVar.a != 4) {
                    this.a.j3.O(z);
                    break;
                }
                break;
            case 2:
                getContactsController().A(0L, false);
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 3:
                getContactsController().K();
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 4:
                getMessagesController().B0();
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 5:
                at7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new rq7(messagesStorage, -1, b2));
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 6:
                a41.a = !a41.a;
                a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", a41.a).commit();
                if (a41.a) {
                    g19.r(a.s, new StringBuilder("app start time = "));
                    try {
                        mk4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                    } catch (Exception e) {
                        z = true;
                        mk4.g(e, true);
                    }
                }
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 7:
                pxa.t0 = !pxa.t0;
                SharedPreferences.Editor edit = kq7.g1().edit();
                edit.putBoolean("inappCamera", pxa.t0);
                edit.apply();
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 8:
                at7 messagesStorage2 = getMessagesStorage();
                messagesStorage2.a.b(new xq7(messagesStorage2, b));
                fj2 e2 = fj2.e(this.currentAccount);
                e2.c = 0L;
                e2.d = 0L;
                e2.f().edit().clear().apply();
                getMessagesController().d4.edit().remove("peerColors").remove("profilePeerColors").apply();
                DictationLid.b();
                k2h.a();
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 9:
                lre.i(getParentActivity());
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 10:
                z = true;
                ((LaunchActivity) getParentActivity()).A(true);
                if (lceVar.a != 4) {
                }
                break;
            case 11:
                z = true;
                pxa.T = !pxa.T;
                SharedPreferences.Editor edit2 = kq7.g1().edit();
                edit2.putBoolean("disableVoiceAudioEffects", pxa.T);
                edit2.apply();
                if (lceVar.a != 4) {
                }
                break;
            case 12:
                pxa.f1 = null;
                pxa.z();
                e38.e().k(e38.Z4, new Object[0]);
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 13:
                Set set = getMessagesController().A3;
                set.add("VALIDATE_PHONE_NUMBER");
                set.add("VALIDATE_PASSWORD");
                getNotificationCenter().k(i, new Object[0]);
                z = true;
                if (lceVar.a != 4) {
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
                if (lceVar.a != 4) {
                }
                break;
            case 15:
                CookieManager cookieManager = CookieManager.getInstance();
                cookieManager.removeAllCookies(null);
                cookieManager.flush();
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 16:
                pxa.L();
                Toast.makeText(getParentActivity(), qo6.M0(pxa.F0 ? 2131751541 : 2131751542, null), 0).show();
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 17:
                pxa.U = !pxa.U;
                SharedPreferences.Editor edit3 = kq7.g1().edit();
                edit3.putBoolean("forceDisableTabletMode", pxa.U);
                edit3.apply();
                Activity parentActivity = getParentActivity();
                if (parentActivity != null) {
                    Intent launchIntentForPackage = parentActivity.getPackageManager().getLaunchIntentForPackage(parentActivity.getPackageName());
                    parentActivity.finishAffinity();
                    parentActivity.startActivity(launchIntentForPackage);
                }
                System.exit(0);
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 18:
                nug.a((LaunchActivity) getParentActivity(), !pxa.t1, true);
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 19:
                getMessagesController().e3(true);
                q2d q2dVar = new q2d();
                q2dVar.suggestion = "VALIDATE_PHONE_NUMBER";
                q2dVar.peer = new TLRPC.TL_inputPeerEmpty();
                getConnectionsManager().sendRequest(q2dVar, new ee3(this, (byte) 0));
                z = true;
                if (lceVar.a != 4) {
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
                sb3.append(pxa.w(pxa.o()));
                sb3.append(", measured: ");
                sb3.append(pxa.w(pxa.u()));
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
                showDialog(new ge3(this, getParentActivity(), sb3.toString()));
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 21:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                alertDialog$Builder.a.V = "Force performance class";
                int o = pxa.o();
                int u = pxa.u();
                alertDialog$Builder.e(new CharSequence[]{an.X2((o == 2 ? "**HIGH**" : "HIGH").concat(u == 2 ? " (measured)" : "")), an.X2((o == 1 ? "**AVERAGE**" : "AVERAGE").concat(u == 1 ? " (measured)" : "")), an.X2((o == 0 ? "**LOW**" : "LOW").concat(u == 0 ? " (measured)" : ""))}, new fe3(u, (byte) 0));
                g19.z(null, 2131752532, alertDialog$Builder, null);
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 23:
                boolean g0 = qy3.g0(getParentActivity());
                kq7.g1().edit().putBoolean("dual_available", !g0).apply();
                try {
                    Toast.makeText(getParentActivity(), qo6.M0(!g0 ? 2131751556 : 2131751558, null), 0).show();
                } catch (Exception unused2) {
                }
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 24:
                pxa.O();
                for (int i8 = 0; i8 < getParentLayout().getFragmentStack().size(); i8++) {
                    ((e) getParentLayout().getFragmentStack().get(i8)).clearSheets();
                }
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 25:
                pxa.N();
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 26:
                pxa.M();
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 27:
                getMediaDataController().I0(false, true, null);
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 29:
                or0.a();
                nt0.b();
                gs0.a();
                eva.c();
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case e38.S /* 30 */:
                i70.a();
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 32:
                pxa.K();
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 33:
                pxa.N0 = !pxa.N0;
                SharedPreferences.Editor edit4 = kq7.g1().edit();
                edit4.putBoolean("debugVideoQualities", pxa.N0);
                edit4.apply();
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 34:
                pxa.R0 = !pxa.R0;
                an.a = null;
                SharedPreferences.Editor edit5 = kq7.g1().edit();
                edit5.putBoolean("useSystemBoldFont", pxa.R0);
                edit5.apply();
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 35:
                kq7.w1(this.currentAccount).e3(true);
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 36:
                pxa.m = !pxa.m;
                SharedPreferences.Editor edit6 = kq7.g1().edit();
                edit6.putBoolean("forceForumTabs", pxa.m);
                edit6.apply();
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 37:
                mk4.j();
                mk4.c(true);
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 39:
                pxa.n = !pxa.n;
                SharedPreferences.Editor edit7 = kq7.g1().edit();
                edit7.putBoolean("frameMetricsEnabled", pxa.n);
                edit7.apply();
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity != null) {
                    launchActivity.C();
                }
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 41:
                SharedPreferences.Editor edit8 = a.b.getSharedPreferences("mainconfig", 0).edit();
                boolean z2 = !pxa.c1;
                pxa.c1 = z2;
                edit8.putBoolean("debugViewMetrics", z2).apply();
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 43:
                while (true) {
                    byte b5 = 4;
                    if (b3 < 4) {
                        if (mfe.h(b3).o()) {
                            at7 b0 = at7.b0(b3);
                            b0.a.b(new xq7(b0, b5));
                        }
                        b3++;
                    } else {
                        x51.b0(this).Q(R.raw.done, 36, "Widget heights cleared").j();
                        z = true;
                        if (lceVar.a != 4) {
                        }
                    }
                }
                break;
            case 44:
                pxa.G0 = !pxa.G0;
                kq7.g1().edit().putBoolean("widgetStaticLayers", pxa.G0).apply();
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 45:
                pxa.E(false);
                qz6.i(qz6.i(qz6.i(qz6.i(qz6.i(qz6.i(qz6.i(qz6.i(qz6.i(qz6.i(kq7.g1().edit().remove("archivehint").remove("proximityhint").remove("archivehint_l").remove("searchpostsnew"), "speedhint", "gifhint", "reminderhint", "soundHint"), "themehint", "bganimationhint", "filterhint", "n_0"), "storyprvhint", "storyhint", "storyhint2", "storydualhint"), "storysvddualhint", "stories_camera", "dualcam", "dualmatrix"), "dual_available", "archivehint", "askNotificationsAfter", "askNotificationsDuration"), "viewoncehint", "voicepausehint", "taptostorysoundhint", "nothanos"), "voiceoncehint", "savedhint", "savedsearchhint", "savedsearchtaghint"), "newppsms", "monetizationadshint", "seekSpeedHintShowed", "unsupport_video/av01"), "statusgiftpage", "multistorieshint", "trimvoicehint", "taptostoryhighlighthint"), "proxycheckstatusip", "callmiconstart", "showchattagsinfo", "language_showed2").remove("aihintshown").remove("savedmsgschatshint").remove("walletcardstickerhint").apply();
                nwg.a();
                DictationLid.b();
                k2h.a();
                y6h.a(this.currentAccount);
                kq7.w1(this.currentAccount).e4.edit().remove("featured_hidden").remove("emoji_featured_hidden").commit();
                kq7.h1().edit().remove("disable_sharing_learn").remove("askedAboutFSILockscreen").apply();
                pxa.H = 0;
                pxa.M = 0;
                pxa.P = false;
                pxa.N = false;
                pxa.O = false;
                pxa.Y0 = 3;
                pxa.Z0 = 3;
                pxa.a1 = 3;
                pxa.r1 = 3;
                pxa.Z = 2;
                pxa.R(2);
                pxa.I(false);
                pxa.H(false);
                pxa.D(false);
                getNotificationCenter().k(i, new Object[0]);
                mv9.i0();
                rn8.e(this.currentAccount).a();
                SharedPreferences sharedPreferences = getMessagesController().d4;
                SharedPreferences.Editor edit9 = sharedPreferences.edit();
                edit9.remove("boostingappearance").remove("bizbothint").remove("movecaptionhint");
                for (String str : sharedPreferences.getAll().keySet()) {
                    if (str.contains("show_gift_for_") || str.contains("bdayhint_") || str.contains("bdayanim_") || str.startsWith("ask_paid_message_") || str.startsWith("topicssidetabs")) {
                        edit9.remove(str);
                    }
                }
                edit9.apply();
                SharedPreferences.Editor edit10 = kq7.w1(this.currentAccount).c4.edit();
                for (String str2 : kq7.w1(this.currentAccount).c4.getAll().keySet()) {
                    if (str2.startsWith("dialog_bar_botver")) {
                        edit10.remove(str2);
                    }
                }
                edit10.apply();
                z = true;
                if (lceVar.a != 4) {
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
                if (lceVar.a != 4) {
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
                if (lceVar.a != 4) {
                }
                break;
            case 49:
                an.h3(new xq7(at7.b0(this.currentAccount), b4));
                x51.b0(this).Q(R.raw.info, 36, "Go back to the chat list: the hint stays for 15 seconds").j();
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case e38.n0 /* 51 */:
                presentFragment(new z6a(bundle, b3));
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case e38.o0 /* 52 */:
                presentFragment(new z6a(bundle, b4));
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case e38.p0 /* 53 */:
                pr5 pr5Var = new pr5();
                pr5Var.e = true;
                presentFragment(pr5Var);
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case e38.q0 /* 54 */:
                presentFragment(new f78());
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case e38.r0 /* 55 */:
                w3b.m0(this, new wd((byte) 10));
                z = true;
                if (lceVar.a != 4) {
                }
                break;
            case 56:
            case e38.t0 /* 57 */:
            case e38.u0 /* 58 */:
                int i11 = i2 != 57 ? i2 == 58 ? 2 : 1 : 0;
                String str3 = i11 == 0 ? "Matched" : i11 == 2 ? "Number mismatch" : "SIM missing";
                c4b n = c4b.n(this.currentAccount);
                if (n.r()) {
                    Utilities.d.b(new ck4(n, new pw1(this, str3, b), i11, b));
                } else {
                    x51.b0(this).Q(R.raw.info, 36, "This session is not the SIM binding primary: nothing is reported").j();
                }
                z = true;
                if (lceVar.a != 4) {
                }
                break;
        }
    }

    @Override // yde
    public final boolean k0(lce lceVar, View view) {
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
