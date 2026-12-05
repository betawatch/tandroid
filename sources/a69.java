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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a69 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ a69(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0963  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x09b3  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x09f6  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0a01  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0a21  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0a38  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0a2d  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x09f8  */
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
                d69.p((e) this.c, this.b + 1, (b69) this.d);
                return;
            case 1:
                u99 u99Var = (u99) this.c;
                int i8 = this.b;
                TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) this.d;
                int i9 = u99Var.f;
                TextView textView = u99Var.b;
                e97 e97Var = u99Var.s;
                ImageView imageView = u99Var.d;
                bf0 bf0Var = u99Var.e;
                ArrayList arrayList = u99Var.r;
                ArrayList arrayList2 = u99Var.n;
                if (arrayList2.isEmpty() || arrayList2.size() < i8) {
                    G = ag6.G(i8, "ReactionsCount", new Object[0]);
                } else {
                    G = String.format(ag6.J0(i8, "Reacted"), i8 == arrayList2.size() ? String.valueOf(i8) : i8 + "/" + arrayList2.size());
                }
                if (u99Var.getMeasuredWidth() > 0) {
                    u99Var.w = u99Var.getMeasuredWidth();
                }
                textView.setText(G);
                TLRPC.TL_messageReactions tL_messageReactions = e97Var.k.reactions;
                if (tL_messageReactions != null && tL_messageReactions.results.size() == 1 && !tL_messages_messageReactionsList.reactions.isEmpty()) {
                    ArrayList arrayList3 = sw6.d0(i9).h;
                    int size4 = arrayList3.size();
                    int i10 = 0;
                    while (i10 < size4) {
                        Object obj = arrayList3.get(i10);
                        i10++;
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction.reaction.equals(tL_messages_messageReactionsList.reactions.get(0).reaction)) {
                            bf0Var.o(lr5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", null, tL_availableReaction);
                            bf0Var.setVisibility(0);
                            bf0Var.setAlpha(0.0f);
                            bf0Var.animate().alpha(1.0f).start();
                            imageView.setVisibility(8);
                            ArrayList<TLRPC.User> arrayList4 = tL_messages_messageReactionsList.users;
                            size = arrayList4.size();
                            i = 0;
                            while (i < size) {
                                TLRPC.User user = arrayList4.get(i);
                                int i11 = i + 1;
                                TLRPC.User user2 = user;
                                TLRPC.Peer peer = e97Var.k.from_id;
                                if (peer != null) {
                                    i6 = i11;
                                    if (user2.id != peer.user_id) {
                                        int i12 = i7;
                                        while (true) {
                                            if (i12 < arrayList.size()) {
                                                i5 = size;
                                                if (((t99) arrayList.get(i12)).b != user2.id) {
                                                    i12++;
                                                    size = i5;
                                                }
                                            } else {
                                                i5 = size;
                                                arrayList.add(new t99(0, user2));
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
                                TLRPC.Peer peer2 = e97Var.k.from_id;
                                if (peer2 != null && chat2.id != peer2.user_id) {
                                    while (true) {
                                        if (i4 < arrayList.size()) {
                                            i4 = ((t99) arrayList.get(i4)).b != (-chat2.id) ? i4 + 1 : 0;
                                        } else {
                                            arrayList.add(new t99(0, chat2));
                                        }
                                    }
                                }
                            }
                            vn4 vn4Var = u99Var.a;
                            hd0 hd0Var = u99Var.c;
                            u99Var.setEnabled(arrayList.size() <= 0);
                            for (i3 = 0; i3 < 3; i3++) {
                                if (i3 < arrayList.size()) {
                                    hd0Var.b(i3, i9, ((t99) arrayList.get(i3)).a);
                                } else {
                                    hd0Var.b(i3, i9, null);
                                }
                            }
                            size3 = arrayList.size();
                            if (size3 != 1) {
                                M = pl.M(24.0f);
                            } else {
                                if (size3 != 2) {
                                    f = 0.0f;
                                    if (ag6.a0) {
                                        f = pl.M(12.0f);
                                    }
                                    hd0Var.setTranslationX(f);
                                    hd0Var.a(false);
                                    textView.animate().alpha(1.0f).setDuration(220L).start();
                                    hd0Var.animate().alpha(1.0f).setDuration(220L).start();
                                    vn4Var.animate().alpha(0.0f).setDuration(220L).setListener(new ki4(vn4Var)).start();
                                    return;
                                }
                                M = pl.M(12.0f);
                            }
                            f = M;
                            if (ag6.a0) {
                            }
                            hd0Var.setTranslationX(f);
                            hd0Var.a(false);
                            textView.animate().alpha(1.0f).setDuration(220L).start();
                            hd0Var.animate().alpha(1.0f).setDuration(220L).start();
                            vn4Var.animate().alpha(0.0f).setDuration(220L).setListener(new ki4(vn4Var)).start();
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
                vn4 vn4Var2 = u99Var.a;
                hd0 hd0Var2 = u99Var.c;
                u99Var.setEnabled(arrayList.size() <= 0);
                while (i3 < 3) {
                }
                size3 = arrayList.size();
                if (size3 != 1) {
                }
                f = M;
                if (ag6.a0) {
                }
                hd0Var2.setTranslationX(f);
                hd0Var2.a(false);
                textView.animate().alpha(1.0f).setDuration(220L).start();
                hd0Var2.animate().alpha(1.0f).setDuration(220L).start();
                vn4Var2.animate().alpha(0.0f).setDuration(220L).setListener(new ki4(vn4Var2)).start();
                return;
            case 2:
                e eVar = (e) this.c;
                int i13 = this.b;
                hi9 hi9Var = (hi9) this.d;
                c41.b0(eVar).c(ag6.M0(2131754481, null)).j();
                kh7.s1(i13).n0(false);
                pl.e3(hi9Var);
                return;
            case 3:
                Runnable runnable = (Runnable) this.c;
                c41 c41Var = (c41) this.d;
                int i14 = this.b;
                runnable.run();
                c41Var.c(ag6.M0(2131754481, null)).j();
                kh7.s1(i14).n0(false);
                return;
            case 4:
                ls9 ls9Var = (ls9) this.c;
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.d;
                int i15 = this.b;
                os9 m = ls9Var.getGrid().m(pagetablecell);
                if (m != null) {
                    tm9 tm9Var = m.a;
                    tm9Var.P();
                    tm9Var.setSelection(Math.max(0, Math.min(i15, tm9Var.length())));
                    return;
                }
                return;
            case 5:
                p4a p4aVar = (p4a) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                int i16 = this.b;
                message.send_state = 0;
                rt7 notificationCenter = p4aVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(message.id);
                Integer valueOf2 = Integer.valueOf(message.id);
                Long valueOf3 = Long.valueOf(message.dialog_id);
                Integer valueOf4 = Integer.valueOf(i16);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message, valueOf3, 0L, valueOf4, bool);
                p4aVar.getNotificationCenter().k(22, Integer.valueOf(message.id), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i16), bool);
                p4aVar.getSendMessagesHelper().c0(message.id);
                p4aVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 6:
                cla claVar = (cla) this.c;
                int i17 = this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                ala alaVar = claVar.e;
                fla flaVar = claVar.L;
                if (i17 == claVar.r) {
                    claVar.b();
                    claVar.J = false;
                    claVar.w = i17;
                    if (claVar.s != i17) {
                        alaVar.b();
                    }
                    gka gkaVar = flaVar.w1;
                    cla claVar2 = flaVar.D1;
                    if (gkaVar.getAdapter() != claVar2) {
                        flaVar.C0();
                        claVar2.f();
                    }
                    for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                        TLObject tLObject = ((uka) arrayList6.get(i18)).b;
                        if (tLObject instanceof TLRPC.User) {
                            kh7.s1(flaVar.a).j4((TLRPC.User) tLObject, true, false);
                        } else if (tLObject instanceof TLRPC.Chat) {
                            kh7.s1(flaVar.a).b4((TLRPC.Chat) tLObject, true);
                        }
                    }
                    Object[] objArr = !claVar.d.isEmpty() && arrayList6.isEmpty();
                    if (claVar.d.isEmpty()) {
                        arrayList6.isEmpty();
                    }
                    if (objArr != false) {
                        flaVar.C0();
                    }
                    claVar.d = arrayList6;
                    alaVar.f(arrayList6, null);
                    int i19 = claVar.K;
                    if (claVar.b() != 0 || alaVar.e() || claVar.J) {
                        flaVar.o2.b(i19);
                    } else {
                        flaVar.H1.e(false, true);
                    }
                    claVar.f();
                    flaVar.y0(true);
                    return;
                }
                return;
            case 7:
                bqa bqaVar = (bqa) this.c;
                bqaVar.N(this.b, (td9) this.d, false);
                bqaVar.O1 = null;
                return;
            case 8:
                ((bqa) this.c).E0(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 9:
                e eVar2 = (e) this.c;
                lm6 lm6Var = (lm6) this.d;
                int i20 = this.b;
                if (eVar2 instanceof bw1) {
                    bw1 bw1Var = (bw1) eVar2;
                    bw1Var.i6();
                    undoView = bw1Var.N3;
                } else if (eVar2 instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar2).M;
                }
                if (undoView != null) {
                    if (lm6Var.m() == 1) {
                        undoView.m(((TLRPC.Dialog) lm6Var.n(0)).id, Integer.valueOf(i20), 53);
                        return;
                    } else {
                        undoView.k(0L, 53, Integer.valueOf(i20), Integer.valueOf(lm6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 10:
                npa npaVar = (npa) this.c;
                int i21 = this.b;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) this.d;
                if (i21 == npaVar.F) {
                    npaVar.E = ConnectionsManager.getInstance(npaVar.d).sendRequest(tL_messages_search, new j32(npaVar, i21, b));
                    return;
                }
                return;
            case 11:
                npa npaVar2 = (npa) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i22 = this.b;
                ArrayList arrayList7 = npaVar2.h;
                int i23 = npaVar2.d;
                if ((tLObject2 instanceof TLRPC.messages_Messages) && i22 == npaVar2.F) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                    kh7.s1(i23).k4(messages_messages.users, false);
                    kh7.s1(i23).d4(messages_messages.chats, false);
                    ak7.a0(i23).o1(messages_messages.users, messages_messages.chats, true, true);
                    for (int i24 = 0; i24 < messages_messages.messages.size(); i24++) {
                        e97 e97Var2 = new e97(i23, messages_messages.messages.get(i24), false, true);
                        if (e97Var2.A2()) {
                            e97Var2.S2 = true;
                        }
                        e97Var2.L5(npaVar2.x, true);
                        arrayList7.add(e97Var2);
                    }
                    npaVar2.w = messages_messages.count;
                    if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                        npaVar2.s = arrayList7.size() >= messages_messages.count;
                    } else if (messages_messages instanceof TLRPC.TL_messages_messages) {
                        npaVar2.s = true;
                    }
                    npaVar2.G(false);
                    npaVar2.r = false;
                    npaVar2.E = -1;
                    return;
                }
                return;
            case 12:
                qua quaVar = (qua) this.c;
                int i25 = this.b;
                ld2 ld2Var = (ld2) this.d;
                quaVar.Z0 = false;
                if (!quaVar.W0 && quaVar.X0) {
                    quaVar.y(true);
                    return;
                }
                quaVar.n0 = quaVar.g1[0];
                quaVar.g();
                os3.q(i25).v(ld2Var);
                quaVar.E();
                quaVar.t();
                return;
            case 13:
                c1b c1bVar = (c1b) this.c;
                int i26 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
                int[] iArr = c1bVar.W;
                y0b y0bVar = c1bVar.f;
                w0b w0bVar = c1bVar.h;
                if (starGift != null) {
                    a1b a1bVar = new a1b(c1bVar.getContext());
                    a1bVar.a(starGift, false);
                    a1bVar.setRotation(180.0f);
                    w0bVar.f(i26, a1bVar);
                    a1bVar.setScaleX(0.5f);
                    a1bVar.setScaleY(0.5f);
                    a1bVar.setAlpha(0.0f);
                    ViewPropertyAnimator duration = a1bVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(520L);
                    j63 j63Var = j63.h;
                    ViewPropertyAnimator interpolator = duration.setInterpolator(j63Var);
                    interpolator.setUpdateListener(new saa(c1bVar, (byte) 11));
                    interpolator.start();
                    w0bVar.a[i26].setVisibility(8);
                    y0bVar.setVisibility(0);
                    y0bVar.setAlpha(0.0f);
                    y0bVar.animate().alpha(0.5f).setDuration(820L).setInterpolator(j63Var).start();
                    return;
                }
                FrameLayout frameLayout = new FrameLayout(c1bVar.getContext());
                x89 x89Var = new x89(c1bVar.getContext());
                x89Var.f(R.raw.gift_broken, 32, 32, null);
                frameLayout.addView(x89Var, j0f.e(32, 32, 17));
                x89Var.setScaleX(0.5f);
                x89Var.setScaleY(0.5f);
                x89Var.setAlpha(0.0f);
                x89Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                c1bVar.m0 = x89Var;
                frameLayout.setBackground(new q1b(pl.M(12.0f), lvb.p1(0.075f, -1)));
                w0bVar.a[i26].setVisibility(8);
                frameLayout.setRotation(180.0f);
                w0bVar.f(i26, frameLayout);
                c1bVar.G.a(iArr[2], iArr[3]);
                b1b b1bVar = c1bVar.b;
                int[] iArr2 = c1bVar.V;
                b1bVar.a(iArr2[2], iArr2[3]);
                y0bVar.a(iArr[3], iArr[2]);
                return;
            case 14:
                ((uya) this.d).a(ag6.a0(null, null, 2131749996, cc.J0(this.b)), (t1b) this.c, Boolean.FALSE);
                return;
            case 15:
                o4b o4bVar = (o4b) this.c;
                int i27 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                boolean[] zArr = o4bVar.r;
                ArrayList[] arrayListArr = o4bVar.q;
                int i28 = o4bVar.a;
                o4bVar.t[i27] = false;
                if (tLObject3 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject3;
                    kh7.s1(i28).k4(starsStatus.users, false);
                    kh7.s1(i28).d4(starsStatus.chats, false);
                    arrayListArr[i27].addAll(starsStatus.history);
                    zArr[i27] = !arrayListArr[i27].isEmpty() || zArr[i27];
                    boolean[] zArr2 = o4bVar.u;
                    r15 = (starsStatus.flags & 1) == 0;
                    zArr2[i27] = r15;
                    o4bVar.s[i27] = r15 ? null : starsStatus.next_offset;
                    o4bVar.j0(starsStatus.balance);
                    rt7.f(i28).k(rt7.C3, new Object[0]);
                    return;
                }
                return;
            case 16:
                l11.u((Context) this.c, "https://" + kh7.s1(this.b).P2 + "/nft/" + ((String) this.d));
                return;
            case 17:
                ?? r1 = this.b;
                Integer num = (Integer) this.c;
                f fVar = (f) this.d;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = ak7.a0(r1).b;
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
                                ef4.g(e, true);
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
                    SQLiteDatabase sQLiteDatabase2 = ak7.a0(i29).b;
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
                    ef4.g(e3, true);
                    return;
                }
            case 19:
                nbb nbbVar = (nbb) this.c;
                lm6 lm6Var2 = (lm6) this.d;
                int i30 = this.b;
                e eVar3 = nbbVar.Q2.B1;
                if (eVar3 instanceof bw1) {
                    bw1 bw1Var2 = (bw1) eVar3;
                    bw1Var2.i6();
                    undoView2 = bw1Var2.N3;
                } else if (eVar3 instanceof ProfileActivity) {
                    undoView2 = ((ProfileActivity) eVar3).M;
                }
                if (undoView2 != null) {
                    if (lm6Var2.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) lm6Var2.n(0)).id, Integer.valueOf(i30), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i30), Integer.valueOf(lm6Var2.m()), null, null);
                        return;
                    }
                }
                return;
            case 20:
                TLObject tLObject4 = (TLObject) this.c;
                int i31 = this.b;
                qq2 qq2Var = (qq2) this.d;
                if (tLObject4 instanceof TL_stories.TL_albums) {
                    ArrayList<TL_stories.TL_storyAlbum> arrayList8 = ((TL_stories.TL_albums) tLObject4).albums;
                    int size5 = arrayList8.size();
                    while (i7 < size5) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList8.get(i7);
                        i7++;
                        TL_stories.TL_storyAlbum tL_storyAlbum2 = tL_storyAlbum;
                        if (tL_storyAlbum2.album_id == i31) {
                            qq2Var.a(tL_storyAlbum2);
                            return;
                        }
                    }
                }
                qq2Var.a(null);
                return;
            case 21:
                pl.e3(new oe4(this.b, ((ak7) this.c).k0(new ArrayList((HashSet) this.d))));
                return;
            case 22:
                ljb ljbVar = (ljb) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i32 = this.b;
                ujb ujbVar = ljbVar.d;
                kjb kjbVar = ujbVar.o0;
                int i33 = ujbVar.h;
                kjbVar.B0 = arrayList9;
                kjbVar.z0 = i33;
                kjbVar.setAdapter(null);
                kjbVar.setAdapter(kjbVar.A0);
                kjbVar.setCurrentItem(i32);
                kjbVar.D0 = true;
                return;
            case 23:
                jmb jmbVar = (jmb) this.c;
                String str2 = (String) this.d;
                int i34 = this.b;
                ArrayList arrayList10 = new ArrayList(1);
                ow6 ow6Var = new ow6();
                ow6Var.a = str2;
                ow6Var.b = null;
                arrayList10.add(ow6Var);
                sw6.d0(jmbVar.a).Q(arrayList10, 15, false, false, new ama((Object) jmbVar, i34, (Object) str2, (Object) arrayList10, (byte) 8));
                return;
            case 24:
                orb orbVar = (orb) this.c;
                ak7 ak7Var = (ak7) this.d;
                int i35 = this.b;
                ArrayList arrayList11 = new ArrayList();
                lm6 lm6Var3 = new lm6();
                lm6 lm6Var4 = new lm6();
                try {
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase3 = ak7Var.b;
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
                        ak7Var.m0(arrayList12, arrayList14, false);
                        int size6 = arrayList14.size();
                        int i36 = 0;
                        while (i36 < size6) {
                            Object obj2 = arrayList14.get(i36);
                            i36++;
                            TLRPC.User user3 = (TLRPC.User) obj2;
                            lm6Var3.k(user3.id, user3);
                        }
                    }
                    if (!arrayList13.isEmpty()) {
                        ArrayList arrayList15 = new ArrayList();
                        ak7Var.R(TextUtils.join(",", arrayList13), arrayList15);
                        int size7 = arrayList15.size();
                        while (i7 < size7) {
                            Object obj3 = arrayList15.get(i7);
                            i7++;
                            TLRPC.Chat chat3 = (TLRPC.Chat) obj3;
                            lm6Var4.k(chat3.id, chat3);
                        }
                    }
                } catch (Exception e4) {
                    ef4.g(e4, true);
                }
                pl.e3(new lrb(orbVar, i35, arrayList11, lm6Var3, lm6Var4, (byte) 0));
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
                        pl.e3(new ama((Object) d0Var, d0Var.d, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 10));
                        return;
                    }
                    String S0 = ag6.D0().S0(lowerCase, true, false);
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
                        String c = s8f.c(((lwb) arrayList18.get(0)).e);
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
                    pl.e3(new ama((Object) d0Var, i37, (Object) arrayList16, (Object) arrayList17, (byte) 10));
                    return;
                } catch (Exception e5) {
                    ef4.g(e5, true);
                    return;
                }
            case 26:
                pl.e3(new ama(this.c, this.d, this.b, (Object) qnb.c(pl.p, R.raw.default_pattern, pl.M(120.0f), pl.M(140.0f), -16777216, 1), (byte) 11));
                return;
            case 27:
                ((qzb) this.c).b((short[]) this.d, this.b);
                return;
            case 28:
                y0c y0cVar = (y0c) this.c;
                im1 im1Var = (im1) this.d;
                int i41 = this.b;
                bw1 bw1Var3 = im1Var.b;
                int i42 = bw1.Md;
                bw1Var3.Ta(i41);
                if (i41 != 1 && i41 != 13) {
                    r15 = false;
                }
                y0cVar.b(r15);
                return;
            default:
                e97 e97Var3 = (e97) this.c;
                fd2 fd2Var = (fd2) this.d;
                int i43 = this.b;
                HashMap hashMap = gac.Q;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(gac.v(e97Var3)));
                }
                if (fd2Var != null) {
                    fd2Var.Y(3);
                }
                rt7.f(i43).k(rt7.C1, e97Var3);
                rt7.f(i43).k(rt7.G1, new Object[0]);
                return;
        }
    }

    public /* synthetic */ a69(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ a69(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
