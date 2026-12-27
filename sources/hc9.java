// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class hc9 extends View {
    public final p71 H;
    public int I;
    public boolean J;
    public float K;
    public int L;
    public boolean M;
    public RadialGradient N;
    public float O;
    public final Paint P;
    public final Matrix Q;
    public eo0 R;
    public float S;
    public float T;
    public final PorterDuffColorFilter a;
    public final PorterDuffColorFilter b;
    public eod c;
    public eod d;
    public hc9 e;
    public hc9 f;
    public final Paint h;
    public final Paint n;
    private final Path r;
    public final Drawable s;
    public final RectF w;
    public final Paint x;
    private final Path y;

    public hc9(Context context) {
        super(context);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.a = new PorterDuffColorFilter(-1, mode);
        this.b = new PorterDuffColorFilter(-16777216, mode);
        this.h = new Paint();
        Paint paint = new Paint();
        this.n = paint;
        Path path = new Path();
        this.r = path;
        this.w = new RectF();
        this.x = new Paint(1);
        this.y = new Path();
        this.H = new p71(this);
        this.I = -1;
        this.P = new Paint(1);
        this.Q = new Matrix();
        this.s = w50.e(context, R.drawable.files_music);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        path.moveTo(0.0f, -an.O(3.33f));
        path.lineTo(an.O(3.16f), 0.0f);
        path.lineTo(0.0f, an.O(3.33f));
        setColor(null);
        e("Author", " - Title");
    }

    public final void a() {
        boolean z = this.K < 0.8f && an.B(this.L) > 0.72f;
        this.I = z ? -16777216 : -1;
        this.s.setColorFilter(z ? this.b : this.a);
        this.h.setColor(this.I);
        this.n.setColor(ord.q1(0.85f, this.I));
        invalidate();
    }

    public void b(Canvas canvas, float f) {
        float height = getHeight() / 2.0f;
        int M = an.M(13.0f);
        int i = (int) height;
        int i2 = M / 2;
        int i3 = i - i2;
        int i4 = i + i2;
        Drawable drawable = this.s;
        drawable.setBounds(0, i3, M, i4);
        drawable.draw(canvas);
        canvas.translate(an.M(16.6f), 0.0f);
        this.c.c(0.0f, height, f, this.I, canvas);
        canvas.translate(this.c.j(), 0.0f);
        this.d.c(0.0f, height, f * 0.85f, this.I, canvas);
        canvas.translate(this.d.j(), 0.0f);
        float O = an.O(1.16f);
        Paint paint = this.n;
        paint.setStrokeWidth(O);
        canvas.translate(an.O(4.8f), height);
        canvas.drawPath(this.r, paint);
    }

    public float c(float f) {
        float max = Math.max(0.0f, ((f - an.M(16.0f)) - an.M(16.6f)) - an.M(8.0f));
        eod eodVar = this.c;
        eodVar.p = max / 2.0f;
        this.d.p = Math.max(0.0f, max - eodVar.j());
        return this.d.j() + this.c.j() + an.M(16.6f) + an.M(8.0f);
    }

    public final void d(int i, boolean z) {
        hc9 hc9Var = this.e;
        if (hc9Var != null) {
            hc9Var.d(i, z);
        }
        if (this.L == i && this.M == z) {
            return;
        }
        this.L = i;
        this.M = z;
        this.N = null;
        this.x.setColor(i);
        a();
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (Utilities.l(this.T / an.M(21.0f)) <= 0.0f) {
            return false;
        }
        int action = motionEvent.getAction();
        RectF rectF = this.w;
        p71 p71Var = this.H;
        if (action == 0) {
            p71Var.c(rectF.contains(motionEvent.getX(), motionEvent.getY()));
        } else if (motionEvent.getAction() == 2 && p71Var.i) {
            if (!rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                p71Var.c(false);
            }
        } else if (motionEvent.getAction() == 3) {
            p71Var.c(false);
        } else if (motionEvent.getAction() == 1) {
            if (p71Var.i) {
                performClick();
            }
            p71Var.c(false);
        }
        return p71Var.i;
    }

    public final void e(String str, String str2) {
        this.c = new eod(str, 11.0f, an.o());
        this.d = new eod(str2, 11.0f, null);
        setContentDescription(qo6.M0(2131754794, null) + " " + ((Object) str) + " — " + ((Object) str2));
    }

    public final void f(float f, float f2) {
        hc9 hc9Var = this.e;
        if (hc9Var != null) {
            hc9Var.f(f, f2);
        }
        this.T = f2;
        setTranslationY(f - an.M(12.0f));
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float c;
        float width;
        if (this.c == null || this.d == null) {
            return;
        }
        float l = Utilities.l(this.T / an.M(21.0f));
        float a = this.H.a(0.02f);
        if (l <= 0.0f) {
            eo0 eo0Var = this.R;
            if (eo0Var != null) {
                eo0Var.setAlpha(0);
                return;
            }
            return;
        }
        int width2 = getWidth() - (an.M(12.0f) << 1);
        hc9 hc9Var = this.e;
        if (hc9Var == null) {
            hc9Var = this.f;
        }
        if (hc9Var == null || hc9Var.getVisibility() != 0) {
            c = c(width2) + an.M(16.0f);
            width = (getWidth() - c) / 2.0f;
        } else {
            hc9 hc9Var2 = this.f;
            if (hc9Var2 == null) {
                hc9Var2 = this;
            }
            hc9 hc9Var3 = this.e;
            if (hc9Var3 == null) {
                hc9Var3 = this;
            }
            float f = width2;
            c = hc9Var3.c(f / 2.0f) + an.M(16.0f);
            float c2 = hc9Var2.c(Math.max(0.0f, (f - c) - an.M(6.0f))) + an.M(16.0f);
            width = (((getWidth() - c2) - an.M(6.0f)) - c) / 2.0f;
            if (this.f != null) {
                width += c2 + an.M(6.0f);
            } else {
                c = c2;
            }
        }
        RectF rectF = this.w;
        rectF.set(width, an.M(10.0f), c + width, (an.M(17.0f) * l) + an.M(10.0f));
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), getHeight() / 2.0f);
        if (this.R != null) {
            float height = rectF.height() / 2.0f;
            if (this.S != height) {
                this.S = height;
                this.R.s(height);
            }
            this.R.setBounds((int) rectF.left, (int) rectF.top, (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            this.R.setAlpha((int) (255.0f * l));
            this.R.draw(canvas);
        } else {
            float f2 = this.M ? 0.1f : 1.0f;
            Paint paint = this.x;
            paint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            int alpha = paint.getAlpha();
            paint.setAlpha((int) (alpha * l * f2));
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
            paint.setAlpha(alpha);
            if (this.M && this.L != 0) {
                RadialGradient radialGradient = this.N;
                Paint paint2 = this.P;
                if (radialGradient == null || this.O != rectF.width()) {
                    this.O = rectF.width();
                    RadialGradient radialGradient2 = new RadialGradient(rectF.width() / 2.0f, an.M(17.0f) / 2.0f, rectF.width() * 0.65f, ord.q1(0.8f, this.L), this.L, Shader.TileMode.CLAMP);
                    this.N = radialGradient2;
                    paint2.setShader(radialGradient2);
                }
                float f3 = rectF.left;
                float f4 = rectF.top;
                Matrix matrix = this.Q;
                matrix.setTranslate(f3, f4);
                this.N.setLocalMatrix(matrix);
                paint2.setAlpha((int) (255.0f * l));
                canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint2);
            }
        }
        this.y.rewind();
        this.y.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.y);
        canvas.translate(rectF.left + an.M(8.0f), 0.0f);
        b(canvas, l);
        canvas.restore();
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(37.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        hc9 hc9Var = this.e;
        if (hc9Var != null) {
            hc9Var.setAlpha(f);
        }
    }

    public void setColor(aq7 aq7Var) {
        this.J = aq7Var != null;
        hc9 hc9Var = this.e;
        if (hc9Var != null) {
            hc9Var.setColor(aq7Var);
        }
        invalidate();
    }

    public void setGlassFactory(go0 go0Var) {
        hc9 hc9Var = this.e;
        if (hc9Var != null) {
            hc9Var.setGlassFactory(go0Var);
        }
        this.R = go0Var != null ? go0Var.c(this, x99.p, false) : null;
        this.S = 0.0f;
        invalidate();
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0054, code lost:
    
        if (android.text.TextUtils.isEmpty(r0) != false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setMusicDocument(TLRPC.Document document) {
        String str;
        String str2;
        int i = 0;
        if (document != null) {
            for (int i2 = 0; i2 < document.attributes.size(); i2++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i2);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && !documentAttribute.voice) {
                    str = documentAttribute.performer;
                    break;
                }
            }
        }
        str = null;
        if (document != null) {
            while (true) {
                if (i < document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = document.attributes.get(i);
                    if (documentAttribute2 instanceof TLRPC.TL_documentAttributeAudio) {
                        str2 = documentAttribute2.title;
                        if (str2 == null || str2.length() == 0) {
                            str2 = hk4.D(document);
                        }
                    } else {
                        i++;
                    }
                } else {
                    str2 = hk4.D(document);
                }
            }
        }
        str2 = null;
        if (TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(str2)) {
                str = qo6.M0(2131753854, null);
                str2 = " - ".concat(qo6.M0(2131753853, null));
            } else {
                str = "";
            }
        } else if (TextUtils.isEmpty(str2)) {
            str2 = "";
        } else {
            str2 = " - " + ((Object) str2);
        }
        e(str, str2);
    }

    public void setParentExpanded(float f) {
        hc9 hc9Var = this.e;
        if (hc9Var != null) {
            hc9Var.setParentExpanded(f);
        }
        if (this.K != f) {
            this.K = f;
            a();
            invalidate();
        }
    }

    public void setTrailingView(hc9 hc9Var) {
        this.e = hc9Var;
        hc9Var.f = this;
        invalidate();
        hc9Var.invalidate();
    }
}
