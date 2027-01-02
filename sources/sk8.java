// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sk8 extends nb2 {
    public final /* synthetic */ byte Ye;
    public final /* synthetic */ int Ze;
    public final /* synthetic */ int af;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sk8(Context context, int i, ave aveVar, int i2, int i3, byte b) {
        super(context, i, false, null, aveVar);
        this.Ye = b;
        this.Ze = i2;
        this.af = i3;
    }

    @Override // nb2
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

    @Override // nb2, android.view.View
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

    @Override // nb2, android.view.View
    public final void setPressed(boolean z) {
        byte b = this.Ye;
    }

    private final void E4(boolean z) {
    }

    private final void F4(boolean z) {
    }
}
