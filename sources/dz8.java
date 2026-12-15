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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class dz8 implements tf9 {
    public int a = 0;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ProfileActivity c;

    public dz8(ProfileActivity profileActivity, Context context) {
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
        int i9 = rv7.u1;
        byte b = 0;
        if (i == 0) {
            this.c.getUserConfig().V = true;
            this.c.getUserConfig().u(false);
            ProfileActivity profileActivity = this.c;
            RectF rectF = ProfileActivity.s7;
            profileActivity.getContactsController().l();
            return;
        }
        long j3 = 0;
        if (i == 1) {
            ProfileActivity profileActivity2 = this.c;
            RectF rectF2 = ProfileActivity.s7;
            profileActivity2.getContactsController().A(0L, false);
            return;
        }
        byte b2 = 2;
        if (i == 2) {
            ProfileActivity profileActivity3 = this.c;
            RectF rectF3 = ProfileActivity.s7;
            profileActivity3.getContactsController().K();
            return;
        }
        if (i == 3) {
            this.c.getMessagesController().A0();
            return;
        }
        if (i == 4) {
            o21.a = !o21.a;
            a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", o21.a).commit();
            ProfileActivity profileActivity4 = this.c;
            RectF rectF4 = ProfileActivity.s7;
            profileActivity4.q4();
            this.c.d.f();
            if (o21.a) {
                ct8.r(a.s, new StringBuilder("app start time = "));
                try {
                    bg4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                    return;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            }
            return;
        }
        if (i == 5) {
            goa.u0 = !goa.u0;
            SharedPreferences.Editor edit = lj7.e1().edit();
            edit.putBoolean("inappCamera", goa.u0);
            edit.apply();
            return;
        }
        byte b3 = 15;
        if (i == 6) {
            zl7 messagesStorage = this.c.getMessagesStorage();
            messagesStorage.a.b(new xj7(messagesStorage, b3));
            DictationLid.b();
            s5f.a();
            goa.C(false);
            d37.i(d37.i(d37.i(d37.i(d37.i(d37.i(d37.i(d37.i(d37.i(lj7.e1().edit().remove("archivehint").remove("proximityhint"), "archivehint_l", "searchpostsnew", "speedhint", "gifhint"), "reminderhint", "soundHint", "themehint", "bganimationhint"), "filterhint", "n_0", "storyprvhint", "storyhint"), "storyhint2", "storydualhint", "storysvddualhint", "stories_camera"), "dualcam", "dualmatrix", "dual_available", "archivehint"), "askNotificationsAfter", "askNotificationsDuration", "viewoncehint", "voicepausehint"), "taptostorysoundhint", "nothanos", "voiceoncehint", "savedhint"), "savedsearchhint", "savedsearchtaghint", "newppsms", "monetizationadshint"), "seekSpeedHintShowed", "unsupport_video/av01", "statusgiftpage", "multistorieshint").remove("trimvoicehint").remove("taptostoryhighlighthint").apply();
            uze.a();
            i4 = ((e) this.c).currentAccount;
            lj7.s1(i4).b4.edit().remove("featured_hidden").remove("emoji_featured_hidden").commit();
            goa.I = 0;
            goa.N = 0;
            goa.Q = false;
            goa.O = false;
            goa.P = false;
            goa.Y0 = 3;
            goa.Z0 = 3;
            goa.a1 = 3;
            goa.r1 = 3;
            goa.a0 = 2;
            goa.P(2);
            goa.G(false);
            goa.F(false);
            goa.B(false);
            i5 = ((e) this.c).currentAccount;
            hh2 e2 = hh2.e(i5);
            e2.c = 0L;
            e2.d = 0L;
            e2.f().edit().clear().apply();
            this.c.getNotificationCenter().k(i9, new Object[0]);
            ym9.b0();
            i6 = ((e) this.c).currentAccount;
            qf8.e(i6).a();
            SharedPreferences sharedPreferences = this.c.getMessagesController().a4;
            SharedPreferences.Editor edit2 = sharedPreferences.edit();
            d37.i(edit2, "peerColors", "profilePeerColors", "boostingappearance", "bizbothint").remove("movecaptionhint");
            for (String str : sharedPreferences.getAll().keySet()) {
                if (str.contains("show_gift_for_") || str.contains("bdayhint_") || str.contains("bdayanim_") || str.startsWith("ask_paid_message_") || str.startsWith("topicssidetabs")) {
                    edit2.remove(str);
                }
            }
            edit2.apply();
            i7 = ((e) this.c).currentAccount;
            SharedPreferences.Editor edit3 = lj7.s1(i7).Z3.edit();
            i8 = ((e) this.c).currentAccount;
            for (String str2 : lj7.s1(i8).Z3.getAll().keySet()) {
                if (str2.startsWith("dialog_bar_botver")) {
                    edit3.remove(str2);
                }
            }
            edit3.apply();
            return;
        }
        if (i == 7) {
            hvc.i(this.c.getParentActivity());
            return;
        }
        if (i == 9) {
            ((LaunchActivity) this.c.getParentActivity()).A(true);
            return;
        }
        if (i == 10) {
            zl7 messagesStorage2 = this.c.getMessagesStorage();
            messagesStorage2.a.b(new sj7(messagesStorage2, -1, b2));
            return;
        }
        if (i == 11) {
            goa.U = !goa.U;
            SharedPreferences.Editor edit4 = lj7.e1().edit();
            edit4.putBoolean("disableVoiceAudioEffects", goa.U);
            edit4.apply();
            return;
        }
        if (i == 12) {
            goa.f1 = null;
            goa.x();
            rv7.e().k(rv7.V4, new Object[0]);
            return;
        }
        if (i == 13) {
            Set set = this.c.getMessagesController().x3;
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
                goa.J();
                Toast.makeText(this.c.getParentActivity(), hi6.M0(goa.F0 ? 2131751577 : 2131751578, null), 0).show();
                return;
            }
            if (i == 17) {
                goa.V = !goa.V;
                SharedPreferences.Editor edit5 = lj7.e1().edit();
                edit5.putBoolean("forceDisableTabletMode", goa.V);
                edit5.apply();
                Activity X = bm.X(context);
                Intent launchIntentForPackage = X.getPackageManager().getLaunchIntentForPackage(X.getPackageName());
                X.finishAffinity();
                X.startActivity(launchIntentForPackage);
                System.exit(0);
                return;
            }
            if (i == 18) {
                pxe.a((LaunchActivity) this.c.getParentActivity(), !goa.t1, true);
                return;
            }
            if (i == 19) {
                this.c.getMessagesController().a3(true);
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PHONE_NUMBER";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                this.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new bz8(this, b));
                return;
            }
            if (i != 20) {
                if (i == 21) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c.A0, this.c.getParentActivity());
                    alertDialog$Builder.a.S = "Force performance class";
                    int o = goa.o();
                    int u = goa.u();
                    alertDialog$Builder.e(new CharSequence[]{bm.V2((o == 2 ? "**HIGH**" : "HIGH").concat(u == 2 ? " (measured)" : "")), bm.V2((o == 1 ? "**AVERAGE**" : "AVERAGE").concat(u == 1 ? " (measured)" : "")), bm.V2((o == 0 ? "**LOW**" : "LOW").concat(u == 0 ? " (measured)" : ""))}, new dc3(u, (byte) 1));
                    ct8.z("Cancel", 2131752564, alertDialog$Builder, null);
                    return;
                }
                if (i == 23) {
                    boolean g0 = av3.g0(this.c.getParentActivity());
                    lj7.e1().edit().putBoolean("dual_available", !g0).apply();
                    Toast.makeText(this.c.getParentActivity(), hi6.M0(!g0 ? 2131751592 : 2131751594, null), 0).show();
                    return;
                }
                if (i == 24) {
                    goa.M();
                    for (int i10 = 0; i10 < this.c.getParentLayout().getFragmentStack().size(); i10++) {
                        ((e) this.c.getParentLayout().getFragmentStack().get(i10)).clearSheets();
                    }
                    return;
                }
                if (i == 25) {
                    goa.L();
                    return;
                }
                if (i == 26) {
                    goa.K();
                    return;
                }
                if (i == 27) {
                    this.c.getMediaDataController().H0(false, true, null);
                    return;
                }
                if (i == 29) {
                    dq0.a();
                    cs0.b();
                    vq0.a();
                    vla.c();
                    return;
                }
                if (i == 30) {
                    z50.a();
                    return;
                }
                if (i == 32) {
                    goa.I();
                    return;
                }
                if (i == 33) {
                    goa.N0 = !goa.N0;
                    SharedPreferences.Editor edit6 = lj7.e1().edit();
                    edit6.putBoolean("debugVideoQualities", goa.N0);
                    edit6.apply();
                    return;
                }
                if (i == 34) {
                    goa.R0 = !goa.R0;
                    bm.a = null;
                    SharedPreferences.Editor edit7 = lj7.e1().edit();
                    edit7.putBoolean("useSystemBoldFont", goa.R0);
                    edit7.apply();
                    return;
                }
                if (i == 35) {
                    i2 = ((e) this.c).currentAccount;
                    lj7.s1(i2).a3(true);
                    return;
                } else {
                    if (i == 36) {
                        goa.m = !goa.m;
                        SharedPreferences.Editor edit8 = lj7.e1().edit();
                        edit8.putBoolean("forceForumTabs", goa.m);
                        edit8.apply();
                        return;
                    }
                    if (i == 37) {
                        bg4.j();
                        bg4.c(true);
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
                Long k1 = bm.k1("/sys/devices/system/cpu/cpu" + i12 + "/cpufreq/cpuinfo_min_freq");
                Long k12 = bm.k1("/sys/devices/system/cpu/cpu" + i12 + "/cpufreq/cpuinfo_cur_freq");
                Long k13 = bm.k1("/sys/devices/system/cpu/cpu" + i12 + "/cpufreq/cpuinfo_max_freq");
                Long k14 = bm.k1("/sys/devices/system/cpu/cpu" + i12 + "/cpu_capacity");
                sb.append("#");
                sb.append(i12);
                sb.append(" ");
                if (k1 != null) {
                    sb.append("min=");
                    long longValue = k1.longValue();
                    i3 = i12;
                    sb.append(longValue / 1000);
                    sb.append(" ");
                    j5++;
                    j4 = (k1.longValue() / 1000) + j4;
                } else {
                    i3 = i12;
                }
                if (k12 != null) {
                    sb.append("cur=");
                    j2 = j4;
                    sb.append(k12.longValue() / 1000);
                    sb.append(" ");
                    j6 += k12.longValue() / 1000;
                    j7++;
                } else {
                    j2 = j4;
                }
                if (k13 != null) {
                    sb.append("max=");
                    sb.append(k13.longValue() / 1000);
                    sb.append(" ");
                    j8 = (k13.longValue() / 1000) + j8;
                    j9++;
                }
                if (k14 != null) {
                    sb.append("cpc=");
                    sb.append(k14);
                    sb.append(" ");
                    j10 = k14.longValue() + j10;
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
            String l1 = bm.l1("/sys/kernel/gpu/gpu_model");
            if (l1 != null) {
                sb2.append("GPU: ");
                sb2.append(l1);
                Long k15 = bm.k1("/sys/kernel/gpu/gpu_min_clock");
                Long k16 = bm.k1("/sys/kernel/gpu/gpu_mm_min_clock");
                Long k17 = bm.k1("/sys/kernel/gpu/gpu_max_clock");
                if (k15 != null) {
                    sb2.append(", min=");
                    long longValue2 = k15.longValue();
                    l = k16;
                    sb2.append(longValue2 / 1000);
                } else {
                    l = k16;
                }
                if (l != null) {
                    sb2.append(", mmin=");
                    sb2.append(l.longValue() / 1000);
                }
                if (k17 != null) {
                    sb2.append(", max=");
                    sb2.append(k17.longValue() / 1000);
                }
                sb2.append("\n");
            }
            ConfigurationInfo deviceConfigurationInfo = ((ActivityManager) a.b.getSystemService("activity")).getDeviceConfigurationInfo();
            sb2.append("GLES Version: ");
            sb2.append(deviceConfigurationInfo.getGlEsVersion());
            sb2.append("\nMemory: class=");
            sb2.append(bm.j0(memoryClass << 20, false, false));
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) a.b.getSystemService("activity")).getMemoryInfo(memoryInfo);
            sb2.append(", total=");
            sb2.append(bm.j0(memoryInfo.totalMem, false, false));
            sb2.append(", avail=");
            sb2.append(bm.j0(memoryInfo.availMem, false, false));
            sb2.append(", low?=");
            sb2.append(memoryInfo.lowMemory);
            sb2.append(" (threshold=");
            sb2.append(bm.j0(memoryInfo.threshold, false, false));
            sb2.append(")\nCurrent class: ");
            sb2.append(goa.w(goa.o()));
            sb2.append(", measured: ");
            sb2.append(goa.w(goa.u()));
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
            ProfileActivity.X2("video/avc", sb2);
            ProfileActivity.X2("video/hevc", sb2);
            ProfileActivity.X2("video/x-vnd.on2.vp8", sb2);
            ProfileActivity.X2("video/x-vnd.on2.vp9", sb2);
            this.c.showDialog(new cz8(this, this.c.getParentActivity(), sb2.toString()));
        } catch (Exception unused) {
        }
    }

    @Override // tf9
    public final boolean c(int i, View view) {
        String str;
        int i2;
        char c;
        String str2;
        ProfileActivity profileActivity = this.c;
        if (i != profileActivity.A3) {
            if (i >= profileActivity.x4 && i < profileActivity.y4) {
                boolean isEmpty = profileActivity.D2.isEmpty();
                ArrayList arrayList = profileActivity.U4;
                return profileActivity.g(!isEmpty ? (TLRPC.ChatParticipant) arrayList.get(((Integer) profileActivity.D2.get(i - profileActivity.x4)).intValue()) : (TLRPC.ChatParticipant) arrayList.get(i - profileActivity.x4), true, false, view);
            }
            if (i != profileActivity.V2) {
                if (i == profileActivity.I3) {
                    profileActivity.Y1(i, view);
                    return true;
                }
                if (profileActivity.Z1(i, view)) {
                    return true;
                }
                return profileActivity.r3(view.getWidth() / 2.0f, (int) (view.getHeight() * 0.75f), i, view);
            }
            if (profileActivity.Z1(i, view)) {
                return true;
            }
            TLRPC.UserFull userFull = profileActivity.w2;
            if (userFull == null) {
                return false;
            }
            try {
                bm.g(UserInfoActivity.e0(userFull.birthday));
                m41.b0(profileActivity).i(hi6.M0(2131753702, null)).j();
                return true;
            } catch (Exception e) {
                bg4.g(e, true);
                return true;
            }
        }
        int i3 = this.a + 1;
        this.a = i3;
        if (i3 < 2) {
            boolean z = o21.a;
            try {
                Toast.makeText(profileActivity.getParentActivity(), hi6.M0(2131751584, "DebugMenuLongPress"), 0).show();
                return true;
            } catch (Exception e2) {
                bg4.g(e2, true);
                return true;
            }
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
        String M0 = hi6.M0(2131751605, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        String M02 = hi6.M0(2131751588, null);
        String M03 = hi6.M0(2131751582, null);
        String M04 = hi6.M0(2131751581, null);
        String M05 = hi6.M0(2131751580, null);
        boolean z2 = o21.a;
        if (goa.u0) {
            str = "DebugMenuDisableCamera";
            i2 = 2131751599;
        } else {
            str = "DebugMenuEnableCamera";
            i2 = 2131751591;
        }
        String M06 = hi6.M0(i2, str);
        String M07 = hi6.M0(2131751602, "DebugMenuClearMediaCache");
        String M08 = hi6.M0(2131751604, null);
        a.t();
        a.m();
        String M09 = hi6.M0(2131751603, "DebugMenuCheckAppUpdate");
        String M010 = hi6.M0(2131751583, "DebugMenuReadAllDialogs");
        String M011 = hi6.M0(2131751600, null);
        String M012 = hi6.M0(goa.F0 ? 2131751597 : 2131751589, null);
        bm.S1();
        String N0 = hi6.N0(av3.g0(profileActivity.getParentActivity()) ? "DebugMenuDualOff" : "DebugMenuDualOn");
        String str3 = goa.X ? "back to TextureView in stories" : "use SurfaceView in stories";
        String str4 = !goa.Z ? "Enable Invoice Payment" : "Disable Invoice Payment";
        String str5 = goa.r0 ? "Disabled adaptive browser colors" : "Enable adaptive browser colors";
        String str6 = goa.N0 ? "Disable video qualities debug" : "Enable video qualities debug";
        if (Build.VERSION.SDK_INT >= 28) {
            c = 28;
            str2 = hi6.M0(goa.R0 ? 2131751596 : 2131751579, null);
        } else {
            c = 28;
            str2 = null;
        }
        String str7 = !goa.m ? "Force Forum Tabs" : "Do Not Force Forum Tabs";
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
        charSequenceArr[24] = str3;
        charSequenceArr[25] = null;
        charSequenceArr[26] = str4;
        charSequenceArr[27] = null;
        charSequenceArr[c] = null;
        charSequenceArr[29] = "Clear Mini Apps Permissions and Files";
        charSequenceArr[30] = null;
        charSequenceArr[31] = null;
        charSequenceArr[32] = str5;
        charSequenceArr[33] = str6;
        charSequenceArr[34] = str2;
        charSequenceArr[35] = "Reload app config";
        charSequenceArr[36] = str7;
        charSequenceArr[37] = "Make Memory Dump";
        alertDialog$Builder.e(charSequenceArr, new ii((Object) this, (Object) this.b, (byte) 9));
        alertDialog$Builder.g(hi6.M0(2131752564, "Cancel"), null);
        profileActivity.showDialog(deVar);
        return true;
    }
}
