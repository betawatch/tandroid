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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public class PollVotesAlert$UserCell extends LinearLayout implements ptb {
    public ArrayList E;
    public final /* synthetic */ bo8 F;
    public final bf0 a;
    public final ura b;
    public final TextView c;
    public final TextView d;
    public final pc0 e;
    public final v7b f;
    public TLRPC.User h;
    public TLRPC.Chat n;
    public CharSequence r;
    public boolean s;
    public int w;
    public boolean x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PollVotesAlert$UserCell(bo8 bo8Var, Context context) {
        super(context);
        this.F = bo8Var;
        this.y = 1.0f;
        setOrientation(0);
        setLayoutDirection(3);
        setWillNotDraw(false);
        setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
        this.e = new pc0((stb) null);
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        bf0Var.setRoundRadius(pl.M(18.0f));
        addView(bf0Var, sye.t(34, 34, 16, 0, 0, 11, 0));
        ura uraVar = new ura(context);
        this.b = uraVar;
        int i = wtb.j5;
        uub.W(uraVar, i, null);
        uraVar.setTypeface(pl.o());
        uraVar.setTextSize(16);
        uraVar.setGravity((qf6.a0 ? 5 : 3) | 16);
        addView(uraVar, sye.q(0, 24, 1.0f, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        uub.X(textView, wtb.r5, null);
        textView.setTextSize(1, 13.0f);
        addView(textView, sye.q(-2, -2, 0.0f, 21, 4, 0, 2, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        uub.X(textView2, i, null);
        textView2.setTextSize(1, 13.0f);
        addView(textView2, sye.q(-2, -2, 0.0f, 21, 2, 0, 4, 0));
        this.f = new v7b(20, uraVar);
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.z9));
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
        bo8 bo8Var = this.F;
        RectF rectF = bo8Var.C1;
        Paint paint = bo8Var.w1;
        if (this.x || this.y != 0.0f) {
            paint.setAlpha((int) (this.y * 255.0f));
            bf0 bf0Var = this.a;
            canvas.drawCircle((bf0Var.getMeasuredWidth() / 2) + bf0Var.getLeft(), (bf0Var.getMeasuredHeight() / 2) + bf0Var.getTop(), bf0Var.getMeasuredWidth() / 2, paint);
            if (this.w % 2 == 0) {
                M = pl.M(65.0f);
                M2 = pl.M(48.0f);
            } else {
                M = pl.M(65.0f);
                M2 = pl.M(60.0f);
            }
            if (qf6.a0) {
                M = (getMeasuredWidth() - M) - M2;
            }
            rectF.set(M, r6 - pl.M(4.0f), M + M2, pl.M(4.0f) + r6);
            canvas.drawRoundRect(rectF, pl.M(4.0f), pl.M(4.0f), paint);
            if (this.w % 2 == 0) {
                M3 = pl.M(119.0f);
                M4 = pl.M(60.0f);
            } else {
                M3 = pl.M(131.0f);
                M4 = pl.M(80.0f);
            }
            if (qf6.a0) {
                M3 = (getMeasuredWidth() - M3) - M4;
            }
            rectF.set(M3, r6 - pl.M(4.0f), M3 + M4, pl.M(4.0f) + r6);
            canvas.drawRoundRect(rectF, pl.M(4.0f), pl.M(4.0f), paint);
        }
        if (this.s) {
            canvas.drawLine(qf6.a0 ? 0.0f : pl.M(64.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (qf6.a0 ? pl.M(64.0f) : 0), getMeasuredHeight() - 1, wtb.j0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(48.0f) + (this.s ? 1 : 0), TLObject.FLAG_30));
    }

    public void setPlaceholderAlpha(float f) {
        this.y = f;
        invalidate();
    }

    @Override // ptb
    public final void updateColors() {
        v7b v7bVar = this.f;
        if (v7bVar != null) {
            try {
                cm cmVar = v7bVar.a;
                if (!(cmVar != null) || cmVar.G == null) {
                    return;
                }
                int i = wtb.z9;
                bo8 bo8Var = this.F;
                dn dnVar = bo8.H1;
                cmVar.k(Integer.valueOf(wtb.v0(i, bo8Var.H0)));
                ura uraVar = this.b;
                if (uraVar != null) {
                    uraVar.invalidate();
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }
}
