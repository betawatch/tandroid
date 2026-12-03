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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class arc {
    public static long a;

    public static boolean a(TLRPC.TL_messageActionPhoneCall tL_messageActionPhoneCall) {
        TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = tL_messageActionPhoneCall.reason;
        if (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed)) {
            Iterator<String> it = yg7.s1(xgc.t0).X3.getStringSet("calls_access_hashes", Collections.EMPTY_SET).iterator();
            while (it.hasNext()) {
                String[] split = it.next().split(" ");
                if (split.length >= 2) {
                    if (split[0].equals(tL_messageActionPhoneCall.call_id + "")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void b(final TLRPC.User user, final TLRPC.Chat chat, final String str, final TLRPC.InputPeer inputPeer, boolean z, final boolean z2, final boolean z3, final boolean z4, final Activity activity, final e eVar, final k5 k5Var, boolean z5, boolean z6, boolean z7) {
        le2 g1;
        TLRPC.ChatFull N0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.ChatFull N02;
        TLRPC.Peer peer;
        if (activity != null) {
            if (user == null && chat == null) {
                return;
            }
            if (SystemClock.elapsedRealtime() - a >= (chat != null ? ds7.d3 : 2000)) {
                if (z5 && chat != null && !z4 && (N02 = yg7.s1(k5Var.a).N0(chat.id)) != null && (peer = N02.groupcall_default_join_as) != null) {
                    final TLRPC.InputPeer j1 = yg7.s1(k5Var.a).j1(s87.B1(peer));
                    xz5.y0(activity, -chat.id, k5Var, new fj7() { // from class: sqc
                        @Override // fj7
                        public final void i(boolean z8) {
                            String str2 = str;
                            Activity activity2 = activity;
                            TLRPC.Chat chat2 = chat;
                            TLRPC.User user2 = user;
                            TLRPC.InputPeer inputPeer2 = j1;
                            boolean z9 = z2;
                            boolean z10 = z3;
                            e eVar2 = eVar;
                            k5 k5Var2 = k5Var;
                            if (z8 || str2 == null) {
                                arc.b(user2, chat2, str2, inputPeer2, !z8, z9, z10, false, activity2, eVar2, k5Var2, false, false, false);
                                return;
                            }
                            yqc yqcVar = new yqc(activity2, chat2, user2, chat2, str2, inputPeer2, z9, z10, activity2, eVar2, k5Var2);
                            if (eVar2 != null) {
                                eVar2.showDialog(yqcVar);
                            }
                        }
                    });
                    return;
                }
                if (z5 && chat != null) {
                    xz5.z0(activity, -chat.id, k5Var, eVar, !z4 ? 1 : 0, null, new tqc(z4, activity, k5Var, chat, str, user, z2, z3, eVar));
                    return;
                }
                if (z6 && !z && (inputPeer instanceof TLRPC.TL_inputPeerUser) && chat != null && (tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.anonymous && (!ne2.T(chat) || chat.megagroup)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = of6.M0(ne2.W(chat) ? 2131743085 : 2131742944, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M0;
                    pdVar.U = of6.M0(ne2.W(chat) ? 2131743115 : 2131743007, null);
                    alertDialog$Builder.j(of6.M0(2131743080, null), new md() { // from class: uqc
                        @Override // md
                        public final void n(pd pdVar2, int i) {
                            arc.b(TLRPC.User.this, chat, str, inputPeer, false, z2, z3, z4, activity, eVar, k5Var, false, false, false);
                        }
                    });
                    np8.y(null, 2131752562, alertDialog$Builder, null);
                    return;
                }
                if (chat != null && inputPeer != null && (N0 = yg7.s1(k5Var.a).N0(chat.id)) != null) {
                    if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        N0.groupcall_default_join_as = tL_peerUser;
                        tL_peerUser.user_id = inputPeer.user_id;
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                        TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                        N0.groupcall_default_join_as = tL_peerChat;
                        tL_peerChat.chat_id = inputPeer.chat_id;
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                        TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                        N0.groupcall_default_join_as = tL_peerChannel;
                        tL_peerChannel.channel_id = inputPeer.channel_id;
                    }
                    boolean z8 = N0 instanceof TLRPC.TL_chatFull;
                    int i = N0.flags;
                    if (z8) {
                        N0.flags = i | 32768;
                    } else {
                        N0.flags = i | 67108864;
                    }
                }
                if (chat != null && !z4 && (g1 = yg7.s1(k5Var.a).g1(chat.id, false, null)) != null && g1.k()) {
                    dd5.N0((LaunchActivity) activity, k5Var, chat, inputPeer, z, str);
                    return;
                }
                a = SystemClock.elapsedRealtime();
                Intent intent = new Intent(activity, (Class<?>) VoIPService.class);
                if (user != null) {
                    intent.putExtra("user_id", user.id);
                } else {
                    intent.putExtra("chat_id", chat.id);
                    intent.putExtra("createGroupCall", z4);
                    intent.putExtra("hasFewPeers", z);
                    intent.putExtra("isRtmpStream", z7);
                    intent.putExtra("hash", str);
                    if (inputPeer != null) {
                        intent.putExtra("peerChannelId", inputPeer.channel_id);
                        intent.putExtra("peerChatId", inputPeer.chat_id);
                        intent.putExtra("peerUserId", inputPeer.user_id);
                        intent.putExtra("peerAccessHash", inputPeer.access_hash);
                    }
                }
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", true);
                intent.putExtra("video_call", z2);
                intent.putExtra("can_video_call", z3);
                intent.putExtra("account", xgc.t0);
                try {
                    activity.startService(intent);
                } catch (Throwable th) {
                    ue4.g(th, true);
                }
            }
        }
    }

    public static int c() {
        boolean z = ms3.q(0).K.f;
        boolean z2 = ms3.q(0).L.f;
        boolean z3 = ms3.q(0).M.f;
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
            if (d21.a) {
                ue4.l("Invalid call data saving preset configuration: " + z + "/" + z2 + "/" + z3);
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
        boolean z = d21.a;
        return new File(file, str.concat("_stats.log")).getAbsolutePath();
    }

    public static void f(TLRPC.User user, TLRPC.Chat chat, String str, boolean z, boolean z2, boolean z3, Boolean bool, Activity activity, e eVar, k5 k5Var) {
        k5 k5Var2;
        char c;
        long j;
        String str2;
        int i;
        if (activity != null) {
            if (user == null && chat == null) {
                return;
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance == null) {
                if (VoIPService.callIShouldHavePutIntoIntent == null) {
                    b(user, chat, str, null, false, z, z2, z3, activity, eVar, k5Var, bool != null ? bool.booleanValue() : true, true, false);
                    return;
                }
                return;
            }
            long j2 = user != null ? user.id : -chat.id;
            long callerId = sharedInstance.getCallerId();
            if (callerId == j2) {
                k5Var2 = k5Var;
                if (sharedInstance.getAccount() == k5Var2.a) {
                    if (user != null || !(activity instanceof LaunchActivity)) {
                        activity.startActivity(new Intent(activity, (Class<?>) LaunchActivity.class).setAction(user != null ? "voip" : "voip_chat"));
                        return;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        sharedInstance.setGroupCallHash(str);
                    }
                    dd5.N0((LaunchActivity) activity, k5.a(xgc.t0), null, null, false, null);
                    return;
                }
            } else {
                k5Var2 = k5Var;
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
                        long n = uh3.n(((TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.n(i2)).peer);
                        if (n != xgc.h(account).e()) {
                            i3++;
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append(uh3.r(account, n));
                            if (i3 >= 2) {
                                break;
                            }
                        }
                        i2 = i4 + 1;
                    }
                    if (i3 < sharedInstance.groupCall.d.m() - 1) {
                        sb.append(of6.G((sharedInstance.groupCall.d.m() - 1) - i3, "AndOther", new Object[0]));
                    }
                } else {
                    j = 0;
                }
                i = j2 > j ? 2131742905 : 2131742904;
                str2 = sb.toString();
            } else {
                c = 1;
                j = 0;
                if (callerId > 0) {
                    TLRPC.User user2 = sharedInstance.getUser();
                    str2 = ix2.m(0, user2.first_name, user2.last_name);
                    i = j2 > 0 ? 2131742911 : 2131742910;
                } else {
                    str2 = sharedInstance.getChat().title;
                    i = j2 > 0 ? 2131742907 : 2131742908;
                }
            }
            String m = user != null ? ix2.m(0, user.first_name, user.last_name) : chat.title;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            String M0 = of6.M0(callerId < j ? 2131742906 : 2131742909, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            Object[] objArr = new Object[2];
            objArr[0] = str2;
            objArr[c] = m;
            pdVar.U = ol.T2(of6.a0(null, null, i, objArr));
            alertDialog$Builder.j(of6.M0(2131747545, null), new tqc(user, chat, str, z, z2, z3, activity, eVar, k5Var2));
            np8.y(null, 2131752562, alertDialog$Builder, null);
        }
    }

    public static void g(Activity activity, int i, TLRPC.InputGroupCall inputGroupCall, boolean z, TLRPC.GroupCall groupCall, HashSet hashSet) {
        if (activity == null) {
            return;
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(new z55(activity, i, inputGroupCall, z, groupCall, hashSet));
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
        SerializedData serializedData = new SerializedData(inputGroupCall.getObjectSize());
        inputGroupCall.serializeToStream(serializedData);
        intent.putExtra("joinConference", serializedData.toByteArray());
        if (groupCall != null) {
            SerializedData serializedData2 = new SerializedData(groupCall.getObjectSize());
            groupCall.serializeToStream(serializedData2);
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
            ue4.g(th, true);
        }
    }

    public static void h(Activity activity, Runnable runnable, int i) {
        boolean z = i == 102;
        if (!activity.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO") || (z && !activity.shouldShowRequestPermissionRationale("android.permission.CAMERA"))) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            SpannableStringBuilder T2 = ol.T2(of6.M0(z ? 2131742922 : 2131742921, null));
            pd pdVar = alertDialog$Builder.a;
            pdVar.U = T2;
            alertDialog$Builder.j(of6.M0(2131745210, null), new ve(activity, (byte) 4));
            alertDialog$Builder.g(of6.M0(2131751729, null), null);
            pdVar.setOnDismissListener(new be(runnable, (byte) 3));
            int i2 = z ? R.raw.permission_request_camera : R.raw.permission_request_microphone;
            int i3 = wtb.L5;
            alertDialog$Builder.l(i2, 72, wtb.w0(null, i3, false), null);
            alertDialog$Builder.m(i3, null);
            alertDialog$Builder.o();
        }
    }

    public static void i(Activity activity) {
        final SharedPreferences e1 = yg7.e1();
        final byte b = 1;
        LinearLayout m = wt2.m(activity, 1);
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 15.0f);
        textView.setText("Please only change these settings if you know exactly what they do.");
        uub.X(textView, wtb.j5, null);
        m.addView(textView, sye.k(16.0f, 8.0f, 16.0f, 8.0f, -1, -2));
        final tqb tqbVar = new tqb(activity);
        final byte b2 = 0;
        tqbVar.f("Force TCP", e1.getBoolean("dbg_force_tcp_in_calls", false), false);
        tqbVar.setOnClickListener(new View.OnClickListener() { // from class: wqc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                tqb tqbVar2 = tqbVar;
                SharedPreferences sharedPreferences = e1;
                switch (b3) {
                    case 0:
                        boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        boolean z2 = !z;
                        edit.putBoolean("dbg_force_tcp_in_calls", z2);
                        edit.commit();
                        tqbVar2.setChecked(z2);
                        break;
                    case 1:
                        boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                        SharedPreferences.Editor edit2 = sharedPreferences.edit();
                        boolean z4 = !z3;
                        edit2.putBoolean("dbg_dump_call_stats", z4);
                        edit2.commit();
                        tqbVar2.setChecked(z4);
                        break;
                    default:
                        boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                        SharedPreferences.Editor edit3 = sharedPreferences.edit();
                        boolean z6 = !z5;
                        edit3.putBoolean("dbg_force_connection_service", z6);
                        edit3.commit();
                        tqbVar2.setChecked(z6);
                        break;
                }
            }
        });
        m.addView(tqbVar);
        if (d21.a) {
            final tqb tqbVar2 = new tqb(activity);
            tqbVar2.f("Dump detailed stats", e1.getBoolean("dbg_dump_call_stats", false), false);
            tqbVar2.setOnClickListener(new View.OnClickListener() { // from class: wqc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b;
                    tqb tqbVar22 = tqbVar2;
                    SharedPreferences sharedPreferences = e1;
                    switch (b3) {
                        case 0:
                            boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            boolean z2 = !z;
                            edit.putBoolean("dbg_force_tcp_in_calls", z2);
                            edit.commit();
                            tqbVar22.setChecked(z2);
                            break;
                        case 1:
                            boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            boolean z4 = !z3;
                            edit2.putBoolean("dbg_dump_call_stats", z4);
                            edit2.commit();
                            tqbVar22.setChecked(z4);
                            break;
                        default:
                            boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                            SharedPreferences.Editor edit3 = sharedPreferences.edit();
                            boolean z6 = !z5;
                            edit3.putBoolean("dbg_force_connection_service", z6);
                            edit3.commit();
                            tqbVar22.setChecked(z6);
                            break;
                    }
                }
            });
            m.addView(tqbVar2);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            final tqb tqbVar3 = new tqb(activity);
            tqbVar3.f("Enable ConnectionService", e1.getBoolean("dbg_force_connection_service", false), false);
            final byte b3 = 2;
            tqbVar3.setOnClickListener(new View.OnClickListener() { // from class: wqc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    tqb tqbVar22 = tqbVar3;
                    SharedPreferences sharedPreferences = e1;
                    switch (b32) {
                        case 0:
                            boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            boolean z2 = !z;
                            edit.putBoolean("dbg_force_tcp_in_calls", z2);
                            edit.commit();
                            tqbVar22.setChecked(z2);
                            break;
                        case 1:
                            boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            boolean z4 = !z3;
                            edit2.putBoolean("dbg_dump_call_stats", z4);
                            edit2.commit();
                            tqbVar22.setChecked(z4);
                            break;
                        default:
                            boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                            SharedPreferences.Editor edit3 = sharedPreferences.edit();
                            boolean z6 = !z5;
                            edit3.putBoolean("dbg_force_connection_service", z6);
                            edit3.commit();
                            tqbVar22.setChecked(z6);
                            break;
                    }
                }
            });
            m.addView(tqbVar3);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        alertDialog$Builder.a.S = of6.M0(2131751602, null);
        alertDialog$Builder.n(m);
        alertDialog$Builder.o();
    }

    public static void j(final Activity activity, cyb cybVar, boolean z, final long j, final long j2, final int i, final boolean z2) {
        File file;
        String str;
        String str2;
        String M0;
        String str3;
        boolean z3 = d21.a;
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
        LinearLayout m = wt2.m(activity, 1);
        int M = ol.M(16.0f);
        m.setPadding(M, M, M, 0);
        final TextView textView = new TextView(activity);
        textView.setTextSize(2, 16.0f);
        uub.X(textView, wtb.j5, null);
        cn9.q(textView, 17, null, 2131742894);
        m.addView(textView);
        final oi0 oi0Var = new oi0(activity);
        oi0Var.c = new Paint();
        oi0Var.d = (byte) 5;
        oi0Var.e = 0;
        oi0Var.a = BitmapFactory.decodeResource(oi0Var.getResources(), R.drawable.ic_rating_star_filled).extractAlpha();
        oi0Var.b = BitmapFactory.decodeResource(oi0Var.getResources(), R.drawable.ic_rating_star).extractAlpha();
        m.addView(oi0Var, sye.t(-2, -2, 1, 0, 16, 0, 0));
        final LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        v10 v10Var = new v10((byte) 16);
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
                ii2 ii2Var = new ii2(activity, i2);
                ii2Var.setClipToPadding(false);
                ii2Var.setTag(strArr[i3]);
                switch (i3) {
                    case 0:
                        M0 = of6.M0(2131746130, null);
                        str3 = M0;
                        break;
                    case 1:
                        M0 = of6.M0(2131746129, null);
                        str3 = M0;
                        break;
                    case 2:
                        M0 = of6.M0(2131746135, null);
                        str3 = M0;
                        break;
                    case 3:
                        M0 = of6.M0(2131746133, null);
                        str3 = M0;
                        break;
                    case 4:
                        M0 = of6.M0(2131746134, null);
                        str3 = M0;
                        break;
                    case 5:
                        M0 = of6.M0(2131746137, null);
                        str3 = M0;
                        break;
                    case 6:
                        M0 = of6.M0(2131746132, null);
                        str3 = M0;
                        break;
                    case 7:
                        M0 = of6.M0(2131746131, null);
                        str3 = M0;
                        break;
                    case 8:
                        M0 = of6.M0(2131746136, null);
                        str3 = M0;
                        break;
                    default:
                        str3 = null;
                        break;
                }
                ii2Var.e(str3, null, false, false, false);
                ii2Var.setOnClickListener(v10Var);
                ii2Var.setTag(strArr[i3]);
                linearLayout.addView(ii2Var);
            }
            i3++;
            i2 = 1;
        }
        m.addView(linearLayout, sye.k(-8.0f, 0.0f, -8.0f, 0.0f, -1, -2));
        linearLayout.setVisibility(8);
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        editTextBoldCursor.setHint(of6.M0(2131743045, null));
        editTextBoldCursor.setInputType(147457);
        uub.X(editTextBoldCursor, wtb.j5, null);
        uub.D(editTextBoldCursor, wtb.t5, null);
        editTextBoldCursor.setBackground(null);
        uub.F(editTextBoldCursor, wtb.u5, wtb.v5, wtb.q7, null);
        editTextBoldCursor.setPadding(0, ol.M(4.0f), 0, ol.M(4.0f));
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setVisibility(8);
        m.addView(editTextBoldCursor, sye.k(8.0f, 8.0f, 8.0f, 0.0f, -1, -2));
        final boolean[] zArr = {true};
        final ii2 ii2Var2 = new ii2(activity, 1);
        znb znbVar = new znb(zArr, ii2Var2, (byte) 16);
        ii2Var2.e(of6.M0(2131752577, null), null, true, false, false);
        ii2Var2.setClipToPadding(false);
        ii2Var2.setOnClickListener(znbVar);
        m.addView(ii2Var2, sye.k(-8.0f, 0.0f, -8.0f, 0.0f, -1, -2));
        final TextView textView2 = new TextView(activity);
        textView2.setTextSize(2, 14.0f);
        np8.x(textView2, wtb.r5, null, null, 2131752576);
        textView2.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        textView2.setOnClickListener(znbVar);
        m.addView(textView2);
        ii2Var2.setVisibility(8);
        textView2.setVisibility(8);
        if (!file4.exists()) {
            zArr[0] = false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        alertDialog$Builder.a.S = of6.M0(2131752587, null);
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(of6.M0(2131745355, null), new cx9((byte) 26));
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        alertDialog$Builder.a.setOnDismissListener(new if8(cybVar, (byte) 16));
        final pd pdVar = alertDialog$Builder.a;
        if (d21.a && file4.exists()) {
            j2a j2aVar = new j2a(activity, file4, (byte) 23);
            pdVar.s0 = "Send log";
            pdVar.t0 = j2aVar;
        }
        pdVar.show();
        pdVar.getWindow().setSoftInputMode(3);
        final View c = pdVar.c(-1);
        c.setEnabled(false);
        oi0Var.setOnRatingChangeListener(new bn0(c));
        c.setOnClickListener(new View.OnClickListener() { // from class: rqc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                oi0 oi0Var2 = oi0.this;
                int rating = oi0Var2.getRating();
                LinearLayout linearLayout2 = linearLayout;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                File file5 = file4;
                pd pdVar2 = pdVar;
                if (rating < 4) {
                    int[] iArr2 = iArr;
                    if (iArr2[0] != 1) {
                        iArr2[0] = 1;
                        oi0Var2.setVisibility(8);
                        textView.setVisibility(8);
                        pdVar2.setTitle(of6.M0(2131752578, null));
                        editTextBoldCursor2.setVisibility(0);
                        if (file5.exists()) {
                            ii2Var2.setVisibility(0);
                            textView2.setVisibility(0);
                        }
                        linearLayout2.setVisibility(0);
                        ((TextView) c).setText(of6.M0(2131745355, null).toUpperCase());
                        return;
                    }
                }
                int i4 = xgc.t0;
                TL_phone.setCallRating setcallrating = new TL_phone.setCallRating();
                setcallrating.rating = oi0Var2.getRating();
                ArrayList arrayList = new ArrayList();
                for (int i5 = 0; i5 < linearLayout2.getChildCount(); i5++) {
                    ii2 ii2Var3 = (ii2) linearLayout2.getChildAt(i5);
                    if (ii2Var3.b()) {
                        arrayList.add("#" + ii2Var3.getTag());
                    }
                }
                if (setcallrating.rating < 5) {
                    setcallrating.comment = editTextBoldCursor2.getText().toString();
                } else {
                    setcallrating.comment = "";
                }
                boolean isEmpty = arrayList.isEmpty();
                boolean[] zArr2 = zArr;
                if (!isEmpty && !zArr2[0]) {
                    setcallrating.comment += " " + TextUtils.join(" ", arrayList);
                }
                TLRPC.TL_inputPhoneCall tL_inputPhoneCall = new TLRPC.TL_inputPhoneCall();
                setcallrating.peer = tL_inputPhoneCall;
                tL_inputPhoneCall.access_hash = j2;
                tL_inputPhoneCall.id = j;
                setcallrating.user_initiative = z2;
                ConnectionsManager.getInstance(i).sendRequest(setcallrating, new cu(i4, zArr2, file5, setcallrating, arrayList, activity));
                pdVar2.dismiss();
            }
        });
    }

    public static void k(Activity activity, TLRPC.TL_messageActionPhoneCall tL_messageActionPhoneCall) {
        Iterator<String> it = yg7.s1(xgc.t0).X3.getStringSet("calls_access_hashes", Collections.EMPTY_SET).iterator();
        while (it.hasNext()) {
            String[] split = it.next().split(" ");
            if (split.length >= 2) {
                if (split[0].equals(tL_messageActionPhoneCall.call_id + "")) {
                    try {
                        j(activity, null, tL_messageActionPhoneCall.video, tL_messageActionPhoneCall.call_id, Long.parseLong(split[1]), xgc.t0, true);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
            }
        }
    }

    public static void l(TLRPC.Chat chat, String str, boolean z, Boolean bool, Activity activity, e eVar, k5 k5Var) {
        if (activity == null) {
            return;
        }
        if (ConnectionsManager.getInstance(xgc.t0).getConnectionState() == 3) {
            f(null, chat, str, false, false, z, bool, activity, eVar, k5Var);
            return;
        }
        byte b = 1;
        boolean z2 = Settings.System.getInt(activity.getContentResolver(), "airplane_mode_on", 0) != 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M0 = of6.M0(z2 ? 2131742914 : 2131742912, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = of6.M0(z2 ? 2131742993 : 2131742994, null);
        alertDialog$Builder.j(of6.M0(2131747545, null), null);
        if (z2) {
            Intent intent = new Intent("android.settings.AIRPLANE_MODE_SETTINGS");
            if (intent.resolveActivity(activity.getPackageManager()) != null) {
                alertDialog$Builder.h(of6.M0(2131742913, null), new xqc(activity, intent, b));
            }
        }
        try {
            alertDialog$Builder.o();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m(TLRPC.User user, boolean z, boolean z2, Activity activity, TLRPC.UserFull userFull, k5 k5Var) {
        int i;
        if (k5Var == null) {
            if (yg7.s1(xgc.t0).w2()) {
                i = xgc.t0;
                i5.b(i);
                return;
            }
            if (userFull == null && userFull.phone_calls_private) {
                qj.i0(activity, k5Var.a, user.id);
                return;
            }
            byte b = 0;
            if (ConnectionsManager.getInstance(xgc.t0).getConnectionState() != 3) {
                ArrayList arrayList = new ArrayList();
                if (activity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                    arrayList.add("android.permission.RECORD_AUDIO");
                }
                if (z && activity.checkSelfPermission("android.permission.CAMERA") != 0) {
                    arrayList.add("android.permission.CAMERA");
                }
                if (arrayList.isEmpty()) {
                    f(user, null, null, z, z2, false, null, activity, null, k5Var);
                    return;
                } else {
                    activity.requestPermissions((String[]) arrayList.toArray(new String[0]), z ? ds7.m1 : 101);
                    return;
                }
            }
            boolean z3 = Settings.System.getInt(activity.getContentResolver(), "airplane_mode_on", 0) != 0;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            String M0 = of6.M0(z3 ? 2131742914 : 2131742912, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = of6.M0(z3 ? 2131742915 : 2131742916, null);
            alertDialog$Builder.j(of6.M0(2131747545, null), null);
            if (z3) {
                Intent intent = new Intent("android.settings.AIRPLANE_MODE_SETTINGS");
                if (intent.resolveActivity(activity.getPackageManager()) != null) {
                    alertDialog$Builder.h(of6.M0(2131742913, null), new xqc(activity, intent, b));
                }
            }
            try {
                alertDialog$Builder.o();
                return;
            } catch (Exception e) {
                ue4.g(e, true);
                return;
            }
        }
        int i2 = k5Var.a;
        if (yg7.s1(i2).w2()) {
            i = i2;
            i5.b(i);
            return;
        }
        if (userFull == null) {
        }
        byte b2 = 0;
        if (ConnectionsManager.getInstance(xgc.t0).getConnectionState() != 3) {
        }
    }
}
