// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class i10 implements vnb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ i10(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // vnb
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return q10.e(context);
            case 1:
                return new re3(context, new ld3());
            case 2:
                return new we3(context);
            case 3:
                return new re3(context, new ld3());
            case 4:
                return new uf3(context, new cjf((byte) 13));
            default:
                return sc3.d(context);
        }
    }
}
