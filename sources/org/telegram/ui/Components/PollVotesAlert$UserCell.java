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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public class PollVotesAlert$UserCell extends LinearLayout implements xsb {
    public ArrayList E;
    public final /* synthetic */ mn8 F;
    public final ne0 a;
    public final era b;
    public final TextView c;
    public final TextView d;
    public final bc0 e;
    public final c7b f;
    public TLRPC.User h;
    public TLRPC.Chat n;
    public CharSequence r;
    public boolean s;
    public int w;
    public boolean x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PollVotesAlert$UserCell(mn8 mn8Var, Context context) {
        super(context);
        this.F = mn8Var;
        this.y = 1.0f;
        setOrientation(0);
        setLayoutDirection(3);
        setWillNotDraw(false);
        setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        this.e = new bc0((atb) null);
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        ne0Var.setRoundRadius(gl.M(18.0f));
        addView(ne0Var, vxe.t(34, 34, 16, 0, 0, 11, 0));
        era eraVar = new era(context);
        this.b = eraVar;
        int i = etb.j5;
        cub.W(eraVar, i, null);
        eraVar.setTypeface(gl.o());
        eraVar.setTextSize(16);
        eraVar.setGravity((ue6.a0 ? 5 : 3) | 16);
        addView(eraVar, vxe.q(0, 24, 1.0f, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        cub.X(textView, etb.r5, null);
        textView.setTextSize(1, 13.0f);
        addView(textView, vxe.q(-2, -2, 0.0f, 21, 4, 0, 2, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        cub.X(textView2, i, null);
        textView2.setTextSize(1, 13.0f);
        addView(textView2, vxe.q(-2, -2, 0.0f, 21, 2, 0, 4, 0));
        this.f = new c7b(20, eraVar);
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.z9));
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
        mn8 mn8Var = this.F;
        RectF rectF = mn8Var.C1;
        Paint paint = mn8Var.w1;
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
            if (ue6.a0) {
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
            if (ue6.a0) {
                M3 = (getMeasuredWidth() - M3) - M4;
            }
            rectF.set(M3, r6 - gl.M(4.0f), M3 + M4, gl.M(4.0f) + r6);
            canvas.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), paint);
        }
        if (this.s) {
            canvas.drawLine(ue6.a0 ? 0.0f : gl.M(64.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ue6.a0 ? gl.M(64.0f) : 0), getMeasuredHeight() - 1, etb.j0);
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

    @Override // xsb
    public final void updateColors() {
        c7b c7bVar = this.f;
        if (c7bVar != null) {
            try {
                tl tlVar = c7bVar.a;
                if (!(tlVar != null) || tlVar.G == null) {
                    return;
                }
                int i = etb.z9;
                mn8 mn8Var = this.F;
                pm pmVar = mn8.H1;
                tlVar.k(Integer.valueOf(etb.v0(i, mn8Var.H0)));
                era eraVar = this.b;
                if (eraVar != null) {
                    eraVar.invalidate();
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }
}
