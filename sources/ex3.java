// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ex3 extends View implements m28, ypd {
    public boolean H;
    public int I;
    public final Paint a;
    public final Paint b;
    public final int c;
    public final ArrayList d;
    public float e;
    public float f;
    public float h;
    public final ImageReceiver n;
    public final ImageReceiver r;
    public final qi9 s;
    public final qi9 w;
    public boolean x;
    public int y;

    public ex3(Context context, int i) {
        super(context);
        this.a = new Paint(1);
        this.b = new Paint(1);
        this.d = new ArrayList();
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.n = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.r = imageReceiver2;
        this.c = i;
        imageReceiver.y = true;
        imageReceiver2.y = true;
        qi9 qi9Var = new qi9(R.raw.download_progress, an.M(28.0f), an.M(28.0f), true, null);
        this.s = qi9Var;
        qi9 qi9Var2 = new qi9(R.raw.download_finish, an.M(28.0f), an.M(28.0f), true, null);
        this.w = qi9Var2;
        imageReceiver.f0(qi9Var);
        imageReceiver2.f0(qi9Var2);
        imageReceiver.L(1);
        qi9Var.G(1);
        qi9Var.start();
    }

    public final void a() {
        ArrayList arrayList;
        int i = this.c;
        ArrayList arrayList2 = bx3.q(i).K;
        HashMap hashMap = new HashMap();
        int i2 = 0;
        while (true) {
            arrayList = this.d;
            if (i2 >= arrayList.size()) {
                break;
            }
            hashMap.put(((dx3) arrayList.get(i2)).c, (dx3) arrayList.get(i2));
            bx3.q(i).v((zw3) arrayList.get(i2));
            i2++;
        }
        arrayList.clear();
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            String W0 = ((hh7) arrayList2.get(i3)).W0();
            if (gk4.I(i).V(W0)) {
                dx3 dx3Var = (dx3) hashMap.get(W0);
                if (dx3Var == null) {
                    dx3Var = new dx3(this, W0);
                }
                bx3.q(i).a(W0, null, dx3Var);
                arrayList.add(dx3Var);
            }
        }
        if (arrayList.size() != 0 || this.H) {
            return;
        }
        if (bx3.q(i).M.size() > 0) {
            this.e = 1.0f;
            this.f = 1.0f;
            this.x = true;
        } else {
            this.e = 0.0f;
            this.f = 0.0f;
            this.x = false;
        }
    }

    public final void b() {
        float f;
        ms7.b0(this.c);
        int i = 0;
        long j = 0;
        long j2 = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                break;
            }
            j += ((dx3) arrayList.get(i)).a;
            j2 += ((dx3) arrayList.get(i)).b;
            i++;
        }
        float f2 = 1.0f;
        if (j == 0) {
            this.e = 1.0f;
            f = 1.0f;
        } else {
            f = j2 / j;
            this.e = f;
        }
        if (f > 1.0f) {
            this.e = 1.0f;
        } else {
            f2 = 0.0f;
            if (f < 0.0f) {
                this.e = 0.0f;
            } else {
                f2 = f;
            }
        }
        this.h = ((f2 - this.f) * 16.0f) / 150.0f;
        invalidate();
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.k5) {
            a();
            b();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        q28.f(this.c).b(this, q28.k5);
        this.n.H();
        this.r.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i2 = this.c;
            if (i >= size) {
                arrayList.clear();
                q28.f(i2).n(this, q28.k5);
                this.n.J();
                this.r.J();
                return;
            }
            bx3.q(i2).v((zw3) arrayList.get(i));
            i++;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (getAlpha() != 0.0f) {
            int i = this.y;
            int i2 = fqd.p8;
            int v0 = fqd.v0(null, i2, false);
            ImageReceiver imageReceiver = this.r;
            ImageReceiver imageReceiver2 = this.n;
            Paint paint = this.a;
            Paint paint2 = this.b;
            if (i != v0) {
                this.y = fqd.v0(null, i2, false);
                paint.setColor(fqd.v0(null, i2, false));
                paint2.setColor(fqd.v0(null, i2, false));
                int v02 = fqd.v0(null, i2, false);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                imageReceiver2.r1 = new PorterDuffColorFilter(v02, mode);
                imageReceiver.r1 = new PorterDuffColorFilter(fqd.v0(null, i2, false), mode);
                paint2.setAlpha(100);
            }
            float f = this.f;
            float f2 = this.e;
            if (f != f2) {
                float f3 = this.h;
                float f4 = f + f3;
                this.f = f4;
                if (f3 > 0.0f && f4 > f2) {
                    this.f = f2;
                } else if (f3 >= 0.0f || f4 >= f2) {
                    invalidate();
                } else {
                    this.f = f2;
                }
            }
            int M = an.M(8.0f) + (getMeasuredHeight() / 2);
            float M2 = an.M(1.0f);
            float M3 = an.M(16.0f);
            RectF rectF = an.P;
            float f5 = M;
            float f6 = f5 - M2;
            float f7 = f5 + M2;
            rectF.set(M3, f6, getMeasuredWidth() - M3, f7);
            canvas.drawRoundRect(rectF, M2, M2, paint2);
            rectF.set(M3, f6, ((getMeasuredWidth() - (2.0f * M3)) * this.f) + M3, f7);
            canvas.drawRoundRect(rectF, M2, M2, paint);
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), f6);
            if (this.e != 1.0f) {
                this.x = false;
            }
            if (this.x) {
                imageReceiver.g(canvas);
            } else {
                imageReceiver2.g(canvas);
            }
            if (this.e == 1.0f && !this.x && this.s.e0 == 0) {
                qi9 qi9Var = this.w;
                qi9Var.J(0, false, false);
                qi9Var.start();
                this.x = true;
            }
            canvas.restore();
            if (getAlpha() != 0.0f) {
                this.H = true;
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
        int M = an.M(15.0f);
        float f = M;
        int i3 = M << 1;
        this.n.h0(f, f, getMeasuredWidth() - i3, getMeasuredHeight() - i3);
        this.r.h0(f, f, getMeasuredWidth() - i3, getMeasuredHeight() - i3);
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        if (f == 0.0f) {
            this.H = false;
        }
        super.setAlpha(f);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != 0) {
            this.H = false;
        }
        super.setVisibility(i);
    }

    @Override // ypd
    public final void updateColors() {
        qi9 qi9Var;
        qi9 qi9Var2 = this.s;
        if (qi9Var2 == null || (qi9Var = this.w) == null) {
            return;
        }
        int v0 = fqd.v0(null, fqd.p8, false);
        if (v0 != this.I || qi9Var2.getColorFilter() == null) {
            this.I = v0;
            qi9Var2.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            qi9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC));
            invalidate();
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
