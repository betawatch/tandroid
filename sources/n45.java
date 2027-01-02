// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class n45 implements RequestDelegate {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ n45(bf bfVar, l5 l5Var, lx5 lx5Var, long j, Context context, e eVar, int i, ylc ylcVar) {
        this.e = bfVar;
        this.f = l5Var;
        this.g = lx5Var;
        this.b = j;
        this.h = context;
        this.c = eVar;
        this.d = i;
        this.i = ylcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final bvb bvbVar) {
        byte b = this.a;
        Object obj = this.i;
        Object obj2 = this.h;
        Object obj3 = this.g;
        Object obj4 = this.c;
        Object obj5 = this.f;
        Object obj6 = this.e;
        switch (b) {
            case 0:
                final ConnectionsManager connectionsManager = (ConnectionsManager) obj6;
                final TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj5;
                final e eVar = (e) obj4;
                final ut0 ut0Var = (ut0) obj3;
                final s00 s00Var = (s00) obj2;
                final yyb yybVar = (yyb) obj;
                final long j = this.b;
                final int i = this.d;
                pm.h3(new Runnable() { // from class: o45
                    @Override // java.lang.Runnable
                    public final void run() {
                        bvb bvbVar2 = bvb.this;
                        ConnectionsManager connectionsManager2 = connectionsManager;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        e eVar2 = eVar;
                        long j2 = j;
                        ut0 ut0Var2 = ut0Var;
                        s00 s00Var2 = s00Var;
                        int i2 = i;
                        if (bvbVar2 == null) {
                            pje pjeVar = new pje();
                            pjeVar.ton = true;
                            pjeVar.peer = rd7.w1(i2).n1(yhf.h(i2).e());
                            pjeVar.tmp_password = ((ofd) tLObject).tmp_password;
                            connectionsManager2.sendRequest(pjeVar, new dt0(i2, ut0Var2, yybVar, twoStepVerificationActivity2, s00Var2, eVar2, j2));
                            return;
                        }
                        if ("SRP_ID_INVALID".equals(bvbVar2.text)) {
                            connectionsManager2.sendRequest(new ywd(), new p45(twoStepVerificationActivity2, eVar2, j2, ut0Var2, s00Var2, i2), 8);
                            return;
                        }
                        byte b2 = 0;
                        u45.a[i2] = false;
                        twoStepVerificationActivity2.B0();
                        if (u45.h(bvbVar2, twoStepVerificationActivity2)) {
                            return;
                        }
                        if (!"PASSWORD_MISSING".equals(bvbVar2.text)) {
                            if (!"PASSWORD_HASH_INVALID".equals(bvbVar2.text)) {
                                twoStepVerificationActivity2.finishFragment();
                            }
                            d41.c0(bvbVar2);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity2.getResourceProvider(), twoStepVerificationActivity2.getParentActivity());
                        String M0 = md6.M0(2131751220, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        bfVar.X = md6.M0(2131749162, null);
                        alertDialog$Builder.g(md6.M0(2131752532, null), null);
                        alertDialog$Builder.j(md6.M0(2131751214, null), new q45(twoStepVerificationActivity2, b2));
                        twoStepVerificationActivity2.showDialog(bfVar);
                    }
                });
                break;
            case 1:
                pm.h3(new it0((bf) obj6, tLObject, (l5) obj5, (lx5) obj3, this.b, (Context) obj2, (e) obj4, this.d, (ylc) obj));
                break;
            case 2:
                pm.h3(new it0((xjf) obj6, tLObject, this.d, (Context) obj5, (ave) obj4, (d41) obj3, (Boolean) obj2, this.b, (kw7) obj));
                break;
            default:
                Context context = (Context) obj6;
                ave aveVar = (ave) obj5;
                byte[] bArr = (byte[]) obj4;
                Runnable runnable = (Runnable) obj3;
                d41 d41Var = (d41) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (tLObject == null) {
                    if (bvbVar != null && "AD_EXPIRED".equalsIgnoreCase(bvbVar.text)) {
                        pm.i3(new cc9(runnable, d41Var, context, aveVar, (byte) 1), 200L);
                        break;
                    }
                } else if (!(tLObject instanceof rhd)) {
                    if (!(tLObject instanceof shd)) {
                        if (tLObject instanceof qhd) {
                            pm.i3(new ft8((Object) runnable, (Object) d41Var, this.d, (byte) 5), 200L);
                            break;
                        }
                    } else {
                        pm.i3(new cc9(runnable, d41Var, context, aveVar, (byte) 0), 200L);
                        break;
                    }
                } else {
                    pm.h3(new sh3((rhd) tLObject, context, aveVar, this.b, bArr, runnable, d41Var, runnable2, (byte) 1));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ n45(xjf xjfVar, int i, Context context, ave aveVar, d41 d41Var, Boolean bool, long j, kw7 kw7Var) {
        this.e = xjfVar;
        this.d = i;
        this.f = context;
        this.c = aveVar;
        this.g = d41Var;
        this.h = bool;
        this.b = j;
        this.i = kw7Var;
    }

    public /* synthetic */ n45(Context context, ave aveVar, long j, byte[] bArr, Runnable runnable, d41 d41Var, Runnable runnable2, int i) {
        this.e = context;
        this.f = aveVar;
        this.b = j;
        this.c = bArr;
        this.g = runnable;
        this.h = d41Var;
        this.i = runnable2;
        this.d = i;
    }

    public /* synthetic */ n45(ConnectionsManager connectionsManager, TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, ut0 ut0Var, s00 s00Var, int i, yyb yybVar) {
        this.e = connectionsManager;
        this.f = twoStepVerificationActivity;
        this.c = eVar;
        this.b = j;
        this.g = ut0Var;
        this.h = s00Var;
        this.d = i;
        this.i = yybVar;
    }
}
