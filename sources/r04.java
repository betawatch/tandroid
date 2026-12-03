// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class r04 extends View {
    public static final long g0 = System.currentTimeMillis();
    public static final String[] h0 = new String[100];
    public float E;
    public long F;
    public final RectF G;
    public float H;
    public float I;
    public final cs9 J;
    private final Path K;
    public float L;
    public final RectF M;
    public final RectF N;
    public final WeakHashMap O;
    private final Path P;
    public final int[] Q;
    public LinearGradient R;
    public final Paint S;
    public final Paint.FontMetrics T;
    public h49 U;
    public float V;
    public float W;
    public final yt8 a;
    public float a0;
    public a59 b;
    public long b0;
    public final Paint c;
    public long c0;
    public final Paint d;
    public boolean d0;
    public final TextPaint e;
    public final int[] e0;
    public final int[] f;
    public final RectF f0;
    public final int[] h;
    public final HashMap n;
    public final ArrayList r;
    public final ArrayList s;
    public final ArrayList w;
    public float x;
    public float y;

    public r04(Activity activity, yt8 yt8Var) {
        super(activity);
        this.c = new Paint(1);
        Paint paint = new Paint(1);
        this.d = paint;
        TextPaint textPaint = new TextPaint(1);
        this.e = textPaint;
        this.f = new int[2];
        this.h = new int[2];
        this.n = new HashMap();
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new ArrayList();
        this.G = new RectF();
        this.H = Float.NaN;
        this.I = -1.0f;
        this.J = new cs9();
        this.K = new Path();
        this.L = Float.NaN;
        this.M = new RectF();
        this.N = new RectF();
        this.O = new WeakHashMap();
        this.P = new Path();
        this.Q = new int[2];
        this.S = new Paint(1);
        this.T = new Paint.FontMetrics();
        this.V = Float.NaN;
        this.a0 = 0.45f;
        this.e0 = new int[2];
        this.f0 = new RectF();
        this.a = yt8Var;
        textPaint.setTypeface(pl.o());
        textPaint.setTextSize(pl.M(10.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        paint.setStyle(Paint.Style.STROKE);
    }

    public static float b(float[] fArr, long j) {
        float min = Math.min(1.0f, (j - ((long) fArr[2])) / 180.0f);
        float f = fArr[1];
        float f2 = fArr[0] - f;
        float max = 1.0f - Math.max(0.0f, Math.min(1.0f, min));
        return ((1.0f - ((max * max) * max)) * f2) + f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0117, code lost:
    
        if ((r8 - ((long) r3)) < 200) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(Canvas canvas, ViewGroup viewGroup, ArrayList arrayList, long j) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float min;
        float f9;
        float f10;
        float f11;
        float f12;
        String valueOf;
        String valueOf2;
        float sin;
        r04 r04Var = this;
        Canvas canvas2 = canvas;
        ArrayList arrayList2 = arrayList;
        long j2 = j;
        boolean z = false;
        int i = 0;
        while (i < viewGroup.getChildCount()) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getVisibility() == 0) {
                if (childAt instanceof g49) {
                    g49 g49Var = (g49) childAt;
                    String key = g49Var.getKey();
                    if (key != null) {
                        int indexOf = arrayList2.indexOf(key);
                        HashMap hashMap = r04Var.n;
                        float[] fArr = (float[]) hashMap.get(key);
                        if (indexOf >= 0) {
                            int i2 = 0;
                            f = 0.0f;
                            for (int i3 = 0; i3 < indexOf; i3++) {
                                if (arrayList2.indexOf(arrayList2.get(i3)) == i3) {
                                    i2++;
                                }
                            }
                            f2 = 1.0f;
                            int i4 = i2 + 1;
                            if (fArr == null) {
                                float f13 = i4;
                                float[] fArr2 = {1.0f, 0.0f, j2, f13, f13, 0.0f};
                                hashMap.put(key, fArr2);
                                fArr = fArr2;
                            } else {
                                if (fArr[0] != 1.0f) {
                                    fArr[1] = b(fArr, j2);
                                    fArr[0] = 1.0f;
                                    fArr[2] = j2;
                                }
                                float f14 = fArr[3];
                                float f15 = i4;
                                if (f14 != f15) {
                                    fArr[4] = f14;
                                    fArr[3] = f15;
                                    fArr[5] = j2;
                                }
                            }
                        } else {
                            f = 0.0f;
                            f2 = 1.0f;
                            if (fArr != null && fArr[0] != 0.0f) {
                                fArr[1] = b(fArr, j2);
                                fArr[0] = 0.0f;
                                fArr[2] = j2;
                            }
                        }
                        float b = fArr == null ? f : b(fArr, j2);
                        if (fArr != null && b < 0.001f && fArr[0] == f) {
                            hashMap.remove(key);
                        }
                        float f16 = f2 - (0.1f * b);
                        if (Math.abs(g49Var.n - f16) > 5.0E-4f) {
                            g49Var.n = f16;
                            g49Var.invalidate();
                            if (g49Var.getParent() instanceof View) {
                                ((View) g49Var.getParent()).invalidate();
                            }
                        }
                        if (childAt.getAlpha() != f2) {
                            childAt.setAlpha(f2);
                        }
                        if (fArr != null) {
                            if (j2 - ((long) fArr[2]) >= 200) {
                                float f17 = fArr[5];
                                if (f17 != f) {
                                }
                            }
                            z = true;
                        }
                        if (b > 0.004f && fArr != null) {
                            int[] iArr = r04Var.f;
                            childAt.getLocationOnScreen(iArr);
                            int i5 = iArr[0];
                            int[] iArr2 = r04Var.h;
                            float f18 = i5 - iArr2[0];
                            float f19 = iArr[1] - iArr2[1];
                            float width = childAt.getWidth();
                            childAt.getHeight();
                            if (fArr[0] == 1.0f) {
                                f3 = 0.004f;
                                f4 = f19;
                                double d = (j2 - ((long) fArr[2])) / 1000.0d;
                                if (d <= 0.0d) {
                                    sin = f;
                                } else {
                                    double d2 = 20.943950191694146d * d;
                                    sin = (float) (1.0d - (((Math.sin(d2) * 0.6585527928740355d) + Math.cos(d2)) * Math.exp((-13.79269689255487d) * d)));
                                }
                                f5 = (sin * 0.4f) + 0.6f;
                            } else {
                                f3 = 0.004f;
                                f4 = f19;
                                f5 = (0.4f * b) + 0.6f;
                            }
                            boolean z2 = (fArr[0] != 1.0f || j2 - ((long) fArr[2]) >= 600) ? z : true;
                            float M = (f18 + width) - pl.M(9.5f);
                            float M2 = f4 + pl.M(9.5f);
                            float min2 = Math.min(1.0f, b * 1.2f);
                            float M3 = f4 + pl.M(9.5f);
                            if (Float.isNaN(r04Var.H)) {
                                f6 = 1.0f;
                            } else {
                                float f20 = r04Var.H;
                                r04Var.H = f20;
                                float M4 = pl.M(10.0f);
                                float max = Math.max(f, Math.min(1.0f, (M3 - (f20 - M4)) / M4));
                                f6 = 1.0f - ((3.0f - (max * 2.0f)) * (max * max));
                            }
                            float f21 = min2 * f6;
                            if (f21 > f3 && f5 > 0.01f) {
                                float M5 = pl.M(8.0f);
                                if (r04Var.R == null) {
                                    r04Var.R = new LinearGradient(0.0f, -M5, 0.0f, M5, 1946157055, 536870911, Shader.TileMode.CLAMP);
                                    Paint.Style style = Paint.Style.STROKE;
                                    Paint paint = r04Var.S;
                                    paint.setStyle(style);
                                    paint.setShader(r04Var.R);
                                }
                                canvas2.save();
                                canvas2.translate(M, M2);
                                canvas2.scale(f5, f5);
                                r04Var.P.rewind();
                                r04Var.P.addCircle(0.0f, 0.0f, M5, Path.Direction.CW);
                                canvas2.save();
                                canvas2.clipPath(r04Var.P);
                                if (f21 < 0.999f) {
                                    float f22 = f5;
                                    float f23 = -M5;
                                    f7 = f22;
                                    canvas2.saveLayerAlpha(f23, f23, M5, M5, (int) (f21 * 255.0f));
                                } else {
                                    f7 = f5;
                                }
                                yt8 yt8Var = r04Var.a;
                                q59 q59Var = ((c59) yt8Var.b).d;
                                int[] iArr3 = r04Var.Q;
                                q59Var.getLocationOnScreen(iArr3);
                                float f24 = 1.0f / f7;
                                canvas2.scale(f24, f24);
                                canvas2.translate(-M, -M2);
                                float f25 = iArr2[0] - iArr3[0];
                                float f26 = iArr2[1] - iArr3[1];
                                q59 q59Var2 = ((c59) yt8Var.b).d;
                                if (!q59Var2.j0(canvas2) && q59Var2.a3 != null) {
                                    canvas2.save();
                                    canvas2.translate(-f25, -f26);
                                    Bitmap bitmap = q59Var2.a3;
                                    if (bitmap != null) {
                                        q59Var2.y(canvas2, bitmap);
                                    }
                                    canvas2.restore();
                                } else if (vy.q() && q59Var2.j0(canvas2)) {
                                    canvas2.save();
                                    canvas2.translate(-f25, -f26);
                                    Object obj = q59Var2.J1;
                                    canvas2.save();
                                    canvas2.scale(9.0f, 9.0f);
                                    vy.j(canvas2, obj);
                                    canvas2.restore();
                                    canvas2.restore();
                                } else {
                                    o59 o59Var = q59Var2.n;
                                    canvas2.drawColor(mo2.o(o59Var != null ? mo2.f(0.5f, o59Var.b, o59Var.c) : -12947803, es7.A3));
                                }
                                canvas2.translate(M, M2);
                                canvas2.scale(f7, f7);
                                Paint paint2 = r04Var.c;
                                paint2.setColor(788529151);
                                canvas2.drawCircle(0.0f, 0.0f, M5, paint2);
                                if (f21 < 0.999f) {
                                    canvas2.restore();
                                }
                                canvas2.restore();
                                float O = pl.O(0.6f);
                                Paint paint3 = r04Var.d;
                                paint3.setStrokeWidth(O);
                                paint3.setColor(1207959551);
                                paint3.setAlpha((int) (71.0f * f21));
                                canvas2.drawCircle(0.0f, 0.0f, M5 - pl.O(0.3f), paint3);
                                float M6 = pl.M(10.0f);
                                TextPaint textPaint = r04Var.e;
                                textPaint.setTextSize(M6);
                                textPaint.setColor(-1);
                                Paint.FontMetrics fontMetrics = r04Var.T;
                                textPaint.getFontMetrics(fontMetrics);
                                float f27 = (-(fontMetrics.ascent + fontMetrics.descent)) / 2.0f;
                                if (fArr[5] == 0.0f) {
                                    min = 1.0f;
                                    f8 = 1.0f;
                                } else {
                                    f8 = 1.0f;
                                    min = Math.min(1.0f, (j2 - ((long) r4)) / 200.0f);
                                }
                                String[] strArr = h0;
                                if (min < f8) {
                                    float f28 = (f8 - min) * f21;
                                    f12 = 4.0f;
                                    f9 = 0.5f;
                                    f10 = 89.0f;
                                    textPaint.setShadowLayer(pl.O(1.5f), 0.0f, pl.O(0.5f), Color.argb((int) (f28 * 89.0f), 0, 0, 0));
                                    textPaint.setAlpha((int) (f28 * 255.0f));
                                    int i6 = (int) fArr[4];
                                    if (i6 < 0 || i6 >= strArr.length) {
                                        valueOf2 = String.valueOf(i6);
                                    } else {
                                        valueOf2 = strArr[i6];
                                        if (valueOf2 == null) {
                                            valueOf2 = String.valueOf(i6);
                                            strArr[i6] = valueOf2;
                                        }
                                    }
                                    f11 = 0.0f;
                                    canvas2.drawText(valueOf2, 0.0f, f27 - (pl.M(4.0f) * min), textPaint);
                                } else {
                                    f9 = 0.5f;
                                    f10 = 89.0f;
                                    f11 = 0.0f;
                                    f12 = 4.0f;
                                }
                                float f29 = f21 * min;
                                textPaint.setShadowLayer(pl.O(1.5f), f11, pl.O(f9), Color.argb((int) (f29 * f10), 0, 0, 0));
                                textPaint.setAlpha((int) (f29 * 255.0f));
                                int i7 = (int) fArr[3];
                                if (i7 < 0 || i7 >= strArr.length) {
                                    valueOf = String.valueOf(i7);
                                } else {
                                    valueOf = strArr[i7];
                                    if (valueOf == null) {
                                        valueOf = String.valueOf(i7);
                                        strArr[i7] = valueOf;
                                    }
                                }
                                canvas2.drawText(valueOf, 0.0f, ((1.0f - min) * pl.M(f12)) + f27, textPaint);
                                textPaint.clearShadowLayer();
                                canvas2.restore();
                            }
                            z = z2;
                        }
                    }
                } else if (childAt instanceof ViewGroup) {
                    z |= r04Var.a(canvas2, (ViewGroup) childAt, arrayList, j2);
                }
            }
            i++;
            r04Var = this;
            canvas2 = canvas;
            arrayList2 = arrayList;
            j2 = j;
        }
        return z;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:146:0x0352, code lost:
    
        if (r12.isEmpty() == false) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x054f, code lost:
    
        if (java.lang.Math.abs(r10.y - r22) > r16) goto L219;
     */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x015d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        r04 r04Var;
        float f;
        float f2;
        ArrayList arrayList;
        boolean z;
        float f3;
        ArrayList arrayList2;
        long min;
        boolean z2;
        RectF rectF;
        boolean z3;
        boolean z4;
        ArrayList arrayList3;
        ArrayList arrayList4;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float pow;
        float B;
        float f11;
        float f12;
        int i;
        int size;
        float x;
        RectF rectF2;
        float f13;
        float f14;
        RectF rectF3;
        a59 a59Var;
        q04 q04Var;
        RectF rectF4;
        boolean z5;
        RectF rectF5;
        float f15;
        float f16;
        yt8 yt8Var = this.a;
        c59 c59Var = (c59) yt8Var.b;
        c59 c59Var2 = (c59) yt8Var.b;
        ArrayList arrayList5 = c59Var.d.J;
        long currentTimeMillis = System.currentTimeMillis();
        long j = g0;
        long j2 = currentTimeMillis - j;
        a59 a59Var2 = this.b;
        int[] iArr = this.h;
        RectF rectF6 = this.G;
        if (a59Var2 != null) {
            getLocationOnScreen(iArr);
            canvas.save();
            if (Float.isNaN(this.L)) {
                f2 = 0.003f;
            } else {
                f2 = 0.003f;
                canvas.clipRect(0.0f, this.L, getWidth(), getHeight());
            }
            if (this.y <= f2 || rectF6.isEmpty()) {
                f = 2.0f;
            } else {
                this.K.rewind();
                f = 2.0f;
                this.K.addRoundRect(rectF6, rectF6.height() / 2.0f, rectF6.height() / 2.0f, Path.Direction.CW);
                vy.f(canvas, this.K);
            }
            z = a(canvas, this.b, arrayList5, j2);
            r04Var = this;
            arrayList = arrayList5;
            canvas.restore();
        } else {
            r04Var = this;
            f = 2.0f;
            f2 = 0.003f;
            arrayList = arrayList5;
            z = false;
        }
        long j3 = r04Var.c0;
        if (j3 == 0) {
            min = 16;
            f3 = 0.0f;
            arrayList2 = arrayList;
        } else {
            f3 = 0.0f;
            arrayList2 = arrayList;
            min = Math.min(64L, j2 - j3);
        }
        long j4 = r04Var.c0;
        if (j4 != 0 && j2 - j4 > 200) {
            r04Var.W = (r04Var.d0 || j2 - r04Var.b0 < 900) ? 1.0f : f3;
        }
        r04Var.c0 = j2;
        h49 h49Var = r04Var.U;
        float f17 = 0.5f;
        Paint paint = r04Var.c;
        if (h49Var == null || Float.isNaN(r04Var.V) || Float.isNaN(r04Var.H) || !r04Var.U.H) {
            z2 = z;
            rectF = rectF6;
            z3 = true;
            z4 = false;
        } else {
            if (r04Var.d0) {
                rectF4 = rectF6;
                z3 = true;
            } else {
                RectF rectF7 = rectF6;
                z3 = true;
                z3 = true;
                rectF4 = rectF7;
                if (j2 - r04Var.b0 >= 900) {
                    z5 = false;
                    rectF5 = rectF7;
                    f15 = !z5 ? 1.0f : f3;
                    f16 = r04Var.W;
                    if (f16 >= f15) {
                        r04Var.W = x07.w(min, 120.0f, f16, f15);
                    } else if (f16 > f15) {
                        r04Var.W = dq1.x(min, 250.0f, f16, f15);
                    }
                    float f18 = !r04Var.d0 ? 0.6f : 0.45f;
                    float f19 = r04Var.a0;
                    float min2 = (Math.min(1.0f, min / 80.0f) * (f18 - f19)) + f19;
                    r04Var.a0 = min2;
                    z4 = (!z5 || r04Var.W > f3 || Math.abs(min2 - f18) > 0.004f) ? z3 ? 1 : 0 : false;
                    if (r04Var.W > 0.004f) {
                        int computeVerticalScrollRange = r04Var.U.computeVerticalScrollRange();
                        int computeVerticalScrollExtent = r04Var.U.computeVerticalScrollExtent();
                        int computeVerticalScrollOffset = r04Var.U.computeVerticalScrollOffset();
                        if (computeVerticalScrollRange > computeVerticalScrollExtent && computeVerticalScrollExtent > 0) {
                            h49 h49Var2 = r04Var.U;
                            int[] iArr2 = r04Var.e0;
                            h49Var2.getLocationOnScreen(iArr2);
                            r04Var.getLocationOnScreen(iArr);
                            float paddingTop = r04Var.U.getPaddingTop() + (iArr2[z3 ? 1 : 0] - iArr[z3 ? 1 : 0]);
                            float M = ((r04Var.y <= 0.5f || rectF5.isEmpty()) ? r04Var.H - pl.M(10.0f) : Math.min(r04Var.H - pl.M(10.0f), rectF5.top - pl.M(6.0f))) - paddingTop;
                            if (M > pl.M(30.0f)) {
                                z2 = z;
                                float max = Math.max(pl.M(28.0f), (computeVerticalScrollExtent * M) / computeVerticalScrollRange);
                                float z6 = en4.z(M, max, x07.d(computeVerticalScrollOffset, computeVerticalScrollRange - computeVerticalScrollExtent, 1.0f, f3), paddingTop);
                                float width = r04Var.getWidth() - pl.M(3.0f);
                                RectF rectF8 = r04Var.f0;
                                rectF8.set(width - pl.M(3.0f), z6, width, max + z6);
                                paint.setColor(-1);
                                paint.setAlpha((int) (r04Var.a0 * 255.0f * r04Var.W));
                                canvas.drawRoundRect(rectF8, pl.O(1.5f), pl.O(1.5f), paint);
                                rectF = rectF5;
                            }
                        }
                    }
                    z2 = z;
                    rectF = rectF5;
                }
            }
            z5 = z3 ? 1 : 0;
            rectF5 = rectF4;
            if (!z5) {
            }
            f16 = r04Var.W;
            if (f16 >= f15) {
            }
            if (!r04Var.d0) {
            }
            float f192 = r04Var.a0;
            float min22 = (Math.min(1.0f, min / 80.0f) * (f18 - f192)) + f192;
            r04Var.a0 = min22;
            if (z5) {
            }
            if (r04Var.W > 0.004f) {
            }
            z2 = z;
            rectF = rectF5;
        }
        boolean z7 = z2 | z4;
        ArrayList arrayList6 = r04Var.s;
        arrayList6.clear();
        int i2 = 0;
        while (true) {
            int size2 = arrayList2.size();
            arrayList3 = r04Var.r;
            arrayList4 = arrayList2;
            if (i2 >= size2) {
                break;
            }
            String str = (String) arrayList4.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList3.size()) {
                    q04Var = null;
                    break;
                }
                q04Var = (q04) arrayList3.get(i3);
                if (!q04Var.d && !arrayList6.contains(q04Var) && q04Var.a.equals(str)) {
                    break;
                } else {
                    i3++;
                }
            }
            if (q04Var == null) {
                q04Var = new q04();
                q04Var.b = Float.NaN;
                q04Var.a = str;
            }
            arrayList6.add(q04Var);
            i2++;
            arrayList2 = arrayList4;
        }
        int i4 = 0;
        while (i4 < arrayList3.size()) {
            q04 q04Var2 = (q04) arrayList3.get(i4);
            if (!q04Var2.d && !arrayList6.contains(q04Var2)) {
                q04Var2.d = z3;
            }
            i4++;
            z3 = true;
        }
        ArrayList arrayList7 = r04Var.w;
        arrayList7.clear();
        arrayList7.addAll(arrayList6);
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            if (((q04) arrayList3.get(i5)).d) {
                arrayList7.add(Math.min(i5, arrayList7.size()), (q04) arrayList3.get(i5));
            }
        }
        arrayList3.clear();
        arrayList3.addAll(arrayList7);
        int i6 = 0;
        for (int i7 = 0; i7 < arrayList3.size(); i7++) {
            if (!((q04) arrayList3.get(i7)).d) {
                i6++;
            }
        }
        float M2 = i6 == 0 ? pl.M(50.0f) : pl.M(16.0f) + (pl.M(34.0f) * i6);
        if (Float.isNaN(r04Var.x)) {
            f4 = 0.0f;
        } else {
            float f20 = r04Var.x;
            f4 = 0.0f;
            if (f20 != 0.0f) {
                f5 = en4.z(M2, f20, 0.25f, f20);
                r04Var.x = f5;
                f6 = i6 <= 0 ? 1.0f : f4;
                long currentTimeMillis2 = System.currentTimeMillis() - j;
                float min3 = r04Var.F != 0 ? Math.min(64.0f, currentTimeMillis2 - r7) : 16.0f;
                r04Var.F = currentTimeMillis2;
                f7 = r04Var.y;
                if (f7 >= f6) {
                    f7 = x07.w(min3, 260.0f, f7, f6);
                    r04Var.y = f7;
                } else if (f7 > f6) {
                    f7 = dq1.x(min3, 260.0f, f7, f6);
                    r04Var.y = f7;
                }
                if (f7 <= f2) {
                    rectF2 = rectF;
                }
                float M3 = pl.M(44.0f);
                float width2 = r04Var.getWidth() / f;
                f8 = r04Var.y;
                if (f8 >= 0.5f) {
                    pow = f8 * f * f8;
                    f9 = 34.0f;
                    f10 = M2;
                } else {
                    f9 = 34.0f;
                    f10 = M2;
                    pow = 1.0f - (((float) Math.pow((f8 * (-2.0f)) + f, 2.0d)) / f);
                }
                if (pow < 0.4f) {
                    f12 = en4.z(r04Var.x, M3, (pow - 0.4f) / 0.6f, M3);
                    B = 1.0f;
                    f11 = 1.0f;
                } else {
                    float f21 = pow / 0.4f;
                    B = a10.B(pow, 0.4f, 0.39999998f, 0.6f);
                    f11 = f21;
                    f12 = M3;
                }
                r04Var.E = f11;
                float f22 = f9;
                float min4 = Math.min(1.0f, f12 / Math.max(1.0f, r04Var.x)) * B;
                float height = (r04Var.getHeight() - pl.O(18.666666f)) - (M3 / f);
                float f23 = (f12 * B) / f;
                float f24 = (B * M3) / f;
                float f25 = f6;
                rectF.set(width2 - f23, height - f24, f23 + width2, height + f24);
                float height2 = rectF.height() / f;
                o59 o59Var = c59Var2.d.n;
                paint.setColor(o59Var == null ? o59Var.h : 872415231);
                paint.setAlpha((int) (Color.alpha(c59Var2.d.n == null ? r3.h : 872415231) * f11));
                canvas.drawRoundRect(rectF, height2, height2, paint);
                paint.setColor(872415231);
                paint.setAlpha((int) (51.0f * f11));
                canvas.drawRoundRect(rectF, height2, height2, paint);
                RectF rectF9 = rectF;
                r04Var.J.a(height2, f11, 0, canvas, rectF9);
                RectF rectF10 = rectF9;
                canvas.save();
                canvas.clipRect(rectF10);
                int i8 = 0;
                i = 0;
                while (i < arrayList3.size()) {
                    q04 q04Var3 = (q04) arrayList3.get(i);
                    float u = ep9.u(i8, f17, pl.M(f22), (width2 - (r04Var.x / f)) + pl.M(8.0f));
                    if (!q04Var3.d) {
                        i8++;
                    }
                    if (Float.isNaN(q04Var3.b)) {
                        q04Var3.b = u;
                    }
                    boolean z8 = q04Var3.d;
                    if (!z8) {
                        float f26 = q04Var3.b;
                        q04Var3.b = en4.z(u, f26, 0.3f, f26);
                    }
                    float f27 = q04Var3.c;
                    int i9 = i8;
                    float z9 = en4.z(z8 ? f4 : 1.0f, f27, 0.28f, f27);
                    q04Var3.c = z9;
                    if (Math.abs(z9 - (z8 ? f4 : 1.0f)) > 0.004f || Math.abs(u - q04Var3.b) > 0.5f) {
                        z7 = true;
                    }
                    Drawable U = c59Var2.d.U(q04Var3.a);
                    if (U != null) {
                        float M4 = pl.M(26.0f);
                        boolean z10 = q04Var3.d;
                        float f28 = q04Var3.c;
                        if (!z10) {
                            if (f28 >= 1.0f) {
                                x = 1.0f;
                            } else {
                                float f29 = f28 - 1.0f;
                                x = a10.x(f29, 1.4f, f29, (2.4f * f29 * f29 * f29) + 1.0f);
                            }
                            f28 = x;
                        }
                        float f30 = M4 * f28 * min4;
                        if (f30 >= 1.0f) {
                            U.setAlpha(es7.d4);
                            float z11 = en4.z(q04Var3.b, width2, min4, width2);
                            float f31 = f30 / f;
                            U.setBounds((int) (z11 - f31), (int) (rectF10.centerY() - f31), (int) (z11 + f31), (int) (rectF10.centerY() + f31));
                            m49.b(canvas, U);
                        }
                    }
                    i++;
                    i8 = i9;
                    f17 = 0.5f;
                }
                canvas.restore();
                for (size = arrayList3.size() - 1; size >= 0; size--) {
                    if (((q04) arrayList3.get(size)).d && ((q04) arrayList3.get(size)).c < 0.02f) {
                        arrayList3.remove(size);
                    }
                }
                if (Math.abs(r04Var.x - f10) <= 0.5f) {
                    rectF2 = rectF10;
                }
                z7 = true;
                rectF2 = rectF10;
                f13 = r04Var.y;
                f14 = r04Var.I;
                rectF3 = r04Var.M;
                if (f13 == f14 || !rectF2.equals(rectF3)) {
                    r04Var.I = r04Var.y;
                    rectF3.set(rectF2);
                    a59Var = r04Var.b;
                    if (a59Var != null) {
                        a59Var.invalidate();
                    }
                }
                if (z7 && arrayList3.isEmpty() && arrayList4.isEmpty()) {
                    return;
                }
                r04Var.postInvalidateOnAnimation();
            }
        }
        f5 = M2;
        r04Var.x = f5;
        if (i6 <= 0) {
        }
        long currentTimeMillis22 = System.currentTimeMillis() - j;
        if (r04Var.F != 0) {
        }
        r04Var.F = currentTimeMillis22;
        f7 = r04Var.y;
        if (f7 >= f6) {
        }
        if (f7 <= f2) {
        }
        float M32 = pl.M(44.0f);
        float width22 = r04Var.getWidth() / f;
        f8 = r04Var.y;
        if (f8 >= 0.5f) {
        }
        if (pow < 0.4f) {
        }
        r04Var.E = f11;
        float f222 = f9;
        float min42 = Math.min(1.0f, f12 / Math.max(1.0f, r04Var.x)) * B;
        float height3 = (r04Var.getHeight() - pl.O(18.666666f)) - (M32 / f);
        float f232 = (f12 * B) / f;
        float f242 = (B * M32) / f;
        float f252 = f6;
        rectF.set(width22 - f232, height3 - f242, f232 + width22, height3 + f242);
        float height22 = rectF.height() / f;
        o59 o59Var2 = c59Var2.d.n;
        paint.setColor(o59Var2 == null ? o59Var2.h : 872415231);
        paint.setAlpha((int) (Color.alpha(c59Var2.d.n == null ? r3.h : 872415231) * f11));
        canvas.drawRoundRect(rectF, height22, height22, paint);
        paint.setColor(872415231);
        paint.setAlpha((int) (51.0f * f11));
        canvas.drawRoundRect(rectF, height22, height22, paint);
        RectF rectF92 = rectF;
        r04Var.J.a(height22, f11, 0, canvas, rectF92);
        RectF rectF102 = rectF92;
        canvas.save();
        canvas.clipRect(rectF102);
        int i82 = 0;
        i = 0;
        while (i < arrayList3.size()) {
        }
        canvas.restore();
        while (size >= 0) {
        }
        if (Math.abs(r04Var.x - f10) <= 0.5f) {
        }
        z7 = true;
        rectF2 = rectF102;
        f13 = r04Var.y;
        f14 = r04Var.I;
        rectF3 = r04Var.M;
        if (f13 == f14) {
        }
        r04Var.I = r04Var.y;
        rectF3.set(rectF2);
        a59Var = r04Var.b;
        if (a59Var != null) {
        }
        if (z7) {
        }
        r04Var.postInvalidateOnAnimation();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i = 0;
        if (this.y >= 0.5f) {
            if (this.G.contains(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getActionMasked() == 1) {
                    int i2 = 0;
                    while (true) {
                        ArrayList arrayList = this.r;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        q04 q04Var = (q04) arrayList.get(i);
                        if (!q04Var.d) {
                            if (Math.abs(motionEvent.getX() - q04Var.b) < pl.M(34.0f) / 2.0f) {
                                q59 q59Var = ((c59) this.a.b).d;
                                ArrayList arrayList2 = q59Var.J;
                                if (i2 >= 0 && i2 < arrayList2.size()) {
                                    arrayList2.remove(i2);
                                    q59Var.c();
                                    q59Var.i0();
                                }
                                invalidate();
                                return true;
                            }
                            i2++;
                        }
                        i++;
                    }
                }
                return true;
            }
        }
        return false;
    }
}
