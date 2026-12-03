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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class q04 extends View {
    public static final long g0 = System.currentTimeMillis();
    public static final String[] h0 = new String[100];
    public float E;
    public long F;
    public final RectF G;
    public float H;
    public float I;
    public final bs9 J;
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
    public g49 U;
    public float V;
    public float W;
    public final xt8 a;
    public float a0;
    public z49 b;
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

    public q04(Activity activity, xt8 xt8Var) {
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
        this.J = new bs9();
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
        this.a = xt8Var;
        textPaint.setTypeface(ol.o());
        textPaint.setTextSize(ol.M(10.0f));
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
        q04 q04Var = this;
        Canvas canvas2 = canvas;
        ArrayList arrayList2 = arrayList;
        long j2 = j;
        boolean z = false;
        int i = 0;
        while (i < viewGroup.getChildCount()) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getVisibility() == 0) {
                if (childAt instanceof f49) {
                    f49 f49Var = (f49) childAt;
                    String key = f49Var.getKey();
                    if (key != null) {
                        int indexOf = arrayList2.indexOf(key);
                        HashMap hashMap = q04Var.n;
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
                        if (Math.abs(f49Var.n - f16) > 5.0E-4f) {
                            f49Var.n = f16;
                            f49Var.invalidate();
                            if (f49Var.getParent() instanceof View) {
                                ((View) f49Var.getParent()).invalidate();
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
                            int[] iArr = q04Var.f;
                            childAt.getLocationOnScreen(iArr);
                            int i5 = iArr[0];
                            int[] iArr2 = q04Var.h;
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
                            float M = (f18 + width) - ol.M(9.5f);
                            float M2 = f4 + ol.M(9.5f);
                            float min2 = Math.min(1.0f, b * 1.2f);
                            float M3 = f4 + ol.M(9.5f);
                            if (Float.isNaN(q04Var.H)) {
                                f6 = 1.0f;
                            } else {
                                float f20 = q04Var.H;
                                q04Var.H = f20;
                                float M4 = ol.M(10.0f);
                                float max = Math.max(f, Math.min(1.0f, (M3 - (f20 - M4)) / M4));
                                f6 = 1.0f - ((3.0f - (max * 2.0f)) * (max * max));
                            }
                            float f21 = min2 * f6;
                            if (f21 > f3 && f5 > 0.01f) {
                                float M5 = ol.M(8.0f);
                                if (q04Var.R == null) {
                                    q04Var.R = new LinearGradient(0.0f, -M5, 0.0f, M5, 1946157055, 536870911, Shader.TileMode.CLAMP);
                                    Paint.Style style = Paint.Style.STROKE;
                                    Paint paint = q04Var.S;
                                    paint.setStyle(style);
                                    paint.setShader(q04Var.R);
                                }
                                canvas2.save();
                                canvas2.translate(M, M2);
                                canvas2.scale(f5, f5);
                                q04Var.P.rewind();
                                q04Var.P.addCircle(0.0f, 0.0f, M5, Path.Direction.CW);
                                canvas2.save();
                                canvas2.clipPath(q04Var.P);
                                if (f21 < 0.999f) {
                                    float f22 = f5;
                                    float f23 = -M5;
                                    f7 = f22;
                                    canvas2.saveLayerAlpha(f23, f23, M5, M5, (int) (f21 * 255.0f));
                                } else {
                                    f7 = f5;
                                }
                                xt8 xt8Var = q04Var.a;
                                p59 p59Var = ((b59) xt8Var.b).d;
                                int[] iArr3 = q04Var.Q;
                                p59Var.getLocationOnScreen(iArr3);
                                float f24 = 1.0f / f7;
                                canvas2.scale(f24, f24);
                                canvas2.translate(-M, -M2);
                                float f25 = iArr2[0] - iArr3[0];
                                float f26 = iArr2[1] - iArr3[1];
                                p59 p59Var2 = ((b59) xt8Var.b).d;
                                if (!p59Var2.j0(canvas2) && p59Var2.a3 != null) {
                                    canvas2.save();
                                    canvas2.translate(-f25, -f26);
                                    Bitmap bitmap = p59Var2.a3;
                                    if (bitmap != null) {
                                        p59Var2.y(canvas2, bitmap);
                                    }
                                    canvas2.restore();
                                } else if (uy.q() && p59Var2.j0(canvas2)) {
                                    canvas2.save();
                                    canvas2.translate(-f25, -f26);
                                    Object obj = p59Var2.J1;
                                    canvas2.save();
                                    canvas2.scale(9.0f, 9.0f);
                                    uy.j(canvas2, obj);
                                    canvas2.restore();
                                    canvas2.restore();
                                } else {
                                    n59 n59Var = p59Var2.n;
                                    canvas2.drawColor(lo2.o(n59Var != null ? lo2.f(0.5f, n59Var.b, n59Var.c) : -12947803, ds7.A3));
                                }
                                canvas2.translate(M, M2);
                                canvas2.scale(f7, f7);
                                Paint paint2 = q04Var.c;
                                paint2.setColor(788529151);
                                canvas2.drawCircle(0.0f, 0.0f, M5, paint2);
                                if (f21 < 0.999f) {
                                    canvas2.restore();
                                }
                                canvas2.restore();
                                float O = ol.O(0.6f);
                                Paint paint3 = q04Var.d;
                                paint3.setStrokeWidth(O);
                                paint3.setColor(1207959551);
                                paint3.setAlpha((int) (71.0f * f21));
                                canvas2.drawCircle(0.0f, 0.0f, M5 - ol.O(0.3f), paint3);
                                float M6 = ol.M(10.0f);
                                TextPaint textPaint = q04Var.e;
                                textPaint.setTextSize(M6);
                                textPaint.setColor(-1);
                                Paint.FontMetrics fontMetrics = q04Var.T;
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
                                    textPaint.setShadowLayer(ol.O(1.5f), 0.0f, ol.O(0.5f), Color.argb((int) (f28 * 89.0f), 0, 0, 0));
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
                                    canvas2.drawText(valueOf2, 0.0f, f27 - (ol.M(4.0f) * min), textPaint);
                                } else {
                                    f9 = 0.5f;
                                    f10 = 89.0f;
                                    f11 = 0.0f;
                                    f12 = 4.0f;
                                }
                                float f29 = f21 * min;
                                textPaint.setShadowLayer(ol.O(1.5f), f11, ol.O(f9), Color.argb((int) (f29 * f10), 0, 0, 0));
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
                                canvas2.drawText(valueOf, 0.0f, ((1.0f - min) * ol.M(f12)) + f27, textPaint);
                                textPaint.clearShadowLayer();
                                canvas2.restore();
                            }
                            z = z2;
                        }
                    }
                } else if (childAt instanceof ViewGroup) {
                    z |= q04Var.a(canvas2, (ViewGroup) childAt, arrayList, j2);
                }
            }
            i++;
            q04Var = this;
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
        q04 q04Var;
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
        z49 z49Var;
        p04 p04Var;
        RectF rectF4;
        boolean z5;
        RectF rectF5;
        float f15;
        float f16;
        xt8 xt8Var = this.a;
        b59 b59Var = (b59) xt8Var.b;
        b59 b59Var2 = (b59) xt8Var.b;
        ArrayList arrayList5 = b59Var.d.J;
        long currentTimeMillis = System.currentTimeMillis();
        long j = g0;
        long j2 = currentTimeMillis - j;
        z49 z49Var2 = this.b;
        int[] iArr = this.h;
        RectF rectF6 = this.G;
        if (z49Var2 != null) {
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
                uy.f(canvas, this.K);
            }
            z = a(canvas, this.b, arrayList5, j2);
            q04Var = this;
            arrayList = arrayList5;
            canvas.restore();
        } else {
            q04Var = this;
            f = 2.0f;
            f2 = 0.003f;
            arrayList = arrayList5;
            z = false;
        }
        long j3 = q04Var.c0;
        if (j3 == 0) {
            min = 16;
            f3 = 0.0f;
            arrayList2 = arrayList;
        } else {
            f3 = 0.0f;
            arrayList2 = arrayList;
            min = Math.min(64L, j2 - j3);
        }
        long j4 = q04Var.c0;
        if (j4 != 0 && j2 - j4 > 200) {
            q04Var.W = (q04Var.d0 || j2 - q04Var.b0 < 900) ? 1.0f : f3;
        }
        q04Var.c0 = j2;
        g49 g49Var = q04Var.U;
        float f17 = 0.5f;
        Paint paint = q04Var.c;
        if (g49Var == null || Float.isNaN(q04Var.V) || Float.isNaN(q04Var.H) || !q04Var.U.H) {
            z2 = z;
            rectF = rectF6;
            z3 = true;
            z4 = false;
        } else {
            if (q04Var.d0) {
                rectF4 = rectF6;
                z3 = true;
            } else {
                RectF rectF7 = rectF6;
                z3 = true;
                z3 = true;
                rectF4 = rectF7;
                if (j2 - q04Var.b0 >= 900) {
                    z5 = false;
                    rectF5 = rectF7;
                    f15 = !z5 ? 1.0f : f3;
                    f16 = q04Var.W;
                    if (f16 >= f15) {
                        q04Var.W = my6.z(min, 120.0f, f16, f15);
                    } else if (f16 > f15) {
                        q04Var.W = cq1.x(min, 250.0f, f16, f15);
                    }
                    float f18 = !q04Var.d0 ? 0.6f : 0.45f;
                    float f19 = q04Var.a0;
                    float min2 = (Math.min(1.0f, min / 80.0f) * (f18 - f19)) + f19;
                    q04Var.a0 = min2;
                    z4 = (!z5 || q04Var.W > f3 || Math.abs(min2 - f18) > 0.004f) ? z3 ? 1 : 0 : false;
                    if (q04Var.W > 0.004f) {
                        int computeVerticalScrollRange = q04Var.U.computeVerticalScrollRange();
                        int computeVerticalScrollExtent = q04Var.U.computeVerticalScrollExtent();
                        int computeVerticalScrollOffset = q04Var.U.computeVerticalScrollOffset();
                        if (computeVerticalScrollRange > computeVerticalScrollExtent && computeVerticalScrollExtent > 0) {
                            g49 g49Var2 = q04Var.U;
                            int[] iArr2 = q04Var.e0;
                            g49Var2.getLocationOnScreen(iArr2);
                            q04Var.getLocationOnScreen(iArr);
                            float paddingTop = q04Var.U.getPaddingTop() + (iArr2[z3 ? 1 : 0] - iArr[z3 ? 1 : 0]);
                            float M = ((q04Var.y <= 0.5f || rectF5.isEmpty()) ? q04Var.H - ol.M(10.0f) : Math.min(q04Var.H - ol.M(10.0f), rectF5.top - ol.M(6.0f))) - paddingTop;
                            if (M > ol.M(30.0f)) {
                                z2 = z;
                                float max = Math.max(ol.M(28.0f), (computeVerticalScrollExtent * M) / computeVerticalScrollRange);
                                float A = ig4.A(M, max, my6.w(computeVerticalScrollOffset, computeVerticalScrollRange - computeVerticalScrollExtent, 1.0f, f3), paddingTop);
                                float width = q04Var.getWidth() - ol.M(3.0f);
                                RectF rectF8 = q04Var.f0;
                                rectF8.set(width - ol.M(3.0f), A, width, max + A);
                                paint.setColor(-1);
                                paint.setAlpha((int) (q04Var.a0 * 255.0f * q04Var.W));
                                canvas.drawRoundRect(rectF8, ol.O(1.5f), ol.O(1.5f), paint);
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
            f16 = q04Var.W;
            if (f16 >= f15) {
            }
            if (!q04Var.d0) {
            }
            float f192 = q04Var.a0;
            float min22 = (Math.min(1.0f, min / 80.0f) * (f18 - f192)) + f192;
            q04Var.a0 = min22;
            if (z5) {
            }
            if (q04Var.W > 0.004f) {
            }
            z2 = z;
            rectF = rectF5;
        }
        boolean z6 = z2 | z4;
        ArrayList arrayList6 = q04Var.s;
        arrayList6.clear();
        int i2 = 0;
        while (true) {
            int size2 = arrayList2.size();
            arrayList3 = q04Var.r;
            arrayList4 = arrayList2;
            if (i2 >= size2) {
                break;
            }
            String str = (String) arrayList4.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList3.size()) {
                    p04Var = null;
                    break;
                }
                p04Var = (p04) arrayList3.get(i3);
                if (!p04Var.d && !arrayList6.contains(p04Var) && p04Var.a.equals(str)) {
                    break;
                } else {
                    i3++;
                }
            }
            if (p04Var == null) {
                p04Var = new p04();
                p04Var.b = Float.NaN;
                p04Var.a = str;
            }
            arrayList6.add(p04Var);
            i2++;
            arrayList2 = arrayList4;
        }
        int i4 = 0;
        while (i4 < arrayList3.size()) {
            p04 p04Var2 = (p04) arrayList3.get(i4);
            if (!p04Var2.d && !arrayList6.contains(p04Var2)) {
                p04Var2.d = z3;
            }
            i4++;
            z3 = true;
        }
        ArrayList arrayList7 = q04Var.w;
        arrayList7.clear();
        arrayList7.addAll(arrayList6);
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            if (((p04) arrayList3.get(i5)).d) {
                arrayList7.add(Math.min(i5, arrayList7.size()), (p04) arrayList3.get(i5));
            }
        }
        arrayList3.clear();
        arrayList3.addAll(arrayList7);
        int i6 = 0;
        for (int i7 = 0; i7 < arrayList3.size(); i7++) {
            if (!((p04) arrayList3.get(i7)).d) {
                i6++;
            }
        }
        float M2 = i6 == 0 ? ol.M(50.0f) : ol.M(16.0f) + (ol.M(34.0f) * i6);
        if (Float.isNaN(q04Var.x)) {
            f4 = 0.0f;
        } else {
            float f20 = q04Var.x;
            f4 = 0.0f;
            if (f20 != 0.0f) {
                f5 = ig4.A(M2, f20, 0.25f, f20);
                q04Var.x = f5;
                f6 = i6 <= 0 ? 1.0f : f4;
                long currentTimeMillis2 = System.currentTimeMillis() - j;
                float min3 = q04Var.F != 0 ? Math.min(64.0f, currentTimeMillis2 - r7) : 16.0f;
                q04Var.F = currentTimeMillis2;
                f7 = q04Var.y;
                if (f7 >= f6) {
                    f7 = my6.z(min3, 260.0f, f7, f6);
                    q04Var.y = f7;
                } else if (f7 > f6) {
                    f7 = cq1.x(min3, 260.0f, f7, f6);
                    q04Var.y = f7;
                }
                if (f7 <= f2) {
                    rectF2 = rectF;
                }
                float M3 = ol.M(44.0f);
                float width2 = q04Var.getWidth() / f;
                f8 = q04Var.y;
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
                    f12 = ig4.A(q04Var.x, M3, (pow - 0.4f) / 0.6f, M3);
                    B = 1.0f;
                    f11 = 1.0f;
                } else {
                    float f21 = pow / 0.4f;
                    B = z00.B(pow, 0.4f, 0.39999998f, 0.6f);
                    f11 = f21;
                    f12 = M3;
                }
                q04Var.E = f11;
                float f22 = f9;
                float min4 = Math.min(1.0f, f12 / Math.max(1.0f, q04Var.x)) * B;
                float height = (q04Var.getHeight() - ol.O(18.666666f)) - (M3 / f);
                float f23 = (f12 * B) / f;
                float f24 = (B * M3) / f;
                float f25 = f6;
                rectF.set(width2 - f23, height - f24, f23 + width2, height + f24);
                float height2 = rectF.height() / f;
                n59 n59Var = b59Var2.d.n;
                paint.setColor(n59Var == null ? n59Var.h : 872415231);
                paint.setAlpha((int) (Color.alpha(b59Var2.d.n == null ? r3.h : 872415231) * f11));
                canvas.drawRoundRect(rectF, height2, height2, paint);
                paint.setColor(872415231);
                paint.setAlpha((int) (51.0f * f11));
                canvas.drawRoundRect(rectF, height2, height2, paint);
                RectF rectF9 = rectF;
                q04Var.J.a(height2, f11, 0, canvas, rectF9);
                RectF rectF10 = rectF9;
                canvas.save();
                canvas.clipRect(rectF10);
                int i8 = 0;
                i = 0;
                while (i < arrayList3.size()) {
                    p04 p04Var3 = (p04) arrayList3.get(i);
                    float v = cn9.v(i8, f17, ol.M(f22), (width2 - (q04Var.x / f)) + ol.M(8.0f));
                    if (!p04Var3.d) {
                        i8++;
                    }
                    if (Float.isNaN(p04Var3.b)) {
                        p04Var3.b = v;
                    }
                    boolean z7 = p04Var3.d;
                    if (!z7) {
                        float f26 = p04Var3.b;
                        p04Var3.b = ig4.A(v, f26, 0.3f, f26);
                    }
                    float f27 = p04Var3.c;
                    int i9 = i8;
                    float A2 = ig4.A(z7 ? f4 : 1.0f, f27, 0.28f, f27);
                    p04Var3.c = A2;
                    if (Math.abs(A2 - (z7 ? f4 : 1.0f)) > 0.004f || Math.abs(v - p04Var3.b) > 0.5f) {
                        z6 = true;
                    }
                    Drawable U = b59Var2.d.U(p04Var3.a);
                    if (U != null) {
                        float M4 = ol.M(26.0f);
                        boolean z8 = p04Var3.d;
                        float f28 = p04Var3.c;
                        if (!z8) {
                            if (f28 >= 1.0f) {
                                x = 1.0f;
                            } else {
                                float f29 = f28 - 1.0f;
                                x = z00.x(f29, 1.4f, f29, (2.4f * f29 * f29 * f29) + 1.0f);
                            }
                            f28 = x;
                        }
                        float f30 = M4 * f28 * min4;
                        if (f30 >= 1.0f) {
                            U.setAlpha(ds7.d4);
                            float A3 = ig4.A(p04Var3.b, width2, min4, width2);
                            float f31 = f30 / f;
                            U.setBounds((int) (A3 - f31), (int) (rectF10.centerY() - f31), (int) (A3 + f31), (int) (rectF10.centerY() + f31));
                            l49.b(canvas, U);
                        }
                    }
                    i++;
                    i8 = i9;
                    f17 = 0.5f;
                }
                canvas.restore();
                for (size = arrayList3.size() - 1; size >= 0; size--) {
                    if (((p04) arrayList3.get(size)).d && ((p04) arrayList3.get(size)).c < 0.02f) {
                        arrayList3.remove(size);
                    }
                }
                if (Math.abs(q04Var.x - f10) <= 0.5f) {
                    rectF2 = rectF10;
                }
                z6 = true;
                rectF2 = rectF10;
                f13 = q04Var.y;
                f14 = q04Var.I;
                rectF3 = q04Var.M;
                if (f13 == f14 || !rectF2.equals(rectF3)) {
                    q04Var.I = q04Var.y;
                    rectF3.set(rectF2);
                    z49Var = q04Var.b;
                    if (z49Var != null) {
                        z49Var.invalidate();
                    }
                }
                if (z6 && arrayList3.isEmpty() && arrayList4.isEmpty()) {
                    return;
                }
                q04Var.postInvalidateOnAnimation();
            }
        }
        f5 = M2;
        q04Var.x = f5;
        if (i6 <= 0) {
        }
        long currentTimeMillis22 = System.currentTimeMillis() - j;
        if (q04Var.F != 0) {
        }
        q04Var.F = currentTimeMillis22;
        f7 = q04Var.y;
        if (f7 >= f6) {
        }
        if (f7 <= f2) {
        }
        float M32 = ol.M(44.0f);
        float width22 = q04Var.getWidth() / f;
        f8 = q04Var.y;
        if (f8 >= 0.5f) {
        }
        if (pow < 0.4f) {
        }
        q04Var.E = f11;
        float f222 = f9;
        float min42 = Math.min(1.0f, f12 / Math.max(1.0f, q04Var.x)) * B;
        float height3 = (q04Var.getHeight() - ol.O(18.666666f)) - (M32 / f);
        float f232 = (f12 * B) / f;
        float f242 = (B * M32) / f;
        float f252 = f6;
        rectF.set(width22 - f232, height3 - f242, f232 + width22, height3 + f242);
        float height22 = rectF.height() / f;
        n59 n59Var2 = b59Var2.d.n;
        paint.setColor(n59Var2 == null ? n59Var2.h : 872415231);
        paint.setAlpha((int) (Color.alpha(b59Var2.d.n == null ? r3.h : 872415231) * f11));
        canvas.drawRoundRect(rectF, height22, height22, paint);
        paint.setColor(872415231);
        paint.setAlpha((int) (51.0f * f11));
        canvas.drawRoundRect(rectF, height22, height22, paint);
        RectF rectF92 = rectF;
        q04Var.J.a(height22, f11, 0, canvas, rectF92);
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
        if (Math.abs(q04Var.x - f10) <= 0.5f) {
        }
        z6 = true;
        rectF2 = rectF102;
        f13 = q04Var.y;
        f14 = q04Var.I;
        rectF3 = q04Var.M;
        if (f13 == f14) {
        }
        q04Var.I = q04Var.y;
        rectF3.set(rectF2);
        z49Var = q04Var.b;
        if (z49Var != null) {
        }
        if (z6) {
        }
        q04Var.postInvalidateOnAnimation();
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
                        p04 p04Var = (p04) arrayList.get(i);
                        if (!p04Var.d) {
                            if (Math.abs(motionEvent.getX() - p04Var.b) < ol.M(34.0f) / 2.0f) {
                                p59 p59Var = ((b59) this.a.b).d;
                                ArrayList arrayList2 = p59Var.J;
                                if (i2 >= 0 && i2 < arrayList2.size()) {
                                    arrayList2.remove(i2);
                                    p59Var.c();
                                    p59Var.i0();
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
