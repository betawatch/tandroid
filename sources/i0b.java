// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class i0b extends dg2 {
    public final /* synthetic */ byte Ke = 1;

    public /* synthetic */ i0b(Context context, int i) {
        super(context, i);
    }

    @Override // dg2
    public final void L3(qh7 qh7Var, lh7 lh7Var, boolean z, boolean z2, boolean z3) {
        switch (this.Ke) {
            case 1:
                xwa.y();
                try {
                    M3(qh7Var, lh7Var, z, z2, z3, false);
                    return;
                } finally {
                    xwa.x();
                }
            default:
                super.L3(qh7Var, lh7Var, z, z2, z3);
                return;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.Ke) {
            case 1:
                xwa.y();
                try {
                    super.draw(canvas);
                    return;
                } finally {
                    xwa.x();
                }
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override // dg2
    public final int getParentWidth() {
        int i;
        int M;
        switch (this.Ke) {
            case 1:
                if (getMeasuredWidth() != 0) {
                    i = getMeasuredWidth();
                    M = cn.M(24.0f);
                } else {
                    i = cn.q.x;
                    M = cn.M(24.0f);
                }
                return i - M;
            default:
                return super.getParentWidth();
        }
    }

    @Override // android.view.View
    public final boolean isPressed() {
        byte b = this.Ke;
        return false;
    }

    @Override // dg2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.Ke) {
            case 1:
                xwa.y();
                try {
                    super.onLayout(z, i, i2, i3, i4);
                    return;
                } finally {
                    xwa.x();
                }
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override // dg2, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.Ke) {
            case 1:
                xwa.y();
                try {
                    super.onMeasure(i, i2);
                    return;
                } finally {
                    xwa.x();
                }
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public /* synthetic */ i0b(Context context, int i, boolean z, ma7 ma7Var, z6c z6cVar) {
        super(context, i, z, ma7Var, z6cVar);
    }
}
