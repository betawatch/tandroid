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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ee5 extends bva {
    public boolean T;
    public final RectF U;
    public int V;
    public boolean W;
    public boolean a0;
    public boolean b0;
    public final HashMap c0;
    public final /* synthetic */ xe5 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee5(xe5 xe5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.d0 = xe5Var;
        this.T = false;
        this.U = new RectF();
        this.c0 = new HashMap();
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
        mh5 mh5Var;
        float f3;
        float measuredWidth;
        float left;
        float[] fArr;
        Path path;
        mh5 mh5Var2;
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
        xe5 xe5Var = this.d0;
        View view = xe5Var.w4;
        ArrayList arrayList2 = xe5Var.N3;
        rf5 rf5Var = xe5Var.R1;
        Paint paint = xe5Var.s2;
        pc5 pc5Var = xe5Var.a4;
        xc5 xc5Var = xe5Var.o4;
        tc5 tc5Var = xe5Var.P3;
        ge5 ge5Var = xe5Var.F1;
        boolean z3 = true;
        if (xe5Var.g4 || xe5Var.r4 || Build.VERSION.SDK_INT < 31 || !canvas.isHardwareAccelerated() || am.n0) {
            f = 1.0f;
        } else {
            if (xe5Var.C4 == null) {
                xe5Var.C4 = new RenderNode("CallActivity.Blur");
                int o = uma.o();
                if (o == 1) {
                    M = am.M(12.0f);
                } else if (o != 2) {
                    M = am.M(15.0f);
                } else {
                    f4 = am.p;
                    xe5Var.D4 = f4;
                    ColorMatrix colorMatrix = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                    int o2 = uma.o();
                    float f5 = o2 == 1 ? o2 != 2 ? 3.0f : 60.0f : 4.0f;
                    RenderNode renderNode = xe5Var.C4;
                    f = 1.0f;
                    tileMode = Shader.TileMode.DECAL;
                    renderNode.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix))));
                    rf5Var.setBlurRoot(this);
                    RenderNode renderNode2 = xe5Var.C4;
                    float f6 = xe5Var.D4;
                    rf5Var.V0 = renderNode2;
                    rf5Var.W0 = f6;
                    pe6 pe6Var = xe5Var.g3;
                    pe6Var.d = this;
                    pe6Var.b = renderNode2;
                    pe6Var.c = f6;
                }
                f4 = M;
                xe5Var.D4 = f4;
                ColorMatrix colorMatrix2 = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                int o22 = uma.o();
                if (o22 == 1) {
                }
                RenderNode renderNode3 = xe5Var.C4;
                f = 1.0f;
                tileMode = Shader.TileMode.DECAL;
                renderNode3.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix2))));
                rf5Var.setBlurRoot(this);
                RenderNode renderNode22 = xe5Var.C4;
                float f62 = xe5Var.D4;
                rf5Var.V0 = renderNode22;
                rf5Var.W0 = f62;
                pe6 pe6Var2 = xe5Var.g3;
                pe6Var2.d = this;
                pe6Var2.b = renderNode22;
                pe6Var2.c = f62;
            } else {
                f = 1.0f;
            }
            int round = Math.round(getMeasuredWidth() / xe5Var.D4);
            int round2 = Math.round(getMeasuredHeight() / xe5Var.D4);
            xe5Var.g4 = true;
            xe5Var.C4.setPosition(0, 0, round, round2);
            RecordingCanvas beginRecording = xe5Var.C4.beginRecording();
            float f7 = f / xe5Var.D4;
            beginRecording.scale(f7, f7);
            dispatchDraw(beginRecording);
            xe5Var.C4.endRecording();
            xe5Var.g4 = false;
        }
        for (int i = 0; i < ge5Var.getChildCount(); i++) {
            View childAt = ge5Var.getChildAt(i);
            if (childAt instanceof mh5) {
                ((mh5) childAt).setDrawAvatar(true);
            }
            if (!(childAt instanceof ef5)) {
                if (childAt.getMeasuredWidth() != ge5Var.getMeasuredWidth()) {
                    childAt.setTranslationX((ge5Var.getMeasuredWidth() - childAt.getMeasuredWidth()) >> 1);
                } else {
                    childAt.setTranslationX(0.0f);
                }
            }
        }
        if (tc5Var.r == null) {
            z = true;
            for (int i2 = 0; i2 < pc5Var.getChildCount(); i2++) {
                ((cf5) pc5Var.getChildAt(i2)).setProgressToFullscreen(1.0f);
            }
        } else if (pc5Var.getVisibility() == 0) {
            HashMap hashMap2 = this.c0;
            hashMap2.clear();
            int i3 = 0;
            while (i3 < ge5Var.getChildCount()) {
                View childAt2 = ge5Var.getChildAt(i3);
                if (childAt2.isAttachedToWindow()) {
                    if (childAt2 instanceof ef5) {
                        ge5Var.getClass();
                        if (RecyclerView.S(childAt2) >= 0) {
                            ef5 ef5Var = (ef5) childAt2;
                            z2 = z3;
                            if (ef5Var.getRenderer() != tc5Var.E) {
                                hashMap2.put(ef5Var.getParticipant(), childAt2);
                            }
                        }
                    }
                    z2 = z3;
                    if (childAt2 instanceof mh5) {
                        ge5Var.getClass();
                        if (RecyclerView.S(childAt2) >= 0) {
                            mh5 mh5Var3 = (mh5) childAt2;
                            hashMap2.put(mh5Var3.getParticipant(), mh5Var3);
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
            while (i4 < pc5Var.getChildCount()) {
                cf5 cf5Var = (cf5) pc5Var.getChildAt(i4);
                View view2 = (View) hashMap2.get(cf5Var.getVideoParticipant());
                if (view2 == null) {
                    view2 = (View) hashMap2.get(cf5Var.getParticipant());
                }
                float f8 = tc5Var.c;
                if (!xe5Var.z4.k()) {
                    cf5Var.setAlpha(f);
                }
                if (view2 != null) {
                    if (view2 instanceof ef5) {
                        ef5 ef5Var2 = (ef5) view2;
                        x = (ge5Var.getX() + ef5Var2.getLeft()) - tc5Var.getLeft();
                        y = (ge5Var.getY() + ef5Var2.getTop()) - tc5Var.getTop();
                        x2 = pc5Var.getX() + cf5Var.getLeft();
                        y2 = pc5Var.getY() + cf5Var.getTop();
                        hashMap = hashMap2;
                    } else {
                        x = ((ge5Var.getX() + r6.getLeft()) - tc5Var.getLeft()) + r6.getAvatarImageView().getLeft() + (r6.getAvatarImageView().getMeasuredWidth() >> 1);
                        y = ((ge5Var.getY() + r6.getTop()) - tc5Var.getTop()) + r6.getAvatarImageView().getTop() + (r6.getAvatarImageView().getMeasuredHeight() >> 1);
                        x2 = pc5Var.getX() + cf5Var.getLeft() + (cf5Var.getMeasuredWidth() >> 1);
                        hashMap = hashMap2;
                        y2 = pc5Var.getY() + cf5Var.getTop() + (cf5Var.getMeasuredHeight() >> 1);
                        ((mh5) view2).setDrawAvatar(false);
                    }
                    float f9 = 1.0f - f8;
                    cf5Var.setTranslationX((x - x2) * f9);
                    cf5Var.setTranslationY((y - y2) * f9);
                    cf5Var.setScaleX(1.0f);
                    cf5Var.setScaleY(1.0f);
                    cf5Var.setProgressToFullscreen(f8);
                } else {
                    hashMap = hashMap2;
                    cf5Var.setScaleX(1.0f);
                    cf5Var.setScaleY(1.0f);
                    cf5Var.setTranslationX(0.0f);
                    cf5Var.setTranslationY(0.0f);
                    cf5Var.setProgressToFullscreen(1.0f);
                    if (cf5Var.getRenderer() == null) {
                        cf5Var.setAlpha(f8);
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
            yf5 yf5Var = (yf5) arrayList2.get(i5);
            ye9 ye9Var = xe5Var.b4;
            uf5 uf5Var = yf5Var.a;
            if (!yf5Var.h && !yf5Var.f && !yf5Var.P) {
                yf5Var.y0 = false;
                float f10 = tc5Var.c;
                if (yf5Var.r || yf5Var.b) {
                    arrayList = arrayList2;
                    ef5 ef5Var3 = yf5Var.c;
                    if (ef5Var3 == null && yf5Var.e == null) {
                        yf5Var.setTranslationX(0.0f);
                        yf5Var.setTranslationY(0.0f);
                    } else {
                        ef5 ef5Var4 = yf5Var.e;
                        if (ef5Var4 != null) {
                            ef5Var3 = ef5Var4;
                        } else {
                            ye9Var = ge5Var;
                        }
                        float x3 = ((ye9Var.getX() + ef5Var3.getX()) - yf5Var.getLeft()) - tc5Var.getLeft();
                        float y3 = ((ye9Var.getY() + (ef5Var3.getY() + am.M(2.0f))) - yf5Var.getTop()) - tc5Var.getTop();
                        float f11 = 1.0f - f10;
                        float f12 = f10 * 0.0f;
                        yf5Var.setTranslationX((x3 * f11) + f12);
                        yf5Var.setTranslationY((y3 * f11) + f12);
                    }
                    uf5Var.setRoundCorners(am.M(8.0f));
                    cf5 cf5Var2 = yf5Var.d;
                    if (cf5Var2 != null) {
                        cf5Var2.setAlpha(f10);
                    }
                    if (!yf5Var.b && yf5Var.c == null && yf5Var.e == null) {
                        yf5Var.setAlpha(f10);
                    } else if (!yf5Var.F) {
                        yf5Var.setAlpha(1.0f);
                    }
                } else {
                    cf5 cf5Var3 = yf5Var.d;
                    if (cf5Var3 != null) {
                        pc5Var.getClass();
                        if (RecyclerView.S(cf5Var3) == -1 ? z : false) {
                            yf5Var.setAlpha(yf5Var.d.getAlpha());
                        } else if (yf5Var.c == null) {
                            if (yf5Var.w && !yf5Var.F) {
                                yf5Var.setAlpha(f10);
                            }
                            yf5Var.d.setAlpha(f10);
                            f10 = 1.0f;
                        } else {
                            yf5Var.d.setAlpha(1.0f);
                            if (yf5Var.w && !yf5Var.F) {
                                yf5Var.setAlpha(1.0f);
                            }
                        }
                        yf5Var.setTranslationX((pc5Var.getX() + yf5Var.d.getX()) - yf5Var.getLeft());
                        float f13 = 1.0f - f10;
                        yf5Var.setTranslationY((pc5Var.getY() + (yf5Var.d.getY() + (am.M(2.0f) * f13))) - yf5Var.getTop());
                        uf5Var.setRoundCorners((am.M(8.0f) * f13) + (am.M(13.0f) * f10));
                    } else {
                        ef5 ef5Var5 = yf5Var.c;
                        if (ef5Var5 != null || yf5Var.e != null) {
                            ef5 ef5Var6 = yf5Var.e;
                            if (ef5Var6 == null) {
                                ye9Var = ge5Var;
                            } else if (ef5Var5 != null) {
                                arrayList = arrayList2;
                                if (!xe5.r5 || yf5Var.y.b) {
                                    ye9Var = ge5Var;
                                } else {
                                    ef5Var5 = ef5Var6;
                                }
                                yf5Var.setTranslationX(((ye9Var.getX() + ef5Var5.getX()) - yf5Var.getLeft()) - tc5Var.getLeft());
                                yf5Var.setTranslationY(((ye9Var.getY() + (ef5Var5.getY() + am.M(2.0f))) - yf5Var.getTop()) - tc5Var.getTop());
                                uf5Var.setRoundCorners(am.M(8.0f));
                                if (yf5Var.w && !yf5Var.F) {
                                    if (xe5.r5) {
                                        yf5Var.y0 = z;
                                        yf5Var.setAlpha(ef5Var5.getAlpha() * (1.0f - f10));
                                    } else if (yf5Var.c != null && yf5Var.e == null) {
                                        yf5Var.setAlpha(ef5Var5.getAlpha() * f10);
                                    }
                                }
                            } else {
                                ef5Var5 = ef5Var6;
                            }
                            arrayList = arrayList2;
                            yf5Var.setTranslationX(((ye9Var.getX() + ef5Var5.getX()) - yf5Var.getLeft()) - tc5Var.getLeft());
                            yf5Var.setTranslationY(((ye9Var.getY() + (ef5Var5.getY() + am.M(2.0f))) - yf5Var.getTop()) - tc5Var.getTop());
                            uf5Var.setRoundCorners(am.M(8.0f));
                            if (yf5Var.w) {
                                if (xe5.r5) {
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
        boolean z4 = xe5.r5;
        View view3 = xe5Var.v4;
        if (z4) {
            f2 = 1.0f;
            view3.setAlpha(1.0f);
            view.setAlpha(1.0f);
        } else {
            f2 = 1.0f;
            view3.setAlpha(1.0f - tc5Var.c);
            view.setAlpha(1.0f - tc5Var.c);
        }
        if (tc5Var.M0) {
            ge5Var.setAlpha(f2 - tc5Var.c);
        } else {
            ge5Var.setAlpha(f2);
        }
        super.dispatchDraw(canvas);
        if (xe5Var.r4) {
            return;
        }
        boolean z5 = xe5Var.U3;
        mh5 mh5Var4 = xe5Var.I4;
        RectF rectF = this.U;
        if (!z5) {
            if (mh5Var4 != null) {
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), xe5Var.H4);
                float y4 = ge5Var.getY();
                ge5Var.getY();
                ge5Var.getMeasuredHeight();
                if (!xe5Var.M4) {
                    if (xe5Var.L4 == null) {
                        yf5 yf5Var2 = xe5Var.K4;
                        if (yf5Var2 == null || !yf5Var2.w) {
                            return;
                        }
                        canvas.save();
                        canvas.translate(tc5Var.getX() + xe5Var.K4.getX(), tc5Var.getY() + xe5Var.K4.getY());
                        xe5Var.K4.draw(canvas);
                        canvas.restore();
                        return;
                    }
                    canvas.save();
                    canvas.translate(tc5Var.getX() + pc5Var.getX() + xe5Var.L4.getX(), tc5Var.getY() + pc5Var.getY() + xe5Var.L4.getY());
                    if (xe5Var.L4.getRenderer() == null || !xe5Var.L4.getRenderer().w || xe5Var.L4.getRenderer().b) {
                        xe5Var.L4.draw(canvas);
                    } else {
                        xe5Var.L4.getRenderer().draw(canvas);
                    }
                    xe5Var.L4.c(canvas);
                    canvas.restore();
                    return;
                }
                int childCount = ge5Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt3 = ge5Var.getChildAt(i6);
                    if (childAt3 == xe5Var.I4) {
                        float max = Math.max(ge5Var.getLeft(), childAt3.getX() + ge5Var.getLeft());
                        float max2 = Math.max(y4, childAt3.getY() + ge5Var.getY());
                        float min = Math.min(ge5Var.getRight(), childAt3.getX() + ge5Var.getLeft() + childAt3.getMeasuredWidth());
                        float min2 = Math.min(ge5Var.getY() + ge5Var.getMeasuredHeight(), childAt3.getY() + ge5Var.getY() + xe5Var.I4.getClipHeight());
                        if (max2 < min2) {
                            if (childAt3.getAlpha() != 1.0f) {
                                canvas2 = canvas;
                                canvas2.saveLayerAlpha(max, max2, min, min2, (int) (childAt3.getAlpha() * 255.0f), 31);
                            } else {
                                canvas2 = canvas;
                                canvas2.save();
                            }
                            canvas2.clipRect(max, max2, min, getMeasuredHeight());
                            canvas2.translate(childAt3.getX() + ge5Var.getLeft(), childAt3.getY() + ge5Var.getY());
                            float alpha = xe5Var.H4.getAlpha() / 100.0f;
                            rectF.set(0.0f, 0.0f, childAt3.getMeasuredWidth(), (int) (((xe5Var.I4.getClipHeight() - xe5Var.I4.getMeasuredHeight()) * (1.0f - r63.g.getInterpolation(1.0f - alpha))) + xe5Var.I4.getMeasuredHeight()));
                            mh5 mh5Var5 = xe5Var.I4;
                            paint.getColor();
                            kua[] kuaVarArr = mh5Var5.d;
                            if (TextUtils.isEmpty(kuaVarArr[4].getText())) {
                                alpha = 0.0f;
                            }
                            kuaVarArr[4].setFullAlpha(alpha);
                            kuaVarArr[4].h(0, 0);
                            mh5Var5.invalidate();
                            canvas2.drawRoundRect(rectF, am.M(13.0f), am.M(13.0f), paint);
                            childAt3.draw(canvas2);
                            canvas2.restore();
                        }
                    }
                }
                return;
            }
            return;
        }
        if (mh5Var4 != null) {
            if (xe5Var.V3) {
                canvas3 = canvas;
            } else {
                canvas3 = canvas;
                canvas3.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), xe5Var.H4);
            }
            float y5 = ge5Var.getY();
            float[] fArr2 = new float[8];
            Path path2 = new Path();
            int childCount2 = ge5Var.getChildCount();
            float y6 = ge5Var.getY() + ge5Var.getMeasuredHeight();
            if (xe5Var.M4) {
                int i7 = 0;
                while (true) {
                    if (i7 >= childCount2) {
                        mh5Var = null;
                        break;
                    }
                    View childAt4 = ge5Var.getChildAt(i7);
                    mh5Var = xe5Var.I4;
                    if (childAt4 == mh5Var) {
                        break;
                    } else {
                        i7++;
                    }
                }
            } else {
                mh5Var = xe5Var.I4;
            }
            if (mh5Var != null && y5 < y6) {
                canvas3.save();
                if (xe5Var.L4 == null) {
                    f3 = 255.0f;
                    canvas3.clipRect(0.0f, (1.0f - xe5Var.S3) * y5, getMeasuredWidth(), (getMeasuredHeight() * xe5Var.S3) + ((1.0f - xe5Var.S3) * y6));
                } else {
                    f3 = 255.0f;
                }
                if (xe5Var.M4) {
                    measuredWidth = ((xc5Var.getMeasuredWidth() + xc5Var.getTop()) * xe5Var.S3) + ((1.0f - xe5Var.S3) * (mh5Var.getY() + ge5Var.getY()));
                    left = (xc5Var.getLeft() * xe5Var.S3) + ((1.0f - xe5Var.S3) * (mh5Var.getX() + ge5Var.getLeft()));
                } else {
                    measuredWidth = xc5Var.getMeasuredWidth() + xc5Var.getTop();
                    left = xc5Var.getLeft();
                }
                float f14 = measuredWidth;
                canvas3.translate(left, f14);
                if (xe5Var.M4) {
                    fArr = fArr2;
                    path = path2;
                    mh5Var2 = mh5Var;
                    canvas3.save();
                } else {
                    fArr = fArr2;
                    mh5Var2 = mh5Var;
                    path = path2;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, mh5Var.getMeasuredWidth(), mh5Var.getClipHeight(), (int) (xe5Var.S3 * f3), 31);
                }
                float clipHeight = (int) (((mh5Var2.getClipHeight() - mh5Var2.getMeasuredHeight()) * (1.0f - r63.g.getInterpolation(1.0f - xe5Var.S3))) + mh5Var2.getMeasuredHeight());
                rectF.set(0.0f, 0.0f, mh5Var2.getMeasuredWidth(), clipHeight);
                mh5 mh5Var6 = mh5Var2;
                mh5Var6.setProgressToAvatarPreview(xe5Var.M4 ? xe5Var.S3 : 1.0f);
                for (int i8 = 0; i8 < 4; i8++) {
                    fArr[i8] = (1.0f - xe5Var.S3) * am.M(13.0f);
                    fArr[i8 + 4] = am.M(13.0f);
                }
                path.reset();
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                path.close();
                canvas3.drawPath(path, paint);
                mh5Var6.draw(canvas3);
                canvas3.restore();
                canvas3.restore();
                if (xe5Var.T3 != null) {
                    float f15 = f14 + clipHeight;
                    float measuredWidth2 = (getMeasuredWidth() - xe5Var.T3.getMeasuredWidth()) - am.M(14.0f);
                    if (xe5Var.S3 != 1.0f) {
                        canvas3.saveLayerAlpha(measuredWidth2, f15, xe5Var.T3.getMeasuredWidth() + measuredWidth2, xe5Var.T3.getMeasuredHeight() + f15, (int) (xe5Var.S3 * f3), 31);
                    } else {
                        canvas3.save();
                    }
                    xe5Var.T3.setTranslationX(measuredWidth2 - r4.getLeft());
                    xe5Var.T3.setTranslationY(f15 - r4.getTop());
                    float f16 = (xe5Var.S3 * 0.2f) + 0.8f;
                    canvas3.scale(f16, f16, (xe5Var.T3.getMeasuredWidth() / 2.0f) + measuredWidth2, f15);
                    canvas3.translate(measuredWidth2, f15);
                    xe5Var.T3.draw(canvas3);
                    canvas3.restore();
                }
            }
            if (xe5Var.R3.n) {
                return;
            }
            canvas3.save();
            if (xe5Var.M4 && xe5Var.L4 == null) {
                canvas3.clipRect(0.0f, (1.0f - xe5Var.S3) * y5, getMeasuredWidth(), (getMeasuredHeight() * xe5Var.S3) + ((1.0f - xe5Var.S3) * y6));
            }
            canvas3.scale(xc5Var.getScaleX(), xc5Var.getScaleY(), xc5Var.getX(), xc5Var.getY());
            canvas3.translate(xc5Var.getX(), xc5Var.getY());
            xc5Var.draw(canvas3);
            canvas3.restore();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        xe5 xe5Var = this.d0;
        gc5 gc5Var = xe5Var.k1;
        pc5 pc5Var = xe5Var.a4;
        ge5 ge5Var = xe5Var.F1;
        tc5 tc5Var = xe5Var.P3;
        if (xe5Var.g4) {
            if (view == ge5Var) {
                int childCount = ge5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = ge5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == tc5Var || view == gc5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (xe5.r5 || tc5Var.c != 1.0f || (view != xe5Var.D1 && view != xe5Var.V1 && view != xe5Var.C1 && view != xe5Var.T2 && view != xe5Var.q3)) {
            if (xe5Var.r4 && view == tc5Var) {
                canvas.save();
                canvas.translate(pc5Var.getX() + tc5Var.getX(), pc5Var.getY() + tc5Var.getY());
                pc5Var.draw(canvas);
                canvas.restore();
                return true;
            }
            if (view != xe5Var.o4 && view != xe5Var.T3 && view != xe5Var.I4 && (!xe5Var.Z3 || !xe5Var.V3 || (view != ge5Var && view != gc5Var && view != xe5Var.R1 && view != xe5Var.g3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override // bva, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d0.O1.I();
    }

    @Override // bva, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d0.O1.K();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int M = am.M(74.0f);
        xe5 xe5Var = this.d0;
        ImageReceiver imageReceiver = xe5Var.O1;
        Drawable drawable = xe5Var.U1;
        tc5 tc5Var = xe5Var.P3;
        float f2 = xe5Var.o2 - M;
        int M2 = am.M(15.0f) + getMeasuredHeight();
        int i = xe5Var.r0;
        int i2 = M2 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - xe5Var.r0) / ((M - xe5Var.r0) - am.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - r2) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        xe5Var.J1();
        if (tc5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                jwb.s0.setColor(xe5Var.K3);
                float f3 = xe5Var.s0;
                float f4 = xe5Var.r0 + paddingTop;
                float measuredWidth = getMeasuredWidth() - xe5Var.s0;
                float M3 = xe5Var.r0 + paddingTop + am.M(24.0f);
                RectF rectF = this.U;
                rectF.set(f3, f4, measuredWidth, M3);
                canvas.drawRoundRect(rectF, am.M(12.0f) * f, am.M(12.0f) * f, jwb.s0);
            }
            jwb.s0.setColor(Color.argb((int) (xe5Var.D1.getAlpha() * 255.0f), (int) (Color.red(xe5Var.K3) * 0.8f), (int) (Color.green(xe5Var.K3) * 0.8f), (int) (Color.blue(xe5Var.K3) * 0.8f)));
            canvas.drawRect(xe5Var.s0, 0.0f, getMeasuredWidth() - xe5Var.s0, (int) (xe5Var.f0 * 1.0f), jwb.s0);
            pd5 pd5Var = xe5Var.p2;
            if (pd5Var != null) {
                jwb.s0.setColor(pd5Var.getBackgroundColor());
                canvas.drawRect(xe5Var.s0, 0.0f, getMeasuredWidth() - xe5Var.s0, (int) (xe5Var.f0 * 1.0f), jwb.s0);
            }
        }
        if (tc5Var.c != 0.0f) {
            jwb.s0.setColor(vo2.o(jwb.x0(null, jwb.Vg, false), (int) (tc5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), jwb.s0);
        }
        imageReceiver.i0((getMeasuredWidth() / 2.0f) - am.M(30.0f), (getMeasuredHeight() / 2.0f) - am.M(30.0f), am.M(60.0f), am.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        xe5 xe5Var = this.d0;
        xc5 xc5Var = xe5Var.o4;
        if (xe5Var.I4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = xe5Var.T3.getX();
            float y2 = xe5Var.T3.getY();
            float x3 = xe5Var.T3.getX() + xe5Var.T3.getMeasuredWidth();
            float y3 = xe5Var.T3.getY() + xe5Var.T3.getMeasuredHeight();
            RectF rectF = this.U;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(xc5Var.getX(), xc5Var.getY(), xc5Var.getX() + xc5Var.getMeasuredWidth(), xc5Var.getY() + xc5Var.getMeasuredWidth() + xe5Var.I4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                xe5Var.O0(true);
                return true;
            }
        }
        if (motionEvent.getAction() != 0 || xe5Var.o2 == 0.0f || motionEvent.getY() >= xe5Var.o2 - am.M(37.0f) || xe5Var.D1.getAlpha() != 0.0f || xe5Var.U3 || xe5Var.p2 != null || xe5Var.P3.b) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        xe5Var.dismiss();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        xe5 xe5Var = this.d0;
        if (xe5Var.I4 == null || i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        xe5Var.O0(true);
        return true;
    }

    @Override // bva, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        xe5 xe5Var = this.d0;
        View view = xe5Var.w4;
        View view2 = xe5Var.v4;
        gc5 gc5Var = xe5Var.k1;
        tc5 tc5Var = xe5Var.P3;
        ge5 ge5Var = xe5Var.F1;
        if (xe5.r5 && this.a0 != xe5Var.u4 && this.b0) {
            f = ge5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.a0 = xe5Var.u4;
        tc5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        tc5Var.s = false;
        xe5Var.A1();
        this.b0 = true;
        if (!z2 || ge5Var.getLeft() == f) {
            return;
        }
        float left = f - ge5Var.getLeft();
        ge5Var.setTranslationX(left);
        gc5Var.setTranslationX(left);
        view2.setTranslationX(left);
        view.setTranslationX(left);
        ViewPropertyAnimator duration = ge5Var.animate().translationX(0.0f).setDuration(350L);
        r63 r63Var = r63.f;
        duration.setInterpolator(r63Var).start();
        view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(r63Var).start();
        view.animate().translationX(0.0f).setDuration(350L).setInterpolator(r63Var).start();
        gc5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(r63Var).start();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int M;
        int i3;
        int e;
        xe5 xe5Var = this.d0;
        fd5 fd5Var = xe5Var.v1;
        mc5 mc5Var = xe5Var.C1;
        LinearLayout linearLayout = xe5Var.q3;
        rd5 rd5Var = xe5Var.D1;
        fh5 fh5Var = xe5Var.c4;
        df5 df5Var = xe5Var.d4;
        ch4 ch4Var = xe5Var.N1;
        suc sucVar = xe5Var.r1;
        kua kuaVar = xe5Var.J1;
        View view = xe5Var.V1;
        View view2 = xe5Var.w4;
        View view3 = xe5Var.v4;
        ArrayList arrayList = xe5Var.N3;
        kua kuaVar2 = xe5Var.L1;
        dd5 dd5Var = xe5Var.w1;
        ArrayList arrayList2 = xe5Var.O3;
        ye9 ye9Var = xe5Var.b4;
        tc5 tc5Var = xe5Var.P3;
        ge5 ge5Var = xe5Var.F1;
        pc5 pc5Var = xe5Var.a4;
        int size = View.MeasureSpec.getSize(i2);
        this.T = true;
        boolean z2 = View.MeasureSpec.getSize(i) > size && !am.R1();
        LaunchActivity launchActivity = xe5Var.X1;
        if (launchActivity != null && am.I1(launchActivity)) {
            z2 = xe5.q5;
        }
        View.MeasureSpec.getSize(i);
        tc5Var.getClass();
        boolean z3 = am.R1() && View.MeasureSpec.getSize(i) > size && !xe5Var.d1();
        if (xe5.q5 != z2) {
            xe5.q5 = z2;
            if (sucVar.getMeasuredWidth() == 0) {
                int i4 = sucVar.getLayoutParams().width;
            }
            xe5Var.V = false;
            ch4Var.x1(xe5.q5 ? 6 : 2);
            ge5Var.c0();
            pc5Var.c0();
            this.W = true;
            TextView textView = xe5Var.H1;
            if (textView != null) {
                textView.setVisibility(!xe5.q5 ? 0 : 8);
            }
        }
        if (xe5.r5 != z3) {
            xe5.r5 = z3;
            ye9Var.setVisibility(z3 ? 0 : 8);
            ge5Var.c0();
            pc5Var.c0();
            z = true;
            this.W = true;
        } else {
            z = true;
        }
        if (this.W) {
            xe5Var.y0(z);
            xe5Var.E1.f();
            df5Var.G(ye9Var, false);
            if (xe5.r5) {
                fh5Var.I(ye9Var, false);
            }
            ye9Var.setVisibility(xe5.r5 ? 0 : 8);
            fh5Var.H(ye9Var, xe5.r5 && !tc5Var.b, true);
            boolean z4 = xe5.r5;
            xe5Var.B4 = !z4 || tc5Var.b;
            boolean z5 = !z4 && tc5Var.b;
            df5Var.F(pc5Var, z5);
            pc5Var.setVisibility(z5 ? 0 : 8);
            ge5Var.setVisibility((xe5.r5 || !tc5Var.b) ? 0 : 8);
            ch4Var.x1(xe5.q5 ? 6 : 2);
            xe5Var.G1(false, false);
            ge5Var.c0();
            pc5Var.c0();
            am.Y3(ge5Var);
            this.W = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            tc5Var.setIsTablet(xe5.r5);
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ((yf5) arrayList2.get(i5)).j(true);
            }
        }
        int paddingTop = (size - getPaddingTop()) - (xe5Var.d1() ? am.M(72.0f) : am.M(245.0f));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tc5Var.getLayoutParams();
        if (xe5.r5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) xe5Var.Y1[i6].getLayoutParams();
            if (xe5.r5) {
                layoutParams2.rightMargin = am.M(328.0f);
            } else {
                layoutParams2.rightMargin = am.M(8.0f);
            }
        }
        if (ye9Var != null) {
            ((FrameLayout.LayoutParams) ye9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (dd5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) dd5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        int M2 = am.M(xe5Var.d1() ? 40.0f : 90.0f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ge5Var.getLayoutParams();
        if (xe5.r5) {
            layoutParams3.gravity = xe5Var.u4 ? 5 : 1;
            layoutParams3.width = am.M(320.0f);
            int M3 = am.M(4.0f);
            layoutParams3.leftMargin = M3;
            layoutParams3.rightMargin = M3;
            layoutParams3.bottomMargin = M2;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            M = am.M(60.0f);
            f = 90.0f;
        } else {
            f = 90.0f;
            if (xe5.q5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = am.M(14.0f);
                layoutParams3.rightMargin = am.M(90.0f);
                layoutParams3.leftMargin = am.M(14.0f);
                M = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                M = am.M(60.0f);
                layoutParams3.bottomMargin = M2;
                layoutParams3.topMargin = am.M(14.0f) + a.getCurrentActionBarHeight();
                int M4 = am.M(14.0f);
                layoutParams3.leftMargin = M4;
                layoutParams3.rightMargin = M4;
            }
        }
        if (!xe5.q5 || xe5.r5) {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M2;
            if (xe5.r5) {
                layoutParams4.gravity = xe5Var.u4 ? 85 : 81;
                layoutParams4.width = am.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M2;
            if (xe5.r5) {
                layoutParams5.gravity = xe5Var.u4 ? 85 : 81;
                layoutParams5.width = am.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        } else {
            view3.setVisibility(8);
            view2.setVisibility(8);
        }
        if (xe5.q5) {
            pc5Var.setPadding(0, am.M(9.0f), 0, am.M(9.0f));
        } else {
            pc5Var.setPadding(am.M(9.0f), 0, am.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) xe5Var.k1.getLayoutParams();
        if (xe5.r5) {
            layoutParams6.width = am.M(320.0f);
            layoutParams6.height = am.M(120.0f);
            layoutParams6.gravity = xe5Var.u4 ? 85 : 81;
            layoutParams6.rightMargin = 0;
        } else if (xe5.q5) {
            layoutParams6.width = am.M(f);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = am.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (!xe5.q5 || xe5.r5) {
            ((FrameLayout.LayoutParams) rd5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) mc5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        } else {
            ((FrameLayout.LayoutParams) rd5Var.getLayoutParams()).rightMargin = am.M(f);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = am.M(f);
            ((FrameLayout.LayoutParams) mc5Var.getLayoutParams()).rightMargin = am.M(f);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = am.M(f);
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) pc5Var.getLayoutParams();
        if (xe5.q5) {
            if (!((pa6) pc5Var.getLayoutManager()).o) {
                ((pa6) pc5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = am.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = am.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((pa6) pc5Var.getLayoutManager()).o) {
                ((pa6) pc5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = am.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = am.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        fd5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) fd5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (dd5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) dd5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(am.M(259.0f), (paddingTop / 5) * 3);
        if (xe5.r5) {
            e = 0;
            i3 = 0;
        } else {
            i3 = 0;
            e = xz6.e(8.0f, paddingTop - max, 0);
        }
        if (ge5Var.getPaddingTop() != e || ge5Var.getPaddingBottom() != M) {
            ge5Var.setPadding(i3, e, i3, M);
        }
        if (kuaVar2 != null) {
            int M5 = ((am.M(60.0f) + (paddingTop - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) kuaVar.getLayoutParams();
            layoutParams9.topMargin = M5 - am.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) kuaVar2.getLayoutParams();
            layoutParams10.topMargin = am.M(80.0f) + M5;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) xe5Var.K1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (am.M(20.0f) + layoutParams10.topMargin <= size - am.M(231.0f)) {
                    kuaVar.setVisibility(0);
                    kuaVar2.setVisibility(0);
                    layoutParams11.topMargin = M5;
                }
            }
            kuaVar.setVisibility(4);
            kuaVar2.setVisibility(4);
            layoutParams11.topMargin = M5 - am.M(20.0f);
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ((yf5) arrayList.get(i7)).g(tc5Var.b, true);
        }
        this.T = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.V) {
            this.V = measuredHeight;
            xe5Var.O0(false);
        }
        xe5Var.f4.f = getMeasuredWidth();
        xe5Var.J0();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.d0.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.T) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d0.J1();
    }
}
