// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class mo4 extends View {
    public static final byte H;
    public static final int[] I;
    public static final int[] J;
    public static final int[] K;
    public static final Paint[] s;
    public static Drawable[] w;
    public static Drawable[] x;
    public static final byte y;
    public final RectF a;
    public long b;
    public boolean c;
    public boolean d;
    public float e;
    public int f;
    public boolean h;
    public boolean n;
    public final ArrayList r;

    static {
        y = apa.o() == 0 ? (byte) 50 : (byte) 60;
        H = apa.o() == 0 ? (byte) 20 : (byte) 30;
        I = new int[]{-13845272, -6421296, -79102, -187561, -14185218, -10897300};
        J = new int[]{-1944197, -10498574, -9623, -2399389, -1870160};
        K = new int[]{-14778113, -15677815, -42601, -26844, -13639175};
        s = new Paint[6];
        int i = 0;
        while (true) {
            Paint[] paintArr = s;
            if (i >= paintArr.length) {
                return;
            }
            Paint paint = new Paint(1);
            paintArr[i] = paint;
            paint.setColor(I[i]);
            i++;
        }
    }

    public mo4(Context context) {
        super(context);
        this.a = new RectF();
        this.e = 1.0f;
        this.r = new ArrayList(y + H);
    }

    private int getHeightForAnimation() {
        return getMeasuredHeight() == 0 ? ((View) getParent()).getHeight() : getMeasuredHeight();
    }

    private int getWidthForAnimation() {
        return getMeasuredWidth() == 0 ? ((View) getParent()).getWidth() : getMeasuredWidth();
    }

    public final lo4 a(boolean z) {
        lo4 lo4Var = new lo4(this);
        try {
            SecureRandom secureRandom = Utilities.b;
            byte nextInt = (byte) secureRandom.nextInt(2);
            lo4Var.a = nextInt;
            if (this.h && nextInt == 0) {
                lo4Var.a = (byte) 2;
                lo4Var.b = (byte) secureRandom.nextInt(J.length);
            } else if (this.n && secureRandom.nextBoolean()) {
                lo4Var.a = (byte) 2;
                lo4Var.b = (byte) secureRandom.nextInt(K.length);
            } else {
                lo4Var.b = (byte) secureRandom.nextInt(I.length);
            }
            lo4Var.c = (byte) secureRandom.nextInt(2);
            lo4Var.f = (byte) (secureRandom.nextInt(2) + 1);
            byte b = lo4Var.a;
            if (b == 0 || b == 2) {
                lo4Var.d = (byte) ((secureRandom.nextFloat() * 2.0f) + 4.0f);
            } else {
                lo4Var.d = (byte) ((secureRandom.nextFloat() * 4.0f) + 4.0f);
            }
            if (z) {
                lo4Var.h = (-secureRandom.nextFloat()) * getHeightForAnimation() * 1.2f;
                lo4Var.g = nm.M(5.0f) + secureRandom.nextInt(Math.max(1, getWidthForAnimation() - nm.M(10.0f)));
                lo4Var.e = lo4Var.f;
                return lo4Var;
            }
            int M = nm.M(secureRandom.nextInt(10) + 4);
            int heightForAnimation = getHeightForAnimation() / 4;
            if (lo4Var.c == 0) {
                lo4Var.g = -M;
            } else {
                lo4Var.g = getWidthForAnimation() + M;
            }
            lo4Var.j = ((secureRandom.nextFloat() * nm.M(4.0f)) + nm.M(1.2f)) * (lo4Var.c == 0 ? 1 : -1);
            lo4Var.k = -((secureRandom.nextFloat() * nm.M(4.0f)) + nm.M(4.0f));
            lo4Var.h = (heightForAnimation / 2) + secureRandom.nextInt(Math.max(1, heightForAnimation << 1));
            return lo4Var;
        } catch (Exception e) {
            ug4.g(e, true);
            return lo4Var;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x002d, code lost:
    
        if (r4 != 14) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(boolean z) {
        this.n = z;
        setLayerType(2, null);
        boolean z2 = true;
        this.c = true;
        this.d = false;
        this.f = 0;
        this.e = 1.0f;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i = calendar.get(5);
        if (calendar.get(2) == 1) {
            boolean z3 = z21.a;
        }
        z2 = false;
        this.h = z2;
        if (z2) {
            if (w == null) {
                w = new Drawable[J.length];
                int i2 = 0;
                while (true) {
                    Drawable[] drawableArr = w;
                    if (i2 >= drawableArr.length) {
                        break;
                    }
                    drawableArr[i2] = h50.e(a.b, R.drawable.heart_confetti);
                    w[i2].setColorFilter(new PorterDuffColorFilter(J[i2], PorterDuff.Mode.MULTIPLY));
                    i2++;
                }
            }
        } else if (z && x == null) {
            x = new Drawable[K.length];
            int i3 = 0;
            while (true) {
                Drawable[] drawableArr2 = x;
                if (i3 >= drawableArr2.length) {
                    break;
                }
                drawableArr2[i3] = h50.e(a.b, R.drawable.msg_settings_premium);
                x[i3].setColorFilter(new PorterDuffColorFilter(K[i3], PorterDuff.Mode.MULTIPLY));
                i3++;
            }
        }
        byte b = y;
        int j = Utilities.j(b - this.r.size(), b, b / 3);
        for (int i4 = 0; i4 < j; i4++) {
            this.r.add(a(false));
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float B;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = (int) (elapsedRealtime - this.b);
        this.b = elapsedRealtime;
        if (i > 18) {
            i = 16;
        }
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            lo4 lo4Var = (lo4) arrayList.get(i2);
            mo4 mo4Var = lo4Var.l;
            byte b = lo4Var.a;
            Paint[] paintArr = s;
            if (b == 0) {
                f = 2.0f;
                canvas.drawCircle(lo4Var.g, lo4Var.h, nm.M(lo4Var.d), paintArr[lo4Var.b]);
                f2 = 16.0f;
            } else {
                f = 2.0f;
                if (b == 1) {
                    RectF rectF = mo4Var.a;
                    f2 = 16.0f;
                    rectF.set(lo4Var.g - nm.M(lo4Var.d), lo4Var.h - nm.M(2.0f), lo4Var.g + nm.M(lo4Var.d), lo4Var.h + nm.M(2.0f));
                    canvas.save();
                    canvas.rotate(lo4Var.i, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, nm.M(2.0f), nm.M(2.0f), paintArr[lo4Var.b]);
                    canvas.restore();
                } else {
                    f2 = 16.0f;
                    if (b == 2) {
                        Drawable[] drawableArr = x;
                        Drawable drawable = drawableArr != null ? drawableArr[lo4Var.b] : null;
                        Drawable[] drawableArr2 = w;
                        if (drawableArr2 != null) {
                            drawable = drawableArr2[lo4Var.b];
                        }
                        if (drawable != null) {
                            int intrinsicWidth = drawable.getIntrinsicWidth() / 2;
                            int intrinsicHeight = drawable.getIntrinsicHeight() / 2;
                            int i3 = (int) lo4Var.g;
                            int i4 = (int) lo4Var.h;
                            drawable.setBounds(i3 - intrinsicWidth, i4 - intrinsicHeight, i3 + intrinsicWidth, i4 + intrinsicHeight);
                            canvas.save();
                            canvas.rotate(lo4Var.i, lo4Var.g, lo4Var.h);
                            float f3 = lo4Var.d / 6.0f;
                            canvas.scale(f3, f3, lo4Var.g, lo4Var.h);
                            drawable.draw(canvas);
                            canvas.restore();
                        }
                    }
                }
            }
            mo4 mo4Var2 = lo4Var.l;
            float f4 = i / f2;
            float f5 = lo4Var.g;
            float f6 = lo4Var.j;
            lo4Var.g = (f6 * f4) + f5;
            lo4Var.h = (lo4Var.k * f4) + lo4Var.h;
            if (lo4Var.e != 0) {
                float M = nm.M(1.0f) * 0.5f;
                byte b2 = lo4Var.e;
                float f7 = lo4Var.j;
                if (b2 == 1) {
                    float y2 = h50.y(M, f4, 0.05f, f7);
                    lo4Var.j = y2;
                    if (y2 >= M) {
                        lo4Var.e = (byte) 2;
                    }
                } else {
                    float f8 = oq1.f(M, f4, 0.05f, f7);
                    lo4Var.j = f8;
                    if (f8 <= (-M)) {
                        lo4Var.e = (byte) 1;
                    }
                }
            } else if (lo4Var.c == 0) {
                if (f6 > 0.0f) {
                    float f9 = f6 - (0.05f * f4);
                    lo4Var.j = f9;
                    if (f9 <= 0.0f) {
                        lo4Var.j = 0.0f;
                        lo4Var.e = lo4Var.f;
                    }
                }
            } else if (f6 < 0.0f) {
                float f10 = (0.05f * f4) + f6;
                lo4Var.j = f10;
                if (f10 >= 0.0f) {
                    lo4Var.j = 0.0f;
                    lo4Var.e = lo4Var.f;
                }
            }
            float f11 = (-nm.M(1.0f)) / f;
            float f12 = lo4Var.k;
            boolean z = f12 < f11;
            if (f12 > f11) {
                B = ((nm.M(1.0f) / 3.0f) * f4 * mo4Var2.e) + f12;
                lo4Var.k = B;
            } else {
                B = h50.B(nm.M(1.0f), 3.0f, f4, f12);
                lo4Var.k = B;
            }
            if (z && B > f11) {
                mo4Var2.f++;
            }
            byte b3 = lo4Var.a;
            if (b3 == 1 || b3 == 2) {
                short s2 = (short) ((f4 * 10.0f) + lo4Var.i);
                lo4Var.i = s2;
                if (s2 > 360) {
                    lo4Var.i = (short) (s2 - 360);
                }
            }
            if (lo4Var.h >= mo4Var2.getHeightForAnimation()) {
                arrayList.remove(i2);
                i2--;
                size--;
            }
            i2++;
        }
        if (this.f >= y / 2 && this.e > 0.2f) {
            if (!this.d) {
                this.d = true;
                for (int i5 = 0; i5 < H; i5++) {
                    arrayList.add(a(true));
                }
            }
            float x2 = mob.x(i, 16.0f, 0.15f, this.e);
            this.e = x2;
            if (x2 < 0.2f) {
                this.e = 0.2f;
            }
        }
        if (!arrayList.isEmpty()) {
            invalidate();
            return;
        }
        this.c = false;
        nm.h3(new al4(this, (byte) 7));
        b();
    }

    public void b() {
    }
}
