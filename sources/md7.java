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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class md7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ md7(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    private final void a() {
        int[] iArr = (int[]) this.c;
        xp3 xp3Var = (xp3) this.d;
        hf4 hf4Var = (hf4) this.e;
        TLRPC.Document document = (TLRPC.Document) this.f;
        dv7 f = dv7.f(this.b);
        for (int i = 0; i < 3; i++) {
            f.a(xp3Var, iArr[i]);
        }
        hf4Var.Z(document, "speech_model", 3, 1);
    }

    private final void b() {
        md4 md4Var = (md4) this.c;
        int[] iArr = (int[]) this.d;
        TLMethod tLMethod = (TLMethod) this.e;
        wf wfVar = (wf) this.f;
        int k = od4.k(md4Var.a, this.b, tLMethod, new tf(wfVar, (byte) 25), 0);
        iArr[0] = k;
        if (k == 0) {
            od4.e.postRunnable(new ld4(wfVar, (byte) 2), 0L);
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
        tlc tlcVar;
        xx4 xx4Var;
        long j;
        xx4 xx4Var2;
        int i;
        by4 by4Var = (by4) this.c;
        int i2 = this.b;
        xx4 xx4Var3 = (xx4) this.d;
        ay4[] ay4VarArr = (ay4[]) this.e;
        int[] iArr = (int[]) this.f;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        try {
            by4Var.b.c = new wx4(kh6.M0(2131754284, null), kh6.M0(2131754277, null), kh6.M0(2131754272, null), kh6.M0(2131748926, null), by4.o);
            tlcVar = by4Var.b.s(i2);
            try {
                cy4 cy4Var = by4Var.b;
                by4Var.m = (((xx4) cy4Var.e) == null || ((wd4) cy4Var.f) == null) ? false : true;
            } catch (Throwable th) {
                th = th;
                mf4.g(th, true);
                xx4Var = tlcVar == null ? (xx4) tlcVar.c : (xx4) by4Var.b.e;
                if (xx4Var == null) {
                }
                if (o21.a) {
                }
                if (xx4Var2 == null) {
                }
                Object[] objArr = new Object[ay4VarArr.length];
                if (xx4Var2 != null) {
                    while (i < ay4VarArr.length) {
                    }
                }
                bm.f3(new bea(by4Var, xx4Var2, r5, iArr, xx4Var, ay4VarArr, xx4Var3, objArr));
            }
        } catch (Throwable th2) {
            th = th2;
            tlcVar = null;
        }
        xx4Var = tlcVar == null ? (xx4) tlcVar.c : (xx4) by4Var.b.e;
        if (xx4Var == null) {
            j = elapsedRealtime;
            xx4Var2 = xx4Var;
        } else if (xx4Var3 == null) {
            j = elapsedRealtime;
            xx4Var2 = xx4.l;
        } else {
            j = elapsedRealtime;
            xx4Var2 = null;
        }
        if (o21.a) {
            StringBuilder sb = new StringBuilder("gallery: mode ");
            sb.append(i2);
            sb.append(tlcVar == null ? " no change" : (tlcVar.a ? " full" : " incremental") + ", " + tlcVar.b + " rows read, " + (xx4Var2.a.length + xx4Var2.b.length) + " items");
            sb.append(" in ");
            sb.append(SystemClock.elapsedRealtime() - j);
            sb.append(" ms, cpu ");
            sb.append(SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis);
            sb.append(" ms");
            mf4.b(sb.toString());
        }
        boolean z = xx4Var2 == null && xx4Var2 != xx4Var3;
        Object[] objArr2 = new Object[ay4VarArr.length];
        if (xx4Var2 != null && (z || iArr.length > 0)) {
            for (i = 0; i < ay4VarArr.length; i++) {
                try {
                    ay4VarArr[i].getClass();
                    objArr2[i] = null;
                } catch (Throwable th3) {
                    mf4.g(th3, true);
                }
            }
        }
        bm.f3(new bea(by4Var, xx4Var2, z, iArr, xx4Var, ay4VarArr, xx4Var3, objArr2));
    }

    private final void d() {
        boolean z;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        a35 a35Var = (a35) this.c;
        Context context = (Context) this.d;
        TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
        glc glcVar = (glc) this.f;
        long j = a35Var.S1;
        g25 g25Var = new g25(a35Var, glcVar, (byte) 2);
        boolean z2 = starGift.limited;
        boolean z3 = true;
        if (z2 && (disallowedGiftsSettings2 = a35Var.R1) != null && disallowedGiftsSettings2.disallow_limited_stargifts) {
            z = true;
        } else {
            z = true;
            z3 = false;
        }
        if (!z2 || (disallowedGiftsSettings = a35Var.R1) == null || !disallowedGiftsSettings.disallow_unique_stargifts) {
            z = false;
        }
        new l25(a35Var, context, this.b, starGift, j, g25Var, z3, z).show();
    }

    private final void e() {
        boolean z;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        Uri uri = (Uri) this.e;
        int i = this.b;
        de deVar = (de) this.f;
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
            Bundle k = lu2.k("onlySelect", true);
            k.putString("importTitle", tL_messages_historyImportParsed.title);
            k.putBoolean("allowSwitchAccount", true);
            if (tL_messages_historyImportParsed.pm) {
                k.putInt("dialogsType", 12);
            } else if (tL_messages_historyImportParsed.group) {
                k.putInt("dialogsType", 11);
            } else {
                String uri2 = uri.toString();
                Iterator it = xi7.s1(i).n4.Q3.f.iterator();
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
                    Iterator it2 = xi7.s1(i).n4.P3.f.iterator();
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
                PhotoViewer.r0().B(false, true);
            } else if (o.F() && o.u().W) {
                o.u().l(false, true);
            }
            gkb.w();
            xe5 xe5Var = xe5.o5;
            if (xe5Var != null) {
                xe5Var.dismiss();
            }
            dz9 dz9Var = dz9.Q0;
            if (dz9Var != null) {
                dz9Var.dismiss();
            }
            if (bm.R1()) {
                launchActivity.p0.W(true, true);
                launchActivity.r0.W(true, true);
            }
            bm3 bm3Var = new bm3(k);
            bm3Var.E2 = launchActivity;
            ((ActionBarLayout) launchActivity.N()).U(bm3Var, !bm.R1() ? launchActivity.p0.getFragmentStack().size() <= 1 || !(launchActivity.p0.getFragmentStack().get(launchActivity.p0.getFragmentStack().size() - 1) instanceof cp6) : launchActivity.q0.getFragmentStack().isEmpty() || !(launchActivity.q0.getFragmentStack().get(launchActivity.q0.getFragmentStack().size() - 1) instanceof cp6), false);
        }
        try {
            deVar.dismiss();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    private final void f() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        g76 g76Var = (g76) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        TLRPC.Updates updates = (TLRPC.Updates) this.f;
        String str = LaunchActivity.C1;
        ArrayList arrayList = launchActivity.e0;
        if (launchActivity.isFinishing()) {
            return;
        }
        try {
            g76Var.run();
        } catch (Exception e) {
            mf4.g(e, true);
        }
        if (tL_error != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = kh6.M0(R.string.AppName, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                deVar.U = kh6.M0(2131750640, null);
            } else if (tL_error.text.equals("USERS_TOO_MUCH")) {
                deVar.U = kh6.M0(2131748814, null);
            } else {
                deVar.U = kh6.M0(2131748813, null);
            }
            alertDialog$Builder.j(kh6.M0(2131747497, null), null);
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
        xi7.s1(i).k4(updates.users, false);
        xi7.s1(i).d4(updates.chats, false);
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        if (arrayList.isEmpty() || xi7.s1(i).C(bundle, (e) k10.g(1, arrayList), null, null)) {
            kw1 kw1Var = new kw1(bundle);
            dv7.f(i).k(dv7.s, new Object[0]);
            ((ActionBarLayout) launchActivity.N()).U(kw1Var, false, true);
        }
    }

    private final void g() {
        m41 b0;
        ArrayList<TLRPC.User> arrayList;
        ArrayList<TLRPC.Chat> arrayList2;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        g76 g76Var = (g76) this.f;
        String str2 = LaunchActivity.C1;
        e eVar = (e) k10.g(1, launchActivity.e0);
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
                xi7.s1(i).d4(arrayList2, false);
                xi7.s1(i).k4(arrayList, false);
                if (!z || !((TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite).peers.isEmpty()) {
                    zq4 zq4Var = new zq4(eVar, false);
                    zq4Var.P1 = -1;
                    zq4Var.T1 = "";
                    zq4Var.U1 = new ArrayList();
                    zq4Var.W1 = "";
                    zq4Var.Y1 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    zq4Var.Z1 = arrayList3;
                    zq4Var.q2 = -1;
                    zq4Var.t2 = -5;
                    zq4Var.O1 = str;
                    zq4Var.Q1 = chatlist_chatlistinvite;
                    arrayList3.clear();
                    if (z) {
                        TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite2 = (TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_chatlists_chatlistInvite2.title;
                        zq4Var.T1 = tL_textWithEntities.text;
                        zq4Var.U1 = tL_textWithEntities.entities;
                        zq4Var.V1 = tL_chatlists_chatlistInvite2.title_noanimate;
                        zq4Var.X1 = tL_chatlists_chatlistInvite2.peers;
                    } else if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
                        TL_chatlists.TL_chatlists_chatlistInviteAlready tL_chatlists_chatlistInviteAlready2 = (TL_chatlists.TL_chatlists_chatlistInviteAlready) chatlist_chatlistinvite;
                        zq4Var.X1 = tL_chatlists_chatlistInviteAlready2.missing_peers;
                        zq4Var.a2 = tL_chatlists_chatlistInviteAlready2.already_peers;
                        zq4Var.P1 = tL_chatlists_chatlistInviteAlready2.filter_id;
                        ArrayList arrayList4 = eVar.getMessagesController().I0;
                        if (arrayList4 != null) {
                            while (true) {
                                if (i2 >= arrayList4.size()) {
                                    break;
                                }
                                di7 di7Var = (di7) arrayList4.get(i2);
                                if (di7Var.a == zq4Var.P1) {
                                    zq4Var.T1 = di7Var.b;
                                    zq4Var.U1 = di7Var.c;
                                    zq4Var.V1 = di7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    zq4Var.V0();
                    eVar.showDialog(zq4Var);
                    g76Var.run();
                    return;
                }
                b0 = m41.b0(eVar);
            } else {
                b0 = m41.b0(eVar);
            }
            g76Var.run();
            return;
        } catch (Exception e) {
            mf4.g(e, true);
            return;
        }
        kwb.x(null, 2131747879, b0, null);
    }

    private final void h() {
        ((xb6) this.c).v((String) this.d, this.b + 1, (String) this.e, (String) this.f);
    }

    private final void i() {
        wm6 wm6Var = (wm6) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        String str3 = (String) this.f;
        ArrayList arrayList = new ArrayList();
        h33 h33Var = new h33();
        h33Var.b = "inapp";
        h33Var.a = str;
        arrayList.add(h33Var.a());
        mf4.b("LoginBilling querying \"" + str + "\" product");
        lj0.h().o(arrayList, new yg(wm6Var, str, str2, str3, this.b));
    }

    private final void j() {
        x57 x57Var = (x57) this.c;
        Pair pair = (Pair) this.d;
        x57Var.b.i.O(((Integer) pair.first).intValue(), (n57) pair.second, (eg6) this.e, (cz6) this.f, this.b);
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
        ml7 ml7Var = (ml7) this.c;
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
            ml7Var.b.beginTransaction();
            try {
                ml7Var.b.executeFast("DELETE FROM news_feed_messages WHERE feed_type = " + i).stepThis().dispose();
                SQLitePreparedStatement executeFast = ml7Var.b.executeFast("REPLACE INTO news_feed_messages VALUES(?, ?, ?, ?, ?, ?)");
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
                                executeFast.bindLong(3, pa7.B0(message));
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
                sQLitePreparedStatement = ml7Var.b.executeFast("REPLACE INTO news_feed_state VALUES(?, ?, ?, ?)");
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
                                    ml7Var.b.commitTransaction();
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
                    ml7Var.b.commitTransaction();
                    if (executeFast != null) {
                    }
                    sQLitePreparedStatement.dispose();
                } catch (Exception e2) {
                    e = e2;
                    sQLitePreparedStatement2 = executeFast;
                    i3 = 1;
                    try {
                        ml7Var.p(e, true);
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        if (i3 == 0) {
                            try {
                                ml7Var.b.commitTransaction();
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
                                ml7Var.b.commitTransaction();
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
                ml7Var.p(e, true);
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
        dv7 dv7Var = (dv7) this.c;
        View view = (View) this.d;
        wu7 wu7Var = (wu7) this.e;
        vu7 vu7Var = (vu7) this.f;
        view.removeOnAttachStateChangeListener(wu7Var);
        dv7Var.n(vu7Var, this.b);
    }

    private final void m() {
        i3a i3aVar = (i3a) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == i3aVar.F) {
            i3aVar.d = arrayList;
            i3aVar.e = arrayList2;
            i3aVar.I = arrayList3;
            i3aVar.f.f(arrayList, null);
            i3aVar.E = false;
            i3aVar.f();
            i3aVar.F();
        }
    }

    private final void n() {
        TLObject tLObject = (TLObject) this.c;
        boolean[] zArr = (boolean[]) this.d;
        glc glcVar = (glc) this.e;
        TL_account.updateEmojiStatus updateemojistatus = (TL_account.updateEmojiStatus) this.f;
        if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
            if (zArr[0]) {
                return;
            }
            zArr[0] = true;
            glcVar.a("SERVER_ERROR");
            return;
        }
        int i = this.b;
        TLRPC.User f = njc.h(i).f();
        if (f != null) {
            f.emoji_status = updateemojistatus.emoji_status;
            dv7.f(i).k(dv7.r5, f);
            xi7.s1(i).y5(f.id, f.emoji_status);
        }
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        glcVar.a(null);
    }

    private final void o() {
        byte b;
        int i;
        vva vvaVar = (vva) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        pa7 pa7Var = (pa7) this.e;
        vd2 vd2Var = (vd2) this.f;
        int[] iArr = vvaVar.e;
        RLottieNative[] rLottieNativeArr = vvaVar.g1;
        if (vvaVar.X0) {
            bm.f3(new tva(vvaVar, (byte) 2));
            return;
        }
        boolean z = false;
        int i2 = 0;
        while (true) {
            int length = rLottieNativeArr.length;
            b = 14;
            i = this.b;
            if (i2 >= length) {
                break;
            }
            if (rLottieNativeArr[i2] == null) {
                if (i2 == 0) {
                    b = 1;
                } else if (i2 == 1) {
                    b = 8;
                } else if (i2 != 2) {
                    b = i2 == 3 ? (byte) 20 : (byte) 2;
                }
                if (b < tL_messages_stickerSet.documents.size()) {
                    TLRPC.Document document = tL_messages_stickerSet.documents.get(b);
                    hf4.H(njc.t0);
                    String y2 = bm.y2(hf4.L(document, null, true, true), 0);
                    if (TextUtils.isEmpty(y2)) {
                        bm.f3(new uva(document, i, pa7Var, vd2Var, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        rLottieNativeArr[i2] = RLottieNative.b(y2, iArr, null, null);
                        vvaVar.h1[i2] = iArr[0];
                    }
                }
            }
            i2++;
        }
        if (z) {
            bm.f3(new tva(vvaVar, (byte) 3));
        } else {
            bm.f3(new qz8(vvaVar, i, vd2Var, b));
        }
    }

    private final void p() {
        l61 l61Var = (l61) this.c;
        vy0[] vy0VarArr = (vy0[]) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        l61Var.setLoading(false);
        vy0 vy0Var = vy0VarArr[0];
        if (vy0Var != null) {
            vy0Var.dismiss();
        }
        s5b.v(this.b, false).P();
        e S = LaunchActivity.S();
        if (S != null) {
            m41.b0(S).V(Collections.singletonList(tLObject), kh6.M0(2131744569, null), bm.V2(kh6.a0(null, null, 2131744568, str)), null).k(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:240:0x05b2 A[Catch: Exception -> 0x0924, TryCatch #4 {Exception -> 0x0924, blocks: (B:227:0x054b, B:231:0x055b, B:233:0x0565, B:235:0x056b, B:236:0x056e, B:238:0x05ac, B:240:0x05b2, B:242:0x05b8, B:243:0x05bb, B:245:0x05c0, B:247:0x05c6, B:248:0x05c9, B:251:0x05d2, B:253:0x05dc, B:255:0x05ec, B:257:0x05f8, B:259:0x0604, B:262:0x064c, B:264:0x0652, B:265:0x0655, B:267:0x065e, B:268:0x0661, B:269:0x066b, B:272:0x0675, B:278:0x0688, B:280:0x068e, B:288:0x06bf, B:290:0x06c5, B:292:0x06e3, B:293:0x06f4, B:295:0x06f8, B:297:0x070f, B:298:0x0713, B:300:0x0719, B:301:0x071d, B:402:0x06ec, B:404:0x0614, B:406:0x0624, B:408:0x062e, B:410:0x0647, B:416:0x0574, B:418:0x057e, B:420:0x0584, B:421:0x0587, B:422:0x058b, B:424:0x0595, B:426:0x059b, B:428:0x05a1, B:429:0x05a4), top: B:226:0x054b }] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x05dc A[Catch: Exception -> 0x0924, TryCatch #4 {Exception -> 0x0924, blocks: (B:227:0x054b, B:231:0x055b, B:233:0x0565, B:235:0x056b, B:236:0x056e, B:238:0x05ac, B:240:0x05b2, B:242:0x05b8, B:243:0x05bb, B:245:0x05c0, B:247:0x05c6, B:248:0x05c9, B:251:0x05d2, B:253:0x05dc, B:255:0x05ec, B:257:0x05f8, B:259:0x0604, B:262:0x064c, B:264:0x0652, B:265:0x0655, B:267:0x065e, B:268:0x0661, B:269:0x066b, B:272:0x0675, B:278:0x0688, B:280:0x068e, B:288:0x06bf, B:290:0x06c5, B:292:0x06e3, B:293:0x06f4, B:295:0x06f8, B:297:0x070f, B:298:0x0713, B:300:0x0719, B:301:0x071d, B:402:0x06ec, B:404:0x0614, B:406:0x0624, B:408:0x062e, B:410:0x0647, B:416:0x0574, B:418:0x057e, B:420:0x0584, B:421:0x0587, B:422:0x058b, B:424:0x0595, B:426:0x059b, B:428:0x05a1, B:429:0x05a4), top: B:226:0x054b }] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0675 A[Catch: Exception -> 0x0924, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x0924, blocks: (B:227:0x054b, B:231:0x055b, B:233:0x0565, B:235:0x056b, B:236:0x056e, B:238:0x05ac, B:240:0x05b2, B:242:0x05b8, B:243:0x05bb, B:245:0x05c0, B:247:0x05c6, B:248:0x05c9, B:251:0x05d2, B:253:0x05dc, B:255:0x05ec, B:257:0x05f8, B:259:0x0604, B:262:0x064c, B:264:0x0652, B:265:0x0655, B:267:0x065e, B:268:0x0661, B:269:0x066b, B:272:0x0675, B:278:0x0688, B:280:0x068e, B:288:0x06bf, B:290:0x06c5, B:292:0x06e3, B:293:0x06f4, B:295:0x06f8, B:297:0x070f, B:298:0x0713, B:300:0x0719, B:301:0x071d, B:402:0x06ec, B:404:0x0614, B:406:0x0624, B:408:0x062e, B:410:0x0647, B:416:0x0574, B:418:0x057e, B:420:0x0584, B:421:0x0587, B:422:0x058b, B:424:0x0595, B:426:0x059b, B:428:0x05a1, B:429:0x05a4), top: B:226:0x054b }] */
    /* JADX WARN: Removed duplicated region for block: B:287:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0814 A[Catch: Exception -> 0x0954, TryCatch #3 {Exception -> 0x0954, blocks: (B:305:0x072e, B:306:0x0741, B:308:0x0747, B:310:0x0753, B:312:0x075d, B:314:0x076b, B:315:0x0771, B:317:0x0777, B:319:0x0781, B:321:0x078f, B:322:0x0793, B:324:0x0799, B:326:0x07a3, B:328:0x07b1, B:329:0x07b5, B:331:0x07bb, B:333:0x07c1, B:335:0x07cb, B:337:0x07d1, B:338:0x07d4, B:339:0x07d9, B:342:0x07e0, B:344:0x07e6, B:349:0x07f8, B:351:0x07fe, B:353:0x0814, B:360:0x0825, B:362:0x0831, B:364:0x086a, B:366:0x0881, B:367:0x0885, B:369:0x088b, B:370:0x088f, B:372:0x0899, B:373:0x08a5, B:375:0x08ab, B:376:0x08b5, B:380:0x08c2, B:382:0x08c8, B:384:0x08d4, B:386:0x090d, B:387:0x091a, B:346:0x07f4), top: B:304:0x072e }] */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0665  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x05d0  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        e Q;
        boolean z;
        String lowerCase;
        si6 si6Var;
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
        HashSet hashSet3;
        List<Address> list2;
        HashSet hashSet4;
        int i4;
        String thoroughfare;
        Address address;
        boolean z2;
        StringBuilder sb;
        boolean z3;
        String countryName;
        HashSet hashSet5;
        StringBuilder sb2;
        boolean z4;
        StringBuilder sb3;
        boolean z5;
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
                xi7 xi7Var = (xi7) this.c;
                w64 w64Var = (w64) this.d;
                w64Var.b(xi7Var.currentAccount, (ConcurrentHashMap) this.e, (ConcurrentHashMap) this.f, this.b);
                bm.f3(new xe7(xi7Var, w64Var, (byte) 1));
                break;
            case 1:
                int i7 = this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                if (LaunchActivity.E1 && (Q = LaunchActivity.Q()) != null && Q.getParentActivity() != null) {
                    fa6 fa6Var = new fa6(11, i7, null, Q.getParentActivity(), Q);
                    fa6Var.o1(chat, arrayList, arrayList2, arrayList3, null);
                    fa6Var.show();
                    break;
                }
                break;
            case 2:
                SharedPreferences sharedPreferences = (SharedPreferences) this.c;
                TLRPC.TL_help_support tL_help_support = (TLRPC.TL_help_support) this.d;
                de deVar = (de) this.e;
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
                    deVar.dismiss();
                    z = true;
                } catch (Exception e) {
                    z = true;
                    mf4.g(e, true);
                }
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(tL_help_support.user);
                ml7.a0(i8).o1(arrayList4, null, z, z);
                xi7.s1(i8).j4(tL_help_support.user, false, false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", tL_help_support.user.id);
                eVar.presentFragment(new kw1(bundle));
                break;
            case 3:
                de[] deVarArr = (de[]) this.c;
                int[] iArr = (int[]) this.d;
                int i9 = this.b;
                sn1 sn1Var = (sn1) this.e;
                e eVar2 = (e) this.f;
                byte b = 0;
                de deVar2 = deVarArr[0];
                if (deVar2 != null) {
                    deVar2.setOnCancelListener(new zf(iArr, i9, sn1Var, b));
                    eVar2.showDialog(deVarArr[0]);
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
                        CharSequence z6 = o.z(oVar, oVar.v0[0].c.F, null, richText, richText, pageBlock, 1000);
                        if (!TextUtils.isEmpty(z6)) {
                            lowerCase = z6.toString().toLowerCase();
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
                                if (indexOf == 0 || bm.L1(lowerCase.charAt(indexOf - 1))) {
                                    lx lxVar = new lx();
                                    lxVar.a = indexOf;
                                    lxVar.c = pageBlock;
                                    lxVar.b = obj;
                                    arrayList6.add(lxVar);
                                }
                                i12 = length;
                            }
                        }
                    }
                }
                bm.f3(new av6((Object) oVar, i10, (Object) arrayList6, (Object) str5, (byte) 4));
                break;
            case 5:
                si6 si6Var2 = (si6) this.c;
                Locale locale2 = (Locale) this.d;
                String str6 = (String) this.e;
                Locale locale3 = (Locale) this.f;
                int i13 = this.b;
                si6Var2.getClass();
                ArrayList arrayList7 = new ArrayList();
                try {
                    i2 = si6Var2.e ? 10 : 5;
                    fromLocationName = new Geocoder(a.b, locale2).getFromLocationName(str6, 5);
                    fromLocationName2 = si6Var2.d ? new Geocoder(a.b, locale3).getFromLocationName(str6, 5) : null;
                    hashSet = new HashSet();
                    hashSet2 = new HashSet();
                    i3 = 0;
                } catch (Exception unused) {
                }
                while (i3 < fromLocationName.size()) {
                    Address address3 = fromLocationName.get(i3);
                    Address address4 = (fromLocationName2 == null || i3 >= fromLocationName2.size()) ? address2 : fromLocationName2.get(i3);
                    if (address3.hasLatitude() && address3.hasLongitude()) {
                        list2 = fromLocationName;
                        double latitude = address3.getLatitude();
                        HashSet hashSet6 = hashSet2;
                        double longitude = address3.getLongitude();
                        locale = locale2;
                        StringBuilder sb4 = new StringBuilder();
                        str3 = str;
                        StringBuilder sb5 = new StringBuilder();
                        list = fromLocationName2;
                        StringBuilder sb6 = new StringBuilder();
                        String locality = address3.getLocality();
                        if (TextUtils.isEmpty(locality)) {
                            locality = address3.getAdminArea();
                        }
                        i = i13;
                        String str7 = locality;
                        if (address4 != null) {
                            try {
                                if (TextUtils.isEmpty(address4.getLocality())) {
                                    address4.getAdminArea();
                                }
                            } catch (Exception unused2) {
                                si6Var = si6Var2;
                            }
                        }
                        str2 = str6;
                        try {
                            thoroughfare = address3.getThoroughfare();
                            i4 = i3;
                        } catch (Exception unused3) {
                            si6Var = si6Var2;
                        }
                        if (TextUtils.isEmpty(thoroughfare)) {
                            address = address4;
                        } else {
                            address = address4;
                            if (!TextUtils.equals(thoroughfare, address3.getAdminArea())) {
                                if (sb6.length() > 0) {
                                    sb6.append(", ");
                                }
                                sb6.append(thoroughfare);
                                sb = sb6;
                                z2 = false;
                                if (TextUtils.isEmpty(str7)) {
                                    z3 = true;
                                } else {
                                    if (sb5.length() > 0) {
                                        sb5.append(", ");
                                    }
                                    sb5.append(str7);
                                    if (sb != null) {
                                        if (sb.length() > 0) {
                                            sb.append(", ");
                                        }
                                        sb.append(str7);
                                    }
                                    z3 = false;
                                }
                                boolean z7 = z2;
                                countryName = address3.getCountryName();
                                if (TextUtils.isEmpty(countryName)) {
                                    hashSet5 = hashSet;
                                    sb2 = sb;
                                    z4 = z3;
                                } else {
                                    sb2 = sb;
                                    z4 = z3;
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
                                    if (sb5.length() > 0) {
                                        sb5.append(", ");
                                    }
                                    sb5.append(str4);
                                    if (sb4.length() > 0) {
                                        sb4.append(", ");
                                    }
                                    sb4.append(countryName);
                                }
                                if (si6Var2.e) {
                                    StringBuilder sb7 = new StringBuilder();
                                    try {
                                        String addressLine = address3.getAddressLine(0);
                                        if (!TextUtils.isEmpty(addressLine)) {
                                            sb7.append(addressLine);
                                        }
                                    } catch (Exception unused4) {
                                    }
                                    if (sb7.length() > 0) {
                                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                        tL_messageMediaVenue.geo = tL_geoPoint;
                                        tL_geoPoint.lat = latitude;
                                        tL_geoPoint._long = longitude;
                                        tL_messageMediaVenue.query_id = -1L;
                                        tL_messageMediaVenue.title = sb7.toString();
                                        tL_messageMediaVenue.icon = "pin";
                                        tL_messageMediaVenue.address = kh6.M0(2131747268, null);
                                        arrayList7.add(tL_messageMediaVenue);
                                    }
                                    si6Var = si6Var2;
                                    hashSet4 = hashSet6;
                                } else {
                                    if (sb2 == null || sb2.length() <= 0) {
                                        si6Var = si6Var2;
                                        sb3 = sb4;
                                    } else {
                                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = new TLRPC.TL_messageMediaVenue();
                                        TLRPC.TL_geoPoint tL_geoPoint2 = new TLRPC.TL_geoPoint();
                                        tL_messageMediaVenue2.geo = tL_geoPoint2;
                                        tL_geoPoint2.lat = latitude;
                                        tL_geoPoint2._long = longitude;
                                        tL_messageMediaVenue2.query_id = -1L;
                                        tL_messageMediaVenue2.title = sb2.toString();
                                        tL_messageMediaVenue2.icon = "pin";
                                        tL_messageMediaVenue2.address = z7 ? kh6.M0(2131747261, null) : kh6.M0(2131747126, null);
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
                                            StringBuilder sb8 = new StringBuilder();
                                            if (TextUtils.isEmpty(adminArea)) {
                                                si6Var = si6Var2;
                                                sb3 = sb4;
                                            } else {
                                                si6Var = si6Var2;
                                                try {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress2 = tL_messageMediaVenue2.geoAddress;
                                                    tL_geoPointAddress2.state = adminArea;
                                                    sb3 = sb4;
                                                    tL_geoPointAddress2.flags |= 1;
                                                } catch (Exception unused5) {
                                                }
                                            }
                                            if (!TextUtils.isEmpty(locality2)) {
                                                TL_stories.TL_geoPointAddress tL_geoPointAddress3 = tL_messageMediaVenue2.geoAddress;
                                                tL_geoPointAddress3.city = locality2;
                                                tL_geoPointAddress3.flags |= 2;
                                            }
                                            if (!z7) {
                                                String thoroughfare2 = (TextUtils.equals(address.getThoroughfare(), str7) || TextUtils.equals(address.getThoroughfare(), address.getCountryName())) ? null : address.getThoroughfare();
                                                if (TextUtils.isEmpty(thoroughfare2) && !TextUtils.equals(address.getSubLocality(), str7) && !TextUtils.equals(address.getSubLocality(), address.getCountryName())) {
                                                    thoroughfare2 = address.getSubLocality();
                                                }
                                                if (TextUtils.isEmpty(thoroughfare2) && !TextUtils.equals(address.getLocality(), str7) && !TextUtils.equals(address.getLocality(), address.getCountryName())) {
                                                    thoroughfare2 = address.getLocality();
                                                }
                                                if (TextUtils.isEmpty(thoroughfare2) || TextUtils.equals(thoroughfare2, adminArea) || TextUtils.equals(thoroughfare2, address.getCountryName())) {
                                                    sb8 = null;
                                                } else {
                                                    if (sb8.length() > 0) {
                                                        sb8.append(", ");
                                                    }
                                                    sb8.append(thoroughfare2);
                                                }
                                                if (!TextUtils.isEmpty(sb8)) {
                                                    int i16 = 0;
                                                    while (true) {
                                                        String[] strArr = ej6.Q;
                                                        if (i16 < 19) {
                                                            if (strArr[i16].equalsIgnoreCase(sb8.toString())) {
                                                                z5 = true;
                                                            } else {
                                                                i16++;
                                                            }
                                                        }
                                                    }
                                                }
                                                z5 = false;
                                                if (!TextUtils.isEmpty(sb8)) {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress4 = tL_messageMediaVenue2.geoAddress;
                                                    tL_geoPointAddress4.flags |= 4;
                                                    tL_geoPointAddress4.street = sb8.toString();
                                                }
                                                if (!z5) {
                                                    arrayList7.add(tL_messageMediaVenue2);
                                                    if (arrayList7.size() >= i2) {
                                                        bm.f3(new av6((Object) si6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            si6Var = si6Var2;
                                            sb3 = sb4;
                                        }
                                        z5 = false;
                                        if (!z5) {
                                        }
                                    }
                                    if (z4) {
                                        hashSet4 = hashSet6;
                                    } else {
                                        String sb9 = sb5.toString();
                                        hashSet4 = hashSet6;
                                        if (!hashSet4.contains(sb9)) {
                                            TLRPC.TL_messageMediaVenue tL_messageMediaVenue3 = new TLRPC.TL_messageMediaVenue();
                                            TLRPC.TL_geoPoint tL_geoPoint3 = new TLRPC.TL_geoPoint();
                                            tL_messageMediaVenue3.geo = tL_geoPoint3;
                                            tL_geoPoint3.lat = latitude;
                                            tL_geoPoint3._long = longitude;
                                            tL_messageMediaVenue3.query_id = -1L;
                                            tL_messageMediaVenue3.title = sb5.toString();
                                            tL_messageMediaVenue3.icon = "city";
                                            tL_messageMediaVenue3.emoji = ej6.b(address3.getCountryCode());
                                            hashSet4.add(tL_messageMediaVenue3.title);
                                            tL_messageMediaVenue3.address = kh6.M0(2131747261, null);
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
                                                bm.f3(new av6((Object) si6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                                            }
                                        }
                                    }
                                    if (sb3.length() > 0) {
                                        hashSet3 = hashSet5;
                                        if (hashSet3.contains(sb3.toString())) {
                                            continue;
                                        } else {
                                            TLRPC.TL_messageMediaVenue tL_messageMediaVenue4 = new TLRPC.TL_messageMediaVenue();
                                            TLRPC.TL_geoPoint tL_geoPoint4 = new TLRPC.TL_geoPoint();
                                            tL_messageMediaVenue4.geo = tL_geoPoint4;
                                            tL_geoPoint4.lat = latitude;
                                            tL_geoPoint4._long = longitude;
                                            tL_messageMediaVenue4.query_id = -1L;
                                            tL_messageMediaVenue4.title = sb3.toString();
                                            tL_messageMediaVenue4.icon = "country";
                                            tL_messageMediaVenue4.emoji = ej6.b(address3.getCountryCode());
                                            hashSet3.add(tL_messageMediaVenue4.title);
                                            tL_messageMediaVenue4.address = kh6.M0(2131751712, null);
                                            if (address != null) {
                                                TL_stories.TL_geoPointAddress tL_geoPointAddress8 = new TL_stories.TL_geoPointAddress();
                                                tL_messageMediaVenue4.geoAddress = tL_geoPointAddress8;
                                                tL_geoPointAddress8.country_iso2 = address.getCountryCode();
                                            }
                                            arrayList7.add(tL_messageMediaVenue4);
                                            if (arrayList7.size() >= i2) {
                                                bm.f3(new av6((Object) si6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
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
                                z2 = true;
                                sb = null;
                                if (TextUtils.isEmpty(str7)) {
                                }
                                boolean z72 = z2;
                                countryName = address3.getCountryName();
                                if (TextUtils.isEmpty(countryName)) {
                                }
                                if (si6Var2.e) {
                                }
                                hashSet3 = hashSet5;
                            } else {
                                if (sb6.length() > 0) {
                                    sb6.append(", ");
                                }
                                sb6.append(locality4);
                            }
                        } else {
                            if (sb6.length() > 0) {
                                sb6.append(", ");
                            }
                            sb6.append(subLocality);
                        }
                        sb = sb6;
                        z2 = false;
                        if (TextUtils.isEmpty(str7)) {
                        }
                        boolean z722 = z2;
                        countryName = address3.getCountryName();
                        if (TextUtils.isEmpty(countryName)) {
                        }
                        if (si6Var2.e) {
                        }
                        hashSet3 = hashSet5;
                    } else {
                        locale = locale2;
                        str3 = str;
                        list = fromLocationName2;
                        hashSet3 = hashSet;
                        list2 = fromLocationName;
                        hashSet4 = hashSet2;
                        si6Var = si6Var2;
                        i = i13;
                        str2 = str6;
                        i4 = i3;
                    }
                    i3 = i4 + 1;
                    fromLocationName = list2;
                    hashSet2 = hashSet4;
                    hashSet = hashSet3;
                    locale2 = locale;
                    str = str3;
                    fromLocationName2 = list;
                    str6 = str2;
                    i13 = i;
                    si6Var2 = si6Var;
                    address2 = null;
                }
                si6Var = si6Var2;
                i = i13;
                str2 = str6;
                bm.f3(new av6((Object) si6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                break;
            case 6:
                TLObject tLObject = (TLObject) this.c;
                int i17 = this.b;
                HashSet hashSet7 = (HashSet) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                e eVar3 = (e) this.f;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    xi7.s1(i17).k4(updates.users, false);
                    xi7.s1(i17).d4(updates.chats, false);
                    ArrayList z0 = xi7.z0(updates, TL_update.TL_updateGroupCall.class);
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
                        ptc.g(LaunchActivity.H1, i17, tL_inputGroupCall, false, groupCall, hashSet7);
                        break;
                    }
                } else if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    xi7.s1(i17).k4(groupcall.users, false);
                    xi7.s1(i17).d4(groupcall.chats, false);
                    if (LaunchActivity.H1 != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                        TLRPC.GroupCall groupCall2 = groupcall.call;
                        tL_inputGroupCall2.id = groupCall2.id;
                        tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                        ptc.g(LaunchActivity.H1, i17, tL_inputGroupCall2, false, groupCall2, hashSet7);
                        break;
                    }
                } else if (tL_error != null) {
                    m41.b0(eVar3).g0(tL_error, false);
                    break;
                }
                break;
            case 7:
                long[] jArr = (long[]) this.c;
                int i18 = this.b;
                lf0 lf0Var = (lf0) this.d;
                lf0 lf0Var2 = (lf0) this.e;
                TextView textView = (TextView) this.f;
                if (jArr[0] >= 0) {
                    TLRPC.User X1 = xi7.s1(i18).X1(Long.valueOf(jArr[0]));
                    zc0 zc0Var = new zc0((iwb) null);
                    zc0Var.q(X1);
                    lf0Var.g(X1, zc0Var);
                } else {
                    TLRPC.Chat M0 = xi7.s1(i18).M0(Long.valueOf(-jArr[0]));
                    zc0 zc0Var2 = new zc0((iwb) null);
                    zc0Var2.p(M0);
                    lf0Var.g(M0, zc0Var2);
                }
                if (jArr[0] >= 0) {
                    TLRPC.User X12 = xi7.s1(i18).X1(Long.valueOf(jArr[0]));
                    if (lf0Var2 != null) {
                        zc0 zc0Var3 = new zc0((iwb) null);
                        zc0Var3.q(X12);
                        lf0Var2.g(X12, zc0Var3);
                    }
                    if (textView != null) {
                        textView.setText(bkc.r(X12));
                        break;
                    }
                } else {
                    TLRPC.Chat M02 = xi7.s1(i18).M0(Long.valueOf(-jArr[0]));
                    if (lf0Var2 != null) {
                        zc0 zc0Var4 = new zc0((iwb) null);
                        zc0Var4.p(M02);
                        lf0Var2.g(M02, zc0Var4);
                    }
                    if (textView != null) {
                        textView.setText(M02 != null ? M02.title : "");
                        break;
                    }
                }
                break;
            case 8:
                ((kw1) this.c).A9(this.b, (Boolean) this.d, (TLRPC.WebPage) this.e, (TL_account.getWebPagePreview) this.f);
                break;
            case 9:
                uv1 uv1Var = (uv1) this.c;
                pr1 pr1Var = (pr1) this.d;
                pr1Var.b = uv1Var.a.getMessagesController().r0(-((TLRPC.Chat) this.e).id, this.b, new pv1(uv1Var, pr1Var, (kw1) this.f));
                break;
            case 10:
                uv1 uv1Var2 = (uv1) this.c;
                int i19 = this.b;
                pa7 pa7Var = (pa7) this.d;
                Integer num = (Integer) this.e;
                byte[] bArr = (byte[]) this.f;
                kw1 kw1Var = uv1Var2.a;
                kw1Var.tb(i19, pa7Var.f1(), true, pa7.B0(pa7Var.k) == kw1Var.d7 ? 1 : 0, true, 0, num, bArr, new ev1(uv1Var2, pa7Var, (byte) 1));
                break;
            case 11:
                ((wg3) this.c).V0((TLObject) this.d, (TLRPC.InputPeer) this.e, this.b, (int[]) this.f);
                break;
            case 12:
                final zn3 zn3Var = (zn3) this.c;
                int i20 = this.b;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                sn3 sn3Var = zn3Var.k0;
                ArrayList arrayList11 = zn3Var.w0;
                int i21 = zn3Var.t0;
                zn3Var.E0--;
                if (i20 == zn3Var.e0) {
                    zn3Var.g0 = i20;
                    if (zn3Var.f0 != i20) {
                        sn3Var.b();
                    }
                    if (zn3Var.h0 != i20) {
                        zn3Var.J.clear();
                    }
                    zn3Var.O = true;
                    int i22 = 0;
                    while (i22 < arrayList8.size()) {
                        if (!zn3Var.F(arrayList8.get(i22))) {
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
                            xi7.s1(i21).j4(user, z8, false);
                            j = user.id;
                        } else if (obj3 instanceof TLRPC.Chat) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                            xi7.s1(i21).b4(chat2, z8);
                            j = -chat2.id;
                        } else {
                            if (obj3 instanceof TLRPC.EncryptedChat) {
                                xi7.s1(i21).g4((TLRPC.EncryptedChat) obj3, z8);
                            }
                            j = j4;
                        }
                        if (j == j4 || ((TLRPC.Dialog) xi7.s1(i21).T.f(j)) != null) {
                            j2 = j4;
                            j3 = j;
                        } else {
                            ml7 a0 = ml7.a0(i21);
                            j2 = j4;
                            j3 = j;
                            a0.a.b(new mk7(a0, j3, new fl7() { // from class: qn3
                                @Override // fl7
                                public final void a(int i24) {
                                    int i25 = zn3.this.t0;
                                    if (i24 != -1) {
                                        TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                                        long j5 = j;
                                        tL_dialog.id = j5;
                                        if (i24 != 0) {
                                            tL_dialog.folder_id = i24;
                                        }
                                        Object obj4 = obj3;
                                        if (obj4 instanceof TLRPC.Chat) {
                                            tL_dialog.flags = we2.T((TLRPC.Chat) obj4) ? 1 : 0;
                                        }
                                        xi7.s1(i25).T.k(j5, tL_dialog);
                                        xi7.s1(i25).y.add(tL_dialog);
                                        xi7.s1(i25).i5(null);
                                    }
                                }
                            }, (byte) 1));
                        }
                        if (zn3Var.R() && !(obj3 instanceof TLRPC.EncryptedChat)) {
                            kl3 kl3Var = zn3Var.V;
                            boolean z9 = kl3Var != null && kl3Var.a() == j3;
                            int i24 = 0;
                            while (true) {
                                if (z9) {
                                    arrayList8.remove(i23);
                                    arrayList9.remove(i23);
                                    i23--;
                                } else if (i24 < size3) {
                                    yn3 yn3Var = (yn3) arrayList11.get(i24);
                                    if (yn3Var != null && yn3Var.c == j3) {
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
                    xi7.s1(i21).k4(arrayList10, z8);
                    zn3Var.s = arrayList8;
                    zn3Var.H = arrayList9;
                    sn3Var.f(arrayList8, arrayList11);
                    zn3Var.f();
                    kl3 kl3Var2 = zn3Var.V;
                    if (kl3Var2 != null) {
                        kl3Var2.d(zn3Var.E0 > 0 ? z8 : false, z8);
                        zn3Var.V.c();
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
                wbb wbbVar = (wbb) this.c;
                int i25 = this.b;
                List list3 = (List) this.d;
                ArrayList arrayList12 = (ArrayList) this.e;
                zh8 zh8Var = (zh8) this.f;
                if (wbbVar.J != null && !wbbVar.E) {
                    Matrix matrix = new Matrix();
                    matrix.postScale(1.0f / wbbVar.J.getWidth(), 1.0f / wbbVar.J.getHeight());
                    matrix.postTranslate(-0.5f, -0.5f);
                    matrix.postRotate(i25);
                    matrix.postTranslate(0.5f, 0.5f);
                    int i26 = (i25 / 90) % 2;
                    Bitmap bitmap = wbbVar.J;
                    if (i26 != 0) {
                        matrix.postScale(bitmap.getHeight(), wbbVar.J.getWidth());
                    } else {
                        matrix.postScale(bitmap.getWidth(), wbbVar.J.getHeight());
                    }
                    if (list3.isEmpty()) {
                        tbb tbbVar = new tbb(wbbVar);
                        tbbVar.h.set(0.0f, 0.0f, wbbVar.J.getWidth(), wbbVar.J.getHeight());
                        tbbVar.i.set(tbbVar.h);
                        matrix.mapRect(tbbVar.i);
                        tbbVar.c = i25;
                        Bitmap e2 = wbbVar.e(0, 0, wbbVar.J, false);
                        tbbVar.d = e2;
                        if (e2 == null) {
                            mf4.g(new RuntimeException("createSmoothEdgesSegmentedImage failed on empty image"), true);
                            break;
                        } else {
                            tbbVar.f = tbbVar.g();
                            wbb.d(tbbVar, wbbVar.U, wbbVar.V);
                            wbbVar.P = tbbVar.j;
                            wbbVar.Q = tbbVar.k;
                            arrayList12.add(tbbVar);
                            bm.f3(new x0b((Object) wbbVar, (Object) arrayList12, (Object) zh8Var, (Object) tbbVar, (byte) 5));
                            wbbVar.F = tbbVar;
                            wbbVar.E = true;
                            wbbVar.y = false;
                            break;
                        }
                    } else {
                        for (int i27 = 0; i27 < list3.size(); i27++) {
                            vbb vbbVar = (vbb) list3.get(i27);
                            tbb tbbVar2 = new tbb(wbbVar);
                            tbbVar2.h.set(vbbVar.b, vbbVar.c, r12 + vbbVar.d, r14 + vbbVar.e);
                            tbbVar2.i.set(tbbVar2.h);
                            matrix.mapRect(tbbVar2.i);
                            tbbVar2.c = i25;
                            Bitmap e3 = wbbVar.e(vbbVar.b, vbbVar.c, vbbVar.a, false);
                            tbbVar2.d = e3;
                            if (e3 != null) {
                                tbbVar2.f = tbbVar2.g();
                                wbb.d(tbbVar2, wbbVar.U, wbbVar.V);
                                wbbVar.P = tbbVar2.j;
                                wbbVar.Q = tbbVar2.k;
                                arrayList12.add(tbbVar2);
                            }
                        }
                        wbbVar.F = null;
                        wbbVar.E = true;
                        wbbVar.y = false;
                        bm.f3(new fqa((Object) wbbVar, (Object) arrayList12, (byte) 26));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ md7(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ md7(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ md7(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public /* synthetic */ md7(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
