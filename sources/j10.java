// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class j10 implements rpb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ j10(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // rpb
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return q10.e(context);
            case 1:
                return new ff3(context, new zd3());
            case 2:
                return new kf3(context);
            case 3:
                return new ff3(context, new zd3());
            case 4:
                return new hg3(context, new glf((byte) 13));
            default:
                return gd3.d(context);
        }
    }
}
