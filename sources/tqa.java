// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class tqa {
    public final int a;
    public final int b;
    public final hpa c;
    public final /* synthetic */ uqa d;

    public tqa(uqa uqaVar, Context context, int i) {
        this.d = uqaVar;
        this.b = i;
        int i2 = uqaVar.d2;
        uqaVar.d2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new hpa(this, context, i);
    }
}
