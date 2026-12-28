// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class s91 extends FrameLayout {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ uv7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s91(uv7 uv7Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.c = uv7Var;
        this.b = -1;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.a;
        uv7 uv7Var = this.c;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int measuredWidth = (getMeasuredWidth() + getMeasuredHeight()) << 16;
                if (this.b != measuredWidth) {
                    this.b = measuredWidth;
                    ((da1) uv7Var).P.f();
                    break;
                }
                break;
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                int i5 = i4 - i2;
                int i6 = this.b;
                if (i6 != -1 && Math.abs(i6 - i5) > nm.M(20.0f)) {
                    ((lf2) uv7Var).b.E0(r1.Z - 1);
                }
                this.b = i5;
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                Point point = nm.q;
                int i7 = point.x + point.y;
                int i8 = this.b;
                if (i8 > 0 && i8 != i7) {
                    setVisibility(8);
                    rh5 rh5Var = (rh5) uv7Var;
                    rh5Var.y = false;
                    rh5Var.a();
                }
                this.b = i7;
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 2:
                super.setVisibility(i);
                if (i == 8) {
                    this.b = -1;
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s91(da1 da1Var, Context context) {
        super(context);
        this.a = (byte) 0;
        this.c = da1Var;
    }
}
