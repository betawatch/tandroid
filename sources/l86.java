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
import org.json.JSONObject;
import org.telegram.SQLite.SQLiteCursor;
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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class l86 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ l86(int i, TLRPC.TL_error tL_error, e eVar, TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction) {
        this.a = (byte) 22;
        this.b = i;
        this.c = tL_error;
        this.d = eVar;
        this.e = tL_payments_assignPlayMarketTransaction;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:166:0x04fd  */
    /* JADX WARN: Type inference failed for: r8v0, types: [oa4] */
    /* JADX WARN: Type inference failed for: r8v2, types: [zz0] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        SQLiteCursor sQLiteCursor;
        TLObject tLObject;
        NativeByteBuffer byteBufferValue;
        JSONObject jSONObject;
        byte b = 6;
        byte b2 = 5;
        oa4 oa4Var = null;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                z86 z86Var = (z86) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                int i2 = this.b;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.e;
                ce9 ce9Var = z86Var.j1;
                ArrayList arrayList2 = z86Var.r2;
                arrayList2.clear();
                ArrayList arrayList3 = z86Var.q2;
                arrayList3.clear();
                arrayList2.addAll(arrayList);
                for (int i3 = 0; i3 < i2; i3++) {
                    arrayList3.add(tL_messages_inactiveChats.chats.get(i3));
                }
                z86Var.z2 = false;
                z86Var.A2.b(z86Var.e2 + 4);
                int i4 = 0;
                while (true) {
                    if (i4 >= ce9Var.getChildCount()) {
                        i = 0;
                    } else if (ce9Var.getChildAt(i4) instanceof x86) {
                        i = ce9Var.getChildAt(i4).getTop();
                    } else {
                        i4++;
                    }
                }
                z86Var.s1();
                if (z86Var.c2 >= 0 && i != 0) {
                    ((l96) ce9Var.getLayoutManager()).g1(z86Var.c2 + 1, i);
                }
                if (z86Var.D2 == null) {
                    z86Var.D2 = z86.a1(z86Var.Y1, z86Var.a);
                }
                int max = Math.max(arrayList3.size(), z86Var.D2.e);
                w86 w86Var = z86Var.o2;
                if (w86Var != null) {
                    w86Var.j(max, false);
                    z86Var.o2.setBagePosition(max / z86Var.D2.f);
                    w86 w86Var2 = z86Var.o2;
                    w86Var2.I = true;
                    w86Var2.requestLayout();
                    return;
                }
                return;
            case 1:
                ne6 ne6Var = (ne6) this.c;
                int i5 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if (ne6Var.w) {
                    return;
                }
                if (!ne6Var.F && i5 == ne6Var.E) {
                    if (tLObject2 instanceof Vector) {
                        if (((Vector) tLObject2).toIntArray().contains(Integer.valueOf(ne6Var.E))) {
                            ne6Var.v();
                        } else {
                            ne6Var.x();
                        }
                    } else if (tLObject2 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                        qh7.s1(ne6Var.e).k4(groupcall.users, false);
                        qh7.s1(ne6Var.e).d4(groupcall.chats, false);
                        ne6Var.s = groupcall.call;
                        yt7.f(ne6Var.e).k(yt7.H2, Long.valueOf(ne6Var.s.id));
                    } else if (tL_error != null) {
                        if ("GROUPCALL_JOIN_MISSING".equals(tL_error.text)) {
                            if4.b("[LivePlayer] received GROUPCALL_JOIN_MISSING on checkGroupCall => rejoining");
                            ul.e3(new le6(ne6Var, b));
                        } else if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            ul.e3(new le6(ne6Var, (byte) 7));
                        }
                    }
                }
                if (ne6Var.I) {
                    Runnable runnable = ne6Var.J;
                    if (runnable != null) {
                        ul.r(runnable);
                    }
                    le6 le6Var = new le6(ne6Var, (byte) 8);
                    ne6Var.J = le6Var;
                    ul.f3(le6Var, 4000L);
                    return;
                }
                return;
            case 2:
                ((fg6) this.c).f((cg6) this.d, null, true, this.b, (we7) this.e);
                return;
            case 3:
                yw6 yw6Var = (yw6) this.c;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
                String str = (String) this.e;
                int i6 = this.b;
                try {
                    if (tL_messages_stickerSet != null) {
                        SQLitePreparedStatement executeFast = yw6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_dice VALUES(?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_messages_stickerSet.getObjectSize());
                        tL_messages_stickerSet.serializeToStream(nativeByteBuffer);
                        executeFast.bindString(1, str);
                        executeFast.bindByteBuffer(2, nativeByteBuffer);
                        executeFast.bindInteger(3, i6);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = yw6Var.getMessagesStorage().b.executeFast("UPDATE stickers_dice SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i6);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 4:
                g47 g47Var = (g47) this.c;
                IBinder iBinder = (IBinder) this.d;
                int i7 = this.b;
                lha lhaVar = (lha) this.e;
                f27 f27Var = g47Var.b;
                f27Var.E0();
                l17 N = f27Var.N(iBinder);
                uu2 uu2Var = N != null ? (uu2) ((ht) f27Var.c).get(N) : null;
                r8 = uu2Var != null ? uu2Var.b : 0;
                if (r8 != 0) {
                    synchronized (r8.c) {
                        ofa ofaVar = (ofa) ((ht) r8.d).remove(Integer.valueOf(i7));
                        if (ofaVar != null) {
                            if (ofaVar.r.getClass() == lha.class) {
                                ofaVar.l(lhaVar);
                            } else {
                                vnd.f("SequencedFutureManager", "Type mismatch, expected " + ofaVar.r.getClass() + ", but was " + lha.class);
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                g47 g47Var2 = (g47) this.c;
                IBinder iBinder2 = (IBinder) this.d;
                c47 c47Var = (c47) this.e;
                int i8 = this.b;
                l17 N2 = g47Var2.b.N(iBinder2);
                if (N2 != null) {
                    c47Var.a(N2, i8);
                    return;
                }
                return;
            case 6:
                ((qh7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getReplies) this.d, (TLRPC.TL_error) this.e);
                return;
            case 7:
                ((qh7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 8:
                ((qh7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getPeerDialogs) this.d, (TLRPC.TL_error) this.e);
                return;
            case 9:
                ((qh7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getSavedHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 10:
                qh7 qh7Var = (qh7) this.c;
                qm6 qm6Var = (qm6) this.d;
                qm6 qm6Var2 = (qm6) this.e;
                int i9 = this.b;
                qh7Var.O1 = false;
                if (qm6Var == null && qm6Var2 == null) {
                    qh7Var.P1 = 0;
                    qh7Var.Q1 = null;
                    qh7Var.R1 = null;
                    return;
                }
                qh7Var.P1 = i9;
                qh7Var.Q1 = qm6Var;
                qh7Var.R1 = qm6Var2;
                if (qh7Var.S1 != null) {
                    Utilities.d.a(qh7Var.S1);
                    qh7Var.S1 = null;
                }
                if (qh7Var.G(false)) {
                    return;
                }
                qh7Var.S1 = new ef7(qh7Var, b2);
                Utilities.d.c(qh7Var.S1, Math.abs(qh7Var.getConnectionsManager().getCurrentTime() - qh7Var.P1) * 1000);
                return;
            case 11:
                qh7 qh7Var2 = (qh7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i10 = this.b;
                tg7 tg7Var = (tg7) this.e;
                if (!(tLObject3 instanceof TL_chatlists.TL_chatlists_chatlistUpdates)) {
                    tg7Var.a = false;
                    return;
                }
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (TL_chatlists.TL_chatlists_chatlistUpdates) tLObject3;
                qh7Var2.d4(tL_chatlists_chatlistUpdates.chats, false);
                qh7Var2.k4(tL_chatlists_chatlistUpdates.users, false);
                SparseArray sparseArray = qh7Var2.f0;
                tg7 tg7Var2 = new tg7();
                tg7Var2.a = false;
                tg7Var2.b = System.currentTimeMillis();
                tg7Var2.c = tL_chatlists_chatlistUpdates;
                sparseArray.put(i10, tg7Var2);
                qh7Var2.getNotificationCenter().k(yt7.E5, Integer.valueOf(i10));
                return;
            case 12:
                gk7 gk7Var = (gk7) this.c;
                int i11 = this.b;
                String str2 = (String) this.d;
                RequestDelegate requestDelegate = (RequestDelegate) this.e;
                try {
                    gk7Var.b.executeFast("DELETE FROM botcache WHERE date < " + i11).stepThis().dispose();
                    sQLiteCursor = gk7Var.b.queryFinalized("SELECT data FROM botcache WHERE id = ?", str2);
                    try {
                        try {
                            if (sQLiteCursor.next()) {
                                try {
                                    byteBufferValue = sQLiteCursor.byteBufferValue(0);
                                } catch (Exception e2) {
                                    e = e2;
                                    tLObject = null;
                                }
                                if (byteBufferValue != null) {
                                    int readInt32 = byteBufferValue.readInt32(false);
                                    tLObject = readInt32 == 911761060 ? TLRPC.TL_messages_botCallbackAnswer.TLdeserialize(byteBufferValue, readInt32, false) : TLRPC.messages_BotResults.TLdeserialize(byteBufferValue, readInt32, false);
                                    try {
                                        try {
                                            byteBufferValue.reuse();
                                        } catch (Exception e3) {
                                            e = e3;
                                            try {
                                                gk7Var.p(e, true);
                                                sQLiteCursor.dispose();
                                                requestDelegate.run(tLObject, null);
                                                return;
                                            } catch (Exception e4) {
                                                e = e4;
                                                gk7Var.p(e, true);
                                                requestDelegate.run(tLObject, null);
                                                if (sQLiteCursor != null) {
                                                    sQLiteCursor.dispose();
                                                    return;
                                                }
                                                return;
                                            }
                                        }
                                        sQLiteCursor.dispose();
                                        requestDelegate.run(tLObject, null);
                                        return;
                                    } catch (Throwable th) {
                                        th = th;
                                        requestDelegate.run(tLObject, null);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        throw th;
                                    }
                                }
                            }
                            tLObject = null;
                            sQLiteCursor.dispose();
                            requestDelegate.run(tLObject, null);
                            return;
                        } catch (Exception e5) {
                            e = e5;
                            tLObject = null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        tLObject = null;
                        requestDelegate.run(tLObject, null);
                        if (sQLiteCursor != null) {
                        }
                        throw th;
                    }
                } catch (Exception e6) {
                    e = e6;
                    sQLiteCursor = null;
                    tLObject = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteCursor = null;
                    tLObject = null;
                }
            case 13:
                ((rr7) this.c).g1((TLObject) this.d, (nr7) this.e, this.b);
                return;
            case 14:
                TLObject tLObject4 = (TLObject) this.c;
                int i12 = this.b;
                TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = (TL_feed.TL_feed_setInterestCategories) this.d;
                ps7 ps7Var = (ps7) this.e;
                boolean z = tLObject4 instanceof TLRPC.TL_boolTrue;
                if (z) {
                    ArrayList<Integer> arrayList4 = tL_feed_setInterestCategories.category_ids;
                    TL_feed.TL_interestCategories f = ks7.f(i12);
                    if (f != null) {
                        f.selected = new ArrayList<>(arrayList4);
                        ks7.e(i12).r(i12);
                    }
                }
                ps7Var.a(Boolean.valueOf(z));
                return;
            case 15:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.c;
                View view = (View) this.d;
                String str3 = (String) this.e;
                int i13 = this.b;
                ArrayList arrayList5 = notificationsCustomSettingsActivity.J;
                int[] iArr = notificationsCustomSettingsActivity.E;
                if (!(view instanceof iub)) {
                    notificationsCustomSettingsActivity.q0(true);
                    return;
                }
                String M0 = fg6.M0(iArr[Utilities.j(notificationsCustomSettingsActivity.getNotificationsSettings().getInt(str3, 0), iArr.length - 1, 0)], null);
                if (i13 >= 0 && i13 < arrayList5.size()) {
                    ((fw7) arrayList5.get(i13)).f = M0;
                }
                ((iub) view).c(fg6.M0(2131743211, "Vibrate"), M0, true, true);
                return;
            case 16:
                boolean[] zArr = (boolean[]) this.c;
                uw0 uw0Var = (uw0) this.d;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.e;
                int i14 = this.b;
                ix7.a = null;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                if (uw0Var != null) {
                    boolean z2 = uw0.R0;
                    try {
                        jSONObject = new JSONObject();
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    uw0Var.v("oauth_result_failed", jSONObject);
                }
                if (tL_messages_requestUrlAuth == null || TextUtils.isEmpty(tL_messages_requestUrlAuth.url)) {
                    return;
                }
                TLRPC.TL_messages_declineUrlAuth tL_messages_declineUrlAuth = new TLRPC.TL_messages_declineUrlAuth();
                tL_messages_declineUrlAuth.url = tL_messages_requestUrlAuth.url;
                ConnectionsManager.getInstance(i14).sendRequest(tL_messages_declineUrlAuth, null);
                return;
            case 17:
                yya yyaVar = (yya) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                String str4 = (String) this.e;
                int i15 = this.b;
                yyaVar.run();
                wz7.w(tL_starGiftUnique, fg6.a0(null, null, 2131749466, str4));
                String str5 = tL_starGiftUnique.slug;
                if (TextUtils.isEmpty(str5)) {
                    return;
                }
                ul.f3(new ax1(i15, 0, 0L, str5, false), wz7.b[0]);
                return;
            case 18:
                PasskeysActivity passkeysActivity = (PasskeysActivity) this.c;
                TL_account.Passkey passkey = (TL_account.Passkey) this.d;
                String str6 = (String) this.e;
                int i16 = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(passkeysActivity.getParentActivity());
                alertDialog$Builder.a.S = fg6.M0(2131747320, null);
                alertDialog$Builder.a.U = fg6.M0(2131747321, null);
                alertDialog$Builder.j(fg6.M0(2131751556, null), new sn((Object) passkeysActivity, (Object) passkey, (Object) str6, i16, (byte) 6));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 19:
                Context context = (Context) this.c;
                int i17 = this.b;
                TL_account.registerPasskey registerpasskey = (TL_account.registerPasskey) this.d;
                fkc fkcVar = (fkc) this.e;
                wd wdVar = new wd(3, null, context);
                wdVar.t(500L);
                wdVar.setOnCancelListener(new tq2(i17, ConnectionsManager.getInstance(i17).sendRequestTyped(registerpasskey, new sc(r10 ? (byte) 1 : (byte) 0), new ff7(wdVar, fkcVar, b)), fkcVar, b3));
                return;
            case 20:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                vr5 vr5Var = (vr5) this.d;
                int i18 = this.b;
                String str7 = (String) this.e;
                Drawable[] drawableArr = PhotoViewer.e9;
                try {
                    try {
                        na4 na4Var = new na4(a.b);
                        na4Var.g(0);
                        na4Var.f(0);
                        na4Var.b = false;
                        oa4Var = na4Var.a();
                        if (oa4Var.c.k()) {
                            uo3 uo3Var = new uo3((byte) 4);
                            Bitmap bitmap = vr5Var.c;
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            uo3Var.d = bitmap;
                            ud0 ud0Var = (ud0) uo3Var.b;
                            ud0Var.a = width;
                            ud0Var.b = height;
                            ud0Var.c = i18;
                            ul.e3(new jw6((Object) photoViewer, (Object) str7, oa4Var.h(uo3Var).size() != 0, (byte) 14));
                        } else {
                            if (j21.a) {
                                if4.d("face detection is not operational");
                            }
                            ul.e3(new ic8(photoViewer, vr5Var, str7, b2));
                        }
                    } catch (Exception e7) {
                        if4.g(e7, true);
                        if (0 == 0) {
                            return;
                        }
                    }
                    oa4Var.d();
                    return;
                } catch (Throwable th4) {
                    if (0 != 0) {
                        r8.d();
                    }
                    throw th4;
                }
            case 21:
                ki8 ki8Var = (ki8) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                qm6 qm6Var3 = (qm6) this.e;
                h41.v(ki8Var.S2.E, null, frameLayout, qm6Var3.m(), qm6Var3.m() == 1 ? ((TLRPC.Dialog) qm6Var3.n(0)).id : 0L, this.b, -115203550, -1, 1500, false, null).j();
                return;
            case 22:
                xj.c0(this.b, (TLRPC.TL_error) this.c, (e) this.d, (TLRPC.TL_payments_assignPlayMarketTransaction) this.e, new Object[0]);
                return;
            case 23:
                ((i79) this.c).d1(this.b, (String) this.d, (String) this.e);
                return;
            case 24:
                i79 i79Var = (i79) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                int[] iArr2 = (int[]) this.e;
                int i19 = this.b;
                i79Var.W4 = false;
                if (i79Var.X4 == null) {
                    i79Var.X4 = bitmap2;
                    i79Var.Y4 = iArr2;
                    i79Var.Z4 = i19;
                    return;
                }
                return;
            case 25:
                d89 d89Var = (d89) this.c;
                ArrayList arrayList6 = d89Var.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                String str8 = (String) this.e;
                int i20 = this.b;
                int i21 = d89Var.a;
                if ((message.flags & TLObject.FLAG_30) != 0) {
                    c89 c = d89Var.c(message.quick_reply_shortcut_id);
                    if (c == null) {
                        c89 c89Var = new c89();
                        c89Var.a = message.quick_reply_shortcut_id;
                        c89Var.d = message.id;
                        k97 k97Var = new k97(i21, message, false, true);
                        c89Var.e = k97Var;
                        k97Var.r0(false);
                        if (str8 != null) {
                            c89Var.b = str8;
                            d89Var.a(str8);
                        }
                        c89Var.e.l(i20, str8);
                        c89Var.f = 1;
                        arrayList6.add(c89Var);
                        for (int i22 = 0; i22 < arrayList6.size(); i22++) {
                            ((c89) arrayList6.get(i22)).c = i22;
                        }
                        gk7 a0 = gk7.a0(i21);
                        a0.a.b(new zy8(a0, c89Var, (byte) 17));
                        yt7.f(i21).k(yt7.H1, new Object[0]);
                    } else {
                        int i23 = c.d;
                        int i24 = message.id;
                        if (i23 == i24) {
                            c.d = i24;
                            k97 k97Var2 = new k97(i21, message, false, true);
                            c.e = k97Var2;
                            k97Var2.r0(false);
                            d89Var.l();
                            yt7.f(i21).k(yt7.H1, new Object[0]);
                        } else if ((message.flags & 32768) == 0) {
                            c.f++;
                            d89Var.l();
                            yt7.f(i21).k(yt7.H1, new Object[0]);
                        }
                    }
                }
                if (str8 == null && i20 == 0) {
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(message);
                    gk7.a0(i21).l1(arrayList7, true, true, false, ss3.q(i21).l(), false, 5, message.quick_reply_shortcut_id);
                    long e8 = uic.h(i21).e();
                    ArrayList arrayList8 = new ArrayList();
                    arrayList8.add(new k97(i21, message, true, true));
                    qh7.s1(i21).A5(5, e8, arrayList8);
                    return;
                }
                return;
            case 26:
                r3a.c(((r3a) this.c).getContext(), this.b, ((o3a) this.d).a.g(), (nvb) this.e);
                return;
            case 27:
                z4a z4aVar = (z4a) this.c;
                TLRPC.Message message2 = (TLRPC.Message) this.d;
                TLRPC.messages_SentEncryptedMessage messages_sentencryptedmessage = (TLRPC.messages_SentEncryptedMessage) this.e;
                int i25 = this.b;
                TLRPC.MessageAction messageAction = message2.action;
                if (messageAction instanceof TLRPC.TL_messageEncryptedAction) {
                    TLRPC.DecryptedMessageAction decryptedMessageAction = messageAction.encryptedAction;
                    if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) && !(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                        messages_sentencryptedmessage.date = 0;
                    }
                }
                z4aVar.getMessagesStorage().d2(message2.random_id, 0L, Integer.valueOf(message2.id), message2.id, messages_sentencryptedmessage.date, 0, 0);
                ul.e3(new j69(z4aVar, message2, i25, b2));
                return;
            case 28:
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                cv0 cv0Var = (cv0) this.d;
                int i26 = this.b;
                TLRPC.User user = (TLRPC.User) this.e;
                if (userFull == null) {
                    cv0Var.a(Boolean.FALSE, "cancelled");
                    return;
                } else {
                    tja.b(i26, user, userFull, cv0Var);
                    return;
                }
            default:
                dka dkaVar = (dka) this.c;
                zja zjaVar = (zja) this.e;
                int i27 = this.b;
                ArrayList arrayList9 = (ArrayList) this.d;
                ArrayList arrayList10 = dkaVar.c;
                boolean z3 = zjaVar != null;
                dkaVar.d = z3;
                if (!z3 || i27 < 0 || i27 >= arrayList10.size()) {
                    dkaVar.i = arrayList9;
                } else {
                    dkaVar.a++;
                    ((cka) arrayList10.get(i27)).c++;
                    dkaVar.g.edit().putInt(to9.k(i27, "score"), ((cka) arrayList10.get(i27)).c).putInt("scoreall", dkaVar.a).apply();
                    dkaVar.i = null;
                }
                dkaVar.e.a(zjaVar);
                return;
        }
    }

    public /* synthetic */ l86(dka dkaVar, zja zjaVar, int i, ArrayList arrayList) {
        this.a = (byte) 29;
        this.c = dkaVar;
        this.e = zjaVar;
        this.b = i;
        this.d = arrayList;
    }

    public /* synthetic */ l86(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ l86(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ l86(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
