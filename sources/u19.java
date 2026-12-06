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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class u19 extends View {
    public final z51 E;
    public int F;
    public boolean G;
    public float H;
    public int I;
    public boolean J;
    public RadialGradient K;
    public float L;
    public final Paint M;
    public final Matrix N;
    public lm0 O;
    public float P;
    public float Q;
    public final PorterDuffColorFilter a;
    public final PorterDuffColorFilter b;
    public hsb c;
    public hsb d;
    public u19 e;
    public u19 f;
    public final Paint h;
    public final Paint n;
    private final Path r;
    public final Drawable s;
    public final RectF w;
    public final Paint x;
    private final Path y;

    public u19(Context context) {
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
        this.E = new z51(this);
        this.F = -1;
        this.M = new Paint(1);
        this.N = new Matrix();
        this.s = f10.e(context, R.drawable.files_music);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        path.moveTo(0.0f, -ul.O(3.33f));
        path.lineTo(ul.O(3.16f), 0.0f);
        path.lineTo(0.0f, ul.O(3.33f));
        setColor(null);
        e("Author", " - Title");
    }

    public final void a() {
        boolean z = this.H < 0.8f && ul.B(this.I) > 0.72f;
        this.F = z ? -16777216 : -1;
        this.s.setColorFilter(z ? this.b : this.a);
        this.h.setColor(this.F);
        this.n.setColor(svb.r1(0.85f, this.F));
        invalidate();
    }

    public void b(Canvas canvas, float f) {
        float height = getHeight() / 2.0f;
        int M = ul.M(13.0f);
        int i = (int) height;
        int i2 = M / 2;
        int i3 = i - i2;
        int i4 = i + i2;
        Drawable drawable = this.s;
        drawable.setBounds(0, i3, M, i4);
        drawable.draw(canvas);
        canvas.translate(ul.M(16.6f), 0.0f);
        this.c.c(0.0f, height, f, this.F, canvas);
        canvas.translate(this.c.j(), 0.0f);
        this.d.c(0.0f, height, f * 0.85f, this.F, canvas);
        canvas.translate(this.d.j(), 0.0f);
        float O = ul.O(1.16f);
        Paint paint = this.n;
        paint.setStrokeWidth(O);
        canvas.translate(ul.O(4.8f), height);
        canvas.drawPath(this.r, paint);
    }

    public float c(float f) {
        float max = Math.max(0.0f, ((f - ul.M(16.0f)) - ul.M(16.6f)) - ul.M(8.0f));
        hsb hsbVar = this.c;
        hsbVar.p = max / 2.0f;
        this.d.p = Math.max(0.0f, max - hsbVar.j());
        return this.d.j() + this.c.j() + ul.M(16.6f) + ul.M(8.0f);
    }

    public final void d(int i, boolean z) {
        u19 u19Var = this.e;
        if (u19Var != null) {
            u19Var.d(i, z);
        }
        if (this.I == i && this.J == z) {
            return;
        }
        this.I = i;
        this.J = z;
        this.K = null;
        this.x.setColor(i);
        a();
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (Utilities.l(this.Q / ul.M(21.0f)) <= 0.0f) {
            return false;
        }
        int action = motionEvent.getAction();
        RectF rectF = this.w;
        z51 z51Var = this.E;
        if (action == 0) {
            z51Var.c(rectF.contains(motionEvent.getX(), motionEvent.getY()));
        } else if (motionEvent.getAction() == 2 && z51Var.i) {
            if (!rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                z51Var.c(false);
            }
        } else if (motionEvent.getAction() == 3) {
            z51Var.c(false);
        } else if (motionEvent.getAction() == 1) {
            if (z51Var.i) {
                performClick();
            }
            z51Var.c(false);
        }
        return z51Var.i;
    }

    public final void e(String str, String str2) {
        this.c = new hsb(str, 11.0f, ul.o());
        this.d = new hsb(str2, 11.0f, null);
        setContentDescription(fg6.M0(2131754794, null) + " " + ((Object) str) + " — " + ((Object) str2));
    }

    public final void f(float f, float f2) {
        u19 u19Var = this.e;
        if (u19Var != null) {
            u19Var.f(f, f2);
        }
        this.Q = f2;
        setTranslationY(f - ul.M(12.0f));
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float c;
        float width;
        if (this.c == null || this.d == null) {
            return;
        }
        float l = Utilities.l(this.Q / ul.M(21.0f));
        float a = this.E.a(0.02f);
        if (l <= 0.0f) {
            lm0 lm0Var = this.O;
            if (lm0Var != null) {
                lm0Var.setAlpha(0);
                return;
            }
            return;
        }
        int width2 = getWidth() - (ul.M(12.0f) << 1);
        u19 u19Var = this.e;
        if (u19Var == null) {
            u19Var = this.f;
        }
        if (u19Var == null || u19Var.getVisibility() != 0) {
            c = c(width2) + ul.M(16.0f);
            width = (getWidth() - c) / 2.0f;
        } else {
            u19 u19Var2 = this.f;
            if (u19Var2 == null) {
                u19Var2 = this;
            }
            u19 u19Var3 = this.e;
            if (u19Var3 == null) {
                u19Var3 = this;
            }
            float f = width2;
            c = u19Var3.c(f / 2.0f) + ul.M(16.0f);
            float c2 = u19Var2.c(Math.max(0.0f, (f - c) - ul.M(6.0f))) + ul.M(16.0f);
            width = (((getWidth() - c2) - ul.M(6.0f)) - c) / 2.0f;
            if (this.f != null) {
                width += c2 + ul.M(6.0f);
            } else {
                c = c2;
            }
        }
        RectF rectF = this.w;
        rectF.set(width, ul.M(10.0f), c + width, (ul.M(17.0f) * l) + ul.M(10.0f));
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), getHeight() / 2.0f);
        if (this.O != null) {
            float height = rectF.height() / 2.0f;
            if (this.P != height) {
                this.P = height;
                this.O.s(height);
            }
            this.O.setBounds((int) rectF.left, (int) rectF.top, (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            this.O.setAlpha((int) (255.0f * l));
            this.O.draw(canvas);
        } else {
            float f2 = this.J ? 0.1f : 1.0f;
            Paint paint = this.x;
            paint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            int alpha = paint.getAlpha();
            paint.setAlpha((int) (alpha * l * f2));
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
            paint.setAlpha(alpha);
            if (this.J && this.I != 0) {
                RadialGradient radialGradient = this.K;
                Paint paint2 = this.M;
                if (radialGradient == null || this.L != rectF.width()) {
                    this.L = rectF.width();
                    RadialGradient radialGradient2 = new RadialGradient(rectF.width() / 2.0f, ul.M(17.0f) / 2.0f, rectF.width() * 0.65f, svb.r1(0.8f, this.I), this.I, Shader.TileMode.CLAMP);
                    this.K = radialGradient2;
                    paint2.setShader(radialGradient2);
                }
                float f3 = rectF.left;
                float f4 = rectF.top;
                Matrix matrix = this.N;
                matrix.setTranslate(f3, f4);
                this.K.setLocalMatrix(matrix);
                paint2.setAlpha((int) (255.0f * l));
                canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint2);
            }
        }
        this.y.rewind();
        this.y.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.y);
        canvas.translate(rectF.left + ul.M(8.0f), 0.0f);
        b(canvas, l);
        canvas.restore();
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(37.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        u19 u19Var = this.e;
        if (u19Var != null) {
            u19Var.setAlpha(f);
        }
    }

    public void setColor(gh7 gh7Var) {
        this.G = gh7Var != null;
        u19 u19Var = this.e;
        if (u19Var != null) {
            u19Var.setColor(gh7Var);
        }
        invalidate();
    }

    public void setGlassFactory(nm0 nm0Var) {
        u19 u19Var = this.e;
        if (u19Var != null) {
            u19Var.setGlassFactory(nm0Var);
        }
        this.O = nm0Var != null ? nm0Var.c(this, sz8.r, false) : null;
        this.P = 0.0f;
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
                            str2 = df4.C(document);
                        }
                    } else {
                        i++;
                    }
                } else {
                    str2 = df4.C(document);
                }
            }
        }
        str2 = null;
        if (TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(str2)) {
                str = fg6.M0(2131753885, null);
                str2 = " - ".concat(fg6.M0(2131753884, null));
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
        u19 u19Var = this.e;
        if (u19Var != null) {
            u19Var.setParentExpanded(f);
        }
        if (this.H != f) {
            this.H = f;
            a();
            invalidate();
        }
    }

    public void setTrailingView(u19 u19Var) {
        this.e = u19Var;
        u19Var.f = this;
        invalidate();
        u19Var.invalidate();
    }
}
