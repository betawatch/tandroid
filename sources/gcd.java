// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gcd implements mz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mcd b;

    public /* synthetic */ gcd(mcd mcdVar, byte b) {
        this.a = b;
        this.b = mcdVar;
    }

    @Override // mz3
    public final void a(g9b g9bVar, float f, float f2) {
        byte b = this.a;
        mcd mcdVar = this.b;
        switch (b) {
            case 0:
                mcdVar.C = f;
                mcdVar.a.invalidate();
                break;
            case 1:
                mcdVar.c0 = f;
                sk2 sk2Var = mcdVar.a;
                sk2Var.invalidate();
                if (sk2Var.getParent() instanceof View) {
                    ((View) sk2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                mcdVar.a0 = f;
                sk2 sk2Var2 = mcdVar.a;
                sk2Var2.invalidate();
                if (sk2Var2.getParent() instanceof View) {
                    ((View) sk2Var2.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
