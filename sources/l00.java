// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
