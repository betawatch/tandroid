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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class k91 extends View implements ab4 {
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
        paint.setColor(nwb.r1(0.13f, i));
        paint2.setColor(i);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(bm.M(1.33f));
        paint2.setStrokeCap(Paint.Cap.ROUND);
    }

    public final boolean a() {
        fm0 fm0Var = (fm0) this.b;
        if (fm0Var.t) {
            return (fm0Var.m == 1.0f || !fm0Var.p) && fm0Var.n && fm0Var.d.getAlpha() == 1.0f && getVisibility() == 0;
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
                kw1 kw1Var = (kw1) this.c;
                int backgroundSizeY = kw1Var.m1.getBackgroundSizeY();
                float x = getX();
                float l7 = kw1Var.l7(this);
                iw1 iw1Var = kw1Var.Da;
                if (iw1Var != null) {
                    iw1Var.c(x, l7, measuredWidth, backgroundSizeY);
                } else {
                    nwb.q(x, l7, measuredWidth, backgroundSizeY);
                }
                canvas.drawRoundRect(rectF, bm.M(18.0f), bm.M(18.0f), kw1Var.getThemedPaint("paintChatActionBackground"));
                iw1 iw1Var2 = kw1Var.Da;
                if (iw1Var2 == null ? nwb.d1() : iw1Var2.h()) {
                    canvas.drawRoundRect(rectF, bm.M(18.0f), bm.M(18.0f), kw1Var.getThemedPaint("paintChatActionBackgroundDarken"));
                }
                super.dispatchDraw(canvas);
                break;
            case 9:
                tc5 tc5Var = (tc5) this.c;
                float measuredWidth2 = tc5Var.e0.getMeasuredWidth();
                l63 l63Var = tc5Var.d0;
                float measuredWidth3 = (tc5Var.f0.getMeasuredWidth() * l63Var.g) + ((1.0f - l63Var.g) * measuredWidth2);
                canvas.save();
                pg0 pg0Var = (pg0) this.b;
                pg0Var.setBounds(0, 0, bm.M(50.0f) + ((int) measuredWidth3), getMeasuredHeight());
                pg0Var.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 11:
                super.dispatchDraw(canvas);
                ((ActionBarLayout) ((jq5) this.b)).o(canvas, 0);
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
        k91 k91Var;
        Bitmap[] bitmapArr;
        boolean z;
        View view;
        jq5 jq5Var;
        Canvas canvas2 = canvas;
        int i = 0;
        switch (this.a) {
            case 0:
                super.onDraw(canvas);
                int paddingLeft = getPaddingLeft();
                float width = ((getWidth() - paddingLeft) - getPaddingRight()) / 7.0f;
                while (i < 7) {
                    canvas2.drawText(((String[]) this.b)[i], (width / 2.0f) + (i * width) + paddingLeft, ((getMeasuredHeight() - bm.M(2.0f)) / 2.0f) + bm.M(5.0f), ((v91) this.c).f);
                    i++;
                }
                break;
            case 1:
                Paint paint = (Paint) this.b;
                rj1 rj1Var = (rj1) this.c;
                uc0 uc0Var = rj1Var.f;
                if (uc0Var != null && uc0Var.getImageReceiver().E()) {
                    paint.setAlpha((int) (rj1Var.s.getAlpha() * rj1Var.f.getImageReceiver().i1 * 85.0f));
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
                fm0 fm0Var = (fm0) this.b;
                Paint paint2 = fm0Var.x;
                iwb iwbVar = fm0Var.y;
                Paint paint3 = fm0Var.w;
                boolean z2 = fm0Var.b;
                View view2 = fm0Var.c;
                k91 k91Var2 = fm0Var.d;
                if (k91Var2 != null) {
                    if (k91Var2.getMeasuredHeight() != 0 || k91Var2.getMeasuredWidth() != 0) {
                        if (z2 && !fm0Var.t && !fm0Var.p) {
                            fm0Var.a();
                            fm0Var.l = false;
                        }
                        Bitmap[] bitmapArr2 = fm0Var.g;
                        if ((bitmapArr2 != null || fm0Var.o) && fm0Var.p) {
                            boolean z3 = fm0Var.n;
                            float f = fm0Var.m;
                            if (z3) {
                                if (f != 1.0f) {
                                    float f2 = f + 0.09f;
                                    fm0Var.m = f2;
                                    if (f2 > 1.0f) {
                                        fm0Var.m = 1.0f;
                                    }
                                    k91Var2.invalidate();
                                }
                            } else if (f != 0.0f) {
                                float f3 = f - 0.09f;
                                fm0Var.m = f3;
                                if (f3 < 0.0f) {
                                    fm0Var.m = 0.0f;
                                }
                                k91Var2.invalidate();
                            }
                        }
                        float f4 = fm0Var.p ? fm0Var.m : 1.0f;
                        if (bitmapArr2 != null || !fm0Var.o) {
                            if (f4 == 1.0f) {
                                canvas2.save();
                                z = z2;
                                view = view2;
                                k91Var = k91Var2;
                                bitmapArr = bitmapArr2;
                            } else {
                                k91Var = k91Var2;
                                bitmapArr = bitmapArr2;
                                z = z2;
                                view = view2;
                                canvas.saveLayerAlpha(0.0f, 0.0f, k91Var2.getMeasuredWidth(), k91Var2.getMeasuredHeight(), (int) (f4 * 255.0f), 31);
                                canvas2 = canvas;
                            }
                            if (bitmapArr != null) {
                                paint3.setAlpha((int) (f4 * 255.0f));
                                if (z) {
                                    canvas2.translate(0.0f, fm0Var.u);
                                }
                                canvas2.save();
                                canvas2.scale(k91Var.getMeasuredWidth() / bitmapArr[1].getWidth(), k91Var.getMeasuredHeight() / bitmapArr[1].getHeight());
                                canvas2.drawBitmap(bitmapArr[1], 0.0f, 0.0f, paint3);
                                canvas2.restore();
                                canvas2.save();
                                if (!z) {
                                    canvas2.translate(0.0f, fm0Var.u);
                                }
                                canvas2.scale(k91Var.getMeasuredWidth() / bitmapArr[0].getWidth(), fm0Var.s / bitmapArr[0].getHeight());
                                canvas2.drawBitmap(bitmapArr[0], 0.0f, 0.0f, paint3);
                                canvas2.restore();
                                fm0Var.t = true;
                                canvas2.drawColor(436207616);
                            }
                            canvas2.restore();
                            if (fm0Var.n && !fm0Var.k) {
                                if (fm0Var.g == null || fm0Var.l) {
                                    fm0Var.k = true;
                                    fm0Var.l = false;
                                    if (fm0Var.e == null) {
                                        fm0Var.e = new Bitmap[2];
                                        fm0Var.j = new Canvas[2];
                                    }
                                    int i2 = 0;
                                    while (i2 < 2) {
                                        if (fm0Var.e[i2] != null && k91Var.getMeasuredWidth() == fm0Var.r && k91Var.getMeasuredHeight() == fm0Var.q) {
                                            fm0Var.e[i2].eraseColor(0);
                                        } else {
                                            int measuredHeight = k91Var.getMeasuredHeight();
                                            int measuredWidth = k91Var.getMeasuredWidth();
                                            int M = bm.M(200.0f) + bm.m;
                                            fm0Var.s = M;
                                            if (i2 == 0) {
                                                measuredHeight = M;
                                            }
                                            try {
                                                fm0Var.e[i2] = Bitmap.createBitmap((int) (measuredWidth / 15.0f), (int) (measuredHeight / 15.0f), Bitmap.Config.ARGB_8888);
                                                fm0Var.j[i2] = new Canvas(fm0Var.e[i2]);
                                            } catch (Exception e) {
                                                mf4.g(e, true);
                                                bm.f3(new bz(fm0Var, (byte) 13));
                                                return;
                                            }
                                        }
                                        if (i2 == 1) {
                                            fm0Var.e[i2].eraseColor(nwb.w0(nwb.d6, iwbVar));
                                        }
                                        fm0Var.j[i2].save();
                                        fm0Var.j[i2].scale(0.06666667f, 0.06666667f, 0.0f, 0.0f);
                                        Drawable background = view.getBackground();
                                        if (background == null) {
                                            background = iwbVar instanceof iw1 ? ((iw1) iwbVar).m() : nwb.s0();
                                        }
                                        View view3 = view;
                                        view3.setTag(67108867, Integer.valueOf(i2));
                                        if (i2 == 0) {
                                            fm0Var.j[i2].translate(0.0f, -fm0Var.u);
                                            view3.draw(fm0Var.j[i2]);
                                        }
                                        if (background != null && i2 == 1) {
                                            Rect bounds = background.getBounds();
                                            background.setBounds(0, 0, view3.getMeasuredWidth(), view3.getMeasuredHeight());
                                            background.draw(fm0Var.j[i2]);
                                            background.setBounds(bounds);
                                            view3.draw(fm0Var.j[i2]);
                                        }
                                        view3.setTag(67108867, null);
                                        fm0Var.j[i2].restore();
                                        i2++;
                                        view = view3;
                                    }
                                    fm0Var.q = k91Var.getMeasuredHeight();
                                    fm0Var.r = k91Var.getMeasuredWidth();
                                    fm0Var.v.b = k91Var.getMeasuredWidth();
                                    fm0Var.v.c = k91Var.getMeasuredHeight();
                                    em0 em0Var = fm0Var.v;
                                    if (em0Var.b != 0 && em0Var.c != 0) {
                                        er3 er3Var = fm0Var.a;
                                        if (er3Var == null) {
                                            er3Var = new er3("blur_thread_" + fm0Var, true);
                                            fm0Var.a = er3Var;
                                        }
                                        er3Var.postRunnable(fm0Var.v);
                                        break;
                                    } else {
                                        fm0Var.k = false;
                                        break;
                                    }
                                }
                            }
                        } else {
                            paint2.setAlpha((int) (f4 * 50.0f));
                            canvas2.drawPaint(paint2);
                            break;
                        }
                    }
                }
                break;
            case 4:
                Paint paint4 = (Paint) this.b;
                eb2 eb2Var = (eb2) this.c;
                uc0 uc0Var2 = eb2Var.e;
                if (uc0Var2 != null && uc0Var2.getImageReceiver().E()) {
                    paint4.setAlpha((int) (eb2Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint4);
                    break;
                }
                break;
            case 5:
                Paint paint5 = (Paint) this.b;
                xp2 xp2Var = (xp2) this.c;
                lf0 lf0Var = xp2Var.x;
                if (lf0Var != null && lf0Var.getImageReceiver().E()) {
                    paint5.setColor(1426063360);
                    paint5.setAlpha((int) (xp2Var.x.getImageReceiver().i1 * 85.0f));
                    canvas.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), bm.M(20.0f), bm.M(20.0f), paint5);
                    break;
                }
                break;
            case 6:
                Paint paint6 = (Paint) this.b;
                iw2 iw2Var = (iw2) this.c;
                lf0 lf0Var2 = iw2Var.e;
                if (lf0Var2 != null && lf0Var2.getImageReceiver().E()) {
                    paint6.setAlpha((int) (iw2Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint6);
                    break;
                }
                break;
            case 7:
                canvas2.drawColor(855638016);
                th4 th4Var = (th4) this.c;
                FrameLayout frameLayout = th4Var.a;
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                float[] fArr = th4Var.E;
                nh4.a(frameLayout, frameLayout2, fArr);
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
                boolean z4 = fg5Var.F;
                float f5 = fg5Var.G;
                if (z4) {
                    if (f5 != 1.0f) {
                        float f6 = f5 + 0.064f;
                        fg5Var.G = f6;
                        if (f6 > 1.0f) {
                            fg5Var.G = 1.0f;
                        }
                        invalidate();
                    }
                } else if (f5 != 0.0f) {
                    float f7 = f5 - 0.064f;
                    fg5Var.G = f7;
                    if (f7 < 0.0f) {
                        fg5Var.G = 0.0f;
                    }
                    invalidate();
                }
                paint7.setColor(vo2.f(fg5Var.G, 1711607061, 1714752530));
                canvas2.drawCircle(getMeasuredWidth() / 2.0f, (getMeasuredHeight() / 2.0f) - bm.M(25.0f), (bm.M(5.0f) * fg5Var.G) + bm.M(35.0f), paint7);
                break;
            case 10:
                Paint paint8 = (Paint) this.b;
                ki5 ki5Var = (ki5) this.c;
                if (ki5Var.d != null && ki5Var.n.getVisibility() == 0 && ki5Var.d.getImageReceiver().E()) {
                    paint8.setAlpha((int) (ki5Var.n.getAlpha() * ki5Var.d.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint8);
                    break;
                }
                break;
            case 12:
                canvas2.drawColor(855638016);
                cb6 cb6Var = (cb6) this.c;
                FrameLayout frameLayout3 = cb6Var.n;
                FrameLayout frameLayout4 = (FrameLayout) this.b;
                float[] fArr2 = cb6Var.J;
                cb6.a(frameLayout3, frameLayout4, fArr2);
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
                    canvas2.translate(k10.c(((Bitmap) this.c).getWidth(), max, width2, 2.0f), k10.c(((Bitmap) this.c).getHeight(), max, height, 2.0f));
                    canvas2.scale(max, max);
                    canvas2.drawBitmap((Bitmap) this.c, 0.0f, 0.0f, (Paint) this.b);
                    canvas2.restore();
                    break;
                }
                break;
            case 14:
                Paint paint9 = (Paint) this.b;
                am6 am6Var = (am6) this.c;
                pj1 pj1Var = am6Var.r;
                uc0 uc0Var3 = am6Var.e;
                if (uc0Var3 != null && pj1Var.getVisibility() == 0) {
                    paint9.setAlpha((int) (pj1Var.getAlpha() * uc0Var3.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint9);
                    break;
                }
                break;
            case 15:
                qg6 qg6Var = (qg6) this.b;
                super.onDraw(canvas);
                gn gnVar = (gn) this.c;
                gnVar.a = this;
                gnVar.e(false, 0.0f);
                float f8 = gnVar.c;
                if (f8 != 0.0f) {
                    if (f8 != 1.0f) {
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight(), (int) (gnVar.c * 255.0f), 31);
                    } else {
                        canvas2.save();
                    }
                    RectF rectF = bm.P;
                    rectF.set(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight());
                    qg6Var.e(rectF);
                    qg6Var.j(24.0f);
                    qg6Var.g(vo2.o(-1, 20), vo2.o(-1, 50), vo2.o(-1, 50), vo2.o(-1, 70));
                    qg6Var.draw(canvas2);
                    invalidate();
                    canvas2.restore();
                    break;
                }
                break;
            case 16:
                Paint paint10 = (Paint) this.b;
                paint10.setStrokeWidth(bm.O(1.66f));
                canvas2.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, bm.M(10.0f), paint10);
                nn8 nn8Var = (nn8) this.c;
                nn8Var.setBounds(0, 0, bm.M(10.0f), bm.M(10.0f));
                canvas2.save();
                canvas2.translate((getWidth() - bm.M(10.0f)) / 2.0f, (getHeight() - bm.M(10.0f)) / 2.0f);
                nn8Var.draw(canvas2);
                canvas2.restore();
                break;
            case 17:
                if (!((m9a) this.c).R0) {
                    dispatchDraw(canvas);
                    break;
                } else {
                    canvas2.drawColor(nwb.w0(nwb.G8, (iwb) this.b));
                    break;
                }
            case 18:
                float width3 = getWidth() / 2.0f;
                float height2 = getHeight() / 2.0f;
                canvas2.drawCircle(width3, height2, bm.M(10.5f), (Paint) this.b);
                float M2 = width3 - bm.M(0.9f);
                float M3 = height2 - bm.M(0.9f);
                float M4 = bm.M(3.1f);
                Paint paint11 = (Paint) this.c;
                canvas2.drawCircle(M2, M3, M4, paint11);
                float f9 = M4 * 0.70710677f;
                canvas2.drawLine(M2 + f9 + bm.M(0.5f), M3 + f9 + bm.M(0.5f), width3 + bm.M(3.6f), height2 + bm.M(3.6f), paint11);
                break;
            case 19:
                dzb dzbVar = (dzb) this.c;
                int currentItem = dzbVar.l0.getCurrentItem();
                Paint paint12 = (Paint) this.b;
                int i3 = nwb.sf;
                paint12.setColor(dzbVar.d ? nwb.E0(i3) : dzbVar.getThemedColor(i3));
                while (i < 2) {
                    paint12.setAlpha(i == currentItem ? dv7.d4 : dv7.K1);
                    canvas2.drawCircle(bm.M((i * 15) + 3), bm.M(4.0f), bm.M(3.0f), paint12);
                    i++;
                }
                break;
            case 20:
                Paint paint13 = (Paint) this.b;
                paint13.setColor(nwb.x0(null, nwb.d6, false));
                int measuredHeight2 = getMeasuredHeight() - bm.M(3.0f);
                canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), measuredHeight2, paint13);
                jq5Var = ((e) ((fgc) this.c)).parentLayout;
                ((ActionBarLayout) jq5Var).o(canvas2, measuredHeight2);
                break;
            case 21:
                super.onDraw(canvas);
                int save = canvas2.save();
                canvas2.scale(getWidth() / 336.0f, getHeight() / 205.0f);
                qzc qzcVar = ((vzc) this.c).b;
                float[] fArr3 = (float[]) this.b;
                if (qzcVar != null) {
                    qzcVar.h(canvas2, fArr3);
                } else {
                    canvas2.drawColor(i1d.a(-16216082, fArr3));
                }
                canvas2.restoreToCount(save);
                break;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), TLObject.FLAG_30));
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
                fm0 fm0Var = (fm0) this.b;
                k91 k91Var = fm0Var.d;
                if (fm0Var.g != null && k91Var.getMeasuredHeight() != 0 && k91Var.getMeasuredWidth() != 0) {
                    fm0Var.a();
                    fm0Var.q = k91Var.getMeasuredHeight();
                    fm0Var.r = k91Var.getMeasuredWidth();
                    break;
                }
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 3:
                super.setAlpha(f);
                View view = ((kw1) this.c).fragmentView;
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
                View view = ((kw1) this.c).fragmentView;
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

    @Override // ab4
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        setVisibility(f > 0.0f ? 0 : 8);
        setAlpha(f);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 9:
                return ((pg0) this.b) == drawable || super.verifyDrawable(drawable);
            case 16:
                return drawable == ((nn8) this.c) || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override // ab4
    public final void D(float f, int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k91(Context context, jq5 jq5Var) {
        super(context);
        this.a = (byte) 11;
        this.c = new nn0(0, this, t63.h, 380L, true);
        this.b = jq5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k91(Activity activity) {
        super(activity);
        this.a = (byte) 16;
        Paint paint = new Paint(1);
        this.b = paint;
        nn8 nn8Var = new nn8(10);
        this.c = nn8Var;
        paint.setColor(-1);
        paint.setShadowLayer(1.0f, 0.0f, 0.0f, 419430400);
        paint.setStyle(Paint.Style.STROKE);
        nn8Var.setCallback(this);
        nn8Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k91(xp2 xp2Var, Context context) {
        super(context);
        this.a = (byte) 5;
        this.c = xp2Var;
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
    public k91(vzc vzcVar, Context context) {
        super(context);
        this.a = (byte) 21;
        this.c = vzcVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k91(fgc fgcVar, Context context) {
        super(context);
        this.a = (byte) 20;
        this.c = fgcVar;
        this.b = new Paint();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k91(dzb dzbVar, Context context) {
        super(context);
        this.a = (byte) 19;
        this.c = dzbVar;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k91(ie8 ie8Var, Context context) {
        super(context);
        this.a = (byte) 15;
        this.b = new qg6();
        this.c = new gn(250L, t63.f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k91(kw1 kw1Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.c = kw1Var;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k91(kw1 kw1Var, Context context, View view, iwb iwbVar) {
        super(context);
        this.a = (byte) 3;
        this.c = kw1Var;
        fm0 fm0Var = new fm0(view, this, iwbVar);
        this.b = fm0Var;
        fm0Var.p = false;
        fm0Var.n = true;
    }
}
