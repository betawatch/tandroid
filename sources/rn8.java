// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rn8 extends hc2 {
    public final /* synthetic */ byte Ye;
    public final /* synthetic */ int Ze;
    public final /* synthetic */ int af;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rn8(Context context, int i, wue wueVar, int i2, int i3, byte b) {
        super(context, i, false, null, wueVar);
        this.Ye = b;
        this.Ze = i2;
        this.af = i3;
    }

    @Override // hc2
    public final void l1(Canvas canvas) {
        switch (this.Ye) {
            case 0:
                this.Y4 = 0;
                this.Z4 = this.W4.size() - 1;
                super.l1(canvas);
                break;
            default:
                this.Y4 = 0;
                this.Z4 = this.W4.size() - 1;
                super.l1(canvas);
                break;
        }
    }

    @Override // hc2, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.Ye) {
            case 0:
                setMeasuredDimension(this.Ze, this.af);
                break;
            default:
                setMeasuredDimension(this.Ze, this.af);
                break;
        }
    }

    @Override // hc2, android.view.View
    public final void setPressed(boolean z) {
        byte b = this.Ye;
    }

    private final void E4(boolean z) {
    }

    private final void F4(boolean z) {
    }
}
