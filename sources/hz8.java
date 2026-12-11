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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hz8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ hz8(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    private final void a() {
        jzb jzbVar = (jzb) this.c;
        lg2 lg2Var = (lg2) this.d;
        int M = am.M(120.0f);
        int M2 = am.M(140.0f);
        am.f3(new cka((Object) jzbVar, (Object) lg2Var, this.b, (Object) qob.c(am.p, R.raw.default_pattern, M, M2, -16777216, 1), (byte) 14));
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
                uz8 uz8Var = (uz8) this.c;
                zf9 zf9Var = (zf9) this.d;
                int i8 = this.b;
                if (zf9Var.b() == i8 && uz8Var.f.V2 == i8 && zf9Var.f == 2) {
                    uz8Var.t(zf9Var, i8);
                    return;
                }
                return;
            case 1:
                aoa aoaVar = (aoa) this.c;
                int i9 = this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                e5b e5bVar = aoaVar.e;
                if (i9 != -1) {
                    int i10 = tL_starGiftCollection.collection_id;
                    int i11 = e5bVar.a;
                    int f2 = e5bVar.f(i10);
                    if (f2 != -1) {
                        TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) e5bVar.e.remove(f2);
                        e5bVar.h.remove(Integer.valueOf(tL_starGiftCollection2.collection_id));
                        TL_stars.deleteStarGiftCollection deletestargiftcollection = new TL_stars.deleteStarGiftCollection();
                        deletestargiftcollection.peer = li7.s1(i11).j1(e5bVar.b);
                        deletestargiftcollection.collection_id = tL_starGiftCollection2.collection_id;
                        ConnectionsManager.getInstance(i11).sendRequest(deletestargiftcollection, null);
                    }
                    aoaVar.f(true);
                    brc brcVar = aoaVar.n;
                    if (i9 < e5bVar.d().size()) {
                        i9++;
                    }
                    brcVar.f(-1, i9);
                    aoaVar.r();
                    return;
                }
                return;
            case 2:
                i79.p((e) this.c, this.b + 1, (g79) this.d);
                return;
            case 3:
                za9 za9Var = (za9) this.c;
                int i12 = this.b;
                TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) this.d;
                int i13 = za9Var.f;
                TextView textView = za9Var.b;
                ca7 ca7Var = za9Var.s;
                ImageView imageView = za9Var.d;
                lf0 lf0Var = za9Var.e;
                ArrayList arrayList = za9Var.r;
                ArrayList arrayList2 = za9Var.n;
                if (arrayList2.isEmpty() || arrayList2.size() < i12) {
                    G = jh6.G(i12, "ReactionsCount", new Object[0]);
                } else {
                    G = String.format(jh6.J0(i12, "Reacted"), i12 == arrayList2.size() ? String.valueOf(i12) : i12 + "/" + arrayList2.size());
                }
                if (za9Var.getMeasuredWidth() > 0) {
                    za9Var.w = za9Var.getMeasuredWidth();
                }
                textView.setText(G);
                TLRPC.TL_messageReactions tL_messageReactions = ca7Var.k.reactions;
                if (tL_messageReactions != null && tL_messageReactions.results.size() == 1 && !tL_messages_messageReactionsList.reactions.isEmpty()) {
                    ArrayList arrayList3 = rx6.d0(i13).h;
                    int size4 = arrayList3.size();
                    int i14 = 0;
                    while (i14 < size4) {
                        Object obj = arrayList3.get(i14);
                        i14++;
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction.reaction.equals(tL_messages_messageReactionsList.reactions.get(0).reaction)) {
                            lf0Var.o(vs5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", null, tL_availableReaction);
                            lf0Var.setVisibility(0);
                            lf0Var.setAlpha(0.0f);
                            lf0Var.animate().alpha(1.0f).start();
                            imageView.setVisibility(8);
                            ArrayList<TLRPC.User> arrayList4 = tL_messages_messageReactionsList.users;
                            size = arrayList4.size();
                            i = 0;
                            while (i < size) {
                                TLRPC.User user = arrayList4.get(i);
                                int i15 = i + 1;
                                TLRPC.User user2 = user;
                                TLRPC.Peer peer = ca7Var.k.from_id;
                                if (peer != null) {
                                    i6 = i15;
                                    if (user2.id != peer.user_id) {
                                        int i16 = i7;
                                        while (true) {
                                            if (i16 < arrayList.size()) {
                                                i5 = size;
                                                if (((ya9) arrayList.get(i16)).b != user2.id) {
                                                    i16++;
                                                    size = i5;
                                                }
                                            } else {
                                                i5 = size;
                                                arrayList.add(new ya9(0, user2));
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
                                TLRPC.Peer peer2 = ca7Var.k.from_id;
                                if (peer2 != null && chat2.id != peer2.user_id) {
                                    while (true) {
                                        if (i4 < arrayList.size()) {
                                            i4 = ((ya9) arrayList.get(i4)).b != (-chat2.id) ? i4 + 1 : 0;
                                        } else {
                                            arrayList.add(new ya9(0, chat2));
                                        }
                                    }
                                }
                            }
                            ao4 ao4Var = za9Var.a;
                            rd0 rd0Var = za9Var.c;
                            za9Var.setEnabled(arrayList.size() <= 0);
                            for (i3 = 0; i3 < 3; i3++) {
                                if (i3 < arrayList.size()) {
                                    rd0Var.b(i3, i13, ((ya9) arrayList.get(i3)).a);
                                } else {
                                    rd0Var.b(i3, i13, null);
                                }
                            }
                            size3 = arrayList.size();
                            if (size3 != 1) {
                                M = am.M(24.0f);
                            } else {
                                if (size3 != 2) {
                                    f = 0.0f;
                                    if (jh6.a0) {
                                        f = am.M(12.0f);
                                    }
                                    rd0Var.setTranslationX(f);
                                    rd0Var.a(false);
                                    textView.animate().alpha(1.0f).setDuration(220L).start();
                                    rd0Var.animate().alpha(1.0f).setDuration(220L).start();
                                    ao4Var.animate().alpha(0.0f).setDuration(220L).setListener(new ri4(ao4Var)).start();
                                    return;
                                }
                                M = am.M(12.0f);
                            }
                            f = M;
                            if (jh6.a0) {
                            }
                            rd0Var.setTranslationX(f);
                            rd0Var.a(false);
                            textView.animate().alpha(1.0f).setDuration(220L).start();
                            rd0Var.animate().alpha(1.0f).setDuration(220L).start();
                            ao4Var.animate().alpha(0.0f).setDuration(220L).setListener(new ri4(ao4Var)).start();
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
                ao4 ao4Var2 = za9Var.a;
                rd0 rd0Var2 = za9Var.c;
                za9Var.setEnabled(arrayList.size() <= 0);
                while (i3 < 3) {
                }
                size3 = arrayList.size();
                if (size3 != 1) {
                }
                f = M;
                if (jh6.a0) {
                }
                rd0Var2.setTranslationX(f);
                rd0Var2.a(false);
                textView.animate().alpha(1.0f).setDuration(220L).start();
                rd0Var2.animate().alpha(1.0f).setDuration(220L).start();
                ao4Var2.animate().alpha(0.0f).setDuration(220L).setListener(new ri4(ao4Var2)).start();
                return;
            case 4:
                e eVar = (e) this.c;
                int i17 = this.b;
                nx9 nx9Var = (nx9) this.d;
                m41.b0(eVar).c(jh6.M0(2131754481, null)).j();
                li7.s1(i17).n0(false);
                am.f3(nx9Var);
                return;
            case 5:
                Runnable runnable = (Runnable) this.c;
                m41 m41Var = (m41) this.d;
                int i18 = this.b;
                runnable.run();
                m41Var.c(jh6.M0(2131754481, null)).j();
                li7.s1(i18).n0(false);
                return;
            case 6:
                kt9 kt9Var = (kt9) this.c;
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.d;
                int i19 = this.b;
                nt9 m = kt9Var.getGrid().m(pagetablecell);
                if (m != null) {
                    pn9 pn9Var = m.a;
                    pn9Var.P();
                    pn9Var.setSelection(Math.max(0, Math.min(i19, pn9Var.length())));
                    return;
                }
                return;
            case 7:
                l5a l5aVar = (l5a) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                int i20 = this.b;
                message.send_state = 0;
                ru7 notificationCenter = l5aVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(message.id);
                Integer valueOf2 = Integer.valueOf(message.id);
                Long valueOf3 = Long.valueOf(message.dialog_id);
                Integer valueOf4 = Integer.valueOf(i20);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message, valueOf3, 0L, valueOf4, bool);
                l5aVar.getNotificationCenter().k(22, Integer.valueOf(message.id), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i20), bool);
                l5aVar.getSendMessagesHelper().c0(message.id);
                l5aVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 8:
                dma dmaVar = (dma) this.c;
                int i21 = this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                bma bmaVar = dmaVar.e;
                gma gmaVar = dmaVar.L;
                if (i21 == dmaVar.r) {
                    dmaVar.b();
                    dmaVar.J = false;
                    dmaVar.w = i21;
                    if (dmaVar.s != i21) {
                        bmaVar.b();
                    }
                    gla glaVar = gmaVar.w1;
                    dma dmaVar2 = gmaVar.D1;
                    if (glaVar.getAdapter() != dmaVar2) {
                        gmaVar.C0();
                        dmaVar2.f();
                    }
                    for (int i22 = 0; i22 < arrayList6.size(); i22++) {
                        TLObject tLObject = ((ula) arrayList6.get(i22)).b;
                        if (tLObject instanceof TLRPC.User) {
                            li7.s1(gmaVar.a).j4((TLRPC.User) tLObject, true, false);
                        } else if (tLObject instanceof TLRPC.Chat) {
                            li7.s1(gmaVar.a).b4((TLRPC.Chat) tLObject, true);
                        }
                    }
                    Object[] objArr = !dmaVar.d.isEmpty() && arrayList6.isEmpty();
                    if (dmaVar.d.isEmpty()) {
                        arrayList6.isEmpty();
                    }
                    if (objArr != false) {
                        gmaVar.C0();
                    }
                    dmaVar.d = arrayList6;
                    bmaVar.f(arrayList6, null);
                    int i23 = dmaVar.K;
                    if (dmaVar.b() != 0 || bmaVar.e() || dmaVar.J) {
                        gmaVar.o2.b(i23);
                    } else {
                        gmaVar.H1.e(false, true);
                    }
                    dmaVar.f();
                    gmaVar.y0(true);
                    return;
                }
                return;
            case 9:
                era eraVar = (era) this.c;
                eraVar.N(this.b, (ye9) this.d, false);
                eraVar.O1 = null;
                return;
            case 10:
                ((era) this.c).E0(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 11:
                e eVar2 = (e) this.c;
                vn6 vn6Var = (vn6) this.d;
                int i24 = this.b;
                if (eVar2 instanceof hw1) {
                    hw1 hw1Var = (hw1) eVar2;
                    hw1Var.j6();
                    undoView = hw1Var.N3;
                } else if (eVar2 instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar2).M;
                }
                if (undoView != null) {
                    if (vn6Var.m() == 1) {
                        undoView.m(((TLRPC.Dialog) vn6Var.n(0)).id, Integer.valueOf(i24), 53);
                        return;
                    } else {
                        undoView.k(0L, 53, Integer.valueOf(i24), Integer.valueOf(vn6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 12:
                qqa qqaVar = (qqa) this.c;
                int i25 = this.b;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) this.d;
                if (i25 == qqaVar.F) {
                    qqaVar.E = ConnectionsManager.getInstance(qqaVar.d).sendRequest(tL_messages_search, new o32(qqaVar, i25, b));
                    return;
                }
                return;
            case 13:
                qqa qqaVar2 = (qqa) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i26 = this.b;
                ArrayList arrayList7 = qqaVar2.h;
                int i27 = qqaVar2.d;
                if ((tLObject2 instanceof TLRPC.messages_Messages) && i26 == qqaVar2.F) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                    li7.s1(i27).k4(messages_messages.users, false);
                    li7.s1(i27).d4(messages_messages.chats, false);
                    zk7.a0(i27).o1(messages_messages.users, messages_messages.chats, true, true);
                    for (int i28 = 0; i28 < messages_messages.messages.size(); i28++) {
                        ca7 ca7Var2 = new ca7(i27, messages_messages.messages.get(i28), false, true);
                        if (ca7Var2.A2()) {
                            ca7Var2.S2 = true;
                        }
                        ca7Var2.M5(qqaVar2.x, true);
                        arrayList7.add(ca7Var2);
                    }
                    qqaVar2.w = messages_messages.count;
                    if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                        qqaVar2.s = arrayList7.size() >= messages_messages.count;
                    } else if (messages_messages instanceof TLRPC.TL_messages_messages) {
                        qqaVar2.s = true;
                    }
                    qqaVar2.G(false);
                    qqaVar2.r = false;
                    qqaVar2.E = -1;
                    return;
                }
                return;
            case 14:
                pva pvaVar = (pva) this.c;
                int i29 = this.b;
                td2 td2Var = (td2) this.d;
                pvaVar.Z0 = false;
                if (!pvaVar.W0 && pvaVar.X0) {
                    pvaVar.y(true);
                    return;
                }
                pvaVar.n0 = pvaVar.g1[0];
                pvaVar.g();
                us3.q(i29).v(td2Var);
                pvaVar.E();
                pvaVar.t();
                return;
            case 15:
                b2b b2bVar = (b2b) this.c;
                int i30 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
                int[] iArr = b2bVar.W;
                x1b x1bVar = b2bVar.f;
                v1b v1bVar = b2bVar.h;
                if (starGift != null) {
                    z1b z1bVar = new z1b(b2bVar.getContext());
                    z1bVar.a(starGift, false);
                    z1bVar.setRotation(180.0f);
                    v1bVar.f(i30, z1bVar);
                    z1bVar.setScaleX(0.5f);
                    z1bVar.setScaleY(0.5f);
                    z1bVar.setAlpha(0.0f);
                    ViewPropertyAnimator duration = z1bVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(520L);
                    r63 r63Var = r63.h;
                    ViewPropertyAnimator interpolator = duration.setInterpolator(r63Var);
                    interpolator.setUpdateListener(new oaa(b2bVar, (byte) 13));
                    interpolator.start();
                    v1bVar.a[i30].setVisibility(8);
                    x1bVar.setVisibility(0);
                    x1bVar.setAlpha(0.0f);
                    x1bVar.animate().alpha(0.5f).setDuration(820L).setInterpolator(r63Var).start();
                    return;
                }
                FrameLayout frameLayout = new FrameLayout(b2bVar.getContext());
                ca9 ca9Var = new ca9(b2bVar.getContext());
                ca9Var.f(R.raw.gift_broken, 32, 32, null);
                frameLayout.addView(ca9Var, b1f.e(32, 32, 17));
                ca9Var.setScaleX(0.5f);
                ca9Var.setScaleY(0.5f);
                ca9Var.setAlpha(0.0f);
                ca9Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                b2bVar.m0 = ca9Var;
                frameLayout.setBackground(new p2b(am.M(12.0f), jwb.r1(0.075f, -1)));
                v1bVar.a[i30].setVisibility(8);
                frameLayout.setRotation(180.0f);
                v1bVar.f(i30, frameLayout);
                b2bVar.G.a(iArr[2], iArr[3]);
                a2b a2bVar = b2bVar.b;
                int[] iArr2 = b2bVar.V;
                a2bVar.a(iArr2[2], iArr2[3]);
                x1bVar.a(iArr[3], iArr[2]);
                return;
            case 16:
                ((sza) this.d).a(jh6.a0(null, null, 2131749998, ec.K0(this.b)), (s2b) this.c, Boolean.FALSE);
                return;
            case 17:
                o5b o5bVar = (o5b) this.c;
                int i31 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                boolean[] zArr = o5bVar.r;
                ArrayList[] arrayListArr = o5bVar.q;
                int i32 = o5bVar.a;
                o5bVar.t[i31] = false;
                if (tLObject3 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject3;
                    li7.s1(i32).k4(starsStatus.users, false);
                    li7.s1(i32).d4(starsStatus.chats, false);
                    arrayListArr[i31].addAll(starsStatus.history);
                    zArr[i31] = !arrayListArr[i31].isEmpty() || zArr[i31];
                    boolean[] zArr2 = o5bVar.u;
                    boolean z = (starsStatus.flags & 1) == 0;
                    zArr2[i31] = z;
                    o5bVar.s[i31] = z ? null : starsStatus.next_offset;
                    o5bVar.j0(starsStatus.balance);
                    ru7.f(i32).k(ru7.C3, new Object[0]);
                    return;
                }
                return;
            case 18:
                v11.u((Context) this.c, "https://" + li7.s1(this.b).P2 + "/nft/" + ((String) this.d));
                return;
            case 19:
                ?? r1 = this.b;
                Integer num = (Integer) this.c;
                f fVar = (f) this.d;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = zk7.a0(r1).b;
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
                                lf4.g(e, true);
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
                    SQLiteDatabase sQLiteDatabase2 = zk7.a0(i33).b;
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
                    lf4.g(e3, true);
                    return;
                }
            case 21:
                ncb ncbVar = (ncb) this.c;
                vn6 vn6Var2 = (vn6) this.d;
                int i34 = this.b;
                e eVar3 = ncbVar.Q2.B1;
                if (eVar3 instanceof hw1) {
                    hw1 hw1Var2 = (hw1) eVar3;
                    hw1Var2.j6();
                    undoView2 = hw1Var2.N3;
                } else if (eVar3 instanceof ProfileActivity) {
                    undoView2 = ((ProfileActivity) eVar3).M;
                }
                if (undoView2 != null) {
                    if (vn6Var2.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) vn6Var2.n(0)).id, Integer.valueOf(i34), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i34), Integer.valueOf(vn6Var2.m()), null, null);
                        return;
                    }
                }
                return;
            case 22:
                TLObject tLObject4 = (TLObject) this.c;
                int i35 = this.b;
                yq2 yq2Var = (yq2) this.d;
                if (tLObject4 instanceof TL_stories.TL_albums) {
                    ArrayList<TL_stories.TL_storyAlbum> arrayList8 = ((TL_stories.TL_albums) tLObject4).albums;
                    int size5 = arrayList8.size();
                    while (i7 < size5) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList8.get(i7);
                        i7++;
                        TL_stories.TL_storyAlbum tL_storyAlbum2 = tL_storyAlbum;
                        if (tL_storyAlbum2.album_id == i35) {
                            yq2Var.a(tL_storyAlbum2);
                            return;
                        }
                    }
                }
                yq2Var.a(null);
                return;
            case 23:
                am.f3(new ve4(this.b, ((zk7) this.c).k0(new ArrayList((HashSet) this.d))));
                return;
            case 24:
                lkb lkbVar = (lkb) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i36 = this.b;
                ukb ukbVar = lkbVar.d;
                kkb kkbVar = ukbVar.o0;
                int i37 = ukbVar.h;
                kkbVar.B0 = arrayList9;
                kkbVar.z0 = i37;
                kkbVar.setAdapter(null);
                kkbVar.setAdapter(kkbVar.A0);
                kkbVar.setCurrentItem(i36);
                kkbVar.D0 = true;
                return;
            case 25:
                jnb jnbVar = (jnb) this.c;
                String str2 = (String) this.d;
                int i38 = this.b;
                ArrayList arrayList10 = new ArrayList(1);
                nx6 nx6Var = new nx6();
                nx6Var.a = str2;
                nx6Var.b = null;
                arrayList10.add(nx6Var);
                rx6.d0(jnbVar.a).Q(arrayList10, 15, false, false, new cka((Object) jnbVar, i38, (Object) str2, (Object) arrayList10, (byte) 11));
                return;
            case 26:
                msb msbVar = (msb) this.c;
                zk7 zk7Var = (zk7) this.d;
                int i39 = this.b;
                ArrayList arrayList11 = new ArrayList();
                vn6 vn6Var3 = new vn6();
                vn6 vn6Var4 = new vn6();
                try {
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase3 = zk7Var.b;
                    Locale locale = Locale.US;
                    SQLiteCursor queryFinalized = sQLiteDatabase3.queryFinalized("SELECT DISTINCT uid FROM media_v4 WHERE uid != 0 AND mid > 0 AND type = 4", new Object[0]);
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (!fi3.B(longValue)) {
                            arrayList11.add(Long.valueOf(longValue));
                            if (fi3.D(longValue)) {
                                arrayList12.add(Long.valueOf(longValue));
                            } else {
                                arrayList13.add(Long.valueOf(-longValue));
                            }
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList12.isEmpty()) {
                        ArrayList arrayList14 = new ArrayList();
                        zk7Var.m0(arrayList12, arrayList14, false);
                        int size6 = arrayList14.size();
                        int i40 = 0;
                        while (i40 < size6) {
                            Object obj2 = arrayList14.get(i40);
                            i40++;
                            TLRPC.User user3 = (TLRPC.User) obj2;
                            vn6Var3.k(user3.id, user3);
                        }
                    }
                    if (!arrayList13.isEmpty()) {
                        ArrayList arrayList15 = new ArrayList();
                        zk7Var.R(TextUtils.join(",", arrayList13), arrayList15);
                        int size7 = arrayList15.size();
                        while (i7 < size7) {
                            Object obj3 = arrayList15.get(i7);
                            i7++;
                            TLRPC.Chat chat3 = (TLRPC.Chat) obj3;
                            vn6Var4.k(chat3.id, chat3);
                        }
                    }
                } catch (Exception e4) {
                    lf4.g(e4, true);
                }
                am.f3(new jsb(msbVar, i39, arrayList11, vn6Var3, vn6Var4, (byte) 0));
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
                        am.f3(new cka((Object) d0Var, d0Var.d, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 13));
                        return;
                    }
                    String S0 = jh6.D0().S0(lowerCase, true, false);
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
                        String c = j9f.c(((jxb) arrayList18.get(0)).e);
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
                    am.f3(new cka((Object) d0Var, i41, (Object) arrayList16, (Object) arrayList17, (byte) 13));
                    return;
                } catch (Exception e5) {
                    lf4.g(e5, true);
                    return;
                }
            case 28:
                a();
                return;
            default:
                ((m0c) this.c).b((short[]) this.d, this.b);
                return;
        }
    }

    public /* synthetic */ hz8(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ hz8(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
