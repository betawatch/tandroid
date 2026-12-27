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
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Components.d0;
import org.telegram.ui.Components.e0;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p89 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p89(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    private final void a() {
        czb czbVar = (czb) this.c;
        String str = (String) this.d;
        ArrayList arrayList = new ArrayList(1);
        m57 m57Var = new m57();
        m57Var.a = str;
        m57Var.b = null;
        arrayList.add(m57Var);
        q57.e0(czbVar.a).R(arrayList, 15, false, false, new ixa((Object) czbVar, this.b, str, (Object) arrayList, (byte) 11));
    }

    private final void b() {
        qnd qndVar = (qnd) this.c;
        at7 at7Var = (at7) this.d;
        ArrayList arrayList = new ArrayList();
        fv6 fv6Var = new fv6();
        fv6 fv6Var2 = new fv6();
        try {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            SQLiteDatabase sQLiteDatabase = at7Var.b;
            Locale locale = Locale.US;
            int i = 0;
            SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT DISTINCT uid FROM media_v4 WHERE uid != 0 AND mid > 0 AND type = 4", new Object[0]);
            while (queryFinalized.next()) {
                long longValue = queryFinalized.longValue(0);
                if (!dm3.B(longValue)) {
                    arrayList.add(Long.valueOf(longValue));
                    if (dm3.D(longValue)) {
                        arrayList2.add(Long.valueOf(longValue));
                    } else {
                        arrayList3.add(Long.valueOf(-longValue));
                    }
                }
            }
            queryFinalized.dispose();
            if (!arrayList2.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                at7Var.n0(arrayList2, arrayList4, false);
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList4.get(i2);
                    i2++;
                    TLRPC.User user = (TLRPC.User) obj;
                    fv6Var.k(user.id, user);
                }
            }
            if (!arrayList3.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                at7Var.S(TextUtils.join(",", arrayList3), arrayList5);
                int size2 = arrayList5.size();
                while (i < size2) {
                    Object obj2 = arrayList5.get(i);
                    i++;
                    TLRPC.Chat chat = (TLRPC.Chat) obj2;
                    fv6Var2.k(chat.id, chat);
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
        an.h3(new lmb(qndVar, this.b, arrayList, fv6Var, fv6Var2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:283:0x0737, code lost:
    
        if (r1 == null) goto L249;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0749  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0889  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x08cd  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0910  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x091b  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x093b  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0952  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0947  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0912  */
    /* JADX WARN: Type inference failed for: r1v91, types: [int] */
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
        SQLiteCursor sQLiteCursor;
        NativeByteBuffer byteBufferValue;
        SQLiteCursor sQLiteCursor2;
        TLRPC.messages_EmojiGroups messages_emojigroups;
        NativeByteBuffer byteBufferValue2;
        byte b = 7;
        byte b2 = 4;
        SQLiteCursor sQLiteCursor3 = null;
        r15 = null;
        String str = null;
        UndoView undoView = null;
        SQLiteCursor sQLiteCursor4 = null;
        SQLiteCursor sQLiteCursor5 = null;
        UndoView undoView2 = null;
        r15 = null;
        r15 = null;
        r15 = null;
        r15 = null;
        r15 = null;
        hu9 hu9Var = null;
        int i5 = 0;
        switch (this.a) {
            case 0:
                b99 b99Var = (b99) this.c;
                pp9 pp9Var = (pp9) this.d;
                int i6 = this.b;
                if (pp9Var.b() == i6 && b99Var.e.Y2 == i6 && pp9Var.f == 2) {
                    b99Var.t(pp9Var, i6);
                    return;
                }
                return;
            case 1:
                uya uyaVar = (uya) this.c;
                int i7 = this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                igb igbVar = uyaVar.e;
                if (i7 != -1) {
                    int i8 = tL_starGiftCollection.collection_id;
                    int i9 = igbVar.a;
                    int f2 = igbVar.f(i8);
                    if (f2 != -1) {
                        TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) igbVar.e.remove(f2);
                        igbVar.h.remove(Integer.valueOf(tL_starGiftCollection2.collection_id));
                        hdd hddVar = new hdd();
                        hddVar.peer = kq7.w1(i9).n1(igbVar.b);
                        hddVar.collection_id = tL_starGiftCollection2.collection_id;
                        ConnectionsManager.getInstance(i9).sendRequest(hddVar, null);
                    }
                    uyaVar.f(true);
                    epe epeVar = uyaVar.n;
                    if (i7 < igbVar.d().size()) {
                        i7++;
                    }
                    epeVar.f(-1, i7);
                    uyaVar.r();
                    return;
                }
                return;
            case 2:
                zg9.p((e) this.c, this.b + 1, (xg9) this.d);
                return;
            case 3:
                rk9 rk9Var = (rk9) this.c;
                int i10 = this.b;
                TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) this.d;
                int i11 = rk9Var.f;
                TextView textView = rk9Var.b;
                vh7 vh7Var = rk9Var.s;
                ImageView imageView = rk9Var.d;
                vg0 vg0Var = rk9Var.e;
                ArrayList arrayList = rk9Var.r;
                ArrayList arrayList2 = rk9Var.n;
                if (arrayList2.isEmpty() || arrayList2.size() < i10) {
                    G = qo6.G(i10, "ReactionsCount", new Object[0]);
                } else {
                    G = String.format(qo6.J0(i10, "Reacted"), i10 == arrayList2.size() ? String.valueOf(i10) : i10 + "/" + arrayList2.size());
                }
                if (rk9Var.getMeasuredWidth() > 0) {
                    rk9Var.w = rk9Var.getMeasuredWidth();
                }
                textView.setText(G);
                TLRPC.TL_messageReactions tL_messageReactions = vh7Var.k.reactions;
                if (tL_messageReactions != null && tL_messageReactions.results.size() == 1 && !tL_messages_messageReactionsList.reactions.isEmpty()) {
                    ArrayList arrayList3 = q57.e0(i11).h;
                    int size4 = arrayList3.size();
                    int i12 = 0;
                    while (i12 < size4) {
                        Object obj = arrayList3.get(i12);
                        i12++;
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction.reaction.equals(tL_messages_messageReactionsList.reactions.get(0).reaction)) {
                            vg0Var.o(oz5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", null, tL_availableReaction);
                            vg0Var.setVisibility(0);
                            vg0Var.setAlpha(0.0f);
                            vg0Var.animate().alpha(1.0f).start();
                            imageView.setVisibility(8);
                            ArrayList<TLRPC.User> arrayList4 = tL_messages_messageReactionsList.users;
                            size = arrayList4.size();
                            i = 0;
                            while (i < size) {
                                TLRPC.User user = arrayList4.get(i);
                                i++;
                                TLRPC.User user2 = user;
                                TLRPC.Peer peer = vh7Var.k.from_id;
                                if (peer != null && user2.id != peer.user_id) {
                                    int i13 = i5;
                                    while (true) {
                                        if (i13 < arrayList.size()) {
                                            int i14 = i13;
                                            if (((qk9) arrayList.get(i13)).b != user2.id) {
                                                i13 = i14 + 1;
                                            }
                                        } else {
                                            arrayList.add(new qk9(0, user2));
                                        }
                                    }
                                }
                                i5 = 0;
                            }
                            ArrayList<TLRPC.Chat> arrayList5 = tL_messages_messageReactionsList.chats;
                            size2 = arrayList5.size();
                            i2 = 0;
                            while (i2 < size2) {
                                TLRPC.Chat chat = arrayList5.get(i2);
                                i2++;
                                TLRPC.Chat chat2 = chat;
                                TLRPC.Peer peer2 = vh7Var.k.from_id;
                                if (peer2 != null && chat2.id != peer2.user_id) {
                                    while (true) {
                                        if (i4 < arrayList.size()) {
                                            i4 = ((qk9) arrayList.get(i4)).b != (-chat2.id) ? i4 + 1 : 0;
                                        } else {
                                            arrayList.add(new qk9(0, chat2));
                                        }
                                    }
                                }
                            }
                            it4 it4Var = rk9Var.a;
                            bf0 bf0Var = rk9Var.c;
                            rk9Var.setEnabled(arrayList.size() <= 0);
                            for (i3 = 0; i3 < 3; i3++) {
                                if (i3 < arrayList.size()) {
                                    bf0Var.b(i3, i11, ((qk9) arrayList.get(i3)).a);
                                } else {
                                    bf0Var.b(i3, i11, null);
                                }
                            }
                            size3 = arrayList.size();
                            if (size3 != 1) {
                                M = an.M(24.0f);
                            } else {
                                if (size3 != 2) {
                                    f = 0.0f;
                                    if (qo6.a0) {
                                        f = an.M(12.0f);
                                    }
                                    bf0Var.setTranslationX(f);
                                    bf0Var.a(false);
                                    textView.animate().alpha(1.0f).setDuration(220L).start();
                                    bf0Var.animate().alpha(1.0f).setDuration(220L).start();
                                    it4Var.animate().alpha(0.0f).setDuration(220L).setListener(new pp4(it4Var)).start();
                                    return;
                                }
                                M = an.M(12.0f);
                            }
                            f = M;
                            if (qo6.a0) {
                            }
                            bf0Var.setTranslationX(f);
                            bf0Var.a(false);
                            textView.animate().alpha(1.0f).setDuration(220L).start();
                            bf0Var.animate().alpha(1.0f).setDuration(220L).start();
                            it4Var.animate().alpha(0.0f).setDuration(220L).setListener(new pp4(it4Var)).start();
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
                it4 it4Var2 = rk9Var.a;
                bf0 bf0Var2 = rk9Var.c;
                rk9Var.setEnabled(arrayList.size() <= 0);
                while (i3 < 3) {
                }
                size3 = arrayList.size();
                if (size3 != 1) {
                }
                f = M;
                if (qo6.a0) {
                }
                bf0Var2.setTranslationX(f);
                bf0Var2.a(false);
                textView.animate().alpha(1.0f).setDuration(220L).start();
                bf0Var2.animate().alpha(1.0f).setDuration(220L).start();
                it4Var2.animate().alpha(0.0f).setDuration(220L).setListener(new pp4(it4Var2)).start();
                return;
            case 4:
                e eVar = (e) this.c;
                int i15 = this.b;
                wy9 wy9Var = (wy9) this.d;
                x51.b0(eVar).c(qo6.M0(2131754481, null)).j();
                kq7.w1(i15).o0(false);
                an.h3(wy9Var);
                return;
            case 5:
                Runnable runnable = (Runnable) this.c;
                x51 x51Var = (x51) this.d;
                int i16 = this.b;
                runnable.run();
                x51Var.c(qo6.M0(2131754481, null)).j();
                kq7.w1(i16).o0(false);
                return;
            case 6:
                at7 at7Var = (at7) this.c;
                int i17 = this.b;
                ud4 ud4Var = (ud4) this.d;
                try {
                    sQLiteCursor = at7Var.b.queryFinalized("SELECT data, hash FROM star_gift_attributes WHERE id = 0", new Object[0]);
                    try {
                        try {
                            if (sQLiteCursor.next() && (byteBufferValue = sQLiteCursor.byteBufferValue(0)) != null) {
                                ArrayList deserialize = Vector.deserialize((InputSerializedData) byteBufferValue, (Vector.TLDeserializer) new dld((byte) 10), false);
                                byteBufferValue.reuse();
                                hu9 hu9Var2 = new hu9();
                                hu9Var2.a = sQLiteCursor.longValue(1);
                                hu9Var2.b.addAll(sgb.j(deserialize, TL_stars.starGiftAttributeModel.class));
                                hu9Var2.c.addAll(sgb.j(deserialize, TL_stars.starGiftAttributeBackdrop.class));
                                hu9Var2.d.addAll(sgb.j(deserialize, TL_stars.starGiftAttributePattern.class));
                                if (hu9Var2.a != 0) {
                                    if (!deserialize.isEmpty()) {
                                        hu9Var = hu9Var2;
                                    }
                                }
                            }
                        } catch (Exception e) {
                            e = e;
                            mk4.g(e, true);
                            break;
                        }
                    } catch (Throwable th) {
                        th = th;
                        sQLiteCursor3 = sQLiteCursor;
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
                sQLiteCursor.dispose();
                an.h3(new p89(i17, hu9Var, ud4Var, b));
                return;
            case 7:
                int i18 = this.b;
                hu9 hu9Var3 = (hu9) this.c;
                ud4 ud4Var2 = (ud4) this.d;
                boolean[] zArr = ju9.G;
                if (!zArr[i18]) {
                    zArr[i18] = true;
                    ju9.F[i18] = hu9Var3;
                }
                ud4Var2.run();
                return;
            case 8:
                c3a c3aVar = (c3a) this.c;
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.d;
                int i19 = this.b;
                f3a m = c3aVar.getGrid().m(pagetablecell);
                if (m != null) {
                    ix9 ix9Var = m.a;
                    ix9Var.P();
                    ix9Var.setSelection(Math.max(0, Math.min(i19, ix9Var.length())));
                    return;
                }
                return;
            case 9:
                tfa tfaVar = (tfa) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                int i20 = this.b;
                message.send_state = 0;
                e38 notificationCenter = tfaVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(message.id);
                Integer valueOf2 = Integer.valueOf(message.id);
                Long valueOf3 = Long.valueOf(message.dialog_id);
                Integer valueOf4 = Integer.valueOf(i20);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message, valueOf3, 0L, valueOf4, bool);
                tfaVar.getNotificationCenter().k(22, Integer.valueOf(message.id), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i20), bool);
                tfaVar.getSendMessagesHelper().c0(message.id);
                tfaVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 10:
                ywa ywaVar = (ywa) this.c;
                int i21 = this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                wwa wwaVar = ywaVar.e;
                bxa bxaVar = ywaVar.O;
                if (i21 == ywaVar.r) {
                    ywaVar.b();
                    ywaVar.M = false;
                    ywaVar.w = i21;
                    if (ywaVar.s != i21) {
                        wwaVar.b();
                    }
                    cwa cwaVar = bxaVar.z1;
                    ywa ywaVar2 = bxaVar.G1;
                    if (cwaVar.getAdapter() != ywaVar2) {
                        bxaVar.D0();
                        ywaVar2.f();
                    }
                    for (int i22 = 0; i22 < arrayList6.size(); i22++) {
                        TLObject tLObject = ((qwa) arrayList6.get(i22)).b;
                        if (tLObject instanceof TLRPC.User) {
                            kq7.w1(bxaVar.a).p4((TLRPC.User) tLObject, true, false);
                        } else if (tLObject instanceof TLRPC.Chat) {
                            kq7.w1(bxaVar.a).h4((TLRPC.Chat) tLObject, true);
                        }
                    }
                    Object[] objArr = !ywaVar.d.isEmpty() && arrayList6.isEmpty();
                    if (ywaVar.d.isEmpty()) {
                        arrayList6.isEmpty();
                    }
                    if (objArr != false) {
                        bxaVar.D0();
                    }
                    ywaVar.d = arrayList6;
                    wwaVar.f(arrayList6, null);
                    int i23 = ywaVar.N;
                    if (ywaVar.b() != 0 || wwaVar.e() || ywaVar.M) {
                        bxaVar.r2.b(i23);
                    } else {
                        bxaVar.K1.e(false, true);
                    }
                    ywaVar.f();
                    bxaVar.z0(true);
                    return;
                }
                return;
            case 11:
                s1b s1bVar = (s1b) this.c;
                s1bVar.N(this.b, (oo9) this.d, false);
                s1bVar.z1 = null;
                return;
            case 12:
                ((s1b) this.c).G0(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 13:
                e eVar2 = (e) this.c;
                fv6 fv6Var = (fv6) this.d;
                int i24 = this.b;
                if (eVar2 instanceof rx1) {
                    rx1 rx1Var = (rx1) eVar2;
                    rx1Var.o6();
                    undoView2 = rx1Var.R3;
                } else if (eVar2 instanceof ProfileActivity) {
                    undoView2 = ((ProfileActivity) eVar2).P;
                }
                if (undoView2 != null) {
                    if (fv6Var.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) fv6Var.n(0)).id, Integer.valueOf(i24), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i24), Integer.valueOf(fv6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 14:
                e1b e1bVar = (e1b) this.c;
                int i25 = this.b;
                pad padVar = (pad) this.d;
                if (i25 == e1bVar.I) {
                    e1bVar.H = ConnectionsManager.getInstance(e1bVar.d).sendRequest(padVar, new g52(e1bVar, i25, b2));
                    return;
                }
                return;
            case 15:
                e1b e1bVar2 = (e1b) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i26 = this.b;
                ArrayList arrayList7 = e1bVar2.h;
                int i27 = e1bVar2.d;
                if ((tLObject2 instanceof TLRPC.messages_Messages) && i26 == e1bVar2.I) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                    kq7.w1(i27).q4(messages_messages.users, false);
                    kq7.w1(i27).j4(messages_messages.chats, false);
                    at7.b0(i27).r1(messages_messages.users, messages_messages.chats, true, true);
                    for (int i28 = 0; i28 < messages_messages.messages.size(); i28++) {
                        vh7 vh7Var2 = new vh7(i27, messages_messages.messages.get(i28), false, true);
                        if (vh7Var2.J2()) {
                            vh7Var2.V2 = true;
                        }
                        vh7Var2.Y5(e1bVar2.x, true);
                        arrayList7.add(vh7Var2);
                    }
                    e1bVar2.w = messages_messages.count;
                    if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                        e1bVar2.s = arrayList7.size() >= messages_messages.count;
                    } else if (messages_messages instanceof TLRPC.TL_messages_messages) {
                        e1bVar2.s = true;
                    }
                    e1bVar2.G(false);
                    e1bVar2.r = false;
                    e1bVar2.H = -1;
                    return;
                }
                return;
            case 16:
                p6b p6bVar = (p6b) this.c;
                int i29 = this.b;
                wf2 wf2Var = (wf2) this.d;
                p6bVar.a1 = false;
                if (!p6bVar.X0 && p6bVar.Y0) {
                    p6bVar.y(true);
                    return;
                }
                p6bVar.o0 = p6bVar.h1[0];
                p6bVar.g();
                cx3.q(i29).v(wf2Var);
                p6bVar.E();
                p6bVar.t();
                return;
            case 17:
                fdb fdbVar = (fdb) this.c;
                int i30 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
                int[] iArr = fdbVar.c0;
                bdb bdbVar = fdbVar.f;
                zcb zcbVar = fdbVar.h;
                byte b3 = 17;
                if (starGift != null) {
                    ddb ddbVar = new ddb(fdbVar.getContext());
                    ddbVar.a(starGift, false);
                    ddbVar.setRotation(180.0f);
                    zcbVar.f(i30, ddbVar);
                    ddbVar.setScaleX(0.5f);
                    ddbVar.setScaleY(0.5f);
                    ddbVar.setAlpha(0.0f);
                    ViewPropertyAnimator duration = ddbVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(520L);
                    d93 d93Var = d93.h;
                    ViewPropertyAnimator interpolator = duration.setInterpolator(d93Var);
                    interpolator.setUpdateListener(new fga(fdbVar, b3));
                    interpolator.start();
                    zcbVar.a[i30].setVisibility(8);
                    bdbVar.setVisibility(0);
                    bdbVar.setAlpha(0.0f);
                    bdbVar.animate().alpha(0.5f).setDuration(820L).setInterpolator(d93Var).start();
                    return;
                }
                FrameLayout frameLayout = new FrameLayout(fdbVar.getContext());
                tj9 tj9Var = new tj9(fdbVar.getContext());
                tj9Var.f(R.raw.gift_broken, 32, 32, null);
                frameLayout.addView(tj9Var, tzg.e(32, 32, 17));
                tj9Var.setScaleX(0.5f);
                tj9Var.setScaleY(0.5f);
                tj9Var.setAlpha(0.0f);
                tj9Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                fdbVar.q0 = tj9Var;
                frameLayout.setBackground(new tdb(an.M(12.0f), ord.q1(0.075f, -1)));
                zcbVar.a[i30].setVisibility(8);
                frameLayout.setRotation(180.0f);
                zcbVar.f(i30, frameLayout);
                fdbVar.J.a(iArr[2], iArr[3]);
                edb edbVar = fdbVar.b;
                int[] iArr2 = fdbVar.b0;
                edbVar.a(iArr2[2], iArr2[3]);
                bdbVar.a(iArr[3], iArr[2]);
                return;
            case 18:
                ((tab) this.d).a(qo6.a0(null, null, 2131749923, fc.R0(this.b)), (wdb) this.c, Boolean.FALSE);
                return;
            case 19:
                sgb sgbVar = (sgb) this.c;
                int i31 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                boolean[] zArr2 = sgbVar.r;
                ArrayList[] arrayListArr = sgbVar.q;
                int i32 = sgbVar.a;
                sgbVar.t[i31] = false;
                if (tLObject3 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject3;
                    kq7.w1(i32).q4(starsStatus.users, false);
                    kq7.w1(i32).j4(starsStatus.chats, false);
                    arrayListArr[i31].addAll(starsStatus.history);
                    zArr2[i31] = !arrayListArr[i31].isEmpty() || zArr2[i31];
                    boolean[] zArr3 = sgbVar.u;
                    boolean z = (starsStatus.flags & 1) == 0;
                    zArr3[i31] = z;
                    sgbVar.s[i31] = z ? null : starsStatus.next_offset;
                    sgbVar.j0(starsStatus.balance);
                    e38.f(i32).k(e38.F3, new Object[0]);
                    return;
                }
                return;
            case 20:
                g31.u((Context) this.c, "https://" + kq7.w1(this.b).S2 + "/nft/" + ((String) this.d));
                return;
            case 21:
                ?? r1 = this.b;
                Integer num = (Integer) this.c;
                e eVar3 = (e) this.d;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = at7.b0(r1).b;
                        if (sQLiteDatabase != null) {
                            sQLiteCursor2 = sQLiteDatabase.queryFinalized("SELECT data FROM emoji_groups WHERE type = ?", num);
                            try {
                                if (!sQLiteCursor2.next() || (byteBufferValue2 = sQLiteCursor2.byteBufferValue(0)) == null) {
                                    messages_emojigroups = null;
                                } else {
                                    messages_emojigroups = TLRPC.messages_EmojiGroups.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), true);
                                    byteBufferValue2.reuse();
                                }
                                if (messages_emojigroups instanceof TLRPC.TL_messages_emojiGroups) {
                                    eVar3.a(Long.valueOf(r2.hash), (TLRPC.TL_messages_emojiGroups) messages_emojigroups);
                                } else {
                                    eVar3.a(0L, null);
                                }
                                sQLiteCursor4 = sQLiteCursor2;
                            } catch (Exception e3) {
                                e = e3;
                                mk4.g(e, true);
                                eVar3.a(0L, null);
                                if (sQLiteCursor2 != null) {
                                    sQLiteCursor2.dispose();
                                    return;
                                }
                                return;
                            }
                        }
                        if (sQLiteCursor4 != null) {
                            sQLiteCursor4.dispose();
                            return;
                        }
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        sQLiteCursor5 = r1;
                        if (sQLiteCursor5 != null) {
                            sQLiteCursor5.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e4) {
                    e = e4;
                    sQLiteCursor2 = null;
                } catch (Throwable th4) {
                    th = th4;
                    if (sQLiteCursor5 != null) {
                    }
                    throw th;
                }
                break;
            case 22:
                int i33 = this.b;
                TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups = (TLRPC.TL_messages_emojiGroups) this.c;
                Integer num2 = (Integer) this.d;
                try {
                    SQLiteDatabase sQLiteDatabase2 = at7.b0(i33).b;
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
                } catch (Exception e5) {
                    mk4.g(e5, true);
                    return;
                }
            case 23:
                pnb pnbVar = (pnb) this.c;
                fv6 fv6Var2 = (fv6) this.d;
                int i34 = this.b;
                e eVar4 = pnbVar.T2.E1;
                if (eVar4 instanceof rx1) {
                    rx1 rx1Var2 = (rx1) eVar4;
                    rx1Var2.o6();
                    undoView = rx1Var2.R3;
                } else if (eVar4 instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar4).P;
                }
                if (undoView != null) {
                    if (fv6Var2.m() == 1) {
                        undoView.m(((TLRPC.Dialog) fv6Var2.n(0)).id, Integer.valueOf(i34), 53);
                        return;
                    } else {
                        undoView.k(0L, 53, Integer.valueOf(i34), Integer.valueOf(fv6Var2.m()), null, null);
                        return;
                    }
                }
                return;
            case 24:
                TLObject tLObject4 = (TLObject) this.c;
                int i35 = this.b;
                kt2 kt2Var = (kt2) this.d;
                if (tLObject4 instanceof wpc) {
                    ArrayList<TL_stories.TL_storyAlbum> arrayList8 = ((wpc) tLObject4).albums;
                    int size5 = arrayList8.size();
                    while (i5 < size5) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList8.get(i5);
                        i5++;
                        TL_stories.TL_storyAlbum tL_storyAlbum2 = tL_storyAlbum;
                        if (tL_storyAlbum2.album_id == i35) {
                            kt2Var.a(tL_storyAlbum2);
                            return;
                        }
                    }
                }
                kt2Var.a(null);
                return;
            case 25:
                an.h3(new wj4(this.b, ((at7) this.c).l0(new ArrayList((HashSet) this.d))));
                return;
            case 26:
                vvb vvbVar = (vvb) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i36 = this.b;
                ewb ewbVar = vvbVar.d;
                uvb uvbVar = ewbVar.r0;
                int i37 = ewbVar.h;
                uvbVar.E0 = arrayList9;
                uvbVar.C0 = i37;
                uvbVar.setAdapter(null);
                uvbVar.setAdapter(uvbVar.D0);
                uvbVar.setCurrentItem(i36);
                uvbVar.G0 = true;
                return;
            case 27:
                a();
                return;
            case 28:
                b();
                return;
            default:
                e0 e0Var = (e0) this.c;
                String str2 = (String) this.d;
                int i38 = this.b;
                d0 d0Var = e0Var.r.q1;
                try {
                    String lowerCase = str2.trim().toLowerCase();
                    if (lowerCase.length() == 0) {
                        e0Var.d = -1;
                        an.h3(new ixa((Object) e0Var, e0Var.d, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 13));
                        return;
                    }
                    String S0 = qo6.D0().S0(lowerCase, true, false);
                    if (!lowerCase.equals(S0) && S0.length() != 0) {
                        str = S0;
                    }
                    int i39 = (str != null ? 1 : 0) + 1;
                    String[] strArr = new String[i39];
                    strArr[0] = lowerCase;
                    if (str != null) {
                        strArr[1] = str;
                    }
                    ArrayList arrayList10 = new ArrayList();
                    ArrayList arrayList11 = new ArrayList();
                    int size6 = d0Var.d.size();
                    for (int i40 = 0; i40 < size6; i40++) {
                        ArrayList arrayList12 = (ArrayList) d0Var.d.get(i40);
                        String c = j9h.c(((ssd) arrayList12.get(0)).e);
                        String lowerCase2 = c.toLowerCase();
                        int i41 = 0;
                        while (true) {
                            if (i41 < i39) {
                                String str3 = strArr[i41];
                                if (lowerCase2.contains(str3)) {
                                    arrayList10.add(arrayList12);
                                    arrayList11.add(e0.E(c, str3));
                                } else {
                                    i41++;
                                }
                            }
                        }
                    }
                    an.h3(new ixa((Object) e0Var, i38, (Object) arrayList10, (Object) arrayList11, (byte) 13));
                    return;
                } catch (Exception e6) {
                    mk4.g(e6, true);
                    return;
                }
        }
    }

    public /* synthetic */ p89(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ p89(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
