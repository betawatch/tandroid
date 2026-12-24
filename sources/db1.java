// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class db1 extends FrameLayout {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ f38 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ db1(f38 f38Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.c = f38Var;
        this.b = -1;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.a;
        f38 f38Var = this.c;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int measuredWidth = (getMeasuredWidth() + getMeasuredHeight()) << 16;
                if (this.b != measuredWidth) {
                    this.b = measuredWidth;
                    ((ob1) f38Var).P.f();
                    break;
                }
                break;
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                int i5 = i4 - i2;
                int i6 = this.b;
                if (i6 != -1 && Math.abs(i6 - i5) > cn.M(20.0f)) {
                    ((di2) f38Var).b.E0(r1.Z - 1);
                }
                this.b = i5;
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                Point point = cn.q;
                int i7 = point.x + point.y;
                int i8 = this.b;
                if (i8 > 0 && i8 != i7) {
                    setVisibility(8);
                    fn5 fn5Var = (fn5) f38Var;
                    fn5Var.y = false;
                    fn5Var.a();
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
    public db1(ob1 ob1Var, Context context) {
        super(context);
        this.a = (byte) 0;
        this.c = ob1Var;
    }
}
