// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ll6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ul6 b;
    public final /* synthetic */ cvb c;

    public /* synthetic */ ll6(ul6 ul6Var, cvb cvbVar, byte b) {
        this.a = b;
        this.b = ul6Var;
        this.c = cvbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final bvb bvbVar) {
        switch (this.a) {
            case 0:
                final ul6 ul6Var = this.b;
                ul6Var.getClass();
                final byte b = 0;
                final cvb cvbVar = this.c;
                pm.h3(new Runnable() { // from class: ml6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        cvb cvbVar2 = cvbVar;
                        TLObject tLObject2 = tLObject;
                        bvb bvbVar2 = bvbVar;
                        ul6 ul6Var2 = ul6Var;
                        switch (b2) {
                            case 0:
                                ul6Var2.getClass();
                                if (bvbVar2 == null) {
                                    cvb cvbVar3 = (cvb) tLObject2;
                                    ul6Var2.e = cvbVar3;
                                    nlb nlbVar = ul6Var2.d;
                                    if (nlbVar != null) {
                                        nlbVar.exported_invite = cvbVar3;
                                    }
                                    if (ul6Var2.getParentActivity() != null) {
                                        cvbVar2.revoked = true;
                                        pl6 t0 = ul6Var2.t0();
                                        ul6Var2.n0.add(0, cvbVar2);
                                        ul6Var2.v0(t0);
                                        sr2.u(null, 2131748759, d41.b0(ul6Var2), R.raw.linkbroken, 36);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ArrayList arrayList = ul6Var2.m0;
                                if (bvbVar2 == null) {
                                    if (tLObject2 instanceof ymd) {
                                        ymd ymdVar = (ymd) tLObject2;
                                        if (!ul6Var2.s0) {
                                            ul6Var2.e = ymdVar.new_invite;
                                        }
                                        cvbVar2.revoked = true;
                                        pl6 t02 = ul6Var2.t0();
                                        if (ul6Var2.s0 && ul6Var2.f == yhf.h(ul6Var2.getAccountInstance().a).e()) {
                                            arrayList.remove(cvbVar2);
                                            arrayList.add(0, ymdVar.new_invite);
                                        } else if (ul6Var2.e != null) {
                                            ul6Var2.e = ymdVar.new_invite;
                                        }
                                        ul6Var2.n0.add(0, cvbVar2);
                                        ul6Var2.v0(t02);
                                    } else {
                                        ul6Var2.w0.N(cvbVar2, tLObject2);
                                        nlb nlbVar2 = ul6Var2.d;
                                        if (nlbVar2 != null) {
                                            int i = nlbVar2.invitesCount - 1;
                                            nlbVar2.invitesCount = i;
                                            if (i < 0) {
                                                nlbVar2.invitesCount = 0;
                                            }
                                            ul6Var2.getMessagesStorage().C1(ul6Var2.d.invitesCount, ul6Var2.n);
                                        }
                                    }
                                    if (ul6Var2.getParentActivity() != null) {
                                        sr2.u(null, 2131748759, d41.b0(ul6Var2), R.raw.linkbroken, 36);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b2 = 1;
                final ul6 ul6Var2 = this.b;
                final cvb cvbVar2 = this.c;
                pm.h3(new Runnable() { // from class: ml6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        cvb cvbVar22 = cvbVar2;
                        TLObject tLObject2 = tLObject;
                        bvb bvbVar2 = bvbVar;
                        ul6 ul6Var22 = ul6Var2;
                        switch (b22) {
                            case 0:
                                ul6Var22.getClass();
                                if (bvbVar2 == null) {
                                    cvb cvbVar3 = (cvb) tLObject2;
                                    ul6Var22.e = cvbVar3;
                                    nlb nlbVar = ul6Var22.d;
                                    if (nlbVar != null) {
                                        nlbVar.exported_invite = cvbVar3;
                                    }
                                    if (ul6Var22.getParentActivity() != null) {
                                        cvbVar22.revoked = true;
                                        pl6 t0 = ul6Var22.t0();
                                        ul6Var22.n0.add(0, cvbVar22);
                                        ul6Var22.v0(t0);
                                        sr2.u(null, 2131748759, d41.b0(ul6Var22), R.raw.linkbroken, 36);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ArrayList arrayList = ul6Var22.m0;
                                if (bvbVar2 == null) {
                                    if (tLObject2 instanceof ymd) {
                                        ymd ymdVar = (ymd) tLObject2;
                                        if (!ul6Var22.s0) {
                                            ul6Var22.e = ymdVar.new_invite;
                                        }
                                        cvbVar22.revoked = true;
                                        pl6 t02 = ul6Var22.t0();
                                        if (ul6Var22.s0 && ul6Var22.f == yhf.h(ul6Var22.getAccountInstance().a).e()) {
                                            arrayList.remove(cvbVar22);
                                            arrayList.add(0, ymdVar.new_invite);
                                        } else if (ul6Var22.e != null) {
                                            ul6Var22.e = ymdVar.new_invite;
                                        }
                                        ul6Var22.n0.add(0, cvbVar22);
                                        ul6Var22.v0(t02);
                                    } else {
                                        ul6Var22.w0.N(cvbVar22, tLObject2);
                                        nlb nlbVar2 = ul6Var22.d;
                                        if (nlbVar2 != null) {
                                            int i = nlbVar2.invitesCount - 1;
                                            nlbVar2.invitesCount = i;
                                            if (i < 0) {
                                                nlbVar2.invitesCount = 0;
                                            }
                                            ul6Var22.getMessagesStorage().C1(ul6Var22.d.invitesCount, ul6Var22.n);
                                        }
                                    }
                                    if (ul6Var22.getParentActivity() != null) {
                                        sr2.u(null, 2131748759, d41.b0(ul6Var22), R.raw.linkbroken, 36);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                ul6 ul6Var3 = this.b;
                ul6Var3.getClass();
                pm.h3(new yh6(ul6Var3, bvbVar, this.c, (byte) 8));
                break;
        }
    }
}
