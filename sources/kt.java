// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class kt implements in9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r28 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ kt(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (r28) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // in9
    public final void d(int i, View view) {
        qka qkaVar;
        TLRPC.User user;
        TLRPC.WebPage webPage;
        byte b = this.a;
        byte b2 = 20;
        byte b3 = 3;
        byte b4 = 2;
        Object obj = this.c;
        Object obj2 = this.d;
        r28 r28Var = this.b;
        boolean z = false;
        z = false;
        byte b5 = 1;
        switch (b) {
            case 0:
                qt qtVar = (qt) r28Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                pt ptVar = (pt) view;
                if6 if6Var = (if6) qtVar.i3.get(i);
                if (!if6Var.e || yuc.n()) {
                    if (!dff.a(if6Var)) {
                        nt ntVar = new nt(context);
                        ntVar.a = i;
                        qtVar.j3.v0(ntVar);
                        dff.b(if6Var);
                        int i2 = pt.h;
                        ptVar.b(true, true);
                        for (int i3 = 0; i3 < qtVar.getChildCount(); i3++) {
                            pt ptVar2 = (pt) qtVar.getChildAt(i3);
                            if (ptVar2 != ptVar) {
                                ptVar2.b(false, true);
                            }
                        }
                        v28.e().k(v28.Y4, 5, if6Var);
                        break;
                    }
                } else {
                    eVar.showDialog(new a19(eVar, 10, true));
                    break;
                }
                break;
            case 1:
                e85 e85Var = (e85) r28Var;
                LinkedHashMap linkedHashMap = e85Var.Y1;
                c85 c85Var = (c85) obj;
                a85 a85Var = (a85) obj2;
                yz0 yz0Var = e85Var.c;
                yrc G = e85Var.h2.G(i - 1);
                if (G != null) {
                    if (G.d != 1 || G.a != 3) {
                        if (c85Var != null) {
                            if (G.J(b85.class)) {
                                e85Var.e1(G.d);
                                break;
                            } else {
                                Object obj3 = G.H;
                                if (obj3 instanceof TLRPC.User) {
                                    e85Var.e1(((TLRPC.User) obj3).id);
                                    break;
                                } else if (obj3 instanceof TLRPC.Chat) {
                                    e85Var.e1(-((TLRPC.Chat) obj3).id);
                                    break;
                                }
                            }
                        } else {
                            Object obj4 = G.H;
                            if (obj4 instanceof TLRPC.User) {
                                if (a85Var != null) {
                                    TLRPC.User user2 = (TLRPC.User) obj4;
                                    un9 un9Var = e85Var.m1;
                                    if (linkedHashMap.remove(Long.valueOf(user2.id)) == null) {
                                        int size = linkedHashMap.size();
                                        e85Var.T1.getClass();
                                        if (size >= 10) {
                                            new b61(yz0Var, e85Var.K0).Q(R.raw.chats_infotip, 36, uo6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
                                            try {
                                                yz0Var.performHapticFeedback(3, 2);
                                                break;
                                            } catch (Exception unused) {
                                                return;
                                            }
                                        } else {
                                            linkedHashMap.put(Long.valueOf(user2.id), user2);
                                        }
                                    }
                                    boolean containsKey = linkedHashMap.containsKey(Long.valueOf(user2.id));
                                    for (int i4 = 0; i4 < e85Var.h2.H.size(); i4++) {
                                        yrc G2 = e85Var.h2.G(i4);
                                        if (G2 != null && (G2.H instanceof TLRPC.User) && G2.y == user2.id) {
                                            G2.e = containsKey;
                                        }
                                    }
                                    for (int i5 = 0; i5 < un9Var.getChildCount(); i5++) {
                                        View childAt = un9Var.getChildAt(i5);
                                        if ((childAt instanceof qka) && (user = (qkaVar = (qka) childAt).getUser()) != null && user.id == user2.id) {
                                            qkaVar.c(containsKey, true);
                                        }
                                    }
                                    d81 d81Var = e85Var.Z1;
                                    if (d81Var != null) {
                                        d81Var.c(linkedHashMap.size(), true);
                                        d81Var.setEnabled(!linkedHashMap.isEmpty());
                                        break;
                                    }
                                } else {
                                    TLRPC.User user3 = (TLRPC.User) obj4;
                                    cn.x1(e85Var.o2);
                                    if (e85Var.R1) {
                                        ohb ohbVar = new ohb(e85Var.getContext(), e85Var.K0, user3, new t75(e85Var, b5));
                                        if (!cn.S1()) {
                                            ohbVar.U(e85Var.i1);
                                        }
                                        ohbVar.show();
                                        break;
                                    } else if (lvc.b(user3.id)) {
                                        y50.w(uo6.a0(null, null, 2131743191, im3.s(user3.id)), new b61(yz0Var, e85Var.K0), R.raw.error, 36);
                                        break;
                                    } else {
                                        b95 b95Var = new b95(e85Var.getContext(), e85Var.a, user3.id, mq0.d(mq0.c(1, e85Var.g2)), new u75(e85Var, false ? (byte) 1 : (byte) 0));
                                        long j = user3.id;
                                        im0 im0Var = e85Var.S1;
                                        if (im0Var != null && im0Var.a(j)) {
                                            z = true;
                                        }
                                        b95Var.W0(z);
                                        b95Var.show();
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        el.l(e85Var.getContext(), uo6.M0(2131751161, null), uo6.M0(2131751166, null), null, new u75(e85Var, b4), new t75(e85Var, b3), false, false, e85Var.K0).v1();
                        break;
                    }
                }
                break;
            case 2:
                yk8 yk8Var = (yk8) r28Var;
                nm6 nm6Var = (nm6) view;
                sm6 sm6Var = nm6Var.O;
                d76 I = d76.I((cvb) obj, new ab3(), view);
                I.p(15, -1, uo6.a0(null, null, 2131748447, uo6.x(sm6Var.d, true)));
                I.k();
                I.b(R.drawable.msg_openprofile, uo6.M0(2131747351, null), new mc6((nvb) obj2, sm6Var, (byte) 19), false);
                I.l(R.drawable.msg_copy, uo6.M0(2131751690, null), new mc6(yk8Var, nm6Var, (byte) 20), !sm6Var.e);
                I.l(R.drawable.msg_delete, uo6.M0(2131751521, null), new mc6(yk8Var, sm6Var, (byte) 21), yk8Var.Q == yuc.h(yk8Var.R).e() || yk8Var.e());
                I.c0();
                break;
            case 3:
                ((sb9) r28Var).w0((Context) obj2, (String) obj, view, i);
                break;
            case 4:
                cja cjaVar = (cja) r28Var;
                cxc cxcVar = (cxc) obj;
                ab3 ab3Var = (ab3) obj2;
                if (view instanceof vwa) {
                    qh7 message = ((vwa) view).getMessage();
                    if (message != null) {
                        gx3.q(cjaVar.a).v(cjaVar);
                        if (cjaVar.a2 != null) {
                            mk4.I(cjaVar.a).g(cjaVar.a2.I0());
                            cjaVar.a2 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String W0 = message.W0();
                            if (!TextUtils.isEmpty(W0)) {
                                cjaVar.a2 = message;
                                gx3.q(cjaVar.a).a(W0, message, cjaVar);
                                mk4.I(cjaVar.a).a0(message.I0(), message, 1, 0);
                                break;
                            }
                        } else {
                            cjaVar.Z1.a(message);
                            cja cjaVar2 = cjaVar.U1;
                            if (cjaVar2 != null) {
                                cjaVar2.dismiss();
                            }
                            cjaVar.dismiss();
                            break;
                        }
                    }
                } else {
                    yrc G3 = cjaVar.i2.G(i - 1);
                    if (G3 != null) {
                        int i6 = G3.d;
                        if (i6 == 1) {
                            new cja(cjaVar.getContext(), true, cjaVar, cxcVar, ab3Var).show();
                            break;
                        } else if (i6 == 2) {
                            cjaVar.Y1.b();
                            break;
                        } else if (i6 == 3) {
                            cjaVar.Y0();
                            break;
                        } else if (i6 == 4) {
                            cjaVar.X0();
                            break;
                        }
                    }
                }
                break;
            default:
                srb srbVar = (srb) r28Var;
                Context context2 = (Context) obj2;
                jub jubVar = (jub) obj;
                t04 t04Var = srbVar.T1;
                t04 t04Var2 = srbVar.S1;
                yrc G4 = srbVar.R1.G(i - 1);
                if (G4 != null) {
                    if (G4.J(qrb.class) && (webPage = srbVar.a2) != null && !srb.X0(webPage)) {
                        mrb mrbVar = new mrb(context2, srbVar.a);
                        kj6 kj6Var = new kj6();
                        kj6Var.c = t04Var2.d.getText().toString();
                        kj6Var.b = srbVar.g2 ? t04Var.d.getText().toString() : null;
                        TLRPC.WebPage webPage2 = srbVar.a2;
                        kj6Var.d = webPage2;
                        kj6Var.e = srbVar.i2;
                        kj6Var.f = srbVar.h2;
                        yw9 yw9Var = new yw9(srbVar, b2);
                        mrbVar.K = kj6Var;
                        int i7 = (webPage2 == null || (webPage2.photo == null && !qh7.W4(webPage2.document))) ? 8 : 0;
                        ri7 ri7Var = mrbVar.y;
                        ri7Var.setVisibility(i7);
                        mrbVar.f.b(mrbVar.a, kj6Var, false);
                        mrbVar.x.a(!kj6Var.f, false);
                        ri7Var.a(!kj6Var.e, false);
                        mrbVar.L = yw9Var;
                        mrbVar.e.setImageDrawable(new rs5(jubVar, (byte) 7));
                        mrbVar.show();
                        break;
                    } else if (G4.d == 2 && (view instanceof a4c)) {
                        boolean z2 = !srbVar.g2;
                        srbVar.g2 = z2;
                        ((a4c) view).setChecked(z2);
                        srbVar.R1.O(true);
                        if (srbVar.g2) {
                            t04Var.requestFocus();
                            break;
                        } else {
                            t04Var2.requestFocus();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ kt(r28 r28Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = r28Var;
        this.d = context;
        this.c = obj;
    }
}
