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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class bl5 extends j5b {
    public boolean a0;
    public final RectF b0;
    public int c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public final HashMap g0;
    public final /* synthetic */ ul5 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bl5(ul5 ul5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.h0 = ul5Var;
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
        io5 io5Var;
        float f3;
        float measuredWidth;
        float left;
        float[] fArr;
        Path path;
        io5 io5Var2;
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
        ul5 ul5Var = this.h0;
        View view = ul5Var.z4;
        ArrayList arrayList2 = ul5Var.Q3;
        om5 om5Var = ul5Var.U1;
        Paint paint = ul5Var.v2;
        lj5 lj5Var = ul5Var.d4;
        tj5 tj5Var = ul5Var.r4;
        pj5 pj5Var = ul5Var.S3;
        dl5 dl5Var = ul5Var.I1;
        boolean z3 = true;
        if (ul5Var.j4 || ul5Var.u4 || Build.VERSION.SDK_INT < 31 || !canvas.isHardwareAccelerated() || cn.n0) {
            f = 1.0f;
        } else {
            if (ul5Var.F4 == null) {
                ul5Var.F4 = new RenderNode("CallActivity.Blur");
                int o = xwa.o();
                if (o == 1) {
                    M = cn.M(12.0f);
                } else if (o != 2) {
                    M = cn.M(15.0f);
                } else {
                    f4 = cn.p;
                    ul5Var.G4 = f4;
                    ColorMatrix colorMatrix = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                    int o2 = xwa.o();
                    float f5 = o2 == 1 ? o2 != 2 ? 3.0f : 60.0f : 4.0f;
                    RenderNode renderNode = ul5Var.F4;
                    f = 1.0f;
                    tileMode = Shader.TileMode.DECAL;
                    renderNode.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix))));
                    om5Var.setBlurRoot(this);
                    RenderNode renderNode2 = ul5Var.F4;
                    float f6 = ul5Var.G4;
                    om5Var.Y0 = renderNode2;
                    om5Var.Z0 = f6;
                    bm6 bm6Var = ul5Var.j3;
                    bm6Var.d = this;
                    bm6Var.b = renderNode2;
                    bm6Var.c = f6;
                }
                f4 = M;
                ul5Var.G4 = f4;
                ColorMatrix colorMatrix2 = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                int o22 = xwa.o();
                if (o22 == 1) {
                }
                RenderNode renderNode3 = ul5Var.F4;
                f = 1.0f;
                tileMode = Shader.TileMode.DECAL;
                renderNode3.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix2))));
                om5Var.setBlurRoot(this);
                RenderNode renderNode22 = ul5Var.F4;
                float f62 = ul5Var.G4;
                om5Var.Y0 = renderNode22;
                om5Var.Z0 = f62;
                bm6 bm6Var2 = ul5Var.j3;
                bm6Var2.d = this;
                bm6Var2.b = renderNode22;
                bm6Var2.c = f62;
            } else {
                f = 1.0f;
            }
            int round = Math.round(getMeasuredWidth() / ul5Var.G4);
            int round2 = Math.round(getMeasuredHeight() / ul5Var.G4);
            ul5Var.j4 = true;
            ul5Var.F4.setPosition(0, 0, round, round2);
            RecordingCanvas beginRecording = ul5Var.F4.beginRecording();
            float f7 = f / ul5Var.G4;
            beginRecording.scale(f7, f7);
            dispatchDraw(beginRecording);
            ul5Var.F4.endRecording();
            ul5Var.j4 = false;
        }
        for (int i = 0; i < dl5Var.getChildCount(); i++) {
            View childAt = dl5Var.getChildAt(i);
            if (childAt instanceof io5) {
                ((io5) childAt).setDrawAvatar(true);
            }
            if (!(childAt instanceof bm5)) {
                if (childAt.getMeasuredWidth() != dl5Var.getMeasuredWidth()) {
                    childAt.setTranslationX((dl5Var.getMeasuredWidth() - childAt.getMeasuredWidth()) >> 1);
                } else {
                    childAt.setTranslationX(0.0f);
                }
            }
        }
        if (pj5Var.r == null) {
            z = true;
            for (int i2 = 0; i2 < lj5Var.getChildCount(); i2++) {
                ((zl5) lj5Var.getChildAt(i2)).setProgressToFullscreen(1.0f);
            }
        } else if (lj5Var.getVisibility() == 0) {
            HashMap hashMap2 = this.g0;
            hashMap2.clear();
            int i3 = 0;
            while (i3 < dl5Var.getChildCount()) {
                View childAt2 = dl5Var.getChildAt(i3);
                if (childAt2.isAttachedToWindow()) {
                    if (childAt2 instanceof bm5) {
                        dl5Var.getClass();
                        if (RecyclerView.U(childAt2) >= 0) {
                            bm5 bm5Var = (bm5) childAt2;
                            z2 = z3;
                            if (bm5Var.getRenderer() != pj5Var.H) {
                                hashMap2.put(bm5Var.getParticipant(), childAt2);
                            }
                        }
                    }
                    z2 = z3;
                    if (childAt2 instanceof io5) {
                        dl5Var.getClass();
                        if (RecyclerView.U(childAt2) >= 0) {
                            io5 io5Var3 = (io5) childAt2;
                            hashMap2.put(io5Var3.getParticipant(), io5Var3);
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
            while (i4 < lj5Var.getChildCount()) {
                zl5 zl5Var = (zl5) lj5Var.getChildAt(i4);
                View view2 = (View) hashMap2.get(zl5Var.getVideoParticipant());
                if (view2 == null) {
                    view2 = (View) hashMap2.get(zl5Var.getParticipant());
                }
                float f8 = pj5Var.c;
                if (!ul5Var.C4.k()) {
                    zl5Var.setAlpha(f);
                }
                if (view2 != null) {
                    if (view2 instanceof bm5) {
                        bm5 bm5Var2 = (bm5) view2;
                        x = (dl5Var.getX() + bm5Var2.getLeft()) - pj5Var.getLeft();
                        y = (dl5Var.getY() + bm5Var2.getTop()) - pj5Var.getTop();
                        x2 = lj5Var.getX() + zl5Var.getLeft();
                        y2 = lj5Var.getY() + zl5Var.getTop();
                        hashMap = hashMap2;
                    } else {
                        x = ((dl5Var.getX() + r6.getLeft()) - pj5Var.getLeft()) + r6.getAvatarImageView().getLeft() + (r6.getAvatarImageView().getMeasuredWidth() >> 1);
                        y = ((dl5Var.getY() + r6.getTop()) - pj5Var.getTop()) + r6.getAvatarImageView().getTop() + (r6.getAvatarImageView().getMeasuredHeight() >> 1);
                        x2 = lj5Var.getX() + zl5Var.getLeft() + (zl5Var.getMeasuredWidth() >> 1);
                        hashMap = hashMap2;
                        y2 = lj5Var.getY() + zl5Var.getTop() + (zl5Var.getMeasuredHeight() >> 1);
                        ((io5) view2).setDrawAvatar(false);
                    }
                    float f9 = 1.0f - f8;
                    zl5Var.setTranslationX((x - x2) * f9);
                    zl5Var.setTranslationY((y - y2) * f9);
                    zl5Var.setScaleX(1.0f);
                    zl5Var.setScaleY(1.0f);
                    zl5Var.setProgressToFullscreen(f8);
                } else {
                    hashMap = hashMap2;
                    zl5Var.setScaleX(1.0f);
                    zl5Var.setScaleY(1.0f);
                    zl5Var.setTranslationX(0.0f);
                    zl5Var.setTranslationY(0.0f);
                    zl5Var.setProgressToFullscreen(1.0f);
                    if (zl5Var.getRenderer() == null) {
                        zl5Var.setAlpha(f8);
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
            um5 um5Var = (um5) arrayList2.get(i5);
            un9 un9Var = ul5Var.e4;
            qm5 qm5Var = um5Var.a;
            if (!um5Var.h && !um5Var.f && !um5Var.S) {
                um5Var.B0 = false;
                float f10 = pj5Var.c;
                if (um5Var.r || um5Var.b) {
                    arrayList = arrayList2;
                    bm5 bm5Var3 = um5Var.c;
                    if (bm5Var3 == null && um5Var.e == null) {
                        um5Var.setTranslationX(0.0f);
                        um5Var.setTranslationY(0.0f);
                    } else {
                        bm5 bm5Var4 = um5Var.e;
                        if (bm5Var4 != null) {
                            bm5Var3 = bm5Var4;
                        } else {
                            un9Var = dl5Var;
                        }
                        float x3 = ((un9Var.getX() + bm5Var3.getX()) - um5Var.getLeft()) - pj5Var.getLeft();
                        float y3 = ((un9Var.getY() + (bm5Var3.getY() + cn.M(2.0f))) - um5Var.getTop()) - pj5Var.getTop();
                        float f11 = 1.0f - f10;
                        float f12 = f10 * 0.0f;
                        um5Var.setTranslationX((x3 * f11) + f12);
                        um5Var.setTranslationY((y3 * f11) + f12);
                    }
                    qm5Var.setRoundCorners(cn.M(8.0f));
                    zl5 zl5Var2 = um5Var.d;
                    if (zl5Var2 != null) {
                        zl5Var2.setAlpha(f10);
                    }
                    if (!um5Var.b && um5Var.c == null && um5Var.e == null) {
                        um5Var.setAlpha(f10);
                    } else if (!um5Var.I) {
                        um5Var.setAlpha(1.0f);
                    }
                } else {
                    zl5 zl5Var3 = um5Var.d;
                    if (zl5Var3 != null) {
                        lj5Var.getClass();
                        if (RecyclerView.U(zl5Var3) == -1 ? z : false) {
                            um5Var.setAlpha(um5Var.d.getAlpha());
                        } else if (um5Var.c == null) {
                            if (um5Var.w && !um5Var.I) {
                                um5Var.setAlpha(f10);
                            }
                            um5Var.d.setAlpha(f10);
                            f10 = 1.0f;
                        } else {
                            um5Var.d.setAlpha(1.0f);
                            if (um5Var.w && !um5Var.I) {
                                um5Var.setAlpha(1.0f);
                            }
                        }
                        um5Var.setTranslationX((lj5Var.getX() + um5Var.d.getX()) - um5Var.getLeft());
                        float f13 = 1.0f - f10;
                        um5Var.setTranslationY((lj5Var.getY() + (um5Var.d.getY() + (cn.M(2.0f) * f13))) - um5Var.getTop());
                        qm5Var.setRoundCorners((cn.M(8.0f) * f13) + (cn.M(13.0f) * f10));
                    } else {
                        bm5 bm5Var5 = um5Var.c;
                        if (bm5Var5 != null || um5Var.e != null) {
                            bm5 bm5Var6 = um5Var.e;
                            if (bm5Var6 == null) {
                                un9Var = dl5Var;
                            } else if (bm5Var5 != null) {
                                arrayList = arrayList2;
                                if (!ul5.u5 || um5Var.y.b) {
                                    un9Var = dl5Var;
                                } else {
                                    bm5Var5 = bm5Var6;
                                }
                                um5Var.setTranslationX(((un9Var.getX() + bm5Var5.getX()) - um5Var.getLeft()) - pj5Var.getLeft());
                                um5Var.setTranslationY(((un9Var.getY() + (bm5Var5.getY() + cn.M(2.0f))) - um5Var.getTop()) - pj5Var.getTop());
                                qm5Var.setRoundCorners(cn.M(8.0f));
                                if (um5Var.w && !um5Var.I) {
                                    if (ul5.u5) {
                                        um5Var.B0 = z;
                                        um5Var.setAlpha(bm5Var5.getAlpha() * (1.0f - f10));
                                    } else if (um5Var.c != null && um5Var.e == null) {
                                        um5Var.setAlpha(bm5Var5.getAlpha() * f10);
                                    }
                                }
                            } else {
                                bm5Var5 = bm5Var6;
                            }
                            arrayList = arrayList2;
                            um5Var.setTranslationX(((un9Var.getX() + bm5Var5.getX()) - um5Var.getLeft()) - pj5Var.getLeft());
                            um5Var.setTranslationY(((un9Var.getY() + (bm5Var5.getY() + cn.M(2.0f))) - um5Var.getTop()) - pj5Var.getTop());
                            qm5Var.setRoundCorners(cn.M(8.0f));
                            if (um5Var.w) {
                                if (ul5.u5) {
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
        boolean z4 = ul5.u5;
        View view3 = ul5Var.y4;
        if (z4) {
            f2 = 1.0f;
            view3.setAlpha(1.0f);
            view.setAlpha(1.0f);
        } else {
            f2 = 1.0f;
            view3.setAlpha(1.0f - pj5Var.c);
            view.setAlpha(1.0f - pj5Var.c);
        }
        if (pj5Var.P0) {
            dl5Var.setAlpha(f2 - pj5Var.c);
        } else {
            dl5Var.setAlpha(f2);
        }
        super.dispatchDraw(canvas);
        if (ul5Var.u4) {
            return;
        }
        boolean z5 = ul5Var.X3;
        io5 io5Var4 = ul5Var.L4;
        RectF rectF = this.b0;
        if (!z5) {
            if (io5Var4 != null) {
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ul5Var.K4);
                float y4 = dl5Var.getY();
                dl5Var.getY();
                dl5Var.getMeasuredHeight();
                if (!ul5Var.P4) {
                    if (ul5Var.O4 == null) {
                        um5 um5Var2 = ul5Var.N4;
                        if (um5Var2 == null || !um5Var2.w) {
                            return;
                        }
                        canvas.save();
                        canvas.translate(pj5Var.getX() + ul5Var.N4.getX(), pj5Var.getY() + ul5Var.N4.getY());
                        ul5Var.N4.draw(canvas);
                        canvas.restore();
                        return;
                    }
                    canvas.save();
                    canvas.translate(pj5Var.getX() + lj5Var.getX() + ul5Var.O4.getX(), pj5Var.getY() + lj5Var.getY() + ul5Var.O4.getY());
                    if (ul5Var.O4.getRenderer() == null || !ul5Var.O4.getRenderer().w || ul5Var.O4.getRenderer().b) {
                        ul5Var.O4.draw(canvas);
                    } else {
                        ul5Var.O4.getRenderer().draw(canvas);
                    }
                    ul5Var.O4.c(canvas);
                    canvas.restore();
                    return;
                }
                int childCount = dl5Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt3 = dl5Var.getChildAt(i6);
                    if (childAt3 == ul5Var.L4) {
                        float max = Math.max(dl5Var.getLeft(), childAt3.getX() + dl5Var.getLeft());
                        float max2 = Math.max(y4, childAt3.getY() + dl5Var.getY());
                        float min = Math.min(dl5Var.getRight(), childAt3.getX() + dl5Var.getLeft() + childAt3.getMeasuredWidth());
                        float min2 = Math.min(dl5Var.getY() + dl5Var.getMeasuredHeight(), childAt3.getY() + dl5Var.getY() + ul5Var.L4.getClipHeight());
                        if (max2 < min2) {
                            if (childAt3.getAlpha() != 1.0f) {
                                canvas2 = canvas;
                                canvas2.saveLayerAlpha(max, max2, min, min2, (int) (childAt3.getAlpha() * 255.0f), 31);
                            } else {
                                canvas2 = canvas;
                                canvas2.save();
                            }
                            canvas2.clipRect(max, max2, min, getMeasuredHeight());
                            canvas2.translate(childAt3.getX() + dl5Var.getLeft(), childAt3.getY() + dl5Var.getY());
                            float alpha = ul5Var.K4.getAlpha() / 100.0f;
                            rectF.set(0.0f, 0.0f, childAt3.getMeasuredWidth(), (int) (((ul5Var.L4.getClipHeight() - ul5Var.L4.getMeasuredHeight()) * (1.0f - k93.g.getInterpolation(1.0f - alpha))) + ul5Var.L4.getMeasuredHeight()));
                            io5 io5Var5 = ul5Var.L4;
                            paint.getColor();
                            q4b[] q4bVarArr = io5Var5.d;
                            if (TextUtils.isEmpty(q4bVarArr[4].getText())) {
                                alpha = 0.0f;
                            }
                            q4bVarArr[4].setFullAlpha(alpha);
                            q4bVarArr[4].h(0, 0);
                            io5Var5.invalidate();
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
        if (io5Var4 != null) {
            if (ul5Var.Y3) {
                canvas3 = canvas;
            } else {
                canvas3 = canvas;
                canvas3.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ul5Var.K4);
            }
            float y5 = dl5Var.getY();
            float[] fArr2 = new float[8];
            Path path2 = new Path();
            int childCount2 = dl5Var.getChildCount();
            float y6 = dl5Var.getY() + dl5Var.getMeasuredHeight();
            if (ul5Var.P4) {
                int i7 = 0;
                while (true) {
                    if (i7 >= childCount2) {
                        io5Var = null;
                        break;
                    }
                    View childAt4 = dl5Var.getChildAt(i7);
                    io5Var = ul5Var.L4;
                    if (childAt4 == io5Var) {
                        break;
                    } else {
                        i7++;
                    }
                }
            } else {
                io5Var = ul5Var.L4;
            }
            if (io5Var != null && y5 < y6) {
                canvas3.save();
                if (ul5Var.O4 == null) {
                    f3 = 255.0f;
                    canvas3.clipRect(0.0f, (1.0f - ul5Var.V3) * y5, getMeasuredWidth(), (getMeasuredHeight() * ul5Var.V3) + ((1.0f - ul5Var.V3) * y6));
                } else {
                    f3 = 255.0f;
                }
                if (ul5Var.P4) {
                    measuredWidth = ((tj5Var.getMeasuredWidth() + tj5Var.getTop()) * ul5Var.V3) + ((1.0f - ul5Var.V3) * (io5Var.getY() + dl5Var.getY()));
                    left = (tj5Var.getLeft() * ul5Var.V3) + ((1.0f - ul5Var.V3) * (io5Var.getX() + dl5Var.getLeft()));
                } else {
                    measuredWidth = tj5Var.getMeasuredWidth() + tj5Var.getTop();
                    left = tj5Var.getLeft();
                }
                float f14 = measuredWidth;
                canvas3.translate(left, f14);
                if (ul5Var.P4) {
                    fArr = fArr2;
                    path = path2;
                    io5Var2 = io5Var;
                    canvas3.save();
                } else {
                    fArr = fArr2;
                    io5Var2 = io5Var;
                    path = path2;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, io5Var.getMeasuredWidth(), io5Var.getClipHeight(), (int) (ul5Var.V3 * f3), 31);
                }
                float clipHeight = (int) (((io5Var2.getClipHeight() - io5Var2.getMeasuredHeight()) * (1.0f - k93.g.getInterpolation(1.0f - ul5Var.V3))) + io5Var2.getMeasuredHeight());
                rectF.set(0.0f, 0.0f, io5Var2.getMeasuredWidth(), clipHeight);
                io5 io5Var6 = io5Var2;
                io5Var6.setProgressToAvatarPreview(ul5Var.P4 ? ul5Var.V3 : 1.0f);
                for (int i8 = 0; i8 < 4; i8++) {
                    fArr[i8] = (1.0f - ul5Var.V3) * cn.M(13.0f);
                    fArr[i8 + 4] = cn.M(13.0f);
                }
                path.reset();
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                path.close();
                canvas3.drawPath(path, paint);
                io5Var6.draw(canvas3);
                canvas3.restore();
                canvas3.restore();
                if (ul5Var.W3 != null) {
                    float f15 = f14 + clipHeight;
                    float measuredWidth2 = (getMeasuredWidth() - ul5Var.W3.getMeasuredWidth()) - cn.M(14.0f);
                    if (ul5Var.V3 != 1.0f) {
                        canvas3.saveLayerAlpha(measuredWidth2, f15, ul5Var.W3.getMeasuredWidth() + measuredWidth2, ul5Var.W3.getMeasuredHeight() + f15, (int) (ul5Var.V3 * f3), 31);
                    } else {
                        canvas3.save();
                    }
                    ul5Var.W3.setTranslationX(measuredWidth2 - r4.getLeft());
                    ul5Var.W3.setTranslationY(f15 - r4.getTop());
                    float f16 = (ul5Var.V3 * 0.2f) + 0.8f;
                    canvas3.scale(f16, f16, (ul5Var.W3.getMeasuredWidth() / 2.0f) + measuredWidth2, f15);
                    canvas3.translate(measuredWidth2, f15);
                    ul5Var.W3.draw(canvas3);
                    canvas3.restore();
                }
            }
            if (ul5Var.U3.n) {
                return;
            }
            canvas3.save();
            if (ul5Var.P4 && ul5Var.O4 == null) {
                canvas3.clipRect(0.0f, (1.0f - ul5Var.V3) * y5, getMeasuredWidth(), (getMeasuredHeight() * ul5Var.V3) + ((1.0f - ul5Var.V3) * y6));
            }
            canvas3.scale(tj5Var.getScaleX(), tj5Var.getScaleY(), tj5Var.getX(), tj5Var.getY());
            canvas3.translate(tj5Var.getX(), tj5Var.getY());
            tj5Var.draw(canvas3);
            canvas3.restore();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ul5 ul5Var = this.h0;
        cj5 cj5Var = ul5Var.n1;
        lj5 lj5Var = ul5Var.d4;
        dl5 dl5Var = ul5Var.I1;
        pj5 pj5Var = ul5Var.S3;
        if (ul5Var.j4) {
            if (view == dl5Var) {
                int childCount = dl5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = dl5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == pj5Var || view == cj5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (ul5.u5 || pj5Var.c != 1.0f || (view != ul5Var.G1 && view != ul5Var.Y1 && view != ul5Var.F1 && view != ul5Var.W2 && view != ul5Var.t3)) {
            if (ul5Var.u4 && view == pj5Var) {
                canvas.save();
                canvas.translate(lj5Var.getX() + pj5Var.getX(), lj5Var.getY() + pj5Var.getY());
                lj5Var.draw(canvas);
                canvas.restore();
                return true;
            }
            if (view != ul5Var.r4 && view != ul5Var.W3 && view != ul5Var.L4 && (!ul5Var.c4 || !ul5Var.Y3 || (view != dl5Var && view != cj5Var && view != ul5Var.U1 && view != ul5Var.j3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override // j5b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.h0.R1.H();
    }

    @Override // j5b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h0.R1.J();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int M = cn.M(74.0f);
        ul5 ul5Var = this.h0;
        ImageReceiver imageReceiver = ul5Var.R1;
        Drawable drawable = ul5Var.X1;
        pj5 pj5Var = ul5Var.S3;
        float f2 = ul5Var.r2 - M;
        int M2 = cn.M(15.0f) + getMeasuredHeight();
        int i = ul5Var.u0;
        int i2 = M2 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - ul5Var.u0) / ((M - ul5Var.u0) - cn.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - r2) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        ul5Var.K1();
        if (pj5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                d7c.q0.setColor(ul5Var.N3);
                float f3 = ul5Var.v0;
                float f4 = ul5Var.u0 + paddingTop;
                float measuredWidth = getMeasuredWidth() - ul5Var.v0;
                float M3 = ul5Var.u0 + paddingTop + cn.M(24.0f);
                RectF rectF = this.b0;
                rectF.set(f3, f4, measuredWidth, M3);
                canvas.drawRoundRect(rectF, cn.M(12.0f) * f, cn.M(12.0f) * f, d7c.q0);
            }
            d7c.q0.setColor(Color.argb((int) (ul5Var.G1.getAlpha() * 255.0f), (int) (Color.red(ul5Var.N3) * 0.8f), (int) (Color.green(ul5Var.N3) * 0.8f), (int) (Color.blue(ul5Var.N3) * 0.8f)));
            canvas.drawRect(ul5Var.v0, 0.0f, getMeasuredWidth() - ul5Var.v0, (int) (ul5Var.i0 * 1.0f), d7c.q0);
            lk5 lk5Var = ul5Var.s2;
            if (lk5Var != null) {
                d7c.q0.setColor(lk5Var.getBackgroundColor());
                canvas.drawRect(ul5Var.v0, 0.0f, getMeasuredWidth() - ul5Var.v0, (int) (ul5Var.i0 * 1.0f), d7c.q0);
            }
        }
        if (pj5Var.c != 0.0f) {
            d7c.q0.setColor(mr2.p(d7c.v0(null, d7c.Pg, false), (int) (pj5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), d7c.q0);
        }
        imageReceiver.h0((getMeasuredWidth() / 2.0f) - cn.M(30.0f), (getMeasuredHeight() / 2.0f) - cn.M(30.0f), cn.M(60.0f), cn.M(60.0f));
        imageReceiver.g(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ul5 ul5Var = this.h0;
        tj5 tj5Var = ul5Var.r4;
        if (ul5Var.L4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = ul5Var.W3.getX();
            float y2 = ul5Var.W3.getY();
            float x3 = ul5Var.W3.getX() + ul5Var.W3.getMeasuredWidth();
            float y3 = ul5Var.W3.getY() + ul5Var.W3.getMeasuredHeight();
            RectF rectF = this.b0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(tj5Var.getX(), tj5Var.getY(), tj5Var.getX() + tj5Var.getMeasuredWidth(), tj5Var.getY() + tj5Var.getMeasuredWidth() + ul5Var.L4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                ul5Var.P0(true);
                return true;
            }
        }
        if (motionEvent.getAction() != 0 || ul5Var.r2 == 0.0f || motionEvent.getY() >= ul5Var.r2 - cn.M(37.0f) || ul5Var.G1.getAlpha() != 0.0f || ul5Var.X3 || ul5Var.s2 != null || ul5Var.S3.b) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        ul5Var.dismiss();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ul5 ul5Var = this.h0;
        if (ul5Var.L4 == null || i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        ul5Var.P0(true);
        return true;
    }

    @Override // j5b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        ul5 ul5Var = this.h0;
        View view = ul5Var.z4;
        View view2 = ul5Var.y4;
        cj5 cj5Var = ul5Var.n1;
        pj5 pj5Var = ul5Var.S3;
        dl5 dl5Var = ul5Var.I1;
        if (ul5.u5 && this.e0 != ul5Var.x4 && this.f0) {
            f = dl5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.e0 = ul5Var.x4;
        pj5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        pj5Var.s = false;
        ul5Var.B1();
        this.f0 = true;
        if (!z2 || dl5Var.getLeft() == f) {
            return;
        }
        float left = f - dl5Var.getLeft();
        dl5Var.setTranslationX(left);
        cj5Var.setTranslationX(left);
        view2.setTranslationX(left);
        view.setTranslationX(left);
        ViewPropertyAnimator duration = dl5Var.animate().translationX(0.0f).setDuration(350L);
        k93 k93Var = k93.f;
        duration.setInterpolator(k93Var).start();
        view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(k93Var).start();
        view.animate().translationX(0.0f).setDuration(350L).setInterpolator(k93Var).start();
        cj5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(k93Var).start();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int M;
        int i3;
        int d;
        ul5 ul5Var = this.h0;
        bk5 bk5Var = ul5Var.y1;
        ij5 ij5Var = ul5Var.F1;
        LinearLayout linearLayout = ul5Var.t3;
        nk5 nk5Var = ul5Var.G1;
        bo5 bo5Var = ul5Var.f4;
        am5 am5Var = ul5Var.g4;
        jm4 jm4Var = ul5Var.Q1;
        i8d i8dVar = ul5Var.u1;
        q4b q4bVar = ul5Var.M1;
        View view = ul5Var.Y1;
        View view2 = ul5Var.z4;
        View view3 = ul5Var.y4;
        ArrayList arrayList = ul5Var.Q3;
        q4b q4bVar2 = ul5Var.O1;
        zj5 zj5Var = ul5Var.z1;
        ArrayList arrayList2 = ul5Var.R3;
        un9 un9Var = ul5Var.e4;
        pj5 pj5Var = ul5Var.S3;
        dl5 dl5Var = ul5Var.I1;
        lj5 lj5Var = ul5Var.d4;
        int size = View.MeasureSpec.getSize(i2);
        this.a0 = true;
        boolean z2 = View.MeasureSpec.getSize(i) > size && !cn.S1();
        LaunchActivity launchActivity = ul5Var.a2;
        if (launchActivity != null && cn.J1(launchActivity)) {
            z2 = ul5.t5;
        }
        View.MeasureSpec.getSize(i);
        pj5Var.getClass();
        boolean z3 = cn.S1() && View.MeasureSpec.getSize(i) > size && !ul5Var.e1();
        if (ul5.t5 != z2) {
            ul5.t5 = z2;
            if (i8dVar.getMeasuredWidth() == 0) {
                int i4 = i8dVar.getLayoutParams().width;
            }
            ul5Var.Y = false;
            jm4Var.x1(ul5.t5 ? 6 : 2);
            dl5Var.e0();
            lj5Var.e0();
            this.d0 = true;
            TextView textView = ul5Var.K1;
            if (textView != null) {
                textView.setVisibility(!ul5.t5 ? 0 : 8);
            }
        }
        if (ul5.u5 != z3) {
            ul5.u5 = z3;
            un9Var.setVisibility(z3 ? 0 : 8);
            dl5Var.e0();
            lj5Var.e0();
            z = true;
            this.d0 = true;
        } else {
            z = true;
        }
        if (this.d0) {
            ul5Var.z0(z);
            ul5Var.H1.f();
            am5Var.G(un9Var, false);
            if (ul5.u5) {
                bo5Var.I(un9Var, false);
            }
            un9Var.setVisibility(ul5.u5 ? 0 : 8);
            bo5Var.H(un9Var, ul5.u5 && !pj5Var.b, true);
            boolean z4 = ul5.u5;
            ul5Var.E4 = !z4 || pj5Var.b;
            boolean z5 = !z4 && pj5Var.b;
            am5Var.F(lj5Var, z5);
            lj5Var.setVisibility(z5 ? 0 : 8);
            dl5Var.setVisibility((ul5.u5 || !pj5Var.b) ? 0 : 8);
            jm4Var.x1(ul5.t5 ? 6 : 2);
            ul5Var.H1(false, false);
            dl5Var.e0();
            lj5Var.e0();
            cn.Z3(dl5Var);
            this.d0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            pj5Var.setIsTablet(ul5.u5);
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ((um5) arrayList2.get(i5)).j(true);
            }
        }
        int paddingTop = (size - getPaddingTop()) - (ul5Var.e1() ? cn.M(72.0f) : cn.M(245.0f));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) pj5Var.getLayoutParams();
        if (ul5.u5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ul5Var.b2[i6].getLayoutParams();
            if (ul5.u5) {
                layoutParams2.rightMargin = cn.M(328.0f);
            } else {
                layoutParams2.rightMargin = cn.M(8.0f);
            }
        }
        if (un9Var != null) {
            ((FrameLayout.LayoutParams) un9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (zj5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) zj5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        int M2 = cn.M(ul5Var.e1() ? 40.0f : 90.0f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) dl5Var.getLayoutParams();
        if (ul5.u5) {
            layoutParams3.gravity = ul5Var.x4 ? 5 : 1;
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
            if (ul5.t5) {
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
        if (!ul5.t5 || ul5.u5) {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M2;
            if (ul5.u5) {
                layoutParams4.gravity = ul5Var.x4 ? 85 : 81;
                layoutParams4.width = cn.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M2;
            if (ul5.u5) {
                layoutParams5.gravity = ul5Var.x4 ? 85 : 81;
                layoutParams5.width = cn.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        } else {
            view3.setVisibility(8);
            view2.setVisibility(8);
        }
        if (ul5.t5) {
            lj5Var.setPadding(0, cn.M(9.0f), 0, cn.M(9.0f));
        } else {
            lj5Var.setPadding(cn.M(9.0f), 0, cn.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) ul5Var.n1.getLayoutParams();
        if (ul5.u5) {
            layoutParams6.width = cn.M(320.0f);
            layoutParams6.height = cn.M(120.0f);
            layoutParams6.gravity = ul5Var.x4 ? 85 : 81;
            layoutParams6.rightMargin = 0;
        } else if (ul5.t5) {
            layoutParams6.width = cn.M(f);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = cn.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (!ul5.t5 || ul5.u5) {
            ((FrameLayout.LayoutParams) nk5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) ij5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        } else {
            ((FrameLayout.LayoutParams) nk5Var.getLayoutParams()).rightMargin = cn.M(f);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = cn.M(f);
            ((FrameLayout.LayoutParams) ij5Var.getLayoutParams()).rightMargin = cn.M(f);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = cn.M(f);
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) lj5Var.getLayoutParams();
        if (ul5.t5) {
            if (!((bi6) lj5Var.getLayoutManager()).o) {
                ((bi6) lj5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = cn.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = cn.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((bi6) lj5Var.getLayoutManager()).o) {
                ((bi6) lj5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = cn.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = cn.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        bk5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) bk5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (zj5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) zj5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(cn.M(259.0f), (paddingTop / 5) * 3);
        if (ul5.u5) {
            d = 0;
            i3 = 0;
        } else {
            i3 = 0;
            d = jz6.d(8.0f, paddingTop - max, 0);
        }
        if (dl5Var.getPaddingTop() != d || dl5Var.getPaddingBottom() != M) {
            dl5Var.setPadding(i3, d, i3, M);
        }
        if (q4bVar2 != null) {
            int M5 = ((cn.M(60.0f) + (paddingTop - d)) / 2) + d;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) q4bVar.getLayoutParams();
            layoutParams9.topMargin = M5 - cn.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) q4bVar2.getLayoutParams();
            layoutParams10.topMargin = cn.M(80.0f) + M5;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) ul5Var.N1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (cn.M(20.0f) + layoutParams10.topMargin <= size - cn.M(231.0f)) {
                    q4bVar.setVisibility(0);
                    q4bVar2.setVisibility(0);
                    layoutParams11.topMargin = M5;
                }
            }
            q4bVar.setVisibility(4);
            q4bVar2.setVisibility(4);
            layoutParams11.topMargin = M5 - cn.M(20.0f);
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ((um5) arrayList.get(i7)).g(pj5Var.b, true);
        }
        this.a0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.c0) {
            this.c0 = measuredHeight;
            ul5Var.P0(false);
        }
        ul5Var.i4.f = getMeasuredWidth();
        ul5Var.K0();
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
