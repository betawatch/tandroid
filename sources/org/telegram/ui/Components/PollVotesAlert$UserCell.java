package org.telegram.ui.Components;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class PollVotesAlert$UserCell extends LinearLayout implements tue {
    public ArrayList H;
    public final /* synthetic */ do8 I;
    public final wf0 a;
    public final kpa b;
    public final TextView c;
    public final TextView d;
    public final nd0 e;
    public final k49 f;
    public s8d h;
    public iqb n;
    public CharSequence r;
    public boolean s;
    public int w;
    public boolean x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PollVotesAlert$UserCell(do8 do8Var, Context context) {
        super(context);
        this.I = do8Var;
        this.y = 1.0f;
        setOrientation(0);
        setLayoutDirection(3);
        setWillNotDraw(false);
        setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        this.e = new nd0((wue) null);
        wf0 wf0Var = new wf0(context);
        this.a = wf0Var;
        wf0Var.setRoundRadius(pm.M(18.0f));
        addView(wf0Var, g2i.t(34, 34, 16, 0, 0, 11, 0));
        kpa kpaVar = new kpa(context);
        this.b = kpaVar;
        int i = ave.d5;
        bwe.W(kpaVar, i, null);
        kpaVar.setTypeface(pm.o());
        kpaVar.setTextSize(16);
        kpaVar.setGravity((rf6.a0 ? 5 : 3) | 16);
        addView(kpaVar, g2i.q(0, 24, 1.0f, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        bwe.X(textView, ave.l5, null);
        textView.setTextSize(1, 13.0f);
        addView(textView, g2i.q(-2, -2, 0.0f, 21, 4, 0, 2, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        bwe.X(textView2, i, null);
        textView2.setTextSize(1, 13.0f);
        addView(textView2, g2i.q(-2, -2, 0.0f, 21, 2, 0, 4, 0));
        this.f = new k49(20, kpaVar);
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.t9));
    }

    public float getPlaceholderAlpha() {
        return this.y;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((cn) this.f.b).a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ((cn) this.f.b).b();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int M;
        int M2;
        int M3;
        int M4;
        do8 do8Var = this.I;
        RectF rectF = do8Var.F1;
        Paint paint = do8Var.z1;
        if (this.x || this.y != 0.0f) {
            paint.setAlpha((int) (this.y * 255.0f));
            wf0 wf0Var = this.a;
            canvas.drawCircle((wf0Var.getMeasuredWidth() / 2) + wf0Var.getLeft(), (wf0Var.getMeasuredHeight() / 2) + wf0Var.getTop(), wf0Var.getMeasuredWidth() / 2, paint);
            if (this.w % 2 == 0) {
                M = pm.M(65.0f);
                M2 = pm.M(48.0f);
            } else {
                M = pm.M(65.0f);
                M2 = pm.M(60.0f);
            }
            if (rf6.a0) {
                M = (getMeasuredWidth() - M) - M2;
            }
            rectF.set(M, r6 - pm.M(4.0f), M + M2, pm.M(4.0f) + r6);
            canvas.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint);
            if (this.w % 2 == 0) {
                M3 = pm.M(119.0f);
                M4 = pm.M(60.0f);
            } else {
                M3 = pm.M(131.0f);
                M4 = pm.M(80.0f);
            }
            if (rf6.a0) {
                M3 = (getMeasuredWidth() - M3) - M4;
            }
            rectF.set(M3, r6 - pm.M(4.0f), M3 + M4, pm.M(4.0f) + r6);
            canvas.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint);
        }
        if (this.s) {
            canvas.drawLine(rf6.a0 ? 0.0f : pm.M(64.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (rf6.a0 ? pm.M(64.0f) : 0), getMeasuredHeight() - 1, ave.h0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(48.0f) + (this.s ? 1 : 0), TLObject.FLAG_30));
    }

    public void setPlaceholderAlpha(float f) {
        this.y = f;
        invalidate();
    }

    @Override // tue
    public final void updateColors() {
        k49 k49Var = this.f;
        if (k49Var != null) {
            try {
                cn cnVar = (cn) k49Var.b;
                if (!(cnVar != null) || cnVar.J == null) {
                    return;
                }
                int i = ave.t9;
                do8 do8Var = this.I;
                eo eoVar = do8.K1;
                cnVar.k(Integer.valueOf(ave.u0(i, do8Var.K0)));
                kpa kpaVar = this.b;
                if (kpaVar != null) {
                    kpaVar.invalidate();
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }
}
