// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class l00 implements pkb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ l00(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // pkb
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
                return new se3(context, new xff((byte) 13));
            default:
                return rb3.d(context);
        }
    }
}
