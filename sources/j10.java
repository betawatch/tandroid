// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class j10 implements gpb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ j10(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // gpb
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
                return new hg3(context, new ukf((byte) 13));
            default:
                return gd3.d(context);
        }
    }
}
