// default package

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pp1 implements md, bc9, pz4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ as7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ pp1(Object obj, KeyEvent.Callback callback, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = (as7) obj;
        this.d = callback;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    @Override // pz4
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        q0b q0bVar = (q0b) this.c;
        qz4 qz4Var = (qz4) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        wj wjVar = (wj) this.f;
        q0bVar.getClass();
        if (qz4Var.B1) {
            return;
        }
        q0bVar.b2.setLoading(true);
        qz4Var.A0(true);
        c3b u = c3b.u(q0bVar.a, wjVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new hxa(q0bVar, qz4Var, wjVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    @Override // bc9
    public final boolean f0(View view) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x0355  */
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(final float f, final float f2, int i, View view) {
        boolean z;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        long j;
        final uoa uoaVar = (uoa) this.c;
        vla vlaVar = (vla) this.d;
        final Context context = (Context) this.e;
        stb stbVar = (stb) this.f;
        fna fnaVar = uoaVar.T;
        eoa eoaVar = uoaVar.U;
        goa goaVar = uoaVar.V;
        gna gnaVar = uoaVar.d0;
        e eVar = uoaVar.y1;
        int i2 = vlaVar.F;
        if (i2 == 7) {
            if (view instanceof vgc) {
                int intValue = !gnaVar.e.isEmpty() ? ((Integer) gnaVar.e.get(i)).intValue() : i;
                TLRPC.ChatParticipant chatParticipant = gnaVar.d.participants.participants.get(intValue);
                if (intValue < 0 || intValue >= gnaVar.d.participants.participants.size()) {
                    return;
                }
                uoaVar.O0(chatParticipant, false, view);
                return;
            }
            sc9 adapter = vlaVar.h.getAdapter();
            mna mnaVar = uoaVar.m0;
            if (adapter == mnaVar) {
                TLObject E = mnaVar.E(i);
                if (E instanceof TLRPC.ChannelParticipant) {
                    j = t87.B1(((TLRPC.ChannelParticipant) E).peer);
                } else if (!(E instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    j = ((TLRPC.ChatParticipant) E).user_id;
                }
                if (j == 0 || j == eVar.getUserConfig().e()) {
                    return;
                }
                eVar.presentFragment(new ProfileActivity(ny6.k(j, "user_id"), null));
                return;
            }
            return;
        }
        if (i2 == 6) {
            if (view instanceof in6) {
                Bundle bundle = new Bundle();
                bundle.putLongArray("result", new long[]{uoaVar.S.F()});
                sg5 sg5Var = new sg5(bundle);
                sg5Var.Z = new dma(uoaVar);
                eVar.presentFragment(sg5Var);
                return;
            }
            if (view instanceof l09) {
                TLRPC.Chat chat = ((l09) view).getChat();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", chat.id);
                if (eVar.getMessagesController().C(bundle2, eVar, null, null)) {
                    if (!chat.forum) {
                        eVar.presentFragment(new bw1(bundle2));
                        return;
                    } else {
                        HashSet hashSet = r5c.s1;
                        eVar.presentFragment(r5c.F0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle2));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 1 && (view instanceof oka)) {
            uoaVar.M0(i, view, ((oka) view).getMessage(), vlaVar.F);
            return;
        }
        if (i2 == 3 && (view instanceof rka)) {
            uoaVar.M0(i, view, ((rka) view).getMessage(), vlaVar.F);
            return;
        }
        if ((i2 == 2 || i2 == 4) && (view instanceof kka)) {
            uoaVar.M0(i, view, ((kka) view).getMessage(), vlaVar.F);
            return;
        }
        if (i2 == 5 && (view instanceof sy2)) {
            uoaVar.M0(i, view, (t87) ((sy2) view).getParentObject(), vlaVar.F);
            return;
        }
        if (i2 == 0 && (view instanceof yoa)) {
            final yoa yoaVar = (yoa) view;
            t87 messageObject = yoaVar.getMessageObject();
            if (messageObject != null && messageObject.o4()) {
                if (eVar != null) {
                    final int currentAccount = eVar.getCurrentAccount();
                    final zg7 s1 = zg7.s1(currentAccount);
                    final pd pdVar = new pd(3, null, context);
                    pdVar.q(200L);
                    s1.R0(new qic() { // from class: ila
                        @Override // qic
                        public final void a(Object obj) {
                            uoa uoaVar2 = uoa.this;
                            pd pdVar2 = pdVar;
                            final zg7 zg7Var = s1;
                            final Context context2 = context;
                            final yoa yoaVar2 = yoaVar;
                            final float f3 = f;
                            final float f4 = f2;
                            final int i3 = currentAccount;
                            final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                            pdVar2.b(200L);
                            final boolean z2 = zg7Var.l4.l.f && !TextUtils.isEmpty(zg7Var.l4.Y2.f);
                            boolean z3 = (contentsettings == null || !contentsettings.sensitive_can_change) && z2;
                            final boolean[] zArr = new boolean[1];
                            FrameLayout frameLayout = new FrameLayout(context2);
                            if (z2) {
                                zArr[0] = true;
                            } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                                e eVar2 = uoaVar2.y1;
                                ii2 ii2Var = new ii2(1, eVar2 == null ? null : eVar2.getResourceProvider(), context2);
                                ii2Var.setBackground(xtb.L0(false));
                                ii2Var.e(pf6.M0(2131748225, null), "", zArr[0], false, false);
                                ii2Var.setPadding(pf6.a0 ? ol.M(16.0f) : ol.M(8.0f), 0, pf6.a0 ? ol.M(8.0f) : ol.M(16.0f), 0);
                                frameLayout.addView(ii2Var, tye.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                ii2Var.setOnClickListener(new ke(zArr, (byte) 14));
                            }
                            e eVar3 = uoaVar2.y1;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar3 == null ? null : eVar3.getResourceProvider(), context2);
                            alertDialog$Builder.a.S = pf6.M0(2131748216, null);
                            alertDialog$Builder.a.U = pf6.M0(z3 ? 2131748218 : 2131748219, null);
                            alertDialog$Builder.n(frameLayout);
                            alertDialog$Builder.a.H = (byte) 9;
                            alertDialog$Builder.g(pf6.M0(z3 ? 2131748217 : 2131752562, null), null);
                            if (!z3) {
                                alertDialog$Builder.j(pf6.M0(2131748224, null), new md() { // from class: lla
                                    @Override // md
                                    public final void n(pd pdVar3, int i4) {
                                        TL_account.contentSettings contentsettings2;
                                        xx5 xx5Var = new xx5(yoa.this, f3, f4, (byte) 1);
                                        if (!zArr[0]) {
                                            xx5Var.a(Boolean.FALSE);
                                            return;
                                        }
                                        if (!z2 && ((contentsettings2 = contentsettings) == null || !contentsettings2.sensitive_can_change)) {
                                            xx5Var.a(Boolean.TRUE);
                                            return;
                                        }
                                        e S = LaunchActivity.S();
                                        ThemeActivity.H0(i3, S == null ? null : S.getResourceProvider(), new pw9(zg7Var, xx5Var, (byte) 6), context2);
                                    }
                                });
                            }
                            e eVar4 = uoaVar2.y1;
                            if (eVar4 == null || eVar4.getContext() == null) {
                                alertDialog$Builder.o();
                            } else {
                                uoaVar2.y1.showDialog(alertDialog$Builder.a);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            t87 t87Var = yoaVar.n;
            if (t87Var != null && t87Var.t2() && yoaVar.j0 == 0.0f && !yoaVar.n.P0) {
                yoaVar.n(f, f2);
                return;
            } else {
                if (messageObject != null) {
                    uoaVar.M0(i, view, messageObject, vlaVar.F);
                    return;
                }
                return;
            }
        }
        if (uoa.j0(i2) && (view instanceof yoa)) {
            t87 messageObject2 = ((yoa) view).getMessageObject();
            if (messageObject2 != null) {
                uoaVar.M0(i, view, messageObject2, vlaVar.F);
                return;
            }
            return;
        }
        int i3 = vlaVar.F;
        if (i3 == 10) {
            if (((view instanceof l09) || f2 < ol.M(60.0f)) && i >= 0 && i < fnaVar.d.size()) {
                Bundle bundle3 = new Bundle();
                TLObject tLObject = (TLObject) fnaVar.d.get(i);
                if (tLObject instanceof TLRPC.Chat) {
                    bundle3.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                } else if (!(tLObject instanceof TLRPC.User)) {
                    return;
                } else {
                    bundle3.putLong("user_id", ((TLRPC.User) tLObject).id);
                }
                eVar.presentFragment(new bw1(bundle3));
                return;
            }
            return;
        }
        if (i3 != 11) {
            if (i3 == 15 && (view instanceof ld2)) {
                ld2 ld2Var = (ld2) view;
                t87 messageObject3 = ld2Var.getMessageObject();
                vlaVar.h.G0();
                int currentAccount2 = eVar.getCurrentAccount();
                zg7 messagesController = eVar.getMessagesController();
                long j2 = this.b;
                TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
                cy5 I = cy5.I(vlaVar, stbVar, ld2Var);
                I.n0 = true;
                I.Y(messageObject3.O3() ? 5 : 3);
                I.b(R.drawable.msg_message, pf6.M0(2131754873, null), new zt6((Object) uoaVar, j2, (Object) messageObject3, (byte) 25), false);
                if (messageObject3.D == 17) {
                    TLRPC.MessageMedia n1 = t87.n1(messageObject3.k);
                    if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                        z = ((TLRPC.TL_messageMediaPoll) n1).poll.closed;
                        if (!z) {
                            if (messageObject3.C()) {
                                I.b(R.drawable.msg_unvote, pf6.M0(2131743465, null), new jla(uoaVar, stbVar, currentAccount2, messageObject3), false);
                            }
                            if (!t87.l3(messageObject3.k) && ((messageObject3.N3() && (!ne2.T(M0) || M0.megagroup)) || (ne2.T(M0) && !M0.megagroup && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_messages))))) {
                                I.b(R.drawable.msg_pollstop, pf6.M0(messageObject3.b4() ? 2131744469 : 2131744474, null), new jla(uoaVar, stbVar, messageObject3, currentAccount2), false);
                            }
                        }
                        I.c0();
                        return;
                    }
                }
                z = false;
                if (!z) {
                }
                I.c0();
                return;
            }
            return;
        }
        if (vlaVar.h.getAdapter() != goaVar) {
            if (uoaVar.F1) {
                if (eoaVar.w.E == 0) {
                    eoaVar.E(view);
                    return;
                }
                return;
            }
            Bundle bundle4 = new Bundle();
            if (i < 0 || i >= eoaVar.f.size()) {
                return;
            }
            wy9 wy9Var = (wy9) eoaVar.f.get(i);
            bundle4.putLong("user_id", eVar.getUserConfig().e());
            bundle4.putInt("chatMode", 3);
            bw1 bw1Var = new bw1(bundle4);
            bw1Var.s4 = wy9Var.a;
            eVar.presentFragment(bw1Var);
            return;
        }
        if (i >= 0) {
            ArrayList arrayList = goaVar.e;
            ArrayList arrayList2 = goaVar.f;
            int size = arrayList.size();
            ArrayList arrayList3 = goaVar.e;
            if (i < size) {
                wy9 wy9Var2 = (wy9) arrayList3.get(i);
                Bundle bundle5 = new Bundle();
                bundle5.putLong("user_id", eVar.getUserConfig().e());
                bundle5.putInt("chatMode", 3);
                bw1 bw1Var2 = new bw1(bundle5);
                bw1Var2.s4 = wy9Var2.a;
                eVar.presentFragment(bw1Var2);
                return;
            }
            int size2 = i - arrayList3.size();
            if (size2 < arrayList2.size()) {
                t87 t87Var2 = (t87) arrayList2.get(size2);
                Bundle bundle6 = new Bundle();
                bundle6.putLong("user_id", eVar.getUserConfig().e());
                bundle6.putInt("message_id", t87Var2.e1());
                ema emaVar = new ema(uoaVar, bundle6, size2);
                emaVar.e8 = t87Var2.e1();
                eVar.presentFragment(emaVar);
            }
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        as7 as7Var = this.c;
        switch (b) {
            case 0:
                ((bw1) as7Var).F9((TLRPC.TL_game) obj3, (t87) obj2, (String) obj, this.b);
                break;
            case 1:
            default:
                j7c j7cVar = (j7c) as7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                rc rcVar = (rc) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 >= size) {
                        j7cVar.l0.addAll(hashSet);
                        j7cVar.n();
                        b41.b0(j7cVar.s).U(pf6.J0(hashSet.size(), "TopicsDeleted"), false, new j69((Object) j7cVar, (Object) hashSet, (Object) arrayList, j, (byte) 17), new ieb(j7cVar, arrayList, rcVar)).j();
                        pdVar.dismiss();
                        break;
                    } else {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            j7cVar.k(0L, false);
                        }
                    }
                }
            case 2:
                ((q0b) as7Var).e1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], pdVar.g(i, true, true), (k05) obj);
                break;
        }
    }

    public /* synthetic */ pp1(q0b q0bVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, k05 k05Var) {
        this.a = (byte) 2;
        this.c = q0bVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = k05Var;
    }

    public /* synthetic */ pp1(j7c j7cVar, ArrayList arrayList, long j, HashSet hashSet, rc rcVar) {
        this.a = (byte) 4;
        this.c = j7cVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = rcVar;
    }

    public /* synthetic */ pp1(bw1 bw1Var, TLRPC.TL_game tL_game, t87 t87Var, String str, long j) {
        this.a = (byte) 0;
        this.c = bw1Var;
        this.d = tL_game;
        this.e = t87Var;
        this.f = str;
        this.b = j;
    }

    @Override // bc9
    public final void J(View view, float f, float f2) {
    }
}
