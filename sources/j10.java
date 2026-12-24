// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class j10 implements zrb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ j10(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // zrb
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return q10.e(context);
            case 1:
                return new bf3(context, new td3());
            case 2:
                return new gf3(context);
            case 3:
                return new bf3(context, new td3());
            case 4:
                return new eg3(context, new qof((byte) 13));
            default:
                return bd3.d(context);
        }
    }
}
