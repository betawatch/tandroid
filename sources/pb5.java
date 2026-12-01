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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class pb5 extends wra {
    public boolean m0;
    public final RectF n0;
    public int o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public final HashMap s0;
    public final /* synthetic */ jc5 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb5(jc5 jc5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.t0 = jc5Var;
        this.m0 = false;
        this.n0 = new RectF();
        this.s0 = new HashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03f1  */
    @Override // wra, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        boolean z;
        float f2;
        Canvas canvas2;
        Canvas canvas3;
        ze5 ze5Var;
        float f3;
        float measuredWidth;
        float left;
        float[] fArr;
        Path path;
        ze5 ze5Var2;
        ArrayList arrayList;
        HashMap hashMap;
        float x;
        float y;
        float x2;
        float y2;
        boolean z2;
        Shader.TileMode tileMode;
        jc5 jc5Var = this.t0;
        View view = jc5Var.w4;
        ArrayList arrayList2 = jc5Var.N3;
        dd5 dd5Var = jc5Var.R1;
        Paint paint = jc5Var.s2;
        aa5 aa5Var = jc5Var.a4;
        ia5 ia5Var = jc5Var.o4;
        ea5 ea5Var = jc5Var.P3;
        rb5 rb5Var = jc5Var.F1;
        boolean z3 = true;
        if (jc5Var.g4 || jc5Var.r4 || Build.VERSION.SDK_INT < 31 || !canvas.isHardwareAccelerated() || gl.m0) {
            f = 1.0f;
        } else {
            if (jc5Var.C4 == null) {
                jc5Var.C4 = new RenderNode("CallActivity.Blur");
                jc5Var.D4 = wra.getRenderNodeScale();
                ColorMatrix colorMatrix = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                float blurRadius = wra.getBlurRadius();
                RenderNode renderNode = jc5Var.C4;
                f = 1.0f;
                tileMode = Shader.TileMode.DECAL;
                renderNode.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(blurRadius, blurRadius, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix))));
                dd5Var.setBlurRoot(this);
                RenderNode renderNode2 = jc5Var.C4;
                float f4 = jc5Var.D4;
                dd5Var.V0 = renderNode2;
                dd5Var.W0 = f4;
                bc6 bc6Var = jc5Var.g3;
                bc6Var.d = this;
                bc6Var.b = renderNode2;
                bc6Var.c = f4;
            } else {
                f = 1.0f;
            }
            int round = Math.round(getMeasuredWidth() / jc5Var.D4);
            int round2 = Math.round(getMeasuredHeight() / jc5Var.D4);
            jc5Var.g4 = true;
            jc5Var.C4.setPosition(0, 0, round, round2);
            RecordingCanvas beginRecording = jc5Var.C4.beginRecording();
            float f5 = f / jc5Var.D4;
            beginRecording.scale(f5, f5);
            dispatchDraw(beginRecording);
            jc5Var.C4.endRecording();
            jc5Var.g4 = false;
        }
        for (int i = 0; i < rb5Var.getChildCount(); i++) {
            View childAt = rb5Var.getChildAt(i);
            if (childAt instanceof ze5) {
                ((ze5) childAt).setDrawAvatar(true);
            }
            if (!(childAt instanceof qc5)) {
                if (childAt.getMeasuredWidth() != rb5Var.getMeasuredWidth()) {
                    childAt.setTranslationX((rb5Var.getMeasuredWidth() - childAt.getMeasuredWidth()) >> 1);
                } else {
                    childAt.setTranslationX(0.0f);
                }
            }
        }
        if (ea5Var.r == null) {
            z = true;
            for (int i2 = 0; i2 < aa5Var.getChildCount(); i2++) {
                ((oc5) aa5Var.getChildAt(i2)).setProgressToFullscreen(1.0f);
            }
        } else if (aa5Var.getVisibility() == 0) {
            HashMap hashMap2 = this.s0;
            hashMap2.clear();
            int i3 = 0;
            while (i3 < rb5Var.getChildCount()) {
                View childAt2 = rb5Var.getChildAt(i3);
                if (childAt2.isAttachedToWindow()) {
                    if (childAt2 instanceof qc5) {
                        rb5Var.getClass();
                        if (RecyclerView.S(childAt2) >= 0) {
                            qc5 qc5Var = (qc5) childAt2;
                            z2 = z3;
                            if (qc5Var.getRenderer() != ea5Var.E) {
                                hashMap2.put(qc5Var.getParticipant(), childAt2);
                            }
                        }
                    }
                    z2 = z3;
                    if (childAt2 instanceof ze5) {
                        rb5Var.getClass();
                        if (RecyclerView.S(childAt2) >= 0) {
                            ze5 ze5Var3 = (ze5) childAt2;
                            hashMap2.put(ze5Var3.getParticipant(), ze5Var3);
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
            while (i4 < aa5Var.getChildCount()) {
                oc5 oc5Var = (oc5) aa5Var.getChildAt(i4);
                View view2 = (View) hashMap2.get(oc5Var.getVideoParticipant());
                if (view2 == null) {
                    view2 = (View) hashMap2.get(oc5Var.getParticipant());
                }
                float f6 = ea5Var.c;
                if (!jc5Var.z4.k()) {
                    oc5Var.setAlpha(f);
                }
                if (view2 != null) {
                    if (view2 instanceof qc5) {
                        qc5 qc5Var2 = (qc5) view2;
                        x = (rb5Var.getX() + qc5Var2.getLeft()) - ea5Var.getLeft();
                        y = (rb5Var.getY() + qc5Var2.getTop()) - ea5Var.getTop();
                        x2 = aa5Var.getX() + oc5Var.getLeft();
                        y2 = aa5Var.getY() + oc5Var.getTop();
                        hashMap = hashMap2;
                    } else {
                        x = ((rb5Var.getX() + r6.getLeft()) - ea5Var.getLeft()) + r6.getAvatarImageView().getLeft() + (r6.getAvatarImageView().getMeasuredWidth() >> 1);
                        y = ((rb5Var.getY() + r6.getTop()) - ea5Var.getTop()) + r6.getAvatarImageView().getTop() + (r6.getAvatarImageView().getMeasuredHeight() >> 1);
                        x2 = aa5Var.getX() + oc5Var.getLeft() + (oc5Var.getMeasuredWidth() >> 1);
                        hashMap = hashMap2;
                        y2 = aa5Var.getY() + oc5Var.getTop() + (oc5Var.getMeasuredHeight() >> 1);
                        ((ze5) view2).setDrawAvatar(false);
                    }
                    float f7 = 1.0f - f6;
                    oc5Var.setTranslationX((x - x2) * f7);
                    oc5Var.setTranslationY((y - y2) * f7);
                    oc5Var.setScaleX(1.0f);
                    oc5Var.setScaleY(1.0f);
                    oc5Var.setProgressToFullscreen(f6);
                } else {
                    hashMap = hashMap2;
                    oc5Var.setScaleX(1.0f);
                    oc5Var.setScaleY(1.0f);
                    oc5Var.setTranslationX(0.0f);
                    oc5Var.setTranslationY(0.0f);
                    oc5Var.setProgressToFullscreen(1.0f);
                    if (oc5Var.getRenderer() == null) {
                        oc5Var.setAlpha(f6);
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
            kd5 kd5Var = (kd5) arrayList2.get(i5);
            ub9 ub9Var = jc5Var.b4;
            gd5 gd5Var = kd5Var.a;
            if (!kd5Var.h && !kd5Var.f && !kd5Var.P) {
                kd5Var.y0 = false;
                float f8 = ea5Var.c;
                if (kd5Var.r || kd5Var.b) {
                    arrayList = arrayList2;
                    qc5 qc5Var3 = kd5Var.c;
                    if (qc5Var3 == null && kd5Var.e == null) {
                        kd5Var.setTranslationX(0.0f);
                        kd5Var.setTranslationY(0.0f);
                    } else {
                        qc5 qc5Var4 = kd5Var.e;
                        if (qc5Var4 != null) {
                            qc5Var3 = qc5Var4;
                        } else {
                            ub9Var = rb5Var;
                        }
                        float x3 = ((ub9Var.getX() + qc5Var3.getX()) - kd5Var.getLeft()) - ea5Var.getLeft();
                        float y3 = ((ub9Var.getY() + (qc5Var3.getY() + gl.M(2.0f))) - kd5Var.getTop()) - ea5Var.getTop();
                        float f9 = 1.0f - f8;
                        float f10 = f8 * 0.0f;
                        kd5Var.setTranslationX((x3 * f9) + f10);
                        kd5Var.setTranslationY((y3 * f9) + f10);
                    }
                    gd5Var.setRoundCorners(gl.M(8.0f));
                    oc5 oc5Var2 = kd5Var.d;
                    if (oc5Var2 != null) {
                        oc5Var2.setAlpha(f8);
                    }
                    if (!kd5Var.b && kd5Var.c == null && kd5Var.e == null) {
                        kd5Var.setAlpha(f8);
                    } else if (!kd5Var.F) {
                        kd5Var.setAlpha(1.0f);
                    }
                } else {
                    oc5 oc5Var3 = kd5Var.d;
                    if (oc5Var3 != null) {
                        aa5Var.getClass();
                        if (RecyclerView.S(oc5Var3) == -1 ? z : false) {
                            kd5Var.setAlpha(kd5Var.d.getAlpha());
                        } else if (kd5Var.c == null) {
                            if (kd5Var.w && !kd5Var.F) {
                                kd5Var.setAlpha(f8);
                            }
                            kd5Var.d.setAlpha(f8);
                            f8 = 1.0f;
                        } else {
                            kd5Var.d.setAlpha(1.0f);
                            if (kd5Var.w && !kd5Var.F) {
                                kd5Var.setAlpha(1.0f);
                            }
                        }
                        kd5Var.setTranslationX((aa5Var.getX() + kd5Var.d.getX()) - kd5Var.getLeft());
                        float f11 = 1.0f - f8;
                        kd5Var.setTranslationY((aa5Var.getY() + (kd5Var.d.getY() + (gl.M(2.0f) * f11))) - kd5Var.getTop());
                        gd5Var.setRoundCorners((gl.M(8.0f) * f11) + (gl.M(13.0f) * f8));
                    } else {
                        qc5 qc5Var5 = kd5Var.c;
                        if (qc5Var5 != null || kd5Var.e != null) {
                            qc5 qc5Var6 = kd5Var.e;
                            if (qc5Var6 == null) {
                                ub9Var = rb5Var;
                            } else if (qc5Var5 != null) {
                                arrayList = arrayList2;
                                if (!jc5.r5 || kd5Var.y.b) {
                                    ub9Var = rb5Var;
                                } else {
                                    qc5Var5 = qc5Var6;
                                }
                                kd5Var.setTranslationX(((ub9Var.getX() + qc5Var5.getX()) - kd5Var.getLeft()) - ea5Var.getLeft());
                                kd5Var.setTranslationY(((ub9Var.getY() + (qc5Var5.getY() + gl.M(2.0f))) - kd5Var.getTop()) - ea5Var.getTop());
                                gd5Var.setRoundCorners(gl.M(8.0f));
                                if (kd5Var.w && !kd5Var.F) {
                                    if (jc5.r5) {
                                        kd5Var.y0 = z;
                                        kd5Var.setAlpha(qc5Var5.getAlpha() * (1.0f - f8));
                                    } else if (kd5Var.c != null && kd5Var.e == null) {
                                        kd5Var.setAlpha(qc5Var5.getAlpha() * f8);
                                    }
                                }
                            } else {
                                qc5Var5 = qc5Var6;
                            }
                            arrayList = arrayList2;
                            kd5Var.setTranslationX(((ub9Var.getX() + qc5Var5.getX()) - kd5Var.getLeft()) - ea5Var.getLeft());
                            kd5Var.setTranslationY(((ub9Var.getY() + (qc5Var5.getY() + gl.M(2.0f))) - kd5Var.getTop()) - ea5Var.getTop());
                            gd5Var.setRoundCorners(gl.M(8.0f));
                            if (kd5Var.w) {
                                if (jc5.r5) {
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
        boolean z4 = jc5.r5;
        View view3 = jc5Var.v4;
        if (z4) {
            f2 = 1.0f;
            view3.setAlpha(1.0f);
            view.setAlpha(1.0f);
        } else {
            f2 = 1.0f;
            view3.setAlpha(1.0f - ea5Var.c);
            view.setAlpha(1.0f - ea5Var.c);
        }
        if (ea5Var.M0) {
            rb5Var.setAlpha(f2 - ea5Var.c);
        } else {
            rb5Var.setAlpha(f2);
        }
        super.dispatchDraw(canvas);
        if (jc5Var.r4) {
            return;
        }
        boolean z5 = jc5Var.U3;
        ze5 ze5Var4 = jc5Var.I4;
        RectF rectF = this.n0;
        if (!z5) {
            if (ze5Var4 != null) {
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), jc5Var.H4);
                float y4 = rb5Var.getY();
                rb5Var.getY();
                rb5Var.getMeasuredHeight();
                if (!jc5Var.M4) {
                    if (jc5Var.L4 == null) {
                        kd5 kd5Var2 = jc5Var.K4;
                        if (kd5Var2 == null || !kd5Var2.w) {
                            return;
                        }
                        canvas.save();
                        canvas.translate(ea5Var.getX() + jc5Var.K4.getX(), ea5Var.getY() + jc5Var.K4.getY());
                        jc5Var.K4.draw(canvas);
                        canvas.restore();
                        return;
                    }
                    canvas.save();
                    canvas.translate(ea5Var.getX() + aa5Var.getX() + jc5Var.L4.getX(), ea5Var.getY() + aa5Var.getY() + jc5Var.L4.getY());
                    if (jc5Var.L4.getRenderer() == null || !jc5Var.L4.getRenderer().w || jc5Var.L4.getRenderer().b) {
                        jc5Var.L4.draw(canvas);
                    } else {
                        jc5Var.L4.getRenderer().draw(canvas);
                    }
                    jc5Var.L4.c(canvas);
                    canvas.restore();
                    return;
                }
                int childCount = rb5Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt3 = rb5Var.getChildAt(i6);
                    if (childAt3 == jc5Var.I4) {
                        float max = Math.max(rb5Var.getLeft(), childAt3.getX() + rb5Var.getLeft());
                        float max2 = Math.max(y4, childAt3.getY() + rb5Var.getY());
                        float min = Math.min(rb5Var.getRight(), childAt3.getX() + rb5Var.getLeft() + childAt3.getMeasuredWidth());
                        float min2 = Math.min(rb5Var.getY() + rb5Var.getMeasuredHeight(), childAt3.getY() + rb5Var.getY() + jc5Var.I4.getClipHeight());
                        if (max2 < min2) {
                            if (childAt3.getAlpha() != 1.0f) {
                                canvas2 = canvas;
                                canvas2.saveLayerAlpha(max, max2, min, min2, (int) (childAt3.getAlpha() * 255.0f), 31);
                            } else {
                                canvas2 = canvas;
                                canvas2.save();
                            }
                            canvas2.clipRect(max, max2, min, getMeasuredHeight());
                            canvas2.translate(childAt3.getX() + rb5Var.getLeft(), childAt3.getY() + rb5Var.getY());
                            float alpha = jc5Var.H4.getAlpha() / 100.0f;
                            rectF.set(0.0f, 0.0f, childAt3.getMeasuredWidth(), (int) (((jc5Var.I4.getClipHeight() - jc5Var.I4.getMeasuredHeight()) * (1.0f - q53.g.getInterpolation(1.0f - alpha))) + jc5Var.I4.getMeasuredHeight()));
                            ze5 ze5Var5 = jc5Var.I4;
                            paint.getColor();
                            era[] eraVarArr = ze5Var5.d;
                            if (TextUtils.isEmpty(eraVarArr[4].getText())) {
                                alpha = 0.0f;
                            }
                            eraVarArr[4].setFullAlpha(alpha);
                            eraVarArr[4].h(0, 0);
                            ze5Var5.invalidate();
                            canvas2.drawRoundRect(rectF, gl.M(13.0f), gl.M(13.0f), paint);
                            childAt3.draw(canvas2);
                            canvas2.restore();
                        }
                    }
                }
                return;
            }
            return;
        }
        if (ze5Var4 != null) {
            if (jc5Var.V3) {
                canvas3 = canvas;
            } else {
                canvas3 = canvas;
                canvas3.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), jc5Var.H4);
            }
            float y5 = rb5Var.getY();
            float[] fArr2 = new float[8];
            Path path2 = new Path();
            int childCount2 = rb5Var.getChildCount();
            float y6 = rb5Var.getY() + rb5Var.getMeasuredHeight();
            if (jc5Var.M4) {
                int i7 = 0;
                while (true) {
                    if (i7 >= childCount2) {
                        ze5Var = null;
                        break;
                    }
                    View childAt4 = rb5Var.getChildAt(i7);
                    ze5Var = jc5Var.I4;
                    if (childAt4 == ze5Var) {
                        break;
                    } else {
                        i7++;
                    }
                }
            } else {
                ze5Var = jc5Var.I4;
            }
            if (ze5Var != null && y5 < y6) {
                canvas3.save();
                if (jc5Var.L4 == null) {
                    f3 = 255.0f;
                    canvas3.clipRect(0.0f, (1.0f - jc5Var.S3) * y5, getMeasuredWidth(), (getMeasuredHeight() * jc5Var.S3) + ((1.0f - jc5Var.S3) * y6));
                } else {
                    f3 = 255.0f;
                }
                if (jc5Var.M4) {
                    measuredWidth = ((ia5Var.getMeasuredWidth() + ia5Var.getTop()) * jc5Var.S3) + ((1.0f - jc5Var.S3) * (ze5Var.getY() + rb5Var.getY()));
                    left = (ia5Var.getLeft() * jc5Var.S3) + ((1.0f - jc5Var.S3) * (ze5Var.getX() + rb5Var.getLeft()));
                } else {
                    measuredWidth = ia5Var.getMeasuredWidth() + ia5Var.getTop();
                    left = ia5Var.getLeft();
                }
                float f12 = measuredWidth;
                canvas3.translate(left, f12);
                if (jc5Var.M4) {
                    fArr = fArr2;
                    path = path2;
                    ze5Var2 = ze5Var;
                    canvas3.save();
                } else {
                    fArr = fArr2;
                    ze5Var2 = ze5Var;
                    path = path2;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, ze5Var.getMeasuredWidth(), ze5Var.getClipHeight(), (int) (jc5Var.S3 * f3), 31);
                }
                float clipHeight = (int) (((ze5Var2.getClipHeight() - ze5Var2.getMeasuredHeight()) * (1.0f - q53.g.getInterpolation(1.0f - jc5Var.S3))) + ze5Var2.getMeasuredHeight());
                rectF.set(0.0f, 0.0f, ze5Var2.getMeasuredWidth(), clipHeight);
                ze5 ze5Var6 = ze5Var2;
                ze5Var6.setProgressToAvatarPreview(jc5Var.M4 ? jc5Var.S3 : 1.0f);
                for (int i8 = 0; i8 < 4; i8++) {
                    fArr[i8] = (1.0f - jc5Var.S3) * gl.M(13.0f);
                    fArr[i8 + 4] = gl.M(13.0f);
                }
                path.reset();
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                path.close();
                canvas3.drawPath(path, paint);
                ze5Var6.draw(canvas3);
                canvas3.restore();
                canvas3.restore();
                if (jc5Var.T3 != null) {
                    float f13 = f12 + clipHeight;
                    float measuredWidth2 = (getMeasuredWidth() - jc5Var.T3.getMeasuredWidth()) - gl.M(14.0f);
                    if (jc5Var.S3 != 1.0f) {
                        canvas3.saveLayerAlpha(measuredWidth2, f13, jc5Var.T3.getMeasuredWidth() + measuredWidth2, jc5Var.T3.getMeasuredHeight() + f13, (int) (jc5Var.S3 * f3), 31);
                    } else {
                        canvas3.save();
                    }
                    jc5Var.T3.setTranslationX(measuredWidth2 - r4.getLeft());
                    jc5Var.T3.setTranslationY(f13 - r4.getTop());
                    float f14 = (jc5Var.S3 * 0.2f) + 0.8f;
                    canvas3.scale(f14, f14, (jc5Var.T3.getMeasuredWidth() / 2.0f) + measuredWidth2, f13);
                    canvas3.translate(measuredWidth2, f13);
                    jc5Var.T3.draw(canvas3);
                    canvas3.restore();
                }
            }
            if (jc5Var.R3.n) {
                return;
            }
            canvas3.save();
            if (jc5Var.M4 && jc5Var.L4 == null) {
                canvas3.clipRect(0.0f, (1.0f - jc5Var.S3) * y5, getMeasuredWidth(), (getMeasuredHeight() * jc5Var.S3) + ((1.0f - jc5Var.S3) * y6));
            }
            canvas3.scale(ia5Var.getScaleX(), ia5Var.getScaleY(), ia5Var.getX(), ia5Var.getY());
            canvas3.translate(ia5Var.getX(), ia5Var.getY());
            ia5Var.draw(canvas3);
            canvas3.restore();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        jc5 jc5Var = this.t0;
        r95 r95Var = jc5Var.k1;
        aa5 aa5Var = jc5Var.a4;
        rb5 rb5Var = jc5Var.F1;
        ea5 ea5Var = jc5Var.P3;
        if (jc5Var.g4) {
            if (view == rb5Var) {
                int childCount = rb5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = rb5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == ea5Var || view == r95Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (jc5.r5 || ea5Var.c != 1.0f || (view != jc5Var.D1 && view != jc5Var.V1 && view != jc5Var.C1 && view != jc5Var.T2 && view != jc5Var.q3)) {
            if (jc5Var.r4 && view == ea5Var) {
                canvas.save();
                canvas.translate(aa5Var.getX() + ea5Var.getX(), aa5Var.getY() + ea5Var.getY());
                aa5Var.draw(canvas);
                canvas.restore();
                return true;
            }
            if (view != jc5Var.o4 && view != jc5Var.T3 && view != jc5Var.I4 && (!jc5Var.Z3 || !jc5Var.V3 || (view != rb5Var && view != r95Var && view != jc5Var.R1 && view != jc5Var.g3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override // wra, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.t0.O1.I();
    }

    @Override // wra, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.t0.O1.K();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int M = gl.M(74.0f);
        jc5 jc5Var = this.t0;
        ImageReceiver imageReceiver = jc5Var.O1;
        Drawable drawable = jc5Var.U1;
        ea5 ea5Var = jc5Var.P3;
        float f2 = jc5Var.o2 - M;
        int M2 = gl.M(15.0f) + getMeasuredHeight();
        int i = jc5Var.r0;
        int i2 = M2 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - jc5Var.r0) / ((M - jc5Var.r0) - gl.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - r2) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        jc5Var.J1();
        if (ea5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                etb.s0.setColor(jc5Var.K3);
                float f3 = jc5Var.s0;
                float f4 = jc5Var.r0 + paddingTop;
                float measuredWidth = getMeasuredWidth() - jc5Var.s0;
                float M3 = jc5Var.r0 + paddingTop + gl.M(24.0f);
                RectF rectF = this.n0;
                rectF.set(f3, f4, measuredWidth, M3);
                canvas.drawRoundRect(rectF, gl.M(12.0f) * f, gl.M(12.0f) * f, etb.s0);
            }
            etb.s0.setColor(Color.argb((int) (jc5Var.D1.getAlpha() * 255.0f), (int) (Color.red(jc5Var.K3) * 0.8f), (int) (Color.green(jc5Var.K3) * 0.8f), (int) (Color.blue(jc5Var.K3) * 0.8f)));
            canvas.drawRect(jc5Var.s0, 0.0f, getMeasuredWidth() - jc5Var.s0, (int) (jc5Var.f0 * 1.0f), etb.s0);
            ab5 ab5Var = jc5Var.p2;
            if (ab5Var != null) {
                etb.s0.setColor(ab5Var.getBackgroundColor());
                canvas.drawRect(jc5Var.s0, 0.0f, getMeasuredWidth() - jc5Var.s0, (int) (jc5Var.f0 * 1.0f), etb.s0);
            }
        }
        if (ea5Var.c != 0.0f) {
            etb.s0.setColor(yn2.o(etb.w0(null, etb.Xg, false), (int) (ea5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), etb.s0);
        }
        imageReceiver.i0((getMeasuredWidth() / 2.0f) - gl.M(30.0f), (getMeasuredHeight() / 2.0f) - gl.M(30.0f), gl.M(60.0f), gl.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        jc5 jc5Var = this.t0;
        ia5 ia5Var = jc5Var.o4;
        if (jc5Var.I4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = jc5Var.T3.getX();
            float y2 = jc5Var.T3.getY();
            float x3 = jc5Var.T3.getX() + jc5Var.T3.getMeasuredWidth();
            float y3 = jc5Var.T3.getY() + jc5Var.T3.getMeasuredHeight();
            RectF rectF = this.n0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(ia5Var.getX(), ia5Var.getY(), ia5Var.getX() + ia5Var.getMeasuredWidth(), ia5Var.getY() + ia5Var.getMeasuredWidth() + jc5Var.I4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                jc5Var.O0(true);
                return true;
            }
        }
        if (motionEvent.getAction() != 0 || jc5Var.o2 == 0.0f || motionEvent.getY() >= jc5Var.o2 - gl.M(37.0f) || jc5Var.D1.getAlpha() != 0.0f || jc5Var.U3 || jc5Var.p2 != null || jc5Var.P3.b) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        jc5Var.dismiss();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        jc5 jc5Var = this.t0;
        if (jc5Var.I4 == null || i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        jc5Var.O0(true);
        return true;
    }

    @Override // wra, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        jc5 jc5Var = this.t0;
        View view = jc5Var.w4;
        View view2 = jc5Var.v4;
        r95 r95Var = jc5Var.k1;
        ea5 ea5Var = jc5Var.P3;
        rb5 rb5Var = jc5Var.F1;
        if (jc5.r5 && this.q0 != jc5Var.u4 && this.r0) {
            f = rb5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.q0 = jc5Var.u4;
        ea5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        ea5Var.s = false;
        jc5Var.A1();
        this.r0 = true;
        if (!z2 || rb5Var.getLeft() == f) {
            return;
        }
        float left = f - rb5Var.getLeft();
        rb5Var.setTranslationX(left);
        r95Var.setTranslationX(left);
        view2.setTranslationX(left);
        view.setTranslationX(left);
        ViewPropertyAnimator duration = rb5Var.animate().translationX(0.0f).setDuration(350L);
        q53 q53Var = q53.f;
        duration.setInterpolator(q53Var).start();
        view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(q53Var).start();
        view.animate().translationX(0.0f).setDuration(350L).setInterpolator(q53Var).start();
        r95Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(q53Var).start();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int M;
        int i3;
        int e;
        jc5 jc5Var = this.t0;
        qa5 qa5Var = jc5Var.v1;
        x95 x95Var = jc5Var.C1;
        LinearLayout linearLayout = jc5Var.q3;
        cb5 cb5Var = jc5Var.D1;
        se5 se5Var = jc5Var.c4;
        pc5 pc5Var = jc5Var.d4;
        pf4 pf4Var = jc5Var.N1;
        src srcVar = jc5Var.r1;
        era eraVar = jc5Var.J1;
        View view = jc5Var.V1;
        View view2 = jc5Var.w4;
        View view3 = jc5Var.v4;
        ArrayList arrayList = jc5Var.N3;
        era eraVar2 = jc5Var.L1;
        oa5 oa5Var = jc5Var.w1;
        ArrayList arrayList2 = jc5Var.O3;
        ub9 ub9Var = jc5Var.b4;
        ea5 ea5Var = jc5Var.P3;
        rb5 rb5Var = jc5Var.F1;
        aa5 aa5Var = jc5Var.a4;
        int size = View.MeasureSpec.getSize(i2);
        this.m0 = true;
        boolean z2 = View.MeasureSpec.getSize(i) > size && !gl.P1();
        LaunchActivity launchActivity = jc5Var.X1;
        if (launchActivity != null && gl.G1(launchActivity)) {
            z2 = jc5.q5;
        }
        View.MeasureSpec.getSize(i);
        ea5Var.getClass();
        boolean z3 = gl.P1() && View.MeasureSpec.getSize(i) > size && !jc5Var.d1();
        if (jc5.q5 != z2) {
            jc5.q5 = z2;
            if (srcVar.getMeasuredWidth() == 0) {
                int i4 = srcVar.getLayoutParams().width;
            }
            jc5Var.V = false;
            pf4Var.x1(jc5.q5 ? 6 : 2);
            rb5Var.c0();
            aa5Var.c0();
            this.p0 = true;
            TextView textView = jc5Var.H1;
            if (textView != null) {
                textView.setVisibility(!jc5.q5 ? 0 : 8);
            }
        }
        if (jc5.r5 != z3) {
            jc5.r5 = z3;
            ub9Var.setVisibility(z3 ? 0 : 8);
            rb5Var.c0();
            aa5Var.c0();
            z = true;
            this.p0 = true;
        } else {
            z = true;
        }
        if (this.p0) {
            jc5Var.y0(z);
            jc5Var.E1.f();
            pc5Var.G(ub9Var, false);
            if (jc5.r5) {
                se5Var.I(ub9Var, false);
            }
            ub9Var.setVisibility(jc5.r5 ? 0 : 8);
            se5Var.H(ub9Var, jc5.r5 && !ea5Var.b, true);
            boolean z4 = jc5.r5;
            jc5Var.B4 = !z4 || ea5Var.b;
            boolean z5 = !z4 && ea5Var.b;
            pc5Var.F(aa5Var, z5);
            aa5Var.setVisibility(z5 ? 0 : 8);
            rb5Var.setVisibility((jc5.r5 || !ea5Var.b) ? 0 : 8);
            pf4Var.x1(jc5.q5 ? 6 : 2);
            jc5Var.G1(false, false);
            rb5Var.c0();
            aa5Var.c0();
            gl.W3(rb5Var);
            this.p0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            ea5Var.setIsTablet(jc5.r5);
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ((kd5) arrayList2.get(i5)).j(true);
            }
        }
        int paddingTop = (size - getPaddingTop()) - (jc5Var.d1() ? gl.M(72.0f) : gl.M(245.0f));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ea5Var.getLayoutParams();
        if (jc5.r5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) jc5Var.Y1[i6].getLayoutParams();
            if (jc5.r5) {
                layoutParams2.rightMargin = gl.M(328.0f);
            } else {
                layoutParams2.rightMargin = gl.M(8.0f);
            }
        }
        if (ub9Var != null) {
            ((FrameLayout.LayoutParams) ub9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (oa5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) oa5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        int M2 = gl.M(jc5Var.d1() ? 40.0f : 90.0f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) rb5Var.getLayoutParams();
        if (jc5.r5) {
            layoutParams3.gravity = jc5Var.u4 ? 5 : 1;
            layoutParams3.width = gl.M(320.0f);
            int M3 = gl.M(4.0f);
            layoutParams3.leftMargin = M3;
            layoutParams3.rightMargin = M3;
            layoutParams3.bottomMargin = M2;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            M = gl.M(60.0f);
            f = 90.0f;
        } else {
            f = 90.0f;
            if (jc5.q5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = gl.M(14.0f);
                layoutParams3.rightMargin = gl.M(90.0f);
                layoutParams3.leftMargin = gl.M(14.0f);
                M = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                M = gl.M(60.0f);
                layoutParams3.bottomMargin = M2;
                layoutParams3.topMargin = gl.M(14.0f) + a.getCurrentActionBarHeight();
                int M4 = gl.M(14.0f);
                layoutParams3.leftMargin = M4;
                layoutParams3.rightMargin = M4;
            }
        }
        if (!jc5.q5 || jc5.r5) {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M2;
            if (jc5.r5) {
                layoutParams4.gravity = jc5Var.u4 ? 85 : 81;
                layoutParams4.width = gl.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M2;
            if (jc5.r5) {
                layoutParams5.gravity = jc5Var.u4 ? 85 : 81;
                layoutParams5.width = gl.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        } else {
            view3.setVisibility(8);
            view2.setVisibility(8);
        }
        if (jc5.q5) {
            aa5Var.setPadding(0, gl.M(9.0f), 0, gl.M(9.0f));
        } else {
            aa5Var.setPadding(gl.M(9.0f), 0, gl.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) jc5Var.k1.getLayoutParams();
        if (jc5.r5) {
            layoutParams6.width = gl.M(320.0f);
            layoutParams6.height = gl.M(120.0f);
            layoutParams6.gravity = jc5Var.u4 ? 85 : 81;
            layoutParams6.rightMargin = 0;
        } else if (jc5.q5) {
            layoutParams6.width = gl.M(f);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = gl.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (!jc5.q5 || jc5.r5) {
            ((FrameLayout.LayoutParams) cb5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) x95Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        } else {
            ((FrameLayout.LayoutParams) cb5Var.getLayoutParams()).rightMargin = gl.M(f);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = gl.M(f);
            ((FrameLayout.LayoutParams) x95Var.getLayoutParams()).rightMargin = gl.M(f);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = gl.M(f);
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) aa5Var.getLayoutParams();
        if (jc5.q5) {
            if (!((a86) aa5Var.getLayoutManager()).o) {
                ((a86) aa5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = gl.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = gl.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((a86) aa5Var.getLayoutManager()).o) {
                ((a86) aa5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = gl.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = gl.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        qa5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) qa5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (oa5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) oa5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(gl.M(259.0f), (paddingTop / 5) * 3);
        if (jc5.r5) {
            e = 0;
            i3 = 0;
        } else {
            i3 = 0;
            e = rw6.e(8.0f, paddingTop - max, 0);
        }
        if (rb5Var.getPaddingTop() != e || rb5Var.getPaddingBottom() != M) {
            rb5Var.setPadding(i3, e, i3, M);
        }
        if (eraVar2 != null) {
            int M5 = ((gl.M(60.0f) + (paddingTop - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) eraVar.getLayoutParams();
            layoutParams9.topMargin = M5 - gl.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) eraVar2.getLayoutParams();
            layoutParams10.topMargin = gl.M(80.0f) + M5;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) jc5Var.K1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (gl.M(20.0f) + layoutParams10.topMargin <= size - gl.M(231.0f)) {
                    eraVar.setVisibility(0);
                    eraVar2.setVisibility(0);
                    layoutParams11.topMargin = M5;
                }
            }
            eraVar.setVisibility(4);
            eraVar2.setVisibility(4);
            layoutParams11.topMargin = M5 - gl.M(20.0f);
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ((kd5) arrayList.get(i7)).g(ea5Var.b, true);
        }
        this.m0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.o0) {
            this.o0 = measuredHeight;
            jc5Var.O0(false);
        }
        jc5Var.f4.f = getMeasuredWidth();
        jc5Var.J0();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.t0.I && super.onTouchEvent(motionEvent);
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
        this.t0.J1();
    }
}
