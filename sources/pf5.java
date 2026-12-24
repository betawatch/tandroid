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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class pf5 extends oya {
    public boolean U;
    public final RectF V;
    public int W;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public final HashMap d0;
    public final /* synthetic */ jg5 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pf5(jg5 jg5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.e0 = jg5Var;
        this.U = false;
        this.V = new RectF();
        this.d0 = new HashMap();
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
        xi5 xi5Var;
        float f3;
        float measuredWidth;
        float left;
        float[] fArr;
        Path path;
        xi5 xi5Var2;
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
        jg5 jg5Var = this.e0;
        View view = jg5Var.w4;
        ArrayList arrayList2 = jg5Var.N3;
        dh5 dh5Var = jg5Var.R1;
        Paint paint = jg5Var.s2;
        zd5 zd5Var = jg5Var.a4;
        he5 he5Var = jg5Var.o4;
        de5 de5Var = jg5Var.P3;
        rf5 rf5Var = jg5Var.F1;
        boolean z3 = true;
        if (jg5Var.g4 || jg5Var.r4 || Build.VERSION.SDK_INT < 31 || !canvas.isHardwareAccelerated() || bm.n0) {
            f = 1.0f;
        } else {
            if (jg5Var.C4 == null) {
                jg5Var.C4 = new RenderNode("CallActivity.Blur");
                int o = hqa.o();
                if (o == 1) {
                    M = bm.M(12.0f);
                } else if (o != 2) {
                    M = bm.M(15.0f);
                } else {
                    f4 = bm.p;
                    jg5Var.D4 = f4;
                    ColorMatrix colorMatrix = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                    int o2 = hqa.o();
                    float f5 = o2 == 1 ? o2 != 2 ? 3.0f : 60.0f : 4.0f;
                    RenderNode renderNode = jg5Var.C4;
                    f = 1.0f;
                    tileMode = Shader.TileMode.DECAL;
                    renderNode.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix))));
                    dh5Var.setBlurRoot(this);
                    RenderNode renderNode2 = jg5Var.C4;
                    float f6 = jg5Var.D4;
                    dh5Var.V0 = renderNode2;
                    dh5Var.W0 = f6;
                    cg6 cg6Var = jg5Var.g3;
                    cg6Var.d = this;
                    cg6Var.b = renderNode2;
                    cg6Var.c = f6;
                }
                f4 = M;
                jg5Var.D4 = f4;
                ColorMatrix colorMatrix2 = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                int o22 = hqa.o();
                if (o22 == 1) {
                }
                RenderNode renderNode3 = jg5Var.C4;
                f = 1.0f;
                tileMode = Shader.TileMode.DECAL;
                renderNode3.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix2))));
                dh5Var.setBlurRoot(this);
                RenderNode renderNode22 = jg5Var.C4;
                float f62 = jg5Var.D4;
                dh5Var.V0 = renderNode22;
                dh5Var.W0 = f62;
                cg6 cg6Var2 = jg5Var.g3;
                cg6Var2.d = this;
                cg6Var2.b = renderNode22;
                cg6Var2.c = f62;
            } else {
                f = 1.0f;
            }
            int round = Math.round(getMeasuredWidth() / jg5Var.D4);
            int round2 = Math.round(getMeasuredHeight() / jg5Var.D4);
            jg5Var.g4 = true;
            jg5Var.C4.setPosition(0, 0, round, round2);
            RecordingCanvas beginRecording = jg5Var.C4.beginRecording();
            float f7 = f / jg5Var.D4;
            beginRecording.scale(f7, f7);
            dispatchDraw(beginRecording);
            jg5Var.C4.endRecording();
            jg5Var.g4 = false;
        }
        for (int i = 0; i < rf5Var.getChildCount(); i++) {
            View childAt = rf5Var.getChildAt(i);
            if (childAt instanceof xi5) {
                ((xi5) childAt).setDrawAvatar(true);
            }
            if (!(childAt instanceof qg5)) {
                if (childAt.getMeasuredWidth() != rf5Var.getMeasuredWidth()) {
                    childAt.setTranslationX((rf5Var.getMeasuredWidth() - childAt.getMeasuredWidth()) >> 1);
                } else {
                    childAt.setTranslationX(0.0f);
                }
            }
        }
        if (de5Var.r == null) {
            z = true;
            for (int i2 = 0; i2 < zd5Var.getChildCount(); i2++) {
                ((og5) zd5Var.getChildAt(i2)).setProgressToFullscreen(1.0f);
            }
        } else if (zd5Var.getVisibility() == 0) {
            HashMap hashMap2 = this.d0;
            hashMap2.clear();
            int i3 = 0;
            while (i3 < rf5Var.getChildCount()) {
                View childAt2 = rf5Var.getChildAt(i3);
                if (childAt2.isAttachedToWindow()) {
                    if (childAt2 instanceof qg5) {
                        rf5Var.getClass();
                        if (RecyclerView.U(childAt2) >= 0) {
                            qg5 qg5Var = (qg5) childAt2;
                            z2 = z3;
                            if (qg5Var.getRenderer() != de5Var.E) {
                                hashMap2.put(qg5Var.getParticipant(), childAt2);
                            }
                        }
                    }
                    z2 = z3;
                    if (childAt2 instanceof xi5) {
                        rf5Var.getClass();
                        if (RecyclerView.U(childAt2) >= 0) {
                            xi5 xi5Var3 = (xi5) childAt2;
                            hashMap2.put(xi5Var3.getParticipant(), xi5Var3);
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
            while (i4 < zd5Var.getChildCount()) {
                og5 og5Var = (og5) zd5Var.getChildAt(i4);
                View view2 = (View) hashMap2.get(og5Var.getVideoParticipant());
                if (view2 == null) {
                    view2 = (View) hashMap2.get(og5Var.getParticipant());
                }
                float f8 = de5Var.c;
                if (!jg5Var.z4.k()) {
                    og5Var.setAlpha(f);
                }
                if (view2 != null) {
                    if (view2 instanceof qg5) {
                        qg5 qg5Var2 = (qg5) view2;
                        x = (rf5Var.getX() + qg5Var2.getLeft()) - de5Var.getLeft();
                        y = (rf5Var.getY() + qg5Var2.getTop()) - de5Var.getTop();
                        x2 = zd5Var.getX() + og5Var.getLeft();
                        y2 = zd5Var.getY() + og5Var.getTop();
                        hashMap = hashMap2;
                    } else {
                        x = ((rf5Var.getX() + r6.getLeft()) - de5Var.getLeft()) + r6.getAvatarImageView().getLeft() + (r6.getAvatarImageView().getMeasuredWidth() >> 1);
                        y = ((rf5Var.getY() + r6.getTop()) - de5Var.getTop()) + r6.getAvatarImageView().getTop() + (r6.getAvatarImageView().getMeasuredHeight() >> 1);
                        x2 = zd5Var.getX() + og5Var.getLeft() + (og5Var.getMeasuredWidth() >> 1);
                        hashMap = hashMap2;
                        y2 = zd5Var.getY() + og5Var.getTop() + (og5Var.getMeasuredHeight() >> 1);
                        ((xi5) view2).setDrawAvatar(false);
                    }
                    float f9 = 1.0f - f8;
                    og5Var.setTranslationX((x - x2) * f9);
                    og5Var.setTranslationY((y - y2) * f9);
                    og5Var.setScaleX(1.0f);
                    og5Var.setScaleY(1.0f);
                    og5Var.setProgressToFullscreen(f8);
                } else {
                    hashMap = hashMap2;
                    og5Var.setScaleX(1.0f);
                    og5Var.setScaleY(1.0f);
                    og5Var.setTranslationX(0.0f);
                    og5Var.setTranslationY(0.0f);
                    og5Var.setProgressToFullscreen(1.0f);
                    if (og5Var.getRenderer() == null) {
                        og5Var.setAlpha(f8);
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
            jh5 jh5Var = (jh5) arrayList2.get(i5);
            bi9 bi9Var = jg5Var.b4;
            fh5 fh5Var = jh5Var.a;
            if (!jh5Var.h && !jh5Var.f && !jh5Var.P) {
                jh5Var.y0 = false;
                float f10 = de5Var.c;
                if (jh5Var.r || jh5Var.b) {
                    arrayList = arrayList2;
                    qg5 qg5Var3 = jh5Var.c;
                    if (qg5Var3 == null && jh5Var.e == null) {
                        jh5Var.setTranslationX(0.0f);
                        jh5Var.setTranslationY(0.0f);
                    } else {
                        qg5 qg5Var4 = jh5Var.e;
                        if (qg5Var4 != null) {
                            qg5Var3 = qg5Var4;
                        } else {
                            bi9Var = rf5Var;
                        }
                        float x3 = ((bi9Var.getX() + qg5Var3.getX()) - jh5Var.getLeft()) - de5Var.getLeft();
                        float y3 = ((bi9Var.getY() + (qg5Var3.getY() + bm.M(2.0f))) - jh5Var.getTop()) - de5Var.getTop();
                        float f11 = 1.0f - f10;
                        float f12 = f10 * 0.0f;
                        jh5Var.setTranslationX((x3 * f11) + f12);
                        jh5Var.setTranslationY((y3 * f11) + f12);
                    }
                    fh5Var.setRoundCorners(bm.M(8.0f));
                    og5 og5Var2 = jh5Var.d;
                    if (og5Var2 != null) {
                        og5Var2.setAlpha(f10);
                    }
                    if (!jh5Var.b && jh5Var.c == null && jh5Var.e == null) {
                        jh5Var.setAlpha(f10);
                    } else if (!jh5Var.F) {
                        jh5Var.setAlpha(1.0f);
                    }
                } else {
                    og5 og5Var3 = jh5Var.d;
                    if (og5Var3 != null) {
                        zd5Var.getClass();
                        if (RecyclerView.U(og5Var3) == -1 ? z : false) {
                            jh5Var.setAlpha(jh5Var.d.getAlpha());
                        } else if (jh5Var.c == null) {
                            if (jh5Var.w && !jh5Var.F) {
                                jh5Var.setAlpha(f10);
                            }
                            jh5Var.d.setAlpha(f10);
                            f10 = 1.0f;
                        } else {
                            jh5Var.d.setAlpha(1.0f);
                            if (jh5Var.w && !jh5Var.F) {
                                jh5Var.setAlpha(1.0f);
                            }
                        }
                        jh5Var.setTranslationX((zd5Var.getX() + jh5Var.d.getX()) - jh5Var.getLeft());
                        float f13 = 1.0f - f10;
                        jh5Var.setTranslationY((zd5Var.getY() + (jh5Var.d.getY() + (bm.M(2.0f) * f13))) - jh5Var.getTop());
                        fh5Var.setRoundCorners((bm.M(8.0f) * f13) + (bm.M(13.0f) * f10));
                    } else {
                        qg5 qg5Var5 = jh5Var.c;
                        if (qg5Var5 != null || jh5Var.e != null) {
                            qg5 qg5Var6 = jh5Var.e;
                            if (qg5Var6 == null) {
                                bi9Var = rf5Var;
                            } else if (qg5Var5 != null) {
                                arrayList = arrayList2;
                                if (!jg5.r5 || jh5Var.y.b) {
                                    bi9Var = rf5Var;
                                } else {
                                    qg5Var5 = qg5Var6;
                                }
                                jh5Var.setTranslationX(((bi9Var.getX() + qg5Var5.getX()) - jh5Var.getLeft()) - de5Var.getLeft());
                                jh5Var.setTranslationY(((bi9Var.getY() + (qg5Var5.getY() + bm.M(2.0f))) - jh5Var.getTop()) - de5Var.getTop());
                                fh5Var.setRoundCorners(bm.M(8.0f));
                                if (jh5Var.w && !jh5Var.F) {
                                    if (jg5.r5) {
                                        jh5Var.y0 = z;
                                        jh5Var.setAlpha(qg5Var5.getAlpha() * (1.0f - f10));
                                    } else if (jh5Var.c != null && jh5Var.e == null) {
                                        jh5Var.setAlpha(qg5Var5.getAlpha() * f10);
                                    }
                                }
                            } else {
                                qg5Var5 = qg5Var6;
                            }
                            arrayList = arrayList2;
                            jh5Var.setTranslationX(((bi9Var.getX() + qg5Var5.getX()) - jh5Var.getLeft()) - de5Var.getLeft());
                            jh5Var.setTranslationY(((bi9Var.getY() + (qg5Var5.getY() + bm.M(2.0f))) - jh5Var.getTop()) - de5Var.getTop());
                            fh5Var.setRoundCorners(bm.M(8.0f));
                            if (jh5Var.w) {
                                if (jg5.r5) {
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
        boolean z4 = jg5.r5;
        View view3 = jg5Var.v4;
        if (z4) {
            f2 = 1.0f;
            view3.setAlpha(1.0f);
            view.setAlpha(1.0f);
        } else {
            f2 = 1.0f;
            view3.setAlpha(1.0f - de5Var.c);
            view.setAlpha(1.0f - de5Var.c);
        }
        if (de5Var.M0) {
            rf5Var.setAlpha(f2 - de5Var.c);
        } else {
            rf5Var.setAlpha(f2);
        }
        super.dispatchDraw(canvas);
        if (jg5Var.r4) {
            return;
        }
        boolean z5 = jg5Var.U3;
        xi5 xi5Var4 = jg5Var.I4;
        RectF rectF = this.V;
        if (!z5) {
            if (xi5Var4 != null) {
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), jg5Var.H4);
                float y4 = rf5Var.getY();
                rf5Var.getY();
                rf5Var.getMeasuredHeight();
                if (!jg5Var.M4) {
                    if (jg5Var.L4 == null) {
                        jh5 jh5Var2 = jg5Var.K4;
                        if (jh5Var2 == null || !jh5Var2.w) {
                            return;
                        }
                        canvas.save();
                        canvas.translate(de5Var.getX() + jg5Var.K4.getX(), de5Var.getY() + jg5Var.K4.getY());
                        jg5Var.K4.draw(canvas);
                        canvas.restore();
                        return;
                    }
                    canvas.save();
                    canvas.translate(de5Var.getX() + zd5Var.getX() + jg5Var.L4.getX(), de5Var.getY() + zd5Var.getY() + jg5Var.L4.getY());
                    if (jg5Var.L4.getRenderer() == null || !jg5Var.L4.getRenderer().w || jg5Var.L4.getRenderer().b) {
                        jg5Var.L4.draw(canvas);
                    } else {
                        jg5Var.L4.getRenderer().draw(canvas);
                    }
                    jg5Var.L4.c(canvas);
                    canvas.restore();
                    return;
                }
                int childCount = rf5Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt3 = rf5Var.getChildAt(i6);
                    if (childAt3 == jg5Var.I4) {
                        float max = Math.max(rf5Var.getLeft(), childAt3.getX() + rf5Var.getLeft());
                        float max2 = Math.max(y4, childAt3.getY() + rf5Var.getY());
                        float min = Math.min(rf5Var.getRight(), childAt3.getX() + rf5Var.getLeft() + childAt3.getMeasuredWidth());
                        float min2 = Math.min(rf5Var.getY() + rf5Var.getMeasuredHeight(), childAt3.getY() + rf5Var.getY() + jg5Var.I4.getClipHeight());
                        if (max2 < min2) {
                            if (childAt3.getAlpha() != 1.0f) {
                                canvas2 = canvas;
                                canvas2.saveLayerAlpha(max, max2, min, min2, (int) (childAt3.getAlpha() * 255.0f), 31);
                            } else {
                                canvas2 = canvas;
                                canvas2.save();
                            }
                            canvas2.clipRect(max, max2, min, getMeasuredHeight());
                            canvas2.translate(childAt3.getX() + rf5Var.getLeft(), childAt3.getY() + rf5Var.getY());
                            float alpha = jg5Var.H4.getAlpha() / 100.0f;
                            rectF.set(0.0f, 0.0f, childAt3.getMeasuredWidth(), (int) (((jg5Var.I4.getClipHeight() - jg5Var.I4.getMeasuredHeight()) * (1.0f - a73.g.getInterpolation(1.0f - alpha))) + jg5Var.I4.getMeasuredHeight()));
                            xi5 xi5Var5 = jg5Var.I4;
                            paint.getColor();
                            xxa[] xxaVarArr = xi5Var5.d;
                            if (TextUtils.isEmpty(xxaVarArr[4].getText())) {
                                alpha = 0.0f;
                            }
                            xxaVarArr[4].setFullAlpha(alpha);
                            xxaVarArr[4].h(0, 0);
                            xi5Var5.invalidate();
                            canvas2.drawRoundRect(rectF, bm.M(13.0f), bm.M(13.0f), paint);
                            childAt3.draw(canvas2);
                            canvas2.restore();
                        }
                    }
                }
                return;
            }
            return;
        }
        if (xi5Var4 != null) {
            if (jg5Var.V3) {
                canvas3 = canvas;
            } else {
                canvas3 = canvas;
                canvas3.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), jg5Var.H4);
            }
            float y5 = rf5Var.getY();
            float[] fArr2 = new float[8];
            Path path2 = new Path();
            int childCount2 = rf5Var.getChildCount();
            float y6 = rf5Var.getY() + rf5Var.getMeasuredHeight();
            if (jg5Var.M4) {
                int i7 = 0;
                while (true) {
                    if (i7 >= childCount2) {
                        xi5Var = null;
                        break;
                    }
                    View childAt4 = rf5Var.getChildAt(i7);
                    xi5Var = jg5Var.I4;
                    if (childAt4 == xi5Var) {
                        break;
                    } else {
                        i7++;
                    }
                }
            } else {
                xi5Var = jg5Var.I4;
            }
            if (xi5Var != null && y5 < y6) {
                canvas3.save();
                if (jg5Var.L4 == null) {
                    f3 = 255.0f;
                    canvas3.clipRect(0.0f, (1.0f - jg5Var.S3) * y5, getMeasuredWidth(), (getMeasuredHeight() * jg5Var.S3) + ((1.0f - jg5Var.S3) * y6));
                } else {
                    f3 = 255.0f;
                }
                if (jg5Var.M4) {
                    measuredWidth = ((he5Var.getMeasuredWidth() + he5Var.getTop()) * jg5Var.S3) + ((1.0f - jg5Var.S3) * (xi5Var.getY() + rf5Var.getY()));
                    left = (he5Var.getLeft() * jg5Var.S3) + ((1.0f - jg5Var.S3) * (xi5Var.getX() + rf5Var.getLeft()));
                } else {
                    measuredWidth = he5Var.getMeasuredWidth() + he5Var.getTop();
                    left = he5Var.getLeft();
                }
                float f14 = measuredWidth;
                canvas3.translate(left, f14);
                if (jg5Var.M4) {
                    fArr = fArr2;
                    path = path2;
                    xi5Var2 = xi5Var;
                    canvas3.save();
                } else {
                    fArr = fArr2;
                    xi5Var2 = xi5Var;
                    path = path2;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, xi5Var.getMeasuredWidth(), xi5Var.getClipHeight(), (int) (jg5Var.S3 * f3), 31);
                }
                float clipHeight = (int) (((xi5Var2.getClipHeight() - xi5Var2.getMeasuredHeight()) * (1.0f - a73.g.getInterpolation(1.0f - jg5Var.S3))) + xi5Var2.getMeasuredHeight());
                rectF.set(0.0f, 0.0f, xi5Var2.getMeasuredWidth(), clipHeight);
                xi5 xi5Var6 = xi5Var2;
                xi5Var6.setProgressToAvatarPreview(jg5Var.M4 ? jg5Var.S3 : 1.0f);
                for (int i8 = 0; i8 < 4; i8++) {
                    fArr[i8] = (1.0f - jg5Var.S3) * bm.M(13.0f);
                    fArr[i8 + 4] = bm.M(13.0f);
                }
                path.reset();
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                path.close();
                canvas3.drawPath(path, paint);
                xi5Var6.draw(canvas3);
                canvas3.restore();
                canvas3.restore();
                if (jg5Var.T3 != null) {
                    float f15 = f14 + clipHeight;
                    float measuredWidth2 = (getMeasuredWidth() - jg5Var.T3.getMeasuredWidth()) - bm.M(14.0f);
                    if (jg5Var.S3 != 1.0f) {
                        canvas3.saveLayerAlpha(measuredWidth2, f15, jg5Var.T3.getMeasuredWidth() + measuredWidth2, jg5Var.T3.getMeasuredHeight() + f15, (int) (jg5Var.S3 * f3), 31);
                    } else {
                        canvas3.save();
                    }
                    jg5Var.T3.setTranslationX(measuredWidth2 - r4.getLeft());
                    jg5Var.T3.setTranslationY(f15 - r4.getTop());
                    float f16 = (jg5Var.S3 * 0.2f) + 0.8f;
                    canvas3.scale(f16, f16, (jg5Var.T3.getMeasuredWidth() / 2.0f) + measuredWidth2, f15);
                    canvas3.translate(measuredWidth2, f15);
                    jg5Var.T3.draw(canvas3);
                    canvas3.restore();
                }
            }
            if (jg5Var.R3.n) {
                return;
            }
            canvas3.save();
            if (jg5Var.M4 && jg5Var.L4 == null) {
                canvas3.clipRect(0.0f, (1.0f - jg5Var.S3) * y5, getMeasuredWidth(), (getMeasuredHeight() * jg5Var.S3) + ((1.0f - jg5Var.S3) * y6));
            }
            canvas3.scale(he5Var.getScaleX(), he5Var.getScaleY(), he5Var.getX(), he5Var.getY());
            canvas3.translate(he5Var.getX(), he5Var.getY());
            he5Var.draw(canvas3);
            canvas3.restore();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        jg5 jg5Var = this.e0;
        qd5 qd5Var = jg5Var.k1;
        zd5 zd5Var = jg5Var.a4;
        rf5 rf5Var = jg5Var.F1;
        de5 de5Var = jg5Var.P3;
        if (jg5Var.g4) {
            if (view == rf5Var) {
                int childCount = rf5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = rf5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == de5Var || view == qd5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (jg5.r5 || de5Var.c != 1.0f || (view != jg5Var.D1 && view != jg5Var.V1 && view != jg5Var.C1 && view != jg5Var.T2 && view != jg5Var.q3)) {
            if (jg5Var.r4 && view == de5Var) {
                canvas.save();
                canvas.translate(zd5Var.getX() + de5Var.getX(), zd5Var.getY() + de5Var.getY());
                zd5Var.draw(canvas);
                canvas.restore();
                return true;
            }
            if (view != jg5Var.o4 && view != jg5Var.T3 && view != jg5Var.I4 && (!jg5Var.Z3 || !jg5Var.V3 || (view != rf5Var && view != qd5Var && view != jg5Var.R1 && view != jg5Var.g3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override // oya, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e0.O1.H();
    }

    @Override // oya, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e0.O1.J();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int M = bm.M(74.0f);
        jg5 jg5Var = this.e0;
        ImageReceiver imageReceiver = jg5Var.O1;
        Drawable drawable = jg5Var.U1;
        de5 de5Var = jg5Var.P3;
        float f2 = jg5Var.o2 - M;
        int M2 = bm.M(15.0f) + getMeasuredHeight();
        int i = jg5Var.r0;
        int i2 = M2 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - jg5Var.r0) / ((M - jg5Var.r0) - bm.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - r2) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        jg5Var.K1();
        if (de5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                p0c.q0.setColor(jg5Var.K3);
                float f3 = jg5Var.s0;
                float f4 = jg5Var.r0 + paddingTop;
                float measuredWidth = getMeasuredWidth() - jg5Var.s0;
                float M3 = jg5Var.r0 + paddingTop + bm.M(24.0f);
                RectF rectF = this.V;
                rectF.set(f3, f4, measuredWidth, M3);
                canvas.drawRoundRect(rectF, bm.M(12.0f) * f, bm.M(12.0f) * f, p0c.q0);
            }
            p0c.q0.setColor(Color.argb((int) (jg5Var.D1.getAlpha() * 255.0f), (int) (Color.red(jg5Var.K3) * 0.8f), (int) (Color.green(jg5Var.K3) * 0.8f), (int) (Color.blue(jg5Var.K3) * 0.8f)));
            canvas.drawRect(jg5Var.s0, 0.0f, getMeasuredWidth() - jg5Var.s0, (int) (jg5Var.f0 * 1.0f), p0c.q0);
            ze5 ze5Var = jg5Var.p2;
            if (ze5Var != null) {
                p0c.q0.setColor(ze5Var.getBackgroundColor());
                canvas.drawRect(jg5Var.s0, 0.0f, getMeasuredWidth() - jg5Var.s0, (int) (jg5Var.f0 * 1.0f), p0c.q0);
            }
        }
        if (de5Var.c != 0.0f) {
            p0c.q0.setColor(fp2.p(p0c.v0(null, p0c.Pg, false), (int) (de5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), p0c.q0);
        }
        imageReceiver.g0((getMeasuredWidth() / 2.0f) - bm.M(30.0f), (getMeasuredHeight() / 2.0f) - bm.M(30.0f), bm.M(60.0f), bm.M(60.0f));
        imageReceiver.g(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        jg5 jg5Var = this.e0;
        he5 he5Var = jg5Var.o4;
        if (jg5Var.I4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = jg5Var.T3.getX();
            float y2 = jg5Var.T3.getY();
            float x3 = jg5Var.T3.getX() + jg5Var.T3.getMeasuredWidth();
            float y3 = jg5Var.T3.getY() + jg5Var.T3.getMeasuredHeight();
            RectF rectF = this.V;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(he5Var.getX(), he5Var.getY(), he5Var.getX() + he5Var.getMeasuredWidth(), he5Var.getY() + he5Var.getMeasuredWidth() + jg5Var.I4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                jg5Var.P0(true);
                return true;
            }
        }
        if (motionEvent.getAction() != 0 || jg5Var.o2 == 0.0f || motionEvent.getY() >= jg5Var.o2 - bm.M(37.0f) || jg5Var.D1.getAlpha() != 0.0f || jg5Var.U3 || jg5Var.p2 != null || jg5Var.P3.b) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        jg5Var.dismiss();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        jg5 jg5Var = this.e0;
        if (jg5Var.I4 == null || i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        jg5Var.P0(true);
        return true;
    }

    @Override // oya, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        jg5 jg5Var = this.e0;
        View view = jg5Var.w4;
        View view2 = jg5Var.v4;
        qd5 qd5Var = jg5Var.k1;
        de5 de5Var = jg5Var.P3;
        rf5 rf5Var = jg5Var.F1;
        if (jg5.r5 && this.b0 != jg5Var.u4 && this.c0) {
            f = rf5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.b0 = jg5Var.u4;
        de5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        de5Var.s = false;
        jg5Var.B1();
        this.c0 = true;
        if (!z2 || rf5Var.getLeft() == f) {
            return;
        }
        float left = f - rf5Var.getLeft();
        rf5Var.setTranslationX(left);
        qd5Var.setTranslationX(left);
        view2.setTranslationX(left);
        view.setTranslationX(left);
        ViewPropertyAnimator duration = rf5Var.animate().translationX(0.0f).setDuration(350L);
        a73 a73Var = a73.f;
        duration.setInterpolator(a73Var).start();
        view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(a73Var).start();
        view.animate().translationX(0.0f).setDuration(350L).setInterpolator(a73Var).start();
        qd5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(a73Var).start();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int M;
        int i3;
        int e;
        jg5 jg5Var = this.e0;
        pe5 pe5Var = jg5Var.v1;
        wd5 wd5Var = jg5Var.C1;
        LinearLayout linearLayout = jg5Var.q3;
        bf5 bf5Var = jg5Var.D1;
        qi5 qi5Var = jg5Var.c4;
        pg5 pg5Var = jg5Var.d4;
        ph4 ph4Var = jg5Var.N1;
        f0d f0dVar = jg5Var.r1;
        xxa xxaVar = jg5Var.J1;
        View view = jg5Var.V1;
        View view2 = jg5Var.w4;
        View view3 = jg5Var.v4;
        ArrayList arrayList = jg5Var.N3;
        xxa xxaVar2 = jg5Var.L1;
        ne5 ne5Var = jg5Var.w1;
        ArrayList arrayList2 = jg5Var.O3;
        bi9 bi9Var = jg5Var.b4;
        de5 de5Var = jg5Var.P3;
        rf5 rf5Var = jg5Var.F1;
        zd5 zd5Var = jg5Var.a4;
        int size = View.MeasureSpec.getSize(i2);
        this.U = true;
        boolean z2 = View.MeasureSpec.getSize(i) > size && !bm.S1();
        LaunchActivity launchActivity = jg5Var.X1;
        if (launchActivity != null && bm.J1(launchActivity)) {
            z2 = jg5.q5;
        }
        View.MeasureSpec.getSize(i);
        de5Var.getClass();
        boolean z3 = bm.S1() && View.MeasureSpec.getSize(i) > size && !jg5Var.e1();
        if (jg5.q5 != z2) {
            jg5.q5 = z2;
            if (f0dVar.getMeasuredWidth() == 0) {
                int i4 = f0dVar.getLayoutParams().width;
            }
            jg5Var.V = false;
            ph4Var.x1(jg5.q5 ? 6 : 2);
            rf5Var.e0();
            zd5Var.e0();
            this.a0 = true;
            TextView textView = jg5Var.H1;
            if (textView != null) {
                textView.setVisibility(!jg5.q5 ? 0 : 8);
            }
        }
        if (jg5.r5 != z3) {
            jg5.r5 = z3;
            bi9Var.setVisibility(z3 ? 0 : 8);
            rf5Var.e0();
            zd5Var.e0();
            z = true;
            this.a0 = true;
        } else {
            z = true;
        }
        if (this.a0) {
            jg5Var.z0(z);
            jg5Var.E1.f();
            pg5Var.G(bi9Var, false);
            if (jg5.r5) {
                qi5Var.I(bi9Var, false);
            }
            bi9Var.setVisibility(jg5.r5 ? 0 : 8);
            qi5Var.H(bi9Var, jg5.r5 && !de5Var.b, true);
            boolean z4 = jg5.r5;
            jg5Var.B4 = !z4 || de5Var.b;
            boolean z5 = !z4 && de5Var.b;
            pg5Var.F(zd5Var, z5);
            zd5Var.setVisibility(z5 ? 0 : 8);
            rf5Var.setVisibility((jg5.r5 || !de5Var.b) ? 0 : 8);
            ph4Var.x1(jg5.q5 ? 6 : 2);
            jg5Var.H1(false, false);
            rf5Var.e0();
            zd5Var.e0();
            bm.Z3(rf5Var);
            this.a0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            de5Var.setIsTablet(jg5.r5);
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ((jh5) arrayList2.get(i5)).j(true);
            }
        }
        int paddingTop = (size - getPaddingTop()) - (jg5Var.e1() ? bm.M(72.0f) : bm.M(245.0f));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) de5Var.getLayoutParams();
        if (jg5.r5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) jg5Var.Y1[i6].getLayoutParams();
            if (jg5.r5) {
                layoutParams2.rightMargin = bm.M(328.0f);
            } else {
                layoutParams2.rightMargin = bm.M(8.0f);
            }
        }
        if (bi9Var != null) {
            ((FrameLayout.LayoutParams) bi9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (ne5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) ne5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        int M2 = bm.M(jg5Var.e1() ? 40.0f : 90.0f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) rf5Var.getLayoutParams();
        if (jg5.r5) {
            layoutParams3.gravity = jg5Var.u4 ? 5 : 1;
            layoutParams3.width = bm.M(320.0f);
            int M3 = bm.M(4.0f);
            layoutParams3.leftMargin = M3;
            layoutParams3.rightMargin = M3;
            layoutParams3.bottomMargin = M2;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            M = bm.M(60.0f);
            f = 90.0f;
        } else {
            f = 90.0f;
            if (jg5.q5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = bm.M(14.0f);
                layoutParams3.rightMargin = bm.M(90.0f);
                layoutParams3.leftMargin = bm.M(14.0f);
                M = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                M = bm.M(60.0f);
                layoutParams3.bottomMargin = M2;
                layoutParams3.topMargin = bm.M(14.0f) + a.getCurrentActionBarHeight();
                int M4 = bm.M(14.0f);
                layoutParams3.leftMargin = M4;
                layoutParams3.rightMargin = M4;
            }
        }
        if (!jg5.q5 || jg5.r5) {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M2;
            if (jg5.r5) {
                layoutParams4.gravity = jg5Var.u4 ? 85 : 81;
                layoutParams4.width = bm.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M2;
            if (jg5.r5) {
                layoutParams5.gravity = jg5Var.u4 ? 85 : 81;
                layoutParams5.width = bm.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        } else {
            view3.setVisibility(8);
            view2.setVisibility(8);
        }
        if (jg5.q5) {
            zd5Var.setPadding(0, bm.M(9.0f), 0, bm.M(9.0f));
        } else {
            zd5Var.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) jg5Var.k1.getLayoutParams();
        if (jg5.r5) {
            layoutParams6.width = bm.M(320.0f);
            layoutParams6.height = bm.M(120.0f);
            layoutParams6.gravity = jg5Var.u4 ? 85 : 81;
            layoutParams6.rightMargin = 0;
        } else if (jg5.q5) {
            layoutParams6.width = bm.M(f);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = bm.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (!jg5.q5 || jg5.r5) {
            ((FrameLayout.LayoutParams) bf5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) wd5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        } else {
            ((FrameLayout.LayoutParams) bf5Var.getLayoutParams()).rightMargin = bm.M(f);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = bm.M(f);
            ((FrameLayout.LayoutParams) wd5Var.getLayoutParams()).rightMargin = bm.M(f);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = bm.M(f);
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) zd5Var.getLayoutParams();
        if (jg5.q5) {
            if (!((cc6) zd5Var.getLayoutManager()).o) {
                ((cc6) zd5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = bm.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = bm.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((cc6) zd5Var.getLayoutManager()).o) {
                ((cc6) zd5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = bm.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = bm.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        pe5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) pe5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (ne5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) ne5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(bm.M(259.0f), (paddingTop / 5) * 3);
        if (jg5.r5) {
            e = 0;
            i3 = 0;
        } else {
            i3 = 0;
            e = j47.e(8.0f, paddingTop - max, 0);
        }
        if (rf5Var.getPaddingTop() != e || rf5Var.getPaddingBottom() != M) {
            rf5Var.setPadding(i3, e, i3, M);
        }
        if (xxaVar2 != null) {
            int M5 = ((bm.M(60.0f) + (paddingTop - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) xxaVar.getLayoutParams();
            layoutParams9.topMargin = M5 - bm.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) xxaVar2.getLayoutParams();
            layoutParams10.topMargin = bm.M(80.0f) + M5;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) jg5Var.K1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (bm.M(20.0f) + layoutParams10.topMargin <= size - bm.M(231.0f)) {
                    xxaVar.setVisibility(0);
                    xxaVar2.setVisibility(0);
                    layoutParams11.topMargin = M5;
                }
            }
            xxaVar.setVisibility(4);
            xxaVar2.setVisibility(4);
            layoutParams11.topMargin = M5 - bm.M(20.0f);
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ((jh5) arrayList.get(i7)).g(de5Var.b, true);
        }
        this.U = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.W) {
            this.W = measuredHeight;
            jg5Var.P0(false);
        }
        jg5Var.f4.f = getMeasuredWidth();
        jg5Var.K0();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.e0.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.U) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.e0.K1();
    }
}
