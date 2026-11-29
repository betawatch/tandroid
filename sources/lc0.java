// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class lc0 extends View {
    public jc0 a;
    public final mn b;
    public boolean c;
    public boolean d;
    public final g35 e;
    public Drawable f;
    public Drawable h;
    public boolean n;
    public Paint r;
    public Paint s;
    public boolean w;
    public final /* synthetic */ oc0 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc0(oc0 oc0Var, Context context) {
        super(context);
        this.x = oc0Var;
        mn mnVar = new mn(400L, hm.H);
        this.b = mnVar;
        this.e = new g35();
        mnVar.a = this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00b3, code lost:
    
        if (r14.n != (r14.d && r14.a == null)) goto L28;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Paint paint;
        super.onDraw(canvas);
        float f = this.c ? 1.0f : 0.0f;
        mn mnVar = this.b;
        mnVar.e(false, f);
        float measuredWidth = getMeasuredWidth() / 2.0f;
        float measuredHeight = getMeasuredHeight() / 2.0f;
        jc0 jc0Var = this.a;
        if (jc0Var != null) {
            int i = jc0Var.c;
            int i2 = jc0Var.d;
            int i3 = jc0Var.e;
            int i4 = jc0Var.f;
            g35 g35Var = this.e;
            g35Var.d(i, i2, i3, i4);
            g35Var.b(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            paint = g35Var.c;
        } else {
            if (this.s == null) {
                Paint paint2 = new Paint(1);
                this.s = paint2;
                paint2.setColor(brb.w0(null, brb.zf, false));
            }
            paint = this.s;
        }
        if (mnVar.c == 0.0f) {
            canvas.drawCircle(measuredWidth, measuredHeight, hm.L(15.0f), paint);
        } else {
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(hm.L(2.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, hm.N(13.5f), paint);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(measuredWidth, measuredHeight, te4.A(1.0f, mnVar.c, hm.L(5.0f), hm.L(10.0f)), paint);
        }
        if (this.w) {
            if (this.h != null) {
            }
            this.h = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
            boolean z = this.d && this.a == null;
            this.n = z;
            this.h.setColorFilter(new PorterDuffColorFilter(z ? brb.w0(null, brb.Bf, false) : -1, PorterDuff.Mode.SRC_IN));
            this.h.setBounds((int) (measuredWidth - (r1.getIntrinsicWidth() / 2.0f)), (int) (measuredHeight - (this.h.getIntrinsicHeight() / 2.0f)), (int) ((this.h.getIntrinsicWidth() / 2.0f) + measuredWidth), (int) ((this.h.getIntrinsicHeight() / 2.0f) + measuredHeight));
            float R1 = hm.R1(1.05f, 0.92f, mnVar.c);
            canvas.save();
            canvas.scale(R1, R1, measuredWidth, measuredHeight);
            this.h.draw(canvas);
            canvas.restore();
            return;
        }
        if (this.d) {
            if (this.a == null) {
                if (this.f == null) {
                    Drawable drawable = getContext().getDrawable(R.drawable.msg_filled_plus);
                    this.f = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(brb.w0(null, brb.Bf, false), PorterDuff.Mode.MULTIPLY));
                }
                this.f.setBounds((int) (measuredWidth - (r1.getIntrinsicWidth() / 2.0f)), (int) (measuredHeight - (this.f.getIntrinsicHeight() / 2.0f)), (int) ((this.f.getIntrinsicWidth() / 2.0f) + measuredWidth), (int) ((this.f.getIntrinsicHeight() / 2.0f) + measuredHeight));
                this.f.draw(canvas);
                return;
            }
            if (this.r == null) {
                Paint paint3 = new Paint(1);
                this.r = paint3;
                paint3.setColor(-1);
            }
            this.r.setAlpha(Math.round(Utilities.i(mnVar.c, 1.0f, 0.0f) * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, hm.L(1.5f), this.r);
            canvas.drawCircle(measuredWidth - (hm.L(5.0f) * mnVar.c), measuredHeight, hm.L(1.5f), this.r);
            canvas.drawCircle((hm.L(5.0f) * mnVar.c) + measuredWidth, measuredHeight, hm.L(1.5f), this.r);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.x.Q, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), TLObject.FLAG_30));
    }
}
