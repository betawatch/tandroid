// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lt0 extends nb2 {
    public final /* synthetic */ byte Ye;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lt0(Context context, int i, boolean z, yy6 yy6Var, ave aveVar) {
        super(context, i, z, yy6Var, aveVar);
        this.Ye = (byte) 1;
    }

    @Override // nb2
    public final void A4() {
        switch (this.Ye) {
            case 3:
                break;
            default:
                super.A4();
                break;
        }
    }

    @Override // nb2
    public final boolean M2() {
        switch (this.Ye) {
            case 0:
                return false;
            default:
                return super.M2();
        }
    }

    @Override // nb2
    public final void O3(n57 n57Var, i57 i57Var, boolean z, boolean z2, boolean z3) {
        switch (this.Ye) {
            case 2:
                yda.y();
                try {
                    super.O3(n57Var, i57Var, z, z2, z3);
                    return;
                } finally {
                }
            case 3:
                yda.y();
                try {
                    super.O3(n57Var, i57Var, z, z2, z3);
                    return;
                } finally {
                }
            default:
                super.O3(n57Var, i57Var, z, z2, z3);
                return;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.Ye) {
            case 2:
                yda.y();
                try {
                    super.draw(canvas);
                    return;
                } finally {
                }
            case 3:
                yda.y();
                try {
                    super.draw(canvas);
                    return;
                } finally {
                }
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override // nb2
    public final int getParentWidth() {
        int i;
        int M;
        switch (this.Ye) {
            case 2:
                if (getMeasuredWidth() != 0) {
                    i = getMeasuredWidth();
                    M = pm.M(24.0f);
                } else {
                    i = pm.q.x;
                    M = pm.M(24.0f);
                }
                return i - M;
            case 3:
                return qm8.E(128.0f, pm.q.x, 2);
            default:
                return super.getParentWidth();
        }
    }

    @Override // android.view.View
    public final boolean isPressed() {
        switch (this.Ye) {
            case 1:
            case 2:
            case 3:
                return false;
            default:
                return super.isPressed();
        }
    }

    @Override // nb2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.Ye) {
            case 2:
                yda.y();
                try {
                    super.onLayout(z, i, i2, i3, i4);
                    return;
                } finally {
                }
            case 3:
                yda.y();
                try {
                    super.onLayout(z, i, i2, i3, i4);
                    return;
                } finally {
                }
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override // nb2, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.Ye) {
            case 2:
                yda.y();
                try {
                    super.onMeasure(i, i2);
                    return;
                } finally {
                }
            case 3:
                yda.y();
                try {
                    super.onMeasure(i, i2);
                    return;
                } finally {
                }
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lt0(Context context, int i, byte b) {
        super(context, i);
        this.Ye = b;
    }

    private final void E4() {
    }
}
