// default package

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rr1 implements we, jo9, l75 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ f38 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ rr1(yx1 yx1Var, TLRPC.TL_game tL_game, fi7 fi7Var, String str, long j) {
        this.a = (byte) 0;
        this.c = yx1Var;
        this.d = tL_game;
        this.e = fi7Var;
        this.f = str;
        this.b = j;
    }

    @Override // jo9
    public final boolean G(View view) {
        return false;
    }

    @Override // l75
    public final void a(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        meb mebVar = (meb) this.c;
        m75 m75Var = (m75) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        kl klVar = (kl) this.f;
        if (m75Var.E1) {
            return;
        }
        mebVar.e2.setLoading(true);
        m75Var.A0(true);
        ygb u = ygb.u(mebVar.a, klVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new dbb(mebVar, m75Var, klVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x036d  */
    @Override // jo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(final float f, final float f2, int i, View view) {
        boolean z;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        long j;
        final a2b a2bVar = (a2b) this.c;
        hza hzaVar = (hza) this.d;
        final Context context = (Context) this.e;
        h8c h8cVar = (h8c) this.f;
        n0b n0bVar = a2bVar.J;
        l1b l1bVar = a2bVar.K;
        m1b m1bVar = a2bVar.L;
        o0b o0bVar = a2bVar.Q;
        e eVar = a2bVar.k1;
        int i2 = hzaVar.y;
        if (i2 == 7) {
            if (view instanceof ewc) {
                int intValue = !o0bVar.e.isEmpty() ? ((Integer) o0bVar.e.get(i)).intValue() : i;
                TLRPC.ChatParticipant chatParticipant = o0bVar.d.participants.participants.get(intValue);
                if (intValue < 0 || intValue >= o0bVar.d.participants.participants.size()) {
                    return;
                }
                a2bVar.U0(chatParticipant, false, view);
                return;
            }
            zo9 adapter = hzaVar.h.getAdapter();
            u0b u0bVar = a2bVar.a0;
            if (adapter == u0bVar) {
                TLObject E = u0bVar.E(i);
                if (E instanceof TLRPC.ChannelParticipant) {
                    j = fi7.F1(((TLRPC.ChannelParticipant) E).peer);
                } else if (!(E instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    j = ((TLRPC.ChatParticipant) E).user_id;
                }
                if (j == 0 || j == eVar.getUserConfig().e()) {
                    return;
                }
                eVar.presentFragment(new ProfileActivity(yz6.i(j, "user_id"), null));
                return;
            }
            return;
        }
        if (i2 == 6) {
            if (view instanceof vw6) {
                Bundle bundle = new Bundle();
                bundle.putLongArray("result", new long[]{a2bVar.I.F()});
                jp5 jp5Var = new jp5(bundle);
                jp5Var.a0 = new mza(a2bVar);
                eVar.presentFragment(jp5Var);
                return;
            }
            if (view instanceof tc9) {
                TLRPC.Chat chat = ((tc9) view).getChat();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", chat.id);
                if (eVar.getMessagesController().C(bundle2, eVar, null, null)) {
                    if (!chat.forum) {
                        eVar.presentFragment(new yx1(bundle2));
                        return;
                    } else {
                        HashSet hashSet = qkc.v1;
                        eVar.presentFragment(qkc.N0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle2));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 1 && (view instanceof aya)) {
            a2bVar.S0(i, view, ((aya) view).getMessage(), hzaVar.y);
            return;
        }
        if (i2 == 3 && (view instanceof dya)) {
            a2bVar.S0(i, view, ((dya) view).getMessage(), hzaVar.y);
            return;
        }
        if ((i2 == 2 || i2 == 4) && (view instanceof wxa)) {
            a2bVar.S0(i, view, ((wxa) view).getMessage(), hzaVar.y);
            return;
        }
        if (i2 == 5 && (view instanceof t13)) {
            a2bVar.S0(i, view, (fi7) ((t13) view).getParentObject(), hzaVar.y);
            return;
        }
        if (i2 == 0 && (view instanceof d2b)) {
            final d2b d2bVar = (d2b) view;
            fi7 messageObject = d2bVar.getMessageObject();
            if (messageObject != null && messageObject.A4()) {
                if (eVar != null) {
                    final int currentAccount = eVar.getCurrentAccount();
                    final pq7 v1 = pq7.v1(currentAccount);
                    final ef efVar = new ef(3, null, context);
                    efVar.r(200L);
                    v1.S0(new kyc() { // from class: vya
                        @Override // kyc
                        public final void a(Object obj) {
                            a2b a2bVar2 = a2b.this;
                            ef efVar2 = efVar;
                            final pq7 pq7Var = v1;
                            final Context context2 = context;
                            final d2b d2bVar2 = d2bVar;
                            final float f3 = f;
                            final float f4 = f2;
                            final int i3 = currentAccount;
                            final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                            efVar2.b(200L);
                            final boolean z2 = pq7Var.r4.l.f && !TextUtils.isEmpty(pq7Var.r4.e3.f);
                            boolean z3 = (contentsettings == null || !contentsettings.sensitive_can_change) && z2;
                            final boolean[] zArr = new boolean[1];
                            FrameLayout frameLayout = new FrameLayout(context2);
                            if (z2) {
                                zArr[0] = true;
                            } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                                e eVar2 = a2bVar2.k1;
                                jl2 jl2Var = new jl2(1, eVar2 == null ? null : eVar2.getResourceProvider(), context2);
                                jl2Var.setBackground(l8c.L0(false));
                                jl2Var.e(xo6.M0(2131748118, null), "", zArr[0], false, false);
                                jl2Var.setPadding(xo6.a0 ? cn.M(16.0f) : cn.M(8.0f), 0, xo6.a0 ? cn.M(8.0f) : cn.M(16.0f), 0);
                                frameLayout.addView(jl2Var, mgf.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                jl2Var.setOnClickListener(new zf(zArr, (byte) 14));
                            }
                            e eVar3 = a2bVar2.k1;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar3 == null ? null : eVar3.getResourceProvider(), context2);
                            alertDialog$Builder.a.V = xo6.M0(2131748109, null);
                            alertDialog$Builder.a.X = xo6.M0(z3 ? 2131748111 : 2131748112, null);
                            alertDialog$Builder.n(frameLayout);
                            alertDialog$Builder.a.K = (byte) 9;
                            alertDialog$Builder.g(xo6.M0(z3 ? 2131748110 : 2131752532, null), null);
                            if (!z3) {
                                alertDialog$Builder.j(xo6.M0(2131748117, null), new we() { // from class: aza
                                    @Override // we
                                    public final void y(ef efVar3, int i4) {
                                        TL_account.contentSettings contentsettings2;
                                        b76 b76Var = new b76(d2b.this, f3, f4, (byte) 1);
                                        if (!zArr[0]) {
                                            b76Var.a(Boolean.FALSE);
                                            return;
                                        }
                                        if (!z2 && ((contentsettings2 = contentsettings) == null || !contentsettings2.sensitive_can_change)) {
                                            b76Var.a(Boolean.TRUE);
                                            return;
                                        }
                                        e T = LaunchActivity.T();
                                        ThemeActivity.Q0(i3, T == null ? null : T.getResourceProvider(), new vh9(pq7Var, b76Var, (byte) 13), context2);
                                    }
                                });
                            }
                            e eVar4 = a2bVar2.k1;
                            if (eVar4 == null || eVar4.getContext() == null) {
                                alertDialog$Builder.o();
                            } else {
                                a2bVar2.k1.showDialog(alertDialog$Builder.a);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            fi7 fi7Var = d2bVar.n;
            if (fi7Var != null && fi7Var.C2() && d2bVar.m0 == 0.0f && !d2bVar.n.P0) {
                d2bVar.n(f, f2);
                return;
            } else {
                if (messageObject != null) {
                    a2bVar.S0(i, view, messageObject, hzaVar.y);
                    return;
                }
                return;
            }
        }
        if (a2b.m0(i2) && (view instanceof d2b)) {
            fi7 messageObject2 = ((d2b) view).getMessageObject();
            if (messageObject2 != null) {
                a2bVar.S0(i, view, messageObject2, hzaVar.y);
                return;
            }
            return;
        }
        int i3 = hzaVar.y;
        if (i3 == 10) {
            if (((view instanceof tc9) || f2 < cn.M(60.0f)) && i >= 0 && i < n0bVar.d.size()) {
                Bundle bundle3 = new Bundle();
                TLObject tLObject = (TLObject) n0bVar.d.get(i);
                if (tLObject instanceof TLRPC.Chat) {
                    bundle3.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                } else if (!(tLObject instanceof TLRPC.User)) {
                    return;
                } else {
                    bundle3.putLong("user_id", ((TLRPC.User) tLObject).id);
                }
                eVar.presentFragment(new yx1(bundle3));
                return;
            }
            return;
        }
        if (i3 == 11) {
            if (hzaVar.h.getAdapter() != m1bVar) {
                if (a2bVar.r1) {
                    if (l1bVar.w.H == 0) {
                        l1bVar.E(view);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (i < 0 || i >= l1bVar.f.size()) {
                    return;
                }
                pba pbaVar = (pba) l1bVar.f.get(i);
                bundle4.putLong("user_id", eVar.getUserConfig().e());
                bundle4.putInt("chatMode", 3);
                yx1 yx1Var = new yx1(bundle4);
                yx1Var.w4 = pbaVar.a;
                eVar.presentFragment(yx1Var);
                return;
            }
            if (i >= 0) {
                ArrayList arrayList = m1bVar.e;
                ArrayList arrayList2 = m1bVar.f;
                int size = arrayList.size();
                ArrayList arrayList3 = m1bVar.e;
                if (i < size) {
                    pba pbaVar2 = (pba) arrayList3.get(i);
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("user_id", eVar.getUserConfig().e());
                    bundle5.putInt("chatMode", 3);
                    yx1 yx1Var2 = new yx1(bundle5);
                    yx1Var2.w4 = pbaVar2.a;
                    eVar.presentFragment(yx1Var2);
                    return;
                }
                int size2 = i - arrayList3.size();
                if (size2 < arrayList2.size()) {
                    fi7 fi7Var2 = (fi7) arrayList2.get(size2);
                    Bundle bundle6 = new Bundle();
                    bundle6.putLong("user_id", eVar.getUserConfig().e());
                    bundle6.putInt("message_id", fi7Var2.i1());
                    oza ozaVar = new oza(a2bVar, bundle6, size2);
                    ozaVar.j8 = fi7Var2.i1();
                    eVar.presentFragment(ozaVar);
                    return;
                }
                return;
            }
            return;
        }
        if (i3 == 15 && (view instanceof eg2)) {
            eg2 eg2Var = (eg2) view;
            fi7 messageObject3 = eg2Var.getMessageObject();
            hzaVar.h.I0();
            int currentAccount2 = eVar.getCurrentAccount();
            pq7 messagesController = eVar.getMessagesController();
            long j2 = this.b;
            TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j2));
            g76 I = g76.I(hzaVar, h8cVar, eg2Var);
            if (eVar.getItemOptionsGlassColors() != null) {
                ao0 itemOptionsGlassColors = eVar.getItemOptionsGlassColors();
                I.x = itemOptionsGlassColors;
                I.v = itemOptionsGlassColors != null;
                if (itemOptionsGlassColors != null) {
                    I.s = (short) 26;
                }
            }
            I.u0 = true;
            I.Y(messageObject3.a4() ? 5 : 3);
            I.b(R.drawable.msg_message, xo6.M0(2131754873, null), new wya(a2bVar, j2, messageObject3, (byte) 0), false);
            if (messageObject3.D == 17) {
                TLRPC.MessageMedia r1 = fi7.r1(messageObject3.k);
                if (r1 instanceof TLRPC.TL_messageMediaPoll) {
                    z = ((TLRPC.TL_messageMediaPoll) r1).poll.closed;
                    if (!z) {
                        if (messageObject3.D()) {
                            I.b(R.drawable.msg_unvote, xo6.M0(2131743270, null), new xya(a2bVar, h8cVar, currentAccount2, messageObject3), false);
                        }
                        if (!fi7.x3(messageObject3.k) && ((messageObject3.Z3() && (!hh2.T(N0) || N0.megagroup)) || (hh2.T(N0) && !N0.megagroup && (N0.creator || ((tL_chatAdminRights = N0.admin_rights) != null && tL_chatAdminRights.edit_messages))))) {
                            I.b(R.drawable.msg_pollstop, xo6.M0(messageObject3.n4() ? 2131744276 : 2131744281, null), new xya(a2bVar, h8cVar, messageObject3, currentAccount2), false);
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

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        f38 f38Var = this.c;
        switch (b) {
            case 0:
                ((yx1) f38Var).M9((TLRPC.TL_game) obj3, (fi7) obj2, (String) obj, this.b);
                break;
            case 4:
                ((meb) f38Var).i1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], efVar.h(i, true, true), (g85) obj);
                break;
            default:
                imc imcVar = (imc) f38Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                wd wdVar = (wd) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 >= size) {
                        imcVar.o0.addAll(hashSet);
                        imcVar.n();
                        d61.b0(imcVar.s).U(xo6.J0(hashSet.size(), "TopicsDeleted"), false, new ti9((Object) imcVar, (Object) hashSet, (Object) arrayList, j, (byte) 18), new y9c(imcVar, arrayList, wdVar)).j();
                        efVar.dismiss();
                        break;
                    } else {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            imcVar.k(0L, false);
                        }
                    }
                }
        }
    }

    public /* synthetic */ rr1(f38 f38Var, Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = f38Var;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    public /* synthetic */ rr1(meb mebVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, g85 g85Var) {
        this.a = (byte) 4;
        this.c = mebVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = g85Var;
    }

    public /* synthetic */ rr1(imc imcVar, ArrayList arrayList, long j, HashSet hashSet, wd wdVar) {
        this.a = (byte) 5;
        this.c = imcVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = wdVar;
    }

    @Override // jo9
    public final void x(View view, float f, float f2) {
    }
}
