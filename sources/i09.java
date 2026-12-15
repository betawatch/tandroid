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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Components.c0;
import org.telegram.ui.Components.d0;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ i09(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    private final void a() {
        a1c a1cVar = (a1c) this.c;
        ug2 ug2Var = (ug2) this.d;
        int M = bm.M(120.0f);
        int M2 = bm.M(140.0f);
        bm.f3(new mla((Object) a1cVar, (Object) ug2Var, this.b, (Object) bqb.c(bm.p, R.raw.default_pattern, M, M2, -16777216, 1), (byte) 14));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x08e4  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0934  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0977  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0982  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x09a2  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x09b9  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x09ae  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0979  */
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
                v09 v09Var = (v09) this.c;
                bh9 bh9Var = (bh9) this.d;
                int i8 = this.b;
                if (bh9Var.b() == i8 && v09Var.f.V2 == i8 && bh9Var.f == 2) {
                    v09Var.t(bh9Var, i8);
                    return;
                }
                return;
            case 1:
                ipa ipaVar = (ipa) this.c;
                int i9 = this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                q6b q6bVar = ipaVar.e;
                if (i9 != -1) {
                    int i10 = tL_starGiftCollection.collection_id;
                    int i11 = q6bVar.a;
                    int f2 = q6bVar.f(i10);
                    if (f2 != -1) {
                        TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) q6bVar.e.remove(f2);
                        q6bVar.h.remove(Integer.valueOf(tL_starGiftCollection2.collection_id));
                        TL_stars.deleteStarGiftCollection deletestargiftcollection = new TL_stars.deleteStarGiftCollection();
                        deletestargiftcollection.peer = ij7.s1(i11).j1(q6bVar.b);
                        deletestargiftcollection.collection_id = tL_starGiftCollection2.collection_id;
                        ConnectionsManager.getInstance(i11).sendRequest(deletestargiftcollection, null);
                    }
                    ipaVar.f(true);
                    usc uscVar = ipaVar.n;
                    if (i9 < q6bVar.d().size()) {
                        i9++;
                    }
                    uscVar.f(-1, i9);
                    ipaVar.r();
                    return;
                }
                return;
            case 2:
                j89.p((e) this.c, this.b + 1, (h89) this.d);
                return;
            case 3:
                ac9 ac9Var = (ac9) this.c;
                int i12 = this.b;
                TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) this.d;
                int i13 = ac9Var.f;
                TextView textView = ac9Var.b;
                xa7 xa7Var = ac9Var.s;
                ImageView imageView = ac9Var.d;
                mf0 mf0Var = ac9Var.e;
                ArrayList arrayList = ac9Var.r;
                ArrayList arrayList2 = ac9Var.n;
                if (arrayList2.isEmpty() || arrayList2.size() < i12) {
                    G = fi6.G(i12, "ReactionsCount", new Object[0]);
                } else {
                    G = String.format(fi6.J0(i12, "Reacted"), i12 == arrayList2.size() ? String.valueOf(i12) : i12 + "/" + arrayList2.size());
                }
                if (ac9Var.getMeasuredWidth() > 0) {
                    ac9Var.w = ac9Var.getMeasuredWidth();
                }
                textView.setText(G);
                TLRPC.TL_messageReactions tL_messageReactions = xa7Var.k.reactions;
                if (tL_messageReactions != null && tL_messageReactions.results.size() == 1 && !tL_messages_messageReactionsList.reactions.isEmpty()) {
                    ArrayList arrayList3 = my6.d0(i13).h;
                    int size4 = arrayList3.size();
                    int i14 = 0;
                    while (i14 < size4) {
                        Object obj = arrayList3.get(i14);
                        i14++;
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction.reaction.equals(tL_messages_messageReactionsList.reactions.get(0).reaction)) {
                            mf0Var.o(qt5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", null, tL_availableReaction);
                            mf0Var.setVisibility(0);
                            mf0Var.setAlpha(0.0f);
                            mf0Var.animate().alpha(1.0f).start();
                            imageView.setVisibility(8);
                            ArrayList<TLRPC.User> arrayList4 = tL_messages_messageReactionsList.users;
                            size = arrayList4.size();
                            i = 0;
                            while (i < size) {
                                TLRPC.User user = arrayList4.get(i);
                                int i15 = i + 1;
                                TLRPC.User user2 = user;
                                TLRPC.Peer peer = xa7Var.k.from_id;
                                if (peer != null) {
                                    i6 = i15;
                                    if (user2.id != peer.user_id) {
                                        int i16 = i7;
                                        while (true) {
                                            if (i16 < arrayList.size()) {
                                                i5 = size;
                                                if (((zb9) arrayList.get(i16)).b != user2.id) {
                                                    i16++;
                                                    size = i5;
                                                }
                                            } else {
                                                i5 = size;
                                                arrayList.add(new zb9(0, user2));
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
                                TLRPC.Peer peer2 = xa7Var.k.from_id;
                                if (peer2 != null && chat2.id != peer2.user_id) {
                                    while (true) {
                                        if (i4 < arrayList.size()) {
                                            i4 = ((zb9) arrayList.get(i4)).b != (-chat2.id) ? i4 + 1 : 0;
                                        } else {
                                            arrayList.add(new zb9(0, chat2));
                                        }
                                    }
                                }
                            }
                            oo4 oo4Var = ac9Var.a;
                            sd0 sd0Var = ac9Var.c;
                            ac9Var.setEnabled(arrayList.size() <= 0);
                            for (i3 = 0; i3 < 3; i3++) {
                                if (i3 < arrayList.size()) {
                                    sd0Var.b(i3, i13, ((zb9) arrayList.get(i3)).a);
                                } else {
                                    sd0Var.b(i3, i13, null);
                                }
                            }
                            size3 = arrayList.size();
                            if (size3 != 1) {
                                M = bm.M(24.0f);
                            } else {
                                if (size3 != 2) {
                                    f = 0.0f;
                                    if (fi6.a0) {
                                        f = bm.M(12.0f);
                                    }
                                    sd0Var.setTranslationX(f);
                                    sd0Var.a(false);
                                    textView.animate().alpha(1.0f).setDuration(220L).start();
                                    sd0Var.animate().alpha(1.0f).setDuration(220L).start();
                                    oo4Var.animate().alpha(0.0f).setDuration(220L).setListener(new dj4(oo4Var)).start();
                                    return;
                                }
                                M = bm.M(12.0f);
                            }
                            f = M;
                            if (fi6.a0) {
                            }
                            sd0Var.setTranslationX(f);
                            sd0Var.a(false);
                            textView.animate().alpha(1.0f).setDuration(220L).start();
                            sd0Var.animate().alpha(1.0f).setDuration(220L).start();
                            oo4Var.animate().alpha(0.0f).setDuration(220L).setListener(new dj4(oo4Var)).start();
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
                oo4 oo4Var2 = ac9Var.a;
                sd0 sd0Var2 = ac9Var.c;
                ac9Var.setEnabled(arrayList.size() <= 0);
                while (i3 < 3) {
                }
                size3 = arrayList.size();
                if (size3 != 1) {
                }
                f = M;
                if (fi6.a0) {
                }
                sd0Var2.setTranslationX(f);
                sd0Var2.a(false);
                textView.animate().alpha(1.0f).setDuration(220L).start();
                sd0Var2.animate().alpha(1.0f).setDuration(220L).start();
                oo4Var2.animate().alpha(0.0f).setDuration(220L).setListener(new dj4(oo4Var2)).start();
                return;
            case 4:
                e eVar = (e) this.c;
                int i17 = this.b;
                ty9 ty9Var = (ty9) this.d;
                m41.b0(eVar).c(fi6.M0(2131754481, null)).j();
                ij7.s1(i17).n0(false);
                bm.f3(ty9Var);
                return;
            case 5:
                Runnable runnable = (Runnable) this.c;
                m41 m41Var = (m41) this.d;
                int i18 = this.b;
                runnable.run();
                m41Var.c(fi6.M0(2131754481, null)).j();
                ij7.s1(i18).n0(false);
                return;
            case 6:
                pu9 pu9Var = (pu9) this.c;
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.d;
                int i19 = this.b;
                su9 m = pu9Var.getGrid().m(pagetablecell);
                if (m != null) {
                    vo9 vo9Var = m.a;
                    vo9Var.P();
                    vo9Var.setSelection(Math.max(0, Math.min(i19, vo9Var.length())));
                    return;
                }
                return;
            case 7:
                p6a p6aVar = (p6a) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                int i20 = this.b;
                message.send_state = 0;
                ov7 notificationCenter = p6aVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(message.id);
                Integer valueOf2 = Integer.valueOf(message.id);
                Long valueOf3 = Long.valueOf(message.dialog_id);
                Integer valueOf4 = Integer.valueOf(i20);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message, valueOf3, 0L, valueOf4, bool);
                p6aVar.getNotificationCenter().k(22, Integer.valueOf(message.id), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i20), bool);
                p6aVar.getSendMessagesHelper().c0(message.id);
                p6aVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 8:
                nna nnaVar = (nna) this.c;
                int i21 = this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                lna lnaVar = nnaVar.e;
                qna qnaVar = nnaVar.L;
                if (i21 == nnaVar.r) {
                    nnaVar.b();
                    nnaVar.J = false;
                    nnaVar.w = i21;
                    if (nnaVar.s != i21) {
                        lnaVar.b();
                    }
                    qma qmaVar = qnaVar.w1;
                    nna nnaVar2 = qnaVar.D1;
                    if (qmaVar.getAdapter() != nnaVar2) {
                        qnaVar.C0();
                        nnaVar2.f();
                    }
                    for (int i22 = 0; i22 < arrayList6.size(); i22++) {
                        TLObject tLObject = ((ena) arrayList6.get(i22)).b;
                        if (tLObject instanceof TLRPC.User) {
                            ij7.s1(qnaVar.a).j4((TLRPC.User) tLObject, true, false);
                        } else if (tLObject instanceof TLRPC.Chat) {
                            ij7.s1(qnaVar.a).b4((TLRPC.Chat) tLObject, true);
                        }
                    }
                    Object[] objArr = !nnaVar.d.isEmpty() && arrayList6.isEmpty();
                    if (nnaVar.d.isEmpty()) {
                        arrayList6.isEmpty();
                    }
                    if (objArr != false) {
                        qnaVar.C0();
                    }
                    nnaVar.d = arrayList6;
                    lnaVar.f(arrayList6, null);
                    int i23 = nnaVar.K;
                    if (nnaVar.b() != 0 || lnaVar.e() || nnaVar.J) {
                        qnaVar.o2.b(i23);
                    } else {
                        qnaVar.H1.e(false, true);
                    }
                    nnaVar.f();
                    qnaVar.y0(true);
                    return;
                }
                return;
            case 9:
                nsa nsaVar = (nsa) this.c;
                nsaVar.N(this.b, (ag9) this.d, false);
                nsaVar.O1 = null;
                return;
            case 10:
                ((nsa) this.c).E0(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 11:
                e eVar2 = (e) this.c;
                ro6 ro6Var = (ro6) this.d;
                int i24 = this.b;
                if (eVar2 instanceof gw1) {
                    gw1 gw1Var = (gw1) eVar2;
                    gw1Var.h6();
                    undoView = gw1Var.N3;
                } else if (eVar2 instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar2).M;
                }
                if (undoView != null) {
                    if (ro6Var.m() == 1) {
                        undoView.m(((TLRPC.Dialog) ro6Var.n(0)).id, Integer.valueOf(i24), 53);
                        return;
                    } else {
                        undoView.k(0L, 53, Integer.valueOf(i24), Integer.valueOf(ro6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 12:
                zra zraVar = (zra) this.c;
                int i25 = this.b;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) this.d;
                if (i25 == zraVar.F) {
                    zraVar.E = ConnectionsManager.getInstance(zraVar.d).sendRequest(tL_messages_search, new o32(zraVar, i25, b));
                    return;
                }
                return;
            case 13:
                zra zraVar2 = (zra) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i26 = this.b;
                ArrayList arrayList7 = zraVar2.h;
                int i27 = zraVar2.d;
                if ((tLObject2 instanceof TLRPC.messages_Messages) && i26 == zraVar2.F) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                    ij7.s1(i27).k4(messages_messages.users, false);
                    ij7.s1(i27).d4(messages_messages.chats, false);
                    wl7.a0(i27).p1(messages_messages.users, messages_messages.chats, true, true);
                    for (int i28 = 0; i28 < messages_messages.messages.size(); i28++) {
                        xa7 xa7Var2 = new xa7(i27, messages_messages.messages.get(i28), false, true);
                        if (xa7Var2.B2()) {
                            xa7Var2.T2 = true;
                        }
                        xa7Var2.O5(zraVar2.x, true);
                        arrayList7.add(xa7Var2);
                    }
                    zraVar2.w = messages_messages.count;
                    if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                        zraVar2.s = arrayList7.size() >= messages_messages.count;
                    } else if (messages_messages instanceof TLRPC.TL_messages_messages) {
                        zraVar2.s = true;
                    }
                    zraVar2.G(false);
                    zraVar2.r = false;
                    zraVar2.E = -1;
                    return;
                }
                return;
            case 14:
                xwa xwaVar = (xwa) this.c;
                int i29 = this.b;
                yd2 yd2Var = (yd2) this.d;
                xwaVar.Z0 = false;
                if (!xwaVar.W0 && xwaVar.X0) {
                    xwaVar.y(true);
                    return;
                }
                xwaVar.n0 = xwaVar.g1[0];
                xwaVar.g();
                it3.q(i29).v(yd2Var);
                xwaVar.E();
                xwaVar.t();
                return;
            case 15:
                n3b n3bVar = (n3b) this.c;
                int i30 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
                int[] iArr = n3bVar.W;
                j3b j3bVar = n3bVar.f;
                h3b h3bVar = n3bVar.h;
                if (starGift != null) {
                    l3b l3bVar = new l3b(n3bVar.getContext());
                    l3bVar.a(starGift, false);
                    l3bVar.setRotation(180.0f);
                    h3bVar.f(i30, l3bVar);
                    l3bVar.setScaleX(0.5f);
                    l3bVar.setScaleY(0.5f);
                    l3bVar.setAlpha(0.0f);
                    ViewPropertyAnimator duration = l3bVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(520L);
                    f73 f73Var = f73.h;
                    ViewPropertyAnimator interpolator = duration.setInterpolator(f73Var);
                    interpolator.setUpdateListener(new aaa(n3bVar, (byte) 14));
                    interpolator.start();
                    h3bVar.a[i30].setVisibility(8);
                    j3bVar.setVisibility(0);
                    j3bVar.setAlpha(0.0f);
                    j3bVar.animate().alpha(0.5f).setDuration(820L).setInterpolator(f73Var).start();
                    return;
                }
                FrameLayout frameLayout = new FrameLayout(n3bVar.getContext());
                db9 db9Var = new db9(n3bVar.getContext());
                db9Var.f(R.raw.gift_broken, 32, 32, null);
                frameLayout.addView(db9Var, x2f.e(32, 32, 17));
                db9Var.setScaleX(0.5f);
                db9Var.setScaleY(0.5f);
                db9Var.setAlpha(0.0f);
                db9Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                n3bVar.n0 = db9Var;
                frameLayout.setBackground(new b4b(bm.M(12.0f), vxb.p1(0.075f, -1)));
                h3bVar.a[i30].setVisibility(8);
                frameLayout.setRotation(180.0f);
                h3bVar.f(i30, frameLayout);
                n3bVar.G.a(iArr[2], iArr[3]);
                m3b m3bVar = n3bVar.b;
                int[] iArr2 = n3bVar.V;
                m3bVar.a(iArr2[2], iArr2[3]);
                j3bVar.a(iArr[3], iArr[2]);
                return;
            case 16:
                ((d1b) this.d).a(fi6.a0(null, null, 2131749994, fc.K0(this.b)), (e4b) this.c, Boolean.FALSE);
                return;
            case 17:
                a7b a7bVar = (a7b) this.c;
                int i31 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                boolean[] zArr = a7bVar.r;
                ArrayList[] arrayListArr = a7bVar.q;
                int i32 = a7bVar.a;
                a7bVar.t[i31] = false;
                if (tLObject3 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject3;
                    ij7.s1(i32).k4(starsStatus.users, false);
                    ij7.s1(i32).d4(starsStatus.chats, false);
                    arrayListArr[i31].addAll(starsStatus.history);
                    zArr[i31] = !arrayListArr[i31].isEmpty() || zArr[i31];
                    boolean[] zArr2 = a7bVar.u;
                    boolean z = (starsStatus.flags & 1) == 0;
                    zArr2[i31] = z;
                    a7bVar.s[i31] = z ? null : starsStatus.next_offset;
                    a7bVar.j0(starsStatus.balance);
                    ov7.f(i32).k(ov7.C3, new Object[0]);
                    return;
                }
                return;
            case 18:
                v11.u((Context) this.c, "https://" + ij7.s1(this.b).P2 + "/nft/" + ((String) this.d));
                return;
            case 19:
                ?? r1 = this.b;
                Integer num = (Integer) this.c;
                f fVar = (f) this.d;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = wl7.a0(r1).b;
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
                                    fVar.a(Long.valueOf(r2.hash), (TLRPC.TL_messages_emojiGroups) messages_emojigroups);
                                } else {
                                    fVar.a(0L, null);
                                }
                                sQLiteCursor2 = sQLiteCursor;
                            } catch (Exception e) {
                                e = e;
                                zf4.g(e, true);
                                fVar.a(0L, null);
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
                    SQLiteDatabase sQLiteDatabase2 = wl7.a0(i33).b;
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
                    zf4.g(e3, true);
                    return;
                }
            case 21:
                aeb aebVar = (aeb) this.c;
                ro6 ro6Var2 = (ro6) this.d;
                int i34 = this.b;
                e eVar3 = aebVar.Q2.B1;
                if (eVar3 instanceof gw1) {
                    gw1 gw1Var2 = (gw1) eVar3;
                    gw1Var2.h6();
                    undoView2 = gw1Var2.N3;
                } else if (eVar3 instanceof ProfileActivity) {
                    undoView2 = ((ProfileActivity) eVar3).M;
                }
                if (undoView2 != null) {
                    if (ro6Var2.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) ro6Var2.n(0)).id, Integer.valueOf(i34), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i34), Integer.valueOf(ro6Var2.m()), null, null);
                        return;
                    }
                }
                return;
            case 22:
                TLObject tLObject4 = (TLObject) this.c;
                int i35 = this.b;
                kr2 kr2Var = (kr2) this.d;
                if (tLObject4 instanceof TL_stories.TL_albums) {
                    ArrayList<TL_stories.TL_storyAlbum> arrayList8 = ((TL_stories.TL_albums) tLObject4).albums;
                    int size5 = arrayList8.size();
                    while (i7 < size5) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList8.get(i7);
                        i7++;
                        TL_stories.TL_storyAlbum tL_storyAlbum2 = tL_storyAlbum;
                        if (tL_storyAlbum2.album_id == i35) {
                            kr2Var.a(tL_storyAlbum2);
                            return;
                        }
                    }
                }
                kr2Var.a(null);
                return;
            case 23:
                bm.f3(new jf4(this.b, ((wl7) this.c).k0(new ArrayList((HashSet) this.d))));
                return;
            case 24:
                xlb xlbVar = (xlb) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i36 = this.b;
                gmb gmbVar = xlbVar.d;
                wlb wlbVar = gmbVar.o0;
                int i37 = gmbVar.h;
                wlbVar.B0 = arrayList9;
                wlbVar.z0 = i37;
                wlbVar.setAdapter(null);
                wlbVar.setAdapter(wlbVar.A0);
                wlbVar.setCurrentItem(i36);
                wlbVar.D0 = true;
                return;
            case 25:
                uob uobVar = (uob) this.c;
                String str2 = (String) this.d;
                int i38 = this.b;
                ArrayList arrayList10 = new ArrayList(1);
                iy6 iy6Var = new iy6();
                iy6Var.a = str2;
                iy6Var.b = null;
                arrayList10.add(iy6Var);
                my6.d0(uobVar.a).Q(arrayList10, 15, false, false, new mla((Object) uobVar, i38, (Object) str2, (Object) arrayList10, (byte) 11));
                return;
            case 26:
                aub aubVar = (aub) this.c;
                wl7 wl7Var = (wl7) this.d;
                int i39 = this.b;
                ArrayList arrayList11 = new ArrayList();
                ro6 ro6Var3 = new ro6();
                ro6 ro6Var4 = new ro6();
                try {
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase3 = wl7Var.b;
                    Locale locale = Locale.US;
                    SQLiteCursor queryFinalized = sQLiteDatabase3.queryFinalized("SELECT DISTINCT uid FROM media_v4 WHERE uid != 0 AND mid > 0 AND type = 4", new Object[0]);
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (!ri3.B(longValue)) {
                            arrayList11.add(Long.valueOf(longValue));
                            if (ri3.D(longValue)) {
                                arrayList12.add(Long.valueOf(longValue));
                            } else {
                                arrayList13.add(Long.valueOf(-longValue));
                            }
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList12.isEmpty()) {
                        ArrayList arrayList14 = new ArrayList();
                        wl7Var.m0(arrayList12, arrayList14, false);
                        int size6 = arrayList14.size();
                        int i40 = 0;
                        while (i40 < size6) {
                            Object obj2 = arrayList14.get(i40);
                            i40++;
                            TLRPC.User user3 = (TLRPC.User) obj2;
                            ro6Var3.k(user3.id, user3);
                        }
                    }
                    if (!arrayList13.isEmpty()) {
                        ArrayList arrayList15 = new ArrayList();
                        wl7Var.R(TextUtils.join(",", arrayList13), arrayList15);
                        int size7 = arrayList15.size();
                        while (i7 < size7) {
                            Object obj3 = arrayList15.get(i7);
                            i7++;
                            TLRPC.Chat chat3 = (TLRPC.Chat) obj3;
                            ro6Var4.k(chat3.id, chat3);
                        }
                    }
                } catch (Exception e4) {
                    zf4.g(e4, true);
                }
                bm.f3(new wtb(aubVar, i39, arrayList11, ro6Var3, ro6Var4, (byte) 0));
                return;
            case 27:
                d0 d0Var = (d0) this.c;
                String str3 = (String) this.d;
                int i41 = this.b;
                c0 c0Var = d0Var.r.n1;
                try {
                    String lowerCase = str3.trim().toLowerCase();
                    if (lowerCase.length() == 0) {
                        d0Var.d = -1;
                        bm.f3(new mla((Object) d0Var, d0Var.d, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 13));
                        return;
                    }
                    String S0 = fi6.D0().S0(lowerCase, true, false);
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
                    int size8 = c0Var.d.size();
                    for (int i43 = 0; i43 < size8; i43++) {
                        ArrayList arrayList18 = (ArrayList) c0Var.d.get(i43);
                        String c = fbf.c(((zyb) arrayList18.get(0)).e);
                        String lowerCase2 = c.toLowerCase();
                        int i44 = 0;
                        while (true) {
                            if (i44 < i42) {
                                String str4 = strArr[i44];
                                if (lowerCase2.contains(str4)) {
                                    arrayList16.add(arrayList18);
                                    arrayList17.add(d0.E(c, str4));
                                } else {
                                    i44++;
                                }
                            }
                        }
                    }
                    bm.f3(new mla((Object) d0Var, i41, (Object) arrayList16, (Object) arrayList17, (byte) 13));
                    return;
                } catch (Exception e5) {
                    zf4.g(e5, true);
                    return;
                }
            case 28:
                a();
                return;
            default:
                ((d2c) this.c).b((short[]) this.d, this.b);
                return;
        }
    }

    public /* synthetic */ i09(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ i09(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
