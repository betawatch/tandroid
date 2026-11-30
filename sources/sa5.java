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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class sa5 extends rqa {
    public boolean m0;
    public final RectF n0;
    public int o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public final HashMap s0;
    public final /* synthetic */ lb5 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa5(lb5 lb5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.t0 = lb5Var;
        this.m0 = false;
        this.n0 = new RectF();
        this.s0 = new HashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03f1  */
    @Override // rqa, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        boolean z;
        float f2;
        Canvas canvas2;
        Canvas canvas3;
        be5 be5Var;
        float f3;
        float measuredWidth;
        float left;
        float[] fArr;
        Path path;
        be5 be5Var2;
        ArrayList arrayList;
        HashMap hashMap;
        float x;
        float y;
        float x2;
        float y2;
        boolean z2;
        Shader.TileMode tileMode;
        lb5 lb5Var = this.t0;
        View view = lb5Var.A4;
        ArrayList arrayList2 = lb5Var.R3;
        gc5 gc5Var = lb5Var.V1;
        Paint paint = lb5Var.w2;
        d95 d95Var = lb5Var.e4;
        l95 l95Var = lb5Var.s4;
        h95 h95Var = lb5Var.T3;
        ua5 ua5Var = lb5Var.J1;
        boolean z3 = true;
        if (lb5Var.k4 || lb5Var.v4 || Build.VERSION.SDK_INT < 31 || !canvas.isHardwareAccelerated() || hl.m0) {
            f = 1.0f;
        } else {
            if (lb5Var.G4 == null) {
                lb5Var.G4 = new RenderNode("CallActivity.Blur");
                lb5Var.H4 = rqa.getRenderNodeScale();
                ColorMatrix colorMatrix = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                float blurRadius = rqa.getBlurRadius();
                RenderNode renderNode = lb5Var.G4;
                f = 1.0f;
                tileMode = Shader.TileMode.DECAL;
                renderNode.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(blurRadius, blurRadius, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix))));
                gc5Var.setBlurRoot(this);
                RenderNode renderNode2 = lb5Var.G4;
                float f4 = lb5Var.H4;
                gc5Var.V0 = renderNode2;
                gc5Var.W0 = f4;
                db6 db6Var = lb5Var.k3;
                db6Var.d = this;
                db6Var.b = renderNode2;
                db6Var.c = f4;
            } else {
                f = 1.0f;
            }
            int round = Math.round(getMeasuredWidth() / lb5Var.H4);
            int round2 = Math.round(getMeasuredHeight() / lb5Var.H4);
            lb5Var.k4 = true;
            lb5Var.G4.setPosition(0, 0, round, round2);
            RecordingCanvas beginRecording = lb5Var.G4.beginRecording();
            float f5 = f / lb5Var.H4;
            beginRecording.scale(f5, f5);
            dispatchDraw(beginRecording);
            lb5Var.G4.endRecording();
            lb5Var.k4 = false;
        }
        for (int i = 0; i < ua5Var.getChildCount(); i++) {
            View childAt = ua5Var.getChildAt(i);
            if (childAt instanceof be5) {
                ((be5) childAt).setDrawAvatar(true);
            }
            if (!(childAt instanceof sb5)) {
                if (childAt.getMeasuredWidth() != ua5Var.getMeasuredWidth()) {
                    childAt.setTranslationX((ua5Var.getMeasuredWidth() - childAt.getMeasuredWidth()) >> 1);
                } else {
                    childAt.setTranslationX(0.0f);
                }
            }
        }
        if (h95Var.r == null) {
            z = true;
            for (int i2 = 0; i2 < d95Var.getChildCount(); i2++) {
                ((qb5) d95Var.getChildAt(i2)).setProgressToFullscreen(1.0f);
            }
        } else if (d95Var.getVisibility() == 0) {
            HashMap hashMap2 = this.s0;
            hashMap2.clear();
            int i3 = 0;
            while (i3 < ua5Var.getChildCount()) {
                View childAt2 = ua5Var.getChildAt(i3);
                if (childAt2.isAttachedToWindow()) {
                    if (childAt2 instanceof sb5) {
                        ua5Var.getClass();
                        if (RecyclerView.S(childAt2) >= 0) {
                            sb5 sb5Var = (sb5) childAt2;
                            z2 = z3;
                            if (sb5Var.getRenderer() != h95Var.E) {
                                hashMap2.put(sb5Var.getParticipant(), childAt2);
                            }
                        }
                    }
                    z2 = z3;
                    if (childAt2 instanceof be5) {
                        ua5Var.getClass();
                        if (RecyclerView.S(childAt2) >= 0) {
                            be5 be5Var3 = (be5) childAt2;
                            hashMap2.put(be5Var3.getParticipant(), be5Var3);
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
            while (i4 < d95Var.getChildCount()) {
                qb5 qb5Var = (qb5) d95Var.getChildAt(i4);
                View view2 = (View) hashMap2.get(qb5Var.getVideoParticipant());
                if (view2 == null) {
                    view2 = (View) hashMap2.get(qb5Var.getParticipant());
                }
                float f6 = h95Var.c;
                if (!lb5Var.D4.k()) {
                    qb5Var.setAlpha(f);
                }
                if (view2 != null) {
                    if (view2 instanceof sb5) {
                        sb5 sb5Var2 = (sb5) view2;
                        x = (ua5Var.getX() + sb5Var2.getLeft()) - h95Var.getLeft();
                        y = (ua5Var.getY() + sb5Var2.getTop()) - h95Var.getTop();
                        x2 = d95Var.getX() + qb5Var.getLeft();
                        y2 = d95Var.getY() + qb5Var.getTop();
                        hashMap = hashMap2;
                    } else {
                        x = ((ua5Var.getX() + r6.getLeft()) - h95Var.getLeft()) + r6.getAvatarImageView().getLeft() + (r6.getAvatarImageView().getMeasuredWidth() >> 1);
                        y = ((ua5Var.getY() + r6.getTop()) - h95Var.getTop()) + r6.getAvatarImageView().getTop() + (r6.getAvatarImageView().getMeasuredHeight() >> 1);
                        x2 = d95Var.getX() + qb5Var.getLeft() + (qb5Var.getMeasuredWidth() >> 1);
                        hashMap = hashMap2;
                        y2 = d95Var.getY() + qb5Var.getTop() + (qb5Var.getMeasuredHeight() >> 1);
                        ((be5) view2).setDrawAvatar(false);
                    }
                    float f7 = 1.0f - f6;
                    qb5Var.setTranslationX((x - x2) * f7);
                    qb5Var.setTranslationY((y - y2) * f7);
                    qb5Var.setScaleX(1.0f);
                    qb5Var.setScaleY(1.0f);
                    qb5Var.setProgressToFullscreen(f6);
                } else {
                    hashMap = hashMap2;
                    qb5Var.setScaleX(1.0f);
                    qb5Var.setScaleY(1.0f);
                    qb5Var.setTranslationX(0.0f);
                    qb5Var.setTranslationY(0.0f);
                    qb5Var.setProgressToFullscreen(1.0f);
                    if (qb5Var.getRenderer() == null) {
                        qb5Var.setAlpha(f6);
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
            mc5 mc5Var = (mc5) arrayList2.get(i5);
            ra9 ra9Var = lb5Var.f4;
            ic5 ic5Var = mc5Var.a;
            if (!mc5Var.h && !mc5Var.f && !mc5Var.P) {
                mc5Var.y0 = false;
                float f8 = h95Var.c;
                if (mc5Var.r || mc5Var.b) {
                    arrayList = arrayList2;
                    sb5 sb5Var3 = mc5Var.c;
                    if (sb5Var3 == null && mc5Var.e == null) {
                        mc5Var.setTranslationX(0.0f);
                        mc5Var.setTranslationY(0.0f);
                    } else {
                        sb5 sb5Var4 = mc5Var.e;
                        if (sb5Var4 != null) {
                            sb5Var3 = sb5Var4;
                        } else {
                            ra9Var = ua5Var;
                        }
                        float x3 = ((ra9Var.getX() + sb5Var3.getX()) - mc5Var.getLeft()) - h95Var.getLeft();
                        float y3 = ((ra9Var.getY() + (sb5Var3.getY() + hl.M(2.0f))) - mc5Var.getTop()) - h95Var.getTop();
                        float f9 = 1.0f - f8;
                        float f10 = f8 * 0.0f;
                        mc5Var.setTranslationX((x3 * f9) + f10);
                        mc5Var.setTranslationY((y3 * f9) + f10);
                    }
                    ic5Var.setRoundCorners(hl.M(8.0f));
                    qb5 qb5Var2 = mc5Var.d;
                    if (qb5Var2 != null) {
                        qb5Var2.setAlpha(f8);
                    }
                    if (!mc5Var.b && mc5Var.c == null && mc5Var.e == null) {
                        mc5Var.setAlpha(f8);
                    } else if (!mc5Var.F) {
                        mc5Var.setAlpha(1.0f);
                    }
                } else {
                    qb5 qb5Var3 = mc5Var.d;
                    if (qb5Var3 != null) {
                        d95Var.getClass();
                        if (RecyclerView.S(qb5Var3) == -1 ? z : false) {
                            mc5Var.setAlpha(mc5Var.d.getAlpha());
                        } else if (mc5Var.c == null) {
                            if (mc5Var.w && !mc5Var.F) {
                                mc5Var.setAlpha(f8);
                            }
                            mc5Var.d.setAlpha(f8);
                            f8 = 1.0f;
                        } else {
                            mc5Var.d.setAlpha(1.0f);
                            if (mc5Var.w && !mc5Var.F) {
                                mc5Var.setAlpha(1.0f);
                            }
                        }
                        mc5Var.setTranslationX((d95Var.getX() + mc5Var.d.getX()) - mc5Var.getLeft());
                        float f11 = 1.0f - f8;
                        mc5Var.setTranslationY((d95Var.getY() + (mc5Var.d.getY() + (hl.M(2.0f) * f11))) - mc5Var.getTop());
                        ic5Var.setRoundCorners((hl.M(8.0f) * f11) + (hl.M(13.0f) * f8));
                    } else {
                        sb5 sb5Var5 = mc5Var.c;
                        if (sb5Var5 != null || mc5Var.e != null) {
                            sb5 sb5Var6 = mc5Var.e;
                            if (sb5Var6 == null) {
                                ra9Var = ua5Var;
                            } else if (sb5Var5 != null) {
                                arrayList = arrayList2;
                                if (!lb5.v5 || mc5Var.y.b) {
                                    ra9Var = ua5Var;
                                } else {
                                    sb5Var5 = sb5Var6;
                                }
                                mc5Var.setTranslationX(((ra9Var.getX() + sb5Var5.getX()) - mc5Var.getLeft()) - h95Var.getLeft());
                                mc5Var.setTranslationY(((ra9Var.getY() + (sb5Var5.getY() + hl.M(2.0f))) - mc5Var.getTop()) - h95Var.getTop());
                                ic5Var.setRoundCorners(hl.M(8.0f));
                                if (mc5Var.w && !mc5Var.F) {
                                    if (lb5.v5) {
                                        mc5Var.y0 = z;
                                        mc5Var.setAlpha(sb5Var5.getAlpha() * (1.0f - f8));
                                    } else if (mc5Var.c != null && mc5Var.e == null) {
                                        mc5Var.setAlpha(sb5Var5.getAlpha() * f8);
                                    }
                                }
                            } else {
                                sb5Var5 = sb5Var6;
                            }
                            arrayList = arrayList2;
                            mc5Var.setTranslationX(((ra9Var.getX() + sb5Var5.getX()) - mc5Var.getLeft()) - h95Var.getLeft());
                            mc5Var.setTranslationY(((ra9Var.getY() + (sb5Var5.getY() + hl.M(2.0f))) - mc5Var.getTop()) - h95Var.getTop());
                            ic5Var.setRoundCorners(hl.M(8.0f));
                            if (mc5Var.w) {
                                if (lb5.v5) {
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
        boolean z4 = lb5.v5;
        View view3 = lb5Var.z4;
        if (z4) {
            f2 = 1.0f;
            view3.setAlpha(1.0f);
            view.setAlpha(1.0f);
        } else {
            f2 = 1.0f;
            view3.setAlpha(1.0f - h95Var.c);
            view.setAlpha(1.0f - h95Var.c);
        }
        if (h95Var.M0) {
            ua5Var.setAlpha(f2 - h95Var.c);
        } else {
            ua5Var.setAlpha(f2);
        }
        super.dispatchDraw(canvas);
        if (lb5Var.v4) {
            return;
        }
        boolean z5 = lb5Var.Y3;
        be5 be5Var4 = lb5Var.M4;
        RectF rectF = this.n0;
        if (!z5) {
            if (be5Var4 != null) {
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), lb5Var.L4);
                float y4 = ua5Var.getY();
                ua5Var.getY();
                ua5Var.getMeasuredHeight();
                if (!lb5Var.Q4) {
                    if (lb5Var.P4 == null) {
                        mc5 mc5Var2 = lb5Var.O4;
                        if (mc5Var2 == null || !mc5Var2.w) {
                            return;
                        }
                        canvas.save();
                        canvas.translate(h95Var.getX() + lb5Var.O4.getX(), h95Var.getY() + lb5Var.O4.getY());
                        lb5Var.O4.draw(canvas);
                        canvas.restore();
                        return;
                    }
                    canvas.save();
                    canvas.translate(h95Var.getX() + d95Var.getX() + lb5Var.P4.getX(), h95Var.getY() + d95Var.getY() + lb5Var.P4.getY());
                    if (lb5Var.P4.getRenderer() == null || !lb5Var.P4.getRenderer().w || lb5Var.P4.getRenderer().b) {
                        lb5Var.P4.draw(canvas);
                    } else {
                        lb5Var.P4.getRenderer().draw(canvas);
                    }
                    lb5Var.P4.c(canvas);
                    canvas.restore();
                    return;
                }
                int childCount = ua5Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt3 = ua5Var.getChildAt(i6);
                    if (childAt3 == lb5Var.M4) {
                        float max = Math.max(ua5Var.getLeft(), childAt3.getX() + ua5Var.getLeft());
                        float max2 = Math.max(y4, childAt3.getY() + ua5Var.getY());
                        float min = Math.min(ua5Var.getRight(), childAt3.getX() + ua5Var.getLeft() + childAt3.getMeasuredWidth());
                        float min2 = Math.min(ua5Var.getY() + ua5Var.getMeasuredHeight(), childAt3.getY() + ua5Var.getY() + lb5Var.M4.getClipHeight());
                        if (max2 < min2) {
                            if (childAt3.getAlpha() != 1.0f) {
                                canvas2 = canvas;
                                canvas2.saveLayerAlpha(max, max2, min, min2, (int) (childAt3.getAlpha() * 255.0f), 31);
                            } else {
                                canvas2 = canvas;
                                canvas2.save();
                            }
                            canvas2.clipRect(max, max2, min, getMeasuredHeight());
                            canvas2.translate(childAt3.getX() + ua5Var.getLeft(), childAt3.getY() + ua5Var.getY());
                            float alpha = lb5Var.L4.getAlpha() / 100.0f;
                            rectF.set(0.0f, 0.0f, childAt3.getMeasuredWidth(), (int) (((lb5Var.M4.getClipHeight() - lb5Var.M4.getMeasuredHeight()) * (1.0f - v43.g.getInterpolation(1.0f - alpha))) + lb5Var.M4.getMeasuredHeight()));
                            be5 be5Var5 = lb5Var.M4;
                            paint.getColor();
                            xpa[] xpaVarArr = be5Var5.d;
                            if (TextUtils.isEmpty(xpaVarArr[4].getText())) {
                                alpha = 0.0f;
                            }
                            xpaVarArr[4].setFullAlpha(alpha);
                            xpaVarArr[4].h(0, 0);
                            be5Var5.invalidate();
                            canvas2.drawRoundRect(rectF, hl.M(13.0f), hl.M(13.0f), paint);
                            childAt3.draw(canvas2);
                            canvas2.restore();
                        }
                    }
                }
                return;
            }
            return;
        }
        if (be5Var4 != null) {
            if (lb5Var.Z3) {
                canvas3 = canvas;
            } else {
                canvas3 = canvas;
                canvas3.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), lb5Var.L4);
            }
            float y5 = ua5Var.getY();
            float[] fArr2 = new float[8];
            Path path2 = new Path();
            int childCount2 = ua5Var.getChildCount();
            float y6 = ua5Var.getY() + ua5Var.getMeasuredHeight();
            if (lb5Var.Q4) {
                int i7 = 0;
                while (true) {
                    if (i7 >= childCount2) {
                        be5Var = null;
                        break;
                    }
                    View childAt4 = ua5Var.getChildAt(i7);
                    be5Var = lb5Var.M4;
                    if (childAt4 == be5Var) {
                        break;
                    } else {
                        i7++;
                    }
                }
            } else {
                be5Var = lb5Var.M4;
            }
            if (be5Var != null && y5 < y6) {
                canvas3.save();
                if (lb5Var.P4 == null) {
                    f3 = 255.0f;
                    canvas3.clipRect(0.0f, (1.0f - lb5Var.W3) * y5, getMeasuredWidth(), (getMeasuredHeight() * lb5Var.W3) + ((1.0f - lb5Var.W3) * y6));
                } else {
                    f3 = 255.0f;
                }
                if (lb5Var.Q4) {
                    measuredWidth = ((l95Var.getMeasuredWidth() + l95Var.getTop()) * lb5Var.W3) + ((1.0f - lb5Var.W3) * (be5Var.getY() + ua5Var.getY()));
                    left = (l95Var.getLeft() * lb5Var.W3) + ((1.0f - lb5Var.W3) * (be5Var.getX() + ua5Var.getLeft()));
                } else {
                    measuredWidth = l95Var.getMeasuredWidth() + l95Var.getTop();
                    left = l95Var.getLeft();
                }
                float f12 = measuredWidth;
                canvas3.translate(left, f12);
                if (lb5Var.Q4) {
                    fArr = fArr2;
                    path = path2;
                    be5Var2 = be5Var;
                    canvas3.save();
                } else {
                    fArr = fArr2;
                    be5Var2 = be5Var;
                    path = path2;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, be5Var.getMeasuredWidth(), be5Var.getClipHeight(), (int) (lb5Var.W3 * f3), 31);
                }
                float clipHeight = (int) (((be5Var2.getClipHeight() - be5Var2.getMeasuredHeight()) * (1.0f - v43.g.getInterpolation(1.0f - lb5Var.W3))) + be5Var2.getMeasuredHeight());
                rectF.set(0.0f, 0.0f, be5Var2.getMeasuredWidth(), clipHeight);
                be5 be5Var6 = be5Var2;
                be5Var6.setProgressToAvatarPreview(lb5Var.Q4 ? lb5Var.W3 : 1.0f);
                for (int i8 = 0; i8 < 4; i8++) {
                    fArr[i8] = (1.0f - lb5Var.W3) * hl.M(13.0f);
                    fArr[i8 + 4] = hl.M(13.0f);
                }
                path.reset();
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                path.close();
                canvas3.drawPath(path, paint);
                be5Var6.draw(canvas3);
                canvas3.restore();
                canvas3.restore();
                if (lb5Var.X3 != null) {
                    float f13 = f12 + clipHeight;
                    float measuredWidth2 = (getMeasuredWidth() - lb5Var.X3.getMeasuredWidth()) - hl.M(14.0f);
                    if (lb5Var.W3 != 1.0f) {
                        canvas3.saveLayerAlpha(measuredWidth2, f13, lb5Var.X3.getMeasuredWidth() + measuredWidth2, lb5Var.X3.getMeasuredHeight() + f13, (int) (lb5Var.W3 * f3), 31);
                    } else {
                        canvas3.save();
                    }
                    lb5Var.X3.setTranslationX(measuredWidth2 - r4.getLeft());
                    lb5Var.X3.setTranslationY(f13 - r4.getTop());
                    float f14 = (lb5Var.W3 * 0.2f) + 0.8f;
                    canvas3.scale(f14, f14, (lb5Var.X3.getMeasuredWidth() / 2.0f) + measuredWidth2, f13);
                    canvas3.translate(measuredWidth2, f13);
                    lb5Var.X3.draw(canvas3);
                    canvas3.restore();
                }
            }
            if (lb5Var.V3.n) {
                return;
            }
            canvas3.save();
            if (lb5Var.Q4 && lb5Var.P4 == null) {
                canvas3.clipRect(0.0f, (1.0f - lb5Var.W3) * y5, getMeasuredWidth(), (getMeasuredHeight() * lb5Var.W3) + ((1.0f - lb5Var.W3) * y6));
            }
            canvas3.scale(l95Var.getScaleX(), l95Var.getScaleY(), l95Var.getX(), l95Var.getY());
            canvas3.translate(l95Var.getX(), l95Var.getY());
            l95Var.draw(canvas3);
            canvas3.restore();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        lb5 lb5Var = this.t0;
        u85 u85Var = lb5Var.o1;
        d95 d95Var = lb5Var.e4;
        ua5 ua5Var = lb5Var.J1;
        h95 h95Var = lb5Var.T3;
        if (lb5Var.k4) {
            if (view == ua5Var) {
                int childCount = ua5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = ua5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == h95Var || view == u85Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (lb5.v5 || h95Var.c != 1.0f || (view != lb5Var.H1 && view != lb5Var.Z1 && view != lb5Var.G1 && view != lb5Var.X2 && view != lb5Var.u3)) {
            if (lb5Var.v4 && view == h95Var) {
                canvas.save();
                canvas.translate(d95Var.getX() + h95Var.getX(), d95Var.getY() + h95Var.getY());
                d95Var.draw(canvas);
                canvas.restore();
                return true;
            }
            if (view != lb5Var.s4 && view != lb5Var.X3 && view != lb5Var.M4 && (!lb5Var.d4 || !lb5Var.Z3 || (view != ua5Var && view != u85Var && view != lb5Var.V1 && view != lb5Var.k3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override // rqa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.t0.S1.I();
    }

    @Override // rqa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.t0.S1.K();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int M = hl.M(74.0f);
        lb5 lb5Var = this.t0;
        ImageReceiver imageReceiver = lb5Var.S1;
        Drawable drawable = lb5Var.Y1;
        h95 h95Var = lb5Var.T3;
        float f2 = lb5Var.s2 - M;
        int M2 = hl.M(15.0f) + getMeasuredHeight();
        int i = lb5Var.t0;
        int i2 = M2 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - lb5Var.t0) / ((M - lb5Var.t0) - hl.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - r2) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        lb5Var.P1();
        if (h95Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                xrb.s0.setColor(lb5Var.O3);
                float f3 = lb5Var.u0;
                float f4 = lb5Var.t0 + paddingTop;
                float measuredWidth = getMeasuredWidth() - lb5Var.u0;
                float M3 = lb5Var.t0 + paddingTop + hl.M(24.0f);
                RectF rectF = this.n0;
                rectF.set(f3, f4, measuredWidth, M3);
                canvas.drawRoundRect(rectF, hl.M(12.0f) * f, hl.M(12.0f) * f, xrb.s0);
            }
            xrb.s0.setColor(Color.argb((int) (lb5Var.H1.getAlpha() * 255.0f), (int) (Color.red(lb5Var.O3) * 0.8f), (int) (Color.green(lb5Var.O3) * 0.8f), (int) (Color.blue(lb5Var.O3) * 0.8f)));
            canvas.drawRect(lb5Var.u0, 0.0f, getMeasuredWidth() - lb5Var.u0, (int) (lb5Var.h0 * 1.0f), xrb.s0);
            da5 da5Var = lb5Var.t2;
            if (da5Var != null) {
                xrb.s0.setColor(da5Var.getBackgroundColor());
                canvas.drawRect(lb5Var.u0, 0.0f, getMeasuredWidth() - lb5Var.u0, (int) (lb5Var.h0 * 1.0f), xrb.s0);
            }
        }
        if (h95Var.c != 0.0f) {
            xrb.s0.setColor(fn2.o(xrb.w0(null, xrb.Xg, false), (int) (h95Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), xrb.s0);
        }
        imageReceiver.i0((getMeasuredWidth() / 2.0f) - hl.M(30.0f), (getMeasuredHeight() / 2.0f) - hl.M(30.0f), hl.M(60.0f), hl.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        lb5 lb5Var = this.t0;
        l95 l95Var = lb5Var.s4;
        if (lb5Var.M4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = lb5Var.X3.getX();
            float y2 = lb5Var.X3.getY();
            float x3 = lb5Var.X3.getX() + lb5Var.X3.getMeasuredWidth();
            float y3 = lb5Var.X3.getY() + lb5Var.X3.getMeasuredHeight();
            RectF rectF = this.n0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(l95Var.getX(), l95Var.getY(), l95Var.getX() + l95Var.getMeasuredWidth(), l95Var.getY() + l95Var.getMeasuredWidth() + lb5Var.M4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                lb5Var.U0(true);
                return true;
            }
        }
        if (motionEvent.getAction() != 0 || lb5Var.s2 == 0.0f || motionEvent.getY() >= lb5Var.s2 - hl.M(37.0f) || lb5Var.H1.getAlpha() != 0.0f || lb5Var.Y3 || lb5Var.t2 != null || lb5Var.T3.b) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        lb5Var.dismiss();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        lb5 lb5Var = this.t0;
        if (lb5Var.M4 == null || i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        lb5Var.U0(true);
        return true;
    }

    @Override // rqa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        lb5 lb5Var = this.t0;
        View view = lb5Var.A4;
        View view2 = lb5Var.z4;
        u85 u85Var = lb5Var.o1;
        h95 h95Var = lb5Var.T3;
        ua5 ua5Var = lb5Var.J1;
        if (lb5.v5 && this.q0 != lb5Var.y4 && this.r0) {
            f = ua5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.q0 = lb5Var.y4;
        h95Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        h95Var.s = false;
        lb5Var.G1();
        this.r0 = true;
        if (!z2 || ua5Var.getLeft() == f) {
            return;
        }
        float left = f - ua5Var.getLeft();
        ua5Var.setTranslationX(left);
        u85Var.setTranslationX(left);
        view2.setTranslationX(left);
        view.setTranslationX(left);
        ViewPropertyAnimator duration = ua5Var.animate().translationX(0.0f).setDuration(350L);
        v43 v43Var = v43.f;
        duration.setInterpolator(v43Var).start();
        view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(v43Var).start();
        view.animate().translationX(0.0f).setDuration(350L).setInterpolator(v43Var).start();
        u85Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(v43Var).start();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int M;
        int i3;
        int e;
        lb5 lb5Var = this.t0;
        t95 t95Var = lb5Var.z1;
        a95 a95Var = lb5Var.G1;
        LinearLayout linearLayout = lb5Var.u3;
        fa5 fa5Var = lb5Var.H1;
        ud5 ud5Var = lb5Var.g4;
        rb5 rb5Var = lb5Var.h4;
        ue4 ue4Var = lb5Var.R1;
        nqc nqcVar = lb5Var.v1;
        xpa xpaVar = lb5Var.N1;
        View view = lb5Var.Z1;
        View view2 = lb5Var.A4;
        View view3 = lb5Var.z4;
        ArrayList arrayList = lb5Var.R3;
        xpa xpaVar2 = lb5Var.P1;
        r95 r95Var = lb5Var.A1;
        ArrayList arrayList2 = lb5Var.S3;
        ra9 ra9Var = lb5Var.f4;
        h95 h95Var = lb5Var.T3;
        ua5 ua5Var = lb5Var.J1;
        d95 d95Var = lb5Var.e4;
        int size = View.MeasureSpec.getSize(i2);
        this.m0 = true;
        boolean z2 = View.MeasureSpec.getSize(i) > size && !hl.P1();
        LaunchActivity launchActivity = lb5Var.b2;
        if (launchActivity != null && hl.G1(launchActivity)) {
            z2 = lb5.u5;
        }
        View.MeasureSpec.getSize(i);
        h95Var.getClass();
        boolean z3 = hl.P1() && View.MeasureSpec.getSize(i) > size && !lb5Var.j1();
        if (lb5.u5 != z2) {
            lb5.u5 = z2;
            if (nqcVar.getMeasuredWidth() == 0) {
                int i4 = nqcVar.getLayoutParams().width;
            }
            lb5Var.W = false;
            ue4Var.x1(lb5.u5 ? 6 : 2);
            ua5Var.c0();
            d95Var.c0();
            this.p0 = true;
            TextView textView = lb5Var.L1;
            if (textView != null) {
                textView.setVisibility(!lb5.u5 ? 0 : 8);
            }
        }
        if (lb5.v5 != z3) {
            lb5.v5 = z3;
            ra9Var.setVisibility(z3 ? 0 : 8);
            ua5Var.c0();
            d95Var.c0();
            z = true;
            this.p0 = true;
        } else {
            z = true;
        }
        if (this.p0) {
            lb5Var.E0(z);
            lb5Var.I1.f();
            rb5Var.G(ra9Var, false);
            if (lb5.v5) {
                ud5Var.I(ra9Var, false);
            }
            ra9Var.setVisibility(lb5.v5 ? 0 : 8);
            ud5Var.H(ra9Var, lb5.v5 && !h95Var.b, true);
            boolean z4 = lb5.v5;
            lb5Var.F4 = !z4 || h95Var.b;
            boolean z5 = !z4 && h95Var.b;
            rb5Var.F(d95Var, z5);
            d95Var.setVisibility(z5 ? 0 : 8);
            ua5Var.setVisibility((lb5.v5 || !h95Var.b) ? 0 : 8);
            ue4Var.x1(lb5.u5 ? 6 : 2);
            lb5Var.M1(false, false);
            ua5Var.c0();
            d95Var.c0();
            hl.W3(ua5Var);
            this.p0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            h95Var.setIsTablet(lb5.v5);
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ((mc5) arrayList2.get(i5)).j(true);
            }
        }
        int paddingTop = (size - getPaddingTop()) - (lb5Var.j1() ? hl.M(72.0f) : hl.M(245.0f));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) h95Var.getLayoutParams();
        if (lb5.v5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) lb5Var.c2[i6].getLayoutParams();
            if (lb5.v5) {
                layoutParams2.rightMargin = hl.M(328.0f);
            } else {
                layoutParams2.rightMargin = hl.M(8.0f);
            }
        }
        if (ra9Var != null) {
            ((FrameLayout.LayoutParams) ra9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (r95Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) r95Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        int M2 = hl.M(lb5Var.j1() ? 40.0f : 90.0f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ua5Var.getLayoutParams();
        if (lb5.v5) {
            layoutParams3.gravity = lb5Var.y4 ? 5 : 1;
            layoutParams3.width = hl.M(320.0f);
            int M3 = hl.M(4.0f);
            layoutParams3.leftMargin = M3;
            layoutParams3.rightMargin = M3;
            layoutParams3.bottomMargin = M2;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            M = hl.M(60.0f);
            f = 90.0f;
        } else {
            f = 90.0f;
            if (lb5.u5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = hl.M(14.0f);
                layoutParams3.rightMargin = hl.M(90.0f);
                layoutParams3.leftMargin = hl.M(14.0f);
                M = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                M = hl.M(60.0f);
                layoutParams3.bottomMargin = M2;
                layoutParams3.topMargin = hl.M(14.0f) + a.getCurrentActionBarHeight();
                int M4 = hl.M(14.0f);
                layoutParams3.leftMargin = M4;
                layoutParams3.rightMargin = M4;
            }
        }
        if (!lb5.u5 || lb5.v5) {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M2;
            if (lb5.v5) {
                layoutParams4.gravity = lb5Var.y4 ? 85 : 81;
                layoutParams4.width = hl.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M2;
            if (lb5.v5) {
                layoutParams5.gravity = lb5Var.y4 ? 85 : 81;
                layoutParams5.width = hl.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        } else {
            view3.setVisibility(8);
            view2.setVisibility(8);
        }
        if (lb5.u5) {
            d95Var.setPadding(0, hl.M(9.0f), 0, hl.M(9.0f));
        } else {
            d95Var.setPadding(hl.M(9.0f), 0, hl.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) lb5Var.o1.getLayoutParams();
        if (lb5.v5) {
            layoutParams6.width = hl.M(320.0f);
            layoutParams6.height = hl.M(120.0f);
            layoutParams6.gravity = lb5Var.y4 ? 85 : 81;
            layoutParams6.rightMargin = 0;
        } else if (lb5.u5) {
            layoutParams6.width = hl.M(f);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = hl.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (!lb5.u5 || lb5.v5) {
            ((FrameLayout.LayoutParams) fa5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) a95Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        } else {
            ((FrameLayout.LayoutParams) fa5Var.getLayoutParams()).rightMargin = hl.M(f);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = hl.M(f);
            ((FrameLayout.LayoutParams) a95Var.getLayoutParams()).rightMargin = hl.M(f);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = hl.M(f);
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) d95Var.getLayoutParams();
        if (lb5.u5) {
            if (!((e76) d95Var.getLayoutManager()).o) {
                ((e76) d95Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = hl.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = hl.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((e76) d95Var.getLayoutManager()).o) {
                ((e76) d95Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = hl.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = hl.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        t95Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) t95Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (r95Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) r95Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(hl.M(259.0f), (paddingTop / 5) * 3);
        if (lb5.v5) {
            e = 0;
            i3 = 0;
        } else {
            i3 = 0;
            e = uv6.e(8.0f, paddingTop - max, 0);
        }
        if (ua5Var.getPaddingTop() != e || ua5Var.getPaddingBottom() != M) {
            ua5Var.setPadding(i3, e, i3, M);
        }
        if (xpaVar2 != null) {
            int M5 = ((hl.M(60.0f) + (paddingTop - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) xpaVar.getLayoutParams();
            layoutParams9.topMargin = M5 - hl.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) xpaVar2.getLayoutParams();
            layoutParams10.topMargin = hl.M(80.0f) + M5;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) lb5Var.O1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (hl.M(20.0f) + layoutParams10.topMargin <= size - hl.M(231.0f)) {
                    xpaVar.setVisibility(0);
                    xpaVar2.setVisibility(0);
                    layoutParams11.topMargin = M5;
                }
            }
            xpaVar.setVisibility(4);
            xpaVar2.setVisibility(4);
            layoutParams11.topMargin = M5 - hl.M(20.0f);
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ((mc5) arrayList.get(i7)).g(h95Var.b, true);
        }
        this.m0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.o0) {
            this.o0 = measuredHeight;
            lb5Var.U0(false);
        }
        lb5Var.j4.f = getMeasuredWidth();
        lb5Var.P0();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.t0.J && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.m0) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.t0.P1();
    }
}
