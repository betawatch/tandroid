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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class gk4 extends View {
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
        y = yda.o() == 0 ? (byte) 50 : (byte) 60;
        H = yda.o() == 0 ? (byte) 20 : (byte) 30;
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

    public gk4(Context context) {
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

    public final fk4 a(boolean z) {
        fk4 fk4Var = new fk4(this);
        try {
            SecureRandom secureRandom = Utilities.b;
            byte nextInt = (byte) secureRandom.nextInt(2);
            fk4Var.a = nextInt;
            if (this.h && nextInt == 0) {
                fk4Var.a = (byte) 2;
                fk4Var.b = (byte) secureRandom.nextInt(J.length);
            } else if (this.n && secureRandom.nextBoolean()) {
                fk4Var.a = (byte) 2;
                fk4Var.b = (byte) secureRandom.nextInt(K.length);
            } else {
                fk4Var.b = (byte) secureRandom.nextInt(I.length);
            }
            fk4Var.c = (byte) secureRandom.nextInt(2);
            fk4Var.f = (byte) (secureRandom.nextInt(2) + 1);
            byte b = fk4Var.a;
            if (b == 0 || b == 2) {
                fk4Var.d = (byte) ((secureRandom.nextFloat() * 2.0f) + 4.0f);
            } else {
                fk4Var.d = (byte) ((secureRandom.nextFloat() * 4.0f) + 4.0f);
            }
            if (z) {
                fk4Var.h = (-secureRandom.nextFloat()) * getHeightForAnimation() * 1.2f;
                fk4Var.g = pm.M(5.0f) + secureRandom.nextInt(Math.max(1, getWidthForAnimation() - pm.M(10.0f)));
                fk4Var.e = fk4Var.f;
                return fk4Var;
            }
            int M = pm.M(secureRandom.nextInt(10) + 4);
            int heightForAnimation = getHeightForAnimation() / 4;
            if (fk4Var.c == 0) {
                fk4Var.g = -M;
            } else {
                fk4Var.g = getWidthForAnimation() + M;
            }
            fk4Var.j = ((secureRandom.nextFloat() * pm.M(4.0f)) + pm.M(1.2f)) * (fk4Var.c == 0 ? 1 : -1);
            fk4Var.k = -((secureRandom.nextFloat() * pm.M(4.0f)) + pm.M(4.0f));
            fk4Var.h = (heightForAnimation / 2) + secureRandom.nextInt(Math.max(1, heightForAnimation << 1));
            return fk4Var;
        } catch (Exception e) {
            xc4.g(e, true);
            return fk4Var;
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
            boolean z3 = i21.a;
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
                    drawableArr[i2] = b50.e(a.b, R.drawable.heart_confetti);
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
                drawableArr2[i3] = b50.e(a.b, R.drawable.msg_settings_premium);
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
            fk4 fk4Var = (fk4) arrayList.get(i2);
            gk4 gk4Var = fk4Var.l;
            byte b = fk4Var.a;
            Paint[] paintArr = s;
            if (b == 0) {
                f = 2.0f;
                canvas.drawCircle(fk4Var.g, fk4Var.h, pm.M(fk4Var.d), paintArr[fk4Var.b]);
                f2 = 16.0f;
            } else {
                f = 2.0f;
                if (b == 1) {
                    RectF rectF = gk4Var.a;
                    f2 = 16.0f;
                    rectF.set(fk4Var.g - pm.M(fk4Var.d), fk4Var.h - pm.M(2.0f), fk4Var.g + pm.M(fk4Var.d), fk4Var.h + pm.M(2.0f));
                    canvas.save();
                    canvas.rotate(fk4Var.i, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, pm.M(2.0f), pm.M(2.0f), paintArr[fk4Var.b]);
                    canvas.restore();
                } else {
                    f2 = 16.0f;
                    if (b == 2) {
                        Drawable[] drawableArr = x;
                        Drawable drawable = drawableArr != null ? drawableArr[fk4Var.b] : null;
                        Drawable[] drawableArr2 = w;
                        if (drawableArr2 != null) {
                            drawable = drawableArr2[fk4Var.b];
                        }
                        if (drawable != null) {
                            int intrinsicWidth = drawable.getIntrinsicWidth() / 2;
                            int intrinsicHeight = drawable.getIntrinsicHeight() / 2;
                            int i3 = (int) fk4Var.g;
                            int i4 = (int) fk4Var.h;
                            drawable.setBounds(i3 - intrinsicWidth, i4 - intrinsicHeight, i3 + intrinsicWidth, i4 + intrinsicHeight);
                            canvas.save();
                            canvas.rotate(fk4Var.i, fk4Var.g, fk4Var.h);
                            float f3 = fk4Var.d / 6.0f;
                            canvas.scale(f3, f3, fk4Var.g, fk4Var.h);
                            drawable.draw(canvas);
                            canvas.restore();
                        }
                    }
                }
            }
            gk4 gk4Var2 = fk4Var.l;
            float f4 = i / f2;
            float f5 = fk4Var.g;
            float f6 = fk4Var.j;
            fk4Var.g = (f6 * f4) + f5;
            fk4Var.h = (fk4Var.k * f4) + fk4Var.h;
            if (fk4Var.e != 0) {
                float M = pm.M(1.0f) * 0.5f;
                byte b2 = fk4Var.e;
                float f7 = fk4Var.j;
                if (b2 == 1) {
                    float y2 = b50.y(M, f4, 0.05f, f7);
                    fk4Var.j = y2;
                    if (y2 >= M) {
                        fk4Var.e = (byte) 2;
                    }
                } else {
                    float f8 = op1.f(M, f4, 0.05f, f7);
                    fk4Var.j = f8;
                    if (f8 <= (-M)) {
                        fk4Var.e = (byte) 1;
                    }
                }
            } else if (fk4Var.c == 0) {
                if (f6 > 0.0f) {
                    float f9 = f6 - (0.05f * f4);
                    fk4Var.j = f9;
                    if (f9 <= 0.0f) {
                        fk4Var.j = 0.0f;
                        fk4Var.e = fk4Var.f;
                    }
                }
            } else if (f6 < 0.0f) {
                float f10 = (0.05f * f4) + f6;
                fk4Var.j = f10;
                if (f10 >= 0.0f) {
                    fk4Var.j = 0.0f;
                    fk4Var.e = fk4Var.f;
                }
            }
            float f11 = (-pm.M(1.0f)) / f;
            float f12 = fk4Var.k;
            boolean z = f12 < f11;
            if (f12 > f11) {
                B = ((pm.M(1.0f) / 3.0f) * f4 * gk4Var2.e) + f12;
                fk4Var.k = B;
            } else {
                B = b50.B(pm.M(1.0f), 3.0f, f4, f12);
                fk4Var.k = B;
            }
            if (z && B > f11) {
                gk4Var2.f++;
            }
            byte b3 = fk4Var.a;
            if (b3 == 1 || b3 == 2) {
                short s2 = (short) ((f4 * 10.0f) + fk4Var.i);
                fk4Var.i = s2;
                if (s2 > 360) {
                    fk4Var.i = (short) (s2 - 360);
                }
            }
            if (fk4Var.h >= gk4Var2.getHeightForAnimation()) {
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
            float w2 = dja.w(i, 16.0f, 0.15f, this.e);
            this.e = w2;
            if (w2 < 0.2f) {
                this.e = 0.2f;
            }
        }
        if (!arrayList.isEmpty()) {
            invalidate();
            return;
        }
        this.c = false;
        pm.h3(new sh4(this, (byte) 4));
        b();
    }

    public void b() {
    }
}
