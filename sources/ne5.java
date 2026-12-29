// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ne5 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ax7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLMethod g;

    public /* synthetic */ ne5(og5 og5Var, long j, ze[] zeVarArr, k2d k2dVar, boolean z, dbe dbeVar) {
        this.d = og5Var;
        this.b = j;
        this.e = zeVarArr;
        this.f = k2dVar;
        this.c = z;
        this.g = dbeVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        TLMethod tLMethod = this.g;
        Object obj = this.f;
        Object obj2 = this.e;
        ax7 ax7Var = this.d;
        switch (b) {
            case 0:
                og5 og5Var = (og5) ax7Var;
                ze[] zeVarArr = (ze[]) obj2;
                k2d k2dVar = (k2d) obj;
                dbe dbeVar = (dbe) tLMethod;
                long j = this.b;
                if (tLObject == null) {
                    nm.h3(new mu0(og5Var, zeVarArr, this.c, tL_error, j, dbeVar));
                    break;
                } else {
                    mk7.w1(og5Var.m1.a).d4((y1d) tLObject, false);
                    nm.h3(new qh7((Object) og5Var, j, (Object) zeVarArr, (Object) k2dVar, (byte) 11));
                    break;
                }
            default:
                mk7 mk7Var = (mk7) ax7Var;
                a21 a21Var = (a21) obj2;
                e eVar = (e) obj;
                ftd ftdVar = (ftd) tLMethod;
                if (tL_error != null) {
                    nm.h3(new li7((Object) mk7Var, (Object) tL_error, (Object) eVar, (Object) ftdVar, this.c, (byte) 0));
                    break;
                } else {
                    mk7Var.d4((y1d) tLObject, false);
                    nm.i3(new ki7(mk7Var, this.b, (byte) 18), 1000L);
                    if (a21Var != null) {
                        nm.h3(a21Var);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ne5(mk7 mk7Var, long j, a21 a21Var, e eVar, ftd ftdVar, boolean z) {
        this.d = mk7Var;
        this.b = j;
        this.e = a21Var;
        this.f = eVar;
        this.g = ftdVar;
        this.c = z;
    }
}
