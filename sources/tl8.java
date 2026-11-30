// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class tl8 extends fc2 {
    public final /* synthetic */ byte Md;
    public final /* synthetic */ int Nd;
    public final /* synthetic */ int Od;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tl8(Context context, int i, trb trbVar, int i2, int i3, byte b) {
        super(context, i, false, null, trbVar);
        this.Md = b;
        this.Nd = i2;
        this.Od = i3;
    }

    @Override // fc2
    public final void j1(Canvas canvas) {
        switch (this.Md) {
            case 0:
                this.S4 = 0;
                this.T4 = this.Q4.size() - 1;
                super.j1(canvas);
                break;
            default:
                this.S4 = 0;
                this.T4 = this.Q4.size() - 1;
                super.j1(canvas);
                break;
        }
    }

    @Override // fc2, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.Md) {
            case 0:
                setMeasuredDimension(this.Nd, this.Od);
                break;
            default:
                setMeasuredDimension(this.Nd, this.Od);
                break;
        }
    }

    @Override // fc2, android.view.View
    public final void setPressed(boolean z) {
        byte b = this.Md;
    }

    private final void h4(boolean z) {
    }

    private final void i4(boolean z) {
    }
}
