// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class e2a extends i1a {
    public final l2a c0;
    public final l2a d0;
    public final l2a[] e0;
    public final boolean f0;

    public e2a(m2a m2aVar, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(m2aVar, rect, i);
        this.f0 = alignment == Layout.Alignment.ALIGN_CENTER;
        l2a l2aVar = new l2a(m2aVar, spannableStringBuilder, this.c, alignment);
        this.c0 = l2aVar;
        l2a l2aVar2 = !TextUtils.isEmpty(spannableStringBuilder2) ? new l2a(m2aVar, spannableStringBuilder2, this.c, alignment) : null;
        this.d0 = l2aVar2;
        this.e0 = l2aVar2 == null ? new l2a[]{l2aVar} : new l2a[]{l2aVar, l2aVar2};
    }

    @Override // i1a
    public final int J() {
        Rect rect = this.b;
        int j0 = j0() + this.c0.b.getHeight() + rect.top;
        l2a l2aVar = this.d0;
        return j0 + (l2aVar != null ? l2aVar.b.getHeight() : 0) + rect.bottom;
    }

    @Override // i1a
    public final int K() {
        l2a l2aVar = this.d0;
        if (l2aVar == null) {
            l2aVar = this.c0;
        }
        Rect rect = this.b;
        return l2aVar.q() + rect.left + rect.right;
    }

    @Override // i1a
    public final int L() {
        Rect rect = this.b;
        int i = rect.left;
        int r = this.c0.r();
        l2a l2aVar = this.d0;
        return Math.max(r, l2aVar != null ? l2aVar.r() : 0) + i + rect.right;
    }

    @Override // i1a
    public final aqd[] M() {
        return this.e0;
    }

    @Override // i1a
    public final void U() {
        this.c0.k(this.b0);
        l2a l2aVar = this.d0;
        if (l2aVar != null) {
            l2aVar.k(this.b0);
        }
    }

    @Override // i1a
    public final void W() {
        this.c0.h(this.b0);
        l2a l2aVar = this.d0;
        if (l2aVar != null) {
            l2aVar.h(this.b0);
        }
    }

    @Override // i1a
    public final void X(Canvas canvas) {
        canvas.save();
        l2a l2aVar = this.c0;
        canvas.translate(k0(l2aVar), 0.0f);
        l2aVar.d(canvas, l2aVar.W);
        canvas.restore();
        l2a l2aVar2 = this.d0;
        if (l2aVar2 != null) {
            canvas.save();
            canvas.translate(k0(l2aVar2), j0() + l2aVar.b.getHeight());
            l2aVar2.d(canvas, l2aVar2.W);
            canvas.restore();
        }
    }

    @Override // i1a
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        l2a l2aVar = this.c0;
        int height = l2aVar.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y < 0.0f || y >= height) {
            l2aVar = this.d0;
            if (l2aVar == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(l2aVar);
            i2 = j0() + height;
            i = k0;
        } else {
            i = k0(l2aVar);
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = l2aVar.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override // i1a, jw7
    public final Layout a() {
        return this.c0.b;
    }

    @Override // i1a
    public final void a0(int i, int i2, int i3) {
        l2a l2aVar = this.c0;
        l2aVar.c = (k0(l2aVar) + i) - l2aVar.f;
        l2aVar.d = i2;
        l2aVar.e = i3;
        l2a l2aVar2 = this.d0;
        if (l2aVar2 != null) {
            l2aVar2.c = (k0(l2aVar2) + i) - l2aVar2.f;
            l2aVar2.d = j0() + l2aVar.b.getHeight() + i2;
            l2aVar2.e = i3;
        }
    }

    public final int j0() {
        if (this.d0 != null) {
            return an.M(2.0f);
        }
        return 0;
    }

    public final int k0(l2a l2aVar) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.f0;
        m2a m2aVar = this.a;
        if (z) {
            M = (((m2aVar.C + m2aVar.T) - m2aVar.S) - l2aVar.r()) / 2;
            r = rect.left;
        } else {
            if (!m2aVar.H()) {
                return 0;
            }
            M = (((m2aVar.C + m2aVar.T) - an.M(14.0f)) - rect.right) - rect.left;
            r = l2aVar.r();
        }
        return M - r;
    }

    @Override // i1a
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        i1a.m(spannableStringBuilder, null, this.e0);
    }

    @Override // i1a
    public final boolean v(CharacterStyle characterStyle, int i, a1a a1aVar) {
        boolean o = this.c0.o(characterStyle, a1aVar);
        Rect rect = this.b;
        if (o) {
            a1aVar.e = (k0(r0) + rect.left) - r0.f;
            a1aVar.f = i + rect.top;
            return true;
        }
        l2a l2aVar = this.d0;
        if (l2aVar == null || !l2aVar.o(characterStyle, a1aVar)) {
            return false;
        }
        a1aVar.e = (k0(l2aVar) + rect.left) - l2aVar.f;
        a1aVar.f = j0() + r0.b.getHeight() + i + rect.top;
        return true;
    }

    @Override // i1a
    public final boolean w() {
        return this.f0;
    }
}
