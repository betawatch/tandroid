// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class u0a extends yz9 {
    public final c1a c0;
    public final c1a d0;
    public final c1a[] e0;
    public final boolean f0;

    public u0a(d1a d1aVar, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(d1aVar, rect, i);
        this.f0 = alignment == Layout.Alignment.ALIGN_CENTER;
        c1a c1aVar = new c1a(d1aVar, spannableStringBuilder, this.c, alignment);
        this.c0 = c1aVar;
        c1a c1aVar2 = !TextUtils.isEmpty(spannableStringBuilder2) ? new c1a(d1aVar, spannableStringBuilder2, this.c, alignment) : null;
        this.d0 = c1aVar2;
        this.e0 = c1aVar2 == null ? new c1a[]{c1aVar} : new c1a[]{c1aVar, c1aVar2};
    }

    @Override // yz9
    public final int J() {
        Rect rect = this.b;
        int j0 = j0() + this.c0.b.getHeight() + rect.top;
        c1a c1aVar = this.d0;
        return j0 + (c1aVar != null ? c1aVar.b.getHeight() : 0) + rect.bottom;
    }

    @Override // yz9
    public final int K() {
        c1a c1aVar = this.d0;
        if (c1aVar == null) {
            c1aVar = this.c0;
        }
        Rect rect = this.b;
        return c1aVar.q() + rect.left + rect.right;
    }

    @Override // yz9
    public final int L() {
        Rect rect = this.b;
        int i = rect.left;
        int r = this.c0.r();
        c1a c1aVar = this.d0;
        return Math.max(r, c1aVar != null ? c1aVar.r() : 0) + i + rect.right;
    }

    @Override // yz9
    public final u4c[] M() {
        return this.e0;
    }

    @Override // yz9
    public final void U() {
        this.c0.k(this.b0);
        c1a c1aVar = this.d0;
        if (c1aVar != null) {
            c1aVar.k(this.b0);
        }
    }

    @Override // yz9
    public final void W() {
        this.c0.h(this.b0);
        c1a c1aVar = this.d0;
        if (c1aVar != null) {
            c1aVar.h(this.b0);
        }
    }

    @Override // yz9
    public final void X(Canvas canvas) {
        canvas.save();
        c1a c1aVar = this.c0;
        canvas.translate(k0(c1aVar), 0.0f);
        c1aVar.d(canvas, c1aVar.W);
        canvas.restore();
        c1a c1aVar2 = this.d0;
        if (c1aVar2 != null) {
            canvas.save();
            canvas.translate(k0(c1aVar2), j0() + c1aVar.b.getHeight());
            c1aVar2.d(canvas, c1aVar2.W);
            canvas.restore();
        }
    }

    @Override // yz9
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        c1a c1aVar = this.c0;
        int height = c1aVar.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y < 0.0f || y >= height) {
            c1aVar = this.d0;
            if (c1aVar == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(c1aVar);
            i2 = j0() + height;
            i = k0;
        } else {
            i = k0(c1aVar);
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = c1aVar.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override // yz9, cv7
    public final Layout a() {
        return this.c0.b;
    }

    @Override // yz9
    public final void a0(int i, int i2, int i3) {
        c1a c1aVar = this.c0;
        c1aVar.c = (k0(c1aVar) + i) - c1aVar.f;
        c1aVar.d = i2;
        c1aVar.e = i3;
        c1a c1aVar2 = this.d0;
        if (c1aVar2 != null) {
            c1aVar2.c = (k0(c1aVar2) + i) - c1aVar2.f;
            c1aVar2.d = j0() + c1aVar.b.getHeight() + i2;
            c1aVar2.e = i3;
        }
    }

    public final int j0() {
        if (this.d0 != null) {
            return cm.M(2.0f);
        }
        return 0;
    }

    public final int k0(c1a c1aVar) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.f0;
        d1a d1aVar = this.a;
        if (z) {
            M = (((d1aVar.C + d1aVar.T) - d1aVar.S) - c1aVar.r()) / 2;
            r = rect.left;
        } else {
            if (!d1aVar.H()) {
                return 0;
            }
            M = (((d1aVar.C + d1aVar.T) - cm.M(14.0f)) - rect.right) - rect.left;
            r = c1aVar.r();
        }
        return M - r;
    }

    @Override // yz9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        yz9.m(spannableStringBuilder, null, this.e0);
    }

    @Override // yz9
    public final boolean v(CharacterStyle characterStyle, int i, qz9 qz9Var) {
        boolean o = this.c0.o(characterStyle, qz9Var);
        Rect rect = this.b;
        if (o) {
            qz9Var.e = (k0(r0) + rect.left) - r0.f;
            qz9Var.f = i + rect.top;
            return true;
        }
        c1a c1aVar = this.d0;
        if (c1aVar == null || !c1aVar.o(characterStyle, qz9Var)) {
            return false;
        }
        qz9Var.e = (k0(c1aVar) + rect.left) - c1aVar.f;
        qz9Var.f = j0() + r0.b.getHeight() + i + rect.top;
        return true;
    }

    @Override // yz9
    public final boolean w() {
        return this.f0;
    }
}
