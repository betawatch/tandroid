// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class a00 implements cib {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ a00(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // cib
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return i00.e(context);
            case 1:
                return new sc3(context, new mb3());
            case 2:
                return new xc3(context);
            case 3:
                return new sc3(context, new mb3());
            case 4:
                return new ud3(context, new cdf((byte) 13));
            default:
                return ua3.d(context);
        }
    }
}
