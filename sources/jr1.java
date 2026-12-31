// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jr1 extends wt1 {
    public final ata A3;
    public final dn4 B3;
    public final ata C3;
    public final dn4 D3;
    public final ata E3;
    public boolean F3;
    private Path G3;
    public boolean H3;
    public int I3;
    public final /* synthetic */ wu1 J3;
    public final qca j3;
    public int k3;
    public final ArrayList l3;
    public final ArrayList m3;
    public final ArrayList n3;
    public final ArrayList o3;
    public final ArrayList p3;
    public int q3;
    public int r3;
    public int s3;
    public long t3;
    public float u3;
    public float v3;
    public boolean w3;
    public final float x3;
    public final Paint y3;
    public final dn4 z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jr1(wu1 wu1Var, Context context, uu1 uu1Var) {
        super(wu1Var, context, uu1Var);
        this.J3 = wu1Var;
        this.j3 = new qca(wu1Var.Na);
        this.l3 = new ArrayList();
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new ArrayList();
        this.p3 = new ArrayList(10);
        this.x3 = 2000.0f;
        final byte b = 1;
        Paint paint = new Paint(1);
        this.y3 = paint;
        dn4 dn4Var = new dn4(0.0f);
        this.z3 = dn4Var;
        ata ataVar = new ata(dn4Var);
        ataVar.h = 0.0f;
        ataVar.g = 2000.0f;
        ataVar.m = vp1.k(0.0f, 1500.0f, 1.0f);
        final byte b2 = 0;
        ataVar.b(new qu3(this) { // from class: hr1
            public final /* synthetic */ jr1 b;

            {
                this.b = this;
            }

            @Override // qu3
            public final void a(ata ataVar2, float f, float f2) {
                byte b3 = b2;
                jr1 jr1Var = this.b;
                switch (b3) {
                    case 0:
                        jr1Var.invalidate();
                        break;
                    case 1:
                        jr1Var.invalidate();
                        break;
                    default:
                        jr1Var.invalidate();
                        break;
                }
            }
        });
        this.A3 = ataVar;
        dn4 dn4Var2 = new dn4(0.0f);
        this.B3 = dn4Var2;
        ata ataVar2 = new ata(dn4Var2);
        ataVar2.h = 0.0f;
        ataVar2.m = vp1.k(0.0f, 400.0f, 0.5f);
        ataVar2.b(new qu3(this) { // from class: hr1
            public final /* synthetic */ jr1 b;

            {
                this.b = this;
            }

            @Override // qu3
            public final void a(ata ataVar22, float f, float f2) {
                byte b3 = b;
                jr1 jr1Var = this.b;
                switch (b3) {
                    case 0:
                        jr1Var.invalidate();
                        break;
                    case 1:
                        jr1Var.invalidate();
                        break;
                    default:
                        jr1Var.invalidate();
                        break;
                }
            }
        });
        this.C3 = ataVar2;
        dn4 dn4Var3 = new dn4(0.0f);
        this.D3 = dn4Var3;
        ata ataVar3 = new ata(dn4Var3);
        ataVar3.h = 0.0f;
        ataVar3.m = vp1.k(0.0f, 200.0f, 1.0f);
        final byte b3 = 2;
        ataVar3.b(new qu3(this) { // from class: hr1
            public final /* synthetic */ jr1 b;

            {
                this.b = this;
            }

            @Override // qu3
            public final void a(ata ataVar22, float f, float f2) {
                byte b32 = b3;
                jr1 jr1Var = this.b;
                switch (b32) {
                    case 0:
                        jr1Var.invalidate();
                        break;
                    case 1:
                        jr1Var.invalidate();
                        break;
                    default:
                        jr1Var.invalidate();
                        break;
                }
            }
        });
        this.E3 = ataVar3;
        this.G3 = new Path();
        this.I3 = 0;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(pm.M(2.0f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x03f6, code lost:
    
        if (r2.d.size() != 1) goto L167;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I1(Canvas canvas, RectF rectF) {
        int i;
        wu1 wu1Var;
        float f;
        int i2;
        int i3;
        int i4;
        u77 u77Var;
        int i5;
        boolean z;
        int i6;
        u77 currentMessagesGroup;
        boolean z2;
        u77 u77Var2;
        float f2;
        int i7;
        u77 u77Var3;
        jr1 jr1Var = this;
        Canvas canvas2 = canvas;
        int childCount = jr1Var.getChildCount();
        u77 u77Var4 = null;
        int i8 = 0;
        while (true) {
            i = 8;
            wu1Var = jr1Var.J3;
            if (i8 >= childCount) {
                f = 2.0f;
                i2 = 2;
                break;
            }
            f = 2.0f;
            View childAt = jr1Var.getChildAt(i8);
            i2 = 2;
            if (childAt.getVisibility() != 4 && childAt.getVisibility() != 8 && !wu1Var.ib(childAt, rectF)) {
                if (childAt instanceof oc2) {
                    canvas2.save();
                    canvas2.translate(childAt.getX(), childAt.getY());
                    ((oc2) childAt).a(canvas2);
                    canvas2.restore();
                } else if (wu1Var.H0.n && (childAt instanceof sr0)) {
                    float measuredHeight = ((((jr1Var.getMeasuredHeight() - wu1Var.Y9) - wu1Var.kb) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + wu1Var.Y9;
                    if (!((sr0) childAt).M && !wu1Var.E0.Z1) {
                        if (childAt.getTop() > measuredHeight) {
                            childAt.setTranslationY(measuredHeight - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else if (childAt instanceof gif) {
                    float measuredHeight2 = ((((jr1Var.getMeasuredHeight() - wu1Var.Y9) - wu1Var.kb) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + wu1Var.Y9;
                    if (!((gif) childAt).T && !wu1Var.E0.Z1) {
                        if (childAt.getTop() > measuredHeight2) {
                            childAt.setTranslationY(measuredHeight2 - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else if (childAt instanceof hc2) {
                    hc2 hc2Var = (hc2) childAt;
                    u77 currentMessagesGroup2 = hc2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 == null || currentMessagesGroup2 != u77Var4) {
                        r77 currentPosition = hc2Var.getCurrentPosition();
                        v67 backgroundDrawable = hc2Var.getBackgroundDrawable();
                        z2 = true;
                        if ((backgroundDrawable.f || hc2Var.N2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                            boolean z3 = hc2Var.D6;
                            wue wueVar = jr1Var.r2;
                            qca qcaVar = jr1Var.j3;
                            if (z3 || hc2Var.E6) {
                                u77Var2 = currentMessagesGroup2;
                                if (currentPosition == null) {
                                    Paint c = wueVar != null ? wueVar.c("paintChatMessageBackgroundSelected") : null;
                                    if (c == null) {
                                        c = ave.W0("paintChatMessageBackgroundSelected");
                                    }
                                    uu1 uu1Var = wu1Var.Na;
                                    boolean z4 = ((uu1Var != null && uu1Var.j) || c == null || oia.B0) ? false : true;
                                    if (z4) {
                                        f2 = 0.0f;
                                        qcaVar.c(jr1Var.getMeasuredWidth(), wu1Var.q1.getBackgroundSizeY(), 0.0f, wu1Var.u7(hc2Var.getTranslationY()));
                                    } else {
                                        c = ave.Y1;
                                        c.setColor(oia.B0 ? ave.q1(0.83f, ave.u0(ave.sd, uu1Var)) : ave.u0(ave.sd, wueVar));
                                        f2 = 0.0f;
                                    }
                                    Paint paint = c;
                                    canvas2.save();
                                    canvas2.translate(f2, hc2Var.getTranslationY());
                                    if (z4) {
                                        RectF rectF2 = pm.P;
                                        rectF2.set(f2, hc2Var.getTop(), jr1Var.getMeasuredWidth(), hc2Var.getBottom());
                                        canvas2.drawRect(rectF2, qcaVar.b(hc2Var.getAlpha() * hc2Var.getHighlightAlpha(), 3));
                                    } else {
                                        int alpha = paint.getAlpha();
                                        paint.setAlpha((int) (hc2Var.getAlpha() * hc2Var.getHighlightAlpha() * alpha));
                                        canvas2.drawRect(0.0f, hc2Var.getTop() - hc2Var.getCompactMessageSpacing(), jr1Var.getMeasuredWidth(), hc2Var.getBottom(), paint);
                                        paint.setAlpha(alpha);
                                    }
                                    canvas2.restore();
                                }
                            } else {
                                int y = (int) hc2Var.getY();
                                canvas2.save();
                                if (currentPosition == null) {
                                    y -= hc2Var.getCompactMessageSpacing();
                                    i7 = hc2Var.getCompactMessageSpacing() + hc2Var.getMeasuredHeight();
                                    u77Var2 = currentMessagesGroup2;
                                } else {
                                    int measuredHeight3 = hc2Var.getMeasuredHeight() + y;
                                    long j = 0;
                                    float f3 = 0.0f;
                                    float f4 = 0.0f;
                                    int i9 = 0;
                                    while (i9 < childCount) {
                                        View childAt2 = jr1Var.getChildAt(i9);
                                        int i10 = i9;
                                        if (childAt2 instanceof hc2) {
                                            hc2 hc2Var2 = (hc2) childAt2;
                                            if (hc2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                                v67 backgroundDrawable2 = hc2Var2.getBackgroundDrawable();
                                                u77Var3 = currentMessagesGroup2;
                                                int min = Math.min(y, (int) hc2Var2.getY());
                                                int max = Math.max(measuredHeight3, hc2Var2.getMeasuredHeight() + ((int) hc2Var2.getY()));
                                                y = min;
                                                long j2 = backgroundDrawable2.l;
                                                if (j2 > j) {
                                                    float x = hc2Var2.getX() + backgroundDrawable2.h;
                                                    f4 = hc2Var2.getY() + backgroundDrawable2.i;
                                                    f3 = x;
                                                    j = j2;
                                                }
                                                measuredHeight3 = max;
                                                i9 = i10 + 1;
                                                currentMessagesGroup2 = u77Var3;
                                            }
                                        }
                                        u77Var3 = currentMessagesGroup2;
                                        i9 = i10 + 1;
                                        currentMessagesGroup2 = u77Var3;
                                    }
                                    u77Var2 = currentMessagesGroup2;
                                    backgroundDrawable.j = f3;
                                    backgroundDrawable.k = f4 - y;
                                    i7 = measuredHeight3 - y;
                                }
                                int i11 = y + i7;
                                canvas2.clipRect(0, y, jr1Var.getMeasuredWidth(), i11);
                                Paint c2 = wueVar != null ? wueVar.c("paintChatMessageBackgroundSelected") : null;
                                if (c2 == null) {
                                    c2 = ave.W0("paintChatMessageBackgroundSelected");
                                }
                                uu1 uu1Var2 = wu1Var.Na;
                                if (uu1Var2 == null || uu1Var2.j || c2 == null || oia.B0) {
                                    backgroundDrawable.b = null;
                                    backgroundDrawable.a.setColor(oia.B0 ? ave.q1(0.83f, ave.u0(ave.sd, uu1Var2)) : ave.u0(ave.sd, wueVar));
                                } else {
                                    qcaVar.c(jr1Var.getMeasuredWidth(), wu1Var.q1.getBackgroundSizeY(), 0.0f, wu1Var.u7(0.0f));
                                    backgroundDrawable.b = qcaVar.b(1.0f, 3);
                                }
                                backgroundDrawable.setBounds(0, y, jr1Var.getMeasuredWidth(), i11);
                                backgroundDrawable.draw(canvas2);
                                canvas2.restore();
                            }
                        } else {
                            u77Var2 = currentMessagesGroup2;
                        }
                        u77Var4 = u77Var2;
                    } else {
                        u77Var2 = currentMessagesGroup2;
                        z2 = true;
                    }
                    if (wu1Var.i9 != hc2Var && u77Var2 == null && hc2Var.M0()) {
                        canvas2.save();
                        canvas2.translate(hc2Var.getX(), hc2Var.getY() + hc2Var.getPaddingTop());
                        if (hc2Var.getScaleX() != 1.0f) {
                            canvas2.scale(hc2Var.getScaleX(), hc2Var.getScaleY(), hc2Var.getPivotX(), hc2Var.getHeight() >> 1);
                        }
                        hc2Var.N0(canvas2, z2, false);
                        canvas2.restore();
                    }
                } else if (childAt instanceof wl1) {
                    wl1 wl1Var = (wl1) childAt;
                    if (wl1Var.U()) {
                        canvas2.save();
                        canvas2.translate(wl1Var.getX(), wl1Var.getY() + wl1Var.getPaddingTop());
                        canvas2.scale(wl1Var.getScaleX(), wl1Var.getScaleY(), wl1Var.getMeasuredWidth() / 2.0f, wl1Var.getMeasuredHeight() / 2.0f);
                        canvas2.translate(wu1Var.x7() / 2.0f, 0.0f);
                        wl1Var.B(canvas2, true);
                        wl1Var.H(canvas2, true);
                        canvas2.restore();
                    }
                }
            }
            i8++;
        }
        View view = wu1Var.i9;
        u77 currentMessagesGroup3 = view instanceof hc2 ? ((hc2) view).getCurrentMessagesGroup() : null;
        int i12 = 0;
        while (i12 < 3) {
            ArrayList arrayList = jr1Var.p3;
            arrayList.clear();
            if (i12 != i2 || wu1Var.E0.Z1) {
                int i13 = 0;
                while (i13 < childCount) {
                    View childAt3 = wu1Var.E0.getChildAt(i13);
                    if (childAt3 instanceof hc2) {
                        hc2 hc2Var3 = (hc2) childAt3;
                        if (childAt3.getY() <= wu1Var.E0.getHeight() && childAt3.getY() + childAt3.getHeight() >= 0.0f && hc2Var3.getVisibility() != i && (currentMessagesGroup = hc2Var3.getCurrentMessagesGroup()) != null) {
                            t77 t77Var = currentMessagesGroup.m;
                            int i14 = i12 == 0 ? 1 : 1;
                            if ((i12 != i14 || t77Var.i) && ((i12 != 0 || !hc2Var3.getMessageObject().Z) && (i12 != 1 || hc2Var3.getMessageObject().Z))) {
                                boolean z5 = hc2Var3.lb;
                                if (i12 != 2 ? !z5 : z5) {
                                    if (!arrayList.contains(currentMessagesGroup)) {
                                        t77Var.a = 0;
                                        t77Var.b = 0;
                                        t77Var.c = 0;
                                        t77Var.d = 0;
                                        t77Var.l = false;
                                        t77Var.k = false;
                                        t77Var.m = hc2Var3;
                                        arrayList.add(currentMessagesGroup);
                                    }
                                    t77Var.k = hc2Var3.Y2();
                                    t77Var.l = hc2Var3.X2();
                                    int backgroundDrawableLeft = hc2Var3.getBackgroundDrawableLeft() + hc2Var3.getLeft();
                                    int backgroundDrawableRight = hc2Var3.getBackgroundDrawableRight() + hc2Var3.getLeft();
                                    int backgroundDrawableTop = hc2Var3.getBackgroundDrawableTop() + hc2Var3.getPaddingTop() + hc2Var3.getTop();
                                    int backgroundDrawableBottom = hc2Var3.getBackgroundDrawableBottom() + hc2Var3.getPaddingTop() + hc2Var3.getTop();
                                    i6 = i;
                                    if ((hc2Var3.getCurrentPosition().l & 4) == 0) {
                                        backgroundDrawableTop -= pm.M(10.0f);
                                    }
                                    int i15 = backgroundDrawableTop;
                                    if ((hc2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = pm.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    int i16 = backgroundDrawableBottom;
                                    if (hc2Var3.lb) {
                                        t77Var.m = hc2Var3;
                                    }
                                    int i17 = t77Var.b;
                                    if (i17 == 0 || i15 < i17) {
                                        t77Var.b = i15;
                                    }
                                    int i18 = t77Var.d;
                                    if (i18 == 0 || i16 > i18) {
                                        t77Var.d = i16;
                                    }
                                    int i19 = t77Var.a;
                                    if (i19 == 0 || backgroundDrawableLeft < i19) {
                                        t77Var.a = backgroundDrawableLeft;
                                    }
                                    int i20 = t77Var.c;
                                    if (i20 == 0 || backgroundDrawableRight > i20) {
                                        t77Var.c = backgroundDrawableRight;
                                    }
                                    i13++;
                                    i = i6;
                                }
                            }
                        }
                    }
                    i6 = i;
                    i13++;
                    i = i6;
                }
                i3 = i;
                int i21 = 0;
                while (i21 < arrayList.size()) {
                    u77 u77Var5 = (u77) arrayList.get(i21);
                    t77 t77Var2 = u77Var5.m;
                    ArrayList arrayList2 = u77Var5.d;
                    float a2 = t77Var2.m.a2(true);
                    float f5 = t77Var2.a + a2 + t77Var2.e;
                    float f6 = t77Var2.b + t77Var2.f;
                    float f7 = t77Var2.g + t77Var2.c + a2;
                    float f8 = t77Var2.d + t77Var2.h;
                    if (!t77Var2.j) {
                        f6 += t77Var2.m.getTranslationY();
                        f8 += t77Var2.m.getTranslationY();
                    }
                    float f9 = f6;
                    if (f8 > pm.M(20.0f) + wu1Var.E0.getMeasuredHeight()) {
                        f8 = pm.M(20.0f) + wu1Var.E0.getMeasuredHeight();
                    }
                    boolean z6 = (t77Var2.m.getScaleX() == 1.0f && t77Var2.m.getScaleY() == 1.0f) ? false : true;
                    if (z6) {
                        canvas2.save();
                        i4 = i21;
                        u77Var = u77Var5;
                        float f10 = f;
                        i5 = i12;
                        canvas2.scale(t77Var2.m.getScaleX(), t77Var2.m.getScaleY(), vp1.x(f7, f5, f10, f5), vp1.x(f8, f9, f10, f9));
                    } else {
                        i4 = i21;
                        u77Var = u77Var5;
                        i5 = i12;
                    }
                    int size = arrayList2.size();
                    int i22 = 0;
                    while (true) {
                        if (i22 >= size) {
                            z = true;
                            break;
                        }
                        z77 z77Var = (z77) arrayList2.get(i22);
                        int i23 = i22;
                        if (wu1Var.t6[z77.E0(z77Var.k) == wu1Var.q6 ? (char) 0 : (char) 1].indexOfKey(z77Var.j1()) < 0) {
                            z = false;
                            break;
                        }
                        i22 = i23 + 1;
                    }
                    float f11 = f8;
                    wu1 wu1Var2 = wu1Var;
                    u77 u77Var6 = u77Var;
                    t77Var2.m.L0(canvas, (int) f5, (int) f9, (int) f7, (int) f8, t77Var2.k, t77Var2.l, z, 0);
                    if (u77Var6 != currentMessagesGroup3) {
                        t77Var2.m = null;
                    }
                    t77Var2.o = u77Var6.c;
                    if (z6) {
                        canvas.restore();
                        for (int i24 = 0; i24 < childCount; i24++) {
                            View childAt4 = wu1Var2.E0.getChildAt(i24);
                            if (childAt4 instanceof hc2) {
                                hc2 hc2Var4 = (hc2) childAt4;
                                if (hc2Var4.getCurrentMessagesGroup() == u77Var6) {
                                    int left = hc2Var4.getLeft();
                                    int top = hc2Var4.getTop();
                                    childAt4.setPivotX(((f7 - f5) / 2.0f) + (f5 - left));
                                    childAt4.setPivotY(((f11 - f9) / 2.0f) + (f9 - top));
                                }
                            }
                        }
                    }
                    canvas2 = canvas;
                    i21 = i4 + 1;
                    wu1Var = wu1Var2;
                    i12 = i5;
                    f = 2.0f;
                }
            } else {
                i3 = i;
            }
            i12++;
            jr1Var = this;
            canvas2 = canvas;
            wu1Var = wu1Var;
            f = f;
            i2 = 2;
            i = i3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x018b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J1(Canvas canvas, RectF rectF) {
        float f;
        float f2;
        ArrayList arrayList;
        float f3;
        ArrayList arrayList2 = this.l3;
        int size = arrayList2.size();
        wu1 wu1Var = this.J3;
        boolean z = 1;
        boolean z2 = false;
        if (size > 0) {
            for (int i = 0; i < size; i++) {
                hc2 hc2Var = (hc2) arrayList2.get(i);
                if (!wu1Var.ib(hc2Var, rectF)) {
                    canvas.save();
                    canvas.translate(hc2Var.a2(false) + hc2Var.getLeft(), hc2Var.getY() + hc2Var.getPaddingTop());
                    hc2Var.D1(hc2Var.a() ? hc2Var.getAlpha() : 1.0f, canvas, true);
                    canvas.restore();
                }
            }
            arrayList2.clear();
        }
        ArrayList arrayList3 = this.m3;
        int size2 = arrayList3.size();
        if (size2 > 0) {
            for (int i2 = 0; i2 < size2; i2++) {
                hc2 hc2Var2 = (hc2) arrayList3.get(i2);
                if (!wu1Var.ib(hc2Var2, rectF)) {
                    float a2 = hc2Var2.a2(false) + hc2Var2.getLeft();
                    float y = hc2Var2.getY() + hc2Var2.getPaddingTop();
                    float alpha = hc2Var2.a() ? hc2Var2.getAlpha() : 1.0f;
                    canvas.save();
                    canvas.translate(a2, y);
                    hc2Var2.setInvalidatesParent(true);
                    hc2Var2.j1(canvas, alpha);
                    hc2Var2.setInvalidatesParent(false);
                    canvas.restore();
                }
            }
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.n3;
        int size3 = arrayList4.size();
        if (size3 > 0) {
            int i3 = 0;
            while (i3 < size3) {
                hc2 hc2Var3 = (hc2) arrayList4.get(i3);
                if (wu1Var.ib(hc2Var3, rectF)) {
                    arrayList = arrayList4;
                } else {
                    boolean z3 = (hc2Var3.getCurrentPosition() == null || (hc2Var3.getCurrentPosition().l & z) != 0) ? z2 : z;
                    float alpha2 = hc2Var3.a() ? hc2Var3.getAlpha() : 1.0f;
                    float a22 = hc2Var3.a2(z2) + hc2Var3.getLeft();
                    float y2 = hc2Var3.getY() + hc2Var3.getPaddingTop();
                    canvas.save();
                    u77 currentMessagesGroup = hc2Var3.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        t77 t77Var = currentMessagesGroup.m;
                        if (t77Var.j) {
                            float a23 = hc2Var3.a2(z);
                            float f4 = t77Var.a + a23 + t77Var.e;
                            arrayList = arrayList4;
                            float f5 = t77Var.b + t77Var.f;
                            float f6 = t77Var.c + a23 + t77Var.g;
                            float f7 = t77Var.d + t77Var.h;
                            if (wu1.c8(hc2Var3)) {
                                f3 = pm.M(8.0f) + getMeasuredWidth();
                                f4 = 0.0f;
                            } else {
                                f3 = f6;
                            }
                            if (!t77Var.j) {
                                f5 += hc2Var3.getTranslationY();
                                f7 += hc2Var3.getTranslationY();
                            }
                            if (hc2Var3.E2()) {
                                canvas.clipRect(0.0f, f5 + pm.M(8.0f), getMeasuredWidth(), f7 - pm.M(8.0f));
                            } else {
                                canvas.clipRect(f4 + pm.M(8.0f), f5 + pm.M(8.0f), f3 - pm.M(8.0f), f7 - pm.M(8.0f));
                            }
                            if (hc2Var3.getTransitionParams().w0) {
                                canvas.translate(a22, y2);
                                hc2Var3.setInvalidatesParent(true);
                                hc2Var3.R0(alpha2, canvas, z3);
                                hc2Var3.setInvalidatesParent(false);
                            }
                            canvas.restore();
                        }
                    }
                    arrayList = arrayList4;
                    if (hc2Var3.getTransitionParams().w0) {
                    }
                    canvas.restore();
                }
                i3++;
                arrayList4 = arrayList;
                z = 1;
                z2 = false;
            }
            f = 8.0f;
            arrayList4.clear();
        } else {
            f = 8.0f;
        }
        ArrayList arrayList5 = this.o3;
        int size4 = arrayList5.size();
        if (size4 > 0) {
            for (int i4 = 0; i4 < size4; i4++) {
                hc2 hc2Var4 = (hc2) arrayList5.get(i4);
                if (!wu1Var.ib(hc2Var4, rectF)) {
                    boolean z4 = hc2Var4.getCurrentPosition() != null && (hc2Var4.getCurrentPosition().l & 1) == 0;
                    float alpha3 = hc2Var4.a() ? hc2Var4.getAlpha() : 1.0f;
                    float a24 = hc2Var4.a2(false) + hc2Var4.getLeft();
                    float y3 = hc2Var4.getY() + hc2Var4.getPaddingTop();
                    canvas.save();
                    u77 currentMessagesGroup2 = hc2Var4.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 != null) {
                        t77 t77Var2 = currentMessagesGroup2.m;
                        if (t77Var2.j) {
                            float a25 = hc2Var4.a2(true);
                            float f8 = t77Var2.a + a25 + t77Var2.e;
                            float f9 = t77Var2.b + t77Var2.f;
                            float f10 = t77Var2.c + a25 + t77Var2.g;
                            float f11 = t77Var2.d + t77Var2.h;
                            if (wu1.c8(hc2Var4)) {
                                f2 = pm.M(f) + getMeasuredWidth();
                                f8 = 0.0f;
                            } else {
                                f2 = f10;
                            }
                            if (!t77Var2.j) {
                                f9 += hc2Var4.getTranslationY();
                                f11 += hc2Var4.getTranslationY();
                            }
                            if (hc2Var4.E2()) {
                                canvas.clipRect(0.0f, f9 + pm.M(f), getMeasuredWidth(), f11 - pm.M(f));
                            } else {
                                canvas.clipRect(f8 + pm.M(f), f9 + pm.M(f), f2 - pm.M(f), f11 - pm.M(f));
                            }
                        }
                    }
                    if (!z4 && hc2Var4.getTransitionParams().w0) {
                        canvas.translate(a24, y3);
                        hc2Var4.setInvalidatesParent(true);
                        hc2Var4.s1(canvas, alpha3, null);
                        hc2Var4.W0(canvas, alpha3);
                        hc2Var4.setInvalidatesParent(false);
                    }
                    canvas.restore();
                }
            }
            arrayList5.clear();
        }
    }

    public final void K1(boolean z) {
        float f;
        VelocityTracker velocityTracker;
        wu1 wu1Var = this.J3;
        if (!z || (velocityTracker = wu1Var.K9) == null) {
            f = 0.0f;
        } else {
            velocityTracker.computeCurrentVelocity(1000);
            f = wu1Var.K9.getXVelocity();
        }
        VelocityTracker velocityTracker2 = wu1Var.K9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            wu1Var.K9 = null;
        }
        wu1Var.H9 = false;
        wu1Var.G0.R = true;
        b7f b7fVar = wu1Var.r0;
        if (b7fVar != null) {
            b7fVar.settle(f);
        }
    }

    public final void L1(MotionEvent motionEvent) {
        iqb iqbVar;
        u77 d7;
        z77 z77Var;
        boolean z;
        ArrayList arrayList;
        iqb iqbVar2;
        boolean z2;
        wu1 wu1Var = this.J3;
        if (motionEvent != null) {
            wu1Var.W4 = true;
        }
        if (wu1Var.v8() && wu1Var.E9 == null) {
            if (motionEvent == null) {
                if (wu1Var.H9) {
                    K1(false);
                }
                wu1Var.G9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) wu1Var).inPreviewMode;
                    boolean z3 = (z2 || wu1Var.J7() || motionEvent.getX() < ((float) getMeasuredWidth()) * 0.55f) ? false : true;
                    wu1Var.G9 = z3;
                    if (z3) {
                        wu1Var.H9 = false;
                        wu1Var.I9 = motionEvent.getX();
                        wu1Var.J9 = motionEvent.getY();
                        VelocityTracker velocityTracker = wu1Var.K9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        wu1Var.K9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                    wu1Var.H9 = false;
                } else if (wu1Var.G9 || wu1Var.H9) {
                    if (actionMasked != 2) {
                        if (actionMasked == 1 || actionMasked == 3) {
                            if (wu1Var.H9) {
                                VelocityTracker velocityTracker2 = wu1Var.K9;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.addMovement(motionEvent);
                                }
                                K1(actionMasked == 1);
                            }
                            wu1Var.G9 = false;
                            return;
                        }
                        return;
                    }
                    VelocityTracker velocityTracker3 = wu1Var.K9;
                    if (velocityTracker3 != null) {
                        velocityTracker3.addMovement(motionEvent);
                    }
                    float x = motionEvent.getX() - wu1Var.I9;
                    float abs = Math.abs(motionEvent.getY() - wu1Var.J9);
                    if (!wu1Var.G9 || wu1Var.H9 || getScrollState() != 0 || x > (-pm.d1(true, 0.4f)) || Math.abs(x) / 3.0f <= abs || wu1Var.K6() == null) {
                        if (wu1Var.H9) {
                            wu1Var.r0.setProgress((-(motionEvent.getX() - wu1Var.I9)) / wu1Var.r0.getContentWidth());
                            return;
                        }
                        return;
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    super.onInterceptTouchEvent(obtain2);
                    obtain2.recycle();
                    wu1Var.G0.R = false;
                    wu1Var.G9 = false;
                    wu1Var.H9 = true;
                    wu1Var.I9 = motionEvent.getX();
                    b7f b7fVar = wu1Var.r0;
                    ValueAnimator valueAnimator = b7fVar.N;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        b7fVar.N = null;
                    }
                    pm.x1(wu1Var.q1);
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        return;
                    }
                    return;
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !wu1Var.L9 && !wu1Var.F9 && wu1Var.E9 == null) {
            z = ((e) wu1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof hc2)) {
                    if (!(pressedChildView instanceof kg2)) {
                        return;
                    }
                    kg2 kg2Var = (kg2) pressedChildView;
                    float x2 = motionEvent.getX() - pressedChildView.getX();
                    float y = motionEvent.getY() - pressedChildView.getY();
                    if (!kg2Var.k0()) {
                        return;
                    }
                    dyf dyfVar = kg2Var.H0;
                    float f = (x2 - kg2Var.C0) - (kg2Var.M / 2.0f);
                    float paddingTop = (y - kg2Var.D0) - kg2Var.getPaddingTop();
                    cyf cyfVar = dyfVar.m;
                    if (cyfVar != null && cyfVar.n && dyfVar.w.contains((int) f, (int) paddingTop)) {
                        return;
                    }
                }
                if (wu1Var.E9 != null) {
                    wu1Var.Sc(0.0f);
                }
                wu1Var.E9 = pressedChildView;
                z77 a = mmh.a(pressedChildView);
                boolean V4 = wu1Var.V4(a);
                int i = wu1Var.k4;
                if ((i != 0 && i != 5 && i != 8 && (i != 3 || wu1Var.w4 != wu1Var.getUserConfig().e())) || (((arrayList = wu1Var.t4) != null && arrayList.contains(a)) || ((wu1Var.j7(a) == 1 && (z77.E0(a.k) == wu1Var.i7 || a.C5())) || ((wu1Var.h == null && a.j1() < 0) || (((iqbVar2 = wu1Var.e) != null && gd2.c0(iqbVar2) && !V4) || wu1Var.J7() || (z77.q3(a.k) && a.b4())))))) {
                    wu1Var.Sc(0.0f);
                    wu1Var.E9 = null;
                    return;
                } else {
                    this.s3 = motionEvent.getPointerId(0);
                    wu1Var.F9 = true;
                    this.q3 = (int) motionEvent.getX();
                    this.r3 = (int) motionEvent.getY();
                    return;
                }
            }
        }
        if (wu1Var.E9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.s3) {
            int max = Math.max(pm.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.q3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.r3);
            if (getScrollState() == 0 && wu1Var.F9 && !wu1Var.L9 && max <= (-pm.d1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                wu1Var.E9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                wu1Var.G0.R = false;
                wu1Var.F9 = false;
                wu1Var.L9 = true;
                this.q3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            }
            if (wu1Var.L9) {
                if (Math.abs(max) < pm.M(50.0f)) {
                    this.w3 = false;
                } else if (!this.w3) {
                    try {
                        performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    this.w3 = true;
                }
                float f2 = max;
                wu1Var.Sc(f2);
                z77 a2 = mmh.a(wu1Var.E9);
                if (a2 != null && (a2.u4() || z77.Z4(a2.k))) {
                    wu1Var.Qd(false, false);
                }
                View view = wu1Var.E9;
                if (view instanceof hc2) {
                    M1((hc2) view, f2);
                }
                invalidate();
                return;
            }
            return;
        }
        if (wu1Var.E9 != null) {
            if (motionEvent != null) {
                if (motionEvent.getPointerId(0) != this.s3) {
                    return;
                }
                if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1 && motionEvent.getAction() != 6) {
                    return;
                }
            }
            if (motionEvent != null && motionEvent.getAction() != 3) {
                View view2 = wu1Var.E9;
                if (Math.abs(view2 instanceof hc2 ? ((hc2) view2).a2(false) : view2 instanceof kg2 ? ((kg2) view2).getWalletSlidingOffset() : 0.0f) >= pm.M(50.0f)) {
                    z77 a3 = mmh.a(wu1Var.E9);
                    boolean V42 = wu1Var.V4(a3);
                    as1 as1Var = wu1Var.h1;
                    if ((as1Var == null || as1Var.getVisibility() != 0 || ((wu1Var.b1 && V42) || a3.Y1)) && ((iqbVar = wu1Var.e) == null || ((!gd2.r0(iqbVar) || wu1Var.u8()) && ((!gd2.T(wu1Var.e) || gd2.w(5, wu1Var.e) || wu1Var.e.megagroup) && gd2.n(wu1Var.e))))) {
                        wu1Var.uc(mmh.a(wu1Var.E9));
                    } else {
                        if (a3.h1() != 0 && (d7 = wu1Var.d7(a3.h1())) != null && (z77Var = d7.h) != null) {
                            a3 = z77Var;
                        }
                        wu1Var.K5 = a3;
                        Bundle l = of4.l(3, "onlySelect", "dialogsType", true);
                        l.putBoolean("quote", true);
                        l.putBoolean("reply_to", true);
                        wu1Var.hb(l, a3);
                        l.putInt("messagesCount", 1);
                        l.putBoolean("canSelectTopics", true);
                        jl3 jl3Var = new jl3(l);
                        jl3Var.H2 = wu1Var;
                        wu1Var.presentFragment(jl3Var);
                    }
                }
            }
            View view3 = wu1Var.E9;
            float slidingOffsetX = view3 instanceof hc2 ? ((hc2) view3).getSlidingOffsetX() : view3 instanceof kg2 ? ((kg2) view3).getWalletSlidingOffset() : 0.0f;
            this.v3 = slidingOffsetX;
            if (slidingOffsetX == 0.0f) {
                wu1Var.E9 = null;
            }
            this.t3 = System.currentTimeMillis();
            this.u3 = 0.0f;
            invalidate();
            wu1Var.F9 = false;
            wu1Var.L9 = false;
            wu1Var.G0.R = true;
        }
    }

    @Override // rb9
    public final boolean M0(View view) {
        return (view.getVisibility() == 4 || view.getVisibility() == 8) ? false : true;
    }

    public final void M1(hc2 hc2Var, float f) {
        u77 currentMessagesGroup = hc2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != hc2Var && (childAt instanceof hc2)) {
                hc2 hc2Var2 = (hc2) childAt;
                if (hc2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    hc2Var2.setSlidingOffset(f);
                    hc2Var2.invalidate();
                }
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final AccessibilityNodeInfo createAccessibilityNodeInfo() {
        if (this.J3.h != null) {
            return null;
        }
        return super.createAccessibilityNodeInfo();
    }

    @Override // rb9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        wu1 wu1Var = this.J3;
        wu1Var.R8 = null;
        canvas.save();
        this.I1.setEmpty();
        if (wu1Var.wa != 0.0f) {
            int save = canvas.save();
            float measuredHeight = (-wu1Var.wa) - (wu1Var.Da != 0.0f ? (wu1Var.E0.getMeasuredHeight() - wu1Var.wa) * wu1Var.Da : 0.0f);
            wu1Var.ib = measuredHeight;
            canvas.translate(0.0f, measuredHeight);
            I1(canvas, null);
            super.dispatchDraw(canvas);
            J1(canvas, null);
            canvas.restoreToCount(save);
        } else {
            I1(canvas, null);
            super.dispatchDraw(canvas);
            J1(canvas, null);
        }
        canvas.restore();
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:493)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:496)
        */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x002b, code lost:
    
        if ((java.lang.System.currentTimeMillis() - r1.k7) <= 200) goto L8;
     */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(android.graphics.Canvas r43) {
        /*
            Method dump skipped, instructions count: 1674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jr1.draw(android.graphics.Canvas):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x029b, code lost:
    
        if ((r4 & 1) != 0) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x024d, code lost:
    
        if (r8.c != 0) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0240, code lost:
    
        if (r9.getTransitionParams().x0 != false) goto L135;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x05ad  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0602  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0652  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0635  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a9  */
    /* JADX WARN: Type inference failed for: r0v44, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v45, types: [yn5] */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v53, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v54, types: [yn5] */
    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        hc2 hc2Var;
        boolean z;
        int i;
        hc2 hc2Var2;
        wl1 wl1Var;
        int i2;
        u77 u77Var;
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
        u77 u77Var2;
        ?? r0;
        int b2;
        int i3;
        float x;
        float y;
        int i4;
        byte b3;
        z77 z77Var;
        wu1 wu1Var = this.J3;
        if (wu1Var.r8()) {
            invalidate();
        }
        boolean z8 = view == wu1Var.i9;
        if (view instanceof hc2) {
            hc2Var = (hc2) view;
            z = hc2Var.Vb.x0;
        } else {
            hc2Var = null;
            z = false;
        }
        if (((view.getY() > getMeasuredHeight() || view.getY() + view.getMeasuredHeight() < 0.0f) && !z) || view.getVisibility() == 4 || view.getVisibility() == 8) {
            z8 = true;
        }
        if (view instanceof hc2) {
            hc2Var2 = (hc2) view;
            if (wu1Var.K6.contains(hc2Var2)) {
                z8 = true;
            }
            r77 currentPosition = hc2Var2.getCurrentPosition();
            u77Var = hc2Var2.getCurrentMessagesGroup();
            if (currentPosition != null) {
                int i5 = currentPosition.e;
                int i6 = currentPosition.i;
                if (i5 != i6 && i6 == 1000 && currentPosition.m == null && u77Var.b) {
                    i = hc2Var2.getBackgroundDrawableLeft();
                    i4 = 0;
                    b3 = hc2Var2.P1;
                    if (b3 != 7) {
                    }
                    wu1Var.R8 = hc2Var2;
                    if (!z8) {
                    }
                    if (z8) {
                    }
                    i2 = i4;
                    wl1Var = null;
                } else if (currentPosition.m != null) {
                    i4 = view.getBottom() - pm.M((hc2Var2.X2() ? 1 : 0) + 1);
                    i = 0;
                    b3 = hc2Var2.P1;
                    if ((b3 != 7 || b3 == 4) && (z77Var = hc2Var2.W5) != null && z77Var.D != 5 && MediaController.x().H(hc2Var2.W5)) {
                        wu1Var.R8 = hc2Var2;
                    }
                    if (!z8) {
                        View view2 = wu1Var.i9;
                        if (view2 instanceof hc2) {
                            hc2 hc2Var3 = (hc2) view2;
                            if (hc2Var3.getCurrentMessagesGroup() != null && hc2Var3.getCurrentMessagesGroup() == u77Var) {
                                z8 = true;
                            }
                        }
                    }
                    if (z8) {
                        hc2Var2.getPhotoImage().getClass();
                    }
                    i2 = i4;
                    wl1Var = null;
                }
            }
            i = 0;
            i4 = 0;
            b3 = hc2Var2.P1;
            if (b3 != 7) {
            }
            wu1Var.R8 = hc2Var2;
            if (!z8) {
            }
            if (z8) {
            }
            i2 = i4;
            wl1Var = null;
        } else {
            if (view instanceof wl1) {
                wl1Var = (wl1) view;
                i = 0;
                hc2Var2 = null;
            } else {
                i = 0;
                hc2Var2 = null;
                wl1Var = null;
            }
            i2 = 0;
            u77Var = null;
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
            boolean z9 = (hc2Var2 == null || hc2Var2.Vb.y1 || u77Var == null || !u77Var.m.j) ? false : true;
            if (z9) {
                canvas.save();
                float a2 = hc2Var2.a2(true);
                t77 t77Var = u77Var.m;
                z2 = true;
                float f6 = t77Var.a + a2 + t77Var.e;
                float f7 = t77Var.b + t77Var.f;
                float f8 = t77Var.c + a2;
                f = 0.0f;
                float f9 = f8 + t77Var.g;
                float f10 = t77Var.d + t77Var.h;
                if (wu1.c8(hc2Var2)) {
                    f9 = pm.M(8.0f) + getMeasuredWidth();
                    f6 = 0.0f;
                }
                canvas.clipRect(f6 + pm.M(4.0f), f7 + pm.M(4.0f), f9 - pm.M(4.0f), f10 - pm.M(4.0f));
            } else {
                z2 = true;
                f = 0.0f;
            }
            if (hc2Var2 != null) {
                nc2 nc2Var = hc2Var2.Vb;
                if (nc2Var.y1) {
                    canvas.save();
                    canvas.translate(hc2Var2.getX(), hc2Var2.getY());
                    hc2Var2.f1(canvas);
                    canvas.restore();
                    z3 = nc2Var.h;
                } else if (z9) {
                    z3 = super.drawChild(canvas, view, j);
                }
                if (z9) {
                    canvas.restore();
                }
                if (hc2Var2 == null && hc2Var2.v2()) {
                    canvas.save();
                    canvas.translate(hc2Var2.getX(), hc2Var2.getPaddingTopAnimated() + hc2Var2.getY());
                    hc2Var2.k1(canvas);
                    canvas.restore();
                } else if (wl1Var != null) {
                    canvas.save();
                    canvas.translate(wl1Var.getX(), wl1Var.getY());
                    wl1Var.F(canvas);
                    canvas.restore();
                }
            }
            z3 = super.drawChild(canvas, view, j);
            if (z9) {
            }
            if (hc2Var2 == null) {
            }
            if (wl1Var != null) {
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
        if (hc2Var2 != null) {
            hc2Var2.T0(canvas);
        }
        if (view.getTranslationY() != f2) {
            canvas.restore();
        }
        if (view.getTranslationY() != f2) {
            canvas.save();
            canvas.translate(f2, view.getTranslationY());
        }
        if (hc2Var2 != null) {
            z77 messageObject = hc2Var2.getMessageObject();
            r77 currentPosition2 = hc2Var2.getCurrentPosition();
            if (!z8) {
                if (currentPosition2 != null) {
                    if (!currentPosition2.h) {
                        if (currentPosition2.a == 0) {
                        }
                        if (currentPosition2 == null || hc2Var2.getTransitionParams().D0 || hc2Var2.getTransitionParams().x0) {
                            if (currentPosition2 != null || (currentPosition2.l & hc2Var2.y()) != 0) {
                                this.n3.add(hc2Var2);
                            }
                            if (currentPosition2 != null) {
                                int i7 = currentPosition2.l;
                                if ((i7 & 8) != 0) {
                                }
                            }
                            this.o3.add(hc2Var2);
                        }
                        if (wu1Var.Q8 != null && ((messageObject.u4() || z77.Z4(messageObject.k)) && !messageObject.h5() && MediaController.x().H(messageObject))) {
                            ImageReceiver photoImage = hc2Var2.getPhotoImage();
                            x = hc2Var2.getX() + photoImage.O0;
                            y = (wu1Var.E0.getY() + ((hc2Var2.getY() + hc2Var2.getPaddingTop()) + photoImage.P0)) - wu1Var.Q8.getTop();
                            if (wu1Var.Q8.getTranslationX() == x || wu1Var.Q8.getTranslationY() != y) {
                                wu1Var.Q8.setTranslationX(x);
                                wu1Var.Q8.setTranslationY(y);
                                wu1Var.fragmentView.invalidate();
                                wu1Var.Q8.invalidate();
                            }
                        }
                    }
                }
                if (currentPosition2 == null || currentPosition2.h) {
                    this.l3.add(hc2Var2);
                }
                if ((currentPosition2 == null || (currentPosition2.a == 0 && currentPosition2.c == 0)) && hc2Var2.u2()) {
                    this.m3.add(hc2Var2);
                }
                if (currentPosition2 == null) {
                }
                if (currentPosition2 != null) {
                }
                this.n3.add(hc2Var2);
                if (currentPosition2 != null) {
                }
                this.o3.add(hc2Var2);
                if (wu1Var.Q8 != null) {
                    ImageReceiver photoImage2 = hc2Var2.getPhotoImage();
                    x = hc2Var2.getX() + photoImage2.O0;
                    y = (wu1Var.E0.getY() + ((hc2Var2.getY() + hc2Var2.getPaddingTop()) + photoImage2.P0)) - wu1Var.Q8.getTop();
                    if (wu1Var.Q8.getTranslationX() == x) {
                    }
                    wu1Var.Q8.setTranslationX(x);
                    wu1Var.Q8.setTranslationY(y);
                    wu1Var.fragmentView.invalidate();
                    wu1Var.Q8.invalidate();
                }
            }
        }
        if (hc2Var != null) {
            z77 messageObject2 = hc2Var.getMessageObject();
            r77 currentPosition3 = hc2Var.getCurrentPosition();
            ImageReceiver avatarImage = hc2Var.getAvatarImage();
            if (avatarImage != null && wu1Var.w7() < 1.0f) {
                u77 D7 = wu1Var.D7(messageObject2);
                if (!hc2Var.getMessageObject().Z) {
                    wu1Var.E0.getClass();
                    if (RecyclerView.U(view) != -1) {
                        z5 = z2;
                        z6 = (!wu1Var.E0.Z1 || (D7 != null && D7.m.j)) ? z2 : false;
                        paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                        if (hc2Var.k()) {
                            if (hc2Var.lb) {
                                b2 = ((SparseArray) wu1Var.x9.j).indexOfValue(view);
                                if (b2 >= 0) {
                                    b2 = ((SparseArray) wu1Var.x9.j).keyAt(b2);
                                }
                            } else {
                                b2 = wu1Var.E0.W(view).b();
                            }
                            if (b2 >= 0) {
                                if (D7 != null) {
                                    ArrayList arrayList = D7.e;
                                    if (currentPosition3 != null) {
                                        int indexOf = arrayList.indexOf(currentPosition3);
                                        f4 = 1.0f;
                                        int size = arrayList.size();
                                        z4 = z3;
                                        if ((currentPosition3.l & 8) == 0) {
                                            i3 = b2 - 1;
                                            int i8 = indexOf + 1;
                                            while (i8 < size) {
                                                z7 = z5;
                                                if (((r77) arrayList.get(i8)).c > currentPosition3.d) {
                                                    break;
                                                }
                                                i3--;
                                                i8++;
                                                z5 = z7;
                                            }
                                        } else {
                                            i3 = (b2 - size) + indexOf;
                                        }
                                        z7 = z5;
                                        if (hc2Var.lb) {
                                            if (wu1Var.E0.N(i3) != null) {
                                                if (view.getTranslationY() != 0.0f) {
                                                    canvas.restore();
                                                }
                                                avatarImage.t0(false, false);
                                                return z4;
                                            }
                                        } else if (((View) ((SparseArray) wu1Var.x9.j).get(i3)) != null) {
                                            if (view.getTranslationY() != 0.0f) {
                                                canvas.restore();
                                            }
                                            avatarImage.t0(false, false);
                                            return z4;
                                        }
                                        checkBoxTranslation = hc2Var.getCheckBoxTranslation() + hc2Var.getSlidingOffsetX();
                                        layoutHeight = (int) (hc2Var2.getLayoutHeight() + hc2Var2.getTransitionParams().j0 + ((int) (hc2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                        int measuredHeight = wu1Var.E0.getMeasuredHeight() - wu1Var.E0.getPaddingBottom();
                                        boolean z10 = ((!hc2Var.q1 || hc2Var.r1) && checkBoxTranslation == 0.0f) ? z2 : false;
                                        if (!hc2Var.Z2() || hc2Var.getTransitionParams().n2) {
                                            if (hc2Var.getTransitionParams().n2) {
                                                float f11 = hc2Var.getTransitionParams().N1;
                                                if (!hc2Var.Z2()) {
                                                    f11 = f4 - f11;
                                                }
                                                layoutHeight = (int) of4.A(f4, f11, Math.min(layoutHeight, measuredHeight), layoutHeight * f11);
                                            }
                                        } else if (layoutHeight > measuredHeight) {
                                            layoutHeight = measuredHeight;
                                        }
                                        if (!z6 && view.getTranslationY() != 0.0f) {
                                            canvas.restore();
                                        }
                                        if (hc2Var.e()) {
                                            if (hc2Var.lb) {
                                                b = ((SparseArray) wu1Var.x9.j).indexOfValue(view);
                                                if (b >= 0) {
                                                    b = ((SparseArray) wu1Var.x9.j).keyAt(b);
                                                }
                                            } else {
                                                b = wu1Var.E0.W(view).b();
                                            }
                                            if (b >= 0) {
                                                int i9 = b;
                                                float f12 = checkBoxTranslation;
                                                hc2 hc2Var4 = hc2Var;
                                                int i10 = 0;
                                                while (i10 < 20) {
                                                    i10++;
                                                    if (D7 != null) {
                                                        ArrayList arrayList2 = D7.e;
                                                        if (currentPosition3 != null) {
                                                            int indexOf2 = arrayList2.indexOf(currentPosition3);
                                                            if (indexOf2 < 0) {
                                                                break;
                                                            }
                                                            arrayList2.size();
                                                            u77Var2 = D7;
                                                            if ((currentPosition3.l & 4) != 0) {
                                                                i9 = i9 + indexOf2 + 1;
                                                            } else {
                                                                i9++;
                                                                for (int i11 = indexOf2 - 1; i11 >= 0 && ((r77) arrayList2.get(i11)).d >= currentPosition3.c; i11--) {
                                                                    i9++;
                                                                }
                                                            }
                                                            if (!hc2Var4.j()) {
                                                                ?? r02 = (View) ((SparseArray) wu1Var.x9.j).get(i9);
                                                                if (r02 == 0) {
                                                                    break;
                                                                }
                                                                paddingTop = r02.getPaddingTop() + r02.getTop();
                                                                if (!(r02 instanceof yn5)) {
                                                                    break;
                                                                }
                                                                r0 = (yn5) r02;
                                                                checkBoxTranslation = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation <= 0.0f) {
                                                                    checkBoxTranslation = f12;
                                                                }
                                                                if (!r0.e()) {
                                                                    hc2Var = r0;
                                                                    break;
                                                                }
                                                                f12 = checkBoxTranslation;
                                                                hc2Var4 = r0;
                                                                D7 = u77Var2;
                                                            } else {
                                                                rc9 N = wu1Var.E0.N(i9);
                                                                if (N == null) {
                                                                    break;
                                                                }
                                                                ?? r03 = N.a;
                                                                paddingTop = r03.getPaddingTop() + r03.getTop();
                                                                if (!(r03 instanceof hc2)) {
                                                                    break;
                                                                }
                                                                r0 = (yn5) r03;
                                                                checkBoxTranslation = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation <= 0.0f) {
                                                                    checkBoxTranslation = f12;
                                                                }
                                                                if (!r0.e()) {
                                                                    hc2Var = r0;
                                                                    break;
                                                                }
                                                                f12 = checkBoxTranslation;
                                                                hc2Var4 = r0;
                                                                D7 = u77Var2;
                                                            }
                                                        }
                                                    }
                                                    u77Var2 = D7;
                                                    i9++;
                                                    if (!hc2Var4.j()) {
                                                    }
                                                }
                                                hc2Var = hc2Var4;
                                                checkBoxTranslation = f12;
                                            }
                                        }
                                        if (layoutHeight - pm.M(48.0f) < paddingTop) {
                                            layoutHeight = pm.M(48.0f) + paddingTop;
                                        }
                                        if (!hc2Var.k()) {
                                            int bottom = z6 ? view.getBottom() : (int) (hc2Var.getDeltaBottom() + hc2Var.getY() + hc2Var.getMeasuredHeight());
                                            if (layoutHeight > bottom) {
                                                layoutHeight = bottom;
                                            }
                                        }
                                        canvas.save();
                                        if (checkBoxTranslation != 0.0f) {
                                            canvas.translate(checkBoxTranslation, 0.0f);
                                        }
                                        if (hc2Var instanceof hc2) {
                                            hc2 hc2Var5 = hc2Var;
                                            if (hc2Var5.getCurrentMessagesGroup() != null && hc2Var5.getCurrentMessagesGroup().m.j) {
                                                layoutHeight = (int) (layoutHeight - hc2Var5.getTranslationY());
                                            }
                                        }
                                        if (z7) {
                                            avatarImage.P0 = layoutHeight - pm.M(44.0f);
                                        }
                                        if (hc2Var.a()) {
                                            f5 = 1.0f;
                                            avatarImage.setAlpha(1.0f - wu1Var.w7());
                                        } else {
                                            avatarImage.setAlpha(hc2Var.getAlpha() * (1.0f - wu1Var.w7()));
                                            canvas.scale(hc2Var.getScaleX(), hc2Var.getScaleY(), hc2Var.getPivotX() + hc2Var.getX(), hc2Var.getY() + (hc2Var.getHeight() >> 1));
                                            f5 = 1.0f;
                                        }
                                        if (z7) {
                                            avatarImage.t0(z2, false);
                                        }
                                        if (wu1Var.w7() <= 0.0f) {
                                            canvas.scale(f5 - wu1Var.w7(), f5 - wu1Var.w7(), avatarImage.v(), avatarImage.w());
                                            f3 = 0.0f;
                                            canvas.translate(wu1Var.w7() * pm.M(24.0f), 0.0f);
                                        } else {
                                            f3 = 0.0f;
                                        }
                                        avatarImage.g(canvas);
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
                                if (hc2Var.lb) {
                                }
                                checkBoxTranslation = hc2Var.getCheckBoxTranslation() + hc2Var.getSlidingOffsetX();
                                layoutHeight = (int) (hc2Var2.getLayoutHeight() + hc2Var2.getTransitionParams().j0 + ((int) (hc2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                int measuredHeight2 = wu1Var.E0.getMeasuredHeight() - wu1Var.E0.getPaddingBottom();
                                if (hc2Var.q1) {
                                }
                                if (hc2Var.Z2()) {
                                }
                                if (hc2Var.getTransitionParams().n2) {
                                }
                                if (!z6) {
                                    canvas.restore();
                                }
                                if (hc2Var.e()) {
                                }
                                if (layoutHeight - pm.M(48.0f) < paddingTop) {
                                }
                                if (!hc2Var.k()) {
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                }
                                if (hc2Var instanceof hc2) {
                                }
                                if (z7) {
                                }
                                if (hc2Var.a()) {
                                }
                                if (z7) {
                                }
                                if (wu1Var.w7() <= 0.0f) {
                                }
                                avatarImage.g(canvas);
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
                        checkBoxTranslation = hc2Var.getCheckBoxTranslation() + hc2Var.getSlidingOffsetX();
                        layoutHeight = (int) (hc2Var2.getLayoutHeight() + hc2Var2.getTransitionParams().j0 + ((int) (hc2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                        int measuredHeight22 = wu1Var.E0.getMeasuredHeight() - wu1Var.E0.getPaddingBottom();
                        if (hc2Var.q1) {
                        }
                        if (hc2Var.Z2()) {
                        }
                        if (hc2Var.getTransitionParams().n2) {
                        }
                        if (!z6) {
                        }
                        if (hc2Var.e()) {
                        }
                        if (layoutHeight - pm.M(48.0f) < paddingTop) {
                        }
                        if (!hc2Var.k()) {
                        }
                        canvas.save();
                        if (checkBoxTranslation != 0.0f) {
                        }
                        if (hc2Var instanceof hc2) {
                        }
                        if (z7) {
                        }
                        if (hc2Var.a()) {
                        }
                        if (z7) {
                        }
                        if (wu1Var.w7() <= 0.0f) {
                        }
                        avatarImage.g(canvas);
                        canvas.restore();
                        if (!z6) {
                        }
                        if (view.getTranslationY() != f3) {
                        }
                        return z4;
                    }
                }
                z5 = false;
                if (wu1Var.E0.Z1) {
                }
                paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                if (hc2Var.k()) {
                }
                z4 = z3;
                z7 = z5;
                f4 = 1.0f;
                checkBoxTranslation = hc2Var.getCheckBoxTranslation() + hc2Var.getSlidingOffsetX();
                layoutHeight = (int) (hc2Var2.getLayoutHeight() + hc2Var2.getTransitionParams().j0 + ((int) (hc2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                int measuredHeight222 = wu1Var.E0.getMeasuredHeight() - wu1Var.E0.getPaddingBottom();
                if (hc2Var.q1) {
                }
                if (hc2Var.Z2()) {
                }
                if (hc2Var.getTransitionParams().n2) {
                }
                if (!z6) {
                }
                if (hc2Var.e()) {
                }
                if (layoutHeight - pm.M(48.0f) < paddingTop) {
                }
                if (!hc2Var.k()) {
                }
                canvas.save();
                if (checkBoxTranslation != 0.0f) {
                }
                if (hc2Var instanceof hc2) {
                }
                if (z7) {
                }
                if (hc2Var.a()) {
                }
                if (z7) {
                }
                if (wu1Var.w7() <= 0.0f) {
                }
                avatarImage.g(canvas);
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

    /* JADX WARN: Code restructure failed: missing block: B:139:0x04f1, code lost:
    
        if (r3.M != r12.id) goto L167;
     */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0686  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x071f  */
    /* JADX WARN: Removed duplicated region for block: B:191:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x040a  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f2;
        float f3;
        float f4;
        int i;
        md2 md2Var;
        int i2;
        float f5;
        float f6;
        TextPaint textPaint;
        int i3;
        String M0;
        String M02;
        String M03;
        int i4;
        int i5;
        jr1 jr1Var;
        wu1 wu1Var;
        float f7;
        float f8;
        float f9;
        float f10;
        qca qcaVar;
        float f11;
        Paint paint;
        int i6;
        int i7;
        float f12;
        Drawable drawable;
        float f13;
        super.onDraw(canvas);
        wu1 wu1Var2 = this.J3;
        View view = wu1Var2.E9;
        if (view != null) {
            float slidingOffsetX = view instanceof hc2 ? ((hc2) view).getSlidingOffsetX() : view instanceof kg2 ? ((kg2) view).getWalletSlidingOffset() : 0.0f;
            if (!wu1Var2.F9 && !wu1Var2.L9 && this.v3 != 0.0f && slidingOffsetX != 0.0f) {
                long currentTimeMillis = System.currentTimeMillis();
                float f14 = ((currentTimeMillis - this.t3) / 180.0f) + this.u3;
                this.u3 = f14;
                if (f14 > 1.0f) {
                    this.u3 = 1.0f;
                    f14 = 1.0f;
                }
                this.t3 = currentTimeMillis;
                float interpolation = (1.0f - pm.F.getInterpolation(f14)) * this.v3;
                if (interpolation == 0.0f) {
                    this.v3 = 0.0f;
                }
                View view2 = wu1Var2.E9;
                if (view2 instanceof hc2) {
                    M1((hc2) view2, interpolation);
                }
                wu1Var2.Sc(interpolation);
                z77 a = mmh.a(wu1Var2.E9);
                if (a != null && (a.u4() || z77.Z4(a.k))) {
                    wu1Var2.Qd(false, false);
                }
                float f15 = this.u3;
                if (f15 == 1.0f || f15 == 0.0f) {
                    wu1Var2.Sc(0.0f);
                    wu1Var2.E9 = null;
                }
                invalidate();
            }
            if (wu1Var2.E9 != null && Thread.currentThread() == Looper.getMainLooper().getThread()) {
                dn4 dn4Var = this.B3;
                float f16 = dn4Var.a;
                float f17 = this.x3;
                float f18 = f16 / f17;
                if (f18 > 1.0f) {
                    this.F3 = true;
                }
                View view3 = wu1Var2.E9;
                float a2 = view3 instanceof hc2 ? ((hc2) view3).a2(false) : view3 instanceof kg2 ? ((kg2) view3).getWalletSlidingOffset() : 0.0f;
                dn4 dn4Var2 = this.z3;
                float f19 = dn4Var2.a;
                f3 = 255.0f;
                dn4 dn4Var3 = this.D3;
                f4 = 2.0f;
                ata ataVar = this.E3;
                ata ataVar2 = this.C3;
                if (f19 == 0.0f) {
                    ataVar2.d();
                    wu1Var = wu1Var2;
                    i = 2;
                    ataVar2.m.i = 0.0d;
                    dn4Var.a = 0.0f;
                    ataVar.d();
                    ataVar.m.i = 0.0d;
                    dn4Var3.a = 0.0f;
                    this.F3 = false;
                } else {
                    wu1Var = wu1Var2;
                    i = 2;
                }
                float a3 = ((float) ataVar2.m.i) != f17 ? o3i.a(((-a2) - pm.M(20.0f)) / pm.M(30.0f), 0.0f, 1.0f) : 1.0f;
                if (a3 == 1.0f) {
                    bta btaVar = ataVar2.m;
                    f7 = 20.0f;
                    f8 = a3;
                    if (((float) btaVar.i) != f17) {
                        double d = f17;
                        btaVar.i = d;
                        ataVar2.h();
                        ataVar.m.i = d;
                        ataVar.h();
                    }
                } else {
                    f7 = 20.0f;
                    f8 = a3;
                }
                float f20 = a2 <= ((float) (-pm.M(f7))) ? f17 : 0.0f;
                ata ataVar3 = this.A3;
                bta btaVar2 = ataVar3.m;
                if (f20 != ((float) btaVar2.i)) {
                    btaVar2.i = f20;
                    if (!ataVar3.f) {
                        ataVar3.h();
                    }
                }
                float f21 = dn4Var2.a / f17;
                wu1Var2 = wu1Var;
                z77 a4 = mmh.a(wu1Var2.E9);
                float measuredWidth = (a2 * ((a4 == null || !a4.b4()) ? 1.0f : 0.5f)) + getMeasuredWidth();
                float measuredHeight = (wu1Var2.E9.getMeasuredHeight() / 2.0f) + wu1Var2.E9.getTop();
                if (this.F3) {
                    f10 = f18;
                    f9 = 0.0f;
                } else {
                    f9 = 1.0f - f18;
                    f10 = f21;
                }
                float measuredWidth2 = getMeasuredWidth();
                float backgroundSizeY = wu1Var2.q1.getBackgroundSizeY();
                float u7 = wu1Var2.u7(0.0f);
                qca qcaVar2 = this.j3;
                qcaVar2.c(measuredWidth2, backgroundSizeY, 0.0f, u7);
                Paint paint2 = this.y3;
                if (f21 != 0.0f) {
                    RectF rectF = pm.P;
                    f = 1.0f;
                    f2 = 0.0f;
                    rectF.set((int) ((paint2.getStrokeWidth() / 2.0f) + (measuredWidth - (pm.M(16.0f) * f10))), (int) ((paint2.getStrokeWidth() / 2.0f) + (measuredHeight - (pm.M(16.0f) * f10))), (int) (((pm.M(16.0f) * f10) + measuredWidth) - (paint2.getStrokeWidth() / 2.0f)), (int) (((pm.M(16.0f) * f10) + measuredHeight) - (paint2.getStrokeWidth() / 2.0f)));
                    if (f18 == 0.0f) {
                        qcaVar2.a(paint2, f21);
                        f11 = f17;
                        qcaVar = qcaVar2;
                        paint = paint2;
                        canvas2 = canvas;
                        canvas2.drawArc(rectF, -90.0f, 360.0f * f8, false, paint);
                        RectF rectF2 = pm.P;
                        rectF2.set((int) (measuredWidth - (pm.M(16.0f) * f10)), (int) (measuredHeight - (pm.M(16.0f) * f10)), (int) ((pm.M(16.0f) * f10) + measuredWidth), (int) ((pm.M(16.0f) * f10) + measuredHeight));
                        this.G3.rewind();
                        Path.Direction direction = Path.Direction.CW;
                        this.G3.addRoundRect(rectF2, pm.M(16.0f) * f10, pm.M(16.0f) * f10, direction);
                        canvas2.drawPath(this.G3, qcaVar.b(0.6f * f21 * f8, 1));
                        i6 = (f9 > f2 ? 1 : (f9 == f2 ? 0 : -1));
                        if (i6 == 0) {
                            i7 = i6;
                            rectF2.set((int) (measuredWidth - (pm.M(16.0f) * f9)), (int) (measuredHeight - (pm.M(16.0f) * f9)), (int) ((pm.M(16.0f) * f9) + measuredWidth), (int) ((pm.M(16.0f) * f9) + measuredHeight));
                            this.G3.rewind();
                            this.G3.addRoundRect(rectF2, pm.M(16.0f), pm.M(16.0f), direction);
                            canvas2.save();
                            canvas2.clipPath(this.G3, Region.Op.DIFFERENCE);
                        } else {
                            i7 = i6;
                        }
                        rectF2.set((int) (measuredWidth - (pm.M(16.0f) * f10)), (int) (measuredHeight - (pm.M(16.0f) * f10)), (int) ((pm.M(16.0f) * f10) + measuredWidth), (int) ((pm.M(16.0f) * f10) + measuredHeight));
                        this.G3.rewind();
                        this.G3.addRoundRect(rectF2, pm.M(16.0f) * f10, pm.M(16.0f) * f10, direction);
                        canvas2.drawPath(this.G3, qcaVar.b(0.4f * f21, 1));
                        if (i7 != 0) {
                            canvas2.restore();
                        }
                        f12 = dn4Var3.a / f11;
                        if (f12 != f2 && f12 != f) {
                            float f22 = f12 + f;
                            float strokeWidth = paint.getStrokeWidth();
                            f13 = (f - f12) * strokeWidth;
                            if (f13 != f2) {
                                rectF2.set((int) ((measuredWidth - (pm.M(16.0f) * f22)) + f13), (int) ((measuredHeight - (pm.M(16.0f) * f22)) + f13), (int) (((pm.M(16.0f) * f22) + measuredWidth) - f13), (int) (((pm.M(16.0f) * f22) + measuredHeight) - f13));
                                qcaVar.a(paint, f21);
                                paint.setStrokeWidth(f13);
                                canvas2.drawRoundRect(rectF2, pm.M(16.0f) * f22, pm.M(16.0f) * f22, paint);
                                paint.setStrokeWidth(strokeWidth);
                            }
                        }
                        int i8 = (int) (f21 * 255.0f);
                        wue wueVar = this.r2;
                        drawable = wueVar == null ? wueVar.getDrawable("drawableReplyIcon") : null;
                        if (drawable == null) {
                            drawable = ave.R0("drawableReplyIcon");
                        }
                        drawable.setAlpha(i8);
                        drawable.setBounds((int) (measuredWidth - ((drawable.getIntrinsicWidth() / 2) * f10)), (int) (measuredHeight - ((drawable.getIntrinsicHeight() / 2) * f10)), (int) (((drawable.getIntrinsicWidth() / 2) * f10) + measuredWidth), (int) (((drawable.getIntrinsicHeight() / 2) * f10) + measuredHeight));
                        drawable.draw(canvas2);
                        drawable.setAlpha(ws7.d4);
                        if (wu1Var2.wa != f2 || wu1Var2.isInPreviewMode() || wu1Var2.yb || (i2 = wu1Var2.k4) == 3 || i2 == 1) {
                            md2Var = wu1Var2.ya;
                            if (md2Var != null) {
                                md2Var.S = 0.0f;
                                md2Var.R = false;
                                return;
                            }
                            return;
                        }
                        canvas2.save();
                        if (wu1Var2.Da != f2) {
                            float measuredHeight2 = wu1Var2.E0.getMeasuredHeight() - wu1Var2.wa;
                            wu1 wu1Var3 = wu1Var2.Ca;
                            f5 = (measuredHeight2 + (wu1Var3 == null ? f2 : wu1Var3.xa)) * wu1Var2.Da;
                        } else {
                            f5 = f2;
                        }
                        float measuredHeight3 = (getMeasuredHeight() - wu1Var2.kb) - f5;
                        canvas2.translate(f2, measuredHeight3);
                        if (wu1Var2.ya == null) {
                            i5 = ((e) wu1Var2).currentAccount;
                            md2 md2Var2 = new md2(i5, wu1Var2.fragmentView, wu1Var2.q6, wu1Var2.db, wu1Var2.eb, wu1Var2.b(), wu1Var2.Na);
                            wu1Var2.ya = md2Var2;
                            md2Var2.W = wu1Var2.Ld.e;
                            ArrayList arrayList = wu1Var2.jc;
                            if (arrayList == null || arrayList.isEmpty()) {
                                boolean z = wu1Var2.B4;
                                md2 md2Var3 = wu1Var2.ya;
                                if (z) {
                                    md2Var3.g();
                                } else {
                                    md2Var3.e();
                                }
                            } else {
                                wu1Var2.ya.f((iqb) wu1Var2.jc.get(0));
                            }
                            md2 md2Var4 = wu1Var2.ya;
                            md2Var4.J.H();
                            en enVar = md2Var4.p0;
                            if (enVar != null && (jr1Var = md2Var4.e0) != null) {
                                enVar.b(jr1Var);
                            }
                            ws7.f(md2Var4.i0).b(md2Var4, i);
                        }
                        md2 md2Var5 = wu1Var2.ya;
                        int measuredWidth3 = getMeasuredWidth() - (wu1Var2.p8() ? pm.M(71.0f) : 0);
                        ImageReceiver imageReceiver = md2Var5.J;
                        TextPaint textPaint2 = md2Var5.f;
                        TextPaint textPaint3 = md2Var5.h;
                        boolean z2 = md2Var5.b0;
                        if (measuredWidth3 == md2Var5.c) {
                            if (!z2 || (r12 = md2Var5.L) == null) {
                                f6 = 71.0f;
                            } else {
                                f6 = 71.0f;
                                textPaint = textPaint2;
                            }
                            float min = Math.min(f, wu1Var2.wa / pm.M(110.0f));
                            float Y1 = wu1Var2.p8() ? pm.Y1(wu1Var2.w7(), pm.M(32.0f), pm.M(f6)) : 0.0f;
                            float f23 = -(wu1Var2.C7(v7f.c) + wu1Var2.Y.getInputBubbleHeight() + wu1Var2.w.d() + pm.M(10.0f));
                            canvas2.translate(Y1, f23);
                            wu1Var2.ya.o0.c(getMeasuredWidth(), wu1Var2.q1.getBackgroundSizeY(), Y1, wu1Var2.u7(measuredHeight3 + f23));
                            wu1Var2.ya.a(canvas2, wu1Var2.E0, min, 1.0f - wu1Var2.Da);
                            canvas2.restore();
                            if (wu1Var2.Ca != null) {
                                canvas2.saveLayerAlpha(0.0f, 0.0f, r2.E0.getMeasuredWidth(), wu1Var2.Ca.E0.getMeasuredHeight(), (int) (wu1Var2.Da * f3), 31);
                                canvas2.translate(0.0f, (getMeasuredHeight() - wu1Var2.wa) - f5);
                                wu1Var2.Ca.E0.draw(canvas2);
                                canvas2.restore();
                                return;
                            }
                            return;
                        }
                        f6 = 71.0f;
                        textPaint = textPaint2;
                        md2Var5.d = pm.M(56.0f) / f4;
                        md2Var5.c = measuredWidth3;
                        iqb iqbVar = md2Var5.K;
                        if (iqbVar != null) {
                            M0 = iqbVar.title;
                        } else {
                            fyb fybVar = md2Var5.L;
                            if (fybVar != null) {
                                M0 = fybVar.title;
                            } else {
                                if (z2) {
                                    i3 = 0;
                                    M0 = rf6.a0(null, null, 2131743721, gg7.w1(md2Var5.i0).O0(Long.valueOf(-md2Var5.m0)).title);
                                } else {
                                    i3 = 0;
                                    M0 = rf6.M0(2131743724, null);
                                }
                                int measureText = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                                md2Var5.y = measureText;
                                int z3 = c50.z(60.0f, md2Var5.c, measureText);
                                md2Var5.y = z3;
                                md2Var5.s = o3b.c(M0, textPaint, z3, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, z3, 1, true);
                                if (!md2Var5.Z) {
                                    M02 = rf6.M0(2131743722, null);
                                    M03 = rf6.M0(2131745858, null);
                                } else if (z2) {
                                    M02 = rf6.M0(2131743720, null);
                                    M03 = rf6.M0(2131745857, null);
                                } else {
                                    boolean z4 = md2Var5.a0;
                                    if (z4 && (i4 = md2Var5.a) != md2Var5.j0 && i4 != 0) {
                                        M02 = rf6.M0(2131743726, null);
                                        M03 = rf6.M0(2131745861, null);
                                    } else if (z4) {
                                        M02 = rf6.M0(2131743723, null);
                                        M03 = rf6.M0(2131745859, null);
                                    } else {
                                        M02 = rf6.M0(2131743725, null);
                                        M03 = rf6.M0(2131745860, null);
                                    }
                                }
                                int measureText2 = (int) textPaint3.measureText(M02);
                                md2Var5.H = measureText2;
                                md2Var5.H = c50.z(60.0f, md2Var5.c, measureText2);
                                int i9 = md2Var5.H;
                                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                                md2Var5.w = new StaticLayout(M02, textPaint3, i9, alignment, 1.0f, 0.0f, false);
                                int measureText3 = (int) textPaint3.measureText(M03);
                                md2Var5.I = measureText3;
                                md2Var5.I = c50.z(60.0f, md2Var5.c, measureText3);
                                md2Var5.x = new StaticLayout(M03, textPaint3, md2Var5.I, alignment, 1.0f, 0.0f, false);
                                imageReceiver.g0((md2Var5.c / f4) - (pm.M(40.0f) / f4), (pm.M(12.0f) + md2Var5.d) - (pm.M(40.0f) / f4), pm.M(40.0f), pm.M(40.0f));
                                imageReceiver.o0((int) (pm.M(40.0f) / f4));
                                md2Var5.g0.d(pm.M(28.0f), pm.M(100.0f));
                                if (z2) {
                                    md2Var5.M = md2Var5.L == null ? 0L : r4.id;
                                }
                                float min2 = Math.min(f, wu1Var2.wa / pm.M(110.0f));
                                if (wu1Var2.p8()) {
                                }
                                float f232 = -(wu1Var2.C7(v7f.c) + wu1Var2.Y.getInputBubbleHeight() + wu1Var2.w.d() + pm.M(10.0f));
                                canvas2.translate(Y1, f232);
                                wu1Var2.ya.o0.c(getMeasuredWidth(), wu1Var2.q1.getBackgroundSizeY(), Y1, wu1Var2.u7(measuredHeight3 + f232));
                                wu1Var2.ya.a(canvas2, wu1Var2.E0, min2, 1.0f - wu1Var2.Da);
                                canvas2.restore();
                                if (wu1Var2.Ca != null) {
                                }
                            }
                        }
                        i3 = 0;
                        int measureText4 = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                        md2Var5.y = measureText4;
                        int z32 = c50.z(60.0f, md2Var5.c, measureText4);
                        md2Var5.y = z32;
                        md2Var5.s = o3b.c(M0, textPaint, z32, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, z32, 1, true);
                        if (!md2Var5.Z) {
                        }
                        int measureText22 = (int) textPaint3.measureText(M02);
                        md2Var5.H = measureText22;
                        md2Var5.H = c50.z(60.0f, md2Var5.c, measureText22);
                        int i92 = md2Var5.H;
                        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                        md2Var5.w = new StaticLayout(M02, textPaint3, i92, alignment2, 1.0f, 0.0f, false);
                        int measureText32 = (int) textPaint3.measureText(M03);
                        md2Var5.I = measureText32;
                        md2Var5.I = c50.z(60.0f, md2Var5.c, measureText32);
                        md2Var5.x = new StaticLayout(M03, textPaint3, md2Var5.I, alignment2, 1.0f, 0.0f, false);
                        imageReceiver.g0((md2Var5.c / f4) - (pm.M(40.0f) / f4), (pm.M(12.0f) + md2Var5.d) - (pm.M(40.0f) / f4), pm.M(40.0f), pm.M(40.0f));
                        imageReceiver.o0((int) (pm.M(40.0f) / f4));
                        md2Var5.g0.d(pm.M(28.0f), pm.M(100.0f));
                        if (z2) {
                        }
                        float min22 = Math.min(f, wu1Var2.wa / pm.M(110.0f));
                        if (wu1Var2.p8()) {
                        }
                        float f2322 = -(wu1Var2.C7(v7f.c) + wu1Var2.Y.getInputBubbleHeight() + wu1Var2.w.d() + pm.M(10.0f));
                        canvas2.translate(Y1, f2322);
                        wu1Var2.ya.o0.c(getMeasuredWidth(), wu1Var2.q1.getBackgroundSizeY(), Y1, wu1Var2.u7(measuredHeight3 + f2322));
                        wu1Var2.ya.a(canvas2, wu1Var2.E0, min22, 1.0f - wu1Var2.Da);
                        canvas2.restore();
                        if (wu1Var2.Ca != null) {
                        }
                    } else {
                        canvas2 = canvas;
                        f11 = f17;
                        qcaVar = qcaVar2;
                    }
                } else {
                    canvas2 = canvas;
                    qcaVar = qcaVar2;
                    f = 1.0f;
                    f2 = 0.0f;
                    f11 = f17;
                }
                paint = paint2;
                RectF rectF22 = pm.P;
                rectF22.set((int) (measuredWidth - (pm.M(16.0f) * f10)), (int) (measuredHeight - (pm.M(16.0f) * f10)), (int) ((pm.M(16.0f) * f10) + measuredWidth), (int) ((pm.M(16.0f) * f10) + measuredHeight));
                this.G3.rewind();
                Path.Direction direction2 = Path.Direction.CW;
                this.G3.addRoundRect(rectF22, pm.M(16.0f) * f10, pm.M(16.0f) * f10, direction2);
                canvas2.drawPath(this.G3, qcaVar.b(0.6f * f21 * f8, 1));
                i6 = (f9 > f2 ? 1 : (f9 == f2 ? 0 : -1));
                if (i6 == 0) {
                }
                rectF22.set((int) (measuredWidth - (pm.M(16.0f) * f10)), (int) (measuredHeight - (pm.M(16.0f) * f10)), (int) ((pm.M(16.0f) * f10) + measuredWidth), (int) ((pm.M(16.0f) * f10) + measuredHeight));
                this.G3.rewind();
                this.G3.addRoundRect(rectF22, pm.M(16.0f) * f10, pm.M(16.0f) * f10, direction2);
                canvas2.drawPath(this.G3, qcaVar.b(0.4f * f21, 1));
                if (i7 != 0) {
                }
                f12 = dn4Var3.a / f11;
                if (f12 != f2) {
                    float f222 = f12 + f;
                    float strokeWidth2 = paint.getStrokeWidth();
                    f13 = (f - f12) * strokeWidth2;
                    if (f13 != f2) {
                    }
                }
                int i82 = (int) (f21 * 255.0f);
                wue wueVar2 = this.r2;
                if (wueVar2 == null) {
                }
                if (drawable == null) {
                }
                drawable.setAlpha(i82);
                drawable.setBounds((int) (measuredWidth - ((drawable.getIntrinsicWidth() / 2) * f10)), (int) (measuredHeight - ((drawable.getIntrinsicHeight() / 2) * f10)), (int) (((drawable.getIntrinsicWidth() / 2) * f10) + measuredWidth), (int) (((drawable.getIntrinsicHeight() / 2) * f10) + measuredHeight));
                drawable.draw(canvas2);
                drawable.setAlpha(ws7.d4);
                if (wu1Var2.wa != f2) {
                }
                md2Var = wu1Var2.ya;
                if (md2Var != null) {
                }
            }
        }
        canvas2 = canvas;
        f = 1.0f;
        f2 = 0.0f;
        f3 = 255.0f;
        f4 = 2.0f;
        i = 2;
        if (wu1Var2.wa != f2) {
        }
        md2Var = wu1Var2.ya;
        if (md2Var != null) {
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (this.J3.h == null) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            AccessibilityNodeInfo.CollectionInfo collectionInfo = accessibilityNodeInfo.getCollectionInfo();
            if (collectionInfo != null) {
                accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(collectionInfo.getRowCount(), 1, false));
            }
        }
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        e77 e77Var;
        a aVar;
        wu1 wu1Var = this.J3;
        tt1 tt1Var = wu1Var.D9;
        tt1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            pm.r(tt1Var.f0);
            tt1Var.z = false;
        }
        if (!this.Z1 && ((e77Var = wu1Var.Ga) == null || !e77Var.b())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) wu1Var).actionBar;
            if (aVar.D() || wu1Var.m8()) {
                return onInterceptTouchEvent;
            }
            L1(motionEvent);
            if (onInterceptTouchEvent || wu1Var.H9) {
                return true;
            }
        }
        return false;
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        jr1 jr1Var;
        nt1 nt1Var;
        wu1 wu1Var = this.J3;
        if (wu1Var.Mb && wu1Var.Lb && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            wu1Var.ma = true;
            wu1Var.jd();
        }
        if (wu1Var.Mb && wu1Var.Lb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && wu1Var.H0 != null) {
            wu1Var.Mb = false;
            wu1Var.G0.G = false;
            z77 z77Var = (z77) wu1Var.L6[0].get(wu1Var.Nb);
            int indexOf = z77Var != null ? wu1Var.R6.indexOf(z77Var) : -1;
            if (indexOf >= 0) {
                int i5 = wu1Var.H0.N + indexOf;
                int M = pm.M(wu1Var.Qb ? 47.0f : 102.0f);
                int measuredHeight = ((getMeasuredHeight() - getPaddingBottom()) - ((int) wu1Var.Y9)) - M;
                int f7 = wu1Var.f7(z77Var, false);
                mr1 mr1Var = wu1Var.G0;
                if (f7 <= measuredHeight) {
                    mr1Var.h1(i5, 0, true);
                } else {
                    mr1Var.h1(i5, Math.max(pm.M(50.0f) + wu1Var.q7(z77Var), M), false);
                }
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (wu1Var.Nb != 0 && (jr1Var = wu1Var.E0) != null && (nt1Var = wu1Var.H0) != null && !nt1Var.R && !jr1Var.Z1) {
            hc2 V6 = wu1Var.V6();
            int i6 = wu1Var.Ob;
            if (V6 == null) {
                if (i6 != Integer.MIN_VALUE) {
                    wu1Var.jb();
                }
            } else if (i6 != Integer.MIN_VALUE) {
                int top = V6.getTop() - i6;
                if (top != 0) {
                    wu1Var.E0.scrollBy(0, top);
                }
            } else if (wu1Var.E0.getPaddingTop() > 0 && !wu1Var.Mb) {
                wu1Var.Ob = V6.getTop();
            }
        }
        int i7 = this.k3;
        int i8 = i3 - i;
        if (i7 != i8) {
            if (i7 != 0) {
                wu1Var.P7(false);
            }
            this.k3 = i8;
        }
        int measuredHeight2 = getMeasuredHeight();
        if (this.I3 != measuredHeight2) {
            this.H3 = true;
            lr1 lr1Var = wu1Var.F0;
            if (lr1Var != null) {
                lr1Var.g();
            }
            wu1Var.x9.a();
            this.H3 = false;
            this.I3 = measuredHeight2;
        }
        wu1Var.o6 = false;
        tt1 tt1Var = wu1Var.D9;
        if (tt1Var != null && tt1Var.w()) {
            wu1Var.D9.v();
        }
        wu1Var.X7();
        wu1Var.r8();
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        md2 md2Var;
        wu1 wu1Var = this.J3;
        zn0 zn0Var = wu1Var.Ld;
        tt1 tt1Var = wu1Var.D9;
        tt1Var.getClass();
        final byte b = 3;
        final byte b2 = 0;
        final byte b3 = 1;
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            pm.r(tt1Var.f0);
            tt1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            wu1Var.bb = true;
        }
        if (wu1Var.wa != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, wu1Var.wa / pm.M(110.0f));
            final byte b4 = 2;
            if (motionEvent.getAction() != 1 || min != 1.0f || (md2Var = wu1Var.ya) == null || md2Var.V) {
                md2 md2Var2 = wu1Var.ya;
                if (md2Var2 != null && md2Var2.V) {
                    long currentTimeMillis = System.currentTimeMillis();
                    md2 md2Var3 = wu1Var.ya;
                    if (currentTimeMillis - md2Var3.Y < 500 && md2Var3.Q) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        wu1Var.za = animatorSet;
                        if (wu1Var.ya != null) {
                            zn0Var.a(false, true);
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(wu1Var.wa, pm.M(111.0f));
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ir1
                            public final /* synthetic */ jr1 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b3;
                                jr1 jr1Var = this.b;
                                switch (b5) {
                                    case 0:
                                        wu1 wu1Var2 = jr1Var.J3;
                                        wu1Var2.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wu1Var2.E0.invalidate();
                                        break;
                                    case 1:
                                        wu1 wu1Var3 = jr1Var.J3;
                                        wu1Var3.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wu1Var3.E0.invalidate();
                                        break;
                                    case 2:
                                        wu1 wu1Var4 = jr1Var.J3;
                                        wu1Var4.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wu1Var4.E0.invalidate();
                                        break;
                                    default:
                                        wu1 wu1Var5 = jr1Var.J3;
                                        wu1Var5.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wu1Var5.E0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat.setDuration(400L);
                        ofFloat.setInterpolator(t43.f);
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(pm.M(111.0f), 0.0f);
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ir1
                            public final /* synthetic */ jr1 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b4;
                                jr1 jr1Var = this.b;
                                switch (b5) {
                                    case 0:
                                        wu1 wu1Var2 = jr1Var.J3;
                                        wu1Var2.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wu1Var2.E0.invalidate();
                                        break;
                                    case 1:
                                        wu1 wu1Var3 = jr1Var.J3;
                                        wu1Var3.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wu1Var3.E0.invalidate();
                                        break;
                                    case 2:
                                        wu1 wu1Var4 = jr1Var.J3;
                                        wu1Var4.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wu1Var4.E0.invalidate();
                                        break;
                                    default:
                                        wu1 wu1Var5 = jr1Var.J3;
                                        wu1Var5.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wu1Var5.E0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat2.setStartDelay(600L);
                        ofFloat2.setDuration(250L);
                        ofFloat2.setInterpolator(jb2.V);
                        animatorSet.playSequentially(ofFloat, ofFloat2);
                        animatorSet.start();
                    }
                }
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(wu1Var.wa, 0.0f);
                wu1Var.za = ofFloat3;
                if (wu1Var.ya != null) {
                    zn0Var.a(false, true);
                }
                ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ir1
                    public final /* synthetic */ jr1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b;
                        jr1 jr1Var = this.b;
                        switch (b5) {
                            case 0:
                                wu1 wu1Var2 = jr1Var.J3;
                                wu1Var2.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                wu1Var2.E0.invalidate();
                                break;
                            case 1:
                                wu1 wu1Var3 = jr1Var.J3;
                                wu1Var3.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                wu1Var3.E0.invalidate();
                                break;
                            case 2:
                                wu1 wu1Var4 = jr1Var.J3;
                                wu1Var4.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                wu1Var4.E0.invalidate();
                                break;
                            default:
                                wu1 wu1Var5 = jr1Var.J3;
                                wu1Var5.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                wu1Var5.E0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat3.setDuration(250L);
                ofFloat3.setInterpolator(jb2.V);
                ofFloat3.start();
            } else if (md2Var.O != 1.0f) {
                float f = wu1Var.wa;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, pm.M(8.0f) + f);
                wu1Var.za = ofFloat4;
                ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ir1
                    public final /* synthetic */ jr1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        jr1 jr1Var = this.b;
                        switch (b5) {
                            case 0:
                                wu1 wu1Var2 = jr1Var.J3;
                                wu1Var2.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                wu1Var2.E0.invalidate();
                                break;
                            case 1:
                                wu1 wu1Var3 = jr1Var.J3;
                                wu1Var3.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                wu1Var3.E0.invalidate();
                                break;
                            case 2:
                                wu1 wu1Var4 = jr1Var.J3;
                                wu1Var4.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                wu1Var4.E0.invalidate();
                                break;
                            default:
                                wu1 wu1Var5 = jr1Var.J3;
                                wu1Var5.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                wu1Var5.E0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat4.setDuration(200L);
                t43 t43Var = t43.f;
                ofFloat4.setInterpolator(t43Var);
                ofFloat4.start();
                final md2 md2Var4 = wu1Var.ya;
                ro1 ro1Var = new ro1(this, (byte) 7);
                AnimatorSet animatorSet2 = md2Var4.N;
                if (animatorSet2 != null) {
                    animatorSet2.removeAllListeners();
                    md2Var4.N.cancel();
                }
                md2Var4.c0 = ro1Var;
                md2Var4.N = new AnimatorSet();
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(md2Var4.O, 1.0f);
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: kd2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        md2 md2Var5 = md2Var4;
                        md2Var5.getClass();
                        switch (b5) {
                            case 0:
                                md2Var5.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                md2Var5.X.invalidate();
                                jr1 jr1Var = md2Var5.e0;
                                if (jr1Var != null) {
                                    jr1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                md2Var5.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                jr1 jr1Var2 = md2Var5.e0;
                                if (jr1Var2 != null) {
                                    jr1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(md2Var4.P, 0.0f);
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: kd2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b3;
                        md2 md2Var5 = md2Var4;
                        md2Var5.getClass();
                        switch (b5) {
                            case 0:
                                md2Var5.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                md2Var5.X.invalidate();
                                jr1 jr1Var = md2Var5.e0;
                                if (jr1Var != null) {
                                    jr1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                md2Var5.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                jr1 jr1Var2 = md2Var5.e0;
                                if (jr1Var2 != null) {
                                    jr1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                md2Var4.N.addListener(new hz0(md2Var4, (byte) 26));
                md2Var4.N.playTogether(ofFloat5, ofFloat6);
                md2Var4.N.setDuration(120L);
                md2Var4.N.setInterpolator(t43Var);
                md2Var4.N.start();
            } else {
                wu1Var.M4();
            }
        }
        if (!this.Z1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) wu1Var).actionBar;
            if (aVar.D() || wu1Var.m8()) {
                return onTouchEvent;
            }
            L1(motionEvent);
            if (wu1Var.L9 || wu1Var.H9 || onTouchEvent) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.J3.p9 != null) {
            return false;
        }
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        fq9 C4;
        bag bagVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.J3.E9;
        if (view != null) {
            if ((view instanceof hc2) && (C4 = ((hc2) view).C4()) != null && (bagVar = C4.j0) != null && C4.k0 && bagVar.w && !bagVar.E) {
                if (!bagVar.x) {
                    return;
                }
                if (!bagVar.y && (bagVar.L & 3) != 1) {
                    return;
                }
            }
            L1(null);
        }
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.H3) {
            return;
        }
        fv1 fv1Var = this.J3.ad;
        if (fv1Var.b != 0) {
            int childCount = fv1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                fv1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override // rb9
    public final void s1(View view, float f, float f2, boolean z) {
        u77 currentMessagesGroup;
        super.s1(view, f, f2, z);
        if (view instanceof hc2) {
            hc2 hc2Var = (hc2) view;
            z77 messageObject = hc2Var.getMessageObject();
            if (messageObject.W3() || messageObject.i3() || (currentMessagesGroup = hc2Var.getCurrentMessagesGroup()) == null) {
                return;
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (childAt != view && (childAt instanceof hc2)) {
                    hc2 hc2Var2 = (hc2) childAt;
                    if (hc2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                        hc2Var2.setPressed(z);
                    }
                }
            }
        }
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView
    public final void setItemAnimator(ac9 ac9Var) {
        if (this.Z1) {
            return;
        }
        super.setItemAnimator(ac9Var);
    }

    @Override // rb9, android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            wu1 wu1Var = this.J3;
            wu1Var.W7();
            wu1Var.Y7();
        }
    }
}
