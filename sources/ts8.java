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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ts8 implements k99 {
    public int a = 0;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ProfileActivity c;

    public ts8(ProfileActivity profileActivity, Context context) {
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
        int i9 = op7.s1;
        byte b = 0;
        if (i == 0) {
            this.c.getUserConfig().V = true;
            this.c.getUserConfig().u(false);
            ProfileActivity profileActivity = this.c;
            RectF rectF = ProfileActivity.e7;
            profileActivity.getContactsController().l();
            return;
        }
        long j3 = 0;
        if (i == 1) {
            ProfileActivity profileActivity2 = this.c;
            RectF rectF2 = ProfileActivity.e7;
            profileActivity2.getContactsController().A(0L, false);
            return;
        }
        if (i == 2) {
            ProfileActivity profileActivity3 = this.c;
            RectF rectF3 = ProfileActivity.e7;
            profileActivity3.getContactsController().K();
            return;
        }
        if (i == 3) {
            this.c.getMessagesController().A0();
            return;
        }
        if (i == 4) {
            f21.a = !f21.a;
            a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", f21.a).commit();
            ProfileActivity profileActivity4 = this.c;
            RectF rectF4 = ProfileActivity.e7;
            profileActivity4.i4();
            this.c.d.f();
            if (f21.a) {
                um8.q(a.s, new StringBuilder("app start time = "));
                try {
                    fd4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            }
            return;
        }
        if (i == 5) {
            rha.v0 = !rha.v0;
            SharedPreferences.Editor edit = ye7.f1().edit();
            edit.putBoolean("inappCamera", rha.v0);
            edit.apply();
            return;
        }
        byte b2 = 13;
        if (i == 6) {
            nh7 messagesStorage = this.c.getMessagesStorage();
            messagesStorage.a.c(new lf7(messagesStorage, b2));
            DictationLid.b();
            rha.C(false);
            ow6.i(ow6.i(ow6.i(ow6.i(ow6.i(ow6.i(ow6.i(ow6.i(ow6.i(ye7.f1().edit().remove("archivehint").remove("proximityhint"), "archivehint_l", "searchpostsnew", "speedhint", "gifhint"), "reminderhint", "soundHint", "themehint", "bganimationhint"), "filterhint", "n_0", "storyprvhint", "storyhint"), "storyhint2", "storydualhint", "storysvddualhint", "stories_camera"), "dualcam", "dualmatrix", "dual_available", "archivehint"), "askNotificationsAfter", "askNotificationsDuration", "viewoncehint", "voicepausehint"), "taptostorysoundhint", "nothanos", "voiceoncehint", "savedhint"), "savedsearchhint", "savedsearchtaghint", "newppsms", "monetizationadshint"), "seekSpeedHintShowed", "unsupport_video/av01", "statusgiftpage", "multistorieshint").remove("trimvoicehint").remove("taptostoryhighlighthint").apply();
            sre.a();
            i4 = ((e) this.c).currentAccount;
            ye7.t1(i4).Z3.edit().remove("featured_hidden").remove("emoji_featured_hidden").commit();
            rha.I = 0;
            rha.N = 0;
            rha.Q = false;
            rha.O = false;
            rha.P = false;
            rha.Y0 = 3;
            rha.Z0 = 3;
            rha.a1 = 3;
            rha.r1 = 3;
            rha.b0 = 2;
            rha.Q(2);
            rha.G(false);
            rha.F(false);
            rha.B(false);
            i5 = ((e) this.c).currentAccount;
            gg2 e2 = gg2.e(i5);
            e2.c = 0L;
            e2.d = 0L;
            e2.f().edit().clear().apply();
            this.c.getNotificationCenter().k(i9, new Object[0]);
            yg9.a0();
            i6 = ((e) this.c).currentAccount;
            j98.e(i6).a();
            SharedPreferences sharedPreferences = this.c.getMessagesController().Y3;
            SharedPreferences.Editor edit2 = sharedPreferences.edit();
            ow6.i(edit2, "peerColors", "profilePeerColors", "boostingappearance", "bizbothint").remove("movecaptionhint");
            for (String str : sharedPreferences.getAll().keySet()) {
                if (str.contains("show_gift_for_") || str.contains("bdayhint_") || str.contains("bdayanim_") || str.startsWith("ask_paid_message_") || str.startsWith("topicssidetabs")) {
                    edit2.remove(str);
                }
            }
            edit2.apply();
            i7 = ((e) this.c).currentAccount;
            SharedPreferences.Editor edit3 = ye7.t1(i7).X3.edit();
            i8 = ((e) this.c).currentAccount;
            for (String str2 : ye7.t1(i8).X3.getAll().keySet()) {
                if (str2.startsWith("dialog_bar_botver")) {
                    edit3.remove(str2);
                }
            }
            edit3.apply();
            return;
        }
        if (i == 7) {
            aoc.i(this.c.getParentActivity());
            return;
        }
        if (i == 9) {
            ((LaunchActivity) this.c.getParentActivity()).A(true);
            return;
        }
        if (i == 10) {
            nh7 messagesStorage2 = this.c.getMessagesStorage();
            messagesStorage2.a.c(new ff7(messagesStorage2, -1, (byte) 2));
            return;
        }
        if (i == 11) {
            rha.U = !rha.U;
            SharedPreferences.Editor edit4 = ye7.f1().edit();
            edit4.putBoolean("disableVoiceAudioEffects", rha.U);
            edit4.apply();
            return;
        }
        if (i == 12) {
            rha.f1 = null;
            rha.x();
            op7.e().k(op7.T4, new Object[0]);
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
                rha.J();
                Toast.makeText(this.c.getParentActivity(), nd6.M0(rha.F0 ? 2131751551 : 2131751552, null), 0).show();
                return;
            }
            if (i == 17) {
                rha.V = !rha.V;
                SharedPreferences.Editor edit5 = ye7.f1().edit();
                edit5.putBoolean("forceDisableTabletMode", rha.V);
                edit5.apply();
                Activity W = hm.W(context);
                Intent launchIntentForPackage = W.getPackageManager().getLaunchIntentForPackage(W.getPackageName());
                W.finishAffinity();
                W.startActivity(launchIntentForPackage);
                System.exit(0);
                return;
            }
            if (i == 18) {
                cpe.a((LaunchActivity) this.c.getParentActivity(), !rha.t1, true);
                return;
            }
            if (i == 19) {
                this.c.getMessagesController().b3(true);
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PHONE_NUMBER";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                this.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new rs8(this, b));
                return;
            }
            if (i != 20) {
                if (i == 21) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c.A0, this.c.getParentActivity());
                    alertDialog$Builder.a.S = "Force performance class";
                    int o = rha.o();
                    int u = rha.u();
                    alertDialog$Builder.e(new CharSequence[]{hm.S2((o == 2 ? "**HIGH**" : "HIGH").concat(u == 2 ? " (measured)" : "")), hm.S2((o == 1 ? "**AVERAGE**" : "AVERAGE").concat(u == 1 ? " (measured)" : "")), hm.S2((o == 0 ? "**LOW**" : "LOW").concat(u == 0 ? " (measured)" : ""))}, new qa3(u, (byte) 1));
                    um8.y("Cancel", 2131752538, alertDialog$Builder, null);
                    return;
                }
                if (i == 23) {
                    boolean g0 = jt3.g0(this.c.getParentActivity());
                    ye7.f1().edit().putBoolean("dual_available", !g0).apply();
                    Toast.makeText(this.c.getParentActivity(), nd6.M0(!g0 ? 2131751566 : 2131751568, null), 0).show();
                    return;
                }
                if (i == 24) {
                    rha.M();
                    for (int i10 = 0; i10 < this.c.getParentLayout().getFragmentStack().size(); i10++) {
                        ((e) this.c.getParentLayout().getFragmentStack().get(i10)).clearSheets();
                    }
                    return;
                }
                if (i == 25) {
                    rha.L();
                    return;
                }
                if (i == 26) {
                    rha.K();
                    return;
                }
                if (i == 27) {
                    this.c.getMediaDataController().H0(false, true, null);
                    return;
                }
                if (i == 29) {
                    up0.a();
                    tr0.b();
                    mq0.a();
                    hfa.c();
                    return;
                }
                if (i == 30) {
                    q50.a();
                    return;
                }
                if (i == 31) {
                    rha.O();
                    return;
                }
                if (i == 32) {
                    rha.I();
                    return;
                }
                if (i == 33) {
                    rha.N0 = !rha.N0;
                    SharedPreferences.Editor edit6 = ye7.f1().edit();
                    edit6.putBoolean("debugVideoQualities", rha.N0);
                    edit6.apply();
                    return;
                }
                if (i == 34) {
                    rha.R0 = !rha.R0;
                    hm.a = null;
                    SharedPreferences.Editor edit7 = ye7.f1().edit();
                    edit7.putBoolean("useSystemBoldFont", rha.R0);
                    edit7.apply();
                    return;
                }
                if (i == 35) {
                    i2 = ((e) this.c).currentAccount;
                    ye7.t1(i2).b3(true);
                    return;
                }
                if (i == 36) {
                    rha.m = !rha.m;
                    SharedPreferences.Editor edit8 = ye7.f1().edit();
                    edit8.putBoolean("forceForumTabs", rha.m);
                    edit8.apply();
                    return;
                }
                if (i == 37) {
                    fd4.j();
                    fd4.c(true);
                    return;
                } else {
                    if (i == 38) {
                        rha.n = !rha.n;
                        SharedPreferences.Editor edit9 = ye7.f1().edit();
                        edit9.putBoolean("fastWallpaperDisabled", rha.n);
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
                Long h1 = hm.h1("/sys/devices/system/cpu/cpu" + i12 + "/cpufreq/cpuinfo_min_freq");
                Long h12 = hm.h1("/sys/devices/system/cpu/cpu" + i12 + "/cpufreq/cpuinfo_cur_freq");
                Long h13 = hm.h1("/sys/devices/system/cpu/cpu" + i12 + "/cpufreq/cpuinfo_max_freq");
                Long h14 = hm.h1("/sys/devices/system/cpu/cpu" + i12 + "/cpu_capacity");
                sb.append("#");
                sb.append(i12);
                sb.append(" ");
                if (h1 != null) {
                    sb.append("min=");
                    i3 = i12;
                    sb.append(h1.longValue() / 1000);
                    sb.append(" ");
                    j5++;
                    j4 = (h1.longValue() / 1000) + j4;
                } else {
                    i3 = i12;
                }
                if (h12 != null) {
                    sb.append("cur=");
                    j2 = j4;
                    sb.append(h12.longValue() / 1000);
                    sb.append(" ");
                    j6 += h12.longValue() / 1000;
                    j7++;
                } else {
                    j2 = j4;
                }
                if (h13 != null) {
                    sb.append("max=");
                    sb.append(h13.longValue() / 1000);
                    sb.append(" ");
                    j8 = (h13.longValue() / 1000) + j8;
                    j9++;
                }
                if (h14 != null) {
                    sb.append("cpc=");
                    sb.append(h14);
                    sb.append(" ");
                    j10 = h14.longValue() + j10;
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
            String i1 = hm.i1("/sys/kernel/gpu/gpu_model");
            if (i1 != null) {
                sb2.append("GPU: ");
                sb2.append(i1);
                Long h15 = hm.h1("/sys/kernel/gpu/gpu_min_clock");
                Long h16 = hm.h1("/sys/kernel/gpu/gpu_mm_min_clock");
                Long h17 = hm.h1("/sys/kernel/gpu/gpu_max_clock");
                if (h15 != null) {
                    sb2.append(", min=");
                    sb2.append(h15.longValue() / 1000);
                }
                if (h16 != null) {
                    sb2.append(", mmin=");
                    sb2.append(h16.longValue() / 1000);
                }
                if (h17 != null) {
                    sb2.append(", max=");
                    sb2.append(h17.longValue() / 1000);
                }
                sb2.append("\n");
            }
            ConfigurationInfo deviceConfigurationInfo = ((ActivityManager) a.b.getSystemService("activity")).getDeviceConfigurationInfo();
            sb2.append("GLES Version: ");
            sb2.append(deviceConfigurationInfo.getGlEsVersion());
            sb2.append("\nMemory: class=");
            sb2.append(hm.i0(memoryClass << 20, false, false));
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) a.b.getSystemService("activity")).getMemoryInfo(memoryInfo);
            sb2.append(", total=");
            sb2.append(hm.i0(memoryInfo.totalMem, false, false));
            sb2.append(", avail=");
            sb2.append(hm.i0(memoryInfo.availMem, false, false));
            sb2.append(", low?=");
            sb2.append(memoryInfo.lowMemory);
            sb2.append(" (threshold=");
            sb2.append(hm.i0(memoryInfo.threshold, false, false));
            sb2.append(")\nCurrent class: ");
            sb2.append(rha.w(rha.o()));
            sb2.append(", measured: ");
            sb2.append(rha.w(rha.u()));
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
            ProfileActivity.O2("video/avc", sb2);
            ProfileActivity.O2("video/hevc", sb2);
            ProfileActivity.O2("video/x-vnd.on2.vp8", sb2);
            ProfileActivity.O2("video/x-vnd.on2.vp9", sb2);
            this.c.showDialog(new ss8(this, this.c.getParentActivity(), sb2.toString()));
        } catch (Exception unused) {
        }
    }

    @Override // k99
    public final boolean d(int i, View view) {
        String str;
        int i2;
        char c;
        String str2;
        ProfileActivity profileActivity = this.c;
        int i3 = profileActivity.n4;
        if (i >= i3 && i < profileActivity.o4) {
            int i4 = i - i3;
            nc D0 = profileActivity.getMessagesController().D0();
            TL_agent.settings settingsVar = D0.d;
            if (settingsVar == null || i4 < 0 || i4 >= settingsVar.keys.size()) {
                return false;
            }
            String str3 = D0.d.keys.get(i4).provider;
            bw5 I = bw5.I(profileActivity, view);
            I.X(profileActivity.a.X0(view, false));
            I.w = false;
            I.i = (byte) 3;
            I.Y = 210;
            I.b(R.drawable.msg_cancel, nd6.M0(2131751531, null), new lr8(D0, str3, (byte) 2), true);
            I.a0();
            return true;
        }
        if (i != profileActivity.A3) {
            if (i >= profileActivity.C4 && i < profileActivity.D4) {
                boolean isEmpty = profileActivity.D2.isEmpty();
                ArrayList arrayList = profileActivity.Z4;
                return profileActivity.g(!isEmpty ? (TLRPC.ChatParticipant) arrayList.get(((Integer) profileActivity.D2.get(i - profileActivity.C4)).intValue()) : (TLRPC.ChatParticipant) arrayList.get(i - profileActivity.C4), true, false, view);
            }
            if (i != profileActivity.V2) {
                if (i == profileActivity.I3) {
                    profileActivity.S1(i, view);
                    return true;
                }
                if (profileActivity.T1(i, view)) {
                    return true;
                }
                return profileActivity.j3(view.getWidth() / 2.0f, (int) (view.getHeight() * 0.75f), i, view);
            }
            if (profileActivity.T1(i, view)) {
                return true;
            }
            TLRPC.UserFull userFull = profileActivity.w2;
            if (userFull == null) {
                return false;
            }
            try {
                hm.g(UserInfoActivity.d0(userFull.birthday));
                d41.b0(profileActivity).i(nd6.M0(2131753677, null)).j();
                return true;
            } catch (Exception e) {
                fd4.g(e, true);
                return true;
            }
        }
        int i5 = this.a + 1;
        this.a = i5;
        if (i5 < 2) {
            boolean z = f21.a;
            try {
                Toast.makeText(profileActivity.getParentActivity(), nd6.M0(2131751558, "DebugMenuLongPress"), 0).show();
                return true;
            } catch (Exception e2) {
                fd4.g(e2, true);
                return true;
            }
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
        String M0 = nd6.M0(2131751579, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        String M02 = nd6.M0(2131751562, null);
        String M03 = nd6.M0(2131751556, null);
        String M04 = nd6.M0(2131751555, null);
        String M05 = nd6.M0(2131751554, null);
        boolean z2 = f21.a;
        if (rha.v0) {
            str = "DebugMenuDisableCamera";
            i2 = 2131751573;
        } else {
            str = "DebugMenuEnableCamera";
            i2 = 2131751565;
        }
        String M06 = nd6.M0(i2, str);
        String M07 = nd6.M0(2131751576, "DebugMenuClearMediaCache");
        String M08 = nd6.M0(2131751578, null);
        a.t();
        a.m();
        String M09 = nd6.M0(2131751577, "DebugMenuCheckAppUpdate");
        String M010 = nd6.M0(2131751557, "DebugMenuReadAllDialogs");
        String M011 = nd6.M0(2131751574, null);
        String M012 = nd6.M0(rha.F0 ? 2131751571 : 2131751563, null);
        hm.P1();
        String N0 = nd6.N0(jt3.g0(profileActivity.getParentActivity()) ? "DebugMenuDualOff" : "DebugMenuDualOn");
        String str4 = rha.Y ? "back to TextureView in stories" : "use SurfaceView in stories";
        String str5 = !rha.a0 ? "Enable Invoice Payment" : "Disable Invoice Payment";
        String str6 = (!rha.e() || Build.VERSION.SDK_INT < 31) ? null : rha.X ? "back to cpu blur" : "use new gpu blur";
        String str7 = rha.s0 ? "Disabled adaptive browser colors" : "Enable adaptive browser colors";
        String str8 = rha.N0 ? "Disable video qualities debug" : "Enable video qualities debug";
        String str9 = str6;
        if (Build.VERSION.SDK_INT >= 28) {
            c = 28;
            str2 = nd6.M0(rha.R0 ? 2131751570 : 2131751553, null);
        } else {
            c = 28;
            str2 = null;
        }
        String str10 = !rha.m ? "Force Forum Tabs" : "Do Not Force Forum Tabs";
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
        charSequenceArr[24] = str4;
        charSequenceArr[25] = null;
        charSequenceArr[26] = str5;
        charSequenceArr[27] = null;
        charSequenceArr[c] = null;
        charSequenceArr[29] = "Clear Mini Apps Permissions and Files";
        charSequenceArr[30] = null;
        charSequenceArr[31] = str9;
        charSequenceArr[32] = str7;
        charSequenceArr[33] = str8;
        charSequenceArr[34] = str2;
        charSequenceArr[35] = "Reload app config";
        charSequenceArr[36] = str10;
        charSequenceArr[37] = "Make Memory Dump";
        charSequenceArr[38] = null;
        alertDialog$Builder.e(charSequenceArr, new oi((Object) this, (Object) this.b, (byte) 9));
        alertDialog$Builder.g(nd6.M0(2131752538, "Cancel"), null);
        profileActivity.showDialog(ieVar);
        return true;
    }
}
