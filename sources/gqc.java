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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public abstract class gqc {
    public static long a;

    public static boolean a(TLRPC.TL_messageActionPhoneCall tL_messageActionPhoneCall) {
        TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = tL_messageActionPhoneCall.reason;
        if (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed)) {
            Iterator<String> it = fg7.s1(dgc.t0).X3.getStringSet("calls_access_hashes", Collections.EMPTY_SET).iterator();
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
        yd2 g1;
        TLRPC.ChatFull N0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.ChatFull N02;
        TLRPC.Peer peer;
        if (activity != null) {
            if (user == null && chat == null) {
                return;
            }
            if (SystemClock.elapsedRealtime() - a >= (chat != null ? or7.d3 : 2000)) {
                if (z5 && chat != null && !z4 && (N02 = fg7.s1(k5Var.a).N0(chat.id)) != null && (peer = N02.groupcall_default_join_as) != null) {
                    final TLRPC.InputPeer j1 = fg7.s1(k5Var.a).j1(z77.B1(peer));
                    dz5.y0(activity, -chat.id, k5Var, new mi7() { // from class: ypc
                        @Override // mi7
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
                                gqc.b(user2, chat2, str2, inputPeer2, !z8, z9, z10, false, activity2, eVar2, k5Var2, false, false, false);
                                return;
                            }
                            eqc eqcVar = new eqc(activity2, chat2, user2, chat2, str2, inputPeer2, z9, z10, activity2, eVar2, k5Var2);
                            if (eVar2 != null) {
                                eVar2.showDialog(eqcVar);
                            }
                        }
                    });
                    return;
                }
                if (z5 && chat != null) {
                    dz5.z0(activity, -chat.id, k5Var, eVar, !z4 ? 1 : 0, null, new zpc(z4, activity, k5Var, chat, str, user, z2, z3, eVar));
                    return;
                }
                if (z6 && !z && (inputPeer instanceof TLRPC.TL_inputPeerUser) && chat != null && (tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.anonymous && (!ae2.T(chat) || chat.megagroup)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = ue6.M0(ae2.W(chat) ? 2131743086 : 2131742945, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = ue6.M0(ae2.W(chat) ? 2131743116 : 2131743008, null);
                    alertDialog$Builder.j(ue6.M0(2131743081, null), new ed() { // from class: aqc
                        @Override // ed
                        public final void r(hd hdVar2, int i) {
                            gqc.b(TLRPC.User.this, chat, str, inputPeer, false, z2, z3, z4, activity, eVar, k5Var, false, false, false);
                        }
                    });
                    zo8.y(null, 2131752562, alertDialog$Builder, null);
                    return;
                }
                if (chat != null && inputPeer != null && (N0 = fg7.s1(k5Var.a).N0(chat.id)) != null) {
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
                if (chat != null && !z4 && (g1 = fg7.s1(k5Var.a).g1(chat.id, false, null)) != null && g1.k()) {
                    jc5.N0((LaunchActivity) activity, k5Var, chat, inputPeer, z, str);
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
                intent.putExtra("account", dgc.t0);
                try {
                    activity.startService(intent);
                } catch (Throwable th) {
                    zd4.g(th, true);
                }
            }
        }
    }

    public static int c() {
        boolean z = sr3.q(0).K.f;
        boolean z2 = sr3.q(0).L.f;
        boolean z3 = sr3.q(0).M.f;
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
            if (r11.a) {
                zd4.l("Invalid call data saving preset configuration: " + z + "/" + z2 + "/" + z3);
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
        boolean z = r11.a;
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
                    jc5.N0((LaunchActivity) activity, k5.a(dgc.t0), null, null, false, null);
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
                        long n = bh3.n(((TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.n(i2)).peer);
                        if (n != dgc.h(account).e()) {
                            i3++;
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append(bh3.r(account, n));
                            if (i3 >= 2) {
                                break;
                            }
                        }
                        i2 = i4 + 1;
                    }
                    if (i3 < sharedInstance.groupCall.d.m() - 1) {
                        sb.append(ue6.G((sharedInstance.groupCall.d.m() - 1) - i3, "AndOther", new Object[0]));
                    }
                } else {
                    j = 0;
                }
                i = j2 > j ? 2131742906 : 2131742905;
                str2 = sb.toString();
            } else {
                c = 1;
                j = 0;
                if (callerId > 0) {
                    TLRPC.User user2 = sharedInstance.getUser();
                    str2 = pw2.m(0, user2.first_name, user2.last_name);
                    i = j2 > 0 ? 2131742912 : 2131742911;
                } else {
                    str2 = sharedInstance.getChat().title;
                    i = j2 > 0 ? 2131742908 : 2131742909;
                }
            }
            String m = user != null ? pw2.m(0, user.first_name, user.last_name) : chat.title;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            String M0 = ue6.M0(callerId < j ? 2131742907 : 2131742910, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            Object[] objArr = new Object[2];
            objArr[0] = str2;
            objArr[c] = m;
            hdVar.U = gl.T2(ue6.a0(null, null, i, objArr));
            alertDialog$Builder.j(ue6.M0(2131747545, null), new zpc(user, chat, str, z, z2, z3, activity, eVar, k5Var2));
            zo8.y(null, 2131752562, alertDialog$Builder, null);
        }
    }

    public static void g(Activity activity, int i, TLRPC.InputGroupCall inputGroupCall, boolean z, TLRPC.GroupCall groupCall, HashSet hashSet) {
        if (activity == null) {
            return;
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(new f55(activity, i, inputGroupCall, z, groupCall, hashSet));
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
            zd4.g(th, true);
        }
    }

    public static void h(Activity activity, Runnable runnable, int i) {
        boolean z = i == 102;
        if (!activity.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO") || (z && !activity.shouldShowRequestPermissionRationale("android.permission.CAMERA"))) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            SpannableStringBuilder T2 = gl.T2(ue6.M0(z ? 2131742923 : 2131742922, null));
            hd hdVar = alertDialog$Builder.a;
            hdVar.U = T2;
            alertDialog$Builder.j(ue6.M0(2131745210, null), new ne(activity, (byte) 4));
            alertDialog$Builder.g(ue6.M0(2131751729, null), null);
            hdVar.setOnDismissListener(new td(runnable, (byte) 3));
            int i2 = z ? R.raw.permission_request_camera : R.raw.permission_request_microphone;
            int i3 = etb.L5;
            alertDialog$Builder.l(i2, 72, etb.w0(null, i3, false), null);
            alertDialog$Builder.m(i3, null);
            alertDialog$Builder.o();
        }
    }

    public static void i(Activity activity) {
        final SharedPreferences e1 = fg7.e1();
        final byte b = 1;
        LinearLayout l = nf4.l(activity, 1);
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 15.0f);
        textView.setText("Please only change these settings if you know exactly what they do.");
        cub.X(textView, etb.j5, null);
        l.addView(textView, vxe.k(16.0f, 8.0f, 16.0f, 8.0f, -1, -2));
        final bqb bqbVar = new bqb(activity);
        final byte b2 = 0;
        bqbVar.f("Force TCP", e1.getBoolean("dbg_force_tcp_in_calls", false), false);
        bqbVar.setOnClickListener(new View.OnClickListener() { // from class: cqc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                bqb bqbVar2 = bqbVar;
                SharedPreferences sharedPreferences = e1;
                switch (b3) {
                    case 0:
                        boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        boolean z2 = !z;
                        edit.putBoolean("dbg_force_tcp_in_calls", z2);
                        edit.commit();
                        bqbVar2.setChecked(z2);
                        break;
                    case 1:
                        boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                        SharedPreferences.Editor edit2 = sharedPreferences.edit();
                        boolean z4 = !z3;
                        edit2.putBoolean("dbg_dump_call_stats", z4);
                        edit2.commit();
                        bqbVar2.setChecked(z4);
                        break;
                    default:
                        boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                        SharedPreferences.Editor edit3 = sharedPreferences.edit();
                        boolean z6 = !z5;
                        edit3.putBoolean("dbg_force_connection_service", z6);
                        edit3.commit();
                        bqbVar2.setChecked(z6);
                        break;
                }
            }
        });
        l.addView(bqbVar);
        if (r11.a) {
            final bqb bqbVar2 = new bqb(activity);
            bqbVar2.f("Dump detailed stats", e1.getBoolean("dbg_dump_call_stats", false), false);
            bqbVar2.setOnClickListener(new View.OnClickListener() { // from class: cqc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b;
                    bqb bqbVar22 = bqbVar2;
                    SharedPreferences sharedPreferences = e1;
                    switch (b3) {
                        case 0:
                            boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            boolean z2 = !z;
                            edit.putBoolean("dbg_force_tcp_in_calls", z2);
                            edit.commit();
                            bqbVar22.setChecked(z2);
                            break;
                        case 1:
                            boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            boolean z4 = !z3;
                            edit2.putBoolean("dbg_dump_call_stats", z4);
                            edit2.commit();
                            bqbVar22.setChecked(z4);
                            break;
                        default:
                            boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                            SharedPreferences.Editor edit3 = sharedPreferences.edit();
                            boolean z6 = !z5;
                            edit3.putBoolean("dbg_force_connection_service", z6);
                            edit3.commit();
                            bqbVar22.setChecked(z6);
                            break;
                    }
                }
            });
            l.addView(bqbVar2);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            final bqb bqbVar3 = new bqb(activity);
            bqbVar3.f("Enable ConnectionService", e1.getBoolean("dbg_force_connection_service", false), false);
            final byte b3 = 2;
            bqbVar3.setOnClickListener(new View.OnClickListener() { // from class: cqc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    bqb bqbVar22 = bqbVar3;
                    SharedPreferences sharedPreferences = e1;
                    switch (b32) {
                        case 0:
                            boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            boolean z2 = !z;
                            edit.putBoolean("dbg_force_tcp_in_calls", z2);
                            edit.commit();
                            bqbVar22.setChecked(z2);
                            break;
                        case 1:
                            boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            boolean z4 = !z3;
                            edit2.putBoolean("dbg_dump_call_stats", z4);
                            edit2.commit();
                            bqbVar22.setChecked(z4);
                            break;
                        default:
                            boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                            SharedPreferences.Editor edit3 = sharedPreferences.edit();
                            boolean z6 = !z5;
                            edit3.putBoolean("dbg_force_connection_service", z6);
                            edit3.commit();
                            bqbVar22.setChecked(z6);
                            break;
                    }
                }
            });
            l.addView(bqbVar3);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        alertDialog$Builder.a.S = ue6.M0(2131751602, null);
        alertDialog$Builder.n(l);
        alertDialog$Builder.o();
    }

    public static void j(final Activity activity, hxb hxbVar, boolean z, final long j, final long j2, final int i, final boolean z2) {
        File file;
        String str;
        String str2;
        String M0;
        String str3;
        boolean z3 = r11.a;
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
        LinearLayout l = nf4.l(activity, 1);
        int M = gl.M(16.0f);
        l.setPadding(M, M, M, 0);
        final TextView textView = new TextView(activity);
        textView.setTextSize(2, 16.0f);
        cub.X(textView, etb.j5, null);
        nm9.p(textView, 17, null, 2131742895);
        l.addView(textView);
        final bi0 bi0Var = new bi0(activity);
        bi0Var.c = new Paint();
        bi0Var.d = (byte) 5;
        bi0Var.e = 0;
        bi0Var.a = BitmapFactory.decodeResource(bi0Var.getResources(), R.drawable.ic_rating_star_filled).extractAlpha();
        bi0Var.b = BitmapFactory.decodeResource(bi0Var.getResources(), R.drawable.ic_rating_star).extractAlpha();
        l.addView(bi0Var, vxe.t(-2, -2, 1, 0, 16, 0, 0));
        final LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        i10 i10Var = new i10((byte) 16);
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
                vh2 vh2Var = new vh2(activity, i2);
                vh2Var.setClipToPadding(false);
                vh2Var.setTag(strArr[i3]);
                switch (i3) {
                    case 0:
                        M0 = ue6.M0(2131746130, null);
                        str3 = M0;
                        break;
                    case 1:
                        M0 = ue6.M0(2131746129, null);
                        str3 = M0;
                        break;
                    case 2:
                        M0 = ue6.M0(2131746135, null);
                        str3 = M0;
                        break;
                    case 3:
                        M0 = ue6.M0(2131746133, null);
                        str3 = M0;
                        break;
                    case 4:
                        M0 = ue6.M0(2131746134, null);
                        str3 = M0;
                        break;
                    case 5:
                        M0 = ue6.M0(2131746137, null);
                        str3 = M0;
                        break;
                    case 6:
                        M0 = ue6.M0(2131746132, null);
                        str3 = M0;
                        break;
                    case 7:
                        M0 = ue6.M0(2131746131, null);
                        str3 = M0;
                        break;
                    case 8:
                        M0 = ue6.M0(2131746136, null);
                        str3 = M0;
                        break;
                    default:
                        str3 = null;
                        break;
                }
                vh2Var.e(str3, null, false, false, false);
                vh2Var.setOnClickListener(i10Var);
                vh2Var.setTag(strArr[i3]);
                linearLayout.addView(vh2Var);
            }
            i3++;
            i2 = 1;
        }
        l.addView(linearLayout, vxe.k(-8.0f, 0.0f, -8.0f, 0.0f, -1, -2));
        linearLayout.setVisibility(8);
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        editTextBoldCursor.setHint(ue6.M0(2131743046, null));
        editTextBoldCursor.setInputType(147457);
        cub.X(editTextBoldCursor, etb.j5, null);
        cub.D(editTextBoldCursor, etb.t5, null);
        editTextBoldCursor.setBackground(null);
        cub.F(editTextBoldCursor, etb.u5, etb.v5, etb.q7, null);
        editTextBoldCursor.setPadding(0, gl.M(4.0f), 0, gl.M(4.0f));
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setVisibility(8);
        l.addView(editTextBoldCursor, vxe.k(8.0f, 8.0f, 8.0f, 0.0f, -1, -2));
        final boolean[] zArr = {true};
        final vh2 vh2Var2 = new vh2(activity, 1);
        hnb hnbVar = new hnb(zArr, vh2Var2, (byte) 16);
        vh2Var2.e(ue6.M0(2131752577, null), null, true, false, false);
        vh2Var2.setClipToPadding(false);
        vh2Var2.setOnClickListener(hnbVar);
        l.addView(vh2Var2, vxe.k(-8.0f, 0.0f, -8.0f, 0.0f, -1, -2));
        final TextView textView2 = new TextView(activity);
        textView2.setTextSize(2, 14.0f);
        zo8.x(textView2, etb.r5, null, null, 2131752576);
        textView2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        textView2.setOnClickListener(hnbVar);
        l.addView(textView2);
        vh2Var2.setVisibility(8);
        textView2.setVisibility(8);
        if (!file4.exists()) {
            zArr[0] = false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        alertDialog$Builder.a.S = ue6.M0(2131752587, null);
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(ue6.M0(2131745355, null), new ew9((byte) 27));
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        alertDialog$Builder.a.setOnDismissListener(new te8(hxbVar, (byte) 16));
        final hd hdVar = alertDialog$Builder.a;
        if (r11.a && file4.exists()) {
            u1a u1aVar = new u1a(activity, file4, (byte) 23);
            hdVar.s0 = "Send log";
            hdVar.t0 = u1aVar;
        }
        hdVar.show();
        hdVar.getWindow().setSoftInputMode(3);
        final View c = hdVar.c(-1);
        c.setEnabled(false);
        bi0Var.setOnRatingChangeListener(new pm0(c));
        c.setOnClickListener(new View.OnClickListener() { // from class: xpc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                bi0 bi0Var2 = bi0.this;
                int rating = bi0Var2.getRating();
                LinearLayout linearLayout2 = linearLayout;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                File file5 = file4;
                hd hdVar2 = hdVar;
                if (rating < 4) {
                    int[] iArr2 = iArr;
                    if (iArr2[0] != 1) {
                        iArr2[0] = 1;
                        bi0Var2.setVisibility(8);
                        textView.setVisibility(8);
                        hdVar2.setTitle(ue6.M0(2131752578, null));
                        editTextBoldCursor2.setVisibility(0);
                        if (file5.exists()) {
                            vh2Var2.setVisibility(0);
                            textView2.setVisibility(0);
                        }
                        linearLayout2.setVisibility(0);
                        ((TextView) c).setText(ue6.M0(2131745355, null).toUpperCase());
                        return;
                    }
                }
                int i4 = dgc.t0;
                TL_phone.setCallRating setcallrating = new TL_phone.setCallRating();
                setcallrating.rating = bi0Var2.getRating();
                ArrayList arrayList = new ArrayList();
                for (int i5 = 0; i5 < linearLayout2.getChildCount(); i5++) {
                    vh2 vh2Var3 = (vh2) linearLayout2.getChildAt(i5);
                    if (vh2Var3.b()) {
                        arrayList.add("#" + vh2Var3.getTag());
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
                ConnectionsManager.getInstance(i).sendRequest(setcallrating, new pt(i4, zArr2, file5, setcallrating, arrayList, activity));
                hdVar2.dismiss();
            }
        });
    }

    public static void k(Activity activity, TLRPC.TL_messageActionPhoneCall tL_messageActionPhoneCall) {
        Iterator<String> it = fg7.s1(dgc.t0).X3.getStringSet("calls_access_hashes", Collections.EMPTY_SET).iterator();
        while (it.hasNext()) {
            String[] split = it.next().split(" ");
            if (split.length >= 2) {
                if (split[0].equals(tL_messageActionPhoneCall.call_id + "")) {
                    try {
                        j(activity, null, tL_messageActionPhoneCall.video, tL_messageActionPhoneCall.call_id, Long.parseLong(split[1]), dgc.t0, true);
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
        if (ConnectionsManager.getInstance(dgc.t0).getConnectionState() == 3) {
            f(null, chat, str, false, false, z, bool, activity, eVar, k5Var);
            return;
        }
        boolean z2 = Settings.System.getInt(activity.getContentResolver(), "airplane_mode_on", 0) != 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M0 = ue6.M0(z2 ? 2131742915 : 2131742913, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ue6.M0(z2 ? 2131742994 : 2131742995, null);
        alertDialog$Builder.j(ue6.M0(2131747545, null), null);
        if (z2) {
            Intent intent = new Intent("android.settings.AIRPLANE_MODE_SETTINGS");
            if (intent.resolveActivity(activity.getPackageManager()) != null) {
                alertDialog$Builder.h(ue6.M0(2131742914, null), new dqc(activity, intent, (byte) 1));
            }
        }
        try {
            alertDialog$Builder.o();
        } catch (Exception e) {
            zd4.g(e, true);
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
            if (fg7.s1(dgc.t0).x2()) {
                i = dgc.t0;
                i5.b(i);
                return;
            }
            if (userFull == null && userFull.phone_calls_private) {
                ij.i0(activity, k5Var.a, user.id);
                return;
            }
            if (ConnectionsManager.getInstance(dgc.t0).getConnectionState() != 3) {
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
                    activity.requestPermissions((String[]) arrayList.toArray(new String[0]), z ? or7.m1 : 101);
                    return;
                }
            }
            boolean z3 = Settings.System.getInt(activity.getContentResolver(), "airplane_mode_on", 0) != 0;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            String M0 = ue6.M0(z3 ? 2131742915 : 2131742913, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ue6.M0(z3 ? 2131742916 : 2131742917, null);
            alertDialog$Builder.j(ue6.M0(2131747545, null), null);
            if (z3) {
                Intent intent = new Intent("android.settings.AIRPLANE_MODE_SETTINGS");
                if (intent.resolveActivity(activity.getPackageManager()) != null) {
                    alertDialog$Builder.h(ue6.M0(2131742914, null), new dqc(activity, intent, (byte) 0));
                }
            }
            try {
                alertDialog$Builder.o();
                return;
            } catch (Exception e) {
                zd4.g(e, true);
                return;
            }
        }
        int i2 = k5Var.a;
        if (fg7.s1(i2).x2()) {
            i = i2;
            i5.b(i);
            return;
        }
        if (userFull == null) {
        }
        if (ConnectionsManager.getInstance(dgc.t0).getConnectionState() != 3) {
        }
    }
}
