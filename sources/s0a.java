// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class s0a extends o0a {
    public final r1a c0;
    public final r1a d0;
    public final boolean e0;
    public final p5c[] f0;

    public s0a(s1a s1aVar, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(s1aVar, rect, i);
        r1a r1aVar = !TextUtils.isEmpty(spannableStringBuilder) ? new r1a(s1aVar, spannableStringBuilder, this.c) : null;
        this.c0 = r1aVar;
        r1a r1aVar2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new r1a(s1aVar, spannableStringBuilder2, this.c);
        this.d0 = r1aVar2;
        this.e0 = s1aVar.H();
        ArrayList arrayList = new ArrayList(2);
        if (r1aVar != null) {
            arrayList.add(r1aVar);
        }
        if (r1aVar2 != null) {
            arrayList.add(r1aVar2);
        }
        this.f0 = (p5c[]) arrayList.toArray(new p5c[0]);
    }

    @Override // o0a
    public final int J() {
        Rect rect = this.b;
        int i = rect.top;
        r1a r1aVar = this.c0;
        int k0 = k0() + (r1aVar != null ? r1aVar.b.getHeight() : 0) + i;
        r1a r1aVar2 = this.d0;
        return k0 + (r1aVar2 != null ? r1aVar2.b.getHeight() : 0) + rect.bottom;
    }

    @Override // o0a
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        r1a r1aVar = this.d0;
        if (r1aVar != null) {
            i = r1aVar.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            r1a r1aVar2 = this.c0;
            if (r1aVar2 != null) {
                return r1aVar2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override // o0a
    public final int L() {
        r1a r1aVar = this.c0;
        int max = r1aVar != null ? Math.max(0, r1aVar.r()) : 0;
        r1a r1aVar2 = this.d0;
        if (r1aVar2 != null) {
            max = Math.max(max, r1aVar2.r());
        }
        Rect rect = this.b;
        return rect.left + max + rect.right;
    }

    @Override // o0a
    public final p5c[] M() {
        return this.f0;
    }

    @Override // o0a
    public final void U() {
        r1a r1aVar = this.c0;
        if (r1aVar != null) {
            r1aVar.k(this.b0);
        }
        r1a r1aVar2 = this.d0;
        if (r1aVar2 != null) {
            r1aVar2.k(this.b0);
        }
    }

    @Override // o0a
    public final void W() {
        r1a r1aVar = this.c0;
        if (r1aVar != null) {
            r1aVar.h(this.b0);
        }
        r1a r1aVar2 = this.d0;
        if (r1aVar2 != null) {
            r1aVar2.h(this.b0);
        }
    }

    @Override // o0a
    public final void X(Canvas canvas) {
        r1a r1aVar = this.c0;
        if (r1aVar != null) {
            r1aVar.d(canvas, r1aVar.W);
        }
        r1a r1aVar2 = this.d0;
        if (r1aVar2 != null) {
            canvas.save();
            canvas.translate(j0(), k0() + (r1aVar != null ? r1aVar.b.getHeight() : 0));
            r1aVar2.d(canvas, r1aVar2.W);
            canvas.restore();
        }
    }

    @Override // o0a
    public final boolean Z(MotionEvent motionEvent) {
        r1a r1aVar = this.c0;
        int height = r1aVar != null ? r1aVar.b.getHeight() : 0;
        int k0 = k0();
        float y = motionEvent.getY();
        int i = this.b.top;
        float f = y - i;
        if (r1aVar != null && f >= 0.0f && f < height) {
            motionEvent.offsetLocation(0.0f, -i);
            boolean t = r1aVar.t(motionEvent);
            motionEvent.offsetLocation(0.0f, r5.top);
            return t;
        }
        r1a r1aVar2 = this.d0;
        if (r1aVar2 == null || f < height + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -r6);
        boolean t2 = r1aVar2.t(motionEvent);
        motionEvent.offsetLocation(j0, i + height + k0);
        return t2;
    }

    @Override // o0a
    public final void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        r1a r1aVar = this.c0;
        if (r1aVar != null) {
            r1aVar.c = i - r1aVar.f;
            r1aVar.d = i2;
            r1aVar.e = i3;
        }
        r1a r1aVar2 = this.d0;
        if (r1aVar2 != null) {
            r1aVar2.c = (j0() + i) - r1aVar2.f;
            r1aVar2.d = k0() + (r1aVar != null ? r1aVar.b.getHeight() : 0) + i2;
            r1aVar2.e = i3;
        }
    }

    public final int j0() {
        r1a r1aVar = this.d0;
        if (r1aVar == null || !this.e0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - r1aVar.r());
    }

    public final int k0() {
        if (this.c0 == null || this.d0 == null) {
            return 0;
        }
        return cn.M(4.0f);
    }

    @Override // o0a
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        o0a.m(spannableStringBuilder, this.c0, null);
        r1a r1aVar = this.d0;
        if (r1aVar == null || (staticLayout = r1aVar.b) == null || TextUtils.isEmpty(staticLayout.getText())) {
            return;
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            spannableStringBuilder.append('\n');
        }
        spannableStringBuilder.append(staticLayout.getText());
    }

    @Override // o0a
    public final boolean w() {
        return false;
    }
}
