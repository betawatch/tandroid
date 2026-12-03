// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p49(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x096c  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x09bb  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x09fe  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0a09  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0a2f  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0a46  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0a3b  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0a00  */
    /* JADX WARN: Type inference failed for: r1v78, types: [int] */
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
        byte b2 = 7;
        UndoView undoView = null;
        r15 = null;
        String str = null;
        UndoView undoView2 = null;
        SQLiteCursor sQLiteCursor2 = null;
        SQLiteCursor sQLiteCursor3 = null;
        int i7 = 0;
        switch (this.a) {
            case 0:
                t49.p((e) this.c, this.b + 1, (q49) this.d);
                return;
            case 1:
                k89 k89Var = (k89) this.c;
                int i8 = this.b;
                TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) this.d;
                int i9 = k89Var.f;
                TextView textView = k89Var.b;
                s87 s87Var = k89Var.s;
                ImageView imageView = k89Var.d;
                af0 af0Var = k89Var.e;
                ArrayList arrayList = k89Var.r;
                ArrayList arrayList2 = k89Var.n;
                if (arrayList2.isEmpty() || arrayList2.size() < i8) {
                    G = of6.G(i8, "ReactionsCount", new Object[0]);
                } else {
                    G = String.format(of6.J0(i8, "Reacted"), i8 == arrayList2.size() ? String.valueOf(i8) : i8 + "/" + arrayList2.size());
                }
                if (k89Var.getMeasuredWidth() > 0) {
                    k89Var.w = k89Var.getMeasuredWidth();
                }
                textView.setText(G);
                TLRPC.TL_messageReactions tL_messageReactions = s87Var.k.reactions;
                if (tL_messageReactions != null && tL_messageReactions.results.size() == 1 && !tL_messages_messageReactionsList.reactions.isEmpty()) {
                    ArrayList arrayList3 = gw6.d0(i9).h;
                    int size4 = arrayList3.size();
                    int i10 = 0;
                    while (i10 < size4) {
                        Object obj = arrayList3.get(i10);
                        i10++;
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction.reaction.equals(tL_messages_messageReactionsList.reactions.get(0).reaction)) {
                            af0Var.o(cr5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", null, tL_availableReaction);
                            af0Var.setVisibility(0);
                            af0Var.setAlpha(0.0f);
                            af0Var.animate().alpha(1.0f).start();
                            imageView.setVisibility(8);
                            ArrayList<TLRPC.User> arrayList4 = tL_messages_messageReactionsList.users;
                            size = arrayList4.size();
                            i = 0;
                            while (i < size) {
                                TLRPC.User user = arrayList4.get(i);
                                i++;
                                TLRPC.User user2 = user;
                                TLRPC.Peer peer = s87Var.k.from_id;
                                if (peer == null || user2.id == peer.user_id) {
                                    i6 = i9;
                                } else {
                                    int i11 = i7;
                                    while (true) {
                                        if (i11 < arrayList.size()) {
                                            i6 = i9;
                                            if (((j89) arrayList.get(i11)).b != user2.id) {
                                                i11++;
                                                i9 = i6;
                                            }
                                        } else {
                                            i6 = i9;
                                            arrayList.add(new j89(0, user2));
                                        }
                                    }
                                }
                                i9 = i6;
                                i7 = 0;
                            }
                            int i12 = i9;
                            ArrayList<TLRPC.Chat> arrayList5 = tL_messages_messageReactionsList.chats;
                            size2 = arrayList5.size();
                            i2 = 0;
                            while (i2 < size2) {
                                TLRPC.Chat chat = arrayList5.get(i2);
                                i2++;
                                TLRPC.Chat chat2 = chat;
                                TLRPC.Peer peer2 = s87Var.k.from_id;
                                if (peer2 != null && chat2.id != peer2.user_id) {
                                    while (true) {
                                        if (i5 < arrayList.size()) {
                                            i5 = ((j89) arrayList.get(i5)).b != (-chat2.id) ? i5 + 1 : 0;
                                        } else {
                                            arrayList.add(new j89(0, chat2));
                                        }
                                    }
                                }
                            }
                            kn4 kn4Var = k89Var.a;
                            gd0 gd0Var = k89Var.c;
                            k89Var.setEnabled(arrayList.size() <= 0);
                            i3 = 0;
                            while (i3 < 3) {
                                if (i3 < arrayList.size()) {
                                    i4 = i12;
                                    gd0Var.b(i3, i4, ((j89) arrayList.get(i3)).a);
                                } else {
                                    i4 = i12;
                                    gd0Var.b(i3, i4, null);
                                }
                                i3++;
                                i12 = i4;
                            }
                            size3 = arrayList.size();
                            if (size3 != 1) {
                                M = ol.M(24.0f);
                            } else {
                                if (size3 != 2) {
                                    f = 0.0f;
                                    if (of6.a0) {
                                        f = ol.M(12.0f);
                                    }
                                    gd0Var.setTranslationX(f);
                                    gd0Var.a(false);
                                    textView.animate().alpha(1.0f).setDuration(220L).start();
                                    gd0Var.animate().alpha(1.0f).setDuration(220L).start();
                                    kn4Var.animate().alpha(0.0f).setDuration(220L).setListener(new zh4(kn4Var)).start();
                                    return;
                                }
                                M = ol.M(12.0f);
                            }
                            f = M;
                            if (of6.a0) {
                            }
                            gd0Var.setTranslationX(f);
                            gd0Var.a(false);
                            textView.animate().alpha(1.0f).setDuration(220L).start();
                            gd0Var.animate().alpha(1.0f).setDuration(220L).start();
                            kn4Var.animate().alpha(0.0f).setDuration(220L).setListener(new zh4(kn4Var)).start();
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
                int i122 = i9;
                ArrayList<TLRPC.Chat> arrayList52 = tL_messages_messageReactionsList.chats;
                size2 = arrayList52.size();
                i2 = 0;
                while (i2 < size2) {
                }
                kn4 kn4Var2 = k89Var.a;
                gd0 gd0Var2 = k89Var.c;
                k89Var.setEnabled(arrayList.size() <= 0);
                i3 = 0;
                while (i3 < 3) {
                }
                size3 = arrayList.size();
                if (size3 != 1) {
                }
                f = M;
                if (of6.a0) {
                }
                gd0Var2.setTranslationX(f);
                gd0Var2.a(false);
                textView.animate().alpha(1.0f).setDuration(220L).start();
                gd0Var2.animate().alpha(1.0f).setDuration(220L).start();
                kn4Var2.animate().alpha(0.0f).setDuration(220L).setListener(new zh4(kn4Var2)).start();
                return;
            case 2:
                e eVar = (e) this.c;
                int i13 = this.b;
                zo9 zo9Var = (zo9) this.d;
                b41.b0(eVar).c(of6.M0(2131754481, null)).j();
                yg7.s1(i13).n0(false);
                ol.d3(zo9Var);
                return;
            case 3:
                Runnable runnable = (Runnable) this.c;
                b41 b41Var = (b41) this.d;
                int i14 = this.b;
                runnable.run();
                b41Var.c(of6.M0(2131754481, null)).j();
                yg7.s1(i14).n0(false);
                return;
            case 4:
                gr9 gr9Var = (gr9) this.c;
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.d;
                int i15 = this.b;
                jr9 m = gr9Var.getGrid().m(pagetablecell);
                if (m != null) {
                    ml9 ml9Var = m.a;
                    ml9Var.P();
                    ml9Var.setSelection(Math.max(0, Math.min(i15, ml9Var.length())));
                    return;
                }
                return;
            case 5:
                g3a g3aVar = (g3a) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                int i16 = this.b;
                message.send_state = 0;
                ds7 notificationCenter = g3aVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(message.id);
                Integer valueOf2 = Integer.valueOf(message.id);
                Long valueOf3 = Long.valueOf(message.dialog_id);
                Integer valueOf4 = Integer.valueOf(i16);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message, valueOf3, 0L, valueOf4, bool);
                g3aVar.getNotificationCenter().k(22, Integer.valueOf(message.id), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i16), bool);
                g3aVar.getSendMessagesHelper().c0(message.id);
                g3aVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 6:
                vja vjaVar = (vja) this.c;
                int i17 = this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                tja tjaVar = vjaVar.e;
                yja yjaVar = vjaVar.L;
                if (i17 == vjaVar.r) {
                    vjaVar.b();
                    vjaVar.J = false;
                    vjaVar.w = i17;
                    if (vjaVar.s != i17) {
                        tjaVar.b();
                    }
                    yia yiaVar = yjaVar.w1;
                    vja vjaVar2 = yjaVar.D1;
                    if (yiaVar.getAdapter() != vjaVar2) {
                        yjaVar.C0();
                        vjaVar2.f();
                    }
                    for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                        TLObject tLObject = ((nja) arrayList6.get(i18)).b;
                        if (tLObject instanceof TLRPC.User) {
                            yg7.s1(yjaVar.a).h4((TLRPC.User) tLObject, true, false);
                        } else if (tLObject instanceof TLRPC.Chat) {
                            yg7.s1(yjaVar.a).Z3((TLRPC.Chat) tLObject, true);
                        }
                    }
                    Object[] objArr = !vjaVar.d.isEmpty() && arrayList6.isEmpty();
                    if (vjaVar.d.isEmpty()) {
                        arrayList6.isEmpty();
                    }
                    if (objArr != false) {
                        yjaVar.C0();
                    }
                    vjaVar.d = arrayList6;
                    tjaVar.f(arrayList6, null);
                    int i19 = vjaVar.K;
                    if (vjaVar.b() != 0 || tjaVar.e() || vjaVar.J) {
                        yjaVar.o2.b(i19);
                    } else {
                        yjaVar.H1.e(false, true);
                    }
                    vjaVar.f();
                    yjaVar.y0(true);
                    return;
                }
                return;
            case 7:
                toa toaVar = (toa) this.c;
                toaVar.L(this.b, (lc9) this.d, false);
                toaVar.N1 = null;
                return;
            case 8:
                ((toa) this.c).A0(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 9:
                e eVar2 = (e) this.c;
                zl6 zl6Var = (zl6) this.d;
                int i20 = this.b;
                if (eVar2 instanceof bw1) {
                    bw1 bw1Var = (bw1) eVar2;
                    bw1Var.i6();
                    undoView = bw1Var.N3;
                } else if (eVar2 instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar2).M;
                }
                if (undoView != null) {
                    if (zl6Var.m() == 1) {
                        undoView.m(((TLRPC.Dialog) zl6Var.n(0)).id, Integer.valueOf(i20), 53);
                        return;
                    } else {
                        undoView.k(0L, 53, Integer.valueOf(i20), Integer.valueOf(zl6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 10:
                foa foaVar = (foa) this.c;
                int i21 = this.b;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) this.d;
                if (i21 == foaVar.F) {
                    foaVar.E = ConnectionsManager.getInstance(foaVar.d).sendRequest(tL_messages_search, new j32(foaVar, i21, b));
                    return;
                }
                return;
            case 11:
                foa foaVar2 = (foa) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i22 = this.b;
                ArrayList arrayList7 = foaVar2.h;
                int i23 = foaVar2.d;
                if ((tLObject2 instanceof TLRPC.messages_Messages) && i22 == foaVar2.F) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                    yg7.s1(i23).i4(messages_messages.users, false);
                    yg7.s1(i23).b4(messages_messages.chats, false);
                    oj7.a0(i23).n1(messages_messages.users, messages_messages.chats, true, true);
                    for (int i24 = 0; i24 < messages_messages.messages.size(); i24++) {
                        s87 s87Var2 = new s87(i23, messages_messages.messages.get(i24), false, true);
                        if (s87Var2.z2()) {
                            s87Var2.S2 = true;
                        }
                        s87Var2.K5(foaVar2.x, true);
                        arrayList7.add(s87Var2);
                    }
                    foaVar2.w = messages_messages.count;
                    if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                        foaVar2.s = arrayList7.size() >= messages_messages.count;
                    } else if (messages_messages instanceof TLRPC.TL_messages_messages) {
                        foaVar2.s = true;
                    }
                    foaVar2.G(false);
                    foaVar2.r = false;
                    foaVar2.E = -1;
                    return;
                }
                return;
            case 12:
                dta dtaVar = (dta) this.c;
                int i25 = this.b;
                ld2 ld2Var = (ld2) this.d;
                dtaVar.Z0 = false;
                if (!dtaVar.W0 && dtaVar.X0) {
                    dtaVar.y(true);
                    return;
                }
                dtaVar.n0 = dtaVar.g1[0];
                dtaVar.g();
                ms3.q(i25).v(ld2Var);
                dtaVar.E();
                dtaVar.t();
                return;
            case 13:
                oza ozaVar = (oza) this.c;
                int i26 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
                int[] iArr = ozaVar.W;
                kza kzaVar = ozaVar.f;
                iza izaVar = ozaVar.h;
                if (starGift != null) {
                    mza mzaVar = new mza(ozaVar.getContext());
                    mzaVar.a(starGift, false);
                    mzaVar.setRotation(180.0f);
                    izaVar.f(i26, mzaVar);
                    mzaVar.setScaleX(0.5f);
                    mzaVar.setScaleY(0.5f);
                    mzaVar.setAlpha(0.0f);
                    ViewPropertyAnimator duration = mzaVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(520L);
                    j63 j63Var = j63.h;
                    ViewPropertyAnimator interpolator = duration.setInterpolator(j63Var);
                    interpolator.setUpdateListener(new cja(ozaVar, b2));
                    interpolator.start();
                    izaVar.a[i26].setVisibility(8);
                    kzaVar.setVisibility(0);
                    kzaVar.setAlpha(0.0f);
                    kzaVar.animate().alpha(0.5f).setDuration(820L).setInterpolator(j63Var).start();
                    return;
                }
                FrameLayout frameLayout = new FrameLayout(ozaVar.getContext());
                n79 n79Var = new n79(ozaVar.getContext());
                n79Var.f(R.raw.gift_broken, 32, 32, null);
                frameLayout.addView(n79Var, sye.e(32, 32, 17));
                n79Var.setScaleX(0.5f);
                n79Var.setScaleY(0.5f);
                n79Var.setAlpha(0.0f);
                n79Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                ozaVar.m0 = n79Var;
                frameLayout.setBackground(new c0b(ol.M(12.0f), wtb.p1(0.075f, -1)));
                izaVar.a[i26].setVisibility(8);
                frameLayout.setRotation(180.0f);
                izaVar.f(i26, frameLayout);
                ozaVar.G.a(iArr[2], iArr[3]);
                nza nzaVar = ozaVar.b;
                int[] iArr2 = ozaVar.V;
                nzaVar.a(iArr2[2], iArr2[3]);
                kzaVar.a(iArr[3], iArr[2]);
                return;
            case 14:
                ((fxa) this.d).a(of6.a0(null, null, 2131749996, cc.J0(this.b)), (f0b) this.c, Boolean.FALSE);
                return;
            case 15:
                b3b b3bVar = (b3b) this.c;
                int i27 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                boolean[] zArr = b3bVar.r;
                ArrayList[] arrayListArr = b3bVar.q;
                int i28 = b3bVar.a;
                b3bVar.t[i27] = false;
                if (tLObject3 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject3;
                    yg7.s1(i28).i4(starsStatus.users, false);
                    yg7.s1(i28).b4(starsStatus.chats, false);
                    arrayListArr[i27].addAll(starsStatus.history);
                    zArr[i27] = !arrayListArr[i27].isEmpty() || zArr[i27];
                    boolean[] zArr2 = b3bVar.u;
                    r3 = (starsStatus.flags & 1) == 0;
                    zArr2[i27] = r3;
                    b3bVar.s[i27] = r3 ? null : starsStatus.next_offset;
                    b3bVar.j0(starsStatus.balance);
                    ds7.f(i28).k(ds7.A3, new Object[0]);
                    return;
                }
                return;
            case 16:
                k11.u((Context) this.c, "https://" + yg7.s1(this.b).N2 + "/nft/" + ((String) this.d));
                return;
            case 17:
                ?? r1 = this.b;
                Integer num = (Integer) this.c;
                f fVar = (f) this.d;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = oj7.a0(r1).b;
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
                                ue4.g(e, true);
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
            case 18:
                int i29 = this.b;
                TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups = (TLRPC.TL_messages_emojiGroups) this.c;
                Integer num2 = (Integer) this.d;
                try {
                    SQLiteDatabase sQLiteDatabase2 = oj7.a0(i29).b;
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
                    ue4.g(e3, true);
                    return;
                }
            case 19:
                aab aabVar = (aab) this.c;
                zl6 zl6Var2 = (zl6) this.d;
                int i30 = this.b;
                e eVar3 = aabVar.Q2.B1;
                if (eVar3 instanceof bw1) {
                    bw1 bw1Var2 = (bw1) eVar3;
                    bw1Var2.i6();
                    undoView2 = bw1Var2.N3;
                } else if (eVar3 instanceof ProfileActivity) {
                    undoView2 = ((ProfileActivity) eVar3).M;
                }
                if (undoView2 != null) {
                    if (zl6Var2.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) zl6Var2.n(0)).id, Integer.valueOf(i30), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i30), Integer.valueOf(zl6Var2.m()), null, null);
                        return;
                    }
                }
                return;
            case 20:
                TLObject tLObject4 = (TLObject) this.c;
                int i31 = this.b;
                pq2 pq2Var = (pq2) this.d;
                if (tLObject4 instanceof TL_stories.TL_albums) {
                    ArrayList<TL_stories.TL_storyAlbum> arrayList8 = ((TL_stories.TL_albums) tLObject4).albums;
                    int size5 = arrayList8.size();
                    while (i7 < size5) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList8.get(i7);
                        i7++;
                        TL_stories.TL_storyAlbum tL_storyAlbum2 = tL_storyAlbum;
                        if (tL_storyAlbum2.album_id == i31) {
                            pq2Var.a(tL_storyAlbum2);
                            return;
                        }
                    }
                }
                pq2Var.a(null);
                return;
            case 21:
                ol.d3(new ee4(this.b, ((oj7) this.c).k0(new ArrayList((HashSet) this.d))));
                return;
            case 22:
                xhb xhbVar = (xhb) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i32 = this.b;
                gib gibVar = xhbVar.d;
                whb whbVar = gibVar.o0;
                int i33 = gibVar.h;
                whbVar.B0 = arrayList9;
                whbVar.z0 = i33;
                whbVar.setAdapter(null);
                whbVar.setAdapter(whbVar.A0);
                whbVar.setCurrentItem(i32);
                whbVar.D0 = true;
                return;
            case 23:
                vkb vkbVar = (vkb) this.c;
                String str2 = (String) this.d;
                int i34 = this.b;
                ArrayList arrayList10 = new ArrayList(1);
                cw6 cw6Var = new cw6();
                cw6Var.a = str2;
                cw6Var.b = null;
                arrayList10.add(cw6Var);
                gw6.d0(vkbVar.a).Q(arrayList10, 15, false, false, new ska((Object) vkbVar, i34, (Object) str2, (Object) arrayList10, (byte) 8));
                return;
            case 24:
                aqb aqbVar = (aqb) this.c;
                oj7 oj7Var = (oj7) this.d;
                int i35 = this.b;
                ArrayList arrayList11 = new ArrayList();
                zl6 zl6Var3 = new zl6();
                zl6 zl6Var4 = new zl6();
                try {
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase3 = oj7Var.b;
                    Locale locale = Locale.US;
                    SQLiteCursor queryFinalized = sQLiteDatabase3.queryFinalized("SELECT DISTINCT uid FROM media_v4 WHERE uid != 0 AND mid > 0 AND type = 4", new Object[0]);
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (!uh3.B(longValue)) {
                            arrayList11.add(Long.valueOf(longValue));
                            if (uh3.D(longValue)) {
                                arrayList12.add(Long.valueOf(longValue));
                            } else {
                                arrayList13.add(Long.valueOf(-longValue));
                            }
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList12.isEmpty()) {
                        ArrayList arrayList14 = new ArrayList();
                        oj7Var.m0(arrayList12, arrayList14, false);
                        int size6 = arrayList14.size();
                        int i36 = 0;
                        while (i36 < size6) {
                            Object obj2 = arrayList14.get(i36);
                            i36++;
                            TLRPC.User user3 = (TLRPC.User) obj2;
                            zl6Var3.k(user3.id, user3);
                        }
                    }
                    if (!arrayList13.isEmpty()) {
                        ArrayList arrayList15 = new ArrayList();
                        oj7Var.R(TextUtils.join(",", arrayList13), arrayList15);
                        int size7 = arrayList15.size();
                        while (i7 < size7) {
                            Object obj3 = arrayList15.get(i7);
                            i7++;
                            TLRPC.Chat chat3 = (TLRPC.Chat) obj3;
                            zl6Var4.k(chat3.id, chat3);
                        }
                    }
                } catch (Exception e4) {
                    ue4.g(e4, true);
                }
                ol.d3(new xpb(aqbVar, i35, arrayList11, zl6Var3, zl6Var4, (byte) 0));
                return;
            case 25:
                d0 d0Var = (d0) this.c;
                String str3 = (String) this.d;
                int i37 = this.b;
                c0 c0Var = d0Var.r.n1;
                try {
                    String lowerCase = str3.trim().toLowerCase();
                    if (lowerCase.length() == 0) {
                        d0Var.d = -1;
                        ol.d3(new ska((Object) d0Var, d0Var.d, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 10));
                        return;
                    }
                    String S0 = of6.D0().S0(lowerCase, true, false);
                    if (!lowerCase.equals(S0) && S0.length() != 0) {
                        str = S0;
                    }
                    int i38 = (str != null ? 1 : 0) + 1;
                    String[] strArr = new String[i38];
                    strArr[0] = lowerCase;
                    if (str != null) {
                        strArr[1] = str;
                    }
                    ArrayList arrayList16 = new ArrayList();
                    ArrayList arrayList17 = new ArrayList();
                    int size8 = c0Var.d.size();
                    for (int i39 = 0; i39 < size8; i39++) {
                        ArrayList arrayList18 = (ArrayList) c0Var.d.get(i39);
                        String c = y6f.c(((wub) arrayList18.get(0)).e);
                        String lowerCase2 = c.toLowerCase();
                        int i40 = 0;
                        while (true) {
                            if (i40 < i38) {
                                String str4 = strArr[i40];
                                if (lowerCase2.contains(str4)) {
                                    arrayList16.add(arrayList18);
                                    arrayList17.add(d0.E(c, str4));
                                } else {
                                    i40++;
                                }
                            }
                        }
                    }
                    ol.d3(new ska((Object) d0Var, i37, (Object) arrayList16, (Object) arrayList17, (byte) 10));
                    return;
                } catch (Exception e5) {
                    ue4.g(e5, true);
                    return;
                }
            case 26:
                ol.d3(new ska(this.c, this.d, this.b, (Object) cmb.c(ol.p, R.raw.default_pattern, ol.M(120.0f), ol.M(140.0f), -16777216, 1), (byte) 11));
                return;
            case 27:
                ((zxb) this.c).b((short[]) this.d, this.b);
                return;
            case 28:
                izb izbVar = (izb) this.c;
                hm1 hm1Var = (hm1) this.d;
                int i41 = this.b;
                bw1 bw1Var3 = hm1Var.b;
                int i42 = bw1.Ed;
                bw1Var3.Ta(i41);
                if (i41 != 1 && i41 != 13) {
                    r3 = false;
                }
                izbVar.b(r3);
                return;
            default:
                s87 s87Var3 = (s87) this.c;
                fd2 fd2Var = (fd2) this.d;
                int i43 = this.b;
                HashMap hashMap = r8c.Q;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(r8c.v(s87Var3)));
                }
                if (fd2Var != null) {
                    fd2Var.Y(3);
                }
                ds7.f(i43).k(ds7.A1, s87Var3);
                ds7.f(i43).k(ds7.E1, new Object[0]);
                return;
        }
    }

    public /* synthetic */ p49(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ p49(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
