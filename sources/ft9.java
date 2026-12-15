// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ft9 extends bt9 {
    public final fu9 Z;
    public final fu9 a0;
    public final boolean b0;
    public final twb[] c0;

    public ft9(gu9 gu9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(gu9Var, rect, i);
        fu9 fu9Var = !TextUtils.isEmpty(spannableStringBuilder) ? new fu9(gu9Var, spannableStringBuilder, this.c) : null;
        this.Z = fu9Var;
        fu9 fu9Var2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new fu9(gu9Var, spannableStringBuilder2, this.c);
        this.a0 = fu9Var2;
        this.b0 = gu9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (fu9Var != null) {
            arrayList.add(fu9Var);
        }
        if (fu9Var2 != null) {
            arrayList.add(fu9Var2);
        }
        this.c0 = (twb[]) arrayList.toArray(new twb[0]);
    }

    @Override // bt9
    public final int J() {
        Rect rect = this.b;
        int i = rect.top;
        fu9 fu9Var = this.Z;
        int k0 = k0() + (fu9Var != null ? fu9Var.b.getHeight() : 0) + i;
        fu9 fu9Var2 = this.a0;
        return k0 + (fu9Var2 != null ? fu9Var2.b.getHeight() : 0) + rect.bottom;
    }

    @Override // bt9
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        fu9 fu9Var = this.a0;
        if (fu9Var != null) {
            i = fu9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            fu9 fu9Var2 = this.Z;
            if (fu9Var2 != null) {
                return fu9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override // bt9
    public final int L() {
        fu9 fu9Var = this.Z;
        int max = fu9Var != null ? Math.max(0, fu9Var.r()) : 0;
        fu9 fu9Var2 = this.a0;
        if (fu9Var2 != null) {
            max = Math.max(max, fu9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + max + rect.right;
    }

    @Override // bt9
    public final twb[] M() {
        return this.c0;
    }

    @Override // bt9
    public final void U() {
        fu9 fu9Var = this.Z;
        if (fu9Var != null) {
            fu9Var.k(this.Y);
        }
        fu9 fu9Var2 = this.a0;
        if (fu9Var2 != null) {
            fu9Var2.k(this.Y);
        }
    }

    @Override // bt9
    public final void W() {
        fu9 fu9Var = this.Z;
        if (fu9Var != null) {
            fu9Var.h(this.Y);
        }
        fu9 fu9Var2 = this.a0;
        if (fu9Var2 != null) {
            fu9Var2.h(this.Y);
        }
    }

    @Override // bt9
    public final void X(Canvas canvas) {
        fu9 fu9Var = this.Z;
        if (fu9Var != null) {
            fu9Var.d(canvas, fu9Var.T);
        }
        fu9 fu9Var2 = this.a0;
        if (fu9Var2 != null) {
            canvas.save();
            canvas.translate(j0(), k0() + (fu9Var != null ? fu9Var.b.getHeight() : 0));
            fu9Var2.d(canvas, fu9Var2.T);
            canvas.restore();
        }
    }

    @Override // bt9
    public final boolean Z(MotionEvent motionEvent) {
        fu9 fu9Var = this.Z;
        int height = fu9Var != null ? fu9Var.b.getHeight() : 0;
        int k0 = k0();
        float y = motionEvent.getY();
        int i = this.b.top;
        float f = y - i;
        if (fu9Var != null && f >= 0.0f && f < height) {
            motionEvent.offsetLocation(0.0f, -i);
            boolean t = fu9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, r5.top);
            return t;
        }
        fu9 fu9Var2 = this.a0;
        if (fu9Var2 == null || f < height + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -r6);
        boolean t2 = fu9Var2.t(motionEvent);
        motionEvent.offsetLocation(j0, i + height + k0);
        return t2;
    }

    @Override // bt9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        fu9 fu9Var = this.Z;
        if (fu9Var != null) {
            fu9Var.c = i - fu9Var.f;
            fu9Var.d = i2;
            fu9Var.e = i3;
        }
        fu9 fu9Var2 = this.a0;
        if (fu9Var2 != null) {
            fu9Var2.c = (j0() + i) - fu9Var2.f;
            fu9Var2.d = k0() + (fu9Var != null ? fu9Var.b.getHeight() : 0) + i2;
            fu9Var2.e = i3;
        }
    }

    public final int j0() {
        fu9 fu9Var = this.a0;
        if (fu9Var == null || !this.b0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - fu9Var.r());
    }

    public final int k0() {
        if (this.Z == null || this.a0 == null) {
            return 0;
        }
        return bm.M(4.0f);
    }

    @Override // bt9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        bt9.n(spannableStringBuilder, this.Z, null);
        fu9 fu9Var = this.a0;
        if (fu9Var == null || (staticLayout = fu9Var.b) == null || TextUtils.isEmpty(staticLayout.getText())) {
            return;
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            spannableStringBuilder.append('\n');
        }
        spannableStringBuilder.append(staticLayout.getText());
    }

    @Override // bt9
    public final boolean w() {
        return false;
    }
}
