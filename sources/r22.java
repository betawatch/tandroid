// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class r22 extends FrameLayout {
    public final vf0 a;
    public final xg0 b;
    public final nka c;
    public final cg2 d;
    public final md0 e;
    public w8d f;
    public int h;
    public CharSequence n;
    public CharSequence r;
    public w8d s;
    public String w;
    public boolean x;

    public r22(Context context, ave aveVar) {
        super(context);
        this.e = new md0(aveVar);
        vf0 vf0Var = new vf0(context);
        this.a = vf0Var;
        vf0Var.setRoundRadius(pm.M(23.0f));
        boolean z = md6.a0;
        addView(vf0Var, f2i.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 14.0f, 9.0f, z ? 14.0f : 0.0f, 0.0f));
        xg0 xg0Var = new xg0(context, (byte) 1);
        this.b = xg0Var;
        jq7.i(xg0Var);
        fwe.W(xg0Var, eve.d5, aveVar);
        xg0Var.setTypeface(pm.o());
        xg0Var.setTextSize(16);
        xg0Var.setGravity((md6.a0 ? 5 : 3) | 48);
        boolean z2 = md6.a0;
        addView(xg0Var, f2i.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 28.0f : 72.0f, 12.0f, z2 ? 72.0f : 28.0f, 0.0f));
        nka nkaVar = new nka(context);
        this.c = nkaVar;
        nkaVar.setTextSize(13);
        fwe.W(nkaVar, eve.k5, aveVar);
        nkaVar.setGravity((md6.a0 ? 5 : 3) | 48);
        boolean z3 = md6.a0;
        addView(nkaVar, f2i.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 28.0f : 72.0f, 36.0f, z3 ? 72.0f : 28.0f, 0.0f));
        cg2 cg2Var = new cg2(21, aveVar, context);
        this.d = cg2Var;
        cg2Var.b(-1, eve.X5, eve.e7);
        cg2Var.setDrawUnchecked(false);
        cg2Var.setDrawBackgroundAsArc(3);
        boolean z4 = md6.a0;
        addView(cg2Var, f2i.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 44.0f, 37.0f, z4 ? 44.0f : 0.0f, 0.0f));
    }

    public final void a(w8d w8dVar, CharSequence charSequence, q22 q22Var, boolean z) {
        vf0 vf0Var = this.a;
        xg0 xg0Var = this.b;
        if (w8dVar == null && charSequence == null) {
            this.r = null;
            this.n = null;
            xg0Var.l("", false);
            this.c.l("", false);
            vf0Var.setImageDrawable(null);
        } else {
            this.r = null;
            this.n = charSequence;
            this.f = w8dVar;
            this.x = z;
            setWillNotDraw(!z);
            md0 md0Var = this.e;
            w8d w8dVar2 = this.f;
            if (w8dVar2 != null) {
                md0Var.p(w8dVar2);
                x9d x9dVar = this.f.status;
            } else {
                CharSequence charSequence2 = this.n;
                long j = this.h;
                if (charSequence2 != null) {
                    md0Var.j(j, charSequence2.toString(), null, null);
                } else {
                    md0Var.j(j, "#", null, null);
                }
            }
            CharSequence charSequence3 = this.n;
            if (charSequence3 != null) {
                xg0Var.l(charSequence3, false);
            } else {
                w8d w8dVar3 = this.f;
                xg0Var.l(w8dVar3 != null ? hif.r(w8dVar3) : "", false);
            }
            setStatus(this.r);
            w8d w8dVar4 = this.f;
            if (w8dVar4 != null) {
                vf0Var.h(w8dVar4, md0Var);
            } else {
                vf0Var.setImageDrawable(md0Var);
            }
        }
        Utilities.e.b(new nx1(this, q22Var, (byte) 13));
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(md6.a0 ? 0.0f : pm.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (md6.a0 ? pm.M(70.0f) : 0), getMeasuredHeight() - 1, eve.h0);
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
        w8d w8dVar = this.f;
        if (w8dVar != null) {
            if (TextUtils.isEmpty(w8dVar.phone)) {
                this.c.l(md6.M0(2131747364, null), false);
            } else if (this.s != this.f && (str = this.w) != null) {
                this.c.l(str, false);
            } else {
                this.c.l("", false);
                Utilities.e.b(new p22(this, (byte) 0));
            }
        }
    }
}
