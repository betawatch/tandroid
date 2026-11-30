// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rq8 implements zy8 {
    public final /* synthetic */ byte a = 0;
    public final zy8 b;
    public final jj3 c;

    public rq8(jj3 jj3Var, zy8 zy8Var) {
        this.c = jj3Var;
        this.b = zy8Var;
    }

    @Override // az8
    public final Object get() {
        byte b = this.a;
        jj3 jj3Var = this.c;
        zy8 zy8Var = this.b;
        switch (b) {
            case 0:
                return new qq8((Context) jj3Var.b, (mfc) zy8Var.get());
            default:
                return new kc9((sr) zy8Var.get(), (vx2) jj3Var.b);
        }
    }

    public rq8(zy8 zy8Var, jj3 jj3Var) {
        this.b = zy8Var;
        this.c = jj3Var;
    }
}
