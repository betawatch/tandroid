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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class uk4 extends View {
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
        y = qia.o() == 0 ? (byte) 50 : (byte) 60;
        E = qia.o() == 0 ? (byte) 20 : (byte) 30;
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

    public uk4(Context context) {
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

    public final tk4 a(boolean z) {
        tk4 tk4Var = new tk4(this);
        try {
            SecureRandom secureRandom = Utilities.b;
            byte nextInt = (byte) secureRandom.nextInt(2);
            tk4Var.a = nextInt;
            if (this.h && nextInt == 0) {
                tk4Var.a = (byte) 2;
                tk4Var.b = (byte) secureRandom.nextInt(G.length);
            } else if (this.n && secureRandom.nextBoolean()) {
                tk4Var.a = (byte) 2;
                tk4Var.b = (byte) secureRandom.nextInt(H.length);
            } else {
                tk4Var.b = (byte) secureRandom.nextInt(F.length);
            }
            tk4Var.c = (byte) secureRandom.nextInt(2);
            tk4Var.f = (byte) (secureRandom.nextInt(2) + 1);
            byte b = tk4Var.a;
            if (b == 0 || b == 2) {
                tk4Var.d = (byte) ((secureRandom.nextFloat() * 2.0f) + 4.0f);
            } else {
                tk4Var.d = (byte) ((secureRandom.nextFloat() * 4.0f) + 4.0f);
            }
            if (z) {
                tk4Var.h = (-secureRandom.nextFloat()) * getHeightForAnimation() * 1.2f;
                tk4Var.g = hl.M(5.0f) + secureRandom.nextInt(Math.max(1, getWidthForAnimation() - hl.M(10.0f)));
                tk4Var.e = tk4Var.f;
                return tk4Var;
            }
            int M = hl.M(secureRandom.nextInt(10) + 4);
            int heightForAnimation = getHeightForAnimation() / 4;
            if (tk4Var.c == 0) {
                tk4Var.g = -M;
            } else {
                tk4Var.g = getWidthForAnimation() + M;
            }
            tk4Var.j = ((secureRandom.nextFloat() * hl.M(4.0f)) + hl.M(1.2f)) * (tk4Var.c == 0 ? 1 : -1);
            tk4Var.k = -((secureRandom.nextFloat() * hl.M(4.0f)) + hl.M(4.0f));
            tk4Var.h = (heightForAnimation / 2) + secureRandom.nextInt(Math.max(1, heightForAnimation << 1));
            return tk4Var;
        } catch (Exception e) {
            ed4.g(e, true);
            return tk4Var;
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
            boolean z3 = g11.a;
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
                    drawableArr[i2] = b00.e(a.b, R.drawable.heart_confetti);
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
                drawableArr2[i3] = b00.e(a.b, R.drawable.msg_settings_premium);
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
            tk4 tk4Var = (tk4) arrayList.get(i2);
            uk4 uk4Var = tk4Var.l;
            byte b = tk4Var.a;
            Paint[] paintArr = s;
            if (b == 0) {
                f = 2.0f;
                canvas.drawCircle(tk4Var.g, tk4Var.h, hl.M(tk4Var.d), paintArr[tk4Var.b]);
                f2 = 16.0f;
            } else {
                f = 2.0f;
                if (b == 1) {
                    RectF rectF = uk4Var.a;
                    f2 = 16.0f;
                    rectF.set(tk4Var.g - hl.M(tk4Var.d), tk4Var.h - hl.M(2.0f), tk4Var.g + hl.M(tk4Var.d), tk4Var.h + hl.M(2.0f));
                    canvas.save();
                    canvas.rotate(tk4Var.i, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, hl.M(2.0f), hl.M(2.0f), paintArr[tk4Var.b]);
                    canvas.restore();
                } else {
                    f2 = 16.0f;
                    if (b == 2) {
                        Drawable[] drawableArr = x;
                        Drawable drawable = drawableArr != null ? drawableArr[tk4Var.b] : null;
                        Drawable[] drawableArr2 = w;
                        if (drawableArr2 != null) {
                            drawable = drawableArr2[tk4Var.b];
                        }
                        if (drawable != null) {
                            int intrinsicWidth = drawable.getIntrinsicWidth() / 2;
                            int intrinsicHeight = drawable.getIntrinsicHeight() / 2;
                            int i3 = (int) tk4Var.g;
                            int i4 = (int) tk4Var.h;
                            drawable.setBounds(i3 - intrinsicWidth, i4 - intrinsicHeight, i3 + intrinsicWidth, i4 + intrinsicHeight);
                            canvas.save();
                            canvas.rotate(tk4Var.i, tk4Var.g, tk4Var.h);
                            float f3 = tk4Var.d / 6.0f;
                            canvas.scale(f3, f3, tk4Var.g, tk4Var.h);
                            drawable.draw(canvas);
                            canvas.restore();
                        }
                    }
                }
            }
            uk4 uk4Var2 = tk4Var.l;
            float f4 = i / f2;
            float f5 = tk4Var.g;
            float f6 = tk4Var.j;
            tk4Var.g = (f6 * f4) + f5;
            tk4Var.h = (tk4Var.k * f4) + tk4Var.h;
            if (tk4Var.e != 0) {
                float M = hl.M(1.0f) * 0.5f;
                byte b2 = tk4Var.e;
                float f7 = tk4Var.j;
                if (b2 == 1) {
                    float x2 = b00.x(M, f4, 0.05f, f7);
                    tk4Var.j = x2;
                    if (x2 >= M) {
                        tk4Var.e = (byte) 2;
                    }
                } else {
                    float v = dp1.v(M, f4, 0.05f, f7);
                    tk4Var.j = v;
                    if (v <= (-M)) {
                        tk4Var.e = (byte) 1;
                    }
                }
            } else if (tk4Var.c == 0) {
                if (f6 > 0.0f) {
                    float f8 = f6 - (0.05f * f4);
                    tk4Var.j = f8;
                    if (f8 <= 0.0f) {
                        tk4Var.j = 0.0f;
                        tk4Var.e = tk4Var.f;
                    }
                }
            } else if (f6 < 0.0f) {
                float f9 = (0.05f * f4) + f6;
                tk4Var.j = f9;
                if (f9 >= 0.0f) {
                    tk4Var.j = 0.0f;
                    tk4Var.e = tk4Var.f;
                }
            }
            float f10 = (-hl.M(1.0f)) / f;
            float f11 = tk4Var.k;
            boolean z = f11 < f10;
            if (f11 > f10) {
                B = ((hl.M(1.0f) / 3.0f) * f4 * uk4Var2.e) + f11;
                tk4Var.k = B;
            } else {
                B = b00.B(hl.M(1.0f), 3.0f, f4, f11);
                tk4Var.k = B;
            }
            if (z && B > f10) {
                uk4Var2.f++;
            }
            byte b3 = tk4Var.a;
            if (b3 == 1 || b3 == 2) {
                short s2 = (short) ((f4 * 10.0f) + tk4Var.i);
                tk4Var.i = s2;
                if (s2 > 360) {
                    tk4Var.i = (short) (s2 - 360);
                }
            }
            if (tk4Var.h >= uk4Var2.getHeightForAnimation()) {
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
            float x3 = jl9.x(i, 16.0f, 0.15f, this.e);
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
        hl.d3(new xw3((Object) this, (byte) 29));
        b();
    }

    public void b() {
    }
}
