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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class tc5 extends bua {
    public boolean q0;
    public final RectF r0;
    public int s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public final HashMap w0;
    public final /* synthetic */ nd5 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc5(nd5 nd5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.x0 = nd5Var;
        this.q0 = false;
        this.r0 = new RectF();
        this.w0 = new HashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03f1  */
    @Override // bua, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        boolean z;
        float f2;
        Canvas canvas2;
        Canvas canvas3;
        cg5 cg5Var;
        float f3;
        float measuredWidth;
        float left;
        float[] fArr;
        Path path;
        cg5 cg5Var2;
        ArrayList arrayList;
        HashMap hashMap;
        float x;
        float y;
        float x2;
        float y2;
        boolean z2;
        Shader.TileMode tileMode;
        nd5 nd5Var = this.x0;
        View view = nd5Var.w4;
        ArrayList arrayList2 = nd5Var.N3;
        he5 he5Var = nd5Var.R1;
        Paint paint = nd5Var.s2;
        eb5 eb5Var = nd5Var.a4;
        mb5 mb5Var = nd5Var.o4;
        ib5 ib5Var = nd5Var.P3;
        vc5 vc5Var = nd5Var.F1;
        boolean z3 = true;
        if (nd5Var.g4 || nd5Var.r4 || Build.VERSION.SDK_INT < 31 || !canvas.isHardwareAccelerated() || pl.n0) {
            f = 1.0f;
        } else {
            if (nd5Var.C4 == null) {
                nd5Var.C4 = new RenderNode("CallActivity.Blur");
                nd5Var.D4 = bua.getRenderNodeScale();
                ColorMatrix colorMatrix = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                float blurRadius = bua.getBlurRadius();
                RenderNode renderNode = nd5Var.C4;
                f = 1.0f;
                tileMode = Shader.TileMode.DECAL;
                renderNode.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(blurRadius, blurRadius, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix))));
                he5Var.setBlurRoot(this);
                RenderNode renderNode2 = nd5Var.C4;
                float f4 = nd5Var.D4;
                he5Var.V0 = renderNode2;
                he5Var.W0 = f4;
                gd6 gd6Var = nd5Var.g3;
                gd6Var.d = this;
                gd6Var.b = renderNode2;
                gd6Var.c = f4;
            } else {
                f = 1.0f;
            }
            int round = Math.round(getMeasuredWidth() / nd5Var.D4);
            int round2 = Math.round(getMeasuredHeight() / nd5Var.D4);
            nd5Var.g4 = true;
            nd5Var.C4.setPosition(0, 0, round, round2);
            RecordingCanvas beginRecording = nd5Var.C4.beginRecording();
            float f5 = f / nd5Var.D4;
            beginRecording.scale(f5, f5);
            dispatchDraw(beginRecording);
            nd5Var.C4.endRecording();
            nd5Var.g4 = false;
        }
        for (int i = 0; i < vc5Var.getChildCount(); i++) {
            View childAt = vc5Var.getChildAt(i);
            if (childAt instanceof cg5) {
                ((cg5) childAt).setDrawAvatar(true);
            }
            if (!(childAt instanceof ud5)) {
                if (childAt.getMeasuredWidth() != vc5Var.getMeasuredWidth()) {
                    childAt.setTranslationX((vc5Var.getMeasuredWidth() - childAt.getMeasuredWidth()) >> 1);
                } else {
                    childAt.setTranslationX(0.0f);
                }
            }
        }
        if (ib5Var.r == null) {
            z = true;
            for (int i2 = 0; i2 < eb5Var.getChildCount(); i2++) {
                ((sd5) eb5Var.getChildAt(i2)).setProgressToFullscreen(1.0f);
            }
        } else if (eb5Var.getVisibility() == 0) {
            HashMap hashMap2 = this.w0;
            hashMap2.clear();
            int i3 = 0;
            while (i3 < vc5Var.getChildCount()) {
                View childAt2 = vc5Var.getChildAt(i3);
                if (childAt2.isAttachedToWindow()) {
                    if (childAt2 instanceof ud5) {
                        vc5Var.getClass();
                        if (RecyclerView.S(childAt2) >= 0) {
                            ud5 ud5Var = (ud5) childAt2;
                            z2 = z3;
                            if (ud5Var.getRenderer() != ib5Var.E) {
                                hashMap2.put(ud5Var.getParticipant(), childAt2);
                            }
                        }
                    }
                    z2 = z3;
                    if (childAt2 instanceof cg5) {
                        vc5Var.getClass();
                        if (RecyclerView.S(childAt2) >= 0) {
                            cg5 cg5Var3 = (cg5) childAt2;
                            hashMap2.put(cg5Var3.getParticipant(), cg5Var3);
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
            while (i4 < eb5Var.getChildCount()) {
                sd5 sd5Var = (sd5) eb5Var.getChildAt(i4);
                View view2 = (View) hashMap2.get(sd5Var.getVideoParticipant());
                if (view2 == null) {
                    view2 = (View) hashMap2.get(sd5Var.getParticipant());
                }
                float f6 = ib5Var.c;
                if (!nd5Var.z4.k()) {
                    sd5Var.setAlpha(f);
                }
                if (view2 != null) {
                    if (view2 instanceof ud5) {
                        ud5 ud5Var2 = (ud5) view2;
                        x = (vc5Var.getX() + ud5Var2.getLeft()) - ib5Var.getLeft();
                        y = (vc5Var.getY() + ud5Var2.getTop()) - ib5Var.getTop();
                        x2 = eb5Var.getX() + sd5Var.getLeft();
                        y2 = eb5Var.getY() + sd5Var.getTop();
                        hashMap = hashMap2;
                    } else {
                        x = ((vc5Var.getX() + r6.getLeft()) - ib5Var.getLeft()) + r6.getAvatarImageView().getLeft() + (r6.getAvatarImageView().getMeasuredWidth() >> 1);
                        y = ((vc5Var.getY() + r6.getTop()) - ib5Var.getTop()) + r6.getAvatarImageView().getTop() + (r6.getAvatarImageView().getMeasuredHeight() >> 1);
                        x2 = eb5Var.getX() + sd5Var.getLeft() + (sd5Var.getMeasuredWidth() >> 1);
                        hashMap = hashMap2;
                        y2 = eb5Var.getY() + sd5Var.getTop() + (sd5Var.getMeasuredHeight() >> 1);
                        ((cg5) view2).setDrawAvatar(false);
                    }
                    float f7 = 1.0f - f6;
                    sd5Var.setTranslationX((x - x2) * f7);
                    sd5Var.setTranslationY((y - y2) * f7);
                    sd5Var.setScaleX(1.0f);
                    sd5Var.setScaleY(1.0f);
                    sd5Var.setProgressToFullscreen(f6);
                } else {
                    hashMap = hashMap2;
                    sd5Var.setScaleX(1.0f);
                    sd5Var.setScaleY(1.0f);
                    sd5Var.setTranslationX(0.0f);
                    sd5Var.setTranslationY(0.0f);
                    sd5Var.setProgressToFullscreen(1.0f);
                    if (sd5Var.getRenderer() == null) {
                        sd5Var.setAlpha(f6);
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
            ne5 ne5Var = (ne5) arrayList2.get(i5);
            td9 td9Var = nd5Var.b4;
            je5 je5Var = ne5Var.a;
            if (!ne5Var.h && !ne5Var.f && !ne5Var.P) {
                ne5Var.y0 = false;
                float f8 = ib5Var.c;
                if (ne5Var.r || ne5Var.b) {
                    arrayList = arrayList2;
                    ud5 ud5Var3 = ne5Var.c;
                    if (ud5Var3 == null && ne5Var.e == null) {
                        ne5Var.setTranslationX(0.0f);
                        ne5Var.setTranslationY(0.0f);
                    } else {
                        ud5 ud5Var4 = ne5Var.e;
                        if (ud5Var4 != null) {
                            ud5Var3 = ud5Var4;
                        } else {
                            td9Var = vc5Var;
                        }
                        float x3 = ((td9Var.getX() + ud5Var3.getX()) - ne5Var.getLeft()) - ib5Var.getLeft();
                        float y3 = ((td9Var.getY() + (ud5Var3.getY() + pl.M(2.0f))) - ne5Var.getTop()) - ib5Var.getTop();
                        float f9 = 1.0f - f8;
                        float f10 = f8 * 0.0f;
                        ne5Var.setTranslationX((x3 * f9) + f10);
                        ne5Var.setTranslationY((y3 * f9) + f10);
                    }
                    je5Var.setRoundCorners(pl.M(8.0f));
                    sd5 sd5Var2 = ne5Var.d;
                    if (sd5Var2 != null) {
                        sd5Var2.setAlpha(f8);
                    }
                    if (!ne5Var.b && ne5Var.c == null && ne5Var.e == null) {
                        ne5Var.setAlpha(f8);
                    } else if (!ne5Var.F) {
                        ne5Var.setAlpha(1.0f);
                    }
                } else {
                    sd5 sd5Var3 = ne5Var.d;
                    if (sd5Var3 != null) {
                        eb5Var.getClass();
                        if (RecyclerView.S(sd5Var3) == -1 ? z : false) {
                            ne5Var.setAlpha(ne5Var.d.getAlpha());
                        } else if (ne5Var.c == null) {
                            if (ne5Var.w && !ne5Var.F) {
                                ne5Var.setAlpha(f8);
                            }
                            ne5Var.d.setAlpha(f8);
                            f8 = 1.0f;
                        } else {
                            ne5Var.d.setAlpha(1.0f);
                            if (ne5Var.w && !ne5Var.F) {
                                ne5Var.setAlpha(1.0f);
                            }
                        }
                        ne5Var.setTranslationX((eb5Var.getX() + ne5Var.d.getX()) - ne5Var.getLeft());
                        float f11 = 1.0f - f8;
                        ne5Var.setTranslationY((eb5Var.getY() + (ne5Var.d.getY() + (pl.M(2.0f) * f11))) - ne5Var.getTop());
                        je5Var.setRoundCorners((pl.M(8.0f) * f11) + (pl.M(13.0f) * f8));
                    } else {
                        ud5 ud5Var5 = ne5Var.c;
                        if (ud5Var5 != null || ne5Var.e != null) {
                            ud5 ud5Var6 = ne5Var.e;
                            if (ud5Var6 == null) {
                                td9Var = vc5Var;
                            } else if (ud5Var5 != null) {
                                arrayList = arrayList2;
                                if (!nd5.r5 || ne5Var.y.b) {
                                    td9Var = vc5Var;
                                } else {
                                    ud5Var5 = ud5Var6;
                                }
                                ne5Var.setTranslationX(((td9Var.getX() + ud5Var5.getX()) - ne5Var.getLeft()) - ib5Var.getLeft());
                                ne5Var.setTranslationY(((td9Var.getY() + (ud5Var5.getY() + pl.M(2.0f))) - ne5Var.getTop()) - ib5Var.getTop());
                                je5Var.setRoundCorners(pl.M(8.0f));
                                if (ne5Var.w && !ne5Var.F) {
                                    if (nd5.r5) {
                                        ne5Var.y0 = z;
                                        ne5Var.setAlpha(ud5Var5.getAlpha() * (1.0f - f8));
                                    } else if (ne5Var.c != null && ne5Var.e == null) {
                                        ne5Var.setAlpha(ud5Var5.getAlpha() * f8);
                                    }
                                }
                            } else {
                                ud5Var5 = ud5Var6;
                            }
                            arrayList = arrayList2;
                            ne5Var.setTranslationX(((td9Var.getX() + ud5Var5.getX()) - ne5Var.getLeft()) - ib5Var.getLeft());
                            ne5Var.setTranslationY(((td9Var.getY() + (ud5Var5.getY() + pl.M(2.0f))) - ne5Var.getTop()) - ib5Var.getTop());
                            je5Var.setRoundCorners(pl.M(8.0f));
                            if (ne5Var.w) {
                                if (nd5.r5) {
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
        boolean z4 = nd5.r5;
        View view3 = nd5Var.v4;
        if (z4) {
            f2 = 1.0f;
            view3.setAlpha(1.0f);
            view.setAlpha(1.0f);
        } else {
            f2 = 1.0f;
            view3.setAlpha(1.0f - ib5Var.c);
            view.setAlpha(1.0f - ib5Var.c);
        }
        if (ib5Var.M0) {
            vc5Var.setAlpha(f2 - ib5Var.c);
        } else {
            vc5Var.setAlpha(f2);
        }
        super.dispatchDraw(canvas);
        if (nd5Var.r4) {
            return;
        }
        boolean z5 = nd5Var.U3;
        cg5 cg5Var4 = nd5Var.I4;
        RectF rectF = this.r0;
        if (!z5) {
            if (cg5Var4 != null) {
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), nd5Var.H4);
                float y4 = vc5Var.getY();
                vc5Var.getY();
                vc5Var.getMeasuredHeight();
                if (!nd5Var.M4) {
                    if (nd5Var.L4 == null) {
                        ne5 ne5Var2 = nd5Var.K4;
                        if (ne5Var2 == null || !ne5Var2.w) {
                            return;
                        }
                        canvas.save();
                        canvas.translate(ib5Var.getX() + nd5Var.K4.getX(), ib5Var.getY() + nd5Var.K4.getY());
                        nd5Var.K4.draw(canvas);
                        canvas.restore();
                        return;
                    }
                    canvas.save();
                    canvas.translate(ib5Var.getX() + eb5Var.getX() + nd5Var.L4.getX(), ib5Var.getY() + eb5Var.getY() + nd5Var.L4.getY());
                    if (nd5Var.L4.getRenderer() == null || !nd5Var.L4.getRenderer().w || nd5Var.L4.getRenderer().b) {
                        nd5Var.L4.draw(canvas);
                    } else {
                        nd5Var.L4.getRenderer().draw(canvas);
                    }
                    nd5Var.L4.c(canvas);
                    canvas.restore();
                    return;
                }
                int childCount = vc5Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt3 = vc5Var.getChildAt(i6);
                    if (childAt3 == nd5Var.I4) {
                        float max = Math.max(vc5Var.getLeft(), childAt3.getX() + vc5Var.getLeft());
                        float max2 = Math.max(y4, childAt3.getY() + vc5Var.getY());
                        float min = Math.min(vc5Var.getRight(), childAt3.getX() + vc5Var.getLeft() + childAt3.getMeasuredWidth());
                        float min2 = Math.min(vc5Var.getY() + vc5Var.getMeasuredHeight(), childAt3.getY() + vc5Var.getY() + nd5Var.I4.getClipHeight());
                        if (max2 < min2) {
                            if (childAt3.getAlpha() != 1.0f) {
                                canvas2 = canvas;
                                canvas2.saveLayerAlpha(max, max2, min, min2, (int) (childAt3.getAlpha() * 255.0f), 31);
                            } else {
                                canvas2 = canvas;
                                canvas2.save();
                            }
                            canvas2.clipRect(max, max2, min, getMeasuredHeight());
                            canvas2.translate(childAt3.getX() + vc5Var.getLeft(), childAt3.getY() + vc5Var.getY());
                            float alpha = nd5Var.H4.getAlpha() / 100.0f;
                            rectF.set(0.0f, 0.0f, childAt3.getMeasuredWidth(), (int) (((nd5Var.I4.getClipHeight() - nd5Var.I4.getMeasuredHeight()) * (1.0f - j63.g.getInterpolation(1.0f - alpha))) + nd5Var.I4.getMeasuredHeight()));
                            cg5 cg5Var5 = nd5Var.I4;
                            paint.getColor();
                            gta[] gtaVarArr = cg5Var5.d;
                            if (TextUtils.isEmpty(gtaVarArr[4].getText())) {
                                alpha = 0.0f;
                            }
                            gtaVarArr[4].setFullAlpha(alpha);
                            gtaVarArr[4].h(0, 0);
                            cg5Var5.invalidate();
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
        if (cg5Var4 != null) {
            if (nd5Var.V3) {
                canvas3 = canvas;
            } else {
                canvas3 = canvas;
                canvas3.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), nd5Var.H4);
            }
            float y5 = vc5Var.getY();
            float[] fArr2 = new float[8];
            Path path2 = new Path();
            int childCount2 = vc5Var.getChildCount();
            float y6 = vc5Var.getY() + vc5Var.getMeasuredHeight();
            if (nd5Var.M4) {
                int i7 = 0;
                while (true) {
                    if (i7 >= childCount2) {
                        cg5Var = null;
                        break;
                    }
                    View childAt4 = vc5Var.getChildAt(i7);
                    cg5Var = nd5Var.I4;
                    if (childAt4 == cg5Var) {
                        break;
                    } else {
                        i7++;
                    }
                }
            } else {
                cg5Var = nd5Var.I4;
            }
            if (cg5Var != null && y5 < y6) {
                canvas3.save();
                if (nd5Var.L4 == null) {
                    f3 = 255.0f;
                    canvas3.clipRect(0.0f, (1.0f - nd5Var.S3) * y5, getMeasuredWidth(), (getMeasuredHeight() * nd5Var.S3) + ((1.0f - nd5Var.S3) * y6));
                } else {
                    f3 = 255.0f;
                }
                if (nd5Var.M4) {
                    measuredWidth = ((mb5Var.getMeasuredWidth() + mb5Var.getTop()) * nd5Var.S3) + ((1.0f - nd5Var.S3) * (cg5Var.getY() + vc5Var.getY()));
                    left = (mb5Var.getLeft() * nd5Var.S3) + ((1.0f - nd5Var.S3) * (cg5Var.getX() + vc5Var.getLeft()));
                } else {
                    measuredWidth = mb5Var.getMeasuredWidth() + mb5Var.getTop();
                    left = mb5Var.getLeft();
                }
                float f12 = measuredWidth;
                canvas3.translate(left, f12);
                if (nd5Var.M4) {
                    fArr = fArr2;
                    path = path2;
                    cg5Var2 = cg5Var;
                    canvas3.save();
                } else {
                    fArr = fArr2;
                    cg5Var2 = cg5Var;
                    path = path2;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, cg5Var.getMeasuredWidth(), cg5Var.getClipHeight(), (int) (nd5Var.S3 * f3), 31);
                }
                float clipHeight = (int) (((cg5Var2.getClipHeight() - cg5Var2.getMeasuredHeight()) * (1.0f - j63.g.getInterpolation(1.0f - nd5Var.S3))) + cg5Var2.getMeasuredHeight());
                rectF.set(0.0f, 0.0f, cg5Var2.getMeasuredWidth(), clipHeight);
                cg5 cg5Var6 = cg5Var2;
                cg5Var6.setProgressToAvatarPreview(nd5Var.M4 ? nd5Var.S3 : 1.0f);
                for (int i8 = 0; i8 < 4; i8++) {
                    fArr[i8] = (1.0f - nd5Var.S3) * pl.M(13.0f);
                    fArr[i8 + 4] = pl.M(13.0f);
                }
                path.reset();
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                path.close();
                canvas3.drawPath(path, paint);
                cg5Var6.draw(canvas3);
                canvas3.restore();
                canvas3.restore();
                if (nd5Var.T3 != null) {
                    float f13 = f12 + clipHeight;
                    float measuredWidth2 = (getMeasuredWidth() - nd5Var.T3.getMeasuredWidth()) - pl.M(14.0f);
                    if (nd5Var.S3 != 1.0f) {
                        canvas3.saveLayerAlpha(measuredWidth2, f13, nd5Var.T3.getMeasuredWidth() + measuredWidth2, nd5Var.T3.getMeasuredHeight() + f13, (int) (nd5Var.S3 * f3), 31);
                    } else {
                        canvas3.save();
                    }
                    nd5Var.T3.setTranslationX(measuredWidth2 - r4.getLeft());
                    nd5Var.T3.setTranslationY(f13 - r4.getTop());
                    float f14 = (nd5Var.S3 * 0.2f) + 0.8f;
                    canvas3.scale(f14, f14, (nd5Var.T3.getMeasuredWidth() / 2.0f) + measuredWidth2, f13);
                    canvas3.translate(measuredWidth2, f13);
                    nd5Var.T3.draw(canvas3);
                    canvas3.restore();
                }
            }
            if (nd5Var.R3.n) {
                return;
            }
            canvas3.save();
            if (nd5Var.M4 && nd5Var.L4 == null) {
                canvas3.clipRect(0.0f, (1.0f - nd5Var.S3) * y5, getMeasuredWidth(), (getMeasuredHeight() * nd5Var.S3) + ((1.0f - nd5Var.S3) * y6));
            }
            canvas3.scale(mb5Var.getScaleX(), mb5Var.getScaleY(), mb5Var.getX(), mb5Var.getY());
            canvas3.translate(mb5Var.getX(), mb5Var.getY());
            mb5Var.draw(canvas3);
            canvas3.restore();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        nd5 nd5Var = this.x0;
        va5 va5Var = nd5Var.k1;
        eb5 eb5Var = nd5Var.a4;
        vc5 vc5Var = nd5Var.F1;
        ib5 ib5Var = nd5Var.P3;
        if (nd5Var.g4) {
            if (view == vc5Var) {
                int childCount = vc5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = vc5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == ib5Var || view == va5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (nd5.r5 || ib5Var.c != 1.0f || (view != nd5Var.D1 && view != nd5Var.V1 && view != nd5Var.C1 && view != nd5Var.T2 && view != nd5Var.q3)) {
            if (nd5Var.r4 && view == ib5Var) {
                canvas.save();
                canvas.translate(eb5Var.getX() + ib5Var.getX(), eb5Var.getY() + ib5Var.getY());
                eb5Var.draw(canvas);
                canvas.restore();
                return true;
            }
            if (view != nd5Var.o4 && view != nd5Var.T3 && view != nd5Var.I4 && (!nd5Var.Z3 || !nd5Var.V3 || (view != vc5Var && view != va5Var && view != nd5Var.R1 && view != nd5Var.g3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override // bua, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.x0.O1.I();
    }

    @Override // bua, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.x0.O1.K();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int M = pl.M(74.0f);
        nd5 nd5Var = this.x0;
        ImageReceiver imageReceiver = nd5Var.O1;
        Drawable drawable = nd5Var.U1;
        ib5 ib5Var = nd5Var.P3;
        float f2 = nd5Var.o2 - M;
        int M2 = pl.M(15.0f) + getMeasuredHeight();
        int i = nd5Var.r0;
        int i2 = M2 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - nd5Var.r0) / ((M - nd5Var.r0) - pl.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - r2) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        nd5Var.J1();
        if (ib5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                lvb.s0.setColor(nd5Var.K3);
                float f3 = nd5Var.s0;
                float f4 = nd5Var.r0 + paddingTop;
                float measuredWidth = getMeasuredWidth() - nd5Var.s0;
                float M3 = nd5Var.r0 + paddingTop + pl.M(24.0f);
                RectF rectF = this.r0;
                rectF.set(f3, f4, measuredWidth, M3);
                canvas.drawRoundRect(rectF, pl.M(12.0f) * f, pl.M(12.0f) * f, lvb.s0);
            }
            lvb.s0.setColor(Color.argb((int) (nd5Var.D1.getAlpha() * 255.0f), (int) (Color.red(nd5Var.K3) * 0.8f), (int) (Color.green(nd5Var.K3) * 0.8f), (int) (Color.blue(nd5Var.K3) * 0.8f)));
            canvas.drawRect(nd5Var.s0, 0.0f, getMeasuredWidth() - nd5Var.s0, (int) (nd5Var.f0 * 1.0f), lvb.s0);
            ec5 ec5Var = nd5Var.p2;
            if (ec5Var != null) {
                lvb.s0.setColor(ec5Var.getBackgroundColor());
                canvas.drawRect(nd5Var.s0, 0.0f, getMeasuredWidth() - nd5Var.s0, (int) (nd5Var.f0 * 1.0f), lvb.s0);
            }
        }
        if (ib5Var.c != 0.0f) {
            lvb.s0.setColor(mo2.o(lvb.w0(null, lvb.Xg, false), (int) (ib5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), lvb.s0);
        }
        imageReceiver.i0((getMeasuredWidth() / 2.0f) - pl.M(30.0f), (getMeasuredHeight() / 2.0f) - pl.M(30.0f), pl.M(60.0f), pl.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        nd5 nd5Var = this.x0;
        mb5 mb5Var = nd5Var.o4;
        if (nd5Var.I4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = nd5Var.T3.getX();
            float y2 = nd5Var.T3.getY();
            float x3 = nd5Var.T3.getX() + nd5Var.T3.getMeasuredWidth();
            float y3 = nd5Var.T3.getY() + nd5Var.T3.getMeasuredHeight();
            RectF rectF = this.r0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(mb5Var.getX(), mb5Var.getY(), mb5Var.getX() + mb5Var.getMeasuredWidth(), mb5Var.getY() + mb5Var.getMeasuredWidth() + nd5Var.I4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                nd5Var.O0(true);
                return true;
            }
        }
        if (motionEvent.getAction() != 0 || nd5Var.o2 == 0.0f || motionEvent.getY() >= nd5Var.o2 - pl.M(37.0f) || nd5Var.D1.getAlpha() != 0.0f || nd5Var.U3 || nd5Var.p2 != null || nd5Var.P3.b) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        nd5Var.dismiss();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        nd5 nd5Var = this.x0;
        if (nd5Var.I4 == null || i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        nd5Var.O0(true);
        return true;
    }

    @Override // bua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        nd5 nd5Var = this.x0;
        View view = nd5Var.w4;
        View view2 = nd5Var.v4;
        va5 va5Var = nd5Var.k1;
        ib5 ib5Var = nd5Var.P3;
        vc5 vc5Var = nd5Var.F1;
        if (nd5.r5 && this.u0 != nd5Var.u4 && this.v0) {
            f = vc5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.u0 = nd5Var.u4;
        ib5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        ib5Var.s = false;
        nd5Var.A1();
        this.v0 = true;
        if (!z2 || vc5Var.getLeft() == f) {
            return;
        }
        float left = f - vc5Var.getLeft();
        vc5Var.setTranslationX(left);
        va5Var.setTranslationX(left);
        view2.setTranslationX(left);
        view.setTranslationX(left);
        ViewPropertyAnimator duration = vc5Var.animate().translationX(0.0f).setDuration(350L);
        j63 j63Var = j63.f;
        duration.setInterpolator(j63Var).start();
        view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(j63Var).start();
        view.animate().translationX(0.0f).setDuration(350L).setInterpolator(j63Var).start();
        va5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(j63Var).start();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int M;
        int i3;
        int e;
        nd5 nd5Var = this.x0;
        ub5 ub5Var = nd5Var.v1;
        bb5 bb5Var = nd5Var.C1;
        LinearLayout linearLayout = nd5Var.q3;
        gc5 gc5Var = nd5Var.D1;
        vf5 vf5Var = nd5Var.c4;
        td5 td5Var = nd5Var.d4;
        vg4 vg4Var = nd5Var.N1;
        cuc cucVar = nd5Var.r1;
        gta gtaVar = nd5Var.J1;
        View view = nd5Var.V1;
        View view2 = nd5Var.w4;
        View view3 = nd5Var.v4;
        ArrayList arrayList = nd5Var.N3;
        gta gtaVar2 = nd5Var.L1;
        sb5 sb5Var = nd5Var.w1;
        ArrayList arrayList2 = nd5Var.O3;
        td9 td9Var = nd5Var.b4;
        ib5 ib5Var = nd5Var.P3;
        vc5 vc5Var = nd5Var.F1;
        eb5 eb5Var = nd5Var.a4;
        int size = View.MeasureSpec.getSize(i2);
        this.q0 = true;
        boolean z2 = View.MeasureSpec.getSize(i) > size && !pl.Q1();
        LaunchActivity launchActivity = nd5Var.X1;
        if (launchActivity != null && pl.H1(launchActivity)) {
            z2 = nd5.q5;
        }
        View.MeasureSpec.getSize(i);
        ib5Var.getClass();
        boolean z3 = pl.Q1() && View.MeasureSpec.getSize(i) > size && !nd5Var.d1();
        if (nd5.q5 != z2) {
            nd5.q5 = z2;
            if (cucVar.getMeasuredWidth() == 0) {
                int i4 = cucVar.getLayoutParams().width;
            }
            nd5Var.V = false;
            vg4Var.x1(nd5.q5 ? 6 : 2);
            vc5Var.c0();
            eb5Var.c0();
            this.t0 = true;
            TextView textView = nd5Var.H1;
            if (textView != null) {
                textView.setVisibility(!nd5.q5 ? 0 : 8);
            }
        }
        if (nd5.r5 != z3) {
            nd5.r5 = z3;
            td9Var.setVisibility(z3 ? 0 : 8);
            vc5Var.c0();
            eb5Var.c0();
            z = true;
            this.t0 = true;
        } else {
            z = true;
        }
        if (this.t0) {
            nd5Var.y0(z);
            nd5Var.E1.f();
            td5Var.G(td9Var, false);
            if (nd5.r5) {
                vf5Var.I(td9Var, false);
            }
            td9Var.setVisibility(nd5.r5 ? 0 : 8);
            vf5Var.H(td9Var, nd5.r5 && !ib5Var.b, true);
            boolean z4 = nd5.r5;
            nd5Var.B4 = !z4 || ib5Var.b;
            boolean z5 = !z4 && ib5Var.b;
            td5Var.F(eb5Var, z5);
            eb5Var.setVisibility(z5 ? 0 : 8);
            vc5Var.setVisibility((nd5.r5 || !ib5Var.b) ? 0 : 8);
            vg4Var.x1(nd5.q5 ? 6 : 2);
            nd5Var.G1(false, false);
            vc5Var.c0();
            eb5Var.c0();
            pl.X3(vc5Var);
            this.t0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            ib5Var.setIsTablet(nd5.r5);
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ((ne5) arrayList2.get(i5)).j(true);
            }
        }
        int paddingTop = (size - getPaddingTop()) - (nd5Var.d1() ? pl.M(72.0f) : pl.M(245.0f));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ib5Var.getLayoutParams();
        if (nd5.r5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) nd5Var.Y1[i6].getLayoutParams();
            if (nd5.r5) {
                layoutParams2.rightMargin = pl.M(328.0f);
            } else {
                layoutParams2.rightMargin = pl.M(8.0f);
            }
        }
        if (td9Var != null) {
            ((FrameLayout.LayoutParams) td9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (sb5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) sb5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        int M2 = pl.M(nd5Var.d1() ? 40.0f : 90.0f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) vc5Var.getLayoutParams();
        if (nd5.r5) {
            layoutParams3.gravity = nd5Var.u4 ? 5 : 1;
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
            if (nd5.q5) {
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
        if (!nd5.q5 || nd5.r5) {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M2;
            if (nd5.r5) {
                layoutParams4.gravity = nd5Var.u4 ? 85 : 81;
                layoutParams4.width = pl.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M2;
            if (nd5.r5) {
                layoutParams5.gravity = nd5Var.u4 ? 85 : 81;
                layoutParams5.width = pl.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        } else {
            view3.setVisibility(8);
            view2.setVisibility(8);
        }
        if (nd5.q5) {
            eb5Var.setPadding(0, pl.M(9.0f), 0, pl.M(9.0f));
        } else {
            eb5Var.setPadding(pl.M(9.0f), 0, pl.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) nd5Var.k1.getLayoutParams();
        if (nd5.r5) {
            layoutParams6.width = pl.M(320.0f);
            layoutParams6.height = pl.M(120.0f);
            layoutParams6.gravity = nd5Var.u4 ? 85 : 81;
            layoutParams6.rightMargin = 0;
        } else if (nd5.q5) {
            layoutParams6.width = pl.M(f);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = pl.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (!nd5.q5 || nd5.r5) {
            ((FrameLayout.LayoutParams) gc5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) bb5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        } else {
            ((FrameLayout.LayoutParams) gc5Var.getLayoutParams()).rightMargin = pl.M(f);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = pl.M(f);
            ((FrameLayout.LayoutParams) bb5Var.getLayoutParams()).rightMargin = pl.M(f);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = pl.M(f);
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) eb5Var.getLayoutParams();
        if (nd5.q5) {
            if (!((g96) eb5Var.getLayoutManager()).o) {
                ((g96) eb5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = pl.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = pl.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((g96) eb5Var.getLayoutManager()).o) {
                ((g96) eb5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = pl.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = pl.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        ub5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) ub5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (sb5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) sb5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(pl.M(259.0f), (paddingTop / 5) * 3);
        if (nd5.r5) {
            e = 0;
            i3 = 0;
        } else {
            i3 = 0;
            e = wx6.e(8.0f, paddingTop - max, 0);
        }
        if (vc5Var.getPaddingTop() != e || vc5Var.getPaddingBottom() != M) {
            vc5Var.setPadding(i3, e, i3, M);
        }
        if (gtaVar2 != null) {
            int M5 = ((pl.M(60.0f) + (paddingTop - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) gtaVar.getLayoutParams();
            layoutParams9.topMargin = M5 - pl.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) gtaVar2.getLayoutParams();
            layoutParams10.topMargin = pl.M(80.0f) + M5;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) nd5Var.K1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (pl.M(20.0f) + layoutParams10.topMargin <= size - pl.M(231.0f)) {
                    gtaVar.setVisibility(0);
                    gtaVar2.setVisibility(0);
                    layoutParams11.topMargin = M5;
                }
            }
            gtaVar.setVisibility(4);
            gtaVar2.setVisibility(4);
            layoutParams11.topMargin = M5 - pl.M(20.0f);
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ((ne5) arrayList.get(i7)).g(ib5Var.b, true);
        }
        this.q0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.s0) {
            this.s0 = measuredHeight;
            nd5Var.O0(false);
        }
        nd5Var.f4.f = getMeasuredWidth();
        nd5Var.J0();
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
