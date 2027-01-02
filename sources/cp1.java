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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cp1 implements te, p79, ty4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ fq7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ cp1(Object obj, KeyEvent.Callback callback, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = (fq7) obj;
        this.d = callback;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    @Override // p79
    public final boolean H(View view) {
        return false;
    }

    @Override // ty4
    public final void a(h1d h1dVar, boolean z) {
        bta btaVar = (bta) this.c;
        uy4 uy4Var = (uy4) this.d;
        kxc kxcVar = (kxc) this.e;
        xk xkVar = (xk) this.f;
        if (uy4Var.F1) {
            return;
        }
        btaVar.e2.setLoading(true);
        uy4Var.A0(true);
        nva u = nva.u(btaVar.a, xkVar);
        long j = this.b;
        u.E(kxcVar, j, h1dVar, z, new jqa(btaVar, uy4Var, xkVar, kxcVar, j, h1dVar, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x0371  */
    @Override // p79
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(final float f, final float f2, int i, View view) {
        boolean z;
        klb klbVar;
        long j;
        final yga ygaVar = (yga) this.c;
        ffa ffaVar = (ffa) this.d;
        final Context context = (Context) this.e;
        ave aveVar = (ave) this.f;
        ci1 ci1Var = ygaVar.J;
        mga mgaVar = ygaVar.K;
        nga ngaVar = ygaVar.L;
        wfa wfaVar = ygaVar.Q;
        e eVar = ygaVar.k1;
        int i2 = ffaVar.y;
        if (i2 == 7) {
            if (view instanceof vhf) {
                int intValue = !wfaVar.e.isEmpty() ? ((Integer) wfaVar.e.get(i)).intValue() : i;
                qnb qnbVar = wfaVar.d.participants.participants.get(intValue);
                if (intValue < 0 || intValue >= wfaVar.d.participants.participants.size()) {
                    return;
                }
                ygaVar.V0(qnbVar, false, view);
                return;
            }
            d89 adapter = ffaVar.h.getAdapter();
            cga cgaVar = ygaVar.a0;
            if (adapter == cgaVar) {
                TLObject E = cgaVar.E(i);
                if (E instanceof TLRPC.ChannelParticipant) {
                    j = n57.G1(((TLRPC.ChannelParticipant) E).peer);
                } else if (!(E instanceof qnb)) {
                    return;
                } else {
                    j = ((qnb) E).user_id;
                }
                if (j == 0 || j == eVar.getUserConfig().e()) {
                    return;
                }
                eVar.presentFragment(new ProfileActivity(s98.i(j, "user_id"), null));
                return;
            }
            return;
        }
        if (i2 == 6) {
            if (view instanceof fl6) {
                Bundle bundle = new Bundle();
                bundle.putLongArray("result", new long[]{ygaVar.I.F()});
                ue5 ue5Var = new ue5(bundle);
                ue5Var.a0 = new jfa(ygaVar);
                eVar.presentFragment(ue5Var);
                return;
            }
            if (view instanceof ww8) {
                jlb chat = ((ww8) view).getChat();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", chat.id);
                if (eVar.getMessagesController().C(bundle2, eVar, null, null)) {
                    if (!chat.forum) {
                        eVar.presentFragment(new ku1(bundle2));
                        return;
                    } else {
                        HashSet hashSet = n6f.v1;
                        eVar.presentFragment(n6f.N0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle2));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 1 && (view instanceof aea)) {
            ygaVar.T0(i, view, ((aea) view).getMessage(), ffaVar.y);
            return;
        }
        if (i2 == 3 && (view instanceof dea)) {
            ygaVar.T0(i, view, ((dea) view).getMessage(), ffaVar.y);
            return;
        }
        if ((i2 == 2 || i2 == 4) && (view instanceof wda)) {
            ygaVar.T0(i, view, ((wda) view).getMessage(), ffaVar.y);
            return;
        }
        if (i2 == 5 && (view instanceof ew2)) {
            ygaVar.T0(i, view, (n57) ((ew2) view).getParentObject(), ffaVar.y);
            return;
        }
        if (i2 == 0 && (view instanceof bha)) {
            final bha bhaVar = (bha) view;
            n57 messageObject = bhaVar.getMessageObject();
            if (messageObject != null && messageObject.C4()) {
                if (eVar != null) {
                    final int currentAccount = eVar.getCurrentAccount();
                    final rd7 w1 = rd7.w1(currentAccount);
                    final bf bfVar = new bf(3, null, context);
                    bfVar.r(200L);
                    w1.T0(new xjf() { // from class: vea
                        @Override // xjf
                        public final void a(Object obj) {
                            yga ygaVar2 = yga.this;
                            bf bfVar2 = bfVar;
                            final rd7 rd7Var = w1;
                            final Context context2 = context;
                            final bha bhaVar2 = bhaVar;
                            final float f3 = f;
                            final float f4 = f2;
                            final int i3 = currentAccount;
                            final eed eedVar = (eed) obj;
                            bfVar2.b(200L);
                            final boolean z2 = rd7Var.r4.l.f && !TextUtils.isEmpty((String) rd7Var.r4.h3.g);
                            boolean z3 = (eedVar == null || !eedVar.sensitive_can_change) && z2;
                            final boolean[] zArr = new boolean[1];
                            FrameLayout frameLayout = new FrameLayout(context2);
                            if (z2) {
                                zArr[0] = true;
                            } else if (eedVar != null && eedVar.sensitive_can_change) {
                                e eVar2 = ygaVar2.k1;
                                gg2 gg2Var = new gg2(1, eVar2 == null ? null : eVar2.getResourceProvider(), context2);
                                gg2Var.setBackground(eve.L0(false));
                                gg2Var.e(md6.M0(2131748088, null), "", zArr[0], false, false);
                                gg2Var.setPadding(md6.a0 ? pm.M(16.0f) : pm.M(8.0f), 0, md6.a0 ? pm.M(8.0f) : pm.M(16.0f), 0);
                                frameLayout.addView(gg2Var, f2i.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                gg2Var.setOnClickListener(new kf(zArr, (byte) 14));
                            }
                            e eVar3 = ygaVar2.k1;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar3 == null ? null : eVar3.getResourceProvider(), context2);
                            alertDialog$Builder.a.V = md6.M0(2131748079, null);
                            alertDialog$Builder.a.X = md6.M0(z3 ? 2131748081 : 2131748082, null);
                            alertDialog$Builder.n(frameLayout);
                            alertDialog$Builder.a.K = (byte) 9;
                            alertDialog$Builder.g(md6.M0(z3 ? 2131748080 : 2131752532, null), null);
                            if (!z3) {
                                alertDialog$Builder.j(md6.M0(2131748087, null), new te() { // from class: zea
                                    @Override // te
                                    public final void r(bf bfVar3, int i4) {
                                        eed eedVar2;
                                        pv5 pv5Var = new pv5(bha.this, f3, f4, (byte) 1);
                                        if (!zArr[0]) {
                                            pv5Var.a(Boolean.FALSE);
                                            return;
                                        }
                                        if (!z2 && ((eedVar2 = eedVar) == null || !eedVar2.sensitive_can_change)) {
                                            pv5Var.a(Boolean.TRUE);
                                            return;
                                        }
                                        e T = LaunchActivity.T();
                                        ThemeActivity.Q0(i3, T == null ? null : T.getResourceProvider(), new qe9(rd7Var, pv5Var, (byte) 11), context2);
                                    }
                                });
                            }
                            e eVar4 = ygaVar2.k1;
                            if (eVar4 == null || eVar4.getContext() == null) {
                                alertDialog$Builder.o();
                            } else {
                                ygaVar2.k1.showDialog(alertDialog$Builder.a);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            n57 n57Var = bhaVar.n;
            if (n57Var != null && n57Var.E2() && bhaVar.m0 == 0.0f && !bhaVar.n.P0) {
                bhaVar.n(f, f2);
                return;
            } else {
                if (messageObject != null) {
                    ygaVar.T0(i, view, messageObject, ffaVar.y);
                    return;
                }
                return;
            }
        }
        if (yga.n0(i2) && (view instanceof bha)) {
            n57 messageObject2 = ((bha) view).getMessageObject();
            if (messageObject2 != null) {
                ygaVar.T0(i, view, messageObject2, ffaVar.y);
                return;
            }
            return;
        }
        int i3 = ffaVar.y;
        if (i3 == 10) {
            if (((view instanceof ww8) || f2 < pm.M(60.0f)) && i >= 0 && i < ((ArrayList) ci1Var.f).size()) {
                Bundle bundle3 = new Bundle();
                TLObject tLObject = (TLObject) ((ArrayList) ci1Var.f).get(i);
                if (tLObject instanceof jlb) {
                    bundle3.putLong("chat_id", ((jlb) tLObject).id);
                } else if (!(tLObject instanceof w8d)) {
                    return;
                } else {
                    bundle3.putLong("user_id", ((w8d) tLObject).id);
                }
                eVar.presentFragment(new ku1(bundle3));
                return;
            }
            return;
        }
        if (i3 == 11) {
            if (ffaVar.h.getAdapter() != ngaVar) {
                if (ygaVar.r1) {
                    if (mgaVar.w.H == 0) {
                        mgaVar.E(view);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (i < 0 || i >= mgaVar.f.size()) {
                    return;
                }
                gt9 gt9Var = (gt9) mgaVar.f.get(i);
                bundle4.putLong("user_id", eVar.getUserConfig().e());
                bundle4.putInt("chatMode", 3);
                ku1 ku1Var = new ku1(bundle4);
                ku1Var.w4 = gt9Var.a;
                eVar.presentFragment(ku1Var);
                return;
            }
            if (i >= 0) {
                ArrayList arrayList = ngaVar.e;
                ArrayList arrayList2 = ngaVar.f;
                int size = arrayList.size();
                ArrayList arrayList3 = ngaVar.e;
                if (i < size) {
                    gt9 gt9Var2 = (gt9) arrayList3.get(i);
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("user_id", eVar.getUserConfig().e());
                    bundle5.putInt("chatMode", 3);
                    ku1 ku1Var2 = new ku1(bundle5);
                    ku1Var2.w4 = gt9Var2.a;
                    eVar.presentFragment(ku1Var2);
                    return;
                }
                int size2 = i - arrayList3.size();
                if (size2 < arrayList2.size()) {
                    n57 n57Var2 = (n57) arrayList2.get(size2);
                    Bundle bundle6 = new Bundle();
                    bundle6.putLong("user_id", eVar.getUserConfig().e());
                    bundle6.putInt("message_id", n57Var2.j1());
                    lfa lfaVar = new lfa(ygaVar, bundle6, size2);
                    lfaVar.k8 = n57Var2.j1();
                    eVar.presentFragment(lfaVar);
                    return;
                }
                return;
            }
            return;
        }
        if (i3 == 15 && (view instanceof nb2)) {
            nb2 nb2Var = (nb2) view;
            n57 messageObject3 = nb2Var.getMessageObject();
            ffaVar.h.I0();
            int currentAccount2 = eVar.getCurrentAccount();
            rd7 messagesController = eVar.getMessagesController();
            long j2 = this.b;
            jlb O0 = messagesController.O0(Long.valueOf(j2));
            uv5 I = uv5.I(ffaVar, aveVar, nb2Var);
            if (eVar.getItemOptionsGlassColors() != null) {
                rm0 itemOptionsGlassColors = eVar.getItemOptionsGlassColors();
                I.x = itemOptionsGlassColors;
                I.v = itemOptionsGlassColors != null;
                if (itemOptionsGlassColors != null) {
                    I.s = (short) 26;
                }
            }
            I.u0 = true;
            I.Y(messageObject3.c4() ? 5 : 3);
            I.b(R.drawable.msg_message, md6.M0(2131754873, null), new ft9((Object) ygaVar, j2, (Object) messageObject3, (byte) 1), false);
            if (messageObject3.D == 17) {
                fec s1 = n57.s1(messageObject3.k);
                if (s1 instanceof bfc) {
                    z = ((bfc) s1).poll.closed;
                    if (!z) {
                        if (messageObject3.D()) {
                            I.b(R.drawable.msg_unvote, md6.M0(2131743175, null), new wea(ygaVar, aveVar, currentAccount2, messageObject3), false);
                        }
                        if (!n57.z3(messageObject3.k) && ((messageObject3.b4() && (!lc2.T(O0) || O0.megagroup)) || (lc2.T(O0) && !O0.megagroup && (O0.creator || ((klbVar = O0.admin_rights) != null && klbVar.edit_messages))))) {
                            I.b(R.drawable.msg_pollstop, md6.M0(messageObject3.p4() ? 2131744209 : 2131744214, null), new wea(ygaVar, aveVar, messageObject3, currentAccount2), false);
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

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        fq7 fq7Var = this.c;
        switch (b) {
            case 0:
                ((ku1) fq7Var).Q9((cwb) obj3, (n57) obj2, (String) obj, this.b);
                break;
            case 3:
                ((bta) fq7Var).i1(this.b, ((ird[]) obj3)[0], ((long[]) obj2)[0], bfVar.h(i, true, true), (mz4) obj);
                break;
            default:
                c8f c8fVar = (c8f) fq7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                ud udVar = (ud) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 >= size) {
                        c8fVar.o0.addAll(hashSet);
                        c8fVar.n();
                        d41.b0(c8fVar.s).U(md6.J0(hashSet.size(), "TopicsDeleted"), false, new n29((Object) c8fVar, (Object) hashSet, (Object) arrayList, j, (byte) 18), new qwe(c8fVar, arrayList, udVar)).j();
                        bfVar.dismiss();
                        break;
                    } else {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            c8fVar.k(0L, false);
                        }
                    }
                }
        }
    }

    public /* synthetic */ cp1(bta btaVar, long j, ird[] irdVarArr, long[] jArr, mz4 mz4Var) {
        this.a = (byte) 3;
        this.c = btaVar;
        this.b = j;
        this.d = irdVarArr;
        this.e = jArr;
        this.f = mz4Var;
    }

    public /* synthetic */ cp1(c8f c8fVar, ArrayList arrayList, long j, HashSet hashSet, ud udVar) {
        this.a = (byte) 4;
        this.c = c8fVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = udVar;
    }

    public /* synthetic */ cp1(ku1 ku1Var, cwb cwbVar, n57 n57Var, String str, long j) {
        this.a = (byte) 0;
        this.c = ku1Var;
        this.d = cwbVar;
        this.e = n57Var;
        this.f = str;
        this.b = j;
    }

    @Override // p79
    public final void q(View view, float f, float f2) {
    }
}
