// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class db5 implements n59 {
    private final Path a = new Path();
    public final Paint b;
    public final /* synthetic */ vb5 c;

    public db5(vb5 vb5Var) {
        this.c = vb5Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(-14603467);
    }

    @Override // n59
    public final void R(View view, a69 a69Var, boolean z, boolean z2) {
        fdc fdcVar = new fdc();
        String str = a69Var.f;
        if (str == null) {
            str = "👍";
        }
        h1d h1dVar = new h1d();
        h1dVar.text = str;
        long j = a69Var.g;
        if (j != 0) {
            fdcVar.document_id = j;
            fdcVar.offset = 0;
            fdcVar.length = str.length();
            h1dVar.entities.add(fdcVar);
        }
        vb5 vb5Var = this.c;
        vb5Var.p1(h1dVar);
        na5 na5Var = vb5Var.z1;
        if (na5Var.o()) {
            na5Var.k();
        } else {
            na5Var.l();
        }
        j43 reactionsWindow = vb5Var.C1.getReactionsWindow();
        if (reactionsWindow == null || reactionsWindow.r) {
            return;
        }
        vb5Var.C1.getReactionsWindow().e();
        vb5Var.C1.k();
    }

    @Override // n59
    public final boolean a0() {
        return false;
    }

    @Override // n59
    public final boolean b0() {
        return false;
    }

    @Override // n59
    public final boolean e1() {
        return true;
    }

    @Override // n59
    public final void z0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        Paint paint = this.b;
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, paint);
        }
        if (Build.VERSION.SDK_INT < 29 || !canvas.isHardwareAccelerated()) {
            return;
        }
        vb5 vb5Var = this.c;
        if (vb5Var.F4 != null) {
            canvas.save();
            if (f > 0.0f) {
                this.a.rewind();
                this.a.addRoundRect(rectF, f, f, Path.Direction.CW);
                this.a.close();
                canvas.clipPath(this.a);
            } else {
                canvas.clipRect(rectF);
            }
            canvas.translate(-vb5Var.C1.getX(), -vb5Var.C1.getY());
            float f4 = vb5Var.G4;
            canvas.scale(f4, f4);
            canvas.drawRenderNode(vb5Var.F4);
            canvas.restore();
        }
    }

    @Override // n59
    public final void D0() {
    }
}
