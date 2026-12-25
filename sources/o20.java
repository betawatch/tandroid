// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class o20 implements oyb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ o20(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // oyb
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return b30.e(context);
            case 1:
                return new bi3(context, new wg3());
            case 2:
                return new ii3(context);
            case 3:
                return new bi3(context, new wg3());
            case 4:
                return new ij3(context);
            default:
                return wf3.d(context);
        }
    }
}
