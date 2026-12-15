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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class PollVotesAlert$UserCell extends LinearLayout implements vxb {
    public ArrayList E;
    public final /* synthetic */ pr8 F;
    public final mf0 a;
    public final vva b;
    public final TextView c;
    public final TextView d;
    public final ad0 e;
    public final ybb f;
    public TLRPC.User h;
    public TLRPC.Chat n;
    public CharSequence r;
    public boolean s;
    public int w;
    public boolean x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PollVotesAlert$UserCell(pr8 pr8Var, Context context) {
        super(context);
        this.F = pr8Var;
        this.y = 1.0f;
        setOrientation(0);
        setLayoutDirection(3);
        setWillNotDraw(false);
        setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        this.e = new ad0((yxb) null);
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(18.0f));
        addView(mf0Var, h3f.t(34, 34, 16, 0, 0, 11, 0));
        vva vvaVar = new vva(context);
        this.b = vvaVar;
        int i = cyb.d5;
        ezb.W(vvaVar, i, null);
        vvaVar.setTypeface(bm.o());
        vvaVar.setTextSize(16);
        vvaVar.setGravity((hi6.a0 ? 5 : 3) | 16);
        addView(vvaVar, h3f.q(0, 24, 1.0f, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        ezb.X(textView, cyb.l5, null);
        textView.setTextSize(1, 13.0f);
        addView(textView, h3f.q(-2, -2, 0.0f, 21, 4, 0, 2, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        ezb.X(textView2, i, null);
        textView2.setTextSize(1, 13.0f);
        addView(textView2, h3f.q(-2, -2, 0.0f, 21, 2, 0, 4, 0));
        this.f = new ybb(20, vvaVar);
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.t9));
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
        pr8 pr8Var = this.F;
        RectF rectF = pr8Var.C1;
        Paint paint = pr8Var.w1;
        if (this.x || this.y != 0.0f) {
            paint.setAlpha((int) (this.y * 255.0f));
            mf0 mf0Var = this.a;
            canvas.drawCircle((mf0Var.getMeasuredWidth() / 2) + mf0Var.getLeft(), (mf0Var.getMeasuredHeight() / 2) + mf0Var.getTop(), mf0Var.getMeasuredWidth() / 2, paint);
            if (this.w % 2 == 0) {
                M = bm.M(65.0f);
                M2 = bm.M(48.0f);
            } else {
                M = bm.M(65.0f);
                M2 = bm.M(60.0f);
            }
            if (hi6.a0) {
                M = (getMeasuredWidth() - M) - M2;
            }
            rectF.set(M, r6 - bm.M(4.0f), M + M2, bm.M(4.0f) + r6);
            canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
            if (this.w % 2 == 0) {
                M3 = bm.M(119.0f);
                M4 = bm.M(60.0f);
            } else {
                M3 = bm.M(131.0f);
                M4 = bm.M(80.0f);
            }
            if (hi6.a0) {
                M3 = (getMeasuredWidth() - M3) - M4;
            }
            rectF.set(M3, r6 - bm.M(4.0f), M3 + M4, bm.M(4.0f) + r6);
            canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
        }
        if (this.s) {
            canvas.drawLine(hi6.a0 ? 0.0f : bm.M(64.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (hi6.a0 ? bm.M(64.0f) : 0), getMeasuredHeight() - 1, cyb.h0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f) + (this.s ? 1 : 0), TLObject.FLAG_30));
    }

    public void setPlaceholderAlpha(float f) {
        this.y = f;
        invalidate();
    }

    @Override // vxb
    public final void updateColors() {
        ybb ybbVar = this.f;
        if (ybbVar != null) {
            try {
                om omVar = ybbVar.a;
                if (!(omVar != null) || omVar.G == null) {
                    return;
                }
                int i = cyb.t9;
                pr8 pr8Var = this.F;
                pn pnVar = pr8.H1;
                omVar.k(Integer.valueOf(cyb.u0(i, pr8Var.H0)));
                vva vvaVar = this.b;
                if (vvaVar != null) {
                    vvaVar.invalidate();
                }
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
    }
}
