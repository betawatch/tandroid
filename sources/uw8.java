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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class uw8 implements jd9 {
    public int a = 0;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ProfileActivity c;

    public uw8(ProfileActivity profileActivity, Context context) {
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
        int i9 = rt7.u1;
        byte b = 0;
        if (i == 0) {
            this.c.getUserConfig().V = true;
            this.c.getUserConfig().u(false);
            ProfileActivity profileActivity = this.c;
            RectF rectF = ProfileActivity.a7;
            profileActivity.getContactsController().l();
            return;
        }
        long j3 = 0;
        if (i == 1) {
            ProfileActivity profileActivity2 = this.c;
            RectF rectF2 = ProfileActivity.a7;
            profileActivity2.getContactsController().A(0L, false);
            return;
        }
        if (i == 2) {
            ProfileActivity profileActivity3 = this.c;
            RectF rectF3 = ProfileActivity.a7;
            profileActivity3.getContactsController().K();
            return;
        }
        byte b2 = 3;
        if (i == 3) {
            this.c.getMessagesController().A0();
            return;
        }
        if (i == 4) {
            e21.a = !e21.a;
            a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", e21.a).commit();
            ProfileActivity profileActivity4 = this.c;
            RectF rectF4 = ProfileActivity.a7;
            profileActivity4.f4();
            this.c.d.f();
            if (e21.a) {
                xq8.q(a.s, new StringBuilder("app start time = "));
                try {
                    ef4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            }
            return;
        }
        if (i == 5) {
            tla.u0 = !tla.u0;
            SharedPreferences.Editor edit = kh7.e1().edit();
            edit.putBoolean("inappCamera", tla.u0);
            edit.apply();
            return;
        }
        byte b3 = 14;
        if (i == 6) {
            ak7 messagesStorage = this.c.getMessagesStorage();
            messagesStorage.a.b(new xh7(messagesStorage, b3));
            DictationLid.b();
            y2f.a();
            tla.C(false);
            wx6.i(wx6.i(wx6.i(wx6.i(wx6.i(wx6.i(wx6.i(wx6.i(wx6.i(kh7.e1().edit().remove("archivehint").remove("proximityhint"), "archivehint_l", "searchpostsnew", "speedhint", "gifhint"), "reminderhint", "soundHint", "themehint", "bganimationhint"), "filterhint", "n_0", "storyprvhint", "storyhint"), "storyhint2", "storydualhint", "storysvddualhint", "stories_camera"), "dualcam", "dualmatrix", "dual_available", "archivehint"), "askNotificationsAfter", "askNotificationsDuration", "viewoncehint", "voicepausehint"), "taptostorysoundhint", "nothanos", "voiceoncehint", "savedhint"), "savedsearchhint", "savedsearchtaghint", "newppsms", "monetizationadshint"), "seekSpeedHintShowed", "unsupport_video/av01", "statusgiftpage", "multistorieshint").remove("trimvoicehint").remove("taptostoryhighlighthint").apply();
            xwe.a();
            i4 = ((e) this.c).currentAccount;
            kh7.s1(i4).b4.edit().remove("featured_hidden").remove("emoji_featured_hidden").commit();
            tla.H = 0;
            tla.M = 0;
            tla.P = false;
            tla.N = false;
            tla.O = false;
            tla.X0 = 3;
            tla.Y0 = 3;
            tla.Z0 = 3;
            tla.q1 = 3;
            tla.a0 = 2;
            tla.Q(2);
            tla.G(false);
            tla.F(false);
            tla.B(false);
            i5 = ((e) this.c).currentAccount;
            qg2 e2 = qg2.e(i5);
            e2.c = 0L;
            e2.d = 0L;
            e2.f().edit().clear().apply();
            this.c.getNotificationCenter().k(i9, new Object[0]);
            vk9.a0();
            i6 = ((e) this.c).currentAccount;
            id8.e(i6).a();
            SharedPreferences sharedPreferences = this.c.getMessagesController().a4;
            SharedPreferences.Editor edit2 = sharedPreferences.edit();
            wx6.i(edit2, "peerColors", "profilePeerColors", "boostingappearance", "bizbothint").remove("movecaptionhint");
            for (String str : sharedPreferences.getAll().keySet()) {
                if (str.contains("show_gift_for_") || str.contains("bdayhint_") || str.contains("bdayanim_") || str.startsWith("ask_paid_message_") || str.startsWith("topicssidetabs")) {
                    edit2.remove(str);
                }
            }
            edit2.apply();
            i7 = ((e) this.c).currentAccount;
            SharedPreferences.Editor edit3 = kh7.s1(i7).Z3.edit();
            i8 = ((e) this.c).currentAccount;
            for (String str2 : kh7.s1(i8).Z3.getAll().keySet()) {
                if (str2.startsWith("dialog_bar_botver")) {
                    edit3.remove(str2);
                }
            }
            edit3.apply();
            return;
        }
        if (i == 7) {
            psc.i(this.c.getParentActivity());
            return;
        }
        if (i == 9) {
            ((LaunchActivity) this.c.getParentActivity()).A(true);
            return;
        }
        if (i == 10) {
            ak7 messagesStorage2 = this.c.getMessagesStorage();
            messagesStorage2.a.b(new ph7(messagesStorage2, -1, b2));
            return;
        }
        if (i == 11) {
            tla.T = !tla.T;
            SharedPreferences.Editor edit4 = kh7.e1().edit();
            edit4.putBoolean("disableVoiceAudioEffects", tla.T);
            edit4.apply();
            return;
        }
        if (i == 12) {
            tla.e1 = null;
            tla.x();
            rt7.e().k(rt7.V4, new Object[0]);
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
                tla.J();
                Toast.makeText(this.c.getParentActivity(), ag6.M0(tla.E0 ? 2131751575 : 2131751576, null), 0).show();
                return;
            }
            if (i == 17) {
                tla.U = !tla.U;
                SharedPreferences.Editor edit5 = kh7.e1().edit();
                edit5.putBoolean("forceDisableTabletMode", tla.U);
                edit5.apply();
                Activity X = pl.X(context);
                Intent launchIntentForPackage = X.getPackageManager().getLaunchIntentForPackage(X.getPackageName());
                X.finishAffinity();
                X.startActivity(launchIntentForPackage);
                System.exit(0);
                return;
            }
            if (i == 18) {
                hue.a((LaunchActivity) this.c.getParentActivity(), !tla.s1, true);
                return;
            }
            if (i == 19) {
                this.c.getMessagesController().a3(true);
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PHONE_NUMBER";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                this.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new sw8(this, b));
                return;
            }
            if (i != 20) {
                if (i == 21) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c.A0, this.c.getParentActivity());
                    alertDialog$Builder.a.S = "Force performance class";
                    int o = tla.o();
                    int u = tla.u();
                    alertDialog$Builder.e(new CharSequence[]{pl.U2((o == 2 ? "**HIGH**" : "HIGH").concat(u == 2 ? " (measured)" : "")), pl.U2((o == 1 ? "**AVERAGE**" : "AVERAGE").concat(u == 1 ? " (measured)" : "")), pl.U2((o == 0 ? "**LOW**" : "LOW").concat(u == 0 ? " (measured)" : ""))}, new hb3(u, (byte) 1));
                    xq8.y("Cancel", 2131752562, alertDialog$Builder, null);
                    return;
                }
                if (i == 23) {
                    boolean g0 = eu3.g0(this.c.getParentActivity());
                    kh7.e1().edit().putBoolean("dual_available", !g0).apply();
                    Toast.makeText(this.c.getParentActivity(), ag6.M0(!g0 ? 2131751590 : 2131751592, null), 0).show();
                    return;
                }
                if (i == 24) {
                    tla.M();
                    for (int i10 = 0; i10 < this.c.getParentLayout().getFragmentStack().size(); i10++) {
                        ((e) this.c.getParentLayout().getFragmentStack().get(i10)).clearSheets();
                    }
                    return;
                }
                if (i == 25) {
                    tla.L();
                    return;
                }
                if (i == 26) {
                    tla.K();
                    return;
                }
                if (i == 27) {
                    this.c.getMediaDataController().H0(false, true, null);
                    return;
                }
                if (i == 29) {
                    sp0.a();
                    rr0.b();
                    kq0.a();
                    ija.c();
                    return;
                }
                if (i == 30) {
                    o50.a();
                    return;
                }
                if (i == 31) {
                    tla.O();
                    return;
                }
                if (i == 32) {
                    tla.I();
                    return;
                }
                if (i == 33) {
                    tla.M0 = !tla.M0;
                    SharedPreferences.Editor edit6 = kh7.e1().edit();
                    edit6.putBoolean("debugVideoQualities", tla.M0);
                    edit6.apply();
                    return;
                }
                if (i == 34) {
                    tla.Q0 = !tla.Q0;
                    pl.a = null;
                    SharedPreferences.Editor edit7 = kh7.e1().edit();
                    edit7.putBoolean("useSystemBoldFont", tla.Q0);
                    edit7.apply();
                    return;
                }
                if (i == 35) {
                    i2 = ((e) this.c).currentAccount;
                    kh7.s1(i2).a3(true);
                    return;
                } else {
                    if (i == 36) {
                        tla.m = !tla.m;
                        SharedPreferences.Editor edit8 = kh7.e1().edit();
                        edit8.putBoolean("forceForumTabs", tla.m);
                        edit8.apply();
                        return;
                    }
                    if (i == 37) {
                        ef4.j();
                        ef4.c(true);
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
                Long j1 = pl.j1("/sys/devices/system/cpu/cpu" + i12 + "/cpufreq/cpuinfo_min_freq");
                Long j12 = pl.j1("/sys/devices/system/cpu/cpu" + i12 + "/cpufreq/cpuinfo_cur_freq");
                Long j13 = pl.j1("/sys/devices/system/cpu/cpu" + i12 + "/cpufreq/cpuinfo_max_freq");
                Long j14 = pl.j1("/sys/devices/system/cpu/cpu" + i12 + "/cpu_capacity");
                sb.append("#");
                sb.append(i12);
                sb.append(" ");
                if (j1 != null) {
                    sb.append("min=");
                    i3 = i12;
                    sb.append(j1.longValue() / 1000);
                    sb.append(" ");
                    j5++;
                    j4 = (j1.longValue() / 1000) + j4;
                } else {
                    i3 = i12;
                }
                if (j12 != null) {
                    sb.append("cur=");
                    j2 = j4;
                    sb.append(j12.longValue() / 1000);
                    sb.append(" ");
                    j6 += j12.longValue() / 1000;
                    j7++;
                } else {
                    j2 = j4;
                }
                if (j13 != null) {
                    sb.append("max=");
                    sb.append(j13.longValue() / 1000);
                    sb.append(" ");
                    j8 = (j13.longValue() / 1000) + j8;
                    j9++;
                }
                if (j14 != null) {
                    sb.append("cpc=");
                    sb.append(j14);
                    sb.append(" ");
                    j10 = j14.longValue() + j10;
                    j11++;
                }
                sb.append("\n");
                i12 = i3 + 1;
                j3 = j;
                j4 = j2;
            }
            long j15 = j4;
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
            String k1 = pl.k1("/sys/kernel/gpu/gpu_model");
            if (k1 != null) {
                sb2.append("GPU: ");
                sb2.append(k1);
                Long j16 = pl.j1("/sys/kernel/gpu/gpu_min_clock");
                Long j17 = pl.j1("/sys/kernel/gpu/gpu_mm_min_clock");
                Long j18 = pl.j1("/sys/kernel/gpu/gpu_max_clock");
                if (j16 != null) {
                    sb2.append(", min=");
                    sb2.append(j16.longValue() / 1000);
                }
                if (j17 != null) {
                    sb2.append(", mmin=");
                    sb2.append(j17.longValue() / 1000);
                }
                if (j18 != null) {
                    sb2.append(", max=");
                    sb2.append(j18.longValue() / 1000);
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
            sb2.append(tla.w(tla.o()));
            sb2.append(", measured: ");
            sb2.append(tla.w(tla.u()));
            if (i13 >= 31) {
                sb2.append(", suggest=");
                sb2.append(Build.VERSION.MEDIA_PERFORMANCE_CLASS);
            }
            sb2.append("\n");
            sb2.append(i11);
            sb2.append(" CPUs");
            if (j5 > j) {
                sb2.append(", avgMinFreq=");
                sb2.append(j15 / j5);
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
            ProfileActivity.M2("video/avc", sb2);
            ProfileActivity.M2("video/hevc", sb2);
            ProfileActivity.M2("video/x-vnd.on2.vp8", sb2);
            ProfileActivity.M2("video/x-vnd.on2.vp9", sb2);
            this.c.showDialog(new tw8(this, this.c.getParentActivity(), sb2.toString()));
        } catch (Exception unused) {
        }
    }

    @Override // jd9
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
                    profileActivity.R1(i, view);
                    return true;
                }
                if (profileActivity.S1(i, view)) {
                    return true;
                }
                return profileActivity.g3(view.getWidth() / 2.0f, (int) (view.getHeight() * 0.75f), i, view);
            }
            if (profileActivity.S1(i, view)) {
                return true;
            }
            TLRPC.UserFull userFull = profileActivity.w2;
            if (userFull == null) {
                return false;
            }
            try {
                pl.g(UserInfoActivity.d0(userFull.birthday));
                c41.b0(profileActivity).i(ag6.M0(2131753701, null)).j();
                return true;
            } catch (Exception e) {
                ef4.g(e, true);
                return true;
            }
        }
        int i3 = this.a + 1;
        this.a = i3;
        if (i3 < 2) {
            boolean z = e21.a;
            try {
                Toast.makeText(profileActivity.getParentActivity(), ag6.M0(2131751582, "DebugMenuLongPress"), 0).show();
                return true;
            } catch (Exception e2) {
                ef4.g(e2, true);
                return true;
            }
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
        String M0 = ag6.M0(2131751603, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        String M02 = ag6.M0(2131751586, null);
        String M03 = ag6.M0(2131751580, null);
        String M04 = ag6.M0(2131751579, null);
        String M05 = ag6.M0(2131751578, null);
        boolean z2 = e21.a;
        if (tla.u0) {
            str = "DebugMenuDisableCamera";
            i2 = 2131751597;
        } else {
            str = "DebugMenuEnableCamera";
            i2 = 2131751589;
        }
        String M06 = ag6.M0(i2, str);
        String M07 = ag6.M0(2131751600, "DebugMenuClearMediaCache");
        String M08 = ag6.M0(2131751602, null);
        a.t();
        a.m();
        String M09 = ag6.M0(2131751601, "DebugMenuCheckAppUpdate");
        String M010 = ag6.M0(2131751581, "DebugMenuReadAllDialogs");
        String M011 = ag6.M0(2131751598, null);
        String M012 = ag6.M0(tla.E0 ? 2131751595 : 2131751587, null);
        pl.R1();
        String N0 = ag6.N0(eu3.g0(profileActivity.getParentActivity()) ? "DebugMenuDualOff" : "DebugMenuDualOn");
        String str3 = tla.X ? "back to TextureView in stories" : "use SurfaceView in stories";
        String str4 = !tla.Z ? "Enable Invoice Payment" : "Disable Invoice Payment";
        String str5 = (!tla.e() || Build.VERSION.SDK_INT < 31) ? null : tla.W ? "back to cpu blur" : "use new gpu blur";
        String str6 = tla.r0 ? "Disabled adaptive browser colors" : "Enable adaptive browser colors";
        String str7 = tla.M0 ? "Disable video qualities debug" : "Enable video qualities debug";
        String str8 = str5;
        if (Build.VERSION.SDK_INT >= 28) {
            c = 28;
            str2 = ag6.M0(tla.Q0 ? 2131751594 : 2131751577, null);
        } else {
            c = 28;
            str2 = null;
        }
        String str9 = !tla.m ? "Force Forum Tabs" : "Do Not Force Forum Tabs";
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
        charSequenceArr[31] = str8;
        charSequenceArr[32] = str6;
        charSequenceArr[33] = str7;
        charSequenceArr[34] = str2;
        charSequenceArr[35] = "Reload app config";
        charSequenceArr[36] = str9;
        charSequenceArr[37] = "Make Memory Dump";
        alertDialog$Builder.e(charSequenceArr, new wh((Object) this, (Object) this.b, (byte) 9));
        alertDialog$Builder.g(ag6.M0(2131752562, "Cancel"), null);
        profileActivity.showDialog(qdVar);
        return true;
    }
}
