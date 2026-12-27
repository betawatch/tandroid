// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class n0a extends j0a {
    public final m1a c0;
    public final m1a d0;
    public final boolean e0;
    public final rod[] f0;

    public n0a(n1a n1aVar, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(n1aVar, rect, i);
        m1a m1aVar = !TextUtils.isEmpty(spannableStringBuilder) ? new m1a(n1aVar, spannableStringBuilder, this.c) : null;
        this.c0 = m1aVar;
        m1a m1aVar2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new m1a(n1aVar, spannableStringBuilder2, this.c);
        this.d0 = m1aVar2;
        this.e0 = n1aVar.H();
        ArrayList arrayList = new ArrayList(2);
        if (m1aVar != null) {
            arrayList.add(m1aVar);
        }
        if (m1aVar2 != null) {
            arrayList.add(m1aVar2);
        }
        this.f0 = (rod[]) arrayList.toArray(new rod[0]);
    }

    @Override // j0a
    public final int J() {
        Rect rect = this.b;
        int i = rect.top;
        m1a m1aVar = this.c0;
        int k0 = k0() + (m1aVar != null ? m1aVar.b.getHeight() : 0) + i;
        m1a m1aVar2 = this.d0;
        return k0 + (m1aVar2 != null ? m1aVar2.b.getHeight() : 0) + rect.bottom;
    }

    @Override // j0a
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        m1a m1aVar = this.d0;
        if (m1aVar != null) {
            i = m1aVar.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            m1a m1aVar2 = this.c0;
            if (m1aVar2 != null) {
                return m1aVar2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override // j0a
    public final int L() {
        m1a m1aVar = this.c0;
        int max = m1aVar != null ? Math.max(0, m1aVar.r()) : 0;
        m1a m1aVar2 = this.d0;
        if (m1aVar2 != null) {
            max = Math.max(max, m1aVar2.r());
        }
        Rect rect = this.b;
        return rect.left + max + rect.right;
    }

    @Override // j0a
    public final rod[] M() {
        return this.f0;
    }

    @Override // j0a
    public final void U() {
        m1a m1aVar = this.c0;
        if (m1aVar != null) {
            m1aVar.k(this.b0);
        }
        m1a m1aVar2 = this.d0;
        if (m1aVar2 != null) {
            m1aVar2.k(this.b0);
        }
    }

    @Override // j0a
    public final void W() {
        m1a m1aVar = this.c0;
        if (m1aVar != null) {
            m1aVar.h(this.b0);
        }
        m1a m1aVar2 = this.d0;
        if (m1aVar2 != null) {
            m1aVar2.h(this.b0);
        }
    }

    @Override // j0a
    public final void X(Canvas canvas) {
        m1a m1aVar = this.c0;
        if (m1aVar != null) {
            m1aVar.d(canvas, m1aVar.W);
        }
        m1a m1aVar2 = this.d0;
        if (m1aVar2 != null) {
            canvas.save();
            canvas.translate(j0(), k0() + (m1aVar != null ? m1aVar.b.getHeight() : 0));
            m1aVar2.d(canvas, m1aVar2.W);
            canvas.restore();
        }
    }

    @Override // j0a
    public final boolean Z(MotionEvent motionEvent) {
        m1a m1aVar = this.c0;
        int height = m1aVar != null ? m1aVar.b.getHeight() : 0;
        int k0 = k0();
        float y = motionEvent.getY();
        int i = this.b.top;
        float f = y - i;
        if (m1aVar != null && f >= 0.0f && f < height) {
            motionEvent.offsetLocation(0.0f, -i);
            boolean t = m1aVar.t(motionEvent);
            motionEvent.offsetLocation(0.0f, r5.top);
            return t;
        }
        m1a m1aVar2 = this.d0;
        if (m1aVar2 == null || f < height + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -r6);
        boolean t2 = m1aVar2.t(motionEvent);
        motionEvent.offsetLocation(j0, i + height + k0);
        return t2;
    }

    @Override // j0a
    public final void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        m1a m1aVar = this.c0;
        if (m1aVar != null) {
            m1aVar.c = i - m1aVar.f;
            m1aVar.d = i2;
            m1aVar.e = i3;
        }
        m1a m1aVar2 = this.d0;
        if (m1aVar2 != null) {
            m1aVar2.c = (j0() + i) - m1aVar2.f;
            m1aVar2.d = k0() + (m1aVar != null ? m1aVar.b.getHeight() : 0) + i2;
            m1aVar2.e = i3;
        }
    }

    public final int j0() {
        m1a m1aVar = this.d0;
        if (m1aVar == null || !this.e0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - m1aVar.r());
    }

    public final int k0() {
        if (this.c0 == null || this.d0 == null) {
            return 0;
        }
        return an.M(4.0f);
    }

    @Override // j0a
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        j0a.m(spannableStringBuilder, this.c0, null);
        m1a m1aVar = this.d0;
        if (m1aVar == null || (staticLayout = m1aVar.b) == null || TextUtils.isEmpty(staticLayout.getText())) {
            return;
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            spannableStringBuilder.append('\n');
        }
        spannableStringBuilder.append(staticLayout.getText());
    }

    @Override // j0a
    public final boolean w() {
        return false;
    }
}
