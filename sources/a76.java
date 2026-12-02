// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONObject;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ a76(int i, TLRPC.TL_error tL_error, e eVar, TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction) {
        this.a = (byte) 21;
        this.b = i;
        this.c = tL_error;
        this.d = eVar;
        this.e = tL_payments_assignPlayMarketTransaction;
    }

    private final void a() {
        t59 t59Var = (t59) this.c;
        ArrayList arrayList = t59Var.b;
        TLRPC.Message message = (TLRPC.Message) this.d;
        String str = (String) this.e;
        int i = t59Var.a;
        int i2 = message.flags & TLObject.FLAG_30;
        int i3 = this.b;
        if (i2 != 0) {
            s59 c = t59Var.c(message.quick_reply_shortcut_id);
            int i4 = or7.F1;
            if (c == null) {
                s59 s59Var = new s59();
                s59Var.a = message.quick_reply_shortcut_id;
                s59Var.d = message.id;
                z77 z77Var = new z77(i, message, false, true);
                s59Var.e = z77Var;
                z77Var.r0(false);
                if (str != null) {
                    s59Var.b = str;
                    t59Var.a(str);
                }
                s59Var.e.l(i3, str);
                s59Var.f = 1;
                arrayList.add(s59Var);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((s59) arrayList.get(i5)).c = i5;
                }
                vi7 a0 = vi7.a0(i);
                a0.a.c(new b49(a0, s59Var, (byte) 7));
                or7.f(i).k(i4, new Object[0]);
            } else {
                int i6 = c.d;
                int i7 = message.id;
                if (i6 == i7) {
                    c.d = i7;
                    z77 z77Var2 = new z77(i, message, false, true);
                    c.e = z77Var2;
                    z77Var2.r0(false);
                    t59Var.l();
                    or7.f(i).k(i4, new Object[0]);
                } else if ((message.flags & 32768) == 0) {
                    c.f++;
                    t59Var.l();
                    or7.f(i).k(i4, new Object[0]);
                }
            }
        }
        if (str == null && i3 == 0) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(message);
            vi7.a0(i).k1(arrayList2, true, true, false, sr3.q(i).l(), false, 5, message.quick_reply_shortcut_id);
            long e = dgc.h(i).e();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(new z77(i, message, true, true));
            fg7.s1(i).z5(5, e, arrayList3);
        }
    }

    private final void b() {
        TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
        ku0 ku0Var = (ku0) this.d;
        TLRPC.User user = (TLRPC.User) this.e;
        if (userFull == null) {
            ku0Var.a(Boolean.FALSE, "cancelled");
        } else {
            mha.b(this.b, user, userFull, ku0Var);
        }
    }

    private final void c() {
        int i;
        vha vhaVar = (vha) this.c;
        rha rhaVar = (rha) this.e;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = vhaVar.c;
        boolean z = rhaVar != null;
        vhaVar.d = z;
        if (!z || (i = this.b) < 0 || i >= arrayList2.size()) {
            vhaVar.i = arrayList;
        } else {
            vhaVar.a++;
            ((uha) arrayList2.get(i)).c++;
            vhaVar.g.edit().putInt(nm9.j(i, "score"), ((uha) arrayList2.get(i)).c).putInt("scoreall", vhaVar.a).apply();
            vhaVar.i = null;
        }
        vhaVar.e.a(rhaVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0083  */
    /* JADX WARN: Type inference failed for: r0v81, types: [org.telegram.SQLite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r10v0, types: [q94] */
    /* JADX WARN: Type inference failed for: r10v1, types: [hz0] */
    /* JADX WARN: Type inference failed for: r10v2, types: [hz0] */
    /* JADX WARN: Type inference failed for: r2v53, types: [int] */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r2v58, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r2v60, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r3v126 */
    /* JADX WARN: Type inference failed for: r3v127 */
    /* JADX WARN: Type inference failed for: r3v128 */
    /* JADX WARN: Type inference failed for: r3v129 */
    /* JADX WARN: Type inference failed for: r3v38, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v42, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r3v43, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r4v20, types: [org.telegram.tgnet.RequestDelegate] */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.StringBuilder] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        NativeByteBuffer byteBufferValue;
        boolean z;
        int i2;
        boolean z2;
        int i3;
        int i4;
        int i5;
        dq7 dq7Var;
        JSONObject jSONObject;
        TLRPC.WebPage webPage;
        byte b = 7;
        int i6 = -1;
        byte b2 = 6;
        byte b3 = 5;
        byte b4 = 4;
        q94 q94Var = null;
        byte b5 = 1;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                o76 o76Var = (o76) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                int i7 = this.b;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.e;
                ub9 ub9Var = o76Var.j1;
                ArrayList arrayList2 = o76Var.r2;
                arrayList2.clear();
                ArrayList arrayList3 = o76Var.q2;
                arrayList3.clear();
                arrayList2.addAll(arrayList);
                for (int i8 = 0; i8 < i7; i8++) {
                    arrayList3.add(tL_messages_inactiveChats.chats.get(i8));
                }
                o76Var.z2 = false;
                o76Var.A2.b(o76Var.e2 + 4);
                int i9 = 0;
                while (true) {
                    if (i9 >= ub9Var.getChildCount()) {
                        i = 0;
                    } else if (ub9Var.getChildAt(i9) instanceof m76) {
                        i = ub9Var.getChildAt(i9).getTop();
                    } else {
                        i9++;
                    }
                }
                o76Var.s1();
                if (o76Var.c2 >= 0 && i != 0) {
                    ((a86) ub9Var.getLayoutManager()).g1(o76Var.c2 + 1, i);
                }
                if (o76Var.D2 == null) {
                    o76Var.D2 = o76.a1(o76Var.Y1, o76Var.a);
                }
                int max = Math.max(arrayList3.size(), o76Var.D2.e);
                l76 l76Var = o76Var.o2;
                if (l76Var != null) {
                    l76Var.j(max, false);
                    o76Var.o2.setBagePosition(max / o76Var.D2.f);
                    l76 l76Var2 = o76Var.o2;
                    l76Var2.I = true;
                    l76Var2.requestLayout();
                    return;
                }
                return;
            case 1:
                cd6 cd6Var = (cd6) this.c;
                int i10 = this.b;
                TLObject tLObject = (TLObject) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if (cd6Var.w) {
                    return;
                }
                if (!cd6Var.F && i10 == cd6Var.E) {
                    if (tLObject instanceof Vector) {
                        if (((Vector) tLObject).toIntArray().contains(Integer.valueOf(cd6Var.E))) {
                            cd6Var.v();
                        } else {
                            cd6Var.x();
                        }
                    } else if (tLObject instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                        fg7.s1(cd6Var.e).j4(groupcall.users, false);
                        fg7.s1(cd6Var.e).c4(groupcall.chats, false);
                        cd6Var.s = groupcall.call;
                        or7.f(cd6Var.e).k(or7.F2, Long.valueOf(cd6Var.s.id));
                    } else if (tL_error != null) {
                        if ("GROUPCALL_JOIN_MISSING".equals(tL_error.text)) {
                            zd4.b("[LivePlayer] received GROUPCALL_JOIN_MISSING on checkGroupCall => rejoining");
                            gl.d3(new ad6(cd6Var, b2));
                        } else if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            gl.d3(new ad6(cd6Var, b));
                        }
                    }
                }
                if (cd6Var.I) {
                    Runnable runnable = cd6Var.J;
                    if (runnable != null) {
                        gl.r(runnable);
                    }
                    ad6 ad6Var = new ad6(cd6Var, (byte) 8);
                    cd6Var.J = ad6Var;
                    gl.e3(ad6Var, 4000L);
                    return;
                }
                return;
            case 2:
                ((ue6) this.c).f((re6) this.d, null, true, this.b, (kd7) this.e);
                return;
            case 3:
                nv6 nv6Var = (nv6) this.c;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
                String str = (String) this.e;
                int i11 = this.b;
                try {
                    if (tL_messages_stickerSet != null) {
                        SQLitePreparedStatement executeFast = nv6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_dice VALUES(?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_messages_stickerSet.getObjectSize());
                        tL_messages_stickerSet.serializeToStream(nativeByteBuffer);
                        executeFast.bindString(1, str);
                        executeFast.bindByteBuffer(2, nativeByteBuffer);
                        executeFast.bindInteger(3, i11);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = nv6Var.getMessagesStorage().b.executeFast("UPDATE stickers_dice SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i11);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 4:
                v27 v27Var = (v27) this.c;
                IBinder iBinder = (IBinder) this.d;
                int i12 = this.b;
                efa efaVar = (efa) this.e;
                u07 u07Var = v27Var.b;
                u07Var.F0();
                a07 O = u07Var.O(iBinder);
                xt2 xt2Var = O != null ? (xt2) ((os) u07Var.c).get(O) : null;
                r10 = xt2Var != null ? xt2Var.b : 0;
                if (r10 != 0) {
                    synchronized (r10.c) {
                        hda hdaVar = (hda) ((os) r10.d).remove(Integer.valueOf(i12));
                        if (hdaVar != null) {
                            if (hdaVar.r.getClass() == efa.class) {
                                hdaVar.l(efaVar);
                            } else {
                                bld.f("SequencedFutureManager", "Type mismatch, expected " + hdaVar.r.getClass() + ", but was " + efa.class);
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                v27 v27Var2 = (v27) this.c;
                IBinder iBinder2 = (IBinder) this.d;
                r27 r27Var = (r27) this.e;
                int i13 = this.b;
                a07 O2 = v27Var2.b.O(iBinder2);
                if (O2 != null) {
                    r27Var.a(O2, i13);
                    return;
                }
                return;
            case 6:
                ((fg7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getReplies) this.d, (TLRPC.TL_error) this.e);
                return;
            case 7:
                ((fg7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getSavedHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 8:
                ((fg7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getPeerDialogs) this.d, (TLRPC.TL_error) this.e);
                return;
            case 9:
                ((fg7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 10:
                fg7 fg7Var = (fg7) this.c;
                fl6 fl6Var = (fl6) this.d;
                fl6 fl6Var2 = (fl6) this.e;
                int i14 = this.b;
                fg7Var.M1 = false;
                if (fl6Var == null && fl6Var2 == null) {
                    fg7Var.N1 = 0;
                    fg7Var.O1 = null;
                    fg7Var.P1 = null;
                    return;
                }
                fg7Var.N1 = i14;
                fg7Var.O1 = fl6Var;
                fg7Var.P1 = fl6Var2;
                if (fg7Var.Q1 != null) {
                    Utilities.d.a(fg7Var.Q1);
                    fg7Var.Q1 = null;
                }
                if (fg7Var.G(false)) {
                    return;
                }
                fg7Var.Q1 = new ae7(fg7Var, b);
                Utilities.d.d(fg7Var.Q1, Math.abs(fg7Var.getConnectionsManager().getCurrentTime() - fg7Var.N1) * 1000);
                return;
            case 11:
                fg7 fg7Var2 = (fg7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i15 = this.b;
                if7 if7Var = (if7) this.e;
                if (!(tLObject2 instanceof TL_chatlists.TL_chatlists_chatlistUpdates)) {
                    if7Var.a = false;
                    return;
                }
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (TL_chatlists.TL_chatlists_chatlistUpdates) tLObject2;
                fg7Var2.c4(tL_chatlists_chatlistUpdates.chats, false);
                fg7Var2.j4(tL_chatlists_chatlistUpdates.users, false);
                SparseArray sparseArray = fg7Var2.d0;
                if7 if7Var2 = new if7();
                if7Var2.a = false;
                if7Var2.b = System.currentTimeMillis();
                if7Var2.c = tL_chatlists_chatlistUpdates;
                sparseArray.put(i15, if7Var2);
                fg7Var2.getNotificationCenter().k(or7.C5, Integer.valueOf(i15));
                return;
            case 12:
                vi7 vi7Var = (vi7) this.c;
                ?? r2 = this.b;
                ?? r3 = (String) this.d;
                ?? r4 = (RequestDelegate) this.e;
                try {
                    try {
                        vi7Var.b.executeFast("DELETE FROM botcache WHERE date < " + r2).stepThis().dispose();
                        r2 = vi7Var.b.queryFinalized("SELECT data FROM botcache WHERE id = ?", new Object[]{r3});
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        try {
                            if (r2.next()) {
                                try {
                                    byteBufferValue = r2.byteBufferValue(0);
                                } catch (Exception e2) {
                                    e = e2;
                                    r3 = 0;
                                }
                                if (byteBufferValue != null) {
                                    int readInt32 = byteBufferValue.readInt32(false);
                                    r3 = readInt32 == 911761060 ? TLRPC.TL_messages_botCallbackAnswer.TLdeserialize(byteBufferValue, readInt32, false) : TLRPC.messages_BotResults.TLdeserialize(byteBufferValue, readInt32, false);
                                    try {
                                        byteBufferValue.reuse();
                                        r3 = r3;
                                    } catch (Exception e3) {
                                        e = e3;
                                        try {
                                            vi7Var.p(e, true);
                                            r3 = r3;
                                            r2.dispose();
                                            r4.run(r3, null);
                                            return;
                                        } catch (Exception e4) {
                                            e = e4;
                                            vi7Var.p(e, true);
                                            r4.run(r3, null);
                                            if (r2 != 0) {
                                                r2.dispose();
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    r2.dispose();
                                    r4.run(r3, null);
                                    return;
                                }
                            }
                            r3 = 0;
                            r2.dispose();
                            r4.run(r3, null);
                            return;
                        } catch (Exception e5) {
                            e = e5;
                            r3 = 0;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r3 = 0;
                        r4.run(r3, null);
                        if (r2 != 0) {
                            r2.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e6) {
                    e = e6;
                    r2 = 0;
                    r3 = 0;
                } catch (Throwable th3) {
                    th = th3;
                    r2 = 0;
                    r3 = 0;
                }
            case 13:
                hq7 hq7Var = (hq7) this.c;
                eq7 eq7Var = (eq7) this.d;
                int i16 = this.b;
                TLObject tLObject3 = (TLObject) this.e;
                if (hq7Var.h) {
                    return;
                }
                eq7Var.B = false;
                HashSet hashSet = eq7Var.f;
                ArrayList arrayList4 = eq7Var.a;
                if (eq7Var.s && eq7Var.x) {
                    return;
                }
                int size = arrayList4.size();
                int i17 = 0;
                while (true) {
                    if (i17 < size) {
                        Object obj = arrayList4.get(i17);
                        i17++;
                        if (obj instanceof z77) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (z && (dq7Var = eq7Var.g) != null) {
                    if (dq7Var.getChildCount() > 0) {
                        i6 = eq7Var.g.f3.K0();
                        View m = i6 >= 0 ? eq7Var.g.f3.m(i6) : null;
                        if (m != null) {
                            i2 = m.getTop() - eq7Var.g.getPaddingTop();
                        }
                    } else {
                        i6 = 0;
                        i2 = 0;
                    }
                    if (i16 == 0 || !(tLObject3 instanceof TL_feed.ForYouFeed)) {
                        int i18 = i6;
                        if (i16 == 1 || !(tLObject3 instanceof TL_feed.TL_feedMessages)) {
                            return;
                        }
                        TL_feed.TL_feedMessages tL_feedMessages = (TL_feed.TL_feedMessages) tLObject3;
                        hq7Var.k0(tL_feedMessages.users, tL_feedMessages.chats);
                        TL_feed.FeedPosition feedPosition = tL_feedMessages.read_max_position;
                        if (feedPosition != null && hq7.G0(feedPosition, eq7Var.G)) {
                            eq7Var.G = tL_feedMessages.read_max_position;
                        }
                        ArrayList<TLRPC.Message> arrayList5 = tL_feedMessages.messages;
                        int size2 = arrayList5.size();
                        int i19 = 0;
                        while (true) {
                            if (i19 < size2) {
                                TLRPC.Message message = arrayList5.get(i19);
                                int i20 = i19 + 1;
                                TLRPC.Message message2 = message;
                                if (message2 == null || message2.peer_id == null) {
                                    i3 = i20;
                                } else {
                                    HashSet hashSet2 = eq7Var.b;
                                    StringBuilder sb = new StringBuilder();
                                    i3 = i20;
                                    sb.append(z77.B0(message2));
                                    sb.append(":");
                                    sb.append(message2.id);
                                    if (hashSet2.contains(sb.toString())) {
                                        z2 = true;
                                    }
                                }
                                i19 = i3;
                            } else {
                                z2 = false;
                            }
                        }
                        if (z && !z2 && tL_feedMessages.messages.size() >= 30) {
                            eq7Var.D = true;
                            hq7Var.s1(1, true);
                            return;
                        }
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList<TLRPC.Message> arrayList7 = tL_feedMessages.messages;
                        int size3 = arrayList7.size();
                        int i21 = 0;
                        int i22 = 0;
                        while (i22 < size3) {
                            TLRPC.Message message3 = arrayList7.get(i22);
                            i22++;
                            TLRPC.Message message4 = message3;
                            int size4 = arrayList4.size();
                            if (hq7Var.g0(eq7Var, message4, i21)) {
                                if (arrayList4.size() > size4) {
                                    i21++;
                                }
                                arrayList6.add(hq7.b1(message4));
                            }
                        }
                        if (i21 <= 0) {
                            hq7Var.s1(1, true);
                            return;
                        }
                        if (z && eq7Var.G == null) {
                            hashSet.addAll(arrayList6);
                        }
                        hq7.o1(eq7Var);
                        hq7Var.f1(1);
                        dq7 dq7Var2 = eq7Var.g;
                        if (dq7Var2 != null) {
                            dq7Var2.g3.O(false);
                            if (z && i18 >= 0) {
                                eq7Var.g.f3.g1(i18 + i21, i2);
                            }
                            eq7Var.g.post(new kp7(hq7Var, (byte) 5));
                            return;
                        }
                        return;
                    }
                    TL_feed.ForYouFeed forYouFeed = (TL_feed.ForYouFeed) tLObject3;
                    Long valueOf = (forYouFeed.flags & 1) != 0 ? Long.valueOf(forYouFeed.recommendation_id) : null;
                    hq7Var.k0(forYouFeed.users, forYouFeed.chats);
                    ArrayList arrayList8 = new ArrayList();
                    ArrayList<TL_feed.FeedItem> arrayList9 = forYouFeed.items;
                    int size5 = arrayList9.size();
                    int i23 = 0;
                    int i24 = 0;
                    int i25 = 0;
                    while (i23 < size5) {
                        TL_feed.FeedItem feedItem = arrayList9.get(i23);
                        i23++;
                        TL_feed.FeedItem feedItem2 = feedItem;
                        ArrayList<TL_feed.FeedItem> arrayList10 = arrayList9;
                        if (feedItem2 instanceof TL_feed.TL_feedItemMessage) {
                            TLRPC.Message message5 = ((TL_feed.TL_feedItemMessage) feedItem2).message;
                            i4 = i6;
                            i25++;
                            hq7.i0(eq7Var, Collections.singletonList(message5), new cc4(valueOf, i25, "preview"));
                            int size6 = arrayList4.size();
                            if (hq7Var.g0(eq7Var, message5, i24)) {
                                if (arrayList4.size() > size6) {
                                    i24++;
                                }
                                arrayList8.add(hq7.b1(message5));
                            }
                        } else {
                            i4 = i6;
                            if (feedItem2 instanceof TL_feed.TL_feedItemMessageGroup) {
                                ArrayList<TLRPC.Message> arrayList11 = ((TL_feed.TL_feedItemMessageGroup) feedItem2).messages;
                                if (arrayList11 != null) {
                                    i25++;
                                    hq7.i0(eq7Var, arrayList11, new cc4(valueOf, i25, "preview"));
                                }
                                TLRPC.Message W0 = hq7.W0(arrayList11);
                                int size7 = arrayList4.size();
                                if (hq7Var.g0(eq7Var, W0, i24)) {
                                    i5 = size5;
                                    if (arrayList4.size() > size7) {
                                        i24++;
                                    }
                                    if (W0 != null) {
                                        arrayList8.add(hq7.b1(W0));
                                    }
                                } else {
                                    i5 = size5;
                                }
                                if (arrayList11 != null) {
                                    int size8 = arrayList11.size();
                                    int i26 = 0;
                                    while (i26 < size8) {
                                        TLRPC.Message message6 = arrayList11.get(i26);
                                        i26++;
                                        ArrayList<TLRPC.Message> arrayList12 = arrayList11;
                                        TLRPC.Message message7 = message6;
                                        if (message7 != W0) {
                                            hq7Var.g0(eq7Var, message7, i24);
                                        }
                                        arrayList11 = arrayList12;
                                    }
                                }
                                i6 = i4;
                                arrayList9 = arrayList10;
                                size5 = i5;
                            }
                        }
                        i5 = size5;
                        i6 = i4;
                        arrayList9 = arrayList10;
                        size5 = i5;
                    }
                    int i27 = i6;
                    if (i24 > 0) {
                        if (z) {
                            hashSet.addAll(arrayList8);
                        }
                        hq7.o1(eq7Var);
                        hq7Var.f1(0);
                        dq7 dq7Var3 = eq7Var.g;
                        if (dq7Var3 != null) {
                            dq7Var3.g3.O(false);
                            if (z && i27 >= 0) {
                                eq7Var.g.f3.g1(i27 + i24, i2);
                            }
                            eq7Var.g.post(new kp7(hq7Var, (byte) 4));
                            return;
                        }
                        return;
                    }
                    return;
                }
                i2 = 0;
                if (i16 == 0) {
                }
                int i182 = i6;
                if (i16 == 1) {
                    return;
                } else {
                    return;
                }
            case 14:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.c;
                View view = (View) this.d;
                String str2 = (String) this.e;
                int i28 = this.b;
                ArrayList arrayList13 = notificationsCustomSettingsActivity.J;
                int[] iArr = notificationsCustomSettingsActivity.E;
                if (!(view instanceof vrb)) {
                    notificationsCustomSettingsActivity.q0(true);
                    return;
                }
                String M0 = ue6.M0(iArr[Utilities.j(notificationsCustomSettingsActivity.getNotificationsSettings().getInt(str2, 0), iArr.length - 1, 0)], null);
                if (i28 >= 0 && i28 < arrayList13.size()) {
                    ((yt7) arrayList13.get(i28)).f = M0;
                }
                ((vrb) view).c(ue6.M0(2131743256, "Vibrate"), M0, true, true);
                return;
            case 15:
                boolean[] zArr = (boolean[]) this.c;
                cw0 cw0Var = (cw0) this.d;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.e;
                int i29 = this.b;
                cv7.a = null;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                if (cw0Var != null) {
                    boolean z4 = cw0.R0;
                    try {
                        jSONObject = new JSONObject();
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    cw0Var.v("oauth_result_failed", jSONObject);
                }
                if (tL_messages_requestUrlAuth == null || TextUtils.isEmpty(tL_messages_requestUrlAuth.url)) {
                    return;
                }
                TLRPC.TL_messages_declineUrlAuth tL_messages_declineUrlAuth = new TLRPC.TL_messages_declineUrlAuth();
                tL_messages_declineUrlAuth.url = tL_messages_requestUrlAuth.url;
                ConnectionsManager.getInstance(i29).sendRequest(tL_messages_declineUrlAuth, null);
                return;
            case 16:
                iwa iwaVar = (iwa) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                String str3 = (String) this.e;
                int i30 = this.b;
                iwaVar.run();
                qx7.v(tL_starGiftUnique, ue6.a0(null, null, 2131749465, str3));
                String str4 = tL_starGiftUnique.slug;
                if (TextUtils.isEmpty(str4)) {
                    return;
                }
                gl.e3(new iw1(i30, 0, 0L, str4, false), qx7.b[0]);
                return;
            case 17:
                PasskeysActivity passkeysActivity = (PasskeysActivity) this.c;
                TL_account.Passkey passkey = (TL_account.Passkey) this.d;
                String str5 = (String) this.e;
                int i31 = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(passkeysActivity.getParentActivity());
                alertDialog$Builder.a.S = ue6.M0(2131747359, null);
                alertDialog$Builder.a.U = ue6.M0(2131747360, null);
                alertDialog$Builder.j(ue6.M0(2131751555, null), new zm((Object) passkeysActivity, (Object) passkey, (Object) str5, i31, (byte) 6));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 18:
                Context context = (Context) this.c;
                int i32 = this.b;
                TL_account.registerPasskey registerpasskey = (TL_account.registerPasskey) this.d;
                ohc ohcVar = (ohc) this.e;
                hd hdVar = new hd(3, null, context);
                hdVar.q(500L);
                hdVar.setOnCancelListener(new bq2(i32, ConnectionsManager.getInstance(i32).sendRequestTyped(registerpasskey, new hc(z3 ? 1 : 0), new td7(hdVar, ohcVar, b2)), ohcVar, b5));
                return;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                lq5 lq5Var = (lq5) this.d;
                int i33 = this.b;
                String str6 = (String) this.e;
                Drawable[] drawableArr = PhotoViewer.e9;
                try {
                    try {
                        p94 p94Var = new p94(a.b);
                        p94Var.g(0);
                        p94Var.f(0);
                        p94Var.b = false;
                        q94Var = p94Var.a();
                        if (q94Var.c.k()) {
                            un3 un3Var = new un3((byte) 4);
                            Bitmap bitmap = lq5Var.c;
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            un3Var.d = bitmap;
                            bd0 bd0Var = (bd0) un3Var.b;
                            bd0Var.a = width;
                            bd0Var.b = height;
                            bd0Var.c = i33;
                            gl.d3(new yu6((Object) photoViewer, (Object) str6, q94Var.h(un3Var).size() != 0, (byte) 13));
                        } else {
                            if (r11.a) {
                                zd4.d("face detection is not operational");
                            }
                            gl.d3(new la8(photoViewer, lq5Var, str6, b4));
                        }
                    } catch (Throwable th4) {
                        if (0 != 0) {
                            r10.d();
                        }
                        throw th4;
                    }
                } catch (Exception e7) {
                    zd4.g(e7, true);
                    if (0 == 0) {
                        return;
                    }
                }
                q94Var.d();
                return;
            case 20:
                gg8 gg8Var = (gg8) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                fl6 fl6Var3 = (fl6) this.e;
                p31.v(gg8Var.S2.E, null, frameLayout, fl6Var3.m(), fl6Var3.m() == 1 ? ((TLRPC.Dialog) fl6Var3.n(0)).id : 0L, this.b, -115203550, -1, 1500, false, null).j();
                return;
            case 21:
                ij.c0(this.b, (TLRPC.TL_error) this.c, (e) this.d, (TLRPC.TL_payments_assignPlayMarketTransaction) this.e, new Object[0]);
                return;
            case 22:
                ((z49) this.c).d1(this.b, (String) this.d, (String) this.e);
                return;
            case 23:
                z49 z49Var = (z49) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                int[] iArr2 = (int[]) this.e;
                int i34 = this.b;
                z49Var.W4 = false;
                if (z49Var.X4 == null) {
                    z49Var.X4 = bitmap2;
                    z49Var.Y4 = iArr2;
                    z49Var.Z4 = i34;
                    return;
                }
                return;
            case 24:
                a();
                return;
            case 25:
                k1a.c(((k1a) this.c).getContext(), this.b, ((h1a) this.d).a.g(), (atb) this.e);
                return;
            case 26:
                r2a r2aVar = (r2a) this.c;
                TLRPC.Message message8 = (TLRPC.Message) this.d;
                TLRPC.messages_SentEncryptedMessage messages_sentencryptedmessage = (TLRPC.messages_SentEncryptedMessage) this.e;
                int i35 = this.b;
                TLRPC.MessageAction messageAction = message8.action;
                if (messageAction instanceof TLRPC.TL_messageEncryptedAction) {
                    TLRPC.DecryptedMessageAction decryptedMessageAction = messageAction.encryptedAction;
                    if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) && !(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                        messages_sentencryptedmessage.date = 0;
                    }
                }
                r2aVar.getMessagesStorage().c2(message8.random_id, 0L, Integer.valueOf(message8.id), message8.id, messages_sentencryptedmessage.date, 0, 0);
                gl.d3(new z39(r2aVar, message8, i35, b3));
                return;
            case 27:
                b();
                return;
            case 28:
                c();
                return;
            default:
                rja rjaVar = (rja) this.c;
                int i36 = this.b;
                TLObject tLObject4 = (TLObject) this.d;
                String str7 = (String) this.e;
                HashMap hashMap = rjaVar.w;
                if (i36 != rjaVar.E) {
                    return;
                }
                rjaVar.y = 0;
                if (tLObject4 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject4;
                    fg7.s1(rjaVar.c).j4(webpagepreview.users, false);
                    fg7.s1(rjaVar.c).c4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        webPage = ((TLRPC.TL_messageMediaWebPage) messageMedia).webpage;
                        if (!(webPage instanceof TLRPC.TL_webPage)) {
                            if (hashMap.size() > 5) {
                                Iterator it = hashMap.keySet().iterator();
                                while (it.hasNext() && hashMap.size() > 5) {
                                    it.next();
                                    it.remove();
                                }
                            }
                            hashMap.put(str7, webPage);
                            rjaVar.x = webPage;
                            rja.a(rjaVar.a[0], webPage, str7);
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPagePending) {
                            rjaVar.x = webPage;
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPageEmpty) {
                            rjaVar.x = null;
                            if (rjaVar.b != 0) {
                                rjaVar.b = (byte) 0;
                                qja qjaVar = rjaVar.I;
                                if (qjaVar != null) {
                                    ((di3) qjaVar).f(0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                webPage = null;
                if (!(webPage instanceof TLRPC.TL_webPage)) {
                }
        }
    }

    public /* synthetic */ a76(vha vhaVar, rha rhaVar, int i, ArrayList arrayList) {
        this.a = (byte) 28;
        this.c = vhaVar;
        this.e = rhaVar;
        this.b = i;
        this.d = arrayList;
    }

    public /* synthetic */ a76(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ a76(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ a76(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
