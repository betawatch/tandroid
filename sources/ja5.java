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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ja5 extends rpa {
    public boolean m0;
    public final RectF n0;
    public int o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public final HashMap s0;
    public final /* synthetic */ db5 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja5(db5 db5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.t0 = db5Var;
        this.m0 = false;
        this.n0 = new RectF();
        this.s0 = new HashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03f1  */
    @Override // rpa, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        boolean z;
        float f2;
        Canvas canvas2;
        Canvas canvas3;
        td5 td5Var;
        float f3;
        float measuredWidth;
        float left;
        float[] fArr;
        Path path;
        td5 td5Var2;
        ArrayList arrayList;
        HashMap hashMap;
        float x;
        float y;
        float x2;
        float y2;
        boolean z2;
        Shader.TileMode tileMode;
        db5 db5Var = this.t0;
        View view = db5Var.A4;
        ArrayList arrayList2 = db5Var.R3;
        xb5 xb5Var = db5Var.V1;
        Paint paint = db5Var.w2;
        u85 u85Var = db5Var.e4;
        c95 c95Var = db5Var.s4;
        y85 y85Var = db5Var.T3;
        la5 la5Var = db5Var.J1;
        boolean z3 = true;
        if (db5Var.k4 || db5Var.v4 || Build.VERSION.SDK_INT < 31 || !canvas.isHardwareAccelerated() || hm.m0) {
            f = 1.0f;
        } else {
            if (db5Var.G4 == null) {
                db5Var.G4 = new RenderNode("CallActivity.Blur");
                db5Var.H4 = rpa.getRenderNodeScale();
                ColorMatrix colorMatrix = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 8.5f, 0.0f, 0.5f, 0.0f, 0.0f, 8.5f, 0.0f, 0.0f, 0.5f, 0.0f, 8.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                float blurRadius = rpa.getBlurRadius();
                RenderNode renderNode = db5Var.G4;
                f = 1.0f;
                tileMode = Shader.TileMode.DECAL;
                renderNode.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(blurRadius, blurRadius, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix))));
                xb5Var.setBlurRoot(this);
                RenderNode renderNode2 = db5Var.G4;
                float f4 = db5Var.H4;
                xb5Var.V0 = renderNode2;
                xb5Var.W0 = f4;
                va6 va6Var = db5Var.k3;
                va6Var.d = this;
                va6Var.b = renderNode2;
                va6Var.c = f4;
            } else {
                f = 1.0f;
            }
            int round = Math.round(getMeasuredWidth() / db5Var.H4);
            int round2 = Math.round(getMeasuredHeight() / db5Var.H4);
            db5Var.k4 = true;
            db5Var.G4.setPosition(0, 0, round, round2);
            RecordingCanvas beginRecording = db5Var.G4.beginRecording();
            float f5 = f / db5Var.H4;
            beginRecording.scale(f5, f5);
            dispatchDraw(beginRecording);
            db5Var.G4.endRecording();
            db5Var.k4 = false;
        }
        for (int i = 0; i < la5Var.getChildCount(); i++) {
            View childAt = la5Var.getChildAt(i);
            if (childAt instanceof td5) {
                ((td5) childAt).setDrawAvatar(true);
            }
            if (!(childAt instanceof kb5)) {
                if (childAt.getMeasuredWidth() != la5Var.getMeasuredWidth()) {
                    childAt.setTranslationX((la5Var.getMeasuredWidth() - childAt.getMeasuredWidth()) >> 1);
                } else {
                    childAt.setTranslationX(0.0f);
                }
            }
        }
        if (y85Var.r == null) {
            z = true;
            for (int i2 = 0; i2 < u85Var.getChildCount(); i2++) {
                ((ib5) u85Var.getChildAt(i2)).setProgressToFullscreen(1.0f);
            }
        } else if (u85Var.getVisibility() == 0) {
            HashMap hashMap2 = this.s0;
            hashMap2.clear();
            int i3 = 0;
            while (i3 < la5Var.getChildCount()) {
                View childAt2 = la5Var.getChildAt(i3);
                if (childAt2.isAttachedToWindow()) {
                    if (childAt2 instanceof kb5) {
                        la5Var.getClass();
                        if (RecyclerView.S(childAt2) >= 0) {
                            kb5 kb5Var = (kb5) childAt2;
                            z2 = z3;
                            if (kb5Var.getRenderer() != y85Var.E) {
                                hashMap2.put(kb5Var.getParticipant(), childAt2);
                            }
                        }
                    }
                    z2 = z3;
                    if (childAt2 instanceof td5) {
                        la5Var.getClass();
                        if (RecyclerView.S(childAt2) >= 0) {
                            td5 td5Var3 = (td5) childAt2;
                            hashMap2.put(td5Var3.getParticipant(), td5Var3);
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
            while (i4 < u85Var.getChildCount()) {
                ib5 ib5Var = (ib5) u85Var.getChildAt(i4);
                View view2 = (View) hashMap2.get(ib5Var.getVideoParticipant());
                if (view2 == null) {
                    view2 = (View) hashMap2.get(ib5Var.getParticipant());
                }
                float f6 = y85Var.c;
                if (!db5Var.D4.k()) {
                    ib5Var.setAlpha(f);
                }
                if (view2 != null) {
                    if (view2 instanceof kb5) {
                        kb5 kb5Var2 = (kb5) view2;
                        x = (la5Var.getX() + kb5Var2.getLeft()) - y85Var.getLeft();
                        y = (la5Var.getY() + kb5Var2.getTop()) - y85Var.getTop();
                        x2 = u85Var.getX() + ib5Var.getLeft();
                        y2 = u85Var.getY() + ib5Var.getTop();
                        hashMap = hashMap2;
                    } else {
                        x = ((la5Var.getX() + r6.getLeft()) - y85Var.getLeft()) + r6.getAvatarImageView().getLeft() + (r6.getAvatarImageView().getMeasuredWidth() >> 1);
                        y = ((la5Var.getY() + r6.getTop()) - y85Var.getTop()) + r6.getAvatarImageView().getTop() + (r6.getAvatarImageView().getMeasuredHeight() >> 1);
                        x2 = u85Var.getX() + ib5Var.getLeft() + (ib5Var.getMeasuredWidth() >> 1);
                        hashMap = hashMap2;
                        y2 = u85Var.getY() + ib5Var.getTop() + (ib5Var.getMeasuredHeight() >> 1);
                        ((td5) view2).setDrawAvatar(false);
                    }
                    float f7 = 1.0f - f6;
                    ib5Var.setTranslationX((x - x2) * f7);
                    ib5Var.setTranslationY((y - y2) * f7);
                    ib5Var.setScaleX(1.0f);
                    ib5Var.setScaleY(1.0f);
                    ib5Var.setProgressToFullscreen(f6);
                } else {
                    hashMap = hashMap2;
                    ib5Var.setScaleX(1.0f);
                    ib5Var.setScaleY(1.0f);
                    ib5Var.setTranslationX(0.0f);
                    ib5Var.setTranslationY(0.0f);
                    ib5Var.setProgressToFullscreen(1.0f);
                    if (ib5Var.getRenderer() == null) {
                        ib5Var.setAlpha(f6);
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
            ec5 ec5Var = (ec5) arrayList2.get(i5);
            u99 u99Var = db5Var.f4;
            ac5 ac5Var = ec5Var.a;
            if (!ec5Var.h && !ec5Var.f && !ec5Var.P) {
                ec5Var.y0 = false;
                float f8 = y85Var.c;
                if (ec5Var.r || ec5Var.b) {
                    arrayList = arrayList2;
                    kb5 kb5Var3 = ec5Var.c;
                    if (kb5Var3 == null && ec5Var.e == null) {
                        ec5Var.setTranslationX(0.0f);
                        ec5Var.setTranslationY(0.0f);
                    } else {
                        kb5 kb5Var4 = ec5Var.e;
                        if (kb5Var4 != null) {
                            kb5Var3 = kb5Var4;
                        } else {
                            u99Var = la5Var;
                        }
                        float x3 = ((u99Var.getX() + kb5Var3.getX()) - ec5Var.getLeft()) - y85Var.getLeft();
                        float y3 = ((u99Var.getY() + (kb5Var3.getY() + hm.L(2.0f))) - ec5Var.getTop()) - y85Var.getTop();
                        float f9 = 1.0f - f8;
                        float f10 = f8 * 0.0f;
                        ec5Var.setTranslationX((x3 * f9) + f10);
                        ec5Var.setTranslationY((y3 * f9) + f10);
                    }
                    ac5Var.setRoundCorners(hm.L(8.0f));
                    ib5 ib5Var2 = ec5Var.d;
                    if (ib5Var2 != null) {
                        ib5Var2.setAlpha(f8);
                    }
                    if (!ec5Var.b && ec5Var.c == null && ec5Var.e == null) {
                        ec5Var.setAlpha(f8);
                    } else if (!ec5Var.F) {
                        ec5Var.setAlpha(1.0f);
                    }
                } else {
                    ib5 ib5Var3 = ec5Var.d;
                    if (ib5Var3 != null) {
                        u85Var.getClass();
                        if (RecyclerView.S(ib5Var3) == -1 ? z : false) {
                            ec5Var.setAlpha(ec5Var.d.getAlpha());
                        } else if (ec5Var.c == null) {
                            if (ec5Var.w && !ec5Var.F) {
                                ec5Var.setAlpha(f8);
                            }
                            ec5Var.d.setAlpha(f8);
                            f8 = 1.0f;
                        } else {
                            ec5Var.d.setAlpha(1.0f);
                            if (ec5Var.w && !ec5Var.F) {
                                ec5Var.setAlpha(1.0f);
                            }
                        }
                        ec5Var.setTranslationX((u85Var.getX() + ec5Var.d.getX()) - ec5Var.getLeft());
                        float f11 = 1.0f - f8;
                        ec5Var.setTranslationY((u85Var.getY() + (ec5Var.d.getY() + (hm.L(2.0f) * f11))) - ec5Var.getTop());
                        ac5Var.setRoundCorners((hm.L(8.0f) * f11) + (hm.L(13.0f) * f8));
                    } else {
                        kb5 kb5Var5 = ec5Var.c;
                        if (kb5Var5 != null || ec5Var.e != null) {
                            kb5 kb5Var6 = ec5Var.e;
                            if (kb5Var6 == null) {
                                u99Var = la5Var;
                            } else if (kb5Var5 != null) {
                                arrayList = arrayList2;
                                if (!db5.v5 || ec5Var.y.b) {
                                    u99Var = la5Var;
                                } else {
                                    kb5Var5 = kb5Var6;
                                }
                                ec5Var.setTranslationX(((u99Var.getX() + kb5Var5.getX()) - ec5Var.getLeft()) - y85Var.getLeft());
                                ec5Var.setTranslationY(((u99Var.getY() + (kb5Var5.getY() + hm.L(2.0f))) - ec5Var.getTop()) - y85Var.getTop());
                                ac5Var.setRoundCorners(hm.L(8.0f));
                                if (ec5Var.w && !ec5Var.F) {
                                    if (db5.v5) {
                                        ec5Var.y0 = z;
                                        ec5Var.setAlpha(kb5Var5.getAlpha() * (1.0f - f8));
                                    } else if (ec5Var.c != null && ec5Var.e == null) {
                                        ec5Var.setAlpha(kb5Var5.getAlpha() * f8);
                                    }
                                }
                            } else {
                                kb5Var5 = kb5Var6;
                            }
                            arrayList = arrayList2;
                            ec5Var.setTranslationX(((u99Var.getX() + kb5Var5.getX()) - ec5Var.getLeft()) - y85Var.getLeft());
                            ec5Var.setTranslationY(((u99Var.getY() + (kb5Var5.getY() + hm.L(2.0f))) - ec5Var.getTop()) - y85Var.getTop());
                            ac5Var.setRoundCorners(hm.L(8.0f));
                            if (ec5Var.w) {
                                if (db5.v5) {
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
        boolean z4 = db5.v5;
        View view3 = db5Var.z4;
        if (z4) {
            f2 = 1.0f;
            view3.setAlpha(1.0f);
            view.setAlpha(1.0f);
        } else {
            f2 = 1.0f;
            view3.setAlpha(1.0f - y85Var.c);
            view.setAlpha(1.0f - y85Var.c);
        }
        if (y85Var.M0) {
            la5Var.setAlpha(f2 - y85Var.c);
        } else {
            la5Var.setAlpha(f2);
        }
        super.dispatchDraw(canvas);
        if (db5Var.v4) {
            return;
        }
        boolean z5 = db5Var.Y3;
        td5 td5Var4 = db5Var.M4;
        RectF rectF = this.n0;
        if (!z5) {
            if (td5Var4 != null) {
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), db5Var.L4);
                float y4 = la5Var.getY();
                la5Var.getY();
                la5Var.getMeasuredHeight();
                if (!db5Var.Q4) {
                    if (db5Var.P4 == null) {
                        ec5 ec5Var2 = db5Var.O4;
                        if (ec5Var2 == null || !ec5Var2.w) {
                            return;
                        }
                        canvas.save();
                        canvas.translate(y85Var.getX() + db5Var.O4.getX(), y85Var.getY() + db5Var.O4.getY());
                        db5Var.O4.draw(canvas);
                        canvas.restore();
                        return;
                    }
                    canvas.save();
                    canvas.translate(y85Var.getX() + u85Var.getX() + db5Var.P4.getX(), y85Var.getY() + u85Var.getY() + db5Var.P4.getY());
                    if (db5Var.P4.getRenderer() == null || !db5Var.P4.getRenderer().w || db5Var.P4.getRenderer().b) {
                        db5Var.P4.draw(canvas);
                    } else {
                        db5Var.P4.getRenderer().draw(canvas);
                    }
                    db5Var.P4.c(canvas);
                    canvas.restore();
                    return;
                }
                int childCount = la5Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt3 = la5Var.getChildAt(i6);
                    if (childAt3 == db5Var.M4) {
                        float max = Math.max(la5Var.getLeft(), childAt3.getX() + la5Var.getLeft());
                        float max2 = Math.max(y4, childAt3.getY() + la5Var.getY());
                        float min = Math.min(la5Var.getRight(), childAt3.getX() + la5Var.getLeft() + childAt3.getMeasuredWidth());
                        float min2 = Math.min(la5Var.getY() + la5Var.getMeasuredHeight(), childAt3.getY() + la5Var.getY() + db5Var.M4.getClipHeight());
                        if (max2 < min2) {
                            if (childAt3.getAlpha() != 1.0f) {
                                canvas2 = canvas;
                                canvas2.saveLayerAlpha(max, max2, min, min2, (int) (childAt3.getAlpha() * 255.0f), 31);
                            } else {
                                canvas2 = canvas;
                                canvas2.save();
                            }
                            canvas2.clipRect(max, max2, min, getMeasuredHeight());
                            canvas2.translate(childAt3.getX() + la5Var.getLeft(), childAt3.getY() + la5Var.getY());
                            float alpha = db5Var.L4.getAlpha() / 100.0f;
                            rectF.set(0.0f, 0.0f, childAt3.getMeasuredWidth(), (int) (((db5Var.M4.getClipHeight() - db5Var.M4.getMeasuredHeight()) * (1.0f - r53.g.getInterpolation(1.0f - alpha))) + db5Var.M4.getMeasuredHeight()));
                            td5 td5Var5 = db5Var.M4;
                            paint.getColor();
                            yoa[] yoaVarArr = td5Var5.d;
                            if (TextUtils.isEmpty(yoaVarArr[4].getText())) {
                                alpha = 0.0f;
                            }
                            yoaVarArr[4].setFullAlpha(alpha);
                            yoaVarArr[4].h(0, 0);
                            td5Var5.invalidate();
                            canvas2.drawRoundRect(rectF, hm.L(13.0f), hm.L(13.0f), paint);
                            childAt3.draw(canvas2);
                            canvas2.restore();
                        }
                    }
                }
                return;
            }
            return;
        }
        if (td5Var4 != null) {
            if (db5Var.Z3) {
                canvas3 = canvas;
            } else {
                canvas3 = canvas;
                canvas3.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), db5Var.L4);
            }
            float y5 = la5Var.getY();
            float[] fArr2 = new float[8];
            Path path2 = new Path();
            int childCount2 = la5Var.getChildCount();
            float y6 = la5Var.getY() + la5Var.getMeasuredHeight();
            if (db5Var.Q4) {
                int i7 = 0;
                while (true) {
                    if (i7 >= childCount2) {
                        td5Var = null;
                        break;
                    }
                    View childAt4 = la5Var.getChildAt(i7);
                    td5Var = db5Var.M4;
                    if (childAt4 == td5Var) {
                        break;
                    } else {
                        i7++;
                    }
                }
            } else {
                td5Var = db5Var.M4;
            }
            if (td5Var != null && y5 < y6) {
                canvas3.save();
                if (db5Var.P4 == null) {
                    f3 = 255.0f;
                    canvas3.clipRect(0.0f, (1.0f - db5Var.W3) * y5, getMeasuredWidth(), (getMeasuredHeight() * db5Var.W3) + ((1.0f - db5Var.W3) * y6));
                } else {
                    f3 = 255.0f;
                }
                if (db5Var.Q4) {
                    measuredWidth = ((c95Var.getMeasuredWidth() + c95Var.getTop()) * db5Var.W3) + ((1.0f - db5Var.W3) * (td5Var.getY() + la5Var.getY()));
                    left = (c95Var.getLeft() * db5Var.W3) + ((1.0f - db5Var.W3) * (td5Var.getX() + la5Var.getLeft()));
                } else {
                    measuredWidth = c95Var.getMeasuredWidth() + c95Var.getTop();
                    left = c95Var.getLeft();
                }
                float f12 = measuredWidth;
                canvas3.translate(left, f12);
                if (db5Var.Q4) {
                    fArr = fArr2;
                    path = path2;
                    td5Var2 = td5Var;
                    canvas3.save();
                } else {
                    fArr = fArr2;
                    td5Var2 = td5Var;
                    path = path2;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, td5Var.getMeasuredWidth(), td5Var.getClipHeight(), (int) (db5Var.W3 * f3), 31);
                }
                float clipHeight = (int) (((td5Var2.getClipHeight() - td5Var2.getMeasuredHeight()) * (1.0f - r53.g.getInterpolation(1.0f - db5Var.W3))) + td5Var2.getMeasuredHeight());
                rectF.set(0.0f, 0.0f, td5Var2.getMeasuredWidth(), clipHeight);
                td5 td5Var6 = td5Var2;
                td5Var6.setProgressToAvatarPreview(db5Var.Q4 ? db5Var.W3 : 1.0f);
                for (int i8 = 0; i8 < 4; i8++) {
                    fArr[i8] = (1.0f - db5Var.W3) * hm.L(13.0f);
                    fArr[i8 + 4] = hm.L(13.0f);
                }
                path.reset();
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                path.close();
                canvas3.drawPath(path, paint);
                td5Var6.draw(canvas3);
                canvas3.restore();
                canvas3.restore();
                if (db5Var.X3 != null) {
                    float f13 = f12 + clipHeight;
                    float measuredWidth2 = (getMeasuredWidth() - db5Var.X3.getMeasuredWidth()) - hm.L(14.0f);
                    if (db5Var.W3 != 1.0f) {
                        canvas3.saveLayerAlpha(measuredWidth2, f13, db5Var.X3.getMeasuredWidth() + measuredWidth2, db5Var.X3.getMeasuredHeight() + f13, (int) (db5Var.W3 * f3), 31);
                    } else {
                        canvas3.save();
                    }
                    db5Var.X3.setTranslationX(measuredWidth2 - r4.getLeft());
                    db5Var.X3.setTranslationY(f13 - r4.getTop());
                    float f14 = (db5Var.W3 * 0.2f) + 0.8f;
                    canvas3.scale(f14, f14, (db5Var.X3.getMeasuredWidth() / 2.0f) + measuredWidth2, f13);
                    canvas3.translate(measuredWidth2, f13);
                    db5Var.X3.draw(canvas3);
                    canvas3.restore();
                }
            }
            if (db5Var.V3.n) {
                return;
            }
            canvas3.save();
            if (db5Var.Q4 && db5Var.P4 == null) {
                canvas3.clipRect(0.0f, (1.0f - db5Var.W3) * y5, getMeasuredWidth(), (getMeasuredHeight() * db5Var.W3) + ((1.0f - db5Var.W3) * y6));
            }
            canvas3.scale(c95Var.getScaleX(), c95Var.getScaleY(), c95Var.getX(), c95Var.getY());
            canvas3.translate(c95Var.getX(), c95Var.getY());
            c95Var.draw(canvas3);
            canvas3.restore();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        db5 db5Var = this.t0;
        l85 l85Var = db5Var.o1;
        u85 u85Var = db5Var.e4;
        la5 la5Var = db5Var.J1;
        y85 y85Var = db5Var.T3;
        if (db5Var.k4) {
            if (view == la5Var) {
                int childCount = la5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = la5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == y85Var || view == l85Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (db5.v5 || y85Var.c != 1.0f || (view != db5Var.H1 && view != db5Var.Z1 && view != db5Var.G1 && view != db5Var.X2 && view != db5Var.u3)) {
            if (db5Var.v4 && view == y85Var) {
                canvas.save();
                canvas.translate(u85Var.getX() + y85Var.getX(), u85Var.getY() + y85Var.getY());
                u85Var.draw(canvas);
                canvas.restore();
                return true;
            }
            if (view != db5Var.s4 && view != db5Var.X3 && view != db5Var.M4 && (!db5Var.d4 || !db5Var.Z3 || (view != la5Var && view != l85Var && view != db5Var.V1 && view != db5Var.k3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override // rpa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.t0.S1.I();
    }

    @Override // rpa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.t0.S1.K();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int L = hm.L(74.0f);
        db5 db5Var = this.t0;
        ImageReceiver imageReceiver = db5Var.S1;
        Drawable drawable = db5Var.Y1;
        y85 y85Var = db5Var.T3;
        float f2 = db5Var.s2 - L;
        int L2 = hm.L(15.0f) + getMeasuredHeight();
        int i = db5Var.t0;
        int i2 = L2 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - db5Var.t0) / ((L - db5Var.t0) - hm.L(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - r2) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        db5Var.P1();
        if (y85Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                brb.s0.setColor(db5Var.O3);
                float f3 = db5Var.u0;
                float f4 = db5Var.t0 + paddingTop;
                float measuredWidth = getMeasuredWidth() - db5Var.u0;
                float L3 = db5Var.t0 + paddingTop + hm.L(24.0f);
                RectF rectF = this.n0;
                rectF.set(f3, f4, measuredWidth, L3);
                canvas.drawRoundRect(rectF, hm.L(12.0f) * f, hm.L(12.0f) * f, brb.s0);
            }
            brb.s0.setColor(Color.argb((int) (db5Var.H1.getAlpha() * 255.0f), (int) (Color.red(db5Var.O3) * 0.8f), (int) (Color.green(db5Var.O3) * 0.8f), (int) (Color.blue(db5Var.O3) * 0.8f)));
            canvas.drawRect(db5Var.u0, 0.0f, getMeasuredWidth() - db5Var.u0, (int) (db5Var.h0 * 1.0f), brb.s0);
            u95 u95Var = db5Var.t2;
            if (u95Var != null) {
                brb.s0.setColor(u95Var.getBackgroundColor());
                canvas.drawRect(db5Var.u0, 0.0f, getMeasuredWidth() - db5Var.u0, (int) (db5Var.h0 * 1.0f), brb.s0);
            }
        }
        if (y85Var.c != 0.0f) {
            brb.s0.setColor(co2.p(brb.w0(null, brb.Xg, false), (int) (y85Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), brb.s0);
        }
        imageReceiver.i0((getMeasuredWidth() / 2.0f) - hm.L(30.0f), (getMeasuredHeight() / 2.0f) - hm.L(30.0f), hm.L(60.0f), hm.L(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        db5 db5Var = this.t0;
        c95 c95Var = db5Var.s4;
        if (db5Var.M4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = db5Var.X3.getX();
            float y2 = db5Var.X3.getY();
            float x3 = db5Var.X3.getX() + db5Var.X3.getMeasuredWidth();
            float y3 = db5Var.X3.getY() + db5Var.X3.getMeasuredHeight();
            RectF rectF = this.n0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(c95Var.getX(), c95Var.getY(), c95Var.getX() + c95Var.getMeasuredWidth(), c95Var.getY() + c95Var.getMeasuredWidth() + db5Var.M4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                db5Var.U0(true);
                return true;
            }
        }
        if (motionEvent.getAction() != 0 || db5Var.s2 == 0.0f || motionEvent.getY() >= db5Var.s2 - hm.L(37.0f) || db5Var.H1.getAlpha() != 0.0f || db5Var.Y3 || db5Var.t2 != null || db5Var.T3.b) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        db5Var.dismiss();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        db5 db5Var = this.t0;
        if (db5Var.M4 == null || i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        db5Var.U0(true);
        return true;
    }

    @Override // rpa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        db5 db5Var = this.t0;
        View view = db5Var.A4;
        View view2 = db5Var.z4;
        l85 l85Var = db5Var.o1;
        y85 y85Var = db5Var.T3;
        la5 la5Var = db5Var.J1;
        if (db5.v5 && this.q0 != db5Var.y4 && this.r0) {
            f = la5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.q0 = db5Var.y4;
        y85Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        y85Var.s = false;
        db5Var.G1();
        this.r0 = true;
        if (!z2 || la5Var.getLeft() == f) {
            return;
        }
        float left = f - la5Var.getLeft();
        la5Var.setTranslationX(left);
        l85Var.setTranslationX(left);
        view2.setTranslationX(left);
        view.setTranslationX(left);
        ViewPropertyAnimator duration = la5Var.animate().translationX(0.0f).setDuration(350L);
        r53 r53Var = r53.f;
        duration.setInterpolator(r53Var).start();
        view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(r53Var).start();
        view.animate().translationX(0.0f).setDuration(350L).setInterpolator(r53Var).start();
        l85Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(r53Var).start();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int L;
        int i3;
        int e;
        db5 db5Var = this.t0;
        k95 k95Var = db5Var.z1;
        r85 r85Var = db5Var.G1;
        LinearLayout linearLayout = db5Var.u3;
        w95 w95Var = db5Var.H1;
        md5 md5Var = db5Var.g4;
        jb5 jb5Var = db5Var.h4;
        ve4 ve4Var = db5Var.R1;
        npc npcVar = db5Var.v1;
        yoa yoaVar = db5Var.N1;
        View view = db5Var.Z1;
        View view2 = db5Var.A4;
        View view3 = db5Var.z4;
        ArrayList arrayList = db5Var.R3;
        yoa yoaVar2 = db5Var.P1;
        i95 i95Var = db5Var.A1;
        ArrayList arrayList2 = db5Var.S3;
        u99 u99Var = db5Var.f4;
        y85 y85Var = db5Var.T3;
        la5 la5Var = db5Var.J1;
        u85 u85Var = db5Var.e4;
        int size = View.MeasureSpec.getSize(i2);
        this.m0 = true;
        boolean z2 = View.MeasureSpec.getSize(i) > size && !hm.O1();
        LaunchActivity launchActivity = db5Var.b2;
        if (launchActivity != null && hm.F1(launchActivity)) {
            z2 = db5.u5;
        }
        View.MeasureSpec.getSize(i);
        y85Var.getClass();
        boolean z3 = hm.O1() && View.MeasureSpec.getSize(i) > size && !db5Var.j1();
        if (db5.u5 != z2) {
            db5.u5 = z2;
            if (npcVar.getMeasuredWidth() == 0) {
                int i4 = npcVar.getLayoutParams().width;
            }
            db5Var.W = false;
            ve4Var.x1(db5.u5 ? 6 : 2);
            la5Var.c0();
            u85Var.c0();
            this.p0 = true;
            TextView textView = db5Var.L1;
            if (textView != null) {
                textView.setVisibility(!db5.u5 ? 0 : 8);
            }
        }
        if (db5.v5 != z3) {
            db5.v5 = z3;
            u99Var.setVisibility(z3 ? 0 : 8);
            la5Var.c0();
            u85Var.c0();
            z = true;
            this.p0 = true;
        } else {
            z = true;
        }
        if (this.p0) {
            db5Var.E0(z);
            db5Var.I1.f();
            jb5Var.G(u99Var, false);
            if (db5.v5) {
                md5Var.I(u99Var, false);
            }
            u99Var.setVisibility(db5.v5 ? 0 : 8);
            md5Var.H(u99Var, db5.v5 && !y85Var.b, true);
            boolean z4 = db5.v5;
            db5Var.F4 = !z4 || y85Var.b;
            boolean z5 = !z4 && y85Var.b;
            jb5Var.F(u85Var, z5);
            u85Var.setVisibility(z5 ? 0 : 8);
            la5Var.setVisibility((db5.v5 || !y85Var.b) ? 0 : 8);
            ve4Var.x1(db5.u5 ? 6 : 2);
            db5Var.M1(false, false);
            la5Var.c0();
            u85Var.c0();
            hm.V3(la5Var);
            this.p0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            y85Var.setIsTablet(db5.v5);
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                ((ec5) arrayList2.get(i5)).j(true);
            }
        }
        int paddingTop = (size - getPaddingTop()) - (db5Var.j1() ? hm.L(72.0f) : hm.L(245.0f));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) y85Var.getLayoutParams();
        if (db5.v5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) db5Var.c2[i6].getLayoutParams();
            if (db5.v5) {
                layoutParams2.rightMargin = hm.L(328.0f);
            } else {
                layoutParams2.rightMargin = hm.L(8.0f);
            }
        }
        if (u99Var != null) {
            ((FrameLayout.LayoutParams) u99Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (i95Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) i95Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        int L2 = hm.L(db5Var.j1() ? 40.0f : 90.0f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) la5Var.getLayoutParams();
        if (db5.v5) {
            layoutParams3.gravity = db5Var.y4 ? 5 : 1;
            layoutParams3.width = hm.L(320.0f);
            int L3 = hm.L(4.0f);
            layoutParams3.leftMargin = L3;
            layoutParams3.rightMargin = L3;
            layoutParams3.bottomMargin = L2;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            L = hm.L(60.0f);
            f = 90.0f;
        } else {
            f = 90.0f;
            if (db5.u5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = hm.L(14.0f);
                layoutParams3.rightMargin = hm.L(90.0f);
                layoutParams3.leftMargin = hm.L(14.0f);
                L = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                L = hm.L(60.0f);
                layoutParams3.bottomMargin = L2;
                layoutParams3.topMargin = hm.L(14.0f) + a.getCurrentActionBarHeight();
                int L4 = hm.L(14.0f);
                layoutParams3.leftMargin = L4;
                layoutParams3.rightMargin = L4;
            }
        }
        if (!db5.u5 || db5.v5) {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = L2;
            if (db5.v5) {
                layoutParams4.gravity = db5Var.y4 ? 85 : 81;
                layoutParams4.width = hm.L(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = L2;
            if (db5.v5) {
                layoutParams5.gravity = db5Var.y4 ? 85 : 81;
                layoutParams5.width = hm.L(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        } else {
            view3.setVisibility(8);
            view2.setVisibility(8);
        }
        if (db5.u5) {
            u85Var.setPadding(0, hm.L(9.0f), 0, hm.L(9.0f));
        } else {
            u85Var.setPadding(hm.L(9.0f), 0, hm.L(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) db5Var.o1.getLayoutParams();
        if (db5.v5) {
            layoutParams6.width = hm.L(320.0f);
            layoutParams6.height = hm.L(120.0f);
            layoutParams6.gravity = db5Var.y4 ? 85 : 81;
            layoutParams6.rightMargin = 0;
        } else if (db5.u5) {
            layoutParams6.width = hm.L(f);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = hm.L(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (!db5.u5 || db5.v5) {
            ((FrameLayout.LayoutParams) w95Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) r85Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        } else {
            ((FrameLayout.LayoutParams) w95Var.getLayoutParams()).rightMargin = hm.L(f);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = hm.L(f);
            ((FrameLayout.LayoutParams) r85Var.getLayoutParams()).rightMargin = hm.L(f);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = hm.L(f);
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) u85Var.getLayoutParams();
        if (db5.u5) {
            if (!((v66) u85Var.getLayoutManager()).o) {
                ((v66) u85Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = hm.L(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = hm.L(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((v66) u85Var.getLayoutManager()).o) {
                ((v66) u85Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = hm.L(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = hm.L(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        k95Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) k95Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (i95Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) i95Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(hm.L(259.0f), (paddingTop / 5) * 3);
        if (db5.v5) {
            e = 0;
            i3 = 0;
        } else {
            i3 = 0;
            e = ow6.e(8.0f, paddingTop - max, 0);
        }
        if (la5Var.getPaddingTop() != e || la5Var.getPaddingBottom() != L) {
            la5Var.setPadding(i3, e, i3, L);
        }
        if (yoaVar2 != null) {
            int L5 = ((hm.L(60.0f) + (paddingTop - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) yoaVar.getLayoutParams();
            layoutParams9.topMargin = L5 - hm.L(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) yoaVar2.getLayoutParams();
            layoutParams10.topMargin = hm.L(80.0f) + L5;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) db5Var.O1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (hm.L(20.0f) + layoutParams10.topMargin <= size - hm.L(231.0f)) {
                    yoaVar.setVisibility(0);
                    yoaVar2.setVisibility(0);
                    layoutParams11.topMargin = L5;
                }
            }
            yoaVar.setVisibility(4);
            yoaVar2.setVisibility(4);
            layoutParams11.topMargin = L5 - hm.L(20.0f);
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ((ec5) arrayList.get(i7)).g(y85Var.b, true);
        }
        this.m0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.o0) {
            this.o0 = measuredHeight;
            db5Var.U0(false);
        }
        db5Var.j4.f = getMeasuredWidth();
        db5Var.P0();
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
