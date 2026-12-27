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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class uk5 extends c5b {
    public boolean a0;
    public final RectF b0;
    public int c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public final HashMap g0;
    public final /* synthetic */ nl5 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk5(nl5 nl5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.h0 = nl5Var;
        this.a0 = false;
        this.b0 = new RectF();
        this.g0 = new HashMap();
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
        bo5 bo5Var;
        float f3;
        float measuredWidth;
        float left;
        float[] fArr;
        Path path;
        bo5 bo5Var2;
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
        nl5 nl5Var = this.h0;
        View view = nl5Var.z4;
        ArrayList arrayList2 = nl5Var.Q3;
        hm5 hm5Var = nl5Var.U1;
        Paint paint = nl5Var.v2;
        ej5 ej5Var = nl5Var.d4;
        mj5 mj5Var = nl5Var.r4;
        ij5 ij5Var = nl5Var.S3;
        wk5 wk5Var = nl5Var.I1;
        boolean z3 = true;
        if (nl5Var.j4 || nl5Var.u4 || Build.VERSION.SDK_INT < 31 || !canvas.isHardwareAccelerated() || an.n0) {
            f = 1.0f;
        } else {
            if (nl5Var.F4 == null) {
                nl5Var.F4 = new RenderNode("CallActivity.Blur");
                int o = pwa.o();
                if (o == 1) {
                    M = an.M(12.0f);
                } else if (o != 2) {
                    M = an.M(15.0f);
                } else {
                    f4 = an.p;
                    nl5Var.G4 = f4;
                    ColorMatrix colorMatrix = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                    int o2 = pwa.o();
                    float f5 = o2 == 1 ? o2 != 2 ? 3.0f : 60.0f : 4.0f;
                    RenderNode renderNode = nl5Var.F4;
                    f = 1.0f;
                    tileMode = Shader.TileMode.DECAL;
                    renderNode.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix))));
                    hm5Var.setBlurRoot(this);
                    RenderNode renderNode2 = nl5Var.F4;
                    float f6 = nl5Var.G4;
                    hm5Var.Y0 = renderNode2;
                    hm5Var.Z0 = f6;
                    vl6 vl6Var = nl5Var.j3;
                    vl6Var.d = this;
                    vl6Var.b = renderNode2;
                    vl6Var.c = f6;
                }
                f4 = M;
                nl5Var.G4 = f4;
                ColorMatrix colorMatrix2 = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                int o22 = pwa.o();
                if (o22 == 1) {
                }
                RenderNode renderNode3 = nl5Var.F4;
                f = 1.0f;
                tileMode = Shader.TileMode.DECAL;
                renderNode3.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix2))));
                hm5Var.setBlurRoot(this);
                RenderNode renderNode22 = nl5Var.F4;
                float f62 = nl5Var.G4;
                hm5Var.Y0 = renderNode22;
                hm5Var.Z0 = f62;
                vl6 vl6Var2 = nl5Var.j3;
                vl6Var2.d = this;
                vl6Var2.b = renderNode22;
                vl6Var2.c = f62;
            } else {
                f = 1.0f;
            }
            int round = Math.round(getMeasuredWidth() / nl5Var.G4);
            int round2 = Math.round(getMeasuredHeight() / nl5Var.G4);
            nl5Var.j4 = true;
            nl5Var.F4.setPosition(0, 0, round, round2);
            RecordingCanvas beginRecording = nl5Var.F4.beginRecording();
            float f7 = f / nl5Var.G4;
            beginRecording.scale(f7, f7);
            dispatchDraw(beginRecording);
            nl5Var.F4.endRecording();
            nl5Var.j4 = false;
        }
        for (int i = 0; i < wk5Var.getChildCount(); i++) {
            View childAt = wk5Var.getChildAt(i);
            if (childAt instanceof bo5) {
                ((bo5) childAt).setDrawAvatar(true);
            }
            if (!(childAt instanceof ul5)) {
                if (childAt.getMeasuredWidth() != wk5Var.getMeasuredWidth()) {
                    childAt.setTranslationX((wk5Var.getMeasuredWidth() - childAt.getMeasuredWidth()) >> 1);
                } else {
                    childAt.setTranslationX(0.0f);
                }
            }
        }
        if (ij5Var.r == null) {
            z = true;
            for (int i2 = 0; i2 < ej5Var.getChildCount(); i2++) {
                ((sl5) ej5Var.getChildAt(i2)).setProgressToFullscreen(1.0f);
            }
        } else if (ej5Var.getVisibility() == 0) {
            HashMap hashMap2 = this.g0;
            hashMap2.clear();
            int i3 = 0;
            while (i3 < wk5Var.getChildCount()) {
                View childAt2 = wk5Var.getChildAt(i3);
                if (childAt2.isAttachedToWindow()) {
                    if (childAt2 instanceof ul5) {
                        wk5Var.getClass();
                        if (RecyclerView.U(childAt2) >= 0) {
                            ul5 ul5Var = (ul5) childAt2;
                            z2 = z3;
                            if (ul5Var.getRenderer() != ij5Var.H) {
                                hashMap2.put(ul5Var.getParticipant(), childAt2);
                            }
                        }
                    }
                    z2 = z3;
                    if (childAt2 instanceof bo5) {
                        wk5Var.getClass();
                        if (RecyclerView.U(childAt2) >= 0) {
                            bo5 bo5Var3 = (bo5) childAt2;
                            hashMap2.put(bo5Var3.getParticipant(), bo5Var3);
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
            while (i4 < ej5Var.getChildCount()) {
                sl5 sl5Var = (sl5) ej5Var.getChildAt(i4);
                View view2 = (View) hashMap2.get(sl5Var.getVideoParticipant());
                if (view2 == null) {
                    view2 = (View) hashMap2.get(sl5Var.getParticipant());
                }
                float f8 = ij5Var.c;
                if (!nl5Var.C4.k()) {
                    sl5Var.setAlpha(f);
                }
                if (view2 != null) {
                    if (view2 instanceof ul5) {
                        ul5 ul5Var2 = (ul5) view2;
                        x = (wk5Var.getX() + ul5Var2.getLeft()) - ij5Var.getLeft();
                        y = (wk5Var.getY() + ul5Var2.getTop()) - ij5Var.getTop();
                        x2 = ej5Var.getX() + sl5Var.getLeft();
                        y2 = ej5Var.getY() + sl5Var.getTop();
                        hashMap = hashMap2;
                    } else {
                        x = ((wk5Var.getX() + r6.getLeft()) - ij5Var.getLeft()) + r6.getAvatarImageView().getLeft() + (r6.getAvatarImageView().getMeasuredWidth() >> 1);
                        y = ((wk5Var.getY() + r6.getTop()) - ij5Var.getTop()) + r6.getAvatarImageView().getTop() + (r6.getAvatarImageView().getMeasuredHeight() >> 1);
                        x2 = ej5Var.getX() + sl5Var.getLeft() + (sl5Var.getMeasuredWidth() >> 1);
                        hashMap = hashMap2;
                        y2 = ej5Var.getY() + sl5Var.getTop() + (sl5Var.getMeasuredHeight() >> 1);
                        ((bo5) view2).setDrawAvatar(false);
                    }
                    float f9 = 1.0f - f8;
                    sl5Var.setTranslationX((x - x2) * f9);
                    sl5Var.setTranslationY((y - y2) * f9);
                    sl5Var.setScaleX(1.0f);
                    sl5Var.setScaleY(1.0f);
                    sl5Var.setProgressToFullscreen(f8);
                } else {
                    hashMap = hashMap2;
                    sl5Var.setScaleX(1.0f);
                    sl5Var.setScaleY(1.0f);
                    sl5Var.setTranslationX(0.0f);
                    sl5Var.setTranslationY(0.0f);
                    sl5Var.setProgressToFullscreen(1.0f);
                    if (sl5Var.getRenderer() == null) {
                        sl5Var.setAlpha(f8);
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
            nm5 nm5Var = (nm5) arrayList2.get(i5);
            pn9 pn9Var = nl5Var.e4;
            jm5 jm5Var = nm5Var.a;
            if (!nm5Var.h && !nm5Var.f && !nm5Var.S) {
                nm5Var.B0 = false;
                float f10 = ij5Var.c;
                if (nm5Var.r || nm5Var.b) {
                    arrayList = arrayList2;
                    ul5 ul5Var3 = nm5Var.c;
                    if (ul5Var3 == null && nm5Var.e == null) {
                        nm5Var.setTranslationX(0.0f);
                        nm5Var.setTranslationY(0.0f);
                    } else {
                        ul5 ul5Var4 = nm5Var.e;
                        if (ul5Var4 != null) {
                            ul5Var3 = ul5Var4;
                        } else {
                            pn9Var = wk5Var;
                        }
                        float x3 = ((pn9Var.getX() + ul5Var3.getX()) - nm5Var.getLeft()) - ij5Var.getLeft();
                        float y3 = ((pn9Var.getY() + (ul5Var3.getY() + an.M(2.0f))) - nm5Var.getTop()) - ij5Var.getTop();
                        float f11 = 1.0f - f10;
                        float f12 = f10 * 0.0f;
                        nm5Var.setTranslationX((x3 * f11) + f12);
                        nm5Var.setTranslationY((y3 * f11) + f12);
                    }
                    jm5Var.setRoundCorners(an.M(8.0f));
                    sl5 sl5Var2 = nm5Var.d;
                    if (sl5Var2 != null) {
                        sl5Var2.setAlpha(f10);
                    }
                    if (!nm5Var.b && nm5Var.c == null && nm5Var.e == null) {
                        nm5Var.setAlpha(f10);
                    } else if (!nm5Var.I) {
                        nm5Var.setAlpha(1.0f);
                    }
                } else {
                    sl5 sl5Var3 = nm5Var.d;
                    if (sl5Var3 != null) {
                        ej5Var.getClass();
                        if (RecyclerView.U(sl5Var3) == -1 ? z : false) {
                            nm5Var.setAlpha(nm5Var.d.getAlpha());
                        } else if (nm5Var.c == null) {
                            if (nm5Var.w && !nm5Var.I) {
                                nm5Var.setAlpha(f10);
                            }
                            nm5Var.d.setAlpha(f10);
                            f10 = 1.0f;
                        } else {
                            nm5Var.d.setAlpha(1.0f);
                            if (nm5Var.w && !nm5Var.I) {
                                nm5Var.setAlpha(1.0f);
                            }
                        }
                        nm5Var.setTranslationX((ej5Var.getX() + nm5Var.d.getX()) - nm5Var.getLeft());
                        float f13 = 1.0f - f10;
                        nm5Var.setTranslationY((ej5Var.getY() + (nm5Var.d.getY() + (an.M(2.0f) * f13))) - nm5Var.getTop());
                        jm5Var.setRoundCorners((an.M(8.0f) * f13) + (an.M(13.0f) * f10));
                    } else {
                        ul5 ul5Var5 = nm5Var.c;
                        if (ul5Var5 != null || nm5Var.e != null) {
                            ul5 ul5Var6 = nm5Var.e;
                            if (ul5Var6 == null) {
                                pn9Var = wk5Var;
                            } else if (ul5Var5 != null) {
                                arrayList = arrayList2;
                                if (!nl5.u5 || nm5Var.y.b) {
                                    pn9Var = wk5Var;
                                } else {
                                    ul5Var5 = ul5Var6;
                                }
                                nm5Var.setTranslationX(((pn9Var.getX() + ul5Var5.getX()) - nm5Var.getLeft()) - ij5Var.getLeft());
                                nm5Var.setTranslationY(((pn9Var.getY() + (ul5Var5.getY() + an.M(2.0f))) - nm5Var.getTop()) - ij5Var.getTop());
                                jm5Var.setRoundCorners(an.M(8.0f));
                                if (nm5Var.w && !nm5Var.I) {
                                    if (nl5.u5) {
                                        nm5Var.B0 = z;
                                        nm5Var.setAlpha(ul5Var5.getAlpha() * (1.0f - f10));
                                    } else if (nm5Var.c != null && nm5Var.e == null) {
                                        nm5Var.setAlpha(ul5Var5.getAlpha() * f10);
                                    }
                                }
                            } else {
                                ul5Var5 = ul5Var6;
                            }
                            arrayList = arrayList2;
                            nm5Var.setTranslationX(((pn9Var.getX() + ul5Var5.getX()) - nm5Var.getLeft()) - ij5Var.getLeft());
                            nm5Var.setTranslationY(((pn9Var.getY() + (ul5Var5.getY() + an.M(2.0f))) - nm5Var.getTop()) - ij5Var.getTop());
                            jm5Var.setRoundCorners(an.M(8.0f));
                            if (nm5Var.w) {
                                if (nl5.u5) {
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
        boolean z4 = nl5.u5;
        View view3 = nl5Var.y4;
        if (z4) {
            f2 = 1.0f;
            view3.setAlpha(1.0f);
            view.setAlpha(1.0f);
        } else {
            f2 = 1.0f;
            view3.setAlpha(1.0f - ij5Var.c);
            view.setAlpha(1.0f - ij5Var.c);
        }
        if (ij5Var.P0) {
            wk5Var.setAlpha(f2 - ij5Var.c);
        } else {
            wk5Var.setAlpha(f2);
        }
        super.dispatchDraw(canvas);
        if (nl5Var.u4) {
            return;
        }
        boolean z5 = nl5Var.X3;
        bo5 bo5Var4 = nl5Var.L4;
        RectF rectF = this.b0;
        if (!z5) {
            if (bo5Var4 != null) {
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), nl5Var.K4);
                float y4 = wk5Var.getY();
                wk5Var.getY();
                wk5Var.getMeasuredHeight();
                if (!nl5Var.P4) {
                    if (nl5Var.O4 == null) {
                        nm5 nm5Var2 = nl5Var.N4;
                        if (nm5Var2 == null || !nm5Var2.w) {
                            return;
                        }
                        canvas.save();
                        canvas.translate(ij5Var.getX() + nl5Var.N4.getX(), ij5Var.getY() + nl5Var.N4.getY());
                        nl5Var.N4.draw(canvas);
                        canvas.restore();
                        return;
                    }
                    canvas.save();
                    canvas.translate(ij5Var.getX() + ej5Var.getX() + nl5Var.O4.getX(), ij5Var.getY() + ej5Var.getY() + nl5Var.O4.getY());
                    if (nl5Var.O4.getRenderer() == null || !nl5Var.O4.getRenderer().w || nl5Var.O4.getRenderer().b) {
                        nl5Var.O4.draw(canvas);
                    } else {
                        nl5Var.O4.getRenderer().draw(canvas);
                    }
                    nl5Var.O4.c(canvas);
                    canvas.restore();
                    return;
                }
                int childCount = wk5Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt3 = wk5Var.getChildAt(i6);
                    if (childAt3 == nl5Var.L4) {
                        float max = Math.max(wk5Var.getLeft(), childAt3.getX() + wk5Var.getLeft());
                        float max2 = Math.max(y4, childAt3.getY() + wk5Var.getY());
                        float min = Math.min(wk5Var.getRight(), childAt3.getX() + wk5Var.getLeft() + childAt3.getMeasuredWidth());
                        float min2 = Math.min(wk5Var.getY() + wk5Var.getMeasuredHeight(), childAt3.getY() + wk5Var.getY() + nl5Var.L4.getClipHeight());
                        if (max2 < min2) {
                            if (childAt3.getAlpha() != 1.0f) {
                                canvas2 = canvas;
                                canvas2.saveLayerAlpha(max, max2, min, min2, (int) (childAt3.getAlpha() * 255.0f), 31);
                            } else {
                                canvas2 = canvas;
                                canvas2.save();
                            }
                            canvas2.clipRect(max, max2, min, getMeasuredHeight());
                            canvas2.translate(childAt3.getX() + wk5Var.getLeft(), childAt3.getY() + wk5Var.getY());
                            float alpha = nl5Var.K4.getAlpha() / 100.0f;
                            rectF.set(0.0f, 0.0f, childAt3.getMeasuredWidth(), (int) (((nl5Var.L4.getClipHeight() - nl5Var.L4.getMeasuredHeight()) * (1.0f - c93.g.getInterpolation(1.0f - alpha))) + nl5Var.L4.getMeasuredHeight()));
                            bo5 bo5Var5 = nl5Var.L4;
                            paint.getColor();
                            j4b[] j4bVarArr = bo5Var5.d;
                            if (TextUtils.isEmpty(j4bVarArr[4].getText())) {
                                alpha = 0.0f;
                            }
                            j4bVarArr[4].setFullAlpha(alpha);
                            j4bVarArr[4].h(0, 0);
                            bo5Var5.invalidate();
                            canvas2.drawRoundRect(rectF, an.M(13.0f), an.M(13.0f), paint);
                            childAt3.draw(canvas2);
                            canvas2.restore();
                        }
                    }
                }
                return;
            }
            return;
        }
        if (bo5Var4 != null) {
            if (nl5Var.Y3) {
                canvas3 = canvas;
            } else {
                canvas3 = canvas;
                canvas3.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), nl5Var.K4);
            }
            float y5 = wk5Var.getY();
            float[] fArr2 = new float[8];
            Path path2 = new Path();
            int childCount2 = wk5Var.getChildCount();
            float y6 = wk5Var.getY() + wk5Var.getMeasuredHeight();
            if (nl5Var.P4) {
                int i7 = 0;
                while (true) {
                    if (i7 >= childCount2) {
                        bo5Var = null;
                        break;
                    }
                    View childAt4 = wk5Var.getChildAt(i7);
                    bo5Var = nl5Var.L4;
                    if (childAt4 == bo5Var) {
                        break;
                    } else {
                        i7++;
                    }
                }
            } else {
                bo5Var = nl5Var.L4;
            }
            if (bo5Var != null && y5 < y6) {
                canvas3.save();
                if (nl5Var.O4 == null) {
                    f3 = 255.0f;
                    canvas3.clipRect(0.0f, (1.0f - nl5Var.V3) * y5, getMeasuredWidth(), (getMeasuredHeight() * nl5Var.V3) + ((1.0f - nl5Var.V3) * y6));
                } else {
                    f3 = 255.0f;
                }
                if (nl5Var.P4) {
                    measuredWidth = ((mj5Var.getMeasuredWidth() + mj5Var.getTop()) * nl5Var.V3) + ((1.0f - nl5Var.V3) * (bo5Var.getY() + wk5Var.getY()));
                    left = (mj5Var.getLeft() * nl5Var.V3) + ((1.0f - nl5Var.V3) * (bo5Var.getX() + wk5Var.getLeft()));
                } else {
                    measuredWidth = mj5Var.getMeasuredWidth() + mj5Var.getTop();
                    left = mj5Var.getLeft();
                }
                float f14 = measuredWidth;
                canvas3.translate(left, f14);
                if (nl5Var.P4) {
                    fArr = fArr2;
                    path = path2;
                    bo5Var2 = bo5Var;
                    canvas3.save();
                } else {
                    fArr = fArr2;
                    bo5Var2 = bo5Var;
                    path = path2;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, bo5Var.getMeasuredWidth(), bo5Var.getClipHeight(), (int) (nl5Var.V3 * f3), 31);
                }
                float clipHeight = (int) (((bo5Var2.getClipHeight() - bo5Var2.getMeasuredHeight()) * (1.0f - c93.g.getInterpolation(1.0f - nl5Var.V3))) + bo5Var2.getMeasuredHeight());
                rectF.set(0.0f, 0.0f, bo5Var2.getMeasuredWidth(), clipHeight);
                bo5 bo5Var6 = bo5Var2;
                bo5Var6.setProgressToAvatarPreview(nl5Var.P4 ? nl5Var.V3 : 1.0f);
                for (int i8 = 0; i8 < 4; i8++) {
                    fArr[i8] = (1.0f - nl5Var.V3) * an.M(13.0f);
                    fArr[i8 + 4] = an.M(13.0f);
                }
                path.reset();
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                path.close();
                canvas3.drawPath(path, paint);
                bo5Var6.draw(canvas3);
                canvas3.restore();
                canvas3.restore();
                if (nl5Var.W3 != null) {
                    float f15 = f14 + clipHeight;
                    float measuredWidth2 = (getMeasuredWidth() - nl5Var.W3.getMeasuredWidth()) - an.M(14.0f);
                    if (nl5Var.V3 != 1.0f) {
                        canvas3.saveLayerAlpha(measuredWidth2, f15, nl5Var.W3.getMeasuredWidth() + measuredWidth2, nl5Var.W3.getMeasuredHeight() + f15, (int) (nl5Var.V3 * f3), 31);
                    } else {
                        canvas3.save();
                    }
                    nl5Var.W3.setTranslationX(measuredWidth2 - r4.getLeft());
                    nl5Var.W3.setTranslationY(f15 - r4.getTop());
                    float f16 = (nl5Var.V3 * 0.2f) + 0.8f;
                    canvas3.scale(f16, f16, (nl5Var.W3.getMeasuredWidth() / 2.0f) + measuredWidth2, f15);
                    canvas3.translate(measuredWidth2, f15);
                    nl5Var.W3.draw(canvas3);
                    canvas3.restore();
                }
            }
            if (nl5Var.U3.n) {
                return;
            }
            canvas3.save();
            if (nl5Var.P4 && nl5Var.O4 == null) {
                canvas3.clipRect(0.0f, (1.0f - nl5Var.V3) * y5, getMeasuredWidth(), (getMeasuredHeight() * nl5Var.V3) + ((1.0f - nl5Var.V3) * y6));
            }
            canvas3.scale(mj5Var.getScaleX(), mj5Var.getScaleY(), mj5Var.getX(), mj5Var.getY());
            canvas3.translate(mj5Var.getX(), mj5Var.getY());
            mj5Var.draw(canvas3);
            canvas3.restore();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        nl5 nl5Var = this.h0;
        vi5 vi5Var = nl5Var.n1;
        ej5 ej5Var = nl5Var.d4;
        wk5 wk5Var = nl5Var.I1;
        ij5 ij5Var = nl5Var.S3;
        if (nl5Var.j4) {
            if (view == wk5Var) {
                int childCount = wk5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = wk5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == ij5Var || view == vi5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (nl5.u5 || ij5Var.c != 1.0f || (view != nl5Var.G1 && view != nl5Var.Y1 && view != nl5Var.F1 && view != nl5Var.W2 && view != nl5Var.t3)) {
            if (nl5Var.u4 && view == ij5Var) {
                canvas.save();
                canvas.translate(ej5Var.getX() + ij5Var.getX(), ej5Var.getY() + ij5Var.getY());
                ej5Var.draw(canvas);
                canvas.restore();
                return true;
            }
            if (view != nl5Var.r4 && view != nl5Var.W3 && view != nl5Var.L4 && (!nl5Var.c4 || !nl5Var.Y3 || (view != wk5Var && view != vi5Var && view != nl5Var.U1 && view != nl5Var.j3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override // c5b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.h0.R1.H();
    }

    @Override // c5b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h0.R1.J();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int M = an.M(74.0f);
        nl5 nl5Var = this.h0;
        ImageReceiver imageReceiver = nl5Var.R1;
        Drawable drawable = nl5Var.X1;
        ij5 ij5Var = nl5Var.S3;
        float f2 = nl5Var.r2 - M;
        int M2 = an.M(15.0f) + getMeasuredHeight();
        int i = nl5Var.u0;
        int i2 = M2 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - nl5Var.u0) / ((M - nl5Var.u0) - an.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - r2) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        nl5Var.K1();
        if (ij5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                fqd.q0.setColor(nl5Var.N3);
                float f3 = nl5Var.v0;
                float f4 = nl5Var.u0 + paddingTop;
                float measuredWidth = getMeasuredWidth() - nl5Var.v0;
                float M3 = nl5Var.u0 + paddingTop + an.M(24.0f);
                RectF rectF = this.b0;
                rectF.set(f3, f4, measuredWidth, M3);
                canvas.drawRoundRect(rectF, an.M(12.0f) * f, an.M(12.0f) * f, fqd.q0);
            }
            fqd.q0.setColor(Color.argb((int) (nl5Var.G1.getAlpha() * 255.0f), (int) (Color.red(nl5Var.N3) * 0.8f), (int) (Color.green(nl5Var.N3) * 0.8f), (int) (Color.blue(nl5Var.N3) * 0.8f)));
            canvas.drawRect(nl5Var.v0, 0.0f, getMeasuredWidth() - nl5Var.v0, (int) (nl5Var.i0 * 1.0f), fqd.q0);
            ek5 ek5Var = nl5Var.s2;
            if (ek5Var != null) {
                fqd.q0.setColor(ek5Var.getBackgroundColor());
                canvas.drawRect(nl5Var.v0, 0.0f, getMeasuredWidth() - nl5Var.v0, (int) (nl5Var.i0 * 1.0f), fqd.q0);
            }
        }
        if (ij5Var.c != 0.0f) {
            fqd.q0.setColor(fr2.p(fqd.v0(null, fqd.Pg, false), (int) (ij5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), fqd.q0);
        }
        imageReceiver.h0((getMeasuredWidth() / 2.0f) - an.M(30.0f), (getMeasuredHeight() / 2.0f) - an.M(30.0f), an.M(60.0f), an.M(60.0f));
        imageReceiver.g(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        nl5 nl5Var = this.h0;
        mj5 mj5Var = nl5Var.r4;
        if (nl5Var.L4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = nl5Var.W3.getX();
            float y2 = nl5Var.W3.getY();
            float x3 = nl5Var.W3.getX() + nl5Var.W3.getMeasuredWidth();
            float y3 = nl5Var.W3.getY() + nl5Var.W3.getMeasuredHeight();
            RectF rectF = this.b0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(mj5Var.getX(), mj5Var.getY(), mj5Var.getX() + mj5Var.getMeasuredWidth(), mj5Var.getY() + mj5Var.getMeasuredWidth() + nl5Var.L4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                nl5Var.P0(true);
                return true;
            }
        }
        if (motionEvent.getAction() != 0 || nl5Var.r2 == 0.0f || motionEvent.getY() >= nl5Var.r2 - an.M(37.0f) || nl5Var.G1.getAlpha() != 0.0f || nl5Var.X3 || nl5Var.s2 != null || nl5Var.S3.b) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        nl5Var.dismiss();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        nl5 nl5Var = this.h0;
        if (nl5Var.L4 == null || i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        nl5Var.P0(true);
        return true;
    }

    @Override // c5b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        nl5 nl5Var = this.h0;
        View view = nl5Var.z4;
        View view2 = nl5Var.y4;
        vi5 vi5Var = nl5Var.n1;
        ij5 ij5Var = nl5Var.S3;
        wk5 wk5Var = nl5Var.I1;
        if (nl5.u5 && this.e0 != nl5Var.x4 && this.f0) {
            f = wk5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.e0 = nl5Var.x4;
        ij5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        ij5Var.s = false;
        nl5Var.B1();
        this.f0 = true;
        if (!z2 || wk5Var.getLeft() == f) {
            return;
        }
        float left = f - wk5Var.getLeft();
        wk5Var.setTranslationX(left);
        vi5Var.setTranslationX(left);
        view2.setTranslationX(left);
        view.setTranslationX(left);
        ViewPropertyAnimator duration = wk5Var.animate().translationX(0.0f).setDuration(350L);
        c93 c93Var = c93.f;
        duration.setInterpolator(c93Var).start();
        view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(c93Var).start();
        view.animate().translationX(0.0f).setDuration(350L).setInterpolator(c93Var).start();
        vi5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(c93Var).start();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int M;
        int i3;
        int d;
        nl5 nl5Var = this.h0;
        uj5 uj5Var = nl5Var.y1;
        bj5 bj5Var = nl5Var.F1;
        LinearLayout linearLayout = nl5Var.t3;
        gk5 gk5Var = nl5Var.G1;
        un5 un5Var = nl5Var.f4;
        tl5 tl5Var = nl5Var.g4;
        dm4 dm4Var = nl5Var.Q1;
        lre lreVar = nl5Var.u1;
        j4b j4bVar = nl5Var.M1;
        View view = nl5Var.Y1;
        View view2 = nl5Var.z4;
        View view3 = nl5Var.y4;
        ArrayList arrayList = nl5Var.Q3;
        j4b j4bVar2 = nl5Var.O1;
        sj5 sj5Var = nl5Var.z1;
        ArrayList arrayList2 = nl5Var.R3;
        pn9 pn9Var = nl5Var.e4;
        ij5 ij5Var = nl5Var.S3;
        wk5 wk5Var = nl5Var.I1;
        ej5 ej5Var = nl5Var.d4;
        int size = View.MeasureSpec.getSize(i2);
        this.a0 = true;
        boolean z2 = View.MeasureSpec.getSize(i) > size && !an.S1();
        LaunchActivity launchActivity = nl5Var.a2;
        if (launchActivity != null && an.J1(launchActivity)) {
            z2 = nl5.t5;
        }
        View.MeasureSpec.getSize(i);
        ij5Var.getClass();
        boolean z3 = an.S1() && View.MeasureSpec.getSize(i) > size && !nl5Var.e1();
        if (nl5.t5 != z2) {
            nl5.t5 = z2;
            if (lreVar.getMeasuredWidth() == 0) {
                int i4 = lreVar.getLayoutParams().width;
            }
            nl5Var.Y = false;
            dm4Var.x1(nl5.t5 ? 6 : 2);
            wk5Var.e0();
            ej5Var.e0();
            this.d0 = true;
            TextView textView = nl5Var.K1;
            if (textView != null) {
                textView.setVisibility(!nl5.t5 ? 0 : 8);
            }
        }
        if (nl5.u5 != z3) {
            nl5.u5 = z3;
            pn9Var.setVisibility(z3 ? 0 : 8);
            wk5Var.e0();
            ej5Var.e0();
            z = true;
            this.d0 = true;
        } else {
            z = true;
        }
        if (this.d0) {
            nl5Var.z0(z);
            nl5Var.H1.f();
            tl5Var.G(pn9Var, false);
            if (nl5.u5) {
                un5Var.I(pn9Var, false);
            }
            pn9Var.setVisibility(nl5.u5 ? 0 : 8);
            un5Var.H(pn9Var, nl5.u5 && !ij5Var.b, true);
            boolean z4 = nl5.u5;
            nl5Var.E4 = !z4 || ij5Var.b;
            boolean z5 = !z4 && ij5Var.b;
            tl5Var.F(ej5Var, z5);
            ej5Var.setVisibility(z5 ? 0 : 8);
            wk5Var.setVisibility((nl5.u5 || !ij5Var.b) ? 0 : 8);
            dm4Var.x1(nl5.t5 ? 6 : 2);
            nl5Var.H1(false, false);
            wk5Var.e0();
            ej5Var.e0();
            an.a4(wk5Var);
            this.d0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            ij5Var.setIsTablet(nl5.u5);
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ((nm5) arrayList2.get(i5)).j(true);
            }
        }
        int paddingTop = (size - getPaddingTop()) - (nl5Var.e1() ? an.M(72.0f) : an.M(245.0f));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ij5Var.getLayoutParams();
        if (nl5.u5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) nl5Var.b2[i6].getLayoutParams();
            if (nl5.u5) {
                layoutParams2.rightMargin = an.M(328.0f);
            } else {
                layoutParams2.rightMargin = an.M(8.0f);
            }
        }
        if (pn9Var != null) {
            ((FrameLayout.LayoutParams) pn9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (sj5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) sj5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        int M2 = an.M(nl5Var.e1() ? 40.0f : 90.0f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) wk5Var.getLayoutParams();
        if (nl5.u5) {
            layoutParams3.gravity = nl5Var.x4 ? 5 : 1;
            layoutParams3.width = an.M(320.0f);
            int M3 = an.M(4.0f);
            layoutParams3.leftMargin = M3;
            layoutParams3.rightMargin = M3;
            layoutParams3.bottomMargin = M2;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            M = an.M(60.0f);
            f = 90.0f;
        } else {
            f = 90.0f;
            if (nl5.t5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = an.M(14.0f);
                layoutParams3.rightMargin = an.M(90.0f);
                layoutParams3.leftMargin = an.M(14.0f);
                M = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                M = an.M(60.0f);
                layoutParams3.bottomMargin = M2;
                layoutParams3.topMargin = an.M(14.0f) + a.getCurrentActionBarHeight();
                int M4 = an.M(14.0f);
                layoutParams3.leftMargin = M4;
                layoutParams3.rightMargin = M4;
            }
        }
        if (!nl5.t5 || nl5.u5) {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M2;
            if (nl5.u5) {
                layoutParams4.gravity = nl5Var.x4 ? 85 : 81;
                layoutParams4.width = an.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M2;
            if (nl5.u5) {
                layoutParams5.gravity = nl5Var.x4 ? 85 : 81;
                layoutParams5.width = an.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        } else {
            view3.setVisibility(8);
            view2.setVisibility(8);
        }
        if (nl5.t5) {
            ej5Var.setPadding(0, an.M(9.0f), 0, an.M(9.0f));
        } else {
            ej5Var.setPadding(an.M(9.0f), 0, an.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) nl5Var.n1.getLayoutParams();
        if (nl5.u5) {
            layoutParams6.width = an.M(320.0f);
            layoutParams6.height = an.M(120.0f);
            layoutParams6.gravity = nl5Var.x4 ? 85 : 81;
            layoutParams6.rightMargin = 0;
        } else if (nl5.t5) {
            layoutParams6.width = an.M(f);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = an.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (!nl5.t5 || nl5.u5) {
            ((FrameLayout.LayoutParams) gk5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) bj5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        } else {
            ((FrameLayout.LayoutParams) gk5Var.getLayoutParams()).rightMargin = an.M(f);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = an.M(f);
            ((FrameLayout.LayoutParams) bj5Var.getLayoutParams()).rightMargin = an.M(f);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = an.M(f);
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) ej5Var.getLayoutParams();
        if (nl5.t5) {
            if (!((vh6) ej5Var.getLayoutManager()).o) {
                ((vh6) ej5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = an.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = an.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((vh6) ej5Var.getLayoutManager()).o) {
                ((vh6) ej5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = an.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = an.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        uj5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) uj5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (sj5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) sj5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(an.M(259.0f), (paddingTop / 5) * 3);
        if (nl5.u5) {
            d = 0;
            i3 = 0;
        } else {
            i3 = 0;
            d = cz6.d(8.0f, paddingTop - max, 0);
        }
        if (wk5Var.getPaddingTop() != d || wk5Var.getPaddingBottom() != M) {
            wk5Var.setPadding(i3, d, i3, M);
        }
        if (j4bVar2 != null) {
            int M5 = ((an.M(60.0f) + (paddingTop - d)) / 2) + d;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) j4bVar.getLayoutParams();
            layoutParams9.topMargin = M5 - an.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) j4bVar2.getLayoutParams();
            layoutParams10.topMargin = an.M(80.0f) + M5;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) nl5Var.N1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (an.M(20.0f) + layoutParams10.topMargin <= size - an.M(231.0f)) {
                    j4bVar.setVisibility(0);
                    j4bVar2.setVisibility(0);
                    layoutParams11.topMargin = M5;
                }
            }
            j4bVar.setVisibility(4);
            j4bVar2.setVisibility(4);
            layoutParams11.topMargin = M5 - an.M(20.0f);
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ((nm5) arrayList.get(i7)).g(ij5Var.b, true);
        }
        this.a0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.c0) {
            this.c0 = measuredHeight;
            nl5Var.P0(false);
        }
        nl5Var.i4.f = getMeasuredWidth();
        nl5Var.K0();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.h0.L && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.a0) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.h0.K1();
    }
}
