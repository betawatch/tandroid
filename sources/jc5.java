// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jc5 extends osa {
    public boolean q0;
    public final RectF r0;
    public int s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public final HashMap w0;
    public final /* synthetic */ dd5 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jc5(dd5 dd5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.x0 = dd5Var;
        this.q0 = false;
        this.r0 = new RectF();
        this.w0 = new HashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03f1  */
    @Override // osa, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        boolean z;
        float f2;
        Canvas canvas2;
        Canvas canvas3;
        tf5 tf5Var;
        float f3;
        float measuredWidth;
        float left;
        float[] fArr;
        Path path;
        tf5 tf5Var2;
        ArrayList arrayList;
        HashMap hashMap;
        float x;
        float y;
        float x2;
        float y2;
        boolean z2;
        Shader.TileMode tileMode;
        dd5 dd5Var = this.x0;
        View view = dd5Var.w4;
        ArrayList arrayList2 = dd5Var.N3;
        xd5 xd5Var = dd5Var.R1;
        Paint paint = dd5Var.s2;
        ua5 ua5Var = dd5Var.a4;
        cb5 cb5Var = dd5Var.o4;
        ya5 ya5Var = dd5Var.P3;
        lc5 lc5Var = dd5Var.F1;
        boolean z3 = true;
        if (dd5Var.g4 || dd5Var.r4 || Build.VERSION.SDK_INT < 31 || !canvas.isHardwareAccelerated() || ol.m0) {
            f = 1.0f;
        } else {
            if (dd5Var.C4 == null) {
                dd5Var.C4 = new RenderNode("CallActivity.Blur");
                dd5Var.D4 = osa.getRenderNodeScale();
                ColorMatrix colorMatrix = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                float blurRadius = osa.getBlurRadius();
                RenderNode renderNode = dd5Var.C4;
                f = 1.0f;
                tileMode = Shader.TileMode.DECAL;
                renderNode.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(blurRadius, blurRadius, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix))));
                xd5Var.setBlurRoot(this);
                RenderNode renderNode2 = dd5Var.C4;
                float f4 = dd5Var.D4;
                xd5Var.V0 = renderNode2;
                xd5Var.W0 = f4;
                vc6 vc6Var = dd5Var.g3;
                vc6Var.d = this;
                vc6Var.b = renderNode2;
                vc6Var.c = f4;
            } else {
                f = 1.0f;
            }
            int round = Math.round(getMeasuredWidth() / dd5Var.D4);
            int round2 = Math.round(getMeasuredHeight() / dd5Var.D4);
            dd5Var.g4 = true;
            dd5Var.C4.setPosition(0, 0, round, round2);
            RecordingCanvas beginRecording = dd5Var.C4.beginRecording();
            float f5 = f / dd5Var.D4;
            beginRecording.scale(f5, f5);
            dispatchDraw(beginRecording);
            dd5Var.C4.endRecording();
            dd5Var.g4 = false;
        }
        for (int i = 0; i < lc5Var.getChildCount(); i++) {
            View childAt = lc5Var.getChildAt(i);
            if (childAt instanceof tf5) {
                ((tf5) childAt).setDrawAvatar(true);
            }
            if (!(childAt instanceof kd5)) {
                if (childAt.getMeasuredWidth() != lc5Var.getMeasuredWidth()) {
                    childAt.setTranslationX((lc5Var.getMeasuredWidth() - childAt.getMeasuredWidth()) >> 1);
                } else {
                    childAt.setTranslationX(0.0f);
                }
            }
        }
        if (ya5Var.r == null) {
            z = true;
            for (int i2 = 0; i2 < ua5Var.getChildCount(); i2++) {
                ((id5) ua5Var.getChildAt(i2)).setProgressToFullscreen(1.0f);
            }
        } else if (ua5Var.getVisibility() == 0) {
            HashMap hashMap2 = this.w0;
            hashMap2.clear();
            int i3 = 0;
            while (i3 < lc5Var.getChildCount()) {
                View childAt2 = lc5Var.getChildAt(i3);
                if (childAt2.isAttachedToWindow()) {
                    if (childAt2 instanceof kd5) {
                        lc5Var.getClass();
                        if (RecyclerView.S(childAt2) >= 0) {
                            kd5 kd5Var = (kd5) childAt2;
                            z2 = z3;
                            if (kd5Var.getRenderer() != ya5Var.E) {
                                hashMap2.put(kd5Var.getParticipant(), childAt2);
                            }
                        }
                    }
                    z2 = z3;
                    if (childAt2 instanceof tf5) {
                        lc5Var.getClass();
                        if (RecyclerView.S(childAt2) >= 0) {
                            tf5 tf5Var3 = (tf5) childAt2;
                            hashMap2.put(tf5Var3.getParticipant(), tf5Var3);
                        }
                    }
                } else {
                    z2 = z3;
                }
                i3++;
                z3 = z2;
            }
            z = z3;
            int i4 = 0;
            while (i4 < ua5Var.getChildCount()) {
                id5 id5Var = (id5) ua5Var.getChildAt(i4);
                View view2 = (View) hashMap2.get(id5Var.getVideoParticipant());
                if (view2 == null) {
                    view2 = (View) hashMap2.get(id5Var.getParticipant());
                }
                float f6 = ya5Var.c;
                if (!dd5Var.z4.k()) {
                    id5Var.setAlpha(f);
                }
                if (view2 != null) {
                    if (view2 instanceof kd5) {
                        kd5 kd5Var2 = (kd5) view2;
                        x = (lc5Var.getX() + kd5Var2.getLeft()) - ya5Var.getLeft();
                        y = (lc5Var.getY() + kd5Var2.getTop()) - ya5Var.getTop();
                        x2 = ua5Var.getX() + id5Var.getLeft();
                        y2 = ua5Var.getY() + id5Var.getTop();
                        hashMap = hashMap2;
                    } else {
                        x = ((lc5Var.getX() + r6.getLeft()) - ya5Var.getLeft()) + r6.getAvatarImageView().getLeft() + (r6.getAvatarImageView().getMeasuredWidth() >> 1);
                        y = ((lc5Var.getY() + r6.getTop()) - ya5Var.getTop()) + r6.getAvatarImageView().getTop() + (r6.getAvatarImageView().getMeasuredHeight() >> 1);
                        x2 = ua5Var.getX() + id5Var.getLeft() + (id5Var.getMeasuredWidth() >> 1);
                        hashMap = hashMap2;
                        y2 = ua5Var.getY() + id5Var.getTop() + (id5Var.getMeasuredHeight() >> 1);
                        ((tf5) view2).setDrawAvatar(false);
                    }
                    float f7 = 1.0f - f6;
                    id5Var.setTranslationX((x - x2) * f7);
                    id5Var.setTranslationY((y - y2) * f7);
                    id5Var.setScaleX(1.0f);
                    id5Var.setScaleY(1.0f);
                    id5Var.setProgressToFullscreen(f6);
                } else {
                    hashMap = hashMap2;
                    id5Var.setScaleX(1.0f);
                    id5Var.setScaleY(1.0f);
                    id5Var.setTranslationX(0.0f);
                    id5Var.setTranslationY(0.0f);
                    id5Var.setProgressToFullscreen(1.0f);
                    if (id5Var.getRenderer() == null) {
                        id5Var.setAlpha(f6);
                    }
                }
                i4++;
                hashMap2 = hashMap;
                f = 1.0f;
            }
        } else {
            z = true;
        }
        int i5 = 0;
        while (i5 < arrayList2.size()) {
            ee5 ee5Var = (ee5) arrayList2.get(i5);
            lc9 lc9Var = dd5Var.b4;
            ae5 ae5Var = ee5Var.a;
            if (!ee5Var.h && !ee5Var.f && !ee5Var.P) {
                ee5Var.y0 = false;
                float f8 = ya5Var.c;
                if (ee5Var.r || ee5Var.b) {
                    arrayList = arrayList2;
                    kd5 kd5Var3 = ee5Var.c;
                    if (kd5Var3 == null && ee5Var.e == null) {
                        ee5Var.setTranslationX(0.0f);
                        ee5Var.setTranslationY(0.0f);
                    } else {
                        kd5 kd5Var4 = ee5Var.e;
                        if (kd5Var4 != null) {
                            kd5Var3 = kd5Var4;
                        } else {
                            lc9Var = lc5Var;
                        }
                        float x3 = ((lc9Var.getX() + kd5Var3.getX()) - ee5Var.getLeft()) - ya5Var.getLeft();
                        float y3 = ((lc9Var.getY() + (kd5Var3.getY() + ol.M(2.0f))) - ee5Var.getTop()) - ya5Var.getTop();
                        float f9 = 1.0f - f8;
                        float f10 = f8 * 0.0f;
                        ee5Var.setTranslationX((x3 * f9) + f10);
                        ee5Var.setTranslationY((y3 * f9) + f10);
                    }
                    ae5Var.setRoundCorners(ol.M(8.0f));
                    id5 id5Var2 = ee5Var.d;
                    if (id5Var2 != null) {
                        id5Var2.setAlpha(f8);
                    }
                    if (!ee5Var.b && ee5Var.c == null && ee5Var.e == null) {
                        ee5Var.setAlpha(f8);
                    } else if (!ee5Var.F) {
                        ee5Var.setAlpha(1.0f);
                    }
                } else {
                    id5 id5Var3 = ee5Var.d;
                    if (id5Var3 != null) {
                        ua5Var.getClass();
                        if (RecyclerView.S(id5Var3) == -1 ? z : false) {
                            ee5Var.setAlpha(ee5Var.d.getAlpha());
                        } else if (ee5Var.c == null) {
                            if (ee5Var.w && !ee5Var.F) {
                                ee5Var.setAlpha(f8);
                            }
                            ee5Var.d.setAlpha(f8);
                            f8 = 1.0f;
                        } else {
                            ee5Var.d.setAlpha(1.0f);
                            if (ee5Var.w && !ee5Var.F) {
                                ee5Var.setAlpha(1.0f);
                            }
                        }
                        ee5Var.setTranslationX((ua5Var.getX() + ee5Var.d.getX()) - ee5Var.getLeft());
                        float f11 = 1.0f - f8;
                        ee5Var.setTranslationY((ua5Var.getY() + (ee5Var.d.getY() + (ol.M(2.0f) * f11))) - ee5Var.getTop());
                        ae5Var.setRoundCorners((ol.M(8.0f) * f11) + (ol.M(13.0f) * f8));
                    } else {
                        kd5 kd5Var5 = ee5Var.c;
                        if (kd5Var5 != null || ee5Var.e != null) {
                            kd5 kd5Var6 = ee5Var.e;
                            if (kd5Var6 == null) {
                                lc9Var = lc5Var;
                            } else if (kd5Var5 != null) {
                                arrayList = arrayList2;
                                if (!dd5.r5 || ee5Var.y.b) {
                                    lc9Var = lc5Var;
                                } else {
                                    kd5Var5 = kd5Var6;
                                }
                                ee5Var.setTranslationX(((lc9Var.getX() + kd5Var5.getX()) - ee5Var.getLeft()) - ya5Var.getLeft());
                                ee5Var.setTranslationY(((lc9Var.getY() + (kd5Var5.getY() + ol.M(2.0f))) - ee5Var.getTop()) - ya5Var.getTop());
                                ae5Var.setRoundCorners(ol.M(8.0f));
                                if (ee5Var.w && !ee5Var.F) {
                                    if (dd5.r5) {
                                        ee5Var.y0 = z;
                                        ee5Var.setAlpha(kd5Var5.getAlpha() * (1.0f - f8));
                                    } else if (ee5Var.c != null && ee5Var.e == null) {
                                        ee5Var.setAlpha(kd5Var5.getAlpha() * f8);
                                    }
                                }
                            } else {
                                kd5Var5 = kd5Var6;
                            }
                            arrayList = arrayList2;
                            ee5Var.setTranslationX(((lc9Var.getX() + kd5Var5.getX()) - ee5Var.getLeft()) - ya5Var.getLeft());
                            ee5Var.setTranslationY(((lc9Var.getY() + (kd5Var5.getY() + ol.M(2.0f))) - ee5Var.getTop()) - ya5Var.getTop());
                            ae5Var.setRoundCorners(ol.M(8.0f));
                            if (ee5Var.w) {
                                if (dd5.r5) {
                                }
                            }
                        }
                    }
                }
                i5++;
                arrayList2 = arrayList;
                z = true;
            }
            arrayList = arrayList2;
            i5++;
            arrayList2 = arrayList;
            z = true;
        }
        boolean z4 = dd5.r5;
        View view3 = dd5Var.v4;
        if (z4) {
            f2 = 1.0f;
            view3.setAlpha(1.0f);
            view.setAlpha(1.0f);
        } else {
            f2 = 1.0f;
            view3.setAlpha(1.0f - ya5Var.c);
            view.setAlpha(1.0f - ya5Var.c);
        }
        if (ya5Var.M0) {
            lc5Var.setAlpha(f2 - ya5Var.c);
        } else {
            lc5Var.setAlpha(f2);
        }
        super.dispatchDraw(canvas);
        if (dd5Var.r4) {
            return;
        }
        boolean z5 = dd5Var.U3;
        tf5 tf5Var4 = dd5Var.I4;
        RectF rectF = this.r0;
        if (!z5) {
            if (tf5Var4 != null) {
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), dd5Var.H4);
                float y4 = lc5Var.getY();
                lc5Var.getY();
                lc5Var.getMeasuredHeight();
                if (!dd5Var.M4) {
                    if (dd5Var.L4 == null) {
                        ee5 ee5Var2 = dd5Var.K4;
                        if (ee5Var2 == null || !ee5Var2.w) {
                            return;
                        }
                        canvas.save();
                        canvas.translate(ya5Var.getX() + dd5Var.K4.getX(), ya5Var.getY() + dd5Var.K4.getY());
                        dd5Var.K4.draw(canvas);
                        canvas.restore();
                        return;
                    }
                    canvas.save();
                    canvas.translate(ya5Var.getX() + ua5Var.getX() + dd5Var.L4.getX(), ya5Var.getY() + ua5Var.getY() + dd5Var.L4.getY());
                    if (dd5Var.L4.getRenderer() == null || !dd5Var.L4.getRenderer().w || dd5Var.L4.getRenderer().b) {
                        dd5Var.L4.draw(canvas);
                    } else {
                        dd5Var.L4.getRenderer().draw(canvas);
                    }
                    dd5Var.L4.c(canvas);
                    canvas.restore();
                    return;
                }
                int childCount = lc5Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt3 = lc5Var.getChildAt(i6);
                    if (childAt3 == dd5Var.I4) {
                        float max = Math.max(lc5Var.getLeft(), childAt3.getX() + lc5Var.getLeft());
                        float max2 = Math.max(y4, childAt3.getY() + lc5Var.getY());
                        float min = Math.min(lc5Var.getRight(), childAt3.getX() + lc5Var.getLeft() + childAt3.getMeasuredWidth());
                        float min2 = Math.min(lc5Var.getY() + lc5Var.getMeasuredHeight(), childAt3.getY() + lc5Var.getY() + dd5Var.I4.getClipHeight());
                        if (max2 < min2) {
                            if (childAt3.getAlpha() != 1.0f) {
                                canvas2 = canvas;
                                canvas2.saveLayerAlpha(max, max2, min, min2, (int) (childAt3.getAlpha() * 255.0f), 31);
                            } else {
                                canvas2 = canvas;
                                canvas2.save();
                            }
                            canvas2.clipRect(max, max2, min, getMeasuredHeight());
                            canvas2.translate(childAt3.getX() + lc5Var.getLeft(), childAt3.getY() + lc5Var.getY());
                            float alpha = dd5Var.H4.getAlpha() / 100.0f;
                            rectF.set(0.0f, 0.0f, childAt3.getMeasuredWidth(), (int) (((dd5Var.I4.getClipHeight() - dd5Var.I4.getMeasuredHeight()) * (1.0f - j63.g.getInterpolation(1.0f - alpha))) + dd5Var.I4.getMeasuredHeight()));
                            tf5 tf5Var5 = dd5Var.I4;
                            paint.getColor();
                            tra[] traVarArr = tf5Var5.d;
                            if (TextUtils.isEmpty(traVarArr[4].getText())) {
                                alpha = 0.0f;
                            }
                            traVarArr[4].setFullAlpha(alpha);
                            traVarArr[4].h(0, 0);
                            tf5Var5.invalidate();
                            canvas2.drawRoundRect(rectF, ol.M(13.0f), ol.M(13.0f), paint);
                            childAt3.draw(canvas2);
                            canvas2.restore();
                        }
                    }
                }
                return;
            }
            return;
        }
        if (tf5Var4 != null) {
            if (dd5Var.V3) {
                canvas3 = canvas;
            } else {
                canvas3 = canvas;
                canvas3.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), dd5Var.H4);
            }
            float y5 = lc5Var.getY();
            float[] fArr2 = new float[8];
            Path path2 = new Path();
            int childCount2 = lc5Var.getChildCount();
            float y6 = lc5Var.getY() + lc5Var.getMeasuredHeight();
            if (dd5Var.M4) {
                int i7 = 0;
                while (true) {
                    if (i7 >= childCount2) {
                        tf5Var = null;
                        break;
                    }
                    View childAt4 = lc5Var.getChildAt(i7);
                    tf5Var = dd5Var.I4;
                    if (childAt4 == tf5Var) {
                        break;
                    } else {
                        i7++;
                    }
                }
            } else {
                tf5Var = dd5Var.I4;
            }
            if (tf5Var != null && y5 < y6) {
                canvas3.save();
                if (dd5Var.L4 == null) {
                    f3 = 255.0f;
                    canvas3.clipRect(0.0f, (1.0f - dd5Var.S3) * y5, getMeasuredWidth(), (getMeasuredHeight() * dd5Var.S3) + ((1.0f - dd5Var.S3) * y6));
                } else {
                    f3 = 255.0f;
                }
                if (dd5Var.M4) {
                    measuredWidth = ((cb5Var.getMeasuredWidth() + cb5Var.getTop()) * dd5Var.S3) + ((1.0f - dd5Var.S3) * (tf5Var.getY() + lc5Var.getY()));
                    left = (cb5Var.getLeft() * dd5Var.S3) + ((1.0f - dd5Var.S3) * (tf5Var.getX() + lc5Var.getLeft()));
                } else {
                    measuredWidth = cb5Var.getMeasuredWidth() + cb5Var.getTop();
                    left = cb5Var.getLeft();
                }
                float f12 = measuredWidth;
                canvas3.translate(left, f12);
                if (dd5Var.M4) {
                    fArr = fArr2;
                    path = path2;
                    tf5Var2 = tf5Var;
                    canvas3.save();
                } else {
                    fArr = fArr2;
                    tf5Var2 = tf5Var;
                    path = path2;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, tf5Var.getMeasuredWidth(), tf5Var.getClipHeight(), (int) (dd5Var.S3 * f3), 31);
                }
                float clipHeight = (int) (((tf5Var2.getClipHeight() - tf5Var2.getMeasuredHeight()) * (1.0f - j63.g.getInterpolation(1.0f - dd5Var.S3))) + tf5Var2.getMeasuredHeight());
                rectF.set(0.0f, 0.0f, tf5Var2.getMeasuredWidth(), clipHeight);
                tf5 tf5Var6 = tf5Var2;
                tf5Var6.setProgressToAvatarPreview(dd5Var.M4 ? dd5Var.S3 : 1.0f);
                for (int i8 = 0; i8 < 4; i8++) {
                    fArr[i8] = (1.0f - dd5Var.S3) * ol.M(13.0f);
                    fArr[i8 + 4] = ol.M(13.0f);
                }
                path.reset();
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                path.close();
                canvas3.drawPath(path, paint);
                tf5Var6.draw(canvas3);
                canvas3.restore();
                canvas3.restore();
                if (dd5Var.T3 != null) {
                    float f13 = f12 + clipHeight;
                    float measuredWidth2 = (getMeasuredWidth() - dd5Var.T3.getMeasuredWidth()) - ol.M(14.0f);
                    if (dd5Var.S3 != 1.0f) {
                        canvas3.saveLayerAlpha(measuredWidth2, f13, dd5Var.T3.getMeasuredWidth() + measuredWidth2, dd5Var.T3.getMeasuredHeight() + f13, (int) (dd5Var.S3 * f3), 31);
                    } else {
                        canvas3.save();
                    }
                    dd5Var.T3.setTranslationX(measuredWidth2 - r4.getLeft());
                    dd5Var.T3.setTranslationY(f13 - r4.getTop());
                    float f14 = (dd5Var.S3 * 0.2f) + 0.8f;
                    canvas3.scale(f14, f14, (dd5Var.T3.getMeasuredWidth() / 2.0f) + measuredWidth2, f13);
                    canvas3.translate(measuredWidth2, f13);
                    dd5Var.T3.draw(canvas3);
                    canvas3.restore();
                }
            }
            if (dd5Var.R3.n) {
                return;
            }
            canvas3.save();
            if (dd5Var.M4 && dd5Var.L4 == null) {
                canvas3.clipRect(0.0f, (1.0f - dd5Var.S3) * y5, getMeasuredWidth(), (getMeasuredHeight() * dd5Var.S3) + ((1.0f - dd5Var.S3) * y6));
            }
            canvas3.scale(cb5Var.getScaleX(), cb5Var.getScaleY(), cb5Var.getX(), cb5Var.getY());
            canvas3.translate(cb5Var.getX(), cb5Var.getY());
            cb5Var.draw(canvas3);
            canvas3.restore();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        dd5 dd5Var = this.x0;
        la5 la5Var = dd5Var.k1;
        ua5 ua5Var = dd5Var.a4;
        lc5 lc5Var = dd5Var.F1;
        ya5 ya5Var = dd5Var.P3;
        if (dd5Var.g4) {
            if (view == lc5Var) {
                int childCount = lc5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = lc5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == ya5Var || view == la5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (dd5.r5 || ya5Var.c != 1.0f || (view != dd5Var.D1 && view != dd5Var.V1 && view != dd5Var.C1 && view != dd5Var.T2 && view != dd5Var.q3)) {
            if (dd5Var.r4 && view == ya5Var) {
                canvas.save();
                canvas.translate(ua5Var.getX() + ya5Var.getX(), ua5Var.getY() + ya5Var.getY());
                ua5Var.draw(canvas);
                canvas.restore();
                return true;
            }
            if (view != dd5Var.o4 && view != dd5Var.T3 && view != dd5Var.I4 && (!dd5Var.Z3 || !dd5Var.V3 || (view != lc5Var && view != la5Var && view != dd5Var.R1 && view != dd5Var.g3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override // osa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.x0.O1.I();
    }

    @Override // osa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.x0.O1.K();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int M = ol.M(74.0f);
        dd5 dd5Var = this.x0;
        ImageReceiver imageReceiver = dd5Var.O1;
        Drawable drawable = dd5Var.U1;
        ya5 ya5Var = dd5Var.P3;
        float f2 = dd5Var.o2 - M;
        int M2 = ol.M(15.0f) + getMeasuredHeight();
        int i = dd5Var.r0;
        int i2 = M2 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - dd5Var.r0) / ((M - dd5Var.r0) - ol.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - r2) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        dd5Var.J1();
        if (ya5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                wtb.s0.setColor(dd5Var.K3);
                float f3 = dd5Var.s0;
                float f4 = dd5Var.r0 + paddingTop;
                float measuredWidth = getMeasuredWidth() - dd5Var.s0;
                float M3 = dd5Var.r0 + paddingTop + ol.M(24.0f);
                RectF rectF = this.r0;
                rectF.set(f3, f4, measuredWidth, M3);
                canvas.drawRoundRect(rectF, ol.M(12.0f) * f, ol.M(12.0f) * f, wtb.s0);
            }
            wtb.s0.setColor(Color.argb((int) (dd5Var.D1.getAlpha() * 255.0f), (int) (Color.red(dd5Var.K3) * 0.8f), (int) (Color.green(dd5Var.K3) * 0.8f), (int) (Color.blue(dd5Var.K3) * 0.8f)));
            canvas.drawRect(dd5Var.s0, 0.0f, getMeasuredWidth() - dd5Var.s0, (int) (dd5Var.f0 * 1.0f), wtb.s0);
            ub5 ub5Var = dd5Var.p2;
            if (ub5Var != null) {
                wtb.s0.setColor(ub5Var.getBackgroundColor());
                canvas.drawRect(dd5Var.s0, 0.0f, getMeasuredWidth() - dd5Var.s0, (int) (dd5Var.f0 * 1.0f), wtb.s0);
            }
        }
        if (ya5Var.c != 0.0f) {
            wtb.s0.setColor(lo2.o(wtb.w0(null, wtb.Xg, false), (int) (ya5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), wtb.s0);
        }
        imageReceiver.i0((getMeasuredWidth() / 2.0f) - ol.M(30.0f), (getMeasuredHeight() / 2.0f) - ol.M(30.0f), ol.M(60.0f), ol.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        dd5 dd5Var = this.x0;
        cb5 cb5Var = dd5Var.o4;
        if (dd5Var.I4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = dd5Var.T3.getX();
            float y2 = dd5Var.T3.getY();
            float x3 = dd5Var.T3.getX() + dd5Var.T3.getMeasuredWidth();
            float y3 = dd5Var.T3.getY() + dd5Var.T3.getMeasuredHeight();
            RectF rectF = this.r0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(cb5Var.getX(), cb5Var.getY(), cb5Var.getX() + cb5Var.getMeasuredWidth(), cb5Var.getY() + cb5Var.getMeasuredWidth() + dd5Var.I4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                dd5Var.O0(true);
                return true;
            }
        }
        if (motionEvent.getAction() != 0 || dd5Var.o2 == 0.0f || motionEvent.getY() >= dd5Var.o2 - ol.M(37.0f) || dd5Var.D1.getAlpha() != 0.0f || dd5Var.U3 || dd5Var.p2 != null || dd5Var.P3.b) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        dd5Var.dismiss();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        dd5 dd5Var = this.x0;
        if (dd5Var.I4 == null || i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        dd5Var.O0(true);
        return true;
    }

    @Override // osa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        dd5 dd5Var = this.x0;
        View view = dd5Var.w4;
        View view2 = dd5Var.v4;
        la5 la5Var = dd5Var.k1;
        ya5 ya5Var = dd5Var.P3;
        lc5 lc5Var = dd5Var.F1;
        if (dd5.r5 && this.u0 != dd5Var.u4 && this.v0) {
            f = lc5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.u0 = dd5Var.u4;
        ya5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        ya5Var.s = false;
        dd5Var.A1();
        this.v0 = true;
        if (!z2 || lc5Var.getLeft() == f) {
            return;
        }
        float left = f - lc5Var.getLeft();
        lc5Var.setTranslationX(left);
        la5Var.setTranslationX(left);
        view2.setTranslationX(left);
        view.setTranslationX(left);
        ViewPropertyAnimator duration = lc5Var.animate().translationX(0.0f).setDuration(350L);
        j63 j63Var = j63.f;
        duration.setInterpolator(j63Var).start();
        view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(j63Var).start();
        view.animate().translationX(0.0f).setDuration(350L).setInterpolator(j63Var).start();
        la5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(j63Var).start();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int M;
        int i3;
        int e;
        dd5 dd5Var = this.x0;
        kb5 kb5Var = dd5Var.v1;
        ra5 ra5Var = dd5Var.C1;
        LinearLayout linearLayout = dd5Var.q3;
        wb5 wb5Var = dd5Var.D1;
        mf5 mf5Var = dd5Var.c4;
        jd5 jd5Var = dd5Var.d4;
        kg4 kg4Var = dd5Var.N1;
        msc mscVar = dd5Var.r1;
        tra traVar = dd5Var.J1;
        View view = dd5Var.V1;
        View view2 = dd5Var.w4;
        View view3 = dd5Var.v4;
        ArrayList arrayList = dd5Var.N3;
        tra traVar2 = dd5Var.L1;
        ib5 ib5Var = dd5Var.w1;
        ArrayList arrayList2 = dd5Var.O3;
        lc9 lc9Var = dd5Var.b4;
        ya5 ya5Var = dd5Var.P3;
        lc5 lc5Var = dd5Var.F1;
        ua5 ua5Var = dd5Var.a4;
        int size = View.MeasureSpec.getSize(i2);
        this.q0 = true;
        boolean z2 = View.MeasureSpec.getSize(i) > size && !ol.P1();
        LaunchActivity launchActivity = dd5Var.X1;
        if (launchActivity != null && ol.G1(launchActivity)) {
            z2 = dd5.q5;
        }
        View.MeasureSpec.getSize(i);
        ya5Var.getClass();
        boolean z3 = ol.P1() && View.MeasureSpec.getSize(i) > size && !dd5Var.d1();
        if (dd5.q5 != z2) {
            dd5.q5 = z2;
            if (mscVar.getMeasuredWidth() == 0) {
                int i4 = mscVar.getLayoutParams().width;
            }
            dd5Var.V = false;
            kg4Var.x1(dd5.q5 ? 6 : 2);
            lc5Var.c0();
            ua5Var.c0();
            this.t0 = true;
            TextView textView = dd5Var.H1;
            if (textView != null) {
                textView.setVisibility(!dd5.q5 ? 0 : 8);
            }
        }
        if (dd5.r5 != z3) {
            dd5.r5 = z3;
            lc9Var.setVisibility(z3 ? 0 : 8);
            lc5Var.c0();
            ua5Var.c0();
            z = true;
            this.t0 = true;
        } else {
            z = true;
        }
        if (this.t0) {
            dd5Var.y0(z);
            dd5Var.E1.f();
            jd5Var.G(lc9Var, false);
            if (dd5.r5) {
                mf5Var.I(lc9Var, false);
            }
            lc9Var.setVisibility(dd5.r5 ? 0 : 8);
            mf5Var.H(lc9Var, dd5.r5 && !ya5Var.b, true);
            boolean z4 = dd5.r5;
            dd5Var.B4 = !z4 || ya5Var.b;
            boolean z5 = !z4 && ya5Var.b;
            jd5Var.F(ua5Var, z5);
            ua5Var.setVisibility(z5 ? 0 : 8);
            lc5Var.setVisibility((dd5.r5 || !ya5Var.b) ? 0 : 8);
            kg4Var.x1(dd5.q5 ? 6 : 2);
            dd5Var.G1(false, false);
            lc5Var.c0();
            ua5Var.c0();
            ol.W3(lc5Var);
            this.t0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            ya5Var.setIsTablet(dd5.r5);
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ((ee5) arrayList2.get(i5)).j(true);
            }
        }
        int paddingTop = (size - getPaddingTop()) - (dd5Var.d1() ? ol.M(72.0f) : ol.M(245.0f));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ya5Var.getLayoutParams();
        if (dd5.r5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) dd5Var.Y1[i6].getLayoutParams();
            if (dd5.r5) {
                layoutParams2.rightMargin = ol.M(328.0f);
            } else {
                layoutParams2.rightMargin = ol.M(8.0f);
            }
        }
        if (lc9Var != null) {
            ((FrameLayout.LayoutParams) lc9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (ib5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) ib5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        int M2 = ol.M(dd5Var.d1() ? 40.0f : 90.0f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) lc5Var.getLayoutParams();
        if (dd5.r5) {
            layoutParams3.gravity = dd5Var.u4 ? 5 : 1;
            layoutParams3.width = ol.M(320.0f);
            int M3 = ol.M(4.0f);
            layoutParams3.leftMargin = M3;
            layoutParams3.rightMargin = M3;
            layoutParams3.bottomMargin = M2;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            M = ol.M(60.0f);
            f = 90.0f;
        } else {
            f = 90.0f;
            if (dd5.q5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = ol.M(14.0f);
                layoutParams3.rightMargin = ol.M(90.0f);
                layoutParams3.leftMargin = ol.M(14.0f);
                M = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                M = ol.M(60.0f);
                layoutParams3.bottomMargin = M2;
                layoutParams3.topMargin = ol.M(14.0f) + a.getCurrentActionBarHeight();
                int M4 = ol.M(14.0f);
                layoutParams3.leftMargin = M4;
                layoutParams3.rightMargin = M4;
            }
        }
        if (!dd5.q5 || dd5.r5) {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M2;
            if (dd5.r5) {
                layoutParams4.gravity = dd5Var.u4 ? 85 : 81;
                layoutParams4.width = ol.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M2;
            if (dd5.r5) {
                layoutParams5.gravity = dd5Var.u4 ? 85 : 81;
                layoutParams5.width = ol.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        } else {
            view3.setVisibility(8);
            view2.setVisibility(8);
        }
        if (dd5.q5) {
            ua5Var.setPadding(0, ol.M(9.0f), 0, ol.M(9.0f));
        } else {
            ua5Var.setPadding(ol.M(9.0f), 0, ol.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) dd5Var.k1.getLayoutParams();
        if (dd5.r5) {
            layoutParams6.width = ol.M(320.0f);
            layoutParams6.height = ol.M(120.0f);
            layoutParams6.gravity = dd5Var.u4 ? 85 : 81;
            layoutParams6.rightMargin = 0;
        } else if (dd5.q5) {
            layoutParams6.width = ol.M(f);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = ol.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (!dd5.q5 || dd5.r5) {
            ((FrameLayout.LayoutParams) wb5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) ra5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        } else {
            ((FrameLayout.LayoutParams) wb5Var.getLayoutParams()).rightMargin = ol.M(f);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = ol.M(f);
            ((FrameLayout.LayoutParams) ra5Var.getLayoutParams()).rightMargin = ol.M(f);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = ol.M(f);
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) ua5Var.getLayoutParams();
        if (dd5.q5) {
            if (!((u86) ua5Var.getLayoutManager()).o) {
                ((u86) ua5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = ol.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = ol.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((u86) ua5Var.getLayoutManager()).o) {
                ((u86) ua5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = ol.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = ol.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        kb5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) kb5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (ib5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) ib5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(ol.M(259.0f), (paddingTop / 5) * 3);
        if (dd5.r5) {
            e = 0;
            i3 = 0;
        } else {
            i3 = 0;
            e = my6.e(8.0f, paddingTop - max, 0);
        }
        if (lc5Var.getPaddingTop() != e || lc5Var.getPaddingBottom() != M) {
            lc5Var.setPadding(i3, e, i3, M);
        }
        if (traVar2 != null) {
            int M5 = ((ol.M(60.0f) + (paddingTop - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) traVar.getLayoutParams();
            layoutParams9.topMargin = M5 - ol.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) traVar2.getLayoutParams();
            layoutParams10.topMargin = ol.M(80.0f) + M5;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) dd5Var.K1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (ol.M(20.0f) + layoutParams10.topMargin <= size - ol.M(231.0f)) {
                    traVar.setVisibility(0);
                    traVar2.setVisibility(0);
                    layoutParams11.topMargin = M5;
                }
            }
            traVar.setVisibility(4);
            traVar2.setVisibility(4);
            layoutParams11.topMargin = M5 - ol.M(20.0f);
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ((ee5) arrayList.get(i7)).g(ya5Var.b, true);
        }
        this.q0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.s0) {
            this.s0 = measuredHeight;
            dd5Var.O0(false);
        }
        dd5Var.f4.f = getMeasuredWidth();
        dd5Var.J0();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.x0.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.q0) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.x0.J1();
    }
}
