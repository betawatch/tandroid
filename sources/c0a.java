// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class c0a extends yz9 {
    public final c1a c0;
    public final c1a d0;
    public final boolean e0;
    public final u4c[] f0;

    public c0a(d1a d1aVar, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(d1aVar, rect, i);
        c1a c1aVar = !TextUtils.isEmpty(spannableStringBuilder) ? new c1a(d1aVar, spannableStringBuilder, this.c) : null;
        this.c0 = c1aVar;
        c1a c1aVar2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new c1a(d1aVar, spannableStringBuilder2, this.c);
        this.d0 = c1aVar2;
        this.e0 = d1aVar.H();
        ArrayList arrayList = new ArrayList(2);
        if (c1aVar != null) {
            arrayList.add(c1aVar);
        }
        if (c1aVar2 != null) {
            arrayList.add(c1aVar2);
        }
        this.f0 = (u4c[]) arrayList.toArray(new u4c[0]);
    }

    @Override // yz9
    public final int J() {
        Rect rect = this.b;
        int i = rect.top;
        c1a c1aVar = this.c0;
        int k0 = k0() + (c1aVar != null ? c1aVar.b.getHeight() : 0) + i;
        c1a c1aVar2 = this.d0;
        return k0 + (c1aVar2 != null ? c1aVar2.b.getHeight() : 0) + rect.bottom;
    }

    @Override // yz9
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        c1a c1aVar = this.d0;
        if (c1aVar != null) {
            i = c1aVar.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            c1a c1aVar2 = this.c0;
            if (c1aVar2 != null) {
                return c1aVar2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override // yz9
    public final int L() {
        c1a c1aVar = this.c0;
        int max = c1aVar != null ? Math.max(0, c1aVar.r()) : 0;
        c1a c1aVar2 = this.d0;
        if (c1aVar2 != null) {
            max = Math.max(max, c1aVar2.r());
        }
        Rect rect = this.b;
        return rect.left + max + rect.right;
    }

    @Override // yz9
    public final u4c[] M() {
        return this.f0;
    }

    @Override // yz9
    public final void U() {
        c1a c1aVar = this.c0;
        if (c1aVar != null) {
            c1aVar.k(this.b0);
        }
        c1a c1aVar2 = this.d0;
        if (c1aVar2 != null) {
            c1aVar2.k(this.b0);
        }
    }

    @Override // yz9
    public final void W() {
        c1a c1aVar = this.c0;
        if (c1aVar != null) {
            c1aVar.h(this.b0);
        }
        c1a c1aVar2 = this.d0;
        if (c1aVar2 != null) {
            c1aVar2.h(this.b0);
        }
    }

    @Override // yz9
    public final void X(Canvas canvas) {
        c1a c1aVar = this.c0;
        if (c1aVar != null) {
            c1aVar.d(canvas, c1aVar.W);
        }
        c1a c1aVar2 = this.d0;
        if (c1aVar2 != null) {
            canvas.save();
            canvas.translate(j0(), k0() + (c1aVar != null ? c1aVar.b.getHeight() : 0));
            c1aVar2.d(canvas, c1aVar2.W);
            canvas.restore();
        }
    }

    @Override // yz9
    public final boolean Z(MotionEvent motionEvent) {
        c1a c1aVar = this.c0;
        int height = c1aVar != null ? c1aVar.b.getHeight() : 0;
        int k0 = k0();
        float y = motionEvent.getY();
        int i = this.b.top;
        float f = y - i;
        if (c1aVar != null && f >= 0.0f && f < height) {
            motionEvent.offsetLocation(0.0f, -i);
            boolean t = c1aVar.t(motionEvent);
            motionEvent.offsetLocation(0.0f, r5.top);
            return t;
        }
        c1a c1aVar2 = this.d0;
        if (c1aVar2 == null || f < height + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -r6);
        boolean t2 = c1aVar2.t(motionEvent);
        motionEvent.offsetLocation(j0, i + height + k0);
        return t2;
    }

    @Override // yz9
    public final void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        c1a c1aVar = this.c0;
        if (c1aVar != null) {
            c1aVar.c = i - c1aVar.f;
            c1aVar.d = i2;
            c1aVar.e = i3;
        }
        c1a c1aVar2 = this.d0;
        if (c1aVar2 != null) {
            c1aVar2.c = (j0() + i) - c1aVar2.f;
            c1aVar2.d = k0() + (c1aVar != null ? c1aVar.b.getHeight() : 0) + i2;
            c1aVar2.e = i3;
        }
    }

    public final int j0() {
        c1a c1aVar = this.d0;
        if (c1aVar == null || !this.e0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - c1aVar.r());
    }

    public final int k0() {
        if (this.c0 == null || this.d0 == null) {
            return 0;
        }
        return cm.M(4.0f);
    }

    @Override // yz9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        yz9.m(spannableStringBuilder, this.c0, null);
        c1a c1aVar = this.d0;
        if (c1aVar == null || (staticLayout = c1aVar.b) == null || TextUtils.isEmpty(staticLayout.getText())) {
            return;
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            spannableStringBuilder.append('\n');
        }
        spannableStringBuilder.append(staticLayout.getText());
    }

    @Override // yz9
    public final boolean w() {
        return false;
    }
}
