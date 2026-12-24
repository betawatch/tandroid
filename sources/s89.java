// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_messages_search;
import org.telegram.tlgen.TLMethod_payments_deleteStarGiftCollection;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Components.d0;
import org.telegram.ui.Components.e0;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s89 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ s89(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    private final void a() {
        sbc sbcVar = (sbc) this.c;
        bj2 bj2Var = (bj2) this.d;
        int M = cn.M(120.0f);
        int M2 = cn.M(140.0f);
        cn.g3(new qxa((Object) sbcVar, (Object) bj2Var, this.b, (Object) r0c.c(cn.p, R.raw.default_pattern, M, M2, -16777216, 1), (byte) 14));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x08e3  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0933  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0976  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0981  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x09a1  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x09b8  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x09ad  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0978  */
    /* JADX WARN: Type inference failed for: r1v82, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String G;
        int size;
        int i;
        int size2;
        int i2;
        int i3;
        int size3;
        int M;
        float f;
        int i4;
        int i5;
        int i6;
        SQLiteCursor sQLiteCursor;
        TLRPC.messages_EmojiGroups messages_emojigroups;
        NativeByteBuffer byteBufferValue;
        byte b = 4;
        UndoView undoView = null;
        r14 = null;
        String str = null;
        UndoView undoView2 = null;
        SQLiteCursor sQLiteCursor2 = null;
        SQLiteCursor sQLiteCursor3 = null;
        int i7 = 0;
        switch (this.a) {
            case 0:
                e99 e99Var = (e99) this.c;
                vp9 vp9Var = (vp9) this.d;
                int i8 = this.b;
                if (vp9Var.b() == i8 && e99Var.e.Y2 == i8 && vp9Var.f == 2) {
                    e99Var.t(vp9Var, i8);
                    return;
                }
                return;
            case 1:
                dza dzaVar = (dza) this.c;
                int i9 = this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                ogb ogbVar = dzaVar.e;
                if (i9 != -1) {
                    int i10 = tL_starGiftCollection.collection_id;
                    int i11 = ogbVar.a;
                    int f2 = ogbVar.f(i10);
                    if (f2 != -1) {
                        TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) ogbVar.e.remove(f2);
                        ogbVar.h.remove(Integer.valueOf(tL_starGiftCollection2.collection_id));
                        TLMethod_payments_deleteStarGiftCollection tLMethod_payments_deleteStarGiftCollection = new TLMethod_payments_deleteStarGiftCollection();
                        tLMethod_payments_deleteStarGiftCollection.peer = pq7.v1(i11).m1(ogbVar.b);
                        tLMethod_payments_deleteStarGiftCollection.collection_id = tL_starGiftCollection2.collection_id;
                        ConnectionsManager.getInstance(i11).sendRequest(tLMethod_payments_deleteStarGiftCollection, null);
                    }
                    dzaVar.f(true);
                    y5d y5dVar = dzaVar.n;
                    if (i9 < ogbVar.d().size()) {
                        i9++;
                    }
                    y5dVar.f(-1, i9);
                    dzaVar.r();
                    return;
                }
                return;
            case 2:
                eh9.p((e) this.c, this.b + 1, (ch9) this.d);
                return;
            case 3:
                xk9 xk9Var = (xk9) this.c;
                int i12 = this.b;
                TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) this.d;
                int i13 = xk9Var.f;
                TextView textView = xk9Var.b;
                fi7 fi7Var = xk9Var.s;
                ImageView imageView = xk9Var.d;
                yg0 yg0Var = xk9Var.e;
                ArrayList arrayList = xk9Var.r;
                ArrayList arrayList2 = xk9Var.n;
                if (arrayList2.isEmpty() || arrayList2.size() < i12) {
                    G = xo6.G(i12, "ReactionsCount", new Object[0]);
                } else {
                    G = String.format(xo6.J0(i12, "Reacted"), i12 == arrayList2.size() ? String.valueOf(i12) : i12 + "/" + arrayList2.size());
                }
                if (xk9Var.getMeasuredWidth() > 0) {
                    xk9Var.w = xk9Var.getMeasuredWidth();
                }
                textView.setText(G);
                TLRPC.TL_messageReactions tL_messageReactions = fi7Var.k.reactions;
                if (tL_messageReactions != null && tL_messageReactions.results.size() == 1 && !tL_messages_messageReactionsList.reactions.isEmpty()) {
                    ArrayList arrayList3 = x57.e0(i13).h;
                    int size4 = arrayList3.size();
                    int i14 = 0;
                    while (i14 < size4) {
                        Object obj = arrayList3.get(i14);
                        i14++;
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction.reaction.equals(tL_messages_messageReactionsList.reactions.get(0).reaction)) {
                            yg0Var.o(xz5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", null, tL_availableReaction);
                            yg0Var.setVisibility(0);
                            yg0Var.setAlpha(0.0f);
                            yg0Var.animate().alpha(1.0f).start();
                            imageView.setVisibility(8);
                            ArrayList<TLRPC.User> arrayList4 = tL_messages_messageReactionsList.users;
                            size = arrayList4.size();
                            i = 0;
                            while (i < size) {
                                TLRPC.User user = arrayList4.get(i);
                                int i15 = i + 1;
                                TLRPC.User user2 = user;
                                TLRPC.Peer peer = fi7Var.k.from_id;
                                if (peer != null) {
                                    i6 = i15;
                                    if (user2.id != peer.user_id) {
                                        int i16 = i7;
                                        while (true) {
                                            if (i16 < arrayList.size()) {
                                                i5 = size;
                                                if (((wk9) arrayList.get(i16)).b != user2.id) {
                                                    i16++;
                                                    size = i5;
                                                }
                                            } else {
                                                i5 = size;
                                                arrayList.add(new wk9(0, user2));
                                            }
                                        }
                                    } else {
                                        i5 = size;
                                    }
                                } else {
                                    i5 = size;
                                    i6 = i15;
                                }
                                i = i6;
                                size = i5;
                                i7 = 0;
                            }
                            ArrayList<TLRPC.Chat> arrayList5 = tL_messages_messageReactionsList.chats;
                            size2 = arrayList5.size();
                            i2 = 0;
                            while (i2 < size2) {
                                TLRPC.Chat chat = arrayList5.get(i2);
                                i2++;
                                TLRPC.Chat chat2 = chat;
                                TLRPC.Peer peer2 = fi7Var.k.from_id;
                                if (peer2 != null && chat2.id != peer2.user_id) {
                                    while (true) {
                                        if (i4 < arrayList.size()) {
                                            i4 = ((wk9) arrayList.get(i4)).b != (-chat2.id) ? i4 + 1 : 0;
                                        } else {
                                            arrayList.add(new wk9(0, chat2));
                                        }
                                    }
                                }
                            }
                            pt4 pt4Var = xk9Var.a;
                            df0 df0Var = xk9Var.c;
                            xk9Var.setEnabled(arrayList.size() <= 0);
                            for (i3 = 0; i3 < 3; i3++) {
                                if (i3 < arrayList.size()) {
                                    df0Var.b(i3, i13, ((wk9) arrayList.get(i3)).a);
                                } else {
                                    df0Var.b(i3, i13, null);
                                }
                            }
                            size3 = arrayList.size();
                            if (size3 != 1) {
                                M = cn.M(24.0f);
                            } else {
                                if (size3 != 2) {
                                    f = 0.0f;
                                    if (xo6.a0) {
                                        f = cn.M(12.0f);
                                    }
                                    df0Var.setTranslationX(f);
                                    df0Var.a(false);
                                    textView.animate().alpha(1.0f).setDuration(220L).start();
                                    df0Var.animate().alpha(1.0f).setDuration(220L).start();
                                    pt4Var.animate().alpha(0.0f).setDuration(220L).setListener(new yp4(pt4Var)).start();
                                    return;
                                }
                                M = cn.M(12.0f);
                            }
                            f = M;
                            if (xo6.a0) {
                            }
                            df0Var.setTranslationX(f);
                            df0Var.a(false);
                            textView.animate().alpha(1.0f).setDuration(220L).start();
                            df0Var.animate().alpha(1.0f).setDuration(220L).start();
                            pt4Var.animate().alpha(0.0f).setDuration(220L).setListener(new yp4(pt4Var)).start();
                            return;
                        }
                    }
                }
                imageView.setVisibility(0);
                imageView.setAlpha(0.0f);
                imageView.animate().alpha(1.0f).start();
                ArrayList<TLRPC.User> arrayList42 = tL_messages_messageReactionsList.users;
                size = arrayList42.size();
                i = 0;
                while (i < size) {
                }
                ArrayList<TLRPC.Chat> arrayList52 = tL_messages_messageReactionsList.chats;
                size2 = arrayList52.size();
                i2 = 0;
                while (i2 < size2) {
                }
                pt4 pt4Var2 = xk9Var.a;
                df0 df0Var2 = xk9Var.c;
                xk9Var.setEnabled(arrayList.size() <= 0);
                while (i3 < 3) {
                }
                size3 = arrayList.size();
                if (size3 != 1) {
                }
                f = M;
                if (xo6.a0) {
                }
                df0Var2.setTranslationX(f);
                df0Var2.a(false);
                textView.animate().alpha(1.0f).setDuration(220L).start();
                df0Var2.animate().alpha(1.0f).setDuration(220L).start();
                pt4Var2.animate().alpha(0.0f).setDuration(220L).setListener(new yp4(pt4Var2)).start();
                return;
            case 4:
                e eVar = (e) this.c;
                int i17 = this.b;
                hw9 hw9Var = (hw9) this.d;
                d61.b0(eVar).c(xo6.M0(2131754481, null)).j();
                pq7.v1(i17).n0(false);
                cn.g3(hw9Var);
                return;
            case 5:
                Runnable runnable = (Runnable) this.c;
                d61 d61Var = (d61) this.d;
                int i18 = this.b;
                runnable.run();
                d61Var.c(xo6.M0(2131754481, null)).j();
                pq7.v1(i18).n0(false);
                return;
            case 6:
                j3a j3aVar = (j3a) this.c;
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.d;
                int i19 = this.b;
                m3a m = j3aVar.getGrid().m(pagetablecell);
                if (m != null) {
                    px9 px9Var = m.a;
                    px9Var.P();
                    px9Var.setSelection(Math.max(0, Math.min(i19, px9Var.length())));
                    return;
                }
                return;
            case 7:
                bga bgaVar = (bga) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                int i20 = this.b;
                message.send_state = 0;
                j38 notificationCenter = bgaVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(message.id);
                Integer valueOf2 = Integer.valueOf(message.id);
                Long valueOf3 = Long.valueOf(message.dialog_id);
                Integer valueOf4 = Integer.valueOf(i20);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message, valueOf3, 0L, valueOf4, bool);
                bgaVar.getNotificationCenter().k(22, Integer.valueOf(message.id), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i20), bool);
                bgaVar.getSendMessagesHelper().c0(message.id);
                bgaVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 8:
                gxa gxaVar = (gxa) this.c;
                int i21 = this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                exa exaVar = gxaVar.e;
                jxa jxaVar = gxaVar.O;
                if (i21 == gxaVar.r) {
                    gxaVar.b();
                    gxaVar.M = false;
                    gxaVar.w = i21;
                    if (gxaVar.s != i21) {
                        exaVar.b();
                    }
                    kwa kwaVar = jxaVar.z1;
                    gxa gxaVar2 = jxaVar.G1;
                    if (kwaVar.getAdapter() != gxaVar2) {
                        jxaVar.D0();
                        gxaVar2.f();
                    }
                    for (int i22 = 0; i22 < arrayList6.size(); i22++) {
                        TLObject tLObject = ((ywa) arrayList6.get(i22)).b;
                        if (tLObject instanceof TLRPC.User) {
                            pq7.v1(jxaVar.a).n4((TLRPC.User) tLObject, true, false);
                        } else if (tLObject instanceof TLRPC.Chat) {
                            pq7.v1(jxaVar.a).f4((TLRPC.Chat) tLObject, true);
                        }
                    }
                    Object[] objArr = !gxaVar.d.isEmpty() && arrayList6.isEmpty();
                    if (gxaVar.d.isEmpty()) {
                        arrayList6.isEmpty();
                    }
                    if (objArr != false) {
                        jxaVar.D0();
                    }
                    gxaVar.d = arrayList6;
                    exaVar.f(arrayList6, null);
                    int i23 = gxaVar.N;
                    if (gxaVar.b() != 0 || exaVar.e() || gxaVar.M) {
                        jxaVar.r2.b(i23);
                    } else {
                        jxaVar.K1.e(false, true);
                    }
                    gxaVar.f();
                    jxaVar.z0(true);
                    return;
                }
                return;
            case 9:
                a2b a2bVar = (a2b) this.c;
                a2bVar.N(this.b, (uo9) this.d, false);
                a2bVar.z1 = null;
                return;
            case 10:
                ((a2b) this.c).G0(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 11:
                e eVar2 = (e) this.c;
                mv6 mv6Var = (mv6) this.d;
                int i24 = this.b;
                if (eVar2 instanceof yx1) {
                    yx1 yx1Var = (yx1) eVar2;
                    yx1Var.o6();
                    undoView = yx1Var.R3;
                } else if (eVar2 instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar2).P;
                }
                if (undoView != null) {
                    if (mv6Var.m() == 1) {
                        undoView.m(((TLRPC.Dialog) mv6Var.n(0)).id, Integer.valueOf(i24), 53);
                        return;
                    } else {
                        undoView.k(0L, 53, Integer.valueOf(i24), Integer.valueOf(mv6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 12:
                m1b m1bVar = (m1b) this.c;
                int i25 = this.b;
                TLMethod_messages_search tLMethod_messages_search = (TLMethod_messages_search) this.d;
                if (i25 == m1bVar.I) {
                    m1bVar.H = ConnectionsManager.getInstance(m1bVar.d).sendRequest(tLMethod_messages_search, new n52(m1bVar, i25, b));
                    return;
                }
                return;
            case 13:
                m1b m1bVar2 = (m1b) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i26 = this.b;
                ArrayList arrayList7 = m1bVar2.h;
                int i27 = m1bVar2.d;
                if ((tLObject2 instanceof TLRPC.messages_Messages) && i26 == m1bVar2.I) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                    pq7.v1(i27).o4(messages_messages.users, false);
                    pq7.v1(i27).h4(messages_messages.chats, false);
                    et7.a0(i27).q1(messages_messages.users, messages_messages.chats, true, true);
                    for (int i28 = 0; i28 < messages_messages.messages.size(); i28++) {
                        fi7 fi7Var2 = new fi7(i27, messages_messages.messages.get(i28), false, true);
                        if (fi7Var2.J2()) {
                            fi7Var2.V2 = true;
                        }
                        fi7Var2.Y5(m1bVar2.x, true);
                        arrayList7.add(fi7Var2);
                    }
                    m1bVar2.w = messages_messages.count;
                    if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                        m1bVar2.s = arrayList7.size() >= messages_messages.count;
                    } else if (messages_messages instanceof TLRPC.TL_messages_messages) {
                        m1bVar2.s = true;
                    }
                    m1bVar2.G(false);
                    m1bVar2.r = false;
                    m1bVar2.H = -1;
                    return;
                }
                return;
            case 14:
                w6b w6bVar = (w6b) this.c;
                int i29 = this.b;
                eg2 eg2Var = (eg2) this.d;
                w6bVar.a1 = false;
                if (!w6bVar.X0 && w6bVar.Y0) {
                    w6bVar.y(true);
                    return;
                }
                w6bVar.o0 = w6bVar.h1[0];
                w6bVar.g();
                ix3.q(i29).v(eg2Var);
                w6bVar.E();
                w6bVar.t();
                return;
            case 15:
                ldb ldbVar = (ldb) this.c;
                int i30 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
                int[] iArr = ldbVar.c0;
                hdb hdbVar = ldbVar.f;
                fdb fdbVar = ldbVar.h;
                if (starGift != null) {
                    jdb jdbVar = new jdb(ldbVar.getContext());
                    jdbVar.a(starGift, false);
                    jdbVar.setRotation(180.0f);
                    fdbVar.f(i30, jdbVar);
                    jdbVar.setScaleX(0.5f);
                    jdbVar.setScaleY(0.5f);
                    jdbVar.setAlpha(0.0f);
                    ViewPropertyAnimator duration = jdbVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(520L);
                    m93 m93Var = m93.h;
                    ViewPropertyAnimator interpolator = duration.setInterpolator(m93Var);
                    interpolator.setUpdateListener(new mia(ldbVar, (byte) 16));
                    interpolator.start();
                    fdbVar.a[i30].setVisibility(8);
                    hdbVar.setVisibility(0);
                    hdbVar.setAlpha(0.0f);
                    hdbVar.animate().alpha(0.5f).setDuration(820L).setInterpolator(m93Var).start();
                    return;
                }
                FrameLayout frameLayout = new FrameLayout(ldbVar.getContext());
                yj9 yj9Var = new yj9(ldbVar.getContext());
                yj9Var.f(R.raw.gift_broken, 32, 32, null);
                frameLayout.addView(yj9Var, mgf.e(32, 32, 17));
                yj9Var.setScaleX(0.5f);
                yj9Var.setScaleY(0.5f);
                yj9Var.setAlpha(0.0f);
                yj9Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                ldbVar.q0 = yj9Var;
                frameLayout.setBackground(new zdb(cn.M(12.0f), l8c.q1(0.075f, -1)));
                fdbVar.a[i30].setVisibility(8);
                frameLayout.setRotation(180.0f);
                fdbVar.f(i30, frameLayout);
                ldbVar.J.a(iArr[2], iArr[3]);
                kdb kdbVar = ldbVar.b;
                int[] iArr2 = ldbVar.b0;
                kdbVar.a(iArr2[2], iArr2[3]);
                hdbVar.a(iArr[3], iArr[2]);
                return;
            case 16:
                ((zab) this.d).a(xo6.a0(null, null, 2131749924, fc.R0(this.b)), (ceb) this.c, Boolean.FALSE);
                return;
            case 17:
                ygb ygbVar = (ygb) this.c;
                int i31 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                boolean[] zArr = ygbVar.r;
                ArrayList[] arrayListArr = ygbVar.q;
                int i32 = ygbVar.a;
                ygbVar.t[i31] = false;
                if (tLObject3 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject3;
                    pq7.v1(i32).o4(starsStatus.users, false);
                    pq7.v1(i32).h4(starsStatus.chats, false);
                    arrayListArr[i31].addAll(starsStatus.history);
                    zArr[i31] = !arrayListArr[i31].isEmpty() || zArr[i31];
                    boolean[] zArr2 = ygbVar.u;
                    boolean z = (starsStatus.flags & 1) == 0;
                    zArr2[i31] = z;
                    ygbVar.s[i31] = z ? null : starsStatus.next_offset;
                    ygbVar.j0(starsStatus.balance);
                    j38.f(i32).k(j38.F3, new Object[0]);
                    return;
                }
                return;
            case 18:
                m31.u((Context) this.c, "https://" + pq7.v1(this.b).S2 + "/nft/" + ((String) this.d));
                return;
            case 19:
                ?? r1 = this.b;
                Integer num = (Integer) this.c;
                e eVar3 = (e) this.d;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = et7.a0(r1).b;
                        if (sQLiteDatabase != null) {
                            sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT data FROM emoji_groups WHERE type = ?", num);
                            try {
                                if (!sQLiteCursor.next() || (byteBufferValue = sQLiteCursor.byteBufferValue(0)) == null) {
                                    messages_emojigroups = null;
                                } else {
                                    messages_emojigroups = TLRPC.messages_EmojiGroups.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), true);
                                    byteBufferValue.reuse();
                                }
                                if (messages_emojigroups instanceof TLRPC.TL_messages_emojiGroups) {
                                    eVar3.a(Long.valueOf(r2.hash), (TLRPC.TL_messages_emojiGroups) messages_emojigroups);
                                } else {
                                    eVar3.a(0L, null);
                                }
                                sQLiteCursor2 = sQLiteCursor;
                            } catch (Exception e) {
                                e = e;
                                tk4.g(e, true);
                                eVar3.a(0L, null);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                    return;
                                }
                                return;
                            }
                        }
                        if (sQLiteCursor2 != null) {
                            sQLiteCursor2.dispose();
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        th = th;
                        sQLiteCursor3 = r1;
                        if (sQLiteCursor3 != null) {
                            sQLiteCursor3.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    sQLiteCursor = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (sQLiteCursor3 != null) {
                    }
                    throw th;
                }
                break;
            case 20:
                int i33 = this.b;
                TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups = (TLRPC.TL_messages_emojiGroups) this.c;
                Integer num2 = (Integer) this.d;
                try {
                    SQLiteDatabase sQLiteDatabase2 = et7.a0(i33).b;
                    if (sQLiteDatabase2 != null) {
                        if (tL_messages_emojiGroups == null) {
                            sQLiteDatabase2.executeFast("DELETE FROM emoji_groups WHERE type = " + num2).stepThis().dispose();
                        } else {
                            SQLitePreparedStatement executeFast = sQLiteDatabase2.executeFast("REPLACE INTO emoji_groups VALUES(?, ?)");
                            executeFast.requery();
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_messages_emojiGroups.getObjectSize());
                            tL_messages_emojiGroups.serializeToStream(nativeByteBuffer);
                            executeFast.bindInteger(1, num2.intValue());
                            executeFast.bindByteBuffer(2, nativeByteBuffer);
                            executeFast.step();
                            nativeByteBuffer.reuse();
                            executeFast.dispose();
                        }
                    }
                    return;
                } catch (Exception e3) {
                    tk4.g(e3, true);
                    return;
                }
            case 21:
                wnb wnbVar = (wnb) this.c;
                mv6 mv6Var2 = (mv6) this.d;
                int i34 = this.b;
                e eVar4 = wnbVar.T2.E1;
                if (eVar4 instanceof yx1) {
                    yx1 yx1Var2 = (yx1) eVar4;
                    yx1Var2.o6();
                    undoView2 = yx1Var2.R3;
                } else if (eVar4 instanceof ProfileActivity) {
                    undoView2 = ((ProfileActivity) eVar4).P;
                }
                if (undoView2 != null) {
                    if (mv6Var2.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) mv6Var2.n(0)).id, Integer.valueOf(i34), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i34), Integer.valueOf(mv6Var2.m()), null, null);
                        return;
                    }
                }
                return;
            case 22:
                TLObject tLObject4 = (TLObject) this.c;
                int i35 = this.b;
                st2 st2Var = (st2) this.d;
                if (tLObject4 instanceof TL_stories.TL_albums) {
                    ArrayList<TL_stories.TL_storyAlbum> arrayList8 = ((TL_stories.TL_albums) tLObject4).albums;
                    int size5 = arrayList8.size();
                    while (i7 < size5) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList8.get(i7);
                        i7++;
                        TL_stories.TL_storyAlbum tL_storyAlbum2 = tL_storyAlbum;
                        if (tL_storyAlbum2.album_id == i35) {
                            st2Var.a(tL_storyAlbum2);
                            return;
                        }
                    }
                }
                st2Var.a(null);
                return;
            case 23:
                cn.g3(new dk4(this.b, ((et7) this.c).k0(new ArrayList((HashSet) this.d))));
                return;
            case 24:
                cwb cwbVar = (cwb) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i36 = this.b;
                lwb lwbVar = cwbVar.d;
                bwb bwbVar = lwbVar.r0;
                int i37 = lwbVar.h;
                bwbVar.E0 = arrayList9;
                bwbVar.C0 = i37;
                bwbVar.setAdapter(null);
                bwbVar.setAdapter(bwbVar.D0);
                bwbVar.setCurrentItem(i36);
                bwbVar.G0 = true;
                return;
            case 25:
                izb izbVar = (izb) this.c;
                String str2 = (String) this.d;
                int i38 = this.b;
                ArrayList arrayList10 = new ArrayList(1);
                t57 t57Var = new t57();
                t57Var.a = str2;
                t57Var.b = null;
                arrayList10.add(t57Var);
                x57.e0(izbVar.a).R(arrayList10, 15, false, false, new qxa((Object) izbVar, i38, str2, (Object) arrayList10, (byte) 11));
                return;
            case 26:
                l4c l4cVar = (l4c) this.c;
                et7 et7Var = (et7) this.d;
                int i39 = this.b;
                ArrayList arrayList11 = new ArrayList();
                mv6 mv6Var3 = new mv6();
                mv6 mv6Var4 = new mv6();
                try {
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase3 = et7Var.b;
                    Locale locale = Locale.US;
                    SQLiteCursor queryFinalized = sQLiteDatabase3.queryFinalized("SELECT DISTINCT uid FROM media_v4 WHERE uid != 0 AND mid > 0 AND type = 4", new Object[0]);
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (!km3.B(longValue)) {
                            arrayList11.add(Long.valueOf(longValue));
                            if (km3.D(longValue)) {
                                arrayList12.add(Long.valueOf(longValue));
                            } else {
                                arrayList13.add(Long.valueOf(-longValue));
                            }
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList12.isEmpty()) {
                        ArrayList arrayList14 = new ArrayList();
                        et7Var.m0(arrayList12, arrayList14, false);
                        int size6 = arrayList14.size();
                        int i40 = 0;
                        while (i40 < size6) {
                            Object obj2 = arrayList14.get(i40);
                            i40++;
                            TLRPC.User user3 = (TLRPC.User) obj2;
                            mv6Var3.k(user3.id, user3);
                        }
                    }
                    if (!arrayList13.isEmpty()) {
                        ArrayList arrayList15 = new ArrayList();
                        et7Var.R(TextUtils.join(",", arrayList13), arrayList15);
                        int size7 = arrayList15.size();
                        while (i7 < size7) {
                            Object obj3 = arrayList15.get(i7);
                            i7++;
                            TLRPC.Chat chat3 = (TLRPC.Chat) obj3;
                            mv6Var4.k(chat3.id, chat3);
                        }
                    }
                } catch (Exception e4) {
                    tk4.g(e4, true);
                }
                cn.g3(new smb(l4cVar, i39, arrayList11, mv6Var3, mv6Var4));
                return;
            case 27:
                e0 e0Var = (e0) this.c;
                String str3 = (String) this.d;
                int i41 = this.b;
                d0 d0Var = e0Var.r.q1;
                try {
                    String lowerCase = str3.trim().toLowerCase();
                    if (lowerCase.length() == 0) {
                        e0Var.d = -1;
                        cn.g3(new qxa((Object) e0Var, e0Var.d, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 13));
                        return;
                    }
                    String S0 = xo6.D0().S0(lowerCase, true, false);
                    if (!lowerCase.equals(S0) && S0.length() != 0) {
                        str = S0;
                    }
                    int i42 = (str != null ? 1 : 0) + 1;
                    String[] strArr = new String[i42];
                    strArr[0] = lowerCase;
                    if (str != null) {
                        strArr[1] = str;
                    }
                    ArrayList arrayList16 = new ArrayList();
                    ArrayList arrayList17 = new ArrayList();
                    int size8 = d0Var.d.size();
                    for (int i43 = 0; i43 < size8; i43++) {
                        ArrayList arrayList18 = (ArrayList) d0Var.d.get(i43);
                        String c = tpf.c(((p9c) arrayList18.get(0)).e);
                        String lowerCase2 = c.toLowerCase();
                        int i44 = 0;
                        while (true) {
                            if (i44 < i42) {
                                String str4 = strArr[i44];
                                if (lowerCase2.contains(str4)) {
                                    arrayList16.add(arrayList18);
                                    arrayList17.add(e0.E(c, str4));
                                } else {
                                    i44++;
                                }
                            }
                        }
                    }
                    cn.g3(new qxa((Object) e0Var, i41, (Object) arrayList16, (Object) arrayList17, (byte) 13));
                    return;
                } catch (Exception e5) {
                    tk4.g(e5, true);
                    return;
                }
            case 28:
                a();
                return;
            default:
                ((cdc) this.c).b((short[]) this.d, this.b);
                return;
        }
    }

    public /* synthetic */ s89(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ s89(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
