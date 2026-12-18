// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class o10 implements sxb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ o10(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // sxb
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return a20.e(context);
            case 1:
                return new zg3(context, new uf3());
            case 2:
                return new gh3(context);
            case 3:
                return new zg3(context, new uf3());
            case 4:
                return new fi3(context);
            default:
                return ve3.d(context);
        }
    }
}
