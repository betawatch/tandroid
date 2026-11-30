// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class h54 implements zy8 {
    public final /* synthetic */ byte a;
    public final jj3 b;

    public /* synthetic */ h54(jj3 jj3Var, byte b) {
        this.a = b;
        this.b = jj3Var;
    }

    @Override // az8
    public final Object get() {
        byte b = this.a;
        jj3 jj3Var = this.b;
        switch (b) {
            case 0:
                return new g54((bz8) jj3Var.b);
            default:
                return new ec6((Context) jj3Var.b);
        }
    }
}
