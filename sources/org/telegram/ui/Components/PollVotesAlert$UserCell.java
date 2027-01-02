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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class PollVotesAlert$UserCell extends LinearLayout implements xue {
    public ArrayList H;
    public final /* synthetic */ el8 I;
    public final vf0 a;
    public final nka b;
    public final TextView c;
    public final TextView d;
    public final md0 e;
    public final u38 f;
    public w8d h;
    public jlb n;
    public CharSequence r;
    public boolean s;
    public int w;
    public boolean x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PollVotesAlert$UserCell(el8 el8Var, Context context) {
        super(context);
        this.I = el8Var;
        this.y = 1.0f;
        setOrientation(0);
        setLayoutDirection(3);
        setWillNotDraw(false);
        setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        this.e = new md0((ave) null);
        vf0 vf0Var = new vf0(context);
        this.a = vf0Var;
        vf0Var.setRoundRadius(pm.M(18.0f));
        addView(vf0Var, f2i.t(34, 34, 16, 0, 0, 11, 0));
        nka nkaVar = new nka(context);
        this.b = nkaVar;
        int i = eve.d5;
        fwe.W(nkaVar, i, null);
        nkaVar.setTypeface(pm.o());
        nkaVar.setTextSize(16);
        nkaVar.setGravity((md6.a0 ? 5 : 3) | 16);
        addView(nkaVar, f2i.q(0, 24, 1.0f, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        fwe.X(textView, eve.l5, null);
        textView.setTextSize(1, 13.0f);
        addView(textView, f2i.q(-2, -2, 0.0f, 21, 4, 0, 2, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        fwe.X(textView2, i, null);
        textView2.setTextSize(1, 13.0f);
        addView(textView2, f2i.q(-2, -2, 0.0f, 21, 2, 0, 4, 0));
        this.f = new u38(20, nkaVar);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.t9));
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
        el8 el8Var = this.I;
        RectF rectF = el8Var.F1;
        Paint paint = el8Var.z1;
        if (this.x || this.y != 0.0f) {
            paint.setAlpha((int) (this.y * 255.0f));
            vf0 vf0Var = this.a;
            canvas.drawCircle((vf0Var.getMeasuredWidth() / 2) + vf0Var.getLeft(), (vf0Var.getMeasuredHeight() / 2) + vf0Var.getTop(), vf0Var.getMeasuredWidth() / 2, paint);
            if (this.w % 2 == 0) {
                M = pm.M(65.0f);
                M2 = pm.M(48.0f);
            } else {
                M = pm.M(65.0f);
                M2 = pm.M(60.0f);
            }
            if (md6.a0) {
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
            if (md6.a0) {
                M3 = (getMeasuredWidth() - M3) - M4;
            }
            rectF.set(M3, r6 - pm.M(4.0f), M3 + M4, pm.M(4.0f) + r6);
            canvas.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint);
        }
        if (this.s) {
            canvas.drawLine(md6.a0 ? 0.0f : pm.M(64.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (md6.a0 ? pm.M(64.0f) : 0), getMeasuredHeight() - 1, eve.h0);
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

    @Override // xue
    public final void updateColors() {
        u38 u38Var = this.f;
        if (u38Var != null) {
            try {
                cn cnVar = (cn) u38Var.b;
                if (!(cnVar != null) || cnVar.J == null) {
                    return;
                }
                int i = eve.t9;
                el8 el8Var = this.I;
                eo eoVar = el8.K1;
                cnVar.k(Integer.valueOf(eve.u0(i, el8Var.K0)));
                nka nkaVar = this.b;
                if (nkaVar != null) {
                    nkaVar.invalidate();
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }
}
