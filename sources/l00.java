// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class l00 implements okb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ l00(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // okb
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return t00.e(context);
            case 1:
                return new pd3(context, new jc3());
            case 2:
                return new ud3(context);
            case 3:
                return new pd3(context, new jc3());
            case 4:
                return new se3(context, new wff((byte) 13));
            default:
                return rb3.d(context);
        }
    }
}
