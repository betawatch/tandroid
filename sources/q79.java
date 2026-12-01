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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0988  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x09d7  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0a1a  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0a25  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0a4b  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0a62  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0a57  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0a1c  */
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
                s79 s79Var = (s79) this.c;
                int i8 = this.b;
                TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) this.d;
                int i9 = s79Var.f;
                TextView textView = s79Var.b;
                a87 a87Var = s79Var.s;
                ImageView imageView = s79Var.d;
                ne0 ne0Var = s79Var.e;
                ArrayList arrayList = s79Var.r;
                ArrayList arrayList2 = s79Var.n;
                if (arrayList2.isEmpty() || arrayList2.size() < i8) {
                    G = ve6.G(i8, "ReactionsCount", new Object[0]);
                } else {
                    G = String.format(ve6.J0(i8, "Reacted"), i8 == arrayList2.size() ? String.valueOf(i8) : i8 + "/" + arrayList2.size());
                }
                if (s79Var.getMeasuredWidth() > 0) {
                    s79Var.w = s79Var.getMeasuredWidth();
                }
                textView.setText(G);
                TLRPC.TL_messageReactions tL_messageReactions = a87Var.k.reactions;
                if (tL_messageReactions != null && tL_messageReactions.results.size() == 1 && !tL_messages_messageReactionsList.reactions.isEmpty()) {
                    ArrayList arrayList3 = ov6.d0(i9).h;
                    int size4 = arrayList3.size();
                    int i10 = 0;
                    while (i10 < size4) {
                        Object obj = arrayList3.get(i10);
                        i10++;
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction.reaction.equals(tL_messages_messageReactionsList.reactions.get(0).reaction)) {
                            ne0Var.o(jq5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", null, tL_availableReaction);
                            ne0Var.setVisibility(0);
                            ne0Var.setAlpha(0.0f);
                            ne0Var.animate().alpha(1.0f).start();
                            imageView.setVisibility(8);
                            ArrayList<TLRPC.User> arrayList4 = tL_messages_messageReactionsList.users;
                            size = arrayList4.size();
                            i = 0;
                            while (i < size) {
                                TLRPC.User user = arrayList4.get(i);
                                i++;
                                TLRPC.User user2 = user;
                                TLRPC.Peer peer = a87Var.k.from_id;
                                if (peer == null || user2.id == peer.user_id) {
                                    i6 = i9;
                                } else {
                                    int i11 = i7;
                                    while (true) {
                                        if (i11 < arrayList.size()) {
                                            i6 = i9;
                                            if (((r79) arrayList.get(i11)).b != user2.id) {
                                                i11++;
                                                i9 = i6;
                                            }
                                        } else {
                                            i6 = i9;
                                            arrayList.add(new r79(0, user2));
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
                                TLRPC.Peer peer2 = a87Var.k.from_id;
                                if (peer2 != null && chat2.id != peer2.user_id) {
                                    while (true) {
                                        if (i5 < arrayList.size()) {
                                            i5 = ((r79) arrayList.get(i5)).b != (-chat2.id) ? i5 + 1 : 0;
                                        } else {
                                            arrayList.add(new r79(0, chat2));
                                        }
                                    }
                                }
                            }
                            sm4 sm4Var = s79Var.a;
                            tc0 tc0Var = s79Var.c;
                            s79Var.setEnabled(arrayList.size() <= 0);
                            i3 = 0;
                            while (i3 < 3) {
                                if (i3 < arrayList.size()) {
                                    i4 = i12;
                                    tc0Var.b(i3, i4, ((r79) arrayList.get(i3)).a);
                                } else {
                                    i4 = i12;
                                    tc0Var.b(i3, i4, null);
                                }
                                i3++;
                                i12 = i4;
                            }
                            size3 = arrayList.size();
                            if (size3 != 1) {
                                M = gl.M(24.0f);
                            } else {
                                if (size3 != 2) {
                                    f = 0.0f;
                                    if (ve6.a0) {
                                        f = gl.M(12.0f);
                                    }
                                    tc0Var.setTranslationX(f);
                                    tc0Var.a(false);
                                    textView.animate().alpha(1.0f).setDuration(220L).start();
                                    tc0Var.animate().alpha(1.0f).setDuration(220L).start();
                                    sm4Var.animate().alpha(0.0f).setDuration(220L).setListener(new fh4(sm4Var)).start();
                                    return;
                                }
                                M = gl.M(12.0f);
                            }
                            f = M;
                            if (ve6.a0) {
                            }
                            tc0Var.setTranslationX(f);
                            tc0Var.a(false);
                            textView.animate().alpha(1.0f).setDuration(220L).start();
                            tc0Var.animate().alpha(1.0f).setDuration(220L).start();
                            sm4Var.animate().alpha(0.0f).setDuration(220L).setListener(new fh4(sm4Var)).start();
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
                sm4 sm4Var2 = s79Var.a;
                tc0 tc0Var2 = s79Var.c;
                s79Var.setEnabled(arrayList.size() <= 0);
                i3 = 0;
                while (i3 < 3) {
                }
                size3 = arrayList.size();
                if (size3 != 1) {
                }
                f = M;
                if (ve6.a0) {
                }
                tc0Var2.setTranslationX(f);
                tc0Var2.a(false);
                textView.animate().alpha(1.0f).setDuration(220L).start();
                tc0Var2.animate().alpha(1.0f).setDuration(220L).start();
                sm4Var2.animate().alpha(0.0f).setDuration(220L).setListener(new fh4(sm4Var2)).start();
                return;
            case 1:
                e eVar = (e) this.c;
                int i13 = this.b;
                iq9 iq9Var = (iq9) this.d;
                p31.b0(eVar).c(ve6.M0(2131754481, null)).j();
                fg7.s1(i13).n0(false);
                gl.d3(iq9Var);
                return;
            case 2:
                Runnable runnable = (Runnable) this.c;
                p31 p31Var = (p31) this.d;
                int i14 = this.b;
                runnable.run();
                p31Var.c(ve6.M0(2131754481, null)).j();
                fg7.s1(i14).n0(false);
                return;
            case 3:
                qq9 qq9Var = (qq9) this.c;
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.d;
                int i15 = this.b;
                tq9 m = qq9Var.getGrid().m(pagetablecell);
                if (m != null) {
                    wk9 wk9Var = m.a;
                    wk9Var.O();
                    wk9Var.setSelection(Math.max(0, Math.min(i15, wk9Var.length())));
                    return;
                }
                return;
            case 4:
                q2a q2aVar = (q2a) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                int i16 = this.b;
                message.send_state = 0;
                nr7 notificationCenter = q2aVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(message.id);
                Integer valueOf2 = Integer.valueOf(message.id);
                Long valueOf3 = Long.valueOf(message.dialog_id);
                Integer valueOf4 = Integer.valueOf(i16);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message, valueOf3, 0L, valueOf4, bool);
                q2aVar.getNotificationCenter().k(22, Integer.valueOf(message.id), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i16), bool);
                q2aVar.getSendMessagesHelper().c0(message.id);
                q2aVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 5:
                fja fjaVar = (fja) this.c;
                int i17 = this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                dja djaVar = fjaVar.e;
                ija ijaVar = fjaVar.L;
                if (i17 == fjaVar.r) {
                    fjaVar.b();
                    fjaVar.J = false;
                    fjaVar.w = i17;
                    if (fjaVar.s != i17) {
                        djaVar.b();
                    }
                    iia iiaVar = ijaVar.w1;
                    fja fjaVar2 = ijaVar.D1;
                    if (iiaVar.getAdapter() != fjaVar2) {
                        ijaVar.C0();
                        fjaVar2.f();
                    }
                    for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                        TLObject tLObject = ((xia) arrayList6.get(i18)).b;
                        if (tLObject instanceof TLRPC.User) {
                            fg7.s1(ijaVar.a).i4((TLRPC.User) tLObject, true, false);
                        } else if (tLObject instanceof TLRPC.Chat) {
                            fg7.s1(ijaVar.a).a4((TLRPC.Chat) tLObject, true);
                        }
                    }
                    Object[] objArr = !fjaVar.d.isEmpty() && arrayList6.isEmpty();
                    if (fjaVar.d.isEmpty()) {
                        arrayList6.isEmpty();
                    }
                    if (objArr != false) {
                        ijaVar.C0();
                    }
                    fjaVar.d = arrayList6;
                    djaVar.f(arrayList6, null);
                    int i19 = fjaVar.K;
                    if (fjaVar.b() != 0 || djaVar.e() || fjaVar.J) {
                        ijaVar.o2.b(i19);
                    } else {
                        ijaVar.H1.e(false, true);
                    }
                    fjaVar.f();
                    ijaVar.y0(true);
                    return;
                }
                return;
            case 6:
                eoa eoaVar = (eoa) this.c;
                eoaVar.L(this.b, (tb9) this.d, false);
                eoaVar.N1 = null;
                return;
            case 7:
                ((eoa) this.c).A0(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 8:
                e eVar2 = (e) this.c;
                gl6 gl6Var = (gl6) this.d;
                int i20 = this.b;
                if (eVar2 instanceof ov1) {
                    ov1 ov1Var = (ov1) eVar2;
                    ov1Var.h6();
                    undoView = ov1Var.N3;
                } else if (eVar2 instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar2).M;
                }
                if (undoView != null) {
                    if (gl6Var.m() == 1) {
                        undoView.m(((TLRPC.Dialog) gl6Var.n(0)).id, Integer.valueOf(i20), 53);
                        return;
                    } else {
                        undoView.k(0L, 53, Integer.valueOf(i20), Integer.valueOf(gl6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 9:
                qna qnaVar = (qna) this.c;
                int i21 = this.b;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) this.d;
                if (i21 == qnaVar.F) {
                    qnaVar.E = ConnectionsManager.getInstance(qnaVar.d).sendRequest(tL_messages_search, new w22(qnaVar, i21, b));
                    return;
                }
                return;
            case 10:
                qna qnaVar2 = (qna) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i22 = this.b;
                ArrayList arrayList7 = qnaVar2.h;
                int i23 = qnaVar2.d;
                if ((tLObject2 instanceof TLRPC.messages_Messages) && i22 == qnaVar2.F) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                    fg7.s1(i23).j4(messages_messages.users, false);
                    fg7.s1(i23).c4(messages_messages.chats, false);
                    vi7.a0(i23).n1(messages_messages.users, messages_messages.chats, true, true);
                    for (int i24 = 0; i24 < messages_messages.messages.size(); i24++) {
                        a87 a87Var2 = new a87(i23, messages_messages.messages.get(i24), false, true);
                        if (a87Var2.z2()) {
                            a87Var2.S2 = true;
                        }
                        a87Var2.J5(qnaVar2.x, true);
                        arrayList7.add(a87Var2);
                    }
                    qnaVar2.w = messages_messages.count;
                    if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                        qnaVar2.s = arrayList7.size() >= messages_messages.count;
                    } else if (messages_messages instanceof TLRPC.TL_messages_messages) {
                        qnaVar2.s = true;
                    }
                    qnaVar2.G(false);
                    qnaVar2.r = false;
                    qnaVar2.E = -1;
                    return;
                }
                return;
            case 11:
                ksa ksaVar = (ksa) this.c;
                int i25 = this.b;
                yc2 yc2Var = (yc2) this.d;
                ksaVar.Z0 = false;
                if (!ksaVar.W0 && ksaVar.X0) {
                    ksaVar.x(true);
                    return;
                }
                ksaVar.n0 = ksaVar.g1[0];
                ksaVar.g();
                tr3.q(i25).v(yc2Var);
                ksaVar.D();
                ksaVar.s();
                return;
            case 12:
                vya vyaVar = (vya) this.c;
                int i26 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
                int[] iArr = vyaVar.W;
                rya ryaVar = vyaVar.f;
                pya pyaVar = vyaVar.h;
                if (starGift != null) {
                    tya tyaVar = new tya(vyaVar.getContext());
                    tyaVar.a(starGift, false);
                    tyaVar.setRotation(180.0f);
                    pyaVar.f(i26, tyaVar);
                    tyaVar.setScaleX(0.5f);
                    tyaVar.setScaleY(0.5f);
                    tyaVar.setAlpha(0.0f);
                    ViewPropertyAnimator duration = tyaVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(520L);
                    q53 q53Var = q53.h;
                    ViewPropertyAnimator interpolator = duration.setInterpolator(q53Var);
                    interpolator.setUpdateListener(new mia(vyaVar, b2));
                    interpolator.start();
                    pyaVar.a[i26].setVisibility(8);
                    ryaVar.setVisibility(0);
                    ryaVar.setAlpha(0.0f);
                    ryaVar.animate().alpha(0.5f).setDuration(820L).setInterpolator(q53Var).start();
                    return;
                }
                FrameLayout frameLayout = new FrameLayout(vyaVar.getContext());
                u69 u69Var = new u69(vyaVar.getContext());
                u69Var.f(R.raw.gift_broken, 32, 32, null);
                frameLayout.addView(u69Var, uxe.e(32, 32, 17));
                u69Var.setScaleX(0.5f);
                u69Var.setScaleY(0.5f);
                u69Var.setAlpha(0.0f);
                u69Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                vyaVar.m0 = u69Var;
                frameLayout.setBackground(new jza(gl.M(12.0f), ctb.p1(0.075f, -1)));
                pyaVar.a[i26].setVisibility(8);
                frameLayout.setRotation(180.0f);
                pyaVar.f(i26, frameLayout);
                vyaVar.G.a(iArr[2], iArr[3]);
                uya uyaVar = vyaVar.b;
                int[] iArr2 = vyaVar.V;
                uyaVar.a(iArr2[2], iArr2[3]);
                ryaVar.a(iArr[3], iArr[2]);
                return;
            case 13:
                ((mwa) this.d).a(ve6.a0(null, null, 2131749996, bc.I0(this.b)), (mza) this.c, Boolean.FALSE);
                return;
            case 14:
                i2b i2bVar = (i2b) this.c;
                int i27 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                boolean[] zArr = i2bVar.r;
                ArrayList[] arrayListArr = i2bVar.q;
                int i28 = i2bVar.a;
                i2bVar.t[i27] = false;
                if (tLObject3 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject3;
                    fg7.s1(i28).j4(starsStatus.users, false);
                    fg7.s1(i28).c4(starsStatus.chats, false);
                    arrayListArr[i27].addAll(starsStatus.history);
                    zArr[i27] = !arrayListArr[i27].isEmpty() || zArr[i27];
                    boolean[] zArr2 = i2bVar.u;
                    r3 = (starsStatus.flags & 1) == 0;
                    zArr2[i27] = r3;
                    i2bVar.s[i27] = r3 ? null : starsStatus.next_offset;
                    i2bVar.j0(starsStatus.balance);
                    nr7.f(i28).k(nr7.A3, new Object[0]);
                    return;
                }
                return;
            case 15:
                y01.u((Context) this.c, "https://" + fg7.s1(this.b).N2 + "/nft/" + ((String) this.d));
                return;
            case 16:
                ?? r1 = this.b;
                Integer num = (Integer) this.c;
                f fVar = (f) this.d;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = vi7.a0(r1).b;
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
                                ae4.g(e, true);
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
                    SQLiteDatabase sQLiteDatabase2 = vi7.a0(i29).b;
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
                    ae4.g(e3, true);
                    return;
                }
            case 18:
                h9b h9bVar = (h9b) this.c;
                gl6 gl6Var2 = (gl6) this.d;
                int i30 = this.b;
                e eVar3 = h9bVar.Q2.B1;
                if (eVar3 instanceof ov1) {
                    ov1 ov1Var2 = (ov1) eVar3;
                    ov1Var2.h6();
                    undoView2 = ov1Var2.N3;
                } else if (eVar3 instanceof ProfileActivity) {
                    undoView2 = ((ProfileActivity) eVar3).M;
                }
                if (undoView2 != null) {
                    if (gl6Var2.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) gl6Var2.n(0)).id, Integer.valueOf(i30), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i30), Integer.valueOf(gl6Var2.m()), null, null);
                        return;
                    }
                }
                return;
            case 19:
                TLObject tLObject4 = (TLObject) this.c;
                int i31 = this.b;
                cq2 cq2Var = (cq2) this.d;
                if (tLObject4 instanceof TL_stories.TL_albums) {
                    ArrayList<TL_stories.TL_storyAlbum> arrayList8 = ((TL_stories.TL_albums) tLObject4).albums;
                    int size5 = arrayList8.size();
                    while (i7 < size5) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList8.get(i7);
                        i7++;
                        TL_stories.TL_storyAlbum tL_storyAlbum2 = tL_storyAlbum;
                        if (tL_storyAlbum2.album_id == i31) {
                            cq2Var.a(tL_storyAlbum2);
                            return;
                        }
                    }
                }
                cq2Var.a(null);
                return;
            case 20:
                gl.d3(new kd4(this.b, ((vi7) this.c).k0(new ArrayList((HashSet) this.d))));
                return;
            case 21:
                ehb ehbVar = (ehb) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i32 = this.b;
                nhb nhbVar = ehbVar.d;
                dhb dhbVar = nhbVar.o0;
                int i33 = nhbVar.h;
                dhbVar.B0 = arrayList9;
                dhbVar.z0 = i33;
                dhbVar.setAdapter(null);
                dhbVar.setAdapter(dhbVar.A0);
                dhbVar.setCurrentItem(i32);
                dhbVar.D0 = true;
                return;
            case 22:
                ckb ckbVar = (ckb) this.c;
                String str2 = (String) this.d;
                int i34 = this.b;
                ArrayList arrayList10 = new ArrayList(1);
                kv6 kv6Var = new kv6();
                kv6Var.a = str2;
                kv6Var.b = null;
                arrayList10.add(kv6Var);
                ov6.d0(ckbVar.a).Q(arrayList10, 15, false, false, new qka((byte) 7, i34, (Serializable) arrayList10, (Object) ckbVar, (Object) str2));
                return;
            case 23:
                gpb gpbVar = (gpb) this.c;
                vi7 vi7Var = (vi7) this.d;
                int i35 = this.b;
                ArrayList arrayList11 = new ArrayList();
                gl6 gl6Var3 = new gl6();
                gl6 gl6Var4 = new gl6();
                try {
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase3 = vi7Var.b;
                    Locale locale = Locale.US;
                    SQLiteCursor queryFinalized = sQLiteDatabase3.queryFinalized("SELECT DISTINCT uid FROM media_v4 WHERE uid != 0 AND mid > 0 AND type = 4", new Object[0]);
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (!bh3.B(longValue)) {
                            arrayList11.add(Long.valueOf(longValue));
                            if (bh3.D(longValue)) {
                                arrayList12.add(Long.valueOf(longValue));
                            } else {
                                arrayList13.add(Long.valueOf(-longValue));
                            }
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList12.isEmpty()) {
                        ArrayList arrayList14 = new ArrayList();
                        vi7Var.m0(arrayList12, arrayList14, false);
                        int size6 = arrayList14.size();
                        int i36 = 0;
                        while (i36 < size6) {
                            Object obj2 = arrayList14.get(i36);
                            i36++;
                            TLRPC.User user3 = (TLRPC.User) obj2;
                            gl6Var3.k(user3.id, user3);
                        }
                    }
                    if (!arrayList13.isEmpty()) {
                        ArrayList arrayList15 = new ArrayList();
                        vi7Var.R(TextUtils.join(",", arrayList13), arrayList15);
                        int size7 = arrayList15.size();
                        while (i7 < size7) {
                            Object obj3 = arrayList15.get(i7);
                            i7++;
                            TLRPC.Chat chat3 = (TLRPC.Chat) obj3;
                            gl6Var4.k(chat3.id, chat3);
                        }
                    }
                } catch (Exception e4) {
                    ae4.g(e4, true);
                }
                gl.d3(new va7((Object) gpbVar, i35, (Object) arrayList11, (Object) gl6Var3, (Object) gl6Var4, (byte) 29));
                return;
            case 24:
                d0 d0Var = (d0) this.c;
                String str3 = (String) this.d;
                int i37 = this.b;
                c0 c0Var = d0Var.r.n1;
                try {
                    String lowerCase = str3.trim().toLowerCase();
                    if (lowerCase.length() == 0) {
                        d0Var.d = -1;
                        gl.d3(new qka((byte) 9, d0Var.d, (Serializable) new ArrayList(), (Object) d0Var, (Object) new ArrayList()));
                        return;
                    }
                    String S0 = ve6.D0().S0(lowerCase, true, false);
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
                        String c = z5f.c(((cub) arrayList18.get(0)).e);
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
                    gl.d3(new qka((byte) 9, i37, (Serializable) arrayList17, (Object) d0Var, (Object) arrayList16));
                    return;
                } catch (Exception e5) {
                    ae4.g(e5, true);
                    return;
                }
            case 25:
                gl.d3(new qka(this.c, this.d, this.b, (Object) jlb.c(gl.p, R.raw.default_pattern, gl.M(120.0f), gl.M(140.0f), -16777216, 1), (byte) 10));
                return;
            case 26:
                ((fxb) this.c).b((short[]) this.d, this.b);
                return;
            case 27:
                oyb oybVar = (oyb) this.c;
                ul1 ul1Var = (ul1) this.d;
                int i41 = this.b;
                ov1 ov1Var3 = ul1Var.b;
                int i42 = ov1.Ed;
                ov1Var3.Sa(i41);
                if (i41 != 1 && i41 != 13) {
                    r3 = false;
                }
                oybVar.b(r3);
                return;
            case 28:
                a87 a87Var3 = (a87) this.c;
                sc2 sc2Var = (sc2) this.d;
                int i43 = this.b;
                HashMap hashMap = x7c.Q;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(x7c.v(a87Var3)));
                }
                if (sc2Var != null) {
                    sc2Var.Y(3);
                }
                nr7.f(i43).k(nr7.A1, a87Var3);
                nr7.f(i43).k(nr7.E1, new Object[0]);
                return;
            default:
                ngc ngcVar = (ngc) this.c;
                String str5 = (String) this.d;
                int i44 = this.b;
                ngcVar.c.remove(str5);
                ConnectionsManager.getInstance(ngcVar.a).cancelRequest(i44, true);
                return;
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
