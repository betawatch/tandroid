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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c91 extends View implements s84 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c91(pe6 pe6Var, Context context) {
        super(context);
        this.a = (byte) 13;
        this.b = getContext().getResources().getDrawable(R.drawable.map_pin_photo).mutate();
        md0 md0Var = new md0((ave) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        md0Var.p(pe6Var.getUserConfig().f());
        imageReceiver.S(pe6Var.getUserConfig().f(), md0Var, null);
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        setVisibility(f > 0.0f ? 0 : 8);
        setAlpha(f);
    }

    public final boolean a() {
        om0 om0Var = (om0) this.b;
        if (om0Var.t) {
            return (om0Var.m == 1.0f || !om0Var.p) && om0Var.n && om0Var.d.getAlpha() == 1.0f && getVisibility() == 0;
        }
        return false;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                ha5 ha5Var = (ha5) this.c;
                float measuredWidth = ha5Var.h0.getMeasuredWidth();
                i33 i33Var = ha5Var.g0;
                float measuredWidth2 = (ha5Var.i0.getMeasuredWidth() * i33Var.g) + ((1.0f - i33Var.g) * measuredWidth);
                canvas.save();
                km9 km9Var = (km9) this.b;
                km9Var.setBounds(0, 0, pm.M(50.0f) + ((int) measuredWidth2), getMeasuredHeight());
                km9Var.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 10:
                super.dispatchDraw(canvas);
                ((ActionBarLayout) ((hm5) this.b)).o(canvas, jq7.d4, 0);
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
                ((km9) this.b).setState(getDrawableState());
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
                ((km9) this.b).jumpToCurrentState();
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
        c91 c91Var;
        Canvas canvas2 = canvas;
        int i = 0;
        switch (this.a) {
            case 0:
                super.onDraw(canvas);
                int paddingLeft = getPaddingLeft();
                float width = ((getWidth() - paddingLeft) - getPaddingRight()) / 7.0f;
                while (i < 7) {
                    canvas2.drawText(((String[]) this.b)[i], (width / 2.0f) + (i * width) + paddingLeft, ((getMeasuredHeight() - pm.M(2.0f)) / 2.0f) + pm.M(5.0f), ((k91) this.c).f);
                    i++;
                }
                break;
            case 1:
                Paint paint = (Paint) this.b;
                xi1 xi1Var = (xi1) this.c;
                id0 id0Var = xi1Var.e;
                if (id0Var != null && id0Var.getImageReceiver().D()) {
                    paint.setAlpha((int) (xi1Var.r.getAlpha() * xi1Var.e.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                    break;
                }
                break;
            case 2:
                om0 om0Var = (om0) this.b;
                Paint paint2 = om0Var.x;
                ave aveVar = om0Var.y;
                Paint paint3 = om0Var.w;
                boolean z = om0Var.b;
                View view2 = om0Var.c;
                c91 c91Var2 = om0Var.d;
                if (c91Var2 != null) {
                    if (c91Var2.getMeasuredHeight() != 0 || c91Var2.getMeasuredWidth() != 0) {
                        if (z && !om0Var.t && !om0Var.p) {
                            om0Var.a();
                            om0Var.l = false;
                        }
                        Bitmap[] bitmapArr2 = om0Var.g;
                        if ((bitmapArr2 != null || om0Var.o) && om0Var.p) {
                            boolean z2 = om0Var.n;
                            f = 255.0f;
                            float f2 = om0Var.m;
                            if (z2) {
                                if (f2 != 1.0f) {
                                    float f3 = f2 + 0.09f;
                                    om0Var.m = f3;
                                    if (f3 > 1.0f) {
                                        om0Var.m = 1.0f;
                                    }
                                    c91Var2.invalidate();
                                }
                            } else if (f2 != 0.0f) {
                                float f4 = f2 - 0.09f;
                                om0Var.m = f4;
                                if (f4 < 0.0f) {
                                    om0Var.m = 0.0f;
                                }
                                c91Var2.invalidate();
                            }
                        } else {
                            f = 255.0f;
                        }
                        float f5 = om0Var.p ? om0Var.m : 1.0f;
                        if (bitmapArr2 != null || !om0Var.o) {
                            if (f5 == 1.0f) {
                                canvas2.save();
                                view = view2;
                                c91Var = c91Var2;
                                bitmapArr = bitmapArr2;
                            } else {
                                view = view2;
                                bitmapArr = bitmapArr2;
                                c91Var = c91Var2;
                                canvas.saveLayerAlpha(0.0f, 0.0f, c91Var2.getMeasuredWidth(), c91Var2.getMeasuredHeight(), (int) (f5 * f), 31);
                                canvas2 = canvas;
                            }
                            if (bitmapArr != null) {
                                paint3.setAlpha((int) (f5 * f));
                                if (z) {
                                    canvas2.translate(0.0f, om0Var.u);
                                }
                                canvas2.save();
                                canvas2.scale(c91Var.getMeasuredWidth() / bitmapArr[1].getWidth(), c91Var.getMeasuredHeight() / bitmapArr[1].getHeight());
                                canvas2.drawBitmap(bitmapArr[1], 0.0f, 0.0f, paint3);
                                canvas2.restore();
                                canvas2.save();
                                if (!z) {
                                    canvas2.translate(0.0f, om0Var.u);
                                }
                                canvas2.scale(c91Var.getMeasuredWidth() / bitmapArr[0].getWidth(), om0Var.s / bitmapArr[0].getHeight());
                                canvas2.drawBitmap(bitmapArr[0], 0.0f, 0.0f, paint3);
                                canvas2.restore();
                                om0Var.t = true;
                                canvas2.drawColor(436207616);
                            }
                            canvas2.restore();
                            if (om0Var.n && !om0Var.k) {
                                if (om0Var.g == null || om0Var.l) {
                                    om0Var.k = true;
                                    om0Var.l = false;
                                    if (om0Var.e == null) {
                                        om0Var.e = new Bitmap[2];
                                        om0Var.j = new Canvas[2];
                                    }
                                    int i2 = 0;
                                    while (i2 < 2) {
                                        if (om0Var.e[i2] != null && c91Var.getMeasuredWidth() == om0Var.r && c91Var.getMeasuredHeight() == om0Var.q) {
                                            om0Var.e[i2].eraseColor(0);
                                        } else {
                                            int measuredHeight = c91Var.getMeasuredHeight();
                                            int measuredWidth = c91Var.getMeasuredWidth();
                                            int M = pm.M(200.0f) + pm.m;
                                            om0Var.s = M;
                                            if (i2 == 0) {
                                                measuredHeight = M;
                                            }
                                            try {
                                                om0Var.e[i2] = Bitmap.createBitmap((int) (measuredWidth / 15.0f), (int) (measuredHeight / 15.0f), Bitmap.Config.ARGB_8888);
                                                om0Var.j[i2] = new Canvas(om0Var.e[i2]);
                                            } catch (Exception e) {
                                                xc4.g(e, true);
                                                pm.h3(new lz(om0Var, (byte) 13));
                                                return;
                                            }
                                        }
                                        if (i2 == 1) {
                                            om0Var.e[i2].eraseColor(eve.u0(eve.X5, aveVar));
                                        }
                                        om0Var.j[i2].save();
                                        om0Var.j[i2].scale(0.06666667f, 0.06666667f, 0.0f, 0.0f);
                                        Drawable background = view.getBackground();
                                        if (background == null) {
                                            background = aveVar instanceof iu1 ? ((iu1) aveVar).m() : eve.r0();
                                        }
                                        View view3 = view;
                                        view3.setTag(67108867, Integer.valueOf(i2));
                                        if (i2 == 0) {
                                            om0Var.j[i2].translate(0.0f, -om0Var.u);
                                            view3.draw(om0Var.j[i2]);
                                        }
                                        if (background != null && i2 == 1) {
                                            Rect bounds = background.getBounds();
                                            background.setBounds(0, 0, view3.getMeasuredWidth(), view3.getMeasuredHeight());
                                            background.draw(om0Var.j[i2]);
                                            background.setBounds(bounds);
                                            view3.draw(om0Var.j[i2]);
                                        }
                                        view3.setTag(67108867, null);
                                        om0Var.j[i2].restore();
                                        i2++;
                                        view = view3;
                                    }
                                    om0Var.q = c91Var.getMeasuredHeight();
                                    om0Var.r = c91Var.getMeasuredWidth();
                                    om0Var.v.b = c91Var.getMeasuredWidth();
                                    om0Var.v.c = c91Var.getMeasuredHeight();
                                    nm0 nm0Var = om0Var.v;
                                    if (nm0Var.b != 0 && nm0Var.c != 0) {
                                        lp3 lp3Var = om0Var.a;
                                        if (lp3Var == null) {
                                            lp3Var = new lp3("blur_thread_" + om0Var, true);
                                            om0Var.a = lp3Var;
                                        }
                                        lp3Var.postRunnable(om0Var.v);
                                        break;
                                    } else {
                                        om0Var.k = false;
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
                b92 b92Var = (b92) this.c;
                id0 id0Var2 = b92Var.e;
                if (id0Var2 != null && id0Var2.getImageReceiver().D()) {
                    paint4.setAlpha((int) (b92Var.e.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint4);
                    break;
                }
                break;
            case 4:
                Paint paint5 = (Paint) this.b;
                kn2 kn2Var = (kn2) this.c;
                vf0 vf0Var = kn2Var.x;
                if (vf0Var != null && vf0Var.getImageReceiver().D()) {
                    paint5.setColor(1426063360);
                    paint5.setAlpha((int) (kn2Var.x.getImageReceiver().l1 * 85.0f));
                    canvas.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), pm.M(20.0f), pm.M(20.0f), paint5);
                    break;
                }
                break;
            case 5:
                Paint paint6 = (Paint) this.b;
                pt2 pt2Var = (pt2) this.c;
                vf0 vf0Var2 = pt2Var.e;
                if (vf0Var2 != null && vf0Var2.getImageReceiver().D()) {
                    paint6.setAlpha((int) (pt2Var.e.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint6);
                    break;
                }
                break;
            case 6:
                canvas2.drawColor(855638016);
                ff4 ff4Var = (ff4) this.c;
                FrameLayout frameLayout = ff4Var.a;
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                float[] fArr = ff4Var.H;
                ff4.a(frameLayout, frameLayout2, fArr);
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
                ad5 ad5Var = (ad5) this.c;
                boolean z3 = ad5Var.I;
                float f6 = ad5Var.J;
                if (z3) {
                    if (f6 != 1.0f) {
                        float f7 = f6 + 0.064f;
                        ad5Var.J = f7;
                        if (f7 > 1.0f) {
                            ad5Var.J = 1.0f;
                        }
                        invalidate();
                    }
                } else if (f6 != 0.0f) {
                    float f8 = f6 - 0.064f;
                    ad5Var.J = f8;
                    if (f8 < 0.0f) {
                        ad5Var.J = 0.0f;
                    }
                    invalidate();
                }
                paint7.setColor(im2.f(ad5Var.J, 1711607061, 1714752530));
                canvas2.drawCircle(getMeasuredWidth() / 2.0f, (getMeasuredHeight() / 2.0f) - pm.M(25.0f), (pm.M(5.0f) * ad5Var.J) + pm.M(35.0f), paint7);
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
                ue5 ue5Var = (ue5) this.c;
                if (ue5Var.d != null && ue5Var.n.getVisibility() == 0 && ue5Var.d.getImageReceiver().D()) {
                    paint8.setAlpha((int) (ue5Var.n.getAlpha() * ue5Var.d.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint8);
                    break;
                }
                break;
            case 11:
                canvas2.drawColor(855638016);
                s66 s66Var = (s66) this.c;
                FrameLayout frameLayout3 = s66Var.n;
                FrameLayout frameLayout4 = (FrameLayout) this.b;
                float[] fArr2 = s66Var.M;
                s66.a(frameLayout3, frameLayout4, fArr2);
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
                    canvas2.translate(b50.c(((Bitmap) this.c).getWidth(), max, width2, 2.0f), b50.c(((Bitmap) this.c).getHeight(), max, height, 2.0f));
                    canvas2.scale(max, max);
                    canvas2.drawBitmap((Bitmap) this.c, 0.0f, 0.0f, (Paint) this.b);
                    canvas2.restore();
                    break;
                }
                break;
            case 14:
                Paint paint9 = (Paint) this.b;
                bi6 bi6Var = (bi6) this.c;
                ui1 ui1Var = bi6Var.r;
                id0 id0Var3 = bi6Var.e;
                if (id0Var3 != null && ui1Var.getVisibility() == 0) {
                    paint9.setAlpha((int) (ui1Var.getAlpha() * id0Var3.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint9);
                    break;
                }
                break;
            case 15:
                ec6 ec6Var = (ec6) this.b;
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
                    ec6Var.e(rectF);
                    ec6Var.j(24.0f);
                    ec6Var.g(im2.p(-1, 20), im2.p(-1, 50), im2.p(-1, 50), im2.p(-1, 70));
                    ec6Var.draw(canvas2);
                    invalidate();
                    canvas2.restore();
                    break;
                }
                break;
            case 16:
                Paint paint10 = (Paint) this.b;
                paint10.setStrokeWidth(pm.O(1.66f));
                canvas2.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, pm.M(10.0f), paint10);
                bi8 bi8Var = (bi8) this.c;
                bi8Var.setBounds(0, 0, pm.M(10.0f), pm.M(10.0f));
                canvas2.save();
                canvas2.translate((getWidth() - pm.M(10.0f)) / 2.0f, (getHeight() - pm.M(10.0f)) / 2.0f);
                bi8Var.draw(canvas2);
                canvas2.restore();
                break;
            case 17:
                if (!((d1a) this.c).U0) {
                    dispatchDraw(canvas);
                    break;
                } else {
                    canvas2.drawColor(eve.u0(eve.A8, (ave) this.b));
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
                oxe oxeVar = (oxe) this.c;
                int currentItem = oxeVar.o0.getCurrentItem();
                Paint paint12 = (Paint) this.b;
                int i3 = eve.mf;
                paint12.setColor(oxeVar.d ? eve.D0(i3) : oxeVar.getThemedColor(i3));
                while (i < 2) {
                    paint12.setAlpha(i == currentItem ? jq7.d4 : jq7.K1);
                    canvas2.drawCircle(pm.M((i * 15) + 3), pm.M(4.0f), pm.M(3.0f), paint12);
                    i++;
                }
                break;
            case 21:
                super.onDraw(canvas);
                int save = canvas2.save();
                canvas2.scale(getWidth() / 336.0f, getHeight() / 205.0f);
                uzf uzfVar = ((yzf) this.c).b;
                float[] fArr3 = (float[]) this.b;
                if (uzfVar != null) {
                    uzfVar.h(canvas2, fArr3);
                } else {
                    canvas2.drawColor(l1g.a(-16216082, fArr3));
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
                n6f n6fVar = (n6f) ((d83) this.c).e;
                int size = View.MeasureSpec.getSize(i);
                int M = pm.M(64.0f);
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < n6fVar.b.size(); i5++) {
                    if (n6fVar.b.get(i5) != null && ((i6f) n6fVar.b.get(i5)).c != null) {
                        String str = ((i6f) n6fVar.b.get(i5)).c.title;
                        Boolean bool = (Boolean) hashMap.get(str);
                        if (bool == null) {
                            bool = Boolean.valueOf(eve.y0[0].measureText(str) <= ((float) (((size - pm.M(md6.a0 ? 18.0f : (n6fVar.isInPreviewMode() ? 11 : 50) + 4)) - (md6.a0 ? pm.M((n6fVar.isInPreviewMode() ? 11 : 50) + 13) : pm.M(22.0f))) - ((int) Math.ceil((double) eve.F0.measureText("00:00"))))));
                            hashMap.put(str, bool);
                        }
                        int M2 = pm.M((!bool.booleanValue() ? 20 : 0) + 64);
                        if (((i6f) n6fVar.b.get(i5)).c.id == 1) {
                            M = M2;
                        }
                        if (((i6f) n6fVar.b.get(i5)).c.hidden) {
                            i3++;
                        }
                        i4 += M2;
                    }
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3 > 0 ? (((n6fVar.R.getMeasuredHeight() - n6fVar.R.getPaddingTop()) - n6fVar.R.getPaddingBottom()) - i4) + M : 0), TLObject.FLAG_30));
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
                om0 om0Var = (om0) this.b;
                c91 c91Var = om0Var.d;
                if (om0Var.g != null && c91Var.getMeasuredHeight() != 0 && c91Var.getMeasuredWidth() != 0) {
                    om0Var.a();
                    om0Var.q = c91Var.getMeasuredHeight();
                    om0Var.r = c91Var.getMeasuredWidth();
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
                View view = ((ku1) this.c).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 7:
                super.setAlpha(f);
                ((ad5) this.c).d.setAlpha(f);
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
                ((ad5) this.c).d.setScaleX(f);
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
                ((ad5) this.c).d.setScaleY(f);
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
                ((ad5) this.c).d.setTranslationY(f);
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
                View view = ((ku1) this.c).fragmentView;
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
                return ((km9) this.b) == drawable || super.verifyDrawable(drawable);
            case 16:
                return drawable == ((bi8) this.c) || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override // s84
    public final void f0(float f, int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c91(Context context, hm5 hm5Var) {
        super(context);
        this.a = (byte) 10;
        this.c = new wn0(0, this, q33.h, 380L, true);
        this.b = hm5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c91(Activity activity) {
        super(activity);
        this.a = (byte) 16;
        Paint paint = new Paint(1);
        this.b = paint;
        bi8 bi8Var = new bi8(10);
        this.c = bi8Var;
        paint.setColor(-1);
        paint.setShadowLayer(1.0f, 0.0f, 0.0f, 419430400);
        paint.setStyle(Paint.Style.STROKE);
        bi8Var.setCallback(this);
        bi8Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c91(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c91(kn2 kn2Var, Context context) {
        super(context);
        this.a = (byte) 4;
        this.c = kn2Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c91(Context context, int i) {
        super(context);
        this.a = (byte) 18;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint.setColor(eve.q1(0.13f, i));
        paint2.setColor(i);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(pm.M(1.33f));
        paint2.setStrokeCap(Paint.Cap.ROUND);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c91(ad5 ad5Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = ad5Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c91(Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = new Paint(2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c91(yzf yzfVar, Context context) {
        super(context);
        this.a = (byte) 21;
        this.c = yzfVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c91(oxe oxeVar, Context context) {
        super(context);
        this.a = (byte) 19;
        this.c = oxeVar;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c91(d83 d83Var, Activity activity) {
        super(activity);
        this.a = (byte) 20;
        this.c = d83Var;
        this.b = new HashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c91(f98 f98Var, Context context) {
        super(context);
        this.a = (byte) 15;
        this.b = new ec6();
        this.c = new un(250L, q33.f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c91(ku1 ku1Var, Context context, View view, ave aveVar) {
        super(context);
        this.a = (byte) 2;
        this.c = ku1Var;
        om0 om0Var = new om0(view, this, aveVar);
        this.b = om0Var;
        om0Var.p = false;
        om0Var.n = true;
    }
}
