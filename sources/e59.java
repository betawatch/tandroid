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
import org.telegram.ui.Components.d0;
import org.telegram.ui.Components.e0;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e59 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ e59(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    private final void a() {
        e0 e0Var = (e0) this.c;
        String str = (String) this.d;
        int i = this.b;
        d0 d0Var = e0Var.r.q1;
        try {
            String lowerCase = str.trim().toLowerCase();
            if (lowerCase.length() == 0) {
                e0Var.d = -1;
                cm.f3(new qta((Object) e0Var, e0Var.d, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 14));
                return;
            }
            String S0 = on6.D0().S0(lowerCase, true, false);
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
            int size = d0Var.d.size();
            for (int i3 = 0; i3 < size; i3++) {
                ArrayList arrayList3 = (ArrayList) d0Var.d.get(i3);
                String c = gnf.c(((o7c) arrayList3.get(0)).e);
                String lowerCase2 = c.toLowerCase();
                int i4 = 0;
                while (true) {
                    if (i4 < i2) {
                        String str2 = strArr[i4];
                        if (lowerCase2.contains(str2)) {
                            arrayList.add(arrayList3);
                            arrayList2.add(e0.E(c, str2));
                            break;
                        }
                        i4++;
                    }
                }
            }
            cm.f3(new qta((Object) e0Var, i, (Object) arrayList, (Object) arrayList2, (byte) 14));
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0855  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x089e  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x08e1  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x08ec  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x090c  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0923  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0918  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x08e3  */
    /* JADX WARN: Type inference failed for: r1v86, types: [int] */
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
        SQLiteCursor sQLiteCursor;
        TLRPC.messages_EmojiGroups messages_emojigroups;
        NativeByteBuffer byteBufferValue;
        byte b = 15;
        byte b2 = 4;
        UndoView undoView = null;
        UndoView undoView2 = null;
        SQLiteCursor sQLiteCursor2 = null;
        SQLiteCursor sQLiteCursor3 = null;
        int i6 = 0;
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                String str = (String) this.d;
                int i7 = this.b;
                RectF rectF = ProfileActivity.v7;
                cm.g(str);
                if (i7 == profileActivity.a3) {
                    d51.b0(profileActivity).i(on6.M0(2131753707, null)).j();
                    return;
                } else {
                    d51.b0(profileActivity).i(on6.M0(2131743714, null)).j();
                    return;
                }
            case 1:
                s79 s79Var = (s79) this.c;
                co9 co9Var = (co9) this.d;
                int i8 = this.b;
                if (co9Var.b() == i8 && s79Var.f.Y2 == i8 && co9Var.f == 2) {
                    s79Var.t(co9Var, i8);
                    return;
                }
                return;
            case 2:
                mxa mxaVar = (mxa) this.c;
                int i9 = this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                qeb qebVar = mxaVar.e;
                if (i9 != -1) {
                    int i10 = tL_starGiftCollection.collection_id;
                    int i11 = qebVar.a;
                    int f2 = qebVar.f(i10);
                    if (f2 != -1) {
                        TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) qebVar.e.remove(f2);
                        qebVar.h.remove(Integer.valueOf(tL_starGiftCollection2.collection_id));
                        TL_stars.deleteStarGiftCollection deletestargiftcollection = new TL_stars.deleteStarGiftCollection();
                        deletestargiftcollection.peer = ep7.s1(i11).j1(qebVar.b);
                        deletestargiftcollection.collection_id = tL_starGiftCollection2.collection_id;
                        ConnectionsManager.getInstance(i11).sendRequest(deletestargiftcollection, null);
                    }
                    mxaVar.f(true);
                    o3d o3dVar = mxaVar.n;
                    if (i9 < qebVar.d().size()) {
                        i9++;
                    }
                    o3dVar.f(-1, i9);
                    mxaVar.r();
                    return;
                }
                return;
            case 3:
                jf9.p((e) this.c, this.b + 1, (hf9) this.d);
                return;
            case 4:
                cj9 cj9Var = (cj9) this.c;
                int i12 = this.b;
                TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) this.d;
                int i13 = cj9Var.f;
                TextView textView = cj9Var.b;
                ug7 ug7Var = cj9Var.s;
                ImageView imageView = cj9Var.d;
                xf0 xf0Var = cj9Var.e;
                ArrayList arrayList = cj9Var.r;
                ArrayList arrayList2 = cj9Var.n;
                if (arrayList2.isEmpty() || arrayList2.size() < i12) {
                    G = on6.G(i12, "ReactionsCount", new Object[0]);
                } else {
                    G = String.format(on6.J0(i12, "Reacted"), i12 == arrayList2.size() ? String.valueOf(i12) : i12 + "/" + arrayList2.size());
                }
                if (cj9Var.getMeasuredWidth() > 0) {
                    cj9Var.w = cj9Var.getMeasuredWidth();
                }
                textView.setText(G);
                TLRPC.TL_messageReactions tL_messageReactions = ug7Var.k.reactions;
                if (tL_messageReactions != null && tL_messageReactions.results.size() == 1 && !tL_messages_messageReactionsList.reactions.isEmpty()) {
                    ArrayList arrayList3 = l47.d0(i13).h;
                    int size4 = arrayList3.size();
                    int i14 = 0;
                    while (i14 < size4) {
                        Object obj = arrayList3.get(i14);
                        i14++;
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction.reaction.equals(tL_messages_messageReactionsList.reactions.get(0).reaction)) {
                            xf0Var.o(qy5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", null, tL_availableReaction);
                            xf0Var.setVisibility(0);
                            xf0Var.setAlpha(0.0f);
                            xf0Var.animate().alpha(1.0f).start();
                            imageView.setVisibility(8);
                            ArrayList<TLRPC.User> arrayList4 = tL_messages_messageReactionsList.users;
                            size = arrayList4.size();
                            i = 0;
                            while (i < size) {
                                TLRPC.User user = arrayList4.get(i);
                                i++;
                                TLRPC.User user2 = user;
                                TLRPC.Peer peer = ug7Var.k.from_id;
                                if (peer == null || user2.id == peer.user_id) {
                                    i5 = i13;
                                } else {
                                    int i15 = i6;
                                    while (true) {
                                        if (i15 < arrayList.size()) {
                                            i5 = i13;
                                            if (((bj9) arrayList.get(i15)).b != user2.id) {
                                                i15++;
                                                i13 = i5;
                                            }
                                        } else {
                                            i5 = i13;
                                            arrayList.add(new bj9(0, user2));
                                        }
                                    }
                                }
                                i13 = i5;
                                i6 = 0;
                            }
                            int i16 = i13;
                            ArrayList<TLRPC.Chat> arrayList5 = tL_messages_messageReactionsList.chats;
                            size2 = arrayList5.size();
                            i2 = 0;
                            while (i2 < size2) {
                                TLRPC.Chat chat = arrayList5.get(i2);
                                i2++;
                                TLRPC.Chat chat2 = chat;
                                TLRPC.Peer peer2 = ug7Var.k.from_id;
                                if (peer2 != null && chat2.id != peer2.user_id) {
                                    while (true) {
                                        if (i4 < arrayList.size()) {
                                            i4 = ((bj9) arrayList.get(i4)).b != (-chat2.id) ? i4 + 1 : 0;
                                        } else {
                                            arrayList.add(new bj9(0, chat2));
                                        }
                                    }
                                }
                            }
                            js4 js4Var = cj9Var.a;
                            de0 de0Var = cj9Var.c;
                            cj9Var.setEnabled(arrayList.size() <= 0);
                            for (i3 = 0; i3 < 3; i3++) {
                                if (i3 < arrayList.size()) {
                                    de0Var.b(i3, i16, ((bj9) arrayList.get(i3)).a);
                                } else {
                                    de0Var.b(i3, i16, null);
                                }
                            }
                            size3 = arrayList.size();
                            if (size3 != 1) {
                                M = cm.M(24.0f);
                            } else {
                                if (size3 != 2) {
                                    f = 0.0f;
                                    if (on6.a0) {
                                        f = cm.M(12.0f);
                                    }
                                    de0Var.setTranslationX(f);
                                    de0Var.a(false);
                                    textView.animate().alpha(1.0f).setDuration(220L).start();
                                    de0Var.animate().alpha(1.0f).setDuration(220L).start();
                                    js4Var.animate().alpha(0.0f).setDuration(220L).setListener(new ro4(js4Var)).start();
                                    return;
                                }
                                M = cm.M(12.0f);
                            }
                            f = M;
                            if (on6.a0) {
                            }
                            de0Var.setTranslationX(f);
                            de0Var.a(false);
                            textView.animate().alpha(1.0f).setDuration(220L).start();
                            de0Var.animate().alpha(1.0f).setDuration(220L).start();
                            js4Var.animate().alpha(0.0f).setDuration(220L).setListener(new ro4(js4Var)).start();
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
                js4 js4Var2 = cj9Var.a;
                de0 de0Var2 = cj9Var.c;
                cj9Var.setEnabled(arrayList.size() <= 0);
                while (i3 < 3) {
                }
                size3 = arrayList.size();
                if (size3 != 1) {
                }
                f = M;
                if (on6.a0) {
                }
                de0Var2.setTranslationX(f);
                de0Var2.a(false);
                textView.animate().alpha(1.0f).setDuration(220L).start();
                de0Var2.animate().alpha(1.0f).setDuration(220L).start();
                js4Var2.animate().alpha(0.0f).setDuration(220L).setListener(new ro4(js4Var2)).start();
                return;
            case 5:
                e eVar = (e) this.c;
                int i17 = this.b;
                ay9 ay9Var = (ay9) this.d;
                d51.b0(eVar).c(on6.M0(2131754481, null)).j();
                ep7.s1(i17).n0(false);
                cm.f3(ay9Var);
                return;
            case 6:
                Runnable runnable = (Runnable) this.c;
                d51 d51Var = (d51) this.d;
                int i18 = this.b;
                runnable.run();
                d51Var.c(on6.M0(2131754481, null)).j();
                ep7.s1(i18).n0(false);
                return;
            case 7:
                t1a t1aVar = (t1a) this.c;
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.d;
                int i19 = this.b;
                w1a m = t1aVar.getGrid().m(pagetablecell);
                if (m != null) {
                    yv9 yv9Var = m.a;
                    yv9Var.P();
                    yv9Var.setSelection(Math.max(0, Math.min(i19, yv9Var.length())));
                    return;
                }
                return;
            case 8:
                lea leaVar = (lea) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                int i20 = this.b;
                message.send_state = 0;
                v18 notificationCenter = leaVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(message.id);
                Integer valueOf2 = Integer.valueOf(message.id);
                Long valueOf3 = Long.valueOf(message.dialog_id);
                Integer valueOf4 = Integer.valueOf(i20);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message, valueOf3, 0L, valueOf4, bool);
                leaVar.getNotificationCenter().k(22, Integer.valueOf(message.id), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i20), bool);
                leaVar.getSendMessagesHelper().c0(message.id);
                leaVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 9:
                qva qvaVar = (qva) this.c;
                int i21 = this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                ova ovaVar = qvaVar.e;
                tva tvaVar = qvaVar.O;
                if (i21 == qvaVar.r) {
                    qvaVar.b();
                    qvaVar.M = false;
                    qvaVar.w = i21;
                    if (qvaVar.s != i21) {
                        ovaVar.b();
                    }
                    uua uuaVar = tvaVar.z1;
                    qva qvaVar2 = tvaVar.G1;
                    if (uuaVar.getAdapter() != qvaVar2) {
                        tvaVar.C0();
                        qvaVar2.f();
                    }
                    for (int i22 = 0; i22 < arrayList6.size(); i22++) {
                        TLObject tLObject = ((iva) arrayList6.get(i22)).b;
                        if (tLObject instanceof TLRPC.User) {
                            ep7.s1(tvaVar.a).j4((TLRPC.User) tLObject, true, false);
                        } else if (tLObject instanceof TLRPC.Chat) {
                            ep7.s1(tvaVar.a).b4((TLRPC.Chat) tLObject, true);
                        }
                    }
                    Object[] objArr = !qvaVar.d.isEmpty() && arrayList6.isEmpty();
                    if (qvaVar.d.isEmpty()) {
                        arrayList6.isEmpty();
                    }
                    if (objArr != false) {
                        tvaVar.C0();
                    }
                    qvaVar.d = arrayList6;
                    ovaVar.f(arrayList6, null);
                    int i23 = qvaVar.N;
                    if (qvaVar.b() != 0 || ovaVar.e() || qvaVar.M) {
                        tvaVar.r2.b(i23);
                    } else {
                        tvaVar.K1.e(false, true);
                    }
                    qvaVar.f();
                    tvaVar.x0(true);
                    return;
                }
                return;
            case 10:
                m0b m0bVar = (m0b) this.c;
                m0bVar.M(this.b, (bn9) this.d, false);
                m0bVar.x1 = null;
                return;
            case 11:
                ((m0b) this.c).F0(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 12:
                e eVar2 = (e) this.c;
                cu6 cu6Var = (cu6) this.d;
                int i24 = this.b;
                if (eVar2 instanceof zw1) {
                    zw1 zw1Var = (zw1) eVar2;
                    zw1Var.o6();
                    undoView = zw1Var.Q3;
                } else if (eVar2 instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar2).P;
                }
                if (undoView != null) {
                    if (cu6Var.m() == 1) {
                        undoView.m(((TLRPC.Dialog) cu6Var.n(0)).id, Integer.valueOf(i24), 53);
                        return;
                    } else {
                        undoView.k(0L, 53, Integer.valueOf(i24), Integer.valueOf(cu6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 13:
                yza yzaVar = (yza) this.c;
                int i25 = this.b;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) this.d;
                if (i25 == yzaVar.I) {
                    yzaVar.H = ConnectionsManager.getInstance(yzaVar.d).sendRequest(tL_messages_search, new q42(yzaVar, i25, b2));
                    return;
                }
                return;
            case 14:
                yza yzaVar2 = (yza) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i26 = this.b;
                ArrayList arrayList7 = yzaVar2.h;
                int i27 = yzaVar2.d;
                if ((tLObject2 instanceof TLRPC.messages_Messages) && i26 == yzaVar2.I) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                    ep7.s1(i27).k4(messages_messages.users, false);
                    ep7.s1(i27).d4(messages_messages.chats, false);
                    sr7.a0(i27).q1(messages_messages.users, messages_messages.chats, true, true);
                    for (int i28 = 0; i28 < messages_messages.messages.size(); i28++) {
                        ug7 ug7Var2 = new ug7(i27, messages_messages.messages.get(i28), false, true);
                        if (ug7Var2.E2()) {
                            ug7Var2.T2 = true;
                        }
                        ug7Var2.R5(yzaVar2.x, true);
                        arrayList7.add(ug7Var2);
                    }
                    yzaVar2.w = messages_messages.count;
                    if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                        yzaVar2.s = arrayList7.size() >= messages_messages.count;
                    } else if (messages_messages instanceof TLRPC.TL_messages_messages) {
                        yzaVar2.s = true;
                    }
                    yzaVar2.G(false);
                    yzaVar2.r = false;
                    yzaVar2.H = -1;
                    return;
                }
                return;
            case 15:
                z4b z4bVar = (z4b) this.c;
                int i29 = this.b;
                bf2 bf2Var = (bf2) this.d;
                z4bVar.a1 = false;
                if (!z4bVar.X0 && z4bVar.Y0) {
                    z4bVar.y(true);
                    return;
                }
                z4bVar.o0 = z4bVar.h1[0];
                z4bVar.g();
                bw3.q(i29).v(bf2Var);
                z4bVar.E();
                z4bVar.t();
                return;
            case 16:
                obb obbVar = (obb) this.c;
                int i30 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
                int[] iArr = obbVar.c0;
                kbb kbbVar = obbVar.f;
                hbb hbbVar = obbVar.h;
                if (starGift != null) {
                    mbb mbbVar = new mbb(obbVar.getContext());
                    mbbVar.a(starGift, false);
                    mbbVar.setRotation(180.0f);
                    hbbVar.f(i30, mbbVar);
                    mbbVar.setScaleX(0.5f);
                    mbbVar.setScaleY(0.5f);
                    mbbVar.setAlpha(0.0f);
                    ViewPropertyAnimator duration = mbbVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(520L);
                    i83 i83Var = i83.h;
                    ViewPropertyAnimator interpolator = duration.setInterpolator(i83Var);
                    interpolator.setUpdateListener(new vha(obbVar, b));
                    interpolator.start();
                    hbbVar.a[i30].setVisibility(8);
                    kbbVar.setVisibility(0);
                    kbbVar.setAlpha(0.0f);
                    kbbVar.animate().alpha(0.5f).setDuration(820L).setInterpolator(i83Var).start();
                    return;
                }
                FrameLayout frameLayout = new FrameLayout(obbVar.getContext());
                ei9 ei9Var = new ei9(obbVar.getContext());
                ei9Var.f(R.raw.gift_broken, 32, 32, null);
                frameLayout.addView(ei9Var, zdf.e(32, 32, 17));
                ei9Var.setScaleX(0.5f);
                ei9Var.setScaleY(0.5f);
                ei9Var.setAlpha(0.0f);
                ei9Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                obbVar.q0 = ei9Var;
                frameLayout.setBackground(new ccb(cm.M(12.0f), j6c.p1(0.075f, -1)));
                hbbVar.a[i30].setVisibility(8);
                frameLayout.setRotation(180.0f);
                hbbVar.f(i30, frameLayout);
                obbVar.J.a(iArr[2], iArr[3]);
                nbb nbbVar = obbVar.b;
                int[] iArr2 = obbVar.b0;
                nbbVar.a(iArr2[2], iArr2[3]);
                kbbVar.a(iArr[3], iArr[2]);
                return;
            case 17:
                ((b9b) this.d).a(on6.a0(null, null, 2131749970, fc.R0(this.b)), (fcb) this.c, Boolean.FALSE);
                return;
            case 18:
                afb afbVar = (afb) this.c;
                int i31 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                boolean[] zArr = afbVar.r;
                ArrayList[] arrayListArr = afbVar.q;
                int i32 = afbVar.a;
                afbVar.t[i31] = false;
                if (tLObject3 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject3;
                    ep7.s1(i32).k4(starsStatus.users, false);
                    ep7.s1(i32).d4(starsStatus.chats, false);
                    arrayListArr[i31].addAll(starsStatus.history);
                    zArr[i31] = !arrayListArr[i31].isEmpty() || zArr[i31];
                    boolean[] zArr2 = afbVar.u;
                    boolean z = (starsStatus.flags & 1) == 0;
                    zArr2[i31] = z;
                    afbVar.s[i31] = z ? null : starsStatus.next_offset;
                    afbVar.j0(starsStatus.balance);
                    v18.f(i32).k(v18.C3, new Object[0]);
                    return;
                }
                return;
            case 19:
                l21.u((Context) this.c, "https://" + ep7.s1(this.b).S2 + "/nft/" + ((String) this.d));
                return;
            case 20:
                ?? r1 = this.b;
                Integer num = (Integer) this.c;
                e eVar3 = (e) this.d;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = sr7.a0(r1).b;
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
                                pj4.g(e, true);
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
            case 21:
                int i33 = this.b;
                TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups = (TLRPC.TL_messages_emojiGroups) this.c;
                Integer num2 = (Integer) this.d;
                try {
                    SQLiteDatabase sQLiteDatabase2 = sr7.a0(i33).b;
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
                    pj4.g(e3, true);
                    return;
                }
            case 22:
                zlb zlbVar = (zlb) this.c;
                cu6 cu6Var2 = (cu6) this.d;
                int i34 = this.b;
                e eVar4 = zlbVar.T2.E1;
                if (eVar4 instanceof zw1) {
                    zw1 zw1Var2 = (zw1) eVar4;
                    zw1Var2.o6();
                    undoView2 = zw1Var2.Q3;
                } else if (eVar4 instanceof ProfileActivity) {
                    undoView2 = ((ProfileActivity) eVar4).P;
                }
                if (undoView2 != null) {
                    if (cu6Var2.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) cu6Var2.n(0)).id, Integer.valueOf(i34), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i34), Integer.valueOf(cu6Var2.m()), null, null);
                        return;
                    }
                }
                return;
            case 23:
                TLObject tLObject4 = (TLObject) this.c;
                int i35 = this.b;
                ps2 ps2Var = (ps2) this.d;
                if (tLObject4 instanceof TL_stories.TL_albums) {
                    ArrayList<TL_stories.TL_storyAlbum> arrayList8 = ((TL_stories.TL_albums) tLObject4).albums;
                    int size5 = arrayList8.size();
                    while (i6 < size5) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList8.get(i6);
                        i6++;
                        TL_stories.TL_storyAlbum tL_storyAlbum2 = tL_storyAlbum;
                        if (tL_storyAlbum2.album_id == i35) {
                            ps2Var.a(tL_storyAlbum2);
                            return;
                        }
                    }
                }
                ps2Var.a(null);
                return;
            case 24:
                cm.f3(new zi4(this.b, ((sr7) this.c).k0(new ArrayList((HashSet) this.d))));
                return;
            case 25:
                bub bubVar = (bub) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i36 = this.b;
                kub kubVar = bubVar.d;
                aub aubVar = kubVar.r0;
                int i37 = kubVar.h;
                aubVar.E0 = arrayList9;
                aubVar.C0 = i37;
                aubVar.setAdapter(null);
                aubVar.setAdapter(aubVar.D0);
                aubVar.setCurrentItem(i36);
                aubVar.G0 = true;
                return;
            case 26:
                gxb gxbVar = (gxb) this.c;
                String str2 = (String) this.d;
                int i38 = this.b;
                ArrayList arrayList10 = new ArrayList(1);
                h47 h47Var = new h47();
                h47Var.a = str2;
                h47Var.b = null;
                arrayList10.add(h47Var);
                l47.d0(gxbVar.a).Q(arrayList10, 15, false, false, new qta((Object) gxbVar, i38, (Object) str2, (Object) arrayList10, (byte) 12));
                return;
            case 27:
                k2c k2cVar = (k2c) this.c;
                sr7 sr7Var = (sr7) this.d;
                int i39 = this.b;
                ArrayList arrayList11 = new ArrayList();
                cu6 cu6Var3 = new cu6();
                cu6 cu6Var4 = new cu6();
                try {
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase3 = sr7Var.b;
                    Locale locale = Locale.US;
                    SQLiteCursor queryFinalized = sQLiteDatabase3.queryFinalized("SELECT DISTINCT uid FROM media_v4 WHERE uid != 0 AND mid > 0 AND type = 4", new Object[0]);
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (!gl3.B(longValue)) {
                            arrayList11.add(Long.valueOf(longValue));
                            if (gl3.D(longValue)) {
                                arrayList12.add(Long.valueOf(longValue));
                            } else {
                                arrayList13.add(Long.valueOf(-longValue));
                            }
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList12.isEmpty()) {
                        ArrayList arrayList14 = new ArrayList();
                        sr7Var.m0(arrayList12, arrayList14, false);
                        int size6 = arrayList14.size();
                        int i40 = 0;
                        while (i40 < size6) {
                            Object obj2 = arrayList14.get(i40);
                            i40++;
                            TLRPC.User user3 = (TLRPC.User) obj2;
                            cu6Var3.k(user3.id, user3);
                        }
                    }
                    if (!arrayList13.isEmpty()) {
                        ArrayList arrayList15 = new ArrayList();
                        sr7Var.R(TextUtils.join(",", arrayList13), arrayList15);
                        int size7 = arrayList15.size();
                        while (i6 < size7) {
                            Object obj3 = arrayList15.get(i6);
                            i6++;
                            TLRPC.Chat chat3 = (TLRPC.Chat) obj3;
                            cu6Var4.k(chat3.id, chat3);
                        }
                    }
                } catch (Exception e4) {
                    pj4.g(e4, true);
                }
                cm.f3(new dpb(k2cVar, i39, arrayList11, cu6Var3, cu6Var4, (byte) 1));
                return;
            case 28:
                a();
                return;
            default:
                cm.f3(new qta(this.c, this.d, this.b, (Object) pyb.c(cm.p, R.raw.default_pattern, cm.M(120.0f), cm.M(140.0f), -16777216, 1), (byte) 15));
                return;
        }
    }

    public /* synthetic */ e59(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ e59(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
