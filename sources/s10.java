// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class s10 implements nib {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ s10(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // nib
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return f20.e(context);
            case 1:
                return new kd3(context, new fc3());
            case 2:
                return new qd3(context);
            case 3:
                return new kd3(context, new fc3());
            case 4:
                return new qe3(context);
            default:
                return fb3.d(context);
        }
    }
}
