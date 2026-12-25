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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class PollVotesAlert$UserCell extends LinearLayout implements w6c {
    public ArrayList H;
    public final /* synthetic */ xy8 I;
    public final yg0 a;
    public final q4b b;
    public final TextView c;
    public final TextView d;
    public final le0 e;
    public final skb f;
    public TLRPC.User h;
    public TLRPC.Chat n;
    public CharSequence r;
    public boolean s;
    public int w;
    public boolean x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PollVotesAlert$UserCell(xy8 xy8Var, Context context) {
        super(context);
        this.I = xy8Var;
        this.y = 1.0f;
        setOrientation(0);
        setLayoutDirection(3);
        setWillNotDraw(false);
        setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        this.e = new le0((z6c) null);
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        yg0Var.setRoundRadius(cn.M(18.0f));
        addView(yg0Var, eff.t(34, 34, 16, 0, 0, 11, 0));
        q4b q4bVar = new q4b(context);
        this.b = q4bVar;
        int i = d7c.d5;
        f8c.W(q4bVar, i, null);
        q4bVar.setTypeface(cn.o());
        q4bVar.setTextSize(16);
        q4bVar.setGravity((uo6.a0 ? 5 : 3) | 16);
        addView(q4bVar, eff.q(0, 24, 1.0f, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        f8c.X(textView, d7c.l5, null);
        textView.setTextSize(1, 13.0f);
        addView(textView, eff.q(-2, -2, 0.0f, 21, 4, 0, 2, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        f8c.X(textView2, i, null);
        textView2.setTextSize(1, 13.0f);
        addView(textView2, eff.q(-2, -2, 0.0f, 21, 2, 0, 4, 0));
        this.f = new skb(20, q4bVar);
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.t9));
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
        xy8 xy8Var = this.I;
        RectF rectF = xy8Var.F1;
        Paint paint = xy8Var.z1;
        if (this.x || this.y != 0.0f) {
            paint.setAlpha((int) (this.y * 255.0f));
            yg0 yg0Var = this.a;
            canvas.drawCircle((yg0Var.getMeasuredWidth() / 2) + yg0Var.getLeft(), (yg0Var.getMeasuredHeight() / 2) + yg0Var.getTop(), yg0Var.getMeasuredWidth() / 2, paint);
            if (this.w % 2 == 0) {
                M = cn.M(65.0f);
                M2 = cn.M(48.0f);
            } else {
                M = cn.M(65.0f);
                M2 = cn.M(60.0f);
            }
            if (uo6.a0) {
                M = (getMeasuredWidth() - M) - M2;
            }
            rectF.set(M, r6 - cn.M(4.0f), M + M2, cn.M(4.0f) + r6);
            canvas.drawRoundRect(rectF, cn.M(4.0f), cn.M(4.0f), paint);
            if (this.w % 2 == 0) {
                M3 = cn.M(119.0f);
                M4 = cn.M(60.0f);
            } else {
                M3 = cn.M(131.0f);
                M4 = cn.M(80.0f);
            }
            if (uo6.a0) {
                M3 = (getMeasuredWidth() - M3) - M4;
            }
            rectF.set(M3, r6 - cn.M(4.0f), M3 + M4, cn.M(4.0f) + r6);
            canvas.drawRoundRect(rectF, cn.M(4.0f), cn.M(4.0f), paint);
        }
        if (this.s) {
            canvas.drawLine(uo6.a0 ? 0.0f : cn.M(64.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (uo6.a0 ? cn.M(64.0f) : 0), getMeasuredHeight() - 1, d7c.h0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f) + (this.s ? 1 : 0), TLObject.FLAG_30));
    }

    public void setPlaceholderAlpha(float f) {
        this.y = f;
        invalidate();
    }

    @Override // w6c
    public final void updateColors() {
        skb skbVar = this.f;
        if (skbVar != null) {
            try {
                pn pnVar = skbVar.a;
                if (!(pnVar != null) || pnVar.J == null) {
                    return;
                }
                int i = d7c.t9;
                xy8 xy8Var = this.I;
                ro roVar = xy8.K1;
                pnVar.k(Integer.valueOf(d7c.u0(i, xy8Var.K0)));
                q4b q4bVar = this.b;
                if (q4bVar != null) {
                    q4bVar.invalidate();
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }
}
