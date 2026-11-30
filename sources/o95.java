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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class o95 extends jpa {
    public boolean g0;
    public final RectF h0;
    public int i0;
    public boolean j0;
    public boolean k0;
    public boolean l0;
    public final HashMap m0;
    public final /* synthetic */ ha5 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o95(ha5 ha5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.n0 = ha5Var;
        this.g0 = false;
        this.h0 = new RectF();
        this.m0 = new HashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03f1  */
    @Override // jpa, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        boolean z;
        float f2;
        Canvas canvas2;
        Canvas canvas3;
        xc5 xc5Var;
        float f3;
        float measuredWidth;
        float left;
        float[] fArr;
        Path path;
        xc5 xc5Var2;
        ArrayList arrayList;
        HashMap hashMap;
        float x;
        float y;
        float x2;
        float y2;
        boolean z2;
        Shader.TileMode tileMode;
        ha5 ha5Var = this.n0;
        View view = ha5Var.A4;
        ArrayList arrayList2 = ha5Var.R3;
        bb5 bb5Var = ha5Var.V1;
        Paint paint = ha5Var.w2;
        z75 z75Var = ha5Var.e4;
        h85 h85Var = ha5Var.s4;
        d85 d85Var = ha5Var.T3;
        q95 q95Var = ha5Var.J1;
        boolean z3 = true;
        if (ha5Var.k4 || ha5Var.v4 || Build.VERSION.SDK_INT < 31 || !canvas.isHardwareAccelerated() || gl.m0) {
            f = 1.0f;
        } else {
            if (ha5Var.G4 == null) {
                ha5Var.G4 = new RenderNode("CallActivity.Blur");
                ha5Var.H4 = jpa.getRenderNodeScale();
                ColorMatrix colorMatrix = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                float blurRadius = jpa.getBlurRadius();
                RenderNode renderNode = ha5Var.G4;
                f = 1.0f;
                tileMode = Shader.TileMode.DECAL;
                renderNode.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(blurRadius, blurRadius, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix))));
                bb5Var.setBlurRoot(this);
                RenderNode renderNode2 = ha5Var.G4;
                float f4 = ha5Var.H4;
                bb5Var.V0 = renderNode2;
                bb5Var.W0 = f4;
                aa6 aa6Var = ha5Var.k3;
                aa6Var.d = this;
                aa6Var.b = renderNode2;
                aa6Var.c = f4;
            } else {
                f = 1.0f;
            }
            int round = Math.round(getMeasuredWidth() / ha5Var.H4);
            int round2 = Math.round(getMeasuredHeight() / ha5Var.H4);
            ha5Var.k4 = true;
            ha5Var.G4.setPosition(0, 0, round, round2);
            RecordingCanvas beginRecording = ha5Var.G4.beginRecording();
            float f5 = f / ha5Var.H4;
            beginRecording.scale(f5, f5);
            dispatchDraw(beginRecording);
            ha5Var.G4.endRecording();
            ha5Var.k4 = false;
        }
        for (int i = 0; i < q95Var.getChildCount(); i++) {
            View childAt = q95Var.getChildAt(i);
            if (childAt instanceof xc5) {
                ((xc5) childAt).setDrawAvatar(true);
            }
            if (!(childAt instanceof oa5)) {
                if (childAt.getMeasuredWidth() != q95Var.getMeasuredWidth()) {
                    childAt.setTranslationX((q95Var.getMeasuredWidth() - childAt.getMeasuredWidth()) >> 1);
                } else {
                    childAt.setTranslationX(0.0f);
                }
            }
        }
        if (d85Var.r == null) {
            z = true;
            for (int i2 = 0; i2 < z75Var.getChildCount(); i2++) {
                ((ma5) z75Var.getChildAt(i2)).setProgressToFullscreen(1.0f);
            }
        } else if (z75Var.getVisibility() == 0) {
            HashMap hashMap2 = this.m0;
            hashMap2.clear();
            int i3 = 0;
            while (i3 < q95Var.getChildCount()) {
                View childAt2 = q95Var.getChildAt(i3);
                if (childAt2.isAttachedToWindow()) {
                    if (childAt2 instanceof oa5) {
                        q95Var.getClass();
                        if (RecyclerView.S(childAt2) >= 0) {
                            oa5 oa5Var = (oa5) childAt2;
                            z2 = z3;
                            if (oa5Var.getRenderer() != d85Var.E) {
                                hashMap2.put(oa5Var.getParticipant(), childAt2);
                            }
                        }
                    }
                    z2 = z3;
                    if (childAt2 instanceof xc5) {
                        q95Var.getClass();
                        if (RecyclerView.S(childAt2) >= 0) {
                            xc5 xc5Var3 = (xc5) childAt2;
                            hashMap2.put(xc5Var3.getParticipant(), xc5Var3);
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
            while (i4 < z75Var.getChildCount()) {
                ma5 ma5Var = (ma5) z75Var.getChildAt(i4);
                View view2 = (View) hashMap2.get(ma5Var.getVideoParticipant());
                if (view2 == null) {
                    view2 = (View) hashMap2.get(ma5Var.getParticipant());
                }
                float f6 = d85Var.c;
                if (!ha5Var.D4.k()) {
                    ma5Var.setAlpha(f);
                }
                if (view2 != null) {
                    if (view2 instanceof oa5) {
                        oa5 oa5Var2 = (oa5) view2;
                        x = (q95Var.getX() + oa5Var2.getLeft()) - d85Var.getLeft();
                        y = (q95Var.getY() + oa5Var2.getTop()) - d85Var.getTop();
                        x2 = z75Var.getX() + ma5Var.getLeft();
                        y2 = z75Var.getY() + ma5Var.getTop();
                        hashMap = hashMap2;
                    } else {
                        x = ((q95Var.getX() + r6.getLeft()) - d85Var.getLeft()) + r6.getAvatarImageView().getLeft() + (r6.getAvatarImageView().getMeasuredWidth() >> 1);
                        y = ((q95Var.getY() + r6.getTop()) - d85Var.getTop()) + r6.getAvatarImageView().getTop() + (r6.getAvatarImageView().getMeasuredHeight() >> 1);
                        x2 = z75Var.getX() + ma5Var.getLeft() + (ma5Var.getMeasuredWidth() >> 1);
                        hashMap = hashMap2;
                        y2 = z75Var.getY() + ma5Var.getTop() + (ma5Var.getMeasuredHeight() >> 1);
                        ((xc5) view2).setDrawAvatar(false);
                    }
                    float f7 = 1.0f - f6;
                    ma5Var.setTranslationX((x - x2) * f7);
                    ma5Var.setTranslationY((y - y2) * f7);
                    ma5Var.setScaleX(1.0f);
                    ma5Var.setScaleY(1.0f);
                    ma5Var.setProgressToFullscreen(f6);
                } else {
                    hashMap = hashMap2;
                    ma5Var.setScaleX(1.0f);
                    ma5Var.setScaleY(1.0f);
                    ma5Var.setTranslationX(0.0f);
                    ma5Var.setTranslationY(0.0f);
                    ma5Var.setProgressToFullscreen(1.0f);
                    if (ma5Var.getRenderer() == null) {
                        ma5Var.setAlpha(f6);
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
            hb5 hb5Var = (hb5) arrayList2.get(i5);
            l99 l99Var = ha5Var.f4;
            db5 db5Var = hb5Var.a;
            if (!hb5Var.h && !hb5Var.f && !hb5Var.P) {
                hb5Var.y0 = false;
                float f8 = d85Var.c;
                if (hb5Var.r || hb5Var.b) {
                    arrayList = arrayList2;
                    oa5 oa5Var3 = hb5Var.c;
                    if (oa5Var3 == null && hb5Var.e == null) {
                        hb5Var.setTranslationX(0.0f);
                        hb5Var.setTranslationY(0.0f);
                    } else {
                        oa5 oa5Var4 = hb5Var.e;
                        if (oa5Var4 != null) {
                            oa5Var3 = oa5Var4;
                        } else {
                            l99Var = q95Var;
                        }
                        float x3 = ((l99Var.getX() + oa5Var3.getX()) - hb5Var.getLeft()) - d85Var.getLeft();
                        float y3 = ((l99Var.getY() + (oa5Var3.getY() + gl.M(2.0f))) - hb5Var.getTop()) - d85Var.getTop();
                        float f9 = 1.0f - f8;
                        float f10 = f8 * 0.0f;
                        hb5Var.setTranslationX((x3 * f9) + f10);
                        hb5Var.setTranslationY((y3 * f9) + f10);
                    }
                    db5Var.setRoundCorners(gl.M(8.0f));
                    ma5 ma5Var2 = hb5Var.d;
                    if (ma5Var2 != null) {
                        ma5Var2.setAlpha(f8);
                    }
                    if (!hb5Var.b && hb5Var.c == null && hb5Var.e == null) {
                        hb5Var.setAlpha(f8);
                    } else if (!hb5Var.F) {
                        hb5Var.setAlpha(1.0f);
                    }
                } else {
                    ma5 ma5Var3 = hb5Var.d;
                    if (ma5Var3 != null) {
                        z75Var.getClass();
                        if (RecyclerView.S(ma5Var3) == -1 ? z : false) {
                            hb5Var.setAlpha(hb5Var.d.getAlpha());
                        } else if (hb5Var.c == null) {
                            if (hb5Var.w && !hb5Var.F) {
                                hb5Var.setAlpha(f8);
                            }
                            hb5Var.d.setAlpha(f8);
                            f8 = 1.0f;
                        } else {
                            hb5Var.d.setAlpha(1.0f);
                            if (hb5Var.w && !hb5Var.F) {
                                hb5Var.setAlpha(1.0f);
                            }
                        }
                        hb5Var.setTranslationX((z75Var.getX() + hb5Var.d.getX()) - hb5Var.getLeft());
                        float f11 = 1.0f - f8;
                        hb5Var.setTranslationY((z75Var.getY() + (hb5Var.d.getY() + (gl.M(2.0f) * f11))) - hb5Var.getTop());
                        db5Var.setRoundCorners((gl.M(8.0f) * f11) + (gl.M(13.0f) * f8));
                    } else {
                        oa5 oa5Var5 = hb5Var.c;
                        if (oa5Var5 != null || hb5Var.e != null) {
                            oa5 oa5Var6 = hb5Var.e;
                            if (oa5Var6 == null) {
                                l99Var = q95Var;
                            } else if (oa5Var5 != null) {
                                arrayList = arrayList2;
                                if (!ha5.v5 || hb5Var.y.b) {
                                    l99Var = q95Var;
                                } else {
                                    oa5Var5 = oa5Var6;
                                }
                                hb5Var.setTranslationX(((l99Var.getX() + oa5Var5.getX()) - hb5Var.getLeft()) - d85Var.getLeft());
                                hb5Var.setTranslationY(((l99Var.getY() + (oa5Var5.getY() + gl.M(2.0f))) - hb5Var.getTop()) - d85Var.getTop());
                                db5Var.setRoundCorners(gl.M(8.0f));
                                if (hb5Var.w && !hb5Var.F) {
                                    if (ha5.v5) {
                                        hb5Var.y0 = z;
                                        hb5Var.setAlpha(oa5Var5.getAlpha() * (1.0f - f8));
                                    } else if (hb5Var.c != null && hb5Var.e == null) {
                                        hb5Var.setAlpha(oa5Var5.getAlpha() * f8);
                                    }
                                }
                            } else {
                                oa5Var5 = oa5Var6;
                            }
                            arrayList = arrayList2;
                            hb5Var.setTranslationX(((l99Var.getX() + oa5Var5.getX()) - hb5Var.getLeft()) - d85Var.getLeft());
                            hb5Var.setTranslationY(((l99Var.getY() + (oa5Var5.getY() + gl.M(2.0f))) - hb5Var.getTop()) - d85Var.getTop());
                            db5Var.setRoundCorners(gl.M(8.0f));
                            if (hb5Var.w) {
                                if (ha5.v5) {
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
        boolean z4 = ha5.v5;
        View view3 = ha5Var.z4;
        if (z4) {
            f2 = 1.0f;
            view3.setAlpha(1.0f);
            view.setAlpha(1.0f);
        } else {
            f2 = 1.0f;
            view3.setAlpha(1.0f - d85Var.c);
            view.setAlpha(1.0f - d85Var.c);
        }
        if (d85Var.M0) {
            q95Var.setAlpha(f2 - d85Var.c);
        } else {
            q95Var.setAlpha(f2);
        }
        super.dispatchDraw(canvas);
        if (ha5Var.v4) {
            return;
        }
        boolean z5 = ha5Var.Y3;
        xc5 xc5Var4 = ha5Var.M4;
        RectF rectF = this.h0;
        if (!z5) {
            if (xc5Var4 != null) {
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ha5Var.L4);
                float y4 = q95Var.getY();
                q95Var.getY();
                q95Var.getMeasuredHeight();
                if (!ha5Var.Q4) {
                    if (ha5Var.P4 == null) {
                        hb5 hb5Var2 = ha5Var.O4;
                        if (hb5Var2 == null || !hb5Var2.w) {
                            return;
                        }
                        canvas.save();
                        canvas.translate(d85Var.getX() + ha5Var.O4.getX(), d85Var.getY() + ha5Var.O4.getY());
                        ha5Var.O4.draw(canvas);
                        canvas.restore();
                        return;
                    }
                    canvas.save();
                    canvas.translate(d85Var.getX() + z75Var.getX() + ha5Var.P4.getX(), d85Var.getY() + z75Var.getY() + ha5Var.P4.getY());
                    if (ha5Var.P4.getRenderer() == null || !ha5Var.P4.getRenderer().w || ha5Var.P4.getRenderer().b) {
                        ha5Var.P4.draw(canvas);
                    } else {
                        ha5Var.P4.getRenderer().draw(canvas);
                    }
                    ha5Var.P4.c(canvas);
                    canvas.restore();
                    return;
                }
                int childCount = q95Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt3 = q95Var.getChildAt(i6);
                    if (childAt3 == ha5Var.M4) {
                        float max = Math.max(q95Var.getLeft(), childAt3.getX() + q95Var.getLeft());
                        float max2 = Math.max(y4, childAt3.getY() + q95Var.getY());
                        float min = Math.min(q95Var.getRight(), childAt3.getX() + q95Var.getLeft() + childAt3.getMeasuredWidth());
                        float min2 = Math.min(q95Var.getY() + q95Var.getMeasuredHeight(), childAt3.getY() + q95Var.getY() + ha5Var.M4.getClipHeight());
                        if (max2 < min2) {
                            if (childAt3.getAlpha() != 1.0f) {
                                canvas2 = canvas;
                                canvas2.saveLayerAlpha(max, max2, min, min2, (int) (childAt3.getAlpha() * 255.0f), 31);
                            } else {
                                canvas2 = canvas;
                                canvas2.save();
                            }
                            canvas2.clipRect(max, max2, min, getMeasuredHeight());
                            canvas2.translate(childAt3.getX() + q95Var.getLeft(), childAt3.getY() + q95Var.getY());
                            float alpha = ha5Var.L4.getAlpha() / 100.0f;
                            rectF.set(0.0f, 0.0f, childAt3.getMeasuredWidth(), (int) (((ha5Var.M4.getClipHeight() - ha5Var.M4.getMeasuredHeight()) * (1.0f - t43.g.getInterpolation(1.0f - alpha))) + ha5Var.M4.getMeasuredHeight()));
                            xc5 xc5Var5 = ha5Var.M4;
                            paint.getColor();
                            qoa[] qoaVarArr = xc5Var5.d;
                            if (TextUtils.isEmpty(qoaVarArr[4].getText())) {
                                alpha = 0.0f;
                            }
                            qoaVarArr[4].setFullAlpha(alpha);
                            qoaVarArr[4].h(0, 0);
                            xc5Var5.invalidate();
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
        if (xc5Var4 != null) {
            if (ha5Var.Z3) {
                canvas3 = canvas;
            } else {
                canvas3 = canvas;
                canvas3.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ha5Var.L4);
            }
            float y5 = q95Var.getY();
            float[] fArr2 = new float[8];
            Path path2 = new Path();
            int childCount2 = q95Var.getChildCount();
            float y6 = q95Var.getY() + q95Var.getMeasuredHeight();
            if (ha5Var.Q4) {
                int i7 = 0;
                while (true) {
                    if (i7 >= childCount2) {
                        xc5Var = null;
                        break;
                    }
                    View childAt4 = q95Var.getChildAt(i7);
                    xc5Var = ha5Var.M4;
                    if (childAt4 == xc5Var) {
                        break;
                    } else {
                        i7++;
                    }
                }
            } else {
                xc5Var = ha5Var.M4;
            }
            if (xc5Var != null && y5 < y6) {
                canvas3.save();
                if (ha5Var.P4 == null) {
                    f3 = 255.0f;
                    canvas3.clipRect(0.0f, (1.0f - ha5Var.W3) * y5, getMeasuredWidth(), (getMeasuredHeight() * ha5Var.W3) + ((1.0f - ha5Var.W3) * y6));
                } else {
                    f3 = 255.0f;
                }
                if (ha5Var.Q4) {
                    measuredWidth = ((h85Var.getMeasuredWidth() + h85Var.getTop()) * ha5Var.W3) + ((1.0f - ha5Var.W3) * (xc5Var.getY() + q95Var.getY()));
                    left = (h85Var.getLeft() * ha5Var.W3) + ((1.0f - ha5Var.W3) * (xc5Var.getX() + q95Var.getLeft()));
                } else {
                    measuredWidth = h85Var.getMeasuredWidth() + h85Var.getTop();
                    left = h85Var.getLeft();
                }
                float f12 = measuredWidth;
                canvas3.translate(left, f12);
                if (ha5Var.Q4) {
                    fArr = fArr2;
                    path = path2;
                    xc5Var2 = xc5Var;
                    canvas3.save();
                } else {
                    fArr = fArr2;
                    xc5Var2 = xc5Var;
                    path = path2;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, xc5Var.getMeasuredWidth(), xc5Var.getClipHeight(), (int) (ha5Var.W3 * f3), 31);
                }
                float clipHeight = (int) (((xc5Var2.getClipHeight() - xc5Var2.getMeasuredHeight()) * (1.0f - t43.g.getInterpolation(1.0f - ha5Var.W3))) + xc5Var2.getMeasuredHeight());
                rectF.set(0.0f, 0.0f, xc5Var2.getMeasuredWidth(), clipHeight);
                xc5 xc5Var6 = xc5Var2;
                xc5Var6.setProgressToAvatarPreview(ha5Var.Q4 ? ha5Var.W3 : 1.0f);
                for (int i8 = 0; i8 < 4; i8++) {
                    fArr[i8] = (1.0f - ha5Var.W3) * gl.M(13.0f);
                    fArr[i8 + 4] = gl.M(13.0f);
                }
                path.reset();
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                path.close();
                canvas3.drawPath(path, paint);
                xc5Var6.draw(canvas3);
                canvas3.restore();
                canvas3.restore();
                if (ha5Var.X3 != null) {
                    float f13 = f12 + clipHeight;
                    float measuredWidth2 = (getMeasuredWidth() - ha5Var.X3.getMeasuredWidth()) - gl.M(14.0f);
                    if (ha5Var.W3 != 1.0f) {
                        canvas3.saveLayerAlpha(measuredWidth2, f13, ha5Var.X3.getMeasuredWidth() + measuredWidth2, ha5Var.X3.getMeasuredHeight() + f13, (int) (ha5Var.W3 * f3), 31);
                    } else {
                        canvas3.save();
                    }
                    ha5Var.X3.setTranslationX(measuredWidth2 - r4.getLeft());
                    ha5Var.X3.setTranslationY(f13 - r4.getTop());
                    float f14 = (ha5Var.W3 * 0.2f) + 0.8f;
                    canvas3.scale(f14, f14, (ha5Var.X3.getMeasuredWidth() / 2.0f) + measuredWidth2, f13);
                    canvas3.translate(measuredWidth2, f13);
                    ha5Var.X3.draw(canvas3);
                    canvas3.restore();
                }
            }
            if (ha5Var.V3.n) {
                return;
            }
            canvas3.save();
            if (ha5Var.Q4 && ha5Var.P4 == null) {
                canvas3.clipRect(0.0f, (1.0f - ha5Var.W3) * y5, getMeasuredWidth(), (getMeasuredHeight() * ha5Var.W3) + ((1.0f - ha5Var.W3) * y6));
            }
            canvas3.scale(h85Var.getScaleX(), h85Var.getScaleY(), h85Var.getX(), h85Var.getY());
            canvas3.translate(h85Var.getX(), h85Var.getY());
            h85Var.draw(canvas3);
            canvas3.restore();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ha5 ha5Var = this.n0;
        q75 q75Var = ha5Var.o1;
        z75 z75Var = ha5Var.e4;
        q95 q95Var = ha5Var.J1;
        d85 d85Var = ha5Var.T3;
        if (ha5Var.k4) {
            if (view == q95Var) {
                int childCount = q95Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = q95Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == d85Var || view == q75Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (ha5.v5 || d85Var.c != 1.0f || (view != ha5Var.H1 && view != ha5Var.Z1 && view != ha5Var.G1 && view != ha5Var.X2 && view != ha5Var.u3)) {
            if (ha5Var.v4 && view == d85Var) {
                canvas.save();
                canvas.translate(z75Var.getX() + d85Var.getX(), z75Var.getY() + d85Var.getY());
                z75Var.draw(canvas);
                canvas.restore();
                return true;
            }
            if (view != ha5Var.s4 && view != ha5Var.X3 && view != ha5Var.M4 && (!ha5Var.d4 || !ha5Var.Z3 || (view != q95Var && view != q75Var && view != ha5Var.V1 && view != ha5Var.k3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override // jpa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n0.S1.I();
    }

    @Override // jpa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n0.S1.K();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int M = gl.M(74.0f);
        ha5 ha5Var = this.n0;
        ImageReceiver imageReceiver = ha5Var.S1;
        Drawable drawable = ha5Var.Y1;
        d85 d85Var = ha5Var.T3;
        float f2 = ha5Var.s2 - M;
        int M2 = gl.M(15.0f) + getMeasuredHeight();
        int i = ha5Var.t0;
        int i2 = M2 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - ha5Var.t0) / ((M - ha5Var.t0) - gl.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - r2) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        ha5Var.P1();
        if (d85Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                pqb.s0.setColor(ha5Var.O3);
                float f3 = ha5Var.u0;
                float f4 = ha5Var.t0 + paddingTop;
                float measuredWidth = getMeasuredWidth() - ha5Var.u0;
                float M3 = ha5Var.t0 + paddingTop + gl.M(24.0f);
                RectF rectF = this.h0;
                rectF.set(f3, f4, measuredWidth, M3);
                canvas.drawRoundRect(rectF, gl.M(12.0f) * f, gl.M(12.0f) * f, pqb.s0);
            }
            pqb.s0.setColor(Color.argb((int) (ha5Var.H1.getAlpha() * 255.0f), (int) (Color.red(ha5Var.O3) * 0.8f), (int) (Color.green(ha5Var.O3) * 0.8f), (int) (Color.blue(ha5Var.O3) * 0.8f)));
            canvas.drawRect(ha5Var.u0, 0.0f, getMeasuredWidth() - ha5Var.u0, (int) (ha5Var.h0 * 1.0f), pqb.s0);
            z85 z85Var = ha5Var.t2;
            if (z85Var != null) {
                pqb.s0.setColor(z85Var.getBackgroundColor());
                canvas.drawRect(ha5Var.u0, 0.0f, getMeasuredWidth() - ha5Var.u0, (int) (ha5Var.h0 * 1.0f), pqb.s0);
            }
        }
        if (d85Var.c != 0.0f) {
            pqb.s0.setColor(en2.o(pqb.w0(null, pqb.Xg, false), (int) (d85Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), pqb.s0);
        }
        imageReceiver.i0((getMeasuredWidth() / 2.0f) - gl.M(30.0f), (getMeasuredHeight() / 2.0f) - gl.M(30.0f), gl.M(60.0f), gl.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ha5 ha5Var = this.n0;
        h85 h85Var = ha5Var.s4;
        if (ha5Var.M4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = ha5Var.X3.getX();
            float y2 = ha5Var.X3.getY();
            float x3 = ha5Var.X3.getX() + ha5Var.X3.getMeasuredWidth();
            float y3 = ha5Var.X3.getY() + ha5Var.X3.getMeasuredHeight();
            RectF rectF = this.h0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(h85Var.getX(), h85Var.getY(), h85Var.getX() + h85Var.getMeasuredWidth(), h85Var.getY() + h85Var.getMeasuredWidth() + ha5Var.M4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                ha5Var.U0(true);
                return true;
            }
        }
        if (motionEvent.getAction() != 0 || ha5Var.s2 == 0.0f || motionEvent.getY() >= ha5Var.s2 - gl.M(37.0f) || ha5Var.H1.getAlpha() != 0.0f || ha5Var.Y3 || ha5Var.t2 != null || ha5Var.T3.b) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        ha5Var.dismiss();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ha5 ha5Var = this.n0;
        if (ha5Var.M4 == null || i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        ha5Var.U0(true);
        return true;
    }

    @Override // jpa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        ha5 ha5Var = this.n0;
        View view = ha5Var.A4;
        View view2 = ha5Var.z4;
        q75 q75Var = ha5Var.o1;
        d85 d85Var = ha5Var.T3;
        q95 q95Var = ha5Var.J1;
        if (ha5.v5 && this.k0 != ha5Var.y4 && this.l0) {
            f = q95Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.k0 = ha5Var.y4;
        d85Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        d85Var.s = false;
        ha5Var.G1();
        this.l0 = true;
        if (!z2 || q95Var.getLeft() == f) {
            return;
        }
        float left = f - q95Var.getLeft();
        q95Var.setTranslationX(left);
        q75Var.setTranslationX(left);
        view2.setTranslationX(left);
        view.setTranslationX(left);
        ViewPropertyAnimator duration = q95Var.animate().translationX(0.0f).setDuration(350L);
        t43 t43Var = t43.f;
        duration.setInterpolator(t43Var).start();
        view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(t43Var).start();
        view.animate().translationX(0.0f).setDuration(350L).setInterpolator(t43Var).start();
        q75Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(t43Var).start();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int M;
        int i3;
        int e;
        ha5 ha5Var = this.n0;
        p85 p85Var = ha5Var.z1;
        w75 w75Var = ha5Var.G1;
        LinearLayout linearLayout = ha5Var.u3;
        b95 b95Var = ha5Var.H1;
        qc5 qc5Var = ha5Var.g4;
        na5 na5Var = ha5Var.h4;
        oe4 oe4Var = ha5Var.R1;
        dpc dpcVar = ha5Var.v1;
        qoa qoaVar = ha5Var.N1;
        View view = ha5Var.Z1;
        View view2 = ha5Var.A4;
        View view3 = ha5Var.z4;
        ArrayList arrayList = ha5Var.R3;
        qoa qoaVar2 = ha5Var.P1;
        n85 n85Var = ha5Var.A1;
        ArrayList arrayList2 = ha5Var.S3;
        l99 l99Var = ha5Var.f4;
        d85 d85Var = ha5Var.T3;
        q95 q95Var = ha5Var.J1;
        z75 z75Var = ha5Var.e4;
        int size = View.MeasureSpec.getSize(i2);
        this.g0 = true;
        boolean z2 = View.MeasureSpec.getSize(i) > size && !gl.P1();
        LaunchActivity launchActivity = ha5Var.b2;
        if (launchActivity != null && gl.G1(launchActivity)) {
            z2 = ha5.u5;
        }
        View.MeasureSpec.getSize(i);
        d85Var.getClass();
        boolean z3 = gl.P1() && View.MeasureSpec.getSize(i) > size && !ha5Var.j1();
        if (ha5.u5 != z2) {
            ha5.u5 = z2;
            if (dpcVar.getMeasuredWidth() == 0) {
                int i4 = dpcVar.getLayoutParams().width;
            }
            ha5Var.W = false;
            oe4Var.x1(ha5.u5 ? 6 : 2);
            q95Var.c0();
            z75Var.c0();
            this.j0 = true;
            TextView textView = ha5Var.L1;
            if (textView != null) {
                textView.setVisibility(!ha5.u5 ? 0 : 8);
            }
        }
        if (ha5.v5 != z3) {
            ha5.v5 = z3;
            l99Var.setVisibility(z3 ? 0 : 8);
            q95Var.c0();
            z75Var.c0();
            z = true;
            this.j0 = true;
        } else {
            z = true;
        }
        if (this.j0) {
            ha5Var.E0(z);
            ha5Var.I1.f();
            na5Var.G(l99Var, false);
            if (ha5.v5) {
                qc5Var.I(l99Var, false);
            }
            l99Var.setVisibility(ha5.v5 ? 0 : 8);
            qc5Var.H(l99Var, ha5.v5 && !d85Var.b, true);
            boolean z4 = ha5.v5;
            ha5Var.F4 = !z4 || d85Var.b;
            boolean z5 = !z4 && d85Var.b;
            na5Var.F(z75Var, z5);
            z75Var.setVisibility(z5 ? 0 : 8);
            q95Var.setVisibility((ha5.v5 || !d85Var.b) ? 0 : 8);
            oe4Var.x1(ha5.u5 ? 6 : 2);
            ha5Var.M1(false, false);
            q95Var.c0();
            z75Var.c0();
            gl.W3(q95Var);
            this.j0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            d85Var.setIsTablet(ha5.v5);
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ((hb5) arrayList2.get(i5)).j(true);
            }
        }
        int paddingTop = (size - getPaddingTop()) - (ha5Var.j1() ? gl.M(72.0f) : gl.M(245.0f));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d85Var.getLayoutParams();
        if (ha5.v5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ha5Var.c2[i6].getLayoutParams();
            if (ha5.v5) {
                layoutParams2.rightMargin = gl.M(328.0f);
            } else {
                layoutParams2.rightMargin = gl.M(8.0f);
            }
        }
        if (l99Var != null) {
            ((FrameLayout.LayoutParams) l99Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (n85Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) n85Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        int M2 = gl.M(ha5Var.j1() ? 40.0f : 90.0f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) q95Var.getLayoutParams();
        if (ha5.v5) {
            layoutParams3.gravity = ha5Var.y4 ? 5 : 1;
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
            if (ha5.u5) {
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
        if (!ha5.u5 || ha5.v5) {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M2;
            if (ha5.v5) {
                layoutParams4.gravity = ha5Var.y4 ? 85 : 81;
                layoutParams4.width = gl.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M2;
            if (ha5.v5) {
                layoutParams5.gravity = ha5Var.y4 ? 85 : 81;
                layoutParams5.width = gl.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        } else {
            view3.setVisibility(8);
            view2.setVisibility(8);
        }
        if (ha5.u5) {
            z75Var.setPadding(0, gl.M(9.0f), 0, gl.M(9.0f));
        } else {
            z75Var.setPadding(gl.M(9.0f), 0, gl.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) ha5Var.o1.getLayoutParams();
        if (ha5.v5) {
            layoutParams6.width = gl.M(320.0f);
            layoutParams6.height = gl.M(120.0f);
            layoutParams6.gravity = ha5Var.y4 ? 85 : 81;
            layoutParams6.rightMargin = 0;
        } else if (ha5.u5) {
            layoutParams6.width = gl.M(f);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = gl.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (!ha5.u5 || ha5.v5) {
            ((FrameLayout.LayoutParams) b95Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) w75Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        } else {
            ((FrameLayout.LayoutParams) b95Var.getLayoutParams()).rightMargin = gl.M(f);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = gl.M(f);
            ((FrameLayout.LayoutParams) w75Var.getLayoutParams()).rightMargin = gl.M(f);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = gl.M(f);
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) z75Var.getLayoutParams();
        if (ha5.u5) {
            if (!((a66) z75Var.getLayoutManager()).o) {
                ((a66) z75Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = gl.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = gl.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((a66) z75Var.getLayoutManager()).o) {
                ((a66) z75Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = gl.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = gl.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        p85Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) p85Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (n85Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) n85Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(gl.M(259.0f), (paddingTop / 5) * 3);
        if (ha5.v5) {
            e = 0;
            i3 = 0;
        } else {
            i3 = 0;
            e = uv6.e(8.0f, paddingTop - max, 0);
        }
        if (q95Var.getPaddingTop() != e || q95Var.getPaddingBottom() != M) {
            q95Var.setPadding(i3, e, i3, M);
        }
        if (qoaVar2 != null) {
            int M5 = ((gl.M(60.0f) + (paddingTop - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) qoaVar.getLayoutParams();
            layoutParams9.topMargin = M5 - gl.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) qoaVar2.getLayoutParams();
            layoutParams10.topMargin = gl.M(80.0f) + M5;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) ha5Var.O1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (gl.M(20.0f) + layoutParams10.topMargin <= size - gl.M(231.0f)) {
                    qoaVar.setVisibility(0);
                    qoaVar2.setVisibility(0);
                    layoutParams11.topMargin = M5;
                }
            }
            qoaVar.setVisibility(4);
            qoaVar2.setVisibility(4);
            layoutParams11.topMargin = M5 - gl.M(20.0f);
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ((hb5) arrayList.get(i7)).g(d85Var.b, true);
        }
        this.g0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.i0) {
            this.i0 = measuredHeight;
            ha5Var.U0(false);
        }
        ha5Var.j4.f = getMeasuredWidth();
        ha5Var.P0();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.n0.J && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g0) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.n0.P1();
    }
}
