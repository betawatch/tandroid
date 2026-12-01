// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
