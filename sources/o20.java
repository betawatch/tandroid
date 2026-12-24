// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class o20 implements vzb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ o20(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // vzb
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return b30.e(context);
            case 1:
                return new di3(context, new yg3());
            case 2:
                return new ki3(context);
            case 3:
                return new di3(context, new yg3());
            case 4:
                return new kj3(context);
            default:
                return yf3.d(context);
        }
    }
}
