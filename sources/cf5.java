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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class cf5 extends nwa {
    public boolean U;
    public final RectF V;
    public int W;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public final HashMap d0;
    public final /* synthetic */ vf5 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf5(vf5 vf5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.e0 = vf5Var;
        this.U = false;
        this.V = new RectF();
        this.d0 = new HashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0072  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        boolean z;
        float f2;
        Canvas canvas2;
        Canvas canvas3;
        ki5 ki5Var;
        float f3;
        float measuredWidth;
        float left;
        float[] fArr;
        Path path;
        ki5 ki5Var2;
        ArrayList arrayList;
        HashMap hashMap;
        float x;
        float y;
        float x2;
        float y2;
        boolean z2;
        int M;
        float f4;
        Shader.TileMode tileMode;
        vf5 vf5Var = this.e0;
        View view = vf5Var.w4;
        ArrayList arrayList2 = vf5Var.N3;
        pg5 pg5Var = vf5Var.R1;
        Paint paint = vf5Var.s2;
        nd5 nd5Var = vf5Var.a4;
        vd5 vd5Var = vf5Var.o4;
        rd5 rd5Var = vf5Var.P3;
        ef5 ef5Var = vf5Var.F1;
        boolean z3 = true;
        if (vf5Var.g4 || vf5Var.r4 || Build.VERSION.SDK_INT < 31 || !canvas.isHardwareAccelerated() || bm.n0) {
            f = 1.0f;
        } else {
            if (vf5Var.C4 == null) {
                vf5Var.C4 = new RenderNode("CallActivity.Blur");
                int o = hoa.o();
                if (o == 1) {
                    M = bm.M(12.0f);
                } else if (o != 2) {
                    M = bm.M(15.0f);
                } else {
                    f4 = bm.p;
                    vf5Var.D4 = f4;
                    ColorMatrix colorMatrix = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                    int o2 = hoa.o();
                    float f5 = o2 == 1 ? o2 != 2 ? 3.0f : 60.0f : 4.0f;
                    RenderNode renderNode = vf5Var.C4;
                    f = 1.0f;
                    tileMode = Shader.TileMode.DECAL;
                    renderNode.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix))));
                    pg5Var.setBlurRoot(this);
                    RenderNode renderNode2 = vf5Var.C4;
                    float f6 = vf5Var.D4;
                    pg5Var.V0 = renderNode2;
                    pg5Var.W0 = f6;
                    of6 of6Var = vf5Var.g3;
                    of6Var.d = this;
                    of6Var.b = renderNode2;
                    of6Var.c = f6;
                }
                f4 = M;
                vf5Var.D4 = f4;
                ColorMatrix colorMatrix2 = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                int o22 = hoa.o();
                if (o22 == 1) {
                }
                RenderNode renderNode3 = vf5Var.C4;
                f = 1.0f;
                tileMode = Shader.TileMode.DECAL;
                renderNode3.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix2))));
                pg5Var.setBlurRoot(this);
                RenderNode renderNode22 = vf5Var.C4;
                float f62 = vf5Var.D4;
                pg5Var.V0 = renderNode22;
                pg5Var.W0 = f62;
                of6 of6Var2 = vf5Var.g3;
                of6Var2.d = this;
                of6Var2.b = renderNode22;
                of6Var2.c = f62;
            } else {
                f = 1.0f;
            }
            int round = Math.round(getMeasuredWidth() / vf5Var.D4);
            int round2 = Math.round(getMeasuredHeight() / vf5Var.D4);
            vf5Var.g4 = true;
            vf5Var.C4.setPosition(0, 0, round, round2);
            RecordingCanvas beginRecording = vf5Var.C4.beginRecording();
            float f7 = f / vf5Var.D4;
            beginRecording.scale(f7, f7);
            dispatchDraw(beginRecording);
            vf5Var.C4.endRecording();
            vf5Var.g4 = false;
        }
        for (int i = 0; i < ef5Var.getChildCount(); i++) {
            View childAt = ef5Var.getChildAt(i);
            if (childAt instanceof ki5) {
                ((ki5) childAt).setDrawAvatar(true);
            }
            if (!(childAt instanceof cg5)) {
                if (childAt.getMeasuredWidth() != ef5Var.getMeasuredWidth()) {
                    childAt.setTranslationX((ef5Var.getMeasuredWidth() - childAt.getMeasuredWidth()) >> 1);
                } else {
                    childAt.setTranslationX(0.0f);
                }
            }
        }
        if (rd5Var.r == null) {
            z = true;
            for (int i2 = 0; i2 < nd5Var.getChildCount(); i2++) {
                ((ag5) nd5Var.getChildAt(i2)).setProgressToFullscreen(1.0f);
            }
        } else if (nd5Var.getVisibility() == 0) {
            HashMap hashMap2 = this.d0;
            hashMap2.clear();
            int i3 = 0;
            while (i3 < ef5Var.getChildCount()) {
                View childAt2 = ef5Var.getChildAt(i3);
                if (childAt2.isAttachedToWindow()) {
                    if (childAt2 instanceof cg5) {
                        ef5Var.getClass();
                        if (RecyclerView.T(childAt2) >= 0) {
                            cg5 cg5Var = (cg5) childAt2;
                            z2 = z3;
                            if (cg5Var.getRenderer() != rd5Var.E) {
                                hashMap2.put(cg5Var.getParticipant(), childAt2);
                            }
                        }
                    }
                    z2 = z3;
                    if (childAt2 instanceof ki5) {
                        ef5Var.getClass();
                        if (RecyclerView.T(childAt2) >= 0) {
                            ki5 ki5Var3 = (ki5) childAt2;
                            hashMap2.put(ki5Var3.getParticipant(), ki5Var3);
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
            while (i4 < nd5Var.getChildCount()) {
                ag5 ag5Var = (ag5) nd5Var.getChildAt(i4);
                View view2 = (View) hashMap2.get(ag5Var.getVideoParticipant());
                if (view2 == null) {
                    view2 = (View) hashMap2.get(ag5Var.getParticipant());
                }
                float f8 = rd5Var.c;
                if (!vf5Var.z4.k()) {
                    ag5Var.setAlpha(f);
                }
                if (view2 != null) {
                    if (view2 instanceof cg5) {
                        cg5 cg5Var2 = (cg5) view2;
                        x = (ef5Var.getX() + cg5Var2.getLeft()) - rd5Var.getLeft();
                        y = (ef5Var.getY() + cg5Var2.getTop()) - rd5Var.getTop();
                        x2 = nd5Var.getX() + ag5Var.getLeft();
                        y2 = nd5Var.getY() + ag5Var.getTop();
                        hashMap = hashMap2;
                    } else {
                        x = ((ef5Var.getX() + r6.getLeft()) - rd5Var.getLeft()) + r6.getAvatarImageView().getLeft() + (r6.getAvatarImageView().getMeasuredWidth() >> 1);
                        y = ((ef5Var.getY() + r6.getTop()) - rd5Var.getTop()) + r6.getAvatarImageView().getTop() + (r6.getAvatarImageView().getMeasuredHeight() >> 1);
                        x2 = nd5Var.getX() + ag5Var.getLeft() + (ag5Var.getMeasuredWidth() >> 1);
                        hashMap = hashMap2;
                        y2 = nd5Var.getY() + ag5Var.getTop() + (ag5Var.getMeasuredHeight() >> 1);
                        ((ki5) view2).setDrawAvatar(false);
                    }
                    float f9 = 1.0f - f8;
                    ag5Var.setTranslationX((x - x2) * f9);
                    ag5Var.setTranslationY((y - y2) * f9);
                    ag5Var.setScaleX(1.0f);
                    ag5Var.setScaleY(1.0f);
                    ag5Var.setProgressToFullscreen(f8);
                } else {
                    hashMap = hashMap2;
                    ag5Var.setScaleX(1.0f);
                    ag5Var.setScaleY(1.0f);
                    ag5Var.setTranslationX(0.0f);
                    ag5Var.setTranslationY(0.0f);
                    ag5Var.setProgressToFullscreen(1.0f);
                    if (ag5Var.getRenderer() == null) {
                        ag5Var.setAlpha(f8);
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
            wg5 wg5Var = (wg5) arrayList2.get(i5);
            eg9 eg9Var = vf5Var.b4;
            sg5 sg5Var = wg5Var.a;
            if (!wg5Var.h && !wg5Var.f && !wg5Var.P) {
                wg5Var.y0 = false;
                float f10 = rd5Var.c;
                if (wg5Var.r || wg5Var.b) {
                    arrayList = arrayList2;
                    cg5 cg5Var3 = wg5Var.c;
                    if (cg5Var3 == null && wg5Var.e == null) {
                        wg5Var.setTranslationX(0.0f);
                        wg5Var.setTranslationY(0.0f);
                    } else {
                        cg5 cg5Var4 = wg5Var.e;
                        if (cg5Var4 != null) {
                            cg5Var3 = cg5Var4;
                        } else {
                            eg9Var = ef5Var;
                        }
                        float x3 = ((eg9Var.getX() + cg5Var3.getX()) - wg5Var.getLeft()) - rd5Var.getLeft();
                        float y3 = ((eg9Var.getY() + (cg5Var3.getY() + bm.M(2.0f))) - wg5Var.getTop()) - rd5Var.getTop();
                        float f11 = 1.0f - f10;
                        float f12 = f10 * 0.0f;
                        wg5Var.setTranslationX((x3 * f11) + f12);
                        wg5Var.setTranslationY((y3 * f11) + f12);
                    }
                    sg5Var.setRoundCorners(bm.M(8.0f));
                    ag5 ag5Var2 = wg5Var.d;
                    if (ag5Var2 != null) {
                        ag5Var2.setAlpha(f10);
                    }
                    if (!wg5Var.b && wg5Var.c == null && wg5Var.e == null) {
                        wg5Var.setAlpha(f10);
                    } else if (!wg5Var.F) {
                        wg5Var.setAlpha(1.0f);
                    }
                } else {
                    ag5 ag5Var3 = wg5Var.d;
                    if (ag5Var3 != null) {
                        nd5Var.getClass();
                        if (RecyclerView.T(ag5Var3) == -1 ? z : false) {
                            wg5Var.setAlpha(wg5Var.d.getAlpha());
                        } else if (wg5Var.c == null) {
                            if (wg5Var.w && !wg5Var.F) {
                                wg5Var.setAlpha(f10);
                            }
                            wg5Var.d.setAlpha(f10);
                            f10 = 1.0f;
                        } else {
                            wg5Var.d.setAlpha(1.0f);
                            if (wg5Var.w && !wg5Var.F) {
                                wg5Var.setAlpha(1.0f);
                            }
                        }
                        wg5Var.setTranslationX((nd5Var.getX() + wg5Var.d.getX()) - wg5Var.getLeft());
                        float f13 = 1.0f - f10;
                        wg5Var.setTranslationY((nd5Var.getY() + (wg5Var.d.getY() + (bm.M(2.0f) * f13))) - wg5Var.getTop());
                        sg5Var.setRoundCorners((bm.M(8.0f) * f13) + (bm.M(13.0f) * f10));
                    } else {
                        cg5 cg5Var5 = wg5Var.c;
                        if (cg5Var5 != null || wg5Var.e != null) {
                            cg5 cg5Var6 = wg5Var.e;
                            if (cg5Var6 == null) {
                                eg9Var = ef5Var;
                            } else if (cg5Var5 != null) {
                                arrayList = arrayList2;
                                if (!vf5.r5 || wg5Var.y.b) {
                                    eg9Var = ef5Var;
                                } else {
                                    cg5Var5 = cg5Var6;
                                }
                                wg5Var.setTranslationX(((eg9Var.getX() + cg5Var5.getX()) - wg5Var.getLeft()) - rd5Var.getLeft());
                                wg5Var.setTranslationY(((eg9Var.getY() + (cg5Var5.getY() + bm.M(2.0f))) - wg5Var.getTop()) - rd5Var.getTop());
                                sg5Var.setRoundCorners(bm.M(8.0f));
                                if (wg5Var.w && !wg5Var.F) {
                                    if (vf5.r5) {
                                        wg5Var.y0 = z;
                                        wg5Var.setAlpha(cg5Var5.getAlpha() * (1.0f - f10));
                                    } else if (wg5Var.c != null && wg5Var.e == null) {
                                        wg5Var.setAlpha(cg5Var5.getAlpha() * f10);
                                    }
                                }
                            } else {
                                cg5Var5 = cg5Var6;
                            }
                            arrayList = arrayList2;
                            wg5Var.setTranslationX(((eg9Var.getX() + cg5Var5.getX()) - wg5Var.getLeft()) - rd5Var.getLeft());
                            wg5Var.setTranslationY(((eg9Var.getY() + (cg5Var5.getY() + bm.M(2.0f))) - wg5Var.getTop()) - rd5Var.getTop());
                            sg5Var.setRoundCorners(bm.M(8.0f));
                            if (wg5Var.w) {
                                if (vf5.r5) {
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
        boolean z4 = vf5.r5;
        View view3 = vf5Var.v4;
        if (z4) {
            f2 = 1.0f;
            view3.setAlpha(1.0f);
            view.setAlpha(1.0f);
        } else {
            f2 = 1.0f;
            view3.setAlpha(1.0f - rd5Var.c);
            view.setAlpha(1.0f - rd5Var.c);
        }
        if (rd5Var.M0) {
            ef5Var.setAlpha(f2 - rd5Var.c);
        } else {
            ef5Var.setAlpha(f2);
        }
        super.dispatchDraw(canvas);
        if (vf5Var.r4) {
            return;
        }
        boolean z5 = vf5Var.U3;
        ki5 ki5Var4 = vf5Var.I4;
        RectF rectF = this.V;
        if (!z5) {
            if (ki5Var4 != null) {
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), vf5Var.H4);
                float y4 = ef5Var.getY();
                ef5Var.getY();
                ef5Var.getMeasuredHeight();
                if (!vf5Var.M4) {
                    if (vf5Var.L4 == null) {
                        wg5 wg5Var2 = vf5Var.K4;
                        if (wg5Var2 == null || !wg5Var2.w) {
                            return;
                        }
                        canvas.save();
                        canvas.translate(rd5Var.getX() + vf5Var.K4.getX(), rd5Var.getY() + vf5Var.K4.getY());
                        vf5Var.K4.draw(canvas);
                        canvas.restore();
                        return;
                    }
                    canvas.save();
                    canvas.translate(rd5Var.getX() + nd5Var.getX() + vf5Var.L4.getX(), rd5Var.getY() + nd5Var.getY() + vf5Var.L4.getY());
                    if (vf5Var.L4.getRenderer() == null || !vf5Var.L4.getRenderer().w || vf5Var.L4.getRenderer().b) {
                        vf5Var.L4.draw(canvas);
                    } else {
                        vf5Var.L4.getRenderer().draw(canvas);
                    }
                    vf5Var.L4.c(canvas);
                    canvas.restore();
                    return;
                }
                int childCount = ef5Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt3 = ef5Var.getChildAt(i6);
                    if (childAt3 == vf5Var.I4) {
                        float max = Math.max(ef5Var.getLeft(), childAt3.getX() + ef5Var.getLeft());
                        float max2 = Math.max(y4, childAt3.getY() + ef5Var.getY());
                        float min = Math.min(ef5Var.getRight(), childAt3.getX() + ef5Var.getLeft() + childAt3.getMeasuredWidth());
                        float min2 = Math.min(ef5Var.getY() + ef5Var.getMeasuredHeight(), childAt3.getY() + ef5Var.getY() + vf5Var.I4.getClipHeight());
                        if (max2 < min2) {
                            if (childAt3.getAlpha() != 1.0f) {
                                canvas2 = canvas;
                                canvas2.saveLayerAlpha(max, max2, min, min2, (int) (childAt3.getAlpha() * 255.0f), 31);
                            } else {
                                canvas2 = canvas;
                                canvas2.save();
                            }
                            canvas2.clipRect(max, max2, min, getMeasuredHeight());
                            canvas2.translate(childAt3.getX() + ef5Var.getLeft(), childAt3.getY() + ef5Var.getY());
                            float alpha = vf5Var.H4.getAlpha() / 100.0f;
                            rectF.set(0.0f, 0.0f, childAt3.getMeasuredWidth(), (int) (((vf5Var.I4.getClipHeight() - vf5Var.I4.getMeasuredHeight()) * (1.0f - f73.g.getInterpolation(1.0f - alpha))) + vf5Var.I4.getMeasuredHeight()));
                            ki5 ki5Var5 = vf5Var.I4;
                            paint.getColor();
                            wva[] wvaVarArr = ki5Var5.d;
                            if (TextUtils.isEmpty(wvaVarArr[4].getText())) {
                                alpha = 0.0f;
                            }
                            wvaVarArr[4].setFullAlpha(alpha);
                            wvaVarArr[4].h(0, 0);
                            ki5Var5.invalidate();
                            canvas2.drawRoundRect(rectF, bm.M(13.0f), bm.M(13.0f), paint);
                            childAt3.draw(canvas2);
                            canvas2.restore();
                        }
                    }
                }
                return;
            }
            return;
        }
        if (ki5Var4 != null) {
            if (vf5Var.V3) {
                canvas3 = canvas;
            } else {
                canvas3 = canvas;
                canvas3.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), vf5Var.H4);
            }
            float y5 = ef5Var.getY();
            float[] fArr2 = new float[8];
            Path path2 = new Path();
            int childCount2 = ef5Var.getChildCount();
            float y6 = ef5Var.getY() + ef5Var.getMeasuredHeight();
            if (vf5Var.M4) {
                int i7 = 0;
                while (true) {
                    if (i7 >= childCount2) {
                        ki5Var = null;
                        break;
                    }
                    View childAt4 = ef5Var.getChildAt(i7);
                    ki5Var = vf5Var.I4;
                    if (childAt4 == ki5Var) {
                        break;
                    } else {
                        i7++;
                    }
                }
            } else {
                ki5Var = vf5Var.I4;
            }
            if (ki5Var != null && y5 < y6) {
                canvas3.save();
                if (vf5Var.L4 == null) {
                    f3 = 255.0f;
                    canvas3.clipRect(0.0f, (1.0f - vf5Var.S3) * y5, getMeasuredWidth(), (getMeasuredHeight() * vf5Var.S3) + ((1.0f - vf5Var.S3) * y6));
                } else {
                    f3 = 255.0f;
                }
                if (vf5Var.M4) {
                    measuredWidth = ((vd5Var.getMeasuredWidth() + vd5Var.getTop()) * vf5Var.S3) + ((1.0f - vf5Var.S3) * (ki5Var.getY() + ef5Var.getY()));
                    left = (vd5Var.getLeft() * vf5Var.S3) + ((1.0f - vf5Var.S3) * (ki5Var.getX() + ef5Var.getLeft()));
                } else {
                    measuredWidth = vd5Var.getMeasuredWidth() + vd5Var.getTop();
                    left = vd5Var.getLeft();
                }
                float f14 = measuredWidth;
                canvas3.translate(left, f14);
                if (vf5Var.M4) {
                    fArr = fArr2;
                    path = path2;
                    ki5Var2 = ki5Var;
                    canvas3.save();
                } else {
                    fArr = fArr2;
                    ki5Var2 = ki5Var;
                    path = path2;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, ki5Var.getMeasuredWidth(), ki5Var.getClipHeight(), (int) (vf5Var.S3 * f3), 31);
                }
                float clipHeight = (int) (((ki5Var2.getClipHeight() - ki5Var2.getMeasuredHeight()) * (1.0f - f73.g.getInterpolation(1.0f - vf5Var.S3))) + ki5Var2.getMeasuredHeight());
                rectF.set(0.0f, 0.0f, ki5Var2.getMeasuredWidth(), clipHeight);
                ki5 ki5Var6 = ki5Var2;
                ki5Var6.setProgressToAvatarPreview(vf5Var.M4 ? vf5Var.S3 : 1.0f);
                for (int i8 = 0; i8 < 4; i8++) {
                    fArr[i8] = (1.0f - vf5Var.S3) * bm.M(13.0f);
                    fArr[i8 + 4] = bm.M(13.0f);
                }
                path.reset();
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                path.close();
                canvas3.drawPath(path, paint);
                ki5Var6.draw(canvas3);
                canvas3.restore();
                canvas3.restore();
                if (vf5Var.T3 != null) {
                    float f15 = f14 + clipHeight;
                    float measuredWidth2 = (getMeasuredWidth() - vf5Var.T3.getMeasuredWidth()) - bm.M(14.0f);
                    if (vf5Var.S3 != 1.0f) {
                        canvas3.saveLayerAlpha(measuredWidth2, f15, vf5Var.T3.getMeasuredWidth() + measuredWidth2, vf5Var.T3.getMeasuredHeight() + f15, (int) (vf5Var.S3 * f3), 31);
                    } else {
                        canvas3.save();
                    }
                    vf5Var.T3.setTranslationX(measuredWidth2 - r4.getLeft());
                    vf5Var.T3.setTranslationY(f15 - r4.getTop());
                    float f16 = (vf5Var.S3 * 0.2f) + 0.8f;
                    canvas3.scale(f16, f16, (vf5Var.T3.getMeasuredWidth() / 2.0f) + measuredWidth2, f15);
                    canvas3.translate(measuredWidth2, f15);
                    vf5Var.T3.draw(canvas3);
                    canvas3.restore();
                }
            }
            if (vf5Var.R3.n) {
                return;
            }
            canvas3.save();
            if (vf5Var.M4 && vf5Var.L4 == null) {
                canvas3.clipRect(0.0f, (1.0f - vf5Var.S3) * y5, getMeasuredWidth(), (getMeasuredHeight() * vf5Var.S3) + ((1.0f - vf5Var.S3) * y6));
            }
            canvas3.scale(vd5Var.getScaleX(), vd5Var.getScaleY(), vd5Var.getX(), vd5Var.getY());
            canvas3.translate(vd5Var.getX(), vd5Var.getY());
            vd5Var.draw(canvas3);
            canvas3.restore();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        vf5 vf5Var = this.e0;
        ed5 ed5Var = vf5Var.k1;
        nd5 nd5Var = vf5Var.a4;
        ef5 ef5Var = vf5Var.F1;
        rd5 rd5Var = vf5Var.P3;
        if (vf5Var.g4) {
            if (view == ef5Var) {
                int childCount = ef5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = ef5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == rd5Var || view == ed5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (vf5.r5 || rd5Var.c != 1.0f || (view != vf5Var.D1 && view != vf5Var.V1 && view != vf5Var.C1 && view != vf5Var.T2 && view != vf5Var.q3)) {
            if (vf5Var.r4 && view == rd5Var) {
                canvas.save();
                canvas.translate(nd5Var.getX() + rd5Var.getX(), nd5Var.getY() + rd5Var.getY());
                nd5Var.draw(canvas);
                canvas.restore();
                return true;
            }
            if (view != vf5Var.o4 && view != vf5Var.T3 && view != vf5Var.I4 && (!vf5Var.Z3 || !vf5Var.V3 || (view != ef5Var && view != ed5Var && view != vf5Var.R1 && view != vf5Var.g3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override // nwa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e0.O1.I();
    }

    @Override // nwa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e0.O1.K();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int M = bm.M(74.0f);
        vf5 vf5Var = this.e0;
        ImageReceiver imageReceiver = vf5Var.O1;
        Drawable drawable = vf5Var.U1;
        rd5 rd5Var = vf5Var.P3;
        float f2 = vf5Var.o2 - M;
        int M2 = bm.M(15.0f) + getMeasuredHeight();
        int i = vf5Var.r0;
        int i2 = M2 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - vf5Var.r0) / ((M - vf5Var.r0) - bm.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - r2) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        vf5Var.J1();
        if (rd5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                eyb.q0.setColor(vf5Var.K3);
                float f3 = vf5Var.s0;
                float f4 = vf5Var.r0 + paddingTop;
                float measuredWidth = getMeasuredWidth() - vf5Var.s0;
                float M3 = vf5Var.r0 + paddingTop + bm.M(24.0f);
                RectF rectF = this.V;
                rectF.set(f3, f4, measuredWidth, M3);
                canvas.drawRoundRect(rectF, bm.M(12.0f) * f, bm.M(12.0f) * f, eyb.q0);
            }
            eyb.q0.setColor(Color.argb((int) (vf5Var.D1.getAlpha() * 255.0f), (int) (Color.red(vf5Var.K3) * 0.8f), (int) (Color.green(vf5Var.K3) * 0.8f), (int) (Color.blue(vf5Var.K3) * 0.8f)));
            canvas.drawRect(vf5Var.s0, 0.0f, getMeasuredWidth() - vf5Var.s0, (int) (vf5Var.f0 * 1.0f), eyb.q0);
            ne5 ne5Var = vf5Var.p2;
            if (ne5Var != null) {
                eyb.q0.setColor(ne5Var.getBackgroundColor());
                canvas.drawRect(vf5Var.s0, 0.0f, getMeasuredWidth() - vf5Var.s0, (int) (vf5Var.f0 * 1.0f), eyb.q0);
            }
        }
        if (rd5Var.c != 0.0f) {
            eyb.q0.setColor(hp2.o(eyb.v0(null, eyb.Pg, false), (int) (rd5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), eyb.q0);
        }
        imageReceiver.i0((getMeasuredWidth() / 2.0f) - bm.M(30.0f), (getMeasuredHeight() / 2.0f) - bm.M(30.0f), bm.M(60.0f), bm.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        vf5 vf5Var = this.e0;
        vd5 vd5Var = vf5Var.o4;
        if (vf5Var.I4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = vf5Var.T3.getX();
            float y2 = vf5Var.T3.getY();
            float x3 = vf5Var.T3.getX() + vf5Var.T3.getMeasuredWidth();
            float y3 = vf5Var.T3.getY() + vf5Var.T3.getMeasuredHeight();
            RectF rectF = this.V;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(vd5Var.getX(), vd5Var.getY(), vd5Var.getX() + vd5Var.getMeasuredWidth(), vd5Var.getY() + vd5Var.getMeasuredWidth() + vf5Var.I4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                vf5Var.O0(true);
                return true;
            }
        }
        if (motionEvent.getAction() != 0 || vf5Var.o2 == 0.0f || motionEvent.getY() >= vf5Var.o2 - bm.M(37.0f) || vf5Var.D1.getAlpha() != 0.0f || vf5Var.U3 || vf5Var.p2 != null || vf5Var.P3.b) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        vf5Var.dismiss();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        vf5 vf5Var = this.e0;
        if (vf5Var.I4 == null || i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        vf5Var.O0(true);
        return true;
    }

    @Override // nwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        vf5 vf5Var = this.e0;
        View view = vf5Var.w4;
        View view2 = vf5Var.v4;
        ed5 ed5Var = vf5Var.k1;
        rd5 rd5Var = vf5Var.P3;
        ef5 ef5Var = vf5Var.F1;
        if (vf5.r5 && this.b0 != vf5Var.u4 && this.c0) {
            f = ef5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.b0 = vf5Var.u4;
        rd5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        rd5Var.s = false;
        vf5Var.A1();
        this.c0 = true;
        if (!z2 || ef5Var.getLeft() == f) {
            return;
        }
        float left = f - ef5Var.getLeft();
        ef5Var.setTranslationX(left);
        ed5Var.setTranslationX(left);
        view2.setTranslationX(left);
        view.setTranslationX(left);
        ViewPropertyAnimator duration = ef5Var.animate().translationX(0.0f).setDuration(350L);
        f73 f73Var = f73.f;
        duration.setInterpolator(f73Var).start();
        view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(f73Var).start();
        view.animate().translationX(0.0f).setDuration(350L).setInterpolator(f73Var).start();
        ed5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(f73Var).start();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int M;
        int i3;
        int e;
        vf5 vf5Var = this.e0;
        de5 de5Var = vf5Var.v1;
        kd5 kd5Var = vf5Var.C1;
        LinearLayout linearLayout = vf5Var.q3;
        pe5 pe5Var = vf5Var.D1;
        di5 di5Var = vf5Var.c4;
        bg5 bg5Var = vf5Var.d4;
        sh4 sh4Var = vf5Var.N1;
        wwc wwcVar = vf5Var.r1;
        wva wvaVar = vf5Var.J1;
        View view = vf5Var.V1;
        View view2 = vf5Var.w4;
        View view3 = vf5Var.v4;
        ArrayList arrayList = vf5Var.N3;
        wva wvaVar2 = vf5Var.L1;
        be5 be5Var = vf5Var.w1;
        ArrayList arrayList2 = vf5Var.O3;
        eg9 eg9Var = vf5Var.b4;
        rd5 rd5Var = vf5Var.P3;
        ef5 ef5Var = vf5Var.F1;
        nd5 nd5Var = vf5Var.a4;
        int size = View.MeasureSpec.getSize(i2);
        this.U = true;
        boolean z2 = View.MeasureSpec.getSize(i) > size && !bm.R1();
        LaunchActivity launchActivity = vf5Var.X1;
        if (launchActivity != null && bm.I1(launchActivity)) {
            z2 = vf5.q5;
        }
        View.MeasureSpec.getSize(i);
        rd5Var.getClass();
        boolean z3 = bm.R1() && View.MeasureSpec.getSize(i) > size && !vf5Var.d1();
        if (vf5.q5 != z2) {
            vf5.q5 = z2;
            if (wwcVar.getMeasuredWidth() == 0) {
                int i4 = wwcVar.getLayoutParams().width;
            }
            vf5Var.V = false;
            sh4Var.x1(vf5.q5 ? 6 : 2);
            ef5Var.d0();
            nd5Var.d0();
            this.a0 = true;
            TextView textView = vf5Var.H1;
            if (textView != null) {
                textView.setVisibility(!vf5.q5 ? 0 : 8);
            }
        }
        if (vf5.r5 != z3) {
            vf5.r5 = z3;
            eg9Var.setVisibility(z3 ? 0 : 8);
            ef5Var.d0();
            nd5Var.d0();
            z = true;
            this.a0 = true;
        } else {
            z = true;
        }
        if (this.a0) {
            vf5Var.y0(z);
            vf5Var.E1.f();
            bg5Var.G(eg9Var, false);
            if (vf5.r5) {
                di5Var.I(eg9Var, false);
            }
            eg9Var.setVisibility(vf5.r5 ? 0 : 8);
            di5Var.H(eg9Var, vf5.r5 && !rd5Var.b, true);
            boolean z4 = vf5.r5;
            vf5Var.B4 = !z4 || rd5Var.b;
            boolean z5 = !z4 && rd5Var.b;
            bg5Var.F(nd5Var, z5);
            nd5Var.setVisibility(z5 ? 0 : 8);
            ef5Var.setVisibility((vf5.r5 || !rd5Var.b) ? 0 : 8);
            sh4Var.x1(vf5.q5 ? 6 : 2);
            vf5Var.G1(false, false);
            ef5Var.d0();
            nd5Var.d0();
            bm.Y3(ef5Var);
            this.a0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            rd5Var.setIsTablet(vf5.r5);
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ((wg5) arrayList2.get(i5)).j(true);
            }
        }
        int paddingTop = (size - getPaddingTop()) - (vf5Var.d1() ? bm.M(72.0f) : bm.M(245.0f));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) rd5Var.getLayoutParams();
        if (vf5.r5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) vf5Var.Y1[i6].getLayoutParams();
            if (vf5.r5) {
                layoutParams2.rightMargin = bm.M(328.0f);
            } else {
                layoutParams2.rightMargin = bm.M(8.0f);
            }
        }
        if (eg9Var != null) {
            ((FrameLayout.LayoutParams) eg9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (be5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) be5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        int M2 = bm.M(vf5Var.d1() ? 40.0f : 90.0f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ef5Var.getLayoutParams();
        if (vf5.r5) {
            layoutParams3.gravity = vf5Var.u4 ? 5 : 1;
            layoutParams3.width = bm.M(320.0f);
            int M3 = bm.M(4.0f);
            layoutParams3.leftMargin = M3;
            layoutParams3.rightMargin = M3;
            layoutParams3.bottomMargin = M2;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            M = bm.M(60.0f);
            f = 90.0f;
        } else {
            f = 90.0f;
            if (vf5.q5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = bm.M(14.0f);
                layoutParams3.rightMargin = bm.M(90.0f);
                layoutParams3.leftMargin = bm.M(14.0f);
                M = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                M = bm.M(60.0f);
                layoutParams3.bottomMargin = M2;
                layoutParams3.topMargin = bm.M(14.0f) + a.getCurrentActionBarHeight();
                int M4 = bm.M(14.0f);
                layoutParams3.leftMargin = M4;
                layoutParams3.rightMargin = M4;
            }
        }
        if (!vf5.q5 || vf5.r5) {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M2;
            if (vf5.r5) {
                layoutParams4.gravity = vf5Var.u4 ? 85 : 81;
                layoutParams4.width = bm.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M2;
            if (vf5.r5) {
                layoutParams5.gravity = vf5Var.u4 ? 85 : 81;
                layoutParams5.width = bm.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        } else {
            view3.setVisibility(8);
            view2.setVisibility(8);
        }
        if (vf5.q5) {
            nd5Var.setPadding(0, bm.M(9.0f), 0, bm.M(9.0f));
        } else {
            nd5Var.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) vf5Var.k1.getLayoutParams();
        if (vf5.r5) {
            layoutParams6.width = bm.M(320.0f);
            layoutParams6.height = bm.M(120.0f);
            layoutParams6.gravity = vf5Var.u4 ? 85 : 81;
            layoutParams6.rightMargin = 0;
        } else if (vf5.q5) {
            layoutParams6.width = bm.M(f);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = bm.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (!vf5.q5 || vf5.r5) {
            ((FrameLayout.LayoutParams) pe5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) kd5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        } else {
            ((FrameLayout.LayoutParams) pe5Var.getLayoutParams()).rightMargin = bm.M(f);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = bm.M(f);
            ((FrameLayout.LayoutParams) kd5Var.getLayoutParams()).rightMargin = bm.M(f);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = bm.M(f);
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) nd5Var.getLayoutParams();
        if (vf5.q5) {
            if (!((ob6) nd5Var.getLayoutManager()).o) {
                ((ob6) nd5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = bm.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = bm.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((ob6) nd5Var.getLayoutManager()).o) {
                ((ob6) nd5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = bm.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = bm.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        de5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) de5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (be5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) be5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(bm.M(259.0f), (paddingTop / 5) * 3);
        if (vf5.r5) {
            e = 0;
            i3 = 0;
        } else {
            i3 = 0;
            e = e37.e(8.0f, paddingTop - max, 0);
        }
        if (ef5Var.getPaddingTop() != e || ef5Var.getPaddingBottom() != M) {
            ef5Var.setPadding(i3, e, i3, M);
        }
        if (wvaVar2 != null) {
            int M5 = ((bm.M(60.0f) + (paddingTop - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) wvaVar.getLayoutParams();
            layoutParams9.topMargin = M5 - bm.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) wvaVar2.getLayoutParams();
            layoutParams10.topMargin = bm.M(80.0f) + M5;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) vf5Var.K1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (bm.M(20.0f) + layoutParams10.topMargin <= size - bm.M(231.0f)) {
                    wvaVar.setVisibility(0);
                    wvaVar2.setVisibility(0);
                    layoutParams11.topMargin = M5;
                }
            }
            wvaVar.setVisibility(4);
            wvaVar2.setVisibility(4);
            layoutParams11.topMargin = M5 - bm.M(20.0f);
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ((wg5) arrayList.get(i7)).g(rd5Var.b, true);
        }
        this.U = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.W) {
            this.W = measuredHeight;
            vf5Var.O0(false);
        }
        vf5Var.f4.f = getMeasuredWidth();
        vf5Var.J0();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.e0.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.U) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.e0.J1();
    }
}
