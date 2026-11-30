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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class st8 implements ha9 {
    public int a = 0;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ProfileActivity c;

    public st8(ProfileActivity profileActivity, Context context) {
        this.c = profileActivity;
        this.b = context;
    }

    public final void a(Context context, int i) {
        int i2;
        long j;
        int i3;
        long j2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9 = lq7.s1;
        byte b = 0;
        if (i == 0) {
            this.c.getUserConfig().V = true;
            this.c.getUserConfig().u(false);
            ProfileActivity profileActivity = this.c;
            RectF rectF = ProfileActivity.Z6;
            profileActivity.getContactsController().l();
            return;
        }
        long j3 = 0;
        if (i == 1) {
            ProfileActivity profileActivity2 = this.c;
            RectF rectF2 = ProfileActivity.Z6;
            profileActivity2.getContactsController().A(0L, false);
            return;
        }
        byte b2 = 2;
        if (i == 2) {
            ProfileActivity profileActivity3 = this.c;
            RectF rectF3 = ProfileActivity.Z6;
            profileActivity3.getContactsController().K();
            return;
        }
        if (i == 3) {
            this.c.getMessagesController().A0();
            return;
        }
        if (i == 4) {
            g11.a = !g11.a;
            a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", g11.a).commit();
            ProfileActivity profileActivity4 = this.c;
            RectF rectF4 = ProfileActivity.Z6;
            profileActivity4.e4();
            this.c.d.f();
            if (g11.a) {
                tn8.q(a.s, new StringBuilder("app start time = "));
                try {
                    ed4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            }
            return;
        }
        if (i == 5) {
            qia.v0 = !qia.v0;
            SharedPreferences.Editor edit = ef7.e1().edit();
            edit.putBoolean("inappCamera", qia.v0);
            edit.apply();
            return;
        }
        byte b3 = 13;
        if (i == 6) {
            uh7 messagesStorage = this.c.getMessagesStorage();
            messagesStorage.a.c(new rf7(messagesStorage, b3));
            DictationLid.b();
            qia.C(false);
            uv6.i(uv6.i(uv6.i(uv6.i(uv6.i(uv6.i(uv6.i(uv6.i(uv6.i(ef7.e1().edit().remove("archivehint").remove("proximityhint"), "archivehint_l", "searchpostsnew", "speedhint", "gifhint"), "reminderhint", "soundHint", "themehint", "bganimationhint"), "filterhint", "n_0", "storyprvhint", "storyhint"), "storyhint2", "storydualhint", "storysvddualhint", "stories_camera"), "dualcam", "dualmatrix", "dual_available", "archivehint"), "askNotificationsAfter", "askNotificationsDuration", "viewoncehint", "voicepausehint"), "taptostorysoundhint", "nothanos", "voiceoncehint", "savedhint"), "savedsearchhint", "savedsearchtaghint", "newppsms", "monetizationadshint"), "seekSpeedHintShowed", "unsupport_video/av01", "statusgiftpage", "multistorieshint").remove("trimvoicehint").remove("taptostoryhighlighthint").apply();
            dte.a();
            i4 = ((e) this.c).currentAccount;
            ef7.s1(i4).Z3.edit().remove("featured_hidden").remove("emoji_featured_hidden").commit();
            qia.I = 0;
            qia.N = 0;
            qia.Q = false;
            qia.O = false;
            qia.P = false;
            qia.Y0 = 3;
            qia.Z0 = 3;
            qia.a1 = 3;
            qia.r1 = 3;
            qia.b0 = 2;
            qia.Q(2);
            qia.G(false);
            qia.F(false);
            qia.B(false);
            i5 = ((e) this.c).currentAccount;
            kf2 e2 = kf2.e(i5);
            e2.c = 0L;
            e2.d = 0L;
            e2.f().edit().clear().apply();
            this.c.getNotificationCenter().k(i9, new Object[0]);
            vh9.Z();
            i6 = ((e) this.c).currentAccount;
            fa8.e(i6).a();
            SharedPreferences sharedPreferences = this.c.getMessagesController().Y3;
            SharedPreferences.Editor edit2 = sharedPreferences.edit();
            uv6.i(edit2, "peerColors", "profilePeerColors", "boostingappearance", "bizbothint").remove("movecaptionhint");
            for (String str : sharedPreferences.getAll().keySet()) {
                if (str.contains("show_gift_for_") || str.contains("bdayhint_") || str.contains("bdayanim_") || str.startsWith("ask_paid_message_") || str.startsWith("topicssidetabs")) {
                    edit2.remove(str);
                }
            }
            edit2.apply();
            i7 = ((e) this.c).currentAccount;
            SharedPreferences.Editor edit3 = ef7.s1(i7).X3.edit();
            i8 = ((e) this.c).currentAccount;
            for (String str2 : ef7.s1(i8).X3.getAll().keySet()) {
                if (str2.startsWith("dialog_bar_botver")) {
                    edit3.remove(str2);
                }
            }
            edit3.apply();
            return;
        }
        if (i == 7) {
            yoc.i(this.c.getParentActivity());
            return;
        }
        if (i == 9) {
            ((LaunchActivity) this.c.getParentActivity()).A(true);
            return;
        }
        if (i == 10) {
            uh7 messagesStorage2 = this.c.getMessagesStorage();
            messagesStorage2.a.c(new lf7(messagesStorage2, -1, b2));
            return;
        }
        if (i == 11) {
            qia.U = !qia.U;
            SharedPreferences.Editor edit4 = ef7.e1().edit();
            edit4.putBoolean("disableVoiceAudioEffects", qia.U);
            edit4.apply();
            return;
        }
        if (i == 12) {
            qia.f1 = null;
            qia.x();
            lq7.e().k(lq7.T4, new Object[0]);
            return;
        }
        if (i == 13) {
            Set set = this.c.getMessagesController().v3;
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
                qia.J();
                Toast.makeText(this.c.getParentActivity(), xd6.M0(qia.F0 ? 2131751575 : 2131751576, null), 0).show();
                return;
            }
            if (i == 17) {
                qia.V = !qia.V;
                SharedPreferences.Editor edit5 = ef7.e1().edit();
                edit5.putBoolean("forceDisableTabletMode", qia.V);
                edit5.apply();
                Activity X = hl.X(context);
                Intent launchIntentForPackage = X.getPackageManager().getLaunchIntentForPackage(X.getPackageName());
                X.finishAffinity();
                X.startActivity(launchIntentForPackage);
                System.exit(0);
                return;
            }
            if (i == 18) {
                mqe.a((LaunchActivity) this.c.getParentActivity(), !qia.t1, true);
                return;
            }
            if (i == 19) {
                this.c.getMessagesController().a3(true);
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PHONE_NUMBER";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                this.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new qt8(this, b));
                return;
            }
            if (i != 20) {
                if (i == 21) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c.A0, this.c.getParentActivity());
                    alertDialog$Builder.a.S = "Force performance class";
                    int o = qia.o();
                    int u = qia.u();
                    alertDialog$Builder.e(new CharSequence[]{hl.T2((o == 2 ? "**HIGH**" : "HIGH").concat(u == 2 ? " (measured)" : "")), hl.T2((o == 1 ? "**AVERAGE**" : "AVERAGE").concat(u == 1 ? " (measured)" : "")), hl.T2((o == 0 ? "**LOW**" : "LOW").concat(u == 0 ? " (measured)" : ""))}, new u93(u, (byte) 1));
                    tn8.y("Cancel", 2131752562, alertDialog$Builder, null);
                    return;
                }
                if (i == 23) {
                    boolean g0 = os3.g0(this.c.getParentActivity());
                    ef7.e1().edit().putBoolean("dual_available", !g0).apply();
                    Toast.makeText(this.c.getParentActivity(), xd6.M0(!g0 ? 2131751590 : 2131751592, null), 0).show();
                    return;
                }
                if (i == 24) {
                    qia.M();
                    for (int i10 = 0; i10 < this.c.getParentLayout().getFragmentStack().size(); i10++) {
                        ((e) this.c.getParentLayout().getFragmentStack().get(i10)).clearSheets();
                    }
                    return;
                }
                if (i == 25) {
                    qia.L();
                    return;
                }
                if (i == 26) {
                    qia.K();
                    return;
                }
                if (i == 27) {
                    this.c.getMediaDataController().H0(false, true, null);
                    return;
                }
                if (i == 29) {
                    uo0.a();
                    tq0.b();
                    mp0.a();
                    hga.c();
                    return;
                }
                if (i == 30) {
                    q40.a();
                    return;
                }
                if (i == 31) {
                    qia.O();
                    return;
                }
                if (i == 32) {
                    qia.I();
                    return;
                }
                if (i == 33) {
                    qia.N0 = !qia.N0;
                    SharedPreferences.Editor edit6 = ef7.e1().edit();
                    edit6.putBoolean("debugVideoQualities", qia.N0);
                    edit6.apply();
                    return;
                }
                if (i == 34) {
                    qia.R0 = !qia.R0;
                    hl.a = null;
                    SharedPreferences.Editor edit7 = ef7.e1().edit();
                    edit7.putBoolean("useSystemBoldFont", qia.R0);
                    edit7.apply();
                    return;
                }
                if (i == 35) {
                    i2 = ((e) this.c).currentAccount;
                    ef7.s1(i2).a3(true);
                    return;
                }
                if (i == 36) {
                    qia.m = !qia.m;
                    SharedPreferences.Editor edit8 = ef7.e1().edit();
                    edit8.putBoolean("forceForumTabs", qia.m);
                    edit8.apply();
                    return;
                }
                if (i == 37) {
                    ed4.j();
                    ed4.c(true);
                    return;
                } else {
                    if (i == 38) {
                        qia.n = !qia.n;
                        SharedPreferences.Editor edit9 = ef7.e1().edit();
                        edit9.putBoolean("fastWallpaperDisabled", qia.n);
                        edit9.apply();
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
                Long i1 = hl.i1("/sys/devices/system/cpu/cpu" + i12 + "/cpufreq/cpuinfo_min_freq");
                Long i13 = hl.i1("/sys/devices/system/cpu/cpu" + i12 + "/cpufreq/cpuinfo_cur_freq");
                Long i14 = hl.i1("/sys/devices/system/cpu/cpu" + i12 + "/cpufreq/cpuinfo_max_freq");
                Long i15 = hl.i1("/sys/devices/system/cpu/cpu" + i12 + "/cpu_capacity");
                sb.append("#");
                sb.append(i12);
                sb.append(" ");
                if (i1 != null) {
                    sb.append("min=");
                    i3 = i12;
                    sb.append(i1.longValue() / 1000);
                    sb.append(" ");
                    j5++;
                    j4 = (i1.longValue() / 1000) + j4;
                } else {
                    i3 = i12;
                }
                if (i13 != null) {
                    sb.append("cur=");
                    j2 = j4;
                    sb.append(i13.longValue() / 1000);
                    sb.append(" ");
                    j6 += i13.longValue() / 1000;
                    j7++;
                } else {
                    j2 = j4;
                }
                if (i14 != null) {
                    sb.append("max=");
                    sb.append(i14.longValue() / 1000);
                    sb.append(" ");
                    j8 = (i14.longValue() / 1000) + j8;
                    j9++;
                }
                if (i15 != null) {
                    sb.append("cpc=");
                    sb.append(i15);
                    sb.append(" ");
                    j10 = i15.longValue() + j10;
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
            int i16 = Build.VERSION.SDK_INT;
            sb2.append(i16);
            sb2.append(")\n");
            if (i16 >= 31) {
                sb2.append("SoC: ");
                sb2.append(Build.SOC_MANUFACTURER);
                sb2.append(", ");
                sb2.append(Build.SOC_MODEL);
                sb2.append("\n");
            }
            String j1 = hl.j1("/sys/kernel/gpu/gpu_model");
            if (j1 != null) {
                sb2.append("GPU: ");
                sb2.append(j1);
                Long i17 = hl.i1("/sys/kernel/gpu/gpu_min_clock");
                Long i18 = hl.i1("/sys/kernel/gpu/gpu_mm_min_clock");
                Long i19 = hl.i1("/sys/kernel/gpu/gpu_max_clock");
                if (i17 != null) {
                    sb2.append(", min=");
                    sb2.append(i17.longValue() / 1000);
                }
                if (i18 != null) {
                    sb2.append(", mmin=");
                    sb2.append(i18.longValue() / 1000);
                }
                if (i19 != null) {
                    sb2.append(", max=");
                    sb2.append(i19.longValue() / 1000);
                }
                sb2.append("\n");
            }
            ConfigurationInfo deviceConfigurationInfo = ((ActivityManager) a.b.getSystemService("activity")).getDeviceConfigurationInfo();
            sb2.append("GLES Version: ");
            sb2.append(deviceConfigurationInfo.getGlEsVersion());
            sb2.append("\nMemory: class=");
            sb2.append(hl.j0(memoryClass << 20, false, false));
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) a.b.getSystemService("activity")).getMemoryInfo(memoryInfo);
            sb2.append(", total=");
            sb2.append(hl.j0(memoryInfo.totalMem, false, false));
            sb2.append(", avail=");
            sb2.append(hl.j0(memoryInfo.availMem, false, false));
            sb2.append(", low?=");
            sb2.append(memoryInfo.lowMemory);
            sb2.append(" (threshold=");
            sb2.append(hl.j0(memoryInfo.threshold, false, false));
            sb2.append(")\nCurrent class: ");
            sb2.append(qia.w(qia.o()));
            sb2.append(", measured: ");
            sb2.append(qia.w(qia.u()));
            if (i16 >= 31) {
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
            ProfileActivity.L2("video/avc", sb2);
            ProfileActivity.L2("video/hevc", sb2);
            ProfileActivity.L2("video/x-vnd.on2.vp8", sb2);
            ProfileActivity.L2("video/x-vnd.on2.vp9", sb2);
            this.c.showDialog(new rt8(this, this.c.getParentActivity(), sb2.toString()));
        } catch (Exception unused) {
        }
    }

    @Override // ha9
    public final boolean d(int i, View view) {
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
                    profileActivity.Q1(i, view);
                    return true;
                }
                if (profileActivity.R1(i, view)) {
                    return true;
                }
                return profileActivity.f3(view.getWidth() / 2.0f, (int) (view.getHeight() * 0.75f), i, view);
            }
            if (profileActivity.R1(i, view)) {
                return true;
            }
            TLRPC.UserFull userFull = profileActivity.w2;
            if (userFull == null) {
                return false;
            }
            try {
                hl.g(UserInfoActivity.c0(userFull.birthday));
                e31.b0(profileActivity).i(xd6.M0(2131753701, null)).j();
                return true;
            } catch (Exception e) {
                ed4.g(e, true);
                return true;
            }
        }
        int i3 = this.a + 1;
        this.a = i3;
        if (i3 < 2) {
            boolean z = g11.a;
            try {
                Toast.makeText(profileActivity.getParentActivity(), xd6.M0(2131751582, "DebugMenuLongPress"), 0).show();
                return true;
            } catch (Exception e2) {
                ed4.g(e2, true);
                return true;
            }
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
        String M0 = xd6.M0(2131751603, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        String M02 = xd6.M0(2131751586, null);
        String M03 = xd6.M0(2131751580, null);
        String M04 = xd6.M0(2131751579, null);
        String M05 = xd6.M0(2131751578, null);
        boolean z2 = g11.a;
        if (qia.v0) {
            str = "DebugMenuDisableCamera";
            i2 = 2131751597;
        } else {
            str = "DebugMenuEnableCamera";
            i2 = 2131751589;
        }
        String M06 = xd6.M0(i2, str);
        String M07 = xd6.M0(2131751600, "DebugMenuClearMediaCache");
        String M08 = xd6.M0(2131751602, null);
        a.t();
        a.m();
        String M09 = xd6.M0(2131751601, "DebugMenuCheckAppUpdate");
        String M010 = xd6.M0(2131751581, "DebugMenuReadAllDialogs");
        String M011 = xd6.M0(2131751598, null);
        String M012 = xd6.M0(qia.F0 ? 2131751595 : 2131751587, null);
        hl.Q1();
        String N0 = xd6.N0(os3.g0(profileActivity.getParentActivity()) ? "DebugMenuDualOff" : "DebugMenuDualOn");
        String str3 = qia.Y ? "back to TextureView in stories" : "use SurfaceView in stories";
        String str4 = !qia.a0 ? "Enable Invoice Payment" : "Disable Invoice Payment";
        String str5 = (!qia.e() || Build.VERSION.SDK_INT < 31) ? null : qia.X ? "back to cpu blur" : "use new gpu blur";
        String str6 = qia.s0 ? "Disabled adaptive browser colors" : "Enable adaptive browser colors";
        String str7 = qia.N0 ? "Disable video qualities debug" : "Enable video qualities debug";
        String str8 = str5;
        if (Build.VERSION.SDK_INT >= 28) {
            c = 28;
            str2 = xd6.M0(qia.R0 ? 2131751594 : 2131751577, null);
        } else {
            c = 28;
            str2 = null;
        }
        String str9 = !qia.m ? "Force Forum Tabs" : "Do Not Force Forum Tabs";
        CharSequence[] charSequenceArr = new CharSequence[39];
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
        charSequenceArr[31] = str8;
        charSequenceArr[32] = str6;
        charSequenceArr[33] = str7;
        charSequenceArr[34] = str2;
        charSequenceArr[35] = "Reload app config";
        charSequenceArr[36] = str9;
        charSequenceArr[37] = "Make Memory Dump";
        charSequenceArr[38] = null;
        alertDialog$Builder.e(charSequenceArr, new oh((Object) this, (Object) this.b, (byte) 9));
        alertDialog$Builder.g(xd6.M0(2131752562, "Cancel"), null);
        profileActivity.showDialog(idVar);
        return true;
    }
}
