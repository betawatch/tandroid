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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class on4 extends View {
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
        y = doa.o() == 0 ? (byte) 50 : (byte) 60;
        E = doa.o() == 0 ? (byte) 20 : (byte) 30;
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

    public on4(Context context) {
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

    public final nn4 a(boolean z) {
        nn4 nn4Var = new nn4(this);
        try {
            SecureRandom secureRandom = Utilities.b;
            byte nextInt = (byte) secureRandom.nextInt(2);
            nn4Var.a = nextInt;
            if (this.h && nextInt == 0) {
                nn4Var.a = (byte) 2;
                nn4Var.b = (byte) secureRandom.nextInt(G.length);
            } else if (this.n && secureRandom.nextBoolean()) {
                nn4Var.a = (byte) 2;
                nn4Var.b = (byte) secureRandom.nextInt(H.length);
            } else {
                nn4Var.b = (byte) secureRandom.nextInt(F.length);
            }
            nn4Var.c = (byte) secureRandom.nextInt(2);
            nn4Var.f = (byte) (secureRandom.nextInt(2) + 1);
            byte b = nn4Var.a;
            if (b == 0 || b == 2) {
                nn4Var.d = (byte) ((secureRandom.nextFloat() * 2.0f) + 4.0f);
            } else {
                nn4Var.d = (byte) ((secureRandom.nextFloat() * 4.0f) + 4.0f);
            }
            if (z) {
                nn4Var.h = (-secureRandom.nextFloat()) * getHeightForAnimation() * 1.2f;
                nn4Var.g = bm.M(5.0f) + secureRandom.nextInt(Math.max(1, getWidthForAnimation() - bm.M(10.0f)));
                nn4Var.e = nn4Var.f;
                return nn4Var;
            }
            int M = bm.M(secureRandom.nextInt(10) + 4);
            int heightForAnimation = getHeightForAnimation() / 4;
            if (nn4Var.c == 0) {
                nn4Var.g = -M;
            } else {
                nn4Var.g = getWidthForAnimation() + M;
            }
            nn4Var.j = ((secureRandom.nextFloat() * bm.M(4.0f)) + bm.M(1.2f)) * (nn4Var.c == 0 ? 1 : -1);
            nn4Var.k = -((secureRandom.nextFloat() * bm.M(4.0f)) + bm.M(4.0f));
            nn4Var.h = (heightForAnimation / 2) + secureRandom.nextInt(Math.max(1, heightForAnimation << 1));
            return nn4Var;
        } catch (Exception e) {
            zf4.g(e, true);
            return nn4Var;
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
            boolean z3 = o21.a;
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
                    drawableArr[i2] = o40.e(a.b, R.drawable.heart_confetti);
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
                drawableArr2[i3] = o40.e(a.b, R.drawable.msg_settings_premium);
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
            nn4 nn4Var = (nn4) arrayList.get(i2);
            on4 on4Var = nn4Var.l;
            byte b2 = nn4Var.a;
            Paint[] paintArr = s;
            if (b2 == 0) {
                f = 2.0f;
                canvas.drawCircle(nn4Var.g, nn4Var.h, bm.M(nn4Var.d), paintArr[nn4Var.b]);
                f2 = 16.0f;
            } else {
                f = 2.0f;
                if (b2 == 1) {
                    RectF rectF = on4Var.a;
                    f2 = 16.0f;
                    rectF.set(nn4Var.g - bm.M(nn4Var.d), nn4Var.h - bm.M(2.0f), nn4Var.g + bm.M(nn4Var.d), nn4Var.h + bm.M(2.0f));
                    canvas.save();
                    canvas.rotate(nn4Var.i, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), paintArr[nn4Var.b]);
                    canvas.restore();
                } else {
                    f2 = 16.0f;
                    if (b2 == 2) {
                        Drawable[] drawableArr = x;
                        Drawable drawable = drawableArr != null ? drawableArr[nn4Var.b] : null;
                        Drawable[] drawableArr2 = w;
                        if (drawableArr2 != null) {
                            drawable = drawableArr2[nn4Var.b];
                        }
                        if (drawable != null) {
                            int intrinsicWidth = drawable.getIntrinsicWidth() / 2;
                            int intrinsicHeight = drawable.getIntrinsicHeight() / 2;
                            int i3 = (int) nn4Var.g;
                            int i4 = (int) nn4Var.h;
                            drawable.setBounds(i3 - intrinsicWidth, i4 - intrinsicHeight, i3 + intrinsicWidth, i4 + intrinsicHeight);
                            canvas.save();
                            canvas.rotate(nn4Var.i, nn4Var.g, nn4Var.h);
                            float f3 = nn4Var.d / 6.0f;
                            canvas.scale(f3, f3, nn4Var.g, nn4Var.h);
                            drawable.draw(canvas);
                            canvas.restore();
                        }
                    }
                }
            }
            on4 on4Var2 = nn4Var.l;
            float f4 = i / f2;
            float f5 = nn4Var.g;
            float f6 = nn4Var.j;
            nn4Var.g = (f6 * f4) + f5;
            nn4Var.h = (nn4Var.k * f4) + nn4Var.h;
            if (nn4Var.e != 0) {
                float M = bm.M(1.0f) * 0.5f;
                byte b3 = nn4Var.e;
                float f7 = nn4Var.j;
                if (b3 == 1) {
                    float y2 = o40.y(M, f4, 0.05f, f7);
                    nn4Var.j = y2;
                    if (y2 >= M) {
                        nn4Var.e = (byte) 2;
                    }
                } else {
                    float i5 = ds1.i(M, f4, 0.05f, f7);
                    nn4Var.j = i5;
                    if (i5 <= (-M)) {
                        nn4Var.e = (byte) 1;
                    }
                }
            } else if (nn4Var.c == 0) {
                if (f6 > 0.0f) {
                    float f8 = f6 - (0.05f * f4);
                    nn4Var.j = f8;
                    if (f8 <= 0.0f) {
                        nn4Var.j = 0.0f;
                        nn4Var.e = nn4Var.f;
                    }
                }
            } else if (f6 < 0.0f) {
                float f9 = (0.05f * f4) + f6;
                nn4Var.j = f9;
                if (f9 >= 0.0f) {
                    nn4Var.j = 0.0f;
                    nn4Var.e = nn4Var.f;
                }
            }
            float f10 = (-bm.M(1.0f)) / f;
            float f11 = nn4Var.k;
            boolean z = f11 < f10;
            if (f11 > f10) {
                B = ((bm.M(1.0f) / 3.0f) * f4 * on4Var2.e) + f11;
                nn4Var.k = B;
            } else {
                B = o40.B(bm.M(1.0f), 3.0f, f4, f11);
                nn4Var.k = B;
            }
            if (z && B > f10) {
                on4Var2.f++;
            }
            byte b4 = nn4Var.a;
            if (b4 == 1 || b4 == 2) {
                short s2 = (short) ((f4 * 10.0f) + nn4Var.i);
                nn4Var.i = s2;
                if (s2 > 360) {
                    nn4Var.i = (short) (s2 - 360);
                }
            }
            if (nn4Var.h >= on4Var2.getHeightForAnimation()) {
                arrayList.remove(i2);
                i2--;
                size--;
            }
            i2++;
        }
        if (this.f >= y / 2 && this.e > 0.2f) {
            if (!this.d) {
                this.d = true;
                for (int i6 = 0; i6 < E; i6++) {
                    arrayList.add(a(true));
                }
            }
            float w2 = ms9.w(i, 16.0f, 0.15f, this.e);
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
        bm.f3(new il4(this, b));
        b();
    }

    public void b() {
    }
}
