// default package

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.BitmapFactory;
import android.graphics.Paint;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class pei {
    public static long a;

    public static boolean a(rcc rccVar) {
        aoc aocVar = rccVar.reason;
        if (!(aocVar instanceof boc) && !(aocVar instanceof eoc)) {
            Iterator<String> it = gg7.w1(zhf.w0).c4.getStringSet("calls_access_hashes", Collections.EMPTY_SET).iterator();
            while (it.hasNext()) {
                String[] split = it.next().split(" ");
                if (split.length >= 2) {
                    if (split[0].equals(rccVar.call_id + "")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void b(final s8d s8dVar, final iqb iqbVar, final String str, final h4c h4cVar, boolean z, final boolean z2, final boolean z3, final boolean z4, final Activity activity, final e eVar, final l5 l5Var, boolean z5, boolean z6, boolean z7) {
        ed2 i1;
        lqb P0;
        jqb jqbVar;
        lqb P02;
        bnc bncVar;
        if (activity != null) {
            if (s8dVar == null && iqbVar == null) {
                return;
            }
            if (SystemClock.elapsedRealtime() - a >= (iqbVar != null ? ws7.d3 : 2000)) {
                if (z5 && iqbVar != null && !z4 && (P02 = gg7.w1(l5Var.a).P0(iqbVar.id)) != null && (bncVar = P02.groupcall_default_join_as) != null) {
                    oz5.y0(activity, -iqbVar.id, l5Var, new dp1(str, activity, iqbVar, s8dVar, gg7.w1(l5Var.a).n1(z77.G1(bncVar)), z2, z3, eVar, l5Var));
                    return;
                }
                if (z5 && iqbVar != null) {
                    oz5.z0(activity, -iqbVar.id, l5Var, eVar, !z4 ? 1 : 0, null, new qtf(z4, activity, l5Var, iqbVar, str, s8dVar, z2, z3, eVar));
                    return;
                }
                if (z6 && !z && (h4cVar instanceof r4c) && iqbVar != null && (jqbVar = iqbVar.admin_rights) != null && jqbVar.anonymous && (!gd2.T(iqbVar) || iqbVar.megagroup)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = rf6.M0(gd2.W(iqbVar) ? 2131742855 : 2131742714, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = rf6.M0(gd2.W(iqbVar) ? 2131742885 : 2131742777, null);
                    alertDialog$Builder.j(rf6.M0(2131742850, null), new te() { // from class: stf
                        @Override // te
                        public final void q(bf bfVar2, int i) {
                            pei.b(s8d.this, iqbVar, str, h4cVar, false, z2, z3, z4, activity, eVar, l5Var, false, false, false);
                        }
                    });
                    qp8.z(null, 2131752532, alertDialog$Builder, null);
                    return;
                }
                if (iqbVar != null && h4cVar != null && (P0 = gg7.w1(l5Var.a).P0(iqbVar.id)) != null) {
                    if (h4cVar instanceof r4c) {
                        wnc wncVar = new wnc();
                        P0.groupcall_default_join_as = wncVar;
                        wncVar.user_id = h4cVar.user_id;
                    } else if (h4cVar instanceof n4c) {
                        unc uncVar = new unc();
                        P0.groupcall_default_join_as = uncVar;
                        uncVar.chat_id = h4cVar.chat_id;
                    } else if (h4cVar instanceof j4c) {
                        snc sncVar = new snc();
                        P0.groupcall_default_join_as = sncVar;
                        sncVar.channel_id = h4cVar.channel_id;
                    }
                    boolean z8 = P0 instanceof lrb;
                    int i = P0.flags;
                    if (z8) {
                        P0.flags = i | 32768;
                    } else {
                        P0.flags = i | 67108864;
                    }
                }
                if (iqbVar != null && !z4 && (i1 = gg7.w1(l5Var.a).i1(iqbVar.id, false, null)) != null && i1.k()) {
                    rd5.O0((LaunchActivity) activity, l5Var, iqbVar, h4cVar, z, str);
                    return;
                }
                a = SystemClock.elapsedRealtime();
                Intent intent = new Intent(activity, (Class<?>) VoIPService.class);
                if (s8dVar != null) {
                    intent.putExtra("user_id", s8dVar.id);
                } else {
                    intent.putExtra("chat_id", iqbVar.id);
                    intent.putExtra("createGroupCall", z4);
                    intent.putExtra("hasFewPeers", z);
                    intent.putExtra("isRtmpStream", z7);
                    intent.putExtra("hash", str);
                    if (h4cVar != null) {
                        intent.putExtra("peerChannelId", h4cVar.channel_id);
                        intent.putExtra("peerChatId", h4cVar.chat_id);
                        intent.putExtra("peerUserId", h4cVar.user_id);
                        intent.putExtra("peerAccessHash", h4cVar.access_hash);
                    }
                }
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", true);
                intent.putExtra("video_call", z2);
                intent.putExtra("can_video_call", z3);
                intent.putExtra("account", zhf.w0);
                try {
                    activity.startService(intent);
                } catch (Throwable th) {
                    qe4.g(th, true);
                }
            }
        }
    }

    public static int c() {
        boolean z = ls3.q(0).N.f;
        boolean z2 = ls3.q(0).O.f;
        boolean z3 = ls3.q(0).P.f;
        if (z || z2 || z3) {
            if (z && !z2 && !z3) {
                return 3;
            }
            if (z && z2 && !z3) {
                return 1;
            }
            if (z && z2 && z3) {
                return 2;
            }
            if (n21.a) {
                qe4.l("Invalid call data saving preset configuration: " + z + "/" + z2 + "/" + z3);
            }
        }
        return 0;
    }

    public static String d(String str) {
        Calendar calendar = Calendar.getInstance();
        return new File(a.b.getExternalFilesDir(null), String.format(Locale.US, "logs/%02d_%02d_%04d_%02d_%02d_%02d_%s.txt", Integer.valueOf(calendar.get(5)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(11)), Integer.valueOf(calendar.get(12)), Integer.valueOf(calendar.get(13)), str)).getAbsolutePath();
    }

    public static String e(String str) {
        File file = new File(a.b.getCacheDir(), "voip_logs");
        if (!file.exists()) {
            file.mkdirs();
        }
        boolean z = n21.a;
        return new File(file, str.concat("_stats.log")).getAbsolutePath();
    }

    public static void f(s8d s8dVar, iqb iqbVar, String str, boolean z, boolean z2, boolean z3, Boolean bool, Activity activity, e eVar, l5 l5Var) {
        l5 l5Var2;
        char c;
        long j;
        String str2;
        int i;
        if (activity != null) {
            if (s8dVar == null && iqbVar == null) {
                return;
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance == null) {
                if (VoIPService.callIShouldHavePutIntoIntent == null) {
                    b(s8dVar, iqbVar, str, null, false, z, z2, z3, activity, eVar, l5Var, bool != null ? bool.booleanValue() : true, true, false);
                    return;
                }
                return;
            }
            long j2 = s8dVar != null ? s8dVar.id : -iqbVar.id;
            long callerId = sharedInstance.getCallerId();
            if (callerId == j2) {
                l5Var2 = l5Var;
                if (sharedInstance.getAccount() == l5Var2.a) {
                    if (s8dVar != null || !(activity instanceof LaunchActivity)) {
                        activity.startActivity(new Intent(activity, (Class<?>) LaunchActivity.class).setAction(s8dVar != null ? "voip" : "voip_chat"));
                        return;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        sharedInstance.setGroupCallHash(str);
                    }
                    rd5.O0((LaunchActivity) activity, l5.a(zhf.w0), null, null, false, null);
                    return;
                }
            } else {
                l5Var2 = l5Var;
            }
            if (sharedInstance.isConference()) {
                StringBuilder sb = new StringBuilder();
                c = 1;
                if (sharedInstance.groupCall != null) {
                    int account = sharedInstance.getAccount();
                    int i2 = 0;
                    int i3 = 0;
                    j = 0;
                    while (i2 < sharedInstance.groupCall.d.m()) {
                        int i4 = i2;
                        long n = nth.n(((xyb) sharedInstance.groupCall.d.n(i2)).peer);
                        if (n != zhf.h(account).e()) {
                            i3++;
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append(nth.r(account, n));
                            if (i3 >= 2) {
                                break;
                            }
                        }
                        i2 = i4 + 1;
                    }
                    if (i3 < sharedInstance.groupCall.d.m() - 1) {
                        sb.append(rf6.G((sharedInstance.groupCall.d.m() - 1) - i3, "AndOther", new Object[0]));
                    }
                } else {
                    j = 0;
                }
                i = j2 > j ? 2131742675 : 2131742674;
                str2 = sb.toString();
            } else {
                c = 1;
                j = 0;
                if (callerId > 0) {
                    s8d user = sharedInstance.getUser();
                    str2 = uv2.m(0, user.first_name, user.last_name);
                    i = j2 > 0 ? 2131742681 : 2131742680;
                } else {
                    str2 = sharedInstance.getChat().title;
                    i = j2 > 0 ? 2131742677 : 2131742678;
                }
            }
            String m = s8dVar != null ? uv2.m(0, s8dVar.first_name, s8dVar.last_name) : iqbVar.title;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            String M0 = rf6.M0(callerId < j ? 2131742676 : 2131742679, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            Object[] objArr = new Object[2];
            objArr[0] = str2;
            objArr[c] = m;
            bfVar.X = pm.X2(rf6.a0(null, null, i, objArr));
            alertDialog$Builder.j(rf6.M0(2131747363, null), new qtf(s8dVar, iqbVar, str, z, z2, z3, activity, eVar, l5Var2));
            qp8.z(null, 2131752532, alertDialog$Builder, null);
        }
    }

    public static void g(Activity activity, int i, c2c c2cVar, boolean z, tyb tybVar, HashSet hashSet) {
        if (activity == null) {
            return;
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(new j75(activity, i, c2cVar, z, tybVar, hashSet));
            return;
        }
        a = SystemClock.elapsedRealtime();
        Intent intent = new Intent(activity, (Class<?>) VoIPService.class);
        intent.putExtra("chat_id", 0L);
        int i2 = 0;
        intent.putExtra("createGroupCall", false);
        intent.putExtra("hasFewPeers", false);
        intent.putExtra("isRtmpStream", false);
        intent.putExtra("hash", (String) null);
        intent.putExtra("is_outgoing", true);
        intent.putExtra("start_incall_activity", true);
        intent.putExtra("video_call", false);
        SerializedData serializedData = new SerializedData(c2cVar.getObjectSize());
        c2cVar.serializeToStream(serializedData);
        intent.putExtra("joinConference", serializedData.toByteArray());
        if (tybVar != null) {
            SerializedData serializedData2 = new SerializedData(tybVar.getObjectSize());
            tybVar.serializeToStream(serializedData2);
            intent.putExtra("joinConferenceCall", serializedData2.toByteArray());
        }
        if (hashSet != null) {
            long[] jArr = new long[hashSet.size()];
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                jArr[i2] = ((Long) it.next()).longValue();
                i2++;
            }
            intent.putExtra("inviteUsers", jArr);
        }
        intent.putExtra("account", i);
        intent.putExtra("video_call", z);
        intent.putExtra("can_video_call", true);
        try {
            activity.startService(intent);
        } catch (Throwable th) {
            qe4.g(th, true);
        }
    }

    public static void h(Activity activity, Runnable runnable, int i) {
        boolean z = i == 102;
        if (!activity.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO") || (z && !activity.shouldShowRequestPermissionRationale("android.permission.CAMERA"))) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            SpannableStringBuilder X2 = pm.X2(rf6.M0(z ? 2131742692 : 2131742691, null));
            bf bfVar = alertDialog$Builder.a;
            bfVar.X = X2;
            alertDialog$Builder.j(rf6.M0(2131745018, null), new ig(activity, (byte) 6));
            alertDialog$Builder.g(rf6.M0(2131751695, null), null);
            bfVar.setOnDismissListener(new fg(runnable, (byte) 3));
            int i2 = z ? R.raw.permission_request_camera : R.raw.permission_request_microphone;
            int i3 = ave.F5;
            alertDialog$Builder.l(i2, 72, ave.v0(null, i3, false), null);
            alertDialog$Builder.m(i3, null);
            alertDialog$Builder.o();
        }
    }

    public static void i(Activity activity) {
        final SharedPreferences g1 = gg7.g1();
        final byte b = 1;
        LinearLayout n = of4.n(activity, 1);
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 15.0f);
        textView.setText("Please only change these settings if you know exactly what they do.");
        bwe.X(textView, ave.d5, null);
        n.addView(textView, g2i.k(16.0f, 8.0f, 16.0f, 8.0f, -1, -2));
        final vre vreVar = new vre(activity);
        final byte b2 = 0;
        vreVar.f("Force TCP", g1.getBoolean("dbg_force_tcp_in_calls", false), false);
        vreVar.setOnClickListener(new View.OnClickListener() { // from class: ttf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                vre vreVar2 = vreVar;
                SharedPreferences sharedPreferences = g1;
                switch (b3) {
                    case 0:
                        boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        boolean z2 = !z;
                        edit.putBoolean("dbg_force_tcp_in_calls", z2);
                        edit.commit();
                        vreVar2.setChecked(z2);
                        break;
                    case 1:
                        boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                        SharedPreferences.Editor edit2 = sharedPreferences.edit();
                        boolean z4 = !z3;
                        edit2.putBoolean("dbg_dump_call_stats", z4);
                        edit2.commit();
                        vreVar2.setChecked(z4);
                        break;
                    default:
                        boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                        SharedPreferences.Editor edit3 = sharedPreferences.edit();
                        boolean z6 = !z5;
                        edit3.putBoolean("dbg_force_connection_service", z6);
                        edit3.commit();
                        vreVar2.setChecked(z6);
                        break;
                }
            }
        });
        n.addView(vreVar);
        if (n21.a) {
            final vre vreVar2 = new vre(activity);
            vreVar2.f("Dump detailed stats", g1.getBoolean("dbg_dump_call_stats", false), false);
            vreVar2.setOnClickListener(new View.OnClickListener() { // from class: ttf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b;
                    vre vreVar22 = vreVar2;
                    SharedPreferences sharedPreferences = g1;
                    switch (b3) {
                        case 0:
                            boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            boolean z2 = !z;
                            edit.putBoolean("dbg_force_tcp_in_calls", z2);
                            edit.commit();
                            vreVar22.setChecked(z2);
                            break;
                        case 1:
                            boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            boolean z4 = !z3;
                            edit2.putBoolean("dbg_dump_call_stats", z4);
                            edit2.commit();
                            vreVar22.setChecked(z4);
                            break;
                        default:
                            boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                            SharedPreferences.Editor edit3 = sharedPreferences.edit();
                            boolean z6 = !z5;
                            edit3.putBoolean("dbg_force_connection_service", z6);
                            edit3.commit();
                            vreVar22.setChecked(z6);
                            break;
                    }
                }
            });
            n.addView(vreVar2);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            final vre vreVar3 = new vre(activity);
            vreVar3.f("Enable ConnectionService", g1.getBoolean("dbg_force_connection_service", false), false);
            final byte b3 = 2;
            vreVar3.setOnClickListener(new View.OnClickListener() { // from class: ttf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    vre vreVar22 = vreVar3;
                    SharedPreferences sharedPreferences = g1;
                    switch (b32) {
                        case 0:
                            boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            boolean z2 = !z;
                            edit.putBoolean("dbg_force_tcp_in_calls", z2);
                            edit.commit();
                            vreVar22.setChecked(z2);
                            break;
                        case 1:
                            boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            boolean z4 = !z3;
                            edit2.putBoolean("dbg_dump_call_stats", z4);
                            edit2.commit();
                            vreVar22.setChecked(z4);
                            break;
                        default:
                            boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                            SharedPreferences.Editor edit3 = sharedPreferences.edit();
                            boolean z6 = !z5;
                            edit3.putBoolean("dbg_force_connection_service", z6);
                            edit3.commit();
                            vreVar22.setChecked(z6);
                            break;
                    }
                }
            });
            n.addView(vreVar3);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        alertDialog$Builder.a.V = rf6.M0(2131751568, null);
        alertDialog$Builder.n(n);
        alertDialog$Builder.o();
    }

    public static void j(Activity activity, rcc rccVar) {
        Iterator<String> it = gg7.w1(zhf.w0).c4.getStringSet("calls_access_hashes", Collections.EMPTY_SET).iterator();
        while (it.hasNext()) {
            String[] split = it.next().split(" ");
            if (split.length >= 2) {
                if (split[0].equals(rccVar.call_id + "")) {
                    try {
                        k(activity, null, rccVar.video, rccVar.call_id, Long.parseLong(split[1]), zhf.w0, true);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
            }
        }
    }

    public static void k(final Activity activity, tof tofVar, boolean z, final long j, final long j2, final int i, final boolean z2) {
        File file;
        String str;
        String str2;
        String M0;
        String str3;
        boolean z3 = n21.a;
        File file2 = new File(a.b.getExternalFilesDir(null), "logs");
        String[] list = file2.list();
        if (list != null) {
            for (String str4 : list) {
                if (str4.endsWith("voip" + j + ".txt")) {
                    file = new File(file2, str4);
                    break;
                }
            }
        }
        File file3 = new File(a.b.getCacheDir(), "voip_logs");
        if (!file3.exists()) {
            file3.mkdirs();
        }
        file = new File(file3, j + ".log");
        final File file4 = file;
        final int[] iArr = {0};
        int i2 = 1;
        LinearLayout n = of4.n(activity, 1);
        int M = pm.M(16.0f);
        n.setPadding(M, M, M, 0);
        final TextView textView = new TextView(activity);
        textView.setTextSize(2, 16.0f);
        bwe.X(textView, ave.d5, null);
        dd8.o(textView, 17, null, 2131742664);
        n.addView(textView);
        final kj0 kj0Var = new kj0(activity);
        kj0Var.c = new Paint();
        kj0Var.d = (byte) 5;
        kj0Var.e = 0;
        kj0Var.a = BitmapFactory.decodeResource(kj0Var.getResources(), R.drawable.ic_rating_star_filled).extractAlpha();
        kj0Var.b = BitmapFactory.decodeResource(kj0Var.getResources(), R.drawable.ic_rating_star).extractAlpha();
        n.addView(kj0Var, g2i.t(-2, -2, 1, 0, 16, 0, 0));
        final LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        u20 u20Var = new u20((byte) 17);
        if (z) {
            str = "distorted_video";
            str2 = "pixelated_video";
        } else {
            str = null;
            str2 = null;
        }
        String[] strArr = {str, str2, "echo", "noise", "interruptions", "distorted_speech", "silent_local", "silent_remote", "dropped"};
        int i3 = 0;
        while (i3 < 9) {
            if (strArr[i3] != null) {
                bh2 bh2Var = new bh2(activity, i2);
                bh2Var.setClipToPadding(false);
                bh2Var.setTag(strArr[i3]);
                switch (i3) {
                    case 0:
                        M0 = rf6.M0(2131745947, null);
                        str3 = M0;
                        break;
                    case 1:
                        M0 = rf6.M0(2131745946, null);
                        str3 = M0;
                        break;
                    case 2:
                        M0 = rf6.M0(2131745952, null);
                        str3 = M0;
                        break;
                    case 3:
                        M0 = rf6.M0(2131745950, null);
                        str3 = M0;
                        break;
                    case 4:
                        M0 = rf6.M0(2131745951, null);
                        str3 = M0;
                        break;
                    case 5:
                        M0 = rf6.M0(2131745954, null);
                        str3 = M0;
                        break;
                    case 6:
                        M0 = rf6.M0(2131745949, null);
                        str3 = M0;
                        break;
                    case 7:
                        M0 = rf6.M0(2131745948, null);
                        str3 = M0;
                        break;
                    case 8:
                        M0 = rf6.M0(2131745953, null);
                        str3 = M0;
                        break;
                    default:
                        str3 = null;
                        break;
                }
                bh2Var.e(str3, null, false, false, false);
                bh2Var.setOnClickListener(u20Var);
                bh2Var.setTag(strArr[i3]);
                linearLayout.addView(bh2Var);
            }
            i3++;
            i2 = 1;
        }
        n.addView(linearLayout, g2i.k(-8.0f, 0.0f, -8.0f, 0.0f, -1, -2));
        linearLayout.setVisibility(8);
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        editTextBoldCursor.setHint(rf6.M0(2131742815, null));
        editTextBoldCursor.setInputType(147457);
        bwe.X(editTextBoldCursor, ave.d5, null);
        bwe.D(editTextBoldCursor, ave.n5, null);
        editTextBoldCursor.setBackground(null);
        bwe.F(editTextBoldCursor, ave.o5, ave.p5, ave.k7, null);
        editTextBoldCursor.setPadding(0, pm.M(4.0f), 0, pm.M(4.0f));
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setVisibility(8);
        n.addView(editTextBoldCursor, g2i.k(8.0f, 8.0f, 8.0f, 0.0f, -1, -2));
        final boolean[] zArr = {true};
        final bh2 bh2Var2 = new bh2(activity, 1);
        kpe kpeVar = new kpe(zArr, bh2Var2, (byte) 17);
        bh2Var2.e(rf6.M0(2131752547, null), null, true, false, false);
        bh2Var2.setClipToPadding(false);
        bh2Var2.setOnClickListener(kpeVar);
        n.addView(bh2Var2, g2i.k(-8.0f, 0.0f, -8.0f, 0.0f, -1, -2));
        final TextView textView2 = new TextView(activity);
        textView2.setTextSize(2, 14.0f);
        qp8.y(textView2, ave.l5, null, null, 2131752546);
        textView2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        textView2.setOnClickListener(kpeVar);
        n.addView(textView2);
        bh2Var2.setVisibility(8);
        textView2.setVisibility(8);
        if (!file4.exists()) {
            zArr[0] = false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        alertDialog$Builder.a.V = rf6.M0(2131752557, null);
        alertDialog$Builder.n(n);
        alertDialog$Builder.j(rf6.M0(2131745163, null), new qba((byte) 7));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        alertDialog$Builder.a.setOnDismissListener(new of8(tofVar, (byte) 17));
        final bf bfVar = alertDialog$Builder.a;
        if (n21.a && file4.exists()) {
            vtf vtfVar = new vtf(activity, file4, (byte) 0);
            bfVar.v0 = "Send log";
            bfVar.w0 = vtfVar;
        }
        bfVar.show();
        bfVar.getWindow().setSoftInputMode(3);
        final View d = bfVar.d(-1);
        d.setEnabled(false);
        kj0Var.setOnRatingChangeListener(new yn0(d));
        d.setOnClickListener(new View.OnClickListener() { // from class: ptf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                kj0 kj0Var2 = kj0.this;
                int rating = kj0Var2.getRating();
                LinearLayout linearLayout2 = linearLayout;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                File file5 = file4;
                bf bfVar2 = bfVar;
                if (rating < 4) {
                    int[] iArr2 = iArr;
                    if (iArr2[0] != 1) {
                        iArr2[0] = 1;
                        kj0Var2.setVisibility(8);
                        textView.setVisibility(8);
                        bfVar2.setTitle(rf6.M0(2131752548, null));
                        editTextBoldCursor2.setVisibility(0);
                        if (file5.exists()) {
                            bh2Var2.setVisibility(0);
                            textView2.setVisibility(0);
                        }
                        linearLayout2.setVisibility(0);
                        ((TextView) d).setText(rf6.M0(2131745163, null).toUpperCase());
                        return;
                    }
                }
                int i4 = zhf.w0;
                tke tkeVar = new tke();
                tkeVar.rating = kj0Var2.getRating();
                ArrayList arrayList = new ArrayList();
                for (int i5 = 0; i5 < linearLayout2.getChildCount(); i5++) {
                    bh2 bh2Var3 = (bh2) linearLayout2.getChildAt(i5);
                    if (bh2Var3.b()) {
                        arrayList.add("#" + bh2Var3.getTag());
                    }
                }
                if (tkeVar.rating < 5) {
                    tkeVar.comment = editTextBoldCursor2.getText().toString();
                } else {
                    tkeVar.comment = "";
                }
                boolean isEmpty = arrayList.isEmpty();
                boolean[] zArr2 = zArr;
                if (!isEmpty && !zArr2[0]) {
                    tkeVar.comment += " " + TextUtils.join(" ", arrayList);
                }
                v4c v4cVar = new v4c();
                tkeVar.peer = v4cVar;
                v4cVar.access_hash = j2;
                v4cVar.id = j;
                tkeVar.user_initiative = z2;
                ConnectionsManager.getInstance(i).sendRequest(tkeVar, new bv(i4, zArr2, file5, tkeVar, arrayList, activity));
                bfVar2.dismiss();
            }
        });
    }

    public static void l(iqb iqbVar, String str, boolean z, Boolean bool, Activity activity, e eVar, l5 l5Var) {
        if (activity == null) {
            return;
        }
        if (ConnectionsManager.getInstance(zhf.w0).getConnectionState() == 3) {
            f(null, iqbVar, str, false, false, z, bool, activity, eVar, l5Var);
            return;
        }
        byte b = 0;
        boolean z2 = Settings.System.getInt(activity.getContentResolver(), "airplane_mode_on", 0) != 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M0 = rf6.M0(z2 ? 2131742684 : 2131742682, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(z2 ? 2131742763 : 2131742764, null);
        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
        if (z2) {
            Intent intent = new Intent("android.settings.AIRPLANE_MODE_SETTINGS");
            if (intent.resolveActivity(activity.getPackageManager()) != null) {
                alertDialog$Builder.h(rf6.M0(2131742683, null), new utf(activity, intent, b));
            }
        }
        try {
            alertDialog$Builder.o();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m(s8d s8dVar, boolean z, boolean z2, Activity activity, t8d t8dVar, l5 l5Var) {
        int i;
        if (l5Var == null) {
            if (gg7.w1(zhf.w0).B2()) {
                i = zhf.w0;
                rzg.b(i);
                return;
            }
            if (t8dVar == null && t8dVar.phone_calls_private) {
                sk.i0(activity, l5Var.a, s8dVar.id);
                return;
            }
            if (ConnectionsManager.getInstance(zhf.w0).getConnectionState() != 3) {
                ArrayList arrayList = new ArrayList();
                if (activity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                    arrayList.add("android.permission.RECORD_AUDIO");
                }
                if (z && activity.checkSelfPermission("android.permission.CAMERA") != 0) {
                    arrayList.add("android.permission.CAMERA");
                }
                if (arrayList.isEmpty()) {
                    f(s8dVar, null, null, z, z2, false, null, activity, null, l5Var);
                    return;
                } else {
                    activity.requestPermissions((String[]) arrayList.toArray(new String[0]), z ? ws7.m1 : 101);
                    return;
                }
            }
            byte b = 1;
            boolean z3 = Settings.System.getInt(activity.getContentResolver(), "airplane_mode_on", 0) != 0;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            String M0 = rf6.M0(z3 ? 2131742684 : 2131742682, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(z3 ? 2131742685 : 2131742686, null);
            alertDialog$Builder.j(rf6.M0(2131747363, null), null);
            if (z3) {
                Intent intent = new Intent("android.settings.AIRPLANE_MODE_SETTINGS");
                if (intent.resolveActivity(activity.getPackageManager()) != null) {
                    alertDialog$Builder.h(rf6.M0(2131742683, null), new utf(activity, intent, b));
                }
            }
            try {
                alertDialog$Builder.o();
                return;
            } catch (Exception e) {
                qe4.g(e, true);
                return;
            }
        }
        int i2 = l5Var.a;
        if (gg7.w1(i2).B2()) {
            i = i2;
            rzg.b(i);
            return;
        }
        if (t8dVar == null) {
        }
        if (ConnectionsManager.getInstance(zhf.w0).getConnectionState() != 3) {
        }
    }
}
