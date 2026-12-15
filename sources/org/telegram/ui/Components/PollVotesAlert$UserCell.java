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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class PollVotesAlert$UserCell extends LinearLayout implements xxb {
    public ArrayList E;
    public final /* synthetic */ qr8 F;
    public final mf0 a;
    public final wva b;
    public final TextView c;
    public final TextView d;
    public final ad0 e;
    public final zbb f;
    public TLRPC.User h;
    public TLRPC.Chat n;
    public CharSequence r;
    public boolean s;
    public int w;
    public boolean x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PollVotesAlert$UserCell(qr8 qr8Var, Context context) {
        super(context);
        this.F = qr8Var;
        this.y = 1.0f;
        setOrientation(0);
        setLayoutDirection(3);
        setWillNotDraw(false);
        setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        this.e = new ad0((ayb) null);
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(18.0f));
        addView(mf0Var, j3f.t(34, 34, 16, 0, 0, 11, 0));
        wva wvaVar = new wva(context);
        this.b = wvaVar;
        int i = eyb.d5;
        gzb.W(wvaVar, i, null);
        wvaVar.setTypeface(bm.o());
        wvaVar.setTextSize(16);
        wvaVar.setGravity((ii6.a0 ? 5 : 3) | 16);
        addView(wvaVar, j3f.q(0, 24, 1.0f, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        gzb.X(textView, eyb.l5, null);
        textView.setTextSize(1, 13.0f);
        addView(textView, j3f.q(-2, -2, 0.0f, 21, 4, 0, 2, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        gzb.X(textView2, i, null);
        textView2.setTextSize(1, 13.0f);
        addView(textView2, j3f.q(-2, -2, 0.0f, 21, 2, 0, 4, 0));
        this.f = new zbb(20, wvaVar);
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.t9));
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
        qr8 qr8Var = this.F;
        RectF rectF = qr8Var.C1;
        Paint paint = qr8Var.w1;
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
            if (ii6.a0) {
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
            if (ii6.a0) {
                M3 = (getMeasuredWidth() - M3) - M4;
            }
            rectF.set(M3, r6 - bm.M(4.0f), M3 + M4, bm.M(4.0f) + r6);
            canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
        }
        if (this.s) {
            canvas.drawLine(ii6.a0 ? 0.0f : bm.M(64.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ii6.a0 ? bm.M(64.0f) : 0), getMeasuredHeight() - 1, eyb.h0);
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

    @Override // xxb
    public final void updateColors() {
        zbb zbbVar = this.f;
        if (zbbVar != null) {
            try {
                om omVar = zbbVar.a;
                if (!(omVar != null) || omVar.G == null) {
                    return;
                }
                int i = eyb.t9;
                qr8 qr8Var = this.F;
                pn pnVar = qr8.H1;
                omVar.k(Integer.valueOf(eyb.u0(i, qr8Var.H0)));
                wva wvaVar = this.b;
                if (wvaVar != null) {
                    wvaVar.invalidate();
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }
}
