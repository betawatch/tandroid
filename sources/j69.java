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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class j69 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ j69(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x095c  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x09ac  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x09ef  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x09fa  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0a1a  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0a31  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0a26  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x09f1  */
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
        UndoView undoView = null;
        r14 = null;
        String str = null;
        UndoView undoView2 = null;
        SQLiteCursor sQLiteCursor2 = null;
        SQLiteCursor sQLiteCursor3 = null;
        int i7 = 0;
        switch (this.a) {
            case 0:
                m69.p((e) this.c, this.b + 1, (k69) this.d);
                return;
            case 1:
                da9 da9Var = (da9) this.c;
                int i8 = this.b;
                TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) this.d;
                int i9 = da9Var.f;
                TextView textView = da9Var.b;
                k97 k97Var = da9Var.s;
                ImageView imageView = da9Var.d;
                gf0 gf0Var = da9Var.e;
                ArrayList arrayList = da9Var.r;
                ArrayList arrayList2 = da9Var.n;
                if (arrayList2.isEmpty() || arrayList2.size() < i8) {
                    G = fg6.G(i8, "ReactionsCount", new Object[0]);
                } else {
                    G = String.format(fg6.J0(i8, "Reacted"), i8 == arrayList2.size() ? String.valueOf(i8) : i8 + "/" + arrayList2.size());
                }
                if (da9Var.getMeasuredWidth() > 0) {
                    da9Var.w = da9Var.getMeasuredWidth();
                }
                textView.setText(G);
                TLRPC.TL_messageReactions tL_messageReactions = k97Var.k.reactions;
                if (tL_messageReactions != null && tL_messageReactions.results.size() == 1 && !tL_messages_messageReactionsList.reactions.isEmpty()) {
                    ArrayList arrayList3 = yw6.d0(i9).h;
                    int size4 = arrayList3.size();
                    int i10 = 0;
                    while (i10 < size4) {
                        Object obj = arrayList3.get(i10);
                        i10++;
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction.reaction.equals(tL_messages_messageReactionsList.reactions.get(0).reaction)) {
                            gf0Var.o(sr5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", null, tL_availableReaction);
                            gf0Var.setVisibility(0);
                            gf0Var.setAlpha(0.0f);
                            gf0Var.animate().alpha(1.0f).start();
                            imageView.setVisibility(8);
                            ArrayList<TLRPC.User> arrayList4 = tL_messages_messageReactionsList.users;
                            size = arrayList4.size();
                            i = 0;
                            while (i < size) {
                                TLRPC.User user = arrayList4.get(i);
                                int i11 = i + 1;
                                TLRPC.User user2 = user;
                                TLRPC.Peer peer = k97Var.k.from_id;
                                if (peer != null) {
                                    i6 = i11;
                                    if (user2.id != peer.user_id) {
                                        int i12 = i7;
                                        while (true) {
                                            if (i12 < arrayList.size()) {
                                                i5 = size;
                                                if (((ca9) arrayList.get(i12)).b != user2.id) {
                                                    i12++;
                                                    size = i5;
                                                }
                                            } else {
                                                i5 = size;
                                                arrayList.add(new ca9(0, user2));
                                            }
                                        }
                                    } else {
                                        i5 = size;
                                    }
                                } else {
                                    i5 = size;
                                    i6 = i11;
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
                                TLRPC.Peer peer2 = k97Var.k.from_id;
                                if (peer2 != null && chat2.id != peer2.user_id) {
                                    while (true) {
                                        if (i4 < arrayList.size()) {
                                            i4 = ((ca9) arrayList.get(i4)).b != (-chat2.id) ? i4 + 1 : 0;
                                        } else {
                                            arrayList.add(new ca9(0, chat2));
                                        }
                                    }
                                }
                            }
                            wn4 wn4Var = da9Var.a;
                            md0 md0Var = da9Var.c;
                            da9Var.setEnabled(arrayList.size() <= 0);
                            for (i3 = 0; i3 < 3; i3++) {
                                if (i3 < arrayList.size()) {
                                    md0Var.b(i3, i9, ((ca9) arrayList.get(i3)).a);
                                } else {
                                    md0Var.b(i3, i9, null);
                                }
                            }
                            size3 = arrayList.size();
                            if (size3 != 1) {
                                M = ul.M(24.0f);
                            } else {
                                if (size3 != 2) {
                                    f = 0.0f;
                                    if (fg6.a0) {
                                        f = ul.M(12.0f);
                                    }
                                    md0Var.setTranslationX(f);
                                    md0Var.a(false);
                                    textView.animate().alpha(1.0f).setDuration(220L).start();
                                    md0Var.animate().alpha(1.0f).setDuration(220L).start();
                                    wn4Var.animate().alpha(0.0f).setDuration(220L).setListener(new oi4(wn4Var)).start();
                                    return;
                                }
                                M = ul.M(12.0f);
                            }
                            f = M;
                            if (fg6.a0) {
                            }
                            md0Var.setTranslationX(f);
                            md0Var.a(false);
                            textView.animate().alpha(1.0f).setDuration(220L).start();
                            md0Var.animate().alpha(1.0f).setDuration(220L).start();
                            wn4Var.animate().alpha(0.0f).setDuration(220L).setListener(new oi4(wn4Var)).start();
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
                wn4 wn4Var2 = da9Var.a;
                md0 md0Var2 = da9Var.c;
                da9Var.setEnabled(arrayList.size() <= 0);
                while (i3 < 3) {
                }
                size3 = arrayList.size();
                if (size3 != 1) {
                }
                f = M;
                if (fg6.a0) {
                }
                md0Var2.setTranslationX(f);
                md0Var2.a(false);
                textView.animate().alpha(1.0f).setDuration(220L).start();
                md0Var2.animate().alpha(1.0f).setDuration(220L).start();
                wn4Var2.animate().alpha(0.0f).setDuration(220L).setListener(new oi4(wn4Var2)).start();
                return;
            case 2:
                e eVar = (e) this.c;
                int i13 = this.b;
                si9 si9Var = (si9) this.d;
                h41.b0(eVar).c(fg6.M0(2131754481, null)).j();
                qh7.s1(i13).n0(false);
                ul.e3(si9Var);
                return;
            case 3:
                Runnable runnable = (Runnable) this.c;
                h41 h41Var = (h41) this.d;
                int i14 = this.b;
                runnable.run();
                h41Var.c(fg6.M0(2131754481, null)).j();
                qh7.s1(i14).n0(false);
                return;
            case 4:
                ws9 ws9Var = (ws9) this.c;
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.d;
                int i15 = this.b;
                zs9 m = ws9Var.getGrid().m(pagetablecell);
                if (m != null) {
                    en9 en9Var = m.a;
                    en9Var.P();
                    en9Var.setSelection(Math.max(0, Math.min(i15, en9Var.length())));
                    return;
                }
                return;
            case 5:
                z4a z4aVar = (z4a) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                int i16 = this.b;
                message.send_state = 0;
                yt7 notificationCenter = z4aVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(message.id);
                Integer valueOf2 = Integer.valueOf(message.id);
                Long valueOf3 = Long.valueOf(message.dialog_id);
                Integer valueOf4 = Integer.valueOf(i16);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message, valueOf3, 0L, valueOf4, bool);
                z4aVar.getNotificationCenter().k(22, Integer.valueOf(message.id), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i16), bool);
                z4aVar.getSendMessagesHelper().c0(message.id);
                z4aVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 6:
                nla nlaVar = (nla) this.c;
                int i17 = this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                lla llaVar = nlaVar.e;
                qla qlaVar = nlaVar.L;
                if (i17 == nlaVar.r) {
                    nlaVar.b();
                    nlaVar.J = false;
                    nlaVar.w = i17;
                    if (nlaVar.s != i17) {
                        llaVar.b();
                    }
                    rka rkaVar = qlaVar.w1;
                    nla nlaVar2 = qlaVar.D1;
                    if (rkaVar.getAdapter() != nlaVar2) {
                        qlaVar.C0();
                        nlaVar2.f();
                    }
                    for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                        TLObject tLObject = ((fla) arrayList6.get(i18)).b;
                        if (tLObject instanceof TLRPC.User) {
                            qh7.s1(qlaVar.a).j4((TLRPC.User) tLObject, true, false);
                        } else if (tLObject instanceof TLRPC.Chat) {
                            qh7.s1(qlaVar.a).b4((TLRPC.Chat) tLObject, true);
                        }
                    }
                    Object[] objArr = !nlaVar.d.isEmpty() && arrayList6.isEmpty();
                    if (nlaVar.d.isEmpty()) {
                        arrayList6.isEmpty();
                    }
                    if (objArr != false) {
                        qlaVar.C0();
                    }
                    nlaVar.d = arrayList6;
                    llaVar.f(arrayList6, null);
                    int i19 = nlaVar.K;
                    if (nlaVar.b() != 0 || llaVar.e() || nlaVar.J) {
                        qlaVar.o2.b(i19);
                    } else {
                        qlaVar.H1.e(false, true);
                    }
                    nlaVar.f();
                    qlaVar.y0(true);
                    return;
                }
                return;
            case 7:
                oqa oqaVar = (oqa) this.c;
                oqaVar.N(this.b, (ce9) this.d, false);
                oqaVar.O1 = null;
                return;
            case 8:
                ((oqa) this.c).E0(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 9:
                e eVar2 = (e) this.c;
                qm6 qm6Var = (qm6) this.d;
                int i20 = this.b;
                if (eVar2 instanceof gw1) {
                    gw1 gw1Var = (gw1) eVar2;
                    gw1Var.i6();
                    undoView = gw1Var.N3;
                } else if (eVar2 instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar2).M;
                }
                if (undoView != null) {
                    if (qm6Var.m() == 1) {
                        undoView.m(((TLRPC.Dialog) qm6Var.n(0)).id, Integer.valueOf(i20), 53);
                        return;
                    } else {
                        undoView.k(0L, 53, Integer.valueOf(i20), Integer.valueOf(qm6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 10:
                aqa aqaVar = (aqa) this.c;
                int i21 = this.b;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) this.d;
                if (i21 == aqaVar.F) {
                    aqaVar.E = ConnectionsManager.getInstance(aqaVar.d).sendRequest(tL_messages_search, new o32(aqaVar, i21, b));
                    return;
                }
                return;
            case 11:
                aqa aqaVar2 = (aqa) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i22 = this.b;
                ArrayList arrayList7 = aqaVar2.h;
                int i23 = aqaVar2.d;
                if ((tLObject2 instanceof TLRPC.messages_Messages) && i22 == aqaVar2.F) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                    qh7.s1(i23).k4(messages_messages.users, false);
                    qh7.s1(i23).d4(messages_messages.chats, false);
                    gk7.a0(i23).o1(messages_messages.users, messages_messages.chats, true, true);
                    for (int i24 = 0; i24 < messages_messages.messages.size(); i24++) {
                        k97 k97Var2 = new k97(i23, messages_messages.messages.get(i24), false, true);
                        if (k97Var2.A2()) {
                            k97Var2.S2 = true;
                        }
                        k97Var2.L5(aqaVar2.x, true);
                        arrayList7.add(k97Var2);
                    }
                    aqaVar2.w = messages_messages.count;
                    if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                        aqaVar2.s = arrayList7.size() >= messages_messages.count;
                    } else if (messages_messages instanceof TLRPC.TL_messages_messages) {
                        aqaVar2.s = true;
                    }
                    aqaVar2.G(false);
                    aqaVar2.r = false;
                    aqaVar2.E = -1;
                    return;
                }
                return;
            case 12:
                yua yuaVar = (yua) this.c;
                int i25 = this.b;
                qd2 qd2Var = (qd2) this.d;
                yuaVar.Z0 = false;
                if (!yuaVar.W0 && yuaVar.X0) {
                    yuaVar.y(true);
                    return;
                }
                yuaVar.n0 = yuaVar.g1[0];
                yuaVar.g();
                ss3.q(i25).v(qd2Var);
                yuaVar.E();
                yuaVar.t();
                return;
            case 13:
                l1b l1bVar = (l1b) this.c;
                int i26 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
                int[] iArr = l1bVar.W;
                h1b h1bVar = l1bVar.f;
                f1b f1bVar = l1bVar.h;
                if (starGift != null) {
                    j1b j1bVar = new j1b(l1bVar.getContext());
                    j1bVar.a(starGift, false);
                    j1bVar.setRotation(180.0f);
                    f1bVar.f(i26, j1bVar);
                    j1bVar.setScaleX(0.5f);
                    j1bVar.setScaleY(0.5f);
                    j1bVar.setAlpha(0.0f);
                    ViewPropertyAnimator duration = j1bVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(520L);
                    n63 n63Var = n63.h;
                    ViewPropertyAnimator interpolator = duration.setInterpolator(n63Var);
                    interpolator.setUpdateListener(new dba(l1bVar, (byte) 11));
                    interpolator.start();
                    f1bVar.a[i26].setVisibility(8);
                    h1bVar.setVisibility(0);
                    h1bVar.setAlpha(0.0f);
                    h1bVar.animate().alpha(0.5f).setDuration(820L).setInterpolator(n63Var).start();
                    return;
                }
                FrameLayout frameLayout = new FrameLayout(l1bVar.getContext());
                g99 g99Var = new g99(l1bVar.getContext());
                g99Var.f(R.raw.gift_broken, 32, 32, null);
                frameLayout.addView(g99Var, n0f.e(32, 32, 17));
                g99Var.setScaleX(0.5f);
                g99Var.setScaleY(0.5f);
                g99Var.setAlpha(0.0f);
                g99Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                l1bVar.m0 = g99Var;
                frameLayout.setBackground(new z1b(ul.M(12.0f), svb.r1(0.075f, -1)));
                f1bVar.a[i26].setVisibility(8);
                frameLayout.setRotation(180.0f);
                f1bVar.f(i26, frameLayout);
                l1bVar.G.a(iArr[2], iArr[3]);
                k1b k1bVar = l1bVar.b;
                int[] iArr2 = l1bVar.V;
                k1bVar.a(iArr2[2], iArr2[3]);
                h1bVar.a(iArr[3], iArr[2]);
                return;
            case 14:
                ((dza) this.d).a(fg6.a0(null, null, 2131749997, ec.J0(this.b)), (c2b) this.c, Boolean.FALSE);
                return;
            case 15:
                x4b x4bVar = (x4b) this.c;
                int i27 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                boolean[] zArr = x4bVar.r;
                ArrayList[] arrayListArr = x4bVar.q;
                int i28 = x4bVar.a;
                x4bVar.t[i27] = false;
                if (tLObject3 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject3;
                    qh7.s1(i28).k4(starsStatus.users, false);
                    qh7.s1(i28).d4(starsStatus.chats, false);
                    arrayListArr[i27].addAll(starsStatus.history);
                    zArr[i27] = !arrayListArr[i27].isEmpty() || zArr[i27];
                    boolean[] zArr2 = x4bVar.u;
                    r15 = (starsStatus.flags & 1) == 0;
                    zArr2[i27] = r15;
                    x4bVar.s[i27] = r15 ? null : starsStatus.next_offset;
                    x4bVar.j0(starsStatus.balance);
                    yt7.f(i28).k(yt7.C3, new Object[0]);
                    return;
                }
                return;
            case 16:
                q11.u((Context) this.c, "https://" + qh7.s1(this.b).P2 + "/nft/" + ((String) this.d));
                return;
            case 17:
                ?? r1 = this.b;
                Integer num = (Integer) this.c;
                f fVar = (f) this.d;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = gk7.a0(r1).b;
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
                                if4.g(e, true);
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
                    SQLiteDatabase sQLiteDatabase2 = gk7.a0(i29).b;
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
                    if4.g(e3, true);
                    return;
                }
            case 19:
                wbb wbbVar = (wbb) this.c;
                qm6 qm6Var2 = (qm6) this.d;
                int i30 = this.b;
                e eVar3 = wbbVar.Q2.B1;
                if (eVar3 instanceof gw1) {
                    gw1 gw1Var2 = (gw1) eVar3;
                    gw1Var2.i6();
                    undoView2 = gw1Var2.N3;
                } else if (eVar3 instanceof ProfileActivity) {
                    undoView2 = ((ProfileActivity) eVar3).M;
                }
                if (undoView2 != null) {
                    if (qm6Var2.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) qm6Var2.n(0)).id, Integer.valueOf(i30), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i30), Integer.valueOf(qm6Var2.m()), null, null);
                        return;
                    }
                }
                return;
            case 20:
                TLObject tLObject4 = (TLObject) this.c;
                int i31 = this.b;
                uq2 uq2Var = (uq2) this.d;
                if (tLObject4 instanceof TL_stories.TL_albums) {
                    ArrayList<TL_stories.TL_storyAlbum> arrayList8 = ((TL_stories.TL_albums) tLObject4).albums;
                    int size5 = arrayList8.size();
                    while (i7 < size5) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList8.get(i7);
                        i7++;
                        TL_stories.TL_storyAlbum tL_storyAlbum2 = tL_storyAlbum;
                        if (tL_storyAlbum2.album_id == i31) {
                            uq2Var.a(tL_storyAlbum2);
                            return;
                        }
                    }
                }
                uq2Var.a(null);
                return;
            case 21:
                ul.e3(new se4(this.b, ((gk7) this.c).k0(new ArrayList((HashSet) this.d))));
                return;
            case 22:
                ujb ujbVar = (ujb) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i32 = this.b;
                dkb dkbVar = ujbVar.d;
                tjb tjbVar = dkbVar.o0;
                int i33 = dkbVar.h;
                tjbVar.B0 = arrayList9;
                tjbVar.z0 = i33;
                tjbVar.setAdapter(null);
                tjbVar.setAdapter(tjbVar.A0);
                tjbVar.setCurrentItem(i32);
                tjbVar.D0 = true;
                return;
            case 23:
                rmb rmbVar = (rmb) this.c;
                String str2 = (String) this.d;
                int i34 = this.b;
                ArrayList arrayList10 = new ArrayList(1);
                uw6 uw6Var = new uw6();
                uw6Var.a = str2;
                uw6Var.b = null;
                arrayList10.add(uw6Var);
                yw6.d0(rmbVar.a).Q(arrayList10, 15, false, false, new xla(rmbVar, i34, str2, arrayList10));
                return;
            case 24:
                vrb vrbVar = (vrb) this.c;
                gk7 gk7Var = (gk7) this.d;
                int i35 = this.b;
                ArrayList arrayList11 = new ArrayList();
                qm6 qm6Var3 = new qm6();
                qm6 qm6Var4 = new qm6();
                try {
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase3 = gk7Var.b;
                    Locale locale = Locale.US;
                    SQLiteCursor queryFinalized = sQLiteDatabase3.queryFinalized("SELECT DISTINCT uid FROM media_v4 WHERE uid != 0 AND mid > 0 AND type = 4", new Object[0]);
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (!ai3.B(longValue)) {
                            arrayList11.add(Long.valueOf(longValue));
                            if (ai3.D(longValue)) {
                                arrayList12.add(Long.valueOf(longValue));
                            } else {
                                arrayList13.add(Long.valueOf(-longValue));
                            }
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList12.isEmpty()) {
                        ArrayList arrayList14 = new ArrayList();
                        gk7Var.m0(arrayList12, arrayList14, false);
                        int size6 = arrayList14.size();
                        int i36 = 0;
                        while (i36 < size6) {
                            Object obj2 = arrayList14.get(i36);
                            i36++;
                            TLRPC.User user3 = (TLRPC.User) obj2;
                            qm6Var3.k(user3.id, user3);
                        }
                    }
                    if (!arrayList13.isEmpty()) {
                        ArrayList arrayList15 = new ArrayList();
                        gk7Var.R(TextUtils.join(",", arrayList13), arrayList15);
                        int size7 = arrayList15.size();
                        while (i7 < size7) {
                            Object obj3 = arrayList15.get(i7);
                            i7++;
                            TLRPC.Chat chat3 = (TLRPC.Chat) obj3;
                            qm6Var4.k(chat3.id, chat3);
                        }
                    }
                } catch (Exception e4) {
                    if4.g(e4, true);
                }
                ul.e3(new srb(vrbVar, i35, arrayList11, qm6Var3, qm6Var4, (byte) 0));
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
                        ul.e3(new xla((Object) d0Var, d0Var.d, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 11));
                        return;
                    }
                    String S0 = fg6.D0().S0(lowerCase, true, false);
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
                        String c = x8f.c(((swb) arrayList18.get(0)).e);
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
                    ul.e3(new xla((Object) d0Var, i37, (Object) arrayList16, (Object) arrayList17, (byte) 11));
                    return;
                } catch (Exception e5) {
                    if4.g(e5, true);
                    return;
                }
            case 26:
                ul.e3(new xla(this.c, this.d, this.b, (Object) ynb.c(ul.p, R.raw.default_pattern, ul.M(120.0f), ul.M(140.0f), -16777216, 1), (byte) 12));
                return;
            case 27:
                ((xzb) this.c).b((short[]) this.d, this.b);
                return;
            case 28:
                f1c f1cVar = (f1c) this.c;
                om1 om1Var = (om1) this.d;
                int i41 = this.b;
                gw1 gw1Var3 = om1Var.b;
                int i42 = gw1.Md;
                gw1Var3.Ta(i41);
                if (i41 != 1 && i41 != 13) {
                    r15 = false;
                }
                f1cVar.b(r15);
                return;
            default:
                k97 k97Var3 = (k97) this.c;
                kd2 kd2Var = (kd2) this.d;
                int i43 = this.b;
                HashMap hashMap = mac.Q;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(mac.v(k97Var3)));
                }
                if (kd2Var != null) {
                    kd2Var.X(3);
                }
                yt7.f(i43).k(yt7.C1, k97Var3);
                yt7.f(i43).k(yt7.G1, new Object[0]);
                return;
        }
    }

    public /* synthetic */ j69(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ j69(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
