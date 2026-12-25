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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class tt1 extends nw1 {
    public final h8b A3;
    public final rt4 B3;
    public final h8b C3;
    public final rt4 D3;
    public final h8b E3;
    public boolean F3;
    private Path G3;
    public boolean H3;
    public int I3;
    public final /* synthetic */ wx1 J3;
    public final oqa j3;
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
    public final rt4 z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tt1(wx1 wx1Var, Context context, ux1 ux1Var) {
        super(wx1Var, context, ux1Var);
        this.J3 = wx1Var;
        this.j3 = new oqa(wx1Var.Ma);
        this.l3 = new ArrayList();
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new ArrayList();
        this.p3 = new ArrayList(10);
        this.x3 = 2000.0f;
        final byte b = 1;
        Paint paint = new Paint(1);
        this.y3 = paint;
        rt4 rt4Var = new rt4(0.0f);
        this.z3 = rt4Var;
        h8b h8bVar = new h8b(rt4Var);
        h8bVar.h = 0.0f;
        h8bVar.g = 2000.0f;
        h8bVar.m = bs1.k(0.0f, 1500.0f, 1.0f);
        final byte b2 = 0;
        h8bVar.b(new kz3(this) { // from class: rt1
            public final /* synthetic */ tt1 b;

            {
                this.b = this;
            }

            @Override // kz3
            public final void a(h8b h8bVar2, float f, float f2) {
                byte b3 = b2;
                tt1 tt1Var = this.b;
                switch (b3) {
                    case 0:
                        tt1Var.invalidate();
                        break;
                    case 1:
                        tt1Var.invalidate();
                        break;
                    default:
                        tt1Var.invalidate();
                        break;
                }
            }
        });
        this.A3 = h8bVar;
        rt4 rt4Var2 = new rt4(0.0f);
        this.B3 = rt4Var2;
        h8b h8bVar2 = new h8b(rt4Var2);
        h8bVar2.h = 0.0f;
        h8bVar2.m = bs1.k(0.0f, 400.0f, 0.5f);
        h8bVar2.b(new kz3(this) { // from class: rt1
            public final /* synthetic */ tt1 b;

            {
                this.b = this;
            }

            @Override // kz3
            public final void a(h8b h8bVar22, float f, float f2) {
                byte b3 = b;
                tt1 tt1Var = this.b;
                switch (b3) {
                    case 0:
                        tt1Var.invalidate();
                        break;
                    case 1:
                        tt1Var.invalidate();
                        break;
                    default:
                        tt1Var.invalidate();
                        break;
                }
            }
        });
        this.C3 = h8bVar2;
        rt4 rt4Var3 = new rt4(0.0f);
        this.D3 = rt4Var3;
        h8b h8bVar3 = new h8b(rt4Var3);
        h8bVar3.h = 0.0f;
        h8bVar3.m = bs1.k(0.0f, 200.0f, 1.0f);
        final byte b3 = 2;
        h8bVar3.b(new kz3(this) { // from class: rt1
            public final /* synthetic */ tt1 b;

            {
                this.b = this;
            }

            @Override // kz3
            public final void a(h8b h8bVar22, float f, float f2) {
                byte b32 = b3;
                tt1 tt1Var = this.b;
                switch (b32) {
                    case 0:
                        tt1Var.invalidate();
                        break;
                    case 1:
                        tt1Var.invalidate();
                        break;
                    default:
                        tt1Var.invalidate();
                        break;
                }
            }
        });
        this.E3 = h8bVar3;
        this.G3 = new Path();
        this.I3 = 0;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(cn.M(2.0f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x03f6, code lost:
    
        if (r2.d.size() != 1) goto L167;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I1(Canvas canvas, RectF rectF) {
        int i;
        wx1 wx1Var;
        float f;
        int i2;
        int i3;
        int i4;
        lh7 lh7Var;
        int i5;
        boolean z;
        int i6;
        lh7 currentMessagesGroup;
        boolean z2;
        lh7 lh7Var2;
        float f2;
        int i7;
        lh7 lh7Var3;
        tt1 tt1Var = this;
        Canvas canvas2 = canvas;
        int childCount = tt1Var.getChildCount();
        lh7 lh7Var4 = null;
        int i8 = 0;
        while (true) {
            i = 8;
            wx1Var = tt1Var.J3;
            if (i8 >= childCount) {
                f = 2.0f;
                i2 = 2;
                break;
            }
            f = 2.0f;
            View childAt = tt1Var.getChildAt(i8);
            i2 = 2;
            if (childAt.getVisibility() != 4 && childAt.getVisibility() != 8 && !wx1Var.fb(childAt, rectF)) {
                if (childAt instanceof lg2) {
                    canvas2.save();
                    canvas2.translate(childAt.getX(), childAt.getY());
                    ((lg2) childAt).a(canvas2);
                    canvas2.restore();
                } else if (wx1Var.H0.n && (childAt instanceof ct0)) {
                    float measuredHeight = ((((tt1Var.getMeasuredHeight() - wx1Var.X9) - wx1Var.jb) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + wx1Var.X9;
                    if (!((ct0) childAt).M && !wx1Var.E0.Z1) {
                        if (childAt.getTop() > measuredHeight) {
                            childAt.setTranslationY(measuredHeight - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else if (childAt instanceof gvc) {
                    float measuredHeight2 = ((((tt1Var.getMeasuredHeight() - wx1Var.X9) - wx1Var.jb) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + wx1Var.X9;
                    if (!((gvc) childAt).T && !wx1Var.E0.Z1) {
                        if (childAt.getTop() > measuredHeight2) {
                            childAt.setTranslationY(measuredHeight2 - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else if (childAt instanceof dg2) {
                    dg2 dg2Var = (dg2) childAt;
                    lh7 currentMessagesGroup2 = dg2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 == null || currentMessagesGroup2 != lh7Var4) {
                        ih7 currentPosition = dg2Var.getCurrentPosition();
                        ig7 backgroundDrawable = dg2Var.getBackgroundDrawable();
                        z2 = true;
                        if ((backgroundDrawable.f || dg2Var.K2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                            boolean z3 = dg2Var.D6;
                            z6c z6cVar = tt1Var.r2;
                            oqa oqaVar = tt1Var.j3;
                            if (z3 || dg2Var.E6) {
                                lh7Var2 = currentMessagesGroup2;
                                if (currentPosition == null) {
                                    Paint c = z6cVar != null ? z6cVar.c("paintChatMessageBackgroundSelected") : null;
                                    if (c == null) {
                                        c = d7c.W0("paintChatMessageBackgroundSelected");
                                    }
                                    ux1 ux1Var = wx1Var.Ma;
                                    boolean z4 = ((ux1Var != null && ux1Var.j) || c == null || xwa.B0) ? false : true;
                                    if (z4) {
                                        f2 = 0.0f;
                                        oqaVar.c(tt1Var.getMeasuredWidth(), wx1Var.q1.getBackgroundSizeY(), 0.0f, wx1Var.r7(dg2Var.getTranslationY()));
                                    } else {
                                        c = d7c.Y1;
                                        c.setColor(xwa.B0 ? d7c.q1(0.83f, d7c.u0(d7c.sd, ux1Var)) : d7c.u0(d7c.sd, z6cVar));
                                        f2 = 0.0f;
                                    }
                                    Paint paint = c;
                                    canvas2.save();
                                    canvas2.translate(f2, dg2Var.getTranslationY());
                                    if (z4) {
                                        RectF rectF2 = cn.P;
                                        rectF2.set(f2, dg2Var.getTop(), tt1Var.getMeasuredWidth(), dg2Var.getBottom());
                                        canvas2.drawRect(rectF2, oqaVar.b(dg2Var.getAlpha() * dg2Var.getHighlightAlpha(), 3));
                                    } else {
                                        int alpha = paint.getAlpha();
                                        paint.setAlpha((int) (dg2Var.getAlpha() * dg2Var.getHighlightAlpha() * alpha));
                                        canvas2.drawRect(0.0f, dg2Var.getTop() - dg2Var.getCompactMessageSpacing(), tt1Var.getMeasuredWidth(), dg2Var.getBottom(), paint);
                                        paint.setAlpha(alpha);
                                    }
                                    canvas2.restore();
                                }
                            } else {
                                int y = (int) dg2Var.getY();
                                canvas2.save();
                                if (currentPosition == null) {
                                    y -= dg2Var.getCompactMessageSpacing();
                                    i7 = dg2Var.getCompactMessageSpacing() + dg2Var.getMeasuredHeight();
                                    lh7Var2 = currentMessagesGroup2;
                                } else {
                                    int measuredHeight3 = dg2Var.getMeasuredHeight() + y;
                                    long j = 0;
                                    float f3 = 0.0f;
                                    float f4 = 0.0f;
                                    int i9 = 0;
                                    while (i9 < childCount) {
                                        View childAt2 = tt1Var.getChildAt(i9);
                                        int i10 = i9;
                                        if (childAt2 instanceof dg2) {
                                            dg2 dg2Var2 = (dg2) childAt2;
                                            if (dg2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                                ig7 backgroundDrawable2 = dg2Var2.getBackgroundDrawable();
                                                lh7Var3 = currentMessagesGroup2;
                                                int min = Math.min(y, (int) dg2Var2.getY());
                                                int max = Math.max(measuredHeight3, dg2Var2.getMeasuredHeight() + ((int) dg2Var2.getY()));
                                                y = min;
                                                long j2 = backgroundDrawable2.l;
                                                if (j2 > j) {
                                                    float x = dg2Var2.getX() + backgroundDrawable2.h;
                                                    f4 = dg2Var2.getY() + backgroundDrawable2.i;
                                                    f3 = x;
                                                    j = j2;
                                                }
                                                measuredHeight3 = max;
                                                i9 = i10 + 1;
                                                currentMessagesGroup2 = lh7Var3;
                                            }
                                        }
                                        lh7Var3 = currentMessagesGroup2;
                                        i9 = i10 + 1;
                                        currentMessagesGroup2 = lh7Var3;
                                    }
                                    lh7Var2 = currentMessagesGroup2;
                                    backgroundDrawable.j = f3;
                                    backgroundDrawable.k = f4 - y;
                                    i7 = measuredHeight3 - y;
                                }
                                int i11 = y + i7;
                                canvas2.clipRect(0, y, tt1Var.getMeasuredWidth(), i11);
                                Paint c2 = z6cVar != null ? z6cVar.c("paintChatMessageBackgroundSelected") : null;
                                if (c2 == null) {
                                    c2 = d7c.W0("paintChatMessageBackgroundSelected");
                                }
                                ux1 ux1Var2 = wx1Var.Ma;
                                if (ux1Var2 == null || ux1Var2.j || c2 == null || xwa.B0) {
                                    backgroundDrawable.b = null;
                                    backgroundDrawable.a.setColor(xwa.B0 ? d7c.q1(0.83f, d7c.u0(d7c.sd, ux1Var2)) : d7c.u0(d7c.sd, z6cVar));
                                } else {
                                    oqaVar.c(tt1Var.getMeasuredWidth(), wx1Var.q1.getBackgroundSizeY(), 0.0f, wx1Var.r7(0.0f));
                                    backgroundDrawable.b = oqaVar.b(1.0f, 3);
                                }
                                backgroundDrawable.setBounds(0, y, tt1Var.getMeasuredWidth(), i11);
                                backgroundDrawable.draw(canvas2);
                                canvas2.restore();
                            }
                        } else {
                            lh7Var2 = currentMessagesGroup2;
                        }
                        lh7Var4 = lh7Var2;
                    } else {
                        lh7Var2 = currentMessagesGroup2;
                        z2 = true;
                    }
                    if (wx1Var.h9 != dg2Var && lh7Var2 == null && dg2Var.M0()) {
                        canvas2.save();
                        canvas2.translate(dg2Var.getX(), dg2Var.getY() + dg2Var.getPaddingTop());
                        if (dg2Var.getScaleX() != 1.0f) {
                            canvas2.scale(dg2Var.getScaleX(), dg2Var.getScaleY(), dg2Var.getPivotX(), dg2Var.getHeight() >> 1);
                        }
                        dg2Var.N0(canvas2, z2, false);
                        canvas2.restore();
                    }
                } else if (childAt instanceof do1) {
                    do1 do1Var = (do1) childAt;
                    if (do1Var.T()) {
                        canvas2.save();
                        canvas2.translate(do1Var.getX(), do1Var.getY() + do1Var.getPaddingTop());
                        canvas2.scale(do1Var.getScaleX(), do1Var.getScaleY(), do1Var.getMeasuredWidth() / 2.0f, do1Var.getMeasuredHeight() / 2.0f);
                        canvas2.translate(wx1Var.u7() / 2.0f, 0.0f);
                        do1Var.D(canvas2, true);
                        do1Var.J(canvas2, true);
                        canvas2.restore();
                    }
                }
            }
            i8++;
        }
        View view = wx1Var.h9;
        lh7 currentMessagesGroup3 = view instanceof dg2 ? ((dg2) view).getCurrentMessagesGroup() : null;
        int i12 = 0;
        while (i12 < 3) {
            ArrayList arrayList = tt1Var.p3;
            arrayList.clear();
            if (i12 != i2 || wx1Var.E0.Z1) {
                int i13 = 0;
                while (i13 < childCount) {
                    View childAt3 = wx1Var.E0.getChildAt(i13);
                    if (childAt3 instanceof dg2) {
                        dg2 dg2Var3 = (dg2) childAt3;
                        if (childAt3.getY() <= wx1Var.E0.getHeight() && childAt3.getY() + childAt3.getHeight() >= 0.0f && dg2Var3.getVisibility() != i && (currentMessagesGroup = dg2Var3.getCurrentMessagesGroup()) != null) {
                            kh7 kh7Var = currentMessagesGroup.m;
                            int i14 = i12 == 0 ? 1 : 1;
                            if ((i12 != i14 || kh7Var.i) && ((i12 != 0 || !dg2Var3.getMessageObject().Z) && (i12 != 1 || dg2Var3.getMessageObject().Z))) {
                                boolean z5 = dg2Var3.Ya;
                                if (i12 != 2 ? !z5 : z5) {
                                    if (!arrayList.contains(currentMessagesGroup)) {
                                        kh7Var.a = 0;
                                        kh7Var.b = 0;
                                        kh7Var.c = 0;
                                        kh7Var.d = 0;
                                        kh7Var.l = false;
                                        kh7Var.k = false;
                                        kh7Var.m = dg2Var3;
                                        arrayList.add(currentMessagesGroup);
                                    }
                                    kh7Var.k = dg2Var3.V2();
                                    kh7Var.l = dg2Var3.U2();
                                    int backgroundDrawableLeft = dg2Var3.getBackgroundDrawableLeft() + dg2Var3.getLeft();
                                    int backgroundDrawableRight = dg2Var3.getBackgroundDrawableRight() + dg2Var3.getLeft();
                                    int backgroundDrawableTop = dg2Var3.getBackgroundDrawableTop() + dg2Var3.getPaddingTop() + dg2Var3.getTop();
                                    int backgroundDrawableBottom = dg2Var3.getBackgroundDrawableBottom() + dg2Var3.getPaddingTop() + dg2Var3.getTop();
                                    i6 = i;
                                    if ((dg2Var3.getCurrentPosition().l & 4) == 0) {
                                        backgroundDrawableTop -= cn.M(10.0f);
                                    }
                                    int i15 = backgroundDrawableTop;
                                    if ((dg2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = cn.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    int i16 = backgroundDrawableBottom;
                                    if (dg2Var3.Ya) {
                                        kh7Var.m = dg2Var3;
                                    }
                                    int i17 = kh7Var.b;
                                    if (i17 == 0 || i15 < i17) {
                                        kh7Var.b = i15;
                                    }
                                    int i18 = kh7Var.d;
                                    if (i18 == 0 || i16 > i18) {
                                        kh7Var.d = i16;
                                    }
                                    int i19 = kh7Var.a;
                                    if (i19 == 0 || backgroundDrawableLeft < i19) {
                                        kh7Var.a = backgroundDrawableLeft;
                                    }
                                    int i20 = kh7Var.c;
                                    if (i20 == 0 || backgroundDrawableRight > i20) {
                                        kh7Var.c = backgroundDrawableRight;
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
                    lh7 lh7Var5 = (lh7) arrayList.get(i21);
                    kh7 kh7Var2 = lh7Var5.m;
                    ArrayList arrayList2 = lh7Var5.d;
                    float X1 = kh7Var2.m.X1(true);
                    float f5 = kh7Var2.a + X1 + kh7Var2.e;
                    float f6 = kh7Var2.b + kh7Var2.f;
                    float f7 = kh7Var2.g + kh7Var2.c + X1;
                    float f8 = kh7Var2.d + kh7Var2.h;
                    if (!kh7Var2.j) {
                        f6 += kh7Var2.m.getTranslationY();
                        f8 += kh7Var2.m.getTranslationY();
                    }
                    float f9 = f6;
                    if (f8 > cn.M(20.0f) + wx1Var.E0.getMeasuredHeight()) {
                        f8 = cn.M(20.0f) + wx1Var.E0.getMeasuredHeight();
                    }
                    boolean z6 = (kh7Var2.m.getScaleX() == 1.0f && kh7Var2.m.getScaleY() == 1.0f) ? false : true;
                    if (z6) {
                        canvas2.save();
                        i4 = i21;
                        lh7Var = lh7Var5;
                        float f10 = f;
                        i5 = i12;
                        canvas2.scale(kh7Var2.m.getScaleX(), kh7Var2.m.getScaleY(), bs1.x(f7, f5, f10, f5), bs1.x(f8, f9, f10, f9));
                    } else {
                        i4 = i21;
                        lh7Var = lh7Var5;
                        i5 = i12;
                    }
                    int size = arrayList2.size();
                    int i22 = 0;
                    while (true) {
                        if (i22 >= size) {
                            z = true;
                            break;
                        }
                        qh7 qh7Var = (qh7) arrayList2.get(i22);
                        int i23 = i22;
                        if (wx1Var.s6[qh7.E0(qh7Var.k) == wx1Var.p6 ? (char) 0 : (char) 1].indexOfKey(qh7Var.i1()) < 0) {
                            z = false;
                            break;
                        }
                        i22 = i23 + 1;
                    }
                    float f11 = f8;
                    wx1 wx1Var2 = wx1Var;
                    lh7 lh7Var6 = lh7Var;
                    kh7Var2.m.L0(canvas, (int) f5, (int) f9, (int) f7, (int) f8, kh7Var2.k, kh7Var2.l, z, 0);
                    if (lh7Var6 != currentMessagesGroup3) {
                        kh7Var2.m = null;
                    }
                    kh7Var2.o = lh7Var6.c;
                    if (z6) {
                        canvas.restore();
                        for (int i24 = 0; i24 < childCount; i24++) {
                            View childAt4 = wx1Var2.E0.getChildAt(i24);
                            if (childAt4 instanceof dg2) {
                                dg2 dg2Var4 = (dg2) childAt4;
                                if (dg2Var4.getCurrentMessagesGroup() == lh7Var6) {
                                    int left = dg2Var4.getLeft();
                                    int top = dg2Var4.getTop();
                                    childAt4.setPivotX(((f7 - f5) / 2.0f) + (f5 - left));
                                    childAt4.setPivotY(((f11 - f9) / 2.0f) + (f9 - top));
                                }
                            }
                        }
                    }
                    canvas2 = canvas;
                    i21 = i4 + 1;
                    wx1Var = wx1Var2;
                    i12 = i5;
                    f = 2.0f;
                }
            } else {
                i3 = i;
            }
            i12++;
            tt1Var = this;
            canvas2 = canvas;
            wx1Var = wx1Var;
            f = f;
            i2 = 2;
            i = i3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016f  */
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
        wx1 wx1Var = this.J3;
        boolean z = 1;
        boolean z2 = false;
        if (size > 0) {
            for (int i = 0; i < size; i++) {
                dg2 dg2Var = (dg2) arrayList2.get(i);
                if (!wx1Var.fb(dg2Var, rectF)) {
                    canvas.save();
                    canvas.translate(dg2Var.X1(false) + dg2Var.getLeft(), dg2Var.getY() + dg2Var.getPaddingTop());
                    dg2Var.B1(dg2Var.a() ? dg2Var.getAlpha() : 1.0f, canvas, true);
                    canvas.restore();
                }
            }
            arrayList2.clear();
        }
        ArrayList arrayList3 = this.m3;
        int size2 = arrayList3.size();
        if (size2 > 0) {
            for (int i2 = 0; i2 < size2; i2++) {
                dg2 dg2Var2 = (dg2) arrayList3.get(i2);
                if (!wx1Var.fb(dg2Var2, rectF)) {
                    float X1 = dg2Var2.X1(false) + dg2Var2.getLeft();
                    float y = dg2Var2.getY() + dg2Var2.getPaddingTop();
                    float alpha = dg2Var2.a() ? dg2Var2.getAlpha() : 1.0f;
                    canvas.save();
                    canvas.translate(X1, y);
                    dg2Var2.setInvalidatesParent(true);
                    dg2Var2.i1(canvas, alpha);
                    dg2Var2.setInvalidatesParent(false);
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
                dg2 dg2Var3 = (dg2) arrayList4.get(i3);
                if (wx1Var.fb(dg2Var3, rectF)) {
                    arrayList = arrayList4;
                } else {
                    boolean z3 = (dg2Var3.getCurrentPosition() == null || (dg2Var3.getCurrentPosition().l & z) != 0) ? z2 : z;
                    float alpha2 = dg2Var3.a() ? dg2Var3.getAlpha() : 1.0f;
                    float X12 = dg2Var3.X1(z2) + dg2Var3.getLeft();
                    float y2 = dg2Var3.getY() + dg2Var3.getPaddingTop();
                    canvas.save();
                    lh7 currentMessagesGroup = dg2Var3.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        kh7 kh7Var = currentMessagesGroup.m;
                        if (kh7Var.j) {
                            float X13 = dg2Var3.X1(z);
                            float f4 = kh7Var.a + X13 + kh7Var.e;
                            arrayList = arrayList4;
                            float f5 = kh7Var.b + kh7Var.f;
                            float f6 = kh7Var.c + X13 + kh7Var.g;
                            float f7 = kh7Var.d + kh7Var.h;
                            if (wx1.Z7(dg2Var3)) {
                                f3 = cn.M(8.0f) + getMeasuredWidth();
                                f4 = 0.0f;
                            } else {
                                f3 = f6;
                            }
                            if (!kh7Var.j) {
                                f5 += dg2Var3.getTranslationY();
                                f7 += dg2Var3.getTranslationY();
                            }
                            canvas.clipRect(f4 + cn.M(8.0f), f5 + cn.M(8.0f), f3 - cn.M(8.0f), f7 - cn.M(8.0f));
                            if (dg2Var3.getTransitionParams().w0) {
                                canvas.translate(X12, y2);
                                dg2Var3.setInvalidatesParent(true);
                                dg2Var3.R0(alpha2, canvas, z3);
                                dg2Var3.setInvalidatesParent(false);
                            }
                            canvas.restore();
                        }
                    }
                    arrayList = arrayList4;
                    if (dg2Var3.getTransitionParams().w0) {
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
                dg2 dg2Var4 = (dg2) arrayList5.get(i4);
                if (!wx1Var.fb(dg2Var4, rectF)) {
                    boolean z4 = dg2Var4.getCurrentPosition() != null && (dg2Var4.getCurrentPosition().l & 1) == 0;
                    float alpha3 = dg2Var4.a() ? dg2Var4.getAlpha() : 1.0f;
                    float X14 = dg2Var4.X1(false) + dg2Var4.getLeft();
                    float y3 = dg2Var4.getY() + dg2Var4.getPaddingTop();
                    canvas.save();
                    lh7 currentMessagesGroup2 = dg2Var4.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 != null) {
                        kh7 kh7Var2 = currentMessagesGroup2.m;
                        if (kh7Var2.j) {
                            float X15 = dg2Var4.X1(true);
                            float f8 = kh7Var2.a + X15 + kh7Var2.e;
                            float f9 = kh7Var2.b + kh7Var2.f;
                            float f10 = kh7Var2.c + X15 + kh7Var2.g;
                            float f11 = kh7Var2.d + kh7Var2.h;
                            if (wx1.Z7(dg2Var4)) {
                                f2 = cn.M(f) + getMeasuredWidth();
                                f8 = 0.0f;
                            } else {
                                f2 = f10;
                            }
                            if (!kh7Var2.j) {
                                f9 += dg2Var4.getTranslationY();
                                f11 += dg2Var4.getTranslationY();
                            }
                            canvas.clipRect(f8 + cn.M(f), f9 + cn.M(f), f2 - cn.M(f), f11 - cn.M(f));
                        }
                    }
                    if (!z4 && dg2Var4.getTransitionParams().w0) {
                        canvas.translate(X14, y3);
                        dg2Var4.setInvalidatesParent(true);
                        dg2Var4.r1(canvas, alpha3, null);
                        dg2Var4.W0(canvas, alpha3);
                        dg2Var4.setInvalidatesParent(false);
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
        wx1 wx1Var = this.J3;
        if (!z || (velocityTracker = wx1Var.J9) == null) {
            f = 0.0f;
        } else {
            velocityTracker.computeCurrentVelocity(1000);
            f = wx1Var.J9.getXVelocity();
        }
        VelocityTracker velocityTracker2 = wx1Var.J9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            wx1Var.J9 = null;
        }
        wx1Var.G9 = false;
        wx1Var.G0.R = true;
        zjc zjcVar = wx1Var.r0;
        if (zjcVar != null) {
            zjcVar.settle(f);
        }
    }

    public final void L1(MotionEvent motionEvent) {
        TLRPC.Chat chat;
        lh7 a7;
        qh7 qh7Var;
        boolean z;
        ArrayList arrayList;
        TLRPC.Chat chat2;
        boolean z2;
        wx1 wx1Var = this.J3;
        if (motionEvent != null) {
            wx1Var.V4 = true;
        }
        if (wx1Var.s8() && wx1Var.D9 == null) {
            if (motionEvent == null) {
                if (wx1Var.G9) {
                    K1(false);
                }
                wx1Var.F9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) wx1Var).inPreviewMode;
                    boolean z3 = (z2 || wx1Var.G7() || motionEvent.getX() < ((float) getMeasuredWidth()) * 0.55f) ? false : true;
                    wx1Var.F9 = z3;
                    if (z3) {
                        wx1Var.G9 = false;
                        wx1Var.H9 = motionEvent.getX();
                        wx1Var.I9 = motionEvent.getY();
                        VelocityTracker velocityTracker = wx1Var.J9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        wx1Var.J9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                    wx1Var.G9 = false;
                } else if (wx1Var.F9 || wx1Var.G9) {
                    if (actionMasked != 2) {
                        if (actionMasked == 1 || actionMasked == 3) {
                            if (wx1Var.G9) {
                                VelocityTracker velocityTracker2 = wx1Var.J9;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.addMovement(motionEvent);
                                }
                                K1(actionMasked == 1);
                            }
                            wx1Var.F9 = false;
                            return;
                        }
                        return;
                    }
                    VelocityTracker velocityTracker3 = wx1Var.J9;
                    if (velocityTracker3 != null) {
                        velocityTracker3.addMovement(motionEvent);
                    }
                    float x = motionEvent.getX() - wx1Var.H9;
                    float abs = Math.abs(motionEvent.getY() - wx1Var.I9);
                    if (!wx1Var.F9 || wx1Var.G9 || getScrollState() != 0 || x > (-cn.d1(true, 0.4f)) || Math.abs(x) / 3.0f <= abs || wx1Var.J6() == null) {
                        if (wx1Var.G9) {
                            wx1Var.r0.setProgress((-(motionEvent.getX() - wx1Var.H9)) / wx1Var.r0.getContentWidth());
                            return;
                        }
                        return;
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    super.onInterceptTouchEvent(obtain2);
                    obtain2.recycle();
                    wx1Var.G0.R = false;
                    wx1Var.F9 = false;
                    wx1Var.G9 = true;
                    wx1Var.H9 = motionEvent.getX();
                    zjc zjcVar = wx1Var.r0;
                    ValueAnimator valueAnimator = zjcVar.N;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        zjcVar.N = null;
                    }
                    cn.x1(wx1Var.q1);
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        return;
                    }
                    return;
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !wx1Var.K9 && !wx1Var.E9 && wx1Var.D9 == null) {
            z = ((e) wx1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof dg2)) {
                    if (!(pressedChildView instanceof qk2)) {
                        return;
                    }
                    qk2 qk2Var = (qk2) pressedChildView;
                    float x2 = motionEvent.getX() - pressedChildView.getX();
                    float y = motionEvent.getY() - pressedChildView.getY();
                    if (!qk2Var.k0()) {
                        return;
                    }
                    cbd cbdVar = qk2Var.H0;
                    float f = (x2 - qk2Var.C0) - (qk2Var.M / 2.0f);
                    float paddingTop = (y - qk2Var.D0) - qk2Var.getPaddingTop();
                    bbd bbdVar = cbdVar.m;
                    if (bbdVar != null && bbdVar.n && cbdVar.w.contains((int) f, (int) paddingTop)) {
                        return;
                    }
                }
                if (wx1Var.D9 != null) {
                    wx1Var.Nc(0.0f);
                }
                wx1Var.D9 = pressedChildView;
                qh7 a = lje.a(pressedChildView);
                boolean U4 = wx1Var.U4(a);
                int i = wx1Var.k4;
                if ((i != 0 && i != 5 && i != 8 && (i != 3 || wx1Var.w4 != wx1Var.getUserConfig().e())) || (((arrayList = wx1Var.t4) != null && arrayList.contains(a)) || ((wx1Var.g7(a) == 1 && (qh7.E0(a.k) == wx1Var.h7 || a.A5())) || ((wx1Var.h == null && a.i1() < 0) || (((chat2 = wx1Var.e) != null && fh2.c0(chat2) && !U4) || wx1Var.G7() || (qh7.o3(a.k) && a.Z3())))))) {
                    wx1Var.Nc(0.0f);
                    wx1Var.D9 = null;
                    return;
                } else {
                    this.s3 = motionEvent.getPointerId(0);
                    wx1Var.E9 = true;
                    this.q3 = (int) motionEvent.getX();
                    this.r3 = (int) motionEvent.getY();
                    return;
                }
            }
        }
        if (wx1Var.D9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.s3) {
            int max = Math.max(cn.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.q3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.r3);
            if (getScrollState() == 0 && wx1Var.E9 && !wx1Var.K9 && max <= (-cn.d1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                wx1Var.D9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                wx1Var.G0.R = false;
                wx1Var.E9 = false;
                wx1Var.K9 = true;
                this.q3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            }
            if (wx1Var.K9) {
                if (Math.abs(max) < cn.M(50.0f)) {
                    this.w3 = false;
                } else if (!this.w3) {
                    try {
                        performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    this.w3 = true;
                }
                float f2 = max;
                wx1Var.Nc(f2);
                qh7 a2 = lje.a(wx1Var.D9);
                if (a2 != null && (a2.s4() || qh7.X4(a2.k))) {
                    wx1Var.Kd(false, false);
                }
                View view = wx1Var.D9;
                if (view instanceof dg2) {
                    M1((dg2) view, f2);
                }
                invalidate();
                return;
            }
            return;
        }
        if (wx1Var.D9 != null) {
            if (motionEvent != null) {
                if (motionEvent.getPointerId(0) != this.s3) {
                    return;
                }
                if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1 && motionEvent.getAction() != 6) {
                    return;
                }
            }
            if (motionEvent != null && motionEvent.getAction() != 3) {
                View view2 = wx1Var.D9;
                if (Math.abs(view2 instanceof dg2 ? ((dg2) view2).X1(false) : view2 instanceof qk2 ? ((qk2) view2).getWalletSlidingOffset() : 0.0f) >= cn.M(50.0f)) {
                    qh7 a3 = lje.a(wx1Var.D9);
                    boolean U42 = wx1Var.U4(a3);
                    nu1 nu1Var = wx1Var.h1;
                    if ((nu1Var == null || nu1Var.getVisibility() != 0 || ((wx1Var.b1 && U42) || a3.Y1)) && ((chat = wx1Var.e) == null || ((!fh2.r0(chat) || wx1Var.r8()) && ((!fh2.T(wx1Var.e) || fh2.w(5, wx1Var.e) || wx1Var.e.megagroup) && fh2.n(wx1Var.e))))) {
                        wx1Var.pc(lje.a(wx1Var.D9));
                    } else {
                        if (a3.g1() != 0 && (a7 = wx1Var.a7(a3.g1())) != null && (qh7Var = a7.h) != null) {
                            a3 = qh7Var;
                        }
                        wx1Var.J5 = a3;
                        Bundle k = pl4.k(3, "onlySelect", "dialogsType", true);
                        k.putBoolean("quote", true);
                        k.putBoolean("reply_to", true);
                        wx1Var.eb(k, a3);
                        k.putInt("messagesCount", 1);
                        k.putBoolean("canSelectTopics", true);
                        eq3 eq3Var = new eq3(k);
                        eq3Var.H2 = wx1Var;
                        wx1Var.presentFragment(eq3Var);
                    }
                }
            }
            View view3 = wx1Var.D9;
            float slidingOffsetX = view3 instanceof dg2 ? ((dg2) view3).getSlidingOffsetX() : view3 instanceof qk2 ? ((qk2) view3).getWalletSlidingOffset() : 0.0f;
            this.v3 = slidingOffsetX;
            if (slidingOffsetX == 0.0f) {
                wx1Var.D9 = null;
            }
            this.t3 = System.currentTimeMillis();
            this.u3 = 0.0f;
            invalidate();
            wx1Var.E9 = false;
            wx1Var.K9 = false;
            wx1Var.G0.R = true;
        }
    }

    @Override // un9
    public final boolean M0(View view) {
        return (view.getVisibility() == 4 || view.getVisibility() == 8) ? false : true;
    }

    public final void M1(dg2 dg2Var, float f) {
        lh7 currentMessagesGroup = dg2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != dg2Var && (childAt instanceof dg2)) {
                dg2 dg2Var2 = (dg2) childAt;
                if (dg2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    dg2Var2.setSlidingOffset(f);
                    dg2Var2.invalidate();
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

    @Override // un9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        wx1 wx1Var = this.J3;
        wx1Var.Q8 = null;
        canvas.save();
        this.I1.setEmpty();
        if (wx1Var.va != 0.0f) {
            int save = canvas.save();
            float measuredHeight = (-wx1Var.va) - (wx1Var.Ca != 0.0f ? (wx1Var.E0.getMeasuredHeight() - wx1Var.va) * wx1Var.Ca : 0.0f);
            wx1Var.hb = measuredHeight;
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
    
        if ((java.lang.System.currentTimeMillis() - r1.j7) <= 200) goto L8;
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
        throw new UnsupportedOperationException("Method not decompiled: tt1.draw(android.graphics.Canvas):void");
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
    /* JADX WARN: Type inference failed for: r0v45, types: [ww5] */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v53, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v54, types: [ww5] */
    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        dg2 dg2Var;
        boolean z;
        int i;
        dg2 dg2Var2;
        do1 do1Var;
        int i2;
        lh7 lh7Var;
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
        lh7 lh7Var2;
        ?? r0;
        int b2;
        int i3;
        float x;
        float y;
        int i4;
        byte b3;
        qh7 qh7Var;
        wx1 wx1Var = this.J3;
        if (wx1Var.o8()) {
            invalidate();
        }
        boolean z8 = view == wx1Var.h9;
        if (view instanceof dg2) {
            dg2Var = (dg2) view;
            z = dg2Var.Hb.x0;
        } else {
            dg2Var = null;
            z = false;
        }
        if (((view.getY() > getMeasuredHeight() || view.getY() + view.getMeasuredHeight() < 0.0f) && !z) || view.getVisibility() == 4 || view.getVisibility() == 8) {
            z8 = true;
        }
        if (view instanceof dg2) {
            dg2Var2 = (dg2) view;
            if (wx1Var.J6.contains(dg2Var2)) {
                z8 = true;
            }
            ih7 currentPosition = dg2Var2.getCurrentPosition();
            lh7Var = dg2Var2.getCurrentMessagesGroup();
            if (currentPosition != null) {
                int i5 = currentPosition.e;
                int i6 = currentPosition.i;
                if (i5 != i6 && i6 == 1000 && currentPosition.m == null && lh7Var.b) {
                    i = dg2Var2.getBackgroundDrawableLeft();
                    i4 = 0;
                    b3 = dg2Var2.P1;
                    if (b3 != 7) {
                    }
                    wx1Var.Q8 = dg2Var2;
                    if (!z8) {
                    }
                    if (z8) {
                    }
                    i2 = i4;
                    do1Var = null;
                } else if (currentPosition.m != null) {
                    i4 = view.getBottom() - cn.M((dg2Var2.U2() ? 1 : 0) + 1);
                    i = 0;
                    b3 = dg2Var2.P1;
                    if ((b3 != 7 || b3 == 4) && (qh7Var = dg2Var2.W5) != null && qh7Var.D != 5 && MediaController.x().H(dg2Var2.W5)) {
                        wx1Var.Q8 = dg2Var2;
                    }
                    if (!z8) {
                        View view2 = wx1Var.h9;
                        if (view2 instanceof dg2) {
                            dg2 dg2Var3 = (dg2) view2;
                            if (dg2Var3.getCurrentMessagesGroup() != null && dg2Var3.getCurrentMessagesGroup() == lh7Var) {
                                z8 = true;
                            }
                        }
                    }
                    if (z8) {
                        dg2Var2.getPhotoImage().getClass();
                    }
                    i2 = i4;
                    do1Var = null;
                }
            }
            i = 0;
            i4 = 0;
            b3 = dg2Var2.P1;
            if (b3 != 7) {
            }
            wx1Var.Q8 = dg2Var2;
            if (!z8) {
            }
            if (z8) {
            }
            i2 = i4;
            do1Var = null;
        } else {
            if (view instanceof do1) {
                do1Var = (do1) view;
                i = 0;
                dg2Var2 = null;
            } else {
                i = 0;
                dg2Var2 = null;
                do1Var = null;
            }
            i2 = 0;
            lh7Var = null;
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
            boolean z9 = (dg2Var2 == null || dg2Var2.Hb.y1 || lh7Var == null || !lh7Var.m.j) ? false : true;
            if (z9) {
                canvas.save();
                float X1 = dg2Var2.X1(true);
                kh7 kh7Var = lh7Var.m;
                z2 = true;
                float f6 = kh7Var.a + X1 + kh7Var.e;
                float f7 = kh7Var.b + kh7Var.f;
                float f8 = kh7Var.c + X1;
                f = 0.0f;
                float f9 = f8 + kh7Var.g;
                float f10 = kh7Var.d + kh7Var.h;
                if (wx1.Z7(dg2Var2)) {
                    f9 = cn.M(8.0f) + getMeasuredWidth();
                    f6 = 0.0f;
                }
                canvas.clipRect(f6 + cn.M(4.0f), f7 + cn.M(4.0f), f9 - cn.M(4.0f), f10 - cn.M(4.0f));
            } else {
                z2 = true;
                f = 0.0f;
            }
            if (dg2Var2 != null) {
                kg2 kg2Var = dg2Var2.Hb;
                if (kg2Var.y1) {
                    canvas.save();
                    canvas.translate(dg2Var2.getX(), dg2Var2.getY());
                    dg2Var2.e1(canvas);
                    canvas.restore();
                    z3 = kg2Var.h;
                } else if (z9) {
                    z3 = super.drawChild(canvas, view, j);
                }
                if (z9) {
                    canvas.restore();
                }
                if (dg2Var2 == null && dg2Var2.s2()) {
                    canvas.save();
                    canvas.translate(dg2Var2.getX(), dg2Var2.getPaddingTopAnimated() + dg2Var2.getY());
                    dg2Var2.j1(canvas);
                    canvas.restore();
                } else if (do1Var != null) {
                    canvas.save();
                    canvas.translate(do1Var.getX(), do1Var.getY());
                    do1Var.I(canvas);
                    canvas.restore();
                }
            }
            z3 = super.drawChild(canvas, view, j);
            if (z9) {
            }
            if (dg2Var2 == null) {
            }
            if (do1Var != null) {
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
        if (dg2Var2 != null) {
            dg2Var2.T0(canvas);
        }
        if (view.getTranslationY() != f2) {
            canvas.restore();
        }
        if (view.getTranslationY() != f2) {
            canvas.save();
            canvas.translate(f2, view.getTranslationY());
        }
        if (dg2Var2 != null) {
            qh7 messageObject = dg2Var2.getMessageObject();
            ih7 currentPosition2 = dg2Var2.getCurrentPosition();
            if (!z8) {
                if (currentPosition2 != null) {
                    if (!currentPosition2.h) {
                        if (currentPosition2.a == 0) {
                        }
                        if (currentPosition2 == null || dg2Var2.getTransitionParams().D0 || dg2Var2.getTransitionParams().x0) {
                            if (currentPosition2 != null || (currentPosition2.l & dg2Var2.z()) != 0) {
                                this.n3.add(dg2Var2);
                            }
                            if (currentPosition2 != null) {
                                int i7 = currentPosition2.l;
                                if ((i7 & 8) != 0) {
                                }
                            }
                            this.o3.add(dg2Var2);
                        }
                        if (wx1Var.P8 != null && ((messageObject.s4() || qh7.X4(messageObject.k)) && !messageObject.f5() && MediaController.x().H(messageObject))) {
                            ImageReceiver photoImage = dg2Var2.getPhotoImage();
                            x = dg2Var2.getX() + photoImage.O0;
                            y = (wx1Var.E0.getY() + ((dg2Var2.getY() + dg2Var2.getPaddingTop()) + photoImage.P0)) - wx1Var.P8.getTop();
                            if (wx1Var.P8.getTranslationX() == x || wx1Var.P8.getTranslationY() != y) {
                                wx1Var.P8.setTranslationX(x);
                                wx1Var.P8.setTranslationY(y);
                                wx1Var.fragmentView.invalidate();
                                wx1Var.P8.invalidate();
                            }
                        }
                    }
                }
                if (currentPosition2 == null || currentPosition2.h) {
                    this.l3.add(dg2Var2);
                }
                if ((currentPosition2 == null || (currentPosition2.a == 0 && currentPosition2.c == 0)) && dg2Var2.r2()) {
                    this.m3.add(dg2Var2);
                }
                if (currentPosition2 == null) {
                }
                if (currentPosition2 != null) {
                }
                this.n3.add(dg2Var2);
                if (currentPosition2 != null) {
                }
                this.o3.add(dg2Var2);
                if (wx1Var.P8 != null) {
                    ImageReceiver photoImage2 = dg2Var2.getPhotoImage();
                    x = dg2Var2.getX() + photoImage2.O0;
                    y = (wx1Var.E0.getY() + ((dg2Var2.getY() + dg2Var2.getPaddingTop()) + photoImage2.P0)) - wx1Var.P8.getTop();
                    if (wx1Var.P8.getTranslationX() == x) {
                    }
                    wx1Var.P8.setTranslationX(x);
                    wx1Var.P8.setTranslationY(y);
                    wx1Var.fragmentView.invalidate();
                    wx1Var.P8.invalidate();
                }
            }
        }
        if (dg2Var != null) {
            qh7 messageObject2 = dg2Var.getMessageObject();
            ih7 currentPosition3 = dg2Var.getCurrentPosition();
            ImageReceiver avatarImage = dg2Var.getAvatarImage();
            if (avatarImage != null && wx1Var.t7() < 1.0f) {
                lh7 A7 = wx1Var.A7(messageObject2);
                if (!dg2Var.getMessageObject().Z) {
                    wx1Var.E0.getClass();
                    if (RecyclerView.U(view) != -1) {
                        z5 = z2;
                        z6 = (!wx1Var.E0.Z1 || (A7 != null && A7.m.j)) ? z2 : false;
                        paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                        if (dg2Var.j()) {
                            if (dg2Var.Ya) {
                                b2 = ((SparseArray) wx1Var.w9.j).indexOfValue(view);
                                if (b2 >= 0) {
                                    b2 = ((SparseArray) wx1Var.w9.j).keyAt(b2);
                                }
                            } else {
                                b2 = wx1Var.E0.W(view).b();
                            }
                            if (b2 >= 0) {
                                if (A7 != null) {
                                    ArrayList arrayList = A7.e;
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
                                                if (((ih7) arrayList.get(i8)).c > currentPosition3.d) {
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
                                        if (dg2Var.Ya) {
                                            if (wx1Var.E0.N(i3) != null) {
                                                if (view.getTranslationY() != 0.0f) {
                                                    canvas.restore();
                                                }
                                                avatarImage.u0(false, false);
                                                return z4;
                                            }
                                        } else if (((View) ((SparseArray) wx1Var.w9.j).get(i3)) != null) {
                                            if (view.getTranslationY() != 0.0f) {
                                                canvas.restore();
                                            }
                                            avatarImage.u0(false, false);
                                            return z4;
                                        }
                                        checkBoxTranslation = dg2Var.getCheckBoxTranslation() + dg2Var.getSlidingOffsetX();
                                        layoutHeight = (int) (dg2Var2.getLayoutHeight() + dg2Var2.getTransitionParams().j0 + ((int) (dg2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                        int measuredHeight = wx1Var.E0.getMeasuredHeight() - wx1Var.E0.getPaddingBottom();
                                        boolean z10 = ((!dg2Var.q1 || dg2Var.r1) && checkBoxTranslation == 0.0f) ? z2 : false;
                                        if (!dg2Var.W2() || dg2Var.getTransitionParams().n2) {
                                            if (dg2Var.getTransitionParams().n2) {
                                                float f11 = dg2Var.getTransitionParams().N1;
                                                if (!dg2Var.W2()) {
                                                    f11 = f4 - f11;
                                                }
                                                layoutHeight = (int) pl4.z(f4, f11, Math.min(layoutHeight, measuredHeight), layoutHeight * f11);
                                            }
                                        } else if (layoutHeight > measuredHeight) {
                                            layoutHeight = measuredHeight;
                                        }
                                        if (!z6 && view.getTranslationY() != 0.0f) {
                                            canvas.restore();
                                        }
                                        if (dg2Var.f()) {
                                            if (dg2Var.Ya) {
                                                b = ((SparseArray) wx1Var.w9.j).indexOfValue(view);
                                                if (b >= 0) {
                                                    b = ((SparseArray) wx1Var.w9.j).keyAt(b);
                                                }
                                            } else {
                                                b = wx1Var.E0.W(view).b();
                                            }
                                            if (b >= 0) {
                                                int i9 = b;
                                                float f12 = checkBoxTranslation;
                                                dg2 dg2Var4 = dg2Var;
                                                int i10 = 0;
                                                while (i10 < 20) {
                                                    i10++;
                                                    if (A7 != null) {
                                                        ArrayList arrayList2 = A7.e;
                                                        if (currentPosition3 != null) {
                                                            int indexOf2 = arrayList2.indexOf(currentPosition3);
                                                            if (indexOf2 < 0) {
                                                                break;
                                                            }
                                                            arrayList2.size();
                                                            lh7Var2 = A7;
                                                            if ((currentPosition3.l & 4) != 0) {
                                                                i9 = i9 + indexOf2 + 1;
                                                            } else {
                                                                i9++;
                                                                for (int i11 = indexOf2 - 1; i11 >= 0 && ((ih7) arrayList2.get(i11)).d >= currentPosition3.c; i11--) {
                                                                    i9++;
                                                                }
                                                            }
                                                            if (!dg2Var4.h()) {
                                                                ?? r02 = (View) ((SparseArray) wx1Var.w9.j).get(i9);
                                                                if (r02 == 0) {
                                                                    break;
                                                                }
                                                                paddingTop = r02.getPaddingTop() + r02.getTop();
                                                                if (!(r02 instanceof ww5)) {
                                                                    break;
                                                                }
                                                                r0 = (ww5) r02;
                                                                checkBoxTranslation = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation <= 0.0f) {
                                                                    checkBoxTranslation = f12;
                                                                }
                                                                if (!r0.f()) {
                                                                    dg2Var = r0;
                                                                    break;
                                                                }
                                                                f12 = checkBoxTranslation;
                                                                dg2Var4 = r0;
                                                                A7 = lh7Var2;
                                                            } else {
                                                                vo9 N = wx1Var.E0.N(i9);
                                                                if (N == null) {
                                                                    break;
                                                                }
                                                                ?? r03 = N.a;
                                                                paddingTop = r03.getPaddingTop() + r03.getTop();
                                                                if (!(r03 instanceof dg2)) {
                                                                    break;
                                                                }
                                                                r0 = (ww5) r03;
                                                                checkBoxTranslation = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation <= 0.0f) {
                                                                    checkBoxTranslation = f12;
                                                                }
                                                                if (!r0.f()) {
                                                                    dg2Var = r0;
                                                                    break;
                                                                }
                                                                f12 = checkBoxTranslation;
                                                                dg2Var4 = r0;
                                                                A7 = lh7Var2;
                                                            }
                                                        }
                                                    }
                                                    lh7Var2 = A7;
                                                    i9++;
                                                    if (!dg2Var4.h()) {
                                                    }
                                                }
                                                dg2Var = dg2Var4;
                                                checkBoxTranslation = f12;
                                            }
                                        }
                                        if (layoutHeight - cn.M(48.0f) < paddingTop) {
                                            layoutHeight = cn.M(48.0f) + paddingTop;
                                        }
                                        if (!dg2Var.j()) {
                                            int bottom = z6 ? view.getBottom() : (int) (dg2Var.getDeltaBottom() + dg2Var.getY() + dg2Var.getMeasuredHeight());
                                            if (layoutHeight > bottom) {
                                                layoutHeight = bottom;
                                            }
                                        }
                                        canvas.save();
                                        if (checkBoxTranslation != 0.0f) {
                                            canvas.translate(checkBoxTranslation, 0.0f);
                                        }
                                        if (dg2Var instanceof dg2) {
                                            dg2 dg2Var5 = dg2Var;
                                            if (dg2Var5.getCurrentMessagesGroup() != null && dg2Var5.getCurrentMessagesGroup().m.j) {
                                                layoutHeight = (int) (layoutHeight - dg2Var5.getTranslationY());
                                            }
                                        }
                                        if (z7) {
                                            avatarImage.P0 = layoutHeight - cn.M(44.0f);
                                        }
                                        if (dg2Var.a()) {
                                            f5 = 1.0f;
                                            avatarImage.setAlpha(1.0f - wx1Var.t7());
                                        } else {
                                            avatarImage.setAlpha(dg2Var.getAlpha() * (1.0f - wx1Var.t7()));
                                            canvas.scale(dg2Var.getScaleX(), dg2Var.getScaleY(), dg2Var.getPivotX() + dg2Var.getX(), dg2Var.getY() + (dg2Var.getHeight() >> 1));
                                            f5 = 1.0f;
                                        }
                                        if (z7) {
                                            avatarImage.u0(z2, false);
                                        }
                                        if (wx1Var.t7() <= 0.0f) {
                                            canvas.scale(f5 - wx1Var.t7(), f5 - wx1Var.t7(), avatarImage.v(), avatarImage.w());
                                            f3 = 0.0f;
                                            canvas.translate(wx1Var.t7() * cn.M(24.0f), 0.0f);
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
                                if (dg2Var.Ya) {
                                }
                                checkBoxTranslation = dg2Var.getCheckBoxTranslation() + dg2Var.getSlidingOffsetX();
                                layoutHeight = (int) (dg2Var2.getLayoutHeight() + dg2Var2.getTransitionParams().j0 + ((int) (dg2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                int measuredHeight2 = wx1Var.E0.getMeasuredHeight() - wx1Var.E0.getPaddingBottom();
                                if (dg2Var.q1) {
                                }
                                if (dg2Var.W2()) {
                                }
                                if (dg2Var.getTransitionParams().n2) {
                                }
                                if (!z6) {
                                    canvas.restore();
                                }
                                if (dg2Var.f()) {
                                }
                                if (layoutHeight - cn.M(48.0f) < paddingTop) {
                                }
                                if (!dg2Var.j()) {
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                }
                                if (dg2Var instanceof dg2) {
                                }
                                if (z7) {
                                }
                                if (dg2Var.a()) {
                                }
                                if (z7) {
                                }
                                if (wx1Var.t7() <= 0.0f) {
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
                        checkBoxTranslation = dg2Var.getCheckBoxTranslation() + dg2Var.getSlidingOffsetX();
                        layoutHeight = (int) (dg2Var2.getLayoutHeight() + dg2Var2.getTransitionParams().j0 + ((int) (dg2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                        int measuredHeight22 = wx1Var.E0.getMeasuredHeight() - wx1Var.E0.getPaddingBottom();
                        if (dg2Var.q1) {
                        }
                        if (dg2Var.W2()) {
                        }
                        if (dg2Var.getTransitionParams().n2) {
                        }
                        if (!z6) {
                        }
                        if (dg2Var.f()) {
                        }
                        if (layoutHeight - cn.M(48.0f) < paddingTop) {
                        }
                        if (!dg2Var.j()) {
                        }
                        canvas.save();
                        if (checkBoxTranslation != 0.0f) {
                        }
                        if (dg2Var instanceof dg2) {
                        }
                        if (z7) {
                        }
                        if (dg2Var.a()) {
                        }
                        if (z7) {
                        }
                        if (wx1Var.t7() <= 0.0f) {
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
                if (wx1Var.E0.Z1) {
                }
                paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                if (dg2Var.j()) {
                }
                z4 = z3;
                z7 = z5;
                f4 = 1.0f;
                checkBoxTranslation = dg2Var.getCheckBoxTranslation() + dg2Var.getSlidingOffsetX();
                layoutHeight = (int) (dg2Var2.getLayoutHeight() + dg2Var2.getTransitionParams().j0 + ((int) (dg2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                int measuredHeight222 = wx1Var.E0.getMeasuredHeight() - wx1Var.E0.getPaddingBottom();
                if (dg2Var.q1) {
                }
                if (dg2Var.W2()) {
                }
                if (dg2Var.getTransitionParams().n2) {
                }
                if (!z6) {
                }
                if (dg2Var.f()) {
                }
                if (layoutHeight - cn.M(48.0f) < paddingTop) {
                }
                if (!dg2Var.j()) {
                }
                canvas.save();
                if (checkBoxTranslation != 0.0f) {
                }
                if (dg2Var instanceof dg2) {
                }
                if (z7) {
                }
                if (dg2Var.a()) {
                }
                if (z7) {
                }
                if (wx1Var.t7() <= 0.0f) {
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
        lh2 lh2Var;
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
        tt1 tt1Var;
        wx1 wx1Var;
        float f7;
        float f8;
        float f9;
        float f10;
        oqa oqaVar;
        float f11;
        Paint paint;
        int i6;
        int i7;
        float f12;
        Drawable drawable;
        float f13;
        super.onDraw(canvas);
        wx1 wx1Var2 = this.J3;
        View view = wx1Var2.D9;
        if (view != null) {
            float slidingOffsetX = view instanceof dg2 ? ((dg2) view).getSlidingOffsetX() : view instanceof qk2 ? ((qk2) view).getWalletSlidingOffset() : 0.0f;
            if (!wx1Var2.E9 && !wx1Var2.K9 && this.v3 != 0.0f && slidingOffsetX != 0.0f) {
                long currentTimeMillis = System.currentTimeMillis();
                float f14 = ((currentTimeMillis - this.t3) / 180.0f) + this.u3;
                this.u3 = f14;
                if (f14 > 1.0f) {
                    this.u3 = 1.0f;
                    f14 = 1.0f;
                }
                this.t3 = currentTimeMillis;
                float interpolation = (1.0f - cn.F.getInterpolation(f14)) * this.v3;
                if (interpolation == 0.0f) {
                    this.v3 = 0.0f;
                }
                View view2 = wx1Var2.D9;
                if (view2 instanceof dg2) {
                    M1((dg2) view2, interpolation);
                }
                wx1Var2.Nc(interpolation);
                qh7 a = lje.a(wx1Var2.D9);
                if (a != null && (a.s4() || qh7.X4(a.k))) {
                    wx1Var2.Kd(false, false);
                }
                float f15 = this.u3;
                if (f15 == 1.0f || f15 == 0.0f) {
                    wx1Var2.Nc(0.0f);
                    wx1Var2.D9 = null;
                }
                invalidate();
            }
            if (wx1Var2.D9 != null && Thread.currentThread() == Looper.getMainLooper().getThread()) {
                rt4 rt4Var = this.B3;
                float f16 = rt4Var.a;
                float f17 = this.x3;
                float f18 = f16 / f17;
                if (f18 > 1.0f) {
                    this.F3 = true;
                }
                View view3 = wx1Var2.D9;
                float X1 = view3 instanceof dg2 ? ((dg2) view3).X1(false) : view3 instanceof qk2 ? ((qk2) view3).getWalletSlidingOffset() : 0.0f;
                rt4 rt4Var2 = this.z3;
                float f19 = rt4Var2.a;
                f3 = 255.0f;
                rt4 rt4Var3 = this.D3;
                f4 = 2.0f;
                h8b h8bVar = this.E3;
                h8b h8bVar2 = this.C3;
                if (f19 == 0.0f) {
                    h8bVar2.d();
                    wx1Var = wx1Var2;
                    i = 2;
                    h8bVar2.m.i = 0.0d;
                    rt4Var.a = 0.0f;
                    h8bVar.d();
                    h8bVar.m.i = 0.0d;
                    rt4Var3.a = 0.0f;
                    this.F3 = false;
                } else {
                    wx1Var = wx1Var2;
                    i = 2;
                }
                float a2 = ((float) h8bVar2.m.i) != f17 ? igf.a(((-X1) - cn.M(20.0f)) / cn.M(30.0f), 0.0f, 1.0f) : 1.0f;
                if (a2 == 1.0f) {
                    i8b i8bVar = h8bVar2.m;
                    f7 = 20.0f;
                    f8 = a2;
                    if (((float) i8bVar.i) != f17) {
                        double d = f17;
                        i8bVar.i = d;
                        h8bVar2.h();
                        h8bVar.m.i = d;
                        h8bVar.h();
                    }
                } else {
                    f7 = 20.0f;
                    f8 = a2;
                }
                float f20 = X1 <= ((float) (-cn.M(f7))) ? f17 : 0.0f;
                h8b h8bVar3 = this.A3;
                i8b i8bVar2 = h8bVar3.m;
                if (f20 != ((float) i8bVar2.i)) {
                    i8bVar2.i = f20;
                    if (!h8bVar3.f) {
                        h8bVar3.h();
                    }
                }
                float f21 = rt4Var2.a / f17;
                wx1Var2 = wx1Var;
                qh7 a3 = lje.a(wx1Var2.D9);
                float measuredWidth = (X1 * ((a3 == null || !a3.Z3()) ? 1.0f : 0.5f)) + getMeasuredWidth();
                float measuredHeight = (wx1Var2.D9.getMeasuredHeight() / 2.0f) + wx1Var2.D9.getTop();
                if (this.F3) {
                    f10 = f18;
                    f9 = 0.0f;
                } else {
                    f9 = 1.0f - f18;
                    f10 = f21;
                }
                float measuredWidth2 = getMeasuredWidth();
                float backgroundSizeY = wx1Var2.q1.getBackgroundSizeY();
                float r7 = wx1Var2.r7(0.0f);
                oqa oqaVar2 = this.j3;
                oqaVar2.c(measuredWidth2, backgroundSizeY, 0.0f, r7);
                Paint paint2 = this.y3;
                if (f21 != 0.0f) {
                    RectF rectF = cn.P;
                    f = 1.0f;
                    f2 = 0.0f;
                    rectF.set((int) ((paint2.getStrokeWidth() / 2.0f) + (measuredWidth - (cn.M(16.0f) * f10))), (int) ((paint2.getStrokeWidth() / 2.0f) + (measuredHeight - (cn.M(16.0f) * f10))), (int) (((cn.M(16.0f) * f10) + measuredWidth) - (paint2.getStrokeWidth() / 2.0f)), (int) (((cn.M(16.0f) * f10) + measuredHeight) - (paint2.getStrokeWidth() / 2.0f)));
                    if (f18 == 0.0f) {
                        oqaVar2.a(paint2, f21);
                        f11 = f17;
                        oqaVar = oqaVar2;
                        paint = paint2;
                        canvas2 = canvas;
                        canvas2.drawArc(rectF, -90.0f, 360.0f * f8, false, paint);
                        RectF rectF2 = cn.P;
                        rectF2.set((int) (measuredWidth - (cn.M(16.0f) * f10)), (int) (measuredHeight - (cn.M(16.0f) * f10)), (int) ((cn.M(16.0f) * f10) + measuredWidth), (int) ((cn.M(16.0f) * f10) + measuredHeight));
                        this.G3.rewind();
                        Path.Direction direction = Path.Direction.CW;
                        this.G3.addRoundRect(rectF2, cn.M(16.0f) * f10, cn.M(16.0f) * f10, direction);
                        canvas2.drawPath(this.G3, oqaVar.b(0.6f * f21 * f8, 1));
                        i6 = (f9 > f2 ? 1 : (f9 == f2 ? 0 : -1));
                        if (i6 == 0) {
                            i7 = i6;
                            rectF2.set((int) (measuredWidth - (cn.M(16.0f) * f9)), (int) (measuredHeight - (cn.M(16.0f) * f9)), (int) ((cn.M(16.0f) * f9) + measuredWidth), (int) ((cn.M(16.0f) * f9) + measuredHeight));
                            this.G3.rewind();
                            this.G3.addRoundRect(rectF2, cn.M(16.0f), cn.M(16.0f), direction);
                            canvas2.save();
                            canvas2.clipPath(this.G3, Region.Op.DIFFERENCE);
                        } else {
                            i7 = i6;
                        }
                        rectF2.set((int) (measuredWidth - (cn.M(16.0f) * f10)), (int) (measuredHeight - (cn.M(16.0f) * f10)), (int) ((cn.M(16.0f) * f10) + measuredWidth), (int) ((cn.M(16.0f) * f10) + measuredHeight));
                        this.G3.rewind();
                        this.G3.addRoundRect(rectF2, cn.M(16.0f) * f10, cn.M(16.0f) * f10, direction);
                        canvas2.drawPath(this.G3, oqaVar.b(0.4f * f21, 1));
                        if (i7 != 0) {
                            canvas2.restore();
                        }
                        f12 = rt4Var3.a / f11;
                        if (f12 != f2 && f12 != f) {
                            float f22 = f12 + f;
                            float strokeWidth = paint.getStrokeWidth();
                            f13 = (f - f12) * strokeWidth;
                            if (f13 != f2) {
                                rectF2.set((int) ((measuredWidth - (cn.M(16.0f) * f22)) + f13), (int) ((measuredHeight - (cn.M(16.0f) * f22)) + f13), (int) (((cn.M(16.0f) * f22) + measuredWidth) - f13), (int) (((cn.M(16.0f) * f22) + measuredHeight) - f13));
                                oqaVar.a(paint, f21);
                                paint.setStrokeWidth(f13);
                                canvas2.drawRoundRect(rectF2, cn.M(16.0f) * f22, cn.M(16.0f) * f22, paint);
                                paint.setStrokeWidth(strokeWidth);
                            }
                        }
                        int i8 = (int) (f21 * 255.0f);
                        z6c z6cVar = this.r2;
                        drawable = z6cVar == null ? z6cVar.getDrawable("drawableReplyIcon") : null;
                        if (drawable == null) {
                            drawable = d7c.R0("drawableReplyIcon");
                        }
                        drawable.setAlpha(i8);
                        drawable.setBounds((int) (measuredWidth - ((drawable.getIntrinsicWidth() / 2) * f10)), (int) (measuredHeight - ((drawable.getIntrinsicHeight() / 2) * f10)), (int) (((drawable.getIntrinsicWidth() / 2) * f10) + measuredWidth), (int) (((drawable.getIntrinsicHeight() / 2) * f10) + measuredHeight));
                        drawable.draw(canvas2);
                        drawable.setAlpha(v28.d4);
                        if (wx1Var2.va != f2 || wx1Var2.isInPreviewMode() || wx1Var2.xb || (i2 = wx1Var2.k4) == 3 || i2 == 1) {
                            lh2Var = wx1Var2.xa;
                            if (lh2Var != null) {
                                lh2Var.S = 0.0f;
                                lh2Var.R = false;
                                return;
                            }
                            return;
                        }
                        canvas2.save();
                        if (wx1Var2.Ca != f2) {
                            float measuredHeight2 = wx1Var2.E0.getMeasuredHeight() - wx1Var2.va;
                            wx1 wx1Var3 = wx1Var2.Ba;
                            f5 = (measuredHeight2 + (wx1Var3 == null ? f2 : wx1Var3.wa)) * wx1Var2.Ca;
                        } else {
                            f5 = f2;
                        }
                        float measuredHeight3 = (getMeasuredHeight() - wx1Var2.jb) - f5;
                        canvas2.translate(f2, measuredHeight3);
                        if (wx1Var2.xa == null) {
                            i5 = ((e) wx1Var2).currentAccount;
                            lh2 lh2Var2 = new lh2(i5, wx1Var2.fragmentView, wx1Var2.p6, wx1Var2.cb, wx1Var2.db, wx1Var2.c(), wx1Var2.Ma);
                            wx1Var2.xa = lh2Var2;
                            lh2Var2.W = wx1Var2.Kd.e;
                            ArrayList arrayList = wx1Var2.ic;
                            if (arrayList == null || arrayList.isEmpty()) {
                                boolean z = wx1Var2.B4;
                                lh2 lh2Var3 = wx1Var2.xa;
                                if (z) {
                                    lh2Var3.h();
                                } else {
                                    lh2Var3.f();
                                }
                            } else {
                                wx1Var2.xa.g((TLRPC.Chat) wx1Var2.ic.get(0));
                            }
                            lh2 lh2Var4 = wx1Var2.xa;
                            lh2Var4.J.H();
                            rn rnVar = lh2Var4.p0;
                            if (rnVar != null && (tt1Var = lh2Var4.e0) != null) {
                                rnVar.b(tt1Var);
                            }
                            v28.f(lh2Var4.i0).b(lh2Var4, i);
                        }
                        lh2 lh2Var5 = wx1Var2.xa;
                        int measuredWidth3 = getMeasuredWidth() - (wx1Var2.m8() ? cn.M(71.0f) : 0);
                        ImageReceiver imageReceiver = lh2Var5.J;
                        TextPaint textPaint2 = lh2Var5.f;
                        TextPaint textPaint3 = lh2Var5.h;
                        boolean z2 = lh2Var5.b0;
                        if (measuredWidth3 == lh2Var5.c) {
                            if (!z2 || (r12 = lh2Var5.L) == null) {
                                f6 = 71.0f;
                            } else {
                                f6 = 71.0f;
                                textPaint = textPaint2;
                            }
                            float min = Math.min(f, wx1Var2.va / cn.M(110.0f));
                            float Y1 = wx1Var2.m8() ? cn.Y1(wx1Var2.t7(), cn.M(32.0f), cn.M(f6)) : 0.0f;
                            float f23 = -(wx1Var2.z7(ukc.c) + wx1Var2.Y.getInputBubbleHeight() + wx1Var2.w.d() + cn.M(10.0f));
                            canvas2.translate(Y1, f23);
                            wx1Var2.xa.o0.c(getMeasuredWidth(), wx1Var2.q1.getBackgroundSizeY(), Y1, wx1Var2.r7(measuredHeight3 + f23));
                            wx1Var2.xa.a(canvas2, wx1Var2.E0, min, 1.0f - wx1Var2.Ca);
                            canvas2.restore();
                            if (wx1Var2.Ba != null) {
                                canvas2.saveLayerAlpha(0.0f, 0.0f, r2.E0.getMeasuredWidth(), wx1Var2.Ba.E0.getMeasuredHeight(), (int) (wx1Var2.Ca * f3), 31);
                                canvas2.translate(0.0f, (getMeasuredHeight() - wx1Var2.va) - f5);
                                wx1Var2.Ba.E0.draw(canvas2);
                                canvas2.restore();
                                return;
                            }
                            return;
                        }
                        f6 = 71.0f;
                        textPaint = textPaint2;
                        lh2Var5.d = cn.M(56.0f) / f4;
                        lh2Var5.c = measuredWidth3;
                        TLRPC.Chat chat = lh2Var5.K;
                        if (chat != null) {
                            M0 = chat.title;
                        } else {
                            TLRPC.TL_forumTopic tL_forumTopic = lh2Var5.L;
                            if (tL_forumTopic != null) {
                                M0 = tL_forumTopic.title;
                            } else {
                                if (z2) {
                                    i3 = 0;
                                    M0 = uo6.a0(null, null, 2131743757, cq7.w1(lh2Var5.i0).O0(Long.valueOf(-lh2Var5.m0)).title);
                                } else {
                                    i3 = 0;
                                    M0 = uo6.M0(2131743760, null);
                                }
                                int measureText = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                                lh2Var5.y = measureText;
                                int z3 = y50.z(60.0f, lh2Var5.c, measureText);
                                lh2Var5.y = z3;
                                lh2Var5.s = fjb.c(M0, textPaint, z3, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, z3, 1, true);
                                if (!lh2Var5.Z) {
                                    M02 = uo6.M0(2131743758, null);
                                    M03 = uo6.M0(2131745891, null);
                                } else if (z2) {
                                    M02 = uo6.M0(2131743756, null);
                                    M03 = uo6.M0(2131745890, null);
                                } else {
                                    boolean z4 = lh2Var5.a0;
                                    if (z4 && (i4 = lh2Var5.a) != lh2Var5.j0 && i4 != 0) {
                                        M02 = uo6.M0(2131743762, null);
                                        M03 = uo6.M0(2131745894, null);
                                    } else if (z4) {
                                        M02 = uo6.M0(2131743759, null);
                                        M03 = uo6.M0(2131745892, null);
                                    } else {
                                        M02 = uo6.M0(2131743761, null);
                                        M03 = uo6.M0(2131745893, null);
                                    }
                                }
                                int measureText2 = (int) textPaint3.measureText(M02);
                                lh2Var5.H = measureText2;
                                lh2Var5.H = y50.z(60.0f, lh2Var5.c, measureText2);
                                int i9 = lh2Var5.H;
                                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                                lh2Var5.w = new StaticLayout(M02, textPaint3, i9, alignment, 1.0f, 0.0f, false);
                                int measureText3 = (int) textPaint3.measureText(M03);
                                lh2Var5.I = measureText3;
                                lh2Var5.I = y50.z(60.0f, lh2Var5.c, measureText3);
                                lh2Var5.x = new StaticLayout(M03, textPaint3, lh2Var5.I, alignment, 1.0f, 0.0f, false);
                                imageReceiver.h0((lh2Var5.c / f4) - (cn.M(40.0f) / f4), (cn.M(12.0f) + lh2Var5.d) - (cn.M(40.0f) / f4), cn.M(40.0f), cn.M(40.0f));
                                imageReceiver.p0((int) (cn.M(40.0f) / f4));
                                lh2Var5.g0.d(cn.M(28.0f), cn.M(100.0f));
                                if (z2) {
                                    lh2Var5.M = lh2Var5.L == null ? 0L : r4.id;
                                }
                                float min2 = Math.min(f, wx1Var2.va / cn.M(110.0f));
                                if (wx1Var2.m8()) {
                                }
                                float f232 = -(wx1Var2.z7(ukc.c) + wx1Var2.Y.getInputBubbleHeight() + wx1Var2.w.d() + cn.M(10.0f));
                                canvas2.translate(Y1, f232);
                                wx1Var2.xa.o0.c(getMeasuredWidth(), wx1Var2.q1.getBackgroundSizeY(), Y1, wx1Var2.r7(measuredHeight3 + f232));
                                wx1Var2.xa.a(canvas2, wx1Var2.E0, min2, 1.0f - wx1Var2.Ca);
                                canvas2.restore();
                                if (wx1Var2.Ba != null) {
                                }
                            }
                        }
                        i3 = 0;
                        int measureText4 = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                        lh2Var5.y = measureText4;
                        int z32 = y50.z(60.0f, lh2Var5.c, measureText4);
                        lh2Var5.y = z32;
                        lh2Var5.s = fjb.c(M0, textPaint, z32, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, z32, 1, true);
                        if (!lh2Var5.Z) {
                        }
                        int measureText22 = (int) textPaint3.measureText(M02);
                        lh2Var5.H = measureText22;
                        lh2Var5.H = y50.z(60.0f, lh2Var5.c, measureText22);
                        int i92 = lh2Var5.H;
                        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                        lh2Var5.w = new StaticLayout(M02, textPaint3, i92, alignment2, 1.0f, 0.0f, false);
                        int measureText32 = (int) textPaint3.measureText(M03);
                        lh2Var5.I = measureText32;
                        lh2Var5.I = y50.z(60.0f, lh2Var5.c, measureText32);
                        lh2Var5.x = new StaticLayout(M03, textPaint3, lh2Var5.I, alignment2, 1.0f, 0.0f, false);
                        imageReceiver.h0((lh2Var5.c / f4) - (cn.M(40.0f) / f4), (cn.M(12.0f) + lh2Var5.d) - (cn.M(40.0f) / f4), cn.M(40.0f), cn.M(40.0f));
                        imageReceiver.p0((int) (cn.M(40.0f) / f4));
                        lh2Var5.g0.d(cn.M(28.0f), cn.M(100.0f));
                        if (z2) {
                        }
                        float min22 = Math.min(f, wx1Var2.va / cn.M(110.0f));
                        if (wx1Var2.m8()) {
                        }
                        float f2322 = -(wx1Var2.z7(ukc.c) + wx1Var2.Y.getInputBubbleHeight() + wx1Var2.w.d() + cn.M(10.0f));
                        canvas2.translate(Y1, f2322);
                        wx1Var2.xa.o0.c(getMeasuredWidth(), wx1Var2.q1.getBackgroundSizeY(), Y1, wx1Var2.r7(measuredHeight3 + f2322));
                        wx1Var2.xa.a(canvas2, wx1Var2.E0, min22, 1.0f - wx1Var2.Ca);
                        canvas2.restore();
                        if (wx1Var2.Ba != null) {
                        }
                    } else {
                        canvas2 = canvas;
                        f11 = f17;
                        oqaVar = oqaVar2;
                    }
                } else {
                    canvas2 = canvas;
                    oqaVar = oqaVar2;
                    f = 1.0f;
                    f2 = 0.0f;
                    f11 = f17;
                }
                paint = paint2;
                RectF rectF22 = cn.P;
                rectF22.set((int) (measuredWidth - (cn.M(16.0f) * f10)), (int) (measuredHeight - (cn.M(16.0f) * f10)), (int) ((cn.M(16.0f) * f10) + measuredWidth), (int) ((cn.M(16.0f) * f10) + measuredHeight));
                this.G3.rewind();
                Path.Direction direction2 = Path.Direction.CW;
                this.G3.addRoundRect(rectF22, cn.M(16.0f) * f10, cn.M(16.0f) * f10, direction2);
                canvas2.drawPath(this.G3, oqaVar.b(0.6f * f21 * f8, 1));
                i6 = (f9 > f2 ? 1 : (f9 == f2 ? 0 : -1));
                if (i6 == 0) {
                }
                rectF22.set((int) (measuredWidth - (cn.M(16.0f) * f10)), (int) (measuredHeight - (cn.M(16.0f) * f10)), (int) ((cn.M(16.0f) * f10) + measuredWidth), (int) ((cn.M(16.0f) * f10) + measuredHeight));
                this.G3.rewind();
                this.G3.addRoundRect(rectF22, cn.M(16.0f) * f10, cn.M(16.0f) * f10, direction2);
                canvas2.drawPath(this.G3, oqaVar.b(0.4f * f21, 1));
                if (i7 != 0) {
                }
                f12 = rt4Var3.a / f11;
                if (f12 != f2) {
                    float f222 = f12 + f;
                    float strokeWidth2 = paint.getStrokeWidth();
                    f13 = (f - f12) * strokeWidth2;
                    if (f13 != f2) {
                    }
                }
                int i82 = (int) (f21 * 255.0f);
                z6c z6cVar2 = this.r2;
                if (z6cVar2 == null) {
                }
                if (drawable == null) {
                }
                drawable.setAlpha(i82);
                drawable.setBounds((int) (measuredWidth - ((drawable.getIntrinsicWidth() / 2) * f10)), (int) (measuredHeight - ((drawable.getIntrinsicHeight() / 2) * f10)), (int) (((drawable.getIntrinsicWidth() / 2) * f10) + measuredWidth), (int) (((drawable.getIntrinsicHeight() / 2) * f10) + measuredHeight));
                drawable.draw(canvas2);
                drawable.setAlpha(v28.d4);
                if (wx1Var2.va != f2) {
                }
                lh2Var = wx1Var2.xa;
                if (lh2Var != null) {
                }
            }
        }
        canvas2 = canvas;
        f = 1.0f;
        f2 = 0.0f;
        f3 = 255.0f;
        f4 = 2.0f;
        i = 2;
        if (wx1Var2.va != f2) {
        }
        lh2Var = wx1Var2.xa;
        if (lh2Var != null) {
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

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        di9 di9Var;
        a aVar;
        wx1 wx1Var = this.J3;
        kw1 kw1Var = wx1Var.C9;
        kw1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            cn.r(kw1Var.f0);
            kw1Var.z = false;
        }
        if (!this.Z1 && ((di9Var = wx1Var.Fa) == null || !di9Var.a())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) wx1Var).actionBar;
            if (aVar.E() || wx1Var.j8()) {
                return onInterceptTouchEvent;
            }
            L1(motionEvent);
            if (onInterceptTouchEvent || wx1Var.G9) {
                return true;
            }
        }
        return false;
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        tt1 tt1Var;
        ew1 ew1Var;
        View view;
        qh7 messageObject;
        wx1 wx1Var = this.J3;
        if (wx1Var.Lb && wx1Var.Kb && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            wx1Var.la = true;
            wx1Var.ed();
        }
        if (wx1Var.Lb && wx1Var.Kb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && wx1Var.H0 != null) {
            wx1Var.Lb = false;
            wx1Var.G0.G = false;
            qh7 qh7Var = (qh7) wx1Var.K6[0].get(wx1Var.Mb);
            int indexOf = qh7Var != null ? wx1Var.Q6.indexOf(qh7Var) : -1;
            if (indexOf >= 0) {
                int i5 = wx1Var.H0.N + indexOf;
                int M = cn.M(wx1Var.Pb ? 47.0f : 102.0f);
                int measuredHeight = ((getMeasuredHeight() - getPaddingBottom()) - ((int) wx1Var.X9)) - M;
                int c7 = wx1Var.c7(qh7Var, false);
                wt1 wt1Var = wx1Var.G0;
                if (c7 <= measuredHeight) {
                    wt1Var.h1(i5, 0, true);
                } else {
                    wt1Var.h1(i5, Math.max(cn.M(50.0f) + wx1Var.n7(qh7Var), M), false);
                }
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (wx1Var.Mb != 0 && (tt1Var = wx1Var.E0) != null && (ew1Var = wx1Var.H0) != null && !ew1Var.R && !tt1Var.Z1) {
            int childCount = tt1Var.getChildCount();
            int i6 = 0;
            while (true) {
                if (i6 >= childCount) {
                    view = null;
                    break;
                }
                view = wx1Var.E0.getChildAt(i6);
                if ((view instanceof dg2) && (messageObject = ((dg2) view).getMessageObject()) != null && messageObject.i1() == wx1Var.Mb && qh7.E0(messageObject.k) == wx1Var.p6) {
                    break;
                } else {
                    i6++;
                }
            }
            int i7 = wx1Var.Nb;
            if (view == null) {
                if (i7 != Integer.MIN_VALUE) {
                    wx1Var.gb();
                }
            } else if (i7 != Integer.MIN_VALUE) {
                int top = view.getTop() - i7;
                if (top != 0) {
                    wx1Var.E0.scrollBy(0, top);
                }
            } else if (wx1Var.E0.getPaddingTop() > 0 && !wx1Var.Lb) {
                wx1Var.Nb = view.getTop();
            }
        }
        int i8 = this.k3;
        int i9 = i3 - i;
        if (i8 != i9) {
            if (i8 != 0) {
                wx1Var.M7(false);
            }
            this.k3 = i9;
        }
        int measuredHeight2 = getMeasuredHeight();
        if (this.I3 != measuredHeight2) {
            this.H3 = true;
            vt1 vt1Var = wx1Var.F0;
            if (vt1Var != null) {
                vt1Var.g();
            }
            wx1Var.w9.a();
            this.H3 = false;
            this.I3 = measuredHeight2;
        }
        wx1Var.n6 = false;
        kw1 kw1Var = wx1Var.C9;
        if (kw1Var != null && kw1Var.w()) {
            wx1Var.C9.v();
        }
        wx1Var.U7();
        wx1Var.o8();
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        lh2 lh2Var;
        wx1 wx1Var = this.J3;
        ep0 ep0Var = wx1Var.Kd;
        kw1 kw1Var = wx1Var.C9;
        kw1Var.getClass();
        final byte b = 3;
        final byte b2 = 0;
        final byte b3 = 1;
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            cn.r(kw1Var.f0);
            kw1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            wx1Var.ab = true;
        }
        if (wx1Var.va != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, wx1Var.va / cn.M(110.0f));
            final byte b4 = 2;
            if (motionEvent.getAction() != 1 || min != 1.0f || (lh2Var = wx1Var.xa) == null || lh2Var.V) {
                lh2 lh2Var2 = wx1Var.xa;
                if (lh2Var2 != null && lh2Var2.V) {
                    long currentTimeMillis = System.currentTimeMillis();
                    lh2 lh2Var3 = wx1Var.xa;
                    if (currentTimeMillis - lh2Var3.Y < 500 && lh2Var3.Q) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        wx1Var.ya = animatorSet;
                        if (wx1Var.xa != null) {
                            ep0Var.a(false, true);
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(wx1Var.va, cn.M(111.0f));
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: st1
                            public final /* synthetic */ tt1 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b3;
                                tt1 tt1Var = this.b;
                                switch (b5) {
                                    case 0:
                                        wx1 wx1Var2 = tt1Var.J3;
                                        wx1Var2.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wx1Var2.E0.invalidate();
                                        break;
                                    case 1:
                                        wx1 wx1Var3 = tt1Var.J3;
                                        wx1Var3.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wx1Var3.E0.invalidate();
                                        break;
                                    case 2:
                                        wx1 wx1Var4 = tt1Var.J3;
                                        wx1Var4.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wx1Var4.E0.invalidate();
                                        break;
                                    default:
                                        wx1 wx1Var5 = tt1Var.J3;
                                        wx1Var5.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wx1Var5.E0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat.setDuration(400L);
                        ofFloat.setInterpolator(k93.f);
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(cn.M(111.0f), 0.0f);
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: st1
                            public final /* synthetic */ tt1 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b4;
                                tt1 tt1Var = this.b;
                                switch (b5) {
                                    case 0:
                                        wx1 wx1Var2 = tt1Var.J3;
                                        wx1Var2.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wx1Var2.E0.invalidate();
                                        break;
                                    case 1:
                                        wx1 wx1Var3 = tt1Var.J3;
                                        wx1Var3.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wx1Var3.E0.invalidate();
                                        break;
                                    case 2:
                                        wx1 wx1Var4 = tt1Var.J3;
                                        wx1Var4.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wx1Var4.E0.invalidate();
                                        break;
                                    default:
                                        wx1 wx1Var5 = tt1Var.J3;
                                        wx1Var5.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        wx1Var5.E0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat2.setStartDelay(600L);
                        ofFloat2.setDuration(250L);
                        ofFloat2.setInterpolator(ff2.V);
                        animatorSet.playSequentially(ofFloat, ofFloat2);
                        animatorSet.start();
                    }
                }
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(wx1Var.va, 0.0f);
                wx1Var.ya = ofFloat3;
                if (wx1Var.xa != null) {
                    ep0Var.a(false, true);
                }
                ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: st1
                    public final /* synthetic */ tt1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b;
                        tt1 tt1Var = this.b;
                        switch (b5) {
                            case 0:
                                wx1 wx1Var2 = tt1Var.J3;
                                wx1Var2.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                wx1Var2.E0.invalidate();
                                break;
                            case 1:
                                wx1 wx1Var3 = tt1Var.J3;
                                wx1Var3.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                wx1Var3.E0.invalidate();
                                break;
                            case 2:
                                wx1 wx1Var4 = tt1Var.J3;
                                wx1Var4.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                wx1Var4.E0.invalidate();
                                break;
                            default:
                                wx1 wx1Var5 = tt1Var.J3;
                                wx1Var5.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                wx1Var5.E0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat3.setDuration(250L);
                ofFloat3.setInterpolator(ff2.V);
                ofFloat3.start();
            } else if (lh2Var.O != 1.0f) {
                float f = wx1Var.va;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, cn.M(8.0f) + f);
                wx1Var.ya = ofFloat4;
                ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: st1
                    public final /* synthetic */ tt1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        tt1 tt1Var = this.b;
                        switch (b5) {
                            case 0:
                                wx1 wx1Var2 = tt1Var.J3;
                                wx1Var2.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                wx1Var2.E0.invalidate();
                                break;
                            case 1:
                                wx1 wx1Var3 = tt1Var.J3;
                                wx1Var3.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                wx1Var3.E0.invalidate();
                                break;
                            case 2:
                                wx1 wx1Var4 = tt1Var.J3;
                                wx1Var4.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                wx1Var4.E0.invalidate();
                                break;
                            default:
                                wx1 wx1Var5 = tt1Var.J3;
                                wx1Var5.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                wx1Var5.E0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat4.setDuration(200L);
                k93 k93Var = k93.f;
                ofFloat4.setInterpolator(k93Var);
                ofFloat4.start();
                final lh2 lh2Var4 = wx1Var.xa;
                xq1 xq1Var = new xq1(this, (byte) 7);
                AnimatorSet animatorSet2 = lh2Var4.N;
                if (animatorSet2 != null) {
                    animatorSet2.removeAllListeners();
                    lh2Var4.N.cancel();
                }
                lh2Var4.c0 = xq1Var;
                lh2Var4.N = new AnimatorSet();
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(lh2Var4.O, 1.0f);
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: jh2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        lh2 lh2Var5 = lh2Var4;
                        lh2Var5.getClass();
                        switch (b5) {
                            case 0:
                                lh2Var5.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                lh2Var5.X.invalidate();
                                tt1 tt1Var = lh2Var5.e0;
                                if (tt1Var != null) {
                                    tt1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                lh2Var5.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                tt1 tt1Var2 = lh2Var5.e0;
                                if (tt1Var2 != null) {
                                    tt1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(lh2Var4.P, 0.0f);
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: jh2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b3;
                        lh2 lh2Var5 = lh2Var4;
                        lh2Var5.getClass();
                        switch (b5) {
                            case 0:
                                lh2Var5.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                lh2Var5.X.invalidate();
                                tt1 tt1Var = lh2Var5.e0;
                                if (tt1Var != null) {
                                    tt1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                lh2Var5.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                tt1 tt1Var2 = lh2Var5.e0;
                                if (tt1Var2 != null) {
                                    tt1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                lh2Var4.N.addListener(new p01(lh2Var4, (byte) 27));
                lh2Var4.N.playTogether(ofFloat5, ofFloat6);
                lh2Var4.N.setDuration(120L);
                lh2Var4.N.setInterpolator(k93Var);
                lh2Var4.N.start();
            } else {
                wx1Var.M4();
            }
        }
        if (!this.Z1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) wx1Var).actionBar;
            if (aVar.E() || wx1Var.j8()) {
                return onTouchEvent;
            }
            L1(motionEvent);
            if (wx1Var.K9 || wx1Var.G9 || onTouchEvent) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.J3.o9 != null) {
            return false;
        }
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        y2a x4;
        rnd rndVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.J3.D9;
        if (view != null) {
            if ((view instanceof dg2) && (x4 = ((dg2) view).x4()) != null && (rndVar = x4.j0) != null && x4.k0 && rndVar.w && !rndVar.E) {
                if (!rndVar.x) {
                    return;
                }
                if (!rndVar.y && (rndVar.L & 3) != 1) {
                    return;
                }
            }
            L1(null);
        }
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.H3) {
            return;
        }
        gy1 gy1Var = this.J3.Zc;
        if (gy1Var.b != 0) {
            int childCount = gy1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                gy1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override // un9
    public final void s1(View view, float f, float f2, boolean z) {
        lh7 currentMessagesGroup;
        super.s1(view, f, f2, z);
        if (view instanceof dg2) {
            dg2 dg2Var = (dg2) view;
            qh7 messageObject = dg2Var.getMessageObject();
            if (messageObject.U3() || messageObject.g3() || (currentMessagesGroup = dg2Var.getCurrentMessagesGroup()) == null) {
                return;
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (childAt != view && (childAt instanceof dg2)) {
                    dg2 dg2Var2 = (dg2) childAt;
                    if (dg2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                        dg2Var2.setPressed(z);
                    }
                }
            }
        }
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView
    public final void setItemAnimator(eo9 eo9Var) {
        if (this.Z1) {
            return;
        }
        super.setItemAnimator(eo9Var);
    }

    @Override // un9, android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            wx1 wx1Var = this.J3;
            wx1Var.T7();
            wx1Var.V7();
        }
    }
}
