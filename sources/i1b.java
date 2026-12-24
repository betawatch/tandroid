// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class i1b extends eg2 {
    public final /* synthetic */ byte Ke = 1;

    public /* synthetic */ i1b(Context context, int i) {
        super(context, i);
    }

    @Override // eg2
    public final void L3(fi7 fi7Var, ai7 ai7Var, boolean z, boolean z2, boolean z3) {
        switch (this.Ke) {
            case 1:
                yxa.y();
                try {
                    M3(fi7Var, ai7Var, z, z2, z3, false);
                    return;
                } finally {
                    yxa.x();
                }
            default:
                super.L3(fi7Var, ai7Var, z, z2, z3);
                return;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.Ke) {
            case 1:
                yxa.y();
                try {
                    super.draw(canvas);
                    return;
                } finally {
                    yxa.x();
                }
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override // eg2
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

    @Override // eg2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.Ke) {
            case 1:
                yxa.y();
                try {
                    super.onLayout(z, i, i2, i3, i4);
                    return;
                } finally {
                    yxa.x();
                }
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override // eg2, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.Ke) {
            case 1:
                yxa.y();
                try {
                    super.onMeasure(i, i2);
                    return;
                } finally {
                    yxa.x();
                }
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public /* synthetic */ i1b(Context context, int i, boolean z, bb7 bb7Var, h8c h8cVar) {
        super(context, i, z, bb7Var, h8cVar);
    }
}
