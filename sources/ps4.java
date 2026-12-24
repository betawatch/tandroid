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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class ps4 extends View {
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
        y = yxa.o() == 0 ? (byte) 50 : (byte) 60;
        H = yxa.o() == 0 ? (byte) 20 : (byte) 30;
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

    public ps4(Context context) {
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

    public final os4 a(boolean z) {
        os4 os4Var = new os4(this);
        try {
            SecureRandom secureRandom = Utilities.b;
            byte nextInt = (byte) secureRandom.nextInt(2);
            os4Var.a = nextInt;
            if (this.h && nextInt == 0) {
                os4Var.a = (byte) 2;
                os4Var.b = (byte) secureRandom.nextInt(J.length);
            } else if (this.n && secureRandom.nextBoolean()) {
                os4Var.a = (byte) 2;
                os4Var.b = (byte) secureRandom.nextInt(K.length);
            } else {
                os4Var.b = (byte) secureRandom.nextInt(I.length);
            }
            os4Var.c = (byte) secureRandom.nextInt(2);
            os4Var.f = (byte) (secureRandom.nextInt(2) + 1);
            byte b = os4Var.a;
            if (b == 0 || b == 2) {
                os4Var.d = (byte) ((secureRandom.nextFloat() * 2.0f) + 4.0f);
            } else {
                os4Var.d = (byte) ((secureRandom.nextFloat() * 4.0f) + 4.0f);
            }
            if (z) {
                os4Var.h = (-secureRandom.nextFloat()) * getHeightForAnimation() * 1.2f;
                os4Var.g = cn.M(5.0f) + secureRandom.nextInt(Math.max(1, getWidthForAnimation() - cn.M(10.0f)));
                os4Var.e = os4Var.f;
                return os4Var;
            }
            int M = cn.M(secureRandom.nextInt(10) + 4);
            int heightForAnimation = getHeightForAnimation() / 4;
            if (os4Var.c == 0) {
                os4Var.g = -M;
            } else {
                os4Var.g = getWidthForAnimation() + M;
            }
            os4Var.j = ((secureRandom.nextFloat() * cn.M(4.0f)) + cn.M(1.2f)) * (os4Var.c == 0 ? 1 : -1);
            os4Var.k = -((secureRandom.nextFloat() * cn.M(4.0f)) + cn.M(4.0f));
            os4Var.h = (heightForAnimation / 2) + secureRandom.nextInt(Math.max(1, heightForAnimation << 1));
            return os4Var;
        } catch (Exception e) {
            tk4.g(e, true);
            return os4Var;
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
            boolean z3 = g41.a;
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
                    drawableArr[i2] = y50.e(a.b, R.drawable.heart_confetti);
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
                drawableArr2[i3] = y50.e(a.b, R.drawable.msg_settings_premium);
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
            os4 os4Var = (os4) arrayList.get(i2);
            ps4 ps4Var = os4Var.l;
            byte b = os4Var.a;
            Paint[] paintArr = s;
            if (b == 0) {
                f = 2.0f;
                canvas.drawCircle(os4Var.g, os4Var.h, cn.M(os4Var.d), paintArr[os4Var.b]);
                f2 = 16.0f;
            } else {
                f = 2.0f;
                if (b == 1) {
                    RectF rectF = ps4Var.a;
                    f2 = 16.0f;
                    rectF.set(os4Var.g - cn.M(os4Var.d), os4Var.h - cn.M(2.0f), os4Var.g + cn.M(os4Var.d), os4Var.h + cn.M(2.0f));
                    canvas.save();
                    canvas.rotate(os4Var.i, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, cn.M(2.0f), cn.M(2.0f), paintArr[os4Var.b]);
                    canvas.restore();
                } else {
                    f2 = 16.0f;
                    if (b == 2) {
                        Drawable[] drawableArr = x;
                        Drawable drawable = drawableArr != null ? drawableArr[os4Var.b] : null;
                        Drawable[] drawableArr2 = w;
                        if (drawableArr2 != null) {
                            drawable = drawableArr2[os4Var.b];
                        }
                        if (drawable != null) {
                            int intrinsicWidth = drawable.getIntrinsicWidth() / 2;
                            int intrinsicHeight = drawable.getIntrinsicHeight() / 2;
                            int i3 = (int) os4Var.g;
                            int i4 = (int) os4Var.h;
                            drawable.setBounds(i3 - intrinsicWidth, i4 - intrinsicHeight, i3 + intrinsicWidth, i4 + intrinsicHeight);
                            canvas.save();
                            canvas.rotate(os4Var.i, os4Var.g, os4Var.h);
                            float f3 = os4Var.d / 6.0f;
                            canvas.scale(f3, f3, os4Var.g, os4Var.h);
                            drawable.draw(canvas);
                            canvas.restore();
                        }
                    }
                }
            }
            ps4 ps4Var2 = os4Var.l;
            float f4 = i / f2;
            float f5 = os4Var.g;
            float f6 = os4Var.j;
            os4Var.g = (f6 * f4) + f5;
            os4Var.h = (os4Var.k * f4) + os4Var.h;
            if (os4Var.e != 0) {
                float M = cn.M(1.0f) * 0.5f;
                byte b2 = os4Var.e;
                float f7 = os4Var.j;
                if (b2 == 1) {
                    float y2 = y50.y(M, f4, 0.05f, f7);
                    os4Var.j = y2;
                    if (y2 >= M) {
                        os4Var.e = (byte) 2;
                    }
                } else {
                    float f8 = ds1.f(M, f4, 0.05f, f7);
                    os4Var.j = f8;
                    if (f8 <= (-M)) {
                        os4Var.e = (byte) 1;
                    }
                }
            } else if (os4Var.c == 0) {
                if (f6 > 0.0f) {
                    float f9 = f6 - (0.05f * f4);
                    os4Var.j = f9;
                    if (f9 <= 0.0f) {
                        os4Var.j = 0.0f;
                        os4Var.e = os4Var.f;
                    }
                }
            } else if (f6 < 0.0f) {
                float f10 = (0.05f * f4) + f6;
                os4Var.j = f10;
                if (f10 >= 0.0f) {
                    os4Var.j = 0.0f;
                    os4Var.e = os4Var.f;
                }
            }
            float f11 = (-cn.M(1.0f)) / f;
            float f12 = os4Var.k;
            boolean z = f12 < f11;
            if (f12 > f11) {
                B = ((cn.M(1.0f) / 3.0f) * f4 * ps4Var2.e) + f12;
                os4Var.k = B;
            } else {
                B = y50.B(cn.M(1.0f), 3.0f, f4, f12);
                os4Var.k = B;
            }
            if (z && B > f11) {
                ps4Var2.f++;
            }
            byte b3 = os4Var.a;
            if (b3 == 1 || b3 == 2) {
                short s2 = (short) ((f4 * 10.0f) + os4Var.i);
                os4Var.i = s2;
                if (s2 > 360) {
                    os4Var.i = (short) (s2 - 360);
                }
            }
            if (os4Var.h >= ps4Var2.getHeightForAnimation()) {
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
            float x2 = xyb.x(i, 16.0f, 0.15f, this.e);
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
        cn.g3(new dp4(this, (byte) 6));
        b();
    }

    public void b() {
    }
}
