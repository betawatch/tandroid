// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class cr8 extends yd2 {
    public final /* synthetic */ byte je;
    public final /* synthetic */ int ke;
    public final /* synthetic */ int le;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cr8(Context context, int i, yxb yxbVar, int i2, int i3, byte b) {
        super(context, i, false, null, yxbVar);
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
