// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fq3 extends ond {
    public long H;
    public int I;
    public int J;
    public final /* synthetic */ jq3 K;
    public boolean x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fq3(jq3 jq3Var, Context context) {
        super(context);
        this.K = jq3Var;
    }

    @Override // ond
    public final void a() {
        jq3 jq3Var = this.K;
        Drawable drawable = jq3Var.S;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            Drawable drawable2 = jq3Var.S;
            int i = this.I;
            drawable2.setBounds(i, this.J, bounds.width() + i, bounds.height() + this.J);
        }
    }

    @Override // ond
    public final void b() {
        jq3 jq3Var = this.K;
        Drawable drawable = jq3Var.S;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int M = (int) (this.y * an.M(3.0f));
            int i = bounds.left;
            this.I = i;
            int i2 = bounds.top;
            this.J = i2;
            jq3Var.S.setBounds(i + M, an.M(1.0f) + i2, bounds.width() + this.I + M, bounds.height() + an.M(1.0f) + this.J);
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
