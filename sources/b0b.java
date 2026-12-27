// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class b0b extends vf2 {
    public final /* synthetic */ byte Ke = 1;

    public /* synthetic */ b0b(Context context, int i) {
        super(context, i);
    }

    @Override // vf2
    public final void M3(hh7 hh7Var, ch7 ch7Var, boolean z, boolean z2, boolean z3) {
        switch (this.Ke) {
            case 1:
                pwa.y();
                try {
                    super.M3(hh7Var, ch7Var, z, z2, z3);
                    return;
                } finally {
                    pwa.x();
                }
            default:
                super.M3(hh7Var, ch7Var, z, z2, z3);
                return;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.Ke) {
            case 1:
                pwa.y();
                try {
                    super.draw(canvas);
                    return;
                } finally {
                    pwa.x();
                }
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override // vf2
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

    @Override // vf2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.Ke) {
            case 1:
                pwa.y();
                try {
                    super.onLayout(z, i, i2, i3, i4);
                    return;
                } finally {
                    pwa.x();
                }
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override // vf2, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.Ke) {
            case 1:
                pwa.y();
                try {
                    super.onMeasure(i, i2);
                    return;
                } finally {
                    pwa.x();
                }
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public /* synthetic */ b0b(Context context, int i, boolean z, fa7 fa7Var, bqd bqdVar) {
        super(context, i, z, fa7Var, bqdVar);
    }
}
