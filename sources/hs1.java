// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class hs1 extends cv1 {
    public final fya A3;
    public final fo4 B3;
    public final fya C3;
    public boolean D3;
    private Path E3;
    public boolean F3;
    public int G3;
    public final /* synthetic */ kw1 H3;
    public int h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final ArrayList l3;
    public final ArrayList m3;
    public int n3;
    public int o3;
    public int p3;
    public long q3;
    public float r3;
    public float s3;
    public boolean t3;
    public final float u3;
    public final Paint v3;
    public final Paint w3;
    public final fo4 x3;
    public final fya y3;
    public final fo4 z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs1(kw1 kw1Var, Context context, iw1 iw1Var) {
        super(kw1Var, context, iw1Var);
        this.H3 = kw1Var;
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = new ArrayList();
        this.m3 = new ArrayList(10);
        this.u3 = 2000.0f;
        final byte b = 1;
        Paint paint = new Paint(1);
        this.v3 = paint;
        Paint paint2 = new Paint(1);
        this.w3 = paint2;
        fo4 fo4Var = new fo4(0.0f);
        this.x3 = fo4Var;
        fya fyaVar = new fya(fo4Var);
        fyaVar.h = 0.0f;
        fyaVar.g = 2000.0f;
        fyaVar.m = nq1.l(0.0f, 1500.0f, 1.0f);
        final byte b2 = 0;
        fyaVar.b(new cv3(this) { // from class: gs1
            public final /* synthetic */ hs1 b;

            {
                this.b = this;
            }

            @Override // cv3
            public final void a(fya fyaVar2, float f, float f2) {
                byte b3 = b2;
                hs1 hs1Var = this.b;
                switch (b3) {
                    case 0:
                        hs1Var.invalidate();
                        break;
                    case 1:
                        hs1Var.invalidate();
                        break;
                    default:
                        hs1Var.invalidate();
                        break;
                }
            }
        });
        this.y3 = fyaVar;
        fo4 fo4Var2 = new fo4(0.0f);
        this.z3 = fo4Var2;
        fya fyaVar2 = new fya(fo4Var2);
        fyaVar2.h = 0.0f;
        fyaVar2.m = nq1.l(0.0f, 400.0f, 0.5f);
        fyaVar2.b(new cv3(this) { // from class: gs1
            public final /* synthetic */ hs1 b;

            {
                this.b = this;
            }

            @Override // cv3
            public final void a(fya fyaVar22, float f, float f2) {
                byte b3 = b;
                hs1 hs1Var = this.b;
                switch (b3) {
                    case 0:
                        hs1Var.invalidate();
                        break;
                    case 1:
                        hs1Var.invalidate();
                        break;
                    default:
                        hs1Var.invalidate();
                        break;
                }
            }
        });
        this.A3 = fyaVar2;
        fo4 fo4Var3 = new fo4(0.0f);
        this.B3 = fo4Var3;
        fya fyaVar3 = new fya(fo4Var3);
        fyaVar3.h = 0.0f;
        fyaVar3.m = nq1.l(0.0f, 200.0f, 1.0f);
        final byte b3 = 2;
        fyaVar3.b(new cv3(this) { // from class: gs1
            public final /* synthetic */ hs1 b;

            {
                this.b = this;
            }

            @Override // cv3
            public final void a(fya fyaVar22, float f, float f2) {
                byte b32 = b3;
                hs1 hs1Var = this.b;
                switch (b32) {
                    case 0:
                        hs1Var.invalidate();
                        break;
                    case 1:
                        hs1Var.invalidate();
                        break;
                    default:
                        hs1Var.invalidate();
                        break;
                }
            }
        });
        this.C3 = fyaVar3;
        this.E3 = new Path();
        this.G3 = 0;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(bm.M(2.0f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(bm.M(2.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0459  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G1(Canvas canvas, RectF rectF) {
        int i;
        int i2;
        float f;
        kw1 kw1Var;
        float f2;
        int i3;
        float f3;
        int i4;
        ka7 ka7Var;
        int i5;
        ArrayList arrayList;
        ja7 ja7Var;
        boolean z;
        int i6;
        ka7 currentMessagesGroup;
        int i7;
        int backgroundDrawableLeft;
        int backgroundDrawableRight;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z2;
        a aVar;
        int measuredHeight;
        int i15;
        int i16;
        a aVar2;
        int measuredHeight2;
        hs1 hs1Var = this;
        Canvas canvas2 = canvas;
        int childCount = hs1Var.getChildCount();
        ka7 ka7Var2 = null;
        int i17 = 0;
        while (true) {
            i = 8;
            i2 = 2;
            f = 0.0f;
            kw1Var = hs1Var.H3;
            if (i17 >= childCount) {
                f2 = 1.0f;
                break;
            }
            View childAt = hs1Var.getChildAt(i17);
            f2 = 1.0f;
            if (childAt.getVisibility() != 4 && childAt.getVisibility() != 8 && !kw1Var.Xa(childAt, rectF)) {
                if (childAt instanceof de2) {
                    canvas2.save();
                    canvas2.translate(childAt.getX(), childAt.getY());
                    ((de2) childAt).a(canvas2);
                    canvas2.restore();
                } else if (kw1Var.D0.n && (childAt instanceof mr0)) {
                    float measuredHeight3 = ((((hs1Var.getMeasuredHeight() - kw1Var.R9) - kw1Var.ab) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + kw1Var.R9;
                    if (!((mr0) childAt).J && !kw1Var.A0.W1) {
                        if (childAt.getTop() > measuredHeight3) {
                            childAt.setTranslationY(measuredHeight3 - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else if (childAt instanceof wjc) {
                    float measuredHeight4 = ((((hs1Var.getMeasuredHeight() - kw1Var.R9) - kw1Var.ab) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + kw1Var.R9;
                    if (!((wjc) childAt).P && !kw1Var.A0.W1) {
                        if (childAt.getTop() > measuredHeight4) {
                            childAt.setTranslationY(measuredHeight4 - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else {
                    if (childAt instanceof vd2) {
                        vd2 vd2Var = (vd2) childAt;
                        ka7 currentMessagesGroup2 = vd2Var.getCurrentMessagesGroup();
                        if (currentMessagesGroup2 == null || currentMessagesGroup2 != ka7Var2) {
                            ha7 currentPosition = vd2Var.getCurrentPosition();
                            f97 backgroundDrawable = vd2Var.getBackgroundDrawable();
                            if ((backgroundDrawable.f || vd2Var.z2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                                boolean z3 = vd2Var.z6;
                                iwb iwbVar = hs1Var.o2;
                                z2 = true;
                                if (z3 || vd2Var.A6) {
                                    i14 = i17;
                                    if (currentPosition == null) {
                                        Paint c1 = hs1Var.c1("paintChatMessageBackgroundSelected");
                                        iw1 iw1Var = kw1Var.Da;
                                        if ((iw1Var == null || !iw1Var.q) && c1 != null) {
                                            if (kw1Var.X7()) {
                                                measuredHeight = kw1Var.A0.getTop();
                                            } else {
                                                aVar = ((e) kw1Var).actionBar;
                                                measuredHeight = aVar.getMeasuredHeight();
                                            }
                                            float backgroundTranslationY = measuredHeight - kw1Var.m1.getBackgroundTranslationY();
                                            int backgroundSizeY = kw1Var.m1.getBackgroundSizeY();
                                            iw1 iw1Var2 = kw1Var.Da;
                                            if (iw1Var2 != null) {
                                                iw1Var2.c(vd2Var.getX(), backgroundTranslationY, hs1Var.getMeasuredWidth(), backgroundSizeY);
                                            } else {
                                                nwb.q(vd2Var.getX(), backgroundTranslationY, hs1Var.getMeasuredWidth(), backgroundSizeY);
                                            }
                                        } else {
                                            c1 = nwb.a2;
                                            c1.setColor(nwb.w0(nwb.yd, iwbVar));
                                        }
                                        Paint paint = c1;
                                        canvas2.save();
                                        canvas2.translate(0.0f, vd2Var.getTranslationY());
                                        int alpha = paint.getAlpha();
                                        paint.setAlpha((int) (vd2Var.getAlpha() * vd2Var.getHighlightAlpha() * alpha));
                                        canvas2.drawRect(0.0f, vd2Var.getTop(), hs1Var.getMeasuredWidth(), vd2Var.getBottom(), paint);
                                        paint.setAlpha(alpha);
                                        canvas2.restore();
                                    }
                                } else {
                                    int y = (int) vd2Var.getY();
                                    canvas2.save();
                                    if (currentPosition == null) {
                                        i15 = vd2Var.getMeasuredHeight();
                                        i14 = i17;
                                    } else {
                                        int measuredHeight5 = vd2Var.getMeasuredHeight() + y;
                                        long j = 0;
                                        float f4 = 0.0f;
                                        int i18 = 0;
                                        while (i18 < childCount) {
                                            View childAt2 = hs1Var.getChildAt(i18);
                                            int i19 = i17;
                                            if (childAt2 instanceof vd2) {
                                                vd2 vd2Var2 = (vd2) childAt2;
                                                if (vd2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                                    f97 backgroundDrawable2 = vd2Var2.getBackgroundDrawable();
                                                    i16 = i18;
                                                    y = Math.min(y, (int) vd2Var2.getY());
                                                    measuredHeight5 = Math.max(measuredHeight5, vd2Var2.getMeasuredHeight() + ((int) vd2Var2.getY()));
                                                    long j2 = backgroundDrawable2.l;
                                                    if (j2 > j) {
                                                        j = j2;
                                                        f = vd2Var2.getX() + backgroundDrawable2.h;
                                                        f4 = vd2Var2.getY() + backgroundDrawable2.i;
                                                    }
                                                    i18 = i16 + 1;
                                                    i17 = i19;
                                                }
                                            }
                                            i16 = i18;
                                            i18 = i16 + 1;
                                            i17 = i19;
                                        }
                                        i14 = i17;
                                        backgroundDrawable.j = f;
                                        backgroundDrawable.k = f4 - y;
                                        i15 = measuredHeight5 - y;
                                    }
                                    int i20 = i15 + y;
                                    canvas2.clipRect(0, y, hs1Var.getMeasuredWidth(), i20);
                                    Paint c12 = hs1Var.c1("paintChatMessageBackgroundSelected");
                                    iw1 iw1Var3 = kw1Var.Da;
                                    if (iw1Var3 == null || iw1Var3.q || c12 == null) {
                                        backgroundDrawable.b = null;
                                        backgroundDrawable.a.setColor(nwb.w0(nwb.yd, iwbVar));
                                    } else {
                                        backgroundDrawable.b = c12;
                                        if (kw1Var.X7()) {
                                            measuredHeight2 = kw1Var.A0.getTop();
                                        } else {
                                            aVar2 = ((e) kw1Var).actionBar;
                                            measuredHeight2 = aVar2.getMeasuredHeight();
                                        }
                                        float backgroundTranslationY2 = measuredHeight2 - kw1Var.m1.getBackgroundTranslationY();
                                        int backgroundSizeY2 = kw1Var.m1.getBackgroundSizeY();
                                        iw1 iw1Var4 = kw1Var.Da;
                                        if (iw1Var4 != null) {
                                            iw1Var4.c(vd2Var.getX(), backgroundTranslationY2, hs1Var.getMeasuredWidth(), backgroundSizeY2);
                                        } else {
                                            nwb.q(vd2Var.getX(), backgroundTranslationY2, hs1Var.getMeasuredWidth(), backgroundSizeY2);
                                        }
                                    }
                                    backgroundDrawable.setBounds(0, y, hs1Var.getMeasuredWidth(), i20);
                                    backgroundDrawable.draw(canvas2);
                                    canvas2.restore();
                                }
                            } else {
                                i14 = i17;
                                z2 = true;
                            }
                            ka7Var2 = currentMessagesGroup2;
                        } else {
                            i14 = i17;
                            z2 = true;
                        }
                        if (kw1Var.b9 != vd2Var && currentMessagesGroup2 == null && vd2Var.K0()) {
                            canvas2.save();
                            canvas2.translate(vd2Var.getX(), vd2Var.getY() + vd2Var.getPaddingTop());
                            if (vd2Var.getScaleX() != 1.0f) {
                                canvas2.scale(vd2Var.getScaleX(), vd2Var.getScaleY(), vd2Var.getPivotX(), vd2Var.getHeight() >> 1);
                            }
                            vd2Var.L0(canvas2, z2, false);
                            canvas2.restore();
                        }
                    } else {
                        i14 = i17;
                        if (childAt instanceof pm1) {
                            pm1 pm1Var = (pm1) childAt;
                            if (pm1Var.Q()) {
                                canvas2.save();
                                canvas2.translate(pm1Var.getX(), pm1Var.getY() + pm1Var.getPaddingTop());
                                canvas2.scale(pm1Var.getScaleX(), pm1Var.getScaleY(), pm1Var.getMeasuredWidth() / 2.0f, pm1Var.getMeasuredHeight() / 2.0f);
                                canvas2.translate(kw1Var.n7() / 2.0f, 0.0f);
                                pm1Var.F(canvas2, true);
                                pm1Var.I(canvas2, true);
                                canvas2.restore();
                            }
                        }
                    }
                    i17 = i14 + 1;
                }
            }
            i14 = i17;
            i17 = i14 + 1;
        }
        View view = kw1Var.b9;
        ka7 currentMessagesGroup3 = view instanceof vd2 ? ((vd2) view).getCurrentMessagesGroup() : null;
        int i21 = 0;
        while (i21 < 3) {
            ArrayList arrayList2 = hs1Var.m3;
            arrayList2.clear();
            if (i21 != i2 || kw1Var.A0.W1) {
                int i22 = 0;
                while (i22 < childCount) {
                    View childAt3 = kw1Var.A0.getChildAt(i22);
                    if (childAt3 instanceof vd2) {
                        vd2 vd2Var3 = (vd2) childAt3;
                        if (childAt3.getY() <= kw1Var.A0.getHeight() && childAt3.getY() + childAt3.getHeight() >= f && vd2Var3.getVisibility() != i && (currentMessagesGroup = vd2Var3.getCurrentMessagesGroup()) != null) {
                            ja7 ja7Var2 = currentMessagesGroup.m;
                            if (i21 == 0) {
                                i6 = i;
                                i7 = 1;
                                if (currentMessagesGroup.d.size() == 1) {
                                    i22++;
                                    i = i6;
                                    i2 = 2;
                                    f = 0.0f;
                                }
                            } else {
                                i6 = i;
                                i7 = 1;
                            }
                            if ((i21 != i7 || ja7Var2.i) && ((i21 != 0 || !vd2Var3.getMessageObject().Z) && (i21 != 1 || vd2Var3.getMessageObject().Z))) {
                                boolean z4 = vd2Var3.Oa;
                                if (i21 == i2) {
                                    if (!z4) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                        ja7Var2.a = 0;
                                        ja7Var2.b = 0;
                                        ja7Var2.c = 0;
                                        ja7Var2.d = 0;
                                        ja7Var2.l = false;
                                        ja7Var2.k = false;
                                        ja7Var2.m = vd2Var3;
                                        arrayList2.add(currentMessagesGroup);
                                    }
                                    ja7Var2.k = vd2Var3.J2();
                                    ja7Var2.l = vd2Var3.I2();
                                    backgroundDrawableLeft = vd2Var3.getBackgroundDrawableLeft() + vd2Var3.getLeft();
                                    backgroundDrawableRight = vd2Var3.getBackgroundDrawableRight() + vd2Var3.getLeft();
                                    int backgroundDrawableTop = vd2Var3.getBackgroundDrawableTop() + vd2Var3.getPaddingTop() + vd2Var3.getTop();
                                    int backgroundDrawableBottom = vd2Var3.getBackgroundDrawableBottom() + vd2Var3.getPaddingTop() + vd2Var3.getTop();
                                    if ((vd2Var3.getCurrentPosition().l & 4) == 0) {
                                        backgroundDrawableTop -= bm.M(10.0f);
                                    }
                                    i8 = backgroundDrawableTop;
                                    if ((vd2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = bm.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    i9 = backgroundDrawableBottom;
                                    if (vd2Var3.Oa) {
                                        ja7Var2.m = vd2Var3;
                                    }
                                    i10 = ja7Var2.b;
                                    if (i10 != 0 || i8 < i10) {
                                        ja7Var2.b = i8;
                                    }
                                    i11 = ja7Var2.d;
                                    if (i11 != 0 || i9 > i11) {
                                        ja7Var2.d = i9;
                                    }
                                    i12 = ja7Var2.a;
                                    if (i12 != 0 || backgroundDrawableLeft < i12) {
                                        ja7Var2.a = backgroundDrawableLeft;
                                    }
                                    i13 = ja7Var2.c;
                                    if (i13 != 0 || backgroundDrawableRight > i13) {
                                        ja7Var2.c = backgroundDrawableRight;
                                    }
                                } else {
                                    if (z4) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                    }
                                    ja7Var2.k = vd2Var3.J2();
                                    ja7Var2.l = vd2Var3.I2();
                                    backgroundDrawableLeft = vd2Var3.getBackgroundDrawableLeft() + vd2Var3.getLeft();
                                    backgroundDrawableRight = vd2Var3.getBackgroundDrawableRight() + vd2Var3.getLeft();
                                    int backgroundDrawableTop2 = vd2Var3.getBackgroundDrawableTop() + vd2Var3.getPaddingTop() + vd2Var3.getTop();
                                    int backgroundDrawableBottom2 = vd2Var3.getBackgroundDrawableBottom() + vd2Var3.getPaddingTop() + vd2Var3.getTop();
                                    if ((vd2Var3.getCurrentPosition().l & 4) == 0) {
                                    }
                                    i8 = backgroundDrawableTop2;
                                    if ((vd2Var3.getCurrentPosition().l & 8) == 0) {
                                    }
                                    i9 = backgroundDrawableBottom2;
                                    if (vd2Var3.Oa) {
                                    }
                                    i10 = ja7Var2.b;
                                    if (i10 != 0) {
                                    }
                                    ja7Var2.b = i8;
                                    i11 = ja7Var2.d;
                                    if (i11 != 0) {
                                    }
                                    ja7Var2.d = i9;
                                    i12 = ja7Var2.a;
                                    if (i12 != 0) {
                                    }
                                    ja7Var2.a = backgroundDrawableLeft;
                                    i13 = ja7Var2.c;
                                    if (i13 != 0) {
                                    }
                                    ja7Var2.c = backgroundDrawableRight;
                                }
                            }
                            i22++;
                            i = i6;
                            i2 = 2;
                            f = 0.0f;
                        }
                    }
                    i6 = i;
                    i22++;
                    i = i6;
                    i2 = 2;
                    f = 0.0f;
                }
                i3 = i;
                int i23 = 0;
                while (i23 < arrayList2.size()) {
                    ka7 ka7Var3 = (ka7) arrayList2.get(i23);
                    ja7 ja7Var3 = ka7Var3.m;
                    ArrayList arrayList3 = ka7Var3.d;
                    float T1 = ja7Var3.m.T1(true);
                    float f5 = ja7Var3.a + T1 + ja7Var3.e;
                    float f6 = ja7Var3.b + ja7Var3.f;
                    float f7 = ja7Var3.g + ja7Var3.c + T1;
                    float f8 = ja7Var3.d + ja7Var3.h;
                    if (!ja7Var3.j) {
                        f6 += ja7Var3.m.getTranslationY();
                        f8 += ja7Var3.m.getTranslationY();
                    }
                    float f9 = f6;
                    if (f8 > bm.M(20.0f) + kw1Var.A0.getMeasuredHeight()) {
                        f8 = bm.M(20.0f) + kw1Var.A0.getMeasuredHeight();
                    }
                    boolean z5 = (ja7Var3.m.getScaleX() == f2 && ja7Var3.m.getScaleY() == f2) ? false : true;
                    if (z5) {
                        canvas2.save();
                        ka7Var = ka7Var3;
                        i5 = i21;
                        arrayList = arrayList2;
                        canvas2.scale(ja7Var3.m.getScaleX(), ja7Var3.m.getScaleY(), nq1.y(f7, f5, 2.0f, f5), nq1.y(f8, f9, 2.0f, f9));
                    } else {
                        ka7Var = ka7Var3;
                        i5 = i21;
                        arrayList = arrayList2;
                    }
                    int size = arrayList3.size();
                    int i24 = 0;
                    while (true) {
                        if (i24 >= size) {
                            ja7Var = ja7Var3;
                            z = true;
                            break;
                        }
                        pa7 pa7Var = (pa7) arrayList3.get(i24);
                        ja7Var = ja7Var3;
                        if (kw1Var.o6[pa7.B0(pa7Var.k) == kw1Var.l6 ? (char) 0 : (char) 1].indexOfKey(pa7Var.f1()) < 0) {
                            z = false;
                            break;
                        } else {
                            i24++;
                            ja7Var3 = ja7Var;
                        }
                    }
                    float f10 = f8;
                    kw1 kw1Var2 = kw1Var;
                    boolean z6 = z;
                    ka7 ka7Var4 = ka7Var;
                    ja7Var.m.J0(canvas, (int) f5, (int) f9, (int) f7, (int) f8, ja7Var.k, ja7Var.l, z6, 0);
                    if (ka7Var4 != currentMessagesGroup3) {
                        ja7Var.m = null;
                    }
                    ja7Var.o = ka7Var4.c;
                    if (z5) {
                        canvas.restore();
                        for (int i25 = 0; i25 < childCount; i25++) {
                            View childAt4 = kw1Var2.A0.getChildAt(i25);
                            if (childAt4 instanceof vd2) {
                                vd2 vd2Var4 = (vd2) childAt4;
                                if (vd2Var4.getCurrentMessagesGroup() == ka7Var4) {
                                    int left = vd2Var4.getLeft();
                                    int top = vd2Var4.getTop();
                                    childAt4.setPivotX(((f7 - f5) / 2.0f) + (f5 - left));
                                    childAt4.setPivotY(((f10 - f9) / 2.0f) + (f9 - top));
                                }
                            }
                        }
                    }
                    i23++;
                    canvas2 = canvas;
                    kw1Var = kw1Var2;
                    i21 = i5;
                    arrayList2 = arrayList;
                }
                f3 = 0.0f;
                i4 = 2;
            } else {
                i3 = i;
                i4 = i2;
                f3 = f;
            }
            canvas2 = canvas;
            kw1Var = kw1Var;
            i = i3;
            f = f3;
            i2 = i4;
            i21++;
            hs1Var = this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H1(Canvas canvas, RectF rectF) {
        float f;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = this.i3;
        int size = arrayList3.size();
        kw1 kw1Var = this.H3;
        boolean z = 1;
        boolean z2 = false;
        if (size > 0) {
            for (int i = 0; i < size; i++) {
                vd2 vd2Var = (vd2) arrayList3.get(i);
                if (!kw1Var.Xa(vd2Var, rectF)) {
                    canvas.save();
                    canvas.translate(vd2Var.T1(false) + vd2Var.getLeft(), vd2Var.getY() + vd2Var.getPaddingTop());
                    vd2Var.z1(vd2Var.a() ? vd2Var.getAlpha() : 1.0f, canvas, true);
                    canvas.restore();
                }
            }
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.j3;
        int size2 = arrayList4.size();
        if (size2 > 0) {
            for (int i2 = 0; i2 < size2; i2++) {
                vd2 vd2Var2 = (vd2) arrayList4.get(i2);
                if (!kw1Var.Xa(vd2Var2, rectF)) {
                    float T1 = vd2Var2.T1(false) + vd2Var2.getLeft();
                    float y = vd2Var2.getY() + vd2Var2.getPaddingTop();
                    float alpha = vd2Var2.a() ? vd2Var2.getAlpha() : 1.0f;
                    canvas.save();
                    canvas.translate(T1, y);
                    vd2Var2.setInvalidatesParent(true);
                    vd2Var2.g1(canvas, alpha);
                    vd2Var2.setInvalidatesParent(false);
                    canvas.restore();
                }
            }
            arrayList4.clear();
        }
        ArrayList arrayList5 = this.k3;
        int size3 = arrayList5.size();
        if (size3 > 0) {
            int i3 = 0;
            while (i3 < size3) {
                vd2 vd2Var3 = (vd2) arrayList5.get(i3);
                if (kw1Var.Xa(vd2Var3, rectF)) {
                    arrayList2 = arrayList5;
                } else {
                    boolean z3 = (vd2Var3.getCurrentPosition() == null || (vd2Var3.getCurrentPosition().l & z) != 0) ? z2 : z;
                    float alpha2 = vd2Var3.a() ? vd2Var3.getAlpha() : 1.0f;
                    float T12 = vd2Var3.T1(z2) + vd2Var3.getLeft();
                    float y2 = vd2Var3.getY() + vd2Var3.getPaddingTop();
                    canvas.save();
                    ka7 currentMessagesGroup = vd2Var3.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        ja7 ja7Var = currentMessagesGroup.m;
                        if (ja7Var.j) {
                            float T13 = vd2Var3.T1(z);
                            float f2 = ja7Var.a + T13 + ja7Var.e;
                            arrayList2 = arrayList5;
                            float f3 = ja7Var.b + ja7Var.f;
                            float f4 = ja7Var.c + T13 + ja7Var.g;
                            float f5 = ja7Var.d + ja7Var.h;
                            if (!ja7Var.j) {
                                f3 += vd2Var3.getTranslationY();
                                f5 += vd2Var3.getTranslationY();
                            }
                            canvas.clipRect(f2 + bm.M(8.0f), f3 + bm.M(8.0f), f4 - bm.M(8.0f), f5 - bm.M(8.0f));
                            if (vd2Var3.getTransitionParams().w0) {
                                canvas.translate(T12, y2);
                                vd2Var3.setInvalidatesParent(true);
                                vd2Var3.P0(alpha2, canvas, z3);
                                vd2Var3.setInvalidatesParent(false);
                            }
                            canvas.restore();
                        }
                    }
                    arrayList2 = arrayList5;
                    if (vd2Var3.getTransitionParams().w0) {
                    }
                    canvas.restore();
                }
                i3++;
                arrayList5 = arrayList2;
                z = 1;
                z2 = false;
            }
            f = 8.0f;
            arrayList5.clear();
        } else {
            f = 8.0f;
        }
        ArrayList arrayList6 = this.l3;
        int size4 = arrayList6.size();
        if (size4 > 0) {
            int i4 = 0;
            while (i4 < size4) {
                vd2 vd2Var4 = (vd2) arrayList6.get(i4);
                if (kw1Var.Xa(vd2Var4, rectF)) {
                    arrayList = arrayList6;
                } else {
                    boolean z4 = vd2Var4.getCurrentPosition() != null && (vd2Var4.getCurrentPosition().l & 1) == 0;
                    float alpha3 = vd2Var4.a() ? vd2Var4.getAlpha() : 1.0f;
                    float T14 = vd2Var4.T1(false) + vd2Var4.getLeft();
                    float y3 = vd2Var4.getY() + vd2Var4.getPaddingTop();
                    canvas.save();
                    ka7 currentMessagesGroup2 = vd2Var4.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 != null) {
                        ja7 ja7Var2 = currentMessagesGroup2.m;
                        if (ja7Var2.j) {
                            float T15 = vd2Var4.T1(true);
                            float f6 = ja7Var2.a + T15 + ja7Var2.e;
                            float f7 = ja7Var2.b + ja7Var2.f;
                            float f8 = ja7Var2.c + T15 + ja7Var2.g;
                            arrayList = arrayList6;
                            float f9 = ja7Var2.d + ja7Var2.h;
                            if (!ja7Var2.j) {
                                f7 += vd2Var4.getTranslationY();
                                f9 += vd2Var4.getTranslationY();
                            }
                            canvas.clipRect(f6 + bm.M(f), f7 + bm.M(f), f8 - bm.M(f), f9 - bm.M(f));
                            if (!z4 && vd2Var4.getTransitionParams().w0) {
                                canvas.translate(T14, y3);
                                vd2Var4.setInvalidatesParent(true);
                                vd2Var4.p1(canvas, alpha3, null);
                                vd2Var4.U0(canvas, alpha3);
                                vd2Var4.setInvalidatesParent(false);
                            }
                            canvas.restore();
                        }
                    }
                    arrayList = arrayList6;
                    if (!z4) {
                        canvas.translate(T14, y3);
                        vd2Var4.setInvalidatesParent(true);
                        vd2Var4.p1(canvas, alpha3, null);
                        vd2Var4.U0(canvas, alpha3);
                        vd2Var4.setInvalidatesParent(false);
                    }
                    canvas.restore();
                }
                i4++;
                arrayList6 = arrayList;
            }
            arrayList6.clear();
        }
    }

    public final void I1(boolean z) {
        float f;
        VelocityTracker velocityTracker;
        kw1 kw1Var = this.H3;
        if (!z || (velocityTracker = kw1Var.D9) == null) {
            f = 0.0f;
        } else {
            velocityTracker.computeCurrentVelocity(1000);
            f = kw1Var.D9.getXVelocity();
        }
        VelocityTracker velocityTracker2 = kw1Var.D9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            kw1Var.D9 = null;
        }
        kw1Var.A9 = false;
        kw1Var.C0.R = true;
        z8c z8cVar = kw1Var.n0;
        if (z8cVar != null) {
            z8cVar.settle(f);
        }
    }

    public final void J1(MotionEvent motionEvent) {
        TLRPC.Chat chat;
        ka7 T6;
        pa7 pa7Var;
        boolean z;
        ArrayList arrayList;
        TLRPC.Chat chat2;
        boolean z2;
        kw1 kw1Var = this.H3;
        if (motionEvent != null) {
            kw1Var.R4 = true;
        }
        if (kw1Var.k8() && kw1Var.x9 == null) {
            if (motionEvent == null) {
                if (kw1Var.A9) {
                    I1(false);
                }
                kw1Var.z9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) kw1Var).inPreviewMode;
                    boolean z3 = (z2 || kw1Var.A7() || motionEvent.getX() < ((float) getMeasuredWidth()) * 0.55f) ? false : true;
                    kw1Var.z9 = z3;
                    if (z3) {
                        kw1Var.A9 = false;
                        kw1Var.B9 = motionEvent.getX();
                        kw1Var.C9 = motionEvent.getY();
                        VelocityTracker velocityTracker = kw1Var.D9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        kw1Var.D9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                    kw1Var.A9 = false;
                } else if (kw1Var.z9 || kw1Var.A9) {
                    if (actionMasked != 2) {
                        if (actionMasked == 1 || actionMasked == 3) {
                            if (kw1Var.A9) {
                                VelocityTracker velocityTracker2 = kw1Var.D9;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.addMovement(motionEvent);
                                }
                                I1(actionMasked == 1);
                            }
                            kw1Var.z9 = false;
                            return;
                        }
                        return;
                    }
                    VelocityTracker velocityTracker3 = kw1Var.D9;
                    if (velocityTracker3 != null) {
                        velocityTracker3.addMovement(motionEvent);
                    }
                    float x = motionEvent.getX() - kw1Var.B9;
                    float abs = Math.abs(motionEvent.getY() - kw1Var.C9);
                    if (!kw1Var.z9 || kw1Var.A9 || getScrollState() != 0 || x > (-bm.c1(true, 0.4f)) || Math.abs(x) / 3.0f <= abs || kw1Var.C6() == null) {
                        if (kw1Var.A9) {
                            kw1Var.n0.setProgress((-(motionEvent.getX() - kw1Var.B9)) / kw1Var.n0.getContentWidth());
                            return;
                        }
                        return;
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    super.onInterceptTouchEvent(obtain2);
                    obtain2.recycle();
                    kw1Var.C0.R = false;
                    kw1Var.z9 = false;
                    kw1Var.A9 = true;
                    kw1Var.B9 = motionEvent.getX();
                    z8c z8cVar = kw1Var.n0;
                    ValueAnimator valueAnimator = z8cVar.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        z8cVar.K = null;
                    }
                    bm.w1(kw1Var.m1);
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        return;
                    }
                    return;
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !kw1Var.E9 && !kw1Var.y9 && kw1Var.x9 == null) {
            z = ((e) kw1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof vd2)) {
                    if (!(pressedChildView instanceof pm1)) {
                        return;
                    }
                    pm1 pm1Var = (pm1) pressedChildView;
                    float x2 = motionEvent.getX() - pressedChildView.getX();
                    float y = motionEvent.getY() - pressedChildView.getY();
                    if (!pm1Var.S()) {
                        return;
                    }
                    txc txcVar = pm1Var.I0;
                    float f = (x2 - pm1Var.K0) - (pm1Var.j0 / 2.0f);
                    float paddingTop = (y - pm1Var.L0) - pm1Var.getPaddingTop();
                    sxc sxcVar = txcVar.m;
                    if (sxcVar != null && sxcVar.n && txcVar.w.contains((int) f, (int) paddingTop)) {
                        return;
                    }
                }
                if (kw1Var.x9 != null) {
                    kw1Var.Cc(0.0f);
                }
                kw1Var.x9 = pressedChildView;
                pa7 p7 = kw1Var.p7();
                boolean O4 = kw1Var.O4(p7);
                int i = kw1Var.g4;
                if ((i != 0 && i != 5 && i != 8 && (i != 3 || kw1Var.s4 != kw1Var.getUserConfig().e())) || (((arrayList = kw1Var.p4) != null && arrayList.contains(p7)) || ((kw1Var.Z6(p7) == 1 && (pa7.B0(p7.k) == kw1Var.d7 || p7.n5())) || ((kw1Var.h == null && p7.f1() < 0) || (((chat2 = kw1Var.e) != null && we2.c0(chat2) && !O4) || kw1Var.A7() || (pa7.d3(p7.k) && p7.O3())))))) {
                    kw1Var.Cc(0.0f);
                    kw1Var.x9 = null;
                    return;
                } else {
                    this.p3 = motionEvent.getPointerId(0);
                    kw1Var.y9 = true;
                    this.n3 = (int) motionEvent.getX();
                    this.o3 = (int) motionEvent.getY();
                    return;
                }
            }
        }
        if (kw1Var.x9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.p3) {
            int max = Math.max(bm.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.n3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.o3);
            if (getScrollState() == 0 && kw1Var.y9 && !kw1Var.E9 && max <= (-bm.c1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                kw1Var.x9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                kw1Var.C0.R = false;
                kw1Var.y9 = false;
                kw1Var.E9 = true;
                this.n3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            }
            if (kw1Var.E9) {
                if (Math.abs(max) < bm.M(50.0f)) {
                    this.t3 = false;
                } else if (!this.t3) {
                    try {
                        performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    this.t3 = true;
                }
                float f2 = max;
                kw1Var.Cc(f2);
                pa7 p72 = kw1Var.p7();
                if (p72 != null && (p72.h4() || pa7.L4(p72.k))) {
                    kw1Var.xd(false, false);
                }
                View view = kw1Var.x9;
                if (view instanceof vd2) {
                    K1((vd2) view, f2);
                }
                invalidate();
                return;
            }
            return;
        }
        if (kw1Var.x9 != null) {
            if (motionEvent != null) {
                if (motionEvent.getPointerId(0) != this.p3) {
                    return;
                }
                if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1 && motionEvent.getAction() != 6) {
                    return;
                }
            }
            if (motionEvent != null && motionEvent.getAction() != 3) {
                View view2 = kw1Var.x9;
                if (Math.abs(view2 instanceof vd2 ? ((vd2) view2).T1(false) : view2 instanceof pm1 ? ((pm1) view2).getWalletSlidingOffset() : 0.0f) >= bm.M(50.0f)) {
                    pa7 p73 = kw1Var.p7();
                    boolean O42 = kw1Var.O4(p73);
                    ct1 ct1Var = kw1Var.d1;
                    if ((ct1Var == null || ct1Var.getVisibility() != 0 || ((kw1Var.X0 && O42) || p73.X1)) && ((chat = kw1Var.e) == null || ((!we2.r0(chat) || kw1Var.j8()) && ((!we2.T(kw1Var.e) || we2.w(5, kw1Var.e) || kw1Var.e.megagroup) && we2.n(kw1Var.e))))) {
                        kw1Var.ec(kw1Var.p7());
                    } else {
                        if (p73.d1() != 0 && (T6 = kw1Var.T6(p73.d1())) != null && (pa7Var = T6.h) != null) {
                            p73 = pa7Var;
                        }
                        kw1Var.F5 = p73;
                        Bundle j = bh4.j(3, "onlySelect", "dialogsType", true);
                        j.putBoolean("quote", true);
                        j.putBoolean("reply_to", true);
                        kw1Var.Wa(j, p73);
                        j.putInt("messagesCount", 1);
                        j.putBoolean("canSelectTopics", true);
                        bm3 bm3Var = new bm3(j);
                        bm3Var.E2 = kw1Var;
                        kw1Var.presentFragment(bm3Var);
                    }
                }
            }
            View view3 = kw1Var.x9;
            float slidingOffsetX = view3 instanceof vd2 ? ((vd2) view3).getSlidingOffsetX() : view3 instanceof pm1 ? ((pm1) view3).getWalletSlidingOffset() : 0.0f;
            this.s3 = slidingOffsetX;
            if (slidingOffsetX == 0.0f) {
                kw1Var.x9 = null;
            }
            this.q3 = System.currentTimeMillis();
            this.r3 = 0.0f;
            invalidate();
            kw1Var.y9 = false;
            kw1Var.E9 = false;
            kw1Var.C0.R = true;
        }
    }

    @Override // hf9
    public final boolean K0(View view) {
        return (view.getVisibility() == 4 || view.getVisibility() == 8) ? false : true;
    }

    public final void K1(vd2 vd2Var, float f) {
        ka7 currentMessagesGroup = vd2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != vd2Var && (childAt instanceof vd2)) {
                vd2 vd2Var2 = (vd2) childAt;
                if (vd2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    vd2Var2.setSlidingOffset(f);
                    vd2Var2.invalidate();
                }
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final AccessibilityNodeInfo createAccessibilityNodeInfo() {
        if (this.H3.h != null) {
            return null;
        }
        return super.createAccessibilityNodeInfo();
    }

    @Override // hf9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        kw1 kw1Var = this.H3;
        kw1Var.L8 = null;
        canvas.save();
        this.F1.setEmpty();
        if (kw1Var.ma != 0.0f) {
            int save = canvas.save();
            float measuredHeight = (-kw1Var.ma) - (kw1Var.ta != 0.0f ? (kw1Var.A0.getMeasuredHeight() - kw1Var.ma) * kw1Var.ta : 0.0f);
            kw1Var.Ya = measuredHeight;
            canvas.translate(0.0f, measuredHeight);
            G1(canvas, null);
            super.dispatchDraw(canvas);
            H1(canvas, null);
            canvas.restoreToCount(save);
        } else {
            G1(canvas, null);
            super.dispatchDraw(canvas);
            H1(canvas, null);
        }
        canvas.restore();
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:493)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:496)
        */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x002b, code lost:
    
        if ((java.lang.System.currentTimeMillis() - r2.f7) <= 200) goto L8;
     */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(android.graphics.Canvas r44) {
        /*
            Method dump skipped, instructions count: 1398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hs1.draw(android.graphics.Canvas):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:127:0x0285, code lost:
    
        if ((r4 & 1) != 0) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0237, code lost:
    
        if (r8.c != 0) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x022a, code lost:
    
        if (r9.getTransitionParams().x0 != false) goto L133;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x05b9  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x05ec  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x063c  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0686  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0665  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x061f  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0193  */
    /* JADX WARN: Type inference failed for: r0v44, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v45, types: [cq5] */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v53, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v54, types: [cq5] */
    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        vd2 vd2Var;
        boolean z;
        pm1 pm1Var;
        vd2 vd2Var2;
        int i;
        int i2;
        ka7 ka7Var;
        boolean z2;
        float f;
        boolean z3;
        float f2;
        boolean z4;
        float f3;
        boolean z5;
        boolean z6;
        int paddingTop;
        boolean z7;
        float f4;
        float checkBoxTranslation;
        int layoutHeight;
        float f5;
        int b;
        ka7 ka7Var2;
        ?? r0;
        int b2;
        int i3;
        float x;
        float y;
        byte b3;
        pa7 pa7Var;
        kw1 kw1Var = this.H3;
        if (kw1Var.g8()) {
            invalidate();
        }
        boolean z8 = view == kw1Var.b9;
        if (view instanceof vd2) {
            vd2Var = (vd2) view;
            z = vd2Var.xb.x0;
        } else {
            vd2Var = null;
            z = false;
        }
        if (((view.getY() > getMeasuredHeight() || view.getY() + view.getMeasuredHeight() < 0.0f) && !z) || view.getVisibility() == 4 || view.getVisibility() == 8) {
            z8 = true;
        }
        if (view instanceof vd2) {
            vd2Var2 = (vd2) view;
            if (kw1Var.F6.contains(vd2Var2)) {
                z8 = true;
            }
            ha7 currentPosition = vd2Var2.getCurrentPosition();
            ka7Var = vd2Var2.getCurrentMessagesGroup();
            if (currentPosition != null) {
                int i4 = currentPosition.e;
                int i5 = currentPosition.i;
                if (i4 != i5 && i5 == 1000 && currentPosition.m == null && ka7Var.b) {
                    i = vd2Var2.getBackgroundDrawableLeft();
                    i2 = 0;
                    b3 = vd2Var2.L1;
                    if (b3 != 7) {
                    }
                    kw1Var.L8 = vd2Var2;
                    if (!z8) {
                    }
                    if (z8) {
                    }
                    pm1Var = null;
                } else if (currentPosition.m != null) {
                    i2 = view.getBottom() - bm.M((vd2Var2.I2() ? 1 : 0) + 1);
                    i = 0;
                    b3 = vd2Var2.L1;
                    if ((b3 != 7 || b3 == 4) && (pa7Var = vd2Var2.S5) != null && pa7Var.D != 5 && MediaController.z().H(vd2Var2.S5)) {
                        kw1Var.L8 = vd2Var2;
                    }
                    if (!z8) {
                        View view2 = kw1Var.b9;
                        if (view2 instanceof vd2) {
                            vd2 vd2Var3 = (vd2) view2;
                            if (vd2Var3.getCurrentMessagesGroup() != null && vd2Var3.getCurrentMessagesGroup() == ka7Var) {
                                z8 = true;
                            }
                        }
                    }
                    if (z8) {
                        vd2Var2.getPhotoImage().getClass();
                    }
                    pm1Var = null;
                }
            }
            i = 0;
            i2 = 0;
            b3 = vd2Var2.L1;
            if (b3 != 7) {
            }
            kw1Var.L8 = vd2Var2;
            if (!z8) {
            }
            if (z8) {
            }
            pm1Var = null;
        } else {
            pm1Var = view instanceof pm1 ? (pm1) view : null;
            vd2Var2 = null;
            i = 0;
            i2 = 0;
            ka7Var = null;
        }
        if (i != 0) {
            canvas.save();
        } else if (i2 != 0) {
            canvas.save();
        }
        if (z8) {
            z8 = false;
        }
        if (z8) {
            z2 = true;
            f = 0.0f;
            z3 = false;
        } else {
            boolean z9 = (vd2Var2 == null || vd2Var2.xb.w1 || ka7Var == null || !ka7Var.m.j) ? false : true;
            if (z9) {
                canvas.save();
                float T1 = vd2Var2.T1(true);
                ja7 ja7Var = ka7Var.m;
                z2 = true;
                float f6 = ja7Var.c + T1;
                f = 0.0f;
                canvas.clipRect(ja7Var.a + T1 + ja7Var.e + bm.M(4.0f), ja7Var.b + ja7Var.f + bm.M(4.0f), (f6 + ja7Var.g) - bm.M(4.0f), (ja7Var.d + ja7Var.h) - bm.M(4.0f));
            } else {
                z2 = true;
                f = 0.0f;
            }
            if (vd2Var2 != null) {
                ce2 ce2Var = vd2Var2.xb;
                if (ce2Var.w1) {
                    canvas.save();
                    canvas.translate(vd2Var2.getX(), vd2Var2.getY());
                    vd2Var2.c1(canvas);
                    canvas.restore();
                    z3 = ce2Var.h;
                } else if (z9) {
                    z3 = super.drawChild(canvas, view, j);
                }
                if (z9) {
                    canvas.restore();
                }
                if (vd2Var2 == null && vd2Var2.k2()) {
                    canvas.save();
                    canvas.translate(vd2Var2.getX(), vd2Var2.getPaddingTopAnimated() + vd2Var2.getY());
                    vd2Var2.h1(canvas);
                    canvas.restore();
                } else if (pm1Var != null) {
                    canvas.save();
                    canvas.translate(pm1Var.getX(), pm1Var.getY());
                    pm1Var.H(canvas);
                    canvas.restore();
                }
            }
            z3 = super.drawChild(canvas, view, j);
            if (z9) {
            }
            if (vd2Var2 == null) {
            }
            if (pm1Var != null) {
            }
        }
        if (i != 0 || i2 != 0) {
            canvas.restore();
        }
        if (view.getTranslationY() != f) {
            canvas.save();
            f2 = f;
            canvas.translate(f2, view.getTranslationY());
        } else {
            f2 = f;
        }
        if (vd2Var2 != null) {
            vd2Var2.R0(canvas);
        }
        if (view.getTranslationY() != f2) {
            canvas.restore();
        }
        if (view.getTranslationY() != f2) {
            canvas.save();
            canvas.translate(f2, view.getTranslationY());
        }
        if (vd2Var2 != null) {
            pa7 messageObject = vd2Var2.getMessageObject();
            ha7 currentPosition2 = vd2Var2.getCurrentPosition();
            if (!z8) {
                if (currentPosition2 != null) {
                    if (!currentPosition2.h) {
                        if (currentPosition2.a == 0) {
                        }
                        if (currentPosition2 == null || vd2Var2.getTransitionParams().D0 || vd2Var2.getTransitionParams().x0) {
                            if (currentPosition2 != null || (currentPosition2.l & vd2Var2.B()) != 0) {
                                this.k3.add(vd2Var2);
                            }
                            if (currentPosition2 != null) {
                                int i6 = currentPosition2.l;
                                if ((i6 & 8) != 0) {
                                }
                            }
                            this.l3.add(vd2Var2);
                        }
                        if (kw1Var.K8 != null && ((messageObject.h4() || pa7.L4(messageObject.k)) && !messageObject.T4() && MediaController.z().H(messageObject))) {
                            ImageReceiver photoImage = vd2Var2.getPhotoImage();
                            x = vd2Var2.getX() + photoImage.L0;
                            y = (kw1Var.A0.getY() + ((vd2Var2.getY() + vd2Var2.getPaddingTop()) + photoImage.M0)) - kw1Var.K8.getTop();
                            if (kw1Var.K8.getTranslationX() == x || kw1Var.K8.getTranslationY() != y) {
                                kw1Var.K8.setTranslationX(x);
                                kw1Var.K8.setTranslationY(y);
                                kw1Var.fragmentView.invalidate();
                                kw1Var.K8.invalidate();
                            }
                        }
                    }
                }
                if (currentPosition2 == null || currentPosition2.h) {
                    this.i3.add(vd2Var2);
                }
                if ((currentPosition2 == null || (currentPosition2.a == 0 && currentPosition2.c == 0)) && vd2Var2.j2()) {
                    this.j3.add(vd2Var2);
                }
                if (currentPosition2 == null) {
                }
                if (currentPosition2 != null) {
                }
                this.k3.add(vd2Var2);
                if (currentPosition2 != null) {
                }
                this.l3.add(vd2Var2);
                if (kw1Var.K8 != null) {
                    ImageReceiver photoImage2 = vd2Var2.getPhotoImage();
                    x = vd2Var2.getX() + photoImage2.L0;
                    y = (kw1Var.A0.getY() + ((vd2Var2.getY() + vd2Var2.getPaddingTop()) + photoImage2.M0)) - kw1Var.K8.getTop();
                    if (kw1Var.K8.getTranslationX() == x) {
                    }
                    kw1Var.K8.setTranslationX(x);
                    kw1Var.K8.setTranslationY(y);
                    kw1Var.fragmentView.invalidate();
                    kw1Var.K8.invalidate();
                }
            }
        }
        if (vd2Var != null) {
            pa7 messageObject2 = vd2Var.getMessageObject();
            ha7 currentPosition3 = vd2Var.getCurrentPosition();
            ImageReceiver avatarImage = vd2Var.getAvatarImage();
            if (avatarImage != null && kw1Var.m7() < 1.0f) {
                ka7 u7 = kw1Var.u7(messageObject2);
                if (!vd2Var.getMessageObject().Z) {
                    kw1Var.A0.getClass();
                    if (RecyclerView.S(view) != -1) {
                        z5 = z2;
                        z6 = (!kw1Var.A0.W1 || (u7 != null && u7.m.j)) ? z2 : false;
                        paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                        if (vd2Var.l()) {
                            if (vd2Var.Oa) {
                                b2 = ((SparseArray) kw1Var.q9.s).indexOfValue(view);
                                if (b2 >= 0) {
                                    b2 = ((SparseArray) kw1Var.q9.s).keyAt(b2);
                                }
                            } else {
                                b2 = kw1Var.A0.U(view).b();
                            }
                            if (b2 >= 0) {
                                if (u7 != null) {
                                    ArrayList arrayList = u7.e;
                                    if (currentPosition3 != null) {
                                        int indexOf = arrayList.indexOf(currentPosition3);
                                        f4 = 1.0f;
                                        int size = arrayList.size();
                                        z4 = z3;
                                        if ((currentPosition3.l & 8) == 0) {
                                            i3 = b2 - 1;
                                            int i7 = indexOf + 1;
                                            while (i7 < size) {
                                                z7 = z5;
                                                if (((ha7) arrayList.get(i7)).c > currentPosition3.d) {
                                                    break;
                                                }
                                                i3--;
                                                i7++;
                                                z5 = z7;
                                            }
                                        } else {
                                            i3 = (b2 - size) + indexOf;
                                        }
                                        z7 = z5;
                                        if (vd2Var.Oa) {
                                            if (kw1Var.A0.L(i3) != null) {
                                                if (view.getTranslationY() != 0.0f) {
                                                    canvas.restore();
                                                }
                                                avatarImage.v0(false, false);
                                                return z4;
                                            }
                                        } else if (((View) ((SparseArray) kw1Var.q9.s).get(i3)) != null) {
                                            if (view.getTranslationY() != 0.0f) {
                                                canvas.restore();
                                            }
                                            avatarImage.v0(false, false);
                                            return z4;
                                        }
                                        checkBoxTranslation = vd2Var.getCheckBoxTranslation() + vd2Var.getSlidingOffsetX();
                                        layoutHeight = (int) (vd2Var2.getLayoutHeight() + vd2Var2.getTransitionParams().j0 + ((int) (vd2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                        int measuredHeight = kw1Var.A0.getMeasuredHeight() - kw1Var.A0.getPaddingBottom();
                                        boolean z10 = ((!vd2Var.m1 || vd2Var.n1) && checkBoxTranslation == 0.0f) ? z2 : false;
                                        if (!vd2Var.K2() || vd2Var.getTransitionParams().l2) {
                                            if (vd2Var.getTransitionParams().l2) {
                                                float f7 = vd2Var.getTransitionParams().L1;
                                                if (!vd2Var.K2()) {
                                                    f7 = f4 - f7;
                                                }
                                                layoutHeight = (int) bh4.A(f4, f7, Math.min(layoutHeight, measuredHeight), layoutHeight * f7);
                                            }
                                        } else if (layoutHeight > measuredHeight) {
                                            layoutHeight = measuredHeight;
                                        }
                                        if (!z6 && view.getTranslationY() != 0.0f) {
                                            canvas.restore();
                                        }
                                        if (vd2Var.i()) {
                                            if (vd2Var.Oa) {
                                                b = ((SparseArray) kw1Var.q9.s).indexOfValue(view);
                                                if (b >= 0) {
                                                    b = ((SparseArray) kw1Var.q9.s).keyAt(b);
                                                }
                                            } else {
                                                b = kw1Var.A0.U(view).b();
                                            }
                                            if (b >= 0) {
                                                int i8 = b;
                                                float f8 = checkBoxTranslation;
                                                vd2 vd2Var4 = vd2Var;
                                                int i9 = 0;
                                                while (i9 < 20) {
                                                    i9++;
                                                    if (u7 != null) {
                                                        ArrayList arrayList2 = u7.e;
                                                        if (currentPosition3 != null) {
                                                            int indexOf2 = arrayList2.indexOf(currentPosition3);
                                                            if (indexOf2 < 0) {
                                                                break;
                                                            }
                                                            arrayList2.size();
                                                            ka7Var2 = u7;
                                                            if ((currentPosition3.l & 4) != 0) {
                                                                i8 = i8 + indexOf2 + 1;
                                                            } else {
                                                                i8++;
                                                                for (int i10 = indexOf2 - 1; i10 >= 0 && ((ha7) arrayList2.get(i10)).d >= currentPosition3.c; i10--) {
                                                                    i8++;
                                                                }
                                                            }
                                                            if (!vd2Var4.k()) {
                                                                ?? r02 = (View) ((SparseArray) kw1Var.q9.s).get(i8);
                                                                if (r02 == 0) {
                                                                    break;
                                                                }
                                                                paddingTop = r02.getPaddingTop() + r02.getTop();
                                                                if (!(r02 instanceof cq5)) {
                                                                    break;
                                                                }
                                                                r0 = (cq5) r02;
                                                                checkBoxTranslation = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation <= 0.0f) {
                                                                    checkBoxTranslation = f8;
                                                                }
                                                                if (!r0.i()) {
                                                                    vd2Var = r0;
                                                                    break;
                                                                }
                                                                f8 = checkBoxTranslation;
                                                                vd2Var4 = r0;
                                                                u7 = ka7Var2;
                                                            } else {
                                                                ig9 L = kw1Var.A0.L(i8);
                                                                if (L == null) {
                                                                    break;
                                                                }
                                                                ?? r03 = L.a;
                                                                paddingTop = r03.getPaddingTop() + r03.getTop();
                                                                if (!(r03 instanceof vd2)) {
                                                                    break;
                                                                }
                                                                r0 = (cq5) r03;
                                                                checkBoxTranslation = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation <= 0.0f) {
                                                                    checkBoxTranslation = f8;
                                                                }
                                                                if (!r0.i()) {
                                                                    vd2Var = r0;
                                                                    break;
                                                                }
                                                                f8 = checkBoxTranslation;
                                                                vd2Var4 = r0;
                                                                u7 = ka7Var2;
                                                            }
                                                        }
                                                    }
                                                    ka7Var2 = u7;
                                                    i8++;
                                                    if (!vd2Var4.k()) {
                                                    }
                                                }
                                                vd2Var = vd2Var4;
                                                checkBoxTranslation = f8;
                                            }
                                        }
                                        if (layoutHeight - bm.M(48.0f) < paddingTop) {
                                            layoutHeight = bm.M(48.0f) + paddingTop;
                                        }
                                        if (!vd2Var.l()) {
                                            int bottom = z6 ? view.getBottom() : (int) (vd2Var.getDeltaBottom() + vd2Var.getY() + vd2Var.getMeasuredHeight());
                                            if (layoutHeight > bottom) {
                                                layoutHeight = bottom;
                                            }
                                        }
                                        canvas.save();
                                        if (checkBoxTranslation != 0.0f) {
                                            canvas.translate(checkBoxTranslation, 0.0f);
                                        }
                                        if (vd2Var instanceof vd2) {
                                            vd2 vd2Var5 = vd2Var;
                                            if (vd2Var5.getCurrentMessagesGroup() != null && vd2Var5.getCurrentMessagesGroup().m.j) {
                                                layoutHeight = (int) (layoutHeight - vd2Var5.getTranslationY());
                                            }
                                        }
                                        if (z7) {
                                            avatarImage.M0 = layoutHeight - bm.M(44.0f);
                                        }
                                        if (vd2Var.a()) {
                                            f5 = 1.0f;
                                            avatarImage.setAlpha(1.0f - kw1Var.m7());
                                        } else {
                                            avatarImage.setAlpha(vd2Var.getAlpha() * (1.0f - kw1Var.m7()));
                                            canvas.scale(vd2Var.getScaleX(), vd2Var.getScaleY(), vd2Var.getPivotX() + vd2Var.getX(), vd2Var.getY() + (vd2Var.getHeight() >> 1));
                                            f5 = 1.0f;
                                        }
                                        if (z7) {
                                            avatarImage.v0(z2, false);
                                        }
                                        if (kw1Var.m7() <= 0.0f) {
                                            canvas.scale(f5 - kw1Var.m7(), f5 - kw1Var.m7(), avatarImage.w(), avatarImage.x());
                                            f3 = 0.0f;
                                            canvas.translate(kw1Var.m7() * bm.M(24.0f), 0.0f);
                                        } else {
                                            f3 = 0.0f;
                                        }
                                        avatarImage.h(canvas, null);
                                        canvas.restore();
                                        if (!z6 && view.getTranslationY() != f3) {
                                            canvas.save();
                                        }
                                        if (view.getTranslationY() != f3) {
                                            canvas.restore();
                                        }
                                        return z4;
                                    }
                                }
                                z4 = z3;
                                z7 = z5;
                                f4 = 1.0f;
                                i3 = b2 - 1;
                                if (vd2Var.Oa) {
                                }
                                checkBoxTranslation = vd2Var.getCheckBoxTranslation() + vd2Var.getSlidingOffsetX();
                                layoutHeight = (int) (vd2Var2.getLayoutHeight() + vd2Var2.getTransitionParams().j0 + ((int) (vd2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                int measuredHeight2 = kw1Var.A0.getMeasuredHeight() - kw1Var.A0.getPaddingBottom();
                                if (vd2Var.m1) {
                                }
                                if (vd2Var.K2()) {
                                }
                                if (vd2Var.getTransitionParams().l2) {
                                }
                                if (!z6) {
                                    canvas.restore();
                                }
                                if (vd2Var.i()) {
                                }
                                if (layoutHeight - bm.M(48.0f) < paddingTop) {
                                }
                                if (!vd2Var.l()) {
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                }
                                if (vd2Var instanceof vd2) {
                                }
                                if (z7) {
                                }
                                if (vd2Var.a()) {
                                }
                                if (z7) {
                                }
                                if (kw1Var.m7() <= 0.0f) {
                                }
                                avatarImage.h(canvas, null);
                                canvas.restore();
                                if (!z6) {
                                    canvas.save();
                                }
                                if (view.getTranslationY() != f3) {
                                }
                                return z4;
                            }
                        }
                        z4 = z3;
                        z7 = z5;
                        f4 = 1.0f;
                        checkBoxTranslation = vd2Var.getCheckBoxTranslation() + vd2Var.getSlidingOffsetX();
                        layoutHeight = (int) (vd2Var2.getLayoutHeight() + vd2Var2.getTransitionParams().j0 + ((int) (vd2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                        int measuredHeight22 = kw1Var.A0.getMeasuredHeight() - kw1Var.A0.getPaddingBottom();
                        if (vd2Var.m1) {
                        }
                        if (vd2Var.K2()) {
                        }
                        if (vd2Var.getTransitionParams().l2) {
                        }
                        if (!z6) {
                        }
                        if (vd2Var.i()) {
                        }
                        if (layoutHeight - bm.M(48.0f) < paddingTop) {
                        }
                        if (!vd2Var.l()) {
                        }
                        canvas.save();
                        if (checkBoxTranslation != 0.0f) {
                        }
                        if (vd2Var instanceof vd2) {
                        }
                        if (z7) {
                        }
                        if (vd2Var.a()) {
                        }
                        if (z7) {
                        }
                        if (kw1Var.m7() <= 0.0f) {
                        }
                        avatarImage.h(canvas, null);
                        canvas.restore();
                        if (!z6) {
                        }
                        if (view.getTranslationY() != f3) {
                        }
                        return z4;
                    }
                }
                z5 = false;
                if (kw1Var.A0.W1) {
                }
                paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                if (vd2Var.l()) {
                }
                z4 = z3;
                z7 = z5;
                f4 = 1.0f;
                checkBoxTranslation = vd2Var.getCheckBoxTranslation() + vd2Var.getSlidingOffsetX();
                layoutHeight = (int) (vd2Var2.getLayoutHeight() + vd2Var2.getTransitionParams().j0 + ((int) (vd2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                int measuredHeight222 = kw1Var.A0.getMeasuredHeight() - kw1Var.A0.getPaddingBottom();
                if (vd2Var.m1) {
                }
                if (vd2Var.K2()) {
                }
                if (vd2Var.getTransitionParams().l2) {
                }
                if (!z6) {
                }
                if (vd2Var.i()) {
                }
                if (layoutHeight - bm.M(48.0f) < paddingTop) {
                }
                if (!vd2Var.l()) {
                }
                canvas.save();
                if (checkBoxTranslation != 0.0f) {
                }
                if (vd2Var instanceof vd2) {
                }
                if (z7) {
                }
                if (vd2Var.a()) {
                }
                if (z7) {
                }
                if (kw1Var.m7() <= 0.0f) {
                }
                avatarImage.h(canvas, null);
                canvas.restore();
                if (!z6) {
                }
                if (view.getTranslationY() != f3) {
                }
                return z4;
            }
        }
        z4 = z3;
        f3 = 0.0f;
        if (view.getTranslationY() != f3) {
        }
        return z4;
    }

    /* JADX WARN: Removed duplicated region for block: B:193:0x072f  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x081f  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x073f  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x08c2  */
    /* JADX WARN: Removed duplicated region for block: B:226:? A[RETURN, SYNTHETIC] */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f2;
        int i;
        ze2 ze2Var;
        int i2;
        float f3;
        int i3;
        String M0;
        String M02;
        String M03;
        int i4;
        TLRPC.TL_forumTopic tL_forumTopic;
        int i5;
        hs1 hs1Var;
        Paint paint;
        Paint paint2;
        float f4;
        float f5;
        float f6;
        fo4 fo4Var;
        float f7;
        float f8;
        Paint paint3;
        float f9;
        Paint paint4;
        Paint paint5;
        float f10;
        float f11;
        Paint paint6;
        iwb iwbVar;
        float f12;
        fo4 fo4Var2;
        float f13;
        int i6;
        Paint paint7;
        super.onDraw(canvas);
        kw1 kw1Var = this.H3;
        View view = kw1Var.x9;
        if (view != null) {
            float slidingOffsetX = view instanceof vd2 ? ((vd2) view).getSlidingOffsetX() : view instanceof pm1 ? ((pm1) view).getWalletSlidingOffset() : 0.0f;
            if (!kw1Var.y9 && !kw1Var.E9 && this.s3 != 0.0f && slidingOffsetX != 0.0f) {
                long currentTimeMillis = System.currentTimeMillis();
                float f14 = ((currentTimeMillis - this.q3) / 180.0f) + this.r3;
                this.r3 = f14;
                if (f14 > 1.0f) {
                    this.r3 = 1.0f;
                    f14 = 1.0f;
                }
                this.q3 = currentTimeMillis;
                float interpolation = (1.0f - bm.F.getInterpolation(f14)) * this.s3;
                if (interpolation == 0.0f) {
                    this.s3 = 0.0f;
                }
                View view2 = kw1Var.x9;
                if (view2 instanceof vd2) {
                    K1((vd2) view2, interpolation);
                }
                kw1Var.Cc(interpolation);
                pa7 p7 = kw1Var.p7();
                if (p7 != null && (p7.h4() || pa7.L4(p7.k))) {
                    kw1Var.xd(false, false);
                }
                float f15 = this.r3;
                if (f15 == 1.0f || f15 == 0.0f) {
                    kw1Var.Cc(0.0f);
                    kw1Var.x9 = null;
                }
                invalidate();
            }
            if (kw1Var.x9 != null && Thread.currentThread() == Looper.getMainLooper().getThread()) {
                Paint c1 = c1("paintChatActionBackground");
                Paint paint8 = nwb.h2;
                Paint paint9 = this.v3;
                if (paint9.getColor() != c1.getColor()) {
                    paint9.setColor(c1.getColor());
                }
                Paint paint10 = this.w3;
                if (paint10.getColor() != paint8.getColor()) {
                    paint10.setColor(paint8.getColor());
                }
                if (paint9.getShader() != c1.getShader()) {
                    paint9.setShader(c1.getShader());
                }
                if (paint10.getShader() != paint8.getShader()) {
                    paint10.setShader(paint8.getShader());
                }
                fo4 fo4Var3 = this.z3;
                float f16 = fo4Var3.a;
                f = 255.0f;
                float f17 = this.u3;
                float f18 = f16 / f17;
                f2 = 2.0f;
                int color = paint10.getColor();
                if (f18 > 1.0f) {
                    this.D3 = true;
                }
                View view3 = kw1Var.x9;
                i = 2;
                float T1 = view3 instanceof vd2 ? ((vd2) view3).T1(false) : view3 instanceof pm1 ? ((pm1) view3).getWalletSlidingOffset() : 0.0f;
                fo4 fo4Var4 = this.x3;
                float f19 = fo4Var4.a;
                fo4 fo4Var5 = this.B3;
                fya fyaVar = this.C3;
                fya fyaVar2 = this.A3;
                if (f19 == 0.0f) {
                    fyaVar2.d();
                    paint = c1;
                    paint2 = paint8;
                    fyaVar2.m.i = 0.0d;
                    fo4Var3.a = 0.0f;
                    fyaVar.d();
                    fyaVar.m.i = 0.0d;
                    fo4Var5.a = 0.0f;
                    this.D3 = false;
                } else {
                    paint = c1;
                    paint2 = paint8;
                }
                if (((float) fyaVar2.m.i) != f17) {
                    f4 = 1.0f;
                    f5 = r2f.a(((-T1) - bm.M(20.0f)) / bm.M(30.0f), 0.0f, 1.0f);
                } else {
                    f4 = 1.0f;
                    f5 = 1.0f;
                }
                if (f5 == f4) {
                    gya gyaVar = fyaVar2.m;
                    f6 = 20.0f;
                    fo4Var = fo4Var5;
                    if (((float) gyaVar.i) != f17) {
                        double d = f17;
                        gyaVar.i = d;
                        fyaVar2.h();
                        fyaVar.m.i = d;
                        fyaVar.h();
                    }
                } else {
                    f6 = 20.0f;
                    fo4Var = fo4Var5;
                }
                float f20 = T1 <= ((float) (-bm.M(f6))) ? f17 : 0.0f;
                fya fyaVar3 = this.y3;
                gya gyaVar2 = fyaVar3.m;
                if (f20 != ((float) gyaVar2.i)) {
                    gyaVar2.i = f20;
                    if (!fyaVar3.f) {
                        fyaVar3.h();
                    }
                }
                float f21 = fo4Var4.a / f17;
                pa7 p72 = kw1Var.p7();
                float measuredWidth = (T1 * ((p72 == null || !p72.O3()) ? 1.0f : 0.5f)) + getMeasuredWidth();
                float measuredHeight = (kw1Var.x9.getMeasuredHeight() / 2.0f) + kw1Var.x9.getTop();
                if (this.D3) {
                    f8 = f18;
                    f7 = 0.0f;
                } else {
                    f7 = 1.0f - f18;
                    f8 = f21;
                }
                int i7 = nwb.d6;
                iwb iwbVar2 = this.o2;
                boolean z = vo2.h(nwb.w0(i7, iwbVar2)) <= 0.5d;
                if (f21 != 0.0f) {
                    RectF rectF = bm.P;
                    fo4 fo4Var6 = fo4Var;
                    rectF.set((int) ((paint9.getStrokeWidth() / 2.0f) + (measuredWidth - (bm.M(16.0f) * f8))), (int) ((paint9.getStrokeWidth() / 2.0f) + (measuredHeight - (bm.M(16.0f) * f8))), (int) (((bm.M(16.0f) * f8) + measuredWidth) - (paint9.getStrokeWidth() / 2.0f)), (int) (((bm.M(16.0f) * f8) + measuredHeight) - (paint9.getStrokeWidth() / 2.0f)));
                    nwb.q(0.0f, getY() + rectF.top, getMeasuredWidth(), bm.q.y);
                    if (f18 == 0.0f) {
                        int alpha = paint9.getAlpha();
                        paint9.setAlpha((int) (alpha * f21));
                        float f22 = f5 * 360.0f;
                        f9 = f21;
                        paint5 = paint;
                        f11 = f17;
                        iwbVar = iwbVar2;
                        f10 = measuredWidth;
                        paint6 = paint2;
                        f12 = f5;
                        fo4Var2 = fo4Var6;
                        canvas.drawArc(rectF, -90.0f, f22, false, paint9);
                        paint9.setAlpha(alpha);
                        if (kw1Var.Da.h()) {
                            int alpha2 = paint10.getAlpha();
                            paint4 = paint10;
                            if (z) {
                                paint4.setColor(-1);
                            }
                            paint4.setAlpha((int) (alpha2 * f9));
                            paint3 = paint9;
                            canvas2 = canvas;
                            canvas2.drawArc(rectF, -90.0f, f22, false, paint4);
                        } else {
                            paint3 = paint9;
                            paint4 = paint10;
                            canvas2 = canvas;
                        }
                    } else {
                        canvas2 = canvas;
                        paint3 = paint9;
                        f9 = f21;
                        paint4 = paint10;
                        paint5 = paint;
                        f10 = measuredWidth;
                        f11 = f17;
                        paint6 = paint2;
                        iwbVar = iwbVar2;
                        f12 = f5;
                        fo4Var2 = fo4Var6;
                    }
                } else {
                    canvas2 = canvas;
                    paint3 = paint9;
                    f9 = f21;
                    paint4 = paint10;
                    paint5 = paint;
                    f10 = measuredWidth;
                    f11 = f17;
                    paint6 = paint2;
                    iwbVar = iwbVar2;
                    f12 = f5;
                    fo4Var2 = fo4Var;
                }
                RectF rectF2 = bm.P;
                rectF2.set((int) (f10 - (bm.M(16.0f) * f8)), (int) (measuredHeight - (bm.M(16.0f) * f8)), (int) ((bm.M(16.0f) * f8) + f10), (int) ((bm.M(16.0f) * f8) + measuredHeight));
                int measuredWidth2 = getMeasuredWidth();
                Point point = bm.q;
                nwb.q(0.0f, getY() + rectF2.top, measuredWidth2, point.y);
                this.E3.rewind();
                Path.Direction direction = Path.Direction.CW;
                this.E3.addRoundRect(rectF2, bm.M(16.0f) * f8, bm.M(16.0f) * f8, direction);
                int alpha3 = paint5.getAlpha();
                float f23 = f9 * 0.6f * f12;
                int i8 = (int) (alpha3 * f23);
                Paint paint11 = paint5;
                paint11.setAlpha(i8);
                canvas2.drawPath(this.E3, paint11);
                paint11.setAlpha(alpha3);
                if (kw1Var.Da.h()) {
                    int alpha4 = nwb.h2.getAlpha();
                    if (z) {
                        f13 = f7;
                        nwb.h2.setColor(-1);
                    } else {
                        f13 = f7;
                    }
                    nwb.h2.setAlpha((int) (alpha4 * f23));
                    canvas2.drawPath(this.E3, nwb.h2);
                    nwb.h2.setAlpha(alpha4);
                } else {
                    f13 = f7;
                }
                int i9 = (f13 > 0.0f ? 1 : (f13 == 0.0f ? 0 : -1));
                if (i9 != 0) {
                    i6 = i9;
                    paint7 = paint6;
                    rectF2.set((int) (f10 - (bm.M(16.0f) * f13)), (int) (measuredHeight - (bm.M(16.0f) * f13)), (int) ((bm.M(16.0f) * f13) + f10), (int) ((bm.M(16.0f) * f13) + measuredHeight));
                    this.E3.rewind();
                    this.E3.addRoundRect(rectF2, bm.M(16.0f), bm.M(16.0f), direction);
                    canvas2.save();
                    canvas2.clipPath(this.E3, Region.Op.DIFFERENCE);
                } else {
                    i6 = i9;
                    paint7 = paint6;
                }
                rectF2.set((int) (f10 - (bm.M(16.0f) * f8)), (int) (measuredHeight - (bm.M(16.0f) * f8)), (int) ((bm.M(16.0f) * f8) + f10), (int) ((bm.M(16.0f) * f8) + measuredHeight));
                nwb.q(0.0f, getY() + rectF2.top, getMeasuredWidth(), point.y);
                this.E3.rewind();
                this.E3.addRoundRect(rectF2, bm.M(16.0f) * f8, bm.M(16.0f) * f8, direction);
                int alpha5 = paint11.getAlpha();
                float f24 = 0.4f * f9;
                paint11.setAlpha((int) (alpha5 * f24));
                canvas2.drawPath(this.E3, paint11);
                paint11.setAlpha(alpha5);
                if (kw1Var.Da.h()) {
                    int alpha6 = nwb.h2.getAlpha();
                    if (z) {
                        nwb.h2.setColor(-1);
                    }
                    nwb.h2.setAlpha((int) (f24 * alpha6));
                    canvas2.drawPath(this.E3, nwb.h2);
                    nwb.h2.setAlpha(alpha6);
                }
                if (i6 != 0) {
                    canvas2.restore();
                }
                float f25 = fo4Var2.a / f11;
                if (f25 != 0.0f && f25 != 1.0f) {
                    float f26 = f25 + 1.0f;
                    float strokeWidth = paint3.getStrokeWidth();
                    float f27 = (1.0f - f25) * strokeWidth;
                    if (f27 != 0.0f) {
                        rectF2.set((int) ((f10 - (bm.M(16.0f) * f26)) + f27), (int) ((measuredHeight - (bm.M(16.0f) * f26)) + f27), (int) (((bm.M(16.0f) * f26) + f10) - f27), (int) (((bm.M(16.0f) * f26) + measuredHeight) - f27));
                        nwb.q(0.0f, getY() + rectF2.top, getMeasuredWidth(), point.y);
                        int alpha7 = paint3.getAlpha();
                        paint3.setAlpha((int) (alpha7 * f9));
                        paint3.setStrokeWidth(f27);
                        canvas2.drawRoundRect(rectF2, bm.M(16.0f) * f26, bm.M(16.0f) * f26, paint3);
                        paint3.setStrokeWidth(strokeWidth);
                        paint3.setAlpha(alpha7);
                        if (kw1Var.Da.h()) {
                            int alpha8 = paint4.getAlpha();
                            if (z) {
                                paint4.setColor(-1);
                            }
                            paint4.setAlpha((int) (alpha8 * f9));
                            paint4.setStrokeWidth(f27);
                            canvas2.drawRoundRect(rectF2, bm.M(16.0f) * f26, bm.M(16.0f) * f26, paint4);
                            paint4.setStrokeWidth(strokeWidth);
                        }
                    }
                }
                int i10 = (int) (f9 * 255.0f);
                Drawable drawable = iwbVar != null ? iwbVar.getDrawable("drawableReplyIcon") : null;
                if (drawable == null) {
                    drawable = nwb.Q0("drawableReplyIcon");
                }
                drawable.setAlpha(i10);
                drawable.setBounds((int) (f10 - ((drawable.getIntrinsicWidth() / 2) * f8)), (int) (measuredHeight - ((drawable.getIntrinsicHeight() / 2) * f8)), (int) (((drawable.getIntrinsicWidth() / 2) * f8) + f10), (int) (((drawable.getIntrinsicHeight() / 2) * f8) + measuredHeight));
                drawable.draw(canvas2);
                drawable.setAlpha(dv7.d4);
                paint4.setColor(color);
                paint7.setColor(color);
                if (kw1Var.ma != 0.0f || kw1Var.isInPreviewMode() || kw1Var.ob || (i2 = kw1Var.g4) == 3 || i2 == 1) {
                    ze2Var = kw1Var.oa;
                    if (ze2Var == null) {
                        ze2Var.P = 0.0f;
                        ze2Var.O = false;
                        return;
                    }
                    return;
                }
                canvas2.save();
                if (kw1Var.ta != 0.0f) {
                    float measuredHeight2 = kw1Var.A0.getMeasuredHeight() - kw1Var.ma;
                    kw1 kw1Var2 = kw1Var.sa;
                    f3 = (measuredHeight2 + (kw1Var2 == null ? 0.0f : kw1Var2.na)) * kw1Var.ta;
                } else {
                    f3 = 0.0f;
                }
                canvas2.translate(0.0f, (getMeasuredHeight() - kw1Var.ab) - f3);
                if (kw1Var.oa == null) {
                    i5 = ((e) kw1Var).currentAccount;
                    ze2 ze2Var2 = new ze2(i5, kw1Var.fragmentView, kw1Var.l6, kw1Var.Ta, kw1Var.Ua, kw1Var.c(), kw1Var.Da);
                    kw1Var.oa = ze2Var2;
                    ze2Var2.T = kw1Var.zd.e;
                    ArrayList arrayList = kw1Var.Zb;
                    if (arrayList == null || arrayList.isEmpty()) {
                        boolean z2 = kw1Var.x4;
                        ze2 ze2Var3 = kw1Var.oa;
                        if (z2) {
                            ze2Var3.h();
                        } else {
                            ze2Var3.f();
                        }
                    } else {
                        kw1Var.oa.g((TLRPC.Chat) kw1Var.Zb.get(0));
                    }
                    ze2 ze2Var4 = kw1Var.oa;
                    ze2Var4.G.I();
                    qm qmVar = ze2Var4.l0;
                    if (qmVar != null && (hs1Var = ze2Var4.b0) != null) {
                        qmVar.b(hs1Var);
                    }
                    dv7.f(ze2Var4.f0).b(ze2Var4, i);
                }
                ze2 ze2Var5 = kw1Var.oa;
                int measuredWidth3 = getMeasuredWidth() - (kw1Var.e8() ? bm.M(71.0f) : 0);
                ImageReceiver imageReceiver = ze2Var5.G;
                TextPaint textPaint = ze2Var5.f;
                TextPaint textPaint2 = ze2Var5.h;
                boolean z3 = ze2Var5.Y;
                if (measuredWidth3 != ze2Var5.c || (z3 && (tL_forumTopic = ze2Var5.I) != null && ze2Var5.J != tL_forumTopic.id)) {
                    ze2Var5.d = bm.M(56.0f) / f2;
                    ze2Var5.c = measuredWidth3;
                    TLRPC.Chat chat = ze2Var5.H;
                    if (chat != null) {
                        M0 = chat.title;
                    } else {
                        TLRPC.TL_forumTopic tL_forumTopic2 = ze2Var5.I;
                        if (tL_forumTopic2 != null) {
                            M0 = tL_forumTopic2.title;
                        } else {
                            if (z3) {
                                i3 = 0;
                                M0 = kh6.a0(null, null, 2131743894, xi7.s1(ze2Var5.f0).M0(Long.valueOf(-ze2Var5.j0)).title);
                            } else {
                                i3 = 0;
                                M0 = kh6.M0(2131743897, null);
                            }
                            int measureText = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                            ze2Var5.y = measureText;
                            int y = k10.y(60.0f, ze2Var5.c, measureText);
                            ze2Var5.y = y;
                            ze2Var5.s = z8b.c(M0, textPaint, y, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, y, 1, true);
                            if (!ze2Var5.W) {
                                M02 = kh6.M0(2131743895, null);
                                M03 = kh6.M0(2131745993, null);
                            } else if (z3) {
                                M02 = kh6.M0(2131743893, null);
                                M03 = kh6.M0(2131745992, null);
                            } else {
                                boolean z4 = ze2Var5.X;
                                if (z4 && (i4 = ze2Var5.a) != ze2Var5.g0 && i4 != 0) {
                                    M02 = kh6.M0(2131743899, null);
                                    M03 = kh6.M0(2131745996, null);
                                } else if (z4) {
                                    M02 = kh6.M0(2131743896, null);
                                    M03 = kh6.M0(2131745994, null);
                                } else {
                                    M02 = kh6.M0(2131743898, null);
                                    M03 = kh6.M0(2131745995, null);
                                }
                            }
                            int measureText2 = (int) textPaint2.measureText(M02);
                            ze2Var5.E = measureText2;
                            ze2Var5.E = k10.y(60.0f, ze2Var5.c, measureText2);
                            int i11 = ze2Var5.E;
                            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                            ze2Var5.w = new StaticLayout(M02, textPaint2, i11, alignment, 1.0f, 0.0f, false);
                            int measureText3 = (int) textPaint2.measureText(M03);
                            ze2Var5.F = measureText3;
                            ze2Var5.F = k10.y(60.0f, ze2Var5.c, measureText3);
                            ze2Var5.x = new StaticLayout(M03, textPaint2, ze2Var5.F, alignment, 1.0f, 0.0f, false);
                            imageReceiver.i0((ze2Var5.c / f2) - (bm.M(40.0f) / f2), (bm.M(12.0f) + ze2Var5.d) - (bm.M(40.0f) / f2), bm.M(40.0f), bm.M(40.0f));
                            imageReceiver.q0((int) (bm.M(40.0f) / f2));
                            ze2Var5.d0.d(bm.M(28.0f), bm.M(100.0f));
                            if (z3) {
                                ze2Var5.J = ze2Var5.I == null ? 0L : r3.id;
                            }
                        }
                    }
                    i3 = 0;
                    int measureText4 = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                    ze2Var5.y = measureText4;
                    int y2 = k10.y(60.0f, ze2Var5.c, measureText4);
                    ze2Var5.y = y2;
                    ze2Var5.s = z8b.c(M0, textPaint, y2, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, y2, 1, true);
                    if (!ze2Var5.W) {
                    }
                    int measureText22 = (int) textPaint2.measureText(M02);
                    ze2Var5.E = measureText22;
                    ze2Var5.E = k10.y(60.0f, ze2Var5.c, measureText22);
                    int i112 = ze2Var5.E;
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                    ze2Var5.w = new StaticLayout(M02, textPaint2, i112, alignment2, 1.0f, 0.0f, false);
                    int measureText32 = (int) textPaint2.measureText(M03);
                    ze2Var5.F = measureText32;
                    ze2Var5.F = k10.y(60.0f, ze2Var5.c, measureText32);
                    ze2Var5.x = new StaticLayout(M03, textPaint2, ze2Var5.F, alignment2, 1.0f, 0.0f, false);
                    imageReceiver.i0((ze2Var5.c / f2) - (bm.M(40.0f) / f2), (bm.M(12.0f) + ze2Var5.d) - (bm.M(40.0f) / f2), bm.M(40.0f), bm.M(40.0f));
                    imageReceiver.q0((int) (bm.M(40.0f) / f2));
                    ze2Var5.d0.d(bm.M(28.0f), bm.M(100.0f));
                    if (z3) {
                    }
                }
                float min = Math.min(1.0f, kw1Var.ma / bm.M(110.0f));
                canvas2.translate(kw1Var.e8() ? bm.X1(kw1Var.m7(), bm.M(32.0f), bm.M(71.0f)) : 0.0f, -(kw1Var.t7(t9c.c) + kw1Var.U.getInputBubbleHeight() + kw1Var.w.d() + bm.M(10.0f)));
                kw1Var.oa.a(canvas2, kw1Var.A0, min, 1.0f - kw1Var.ta);
                canvas2.restore();
                if (kw1Var.sa != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, r2.A0.getMeasuredWidth(), kw1Var.sa.A0.getMeasuredHeight(), (int) (kw1Var.ta * f), 31);
                    canvas2.translate(0.0f, (getMeasuredHeight() - kw1Var.ma) - f3);
                    kw1Var.sa.A0.draw(canvas2);
                    canvas2.restore();
                    return;
                }
                return;
            }
        }
        canvas2 = canvas;
        f = 255.0f;
        f2 = 2.0f;
        i = 2;
        if (kw1Var.ma != 0.0f) {
        }
        ze2Var = kw1Var.oa;
        if (ze2Var == null) {
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (this.H3.h == null) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            AccessibilityNodeInfo.CollectionInfo collectionInfo = accessibilityNodeInfo.getCollectionInfo();
            if (collectionInfo != null) {
                accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(collectionInfo.getRowCount(), 1, false));
            }
        }
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        q99 q99Var;
        a aVar;
        kw1 kw1Var = this.H3;
        zu1 zu1Var = kw1Var.w9;
        zu1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            bm.r(zu1Var.f0);
            zu1Var.z = false;
        }
        if (!this.W1 && ((q99Var = kw1Var.wa) == null || !q99Var.a())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) kw1Var).actionBar;
            if (aVar.C() || kw1Var.b8()) {
                return onInterceptTouchEvent;
            }
            J1(motionEvent);
            if (onInterceptTouchEvent || kw1Var.A9) {
                return true;
            }
        }
        return false;
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        hs1 hs1Var;
        tu1 tu1Var;
        View view;
        pa7 messageObject;
        kw1 kw1Var = this.H3;
        if (kw1Var.Cb && kw1Var.Bb && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            kw1Var.ca = true;
            kw1Var.Sc();
        }
        if (kw1Var.Cb && kw1Var.Bb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && kw1Var.D0 != null) {
            kw1Var.Cb = false;
            kw1Var.C0.G = false;
            pa7 pa7Var = (pa7) kw1Var.G6[0].get(kw1Var.Db);
            int indexOf = pa7Var != null ? kw1Var.M6.indexOf(pa7Var) : -1;
            if (indexOf >= 0) {
                int i5 = kw1Var.D0.K + indexOf;
                int M = bm.M(kw1Var.Gb ? 47.0f : 102.0f);
                int measuredHeight = ((getMeasuredHeight() - getPaddingBottom()) - ((int) kw1Var.R9)) - M;
                int V6 = kw1Var.V6(pa7Var, false);
                ks1 ks1Var = kw1Var.C0;
                if (V6 <= measuredHeight) {
                    ks1Var.h1(i5, 0, true);
                } else {
                    ks1Var.h1(i5, Math.max(bm.M(50.0f) + kw1Var.g7(pa7Var), M), false);
                }
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (kw1Var.Db != 0 && (hs1Var = kw1Var.A0) != null && (tu1Var = kw1Var.D0) != null && !tu1Var.O && !hs1Var.W1) {
            int childCount = hs1Var.getChildCount();
            int i6 = 0;
            while (true) {
                if (i6 >= childCount) {
                    view = null;
                    break;
                }
                view = kw1Var.A0.getChildAt(i6);
                if ((view instanceof vd2) && (messageObject = ((vd2) view).getMessageObject()) != null && messageObject.f1() == kw1Var.Db && pa7.B0(messageObject.k) == kw1Var.l6) {
                    break;
                } else {
                    i6++;
                }
            }
            int i7 = kw1Var.Eb;
            if (view == null) {
                if (i7 != Integer.MIN_VALUE) {
                    kw1Var.Ya();
                }
            } else if (i7 != Integer.MIN_VALUE) {
                int top = view.getTop() - i7;
                if (top != 0) {
                    kw1Var.A0.scrollBy(0, top);
                }
            } else if (kw1Var.A0.getPaddingTop() > 0 && !kw1Var.Cb) {
                kw1Var.Eb = view.getTop();
            }
        }
        int i8 = this.h3;
        int i9 = i3 - i;
        if (i8 != i9) {
            if (i8 != 0) {
                kw1Var.G7(false);
            }
            this.h3 = i9;
        }
        int measuredHeight2 = getMeasuredHeight();
        if (this.G3 != measuredHeight2) {
            this.F3 = true;
            js1 js1Var = kw1Var.B0;
            if (js1Var != null) {
                js1Var.g();
            }
            kw1Var.q9.d();
            this.F3 = false;
            this.G3 = measuredHeight2;
        }
        kw1Var.j6 = false;
        zu1 zu1Var = kw1Var.w9;
        if (zu1Var != null && zu1Var.w()) {
            kw1Var.w9.v();
        }
        kw1Var.O7();
        kw1Var.g8();
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        ze2 ze2Var;
        kw1 kw1Var = this.H3;
        nn0 nn0Var = kw1Var.zd;
        zu1 zu1Var = kw1Var.w9;
        zu1Var.getClass();
        final byte b = 3;
        final byte b2 = 0;
        final byte b3 = 1;
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            bm.r(zu1Var.f0);
            zu1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            kw1Var.Ra = true;
        }
        if (kw1Var.ma != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, kw1Var.ma / bm.M(110.0f));
            final byte b4 = 2;
            if (motionEvent.getAction() != 1 || min != 1.0f || (ze2Var = kw1Var.oa) == null || ze2Var.S) {
                ze2 ze2Var2 = kw1Var.oa;
                if (ze2Var2 != null && ze2Var2.S) {
                    long currentTimeMillis = System.currentTimeMillis();
                    ze2 ze2Var3 = kw1Var.oa;
                    if (currentTimeMillis - ze2Var3.V < 500 && ze2Var3.N) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        kw1Var.pa = animatorSet;
                        if (kw1Var.oa != null) {
                            nn0Var.a(false, true);
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(kw1Var.ma, bm.M(111.0f));
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: fs1
                            public final /* synthetic */ hs1 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b3;
                                hs1 hs1Var = this.b;
                                switch (b5) {
                                    case 0:
                                        kw1 kw1Var2 = hs1Var.H3;
                                        kw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        kw1Var2.A0.invalidate();
                                        break;
                                    case 1:
                                        kw1 kw1Var3 = hs1Var.H3;
                                        kw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        kw1Var3.A0.invalidate();
                                        break;
                                    case 2:
                                        kw1 kw1Var4 = hs1Var.H3;
                                        kw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        kw1Var4.A0.invalidate();
                                        break;
                                    default:
                                        kw1 kw1Var5 = hs1Var.H3;
                                        kw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        kw1Var5.A0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat.setDuration(400L);
                        ofFloat.setInterpolator(t63.f);
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(bm.M(111.0f), 0.0f);
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: fs1
                            public final /* synthetic */ hs1 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b4;
                                hs1 hs1Var = this.b;
                                switch (b5) {
                                    case 0:
                                        kw1 kw1Var2 = hs1Var.H3;
                                        kw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        kw1Var2.A0.invalidate();
                                        break;
                                    case 1:
                                        kw1 kw1Var3 = hs1Var.H3;
                                        kw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        kw1Var3.A0.invalidate();
                                        break;
                                    case 2:
                                        kw1 kw1Var4 = hs1Var.H3;
                                        kw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        kw1Var4.A0.invalidate();
                                        break;
                                    default:
                                        kw1 kw1Var5 = hs1Var.H3;
                                        kw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        kw1Var5.A0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat2.setStartDelay(600L);
                        ofFloat2.setDuration(250L);
                        ofFloat2.setInterpolator(zc2.V);
                        animatorSet.playSequentially(ofFloat, ofFloat2);
                        animatorSet.start();
                    }
                }
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(kw1Var.ma, 0.0f);
                kw1Var.pa = ofFloat3;
                if (kw1Var.oa != null) {
                    nn0Var.a(false, true);
                }
                ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: fs1
                    public final /* synthetic */ hs1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b;
                        hs1 hs1Var = this.b;
                        switch (b5) {
                            case 0:
                                kw1 kw1Var2 = hs1Var.H3;
                                kw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                kw1Var2.A0.invalidate();
                                break;
                            case 1:
                                kw1 kw1Var3 = hs1Var.H3;
                                kw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                kw1Var3.A0.invalidate();
                                break;
                            case 2:
                                kw1 kw1Var4 = hs1Var.H3;
                                kw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                kw1Var4.A0.invalidate();
                                break;
                            default:
                                kw1 kw1Var5 = hs1Var.H3;
                                kw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                kw1Var5.A0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat3.setDuration(250L);
                ofFloat3.setInterpolator(zc2.V);
                ofFloat3.start();
            } else if (ze2Var.L != 1.0f) {
                float f = kw1Var.ma;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, bm.M(8.0f) + f);
                kw1Var.pa = ofFloat4;
                ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: fs1
                    public final /* synthetic */ hs1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        hs1 hs1Var = this.b;
                        switch (b5) {
                            case 0:
                                kw1 kw1Var2 = hs1Var.H3;
                                kw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                kw1Var2.A0.invalidate();
                                break;
                            case 1:
                                kw1 kw1Var3 = hs1Var.H3;
                                kw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                kw1Var3.A0.invalidate();
                                break;
                            case 2:
                                kw1 kw1Var4 = hs1Var.H3;
                                kw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                kw1Var4.A0.invalidate();
                                break;
                            default:
                                kw1 kw1Var5 = hs1Var.H3;
                                kw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                kw1Var5.A0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat4.setDuration(200L);
                t63 t63Var = t63.f;
                ofFloat4.setInterpolator(t63Var);
                ofFloat4.start();
                final ze2 ze2Var4 = kw1Var.oa;
                wj1 wj1Var = new wj1(this, (byte) 8);
                AnimatorSet animatorSet2 = ze2Var4.K;
                if (animatorSet2 != null) {
                    animatorSet2.removeAllListeners();
                    ze2Var4.K.cancel();
                }
                ze2Var4.Z = wj1Var;
                ze2Var4.K = new AnimatorSet();
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(ze2Var4.L, 1.0f);
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: xe2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        ze2 ze2Var5 = ze2Var4;
                        ze2Var5.getClass();
                        switch (b5) {
                            case 0:
                                ze2Var5.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ze2Var5.U.invalidate();
                                hs1 hs1Var = ze2Var5.b0;
                                if (hs1Var != null) {
                                    hs1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                ze2Var5.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                hs1 hs1Var2 = ze2Var5.b0;
                                if (hs1Var2 != null) {
                                    hs1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(ze2Var4.M, 0.0f);
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: xe2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b3;
                        ze2 ze2Var5 = ze2Var4;
                        ze2Var5.getClass();
                        switch (b5) {
                            case 0:
                                ze2Var5.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ze2Var5.U.invalidate();
                                hs1 hs1Var = ze2Var5.b0;
                                if (hs1Var != null) {
                                    hs1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                ze2Var5.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                hs1 hs1Var2 = ze2Var5.b0;
                                if (hs1Var2 != null) {
                                    hs1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ze2Var4.K.addListener(new l91((Object) ze2Var4, (byte) 24));
                ze2Var4.K.playTogether(ofFloat5, ofFloat6);
                ze2Var4.K.setDuration(120L);
                ze2Var4.K.setInterpolator(t63Var);
                ze2Var4.K.start();
            } else {
                kw1Var.G4();
            }
        }
        if (!this.W1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) kw1Var).actionBar;
            if (aVar.C() || kw1Var.b8()) {
                return onTouchEvent;
            }
            J1(motionEvent);
            if (kw1Var.E9 || kw1Var.A9 || onTouchEvent) {
                return true;
            }
        }
        return false;
    }

    @Override // hf9
    public final void r1(View view, float f, float f2, boolean z) {
        ka7 currentMessagesGroup;
        super.r1(view, f, f2, z);
        if (view instanceof vd2) {
            vd2 vd2Var = (vd2) view;
            pa7 messageObject = vd2Var.getMessageObject();
            if (messageObject.J3() || messageObject.V2() || (currentMessagesGroup = vd2Var.getCurrentMessagesGroup()) == null) {
                return;
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (childAt != view && (childAt instanceof vd2)) {
                    vd2 vd2Var2 = (vd2) childAt;
                    if (vd2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                        vd2Var2.setPressed(z);
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.H3.i9 != null) {
            return false;
        }
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        iu9 d4;
        dad dadVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.H3.x9;
        if (view != null) {
            if ((view instanceof vd2) && (d4 = ((vd2) view).d4()) != null && (dadVar = d4.g0) != null && d4.h0 && dadVar.w && !dadVar.E) {
                if (!dadVar.x) {
                    return;
                }
                if (!dadVar.y && (dadVar.L & 3) != 1) {
                    return;
                }
            }
            J1(null);
        }
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.F3) {
            return;
        }
        tw1 tw1Var = this.H3.Oc;
        if (tw1Var.b != 0) {
            int childCount = tw1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                tw1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView
    public final void setItemAnimator(rf9 rf9Var) {
        if (this.W1) {
            return;
        }
        super.setItemAnimator(rf9Var);
    }

    @Override // hf9, android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            kw1 kw1Var = this.H3;
            kw1Var.N7();
            kw1Var.P7();
        }
    }
}
