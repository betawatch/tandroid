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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i59 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ i59(int i, Object obj, Object obj2, byte b) {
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
                k59 k59Var = (k59) this.c;
                int i8 = this.b;
                TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) this.d;
                int i9 = k59Var.f;
                TextView textView = k59Var.b;
                y57 y57Var = k59Var.s;
                ImageView imageView = k59Var.d;
                de0 de0Var = k59Var.e;
                ArrayList arrayList = k59Var.r;
                ArrayList arrayList2 = k59Var.n;
                if (arrayList2.isEmpty() || arrayList2.size() < i8) {
                    G = sc6.G(i8, "ReactionsCount", new Object[0]);
                } else {
                    G = String.format(sc6.J0(i8, "Reacted"), i8 == arrayList2.size() ? String.valueOf(i8) : i8 + "/" + arrayList2.size());
                }
                if (k59Var.getMeasuredWidth() > 0) {
                    k59Var.w = k59Var.getMeasuredWidth();
                }
                textView.setText(G);
                TLRPC.TL_messageReactions tL_messageReactions = y57Var.k.reactions;
                if (tL_messageReactions != null && tL_messageReactions.results.size() == 1 && !tL_messages_messageReactionsList.reactions.isEmpty()) {
                    ArrayList arrayList3 = ot6.d0(i9).h;
                    int size4 = arrayList3.size();
                    int i10 = 0;
                    while (i10 < size4) {
                        Object obj = arrayList3.get(i10);
                        i10++;
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction.reaction.equals(tL_messages_messageReactionsList.reactions.get(0).reaction)) {
                            de0Var.o(io5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", null, tL_availableReaction);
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
                                TLRPC.Peer peer = y57Var.k.from_id;
                                if (peer != null) {
                                    i6 = i11;
                                    if (user2.id != peer.user_id) {
                                        int i12 = i7;
                                        while (true) {
                                            if (i12 < arrayList.size()) {
                                                i5 = size;
                                                if (((j59) arrayList.get(i12)).b != user2.id) {
                                                    i12++;
                                                    size = i5;
                                                }
                                            } else {
                                                i5 = size;
                                                arrayList.add(new j59(0, user2));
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
                                TLRPC.Peer peer2 = y57Var.k.from_id;
                                if (peer2 != null && chat2.id != peer2.user_id) {
                                    while (true) {
                                        if (i4 < arrayList.size()) {
                                            i4 = ((j59) arrayList.get(i4)).b != (-chat2.id) ? i4 + 1 : 0;
                                        } else {
                                            arrayList.add(new j59(0, chat2));
                                        }
                                    }
                                }
                            }
                            pl4 pl4Var = k59Var.a;
                            jc0 jc0Var = k59Var.c;
                            k59Var.setEnabled(arrayList.size() <= 0);
                            for (i3 = 0; i3 < 3; i3++) {
                                if (i3 < arrayList.size()) {
                                    jc0Var.b(i3, i9, ((j59) arrayList.get(i3)).a);
                                } else {
                                    jc0Var.b(i3, i9, null);
                                }
                            }
                            size3 = arrayList.size();
                            if (size3 != 1) {
                                M = gl.M(24.0f);
                            } else {
                                if (size3 != 2) {
                                    f = 0.0f;
                                    if (sc6.a0) {
                                        f = gl.M(12.0f);
                                    }
                                    jc0Var.setTranslationX(f);
                                    jc0Var.a(false);
                                    textView.animate().alpha(1.0f).setDuration(220L).start();
                                    jc0Var.animate().alpha(1.0f).setDuration(220L).start();
                                    pl4Var.animate().alpha(0.0f).setDuration(220L).setListener(new dg4(pl4Var)).start();
                                    return;
                                }
                                M = gl.M(12.0f);
                            }
                            f = M;
                            if (sc6.a0) {
                            }
                            jc0Var.setTranslationX(f);
                            jc0Var.a(false);
                            textView.animate().alpha(1.0f).setDuration(220L).start();
                            jc0Var.animate().alpha(1.0f).setDuration(220L).start();
                            pl4Var.animate().alpha(0.0f).setDuration(220L).setListener(new dg4(pl4Var)).start();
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
                pl4 pl4Var2 = k59Var.a;
                jc0 jc0Var2 = k59Var.c;
                k59Var.setEnabled(arrayList.size() <= 0);
                while (i3 < 3) {
                }
                size3 = arrayList.size();
                if (size3 != 1) {
                }
                f = M;
                if (sc6.a0) {
                }
                jc0Var2.setTranslationX(f);
                jc0Var2.a(false);
                textView.animate().alpha(1.0f).setDuration(220L).start();
                jc0Var2.animate().alpha(1.0f).setDuration(220L).start();
                pl4Var2.animate().alpha(0.0f).setDuration(220L).setListener(new dg4(pl4Var2)).start();
                return;
            case 1:
                e eVar = (e) this.c;
                int i13 = this.b;
                ep9 ep9Var = (ep9) this.d;
                e31.b0(eVar).c(sc6.M0(2131754481, null)).j();
                ce7.s1(i13).n0(false);
                gl.d3(ep9Var);
                return;
            case 2:
                xn1 xn1Var = (xn1) this.c;
                e31 e31Var = (e31) this.d;
                int i14 = this.b;
                xn1Var.run();
                e31Var.c(sc6.M0(2131754481, null)).j();
                ce7.s1(i14).n0(false);
                return;
            case 3:
                fo9 fo9Var = (fo9) this.c;
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.d;
                int i15 = this.b;
                io9 m = fo9Var.getGrid().m(pagetablecell);
                if (m != null) {
                    mi9 mi9Var = m.a;
                    mi9Var.O();
                    mi9Var.setSelection(Math.max(0, Math.min(i15, mi9Var.length())));
                    return;
                }
                return;
            case 4:
                h0a h0aVar = (h0a) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                int i16 = this.b;
                message.send_state = 0;
                ep7 notificationCenter = h0aVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(message.id);
                Integer valueOf2 = Integer.valueOf(message.id);
                Long valueOf3 = Long.valueOf(message.dialog_id);
                Integer valueOf4 = Integer.valueOf(i16);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message, valueOf3, 0L, valueOf4, bool);
                h0aVar.getNotificationCenter().k(22, Integer.valueOf(message.id), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i16), bool);
                h0aVar.getSendMessagesHelper().c0(message.id);
                h0aVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 5:
                uga ugaVar = (uga) this.c;
                int i17 = this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                sga sgaVar = ugaVar.e;
                xga xgaVar = ugaVar.L;
                if (i17 == ugaVar.r) {
                    ugaVar.b();
                    ugaVar.J = false;
                    ugaVar.w = i17;
                    if (ugaVar.s != i17) {
                        sgaVar.b();
                    }
                    yfa yfaVar = xgaVar.A1;
                    uga ugaVar2 = xgaVar.H1;
                    if (yfaVar.getAdapter() != ugaVar2) {
                        xgaVar.I0();
                        ugaVar2.f();
                    }
                    for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                        TLObject tLObject = ((mga) arrayList6.get(i18)).b;
                        if (tLObject instanceof TLRPC.User) {
                            ce7.s1(xgaVar.a).i4((TLRPC.User) tLObject, true, false);
                        } else if (tLObject instanceof TLRPC.Chat) {
                            ce7.s1(xgaVar.a).a4((TLRPC.Chat) tLObject, true);
                        }
                    }
                    Object[] objArr = !ugaVar.d.isEmpty() && arrayList6.isEmpty();
                    if (ugaVar.d.isEmpty()) {
                        arrayList6.isEmpty();
                    }
                    if (objArr != false) {
                        xgaVar.I0();
                    }
                    ugaVar.d = arrayList6;
                    sgaVar.f(arrayList6, null);
                    int i19 = ugaVar.K;
                    if (ugaVar.b() != 0 || sgaVar.e() || ugaVar.J) {
                        xgaVar.s2.b(i19);
                    } else {
                        xgaVar.L1.e(false, true);
                    }
                    ugaVar.f();
                    xgaVar.E0(true);
                    return;
                }
                return;
            case 6:
                sla slaVar = (sla) this.c;
                slaVar.L(this.b, (l99) this.d, false);
                slaVar.N1 = null;
                return;
            case 7:
                ((sla) this.c).A0(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 8:
                e eVar2 = (e) this.c;
                ej6 ej6Var = (ej6) this.d;
                int i20 = this.b;
                if (eVar2 instanceof cv1) {
                    cv1 cv1Var = (cv1) eVar2;
                    cv1Var.h6();
                    undoView = cv1Var.N3;
                } else if (eVar2 instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar2).M;
                }
                if (undoView != null) {
                    if (ej6Var.m() == 1) {
                        undoView.m(((TLRPC.Dialog) ej6Var.n(0)).id, Integer.valueOf(i20), 53);
                        return;
                    } else {
                        undoView.k(0L, 53, Integer.valueOf(i20), Integer.valueOf(ej6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 9:
                ela elaVar = (ela) this.c;
                int i21 = this.b;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) this.d;
                if (i21 == elaVar.F) {
                    elaVar.E = ConnectionsManager.getInstance(elaVar.d).sendRequest(tL_messages_search, new g22(elaVar, i21, b));
                    return;
                }
                return;
            case 10:
                ela elaVar2 = (ela) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i22 = this.b;
                ArrayList arrayList7 = elaVar2.h;
                int i23 = elaVar2.d;
                if ((tLObject2 instanceof TLRPC.messages_Messages) && i22 == elaVar2.F) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                    ce7.s1(i23).j4(messages_messages.users, false);
                    ce7.s1(i23).c4(messages_messages.chats, false);
                    rg7.a0(i23).n1(messages_messages.users, messages_messages.chats, true, true);
                    for (int i24 = 0; i24 < messages_messages.messages.size(); i24++) {
                        y57 y57Var2 = new y57(i23, messages_messages.messages.get(i24), false, true);
                        if (y57Var2.z2()) {
                            y57Var2.S2 = true;
                        }
                        y57Var2.J5(elaVar2.x, true);
                        arrayList7.add(y57Var2);
                    }
                    elaVar2.w = messages_messages.count;
                    if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                        elaVar2.s = arrayList7.size() >= messages_messages.count;
                    } else if (messages_messages instanceof TLRPC.TL_messages_messages) {
                        elaVar2.s = true;
                    }
                    elaVar2.G(false);
                    elaVar2.r = false;
                    elaVar2.E = -1;
                    return;
                }
                return;
            case 11:
                ypa ypaVar = (ypa) this.c;
                int i25 = this.b;
                ec2 ec2Var = (ec2) this.d;
                ypaVar.Z0 = false;
                if (!ypaVar.W0 && ypaVar.X0) {
                    ypaVar.x(true);
                    return;
                }
                ypaVar.n0 = ypaVar.g1[0];
                ypaVar.g();
                vq3.q(i25).v(ec2Var);
                ypaVar.D();
                ypaVar.s();
                return;
            case 12:
                jwa jwaVar = (jwa) this.c;
                int i26 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
                int[] iArr = jwaVar.W;
                fwa fwaVar = jwaVar.f;
                dwa dwaVar = jwaVar.h;
                if (starGift != null) {
                    hwa hwaVar = new hwa(jwaVar.getContext());
                    hwaVar.a(starGift, false);
                    hwaVar.setRotation(180.0f);
                    dwaVar.f(i26, hwaVar);
                    hwaVar.setScaleX(0.5f);
                    hwaVar.setScaleY(0.5f);
                    hwaVar.setAlpha(0.0f);
                    ViewPropertyAnimator duration = hwaVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(520L);
                    t43 t43Var = t43.h;
                    ViewPropertyAnimator interpolator = duration.setInterpolator(t43Var);
                    interpolator.setUpdateListener(new hoa(jwaVar, b2));
                    interpolator.start();
                    dwaVar.a[i26].setVisibility(8);
                    fwaVar.setVisibility(0);
                    fwaVar.setAlpha(0.0f);
                    fwaVar.animate().alpha(0.5f).setDuration(820L).setInterpolator(t43Var).start();
                    return;
                }
                FrameLayout frameLayout = new FrameLayout(jwaVar.getContext());
                m49 m49Var = new m49(jwaVar.getContext());
                m49Var.f(R.raw.gift_broken, 32, 32, null);
                frameLayout.addView(m49Var, que.e(32, 32, 17));
                m49Var.setScaleX(0.5f);
                m49Var.setScaleY(0.5f);
                m49Var.setAlpha(0.0f);
                m49Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                jwaVar.m0 = m49Var;
                frameLayout.setBackground(new xwa(gl.M(12.0f), pqb.p1(0.075f, -1)));
                dwaVar.a[i26].setVisibility(8);
                frameLayout.setRotation(180.0f);
                dwaVar.f(i26, frameLayout);
                jwaVar.G.a(iArr[2], iArr[3]);
                iwa iwaVar = jwaVar.b;
                int[] iArr2 = jwaVar.V;
                iwaVar.a(iArr2[2], iArr2[3]);
                fwaVar.a(iArr[3], iArr[2]);
                return;
            case 13:
                ((aua) this.d).a(sc6.a0(null, null, 2131749996, bc.I0(this.b)), (axa) this.c, Boolean.FALSE);
                return;
            case 14:
                wza wzaVar = (wza) this.c;
                int i27 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                boolean[] zArr = wzaVar.r;
                ArrayList[] arrayListArr = wzaVar.q;
                int i28 = wzaVar.a;
                wzaVar.t[i27] = false;
                if (tLObject3 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject3;
                    ce7.s1(i28).j4(starsStatus.users, false);
                    ce7.s1(i28).c4(starsStatus.chats, false);
                    arrayListArr[i27].addAll(starsStatus.history);
                    zArr[i27] = !arrayListArr[i27].isEmpty() || zArr[i27];
                    boolean[] zArr2 = wzaVar.u;
                    r15 = (starsStatus.flags & 1) == 0;
                    zArr2[i27] = r15;
                    wzaVar.s[i27] = r15 ? null : starsStatus.next_offset;
                    wzaVar.j0(starsStatus.balance);
                    ep7.f(i28).k(ep7.B3, new Object[0]);
                    return;
                }
                return;
            case 15:
                n01.u((Context) this.c, "https://" + ce7.s1(this.b).N2 + "/nft/" + ((String) this.d));
                return;
            case 16:
                ?? r1 = this.b;
                Integer num = (Integer) this.c;
                f fVar = (f) this.d;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = rg7.a0(r1).b;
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
                                yc4.g(e, true);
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
                    SQLiteDatabase sQLiteDatabase2 = rg7.a0(i29).b;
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
                    yc4.g(e3, true);
                    return;
                }
            case 18:
                w6b w6bVar = (w6b) this.c;
                ej6 ej6Var2 = (ej6) this.d;
                int i30 = this.b;
                e eVar3 = w6bVar.U2.F1;
                if (eVar3 instanceof cv1) {
                    cv1 cv1Var2 = (cv1) eVar3;
                    cv1Var2.h6();
                    undoView2 = cv1Var2.N3;
                } else if (eVar3 instanceof ProfileActivity) {
                    undoView2 = ((ProfileActivity) eVar3).M;
                }
                if (undoView2 != null) {
                    if (ej6Var2.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) ej6Var2.n(0)).id, Integer.valueOf(i30), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i30), Integer.valueOf(ej6Var2.m()), null, null);
                        return;
                    }
                }
                return;
            case 19:
                TLObject tLObject4 = (TLObject) this.c;
                int i31 = this.b;
                ip2 ip2Var = (ip2) this.d;
                if (tLObject4 instanceof TL_stories.TL_albums) {
                    ArrayList<TL_stories.TL_storyAlbum> arrayList8 = ((TL_stories.TL_albums) tLObject4).albums;
                    int size5 = arrayList8.size();
                    while (i7 < size5) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList8.get(i7);
                        i7++;
                        TL_stories.TL_storyAlbum tL_storyAlbum2 = tL_storyAlbum;
                        if (tL_storyAlbum2.album_id == i31) {
                            ip2Var.a(tL_storyAlbum2);
                            return;
                        }
                    }
                }
                ip2Var.a(null);
                return;
            case 20:
                gl.d3(new ic4(this.b, ((rg7) this.c).k0(new ArrayList((HashSet) this.d))));
                return;
            case 21:
                teb tebVar = (teb) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i32 = this.b;
                cfb cfbVar = tebVar.d;
                seb sebVar = cfbVar.o0;
                int i33 = cfbVar.h;
                sebVar.B0 = arrayList9;
                sebVar.z0 = i33;
                sebVar.setAdapter(null);
                sebVar.setAdapter(sebVar.A0);
                sebVar.setCurrentItem(i32);
                sebVar.D0 = true;
                return;
            case 22:
                qhb qhbVar = (qhb) this.c;
                String str2 = (String) this.d;
                int i34 = this.b;
                ArrayList arrayList10 = new ArrayList(1);
                kt6 kt6Var = new kt6();
                kt6Var.a = str2;
                kt6Var.b = null;
                arrayList10.add(kt6Var);
                ot6.d0(qhbVar.a).Q(arrayList10, 15, false, false, new fia((byte) 7, i34, (Serializable) arrayList10, (Object) qhbVar, (Object) str2));
                return;
            case 23:
                smb smbVar = (smb) this.c;
                rg7 rg7Var = (rg7) this.d;
                int i35 = this.b;
                ArrayList arrayList11 = new ArrayList();
                ej6 ej6Var3 = new ej6();
                ej6 ej6Var4 = new ej6();
                try {
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase3 = rg7Var.b;
                    Locale locale = Locale.US;
                    SQLiteCursor queryFinalized = sQLiteDatabase3.queryFinalized("SELECT DISTINCT uid FROM media_v4 WHERE uid != 0 AND mid > 0 AND type = 4", new Object[0]);
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (!fg3.B(longValue)) {
                            arrayList11.add(Long.valueOf(longValue));
                            if (fg3.D(longValue)) {
                                arrayList12.add(Long.valueOf(longValue));
                            } else {
                                arrayList13.add(Long.valueOf(-longValue));
                            }
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList12.isEmpty()) {
                        ArrayList arrayList14 = new ArrayList();
                        rg7Var.m0(arrayList12, arrayList14, false);
                        int size6 = arrayList14.size();
                        int i36 = 0;
                        while (i36 < size6) {
                            Object obj2 = arrayList14.get(i36);
                            i36++;
                            TLRPC.User user3 = (TLRPC.User) obj2;
                            ej6Var3.k(user3.id, user3);
                        }
                    }
                    if (!arrayList13.isEmpty()) {
                        ArrayList arrayList15 = new ArrayList();
                        rg7Var.R(TextUtils.join(",", arrayList13), arrayList15);
                        int size7 = arrayList15.size();
                        while (i7 < size7) {
                            Object obj3 = arrayList15.get(i7);
                            i7++;
                            TLRPC.Chat chat3 = (TLRPC.Chat) obj3;
                            ej6Var4.k(chat3.id, chat3);
                        }
                    }
                } catch (Exception e4) {
                    yc4.g(e4, true);
                }
                gl.d3(new s87((Object) smbVar, i35, (Object) arrayList11, (Object) ej6Var3, (Object) ej6Var4, (byte) 28));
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
                        gl.d3(new fia((byte) 9, d0Var.d, (Serializable) new ArrayList(), (Object) d0Var, (Object) new ArrayList()));
                        return;
                    }
                    String S0 = sc6.D0().S0(lowerCase, true, false);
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
                        String c = b3f.c(((prb) arrayList18.get(0)).e);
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
                    gl.d3(new fia((byte) 9, i37, (Serializable) arrayList17, (Object) d0Var, (Object) arrayList16));
                    return;
                } catch (Exception e5) {
                    yc4.g(e5, true);
                    return;
                }
            case 25:
                gl.d3(new fia(this.c, this.d, this.b, (Object) xib.c(gl.p, R.raw.default_pattern, gl.M(120.0f), gl.M(140.0f), -16777216, 1), (byte) 10));
                return;
            case 26:
                ((tub) this.c).b((short[]) this.d, this.b);
                return;
            case 27:
                bwb bwbVar = (bwb) this.c;
                il1 il1Var = (il1) this.d;
                int i41 = this.b;
                cv1 cv1Var3 = il1Var.b;
                int i42 = cv1.Bd;
                cv1Var3.Ta(i41);
                if (i41 != 1 && i41 != 13) {
                    r15 = false;
                }
                bwbVar.b(r15);
                return;
            case 28:
                y57 y57Var3 = (y57) this.c;
                yb2 yb2Var = (yb2) this.d;
                int i43 = this.b;
                HashMap hashMap = l5c.Q;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(l5c.s(y57Var3)));
                }
                if (yb2Var != null) {
                    yb2Var.Y(3);
                }
                ep7.f(i43).k(ep7.A1, y57Var3);
                ep7.f(i43).k(ep7.E1, new Object[0]);
                return;
            default:
                bec becVar = (bec) this.c;
                String str5 = (String) this.d;
                int i44 = this.b;
                becVar.c.remove(str5);
                ConnectionsManager.getInstance(becVar.a).cancelRequest(i44, true);
                return;
        }
    }

    public /* synthetic */ i59(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ i59(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
