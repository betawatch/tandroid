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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class sl4 extends View {
    public static final byte E;
    public static final int[] F;
    public static final int[] G;
    public static final int[] H;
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
        y = vja.o() == 0 ? (byte) 50 : (byte) 60;
        E = vja.o() == 0 ? (byte) 20 : (byte) 30;
        F = new int[]{-13845272, -6421296, -79102, -187561, -14185218, -10897300};
        G = new int[]{-1944197, -10498574, -9623, -2399389, -1870160};
        H = new int[]{-14778113, -15677815, -42601, -26844, -13639175};
        s = new Paint[6];
        int i = 0;
        while (true) {
            Paint[] paintArr = s;
            if (i >= paintArr.length) {
                return;
            }
            Paint paint = new Paint(1);
            paintArr[i] = paint;
            paint.setColor(F[i]);
            i++;
        }
    }

    public sl4(Context context) {
        super(context);
        this.a = new RectF();
        this.e = 1.0f;
        this.r = new ArrayList(y + E);
    }

    private int getHeightForAnimation() {
        return getMeasuredHeight() == 0 ? ((View) getParent()).getHeight() : getMeasuredHeight();
    }

    private int getWidthForAnimation() {
        return getMeasuredWidth() == 0 ? ((View) getParent()).getWidth() : getMeasuredWidth();
    }

    public final rl4 a(boolean z) {
        rl4 rl4Var = new rl4(this);
        try {
            SecureRandom secureRandom = Utilities.b;
            byte nextInt = (byte) secureRandom.nextInt(2);
            rl4Var.a = nextInt;
            if (this.h && nextInt == 0) {
                rl4Var.a = (byte) 2;
                rl4Var.b = (byte) secureRandom.nextInt(G.length);
            } else if (this.n && secureRandom.nextBoolean()) {
                rl4Var.a = (byte) 2;
                rl4Var.b = (byte) secureRandom.nextInt(H.length);
            } else {
                rl4Var.b = (byte) secureRandom.nextInt(F.length);
            }
            rl4Var.c = (byte) secureRandom.nextInt(2);
            rl4Var.f = (byte) (secureRandom.nextInt(2) + 1);
            byte b = rl4Var.a;
            if (b == 0 || b == 2) {
                rl4Var.d = (byte) ((secureRandom.nextFloat() * 2.0f) + 4.0f);
            } else {
                rl4Var.d = (byte) ((secureRandom.nextFloat() * 4.0f) + 4.0f);
            }
            if (z) {
                rl4Var.h = (-secureRandom.nextFloat()) * getHeightForAnimation() * 1.2f;
                rl4Var.g = gl.M(5.0f) + secureRandom.nextInt(Math.max(1, getWidthForAnimation() - gl.M(10.0f)));
                rl4Var.e = rl4Var.f;
                return rl4Var;
            }
            int M = gl.M(secureRandom.nextInt(10) + 4);
            int heightForAnimation = getHeightForAnimation() / 4;
            if (rl4Var.c == 0) {
                rl4Var.g = -M;
            } else {
                rl4Var.g = getWidthForAnimation() + M;
            }
            rl4Var.j = ((secureRandom.nextFloat() * gl.M(4.0f)) + gl.M(1.2f)) * (rl4Var.c == 0 ? 1 : -1);
            rl4Var.k = -((secureRandom.nextFloat() * gl.M(4.0f)) + gl.M(4.0f));
            rl4Var.h = (heightForAnimation / 2) + secureRandom.nextInt(Math.max(1, heightForAnimation << 1));
            return rl4Var;
        } catch (Exception e) {
            ae4.g(e, true);
            return rl4Var;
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
            boolean z3 = r11.a;
        }
        z2 = false;
        this.h = z2;
        if (z2) {
            if (w == null) {
                w = new Drawable[G.length];
                int i2 = 0;
                while (true) {
                    Drawable[] drawableArr = w;
                    if (i2 >= drawableArr.length) {
                        break;
                    }
                    drawableArr[i2] = m00.e(a.b, R.drawable.heart_confetti);
                    w[i2].setColorFilter(new PorterDuffColorFilter(G[i2], PorterDuff.Mode.MULTIPLY));
                    i2++;
                }
            }
        } else if (z && x == null) {
            x = new Drawable[H.length];
            int i3 = 0;
            while (true) {
                Drawable[] drawableArr2 = x;
                if (i3 >= drawableArr2.length) {
                    break;
                }
                drawableArr2[i3] = m00.e(a.b, R.drawable.msg_settings_premium);
                x[i3].setColorFilter(new PorterDuffColorFilter(H[i3], PorterDuff.Mode.MULTIPLY));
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
            rl4 rl4Var = (rl4) arrayList.get(i2);
            sl4 sl4Var = rl4Var.l;
            byte b = rl4Var.a;
            Paint[] paintArr = s;
            if (b == 0) {
                f = 2.0f;
                canvas.drawCircle(rl4Var.g, rl4Var.h, gl.M(rl4Var.d), paintArr[rl4Var.b]);
                f2 = 16.0f;
            } else {
                f = 2.0f;
                if (b == 1) {
                    RectF rectF = sl4Var.a;
                    f2 = 16.0f;
                    rectF.set(rl4Var.g - gl.M(rl4Var.d), rl4Var.h - gl.M(2.0f), rl4Var.g + gl.M(rl4Var.d), rl4Var.h + gl.M(2.0f));
                    canvas.save();
                    canvas.rotate(rl4Var.i, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, gl.M(2.0f), gl.M(2.0f), paintArr[rl4Var.b]);
                    canvas.restore();
                } else {
                    f2 = 16.0f;
                    if (b == 2) {
                        Drawable[] drawableArr = x;
                        Drawable drawable = drawableArr != null ? drawableArr[rl4Var.b] : null;
                        Drawable[] drawableArr2 = w;
                        if (drawableArr2 != null) {
                            drawable = drawableArr2[rl4Var.b];
                        }
                        if (drawable != null) {
                            int intrinsicWidth = drawable.getIntrinsicWidth() / 2;
                            int intrinsicHeight = drawable.getIntrinsicHeight() / 2;
                            int i3 = (int) rl4Var.g;
                            int i4 = (int) rl4Var.h;
                            drawable.setBounds(i3 - intrinsicWidth, i4 - intrinsicHeight, i3 + intrinsicWidth, i4 + intrinsicHeight);
                            canvas.save();
                            canvas.rotate(rl4Var.i, rl4Var.g, rl4Var.h);
                            float f3 = rl4Var.d / 6.0f;
                            canvas.scale(f3, f3, rl4Var.g, rl4Var.h);
                            drawable.draw(canvas);
                            canvas.restore();
                        }
                    }
                }
            }
            sl4 sl4Var2 = rl4Var.l;
            float f4 = i / f2;
            float f5 = rl4Var.g;
            float f6 = rl4Var.j;
            rl4Var.g = (f6 * f4) + f5;
            rl4Var.h = (rl4Var.k * f4) + rl4Var.h;
            if (rl4Var.e != 0) {
                float M = gl.M(1.0f) * 0.5f;
                byte b2 = rl4Var.e;
                float f7 = rl4Var.j;
                if (b2 == 1) {
                    float x2 = m00.x(M, f4, 0.05f, f7);
                    rl4Var.j = x2;
                    if (x2 >= M) {
                        rl4Var.e = (byte) 2;
                    }
                } else {
                    float v = pp1.v(M, f4, 0.05f, f7);
                    rl4Var.j = v;
                    if (v <= (-M)) {
                        rl4Var.e = (byte) 1;
                    }
                }
            } else if (rl4Var.c == 0) {
                if (f6 > 0.0f) {
                    float f8 = f6 - (0.05f * f4);
                    rl4Var.j = f8;
                    if (f8 <= 0.0f) {
                        rl4Var.j = 0.0f;
                        rl4Var.e = rl4Var.f;
                    }
                }
            } else if (f6 < 0.0f) {
                float f9 = (0.05f * f4) + f6;
                rl4Var.j = f9;
                if (f9 >= 0.0f) {
                    rl4Var.j = 0.0f;
                    rl4Var.e = rl4Var.f;
                }
            }
            float f10 = (-gl.M(1.0f)) / f;
            float f11 = rl4Var.k;
            boolean z = f11 < f10;
            if (f11 > f10) {
                B = ((gl.M(1.0f) / 3.0f) * f4 * sl4Var2.e) + f11;
                rl4Var.k = B;
            } else {
                B = m00.B(gl.M(1.0f), 3.0f, f4, f11);
                rl4Var.k = B;
            }
            if (z && B > f10) {
                sl4Var2.f++;
            }
            byte b3 = rl4Var.a;
            if (b3 == 1 || b3 == 2) {
                short s2 = (short) ((f4 * 10.0f) + rl4Var.i);
                rl4Var.i = s2;
                if (s2 > 360) {
                    rl4Var.i = (short) (s2 - 360);
                }
            }
            if (rl4Var.h >= sl4Var2.getHeightForAnimation()) {
                arrayList.remove(i2);
                i2--;
                size--;
            }
            i2++;
        }
        if (this.f >= y / 2 && this.e > 0.2f) {
            if (!this.d) {
                this.d = true;
                for (int i5 = 0; i5 < E; i5++) {
                    arrayList.add(a(true));
                }
            }
            float x3 = mm9.x(i, 16.0f, 0.15f, this.e);
            this.e = x3;
            if (x3 < 0.2f) {
                this.e = 0.2f;
            }
        }
        if (!arrayList.isEmpty()) {
            invalidate();
            return;
        }
        this.c = false;
        gl.d3(new ql4(this, (byte) 0));
        b();
    }

    public void b() {
    }
}
