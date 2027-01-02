// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.os.Trace;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bd extends View {
    public final /* synthetic */ byte a;
    public final Object b;
    public Object c;
    public Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd(Activity activity, byte b) {
        super(activity);
        this.a = b;
        switch (b) {
            case 12:
                super(activity);
                Paint paint = new Paint(1);
                this.b = paint;
                paint.setColor(-14538189);
                be0 be0Var = new be0(this, false);
                this.c = be0Var;
                be0Var.p = pm.M(100.0f);
                be0Var.o = pm.M(30.0f);
                be0Var.x = false;
                be0Var.s = pm.M(24.0f);
                be0Var.h(pm.M(18.0f));
                be0Var.t = 0.58f;
                break;
            default:
                this.b = new wn0(320L, this, q33.h);
                this.c = activity.getResources().getDrawable(R.drawable.outline_poll_emoji_24).mutate();
                this.d = activity.getResources().getDrawable(R.drawable.input_keyboard).mutate();
                break;
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        a aVar;
        int textColor;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                RectF rectF = (RectF) this.c;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                d8a d8aVar = (d8a) obj;
                eve.H1(this, ((ku1) this.d).q1, d8aVar);
                canvas.drawRoundRect(rectF, pm.M(18.0f), pm.M(18.0f), d8aVar.b(1.0f, 1));
                super.dispatchDraw(canvas);
                break;
            case 6:
                int[] iArr = (int[]) obj;
                wb wbVar = (wb) this.c;
                ib5 ib5Var = (ib5) this.d;
                Matrix matrix = ib5Var.f;
                if (ib5Var.h <= 0.0f || ib5Var.d == null) {
                    canvas2 = canvas;
                } else {
                    matrix.reset();
                    float width = getWidth() / ib5Var.c.getWidth();
                    matrix.postScale(width, width);
                    ib5Var.e.setLocalMatrix(matrix);
                    ib5Var.d.setAlpha((int) (ib5Var.h * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), ib5Var.d);
                }
                if (!wbVar.isAttachedToWindow() || wbVar.getAlpha() <= 0.5f) {
                    ib5Var.dismiss();
                } else {
                    wbVar.getLocationInWindow(iArr);
                }
                canvas2.save();
                canvas2.translate(iArr[0] - ((1.0f - wbVar.getScaleX()) * wbVar.getMeasuredWidth()), iArr[1] - ((1.0f - wbVar.getScaleY()) * wbVar.getMeasuredHeight()));
                if (((jb5) wbVar.b).a(canvas2, wbVar.getMeasuredWidth(), ib5Var.h)) {
                    invalidate();
                }
                canvas2.restore();
                break;
            case 7:
                super.dispatchDraw(canvas);
                int M = pm.M(48.0f);
                qe5 qe5Var = (qe5) this.d;
                int i = M + ((int) qe5Var.b.f);
                Paint paint = (Paint) obj;
                paint.setColor(qe5Var.getThemedColor(eve.m8));
                RectF rectF2 = (RectF) this.c;
                float measuredWidth = getMeasuredWidth();
                aVar = ((e) qe5Var).actionBar;
                rectF2.set(0.0f, 0.0f, measuredWidth, aVar.getMeasuredHeight() + i);
                qe5Var.v0(canvas, rectF2, paint);
                break;
            case 10:
                x7f x7fVar = (x7f) this.d;
                wo woVar = x7fVar.e;
                float i2 = woVar.i();
                if (i2 > 0.0f) {
                    float V1 = pm.V1(0.6f, 1.0f, i2);
                    float max = Math.max(pm.M(16.66f), woVar.c() + pm.M(10.0f));
                    RectF rectF3 = pm.P;
                    rectF3.set(0.0f, 0.0f, max, getHeight());
                    canvas.save();
                    canvas.scale(V1, V1, rectF3.centerX(), rectF3.centerY());
                    float M2 = pm.M(8.33f);
                    float M3 = pm.M(8.33f);
                    go goVar = (go) obj;
                    goVar.setColor(goVar.b.a(eve.u0(x7fVar.M, goVar.a), false));
                    textColor = x7fVar.getTextColor();
                    goVar.setColor(im2.f(x7fVar.J, goVar.getColor(), textColor));
                    goVar.setAlpha((int) (goVar.getAlpha() * i2));
                    canvas.drawRoundRect(rectF3, M2, M3, goVar);
                    woVar.p(rectF3);
                    woVar.C = (int) (i2 * 255.0f);
                    woVar.u(eve.u0(eve.Q8, (ave) this.c));
                    woVar.draw(canvas);
                    canvas.restore();
                }
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 9:
                super.onAttachedToWindow();
                ((ImageReceiver) this.c).H();
                break;
            case 10:
            case 12:
            default:
                super.onAttachedToWindow();
                break;
            case 11:
                super.onAttachedToWindow();
                ViewTreeObserver viewTreeObserver = getViewTreeObserver();
                this.d = viewTreeObserver;
                viewTreeObserver.addOnDrawListener((cs4) this.c);
                break;
            case 13:
                super.onAttachedToWindow();
                if (((h09) this.c) != null) {
                    postDelayed((fpf) this.d, 200L);
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 9:
                super.onDetachedFromWindow();
                ((ImageReceiver) this.c).J();
                break;
            case 10:
            case 12:
            default:
                super.onDetachedFromWindow();
                break;
            case 11:
                super.onDetachedFromWindow();
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.d;
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    ((ViewTreeObserver) this.d).removeOnDrawListener((cs4) this.c);
                }
                this.d = null;
                break;
            case 13:
                super.onDetachedFromWindow();
                fpf fpfVar = (fpf) this.d;
                removeCallbacks(fpfVar);
                fpfVar.run();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                RectF rectF = (RectF) this.c;
                Paint paint = (Paint) obj;
                paint.setColor(eve.q1((((((float) Math.sin(SystemClock.elapsedRealtime() / 220.0d)) * 0.5f) + 0.5f) * 0.05f) + 0.06f, eve.u0(eve.y8, ((dd) this.d).d)));
                float width = md6.a0 ? getWidth() - pm.M(16.0f) : pm.M(16.0f);
                float f2 = md6.a0 ? -1.0f : 1.0f;
                rectF.set(Math.min(width, (pm.M(110.0f) * f2) + width), pm.M(11.0f), Math.max(width, (pm.M(110.0f) * f2) + width), pm.M(23.0f));
                canvas.drawRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), paint);
                rectF.set(Math.min(width, (pm.M(170.0f) * f2) + width), pm.M(32.0f), Math.max(width, (f2 * pm.M(170.0f)) + width), pm.M(42.0f));
                canvas.drawRoundRect(rectF, pm.M(5.0f), pm.M(5.0f), paint);
                invalidate();
                return;
            case 1:
                nw nwVar = (nw) this.d;
                if (nwVar.c != null) {
                    canvas.save();
                    l.s((ik5) obj, canvas, nwVar, 0);
                    nwVar.c.d(canvas, this);
                    canvas.restore();
                    nwVar.c.s = (int) getX();
                    nwVar.c.w = (int) getY();
                    return;
                }
                return;
            case 2:
            case 6:
            case 7:
            case 10:
            default:
                super.onDraw(canvas);
                return;
            case 3:
                int[] iArr = (int[]) this.c;
                int[] iArr2 = (int[]) obj;
                org.telegram.ui.Components.l lVar = (org.telegram.ui.Components.l) this.d;
                if (lVar.P == null || lVar.getVisibility() != 0) {
                    return;
                }
                lVar.getLocationInWindow(iArr2);
                getLocationInWindow(iArr);
                lVar.P.d(canvas, iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                return;
            case 4:
                int width2 = getWidth();
                float M = pm.M(10.0f);
                float M2 = (width2 - M) - pm.M(10.0f);
                float height = getHeight() - pm.M(8.0f);
                jm4 jm4Var = (jm4) this.d;
                float f3 = jm4Var.N;
                if (f3 != 0.0f) {
                    f = M;
                    canvas.drawLine(f, height, (f3 * M2) + M, height, (Paint) this.c);
                } else {
                    f = M;
                }
                canvas.drawLine(f, height, (M2 * jm4Var.M) + f, height, (Paint) obj);
                return;
            case 5:
                RectF rectF2 = (RectF) this.c;
                Paint paint2 = (Paint) obj;
                if (((qwc) this.d) != null) {
                    if (paint2.getShader() == null && getWidth() > 0) {
                        qwc qwcVar = (qwc) this.d;
                        paint2.setShader(new RadialGradient(getWidth() / 2.0f, getHeight() / 2.0f, getWidth() * 0.7f, new int[]{qwcVar.center_color | (-16777216), qwcVar.edge_color | (-16777216)}, (float[]) null, Shader.TileMode.CLAMP));
                    }
                    rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                    canvas.drawRoundRect(rectF2, pm.M(6.0f), pm.M(6.0f), paint2);
                    return;
                }
                return;
            case 8:
                super.onDraw(canvas);
                float f4 = ((wn0) obj).e;
                sr3.b(canvas, (Drawable) this.c, 1.0f - f4);
                sr3.b(canvas, (Drawable) this.d, f4);
                return;
            case 9:
                int width3 = (getWidth() / 2) - (pm.M(156.0f) / 2);
                int height2 = (getHeight() / 2) - pm.M(30.0f);
                qsa qsaVar = (qsa) obj;
                qsaVar.setBounds(width3, height2, pm.M(60.0f) + width3, pm.M(60.0f) + height2);
                qsaVar.draw(canvas);
                canvas.save();
                canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
                ((Drawable) this.d).draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = (ImageReceiver) this.c;
                imageReceiver.g0(pm.M(96.0f) + width3, height2, pm.M(60.0f), pm.M(60.0f));
                imageReceiver.g(canvas);
                return;
            case 11:
                Trace.beginSection("OnPostDraw");
                try {
                    Iterator it = ((l99) obj).iterator();
                    while (it.hasNext()) {
                        ((f15) it.next()).b();
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 12:
                be0 be0Var = (be0) this.c;
                if (((tre) this.d) != null) {
                    float c = be0Var.c() + pm.M(4.0f) + pm.M(7.0f) + ((tre) this.d).c + pm.M(13.0f);
                    float M3 = pm.M(30.0f);
                    RectF rectF3 = pm.P;
                    rectF3.set((getWidth() - c) / 2.0f, 0.0f, (getWidth() + c) / 2.0f, getHeight());
                    float f5 = M3 / 2.0f;
                    canvas.drawRoundRect(rectF3, f5, f5, (Paint) obj);
                    canvas.save();
                    canvas.translate(rectF3.left + pm.M(4.0f), 0.0f);
                    be0Var.g(canvas);
                    canvas.translate(be0Var.A + pm.M(7.0f), 0.0f);
                    ((tre) this.d).c(0.0f, f5, 1.0f, -1, canvas);
                    canvas.restore();
                    return;
                }
                return;
            case 13:
                i09 i09Var = (i09) obj;
                i09Var.e(canvas, 0.0f, 0.0f, getWidth());
                if (i09Var.o < 1.0f || i09Var.l > 0) {
                    invalidate();
                    return;
                }
                return;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        bd bdVar;
        int i3;
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        switch (this.a) {
            case 1:
                hy hyVar = (hy) this.c;
                ik5 ik5Var = (ik5) this.b;
                nw nwVar = (nw) this.d;
                dkc dkcVar = nwVar.f;
                int i4 = 1;
                if (dkcVar != null) {
                    if (nwVar.h == null) {
                        qrc qrcVar = dkcVar.text;
                        int M = pm.M(5000.0f);
                        HashSet hashSet = l.g1;
                        CharSequence z = l.z(ik5Var, hyVar.I, this, qrcVar, qrcVar, dkcVar, M);
                        bdVar = this;
                        nwVar.h = z;
                        dkc dkcVar2 = nwVar.f;
                        boolean z2 = dkcVar2.diff;
                        String str = dkcVar2.language;
                        if (z2) {
                            nwVar.h = nwVar.a(z, str);
                        } else if (!TextUtils.isEmpty(str)) {
                            nwVar.h = xj2.b(nwVar.h, nwVar.f.language);
                        }
                    } else {
                        bdVar = this;
                    }
                    gx m = l.m(ik5Var, bdVar, nwVar.h, null, pm.M(5000.0f), 0, nwVar.f, hyVar);
                    nwVar.c = m;
                    if (m != null) {
                        i3 = m.d.getHeight();
                        int lineCount = nwVar.c.d.getLineCount();
                        int i5 = 1;
                        for (int i6 = 0; i6 < lineCount; i6++) {
                            i5 = Math.max((int) Math.ceil(nwVar.c.d.getLineWidth(i6)), i5);
                        }
                        if (nwVar.f.diff && (staticLayout2 = nwVar.c.d) != null) {
                            i5 = Math.max((int) Math.ceil(staticLayout2.getPaint().measureText("m") * nwVar.f.diffColumns), i5);
                        }
                        nwVar.r = 0;
                        if (nwVar.f.continuesNext && (staticLayout = nwVar.c.d) != null && staticLayout.getLineCount() > 1) {
                            StaticLayout staticLayout3 = nwVar.c.d;
                            int lineCount2 = staticLayout3.getLineCount() - 1;
                            int max = Math.max(0, (staticLayout3.getLineBottom(0) - staticLayout3.getLineTop(0)) - (staticLayout3.getLineBottom(lineCount2) - staticLayout3.getLineTop(lineCount2)));
                            nwVar.r = max;
                            i3 = max + i3;
                        }
                        i4 = i5;
                    } else {
                        i3 = 0;
                    }
                } else {
                    bdVar = this;
                    i3 = 1;
                }
                bdVar.setMeasuredDimension(pm.M(32.0f) + i4, i3);
                break;
            case 9:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(100.0f), TLObject.FLAG_30));
                break;
            case 10:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(pm.M(16.66f), ((x7f) this.d).e.d + pm.M(10.0f)), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(16.66f), TLObject.FLAG_30));
                break;
            case 12:
                setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(30.0f));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 8:
                super.onSizeChanged(i, i2, i3, i4);
                float f = i / 2.0f;
                float f2 = i2 / 2.0f;
                sr3.d((Drawable) this.c, f, f2, 17);
                sr3.d((Drawable) this.d, f, f2, 17);
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                ik5 ik5Var = (ik5) this.b;
                hy hyVar = (hy) this.c;
                nw nwVar = (nw) this.d;
                return l.i(ik5Var, hyVar, motionEvent, nwVar, nwVar.c, 0, 0) || super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 10:
                return ((x7f) this.d).e == drawable || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd(dd ddVar, Context context) {
        super(context);
        this.a = (byte) 0;
        this.d = ddVar;
        this.b = new Paint(1);
        this.c = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd(qe5 qe5Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.d = qe5Var;
        this.c = new RectF();
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 11:
                super(context);
                this.b = new l99(0, false);
                this.c = new cs4(this, (byte) 1);
                break;
            default:
                this.b = new Paint(1);
                this.c = new RectF();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd(jm4 jm4Var, Activity activity) {
        super(activity);
        this.a = (byte) 4;
        this.d = jm4Var;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(pm.M(2.0f));
        paint2.setColor(paint.getColor());
        paint2.setAlpha((int) (paint.getAlpha() * 0.3f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(pm.M(2.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd(x7f x7fVar, Context context, ave aveVar) {
        super(context);
        this.a = (byte) 10;
        this.d = x7fVar;
        this.c = aveVar;
        this.b = new go(this, aveVar);
        x7fVar.e.setCallback(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd(org.telegram.ui.Components.l lVar, Context context) {
        super(context);
        this.a = (byte) 3;
        this.d = lVar;
        this.b = new int[2];
        this.c = new int[2];
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd(Context context, h09 h09Var) {
        super(context);
        this.a = (byte) 13;
        i09 i09Var = new i09();
        this.b = i09Var;
        this.d = new fpf(this, (byte) 19);
        if (i09Var.y != -16777216 || i09Var.z == null) {
            i09Var.y = -16777216;
            i09Var.z = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
        }
        this.c = h09Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd(ku1 ku1Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.d = ku1Var;
        this.c = new RectF();
        this.b = new d8a(ku1Var.Na);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd(Context context, cwc cwcVar, TLObject tLObject) {
        super(context);
        this.a = (byte) 9;
        qsa qsaVar = new qsa(this, cwcVar, 60, 0.27f);
        this.b = qsaVar;
        qsaVar.O = (byte) 3;
        md0 md0Var = new md0((ave) null);
        md0Var.n(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.o0(pm.M(30.0f));
        imageReceiver.S(tLObject, md0Var, null);
        Drawable mutate = context.getDrawable(R.drawable.chats_undo).mutate();
        this.d = mutate;
        fwe.x(this, mutate, eve.t6, null, PorterDuff.Mode.MULTIPLY);
        mutate.setBounds(pm.M(-12.0f), pm.M(-12.0f), pm.M(12.0f), pm.M(12.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd(ib5 ib5Var, LaunchActivity launchActivity, wb wbVar) {
        super(launchActivity);
        this.a = (byte) 6;
        this.d = ib5Var;
        this.c = wbVar;
        this.b = new int[2];
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd(nw nwVar, Activity activity, ik5 ik5Var, hy hyVar) {
        super(activity);
        this.a = (byte) 1;
        this.d = nwVar;
        this.b = ik5Var;
        this.c = hyVar;
    }
}
