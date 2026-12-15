// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class dr8 extends yd2 {
    public final /* synthetic */ byte je;
    public final /* synthetic */ int ke;
    public final /* synthetic */ int le;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dr8(Context context, int i, ayb aybVar, int i2, int i3, byte b) {
        super(context, i, false, null, aybVar);
        this.je = b;
        this.ke = i2;
        this.le = i3;
    }

    @Override // yd2
    public final void i1(Canvas canvas) {
        switch (this.je) {
            case 0:
                this.V4 = 0;
                this.W4 = this.T4.size() - 1;
                super.i1(canvas);
                break;
            default:
                this.V4 = 0;
                this.W4 = this.T4.size() - 1;
                super.i1(canvas);
                break;
        }
    }

    @Override // yd2, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.je) {
            case 0:
                setMeasuredDimension(this.ke, this.le);
                break;
            default:
                setMeasuredDimension(this.ke, this.le);
                break;
        }
    }

    @Override // yd2, android.view.View
    public final void setPressed(boolean z) {
        byte b = this.je;
    }

    private final void m4(boolean z) {
    }

    private final void n4(boolean z) {
    }
}
