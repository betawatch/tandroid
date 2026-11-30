// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.Serializable;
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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o69 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ o69(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0979  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x09c9  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0a0c  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0a17  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0a37  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0a4e  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0a43  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0a0e  */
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
        int M;
        float f;
        int i4;
        int i5;
        int i6;
        SQLiteCursor sQLiteCursor;
        TLRPC.messages_EmojiGroups messages_emojigroups;
        NativeByteBuffer byteBufferValue;
        byte b = 4;
        byte b2 = 3;
        UndoView undoView = null;
        r14 = null;
        String str = null;
        UndoView undoView2 = null;
        SQLiteCursor sQLiteCursor2 = null;
        SQLiteCursor sQLiteCursor3 = null;
        int i7 = 0;
        switch (this.a) {
            case 0:
                q69 q69Var = (q69) this.c;
                int i8 = this.b;
                TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) this.d;
                int i9 = q69Var.f;
                TextView textView = q69Var.b;
                a77 a77Var = q69Var.s;
                ImageView imageView = q69Var.d;
                de0 de0Var = q69Var.e;
                ArrayList arrayList = q69Var.r;
                ArrayList arrayList2 = q69Var.n;
                if (arrayList2.isEmpty() || arrayList2.size() < i8) {
                    G = xd6.G(i8, "ReactionsCount", new Object[0]);
                } else {
                    G = String.format(xd6.J0(i8, "Reacted"), i8 == arrayList2.size() ? String.valueOf(i8) : i8 + "/" + arrayList2.size());
                }
                if (q69Var.getMeasuredWidth() > 0) {
                    q69Var.w = q69Var.getMeasuredWidth();
                }
                textView.setText(G);
                TLRPC.TL_messageReactions tL_messageReactions = a77Var.k.reactions;
                if (tL_messageReactions != null && tL_messageReactions.results.size() == 1 && !tL_messages_messageReactionsList.reactions.isEmpty()) {
                    ArrayList arrayList3 = qu6.d0(i9).h;
                    int size4 = arrayList3.size();
                    int i10 = 0;
                    while (i10 < size4) {
                        Object obj = arrayList3.get(i10);
                        i10++;
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction.reaction.equals(tL_messages_messageReactionsList.reactions.get(0).reaction)) {
                            de0Var.o(mp5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", null, tL_availableReaction);
                            de0Var.setVisibility(0);
                            de0Var.setAlpha(0.0f);
                            de0Var.animate().alpha(1.0f).start();
                            imageView.setVisibility(8);
                            ArrayList<TLRPC.User> arrayList4 = tL_messages_messageReactionsList.users;
                            size = arrayList4.size();
                            i = 0;
                            while (i < size) {
                                TLRPC.User user = arrayList4.get(i);
                                int i11 = i + 1;
                                TLRPC.User user2 = user;
                                TLRPC.Peer peer = a77Var.k.from_id;
                                if (peer != null) {
                                    i6 = i11;
                                    if (user2.id != peer.user_id) {
                                        int i12 = i7;
                                        while (true) {
                                            if (i12 < arrayList.size()) {
                                                i5 = size;
                                                if (((p69) arrayList.get(i12)).b != user2.id) {
                                                    i12++;
                                                    size = i5;
                                                }
                                            } else {
                                                i5 = size;
                                                arrayList.add(new p69(0, user2));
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
                                TLRPC.Peer peer2 = a77Var.k.from_id;
                                if (peer2 != null && chat2.id != peer2.user_id) {
                                    while (true) {
                                        if (i4 < arrayList.size()) {
                                            i4 = ((p69) arrayList.get(i4)).b != (-chat2.id) ? i4 + 1 : 0;
                                        } else {
                                            arrayList.add(new p69(0, chat2));
                                        }
                                    }
                                }
                            }
                            ul4 ul4Var = q69Var.a;
                            jc0 jc0Var = q69Var.c;
                            q69Var.setEnabled(arrayList.size() <= 0);
                            for (i3 = 0; i3 < 3; i3++) {
                                if (i3 < arrayList.size()) {
                                    jc0Var.b(i3, i9, ((p69) arrayList.get(i3)).a);
                                } else {
                                    jc0Var.b(i3, i9, null);
                                }
                            }
                            size3 = arrayList.size();
                            if (size3 != 1) {
                                M = hl.M(24.0f);
                            } else {
                                if (size3 != 2) {
                                    f = 0.0f;
                                    if (xd6.a0) {
                                        f = hl.M(12.0f);
                                    }
                                    jc0Var.setTranslationX(f);
                                    jc0Var.a(false);
                                    textView.animate().alpha(1.0f).setDuration(220L).start();
                                    jc0Var.animate().alpha(1.0f).setDuration(220L).start();
                                    ul4Var.animate().alpha(0.0f).setDuration(220L).setListener(new jg4(ul4Var)).start();
                                    return;
                                }
                                M = hl.M(12.0f);
                            }
                            f = M;
                            if (xd6.a0) {
                            }
                            jc0Var.setTranslationX(f);
                            jc0Var.a(false);
                            textView.animate().alpha(1.0f).setDuration(220L).start();
                            jc0Var.animate().alpha(1.0f).setDuration(220L).start();
                            ul4Var.animate().alpha(0.0f).setDuration(220L).setListener(new jg4(ul4Var)).start();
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
                ul4 ul4Var2 = q69Var.a;
                jc0 jc0Var2 = q69Var.c;
                q69Var.setEnabled(arrayList.size() <= 0);
                while (i3 < 3) {
                }
                size3 = arrayList.size();
                if (size3 != 1) {
                }
                f = M;
                if (xd6.a0) {
                }
                jc0Var2.setTranslationX(f);
                jc0Var2.a(false);
                textView.animate().alpha(1.0f).setDuration(220L).start();
                jc0Var2.animate().alpha(1.0f).setDuration(220L).start();
                ul4Var2.animate().alpha(0.0f).setDuration(220L).setListener(new jg4(ul4Var2)).start();
                return;
            case 1:
                e eVar = (e) this.c;
                int i13 = this.b;
                fp9 fp9Var = (fp9) this.d;
                e31.b0(eVar).c(xd6.M0(2131754481, null)).j();
                ef7.s1(i13).n0(false);
                hl.d3(fp9Var);
                return;
            case 2:
                Runnable runnable = (Runnable) this.c;
                e31 e31Var = (e31) this.d;
                int i14 = this.b;
                runnable.run();
                e31Var.c(xd6.M0(2131754481, null)).j();
                ef7.s1(i14).n0(false);
                return;
            case 3:
                np9 np9Var = (np9) this.c;
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.d;
                int i15 = this.b;
                qp9 m = np9Var.getGrid().m(pagetablecell);
                if (m != null) {
                    tj9 tj9Var = m.a;
                    tj9Var.O();
                    tj9Var.setSelection(Math.max(0, Math.min(i15, tj9Var.length())));
                    return;
                }
                return;
            case 4:
                o1a o1aVar = (o1a) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                int i16 = this.b;
                message.send_state = 0;
                lq7 notificationCenter = o1aVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(message.id);
                Integer valueOf2 = Integer.valueOf(message.id);
                Long valueOf3 = Long.valueOf(message.dialog_id);
                Integer valueOf4 = Integer.valueOf(i16);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message, valueOf3, 0L, valueOf4, bool);
                o1aVar.getNotificationCenter().k(22, Integer.valueOf(message.id), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i16), bool);
                o1aVar.getSendMessagesHelper().c0(message.id);
                o1aVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 5:
                aia aiaVar = (aia) this.c;
                int i17 = this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                yha yhaVar = aiaVar.e;
                dia diaVar = aiaVar.L;
                if (i17 == aiaVar.r) {
                    aiaVar.b();
                    aiaVar.J = false;
                    aiaVar.w = i17;
                    if (aiaVar.s != i17) {
                        yhaVar.b();
                    }
                    eha ehaVar = diaVar.A1;
                    aia aiaVar2 = diaVar.H1;
                    if (ehaVar.getAdapter() != aiaVar2) {
                        diaVar.I0();
                        aiaVar2.f();
                    }
                    for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                        TLObject tLObject = ((sha) arrayList6.get(i18)).b;
                        if (tLObject instanceof TLRPC.User) {
                            ef7.s1(diaVar.a).i4((TLRPC.User) tLObject, true, false);
                        } else if (tLObject instanceof TLRPC.Chat) {
                            ef7.s1(diaVar.a).a4((TLRPC.Chat) tLObject, true);
                        }
                    }
                    Object[] objArr = !aiaVar.d.isEmpty() && arrayList6.isEmpty();
                    if (aiaVar.d.isEmpty()) {
                        arrayList6.isEmpty();
                    }
                    if (objArr != false) {
                        diaVar.I0();
                    }
                    aiaVar.d = arrayList6;
                    yhaVar.f(arrayList6, null);
                    int i19 = aiaVar.K;
                    if (aiaVar.b() != 0 || yhaVar.e() || aiaVar.J) {
                        diaVar.s2.b(i19);
                    } else {
                        diaVar.L1.e(false, true);
                    }
                    aiaVar.f();
                    diaVar.E0(true);
                    return;
                }
                return;
            case 6:
                yma ymaVar = (yma) this.c;
                ymaVar.L(this.b, (ra9) this.d, false);
                ymaVar.N1 = null;
                return;
            case 7:
                ((yma) this.c).A0(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 8:
                e eVar2 = (e) this.c;
                ik6 ik6Var = (ik6) this.d;
                int i20 = this.b;
                if (eVar2 instanceof cv1) {
                    cv1 cv1Var = (cv1) eVar2;
                    cv1Var.h6();
                    undoView = cv1Var.N3;
                } else if (eVar2 instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar2).M;
                }
                if (undoView != null) {
                    if (ik6Var.m() == 1) {
                        undoView.m(((TLRPC.Dialog) ik6Var.n(0)).id, Integer.valueOf(i20), 53);
                        return;
                    } else {
                        undoView.k(0L, 53, Integer.valueOf(i20), Integer.valueOf(ik6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 9:
                kma kmaVar = (kma) this.c;
                int i21 = this.b;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) this.d;
                if (i21 == kmaVar.F) {
                    kmaVar.E = ConnectionsManager.getInstance(kmaVar.d).sendRequest(tL_messages_search, new g22(kmaVar, i21, b));
                    return;
                }
                return;
            case 10:
                kma kmaVar2 = (kma) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i22 = this.b;
                ArrayList arrayList7 = kmaVar2.h;
                int i23 = kmaVar2.d;
                if ((tLObject2 instanceof TLRPC.messages_Messages) && i22 == kmaVar2.F) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                    ef7.s1(i23).j4(messages_messages.users, false);
                    ef7.s1(i23).c4(messages_messages.chats, false);
                    uh7.a0(i23).n1(messages_messages.users, messages_messages.chats, true, true);
                    for (int i24 = 0; i24 < messages_messages.messages.size(); i24++) {
                        a77 a77Var2 = new a77(i23, messages_messages.messages.get(i24), false, true);
                        if (a77Var2.z2()) {
                            a77Var2.S2 = true;
                        }
                        a77Var2.J5(kmaVar2.x, true);
                        arrayList7.add(a77Var2);
                    }
                    kmaVar2.w = messages_messages.count;
                    if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                        kmaVar2.s = arrayList7.size() >= messages_messages.count;
                    } else if (messages_messages instanceof TLRPC.TL_messages_messages) {
                        kmaVar2.s = true;
                    }
                    kmaVar2.G(false);
                    kmaVar2.r = false;
                    kmaVar2.E = -1;
                    return;
                }
                return;
            case 11:
                gra graVar = (gra) this.c;
                int i25 = this.b;
                fc2 fc2Var = (fc2) this.d;
                graVar.Z0 = false;
                if (!graVar.W0 && graVar.X0) {
                    graVar.x(true);
                    return;
                }
                graVar.n0 = graVar.g1[0];
                graVar.g();
                yq3.q(i25).v(fc2Var);
                graVar.D();
                graVar.s();
                return;
            case 12:
                rxa rxaVar = (rxa) this.c;
                int i26 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
                int[] iArr = rxaVar.W;
                nxa nxaVar = rxaVar.f;
                lxa lxaVar = rxaVar.h;
                if (starGift != null) {
                    pxa pxaVar = new pxa(rxaVar.getContext());
                    pxaVar.a(starGift, false);
                    pxaVar.setRotation(180.0f);
                    lxaVar.f(i26, pxaVar);
                    pxaVar.setScaleX(0.5f);
                    pxaVar.setScaleY(0.5f);
                    pxaVar.setAlpha(0.0f);
                    ViewPropertyAnimator duration = pxaVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(520L);
                    v43 v43Var = v43.h;
                    ViewPropertyAnimator interpolator = duration.setInterpolator(v43Var);
                    interpolator.setUpdateListener(new opa(rxaVar, b2));
                    interpolator.start();
                    lxaVar.a[i26].setVisibility(8);
                    nxaVar.setVisibility(0);
                    nxaVar.setAlpha(0.0f);
                    nxaVar.animate().alpha(0.5f).setDuration(820L).setInterpolator(v43Var).start();
                    return;
                }
                FrameLayout frameLayout = new FrameLayout(rxaVar.getContext());
                s59 s59Var = new s59(rxaVar.getContext());
                s59Var.f(R.raw.gift_broken, 32, 32, null);
                frameLayout.addView(s59Var, rwe.e(32, 32, 17));
                s59Var.setScaleX(0.5f);
                s59Var.setScaleY(0.5f);
                s59Var.setAlpha(0.0f);
                s59Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                rxaVar.m0 = s59Var;
                frameLayout.setBackground(new fya(hl.M(12.0f), xrb.p1(0.075f, -1)));
                lxaVar.a[i26].setVisibility(8);
                frameLayout.setRotation(180.0f);
                lxaVar.f(i26, frameLayout);
                rxaVar.G.a(iArr[2], iArr[3]);
                qxa qxaVar = rxaVar.b;
                int[] iArr2 = rxaVar.V;
                qxaVar.a(iArr2[2], iArr2[3]);
                nxaVar.a(iArr[3], iArr[2]);
                return;
            case 13:
                ((iva) this.d).a(xd6.a0(null, null, 2131749996, cc.I0(this.b)), (iya) this.c, Boolean.FALSE);
                return;
            case 14:
                e1b e1bVar = (e1b) this.c;
                int i27 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                boolean[] zArr = e1bVar.r;
                ArrayList[] arrayListArr = e1bVar.q;
                int i28 = e1bVar.a;
                e1bVar.t[i27] = false;
                if (tLObject3 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject3;
                    ef7.s1(i28).j4(starsStatus.users, false);
                    ef7.s1(i28).c4(starsStatus.chats, false);
                    arrayListArr[i27].addAll(starsStatus.history);
                    zArr[i27] = !arrayListArr[i27].isEmpty() || zArr[i27];
                    boolean[] zArr2 = e1bVar.u;
                    r15 = (starsStatus.flags & 1) == 0;
                    zArr2[i27] = r15;
                    e1bVar.s[i27] = r15 ? null : starsStatus.next_offset;
                    e1bVar.j0(starsStatus.balance);
                    lq7.f(i28).k(lq7.A3, new Object[0]);
                    return;
                }
                return;
            case 15:
                n01.u((Context) this.c, "https://" + ef7.s1(this.b).N2 + "/nft/" + ((String) this.d));
                return;
            case 16:
                ?? r1 = this.b;
                Integer num = (Integer) this.c;
                f fVar = (f) this.d;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = uh7.a0(r1).b;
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
                                ed4.g(e, true);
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
                    SQLiteDatabase sQLiteDatabase2 = uh7.a0(i29).b;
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
                    ed4.g(e3, true);
                    return;
                }
            case 18:
                d8b d8bVar = (d8b) this.c;
                ik6 ik6Var2 = (ik6) this.d;
                int i30 = this.b;
                e eVar3 = d8bVar.U2.F1;
                if (eVar3 instanceof cv1) {
                    cv1 cv1Var2 = (cv1) eVar3;
                    cv1Var2.h6();
                    undoView2 = cv1Var2.N3;
                } else if (eVar3 instanceof ProfileActivity) {
                    undoView2 = ((ProfileActivity) eVar3).M;
                }
                if (undoView2 != null) {
                    if (ik6Var2.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) ik6Var2.n(0)).id, Integer.valueOf(i30), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i30), Integer.valueOf(ik6Var2.m()), null, null);
                        return;
                    }
                }
                return;
            case 19:
                TLObject tLObject4 = (TLObject) this.c;
                int i31 = this.b;
                jp2 jp2Var = (jp2) this.d;
                if (tLObject4 instanceof TL_stories.TL_albums) {
                    ArrayList<TL_stories.TL_storyAlbum> arrayList8 = ((TL_stories.TL_albums) tLObject4).albums;
                    int size5 = arrayList8.size();
                    while (i7 < size5) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList8.get(i7);
                        i7++;
                        TL_stories.TL_storyAlbum tL_storyAlbum2 = tL_storyAlbum;
                        if (tL_storyAlbum2.album_id == i31) {
                            jp2Var.a(tL_storyAlbum2);
                            return;
                        }
                    }
                }
                jp2Var.a(null);
                return;
            case 20:
                hl.d3(new oc4(this.b, ((uh7) this.c).k0(new ArrayList((HashSet) this.d))));
                return;
            case 21:
                agb agbVar = (agb) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i32 = this.b;
                jgb jgbVar = agbVar.d;
                zfb zfbVar = jgbVar.o0;
                int i33 = jgbVar.h;
                zfbVar.B0 = arrayList9;
                zfbVar.z0 = i33;
                zfbVar.setAdapter(null);
                zfbVar.setAdapter(zfbVar.A0);
                zfbVar.setCurrentItem(i32);
                zfbVar.D0 = true;
                return;
            case 22:
                xib xibVar = (xib) this.c;
                String str2 = (String) this.d;
                int i34 = this.b;
                ArrayList arrayList10 = new ArrayList(1);
                mu6 mu6Var = new mu6();
                mu6Var.a = str2;
                mu6Var.b = null;
                arrayList10.add(mu6Var);
                qu6.d0(xibVar.a).Q(arrayList10, 15, false, false, new lja((byte) 7, i34, (Serializable) arrayList10, (Object) xibVar, (Object) str2));
                return;
            case 23:
                aob aobVar = (aob) this.c;
                uh7 uh7Var = (uh7) this.d;
                int i35 = this.b;
                ArrayList arrayList11 = new ArrayList();
                ik6 ik6Var3 = new ik6();
                ik6 ik6Var4 = new ik6();
                try {
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase3 = uh7Var.b;
                    Locale locale = Locale.US;
                    SQLiteCursor queryFinalized = sQLiteDatabase3.queryFinalized("SELECT DISTINCT uid FROM media_v4 WHERE uid != 0 AND mid > 0 AND type = 4", new Object[0]);
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (!ig3.B(longValue)) {
                            arrayList11.add(Long.valueOf(longValue));
                            if (ig3.D(longValue)) {
                                arrayList12.add(Long.valueOf(longValue));
                            } else {
                                arrayList13.add(Long.valueOf(-longValue));
                            }
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList12.isEmpty()) {
                        ArrayList arrayList14 = new ArrayList();
                        uh7Var.m0(arrayList12, arrayList14, false);
                        int size6 = arrayList14.size();
                        int i36 = 0;
                        while (i36 < size6) {
                            Object obj2 = arrayList14.get(i36);
                            i36++;
                            TLRPC.User user3 = (TLRPC.User) obj2;
                            ik6Var3.k(user3.id, user3);
                        }
                    }
                    if (!arrayList13.isEmpty()) {
                        ArrayList arrayList15 = new ArrayList();
                        uh7Var.R(TextUtils.join(",", arrayList13), arrayList15);
                        int size7 = arrayList15.size();
                        while (i7 < size7) {
                            Object obj3 = arrayList15.get(i7);
                            i7++;
                            TLRPC.Chat chat3 = (TLRPC.Chat) obj3;
                            ik6Var4.k(chat3.id, chat3);
                        }
                    }
                } catch (Exception e4) {
                    ed4.g(e4, true);
                }
                hl.d3(new u97((Object) aobVar, i35, (Object) arrayList11, (Object) ik6Var3, (Object) ik6Var4, (byte) 29));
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
                        hl.d3(new lja((byte) 9, d0Var.d, (Serializable) new ArrayList(), (Object) d0Var, (Object) new ArrayList()));
                        return;
                    }
                    String S0 = xd6.D0().S0(lowerCase, true, false);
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
                        String c = w4f.c(((xsb) arrayList18.get(0)).e);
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
                    hl.d3(new lja((byte) 9, i37, (Serializable) arrayList17, (Object) d0Var, (Object) arrayList16));
                    return;
                } catch (Exception e5) {
                    ed4.g(e5, true);
                    return;
                }
            case 25:
                hl.d3(new lja(this.c, this.d, this.b, (Object) ekb.c(hl.p, R.raw.default_pattern, hl.M(120.0f), hl.M(140.0f), -16777216, 1), (byte) 10));
                return;
            case 26:
                ((awb) this.c).b((short[]) this.d, this.b);
                return;
            case 27:
                ixb ixbVar = (ixb) this.c;
                il1 il1Var = (il1) this.d;
                int i41 = this.b;
                cv1 cv1Var3 = il1Var.b;
                int i42 = cv1.Ed;
                cv1Var3.Sa(i41);
                if (i41 != 1 && i41 != 13) {
                    r15 = false;
                }
                ixbVar.b(r15);
                return;
            case 28:
                a77 a77Var3 = (a77) this.c;
                zb2 zb2Var = (zb2) this.d;
                int i43 = this.b;
                HashMap hashMap = s6c.Q;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(s6c.v(a77Var3)));
                }
                if (zb2Var != null) {
                    zb2Var.Y(3);
                }
                lq7.f(i43).k(lq7.A1, a77Var3);
                lq7.f(i43).k(lq7.E1, new Object[0]);
                return;
            default:
                ifc ifcVar = (ifc) this.c;
                String str5 = (String) this.d;
                int i44 = this.b;
                ifcVar.c.remove(str5);
                ConnectionsManager.getInstance(ifcVar.a).cancelRequest(i44, true);
                return;
        }
    }

    public /* synthetic */ o69(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ o69(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
