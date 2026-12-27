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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q79 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ q79(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    private final void a() {
        vxb vxbVar = (vxb) this.c;
        String str = (String) this.d;
        ArrayList arrayList = new ArrayList(1);
        y47 y47Var = new y47();
        y47Var.a = str;
        y47Var.b = null;
        arrayList.add(y47Var);
        c57.e0(vxbVar.a).R(arrayList, 15, false, false, new iwa((Object) vxbVar, this.b, str, (Object) arrayList, (byte) 11));
    }

    private final void b() {
        hmd hmdVar = (hmd) this.c;
        ms7 ms7Var = (ms7) this.d;
        ArrayList arrayList = new ArrayList();
        dv6 dv6Var = new dv6();
        dv6 dv6Var2 = new dv6();
        try {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            SQLiteDatabase sQLiteDatabase = ms7Var.b;
            Locale locale = Locale.US;
            int i = 0;
            SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT DISTINCT uid FROM media_v4 WHERE uid != 0 AND mid > 0 AND type = 4", new Object[0]);
            while (queryFinalized.next()) {
                long longValue = queryFinalized.longValue(0);
                if (!cm3.B(longValue)) {
                    arrayList.add(Long.valueOf(longValue));
                    if (cm3.D(longValue)) {
                        arrayList2.add(Long.valueOf(longValue));
                    } else {
                        arrayList3.add(Long.valueOf(-longValue));
                    }
                }
            }
            queryFinalized.dispose();
            if (!arrayList2.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                ms7Var.n0(arrayList2, arrayList4, false);
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList4.get(i2);
                    i2++;
                    TLRPC.User user = (TLRPC.User) obj;
                    dv6Var.k(user.id, user);
                }
            }
            if (!arrayList3.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                ms7Var.S(TextUtils.join(",", arrayList3), arrayList5);
                int size2 = arrayList5.size();
                while (i < size2) {
                    Object obj2 = arrayList5.get(i);
                    i++;
                    TLRPC.Chat chat = (TLRPC.Chat) obj2;
                    dv6Var2.k(chat.id, chat);
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
        an.h3(new mlb(hmdVar, this.b, arrayList, dv6Var, dv6Var2));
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
        it9 it9Var = null;
        int i5 = 0;
        switch (this.a) {
            case 0:
                c89 c89Var = (c89) this.c;
                qo9 qo9Var = (qo9) this.d;
                int i6 = this.b;
                if (qo9Var.b() == i6 && c89Var.e.Y2 == i6 && qo9Var.f == 2) {
                    c89Var.t(qo9Var, i6);
                    return;
                }
                return;
            case 1:
                vxa vxaVar = (vxa) this.c;
                int i7 = this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                jfb jfbVar = vxaVar.e;
                if (i7 != -1) {
                    int i8 = tL_starGiftCollection.collection_id;
                    int i9 = jfbVar.a;
                    int f2 = jfbVar.f(i8);
                    if (f2 != -1) {
                        TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) jfbVar.e.remove(f2);
                        jfbVar.h.remove(Integer.valueOf(tL_starGiftCollection2.collection_id));
                        xbd xbdVar = new xbd();
                        xbdVar.peer = wp7.w1(i9).n1(jfbVar.b);
                        xbdVar.collection_id = tL_starGiftCollection2.collection_id;
                        ConnectionsManager.getInstance(i9).sendRequest(xbdVar, null);
                    }
                    vxaVar.f(true);
                    pne pneVar = vxaVar.n;
                    if (i7 < jfbVar.d().size()) {
                        i7++;
                    }
                    pneVar.f(-1, i7);
                    vxaVar.r();
                    return;
                }
                return;
            case 2:
                yf9.p((e) this.c, this.b + 1, (wf9) this.d);
                return;
            case 3:
                rj9 rj9Var = (rj9) this.c;
                int i10 = this.b;
                TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) this.d;
                int i11 = rj9Var.f;
                TextView textView = rj9Var.b;
                hh7 hh7Var = rj9Var.s;
                ImageView imageView = rj9Var.d;
                vg0 vg0Var = rj9Var.e;
                ArrayList arrayList = rj9Var.r;
                ArrayList arrayList2 = rj9Var.n;
                if (arrayList2.isEmpty() || arrayList2.size() < i10) {
                    G = oo6.G(i10, "ReactionsCount", new Object[0]);
                } else {
                    G = String.format(oo6.J0(i10, "Reacted"), i10 == arrayList2.size() ? String.valueOf(i10) : i10 + "/" + arrayList2.size());
                }
                if (rj9Var.getMeasuredWidth() > 0) {
                    rj9Var.w = rj9Var.getMeasuredWidth();
                }
                textView.setText(G);
                TLRPC.TL_messageReactions tL_messageReactions = hh7Var.k.reactions;
                if (tL_messageReactions != null && tL_messageReactions.results.size() == 1 && !tL_messages_messageReactionsList.reactions.isEmpty()) {
                    ArrayList arrayList3 = c57.e0(i11).h;
                    int size4 = arrayList3.size();
                    int i12 = 0;
                    while (i12 < size4) {
                        Object obj = arrayList3.get(i12);
                        i12++;
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction.reaction.equals(tL_messages_messageReactionsList.reactions.get(0).reaction)) {
                            vg0Var.o(mz5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", null, tL_availableReaction);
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
                                TLRPC.Peer peer = hh7Var.k.from_id;
                                if (peer != null && user2.id != peer.user_id) {
                                    int i13 = i5;
                                    while (true) {
                                        if (i13 < arrayList.size()) {
                                            int i14 = i13;
                                            if (((qj9) arrayList.get(i13)).b != user2.id) {
                                                i13 = i14 + 1;
                                            }
                                        } else {
                                            arrayList.add(new qj9(0, user2));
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
                                TLRPC.Peer peer2 = hh7Var.k.from_id;
                                if (peer2 != null && chat2.id != peer2.user_id) {
                                    while (true) {
                                        if (i4 < arrayList.size()) {
                                            i4 = ((qj9) arrayList.get(i4)).b != (-chat2.id) ? i4 + 1 : 0;
                                        } else {
                                            arrayList.add(new qj9(0, chat2));
                                        }
                                    }
                                }
                            }
                            ht4 ht4Var = rj9Var.a;
                            bf0 bf0Var = rj9Var.c;
                            rj9Var.setEnabled(arrayList.size() <= 0);
                            for (i3 = 0; i3 < 3; i3++) {
                                if (i3 < arrayList.size()) {
                                    bf0Var.b(i3, i11, ((qj9) arrayList.get(i3)).a);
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
                                    if (oo6.a0) {
                                        f = an.M(12.0f);
                                    }
                                    bf0Var.setTranslationX(f);
                                    bf0Var.a(false);
                                    textView.animate().alpha(1.0f).setDuration(220L).start();
                                    bf0Var.animate().alpha(1.0f).setDuration(220L).start();
                                    ht4Var.animate().alpha(0.0f).setDuration(220L).setListener(new op4(ht4Var)).start();
                                    return;
                                }
                                M = an.M(12.0f);
                            }
                            f = M;
                            if (oo6.a0) {
                            }
                            bf0Var.setTranslationX(f);
                            bf0Var.a(false);
                            textView.animate().alpha(1.0f).setDuration(220L).start();
                            bf0Var.animate().alpha(1.0f).setDuration(220L).start();
                            ht4Var.animate().alpha(0.0f).setDuration(220L).setListener(new op4(ht4Var)).start();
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
                ht4 ht4Var2 = rj9Var.a;
                bf0 bf0Var2 = rj9Var.c;
                rj9Var.setEnabled(arrayList.size() <= 0);
                while (i3 < 3) {
                }
                size3 = arrayList.size();
                if (size3 != 1) {
                }
                f = M;
                if (oo6.a0) {
                }
                bf0Var2.setTranslationX(f);
                bf0Var2.a(false);
                textView.animate().alpha(1.0f).setDuration(220L).start();
                bf0Var2.animate().alpha(1.0f).setDuration(220L).start();
                ht4Var2.animate().alpha(0.0f).setDuration(220L).setListener(new op4(ht4Var2)).start();
                return;
            case 4:
                e eVar = (e) this.c;
                int i15 = this.b;
                wz9 wz9Var = (wz9) this.d;
                w51.b0(eVar).c(oo6.M0(2131754481, null)).j();
                wp7.w1(i15).o0(false);
                an.h3(wz9Var);
                return;
            case 5:
                Runnable runnable = (Runnable) this.c;
                w51 w51Var = (w51) this.d;
                int i16 = this.b;
                runnable.run();
                w51Var.c(oo6.M0(2131754481, null)).j();
                wp7.w1(i16).o0(false);
                return;
            case 6:
                ms7 ms7Var = (ms7) this.c;
                int i17 = this.b;
                td4 td4Var = (td4) this.d;
                try {
                    sQLiteCursor = ms7Var.b.queryFinalized("SELECT data, hash FROM star_gift_attributes WHERE id = 0", new Object[0]);
                    try {
                        try {
                            if (sQLiteCursor.next() && (byteBufferValue = sQLiteCursor.byteBufferValue(0)) != null) {
                                ArrayList deserialize = Vector.deserialize((InputSerializedData) byteBufferValue, (Vector.TLDeserializer) new ujd((byte) 10), false);
                                byteBufferValue.reuse();
                                it9 it9Var2 = new it9();
                                it9Var2.a = sQLiteCursor.longValue(1);
                                it9Var2.b.addAll(tfb.j(deserialize, TL_stars.starGiftAttributeModel.class));
                                it9Var2.c.addAll(tfb.j(deserialize, TL_stars.starGiftAttributeBackdrop.class));
                                it9Var2.d.addAll(tfb.j(deserialize, TL_stars.starGiftAttributePattern.class));
                                if (it9Var2.a != 0) {
                                    if (!deserialize.isEmpty()) {
                                        it9Var = it9Var2;
                                    }
                                }
                            }
                        } catch (Exception e) {
                            e = e;
                            lk4.g(e, true);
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
                an.h3(new q79(i17, it9Var, td4Var, b));
                return;
            case 7:
                int i18 = this.b;
                it9 it9Var3 = (it9) this.c;
                td4 td4Var2 = (td4) this.d;
                boolean[] zArr = kt9.G;
                if (!zArr[i18]) {
                    zArr[i18] = true;
                    kt9.F[i18] = it9Var3;
                }
                td4Var2.run();
                return;
            case 8:
                d2a d2aVar = (d2a) this.c;
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.d;
                int i19 = this.b;
                g2a m = d2aVar.getGrid().m(pagetablecell);
                if (m != null) {
                    jw9 jw9Var = m.a;
                    jw9Var.P();
                    jw9Var.setSelection(Math.max(0, Math.min(i19, jw9Var.length())));
                    return;
                }
                return;
            case 9:
                uea ueaVar = (uea) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                int i20 = this.b;
                message.send_state = 0;
                q28 notificationCenter = ueaVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(message.id);
                Integer valueOf2 = Integer.valueOf(message.id);
                Long valueOf3 = Long.valueOf(message.dialog_id);
                Integer valueOf4 = Integer.valueOf(i20);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message, valueOf3, 0L, valueOf4, bool);
                ueaVar.getNotificationCenter().k(22, Integer.valueOf(message.id), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i20), bool);
                ueaVar.getSendMessagesHelper().c0(message.id);
                ueaVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 10:
                yva yvaVar = (yva) this.c;
                int i21 = this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                wva wvaVar = yvaVar.e;
                bwa bwaVar = yvaVar.O;
                if (i21 == yvaVar.r) {
                    yvaVar.b();
                    yvaVar.M = false;
                    yvaVar.w = i21;
                    if (yvaVar.s != i21) {
                        wvaVar.b();
                    }
                    cva cvaVar = bwaVar.z1;
                    yva yvaVar2 = bwaVar.G1;
                    if (cvaVar.getAdapter() != yvaVar2) {
                        bwaVar.D0();
                        yvaVar2.f();
                    }
                    for (int i22 = 0; i22 < arrayList6.size(); i22++) {
                        TLObject tLObject = ((qva) arrayList6.get(i22)).b;
                        if (tLObject instanceof TLRPC.User) {
                            wp7.w1(bwaVar.a).p4((TLRPC.User) tLObject, true, false);
                        } else if (tLObject instanceof TLRPC.Chat) {
                            wp7.w1(bwaVar.a).h4((TLRPC.Chat) tLObject, true);
                        }
                    }
                    Object[] objArr = !yvaVar.d.isEmpty() && arrayList6.isEmpty();
                    if (yvaVar.d.isEmpty()) {
                        arrayList6.isEmpty();
                    }
                    if (objArr != false) {
                        bwaVar.D0();
                    }
                    yvaVar.d = arrayList6;
                    wvaVar.f(arrayList6, null);
                    int i23 = yvaVar.N;
                    if (yvaVar.b() != 0 || wvaVar.e() || yvaVar.M) {
                        bwaVar.r2.b(i23);
                    } else {
                        bwaVar.K1.e(false, true);
                    }
                    yvaVar.f();
                    bwaVar.z0(true);
                    return;
                }
                return;
            case 11:
                t0b t0bVar = (t0b) this.c;
                t0bVar.N(this.b, (pn9) this.d, false);
                t0bVar.z1 = null;
                return;
            case 12:
                ((t0b) this.c).G0(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 13:
                e eVar2 = (e) this.c;
                dv6 dv6Var = (dv6) this.d;
                int i24 = this.b;
                if (eVar2 instanceof qx1) {
                    qx1 qx1Var = (qx1) eVar2;
                    qx1Var.o6();
                    undoView2 = qx1Var.R3;
                } else if (eVar2 instanceof ProfileActivity) {
                    undoView2 = ((ProfileActivity) eVar2).P;
                }
                if (undoView2 != null) {
                    if (dv6Var.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) dv6Var.n(0)).id, Integer.valueOf(i24), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i24), Integer.valueOf(dv6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 14:
                f0b f0bVar = (f0b) this.c;
                int i25 = this.b;
                f9d f9dVar = (f9d) this.d;
                if (i25 == f0bVar.I) {
                    f0bVar.H = ConnectionsManager.getInstance(f0bVar.d).sendRequest(f9dVar, new f52(f0bVar, i25, b2));
                    return;
                }
                return;
            case 15:
                f0b f0bVar2 = (f0b) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i26 = this.b;
                ArrayList arrayList7 = f0bVar2.h;
                int i27 = f0bVar2.d;
                if ((tLObject2 instanceof TLRPC.messages_Messages) && i26 == f0bVar2.I) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                    wp7.w1(i27).q4(messages_messages.users, false);
                    wp7.w1(i27).j4(messages_messages.chats, false);
                    ms7.b0(i27).r1(messages_messages.users, messages_messages.chats, true, true);
                    for (int i28 = 0; i28 < messages_messages.messages.size(); i28++) {
                        hh7 hh7Var2 = new hh7(i27, messages_messages.messages.get(i28), false, true);
                        if (hh7Var2.J2()) {
                            hh7Var2.V2 = true;
                        }
                        hh7Var2.Y5(f0bVar2.x, true);
                        arrayList7.add(hh7Var2);
                    }
                    f0bVar2.w = messages_messages.count;
                    if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                        f0bVar2.s = arrayList7.size() >= messages_messages.count;
                    } else if (messages_messages instanceof TLRPC.TL_messages_messages) {
                        f0bVar2.s = true;
                    }
                    f0bVar2.G(false);
                    f0bVar2.r = false;
                    f0bVar2.H = -1;
                    return;
                }
                return;
            case 16:
                q5b q5bVar = (q5b) this.c;
                int i29 = this.b;
                vf2 vf2Var = (vf2) this.d;
                q5bVar.a1 = false;
                if (!q5bVar.X0 && q5bVar.Y0) {
                    q5bVar.y(true);
                    return;
                }
                q5bVar.o0 = q5bVar.h1[0];
                q5bVar.g();
                bx3.q(i29).v(vf2Var);
                q5bVar.E();
                q5bVar.t();
                return;
            case 17:
                gcb gcbVar = (gcb) this.c;
                int i30 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
                int[] iArr = gcbVar.c0;
                ccb ccbVar = gcbVar.f;
                acb acbVar = gcbVar.h;
                byte b3 = 17;
                if (starGift != null) {
                    ecb ecbVar = new ecb(gcbVar.getContext());
                    ecbVar.a(starGift, false);
                    ecbVar.setRotation(180.0f);
                    acbVar.f(i30, ecbVar);
                    ecbVar.setScaleX(0.5f);
                    ecbVar.setScaleY(0.5f);
                    ecbVar.setAlpha(0.0f);
                    ViewPropertyAnimator duration = ecbVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(520L);
                    c93 c93Var = c93.h;
                    ViewPropertyAnimator interpolator = duration.setInterpolator(c93Var);
                    interpolator.setUpdateListener(new gfa(gcbVar, b3));
                    interpolator.start();
                    acbVar.a[i30].setVisibility(8);
                    ccbVar.setVisibility(0);
                    ccbVar.setAlpha(0.0f);
                    ccbVar.animate().alpha(0.5f).setDuration(820L).setInterpolator(c93Var).start();
                    return;
                }
                FrameLayout frameLayout = new FrameLayout(gcbVar.getContext());
                ti9 ti9Var = new ti9(gcbVar.getContext());
                ti9Var.f(R.raw.gift_broken, 32, 32, null);
                frameLayout.addView(ti9Var, hyg.e(32, 32, 17));
                ti9Var.setScaleX(0.5f);
                ti9Var.setScaleY(0.5f);
                ti9Var.setAlpha(0.0f);
                ti9Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                gcbVar.q0 = ti9Var;
                frameLayout.setBackground(new ucb(an.M(12.0f), fqd.q1(0.075f, -1)));
                acbVar.a[i30].setVisibility(8);
                frameLayout.setRotation(180.0f);
                acbVar.f(i30, frameLayout);
                gcbVar.J.a(iArr[2], iArr[3]);
                fcb fcbVar = gcbVar.b;
                int[] iArr2 = gcbVar.b0;
                fcbVar.a(iArr2[2], iArr2[3]);
                ccbVar.a(iArr[3], iArr[2]);
                return;
            case 18:
                ((u9b) this.d).a(oo6.a0(null, null, 2131749923, fc.R0(this.b)), (xcb) this.c, Boolean.FALSE);
                return;
            case 19:
                tfb tfbVar = (tfb) this.c;
                int i31 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                boolean[] zArr2 = tfbVar.r;
                ArrayList[] arrayListArr = tfbVar.q;
                int i32 = tfbVar.a;
                tfbVar.t[i31] = false;
                if (tLObject3 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject3;
                    wp7.w1(i32).q4(starsStatus.users, false);
                    wp7.w1(i32).j4(starsStatus.chats, false);
                    arrayListArr[i31].addAll(starsStatus.history);
                    zArr2[i31] = !arrayListArr[i31].isEmpty() || zArr2[i31];
                    boolean[] zArr3 = tfbVar.u;
                    boolean z = (starsStatus.flags & 1) == 0;
                    zArr3[i31] = z;
                    tfbVar.s[i31] = z ? null : starsStatus.next_offset;
                    tfbVar.j0(starsStatus.balance);
                    q28.f(i32).k(q28.F3, new Object[0]);
                    return;
                }
                return;
            case 20:
                f31.u((Context) this.c, "https://" + wp7.w1(this.b).S2 + "/nft/" + ((String) this.d));
                return;
            case 21:
                ?? r1 = this.b;
                Integer num = (Integer) this.c;
                e eVar3 = (e) this.d;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = ms7.b0(r1).b;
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
                                lk4.g(e, true);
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
                    SQLiteDatabase sQLiteDatabase2 = ms7.b0(i33).b;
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
                    lk4.g(e5, true);
                    return;
                }
            case 23:
                qmb qmbVar = (qmb) this.c;
                dv6 dv6Var2 = (dv6) this.d;
                int i34 = this.b;
                e eVar4 = qmbVar.T2.E1;
                if (eVar4 instanceof qx1) {
                    qx1 qx1Var2 = (qx1) eVar4;
                    qx1Var2.o6();
                    undoView = qx1Var2.R3;
                } else if (eVar4 instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar4).P;
                }
                if (undoView != null) {
                    if (dv6Var2.m() == 1) {
                        undoView.m(((TLRPC.Dialog) dv6Var2.n(0)).id, Integer.valueOf(i34), 53);
                        return;
                    } else {
                        undoView.k(0L, 53, Integer.valueOf(i34), Integer.valueOf(dv6Var2.m()), null, null);
                        return;
                    }
                }
                return;
            case 24:
                TLObject tLObject4 = (TLObject) this.c;
                int i35 = this.b;
                jt2 jt2Var = (jt2) this.d;
                if (tLObject4 instanceof ooc) {
                    ArrayList<TL_stories.TL_storyAlbum> arrayList8 = ((ooc) tLObject4).albums;
                    int size5 = arrayList8.size();
                    while (i5 < size5) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList8.get(i5);
                        i5++;
                        TL_stories.TL_storyAlbum tL_storyAlbum2 = tL_storyAlbum;
                        if (tL_storyAlbum2.album_id == i35) {
                            jt2Var.a(tL_storyAlbum2);
                            return;
                        }
                    }
                }
                jt2Var.a(null);
                return;
            case 25:
                an.h3(new vj4(this.b, ((ms7) this.c).l0(new ArrayList((HashSet) this.d))));
                return;
            case 26:
                xub xubVar = (xub) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i36 = this.b;
                gvb gvbVar = xubVar.d;
                wub wubVar = gvbVar.r0;
                int i37 = gvbVar.h;
                wubVar.E0 = arrayList9;
                wubVar.C0 = i37;
                wubVar.setAdapter(null);
                wubVar.setAdapter(wubVar.D0);
                wubVar.setCurrentItem(i36);
                wubVar.G0 = true;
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
                        an.h3(new iwa((Object) e0Var, e0Var.d, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 13));
                        return;
                    }
                    String S0 = oo6.D0().S0(lowerCase, true, false);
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
                        String c = v7h.c(((jrd) arrayList12.get(0)).e);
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
                    an.h3(new iwa((Object) e0Var, i38, (Object) arrayList10, (Object) arrayList11, (byte) 13));
                    return;
                } catch (Exception e6) {
                    lk4.g(e6, true);
                    return;
                }
        }
    }

    public /* synthetic */ q79(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ q79(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
