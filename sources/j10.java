// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class j10 implements tpb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ j10(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // tpb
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
                return new hg3(context, new ilf((byte) 13));
            default:
                return gd3.d(context);
        }
    }
}
