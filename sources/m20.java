// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class m20 implements hyb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ m20(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // hyb
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return z20.e(context);
            case 1:
                return new uh3(context, new pg3());
            case 2:
                return new ai3(context);
            case 3:
                return new uh3(context, new pg3());
            case 4:
                return new aj3(context);
            default:
                return pf3.d(context);
        }
    }
}
