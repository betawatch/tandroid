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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class efi {
    public static long a;

    public static boolean a(lbc lbcVar) {
        ymc ymcVar = lbcVar.reason;
        if (!(ymcVar instanceof zmc) && !(ymcVar instanceof cnc)) {
            Iterator<String> it = rd7.w1(yhf.w0).c4.getStringSet("calls_access_hashes", Collections.EMPTY_SET).iterator();
            while (it.hasNext()) {
                String[] split = it.next().split(" ");
                if (split.length >= 2) {
                    if (split[0].equals(lbcVar.call_id + "")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void b(final w8d w8dVar, final jlb jlbVar, final String str, final r2c r2cVar, boolean z, final boolean z2, final boolean z3, final boolean z4, final Activity activity, final e eVar, final l5 l5Var, boolean z5, boolean z6, boolean z7) {
        jc2 i1;
        nlb P0;
        klb klbVar;
        nlb P02;
        ylc ylcVar;
        if (activity != null) {
            if (w8dVar == null && jlbVar == null) {
                return;
            }
            if (SystemClock.elapsedRealtime() - a >= (jlbVar != null ? jq7.d3 : 2000)) {
                if (z5 && jlbVar != null && !z4 && (P02 = rd7.w1(l5Var.a).P0(jlbVar.id)) != null && (ylcVar = P02.groupcall_default_join_as) != null) {
                    mx5.z0(activity, -jlbVar.id, l5Var, new wo1(str, activity, jlbVar, w8dVar, rd7.w1(l5Var.a).n1(n57.G1(ylcVar)), z2, z3, eVar, l5Var));
                    return;
                }
                if (z5 && jlbVar != null) {
                    mx5.A0(activity, -jlbVar.id, l5Var, eVar, !z4 ? 1 : 0, null, new otf(z4, activity, l5Var, jlbVar, str, w8dVar, z2, z3, eVar));
                    return;
                }
                if (z6 && !z && (r2cVar instanceof b3c) && jlbVar != null && (klbVar = jlbVar.admin_rights) != null && klbVar.anonymous && (!lc2.T(jlbVar) || jlbVar.megagroup)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = md6.M0(lc2.W(jlbVar) ? 2131742793 : 2131742652, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = md6.M0(lc2.W(jlbVar) ? 2131742823 : 2131742715, null);
                    alertDialog$Builder.j(md6.M0(2131742788, null), new te() { // from class: qtf
                        @Override // te
                        public final void r(bf bfVar2, int i) {
                            efi.b(w8d.this, jlbVar, str, r2cVar, false, z2, z3, z4, activity, eVar, l5Var, false, false, false);
                        }
                    });
                    qm8.z(null, 2131752532, alertDialog$Builder, null);
                    return;
                }
                if (jlbVar != null && r2cVar != null && (P0 = rd7.w1(l5Var.a).P0(jlbVar.id)) != null) {
                    if (r2cVar instanceof b3c) {
                        umc umcVar = new umc();
                        P0.groupcall_default_join_as = umcVar;
                        umcVar.user_id = r2cVar.user_id;
                    } else if (r2cVar instanceof x2c) {
                        smc smcVar = new smc();
                        P0.groupcall_default_join_as = smcVar;
                        smcVar.chat_id = r2cVar.chat_id;
                    } else if (r2cVar instanceof t2c) {
                        qmc qmcVar = new qmc();
                        P0.groupcall_default_join_as = qmcVar;
                        qmcVar.channel_id = r2cVar.channel_id;
                    }
                    boolean z8 = P0 instanceof rmb;
                    int i = P0.flags;
                    if (z8) {
                        P0.flags = i | 32768;
                    } else {
                        P0.flags = i | 67108864;
                    }
                }
                if (jlbVar != null && !z4 && (i1 = rd7.w1(l5Var.a).i1(jlbVar.id, false, null)) != null && i1.k()) {
                    vb5.O0((LaunchActivity) activity, l5Var, jlbVar, r2cVar, z, str);
                    return;
                }
                a = SystemClock.elapsedRealtime();
                Intent intent = new Intent(activity, (Class<?>) VoIPService.class);
                if (w8dVar != null) {
                    intent.putExtra("user_id", w8dVar.id);
                } else {
                    intent.putExtra("chat_id", jlbVar.id);
                    intent.putExtra("createGroupCall", z4);
                    intent.putExtra("hasFewPeers", z);
                    intent.putExtra("isRtmpStream", z7);
                    intent.putExtra("hash", str);
                    if (r2cVar != null) {
                        intent.putExtra("peerChannelId", r2cVar.channel_id);
                        intent.putExtra("peerChatId", r2cVar.chat_id);
                        intent.putExtra("peerUserId", r2cVar.user_id);
                        intent.putExtra("peerAccessHash", r2cVar.access_hash);
                    }
                }
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", true);
                intent.putExtra("video_call", z2);
                intent.putExtra("can_video_call", z3);
                intent.putExtra("account", yhf.w0);
                try {
                    activity.startService(intent);
                } catch (Throwable th) {
                    xc4.g(th, true);
                }
            }
        }
    }

    public static int c() {
        boolean z = cr3.q(0).N.f;
        boolean z2 = cr3.q(0).O.f;
        boolean z3 = cr3.q(0).P.f;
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
            if (i21.a) {
                xc4.l("Invalid call data saving preset configuration: " + z + "/" + z2 + "/" + z3);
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
        boolean z = i21.a;
        return new File(file, str.concat("_stats.log")).getAbsolutePath();
    }

    public static void f(w8d w8dVar, jlb jlbVar, String str, boolean z, boolean z2, boolean z3, Boolean bool, Activity activity, e eVar, l5 l5Var) {
        l5 l5Var2;
        char c;
        long j;
        String str2;
        int i;
        if (activity != null) {
            if (w8dVar == null && jlbVar == null) {
                return;
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance == null) {
                if (VoIPService.callIShouldHavePutIntoIntent == null) {
                    b(w8dVar, jlbVar, str, null, false, z, z2, z3, activity, eVar, l5Var, bool != null ? bool.booleanValue() : true, true, false);
                    return;
                }
                return;
            }
            long j2 = w8dVar != null ? w8dVar.id : -jlbVar.id;
            long callerId = sharedInstance.getCallerId();
            if (callerId == j2) {
                l5Var2 = l5Var;
                if (sharedInstance.getAccount() == l5Var2.a) {
                    if (w8dVar != null || !(activity instanceof LaunchActivity)) {
                        activity.startActivity(new Intent(activity, (Class<?>) LaunchActivity.class).setAction(w8dVar != null ? "voip" : "voip_chat"));
                        return;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        sharedInstance.setGroupCallHash(str);
                    }
                    vb5.O0((LaunchActivity) activity, l5.a(yhf.w0), null, null, false, null);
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
                        long n = pth.n(((pwb) sharedInstance.groupCall.d.n(i2)).peer);
                        if (n != yhf.h(account).e()) {
                            i3++;
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append(pth.r(account, n));
                            if (i3 >= 2) {
                                break;
                            }
                        }
                        i2 = i4 + 1;
                    }
                    if (i3 < sharedInstance.groupCall.d.m() - 1) {
                        sb.append(md6.G((sharedInstance.groupCall.d.m() - 1) - i3, "AndOther", new Object[0]));
                    }
                } else {
                    j = 0;
                }
                i = j2 > j ? 2131742613 : 2131742612;
                str2 = sb.toString();
            } else {
                c = 1;
                j = 0;
                if (callerId > 0) {
                    w8d user = sharedInstance.getUser();
                    str2 = wu2.m(0, user.first_name, user.last_name);
                    i = j2 > 0 ? 2131742619 : 2131742618;
                } else {
                    str2 = sharedInstance.getChat().title;
                    i = j2 > 0 ? 2131742615 : 2131742616;
                }
            }
            String m = w8dVar != null ? wu2.m(0, w8dVar.first_name, w8dVar.last_name) : jlbVar.title;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            String M0 = md6.M0(callerId < j ? 2131742614 : 2131742617, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            Object[] objArr = new Object[2];
            objArr[0] = str2;
            objArr[c] = m;
            bfVar.X = pm.X2(md6.a0(null, null, i, objArr));
            alertDialog$Builder.j(md6.M0(2131747363, null), new otf(w8dVar, jlbVar, str, z, z2, z3, activity, eVar, l5Var2));
            qm8.z(null, 2131752532, alertDialog$Builder, null);
        }
    }

    public static void g(Activity activity, int i, j0c j0cVar, boolean z, lwb lwbVar, HashSet hashSet) {
        if (activity == null) {
            return;
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(new n55(activity, i, j0cVar, z, lwbVar, hashSet));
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
        SerializedData serializedData = new SerializedData(j0cVar.getObjectSize());
        j0cVar.serializeToStream(serializedData);
        intent.putExtra("joinConference", serializedData.toByteArray());
        if (lwbVar != null) {
            SerializedData serializedData2 = new SerializedData(lwbVar.getObjectSize());
            lwbVar.serializeToStream(serializedData2);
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
            xc4.g(th, true);
        }
    }

    public static void h(Activity activity, Runnable runnable, int i) {
        boolean z = i == 102;
        if (!activity.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO") || (z && !activity.shouldShowRequestPermissionRationale("android.permission.CAMERA"))) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            SpannableStringBuilder X2 = pm.X2(md6.M0(z ? 2131742630 : 2131742629, null));
            bf bfVar = alertDialog$Builder.a;
            bfVar.X = X2;
            alertDialog$Builder.j(md6.M0(2131745018, null), new kg(activity, (byte) 6));
            alertDialog$Builder.g(md6.M0(2131751695, null), null);
            bfVar.setOnDismissListener(new hg(runnable, (byte) 3));
            int i2 = z ? R.raw.permission_request_camera : R.raw.permission_request_microphone;
            int i3 = eve.F5;
            alertDialog$Builder.l(i2, 72, eve.v0(null, i3, false), null);
            alertDialog$Builder.m(i3, null);
            alertDialog$Builder.o();
        }
    }

    public static void i(Activity activity) {
        final SharedPreferences g1 = rd7.g1();
        final byte b = 1;
        LinearLayout n = vd4.n(activity, 1);
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 15.0f);
        textView.setText("Please only change these settings if you know exactly what they do.");
        fwe.X(textView, eve.d5, null);
        n.addView(textView, f2i.k(16.0f, 8.0f, 16.0f, 8.0f, -1, -2));
        final ase aseVar = new ase(activity);
        final byte b2 = 0;
        aseVar.f("Force TCP", g1.getBoolean("dbg_force_tcp_in_calls", false), false);
        aseVar.setOnClickListener(new View.OnClickListener() { // from class: rtf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                ase aseVar2 = aseVar;
                SharedPreferences sharedPreferences = g1;
                switch (b3) {
                    case 0:
                        boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        boolean z2 = !z;
                        edit.putBoolean("dbg_force_tcp_in_calls", z2);
                        edit.commit();
                        aseVar2.setChecked(z2);
                        break;
                    case 1:
                        boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                        SharedPreferences.Editor edit2 = sharedPreferences.edit();
                        boolean z4 = !z3;
                        edit2.putBoolean("dbg_dump_call_stats", z4);
                        edit2.commit();
                        aseVar2.setChecked(z4);
                        break;
                    default:
                        boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                        SharedPreferences.Editor edit3 = sharedPreferences.edit();
                        boolean z6 = !z5;
                        edit3.putBoolean("dbg_force_connection_service", z6);
                        edit3.commit();
                        aseVar2.setChecked(z6);
                        break;
                }
            }
        });
        n.addView(aseVar);
        if (i21.a) {
            final ase aseVar2 = new ase(activity);
            aseVar2.f("Dump detailed stats", g1.getBoolean("dbg_dump_call_stats", false), false);
            aseVar2.setOnClickListener(new View.OnClickListener() { // from class: rtf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b;
                    ase aseVar22 = aseVar2;
                    SharedPreferences sharedPreferences = g1;
                    switch (b3) {
                        case 0:
                            boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            boolean z2 = !z;
                            edit.putBoolean("dbg_force_tcp_in_calls", z2);
                            edit.commit();
                            aseVar22.setChecked(z2);
                            break;
                        case 1:
                            boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            boolean z4 = !z3;
                            edit2.putBoolean("dbg_dump_call_stats", z4);
                            edit2.commit();
                            aseVar22.setChecked(z4);
                            break;
                        default:
                            boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                            SharedPreferences.Editor edit3 = sharedPreferences.edit();
                            boolean z6 = !z5;
                            edit3.putBoolean("dbg_force_connection_service", z6);
                            edit3.commit();
                            aseVar22.setChecked(z6);
                            break;
                    }
                }
            });
            n.addView(aseVar2);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            final ase aseVar3 = new ase(activity);
            aseVar3.f("Enable ConnectionService", g1.getBoolean("dbg_force_connection_service", false), false);
            final byte b3 = 2;
            aseVar3.setOnClickListener(new View.OnClickListener() { // from class: rtf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    ase aseVar22 = aseVar3;
                    SharedPreferences sharedPreferences = g1;
                    switch (b32) {
                        case 0:
                            boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            boolean z2 = !z;
                            edit.putBoolean("dbg_force_tcp_in_calls", z2);
                            edit.commit();
                            aseVar22.setChecked(z2);
                            break;
                        case 1:
                            boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            boolean z4 = !z3;
                            edit2.putBoolean("dbg_dump_call_stats", z4);
                            edit2.commit();
                            aseVar22.setChecked(z4);
                            break;
                        default:
                            boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                            SharedPreferences.Editor edit3 = sharedPreferences.edit();
                            boolean z6 = !z5;
                            edit3.putBoolean("dbg_force_connection_service", z6);
                            edit3.commit();
                            aseVar22.setChecked(z6);
                            break;
                    }
                }
            });
            n.addView(aseVar3);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        alertDialog$Builder.a.V = md6.M0(2131751568, null);
        alertDialog$Builder.n(n);
        alertDialog$Builder.o();
    }

    public static void j(Activity activity, lbc lbcVar) {
        Iterator<String> it = rd7.w1(yhf.w0).c4.getStringSet("calls_access_hashes", Collections.EMPTY_SET).iterator();
        while (it.hasNext()) {
            String[] split = it.next().split(" ");
            if (split.length >= 2) {
                if (split[0].equals(lbcVar.call_id + "")) {
                    try {
                        k(activity, null, lbcVar.video, lbcVar.call_id, Long.parseLong(split[1]), yhf.w0, true);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
            }
        }
    }

    public static void k(final Activity activity, fpf fpfVar, boolean z, final long j, final long j2, final int i, final boolean z2) {
        File file;
        String str;
        String str2;
        String M0;
        String str3;
        boolean z3 = i21.a;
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
        LinearLayout n = vd4.n(activity, 1);
        int M = pm.M(16.0f);
        n.setPadding(M, M, M, 0);
        final TextView textView = new TextView(activity);
        textView.setTextSize(2, 16.0f);
        fwe.X(textView, eve.d5, null);
        s98.o(textView, 17, null, 2131742602);
        n.addView(textView);
        final jj0 jj0Var = new jj0(activity);
        jj0Var.c = new Paint();
        jj0Var.d = (byte) 5;
        jj0Var.e = 0;
        jj0Var.a = BitmapFactory.decodeResource(jj0Var.getResources(), R.drawable.ic_rating_star_filled).extractAlpha();
        jj0Var.b = BitmapFactory.decodeResource(jj0Var.getResources(), R.drawable.ic_rating_star).extractAlpha();
        n.addView(jj0Var, f2i.t(-2, -2, 1, 0, 16, 0, 0));
        final LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        t20 t20Var = new t20((byte) 17);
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
                gg2 gg2Var = new gg2(activity, i2);
                gg2Var.setClipToPadding(false);
                gg2Var.setTag(strArr[i3]);
                switch (i3) {
                    case 0:
                        M0 = md6.M0(2131745947, null);
                        str3 = M0;
                        break;
                    case 1:
                        M0 = md6.M0(2131745946, null);
                        str3 = M0;
                        break;
                    case 2:
                        M0 = md6.M0(2131745952, null);
                        str3 = M0;
                        break;
                    case 3:
                        M0 = md6.M0(2131745950, null);
                        str3 = M0;
                        break;
                    case 4:
                        M0 = md6.M0(2131745951, null);
                        str3 = M0;
                        break;
                    case 5:
                        M0 = md6.M0(2131745954, null);
                        str3 = M0;
                        break;
                    case 6:
                        M0 = md6.M0(2131745949, null);
                        str3 = M0;
                        break;
                    case 7:
                        M0 = md6.M0(2131745948, null);
                        str3 = M0;
                        break;
                    case 8:
                        M0 = md6.M0(2131745953, null);
                        str3 = M0;
                        break;
                    default:
                        str3 = null;
                        break;
                }
                gg2Var.e(str3, null, false, false, false);
                gg2Var.setOnClickListener(t20Var);
                gg2Var.setTag(strArr[i3]);
                linearLayout.addView(gg2Var);
            }
            i3++;
            i2 = 1;
        }
        n.addView(linearLayout, f2i.k(-8.0f, 0.0f, -8.0f, 0.0f, -1, -2));
        linearLayout.setVisibility(8);
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        editTextBoldCursor.setHint(md6.M0(2131742753, null));
        editTextBoldCursor.setInputType(147457);
        fwe.X(editTextBoldCursor, eve.d5, null);
        fwe.D(editTextBoldCursor, eve.n5, null);
        editTextBoldCursor.setBackground(null);
        fwe.F(editTextBoldCursor, eve.o5, eve.p5, eve.k7, null);
        editTextBoldCursor.setPadding(0, pm.M(4.0f), 0, pm.M(4.0f));
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setVisibility(8);
        n.addView(editTextBoldCursor, f2i.k(8.0f, 8.0f, 8.0f, 0.0f, -1, -2));
        final boolean[] zArr = {true};
        final gg2 gg2Var2 = new gg2(activity, 1);
        ppe ppeVar = new ppe(zArr, gg2Var2, (byte) 17);
        gg2Var2.e(md6.M0(2131752547, null), null, true, false, false);
        gg2Var2.setClipToPadding(false);
        gg2Var2.setOnClickListener(ppeVar);
        n.addView(gg2Var2, f2i.k(-8.0f, 0.0f, -8.0f, 0.0f, -1, -2));
        final TextView textView2 = new TextView(activity);
        textView2.setTextSize(2, 14.0f);
        qm8.y(textView2, eve.l5, null, null, 2131752546);
        textView2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        textView2.setOnClickListener(ppeVar);
        n.addView(textView2);
        gg2Var2.setVisibility(8);
        textView2.setVisibility(8);
        if (!file4.exists()) {
            zArr[0] = false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        alertDialog$Builder.a.V = md6.M0(2131752557, null);
        alertDialog$Builder.n(n);
        alertDialog$Builder.j(md6.M0(2131745163, null), new d7a((byte) 7));
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        alertDialog$Builder.a.setOnDismissListener(new vc8(fpfVar, (byte) 17));
        final bf bfVar = alertDialog$Builder.a;
        if (i21.a && file4.exists()) {
            ttf ttfVar = new ttf(activity, file4, (byte) 0);
            bfVar.v0 = "Send log";
            bfVar.w0 = ttfVar;
        }
        bfVar.show();
        bfVar.getWindow().setSoftInputMode(3);
        final View d = bfVar.d(-1);
        d.setEnabled(false);
        jj0Var.setOnRatingChangeListener(new vn0(d));
        d.setOnClickListener(new View.OnClickListener() { // from class: ntf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                jj0 jj0Var2 = jj0.this;
                int rating = jj0Var2.getRating();
                LinearLayout linearLayout2 = linearLayout;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                File file5 = file4;
                bf bfVar2 = bfVar;
                if (rating < 4) {
                    int[] iArr2 = iArr;
                    if (iArr2[0] != 1) {
                        iArr2[0] = 1;
                        jj0Var2.setVisibility(8);
                        textView.setVisibility(8);
                        bfVar2.setTitle(md6.M0(2131752548, null));
                        editTextBoldCursor2.setVisibility(0);
                        if (file5.exists()) {
                            gg2Var2.setVisibility(0);
                            textView2.setVisibility(0);
                        }
                        linearLayout2.setVisibility(0);
                        ((TextView) d).setText(md6.M0(2131745163, null).toUpperCase());
                        return;
                    }
                }
                int i4 = yhf.w0;
                ble bleVar = new ble();
                bleVar.rating = jj0Var2.getRating();
                ArrayList arrayList = new ArrayList();
                for (int i5 = 0; i5 < linearLayout2.getChildCount(); i5++) {
                    gg2 gg2Var3 = (gg2) linearLayout2.getChildAt(i5);
                    if (gg2Var3.b()) {
                        arrayList.add("#" + gg2Var3.getTag());
                    }
                }
                if (bleVar.rating < 5) {
                    bleVar.comment = editTextBoldCursor2.getText().toString();
                } else {
                    bleVar.comment = "";
                }
                boolean isEmpty = arrayList.isEmpty();
                boolean[] zArr2 = zArr;
                if (!isEmpty && !zArr2[0]) {
                    bleVar.comment += " " + TextUtils.join(" ", arrayList);
                }
                f3c f3cVar = new f3c();
                bleVar.peer = f3cVar;
                f3cVar.access_hash = j2;
                f3cVar.id = j;
                bleVar.user_initiative = z2;
                ConnectionsManager.getInstance(i).sendRequest(bleVar, new bv(i4, zArr2, file5, bleVar, arrayList, activity));
                bfVar2.dismiss();
            }
        });
    }

    public static void l(jlb jlbVar, String str, boolean z, Boolean bool, Activity activity, e eVar, l5 l5Var) {
        if (activity == null) {
            return;
        }
        if (ConnectionsManager.getInstance(yhf.w0).getConnectionState() == 3) {
            f(null, jlbVar, str, false, false, z, bool, activity, eVar, l5Var);
            return;
        }
        byte b = 0;
        boolean z2 = Settings.System.getInt(activity.getContentResolver(), "airplane_mode_on", 0) != 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M0 = md6.M0(z2 ? 2131742622 : 2131742620, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.M0(z2 ? 2131742701 : 2131742702, null);
        alertDialog$Builder.j(md6.M0(2131747363, null), null);
        if (z2) {
            Intent intent = new Intent("android.settings.AIRPLANE_MODE_SETTINGS");
            if (intent.resolveActivity(activity.getPackageManager()) != null) {
                alertDialog$Builder.h(md6.M0(2131742621, null), new stf(activity, intent, b));
            }
        }
        try {
            alertDialog$Builder.o();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m(w8d w8dVar, boolean z, boolean z2, Activity activity, x8d x8dVar, l5 l5Var) {
        int i;
        if (l5Var == null) {
            if (rd7.w1(yhf.w0).B2()) {
                i = yhf.w0;
                kzg.b(i);
                return;
            }
            if (x8dVar == null && x8dVar.phone_calls_private) {
                sk.i0(activity, l5Var.a, w8dVar.id);
                return;
            }
            if (ConnectionsManager.getInstance(yhf.w0).getConnectionState() != 3) {
                ArrayList arrayList = new ArrayList();
                if (activity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                    arrayList.add("android.permission.RECORD_AUDIO");
                }
                if (z && activity.checkSelfPermission("android.permission.CAMERA") != 0) {
                    arrayList.add("android.permission.CAMERA");
                }
                if (arrayList.isEmpty()) {
                    f(w8dVar, null, null, z, z2, false, null, activity, null, l5Var);
                    return;
                } else {
                    activity.requestPermissions((String[]) arrayList.toArray(new String[0]), z ? jq7.m1 : 101);
                    return;
                }
            }
            byte b = 1;
            boolean z3 = Settings.System.getInt(activity.getContentResolver(), "airplane_mode_on", 0) != 0;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            String M0 = md6.M0(z3 ? 2131742622 : 2131742620, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.M0(z3 ? 2131742623 : 2131742624, null);
            alertDialog$Builder.j(md6.M0(2131747363, null), null);
            if (z3) {
                Intent intent = new Intent("android.settings.AIRPLANE_MODE_SETTINGS");
                if (intent.resolveActivity(activity.getPackageManager()) != null) {
                    alertDialog$Builder.h(md6.M0(2131742621, null), new stf(activity, intent, b));
                }
            }
            try {
                alertDialog$Builder.o();
                return;
            } catch (Exception e) {
                xc4.g(e, true);
                return;
            }
        }
        int i2 = l5Var.a;
        if (rd7.w1(i2).B2()) {
            i = i2;
            kzg.b(i);
            return;
        }
        if (x8dVar == null) {
        }
        if (ConnectionsManager.getInstance(yhf.w0).getConnectionState() != 3) {
        }
    }
}
