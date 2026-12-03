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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ u76(int i, TLRPC.TL_error tL_error, e eVar, TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction) {
        this.a = (byte) 21;
        this.b = i;
        this.c = tL_error;
        this.d = eVar;
        this.e = tL_payments_assignPlayMarketTransaction;
    }

    private final void a() {
        k69 k69Var = (k69) this.c;
        ArrayList arrayList = k69Var.b;
        TLRPC.Message message = (TLRPC.Message) this.d;
        String str = (String) this.e;
        int i = k69Var.a;
        int i2 = message.flags & TLObject.FLAG_30;
        int i3 = this.b;
        if (i2 != 0) {
            j69 c = k69Var.c(message.quick_reply_shortcut_id);
            int i4 = ds7.F1;
            if (c == null) {
                j69 j69Var = new j69();
                j69Var.a = message.quick_reply_shortcut_id;
                j69Var.d = message.id;
                s87 s87Var = new s87(i, message, false, true);
                j69Var.e = s87Var;
                s87Var.r0(false);
                if (str != null) {
                    j69Var.b = str;
                    k69Var.a(str);
                }
                j69Var.e.l(i3, str);
                j69Var.f = 1;
                arrayList.add(j69Var);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((j69) arrayList.get(i5)).c = i5;
                }
                oj7 a0 = oj7.a0(i);
                a0.a.c(new r49(a0, j69Var, (byte) 7));
                ds7.f(i).k(i4, new Object[0]);
            } else {
                int i6 = c.d;
                int i7 = message.id;
                if (i6 == i7) {
                    c.d = i7;
                    s87 s87Var2 = new s87(i, message, false, true);
                    c.e = s87Var2;
                    s87Var2.r0(false);
                    k69Var.l();
                    ds7.f(i).k(i4, new Object[0]);
                } else if ((message.flags & 32768) == 0) {
                    c.f++;
                    k69Var.l();
                    ds7.f(i).k(i4, new Object[0]);
                }
            }
        }
        if (str == null && i3 == 0) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(message);
            oj7.a0(i).k1(arrayList2, true, true, false, ms3.q(i).l(), false, 5, message.quick_reply_shortcut_id);
            long e = xgc.h(i).e();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(new s87(i, message, true, true));
            yg7.s1(i).y5(5, e, arrayList3);
        }
    }

    private final void b() {
        TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
        wu0 wu0Var = (wu0) this.d;
        TLRPC.User user = (TLRPC.User) this.e;
        if (userFull == null) {
            wu0Var.a(Boolean.FALSE, "cancelled");
        } else {
            aia.b(this.b, user, userFull, wu0Var);
        }
    }

    private final void c() {
        int i;
        kia kiaVar = (kia) this.c;
        gia giaVar = (gia) this.e;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = kiaVar.c;
        boolean z = giaVar != null;
        kiaVar.d = z;
        if (!z || (i = this.b) < 0 || i >= arrayList2.size()) {
            kiaVar.i = arrayList;
        } else {
            kiaVar.a++;
            ((jia) arrayList2.get(i)).c++;
            kiaVar.g.edit().putInt(cn9.k(i, "score"), ((jia) arrayList2.get(i)).c).putInt("scoreall", kiaVar.a).apply();
            kiaVar.i = null;
        }
        kiaVar.e.a(giaVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0083  */
    /* JADX WARN: Type inference failed for: r0v81, types: [org.telegram.SQLite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r10v0, types: [ka4] */
    /* JADX WARN: Type inference failed for: r10v1, types: [tz0] */
    /* JADX WARN: Type inference failed for: r10v2, types: [tz0] */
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
        sq7 sq7Var;
        JSONObject jSONObject;
        TLRPC.WebPage webPage;
        byte b = 7;
        int i6 = -1;
        byte b2 = 6;
        byte b3 = 5;
        byte b4 = 4;
        ka4 ka4Var = null;
        byte b5 = 1;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                i86 i86Var = (i86) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                int i7 = this.b;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.e;
                lc9 lc9Var = i86Var.j1;
                ArrayList arrayList2 = i86Var.r2;
                arrayList2.clear();
                ArrayList arrayList3 = i86Var.q2;
                arrayList3.clear();
                arrayList2.addAll(arrayList);
                for (int i8 = 0; i8 < i7; i8++) {
                    arrayList3.add(tL_messages_inactiveChats.chats.get(i8));
                }
                i86Var.z2 = false;
                i86Var.A2.b(i86Var.e2 + 4);
                int i9 = 0;
                while (true) {
                    if (i9 >= lc9Var.getChildCount()) {
                        i = 0;
                    } else if (lc9Var.getChildAt(i9) instanceof g86) {
                        i = lc9Var.getChildAt(i9).getTop();
                    } else {
                        i9++;
                    }
                }
                i86Var.s1();
                if (i86Var.c2 >= 0 && i != 0) {
                    ((u86) lc9Var.getLayoutManager()).g1(i86Var.c2 + 1, i);
                }
                if (i86Var.D2 == null) {
                    i86Var.D2 = i86.a1(i86Var.Y1, i86Var.a);
                }
                int max = Math.max(arrayList3.size(), i86Var.D2.e);
                f86 f86Var = i86Var.o2;
                if (f86Var != null) {
                    f86Var.j(max, false);
                    i86Var.o2.setBagePosition(max / i86Var.D2.f);
                    f86 f86Var2 = i86Var.o2;
                    f86Var2.I = true;
                    f86Var2.requestLayout();
                    return;
                }
                return;
            case 1:
                wd6 wd6Var = (wd6) this.c;
                int i10 = this.b;
                TLObject tLObject = (TLObject) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if (wd6Var.w) {
                    return;
                }
                if (!wd6Var.F && i10 == wd6Var.E) {
                    if (tLObject instanceof Vector) {
                        if (((Vector) tLObject).toIntArray().contains(Integer.valueOf(wd6Var.E))) {
                            wd6Var.v();
                        } else {
                            wd6Var.x();
                        }
                    } else if (tLObject instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                        yg7.s1(wd6Var.e).i4(groupcall.users, false);
                        yg7.s1(wd6Var.e).b4(groupcall.chats, false);
                        wd6Var.s = groupcall.call;
                        ds7.f(wd6Var.e).k(ds7.F2, Long.valueOf(wd6Var.s.id));
                    } else if (tL_error != null) {
                        if ("GROUPCALL_JOIN_MISSING".equals(tL_error.text)) {
                            ue4.b("[LivePlayer] received GROUPCALL_JOIN_MISSING on checkGroupCall => rejoining");
                            ol.d3(new ud6(wd6Var, b2));
                        } else if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            ol.d3(new ud6(wd6Var, b));
                        }
                    }
                }
                if (wd6Var.I) {
                    Runnable runnable = wd6Var.J;
                    if (runnable != null) {
                        ol.r(runnable);
                    }
                    ud6 ud6Var = new ud6(wd6Var, (byte) 8);
                    wd6Var.J = ud6Var;
                    ol.e3(ud6Var, 4000L);
                    return;
                }
                return;
            case 2:
                ((of6) this.c).f((lf6) this.d, null, true, this.b, (ce7) this.e);
                return;
            case 3:
                gw6 gw6Var = (gw6) this.c;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
                String str = (String) this.e;
                int i11 = this.b;
                try {
                    if (tL_messages_stickerSet != null) {
                        SQLitePreparedStatement executeFast = gw6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_dice VALUES(?, ?, ?)");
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
                        SQLitePreparedStatement executeFast2 = gw6Var.getMessagesStorage().b.executeFast("UPDATE stickers_dice SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i11);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 4:
                o37 o37Var = (o37) this.c;
                IBinder iBinder = (IBinder) this.d;
                int i12 = this.b;
                sfa sfaVar = (sfa) this.e;
                n17 n17Var = o37Var.b;
                n17Var.F0();
                t07 N = n17Var.N(iBinder);
                pu2 pu2Var = N != null ? (pu2) ((bt) n17Var.c).get(N) : null;
                r10 = pu2Var != null ? pu2Var.b : 0;
                if (r10 != 0) {
                    synchronized (r10.c) {
                        vda vdaVar = (vda) ((bt) r10.d).remove(Integer.valueOf(i12));
                        if (vdaVar != null) {
                            if (vdaVar.r.getClass() == sfa.class) {
                                vdaVar.l(sfaVar);
                            } else {
                                amd.f("SequencedFutureManager", "Type mismatch, expected " + vdaVar.r.getClass() + ", but was " + sfa.class);
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                o37 o37Var2 = (o37) this.c;
                IBinder iBinder2 = (IBinder) this.d;
                k37 k37Var = (k37) this.e;
                int i13 = this.b;
                t07 N2 = o37Var2.b.N(iBinder2);
                if (N2 != null) {
                    k37Var.a(N2, i13);
                    return;
                }
                return;
            case 6:
                ((yg7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getReplies) this.d, (TLRPC.TL_error) this.e);
                return;
            case 7:
                ((yg7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getSavedHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 8:
                ((yg7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getPeerDialogs) this.d, (TLRPC.TL_error) this.e);
                return;
            case 9:
                ((yg7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 10:
                yg7 yg7Var = (yg7) this.c;
                zl6 zl6Var = (zl6) this.d;
                zl6 zl6Var2 = (zl6) this.e;
                int i14 = this.b;
                yg7Var.M1 = false;
                if (zl6Var == null && zl6Var2 == null) {
                    yg7Var.N1 = 0;
                    yg7Var.O1 = null;
                    yg7Var.P1 = null;
                    return;
                }
                yg7Var.N1 = i14;
                yg7Var.O1 = zl6Var;
                yg7Var.P1 = zl6Var2;
                if (yg7Var.Q1 != null) {
                    Utilities.d.a(yg7Var.Q1);
                    yg7Var.Q1 = null;
                }
                if (yg7Var.G(false)) {
                    return;
                }
                yg7Var.Q1 = new se7(yg7Var, b);
                Utilities.d.d(yg7Var.Q1, Math.abs(yg7Var.getConnectionsManager().getCurrentTime() - yg7Var.N1) * 1000);
                return;
            case 11:
                yg7 yg7Var2 = (yg7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i15 = this.b;
                bg7 bg7Var = (bg7) this.e;
                if (!(tLObject2 instanceof TL_chatlists.TL_chatlists_chatlistUpdates)) {
                    bg7Var.a = false;
                    return;
                }
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (TL_chatlists.TL_chatlists_chatlistUpdates) tLObject2;
                yg7Var2.b4(tL_chatlists_chatlistUpdates.chats, false);
                yg7Var2.i4(tL_chatlists_chatlistUpdates.users, false);
                SparseArray sparseArray = yg7Var2.d0;
                bg7 bg7Var2 = new bg7();
                bg7Var2.a = false;
                bg7Var2.b = System.currentTimeMillis();
                bg7Var2.c = tL_chatlists_chatlistUpdates;
                sparseArray.put(i15, bg7Var2);
                yg7Var2.getNotificationCenter().k(ds7.C5, Integer.valueOf(i15));
                return;
            case 12:
                oj7 oj7Var = (oj7) this.c;
                ?? r2 = this.b;
                ?? r3 = (String) this.d;
                ?? r4 = (RequestDelegate) this.e;
                try {
                    try {
                        oj7Var.b.executeFast("DELETE FROM botcache WHERE date < " + r2).stepThis().dispose();
                        r2 = oj7Var.b.queryFinalized("SELECT data FROM botcache WHERE id = ?", new Object[]{r3});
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
                                            oj7Var.p(e, true);
                                            r3 = r3;
                                            r2.dispose();
                                            r4.run(r3, null);
                                            return;
                                        } catch (Exception e4) {
                                            e = e4;
                                            oj7Var.p(e, true);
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
                wq7 wq7Var = (wq7) this.c;
                tq7 tq7Var = (tq7) this.d;
                int i16 = this.b;
                TLObject tLObject3 = (TLObject) this.e;
                if (wq7Var.h) {
                    return;
                }
                tq7Var.B = false;
                HashSet hashSet = tq7Var.f;
                ArrayList arrayList4 = tq7Var.a;
                if (tq7Var.s && tq7Var.x) {
                    return;
                }
                int size = arrayList4.size();
                int i17 = 0;
                while (true) {
                    if (i17 < size) {
                        Object obj = arrayList4.get(i17);
                        i17++;
                        if (obj instanceof s87) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (z && (sq7Var = tq7Var.g) != null) {
                    if (sq7Var.getChildCount() > 0) {
                        i6 = tq7Var.g.f3.K0();
                        View m = i6 >= 0 ? tq7Var.g.f3.m(i6) : null;
                        if (m != null) {
                            i2 = m.getTop() - tq7Var.g.getPaddingTop();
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
                        wq7Var.k0(tL_feedMessages.users, tL_feedMessages.chats);
                        TL_feed.FeedPosition feedPosition = tL_feedMessages.read_max_position;
                        if (feedPosition != null && wq7.I0(feedPosition, tq7Var.G)) {
                            tq7Var.G = tL_feedMessages.read_max_position;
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
                                    HashSet hashSet2 = tq7Var.b;
                                    StringBuilder sb = new StringBuilder();
                                    i3 = i20;
                                    sb.append(s87.B0(message2));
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
                            tq7Var.D = true;
                            wq7Var.u1(1, true);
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
                            if (wq7Var.g0(tq7Var, message4, i21)) {
                                if (arrayList4.size() > size4) {
                                    i21++;
                                }
                                arrayList6.add(wq7.d1(message4));
                            }
                        }
                        if (i21 <= 0) {
                            wq7Var.u1(1, true);
                            return;
                        }
                        if (z && tq7Var.G == null) {
                            hashSet.addAll(arrayList6);
                        }
                        wq7.q1(tq7Var);
                        wq7Var.h1(1);
                        sq7 sq7Var2 = tq7Var.g;
                        if (sq7Var2 != null) {
                            sq7Var2.g3.O(false);
                            if (z && i18 >= 0) {
                                tq7Var.g.f3.g1(i18 + i21, i2);
                            }
                            tq7Var.g.post(new zp7(wq7Var, (byte) 5));
                            return;
                        }
                        return;
                    }
                    TL_feed.ForYouFeed forYouFeed = (TL_feed.ForYouFeed) tLObject3;
                    Long valueOf = (forYouFeed.flags & 1) != 0 ? Long.valueOf(forYouFeed.recommendation_id) : null;
                    wq7Var.k0(forYouFeed.users, forYouFeed.chats);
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
                            wq7.i0(tq7Var, Collections.singletonList(message5), new wc4(valueOf, i25, "preview"));
                            int size6 = arrayList4.size();
                            if (wq7Var.g0(tq7Var, message5, i24)) {
                                if (arrayList4.size() > size6) {
                                    i24++;
                                }
                                arrayList8.add(wq7.d1(message5));
                            }
                        } else {
                            i4 = i6;
                            if (feedItem2 instanceof TL_feed.TL_feedItemMessageGroup) {
                                ArrayList<TLRPC.Message> arrayList11 = ((TL_feed.TL_feedItemMessageGroup) feedItem2).messages;
                                if (arrayList11 != null) {
                                    i25++;
                                    wq7.i0(tq7Var, arrayList11, new wc4(valueOf, i25, "preview"));
                                }
                                TLRPC.Message Y0 = wq7.Y0(arrayList11);
                                int size7 = arrayList4.size();
                                if (wq7Var.g0(tq7Var, Y0, i24)) {
                                    i5 = size5;
                                    if (arrayList4.size() > size7) {
                                        i24++;
                                    }
                                    if (Y0 != null) {
                                        arrayList8.add(wq7.d1(Y0));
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
                                        if (message7 != Y0) {
                                            wq7Var.g0(tq7Var, message7, i24);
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
                        wq7.q1(tq7Var);
                        wq7Var.h1(0);
                        sq7 sq7Var3 = tq7Var.g;
                        if (sq7Var3 != null) {
                            sq7Var3.g3.O(false);
                            if (z && i27 >= 0) {
                                tq7Var.g.f3.g1(i27 + i24, i2);
                            }
                            tq7Var.g.post(new zp7(wq7Var, (byte) 4));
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
                if (!(view instanceof nsb)) {
                    notificationsCustomSettingsActivity.q0(true);
                    return;
                }
                String M0 = of6.M0(iArr[Utilities.j(notificationsCustomSettingsActivity.getNotificationsSettings().getInt(str2, 0), iArr.length - 1, 0)], null);
                if (i28 >= 0 && i28 < arrayList13.size()) {
                    ((nu7) arrayList13.get(i28)).f = M0;
                }
                ((nsb) view).c(of6.M0(2131743255, "Vibrate"), M0, true, true);
                return;
            case 15:
                boolean[] zArr = (boolean[]) this.c;
                ow0 ow0Var = (ow0) this.d;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.e;
                int i29 = this.b;
                rv7.a = null;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                if (ow0Var != null) {
                    boolean z4 = ow0.R0;
                    try {
                        jSONObject = new JSONObject();
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    ow0Var.v("oauth_result_failed", jSONObject);
                }
                if (tL_messages_requestUrlAuth == null || TextUtils.isEmpty(tL_messages_requestUrlAuth.url)) {
                    return;
                }
                TLRPC.TL_messages_declineUrlAuth tL_messages_declineUrlAuth = new TLRPC.TL_messages_declineUrlAuth();
                tL_messages_declineUrlAuth.url = tL_messages_requestUrlAuth.url;
                ConnectionsManager.getInstance(i29).sendRequest(tL_messages_declineUrlAuth, null);
                return;
            case 16:
                axa axaVar = (axa) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                String str3 = (String) this.e;
                int i30 = this.b;
                axaVar.run();
                fy7.v(tL_starGiftUnique, of6.a0(null, null, 2131749465, str3));
                String str4 = tL_starGiftUnique.slug;
                if (TextUtils.isEmpty(str4)) {
                    return;
                }
                ol.e3(new vw1(i30, 0, 0L, str4, false), fy7.b[0]);
                return;
            case 17:
                PasskeysActivity passkeysActivity = (PasskeysActivity) this.c;
                TL_account.Passkey passkey = (TL_account.Passkey) this.d;
                String str5 = (String) this.e;
                int i31 = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(passkeysActivity.getParentActivity());
                alertDialog$Builder.a.S = of6.M0(2131747359, null);
                alertDialog$Builder.a.U = of6.M0(2131747360, null);
                alertDialog$Builder.j(of6.M0(2131751555, null), new mn((Object) passkeysActivity, (Object) passkey, (Object) str5, i31, (byte) 6));
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 18:
                Context context = (Context) this.c;
                int i32 = this.b;
                TL_account.registerPasskey registerpasskey = (TL_account.registerPasskey) this.d;
                iic iicVar = (iic) this.e;
                pd pdVar = new pd(3, null, context);
                pdVar.q(500L);
                pdVar.setOnCancelListener(new oq2(i32, ConnectionsManager.getInstance(i32).sendRequestTyped(registerpasskey, new pc(z3 ? 1 : 0), new le7(pdVar, iicVar, b2)), iicVar, b5));
                return;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                fr5 fr5Var = (fr5) this.d;
                int i33 = this.b;
                String str6 = (String) this.e;
                Drawable[] drawableArr = PhotoViewer.e9;
                try {
                    try {
                        ja4 ja4Var = new ja4(a.b);
                        ja4Var.g(0);
                        ja4Var.f(0);
                        ja4Var.b = false;
                        ka4Var = ja4Var.a();
                        if (ka4Var.c.k()) {
                            no3 no3Var = new no3((byte) 4);
                            Bitmap bitmap = fr5Var.c;
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            no3Var.d = bitmap;
                            od0 od0Var = (od0) no3Var.b;
                            od0Var.a = width;
                            od0Var.b = height;
                            od0Var.c = i33;
                            ol.d3(new rv6((Object) photoViewer, (Object) str6, ka4Var.h(no3Var).size() != 0, (byte) 13));
                        } else {
                            if (d21.a) {
                                ue4.d("face detection is not operational");
                            }
                            ol.d3(new ab8(photoViewer, fr5Var, str6, b4));
                        }
                    } catch (Throwable th4) {
                        if (0 != 0) {
                            r10.d();
                        }
                        throw th4;
                    }
                } catch (Exception e7) {
                    ue4.g(e7, true);
                    if (0 == 0) {
                        return;
                    }
                }
                ka4Var.d();
                return;
            case 20:
                vg8 vg8Var = (vg8) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                zl6 zl6Var3 = (zl6) this.e;
                b41.v(vg8Var.S2.E, null, frameLayout, zl6Var3.m(), zl6Var3.m() == 1 ? ((TLRPC.Dialog) zl6Var3.n(0)).id : 0L, this.b, -115203550, -1, 1500, false, null).j();
                return;
            case 21:
                qj.c0(this.b, (TLRPC.TL_error) this.c, (e) this.d, (TLRPC.TL_payments_assignPlayMarketTransaction) this.e, new Object[0]);
                return;
            case 22:
                ((p59) this.c).d1(this.b, (String) this.d, (String) this.e);
                return;
            case 23:
                p59 p59Var = (p59) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                int[] iArr2 = (int[]) this.e;
                int i34 = this.b;
                p59Var.W4 = false;
                if (p59Var.X4 == null) {
                    p59Var.X4 = bitmap2;
                    p59Var.Y4 = iArr2;
                    p59Var.Z4 = i34;
                    return;
                }
                return;
            case 24:
                a();
                return;
            case 25:
                z1a.c(((z1a) this.c).getContext(), this.b, ((w1a) this.d).a.g(), (rtb) this.e);
                return;
            case 26:
                g3a g3aVar = (g3a) this.c;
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
                g3aVar.getMessagesStorage().c2(message8.random_id, 0L, Integer.valueOf(message8.id), message8.id, messages_sentencryptedmessage.date, 0, 0);
                ol.d3(new p49(g3aVar, message8, i35, b3));
                return;
            case 27:
                b();
                return;
            case 28:
                c();
                return;
            default:
                gka gkaVar = (gka) this.c;
                int i36 = this.b;
                TLObject tLObject4 = (TLObject) this.d;
                String str7 = (String) this.e;
                HashMap hashMap = gkaVar.w;
                if (i36 != gkaVar.E) {
                    return;
                }
                gkaVar.y = 0;
                if (tLObject4 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject4;
                    yg7.s1(gkaVar.c).i4(webpagepreview.users, false);
                    yg7.s1(gkaVar.c).b4(webpagepreview.chats, false);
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
                            gkaVar.x = webPage;
                            gka.a(gkaVar.a[0], webPage, str7);
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPagePending) {
                            gkaVar.x = webPage;
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPageEmpty) {
                            gkaVar.x = null;
                            if (gkaVar.b != 0) {
                                gkaVar.b = (byte) 0;
                                fka fkaVar = gkaVar.I;
                                if (fkaVar != null) {
                                    ((wi3) fkaVar).f(0);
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

    public /* synthetic */ u76(kia kiaVar, gia giaVar, int i, ArrayList arrayList) {
        this.a = (byte) 28;
        this.c = kiaVar;
        this.e = giaVar;
        this.b = i;
        this.d = arrayList;
    }

    public /* synthetic */ u76(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ u76(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ u76(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
