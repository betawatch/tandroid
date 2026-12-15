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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class bf5 extends mwa {
    public boolean U;
    public final RectF V;
    public int W;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public final HashMap d0;
    public final /* synthetic */ uf5 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf5(uf5 uf5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.e0 = uf5Var;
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
        ji5 ji5Var;
        float f3;
        float measuredWidth;
        float left;
        float[] fArr;
        Path path;
        ji5 ji5Var2;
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
        uf5 uf5Var = this.e0;
        View view = uf5Var.w4;
        ArrayList arrayList2 = uf5Var.N3;
        og5 og5Var = uf5Var.R1;
        Paint paint = uf5Var.s2;
        md5 md5Var = uf5Var.a4;
        ud5 ud5Var = uf5Var.o4;
        qd5 qd5Var = uf5Var.P3;
        df5 df5Var = uf5Var.F1;
        boolean z3 = true;
        if (uf5Var.g4 || uf5Var.r4 || Build.VERSION.SDK_INT < 31 || !canvas.isHardwareAccelerated() || bm.n0) {
            f = 1.0f;
        } else {
            if (uf5Var.C4 == null) {
                uf5Var.C4 = new RenderNode("CallActivity.Blur");
                int o = goa.o();
                if (o == 1) {
                    M = bm.M(12.0f);
                } else if (o != 2) {
                    M = bm.M(15.0f);
                } else {
                    f4 = bm.p;
                    uf5Var.D4 = f4;
                    ColorMatrix colorMatrix = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                    int o2 = goa.o();
                    float f5 = o2 == 1 ? o2 != 2 ? 3.0f : 60.0f : 4.0f;
                    RenderNode renderNode = uf5Var.C4;
                    f = 1.0f;
                    tileMode = Shader.TileMode.DECAL;
                    renderNode.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix))));
                    og5Var.setBlurRoot(this);
                    RenderNode renderNode2 = uf5Var.C4;
                    float f6 = uf5Var.D4;
                    og5Var.V0 = renderNode2;
                    og5Var.W0 = f6;
                    nf6 nf6Var = uf5Var.g3;
                    nf6Var.d = this;
                    nf6Var.b = renderNode2;
                    nf6Var.c = f6;
                }
                f4 = M;
                uf5Var.D4 = f4;
                ColorMatrix colorMatrix2 = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                int o22 = goa.o();
                if (o22 == 1) {
                }
                RenderNode renderNode3 = uf5Var.C4;
                f = 1.0f;
                tileMode = Shader.TileMode.DECAL;
                renderNode3.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f5, f5, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix2))));
                og5Var.setBlurRoot(this);
                RenderNode renderNode22 = uf5Var.C4;
                float f62 = uf5Var.D4;
                og5Var.V0 = renderNode22;
                og5Var.W0 = f62;
                nf6 nf6Var2 = uf5Var.g3;
                nf6Var2.d = this;
                nf6Var2.b = renderNode22;
                nf6Var2.c = f62;
            } else {
                f = 1.0f;
            }
            int round = Math.round(getMeasuredWidth() / uf5Var.D4);
            int round2 = Math.round(getMeasuredHeight() / uf5Var.D4);
            uf5Var.g4 = true;
            uf5Var.C4.setPosition(0, 0, round, round2);
            RecordingCanvas beginRecording = uf5Var.C4.beginRecording();
            float f7 = f / uf5Var.D4;
            beginRecording.scale(f7, f7);
            dispatchDraw(beginRecording);
            uf5Var.C4.endRecording();
            uf5Var.g4 = false;
        }
        for (int i = 0; i < df5Var.getChildCount(); i++) {
            View childAt = df5Var.getChildAt(i);
            if (childAt instanceof ji5) {
                ((ji5) childAt).setDrawAvatar(true);
            }
            if (!(childAt instanceof bg5)) {
                if (childAt.getMeasuredWidth() != df5Var.getMeasuredWidth()) {
                    childAt.setTranslationX((df5Var.getMeasuredWidth() - childAt.getMeasuredWidth()) >> 1);
                } else {
                    childAt.setTranslationX(0.0f);
                }
            }
        }
        if (qd5Var.r == null) {
            z = true;
            for (int i2 = 0; i2 < md5Var.getChildCount(); i2++) {
                ((zf5) md5Var.getChildAt(i2)).setProgressToFullscreen(1.0f);
            }
        } else if (md5Var.getVisibility() == 0) {
            HashMap hashMap2 = this.d0;
            hashMap2.clear();
            int i3 = 0;
            while (i3 < df5Var.getChildCount()) {
                View childAt2 = df5Var.getChildAt(i3);
                if (childAt2.isAttachedToWindow()) {
                    if (childAt2 instanceof bg5) {
                        df5Var.getClass();
                        if (RecyclerView.T(childAt2) >= 0) {
                            bg5 bg5Var = (bg5) childAt2;
                            z2 = z3;
                            if (bg5Var.getRenderer() != qd5Var.E) {
                                hashMap2.put(bg5Var.getParticipant(), childAt2);
                            }
                        }
                    }
                    z2 = z3;
                    if (childAt2 instanceof ji5) {
                        df5Var.getClass();
                        if (RecyclerView.T(childAt2) >= 0) {
                            ji5 ji5Var3 = (ji5) childAt2;
                            hashMap2.put(ji5Var3.getParticipant(), ji5Var3);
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
            while (i4 < md5Var.getChildCount()) {
                zf5 zf5Var = (zf5) md5Var.getChildAt(i4);
                View view2 = (View) hashMap2.get(zf5Var.getVideoParticipant());
                if (view2 == null) {
                    view2 = (View) hashMap2.get(zf5Var.getParticipant());
                }
                float f8 = qd5Var.c;
                if (!uf5Var.z4.k()) {
                    zf5Var.setAlpha(f);
                }
                if (view2 != null) {
                    if (view2 instanceof bg5) {
                        bg5 bg5Var2 = (bg5) view2;
                        x = (df5Var.getX() + bg5Var2.getLeft()) - qd5Var.getLeft();
                        y = (df5Var.getY() + bg5Var2.getTop()) - qd5Var.getTop();
                        x2 = md5Var.getX() + zf5Var.getLeft();
                        y2 = md5Var.getY() + zf5Var.getTop();
                        hashMap = hashMap2;
                    } else {
                        x = ((df5Var.getX() + r6.getLeft()) - qd5Var.getLeft()) + r6.getAvatarImageView().getLeft() + (r6.getAvatarImageView().getMeasuredWidth() >> 1);
                        y = ((df5Var.getY() + r6.getTop()) - qd5Var.getTop()) + r6.getAvatarImageView().getTop() + (r6.getAvatarImageView().getMeasuredHeight() >> 1);
                        x2 = md5Var.getX() + zf5Var.getLeft() + (zf5Var.getMeasuredWidth() >> 1);
                        hashMap = hashMap2;
                        y2 = md5Var.getY() + zf5Var.getTop() + (zf5Var.getMeasuredHeight() >> 1);
                        ((ji5) view2).setDrawAvatar(false);
                    }
                    float f9 = 1.0f - f8;
                    zf5Var.setTranslationX((x - x2) * f9);
                    zf5Var.setTranslationY((y - y2) * f9);
                    zf5Var.setScaleX(1.0f);
                    zf5Var.setScaleY(1.0f);
                    zf5Var.setProgressToFullscreen(f8);
                } else {
                    hashMap = hashMap2;
                    zf5Var.setScaleX(1.0f);
                    zf5Var.setScaleY(1.0f);
                    zf5Var.setTranslationX(0.0f);
                    zf5Var.setTranslationY(0.0f);
                    zf5Var.setProgressToFullscreen(1.0f);
                    if (zf5Var.getRenderer() == null) {
                        zf5Var.setAlpha(f8);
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
            vg5 vg5Var = (vg5) arrayList2.get(i5);
            dg9 dg9Var = uf5Var.b4;
            rg5 rg5Var = vg5Var.a;
            if (!vg5Var.h && !vg5Var.f && !vg5Var.P) {
                vg5Var.y0 = false;
                float f10 = qd5Var.c;
                if (vg5Var.r || vg5Var.b) {
                    arrayList = arrayList2;
                    bg5 bg5Var3 = vg5Var.c;
                    if (bg5Var3 == null && vg5Var.e == null) {
                        vg5Var.setTranslationX(0.0f);
                        vg5Var.setTranslationY(0.0f);
                    } else {
                        bg5 bg5Var4 = vg5Var.e;
                        if (bg5Var4 != null) {
                            bg5Var3 = bg5Var4;
                        } else {
                            dg9Var = df5Var;
                        }
                        float x3 = ((dg9Var.getX() + bg5Var3.getX()) - vg5Var.getLeft()) - qd5Var.getLeft();
                        float y3 = ((dg9Var.getY() + (bg5Var3.getY() + bm.M(2.0f))) - vg5Var.getTop()) - qd5Var.getTop();
                        float f11 = 1.0f - f10;
                        float f12 = f10 * 0.0f;
                        vg5Var.setTranslationX((x3 * f11) + f12);
                        vg5Var.setTranslationY((y3 * f11) + f12);
                    }
                    rg5Var.setRoundCorners(bm.M(8.0f));
                    zf5 zf5Var2 = vg5Var.d;
                    if (zf5Var2 != null) {
                        zf5Var2.setAlpha(f10);
                    }
                    if (!vg5Var.b && vg5Var.c == null && vg5Var.e == null) {
                        vg5Var.setAlpha(f10);
                    } else if (!vg5Var.F) {
                        vg5Var.setAlpha(1.0f);
                    }
                } else {
                    zf5 zf5Var3 = vg5Var.d;
                    if (zf5Var3 != null) {
                        md5Var.getClass();
                        if (RecyclerView.T(zf5Var3) == -1 ? z : false) {
                            vg5Var.setAlpha(vg5Var.d.getAlpha());
                        } else if (vg5Var.c == null) {
                            if (vg5Var.w && !vg5Var.F) {
                                vg5Var.setAlpha(f10);
                            }
                            vg5Var.d.setAlpha(f10);
                            f10 = 1.0f;
                        } else {
                            vg5Var.d.setAlpha(1.0f);
                            if (vg5Var.w && !vg5Var.F) {
                                vg5Var.setAlpha(1.0f);
                            }
                        }
                        vg5Var.setTranslationX((md5Var.getX() + vg5Var.d.getX()) - vg5Var.getLeft());
                        float f13 = 1.0f - f10;
                        vg5Var.setTranslationY((md5Var.getY() + (vg5Var.d.getY() + (bm.M(2.0f) * f13))) - vg5Var.getTop());
                        rg5Var.setRoundCorners((bm.M(8.0f) * f13) + (bm.M(13.0f) * f10));
                    } else {
                        bg5 bg5Var5 = vg5Var.c;
                        if (bg5Var5 != null || vg5Var.e != null) {
                            bg5 bg5Var6 = vg5Var.e;
                            if (bg5Var6 == null) {
                                dg9Var = df5Var;
                            } else if (bg5Var5 != null) {
                                arrayList = arrayList2;
                                if (!uf5.r5 || vg5Var.y.b) {
                                    dg9Var = df5Var;
                                } else {
                                    bg5Var5 = bg5Var6;
                                }
                                vg5Var.setTranslationX(((dg9Var.getX() + bg5Var5.getX()) - vg5Var.getLeft()) - qd5Var.getLeft());
                                vg5Var.setTranslationY(((dg9Var.getY() + (bg5Var5.getY() + bm.M(2.0f))) - vg5Var.getTop()) - qd5Var.getTop());
                                rg5Var.setRoundCorners(bm.M(8.0f));
                                if (vg5Var.w && !vg5Var.F) {
                                    if (uf5.r5) {
                                        vg5Var.y0 = z;
                                        vg5Var.setAlpha(bg5Var5.getAlpha() * (1.0f - f10));
                                    } else if (vg5Var.c != null && vg5Var.e == null) {
                                        vg5Var.setAlpha(bg5Var5.getAlpha() * f10);
                                    }
                                }
                            } else {
                                bg5Var5 = bg5Var6;
                            }
                            arrayList = arrayList2;
                            vg5Var.setTranslationX(((dg9Var.getX() + bg5Var5.getX()) - vg5Var.getLeft()) - qd5Var.getLeft());
                            vg5Var.setTranslationY(((dg9Var.getY() + (bg5Var5.getY() + bm.M(2.0f))) - vg5Var.getTop()) - qd5Var.getTop());
                            rg5Var.setRoundCorners(bm.M(8.0f));
                            if (vg5Var.w) {
                                if (uf5.r5) {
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
        boolean z4 = uf5.r5;
        View view3 = uf5Var.v4;
        if (z4) {
            f2 = 1.0f;
            view3.setAlpha(1.0f);
            view.setAlpha(1.0f);
        } else {
            f2 = 1.0f;
            view3.setAlpha(1.0f - qd5Var.c);
            view.setAlpha(1.0f - qd5Var.c);
        }
        if (qd5Var.M0) {
            df5Var.setAlpha(f2 - qd5Var.c);
        } else {
            df5Var.setAlpha(f2);
        }
        super.dispatchDraw(canvas);
        if (uf5Var.r4) {
            return;
        }
        boolean z5 = uf5Var.U3;
        ji5 ji5Var4 = uf5Var.I4;
        RectF rectF = this.V;
        if (!z5) {
            if (ji5Var4 != null) {
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), uf5Var.H4);
                float y4 = df5Var.getY();
                df5Var.getY();
                df5Var.getMeasuredHeight();
                if (!uf5Var.M4) {
                    if (uf5Var.L4 == null) {
                        vg5 vg5Var2 = uf5Var.K4;
                        if (vg5Var2 == null || !vg5Var2.w) {
                            return;
                        }
                        canvas.save();
                        canvas.translate(qd5Var.getX() + uf5Var.K4.getX(), qd5Var.getY() + uf5Var.K4.getY());
                        uf5Var.K4.draw(canvas);
                        canvas.restore();
                        return;
                    }
                    canvas.save();
                    canvas.translate(qd5Var.getX() + md5Var.getX() + uf5Var.L4.getX(), qd5Var.getY() + md5Var.getY() + uf5Var.L4.getY());
                    if (uf5Var.L4.getRenderer() == null || !uf5Var.L4.getRenderer().w || uf5Var.L4.getRenderer().b) {
                        uf5Var.L4.draw(canvas);
                    } else {
                        uf5Var.L4.getRenderer().draw(canvas);
                    }
                    uf5Var.L4.c(canvas);
                    canvas.restore();
                    return;
                }
                int childCount = df5Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt3 = df5Var.getChildAt(i6);
                    if (childAt3 == uf5Var.I4) {
                        float max = Math.max(df5Var.getLeft(), childAt3.getX() + df5Var.getLeft());
                        float max2 = Math.max(y4, childAt3.getY() + df5Var.getY());
                        float min = Math.min(df5Var.getRight(), childAt3.getX() + df5Var.getLeft() + childAt3.getMeasuredWidth());
                        float min2 = Math.min(df5Var.getY() + df5Var.getMeasuredHeight(), childAt3.getY() + df5Var.getY() + uf5Var.I4.getClipHeight());
                        if (max2 < min2) {
                            if (childAt3.getAlpha() != 1.0f) {
                                canvas2 = canvas;
                                canvas2.saveLayerAlpha(max, max2, min, min2, (int) (childAt3.getAlpha() * 255.0f), 31);
                            } else {
                                canvas2 = canvas;
                                canvas2.save();
                            }
                            canvas2.clipRect(max, max2, min, getMeasuredHeight());
                            canvas2.translate(childAt3.getX() + df5Var.getLeft(), childAt3.getY() + df5Var.getY());
                            float alpha = uf5Var.H4.getAlpha() / 100.0f;
                            rectF.set(0.0f, 0.0f, childAt3.getMeasuredWidth(), (int) (((uf5Var.I4.getClipHeight() - uf5Var.I4.getMeasuredHeight()) * (1.0f - f73.g.getInterpolation(1.0f - alpha))) + uf5Var.I4.getMeasuredHeight()));
                            ji5 ji5Var5 = uf5Var.I4;
                            paint.getColor();
                            vva[] vvaVarArr = ji5Var5.d;
                            if (TextUtils.isEmpty(vvaVarArr[4].getText())) {
                                alpha = 0.0f;
                            }
                            vvaVarArr[4].setFullAlpha(alpha);
                            vvaVarArr[4].h(0, 0);
                            ji5Var5.invalidate();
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
        if (ji5Var4 != null) {
            if (uf5Var.V3) {
                canvas3 = canvas;
            } else {
                canvas3 = canvas;
                canvas3.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), uf5Var.H4);
            }
            float y5 = df5Var.getY();
            float[] fArr2 = new float[8];
            Path path2 = new Path();
            int childCount2 = df5Var.getChildCount();
            float y6 = df5Var.getY() + df5Var.getMeasuredHeight();
            if (uf5Var.M4) {
                int i7 = 0;
                while (true) {
                    if (i7 >= childCount2) {
                        ji5Var = null;
                        break;
                    }
                    View childAt4 = df5Var.getChildAt(i7);
                    ji5Var = uf5Var.I4;
                    if (childAt4 == ji5Var) {
                        break;
                    } else {
                        i7++;
                    }
                }
            } else {
                ji5Var = uf5Var.I4;
            }
            if (ji5Var != null && y5 < y6) {
                canvas3.save();
                if (uf5Var.L4 == null) {
                    f3 = 255.0f;
                    canvas3.clipRect(0.0f, (1.0f - uf5Var.S3) * y5, getMeasuredWidth(), (getMeasuredHeight() * uf5Var.S3) + ((1.0f - uf5Var.S3) * y6));
                } else {
                    f3 = 255.0f;
                }
                if (uf5Var.M4) {
                    measuredWidth = ((ud5Var.getMeasuredWidth() + ud5Var.getTop()) * uf5Var.S3) + ((1.0f - uf5Var.S3) * (ji5Var.getY() + df5Var.getY()));
                    left = (ud5Var.getLeft() * uf5Var.S3) + ((1.0f - uf5Var.S3) * (ji5Var.getX() + df5Var.getLeft()));
                } else {
                    measuredWidth = ud5Var.getMeasuredWidth() + ud5Var.getTop();
                    left = ud5Var.getLeft();
                }
                float f14 = measuredWidth;
                canvas3.translate(left, f14);
                if (uf5Var.M4) {
                    fArr = fArr2;
                    path = path2;
                    ji5Var2 = ji5Var;
                    canvas3.save();
                } else {
                    fArr = fArr2;
                    ji5Var2 = ji5Var;
                    path = path2;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, ji5Var.getMeasuredWidth(), ji5Var.getClipHeight(), (int) (uf5Var.S3 * f3), 31);
                }
                float clipHeight = (int) (((ji5Var2.getClipHeight() - ji5Var2.getMeasuredHeight()) * (1.0f - f73.g.getInterpolation(1.0f - uf5Var.S3))) + ji5Var2.getMeasuredHeight());
                rectF.set(0.0f, 0.0f, ji5Var2.getMeasuredWidth(), clipHeight);
                ji5 ji5Var6 = ji5Var2;
                ji5Var6.setProgressToAvatarPreview(uf5Var.M4 ? uf5Var.S3 : 1.0f);
                for (int i8 = 0; i8 < 4; i8++) {
                    fArr[i8] = (1.0f - uf5Var.S3) * bm.M(13.0f);
                    fArr[i8 + 4] = bm.M(13.0f);
                }
                path.reset();
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                path.close();
                canvas3.drawPath(path, paint);
                ji5Var6.draw(canvas3);
                canvas3.restore();
                canvas3.restore();
                if (uf5Var.T3 != null) {
                    float f15 = f14 + clipHeight;
                    float measuredWidth2 = (getMeasuredWidth() - uf5Var.T3.getMeasuredWidth()) - bm.M(14.0f);
                    if (uf5Var.S3 != 1.0f) {
                        canvas3.saveLayerAlpha(measuredWidth2, f15, uf5Var.T3.getMeasuredWidth() + measuredWidth2, uf5Var.T3.getMeasuredHeight() + f15, (int) (uf5Var.S3 * f3), 31);
                    } else {
                        canvas3.save();
                    }
                    uf5Var.T3.setTranslationX(measuredWidth2 - r4.getLeft());
                    uf5Var.T3.setTranslationY(f15 - r4.getTop());
                    float f16 = (uf5Var.S3 * 0.2f) + 0.8f;
                    canvas3.scale(f16, f16, (uf5Var.T3.getMeasuredWidth() / 2.0f) + measuredWidth2, f15);
                    canvas3.translate(measuredWidth2, f15);
                    uf5Var.T3.draw(canvas3);
                    canvas3.restore();
                }
            }
            if (uf5Var.R3.n) {
                return;
            }
            canvas3.save();
            if (uf5Var.M4 && uf5Var.L4 == null) {
                canvas3.clipRect(0.0f, (1.0f - uf5Var.S3) * y5, getMeasuredWidth(), (getMeasuredHeight() * uf5Var.S3) + ((1.0f - uf5Var.S3) * y6));
            }
            canvas3.scale(ud5Var.getScaleX(), ud5Var.getScaleY(), ud5Var.getX(), ud5Var.getY());
            canvas3.translate(ud5Var.getX(), ud5Var.getY());
            ud5Var.draw(canvas3);
            canvas3.restore();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        uf5 uf5Var = this.e0;
        dd5 dd5Var = uf5Var.k1;
        md5 md5Var = uf5Var.a4;
        df5 df5Var = uf5Var.F1;
        qd5 qd5Var = uf5Var.P3;
        if (uf5Var.g4) {
            if (view == df5Var) {
                int childCount = df5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = df5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == qd5Var || view == dd5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (uf5.r5 || qd5Var.c != 1.0f || (view != uf5Var.D1 && view != uf5Var.V1 && view != uf5Var.C1 && view != uf5Var.T2 && view != uf5Var.q3)) {
            if (uf5Var.r4 && view == qd5Var) {
                canvas.save();
                canvas.translate(md5Var.getX() + qd5Var.getX(), md5Var.getY() + qd5Var.getY());
                md5Var.draw(canvas);
                canvas.restore();
                return true;
            }
            if (view != uf5Var.o4 && view != uf5Var.T3 && view != uf5Var.I4 && (!uf5Var.Z3 || !uf5Var.V3 || (view != df5Var && view != dd5Var && view != uf5Var.R1 && view != uf5Var.g3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override // mwa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e0.O1.I();
    }

    @Override // mwa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e0.O1.K();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int M = bm.M(74.0f);
        uf5 uf5Var = this.e0;
        ImageReceiver imageReceiver = uf5Var.O1;
        Drawable drawable = uf5Var.U1;
        qd5 qd5Var = uf5Var.P3;
        float f2 = uf5Var.o2 - M;
        int M2 = bm.M(15.0f) + getMeasuredHeight();
        int i = uf5Var.r0;
        int i2 = M2 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - uf5Var.r0) / ((M - uf5Var.r0) - bm.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - r2) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        uf5Var.J1();
        if (qd5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                cyb.q0.setColor(uf5Var.K3);
                float f3 = uf5Var.s0;
                float f4 = uf5Var.r0 + paddingTop;
                float measuredWidth = getMeasuredWidth() - uf5Var.s0;
                float M3 = uf5Var.r0 + paddingTop + bm.M(24.0f);
                RectF rectF = this.V;
                rectF.set(f3, f4, measuredWidth, M3);
                canvas.drawRoundRect(rectF, bm.M(12.0f) * f, bm.M(12.0f) * f, cyb.q0);
            }
            cyb.q0.setColor(Color.argb((int) (uf5Var.D1.getAlpha() * 255.0f), (int) (Color.red(uf5Var.K3) * 0.8f), (int) (Color.green(uf5Var.K3) * 0.8f), (int) (Color.blue(uf5Var.K3) * 0.8f)));
            canvas.drawRect(uf5Var.s0, 0.0f, getMeasuredWidth() - uf5Var.s0, (int) (uf5Var.f0 * 1.0f), cyb.q0);
            me5 me5Var = uf5Var.p2;
            if (me5Var != null) {
                cyb.q0.setColor(me5Var.getBackgroundColor());
                canvas.drawRect(uf5Var.s0, 0.0f, getMeasuredWidth() - uf5Var.s0, (int) (uf5Var.f0 * 1.0f), cyb.q0);
            }
        }
        if (qd5Var.c != 0.0f) {
            cyb.q0.setColor(hp2.o(cyb.v0(null, cyb.Pg, false), (int) (qd5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), cyb.q0);
        }
        imageReceiver.i0((getMeasuredWidth() / 2.0f) - bm.M(30.0f), (getMeasuredHeight() / 2.0f) - bm.M(30.0f), bm.M(60.0f), bm.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        uf5 uf5Var = this.e0;
        ud5 ud5Var = uf5Var.o4;
        if (uf5Var.I4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = uf5Var.T3.getX();
            float y2 = uf5Var.T3.getY();
            float x3 = uf5Var.T3.getX() + uf5Var.T3.getMeasuredWidth();
            float y3 = uf5Var.T3.getY() + uf5Var.T3.getMeasuredHeight();
            RectF rectF = this.V;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(ud5Var.getX(), ud5Var.getY(), ud5Var.getX() + ud5Var.getMeasuredWidth(), ud5Var.getY() + ud5Var.getMeasuredWidth() + uf5Var.I4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                uf5Var.O0(true);
                return true;
            }
        }
        if (motionEvent.getAction() != 0 || uf5Var.o2 == 0.0f || motionEvent.getY() >= uf5Var.o2 - bm.M(37.0f) || uf5Var.D1.getAlpha() != 0.0f || uf5Var.U3 || uf5Var.p2 != null || uf5Var.P3.b) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        uf5Var.dismiss();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        uf5 uf5Var = this.e0;
        if (uf5Var.I4 == null || i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        uf5Var.O0(true);
        return true;
    }

    @Override // mwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        uf5 uf5Var = this.e0;
        View view = uf5Var.w4;
        View view2 = uf5Var.v4;
        dd5 dd5Var = uf5Var.k1;
        qd5 qd5Var = uf5Var.P3;
        df5 df5Var = uf5Var.F1;
        if (uf5.r5 && this.b0 != uf5Var.u4 && this.c0) {
            f = df5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.b0 = uf5Var.u4;
        qd5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        qd5Var.s = false;
        uf5Var.A1();
        this.c0 = true;
        if (!z2 || df5Var.getLeft() == f) {
            return;
        }
        float left = f - df5Var.getLeft();
        df5Var.setTranslationX(left);
        dd5Var.setTranslationX(left);
        view2.setTranslationX(left);
        view.setTranslationX(left);
        ViewPropertyAnimator duration = df5Var.animate().translationX(0.0f).setDuration(350L);
        f73 f73Var = f73.f;
        duration.setInterpolator(f73Var).start();
        view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(f73Var).start();
        view.animate().translationX(0.0f).setDuration(350L).setInterpolator(f73Var).start();
        dd5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(f73Var).start();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int M;
        int i3;
        int e;
        uf5 uf5Var = this.e0;
        ce5 ce5Var = uf5Var.v1;
        jd5 jd5Var = uf5Var.C1;
        LinearLayout linearLayout = uf5Var.q3;
        oe5 oe5Var = uf5Var.D1;
        ci5 ci5Var = uf5Var.c4;
        ag5 ag5Var = uf5Var.d4;
        rh4 rh4Var = uf5Var.N1;
        twc twcVar = uf5Var.r1;
        vva vvaVar = uf5Var.J1;
        View view = uf5Var.V1;
        View view2 = uf5Var.w4;
        View view3 = uf5Var.v4;
        ArrayList arrayList = uf5Var.N3;
        vva vvaVar2 = uf5Var.L1;
        ae5 ae5Var = uf5Var.w1;
        ArrayList arrayList2 = uf5Var.O3;
        dg9 dg9Var = uf5Var.b4;
        qd5 qd5Var = uf5Var.P3;
        df5 df5Var = uf5Var.F1;
        md5 md5Var = uf5Var.a4;
        int size = View.MeasureSpec.getSize(i2);
        this.U = true;
        boolean z2 = View.MeasureSpec.getSize(i) > size && !bm.R1();
        LaunchActivity launchActivity = uf5Var.X1;
        if (launchActivity != null && bm.I1(launchActivity)) {
            z2 = uf5.q5;
        }
        View.MeasureSpec.getSize(i);
        qd5Var.getClass();
        boolean z3 = bm.R1() && View.MeasureSpec.getSize(i) > size && !uf5Var.d1();
        if (uf5.q5 != z2) {
            uf5.q5 = z2;
            if (twcVar.getMeasuredWidth() == 0) {
                int i4 = twcVar.getLayoutParams().width;
            }
            uf5Var.V = false;
            rh4Var.x1(uf5.q5 ? 6 : 2);
            df5Var.d0();
            md5Var.d0();
            this.a0 = true;
            TextView textView = uf5Var.H1;
            if (textView != null) {
                textView.setVisibility(!uf5.q5 ? 0 : 8);
            }
        }
        if (uf5.r5 != z3) {
            uf5.r5 = z3;
            dg9Var.setVisibility(z3 ? 0 : 8);
            df5Var.d0();
            md5Var.d0();
            z = true;
            this.a0 = true;
        } else {
            z = true;
        }
        if (this.a0) {
            uf5Var.y0(z);
            uf5Var.E1.f();
            ag5Var.G(dg9Var, false);
            if (uf5.r5) {
                ci5Var.I(dg9Var, false);
            }
            dg9Var.setVisibility(uf5.r5 ? 0 : 8);
            ci5Var.H(dg9Var, uf5.r5 && !qd5Var.b, true);
            boolean z4 = uf5.r5;
            uf5Var.B4 = !z4 || qd5Var.b;
            boolean z5 = !z4 && qd5Var.b;
            ag5Var.F(md5Var, z5);
            md5Var.setVisibility(z5 ? 0 : 8);
            df5Var.setVisibility((uf5.r5 || !qd5Var.b) ? 0 : 8);
            rh4Var.x1(uf5.q5 ? 6 : 2);
            uf5Var.G1(false, false);
            df5Var.d0();
            md5Var.d0();
            bm.Y3(df5Var);
            this.a0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            qd5Var.setIsTablet(uf5.r5);
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ((vg5) arrayList2.get(i5)).j(true);
            }
        }
        int paddingTop = (size - getPaddingTop()) - (uf5Var.d1() ? bm.M(72.0f) : bm.M(245.0f));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) qd5Var.getLayoutParams();
        if (uf5.r5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) uf5Var.Y1[i6].getLayoutParams();
            if (uf5.r5) {
                layoutParams2.rightMargin = bm.M(328.0f);
            } else {
                layoutParams2.rightMargin = bm.M(8.0f);
            }
        }
        if (dg9Var != null) {
            ((FrameLayout.LayoutParams) dg9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (ae5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) ae5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        int M2 = bm.M(uf5Var.d1() ? 40.0f : 90.0f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) df5Var.getLayoutParams();
        if (uf5.r5) {
            layoutParams3.gravity = uf5Var.u4 ? 5 : 1;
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
            if (uf5.q5) {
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
        if (!uf5.q5 || uf5.r5) {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M2;
            if (uf5.r5) {
                layoutParams4.gravity = uf5Var.u4 ? 85 : 81;
                layoutParams4.width = bm.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M2;
            if (uf5.r5) {
                layoutParams5.gravity = uf5Var.u4 ? 85 : 81;
                layoutParams5.width = bm.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        } else {
            view3.setVisibility(8);
            view2.setVisibility(8);
        }
        if (uf5.q5) {
            md5Var.setPadding(0, bm.M(9.0f), 0, bm.M(9.0f));
        } else {
            md5Var.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) uf5Var.k1.getLayoutParams();
        if (uf5.r5) {
            layoutParams6.width = bm.M(320.0f);
            layoutParams6.height = bm.M(120.0f);
            layoutParams6.gravity = uf5Var.u4 ? 85 : 81;
            layoutParams6.rightMargin = 0;
        } else if (uf5.q5) {
            layoutParams6.width = bm.M(f);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = bm.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (!uf5.q5 || uf5.r5) {
            ((FrameLayout.LayoutParams) oe5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) jd5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        } else {
            ((FrameLayout.LayoutParams) oe5Var.getLayoutParams()).rightMargin = bm.M(f);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = bm.M(f);
            ((FrameLayout.LayoutParams) jd5Var.getLayoutParams()).rightMargin = bm.M(f);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = bm.M(f);
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) md5Var.getLayoutParams();
        if (uf5.q5) {
            if (!((nb6) md5Var.getLayoutManager()).o) {
                ((nb6) md5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = bm.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = bm.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((nb6) md5Var.getLayoutManager()).o) {
                ((nb6) md5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = bm.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = bm.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        ce5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) ce5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (ae5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) ae5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(bm.M(259.0f), (paddingTop / 5) * 3);
        if (uf5.r5) {
            e = 0;
            i3 = 0;
        } else {
            i3 = 0;
            e = d37.e(8.0f, paddingTop - max, 0);
        }
        if (df5Var.getPaddingTop() != e || df5Var.getPaddingBottom() != M) {
            df5Var.setPadding(i3, e, i3, M);
        }
        if (vvaVar2 != null) {
            int M5 = ((bm.M(60.0f) + (paddingTop - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) vvaVar.getLayoutParams();
            layoutParams9.topMargin = M5 - bm.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) vvaVar2.getLayoutParams();
            layoutParams10.topMargin = bm.M(80.0f) + M5;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) uf5Var.K1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (bm.M(20.0f) + layoutParams10.topMargin <= size - bm.M(231.0f)) {
                    vvaVar.setVisibility(0);
                    vvaVar2.setVisibility(0);
                    layoutParams11.topMargin = M5;
                }
            }
            vvaVar.setVisibility(4);
            vvaVar2.setVisibility(4);
            layoutParams11.topMargin = M5 - bm.M(20.0f);
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ((vg5) arrayList.get(i7)).g(qd5Var.b, true);
        }
        this.U = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.W) {
            this.W = measuredHeight;
            uf5Var.O0(false);
        }
        uf5Var.f4.f = getMeasuredWidth();
        uf5Var.J0();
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
        this.e0.J1();
    }
}
