// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class rp9 extends np9 {
    public final qq9 Z;
    public final qq9 a0;
    public final boolean b0;
    public final jsb[] c0;

    public rp9(rq9 rq9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(rq9Var, rect, i);
        qq9 qq9Var = !TextUtils.isEmpty(spannableStringBuilder) ? new qq9(rq9Var, spannableStringBuilder, this.c) : null;
        this.Z = qq9Var;
        qq9 qq9Var2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new qq9(rq9Var, spannableStringBuilder2, this.c);
        this.a0 = qq9Var2;
        this.b0 = rq9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (qq9Var != null) {
            arrayList.add(qq9Var);
        }
        if (qq9Var2 != null) {
            arrayList.add(qq9Var2);
        }
        this.c0 = (jsb[]) arrayList.toArray(new jsb[0]);
    }

    @Override // np9
    public final int J() {
        Rect rect = this.b;
        int i = rect.top;
        qq9 qq9Var = this.Z;
        int k0 = k0() + (qq9Var != null ? qq9Var.b.getHeight() : 0) + i;
        qq9 qq9Var2 = this.a0;
        return k0 + (qq9Var2 != null ? qq9Var2.b.getHeight() : 0) + rect.bottom;
    }

    @Override // np9
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        qq9 qq9Var = this.a0;
        if (qq9Var != null) {
            i = qq9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            qq9 qq9Var2 = this.Z;
            if (qq9Var2 != null) {
                return qq9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override // np9
    public final int L() {
        qq9 qq9Var = this.Z;
        int max = qq9Var != null ? Math.max(0, qq9Var.r()) : 0;
        qq9 qq9Var2 = this.a0;
        if (qq9Var2 != null) {
            max = Math.max(max, qq9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + max + rect.right;
    }

    @Override // np9
    public final jsb[] M() {
        return this.c0;
    }

    @Override // np9
    public final void U() {
        qq9 qq9Var = this.Z;
        if (qq9Var != null) {
            qq9Var.k(this.Y);
        }
        qq9 qq9Var2 = this.a0;
        if (qq9Var2 != null) {
            qq9Var2.k(this.Y);
        }
    }

    @Override // np9
    public final void W() {
        qq9 qq9Var = this.Z;
        if (qq9Var != null) {
            qq9Var.h(this.Y);
        }
        qq9 qq9Var2 = this.a0;
        if (qq9Var2 != null) {
            qq9Var2.h(this.Y);
        }
    }

    @Override // np9
    public final void X(Canvas canvas) {
        qq9 qq9Var = this.Z;
        if (qq9Var != null) {
            qq9Var.d(canvas, qq9Var.T);
        }
        qq9 qq9Var2 = this.a0;
        if (qq9Var2 != null) {
            canvas.save();
            canvas.translate(j0(), k0() + (qq9Var != null ? qq9Var.b.getHeight() : 0));
            qq9Var2.d(canvas, qq9Var2.T);
            canvas.restore();
        }
    }

    @Override // np9
    public final boolean Z(MotionEvent motionEvent) {
        qq9 qq9Var = this.Z;
        int height = qq9Var != null ? qq9Var.b.getHeight() : 0;
        int k0 = k0();
        float y = motionEvent.getY();
        int i = this.b.top;
        float f = y - i;
        if (qq9Var != null && f >= 0.0f && f < height) {
            motionEvent.offsetLocation(0.0f, -i);
            boolean t = qq9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, r5.top);
            return t;
        }
        qq9 qq9Var2 = this.a0;
        if (qq9Var2 == null || f < height + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -r6);
        boolean t2 = qq9Var2.t(motionEvent);
        motionEvent.offsetLocation(j0, i + height + k0);
        return t2;
    }

    @Override // np9
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        qq9 qq9Var = this.Z;
        if (qq9Var != null) {
            qq9Var.c = i - qq9Var.f;
            qq9Var.d = i2;
            qq9Var.e = i3;
        }
        qq9 qq9Var2 = this.a0;
        if (qq9Var2 != null) {
            qq9Var2.c = (j0() + i) - qq9Var2.f;
            qq9Var2.d = k0() + (qq9Var != null ? qq9Var.b.getHeight() : 0) + i2;
            qq9Var2.e = i3;
        }
    }

    public final int j0() {
        qq9 qq9Var = this.a0;
        if (qq9Var == null || !this.b0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - qq9Var.r());
    }

    public final int k0() {
        if (this.Z == null || this.a0 == null) {
            return 0;
        }
        return pl.M(4.0f);
    }

    @Override // np9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        np9.n(spannableStringBuilder, this.Z, null);
        qq9 qq9Var = this.a0;
        if (qq9Var == null || (staticLayout = qq9Var.b) == null || TextUtils.isEmpty(staticLayout.getText())) {
            return;
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            spannableStringBuilder.append('\n');
        }
        spannableStringBuilder.append(staticLayout.getText());
    }

    @Override // np9
    public final boolean w() {
        return false;
    }
}
