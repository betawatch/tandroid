// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class jq8 extends vd2 {
    public final /* synthetic */ byte Nd;
    public final /* synthetic */ int Od;
    public final /* synthetic */ int Pd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jq8(Context context, int i, iwb iwbVar, int i2, int i3, byte b) {
        super(context, i, false, null, iwbVar);
        this.Nd = b;
        this.Od = i2;
        this.Pd = i3;
    }

    @Override // vd2
    public final void i1(Canvas canvas) {
        switch (this.Nd) {
            case 0:
                this.U4 = 0;
                this.V4 = this.S4.size() - 1;
                super.i1(canvas);
                break;
            default:
                this.U4 = 0;
                this.V4 = this.S4.size() - 1;
                super.i1(canvas);
                break;
        }
    }

    @Override // vd2, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.Nd) {
            case 0:
                setMeasuredDimension(this.Od, this.Pd);
                break;
            default:
                setMeasuredDimension(this.Od, this.Pd);
                break;
        }
    }

    @Override // vd2, android.view.View
    public final void setPressed(boolean z) {
        byte b = this.Nd;
    }

    private final void f4(boolean z) {
    }

    private final void g4(boolean z) {
    }
}
