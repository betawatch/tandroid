// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.location.Address;
import android.location.Geocoder;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.view.View;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.o;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ob7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ob7(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    private final void a() {
        int[] iArr = (int[]) this.c;
        pp3 pp3Var = (pp3) this.d;
        qe4 qe4Var = (qe4) this.e;
        TLRPC.Document document = (TLRPC.Document) this.f;
        es7 f = es7.f(this.b);
        for (int i = 0; i < 3; i++) {
            f.a(pp3Var, iArr[i]);
        }
        qe4Var.Z(document, "speech_model", 3, 1);
    }

    private final void b() {
        uc4 uc4Var = (uc4) this.c;
        int[] iArr = (int[]) this.d;
        TLMethod tLMethod = (TLMethod) this.e;
        kf kfVar = (kf) this.f;
        int k = wc4.k(uc4Var.a, this.b, tLMethod, new gf(kfVar, (byte) 25), 0);
        iArr[0] = k;
        if (k == 0) {
            wc4.e.postRunnable(new tc4(kfVar, (byte) 2), 0L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        djc djcVar;
        fx4 fx4Var;
        long j;
        fx4 fx4Var2;
        int i;
        jx4 jx4Var = (jx4) this.c;
        int i2 = this.b;
        fx4 fx4Var3 = (fx4) this.d;
        ix4[] ix4VarArr = (ix4[]) this.e;
        int[] iArr = (int[]) this.f;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        try {
            jx4Var.b.c = new ex4(qf6.M0(2131754284, null), qf6.M0(2131754277, null), qf6.M0(2131754272, null), qf6.M0(2131748934, null), jx4.o);
            djcVar = jx4Var.b.s(i2);
            try {
                kx4 kx4Var = jx4Var.b;
                jx4Var.m = (((fx4) kx4Var.e) == null || ((ed4) kx4Var.f) == null) ? false : true;
            } catch (Throwable th) {
                th = th;
                ve4.g(th, true);
                fx4Var = djcVar == null ? (fx4) djcVar.c : (fx4) jx4Var.b.e;
                if (fx4Var == null) {
                }
                if (e21.a) {
                }
                if (fx4Var2 == null) {
                }
                Object[] objArr = new Object[ix4VarArr.length];
                if (fx4Var2 != null) {
                    while (i < ix4VarArr.length) {
                    }
                }
                pl.e3(new oba(jx4Var, fx4Var2, r5, iArr, fx4Var, ix4VarArr, fx4Var3, objArr));
            }
        } catch (Throwable th2) {
            th = th2;
            djcVar = null;
        }
        fx4Var = djcVar == null ? (fx4) djcVar.c : (fx4) jx4Var.b.e;
        if (fx4Var == null) {
            j = elapsedRealtime;
            fx4Var2 = fx4Var;
        } else if (fx4Var3 == null) {
            j = elapsedRealtime;
            fx4Var2 = fx4.l;
        } else {
            j = elapsedRealtime;
            fx4Var2 = null;
        }
        if (e21.a) {
            StringBuilder sb = new StringBuilder("gallery: mode ");
            sb.append(i2);
            sb.append(djcVar == null ? " no change" : (djcVar.a ? " full" : " incremental") + ", " + djcVar.b + " rows read, " + (fx4Var2.a.length + fx4Var2.b.length) + " items");
            sb.append(" in ");
            sb.append(SystemClock.elapsedRealtime() - j);
            sb.append(" ms, cpu ");
            sb.append(SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis);
            sb.append(" ms");
            ve4.b(sb.toString());
        }
        boolean z = fx4Var2 == null && fx4Var2 != fx4Var3;
        Object[] objArr2 = new Object[ix4VarArr.length];
        if (fx4Var2 != null && (z || iArr.length > 0)) {
            for (i = 0; i < ix4VarArr.length; i++) {
                try {
                    ix4VarArr[i].getClass();
                    objArr2[i] = null;
                } catch (Throwable th3) {
                    ve4.g(th3, true);
                }
            }
        }
        pl.e3(new oba(jx4Var, fx4Var2, z, iArr, fx4Var, ix4VarArr, fx4Var3, objArr2));
    }

    private final void d() {
        boolean z;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        i15 i15Var = (i15) this.c;
        Context context = (Context) this.d;
        TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
        qic qicVar = (qic) this.f;
        long j = i15Var.S1;
        o05 o05Var = new o05(i15Var, qicVar, (byte) 2);
        boolean z2 = starGift.limited;
        boolean z3 = true;
        if (z2 && (disallowedGiftsSettings2 = i15Var.R1) != null && disallowedGiftsSettings2.disallow_limited_stargifts) {
            z = true;
        } else {
            z = true;
            z3 = false;
        }
        if (!z2 || (disallowedGiftsSettings = i15Var.R1) == null || !disallowedGiftsSettings.disallow_unique_stargifts) {
            z = false;
        }
        new t05(i15Var, context, this.b, starGift, j, o05Var, z3, z).show();
    }

    private final void e() {
        boolean z;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        Uri uri = (Uri) this.e;
        int i = this.b;
        qd qdVar = (qd) this.f;
        String str = LaunchActivity.C1;
        if (launchActivity.isFinishing()) {
            return;
        }
        if (tLObject == null || launchActivity.p0 == null) {
            ArrayList arrayList = launchActivity.X;
            if (arrayList == null) {
                arrayList = new ArrayList();
                launchActivity.X = arrayList;
            }
            arrayList.add(0, launchActivity.Y);
            launchActivity.Y = null;
            launchActivity.j0(true);
        } else {
            TLRPC.TL_messages_historyImportParsed tL_messages_historyImportParsed = (TLRPC.TL_messages_historyImportParsed) tLObject;
            Bundle k = zt2.k("onlySelect", true);
            k.putString("importTitle", tL_messages_historyImportParsed.title);
            k.putBoolean("allowSwitchAccount", true);
            if (tL_messages_historyImportParsed.pm) {
                k.putInt("dialogsType", 12);
            } else if (tL_messages_historyImportParsed.group) {
                k.putInt("dialogsType", 11);
            } else {
                String uri2 = uri.toString();
                Iterator it = ah7.s1(i).n4.P3.f.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    } else if (uri2.contains((String) it.next())) {
                        k.putInt("dialogsType", 12);
                        z = true;
                        break;
                    }
                }
                if (!z) {
                    Iterator it2 = ah7.s1(i).n4.O3.f.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (uri2.contains((String) it2.next())) {
                            k.putInt("dialogsType", 11);
                            z = true;
                            break;
                        }
                    }
                    if (!z) {
                        k.putInt("dialogsType", 13);
                    }
                }
            }
            if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                SecretMediaViewer.d().c(false, false);
            } else if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
                PhotoViewer.r0().z(false, true);
            } else if (o.F() && o.u().W) {
                o.u().l(false, true);
            }
            ohb.w();
            fd5 fd5Var = fd5.o5;
            if (fd5Var != null) {
                fd5Var.dismiss();
            }
            ow9 ow9Var = ow9.Q0;
            if (ow9Var != null) {
                ow9Var.dismiss();
            }
            if (pl.Q1()) {
                launchActivity.p0.W(true, true);
                launchActivity.r0.W(true, true);
            }
            sl3 sl3Var = new sl3(k);
            sl3Var.E2 = launchActivity;
            ((ActionBarLayout) launchActivity.N()).U(sl3Var, !pl.Q1() ? launchActivity.p0.getFragmentStack().size() <= 1 || !(launchActivity.p0.getFragmentStack().get(launchActivity.p0.getFragmentStack().size() - 1) instanceof gn6) : launchActivity.q0.getFragmentStack().isEmpty() || !(launchActivity.q0.getFragmentStack().get(launchActivity.q0.getFragmentStack().size() - 1) instanceof gn6), false);
        }
        try {
            qdVar.dismiss();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    private final void f() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        pk5 pk5Var = (pk5) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        TLRPC.Updates updates = (TLRPC.Updates) this.f;
        String str = LaunchActivity.C1;
        ArrayList arrayList = launchActivity.e0;
        if (launchActivity.isFinishing()) {
            return;
        }
        try {
            pk5Var.run();
        } catch (Exception e) {
            ve4.g(e, true);
        }
        if (tL_error != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = qf6.M0(R.string.AppName, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                qdVar.U = qf6.M0(2131750639, null);
            } else if (tL_error.text.equals("USERS_TOO_MUCH")) {
                qdVar.U = qf6.M0(2131748822, null);
            } else {
                qdVar.U = qf6.M0(2131748821, null);
            }
            alertDialog$Builder.j(qf6.M0(2131747545, null), null);
            launchActivity.F0(alertDialog$Builder);
            return;
        }
        if (launchActivity.p0 == null || updates == null || updates.chats.isEmpty()) {
            return;
        }
        TLRPC.Chat chat = updates.chats.get(0);
        chat.left = false;
        chat.kicked = false;
        int i = this.b;
        ah7.s1(i).k4(updates.users, false);
        ah7.s1(i).d4(updates.chats, false);
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        if (arrayList.isEmpty() || ah7.s1(i).C(bundle, (e) a10.g(1, arrayList), null, null)) {
            cw1 cw1Var = new cw1(bundle);
            es7.f(i).k(es7.s, new Object[0]);
            ((ActionBarLayout) launchActivity.N()).U(cw1Var, false, true);
        }
    }

    private final void g() {
        c41 b0;
        ArrayList<TLRPC.User> arrayList;
        ArrayList<TLRPC.Chat> arrayList2;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        pk5 pk5Var = (pk5) this.f;
        String str2 = LaunchActivity.C1;
        e eVar = (e) a10.g(1, launchActivity.e0);
        try {
            if (tLObject instanceof TL_chatlists.chatlist_ChatlistInvite) {
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = (TL_chatlists.chatlist_ChatlistInvite) tLObject;
                boolean z = chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite;
                if (z) {
                    TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite = (TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite;
                    arrayList2 = tL_chatlists_chatlistInvite.chats;
                    arrayList = tL_chatlists_chatlistInvite.users;
                } else if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
                    TL_chatlists.TL_chatlists_chatlistInviteAlready tL_chatlists_chatlistInviteAlready = (TL_chatlists.TL_chatlists_chatlistInviteAlready) chatlist_chatlistinvite;
                    arrayList2 = tL_chatlists_chatlistInviteAlready.chats;
                    arrayList = tL_chatlists_chatlistInviteAlready.users;
                } else {
                    arrayList = null;
                    arrayList2 = null;
                }
                int i = this.b;
                int i2 = 0;
                ah7.s1(i).d4(arrayList2, false);
                ah7.s1(i).k4(arrayList, false);
                if (!z || !((TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite).peers.isEmpty()) {
                    jq4 jq4Var = new jq4(eVar, false);
                    jq4Var.P1 = -1;
                    jq4Var.T1 = "";
                    jq4Var.U1 = new ArrayList();
                    jq4Var.W1 = "";
                    jq4Var.Y1 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    jq4Var.Z1 = arrayList3;
                    jq4Var.q2 = -1;
                    jq4Var.t2 = -5;
                    jq4Var.O1 = str;
                    jq4Var.Q1 = chatlist_chatlistinvite;
                    arrayList3.clear();
                    if (z) {
                        TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite2 = (TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_chatlists_chatlistInvite2.title;
                        jq4Var.T1 = tL_textWithEntities.text;
                        jq4Var.U1 = tL_textWithEntities.entities;
                        jq4Var.V1 = tL_chatlists_chatlistInvite2.title_noanimate;
                        jq4Var.X1 = tL_chatlists_chatlistInvite2.peers;
                    } else if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
                        TL_chatlists.TL_chatlists_chatlistInviteAlready tL_chatlists_chatlistInviteAlready2 = (TL_chatlists.TL_chatlists_chatlistInviteAlready) chatlist_chatlistinvite;
                        jq4Var.X1 = tL_chatlists_chatlistInviteAlready2.missing_peers;
                        jq4Var.a2 = tL_chatlists_chatlistInviteAlready2.already_peers;
                        jq4Var.P1 = tL_chatlists_chatlistInviteAlready2.filter_id;
                        ArrayList arrayList4 = eVar.getMessagesController().I0;
                        if (arrayList4 != null) {
                            while (true) {
                                if (i2 >= arrayList4.size()) {
                                    break;
                                }
                                gg7 gg7Var = (gg7) arrayList4.get(i2);
                                if (gg7Var.a == jq4Var.P1) {
                                    jq4Var.T1 = gg7Var.b;
                                    jq4Var.U1 = gg7Var.c;
                                    jq4Var.V1 = gg7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    jq4Var.V0();
                    eVar.showDialog(jq4Var);
                    pk5Var.run();
                    return;
                }
                b0 = c41.b0(eVar);
            } else {
                b0 = c41.b0(eVar);
            }
            pk5Var.run();
            return;
        } catch (Exception e) {
            ve4.g(e, true);
            return;
        }
        zzb.x(null, 2131747927, b0, null);
    }

    private final void h() {
        ((da6) this.c).v((String) this.d, this.b + 1, (String) this.e, (String) this.f);
    }

    private final void i() {
        bl6 bl6Var = (bl6) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        String str3 = (String) this.f;
        ArrayList arrayList = new ArrayList();
        j5 j5Var = new j5();
        j5Var.b = "inapp";
        j5Var.a = str;
        arrayList.add(j5Var.a());
        ve4.b("LoginBilling querying \"" + str + "\" product");
        bj0.h().o(arrayList, new mg(bl6Var, str, str2, str3, this.b));
    }

    private final void j() {
        d47 d47Var = (d47) this.c;
        Pair pair = (Pair) this.d;
        d47Var.b.i.O(((Integer) pair.first).intValue(), (t37) pair.second, (ke6) this.e, (hx6) this.f, this.b);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00dd A[Catch: all -> 0x0103, Exception -> 0x0106, TRY_ENTER, TryCatch #15 {Exception -> 0x0106, all -> 0x0103, blocks: (B:29:0x0094, B:42:0x00dd, B:44:0x00e2, B:45:0x00e5, B:55:0x00fa, B:57:0x00ff, B:58:0x0102), top: B:28:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e2 A[Catch: all -> 0x0103, Exception -> 0x0106, TryCatch #15 {Exception -> 0x0106, all -> 0x0103, blocks: (B:29:0x0094, B:42:0x00dd, B:44:0x00e2, B:45:0x00e5, B:55:0x00fa, B:57:0x00ff, B:58:0x0102), top: B:28:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fa A[Catch: all -> 0x0103, Exception -> 0x0106, TRY_ENTER, TryCatch #15 {Exception -> 0x0106, all -> 0x0103, blocks: (B:29:0x0094, B:42:0x00dd, B:44:0x00e2, B:45:0x00e5, B:55:0x00fa, B:57:0x00ff, B:58:0x0102), top: B:28:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ff A[Catch: all -> 0x0103, Exception -> 0x0106, TryCatch #15 {Exception -> 0x0106, all -> 0x0103, blocks: (B:29:0x0094, B:42:0x00dd, B:44:0x00e2, B:45:0x00e5, B:55:0x00fa, B:57:0x00ff, B:58:0x0102), top: B:28:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0142 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void k() {
        SQLitePreparedStatement sQLitePreparedStatement;
        NativeByteBuffer nativeByteBuffer;
        NativeByteBuffer nativeByteBuffer2;
        pj7 pj7Var = (pj7) this.c;
        int i = this.b;
        ArrayList arrayList = (ArrayList) this.d;
        TL_feed.FeedPosition feedPosition = (TL_feed.FeedPosition) this.e;
        TL_feed.FeedPosition feedPosition2 = (TL_feed.FeedPosition) this.f;
        int i2 = 1;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r6 = null;
        NativeByteBuffer nativeByteBuffer3 = null;
        NativeByteBuffer nativeByteBuffer4 = null;
        sQLitePreparedStatement2 = null;
        sQLitePreparedStatement2 = null;
        int i3 = 0;
        try {
            pj7Var.b.beginTransaction();
            try {
                pj7Var.b.executeFast("DELETE FROM news_feed_messages WHERE feed_type = " + i).stepThis().dispose();
                SQLitePreparedStatement executeFast = pj7Var.b.executeFast("REPLACE INTO news_feed_messages VALUES(?, ?, ?, ?, ?, ?)");
                while (i3 < arrayList.size()) {
                    try {
                        TLRPC.Message message = (TLRPC.Message) arrayList.get(i3);
                        if (message != null && message.peer_id != null) {
                            NativeByteBuffer nativeByteBuffer5 = new NativeByteBuffer(message.getObjectSize());
                            try {
                                message.serializeToStream(nativeByteBuffer5);
                                executeFast.requery();
                                executeFast.bindInteger(1, i);
                                executeFast.bindInteger(2, i3);
                                executeFast.bindLong(3, u87.B0(message));
                                executeFast.bindInteger(4, message.id);
                                executeFast.bindInteger(5, message.date);
                                executeFast.bindByteBuffer(6, nativeByteBuffer5);
                                executeFast.step();
                                nativeByteBuffer5.reuse();
                            } catch (Throwable th) {
                                nativeByteBuffer5.reuse();
                                throw th;
                            }
                        }
                        i3++;
                    } catch (Exception e) {
                        e = e;
                        i3 = 1;
                        sQLitePreparedStatement = null;
                        sQLitePreparedStatement2 = executeFast;
                    } catch (Throwable th2) {
                        th = th2;
                        sQLitePreparedStatement = null;
                    }
                }
                sQLitePreparedStatement = pj7Var.b.executeFast("REPLACE INTO news_feed_state VALUES(?, ?, ?, ?)");
                try {
                    sQLitePreparedStatement.requery();
                    sQLitePreparedStatement.bindInteger(1, i);
                    if (feedPosition != null) {
                        try {
                            if (feedPosition.peer != null) {
                                nativeByteBuffer = new NativeByteBuffer(feedPosition.getObjectSize());
                                try {
                                    feedPosition.serializeToStream(nativeByteBuffer);
                                    sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer);
                                    if (feedPosition2 != null || feedPosition2.peer == null) {
                                        sQLitePreparedStatement.bindNull(3);
                                    } else {
                                        nativeByteBuffer2 = new NativeByteBuffer(feedPosition2.getObjectSize());
                                        try {
                                            feedPosition2.serializeToStream(nativeByteBuffer2);
                                            sQLitePreparedStatement.bindByteBuffer(3, nativeByteBuffer2);
                                            nativeByteBuffer4 = nativeByteBuffer2;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            nativeByteBuffer3 = nativeByteBuffer;
                                            if (nativeByteBuffer3 != null) {
                                                nativeByteBuffer3.reuse();
                                            }
                                            if (nativeByteBuffer2 != null) {
                                                nativeByteBuffer2.reuse();
                                            }
                                            throw th;
                                        }
                                    }
                                    sQLitePreparedStatement.bindLong(4, System.currentTimeMillis());
                                    sQLitePreparedStatement.step();
                                    if (nativeByteBuffer != null) {
                                        nativeByteBuffer.reuse();
                                    }
                                    if (nativeByteBuffer4 != null) {
                                        nativeByteBuffer4.reuse();
                                    }
                                    pj7Var.b.commitTransaction();
                                    if (executeFast != null) {
                                        executeFast.dispose();
                                    }
                                    sQLitePreparedStatement.dispose();
                                } catch (Throwable th4) {
                                    th = th4;
                                    nativeByteBuffer2 = nativeByteBuffer4;
                                    nativeByteBuffer3 = nativeByteBuffer;
                                    if (nativeByteBuffer3 != null) {
                                    }
                                    if (nativeByteBuffer2 != null) {
                                    }
                                    throw th;
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            nativeByteBuffer2 = null;
                            if (nativeByteBuffer3 != null) {
                            }
                            if (nativeByteBuffer2 != null) {
                            }
                            throw th;
                        }
                    }
                    sQLitePreparedStatement.bindNull(2);
                    nativeByteBuffer = null;
                    if (feedPosition2 != null) {
                    }
                    sQLitePreparedStatement.bindNull(3);
                    sQLitePreparedStatement.bindLong(4, System.currentTimeMillis());
                    sQLitePreparedStatement.step();
                    if (nativeByteBuffer != null) {
                    }
                    if (nativeByteBuffer4 != null) {
                    }
                    pj7Var.b.commitTransaction();
                    if (executeFast != null) {
                    }
                    sQLitePreparedStatement.dispose();
                } catch (Exception e2) {
                    e = e2;
                    sQLitePreparedStatement2 = executeFast;
                    i3 = 1;
                    try {
                        pj7Var.p(e, true);
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        if (i3 == 0) {
                            try {
                                pj7Var.b.commitTransaction();
                            } catch (Exception unused) {
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        i2 = i3;
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        if (i2 != 0) {
                            try {
                                pj7Var.b.commitTransaction();
                            } catch (Exception unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    sQLitePreparedStatement2 = executeFast;
                    if (sQLitePreparedStatement2 != null) {
                    }
                    if (sQLitePreparedStatement != null) {
                    }
                    if (i2 != 0) {
                    }
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                i3 = 1;
                sQLitePreparedStatement = null;
                pj7Var.p(e, true);
                if (sQLitePreparedStatement2 != null) {
                }
                if (sQLitePreparedStatement != null) {
                }
                if (i3 == 0) {
                }
            } catch (Throwable th8) {
                th = th8;
                sQLitePreparedStatement = null;
            }
        } catch (Exception e4) {
            e = e4;
        } catch (Throwable th9) {
            th = th9;
            sQLitePreparedStatement = null;
            i2 = i3;
            if (sQLitePreparedStatement2 != null) {
            }
            if (sQLitePreparedStatement != null) {
            }
            if (i2 != 0) {
            }
            throw th;
        }
    }

    private final void l() {
        es7 es7Var = (es7) this.c;
        View view = (View) this.d;
        xr7 xr7Var = (xr7) this.e;
        wr7 wr7Var = (wr7) this.f;
        view.removeOnAttachStateChangeListener(xr7Var);
        es7Var.n(wr7Var, this.b);
    }

    private final void m() {
        v0a v0aVar = (v0a) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == v0aVar.F) {
            v0aVar.d = arrayList;
            v0aVar.e = arrayList2;
            v0aVar.I = arrayList3;
            v0aVar.f.f(arrayList, null);
            v0aVar.E = false;
            v0aVar.f();
            v0aVar.F();
        }
    }

    private final void n() {
        TLObject tLObject = (TLObject) this.c;
        boolean[] zArr = (boolean[]) this.d;
        qic qicVar = (qic) this.e;
        TL_account.updateEmojiStatus updateemojistatus = (TL_account.updateEmojiStatus) this.f;
        if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
            if (zArr[0]) {
                return;
            }
            zArr[0] = true;
            qicVar.a("SERVER_ERROR");
            return;
        }
        int i = this.b;
        TLRPC.User f = ygc.h(i).f();
        if (f != null) {
            f.emoji_status = updateemojistatus.emoji_status;
            es7.f(i).k(es7.p5, f);
            ah7.s1(i).y5(f.id, f.emoji_status);
        }
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        qicVar.a(null);
    }

    private final void o() {
        int i;
        eta etaVar = (eta) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        u87 u87Var = (u87) this.e;
        md2 md2Var = (md2) this.f;
        int[] iArr = etaVar.e;
        RLottieNative[] rLottieNativeArr = etaVar.g1;
        if (etaVar.X0) {
            pl.e3(new cta(etaVar, (byte) 2));
            return;
        }
        boolean z = false;
        int i2 = 0;
        while (true) {
            int length = rLottieNativeArr.length;
            i = this.b;
            if (i2 >= length) {
                break;
            }
            if (rLottieNativeArr[i2] == null) {
                int i3 = i2 == 0 ? 1 : i2 == 1 ? 8 : i2 == 2 ? 14 : i2 == 3 ? 20 : 2;
                if (i3 < tL_messages_stickerSet.documents.size()) {
                    TLRPC.Document document = tL_messages_stickerSet.documents.get(i3);
                    qe4.H(ygc.t0);
                    String x2 = pl.x2(qe4.L(document, null, true, true), 0);
                    if (TextUtils.isEmpty(x2)) {
                        pl.e3(new dta(document, i, u87Var, md2Var, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        rLottieNativeArr[i2] = RLottieNative.b(x2, iArr, null, null);
                        etaVar.h1[i2] = iArr[0];
                    }
                }
            }
            i2++;
        }
        if (z) {
            pl.e3(new cta(etaVar, (byte) 3));
        } else {
            pl.e3(new q49((Object) etaVar, i, (Object) md2Var, (byte) 12));
        }
    }

    private final void p() {
        b61 b61Var = (b61) this.c;
        ly0[] ly0VarArr = (ly0[]) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        b61Var.setLoading(false);
        ly0 ly0Var = ly0VarArr[0];
        if (ly0Var != null) {
            ly0Var.dismiss();
        }
        c3b.v(this.b, false).P();
        e S = LaunchActivity.S();
        if (S != null) {
            c41.b0(S).V(Collections.singletonList(tLObject), qf6.M0(2131744620, null), pl.U2(qf6.a0(null, null, 2131744619, str)), null).k(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:244:0x05a9 A[Catch: Exception -> 0x091b, TryCatch #3 {Exception -> 0x091b, blocks: (B:235:0x0553, B:237:0x055d, B:239:0x0563, B:240:0x0566, B:242:0x05a3, B:244:0x05a9, B:246:0x05af, B:247:0x05b2, B:249:0x05b7, B:251:0x05bd, B:252:0x05c0, B:255:0x05c9, B:257:0x05d3, B:259:0x05e3, B:261:0x05ef, B:263:0x05fb, B:266:0x0643, B:268:0x0649, B:269:0x064c, B:271:0x0655, B:272:0x0658, B:273:0x0662, B:276:0x066c, B:282:0x067f, B:284:0x0685, B:292:0x06b6, B:294:0x06bc, B:296:0x06da, B:297:0x06eb, B:299:0x06ef, B:301:0x0706, B:302:0x070a, B:304:0x0710, B:305:0x0714, B:406:0x06e3, B:408:0x060b, B:410:0x061b, B:412:0x0625, B:414:0x063e, B:420:0x056c, B:422:0x0576, B:424:0x057c, B:425:0x057f, B:426:0x0583, B:428:0x058d, B:430:0x0593, B:432:0x0599, B:433:0x059c), top: B:234:0x0553 }] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x05d3 A[Catch: Exception -> 0x091b, TryCatch #3 {Exception -> 0x091b, blocks: (B:235:0x0553, B:237:0x055d, B:239:0x0563, B:240:0x0566, B:242:0x05a3, B:244:0x05a9, B:246:0x05af, B:247:0x05b2, B:249:0x05b7, B:251:0x05bd, B:252:0x05c0, B:255:0x05c9, B:257:0x05d3, B:259:0x05e3, B:261:0x05ef, B:263:0x05fb, B:266:0x0643, B:268:0x0649, B:269:0x064c, B:271:0x0655, B:272:0x0658, B:273:0x0662, B:276:0x066c, B:282:0x067f, B:284:0x0685, B:292:0x06b6, B:294:0x06bc, B:296:0x06da, B:297:0x06eb, B:299:0x06ef, B:301:0x0706, B:302:0x070a, B:304:0x0710, B:305:0x0714, B:406:0x06e3, B:408:0x060b, B:410:0x061b, B:412:0x0625, B:414:0x063e, B:420:0x056c, B:422:0x0576, B:424:0x057c, B:425:0x057f, B:426:0x0583, B:428:0x058d, B:430:0x0593, B:432:0x0599, B:433:0x059c), top: B:234:0x0553 }] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x066c A[Catch: Exception -> 0x091b, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x091b, blocks: (B:235:0x0553, B:237:0x055d, B:239:0x0563, B:240:0x0566, B:242:0x05a3, B:244:0x05a9, B:246:0x05af, B:247:0x05b2, B:249:0x05b7, B:251:0x05bd, B:252:0x05c0, B:255:0x05c9, B:257:0x05d3, B:259:0x05e3, B:261:0x05ef, B:263:0x05fb, B:266:0x0643, B:268:0x0649, B:269:0x064c, B:271:0x0655, B:272:0x0658, B:273:0x0662, B:276:0x066c, B:282:0x067f, B:284:0x0685, B:292:0x06b6, B:294:0x06bc, B:296:0x06da, B:297:0x06eb, B:299:0x06ef, B:301:0x0706, B:302:0x070a, B:304:0x0710, B:305:0x0714, B:406:0x06e3, B:408:0x060b, B:410:0x061b, B:412:0x0625, B:414:0x063e, B:420:0x056c, B:422:0x0576, B:424:0x057c, B:425:0x057f, B:426:0x0583, B:428:0x058d, B:430:0x0593, B:432:0x0599, B:433:0x059c), top: B:234:0x0553 }] */
    /* JADX WARN: Removed duplicated region for block: B:291:0x06b4  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x080b A[Catch: Exception -> 0x094f, TryCatch #0 {Exception -> 0x094f, blocks: (B:309:0x0725, B:310:0x0738, B:312:0x073e, B:314:0x074a, B:316:0x0754, B:318:0x0762, B:319:0x0768, B:321:0x076e, B:323:0x0778, B:325:0x0786, B:326:0x078a, B:328:0x0790, B:330:0x079a, B:332:0x07a8, B:333:0x07ac, B:335:0x07b2, B:337:0x07b8, B:339:0x07c2, B:341:0x07c8, B:342:0x07cb, B:343:0x07d0, B:346:0x07d7, B:348:0x07dd, B:353:0x07ef, B:355:0x07f5, B:357:0x080b, B:364:0x081c, B:366:0x0828, B:368:0x0861, B:370:0x0878, B:371:0x087c, B:373:0x0882, B:374:0x0886, B:376:0x0890, B:377:0x089c, B:379:0x08a2, B:380:0x08ac, B:384:0x08b9, B:386:0x08bf, B:388:0x08cb, B:390:0x0904, B:391:0x0911, B:350:0x07eb), top: B:308:0x0725 }] */
    /* JADX WARN: Removed duplicated region for block: B:418:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x05c7  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        e Q;
        boolean z;
        String lowerCase;
        yg6 yg6Var;
        int i;
        String str2;
        int i2;
        List<Address> fromLocationName;
        List<Address> fromLocationName2;
        HashSet hashSet;
        HashSet hashSet2;
        int i3;
        Locale locale;
        String str3;
        List<Address> list;
        List<Address> list2;
        HashSet hashSet3;
        HashSet hashSet4;
        int i4;
        String thoroughfare;
        Address address;
        boolean z2;
        boolean z3;
        String countryName;
        HashSet hashSet5;
        boolean z4;
        boolean z5;
        StringBuilder sb;
        boolean z6;
        String str4;
        int i5;
        final long j;
        long j2;
        long j3;
        str = "";
        long j4 = 0;
        Address address2 = null;
        int i6 = 0;
        switch (this.a) {
            case 0:
                ah7 ah7Var = (ah7) this.c;
                p64 p64Var = (p64) this.d;
                p64Var.b(ah7Var.currentAccount, (ConcurrentHashMap) this.e, (ConcurrentHashMap) this.f, this.b);
                pl.e3(new pd7(ah7Var, p64Var, (byte) 0));
                break;
            case 1:
                int i7 = this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                if (LaunchActivity.E1 && (Q = LaunchActivity.Q()) != null && Q.getParentActivity() != null) {
                    k86 k86Var = new k86(11, i7, null, Q.getParentActivity(), Q);
                    k86Var.o1(chat, arrayList, arrayList2, arrayList3, null);
                    k86Var.show();
                    break;
                }
                break;
            case 2:
                SharedPreferences sharedPreferences = (SharedPreferences) this.c;
                TLRPC.TL_help_support tL_help_support = (TLRPC.TL_help_support) this.d;
                qd qdVar = (qd) this.e;
                int i8 = this.b;
                e eVar = (e) this.f;
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putLong("support_id2", tL_help_support.user.id);
                SerializedData serializedData = new SerializedData();
                tL_help_support.user.serializeToStream(serializedData);
                edit.putString("support_user", Base64.encodeToString(serializedData.toByteArray(), 0));
                edit.commit();
                serializedData.cleanup();
                try {
                    qdVar.dismiss();
                    z = true;
                } catch (Exception e) {
                    z = true;
                    ve4.g(e, true);
                }
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(tL_help_support.user);
                pj7.a0(i8).o1(arrayList4, null, z, z);
                ah7.s1(i8).j4(tL_help_support.user, false, false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", tL_help_support.user.id);
                eVar.presentFragment(new cw1(bundle));
                break;
            case 3:
                qd[] qdVarArr = (qd[]) this.c;
                int[] iArr = (int[]) this.d;
                int i9 = this.b;
                jn1 jn1Var = (jn1) this.e;
                e eVar2 = (e) this.f;
                byte b = 0;
                qd qdVar2 = qdVarArr[0];
                if (qdVar2 != null) {
                    qdVar2.setOnCancelListener(new nf(iArr, i9, jn1Var, b));
                    eVar2.showDialog(qdVarArr[0]);
                    break;
                }
                break;
            case 4:
                o oVar = (o) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.e;
                String str5 = (String) this.f;
                int i10 = this.b;
                ArrayList arrayList6 = new ArrayList();
                int size = arrayList5.size();
                for (int i11 = 0; i11 < size; i11++) {
                    Object obj = arrayList5.get(i11);
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) hashMap.get(obj);
                    if (obj instanceof TL_iv.RichText) {
                        TL_iv.RichText richText = (TL_iv.RichText) obj;
                        CharSequence z7 = o.z(oVar, oVar.v0[0].c.F, null, richText, richText, pageBlock, 1000);
                        if (!TextUtils.isEmpty(z7)) {
                            lowerCase = z7.toString().toLowerCase();
                        }
                        lowerCase = null;
                    } else {
                        if (obj instanceof String) {
                            lowerCase = ((String) obj).toLowerCase();
                        }
                        lowerCase = null;
                    }
                    if (lowerCase != null) {
                        int i12 = 0;
                        while (true) {
                            int indexOf = lowerCase.indexOf(str5, i12);
                            if (indexOf >= 0) {
                                int length = str5.length() + indexOf;
                                if (indexOf == 0 || pl.K1(lowerCase.charAt(indexOf - 1))) {
                                    bx bxVar = new bx();
                                    bxVar.a = indexOf;
                                    bxVar.c = pageBlock;
                                    bxVar.b = obj;
                                    arrayList6.add(bxVar);
                                }
                                i12 = length;
                            }
                        }
                    }
                }
                pl.e3(new ft6((Object) oVar, i10, (Object) arrayList6, (Object) str5, (byte) 4));
                break;
            case 5:
                yg6 yg6Var2 = (yg6) this.c;
                Locale locale2 = (Locale) this.d;
                String str6 = (String) this.e;
                Locale locale3 = (Locale) this.f;
                int i13 = this.b;
                yg6Var2.getClass();
                ArrayList arrayList7 = new ArrayList();
                try {
                    i2 = yg6Var2.e ? 10 : 5;
                    fromLocationName = new Geocoder(a.b, locale2).getFromLocationName(str6, 5);
                    fromLocationName2 = yg6Var2.d ? new Geocoder(a.b, locale3).getFromLocationName(str6, 5) : null;
                    hashSet = new HashSet();
                    hashSet2 = new HashSet();
                    i3 = 0;
                } catch (Exception unused) {
                }
                while (i3 < fromLocationName.size()) {
                    Address address3 = fromLocationName.get(i3);
                    Address address4 = (fromLocationName2 == null || i3 >= fromLocationName2.size()) ? address2 : fromLocationName2.get(i3);
                    if (address3.hasLatitude() && address3.hasLongitude()) {
                        HashSet hashSet6 = hashSet2;
                        double latitude = address3.getLatitude();
                        i4 = i3;
                        double longitude = address3.getLongitude();
                        locale = locale2;
                        StringBuilder sb2 = new StringBuilder();
                        str3 = str;
                        StringBuilder sb3 = new StringBuilder();
                        list = fromLocationName2;
                        StringBuilder sb4 = new StringBuilder();
                        String locality = address3.getLocality();
                        if (TextUtils.isEmpty(locality)) {
                            locality = address3.getAdminArea();
                        }
                        list2 = fromLocationName;
                        String str7 = locality;
                        if (address4 != null && TextUtils.isEmpty(address4.getLocality())) {
                            address4.getAdminArea();
                        }
                        i = i13;
                        try {
                            thoroughfare = address3.getThoroughfare();
                            str2 = str6;
                        } catch (Exception unused2) {
                            yg6Var = yg6Var2;
                        }
                        if (TextUtils.isEmpty(thoroughfare)) {
                            address = address4;
                        } else {
                            address = address4;
                            try {
                            } catch (Exception unused3) {
                                yg6Var = yg6Var2;
                            }
                            if (!TextUtils.equals(thoroughfare, address3.getAdminArea())) {
                                if (sb4.length() > 0) {
                                    sb4.append(", ");
                                }
                                sb4.append(thoroughfare);
                                z2 = false;
                                if (TextUtils.isEmpty(str7)) {
                                    z3 = true;
                                } else {
                                    if (sb3.length() > 0) {
                                        sb3.append(", ");
                                    }
                                    sb3.append(str7);
                                    if (sb4 != null) {
                                        if (sb4.length() > 0) {
                                            sb4.append(", ");
                                        }
                                        sb4.append(str7);
                                    }
                                    z3 = false;
                                }
                                StringBuilder sb5 = sb4;
                                countryName = address3.getCountryName();
                                if (TextUtils.isEmpty(countryName)) {
                                    hashSet5 = hashSet;
                                    z4 = z2;
                                    z5 = z3;
                                } else {
                                    z4 = z2;
                                    z5 = z3;
                                    if ("US".equals(address3.getCountryCode()) || "AE".equals(address3.getCountryCode()) || ("GB".equals(address3.getCountryCode()) && "en".equals(locale.getLanguage()))) {
                                        String[] split = countryName.split(" ");
                                        int length2 = split.length;
                                        hashSet5 = hashSet;
                                        str4 = str3;
                                        int i14 = 0;
                                        while (i14 < length2) {
                                            int i15 = i14;
                                            String str8 = split[i15];
                                            if (str8.length() > 0) {
                                                i5 = length2;
                                                str4 = str4 + str8.charAt(0);
                                            } else {
                                                i5 = length2;
                                            }
                                            i14 = i15 + 1;
                                            length2 = i5;
                                        }
                                    } else {
                                        hashSet5 = hashSet;
                                        str4 = countryName;
                                    }
                                    if (sb3.length() > 0) {
                                        sb3.append(", ");
                                    }
                                    sb3.append(str4);
                                    if (sb2.length() > 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(countryName);
                                }
                                if (yg6Var2.e) {
                                    StringBuilder sb6 = new StringBuilder();
                                    try {
                                        String addressLine = address3.getAddressLine(0);
                                        if (!TextUtils.isEmpty(addressLine)) {
                                            sb6.append(addressLine);
                                        }
                                    } catch (Exception unused4) {
                                    }
                                    if (sb6.length() > 0) {
                                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                        tL_messageMediaVenue.geo = tL_geoPoint;
                                        tL_geoPoint.lat = latitude;
                                        tL_geoPoint._long = longitude;
                                        tL_messageMediaVenue.query_id = -1L;
                                        tL_messageMediaVenue.title = sb6.toString();
                                        tL_messageMediaVenue.icon = "pin";
                                        tL_messageMediaVenue.address = qf6.M0(2131747316, null);
                                        arrayList7.add(tL_messageMediaVenue);
                                    }
                                    hashSet4 = hashSet6;
                                    yg6Var = yg6Var2;
                                } else {
                                    if (sb5 == null || sb5.length() <= 0) {
                                        yg6Var = yg6Var2;
                                        sb = sb2;
                                    } else {
                                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = new TLRPC.TL_messageMediaVenue();
                                        TLRPC.TL_geoPoint tL_geoPoint2 = new TLRPC.TL_geoPoint();
                                        tL_messageMediaVenue2.geo = tL_geoPoint2;
                                        tL_geoPoint2.lat = latitude;
                                        tL_geoPoint2._long = longitude;
                                        tL_messageMediaVenue2.query_id = -1L;
                                        tL_messageMediaVenue2.title = sb5.toString();
                                        tL_messageMediaVenue2.icon = "pin";
                                        tL_messageMediaVenue2.address = z4 ? qf6.M0(2131747309, null) : qf6.M0(2131747174, null);
                                        if (address != null) {
                                            TL_stories.TL_geoPointAddress tL_geoPointAddress = new TL_stories.TL_geoPointAddress();
                                            tL_messageMediaVenue2.geoAddress = tL_geoPointAddress;
                                            tL_geoPointAddress.country_iso2 = address.getCountryCode();
                                            String locality2 = address.getLocality();
                                            if (TextUtils.isEmpty(locality2)) {
                                                locality2 = address.getAdminArea();
                                            }
                                            if (TextUtils.isEmpty(locality2)) {
                                                locality2 = address.getSubAdminArea();
                                            }
                                            String adminArea = address.getAdminArea();
                                            StringBuilder sb7 = new StringBuilder();
                                            if (TextUtils.isEmpty(adminArea)) {
                                                yg6Var = yg6Var2;
                                                sb = sb2;
                                            } else {
                                                yg6Var = yg6Var2;
                                                try {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress2 = tL_messageMediaVenue2.geoAddress;
                                                    tL_geoPointAddress2.state = adminArea;
                                                    sb = sb2;
                                                    tL_geoPointAddress2.flags |= 1;
                                                } catch (Exception unused5) {
                                                }
                                            }
                                            if (!TextUtils.isEmpty(locality2)) {
                                                TL_stories.TL_geoPointAddress tL_geoPointAddress3 = tL_messageMediaVenue2.geoAddress;
                                                tL_geoPointAddress3.city = locality2;
                                                tL_geoPointAddress3.flags |= 2;
                                            }
                                            if (!z4) {
                                                String thoroughfare2 = (TextUtils.equals(address.getThoroughfare(), str7) || TextUtils.equals(address.getThoroughfare(), address.getCountryName())) ? null : address.getThoroughfare();
                                                if (TextUtils.isEmpty(thoroughfare2) && !TextUtils.equals(address.getSubLocality(), str7) && !TextUtils.equals(address.getSubLocality(), address.getCountryName())) {
                                                    thoroughfare2 = address.getSubLocality();
                                                }
                                                if (TextUtils.isEmpty(thoroughfare2) && !TextUtils.equals(address.getLocality(), str7) && !TextUtils.equals(address.getLocality(), address.getCountryName())) {
                                                    thoroughfare2 = address.getLocality();
                                                }
                                                if (TextUtils.isEmpty(thoroughfare2) || TextUtils.equals(thoroughfare2, adminArea) || TextUtils.equals(thoroughfare2, address.getCountryName())) {
                                                    sb7 = null;
                                                } else {
                                                    if (sb7.length() > 0) {
                                                        sb7.append(", ");
                                                    }
                                                    sb7.append(thoroughfare2);
                                                }
                                                if (!TextUtils.isEmpty(sb7)) {
                                                    int i16 = 0;
                                                    while (true) {
                                                        String[] strArr = kh6.Q;
                                                        if (i16 < 19) {
                                                            if (strArr[i16].equalsIgnoreCase(sb7.toString())) {
                                                                z6 = true;
                                                            } else {
                                                                i16++;
                                                            }
                                                        }
                                                    }
                                                }
                                                z6 = false;
                                                if (!TextUtils.isEmpty(sb7)) {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress4 = tL_messageMediaVenue2.geoAddress;
                                                    tL_geoPointAddress4.flags |= 4;
                                                    tL_geoPointAddress4.street = sb7.toString();
                                                }
                                                if (!z6) {
                                                    arrayList7.add(tL_messageMediaVenue2);
                                                    if (arrayList7.size() >= i2) {
                                                        pl.e3(new ft6((Object) yg6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            yg6Var = yg6Var2;
                                            sb = sb2;
                                        }
                                        z6 = false;
                                        if (!z6) {
                                        }
                                    }
                                    if (z5) {
                                        hashSet4 = hashSet6;
                                    } else {
                                        String sb8 = sb3.toString();
                                        hashSet4 = hashSet6;
                                        if (!hashSet4.contains(sb8)) {
                                            TLRPC.TL_messageMediaVenue tL_messageMediaVenue3 = new TLRPC.TL_messageMediaVenue();
                                            TLRPC.TL_geoPoint tL_geoPoint3 = new TLRPC.TL_geoPoint();
                                            tL_messageMediaVenue3.geo = tL_geoPoint3;
                                            tL_geoPoint3.lat = latitude;
                                            tL_geoPoint3._long = longitude;
                                            tL_messageMediaVenue3.query_id = -1L;
                                            tL_messageMediaVenue3.title = sb3.toString();
                                            tL_messageMediaVenue3.icon = "city";
                                            tL_messageMediaVenue3.emoji = kh6.b(address3.getCountryCode());
                                            hashSet4.add(tL_messageMediaVenue3.title);
                                            tL_messageMediaVenue3.address = qf6.M0(2131747309, null);
                                            if (address != null) {
                                                TL_stories.TL_geoPointAddress tL_geoPointAddress5 = new TL_stories.TL_geoPointAddress();
                                                tL_messageMediaVenue3.geoAddress = tL_geoPointAddress5;
                                                tL_geoPointAddress5.country_iso2 = address.getCountryCode();
                                                String locality3 = address.getLocality();
                                                if (TextUtils.isEmpty(locality3)) {
                                                    locality3 = address.getAdminArea();
                                                }
                                                if (TextUtils.isEmpty(locality3)) {
                                                    locality3 = address.getSubAdminArea();
                                                }
                                                String adminArea2 = address.getAdminArea();
                                                if (!TextUtils.isEmpty(adminArea2)) {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress6 = tL_messageMediaVenue3.geoAddress;
                                                    tL_geoPointAddress6.state = adminArea2;
                                                    tL_geoPointAddress6.flags |= 1;
                                                }
                                                if (!TextUtils.isEmpty(locality3)) {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress7 = tL_messageMediaVenue3.geoAddress;
                                                    tL_geoPointAddress7.city = locality3;
                                                    tL_geoPointAddress7.flags |= 2;
                                                }
                                            }
                                            arrayList7.add(tL_messageMediaVenue3);
                                            if (arrayList7.size() >= i2) {
                                                pl.e3(new ft6((Object) yg6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                                            }
                                        }
                                    }
                                    if (sb.length() > 0) {
                                        hashSet3 = hashSet5;
                                        if (hashSet3.contains(sb.toString())) {
                                            continue;
                                        } else {
                                            TLRPC.TL_messageMediaVenue tL_messageMediaVenue4 = new TLRPC.TL_messageMediaVenue();
                                            TLRPC.TL_geoPoint tL_geoPoint4 = new TLRPC.TL_geoPoint();
                                            tL_messageMediaVenue4.geo = tL_geoPoint4;
                                            tL_geoPoint4.lat = latitude;
                                            tL_geoPoint4._long = longitude;
                                            tL_messageMediaVenue4.query_id = -1L;
                                            tL_messageMediaVenue4.title = sb.toString();
                                            tL_messageMediaVenue4.icon = "country";
                                            tL_messageMediaVenue4.emoji = kh6.b(address3.getCountryCode());
                                            hashSet3.add(tL_messageMediaVenue4.title);
                                            tL_messageMediaVenue4.address = qf6.M0(2131751711, null);
                                            if (address != null) {
                                                TL_stories.TL_geoPointAddress tL_geoPointAddress8 = new TL_stories.TL_geoPointAddress();
                                                tL_messageMediaVenue4.geoAddress = tL_geoPointAddress8;
                                                tL_geoPointAddress8.country_iso2 = address.getCountryCode();
                                            }
                                            arrayList7.add(tL_messageMediaVenue4);
                                            if (arrayList7.size() >= i2) {
                                                pl.e3(new ft6((Object) yg6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                                            }
                                        }
                                    }
                                }
                                hashSet3 = hashSet5;
                            }
                        }
                        String subLocality = address3.getSubLocality();
                        if (TextUtils.isEmpty(subLocality)) {
                            String locality4 = address3.getLocality();
                            if (TextUtils.isEmpty(locality4) || TextUtils.equals(locality4, str7)) {
                                sb4 = null;
                                z2 = true;
                                if (TextUtils.isEmpty(str7)) {
                                }
                                StringBuilder sb52 = sb4;
                                countryName = address3.getCountryName();
                                if (TextUtils.isEmpty(countryName)) {
                                }
                                if (yg6Var2.e) {
                                }
                                hashSet3 = hashSet5;
                            } else {
                                if (sb4.length() > 0) {
                                    sb4.append(", ");
                                }
                                sb4.append(locality4);
                            }
                        } else {
                            if (sb4.length() > 0) {
                                sb4.append(", ");
                            }
                            sb4.append(subLocality);
                        }
                        z2 = false;
                        if (TextUtils.isEmpty(str7)) {
                        }
                        StringBuilder sb522 = sb4;
                        countryName = address3.getCountryName();
                        if (TextUtils.isEmpty(countryName)) {
                        }
                        if (yg6Var2.e) {
                        }
                        hashSet3 = hashSet5;
                    } else {
                        locale = locale2;
                        str3 = str;
                        list = fromLocationName2;
                        list2 = fromLocationName;
                        hashSet3 = hashSet;
                        hashSet4 = hashSet2;
                        i4 = i3;
                        yg6Var = yg6Var2;
                        i = i13;
                        str2 = str6;
                    }
                    i3 = i4 + 1;
                    hashSet2 = hashSet4;
                    hashSet = hashSet3;
                    locale2 = locale;
                    str = str3;
                    fromLocationName2 = list;
                    i13 = i;
                    fromLocationName = list2;
                    str6 = str2;
                    yg6Var2 = yg6Var;
                    address2 = null;
                }
                yg6Var = yg6Var2;
                i = i13;
                str2 = str6;
                pl.e3(new ft6((Object) yg6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                break;
            case 6:
                TLObject tLObject = (TLObject) this.c;
                int i17 = this.b;
                HashSet hashSet7 = (HashSet) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                e eVar3 = (e) this.f;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ah7.s1(i17).k4(updates.users, false);
                    ah7.s1(i17).d4(updates.chats, false);
                    ArrayList z0 = ah7.z0(updates, TL_update.TL_updateGroupCall.class);
                    int size2 = z0.size();
                    TLRPC.GroupCall groupCall = null;
                    while (i6 < size2) {
                        Object obj2 = z0.get(i6);
                        i6++;
                        groupCall = ((TL_update.TL_updateGroupCall) obj2).call;
                    }
                    if (LaunchActivity.H1 != null && groupCall != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                        tL_inputGroupCall.id = groupCall.id;
                        tL_inputGroupCall.access_hash = groupCall.access_hash;
                        brc.g(LaunchActivity.H1, i17, tL_inputGroupCall, false, groupCall, hashSet7);
                        break;
                    }
                } else if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    ah7.s1(i17).k4(groupcall.users, false);
                    ah7.s1(i17).d4(groupcall.chats, false);
                    if (LaunchActivity.H1 != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                        TLRPC.GroupCall groupCall2 = groupcall.call;
                        tL_inputGroupCall2.id = groupCall2.id;
                        tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                        brc.g(LaunchActivity.H1, i17, tL_inputGroupCall2, false, groupCall2, hashSet7);
                        break;
                    }
                } else if (tL_error != null) {
                    c41.b0(eVar3).g0(tL_error, false);
                    break;
                }
                break;
            case 7:
                long[] jArr = (long[]) this.c;
                int i18 = this.b;
                bf0 bf0Var = (bf0) this.d;
                bf0 bf0Var2 = (bf0) this.e;
                TextView textView = (TextView) this.f;
                if (jArr[0] >= 0) {
                    TLRPC.User X1 = ah7.s1(i18).X1(Long.valueOf(jArr[0]));
                    pc0 pc0Var = new pc0((stb) null);
                    pc0Var.q(X1);
                    bf0Var.g(X1, pc0Var);
                } else {
                    TLRPC.Chat M0 = ah7.s1(i18).M0(Long.valueOf(-jArr[0]));
                    pc0 pc0Var2 = new pc0((stb) null);
                    pc0Var2.p(M0);
                    bf0Var.g(M0, pc0Var2);
                }
                if (jArr[0] >= 0) {
                    TLRPC.User X12 = ah7.s1(i18).X1(Long.valueOf(jArr[0]));
                    if (bf0Var2 != null) {
                        pc0 pc0Var3 = new pc0((stb) null);
                        pc0Var3.q(X12);
                        bf0Var2.g(X12, pc0Var3);
                    }
                    if (textView != null) {
                        textView.setText(mhc.r(X12));
                        break;
                    }
                } else {
                    TLRPC.Chat M02 = ah7.s1(i18).M0(Long.valueOf(-jArr[0]));
                    if (bf0Var2 != null) {
                        pc0 pc0Var4 = new pc0((stb) null);
                        pc0Var4.p(M02);
                        bf0Var2.g(M02, pc0Var4);
                    }
                    if (textView != null) {
                        textView.setText(M02 != null ? M02.title : "");
                        break;
                    }
                }
                break;
            case 8:
                ((cw1) this.c).A9(this.b, (Boolean) this.d, (TLRPC.WebPage) this.e, (TL_account.getWebPagePreview) this.f);
                break;
            case 9:
                mv1 mv1Var = (mv1) this.c;
                fr1 fr1Var = (fr1) this.d;
                fr1Var.b = mv1Var.a.getMessagesController().r0(-((TLRPC.Chat) this.e).id, this.b, new hv1(mv1Var, fr1Var, (cw1) this.f));
                break;
            case 10:
                mv1 mv1Var2 = (mv1) this.c;
                int i19 = this.b;
                u87 u87Var = (u87) this.d;
                Integer num = (Integer) this.e;
                byte[] bArr = (byte[]) this.f;
                cw1 cw1Var = mv1Var2.a;
                cw1Var.tb(i19, u87Var.f1(), true, u87.B0(u87Var.k) == cw1Var.d7 ? 1 : 0, true, 0, num, bArr, new wu1(mv1Var2, u87Var, (byte) 1));
                break;
            case 11:
                ((mg3) this.c).V0((TLObject) this.d, (TLRPC.InputPeer) this.e, this.b, (int[]) this.f);
                break;
            case 12:
                final rn3 rn3Var = (rn3) this.c;
                int i20 = this.b;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                kn3 kn3Var = rn3Var.k0;
                ArrayList arrayList11 = rn3Var.w0;
                int i21 = rn3Var.t0;
                rn3Var.E0--;
                if (i20 == rn3Var.e0) {
                    rn3Var.g0 = i20;
                    if (rn3Var.f0 != i20) {
                        kn3Var.b();
                    }
                    if (rn3Var.h0 != i20) {
                        rn3Var.J.clear();
                    }
                    rn3Var.O = true;
                    int i22 = 0;
                    while (i22 < arrayList8.size()) {
                        if (!rn3Var.F(arrayList8.get(i22))) {
                            arrayList8.remove(i22);
                            i22--;
                        }
                        i22++;
                    }
                    boolean z8 = true;
                    int size3 = arrayList11.size();
                    int i23 = 0;
                    while (i23 < arrayList8.size()) {
                        final Object obj3 = arrayList8.get(i23);
                        if (obj3 instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) obj3;
                            ah7.s1(i21).j4(user, z8, false);
                            j = user.id;
                        } else if (obj3 instanceof TLRPC.Chat) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                            ah7.s1(i21).b4(chat2, z8);
                            j = -chat2.id;
                        } else {
                            if (obj3 instanceof TLRPC.EncryptedChat) {
                                ah7.s1(i21).g4((TLRPC.EncryptedChat) obj3, z8);
                            }
                            j = j4;
                        }
                        if (j == j4 || ((TLRPC.Dialog) ah7.s1(i21).T.f(j)) != null) {
                            j2 = j4;
                            j3 = j;
                        } else {
                            pj7 a0 = pj7.a0(i21);
                            j2 = j4;
                            j3 = j;
                            a0.a.b(new qi7(a0, j3, new ij7() { // from class: in3
                                @Override // ij7
                                public final void a(int i24) {
                                    int i25 = rn3.this.t0;
                                    if (i24 != -1) {
                                        TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                                        long j5 = j;
                                        tL_dialog.id = j5;
                                        if (i24 != 0) {
                                            tL_dialog.folder_id = i24;
                                        }
                                        Object obj4 = obj3;
                                        if (obj4 instanceof TLRPC.Chat) {
                                            tL_dialog.flags = oe2.T((TLRPC.Chat) obj4) ? 1 : 0;
                                        }
                                        ah7.s1(i25).T.k(j5, tL_dialog);
                                        ah7.s1(i25).y.add(tL_dialog);
                                        ah7.s1(i25).i5(null);
                                    }
                                }
                            }, (byte) 1));
                        }
                        if (rn3Var.R() && !(obj3 instanceof TLRPC.EncryptedChat)) {
                            bl3 bl3Var = rn3Var.V;
                            boolean z9 = bl3Var != null && bl3Var.a() == j3;
                            int i24 = 0;
                            while (true) {
                                if (z9) {
                                    arrayList8.remove(i23);
                                    arrayList9.remove(i23);
                                    i23--;
                                } else if (i24 < size3) {
                                    qn3 qn3Var = (qn3) arrayList11.get(i24);
                                    if (qn3Var != null && qn3Var.c == j3) {
                                        z9 = true;
                                    }
                                    i24++;
                                }
                            }
                        }
                        z8 = true;
                        i23++;
                        j4 = j2;
                    }
                    ah7.s1(i21).k4(arrayList10, z8);
                    rn3Var.s = arrayList8;
                    rn3Var.H = arrayList9;
                    kn3Var.f(arrayList8, arrayList11);
                    rn3Var.f();
                    bl3 bl3Var2 = rn3Var.V;
                    if (bl3Var2 != null) {
                        bl3Var2.d(rn3Var.E0 > 0 ? z8 : false, z8);
                        rn3Var.V.c();
                        break;
                    }
                }
                break;
            case 13:
                a();
                break;
            case 14:
                b();
                break;
            case 15:
                c();
                break;
            case 16:
                d();
                break;
            case 17:
                e();
                break;
            case 18:
                f();
                break;
            case 19:
                g();
                break;
            case 20:
                h();
                break;
            case 21:
                i();
                break;
            case 22:
                j();
                break;
            case 23:
                k();
                break;
            case 24:
                l();
                break;
            case 25:
                m();
                break;
            case 26:
                n();
                break;
            case 27:
                o();
                break;
            case 28:
                p();
                break;
            default:
                f9b f9bVar = (f9b) this.c;
                int i25 = this.b;
                List list3 = (List) this.d;
                ArrayList arrayList12 = (ArrayList) this.e;
                ff8 ff8Var = (ff8) this.f;
                if (f9bVar.J != null && !f9bVar.E) {
                    Matrix matrix = new Matrix();
                    matrix.postScale(1.0f / f9bVar.J.getWidth(), 1.0f / f9bVar.J.getHeight());
                    matrix.postTranslate(-0.5f, -0.5f);
                    matrix.postRotate(i25);
                    matrix.postTranslate(0.5f, 0.5f);
                    int i26 = (i25 / 90) % 2;
                    Bitmap bitmap = f9bVar.J;
                    if (i26 != 0) {
                        matrix.postScale(bitmap.getHeight(), f9bVar.J.getWidth());
                    } else {
                        matrix.postScale(bitmap.getWidth(), f9bVar.J.getHeight());
                    }
                    if (list3.isEmpty()) {
                        c9b c9bVar = new c9b(f9bVar);
                        c9bVar.h.set(0.0f, 0.0f, f9bVar.J.getWidth(), f9bVar.J.getHeight());
                        c9bVar.i.set(c9bVar.h);
                        matrix.mapRect(c9bVar.i);
                        c9bVar.c = i25;
                        Bitmap e2 = f9bVar.e(0, 0, f9bVar.J, false);
                        c9bVar.d = e2;
                        if (e2 == null) {
                            ve4.g(new RuntimeException("createSmoothEdgesSegmentedImage failed on empty image"), true);
                            break;
                        } else {
                            c9bVar.f = c9bVar.g();
                            f9b.d(c9bVar, f9bVar.U, f9bVar.V);
                            f9bVar.P = c9bVar.j;
                            f9bVar.Q = c9bVar.k;
                            arrayList12.add(c9bVar);
                            pl.e3(new aya((Object) f9bVar, (Object) arrayList12, (Object) ff8Var, (Object) c9bVar, (byte) 5));
                            f9bVar.F = c9bVar;
                            f9bVar.E = true;
                            f9bVar.y = false;
                            break;
                        }
                    } else {
                        for (int i27 = 0; i27 < list3.size(); i27++) {
                            e9b e9bVar = (e9b) list3.get(i27);
                            c9b c9bVar2 = new c9b(f9bVar);
                            c9bVar2.h.set(e9bVar.b, e9bVar.c, r13 + e9bVar.d, r15 + e9bVar.e);
                            c9bVar2.i.set(c9bVar2.h);
                            matrix.mapRect(c9bVar2.i);
                            c9bVar2.c = i25;
                            Bitmap e3 = f9bVar.e(e9bVar.b, e9bVar.c, e9bVar.a, false);
                            c9bVar2.d = e3;
                            if (e3 != null) {
                                c9bVar2.f = c9bVar2.g();
                                f9b.d(c9bVar2, f9bVar.U, f9bVar.V);
                                f9bVar.P = c9bVar2.j;
                                f9bVar.Q = c9bVar2.k;
                                arrayList12.add(c9bVar2);
                            }
                        }
                        f9bVar.F = null;
                        f9bVar.E = true;
                        f9bVar.y = false;
                        pl.e3(new p2b((Object) f9bVar, (Object) arrayList12, (byte) 5));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ob7(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ ob7(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ ob7(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public /* synthetic */ ob7(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
