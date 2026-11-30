// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class a00 implements jjb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ a00(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // jjb
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return i00.e(context);
            case 1:
                return new vc3(context, new pb3());
            case 2:
                return new ad3(context);
            case 3:
                return new vc3(context, new pb3());
            case 4:
                return new xd3(context, new uef((byte) 13));
            default:
                return xa3.d(context);
        }
    }
}
