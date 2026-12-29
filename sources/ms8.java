// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ms8 extends pd2 {
    public final /* synthetic */ byte Ye;
    public final /* synthetic */ int Ze;
    public final /* synthetic */ int af;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ms8(Context context, int i, ule uleVar, int i2, int i3, byte b) {
        super(context, i, false, null, uleVar);
        this.Ye = b;
        this.Ze = i2;
        this.af = i3;
    }

    @Override // pd2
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

    @Override // pd2, android.view.View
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

    @Override // pd2, android.view.View
    public final void setPressed(boolean z) {
        byte b = this.Ye;
    }

    private final void E4(boolean z) {
    }

    private final void F4(boolean z) {
    }
}
