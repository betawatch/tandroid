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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class ulf {
    public static long a;

    public static boolean a(ggc ggcVar) {
        plc plcVar = ggcVar.reason;
        if (!(plcVar instanceof qlc) && !(plcVar instanceof tlc)) {
            Iterator<String> it = mk7.w1(t9f.w0).c4.getStringSet("calls_access_hashes", Collections.EMPTY_SET).iterator();
            while (it.hasNext()) {
                String[] split = it.next().split(" ");
                if (split.length >= 2) {
                    if (split[0].equals(ggcVar.call_id + "")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void b(final k2d k2dVar, final bxb bxbVar, final String str, final g8c g8cVar, boolean z, final boolean z2, final boolean z3, final boolean z4, final Activity activity, final e eVar, final j5 j5Var, boolean z5, boolean z6, boolean z7) {
        oe2 i1;
        dxb P0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        dxb P02;
        ukc ukcVar;
        if (activity != null) {
            if (k2dVar == null && bxbVar == null) {
                return;
            }
            if (SystemClock.elapsedRealtime() - a >= (bxbVar != null ? ex7.d3 : 2000)) {
                if (z5 && bxbVar != null && !z4 && (P02 = mk7.w1(j5Var.a).P0(bxbVar.id)) != null && (ukcVar = P02.groupcall_default_join_as) != null) {
                    z26.z0(activity, -bxbVar.id, j5Var, new vp1(str, activity, bxbVar, k2dVar, mk7.w1(j5Var.a).n1(dc7.G1(ukcVar)), z2, z3, eVar, j5Var));
                    return;
                }
                if (z5 && bxbVar != null) {
                    z26.A0(activity, -bxbVar.id, j5Var, eVar, !z4 ? 1 : 0, null, new nlf(z4, activity, j5Var, bxbVar, str, k2dVar, z2, z3, eVar));
                    return;
                }
                if (z6 && !z && (g8cVar instanceof q8c) && bxbVar != null && (tL_chatAdminRights = bxbVar.admin_rights) != null && tL_chatAdminRights.anonymous && (!qe2.T(bxbVar) || bxbVar.megagroup)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = fj6.M0(qe2.W(bxbVar) ? 2131742857 : 2131742716, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = fj6.M0(qe2.W(bxbVar) ? 2131742887 : 2131742779, null);
                    alertDialog$Builder.j(fj6.M0(2131742852, null), new re() { // from class: plf
                        @Override // re
                        public final void u(ze zeVar2, int i) {
                            ulf.b(k2d.this, bxbVar, str, g8cVar, false, z2, z3, z4, activity, eVar, j5Var, false, false, false);
                        }
                    });
                    nu8.z(null, 2131752532, alertDialog$Builder, null);
                    return;
                }
                if (bxbVar != null && g8cVar != null && (P0 = mk7.w1(j5Var.a).P0(bxbVar.id)) != null) {
                    if (g8cVar instanceof q8c) {
                        llc llcVar = new llc();
                        P0.groupcall_default_join_as = llcVar;
                        llcVar.user_id = g8cVar.user_id;
                    } else if (g8cVar instanceof m8c) {
                        jlc jlcVar = new jlc();
                        P0.groupcall_default_join_as = jlcVar;
                        jlcVar.chat_id = g8cVar.chat_id;
                    } else if (g8cVar instanceof i8c) {
                        hlc hlcVar = new hlc();
                        P0.groupcall_default_join_as = hlcVar;
                        hlcVar.channel_id = g8cVar.channel_id;
                    }
                    boolean z8 = P0 instanceof yxb;
                    int i = P0.flags;
                    if (z8) {
                        P0.flags = i | 32768;
                    } else {
                        P0.flags = i | 67108864;
                    }
                }
                if (bxbVar != null && !z4 && (i1 = mk7.w1(j5Var.a).i1(bxbVar.id, false, null)) != null && i1.k()) {
                    og5.O0((LaunchActivity) activity, j5Var, bxbVar, g8cVar, z, str);
                    return;
                }
                a = SystemClock.elapsedRealtime();
                Intent intent = new Intent(activity, (Class<?>) VoIPService.class);
                if (k2dVar != null) {
                    intent.putExtra("user_id", k2dVar.id);
                } else {
                    intent.putExtra("chat_id", bxbVar.id);
                    intent.putExtra("createGroupCall", z4);
                    intent.putExtra("hasFewPeers", z);
                    intent.putExtra("isRtmpStream", z7);
                    intent.putExtra("hash", str);
                    if (g8cVar != null) {
                        intent.putExtra("peerChannelId", g8cVar.channel_id);
                        intent.putExtra("peerChatId", g8cVar.chat_id);
                        intent.putExtra("peerUserId", g8cVar.user_id);
                        intent.putExtra("peerAccessHash", g8cVar.access_hash);
                    }
                }
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", true);
                intent.putExtra("video_call", z2);
                intent.putExtra("can_video_call", z3);
                intent.putExtra("account", t9f.w0);
                try {
                    activity.startService(intent);
                } catch (Throwable th) {
                    ug4.g(th, true);
                }
            }
        }
    }

    public static int c() {
        boolean z = bu3.q(0).N.f;
        boolean z2 = bu3.q(0).O.f;
        boolean z3 = bu3.q(0).P.f;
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
            if (z21.a) {
                ug4.l("Invalid call data saving preset configuration: " + z + "/" + z2 + "/" + z3);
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
        boolean z = z21.a;
        return new File(file, str.concat("_stats.log")).getAbsolutePath();
    }

    public static void f(k2d k2dVar, bxb bxbVar, String str, boolean z, boolean z2, boolean z3, Boolean bool, Activity activity, e eVar, j5 j5Var) {
        j5 j5Var2;
        char c;
        long j;
        String str2;
        int i;
        if (activity != null) {
            if (k2dVar == null && bxbVar == null) {
                return;
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance == null) {
                if (VoIPService.callIShouldHavePutIntoIntent == null) {
                    b(k2dVar, bxbVar, str, null, false, z, z2, z3, activity, eVar, j5Var, bool != null ? bool.booleanValue() : true, true, false);
                    return;
                }
                return;
            }
            long j2 = k2dVar != null ? k2dVar.id : -bxbVar.id;
            long callerId = sharedInstance.getCallerId();
            if (callerId == j2) {
                j5Var2 = j5Var;
                if (sharedInstance.getAccount() == j5Var2.a) {
                    if (k2dVar != null || !(activity instanceof LaunchActivity)) {
                        activity.startActivity(new Intent(activity, (Class<?>) LaunchActivity.class).setAction(k2dVar != null ? "voip" : "voip_chat"));
                        return;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        sharedInstance.setGroupCallHash(str);
                    }
                    og5.O0((LaunchActivity) activity, j5.a(t9f.w0), null, null, false, null);
                    return;
                }
            } else {
                j5Var2 = j5Var;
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
                        long n = gj3.n(((u3c) sharedInstance.groupCall.d.n(i2)).peer);
                        if (n != t9f.h(account).e()) {
                            i3++;
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append(gj3.r(account, n));
                            if (i3 >= 2) {
                                break;
                            }
                        }
                        i2 = i4 + 1;
                    }
                    if (i3 < sharedInstance.groupCall.d.m() - 1) {
                        sb.append(fj6.G((sharedInstance.groupCall.d.m() - 1) - i3, "AndOther", new Object[0]));
                    }
                } else {
                    j = 0;
                }
                i = j2 > j ? 2131742677 : 2131742676;
                str2 = sb.toString();
            } else {
                c = 1;
                j = 0;
                if (callerId > 0) {
                    k2d user = sharedInstance.getUser();
                    str2 = jx2.m(0, user.first_name, user.last_name);
                    i = j2 > 0 ? 2131742683 : 2131742682;
                } else {
                    str2 = sharedInstance.getChat().title;
                    i = j2 > 0 ? 2131742679 : 2131742680;
                }
            }
            String m = k2dVar != null ? jx2.m(0, k2dVar.first_name, k2dVar.last_name) : bxbVar.title;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            String M0 = fj6.M0(callerId < j ? 2131742678 : 2131742681, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            Object[] objArr = new Object[2];
            objArr[0] = str2;
            objArr[c] = m;
            zeVar.X = nm.X2(fj6.a0(null, null, i, objArr));
            alertDialog$Builder.j(fj6.M0(2131747363, null), new nlf(k2dVar, bxbVar, str, z, z2, z3, activity, eVar, j5Var2));
            nu8.z(null, 2131752532, alertDialog$Builder, null);
        }
    }

    public static void g(Activity activity, int i, y6c y6cVar, boolean z, r3c r3cVar, HashSet hashSet) {
        if (activity == null) {
            return;
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(new da5(activity, i, y6cVar, z, r3cVar, hashSet));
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
        SerializedData serializedData = new SerializedData(y6cVar.getObjectSize());
        y6cVar.serializeToStream(serializedData);
        intent.putExtra("joinConference", serializedData.toByteArray());
        if (r3cVar != null) {
            SerializedData serializedData2 = new SerializedData(r3cVar.getObjectSize());
            r3cVar.serializeToStream(serializedData2);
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
            ug4.g(th, true);
        }
    }

    public static void h(Activity activity, Runnable runnable, int i) {
        boolean z = i == 102;
        if (!activity.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO") || (z && !activity.shouldShowRequestPermissionRationale("android.permission.CAMERA"))) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            SpannableStringBuilder X2 = nm.X2(fj6.M0(z ? 2131742694 : 2131742693, null));
            ze zeVar = alertDialog$Builder.a;
            zeVar.X = X2;
            alertDialog$Builder.j(fj6.M0(2131745018, null), new hg(activity, (byte) 4));
            alertDialog$Builder.g(fj6.M0(2131751695, null), null);
            zeVar.setOnDismissListener(new dg(runnable, (byte) 3));
            int i2 = z ? R.raw.permission_request_camera : R.raw.permission_request_microphone;
            int i3 = yle.F5;
            alertDialog$Builder.l(i2, 72, yle.v0(null, i3, false), null);
            alertDialog$Builder.m(i3, null);
            alertDialog$Builder.o();
        }
    }

    public static void i(Activity activity) {
        final SharedPreferences g1 = mk7.g1();
        final byte b = 1;
        LinearLayout m = sh4.m(activity, 1);
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 15.0f);
        textView.setText("Please only change these settings if you know exactly what they do.");
        ane.X(textView, yle.d5, null);
        m.addView(textView, euh.k(16.0f, 8.0f, 16.0f, 8.0f, -1, -2));
        final tie tieVar = new tie(activity);
        final byte b2 = 0;
        tieVar.f("Force TCP", g1.getBoolean("dbg_force_tcp_in_calls", false), false);
        tieVar.setOnClickListener(new View.OnClickListener() { // from class: qlf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                tie tieVar2 = tieVar;
                SharedPreferences sharedPreferences = g1;
                switch (b3) {
                    case 0:
                        boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        boolean z2 = !z;
                        edit.putBoolean("dbg_force_tcp_in_calls", z2);
                        edit.commit();
                        tieVar2.setChecked(z2);
                        break;
                    case 1:
                        boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                        SharedPreferences.Editor edit2 = sharedPreferences.edit();
                        boolean z4 = !z3;
                        edit2.putBoolean("dbg_dump_call_stats", z4);
                        edit2.commit();
                        tieVar2.setChecked(z4);
                        break;
                    default:
                        boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                        SharedPreferences.Editor edit3 = sharedPreferences.edit();
                        boolean z6 = !z5;
                        edit3.putBoolean("dbg_force_connection_service", z6);
                        edit3.commit();
                        tieVar2.setChecked(z6);
                        break;
                }
            }
        });
        m.addView(tieVar);
        if (z21.a) {
            final tie tieVar2 = new tie(activity);
            tieVar2.f("Dump detailed stats", g1.getBoolean("dbg_dump_call_stats", false), false);
            tieVar2.setOnClickListener(new View.OnClickListener() { // from class: qlf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b;
                    tie tieVar22 = tieVar2;
                    SharedPreferences sharedPreferences = g1;
                    switch (b3) {
                        case 0:
                            boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            boolean z2 = !z;
                            edit.putBoolean("dbg_force_tcp_in_calls", z2);
                            edit.commit();
                            tieVar22.setChecked(z2);
                            break;
                        case 1:
                            boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            boolean z4 = !z3;
                            edit2.putBoolean("dbg_dump_call_stats", z4);
                            edit2.commit();
                            tieVar22.setChecked(z4);
                            break;
                        default:
                            boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                            SharedPreferences.Editor edit3 = sharedPreferences.edit();
                            boolean z6 = !z5;
                            edit3.putBoolean("dbg_force_connection_service", z6);
                            edit3.commit();
                            tieVar22.setChecked(z6);
                            break;
                    }
                }
            });
            m.addView(tieVar2);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            final tie tieVar3 = new tie(activity);
            tieVar3.f("Enable ConnectionService", g1.getBoolean("dbg_force_connection_service", false), false);
            final byte b3 = 2;
            tieVar3.setOnClickListener(new View.OnClickListener() { // from class: qlf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    tie tieVar22 = tieVar3;
                    SharedPreferences sharedPreferences = g1;
                    switch (b32) {
                        case 0:
                            boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            boolean z2 = !z;
                            edit.putBoolean("dbg_force_tcp_in_calls", z2);
                            edit.commit();
                            tieVar22.setChecked(z2);
                            break;
                        case 1:
                            boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            boolean z4 = !z3;
                            edit2.putBoolean("dbg_dump_call_stats", z4);
                            edit2.commit();
                            tieVar22.setChecked(z4);
                            break;
                        default:
                            boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                            SharedPreferences.Editor edit3 = sharedPreferences.edit();
                            boolean z6 = !z5;
                            edit3.putBoolean("dbg_force_connection_service", z6);
                            edit3.commit();
                            tieVar22.setChecked(z6);
                            break;
                    }
                }
            });
            m.addView(tieVar3);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        alertDialog$Builder.a.V = fj6.M0(2131751568, null);
        alertDialog$Builder.n(m);
        alertDialog$Builder.o();
    }

    public static void j(Activity activity, ggc ggcVar) {
        Iterator<String> it = mk7.w1(t9f.w0).c4.getStringSet("calls_access_hashes", Collections.EMPTY_SET).iterator();
        while (it.hasNext()) {
            String[] split = it.next().split(" ");
            if (split.length >= 2) {
                if (split[0].equals(ggcVar.call_id + "")) {
                    try {
                        k(activity, null, ggcVar.video, ggcVar.call_id, Long.parseLong(split[1]), t9f.w0, true);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
            }
        }
    }

    public static void k(final Activity activity, zff zffVar, boolean z, final long j, final long j2, final int i, final boolean z2) {
        File file;
        String str;
        String str2;
        String M0;
        String str3;
        boolean z3 = z21.a;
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
        LinearLayout m = sh4.m(activity, 1);
        int M = nm.M(16.0f);
        m.setPadding(M, M, M, 0);
        final TextView textView = new TextView(activity);
        textView.setTextSize(2, 16.0f);
        ane.X(textView, yle.d5, null);
        y69.p(textView, 17, null, 2131742666);
        m.addView(textView);
        final qj0 qj0Var = new qj0(activity);
        qj0Var.c = new Paint();
        qj0Var.d = (byte) 5;
        qj0Var.e = 0;
        qj0Var.a = BitmapFactory.decodeResource(qj0Var.getResources(), R.drawable.ic_rating_star_filled).extractAlpha();
        qj0Var.b = BitmapFactory.decodeResource(qj0Var.getResources(), R.drawable.ic_rating_star).extractAlpha();
        m.addView(qj0Var, euh.t(-2, -2, 1, 0, 16, 0, 0));
        final LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        z20 z20Var = new z20((byte) 17);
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
                oi2 oi2Var = new oi2(activity, i2);
                oi2Var.setClipToPadding(false);
                oi2Var.setTag(strArr[i3]);
                switch (i3) {
                    case 0:
                        M0 = fj6.M0(2131745947, null);
                        str3 = M0;
                        break;
                    case 1:
                        M0 = fj6.M0(2131745946, null);
                        str3 = M0;
                        break;
                    case 2:
                        M0 = fj6.M0(2131745952, null);
                        str3 = M0;
                        break;
                    case 3:
                        M0 = fj6.M0(2131745950, null);
                        str3 = M0;
                        break;
                    case 4:
                        M0 = fj6.M0(2131745951, null);
                        str3 = M0;
                        break;
                    case 5:
                        M0 = fj6.M0(2131745954, null);
                        str3 = M0;
                        break;
                    case 6:
                        M0 = fj6.M0(2131745949, null);
                        str3 = M0;
                        break;
                    case 7:
                        M0 = fj6.M0(2131745948, null);
                        str3 = M0;
                        break;
                    case 8:
                        M0 = fj6.M0(2131745953, null);
                        str3 = M0;
                        break;
                    default:
                        str3 = null;
                        break;
                }
                oi2Var.e(str3, null, false, false, false);
                oi2Var.setOnClickListener(z20Var);
                oi2Var.setTag(strArr[i3]);
                linearLayout.addView(oi2Var);
            }
            i3++;
            i2 = 1;
        }
        m.addView(linearLayout, euh.k(-8.0f, 0.0f, -8.0f, 0.0f, -1, -2));
        linearLayout.setVisibility(8);
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        editTextBoldCursor.setHint(fj6.M0(2131742817, null));
        editTextBoldCursor.setInputType(147457);
        ane.X(editTextBoldCursor, yle.d5, null);
        ane.D(editTextBoldCursor, yle.n5, null);
        editTextBoldCursor.setBackground(null);
        ane.F(editTextBoldCursor, yle.o5, yle.p5, yle.k7, null);
        editTextBoldCursor.setPadding(0, nm.M(4.0f), 0, nm.M(4.0f));
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setVisibility(8);
        m.addView(editTextBoldCursor, euh.k(8.0f, 8.0f, 8.0f, 0.0f, -1, -2));
        final boolean[] zArr = {true};
        final oi2 oi2Var2 = new oi2(activity, 1);
        hge hgeVar = new hge(zArr, oi2Var2, (byte) 18);
        oi2Var2.e(fj6.M0(2131752547, null), null, true, false, false);
        oi2Var2.setClipToPadding(false);
        oi2Var2.setOnClickListener(hgeVar);
        m.addView(oi2Var2, euh.k(-8.0f, 0.0f, -8.0f, 0.0f, -1, -2));
        final TextView textView2 = new TextView(activity);
        textView2.setTextSize(2, 14.0f);
        nu8.y(textView2, yle.l5, null, null, 2131752546);
        textView2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        textView2.setOnClickListener(hgeVar);
        m.addView(textView2);
        oi2Var2.setVisibility(8);
        textView2.setVisibility(8);
        if (!file4.exists()) {
            zArr[0] = false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        alertDialog$Builder.a.V = fj6.M0(2131752557, null);
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(fj6.M0(2131745163, null), new xha((byte) 7));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        alertDialog$Builder.a.setOnDismissListener(new jk8(zffVar, (byte) 17));
        final ze zeVar = alertDialog$Builder.a;
        if (z21.a && file4.exists()) {
            wkf wkfVar = new wkf(activity, file4, (byte) 1);
            zeVar.v0 = "Send log";
            zeVar.w0 = wkfVar;
        }
        zeVar.show();
        zeVar.getWindow().setSoftInputMode(3);
        final View d = zeVar.d(-1);
        d.setEnabled(false);
        qj0Var.setOnRatingChangeListener(new eo0(d));
        d.setOnClickListener(new View.OnClickListener() { // from class: mlf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                qj0 qj0Var2 = qj0.this;
                int rating = qj0Var2.getRating();
                LinearLayout linearLayout2 = linearLayout;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                File file5 = file4;
                ze zeVar2 = zeVar;
                if (rating < 4) {
                    int[] iArr2 = iArr;
                    if (iArr2[0] != 1) {
                        iArr2[0] = 1;
                        qj0Var2.setVisibility(8);
                        textView.setVisibility(8);
                        zeVar2.setTitle(fj6.M0(2131752548, null));
                        editTextBoldCursor2.setVisibility(0);
                        if (file5.exists()) {
                            oi2Var2.setVisibility(0);
                            textView2.setVisibility(0);
                        }
                        linearLayout2.setVisibility(0);
                        ((TextView) d).setText(fj6.M0(2131745163, null).toUpperCase());
                        return;
                    }
                }
                int i4 = t9f.w0;
                sbe sbeVar = new sbe();
                sbeVar.rating = qj0Var2.getRating();
                ArrayList arrayList = new ArrayList();
                for (int i5 = 0; i5 < linearLayout2.getChildCount(); i5++) {
                    oi2 oi2Var3 = (oi2) linearLayout2.getChildAt(i5);
                    if (oi2Var3.b()) {
                        arrayList.add("#" + oi2Var3.getTag());
                    }
                }
                if (sbeVar.rating < 5) {
                    sbeVar.comment = editTextBoldCursor2.getText().toString();
                } else {
                    sbeVar.comment = "";
                }
                boolean isEmpty = arrayList.isEmpty();
                boolean[] zArr2 = zArr;
                if (!isEmpty && !zArr2[0]) {
                    sbeVar.comment += " " + TextUtils.join(" ", arrayList);
                }
                u8c u8cVar = new u8c();
                sbeVar.peer = u8cVar;
                u8cVar.access_hash = j2;
                u8cVar.id = j;
                sbeVar.user_initiative = z2;
                ConnectionsManager.getInstance(i).sendRequest(sbeVar, new av(i4, zArr2, file5, sbeVar, arrayList, activity));
                zeVar2.dismiss();
            }
        });
    }

    public static void l(bxb bxbVar, String str, boolean z, Boolean bool, Activity activity, e eVar, j5 j5Var) {
        if (activity == null) {
            return;
        }
        if (ConnectionsManager.getInstance(t9f.w0).getConnectionState() == 3) {
            f(null, bxbVar, str, false, false, z, bool, activity, eVar, j5Var);
            return;
        }
        byte b = 0;
        boolean z2 = Settings.System.getInt(activity.getContentResolver(), "airplane_mode_on", 0) != 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M0 = fj6.M0(z2 ? 2131742686 : 2131742684, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(z2 ? 2131742765 : 2131742766, null);
        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
        if (z2) {
            Intent intent = new Intent("android.settings.AIRPLANE_MODE_SETTINGS");
            if (intent.resolveActivity(activity.getPackageManager()) != null) {
                alertDialog$Builder.h(fj6.M0(2131742685, null), new rlf(activity, intent, b));
            }
        }
        try {
            alertDialog$Builder.o();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m(k2d k2dVar, boolean z, boolean z2, Activity activity, l2d l2dVar, j5 j5Var) {
        int i;
        if (j5Var == null) {
            if (mk7.w1(t9f.w0).B2()) {
                i = t9f.w0;
                csg.b(i);
                return;
            }
            if (l2dVar == null && l2dVar.phone_calls_private) {
                qk.i0(activity, j5Var.a, k2dVar.id);
                return;
            }
            if (ConnectionsManager.getInstance(t9f.w0).getConnectionState() != 3) {
                ArrayList arrayList = new ArrayList();
                if (activity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                    arrayList.add("android.permission.RECORD_AUDIO");
                }
                if (z && activity.checkSelfPermission("android.permission.CAMERA") != 0) {
                    arrayList.add("android.permission.CAMERA");
                }
                if (arrayList.isEmpty()) {
                    f(k2dVar, null, null, z, z2, false, null, activity, null, j5Var);
                    return;
                } else {
                    activity.requestPermissions((String[]) arrayList.toArray(new String[0]), z ? ex7.m1 : 101);
                    return;
                }
            }
            byte b = 1;
            boolean z3 = Settings.System.getInt(activity.getContentResolver(), "airplane_mode_on", 0) != 0;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            String M0 = fj6.M0(z3 ? 2131742686 : 2131742684, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(z3 ? 2131742687 : 2131742688, null);
            alertDialog$Builder.j(fj6.M0(2131747363, null), null);
            if (z3) {
                Intent intent = new Intent("android.settings.AIRPLANE_MODE_SETTINGS");
                if (intent.resolveActivity(activity.getPackageManager()) != null) {
                    alertDialog$Builder.h(fj6.M0(2131742685, null), new rlf(activity, intent, b));
                }
            }
            try {
                alertDialog$Builder.o();
                return;
            } catch (Exception e) {
                ug4.g(e, true);
                return;
            }
        }
        int i2 = j5Var.a;
        if (mk7.w1(i2).B2()) {
            i = i2;
            csg.b(i);
            return;
        }
        if (l2dVar == null) {
        }
        if (ConnectionsManager.getInstance(t9f.w0).getConnectionState() != 3) {
        }
    }
}
