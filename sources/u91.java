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
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class u91 extends View implements lc4 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u91(kk6 kk6Var, Context context) {
        super(context);
        this.a = (byte) 13;
        this.b = getContext().getResources().getDrawable(R.drawable.map_pin_photo).mutate();
        sd0 sd0Var = new sd0((ule) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        sd0Var.p(kk6Var.getUserConfig().f());
        imageReceiver.S(kk6Var.getUserConfig().f(), sd0Var, null);
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        setVisibility(f > 0.0f ? 0 : 8);
        setAlpha(f);
    }

    public final boolean a() {
        xm0 xm0Var = (xm0) this.b;
        if (xm0Var.t) {
            return (xm0Var.m == 1.0f || !xm0Var.p) && xm0Var.n && xm0Var.d.getAlpha() == 1.0f && getVisibility() == 0;
        }
        return false;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                ye5 ye5Var = (ye5) this.c;
                float measuredWidth = ye5Var.h0.getMeasuredWidth();
                a63 a63Var = ye5Var.g0;
                float measuredWidth2 = (ye5Var.i0.getMeasuredWidth() * a63Var.g) + ((1.0f - a63Var.g) * measuredWidth);
                canvas.save();
                qw9 qw9Var = (qw9) this.b;
                qw9Var.setBounds(0, 0, nm.M(50.0f) + ((int) measuredWidth2), getMeasuredHeight());
                qw9Var.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 10:
                super.dispatchDraw(canvas);
                ((ActionBarLayout) ((lr5) this.b)).o(canvas, ex7.d4, 0);
                break;
            case 13:
                Drawable drawable = (Drawable) this.b;
                drawable.setBounds(0, 0, nm.M(62.0f), nm.M(85.0f));
                drawable.draw(canvas);
                ImageReceiver imageReceiver = (ImageReceiver) this.c;
                imageReceiver.o0(nm.M(62.0f));
                imageReceiver.g0(nm.M(6.0f), nm.M(6.0f), nm.M(50.0f), nm.M(50.0f));
                imageReceiver.g(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        switch (this.a) {
            case 8:
                super.drawableStateChanged();
                ((qw9) this.b).setState(getDrawableState());
                break;
            default:
                super.drawableStateChanged();
                break;
        }
    }

    @Override // android.view.View
    public final void jumpDrawablesToCurrentState() {
        switch (this.a) {
            case 8:
                super.jumpDrawablesToCurrentState();
                ((qw9) this.b).jumpToCurrentState();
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
        u91 u91Var;
        Canvas canvas2 = canvas;
        int i = 0;
        switch (this.a) {
            case 0:
                super.onDraw(canvas);
                int paddingLeft = getPaddingLeft();
                float width = ((getWidth() - paddingLeft) - getPaddingRight()) / 7.0f;
                while (i < 7) {
                    canvas2.drawText(((String[]) this.b)[i], (width / 2.0f) + (i * width) + paddingLeft, ((getMeasuredHeight() - nm.M(2.0f)) / 2.0f) + nm.M(5.0f), ((ea1) this.c).f);
                    i++;
                }
                break;
            case 1:
                Paint paint = (Paint) this.b;
                vj1 vj1Var = (vj1) this.c;
                od0 od0Var = vj1Var.e;
                if (od0Var != null && od0Var.getImageReceiver().D()) {
                    paint.setAlpha((int) (vj1Var.r.getAlpha() * vj1Var.e.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                    break;
                }
                break;
            case 2:
                xm0 xm0Var = (xm0) this.b;
                Paint paint2 = xm0Var.x;
                ule uleVar = xm0Var.y;
                Paint paint3 = xm0Var.w;
                boolean z = xm0Var.b;
                View view2 = xm0Var.c;
                u91 u91Var2 = xm0Var.d;
                if (u91Var2 != null) {
                    if (u91Var2.getMeasuredHeight() != 0 || u91Var2.getMeasuredWidth() != 0) {
                        if (z && !xm0Var.t && !xm0Var.p) {
                            xm0Var.a();
                            xm0Var.l = false;
                        }
                        Bitmap[] bitmapArr2 = xm0Var.g;
                        if ((bitmapArr2 != null || xm0Var.o) && xm0Var.p) {
                            boolean z2 = xm0Var.n;
                            f = 255.0f;
                            float f2 = xm0Var.m;
                            if (z2) {
                                if (f2 != 1.0f) {
                                    float f3 = f2 + 0.09f;
                                    xm0Var.m = f3;
                                    if (f3 > 1.0f) {
                                        xm0Var.m = 1.0f;
                                    }
                                    u91Var2.invalidate();
                                }
                            } else if (f2 != 0.0f) {
                                float f4 = f2 - 0.09f;
                                xm0Var.m = f4;
                                if (f4 < 0.0f) {
                                    xm0Var.m = 0.0f;
                                }
                                u91Var2.invalidate();
                            }
                        } else {
                            f = 255.0f;
                        }
                        float f5 = xm0Var.p ? xm0Var.m : 1.0f;
                        if (bitmapArr2 != null || !xm0Var.o) {
                            if (f5 == 1.0f) {
                                canvas2.save();
                                view = view2;
                                u91Var = u91Var2;
                                bitmapArr = bitmapArr2;
                            } else {
                                view = view2;
                                bitmapArr = bitmapArr2;
                                u91Var = u91Var2;
                                canvas.saveLayerAlpha(0.0f, 0.0f, u91Var2.getMeasuredWidth(), u91Var2.getMeasuredHeight(), (int) (f5 * f), 31);
                                canvas2 = canvas;
                            }
                            if (bitmapArr != null) {
                                paint3.setAlpha((int) (f5 * f));
                                if (z) {
                                    canvas2.translate(0.0f, xm0Var.u);
                                }
                                canvas2.save();
                                canvas2.scale(u91Var.getMeasuredWidth() / bitmapArr[1].getWidth(), u91Var.getMeasuredHeight() / bitmapArr[1].getHeight());
                                canvas2.drawBitmap(bitmapArr[1], 0.0f, 0.0f, paint3);
                                canvas2.restore();
                                canvas2.save();
                                if (!z) {
                                    canvas2.translate(0.0f, xm0Var.u);
                                }
                                canvas2.scale(u91Var.getMeasuredWidth() / bitmapArr[0].getWidth(), xm0Var.s / bitmapArr[0].getHeight());
                                canvas2.drawBitmap(bitmapArr[0], 0.0f, 0.0f, paint3);
                                canvas2.restore();
                                xm0Var.t = true;
                                canvas2.drawColor(436207616);
                            }
                            canvas2.restore();
                            if (xm0Var.n && !xm0Var.k) {
                                if (xm0Var.g == null || xm0Var.l) {
                                    xm0Var.k = true;
                                    xm0Var.l = false;
                                    if (xm0Var.e == null) {
                                        xm0Var.e = new Bitmap[2];
                                        xm0Var.j = new Canvas[2];
                                    }
                                    int i2 = 0;
                                    while (i2 < 2) {
                                        if (xm0Var.e[i2] != null && u91Var.getMeasuredWidth() == xm0Var.r && u91Var.getMeasuredHeight() == xm0Var.q) {
                                            xm0Var.e[i2].eraseColor(0);
                                        } else {
                                            int measuredHeight = u91Var.getMeasuredHeight();
                                            int measuredWidth = u91Var.getMeasuredWidth();
                                            int M = nm.M(200.0f) + nm.m;
                                            xm0Var.s = M;
                                            if (i2 == 0) {
                                                measuredHeight = M;
                                            }
                                            try {
                                                xm0Var.e[i2] = Bitmap.createBitmap((int) (measuredWidth / 15.0f), (int) (measuredHeight / 15.0f), Bitmap.Config.ARGB_8888);
                                                xm0Var.j[i2] = new Canvas(xm0Var.e[i2]);
                                            } catch (Exception e) {
                                                ug4.g(e, true);
                                                nm.h3(new qz(xm0Var, (byte) 13));
                                                return;
                                            }
                                        }
                                        if (i2 == 1) {
                                            xm0Var.e[i2].eraseColor(yle.u0(yle.X5, uleVar));
                                        }
                                        xm0Var.j[i2].save();
                                        xm0Var.j[i2].scale(0.06666667f, 0.06666667f, 0.0f, 0.0f);
                                        Drawable background = view.getBackground();
                                        if (background == null) {
                                            background = uleVar instanceof wv1 ? ((wv1) uleVar).m() : yle.r0();
                                        }
                                        View view3 = view;
                                        view3.setTag(67108867, Integer.valueOf(i2));
                                        if (i2 == 0) {
                                            xm0Var.j[i2].translate(0.0f, -xm0Var.u);
                                            view3.draw(xm0Var.j[i2]);
                                        }
                                        if (background != null && i2 == 1) {
                                            Rect bounds = background.getBounds();
                                            background.setBounds(0, 0, view3.getMeasuredWidth(), view3.getMeasuredHeight());
                                            background.draw(xm0Var.j[i2]);
                                            background.setBounds(bounds);
                                            view3.draw(xm0Var.j[i2]);
                                        }
                                        view3.setTag(67108867, null);
                                        xm0Var.j[i2].restore();
                                        i2++;
                                        view = view3;
                                    }
                                    xm0Var.q = u91Var.getMeasuredHeight();
                                    xm0Var.r = u91Var.getMeasuredWidth();
                                    xm0Var.v.b = u91Var.getMeasuredWidth();
                                    xm0Var.v.c = u91Var.getMeasuredHeight();
                                    wm0 wm0Var = xm0Var.v;
                                    if (wm0Var.b != 0 && wm0Var.c != 0) {
                                        ks3 ks3Var = xm0Var.a;
                                        if (ks3Var == null) {
                                            ks3Var = new ks3("blur_thread_" + xm0Var, true);
                                            xm0Var.a = ks3Var;
                                        }
                                        ks3Var.postRunnable(xm0Var.v);
                                        break;
                                    } else {
                                        xm0Var.k = false;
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
            case 3:
                Paint paint4 = (Paint) this.b;
                bb2 bb2Var = (bb2) this.c;
                od0 od0Var2 = bb2Var.e;
                if (od0Var2 != null && od0Var2.getImageReceiver().D()) {
                    paint4.setAlpha((int) (bb2Var.e.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint4);
                    break;
                }
                break;
            case 4:
                Paint paint5 = (Paint) this.b;
                up2 up2Var = (up2) this.c;
                cg0 cg0Var = up2Var.x;
                if (cg0Var != null && cg0Var.getImageReceiver().D()) {
                    paint5.setColor(1426063360);
                    paint5.setAlpha((int) (up2Var.x.getImageReceiver().l1 * 85.0f));
                    canvas.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), nm.M(20.0f), nm.M(20.0f), paint5);
                    break;
                }
                break;
            case 5:
                Paint paint6 = (Paint) this.b;
                cw2 cw2Var = (cw2) this.c;
                cg0 cg0Var2 = cw2Var.e;
                if (cg0Var2 != null && cg0Var2.getImageReceiver().D()) {
                    paint6.setAlpha((int) (cw2Var.e.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint6);
                    break;
                }
                break;
            case 6:
                canvas2.drawColor(855638016);
                dj4 dj4Var = (dj4) this.c;
                FrameLayout frameLayout = dj4Var.a;
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                float[] fArr = dj4Var.H;
                xi4.a(frameLayout, frameLayout2, fArr);
                canvas2.save();
                float y = frameLayout.getY() + ((View) frameLayout.getParent()).getY();
                if (y < 1.0f) {
                    canvas2.clipRect(0.0f, (fArr[1] - y) + 1.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                canvas2.translate(fArr[0], fArr[1]);
                frameLayout.draw(canvas2);
                canvas2.restore();
                break;
            case 7:
                Paint paint7 = (Paint) this.b;
                th5 th5Var = (th5) this.c;
                boolean z3 = th5Var.I;
                float f6 = th5Var.J;
                if (z3) {
                    if (f6 != 1.0f) {
                        float f7 = f6 + 0.064f;
                        th5Var.J = f7;
                        if (f7 > 1.0f) {
                            th5Var.J = 1.0f;
                        }
                        invalidate();
                    }
                } else if (f6 != 0.0f) {
                    float f8 = f6 - 0.064f;
                    th5Var.J = f8;
                    if (f8 < 0.0f) {
                        th5Var.J = 0.0f;
                    }
                    invalidate();
                }
                paint7.setColor(so2.f(th5Var.J, 1711607061, 1714752530));
                canvas2.drawCircle(getMeasuredWidth() / 2.0f, (getMeasuredHeight() / 2.0f) - nm.M(25.0f), (nm.M(5.0f) * th5Var.J) + nm.M(35.0f), paint7);
                break;
            case 8:
            case 10:
            case 13:
            default:
                super.onDraw(canvas);
                break;
            case 9:
                Paint paint8 = (Paint) this.b;
                pj5 pj5Var = (pj5) this.c;
                if (pj5Var.d != null && pj5Var.n.getVisibility() == 0 && pj5Var.d.getImageReceiver().D()) {
                    paint8.setAlpha((int) (pj5Var.n.getAlpha() * pj5Var.d.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint8);
                    break;
                }
                break;
            case 11:
                canvas2.drawColor(855638016);
                jc6 jc6Var = (jc6) this.c;
                FrameLayout frameLayout3 = jc6Var.n;
                FrameLayout frameLayout4 = (FrameLayout) this.b;
                float[] fArr2 = jc6Var.M;
                jc6.a(frameLayout3, frameLayout4, fArr2);
                canvas2.save();
                float y2 = frameLayout3.getY() + ((View) frameLayout3.getParent()).getY();
                if (y2 < 1.0f) {
                    canvas2.clipRect(0.0f, (fArr2[1] - y2) + 1.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                canvas2.translate(fArr2[0], fArr2[1]);
                frameLayout3.draw(canvas2);
                canvas2.restore();
                break;
            case 12:
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null && !bitmap.isRecycled()) {
                    float width2 = getWidth();
                    float height = getHeight();
                    float max = Math.max(width2 / ((Bitmap) this.c).getWidth(), height / ((Bitmap) this.c).getHeight());
                    canvas2.save();
                    canvas2.translate(h50.c(((Bitmap) this.c).getWidth(), max, width2, 2.0f), h50.c(((Bitmap) this.c).getHeight(), max, height, 2.0f));
                    canvas2.scale(max, max);
                    canvas2.drawBitmap((Bitmap) this.c, 0.0f, 0.0f, (Paint) this.b);
                    canvas2.restore();
                    break;
                }
                break;
            case 14:
                Paint paint9 = (Paint) this.b;
                xn6 xn6Var = (xn6) this.c;
                sj1 sj1Var = xn6Var.r;
                od0 od0Var3 = xn6Var.e;
                if (od0Var3 != null && sj1Var.getVisibility() == 0) {
                    paint9.setAlpha((int) (sj1Var.getAlpha() * od0Var3.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint9);
                    break;
                }
                break;
            case 15:
                uh6 uh6Var = (uh6) this.b;
                super.onDraw(canvas);
                sn snVar = (sn) this.c;
                snVar.a = this;
                snVar.f(false, 0.0f);
                float f9 = snVar.c;
                if (f9 != 0.0f) {
                    if (f9 != 1.0f) {
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight(), (int) (snVar.c * 255.0f), 31);
                    } else {
                        canvas2.save();
                    }
                    RectF rectF = nm.P;
                    rectF.set(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight());
                    uh6Var.e(rectF);
                    uh6Var.j(24.0f);
                    uh6Var.g(so2.p(-1, 20), so2.p(-1, 50), so2.p(-1, 50), so2.p(-1, 70));
                    uh6Var.draw(canvas2);
                    invalidate();
                    canvas2.restore();
                    break;
                }
                break;
            case 16:
                Paint paint10 = (Paint) this.b;
                paint10.setStrokeWidth(nm.O(1.66f));
                canvas2.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, nm.M(10.0f), paint10);
                pp8 pp8Var = (pp8) this.c;
                pp8Var.setBounds(0, 0, nm.M(10.0f), nm.M(10.0f));
                canvas2.save();
                canvas2.translate((getWidth() - nm.M(10.0f)) / 2.0f, (getHeight() - nm.M(10.0f)) / 2.0f);
                pp8Var.draw(canvas2);
                canvas2.restore();
                break;
            case 17:
                if (!((qba) this.c).U0) {
                    dispatchDraw(canvas);
                    break;
                } else {
                    canvas2.drawColor(yle.u0(yle.A8, (ule) this.b));
                    break;
                }
            case 18:
                float width3 = getWidth() / 2.0f;
                float height2 = getHeight() / 2.0f;
                canvas2.drawCircle(width3, height2, nm.M(10.5f), (Paint) this.b);
                float M2 = width3 - nm.M(0.9f);
                float M3 = height2 - nm.M(0.9f);
                float M4 = nm.M(3.1f);
                Paint paint11 = (Paint) this.c;
                canvas2.drawCircle(M2, M3, M4, paint11);
                float f10 = M4 * 0.70710677f;
                canvas2.drawLine(M2 + f10 + nm.M(0.5f), M3 + f10 + nm.M(0.5f), width3 + nm.M(3.6f), height2 + nm.M(3.6f), paint11);
                break;
            case 19:
                ooe ooeVar = (ooe) this.c;
                int currentItem = ooeVar.o0.getCurrentItem();
                Paint paint12 = (Paint) this.b;
                int i3 = yle.mf;
                paint12.setColor(ooeVar.d ? yle.D0(i3) : ooeVar.getThemedColor(i3));
                while (i < 2) {
                    paint12.setAlpha(i == currentItem ? ex7.d4 : ex7.K1);
                    canvas2.drawCircle(nm.M((i * 15) + 3), nm.M(4.0f), nm.M(3.0f), paint12);
                    i++;
                }
                break;
            case 20:
                super.onDraw(canvas);
                int save = canvas2.save();
                canvas2.scale(getWidth() / 336.0f, getHeight() / 205.0f);
                yrf yrfVar = ((csf) this.c).b;
                float[] fArr3 = (float[]) this.b;
                if (yrfVar != null) {
                    yrfVar.h(canvas2, fArr3);
                } else {
                    canvas2.drawColor(ptf.a(-16216082, fArr3));
                }
                canvas2.restoreToCount(save);
                break;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 13:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(nm.M(62.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(85.0f), TLObject.FLAG_30));
                break;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(nm.M(56.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(56.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 2:
                super.onSizeChanged(i, i2, i3, i4);
                xm0 xm0Var = (xm0) this.b;
                u91 u91Var = xm0Var.d;
                if (xm0Var.g != null && u91Var.getMeasuredHeight() != 0 && u91Var.getMeasuredWidth() != 0) {
                    xm0Var.a();
                    xm0Var.q = u91Var.getMeasuredHeight();
                    xm0Var.r = u91Var.getMeasuredWidth();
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
            case 2:
                super.setAlpha(f);
                View view = ((yv1) this.c).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 7:
                super.setAlpha(f);
                ((th5) this.c).d.setAlpha(f);
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setScaleX(float f) {
        switch (this.a) {
            case 7:
                super.setScaleX(f);
                ((th5) this.c).d.setScaleX(f);
                break;
            default:
                super.setScaleX(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setScaleY(float f) {
        switch (this.a) {
            case 7:
                super.setScaleY(f);
                ((th5) this.c).d.setScaleY(f);
                break;
            default:
                super.setScaleY(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 7:
                super.setTranslationY(f);
                ((th5) this.c).d.setTranslationY(f);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 2:
                super.setVisibility(i);
                View view = ((yv1) this.c).fragmentView;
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
            case 8:
                return ((qw9) this.b) == drawable || super.verifyDrawable(drawable);
            case 16:
                return drawable == ((pp8) this.c) || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override // lc4
    public final void V(float f, int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u91(Context context, lr5 lr5Var) {
        super(context);
        this.a = (byte) 10;
        this.c = new fo0(0, this, i63.h, 380L, true);
        this.b = lr5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u91(Activity activity) {
        super(activity);
        this.a = (byte) 16;
        Paint paint = new Paint(1);
        this.b = paint;
        pp8 pp8Var = new pp8(10);
        this.c = pp8Var;
        paint.setColor(-1);
        paint.setShadowLayer(1.0f, 0.0f, 0.0f, 419430400);
        paint.setStyle(Paint.Style.STROKE);
        pp8Var.setCallback(this);
        pp8Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u91(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u91(up2 up2Var, Context context) {
        super(context);
        this.a = (byte) 4;
        this.c = up2Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u91(Context context, int i) {
        super(context);
        this.a = (byte) 18;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint.setColor(yle.q1(0.13f, i));
        paint2.setColor(i);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(nm.M(1.33f));
        paint2.setStrokeCap(Paint.Cap.ROUND);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u91(th5 th5Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = th5Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u91(Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = new Paint(2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u91(csf csfVar, Context context) {
        super(context);
        this.a = (byte) 20;
        this.c = csfVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u91(ooe ooeVar, Context context) {
        super(context);
        this.a = (byte) 19;
        this.c = ooeVar;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u91(tg8 tg8Var, Context context) {
        super(context);
        this.a = (byte) 15;
        this.b = new uh6();
        this.c = new sn(250L, i63.f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u91(yv1 yv1Var, Context context, View view, ule uleVar) {
        super(context);
        this.a = (byte) 2;
        this.c = yv1Var;
        xm0 xm0Var = new xm0(view, this, uleVar);
        this.b = xm0Var;
        xm0Var.p = false;
        xm0Var.n = true;
    }
}
