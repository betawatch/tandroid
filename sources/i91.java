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
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class i91 extends View implements ka4 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i91(ug6 ug6Var, Context context) {
        super(context);
        this.a = (byte) 13;
        this.b = getContext().getResources().getDrawable(R.drawable.map_pin_photo).mutate();
        nd0 nd0Var = new nd0((wue) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        nd0Var.p(ug6Var.getUserConfig().f());
        imageReceiver.S(ug6Var.getUserConfig().f(), nd0Var, null);
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        setVisibility(f > 0.0f ? 0 : 8);
        setAlpha(f);
    }

    public final boolean a() {
        rm0 rm0Var = (rm0) this.b;
        if (rm0Var.t) {
            return (rm0Var.m == 1.0f || !rm0Var.p) && rm0Var.n && rm0Var.d.getAlpha() == 1.0f && getVisibility() == 0;
        }
        return false;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                dc5 dc5Var = (dc5) this.c;
                float measuredWidth = dc5Var.h0.getMeasuredWidth();
                l43 l43Var = dc5Var.g0;
                float measuredWidth2 = (dc5Var.i0.getMeasuredWidth() * l43Var.g) + ((1.0f - l43Var.g) * measuredWidth);
                canvas.save();
                rq9 rq9Var = (rq9) this.b;
                rq9Var.setBounds(0, 0, pm.M(50.0f) + ((int) measuredWidth2), getMeasuredHeight());
                rq9Var.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 10:
                super.dispatchDraw(canvas);
                ((ActionBarLayout) ((fo5) this.b)).o(canvas, ws7.d4, 0);
                break;
            case 13:
                Drawable drawable = (Drawable) this.b;
                drawable.setBounds(0, 0, pm.M(62.0f), pm.M(85.0f));
                drawable.draw(canvas);
                ImageReceiver imageReceiver = (ImageReceiver) this.c;
                imageReceiver.o0(pm.M(62.0f));
                imageReceiver.g0(pm.M(6.0f), pm.M(6.0f), pm.M(50.0f), pm.M(50.0f));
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
                ((rq9) this.b).setState(getDrawableState());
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
                ((rq9) this.b).jumpToCurrentState();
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
        i91 i91Var;
        Canvas canvas2 = canvas;
        int i = 0;
        switch (this.a) {
            case 0:
                super.onDraw(canvas);
                int paddingLeft = getPaddingLeft();
                float width = ((getWidth() - paddingLeft) - getPaddingRight()) / 7.0f;
                while (i < 7) {
                    canvas2.drawText(((String[]) this.b)[i], (width / 2.0f) + (i * width) + paddingLeft, ((getMeasuredHeight() - pm.M(2.0f)) / 2.0f) + pm.M(5.0f), ((q91) this.c).f);
                    i++;
                }
                break;
            case 1:
                Paint paint = (Paint) this.b;
                ej1 ej1Var = (ej1) this.c;
                jd0 jd0Var = ej1Var.e;
                if (jd0Var != null && jd0Var.getImageReceiver().D()) {
                    paint.setAlpha((int) (ej1Var.r.getAlpha() * ej1Var.e.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                    break;
                }
                break;
            case 2:
                rm0 rm0Var = (rm0) this.b;
                Paint paint2 = rm0Var.x;
                wue wueVar = rm0Var.y;
                Paint paint3 = rm0Var.w;
                boolean z = rm0Var.b;
                View view2 = rm0Var.c;
                i91 i91Var2 = rm0Var.d;
                if (i91Var2 != null) {
                    if (i91Var2.getMeasuredHeight() != 0 || i91Var2.getMeasuredWidth() != 0) {
                        if (z && !rm0Var.t && !rm0Var.p) {
                            rm0Var.a();
                            rm0Var.l = false;
                        }
                        Bitmap[] bitmapArr2 = rm0Var.g;
                        if ((bitmapArr2 != null || rm0Var.o) && rm0Var.p) {
                            boolean z2 = rm0Var.n;
                            f = 255.0f;
                            float f2 = rm0Var.m;
                            if (z2) {
                                if (f2 != 1.0f) {
                                    float f3 = f2 + 0.09f;
                                    rm0Var.m = f3;
                                    if (f3 > 1.0f) {
                                        rm0Var.m = 1.0f;
                                    }
                                    i91Var2.invalidate();
                                }
                            } else if (f2 != 0.0f) {
                                float f4 = f2 - 0.09f;
                                rm0Var.m = f4;
                                if (f4 < 0.0f) {
                                    rm0Var.m = 0.0f;
                                }
                                i91Var2.invalidate();
                            }
                        } else {
                            f = 255.0f;
                        }
                        float f5 = rm0Var.p ? rm0Var.m : 1.0f;
                        if (bitmapArr2 != null || !rm0Var.o) {
                            if (f5 == 1.0f) {
                                canvas2.save();
                                view = view2;
                                i91Var = i91Var2;
                                bitmapArr = bitmapArr2;
                            } else {
                                view = view2;
                                bitmapArr = bitmapArr2;
                                i91Var = i91Var2;
                                canvas.saveLayerAlpha(0.0f, 0.0f, i91Var2.getMeasuredWidth(), i91Var2.getMeasuredHeight(), (int) (f5 * f), 31);
                                canvas2 = canvas;
                            }
                            if (bitmapArr != null) {
                                paint3.setAlpha((int) (f5 * f));
                                if (z) {
                                    canvas2.translate(0.0f, rm0Var.u);
                                }
                                canvas2.save();
                                canvas2.scale(i91Var.getMeasuredWidth() / bitmapArr[1].getWidth(), i91Var.getMeasuredHeight() / bitmapArr[1].getHeight());
                                canvas2.drawBitmap(bitmapArr[1], 0.0f, 0.0f, paint3);
                                canvas2.restore();
                                canvas2.save();
                                if (!z) {
                                    canvas2.translate(0.0f, rm0Var.u);
                                }
                                canvas2.scale(i91Var.getMeasuredWidth() / bitmapArr[0].getWidth(), rm0Var.s / bitmapArr[0].getHeight());
                                canvas2.drawBitmap(bitmapArr[0], 0.0f, 0.0f, paint3);
                                canvas2.restore();
                                rm0Var.t = true;
                                canvas2.drawColor(436207616);
                            }
                            canvas2.restore();
                            if (rm0Var.n && !rm0Var.k) {
                                if (rm0Var.g == null || rm0Var.l) {
                                    rm0Var.k = true;
                                    rm0Var.l = false;
                                    if (rm0Var.e == null) {
                                        rm0Var.e = new Bitmap[2];
                                        rm0Var.j = new Canvas[2];
                                    }
                                    int i2 = 0;
                                    while (i2 < 2) {
                                        if (rm0Var.e[i2] != null && i91Var.getMeasuredWidth() == rm0Var.r && i91Var.getMeasuredHeight() == rm0Var.q) {
                                            rm0Var.e[i2].eraseColor(0);
                                        } else {
                                            int measuredHeight = i91Var.getMeasuredHeight();
                                            int measuredWidth = i91Var.getMeasuredWidth();
                                            int M = pm.M(200.0f) + pm.m;
                                            rm0Var.s = M;
                                            if (i2 == 0) {
                                                measuredHeight = M;
                                            }
                                            try {
                                                rm0Var.e[i2] = Bitmap.createBitmap((int) (measuredWidth / 15.0f), (int) (measuredHeight / 15.0f), Bitmap.Config.ARGB_8888);
                                                rm0Var.j[i2] = new Canvas(rm0Var.e[i2]);
                                            } catch (Exception e) {
                                                qe4.g(e, true);
                                                pm.h3(new mz(rm0Var, (byte) 13));
                                                return;
                                            }
                                        }
                                        if (i2 == 1) {
                                            rm0Var.e[i2].eraseColor(ave.u0(ave.X5, wueVar));
                                        }
                                        rm0Var.j[i2].save();
                                        rm0Var.j[i2].scale(0.06666667f, 0.06666667f, 0.0f, 0.0f);
                                        Drawable background = view.getBackground();
                                        if (background == null) {
                                            background = wueVar instanceof uu1 ? ((uu1) wueVar).m() : ave.r0();
                                        }
                                        View view3 = view;
                                        view3.setTag(67108867, Integer.valueOf(i2));
                                        if (i2 == 0) {
                                            rm0Var.j[i2].translate(0.0f, -rm0Var.u);
                                            view3.draw(rm0Var.j[i2]);
                                        }
                                        if (background != null && i2 == 1) {
                                            Rect bounds = background.getBounds();
                                            background.setBounds(0, 0, view3.getMeasuredWidth(), view3.getMeasuredHeight());
                                            background.draw(rm0Var.j[i2]);
                                            background.setBounds(bounds);
                                            view3.draw(rm0Var.j[i2]);
                                        }
                                        view3.setTag(67108867, null);
                                        rm0Var.j[i2].restore();
                                        i2++;
                                        view = view3;
                                    }
                                    rm0Var.q = i91Var.getMeasuredHeight();
                                    rm0Var.r = i91Var.getMeasuredWidth();
                                    rm0Var.v.b = i91Var.getMeasuredWidth();
                                    rm0Var.v.c = i91Var.getMeasuredHeight();
                                    qm0 qm0Var = rm0Var.v;
                                    if (qm0Var.b != 0 && qm0Var.c != 0) {
                                        uq3 uq3Var = rm0Var.a;
                                        if (uq3Var == null) {
                                            uq3Var = new uq3("blur_thread_" + rm0Var, true);
                                            rm0Var.a = uq3Var;
                                        }
                                        uq3Var.postRunnable(rm0Var.v);
                                        break;
                                    } else {
                                        rm0Var.k = false;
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
                u92 u92Var = (u92) this.c;
                jd0 jd0Var2 = u92Var.e;
                if (jd0Var2 != null && jd0Var2.getImageReceiver().D()) {
                    paint4.setAlpha((int) (u92Var.e.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint4);
                    break;
                }
                break;
            case 4:
                Paint paint5 = (Paint) this.b;
                go2 go2Var = (go2) this.c;
                wf0 wf0Var = go2Var.x;
                if (wf0Var != null && wf0Var.getImageReceiver().D()) {
                    paint5.setColor(1426063360);
                    paint5.setAlpha((int) (go2Var.x.getImageReceiver().l1 * 85.0f));
                    canvas.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), pm.M(20.0f), pm.M(20.0f), paint5);
                    break;
                }
                break;
            case 5:
                Paint paint6 = (Paint) this.b;
                nu2 nu2Var = (nu2) this.c;
                wf0 wf0Var2 = nu2Var.e;
                if (wf0Var2 != null && wf0Var2.getImageReceiver().D()) {
                    paint6.setAlpha((int) (nu2Var.e.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint6);
                    break;
                }
                break;
            case 6:
                canvas2.drawColor(855638016);
                yg4 yg4Var = (yg4) this.c;
                FrameLayout frameLayout = yg4Var.a;
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                float[] fArr = yg4Var.H;
                yg4.a(frameLayout, frameLayout2, fArr);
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
                we5 we5Var = (we5) this.c;
                boolean z3 = we5Var.I;
                float f6 = we5Var.J;
                if (z3) {
                    if (f6 != 1.0f) {
                        float f7 = f6 + 0.064f;
                        we5Var.J = f7;
                        if (f7 > 1.0f) {
                            we5Var.J = 1.0f;
                        }
                        invalidate();
                    }
                } else if (f6 != 0.0f) {
                    float f8 = f6 - 0.064f;
                    we5Var.J = f8;
                    if (f8 < 0.0f) {
                        we5Var.J = 0.0f;
                    }
                    invalidate();
                }
                paint7.setColor(en2.f(we5Var.J, 1711607061, 1714752530));
                canvas2.drawCircle(getMeasuredWidth() / 2.0f, (getMeasuredHeight() / 2.0f) - pm.M(25.0f), (pm.M(5.0f) * we5Var.J) + pm.M(35.0f), paint7);
                break;
            case 8:
            case 10:
            case 13:
            case 20:
            default:
                super.onDraw(canvas);
                break;
            case 9:
                Paint paint8 = (Paint) this.b;
                qg5 qg5Var = (qg5) this.c;
                if (qg5Var.d != null && qg5Var.n.getVisibility() == 0 && qg5Var.d.getImageReceiver().D()) {
                    paint8.setAlpha((int) (qg5Var.n.getAlpha() * qg5Var.d.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint8);
                    break;
                }
                break;
            case 11:
                canvas2.drawColor(855638016);
                w86 w86Var = (w86) this.c;
                FrameLayout frameLayout3 = w86Var.n;
                FrameLayout frameLayout4 = (FrameLayout) this.b;
                float[] fArr2 = w86Var.M;
                w86.a(frameLayout3, frameLayout4, fArr2);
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
                    canvas2.translate(c50.c(((Bitmap) this.c).getWidth(), max, width2, 2.0f), c50.c(((Bitmap) this.c).getHeight(), max, height, 2.0f));
                    canvas2.scale(max, max);
                    canvas2.drawBitmap((Bitmap) this.c, 0.0f, 0.0f, (Paint) this.b);
                    canvas2.restore();
                    break;
                }
                break;
            case 14:
                Paint paint9 = (Paint) this.b;
                gk6 gk6Var = (gk6) this.c;
                bj1 bj1Var = gk6Var.r;
                jd0 jd0Var3 = gk6Var.e;
                if (jd0Var3 != null && bj1Var.getVisibility() == 0) {
                    paint9.setAlpha((int) (bj1Var.getAlpha() * jd0Var3.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint9);
                    break;
                }
                break;
            case 15:
                ge6 ge6Var = (ge6) this.b;
                super.onDraw(canvas);
                un unVar = (un) this.c;
                unVar.a = this;
                unVar.f(false, 0.0f);
                float f9 = unVar.c;
                if (f9 != 0.0f) {
                    if (f9 != 1.0f) {
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight(), (int) (unVar.c * 255.0f), 31);
                    } else {
                        canvas2.save();
                    }
                    RectF rectF = pm.P;
                    rectF.set(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight());
                    ge6Var.e(rectF);
                    ge6Var.j(24.0f);
                    ge6Var.g(en2.p(-1, 20), en2.p(-1, 50), en2.p(-1, 50), en2.p(-1, 70));
                    ge6Var.draw(canvas2);
                    invalidate();
                    canvas2.restore();
                    break;
                }
                break;
            case 16:
                Paint paint10 = (Paint) this.b;
                paint10.setStrokeWidth(pm.O(1.66f));
                canvas2.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, pm.M(10.0f), paint10);
                vk8 vk8Var = (vk8) this.c;
                vk8Var.setBounds(0, 0, pm.M(10.0f), pm.M(10.0f));
                canvas2.save();
                canvas2.translate((getWidth() - pm.M(10.0f)) / 2.0f, (getHeight() - pm.M(10.0f)) / 2.0f);
                vk8Var.draw(canvas2);
                canvas2.restore();
                break;
            case 17:
                if (!((q5a) this.c).U0) {
                    dispatchDraw(canvas);
                    break;
                } else {
                    canvas2.drawColor(ave.u0(ave.A8, (wue) this.b));
                    break;
                }
            case 18:
                float width3 = getWidth() / 2.0f;
                float height2 = getHeight() / 2.0f;
                canvas2.drawCircle(width3, height2, pm.M(10.5f), (Paint) this.b);
                float M2 = width3 - pm.M(0.9f);
                float M3 = height2 - pm.M(0.9f);
                float M4 = pm.M(3.1f);
                Paint paint11 = (Paint) this.c;
                canvas2.drawCircle(M2, M3, M4, paint11);
                float f10 = M4 * 0.70710677f;
                canvas2.drawLine(M2 + f10 + pm.M(0.5f), M3 + f10 + pm.M(0.5f), width3 + pm.M(3.6f), height2 + pm.M(3.6f), paint11);
                break;
            case 19:
                kxe kxeVar = (kxe) this.c;
                int currentItem = kxeVar.o0.getCurrentItem();
                Paint paint12 = (Paint) this.b;
                int i3 = ave.mf;
                paint12.setColor(kxeVar.d ? ave.D0(i3) : kxeVar.getThemedColor(i3));
                while (i < 2) {
                    paint12.setAlpha(i == currentItem ? ws7.d4 : ws7.K1);
                    canvas2.drawCircle(pm.M((i * 15) + 3), pm.M(4.0f), pm.M(3.0f), paint12);
                    i++;
                }
                break;
            case 21:
                super.onDraw(canvas);
                int save = canvas2.save();
                canvas2.scale(getWidth() / 336.0f, getHeight() / 205.0f);
                yzf yzfVar = ((c0g) this.c).b;
                float[] fArr3 = (float[]) this.b;
                if (yzfVar != null) {
                    yzfVar.h(canvas2, fArr3);
                } else {
                    canvas2.drawColor(p1g.a(-16216082, fArr3));
                }
                canvas2.restoreToCount(save);
                break;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 13:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.M(62.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(85.0f), TLObject.FLAG_30));
                break;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.M(56.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(56.0f), TLObject.FLAG_30));
                break;
            case 20:
                HashMap hashMap = (HashMap) this.b;
                l6f l6fVar = (l6f) ((i93) this.c).e;
                int size = View.MeasureSpec.getSize(i);
                int M = pm.M(64.0f);
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < l6fVar.b.size(); i5++) {
                    if (l6fVar.b.get(i5) != null && ((g6f) l6fVar.b.get(i5)).c != null) {
                        String str = ((g6f) l6fVar.b.get(i5)).c.title;
                        Boolean bool = (Boolean) hashMap.get(str);
                        if (bool == null) {
                            bool = Boolean.valueOf(ave.y0[0].measureText(str) <= ((float) (((size - pm.M(rf6.a0 ? 18.0f : (l6fVar.isInPreviewMode() ? 11 : 50) + 4)) - (rf6.a0 ? pm.M((l6fVar.isInPreviewMode() ? 11 : 50) + 13) : pm.M(22.0f))) - ((int) Math.ceil((double) ave.F0.measureText("00:00"))))));
                            hashMap.put(str, bool);
                        }
                        int M2 = pm.M((!bool.booleanValue() ? 20 : 0) + 64);
                        if (((g6f) l6fVar.b.get(i5)).c.id == 1) {
                            M = M2;
                        }
                        if (((g6f) l6fVar.b.get(i5)).c.hidden) {
                            i3++;
                        }
                        i4 += M2;
                    }
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3 > 0 ? (((l6fVar.R.getMeasuredHeight() - l6fVar.R.getPaddingTop()) - l6fVar.R.getPaddingBottom()) - i4) + M : 0), TLObject.FLAG_30));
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
                rm0 rm0Var = (rm0) this.b;
                i91 i91Var = rm0Var.d;
                if (rm0Var.g != null && i91Var.getMeasuredHeight() != 0 && i91Var.getMeasuredWidth() != 0) {
                    rm0Var.a();
                    rm0Var.q = i91Var.getMeasuredHeight();
                    rm0Var.r = i91Var.getMeasuredWidth();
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
                View view = ((wu1) this.c).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 7:
                super.setAlpha(f);
                ((we5) this.c).d.setAlpha(f);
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
                ((we5) this.c).d.setScaleX(f);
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
                ((we5) this.c).d.setScaleY(f);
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
                ((we5) this.c).d.setTranslationY(f);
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
                View view = ((wu1) this.c).fragmentView;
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
                return ((rq9) this.b) == drawable || super.verifyDrawable(drawable);
            case 16:
                return drawable == ((vk8) this.c) || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override // ka4
    public final void G0(float f, int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i91(Context context, fo5 fo5Var) {
        super(context);
        this.a = (byte) 10;
        this.c = new zn0(0, this, t43.h, 380L, true);
        this.b = fo5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i91(Activity activity) {
        super(activity);
        this.a = (byte) 16;
        Paint paint = new Paint(1);
        this.b = paint;
        vk8 vk8Var = new vk8(10);
        this.c = vk8Var;
        paint.setColor(-1);
        paint.setShadowLayer(1.0f, 0.0f, 0.0f, 419430400);
        paint.setStyle(Paint.Style.STROKE);
        vk8Var.setCallback(this);
        vk8Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i91(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i91(go2 go2Var, Context context) {
        super(context);
        this.a = (byte) 4;
        this.c = go2Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i91(Context context, int i) {
        super(context);
        this.a = (byte) 18;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint.setColor(ave.q1(0.13f, i));
        paint2.setColor(i);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(pm.M(1.33f));
        paint2.setStrokeCap(Paint.Cap.ROUND);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i91(we5 we5Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = we5Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i91(Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = new Paint(2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i91(c0g c0gVar, Context context) {
        super(context);
        this.a = (byte) 21;
        this.c = c0gVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i91(kxe kxeVar, Context context) {
        super(context);
        this.a = (byte) 19;
        this.c = kxeVar;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i91(i93 i93Var, Activity activity) {
        super(activity);
        this.a = (byte) 20;
        this.c = i93Var;
        this.b = new HashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i91(xb8 xb8Var, Context context) {
        super(context);
        this.a = (byte) 15;
        this.b = new ge6();
        this.c = new un(250L, t43.f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i91(wu1 wu1Var, Context context, View view, wue wueVar) {
        super(context);
        this.a = (byte) 2;
        this.c = wu1Var;
        rm0 rm0Var = new rm0(view, this, wueVar);
        this.b = rm0Var;
        rm0Var.p = false;
        rm0Var.n = true;
    }
}
