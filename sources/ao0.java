// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class ao0 extends sf0 {
    public static final /* synthetic */ int w = 0;
    public byte s;

    public ao0(Context context, ysb ysbVar) {
        super(context, ysbVar);
        this.d.setTypeface(gl.o());
    }

    @Override // sf0
    public final boolean b() {
        return !(this instanceof bo0);
    }

    @Override // sf0
    public void d() {
        this.c.setLayoutParams(uxe.d(40, 40.0f, (ve6.a0 ? 5 : 3) | 16, 57.0f, 0.0f, 57.0f, 0.0f));
        boolean z = ve6.a0;
        this.d.setLayoutParams(uxe.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 109.0f, 0.0f, z ? 109.0f : 20.0f, 0.0f));
        boolean z2 = ve6.a0;
        this.e.setLayoutParams(uxe.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 109.0f, 0.0f, z2 ? 109.0f : 20.0f, 0.0f));
        this.f.setLayoutParams(uxe.d(22, 22.0f, (ve6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 15.0f, 0.0f));
    }

    public int getSelectedType() {
        return this.s;
    }
}
