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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p59 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p59(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0989  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x09d8  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0a1b  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0a26  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0a4c  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0a63  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0a58  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0a1d  */
    /* JADX WARN: Type inference failed for: r1v76, types: [int] */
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
        int L;
        float f;
        int i4;
        int i5;
        int i6;
        SQLiteCursor sQLiteCursor;
        TLRPC.messages_EmojiGroups messages_emojigroups;
        NativeByteBuffer byteBufferValue;
        byte b = 4;
        byte b2 = 5;
        UndoView undoView = null;
        r15 = null;
        String str = null;
        UndoView undoView2 = null;
        SQLiteCursor sQLiteCursor2 = null;
        SQLiteCursor sQLiteCursor3 = null;
        int i7 = 0;
        switch (this.a) {
            case 0:
                r59 r59Var = (r59) this.c;
                int i8 = this.b;
                TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) this.d;
                int i9 = r59Var.f;
                TextView textView = r59Var.b;
                s67 s67Var = r59Var.s;
                ImageView imageView = r59Var.d;
                df0 df0Var = r59Var.e;
                ArrayList arrayList = r59Var.r;
                ArrayList arrayList2 = r59Var.n;
                if (arrayList2.isEmpty() || arrayList2.size() < i8) {
                    G = nd6.G(i8, "ReactionsCount", new Object[0]);
                } else {
                    G = String.format(nd6.J0(i8, "Reacted"), i8 == arrayList2.size() ? String.valueOf(i8) : i8 + "/" + arrayList2.size());
                }
                if (r59Var.getMeasuredWidth() > 0) {
                    r59Var.w = r59Var.getMeasuredWidth();
                }
                textView.setText(G);
                TLRPC.TL_messageReactions tL_messageReactions = s67Var.k.reactions;
                if (tL_messageReactions != null && tL_messageReactions.results.size() == 1 && !tL_messages_messageReactionsList.reactions.isEmpty()) {
                    ArrayList arrayList3 = iu6.d0(i9).h;
                    int size4 = arrayList3.size();
                    int i10 = 0;
                    while (i10 < size4) {
                        Object obj = arrayList3.get(i10);
                        i10++;
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction.reaction.equals(tL_messages_messageReactionsList.reactions.get(0).reaction)) {
                            df0Var.o(ep5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", null, tL_availableReaction);
                            df0Var.setVisibility(0);
                            df0Var.setAlpha(0.0f);
                            df0Var.animate().alpha(1.0f).start();
                            imageView.setVisibility(8);
                            ArrayList<TLRPC.User> arrayList4 = tL_messages_messageReactionsList.users;
                            size = arrayList4.size();
                            i = 0;
                            while (i < size) {
                                TLRPC.User user = arrayList4.get(i);
                                i++;
                                TLRPC.User user2 = user;
                                TLRPC.Peer peer = s67Var.k.from_id;
                                if (peer == null || user2.id == peer.user_id) {
                                    i6 = i9;
                                } else {
                                    int i11 = i7;
                                    while (true) {
                                        if (i11 < arrayList.size()) {
                                            i6 = i9;
                                            if (((q59) arrayList.get(i11)).b != user2.id) {
                                                i11++;
                                                i9 = i6;
                                            }
                                        } else {
                                            i6 = i9;
                                            arrayList.add(new q59(0, user2));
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
                                TLRPC.Peer peer2 = s67Var.k.from_id;
                                if (peer2 != null && chat2.id != peer2.user_id) {
                                    while (true) {
                                        if (i5 < arrayList.size()) {
                                            i5 = ((q59) arrayList.get(i5)).b != (-chat2.id) ? i5 + 1 : 0;
                                        } else {
                                            arrayList.add(new q59(0, chat2));
                                        }
                                    }
                                }
                            }
                            xl4 xl4Var = r59Var.a;
                            jd0 jd0Var = r59Var.c;
                            r59Var.setEnabled(arrayList.size() <= 0);
                            i3 = 0;
                            while (i3 < 3) {
                                if (i3 < arrayList.size()) {
                                    i4 = i12;
                                    jd0Var.b(i3, i4, ((q59) arrayList.get(i3)).a);
                                } else {
                                    i4 = i12;
                                    jd0Var.b(i3, i4, null);
                                }
                                i3++;
                                i12 = i4;
                            }
                            size3 = arrayList.size();
                            if (size3 != 1) {
                                L = hm.L(24.0f);
                            } else {
                                if (size3 != 2) {
                                    f = 0.0f;
                                    if (nd6.a0) {
                                        f = hm.L(12.0f);
                                    }
                                    jd0Var.setTranslationX(f);
                                    jd0Var.a(false);
                                    textView.animate().alpha(1.0f).setDuration(220L).start();
                                    jd0Var.animate().alpha(1.0f).setDuration(220L).start();
                                    xl4Var.animate().alpha(0.0f).setDuration(220L).setListener(new kg4(xl4Var)).start();
                                    return;
                                }
                                L = hm.L(12.0f);
                            }
                            f = L;
                            if (nd6.a0) {
                            }
                            jd0Var.setTranslationX(f);
                            jd0Var.a(false);
                            textView.animate().alpha(1.0f).setDuration(220L).start();
                            jd0Var.animate().alpha(1.0f).setDuration(220L).start();
                            xl4Var.animate().alpha(0.0f).setDuration(220L).setListener(new kg4(xl4Var)).start();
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
                xl4 xl4Var2 = r59Var.a;
                jd0 jd0Var2 = r59Var.c;
                r59Var.setEnabled(arrayList.size() <= 0);
                i3 = 0;
                while (i3 < 3) {
                }
                size3 = arrayList.size();
                if (size3 != 1) {
                }
                f = L;
                if (nd6.a0) {
                }
                jd0Var2.setTranslationX(f);
                jd0Var2.a(false);
                textView.animate().alpha(1.0f).setDuration(220L).start();
                jd0Var2.animate().alpha(1.0f).setDuration(220L).start();
                xl4Var2.animate().alpha(0.0f).setDuration(220L).setListener(new kg4(xl4Var2)).start();
                return;
            case 1:
                e eVar = (e) this.c;
                int i13 = this.b;
                op9 op9Var = (op9) this.d;
                d41.b0(eVar).c(nd6.M0(2131754481, null)).j();
                ye7.t1(i13).n0(false);
                hm.c3(op9Var);
                return;
            case 2:
                vo1 vo1Var = (vo1) this.c;
                d41 d41Var = (d41) this.d;
                int i14 = this.b;
                vo1Var.run();
                d41Var.c(nd6.M0(2131754481, null)).j();
                ye7.t1(i14).n0(false);
                return;
            case 3:
                po9 po9Var = (po9) this.c;
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.d;
                int i15 = this.b;
                so9 m = po9Var.getGrid().m(pagetablecell);
                if (m != null) {
                    vi9 vi9Var = m.a;
                    vi9Var.O();
                    vi9Var.setSelection(Math.max(0, Math.min(i15, vi9Var.length())));
                    return;
                }
                return;
            case 4:
                p0a p0aVar = (p0a) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                int i16 = this.b;
                message.send_state = 0;
                op7 notificationCenter = p0aVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(message.id);
                Integer valueOf2 = Integer.valueOf(message.id);
                Long valueOf3 = Long.valueOf(message.dialog_id);
                Integer valueOf4 = Integer.valueOf(i16);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message, valueOf3, 0L, valueOf4, bool);
                p0aVar.getNotificationCenter().k(22, Integer.valueOf(message.id), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i16), bool);
                p0aVar.getSendMessagesHelper().c0(message.id);
                p0aVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 5:
                aha ahaVar = (aha) this.c;
                int i17 = this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                yga ygaVar = ahaVar.e;
                dha dhaVar = ahaVar.L;
                if (i17 == ahaVar.r) {
                    ahaVar.b();
                    ahaVar.J = false;
                    ahaVar.w = i17;
                    if (ahaVar.s != i17) {
                        ygaVar.b();
                    }
                    ega egaVar = dhaVar.A1;
                    aha ahaVar2 = dhaVar.H1;
                    if (egaVar.getAdapter() != ahaVar2) {
                        dhaVar.I0();
                        ahaVar2.f();
                    }
                    for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                        TLObject tLObject = ((sga) arrayList6.get(i18)).b;
                        if (tLObject instanceof TLRPC.User) {
                            ye7.t1(dhaVar.a).j4((TLRPC.User) tLObject, true, false);
                        } else if (tLObject instanceof TLRPC.Chat) {
                            ye7.t1(dhaVar.a).b4((TLRPC.Chat) tLObject, true);
                        }
                    }
                    Object[] objArr = !ahaVar.d.isEmpty() && arrayList6.isEmpty();
                    if (ahaVar.d.isEmpty()) {
                        arrayList6.isEmpty();
                    }
                    if (objArr != false) {
                        dhaVar.I0();
                    }
                    ahaVar.d = arrayList6;
                    ygaVar.f(arrayList6, null);
                    int i19 = ahaVar.K;
                    if (ahaVar.b() != 0 || ygaVar.e() || ahaVar.J) {
                        dhaVar.s2.b(i19);
                    } else {
                        dhaVar.L1.e(false, true);
                    }
                    ahaVar.f();
                    dhaVar.E0(true);
                    return;
                }
                return;
            case 6:
                zla zlaVar = (zla) this.c;
                zlaVar.L(this.b, (u99) this.d, false);
                zlaVar.N1 = null;
                return;
            case 7:
                ((zla) this.c).A0(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 8:
                e eVar2 = (e) this.c;
                zj6 zj6Var = (zj6) this.d;
                int i20 = this.b;
                if (eVar2 instanceof zv1) {
                    zv1 zv1Var = (zv1) eVar2;
                    zv1Var.i6();
                    undoView = zv1Var.N3;
                } else if (eVar2 instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar2).M;
                }
                if (undoView != null) {
                    if (zj6Var.m() == 1) {
                        undoView.m(((TLRPC.Dialog) zj6Var.n(0)).id, Integer.valueOf(i20), 53);
                        return;
                    } else {
                        undoView.k(0L, 53, Integer.valueOf(i20), Integer.valueOf(zj6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 9:
                lla llaVar = (lla) this.c;
                int i21 = this.b;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) this.d;
                if (i21 == llaVar.F) {
                    llaVar.E = ConnectionsManager.getInstance(llaVar.d).sendRequest(tL_messages_search, new c32(llaVar, i21, b));
                    return;
                }
                return;
            case 10:
                lla llaVar2 = (lla) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i22 = this.b;
                ArrayList arrayList7 = llaVar2.h;
                int i23 = llaVar2.d;
                if ((tLObject2 instanceof TLRPC.messages_Messages) && i22 == llaVar2.F) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                    ye7.t1(i23).k4(messages_messages.users, false);
                    ye7.t1(i23).d4(messages_messages.chats, false);
                    nh7.a0(i23).n1(messages_messages.users, messages_messages.chats, true, true);
                    for (int i24 = 0; i24 < messages_messages.messages.size(); i24++) {
                        s67 s67Var2 = new s67(i23, messages_messages.messages.get(i24), false, true);
                        if (s67Var2.z2()) {
                            s67Var2.S2 = true;
                        }
                        s67Var2.J5(llaVar2.x, true);
                        arrayList7.add(s67Var2);
                    }
                    llaVar2.w = messages_messages.count;
                    if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                        llaVar2.s = arrayList7.size() >= messages_messages.count;
                    } else if (messages_messages instanceof TLRPC.TL_messages_messages) {
                        llaVar2.s = true;
                    }
                    llaVar2.G(false);
                    llaVar2.r = false;
                    llaVar2.E = -1;
                    return;
                }
                return;
            case 11:
                hqa hqaVar = (hqa) this.c;
                int i25 = this.b;
                bd2 bd2Var = (bd2) this.d;
                hqaVar.Z0 = false;
                if (!hqaVar.W0 && hqaVar.X0) {
                    hqaVar.x(true);
                    return;
                }
                hqaVar.n0 = hqaVar.g1[0];
                hqaVar.g();
                sr3.q(i25).v(bd2Var);
                hqaVar.D();
                hqaVar.s();
                return;
            case 12:
                rwa rwaVar = (rwa) this.c;
                int i26 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
                int[] iArr = rwaVar.W;
                nwa nwaVar = rwaVar.f;
                lwa lwaVar = rwaVar.h;
                if (starGift != null) {
                    pwa pwaVar = new pwa(rwaVar.getContext());
                    pwaVar.a(starGift, false);
                    pwaVar.setRotation(180.0f);
                    lwaVar.f(i26, pwaVar);
                    pwaVar.setScaleX(0.5f);
                    pwaVar.setScaleY(0.5f);
                    pwaVar.setAlpha(0.0f);
                    ViewPropertyAnimator duration = pwaVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(520L);
                    r53 r53Var = r53.h;
                    ViewPropertyAnimator interpolator = duration.setInterpolator(r53Var);
                    interpolator.setUpdateListener(new pia(rwaVar, b2));
                    interpolator.start();
                    lwaVar.a[i26].setVisibility(8);
                    nwaVar.setVisibility(0);
                    nwaVar.setAlpha(0.0f);
                    nwaVar.animate().alpha(0.5f).setDuration(820L).setInterpolator(r53Var).start();
                    return;
                }
                FrameLayout frameLayout = new FrameLayout(rwaVar.getContext());
                t49 t49Var = new t49(rwaVar.getContext());
                t49Var.f(R.raw.gift_broken, 32, 32, null);
                frameLayout.addView(t49Var, dve.e(32, 32, 17));
                t49Var.setScaleX(0.5f);
                t49Var.setScaleY(0.5f);
                t49Var.setAlpha(0.0f);
                t49Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                rwaVar.m0 = t49Var;
                frameLayout.setBackground(new fxa(hm.L(12.0f), brb.p1(0.075f, -1)));
                lwaVar.a[i26].setVisibility(8);
                frameLayout.setRotation(180.0f);
                lwaVar.f(i26, frameLayout);
                rwaVar.G.a(iArr[2], iArr[3]);
                qwa qwaVar = rwaVar.b;
                int[] iArr2 = rwaVar.V;
                qwaVar.a(iArr2[2], iArr2[3]);
                nwaVar.a(iArr[3], iArr[2]);
                return;
            case 13:
                ((jua) this.d).a(nd6.a0(null, null, 2131749972, cc.J0(this.b)), (ixa) this.c, Boolean.FALSE);
                return;
            case 14:
                e0b e0bVar = (e0b) this.c;
                int i27 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                boolean[] zArr = e0bVar.r;
                ArrayList[] arrayListArr = e0bVar.q;
                int i28 = e0bVar.a;
                e0bVar.t[i27] = false;
                if (tLObject3 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject3;
                    ye7.t1(i28).k4(starsStatus.users, false);
                    ye7.t1(i28).d4(starsStatus.chats, false);
                    arrayListArr[i27].addAll(starsStatus.history);
                    zArr[i27] = !arrayListArr[i27].isEmpty() || zArr[i27];
                    boolean[] zArr2 = e0bVar.u;
                    r3 = (starsStatus.flags & 1) == 0;
                    zArr2[i27] = r3;
                    e0bVar.s[i27] = r3 ? null : starsStatus.next_offset;
                    e0bVar.j0(starsStatus.balance);
                    op7.f(i28).k(op7.A3, new Object[0]);
                    return;
                }
                return;
            case 15:
                m11.u((Context) this.c, "https://" + ye7.t1(this.b).N2 + "/nft/" + ((String) this.d));
                return;
            case 16:
                ?? r1 = this.b;
                Integer num = (Integer) this.c;
                f fVar = (f) this.d;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = nh7.a0(r1).b;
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
                                fd4.g(e, true);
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
            case 17:
                int i29 = this.b;
                TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups = (TLRPC.TL_messages_emojiGroups) this.c;
                Integer num2 = (Integer) this.d;
                try {
                    SQLiteDatabase sQLiteDatabase2 = nh7.a0(i29).b;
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
                    fd4.g(e3, true);
                    return;
                }
            case 18:
                d7b d7bVar = (d7b) this.c;
                zj6 zj6Var2 = (zj6) this.d;
                int i30 = this.b;
                e eVar3 = d7bVar.U2.F1;
                if (eVar3 instanceof zv1) {
                    zv1 zv1Var2 = (zv1) eVar3;
                    zv1Var2.i6();
                    undoView2 = zv1Var2.N3;
                } else if (eVar3 instanceof ProfileActivity) {
                    undoView2 = ((ProfileActivity) eVar3).M;
                }
                if (undoView2 != null) {
                    if (zj6Var2.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) zj6Var2.n(0)).id, Integer.valueOf(i30), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i30), Integer.valueOf(zj6Var2.m()), null, null);
                        return;
                    }
                }
                return;
            case 19:
                TLObject tLObject4 = (TLObject) this.c;
                int i31 = this.b;
                fq2 fq2Var = (fq2) this.d;
                if (tLObject4 instanceof TL_stories.TL_albums) {
                    ArrayList<TL_stories.TL_storyAlbum> arrayList8 = ((TL_stories.TL_albums) tLObject4).albums;
                    int size5 = arrayList8.size();
                    while (i7 < size5) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList8.get(i7);
                        i7++;
                        TL_stories.TL_storyAlbum tL_storyAlbum2 = tL_storyAlbum;
                        if (tL_storyAlbum2.album_id == i31) {
                            fq2Var.a(tL_storyAlbum2);
                            return;
                        }
                    }
                }
                fq2Var.a(null);
                return;
            case 20:
                hm.c3(new pc4(this.b, ((nh7) this.c).k0(new ArrayList((HashSet) this.d))));
                return;
            case 21:
                cfb cfbVar = (cfb) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i32 = this.b;
                lfb lfbVar = cfbVar.d;
                bfb bfbVar = lfbVar.o0;
                int i33 = lfbVar.h;
                bfbVar.B0 = arrayList9;
                bfbVar.z0 = i33;
                bfbVar.setAdapter(null);
                bfbVar.setAdapter(bfbVar.A0);
                bfbVar.setCurrentItem(i32);
                bfbVar.D0 = true;
                return;
            case 22:
                aib aibVar = (aib) this.c;
                String str2 = (String) this.d;
                int i34 = this.b;
                ArrayList arrayList10 = new ArrayList(1);
                eu6 eu6Var = new eu6();
                eu6Var.a = str2;
                eu6Var.b = null;
                arrayList10.add(eu6Var);
                iu6.d0(aibVar.a).Q(arrayList10, 15, false, false, new yha((Object) aibVar, i34, (Object) str2, (Object) arrayList10, (byte) 8));
                return;
            case 23:
                enb enbVar = (enb) this.c;
                nh7 nh7Var = (nh7) this.d;
                int i35 = this.b;
                ArrayList arrayList11 = new ArrayList();
                zj6 zj6Var3 = new zj6();
                zj6 zj6Var4 = new zj6();
                try {
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase3 = nh7Var.b;
                    Locale locale = Locale.US;
                    SQLiteCursor queryFinalized = sQLiteDatabase3.queryFinalized("SELECT DISTINCT uid FROM media_v4 WHERE uid != 0 AND mid > 0 AND type = 4", new Object[0]);
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (!fh3.B(longValue)) {
                            arrayList11.add(Long.valueOf(longValue));
                            if (fh3.D(longValue)) {
                                arrayList12.add(Long.valueOf(longValue));
                            } else {
                                arrayList13.add(Long.valueOf(-longValue));
                            }
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList12.isEmpty()) {
                        ArrayList arrayList14 = new ArrayList();
                        nh7Var.m0(arrayList12, arrayList14, false);
                        int size6 = arrayList14.size();
                        int i36 = 0;
                        while (i36 < size6) {
                            Object obj2 = arrayList14.get(i36);
                            i36++;
                            TLRPC.User user3 = (TLRPC.User) obj2;
                            zj6Var3.k(user3.id, user3);
                        }
                    }
                    if (!arrayList13.isEmpty()) {
                        ArrayList arrayList15 = new ArrayList();
                        nh7Var.R(TextUtils.join(",", arrayList13), arrayList15);
                        int size7 = arrayList15.size();
                        while (i7 < size7) {
                            Object obj3 = arrayList15.get(i7);
                            i7++;
                            TLRPC.Chat chat3 = (TLRPC.Chat) obj3;
                            zj6Var4.k(chat3.id, chat3);
                        }
                    }
                } catch (Exception e4) {
                    fd4.g(e4, true);
                }
                hm.c3(new o97((Object) enbVar, i35, (Object) arrayList11, (Object) zj6Var3, (Object) zj6Var4, (byte) 29));
                return;
            case 24:
                d0 d0Var = (d0) this.c;
                String str3 = (String) this.d;
                int i37 = this.b;
                c0 c0Var = d0Var.r.r1;
                try {
                    String lowerCase = str3.trim().toLowerCase();
                    if (lowerCase.length() == 0) {
                        d0Var.d = -1;
                        hm.c3(new yha((Object) d0Var, d0Var.d, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 10));
                        return;
                    }
                    String S0 = nd6.D0().S0(lowerCase, true, false);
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
                        String c = n3f.c(((csb) arrayList18.get(0)).e);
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
                    hm.c3(new yha((Object) d0Var, i37, (Object) arrayList16, (Object) arrayList17, (byte) 10));
                    return;
                } catch (Exception e5) {
                    fd4.g(e5, true);
                    return;
                }
            case 25:
                hm.c3(new yha(this.c, this.d, this.b, (Object) hjb.c(hm.p, R.raw.default_pattern, hm.L(120.0f), hm.L(140.0f), -16777216, 1), (byte) 11));
                return;
            case 26:
                ((fvb) this.c).b((short[]) this.d, this.b);
                return;
            case 27:
                lwb lwbVar = (lwb) this.c;
                gm1 gm1Var = (gm1) this.d;
                int i41 = this.b;
                zv1 zv1Var3 = gm1Var.b;
                int i42 = zv1.Dd;
                zv1Var3.Ua(i41);
                if (i41 != 1 && i41 != 13) {
                    r3 = false;
                }
                lwbVar.b(r3);
                return;
            case 28:
                s67 s67Var3 = (s67) this.c;
                vc2 vc2Var = (vc2) this.d;
                int i43 = this.b;
                HashMap hashMap = v5c.Q;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(v5c.s(s67Var3)));
                }
                if (vc2Var != null) {
                    vc2Var.Y(3);
                }
                op7.f(i43).k(op7.A1, s67Var3);
                op7.f(i43).k(op7.E1, new Object[0]);
                return;
            default:
                mec mecVar = (mec) this.c;
                String str5 = (String) this.d;
                int i44 = this.b;
                mecVar.c.remove(str5);
                ConnectionsManager.getInstance(mecVar.a).cancelRequest(i44, true);
                return;
        }
    }

    public /* synthetic */ p59(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ p59(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
