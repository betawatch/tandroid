// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class e32 extends FrameLayout {
    public final wf0 a;
    public final yg0 b;
    public final kpa c;
    public final xg2 d;
    public final nd0 e;
    public s8d f;
    public int h;
    public CharSequence n;
    public CharSequence r;
    public s8d s;
    public String w;
    public boolean x;

    public e32(Context context, wue wueVar) {
        super(context);
        this.e = new nd0(wueVar);
        wf0 wf0Var = new wf0(context);
        this.a = wf0Var;
        wf0Var.setRoundRadius(pm.M(23.0f));
        boolean z = rf6.a0;
        addView(wf0Var, g2i.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 14.0f, 9.0f, z ? 14.0f : 0.0f, 0.0f));
        yg0 yg0Var = new yg0(context, (byte) 1);
        this.b = yg0Var;
        ws7.i(yg0Var);
        bwe.W(yg0Var, ave.d5, wueVar);
        yg0Var.setTypeface(pm.o());
        yg0Var.setTextSize(16);
        yg0Var.setGravity((rf6.a0 ? 5 : 3) | 48);
        boolean z2 = rf6.a0;
        addView(yg0Var, g2i.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 28.0f : 72.0f, 12.0f, z2 ? 72.0f : 28.0f, 0.0f));
        kpa kpaVar = new kpa(context);
        this.c = kpaVar;
        kpaVar.setTextSize(13);
        bwe.W(kpaVar, ave.k5, wueVar);
        kpaVar.setGravity((rf6.a0 ? 5 : 3) | 48);
        boolean z3 = rf6.a0;
        addView(kpaVar, g2i.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 28.0f : 72.0f, 36.0f, z3 ? 72.0f : 28.0f, 0.0f));
        xg2 xg2Var = new xg2(21, wueVar, context);
        this.d = xg2Var;
        xg2Var.b(-1, ave.X5, ave.e7);
        xg2Var.setDrawUnchecked(false);
        xg2Var.setDrawBackgroundAsArc(3);
        boolean z4 = rf6.a0;
        addView(xg2Var, g2i.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 44.0f, 37.0f, z4 ? 44.0f : 0.0f, 0.0f));
    }

    public final void a(s8d s8dVar, CharSequence charSequence, d32 d32Var, boolean z) {
        wf0 wf0Var = this.a;
        yg0 yg0Var = this.b;
        if (s8dVar == null && charSequence == null) {
            this.r = null;
            this.n = null;
            yg0Var.l("", false);
            this.c.l("", false);
            wf0Var.setImageDrawable(null);
        } else {
            this.r = null;
            this.n = charSequence;
            this.f = s8dVar;
            this.x = z;
            setWillNotDraw(!z);
            nd0 nd0Var = this.e;
            s8d s8dVar2 = this.f;
            if (s8dVar2 != null) {
                nd0Var.p(s8dVar2);
                t9d t9dVar = this.f.status;
            } else {
                CharSequence charSequence2 = this.n;
                long j = this.h;
                if (charSequence2 != null) {
                    nd0Var.j(j, charSequence2.toString(), null, null);
                } else {
                    nd0Var.j(j, "#", null, null);
                }
            }
            CharSequence charSequence3 = this.n;
            if (charSequence3 != null) {
                yg0Var.l(charSequence3, false);
            } else {
                s8d s8dVar3 = this.f;
                yg0Var.l(s8dVar3 != null ? iif.r(s8dVar3) : "", false);
            }
            setStatus(this.r);
            s8d s8dVar4 = this.f;
            if (s8dVar4 != null) {
                wf0Var.g(s8dVar4, nd0Var);
            } else {
                wf0Var.setImageDrawable(nd0Var);
            }
        }
        Utilities.e.b(new ay1(this, d32Var, (byte) 13));
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(rf6.a0 ? 0.0f : pm.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (rf6.a0 ? pm.M(70.0f) : 0), getMeasuredHeight() - 1, ave.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(64.0f) + (this.x ? 1 : 0), TLObject.FLAG_30));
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
        s8d s8dVar = this.f;
        if (s8dVar != null) {
            if (TextUtils.isEmpty(s8dVar.phone)) {
                this.c.l(rf6.M0(2131747364, null), false);
            } else if (this.s != this.f && (str = this.w) != null) {
                this.c.l(str, false);
            } else {
                this.c.l("", false);
                Utilities.e.b(new c32(this, (byte) 0));
            }
        }
    }
}
