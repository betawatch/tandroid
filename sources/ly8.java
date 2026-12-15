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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ly8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ly8(int i, Object obj, Object obj2, byte b) {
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
                bm.f3(new sla((Object) d0Var, d0Var.d, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 14));
                return;
            }
            String S0 = ki6.D0().S0(lowerCase, true, false);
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
                String c = tbf.c(((kzb) arrayList3.get(0)).e);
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
            bm.f3(new sla((Object) d0Var, i, (Object) arrayList, (Object) arrayList2, (byte) 14));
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
                    m41.b0(profileActivity).i(ki6.M0(2131753707, null)).j();
                    return;
                } else {
                    m41.b0(profileActivity).i(ki6.M0(2131743750, null)).j();
                    return;
                }
            case 1:
                b19 b19Var = (b19) this.c;
                hh9 hh9Var = (hh9) this.d;
                int i9 = this.b;
                if (hh9Var.b() == i9 && b19Var.f.V2 == i9 && hh9Var.f == 2) {
                    b19Var.t(hh9Var, i9);
                    return;
                }
                return;
            case 2:
                opa opaVar = (opa) this.c;
                int i10 = this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                w6b w6bVar = opaVar.e;
                if (i10 != -1) {
                    int i11 = tL_starGiftCollection.collection_id;
                    int i12 = w6bVar.a;
                    int f2 = w6bVar.f(i11);
                    if (f2 != -1) {
                        TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) w6bVar.e.remove(f2);
                        w6bVar.h.remove(Integer.valueOf(tL_starGiftCollection2.collection_id));
                        TL_stars.deleteStarGiftCollection deletestargiftcollection = new TL_stars.deleteStarGiftCollection();
                        deletestargiftcollection.peer = oj7.s1(i12).j1(w6bVar.b);
                        deletestargiftcollection.collection_id = tL_starGiftCollection2.collection_id;
                        ConnectionsManager.getInstance(i12).sendRequest(deletestargiftcollection, null);
                    }
                    opaVar.f(true);
                    gtc gtcVar = opaVar.n;
                    if (i10 < w6bVar.d().size()) {
                        i10++;
                    }
                    gtcVar.f(-1, i10);
                    opaVar.r();
                    return;
                }
                return;
            case 3:
                p89.p((e) this.c, this.b + 1, (n89) this.d);
                return;
            case 4:
                gc9 gc9Var = (gc9) this.c;
                int i13 = this.b;
                TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) this.d;
                int i14 = gc9Var.f;
                TextView textView = gc9Var.b;
                db7 db7Var = gc9Var.s;
                ImageView imageView = gc9Var.d;
                mf0 mf0Var = gc9Var.e;
                ArrayList arrayList = gc9Var.r;
                ArrayList arrayList2 = gc9Var.n;
                if (arrayList2.isEmpty() || arrayList2.size() < i13) {
                    G = ki6.G(i13, "ReactionsCount", new Object[0]);
                } else {
                    G = String.format(ki6.J0(i13, "Reacted"), i13 == arrayList2.size() ? String.valueOf(i13) : i13 + "/" + arrayList2.size());
                }
                if (gc9Var.getMeasuredWidth() > 0) {
                    gc9Var.w = gc9Var.getMeasuredWidth();
                }
                textView.setText(G);
                TLRPC.TL_messageReactions tL_messageReactions = db7Var.k.reactions;
                if (tL_messageReactions != null && tL_messageReactions.results.size() == 1 && !tL_messages_messageReactionsList.reactions.isEmpty()) {
                    ArrayList arrayList3 = sy6.d0(i14).h;
                    int size4 = arrayList3.size();
                    int i15 = 0;
                    while (i15 < size4) {
                        Object obj = arrayList3.get(i15);
                        i15++;
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction.reaction.equals(tL_messages_messageReactionsList.reactions.get(0).reaction)) {
                            mf0Var.o(vt5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", null, tL_availableReaction);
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
                                TLRPC.Peer peer = db7Var.k.from_id;
                                if (peer != null) {
                                    i6 = i16;
                                    if (user2.id != peer.user_id) {
                                        int i17 = i7;
                                        while (true) {
                                            if (i17 < arrayList.size()) {
                                                i5 = size;
                                                if (((fc9) arrayList.get(i17)).b != user2.id) {
                                                    i17++;
                                                    size = i5;
                                                }
                                            } else {
                                                i5 = size;
                                                arrayList.add(new fc9(0, user2));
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
                                TLRPC.Peer peer2 = db7Var.k.from_id;
                                if (peer2 != null && chat2.id != peer2.user_id) {
                                    while (true) {
                                        if (i4 < arrayList.size()) {
                                            i4 = ((fc9) arrayList.get(i4)).b != (-chat2.id) ? i4 + 1 : 0;
                                        } else {
                                            arrayList.add(new fc9(0, chat2));
                                        }
                                    }
                                }
                            }
                            ro4 ro4Var = gc9Var.a;
                            sd0 sd0Var = gc9Var.c;
                            gc9Var.setEnabled(arrayList.size() <= 0);
                            for (i3 = 0; i3 < 3; i3++) {
                                if (i3 < arrayList.size()) {
                                    sd0Var.b(i3, i14, ((fc9) arrayList.get(i3)).a);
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
                                    if (ki6.a0) {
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
                            if (ki6.a0) {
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
                ro4 ro4Var2 = gc9Var.a;
                sd0 sd0Var2 = gc9Var.c;
                gc9Var.setEnabled(arrayList.size() <= 0);
                while (i3 < 3) {
                }
                size3 = arrayList.size();
                if (size3 != 1) {
                }
                f = M;
                if (ki6.a0) {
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
                wy9 wy9Var = (wy9) this.d;
                m41.b0(eVar).c(ki6.M0(2131754481, null)).j();
                oj7.s1(i18).n0(false);
                bm.f3(wy9Var);
                return;
            case 6:
                Runnable runnable = (Runnable) this.c;
                m41 m41Var = (m41) this.d;
                int i19 = this.b;
                runnable.run();
                m41Var.c(ki6.M0(2131754481, null)).j();
                oj7.s1(i19).n0(false);
                return;
            case 7:
                wu9 wu9Var = (wu9) this.c;
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.d;
                int i20 = this.b;
                zu9 m = wu9Var.getGrid().m(pagetablecell);
                if (m != null) {
                    bp9 bp9Var = m.a;
                    bp9Var.P();
                    bp9Var.setSelection(Math.max(0, Math.min(i20, bp9Var.length())));
                    return;
                }
                return;
            case 8:
                v6a v6aVar = (v6a) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                int i21 = this.b;
                message.send_state = 0;
                uv7 notificationCenter = v6aVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(message.id);
                Integer valueOf2 = Integer.valueOf(message.id);
                Long valueOf3 = Long.valueOf(message.dialog_id);
                Integer valueOf4 = Integer.valueOf(i21);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message, valueOf3, 0L, valueOf4, bool);
                v6aVar.getNotificationCenter().k(22, Integer.valueOf(message.id), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i21), bool);
                v6aVar.getSendMessagesHelper().c0(message.id);
                v6aVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 9:
                tna tnaVar = (tna) this.c;
                int i22 = this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                rna rnaVar = tnaVar.e;
                wna wnaVar = tnaVar.L;
                if (i22 == tnaVar.r) {
                    tnaVar.b();
                    tnaVar.J = false;
                    tnaVar.w = i22;
                    if (tnaVar.s != i22) {
                        rnaVar.b();
                    }
                    wma wmaVar = wnaVar.w1;
                    tna tnaVar2 = wnaVar.D1;
                    if (wmaVar.getAdapter() != tnaVar2) {
                        wnaVar.C0();
                        tnaVar2.f();
                    }
                    for (int i23 = 0; i23 < arrayList6.size(); i23++) {
                        TLObject tLObject = ((kna) arrayList6.get(i23)).b;
                        if (tLObject instanceof TLRPC.User) {
                            oj7.s1(wnaVar.a).j4((TLRPC.User) tLObject, true, false);
                        } else if (tLObject instanceof TLRPC.Chat) {
                            oj7.s1(wnaVar.a).b4((TLRPC.Chat) tLObject, true);
                        }
                    }
                    Object[] objArr = !tnaVar.d.isEmpty() && arrayList6.isEmpty();
                    if (tnaVar.d.isEmpty()) {
                        arrayList6.isEmpty();
                    }
                    if (objArr != false) {
                        wnaVar.C0();
                    }
                    tnaVar.d = arrayList6;
                    rnaVar.f(arrayList6, null);
                    int i24 = tnaVar.K;
                    if (tnaVar.b() != 0 || rnaVar.e() || tnaVar.J) {
                        wnaVar.o2.b(i24);
                    } else {
                        wnaVar.H1.e(false, true);
                    }
                    tnaVar.f();
                    wnaVar.y0(true);
                    return;
                }
                return;
            case 10:
                tsa tsaVar = (tsa) this.c;
                tsaVar.N(this.b, (gg9) this.d, false);
                tsaVar.O1 = null;
                return;
            case 11:
                ((tsa) this.c).E0(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 12:
                e eVar2 = (e) this.c;
                wo6 wo6Var = (wo6) this.d;
                int i25 = this.b;
                if (eVar2 instanceof gw1) {
                    gw1 gw1Var = (gw1) eVar2;
                    gw1Var.h6();
                    undoView = gw1Var.N3;
                } else if (eVar2 instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar2).M;
                }
                if (undoView != null) {
                    if (wo6Var.m() == 1) {
                        undoView.m(((TLRPC.Dialog) wo6Var.n(0)).id, Integer.valueOf(i25), 53);
                        return;
                    } else {
                        undoView.k(0L, 53, Integer.valueOf(i25), Integer.valueOf(wo6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 13:
                fsa fsaVar = (fsa) this.c;
                int i26 = this.b;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) this.d;
                if (i26 == fsaVar.F) {
                    fsaVar.E = ConnectionsManager.getInstance(fsaVar.d).sendRequest(tL_messages_search, new o32(fsaVar, i26, b));
                    return;
                }
                return;
            case 14:
                fsa fsaVar2 = (fsa) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i27 = this.b;
                ArrayList arrayList7 = fsaVar2.h;
                int i28 = fsaVar2.d;
                if ((tLObject2 instanceof TLRPC.messages_Messages) && i27 == fsaVar2.F) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                    oj7.s1(i28).k4(messages_messages.users, false);
                    oj7.s1(i28).d4(messages_messages.chats, false);
                    cm7.a0(i28).q1(messages_messages.users, messages_messages.chats, true, true);
                    for (int i29 = 0; i29 < messages_messages.messages.size(); i29++) {
                        db7 db7Var2 = new db7(i28, messages_messages.messages.get(i29), false, true);
                        if (db7Var2.B2()) {
                            db7Var2.T2 = true;
                        }
                        db7Var2.O5(fsaVar2.x, true);
                        arrayList7.add(db7Var2);
                    }
                    fsaVar2.w = messages_messages.count;
                    if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                        fsaVar2.s = arrayList7.size() >= messages_messages.count;
                    } else if (messages_messages instanceof TLRPC.TL_messages_messages) {
                        fsaVar2.s = true;
                    }
                    fsaVar2.G(false);
                    fsaVar2.r = false;
                    fsaVar2.E = -1;
                    return;
                }
                return;
            case 15:
                dxa dxaVar = (dxa) this.c;
                int i30 = this.b;
                yd2 yd2Var = (yd2) this.d;
                dxaVar.Z0 = false;
                if (!dxaVar.W0 && dxaVar.X0) {
                    dxaVar.y(true);
                    return;
                }
                dxaVar.n0 = dxaVar.g1[0];
                dxaVar.g();
                lt3.q(i30).v(yd2Var);
                dxaVar.E();
                dxaVar.t();
                return;
            case 16:
                t3b t3bVar = (t3b) this.c;
                int i31 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
                int[] iArr = t3bVar.W;
                p3b p3bVar = t3bVar.f;
                n3b n3bVar = t3bVar.h;
                if (starGift != null) {
                    r3b r3bVar = new r3b(t3bVar.getContext());
                    r3bVar.a(starGift, false);
                    r3bVar.setRotation(180.0f);
                    n3bVar.f(i31, r3bVar);
                    r3bVar.setScaleX(0.5f);
                    r3bVar.setScaleY(0.5f);
                    r3bVar.setAlpha(0.0f);
                    ViewPropertyAnimator duration = r3bVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(520L);
                    f73 f73Var = f73.h;
                    ViewPropertyAnimator interpolator = duration.setInterpolator(f73Var);
                    interpolator.setUpdateListener(new gaa(t3bVar, (byte) 14));
                    interpolator.start();
                    n3bVar.a[i31].setVisibility(8);
                    p3bVar.setVisibility(0);
                    p3bVar.setAlpha(0.0f);
                    p3bVar.animate().alpha(0.5f).setDuration(820L).setInterpolator(f73Var).start();
                    return;
                }
                FrameLayout frameLayout = new FrameLayout(t3bVar.getContext());
                jb9 jb9Var = new jb9(t3bVar.getContext());
                jb9Var.f(R.raw.gift_broken, 32, 32, null);
                frameLayout.addView(jb9Var, l3f.e(32, 32, 17));
                jb9Var.setScaleX(0.5f);
                jb9Var.setScaleY(0.5f);
                jb9Var.setAlpha(0.0f);
                jb9Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                t3bVar.n0 = jb9Var;
                frameLayout.setBackground(new h4b(bm.M(12.0f), gyb.p1(0.075f, -1)));
                n3bVar.a[i31].setVisibility(8);
                frameLayout.setRotation(180.0f);
                n3bVar.f(i31, frameLayout);
                t3bVar.G.a(iArr[2], iArr[3]);
                s3b s3bVar = t3bVar.b;
                int[] iArr2 = t3bVar.V;
                s3bVar.a(iArr2[2], iArr2[3]);
                p3bVar.a(iArr[3], iArr[2]);
                return;
            case 17:
                ((j1b) this.d).a(ki6.a0(null, null, 2131749994, fc.K0(this.b)), (k4b) this.c, Boolean.FALSE);
                return;
            case 18:
                g7b g7bVar = (g7b) this.c;
                int i32 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                boolean[] zArr = g7bVar.r;
                ArrayList[] arrayListArr = g7bVar.q;
                int i33 = g7bVar.a;
                g7bVar.t[i32] = false;
                if (tLObject3 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject3;
                    oj7.s1(i33).k4(starsStatus.users, false);
                    oj7.s1(i33).d4(starsStatus.chats, false);
                    arrayListArr[i32].addAll(starsStatus.history);
                    zArr[i32] = !arrayListArr[i32].isEmpty() || zArr[i32];
                    boolean[] zArr2 = g7bVar.u;
                    boolean z = (starsStatus.flags & 1) == 0;
                    zArr2[i32] = z;
                    g7bVar.s[i32] = z ? null : starsStatus.next_offset;
                    g7bVar.j0(starsStatus.balance);
                    uv7.f(i33).k(uv7.C3, new Object[0]);
                    return;
                }
                return;
            case 19:
                v11.u((Context) this.c, "https://" + oj7.s1(this.b).P2 + "/nft/" + ((String) this.d));
                return;
            case 20:
                ?? r1 = this.b;
                Integer num = (Integer) this.c;
                f fVar = (f) this.d;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = cm7.a0(r1).b;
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
                    SQLiteDatabase sQLiteDatabase2 = cm7.a0(i34).b;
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
                geb gebVar = (geb) this.c;
                wo6 wo6Var2 = (wo6) this.d;
                int i35 = this.b;
                e eVar3 = gebVar.Q2.B1;
                if (eVar3 instanceof gw1) {
                    gw1 gw1Var2 = (gw1) eVar3;
                    gw1Var2.h6();
                    undoView2 = gw1Var2.N3;
                } else if (eVar3 instanceof ProfileActivity) {
                    undoView2 = ((ProfileActivity) eVar3).M;
                }
                if (undoView2 != null) {
                    if (wo6Var2.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) wo6Var2.n(0)).id, Integer.valueOf(i35), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i35), Integer.valueOf(wo6Var2.m()), null, null);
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
                bm.f3(new mf4(this.b, ((cm7) this.c).k0(new ArrayList((HashSet) this.d))));
                return;
            case 25:
                jmb jmbVar = (jmb) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i37 = this.b;
                smb smbVar = jmbVar.d;
                imb imbVar = smbVar.o0;
                int i38 = smbVar.h;
                imbVar.B0 = arrayList9;
                imbVar.z0 = i38;
                imbVar.setAdapter(null);
                imbVar.setAdapter(imbVar.A0);
                imbVar.setCurrentItem(i37);
                imbVar.D0 = true;
                return;
            case 26:
                hpb hpbVar = (hpb) this.c;
                String str2 = (String) this.d;
                int i39 = this.b;
                ArrayList arrayList10 = new ArrayList(1);
                oy6 oy6Var = new oy6();
                oy6Var.a = str2;
                oy6Var.b = null;
                arrayList10.add(oy6Var);
                sy6.d0(hpbVar.a).Q(arrayList10, 15, false, false, new sla((Object) hpbVar, i39, (Object) str2, (Object) arrayList10, (byte) 12));
                return;
            case 27:
                lub lubVar = (lub) this.c;
                cm7 cm7Var = (cm7) this.d;
                int i40 = this.b;
                ArrayList arrayList11 = new ArrayList();
                wo6 wo6Var3 = new wo6();
                wo6 wo6Var4 = new wo6();
                try {
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase3 = cm7Var.b;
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
                        cm7Var.m0(arrayList12, arrayList14, false);
                        int size6 = arrayList14.size();
                        int i41 = 0;
                        while (i41 < size6) {
                            Object obj2 = arrayList14.get(i41);
                            i41++;
                            TLRPC.User user3 = (TLRPC.User) obj2;
                            wo6Var3.k(user3.id, user3);
                        }
                    }
                    if (!arrayList13.isEmpty()) {
                        ArrayList arrayList15 = new ArrayList();
                        cm7Var.R(TextUtils.join(",", arrayList13), arrayList15);
                        int size7 = arrayList15.size();
                        while (i7 < size7) {
                            Object obj3 = arrayList15.get(i7);
                            i7++;
                            TLRPC.Chat chat3 = (TLRPC.Chat) obj3;
                            wo6Var4.k(chat3.id, chat3);
                        }
                    }
                } catch (Exception e4) {
                    cg4.g(e4, true);
                }
                bm.f3(new lhb(lubVar, i40, arrayList11, wo6Var3, wo6Var4, (byte) 1));
                return;
            case 28:
                a();
                return;
            default:
                bm.f3(new sla(this.c, this.d, this.b, (Object) oqb.c(bm.p, R.raw.default_pattern, bm.M(120.0f), bm.M(140.0f), -16777216, 1), (byte) 15));
                return;
        }
    }

    public /* synthetic */ ly8(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ ly8(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
