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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class t91 extends View implements kc4 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t91(pj6 pj6Var, Context context) {
        super(context);
        this.a = (byte) 13;
        this.b = getContext().getResources().getDrawable(R.drawable.map_pin_photo).mutate();
        sd0 sd0Var = new sd0((wie) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        sd0Var.p(pj6Var.getUserConfig().f());
        imageReceiver.S(pj6Var.getUserConfig().f(), sd0Var, null);
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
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
                we5 we5Var = (we5) this.c;
                float measuredWidth = we5Var.h0.getMeasuredWidth();
                z53 z53Var = we5Var.g0;
                float measuredWidth2 = (we5Var.i0.getMeasuredWidth() * z53Var.g) + ((1.0f - z53Var.g) * measuredWidth);
                canvas.save();
                wu9 wu9Var = (wu9) this.b;
                wu9Var.setBounds(0, 0, nm.M(50.0f) + ((int) measuredWidth2), getMeasuredHeight());
                wu9Var.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 10:
                super.dispatchDraw(canvas);
                ((ActionBarLayout) ((jr5) this.b)).o(canvas, yv7.d4, 0);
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
                ((wu9) this.b).setState(getDrawableState());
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
                ((wu9) this.b).jumpToCurrentState();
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
        t91 t91Var;
        Canvas canvas2 = canvas;
        int i = 0;
        switch (this.a) {
            case 0:
                super.onDraw(canvas);
                int paddingLeft = getPaddingLeft();
                float width = ((getWidth() - paddingLeft) - getPaddingRight()) / 7.0f;
                while (i < 7) {
                    canvas2.drawText(((String[]) this.b)[i], (width / 2.0f) + (i * width) + paddingLeft, ((getMeasuredHeight() - nm.M(2.0f)) / 2.0f) + nm.M(5.0f), ((da1) this.c).f);
                    i++;
                }
                break;
            case 1:
                Paint paint = (Paint) this.b;
                uj1 uj1Var = (uj1) this.c;
                od0 od0Var = uj1Var.e;
                if (od0Var != null && od0Var.getImageReceiver().D()) {
                    paint.setAlpha((int) (uj1Var.r.getAlpha() * uj1Var.e.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                    break;
                }
                break;
            case 2:
                xm0 xm0Var = (xm0) this.b;
                Paint paint2 = xm0Var.x;
                wie wieVar = xm0Var.y;
                Paint paint3 = xm0Var.w;
                boolean z = xm0Var.b;
                View view2 = xm0Var.c;
                t91 t91Var2 = xm0Var.d;
                if (t91Var2 != null) {
                    if (t91Var2.getMeasuredHeight() != 0 || t91Var2.getMeasuredWidth() != 0) {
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
                                    t91Var2.invalidate();
                                }
                            } else if (f2 != 0.0f) {
                                float f4 = f2 - 0.09f;
                                xm0Var.m = f4;
                                if (f4 < 0.0f) {
                                    xm0Var.m = 0.0f;
                                }
                                t91Var2.invalidate();
                            }
                        } else {
                            f = 255.0f;
                        }
                        float f5 = xm0Var.p ? xm0Var.m : 1.0f;
                        if (bitmapArr2 != null || !xm0Var.o) {
                            if (f5 == 1.0f) {
                                canvas2.save();
                                view = view2;
                                t91Var = t91Var2;
                                bitmapArr = bitmapArr2;
                            } else {
                                view = view2;
                                bitmapArr = bitmapArr2;
                                t91Var = t91Var2;
                                canvas.saveLayerAlpha(0.0f, 0.0f, t91Var2.getMeasuredWidth(), t91Var2.getMeasuredHeight(), (int) (f5 * f), 31);
                                canvas2 = canvas;
                            }
                            if (bitmapArr != null) {
                                paint3.setAlpha((int) (f5 * f));
                                if (z) {
                                    canvas2.translate(0.0f, xm0Var.u);
                                }
                                canvas2.save();
                                canvas2.scale(t91Var.getMeasuredWidth() / bitmapArr[1].getWidth(), t91Var.getMeasuredHeight() / bitmapArr[1].getHeight());
                                canvas2.drawBitmap(bitmapArr[1], 0.0f, 0.0f, paint3);
                                canvas2.restore();
                                canvas2.save();
                                if (!z) {
                                    canvas2.translate(0.0f, xm0Var.u);
                                }
                                canvas2.scale(t91Var.getMeasuredWidth() / bitmapArr[0].getWidth(), xm0Var.s / bitmapArr[0].getHeight());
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
                                        if (xm0Var.e[i2] != null && t91Var.getMeasuredWidth() == xm0Var.r && t91Var.getMeasuredHeight() == xm0Var.q) {
                                            xm0Var.e[i2].eraseColor(0);
                                        } else {
                                            int measuredHeight = t91Var.getMeasuredHeight();
                                            int measuredWidth = t91Var.getMeasuredWidth();
                                            int M = nm.M(200.0f) + nm.m;
                                            xm0Var.s = M;
                                            if (i2 == 0) {
                                                measuredHeight = M;
                                            }
                                            try {
                                                xm0Var.e[i2] = Bitmap.createBitmap((int) (measuredWidth / 15.0f), (int) (measuredHeight / 15.0f), Bitmap.Config.ARGB_8888);
                                                xm0Var.j[i2] = new Canvas(xm0Var.e[i2]);
                                            } catch (Exception e) {
                                                tg4.g(e, true);
                                                nm.h3(new qz(xm0Var, (byte) 13));
                                                return;
                                            }
                                        }
                                        if (i2 == 1) {
                                            xm0Var.e[i2].eraseColor(aje.u0(aje.X5, wieVar));
                                        }
                                        xm0Var.j[i2].save();
                                        xm0Var.j[i2].scale(0.06666667f, 0.06666667f, 0.0f, 0.0f);
                                        Drawable background = view.getBackground();
                                        if (background == null) {
                                            background = wieVar instanceof wv1 ? ((wv1) wieVar).m() : aje.r0();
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
                                    xm0Var.q = t91Var.getMeasuredHeight();
                                    xm0Var.r = t91Var.getMeasuredWidth();
                                    xm0Var.v.b = t91Var.getMeasuredWidth();
                                    xm0Var.v.c = t91Var.getMeasuredHeight();
                                    wm0 wm0Var = xm0Var.v;
                                    if (wm0Var.b != 0 && wm0Var.c != 0) {
                                        js3 js3Var = xm0Var.a;
                                        if (js3Var == null) {
                                            js3Var = new js3("blur_thread_" + xm0Var, true);
                                            xm0Var.a = js3Var;
                                        }
                                        js3Var.postRunnable(xm0Var.v);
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
                ab2 ab2Var = (ab2) this.c;
                od0 od0Var2 = ab2Var.e;
                if (od0Var2 != null && od0Var2.getImageReceiver().D()) {
                    paint4.setAlpha((int) (ab2Var.e.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint4);
                    break;
                }
                break;
            case 4:
                Paint paint5 = (Paint) this.b;
                tp2 tp2Var = (tp2) this.c;
                cg0 cg0Var = tp2Var.x;
                if (cg0Var != null && cg0Var.getImageReceiver().D()) {
                    paint5.setColor(1426063360);
                    paint5.setAlpha((int) (tp2Var.x.getImageReceiver().l1 * 85.0f));
                    canvas.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), nm.M(20.0f), nm.M(20.0f), paint5);
                    break;
                }
                break;
            case 5:
                Paint paint6 = (Paint) this.b;
                bw2 bw2Var = (bw2) this.c;
                cg0 cg0Var2 = bw2Var.e;
                if (cg0Var2 != null && cg0Var2.getImageReceiver().D()) {
                    paint6.setAlpha((int) (bw2Var.e.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint6);
                    break;
                }
                break;
            case 6:
                canvas2.drawColor(855638016);
                cj4 cj4Var = (cj4) this.c;
                FrameLayout frameLayout = cj4Var.a;
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                float[] fArr = cj4Var.H;
                wi4.a(frameLayout, frameLayout2, fArr);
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
                rh5 rh5Var = (rh5) this.c;
                boolean z3 = rh5Var.I;
                float f6 = rh5Var.J;
                if (z3) {
                    if (f6 != 1.0f) {
                        float f7 = f6 + 0.064f;
                        rh5Var.J = f7;
                        if (f7 > 1.0f) {
                            rh5Var.J = 1.0f;
                        }
                        invalidate();
                    }
                } else if (f6 != 0.0f) {
                    float f8 = f6 - 0.064f;
                    rh5Var.J = f8;
                    if (f8 < 0.0f) {
                        rh5Var.J = 0.0f;
                    }
                    invalidate();
                }
                paint7.setColor(ro2.f(rh5Var.J, 1711607061, 1714752530));
                canvas2.drawCircle(getMeasuredWidth() / 2.0f, (getMeasuredHeight() / 2.0f) - nm.M(25.0f), (nm.M(5.0f) * rh5Var.J) + nm.M(35.0f), paint7);
                break;
            case 8:
            case 10:
            case 13:
            default:
                super.onDraw(canvas);
                break;
            case 9:
                Paint paint8 = (Paint) this.b;
                nj5 nj5Var = (nj5) this.c;
                if (nj5Var.d != null && nj5Var.n.getVisibility() == 0 && nj5Var.d.getImageReceiver().D()) {
                    paint8.setAlpha((int) (nj5Var.n.getAlpha() * nj5Var.d.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint8);
                    break;
                }
                break;
            case 11:
                canvas2.drawColor(855638016);
                fc6 fc6Var = (fc6) this.c;
                FrameLayout frameLayout3 = fc6Var.n;
                FrameLayout frameLayout4 = (FrameLayout) this.b;
                float[] fArr2 = fc6Var.M;
                fc6.a(frameLayout3, frameLayout4, fArr2);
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
                bn6 bn6Var = (bn6) this.c;
                rj1 rj1Var = bn6Var.r;
                od0 od0Var3 = bn6Var.e;
                if (od0Var3 != null && rj1Var.getVisibility() == 0) {
                    paint9.setAlpha((int) (rj1Var.getAlpha() * od0Var3.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint9);
                    break;
                }
                break;
            case 15:
                qh6 qh6Var = (qh6) this.b;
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
                    qh6Var.f(rectF);
                    qh6Var.k(24.0f);
                    qh6Var.h(ro2.p(-1, 20), ro2.p(-1, 50), ro2.p(-1, 50), ro2.p(-1, 70));
                    qh6Var.draw(canvas2);
                    invalidate();
                    canvas2.restore();
                    break;
                }
                break;
            case 16:
                Paint paint10 = (Paint) this.b;
                paint10.setStrokeWidth(nm.O(1.66f));
                canvas2.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, nm.M(10.0f), paint10);
                xn8 xn8Var = (xn8) this.c;
                xn8Var.setBounds(0, 0, nm.M(10.0f), nm.M(10.0f));
                canvas2.save();
                canvas2.translate((getWidth() - nm.M(10.0f)) / 2.0f, (getHeight() - nm.M(10.0f)) / 2.0f);
                xn8Var.draw(canvas2);
                canvas2.restore();
                break;
            case 17:
                if (!((v9a) this.c).U0) {
                    dispatchDraw(canvas);
                    break;
                } else {
                    canvas2.drawColor(aje.u0(aje.A8, (wie) this.b));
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
                ple pleVar = (ple) this.c;
                int currentItem = pleVar.o0.getCurrentItem();
                Paint paint12 = (Paint) this.b;
                int i3 = aje.mf;
                paint12.setColor(pleVar.d ? aje.D0(i3) : pleVar.getThemedColor(i3));
                while (i < 2) {
                    paint12.setAlpha(i == currentItem ? yv7.d4 : yv7.K1);
                    canvas2.drawCircle(nm.M((i * 15) + 3), nm.M(4.0f), nm.M(3.0f), paint12);
                    i++;
                }
                break;
            case 20:
                super.onDraw(canvas);
                int save = canvas2.save();
                canvas2.scale(getWidth() / 336.0f, getHeight() / 205.0f);
                eof eofVar = ((iof) this.c).b;
                float[] fArr3 = (float[]) this.b;
                if (eofVar != null) {
                    eofVar.h(canvas2, fArr3);
                } else {
                    canvas2.drawColor(vpf.a(-16216082, fArr3));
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
                t91 t91Var = xm0Var.d;
                if (xm0Var.g != null && t91Var.getMeasuredHeight() != 0 && t91Var.getMeasuredWidth() != 0) {
                    xm0Var.a();
                    xm0Var.q = t91Var.getMeasuredHeight();
                    xm0Var.r = t91Var.getMeasuredWidth();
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
                ((rh5) this.c).d.setAlpha(f);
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
                ((rh5) this.c).d.setScaleX(f);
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
                ((rh5) this.c).d.setScaleY(f);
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
                ((rh5) this.c).d.setTranslationY(f);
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
                return ((wu9) this.b) == drawable || super.verifyDrawable(drawable);
            case 16:
                return drawable == ((xn8) this.c) || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override // kc4
    public final void a0(float f, int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t91(Context context, jr5 jr5Var) {
        super(context);
        this.a = (byte) 10;
        this.c = new fo0(0, this, h63.h, 380L, true);
        this.b = jr5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t91(Activity activity) {
        super(activity);
        this.a = (byte) 16;
        Paint paint = new Paint(1);
        this.b = paint;
        xn8 xn8Var = new xn8(10);
        this.c = xn8Var;
        paint.setColor(-1);
        paint.setShadowLayer(1.0f, 0.0f, 0.0f, 419430400);
        paint.setStyle(Paint.Style.STROKE);
        xn8Var.setCallback(this);
        xn8Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t91(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t91(tp2 tp2Var, Context context) {
        super(context);
        this.a = (byte) 4;
        this.c = tp2Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t91(Context context, int i) {
        super(context);
        this.a = (byte) 18;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint.setColor(aje.q1(0.13f, i));
        paint2.setColor(i);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(nm.M(1.33f));
        paint2.setStrokeCap(Paint.Cap.ROUND);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t91(rh5 rh5Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = rh5Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t91(Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = new Paint(2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t91(iof iofVar, Context context) {
        super(context);
        this.a = (byte) 20;
        this.c = iofVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t91(ple pleVar, Context context) {
        super(context);
        this.a = (byte) 19;
        this.c = pleVar;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t91(bf8 bf8Var, Context context) {
        super(context);
        this.a = (byte) 15;
        this.b = new qh6();
        this.c = new sn(250L, h63.f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t91(yv1 yv1Var, Context context, View view, wie wieVar) {
        super(context);
        this.a = (byte) 2;
        this.c = yv1Var;
        xm0 xm0Var = new xm0(view, this, wieVar);
        this.b = xm0Var;
        xm0Var.p = false;
        xm0Var.n = true;
    }
}
