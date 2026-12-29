// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class i42 extends FrameLayout {
    public final cg0 a;
    public final eh0 b;
    public final bwa c;
    public final ki2 d;
    public final sd0 e;
    public k2d f;
    public int h;
    public CharSequence n;
    public CharSequence r;
    public k2d s;
    public String w;
    public boolean x;

    public i42(Context context, ule uleVar) {
        super(context);
        this.e = new sd0(uleVar);
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(23.0f));
        boolean z = fj6.a0;
        addView(cg0Var, euh.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 14.0f, 9.0f, z ? 14.0f : 0.0f, 0.0f));
        eh0 eh0Var = new eh0(context, (byte) 1);
        this.b = eh0Var;
        ex7.i(eh0Var);
        ane.W(eh0Var, yle.d5, uleVar);
        eh0Var.setTypeface(nm.o());
        eh0Var.setTextSize(16);
        eh0Var.setGravity((fj6.a0 ? 5 : 3) | 48);
        boolean z2 = fj6.a0;
        addView(eh0Var, euh.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 28.0f : 72.0f, 12.0f, z2 ? 72.0f : 28.0f, 0.0f));
        bwa bwaVar = new bwa(context);
        this.c = bwaVar;
        bwaVar.setTextSize(13);
        ane.W(bwaVar, yle.k5, uleVar);
        bwaVar.setGravity((fj6.a0 ? 5 : 3) | 48);
        boolean z3 = fj6.a0;
        addView(bwaVar, euh.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 28.0f : 72.0f, 36.0f, z3 ? 72.0f : 28.0f, 0.0f));
        ki2 ki2Var = new ki2(21, uleVar, context);
        this.d = ki2Var;
        ki2Var.b(-1, yle.X5, yle.e7);
        ki2Var.setDrawUnchecked(false);
        ki2Var.setDrawBackgroundAsArc(3);
        boolean z4 = fj6.a0;
        addView(ki2Var, euh.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 44.0f, 37.0f, z4 ? 44.0f : 0.0f, 0.0f));
    }

    public final void a(k2d k2dVar, CharSequence charSequence, h42 h42Var, boolean z) {
        cg0 cg0Var = this.a;
        eh0 eh0Var = this.b;
        if (k2dVar == null && charSequence == null) {
            this.r = null;
            this.n = null;
            eh0Var.l("", false);
            this.c.l("", false);
            cg0Var.setImageDrawable(null);
        } else {
            this.r = null;
            this.n = charSequence;
            this.f = k2dVar;
            this.x = z;
            setWillNotDraw(!z);
            sd0 sd0Var = this.e;
            k2d k2dVar2 = this.f;
            if (k2dVar2 != null) {
                sd0Var.p(k2dVar2);
                h3d h3dVar = this.f.status;
            } else {
                CharSequence charSequence2 = this.n;
                long j = this.h;
                if (charSequence2 != null) {
                    sd0Var.j(j, charSequence2.toString(), null, null);
                } else {
                    sd0Var.j(j, "#", null, null);
                }
            }
            CharSequence charSequence3 = this.n;
            if (charSequence3 != null) {
                eh0Var.l(charSequence3, false);
            } else {
                k2d k2dVar3 = this.f;
                eh0Var.l(k2dVar3 != null ? faf.r(k2dVar3) : "", false);
            }
            setStatus(this.r);
            k2d k2dVar4 = this.f;
            if (k2dVar4 != null) {
                cg0Var.g(k2dVar4, sd0Var);
            } else {
                cg0Var.setImageDrawable(sd0Var);
            }
        }
        Utilities.e.b(new bz1(this, h42Var, (byte) 13));
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(fj6.a0 ? 0.0f : nm.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fj6.a0 ? nm.M(70.0f) : 0), getMeasuredHeight() - 1, yle.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(64.0f) + (this.x ? 1 : 0), TLObject.FLAG_30));
    }

    public void setCurrentId(int i) {
        this.h = i;
    }

    public void setStatus(CharSequence charSequence) {
        String str;
        this.r = charSequence;
        if (charSequence != null) {
            this.c.l(charSequence, false);
            return;
        }
        k2d k2dVar = this.f;
        if (k2dVar != null) {
            if (TextUtils.isEmpty(k2dVar.phone)) {
                this.c.l(fj6.M0(2131747364, null), false);
            } else if (this.s != this.f && (str = this.w) != null) {
                this.c.l(str, false);
            } else {
                this.c.l("", false);
                Utilities.e.b(new g42(this, (byte) 0));
            }
        }
    }
}
