// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nu1 implements phc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ugb b;
    public final /* synthetic */ View c;
    public final /* synthetic */ yx0 d;

    public /* synthetic */ nu1(yx0 yx0Var, ugb ugbVar, View view, byte b) {
        this.a = b;
        this.d = yx0Var;
        this.b = ugbVar;
        this.c = view;
    }

    @Override // phc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        ngb ngbVar = null;
        View view = this.c;
        ugb ugbVar = this.b;
        yx0 yx0Var = this.d;
        switch (b) {
            case 0:
                su1 su1Var = (su1) yx0Var;
                Runnable runnable = (Runnable) obj2;
                Long l = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    gl.d3(new xj1(su1Var, l, (byte) 23));
                    su1Var.dismiss();
                    ugbVar.Y(null);
                } else {
                    if ((view instanceof lja) && view.isAttachedToWindow()) {
                        ngbVar = pgb.b((lja) view);
                    }
                    ugbVar.Y(ngbVar);
                }
                gl.d3(runnable);
                break;
            default:
                wza wzaVar = (wza) yx0Var;
                Runnable runnable2 = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    gl.d3(new bca(wzaVar, l2, (byte) 17));
                    ugbVar.Y(null);
                    zxa zxaVar = wzaVar.Q2;
                    if (zxaVar != null) {
                        zxaVar.dismiss();
                        wzaVar.Q2 = null;
                    }
                } else {
                    if ((view instanceof lja) && view.isAttachedToWindow()) {
                        ngbVar = pgb.b((lja) view);
                    }
                    ugbVar.Y(ngbVar);
                }
                gl.d3(runnable2);
                break;
        }
    }
}
