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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ q49(int i, Object obj, Object obj2, byte b) {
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
                u49.p((e) this.c, this.b + 1, (r49) this.d);
                return;
            case 1:
                l89 l89Var = (l89) this.c;
                int i8 = this.b;
                TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) this.d;
                int i9 = l89Var.f;
                TextView textView = l89Var.b;
                t87 t87Var = l89Var.s;
                ImageView imageView = l89Var.d;
                af0 af0Var = l89Var.e;
                ArrayList arrayList = l89Var.r;
                ArrayList arrayList2 = l89Var.n;
                if (arrayList2.isEmpty() || arrayList2.size() < i8) {
                    G = pf6.G(i8, "ReactionsCount", new Object[0]);
                } else {
                    G = String.format(pf6.J0(i8, "Reacted"), i8 == arrayList2.size() ? String.valueOf(i8) : i8 + "/" + arrayList2.size());
                }
                if (l89Var.getMeasuredWidth() > 0) {
                    l89Var.w = l89Var.getMeasuredWidth();
                }
                textView.setText(G);
                TLRPC.TL_messageReactions tL_messageReactions = t87Var.k.reactions;
                if (tL_messageReactions != null && tL_messageReactions.results.size() == 1 && !tL_messages_messageReactionsList.reactions.isEmpty()) {
                    ArrayList arrayList3 = hw6.d0(i9).h;
                    int size4 = arrayList3.size();
                    int i10 = 0;
                    while (i10 < size4) {
                        Object obj = arrayList3.get(i10);
                        i10++;
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction.reaction.equals(tL_messages_messageReactionsList.reactions.get(0).reaction)) {
                            af0Var.o(dr5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", null, tL_availableReaction);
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
                                TLRPC.Peer peer = t87Var.k.from_id;
                                if (peer == null || user2.id == peer.user_id) {
                                    i6 = i9;
                                } else {
                                    int i11 = i7;
                                    while (true) {
                                        if (i11 < arrayList.size()) {
                                            i6 = i9;
                                            if (((k89) arrayList.get(i11)).b != user2.id) {
                                                i11++;
                                                i9 = i6;
                                            }
                                        } else {
                                            i6 = i9;
                                            arrayList.add(new k89(0, user2));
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
                                TLRPC.Peer peer2 = t87Var.k.from_id;
                                if (peer2 != null && chat2.id != peer2.user_id) {
                                    while (true) {
                                        if (i5 < arrayList.size()) {
                                            i5 = ((k89) arrayList.get(i5)).b != (-chat2.id) ? i5 + 1 : 0;
                                        } else {
                                            arrayList.add(new k89(0, chat2));
                                        }
                                    }
                                }
                            }
                            ln4 ln4Var = l89Var.a;
                            gd0 gd0Var = l89Var.c;
                            l89Var.setEnabled(arrayList.size() <= 0);
                            i3 = 0;
                            while (i3 < 3) {
                                if (i3 < arrayList.size()) {
                                    i4 = i12;
                                    gd0Var.b(i3, i4, ((k89) arrayList.get(i3)).a);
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
                                    if (pf6.a0) {
                                        f = ol.M(12.0f);
                                    }
                                    gd0Var.setTranslationX(f);
                                    gd0Var.a(false);
                                    textView.animate().alpha(1.0f).setDuration(220L).start();
                                    gd0Var.animate().alpha(1.0f).setDuration(220L).start();
                                    ln4Var.animate().alpha(0.0f).setDuration(220L).setListener(new ai4(ln4Var)).start();
                                    return;
                                }
                                M = ol.M(12.0f);
                            }
                            f = M;
                            if (pf6.a0) {
                            }
                            gd0Var.setTranslationX(f);
                            gd0Var.a(false);
                            textView.animate().alpha(1.0f).setDuration(220L).start();
                            gd0Var.animate().alpha(1.0f).setDuration(220L).start();
                            ln4Var.animate().alpha(0.0f).setDuration(220L).setListener(new ai4(ln4Var)).start();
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
                ln4 ln4Var2 = l89Var.a;
                gd0 gd0Var2 = l89Var.c;
                l89Var.setEnabled(arrayList.size() <= 0);
                i3 = 0;
                while (i3 < 3) {
                }
                size3 = arrayList.size();
                if (size3 != 1) {
                }
                f = M;
                if (pf6.a0) {
                }
                gd0Var2.setTranslationX(f);
                gd0Var2.a(false);
                textView.animate().alpha(1.0f).setDuration(220L).start();
                gd0Var2.animate().alpha(1.0f).setDuration(220L).start();
                ln4Var2.animate().alpha(0.0f).setDuration(220L).setListener(new ai4(ln4Var2)).start();
                return;
            case 2:
                e eVar = (e) this.c;
                int i13 = this.b;
                ap9 ap9Var = (ap9) this.d;
                b41.b0(eVar).c(pf6.M0(2131754481, null)).j();
                zg7.s1(i13).n0(false);
                ol.d3(ap9Var);
                return;
            case 3:
                Runnable runnable = (Runnable) this.c;
                b41 b41Var = (b41) this.d;
                int i14 = this.b;
                runnable.run();
                b41Var.c(pf6.M0(2131754481, null)).j();
                zg7.s1(i14).n0(false);
                return;
            case 4:
                hr9 hr9Var = (hr9) this.c;
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.d;
                int i15 = this.b;
                kr9 m = hr9Var.getGrid().m(pagetablecell);
                if (m != null) {
                    nl9 nl9Var = m.a;
                    nl9Var.P();
                    nl9Var.setSelection(Math.max(0, Math.min(i15, nl9Var.length())));
                    return;
                }
                return;
            case 5:
                h3a h3aVar = (h3a) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                int i16 = this.b;
                message.send_state = 0;
                es7 notificationCenter = h3aVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(message.id);
                Integer valueOf2 = Integer.valueOf(message.id);
                Long valueOf3 = Long.valueOf(message.dialog_id);
                Integer valueOf4 = Integer.valueOf(i16);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message, valueOf3, 0L, valueOf4, bool);
                h3aVar.getNotificationCenter().k(22, Integer.valueOf(message.id), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i16), bool);
                h3aVar.getSendMessagesHelper().c0(message.id);
                h3aVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 6:
                wja wjaVar = (wja) this.c;
                int i17 = this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                uja ujaVar = wjaVar.e;
                zja zjaVar = wjaVar.L;
                if (i17 == wjaVar.r) {
                    wjaVar.b();
                    wjaVar.J = false;
                    wjaVar.w = i17;
                    if (wjaVar.s != i17) {
                        ujaVar.b();
                    }
                    zia ziaVar = zjaVar.w1;
                    wja wjaVar2 = zjaVar.D1;
                    if (ziaVar.getAdapter() != wjaVar2) {
                        zjaVar.C0();
                        wjaVar2.f();
                    }
                    for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                        TLObject tLObject = ((oja) arrayList6.get(i18)).b;
                        if (tLObject instanceof TLRPC.User) {
                            zg7.s1(zjaVar.a).h4((TLRPC.User) tLObject, true, false);
                        } else if (tLObject instanceof TLRPC.Chat) {
                            zg7.s1(zjaVar.a).Z3((TLRPC.Chat) tLObject, true);
                        }
                    }
                    Object[] objArr = !wjaVar.d.isEmpty() && arrayList6.isEmpty();
                    if (wjaVar.d.isEmpty()) {
                        arrayList6.isEmpty();
                    }
                    if (objArr != false) {
                        zjaVar.C0();
                    }
                    wjaVar.d = arrayList6;
                    ujaVar.f(arrayList6, null);
                    int i19 = wjaVar.K;
                    if (wjaVar.b() != 0 || ujaVar.e() || wjaVar.J) {
                        zjaVar.o2.b(i19);
                    } else {
                        zjaVar.H1.e(false, true);
                    }
                    wjaVar.f();
                    zjaVar.y0(true);
                    return;
                }
                return;
            case 7:
                uoa uoaVar = (uoa) this.c;
                uoaVar.L(this.b, (mc9) this.d, false);
                uoaVar.N1 = null;
                return;
            case 8:
                ((uoa) this.c).A0(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 9:
                e eVar2 = (e) this.c;
                am6 am6Var = (am6) this.d;
                int i20 = this.b;
                if (eVar2 instanceof bw1) {
                    bw1 bw1Var = (bw1) eVar2;
                    bw1Var.i6();
                    undoView = bw1Var.N3;
                } else if (eVar2 instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar2).M;
                }
                if (undoView != null) {
                    if (am6Var.m() == 1) {
                        undoView.m(((TLRPC.Dialog) am6Var.n(0)).id, Integer.valueOf(i20), 53);
                        return;
                    } else {
                        undoView.k(0L, 53, Integer.valueOf(i20), Integer.valueOf(am6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 10:
                goa goaVar = (goa) this.c;
                int i21 = this.b;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) this.d;
                if (i21 == goaVar.F) {
                    goaVar.E = ConnectionsManager.getInstance(goaVar.d).sendRequest(tL_messages_search, new j32(goaVar, i21, b));
                    return;
                }
                return;
            case 11:
                goa goaVar2 = (goa) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i22 = this.b;
                ArrayList arrayList7 = goaVar2.h;
                int i23 = goaVar2.d;
                if ((tLObject2 instanceof TLRPC.messages_Messages) && i22 == goaVar2.F) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                    zg7.s1(i23).i4(messages_messages.users, false);
                    zg7.s1(i23).b4(messages_messages.chats, false);
                    pj7.a0(i23).n1(messages_messages.users, messages_messages.chats, true, true);
                    for (int i24 = 0; i24 < messages_messages.messages.size(); i24++) {
                        t87 t87Var2 = new t87(i23, messages_messages.messages.get(i24), false, true);
                        if (t87Var2.z2()) {
                            t87Var2.S2 = true;
                        }
                        t87Var2.K5(goaVar2.x, true);
                        arrayList7.add(t87Var2);
                    }
                    goaVar2.w = messages_messages.count;
                    if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                        goaVar2.s = arrayList7.size() >= messages_messages.count;
                    } else if (messages_messages instanceof TLRPC.TL_messages_messages) {
                        goaVar2.s = true;
                    }
                    goaVar2.G(false);
                    goaVar2.r = false;
                    goaVar2.E = -1;
                    return;
                }
                return;
            case 12:
                eta etaVar = (eta) this.c;
                int i25 = this.b;
                ld2 ld2Var = (ld2) this.d;
                etaVar.Z0 = false;
                if (!etaVar.W0 && etaVar.X0) {
                    etaVar.x(true);
                    return;
                }
                etaVar.n0 = etaVar.g1[0];
                etaVar.g();
                ms3.q(i25).v(ld2Var);
                etaVar.D();
                etaVar.s();
                return;
            case 13:
                pza pzaVar = (pza) this.c;
                int i26 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
                int[] iArr = pzaVar.W;
                lza lzaVar = pzaVar.f;
                jza jzaVar = pzaVar.h;
                if (starGift != null) {
                    nza nzaVar = new nza(pzaVar.getContext());
                    nzaVar.a(starGift, false);
                    nzaVar.setRotation(180.0f);
                    jzaVar.f(i26, nzaVar);
                    nzaVar.setScaleX(0.5f);
                    nzaVar.setScaleY(0.5f);
                    nzaVar.setAlpha(0.0f);
                    ViewPropertyAnimator duration = nzaVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(520L);
                    j63 j63Var = j63.h;
                    ViewPropertyAnimator interpolator = duration.setInterpolator(j63Var);
                    interpolator.setUpdateListener(new dja(pzaVar, b2));
                    interpolator.start();
                    jzaVar.a[i26].setVisibility(8);
                    lzaVar.setVisibility(0);
                    lzaVar.setAlpha(0.0f);
                    lzaVar.animate().alpha(0.5f).setDuration(820L).setInterpolator(j63Var).start();
                    return;
                }
                FrameLayout frameLayout = new FrameLayout(pzaVar.getContext());
                o79 o79Var = new o79(pzaVar.getContext());
                o79Var.f(R.raw.gift_broken, 32, 32, null);
                frameLayout.addView(o79Var, tye.e(32, 32, 17));
                o79Var.setScaleX(0.5f);
                o79Var.setScaleY(0.5f);
                o79Var.setAlpha(0.0f);
                o79Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                pzaVar.m0 = o79Var;
                frameLayout.setBackground(new d0b(ol.M(12.0f), xtb.p1(0.075f, -1)));
                jzaVar.a[i26].setVisibility(8);
                frameLayout.setRotation(180.0f);
                jzaVar.f(i26, frameLayout);
                pzaVar.G.a(iArr[2], iArr[3]);
                oza ozaVar = pzaVar.b;
                int[] iArr2 = pzaVar.V;
                ozaVar.a(iArr2[2], iArr2[3]);
                lzaVar.a(iArr[3], iArr[2]);
                return;
            case 14:
                ((gxa) this.d).a(pf6.a0(null, null, 2131749996, cc.J0(this.b)), (g0b) this.c, Boolean.FALSE);
                return;
            case 15:
                c3b c3bVar = (c3b) this.c;
                int i27 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                boolean[] zArr = c3bVar.r;
                ArrayList[] arrayListArr = c3bVar.q;
                int i28 = c3bVar.a;
                c3bVar.t[i27] = false;
                if (tLObject3 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject3;
                    zg7.s1(i28).i4(starsStatus.users, false);
                    zg7.s1(i28).b4(starsStatus.chats, false);
                    arrayListArr[i27].addAll(starsStatus.history);
                    zArr[i27] = !arrayListArr[i27].isEmpty() || zArr[i27];
                    boolean[] zArr2 = c3bVar.u;
                    r3 = (starsStatus.flags & 1) == 0;
                    zArr2[i27] = r3;
                    c3bVar.s[i27] = r3 ? null : starsStatus.next_offset;
                    c3bVar.j0(starsStatus.balance);
                    es7.f(i28).k(es7.A3, new Object[0]);
                    return;
                }
                return;
            case 16:
                k11.u((Context) this.c, "https://" + zg7.s1(this.b).N2 + "/nft/" + ((String) this.d));
                return;
            case 17:
                ?? r1 = this.b;
                Integer num = (Integer) this.c;
                f fVar = (f) this.d;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = pj7.a0(r1).b;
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
                                ve4.g(e, true);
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
                    SQLiteDatabase sQLiteDatabase2 = pj7.a0(i29).b;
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
                    ve4.g(e3, true);
                    return;
                }
            case 19:
                bab babVar = (bab) this.c;
                am6 am6Var2 = (am6) this.d;
                int i30 = this.b;
                e eVar3 = babVar.Q2.B1;
                if (eVar3 instanceof bw1) {
                    bw1 bw1Var2 = (bw1) eVar3;
                    bw1Var2.i6();
                    undoView2 = bw1Var2.N3;
                } else if (eVar3 instanceof ProfileActivity) {
                    undoView2 = ((ProfileActivity) eVar3).M;
                }
                if (undoView2 != null) {
                    if (am6Var2.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) am6Var2.n(0)).id, Integer.valueOf(i30), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i30), Integer.valueOf(am6Var2.m()), null, null);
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
                ol.d3(new fe4(this.b, ((pj7) this.c).k0(new ArrayList((HashSet) this.d))));
                return;
            case 22:
                yhb yhbVar = (yhb) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i32 = this.b;
                hib hibVar = yhbVar.d;
                xhb xhbVar = hibVar.o0;
                int i33 = hibVar.h;
                xhbVar.B0 = arrayList9;
                xhbVar.z0 = i33;
                xhbVar.setAdapter(null);
                xhbVar.setAdapter(xhbVar.A0);
                xhbVar.setCurrentItem(i32);
                xhbVar.D0 = true;
                return;
            case 23:
                wkb wkbVar = (wkb) this.c;
                String str2 = (String) this.d;
                int i34 = this.b;
                ArrayList arrayList10 = new ArrayList(1);
                dw6 dw6Var = new dw6();
                dw6Var.a = str2;
                dw6Var.b = null;
                arrayList10.add(dw6Var);
                hw6.d0(wkbVar.a).Q(arrayList10, 15, false, false, new tka((Object) wkbVar, i34, (Object) str2, (Object) arrayList10, (byte) 8));
                return;
            case 24:
                bqb bqbVar = (bqb) this.c;
                pj7 pj7Var = (pj7) this.d;
                int i35 = this.b;
                ArrayList arrayList11 = new ArrayList();
                am6 am6Var3 = new am6();
                am6 am6Var4 = new am6();
                try {
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase3 = pj7Var.b;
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
                        pj7Var.m0(arrayList12, arrayList14, false);
                        int size6 = arrayList14.size();
                        int i36 = 0;
                        while (i36 < size6) {
                            Object obj2 = arrayList14.get(i36);
                            i36++;
                            TLRPC.User user3 = (TLRPC.User) obj2;
                            am6Var3.k(user3.id, user3);
                        }
                    }
                    if (!arrayList13.isEmpty()) {
                        ArrayList arrayList15 = new ArrayList();
                        pj7Var.R(TextUtils.join(",", arrayList13), arrayList15);
                        int size7 = arrayList15.size();
                        while (i7 < size7) {
                            Object obj3 = arrayList15.get(i7);
                            i7++;
                            TLRPC.Chat chat3 = (TLRPC.Chat) obj3;
                            am6Var4.k(chat3.id, chat3);
                        }
                    }
                } catch (Exception e4) {
                    ve4.g(e4, true);
                }
                ol.d3(new ypb(bqbVar, i35, arrayList11, am6Var3, am6Var4, (byte) 0));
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
                        ol.d3(new tka((Object) d0Var, d0Var.d, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 10));
                        return;
                    }
                    String S0 = pf6.D0().S0(lowerCase, true, false);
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
                        String c = z6f.c(((xub) arrayList18.get(0)).e);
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
                    ol.d3(new tka((Object) d0Var, i37, (Object) arrayList16, (Object) arrayList17, (byte) 10));
                    return;
                } catch (Exception e5) {
                    ve4.g(e5, true);
                    return;
                }
            case 26:
                ol.d3(new tka(this.c, this.d, this.b, (Object) dmb.c(ol.p, R.raw.default_pattern, ol.M(120.0f), ol.M(140.0f), -16777216, 1), (byte) 11));
                return;
            case 27:
                ((ayb) this.c).b((short[]) this.d, this.b);
                return;
            case 28:
                jzb jzbVar = (jzb) this.c;
                hm1 hm1Var = (hm1) this.d;
                int i41 = this.b;
                bw1 bw1Var3 = hm1Var.b;
                int i42 = bw1.Ed;
                bw1Var3.Ta(i41);
                if (i41 != 1 && i41 != 13) {
                    r3 = false;
                }
                jzbVar.b(r3);
                return;
            default:
                t87 t87Var3 = (t87) this.c;
                fd2 fd2Var = (fd2) this.d;
                int i43 = this.b;
                HashMap hashMap = s8c.Q;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(s8c.v(t87Var3)));
                }
                if (fd2Var != null) {
                    fd2Var.Y(3);
                }
                es7.f(i43).k(es7.A1, t87Var3);
                es7.f(i43).k(es7.E1, new Object[0]);
                return;
        }
    }

    public /* synthetic */ q49(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ q49(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
