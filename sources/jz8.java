// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jz8 extends eg2 {
    public final /* synthetic */ byte Ke;
    public final /* synthetic */ int Le;
    public final /* synthetic */ int Me;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jz8(Context context, int i, h8c h8cVar, int i2, int i3, byte b) {
        super(context, i, false, null, h8cVar);
        this.Ke = b;
        this.Le = i2;
        this.Me = i3;
    }

    @Override // eg2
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

    @Override // eg2, android.view.View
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

    @Override // eg2, android.view.View
    public final void setPressed(boolean z) {
        byte b = this.Ke;
    }

    private final void A4(boolean z) {
    }

    private final void z4(boolean z) {
    }
}
