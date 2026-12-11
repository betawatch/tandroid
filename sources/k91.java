// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class k91 extends View implements za4 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k91(Context context, int i) {
        super(context);
        this.a = (byte) 18;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint.setColor(jwb.r1(0.13f, i));
        paint2.setColor(i);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(am.M(1.33f));
        paint2.setStrokeCap(Paint.Cap.ROUND);
    }

    public final boolean a() {
        gm0 gm0Var = (gm0) this.b;
        if (gm0Var.t) {
            return (gm0Var.m == 1.0f || !gm0Var.p) && gm0Var.n && gm0Var.d.getAlpha() == 1.0f && getVisibility() == 0;
        }
        return false;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                int measuredWidth = getMeasuredWidth();
                hw1 hw1Var = (hw1) this.c;
                int backgroundSizeY = hw1Var.m1.getBackgroundSizeY();
                float x = getX();
                float m7 = hw1Var.m7(this);
                fw1 fw1Var = hw1Var.Ha;
                if (fw1Var != null) {
                    fw1Var.c(x, m7, measuredWidth, backgroundSizeY);
                } else {
                    jwb.q(x, m7, measuredWidth, backgroundSizeY);
                }
                canvas.drawRoundRect(rectF, am.M(18.0f), am.M(18.0f), hw1Var.getThemedPaint("paintChatActionBackground"));
                fw1 fw1Var2 = hw1Var.Ha;
                if (fw1Var2 == null ? jwb.d1() : fw1Var2.h()) {
                    canvas.drawRoundRect(rectF, am.M(18.0f), am.M(18.0f), hw1Var.getThemedPaint("paintChatActionBackgroundDarken"));
                }
                super.dispatchDraw(canvas);
                break;
            case 9:
                tc5 tc5Var = (tc5) this.c;
                float measuredWidth2 = tc5Var.e0.getMeasuredWidth();
                j63 j63Var = tc5Var.d0;
                float measuredWidth3 = (tc5Var.f0.getMeasuredWidth() * j63Var.g) + ((1.0f - j63Var.g) * measuredWidth2);
                canvas.save();
                pg0 pg0Var = (pg0) this.b;
                pg0Var.setBounds(0, 0, am.M(50.0f) + ((int) measuredWidth3), getMeasuredHeight());
                pg0Var.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 11:
                super.dispatchDraw(canvas);
                ((ActionBarLayout) ((iq5) this.b)).n(canvas, ru7.d4, 0);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        switch (this.a) {
            case 9:
                super.drawableStateChanged();
                ((pg0) this.b).setState(getDrawableState());
                break;
            default:
                super.drawableStateChanged();
                break;
        }
    }

    @Override // android.view.View
    public final void jumpDrawablesToCurrentState() {
        switch (this.a) {
            case 9:
                super.jumpDrawablesToCurrentState();
                ((pg0) this.b).jumpToCurrentState();
                break;
            default:
                super.jumpDrawablesToCurrentState();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        View view;
        Bitmap[] bitmapArr;
        k91 k91Var;
        Canvas canvas2 = canvas;
        int i = 0;
        switch (this.a) {
            case 0:
                super.onDraw(canvas);
                int paddingLeft = getPaddingLeft();
                float width = ((getWidth() - paddingLeft) - getPaddingRight()) / 7.0f;
                while (i < 7) {
                    canvas2.drawText(((String[]) this.b)[i], (width / 2.0f) + (i * width) + paddingLeft, ((getMeasuredHeight() - am.M(2.0f)) / 2.0f) + am.M(5.0f), ((v91) this.c).f);
                    i++;
                }
                break;
            case 1:
                Paint paint = (Paint) this.b;
                pj1 pj1Var = (pj1) this.c;
                uc0 uc0Var = pj1Var.e;
                if (uc0Var != null && uc0Var.getImageReceiver().E()) {
                    paint.setAlpha((int) (pj1Var.r.getAlpha() * pj1Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                    break;
                }
                break;
            case 2:
            case 9:
            case 11:
            default:
                super.onDraw(canvas);
                break;
            case 3:
                gm0 gm0Var = (gm0) this.b;
                Paint paint2 = gm0Var.x;
                ewb ewbVar = gm0Var.y;
                Paint paint3 = gm0Var.w;
                boolean z = gm0Var.b;
                View view2 = gm0Var.c;
                k91 k91Var2 = gm0Var.d;
                if (k91Var2 != null) {
                    if (k91Var2.getMeasuredHeight() != 0 || k91Var2.getMeasuredWidth() != 0) {
                        if (z && !gm0Var.t && !gm0Var.p) {
                            gm0Var.a();
                            gm0Var.l = false;
                        }
                        Bitmap[] bitmapArr2 = gm0Var.g;
                        if ((bitmapArr2 != null || gm0Var.o) && gm0Var.p) {
                            boolean z2 = gm0Var.n;
                            f = 255.0f;
                            float f2 = gm0Var.m;
                            if (z2) {
                                if (f2 != 1.0f) {
                                    float f3 = f2 + 0.09f;
                                    gm0Var.m = f3;
                                    if (f3 > 1.0f) {
                                        gm0Var.m = 1.0f;
                                    }
                                    k91Var2.invalidate();
                                }
                            } else if (f2 != 0.0f) {
                                float f4 = f2 - 0.09f;
                                gm0Var.m = f4;
                                if (f4 < 0.0f) {
                                    gm0Var.m = 0.0f;
                                }
                                k91Var2.invalidate();
                            }
                        } else {
                            f = 255.0f;
                        }
                        float f5 = gm0Var.p ? gm0Var.m : 1.0f;
                        if (bitmapArr2 != null || !gm0Var.o) {
                            if (f5 == 1.0f) {
                                canvas2.save();
                                view = view2;
                                k91Var = k91Var2;
                                bitmapArr = bitmapArr2;
                            } else {
                                view = view2;
                                bitmapArr = bitmapArr2;
                                k91Var = k91Var2;
                                canvas.saveLayerAlpha(0.0f, 0.0f, k91Var2.getMeasuredWidth(), k91Var2.getMeasuredHeight(), (int) (f5 * f), 31);
                                canvas2 = canvas;
                            }
                            if (bitmapArr != null) {
                                paint3.setAlpha((int) (f5 * f));
                                if (z) {
                                    canvas2.translate(0.0f, gm0Var.u);
                                }
                                canvas2.save();
                                canvas2.scale(k91Var.getMeasuredWidth() / bitmapArr[1].getWidth(), k91Var.getMeasuredHeight() / bitmapArr[1].getHeight());
                                canvas2.drawBitmap(bitmapArr[1], 0.0f, 0.0f, paint3);
                                canvas2.restore();
                                canvas2.save();
                                if (!z) {
                                    canvas2.translate(0.0f, gm0Var.u);
                                }
                                canvas2.scale(k91Var.getMeasuredWidth() / bitmapArr[0].getWidth(), gm0Var.s / bitmapArr[0].getHeight());
                                canvas2.drawBitmap(bitmapArr[0], 0.0f, 0.0f, paint3);
                                canvas2.restore();
                                gm0Var.t = true;
                                canvas2.drawColor(436207616);
                            }
                            canvas2.restore();
                            if (gm0Var.n && !gm0Var.k) {
                                if (gm0Var.g == null || gm0Var.l) {
                                    gm0Var.k = true;
                                    gm0Var.l = false;
                                    if (gm0Var.e == null) {
                                        gm0Var.e = new Bitmap[2];
                                        gm0Var.j = new Canvas[2];
                                    }
                                    int i2 = 0;
                                    while (i2 < 2) {
                                        if (gm0Var.e[i2] != null && k91Var.getMeasuredWidth() == gm0Var.r && k91Var.getMeasuredHeight() == gm0Var.q) {
                                            gm0Var.e[i2].eraseColor(0);
                                        } else {
                                            int measuredHeight = k91Var.getMeasuredHeight();
                                            int measuredWidth = k91Var.getMeasuredWidth();
                                            int M = am.M(200.0f) + am.m;
                                            gm0Var.s = M;
                                            if (i2 == 0) {
                                                measuredHeight = M;
                                            }
                                            try {
                                                gm0Var.e[i2] = Bitmap.createBitmap((int) (measuredWidth / 15.0f), (int) (measuredHeight / 15.0f), Bitmap.Config.ARGB_8888);
                                                gm0Var.j[i2] = new Canvas(gm0Var.e[i2]);
                                            } catch (Exception e) {
                                                lf4.g(e, true);
                                                am.f3(new tz(gm0Var, (byte) 12));
                                                return;
                                            }
                                        }
                                        if (i2 == 1) {
                                            gm0Var.e[i2].eraseColor(jwb.w0(jwb.d6, ewbVar));
                                        }
                                        gm0Var.j[i2].save();
                                        gm0Var.j[i2].scale(0.06666667f, 0.06666667f, 0.0f, 0.0f);
                                        Drawable background = view.getBackground();
                                        if (background == null) {
                                            background = ewbVar instanceof fw1 ? ((fw1) ewbVar).m() : jwb.s0();
                                        }
                                        View view3 = view;
                                        view3.setTag(67108867, Integer.valueOf(i2));
                                        if (i2 == 0) {
                                            gm0Var.j[i2].translate(0.0f, -gm0Var.u);
                                            view3.draw(gm0Var.j[i2]);
                                        }
                                        if (background != null && i2 == 1) {
                                            Rect bounds = background.getBounds();
                                            background.setBounds(0, 0, view3.getMeasuredWidth(), view3.getMeasuredHeight());
                                            background.draw(gm0Var.j[i2]);
                                            background.setBounds(bounds);
                                            view3.draw(gm0Var.j[i2]);
                                        }
                                        view3.setTag(67108867, null);
                                        gm0Var.j[i2].restore();
                                        i2++;
                                        view = view3;
                                    }
                                    gm0Var.q = k91Var.getMeasuredHeight();
                                    gm0Var.r = k91Var.getMeasuredWidth();
                                    gm0Var.v.b = k91Var.getMeasuredWidth();
                                    gm0Var.v.c = k91Var.getMeasuredHeight();
                                    fm0 fm0Var = gm0Var.v;
                                    if (fm0Var.b != 0 && fm0Var.c != 0) {
                                        dr3 dr3Var = gm0Var.a;
                                        if (dr3Var == null) {
                                            dr3Var = new dr3("blur_thread_" + gm0Var, true);
                                            gm0Var.a = dr3Var;
                                        }
                                        dr3Var.postRunnable(gm0Var.v);
                                        break;
                                    } else {
                                        gm0Var.k = false;
                                        break;
                                    }
                                }
                            }
                        } else {
                            paint2.setAlpha((int) (f5 * 50.0f));
                            canvas2.drawPaint(paint2);
                            break;
                        }
                    }
                }
                break;
            case 4:
                Paint paint4 = (Paint) this.b;
                cb2 cb2Var = (cb2) this.c;
                uc0 uc0Var2 = cb2Var.e;
                if (uc0Var2 != null && uc0Var2.getImageReceiver().E()) {
                    paint4.setAlpha((int) (cb2Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint4);
                    break;
                }
                break;
            case 5:
                Paint paint5 = (Paint) this.b;
                wp2 wp2Var = (wp2) this.c;
                lf0 lf0Var = wp2Var.x;
                if (lf0Var != null && lf0Var.getImageReceiver().E()) {
                    paint5.setColor(1426063360);
                    paint5.setAlpha((int) (wp2Var.x.getImageReceiver().i1 * 85.0f));
                    canvas.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), am.M(20.0f), am.M(20.0f), paint5);
                    break;
                }
                break;
            case 6:
                Paint paint6 = (Paint) this.b;
                gw2 gw2Var = (gw2) this.c;
                lf0 lf0Var2 = gw2Var.e;
                if (lf0Var2 != null && lf0Var2.getImageReceiver().E()) {
                    paint6.setAlpha((int) (gw2Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint6);
                    break;
                }
                break;
            case 7:
                canvas2.drawColor(855638016);
                sh4 sh4Var = (sh4) this.c;
                FrameLayout frameLayout = sh4Var.a;
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                float[] fArr = sh4Var.E;
                mh4.a(frameLayout, frameLayout2, fArr);
                canvas2.save();
                float y = frameLayout.getY() + ((View) frameLayout.getParent()).getY();
                if (y < 1.0f) {
                    canvas2.clipRect(0.0f, (fArr[1] - y) + 1.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                canvas2.translate(fArr[0], fArr[1]);
                frameLayout.draw(canvas2);
                canvas2.restore();
                break;
            case 8:
                Paint paint7 = (Paint) this.b;
                fg5 fg5Var = (fg5) this.c;
                boolean z3 = fg5Var.F;
                float f6 = fg5Var.G;
                if (z3) {
                    if (f6 != 1.0f) {
                        float f7 = f6 + 0.064f;
                        fg5Var.G = f7;
                        if (f7 > 1.0f) {
                            fg5Var.G = 1.0f;
                        }
                        invalidate();
                    }
                } else if (f6 != 0.0f) {
                    float f8 = f6 - 0.064f;
                    fg5Var.G = f8;
                    if (f8 < 0.0f) {
                        fg5Var.G = 0.0f;
                    }
                    invalidate();
                }
                paint7.setColor(vo2.f(fg5Var.G, 1711607061, 1714752530));
                canvas2.drawCircle(getMeasuredWidth() / 2.0f, (getMeasuredHeight() / 2.0f) - am.M(25.0f), (am.M(5.0f) * fg5Var.G) + am.M(35.0f), paint7);
                break;
            case 10:
                Paint paint8 = (Paint) this.b;
                ji5 ji5Var = (ji5) this.c;
                if (ji5Var.d != null && ji5Var.n.getVisibility() == 0 && ji5Var.d.getImageReceiver().E()) {
                    paint8.setAlpha((int) (ji5Var.n.getAlpha() * ji5Var.d.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint8);
                    break;
                }
                break;
            case 12:
                canvas2.drawColor(855638016);
                bb6 bb6Var = (bb6) this.c;
                FrameLayout frameLayout3 = bb6Var.n;
                FrameLayout frameLayout4 = (FrameLayout) this.b;
                float[] fArr2 = bb6Var.J;
                bb6.a(frameLayout3, frameLayout4, fArr2);
                canvas2.save();
                float y2 = frameLayout3.getY() + ((View) frameLayout3.getParent()).getY();
                if (y2 < 1.0f) {
                    canvas2.clipRect(0.0f, (fArr2[1] - y2) + 1.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                canvas2.translate(fArr2[0], fArr2[1]);
                frameLayout3.draw(canvas2);
                canvas2.restore();
                break;
            case 13:
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null && !bitmap.isRecycled()) {
                    float width2 = getWidth();
                    float height = getHeight();
                    float max = Math.max(width2 / ((Bitmap) this.c).getWidth(), height / ((Bitmap) this.c).getHeight());
                    canvas2.save();
                    canvas2.translate(j10.c(((Bitmap) this.c).getWidth(), max, width2, 2.0f), j10.c(((Bitmap) this.c).getHeight(), max, height, 2.0f));
                    canvas2.scale(max, max);
                    canvas2.drawBitmap((Bitmap) this.c, 0.0f, 0.0f, (Paint) this.b);
                    canvas2.restore();
                    break;
                }
                break;
            case 14:
                Paint paint9 = (Paint) this.b;
                zl6 zl6Var = (zl6) this.c;
                mj1 mj1Var = zl6Var.r;
                uc0 uc0Var3 = zl6Var.e;
                if (uc0Var3 != null && mj1Var.getVisibility() == 0) {
                    paint9.setAlpha((int) (mj1Var.getAlpha() * uc0Var3.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint9);
                    break;
                }
                break;
            case 15:
                pg6 pg6Var = (pg6) this.b;
                super.onDraw(canvas);
                fn fnVar = (fn) this.c;
                fnVar.a = this;
                fnVar.e(false, 0.0f);
                float f9 = fnVar.c;
                if (f9 != 0.0f) {
                    if (f9 != 1.0f) {
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight(), (int) (fnVar.c * 255.0f), 31);
                    } else {
                        canvas2.save();
                    }
                    RectF rectF = am.P;
                    rectF.set(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight());
                    pg6Var.e(rectF);
                    pg6Var.j(24.0f);
                    pg6Var.g(vo2.o(-1, 20), vo2.o(-1, 50), vo2.o(-1, 50), vo2.o(-1, 70));
                    pg6Var.draw(canvas2);
                    invalidate();
                    canvas2.restore();
                    break;
                }
                break;
            case 16:
                Paint paint10 = (Paint) this.b;
                paint10.setStrokeWidth(am.O(1.66f));
                canvas2.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, am.M(10.0f), paint10);
                dn8 dn8Var = (dn8) this.c;
                dn8Var.setBounds(0, 0, am.M(10.0f), am.M(10.0f));
                canvas2.save();
                canvas2.translate((getWidth() - am.M(10.0f)) / 2.0f, (getHeight() - am.M(10.0f)) / 2.0f);
                dn8Var.draw(canvas2);
                canvas2.restore();
                break;
            case 17:
                if (!((e9a) this.c).R0) {
                    dispatchDraw(canvas);
                    break;
                } else {
                    canvas2.drawColor(jwb.w0(jwb.G8, (ewb) this.b));
                    break;
                }
            case 18:
                float width3 = getWidth() / 2.0f;
                float height2 = getHeight() / 2.0f;
                canvas2.drawCircle(width3, height2, am.M(10.5f), (Paint) this.b);
                float M2 = width3 - am.M(0.9f);
                float M3 = height2 - am.M(0.9f);
                float M4 = am.M(3.1f);
                Paint paint11 = (Paint) this.c;
                canvas2.drawCircle(M2, M3, M4, paint11);
                float f10 = M4 * 0.70710677f;
                canvas2.drawLine(M2 + f10 + am.M(0.5f), M3 + f10 + am.M(0.5f), width3 + am.M(3.6f), height2 + am.M(3.6f), paint11);
                break;
            case 19:
                zyb zybVar = (zyb) this.c;
                int currentItem = zybVar.l0.getCurrentItem();
                Paint paint12 = (Paint) this.b;
                int i3 = jwb.sf;
                paint12.setColor(zybVar.d ? jwb.E0(i3) : zybVar.getThemedColor(i3));
                while (i < 2) {
                    paint12.setAlpha(i == currentItem ? ru7.d4 : ru7.K1);
                    canvas2.drawCircle(am.M((i * 15) + 3), am.M(4.0f), am.M(3.0f), paint12);
                    i++;
                }
                break;
            case 20:
                super.onDraw(canvas);
                int save = canvas2.save();
                canvas2.scale(getWidth() / 336.0f, getHeight() / 205.0f);
                jzc jzcVar = ((nzc) this.c).b;
                float[] fArr3 = (float[]) this.b;
                if (jzcVar != null) {
                    jzcVar.h(canvas2, fArr3);
                } else {
                    canvas2.drawColor(z0d.a(-16216082, fArr3));
                }
                canvas2.restoreToCount(save);
                break;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(am.M(56.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(56.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 3:
                super.onSizeChanged(i, i2, i3, i4);
                gm0 gm0Var = (gm0) this.b;
                k91 k91Var = gm0Var.d;
                if (gm0Var.g != null && k91Var.getMeasuredHeight() != 0 && k91Var.getMeasuredWidth() != 0) {
                    gm0Var.a();
                    gm0Var.q = k91Var.getMeasuredHeight();
                    gm0Var.r = k91Var.getMeasuredWidth();
                    break;
                }
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // za4
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        setVisibility(f > 0.0f ? 0 : 8);
        setAlpha(f);
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 3:
                super.setAlpha(f);
                View view = ((hw1) this.c).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 8:
                super.setAlpha(f);
                ((fg5) this.c).d.setAlpha(f);
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setScaleX(float f) {
        switch (this.a) {
            case 8:
                super.setScaleX(f);
                ((fg5) this.c).d.setScaleX(f);
                break;
            default:
                super.setScaleX(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setScaleY(float f) {
        switch (this.a) {
            case 8:
                super.setScaleY(f);
                ((fg5) this.c).d.setScaleY(f);
                break;
            default:
                super.setScaleY(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 8:
                super.setTranslationY(f);
                ((fg5) this.c).d.setTranslationY(f);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 3:
                super.setVisibility(i);
                View view = ((hw1) this.c).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 9:
                return ((pg0) this.b) == drawable || super.verifyDrawable(drawable);
            case 16:
                return drawable == ((dn8) this.c) || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override // za4
    public final void I(float f, int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k91(Context context, iq5 iq5Var) {
        super(context);
        this.a = (byte) 11;
        this.c = new on0(0, this, r63.h, 380L, true);
        this.b = iq5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k91(Activity activity) {
        super(activity);
        this.a = (byte) 16;
        Paint paint = new Paint(1);
        this.b = paint;
        dn8 dn8Var = new dn8(10);
        this.c = dn8Var;
        paint.setColor(-1);
        paint.setShadowLayer(1.0f, 0.0f, 0.0f, 419430400);
        paint.setStyle(Paint.Style.STROKE);
        dn8Var.setCallback(this);
        dn8Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k91(wp2 wp2Var, Context context) {
        super(context);
        this.a = (byte) 5;
        this.c = wp2Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k91(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k91(fg5 fg5Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = fg5Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k91(Context context) {
        super(context);
        this.a = (byte) 13;
        this.b = new Paint(2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k91(nzc nzcVar, Context context) {
        super(context);
        this.a = (byte) 20;
        this.c = nzcVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k91(zyb zybVar, Context context) {
        super(context);
        this.a = (byte) 19;
        this.c = zybVar;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k91(zd8 zd8Var, Context context) {
        super(context);
        this.a = (byte) 15;
        this.b = new pg6();
        this.c = new fn(250L, r63.f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k91(hw1 hw1Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.c = hw1Var;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k91(hw1 hw1Var, Context context, View view, ewb ewbVar) {
        super(context);
        this.a = (byte) 3;
        this.c = hw1Var;
        gm0 gm0Var = new gm0(view, this, ewbVar);
        this.b = gm0Var;
        gm0Var.p = false;
        gm0Var.n = true;
    }
}
