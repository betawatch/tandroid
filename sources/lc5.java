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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class lc5 extends psa {
    public boolean q0;
    public final RectF r0;
    public int s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public final HashMap w0;
    public final /* synthetic */ fd5 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc5(fd5 fd5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.x0 = fd5Var;
        this.q0 = false;
        this.r0 = new RectF();
        this.w0 = new HashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03f1  */
    @Override // psa, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        boolean z;
        float f2;
        Canvas canvas2;
        Canvas canvas3;
        vf5 vf5Var;
        float f3;
        float measuredWidth;
        float left;
        float[] fArr;
        Path path;
        vf5 vf5Var2;
        ArrayList arrayList;
        HashMap hashMap;
        float x;
        float y;
        float x2;
        float y2;
        boolean z2;
        Shader.TileMode tileMode;
        fd5 fd5Var = this.x0;
        View view = fd5Var.w4;
        ArrayList arrayList2 = fd5Var.N3;
        zd5 zd5Var = fd5Var.R1;
        Paint paint = fd5Var.s2;
        wa5 wa5Var = fd5Var.a4;
        eb5 eb5Var = fd5Var.o4;
        ab5 ab5Var = fd5Var.P3;
        nc5 nc5Var = fd5Var.F1;
        boolean z3 = true;
        if (fd5Var.g4 || fd5Var.r4 || Build.VERSION.SDK_INT < 31 || !canvas.isHardwareAccelerated() || pl.n0) {
            f = 1.0f;
        } else {
            if (fd5Var.C4 == null) {
                fd5Var.C4 = new RenderNode("CallActivity.Blur");
                fd5Var.D4 = psa.getRenderNodeScale();
                ColorMatrix colorMatrix = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                float blurRadius = psa.getBlurRadius();
                RenderNode renderNode = fd5Var.C4;
                f = 1.0f;
                tileMode = Shader.TileMode.DECAL;
                renderNode.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(blurRadius, blurRadius, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix))));
                zd5Var.setBlurRoot(this);
                RenderNode renderNode2 = fd5Var.C4;
                float f4 = fd5Var.D4;
                zd5Var.V0 = renderNode2;
                zd5Var.W0 = f4;
                xc6 xc6Var = fd5Var.g3;
                xc6Var.d = this;
                xc6Var.b = renderNode2;
                xc6Var.c = f4;
            } else {
                f = 1.0f;
            }
            int round = Math.round(getMeasuredWidth() / fd5Var.D4);
            int round2 = Math.round(getMeasuredHeight() / fd5Var.D4);
            fd5Var.g4 = true;
            fd5Var.C4.setPosition(0, 0, round, round2);
            RecordingCanvas beginRecording = fd5Var.C4.beginRecording();
            float f5 = f / fd5Var.D4;
            beginRecording.scale(f5, f5);
            dispatchDraw(beginRecording);
            fd5Var.C4.endRecording();
            fd5Var.g4 = false;
        }
        for (int i = 0; i < nc5Var.getChildCount(); i++) {
            View childAt = nc5Var.getChildAt(i);
            if (childAt instanceof vf5) {
                ((vf5) childAt).setDrawAvatar(true);
            }
            if (!(childAt instanceof md5)) {
                if (childAt.getMeasuredWidth() != nc5Var.getMeasuredWidth()) {
                    childAt.setTranslationX((nc5Var.getMeasuredWidth() - childAt.getMeasuredWidth()) >> 1);
                } else {
                    childAt.setTranslationX(0.0f);
                }
            }
        }
        if (ab5Var.r == null) {
            z = true;
            for (int i2 = 0; i2 < wa5Var.getChildCount(); i2++) {
                ((kd5) wa5Var.getChildAt(i2)).setProgressToFullscreen(1.0f);
            }
        } else if (wa5Var.getVisibility() == 0) {
            HashMap hashMap2 = this.w0;
            hashMap2.clear();
            int i3 = 0;
            while (i3 < nc5Var.getChildCount()) {
                View childAt2 = nc5Var.getChildAt(i3);
                if (childAt2.isAttachedToWindow()) {
                    if (childAt2 instanceof md5) {
                        nc5Var.getClass();
                        if (RecyclerView.S(childAt2) >= 0) {
                            md5 md5Var = (md5) childAt2;
                            z2 = z3;
                            if (md5Var.getRenderer() != ab5Var.E) {
                                hashMap2.put(md5Var.getParticipant(), childAt2);
                            }
                        }
                    }
                    z2 = z3;
                    if (childAt2 instanceof vf5) {
                        nc5Var.getClass();
                        if (RecyclerView.S(childAt2) >= 0) {
                            vf5 vf5Var3 = (vf5) childAt2;
                            hashMap2.put(vf5Var3.getParticipant(), vf5Var3);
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
            while (i4 < wa5Var.getChildCount()) {
                kd5 kd5Var = (kd5) wa5Var.getChildAt(i4);
                View view2 = (View) hashMap2.get(kd5Var.getVideoParticipant());
                if (view2 == null) {
                    view2 = (View) hashMap2.get(kd5Var.getParticipant());
                }
                float f6 = ab5Var.c;
                if (!fd5Var.z4.k()) {
                    kd5Var.setAlpha(f);
                }
                if (view2 != null) {
                    if (view2 instanceof md5) {
                        md5 md5Var2 = (md5) view2;
                        x = (nc5Var.getX() + md5Var2.getLeft()) - ab5Var.getLeft();
                        y = (nc5Var.getY() + md5Var2.getTop()) - ab5Var.getTop();
                        x2 = wa5Var.getX() + kd5Var.getLeft();
                        y2 = wa5Var.getY() + kd5Var.getTop();
                        hashMap = hashMap2;
                    } else {
                        x = ((nc5Var.getX() + r6.getLeft()) - ab5Var.getLeft()) + r6.getAvatarImageView().getLeft() + (r6.getAvatarImageView().getMeasuredWidth() >> 1);
                        y = ((nc5Var.getY() + r6.getTop()) - ab5Var.getTop()) + r6.getAvatarImageView().getTop() + (r6.getAvatarImageView().getMeasuredHeight() >> 1);
                        x2 = wa5Var.getX() + kd5Var.getLeft() + (kd5Var.getMeasuredWidth() >> 1);
                        hashMap = hashMap2;
                        y2 = wa5Var.getY() + kd5Var.getTop() + (kd5Var.getMeasuredHeight() >> 1);
                        ((vf5) view2).setDrawAvatar(false);
                    }
                    float f7 = 1.0f - f6;
                    kd5Var.setTranslationX((x - x2) * f7);
                    kd5Var.setTranslationY((y - y2) * f7);
                    kd5Var.setScaleX(1.0f);
                    kd5Var.setScaleY(1.0f);
                    kd5Var.setProgressToFullscreen(f6);
                } else {
                    hashMap = hashMap2;
                    kd5Var.setScaleX(1.0f);
                    kd5Var.setScaleY(1.0f);
                    kd5Var.setTranslationX(0.0f);
                    kd5Var.setTranslationY(0.0f);
                    kd5Var.setProgressToFullscreen(1.0f);
                    if (kd5Var.getRenderer() == null) {
                        kd5Var.setAlpha(f6);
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
            ge5 ge5Var = (ge5) arrayList2.get(i5);
            mc9 mc9Var = fd5Var.b4;
            ce5 ce5Var = ge5Var.a;
            if (!ge5Var.h && !ge5Var.f && !ge5Var.P) {
                ge5Var.y0 = false;
                float f8 = ab5Var.c;
                if (ge5Var.r || ge5Var.b) {
                    arrayList = arrayList2;
                    md5 md5Var3 = ge5Var.c;
                    if (md5Var3 == null && ge5Var.e == null) {
                        ge5Var.setTranslationX(0.0f);
                        ge5Var.setTranslationY(0.0f);
                    } else {
                        md5 md5Var4 = ge5Var.e;
                        if (md5Var4 != null) {
                            md5Var3 = md5Var4;
                        } else {
                            mc9Var = nc5Var;
                        }
                        float x3 = ((mc9Var.getX() + md5Var3.getX()) - ge5Var.getLeft()) - ab5Var.getLeft();
                        float y3 = ((mc9Var.getY() + (md5Var3.getY() + pl.M(2.0f))) - ge5Var.getTop()) - ab5Var.getTop();
                        float f9 = 1.0f - f8;
                        float f10 = f8 * 0.0f;
                        ge5Var.setTranslationX((x3 * f9) + f10);
                        ge5Var.setTranslationY((y3 * f9) + f10);
                    }
                    ce5Var.setRoundCorners(pl.M(8.0f));
                    kd5 kd5Var2 = ge5Var.d;
                    if (kd5Var2 != null) {
                        kd5Var2.setAlpha(f8);
                    }
                    if (!ge5Var.b && ge5Var.c == null && ge5Var.e == null) {
                        ge5Var.setAlpha(f8);
                    } else if (!ge5Var.F) {
                        ge5Var.setAlpha(1.0f);
                    }
                } else {
                    kd5 kd5Var3 = ge5Var.d;
                    if (kd5Var3 != null) {
                        wa5Var.getClass();
                        if (RecyclerView.S(kd5Var3) == -1 ? z : false) {
                            ge5Var.setAlpha(ge5Var.d.getAlpha());
                        } else if (ge5Var.c == null) {
                            if (ge5Var.w && !ge5Var.F) {
                                ge5Var.setAlpha(f8);
                            }
                            ge5Var.d.setAlpha(f8);
                            f8 = 1.0f;
                        } else {
                            ge5Var.d.setAlpha(1.0f);
                            if (ge5Var.w && !ge5Var.F) {
                                ge5Var.setAlpha(1.0f);
                            }
                        }
                        ge5Var.setTranslationX((wa5Var.getX() + ge5Var.d.getX()) - ge5Var.getLeft());
                        float f11 = 1.0f - f8;
                        ge5Var.setTranslationY((wa5Var.getY() + (ge5Var.d.getY() + (pl.M(2.0f) * f11))) - ge5Var.getTop());
                        ce5Var.setRoundCorners((pl.M(8.0f) * f11) + (pl.M(13.0f) * f8));
                    } else {
                        md5 md5Var5 = ge5Var.c;
                        if (md5Var5 != null || ge5Var.e != null) {
                            md5 md5Var6 = ge5Var.e;
                            if (md5Var6 == null) {
                                mc9Var = nc5Var;
                            } else if (md5Var5 != null) {
                                arrayList = arrayList2;
                                if (!fd5.r5 || ge5Var.y.b) {
                                    mc9Var = nc5Var;
                                } else {
                                    md5Var5 = md5Var6;
                                }
                                ge5Var.setTranslationX(((mc9Var.getX() + md5Var5.getX()) - ge5Var.getLeft()) - ab5Var.getLeft());
                                ge5Var.setTranslationY(((mc9Var.getY() + (md5Var5.getY() + pl.M(2.0f))) - ge5Var.getTop()) - ab5Var.getTop());
                                ce5Var.setRoundCorners(pl.M(8.0f));
                                if (ge5Var.w && !ge5Var.F) {
                                    if (fd5.r5) {
                                        ge5Var.y0 = z;
                                        ge5Var.setAlpha(md5Var5.getAlpha() * (1.0f - f8));
                                    } else if (ge5Var.c != null && ge5Var.e == null) {
                                        ge5Var.setAlpha(md5Var5.getAlpha() * f8);
                                    }
                                }
                            } else {
                                md5Var5 = md5Var6;
                            }
                            arrayList = arrayList2;
                            ge5Var.setTranslationX(((mc9Var.getX() + md5Var5.getX()) - ge5Var.getLeft()) - ab5Var.getLeft());
                            ge5Var.setTranslationY(((mc9Var.getY() + (md5Var5.getY() + pl.M(2.0f))) - ge5Var.getTop()) - ab5Var.getTop());
                            ce5Var.setRoundCorners(pl.M(8.0f));
                            if (ge5Var.w) {
                                if (fd5.r5) {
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
        boolean z4 = fd5.r5;
        View view3 = fd5Var.v4;
        if (z4) {
            f2 = 1.0f;
            view3.setAlpha(1.0f);
            view.setAlpha(1.0f);
        } else {
            f2 = 1.0f;
            view3.setAlpha(1.0f - ab5Var.c);
            view.setAlpha(1.0f - ab5Var.c);
        }
        if (ab5Var.M0) {
            nc5Var.setAlpha(f2 - ab5Var.c);
        } else {
            nc5Var.setAlpha(f2);
        }
        super.dispatchDraw(canvas);
        if (fd5Var.r4) {
            return;
        }
        boolean z5 = fd5Var.U3;
        vf5 vf5Var4 = fd5Var.I4;
        RectF rectF = this.r0;
        if (!z5) {
            if (vf5Var4 != null) {
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), fd5Var.H4);
                float y4 = nc5Var.getY();
                nc5Var.getY();
                nc5Var.getMeasuredHeight();
                if (!fd5Var.M4) {
                    if (fd5Var.L4 == null) {
                        ge5 ge5Var2 = fd5Var.K4;
                        if (ge5Var2 == null || !ge5Var2.w) {
                            return;
                        }
                        canvas.save();
                        canvas.translate(ab5Var.getX() + fd5Var.K4.getX(), ab5Var.getY() + fd5Var.K4.getY());
                        fd5Var.K4.draw(canvas);
                        canvas.restore();
                        return;
                    }
                    canvas.save();
                    canvas.translate(ab5Var.getX() + wa5Var.getX() + fd5Var.L4.getX(), ab5Var.getY() + wa5Var.getY() + fd5Var.L4.getY());
                    if (fd5Var.L4.getRenderer() == null || !fd5Var.L4.getRenderer().w || fd5Var.L4.getRenderer().b) {
                        fd5Var.L4.draw(canvas);
                    } else {
                        fd5Var.L4.getRenderer().draw(canvas);
                    }
                    fd5Var.L4.c(canvas);
                    canvas.restore();
                    return;
                }
                int childCount = nc5Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt3 = nc5Var.getChildAt(i6);
                    if (childAt3 == fd5Var.I4) {
                        float max = Math.max(nc5Var.getLeft(), childAt3.getX() + nc5Var.getLeft());
                        float max2 = Math.max(y4, childAt3.getY() + nc5Var.getY());
                        float min = Math.min(nc5Var.getRight(), childAt3.getX() + nc5Var.getLeft() + childAt3.getMeasuredWidth());
                        float min2 = Math.min(nc5Var.getY() + nc5Var.getMeasuredHeight(), childAt3.getY() + nc5Var.getY() + fd5Var.I4.getClipHeight());
                        if (max2 < min2) {
                            if (childAt3.getAlpha() != 1.0f) {
                                canvas2 = canvas;
                                canvas2.saveLayerAlpha(max, max2, min, min2, (int) (childAt3.getAlpha() * 255.0f), 31);
                            } else {
                                canvas2 = canvas;
                                canvas2.save();
                            }
                            canvas2.clipRect(max, max2, min, getMeasuredHeight());
                            canvas2.translate(childAt3.getX() + nc5Var.getLeft(), childAt3.getY() + nc5Var.getY());
                            float alpha = fd5Var.H4.getAlpha() / 100.0f;
                            rectF.set(0.0f, 0.0f, childAt3.getMeasuredWidth(), (int) (((fd5Var.I4.getClipHeight() - fd5Var.I4.getMeasuredHeight()) * (1.0f - k63.g.getInterpolation(1.0f - alpha))) + fd5Var.I4.getMeasuredHeight()));
                            vf5 vf5Var5 = fd5Var.I4;
                            paint.getColor();
                            ura[] uraVarArr = vf5Var5.d;
                            if (TextUtils.isEmpty(uraVarArr[4].getText())) {
                                alpha = 0.0f;
                            }
                            uraVarArr[4].setFullAlpha(alpha);
                            uraVarArr[4].h(0, 0);
                            vf5Var5.invalidate();
                            canvas2.drawRoundRect(rectF, pl.M(13.0f), pl.M(13.0f), paint);
                            childAt3.draw(canvas2);
                            canvas2.restore();
                        }
                    }
                }
                return;
            }
            return;
        }
        if (vf5Var4 != null) {
            if (fd5Var.V3) {
                canvas3 = canvas;
            } else {
                canvas3 = canvas;
                canvas3.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), fd5Var.H4);
            }
            float y5 = nc5Var.getY();
            float[] fArr2 = new float[8];
            Path path2 = new Path();
            int childCount2 = nc5Var.getChildCount();
            float y6 = nc5Var.getY() + nc5Var.getMeasuredHeight();
            if (fd5Var.M4) {
                int i7 = 0;
                while (true) {
                    if (i7 >= childCount2) {
                        vf5Var = null;
                        break;
                    }
                    View childAt4 = nc5Var.getChildAt(i7);
                    vf5Var = fd5Var.I4;
                    if (childAt4 == vf5Var) {
                        break;
                    } else {
                        i7++;
                    }
                }
            } else {
                vf5Var = fd5Var.I4;
            }
            if (vf5Var != null && y5 < y6) {
                canvas3.save();
                if (fd5Var.L4 == null) {
                    f3 = 255.0f;
                    canvas3.clipRect(0.0f, (1.0f - fd5Var.S3) * y5, getMeasuredWidth(), (getMeasuredHeight() * fd5Var.S3) + ((1.0f - fd5Var.S3) * y6));
                } else {
                    f3 = 255.0f;
                }
                if (fd5Var.M4) {
                    measuredWidth = ((eb5Var.getMeasuredWidth() + eb5Var.getTop()) * fd5Var.S3) + ((1.0f - fd5Var.S3) * (vf5Var.getY() + nc5Var.getY()));
                    left = (eb5Var.getLeft() * fd5Var.S3) + ((1.0f - fd5Var.S3) * (vf5Var.getX() + nc5Var.getLeft()));
                } else {
                    measuredWidth = eb5Var.getMeasuredWidth() + eb5Var.getTop();
                    left = eb5Var.getLeft();
                }
                float f12 = measuredWidth;
                canvas3.translate(left, f12);
                if (fd5Var.M4) {
                    fArr = fArr2;
                    path = path2;
                    vf5Var2 = vf5Var;
                    canvas3.save();
                } else {
                    fArr = fArr2;
                    vf5Var2 = vf5Var;
                    path = path2;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, vf5Var.getMeasuredWidth(), vf5Var.getClipHeight(), (int) (fd5Var.S3 * f3), 31);
                }
                float clipHeight = (int) (((vf5Var2.getClipHeight() - vf5Var2.getMeasuredHeight()) * (1.0f - k63.g.getInterpolation(1.0f - fd5Var.S3))) + vf5Var2.getMeasuredHeight());
                rectF.set(0.0f, 0.0f, vf5Var2.getMeasuredWidth(), clipHeight);
                vf5 vf5Var6 = vf5Var2;
                vf5Var6.setProgressToAvatarPreview(fd5Var.M4 ? fd5Var.S3 : 1.0f);
                for (int i8 = 0; i8 < 4; i8++) {
                    fArr[i8] = (1.0f - fd5Var.S3) * pl.M(13.0f);
                    fArr[i8 + 4] = pl.M(13.0f);
                }
                path.reset();
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                path.close();
                canvas3.drawPath(path, paint);
                vf5Var6.draw(canvas3);
                canvas3.restore();
                canvas3.restore();
                if (fd5Var.T3 != null) {
                    float f13 = f12 + clipHeight;
                    float measuredWidth2 = (getMeasuredWidth() - fd5Var.T3.getMeasuredWidth()) - pl.M(14.0f);
                    if (fd5Var.S3 != 1.0f) {
                        canvas3.saveLayerAlpha(measuredWidth2, f13, fd5Var.T3.getMeasuredWidth() + measuredWidth2, fd5Var.T3.getMeasuredHeight() + f13, (int) (fd5Var.S3 * f3), 31);
                    } else {
                        canvas3.save();
                    }
                    fd5Var.T3.setTranslationX(measuredWidth2 - r4.getLeft());
                    fd5Var.T3.setTranslationY(f13 - r4.getTop());
                    float f14 = (fd5Var.S3 * 0.2f) + 0.8f;
                    canvas3.scale(f14, f14, (fd5Var.T3.getMeasuredWidth() / 2.0f) + measuredWidth2, f13);
                    canvas3.translate(measuredWidth2, f13);
                    fd5Var.T3.draw(canvas3);
                    canvas3.restore();
                }
            }
            if (fd5Var.R3.n) {
                return;
            }
            canvas3.save();
            if (fd5Var.M4 && fd5Var.L4 == null) {
                canvas3.clipRect(0.0f, (1.0f - fd5Var.S3) * y5, getMeasuredWidth(), (getMeasuredHeight() * fd5Var.S3) + ((1.0f - fd5Var.S3) * y6));
            }
            canvas3.scale(eb5Var.getScaleX(), eb5Var.getScaleY(), eb5Var.getX(), eb5Var.getY());
            canvas3.translate(eb5Var.getX(), eb5Var.getY());
            eb5Var.draw(canvas3);
            canvas3.restore();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        fd5 fd5Var = this.x0;
        na5 na5Var = fd5Var.k1;
        wa5 wa5Var = fd5Var.a4;
        nc5 nc5Var = fd5Var.F1;
        ab5 ab5Var = fd5Var.P3;
        if (fd5Var.g4) {
            if (view == nc5Var) {
                int childCount = nc5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = nc5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == ab5Var || view == na5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (fd5.r5 || ab5Var.c != 1.0f || (view != fd5Var.D1 && view != fd5Var.V1 && view != fd5Var.C1 && view != fd5Var.T2 && view != fd5Var.q3)) {
            if (fd5Var.r4 && view == ab5Var) {
                canvas.save();
                canvas.translate(wa5Var.getX() + ab5Var.getX(), wa5Var.getY() + ab5Var.getY());
                wa5Var.draw(canvas);
                canvas.restore();
                return true;
            }
            if (view != fd5Var.o4 && view != fd5Var.T3 && view != fd5Var.I4 && (!fd5Var.Z3 || !fd5Var.V3 || (view != nc5Var && view != na5Var && view != fd5Var.R1 && view != fd5Var.g3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override // psa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.x0.O1.I();
    }

    @Override // psa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.x0.O1.K();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int M = pl.M(74.0f);
        fd5 fd5Var = this.x0;
        ImageReceiver imageReceiver = fd5Var.O1;
        Drawable drawable = fd5Var.U1;
        ab5 ab5Var = fd5Var.P3;
        float f2 = fd5Var.o2 - M;
        int M2 = pl.M(15.0f) + getMeasuredHeight();
        int i = fd5Var.r0;
        int i2 = M2 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - fd5Var.r0) / ((M - fd5Var.r0) - pl.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - r2) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        fd5Var.J1();
        if (ab5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                wtb.s0.setColor(fd5Var.K3);
                float f3 = fd5Var.s0;
                float f4 = fd5Var.r0 + paddingTop;
                float measuredWidth = getMeasuredWidth() - fd5Var.s0;
                float M3 = fd5Var.r0 + paddingTop + pl.M(24.0f);
                RectF rectF = this.r0;
                rectF.set(f3, f4, measuredWidth, M3);
                canvas.drawRoundRect(rectF, pl.M(12.0f) * f, pl.M(12.0f) * f, wtb.s0);
            }
            wtb.s0.setColor(Color.argb((int) (fd5Var.D1.getAlpha() * 255.0f), (int) (Color.red(fd5Var.K3) * 0.8f), (int) (Color.green(fd5Var.K3) * 0.8f), (int) (Color.blue(fd5Var.K3) * 0.8f)));
            canvas.drawRect(fd5Var.s0, 0.0f, getMeasuredWidth() - fd5Var.s0, (int) (fd5Var.f0 * 1.0f), wtb.s0);
            wb5 wb5Var = fd5Var.p2;
            if (wb5Var != null) {
                wtb.s0.setColor(wb5Var.getBackgroundColor());
                canvas.drawRect(fd5Var.s0, 0.0f, getMeasuredWidth() - fd5Var.s0, (int) (fd5Var.f0 * 1.0f), wtb.s0);
            }
        }
        if (ab5Var.c != 0.0f) {
            wtb.s0.setColor(mo2.o(wtb.w0(null, wtb.Xg, false), (int) (ab5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), wtb.s0);
        }
        imageReceiver.i0((getMeasuredWidth() / 2.0f) - pl.M(30.0f), (getMeasuredHeight() / 2.0f) - pl.M(30.0f), pl.M(60.0f), pl.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        fd5 fd5Var = this.x0;
        eb5 eb5Var = fd5Var.o4;
        if (fd5Var.I4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = fd5Var.T3.getX();
            float y2 = fd5Var.T3.getY();
            float x3 = fd5Var.T3.getX() + fd5Var.T3.getMeasuredWidth();
            float y3 = fd5Var.T3.getY() + fd5Var.T3.getMeasuredHeight();
            RectF rectF = this.r0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(eb5Var.getX(), eb5Var.getY(), eb5Var.getX() + eb5Var.getMeasuredWidth(), eb5Var.getY() + eb5Var.getMeasuredWidth() + fd5Var.I4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                fd5Var.O0(true);
                return true;
            }
        }
        if (motionEvent.getAction() != 0 || fd5Var.o2 == 0.0f || motionEvent.getY() >= fd5Var.o2 - pl.M(37.0f) || fd5Var.D1.getAlpha() != 0.0f || fd5Var.U3 || fd5Var.p2 != null || fd5Var.P3.b) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        fd5Var.dismiss();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        fd5 fd5Var = this.x0;
        if (fd5Var.I4 == null || i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        fd5Var.O0(true);
        return true;
    }

    @Override // psa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        fd5 fd5Var = this.x0;
        View view = fd5Var.w4;
        View view2 = fd5Var.v4;
        na5 na5Var = fd5Var.k1;
        ab5 ab5Var = fd5Var.P3;
        nc5 nc5Var = fd5Var.F1;
        if (fd5.r5 && this.u0 != fd5Var.u4 && this.v0) {
            f = nc5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.u0 = fd5Var.u4;
        ab5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        ab5Var.s = false;
        fd5Var.A1();
        this.v0 = true;
        if (!z2 || nc5Var.getLeft() == f) {
            return;
        }
        float left = f - nc5Var.getLeft();
        nc5Var.setTranslationX(left);
        na5Var.setTranslationX(left);
        view2.setTranslationX(left);
        view.setTranslationX(left);
        ViewPropertyAnimator duration = nc5Var.animate().translationX(0.0f).setDuration(350L);
        k63 k63Var = k63.f;
        duration.setInterpolator(k63Var).start();
        view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(k63Var).start();
        view.animate().translationX(0.0f).setDuration(350L).setInterpolator(k63Var).start();
        na5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(k63Var).start();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int M;
        int i3;
        int e;
        fd5 fd5Var = this.x0;
        mb5 mb5Var = fd5Var.v1;
        ta5 ta5Var = fd5Var.C1;
        LinearLayout linearLayout = fd5Var.q3;
        yb5 yb5Var = fd5Var.D1;
        of5 of5Var = fd5Var.c4;
        ld5 ld5Var = fd5Var.d4;
        lg4 lg4Var = fd5Var.N1;
        nsc nscVar = fd5Var.r1;
        ura uraVar = fd5Var.J1;
        View view = fd5Var.V1;
        View view2 = fd5Var.w4;
        View view3 = fd5Var.v4;
        ArrayList arrayList = fd5Var.N3;
        ura uraVar2 = fd5Var.L1;
        kb5 kb5Var = fd5Var.w1;
        ArrayList arrayList2 = fd5Var.O3;
        mc9 mc9Var = fd5Var.b4;
        ab5 ab5Var = fd5Var.P3;
        nc5 nc5Var = fd5Var.F1;
        wa5 wa5Var = fd5Var.a4;
        int size = View.MeasureSpec.getSize(i2);
        this.q0 = true;
        boolean z2 = View.MeasureSpec.getSize(i) > size && !pl.Q1();
        LaunchActivity launchActivity = fd5Var.X1;
        if (launchActivity != null && pl.H1(launchActivity)) {
            z2 = fd5.q5;
        }
        View.MeasureSpec.getSize(i);
        ab5Var.getClass();
        boolean z3 = pl.Q1() && View.MeasureSpec.getSize(i) > size && !fd5Var.d1();
        if (fd5.q5 != z2) {
            fd5.q5 = z2;
            if (nscVar.getMeasuredWidth() == 0) {
                int i4 = nscVar.getLayoutParams().width;
            }
            fd5Var.V = false;
            lg4Var.x1(fd5.q5 ? 6 : 2);
            nc5Var.c0();
            wa5Var.c0();
            this.t0 = true;
            TextView textView = fd5Var.H1;
            if (textView != null) {
                textView.setVisibility(!fd5.q5 ? 0 : 8);
            }
        }
        if (fd5.r5 != z3) {
            fd5.r5 = z3;
            mc9Var.setVisibility(z3 ? 0 : 8);
            nc5Var.c0();
            wa5Var.c0();
            z = true;
            this.t0 = true;
        } else {
            z = true;
        }
        if (this.t0) {
            fd5Var.y0(z);
            fd5Var.E1.f();
            ld5Var.G(mc9Var, false);
            if (fd5.r5) {
                of5Var.I(mc9Var, false);
            }
            mc9Var.setVisibility(fd5.r5 ? 0 : 8);
            of5Var.H(mc9Var, fd5.r5 && !ab5Var.b, true);
            boolean z4 = fd5.r5;
            fd5Var.B4 = !z4 || ab5Var.b;
            boolean z5 = !z4 && ab5Var.b;
            ld5Var.F(wa5Var, z5);
            wa5Var.setVisibility(z5 ? 0 : 8);
            nc5Var.setVisibility((fd5.r5 || !ab5Var.b) ? 0 : 8);
            lg4Var.x1(fd5.q5 ? 6 : 2);
            fd5Var.G1(false, false);
            nc5Var.c0();
            wa5Var.c0();
            pl.X3(nc5Var);
            this.t0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            ab5Var.setIsTablet(fd5.r5);
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ((ge5) arrayList2.get(i5)).j(true);
            }
        }
        int paddingTop = (size - getPaddingTop()) - (fd5Var.d1() ? pl.M(72.0f) : pl.M(245.0f));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ab5Var.getLayoutParams();
        if (fd5.r5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) fd5Var.Y1[i6].getLayoutParams();
            if (fd5.r5) {
                layoutParams2.rightMargin = pl.M(328.0f);
            } else {
                layoutParams2.rightMargin = pl.M(8.0f);
            }
        }
        if (mc9Var != null) {
            ((FrameLayout.LayoutParams) mc9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (kb5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) kb5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        int M2 = pl.M(fd5Var.d1() ? 40.0f : 90.0f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) nc5Var.getLayoutParams();
        if (fd5.r5) {
            layoutParams3.gravity = fd5Var.u4 ? 5 : 1;
            layoutParams3.width = pl.M(320.0f);
            int M3 = pl.M(4.0f);
            layoutParams3.leftMargin = M3;
            layoutParams3.rightMargin = M3;
            layoutParams3.bottomMargin = M2;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            M = pl.M(60.0f);
            f = 90.0f;
        } else {
            f = 90.0f;
            if (fd5.q5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = pl.M(14.0f);
                layoutParams3.rightMargin = pl.M(90.0f);
                layoutParams3.leftMargin = pl.M(14.0f);
                M = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                M = pl.M(60.0f);
                layoutParams3.bottomMargin = M2;
                layoutParams3.topMargin = pl.M(14.0f) + a.getCurrentActionBarHeight();
                int M4 = pl.M(14.0f);
                layoutParams3.leftMargin = M4;
                layoutParams3.rightMargin = M4;
            }
        }
        if (!fd5.q5 || fd5.r5) {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M2;
            if (fd5.r5) {
                layoutParams4.gravity = fd5Var.u4 ? 85 : 81;
                layoutParams4.width = pl.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M2;
            if (fd5.r5) {
                layoutParams5.gravity = fd5Var.u4 ? 85 : 81;
                layoutParams5.width = pl.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        } else {
            view3.setVisibility(8);
            view2.setVisibility(8);
        }
        if (fd5.q5) {
            wa5Var.setPadding(0, pl.M(9.0f), 0, pl.M(9.0f));
        } else {
            wa5Var.setPadding(pl.M(9.0f), 0, pl.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) fd5Var.k1.getLayoutParams();
        if (fd5.r5) {
            layoutParams6.width = pl.M(320.0f);
            layoutParams6.height = pl.M(120.0f);
            layoutParams6.gravity = fd5Var.u4 ? 85 : 81;
            layoutParams6.rightMargin = 0;
        } else if (fd5.q5) {
            layoutParams6.width = pl.M(f);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = pl.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (!fd5.q5 || fd5.r5) {
            ((FrameLayout.LayoutParams) yb5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) ta5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        } else {
            ((FrameLayout.LayoutParams) yb5Var.getLayoutParams()).rightMargin = pl.M(f);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = pl.M(f);
            ((FrameLayout.LayoutParams) ta5Var.getLayoutParams()).rightMargin = pl.M(f);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = pl.M(f);
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) wa5Var.getLayoutParams();
        if (fd5.q5) {
            if (!((w86) wa5Var.getLayoutManager()).o) {
                ((w86) wa5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = pl.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = pl.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((w86) wa5Var.getLayoutManager()).o) {
                ((w86) wa5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = pl.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = pl.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        mb5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) mb5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (kb5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) kb5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(pl.M(259.0f), (paddingTop / 5) * 3);
        if (fd5.r5) {
            e = 0;
            i3 = 0;
        } else {
            i3 = 0;
            e = x07.e(8.0f, paddingTop - max, 0);
        }
        if (nc5Var.getPaddingTop() != e || nc5Var.getPaddingBottom() != M) {
            nc5Var.setPadding(i3, e, i3, M);
        }
        if (uraVar2 != null) {
            int M5 = ((pl.M(60.0f) + (paddingTop - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) uraVar.getLayoutParams();
            layoutParams9.topMargin = M5 - pl.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) uraVar2.getLayoutParams();
            layoutParams10.topMargin = pl.M(80.0f) + M5;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) fd5Var.K1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (pl.M(20.0f) + layoutParams10.topMargin <= size - pl.M(231.0f)) {
                    uraVar.setVisibility(0);
                    uraVar2.setVisibility(0);
                    layoutParams11.topMargin = M5;
                }
            }
            uraVar.setVisibility(4);
            uraVar2.setVisibility(4);
            layoutParams11.topMargin = M5 - pl.M(20.0f);
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ((ge5) arrayList.get(i7)).g(ab5Var.b, true);
        }
        this.q0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.s0) {
            this.s0 = measuredHeight;
            fd5Var.O0(false);
        }
        fd5Var.f4.f = getMeasuredWidth();
        fd5Var.J0();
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
