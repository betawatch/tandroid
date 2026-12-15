// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class j10 implements npb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ j10(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // npb
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return q10.e(context);
            case 1:
                return new ff3(context, new zd3());
            case 2:
                return new kf3(context);
            case 3:
                return new ff3(context, new zd3());
            case 4:
                return new hg3(context, new elf((byte) 13));
            default:
                return gd3.d(context);
        }
    }
}
