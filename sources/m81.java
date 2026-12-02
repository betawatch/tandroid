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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class m81 extends View implements y94 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m81(Activity activity) {
        super(activity);
        this.a = (byte) 16;
        Paint paint = new Paint(1);
        this.b = paint;
        ck8 ck8Var = new ck8(10);
        this.c = ck8Var;
        paint.setColor(-1);
        paint.setShadowLayer(1.0f, 0.0f, 0.0f, 419430400);
        paint.setStyle(Paint.Style.STROKE);
        ck8Var.setCallback(this);
        ck8Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    public final boolean a() {
        hl0 hl0Var = (hl0) this.b;
        if (hl0Var.t) {
            return (hl0Var.m == 1.0f || !hl0Var.p) && hl0Var.n && hl0Var.d.getAlpha() == 1.0f && getVisibility() == 0;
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
                ov1 ov1Var = (ov1) this.c;
                int backgroundSizeY = ov1Var.m1.getBackgroundSizeY();
                float x = getX();
                float l7 = ov1Var.l7(this);
                mv1 mv1Var = ov1Var.Da;
                if (mv1Var != null) {
                    mv1Var.c(x, l7, measuredWidth, backgroundSizeY);
                } else {
                    etb.q(x, l7, measuredWidth, backgroundSizeY);
                }
                canvas.drawRoundRect(rectF, gl.M(18.0f), gl.M(18.0f), ov1Var.getThemedPaint("paintChatActionBackground"));
                mv1 mv1Var2 = ov1Var.Da;
                if (mv1Var2 == null ? etb.b1() : mv1Var2.h()) {
                    canvas.drawRoundRect(rectF, gl.M(18.0f), gl.M(18.0f), ov1Var.getThemedPaint("paintChatActionBackgroundDarken"));
                }
                super.dispatchDraw(canvas);
                break;
            case 9:
                ea5 ea5Var = (ea5) this.c;
                float measuredWidth2 = ea5Var.e0.getMeasuredWidth();
                i53 i53Var = ea5Var.d0;
                float measuredWidth3 = (ea5Var.f0.getMeasuredWidth() * i53Var.g) + ((1.0f - i53Var.g) * measuredWidth2);
                canvas.save();
                rf0 rf0Var = (rf0) this.b;
                rf0Var.setBounds(0, 0, gl.M(50.0f) + ((int) measuredWidth3), getMeasuredHeight());
                rf0Var.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 11:
                super.dispatchDraw(canvas);
                ((ActionBarLayout) ((wn5) this.b)).o(canvas, 0);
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
                ((rf0) this.b).setState(getDrawableState());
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
                ((rf0) this.b).jumpToCurrentState();
                break;
            default:
                super.jumpDrawablesToCurrentState();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        m81 m81Var;
        Bitmap[] bitmapArr;
        boolean z;
        View view;
        wn5 wn5Var;
        Canvas canvas2 = canvas;
        int i = 0;
        switch (this.a) {
            case 0:
                super.onDraw(canvas);
                int paddingLeft = getPaddingLeft();
                float width = ((getWidth() - paddingLeft) - getPaddingRight()) / 7.0f;
                while (i < 7) {
                    canvas2.drawText(((String[]) this.b)[i], (width / 2.0f) + (i * width) + paddingLeft, ((getMeasuredHeight() - gl.M(2.0f)) / 2.0f) + gl.M(5.0f), ((x81) this.c).f);
                    i++;
                }
                break;
            case 1:
                Paint paint = (Paint) this.b;
                ui1 ui1Var = (ui1) this.c;
                wb0 wb0Var = ui1Var.f;
                if (wb0Var != null && wb0Var.getImageReceiver().E()) {
                    paint.setAlpha((int) (ui1Var.s.getAlpha() * ui1Var.f.getImageReceiver().i1 * 85.0f));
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
                hl0 hl0Var = (hl0) this.b;
                Paint paint2 = hl0Var.x;
                atb atbVar = hl0Var.y;
                Paint paint3 = hl0Var.w;
                boolean z2 = hl0Var.b;
                View view2 = hl0Var.c;
                m81 m81Var2 = hl0Var.d;
                if (m81Var2 != null) {
                    if (m81Var2.getMeasuredHeight() != 0 || m81Var2.getMeasuredWidth() != 0) {
                        if (z2 && !hl0Var.t && !hl0Var.p) {
                            hl0Var.a();
                            hl0Var.l = false;
                        }
                        Bitmap[] bitmapArr2 = hl0Var.g;
                        if ((bitmapArr2 != null || hl0Var.o) && hl0Var.p) {
                            boolean z3 = hl0Var.n;
                            float f = hl0Var.m;
                            if (z3) {
                                if (f != 1.0f) {
                                    float f2 = f + 0.09f;
                                    hl0Var.m = f2;
                                    if (f2 > 1.0f) {
                                        hl0Var.m = 1.0f;
                                    }
                                    m81Var2.invalidate();
                                }
                            } else if (f != 0.0f) {
                                float f3 = f - 0.09f;
                                hl0Var.m = f3;
                                if (f3 < 0.0f) {
                                    hl0Var.m = 0.0f;
                                }
                                m81Var2.invalidate();
                            }
                        }
                        float f4 = hl0Var.p ? hl0Var.m : 1.0f;
                        if (bitmapArr2 != null || !hl0Var.o) {
                            if (f4 == 1.0f) {
                                canvas2.save();
                                z = z2;
                                view = view2;
                                m81Var = m81Var2;
                                bitmapArr = bitmapArr2;
                            } else {
                                m81Var = m81Var2;
                                bitmapArr = bitmapArr2;
                                z = z2;
                                view = view2;
                                canvas.saveLayerAlpha(0.0f, 0.0f, m81Var2.getMeasuredWidth(), m81Var2.getMeasuredHeight(), (int) (f4 * 255.0f), 31);
                                canvas2 = canvas;
                            }
                            if (bitmapArr != null) {
                                paint3.setAlpha((int) (f4 * 255.0f));
                                if (z) {
                                    canvas2.translate(0.0f, hl0Var.u);
                                }
                                canvas2.save();
                                canvas2.scale(m81Var.getMeasuredWidth() / bitmapArr[1].getWidth(), m81Var.getMeasuredHeight() / bitmapArr[1].getHeight());
                                canvas2.drawBitmap(bitmapArr[1], 0.0f, 0.0f, paint3);
                                canvas2.restore();
                                canvas2.save();
                                if (!z) {
                                    canvas2.translate(0.0f, hl0Var.u);
                                }
                                canvas2.scale(m81Var.getMeasuredWidth() / bitmapArr[0].getWidth(), hl0Var.s / bitmapArr[0].getHeight());
                                canvas2.drawBitmap(bitmapArr[0], 0.0f, 0.0f, paint3);
                                canvas2.restore();
                                hl0Var.t = true;
                                canvas2.drawColor(436207616);
                            }
                            canvas2.restore();
                            if (hl0Var.n && !hl0Var.k) {
                                if (hl0Var.g == null || hl0Var.l) {
                                    hl0Var.k = true;
                                    hl0Var.l = false;
                                    if (hl0Var.e == null) {
                                        hl0Var.e = new Bitmap[2];
                                        hl0Var.j = new Canvas[2];
                                    }
                                    int i2 = 0;
                                    while (i2 < 2) {
                                        if (hl0Var.e[i2] != null && m81Var.getMeasuredWidth() == hl0Var.r && m81Var.getMeasuredHeight() == hl0Var.q) {
                                            hl0Var.e[i2].eraseColor(0);
                                        } else {
                                            int measuredHeight = m81Var.getMeasuredHeight();
                                            int measuredWidth = m81Var.getMeasuredWidth();
                                            int M = gl.M(200.0f) + gl.m;
                                            hl0Var.s = M;
                                            if (i2 == 0) {
                                                measuredHeight = M;
                                            }
                                            try {
                                                hl0Var.e[i2] = Bitmap.createBitmap((int) (measuredWidth / 15.0f), (int) (measuredHeight / 15.0f), Bitmap.Config.ARGB_8888);
                                                hl0Var.j[i2] = new Canvas(hl0Var.e[i2]);
                                            } catch (Exception e) {
                                                zd4.g(e, true);
                                                gl.d3(new rz(hl0Var, (byte) 11));
                                                return;
                                            }
                                        }
                                        if (i2 == 1) {
                                            hl0Var.e[i2].eraseColor(etb.v0(etb.d6, atbVar));
                                        }
                                        hl0Var.j[i2].save();
                                        hl0Var.j[i2].scale(0.06666667f, 0.06666667f, 0.0f, 0.0f);
                                        Drawable background = view.getBackground();
                                        if (background == null) {
                                            background = atbVar instanceof mv1 ? ((mv1) atbVar).l() : etb.s0();
                                        }
                                        View view3 = view;
                                        view3.setTag(67108867, Integer.valueOf(i2));
                                        if (i2 == 0) {
                                            hl0Var.j[i2].translate(0.0f, -hl0Var.u);
                                            view3.draw(hl0Var.j[i2]);
                                        }
                                        if (background != null && i2 == 1) {
                                            Rect bounds = background.getBounds();
                                            background.setBounds(0, 0, view3.getMeasuredWidth(), view3.getMeasuredHeight());
                                            background.draw(hl0Var.j[i2]);
                                            background.setBounds(bounds);
                                            view3.draw(hl0Var.j[i2]);
                                        }
                                        view3.setTag(67108867, null);
                                        hl0Var.j[i2].restore();
                                        i2++;
                                        view = view3;
                                    }
                                    hl0Var.q = m81Var.getMeasuredHeight();
                                    hl0Var.r = m81Var.getMeasuredWidth();
                                    hl0Var.v.b = m81Var.getMeasuredWidth();
                                    hl0Var.v.c = m81Var.getMeasuredHeight();
                                    gl0 gl0Var = hl0Var.v;
                                    if (gl0Var.b != 0 && gl0Var.c != 0) {
                                        aq3 aq3Var = hl0Var.a;
                                        if (aq3Var == null) {
                                            aq3Var = new aq3("blur_thread_" + hl0Var, true);
                                            hl0Var.a = aq3Var;
                                        }
                                        aq3Var.postRunnable(hl0Var.v);
                                        break;
                                    } else {
                                        hl0Var.k = false;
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
                ha2 ha2Var = (ha2) this.c;
                wb0 wb0Var2 = ha2Var.e;
                if (wb0Var2 != null && wb0Var2.getImageReceiver().E()) {
                    paint4.setAlpha((int) (ha2Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint4);
                    break;
                }
                break;
            case 5:
                Paint paint5 = (Paint) this.b;
                ap2 ap2Var = (ap2) this.c;
                ne0 ne0Var = ap2Var.x;
                if (ne0Var != null && ne0Var.getImageReceiver().E()) {
                    paint5.setColor(1426063360);
                    paint5.setAlpha((int) (ap2Var.x.getImageReceiver().i1 * 85.0f));
                    canvas.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), gl.M(20.0f), gl.M(20.0f), paint5);
                    break;
                }
                break;
            case 6:
                Paint paint6 = (Paint) this.b;
                fv2 fv2Var = (fv2) this.c;
                ne0 ne0Var2 = fv2Var.e;
                if (ne0Var2 != null && ne0Var2.getImageReceiver().E()) {
                    paint6.setAlpha((int) (fv2Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint6);
                    break;
                }
                break;
            case 7:
                canvas2.drawColor(855638016);
                fg4 fg4Var = (fg4) this.c;
                FrameLayout frameLayout = fg4Var.a;
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                float[] fArr = fg4Var.E;
                zf4.a(frameLayout, frameLayout2, fArr);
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
                rd5 rd5Var = (rd5) this.c;
                boolean z4 = rd5Var.F;
                float f5 = rd5Var.G;
                if (z4) {
                    if (f5 != 1.0f) {
                        float f6 = f5 + 0.064f;
                        rd5Var.G = f6;
                        if (f6 > 1.0f) {
                            rd5Var.G = 1.0f;
                        }
                        invalidate();
                    }
                } else if (f5 != 0.0f) {
                    float f7 = f5 - 0.064f;
                    rd5Var.G = f7;
                    if (f7 < 0.0f) {
                        rd5Var.G = 0.0f;
                    }
                    invalidate();
                }
                paint7.setColor(yn2.f(rd5Var.G, 1711607061, 1714752530));
                canvas2.drawCircle(getMeasuredWidth() / 2.0f, (getMeasuredHeight() / 2.0f) - gl.M(25.0f), (gl.M(5.0f) * rd5Var.G) + gl.M(35.0f), paint7);
                break;
            case 10:
                Paint paint8 = (Paint) this.b;
                xf5 xf5Var = (xf5) this.c;
                if (xf5Var.d != null && xf5Var.n.getVisibility() == 0 && xf5Var.d.getImageReceiver().E()) {
                    paint8.setAlpha((int) (xf5Var.n.getAlpha() * xf5Var.d.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint8);
                    break;
                }
                break;
            case 12:
                canvas2.drawColor(855638016);
                l86 l86Var = (l86) this.c;
                FrameLayout frameLayout3 = l86Var.n;
                FrameLayout frameLayout4 = (FrameLayout) this.b;
                float[] fArr2 = l86Var.J;
                l86.a(frameLayout3, frameLayout4, fArr2);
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
                    canvas2.translate(m00.c(((Bitmap) this.c).getWidth(), max, width2, 2.0f), m00.c(((Bitmap) this.c).getHeight(), max, height, 2.0f));
                    canvas2.scale(max, max);
                    canvas2.drawBitmap((Bitmap) this.c, 0.0f, 0.0f, (Paint) this.b);
                    canvas2.restore();
                    break;
                }
                break;
            case 14:
                Paint paint9 = (Paint) this.b;
                jj6 jj6Var = (jj6) this.c;
                si1 si1Var = jj6Var.r;
                wb0 wb0Var3 = jj6Var.e;
                if (wb0Var3 != null && si1Var.getVisibility() == 0) {
                    paint9.setAlpha((int) (si1Var.getAlpha() * wb0Var3.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint9);
                    break;
                }
                break;
            case 15:
                ae6 ae6Var = (ae6) this.b;
                super.onDraw(canvas);
                lm lmVar = (lm) this.c;
                lmVar.a = this;
                lmVar.e(false, 0.0f);
                float f8 = lmVar.c;
                if (f8 != 0.0f) {
                    if (f8 != 1.0f) {
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight(), (int) (lmVar.c * 255.0f), 31);
                    } else {
                        canvas2.save();
                    }
                    RectF rectF = gl.P;
                    rectF.set(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight());
                    ae6Var.e(rectF);
                    ae6Var.j(24.0f);
                    ae6Var.g(yn2.o(-1, 20), yn2.o(-1, 50), yn2.o(-1, 50), yn2.o(-1, 70));
                    ae6Var.draw(canvas2);
                    invalidate();
                    canvas2.restore();
                    break;
                }
                break;
            case 16:
                Paint paint10 = (Paint) this.b;
                paint10.setStrokeWidth(gl.O(1.66f));
                canvas2.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, gl.M(10.0f), paint10);
                ck8 ck8Var = (ck8) this.c;
                ck8Var.setBounds(0, 0, gl.M(10.0f), gl.M(10.0f));
                canvas2.save();
                canvas2.translate((getWidth() - gl.M(10.0f)) / 2.0f, (getHeight() - gl.M(10.0f)) / 2.0f);
                ck8Var.draw(canvas2);
                canvas2.restore();
                break;
            case 17:
                if (!((i6a) this.c).R0) {
                    dispatchDraw(canvas);
                    break;
                } else {
                    canvas2.drawColor(etb.v0(etb.G8, (atb) this.b));
                    break;
                }
            case 18:
                uvb uvbVar = (uvb) this.c;
                int currentItem = uvbVar.l0.getCurrentItem();
                Paint paint11 = (Paint) this.b;
                int i3 = etb.sf;
                paint11.setColor(uvbVar.d ? etb.D0(i3) : uvbVar.getThemedColor(i3));
                while (i < 2) {
                    paint11.setAlpha(i == currentItem ? or7.d4 : or7.K1);
                    canvas2.drawCircle(gl.M((i * 15) + 3), gl.M(4.0f), gl.M(3.0f), paint11);
                    i++;
                }
                break;
            case 19:
                Paint paint12 = (Paint) this.b;
                paint12.setColor(etb.w0(null, etb.d6, false));
                int measuredHeight2 = getMeasuredHeight() - gl.M(3.0f);
                canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), measuredHeight2, paint12);
                wn5Var = ((e) ((ucc) this.c)).parentLayout;
                ((ActionBarLayout) wn5Var).o(canvas2, measuredHeight2);
                break;
            case 20:
                super.onDraw(canvas);
                int save = canvas2.save();
                canvas2.scale(getWidth() / 336.0f, getHeight() / 205.0f);
                fwc fwcVar = ((jwc) this.c).b;
                float[] fArr3 = (float[]) this.b;
                if (fwcVar != null) {
                    fwcVar.h(canvas2, fArr3);
                } else {
                    canvas2.drawColor(xxc.a(-16216082, fArr3));
                }
                canvas2.restoreToCount(save);
                break;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(gl.M(56.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(56.0f), TLObject.FLAG_30));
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
                hl0 hl0Var = (hl0) this.b;
                m81 m81Var = hl0Var.d;
                if (hl0Var.g != null && m81Var.getMeasuredHeight() != 0 && m81Var.getMeasuredWidth() != 0) {
                    hl0Var.a();
                    hl0Var.q = m81Var.getMeasuredHeight();
                    hl0Var.r = m81Var.getMeasuredWidth();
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
                View view = ((ov1) this.c).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 8:
                super.setAlpha(f);
                ((rd5) this.c).d.setAlpha(f);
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
                ((rd5) this.c).d.setScaleX(f);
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
                ((rd5) this.c).d.setScaleY(f);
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
                ((rd5) this.c).d.setTranslationY(f);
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
                View view = ((ov1) this.c).fragmentView;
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

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        setVisibility(f > 0.0f ? 0 : 8);
        setAlpha(f);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 9:
                return ((rf0) this.b) == drawable || super.verifyDrawable(drawable);
            case 16:
                return drawable == ((ck8) this.c) || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override // y94
    public final void D(float f, int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m81(Context context, wn5 wn5Var) {
        super(context);
        this.a = (byte) 11;
        this.c = new qm0(0, this, q53.h, 380L, true);
        this.b = wn5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m81(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m81(ap2 ap2Var, Context context) {
        super(context);
        this.a = (byte) 5;
        this.c = ap2Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m81(rd5 rd5Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = rd5Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m81(Context context) {
        super(context);
        this.a = (byte) 13;
        this.b = new Paint(2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m81(jwc jwcVar, Context context) {
        super(context);
        this.a = (byte) 20;
        this.c = jwcVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m81(ucc uccVar, Context context) {
        super(context);
        this.a = (byte) 19;
        this.c = uccVar;
        this.b = new Paint();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m81(uvb uvbVar, Context context) {
        super(context);
        this.a = (byte) 18;
        this.c = uvbVar;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m81(ya8 ya8Var, Context context) {
        super(context);
        this.a = (byte) 15;
        this.b = new ae6();
        this.c = new lm(250L, q53.f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m81(ov1 ov1Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.c = ov1Var;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m81(ov1 ov1Var, Context context, View view, atb atbVar) {
        super(context);
        this.a = (byte) 3;
        this.c = ov1Var;
        hl0 hl0Var = new hl0(view, this, atbVar);
        this.b = hl0Var;
        hl0Var.p = false;
        hl0Var.n = true;
    }
}
