// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.Serializable;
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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qz8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qz8(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    private final void a() {
        ozb ozbVar = (ozb) this.c;
        mg2 mg2Var = (mg2) this.d;
        int M = bm.M(120.0f);
        int M2 = bm.M(140.0f);
        bm.f3(new wka((Object) ozbVar, (Object) mg2Var, this.b, (Object) uob.c(bm.p, R.raw.default_pattern, M, M2, -16777216, 1), (byte) 13));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x08f0  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x093f  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0982  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x098d  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x09b3  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x09ca  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x09bf  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0984  */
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
        byte b = 15;
        byte b2 = 4;
        UndoView undoView = null;
        r15 = null;
        String str = null;
        UndoView undoView2 = null;
        SQLiteCursor sQLiteCursor2 = null;
        SQLiteCursor sQLiteCursor3 = null;
        int i7 = 0;
        switch (this.a) {
            case 0:
                d09 d09Var = (d09) this.c;
                ig9 ig9Var = (ig9) this.d;
                int i8 = this.b;
                if (ig9Var.b() == i8 && d09Var.f.V2 == i8 && ig9Var.f == 2) {
                    d09Var.t(ig9Var, i8);
                    return;
                }
                return;
            case 1:
                goa goaVar = (goa) this.c;
                int i9 = this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                i5b i5bVar = goaVar.e;
                if (i9 != -1) {
                    int i10 = tL_starGiftCollection.collection_id;
                    int i11 = i5bVar.a;
                    int f2 = i5bVar.f(i10);
                    if (f2 != -1) {
                        TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) i5bVar.e.remove(f2);
                        i5bVar.h.remove(Integer.valueOf(tL_starGiftCollection2.collection_id));
                        TL_stars.deleteStarGiftCollection deletestargiftcollection = new TL_stars.deleteStarGiftCollection();
                        deletestargiftcollection.peer = xi7.s1(i11).j1(i5bVar.b);
                        deletestargiftcollection.collection_id = tL_starGiftCollection2.collection_id;
                        ConnectionsManager.getInstance(i11).sendRequest(deletestargiftcollection, null);
                    }
                    goaVar.f(true);
                    lrc lrcVar = goaVar.n;
                    if (i9 < i5bVar.d().size()) {
                        i9++;
                    }
                    lrcVar.e(-1, i9);
                    goaVar.r();
                    return;
                }
                return;
            case 2:
                s79.p((e) this.c, this.b + 1, (q79) this.d);
                return;
            case 3:
                ib9 ib9Var = (ib9) this.c;
                int i12 = this.b;
                TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) this.d;
                int i13 = ib9Var.f;
                TextView textView = ib9Var.b;
                pa7 pa7Var = ib9Var.s;
                ImageView imageView = ib9Var.d;
                lf0 lf0Var = ib9Var.e;
                ArrayList arrayList = ib9Var.r;
                ArrayList arrayList2 = ib9Var.n;
                if (arrayList2.isEmpty() || arrayList2.size() < i12) {
                    G = kh6.G(i12, "ReactionsCount", new Object[0]);
                } else {
                    G = String.format(kh6.J0(i12, "Reacted"), i12 == arrayList2.size() ? String.valueOf(i12) : i12 + "/" + arrayList2.size());
                }
                if (ib9Var.getMeasuredWidth() > 0) {
                    ib9Var.w = ib9Var.getMeasuredWidth();
                }
                textView.setText(G);
                TLRPC.TL_messageReactions tL_messageReactions = pa7Var.k.reactions;
                if (tL_messageReactions != null && tL_messageReactions.results.size() == 1 && !tL_messages_messageReactionsList.reactions.isEmpty()) {
                    ArrayList arrayList3 = dy6.d0(i13).h;
                    int size4 = arrayList3.size();
                    int i14 = 0;
                    while (i14 < size4) {
                        Object obj = arrayList3.get(i14);
                        i14++;
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction.reaction.equals(tL_messages_messageReactionsList.reactions.get(0).reaction)) {
                            lf0Var.o(ws5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", null, tL_availableReaction);
                            lf0Var.setVisibility(0);
                            lf0Var.setAlpha(0.0f);
                            lf0Var.animate().alpha(1.0f).start();
                            imageView.setVisibility(8);
                            ArrayList<TLRPC.User> arrayList4 = tL_messages_messageReactionsList.users;
                            size = arrayList4.size();
                            i = 0;
                            while (i < size) {
                                TLRPC.User user = arrayList4.get(i);
                                i++;
                                TLRPC.User user2 = user;
                                TLRPC.Peer peer = pa7Var.k.from_id;
                                if (peer == null || user2.id == peer.user_id) {
                                    i6 = i13;
                                } else {
                                    int i15 = i7;
                                    while (true) {
                                        if (i15 < arrayList.size()) {
                                            i6 = i13;
                                            if (((hb9) arrayList.get(i15)).b != user2.id) {
                                                i15++;
                                                i13 = i6;
                                            }
                                        } else {
                                            i6 = i13;
                                            arrayList.add(new hb9(0, user2));
                                        }
                                    }
                                }
                                i13 = i6;
                                i7 = 0;
                            }
                            int i16 = i13;
                            ArrayList<TLRPC.Chat> arrayList5 = tL_messages_messageReactionsList.chats;
                            size2 = arrayList5.size();
                            i2 = 0;
                            while (i2 < size2) {
                                TLRPC.Chat chat = arrayList5.get(i2);
                                i2++;
                                TLRPC.Chat chat2 = chat;
                                TLRPC.Peer peer2 = pa7Var.k.from_id;
                                if (peer2 != null && chat2.id != peer2.user_id) {
                                    while (true) {
                                        if (i5 < arrayList.size()) {
                                            i5 = ((hb9) arrayList.get(i5)).b != (-chat2.id) ? i5 + 1 : 0;
                                        } else {
                                            arrayList.add(new hb9(0, chat2));
                                        }
                                    }
                                }
                            }
                            bo4 bo4Var = ib9Var.a;
                            rd0 rd0Var = ib9Var.c;
                            ib9Var.setEnabled(arrayList.size() <= 0);
                            i3 = 0;
                            while (i3 < 3) {
                                if (i3 < arrayList.size()) {
                                    i4 = i16;
                                    rd0Var.b(i3, i4, ((hb9) arrayList.get(i3)).a);
                                } else {
                                    i4 = i16;
                                    rd0Var.b(i3, i4, null);
                                }
                                i3++;
                                i16 = i4;
                            }
                            size3 = arrayList.size();
                            if (size3 != 1) {
                                M = bm.M(24.0f);
                            } else {
                                if (size3 != 2) {
                                    f = 0.0f;
                                    if (kh6.a0) {
                                        f = bm.M(12.0f);
                                    }
                                    rd0Var.setTranslationX(f);
                                    rd0Var.a(false);
                                    textView.animate().alpha(1.0f).setDuration(220L).start();
                                    rd0Var.animate().alpha(1.0f).setDuration(220L).start();
                                    bo4Var.animate().alpha(0.0f).setDuration(220L).setListener(new si4(bo4Var)).start();
                                    return;
                                }
                                M = bm.M(12.0f);
                            }
                            f = M;
                            if (kh6.a0) {
                            }
                            rd0Var.setTranslationX(f);
                            rd0Var.a(false);
                            textView.animate().alpha(1.0f).setDuration(220L).start();
                            rd0Var.animate().alpha(1.0f).setDuration(220L).start();
                            bo4Var.animate().alpha(0.0f).setDuration(220L).setListener(new si4(bo4Var)).start();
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
                int i162 = i13;
                ArrayList<TLRPC.Chat> arrayList52 = tL_messages_messageReactionsList.chats;
                size2 = arrayList52.size();
                i2 = 0;
                while (i2 < size2) {
                }
                bo4 bo4Var2 = ib9Var.a;
                rd0 rd0Var2 = ib9Var.c;
                ib9Var.setEnabled(arrayList.size() <= 0);
                i3 = 0;
                while (i3 < 3) {
                }
                size3 = arrayList.size();
                if (size3 != 1) {
                }
                f = M;
                if (kh6.a0) {
                }
                rd0Var2.setTranslationX(f);
                rd0Var2.a(false);
                textView.animate().alpha(1.0f).setDuration(220L).start();
                rd0Var2.animate().alpha(1.0f).setDuration(220L).start();
                bo4Var2.animate().alpha(0.0f).setDuration(220L).setListener(new si4(bo4Var2)).start();
                return;
            case 4:
                e eVar = (e) this.c;
                int i17 = this.b;
                wx9 wx9Var = (wx9) this.d;
                m41.b0(eVar).c(kh6.M0(2131754481, null)).j();
                xi7.s1(i17).n0(false);
                bm.f3(wx9Var);
                return;
            case 5:
                Runnable runnable = (Runnable) this.c;
                m41 m41Var = (m41) this.d;
                int i18 = this.b;
                runnable.run();
                m41Var.c(kh6.M0(2131754481, null)).j();
                xi7.s1(i18).n0(false);
                return;
            case 6:
                rt9 rt9Var = (rt9) this.c;
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.d;
                int i19 = this.b;
                ut9 m = rt9Var.getGrid().m(pagetablecell);
                if (m != null) {
                    yn9 yn9Var = m.a;
                    yn9Var.P();
                    yn9Var.setSelection(Math.max(0, Math.min(i19, yn9Var.length())));
                    return;
                }
                return;
            case 7:
                t5a t5aVar = (t5a) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                int i20 = this.b;
                message.send_state = 0;
                dv7 notificationCenter = t5aVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(message.id);
                Integer valueOf2 = Integer.valueOf(message.id);
                Long valueOf3 = Long.valueOf(message.dialog_id);
                Integer valueOf4 = Integer.valueOf(i20);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message, valueOf3, 0L, valueOf4, bool);
                t5aVar.getNotificationCenter().k(22, Integer.valueOf(message.id), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i20), bool);
                t5aVar.getSendMessagesHelper().c0(message.id);
                t5aVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 8:
                kma kmaVar = (kma) this.c;
                int i21 = this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                ima imaVar = kmaVar.e;
                nma nmaVar = kmaVar.L;
                if (i21 == kmaVar.r) {
                    kmaVar.b();
                    kmaVar.J = false;
                    kmaVar.w = i21;
                    if (kmaVar.s != i21) {
                        imaVar.b();
                    }
                    nla nlaVar = nmaVar.w1;
                    kma kmaVar2 = nmaVar.D1;
                    if (nlaVar.getAdapter() != kmaVar2) {
                        nmaVar.C0();
                        kmaVar2.f();
                    }
                    for (int i22 = 0; i22 < arrayList6.size(); i22++) {
                        TLObject tLObject = ((bma) arrayList6.get(i22)).b;
                        if (tLObject instanceof TLRPC.User) {
                            xi7.s1(nmaVar.a).j4((TLRPC.User) tLObject, true, false);
                        } else if (tLObject instanceof TLRPC.Chat) {
                            xi7.s1(nmaVar.a).b4((TLRPC.Chat) tLObject, true);
                        }
                    }
                    Object[] objArr = !kmaVar.d.isEmpty() && arrayList6.isEmpty();
                    if (kmaVar.d.isEmpty()) {
                        arrayList6.isEmpty();
                    }
                    if (objArr != false) {
                        nmaVar.C0();
                    }
                    kmaVar.d = arrayList6;
                    imaVar.f(arrayList6, null);
                    int i23 = kmaVar.K;
                    if (kmaVar.b() != 0 || imaVar.e() || kmaVar.J) {
                        nmaVar.o2.b(i23);
                    } else {
                        nmaVar.H1.e(false, true);
                    }
                    kmaVar.f();
                    nmaVar.y0(true);
                    return;
                }
                return;
            case 9:
                kra kraVar = (kra) this.c;
                kraVar.N(this.b, (hf9) this.d, false);
                kraVar.O1 = null;
                return;
            case 10:
                ((kra) this.c).E0(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 11:
                e eVar2 = (e) this.c;
                wn6 wn6Var = (wn6) this.d;
                int i24 = this.b;
                if (eVar2 instanceof kw1) {
                    kw1 kw1Var = (kw1) eVar2;
                    kw1Var.i6();
                    undoView = kw1Var.N3;
                } else if (eVar2 instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar2).M;
                }
                if (undoView != null) {
                    if (wn6Var.m() == 1) {
                        undoView.m(((TLRPC.Dialog) wn6Var.n(0)).id, Integer.valueOf(i24), 53);
                        return;
                    } else {
                        undoView.k(0L, 53, Integer.valueOf(i24), Integer.valueOf(wn6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 12:
                wqa wqaVar = (wqa) this.c;
                int i25 = this.b;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) this.d;
                if (i25 == wqaVar.F) {
                    wqaVar.E = ConnectionsManager.getInstance(wqaVar.d).sendRequest(tL_messages_search, new s32(wqaVar, i25, b2));
                    return;
                }
                return;
            case 13:
                wqa wqaVar2 = (wqa) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i26 = this.b;
                ArrayList arrayList7 = wqaVar2.h;
                int i27 = wqaVar2.d;
                if ((tLObject2 instanceof TLRPC.messages_Messages) && i26 == wqaVar2.F) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                    xi7.s1(i27).k4(messages_messages.users, false);
                    xi7.s1(i27).d4(messages_messages.chats, false);
                    ml7.a0(i27).o1(messages_messages.users, messages_messages.chats, true, true);
                    for (int i28 = 0; i28 < messages_messages.messages.size(); i28++) {
                        pa7 pa7Var2 = new pa7(i27, messages_messages.messages.get(i28), false, true);
                        if (pa7Var2.A2()) {
                            pa7Var2.S2 = true;
                        }
                        pa7Var2.L5(wqaVar2.x, true);
                        arrayList7.add(pa7Var2);
                    }
                    wqaVar2.w = messages_messages.count;
                    if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                        wqaVar2.s = arrayList7.size() >= messages_messages.count;
                    } else if (messages_messages instanceof TLRPC.TL_messages_messages) {
                        wqaVar2.s = true;
                    }
                    wqaVar2.G(false);
                    wqaVar2.r = false;
                    wqaVar2.E = -1;
                    return;
                }
                return;
            case 14:
                vva vvaVar = (vva) this.c;
                int i29 = this.b;
                vd2 vd2Var = (vd2) this.d;
                vvaVar.Z0 = false;
                if (!vvaVar.W0 && vvaVar.X0) {
                    vvaVar.y(true);
                    return;
                }
                vvaVar.n0 = vvaVar.g1[0];
                vvaVar.g();
                ws3.q(i29).v(vd2Var);
                vvaVar.E();
                vvaVar.t();
                return;
            case 15:
                g2b g2bVar = (g2b) this.c;
                int i30 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
                int[] iArr = g2bVar.W;
                c2b c2bVar = g2bVar.f;
                a2b a2bVar = g2bVar.h;
                if (starGift != null) {
                    e2b e2bVar = new e2b(g2bVar.getContext());
                    e2bVar.a(starGift, false);
                    e2bVar.setRotation(180.0f);
                    a2bVar.f(i30, e2bVar);
                    e2bVar.setScaleX(0.5f);
                    e2bVar.setScaleY(0.5f);
                    e2bVar.setAlpha(0.0f);
                    ViewPropertyAnimator duration = e2bVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(520L);
                    t63 t63Var = t63.h;
                    ViewPropertyAnimator interpolator = duration.setInterpolator(t63Var);
                    interpolator.setUpdateListener(new y8a(g2bVar, b));
                    interpolator.start();
                    a2bVar.a[i30].setVisibility(8);
                    c2bVar.setVisibility(0);
                    c2bVar.setAlpha(0.0f);
                    c2bVar.animate().alpha(0.5f).setDuration(820L).setInterpolator(t63Var).start();
                    return;
                }
                FrameLayout frameLayout = new FrameLayout(g2bVar.getContext());
                la9 la9Var = new la9(g2bVar.getContext());
                la9Var.f(R.raw.gift_broken, 32, 32, null);
                frameLayout.addView(la9Var, k1f.e(32, 32, 17));
                la9Var.setScaleX(0.5f);
                la9Var.setScaleY(0.5f);
                la9Var.setAlpha(0.0f);
                la9Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                g2bVar.m0 = la9Var;
                frameLayout.setBackground(new u2b(bm.M(12.0f), nwb.r1(0.075f, -1)));
                a2bVar.a[i30].setVisibility(8);
                frameLayout.setRotation(180.0f);
                a2bVar.f(i30, frameLayout);
                g2bVar.G.a(iArr[2], iArr[3]);
                f2b f2bVar = g2bVar.b;
                int[] iArr2 = g2bVar.V;
                f2bVar.a(iArr2[2], iArr2[3]);
                c2bVar.a(iArr[3], iArr[2]);
                return;
            case 16:
                ((a0b) this.d).a(kh6.a0(null, null, 2131749997, fc.J0(this.b)), (x2b) this.c, Boolean.FALSE);
                return;
            case 17:
                s5b s5bVar = (s5b) this.c;
                int i31 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                boolean[] zArr = s5bVar.r;
                ArrayList[] arrayListArr = s5bVar.q;
                int i32 = s5bVar.a;
                s5bVar.t[i31] = false;
                if (tLObject3 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject3;
                    xi7.s1(i32).k4(starsStatus.users, false);
                    xi7.s1(i32).d4(starsStatus.chats, false);
                    arrayListArr[i31].addAll(starsStatus.history);
                    zArr[i31] = !arrayListArr[i31].isEmpty() || zArr[i31];
                    boolean[] zArr2 = s5bVar.u;
                    boolean z = (starsStatus.flags & 1) == 0;
                    zArr2[i31] = z;
                    s5bVar.s[i31] = z ? null : starsStatus.next_offset;
                    s5bVar.j0(starsStatus.balance);
                    dv7.f(i32).k(dv7.C3, new Object[0]);
                    return;
                }
                return;
            case 18:
                v11.u((Context) this.c, "https://" + xi7.s1(this.b).P2 + "/nft/" + ((String) this.d));
                return;
            case 19:
                ?? r1 = this.b;
                Integer num = (Integer) this.c;
                f fVar = (f) this.d;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = ml7.a0(r1).b;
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
                                mf4.g(e, true);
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
                    SQLiteDatabase sQLiteDatabase2 = ml7.a0(i33).b;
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
                    mf4.g(e3, true);
                    return;
                }
            case 21:
                scb scbVar = (scb) this.c;
                wn6 wn6Var2 = (wn6) this.d;
                int i34 = this.b;
                e eVar3 = scbVar.Q2.B1;
                if (eVar3 instanceof kw1) {
                    kw1 kw1Var2 = (kw1) eVar3;
                    kw1Var2.i6();
                    undoView2 = kw1Var2.N3;
                } else if (eVar3 instanceof ProfileActivity) {
                    undoView2 = ((ProfileActivity) eVar3).M;
                }
                if (undoView2 != null) {
                    if (wn6Var2.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) wn6Var2.n(0)).id, Integer.valueOf(i34), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i34), Integer.valueOf(wn6Var2.m()), null, null);
                        return;
                    }
                }
                return;
            case 22:
                TLObject tLObject4 = (TLObject) this.c;
                int i35 = this.b;
                zq2 zq2Var = (zq2) this.d;
                if (tLObject4 instanceof TL_stories.TL_albums) {
                    ArrayList<TL_stories.TL_storyAlbum> arrayList8 = ((TL_stories.TL_albums) tLObject4).albums;
                    int size5 = arrayList8.size();
                    while (i7 < size5) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList8.get(i7);
                        i7++;
                        TL_stories.TL_storyAlbum tL_storyAlbum2 = tL_storyAlbum;
                        if (tL_storyAlbum2.album_id == i35) {
                            zq2Var.a(tL_storyAlbum2);
                            return;
                        }
                    }
                }
                zq2Var.a(null);
                return;
            case 23:
                bm.f3(new we4(this.b, ((ml7) this.c).k0(new ArrayList((HashSet) this.d))));
                return;
            case 24:
                qkb qkbVar = (qkb) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i36 = this.b;
                zkb zkbVar = qkbVar.d;
                pkb pkbVar = zkbVar.o0;
                int i37 = zkbVar.h;
                pkbVar.B0 = arrayList9;
                pkbVar.z0 = i37;
                pkbVar.setAdapter(null);
                pkbVar.setAdapter(pkbVar.A0);
                pkbVar.setCurrentItem(i36);
                pkbVar.D0 = true;
                return;
            case 25:
                nnb nnbVar = (nnb) this.c;
                String str2 = (String) this.d;
                int i38 = this.b;
                ArrayList arrayList10 = new ArrayList(1);
                zx6 zx6Var = new zx6();
                zx6Var.a = str2;
                zx6Var.b = null;
                arrayList10.add(zx6Var);
                dy6.d0(nnbVar.a).Q(arrayList10, 15, false, false, new wka((FrameLayout) nnbVar, i38, (Object) str2, (Object) arrayList10, (byte) 10));
                return;
            case 26:
                rsb rsbVar = (rsb) this.c;
                ml7 ml7Var = (ml7) this.d;
                int i39 = this.b;
                ArrayList arrayList11 = new ArrayList();
                wn6 wn6Var3 = new wn6();
                wn6 wn6Var4 = new wn6();
                try {
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase3 = ml7Var.b;
                    Locale locale = Locale.US;
                    SQLiteCursor queryFinalized = sQLiteDatabase3.queryFinalized("SELECT DISTINCT uid FROM media_v4 WHERE uid != 0 AND mid > 0 AND type = 4", new Object[0]);
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (!gi3.B(longValue)) {
                            arrayList11.add(Long.valueOf(longValue));
                            if (gi3.D(longValue)) {
                                arrayList12.add(Long.valueOf(longValue));
                            } else {
                                arrayList13.add(Long.valueOf(-longValue));
                            }
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList12.isEmpty()) {
                        ArrayList arrayList14 = new ArrayList();
                        ml7Var.m0(arrayList12, arrayList14, false);
                        int size6 = arrayList14.size();
                        int i40 = 0;
                        while (i40 < size6) {
                            Object obj2 = arrayList14.get(i40);
                            i40++;
                            TLRPC.User user3 = (TLRPC.User) obj2;
                            wn6Var3.k(user3.id, user3);
                        }
                    }
                    if (!arrayList13.isEmpty()) {
                        ArrayList arrayList15 = new ArrayList();
                        ml7Var.R(TextUtils.join(",", arrayList13), arrayList15);
                        int size7 = arrayList15.size();
                        while (i7 < size7) {
                            Object obj3 = arrayList15.get(i7);
                            i7++;
                            TLRPC.Chat chat3 = (TLRPC.Chat) obj3;
                            wn6Var4.k(chat3.id, chat3);
                        }
                    }
                } catch (Exception e4) {
                    mf4.g(e4, true);
                }
                bm.f3(new nsb(rsbVar, i39, arrayList11, wn6Var3, wn6Var4, (byte) 0));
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
                        bm.f3(new wka((gf9) d0Var, d0Var.d, new ArrayList(), (Serializable) new ArrayList(), (byte) 12));
                        return;
                    }
                    String S0 = kh6.D0().S0(lowerCase, true, false);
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
                        String c = s9f.c(((nxb) arrayList18.get(0)).e);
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
                    bm.f3(new wka((gf9) d0Var, i41, arrayList16, (Serializable) arrayList17, (byte) 12));
                    return;
                } catch (Exception e5) {
                    mf4.g(e5, true);
                    return;
                }
            case 28:
                a();
                return;
            default:
                ((r0c) this.c).b((short[]) this.d, this.b);
                return;
        }
    }

    public /* synthetic */ qz8(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ qz8(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
