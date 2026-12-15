// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class b04 extends View {
    public final yxb E;
    public qmc F;
    public int G;
    public boolean H;
    public long I;
    public boolean J;
    public final int a;
    public final Drawable[] b;
    public final Drawable c;
    public final Drawable d;
    public String e;
    public boolean f;
    public int h;
    public final int[] n;
    public final int[] r;
    public final Paint s;
    public final RectF w;
    public final gn x;
    public final gn y;

    public b04(Context context, yxb yxbVar) {
        super(context);
        this.a = bm.M(bm.R1() ? 40.0f : 32.0f);
        this.b = new Drawable[11];
        this.n = new int[]{0, 0};
        this.r = new int[]{0, 0};
        this.s = new Paint(1);
        this.w = new RectF();
        f73 f73Var = f73.h;
        this.x = new gn(125L, this, f73Var);
        this.y = new gn(125L, this, f73Var);
        this.G = -1;
        this.H = true;
        this.E = yxbVar;
        this.c = getResources().getDrawable(R.drawable.stickers_back_all);
        this.d = getResources().getDrawable(R.drawable.stickers_back_arrow);
        a();
    }

    public final void a() {
        int i = cyb.b5;
        yxb yxbVar = this.E;
        cyb.A1(cyb.u0(i, yxbVar), this.c);
        cyb.A1(cyb.u0(i, yxbVar), this.d);
        zt2.b.setColorFilter(new PorterDuffColorFilter(cyb.u0(cyb.yf, yxbVar), PorterDuff.Mode.SRC_IN));
    }

    public String getEmoji() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        b04 b04Var = this;
        int measuredWidth = b04Var.getMeasuredWidth();
        int measuredHeight = b04Var.getMeasuredHeight() - bm.M(2.0f);
        Drawable drawable = b04Var.c;
        boolean z = 0;
        drawable.setBounds(0, 0, measuredWidth, measuredHeight);
        drawable.draw(canvas);
        int M = b04Var.h - bm.M(9.0f);
        int measuredHeight2 = b04Var.getMeasuredHeight() - bm.M(6.34f);
        int M2 = bm.M(9.0f) + b04Var.h;
        int measuredHeight3 = b04Var.getMeasuredHeight();
        Drawable drawable2 = b04Var.d;
        drawable2.setBounds(M, measuredHeight2, M2, measuredHeight3);
        drawable2.draw(canvas);
        if (b04Var.e != null) {
            boolean z2 = b04Var.f;
            yxb yxbVar = b04Var.E;
            int[] iArr = b04Var.n;
            gn gnVar = b04Var.x;
            Paint paint = b04Var.s;
            Drawable[] drawableArr = b04Var.b;
            RectF rectF = b04Var.w;
            float f = 1.0f;
            int i = b04Var.a;
            if (!z2) {
                float e = gnVar.e(false, iArr[0]);
                float f2 = i;
                int M3 = bm.M(5.0f);
                float f3 = M3;
                int i2 = M3 + i;
                rectF.set((int) ((f2 * e) + bm.M((e * 4.0f) + 5.0f)), f3, r4 + i, i2);
                rectF.inset(bm.M(-2.0f), bm.M(-2.0f));
                paint.setColor(cyb.u0(cyb.c6, yxbVar));
                canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
                for (int i3 = 0; i3 < 6; i3++) {
                    Drawable drawable3 = drawableArr[i3];
                    if (drawable3 != null) {
                        int M4 = bm.M((i3 << 2) + 5) + (i * i3);
                        float min = ((1.0f - (Math.min(0.5f, Math.abs(i3 - e)) * 2.0f)) * 0.1f) + 0.9f;
                        canvas.save();
                        float f4 = f2 / 2.0f;
                        canvas.scale(min, min, M4 + f4, f4 + f3);
                        drawable3.setBounds(M4, M3, M4 + i, i2);
                        drawable3.draw(canvas);
                        canvas.restore();
                    }
                }
                return;
            }
            int i4 = 0;
            while (i4 < 2) {
                float e2 = (i4 == 0 ? gnVar : b04Var.y).e(z, iArr[i4]);
                int i5 = z;
                float max = Math.max(0.0f, Math.min(f, -e2));
                rectF.set((int) ((i * (e2 + f)) + bm.M((r6 * 4.0f) + (Math.max(0.0f, Math.min(f, r6)) * 3.0f) + 5.0f)), bm.X1(max, ((bm.M(f) + i) * i4) + bm.M(3.0f), (b04Var.getMeasuredHeight() - i) / 2), r6 + i, r9 + i);
                rectF.inset(bm.M(-2.0f), bm.M(max * (-2.0f)));
                paint.setColor(cyb.p1(bm.U1(f, 0.5f, max), cyb.u0(cyb.c6, yxbVar)));
                canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
                int i6 = i5;
                while (i6 < 5) {
                    i6++;
                    int i7 = (i4 * 5) + i6;
                    int M5 = bm.M((i6 << 2) + 8) + (i * i6);
                    int M6 = ((bm.M(f) + i) * i4) + bm.M(3.0f);
                    drawableArr[i7].setBounds(M5, M6, M5 + i, M6 + i);
                    drawableArr[i7].draw(canvas);
                    f = f;
                }
                i4++;
                b04Var = this;
                z = i5;
            }
            char c = z;
            drawableArr[c].setBounds(bm.M(5.0f), (getMeasuredHeight() - i) / 2, bm.M(5.0f) + i, (getMeasuredHeight() + i) / 2);
            drawableArr[c].draw(canvas);
            canvas.drawRect(bm.M(8.45f) + i, bm.M(2.0f), ps9.v(8.45f, i, 1), getMeasuredHeight() - bm.M(6.0f), cyb.h0);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        int i3;
        if (this.J) {
            this.J = false;
            return false;
        }
        if (!this.f) {
            return super.onTouchEvent(motionEvent);
        }
        int i4 = 0;
        while (true) {
            Drawable[] drawableArr = this.b;
            if (i4 >= drawableArr.length) {
                i4 = -1;
                break;
            }
            if (drawableArr[i4].getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) || ((i3 = this.G) != -1 && ((i4 == 0 || ((i3 == 0 && i4 >= 1 && i4 <= 5) || (i3 == 1 && i4 >= 6 && i4 <= 10))) && ((int) motionEvent.getX()) >= drawableArr[i4].getBounds().left && ((int) motionEvent.getX()) <= drawableArr[i4].getBounds().right))) {
                break;
            }
            i4++;
        }
        if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2 && motionEvent.getAction() != 1) {
            return false;
        }
        int action = motionEvent.getAction();
        int[] iArr = this.n;
        if (action == 0) {
            this.G = -1;
            this.I = System.currentTimeMillis();
            this.H = iArr[0] == iArr[1];
        }
        int i5 = iArr[0];
        int[] iArr2 = this.r;
        iArr2[0] = i5;
        iArr2[1] = iArr[1];
        boolean z = System.currentTimeMillis() - this.I > 300 && motionEvent.getAction() == 2;
        if (i4 == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
        } else if (i4 >= 1 && i4 <= 5 && ((i2 = this.G) == -1 || i2 == 0)) {
            this.G = 0;
            int i6 = i4 - 1;
            iArr[0] = i6;
            if (iArr[1] == -1 || (this.H && z)) {
                iArr[1] = i6;
            }
        } else if (i4 >= 6 && i4 <= 10 && ((i = this.G) == -1 || i == 1)) {
            this.G = 1;
            int i7 = i4 - 6;
            iArr[1] = i7;
            if (iArr[0] == -1 || (this.H && z)) {
                iArr[0] = i7;
            }
        }
        if (iArr2[0] != iArr[0] || iArr2[1] != iArr[1]) {
            bm.Z3(this);
            qmc qmcVar = this.F;
            if (qmcVar != null) {
                qmcVar.a(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
            }
        }
        invalidate();
        if (motionEvent.getAction() == 1) {
            this.G = -1;
        }
        return true;
    }

    public void setArrowX(int i) {
        this.h = i;
        invalidate();
    }

    public void setOnSelectionUpdateListener(qmc qmcVar) {
        this.F = qmcVar;
    }
}
