// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ey8 extends vf2 {
    public final /* synthetic */ byte Ke;
    public final /* synthetic */ int Le;
    public final /* synthetic */ int Me;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ey8(Context context, int i, bqd bqdVar, int i2, int i3, byte b) {
        super(context, i, false, null, bqdVar);
        this.Ke = b;
        this.Le = i2;
        this.Me = i3;
    }

    @Override // vf2
    public final void l1(Canvas canvas) {
        switch (this.Ke) {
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

    @Override // vf2, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.Ke) {
            case 0:
                setMeasuredDimension(this.Le, this.Me);
                break;
            default:
                setMeasuredDimension(this.Le, this.Me);
                break;
        }
    }

    @Override // vf2, android.view.View
    public final void setPressed(boolean z) {
        byte b = this.Ke;
    }

    private final void A4(boolean z) {
    }

    private final void B4(boolean z) {
    }
}
