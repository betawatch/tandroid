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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class jr4 extends View {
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
        y = hwa.o() == 0 ? (byte) 50 : (byte) 60;
        H = hwa.o() == 0 ? (byte) 20 : (byte) 30;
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

    public jr4(Context context) {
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

    public final ir4 a(boolean z) {
        ir4 ir4Var = new ir4(this);
        try {
            SecureRandom secureRandom = Utilities.b;
            byte nextInt = (byte) secureRandom.nextInt(2);
            ir4Var.a = nextInt;
            if (this.h && nextInt == 0) {
                ir4Var.a = (byte) 2;
                ir4Var.b = (byte) secureRandom.nextInt(J.length);
            } else if (this.n && secureRandom.nextBoolean()) {
                ir4Var.a = (byte) 2;
                ir4Var.b = (byte) secureRandom.nextInt(K.length);
            } else {
                ir4Var.b = (byte) secureRandom.nextInt(I.length);
            }
            ir4Var.c = (byte) secureRandom.nextInt(2);
            ir4Var.f = (byte) (secureRandom.nextInt(2) + 1);
            byte b = ir4Var.a;
            if (b == 0 || b == 2) {
                ir4Var.d = (byte) ((secureRandom.nextFloat() * 2.0f) + 4.0f);
            } else {
                ir4Var.d = (byte) ((secureRandom.nextFloat() * 4.0f) + 4.0f);
            }
            if (z) {
                ir4Var.h = (-secureRandom.nextFloat()) * getHeightForAnimation() * 1.2f;
                ir4Var.g = cm.M(5.0f) + secureRandom.nextInt(Math.max(1, getWidthForAnimation() - cm.M(10.0f)));
                ir4Var.e = ir4Var.f;
                return ir4Var;
            }
            int M = cm.M(secureRandom.nextInt(10) + 4);
            int heightForAnimation = getHeightForAnimation() / 4;
            if (ir4Var.c == 0) {
                ir4Var.g = -M;
            } else {
                ir4Var.g = getWidthForAnimation() + M;
            }
            ir4Var.j = ((secureRandom.nextFloat() * cm.M(4.0f)) + cm.M(1.2f)) * (ir4Var.c == 0 ? 1 : -1);
            ir4Var.k = -((secureRandom.nextFloat() * cm.M(4.0f)) + cm.M(4.0f));
            ir4Var.h = (heightForAnimation / 2) + secureRandom.nextInt(Math.max(1, heightForAnimation << 1));
            return ir4Var;
        } catch (Exception e) {
            pj4.g(e, true);
            return ir4Var;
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
            boolean z3 = g31.a;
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
                    drawableArr[i2] = y40.e(a.b, R.drawable.heart_confetti);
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
                drawableArr2[i3] = y40.e(a.b, R.drawable.msg_settings_premium);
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
        byte b;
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
        while (true) {
            b = 2;
            if (i2 >= size) {
                break;
            }
            ir4 ir4Var = (ir4) arrayList.get(i2);
            jr4 jr4Var = ir4Var.l;
            byte b2 = ir4Var.a;
            Paint[] paintArr = s;
            if (b2 == 0) {
                f = 2.0f;
                canvas.drawCircle(ir4Var.g, ir4Var.h, cm.M(ir4Var.d), paintArr[ir4Var.b]);
                f2 = 16.0f;
            } else {
                f = 2.0f;
                if (b2 == 1) {
                    RectF rectF = jr4Var.a;
                    f2 = 16.0f;
                    rectF.set(ir4Var.g - cm.M(ir4Var.d), ir4Var.h - cm.M(2.0f), ir4Var.g + cm.M(ir4Var.d), ir4Var.h + cm.M(2.0f));
                    canvas.save();
                    canvas.rotate(ir4Var.i, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, cm.M(2.0f), cm.M(2.0f), paintArr[ir4Var.b]);
                    canvas.restore();
                } else {
                    f2 = 16.0f;
                    if (b2 == 2) {
                        Drawable[] drawableArr = x;
                        Drawable drawable = drawableArr != null ? drawableArr[ir4Var.b] : null;
                        Drawable[] drawableArr2 = w;
                        if (drawableArr2 != null) {
                            drawable = drawableArr2[ir4Var.b];
                        }
                        if (drawable != null) {
                            int intrinsicWidth = drawable.getIntrinsicWidth() / 2;
                            int intrinsicHeight = drawable.getIntrinsicHeight() / 2;
                            int i3 = (int) ir4Var.g;
                            int i4 = (int) ir4Var.h;
                            drawable.setBounds(i3 - intrinsicWidth, i4 - intrinsicHeight, i3 + intrinsicWidth, i4 + intrinsicHeight);
                            canvas.save();
                            canvas.rotate(ir4Var.i, ir4Var.g, ir4Var.h);
                            float f3 = ir4Var.d / 6.0f;
                            canvas.scale(f3, f3, ir4Var.g, ir4Var.h);
                            drawable.draw(canvas);
                            canvas.restore();
                        }
                    }
                }
            }
            jr4 jr4Var2 = ir4Var.l;
            float f4 = i / f2;
            float f5 = ir4Var.g;
            float f6 = ir4Var.j;
            ir4Var.g = (f6 * f4) + f5;
            ir4Var.h = (ir4Var.k * f4) + ir4Var.h;
            if (ir4Var.e != 0) {
                float M = cm.M(1.0f) * 0.5f;
                byte b3 = ir4Var.e;
                float f7 = ir4Var.j;
                if (b3 == 1) {
                    float y2 = y40.y(M, f4, 0.05f, f7);
                    ir4Var.j = y2;
                    if (y2 >= M) {
                        ir4Var.e = (byte) 2;
                    }
                } else {
                    float f8 = fr1.f(M, f4, 0.05f, f7);
                    ir4Var.j = f8;
                    if (f8 <= (-M)) {
                        ir4Var.e = (byte) 1;
                    }
                }
            } else if (ir4Var.c == 0) {
                if (f6 > 0.0f) {
                    float f9 = f6 - (0.05f * f4);
                    ir4Var.j = f9;
                    if (f9 <= 0.0f) {
                        ir4Var.j = 0.0f;
                        ir4Var.e = ir4Var.f;
                    }
                }
            } else if (f6 < 0.0f) {
                float f10 = (0.05f * f4) + f6;
                ir4Var.j = f10;
                if (f10 >= 0.0f) {
                    ir4Var.j = 0.0f;
                    ir4Var.e = ir4Var.f;
                }
            }
            float f11 = (-cm.M(1.0f)) / f;
            float f12 = ir4Var.k;
            boolean z = f12 < f11;
            if (f12 > f11) {
                B = ((cm.M(1.0f) / 3.0f) * f4 * jr4Var2.e) + f12;
                ir4Var.k = B;
            } else {
                B = y40.B(cm.M(1.0f), 3.0f, f4, f12);
                ir4Var.k = B;
            }
            if (z && B > f11) {
                jr4Var2.f++;
            }
            byte b4 = ir4Var.a;
            if (b4 == 1 || b4 == 2) {
                short s2 = (short) ((f4 * 10.0f) + ir4Var.i);
                ir4Var.i = s2;
                if (s2 > 360) {
                    ir4Var.i = (short) (s2 - 360);
                }
            }
            if (ir4Var.h >= jr4Var2.getHeightForAnimation()) {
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
            float x2 = cyb.x(i, 16.0f, 0.15f, this.e);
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
        cm.f3(new cp4(this, b));
        b();
    }

    public void b() {
    }
}
