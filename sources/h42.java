// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class h42 extends FrameLayout {
    public final cg0 a;
    public final eh0 b;
    public final hua c;
    public final ji2 d;
    public final sd0 e;
    public qzc f;
    public int h;
    public CharSequence n;
    public CharSequence r;
    public qzc s;
    public String w;
    public boolean x;

    public h42(Context context, wie wieVar) {
        super(context);
        this.e = new sd0(wieVar);
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(23.0f));
        boolean z = ki6.a0;
        addView(cg0Var, nqh.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 14.0f, 9.0f, z ? 14.0f : 0.0f, 0.0f));
        eh0 eh0Var = new eh0(context, (byte) 1);
        this.b = eh0Var;
        yv7.i(eh0Var);
        cke.W(eh0Var, aje.d5, wieVar);
        eh0Var.setTypeface(nm.o());
        eh0Var.setTextSize(16);
        eh0Var.setGravity((ki6.a0 ? 5 : 3) | 48);
        boolean z2 = ki6.a0;
        addView(eh0Var, nqh.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 28.0f : 72.0f, 12.0f, z2 ? 72.0f : 28.0f, 0.0f));
        hua huaVar = new hua(context);
        this.c = huaVar;
        huaVar.setTextSize(13);
        cke.W(huaVar, aje.k5, wieVar);
        huaVar.setGravity((ki6.a0 ? 5 : 3) | 48);
        boolean z3 = ki6.a0;
        addView(huaVar, nqh.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 28.0f : 72.0f, 36.0f, z3 ? 72.0f : 28.0f, 0.0f));
        ji2 ji2Var = new ji2(21, wieVar, context);
        this.d = ji2Var;
        ji2Var.b(-1, aje.X5, aje.e7);
        ji2Var.setDrawUnchecked(false);
        ji2Var.setDrawBackgroundAsArc(3);
        boolean z4 = ki6.a0;
        addView(ji2Var, nqh.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 44.0f, 37.0f, z4 ? 44.0f : 0.0f, 0.0f));
    }

    public final void a(qzc qzcVar, CharSequence charSequence, g42 g42Var, boolean z) {
        cg0 cg0Var = this.a;
        eh0 eh0Var = this.b;
        if (qzcVar == null && charSequence == null) {
            this.r = null;
            this.n = null;
            eh0Var.l("", false);
            this.c.l("", false);
            cg0Var.setImageDrawable(null);
        } else {
            this.r = null;
            this.n = charSequence;
            this.f = qzcVar;
            this.x = z;
            setWillNotDraw(!z);
            sd0 sd0Var = this.e;
            qzc qzcVar2 = this.f;
            if (qzcVar2 != null) {
                sd0Var.p(qzcVar2);
                n0d n0dVar = this.f.status;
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
                qzc qzcVar3 = this.f;
                eh0Var.l(qzcVar3 != null ? n6f.r(qzcVar3) : "", false);
            }
            setStatus(this.r);
            qzc qzcVar4 = this.f;
            if (qzcVar4 != null) {
                cg0Var.g(qzcVar4, sd0Var);
            } else {
                cg0Var.setImageDrawable(sd0Var);
            }
        }
        Utilities.e.b(new az1(this, g42Var, (byte) 13));
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(ki6.a0 ? 0.0f : nm.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ki6.a0 ? nm.M(70.0f) : 0), getMeasuredHeight() - 1, aje.h0);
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
        qzc qzcVar = this.f;
        if (qzcVar != null) {
            if (TextUtils.isEmpty(qzcVar.phone)) {
                this.c.l(ki6.M0(2131747397, null), false);
            } else if (this.s != this.f && (str = this.w) != null) {
                this.c.l(str, false);
            } else {
                this.c.l("", false);
                Utilities.e.b(new f42(this, (byte) 0));
            }
        }
    }
}
