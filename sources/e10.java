// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class e10 implements dnb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ e10(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // dnb
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return m10.e(context);
            case 1:
                return new oe3(context, new id3());
            case 2:
                return new te3(context);
            case 3:
                return new oe3(context, new id3());
            case 4:
                return new rf3(context, new rif((byte) 13));
            default:
                return pc3.d(context);
        }
    }
}
