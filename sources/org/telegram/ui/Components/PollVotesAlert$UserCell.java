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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class PollVotesAlert$UserCell extends LinearLayout implements otb {
    public ArrayList E;
    public final /* synthetic */ ao8 F;
    public final af0 a;
    public final tra b;
    public final TextView c;
    public final TextView d;
    public final oc0 e;
    public final u7b f;
    public TLRPC.User h;
    public TLRPC.Chat n;
    public CharSequence r;
    public boolean s;
    public int w;
    public boolean x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PollVotesAlert$UserCell(ao8 ao8Var, Context context) {
        super(context);
        this.F = ao8Var;
        this.y = 1.0f;
        setOrientation(0);
        setLayoutDirection(3);
        setWillNotDraw(false);
        setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
        this.e = new oc0((rtb) null);
        af0 af0Var = new af0(context);
        this.a = af0Var;
        af0Var.setRoundRadius(ol.M(18.0f));
        addView(af0Var, sye.t(34, 34, 16, 0, 0, 11, 0));
        tra traVar = new tra(context);
        this.b = traVar;
        int i = wtb.j5;
        uub.W(traVar, i, null);
        traVar.setTypeface(ol.o());
        traVar.setTextSize(16);
        traVar.setGravity((of6.a0 ? 5 : 3) | 16);
        addView(traVar, sye.q(0, 24, 1.0f, 16, 0, 0, 0, 0));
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
        this.f = new u7b(20, traVar);
    }

    @Override // otb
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
        ao8 ao8Var = this.F;
        RectF rectF = ao8Var.C1;
        Paint paint = ao8Var.w1;
        if (this.x || this.y != 0.0f) {
            paint.setAlpha((int) (this.y * 255.0f));
            af0 af0Var = this.a;
            canvas.drawCircle((af0Var.getMeasuredWidth() / 2) + af0Var.getLeft(), (af0Var.getMeasuredHeight() / 2) + af0Var.getTop(), af0Var.getMeasuredWidth() / 2, paint);
            if (this.w % 2 == 0) {
                M = ol.M(65.0f);
                M2 = ol.M(48.0f);
            } else {
                M = ol.M(65.0f);
                M2 = ol.M(60.0f);
            }
            if (of6.a0) {
                M = (getMeasuredWidth() - M) - M2;
            }
            rectF.set(M, r6 - ol.M(4.0f), M + M2, ol.M(4.0f) + r6);
            canvas.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint);
            if (this.w % 2 == 0) {
                M3 = ol.M(119.0f);
                M4 = ol.M(60.0f);
            } else {
                M3 = ol.M(131.0f);
                M4 = ol.M(80.0f);
            }
            if (of6.a0) {
                M3 = (getMeasuredWidth() - M3) - M4;
            }
            rectF.set(M3, r6 - ol.M(4.0f), M3 + M4, ol.M(4.0f) + r6);
            canvas.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint);
        }
        if (this.s) {
            canvas.drawLine(of6.a0 ? 0.0f : ol.M(64.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (of6.a0 ? ol.M(64.0f) : 0), getMeasuredHeight() - 1, wtb.j0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(48.0f) + (this.s ? 1 : 0), TLObject.FLAG_30));
    }

    public void setPlaceholderAlpha(float f) {
        this.y = f;
        invalidate();
    }

    @Override // otb
    public final void updateColors() {
        u7b u7bVar = this.f;
        if (u7bVar != null) {
            try {
                bm bmVar = u7bVar.a;
                if (!(bmVar != null) || bmVar.G == null) {
                    return;
                }
                int i = wtb.z9;
                ao8 ao8Var = this.F;
                cn cnVar = ao8.H1;
                bmVar.k(Integer.valueOf(wtb.v0(i, ao8Var.H0)));
                tra traVar = this.b;
                if (traVar != null) {
                    traVar.invalidate();
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
    }
}
