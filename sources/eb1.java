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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class eb1 extends View implements hg4 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb1(Context context, int i) {
        super(context);
        this.a = (byte) 17;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint.setColor(l8c.q1(0.13f, i));
        paint2.setColor(i);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(cn.M(1.33f));
        paint2.setStrokeCap(Paint.Cap.ROUND);
    }

    public final boolean a() {
        xn0 xn0Var = (xn0) this.b;
        if (xn0Var.t) {
            return (xn0Var.m == 1.0f || !xn0Var.p) && xn0Var.n && xn0Var.d.getAlpha() == 1.0f && getVisibility() == 0;
        }
        return false;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                tj5 tj5Var = (tj5) this.c;
                float measuredWidth = tj5Var.h0.getMeasuredWidth();
                e93 e93Var = tj5Var.g0;
                float measuredWidth2 = (tj5Var.i0.getMeasuredWidth() * e93Var.g) + ((1.0f - e93Var.g) * measuredWidth);
                canvas.save();
                l4a l4aVar = (l4a) this.b;
                l4aVar.setBounds(0, 0, cn.M(50.0f) + ((int) measuredWidth2), getMeasuredHeight());
                l4aVar.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 9:
            default:
                super.dispatchDraw(canvas);
                break;
            case 10:
                super.dispatchDraw(canvas);
                ((ActionBarLayout) ((hx5) this.b)).o(canvas, j38.d4, 0);
                break;
        }
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        switch (this.a) {
            case 8:
                super.drawableStateChanged();
                ((l4a) this.b).setState(getDrawableState());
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
                ((l4a) this.b).jumpToCurrentState();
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
        eb1 eb1Var;
        Canvas canvas2 = canvas;
        int i = 0;
        switch (this.a) {
            case 0:
                super.onDraw(canvas);
                int paddingLeft = getPaddingLeft();
                float width = ((getWidth() - paddingLeft) - getPaddingRight()) / 7.0f;
                while (i < 7) {
                    canvas2.drawText(((String[]) this.b)[i], (width / 2.0f) + (i * width) + paddingLeft, ((getMeasuredHeight() - cn.M(2.0f)) / 2.0f) + cn.M(5.0f), ((ob1) this.c).f);
                    i++;
                }
                break;
            case 1:
                Paint paint = (Paint) this.b;
                ll1 ll1Var = (ll1) this.c;
                ge0 ge0Var = ll1Var.e;
                if (ge0Var != null && ge0Var.getImageReceiver().D()) {
                    paint.setAlpha((int) (ll1Var.r.getAlpha() * ll1Var.e.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                    break;
                }
                break;
            case 2:
                xn0 xn0Var = (xn0) this.b;
                Paint paint2 = xn0Var.x;
                h8c h8cVar = xn0Var.y;
                Paint paint3 = xn0Var.w;
                boolean z = xn0Var.b;
                View view2 = xn0Var.c;
                eb1 eb1Var2 = xn0Var.d;
                if (eb1Var2 != null) {
                    if (eb1Var2.getMeasuredHeight() != 0 || eb1Var2.getMeasuredWidth() != 0) {
                        if (z && !xn0Var.t && !xn0Var.p) {
                            xn0Var.a();
                            xn0Var.l = false;
                        }
                        Bitmap[] bitmapArr2 = xn0Var.g;
                        if ((bitmapArr2 != null || xn0Var.o) && xn0Var.p) {
                            boolean z2 = xn0Var.n;
                            f = 255.0f;
                            float f2 = xn0Var.m;
                            if (z2) {
                                if (f2 != 1.0f) {
                                    float f3 = f2 + 0.09f;
                                    xn0Var.m = f3;
                                    if (f3 > 1.0f) {
                                        xn0Var.m = 1.0f;
                                    }
                                    eb1Var2.invalidate();
                                }
                            } else if (f2 != 0.0f) {
                                float f4 = f2 - 0.09f;
                                xn0Var.m = f4;
                                if (f4 < 0.0f) {
                                    xn0Var.m = 0.0f;
                                }
                                eb1Var2.invalidate();
                            }
                        } else {
                            f = 255.0f;
                        }
                        float f5 = xn0Var.p ? xn0Var.m : 1.0f;
                        if (bitmapArr2 != null || !xn0Var.o) {
                            if (f5 == 1.0f) {
                                canvas2.save();
                                view = view2;
                                eb1Var = eb1Var2;
                                bitmapArr = bitmapArr2;
                            } else {
                                view = view2;
                                bitmapArr = bitmapArr2;
                                eb1Var = eb1Var2;
                                canvas.saveLayerAlpha(0.0f, 0.0f, eb1Var2.getMeasuredWidth(), eb1Var2.getMeasuredHeight(), (int) (f5 * f), 31);
                                canvas2 = canvas;
                            }
                            if (bitmapArr != null) {
                                paint3.setAlpha((int) (f5 * f));
                                if (z) {
                                    canvas2.translate(0.0f, xn0Var.u);
                                }
                                canvas2.save();
                                canvas2.scale(eb1Var.getMeasuredWidth() / bitmapArr[1].getWidth(), eb1Var.getMeasuredHeight() / bitmapArr[1].getHeight());
                                canvas2.drawBitmap(bitmapArr[1], 0.0f, 0.0f, paint3);
                                canvas2.restore();
                                canvas2.save();
                                if (!z) {
                                    canvas2.translate(0.0f, xn0Var.u);
                                }
                                canvas2.scale(eb1Var.getMeasuredWidth() / bitmapArr[0].getWidth(), xn0Var.s / bitmapArr[0].getHeight());
                                canvas2.drawBitmap(bitmapArr[0], 0.0f, 0.0f, paint3);
                                canvas2.restore();
                                xn0Var.t = true;
                                canvas2.drawColor(436207616);
                            }
                            canvas2.restore();
                            if (xn0Var.n && !xn0Var.k) {
                                if (xn0Var.g == null || xn0Var.l) {
                                    xn0Var.k = true;
                                    xn0Var.l = false;
                                    if (xn0Var.e == null) {
                                        xn0Var.e = new Bitmap[2];
                                        xn0Var.j = new Canvas[2];
                                    }
                                    int i2 = 0;
                                    while (i2 < 2) {
                                        if (xn0Var.e[i2] != null && eb1Var.getMeasuredWidth() == xn0Var.r && eb1Var.getMeasuredHeight() == xn0Var.q) {
                                            xn0Var.e[i2].eraseColor(0);
                                        } else {
                                            int measuredHeight = eb1Var.getMeasuredHeight();
                                            int measuredWidth = eb1Var.getMeasuredWidth();
                                            int M = cn.M(200.0f) + cn.m;
                                            xn0Var.s = M;
                                            if (i2 == 0) {
                                                measuredHeight = M;
                                            }
                                            try {
                                                xn0Var.e[i2] = Bitmap.createBitmap((int) (measuredWidth / 15.0f), (int) (measuredHeight / 15.0f), Bitmap.Config.ARGB_8888);
                                                xn0Var.j[i2] = new Canvas(xn0Var.e[i2]);
                                            } catch (Exception e) {
                                                tk4.g(e, true);
                                                cn.g3(new h00(xn0Var, (byte) 13));
                                                return;
                                            }
                                        }
                                        if (i2 == 1) {
                                            xn0Var.e[i2].eraseColor(l8c.u0(l8c.X5, h8cVar));
                                        }
                                        xn0Var.j[i2].save();
                                        xn0Var.j[i2].scale(0.06666667f, 0.06666667f, 0.0f, 0.0f);
                                        Drawable background = view.getBackground();
                                        if (background == null) {
                                            background = h8cVar instanceof wx1 ? ((wx1) h8cVar).m() : l8c.r0();
                                        }
                                        View view3 = view;
                                        view3.setTag(67108867, Integer.valueOf(i2));
                                        if (i2 == 0) {
                                            xn0Var.j[i2].translate(0.0f, -xn0Var.u);
                                            view3.draw(xn0Var.j[i2]);
                                        }
                                        if (background != null && i2 == 1) {
                                            Rect bounds = background.getBounds();
                                            background.setBounds(0, 0, view3.getMeasuredWidth(), view3.getMeasuredHeight());
                                            background.draw(xn0Var.j[i2]);
                                            background.setBounds(bounds);
                                            view3.draw(xn0Var.j[i2]);
                                        }
                                        view3.setTag(67108867, null);
                                        xn0Var.j[i2].restore();
                                        i2++;
                                        view = view3;
                                    }
                                    xn0Var.q = eb1Var.getMeasuredHeight();
                                    xn0Var.r = eb1Var.getMeasuredWidth();
                                    xn0Var.v.b = eb1Var.getMeasuredWidth();
                                    xn0Var.v.c = eb1Var.getMeasuredHeight();
                                    wn0 wn0Var = xn0Var.v;
                                    if (wn0Var.b != 0 && wn0Var.c != 0) {
                                        qv3 qv3Var = xn0Var.a;
                                        if (qv3Var == null) {
                                            qv3Var = new qv3("blur_thread_" + xn0Var, true);
                                            xn0Var.a = qv3Var;
                                        }
                                        qv3Var.postRunnable(xn0Var.v);
                                        break;
                                    } else {
                                        xn0Var.k = false;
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
                jd2 jd2Var = (jd2) this.c;
                ge0 ge0Var2 = jd2Var.e;
                if (ge0Var2 != null && ge0Var2.getImageReceiver().D()) {
                    paint4.setAlpha((int) (jd2Var.e.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint4);
                    break;
                }
                break;
            case 4:
                Paint paint5 = (Paint) this.b;
                qs2 qs2Var = (qs2) this.c;
                yg0 yg0Var = qs2Var.x;
                if (yg0Var != null && yg0Var.getImageReceiver().D()) {
                    paint5.setColor(1426063360);
                    paint5.setAlpha((int) (qs2Var.x.getImageReceiver().l1 * 85.0f));
                    canvas.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), cn.M(20.0f), cn.M(20.0f), paint5);
                    break;
                }
                break;
            case 5:
                Paint paint6 = (Paint) this.b;
                bz2 bz2Var = (bz2) this.c;
                yg0 yg0Var2 = bz2Var.e;
                if (yg0Var2 != null && yg0Var2.getImageReceiver().D()) {
                    paint6.setAlpha((int) (bz2Var.e.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint6);
                    break;
                }
                break;
            case 6:
                canvas2.drawColor(855638016);
                bn4 bn4Var = (bn4) this.c;
                FrameLayout frameLayout = bn4Var.a;
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                float[] fArr = bn4Var.H;
                vm4.a(frameLayout, frameLayout2, fArr);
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
                fn5 fn5Var = (fn5) this.c;
                boolean z3 = fn5Var.I;
                float f6 = fn5Var.J;
                if (z3) {
                    if (f6 != 1.0f) {
                        float f7 = f6 + 0.064f;
                        fn5Var.J = f7;
                        if (f7 > 1.0f) {
                            fn5Var.J = 1.0f;
                        }
                        invalidate();
                    }
                } else if (f6 != 0.0f) {
                    float f8 = f6 - 0.064f;
                    fn5Var.J = f8;
                    if (f8 < 0.0f) {
                        fn5Var.J = 0.0f;
                    }
                    invalidate();
                }
                paint7.setColor(or2.f(fn5Var.J, 1711607061, 1714752530));
                canvas2.drawCircle(getMeasuredWidth() / 2.0f, (getMeasuredHeight() / 2.0f) - cn.M(25.0f), (cn.M(5.0f) * fn5Var.J) + cn.M(35.0f), paint7);
                break;
            case 8:
            case 10:
            default:
                super.onDraw(canvas);
                break;
            case 9:
                Paint paint8 = (Paint) this.b;
                jp5 jp5Var = (jp5) this.c;
                if (jp5Var.d != null && jp5Var.n.getVisibility() == 0 && jp5Var.d.getImageReceiver().D()) {
                    paint8.setAlpha((int) (jp5Var.n.getAlpha() * jp5Var.d.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint8);
                    break;
                }
                break;
            case 11:
                canvas2.drawColor(855638016);
                pi6 pi6Var = (pi6) this.c;
                FrameLayout frameLayout3 = pi6Var.n;
                FrameLayout frameLayout4 = (FrameLayout) this.b;
                float[] fArr2 = pi6Var.M;
                pi6.a(frameLayout3, frameLayout4, fArr2);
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
                    canvas2.translate(y50.c(((Bitmap) this.c).getWidth(), max, width2, 2.0f), y50.c(((Bitmap) this.c).getHeight(), max, height, 2.0f));
                    canvas2.scale(max, max);
                    canvas2.drawBitmap((Bitmap) this.c, 0.0f, 0.0f, (Paint) this.b);
                    canvas2.restore();
                    break;
                }
                break;
            case 13:
                Paint paint9 = (Paint) this.b;
                qt6 qt6Var = (qt6) this.c;
                il1 il1Var = qt6Var.r;
                ge0 ge0Var3 = qt6Var.e;
                if (ge0Var3 != null && il1Var.getVisibility() == 0) {
                    paint9.setAlpha((int) (il1Var.getAlpha() * ge0Var3.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint9);
                    break;
                }
                break;
            case 14:
                do6 do6Var = (do6) this.b;
                super.onDraw(canvas);
                io ioVar = (io) this.c;
                ioVar.a = this;
                ioVar.f(false, 0.0f);
                float f9 = ioVar.c;
                if (f9 != 0.0f) {
                    if (f9 != 1.0f) {
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight(), (int) (ioVar.c * 255.0f), 31);
                    } else {
                        canvas2.save();
                    }
                    RectF rectF = cn.P;
                    rectF.set(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight());
                    do6Var.f(rectF);
                    do6Var.k(24.0f);
                    do6Var.h(or2.p(-1, 20), or2.p(-1, 50), or2.p(-1, 50), or2.p(-1, 70));
                    do6Var.draw(canvas2);
                    invalidate();
                    canvas2.restore();
                    break;
                }
                break;
            case 15:
                Paint paint10 = (Paint) this.b;
                paint10.setStrokeWidth(cn.O(1.66f));
                canvas2.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, cn.M(10.0f), paint10);
                mw8 mw8Var = (mw8) this.c;
                mw8Var.setBounds(0, 0, cn.M(10.0f), cn.M(10.0f));
                canvas2.save();
                canvas2.translate((getWidth() - cn.M(10.0f)) / 2.0f, (getHeight() - cn.M(10.0f)) / 2.0f);
                mw8Var.draw(canvas2);
                canvas2.restore();
                break;
            case 16:
                if (!((xja) this.c).U0) {
                    dispatchDraw(canvas);
                    break;
                } else {
                    canvas2.drawColor(l8c.u0(l8c.A8, (h8c) this.b));
                    break;
                }
            case 17:
                float width3 = getWidth() / 2.0f;
                float height2 = getHeight() / 2.0f;
                canvas2.drawCircle(width3, height2, cn.M(10.5f), (Paint) this.b);
                float M2 = width3 - cn.M(0.9f);
                float M3 = height2 - cn.M(0.9f);
                float M4 = cn.M(3.1f);
                Paint paint11 = (Paint) this.c;
                canvas2.drawCircle(M2, M3, M4, paint11);
                float f10 = M4 * 0.70710677f;
                canvas2.drawLine(M2 + f10 + cn.M(0.5f), M3 + f10 + cn.M(0.5f), width3 + cn.M(3.6f), height2 + cn.M(3.6f), paint11);
                break;
            case 18:
                hbc hbcVar = (hbc) this.c;
                int currentItem = hbcVar.o0.getCurrentItem();
                Paint paint12 = (Paint) this.b;
                int i3 = l8c.mf;
                paint12.setColor(hbcVar.d ? l8c.D0(i3) : hbcVar.getThemedColor(i3));
                while (i < 2) {
                    paint12.setAlpha(i == currentItem ? j38.d4 : j38.K1);
                    canvas2.drawCircle(cn.M((i * 15) + 3), cn.M(4.0f), cn.M(3.0f), paint12);
                    i++;
                }
                break;
            case 19:
                super.onDraw(canvas);
                int save = canvas2.save();
                canvas2.scale(getWidth() / 336.0f, getHeight() / 205.0f);
                ked kedVar = ((oed) this.c).b;
                float[] fArr3 = (float[]) this.b;
                if (kedVar != null) {
                    kedVar.h(canvas2, fArr3);
                } else {
                    canvas2.drawColor(bgd.a(-16216082, fArr3));
                }
                canvas2.restoreToCount(save);
                break;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 15:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), TLObject.FLAG_30));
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
                xn0 xn0Var = (xn0) this.b;
                eb1 eb1Var = xn0Var.d;
                if (xn0Var.g != null && eb1Var.getMeasuredHeight() != 0 && eb1Var.getMeasuredWidth() != 0) {
                    xn0Var.a();
                    xn0Var.q = eb1Var.getMeasuredHeight();
                    xn0Var.r = eb1Var.getMeasuredWidth();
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
                View view = ((yx1) this.c).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 7:
                super.setAlpha(f);
                ((fn5) this.c).d.setAlpha(f);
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
                ((fn5) this.c).d.setScaleX(f);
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
                ((fn5) this.c).d.setScaleY(f);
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
                ((fn5) this.c).d.setTranslationY(f);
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
                View view = ((yx1) this.c).fragmentView;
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
                return ((l4a) this.b) == drawable || super.verifyDrawable(drawable);
            case 15:
                return drawable == ((mw8) this.c) || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override // hg4
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        setVisibility(f > 0.0f ? 0 : 8);
        setAlpha(f);
    }

    @Override // hg4
    public final void v0(float f, int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb1(Context context, hx5 hx5Var) {
        super(context);
        this.a = (byte) 10;
        this.c = new fp0(0, this, m93.h, 380L, true);
        this.b = hx5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb1(Activity activity) {
        super(activity);
        this.a = (byte) 15;
        Paint paint = new Paint(1);
        this.b = paint;
        mw8 mw8Var = new mw8(10);
        this.c = mw8Var;
        paint.setColor(-1);
        paint.setShadowLayer(1.0f, 0.0f, 0.0f, 419430400);
        paint.setStyle(Paint.Style.STROKE);
        mw8Var.setCallback(this);
        mw8Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb1(qs2 qs2Var, Context context) {
        super(context);
        this.a = (byte) 4;
        this.c = qs2Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eb1(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb1(fn5 fn5Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = fn5Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb1(Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = new Paint(2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb1(oed oedVar, Context context) {
        super(context);
        this.a = (byte) 19;
        this.c = oedVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb1(hbc hbcVar, Context context) {
        super(context);
        this.a = (byte) 18;
        this.c = hbcVar;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb1(jn8 jn8Var, Context context) {
        super(context);
        this.a = (byte) 14;
        this.b = new do6();
        this.c = new io(250L, m93.f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb1(yx1 yx1Var, Context context, View view, h8c h8cVar) {
        super(context);
        this.a = (byte) 2;
        this.c = yx1Var;
        xn0 xn0Var = new xn0(view, this, h8cVar);
        this.b = xn0Var;
        xn0Var.p = false;
        xn0Var.n = true;
    }
}
