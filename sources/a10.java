// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class a10 implements mib {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ a10(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // mib
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return i10.e(context);
            case 1:
                return new rd3(context, new lc3());
            case 2:
                return new wd3(context);
            case 3:
                return new rd3(context, new lc3());
            case 4:
                return new ue3(context, new odf((byte) 13));
            default:
                return tb3.d(context);
        }
    }
}
