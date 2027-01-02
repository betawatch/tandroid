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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class eb5 extends gla {
    public boolean a0;
    public final RectF b0;
    public int c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public final HashMap g0;
    public final /* synthetic */ vb5 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb5(vb5 vb5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.h0 = vb5Var;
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
        zd5 zd5Var;
        float f3;
        float measuredWidth;
        float left;
        float[] fArr;
        Path path;
        zd5 zd5Var2;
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
        vb5 vb5Var = this.h0;
        View view = vb5Var.z4;
        ArrayList arrayList2 = vb5Var.Q3;
        oc5 oc5Var = vb5Var.U1;
        Paint paint = vb5Var.v2;
        pv pvVar = vb5Var.d4;
        la5 la5Var = vb5Var.r4;
        ha5 ha5Var = vb5Var.S3;
        mx mxVar = vb5Var.I1;
        boolean z3 = true;
        if (vb5Var.j4 || vb5Var.u4 || Build.VERSION.SDK_INT < 31 || !canvas.isHardwareAccelerated() || pm.n0) {
            f = 1.0f;
        } else {
            if (vb5Var.F4 == null) {
                vb5Var.F4 = new RenderNode("CallActivity.Blur");
                int o = yda.o();
                if (o == 1) {
                    M = pm.M(12.0f);
                } else if (o != 2) {
                    M = pm.M(15.0f);
                } else {
                    f4 = pm.p;
                    vb5Var.G4 = f4;
                    ColorMatrix colorMatrix = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                    int o2 = yda.o();
                    float f5 = o2 == 1 ? o2 != 2 ? 3.0f : 60.0f : 4.0f;
                    RenderNode renderNode = vb5Var.F4;
                    f = 1.0f;
                    tileMode = Shader.TileMode.DECAL;
                    renderNode.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix))));
                    oc5Var.setBlurRoot(this);
                    RenderNode renderNode2 = vb5Var.F4;
                    float f6 = vb5Var.G4;
                    oc5Var.Y0 = renderNode2;
                    oc5Var.Z0 = f6;
                    fa6 fa6Var = vb5Var.j3;
                    fa6Var.d = this;
                    fa6Var.b = renderNode2;
                    fa6Var.c = f6;
                }
                f4 = M;
                vb5Var.G4 = f4;
                ColorMatrix colorMatrix2 = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                int o22 = yda.o();
                if (o22 == 1) {
                }
                RenderNode renderNode3 = vb5Var.F4;
                f = 1.0f;
                tileMode = Shader.TileMode.DECAL;
                renderNode3.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix2))));
                oc5Var.setBlurRoot(this);
                RenderNode renderNode22 = vb5Var.F4;
                float f62 = vb5Var.G4;
                oc5Var.Y0 = renderNode22;
                oc5Var.Z0 = f62;
                fa6 fa6Var2 = vb5Var.j3;
                fa6Var2.d = this;
                fa6Var2.b = renderNode22;
                fa6Var2.c = f62;
            } else {
                f = 1.0f;
            }
            int round = Math.round(getMeasuredWidth() / vb5Var.G4);
            int round2 = Math.round(getMeasuredHeight() / vb5Var.G4);
            vb5Var.j4 = true;
            vb5Var.F4.setPosition(0, 0, round, round2);
            RecordingCanvas beginRecording = vb5Var.F4.beginRecording();
            float f7 = f / vb5Var.G4;
            beginRecording.scale(f7, f7);
            dispatchDraw(beginRecording);
            vb5Var.F4.endRecording();
            vb5Var.j4 = false;
        }
        for (int i = 0; i < mxVar.getChildCount(); i++) {
            View childAt = mxVar.getChildAt(i);
            if (childAt instanceof zd5) {
                ((zd5) childAt).setDrawAvatar(true);
            }
            if (!(childAt instanceof bc5)) {
                if (childAt.getMeasuredWidth() != mxVar.getMeasuredWidth()) {
                    childAt.setTranslationX((mxVar.getMeasuredWidth() - childAt.getMeasuredWidth()) >> 1);
                } else {
                    childAt.setTranslationX(0.0f);
                }
            }
        }
        if (ha5Var.r == null) {
            z = true;
            for (int i2 = 0; i2 < pvVar.getChildCount(); i2++) {
                ((zb5) pvVar.getChildAt(i2)).setProgressToFullscreen(1.0f);
            }
        } else if (pvVar.getVisibility() == 0) {
            HashMap hashMap2 = this.g0;
            hashMap2.clear();
            int i3 = 0;
            while (i3 < mxVar.getChildCount()) {
                View childAt2 = mxVar.getChildAt(i3);
                if (childAt2.isAttachedToWindow()) {
                    if (childAt2 instanceof bc5) {
                        mxVar.getClass();
                        if (RecyclerView.U(childAt2) >= 0) {
                            bc5 bc5Var = (bc5) childAt2;
                            z2 = z3;
                            if (bc5Var.getRenderer() != ha5Var.H) {
                                hashMap2.put(bc5Var.getParticipant(), childAt2);
                            }
                        }
                    }
                    z2 = z3;
                    if (childAt2 instanceof zd5) {
                        mxVar.getClass();
                        if (RecyclerView.U(childAt2) >= 0) {
                            zd5 zd5Var3 = (zd5) childAt2;
                            hashMap2.put(zd5Var3.getParticipant(), zd5Var3);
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
            while (i4 < pvVar.getChildCount()) {
                zb5 zb5Var = (zb5) pvVar.getChildAt(i4);
                View view2 = (View) hashMap2.get(zb5Var.getVideoParticipant());
                if (view2 == null) {
                    view2 = (View) hashMap2.get(zb5Var.getParticipant());
                }
                float f8 = ha5Var.c;
                if (!vb5Var.C4.k()) {
                    zb5Var.setAlpha(f);
                }
                if (view2 != null) {
                    if (view2 instanceof bc5) {
                        bc5 bc5Var2 = (bc5) view2;
                        x = (mxVar.getX() + bc5Var2.getLeft()) - ha5Var.getLeft();
                        y = (mxVar.getY() + bc5Var2.getTop()) - ha5Var.getTop();
                        x2 = pvVar.getX() + zb5Var.getLeft();
                        y2 = pvVar.getY() + zb5Var.getTop();
                        hashMap = hashMap2;
                    } else {
                        x = ((mxVar.getX() + r6.getLeft()) - ha5Var.getLeft()) + r6.getAvatarImageView().getLeft() + (r6.getAvatarImageView().getMeasuredWidth() >> 1);
                        y = ((mxVar.getY() + r6.getTop()) - ha5Var.getTop()) + r6.getAvatarImageView().getTop() + (r6.getAvatarImageView().getMeasuredHeight() >> 1);
                        x2 = pvVar.getX() + zb5Var.getLeft() + (zb5Var.getMeasuredWidth() >> 1);
                        hashMap = hashMap2;
                        y2 = pvVar.getY() + zb5Var.getTop() + (zb5Var.getMeasuredHeight() >> 1);
                        ((zd5) view2).setDrawAvatar(false);
                    }
                    float f9 = 1.0f - f8;
                    zb5Var.setTranslationX((x - x2) * f9);
                    zb5Var.setTranslationY((y - y2) * f9);
                    zb5Var.setScaleX(1.0f);
                    zb5Var.setScaleY(1.0f);
                    zb5Var.setProgressToFullscreen(f8);
                } else {
                    hashMap = hashMap2;
                    zb5Var.setScaleX(1.0f);
                    zb5Var.setScaleY(1.0f);
                    zb5Var.setTranslationX(0.0f);
                    zb5Var.setTranslationY(0.0f);
                    zb5Var.setProgressToFullscreen(1.0f);
                    if (zb5Var.getRenderer() == null) {
                        zb5Var.setAlpha(f8);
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
            uc5 uc5Var = (uc5) arrayList2.get(i5);
            a89 a89Var = vb5Var.e4;
            qc5 qc5Var = uc5Var.a;
            if (!uc5Var.h && !uc5Var.f && !uc5Var.S) {
                uc5Var.B0 = false;
                float f10 = ha5Var.c;
                if (uc5Var.r || uc5Var.b) {
                    arrayList = arrayList2;
                    bc5 bc5Var3 = uc5Var.c;
                    if (bc5Var3 == null && uc5Var.e == null) {
                        uc5Var.setTranslationX(0.0f);
                        uc5Var.setTranslationY(0.0f);
                    } else {
                        bc5 bc5Var4 = uc5Var.e;
                        if (bc5Var4 != null) {
                            bc5Var3 = bc5Var4;
                        } else {
                            a89Var = mxVar;
                        }
                        float x3 = ((a89Var.getX() + bc5Var3.getX()) - uc5Var.getLeft()) - ha5Var.getLeft();
                        float y3 = ((a89Var.getY() + (bc5Var3.getY() + pm.M(2.0f))) - uc5Var.getTop()) - ha5Var.getTop();
                        float f11 = 1.0f - f10;
                        float f12 = f10 * 0.0f;
                        uc5Var.setTranslationX((x3 * f11) + f12);
                        uc5Var.setTranslationY((y3 * f11) + f12);
                    }
                    qc5Var.setRoundCorners(pm.M(8.0f));
                    zb5 zb5Var2 = uc5Var.d;
                    if (zb5Var2 != null) {
                        zb5Var2.setAlpha(f10);
                    }
                    if (!uc5Var.b && uc5Var.c == null && uc5Var.e == null) {
                        uc5Var.setAlpha(f10);
                    } else if (!uc5Var.I) {
                        uc5Var.setAlpha(1.0f);
                    }
                } else {
                    zb5 zb5Var3 = uc5Var.d;
                    if (zb5Var3 != null) {
                        pvVar.getClass();
                        if (RecyclerView.U(zb5Var3) == -1 ? z : false) {
                            uc5Var.setAlpha(uc5Var.d.getAlpha());
                        } else if (uc5Var.c == null) {
                            if (uc5Var.w && !uc5Var.I) {
                                uc5Var.setAlpha(f10);
                            }
                            uc5Var.d.setAlpha(f10);
                            f10 = 1.0f;
                        } else {
                            uc5Var.d.setAlpha(1.0f);
                            if (uc5Var.w && !uc5Var.I) {
                                uc5Var.setAlpha(1.0f);
                            }
                        }
                        uc5Var.setTranslationX((pvVar.getX() + uc5Var.d.getX()) - uc5Var.getLeft());
                        float f13 = 1.0f - f10;
                        uc5Var.setTranslationY((pvVar.getY() + (uc5Var.d.getY() + (pm.M(2.0f) * f13))) - uc5Var.getTop());
                        qc5Var.setRoundCorners((pm.M(8.0f) * f13) + (pm.M(13.0f) * f10));
                    } else {
                        bc5 bc5Var5 = uc5Var.c;
                        if (bc5Var5 != null || uc5Var.e != null) {
                            bc5 bc5Var6 = uc5Var.e;
                            if (bc5Var6 == null) {
                                a89Var = mxVar;
                            } else if (bc5Var5 != null) {
                                arrayList = arrayList2;
                                if (!vb5.u5 || uc5Var.y.b) {
                                    a89Var = mxVar;
                                } else {
                                    bc5Var5 = bc5Var6;
                                }
                                uc5Var.setTranslationX(((a89Var.getX() + bc5Var5.getX()) - uc5Var.getLeft()) - ha5Var.getLeft());
                                uc5Var.setTranslationY(((a89Var.getY() + (bc5Var5.getY() + pm.M(2.0f))) - uc5Var.getTop()) - ha5Var.getTop());
                                qc5Var.setRoundCorners(pm.M(8.0f));
                                if (uc5Var.w && !uc5Var.I) {
                                    if (vb5.u5) {
                                        uc5Var.B0 = z;
                                        uc5Var.setAlpha(bc5Var5.getAlpha() * (1.0f - f10));
                                    } else if (uc5Var.c != null && uc5Var.e == null) {
                                        uc5Var.setAlpha(bc5Var5.getAlpha() * f10);
                                    }
                                }
                            } else {
                                bc5Var5 = bc5Var6;
                            }
                            arrayList = arrayList2;
                            uc5Var.setTranslationX(((a89Var.getX() + bc5Var5.getX()) - uc5Var.getLeft()) - ha5Var.getLeft());
                            uc5Var.setTranslationY(((a89Var.getY() + (bc5Var5.getY() + pm.M(2.0f))) - uc5Var.getTop()) - ha5Var.getTop());
                            qc5Var.setRoundCorners(pm.M(8.0f));
                            if (uc5Var.w) {
                                if (vb5.u5) {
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
        boolean z4 = vb5.u5;
        View view3 = vb5Var.y4;
        if (z4) {
            f2 = 1.0f;
            view3.setAlpha(1.0f);
            view.setAlpha(1.0f);
        } else {
            f2 = 1.0f;
            view3.setAlpha(1.0f - ha5Var.c);
            view.setAlpha(1.0f - ha5Var.c);
        }
        if (ha5Var.P0) {
            mxVar.setAlpha(f2 - ha5Var.c);
        } else {
            mxVar.setAlpha(f2);
        }
        super.dispatchDraw(canvas);
        if (vb5Var.u4) {
            return;
        }
        boolean z5 = vb5Var.X3;
        zd5 zd5Var4 = vb5Var.L4;
        RectF rectF = this.b0;
        if (!z5) {
            if (zd5Var4 != null) {
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), vb5Var.K4);
                float y4 = mxVar.getY();
                mxVar.getY();
                mxVar.getMeasuredHeight();
                if (!vb5Var.P4) {
                    if (vb5Var.O4 == null) {
                        uc5 uc5Var2 = vb5Var.N4;
                        if (uc5Var2 == null || !uc5Var2.w) {
                            return;
                        }
                        canvas.save();
                        canvas.translate(ha5Var.getX() + vb5Var.N4.getX(), ha5Var.getY() + vb5Var.N4.getY());
                        vb5Var.N4.draw(canvas);
                        canvas.restore();
                        return;
                    }
                    canvas.save();
                    canvas.translate(ha5Var.getX() + pvVar.getX() + vb5Var.O4.getX(), ha5Var.getY() + pvVar.getY() + vb5Var.O4.getY());
                    if (vb5Var.O4.getRenderer() == null || !vb5Var.O4.getRenderer().w || vb5Var.O4.getRenderer().b) {
                        vb5Var.O4.draw(canvas);
                    } else {
                        vb5Var.O4.getRenderer().draw(canvas);
                    }
                    vb5Var.O4.c(canvas);
                    canvas.restore();
                    return;
                }
                int childCount = mxVar.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt3 = mxVar.getChildAt(i6);
                    if (childAt3 == vb5Var.L4) {
                        float max = Math.max(mxVar.getLeft(), childAt3.getX() + mxVar.getLeft());
                        float max2 = Math.max(y4, childAt3.getY() + mxVar.getY());
                        float min = Math.min(mxVar.getRight(), childAt3.getX() + mxVar.getLeft() + childAt3.getMeasuredWidth());
                        float min2 = Math.min(mxVar.getY() + mxVar.getMeasuredHeight(), childAt3.getY() + mxVar.getY() + vb5Var.L4.getClipHeight());
                        if (max2 < min2) {
                            if (childAt3.getAlpha() != 1.0f) {
                                canvas2 = canvas;
                                canvas2.saveLayerAlpha(max, max2, min, min2, (int) (childAt3.getAlpha() * 255.0f), 31);
                            } else {
                                canvas2 = canvas;
                                canvas2.save();
                            }
                            canvas2.clipRect(max, max2, min, getMeasuredHeight());
                            canvas2.translate(childAt3.getX() + mxVar.getLeft(), childAt3.getY() + mxVar.getY());
                            float alpha = vb5Var.K4.getAlpha() / 100.0f;
                            rectF.set(0.0f, 0.0f, childAt3.getMeasuredWidth(), (int) (((vb5Var.L4.getClipHeight() - vb5Var.L4.getMeasuredHeight()) * (1.0f - q33.g.getInterpolation(1.0f - alpha))) + vb5Var.L4.getMeasuredHeight()));
                            zd5 zd5Var5 = vb5Var.L4;
                            paint.getColor();
                            nka[] nkaVarArr = zd5Var5.d;
                            if (TextUtils.isEmpty(nkaVarArr[4].getText())) {
                                alpha = 0.0f;
                            }
                            nkaVarArr[4].setFullAlpha(alpha);
                            nkaVarArr[4].h(0, 0);
                            zd5Var5.invalidate();
                            canvas2.drawRoundRect(rectF, pm.M(13.0f), pm.M(13.0f), paint);
                            childAt3.draw(canvas2);
                            canvas2.restore();
                        }
                    }
                }
                return;
            }
            return;
        }
        if (zd5Var4 != null) {
            if (vb5Var.Y3) {
                canvas3 = canvas;
            } else {
                canvas3 = canvas;
                canvas3.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), vb5Var.K4);
            }
            float y5 = mxVar.getY();
            float[] fArr2 = new float[8];
            Path path2 = new Path();
            int childCount2 = mxVar.getChildCount();
            float y6 = mxVar.getY() + mxVar.getMeasuredHeight();
            if (vb5Var.P4) {
                int i7 = 0;
                while (true) {
                    if (i7 >= childCount2) {
                        zd5Var = null;
                        break;
                    }
                    View childAt4 = mxVar.getChildAt(i7);
                    zd5Var = vb5Var.L4;
                    if (childAt4 == zd5Var) {
                        break;
                    } else {
                        i7++;
                    }
                }
            } else {
                zd5Var = vb5Var.L4;
            }
            if (zd5Var != null && y5 < y6) {
                canvas3.save();
                if (vb5Var.O4 == null) {
                    f3 = 255.0f;
                    canvas3.clipRect(0.0f, (1.0f - vb5Var.V3) * y5, getMeasuredWidth(), (getMeasuredHeight() * vb5Var.V3) + ((1.0f - vb5Var.V3) * y6));
                } else {
                    f3 = 255.0f;
                }
                if (vb5Var.P4) {
                    measuredWidth = ((la5Var.getMeasuredWidth() + la5Var.getTop()) * vb5Var.V3) + ((1.0f - vb5Var.V3) * (zd5Var.getY() + mxVar.getY()));
                    left = (la5Var.getLeft() * vb5Var.V3) + ((1.0f - vb5Var.V3) * (zd5Var.getX() + mxVar.getLeft()));
                } else {
                    measuredWidth = la5Var.getMeasuredWidth() + la5Var.getTop();
                    left = la5Var.getLeft();
                }
                float f14 = measuredWidth;
                canvas3.translate(left, f14);
                if (vb5Var.P4) {
                    fArr = fArr2;
                    path = path2;
                    zd5Var2 = zd5Var;
                    canvas3.save();
                } else {
                    fArr = fArr2;
                    zd5Var2 = zd5Var;
                    path = path2;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, zd5Var.getMeasuredWidth(), zd5Var.getClipHeight(), (int) (vb5Var.V3 * f3), 31);
                }
                float clipHeight = (int) (((zd5Var2.getClipHeight() - zd5Var2.getMeasuredHeight()) * (1.0f - q33.g.getInterpolation(1.0f - vb5Var.V3))) + zd5Var2.getMeasuredHeight());
                rectF.set(0.0f, 0.0f, zd5Var2.getMeasuredWidth(), clipHeight);
                zd5 zd5Var6 = zd5Var2;
                zd5Var6.setProgressToAvatarPreview(vb5Var.P4 ? vb5Var.V3 : 1.0f);
                for (int i8 = 0; i8 < 4; i8++) {
                    fArr[i8] = (1.0f - vb5Var.V3) * pm.M(13.0f);
                    fArr[i8 + 4] = pm.M(13.0f);
                }
                path.reset();
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                path.close();
                canvas3.drawPath(path, paint);
                zd5Var6.draw(canvas3);
                canvas3.restore();
                canvas3.restore();
                if (vb5Var.W3 != null) {
                    float f15 = f14 + clipHeight;
                    float measuredWidth2 = (getMeasuredWidth() - vb5Var.W3.getMeasuredWidth()) - pm.M(14.0f);
                    if (vb5Var.V3 != 1.0f) {
                        canvas3.saveLayerAlpha(measuredWidth2, f15, vb5Var.W3.getMeasuredWidth() + measuredWidth2, vb5Var.W3.getMeasuredHeight() + f15, (int) (vb5Var.V3 * f3), 31);
                    } else {
                        canvas3.save();
                    }
                    vb5Var.W3.setTranslationX(measuredWidth2 - r4.getLeft());
                    vb5Var.W3.setTranslationY(f15 - r4.getTop());
                    float f16 = (vb5Var.V3 * 0.2f) + 0.8f;
                    canvas3.scale(f16, f16, (vb5Var.W3.getMeasuredWidth() / 2.0f) + measuredWidth2, f15);
                    canvas3.translate(measuredWidth2, f15);
                    vb5Var.W3.draw(canvas3);
                    canvas3.restore();
                }
            }
            if (vb5Var.U3.n) {
                return;
            }
            canvas3.save();
            if (vb5Var.P4 && vb5Var.O4 == null) {
                canvas3.clipRect(0.0f, (1.0f - vb5Var.V3) * y5, getMeasuredWidth(), (getMeasuredHeight() * vb5Var.V3) + ((1.0f - vb5Var.V3) * y6));
            }
            canvas3.scale(la5Var.getScaleX(), la5Var.getScaleY(), la5Var.getX(), la5Var.getY());
            canvas3.translate(la5Var.getX(), la5Var.getY());
            la5Var.draw(canvas3);
            canvas3.restore();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        vb5 vb5Var = this.h0;
        da5 da5Var = vb5Var.n1;
        pv pvVar = vb5Var.d4;
        mx mxVar = vb5Var.I1;
        ha5 ha5Var = vb5Var.S3;
        if (vb5Var.j4) {
            if (view == mxVar) {
                int childCount = mxVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = mxVar.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == ha5Var || view == da5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (vb5.u5 || ha5Var.c != 1.0f || (view != vb5Var.G1 && view != vb5Var.Y1 && view != vb5Var.F1 && view != vb5Var.W2 && view != vb5Var.t3)) {
            if (vb5Var.u4 && view == ha5Var) {
                canvas.save();
                canvas.translate(pvVar.getX() + ha5Var.getX(), pvVar.getY() + ha5Var.getY());
                pvVar.draw(canvas);
                canvas.restore();
                return true;
            }
            if (view != vb5Var.r4 && view != vb5Var.W3 && view != vb5Var.L4 && (!vb5Var.c4 || !vb5Var.Y3 || (view != mxVar && view != da5Var && view != vb5Var.U1 && view != vb5Var.j3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override // gla, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.h0.R1.H();
    }

    @Override // gla, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h0.R1.J();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int M = pm.M(74.0f);
        vb5 vb5Var = this.h0;
        ImageReceiver imageReceiver = vb5Var.R1;
        Drawable drawable = vb5Var.X1;
        ha5 ha5Var = vb5Var.S3;
        float f2 = vb5Var.r2 - M;
        int M2 = pm.M(15.0f) + getMeasuredHeight();
        int i = vb5Var.u0;
        int i2 = M2 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - vb5Var.u0) / ((M - vb5Var.u0) - pm.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - r2) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        vb5Var.K1();
        if (ha5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                eve.q0.setColor(vb5Var.N3);
                float f3 = vb5Var.v0;
                float f4 = vb5Var.u0 + paddingTop;
                float measuredWidth = getMeasuredWidth() - vb5Var.v0;
                float M3 = vb5Var.u0 + paddingTop + pm.M(24.0f);
                RectF rectF = this.b0;
                rectF.set(f3, f4, measuredWidth, M3);
                canvas.drawRoundRect(rectF, pm.M(12.0f) * f, pm.M(12.0f) * f, eve.q0);
            }
            eve.q0.setColor(Color.argb((int) (vb5Var.G1.getAlpha() * 255.0f), (int) (Color.red(vb5Var.N3) * 0.8f), (int) (Color.green(vb5Var.N3) * 0.8f), (int) (Color.blue(vb5Var.N3) * 0.8f)));
            canvas.drawRect(vb5Var.v0, 0.0f, getMeasuredWidth() - vb5Var.v0, (int) (vb5Var.i0 * 1.0f), eve.q0);
            ua5 ua5Var = vb5Var.s2;
            if (ua5Var != null) {
                eve.q0.setColor(ua5Var.getBackgroundColor());
                canvas.drawRect(vb5Var.v0, 0.0f, getMeasuredWidth() - vb5Var.v0, (int) (vb5Var.i0 * 1.0f), eve.q0);
            }
        }
        if (ha5Var.c != 0.0f) {
            eve.q0.setColor(im2.p(eve.v0(null, eve.Pg, false), (int) (ha5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), eve.q0);
        }
        imageReceiver.g0((getMeasuredWidth() / 2.0f) - pm.M(30.0f), (getMeasuredHeight() / 2.0f) - pm.M(30.0f), pm.M(60.0f), pm.M(60.0f));
        imageReceiver.g(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        vb5 vb5Var = this.h0;
        la5 la5Var = vb5Var.r4;
        if (vb5Var.L4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = vb5Var.W3.getX();
            float y2 = vb5Var.W3.getY();
            float x3 = vb5Var.W3.getX() + vb5Var.W3.getMeasuredWidth();
            float y3 = vb5Var.W3.getY() + vb5Var.W3.getMeasuredHeight();
            RectF rectF = this.b0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(la5Var.getX(), la5Var.getY(), la5Var.getX() + la5Var.getMeasuredWidth(), la5Var.getY() + la5Var.getMeasuredWidth() + vb5Var.L4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                vb5Var.P0(true);
                return true;
            }
        }
        if (motionEvent.getAction() != 0 || vb5Var.r2 == 0.0f || motionEvent.getY() >= vb5Var.r2 - pm.M(37.0f) || vb5Var.G1.getAlpha() != 0.0f || vb5Var.X3 || vb5Var.s2 != null || vb5Var.S3.b) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        vb5Var.dismiss();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        vb5 vb5Var = this.h0;
        if (vb5Var.L4 == null || i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        vb5Var.P0(true);
        return true;
    }

    @Override // gla, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        vb5 vb5Var = this.h0;
        View view = vb5Var.z4;
        View view2 = vb5Var.y4;
        da5 da5Var = vb5Var.n1;
        ha5 ha5Var = vb5Var.S3;
        mx mxVar = vb5Var.I1;
        if (vb5.u5 && this.e0 != vb5Var.x4 && this.f0) {
            f = mxVar.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.e0 = vb5Var.x4;
        ha5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        ha5Var.s = false;
        vb5Var.B1();
        this.f0 = true;
        if (!z2 || mxVar.getLeft() == f) {
            return;
        }
        float left = f - mxVar.getLeft();
        mxVar.setTranslationX(left);
        da5Var.setTranslationX(left);
        view2.setTranslationX(left);
        view.setTranslationX(left);
        ViewPropertyAnimator duration = mxVar.animate().translationX(0.0f).setDuration(350L);
        q33 q33Var = q33.f;
        duration.setInterpolator(q33Var).start();
        view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(q33Var).start();
        view.animate().translationX(0.0f).setDuration(350L).setInterpolator(q33Var).start();
        da5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(q33Var).start();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int M;
        int i3;
        int g;
        vb5 vb5Var = this.h0;
        oa5 oa5Var = vb5Var.y1;
        m62 m62Var = vb5Var.F1;
        LinearLayout linearLayout = vb5Var.t3;
        kz0 kz0Var = vb5Var.G1;
        sd5 sd5Var = vb5Var.f4;
        ac5 ac5Var = vb5Var.g4;
        pe4 pe4Var = vb5Var.Q1;
        ivf ivfVar = vb5Var.u1;
        nka nkaVar = vb5Var.M1;
        View view = vb5Var.Y1;
        View view2 = vb5Var.z4;
        View view3 = vb5Var.y4;
        ArrayList arrayList = vb5Var.Q3;
        nka nkaVar2 = vb5Var.O1;
        na5 na5Var = vb5Var.z1;
        ArrayList arrayList2 = vb5Var.R3;
        a89 a89Var = vb5Var.e4;
        ha5 ha5Var = vb5Var.S3;
        mx mxVar = vb5Var.I1;
        pv pvVar = vb5Var.d4;
        int size = View.MeasureSpec.getSize(i2);
        this.a0 = true;
        boolean z2 = View.MeasureSpec.getSize(i) > size && !pm.S1();
        LaunchActivity launchActivity = vb5Var.a2;
        if (launchActivity != null && pm.J1(launchActivity)) {
            z2 = vb5.t5;
        }
        View.MeasureSpec.getSize(i);
        ha5Var.getClass();
        boolean z3 = pm.S1() && View.MeasureSpec.getSize(i) > size && !vb5Var.e1();
        if (vb5.t5 != z2) {
            vb5.t5 = z2;
            if (ivfVar.getMeasuredWidth() == 0) {
                int i4 = ivfVar.getLayoutParams().width;
            }
            vb5Var.Y = false;
            pe4Var.x1(vb5.t5 ? 6 : 2);
            mxVar.e0();
            pvVar.e0();
            this.d0 = true;
            TextView textView = vb5Var.K1;
            if (textView != null) {
                textView.setVisibility(!vb5.t5 ? 0 : 8);
            }
        }
        if (vb5.u5 != z3) {
            vb5.u5 = z3;
            a89Var.setVisibility(z3 ? 0 : 8);
            mxVar.e0();
            pvVar.e0();
            z = true;
            this.d0 = true;
        } else {
            z = true;
        }
        if (this.d0) {
            vb5Var.z0(z);
            vb5Var.H1.f();
            ac5Var.G(a89Var, false);
            if (vb5.u5) {
                sd5Var.I(a89Var, false);
            }
            a89Var.setVisibility(vb5.u5 ? 0 : 8);
            sd5Var.H(a89Var, vb5.u5 && !ha5Var.b, true);
            boolean z4 = vb5.u5;
            vb5Var.E4 = !z4 || ha5Var.b;
            boolean z5 = !z4 && ha5Var.b;
            ac5Var.F(pvVar, z5);
            pvVar.setVisibility(z5 ? 0 : 8);
            mxVar.setVisibility((vb5.u5 || !ha5Var.b) ? 0 : 8);
            pe4Var.x1(vb5.t5 ? 6 : 2);
            vb5Var.H1(false, false);
            mxVar.e0();
            pvVar.e0();
            pm.a4(mxVar);
            this.d0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            ha5Var.setIsTablet(vb5.u5);
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ((uc5) arrayList2.get(i5)).j(true);
            }
        }
        int paddingTop = (size - getPaddingTop()) - (vb5Var.e1() ? pm.M(72.0f) : pm.M(245.0f));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ha5Var.getLayoutParams();
        if (vb5.u5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) vb5Var.b2[i6].getLayoutParams();
            if (vb5.u5) {
                layoutParams2.rightMargin = pm.M(328.0f);
            } else {
                layoutParams2.rightMargin = pm.M(8.0f);
            }
        }
        if (a89Var != null) {
            ((FrameLayout.LayoutParams) a89Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (na5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) na5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        int M2 = pm.M(vb5Var.e1() ? 40.0f : 90.0f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) mxVar.getLayoutParams();
        if (vb5.u5) {
            layoutParams3.gravity = vb5Var.x4 ? 5 : 1;
            layoutParams3.width = pm.M(320.0f);
            int M3 = pm.M(4.0f);
            layoutParams3.leftMargin = M3;
            layoutParams3.rightMargin = M3;
            layoutParams3.bottomMargin = M2;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            M = pm.M(60.0f);
            f = 90.0f;
        } else {
            f = 90.0f;
            if (vb5.t5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = pm.M(14.0f);
                layoutParams3.rightMargin = pm.M(90.0f);
                layoutParams3.leftMargin = pm.M(14.0f);
                M = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                M = pm.M(60.0f);
                layoutParams3.bottomMargin = M2;
                layoutParams3.topMargin = pm.M(14.0f) + a.getCurrentActionBarHeight();
                int M4 = pm.M(14.0f);
                layoutParams3.leftMargin = M4;
                layoutParams3.rightMargin = M4;
            }
        }
        if (!vb5.t5 || vb5.u5) {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M2;
            if (vb5.u5) {
                layoutParams4.gravity = vb5Var.x4 ? 85 : 81;
                layoutParams4.width = pm.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M2;
            if (vb5.u5) {
                layoutParams5.gravity = vb5Var.x4 ? 85 : 81;
                layoutParams5.width = pm.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        } else {
            view3.setVisibility(8);
            view2.setVisibility(8);
        }
        if (vb5.t5) {
            pvVar.setPadding(0, pm.M(9.0f), 0, pm.M(9.0f));
        } else {
            pvVar.setPadding(pm.M(9.0f), 0, pm.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) vb5Var.n1.getLayoutParams();
        if (vb5.u5) {
            layoutParams6.width = pm.M(320.0f);
            layoutParams6.height = pm.M(120.0f);
            layoutParams6.gravity = vb5Var.x4 ? 85 : 81;
            layoutParams6.rightMargin = 0;
        } else if (vb5.t5) {
            layoutParams6.width = pm.M(f);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = pm.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (!vb5.t5 || vb5.u5) {
            ((FrameLayout.LayoutParams) kz0Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) m62Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        } else {
            ((FrameLayout.LayoutParams) kz0Var.getLayoutParams()).rightMargin = pm.M(f);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = pm.M(f);
            ((FrameLayout.LayoutParams) m62Var.getLayoutParams()).rightMargin = pm.M(f);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = pm.M(f);
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) pvVar.getLayoutParams();
        if (vb5.t5) {
            if (!((h66) pvVar.getLayoutManager()).o) {
                ((h66) pvVar.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = pm.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = pm.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((h66) pvVar.getLayoutManager()).o) {
                ((h66) pvVar.getLayoutManager()).i1(0);
            }
            layoutParams7.height = pm.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = pm.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        oa5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) oa5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (na5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) na5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(pm.M(259.0f), (paddingTop / 5) * 3);
        if (vb5.u5) {
            g = 0;
            i3 = 0;
        } else {
            i3 = 0;
            g = tm6.g(8.0f, paddingTop - max, 0);
        }
        if (mxVar.getPaddingTop() != g || mxVar.getPaddingBottom() != M) {
            mxVar.setPadding(i3, g, i3, M);
        }
        if (nkaVar2 != null) {
            int M5 = ((pm.M(60.0f) + (paddingTop - g)) / 2) + g;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) nkaVar.getLayoutParams();
            layoutParams9.topMargin = M5 - pm.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) nkaVar2.getLayoutParams();
            layoutParams10.topMargin = pm.M(80.0f) + M5;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) vb5Var.N1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (pm.M(20.0f) + layoutParams10.topMargin <= size - pm.M(231.0f)) {
                    nkaVar.setVisibility(0);
                    nkaVar2.setVisibility(0);
                    layoutParams11.topMargin = M5;
                }
            }
            nkaVar.setVisibility(4);
            nkaVar2.setVisibility(4);
            layoutParams11.topMargin = M5 - pm.M(20.0f);
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ((uc5) arrayList.get(i7)).g(ha5Var.b, true);
        }
        this.a0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.c0) {
            this.c0 = measuredHeight;
            vb5Var.P0(false);
        }
        vb5Var.i4.f = getMeasuredWidth();
        vb5Var.K0();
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
