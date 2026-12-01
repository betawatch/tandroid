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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class PollVotesAlert$UserCell extends LinearLayout implements vsb {
    public ArrayList E;
    public final /* synthetic */ ln8 F;
    public final ne0 a;
    public final dra b;
    public final TextView c;
    public final TextView d;
    public final bc0 e;
    public final b7b f;
    public TLRPC.User h;
    public TLRPC.Chat n;
    public CharSequence r;
    public boolean s;
    public int w;
    public boolean x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PollVotesAlert$UserCell(ln8 ln8Var, Context context) {
        super(context);
        this.F = ln8Var;
        this.y = 1.0f;
        setOrientation(0);
        setLayoutDirection(3);
        setWillNotDraw(false);
        setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        this.e = new bc0((ysb) null);
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        ne0Var.setRoundRadius(gl.M(18.0f));
        addView(ne0Var, uxe.t(34, 34, 16, 0, 0, 11, 0));
        dra draVar = new dra(context);
        this.b = draVar;
        int i = ctb.j5;
        aub.W(draVar, i, null);
        draVar.setTypeface(gl.o());
        draVar.setTextSize(16);
        draVar.setGravity((ve6.a0 ? 5 : 3) | 16);
        addView(draVar, uxe.q(0, 24, 1.0f, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        aub.X(textView, ctb.r5, null);
        textView.setTextSize(1, 13.0f);
        addView(textView, uxe.q(-2, -2, 0.0f, 21, 4, 0, 2, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        aub.X(textView2, i, null);
        textView2.setTextSize(1, 13.0f);
        addView(textView2, uxe.q(-2, -2, 0.0f, 21, 2, 0, 4, 0));
        this.f = new b7b(20, draVar);
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.z9));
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
        ln8 ln8Var = this.F;
        RectF rectF = ln8Var.C1;
        Paint paint = ln8Var.w1;
        if (this.x || this.y != 0.0f) {
            paint.setAlpha((int) (this.y * 255.0f));
            ne0 ne0Var = this.a;
            canvas.drawCircle((ne0Var.getMeasuredWidth() / 2) + ne0Var.getLeft(), (ne0Var.getMeasuredHeight() / 2) + ne0Var.getTop(), ne0Var.getMeasuredWidth() / 2, paint);
            if (this.w % 2 == 0) {
                M = gl.M(65.0f);
                M2 = gl.M(48.0f);
            } else {
                M = gl.M(65.0f);
                M2 = gl.M(60.0f);
            }
            if (ve6.a0) {
                M = (getMeasuredWidth() - M) - M2;
            }
            rectF.set(M, r6 - gl.M(4.0f), M + M2, gl.M(4.0f) + r6);
            canvas.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), paint);
            if (this.w % 2 == 0) {
                M3 = gl.M(119.0f);
                M4 = gl.M(60.0f);
            } else {
                M3 = gl.M(131.0f);
                M4 = gl.M(80.0f);
            }
            if (ve6.a0) {
                M3 = (getMeasuredWidth() - M3) - M4;
            }
            rectF.set(M3, r6 - gl.M(4.0f), M3 + M4, gl.M(4.0f) + r6);
            canvas.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), paint);
        }
        if (this.s) {
            canvas.drawLine(ve6.a0 ? 0.0f : gl.M(64.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ve6.a0 ? gl.M(64.0f) : 0), getMeasuredHeight() - 1, ctb.j0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f) + (this.s ? 1 : 0), TLObject.FLAG_30));
    }

    public void setPlaceholderAlpha(float f) {
        this.y = f;
        invalidate();
    }

    @Override // vsb
    public final void updateColors() {
        b7b b7bVar = this.f;
        if (b7bVar != null) {
            try {
                tl tlVar = b7bVar.a;
                if (!(tlVar != null) || tlVar.G == null) {
                    return;
                }
                int i = ctb.z9;
                ln8 ln8Var = this.F;
                pm pmVar = ln8.H1;
                tlVar.k(Integer.valueOf(ctb.v0(i, ln8Var.H0)));
                dra draVar = this.b;
                if (draVar != null) {
                    draVar.invalidate();
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }
}
