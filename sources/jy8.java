// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class jy8 extends dg2 {
    public final /* synthetic */ byte Ke;
    public final /* synthetic */ int Le;
    public final /* synthetic */ int Me;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jy8(Context context, int i, z6c z6cVar, int i2, int i3, byte b) {
        super(context, i, false, null, z6cVar);
        this.Ke = b;
        this.Le = i2;
        this.Me = i3;
    }

    @Override // dg2
    public final void k1(Canvas canvas) {
        switch (this.Ke) {
            case 0:
                this.Y4 = 0;
                this.Z4 = this.W4.size() - 1;
                super.k1(canvas);
                break;
            default:
                this.Y4 = 0;
                this.Z4 = this.W4.size() - 1;
                super.k1(canvas);
                break;
        }
    }

    @Override // dg2, android.view.View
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

    @Override // dg2, android.view.View
    public final void setPressed(boolean z) {
        byte b = this.Ke;
    }

    private final void A4(boolean z) {
    }

    private final void z4(boolean z) {
    }
}
