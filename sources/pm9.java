// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class pm9 extends lm9 {
    public final on9 X;
    public final on9 Y;
    public final boolean Z;
    public final apb[] a0;

    public pm9(pn9 pn9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(pn9Var, rect, i);
        on9 on9Var = !TextUtils.isEmpty(spannableStringBuilder) ? new on9(pn9Var, spannableStringBuilder, this.c) : null;
        this.X = on9Var;
        on9 on9Var2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new on9(pn9Var, spannableStringBuilder2, this.c);
        this.Y = on9Var2;
        this.Z = pn9Var.H();
        ArrayList arrayList = new ArrayList(2);
        if (on9Var != null) {
            arrayList.add(on9Var);
        }
        if (on9Var2 != null) {
            arrayList.add(on9Var2);
        }
        this.a0 = (apb[]) arrayList.toArray(new apb[0]);
    }

    @Override // lm9
    public final int H() {
        Rect rect = this.b;
        int i = rect.top;
        on9 on9Var = this.X;
        int i0 = i0() + (on9Var != null ? on9Var.b.getHeight() : 0) + i;
        on9 on9Var2 = this.Y;
        return i0 + (on9Var2 != null ? on9Var2.b.getHeight() : 0) + rect.bottom;
    }

    @Override // lm9
    public final int I() {
        int i;
        int i2;
        Rect rect = this.b;
        on9 on9Var = this.Y;
        if (on9Var != null) {
            i = on9Var.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            on9 on9Var2 = this.X;
            if (on9Var2 != null) {
                return on9Var2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override // lm9
    public final int J() {
        on9 on9Var = this.X;
        int max = on9Var != null ? Math.max(0, on9Var.r()) : 0;
        on9 on9Var2 = this.Y;
        if (on9Var2 != null) {
            max = Math.max(max, on9Var2.r());
        }
        Rect rect = this.b;
        return rect.left + max + rect.right;
    }

    @Override // lm9
    public final apb[] K() {
        return this.a0;
    }

    @Override // lm9
    public final void S() {
        on9 on9Var = this.X;
        if (on9Var != null) {
            on9Var.i(this.W);
        }
        on9 on9Var2 = this.Y;
        if (on9Var2 != null) {
            on9Var2.i(this.W);
        }
    }

    @Override // lm9
    public final void U() {
        on9 on9Var = this.X;
        if (on9Var != null) {
            on9Var.f(this.W);
        }
        on9 on9Var2 = this.Y;
        if (on9Var2 != null) {
            on9Var2.f(this.W);
        }
    }

    @Override // lm9
    public final void V(Canvas canvas) {
        on9 on9Var = this.X;
        if (on9Var != null) {
            on9Var.d(canvas, on9Var.T);
        }
        on9 on9Var2 = this.Y;
        if (on9Var2 != null) {
            canvas.save();
            canvas.translate(h0(), i0() + (on9Var != null ? on9Var.b.getHeight() : 0));
            on9Var2.d(canvas, on9Var2.T);
            canvas.restore();
        }
    }

    @Override // lm9
    public final boolean X(MotionEvent motionEvent) {
        on9 on9Var = this.X;
        int height = on9Var != null ? on9Var.b.getHeight() : 0;
        int i0 = i0();
        float y = motionEvent.getY();
        int i = this.b.top;
        float f = y - i;
        if (on9Var != null && f >= 0.0f && f < height) {
            motionEvent.offsetLocation(0.0f, -i);
            boolean t = on9Var.t(motionEvent);
            motionEvent.offsetLocation(0.0f, r5.top);
            return t;
        }
        on9 on9Var2 = this.Y;
        if (on9Var2 == null || f < height + i0) {
            return false;
        }
        int h0 = h0();
        motionEvent.offsetLocation(-h0, -r6);
        boolean t2 = on9Var2.t(motionEvent);
        motionEvent.offsetLocation(h0, i + height + i0);
        return t2;
    }

    @Override // lm9
    public final void Y(int i, int i2, int i3) {
        this.T = i;
        this.U = i2;
        this.V = i3;
        on9 on9Var = this.X;
        if (on9Var != null) {
            on9Var.c = i - on9Var.f;
            on9Var.d = i2;
            on9Var.e = i3;
        }
        on9 on9Var2 = this.Y;
        if (on9Var2 != null) {
            on9Var2.c = (h0() + i) - on9Var2.f;
            on9Var2.d = i0() + (on9Var != null ? on9Var.b.getHeight() : 0) + i2;
            on9Var2.e = i3;
        }
    }

    public final int h0() {
        on9 on9Var = this.Y;
        if (on9Var == null || !this.Z) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - on9Var.r());
    }

    public final int i0() {
        if (this.X == null || this.Y == null) {
            return 0;
        }
        return gl.M(4.0f);
    }

    @Override // lm9
    public final void j(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        lm9.k(spannableStringBuilder, this.X, null);
        on9 on9Var = this.Y;
        if (on9Var == null || (staticLayout = on9Var.b) == null || TextUtils.isEmpty(staticLayout.getText())) {
            return;
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            spannableStringBuilder.append('\n');
        }
        spannableStringBuilder.append(staticLayout.getText());
    }

    @Override // lm9
    public final boolean u() {
        return false;
    }
}
