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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class n91 extends View implements qb4 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n91(Context context, int i) {
        super(context);
        this.a = (byte) 17;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint.setColor(gyb.p1(0.13f, i));
        paint2.setColor(i);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(bm.M(1.33f));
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
            case 8:
                td5 td5Var = (td5) this.c;
                float measuredWidth = td5Var.e0.getMeasuredWidth();
                x63 x63Var = td5Var.d0;
                float measuredWidth2 = (td5Var.f0.getMeasuredWidth() * x63Var.g) + ((1.0f - x63Var.g) * measuredWidth);
                canvas.save();
                zv9 zv9Var = (zv9) this.b;
                zv9Var.setBounds(0, 0, bm.M(50.0f) + ((int) measuredWidth2), getMeasuredHeight());
                zv9Var.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 9:
            default:
                super.dispatchDraw(canvas);
                break;
            case 10:
                super.dispatchDraw(canvas);
                ((ActionBarLayout) ((ir5) this.b)).n(canvas, uv7.d4, 0);
                break;
        }
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        switch (this.a) {
            case 8:
                super.drawableStateChanged();
                ((zv9) this.b).setState(getDrawableState());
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
                ((zv9) this.b).jumpToCurrentState();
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
        n91 n91Var;
        Canvas canvas2 = canvas;
        int i = 0;
        switch (this.a) {
            case 0:
                super.onDraw(canvas);
                int paddingLeft = getPaddingLeft();
                float width = ((getWidth() - paddingLeft) - getPaddingRight()) / 7.0f;
                while (i < 7) {
                    canvas2.drawText(((String[]) this.b)[i], (width / 2.0f) + (i * width) + paddingLeft, ((getMeasuredHeight() - bm.M(2.0f)) / 2.0f) + bm.M(5.0f), ((y91) this.c).f);
                    i++;
                }
                break;
            case 1:
                Paint paint = (Paint) this.b;
                sj1 sj1Var = (sj1) this.c;
                vc0 vc0Var = sj1Var.e;
                if (vc0Var != null && vc0Var.getImageReceiver().E()) {
                    paint.setAlpha((int) (sj1Var.r.getAlpha() * sj1Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                    break;
                }
                break;
            case 2:
                gm0 gm0Var = (gm0) this.b;
                Paint paint2 = gm0Var.x;
                cyb cybVar = gm0Var.y;
                Paint paint3 = gm0Var.w;
                boolean z = gm0Var.b;
                View view2 = gm0Var.c;
                n91 n91Var2 = gm0Var.d;
                if (n91Var2 != null) {
                    if (n91Var2.getMeasuredHeight() != 0 || n91Var2.getMeasuredWidth() != 0) {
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
                                    n91Var2.invalidate();
                                }
                            } else if (f2 != 0.0f) {
                                float f4 = f2 - 0.09f;
                                gm0Var.m = f4;
                                if (f4 < 0.0f) {
                                    gm0Var.m = 0.0f;
                                }
                                n91Var2.invalidate();
                            }
                        } else {
                            f = 255.0f;
                        }
                        float f5 = gm0Var.p ? gm0Var.m : 1.0f;
                        if (bitmapArr2 != null || !gm0Var.o) {
                            if (f5 == 1.0f) {
                                canvas2.save();
                                view = view2;
                                n91Var = n91Var2;
                                bitmapArr = bitmapArr2;
                            } else {
                                view = view2;
                                bitmapArr = bitmapArr2;
                                n91Var = n91Var2;
                                canvas.saveLayerAlpha(0.0f, 0.0f, n91Var2.getMeasuredWidth(), n91Var2.getMeasuredHeight(), (int) (f5 * f), 31);
                                canvas2 = canvas;
                            }
                            if (bitmapArr != null) {
                                paint3.setAlpha((int) (f5 * f));
                                if (z) {
                                    canvas2.translate(0.0f, gm0Var.u);
                                }
                                canvas2.save();
                                canvas2.scale(n91Var.getMeasuredWidth() / bitmapArr[1].getWidth(), n91Var.getMeasuredHeight() / bitmapArr[1].getHeight());
                                canvas2.drawBitmap(bitmapArr[1], 0.0f, 0.0f, paint3);
                                canvas2.restore();
                                canvas2.save();
                                if (!z) {
                                    canvas2.translate(0.0f, gm0Var.u);
                                }
                                canvas2.scale(n91Var.getMeasuredWidth() / bitmapArr[0].getWidth(), gm0Var.s / bitmapArr[0].getHeight());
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
                                        if (gm0Var.e[i2] != null && n91Var.getMeasuredWidth() == gm0Var.r && n91Var.getMeasuredHeight() == gm0Var.q) {
                                            gm0Var.e[i2].eraseColor(0);
                                        } else {
                                            int measuredHeight = n91Var.getMeasuredHeight();
                                            int measuredWidth = n91Var.getMeasuredWidth();
                                            int M = bm.M(200.0f) + bm.m;
                                            gm0Var.s = M;
                                            if (i2 == 0) {
                                                measuredHeight = M;
                                            }
                                            try {
                                                gm0Var.e[i2] = Bitmap.createBitmap((int) (measuredWidth / 15.0f), (int) (measuredHeight / 15.0f), Bitmap.Config.ARGB_8888);
                                                gm0Var.j[i2] = new Canvas(gm0Var.e[i2]);
                                            } catch (Exception e) {
                                                cg4.g(e, true);
                                                bm.f3(new uz(gm0Var, (byte) 12));
                                                return;
                                            }
                                        }
                                        if (i2 == 1) {
                                            gm0Var.e[i2].eraseColor(gyb.u0(gyb.X5, cybVar));
                                        }
                                        gm0Var.j[i2].save();
                                        gm0Var.j[i2].scale(0.06666667f, 0.06666667f, 0.0f, 0.0f);
                                        Drawable background = view.getBackground();
                                        if (background == null) {
                                            background = cybVar instanceof ew1 ? ((ew1) cybVar).m() : gyb.q0();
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
                                    gm0Var.q = n91Var.getMeasuredHeight();
                                    gm0Var.r = n91Var.getMeasuredWidth();
                                    gm0Var.v.b = n91Var.getMeasuredWidth();
                                    gm0Var.v.c = n91Var.getMeasuredHeight();
                                    fm0 fm0Var = gm0Var.v;
                                    if (fm0Var.b != 0 && fm0Var.c != 0) {
                                        ur3 ur3Var = gm0Var.a;
                                        if (ur3Var == null) {
                                            ur3Var = new ur3("blur_thread_" + gm0Var, true);
                                            gm0Var.a = ur3Var;
                                        }
                                        ur3Var.postRunnable(gm0Var.v);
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
            case 3:
                Paint paint4 = (Paint) this.b;
                fb2 fb2Var = (fb2) this.c;
                vc0 vc0Var2 = fb2Var.e;
                if (vc0Var2 != null && vc0Var2.getImageReceiver().E()) {
                    paint4.setAlpha((int) (fb2Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint4);
                    break;
                }
                break;
            case 4:
                Paint paint5 = (Paint) this.b;
                iq2 iq2Var = (iq2) this.c;
                mf0 mf0Var = iq2Var.x;
                if (mf0Var != null && mf0Var.getImageReceiver().E()) {
                    paint5.setColor(1426063360);
                    paint5.setAlpha((int) (iq2Var.x.getImageReceiver().i1 * 85.0f));
                    canvas.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), bm.M(20.0f), bm.M(20.0f), paint5);
                    break;
                }
                break;
            case 5:
                Paint paint6 = (Paint) this.b;
                tw2 tw2Var = (tw2) this.c;
                mf0 mf0Var2 = tw2Var.e;
                if (mf0Var2 != null && mf0Var2.getImageReceiver().E()) {
                    paint6.setAlpha((int) (tw2Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint6);
                    break;
                }
                break;
            case 6:
                canvas2.drawColor(855638016);
                ii4 ii4Var = (ii4) this.c;
                FrameLayout frameLayout = ii4Var.a;
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                float[] fArr = ii4Var.E;
                ci4.a(frameLayout, frameLayout2, fArr);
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
                fh5 fh5Var = (fh5) this.c;
                boolean z3 = fh5Var.F;
                float f6 = fh5Var.G;
                if (z3) {
                    if (f6 != 1.0f) {
                        float f7 = f6 + 0.064f;
                        fh5Var.G = f7;
                        if (f7 > 1.0f) {
                            fh5Var.G = 1.0f;
                        }
                        invalidate();
                    }
                } else if (f6 != 0.0f) {
                    float f8 = f6 - 0.064f;
                    fh5Var.G = f8;
                    if (f8 < 0.0f) {
                        fh5Var.G = 0.0f;
                    }
                    invalidate();
                }
                paint7.setColor(hp2.f(fh5Var.G, 1711607061, 1714752530));
                canvas2.drawCircle(getMeasuredWidth() / 2.0f, (getMeasuredHeight() / 2.0f) - bm.M(25.0f), (bm.M(5.0f) * fh5Var.G) + bm.M(35.0f), paint7);
                break;
            case 8:
            case 10:
            default:
                super.onDraw(canvas);
                break;
            case 9:
                Paint paint8 = (Paint) this.b;
                jj5 jj5Var = (jj5) this.c;
                if (jj5Var.d != null && jj5Var.n.getVisibility() == 0 && jj5Var.d.getImageReceiver().E()) {
                    paint8.setAlpha((int) (jj5Var.n.getAlpha() * jj5Var.d.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint8);
                    break;
                }
                break;
            case 11:
                canvas2.drawColor(855638016);
                cc6 cc6Var = (cc6) this.c;
                FrameLayout frameLayout3 = cc6Var.n;
                FrameLayout frameLayout4 = (FrameLayout) this.b;
                float[] fArr2 = cc6Var.J;
                cc6.a(frameLayout3, frameLayout4, fArr2);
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
                    canvas2.translate(o40.c(((Bitmap) this.c).getWidth(), max, width2, 2.0f), o40.c(((Bitmap) this.c).getHeight(), max, height, 2.0f));
                    canvas2.scale(max, max);
                    canvas2.drawBitmap((Bitmap) this.c, 0.0f, 0.0f, (Paint) this.b);
                    canvas2.restore();
                    break;
                }
                break;
            case 13:
                Paint paint9 = (Paint) this.b;
                an6 an6Var = (an6) this.c;
                pj1 pj1Var = an6Var.r;
                vc0 vc0Var3 = an6Var.e;
                if (vc0Var3 != null && pj1Var.getVisibility() == 0) {
                    paint9.setAlpha((int) (pj1Var.getAlpha() * vc0Var3.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint9);
                    break;
                }
                break;
            case 14:
                qh6 qh6Var = (qh6) this.b;
                super.onDraw(canvas);
                gn gnVar = (gn) this.c;
                gnVar.a = this;
                gnVar.e(false, 0.0f);
                float f9 = gnVar.c;
                if (f9 != 0.0f) {
                    if (f9 != 1.0f) {
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight(), (int) (gnVar.c * 255.0f), 31);
                    } else {
                        canvas2.save();
                    }
                    RectF rectF = bm.P;
                    rectF.set(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight());
                    qh6Var.f(rectF);
                    qh6Var.k(24.0f);
                    qh6Var.h(hp2.o(-1, 20), hp2.o(-1, 50), hp2.o(-1, 50), hp2.o(-1, 70));
                    qh6Var.draw(canvas2);
                    invalidate();
                    canvas2.restore();
                    break;
                }
                break;
            case 15:
                Paint paint10 = (Paint) this.b;
                paint10.setStrokeWidth(bm.O(1.66f));
                canvas2.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, bm.M(10.0f), paint10);
                jo8 jo8Var = (jo8) this.c;
                jo8Var.setBounds(0, 0, bm.M(10.0f), bm.M(10.0f));
                canvas2.save();
                canvas2.translate((getWidth() - bm.M(10.0f)) / 2.0f, (getHeight() - bm.M(10.0f)) / 2.0f);
                jo8Var.draw(canvas2);
                canvas2.restore();
                break;
            case 16:
                if (!((paa) this.c).R0) {
                    dispatchDraw(canvas);
                    break;
                } else {
                    canvas2.drawColor(gyb.u0(gyb.A8, (cyb) this.b));
                    break;
                }
            case 17:
                float width3 = getWidth() / 2.0f;
                float height2 = getHeight() / 2.0f;
                canvas2.drawCircle(width3, height2, bm.M(10.5f), (Paint) this.b);
                float M2 = width3 - bm.M(0.9f);
                float M3 = height2 - bm.M(0.9f);
                float M4 = bm.M(3.1f);
                Paint paint11 = (Paint) this.c;
                canvas2.drawCircle(M2, M3, M4, paint11);
                float f10 = M4 * 0.70710677f;
                canvas2.drawLine(M2 + f10 + bm.M(0.5f), M3 + f10 + bm.M(0.5f), width3 + bm.M(3.6f), height2 + bm.M(3.6f), paint11);
                break;
            case 18:
                a1c a1cVar = (a1c) this.c;
                int currentItem = a1cVar.l0.getCurrentItem();
                Paint paint12 = (Paint) this.b;
                int i3 = gyb.mf;
                paint12.setColor(a1cVar.d ? gyb.C0(i3) : a1cVar.getThemedColor(i3));
                while (i < 2) {
                    paint12.setAlpha(i == currentItem ? uv7.d4 : uv7.K1);
                    canvas2.drawCircle(bm.M((i * 15) + 3), bm.M(4.0f), bm.M(3.0f), paint12);
                    i++;
                }
                break;
            case 19:
                super.onDraw(canvas);
                int save = canvas2.save();
                canvas2.scale(getWidth() / 336.0f, getHeight() / 205.0f);
                o1d o1dVar = ((s1d) this.c).b;
                float[] fArr3 = (float[]) this.b;
                if (o1dVar != null) {
                    o1dVar.h(canvas2, fArr3);
                } else {
                    canvas2.drawColor(g3d.a(-16216082, fArr3));
                }
                canvas2.restoreToCount(save);
                break;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 15:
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
            case 2:
                super.onSizeChanged(i, i2, i3, i4);
                gm0 gm0Var = (gm0) this.b;
                n91 n91Var = gm0Var.d;
                if (gm0Var.g != null && n91Var.getMeasuredHeight() != 0 && n91Var.getMeasuredWidth() != 0) {
                    gm0Var.a();
                    gm0Var.q = n91Var.getMeasuredHeight();
                    gm0Var.r = n91Var.getMeasuredWidth();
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
                View view = ((gw1) this.c).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 7:
                super.setAlpha(f);
                ((fh5) this.c).d.setAlpha(f);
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
                ((fh5) this.c).d.setScaleX(f);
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
                ((fh5) this.c).d.setScaleY(f);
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
                ((fh5) this.c).d.setTranslationY(f);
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
                View view = ((gw1) this.c).fragmentView;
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

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        setVisibility(f > 0.0f ? 0 : 8);
        setAlpha(f);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 8:
                return ((zv9) this.b) == drawable || super.verifyDrawable(drawable);
            case 15:
                return drawable == ((jo8) this.c) || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override // qb4
    public final void E(float f, int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n91(Context context, ir5 ir5Var) {
        super(context);
        this.a = (byte) 10;
        this.c = new on0(0, this, f73.h, 380L, true);
        this.b = ir5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n91(Activity activity) {
        super(activity);
        this.a = (byte) 15;
        Paint paint = new Paint(1);
        this.b = paint;
        jo8 jo8Var = new jo8(10);
        this.c = jo8Var;
        paint.setColor(-1);
        paint.setShadowLayer(1.0f, 0.0f, 0.0f, 419430400);
        paint.setStyle(Paint.Style.STROKE);
        jo8Var.setCallback(this);
        jo8Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n91(iq2 iq2Var, Context context) {
        super(context);
        this.a = (byte) 4;
        this.c = iq2Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n91(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n91(fh5 fh5Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = fh5Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n91(Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = new Paint(2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n91(s1d s1dVar, Context context) {
        super(context);
        this.a = (byte) 19;
        this.c = s1dVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n91(a1c a1cVar, Context context) {
        super(context);
        this.a = (byte) 18;
        this.c = a1cVar;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n91(hf8 hf8Var, Context context) {
        super(context);
        this.a = (byte) 14;
        this.b = new qh6();
        this.c = new gn(250L, f73.f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n91(gw1 gw1Var, Context context, View view, cyb cybVar) {
        super(context);
        this.a = (byte) 2;
        this.c = gw1Var;
        gm0 gm0Var = new gm0(view, this, cybVar);
        this.b = gm0Var;
        gm0Var.p = false;
        gm0Var.n = true;
    }
}
