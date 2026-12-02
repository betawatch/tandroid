// default package

import android.view.Surface;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class dw9 implements ax9 {
    public final /* synthetic */ ow9 a;

    public dw9(ow9 ow9Var) {
        this.a = ow9Var;
    }

    @Override // ax9
    public final void a(int i, int i2) {
        ol.d3(new ut(this, i / i2, (byte) 4));
    }

    @Override // ax9
    public final boolean b() {
        return true;
    }

    @Override // ax9
    public final Surface getSurface() {
        return this.a.r0;
    }
}
