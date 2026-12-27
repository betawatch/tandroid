// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class m20 implements ozb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ m20(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // ozb
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return z20.e(context);
            case 1:
                return new vh3(context, new qg3());
            case 2:
                return new bi3(context);
            case 3:
                return new vh3(context, new qg3());
            case 4:
                return new bj3(context);
            default:
                return qf3.d(context);
        }
    }
}
