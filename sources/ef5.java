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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ef5 extends pwa {
    public boolean U;
    public final RectF V;
    public int W;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public final HashMap d0;
    public final /* synthetic */ xf5 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef5(xf5 xf5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.e0 = xf5Var;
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
        mi5 mi5Var;
        float f3;
        float measuredWidth;
        float left;
        float[] fArr;
        Path path;
        mi5 mi5Var2;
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
        xf5 xf5Var = this.e0;
        View view = xf5Var.w4;
        ArrayList arrayList2 = xf5Var.N3;
        rg5 rg5Var = xf5Var.R1;
        Paint paint = xf5Var.s2;
        pd5 pd5Var = xf5Var.a4;
        xd5 xd5Var = xf5Var.o4;
        td5 td5Var = xf5Var.P3;
        gf5 gf5Var = xf5Var.F1;
        boolean z3 = true;
        if (xf5Var.g4 || xf5Var.r4 || Build.VERSION.SDK_INT < 31 || !canvas.isHardwareAccelerated() || bm.n0) {
            f = 1.0f;
        } else {
            if (xf5Var.C4 == null) {
                xf5Var.C4 = new RenderNode("CallActivity.Blur");
                int o = joa.o();
                if (o == 1) {
                    M = bm.M(12.0f);
                } else if (o != 2) {
                    M = bm.M(15.0f);
                } else {
                    f4 = bm.p;
                    xf5Var.D4 = f4;
                    ColorMatrix colorMatrix = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                    int o2 = joa.o();
                    float f5 = o2 == 1 ? o2 != 2 ? 3.0f : 60.0f : 4.0f;
                    RenderNode renderNode = xf5Var.C4;
                    f = 1.0f;
                    tileMode = Shader.TileMode.DECAL;
                    renderNode.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix))));
                    rg5Var.setBlurRoot(this);
                    RenderNode renderNode2 = xf5Var.C4;
                    float f6 = xf5Var.D4;
                    rg5Var.V0 = renderNode2;
                    rg5Var.W0 = f6;
                    qf6 qf6Var = xf5Var.g3;
                    qf6Var.d = this;
                    qf6Var.b = renderNode2;
                    qf6Var.c = f6;
                }
                f4 = M;
                xf5Var.D4 = f4;
                ColorMatrix colorMatrix2 = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                int o22 = joa.o();
                if (o22 == 1) {
                }
                RenderNode renderNode3 = xf5Var.C4;
                f = 1.0f;
                tileMode = Shader.TileMode.DECAL;
                renderNode3.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix2))));
                rg5Var.setBlurRoot(this);
                RenderNode renderNode22 = xf5Var.C4;
                float f62 = xf5Var.D4;
                rg5Var.V0 = renderNode22;
                rg5Var.W0 = f62;
                qf6 qf6Var2 = xf5Var.g3;
                qf6Var2.d = this;
                qf6Var2.b = renderNode22;
                qf6Var2.c = f62;
            } else {
                f = 1.0f;
            }
            int round = Math.round(getMeasuredWidth() / xf5Var.D4);
            int round2 = Math.round(getMeasuredHeight() / xf5Var.D4);
            xf5Var.g4 = true;
            xf5Var.C4.setPosition(0, 0, round, round2);
            RecordingCanvas beginRecording = xf5Var.C4.beginRecording();
            float f7 = f / xf5Var.D4;
            beginRecording.scale(f7, f7);
            dispatchDraw(beginRecording);
            xf5Var.C4.endRecording();
            xf5Var.g4 = false;
        }
        for (int i = 0; i < gf5Var.getChildCount(); i++) {
            View childAt = gf5Var.getChildAt(i);
            if (childAt instanceof mi5) {
                ((mi5) childAt).setDrawAvatar(true);
            }
            if (!(childAt instanceof eg5)) {
                if (childAt.getMeasuredWidth() != gf5Var.getMeasuredWidth()) {
                    childAt.setTranslationX((gf5Var.getMeasuredWidth() - childAt.getMeasuredWidth()) >> 1);
                } else {
                    childAt.setTranslationX(0.0f);
                }
            }
        }
        if (td5Var.r == null) {
            z = true;
            for (int i2 = 0; i2 < pd5Var.getChildCount(); i2++) {
                ((cg5) pd5Var.getChildAt(i2)).setProgressToFullscreen(1.0f);
            }
        } else if (pd5Var.getVisibility() == 0) {
            HashMap hashMap2 = this.d0;
            hashMap2.clear();
            int i3 = 0;
            while (i3 < gf5Var.getChildCount()) {
                View childAt2 = gf5Var.getChildAt(i3);
                if (childAt2.isAttachedToWindow()) {
                    if (childAt2 instanceof eg5) {
                        gf5Var.getClass();
                        if (RecyclerView.T(childAt2) >= 0) {
                            eg5 eg5Var = (eg5) childAt2;
                            z2 = z3;
                            if (eg5Var.getRenderer() != td5Var.E) {
                                hashMap2.put(eg5Var.getParticipant(), childAt2);
                            }
                        }
                    }
                    z2 = z3;
                    if (childAt2 instanceof mi5) {
                        gf5Var.getClass();
                        if (RecyclerView.T(childAt2) >= 0) {
                            mi5 mi5Var3 = (mi5) childAt2;
                            hashMap2.put(mi5Var3.getParticipant(), mi5Var3);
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
            while (i4 < pd5Var.getChildCount()) {
                cg5 cg5Var = (cg5) pd5Var.getChildAt(i4);
                View view2 = (View) hashMap2.get(cg5Var.getVideoParticipant());
                if (view2 == null) {
                    view2 = (View) hashMap2.get(cg5Var.getParticipant());
                }
                float f8 = td5Var.c;
                if (!xf5Var.z4.k()) {
                    cg5Var.setAlpha(f);
                }
                if (view2 != null) {
                    if (view2 instanceof eg5) {
                        eg5 eg5Var2 = (eg5) view2;
                        x = (gf5Var.getX() + eg5Var2.getLeft()) - td5Var.getLeft();
                        y = (gf5Var.getY() + eg5Var2.getTop()) - td5Var.getTop();
                        x2 = pd5Var.getX() + cg5Var.getLeft();
                        y2 = pd5Var.getY() + cg5Var.getTop();
                        hashMap = hashMap2;
                    } else {
                        x = ((gf5Var.getX() + r6.getLeft()) - td5Var.getLeft()) + r6.getAvatarImageView().getLeft() + (r6.getAvatarImageView().getMeasuredWidth() >> 1);
                        y = ((gf5Var.getY() + r6.getTop()) - td5Var.getTop()) + r6.getAvatarImageView().getTop() + (r6.getAvatarImageView().getMeasuredHeight() >> 1);
                        x2 = pd5Var.getX() + cg5Var.getLeft() + (cg5Var.getMeasuredWidth() >> 1);
                        hashMap = hashMap2;
                        y2 = pd5Var.getY() + cg5Var.getTop() + (cg5Var.getMeasuredHeight() >> 1);
                        ((mi5) view2).setDrawAvatar(false);
                    }
                    float f9 = 1.0f - f8;
                    cg5Var.setTranslationX((x - x2) * f9);
                    cg5Var.setTranslationY((y - y2) * f9);
                    cg5Var.setScaleX(1.0f);
                    cg5Var.setScaleY(1.0f);
                    cg5Var.setProgressToFullscreen(f8);
                } else {
                    hashMap = hashMap2;
                    cg5Var.setScaleX(1.0f);
                    cg5Var.setScaleY(1.0f);
                    cg5Var.setTranslationX(0.0f);
                    cg5Var.setTranslationY(0.0f);
                    cg5Var.setProgressToFullscreen(1.0f);
                    if (cg5Var.getRenderer() == null) {
                        cg5Var.setAlpha(f8);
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
            yg5 yg5Var = (yg5) arrayList2.get(i5);
            gg9 gg9Var = xf5Var.b4;
            ug5 ug5Var = yg5Var.a;
            if (!yg5Var.h && !yg5Var.f && !yg5Var.P) {
                yg5Var.y0 = false;
                float f10 = td5Var.c;
                if (yg5Var.r || yg5Var.b) {
                    arrayList = arrayList2;
                    eg5 eg5Var3 = yg5Var.c;
                    if (eg5Var3 == null && yg5Var.e == null) {
                        yg5Var.setTranslationX(0.0f);
                        yg5Var.setTranslationY(0.0f);
                    } else {
                        eg5 eg5Var4 = yg5Var.e;
                        if (eg5Var4 != null) {
                            eg5Var3 = eg5Var4;
                        } else {
                            gg9Var = gf5Var;
                        }
                        float x3 = ((gg9Var.getX() + eg5Var3.getX()) - yg5Var.getLeft()) - td5Var.getLeft();
                        float y3 = ((gg9Var.getY() + (eg5Var3.getY() + bm.M(2.0f))) - yg5Var.getTop()) - td5Var.getTop();
                        float f11 = 1.0f - f10;
                        float f12 = f10 * 0.0f;
                        yg5Var.setTranslationX((x3 * f11) + f12);
                        yg5Var.setTranslationY((y3 * f11) + f12);
                    }
                    ug5Var.setRoundCorners(bm.M(8.0f));
                    cg5 cg5Var2 = yg5Var.d;
                    if (cg5Var2 != null) {
                        cg5Var2.setAlpha(f10);
                    }
                    if (!yg5Var.b && yg5Var.c == null && yg5Var.e == null) {
                        yg5Var.setAlpha(f10);
                    } else if (!yg5Var.F) {
                        yg5Var.setAlpha(1.0f);
                    }
                } else {
                    cg5 cg5Var3 = yg5Var.d;
                    if (cg5Var3 != null) {
                        pd5Var.getClass();
                        if (RecyclerView.T(cg5Var3) == -1 ? z : false) {
                            yg5Var.setAlpha(yg5Var.d.getAlpha());
                        } else if (yg5Var.c == null) {
                            if (yg5Var.w && !yg5Var.F) {
                                yg5Var.setAlpha(f10);
                            }
                            yg5Var.d.setAlpha(f10);
                            f10 = 1.0f;
                        } else {
                            yg5Var.d.setAlpha(1.0f);
                            if (yg5Var.w && !yg5Var.F) {
                                yg5Var.setAlpha(1.0f);
                            }
                        }
                        yg5Var.setTranslationX((pd5Var.getX() + yg5Var.d.getX()) - yg5Var.getLeft());
                        float f13 = 1.0f - f10;
                        yg5Var.setTranslationY((pd5Var.getY() + (yg5Var.d.getY() + (bm.M(2.0f) * f13))) - yg5Var.getTop());
                        ug5Var.setRoundCorners((bm.M(8.0f) * f13) + (bm.M(13.0f) * f10));
                    } else {
                        eg5 eg5Var5 = yg5Var.c;
                        if (eg5Var5 != null || yg5Var.e != null) {
                            eg5 eg5Var6 = yg5Var.e;
                            if (eg5Var6 == null) {
                                gg9Var = gf5Var;
                            } else if (eg5Var5 != null) {
                                arrayList = arrayList2;
                                if (!xf5.r5 || yg5Var.y.b) {
                                    gg9Var = gf5Var;
                                } else {
                                    eg5Var5 = eg5Var6;
                                }
                                yg5Var.setTranslationX(((gg9Var.getX() + eg5Var5.getX()) - yg5Var.getLeft()) - td5Var.getLeft());
                                yg5Var.setTranslationY(((gg9Var.getY() + (eg5Var5.getY() + bm.M(2.0f))) - yg5Var.getTop()) - td5Var.getTop());
                                ug5Var.setRoundCorners(bm.M(8.0f));
                                if (yg5Var.w && !yg5Var.F) {
                                    if (xf5.r5) {
                                        yg5Var.y0 = z;
                                        yg5Var.setAlpha(eg5Var5.getAlpha() * (1.0f - f10));
                                    } else if (yg5Var.c != null && yg5Var.e == null) {
                                        yg5Var.setAlpha(eg5Var5.getAlpha() * f10);
                                    }
                                }
                            } else {
                                eg5Var5 = eg5Var6;
                            }
                            arrayList = arrayList2;
                            yg5Var.setTranslationX(((gg9Var.getX() + eg5Var5.getX()) - yg5Var.getLeft()) - td5Var.getLeft());
                            yg5Var.setTranslationY(((gg9Var.getY() + (eg5Var5.getY() + bm.M(2.0f))) - yg5Var.getTop()) - td5Var.getTop());
                            ug5Var.setRoundCorners(bm.M(8.0f));
                            if (yg5Var.w) {
                                if (xf5.r5) {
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
        boolean z4 = xf5.r5;
        View view3 = xf5Var.v4;
        if (z4) {
            f2 = 1.0f;
            view3.setAlpha(1.0f);
            view.setAlpha(1.0f);
        } else {
            f2 = 1.0f;
            view3.setAlpha(1.0f - td5Var.c);
            view.setAlpha(1.0f - td5Var.c);
        }
        if (td5Var.M0) {
            gf5Var.setAlpha(f2 - td5Var.c);
        } else {
            gf5Var.setAlpha(f2);
        }
        super.dispatchDraw(canvas);
        if (xf5Var.r4) {
            return;
        }
        boolean z5 = xf5Var.U3;
        mi5 mi5Var4 = xf5Var.I4;
        RectF rectF = this.V;
        if (!z5) {
            if (mi5Var4 != null) {
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), xf5Var.H4);
                float y4 = gf5Var.getY();
                gf5Var.getY();
                gf5Var.getMeasuredHeight();
                if (!xf5Var.M4) {
                    if (xf5Var.L4 == null) {
                        yg5 yg5Var2 = xf5Var.K4;
                        if (yg5Var2 == null || !yg5Var2.w) {
                            return;
                        }
                        canvas.save();
                        canvas.translate(td5Var.getX() + xf5Var.K4.getX(), td5Var.getY() + xf5Var.K4.getY());
                        xf5Var.K4.draw(canvas);
                        canvas.restore();
                        return;
                    }
                    canvas.save();
                    canvas.translate(td5Var.getX() + pd5Var.getX() + xf5Var.L4.getX(), td5Var.getY() + pd5Var.getY() + xf5Var.L4.getY());
                    if (xf5Var.L4.getRenderer() == null || !xf5Var.L4.getRenderer().w || xf5Var.L4.getRenderer().b) {
                        xf5Var.L4.draw(canvas);
                    } else {
                        xf5Var.L4.getRenderer().draw(canvas);
                    }
                    xf5Var.L4.c(canvas);
                    canvas.restore();
                    return;
                }
                int childCount = gf5Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt3 = gf5Var.getChildAt(i6);
                    if (childAt3 == xf5Var.I4) {
                        float max = Math.max(gf5Var.getLeft(), childAt3.getX() + gf5Var.getLeft());
                        float max2 = Math.max(y4, childAt3.getY() + gf5Var.getY());
                        float min = Math.min(gf5Var.getRight(), childAt3.getX() + gf5Var.getLeft() + childAt3.getMeasuredWidth());
                        float min2 = Math.min(gf5Var.getY() + gf5Var.getMeasuredHeight(), childAt3.getY() + gf5Var.getY() + xf5Var.I4.getClipHeight());
                        if (max2 < min2) {
                            if (childAt3.getAlpha() != 1.0f) {
                                canvas2 = canvas;
                                canvas2.saveLayerAlpha(max, max2, min, min2, (int) (childAt3.getAlpha() * 255.0f), 31);
                            } else {
                                canvas2 = canvas;
                                canvas2.save();
                            }
                            canvas2.clipRect(max, max2, min, getMeasuredHeight());
                            canvas2.translate(childAt3.getX() + gf5Var.getLeft(), childAt3.getY() + gf5Var.getY());
                            float alpha = xf5Var.H4.getAlpha() / 100.0f;
                            rectF.set(0.0f, 0.0f, childAt3.getMeasuredWidth(), (int) (((xf5Var.I4.getClipHeight() - xf5Var.I4.getMeasuredHeight()) * (1.0f - f73.g.getInterpolation(1.0f - alpha))) + xf5Var.I4.getMeasuredHeight()));
                            mi5 mi5Var5 = xf5Var.I4;
                            paint.getColor();
                            yva[] yvaVarArr = mi5Var5.d;
                            if (TextUtils.isEmpty(yvaVarArr[4].getText())) {
                                alpha = 0.0f;
                            }
                            yvaVarArr[4].setFullAlpha(alpha);
                            yvaVarArr[4].h(0, 0);
                            mi5Var5.invalidate();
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
        if (mi5Var4 != null) {
            if (xf5Var.V3) {
                canvas3 = canvas;
            } else {
                canvas3 = canvas;
                canvas3.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), xf5Var.H4);
            }
            float y5 = gf5Var.getY();
            float[] fArr2 = new float[8];
            Path path2 = new Path();
            int childCount2 = gf5Var.getChildCount();
            float y6 = gf5Var.getY() + gf5Var.getMeasuredHeight();
            if (xf5Var.M4) {
                int i7 = 0;
                while (true) {
                    if (i7 >= childCount2) {
                        mi5Var = null;
                        break;
                    }
                    View childAt4 = gf5Var.getChildAt(i7);
                    mi5Var = xf5Var.I4;
                    if (childAt4 == mi5Var) {
                        break;
                    } else {
                        i7++;
                    }
                }
            } else {
                mi5Var = xf5Var.I4;
            }
            if (mi5Var != null && y5 < y6) {
                canvas3.save();
                if (xf5Var.L4 == null) {
                    f3 = 255.0f;
                    canvas3.clipRect(0.0f, (1.0f - xf5Var.S3) * y5, getMeasuredWidth(), (getMeasuredHeight() * xf5Var.S3) + ((1.0f - xf5Var.S3) * y6));
                } else {
                    f3 = 255.0f;
                }
                if (xf5Var.M4) {
                    measuredWidth = ((xd5Var.getMeasuredWidth() + xd5Var.getTop()) * xf5Var.S3) + ((1.0f - xf5Var.S3) * (mi5Var.getY() + gf5Var.getY()));
                    left = (xd5Var.getLeft() * xf5Var.S3) + ((1.0f - xf5Var.S3) * (mi5Var.getX() + gf5Var.getLeft()));
                } else {
                    measuredWidth = xd5Var.getMeasuredWidth() + xd5Var.getTop();
                    left = xd5Var.getLeft();
                }
                float f14 = measuredWidth;
                canvas3.translate(left, f14);
                if (xf5Var.M4) {
                    fArr = fArr2;
                    path = path2;
                    mi5Var2 = mi5Var;
                    canvas3.save();
                } else {
                    fArr = fArr2;
                    mi5Var2 = mi5Var;
                    path = path2;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, mi5Var.getMeasuredWidth(), mi5Var.getClipHeight(), (int) (xf5Var.S3 * f3), 31);
                }
                float clipHeight = (int) (((mi5Var2.getClipHeight() - mi5Var2.getMeasuredHeight()) * (1.0f - f73.g.getInterpolation(1.0f - xf5Var.S3))) + mi5Var2.getMeasuredHeight());
                rectF.set(0.0f, 0.0f, mi5Var2.getMeasuredWidth(), clipHeight);
                mi5 mi5Var6 = mi5Var2;
                mi5Var6.setProgressToAvatarPreview(xf5Var.M4 ? xf5Var.S3 : 1.0f);
                for (int i8 = 0; i8 < 4; i8++) {
                    fArr[i8] = (1.0f - xf5Var.S3) * bm.M(13.0f);
                    fArr[i8 + 4] = bm.M(13.0f);
                }
                path.reset();
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                path.close();
                canvas3.drawPath(path, paint);
                mi5Var6.draw(canvas3);
                canvas3.restore();
                canvas3.restore();
                if (xf5Var.T3 != null) {
                    float f15 = f14 + clipHeight;
                    float measuredWidth2 = (getMeasuredWidth() - xf5Var.T3.getMeasuredWidth()) - bm.M(14.0f);
                    if (xf5Var.S3 != 1.0f) {
                        canvas3.saveLayerAlpha(measuredWidth2, f15, xf5Var.T3.getMeasuredWidth() + measuredWidth2, xf5Var.T3.getMeasuredHeight() + f15, (int) (xf5Var.S3 * f3), 31);
                    } else {
                        canvas3.save();
                    }
                    xf5Var.T3.setTranslationX(measuredWidth2 - r4.getLeft());
                    xf5Var.T3.setTranslationY(f15 - r4.getTop());
                    float f16 = (xf5Var.S3 * 0.2f) + 0.8f;
                    canvas3.scale(f16, f16, (xf5Var.T3.getMeasuredWidth() / 2.0f) + measuredWidth2, f15);
                    canvas3.translate(measuredWidth2, f15);
                    xf5Var.T3.draw(canvas3);
                    canvas3.restore();
                }
            }
            if (xf5Var.R3.n) {
                return;
            }
            canvas3.save();
            if (xf5Var.M4 && xf5Var.L4 == null) {
                canvas3.clipRect(0.0f, (1.0f - xf5Var.S3) * y5, getMeasuredWidth(), (getMeasuredHeight() * xf5Var.S3) + ((1.0f - xf5Var.S3) * y6));
            }
            canvas3.scale(xd5Var.getScaleX(), xd5Var.getScaleY(), xd5Var.getX(), xd5Var.getY());
            canvas3.translate(xd5Var.getX(), xd5Var.getY());
            xd5Var.draw(canvas3);
            canvas3.restore();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        xf5 xf5Var = this.e0;
        gd5 gd5Var = xf5Var.k1;
        pd5 pd5Var = xf5Var.a4;
        gf5 gf5Var = xf5Var.F1;
        td5 td5Var = xf5Var.P3;
        if (xf5Var.g4) {
            if (view == gf5Var) {
                int childCount = gf5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = gf5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == td5Var || view == gd5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (xf5.r5 || td5Var.c != 1.0f || (view != xf5Var.D1 && view != xf5Var.V1 && view != xf5Var.C1 && view != xf5Var.T2 && view != xf5Var.q3)) {
            if (xf5Var.r4 && view == td5Var) {
                canvas.save();
                canvas.translate(pd5Var.getX() + td5Var.getX(), pd5Var.getY() + td5Var.getY());
                pd5Var.draw(canvas);
                canvas.restore();
                return true;
            }
            if (view != xf5Var.o4 && view != xf5Var.T3 && view != xf5Var.I4 && (!xf5Var.Z3 || !xf5Var.V3 || (view != gf5Var && view != gd5Var && view != xf5Var.R1 && view != xf5Var.g3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override // pwa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e0.O1.I();
    }

    @Override // pwa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e0.O1.K();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int M = bm.M(74.0f);
        xf5 xf5Var = this.e0;
        ImageReceiver imageReceiver = xf5Var.O1;
        Drawable drawable = xf5Var.U1;
        td5 td5Var = xf5Var.P3;
        float f2 = xf5Var.o2 - M;
        int M2 = bm.M(15.0f) + getMeasuredHeight();
        int i = xf5Var.r0;
        int i2 = M2 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - xf5Var.r0) / ((M - xf5Var.r0) - bm.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - r2) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        xf5Var.J1();
        if (td5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                gyb.q0.setColor(xf5Var.K3);
                float f3 = xf5Var.s0;
                float f4 = xf5Var.r0 + paddingTop;
                float measuredWidth = getMeasuredWidth() - xf5Var.s0;
                float M3 = xf5Var.r0 + paddingTop + bm.M(24.0f);
                RectF rectF = this.V;
                rectF.set(f3, f4, measuredWidth, M3);
                canvas.drawRoundRect(rectF, bm.M(12.0f) * f, bm.M(12.0f) * f, gyb.q0);
            }
            gyb.q0.setColor(Color.argb((int) (xf5Var.D1.getAlpha() * 255.0f), (int) (Color.red(xf5Var.K3) * 0.8f), (int) (Color.green(xf5Var.K3) * 0.8f), (int) (Color.blue(xf5Var.K3) * 0.8f)));
            canvas.drawRect(xf5Var.s0, 0.0f, getMeasuredWidth() - xf5Var.s0, (int) (xf5Var.f0 * 1.0f), gyb.q0);
            pe5 pe5Var = xf5Var.p2;
            if (pe5Var != null) {
                gyb.q0.setColor(pe5Var.getBackgroundColor());
                canvas.drawRect(xf5Var.s0, 0.0f, getMeasuredWidth() - xf5Var.s0, (int) (xf5Var.f0 * 1.0f), gyb.q0);
            }
        }
        if (td5Var.c != 0.0f) {
            gyb.q0.setColor(hp2.o(gyb.v0(null, gyb.Pg, false), (int) (td5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), gyb.q0);
        }
        imageReceiver.i0((getMeasuredWidth() / 2.0f) - bm.M(30.0f), (getMeasuredHeight() / 2.0f) - bm.M(30.0f), bm.M(60.0f), bm.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        xf5 xf5Var = this.e0;
        xd5 xd5Var = xf5Var.o4;
        if (xf5Var.I4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = xf5Var.T3.getX();
            float y2 = xf5Var.T3.getY();
            float x3 = xf5Var.T3.getX() + xf5Var.T3.getMeasuredWidth();
            float y3 = xf5Var.T3.getY() + xf5Var.T3.getMeasuredHeight();
            RectF rectF = this.V;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(xd5Var.getX(), xd5Var.getY(), xd5Var.getX() + xd5Var.getMeasuredWidth(), xd5Var.getY() + xd5Var.getMeasuredWidth() + xf5Var.I4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                xf5Var.O0(true);
                return true;
            }
        }
        if (motionEvent.getAction() != 0 || xf5Var.o2 == 0.0f || motionEvent.getY() >= xf5Var.o2 - bm.M(37.0f) || xf5Var.D1.getAlpha() != 0.0f || xf5Var.U3 || xf5Var.p2 != null || xf5Var.P3.b) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        xf5Var.dismiss();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        xf5 xf5Var = this.e0;
        if (xf5Var.I4 == null || i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        xf5Var.O0(true);
        return true;
    }

    @Override // pwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        xf5 xf5Var = this.e0;
        View view = xf5Var.w4;
        View view2 = xf5Var.v4;
        gd5 gd5Var = xf5Var.k1;
        td5 td5Var = xf5Var.P3;
        gf5 gf5Var = xf5Var.F1;
        if (xf5.r5 && this.b0 != xf5Var.u4 && this.c0) {
            f = gf5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.b0 = xf5Var.u4;
        td5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        td5Var.s = false;
        xf5Var.A1();
        this.c0 = true;
        if (!z2 || gf5Var.getLeft() == f) {
            return;
        }
        float left = f - gf5Var.getLeft();
        gf5Var.setTranslationX(left);
        gd5Var.setTranslationX(left);
        view2.setTranslationX(left);
        view.setTranslationX(left);
        ViewPropertyAnimator duration = gf5Var.animate().translationX(0.0f).setDuration(350L);
        f73 f73Var = f73.f;
        duration.setInterpolator(f73Var).start();
        view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(f73Var).start();
        view.animate().translationX(0.0f).setDuration(350L).setInterpolator(f73Var).start();
        gd5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(f73Var).start();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int M;
        int i3;
        int e;
        xf5 xf5Var = this.e0;
        fe5 fe5Var = xf5Var.v1;
        md5 md5Var = xf5Var.C1;
        LinearLayout linearLayout = xf5Var.q3;
        re5 re5Var = xf5Var.D1;
        fi5 fi5Var = xf5Var.c4;
        dg5 dg5Var = xf5Var.d4;
        sh4 sh4Var = xf5Var.N1;
        ywc ywcVar = xf5Var.r1;
        yva yvaVar = xf5Var.J1;
        View view = xf5Var.V1;
        View view2 = xf5Var.w4;
        View view3 = xf5Var.v4;
        ArrayList arrayList = xf5Var.N3;
        yva yvaVar2 = xf5Var.L1;
        de5 de5Var = xf5Var.w1;
        ArrayList arrayList2 = xf5Var.O3;
        gg9 gg9Var = xf5Var.b4;
        td5 td5Var = xf5Var.P3;
        gf5 gf5Var = xf5Var.F1;
        pd5 pd5Var = xf5Var.a4;
        int size = View.MeasureSpec.getSize(i2);
        this.U = true;
        boolean z2 = View.MeasureSpec.getSize(i) > size && !bm.R1();
        LaunchActivity launchActivity = xf5Var.X1;
        if (launchActivity != null && bm.I1(launchActivity)) {
            z2 = xf5.q5;
        }
        View.MeasureSpec.getSize(i);
        td5Var.getClass();
        boolean z3 = bm.R1() && View.MeasureSpec.getSize(i) > size && !xf5Var.d1();
        if (xf5.q5 != z2) {
            xf5.q5 = z2;
            if (ywcVar.getMeasuredWidth() == 0) {
                int i4 = ywcVar.getLayoutParams().width;
            }
            xf5Var.V = false;
            sh4Var.x1(xf5.q5 ? 6 : 2);
            gf5Var.d0();
            pd5Var.d0();
            this.a0 = true;
            TextView textView = xf5Var.H1;
            if (textView != null) {
                textView.setVisibility(!xf5.q5 ? 0 : 8);
            }
        }
        if (xf5.r5 != z3) {
            xf5.r5 = z3;
            gg9Var.setVisibility(z3 ? 0 : 8);
            gf5Var.d0();
            pd5Var.d0();
            z = true;
            this.a0 = true;
        } else {
            z = true;
        }
        if (this.a0) {
            xf5Var.y0(z);
            xf5Var.E1.f();
            dg5Var.G(gg9Var, false);
            if (xf5.r5) {
                fi5Var.I(gg9Var, false);
            }
            gg9Var.setVisibility(xf5.r5 ? 0 : 8);
            fi5Var.H(gg9Var, xf5.r5 && !td5Var.b, true);
            boolean z4 = xf5.r5;
            xf5Var.B4 = !z4 || td5Var.b;
            boolean z5 = !z4 && td5Var.b;
            dg5Var.F(pd5Var, z5);
            pd5Var.setVisibility(z5 ? 0 : 8);
            gf5Var.setVisibility((xf5.r5 || !td5Var.b) ? 0 : 8);
            sh4Var.x1(xf5.q5 ? 6 : 2);
            xf5Var.G1(false, false);
            gf5Var.d0();
            pd5Var.d0();
            bm.Y3(gf5Var);
            this.a0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            td5Var.setIsTablet(xf5.r5);
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ((yg5) arrayList2.get(i5)).j(true);
            }
        }
        int paddingTop = (size - getPaddingTop()) - (xf5Var.d1() ? bm.M(72.0f) : bm.M(245.0f));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) td5Var.getLayoutParams();
        if (xf5.r5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) xf5Var.Y1[i6].getLayoutParams();
            if (xf5.r5) {
                layoutParams2.rightMargin = bm.M(328.0f);
            } else {
                layoutParams2.rightMargin = bm.M(8.0f);
            }
        }
        if (gg9Var != null) {
            ((FrameLayout.LayoutParams) gg9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (de5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) de5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        int M2 = bm.M(xf5Var.d1() ? 40.0f : 90.0f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) gf5Var.getLayoutParams();
        if (xf5.r5) {
            layoutParams3.gravity = xf5Var.u4 ? 5 : 1;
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
            if (xf5.q5) {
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
        if (!xf5.q5 || xf5.r5) {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M2;
            if (xf5.r5) {
                layoutParams4.gravity = xf5Var.u4 ? 85 : 81;
                layoutParams4.width = bm.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M2;
            if (xf5.r5) {
                layoutParams5.gravity = xf5Var.u4 ? 85 : 81;
                layoutParams5.width = bm.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        } else {
            view3.setVisibility(8);
            view2.setVisibility(8);
        }
        if (xf5.q5) {
            pd5Var.setPadding(0, bm.M(9.0f), 0, bm.M(9.0f));
        } else {
            pd5Var.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) xf5Var.k1.getLayoutParams();
        if (xf5.r5) {
            layoutParams6.width = bm.M(320.0f);
            layoutParams6.height = bm.M(120.0f);
            layoutParams6.gravity = xf5Var.u4 ? 85 : 81;
            layoutParams6.rightMargin = 0;
        } else if (xf5.q5) {
            layoutParams6.width = bm.M(f);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = bm.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (!xf5.q5 || xf5.r5) {
            ((FrameLayout.LayoutParams) re5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) md5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        } else {
            ((FrameLayout.LayoutParams) re5Var.getLayoutParams()).rightMargin = bm.M(f);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = bm.M(f);
            ((FrameLayout.LayoutParams) md5Var.getLayoutParams()).rightMargin = bm.M(f);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = bm.M(f);
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) pd5Var.getLayoutParams();
        if (xf5.q5) {
            if (!((qb6) pd5Var.getLayoutManager()).o) {
                ((qb6) pd5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = bm.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = bm.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((qb6) pd5Var.getLayoutManager()).o) {
                ((qb6) pd5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = bm.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = bm.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        fe5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) fe5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (de5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) de5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(bm.M(259.0f), (paddingTop / 5) * 3);
        if (xf5.r5) {
            e = 0;
            i3 = 0;
        } else {
            i3 = 0;
            e = g37.e(8.0f, paddingTop - max, 0);
        }
        if (gf5Var.getPaddingTop() != e || gf5Var.getPaddingBottom() != M) {
            gf5Var.setPadding(i3, e, i3, M);
        }
        if (yvaVar2 != null) {
            int M5 = ((bm.M(60.0f) + (paddingTop - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) yvaVar.getLayoutParams();
            layoutParams9.topMargin = M5 - bm.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) yvaVar2.getLayoutParams();
            layoutParams10.topMargin = bm.M(80.0f) + M5;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) xf5Var.K1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (bm.M(20.0f) + layoutParams10.topMargin <= size - bm.M(231.0f)) {
                    yvaVar.setVisibility(0);
                    yvaVar2.setVisibility(0);
                    layoutParams11.topMargin = M5;
                }
            }
            yvaVar.setVisibility(4);
            yvaVar2.setVisibility(4);
            layoutParams11.topMargin = M5 - bm.M(20.0f);
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ((yg5) arrayList.get(i7)).g(td5Var.b, true);
        }
        this.U = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.W) {
            this.W = measuredHeight;
            xf5Var.O0(false);
        }
        xf5Var.f4.f = getMeasuredWidth();
        xf5Var.J0();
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
