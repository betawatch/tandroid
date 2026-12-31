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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ad5 extends cqa {
    public boolean a0;
    public final RectF b0;
    public int c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public final HashMap g0;
    public final /* synthetic */ rd5 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ad5(rd5 rd5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.h0 = rd5Var;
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
        int M;
        float f4;
        Shader.TileMode tileMode;
        rd5 rd5Var = this.h0;
        View view = rd5Var.z4;
        ArrayList arrayList2 = rd5Var.Q3;
        ke5 ke5Var = rd5Var.U1;
        Paint paint = rd5Var.v2;
        pv pvVar = rd5Var.d4;
        hc5 hc5Var = rd5Var.r4;
        dc5 dc5Var = rd5Var.S3;
        mx mxVar = rd5Var.I1;
        boolean z3 = true;
        if (rd5Var.j4 || rd5Var.u4 || Build.VERSION.SDK_INT < 31 || !canvas.isHardwareAccelerated() || pm.n0) {
            f = 1.0f;
        } else {
            if (rd5Var.F4 == null) {
                rd5Var.F4 = new RenderNode("CallActivity.Blur");
                int o = oia.o();
                if (o == 1) {
                    M = pm.M(12.0f);
                } else if (o != 2) {
                    M = pm.M(15.0f);
                } else {
                    f4 = pm.p;
                    rd5Var.G4 = f4;
                    ColorMatrix colorMatrix = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                    int o2 = oia.o();
                    float f5 = o2 == 1 ? o2 != 2 ? 3.0f : 60.0f : 4.0f;
                    RenderNode renderNode = rd5Var.F4;
                    f = 1.0f;
                    tileMode = Shader.TileMode.DECAL;
                    renderNode.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix))));
                    ke5Var.setBlurRoot(this);
                    RenderNode renderNode2 = rd5Var.F4;
                    float f6 = rd5Var.G4;
                    ke5Var.Y0 = renderNode2;
                    ke5Var.Z0 = f6;
                    hc6 hc6Var = rd5Var.j3;
                    hc6Var.d = this;
                    hc6Var.b = renderNode2;
                    hc6Var.c = f6;
                }
                f4 = M;
                rd5Var.G4 = f4;
                ColorMatrix colorMatrix2 = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                int o22 = oia.o();
                if (o22 == 1) {
                }
                RenderNode renderNode3 = rd5Var.F4;
                f = 1.0f;
                tileMode = Shader.TileMode.DECAL;
                renderNode3.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix2))));
                ke5Var.setBlurRoot(this);
                RenderNode renderNode22 = rd5Var.F4;
                float f62 = rd5Var.G4;
                ke5Var.Y0 = renderNode22;
                ke5Var.Z0 = f62;
                hc6 hc6Var2 = rd5Var.j3;
                hc6Var2.d = this;
                hc6Var2.b = renderNode22;
                hc6Var2.c = f62;
            } else {
                f = 1.0f;
            }
            int round = Math.round(getMeasuredWidth() / rd5Var.G4);
            int round2 = Math.round(getMeasuredHeight() / rd5Var.G4);
            rd5Var.j4 = true;
            rd5Var.F4.setPosition(0, 0, round, round2);
            RecordingCanvas beginRecording = rd5Var.F4.beginRecording();
            float f7 = f / rd5Var.G4;
            beginRecording.scale(f7, f7);
            dispatchDraw(beginRecording);
            rd5Var.F4.endRecording();
            rd5Var.j4 = false;
        }
        for (int i = 0; i < mxVar.getChildCount(); i++) {
            View childAt = mxVar.getChildAt(i);
            if (childAt instanceof vf5) {
                ((vf5) childAt).setDrawAvatar(true);
            }
            if (!(childAt instanceof xd5)) {
                if (childAt.getMeasuredWidth() != mxVar.getMeasuredWidth()) {
                    childAt.setTranslationX((mxVar.getMeasuredWidth() - childAt.getMeasuredWidth()) >> 1);
                } else {
                    childAt.setTranslationX(0.0f);
                }
            }
        }
        if (dc5Var.r == null) {
            z = true;
            for (int i2 = 0; i2 < pvVar.getChildCount(); i2++) {
                ((vd5) pvVar.getChildAt(i2)).setProgressToFullscreen(1.0f);
            }
        } else if (pvVar.getVisibility() == 0) {
            HashMap hashMap2 = this.g0;
            hashMap2.clear();
            int i3 = 0;
            while (i3 < mxVar.getChildCount()) {
                View childAt2 = mxVar.getChildAt(i3);
                if (childAt2.isAttachedToWindow()) {
                    if (childAt2 instanceof xd5) {
                        mxVar.getClass();
                        if (RecyclerView.U(childAt2) >= 0) {
                            xd5 xd5Var = (xd5) childAt2;
                            z2 = z3;
                            if (xd5Var.getRenderer() != dc5Var.H) {
                                hashMap2.put(xd5Var.getParticipant(), childAt2);
                            }
                        }
                    }
                    z2 = z3;
                    if (childAt2 instanceof vf5) {
                        mxVar.getClass();
                        if (RecyclerView.U(childAt2) >= 0) {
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
            while (i4 < pvVar.getChildCount()) {
                vd5 vd5Var = (vd5) pvVar.getChildAt(i4);
                View view2 = (View) hashMap2.get(vd5Var.getVideoParticipant());
                if (view2 == null) {
                    view2 = (View) hashMap2.get(vd5Var.getParticipant());
                }
                float f8 = dc5Var.c;
                if (!rd5Var.C4.k()) {
                    vd5Var.setAlpha(f);
                }
                if (view2 != null) {
                    if (view2 instanceof xd5) {
                        xd5 xd5Var2 = (xd5) view2;
                        x = (mxVar.getX() + xd5Var2.getLeft()) - dc5Var.getLeft();
                        y = (mxVar.getY() + xd5Var2.getTop()) - dc5Var.getTop();
                        x2 = pvVar.getX() + vd5Var.getLeft();
                        y2 = pvVar.getY() + vd5Var.getTop();
                        hashMap = hashMap2;
                    } else {
                        x = ((mxVar.getX() + r6.getLeft()) - dc5Var.getLeft()) + r6.getAvatarImageView().getLeft() + (r6.getAvatarImageView().getMeasuredWidth() >> 1);
                        y = ((mxVar.getY() + r6.getTop()) - dc5Var.getTop()) + r6.getAvatarImageView().getTop() + (r6.getAvatarImageView().getMeasuredHeight() >> 1);
                        x2 = pvVar.getX() + vd5Var.getLeft() + (vd5Var.getMeasuredWidth() >> 1);
                        hashMap = hashMap2;
                        y2 = pvVar.getY() + vd5Var.getTop() + (vd5Var.getMeasuredHeight() >> 1);
                        ((vf5) view2).setDrawAvatar(false);
                    }
                    float f9 = 1.0f - f8;
                    vd5Var.setTranslationX((x - x2) * f9);
                    vd5Var.setTranslationY((y - y2) * f9);
                    vd5Var.setScaleX(1.0f);
                    vd5Var.setScaleY(1.0f);
                    vd5Var.setProgressToFullscreen(f8);
                } else {
                    hashMap = hashMap2;
                    vd5Var.setScaleX(1.0f);
                    vd5Var.setScaleY(1.0f);
                    vd5Var.setTranslationX(0.0f);
                    vd5Var.setTranslationY(0.0f);
                    vd5Var.setProgressToFullscreen(1.0f);
                    if (vd5Var.getRenderer() == null) {
                        vd5Var.setAlpha(f8);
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
            qe5 qe5Var = (qe5) arrayList2.get(i5);
            rb9 rb9Var = rd5Var.e4;
            me5 me5Var = qe5Var.a;
            if (!qe5Var.h && !qe5Var.f && !qe5Var.S) {
                qe5Var.B0 = false;
                float f10 = dc5Var.c;
                if (qe5Var.r || qe5Var.b) {
                    arrayList = arrayList2;
                    xd5 xd5Var3 = qe5Var.c;
                    if (xd5Var3 == null && qe5Var.e == null) {
                        qe5Var.setTranslationX(0.0f);
                        qe5Var.setTranslationY(0.0f);
                    } else {
                        xd5 xd5Var4 = qe5Var.e;
                        if (xd5Var4 != null) {
                            xd5Var3 = xd5Var4;
                        } else {
                            rb9Var = mxVar;
                        }
                        float x3 = ((rb9Var.getX() + xd5Var3.getX()) - qe5Var.getLeft()) - dc5Var.getLeft();
                        float y3 = ((rb9Var.getY() + (xd5Var3.getY() + pm.M(2.0f))) - qe5Var.getTop()) - dc5Var.getTop();
                        float f11 = 1.0f - f10;
                        float f12 = f10 * 0.0f;
                        qe5Var.setTranslationX((x3 * f11) + f12);
                        qe5Var.setTranslationY((y3 * f11) + f12);
                    }
                    me5Var.setRoundCorners(pm.M(8.0f));
                    vd5 vd5Var2 = qe5Var.d;
                    if (vd5Var2 != null) {
                        vd5Var2.setAlpha(f10);
                    }
                    if (!qe5Var.b && qe5Var.c == null && qe5Var.e == null) {
                        qe5Var.setAlpha(f10);
                    } else if (!qe5Var.I) {
                        qe5Var.setAlpha(1.0f);
                    }
                } else {
                    vd5 vd5Var3 = qe5Var.d;
                    if (vd5Var3 != null) {
                        pvVar.getClass();
                        if (RecyclerView.U(vd5Var3) == -1 ? z : false) {
                            qe5Var.setAlpha(qe5Var.d.getAlpha());
                        } else if (qe5Var.c == null) {
                            if (qe5Var.w && !qe5Var.I) {
                                qe5Var.setAlpha(f10);
                            }
                            qe5Var.d.setAlpha(f10);
                            f10 = 1.0f;
                        } else {
                            qe5Var.d.setAlpha(1.0f);
                            if (qe5Var.w && !qe5Var.I) {
                                qe5Var.setAlpha(1.0f);
                            }
                        }
                        qe5Var.setTranslationX((pvVar.getX() + qe5Var.d.getX()) - qe5Var.getLeft());
                        float f13 = 1.0f - f10;
                        qe5Var.setTranslationY((pvVar.getY() + (qe5Var.d.getY() + (pm.M(2.0f) * f13))) - qe5Var.getTop());
                        me5Var.setRoundCorners((pm.M(8.0f) * f13) + (pm.M(13.0f) * f10));
                    } else {
                        xd5 xd5Var5 = qe5Var.c;
                        if (xd5Var5 != null || qe5Var.e != null) {
                            xd5 xd5Var6 = qe5Var.e;
                            if (xd5Var6 == null) {
                                rb9Var = mxVar;
                            } else if (xd5Var5 != null) {
                                arrayList = arrayList2;
                                if (!rd5.u5 || qe5Var.y.b) {
                                    rb9Var = mxVar;
                                } else {
                                    xd5Var5 = xd5Var6;
                                }
                                qe5Var.setTranslationX(((rb9Var.getX() + xd5Var5.getX()) - qe5Var.getLeft()) - dc5Var.getLeft());
                                qe5Var.setTranslationY(((rb9Var.getY() + (xd5Var5.getY() + pm.M(2.0f))) - qe5Var.getTop()) - dc5Var.getTop());
                                me5Var.setRoundCorners(pm.M(8.0f));
                                if (qe5Var.w && !qe5Var.I) {
                                    if (rd5.u5) {
                                        qe5Var.B0 = z;
                                        qe5Var.setAlpha(xd5Var5.getAlpha() * (1.0f - f10));
                                    } else if (qe5Var.c != null && qe5Var.e == null) {
                                        qe5Var.setAlpha(xd5Var5.getAlpha() * f10);
                                    }
                                }
                            } else {
                                xd5Var5 = xd5Var6;
                            }
                            arrayList = arrayList2;
                            qe5Var.setTranslationX(((rb9Var.getX() + xd5Var5.getX()) - qe5Var.getLeft()) - dc5Var.getLeft());
                            qe5Var.setTranslationY(((rb9Var.getY() + (xd5Var5.getY() + pm.M(2.0f))) - qe5Var.getTop()) - dc5Var.getTop());
                            me5Var.setRoundCorners(pm.M(8.0f));
                            if (qe5Var.w) {
                                if (rd5.u5) {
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
        boolean z4 = rd5.u5;
        View view3 = rd5Var.y4;
        if (z4) {
            f2 = 1.0f;
            view3.setAlpha(1.0f);
            view.setAlpha(1.0f);
        } else {
            f2 = 1.0f;
            view3.setAlpha(1.0f - dc5Var.c);
            view.setAlpha(1.0f - dc5Var.c);
        }
        if (dc5Var.P0) {
            mxVar.setAlpha(f2 - dc5Var.c);
        } else {
            mxVar.setAlpha(f2);
        }
        super.dispatchDraw(canvas);
        if (rd5Var.u4) {
            return;
        }
        boolean z5 = rd5Var.X3;
        vf5 vf5Var4 = rd5Var.L4;
        RectF rectF = this.b0;
        if (!z5) {
            if (vf5Var4 != null) {
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), rd5Var.K4);
                float y4 = mxVar.getY();
                mxVar.getY();
                mxVar.getMeasuredHeight();
                if (!rd5Var.P4) {
                    if (rd5Var.O4 == null) {
                        qe5 qe5Var2 = rd5Var.N4;
                        if (qe5Var2 == null || !qe5Var2.w) {
                            return;
                        }
                        canvas.save();
                        canvas.translate(dc5Var.getX() + rd5Var.N4.getX(), dc5Var.getY() + rd5Var.N4.getY());
                        rd5Var.N4.draw(canvas);
                        canvas.restore();
                        return;
                    }
                    canvas.save();
                    canvas.translate(dc5Var.getX() + pvVar.getX() + rd5Var.O4.getX(), dc5Var.getY() + pvVar.getY() + rd5Var.O4.getY());
                    if (rd5Var.O4.getRenderer() == null || !rd5Var.O4.getRenderer().w || rd5Var.O4.getRenderer().b) {
                        rd5Var.O4.draw(canvas);
                    } else {
                        rd5Var.O4.getRenderer().draw(canvas);
                    }
                    rd5Var.O4.c(canvas);
                    canvas.restore();
                    return;
                }
                int childCount = mxVar.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt3 = mxVar.getChildAt(i6);
                    if (childAt3 == rd5Var.L4) {
                        float max = Math.max(mxVar.getLeft(), childAt3.getX() + mxVar.getLeft());
                        float max2 = Math.max(y4, childAt3.getY() + mxVar.getY());
                        float min = Math.min(mxVar.getRight(), childAt3.getX() + mxVar.getLeft() + childAt3.getMeasuredWidth());
                        float min2 = Math.min(mxVar.getY() + mxVar.getMeasuredHeight(), childAt3.getY() + mxVar.getY() + rd5Var.L4.getClipHeight());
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
                            float alpha = rd5Var.K4.getAlpha() / 100.0f;
                            rectF.set(0.0f, 0.0f, childAt3.getMeasuredWidth(), (int) (((rd5Var.L4.getClipHeight() - rd5Var.L4.getMeasuredHeight()) * (1.0f - t43.g.getInterpolation(1.0f - alpha))) + rd5Var.L4.getMeasuredHeight()));
                            vf5 vf5Var5 = rd5Var.L4;
                            paint.getColor();
                            kpa[] kpaVarArr = vf5Var5.d;
                            if (TextUtils.isEmpty(kpaVarArr[4].getText())) {
                                alpha = 0.0f;
                            }
                            kpaVarArr[4].setFullAlpha(alpha);
                            kpaVarArr[4].h(0, 0);
                            vf5Var5.invalidate();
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
        if (vf5Var4 != null) {
            if (rd5Var.Y3) {
                canvas3 = canvas;
            } else {
                canvas3 = canvas;
                canvas3.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), rd5Var.K4);
            }
            float y5 = mxVar.getY();
            float[] fArr2 = new float[8];
            Path path2 = new Path();
            int childCount2 = mxVar.getChildCount();
            float y6 = mxVar.getY() + mxVar.getMeasuredHeight();
            if (rd5Var.P4) {
                int i7 = 0;
                while (true) {
                    if (i7 >= childCount2) {
                        vf5Var = null;
                        break;
                    }
                    View childAt4 = mxVar.getChildAt(i7);
                    vf5Var = rd5Var.L4;
                    if (childAt4 == vf5Var) {
                        break;
                    } else {
                        i7++;
                    }
                }
            } else {
                vf5Var = rd5Var.L4;
            }
            if (vf5Var != null && y5 < y6) {
                canvas3.save();
                if (rd5Var.O4 == null) {
                    f3 = 255.0f;
                    canvas3.clipRect(0.0f, (1.0f - rd5Var.V3) * y5, getMeasuredWidth(), (getMeasuredHeight() * rd5Var.V3) + ((1.0f - rd5Var.V3) * y6));
                } else {
                    f3 = 255.0f;
                }
                if (rd5Var.P4) {
                    measuredWidth = ((hc5Var.getMeasuredWidth() + hc5Var.getTop()) * rd5Var.V3) + ((1.0f - rd5Var.V3) * (vf5Var.getY() + mxVar.getY()));
                    left = (hc5Var.getLeft() * rd5Var.V3) + ((1.0f - rd5Var.V3) * (vf5Var.getX() + mxVar.getLeft()));
                } else {
                    measuredWidth = hc5Var.getMeasuredWidth() + hc5Var.getTop();
                    left = hc5Var.getLeft();
                }
                float f14 = measuredWidth;
                canvas3.translate(left, f14);
                if (rd5Var.P4) {
                    fArr = fArr2;
                    path = path2;
                    vf5Var2 = vf5Var;
                    canvas3.save();
                } else {
                    fArr = fArr2;
                    vf5Var2 = vf5Var;
                    path = path2;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, vf5Var.getMeasuredWidth(), vf5Var.getClipHeight(), (int) (rd5Var.V3 * f3), 31);
                }
                float clipHeight = (int) (((vf5Var2.getClipHeight() - vf5Var2.getMeasuredHeight()) * (1.0f - t43.g.getInterpolation(1.0f - rd5Var.V3))) + vf5Var2.getMeasuredHeight());
                rectF.set(0.0f, 0.0f, vf5Var2.getMeasuredWidth(), clipHeight);
                vf5 vf5Var6 = vf5Var2;
                vf5Var6.setProgressToAvatarPreview(rd5Var.P4 ? rd5Var.V3 : 1.0f);
                for (int i8 = 0; i8 < 4; i8++) {
                    fArr[i8] = (1.0f - rd5Var.V3) * pm.M(13.0f);
                    fArr[i8 + 4] = pm.M(13.0f);
                }
                path.reset();
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                path.close();
                canvas3.drawPath(path, paint);
                vf5Var6.draw(canvas3);
                canvas3.restore();
                canvas3.restore();
                if (rd5Var.W3 != null) {
                    float f15 = f14 + clipHeight;
                    float measuredWidth2 = (getMeasuredWidth() - rd5Var.W3.getMeasuredWidth()) - pm.M(14.0f);
                    if (rd5Var.V3 != 1.0f) {
                        canvas3.saveLayerAlpha(measuredWidth2, f15, rd5Var.W3.getMeasuredWidth() + measuredWidth2, rd5Var.W3.getMeasuredHeight() + f15, (int) (rd5Var.V3 * f3), 31);
                    } else {
                        canvas3.save();
                    }
                    rd5Var.W3.setTranslationX(measuredWidth2 - r4.getLeft());
                    rd5Var.W3.setTranslationY(f15 - r4.getTop());
                    float f16 = (rd5Var.V3 * 0.2f) + 0.8f;
                    canvas3.scale(f16, f16, (rd5Var.W3.getMeasuredWidth() / 2.0f) + measuredWidth2, f15);
                    canvas3.translate(measuredWidth2, f15);
                    rd5Var.W3.draw(canvas3);
                    canvas3.restore();
                }
            }
            if (rd5Var.U3.n) {
                return;
            }
            canvas3.save();
            if (rd5Var.P4 && rd5Var.O4 == null) {
                canvas3.clipRect(0.0f, (1.0f - rd5Var.V3) * y5, getMeasuredWidth(), (getMeasuredHeight() * rd5Var.V3) + ((1.0f - rd5Var.V3) * y6));
            }
            canvas3.scale(hc5Var.getScaleX(), hc5Var.getScaleY(), hc5Var.getX(), hc5Var.getY());
            canvas3.translate(hc5Var.getX(), hc5Var.getY());
            hc5Var.draw(canvas3);
            canvas3.restore();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        rd5 rd5Var = this.h0;
        zb5 zb5Var = rd5Var.n1;
        pv pvVar = rd5Var.d4;
        mx mxVar = rd5Var.I1;
        dc5 dc5Var = rd5Var.S3;
        if (rd5Var.j4) {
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
            if (view == dc5Var || view == zb5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (rd5.u5 || dc5Var.c != 1.0f || (view != rd5Var.G1 && view != rd5Var.Y1 && view != rd5Var.F1 && view != rd5Var.W2 && view != rd5Var.t3)) {
            if (rd5Var.u4 && view == dc5Var) {
                canvas.save();
                canvas.translate(pvVar.getX() + dc5Var.getX(), pvVar.getY() + dc5Var.getY());
                pvVar.draw(canvas);
                canvas.restore();
                return true;
            }
            if (view != rd5Var.r4 && view != rd5Var.W3 && view != rd5Var.L4 && (!rd5Var.c4 || !rd5Var.Y3 || (view != mxVar && view != zb5Var && view != rd5Var.U1 && view != rd5Var.j3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override // cqa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.h0.R1.H();
    }

    @Override // cqa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h0.R1.J();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int M = pm.M(74.0f);
        rd5 rd5Var = this.h0;
        ImageReceiver imageReceiver = rd5Var.R1;
        Drawable drawable = rd5Var.X1;
        dc5 dc5Var = rd5Var.S3;
        float f2 = rd5Var.r2 - M;
        int M2 = pm.M(15.0f) + getMeasuredHeight();
        int i = rd5Var.u0;
        int i2 = M2 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - rd5Var.u0) / ((M - rd5Var.u0) - pm.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - r2) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        rd5Var.K1();
        if (dc5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                ave.q0.setColor(rd5Var.N3);
                float f3 = rd5Var.v0;
                float f4 = rd5Var.u0 + paddingTop;
                float measuredWidth = getMeasuredWidth() - rd5Var.v0;
                float M3 = rd5Var.u0 + paddingTop + pm.M(24.0f);
                RectF rectF = this.b0;
                rectF.set(f3, f4, measuredWidth, M3);
                canvas.drawRoundRect(rectF, pm.M(12.0f) * f, pm.M(12.0f) * f, ave.q0);
            }
            ave.q0.setColor(Color.argb((int) (rd5Var.G1.getAlpha() * 255.0f), (int) (Color.red(rd5Var.N3) * 0.8f), (int) (Color.green(rd5Var.N3) * 0.8f), (int) (Color.blue(rd5Var.N3) * 0.8f)));
            canvas.drawRect(rd5Var.v0, 0.0f, getMeasuredWidth() - rd5Var.v0, (int) (rd5Var.i0 * 1.0f), ave.q0);
            qc5 qc5Var = rd5Var.s2;
            if (qc5Var != null) {
                ave.q0.setColor(qc5Var.getBackgroundColor());
                canvas.drawRect(rd5Var.v0, 0.0f, getMeasuredWidth() - rd5Var.v0, (int) (rd5Var.i0 * 1.0f), ave.q0);
            }
        }
        if (dc5Var.c != 0.0f) {
            ave.q0.setColor(en2.p(ave.v0(null, ave.Pg, false), (int) (dc5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ave.q0);
        }
        imageReceiver.g0((getMeasuredWidth() / 2.0f) - pm.M(30.0f), (getMeasuredHeight() / 2.0f) - pm.M(30.0f), pm.M(60.0f), pm.M(60.0f));
        imageReceiver.g(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        rd5 rd5Var = this.h0;
        hc5 hc5Var = rd5Var.r4;
        if (rd5Var.L4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = rd5Var.W3.getX();
            float y2 = rd5Var.W3.getY();
            float x3 = rd5Var.W3.getX() + rd5Var.W3.getMeasuredWidth();
            float y3 = rd5Var.W3.getY() + rd5Var.W3.getMeasuredHeight();
            RectF rectF = this.b0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(hc5Var.getX(), hc5Var.getY(), hc5Var.getX() + hc5Var.getMeasuredWidth(), hc5Var.getY() + hc5Var.getMeasuredWidth() + rd5Var.L4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                rd5Var.P0(true);
                return true;
            }
        }
        if (motionEvent.getAction() != 0 || rd5Var.r2 == 0.0f || motionEvent.getY() >= rd5Var.r2 - pm.M(37.0f) || rd5Var.G1.getAlpha() != 0.0f || rd5Var.X3 || rd5Var.s2 != null || rd5Var.S3.b) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        rd5Var.dismiss();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        rd5 rd5Var = this.h0;
        if (rd5Var.L4 == null || i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        rd5Var.P0(true);
        return true;
    }

    @Override // cqa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        rd5 rd5Var = this.h0;
        View view = rd5Var.z4;
        View view2 = rd5Var.y4;
        zb5 zb5Var = rd5Var.n1;
        dc5 dc5Var = rd5Var.S3;
        mx mxVar = rd5Var.I1;
        if (rd5.u5 && this.e0 != rd5Var.x4 && this.f0) {
            f = mxVar.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.e0 = rd5Var.x4;
        dc5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        dc5Var.s = false;
        rd5Var.B1();
        this.f0 = true;
        if (!z2 || mxVar.getLeft() == f) {
            return;
        }
        float left = f - mxVar.getLeft();
        mxVar.setTranslationX(left);
        zb5Var.setTranslationX(left);
        view2.setTranslationX(left);
        view.setTranslationX(left);
        ViewPropertyAnimator duration = mxVar.animate().translationX(0.0f).setDuration(350L);
        t43 t43Var = t43.f;
        duration.setInterpolator(t43Var).start();
        view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(t43Var).start();
        view.animate().translationX(0.0f).setDuration(350L).setInterpolator(t43Var).start();
        zb5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(t43Var).start();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int M;
        int i3;
        int f2;
        rd5 rd5Var = this.h0;
        kc5 kc5Var = rd5Var.y1;
        b72 b72Var = rd5Var.F1;
        LinearLayout linearLayout = rd5Var.t3;
        pz0 pz0Var = rd5Var.G1;
        of5 of5Var = rd5Var.f4;
        wd5 wd5Var = rd5Var.g4;
        ig4 ig4Var = rd5Var.Q1;
        kvf kvfVar = rd5Var.u1;
        kpa kpaVar = rd5Var.M1;
        View view = rd5Var.Y1;
        View view2 = rd5Var.z4;
        View view3 = rd5Var.y4;
        ArrayList arrayList = rd5Var.Q3;
        kpa kpaVar2 = rd5Var.O1;
        jc5 jc5Var = rd5Var.z1;
        ArrayList arrayList2 = rd5Var.R3;
        rb9 rb9Var = rd5Var.e4;
        dc5 dc5Var = rd5Var.S3;
        mx mxVar = rd5Var.I1;
        pv pvVar = rd5Var.d4;
        int size = View.MeasureSpec.getSize(i2);
        this.a0 = true;
        boolean z2 = View.MeasureSpec.getSize(i) > size && !pm.S1();
        LaunchActivity launchActivity = rd5Var.a2;
        if (launchActivity != null && pm.J1(launchActivity)) {
            z2 = rd5.t5;
        }
        View.MeasureSpec.getSize(i);
        dc5Var.getClass();
        boolean z3 = pm.S1() && View.MeasureSpec.getSize(i) > size && !rd5Var.e1();
        if (rd5.t5 != z2) {
            rd5.t5 = z2;
            if (kvfVar.getMeasuredWidth() == 0) {
                int i4 = kvfVar.getLayoutParams().width;
            }
            rd5Var.Y = false;
            ig4Var.x1(rd5.t5 ? 6 : 2);
            mxVar.e0();
            pvVar.e0();
            this.d0 = true;
            TextView textView = rd5Var.K1;
            if (textView != null) {
                textView.setVisibility(!rd5.t5 ? 0 : 8);
            }
        }
        if (rd5.u5 != z3) {
            rd5.u5 = z3;
            rb9Var.setVisibility(z3 ? 0 : 8);
            mxVar.e0();
            pvVar.e0();
            z = true;
            this.d0 = true;
        } else {
            z = true;
        }
        if (this.d0) {
            rd5Var.y0(z);
            rd5Var.H1.f();
            wd5Var.G(rb9Var, false);
            if (rd5.u5) {
                of5Var.I(rb9Var, false);
            }
            rb9Var.setVisibility(rd5.u5 ? 0 : 8);
            of5Var.H(rb9Var, rd5.u5 && !dc5Var.b, true);
            boolean z4 = rd5.u5;
            rd5Var.E4 = !z4 || dc5Var.b;
            boolean z5 = !z4 && dc5Var.b;
            wd5Var.F(pvVar, z5);
            pvVar.setVisibility(z5 ? 0 : 8);
            mxVar.setVisibility((rd5.u5 || !dc5Var.b) ? 0 : 8);
            ig4Var.x1(rd5.t5 ? 6 : 2);
            rd5Var.H1(false, false);
            mxVar.e0();
            pvVar.e0();
            pm.a4(mxVar);
            this.d0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            dc5Var.setIsTablet(rd5.u5);
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ((qe5) arrayList2.get(i5)).j(true);
            }
        }
        int paddingTop = (size - getPaddingTop()) - (rd5Var.e1() ? pm.M(72.0f) : pm.M(245.0f));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) dc5Var.getLayoutParams();
        if (rd5.u5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) rd5Var.b2[i6].getLayoutParams();
            if (rd5.u5) {
                layoutParams2.rightMargin = pm.M(328.0f);
            } else {
                layoutParams2.rightMargin = pm.M(8.0f);
            }
        }
        if (rb9Var != null) {
            ((FrameLayout.LayoutParams) rb9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (jc5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) jc5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        int M2 = pm.M(rd5Var.e1() ? 40.0f : 90.0f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) mxVar.getLayoutParams();
        if (rd5.u5) {
            layoutParams3.gravity = rd5Var.x4 ? 5 : 1;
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
            if (rd5.t5) {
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
        if (!rd5.t5 || rd5.u5) {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M2;
            if (rd5.u5) {
                layoutParams4.gravity = rd5Var.x4 ? 85 : 81;
                layoutParams4.width = pm.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M2;
            if (rd5.u5) {
                layoutParams5.gravity = rd5Var.x4 ? 85 : 81;
                layoutParams5.width = pm.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        } else {
            view3.setVisibility(8);
            view2.setVisibility(8);
        }
        if (rd5.t5) {
            pvVar.setPadding(0, pm.M(9.0f), 0, pm.M(9.0f));
        } else {
            pvVar.setPadding(pm.M(9.0f), 0, pm.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) rd5Var.n1.getLayoutParams();
        if (rd5.u5) {
            layoutParams6.width = pm.M(320.0f);
            layoutParams6.height = pm.M(120.0f);
            layoutParams6.gravity = rd5Var.x4 ? 85 : 81;
            layoutParams6.rightMargin = 0;
        } else if (rd5.t5) {
            layoutParams6.width = pm.M(f);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = pm.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (!rd5.t5 || rd5.u5) {
            ((FrameLayout.LayoutParams) pz0Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) b72Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        } else {
            ((FrameLayout.LayoutParams) pz0Var.getLayoutParams()).rightMargin = pm.M(f);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = pm.M(f);
            ((FrameLayout.LayoutParams) b72Var.getLayoutParams()).rightMargin = pm.M(f);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = pm.M(f);
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) pvVar.getLayoutParams();
        if (rd5.t5) {
            if (!((l86) pvVar.getLayoutManager()).o) {
                ((l86) pvVar.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = pm.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = pm.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((l86) pvVar.getLayoutManager()).o) {
                ((l86) pvVar.getLayoutManager()).i1(0);
            }
            layoutParams7.height = pm.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = pm.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        kc5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) kc5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (jc5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) jc5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(pm.M(259.0f), (paddingTop / 5) * 3);
        if (rd5.u5) {
            f2 = 0;
            i3 = 0;
        } else {
            i3 = 0;
            f2 = zo6.f(8.0f, paddingTop - max, 0);
        }
        if (mxVar.getPaddingTop() != f2 || mxVar.getPaddingBottom() != M) {
            mxVar.setPadding(i3, f2, i3, M);
        }
        if (kpaVar2 != null) {
            int M5 = ((pm.M(60.0f) + (paddingTop - f2)) / 2) + f2;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) kpaVar.getLayoutParams();
            layoutParams9.topMargin = M5 - pm.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) kpaVar2.getLayoutParams();
            layoutParams10.topMargin = pm.M(80.0f) + M5;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) rd5Var.N1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (pm.M(20.0f) + layoutParams10.topMargin <= size - pm.M(231.0f)) {
                    kpaVar.setVisibility(0);
                    kpaVar2.setVisibility(0);
                    layoutParams11.topMargin = M5;
                }
            }
            kpaVar.setVisibility(4);
            kpaVar2.setVisibility(4);
            layoutParams11.topMargin = M5 - pm.M(20.0f);
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ((qe5) arrayList.get(i7)).g(dc5Var.b, true);
        }
        this.a0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.c0) {
            this.c0 = measuredHeight;
            rd5Var.P0(false);
        }
        rd5Var.i4.f = getMeasuredWidth();
        rd5Var.K0();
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
