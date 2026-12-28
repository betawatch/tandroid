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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aq1 implements re, ze9, e35 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ uv7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ aq1(Object obj, KeyEvent.Callback callback, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = (uv7) obj;
        this.d = callback;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    @Override // e35
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        c3b c3bVar = (c3b) this.c;
        f35 f35Var = (f35) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        vk vkVar = (vk) this.f;
        if (f35Var.F1) {
            return;
        }
        c3bVar.e2.setLoading(true);
        f35Var.A0(true);
        o5b u = o5b.u(c3bVar.a, vkVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new uza(c3bVar, f35Var, vkVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x036d  */
    @Override // ze9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(final float f, final float f2, int i, View view) {
        boolean z;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        long j;
        final uqa uqaVar = (uqa) this.c;
        ooa ooaVar = (ooa) this.d;
        final Context context = (Context) this.e;
        wie wieVar = (wie) this.f;
        ipa ipaVar = uqaVar.J;
        gqa gqaVar = uqaVar.K;
        hqa hqaVar = uqaVar.L;
        jpa jpaVar = uqaVar.Q;
        e eVar = uqaVar.k1;
        int i2 = ooaVar.y;
        if (i2 == 7) {
            if (view instanceof y5f) {
                int intValue = !jpaVar.e.isEmpty() ? ((Integer) jpaVar.e.get(i)).intValue() : i;
                TLRPC.ChatParticipant chatParticipant = jpaVar.d.participants.participants.get(intValue);
                if (intValue < 0 || intValue >= jpaVar.d.participants.participants.size()) {
                    return;
                }
                uqaVar.V0(chatParticipant, false, view);
                return;
            }
            of9 adapter = ooaVar.h.getAdapter();
            qpa qpaVar = uqaVar.a0;
            if (adapter == qpaVar) {
                TLObject E = qpaVar.E(i);
                if (E instanceof TLRPC.ChannelParticipant) {
                    j = xa7.G1(((TLRPC.ChannelParticipant) E).peer);
                } else if (!(E instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    j = ((TLRPC.ChatParticipant) E).user_id;
                }
                if (j == 0 || j == eVar.getUserConfig().e()) {
                    return;
                }
                eVar.presentFragment(new ProfileActivity(ss6.k(j, "user_id"), null));
                return;
            }
            return;
        }
        if (i2 == 6) {
            if (view instanceof gq6) {
                Bundle bundle = new Bundle();
                bundle.putLongArray("result", new long[]{uqaVar.I.F()});
                nj5 nj5Var = new nj5(bundle);
                nj5Var.a0 = new toa(uqaVar);
                eVar.presentFragment(nj5Var);
                return;
            }
            if (view instanceof t39) {
                tub chat = ((t39) view).getChat();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", chat.id);
                if (eVar.getMessagesController().C(bundle2, eVar, null, null)) {
                    if (!chat.forum) {
                        eVar.presentFragment(new yv1(bundle2));
                        return;
                    } else {
                        HashSet hashSet = uue.v1;
                        eVar.presentFragment(uue.N0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle2));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 1 && (view instanceof hna)) {
            uqaVar.T0(i, view, ((hna) view).getMessage(), ooaVar.y);
            return;
        }
        if (i2 == 3 && (view instanceof kna)) {
            uqaVar.T0(i, view, ((kna) view).getMessage(), ooaVar.y);
            return;
        }
        if ((i2 == 2 || i2 == 4) && (view instanceof dna)) {
            uqaVar.T0(i, view, ((dna) view).getMessage(), ooaVar.y);
            return;
        }
        if (i2 == 5 && (view instanceof qy2)) {
            uqaVar.T0(i, view, (xa7) ((qy2) view).getParentObject(), ooaVar.y);
            return;
        }
        if (i2 == 0 && (view instanceof xqa)) {
            final xqa xqaVar = (xqa) view;
            xa7 messageObject = xqaVar.getMessageObject();
            if (messageObject != null && messageObject.B4()) {
                if (eVar != null) {
                    final int currentAccount = eVar.getCurrentAccount();
                    final gj7 w1 = gj7.w1(currentAccount);
                    final ze zeVar = new ze(3, null, context);
                    zeVar.r(200L);
                    w1.T0(new d8f() { // from class: doa
                        @Override // d8f
                        public final void a(Object obj) {
                            uqa uqaVar2 = uqa.this;
                            ze zeVar2 = zeVar;
                            final gj7 gj7Var = w1;
                            final Context context2 = context;
                            final xqa xqaVar2 = xqaVar;
                            final float f3 = f;
                            final float f4 = f2;
                            final int i3 = currentAccount;
                            final f3d f3dVar = (f3d) obj;
                            zeVar2.b(200L);
                            final boolean z2 = gj7Var.r4.l.f && !TextUtils.isEmpty((String) gj7Var.r4.f3.g);
                            boolean z3 = (f3dVar == null || !f3dVar.sensitive_can_change) && z2;
                            final boolean[] zArr = new boolean[1];
                            FrameLayout frameLayout = new FrameLayout(context2);
                            if (z2) {
                                zArr[0] = true;
                            } else if (f3dVar != null && f3dVar.sensitive_can_change) {
                                e eVar2 = uqaVar2.k1;
                                ni2 ni2Var = new ni2(1, eVar2 == null ? null : eVar2.getResourceProvider(), context2);
                                ni2Var.setBackground(aje.L0(false));
                                ni2Var.e(ki6.M0(2131748121, null), "", zArr[0], false, false);
                                ni2Var.setPadding(ki6.a0 ? nm.M(16.0f) : nm.M(8.0f), 0, ki6.a0 ? nm.M(8.0f) : nm.M(16.0f), 0);
                                frameLayout.addView(ni2Var, nqh.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                ni2Var.setOnClickListener(new kf(zArr, (byte) 14));
                            }
                            e eVar3 = uqaVar2.k1;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar3 == null ? null : eVar3.getResourceProvider(), context2);
                            alertDialog$Builder.a.V = ki6.M0(2131748112, null);
                            alertDialog$Builder.a.X = ki6.M0(z3 ? 2131748114 : 2131748115, null);
                            alertDialog$Builder.n(frameLayout);
                            alertDialog$Builder.a.K = (byte) 9;
                            alertDialog$Builder.g(ki6.M0(z3 ? 2131748113 : 2131752532, null), null);
                            if (!z3) {
                                alertDialog$Builder.j(ki6.M0(2131748120, null), new re() { // from class: ioa
                                    @Override // re
                                    public final void u(ze zeVar3, int i4) {
                                        f3d f3dVar2;
                                        b16 b16Var = new b16(xqa.this, f3, f4, (byte) 1);
                                        if (!zArr[0]) {
                                            b16Var.a(Boolean.FALSE);
                                            return;
                                        }
                                        if (!z2 && ((f3dVar2 = f3dVar) == null || !f3dVar2.sensitive_can_change)) {
                                            b16Var.a(Boolean.TRUE);
                                            return;
                                        }
                                        e T = LaunchActivity.T();
                                        ThemeActivity.Q0(i3, T == null ? null : T.getResourceProvider(), new jl9(gj7Var, b16Var, (byte) 12), context2);
                                    }
                                });
                            }
                            e eVar4 = uqaVar2.k1;
                            if (eVar4 == null || eVar4.getContext() == null) {
                                alertDialog$Builder.o();
                            } else {
                                uqaVar2.k1.showDialog(alertDialog$Builder.a);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            xa7 xa7Var = xqaVar.n;
            if (xa7Var != null && xa7Var.D2() && xqaVar.m0 == 0.0f && !xqaVar.n.P0) {
                xqaVar.n(f, f2);
                return;
            } else {
                if (messageObject != null) {
                    uqaVar.T0(i, view, messageObject, ooaVar.y);
                    return;
                }
                return;
            }
        }
        if (uqa.n0(i2) && (view instanceof xqa)) {
            xa7 messageObject2 = ((xqa) view).getMessageObject();
            if (messageObject2 != null) {
                uqaVar.T0(i, view, messageObject2, ooaVar.y);
                return;
            }
            return;
        }
        int i3 = ooaVar.y;
        if (i3 == 10) {
            if (((view instanceof t39) || f2 < nm.M(60.0f)) && i >= 0 && i < ipaVar.d.size()) {
                Bundle bundle3 = new Bundle();
                TLObject tLObject = (TLObject) ipaVar.d.get(i);
                if (tLObject instanceof tub) {
                    bundle3.putLong("chat_id", ((tub) tLObject).id);
                } else if (!(tLObject instanceof qzc)) {
                    return;
                } else {
                    bundle3.putLong("user_id", ((qzc) tLObject).id);
                }
                eVar.presentFragment(new yv1(bundle3));
                return;
            }
            return;
        }
        if (i3 == 11) {
            if (ooaVar.h.getAdapter() != hqaVar) {
                if (uqaVar.r1) {
                    if (gqaVar.w.H == 0) {
                        gqaVar.E(view);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (i < 0 || i >= gqaVar.f.size()) {
                    return;
                }
                r1a r1aVar = (r1a) gqaVar.f.get(i);
                bundle4.putLong("user_id", eVar.getUserConfig().e());
                bundle4.putInt("chatMode", 3);
                yv1 yv1Var = new yv1(bundle4);
                yv1Var.w4 = r1aVar.a;
                eVar.presentFragment(yv1Var);
                return;
            }
            if (i >= 0) {
                ArrayList arrayList = hqaVar.e;
                ArrayList arrayList2 = hqaVar.f;
                int size = arrayList.size();
                ArrayList arrayList3 = hqaVar.e;
                if (i < size) {
                    r1a r1aVar2 = (r1a) arrayList3.get(i);
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("user_id", eVar.getUserConfig().e());
                    bundle5.putInt("chatMode", 3);
                    yv1 yv1Var2 = new yv1(bundle5);
                    yv1Var2.w4 = r1aVar2.a;
                    eVar.presentFragment(yv1Var2);
                    return;
                }
                int size2 = i - arrayList3.size();
                if (size2 < arrayList2.size()) {
                    xa7 xa7Var2 = (xa7) arrayList2.get(size2);
                    Bundle bundle6 = new Bundle();
                    bundle6.putLong("user_id", eVar.getUserConfig().e());
                    bundle6.putInt("message_id", xa7Var2.j1());
                    voa voaVar = new voa(uqaVar, bundle6, size2);
                    voaVar.k8 = xa7Var2.j1();
                    eVar.presentFragment(voaVar);
                    return;
                }
                return;
            }
            return;
        }
        if (i3 == 15 && (view instanceof od2)) {
            od2 od2Var = (od2) view;
            xa7 messageObject3 = od2Var.getMessageObject();
            ooaVar.h.I0();
            int currentAccount2 = eVar.getCurrentAccount();
            gj7 messagesController = eVar.getMessagesController();
            long j2 = this.b;
            tub O0 = messagesController.O0(Long.valueOf(j2));
            g16 I = g16.I(ooaVar, wieVar, od2Var);
            if (eVar.getItemOptionsGlassColors() != null) {
                an0 itemOptionsGlassColors = eVar.getItemOptionsGlassColors();
                I.x = itemOptionsGlassColors;
                I.v = itemOptionsGlassColors != null;
                if (itemOptionsGlassColors != null) {
                    I.s = (short) 26;
                }
            }
            I.u0 = true;
            I.Y(messageObject3.b4() ? 5 : 3);
            I.b(R.drawable.msg_message, ki6.M0(2131754873, null), new eoa((Object) uqaVar, j2, (Object) messageObject3, (byte) 0), false);
            if (messageObject3.D == 17) {
                TLRPC.MessageMedia s1 = xa7.s1(messageObject3.k);
                if (s1 instanceof TLRPC.TL_messageMediaPoll) {
                    z = ((TLRPC.TL_messageMediaPoll) s1).poll.closed;
                    if (!z) {
                        if (messageObject3.D()) {
                            I.b(R.drawable.msg_unvote, ki6.M0(2131743273, null), new foa(uqaVar, wieVar, currentAccount2, messageObject3), false);
                        }
                        if (!xa7.y3(messageObject3.k) && ((messageObject3.a4() && (!pe2.T(O0) || O0.megagroup)) || (pe2.T(O0) && !O0.megagroup && (O0.creator || ((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.edit_messages))))) {
                            I.b(R.drawable.msg_pollstop, ki6.M0(messageObject3.o4() ? 2131744279 : 2131744284, null), new foa(uqaVar, wieVar, messageObject3, currentAccount2), false);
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
        uv7 uv7Var = this.c;
        switch (b) {
            case 0:
                ((yv1) uv7Var).Q9((s0c) obj3, (xa7) obj2, (String) obj, this.b);
                break;
            case 1:
            default:
                nwe nweVar = (nwe) uv7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                sd sdVar = (sd) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 >= size) {
                        nweVar.o0.addAll(hashSet);
                        nweVar.n();
                        u41.b0(nweVar.s).U(ki6.J0(hashSet.size(), "TopicsDeleted"), false, new o99((Object) nweVar, (Object) hashSet, (Object) arrayList, j, (byte) 18), new joe(nweVar, arrayList, sdVar)).j();
                        zeVar.dismiss();
                        break;
                    } else {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            nweVar.k(0L, false);
                        }
                    }
                }
            case 2:
                ((c3b) uv7Var).i1(this.b, ((rfd[]) obj3)[0], ((long[]) obj2)[0], zeVar.h(i, true, true), (z35) obj);
                break;
        }
    }

    @Override // ze9
    public final boolean z(View view) {
        return false;
    }

    public /* synthetic */ aq1(c3b c3bVar, long j, rfd[] rfdVarArr, long[] jArr, z35 z35Var) {
        this.a = (byte) 2;
        this.c = c3bVar;
        this.b = j;
        this.d = rfdVarArr;
        this.e = jArr;
        this.f = z35Var;
    }

    public /* synthetic */ aq1(nwe nweVar, ArrayList arrayList, long j, HashSet hashSet, sd sdVar) {
        this.a = (byte) 4;
        this.c = nweVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = sdVar;
    }

    public /* synthetic */ aq1(yv1 yv1Var, s0c s0cVar, xa7 xa7Var, String str, long j) {
        this.a = (byte) 0;
        this.c = yv1Var;
        this.d = s0cVar;
        this.e = xa7Var;
        this.f = str;
        this.b = j;
    }

    @Override // ze9
    public final void r(View view, float f, float f2) {
    }
}
