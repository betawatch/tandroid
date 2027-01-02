// default package

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Pair;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class ly9 extends FrameLayout implements xue {
    public static float[] o0;
    private static Path p0;
    public boolean H;
    public float I;
    public final km9 J;
    public float K;
    public final int[] L;
    public float M;
    public int N;
    public int O;
    public int P;
    public boolean Q;
    public final ave R;
    public final fa5 S;
    public boolean T;
    public float U;
    public float V;
    public int W;
    public int a;
    public ArrayList a0;
    public final w7 b;
    public CharSequence b0;
    public final Paint c;
    public long c0;
    public final Paint d;
    public float d0;
    public final int e;
    public int e0;
    public final int f;
    public StaticLayout[] f0;
    public TextPaint g0;
    public int h;
    public float h0;
    public int i0;
    public long j0;
    public float k0;
    public final RectF l0;
    public int m0;
    public final un n;
    public int n0;
    public int r;
    public float s;
    public float w;
    public boolean x;
    public ky9 y;

    public ly9(ave aveVar, Context context, boolean z) {
        super(context);
        this.n = new un(this, 0L, 60L, q33.g);
        this.s = -100.0f;
        this.w = -1.0f;
        this.L = new int[]{R.attr.state_enabled, R.attr.state_pressed};
        this.M = 1.0f;
        this.P = 3;
        this.d0 = 0.0f;
        this.e0 = -1;
        this.h0 = 1.0f;
        this.k0 = -1.0f;
        this.l0 = new RectF();
        this.m0 = -1;
        this.R = aveVar;
        setWillNotDraw(false);
        this.c = new Paint(1);
        Paint paint = new Paint(1);
        this.d = paint;
        int i = eve.Ej;
        int u0 = eve.u0(i, aveVar);
        this.a = u0;
        paint.setColor(u0);
        this.f = pm.M(32.0f);
        this.e = pm.M(24.0f);
        this.K = pm.M(6.0f);
        km9 d0 = eve.d0(im2.p(eve.u0(i, aveVar), 40), 1, pm.M(16.0f));
        this.J = d0;
        d0.setCallback(this);
        d0.setVisible(true, false);
        fa5 fa5Var = new fa5(this, context, context, (byte) 1);
        this.S = fa5Var;
        fa5Var.y = true;
        addView(fa5Var, f2i.c(-2.0f, -1));
        setImportantForAccessibility(1);
        w7 w7Var = new w7(this, z);
        this.b = w7Var;
        setAccessibilityDelegate(w7Var);
    }

    private int getTimestampLabelWidth() {
        int i = this.f;
        return (int) (Math.abs(((i / 2.0f) + (this.c0 > 600000 ? pm.M(42.0f) : 0)) - ((getMeasuredWidth() - (i / 2.0f)) - (this.c0 > 600000 ? pm.M(42.0f) : 0))) - pm.M(66.0f));
    }

    private void setTimestampIndex(int i) {
        if (this.m0 != i) {
            this.m0 = i;
            if (i < 0 || i >= this.a0.size()) {
                return;
            }
            this.S.setText((CharSequence) ((Pair) this.a0.get(this.m0)).second);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    public final void a(Canvas canvas, RectF rectF, Paint paint) {
        int i;
        char c;
        float floatValue;
        ?? r17;
        float f;
        float M = pm.M(2.0f);
        ArrayList arrayList = this.a0;
        if (arrayList == null || arrayList.isEmpty()) {
            canvas.drawRoundRect(rectF, M, M, paint);
            return;
        }
        float f2 = rectF.bottom;
        int i2 = this.f;
        float f3 = i2 / 2.0f;
        float measuredWidth = getMeasuredWidth() - (i2 / 2.0f);
        pm.P.set(rectF);
        float M2 = pm.M(this.d0 * 1.0f) / 2.0f;
        Path path = p0;
        if (path == null) {
            path = new Path();
            p0 = path;
        }
        path.reset();
        float M3 = pm.M(4.0f) / (measuredWidth - f3);
        int i3 = 0;
        while (true) {
            i = -1;
            if (i3 >= this.a0.size()) {
                i3 = -1;
                break;
            } else if (((Float) ((Pair) this.a0.get(i3)).first).floatValue() >= M3) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 < 0) {
            i3 = 0;
        }
        boolean z = true;
        int size = this.a0.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            if (1.0f - ((Float) ((Pair) this.a0.get(size)).first).floatValue() >= M3) {
                i = size + 1;
                break;
            }
            size--;
        }
        if (i < 0) {
            i = this.a0.size();
        }
        int i4 = i3;
        while (i4 <= i) {
            if (i4 == i3) {
                floatValue = 0.0f;
                c = 0;
            } else {
                c = 0;
                floatValue = ((Float) ((Pair) this.a0.get(i4 - 1)).first).floatValue();
            }
            float floatValue2 = i4 == i ? 1.0f : ((Float) ((Pair) this.a0.get(i4)).first).floatValue();
            while (i4 != i && i4 != 0) {
                r17 = z;
                if (i4 >= this.a0.size() - 1 || ((Float) ((Pair) this.a0.get(i4)).first).floatValue() - floatValue > M3) {
                    break;
                }
                i4++;
                floatValue2 = ((Float) ((Pair) this.a0.get(i4)).first).floatValue();
                z = r17 == true ? 1 : 0;
            }
            r17 = z;
            RectF rectF2 = pm.P;
            rectF2.left = pm.V1(f3, measuredWidth, floatValue) + (i4 > 0 ? M2 : 0.0f);
            float V1 = pm.V1(f3, measuredWidth, floatValue2) - (i4 < i ? M2 : 0.0f);
            rectF2.right = V1;
            float f4 = rectF.right;
            char c2 = V1 > f4 ? r17 : c;
            if (c2 != 0) {
                rectF2.right = f4;
                V1 = f4;
            }
            float f5 = rectF.left;
            if (V1 >= f5) {
                float f6 = rectF2.left;
                if (f6 < f5) {
                    rectF2.left = f5;
                } else {
                    f5 = f6;
                }
                float[] fArr = o0;
                if (fArr == null) {
                    fArr = new float[8];
                    o0 = fArr;
                }
                f = M3;
                if (i4 == i3 || (c2 != 0 && f5 >= rectF.left)) {
                    fArr[7] = M;
                    fArr[6] = M;
                    fArr[r17] = M;
                    fArr[c] = M;
                    float f7 = 0.7f * M * this.d0;
                    fArr[5] = f7;
                    fArr[4] = f7;
                    fArr[3] = f7;
                    fArr[2] = f7;
                } else {
                    float f8 = 0.7f * M * this.d0;
                    if (i4 >= i) {
                        fArr[7] = f8;
                        fArr[6] = f8;
                        fArr[r17] = f8;
                        fArr[c] = f8;
                        fArr[5] = M;
                        fArr[4] = M;
                        fArr[3] = M;
                        fArr[2] = M;
                    } else {
                        fArr[5] = f8;
                        fArr[4] = f8;
                        fArr[3] = f8;
                        fArr[2] = f8;
                        fArr[7] = f8;
                        fArr[6] = f8;
                        fArr[r17] = f8;
                        fArr[c] = f8;
                    }
                }
                p0.addRoundRect(rectF2, fArr, Path.Direction.CW);
                if (c2 != 0) {
                    break;
                }
            } else {
                f = M3;
            }
            i4++;
            z = r17;
            M3 = f;
        }
        canvas.drawPath(p0, paint);
    }

    public final StaticLayout b(int i, CharSequence charSequence) {
        if (this.g0 == null) {
            TextPaint textPaint = new TextPaint(1);
            this.g0 = textPaint;
            textPaint.setTextSize(pm.M(12.0f));
        }
        this.g0.setColor(eve.u0(eve.Bj, this.R));
        if (charSequence == null) {
            charSequence = "";
        }
        return StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), this.g0, i).setMaxLines(1).setAlignment(Layout.Alignment.ALIGN_CENTER).setEllipsize(TextUtils.TruncateAt.END).setEllipsizedWidth(Math.min(pm.M(400.0f), i)).build();
    }

    public final int c() {
        return Math.max((int) (this.w * (getMeasuredWidth() - this.f)), 0);
    }

    public boolean d(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.U = motionEvent.getX();
            this.V = motionEvent.getY();
            return true;
        }
        int action = motionEvent.getAction();
        km9 km9Var = this.J;
        int i = this.e;
        int i2 = this.f;
        if (action == 1 || motionEvent.getAction() == 3) {
            this.T = false;
            if (motionEvent.getAction() == 1) {
                if (Math.abs(motionEvent.getY() - this.V) < ViewConfiguration.get(getContext()).getScaledTouchSlop()) {
                    int measuredHeight = (getMeasuredHeight() - i) / 2;
                    if (this.h - measuredHeight > motionEvent.getX() || motionEvent.getX() > this.h + i + measuredHeight) {
                        int x = ((int) motionEvent.getX()) - (i / 2);
                        this.h = x;
                        if (x < c()) {
                            this.h = c();
                        } else if (this.h > getMeasuredWidth() - i2) {
                            this.h = getMeasuredWidth() - i2;
                        }
                    }
                    this.r = (int) (motionEvent.getX() - this.h);
                    this.x = true;
                }
            }
            if (this.x) {
                if (motionEvent.getAction() == 1) {
                    if (this.Q) {
                        float measuredWidth = (getMeasuredWidth() - i2) / 2;
                        float f = this.h;
                        if (f >= measuredWidth) {
                            f(false, (f - measuredWidth) / measuredWidth);
                        } else {
                            f(false, -Math.max(0.01f, 1.0f - ((measuredWidth - f) / measuredWidth)));
                        }
                    } else {
                        f(true, this.h / (getMeasuredWidth() - i2));
                    }
                }
                if (km9Var != null) {
                    km9Var.setState(StateSet.NOTHING);
                }
                this.y.M();
                this.x = false;
                pm.i3(new ph6((Object) this, (byte) 25), 50L);
                invalidate();
                return true;
            }
        } else if (motionEvent.getAction() == 2) {
            if (!this.T) {
                ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
                if (Math.abs(motionEvent.getY() - this.V) <= viewConfiguration.getScaledTouchSlop() && Math.abs(motionEvent.getX() - this.U) > viewConfiguration.getScaledTouchSlop()) {
                    this.T = true;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    int measuredHeight2 = (getMeasuredHeight() - i) / 2;
                    if (motionEvent.getY() >= 0.0f && motionEvent.getY() <= getMeasuredHeight()) {
                        if (this.h - measuredHeight2 > motionEvent.getX() || motionEvent.getX() > this.h + i + measuredHeight2) {
                            int x2 = ((int) motionEvent.getX()) - (i / 2);
                            this.h = x2;
                            if (x2 < c()) {
                                this.h = c();
                            } else if (this.h > getMeasuredWidth() - i2) {
                                this.h = getMeasuredWidth() - i2;
                            }
                        }
                        this.r = (int) (motionEvent.getX() - this.h);
                        this.x = true;
                        this.y.M();
                        if (km9Var != null) {
                            km9Var.setState(this.L);
                            km9Var.setHotspot(motionEvent.getX(), motionEvent.getY());
                        }
                        invalidate();
                        return true;
                    }
                }
            } else if (this.x) {
                int x3 = (int) (motionEvent.getX() - this.r);
                this.h = x3;
                if (x3 < c()) {
                    this.h = c();
                } else if (this.h > getMeasuredWidth() - i2) {
                    this.h = getMeasuredWidth() - i2;
                }
                if (this.H) {
                    if (this.Q) {
                        float measuredWidth2 = (getMeasuredWidth() - i2) / 2;
                        float f2 = this.h;
                        if (f2 >= measuredWidth2) {
                            f(false, (f2 - measuredWidth2) / measuredWidth2);
                        } else {
                            f(false, -Math.max(0.01f, 1.0f - ((measuredWidth2 - f2) / measuredWidth2)));
                        }
                    } else {
                        f(false, this.h / (getMeasuredWidth() - i2));
                    }
                }
                if (km9Var != null) {
                    km9Var.setHotspot(motionEvent.getX(), motionEvent.getY());
                }
                invalidate();
                return true;
            }
        }
        return false;
    }

    public final void e(boolean z, float f) {
        double ceil;
        if (getMeasuredWidth() == 0) {
            this.s = f;
            return;
        }
        this.s = -100.0f;
        boolean z2 = this.Q;
        int i = this.f;
        if (z2) {
            float measuredWidth = (getMeasuredWidth() - i) / 2;
            ceil = f < 0.0f ? Math.ceil(((-(f + 1.0f)) * measuredWidth) + measuredWidth) : Math.ceil((f * measuredWidth) + measuredWidth);
        } else {
            ceil = Math.ceil((getMeasuredWidth() - i) * f);
        }
        int i2 = (int) ceil;
        int i3 = this.h;
        if (i3 != i2) {
            if (z) {
                this.N = i3;
                this.M = 0.0f;
            }
            this.h = i2;
            if (i2 < c()) {
                this.h = c();
            } else if (this.h > getMeasuredWidth() - i) {
                this.h = getMeasuredWidth() - i;
            }
            invalidate();
        }
    }

    public final void f(boolean z, float f) {
        ky9 ky9Var = this.y;
        if (ky9Var != null) {
            ky9Var.n(z, f);
        }
        if (this.O > 1) {
            int round = Math.round((r0 - 1) * f);
            if (!z && round != this.W) {
                pm.c4(this);
            }
            this.W = round;
        }
    }

    public final void g(n57 n57Var) {
        String str;
        if (n57Var == null) {
            this.a0 = null;
            this.e0 = -1;
            this.d0 = 0.0f;
            StaticLayout[] staticLayoutArr = this.f0;
            if (staticLayoutArr != null) {
                staticLayoutArr[1] = null;
                staticLayoutArr[0] = null;
            }
            this.b0 = null;
            this.c0 = -1L;
            return;
        }
        Long valueOf = Long.valueOf(((long) n57Var.P0()) * 1000);
        if (valueOf.longValue() < 0) {
            this.a0 = null;
            this.e0 = -1;
            this.d0 = 0.0f;
            StaticLayout[] staticLayoutArr2 = this.f0;
            if (staticLayoutArr2 != null) {
                staticLayoutArr2[1] = null;
                staticLayoutArr2[0] = null;
            }
            this.b0 = null;
            this.c0 = -1L;
            return;
        }
        CharSequence charSequence = n57Var.z;
        if (n57Var.s5()) {
            if (n57Var.B == null && (str = n57Var.k.media.webpage.description) != null) {
                n57Var.B = SpannableString.valueOf(str);
                n57.h(n57Var.b4(), n57Var.B, false, 3, (int) valueOf.longValue(), false);
            }
            charSequence = n57Var.B;
        }
        boolean z = charSequence != this.b0;
        if (z || this.c0 != valueOf.longValue()) {
            this.b0 = charSequence;
            this.c0 = valueOf.longValue() * 10;
            if (getTimestampLabelWidth() != this.n0) {
                requestLayout();
            }
            if (!(charSequence instanceof Spanned)) {
                this.a0 = null;
                this.e0 = -1;
                this.d0 = 0.0f;
                StaticLayout[] staticLayoutArr3 = this.f0;
                if (staticLayoutArr3 != null) {
                    staticLayoutArr3[1] = null;
                    staticLayoutArr3[0] = null;
                    return;
                }
                return;
            }
            Spanned spanned = (Spanned) charSequence;
            try {
                dff[] dffVarArr = (dff[]) spanned.getSpans(0, spanned.length(), dff.class);
                this.a0 = new ArrayList();
                if (z) {
                    this.d0 = 0.0f;
                }
                if (this.g0 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.g0 = textPaint;
                    textPaint.setTextSize(pm.M(12.0f));
                    this.g0.setColor(-1);
                }
                for (dff dffVar : dffVarArr) {
                    if (dffVar != null && dffVar.getURL() != null && dffVar.d != null && dffVar.getURL().startsWith("audio?")) {
                        if (Utilities.A(dffVar.getURL().substring(6)).intValue() >= 0) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(dffVar.d);
                            lw3.l(spannableStringBuilder, this.g0.getFontMetricsInt(), false);
                            this.a0.add(new Pair(Float.valueOf((r4.intValue() * 1000) / valueOf.longValue()), spannableStringBuilder));
                        }
                    }
                }
                Collections.sort(this.a0, new et9((byte) 6));
            } catch (Exception e) {
                xc4.g(e, true);
                this.a0 = null;
                this.e0 = -1;
                this.d0 = 0.0f;
                StaticLayout[] staticLayoutArr4 = this.f0;
                if (staticLayoutArr4 != null) {
                    staticLayoutArr4[1] = null;
                    staticLayoutArr4[0] = null;
                }
            }
        }
    }

    public float getProgress() {
        return getMeasuredWidth() == 0 ? this.s : this.h / (getMeasuredWidth() - this.f);
    }

    public jy9 getSeekBarAccessibilityDelegate() {
        return this.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0288 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0307  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        boolean z;
        float f4;
        ArrayList arrayList;
        int size;
        float f5;
        float f6;
        float f7;
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        float w;
        Canvas canvas2 = canvas;
        int i = this.h;
        boolean z2 = this.Q;
        int i2 = this.f;
        if (!z2 && this.O > 1) {
            i = (int) this.n.f(false, Math.round(i / r3) * ((getMeasuredWidth() - i2) / (this.O - 1.0f)));
        }
        int i3 = i;
        int measuredHeight = getMeasuredHeight();
        int i4 = this.e;
        int i5 = (measuredHeight - i4) / 2;
        int i6 = eve.Cj;
        ave aveVar = this.R;
        int u0 = eve.u0(i6, aveVar);
        Paint paint = this.c;
        paint.setColor(u0);
        float measuredHeight2 = getMeasuredHeight() / 2.0f;
        float f8 = i2 / 2.0f;
        int i7 = i2 / 2;
        float measuredWidth = getMeasuredWidth() - i7;
        float M = measuredHeight2 - (pm.M(this.P) / 2.0f);
        float M2 = (pm.M(this.P) / 2.0f) + measuredHeight2;
        RectF rectF = this.l0;
        rectF.set(f8, M, measuredWidth, M2);
        a(canvas2, rectF, paint);
        if (this.I > 0.0f) {
            paint.setColor(eve.u0(eve.Dj, aveVar));
            f = 0.0f;
            rectF.set(f8, M, (this.I * (getMeasuredWidth() - i2)) + f8, M2);
            a(canvas2, rectF, paint);
        } else {
            f = 0.0f;
        }
        boolean z3 = this.Q;
        Paint paint2 = this.d;
        if (z3) {
            canvas2.drawRect((getMeasuredWidth() / 2) - pm.M(1.0f), (getMeasuredHeight() / 2) - pm.M(6.0f), pm.M(1.0f) + (getMeasuredWidth() / 2), pm.M(6.0f) + (getMeasuredHeight() / 2), paint2);
            if (i3 > (getMeasuredWidth() - i2) / 2) {
                canvas2 = canvas;
                canvas2.drawRect(getMeasuredWidth() / 2, (getMeasuredHeight() / 2) - pm.M(1.0f), i7 + i3, pm.M(1.0f) + (getMeasuredHeight() / 2), paint2);
            } else {
                canvas2 = canvas;
                canvas2.drawRect(i7 + i3, (getMeasuredHeight() / 2) - pm.M(1.0f), getMeasuredWidth() / 2, pm.M(1.0f) + (getMeasuredHeight() / 2), paint2);
            }
            f8 = f8;
        } else {
            float f9 = this.w;
            if (f9 >= f) {
                float f10 = measuredWidth - f8;
                rectF.set((f9 * f10) + f8, M, i3 + f8, M2);
                a(canvas2, rectF, paint2);
                int alpha = paint2.getAlpha();
                rectF.set(f8, M, (this.w * f10) + f8, M2);
                paint2.setAlpha((int) (alpha * 0.5f));
                a(canvas2, rectF, paint2);
                paint2.setAlpha(alpha);
            } else {
                rectF.set(f8, M, i3 + f8, M2);
                a(canvas2, rectF, paint2);
            }
        }
        km9 km9Var = this.J;
        if (km9Var != null) {
            int M3 = (i7 + i3) - pm.M(16.0f);
            int M4 = ((i4 / 2) + i5) - pm.M(16.0f);
            km9Var.setBounds(M3, M4, pm.M(32.0f) + M3, pm.M(32.0f) + M4);
            km9Var.draw(canvas2);
        }
        int M5 = pm.M(this.x ? 8.0f : 6.0f);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime > 18) {
            elapsedRealtime = 16;
        }
        float f11 = this.K;
        float f12 = M5;
        if (f11 != f12) {
            f2 = 16.0f;
            if (f11 < f12) {
                f3 = 8.0f;
                w = b50.B(elapsedRealtime, 60.0f, pm.M(1.0f), f11);
                this.K = w;
                if (w > f12) {
                    this.K = f12;
                    f11 = f12;
                }
                f11 = w;
            } else {
                f3 = 8.0f;
                w = dja.w(elapsedRealtime, 60.0f, pm.M(1.0f), f11);
                this.K = w;
                if (w < f12) {
                    this.K = f12;
                    f11 = f12;
                }
                f11 = w;
            }
            z = true;
        } else {
            f2 = 16.0f;
            f3 = 8.0f;
            z = false;
        }
        float f13 = this.M;
        if (f13 < 1.0f) {
            f4 = (elapsedRealtime / 225.0f) + f13;
            this.M = f4;
            if (f4 < 1.0f) {
                z = true;
                if (f4 >= 1.0f) {
                    float interpolation = 1.0f - tt3.c.getInterpolation(Math.min(1.0f, f4 * 3.0f));
                    float interpolation2 = tt3.d.getInterpolation(this.M);
                    if (interpolation > f) {
                        canvas2.drawCircle(i7 + this.N, (i4 / 2) + i5, this.K * interpolation, paint2);
                    }
                    canvas2.drawCircle(i7 + i3, (i4 / 2) + i5, this.K * interpolation2, paint2);
                } else {
                    canvas2.drawCircle(i7 + i3, (i4 / 2) + i5, f11, paint2);
                }
                arrayList = this.a0;
                if (arrayList != null && !arrayList.isEmpty()) {
                    float progress = getProgress();
                    size = this.a0.size();
                    while (true) {
                        size--;
                        if (size >= 0) {
                            size = -1;
                            break;
                        } else if (((Float) ((Pair) this.a0.get(size)).first).floatValue() - 0.001f <= progress) {
                            break;
                        }
                    }
                    setTimestampIndex(size);
                    if (this.f0 == null) {
                        this.f0 = new StaticLayout[2];
                    }
                    float M6 = (this.c0 <= 600000 ? pm.M(42.0f) : 0) + f8;
                    float abs = Math.abs(M6 - ((getMeasuredWidth() - f8) - (this.c0 <= 600000 ? pm.M(42.0f) : 0))) - pm.M(66.0f);
                    f5 = this.k0;
                    if (f5 > f && Math.abs(f5 - abs) > 0.01f) {
                        StaticLayout[] staticLayoutArr = this.f0;
                        staticLayout = staticLayoutArr[0];
                        if (staticLayout != null) {
                            staticLayoutArr[0] = b((int) abs, staticLayout.getText());
                        }
                        StaticLayout[] staticLayoutArr2 = this.f0;
                        staticLayout2 = staticLayoutArr2[1];
                        if (staticLayout2 != null) {
                            staticLayoutArr2[1] = b((int) abs, staticLayout2.getText());
                        }
                    }
                    this.k0 = abs;
                    if (size != this.e0) {
                        StaticLayout[] staticLayoutArr3 = this.f0;
                        staticLayoutArr3[1] = staticLayoutArr3[0];
                        if (this.x) {
                            pm.c4(this);
                        }
                        if (size < 0 || size >= this.a0.size()) {
                            this.f0[0] = null;
                        } else {
                            CharSequence charSequence = (CharSequence) ((Pair) this.a0.get(size)).second;
                            StaticLayout[] staticLayoutArr4 = this.f0;
                            if (charSequence == null) {
                                staticLayoutArr4[0] = null;
                            } else {
                                staticLayoutArr4[0] = b((int) abs, charSequence);
                            }
                        }
                        this.h0 = f;
                        if (size == -1) {
                            this.i0 = -1;
                        } else {
                            int i8 = this.e0;
                            if (i8 == -1) {
                                this.i0 = 1;
                            } else if (size < i8) {
                                this.i0 = -1;
                            } else if (size > i8) {
                                this.i0 = 1;
                            }
                        }
                        this.e0 = size;
                    }
                    if (this.h0 < 1.0f) {
                        this.h0 = Math.min((Math.min(17L, Math.abs(SystemClock.elapsedRealtime() - this.j0)) / (this.a0.size() > 8 ? 160.0f : 220.0f)) + this.h0, 1.0f);
                        invalidate();
                        this.j0 = SystemClock.elapsedRealtime();
                    }
                    if (this.d0 < 1.0f) {
                        this.d0 = Math.min((Math.min(17L, Math.abs(SystemClock.elapsedRealtime() - this.j0)) / 200.0f) + this.d0, 1.0f);
                        invalidate();
                        SystemClock.elapsedRealtime();
                    }
                    float interpolation3 = q33.f.getInterpolation(this.h0);
                    canvas2.save();
                    canvas2.translate(M6 + pm.M(25.0f), (getMeasuredHeight() / 2.0f) + pm.M(14.0f));
                    this.g0.setColor(eve.u0(eve.Bj, aveVar));
                    if (this.f0[1] != null) {
                        canvas2.save();
                        if (this.i0 != 0) {
                            f7 = 0.0f;
                            canvas2.translate((pm.M(f2) * (-this.i0) * interpolation3) + pm.M(f3), 0.0f);
                        } else {
                            f7 = 0.0f;
                        }
                        canvas2.translate(f7, (-this.f0[1].getHeight()) / 2.0f);
                        this.g0.setAlpha((int) ((1.0f - interpolation3) * 255.0f * this.d0));
                        canvas2.restore();
                    }
                    if (this.f0[0] != null) {
                        canvas2.save();
                        if (this.i0 != 0) {
                            f6 = 0.0f;
                            canvas2.translate(vd4.A(1.0f, interpolation3, pm.M(f2) * this.i0, pm.M(f3)), 0.0f);
                        } else {
                            f6 = 0.0f;
                        }
                        canvas2.translate(f6, (-this.f0[0].getHeight()) / 2.0f);
                        this.g0.setAlpha((int) (interpolation3 * 255.0f * this.d0));
                        canvas2.restore();
                    }
                    canvas2.restore();
                }
                if (z) {
                    return;
                }
                postInvalidateOnAnimation();
                return;
            }
            this.M = 1.0f;
            f13 = 1.0f;
        }
        f4 = f13;
        if (f4 >= 1.0f) {
        }
        arrayList = this.a0;
        if (arrayList != null) {
            float progress2 = getProgress();
            size = this.a0.size();
            while (true) {
                size--;
                if (size >= 0) {
                }
            }
            setTimestampIndex(size);
            if (this.f0 == null) {
            }
            float M62 = (this.c0 <= 600000 ? pm.M(42.0f) : 0) + f8;
            float abs2 = Math.abs(M62 - ((getMeasuredWidth() - f8) - (this.c0 <= 600000 ? pm.M(42.0f) : 0))) - pm.M(66.0f);
            f5 = this.k0;
            if (f5 > f) {
                StaticLayout[] staticLayoutArr5 = this.f0;
                staticLayout = staticLayoutArr5[0];
                if (staticLayout != null) {
                }
                StaticLayout[] staticLayoutArr22 = this.f0;
                staticLayout2 = staticLayoutArr22[1];
                if (staticLayout2 != null) {
                }
            }
            this.k0 = abs2;
            if (size != this.e0) {
            }
            if (this.h0 < 1.0f) {
            }
            if (this.d0 < 1.0f) {
            }
            float interpolation32 = q33.f.getInterpolation(this.h0);
            canvas2.save();
            canvas2.translate(M62 + pm.M(25.0f), (getMeasuredHeight() / 2.0f) + pm.M(14.0f));
            this.g0.setColor(eve.u0(eve.Bj, aveVar));
            if (this.f0[1] != null) {
            }
            if (this.f0[0] != null) {
            }
            canvas2.restore();
        }
        if (z) {
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return d(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = pm.M(14.0f) + (getMeasuredHeight() / 2);
        fa5 fa5Var = this.S;
        int measuredHeight = (fa5Var.getMeasuredHeight() / 2) + M;
        int M2 = pm.M(8.0f) + pm.M(25.0f) + (this.f / 2) + (this.c0 > 600000 ? pm.M(42.0f) : 0);
        fa5Var.layout(M2, measuredHeight - fa5Var.getMeasuredHeight(), fa5Var.getMeasuredWidth() + M2, measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int timestampLabelWidth = getTimestampLabelWidth();
        this.n0 = timestampLabelWidth;
        this.S.measure(View.MeasureSpec.makeMeasureSpec(timestampLabelWidth, TLObject.FLAG_30), 0);
        if (this.s == -100.0f || getMeasuredWidth() <= 0) {
            return;
        }
        setProgress(this.s);
        this.s = -100.0f;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return d(motionEvent);
    }

    public void setBufferedProgress(float f) {
        this.I = f;
        invalidate();
    }

    public void setDelegate(ky9 ky9Var) {
        this.y = ky9Var;
    }

    public void setInnerColor(int i) {
        this.c.setColor(i);
    }

    public void setLineWidth(int i) {
        this.P = i;
    }

    public void setMinProgress(float f) {
        this.w = f;
        float progress = getProgress();
        float f2 = this.w;
        if (progress < f2) {
            e(false, f2);
        }
        invalidate();
    }

    public void setOuterColor(int i) {
        this.d.setColor(i);
        km9 km9Var = this.J;
        if (km9Var != null) {
            eve.G1(km9Var, im2.p(i, 40), true);
        }
    }

    public void setProgress(float f) {
        e(false, f);
    }

    public void setReportChanges(boolean z) {
        this.H = z;
    }

    public void setSeparatorsCount(int i) {
        this.O = i;
    }

    public void setTwoSided(boolean z) {
        this.Q = z;
    }

    @Override // xue
    public final void updateColors() {
        int u0;
        try {
            Paint paint = this.d;
            if (paint == null || paint.getColor() != this.a || (u0 = eve.u0(eve.Ej, this.R)) == this.a) {
                return;
            }
            this.a = u0;
            setOuterColor(u0);
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.J;
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    public ly9(Context context) {
        this(null, context, false);
    }
}
