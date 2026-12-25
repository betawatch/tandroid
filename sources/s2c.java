// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class s2c extends dg2 {
    @Override // dg2
    public final void L3(qh7 qh7Var, lh7 lh7Var, boolean z, boolean z2, boolean z3) {
        xwa.y();
        try {
            M3(qh7Var, lh7Var, z, z2, z3, false);
        } finally {
            xwa.x();
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        xwa.y();
        try {
            super.draw(canvas);
        } finally {
            xwa.x();
        }
    }

    @Override // dg2
    public final int getParentWidth() {
        return k09.E(128.0f, cn.q.x, 2);
    }

    @Override // android.view.View
    public final boolean isPressed() {
        return false;
    }

    @Override // dg2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        xwa.y();
        try {
            super.onLayout(z, i, i2, i3, i4);
        } finally {
            xwa.x();
        }
    }

    @Override // dg2, android.view.View
    public final void onMeasure(int i, int i2) {
        xwa.y();
        try {
            super.onMeasure(i, i2);
        } finally {
            xwa.x();
        }
    }

    @Override // dg2
    public final void v4() {
    }
}
