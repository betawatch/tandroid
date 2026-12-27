// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class f1a extends j0a {
    public final m1a c0;
    public final m1a d0;
    public final m1a[] e0;
    public final boolean f0;

    public f1a(n1a n1aVar, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(n1aVar, rect, i);
        this.f0 = alignment == Layout.Alignment.ALIGN_CENTER;
        m1a m1aVar = new m1a(n1aVar, spannableStringBuilder, this.c, alignment);
        this.c0 = m1aVar;
        m1a m1aVar2 = !TextUtils.isEmpty(spannableStringBuilder2) ? new m1a(n1aVar, spannableStringBuilder2, this.c, alignment) : null;
        this.d0 = m1aVar2;
        this.e0 = m1aVar2 == null ? new m1a[]{m1aVar} : new m1a[]{m1aVar, m1aVar2};
    }

    @Override // j0a
    public final int J() {
        Rect rect = this.b;
        int j0 = j0() + this.c0.b.getHeight() + rect.top;
        m1a m1aVar = this.d0;
        return j0 + (m1aVar != null ? m1aVar.b.getHeight() : 0) + rect.bottom;
    }

    @Override // j0a
    public final int K() {
        m1a m1aVar = this.d0;
        if (m1aVar == null) {
            m1aVar = this.c0;
        }
        Rect rect = this.b;
        return m1aVar.q() + rect.left + rect.right;
    }

    @Override // j0a
    public final int L() {
        Rect rect = this.b;
        int i = rect.left;
        int r = this.c0.r();
        m1a m1aVar = this.d0;
        return Math.max(r, m1aVar != null ? m1aVar.r() : 0) + i + rect.right;
    }

    @Override // j0a
    public final rod[] M() {
        return this.e0;
    }

    @Override // j0a
    public final void U() {
        this.c0.k(this.b0);
        m1a m1aVar = this.d0;
        if (m1aVar != null) {
            m1aVar.k(this.b0);
        }
    }

    @Override // j0a
    public final void W() {
        this.c0.h(this.b0);
        m1a m1aVar = this.d0;
        if (m1aVar != null) {
            m1aVar.h(this.b0);
        }
    }

    @Override // j0a
    public final void X(Canvas canvas) {
        canvas.save();
        m1a m1aVar = this.c0;
        canvas.translate(k0(m1aVar), 0.0f);
        m1aVar.d(canvas, m1aVar.W);
        canvas.restore();
        m1a m1aVar2 = this.d0;
        if (m1aVar2 != null) {
            canvas.save();
            canvas.translate(k0(m1aVar2), j0() + m1aVar.b.getHeight());
            m1aVar2.d(canvas, m1aVar2.W);
            canvas.restore();
        }
    }

    @Override // j0a
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        m1a m1aVar = this.c0;
        int height = m1aVar.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y < 0.0f || y >= height) {
            m1aVar = this.d0;
            if (m1aVar == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(m1aVar);
            i2 = j0() + height;
            i = k0;
        } else {
            i = k0(m1aVar);
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = m1aVar.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override // j0a, vv7
    public final Layout a() {
        return this.c0.b;
    }

    @Override // j0a
    public final void a0(int i, int i2, int i3) {
        m1a m1aVar = this.c0;
        m1aVar.c = (k0(m1aVar) + i) - m1aVar.f;
        m1aVar.d = i2;
        m1aVar.e = i3;
        m1a m1aVar2 = this.d0;
        if (m1aVar2 != null) {
            m1aVar2.c = (k0(m1aVar2) + i) - m1aVar2.f;
            m1aVar2.d = j0() + m1aVar.b.getHeight() + i2;
            m1aVar2.e = i3;
        }
    }

    public final int j0() {
        if (this.d0 != null) {
            return an.M(2.0f);
        }
        return 0;
    }

    public final int k0(m1a m1aVar) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.f0;
        n1a n1aVar = this.a;
        if (z) {
            M = (((n1aVar.C + n1aVar.T) - n1aVar.S) - m1aVar.r()) / 2;
            r = rect.left;
        } else {
            if (!n1aVar.H()) {
                return 0;
            }
            M = (((n1aVar.C + n1aVar.T) - an.M(14.0f)) - rect.right) - rect.left;
            r = m1aVar.r();
        }
        return M - r;
    }

    @Override // j0a
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        j0a.m(spannableStringBuilder, null, this.e0);
    }

    @Override // j0a
    public final boolean v(CharacterStyle characterStyle, int i, b0a b0aVar) {
        boolean o = this.c0.o(characterStyle, b0aVar);
        Rect rect = this.b;
        if (o) {
            b0aVar.e = (k0(r0) + rect.left) - r0.f;
            b0aVar.f = i + rect.top;
            return true;
        }
        m1a m1aVar = this.d0;
        if (m1aVar == null || !m1aVar.o(characterStyle, b0aVar)) {
            return false;
        }
        b0aVar.e = (k0(m1aVar) + rect.left) - m1aVar.f;
        b0aVar.f = j0() + r0.b.getHeight() + i + rect.top;
        return true;
    }

    @Override // j0a
    public final boolean w() {
        return this.f0;
    }
}
