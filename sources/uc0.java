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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class uc0 extends View {
    public sc0 a;
    public final gn b;
    public boolean c;
    public boolean d;
    public final k75 e;
    public Drawable f;
    public Drawable h;
    public boolean n;
    public Paint r;
    public Paint s;
    public boolean w;
    public final /* synthetic */ xc0 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc0(xc0 xc0Var, Context context) {
        super(context);
        this.x = xc0Var;
        gn gnVar = new gn(400L, bm.H);
        this.b = gnVar;
        this.e = new k75();
        gnVar.a = this;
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
        gn gnVar = this.b;
        gnVar.e(false, f);
        float measuredWidth = getMeasuredWidth() / 2.0f;
        float measuredHeight = getMeasuredHeight() / 2.0f;
        sc0 sc0Var = this.a;
        if (sc0Var != null) {
            int i = sc0Var.c;
            int i2 = sc0Var.d;
            int i3 = sc0Var.e;
            int i4 = sc0Var.f;
            k75 k75Var = this.e;
            k75Var.d(i, i2, i3, i4);
            k75Var.b(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            paint = k75Var.c;
        } else {
            if (this.s == null) {
                Paint paint2 = new Paint(1);
                this.s = paint2;
                paint2.setColor(eyb.v0(null, eyb.tf, false));
            }
            paint = this.s;
        }
        if (gnVar.c == 0.0f) {
            canvas.drawCircle(measuredWidth, measuredHeight, bm.M(15.0f), paint);
        } else {
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(bm.M(2.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, bm.O(13.5f), paint);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(measuredWidth, measuredHeight, jo4.z(1.0f, gnVar.c, bm.M(5.0f), bm.M(10.0f)), paint);
        }
        if (this.w) {
            if (this.h != null) {
            }
            this.h = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
            boolean z = this.d && this.a == null;
            this.n = z;
            this.h.setColorFilter(new PorterDuffColorFilter(z ? eyb.v0(null, eyb.vf, false) : -1, PorterDuff.Mode.SRC_IN));
            this.h.setBounds((int) (measuredWidth - (r1.getIntrinsicWidth() / 2.0f)), (int) (measuredHeight - (this.h.getIntrinsicHeight() / 2.0f)), (int) ((this.h.getIntrinsicWidth() / 2.0f) + measuredWidth), (int) ((this.h.getIntrinsicHeight() / 2.0f) + measuredHeight));
            float U1 = bm.U1(1.05f, 0.92f, gnVar.c);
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
                    drawable.setColorFilter(new PorterDuffColorFilter(eyb.v0(null, eyb.vf, false), PorterDuff.Mode.MULTIPLY));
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
            this.r.setAlpha(Math.round(Utilities.i(gnVar.c, 1.0f, 0.0f) * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, bm.M(1.5f), this.r);
            canvas.drawCircle(measuredWidth - (bm.M(5.0f) * gnVar.c), measuredHeight, bm.M(1.5f), this.r);
            canvas.drawCircle((bm.M(5.0f) * gnVar.c) + measuredWidth, measuredHeight, bm.M(1.5f), this.r);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.x.P, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
    }
}
