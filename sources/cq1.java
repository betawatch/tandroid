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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class cq1 implements re, rg9, f35 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ ax7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ cq1(Object obj, KeyEvent.Callback callback, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = (ax7) obj;
        this.d = callback;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    @Override // f35
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        v4b v4bVar = (v4b) this.c;
        g35 g35Var = (g35) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        vk vkVar = (vk) this.f;
        if (g35Var.F1) {
            return;
        }
        v4bVar.e2.setLoading(true);
        g35Var.A0(true);
        h7b u = h7b.u(v4bVar.a, vkVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new q1b(v4bVar, g35Var, vkVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x036d  */
    @Override // rg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(final float f, final float f2, int i, View view) {
        boolean z;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        long j;
        final nsa nsaVar = (nsa) this.c;
        hqa hqaVar = (hqa) this.d;
        final Context context = (Context) this.e;
        ule uleVar = (ule) this.f;
        bra braVar = nsaVar.J;
        zra zraVar = nsaVar.K;
        asa asaVar = nsaVar.L;
        cra craVar = nsaVar.Q;
        e eVar = nsaVar.k1;
        int i2 = hqaVar.y;
        if (i2 == 7) {
            if (view instanceof q9f) {
                int intValue = !craVar.e.isEmpty() ? ((Integer) craVar.e.get(i)).intValue() : i;
                TLRPC.ChatParticipant chatParticipant = craVar.d.participants.participants.get(intValue);
                if (intValue < 0 || intValue >= craVar.d.participants.participants.size()) {
                    return;
                }
                nsaVar.V0(chatParticipant, false, view);
                return;
            }
            gh9 adapter = hqaVar.h.getAdapter();
            jra jraVar = nsaVar.a0;
            if (adapter == jraVar) {
                TLObject E = jraVar.E(i);
                if (E instanceof TLRPC.ChannelParticipant) {
                    j = dc7.G1(((TLRPC.ChannelParticipant) E).peer);
                } else if (!(E instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    j = ((TLRPC.ChatParticipant) E).user_id;
                }
                if (j == 0 || j == eVar.getUserConfig().e()) {
                    return;
                }
                eVar.presentFragment(new ProfileActivity(zt6.k(j, "user_id"), null));
                return;
            }
            return;
        }
        if (i2 == 6) {
            if (view instanceof br6) {
                Bundle bundle = new Bundle();
                bundle.putLongArray("result", new long[]{nsaVar.I.F()});
                pj5 pj5Var = new pj5(bundle);
                pj5Var.a0 = new mqa(nsaVar);
                eVar.presentFragment(pj5Var);
                return;
            }
            if (view instanceof l59) {
                bxb chat = ((l59) view).getChat();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", chat.id);
                if (eVar.getMessagesController().C(bundle2, eVar, null, null)) {
                    if (!chat.forum) {
                        eVar.presentFragment(new yv1(bundle2));
                        return;
                    } else {
                        HashSet hashSet = xxe.v1;
                        eVar.presentFragment(xxe.N0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle2));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 1 && (view instanceof cpa)) {
            nsaVar.T0(i, view, ((cpa) view).getMessage(), hqaVar.y);
            return;
        }
        if (i2 == 3 && (view instanceof fpa)) {
            nsaVar.T0(i, view, ((fpa) view).getMessage(), hqaVar.y);
            return;
        }
        if ((i2 == 2 || i2 == 4) && (view instanceof yoa)) {
            nsaVar.T0(i, view, ((yoa) view).getMessage(), hqaVar.y);
            return;
        }
        if (i2 == 5 && (view instanceof sy2)) {
            nsaVar.T0(i, view, (dc7) ((sy2) view).getParentObject(), hqaVar.y);
            return;
        }
        if (i2 == 0 && (view instanceof qsa)) {
            final qsa qsaVar = (qsa) view;
            dc7 messageObject = qsaVar.getMessageObject();
            if (messageObject != null && messageObject.C4()) {
                if (eVar != null) {
                    final int currentAccount = eVar.getCurrentAccount();
                    final mk7 w1 = mk7.w1(currentAccount);
                    final ze zeVar = new ze(3, null, context);
                    zeVar.r(200L);
                    w1.T0(new ubf() { // from class: xpa
                        @Override // ubf
                        public final void a(Object obj) {
                            nsa nsaVar2 = nsa.this;
                            ze zeVar2 = zeVar;
                            final mk7 mk7Var = w1;
                            final Context context2 = context;
                            final qsa qsaVar2 = qsaVar;
                            final float f3 = f;
                            final float f4 = f2;
                            final int i3 = currentAccount;
                            final z5d z5dVar = (z5d) obj;
                            zeVar2.b(200L);
                            final boolean z2 = mk7Var.r4.l.f && !TextUtils.isEmpty((String) mk7Var.r4.h3.g);
                            boolean z3 = (z5dVar == null || !z5dVar.sensitive_can_change) && z2;
                            final boolean[] zArr = new boolean[1];
                            FrameLayout frameLayout = new FrameLayout(context2);
                            if (z2) {
                                zArr[0] = true;
                            } else if (z5dVar != null && z5dVar.sensitive_can_change) {
                                e eVar2 = nsaVar2.k1;
                                oi2 oi2Var = new oi2(1, eVar2 == null ? null : eVar2.getResourceProvider(), context2);
                                oi2Var.setBackground(yle.L0(false));
                                oi2Var.e(fj6.M0(2131748088, null), "", zArr[0], false, false);
                                oi2Var.setPadding(fj6.a0 ? nm.M(16.0f) : nm.M(8.0f), 0, fj6.a0 ? nm.M(8.0f) : nm.M(16.0f), 0);
                                frameLayout.addView(oi2Var, euh.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                oi2Var.setOnClickListener(new kf(zArr, (byte) 14));
                            }
                            e eVar3 = nsaVar2.k1;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar3 == null ? null : eVar3.getResourceProvider(), context2);
                            alertDialog$Builder.a.V = fj6.M0(2131748079, null);
                            alertDialog$Builder.a.X = fj6.M0(z3 ? 2131748081 : 2131748082, null);
                            alertDialog$Builder.n(frameLayout);
                            alertDialog$Builder.a.K = (byte) 9;
                            alertDialog$Builder.g(fj6.M0(z3 ? 2131748080 : 2131752532, null), null);
                            if (!z3) {
                                alertDialog$Builder.j(fj6.M0(2131748087, null), new re() { // from class: bqa
                                    @Override // re
                                    public final void u(ze zeVar3, int i4) {
                                        z5d z5dVar2;
                                        c16 c16Var = new c16(qsa.this, f3, f4, (byte) 1);
                                        if (!zArr[0]) {
                                            c16Var.a(Boolean.FALSE);
                                            return;
                                        }
                                        if (!z2 && ((z5dVar2 = z5dVar) == null || !z5dVar2.sensitive_can_change)) {
                                            c16Var.a(Boolean.TRUE);
                                            return;
                                        }
                                        e T = LaunchActivity.T();
                                        ThemeActivity.Q0(i3, T == null ? null : T.getResourceProvider(), new yn9(mk7Var, c16Var, (byte) 11), context2);
                                    }
                                });
                            }
                            e eVar4 = nsaVar2.k1;
                            if (eVar4 == null || eVar4.getContext() == null) {
                                alertDialog$Builder.o();
                            } else {
                                nsaVar2.k1.showDialog(alertDialog$Builder.a);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            dc7 dc7Var = qsaVar.n;
            if (dc7Var != null && dc7Var.E2() && qsaVar.m0 == 0.0f && !qsaVar.n.P0) {
                qsaVar.n(f, f2);
                return;
            } else {
                if (messageObject != null) {
                    nsaVar.T0(i, view, messageObject, hqaVar.y);
                    return;
                }
                return;
            }
        }
        if (nsa.n0(i2) && (view instanceof qsa)) {
            dc7 messageObject2 = ((qsa) view).getMessageObject();
            if (messageObject2 != null) {
                nsaVar.T0(i, view, messageObject2, hqaVar.y);
                return;
            }
            return;
        }
        int i3 = hqaVar.y;
        if (i3 == 10) {
            if (((view instanceof l59) || f2 < nm.M(60.0f)) && i >= 0 && i < braVar.d.size()) {
                Bundle bundle3 = new Bundle();
                TLObject tLObject = (TLObject) braVar.d.get(i);
                if (tLObject instanceof bxb) {
                    bundle3.putLong("chat_id", ((bxb) tLObject).id);
                } else if (!(tLObject instanceof k2d)) {
                    return;
                } else {
                    bundle3.putLong("user_id", ((k2d) tLObject).id);
                }
                eVar.presentFragment(new yv1(bundle3));
                return;
            }
            return;
        }
        if (i3 == 11) {
            if (hqaVar.h.getAdapter() != asaVar) {
                if (nsaVar.r1) {
                    if (zraVar.w.H == 0) {
                        zraVar.E(view);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (i < 0 || i >= zraVar.f.size()) {
                    return;
                }
                m3a m3aVar = (m3a) zraVar.f.get(i);
                bundle4.putLong("user_id", eVar.getUserConfig().e());
                bundle4.putInt("chatMode", 3);
                yv1 yv1Var = new yv1(bundle4);
                yv1Var.w4 = m3aVar.a;
                eVar.presentFragment(yv1Var);
                return;
            }
            if (i >= 0) {
                ArrayList arrayList = asaVar.e;
                ArrayList arrayList2 = asaVar.f;
                int size = arrayList.size();
                ArrayList arrayList3 = asaVar.e;
                if (i < size) {
                    m3a m3aVar2 = (m3a) arrayList3.get(i);
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("user_id", eVar.getUserConfig().e());
                    bundle5.putInt("chatMode", 3);
                    yv1 yv1Var2 = new yv1(bundle5);
                    yv1Var2.w4 = m3aVar2.a;
                    eVar.presentFragment(yv1Var2);
                    return;
                }
                int size2 = i - arrayList3.size();
                if (size2 < arrayList2.size()) {
                    dc7 dc7Var2 = (dc7) arrayList2.get(size2);
                    Bundle bundle6 = new Bundle();
                    bundle6.putLong("user_id", eVar.getUserConfig().e());
                    bundle6.putInt("message_id", dc7Var2.j1());
                    oqa oqaVar = new oqa(nsaVar, bundle6, size2);
                    oqaVar.k8 = dc7Var2.j1();
                    eVar.presentFragment(oqaVar);
                    return;
                }
                return;
            }
            return;
        }
        if (i3 == 15 && (view instanceof pd2)) {
            pd2 pd2Var = (pd2) view;
            dc7 messageObject3 = pd2Var.getMessageObject();
            hqaVar.h.I0();
            int currentAccount2 = eVar.getCurrentAccount();
            mk7 messagesController = eVar.getMessagesController();
            long j2 = this.b;
            bxb O0 = messagesController.O0(Long.valueOf(j2));
            h16 I = h16.I(hqaVar, uleVar, pd2Var);
            if (eVar.getItemOptionsGlassColors() != null) {
                an0 itemOptionsGlassColors = eVar.getItemOptionsGlassColors();
                I.x = itemOptionsGlassColors;
                I.v = itemOptionsGlassColors != null;
                if (itemOptionsGlassColors != null) {
                    I.s = (short) 26;
                }
            }
            I.u0 = true;
            I.Y(messageObject3.c4() ? 5 : 3);
            I.b(R.drawable.msg_message, fj6.M0(2131754873, null), new l3a((Object) nsaVar, j2, (Object) messageObject3, (byte) 1), false);
            if (messageObject3.D == 17) {
                TLRPC.MessageMedia s1 = dc7.s1(messageObject3.k);
                if (s1 instanceof TLRPC.TL_messageMediaPoll) {
                    z = ((TLRPC.TL_messageMediaPoll) s1).poll.closed;
                    if (!z) {
                        if (messageObject3.D()) {
                            I.b(R.drawable.msg_unvote, fj6.M0(2131743239, null), new ypa(nsaVar, uleVar, currentAccount2, messageObject3), false);
                        }
                        if (!dc7.z3(messageObject3.k) && ((messageObject3.b4() && (!qe2.T(O0) || O0.megagroup)) || (qe2.T(O0) && !O0.megagroup && (O0.creator || ((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.edit_messages))))) {
                            I.b(R.drawable.msg_pollstop, fj6.M0(messageObject3.p4() ? 2131744246 : 2131744251, null), new ypa(nsaVar, uleVar, messageObject3, currentAccount2), false);
                        }
                    }
                    I.c0();
                }
            }
            z = false;
            if (!z) {
            }
            I.c0();
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        ax7 ax7Var = this.c;
        switch (b) {
            case 0:
                ((yv1) ax7Var).Q9((j3c) obj3, (dc7) obj2, (String) obj, this.b);
                break;
            case 1:
            default:
                rze rzeVar = (rze) ax7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                sd sdVar = (sd) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 >= size) {
                        rzeVar.o0.addAll(hashSet);
                        rzeVar.n();
                        v41.b0(rzeVar.s).U(fj6.J0(hashSet.size(), "TopicsDeleted"), false, new hb9((Object) rzeVar, (Object) hashSet, (Object) arrayList, j, (byte) 18), new lne(rzeVar, arrayList, sdVar)).j();
                        zeVar.dismiss();
                        break;
                    } else {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            rzeVar.k(0L, false);
                        }
                    }
                }
            case 2:
                ((v4b) ax7Var).i1(this.b, ((lid[]) obj3)[0], ((long[]) obj2)[0], zeVar.h(i, true, true), (a45) obj);
                break;
        }
    }

    @Override // rg9
    public final boolean z(View view) {
        return false;
    }

    public /* synthetic */ cq1(v4b v4bVar, long j, lid[] lidVarArr, long[] jArr, a45 a45Var) {
        this.a = (byte) 2;
        this.c = v4bVar;
        this.b = j;
        this.d = lidVarArr;
        this.e = jArr;
        this.f = a45Var;
    }

    public /* synthetic */ cq1(rze rzeVar, ArrayList arrayList, long j, HashSet hashSet, sd sdVar) {
        this.a = (byte) 4;
        this.c = rzeVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = sdVar;
    }

    public /* synthetic */ cq1(yv1 yv1Var, j3c j3cVar, dc7 dc7Var, String str, long j) {
        this.a = (byte) 0;
        this.c = yv1Var;
        this.d = j3cVar;
        this.e = dc7Var;
        this.f = str;
        this.b = j;
    }

    @Override // rg9
    public final void r(View view, float f, float f2) {
    }
}
