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
import org.telegram.ui.Components.c0;
import org.telegram.ui.Components.d0;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ b29(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    private final void a() {
        v3c v3cVar = (v3c) this.c;
        ug2 ug2Var = (ug2) this.d;
        int M = bm.M(120.0f);
        int M2 = bm.M(140.0f);
        bm.g3(new aqa((Object) v3cVar, (Object) ug2Var, this.b, (Object) usb.c(bm.p, R.raw.default_pattern, M, M2, -16777216, 1), (byte) 14));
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
                n29 n29Var = (n29) this.c;
                cj9 cj9Var = (cj9) this.d;
                int i8 = this.b;
                if (cj9Var.b() == i8 && n29Var.e.V2 == i8 && cj9Var.f == 2) {
                    n29Var.t(cj9Var, i8);
                    return;
                }
                return;
            case 1:
                mra mraVar = (mra) this.c;
                int i9 = this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                q8b q8bVar = mraVar.e;
                if (i9 != -1) {
                    int i10 = tL_starGiftCollection.collection_id;
                    int i11 = q8bVar.a;
                    int f2 = q8bVar.f(i10);
                    if (f2 != -1) {
                        TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) q8bVar.e.remove(f2);
                        q8bVar.h.remove(Integer.valueOf(tL_starGiftCollection2.collection_id));
                        TLMethod_payments_deleteStarGiftCollection tLMethod_payments_deleteStarGiftCollection = new TLMethod_payments_deleteStarGiftCollection();
                        tLMethod_payments_deleteStarGiftCollection.peer = pk7.u1(i11).l1(q8bVar.b);
                        tLMethod_payments_deleteStarGiftCollection.collection_id = tL_starGiftCollection2.collection_id;
                        ConnectionsManager.getInstance(i11).sendRequest(tLMethod_payments_deleteStarGiftCollection, null);
                    }
                    mraVar.f(true);
                    nwc nwcVar = mraVar.n;
                    if (i9 < q8bVar.d().size()) {
                        i9++;
                    }
                    nwcVar.f(-1, i9);
                    mraVar.r();
                    return;
                }
                return;
            case 2:
                ka9.p((e) this.c, this.b + 1, (ia9) this.d);
                return;
            case 3:
                ce9 ce9Var = (ce9) this.c;
                int i12 = this.b;
                TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) this.d;
                int i13 = ce9Var.f;
                TextView textView = ce9Var.b;
                fc7 fc7Var = ce9Var.s;
                ImageView imageView = ce9Var.d;
                mf0 mf0Var = ce9Var.e;
                ArrayList arrayList = ce9Var.r;
                ArrayList arrayList2 = ce9Var.n;
                if (arrayList2.isEmpty() || arrayList2.size() < i12) {
                    G = wi6.G(i12, "ReactionsCount", new Object[0]);
                } else {
                    G = String.format(wi6.J0(i12, "Reacted"), i12 == arrayList2.size() ? String.valueOf(i12) : i12 + "/" + arrayList2.size());
                }
                if (ce9Var.getMeasuredWidth() > 0) {
                    ce9Var.w = ce9Var.getMeasuredWidth();
                }
                textView.setText(G);
                TLRPC.TL_messageReactions tL_messageReactions = fc7Var.k.reactions;
                if (tL_messageReactions != null && tL_messageReactions.results.size() == 1 && !tL_messages_messageReactionsList.reactions.isEmpty()) {
                    ArrayList arrayList3 = uz6.e0(i13).h;
                    int size4 = arrayList3.size();
                    int i14 = 0;
                    while (i14 < size4) {
                        Object obj = arrayList3.get(i14);
                        i14++;
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction.reaction.equals(tL_messages_messageReactionsList.reactions.get(0).reaction)) {
                            mf0Var.o(gu5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", null, tL_availableReaction);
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
                                TLRPC.Peer peer = fc7Var.k.from_id;
                                if (peer != null) {
                                    i6 = i15;
                                    if (user2.id != peer.user_id) {
                                        int i16 = i7;
                                        while (true) {
                                            if (i16 < arrayList.size()) {
                                                i5 = size;
                                                if (((be9) arrayList.get(i16)).b != user2.id) {
                                                    i16++;
                                                    size = i5;
                                                }
                                            } else {
                                                i5 = size;
                                                arrayList.add(new be9(0, user2));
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
                                TLRPC.Peer peer2 = fc7Var.k.from_id;
                                if (peer2 != null && chat2.id != peer2.user_id) {
                                    while (true) {
                                        if (i4 < arrayList.size()) {
                                            i4 = ((be9) arrayList.get(i4)).b != (-chat2.id) ? i4 + 1 : 0;
                                        } else {
                                            arrayList.add(new be9(0, chat2));
                                        }
                                    }
                                }
                            }
                            po4 po4Var = ce9Var.a;
                            sd0 sd0Var = ce9Var.c;
                            ce9Var.setEnabled(arrayList.size() <= 0);
                            for (i3 = 0; i3 < 3; i3++) {
                                if (i3 < arrayList.size()) {
                                    sd0Var.b(i3, i13, ((be9) arrayList.get(i3)).a);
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
                                    if (wi6.a0) {
                                        f = bm.M(12.0f);
                                    }
                                    sd0Var.setTranslationX(f);
                                    sd0Var.a(false);
                                    textView.animate().alpha(1.0f).setDuration(220L).start();
                                    sd0Var.animate().alpha(1.0f).setDuration(220L).start();
                                    po4Var.animate().alpha(0.0f).setDuration(220L).setListener(new xk4(po4Var)).start();
                                    return;
                                }
                                M = bm.M(12.0f);
                            }
                            f = M;
                            if (wi6.a0) {
                            }
                            sd0Var.setTranslationX(f);
                            sd0Var.a(false);
                            textView.animate().alpha(1.0f).setDuration(220L).start();
                            sd0Var.animate().alpha(1.0f).setDuration(220L).start();
                            po4Var.animate().alpha(0.0f).setDuration(220L).setListener(new xk4(po4Var)).start();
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
                po4 po4Var2 = ce9Var.a;
                sd0 sd0Var2 = ce9Var.c;
                ce9Var.setEnabled(arrayList.size() <= 0);
                while (i3 < 3) {
                }
                size3 = arrayList.size();
                if (size3 != 1) {
                }
                f = M;
                if (wi6.a0) {
                }
                sd0Var2.setTranslationX(f);
                sd0Var2.a(false);
                textView.animate().alpha(1.0f).setDuration(220L).start();
                sd0Var2.animate().alpha(1.0f).setDuration(220L).start();
                po4Var2.animate().alpha(0.0f).setDuration(220L).setListener(new xk4(po4Var2)).start();
                return;
            case 4:
                e eVar = (e) this.c;
                int i17 = this.b;
                ay9 ay9Var = (ay9) this.d;
                j41.b0(eVar).c(wi6.M0(2131754481, null)).j();
                pk7.u1(i17).n0(false);
                bm.g3(ay9Var);
                return;
            case 5:
                Runnable runnable = (Runnable) this.c;
                j41 j41Var = (j41) this.d;
                int i18 = this.b;
                runnable.run();
                j41Var.c(wi6.M0(2131754481, null)).j();
                pk7.u1(i18).n0(false);
                return;
            case 6:
                qw9 qw9Var = (qw9) this.c;
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.d;
                int i19 = this.b;
                tw9 m = qw9Var.getGrid().m(pagetablecell);
                if (m != null) {
                    wq9 wq9Var = m.a;
                    wq9Var.P();
                    wq9Var.setSelection(Math.max(0, Math.min(i19, wq9Var.length())));
                    return;
                }
                return;
            case 7:
                q8a q8aVar = (q8a) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                int i20 = this.b;
                message.send_state = 0;
                xw7 notificationCenter = q8aVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(message.id);
                Integer valueOf2 = Integer.valueOf(message.id);
                Long valueOf3 = Long.valueOf(message.dialog_id);
                Integer valueOf4 = Integer.valueOf(i20);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message, valueOf3, 0L, valueOf4, bool);
                q8aVar.getNotificationCenter().k(22, Integer.valueOf(message.id), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i20), bool);
                q8aVar.getSendMessagesHelper().c0(message.id);
                q8aVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 8:
                qpa qpaVar = (qpa) this.c;
                int i21 = this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                opa opaVar = qpaVar.e;
                tpa tpaVar = qpaVar.L;
                if (i21 == qpaVar.r) {
                    qpaVar.b();
                    qpaVar.J = false;
                    qpaVar.w = i21;
                    if (qpaVar.s != i21) {
                        opaVar.b();
                    }
                    uoa uoaVar = tpaVar.w1;
                    qpa qpaVar2 = tpaVar.D1;
                    if (uoaVar.getAdapter() != qpaVar2) {
                        tpaVar.D0();
                        qpaVar2.f();
                    }
                    for (int i22 = 0; i22 < arrayList6.size(); i22++) {
                        TLObject tLObject = ((ipa) arrayList6.get(i22)).b;
                        if (tLObject instanceof TLRPC.User) {
                            pk7.u1(tpaVar.a).l4((TLRPC.User) tLObject, true, false);
                        } else if (tLObject instanceof TLRPC.Chat) {
                            pk7.u1(tpaVar.a).d4((TLRPC.Chat) tLObject, true);
                        }
                    }
                    Object[] objArr = !qpaVar.d.isEmpty() && arrayList6.isEmpty();
                    if (qpaVar.d.isEmpty()) {
                        arrayList6.isEmpty();
                    }
                    if (objArr != false) {
                        tpaVar.D0();
                    }
                    qpaVar.d = arrayList6;
                    opaVar.f(arrayList6, null);
                    int i23 = qpaVar.K;
                    if (qpaVar.b() != 0 || opaVar.e() || qpaVar.J) {
                        tpaVar.o2.b(i23);
                    } else {
                        tpaVar.H1.e(false, true);
                    }
                    qpaVar.f();
                    tpaVar.z0(true);
                    return;
                }
                return;
            case 9:
                kua kuaVar = (kua) this.c;
                kuaVar.N(this.b, (bi9) this.d, false);
                kuaVar.w1 = null;
                return;
            case 10:
                ((kua) this.c).G0(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 11:
                e eVar2 = (e) this.c;
                kp6 kp6Var = (kp6) this.d;
                int i24 = this.b;
                if (eVar2 instanceof zv1) {
                    zv1 zv1Var = (zv1) eVar2;
                    zv1Var.h6();
                    undoView = zv1Var.O3;
                } else if (eVar2 instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar2).M;
                }
                if (undoView != null) {
                    if (kp6Var.m() == 1) {
                        undoView.m(((TLRPC.Dialog) kp6Var.n(0)).id, Integer.valueOf(i24), 53);
                        return;
                    } else {
                        undoView.k(0L, 53, Integer.valueOf(i24), Integer.valueOf(kp6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 12:
                wta wtaVar = (wta) this.c;
                int i25 = this.b;
                TLMethod_messages_search tLMethod_messages_search = (TLMethod_messages_search) this.d;
                if (i25 == wtaVar.F) {
                    wtaVar.E = ConnectionsManager.getInstance(wtaVar.d).sendRequest(tLMethod_messages_search, new h32(wtaVar, i25, b));
                    return;
                }
                return;
            case 13:
                wta wtaVar2 = (wta) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i26 = this.b;
                ArrayList arrayList7 = wtaVar2.h;
                int i27 = wtaVar2.d;
                if ((tLObject2 instanceof TLRPC.messages_Messages) && i26 == wtaVar2.F) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                    pk7.u1(i27).m4(messages_messages.users, false);
                    pk7.u1(i27).f4(messages_messages.chats, false);
                    en7.a0(i27).q1(messages_messages.users, messages_messages.chats, true, true);
                    for (int i28 = 0; i28 < messages_messages.messages.size(); i28++) {
                        fc7 fc7Var2 = new fc7(i27, messages_messages.messages.get(i28), false, true);
                        if (fc7Var2.F2()) {
                            fc7Var2.V2 = true;
                        }
                        fc7Var2.W5(wtaVar2.x, true);
                        arrayList7.add(fc7Var2);
                    }
                    wtaVar2.w = messages_messages.count;
                    if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                        wtaVar2.s = arrayList7.size() >= messages_messages.count;
                    } else if (messages_messages instanceof TLRPC.TL_messages_messages) {
                        wtaVar2.s = true;
                    }
                    wtaVar2.G(false);
                    wtaVar2.r = false;
                    wtaVar2.E = -1;
                    return;
                }
                return;
            case 14:
                cza czaVar = (cza) this.c;
                int i29 = this.b;
                yd2 yd2Var = (yd2) this.d;
                czaVar.X0 = false;
                if (!czaVar.U0 && czaVar.V0) {
                    czaVar.y(true);
                    return;
                }
                czaVar.l0 = czaVar.e1[0];
                czaVar.g();
                ot3.q(i29).v(yd2Var);
                czaVar.E();
                czaVar.t();
                return;
            case 15:
                n5b n5bVar = (n5b) this.c;
                int i30 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
                int[] iArr = n5bVar.W;
                j5b j5bVar = n5bVar.f;
                h5b h5bVar = n5bVar.h;
                if (starGift != null) {
                    l5b l5bVar = new l5b(n5bVar.getContext());
                    l5bVar.a(starGift, false);
                    l5bVar.setRotation(180.0f);
                    h5bVar.f(i30, l5bVar);
                    l5bVar.setScaleX(0.5f);
                    l5bVar.setScaleY(0.5f);
                    l5bVar.setAlpha(0.0f);
                    ViewPropertyAnimator duration = l5bVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(520L);
                    a73 a73Var = a73.h;
                    ViewPropertyAnimator interpolator = duration.setInterpolator(a73Var);
                    interpolator.setUpdateListener(new bca(n5bVar, (byte) 14));
                    interpolator.start();
                    h5bVar.a[i30].setVisibility(8);
                    j5bVar.setVisibility(0);
                    j5bVar.setAlpha(0.0f);
                    j5bVar.animate().alpha(0.5f).setDuration(820L).setInterpolator(a73Var).start();
                    return;
                }
                FrameLayout frameLayout = new FrameLayout(n5bVar.getContext());
                fd9 fd9Var = new fd9(n5bVar.getContext());
                fd9Var.f(R.raw.gift_broken, 32, 32, null);
                frameLayout.addView(fd9Var, o6f.e(32, 32, 17));
                fd9Var.setScaleX(0.5f);
                fd9Var.setScaleY(0.5f);
                fd9Var.setAlpha(0.0f);
                fd9Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                n5bVar.n0 = fd9Var;
                frameLayout.setBackground(new b6b(bm.M(12.0f), p0c.p1(0.075f, -1)));
                h5bVar.a[i30].setVisibility(8);
                frameLayout.setRotation(180.0f);
                h5bVar.f(i30, frameLayout);
                n5bVar.G.a(iArr[2], iArr[3]);
                m5b m5bVar = n5bVar.b;
                int[] iArr2 = n5bVar.V;
                m5bVar.a(iArr2[2], iArr2[3]);
                j5bVar.a(iArr[3], iArr[2]);
                return;
            case 16:
                ((e3b) this.d).a(wi6.a0(null, null, 2131749957, fc.K0(this.b)), (e6b) this.c, Boolean.FALSE);
                return;
            case 17:
                a9b a9bVar = (a9b) this.c;
                int i31 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                boolean[] zArr = a9bVar.r;
                ArrayList[] arrayListArr = a9bVar.q;
                int i32 = a9bVar.a;
                a9bVar.t[i31] = false;
                if (tLObject3 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject3;
                    pk7.u1(i32).m4(starsStatus.users, false);
                    pk7.u1(i32).f4(starsStatus.chats, false);
                    arrayListArr[i31].addAll(starsStatus.history);
                    zArr[i31] = !arrayListArr[i31].isEmpty() || zArr[i31];
                    boolean[] zArr2 = a9bVar.u;
                    boolean z = (starsStatus.flags & 1) == 0;
                    zArr2[i31] = z;
                    a9bVar.s[i31] = z ? null : starsStatus.next_offset;
                    a9bVar.j0(starsStatus.balance);
                    xw7.f(i32).k(xw7.F3, new Object[0]);
                    return;
                }
                return;
            case 18:
                s11.u((Context) this.c, "https://" + pk7.u1(this.b).P2 + "/nft/" + ((String) this.d));
                return;
            case 19:
                ?? r1 = this.b;
                Integer num = (Integer) this.c;
                f fVar = (f) this.d;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = en7.a0(r1).b;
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
                    SQLiteDatabase sQLiteDatabase2 = en7.a0(i33).b;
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
                bgb bgbVar = (bgb) this.c;
                kp6 kp6Var2 = (kp6) this.d;
                int i34 = this.b;
                e eVar3 = bgbVar.Q2.B1;
                if (eVar3 instanceof zv1) {
                    zv1 zv1Var2 = (zv1) eVar3;
                    zv1Var2.h6();
                    undoView2 = zv1Var2.O3;
                } else if (eVar3 instanceof ProfileActivity) {
                    undoView2 = ((ProfileActivity) eVar3).M;
                }
                if (undoView2 != null) {
                    if (kp6Var2.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) kp6Var2.n(0)).id, Integer.valueOf(i34), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i34), Integer.valueOf(kp6Var2.m()), null, null);
                        return;
                    }
                }
                return;
            case 22:
                TLObject tLObject4 = (TLObject) this.c;
                int i35 = this.b;
                ir2 ir2Var = (ir2) this.d;
                if (tLObject4 instanceof TL_stories.TL_albums) {
                    ArrayList<TL_stories.TL_storyAlbum> arrayList8 = ((TL_stories.TL_albums) tLObject4).albums;
                    int size5 = arrayList8.size();
                    while (i7 < size5) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList8.get(i7);
                        i7++;
                        TL_stories.TL_storyAlbum tL_storyAlbum2 = tL_storyAlbum;
                        if (tL_storyAlbum2.album_id == i35) {
                            ir2Var.a(tL_storyAlbum2);
                            return;
                        }
                    }
                }
                ir2Var.a(null);
                return;
            case 23:
                bm.g3(new jf4(this.b, ((en7) this.c).k0(new ArrayList((HashSet) this.d))));
                return;
            case 24:
                hob hobVar = (hob) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i36 = this.b;
                qob qobVar = hobVar.d;
                gob gobVar = qobVar.o0;
                int i37 = qobVar.h;
                gobVar.B0 = arrayList9;
                gobVar.z0 = i37;
                gobVar.setAdapter(null);
                gobVar.setAdapter(gobVar.A0);
                gobVar.setCurrentItem(i36);
                gobVar.D0 = true;
                return;
            case 25:
                nrb nrbVar = (nrb) this.c;
                String str2 = (String) this.d;
                int i38 = this.b;
                ArrayList arrayList10 = new ArrayList(1);
                qz6 qz6Var = new qz6();
                qz6Var.a = str2;
                qz6Var.b = null;
                arrayList10.add(qz6Var);
                uz6.e0(nrbVar.a).R(arrayList10, 15, false, false, new aqa((Object) nrbVar, i38, str2, (Object) arrayList10, (byte) 11));
                return;
            case 26:
                rwb rwbVar = (rwb) this.c;
                en7 en7Var = (en7) this.d;
                int i39 = this.b;
                ArrayList arrayList11 = new ArrayList();
                kp6 kp6Var3 = new kp6();
                kp6 kp6Var4 = new kp6();
                try {
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase3 = en7Var.b;
                    Locale locale = Locale.US;
                    SQLiteCursor queryFinalized = sQLiteDatabase3.queryFinalized("SELECT DISTINCT uid FROM media_v4 WHERE uid != 0 AND mid > 0 AND type = 4", new Object[0]);
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (!qi3.B(longValue)) {
                            arrayList11.add(Long.valueOf(longValue));
                            if (qi3.D(longValue)) {
                                arrayList12.add(Long.valueOf(longValue));
                            } else {
                                arrayList13.add(Long.valueOf(-longValue));
                            }
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList12.isEmpty()) {
                        ArrayList arrayList14 = new ArrayList();
                        en7Var.m0(arrayList12, arrayList14, false);
                        int size6 = arrayList14.size();
                        int i40 = 0;
                        while (i40 < size6) {
                            Object obj2 = arrayList14.get(i40);
                            i40++;
                            TLRPC.User user3 = (TLRPC.User) obj2;
                            kp6Var3.k(user3.id, user3);
                        }
                    }
                    if (!arrayList13.isEmpty()) {
                        ArrayList arrayList15 = new ArrayList();
                        en7Var.R(TextUtils.join(",", arrayList13), arrayList15);
                        int size7 = arrayList15.size();
                        while (i7 < size7) {
                            Object obj3 = arrayList15.get(i7);
                            i7++;
                            TLRPC.Chat chat3 = (TLRPC.Chat) obj3;
                            kp6Var4.k(chat3.id, chat3);
                        }
                    }
                } catch (Exception e4) {
                    zf4.g(e4, true);
                }
                bm.g3(new xeb(rwbVar, i39, arrayList11, kp6Var3, kp6Var4));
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
                        bm.g3(new aqa((Object) d0Var, d0Var.d, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 13));
                        return;
                    }
                    String S0 = wi6.D0().S0(lowerCase, true, false);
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
                        String c = yef.c(((t1c) arrayList18.get(0)).e);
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
                    bm.g3(new aqa((Object) d0Var, i41, (Object) arrayList16, (Object) arrayList17, (byte) 13));
                    return;
                } catch (Exception e5) {
                    zf4.g(e5, true);
                    return;
                }
            case 28:
                a();
                return;
            default:
                ((e5c) this.c).b((short[]) this.d, this.b);
                return;
        }
    }

    public /* synthetic */ b29(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ b29(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
