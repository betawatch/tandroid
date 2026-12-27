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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class PollVotesAlert$UserCell extends LinearLayout implements ypd {
    public ArrayList H;
    public final /* synthetic */ sy8 I;
    public final vg0 a;
    public final j4b b;
    public final TextView c;
    public final TextView d;
    public final je0 e;
    public final lkb f;
    public TLRPC.User h;
    public TLRPC.Chat n;
    public CharSequence r;
    public boolean s;
    public int w;
    public boolean x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PollVotesAlert$UserCell(sy8 sy8Var, Context context) {
        super(context);
        this.I = sy8Var;
        this.y = 1.0f;
        setOrientation(0);
        setLayoutDirection(3);
        setWillNotDraw(false);
        setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        this.e = new je0((bqd) null);
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        vg0Var.setRoundRadius(an.M(18.0f));
        addView(vg0Var, hyg.t(34, 34, 16, 0, 0, 11, 0));
        j4b j4bVar = new j4b(context);
        this.b = j4bVar;
        int i = fqd.d5;
        hrd.W(j4bVar, i, null);
        j4bVar.setTypeface(an.o());
        j4bVar.setTextSize(16);
        j4bVar.setGravity((oo6.a0 ? 5 : 3) | 16);
        addView(j4bVar, hyg.q(0, 24, 1.0f, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        hrd.X(textView, fqd.l5, null);
        textView.setTextSize(1, 13.0f);
        addView(textView, hyg.q(-2, -2, 0.0f, 21, 4, 0, 2, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        hrd.X(textView2, i, null);
        textView2.setTextSize(1, 13.0f);
        addView(textView2, hyg.q(-2, -2, 0.0f, 21, 2, 0, 4, 0));
        this.f = new lkb(20, j4bVar);
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.t9));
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
        sy8 sy8Var = this.I;
        RectF rectF = sy8Var.F1;
        Paint paint = sy8Var.z1;
        if (this.x || this.y != 0.0f) {
            paint.setAlpha((int) (this.y * 255.0f));
            vg0 vg0Var = this.a;
            canvas.drawCircle((vg0Var.getMeasuredWidth() / 2) + vg0Var.getLeft(), (vg0Var.getMeasuredHeight() / 2) + vg0Var.getTop(), vg0Var.getMeasuredWidth() / 2, paint);
            if (this.w % 2 == 0) {
                M = an.M(65.0f);
                M2 = an.M(48.0f);
            } else {
                M = an.M(65.0f);
                M2 = an.M(60.0f);
            }
            if (oo6.a0) {
                M = (getMeasuredWidth() - M) - M2;
            }
            rectF.set(M, r6 - an.M(4.0f), M + M2, an.M(4.0f) + r6);
            canvas.drawRoundRect(rectF, an.M(4.0f), an.M(4.0f), paint);
            if (this.w % 2 == 0) {
                M3 = an.M(119.0f);
                M4 = an.M(60.0f);
            } else {
                M3 = an.M(131.0f);
                M4 = an.M(80.0f);
            }
            if (oo6.a0) {
                M3 = (getMeasuredWidth() - M3) - M4;
            }
            rectF.set(M3, r6 - an.M(4.0f), M3 + M4, an.M(4.0f) + r6);
            canvas.drawRoundRect(rectF, an.M(4.0f), an.M(4.0f), paint);
        }
        if (this.s) {
            canvas.drawLine(oo6.a0 ? 0.0f : an.M(64.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (oo6.a0 ? an.M(64.0f) : 0), getMeasuredHeight() - 1, fqd.h0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(48.0f) + (this.s ? 1 : 0), TLObject.FLAG_30));
    }

    public void setPlaceholderAlpha(float f) {
        this.y = f;
        invalidate();
    }

    @Override // ypd
    public final void updateColors() {
        lkb lkbVar = this.f;
        if (lkbVar != null) {
            try {
                nn nnVar = lkbVar.a;
                if (!(nnVar != null) || nnVar.J == null) {
                    return;
                }
                int i = fqd.t9;
                sy8 sy8Var = this.I;
                po poVar = sy8.K1;
                nnVar.k(Integer.valueOf(fqd.u0(i, sy8Var.K0)));
                j4b j4bVar = this.b;
                if (j4bVar != null) {
                    j4bVar.invalidate();
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
    }
}
