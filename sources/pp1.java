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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pp1 implements md, ac9, oz4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ zr7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ pp1(Object obj, KeyEvent.Callback callback, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = (zr7) obj;
        this.d = callback;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    @Override // oz4
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        p0b p0bVar = (p0b) this.c;
        pz4 pz4Var = (pz4) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        wj wjVar = (wj) this.f;
        p0bVar.getClass();
        if (pz4Var.B1) {
            return;
        }
        p0bVar.b2.setLoading(true);
        pz4Var.A0(true);
        b3b u = b3b.u(p0bVar.a, wjVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new gxa(p0bVar, pz4Var, wjVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    @Override // ac9
    public final boolean f0(View view) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x0355  */
    @Override // ac9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(final float f, final float f2, int i, View view) {
        boolean z;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        long j;
        final toa toaVar = (toa) this.c;
        ula ulaVar = (ula) this.d;
        final Context context = (Context) this.e;
        rtb rtbVar = (rtb) this.f;
        ena enaVar = toaVar.T;
        doa doaVar = toaVar.U;
        foa foaVar = toaVar.V;
        fna fnaVar = toaVar.d0;
        e eVar = toaVar.y1;
        int i2 = ulaVar.F;
        if (i2 == 7) {
            if (view instanceof ugc) {
                int intValue = !fnaVar.e.isEmpty() ? ((Integer) fnaVar.e.get(i)).intValue() : i;
                TLRPC.ChatParticipant chatParticipant = fnaVar.d.participants.participants.get(intValue);
                if (intValue < 0 || intValue >= fnaVar.d.participants.participants.size()) {
                    return;
                }
                toaVar.O0(chatParticipant, false, view);
                return;
            }
            rc9 adapter = ulaVar.h.getAdapter();
            lna lnaVar = toaVar.m0;
            if (adapter == lnaVar) {
                TLObject E = lnaVar.E(i);
                if (E instanceof TLRPC.ChannelParticipant) {
                    j = s87.B1(((TLRPC.ChannelParticipant) E).peer);
                } else if (!(E instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    j = ((TLRPC.ChatParticipant) E).user_id;
                }
                if (j == 0 || j == eVar.getUserConfig().e()) {
                    return;
                }
                eVar.presentFragment(new ProfileActivity(my6.k(j, "user_id"), null));
                return;
            }
            return;
        }
        if (i2 == 6) {
            if (view instanceof hn6) {
                Bundle bundle = new Bundle();
                bundle.putLongArray("result", new long[]{toaVar.S.F()});
                rg5 rg5Var = new rg5(bundle);
                rg5Var.Z = new cma(toaVar);
                eVar.presentFragment(rg5Var);
                return;
            }
            if (view instanceof k09) {
                TLRPC.Chat chat = ((k09) view).getChat();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", chat.id);
                if (eVar.getMessagesController().C(bundle2, eVar, null, null)) {
                    if (!chat.forum) {
                        eVar.presentFragment(new bw1(bundle2));
                        return;
                    } else {
                        HashSet hashSet = q5c.s1;
                        eVar.presentFragment(q5c.F0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle2));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 1 && (view instanceof nka)) {
            toaVar.M0(i, view, ((nka) view).getMessage(), ulaVar.F);
            return;
        }
        if (i2 == 3 && (view instanceof qka)) {
            toaVar.M0(i, view, ((qka) view).getMessage(), ulaVar.F);
            return;
        }
        if ((i2 == 2 || i2 == 4) && (view instanceof jka)) {
            toaVar.M0(i, view, ((jka) view).getMessage(), ulaVar.F);
            return;
        }
        if (i2 == 5 && (view instanceof sy2)) {
            toaVar.M0(i, view, (s87) ((sy2) view).getParentObject(), ulaVar.F);
            return;
        }
        if (i2 == 0 && (view instanceof xoa)) {
            final xoa xoaVar = (xoa) view;
            s87 messageObject = xoaVar.getMessageObject();
            if (messageObject != null && messageObject.o4()) {
                if (eVar != null) {
                    final int currentAccount = eVar.getCurrentAccount();
                    final yg7 s1 = yg7.s1(currentAccount);
                    final pd pdVar = new pd(3, null, context);
                    pdVar.q(200L);
                    s1.R0(new pic() { // from class: hla
                        @Override // pic
                        public final void a(Object obj) {
                            toa toaVar2 = toa.this;
                            pd pdVar2 = pdVar;
                            final yg7 yg7Var = s1;
                            final Context context2 = context;
                            final xoa xoaVar2 = xoaVar;
                            final float f3 = f;
                            final float f4 = f2;
                            final int i3 = currentAccount;
                            final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                            pdVar2.b(200L);
                            final boolean z2 = yg7Var.l4.l.f && !TextUtils.isEmpty(yg7Var.l4.Z2.f);
                            boolean z3 = (contentsettings == null || !contentsettings.sensitive_can_change) && z2;
                            final boolean[] zArr = new boolean[1];
                            FrameLayout frameLayout = new FrameLayout(context2);
                            if (z2) {
                                zArr[0] = true;
                            } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                                e eVar2 = toaVar2.y1;
                                ii2 ii2Var = new ii2(1, eVar2 == null ? null : eVar2.getResourceProvider(), context2);
                                ii2Var.setBackground(wtb.L0(false));
                                ii2Var.e(of6.M0(2131748225, null), "", zArr[0], false, false);
                                ii2Var.setPadding(of6.a0 ? ol.M(16.0f) : ol.M(8.0f), 0, of6.a0 ? ol.M(8.0f) : ol.M(16.0f), 0);
                                frameLayout.addView(ii2Var, sye.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                ii2Var.setOnClickListener(new ke(zArr, (byte) 14));
                            }
                            e eVar3 = toaVar2.y1;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar3 == null ? null : eVar3.getResourceProvider(), context2);
                            alertDialog$Builder.a.S = of6.M0(2131748216, null);
                            alertDialog$Builder.a.U = of6.M0(z3 ? 2131748218 : 2131748219, null);
                            alertDialog$Builder.n(frameLayout);
                            alertDialog$Builder.a.H = (byte) 9;
                            alertDialog$Builder.g(of6.M0(z3 ? 2131748217 : 2131752562, null), null);
                            if (!z3) {
                                alertDialog$Builder.j(of6.M0(2131748224, null), new md() { // from class: kla
                                    @Override // md
                                    public final void n(pd pdVar3, int i4) {
                                        TL_account.contentSettings contentsettings2;
                                        wx5 wx5Var = new wx5(xoa.this, f3, f4, (byte) 1);
                                        if (!zArr[0]) {
                                            wx5Var.a(Boolean.FALSE);
                                            return;
                                        }
                                        if (!z2 && ((contentsettings2 = contentsettings) == null || !contentsettings2.sensitive_can_change)) {
                                            wx5Var.a(Boolean.TRUE);
                                            return;
                                        }
                                        e S = LaunchActivity.S();
                                        ThemeActivity.H0(i3, S == null ? null : S.getResourceProvider(), new ow9(yg7Var, wx5Var, (byte) 6), context2);
                                    }
                                });
                            }
                            e eVar4 = toaVar2.y1;
                            if (eVar4 == null || eVar4.getContext() == null) {
                                alertDialog$Builder.o();
                            } else {
                                toaVar2.y1.showDialog(alertDialog$Builder.a);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            s87 s87Var = xoaVar.n;
            if (s87Var != null && s87Var.t2() && xoaVar.j0 == 0.0f && !xoaVar.n.P0) {
                xoaVar.n(f, f2);
                return;
            } else {
                if (messageObject != null) {
                    toaVar.M0(i, view, messageObject, ulaVar.F);
                    return;
                }
                return;
            }
        }
        if (toa.j0(i2) && (view instanceof xoa)) {
            s87 messageObject2 = ((xoa) view).getMessageObject();
            if (messageObject2 != null) {
                toaVar.M0(i, view, messageObject2, ulaVar.F);
                return;
            }
            return;
        }
        int i3 = ulaVar.F;
        if (i3 == 10) {
            if (((view instanceof k09) || f2 < ol.M(60.0f)) && i >= 0 && i < enaVar.d.size()) {
                Bundle bundle3 = new Bundle();
                TLObject tLObject = (TLObject) enaVar.d.get(i);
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
                s87 messageObject3 = ld2Var.getMessageObject();
                ulaVar.h.G0();
                int currentAccount2 = eVar.getCurrentAccount();
                yg7 messagesController = eVar.getMessagesController();
                long j2 = this.b;
                TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
                by5 I = by5.I(ulaVar, rtbVar, ld2Var);
                I.n0 = true;
                I.Y(messageObject3.O3() ? 5 : 3);
                I.b(R.drawable.msg_message, of6.M0(2131754873, null), new yt6((Object) toaVar, j2, (Object) messageObject3, (byte) 25), false);
                if (messageObject3.D == 17) {
                    TLRPC.MessageMedia n1 = s87.n1(messageObject3.k);
                    if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                        z = ((TLRPC.TL_messageMediaPoll) n1).poll.closed;
                        if (!z) {
                            if (messageObject3.C()) {
                                I.b(R.drawable.msg_unvote, of6.M0(2131743465, null), new ila(toaVar, rtbVar, currentAccount2, messageObject3), false);
                            }
                            if (!s87.l3(messageObject3.k) && ((messageObject3.N3() && (!ne2.T(M0) || M0.megagroup)) || (ne2.T(M0) && !M0.megagroup && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_messages))))) {
                                I.b(R.drawable.msg_pollstop, of6.M0(messageObject3.b4() ? 2131744469 : 2131744474, null), new ila(toaVar, rtbVar, messageObject3, currentAccount2), false);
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
        if (ulaVar.h.getAdapter() != foaVar) {
            if (toaVar.F1) {
                if (doaVar.w.E == 0) {
                    doaVar.E(view);
                    return;
                }
                return;
            }
            Bundle bundle4 = new Bundle();
            if (i < 0 || i >= doaVar.f.size()) {
                return;
            }
            vy9 vy9Var = (vy9) doaVar.f.get(i);
            bundle4.putLong("user_id", eVar.getUserConfig().e());
            bundle4.putInt("chatMode", 3);
            bw1 bw1Var = new bw1(bundle4);
            bw1Var.s4 = vy9Var.a;
            eVar.presentFragment(bw1Var);
            return;
        }
        if (i >= 0) {
            ArrayList arrayList = foaVar.e;
            ArrayList arrayList2 = foaVar.f;
            int size = arrayList.size();
            ArrayList arrayList3 = foaVar.e;
            if (i < size) {
                vy9 vy9Var2 = (vy9) arrayList3.get(i);
                Bundle bundle5 = new Bundle();
                bundle5.putLong("user_id", eVar.getUserConfig().e());
                bundle5.putInt("chatMode", 3);
                bw1 bw1Var2 = new bw1(bundle5);
                bw1Var2.s4 = vy9Var2.a;
                eVar.presentFragment(bw1Var2);
                return;
            }
            int size2 = i - arrayList3.size();
            if (size2 < arrayList2.size()) {
                s87 s87Var2 = (s87) arrayList2.get(size2);
                Bundle bundle6 = new Bundle();
                bundle6.putLong("user_id", eVar.getUserConfig().e());
                bundle6.putInt("message_id", s87Var2.e1());
                dma dmaVar = new dma(toaVar, bundle6, size2);
                dmaVar.e8 = s87Var2.e1();
                eVar.presentFragment(dmaVar);
            }
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        zr7 zr7Var = this.c;
        switch (b) {
            case 0:
                ((bw1) zr7Var).F9((TLRPC.TL_game) obj3, (s87) obj2, (String) obj, this.b);
                break;
            case 1:
            default:
                i7c i7cVar = (i7c) zr7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                rc rcVar = (rc) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 >= size) {
                        i7cVar.l0.addAll(hashSet);
                        i7cVar.n();
                        b41.b0(i7cVar.s).U(of6.J0(hashSet.size(), "TopicsDeleted"), false, new i69((Object) i7cVar, (Object) hashSet, (Object) arrayList, j, (byte) 17), new heb(i7cVar, arrayList, rcVar)).j();
                        pdVar.dismiss();
                        break;
                    } else {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            i7cVar.k(0L, false);
                        }
                    }
                }
            case 2:
                ((p0b) zr7Var).e1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], pdVar.g(i, true, true), (j05) obj);
                break;
        }
    }

    public /* synthetic */ pp1(p0b p0bVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, j05 j05Var) {
        this.a = (byte) 2;
        this.c = p0bVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = j05Var;
    }

    public /* synthetic */ pp1(i7c i7cVar, ArrayList arrayList, long j, HashSet hashSet, rc rcVar) {
        this.a = (byte) 4;
        this.c = i7cVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = rcVar;
    }

    public /* synthetic */ pp1(bw1 bw1Var, TLRPC.TL_game tL_game, s87 s87Var, String str, long j) {
        this.a = (byte) 0;
        this.c = bw1Var;
        this.d = tL_game;
        this.e = s87Var;
        this.f = str;
        this.b = j;
    }

    @Override // ac9
    public final void J(View view, float f, float f2) {
    }
}
