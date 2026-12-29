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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class es1 extends uu1 {
    public final sza A3;
    public final pp4 B3;
    public final sza C3;
    public final pp4 D3;
    public final sza E3;
    public boolean F3;
    private Path G3;
    public boolean H3;
    public int I3;
    public final /* synthetic */ yv1 J3;
    public final xia j3;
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
    public final pp4 z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public es1(yv1 yv1Var, Context context, wv1 wv1Var) {
        super(yv1Var, context, wv1Var);
        this.J3 = yv1Var;
        this.j3 = new xia(yv1Var.Na);
        this.l3 = new ArrayList();
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new ArrayList();
        this.p3 = new ArrayList(10);
        this.x3 = 2000.0f;
        final byte b = 1;
        Paint paint = new Paint(1);
        this.y3 = paint;
        pp4 pp4Var = new pp4(0.0f);
        this.z3 = pp4Var;
        sza szaVar = new sza(pp4Var);
        szaVar.h = 0.0f;
        szaVar.g = 2000.0f;
        szaVar.m = oq1.k(0.0f, 1500.0f, 1.0f);
        final byte b2 = 0;
        szaVar.b(new gw3(this) { // from class: cs1
            public final /* synthetic */ es1 b;

            {
                this.b = this;
            }

            @Override // gw3
            public final void a(sza szaVar2, float f, float f2) {
                byte b3 = b2;
                es1 es1Var = this.b;
                switch (b3) {
                    case 0:
                        es1Var.invalidate();
                        break;
                    case 1:
                        es1Var.invalidate();
                        break;
                    default:
                        es1Var.invalidate();
                        break;
                }
            }
        });
        this.A3 = szaVar;
        pp4 pp4Var2 = new pp4(0.0f);
        this.B3 = pp4Var2;
        sza szaVar2 = new sza(pp4Var2);
        szaVar2.h = 0.0f;
        szaVar2.m = oq1.k(0.0f, 400.0f, 0.5f);
        szaVar2.b(new gw3(this) { // from class: cs1
            public final /* synthetic */ es1 b;

            {
                this.b = this;
            }

            @Override // gw3
            public final void a(sza szaVar22, float f, float f2) {
                byte b3 = b;
                es1 es1Var = this.b;
                switch (b3) {
                    case 0:
                        es1Var.invalidate();
                        break;
                    case 1:
                        es1Var.invalidate();
                        break;
                    default:
                        es1Var.invalidate();
                        break;
                }
            }
        });
        this.C3 = szaVar2;
        pp4 pp4Var3 = new pp4(0.0f);
        this.D3 = pp4Var3;
        sza szaVar3 = new sza(pp4Var3);
        szaVar3.h = 0.0f;
        szaVar3.m = oq1.k(0.0f, 200.0f, 1.0f);
        final byte b3 = 2;
        szaVar3.b(new gw3(this) { // from class: cs1
            public final /* synthetic */ es1 b;

            {
                this.b = this;
            }

            @Override // gw3
            public final void a(sza szaVar22, float f, float f2) {
                byte b32 = b3;
                es1 es1Var = this.b;
                switch (b32) {
                    case 0:
                        es1Var.invalidate();
                        break;
                    case 1:
                        es1Var.invalidate();
                        break;
                    default:
                        es1Var.invalidate();
                        break;
                }
            }
        });
        this.E3 = szaVar3;
        this.G3 = new Path();
        this.I3 = 0;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(nm.M(2.0f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x03f6, code lost:
    
        if (r2.d.size() != 1) goto L167;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I1(Canvas canvas, RectF rectF) {
        int i;
        yv1 yv1Var;
        float f;
        int i2;
        int i3;
        int i4;
        xb7 xb7Var;
        int i5;
        boolean z;
        int i6;
        xb7 currentMessagesGroup;
        boolean z2;
        xb7 xb7Var2;
        float f2;
        int i7;
        xb7 xb7Var3;
        es1 es1Var = this;
        Canvas canvas2 = canvas;
        int childCount = es1Var.getChildCount();
        xb7 xb7Var4 = null;
        int i8 = 0;
        while (true) {
            i = 8;
            yv1Var = es1Var.J3;
            if (i8 >= childCount) {
                f = 2.0f;
                i2 = 2;
                break;
            }
            f = 2.0f;
            View childAt = es1Var.getChildAt(i8);
            i2 = 2;
            if (childAt.getVisibility() != 4 && childAt.getVisibility() != 8 && !yv1Var.ib(childAt, rectF)) {
                if (childAt instanceof xd2) {
                    canvas2.save();
                    canvas2.translate(childAt.getX(), childAt.getY());
                    ((xd2) childAt).a(canvas2);
                    canvas2.restore();
                } else if (yv1Var.H0.n && (childAt instanceof as0)) {
                    float measuredHeight = ((((es1Var.getMeasuredHeight() - yv1Var.Y9) - yv1Var.kb) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + yv1Var.Y9;
                    if (!((as0) childAt).M && !yv1Var.E0.Z1) {
                        if (childAt.getTop() > measuredHeight) {
                            childAt.setTranslationY(measuredHeight - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else if (childAt instanceof baf) {
                    float measuredHeight2 = ((((es1Var.getMeasuredHeight() - yv1Var.Y9) - yv1Var.kb) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + yv1Var.Y9;
                    if (!((baf) childAt).T && !yv1Var.E0.Z1) {
                        if (childAt.getTop() > measuredHeight2) {
                            childAt.setTranslationY(measuredHeight2 - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else if (childAt instanceof pd2) {
                    pd2 pd2Var = (pd2) childAt;
                    xb7 currentMessagesGroup2 = pd2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 == null || currentMessagesGroup2 != xb7Var4) {
                        ub7 currentPosition = pd2Var.getCurrentPosition();
                        wa7 backgroundDrawable = pd2Var.getBackgroundDrawable();
                        z2 = true;
                        if ((backgroundDrawable.f || pd2Var.N2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                            boolean z3 = pd2Var.D6;
                            ule uleVar = es1Var.r2;
                            xia xiaVar = es1Var.j3;
                            if (z3 || pd2Var.E6) {
                                xb7Var2 = currentMessagesGroup2;
                                if (currentPosition == null) {
                                    Paint c = uleVar != null ? uleVar.c("paintChatMessageBackgroundSelected") : null;
                                    if (c == null) {
                                        c = yle.W0("paintChatMessageBackgroundSelected");
                                    }
                                    wv1 wv1Var = yv1Var.Na;
                                    boolean z4 = ((wv1Var != null && wv1Var.j) || c == null || apa.B0) ? false : true;
                                    if (z4) {
                                        f2 = 0.0f;
                                        xiaVar.c(es1Var.getMeasuredWidth(), yv1Var.q1.getBackgroundSizeY(), 0.0f, yv1Var.u7(pd2Var.getTranslationY()));
                                    } else {
                                        c = yle.Y1;
                                        c.setColor(apa.B0 ? yle.q1(0.83f, yle.u0(yle.sd, wv1Var)) : yle.u0(yle.sd, uleVar));
                                        f2 = 0.0f;
                                    }
                                    Paint paint = c;
                                    canvas2.save();
                                    canvas2.translate(f2, pd2Var.getTranslationY());
                                    if (z4) {
                                        RectF rectF2 = nm.P;
                                        rectF2.set(f2, pd2Var.getTop(), es1Var.getMeasuredWidth(), pd2Var.getBottom());
                                        canvas2.drawRect(rectF2, xiaVar.b(pd2Var.getAlpha() * pd2Var.getHighlightAlpha(), 3));
                                    } else {
                                        int alpha = paint.getAlpha();
                                        paint.setAlpha((int) (pd2Var.getAlpha() * pd2Var.getHighlightAlpha() * alpha));
                                        canvas2.drawRect(0.0f, pd2Var.getTop() - pd2Var.getCompactMessageSpacing(), es1Var.getMeasuredWidth(), pd2Var.getBottom(), paint);
                                        paint.setAlpha(alpha);
                                    }
                                    canvas2.restore();
                                }
                            } else {
                                int y = (int) pd2Var.getY();
                                canvas2.save();
                                if (currentPosition == null) {
                                    y -= pd2Var.getCompactMessageSpacing();
                                    i7 = pd2Var.getCompactMessageSpacing() + pd2Var.getMeasuredHeight();
                                    xb7Var2 = currentMessagesGroup2;
                                } else {
                                    int measuredHeight3 = pd2Var.getMeasuredHeight() + y;
                                    long j = 0;
                                    float f3 = 0.0f;
                                    float f4 = 0.0f;
                                    int i9 = 0;
                                    while (i9 < childCount) {
                                        View childAt2 = es1Var.getChildAt(i9);
                                        int i10 = i9;
                                        if (childAt2 instanceof pd2) {
                                            pd2 pd2Var2 = (pd2) childAt2;
                                            if (pd2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                                wa7 backgroundDrawable2 = pd2Var2.getBackgroundDrawable();
                                                xb7Var3 = currentMessagesGroup2;
                                                int min = Math.min(y, (int) pd2Var2.getY());
                                                int max = Math.max(measuredHeight3, pd2Var2.getMeasuredHeight() + ((int) pd2Var2.getY()));
                                                y = min;
                                                long j2 = backgroundDrawable2.l;
                                                if (j2 > j) {
                                                    float x = pd2Var2.getX() + backgroundDrawable2.h;
                                                    f4 = pd2Var2.getY() + backgroundDrawable2.i;
                                                    f3 = x;
                                                    j = j2;
                                                }
                                                measuredHeight3 = max;
                                                i9 = i10 + 1;
                                                currentMessagesGroup2 = xb7Var3;
                                            }
                                        }
                                        xb7Var3 = currentMessagesGroup2;
                                        i9 = i10 + 1;
                                        currentMessagesGroup2 = xb7Var3;
                                    }
                                    xb7Var2 = currentMessagesGroup2;
                                    backgroundDrawable.j = f3;
                                    backgroundDrawable.k = f4 - y;
                                    i7 = measuredHeight3 - y;
                                }
                                int i11 = y + i7;
                                canvas2.clipRect(0, y, es1Var.getMeasuredWidth(), i11);
                                Paint c2 = uleVar != null ? uleVar.c("paintChatMessageBackgroundSelected") : null;
                                if (c2 == null) {
                                    c2 = yle.W0("paintChatMessageBackgroundSelected");
                                }
                                wv1 wv1Var2 = yv1Var.Na;
                                if (wv1Var2 == null || wv1Var2.j || c2 == null || apa.B0) {
                                    backgroundDrawable.b = null;
                                    backgroundDrawable.a.setColor(apa.B0 ? yle.q1(0.83f, yle.u0(yle.sd, wv1Var2)) : yle.u0(yle.sd, uleVar));
                                } else {
                                    xiaVar.c(es1Var.getMeasuredWidth(), yv1Var.q1.getBackgroundSizeY(), 0.0f, yv1Var.u7(0.0f));
                                    backgroundDrawable.b = xiaVar.b(1.0f, 3);
                                }
                                backgroundDrawable.setBounds(0, y, es1Var.getMeasuredWidth(), i11);
                                backgroundDrawable.draw(canvas2);
                                canvas2.restore();
                            }
                        } else {
                            xb7Var2 = currentMessagesGroup2;
                        }
                        xb7Var4 = xb7Var2;
                    } else {
                        xb7Var2 = currentMessagesGroup2;
                        z2 = true;
                    }
                    if (yv1Var.i9 != pd2Var && xb7Var2 == null && pd2Var.M0()) {
                        canvas2.save();
                        canvas2.translate(pd2Var.getX(), pd2Var.getY() + pd2Var.getPaddingTop());
                        if (pd2Var.getScaleX() != 1.0f) {
                            canvas2.scale(pd2Var.getScaleX(), pd2Var.getScaleY(), pd2Var.getPivotX(), pd2Var.getHeight() >> 1);
                        }
                        pd2Var.N0(canvas2, z2, false);
                        canvas2.restore();
                    }
                } else if (childAt instanceof pm1) {
                    pm1 pm1Var = (pm1) childAt;
                    if (pm1Var.W()) {
                        canvas2.save();
                        canvas2.translate(pm1Var.getX(), pm1Var.getY() + pm1Var.getPaddingTop());
                        canvas2.scale(pm1Var.getScaleX(), pm1Var.getScaleY(), pm1Var.getMeasuredWidth() / 2.0f, pm1Var.getMeasuredHeight() / 2.0f);
                        canvas2.translate(yv1Var.x7() / 2.0f, 0.0f);
                        pm1Var.D(canvas2, true);
                        pm1Var.L(canvas2, true);
                        canvas2.restore();
                    }
                }
            }
            i8++;
        }
        View view = yv1Var.i9;
        xb7 currentMessagesGroup3 = view instanceof pd2 ? ((pd2) view).getCurrentMessagesGroup() : null;
        int i12 = 0;
        while (i12 < 3) {
            ArrayList arrayList = es1Var.p3;
            arrayList.clear();
            if (i12 != i2 || yv1Var.E0.Z1) {
                int i13 = 0;
                while (i13 < childCount) {
                    View childAt3 = yv1Var.E0.getChildAt(i13);
                    if (childAt3 instanceof pd2) {
                        pd2 pd2Var3 = (pd2) childAt3;
                        if (childAt3.getY() <= yv1Var.E0.getHeight() && childAt3.getY() + childAt3.getHeight() >= 0.0f && pd2Var3.getVisibility() != i && (currentMessagesGroup = pd2Var3.getCurrentMessagesGroup()) != null) {
                            wb7 wb7Var = currentMessagesGroup.m;
                            int i14 = i12 == 0 ? 1 : 1;
                            if ((i12 != i14 || wb7Var.i) && ((i12 != 0 || !pd2Var3.getMessageObject().Z) && (i12 != 1 || pd2Var3.getMessageObject().Z))) {
                                boolean z5 = pd2Var3.lb;
                                if (i12 != 2 ? !z5 : z5) {
                                    if (!arrayList.contains(currentMessagesGroup)) {
                                        wb7Var.a = 0;
                                        wb7Var.b = 0;
                                        wb7Var.c = 0;
                                        wb7Var.d = 0;
                                        wb7Var.l = false;
                                        wb7Var.k = false;
                                        wb7Var.m = pd2Var3;
                                        arrayList.add(currentMessagesGroup);
                                    }
                                    wb7Var.k = pd2Var3.Y2();
                                    wb7Var.l = pd2Var3.X2();
                                    int backgroundDrawableLeft = pd2Var3.getBackgroundDrawableLeft() + pd2Var3.getLeft();
                                    int backgroundDrawableRight = pd2Var3.getBackgroundDrawableRight() + pd2Var3.getLeft();
                                    int backgroundDrawableTop = pd2Var3.getBackgroundDrawableTop() + pd2Var3.getPaddingTop() + pd2Var3.getTop();
                                    int backgroundDrawableBottom = pd2Var3.getBackgroundDrawableBottom() + pd2Var3.getPaddingTop() + pd2Var3.getTop();
                                    i6 = i;
                                    if ((pd2Var3.getCurrentPosition().l & 4) == 0) {
                                        backgroundDrawableTop -= nm.M(10.0f);
                                    }
                                    int i15 = backgroundDrawableTop;
                                    if ((pd2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = nm.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    int i16 = backgroundDrawableBottom;
                                    if (pd2Var3.lb) {
                                        wb7Var.m = pd2Var3;
                                    }
                                    int i17 = wb7Var.b;
                                    if (i17 == 0 || i15 < i17) {
                                        wb7Var.b = i15;
                                    }
                                    int i18 = wb7Var.d;
                                    if (i18 == 0 || i16 > i18) {
                                        wb7Var.d = i16;
                                    }
                                    int i19 = wb7Var.a;
                                    if (i19 == 0 || backgroundDrawableLeft < i19) {
                                        wb7Var.a = backgroundDrawableLeft;
                                    }
                                    int i20 = wb7Var.c;
                                    if (i20 == 0 || backgroundDrawableRight > i20) {
                                        wb7Var.c = backgroundDrawableRight;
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
                    xb7 xb7Var5 = (xb7) arrayList.get(i21);
                    wb7 wb7Var2 = xb7Var5.m;
                    ArrayList arrayList2 = xb7Var5.d;
                    float a2 = wb7Var2.m.a2(true);
                    float f5 = wb7Var2.a + a2 + wb7Var2.e;
                    float f6 = wb7Var2.b + wb7Var2.f;
                    float f7 = wb7Var2.g + wb7Var2.c + a2;
                    float f8 = wb7Var2.d + wb7Var2.h;
                    if (!wb7Var2.j) {
                        f6 += wb7Var2.m.getTranslationY();
                        f8 += wb7Var2.m.getTranslationY();
                    }
                    float f9 = f6;
                    if (f8 > nm.M(20.0f) + yv1Var.E0.getMeasuredHeight()) {
                        f8 = nm.M(20.0f) + yv1Var.E0.getMeasuredHeight();
                    }
                    boolean z6 = (wb7Var2.m.getScaleX() == 1.0f && wb7Var2.m.getScaleY() == 1.0f) ? false : true;
                    if (z6) {
                        canvas2.save();
                        i4 = i21;
                        xb7Var = xb7Var5;
                        float f10 = f;
                        i5 = i12;
                        canvas2.scale(wb7Var2.m.getScaleX(), wb7Var2.m.getScaleY(), oq1.x(f7, f5, f10, f5), oq1.x(f8, f9, f10, f9));
                    } else {
                        i4 = i21;
                        xb7Var = xb7Var5;
                        i5 = i12;
                    }
                    int size = arrayList2.size();
                    int i22 = 0;
                    while (true) {
                        if (i22 >= size) {
                            z = true;
                            break;
                        }
                        dc7 dc7Var = (dc7) arrayList2.get(i22);
                        int i23 = i22;
                        if (yv1Var.t6[dc7.E0(dc7Var.k) == yv1Var.q6 ? (char) 0 : (char) 1].indexOfKey(dc7Var.j1()) < 0) {
                            z = false;
                            break;
                        }
                        i22 = i23 + 1;
                    }
                    float f11 = f8;
                    yv1 yv1Var2 = yv1Var;
                    xb7 xb7Var6 = xb7Var;
                    wb7Var2.m.L0(canvas, (int) f5, (int) f9, (int) f7, (int) f8, wb7Var2.k, wb7Var2.l, z, 0);
                    if (xb7Var6 != currentMessagesGroup3) {
                        wb7Var2.m = null;
                    }
                    wb7Var2.o = xb7Var6.c;
                    if (z6) {
                        canvas.restore();
                        for (int i24 = 0; i24 < childCount; i24++) {
                            View childAt4 = yv1Var2.E0.getChildAt(i24);
                            if (childAt4 instanceof pd2) {
                                pd2 pd2Var4 = (pd2) childAt4;
                                if (pd2Var4.getCurrentMessagesGroup() == xb7Var6) {
                                    int left = pd2Var4.getLeft();
                                    int top = pd2Var4.getTop();
                                    childAt4.setPivotX(((f7 - f5) / 2.0f) + (f5 - left));
                                    childAt4.setPivotY(((f11 - f9) / 2.0f) + (f9 - top));
                                }
                            }
                        }
                    }
                    canvas2 = canvas;
                    i21 = i4 + 1;
                    yv1Var = yv1Var2;
                    i12 = i5;
                    f = 2.0f;
                }
            } else {
                i3 = i;
            }
            i12++;
            es1Var = this;
            canvas2 = canvas;
            yv1Var = yv1Var;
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
        yv1 yv1Var = this.J3;
        boolean z = 1;
        boolean z2 = false;
        if (size > 0) {
            for (int i = 0; i < size; i++) {
                pd2 pd2Var = (pd2) arrayList2.get(i);
                if (!yv1Var.ib(pd2Var, rectF)) {
                    canvas.save();
                    canvas.translate(pd2Var.a2(false) + pd2Var.getLeft(), pd2Var.getY() + pd2Var.getPaddingTop());
                    pd2Var.D1(pd2Var.a() ? pd2Var.getAlpha() : 1.0f, canvas, true);
                    canvas.restore();
                }
            }
            arrayList2.clear();
        }
        ArrayList arrayList3 = this.m3;
        int size2 = arrayList3.size();
        if (size2 > 0) {
            for (int i2 = 0; i2 < size2; i2++) {
                pd2 pd2Var2 = (pd2) arrayList3.get(i2);
                if (!yv1Var.ib(pd2Var2, rectF)) {
                    float a2 = pd2Var2.a2(false) + pd2Var2.getLeft();
                    float y = pd2Var2.getY() + pd2Var2.getPaddingTop();
                    float alpha = pd2Var2.a() ? pd2Var2.getAlpha() : 1.0f;
                    canvas.save();
                    canvas.translate(a2, y);
                    pd2Var2.setInvalidatesParent(true);
                    pd2Var2.j1(canvas, alpha);
                    pd2Var2.setInvalidatesParent(false);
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
                pd2 pd2Var3 = (pd2) arrayList4.get(i3);
                if (yv1Var.ib(pd2Var3, rectF)) {
                    arrayList = arrayList4;
                } else {
                    boolean z3 = (pd2Var3.getCurrentPosition() == null || (pd2Var3.getCurrentPosition().l & z) != 0) ? z2 : z;
                    float alpha2 = pd2Var3.a() ? pd2Var3.getAlpha() : 1.0f;
                    float a22 = pd2Var3.a2(z2) + pd2Var3.getLeft();
                    float y2 = pd2Var3.getY() + pd2Var3.getPaddingTop();
                    canvas.save();
                    xb7 currentMessagesGroup = pd2Var3.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        wb7 wb7Var = currentMessagesGroup.m;
                        if (wb7Var.j) {
                            float a23 = pd2Var3.a2(z);
                            float f4 = wb7Var.a + a23 + wb7Var.e;
                            arrayList = arrayList4;
                            float f5 = wb7Var.b + wb7Var.f;
                            float f6 = wb7Var.c + a23 + wb7Var.g;
                            float f7 = wb7Var.d + wb7Var.h;
                            if (yv1.c8(pd2Var3)) {
                                f3 = nm.M(8.0f) + getMeasuredWidth();
                                f4 = 0.0f;
                            } else {
                                f3 = f6;
                            }
                            if (!wb7Var.j) {
                                f5 += pd2Var3.getTranslationY();
                                f7 += pd2Var3.getTranslationY();
                            }
                            if (pd2Var3.E2()) {
                                canvas.clipRect(0.0f, f5 + nm.M(8.0f), getMeasuredWidth(), f7 - nm.M(8.0f));
                            } else {
                                canvas.clipRect(f4 + nm.M(8.0f), f5 + nm.M(8.0f), f3 - nm.M(8.0f), f7 - nm.M(8.0f));
                            }
                            if (pd2Var3.getTransitionParams().w0) {
                                canvas.translate(a22, y2);
                                pd2Var3.setInvalidatesParent(true);
                                pd2Var3.R0(alpha2, canvas, z3);
                                pd2Var3.setInvalidatesParent(false);
                            }
                            canvas.restore();
                        }
                    }
                    arrayList = arrayList4;
                    if (pd2Var3.getTransitionParams().w0) {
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
                pd2 pd2Var4 = (pd2) arrayList5.get(i4);
                if (!yv1Var.ib(pd2Var4, rectF)) {
                    boolean z4 = pd2Var4.getCurrentPosition() != null && (pd2Var4.getCurrentPosition().l & 1) == 0;
                    float alpha3 = pd2Var4.a() ? pd2Var4.getAlpha() : 1.0f;
                    float a24 = pd2Var4.a2(false) + pd2Var4.getLeft();
                    float y3 = pd2Var4.getY() + pd2Var4.getPaddingTop();
                    canvas.save();
                    xb7 currentMessagesGroup2 = pd2Var4.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 != null) {
                        wb7 wb7Var2 = currentMessagesGroup2.m;
                        if (wb7Var2.j) {
                            float a25 = pd2Var4.a2(true);
                            float f8 = wb7Var2.a + a25 + wb7Var2.e;
                            float f9 = wb7Var2.b + wb7Var2.f;
                            float f10 = wb7Var2.c + a25 + wb7Var2.g;
                            float f11 = wb7Var2.d + wb7Var2.h;
                            if (yv1.c8(pd2Var4)) {
                                f2 = nm.M(f) + getMeasuredWidth();
                                f8 = 0.0f;
                            } else {
                                f2 = f10;
                            }
                            if (!wb7Var2.j) {
                                f9 += pd2Var4.getTranslationY();
                                f11 += pd2Var4.getTranslationY();
                            }
                            if (pd2Var4.E2()) {
                                canvas.clipRect(0.0f, f9 + nm.M(f), getMeasuredWidth(), f11 - nm.M(f));
                            } else {
                                canvas.clipRect(f8 + nm.M(f), f9 + nm.M(f), f2 - nm.M(f), f11 - nm.M(f));
                            }
                        }
                    }
                    if (!z4 && pd2Var4.getTransitionParams().w0) {
                        canvas.translate(a24, y3);
                        pd2Var4.setInvalidatesParent(true);
                        pd2Var4.s1(canvas, alpha3, null);
                        pd2Var4.W0(canvas, alpha3);
                        pd2Var4.setInvalidatesParent(false);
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
        yv1 yv1Var = this.J3;
        if (!z || (velocityTracker = yv1Var.K9) == null) {
            f = 0.0f;
        } else {
            velocityTracker.computeCurrentVelocity(1000);
            f = yv1Var.K9.getXVelocity();
        }
        VelocityTracker velocityTracker2 = yv1Var.K9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            yv1Var.K9 = null;
        }
        yv1Var.H9 = false;
        yv1Var.G0.R = true;
        rye ryeVar = yv1Var.r0;
        if (ryeVar != null) {
            ryeVar.settle(f);
        }
    }

    public final void L1(MotionEvent motionEvent) {
        bxb bxbVar;
        xb7 d7;
        dc7 dc7Var;
        boolean z;
        ArrayList arrayList;
        bxb bxbVar2;
        boolean z2;
        yv1 yv1Var = this.J3;
        if (motionEvent != null) {
            yv1Var.W4 = true;
        }
        if (yv1Var.v8() && yv1Var.E9 == null) {
            if (motionEvent == null) {
                if (yv1Var.H9) {
                    K1(false);
                }
                yv1Var.G9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) yv1Var).inPreviewMode;
                    boolean z3 = (z2 || yv1Var.J7() || motionEvent.getX() < ((float) getMeasuredWidth()) * 0.55f) ? false : true;
                    yv1Var.G9 = z3;
                    if (z3) {
                        yv1Var.H9 = false;
                        yv1Var.I9 = motionEvent.getX();
                        yv1Var.J9 = motionEvent.getY();
                        VelocityTracker velocityTracker = yv1Var.K9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        yv1Var.K9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                    yv1Var.H9 = false;
                } else if (yv1Var.G9 || yv1Var.H9) {
                    if (actionMasked != 2) {
                        if (actionMasked == 1 || actionMasked == 3) {
                            if (yv1Var.H9) {
                                VelocityTracker velocityTracker2 = yv1Var.K9;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.addMovement(motionEvent);
                                }
                                K1(actionMasked == 1);
                            }
                            yv1Var.G9 = false;
                            return;
                        }
                        return;
                    }
                    VelocityTracker velocityTracker3 = yv1Var.K9;
                    if (velocityTracker3 != null) {
                        velocityTracker3.addMovement(motionEvent);
                    }
                    float x = motionEvent.getX() - yv1Var.I9;
                    float abs = Math.abs(motionEvent.getY() - yv1Var.J9);
                    if (!yv1Var.G9 || yv1Var.H9 || getScrollState() != 0 || x > (-nm.d1(true, 0.4f)) || Math.abs(x) / 3.0f <= abs || yv1Var.K6() == null) {
                        if (yv1Var.H9) {
                            yv1Var.r0.setProgress((-(motionEvent.getX() - yv1Var.I9)) / yv1Var.r0.getContentWidth());
                            return;
                        }
                        return;
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    super.onInterceptTouchEvent(obtain2);
                    obtain2.recycle();
                    yv1Var.G0.R = false;
                    yv1Var.G9 = false;
                    yv1Var.H9 = true;
                    yv1Var.I9 = motionEvent.getX();
                    rye ryeVar = yv1Var.r0;
                    ValueAnimator valueAnimator = ryeVar.N;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        ryeVar.N = null;
                    }
                    nm.x1(yv1Var.q1);
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        return;
                    }
                    return;
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !yv1Var.L9 && !yv1Var.F9 && yv1Var.E9 == null) {
            z = ((e) yv1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof pd2)) {
                    if (!(pressedChildView instanceof xh2)) {
                        return;
                    }
                    xh2 xh2Var = (xh2) pressedChildView;
                    float x2 = motionEvent.getX() - pressedChildView.getX();
                    float y = motionEvent.getY() - pressedChildView.getY();
                    if (!xh2Var.m0()) {
                        return;
                    }
                    aqf aqfVar = xh2Var.H0;
                    float f = (x2 - xh2Var.C0) - (xh2Var.M / 2.0f);
                    float paddingTop = (y - xh2Var.D0) - xh2Var.getPaddingTop();
                    zpf zpfVar = aqfVar.m;
                    if (zpfVar != null && zpfVar.n && aqfVar.w.contains((int) f, (int) paddingTop)) {
                        return;
                    }
                }
                if (yv1Var.E9 != null) {
                    yv1Var.Sc(0.0f);
                }
                yv1Var.E9 = pressedChildView;
                dc7 a = vzg.a(pressedChildView);
                boolean V4 = yv1Var.V4(a);
                int i = yv1Var.k4;
                if ((i != 0 && i != 5 && i != 8 && (i != 3 || yv1Var.w4 != yv1Var.getUserConfig().e())) || (((arrayList = yv1Var.t4) != null && arrayList.contains(a)) || ((yv1Var.j7(a) == 1 && (dc7.E0(a.k) == yv1Var.i7 || a.C5())) || ((yv1Var.h == null && a.j1() < 0) || (((bxbVar2 = yv1Var.e) != null && qe2.c0(bxbVar2) && !V4) || yv1Var.J7() || (dc7.q3(a.k) && a.b4())))))) {
                    yv1Var.Sc(0.0f);
                    yv1Var.E9 = null;
                    return;
                } else {
                    this.s3 = motionEvent.getPointerId(0);
                    yv1Var.F9 = true;
                    this.q3 = (int) motionEvent.getX();
                    this.r3 = (int) motionEvent.getY();
                    return;
                }
            }
        }
        if (yv1Var.E9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.s3) {
            int max = Math.max(nm.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.q3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.r3);
            if (getScrollState() == 0 && yv1Var.F9 && !yv1Var.L9 && max <= (-nm.d1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                yv1Var.E9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                yv1Var.G0.R = false;
                yv1Var.F9 = false;
                yv1Var.L9 = true;
                this.q3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            }
            if (yv1Var.L9) {
                if (Math.abs(max) < nm.M(50.0f)) {
                    this.w3 = false;
                } else if (!this.w3) {
                    try {
                        performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    this.w3 = true;
                }
                float f2 = max;
                yv1Var.Sc(f2);
                dc7 a2 = vzg.a(yv1Var.E9);
                if (a2 != null && (a2.u4() || dc7.Z4(a2.k))) {
                    yv1Var.Qd(false, false);
                }
                View view = yv1Var.E9;
                if (view instanceof pd2) {
                    M1((pd2) view, f2);
                }
                invalidate();
                return;
            }
            return;
        }
        if (yv1Var.E9 != null) {
            if (motionEvent != null) {
                if (motionEvent.getPointerId(0) != this.s3) {
                    return;
                }
                if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1 && motionEvent.getAction() != 6) {
                    return;
                }
            }
            if (motionEvent != null && motionEvent.getAction() != 3) {
                View view2 = yv1Var.E9;
                if (Math.abs(view2 instanceof pd2 ? ((pd2) view2).a2(false) : view2 instanceof xh2 ? ((xh2) view2).getWalletSlidingOffset() : 0.0f) >= nm.M(50.0f)) {
                    dc7 a3 = vzg.a(yv1Var.E9);
                    boolean V42 = yv1Var.V4(a3);
                    xs1 xs1Var = yv1Var.h1;
                    if ((xs1Var == null || xs1Var.getVisibility() != 0 || ((yv1Var.b1 && V42) || a3.Y1)) && ((bxbVar = yv1Var.e) == null || ((!qe2.r0(bxbVar) || yv1Var.u8()) && ((!qe2.T(yv1Var.e) || qe2.w(5, yv1Var.e) || yv1Var.e.megagroup) && qe2.n(yv1Var.e))))) {
                        yv1Var.uc(vzg.a(yv1Var.E9));
                    } else {
                        if (a3.h1() != 0 && (d7 = yv1Var.d7(a3.h1())) != null && (dc7Var = d7.h) != null) {
                            a3 = dc7Var;
                        }
                        yv1Var.K5 = a3;
                        Bundle k = sh4.k(3, "onlySelect", "dialogsType", true);
                        k.putBoolean("quote", true);
                        k.putBoolean("reply_to", true);
                        yv1Var.hb(k, a3);
                        k.putInt("messagesCount", 1);
                        k.putBoolean("canSelectTopics", true);
                        an3 an3Var = new an3(k);
                        an3Var.H2 = yv1Var;
                        yv1Var.presentFragment(an3Var);
                    }
                }
            }
            View view3 = yv1Var.E9;
            float slidingOffsetX = view3 instanceof pd2 ? ((pd2) view3).getSlidingOffsetX() : view3 instanceof xh2 ? ((xh2) view3).getWalletSlidingOffset() : 0.0f;
            this.v3 = slidingOffsetX;
            if (slidingOffsetX == 0.0f) {
                yv1Var.E9 = null;
            }
            this.t3 = System.currentTimeMillis();
            this.u3 = 0.0f;
            invalidate();
            yv1Var.F9 = false;
            yv1Var.L9 = false;
            yv1Var.G0.R = true;
        }
    }

    @Override // ch9
    public final boolean M0(View view) {
        return (view.getVisibility() == 4 || view.getVisibility() == 8) ? false : true;
    }

    public final void M1(pd2 pd2Var, float f) {
        xb7 currentMessagesGroup = pd2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != pd2Var && (childAt instanceof pd2)) {
                pd2 pd2Var2 = (pd2) childAt;
                if (pd2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    pd2Var2.setSlidingOffset(f);
                    pd2Var2.invalidate();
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

    @Override // ch9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        yv1 yv1Var = this.J3;
        yv1Var.R8 = null;
        canvas.save();
        this.I1.setEmpty();
        if (yv1Var.wa != 0.0f) {
            int save = canvas.save();
            float measuredHeight = (-yv1Var.wa) - (yv1Var.Da != 0.0f ? (yv1Var.E0.getMeasuredHeight() - yv1Var.wa) * yv1Var.Da : 0.0f);
            yv1Var.ib = measuredHeight;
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
        throw new UnsupportedOperationException("Method not decompiled: es1.draw(android.graphics.Canvas):void");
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
    /* JADX WARN: Type inference failed for: r0v45, types: [er5] */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v53, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v54, types: [er5] */
    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        pd2 pd2Var;
        boolean z;
        int i;
        pd2 pd2Var2;
        pm1 pm1Var;
        int i2;
        xb7 xb7Var;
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
        xb7 xb7Var2;
        ?? r0;
        int b2;
        int i3;
        float x;
        float y;
        int i4;
        byte b3;
        dc7 dc7Var;
        yv1 yv1Var = this.J3;
        if (yv1Var.r8()) {
            invalidate();
        }
        boolean z8 = view == yv1Var.i9;
        if (view instanceof pd2) {
            pd2Var = (pd2) view;
            z = pd2Var.Vb.x0;
        } else {
            pd2Var = null;
            z = false;
        }
        if (((view.getY() > getMeasuredHeight() || view.getY() + view.getMeasuredHeight() < 0.0f) && !z) || view.getVisibility() == 4 || view.getVisibility() == 8) {
            z8 = true;
        }
        if (view instanceof pd2) {
            pd2Var2 = (pd2) view;
            if (yv1Var.K6.contains(pd2Var2)) {
                z8 = true;
            }
            ub7 currentPosition = pd2Var2.getCurrentPosition();
            xb7Var = pd2Var2.getCurrentMessagesGroup();
            if (currentPosition != null) {
                int i5 = currentPosition.e;
                int i6 = currentPosition.i;
                if (i5 != i6 && i6 == 1000 && currentPosition.m == null && xb7Var.b) {
                    i = pd2Var2.getBackgroundDrawableLeft();
                    i4 = 0;
                    b3 = pd2Var2.P1;
                    if (b3 != 7) {
                    }
                    yv1Var.R8 = pd2Var2;
                    if (!z8) {
                    }
                    if (z8) {
                    }
                    i2 = i4;
                    pm1Var = null;
                } else if (currentPosition.m != null) {
                    i4 = view.getBottom() - nm.M((pd2Var2.X2() ? 1 : 0) + 1);
                    i = 0;
                    b3 = pd2Var2.P1;
                    if ((b3 != 7 || b3 == 4) && (dc7Var = pd2Var2.W5) != null && dc7Var.D != 5 && MediaController.x().H(pd2Var2.W5)) {
                        yv1Var.R8 = pd2Var2;
                    }
                    if (!z8) {
                        View view2 = yv1Var.i9;
                        if (view2 instanceof pd2) {
                            pd2 pd2Var3 = (pd2) view2;
                            if (pd2Var3.getCurrentMessagesGroup() != null && pd2Var3.getCurrentMessagesGroup() == xb7Var) {
                                z8 = true;
                            }
                        }
                    }
                    if (z8) {
                        pd2Var2.getPhotoImage().getClass();
                    }
                    i2 = i4;
                    pm1Var = null;
                }
            }
            i = 0;
            i4 = 0;
            b3 = pd2Var2.P1;
            if (b3 != 7) {
            }
            yv1Var.R8 = pd2Var2;
            if (!z8) {
            }
            if (z8) {
            }
            i2 = i4;
            pm1Var = null;
        } else {
            if (view instanceof pm1) {
                pm1Var = (pm1) view;
                i = 0;
                pd2Var2 = null;
            } else {
                i = 0;
                pd2Var2 = null;
                pm1Var = null;
            }
            i2 = 0;
            xb7Var = null;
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
            boolean z9 = (pd2Var2 == null || pd2Var2.Vb.y1 || xb7Var == null || !xb7Var.m.j) ? false : true;
            if (z9) {
                canvas.save();
                float a2 = pd2Var2.a2(true);
                wb7 wb7Var = xb7Var.m;
                z2 = true;
                float f6 = wb7Var.a + a2 + wb7Var.e;
                float f7 = wb7Var.b + wb7Var.f;
                float f8 = wb7Var.c + a2;
                f = 0.0f;
                float f9 = f8 + wb7Var.g;
                float f10 = wb7Var.d + wb7Var.h;
                if (yv1.c8(pd2Var2)) {
                    f9 = nm.M(8.0f) + getMeasuredWidth();
                    f6 = 0.0f;
                }
                canvas.clipRect(f6 + nm.M(4.0f), f7 + nm.M(4.0f), f9 - nm.M(4.0f), f10 - nm.M(4.0f));
            } else {
                z2 = true;
                f = 0.0f;
            }
            if (pd2Var2 != null) {
                wd2 wd2Var = pd2Var2.Vb;
                if (wd2Var.y1) {
                    canvas.save();
                    canvas.translate(pd2Var2.getX(), pd2Var2.getY());
                    pd2Var2.f1(canvas);
                    canvas.restore();
                    z3 = wd2Var.h;
                } else if (z9) {
                    z3 = super.drawChild(canvas, view, j);
                }
                if (z9) {
                    canvas.restore();
                }
                if (pd2Var2 == null && pd2Var2.v2()) {
                    canvas.save();
                    canvas.translate(pd2Var2.getX(), pd2Var2.getPaddingTopAnimated() + pd2Var2.getY());
                    pd2Var2.k1(canvas);
                    canvas.restore();
                } else if (pm1Var != null) {
                    canvas.save();
                    canvas.translate(pm1Var.getX(), pm1Var.getY());
                    pm1Var.K(canvas);
                    canvas.restore();
                }
            }
            z3 = super.drawChild(canvas, view, j);
            if (z9) {
            }
            if (pd2Var2 == null) {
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
        if (pd2Var2 != null) {
            pd2Var2.T0(canvas);
        }
        if (view.getTranslationY() != f2) {
            canvas.restore();
        }
        if (view.getTranslationY() != f2) {
            canvas.save();
            canvas.translate(f2, view.getTranslationY());
        }
        if (pd2Var2 != null) {
            dc7 messageObject = pd2Var2.getMessageObject();
            ub7 currentPosition2 = pd2Var2.getCurrentPosition();
            if (!z8) {
                if (currentPosition2 != null) {
                    if (!currentPosition2.h) {
                        if (currentPosition2.a == 0) {
                        }
                        if (currentPosition2 == null || pd2Var2.getTransitionParams().D0 || pd2Var2.getTransitionParams().x0) {
                            if (currentPosition2 != null || (currentPosition2.l & pd2Var2.z()) != 0) {
                                this.n3.add(pd2Var2);
                            }
                            if (currentPosition2 != null) {
                                int i7 = currentPosition2.l;
                                if ((i7 & 8) != 0) {
                                }
                            }
                            this.o3.add(pd2Var2);
                        }
                        if (yv1Var.Q8 != null && ((messageObject.u4() || dc7.Z4(messageObject.k)) && !messageObject.h5() && MediaController.x().H(messageObject))) {
                            ImageReceiver photoImage = pd2Var2.getPhotoImage();
                            x = pd2Var2.getX() + photoImage.O0;
                            y = (yv1Var.E0.getY() + ((pd2Var2.getY() + pd2Var2.getPaddingTop()) + photoImage.P0)) - yv1Var.Q8.getTop();
                            if (yv1Var.Q8.getTranslationX() == x || yv1Var.Q8.getTranslationY() != y) {
                                yv1Var.Q8.setTranslationX(x);
                                yv1Var.Q8.setTranslationY(y);
                                yv1Var.fragmentView.invalidate();
                                yv1Var.Q8.invalidate();
                            }
                        }
                    }
                }
                if (currentPosition2 == null || currentPosition2.h) {
                    this.l3.add(pd2Var2);
                }
                if ((currentPosition2 == null || (currentPosition2.a == 0 && currentPosition2.c == 0)) && pd2Var2.u2()) {
                    this.m3.add(pd2Var2);
                }
                if (currentPosition2 == null) {
                }
                if (currentPosition2 != null) {
                }
                this.n3.add(pd2Var2);
                if (currentPosition2 != null) {
                }
                this.o3.add(pd2Var2);
                if (yv1Var.Q8 != null) {
                    ImageReceiver photoImage2 = pd2Var2.getPhotoImage();
                    x = pd2Var2.getX() + photoImage2.O0;
                    y = (yv1Var.E0.getY() + ((pd2Var2.getY() + pd2Var2.getPaddingTop()) + photoImage2.P0)) - yv1Var.Q8.getTop();
                    if (yv1Var.Q8.getTranslationX() == x) {
                    }
                    yv1Var.Q8.setTranslationX(x);
                    yv1Var.Q8.setTranslationY(y);
                    yv1Var.fragmentView.invalidate();
                    yv1Var.Q8.invalidate();
                }
            }
        }
        if (pd2Var != null) {
            dc7 messageObject2 = pd2Var.getMessageObject();
            ub7 currentPosition3 = pd2Var.getCurrentPosition();
            ImageReceiver avatarImage = pd2Var.getAvatarImage();
            if (avatarImage != null && yv1Var.w7() < 1.0f) {
                xb7 D7 = yv1Var.D7(messageObject2);
                if (!pd2Var.getMessageObject().Z) {
                    yv1Var.E0.getClass();
                    if (RecyclerView.U(view) != -1) {
                        z5 = z2;
                        z6 = (!yv1Var.E0.Z1 || (D7 != null && D7.m.j)) ? z2 : false;
                        paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                        if (pd2Var.l()) {
                            if (pd2Var.lb) {
                                b2 = ((SparseArray) yv1Var.x9.j).indexOfValue(view);
                                if (b2 >= 0) {
                                    b2 = ((SparseArray) yv1Var.x9.j).keyAt(b2);
                                }
                            } else {
                                b2 = yv1Var.E0.W(view).b();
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
                                                if (((ub7) arrayList.get(i8)).c > currentPosition3.d) {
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
                                        if (pd2Var.lb) {
                                            if (yv1Var.E0.N(i3) != null) {
                                                if (view.getTranslationY() != 0.0f) {
                                                    canvas.restore();
                                                }
                                                avatarImage.t0(false, false);
                                                return z4;
                                            }
                                        } else if (((View) ((SparseArray) yv1Var.x9.j).get(i3)) != null) {
                                            if (view.getTranslationY() != 0.0f) {
                                                canvas.restore();
                                            }
                                            avatarImage.t0(false, false);
                                            return z4;
                                        }
                                        checkBoxTranslation = pd2Var.getCheckBoxTranslation() + pd2Var.getSlidingOffsetX();
                                        layoutHeight = (int) (pd2Var2.getLayoutHeight() + pd2Var2.getTransitionParams().j0 + ((int) (pd2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                        int measuredHeight = yv1Var.E0.getMeasuredHeight() - yv1Var.E0.getPaddingBottom();
                                        boolean z10 = ((!pd2Var.q1 || pd2Var.r1) && checkBoxTranslation == 0.0f) ? z2 : false;
                                        if (!pd2Var.Z2() || pd2Var.getTransitionParams().n2) {
                                            if (pd2Var.getTransitionParams().n2) {
                                                float f11 = pd2Var.getTransitionParams().N1;
                                                if (!pd2Var.Z2()) {
                                                    f11 = f4 - f11;
                                                }
                                                layoutHeight = (int) sh4.z(f4, f11, Math.min(layoutHeight, measuredHeight), layoutHeight * f11);
                                            }
                                        } else if (layoutHeight > measuredHeight) {
                                            layoutHeight = measuredHeight;
                                        }
                                        if (!z6 && view.getTranslationY() != 0.0f) {
                                            canvas.restore();
                                        }
                                        if (pd2Var.f()) {
                                            if (pd2Var.lb) {
                                                b = ((SparseArray) yv1Var.x9.j).indexOfValue(view);
                                                if (b >= 0) {
                                                    b = ((SparseArray) yv1Var.x9.j).keyAt(b);
                                                }
                                            } else {
                                                b = yv1Var.E0.W(view).b();
                                            }
                                            if (b >= 0) {
                                                int i9 = b;
                                                float f12 = checkBoxTranslation;
                                                pd2 pd2Var4 = pd2Var;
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
                                                            xb7Var2 = D7;
                                                            if ((currentPosition3.l & 4) != 0) {
                                                                i9 = i9 + indexOf2 + 1;
                                                            } else {
                                                                i9++;
                                                                for (int i11 = indexOf2 - 1; i11 >= 0 && ((ub7) arrayList2.get(i11)).d >= currentPosition3.c; i11--) {
                                                                    i9++;
                                                                }
                                                            }
                                                            if (!pd2Var4.k()) {
                                                                ?? r02 = (View) ((SparseArray) yv1Var.x9.j).get(i9);
                                                                if (r02 == 0) {
                                                                    break;
                                                                }
                                                                paddingTop = r02.getPaddingTop() + r02.getTop();
                                                                if (!(r02 instanceof er5)) {
                                                                    break;
                                                                }
                                                                r0 = (er5) r02;
                                                                checkBoxTranslation = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation <= 0.0f) {
                                                                    checkBoxTranslation = f12;
                                                                }
                                                                if (!r0.f()) {
                                                                    pd2Var = r0;
                                                                    break;
                                                                }
                                                                f12 = checkBoxTranslation;
                                                                pd2Var4 = r0;
                                                                D7 = xb7Var2;
                                                            } else {
                                                                ci9 N = yv1Var.E0.N(i9);
                                                                if (N == null) {
                                                                    break;
                                                                }
                                                                ?? r03 = N.a;
                                                                paddingTop = r03.getPaddingTop() + r03.getTop();
                                                                if (!(r03 instanceof pd2)) {
                                                                    break;
                                                                }
                                                                r0 = (er5) r03;
                                                                checkBoxTranslation = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation <= 0.0f) {
                                                                    checkBoxTranslation = f12;
                                                                }
                                                                if (!r0.f()) {
                                                                    pd2Var = r0;
                                                                    break;
                                                                }
                                                                f12 = checkBoxTranslation;
                                                                pd2Var4 = r0;
                                                                D7 = xb7Var2;
                                                            }
                                                        }
                                                    }
                                                    xb7Var2 = D7;
                                                    i9++;
                                                    if (!pd2Var4.k()) {
                                                    }
                                                }
                                                pd2Var = pd2Var4;
                                                checkBoxTranslation = f12;
                                            }
                                        }
                                        if (layoutHeight - nm.M(48.0f) < paddingTop) {
                                            layoutHeight = nm.M(48.0f) + paddingTop;
                                        }
                                        if (!pd2Var.l()) {
                                            int bottom = z6 ? view.getBottom() : (int) (pd2Var.getDeltaBottom() + pd2Var.getY() + pd2Var.getMeasuredHeight());
                                            if (layoutHeight > bottom) {
                                                layoutHeight = bottom;
                                            }
                                        }
                                        canvas.save();
                                        if (checkBoxTranslation != 0.0f) {
                                            canvas.translate(checkBoxTranslation, 0.0f);
                                        }
                                        if (pd2Var instanceof pd2) {
                                            pd2 pd2Var5 = pd2Var;
                                            if (pd2Var5.getCurrentMessagesGroup() != null && pd2Var5.getCurrentMessagesGroup().m.j) {
                                                layoutHeight = (int) (layoutHeight - pd2Var5.getTranslationY());
                                            }
                                        }
                                        if (z7) {
                                            avatarImage.P0 = layoutHeight - nm.M(44.0f);
                                        }
                                        if (pd2Var.a()) {
                                            f5 = 1.0f;
                                            avatarImage.setAlpha(1.0f - yv1Var.w7());
                                        } else {
                                            avatarImage.setAlpha(pd2Var.getAlpha() * (1.0f - yv1Var.w7()));
                                            canvas.scale(pd2Var.getScaleX(), pd2Var.getScaleY(), pd2Var.getPivotX() + pd2Var.getX(), pd2Var.getY() + (pd2Var.getHeight() >> 1));
                                            f5 = 1.0f;
                                        }
                                        if (z7) {
                                            avatarImage.t0(z2, false);
                                        }
                                        if (yv1Var.w7() <= 0.0f) {
                                            canvas.scale(f5 - yv1Var.w7(), f5 - yv1Var.w7(), avatarImage.v(), avatarImage.w());
                                            f3 = 0.0f;
                                            canvas.translate(yv1Var.w7() * nm.M(24.0f), 0.0f);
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
                                if (pd2Var.lb) {
                                }
                                checkBoxTranslation = pd2Var.getCheckBoxTranslation() + pd2Var.getSlidingOffsetX();
                                layoutHeight = (int) (pd2Var2.getLayoutHeight() + pd2Var2.getTransitionParams().j0 + ((int) (pd2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                int measuredHeight2 = yv1Var.E0.getMeasuredHeight() - yv1Var.E0.getPaddingBottom();
                                if (pd2Var.q1) {
                                }
                                if (pd2Var.Z2()) {
                                }
                                if (pd2Var.getTransitionParams().n2) {
                                }
                                if (!z6) {
                                    canvas.restore();
                                }
                                if (pd2Var.f()) {
                                }
                                if (layoutHeight - nm.M(48.0f) < paddingTop) {
                                }
                                if (!pd2Var.l()) {
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                }
                                if (pd2Var instanceof pd2) {
                                }
                                if (z7) {
                                }
                                if (pd2Var.a()) {
                                }
                                if (z7) {
                                }
                                if (yv1Var.w7() <= 0.0f) {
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
                        checkBoxTranslation = pd2Var.getCheckBoxTranslation() + pd2Var.getSlidingOffsetX();
                        layoutHeight = (int) (pd2Var2.getLayoutHeight() + pd2Var2.getTransitionParams().j0 + ((int) (pd2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                        int measuredHeight22 = yv1Var.E0.getMeasuredHeight() - yv1Var.E0.getPaddingBottom();
                        if (pd2Var.q1) {
                        }
                        if (pd2Var.Z2()) {
                        }
                        if (pd2Var.getTransitionParams().n2) {
                        }
                        if (!z6) {
                        }
                        if (pd2Var.f()) {
                        }
                        if (layoutHeight - nm.M(48.0f) < paddingTop) {
                        }
                        if (!pd2Var.l()) {
                        }
                        canvas.save();
                        if (checkBoxTranslation != 0.0f) {
                        }
                        if (pd2Var instanceof pd2) {
                        }
                        if (z7) {
                        }
                        if (pd2Var.a()) {
                        }
                        if (z7) {
                        }
                        if (yv1Var.w7() <= 0.0f) {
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
                if (yv1Var.E0.Z1) {
                }
                paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                if (pd2Var.l()) {
                }
                z4 = z3;
                z7 = z5;
                f4 = 1.0f;
                checkBoxTranslation = pd2Var.getCheckBoxTranslation() + pd2Var.getSlidingOffsetX();
                layoutHeight = (int) (pd2Var2.getLayoutHeight() + pd2Var2.getTransitionParams().j0 + ((int) (pd2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                int measuredHeight222 = yv1Var.E0.getMeasuredHeight() - yv1Var.E0.getPaddingBottom();
                if (pd2Var.q1) {
                }
                if (pd2Var.Z2()) {
                }
                if (pd2Var.getTransitionParams().n2) {
                }
                if (!z6) {
                }
                if (pd2Var.f()) {
                }
                if (layoutHeight - nm.M(48.0f) < paddingTop) {
                }
                if (!pd2Var.l()) {
                }
                canvas.save();
                if (checkBoxTranslation != 0.0f) {
                }
                if (pd2Var instanceof pd2) {
                }
                if (z7) {
                }
                if (pd2Var.a()) {
                }
                if (z7) {
                }
                if (yv1Var.w7() <= 0.0f) {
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
        we2 we2Var;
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
        es1 es1Var;
        yv1 yv1Var;
        float f7;
        float f8;
        float f9;
        float f10;
        xia xiaVar;
        float f11;
        Paint paint;
        int i6;
        int i7;
        float f12;
        Drawable drawable;
        float f13;
        super.onDraw(canvas);
        yv1 yv1Var2 = this.J3;
        View view = yv1Var2.E9;
        if (view != null) {
            float slidingOffsetX = view instanceof pd2 ? ((pd2) view).getSlidingOffsetX() : view instanceof xh2 ? ((xh2) view).getWalletSlidingOffset() : 0.0f;
            if (!yv1Var2.F9 && !yv1Var2.L9 && this.v3 != 0.0f && slidingOffsetX != 0.0f) {
                long currentTimeMillis = System.currentTimeMillis();
                float f14 = ((currentTimeMillis - this.t3) / 180.0f) + this.u3;
                this.u3 = f14;
                if (f14 > 1.0f) {
                    this.u3 = 1.0f;
                    f14 = 1.0f;
                }
                this.t3 = currentTimeMillis;
                float interpolation = (1.0f - nm.F.getInterpolation(f14)) * this.v3;
                if (interpolation == 0.0f) {
                    this.v3 = 0.0f;
                }
                View view2 = yv1Var2.E9;
                if (view2 instanceof pd2) {
                    M1((pd2) view2, interpolation);
                }
                yv1Var2.Sc(interpolation);
                dc7 a = vzg.a(yv1Var2.E9);
                if (a != null && (a.u4() || dc7.Z4(a.k))) {
                    yv1Var2.Qd(false, false);
                }
                float f15 = this.u3;
                if (f15 == 1.0f || f15 == 0.0f) {
                    yv1Var2.Sc(0.0f);
                    yv1Var2.E9 = null;
                }
                invalidate();
            }
            if (yv1Var2.E9 != null && Thread.currentThread() == Looper.getMainLooper().getThread()) {
                pp4 pp4Var = this.B3;
                float f16 = pp4Var.a;
                float f17 = this.x3;
                float f18 = f16 / f17;
                if (f18 > 1.0f) {
                    this.F3 = true;
                }
                View view3 = yv1Var2.E9;
                float a2 = view3 instanceof pd2 ? ((pd2) view3).a2(false) : view3 instanceof xh2 ? ((xh2) view3).getWalletSlidingOffset() : 0.0f;
                pp4 pp4Var2 = this.z3;
                float f19 = pp4Var2.a;
                f3 = 255.0f;
                pp4 pp4Var3 = this.D3;
                f4 = 2.0f;
                sza szaVar = this.E3;
                sza szaVar2 = this.C3;
                if (f19 == 0.0f) {
                    szaVar2.d();
                    yv1Var = yv1Var2;
                    i = 2;
                    szaVar2.m.i = 0.0d;
                    pp4Var.a = 0.0f;
                    szaVar.d();
                    szaVar.m.i = 0.0d;
                    pp4Var3.a = 0.0f;
                    this.F3 = false;
                } else {
                    yv1Var = yv1Var2;
                    i = 2;
                }
                float a3 = ((float) szaVar2.m.i) != f17 ? mvh.a(((-a2) - nm.M(20.0f)) / nm.M(30.0f), 0.0f, 1.0f) : 1.0f;
                if (a3 == 1.0f) {
                    tza tzaVar = szaVar2.m;
                    f7 = 20.0f;
                    f8 = a3;
                    if (((float) tzaVar.i) != f17) {
                        double d = f17;
                        tzaVar.i = d;
                        szaVar2.h();
                        szaVar.m.i = d;
                        szaVar.h();
                    }
                } else {
                    f7 = 20.0f;
                    f8 = a3;
                }
                float f20 = a2 <= ((float) (-nm.M(f7))) ? f17 : 0.0f;
                sza szaVar3 = this.A3;
                tza tzaVar2 = szaVar3.m;
                if (f20 != ((float) tzaVar2.i)) {
                    tzaVar2.i = f20;
                    if (!szaVar3.f) {
                        szaVar3.h();
                    }
                }
                float f21 = pp4Var2.a / f17;
                yv1Var2 = yv1Var;
                dc7 a4 = vzg.a(yv1Var2.E9);
                float measuredWidth = (a2 * ((a4 == null || !a4.b4()) ? 1.0f : 0.5f)) + getMeasuredWidth();
                float measuredHeight = (yv1Var2.E9.getMeasuredHeight() / 2.0f) + yv1Var2.E9.getTop();
                if (this.F3) {
                    f10 = f18;
                    f9 = 0.0f;
                } else {
                    f9 = 1.0f - f18;
                    f10 = f21;
                }
                float measuredWidth2 = getMeasuredWidth();
                float backgroundSizeY = yv1Var2.q1.getBackgroundSizeY();
                float u7 = yv1Var2.u7(0.0f);
                xia xiaVar2 = this.j3;
                xiaVar2.c(measuredWidth2, backgroundSizeY, 0.0f, u7);
                Paint paint2 = this.y3;
                if (f21 != 0.0f) {
                    RectF rectF = nm.P;
                    f = 1.0f;
                    f2 = 0.0f;
                    rectF.set((int) ((paint2.getStrokeWidth() / 2.0f) + (measuredWidth - (nm.M(16.0f) * f10))), (int) ((paint2.getStrokeWidth() / 2.0f) + (measuredHeight - (nm.M(16.0f) * f10))), (int) (((nm.M(16.0f) * f10) + measuredWidth) - (paint2.getStrokeWidth() / 2.0f)), (int) (((nm.M(16.0f) * f10) + measuredHeight) - (paint2.getStrokeWidth() / 2.0f)));
                    if (f18 == 0.0f) {
                        xiaVar2.a(paint2, f21);
                        f11 = f17;
                        xiaVar = xiaVar2;
                        paint = paint2;
                        canvas2 = canvas;
                        canvas2.drawArc(rectF, -90.0f, 360.0f * f8, false, paint);
                        RectF rectF2 = nm.P;
                        rectF2.set((int) (measuredWidth - (nm.M(16.0f) * f10)), (int) (measuredHeight - (nm.M(16.0f) * f10)), (int) ((nm.M(16.0f) * f10) + measuredWidth), (int) ((nm.M(16.0f) * f10) + measuredHeight));
                        this.G3.rewind();
                        Path.Direction direction = Path.Direction.CW;
                        this.G3.addRoundRect(rectF2, nm.M(16.0f) * f10, nm.M(16.0f) * f10, direction);
                        canvas2.drawPath(this.G3, xiaVar.b(0.6f * f21 * f8, 1));
                        i6 = (f9 > f2 ? 1 : (f9 == f2 ? 0 : -1));
                        if (i6 == 0) {
                            i7 = i6;
                            rectF2.set((int) (measuredWidth - (nm.M(16.0f) * f9)), (int) (measuredHeight - (nm.M(16.0f) * f9)), (int) ((nm.M(16.0f) * f9) + measuredWidth), (int) ((nm.M(16.0f) * f9) + measuredHeight));
                            this.G3.rewind();
                            this.G3.addRoundRect(rectF2, nm.M(16.0f), nm.M(16.0f), direction);
                            canvas2.save();
                            canvas2.clipPath(this.G3, Region.Op.DIFFERENCE);
                        } else {
                            i7 = i6;
                        }
                        rectF2.set((int) (measuredWidth - (nm.M(16.0f) * f10)), (int) (measuredHeight - (nm.M(16.0f) * f10)), (int) ((nm.M(16.0f) * f10) + measuredWidth), (int) ((nm.M(16.0f) * f10) + measuredHeight));
                        this.G3.rewind();
                        this.G3.addRoundRect(rectF2, nm.M(16.0f) * f10, nm.M(16.0f) * f10, direction);
                        canvas2.drawPath(this.G3, xiaVar.b(0.4f * f21, 1));
                        if (i7 != 0) {
                            canvas2.restore();
                        }
                        f12 = pp4Var3.a / f11;
                        if (f12 != f2 && f12 != f) {
                            float f22 = f12 + f;
                            float strokeWidth = paint.getStrokeWidth();
                            f13 = (f - f12) * strokeWidth;
                            if (f13 != f2) {
                                rectF2.set((int) ((measuredWidth - (nm.M(16.0f) * f22)) + f13), (int) ((measuredHeight - (nm.M(16.0f) * f22)) + f13), (int) (((nm.M(16.0f) * f22) + measuredWidth) - f13), (int) (((nm.M(16.0f) * f22) + measuredHeight) - f13));
                                xiaVar.a(paint, f21);
                                paint.setStrokeWidth(f13);
                                canvas2.drawRoundRect(rectF2, nm.M(16.0f) * f22, nm.M(16.0f) * f22, paint);
                                paint.setStrokeWidth(strokeWidth);
                            }
                        }
                        int i8 = (int) (f21 * 255.0f);
                        ule uleVar = this.r2;
                        drawable = uleVar == null ? uleVar.getDrawable("drawableReplyIcon") : null;
                        if (drawable == null) {
                            drawable = yle.R0("drawableReplyIcon");
                        }
                        drawable.setAlpha(i8);
                        drawable.setBounds((int) (measuredWidth - ((drawable.getIntrinsicWidth() / 2) * f10)), (int) (measuredHeight - ((drawable.getIntrinsicHeight() / 2) * f10)), (int) (((drawable.getIntrinsicWidth() / 2) * f10) + measuredWidth), (int) (((drawable.getIntrinsicHeight() / 2) * f10) + measuredHeight));
                        drawable.draw(canvas2);
                        drawable.setAlpha(ex7.d4);
                        if (yv1Var2.wa != f2 || yv1Var2.isInPreviewMode() || yv1Var2.yb || (i2 = yv1Var2.k4) == 3 || i2 == 1) {
                            we2Var = yv1Var2.ya;
                            if (we2Var != null) {
                                we2Var.S = 0.0f;
                                we2Var.R = false;
                                return;
                            }
                            return;
                        }
                        canvas2.save();
                        if (yv1Var2.Da != f2) {
                            float measuredHeight2 = yv1Var2.E0.getMeasuredHeight() - yv1Var2.wa;
                            yv1 yv1Var3 = yv1Var2.Ca;
                            f5 = (measuredHeight2 + (yv1Var3 == null ? f2 : yv1Var3.xa)) * yv1Var2.Da;
                        } else {
                            f5 = f2;
                        }
                        float measuredHeight3 = (getMeasuredHeight() - yv1Var2.kb) - f5;
                        canvas2.translate(f2, measuredHeight3);
                        if (yv1Var2.ya == null) {
                            i5 = ((e) yv1Var2).currentAccount;
                            we2 we2Var2 = new we2(i5, yv1Var2.fragmentView, yv1Var2.q6, yv1Var2.db, yv1Var2.eb, yv1Var2.b(), yv1Var2.Na);
                            yv1Var2.ya = we2Var2;
                            we2Var2.W = yv1Var2.Ld.e;
                            ArrayList arrayList = yv1Var2.jc;
                            if (arrayList == null || arrayList.isEmpty()) {
                                boolean z = yv1Var2.B4;
                                we2 we2Var3 = yv1Var2.ya;
                                if (z) {
                                    we2Var3.g();
                                } else {
                                    we2Var3.e();
                                }
                            } else {
                                yv1Var2.ya.f((bxb) yv1Var2.jc.get(0));
                            }
                            we2 we2Var4 = yv1Var2.ya;
                            we2Var4.J.H();
                            cn cnVar = we2Var4.p0;
                            if (cnVar != null && (es1Var = we2Var4.e0) != null) {
                                cnVar.b(es1Var);
                            }
                            ex7.f(we2Var4.i0).b(we2Var4, i);
                        }
                        we2 we2Var5 = yv1Var2.ya;
                        int measuredWidth3 = getMeasuredWidth() - (yv1Var2.p8() ? nm.M(71.0f) : 0);
                        ImageReceiver imageReceiver = we2Var5.J;
                        TextPaint textPaint2 = we2Var5.f;
                        TextPaint textPaint3 = we2Var5.h;
                        boolean z2 = we2Var5.b0;
                        if (measuredWidth3 == we2Var5.c) {
                            if (!z2 || (r12 = we2Var5.L) == null) {
                                f6 = 71.0f;
                            } else {
                                f6 = 71.0f;
                                textPaint = textPaint2;
                            }
                            float min = Math.min(f, yv1Var2.wa / nm.M(110.0f));
                            float Y1 = yv1Var2.p8() ? nm.Y1(yv1Var2.w7(), nm.M(32.0f), nm.M(f6)) : 0.0f;
                            float f23 = -(yv1Var2.C7(nze.c) + yv1Var2.Y.getInputBubbleHeight() + yv1Var2.w.d() + nm.M(10.0f));
                            canvas2.translate(Y1, f23);
                            yv1Var2.ya.o0.c(getMeasuredWidth(), yv1Var2.q1.getBackgroundSizeY(), Y1, yv1Var2.u7(measuredHeight3 + f23));
                            yv1Var2.ya.a(canvas2, yv1Var2.E0, min, 1.0f - yv1Var2.Da);
                            canvas2.restore();
                            if (yv1Var2.Ca != null) {
                                canvas2.saveLayerAlpha(0.0f, 0.0f, r2.E0.getMeasuredWidth(), yv1Var2.Ca.E0.getMeasuredHeight(), (int) (yv1Var2.Da * f3), 31);
                                canvas2.translate(0.0f, (getMeasuredHeight() - yv1Var2.wa) - f5);
                                yv1Var2.Ca.E0.draw(canvas2);
                                canvas2.restore();
                                return;
                            }
                            return;
                        }
                        f6 = 71.0f;
                        textPaint = textPaint2;
                        we2Var5.d = nm.M(56.0f) / f4;
                        we2Var5.c = measuredWidth3;
                        bxb bxbVar = we2Var5.K;
                        if (bxbVar != null) {
                            M0 = bxbVar.title;
                        } else {
                            TLRPC.TL_forumTopic tL_forumTopic = we2Var5.L;
                            if (tL_forumTopic != null) {
                                M0 = tL_forumTopic.title;
                            } else {
                                if (z2) {
                                    i3 = 0;
                                    M0 = fj6.a0(null, null, 2131743723, mk7.w1(we2Var5.i0).O0(Long.valueOf(-we2Var5.m0)).title);
                                } else {
                                    i3 = 0;
                                    M0 = fj6.M0(2131743726, null);
                                }
                                int measureText = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                                we2Var5.y = measureText;
                                int z3 = h50.z(60.0f, we2Var5.c, measureText);
                                we2Var5.y = z3;
                                we2Var5.s = mab.c(M0, textPaint, z3, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, z3, 1, true);
                                if (!we2Var5.Z) {
                                    M02 = fj6.M0(2131743724, null);
                                    M03 = fj6.M0(2131745858, null);
                                } else if (z2) {
                                    M02 = fj6.M0(2131743722, null);
                                    M03 = fj6.M0(2131745857, null);
                                } else {
                                    boolean z4 = we2Var5.a0;
                                    if (z4 && (i4 = we2Var5.a) != we2Var5.j0 && i4 != 0) {
                                        M02 = fj6.M0(2131743728, null);
                                        M03 = fj6.M0(2131745861, null);
                                    } else if (z4) {
                                        M02 = fj6.M0(2131743725, null);
                                        M03 = fj6.M0(2131745859, null);
                                    } else {
                                        M02 = fj6.M0(2131743727, null);
                                        M03 = fj6.M0(2131745860, null);
                                    }
                                }
                                int measureText2 = (int) textPaint3.measureText(M02);
                                we2Var5.H = measureText2;
                                we2Var5.H = h50.z(60.0f, we2Var5.c, measureText2);
                                int i9 = we2Var5.H;
                                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                                we2Var5.w = new StaticLayout(M02, textPaint3, i9, alignment, 1.0f, 0.0f, false);
                                int measureText3 = (int) textPaint3.measureText(M03);
                                we2Var5.I = measureText3;
                                we2Var5.I = h50.z(60.0f, we2Var5.c, measureText3);
                                we2Var5.x = new StaticLayout(M03, textPaint3, we2Var5.I, alignment, 1.0f, 0.0f, false);
                                imageReceiver.g0((we2Var5.c / f4) - (nm.M(40.0f) / f4), (nm.M(12.0f) + we2Var5.d) - (nm.M(40.0f) / f4), nm.M(40.0f), nm.M(40.0f));
                                imageReceiver.o0((int) (nm.M(40.0f) / f4));
                                we2Var5.g0.d(nm.M(28.0f), nm.M(100.0f));
                                if (z2) {
                                    we2Var5.M = we2Var5.L == null ? 0L : r4.id;
                                }
                                float min2 = Math.min(f, yv1Var2.wa / nm.M(110.0f));
                                if (yv1Var2.p8()) {
                                }
                                float f232 = -(yv1Var2.C7(nze.c) + yv1Var2.Y.getInputBubbleHeight() + yv1Var2.w.d() + nm.M(10.0f));
                                canvas2.translate(Y1, f232);
                                yv1Var2.ya.o0.c(getMeasuredWidth(), yv1Var2.q1.getBackgroundSizeY(), Y1, yv1Var2.u7(measuredHeight3 + f232));
                                yv1Var2.ya.a(canvas2, yv1Var2.E0, min2, 1.0f - yv1Var2.Da);
                                canvas2.restore();
                                if (yv1Var2.Ca != null) {
                                }
                            }
                        }
                        i3 = 0;
                        int measureText4 = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                        we2Var5.y = measureText4;
                        int z32 = h50.z(60.0f, we2Var5.c, measureText4);
                        we2Var5.y = z32;
                        we2Var5.s = mab.c(M0, textPaint, z32, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, z32, 1, true);
                        if (!we2Var5.Z) {
                        }
                        int measureText22 = (int) textPaint3.measureText(M02);
                        we2Var5.H = measureText22;
                        we2Var5.H = h50.z(60.0f, we2Var5.c, measureText22);
                        int i92 = we2Var5.H;
                        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                        we2Var5.w = new StaticLayout(M02, textPaint3, i92, alignment2, 1.0f, 0.0f, false);
                        int measureText32 = (int) textPaint3.measureText(M03);
                        we2Var5.I = measureText32;
                        we2Var5.I = h50.z(60.0f, we2Var5.c, measureText32);
                        we2Var5.x = new StaticLayout(M03, textPaint3, we2Var5.I, alignment2, 1.0f, 0.0f, false);
                        imageReceiver.g0((we2Var5.c / f4) - (nm.M(40.0f) / f4), (nm.M(12.0f) + we2Var5.d) - (nm.M(40.0f) / f4), nm.M(40.0f), nm.M(40.0f));
                        imageReceiver.o0((int) (nm.M(40.0f) / f4));
                        we2Var5.g0.d(nm.M(28.0f), nm.M(100.0f));
                        if (z2) {
                        }
                        float min22 = Math.min(f, yv1Var2.wa / nm.M(110.0f));
                        if (yv1Var2.p8()) {
                        }
                        float f2322 = -(yv1Var2.C7(nze.c) + yv1Var2.Y.getInputBubbleHeight() + yv1Var2.w.d() + nm.M(10.0f));
                        canvas2.translate(Y1, f2322);
                        yv1Var2.ya.o0.c(getMeasuredWidth(), yv1Var2.q1.getBackgroundSizeY(), Y1, yv1Var2.u7(measuredHeight3 + f2322));
                        yv1Var2.ya.a(canvas2, yv1Var2.E0, min22, 1.0f - yv1Var2.Da);
                        canvas2.restore();
                        if (yv1Var2.Ca != null) {
                        }
                    } else {
                        canvas2 = canvas;
                        f11 = f17;
                        xiaVar = xiaVar2;
                    }
                } else {
                    canvas2 = canvas;
                    xiaVar = xiaVar2;
                    f = 1.0f;
                    f2 = 0.0f;
                    f11 = f17;
                }
                paint = paint2;
                RectF rectF22 = nm.P;
                rectF22.set((int) (measuredWidth - (nm.M(16.0f) * f10)), (int) (measuredHeight - (nm.M(16.0f) * f10)), (int) ((nm.M(16.0f) * f10) + measuredWidth), (int) ((nm.M(16.0f) * f10) + measuredHeight));
                this.G3.rewind();
                Path.Direction direction2 = Path.Direction.CW;
                this.G3.addRoundRect(rectF22, nm.M(16.0f) * f10, nm.M(16.0f) * f10, direction2);
                canvas2.drawPath(this.G3, xiaVar.b(0.6f * f21 * f8, 1));
                i6 = (f9 > f2 ? 1 : (f9 == f2 ? 0 : -1));
                if (i6 == 0) {
                }
                rectF22.set((int) (measuredWidth - (nm.M(16.0f) * f10)), (int) (measuredHeight - (nm.M(16.0f) * f10)), (int) ((nm.M(16.0f) * f10) + measuredWidth), (int) ((nm.M(16.0f) * f10) + measuredHeight));
                this.G3.rewind();
                this.G3.addRoundRect(rectF22, nm.M(16.0f) * f10, nm.M(16.0f) * f10, direction2);
                canvas2.drawPath(this.G3, xiaVar.b(0.4f * f21, 1));
                if (i7 != 0) {
                }
                f12 = pp4Var3.a / f11;
                if (f12 != f2) {
                    float f222 = f12 + f;
                    float strokeWidth2 = paint.getStrokeWidth();
                    f13 = (f - f12) * strokeWidth2;
                    if (f13 != f2) {
                    }
                }
                int i82 = (int) (f21 * 255.0f);
                ule uleVar2 = this.r2;
                if (uleVar2 == null) {
                }
                if (drawable == null) {
                }
                drawable.setAlpha(i82);
                drawable.setBounds((int) (measuredWidth - ((drawable.getIntrinsicWidth() / 2) * f10)), (int) (measuredHeight - ((drawable.getIntrinsicHeight() / 2) * f10)), (int) (((drawable.getIntrinsicWidth() / 2) * f10) + measuredWidth), (int) (((drawable.getIntrinsicHeight() / 2) * f10) + measuredHeight));
                drawable.draw(canvas2);
                drawable.setAlpha(ex7.d4);
                if (yv1Var2.wa != f2) {
                }
                we2Var = yv1Var2.ya;
                if (we2Var != null) {
                }
            }
        }
        canvas2 = canvas;
        f = 1.0f;
        f2 = 0.0f;
        f3 = 255.0f;
        f4 = 2.0f;
        i = 2;
        if (yv1Var2.wa != f2) {
        }
        we2Var = yv1Var2.ya;
        if (we2Var != null) {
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

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        qb9 qb9Var;
        a aVar;
        yv1 yv1Var = this.J3;
        ru1 ru1Var = yv1Var.D9;
        ru1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            nm.r(ru1Var.f0);
            ru1Var.z = false;
        }
        if (!this.Z1 && ((qb9Var = yv1Var.Ga) == null || !qb9Var.a())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) yv1Var).actionBar;
            if (aVar.D() || yv1Var.m8()) {
                return onInterceptTouchEvent;
            }
            L1(motionEvent);
            if (onInterceptTouchEvent || yv1Var.H9) {
                return true;
            }
        }
        return false;
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        es1 es1Var;
        lu1 lu1Var;
        yv1 yv1Var = this.J3;
        if (yv1Var.Mb && yv1Var.Lb && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            yv1Var.ma = true;
            yv1Var.jd();
        }
        if (yv1Var.Mb && yv1Var.Lb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && yv1Var.H0 != null) {
            yv1Var.Mb = false;
            yv1Var.G0.G = false;
            dc7 dc7Var = (dc7) yv1Var.L6[0].get(yv1Var.Nb);
            int indexOf = dc7Var != null ? yv1Var.R6.indexOf(dc7Var) : -1;
            if (indexOf >= 0) {
                int i5 = yv1Var.H0.N + indexOf;
                int M = nm.M(yv1Var.Qb ? 47.0f : 102.0f);
                int measuredHeight = ((getMeasuredHeight() - getPaddingBottom()) - ((int) yv1Var.Y9)) - M;
                int f7 = yv1Var.f7(dc7Var, false);
                hs1 hs1Var = yv1Var.G0;
                if (f7 <= measuredHeight) {
                    hs1Var.h1(i5, 0, true);
                } else {
                    hs1Var.h1(i5, Math.max(nm.M(50.0f) + yv1Var.q7(dc7Var), M), false);
                }
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (yv1Var.Nb != 0 && (es1Var = yv1Var.E0) != null && (lu1Var = yv1Var.H0) != null && !lu1Var.R && !es1Var.Z1) {
            pd2 V6 = yv1Var.V6();
            int i6 = yv1Var.Ob;
            if (V6 == null) {
                if (i6 != Integer.MIN_VALUE) {
                    yv1Var.jb();
                }
            } else if (i6 != Integer.MIN_VALUE) {
                int top = V6.getTop() - i6;
                if (top != 0) {
                    yv1Var.E0.scrollBy(0, top);
                }
            } else if (yv1Var.E0.getPaddingTop() > 0 && !yv1Var.Mb) {
                yv1Var.Ob = V6.getTop();
            }
        }
        int i7 = this.k3;
        int i8 = i3 - i;
        if (i7 != i8) {
            if (i7 != 0) {
                yv1Var.P7(false);
            }
            this.k3 = i8;
        }
        int measuredHeight2 = getMeasuredHeight();
        if (this.I3 != measuredHeight2) {
            this.H3 = true;
            gs1 gs1Var = yv1Var.F0;
            if (gs1Var != null) {
                gs1Var.g();
            }
            yv1Var.x9.a();
            this.H3 = false;
            this.I3 = measuredHeight2;
        }
        yv1Var.o6 = false;
        ru1 ru1Var = yv1Var.D9;
        if (ru1Var != null && ru1Var.w()) {
            yv1Var.D9.v();
        }
        yv1Var.X7();
        yv1Var.r8();
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        we2 we2Var;
        yv1 yv1Var = this.J3;
        fo0 fo0Var = yv1Var.Ld;
        ru1 ru1Var = yv1Var.D9;
        ru1Var.getClass();
        final byte b = 3;
        final byte b2 = 0;
        final byte b3 = 1;
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            nm.r(ru1Var.f0);
            ru1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            yv1Var.bb = true;
        }
        if (yv1Var.wa != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, yv1Var.wa / nm.M(110.0f));
            final byte b4 = 2;
            if (motionEvent.getAction() != 1 || min != 1.0f || (we2Var = yv1Var.ya) == null || we2Var.V) {
                we2 we2Var2 = yv1Var.ya;
                if (we2Var2 != null && we2Var2.V) {
                    long currentTimeMillis = System.currentTimeMillis();
                    we2 we2Var3 = yv1Var.ya;
                    if (currentTimeMillis - we2Var3.Y < 500 && we2Var3.Q) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        yv1Var.za = animatorSet;
                        if (yv1Var.ya != null) {
                            fo0Var.a(false, true);
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(yv1Var.wa, nm.M(111.0f));
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ds1
                            public final /* synthetic */ es1 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b3;
                                es1 es1Var = this.b;
                                switch (b5) {
                                    case 0:
                                        yv1 yv1Var2 = es1Var.J3;
                                        yv1Var2.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yv1Var2.E0.invalidate();
                                        break;
                                    case 1:
                                        yv1 yv1Var3 = es1Var.J3;
                                        yv1Var3.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yv1Var3.E0.invalidate();
                                        break;
                                    case 2:
                                        yv1 yv1Var4 = es1Var.J3;
                                        yv1Var4.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yv1Var4.E0.invalidate();
                                        break;
                                    default:
                                        yv1 yv1Var5 = es1Var.J3;
                                        yv1Var5.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yv1Var5.E0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat.setDuration(400L);
                        ofFloat.setInterpolator(i63.f);
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(nm.M(111.0f), 0.0f);
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ds1
                            public final /* synthetic */ es1 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b4;
                                es1 es1Var = this.b;
                                switch (b5) {
                                    case 0:
                                        yv1 yv1Var2 = es1Var.J3;
                                        yv1Var2.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yv1Var2.E0.invalidate();
                                        break;
                                    case 1:
                                        yv1 yv1Var3 = es1Var.J3;
                                        yv1Var3.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yv1Var3.E0.invalidate();
                                        break;
                                    case 2:
                                        yv1 yv1Var4 = es1Var.J3;
                                        yv1Var4.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yv1Var4.E0.invalidate();
                                        break;
                                    default:
                                        yv1 yv1Var5 = es1Var.J3;
                                        yv1Var5.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yv1Var5.E0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat2.setStartDelay(600L);
                        ofFloat2.setDuration(250L);
                        ofFloat2.setInterpolator(rc2.V);
                        animatorSet.playSequentially(ofFloat, ofFloat2);
                        animatorSet.start();
                    }
                }
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(yv1Var.wa, 0.0f);
                yv1Var.za = ofFloat3;
                if (yv1Var.ya != null) {
                    fo0Var.a(false, true);
                }
                ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ds1
                    public final /* synthetic */ es1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b;
                        es1 es1Var = this.b;
                        switch (b5) {
                            case 0:
                                yv1 yv1Var2 = es1Var.J3;
                                yv1Var2.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yv1Var2.E0.invalidate();
                                break;
                            case 1:
                                yv1 yv1Var3 = es1Var.J3;
                                yv1Var3.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yv1Var3.E0.invalidate();
                                break;
                            case 2:
                                yv1 yv1Var4 = es1Var.J3;
                                yv1Var4.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yv1Var4.E0.invalidate();
                                break;
                            default:
                                yv1 yv1Var5 = es1Var.J3;
                                yv1Var5.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yv1Var5.E0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat3.setDuration(250L);
                ofFloat3.setInterpolator(rc2.V);
                ofFloat3.start();
            } else if (we2Var.O != 1.0f) {
                float f = yv1Var.wa;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, nm.M(8.0f) + f);
                yv1Var.za = ofFloat4;
                ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ds1
                    public final /* synthetic */ es1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        es1 es1Var = this.b;
                        switch (b5) {
                            case 0:
                                yv1 yv1Var2 = es1Var.J3;
                                yv1Var2.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yv1Var2.E0.invalidate();
                                break;
                            case 1:
                                yv1 yv1Var3 = es1Var.J3;
                                yv1Var3.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yv1Var3.E0.invalidate();
                                break;
                            case 2:
                                yv1 yv1Var4 = es1Var.J3;
                                yv1Var4.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yv1Var4.E0.invalidate();
                                break;
                            default:
                                yv1 yv1Var5 = es1Var.J3;
                                yv1Var5.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yv1Var5.E0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat4.setDuration(200L);
                i63 i63Var = i63.f;
                ofFloat4.setInterpolator(i63Var);
                ofFloat4.start();
                final we2 we2Var4 = yv1Var.ya;
                jp1 jp1Var = new jp1(this, (byte) 7);
                AnimatorSet animatorSet2 = we2Var4.N;
                if (animatorSet2 != null) {
                    animatorSet2.removeAllListeners();
                    we2Var4.N.cancel();
                }
                we2Var4.c0 = jp1Var;
                we2Var4.N = new AnimatorSet();
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(we2Var4.O, 1.0f);
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ue2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        we2 we2Var5 = we2Var4;
                        we2Var5.getClass();
                        switch (b5) {
                            case 0:
                                we2Var5.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                we2Var5.X.invalidate();
                                es1 es1Var = we2Var5.e0;
                                if (es1Var != null) {
                                    es1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                we2Var5.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                es1 es1Var2 = we2Var5.e0;
                                if (es1Var2 != null) {
                                    es1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(we2Var4.P, 0.0f);
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ue2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b3;
                        we2 we2Var5 = we2Var4;
                        we2Var5.getClass();
                        switch (b5) {
                            case 0:
                                we2Var5.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                we2Var5.X.invalidate();
                                es1 es1Var = we2Var5.e0;
                                if (es1Var != null) {
                                    es1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                we2Var5.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                es1 es1Var2 = we2Var5.e0;
                                if (es1Var2 != null) {
                                    es1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                we2Var4.N.addListener(new sz0(we2Var4, (byte) 26));
                we2Var4.N.playTogether(ofFloat5, ofFloat6);
                we2Var4.N.setDuration(120L);
                we2Var4.N.setInterpolator(i63Var);
                we2Var4.N.start();
            } else {
                yv1Var.M4();
            }
        }
        if (!this.Z1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) yv1Var).actionBar;
            if (aVar.D() || yv1Var.m8()) {
                return onTouchEvent;
            }
            L1(motionEvent);
            if (yv1Var.L9 || yv1Var.H9 || onTouchEvent) {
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
        ew9 C4;
        k2g k2gVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.J3.E9;
        if (view != null) {
            if ((view instanceof pd2) && (C4 = ((pd2) view).C4()) != null && (k2gVar = C4.j0) != null && C4.k0 && k2gVar.w && !k2gVar.E) {
                if (!k2gVar.x) {
                    return;
                }
                if (!k2gVar.y && (k2gVar.L & 3) != 1) {
                    return;
                }
            }
            L1(null);
        }
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.H3) {
            return;
        }
        hw1 hw1Var = this.J3.ad;
        if (hw1Var.b != 0) {
            int childCount = hw1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                hw1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override // ch9
    public final void s1(View view, float f, float f2, boolean z) {
        xb7 currentMessagesGroup;
        super.s1(view, f, f2, z);
        if (view instanceof pd2) {
            pd2 pd2Var = (pd2) view;
            dc7 messageObject = pd2Var.getMessageObject();
            if (messageObject.W3() || messageObject.i3() || (currentMessagesGroup = pd2Var.getCurrentMessagesGroup()) == null) {
                return;
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (childAt != view && (childAt instanceof pd2)) {
                    pd2 pd2Var2 = (pd2) childAt;
                    if (pd2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                        pd2Var2.setPressed(z);
                    }
                }
            }
        }
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView
    public final void setItemAnimator(lh9 lh9Var) {
        if (this.Z1) {
            return;
        }
        super.setItemAnimator(lh9Var);
    }

    @Override // ch9, android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            yv1 yv1Var = this.J3;
            yv1Var.W7();
            yv1Var.Y7();
        }
    }
}
