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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class kc5 extends psa {
    public boolean q0;
    public final RectF r0;
    public int s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public final HashMap w0;
    public final /* synthetic */ ed5 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc5(ed5 ed5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.x0 = ed5Var;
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
        uf5 uf5Var;
        float f3;
        float measuredWidth;
        float left;
        float[] fArr;
        Path path;
        uf5 uf5Var2;
        ArrayList arrayList;
        HashMap hashMap;
        float x;
        float y;
        float x2;
        float y2;
        boolean z2;
        Shader.TileMode tileMode;
        ed5 ed5Var = this.x0;
        View view = ed5Var.w4;
        ArrayList arrayList2 = ed5Var.N3;
        yd5 yd5Var = ed5Var.R1;
        Paint paint = ed5Var.s2;
        va5 va5Var = ed5Var.a4;
        db5 db5Var = ed5Var.o4;
        za5 za5Var = ed5Var.P3;
        mc5 mc5Var = ed5Var.F1;
        boolean z3 = true;
        if (ed5Var.g4 || ed5Var.r4 || Build.VERSION.SDK_INT < 31 || !canvas.isHardwareAccelerated() || ol.m0) {
            f = 1.0f;
        } else {
            if (ed5Var.C4 == null) {
                ed5Var.C4 = new RenderNode("CallActivity.Blur");
                ed5Var.D4 = psa.getRenderNodeScale();
                ColorMatrix colorMatrix = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                float blurRadius = psa.getBlurRadius();
                RenderNode renderNode = ed5Var.C4;
                f = 1.0f;
                tileMode = Shader.TileMode.DECAL;
                renderNode.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(blurRadius, blurRadius, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix))));
                yd5Var.setBlurRoot(this);
                RenderNode renderNode2 = ed5Var.C4;
                float f4 = ed5Var.D4;
                yd5Var.V0 = renderNode2;
                yd5Var.W0 = f4;
                wc6 wc6Var = ed5Var.g3;
                wc6Var.d = this;
                wc6Var.b = renderNode2;
                wc6Var.c = f4;
            } else {
                f = 1.0f;
            }
            int round = Math.round(getMeasuredWidth() / ed5Var.D4);
            int round2 = Math.round(getMeasuredHeight() / ed5Var.D4);
            ed5Var.g4 = true;
            ed5Var.C4.setPosition(0, 0, round, round2);
            RecordingCanvas beginRecording = ed5Var.C4.beginRecording();
            float f5 = f / ed5Var.D4;
            beginRecording.scale(f5, f5);
            dispatchDraw(beginRecording);
            ed5Var.C4.endRecording();
            ed5Var.g4 = false;
        }
        for (int i = 0; i < mc5Var.getChildCount(); i++) {
            View childAt = mc5Var.getChildAt(i);
            if (childAt instanceof uf5) {
                ((uf5) childAt).setDrawAvatar(true);
            }
            if (!(childAt instanceof ld5)) {
                if (childAt.getMeasuredWidth() != mc5Var.getMeasuredWidth()) {
                    childAt.setTranslationX((mc5Var.getMeasuredWidth() - childAt.getMeasuredWidth()) >> 1);
                } else {
                    childAt.setTranslationX(0.0f);
                }
            }
        }
        if (za5Var.r == null) {
            z = true;
            for (int i2 = 0; i2 < va5Var.getChildCount(); i2++) {
                ((jd5) va5Var.getChildAt(i2)).setProgressToFullscreen(1.0f);
            }
        } else if (va5Var.getVisibility() == 0) {
            HashMap hashMap2 = this.w0;
            hashMap2.clear();
            int i3 = 0;
            while (i3 < mc5Var.getChildCount()) {
                View childAt2 = mc5Var.getChildAt(i3);
                if (childAt2.isAttachedToWindow()) {
                    if (childAt2 instanceof ld5) {
                        mc5Var.getClass();
                        if (RecyclerView.S(childAt2) >= 0) {
                            ld5 ld5Var = (ld5) childAt2;
                            z2 = z3;
                            if (ld5Var.getRenderer() != za5Var.E) {
                                hashMap2.put(ld5Var.getParticipant(), childAt2);
                            }
                        }
                    }
                    z2 = z3;
                    if (childAt2 instanceof uf5) {
                        mc5Var.getClass();
                        if (RecyclerView.S(childAt2) >= 0) {
                            uf5 uf5Var3 = (uf5) childAt2;
                            hashMap2.put(uf5Var3.getParticipant(), uf5Var3);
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
            while (i4 < va5Var.getChildCount()) {
                jd5 jd5Var = (jd5) va5Var.getChildAt(i4);
                View view2 = (View) hashMap2.get(jd5Var.getVideoParticipant());
                if (view2 == null) {
                    view2 = (View) hashMap2.get(jd5Var.getParticipant());
                }
                float f6 = za5Var.c;
                if (!ed5Var.z4.k()) {
                    jd5Var.setAlpha(f);
                }
                if (view2 != null) {
                    if (view2 instanceof ld5) {
                        ld5 ld5Var2 = (ld5) view2;
                        x = (mc5Var.getX() + ld5Var2.getLeft()) - za5Var.getLeft();
                        y = (mc5Var.getY() + ld5Var2.getTop()) - za5Var.getTop();
                        x2 = va5Var.getX() + jd5Var.getLeft();
                        y2 = va5Var.getY() + jd5Var.getTop();
                        hashMap = hashMap2;
                    } else {
                        x = ((mc5Var.getX() + r6.getLeft()) - za5Var.getLeft()) + r6.getAvatarImageView().getLeft() + (r6.getAvatarImageView().getMeasuredWidth() >> 1);
                        y = ((mc5Var.getY() + r6.getTop()) - za5Var.getTop()) + r6.getAvatarImageView().getTop() + (r6.getAvatarImageView().getMeasuredHeight() >> 1);
                        x2 = va5Var.getX() + jd5Var.getLeft() + (jd5Var.getMeasuredWidth() >> 1);
                        hashMap = hashMap2;
                        y2 = va5Var.getY() + jd5Var.getTop() + (jd5Var.getMeasuredHeight() >> 1);
                        ((uf5) view2).setDrawAvatar(false);
                    }
                    float f7 = 1.0f - f6;
                    jd5Var.setTranslationX((x - x2) * f7);
                    jd5Var.setTranslationY((y - y2) * f7);
                    jd5Var.setScaleX(1.0f);
                    jd5Var.setScaleY(1.0f);
                    jd5Var.setProgressToFullscreen(f6);
                } else {
                    hashMap = hashMap2;
                    jd5Var.setScaleX(1.0f);
                    jd5Var.setScaleY(1.0f);
                    jd5Var.setTranslationX(0.0f);
                    jd5Var.setTranslationY(0.0f);
                    jd5Var.setProgressToFullscreen(1.0f);
                    if (jd5Var.getRenderer() == null) {
                        jd5Var.setAlpha(f6);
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
            fe5 fe5Var = (fe5) arrayList2.get(i5);
            mc9 mc9Var = ed5Var.b4;
            be5 be5Var = fe5Var.a;
            if (!fe5Var.h && !fe5Var.f && !fe5Var.P) {
                fe5Var.y0 = false;
                float f8 = za5Var.c;
                if (fe5Var.r || fe5Var.b) {
                    arrayList = arrayList2;
                    ld5 ld5Var3 = fe5Var.c;
                    if (ld5Var3 == null && fe5Var.e == null) {
                        fe5Var.setTranslationX(0.0f);
                        fe5Var.setTranslationY(0.0f);
                    } else {
                        ld5 ld5Var4 = fe5Var.e;
                        if (ld5Var4 != null) {
                            ld5Var3 = ld5Var4;
                        } else {
                            mc9Var = mc5Var;
                        }
                        float x3 = ((mc9Var.getX() + ld5Var3.getX()) - fe5Var.getLeft()) - za5Var.getLeft();
                        float y3 = ((mc9Var.getY() + (ld5Var3.getY() + ol.M(2.0f))) - fe5Var.getTop()) - za5Var.getTop();
                        float f9 = 1.0f - f8;
                        float f10 = f8 * 0.0f;
                        fe5Var.setTranslationX((x3 * f9) + f10);
                        fe5Var.setTranslationY((y3 * f9) + f10);
                    }
                    be5Var.setRoundCorners(ol.M(8.0f));
                    jd5 jd5Var2 = fe5Var.d;
                    if (jd5Var2 != null) {
                        jd5Var2.setAlpha(f8);
                    }
                    if (!fe5Var.b && fe5Var.c == null && fe5Var.e == null) {
                        fe5Var.setAlpha(f8);
                    } else if (!fe5Var.F) {
                        fe5Var.setAlpha(1.0f);
                    }
                } else {
                    jd5 jd5Var3 = fe5Var.d;
                    if (jd5Var3 != null) {
                        va5Var.getClass();
                        if (RecyclerView.S(jd5Var3) == -1 ? z : false) {
                            fe5Var.setAlpha(fe5Var.d.getAlpha());
                        } else if (fe5Var.c == null) {
                            if (fe5Var.w && !fe5Var.F) {
                                fe5Var.setAlpha(f8);
                            }
                            fe5Var.d.setAlpha(f8);
                            f8 = 1.0f;
                        } else {
                            fe5Var.d.setAlpha(1.0f);
                            if (fe5Var.w && !fe5Var.F) {
                                fe5Var.setAlpha(1.0f);
                            }
                        }
                        fe5Var.setTranslationX((va5Var.getX() + fe5Var.d.getX()) - fe5Var.getLeft());
                        float f11 = 1.0f - f8;
                        fe5Var.setTranslationY((va5Var.getY() + (fe5Var.d.getY() + (ol.M(2.0f) * f11))) - fe5Var.getTop());
                        be5Var.setRoundCorners((ol.M(8.0f) * f11) + (ol.M(13.0f) * f8));
                    } else {
                        ld5 ld5Var5 = fe5Var.c;
                        if (ld5Var5 != null || fe5Var.e != null) {
                            ld5 ld5Var6 = fe5Var.e;
                            if (ld5Var6 == null) {
                                mc9Var = mc5Var;
                            } else if (ld5Var5 != null) {
                                arrayList = arrayList2;
                                if (!ed5.r5 || fe5Var.y.b) {
                                    mc9Var = mc5Var;
                                } else {
                                    ld5Var5 = ld5Var6;
                                }
                                fe5Var.setTranslationX(((mc9Var.getX() + ld5Var5.getX()) - fe5Var.getLeft()) - za5Var.getLeft());
                                fe5Var.setTranslationY(((mc9Var.getY() + (ld5Var5.getY() + ol.M(2.0f))) - fe5Var.getTop()) - za5Var.getTop());
                                be5Var.setRoundCorners(ol.M(8.0f));
                                if (fe5Var.w && !fe5Var.F) {
                                    if (ed5.r5) {
                                        fe5Var.y0 = z;
                                        fe5Var.setAlpha(ld5Var5.getAlpha() * (1.0f - f8));
                                    } else if (fe5Var.c != null && fe5Var.e == null) {
                                        fe5Var.setAlpha(ld5Var5.getAlpha() * f8);
                                    }
                                }
                            } else {
                                ld5Var5 = ld5Var6;
                            }
                            arrayList = arrayList2;
                            fe5Var.setTranslationX(((mc9Var.getX() + ld5Var5.getX()) - fe5Var.getLeft()) - za5Var.getLeft());
                            fe5Var.setTranslationY(((mc9Var.getY() + (ld5Var5.getY() + ol.M(2.0f))) - fe5Var.getTop()) - za5Var.getTop());
                            be5Var.setRoundCorners(ol.M(8.0f));
                            if (fe5Var.w) {
                                if (ed5.r5) {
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
        boolean z4 = ed5.r5;
        View view3 = ed5Var.v4;
        if (z4) {
            f2 = 1.0f;
            view3.setAlpha(1.0f);
            view.setAlpha(1.0f);
        } else {
            f2 = 1.0f;
            view3.setAlpha(1.0f - za5Var.c);
            view.setAlpha(1.0f - za5Var.c);
        }
        if (za5Var.M0) {
            mc5Var.setAlpha(f2 - za5Var.c);
        } else {
            mc5Var.setAlpha(f2);
        }
        super.dispatchDraw(canvas);
        if (ed5Var.r4) {
            return;
        }
        boolean z5 = ed5Var.U3;
        uf5 uf5Var4 = ed5Var.I4;
        RectF rectF = this.r0;
        if (!z5) {
            if (uf5Var4 != null) {
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ed5Var.H4);
                float y4 = mc5Var.getY();
                mc5Var.getY();
                mc5Var.getMeasuredHeight();
                if (!ed5Var.M4) {
                    if (ed5Var.L4 == null) {
                        fe5 fe5Var2 = ed5Var.K4;
                        if (fe5Var2 == null || !fe5Var2.w) {
                            return;
                        }
                        canvas.save();
                        canvas.translate(za5Var.getX() + ed5Var.K4.getX(), za5Var.getY() + ed5Var.K4.getY());
                        ed5Var.K4.draw(canvas);
                        canvas.restore();
                        return;
                    }
                    canvas.save();
                    canvas.translate(za5Var.getX() + va5Var.getX() + ed5Var.L4.getX(), za5Var.getY() + va5Var.getY() + ed5Var.L4.getY());
                    if (ed5Var.L4.getRenderer() == null || !ed5Var.L4.getRenderer().w || ed5Var.L4.getRenderer().b) {
                        ed5Var.L4.draw(canvas);
                    } else {
                        ed5Var.L4.getRenderer().draw(canvas);
                    }
                    ed5Var.L4.c(canvas);
                    canvas.restore();
                    return;
                }
                int childCount = mc5Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt3 = mc5Var.getChildAt(i6);
                    if (childAt3 == ed5Var.I4) {
                        float max = Math.max(mc5Var.getLeft(), childAt3.getX() + mc5Var.getLeft());
                        float max2 = Math.max(y4, childAt3.getY() + mc5Var.getY());
                        float min = Math.min(mc5Var.getRight(), childAt3.getX() + mc5Var.getLeft() + childAt3.getMeasuredWidth());
                        float min2 = Math.min(mc5Var.getY() + mc5Var.getMeasuredHeight(), childAt3.getY() + mc5Var.getY() + ed5Var.I4.getClipHeight());
                        if (max2 < min2) {
                            if (childAt3.getAlpha() != 1.0f) {
                                canvas2 = canvas;
                                canvas2.saveLayerAlpha(max, max2, min, min2, (int) (childAt3.getAlpha() * 255.0f), 31);
                            } else {
                                canvas2 = canvas;
                                canvas2.save();
                            }
                            canvas2.clipRect(max, max2, min, getMeasuredHeight());
                            canvas2.translate(childAt3.getX() + mc5Var.getLeft(), childAt3.getY() + mc5Var.getY());
                            float alpha = ed5Var.H4.getAlpha() / 100.0f;
                            rectF.set(0.0f, 0.0f, childAt3.getMeasuredWidth(), (int) (((ed5Var.I4.getClipHeight() - ed5Var.I4.getMeasuredHeight()) * (1.0f - j63.g.getInterpolation(1.0f - alpha))) + ed5Var.I4.getMeasuredHeight()));
                            uf5 uf5Var5 = ed5Var.I4;
                            paint.getColor();
                            ura[] uraVarArr = uf5Var5.d;
                            if (TextUtils.isEmpty(uraVarArr[4].getText())) {
                                alpha = 0.0f;
                            }
                            uraVarArr[4].setFullAlpha(alpha);
                            uraVarArr[4].h(0, 0);
                            uf5Var5.invalidate();
                            canvas2.drawRoundRect(rectF, ol.M(13.0f), ol.M(13.0f), paint);
                            childAt3.draw(canvas2);
                            canvas2.restore();
                        }
                    }
                }
                return;
            }
            return;
        }
        if (uf5Var4 != null) {
            if (ed5Var.V3) {
                canvas3 = canvas;
            } else {
                canvas3 = canvas;
                canvas3.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ed5Var.H4);
            }
            float y5 = mc5Var.getY();
            float[] fArr2 = new float[8];
            Path path2 = new Path();
            int childCount2 = mc5Var.getChildCount();
            float y6 = mc5Var.getY() + mc5Var.getMeasuredHeight();
            if (ed5Var.M4) {
                int i7 = 0;
                while (true) {
                    if (i7 >= childCount2) {
                        uf5Var = null;
                        break;
                    }
                    View childAt4 = mc5Var.getChildAt(i7);
                    uf5Var = ed5Var.I4;
                    if (childAt4 == uf5Var) {
                        break;
                    } else {
                        i7++;
                    }
                }
            } else {
                uf5Var = ed5Var.I4;
            }
            if (uf5Var != null && y5 < y6) {
                canvas3.save();
                if (ed5Var.L4 == null) {
                    f3 = 255.0f;
                    canvas3.clipRect(0.0f, (1.0f - ed5Var.S3) * y5, getMeasuredWidth(), (getMeasuredHeight() * ed5Var.S3) + ((1.0f - ed5Var.S3) * y6));
                } else {
                    f3 = 255.0f;
                }
                if (ed5Var.M4) {
                    measuredWidth = ((db5Var.getMeasuredWidth() + db5Var.getTop()) * ed5Var.S3) + ((1.0f - ed5Var.S3) * (uf5Var.getY() + mc5Var.getY()));
                    left = (db5Var.getLeft() * ed5Var.S3) + ((1.0f - ed5Var.S3) * (uf5Var.getX() + mc5Var.getLeft()));
                } else {
                    measuredWidth = db5Var.getMeasuredWidth() + db5Var.getTop();
                    left = db5Var.getLeft();
                }
                float f12 = measuredWidth;
                canvas3.translate(left, f12);
                if (ed5Var.M4) {
                    fArr = fArr2;
                    path = path2;
                    uf5Var2 = uf5Var;
                    canvas3.save();
                } else {
                    fArr = fArr2;
                    uf5Var2 = uf5Var;
                    path = path2;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, uf5Var.getMeasuredWidth(), uf5Var.getClipHeight(), (int) (ed5Var.S3 * f3), 31);
                }
                float clipHeight = (int) (((uf5Var2.getClipHeight() - uf5Var2.getMeasuredHeight()) * (1.0f - j63.g.getInterpolation(1.0f - ed5Var.S3))) + uf5Var2.getMeasuredHeight());
                rectF.set(0.0f, 0.0f, uf5Var2.getMeasuredWidth(), clipHeight);
                uf5 uf5Var6 = uf5Var2;
                uf5Var6.setProgressToAvatarPreview(ed5Var.M4 ? ed5Var.S3 : 1.0f);
                for (int i8 = 0; i8 < 4; i8++) {
                    fArr[i8] = (1.0f - ed5Var.S3) * ol.M(13.0f);
                    fArr[i8 + 4] = ol.M(13.0f);
                }
                path.reset();
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                path.close();
                canvas3.drawPath(path, paint);
                uf5Var6.draw(canvas3);
                canvas3.restore();
                canvas3.restore();
                if (ed5Var.T3 != null) {
                    float f13 = f12 + clipHeight;
                    float measuredWidth2 = (getMeasuredWidth() - ed5Var.T3.getMeasuredWidth()) - ol.M(14.0f);
                    if (ed5Var.S3 != 1.0f) {
                        canvas3.saveLayerAlpha(measuredWidth2, f13, ed5Var.T3.getMeasuredWidth() + measuredWidth2, ed5Var.T3.getMeasuredHeight() + f13, (int) (ed5Var.S3 * f3), 31);
                    } else {
                        canvas3.save();
                    }
                    ed5Var.T3.setTranslationX(measuredWidth2 - r4.getLeft());
                    ed5Var.T3.setTranslationY(f13 - r4.getTop());
                    float f14 = (ed5Var.S3 * 0.2f) + 0.8f;
                    canvas3.scale(f14, f14, (ed5Var.T3.getMeasuredWidth() / 2.0f) + measuredWidth2, f13);
                    canvas3.translate(measuredWidth2, f13);
                    ed5Var.T3.draw(canvas3);
                    canvas3.restore();
                }
            }
            if (ed5Var.R3.n) {
                return;
            }
            canvas3.save();
            if (ed5Var.M4 && ed5Var.L4 == null) {
                canvas3.clipRect(0.0f, (1.0f - ed5Var.S3) * y5, getMeasuredWidth(), (getMeasuredHeight() * ed5Var.S3) + ((1.0f - ed5Var.S3) * y6));
            }
            canvas3.scale(db5Var.getScaleX(), db5Var.getScaleY(), db5Var.getX(), db5Var.getY());
            canvas3.translate(db5Var.getX(), db5Var.getY());
            db5Var.draw(canvas3);
            canvas3.restore();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ed5 ed5Var = this.x0;
        ma5 ma5Var = ed5Var.k1;
        va5 va5Var = ed5Var.a4;
        mc5 mc5Var = ed5Var.F1;
        za5 za5Var = ed5Var.P3;
        if (ed5Var.g4) {
            if (view == mc5Var) {
                int childCount = mc5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = mc5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == za5Var || view == ma5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (ed5.r5 || za5Var.c != 1.0f || (view != ed5Var.D1 && view != ed5Var.V1 && view != ed5Var.C1 && view != ed5Var.T2 && view != ed5Var.q3)) {
            if (ed5Var.r4 && view == za5Var) {
                canvas.save();
                canvas.translate(va5Var.getX() + za5Var.getX(), va5Var.getY() + za5Var.getY());
                va5Var.draw(canvas);
                canvas.restore();
                return true;
            }
            if (view != ed5Var.o4 && view != ed5Var.T3 && view != ed5Var.I4 && (!ed5Var.Z3 || !ed5Var.V3 || (view != mc5Var && view != ma5Var && view != ed5Var.R1 && view != ed5Var.g3))) {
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
        int M = ol.M(74.0f);
        ed5 ed5Var = this.x0;
        ImageReceiver imageReceiver = ed5Var.O1;
        Drawable drawable = ed5Var.U1;
        za5 za5Var = ed5Var.P3;
        float f2 = ed5Var.o2 - M;
        int M2 = ol.M(15.0f) + getMeasuredHeight();
        int i = ed5Var.r0;
        int i2 = M2 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - ed5Var.r0) / ((M - ed5Var.r0) - ol.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - r2) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        ed5Var.J1();
        if (za5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                xtb.s0.setColor(ed5Var.K3);
                float f3 = ed5Var.s0;
                float f4 = ed5Var.r0 + paddingTop;
                float measuredWidth = getMeasuredWidth() - ed5Var.s0;
                float M3 = ed5Var.r0 + paddingTop + ol.M(24.0f);
                RectF rectF = this.r0;
                rectF.set(f3, f4, measuredWidth, M3);
                canvas.drawRoundRect(rectF, ol.M(12.0f) * f, ol.M(12.0f) * f, xtb.s0);
            }
            xtb.s0.setColor(Color.argb((int) (ed5Var.D1.getAlpha() * 255.0f), (int) (Color.red(ed5Var.K3) * 0.8f), (int) (Color.green(ed5Var.K3) * 0.8f), (int) (Color.blue(ed5Var.K3) * 0.8f)));
            canvas.drawRect(ed5Var.s0, 0.0f, getMeasuredWidth() - ed5Var.s0, (int) (ed5Var.f0 * 1.0f), xtb.s0);
            vb5 vb5Var = ed5Var.p2;
            if (vb5Var != null) {
                xtb.s0.setColor(vb5Var.getBackgroundColor());
                canvas.drawRect(ed5Var.s0, 0.0f, getMeasuredWidth() - ed5Var.s0, (int) (ed5Var.f0 * 1.0f), xtb.s0);
            }
        }
        if (za5Var.c != 0.0f) {
            xtb.s0.setColor(lo2.o(xtb.w0(null, xtb.Xg, false), (int) (za5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), xtb.s0);
        }
        imageReceiver.i0((getMeasuredWidth() / 2.0f) - ol.M(30.0f), (getMeasuredHeight() / 2.0f) - ol.M(30.0f), ol.M(60.0f), ol.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ed5 ed5Var = this.x0;
        db5 db5Var = ed5Var.o4;
        if (ed5Var.I4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = ed5Var.T3.getX();
            float y2 = ed5Var.T3.getY();
            float x3 = ed5Var.T3.getX() + ed5Var.T3.getMeasuredWidth();
            float y3 = ed5Var.T3.getY() + ed5Var.T3.getMeasuredHeight();
            RectF rectF = this.r0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(db5Var.getX(), db5Var.getY(), db5Var.getX() + db5Var.getMeasuredWidth(), db5Var.getY() + db5Var.getMeasuredWidth() + ed5Var.I4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                ed5Var.O0(true);
                return true;
            }
        }
        if (motionEvent.getAction() != 0 || ed5Var.o2 == 0.0f || motionEvent.getY() >= ed5Var.o2 - ol.M(37.0f) || ed5Var.D1.getAlpha() != 0.0f || ed5Var.U3 || ed5Var.p2 != null || ed5Var.P3.b) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        ed5Var.dismiss();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ed5 ed5Var = this.x0;
        if (ed5Var.I4 == null || i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        ed5Var.O0(true);
        return true;
    }

    @Override // psa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        ed5 ed5Var = this.x0;
        View view = ed5Var.w4;
        View view2 = ed5Var.v4;
        ma5 ma5Var = ed5Var.k1;
        za5 za5Var = ed5Var.P3;
        mc5 mc5Var = ed5Var.F1;
        if (ed5.r5 && this.u0 != ed5Var.u4 && this.v0) {
            f = mc5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.u0 = ed5Var.u4;
        za5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        za5Var.s = false;
        ed5Var.A1();
        this.v0 = true;
        if (!z2 || mc5Var.getLeft() == f) {
            return;
        }
        float left = f - mc5Var.getLeft();
        mc5Var.setTranslationX(left);
        ma5Var.setTranslationX(left);
        view2.setTranslationX(left);
        view.setTranslationX(left);
        ViewPropertyAnimator duration = mc5Var.animate().translationX(0.0f).setDuration(350L);
        j63 j63Var = j63.f;
        duration.setInterpolator(j63Var).start();
        view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(j63Var).start();
        view.animate().translationX(0.0f).setDuration(350L).setInterpolator(j63Var).start();
        ma5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(j63Var).start();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int M;
        int i3;
        int e;
        ed5 ed5Var = this.x0;
        lb5 lb5Var = ed5Var.v1;
        sa5 sa5Var = ed5Var.C1;
        LinearLayout linearLayout = ed5Var.q3;
        xb5 xb5Var = ed5Var.D1;
        nf5 nf5Var = ed5Var.c4;
        kd5 kd5Var = ed5Var.d4;
        lg4 lg4Var = ed5Var.N1;
        nsc nscVar = ed5Var.r1;
        ura uraVar = ed5Var.J1;
        View view = ed5Var.V1;
        View view2 = ed5Var.w4;
        View view3 = ed5Var.v4;
        ArrayList arrayList = ed5Var.N3;
        ura uraVar2 = ed5Var.L1;
        jb5 jb5Var = ed5Var.w1;
        ArrayList arrayList2 = ed5Var.O3;
        mc9 mc9Var = ed5Var.b4;
        za5 za5Var = ed5Var.P3;
        mc5 mc5Var = ed5Var.F1;
        va5 va5Var = ed5Var.a4;
        int size = View.MeasureSpec.getSize(i2);
        this.q0 = true;
        boolean z2 = View.MeasureSpec.getSize(i) > size && !ol.P1();
        LaunchActivity launchActivity = ed5Var.X1;
        if (launchActivity != null && ol.G1(launchActivity)) {
            z2 = ed5.q5;
        }
        View.MeasureSpec.getSize(i);
        za5Var.getClass();
        boolean z3 = ol.P1() && View.MeasureSpec.getSize(i) > size && !ed5Var.d1();
        if (ed5.q5 != z2) {
            ed5.q5 = z2;
            if (nscVar.getMeasuredWidth() == 0) {
                int i4 = nscVar.getLayoutParams().width;
            }
            ed5Var.V = false;
            lg4Var.x1(ed5.q5 ? 6 : 2);
            mc5Var.c0();
            va5Var.c0();
            this.t0 = true;
            TextView textView = ed5Var.H1;
            if (textView != null) {
                textView.setVisibility(!ed5.q5 ? 0 : 8);
            }
        }
        if (ed5.r5 != z3) {
            ed5.r5 = z3;
            mc9Var.setVisibility(z3 ? 0 : 8);
            mc5Var.c0();
            va5Var.c0();
            z = true;
            this.t0 = true;
        } else {
            z = true;
        }
        if (this.t0) {
            ed5Var.y0(z);
            ed5Var.E1.f();
            kd5Var.G(mc9Var, false);
            if (ed5.r5) {
                nf5Var.I(mc9Var, false);
            }
            mc9Var.setVisibility(ed5.r5 ? 0 : 8);
            nf5Var.H(mc9Var, ed5.r5 && !za5Var.b, true);
            boolean z4 = ed5.r5;
            ed5Var.B4 = !z4 || za5Var.b;
            boolean z5 = !z4 && za5Var.b;
            kd5Var.F(va5Var, z5);
            va5Var.setVisibility(z5 ? 0 : 8);
            mc5Var.setVisibility((ed5.r5 || !za5Var.b) ? 0 : 8);
            lg4Var.x1(ed5.q5 ? 6 : 2);
            ed5Var.G1(false, false);
            mc5Var.c0();
            va5Var.c0();
            ol.W3(mc5Var);
            this.t0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            za5Var.setIsTablet(ed5.r5);
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ((fe5) arrayList2.get(i5)).j(true);
            }
        }
        int paddingTop = (size - getPaddingTop()) - (ed5Var.d1() ? ol.M(72.0f) : ol.M(245.0f));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) za5Var.getLayoutParams();
        if (ed5.r5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ed5Var.Y1[i6].getLayoutParams();
            if (ed5.r5) {
                layoutParams2.rightMargin = ol.M(328.0f);
            } else {
                layoutParams2.rightMargin = ol.M(8.0f);
            }
        }
        if (mc9Var != null) {
            ((FrameLayout.LayoutParams) mc9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (jb5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) jb5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        int M2 = ol.M(ed5Var.d1() ? 40.0f : 90.0f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) mc5Var.getLayoutParams();
        if (ed5.r5) {
            layoutParams3.gravity = ed5Var.u4 ? 5 : 1;
            layoutParams3.width = ol.M(320.0f);
            int M3 = ol.M(4.0f);
            layoutParams3.leftMargin = M3;
            layoutParams3.rightMargin = M3;
            layoutParams3.bottomMargin = M2;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            M = ol.M(60.0f);
            f = 90.0f;
        } else {
            f = 90.0f;
            if (ed5.q5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = ol.M(14.0f);
                layoutParams3.rightMargin = ol.M(90.0f);
                layoutParams3.leftMargin = ol.M(14.0f);
                M = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                M = ol.M(60.0f);
                layoutParams3.bottomMargin = M2;
                layoutParams3.topMargin = ol.M(14.0f) + a.getCurrentActionBarHeight();
                int M4 = ol.M(14.0f);
                layoutParams3.leftMargin = M4;
                layoutParams3.rightMargin = M4;
            }
        }
        if (!ed5.q5 || ed5.r5) {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M2;
            if (ed5.r5) {
                layoutParams4.gravity = ed5Var.u4 ? 85 : 81;
                layoutParams4.width = ol.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M2;
            if (ed5.r5) {
                layoutParams5.gravity = ed5Var.u4 ? 85 : 81;
                layoutParams5.width = ol.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        } else {
            view3.setVisibility(8);
            view2.setVisibility(8);
        }
        if (ed5.q5) {
            va5Var.setPadding(0, ol.M(9.0f), 0, ol.M(9.0f));
        } else {
            va5Var.setPadding(ol.M(9.0f), 0, ol.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) ed5Var.k1.getLayoutParams();
        if (ed5.r5) {
            layoutParams6.width = ol.M(320.0f);
            layoutParams6.height = ol.M(120.0f);
            layoutParams6.gravity = ed5Var.u4 ? 85 : 81;
            layoutParams6.rightMargin = 0;
        } else if (ed5.q5) {
            layoutParams6.width = ol.M(f);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = ol.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (!ed5.q5 || ed5.r5) {
            ((FrameLayout.LayoutParams) xb5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) sa5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        } else {
            ((FrameLayout.LayoutParams) xb5Var.getLayoutParams()).rightMargin = ol.M(f);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = ol.M(f);
            ((FrameLayout.LayoutParams) sa5Var.getLayoutParams()).rightMargin = ol.M(f);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = ol.M(f);
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) va5Var.getLayoutParams();
        if (ed5.q5) {
            if (!((v86) va5Var.getLayoutManager()).o) {
                ((v86) va5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = ol.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = ol.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((v86) va5Var.getLayoutManager()).o) {
                ((v86) va5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = ol.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = ol.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        lb5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) lb5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (jb5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) jb5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(ol.M(259.0f), (paddingTop / 5) * 3);
        if (ed5.r5) {
            e = 0;
            i3 = 0;
        } else {
            i3 = 0;
            e = ny6.e(8.0f, paddingTop - max, 0);
        }
        if (mc5Var.getPaddingTop() != e || mc5Var.getPaddingBottom() != M) {
            mc5Var.setPadding(i3, e, i3, M);
        }
        if (uraVar2 != null) {
            int M5 = ((ol.M(60.0f) + (paddingTop - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) uraVar.getLayoutParams();
            layoutParams9.topMargin = M5 - ol.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) uraVar2.getLayoutParams();
            layoutParams10.topMargin = ol.M(80.0f) + M5;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) ed5Var.K1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (ol.M(20.0f) + layoutParams10.topMargin <= size - ol.M(231.0f)) {
                    uraVar.setVisibility(0);
                    uraVar2.setVisibility(0);
                    layoutParams11.topMargin = M5;
                }
            }
            uraVar.setVisibility(4);
            uraVar2.setVisibility(4);
            layoutParams11.topMargin = M5 - ol.M(20.0f);
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ((fe5) arrayList.get(i7)).g(za5Var.b, true);
        }
        this.q0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.s0) {
            this.s0 = measuredHeight;
            ed5Var.O0(false);
        }
        ed5Var.f4.f = getMeasuredWidth();
        ed5Var.J0();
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
