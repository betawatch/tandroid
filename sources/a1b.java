// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class a1b extends wf2 {
    public final /* synthetic */ byte Ke = 1;

    public /* synthetic */ a1b(Context context, int i) {
        super(context, i);
    }

    @Override // wf2
    public final void M3(vh7 vh7Var, qh7 qh7Var, boolean z, boolean z2, boolean z3) {
        switch (this.Ke) {
            case 1:
                pxa.y();
                try {
                    super.M3(vh7Var, qh7Var, z, z2, z3);
                    return;
                } finally {
                    pxa.x();
                }
            default:
                super.M3(vh7Var, qh7Var, z, z2, z3);
                return;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.Ke) {
            case 1:
                pxa.y();
                try {
                    super.draw(canvas);
                    return;
                } finally {
                    pxa.x();
                }
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override // wf2
    public final int getParentWidth() {
        int i;
        int M;
        switch (this.Ke) {
            case 1:
                if (getMeasuredWidth() != 0) {
                    i = getMeasuredWidth();
                    M = an.M(24.0f);
                } else {
                    i = an.q.x;
                    M = an.M(24.0f);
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

    @Override // wf2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.Ke) {
            case 1:
                pxa.y();
                try {
                    super.onLayout(z, i, i2, i3, i4);
                    return;
                } finally {
                    pxa.x();
                }
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override // wf2, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.Ke) {
            case 1:
                pxa.y();
                try {
                    super.onMeasure(i, i2);
                    return;
                } finally {
                    pxa.x();
                }
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public /* synthetic */ a1b(Context context, int i, boolean z, ta7 ta7Var, krd krdVar) {
        super(context, i, z, ta7Var, krdVar);
    }
}
