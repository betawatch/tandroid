// default package

import android.content.Context;
import android.graphics.RectF;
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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jy8(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    private final void a() {
        d0 d0Var = (d0) this.c;
        String str = (String) this.d;
        int i = this.b;
        c0 c0Var = d0Var.r.n1;
        try {
            String lowerCase = str.trim().toLowerCase();
            if (lowerCase.length() == 0) {
                d0Var.d = -1;
                bm.f3(new qla((Object) d0Var, d0Var.d, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 14));
                return;
            }
            String S0 = ii6.D0().S0(lowerCase, true, false);
            if (lowerCase.equals(S0) || S0.length() == 0) {
                S0 = null;
            }
            int i2 = (S0 != null ? 1 : 0) + 1;
            String[] strArr = new String[i2];
            strArr[0] = lowerCase;
            if (S0 != null) {
                strArr[1] = S0;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int size = c0Var.d.size();
            for (int i3 = 0; i3 < size; i3++) {
                ArrayList arrayList3 = (ArrayList) c0Var.d.get(i3);
                String c = rbf.c(((izb) arrayList3.get(0)).e);
                String lowerCase2 = c.toLowerCase();
                int i4 = 0;
                while (true) {
                    if (i4 < i2) {
                        String str2 = strArr[i4];
                        if (lowerCase2.contains(str2)) {
                            arrayList.add(arrayList3);
                            arrayList2.add(d0.E(c, str2));
                            break;
                        }
                        i4++;
                    }
                }
            }
            bm.f3(new qla((Object) d0Var, i, (Object) arrayList, (Object) arrayList2, (byte) 14));
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0854  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x08a4  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x08e7  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x08f2  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0912  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0929  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x091e  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x08e9  */
    /* JADX WARN: Type inference failed for: r1v88, types: [int] */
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
        UndoView undoView2 = null;
        SQLiteCursor sQLiteCursor2 = null;
        SQLiteCursor sQLiteCursor3 = null;
        int i7 = 0;
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                String str = (String) this.d;
                int i8 = this.b;
                RectF rectF = ProfileActivity.s7;
                bm.g(str);
                if (i8 == profileActivity.X2) {
                    m41.b0(profileActivity).i(ii6.M0(2131753707, null)).j();
                    return;
                } else {
                    m41.b0(profileActivity).i(ii6.M0(2131743750, null)).j();
                    return;
                }
            case 1:
                z09 z09Var = (z09) this.c;
                fh9 fh9Var = (fh9) this.d;
                int i9 = this.b;
                if (fh9Var.b() == i9 && z09Var.f.V2 == i9 && fh9Var.f == 2) {
                    z09Var.t(fh9Var, i9);
                    return;
                }
                return;
            case 2:
                mpa mpaVar = (mpa) this.c;
                int i10 = this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                u6b u6bVar = mpaVar.e;
                if (i10 != -1) {
                    int i11 = tL_starGiftCollection.collection_id;
                    int i12 = u6bVar.a;
                    int f2 = u6bVar.f(i11);
                    if (f2 != -1) {
                        TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) u6bVar.e.remove(f2);
                        u6bVar.h.remove(Integer.valueOf(tL_starGiftCollection2.collection_id));
                        TL_stars.deleteStarGiftCollection deletestargiftcollection = new TL_stars.deleteStarGiftCollection();
                        deletestargiftcollection.peer = mj7.s1(i12).j1(u6bVar.b);
                        deletestargiftcollection.collection_id = tL_starGiftCollection2.collection_id;
                        ConnectionsManager.getInstance(i12).sendRequest(deletestargiftcollection, null);
                    }
                    mpaVar.f(true);
                    etc etcVar = mpaVar.n;
                    if (i10 < u6bVar.d().size()) {
                        i10++;
                    }
                    etcVar.f(-1, i10);
                    mpaVar.r();
                    return;
                }
                return;
            case 3:
                n89.p((e) this.c, this.b + 1, (l89) this.d);
                return;
            case 4:
                ec9 ec9Var = (ec9) this.c;
                int i13 = this.b;
                TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) this.d;
                int i14 = ec9Var.f;
                TextView textView = ec9Var.b;
                bb7 bb7Var = ec9Var.s;
                ImageView imageView = ec9Var.d;
                mf0 mf0Var = ec9Var.e;
                ArrayList arrayList = ec9Var.r;
                ArrayList arrayList2 = ec9Var.n;
                if (arrayList2.isEmpty() || arrayList2.size() < i13) {
                    G = ii6.G(i13, "ReactionsCount", new Object[0]);
                } else {
                    G = String.format(ii6.J0(i13, "Reacted"), i13 == arrayList2.size() ? String.valueOf(i13) : i13 + "/" + arrayList2.size());
                }
                if (ec9Var.getMeasuredWidth() > 0) {
                    ec9Var.w = ec9Var.getMeasuredWidth();
                }
                textView.setText(G);
                TLRPC.TL_messageReactions tL_messageReactions = bb7Var.k.reactions;
                if (tL_messageReactions != null && tL_messageReactions.results.size() == 1 && !tL_messages_messageReactionsList.reactions.isEmpty()) {
                    ArrayList arrayList3 = qy6.d0(i14).h;
                    int size4 = arrayList3.size();
                    int i15 = 0;
                    while (i15 < size4) {
                        Object obj = arrayList3.get(i15);
                        i15++;
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction.reaction.equals(tL_messages_messageReactionsList.reactions.get(0).reaction)) {
                            mf0Var.o(tt5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", null, tL_availableReaction);
                            mf0Var.setVisibility(0);
                            mf0Var.setAlpha(0.0f);
                            mf0Var.animate().alpha(1.0f).start();
                            imageView.setVisibility(8);
                            ArrayList<TLRPC.User> arrayList4 = tL_messages_messageReactionsList.users;
                            size = arrayList4.size();
                            i = 0;
                            while (i < size) {
                                TLRPC.User user = arrayList4.get(i);
                                int i16 = i + 1;
                                TLRPC.User user2 = user;
                                TLRPC.Peer peer = bb7Var.k.from_id;
                                if (peer != null) {
                                    i6 = i16;
                                    if (user2.id != peer.user_id) {
                                        int i17 = i7;
                                        while (true) {
                                            if (i17 < arrayList.size()) {
                                                i5 = size;
                                                if (((dc9) arrayList.get(i17)).b != user2.id) {
                                                    i17++;
                                                    size = i5;
                                                }
                                            } else {
                                                i5 = size;
                                                arrayList.add(new dc9(0, user2));
                                            }
                                        }
                                    } else {
                                        i5 = size;
                                    }
                                } else {
                                    i5 = size;
                                    i6 = i16;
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
                                TLRPC.Peer peer2 = bb7Var.k.from_id;
                                if (peer2 != null && chat2.id != peer2.user_id) {
                                    while (true) {
                                        if (i4 < arrayList.size()) {
                                            i4 = ((dc9) arrayList.get(i4)).b != (-chat2.id) ? i4 + 1 : 0;
                                        } else {
                                            arrayList.add(new dc9(0, chat2));
                                        }
                                    }
                                }
                            }
                            ro4 ro4Var = ec9Var.a;
                            sd0 sd0Var = ec9Var.c;
                            ec9Var.setEnabled(arrayList.size() <= 0);
                            for (i3 = 0; i3 < 3; i3++) {
                                if (i3 < arrayList.size()) {
                                    sd0Var.b(i3, i14, ((dc9) arrayList.get(i3)).a);
                                } else {
                                    sd0Var.b(i3, i14, null);
                                }
                            }
                            size3 = arrayList.size();
                            if (size3 != 1) {
                                M = bm.M(24.0f);
                            } else {
                                if (size3 != 2) {
                                    f = 0.0f;
                                    if (ii6.a0) {
                                        f = bm.M(12.0f);
                                    }
                                    sd0Var.setTranslationX(f);
                                    sd0Var.a(false);
                                    textView.animate().alpha(1.0f).setDuration(220L).start();
                                    sd0Var.animate().alpha(1.0f).setDuration(220L).start();
                                    ro4Var.animate().alpha(0.0f).setDuration(220L).setListener(new gj4(ro4Var)).start();
                                    return;
                                }
                                M = bm.M(12.0f);
                            }
                            f = M;
                            if (ii6.a0) {
                            }
                            sd0Var.setTranslationX(f);
                            sd0Var.a(false);
                            textView.animate().alpha(1.0f).setDuration(220L).start();
                            sd0Var.animate().alpha(1.0f).setDuration(220L).start();
                            ro4Var.animate().alpha(0.0f).setDuration(220L).setListener(new gj4(ro4Var)).start();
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
                ro4 ro4Var2 = ec9Var.a;
                sd0 sd0Var2 = ec9Var.c;
                ec9Var.setEnabled(arrayList.size() <= 0);
                while (i3 < 3) {
                }
                size3 = arrayList.size();
                if (size3 != 1) {
                }
                f = M;
                if (ii6.a0) {
                }
                sd0Var2.setTranslationX(f);
                sd0Var2.a(false);
                textView.animate().alpha(1.0f).setDuration(220L).start();
                sd0Var2.animate().alpha(1.0f).setDuration(220L).start();
                ro4Var2.animate().alpha(0.0f).setDuration(220L).setListener(new gj4(ro4Var2)).start();
                return;
            case 5:
                e eVar = (e) this.c;
                int i18 = this.b;
                uy9 uy9Var = (uy9) this.d;
                m41.b0(eVar).c(ii6.M0(2131754481, null)).j();
                mj7.s1(i18).n0(false);
                bm.f3(uy9Var);
                return;
            case 6:
                Runnable runnable = (Runnable) this.c;
                m41 m41Var = (m41) this.d;
                int i19 = this.b;
                runnable.run();
                m41Var.c(ii6.M0(2131754481, null)).j();
                mj7.s1(i19).n0(false);
                return;
            case 7:
                tu9 tu9Var = (tu9) this.c;
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.d;
                int i20 = this.b;
                wu9 m = tu9Var.getGrid().m(pagetablecell);
                if (m != null) {
                    zo9 zo9Var = m.a;
                    zo9Var.P();
                    zo9Var.setSelection(Math.max(0, Math.min(i20, zo9Var.length())));
                    return;
                }
                return;
            case 8:
                t6a t6aVar = (t6a) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                int i21 = this.b;
                message.send_state = 0;
                sv7 notificationCenter = t6aVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(message.id);
                Integer valueOf2 = Integer.valueOf(message.id);
                Long valueOf3 = Long.valueOf(message.dialog_id);
                Integer valueOf4 = Integer.valueOf(i21);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message, valueOf3, 0L, valueOf4, bool);
                t6aVar.getNotificationCenter().k(22, Integer.valueOf(message.id), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i21), bool);
                t6aVar.getSendMessagesHelper().c0(message.id);
                t6aVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 9:
                rna rnaVar = (rna) this.c;
                int i22 = this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                pna pnaVar = rnaVar.e;
                una unaVar = rnaVar.L;
                if (i22 == rnaVar.r) {
                    rnaVar.b();
                    rnaVar.J = false;
                    rnaVar.w = i22;
                    if (rnaVar.s != i22) {
                        pnaVar.b();
                    }
                    uma umaVar = unaVar.w1;
                    rna rnaVar2 = unaVar.D1;
                    if (umaVar.getAdapter() != rnaVar2) {
                        unaVar.C0();
                        rnaVar2.f();
                    }
                    for (int i23 = 0; i23 < arrayList6.size(); i23++) {
                        TLObject tLObject = ((ina) arrayList6.get(i23)).b;
                        if (tLObject instanceof TLRPC.User) {
                            mj7.s1(unaVar.a).j4((TLRPC.User) tLObject, true, false);
                        } else if (tLObject instanceof TLRPC.Chat) {
                            mj7.s1(unaVar.a).b4((TLRPC.Chat) tLObject, true);
                        }
                    }
                    Object[] objArr = !rnaVar.d.isEmpty() && arrayList6.isEmpty();
                    if (rnaVar.d.isEmpty()) {
                        arrayList6.isEmpty();
                    }
                    if (objArr != false) {
                        unaVar.C0();
                    }
                    rnaVar.d = arrayList6;
                    pnaVar.f(arrayList6, null);
                    int i24 = rnaVar.K;
                    if (rnaVar.b() != 0 || pnaVar.e() || rnaVar.J) {
                        unaVar.o2.b(i24);
                    } else {
                        unaVar.H1.e(false, true);
                    }
                    rnaVar.f();
                    unaVar.y0(true);
                    return;
                }
                return;
            case 10:
                rsa rsaVar = (rsa) this.c;
                rsaVar.N(this.b, (eg9) this.d, false);
                rsaVar.O1 = null;
                return;
            case 11:
                ((rsa) this.c).E0(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 12:
                e eVar2 = (e) this.c;
                uo6 uo6Var = (uo6) this.d;
                int i25 = this.b;
                if (eVar2 instanceof gw1) {
                    gw1 gw1Var = (gw1) eVar2;
                    gw1Var.h6();
                    undoView = gw1Var.N3;
                } else if (eVar2 instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar2).M;
                }
                if (undoView != null) {
                    if (uo6Var.m() == 1) {
                        undoView.m(((TLRPC.Dialog) uo6Var.n(0)).id, Integer.valueOf(i25), 53);
                        return;
                    } else {
                        undoView.k(0L, 53, Integer.valueOf(i25), Integer.valueOf(uo6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 13:
                dsa dsaVar = (dsa) this.c;
                int i26 = this.b;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) this.d;
                if (i26 == dsaVar.F) {
                    dsaVar.E = ConnectionsManager.getInstance(dsaVar.d).sendRequest(tL_messages_search, new o32(dsaVar, i26, b));
                    return;
                }
                return;
            case 14:
                dsa dsaVar2 = (dsa) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i27 = this.b;
                ArrayList arrayList7 = dsaVar2.h;
                int i28 = dsaVar2.d;
                if ((tLObject2 instanceof TLRPC.messages_Messages) && i27 == dsaVar2.F) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                    mj7.s1(i28).k4(messages_messages.users, false);
                    mj7.s1(i28).d4(messages_messages.chats, false);
                    am7.a0(i28).q1(messages_messages.users, messages_messages.chats, true, true);
                    for (int i29 = 0; i29 < messages_messages.messages.size(); i29++) {
                        bb7 bb7Var2 = new bb7(i28, messages_messages.messages.get(i29), false, true);
                        if (bb7Var2.B2()) {
                            bb7Var2.T2 = true;
                        }
                        bb7Var2.O5(dsaVar2.x, true);
                        arrayList7.add(bb7Var2);
                    }
                    dsaVar2.w = messages_messages.count;
                    if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                        dsaVar2.s = arrayList7.size() >= messages_messages.count;
                    } else if (messages_messages instanceof TLRPC.TL_messages_messages) {
                        dsaVar2.s = true;
                    }
                    dsaVar2.G(false);
                    dsaVar2.r = false;
                    dsaVar2.E = -1;
                    return;
                }
                return;
            case 15:
                bxa bxaVar = (bxa) this.c;
                int i30 = this.b;
                yd2 yd2Var = (yd2) this.d;
                bxaVar.Z0 = false;
                if (!bxaVar.W0 && bxaVar.X0) {
                    bxaVar.y(true);
                    return;
                }
                bxaVar.n0 = bxaVar.g1[0];
                bxaVar.g();
                lt3.q(i30).v(yd2Var);
                bxaVar.E();
                bxaVar.t();
                return;
            case 16:
                r3b r3bVar = (r3b) this.c;
                int i31 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
                int[] iArr = r3bVar.W;
                n3b n3bVar = r3bVar.f;
                l3b l3bVar = r3bVar.h;
                if (starGift != null) {
                    p3b p3bVar = new p3b(r3bVar.getContext());
                    p3bVar.a(starGift, false);
                    p3bVar.setRotation(180.0f);
                    l3bVar.f(i31, p3bVar);
                    p3bVar.setScaleX(0.5f);
                    p3bVar.setScaleY(0.5f);
                    p3bVar.setAlpha(0.0f);
                    ViewPropertyAnimator duration = p3bVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(520L);
                    f73 f73Var = f73.h;
                    ViewPropertyAnimator interpolator = duration.setInterpolator(f73Var);
                    interpolator.setUpdateListener(new eaa(r3bVar, (byte) 14));
                    interpolator.start();
                    l3bVar.a[i31].setVisibility(8);
                    n3bVar.setVisibility(0);
                    n3bVar.setAlpha(0.0f);
                    n3bVar.animate().alpha(0.5f).setDuration(820L).setInterpolator(f73Var).start();
                    return;
                }
                FrameLayout frameLayout = new FrameLayout(r3bVar.getContext());
                hb9 hb9Var = new hb9(r3bVar.getContext());
                hb9Var.f(R.raw.gift_broken, 32, 32, null);
                frameLayout.addView(hb9Var, j3f.e(32, 32, 17));
                hb9Var.setScaleX(0.5f);
                hb9Var.setScaleY(0.5f);
                hb9Var.setAlpha(0.0f);
                hb9Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                r3bVar.n0 = hb9Var;
                frameLayout.setBackground(new f4b(bm.M(12.0f), eyb.p1(0.075f, -1)));
                l3bVar.a[i31].setVisibility(8);
                frameLayout.setRotation(180.0f);
                l3bVar.f(i31, frameLayout);
                r3bVar.G.a(iArr[2], iArr[3]);
                q3b q3bVar = r3bVar.b;
                int[] iArr2 = r3bVar.V;
                q3bVar.a(iArr2[2], iArr2[3]);
                n3bVar.a(iArr[3], iArr[2]);
                return;
            case 17:
                ((h1b) this.d).a(ii6.a0(null, null, 2131749994, fc.K0(this.b)), (i4b) this.c, Boolean.FALSE);
                return;
            case 18:
                e7b e7bVar = (e7b) this.c;
                int i32 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                boolean[] zArr = e7bVar.r;
                ArrayList[] arrayListArr = e7bVar.q;
                int i33 = e7bVar.a;
                e7bVar.t[i32] = false;
                if (tLObject3 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject3;
                    mj7.s1(i33).k4(starsStatus.users, false);
                    mj7.s1(i33).d4(starsStatus.chats, false);
                    arrayListArr[i32].addAll(starsStatus.history);
                    zArr[i32] = !arrayListArr[i32].isEmpty() || zArr[i32];
                    boolean[] zArr2 = e7bVar.u;
                    boolean z = (starsStatus.flags & 1) == 0;
                    zArr2[i32] = z;
                    e7bVar.s[i32] = z ? null : starsStatus.next_offset;
                    e7bVar.j0(starsStatus.balance);
                    sv7.f(i33).k(sv7.C3, new Object[0]);
                    return;
                }
                return;
            case 19:
                v11.u((Context) this.c, "https://" + mj7.s1(this.b).P2 + "/nft/" + ((String) this.d));
                return;
            case 20:
                ?? r1 = this.b;
                Integer num = (Integer) this.c;
                f fVar = (f) this.d;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = am7.a0(r1).b;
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
                                cg4.g(e, true);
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
            case 21:
                int i34 = this.b;
                TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups = (TLRPC.TL_messages_emojiGroups) this.c;
                Integer num2 = (Integer) this.d;
                try {
                    SQLiteDatabase sQLiteDatabase2 = am7.a0(i34).b;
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
                    cg4.g(e3, true);
                    return;
                }
            case 22:
                eeb eebVar = (eeb) this.c;
                uo6 uo6Var2 = (uo6) this.d;
                int i35 = this.b;
                e eVar3 = eebVar.Q2.B1;
                if (eVar3 instanceof gw1) {
                    gw1 gw1Var2 = (gw1) eVar3;
                    gw1Var2.h6();
                    undoView2 = gw1Var2.N3;
                } else if (eVar3 instanceof ProfileActivity) {
                    undoView2 = ((ProfileActivity) eVar3).M;
                }
                if (undoView2 != null) {
                    if (uo6Var2.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) uo6Var2.n(0)).id, Integer.valueOf(i35), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i35), Integer.valueOf(uo6Var2.m()), null, null);
                        return;
                    }
                }
                return;
            case 23:
                TLObject tLObject4 = (TLObject) this.c;
                int i36 = this.b;
                kr2 kr2Var = (kr2) this.d;
                if (tLObject4 instanceof TL_stories.TL_albums) {
                    ArrayList<TL_stories.TL_storyAlbum> arrayList8 = ((TL_stories.TL_albums) tLObject4).albums;
                    int size5 = arrayList8.size();
                    while (i7 < size5) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList8.get(i7);
                        i7++;
                        TL_stories.TL_storyAlbum tL_storyAlbum2 = tL_storyAlbum;
                        if (tL_storyAlbum2.album_id == i36) {
                            kr2Var.a(tL_storyAlbum2);
                            return;
                        }
                    }
                }
                kr2Var.a(null);
                return;
            case 24:
                bm.f3(new mf4(this.b, ((am7) this.c).k0(new ArrayList((HashSet) this.d))));
                return;
            case 25:
                hmb hmbVar = (hmb) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i37 = this.b;
                qmb qmbVar = hmbVar.d;
                gmb gmbVar = qmbVar.o0;
                int i38 = qmbVar.h;
                gmbVar.B0 = arrayList9;
                gmbVar.z0 = i38;
                gmbVar.setAdapter(null);
                gmbVar.setAdapter(gmbVar.A0);
                gmbVar.setCurrentItem(i37);
                gmbVar.D0 = true;
                return;
            case 26:
                fpb fpbVar = (fpb) this.c;
                String str2 = (String) this.d;
                int i39 = this.b;
                ArrayList arrayList10 = new ArrayList(1);
                my6 my6Var = new my6();
                my6Var.a = str2;
                my6Var.b = null;
                arrayList10.add(my6Var);
                qy6.d0(fpbVar.a).Q(arrayList10, 15, false, false, new qla((Object) fpbVar, i39, (Object) str2, (Object) arrayList10, (byte) 12));
                return;
            case 27:
                jub jubVar = (jub) this.c;
                am7 am7Var = (am7) this.d;
                int i40 = this.b;
                ArrayList arrayList11 = new ArrayList();
                uo6 uo6Var3 = new uo6();
                uo6 uo6Var4 = new uo6();
                try {
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase3 = am7Var.b;
                    Locale locale = Locale.US;
                    SQLiteCursor queryFinalized = sQLiteDatabase3.queryFinalized("SELECT DISTINCT uid FROM media_v4 WHERE uid != 0 AND mid > 0 AND type = 4", new Object[0]);
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (!si3.B(longValue)) {
                            arrayList11.add(Long.valueOf(longValue));
                            if (si3.D(longValue)) {
                                arrayList12.add(Long.valueOf(longValue));
                            } else {
                                arrayList13.add(Long.valueOf(-longValue));
                            }
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList12.isEmpty()) {
                        ArrayList arrayList14 = new ArrayList();
                        am7Var.m0(arrayList12, arrayList14, false);
                        int size6 = arrayList14.size();
                        int i41 = 0;
                        while (i41 < size6) {
                            Object obj2 = arrayList14.get(i41);
                            i41++;
                            TLRPC.User user3 = (TLRPC.User) obj2;
                            uo6Var3.k(user3.id, user3);
                        }
                    }
                    if (!arrayList13.isEmpty()) {
                        ArrayList arrayList15 = new ArrayList();
                        am7Var.R(TextUtils.join(",", arrayList13), arrayList15);
                        int size7 = arrayList15.size();
                        while (i7 < size7) {
                            Object obj3 = arrayList15.get(i7);
                            i7++;
                            TLRPC.Chat chat3 = (TLRPC.Chat) obj3;
                            uo6Var4.k(chat3.id, chat3);
                        }
                    }
                } catch (Exception e4) {
                    cg4.g(e4, true);
                }
                bm.f3(new jhb(jubVar, i40, arrayList11, uo6Var3, uo6Var4, (byte) 1));
                return;
            case 28:
                a();
                return;
            default:
                bm.f3(new qla(this.c, this.d, this.b, (Object) mqb.c(bm.p, R.raw.default_pattern, bm.M(120.0f), bm.M(140.0f), -16777216, 1), (byte) 15));
                return;
        }
    }

    public /* synthetic */ jy8(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ jy8(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
