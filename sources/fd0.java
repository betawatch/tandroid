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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fd0 extends View {
    public dd0 a;
    public final hn b;
    public boolean c;
    public boolean d;
    public final ac5 e;
    public Drawable f;
    public Drawable h;
    public boolean n;
    public Paint r;
    public Paint s;
    public boolean w;
    public final /* synthetic */ id0 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd0(id0 id0Var, Context context) {
        super(context);
        this.x = id0Var;
        hn hnVar = new hn(400L, cm.H);
        this.b = hnVar;
        this.e = new ac5();
        hnVar.a = this;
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
        hn hnVar = this.b;
        hnVar.e(false, f);
        float measuredWidth = getMeasuredWidth() / 2.0f;
        float measuredHeight = getMeasuredHeight() / 2.0f;
        dd0 dd0Var = this.a;
        if (dd0Var != null) {
            int i = dd0Var.c;
            int i2 = dd0Var.d;
            int i3 = dd0Var.e;
            int i4 = dd0Var.f;
            ac5 ac5Var = this.e;
            ac5Var.d(i, i2, i3, i4);
            ac5Var.b(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            paint = ac5Var.c;
        } else {
            if (this.s == null) {
                Paint paint2 = new Paint(1);
                this.s = paint2;
                paint2.setColor(j6c.v0(null, j6c.tf, false));
            }
            paint = this.s;
        }
        if (hnVar.c == 0.0f) {
            canvas.drawCircle(measuredWidth, measuredHeight, cm.M(15.0f), paint);
        } else {
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(cm.M(2.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, cm.O(13.5f), paint);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(measuredWidth, measuredHeight, nk4.z(1.0f, hnVar.c, cm.M(5.0f), cm.M(10.0f)), paint);
        }
        if (this.w) {
            if (this.h != null) {
            }
            this.h = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
            boolean z = this.d && this.a == null;
            this.n = z;
            this.h.setColorFilter(new PorterDuffColorFilter(z ? j6c.v0(null, j6c.vf, false) : -1, PorterDuff.Mode.SRC_IN));
            this.h.setBounds((int) (measuredWidth - (r1.getIntrinsicWidth() / 2.0f)), (int) (measuredHeight - (this.h.getIntrinsicHeight() / 2.0f)), (int) ((this.h.getIntrinsicWidth() / 2.0f) + measuredWidth), (int) ((this.h.getIntrinsicHeight() / 2.0f) + measuredHeight));
            float U1 = cm.U1(1.05f, 0.92f, hnVar.c);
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
                    drawable.setColorFilter(new PorterDuffColorFilter(j6c.v0(null, j6c.vf, false), PorterDuff.Mode.MULTIPLY));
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
            this.r.setAlpha(Math.round(Utilities.i(hnVar.c, 1.0f, 0.0f) * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, cm.M(1.5f), this.r);
            canvas.drawCircle(measuredWidth - (cm.M(5.0f) * hnVar.c), measuredHeight, cm.M(1.5f), this.r);
            canvas.drawCircle((cm.M(5.0f) * hnVar.c) + measuredWidth, measuredHeight, cm.M(1.5f), this.r);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.x.S, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), TLObject.FLAG_30));
    }
}
