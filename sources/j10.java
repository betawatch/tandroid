// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class j10 implements znb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ j10(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // znb
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return r10.e(context);
            case 1:
                return new te3(context, new nd3());
            case 2:
                return new ye3(context);
            case 3:
                return new te3(context, new nd3());
            case 4:
                return new vf3(context, new kjf((byte) 13));
            default:
                return uc3.d(context);
        }
    }
}
