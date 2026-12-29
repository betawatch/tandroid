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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class PollVotesAlert$UserCell extends LinearLayout implements rle {
    public ArrayList H;
    public final /* synthetic */ at8 I;
    public final cg0 a;
    public final bwa b;
    public final TextView c;
    public final TextView d;
    public final sd0 e;
    public final wbb f;
    public k2d h;
    public bxb n;
    public CharSequence r;
    public boolean s;
    public int w;
    public boolean x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PollVotesAlert$UserCell(at8 at8Var, Context context) {
        super(context);
        this.I = at8Var;
        this.y = 1.0f;
        setOrientation(0);
        setLayoutDirection(3);
        setWillNotDraw(false);
        setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        this.e = new sd0((ule) null);
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(18.0f));
        addView(cg0Var, euh.t(34, 34, 16, 0, 0, 11, 0));
        bwa bwaVar = new bwa(context);
        this.b = bwaVar;
        int i = yle.d5;
        ane.W(bwaVar, i, null);
        bwaVar.setTypeface(nm.o());
        bwaVar.setTextSize(16);
        bwaVar.setGravity((fj6.a0 ? 5 : 3) | 16);
        addView(bwaVar, euh.q(0, 24, 1.0f, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        ane.X(textView, yle.l5, null);
        textView.setTextSize(1, 13.0f);
        addView(textView, euh.q(-2, -2, 0.0f, 21, 4, 0, 2, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        ane.X(textView2, i, null);
        textView2.setTextSize(1, 13.0f);
        addView(textView2, euh.q(-2, -2, 0.0f, 21, 2, 0, 4, 0));
        this.f = new wbb(20, bwaVar);
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.t9));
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
        this.f.a.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f.a.b();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int M;
        int M2;
        int M3;
        int M4;
        at8 at8Var = this.I;
        RectF rectF = at8Var.F1;
        Paint paint = at8Var.z1;
        if (this.x || this.y != 0.0f) {
            paint.setAlpha((int) (this.y * 255.0f));
            cg0 cg0Var = this.a;
            canvas.drawCircle((cg0Var.getMeasuredWidth() / 2) + cg0Var.getLeft(), (cg0Var.getMeasuredHeight() / 2) + cg0Var.getTop(), cg0Var.getMeasuredWidth() / 2, paint);
            if (this.w % 2 == 0) {
                M = nm.M(65.0f);
                M2 = nm.M(48.0f);
            } else {
                M = nm.M(65.0f);
                M2 = nm.M(60.0f);
            }
            if (fj6.a0) {
                M = (getMeasuredWidth() - M) - M2;
            }
            rectF.set(M, r6 - nm.M(4.0f), M + M2, nm.M(4.0f) + r6);
            canvas.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint);
            if (this.w % 2 == 0) {
                M3 = nm.M(119.0f);
                M4 = nm.M(60.0f);
            } else {
                M3 = nm.M(131.0f);
                M4 = nm.M(80.0f);
            }
            if (fj6.a0) {
                M3 = (getMeasuredWidth() - M3) - M4;
            }
            rectF.set(M3, r6 - nm.M(4.0f), M3 + M4, nm.M(4.0f) + r6);
            canvas.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint);
        }
        if (this.s) {
            canvas.drawLine(fj6.a0 ? 0.0f : nm.M(64.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fj6.a0 ? nm.M(64.0f) : 0), getMeasuredHeight() - 1, yle.h0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f) + (this.s ? 1 : 0), TLObject.FLAG_30));
    }

    public void setPlaceholderAlpha(float f) {
        this.y = f;
        invalidate();
    }

    @Override // rle
    public final void updateColors() {
        wbb wbbVar = this.f;
        if (wbbVar != null) {
            try {
                an anVar = wbbVar.a;
                if (!(anVar != null) || anVar.J == null) {
                    return;
                }
                int i = yle.t9;
                at8 at8Var = this.I;
                bo boVar = at8.K1;
                anVar.k(Integer.valueOf(yle.u0(i, at8Var.K0)));
                bwa bwaVar = this.b;
                if (bwaVar != null) {
                    bwaVar.invalidate();
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }
}
