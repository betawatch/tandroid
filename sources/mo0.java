// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class mo0 extends fg0 {
    public static final /* synthetic */ int w = 0;
    public byte s;

    public mo0(Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.d.setTypeface(ol.o());
    }

    @Override // fg0
    public final boolean b() {
        return !(this instanceof no0);
    }

    @Override // fg0
    public void d() {
        this.c.setLayoutParams(sye.d(40, 40.0f, (of6.a0 ? 5 : 3) | 16, 57.0f, 0.0f, 57.0f, 0.0f));
        boolean z = of6.a0;
        this.d.setLayoutParams(sye.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 109.0f, 0.0f, z ? 109.0f : 20.0f, 0.0f));
        boolean z2 = of6.a0;
        this.e.setLayoutParams(sye.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 109.0f, 0.0f, z2 ? 109.0f : 20.0f, 0.0f));
        this.f.setLayoutParams(sye.d(22, 22.0f, (of6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 15.0f, 0.0f));
    }

    public int getSelectedType() {
        return this.s;
    }
}
