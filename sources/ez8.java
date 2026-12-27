// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ez8 extends wf2 {
    public final /* synthetic */ byte Ke;
    public final /* synthetic */ int Le;
    public final /* synthetic */ int Me;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ez8(Context context, int i, krd krdVar, int i2, int i3, byte b) {
        super(context, i, false, null, krdVar);
        this.Ke = b;
        this.Le = i2;
        this.Me = i3;
    }

    @Override // wf2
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

    @Override // wf2, android.view.View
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

    @Override // wf2, android.view.View
    public final void setPressed(boolean z) {
        byte b = this.Ke;
    }

    private final void A4(boolean z) {
    }

    private final void B4(boolean z) {
    }
}
