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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class PollVotesAlert$UserCell extends LinearLayout implements kvb {
    public ArrayList E;
    public final /* synthetic */ rp8 F;
    public final gf0 a;
    public final tta b;
    public final TextView c;
    public final TextView d;
    public final uc0 e;
    public final r9b f;
    public TLRPC.User h;
    public TLRPC.Chat n;
    public CharSequence r;
    public boolean s;
    public int w;
    public boolean x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PollVotesAlert$UserCell(rp8 rp8Var, Context context) {
        super(context);
        this.F = rp8Var;
        this.y = 1.0f;
        setOrientation(0);
        setLayoutDirection(3);
        setWillNotDraw(false);
        setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
        this.e = new uc0((nvb) null);
        gf0 gf0Var = new gf0(context);
        this.a = gf0Var;
        gf0Var.setRoundRadius(ul.M(18.0f));
        addView(gf0Var, n0f.t(34, 34, 16, 0, 0, 11, 0));
        tta ttaVar = new tta(context);
        this.b = ttaVar;
        int i = svb.j5;
        qwb.W(ttaVar, i, null);
        ttaVar.setTypeface(ul.o());
        ttaVar.setTextSize(16);
        ttaVar.setGravity((fg6.a0 ? 5 : 3) | 16);
        addView(ttaVar, n0f.q(0, 24, 1.0f, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        qwb.X(textView, svb.r5, null);
        textView.setTextSize(1, 13.0f);
        addView(textView, n0f.q(-2, -2, 0.0f, 21, 4, 0, 2, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        qwb.X(textView2, i, null);
        textView2.setTextSize(1, 13.0f);
        addView(textView2, n0f.q(-2, -2, 0.0f, 21, 2, 0, 4, 0));
        this.f = new r9b(20, ttaVar);
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.z9));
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
        rp8 rp8Var = this.F;
        RectF rectF = rp8Var.C1;
        Paint paint = rp8Var.w1;
        if (this.x || this.y != 0.0f) {
            paint.setAlpha((int) (this.y * 255.0f));
            gf0 gf0Var = this.a;
            canvas.drawCircle((gf0Var.getMeasuredWidth() / 2) + gf0Var.getLeft(), (gf0Var.getMeasuredHeight() / 2) + gf0Var.getTop(), gf0Var.getMeasuredWidth() / 2, paint);
            if (this.w % 2 == 0) {
                M = ul.M(65.0f);
                M2 = ul.M(48.0f);
            } else {
                M = ul.M(65.0f);
                M2 = ul.M(60.0f);
            }
            if (fg6.a0) {
                M = (getMeasuredWidth() - M) - M2;
            }
            rectF.set(M, r6 - ul.M(4.0f), M + M2, ul.M(4.0f) + r6);
            canvas.drawRoundRect(rectF, ul.M(4.0f), ul.M(4.0f), paint);
            if (this.w % 2 == 0) {
                M3 = ul.M(119.0f);
                M4 = ul.M(60.0f);
            } else {
                M3 = ul.M(131.0f);
                M4 = ul.M(80.0f);
            }
            if (fg6.a0) {
                M3 = (getMeasuredWidth() - M3) - M4;
            }
            rectF.set(M3, r6 - ul.M(4.0f), M3 + M4, ul.M(4.0f) + r6);
            canvas.drawRoundRect(rectF, ul.M(4.0f), ul.M(4.0f), paint);
        }
        if (this.s) {
            canvas.drawLine(fg6.a0 ? 0.0f : ul.M(64.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fg6.a0 ? ul.M(64.0f) : 0), getMeasuredHeight() - 1, svb.j0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f) + (this.s ? 1 : 0), TLObject.FLAG_30));
    }

    public void setPlaceholderAlpha(float f) {
        this.y = f;
        invalidate();
    }

    @Override // kvb
    public final void updateColors() {
        r9b r9bVar = this.f;
        if (r9bVar != null) {
            try {
                hm hmVar = r9bVar.a;
                if (!(hmVar != null) || hmVar.G == null) {
                    return;
                }
                int i = svb.z9;
                rp8 rp8Var = this.F;
                in inVar = rp8.H1;
                hmVar.k(Integer.valueOf(svb.w0(i, rp8Var.H0)));
                tta ttaVar = this.b;
                if (ttaVar != null) {
                    ttaVar.invalidate();
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }
}
