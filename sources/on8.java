// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class on8 extends ld2 {
    public final /* synthetic */ byte Pd;
    public final /* synthetic */ int Qd;
    public final /* synthetic */ int Rd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ on8(Context context, int i, stb stbVar, int i2, int i3, byte b) {
        super(context, i, false, null, stbVar);
        this.Pd = b;
        this.Qd = i2;
        this.Rd = i3;
    }

    @Override // ld2
    public final void j1(Canvas canvas) {
        switch (this.Pd) {
            case 0:
                this.V4 = 0;
                this.W4 = this.T4.size() - 1;
                super.j1(canvas);
                break;
            default:
                this.V4 = 0;
                this.W4 = this.T4.size() - 1;
                super.j1(canvas);
                break;
        }
    }

    @Override // ld2, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.Pd) {
            case 0:
                setMeasuredDimension(this.Qd, this.Rd);
                break;
            default:
                setMeasuredDimension(this.Qd, this.Rd);
                break;
        }
    }

    @Override // ld2, android.view.View
    public final void setPressed(boolean z) {
        byte b = this.Pd;
    }

    private final void i4(boolean z) {
    }

    private final void j4(boolean z) {
    }
}
