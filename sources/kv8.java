// default package

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ConfigurationInfo;
import android.graphics.RectF;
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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class kv8 implements hb9 {
    public int a = 0;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ProfileActivity c;

    public kv8(ProfileActivity profileActivity, Context context) {
        this.c = profileActivity;
        this.b = context;
    }

    public final void a(Context context, int i) {
        int i2;
        long j;
        Long l;
        int i3;
        long j2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9 = ws7.u1;
        if (i == 0) {
            this.c.getUserConfig().Y = true;
            this.c.getUserConfig().u(false);
            ProfileActivity profileActivity = this.c;
            RectF rectF = ProfileActivity.o7;
            profileActivity.getContactsController().l();
            return;
        }
        long j3 = 0;
        if (i == 1) {
            ProfileActivity profileActivity2 = this.c;
            RectF rectF2 = ProfileActivity.o7;
            profileActivity2.getContactsController().A(0L, false);
            return;
        }
        if (i == 2) {
            ProfileActivity profileActivity3 = this.c;
            RectF rectF3 = ProfileActivity.o7;
            profileActivity3.getContactsController().K();
            return;
        }
        if (i == 3) {
            this.c.getMessagesController().B0();
            return;
        }
        if (i == 4) {
            n21.a = !n21.a;
            a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", n21.a).commit();
            ProfileActivity profileActivity4 = this.c;
            RectF rectF4 = ProfileActivity.o7;
            profileActivity4.C4();
            this.c.d.f();
            if (n21.a) {
                qp8.r(a.s, new StringBuilder("app start time = "));
                try {
                    qe4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            }
            return;
        }
        if (i == 5) {
            oia.t0 = !oia.t0;
            SharedPreferences.Editor edit = gg7.g1().edit();
            edit.putBoolean("inappCamera", oia.t0);
            edit.apply();
            return;
        }
        if (i == 6) {
            wi7 messagesStorage = this.c.getMessagesStorage();
            messagesStorage.a.b(new sg7(messagesStorage, (byte) 15));
            DictationLid.b();
            y4i.a();
            oia.E(false);
            zo6.k(zo6.k(zo6.k(zo6.k(zo6.k(zo6.k(zo6.k(zo6.k(zo6.k(gg7.g1().edit().remove("archivehint").remove("proximityhint"), "archivehint_l", "searchpostsnew", "speedhint", "gifhint"), "reminderhint", "soundHint", "themehint", "bganimationhint"), "filterhint", "n_0", "storyprvhint", "storyhint"), "storyhint2", "storydualhint", "storysvddualhint", "stories_camera"), "dualcam", "dualmatrix", "dual_available", "archivehint"), "askNotificationsAfter", "askNotificationsDuration", "viewoncehint", "voicepausehint"), "taptostorysoundhint", "nothanos", "voiceoncehint", "savedhint"), "savedsearchhint", "savedsearchtaghint", "newppsms", "monetizationadshint"), "seekSpeedHintShowed", "unsupport_video/av01", "statusgiftpage", "multistorieshint").remove("trimvoicehint").remove("taptostoryhighlighthint").apply();
            zyh.a();
            i4 = ((e) this.c).currentAccount;
            gg7.w1(i4).e4.edit().remove("featured_hidden").remove("emoji_featured_hidden").commit();
            oia.H = 0;
            oia.M = 0;
            oia.P = false;
            oia.N = false;
            oia.O = false;
            oia.Y0 = 3;
            oia.Z0 = 3;
            oia.a1 = 3;
            oia.r1 = 3;
            oia.Z = 2;
            oia.R(2);
            oia.I(false);
            oia.H(false);
            oia.D(false);
            i5 = ((e) this.c).currentAccount;
            gf2 e2 = gf2.e(i5);
            e2.c = 0L;
            e2.d = 0L;
            e2.f().edit().clear().apply();
            this.c.getNotificationCenter().k(i9, new Object[0]);
            mi9.f0();
            i6 = ((e) this.c).currentAccount;
            jc8.e(i6).a();
            SharedPreferences sharedPreferences = this.c.getMessagesController().d4;
            SharedPreferences.Editor edit2 = sharedPreferences.edit();
            zo6.k(edit2, "peerColors", "profilePeerColors", "boostingappearance", "bizbothint").remove("movecaptionhint");
            for (String str : sharedPreferences.getAll().keySet()) {
                if (str.contains("show_gift_for_") || str.contains("bdayhint_") || str.contains("bdayanim_") || str.startsWith("ask_paid_message_") || str.startsWith("topicssidetabs")) {
                    edit2.remove(str);
                }
            }
            edit2.apply();
            i7 = ((e) this.c).currentAccount;
            SharedPreferences.Editor edit3 = gg7.w1(i7).c4.edit();
            i8 = ((e) this.c).currentAccount;
            for (String str2 : gg7.w1(i8).c4.getAll().keySet()) {
                if (str2.startsWith("dialog_bar_botver")) {
                    edit3.remove(str2);
                }
            }
            edit3.apply();
            return;
        }
        if (i == 7) {
            pei.i(this.c.getParentActivity());
            return;
        }
        if (i == 9) {
            ((LaunchActivity) this.c.getParentActivity()).A(true);
            return;
        }
        if (i == 10) {
            wi7 messagesStorage2 = this.c.getMessagesStorage();
            messagesStorage2.a.b(new mg7(messagesStorage2, -1, (byte) 2));
            return;
        }
        if (i == 11) {
            oia.T = !oia.T;
            SharedPreferences.Editor edit4 = gg7.g1().edit();
            edit4.putBoolean("disableVoiceAudioEffects", oia.T);
            edit4.apply();
            return;
        }
        if (i == 12) {
            oia.f1 = null;
            oia.z();
            ws7.e().k(ws7.Z4, new Object[0]);
            return;
        }
        if (i == 13) {
            Set set = this.c.getMessagesController().A3;
            set.add("VALIDATE_PHONE_NUMBER");
            set.add("VALIDATE_PASSWORD");
            this.c.getNotificationCenter().k(i9, new Object[0]);
            return;
        }
        try {
            if (i == 14) {
                a.b.deleteDatabase("webview.db");
                a.b.deleteDatabase("webviewCache.db");
                WebStorage.getInstance().deleteAllData();
                WebView webView = new WebView(a.b);
                webView.clearHistory();
                webView.destroy();
                return;
            }
            if (i == 15) {
                CookieManager cookieManager = CookieManager.getInstance();
                cookieManager.removeAllCookies(null);
                cookieManager.flush();
                return;
            }
            if (i == 16) {
                oia.L();
                Toast.makeText(this.c.getParentActivity(), rf6.M0(oia.F0 ? 2131751541 : 2131751542, null), 0).show();
                return;
            }
            if (i == 17) {
                oia.U = !oia.U;
                SharedPreferences.Editor edit5 = gg7.g1().edit();
                edit5.putBoolean("forceDisableTabletMode", oia.U);
                edit5.apply();
                Activity X = pm.X(context);
                Intent launchIntentForPackage = X.getPackageManager().getLaunchIntentForPackage(X.getPackageName());
                X.finishAffinity();
                X.startActivity(launchIntentForPackage);
                System.exit(0);
                return;
            }
            if (i == 18) {
                ixh.a((LaunchActivity) this.c.getParentActivity(), !oia.t1, true);
                return;
            }
            if (i == 19) {
                this.c.getMessagesController().c3(true);
                q6e q6eVar = new q6e();
                q6eVar.suggestion = "VALIDATE_PHONE_NUMBER";
                q6eVar.peer = new p4c();
                this.c.getConnectionsManager().sendRequest(q6eVar, new jv8(this, (byte) 0));
                return;
            }
            if (i != 20) {
                if (i == 21) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c.D0, this.c.getParentActivity());
                    alertDialog$Builder.a.V = "Force performance class";
                    int o = oia.o();
                    int u = oia.u();
                    alertDialog$Builder.e(new CharSequence[]{pm.X2((o == 2 ? "**HIGH**" : "HIGH").concat(u == 2 ? " (measured)" : "")), pm.X2((o == 1 ? "**AVERAGE**" : "AVERAGE").concat(u == 1 ? " (measured)" : "")), pm.X2((o == 0 ? "**LOW**" : "LOW").concat(u == 0 ? " (measured)" : ""))}, new v93(u, (byte) 1));
                    qp8.z("Cancel", 2131752532, alertDialog$Builder, null);
                    return;
                }
                if (i == 23) {
                    boolean g0 = au3.g0(this.c.getParentActivity());
                    gg7.g1().edit().putBoolean("dual_available", !g0).apply();
                    Toast.makeText(this.c.getParentActivity(), rf6.M0(!g0 ? 2131751556 : 2131751558, null), 0).show();
                    return;
                }
                if (i == 24) {
                    oia.O();
                    for (int i10 = 0; i10 < this.c.getParentLayout().getFragmentStack().size(); i10++) {
                        ((e) this.c.getParentLayout().getFragmentStack().get(i10)).clearSheets();
                    }
                    return;
                }
                if (i == 25) {
                    oia.N();
                    return;
                }
                if (i == 26) {
                    oia.M();
                    return;
                }
                if (i == 27) {
                    this.c.getMediaDataController().I0(false, true, null);
                    return;
                }
                if (i == 29) {
                    iq0.a();
                    gs0.b();
                    ar0.a();
                    ega.c();
                    return;
                }
                if (i == 30) {
                    z1h.a();
                    return;
                }
                if (i == 32) {
                    oia.K();
                    return;
                }
                if (i == 33) {
                    oia.N0 = !oia.N0;
                    SharedPreferences.Editor edit6 = gg7.g1().edit();
                    edit6.putBoolean("debugVideoQualities", oia.N0);
                    edit6.apply();
                    return;
                }
                if (i == 34) {
                    oia.R0 = !oia.R0;
                    pm.a = null;
                    SharedPreferences.Editor edit7 = gg7.g1().edit();
                    edit7.putBoolean("useSystemBoldFont", oia.R0);
                    edit7.apply();
                    return;
                }
                if (i == 35) {
                    i2 = ((e) this.c).currentAccount;
                    gg7.w1(i2).c3(true);
                    return;
                } else {
                    if (i == 36) {
                        oia.m = !oia.m;
                        SharedPreferences.Editor edit8 = gg7.g1().edit();
                        edit8.putBoolean("forceForumTabs", oia.m);
                        edit8.apply();
                        return;
                    }
                    if (i == 37) {
                        qe4.j();
                        qe4.c(true);
                        return;
                    }
                    return;
                }
            }
            int i11 = ConnectionsManager.CPU_COUNT;
            int memoryClass = ((ActivityManager) a.b.getSystemService("activity")).getMemoryClass();
            StringBuilder sb = new StringBuilder();
            int i12 = 0;
            long j4 = 0;
            long j5 = 0;
            long j6 = 0;
            long j7 = 0;
            long j8 = 0;
            long j9 = 0;
            long j10 = 0;
            long j11 = 0;
            while (true) {
                j = j3;
                if (i12 >= i11) {
                    break;
                }
                Long l1 = pm.l1("/sys/devices/system/cpu/cpu" + i12 + "/cpufreq/cpuinfo_min_freq");
                Long l12 = pm.l1("/sys/devices/system/cpu/cpu" + i12 + "/cpufreq/cpuinfo_cur_freq");
                Long l13 = pm.l1("/sys/devices/system/cpu/cpu" + i12 + "/cpufreq/cpuinfo_max_freq");
                Long l14 = pm.l1("/sys/devices/system/cpu/cpu" + i12 + "/cpu_capacity");
                sb.append("#");
                sb.append(i12);
                sb.append(" ");
                if (l1 != null) {
                    sb.append("min=");
                    long longValue = l1.longValue();
                    i3 = i12;
                    sb.append(longValue / 1000);
                    sb.append(" ");
                    j5++;
                    j4 = (l1.longValue() / 1000) + j4;
                } else {
                    i3 = i12;
                }
                if (l12 != null) {
                    sb.append("cur=");
                    j2 = j4;
                    sb.append(l12.longValue() / 1000);
                    sb.append(" ");
                    j6 += l12.longValue() / 1000;
                    j7++;
                } else {
                    j2 = j4;
                }
                if (l13 != null) {
                    sb.append("max=");
                    sb.append(l13.longValue() / 1000);
                    sb.append(" ");
                    j8 = (l13.longValue() / 1000) + j8;
                    j9++;
                }
                if (l14 != null) {
                    sb.append("cpc=");
                    sb.append(l14);
                    sb.append(" ");
                    j10 = l14.longValue() + j10;
                    j11++;
                }
                sb.append("\n");
                i12 = i3 + 1;
                j3 = j;
                j4 = j2;
            }
            long j12 = j4;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Build.MANUFACTURER);
            sb2.append(", ");
            sb2.append(Build.MODEL);
            sb2.append(" (");
            sb2.append(Build.PRODUCT);
            sb2.append(", ");
            sb2.append(Build.DEVICE);
            sb2.append(")  (android ");
            int i13 = Build.VERSION.SDK_INT;
            sb2.append(i13);
            sb2.append(")\n");
            if (i13 >= 31) {
                sb2.append("SoC: ");
                sb2.append(Build.SOC_MANUFACTURER);
                sb2.append(", ");
                sb2.append(Build.SOC_MODEL);
                sb2.append("\n");
            }
            String m1 = pm.m1("/sys/kernel/gpu/gpu_model");
            if (m1 != null) {
                sb2.append("GPU: ");
                sb2.append(m1);
                Long l15 = pm.l1("/sys/kernel/gpu/gpu_min_clock");
                Long l16 = pm.l1("/sys/kernel/gpu/gpu_mm_min_clock");
                Long l17 = pm.l1("/sys/kernel/gpu/gpu_max_clock");
                if (l15 != null) {
                    sb2.append(", min=");
                    long longValue2 = l15.longValue();
                    l = l16;
                    sb2.append(longValue2 / 1000);
                } else {
                    l = l16;
                }
                if (l != null) {
                    sb2.append(", mmin=");
                    sb2.append(l.longValue() / 1000);
                }
                if (l17 != null) {
                    sb2.append(", max=");
                    sb2.append(l17.longValue() / 1000);
                }
                sb2.append("\n");
            }
            ConfigurationInfo deviceConfigurationInfo = ((ActivityManager) a.b.getSystemService("activity")).getDeviceConfigurationInfo();
            sb2.append("GLES Version: ");
            sb2.append(deviceConfigurationInfo.getGlEsVersion());
            sb2.append("\nMemory: class=");
            sb2.append(pm.j0(memoryClass << 20, false, false));
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) a.b.getSystemService("activity")).getMemoryInfo(memoryInfo);
            sb2.append(", total=");
            sb2.append(pm.j0(memoryInfo.totalMem, false, false));
            sb2.append(", avail=");
            sb2.append(pm.j0(memoryInfo.availMem, false, false));
            sb2.append(", low?=");
            sb2.append(memoryInfo.lowMemory);
            sb2.append(" (threshold=");
            sb2.append(pm.j0(memoryInfo.threshold, false, false));
            sb2.append(")\nCurrent class: ");
            sb2.append(oia.w(oia.o()));
            sb2.append(", measured: ");
            sb2.append(oia.w(oia.u()));
            if (i13 >= 31) {
                sb2.append(", suggest=");
                sb2.append(Build.VERSION.MEDIA_PERFORMANCE_CLASS);
            }
            sb2.append("\n");
            sb2.append(i11);
            sb2.append(" CPUs");
            if (j5 > j) {
                sb2.append(", avgMinFreq=");
                sb2.append(j12 / j5);
            }
            if (j7 > j) {
                sb2.append(", avgCurFreq=");
                sb2.append(j6 / j7);
            }
            if (j9 > j) {
                sb2.append(", avgMaxFreq=");
                sb2.append(j8 / j9);
            }
            if (j11 > j) {
                sb2.append(", avgCapacity=");
                sb2.append(j10 / j11);
            }
            sb2.append("\n");
            sb2.append((CharSequence) sb);
            ProfileActivity.i3("video/avc", sb2);
            ProfileActivity.i3("video/hevc", sb2);
            ProfileActivity.i3("video/x-vnd.on2.vp8", sb2);
            ProfileActivity.i3("video/x-vnd.on2.vp9", sb2);
            this.c.showDialog(new v(this, this.c.getParentActivity(), sb2.toString(), (byte) 8));
        } catch (Exception unused) {
        }
    }

    @Override // hb9
    public final boolean f(int i, View view) {
        String str;
        int i2;
        char c;
        String str2;
        ProfileActivity profileActivity = this.c;
        int i3 = profileActivity.q4;
        if (i >= i3 && i < profileActivity.r4) {
            int i4 = i - i3;
            oc E0 = profileActivity.getMessagesController().E0();
            agd agdVar = (agd) E0.h;
            if (agdVar == null || i4 < 0 || i4 >= agdVar.keys.size()) {
                return false;
            }
            String str3 = ((agd) E0.h).keys.get(i4).provider;
            wx5 K = wx5.K(profileActivity, view);
            K.Z(profileActivity.a.c1(view, false));
            K.w = false;
            K.i = (byte) 3;
            K.j0 = ws7.n3;
            K.b(R.drawable.msg_cancel, rf6.M0(2131751521, null), new as8(E0, str3, (byte) 9), true);
            K.c0();
            return true;
        }
        if (i != profileActivity.D3) {
            if (i >= profileActivity.F4 && i < profileActivity.G4) {
                boolean isEmpty = profileActivity.G2.isEmpty();
                ArrayList arrayList = profileActivity.c5;
                return profileActivity.n(!isEmpty ? (ksb) arrayList.get(((Integer) profileActivity.G2.get(i - profileActivity.F4)).intValue()) : (ksb) arrayList.get(i - profileActivity.F4), true, false, view);
            }
            if (i != profileActivity.Y2) {
                if (i == profileActivity.L3) {
                    profileActivity.e2(i, view);
                    return true;
                }
                if (profileActivity.f2(i, view)) {
                    return true;
                }
                return profileActivity.D3(view.getWidth() / 2.0f, (int) (view.getHeight() * 0.75f), i, view);
            }
            if (profileActivity.f2(i, view)) {
                return true;
            }
            t8d t8dVar = profileActivity.z2;
            if (t8dVar == null) {
                return false;
            }
            try {
                pm.g(UserInfoActivity.k0(t8dVar.birthday));
                j41.b0(profileActivity).i(rf6.M0(2131753670, null)).j();
                return true;
            } catch (Exception e) {
                qe4.g(e, true);
                return true;
            }
        }
        int i5 = this.a + 1;
        this.a = i5;
        if (i5 < 2) {
            boolean z = n21.a;
            try {
                Toast.makeText(profileActivity.getParentActivity(), rf6.M0(2131751548, "DebugMenuLongPress"), 0).show();
                return true;
            } catch (Exception e2) {
                qe4.g(e2, true);
                return true;
            }
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
        String M0 = rf6.M0(2131751569, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        String M02 = rf6.M0(2131751552, null);
        String M03 = rf6.M0(2131751546, null);
        String M04 = rf6.M0(2131751545, null);
        String M05 = rf6.M0(2131751544, null);
        boolean z2 = n21.a;
        if (oia.t0) {
            str = "DebugMenuDisableCamera";
            i2 = 2131751563;
        } else {
            str = "DebugMenuEnableCamera";
            i2 = 2131751555;
        }
        String M06 = rf6.M0(i2, str);
        String M07 = rf6.M0(2131751566, "DebugMenuClearMediaCache");
        String M08 = rf6.M0(2131751568, null);
        a.t();
        a.m();
        String M09 = rf6.M0(2131751567, "DebugMenuCheckAppUpdate");
        String M010 = rf6.M0(2131751547, "DebugMenuReadAllDialogs");
        String M011 = rf6.M0(2131751564, null);
        String M012 = rf6.M0(oia.F0 ? 2131751561 : 2131751553, null);
        pm.T1();
        String N0 = rf6.N0(au3.g0(profileActivity.getParentActivity()) ? "DebugMenuDualOff" : "DebugMenuDualOn");
        String str4 = oia.W ? "back to TextureView in stories" : "use SurfaceView in stories";
        String str5 = !oia.Y ? "Enable Invoice Payment" : "Disable Invoice Payment";
        String str6 = oia.q0 ? "Disabled adaptive browser colors" : "Enable adaptive browser colors";
        String str7 = oia.N0 ? "Disable video qualities debug" : "Enable video qualities debug";
        if (Build.VERSION.SDK_INT >= 28) {
            c = 28;
            str2 = rf6.M0(oia.R0 ? 2131751560 : 2131751543, null);
        } else {
            c = 28;
            str2 = null;
        }
        String str8 = !oia.m ? "Force Forum Tabs" : "Do Not Force Forum Tabs";
        CharSequence[] charSequenceArr = new CharSequence[38];
        charSequenceArr[0] = M02;
        charSequenceArr[1] = M03;
        charSequenceArr[2] = M04;
        charSequenceArr[3] = M05;
        charSequenceArr[4] = null;
        charSequenceArr[5] = M06;
        charSequenceArr[6] = M07;
        charSequenceArr[7] = M08;
        charSequenceArr[8] = null;
        charSequenceArr[9] = M09;
        charSequenceArr[10] = M010;
        charSequenceArr[11] = null;
        charSequenceArr[12] = null;
        charSequenceArr[13] = null;
        charSequenceArr[14] = null;
        charSequenceArr[15] = M011;
        charSequenceArr[16] = M012;
        charSequenceArr[17] = null;
        charSequenceArr[18] = null;
        charSequenceArr[19] = null;
        charSequenceArr[20] = null;
        charSequenceArr[21] = null;
        charSequenceArr[22] = null;
        charSequenceArr[23] = N0;
        charSequenceArr[24] = str4;
        charSequenceArr[25] = null;
        charSequenceArr[26] = str5;
        charSequenceArr[27] = null;
        charSequenceArr[c] = null;
        charSequenceArr[29] = "Clear Mini Apps Permissions and Files";
        charSequenceArr[30] = null;
        charSequenceArr[31] = null;
        charSequenceArr[32] = str6;
        charSequenceArr[33] = str7;
        charSequenceArr[34] = str2;
        charSequenceArr[35] = "Reload app config";
        charSequenceArr[36] = str8;
        charSequenceArr[37] = "Make Memory Dump";
        alertDialog$Builder.e(charSequenceArr, new cj(this, this.b, (byte) 9));
        alertDialog$Builder.g(rf6.M0(2131752532, "Cancel"), null);
        profileActivity.showDialog(bfVar);
        return true;
    }
}
