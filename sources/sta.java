// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class sta extends yd2 {
    public final /* synthetic */ byte ze = 1;

    public /* synthetic */ sta(Context context, int i) {
        super(context, i);
    }

    @Override // yd2
    public final void K3(fc7 fc7Var, ac7 ac7Var, boolean z, boolean z2, boolean z3) {
        switch (this.ze) {
            case 1:
                hqa.y();
                try {
                    super.K3(fc7Var, ac7Var, z, z2, z3);
                    return;
                } finally {
                    hqa.x();
                }
            default:
                super.K3(fc7Var, ac7Var, z, z2, z3);
                return;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.ze) {
            case 1:
                hqa.y();
                try {
                    super.draw(canvas);
                    return;
                } finally {
                    hqa.x();
                }
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override // yd2
    public final int getParentWidth() {
        int i;
        int M;
        switch (this.ze) {
            case 1:
                if (getMeasuredWidth() != 0) {
                    i = getMeasuredWidth();
                    M = bm.M(24.0f);
                } else {
                    i = bm.q.x;
                    M = bm.M(24.0f);
                }
                return i - M;
            default:
                return super.getParentWidth();
        }
    }

    @Override // android.view.View
    public final boolean isPressed() {
        byte b = this.ze;
        return false;
    }

    @Override // yd2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.ze) {
            case 1:
                hqa.y();
                try {
                    super.onLayout(z, i, i2, i3, i4);
                    return;
                } finally {
                    hqa.x();
                }
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override // yd2, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.ze) {
            case 1:
                hqa.y();
                try {
                    super.onMeasure(i, i2);
                    return;
                } finally {
                    hqa.x();
                }
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public /* synthetic */ sta(Context context, int i, boolean z, b57 b57Var, k0c k0cVar) {
        super(context, i, z, b57Var, k0cVar);
    }
}
