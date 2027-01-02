// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kk3 extends mse {
    public long H;
    public int I;
    public int J;
    public final /* synthetic */ ok3 K;
    public boolean x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk3(ok3 ok3Var, Context context) {
        super(context);
        this.K = ok3Var;
    }

    @Override // mse
    public final void a() {
        ok3 ok3Var = this.K;
        Drawable drawable = ok3Var.S;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            Drawable drawable2 = ok3Var.S;
            int i = this.I;
            drawable2.setBounds(i, this.J, bounds.width() + i, bounds.height() + this.J);
        }
    }

    @Override // mse
    public final void b() {
        ok3 ok3Var = this.K;
        Drawable drawable = ok3Var.S;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int M = (int) (this.y * pm.M(3.0f));
            int i = bounds.left;
            this.I = i;
            int i2 = bounds.top;
            this.J = i2;
            ok3Var.S.setBounds(i + M, pm.M(1.0f) + i2, bounds.width() + this.I + M, bounds.height() + pm.M(1.0f) + this.J);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.H;
            if (j > 17) {
                j = 17;
            }
            this.H = elapsedRealtime;
            boolean z = this.x;
            float f = this.y;
            if (z) {
                float f2 = f - (j / 664.0f);
                this.y = f2;
                if (f2 <= 0.0f) {
                    this.x = false;
                    this.y = 0.0f;
                }
            } else {
                float f3 = (j / 664.0f) + f;
                this.y = f3;
                if (f3 >= 1.0f) {
                    this.x = true;
                    this.y = 1.0f;
                }
            }
            getTextView().invalidate();
        }
    }
}
