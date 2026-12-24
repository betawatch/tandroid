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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fl5 extends i6b {
    public boolean a0;
    public final RectF b0;
    public int c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public final HashMap g0;
    public final /* synthetic */ yl5 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl5(yl5 yl5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.h0 = yl5Var;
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
        mo5 mo5Var;
        float f3;
        float measuredWidth;
        float left;
        float[] fArr;
        Path path;
        mo5 mo5Var2;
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
        yl5 yl5Var = this.h0;
        View view = yl5Var.z4;
        ArrayList arrayList2 = yl5Var.Q3;
        sm5 sm5Var = yl5Var.U1;
        Paint paint = yl5Var.v2;
        pj5 pj5Var = yl5Var.d4;
        xj5 xj5Var = yl5Var.r4;
        tj5 tj5Var = yl5Var.S3;
        hl5 hl5Var = yl5Var.I1;
        boolean z3 = true;
        if (yl5Var.j4 || yl5Var.u4 || Build.VERSION.SDK_INT < 31 || !canvas.isHardwareAccelerated() || cn.n0) {
            f = 1.0f;
        } else {
            if (yl5Var.F4 == null) {
                yl5Var.F4 = new RenderNode("CallActivity.Blur");
                int o = yxa.o();
                if (o == 1) {
                    M = cn.M(12.0f);
                } else if (o != 2) {
                    M = cn.M(15.0f);
                } else {
                    f4 = cn.p;
                    yl5Var.G4 = f4;
                    ColorMatrix colorMatrix = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                    int o2 = yxa.o();
                    float f5 = o2 == 1 ? o2 != 2 ? 3.0f : 60.0f : 4.0f;
                    RenderNode renderNode = yl5Var.F4;
                    f = 1.0f;
                    tileMode = Shader.TileMode.DECAL;
                    renderNode.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix))));
                    sm5Var.setBlurRoot(this);
                    RenderNode renderNode2 = yl5Var.F4;
                    float f6 = yl5Var.G4;
                    sm5Var.Y0 = renderNode2;
                    sm5Var.Z0 = f6;
                    em6 em6Var = yl5Var.j3;
                    em6Var.d = this;
                    em6Var.b = renderNode2;
                    em6Var.c = f6;
                }
                f4 = M;
                yl5Var.G4 = f4;
                ColorMatrix colorMatrix2 = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                int o22 = yxa.o();
                if (o22 == 1) {
                }
                RenderNode renderNode3 = yl5Var.F4;
                f = 1.0f;
                tileMode = Shader.TileMode.DECAL;
                renderNode3.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix2))));
                sm5Var.setBlurRoot(this);
                RenderNode renderNode22 = yl5Var.F4;
                float f62 = yl5Var.G4;
                sm5Var.Y0 = renderNode22;
                sm5Var.Z0 = f62;
                em6 em6Var2 = yl5Var.j3;
                em6Var2.d = this;
                em6Var2.b = renderNode22;
                em6Var2.c = f62;
            } else {
                f = 1.0f;
            }
            int round = Math.round(getMeasuredWidth() / yl5Var.G4);
            int round2 = Math.round(getMeasuredHeight() / yl5Var.G4);
            yl5Var.j4 = true;
            yl5Var.F4.setPosition(0, 0, round, round2);
            RecordingCanvas beginRecording = yl5Var.F4.beginRecording();
            float f7 = f / yl5Var.G4;
            beginRecording.scale(f7, f7);
            dispatchDraw(beginRecording);
            yl5Var.F4.endRecording();
            yl5Var.j4 = false;
        }
        for (int i = 0; i < hl5Var.getChildCount(); i++) {
            View childAt = hl5Var.getChildAt(i);
            if (childAt instanceof mo5) {
                ((mo5) childAt).setDrawAvatar(true);
            }
            if (!(childAt instanceof fm5)) {
                if (childAt.getMeasuredWidth() != hl5Var.getMeasuredWidth()) {
                    childAt.setTranslationX((hl5Var.getMeasuredWidth() - childAt.getMeasuredWidth()) >> 1);
                } else {
                    childAt.setTranslationX(0.0f);
                }
            }
        }
        if (tj5Var.r == null) {
            z = true;
            for (int i2 = 0; i2 < pj5Var.getChildCount(); i2++) {
                ((dm5) pj5Var.getChildAt(i2)).setProgressToFullscreen(1.0f);
            }
        } else if (pj5Var.getVisibility() == 0) {
            HashMap hashMap2 = this.g0;
            hashMap2.clear();
            int i3 = 0;
            while (i3 < hl5Var.getChildCount()) {
                View childAt2 = hl5Var.getChildAt(i3);
                if (childAt2.isAttachedToWindow()) {
                    if (childAt2 instanceof fm5) {
                        hl5Var.getClass();
                        if (RecyclerView.U(childAt2) >= 0) {
                            fm5 fm5Var = (fm5) childAt2;
                            z2 = z3;
                            if (fm5Var.getRenderer() != tj5Var.H) {
                                hashMap2.put(fm5Var.getParticipant(), childAt2);
                            }
                        }
                    }
                    z2 = z3;
                    if (childAt2 instanceof mo5) {
                        hl5Var.getClass();
                        if (RecyclerView.U(childAt2) >= 0) {
                            mo5 mo5Var3 = (mo5) childAt2;
                            hashMap2.put(mo5Var3.getParticipant(), mo5Var3);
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
            while (i4 < pj5Var.getChildCount()) {
                dm5 dm5Var = (dm5) pj5Var.getChildAt(i4);
                View view2 = (View) hashMap2.get(dm5Var.getVideoParticipant());
                if (view2 == null) {
                    view2 = (View) hashMap2.get(dm5Var.getParticipant());
                }
                float f8 = tj5Var.c;
                if (!yl5Var.C4.k()) {
                    dm5Var.setAlpha(f);
                }
                if (view2 != null) {
                    if (view2 instanceof fm5) {
                        fm5 fm5Var2 = (fm5) view2;
                        x = (hl5Var.getX() + fm5Var2.getLeft()) - tj5Var.getLeft();
                        y = (hl5Var.getY() + fm5Var2.getTop()) - tj5Var.getTop();
                        x2 = pj5Var.getX() + dm5Var.getLeft();
                        y2 = pj5Var.getY() + dm5Var.getTop();
                        hashMap = hashMap2;
                    } else {
                        x = ((hl5Var.getX() + r6.getLeft()) - tj5Var.getLeft()) + r6.getAvatarImageView().getLeft() + (r6.getAvatarImageView().getMeasuredWidth() >> 1);
                        y = ((hl5Var.getY() + r6.getTop()) - tj5Var.getTop()) + r6.getAvatarImageView().getTop() + (r6.getAvatarImageView().getMeasuredHeight() >> 1);
                        x2 = pj5Var.getX() + dm5Var.getLeft() + (dm5Var.getMeasuredWidth() >> 1);
                        hashMap = hashMap2;
                        y2 = pj5Var.getY() + dm5Var.getTop() + (dm5Var.getMeasuredHeight() >> 1);
                        ((mo5) view2).setDrawAvatar(false);
                    }
                    float f9 = 1.0f - f8;
                    dm5Var.setTranslationX((x - x2) * f9);
                    dm5Var.setTranslationY((y - y2) * f9);
                    dm5Var.setScaleX(1.0f);
                    dm5Var.setScaleY(1.0f);
                    dm5Var.setProgressToFullscreen(f8);
                } else {
                    hashMap = hashMap2;
                    dm5Var.setScaleX(1.0f);
                    dm5Var.setScaleY(1.0f);
                    dm5Var.setTranslationX(0.0f);
                    dm5Var.setTranslationY(0.0f);
                    dm5Var.setProgressToFullscreen(1.0f);
                    if (dm5Var.getRenderer() == null) {
                        dm5Var.setAlpha(f8);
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
            ym5 ym5Var = (ym5) arrayList2.get(i5);
            uo9 uo9Var = yl5Var.e4;
            um5 um5Var = ym5Var.a;
            if (!ym5Var.h && !ym5Var.f && !ym5Var.S) {
                ym5Var.B0 = false;
                float f10 = tj5Var.c;
                if (ym5Var.r || ym5Var.b) {
                    arrayList = arrayList2;
                    fm5 fm5Var3 = ym5Var.c;
                    if (fm5Var3 == null && ym5Var.e == null) {
                        ym5Var.setTranslationX(0.0f);
                        ym5Var.setTranslationY(0.0f);
                    } else {
                        fm5 fm5Var4 = ym5Var.e;
                        if (fm5Var4 != null) {
                            fm5Var3 = fm5Var4;
                        } else {
                            uo9Var = hl5Var;
                        }
                        float x3 = ((uo9Var.getX() + fm5Var3.getX()) - ym5Var.getLeft()) - tj5Var.getLeft();
                        float y3 = ((uo9Var.getY() + (fm5Var3.getY() + cn.M(2.0f))) - ym5Var.getTop()) - tj5Var.getTop();
                        float f11 = 1.0f - f10;
                        float f12 = f10 * 0.0f;
                        ym5Var.setTranslationX((x3 * f11) + f12);
                        ym5Var.setTranslationY((y3 * f11) + f12);
                    }
                    um5Var.setRoundCorners(cn.M(8.0f));
                    dm5 dm5Var2 = ym5Var.d;
                    if (dm5Var2 != null) {
                        dm5Var2.setAlpha(f10);
                    }
                    if (!ym5Var.b && ym5Var.c == null && ym5Var.e == null) {
                        ym5Var.setAlpha(f10);
                    } else if (!ym5Var.I) {
                        ym5Var.setAlpha(1.0f);
                    }
                } else {
                    dm5 dm5Var3 = ym5Var.d;
                    if (dm5Var3 != null) {
                        pj5Var.getClass();
                        if (RecyclerView.U(dm5Var3) == -1 ? z : false) {
                            ym5Var.setAlpha(ym5Var.d.getAlpha());
                        } else if (ym5Var.c == null) {
                            if (ym5Var.w && !ym5Var.I) {
                                ym5Var.setAlpha(f10);
                            }
                            ym5Var.d.setAlpha(f10);
                            f10 = 1.0f;
                        } else {
                            ym5Var.d.setAlpha(1.0f);
                            if (ym5Var.w && !ym5Var.I) {
                                ym5Var.setAlpha(1.0f);
                            }
                        }
                        ym5Var.setTranslationX((pj5Var.getX() + ym5Var.d.getX()) - ym5Var.getLeft());
                        float f13 = 1.0f - f10;
                        ym5Var.setTranslationY((pj5Var.getY() + (ym5Var.d.getY() + (cn.M(2.0f) * f13))) - ym5Var.getTop());
                        um5Var.setRoundCorners((cn.M(8.0f) * f13) + (cn.M(13.0f) * f10));
                    } else {
                        fm5 fm5Var5 = ym5Var.c;
                        if (fm5Var5 != null || ym5Var.e != null) {
                            fm5 fm5Var6 = ym5Var.e;
                            if (fm5Var6 == null) {
                                uo9Var = hl5Var;
                            } else if (fm5Var5 != null) {
                                arrayList = arrayList2;
                                if (!yl5.u5 || ym5Var.y.b) {
                                    uo9Var = hl5Var;
                                } else {
                                    fm5Var5 = fm5Var6;
                                }
                                ym5Var.setTranslationX(((uo9Var.getX() + fm5Var5.getX()) - ym5Var.getLeft()) - tj5Var.getLeft());
                                ym5Var.setTranslationY(((uo9Var.getY() + (fm5Var5.getY() + cn.M(2.0f))) - ym5Var.getTop()) - tj5Var.getTop());
                                um5Var.setRoundCorners(cn.M(8.0f));
                                if (ym5Var.w && !ym5Var.I) {
                                    if (yl5.u5) {
                                        ym5Var.B0 = z;
                                        ym5Var.setAlpha(fm5Var5.getAlpha() * (1.0f - f10));
                                    } else if (ym5Var.c != null && ym5Var.e == null) {
                                        ym5Var.setAlpha(fm5Var5.getAlpha() * f10);
                                    }
                                }
                            } else {
                                fm5Var5 = fm5Var6;
                            }
                            arrayList = arrayList2;
                            ym5Var.setTranslationX(((uo9Var.getX() + fm5Var5.getX()) - ym5Var.getLeft()) - tj5Var.getLeft());
                            ym5Var.setTranslationY(((uo9Var.getY() + (fm5Var5.getY() + cn.M(2.0f))) - ym5Var.getTop()) - tj5Var.getTop());
                            um5Var.setRoundCorners(cn.M(8.0f));
                            if (ym5Var.w) {
                                if (yl5.u5) {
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
        boolean z4 = yl5.u5;
        View view3 = yl5Var.y4;
        if (z4) {
            f2 = 1.0f;
            view3.setAlpha(1.0f);
            view.setAlpha(1.0f);
        } else {
            f2 = 1.0f;
            view3.setAlpha(1.0f - tj5Var.c);
            view.setAlpha(1.0f - tj5Var.c);
        }
        if (tj5Var.P0) {
            hl5Var.setAlpha(f2 - tj5Var.c);
        } else {
            hl5Var.setAlpha(f2);
        }
        super.dispatchDraw(canvas);
        if (yl5Var.u4) {
            return;
        }
        boolean z5 = yl5Var.X3;
        mo5 mo5Var4 = yl5Var.L4;
        RectF rectF = this.b0;
        if (!z5) {
            if (mo5Var4 != null) {
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), yl5Var.K4);
                float y4 = hl5Var.getY();
                hl5Var.getY();
                hl5Var.getMeasuredHeight();
                if (!yl5Var.P4) {
                    if (yl5Var.O4 == null) {
                        ym5 ym5Var2 = yl5Var.N4;
                        if (ym5Var2 == null || !ym5Var2.w) {
                            return;
                        }
                        canvas.save();
                        canvas.translate(tj5Var.getX() + yl5Var.N4.getX(), tj5Var.getY() + yl5Var.N4.getY());
                        yl5Var.N4.draw(canvas);
                        canvas.restore();
                        return;
                    }
                    canvas.save();
                    canvas.translate(tj5Var.getX() + pj5Var.getX() + yl5Var.O4.getX(), tj5Var.getY() + pj5Var.getY() + yl5Var.O4.getY());
                    if (yl5Var.O4.getRenderer() == null || !yl5Var.O4.getRenderer().w || yl5Var.O4.getRenderer().b) {
                        yl5Var.O4.draw(canvas);
                    } else {
                        yl5Var.O4.getRenderer().draw(canvas);
                    }
                    yl5Var.O4.c(canvas);
                    canvas.restore();
                    return;
                }
                int childCount = hl5Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt3 = hl5Var.getChildAt(i6);
                    if (childAt3 == yl5Var.L4) {
                        float max = Math.max(hl5Var.getLeft(), childAt3.getX() + hl5Var.getLeft());
                        float max2 = Math.max(y4, childAt3.getY() + hl5Var.getY());
                        float min = Math.min(hl5Var.getRight(), childAt3.getX() + hl5Var.getLeft() + childAt3.getMeasuredWidth());
                        float min2 = Math.min(hl5Var.getY() + hl5Var.getMeasuredHeight(), childAt3.getY() + hl5Var.getY() + yl5Var.L4.getClipHeight());
                        if (max2 < min2) {
                            if (childAt3.getAlpha() != 1.0f) {
                                canvas2 = canvas;
                                canvas2.saveLayerAlpha(max, max2, min, min2, (int) (childAt3.getAlpha() * 255.0f), 31);
                            } else {
                                canvas2 = canvas;
                                canvas2.save();
                            }
                            canvas2.clipRect(max, max2, min, getMeasuredHeight());
                            canvas2.translate(childAt3.getX() + hl5Var.getLeft(), childAt3.getY() + hl5Var.getY());
                            float alpha = yl5Var.K4.getAlpha() / 100.0f;
                            rectF.set(0.0f, 0.0f, childAt3.getMeasuredWidth(), (int) (((yl5Var.L4.getClipHeight() - yl5Var.L4.getMeasuredHeight()) * (1.0f - m93.g.getInterpolation(1.0f - alpha))) + yl5Var.L4.getMeasuredHeight()));
                            mo5 mo5Var5 = yl5Var.L4;
                            paint.getColor();
                            p5b[] p5bVarArr = mo5Var5.d;
                            if (TextUtils.isEmpty(p5bVarArr[4].getText())) {
                                alpha = 0.0f;
                            }
                            p5bVarArr[4].setFullAlpha(alpha);
                            p5bVarArr[4].h(0, 0);
                            mo5Var5.invalidate();
                            canvas2.drawRoundRect(rectF, cn.M(13.0f), cn.M(13.0f), paint);
                            childAt3.draw(canvas2);
                            canvas2.restore();
                        }
                    }
                }
                return;
            }
            return;
        }
        if (mo5Var4 != null) {
            if (yl5Var.Y3) {
                canvas3 = canvas;
            } else {
                canvas3 = canvas;
                canvas3.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), yl5Var.K4);
            }
            float y5 = hl5Var.getY();
            float[] fArr2 = new float[8];
            Path path2 = new Path();
            int childCount2 = hl5Var.getChildCount();
            float y6 = hl5Var.getY() + hl5Var.getMeasuredHeight();
            if (yl5Var.P4) {
                int i7 = 0;
                while (true) {
                    if (i7 >= childCount2) {
                        mo5Var = null;
                        break;
                    }
                    View childAt4 = hl5Var.getChildAt(i7);
                    mo5Var = yl5Var.L4;
                    if (childAt4 == mo5Var) {
                        break;
                    } else {
                        i7++;
                    }
                }
            } else {
                mo5Var = yl5Var.L4;
            }
            if (mo5Var != null && y5 < y6) {
                canvas3.save();
                if (yl5Var.O4 == null) {
                    f3 = 255.0f;
                    canvas3.clipRect(0.0f, (1.0f - yl5Var.V3) * y5, getMeasuredWidth(), (getMeasuredHeight() * yl5Var.V3) + ((1.0f - yl5Var.V3) * y6));
                } else {
                    f3 = 255.0f;
                }
                if (yl5Var.P4) {
                    measuredWidth = ((xj5Var.getMeasuredWidth() + xj5Var.getTop()) * yl5Var.V3) + ((1.0f - yl5Var.V3) * (mo5Var.getY() + hl5Var.getY()));
                    left = (xj5Var.getLeft() * yl5Var.V3) + ((1.0f - yl5Var.V3) * (mo5Var.getX() + hl5Var.getLeft()));
                } else {
                    measuredWidth = xj5Var.getMeasuredWidth() + xj5Var.getTop();
                    left = xj5Var.getLeft();
                }
                float f14 = measuredWidth;
                canvas3.translate(left, f14);
                if (yl5Var.P4) {
                    fArr = fArr2;
                    path = path2;
                    mo5Var2 = mo5Var;
                    canvas3.save();
                } else {
                    fArr = fArr2;
                    mo5Var2 = mo5Var;
                    path = path2;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, mo5Var.getMeasuredWidth(), mo5Var.getClipHeight(), (int) (yl5Var.V3 * f3), 31);
                }
                float clipHeight = (int) (((mo5Var2.getClipHeight() - mo5Var2.getMeasuredHeight()) * (1.0f - m93.g.getInterpolation(1.0f - yl5Var.V3))) + mo5Var2.getMeasuredHeight());
                rectF.set(0.0f, 0.0f, mo5Var2.getMeasuredWidth(), clipHeight);
                mo5 mo5Var6 = mo5Var2;
                mo5Var6.setProgressToAvatarPreview(yl5Var.P4 ? yl5Var.V3 : 1.0f);
                for (int i8 = 0; i8 < 4; i8++) {
                    fArr[i8] = (1.0f - yl5Var.V3) * cn.M(13.0f);
                    fArr[i8 + 4] = cn.M(13.0f);
                }
                path.reset();
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                path.close();
                canvas3.drawPath(path, paint);
                mo5Var6.draw(canvas3);
                canvas3.restore();
                canvas3.restore();
                if (yl5Var.W3 != null) {
                    float f15 = f14 + clipHeight;
                    float measuredWidth2 = (getMeasuredWidth() - yl5Var.W3.getMeasuredWidth()) - cn.M(14.0f);
                    if (yl5Var.V3 != 1.0f) {
                        canvas3.saveLayerAlpha(measuredWidth2, f15, yl5Var.W3.getMeasuredWidth() + measuredWidth2, yl5Var.W3.getMeasuredHeight() + f15, (int) (yl5Var.V3 * f3), 31);
                    } else {
                        canvas3.save();
                    }
                    yl5Var.W3.setTranslationX(measuredWidth2 - r4.getLeft());
                    yl5Var.W3.setTranslationY(f15 - r4.getTop());
                    float f16 = (yl5Var.V3 * 0.2f) + 0.8f;
                    canvas3.scale(f16, f16, (yl5Var.W3.getMeasuredWidth() / 2.0f) + measuredWidth2, f15);
                    canvas3.translate(measuredWidth2, f15);
                    yl5Var.W3.draw(canvas3);
                    canvas3.restore();
                }
            }
            if (yl5Var.U3.n) {
                return;
            }
            canvas3.save();
            if (yl5Var.P4 && yl5Var.O4 == null) {
                canvas3.clipRect(0.0f, (1.0f - yl5Var.V3) * y5, getMeasuredWidth(), (getMeasuredHeight() * yl5Var.V3) + ((1.0f - yl5Var.V3) * y6));
            }
            canvas3.scale(xj5Var.getScaleX(), xj5Var.getScaleY(), xj5Var.getX(), xj5Var.getY());
            canvas3.translate(xj5Var.getX(), xj5Var.getY());
            xj5Var.draw(canvas3);
            canvas3.restore();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yl5 yl5Var = this.h0;
        gj5 gj5Var = yl5Var.n1;
        pj5 pj5Var = yl5Var.d4;
        hl5 hl5Var = yl5Var.I1;
        tj5 tj5Var = yl5Var.S3;
        if (yl5Var.j4) {
            if (view == hl5Var) {
                int childCount = hl5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = hl5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == tj5Var || view == gj5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (yl5.u5 || tj5Var.c != 1.0f || (view != yl5Var.G1 && view != yl5Var.Y1 && view != yl5Var.F1 && view != yl5Var.W2 && view != yl5Var.t3)) {
            if (yl5Var.u4 && view == tj5Var) {
                canvas.save();
                canvas.translate(pj5Var.getX() + tj5Var.getX(), pj5Var.getY() + tj5Var.getY());
                pj5Var.draw(canvas);
                canvas.restore();
                return true;
            }
            if (view != yl5Var.r4 && view != yl5Var.W3 && view != yl5Var.L4 && (!yl5Var.c4 || !yl5Var.Y3 || (view != hl5Var && view != gj5Var && view != yl5Var.U1 && view != yl5Var.j3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override // i6b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.h0.R1.H();
    }

    @Override // i6b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h0.R1.J();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int M = cn.M(74.0f);
        yl5 yl5Var = this.h0;
        ImageReceiver imageReceiver = yl5Var.R1;
        Drawable drawable = yl5Var.X1;
        tj5 tj5Var = yl5Var.S3;
        float f2 = yl5Var.r2 - M;
        int M2 = cn.M(15.0f) + getMeasuredHeight();
        int i = yl5Var.u0;
        int i2 = M2 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - yl5Var.u0) / ((M - yl5Var.u0) - cn.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - r2) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        yl5Var.K1();
        if (tj5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                l8c.q0.setColor(yl5Var.N3);
                float f3 = yl5Var.v0;
                float f4 = yl5Var.u0 + paddingTop;
                float measuredWidth = getMeasuredWidth() - yl5Var.v0;
                float M3 = yl5Var.u0 + paddingTop + cn.M(24.0f);
                RectF rectF = this.b0;
                rectF.set(f3, f4, measuredWidth, M3);
                canvas.drawRoundRect(rectF, cn.M(12.0f) * f, cn.M(12.0f) * f, l8c.q0);
            }
            l8c.q0.setColor(Color.argb((int) (yl5Var.G1.getAlpha() * 255.0f), (int) (Color.red(yl5Var.N3) * 0.8f), (int) (Color.green(yl5Var.N3) * 0.8f), (int) (Color.blue(yl5Var.N3) * 0.8f)));
            canvas.drawRect(yl5Var.v0, 0.0f, getMeasuredWidth() - yl5Var.v0, (int) (yl5Var.i0 * 1.0f), l8c.q0);
            pk5 pk5Var = yl5Var.s2;
            if (pk5Var != null) {
                l8c.q0.setColor(pk5Var.getBackgroundColor());
                canvas.drawRect(yl5Var.v0, 0.0f, getMeasuredWidth() - yl5Var.v0, (int) (yl5Var.i0 * 1.0f), l8c.q0);
            }
        }
        if (tj5Var.c != 0.0f) {
            l8c.q0.setColor(or2.p(l8c.v0(null, l8c.Pg, false), (int) (tj5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), l8c.q0);
        }
        imageReceiver.h0((getMeasuredWidth() / 2.0f) - cn.M(30.0f), (getMeasuredHeight() / 2.0f) - cn.M(30.0f), cn.M(60.0f), cn.M(60.0f));
        imageReceiver.g(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        yl5 yl5Var = this.h0;
        xj5 xj5Var = yl5Var.r4;
        if (yl5Var.L4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = yl5Var.W3.getX();
            float y2 = yl5Var.W3.getY();
            float x3 = yl5Var.W3.getX() + yl5Var.W3.getMeasuredWidth();
            float y3 = yl5Var.W3.getY() + yl5Var.W3.getMeasuredHeight();
            RectF rectF = this.b0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(xj5Var.getX(), xj5Var.getY(), xj5Var.getX() + xj5Var.getMeasuredWidth(), xj5Var.getY() + xj5Var.getMeasuredWidth() + yl5Var.L4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                yl5Var.P0(true);
                return true;
            }
        }
        if (motionEvent.getAction() != 0 || yl5Var.r2 == 0.0f || motionEvent.getY() >= yl5Var.r2 - cn.M(37.0f) || yl5Var.G1.getAlpha() != 0.0f || yl5Var.X3 || yl5Var.s2 != null || yl5Var.S3.b) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        yl5Var.dismiss();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        yl5 yl5Var = this.h0;
        if (yl5Var.L4 == null || i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        yl5Var.P0(true);
        return true;
    }

    @Override // i6b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        yl5 yl5Var = this.h0;
        View view = yl5Var.z4;
        View view2 = yl5Var.y4;
        gj5 gj5Var = yl5Var.n1;
        tj5 tj5Var = yl5Var.S3;
        hl5 hl5Var = yl5Var.I1;
        if (yl5.u5 && this.e0 != yl5Var.x4 && this.f0) {
            f = hl5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.e0 = yl5Var.x4;
        tj5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        tj5Var.s = false;
        yl5Var.B1();
        this.f0 = true;
        if (!z2 || hl5Var.getLeft() == f) {
            return;
        }
        float left = f - hl5Var.getLeft();
        hl5Var.setTranslationX(left);
        gj5Var.setTranslationX(left);
        view2.setTranslationX(left);
        view.setTranslationX(left);
        ViewPropertyAnimator duration = hl5Var.animate().translationX(0.0f).setDuration(350L);
        m93 m93Var = m93.f;
        duration.setInterpolator(m93Var).start();
        view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(m93Var).start();
        view.animate().translationX(0.0f).setDuration(350L).setInterpolator(m93Var).start();
        gj5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(m93Var).start();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int M;
        int i3;
        int c;
        yl5 yl5Var = this.h0;
        fk5 fk5Var = yl5Var.y1;
        mj5 mj5Var = yl5Var.F1;
        LinearLayout linearLayout = yl5Var.t3;
        rk5 rk5Var = yl5Var.G1;
        fo5 fo5Var = yl5Var.f4;
        em5 em5Var = yl5Var.g4;
        lm4 lm4Var = yl5Var.Q1;
        u9d u9dVar = yl5Var.u1;
        p5b p5bVar = yl5Var.M1;
        View view = yl5Var.Y1;
        View view2 = yl5Var.z4;
        View view3 = yl5Var.y4;
        ArrayList arrayList = yl5Var.Q3;
        p5b p5bVar2 = yl5Var.O1;
        dk5 dk5Var = yl5Var.z1;
        ArrayList arrayList2 = yl5Var.R3;
        uo9 uo9Var = yl5Var.e4;
        tj5 tj5Var = yl5Var.S3;
        hl5 hl5Var = yl5Var.I1;
        pj5 pj5Var = yl5Var.d4;
        int size = View.MeasureSpec.getSize(i2);
        this.a0 = true;
        boolean z2 = View.MeasureSpec.getSize(i) > size && !cn.S1();
        LaunchActivity launchActivity = yl5Var.a2;
        if (launchActivity != null && cn.J1(launchActivity)) {
            z2 = yl5.t5;
        }
        View.MeasureSpec.getSize(i);
        tj5Var.getClass();
        boolean z3 = cn.S1() && View.MeasureSpec.getSize(i) > size && !yl5Var.e1();
        if (yl5.t5 != z2) {
            yl5.t5 = z2;
            if (u9dVar.getMeasuredWidth() == 0) {
                int i4 = u9dVar.getLayoutParams().width;
            }
            yl5Var.Y = false;
            lm4Var.x1(yl5.t5 ? 6 : 2);
            hl5Var.e0();
            pj5Var.e0();
            this.d0 = true;
            TextView textView = yl5Var.K1;
            if (textView != null) {
                textView.setVisibility(!yl5.t5 ? 0 : 8);
            }
        }
        if (yl5.u5 != z3) {
            yl5.u5 = z3;
            uo9Var.setVisibility(z3 ? 0 : 8);
            hl5Var.e0();
            pj5Var.e0();
            z = true;
            this.d0 = true;
        } else {
            z = true;
        }
        if (this.d0) {
            yl5Var.z0(z);
            yl5Var.H1.f();
            em5Var.G(uo9Var, false);
            if (yl5.u5) {
                fo5Var.I(uo9Var, false);
            }
            uo9Var.setVisibility(yl5.u5 ? 0 : 8);
            fo5Var.H(uo9Var, yl5.u5 && !tj5Var.b, true);
            boolean z4 = yl5.u5;
            yl5Var.E4 = !z4 || tj5Var.b;
            boolean z5 = !z4 && tj5Var.b;
            em5Var.F(pj5Var, z5);
            pj5Var.setVisibility(z5 ? 0 : 8);
            hl5Var.setVisibility((yl5.u5 || !tj5Var.b) ? 0 : 8);
            lm4Var.x1(yl5.t5 ? 6 : 2);
            yl5Var.H1(false, false);
            hl5Var.e0();
            pj5Var.e0();
            cn.Z3(hl5Var);
            this.d0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            tj5Var.setIsTablet(yl5.u5);
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ((ym5) arrayList2.get(i5)).j(true);
            }
        }
        int paddingTop = (size - getPaddingTop()) - (yl5Var.e1() ? cn.M(72.0f) : cn.M(245.0f));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tj5Var.getLayoutParams();
        if (yl5.u5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) yl5Var.b2[i6].getLayoutParams();
            if (yl5.u5) {
                layoutParams2.rightMargin = cn.M(328.0f);
            } else {
                layoutParams2.rightMargin = cn.M(8.0f);
            }
        }
        if (uo9Var != null) {
            ((FrameLayout.LayoutParams) uo9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (dk5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) dk5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        int M2 = cn.M(yl5Var.e1() ? 40.0f : 90.0f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) hl5Var.getLayoutParams();
        if (yl5.u5) {
            layoutParams3.gravity = yl5Var.x4 ? 5 : 1;
            layoutParams3.width = cn.M(320.0f);
            int M3 = cn.M(4.0f);
            layoutParams3.leftMargin = M3;
            layoutParams3.rightMargin = M3;
            layoutParams3.bottomMargin = M2;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            M = cn.M(60.0f);
            f = 90.0f;
        } else {
            f = 90.0f;
            if (yl5.t5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = cn.M(14.0f);
                layoutParams3.rightMargin = cn.M(90.0f);
                layoutParams3.leftMargin = cn.M(14.0f);
                M = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                M = cn.M(60.0f);
                layoutParams3.bottomMargin = M2;
                layoutParams3.topMargin = cn.M(14.0f) + a.getCurrentActionBarHeight();
                int M4 = cn.M(14.0f);
                layoutParams3.leftMargin = M4;
                layoutParams3.rightMargin = M4;
            }
        }
        if (!yl5.t5 || yl5.u5) {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M2;
            if (yl5.u5) {
                layoutParams4.gravity = yl5Var.x4 ? 85 : 81;
                layoutParams4.width = cn.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M2;
            if (yl5.u5) {
                layoutParams5.gravity = yl5Var.x4 ? 85 : 81;
                layoutParams5.width = cn.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        } else {
            view3.setVisibility(8);
            view2.setVisibility(8);
        }
        if (yl5.t5) {
            pj5Var.setPadding(0, cn.M(9.0f), 0, cn.M(9.0f));
        } else {
            pj5Var.setPadding(cn.M(9.0f), 0, cn.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) yl5Var.n1.getLayoutParams();
        if (yl5.u5) {
            layoutParams6.width = cn.M(320.0f);
            layoutParams6.height = cn.M(120.0f);
            layoutParams6.gravity = yl5Var.x4 ? 85 : 81;
            layoutParams6.rightMargin = 0;
        } else if (yl5.t5) {
            layoutParams6.width = cn.M(f);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = cn.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (!yl5.t5 || yl5.u5) {
            ((FrameLayout.LayoutParams) rk5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) mj5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        } else {
            ((FrameLayout.LayoutParams) rk5Var.getLayoutParams()).rightMargin = cn.M(f);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = cn.M(f);
            ((FrameLayout.LayoutParams) mj5Var.getLayoutParams()).rightMargin = cn.M(f);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = cn.M(f);
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) pj5Var.getLayoutParams();
        if (yl5.t5) {
            if (!((di6) pj5Var.getLayoutManager()).o) {
                ((di6) pj5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = cn.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = cn.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((di6) pj5Var.getLayoutManager()).o) {
                ((di6) pj5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = cn.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = cn.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        fk5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) fk5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (dk5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) dk5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(cn.M(259.0f), (paddingTop / 5) * 3);
        if (yl5.u5) {
            c = 0;
            i3 = 0;
        } else {
            i3 = 0;
            c = yz6.c(8.0f, paddingTop - max, 0);
        }
        if (hl5Var.getPaddingTop() != c || hl5Var.getPaddingBottom() != M) {
            hl5Var.setPadding(i3, c, i3, M);
        }
        if (p5bVar2 != null) {
            int M5 = ((cn.M(60.0f) + (paddingTop - c)) / 2) + c;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) p5bVar.getLayoutParams();
            layoutParams9.topMargin = M5 - cn.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) p5bVar2.getLayoutParams();
            layoutParams10.topMargin = cn.M(80.0f) + M5;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) yl5Var.N1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (cn.M(20.0f) + layoutParams10.topMargin <= size - cn.M(231.0f)) {
                    p5bVar.setVisibility(0);
                    p5bVar2.setVisibility(0);
                    layoutParams11.topMargin = M5;
                }
            }
            p5bVar.setVisibility(4);
            p5bVar2.setVisibility(4);
            layoutParams11.topMargin = M5 - cn.M(20.0f);
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ((ym5) arrayList.get(i7)).g(tj5Var.b, true);
        }
        this.a0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.c0) {
            this.c0 = measuredHeight;
            yl5Var.P0(false);
        }
        yl5Var.i4.f = getMeasuredWidth();
        yl5Var.K0();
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
