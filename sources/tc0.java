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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tc0 extends View {
    public rc0 a;
    public final fn b;
    public boolean c;
    public boolean d;
    public final r65 e;
    public Drawable f;
    public Drawable h;
    public boolean n;
    public Paint r;
    public Paint s;
    public boolean w;
    public final /* synthetic */ wc0 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc0(wc0 wc0Var, Context context) {
        super(context);
        this.x = wc0Var;
        fn fnVar = new fn(400L, am.H);
        this.b = fnVar;
        this.e = new r65();
        fnVar.a = this;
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
        fn fnVar = this.b;
        fnVar.e(false, f);
        float measuredWidth = getMeasuredWidth() / 2.0f;
        float measuredHeight = getMeasuredHeight() / 2.0f;
        rc0 rc0Var = this.a;
        if (rc0Var != null) {
            int i = rc0Var.c;
            int i2 = rc0Var.d;
            int i3 = rc0Var.e;
            int i4 = rc0Var.f;
            r65 r65Var = this.e;
            r65Var.d(i, i2, i3, i4);
            r65Var.b(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            paint = r65Var.c;
        } else {
            if (this.s == null) {
                Paint paint2 = new Paint(1);
                this.s = paint2;
                paint2.setColor(jwb.x0(null, jwb.zf, false));
            }
            paint = this.s;
        }
        if (fnVar.c == 0.0f) {
            canvas.drawCircle(measuredWidth, measuredHeight, am.M(15.0f), paint);
        } else {
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(am.M(2.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, am.O(13.5f), paint);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(measuredWidth, measuredHeight, ah4.A(1.0f, fnVar.c, am.M(5.0f), am.M(10.0f)), paint);
        }
        if (this.w) {
            if (this.h != null) {
            }
            this.h = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
            boolean z = this.d && this.a == null;
            this.n = z;
            this.h.setColorFilter(new PorterDuffColorFilter(z ? jwb.x0(null, jwb.Bf, false) : -1, PorterDuff.Mode.SRC_IN));
            this.h.setBounds((int) (measuredWidth - (r1.getIntrinsicWidth() / 2.0f)), (int) (measuredHeight - (this.h.getIntrinsicHeight() / 2.0f)), (int) ((this.h.getIntrinsicWidth() / 2.0f) + measuredWidth), (int) ((this.h.getIntrinsicHeight() / 2.0f) + measuredHeight));
            float U1 = am.U1(1.05f, 0.92f, fnVar.c);
            canvas.save();
            canvas.scale(U1, U1, measuredWidth, measuredHeight);
            this.h.draw(canvas);
            canvas.restore();
            return;
        }
        if (this.d) {
            if (this.a == null) {
                if (this.f == null) {
                    Drawable drawable = getContext().getDrawable(R.drawable.msg_filled_plus);
                    this.f = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(jwb.x0(null, jwb.Bf, false), PorterDuff.Mode.MULTIPLY));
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
            this.r.setAlpha(Math.round(Utilities.i(fnVar.c, 1.0f, 0.0f) * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, am.M(1.5f), this.r);
            canvas.drawCircle(measuredWidth - (am.M(5.0f) * fnVar.c), measuredHeight, am.M(1.5f), this.r);
            canvas.drawCircle((am.M(5.0f) * fnVar.c) + measuredWidth, measuredHeight, am.M(1.5f), this.r);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.x.P, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(48.0f), TLObject.FLAG_30));
    }
}
