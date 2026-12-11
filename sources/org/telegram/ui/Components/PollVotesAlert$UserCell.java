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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class PollVotesAlert$UserCell extends LinearLayout implements bwb {
    public ArrayList E;
    public final /* synthetic */ mq8 F;
    public final lf0 a;
    public final kua b;
    public final TextView c;
    public final TextView d;
    public final zc0 e;
    public final iab f;
    public TLRPC.User h;
    public TLRPC.Chat n;
    public CharSequence r;
    public boolean s;
    public int w;
    public boolean x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PollVotesAlert$UserCell(mq8 mq8Var, Context context) {
        super(context);
        this.F = mq8Var;
        this.y = 1.0f;
        setOrientation(0);
        setLayoutDirection(3);
        setWillNotDraw(false);
        setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
        this.e = new zc0((ewb) null);
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        lf0Var.setRoundRadius(am.M(18.0f));
        addView(lf0Var, b1f.t(34, 34, 16, 0, 0, 11, 0));
        kua kuaVar = new kua(context);
        this.b = kuaVar;
        int i = jwb.j5;
        hxb.W(kuaVar, i, null);
        kuaVar.setTypeface(am.o());
        kuaVar.setTextSize(16);
        kuaVar.setGravity((jh6.a0 ? 5 : 3) | 16);
        addView(kuaVar, b1f.q(0, 24, 1.0f, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        hxb.X(textView, jwb.r5, null);
        textView.setTextSize(1, 13.0f);
        addView(textView, b1f.q(-2, -2, 0.0f, 21, 4, 0, 2, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        hxb.X(textView2, i, null);
        textView2.setTextSize(1, 13.0f);
        addView(textView2, b1f.q(-2, -2, 0.0f, 21, 2, 0, 4, 0));
        this.f = new iab(20, kuaVar);
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.z9));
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
        mq8 mq8Var = this.F;
        RectF rectF = mq8Var.C1;
        Paint paint = mq8Var.w1;
        if (this.x || this.y != 0.0f) {
            paint.setAlpha((int) (this.y * 255.0f));
            lf0 lf0Var = this.a;
            canvas.drawCircle((lf0Var.getMeasuredWidth() / 2) + lf0Var.getLeft(), (lf0Var.getMeasuredHeight() / 2) + lf0Var.getTop(), lf0Var.getMeasuredWidth() / 2, paint);
            if (this.w % 2 == 0) {
                M = am.M(65.0f);
                M2 = am.M(48.0f);
            } else {
                M = am.M(65.0f);
                M2 = am.M(60.0f);
            }
            if (jh6.a0) {
                M = (getMeasuredWidth() - M) - M2;
            }
            rectF.set(M, r6 - am.M(4.0f), M + M2, am.M(4.0f) + r6);
            canvas.drawRoundRect(rectF, am.M(4.0f), am.M(4.0f), paint);
            if (this.w % 2 == 0) {
                M3 = am.M(119.0f);
                M4 = am.M(60.0f);
            } else {
                M3 = am.M(131.0f);
                M4 = am.M(80.0f);
            }
            if (jh6.a0) {
                M3 = (getMeasuredWidth() - M3) - M4;
            }
            rectF.set(M3, r6 - am.M(4.0f), M3 + M4, am.M(4.0f) + r6);
            canvas.drawRoundRect(rectF, am.M(4.0f), am.M(4.0f), paint);
        }
        if (this.s) {
            canvas.drawLine(jh6.a0 ? 0.0f : am.M(64.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (jh6.a0 ? am.M(64.0f) : 0), getMeasuredHeight() - 1, jwb.j0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(48.0f) + (this.s ? 1 : 0), TLObject.FLAG_30));
    }

    public void setPlaceholderAlpha(float f) {
        this.y = f;
        invalidate();
    }

    @Override // bwb
    public final void updateColors() {
        iab iabVar = this.f;
        if (iabVar != null) {
            try {
                nm nmVar = iabVar.a;
                if (!(nmVar != null) || nmVar.G == null) {
                    return;
                }
                int i = jwb.z9;
                mq8 mq8Var = this.F;
                on onVar = mq8.H1;
                nmVar.k(Integer.valueOf(jwb.w0(i, mq8Var.H0)));
                kua kuaVar = this.b;
                if (kuaVar != null) {
                    kuaVar.invalidate();
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }
}
