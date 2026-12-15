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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class es1 extends yu1 {
    public final pza A3;
    public final vo4 B3;
    public final pza C3;
    public boolean D3;
    private Path E3;
    public boolean F3;
    public int G3;
    public final /* synthetic */ gw1 H3;
    public final aia h3;
    public int i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final ArrayList l3;
    public final ArrayList m3;
    public final ArrayList n3;
    public int o3;
    public int p3;
    public int q3;
    public long r3;
    public float s3;
    public float t3;
    public boolean u3;
    public final float v3;
    public final Paint w3;
    public final vo4 x3;
    public final pza y3;
    public final vo4 z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public es1(gw1 gw1Var, Context context, ew1 ew1Var) {
        super(gw1Var, context, ew1Var);
        this.H3 = gw1Var;
        this.h3 = new aia(gw1Var.Ga);
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = new ArrayList();
        this.m3 = new ArrayList();
        this.n3 = new ArrayList(10);
        this.v3 = 2000.0f;
        final byte b = 1;
        Paint paint = new Paint(1);
        this.w3 = paint;
        vo4 vo4Var = new vo4(0.0f);
        this.x3 = vo4Var;
        pza pzaVar = new pza(vo4Var);
        pzaVar.h = 0.0f;
        pzaVar.g = 2000.0f;
        pzaVar.m = ds1.n(0.0f, 1500.0f, 1.0f);
        final byte b2 = 0;
        pzaVar.b(new rv3(this) { // from class: cs1
            public final /* synthetic */ es1 b;

            {
                this.b = this;
            }

            @Override // rv3
            public final void a(pza pzaVar2, float f, float f2) {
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
        this.y3 = pzaVar;
        vo4 vo4Var2 = new vo4(0.0f);
        this.z3 = vo4Var2;
        pza pzaVar2 = new pza(vo4Var2);
        pzaVar2.h = 0.0f;
        pzaVar2.m = ds1.n(0.0f, 400.0f, 0.5f);
        pzaVar2.b(new rv3(this) { // from class: cs1
            public final /* synthetic */ es1 b;

            {
                this.b = this;
            }

            @Override // rv3
            public final void a(pza pzaVar22, float f, float f2) {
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
        this.A3 = pzaVar2;
        vo4 vo4Var3 = new vo4(0.0f);
        this.B3 = vo4Var3;
        pza pzaVar3 = new pza(vo4Var3);
        pzaVar3.h = 0.0f;
        pzaVar3.m = ds1.n(0.0f, 200.0f, 1.0f);
        final byte b3 = 2;
        pzaVar3.b(new rv3(this) { // from class: cs1
            public final /* synthetic */ es1 b;

            {
                this.b = this;
            }

            @Override // rv3
            public final void a(pza pzaVar22, float f, float f2) {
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
        this.C3 = pzaVar3;
        this.E3 = new Path();
        this.G3 = 0;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(bm.M(2.0f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x03b8, code lost:
    
        if (r2.d.size() != 1) goto L155;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G1(Canvas canvas, RectF rectF) {
        int i;
        gw1 gw1Var;
        float f;
        int i2;
        int i3;
        int i4;
        ya7 ya7Var;
        int i5;
        boolean z;
        int i6;
        ya7 currentMessagesGroup;
        boolean z2;
        ya7 ya7Var2;
        float f2;
        int i7;
        ya7 ya7Var3;
        es1 es1Var = this;
        Canvas canvas2 = canvas;
        int childCount = es1Var.getChildCount();
        ya7 ya7Var4 = null;
        int i8 = 0;
        while (true) {
            i = 8;
            gw1Var = es1Var.H3;
            if (i8 >= childCount) {
                f = 2.0f;
                i2 = 2;
                break;
            }
            f = 2.0f;
            View childAt = es1Var.getChildAt(i8);
            i2 = 2;
            if (childAt.getVisibility() != 4 && childAt.getVisibility() != 8 && !gw1Var.Ua(childAt, rectF)) {
                if (childAt instanceof ge2) {
                    canvas2.save();
                    canvas2.translate(childAt.getX(), childAt.getY());
                    ((ge2) childAt).a(canvas2);
                    canvas2.restore();
                } else if (gw1Var.D0.n && (childAt instanceof nr0)) {
                    float measuredHeight = ((((es1Var.getMeasuredHeight() - gw1Var.R9) - gw1Var.db) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + gw1Var.R9;
                    if (!((nr0) childAt).J && !gw1Var.A0.W1) {
                        if (childAt.getTop() > measuredHeight) {
                            childAt.setTranslationY(measuredHeight - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else if (childAt instanceof qlc) {
                    float measuredHeight2 = ((((es1Var.getMeasuredHeight() - gw1Var.R9) - gw1Var.db) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + gw1Var.R9;
                    if (!((qlc) childAt).Q && !gw1Var.A0.W1) {
                        if (childAt.getTop() > measuredHeight2) {
                            childAt.setTranslationY(measuredHeight2 - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else if (childAt instanceof yd2) {
                    yd2 yd2Var = (yd2) childAt;
                    ya7 currentMessagesGroup2 = yd2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 == null || currentMessagesGroup2 != ya7Var4) {
                        va7 currentPosition = yd2Var.getCurrentPosition();
                        u97 backgroundDrawable = yd2Var.getBackgroundDrawable();
                        z2 = true;
                        if ((backgroundDrawable.f || yd2Var.B2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                            boolean z3 = yd2Var.A6;
                            cyb cybVar = es1Var.o2;
                            aia aiaVar = es1Var.h3;
                            if (z3 || yd2Var.B6) {
                                ya7Var2 = currentMessagesGroup2;
                                if (currentPosition == null) {
                                    Paint c = cybVar != null ? cybVar.c("paintChatMessageBackgroundSelected") : null;
                                    if (c == null) {
                                        c = gyb.U0("paintChatMessageBackgroundSelected");
                                    }
                                    ew1 ew1Var = gw1Var.Ga;
                                    boolean z4 = (ew1Var == null || !ew1Var.j) && c != null;
                                    if (z4) {
                                        f2 = 0.0f;
                                        aiaVar.c(es1Var.getMeasuredWidth(), gw1Var.m1.getBackgroundSizeY(), 0.0f, gw1Var.j7(yd2Var.getTranslationY()));
                                    } else {
                                        c = gyb.Y1;
                                        c.setColor(gyb.u0(gyb.sd, cybVar));
                                        f2 = 0.0f;
                                    }
                                    Paint paint = c;
                                    canvas2.save();
                                    canvas2.translate(f2, yd2Var.getTranslationY());
                                    if (z4) {
                                        RectF rectF2 = bm.P;
                                        rectF2.set(f2, yd2Var.getTop(), es1Var.getMeasuredWidth(), yd2Var.getBottom());
                                        canvas2.drawRect(rectF2, aiaVar.b(yd2Var.getAlpha() * yd2Var.getHighlightAlpha(), 3));
                                    } else {
                                        int alpha = paint.getAlpha();
                                        paint.setAlpha((int) (yd2Var.getAlpha() * yd2Var.getHighlightAlpha() * alpha));
                                        canvas2.drawRect(0.0f, yd2Var.getTop(), es1Var.getMeasuredWidth(), yd2Var.getBottom(), paint);
                                        paint.setAlpha(alpha);
                                    }
                                    canvas2.restore();
                                }
                            } else {
                                int y = (int) yd2Var.getY();
                                canvas2.save();
                                if (currentPosition == null) {
                                    i7 = yd2Var.getMeasuredHeight();
                                    ya7Var2 = currentMessagesGroup2;
                                } else {
                                    int measuredHeight3 = yd2Var.getMeasuredHeight() + y;
                                    long j = 0;
                                    float f3 = 0.0f;
                                    float f4 = 0.0f;
                                    int i9 = 0;
                                    while (i9 < childCount) {
                                        View childAt2 = es1Var.getChildAt(i9);
                                        int i10 = i9;
                                        if (childAt2 instanceof yd2) {
                                            yd2 yd2Var2 = (yd2) childAt2;
                                            if (yd2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                                u97 backgroundDrawable2 = yd2Var2.getBackgroundDrawable();
                                                ya7Var3 = currentMessagesGroup2;
                                                int min = Math.min(y, (int) yd2Var2.getY());
                                                int max = Math.max(measuredHeight3, yd2Var2.getMeasuredHeight() + ((int) yd2Var2.getY()));
                                                y = min;
                                                long j2 = backgroundDrawable2.l;
                                                if (j2 > j) {
                                                    float x = yd2Var2.getX() + backgroundDrawable2.h;
                                                    f4 = yd2Var2.getY() + backgroundDrawable2.i;
                                                    f3 = x;
                                                    j = j2;
                                                }
                                                measuredHeight3 = max;
                                                i9 = i10 + 1;
                                                currentMessagesGroup2 = ya7Var3;
                                            }
                                        }
                                        ya7Var3 = currentMessagesGroup2;
                                        i9 = i10 + 1;
                                        currentMessagesGroup2 = ya7Var3;
                                    }
                                    ya7Var2 = currentMessagesGroup2;
                                    backgroundDrawable.j = f3;
                                    backgroundDrawable.k = f4 - y;
                                    i7 = measuredHeight3 - y;
                                }
                                int i11 = i7 + y;
                                canvas2.clipRect(0, y, es1Var.getMeasuredWidth(), i11);
                                Paint c2 = cybVar != null ? cybVar.c("paintChatMessageBackgroundSelected") : null;
                                if (c2 == null) {
                                    c2 = gyb.U0("paintChatMessageBackgroundSelected");
                                }
                                ew1 ew1Var2 = gw1Var.Ga;
                                if (ew1Var2 == null || ew1Var2.j || c2 == null) {
                                    backgroundDrawable.b = null;
                                    backgroundDrawable.a.setColor(gyb.u0(gyb.sd, cybVar));
                                } else {
                                    aiaVar.c(es1Var.getMeasuredWidth(), gw1Var.m1.getBackgroundSizeY(), 0.0f, gw1Var.j7(0.0f));
                                    backgroundDrawable.b = aiaVar.b(1.0f, 3);
                                }
                                backgroundDrawable.setBounds(0, y, es1Var.getMeasuredWidth(), i11);
                                backgroundDrawable.draw(canvas2);
                                canvas2.restore();
                            }
                        } else {
                            ya7Var2 = currentMessagesGroup2;
                        }
                        ya7Var4 = ya7Var2;
                    } else {
                        ya7Var2 = currentMessagesGroup2;
                        z2 = true;
                    }
                    if (gw1Var.b9 != yd2Var && ya7Var2 == null && yd2Var.K0()) {
                        canvas2.save();
                        canvas2.translate(yd2Var.getX(), yd2Var.getY() + yd2Var.getPaddingTop());
                        if (yd2Var.getScaleX() != 1.0f) {
                            canvas2.scale(yd2Var.getScaleX(), yd2Var.getScaleY(), yd2Var.getPivotX(), yd2Var.getHeight() >> 1);
                        }
                        yd2Var.L0(canvas2, z2, false);
                        canvas2.restore();
                    }
                } else if (childAt instanceof lm1) {
                    lm1 lm1Var = (lm1) childAt;
                    if (lm1Var.W()) {
                        canvas2.save();
                        canvas2.translate(lm1Var.getX(), lm1Var.getY() + lm1Var.getPaddingTop());
                        canvas2.scale(lm1Var.getScaleX(), lm1Var.getScaleY(), lm1Var.getMeasuredWidth() / 2.0f, lm1Var.getMeasuredHeight() / 2.0f);
                        canvas2.translate(gw1Var.l7() / 2.0f, 0.0f);
                        lm1Var.H(canvas2, true);
                        lm1Var.M(canvas2, true);
                        canvas2.restore();
                    }
                }
            }
            i8++;
        }
        View view = gw1Var.b9;
        ya7 currentMessagesGroup3 = view instanceof yd2 ? ((yd2) view).getCurrentMessagesGroup() : null;
        int i12 = 0;
        while (i12 < 3) {
            ArrayList arrayList = es1Var.n3;
            arrayList.clear();
            if (i12 != i2 || gw1Var.A0.W1) {
                int i13 = 0;
                while (i13 < childCount) {
                    View childAt3 = gw1Var.A0.getChildAt(i13);
                    if (childAt3 instanceof yd2) {
                        yd2 yd2Var3 = (yd2) childAt3;
                        if (childAt3.getY() <= gw1Var.A0.getHeight() && childAt3.getY() + childAt3.getHeight() >= 0.0f && yd2Var3.getVisibility() != i && (currentMessagesGroup = yd2Var3.getCurrentMessagesGroup()) != null) {
                            xa7 xa7Var = currentMessagesGroup.m;
                            int i14 = i12 == 0 ? 1 : 1;
                            if ((i12 != i14 || xa7Var.i) && ((i12 != 0 || !yd2Var3.getMessageObject().Z) && (i12 != 1 || yd2Var3.getMessageObject().Z))) {
                                boolean z5 = yd2Var3.Ra;
                                if (i12 != 2 ? !z5 : z5) {
                                    if (!arrayList.contains(currentMessagesGroup)) {
                                        xa7Var.a = 0;
                                        xa7Var.b = 0;
                                        xa7Var.c = 0;
                                        xa7Var.d = 0;
                                        xa7Var.l = false;
                                        xa7Var.k = false;
                                        xa7Var.m = yd2Var3;
                                        arrayList.add(currentMessagesGroup);
                                    }
                                    xa7Var.k = yd2Var3.M2();
                                    xa7Var.l = yd2Var3.L2();
                                    int backgroundDrawableLeft = yd2Var3.getBackgroundDrawableLeft() + yd2Var3.getLeft();
                                    int backgroundDrawableRight = yd2Var3.getBackgroundDrawableRight() + yd2Var3.getLeft();
                                    int backgroundDrawableTop = yd2Var3.getBackgroundDrawableTop() + yd2Var3.getPaddingTop() + yd2Var3.getTop();
                                    int backgroundDrawableBottom = yd2Var3.getBackgroundDrawableBottom() + yd2Var3.getPaddingTop() + yd2Var3.getTop();
                                    i6 = i;
                                    if ((yd2Var3.getCurrentPosition().l & 4) == 0) {
                                        backgroundDrawableTop -= bm.M(10.0f);
                                    }
                                    int i15 = backgroundDrawableTop;
                                    if ((yd2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = bm.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    int i16 = backgroundDrawableBottom;
                                    if (yd2Var3.Ra) {
                                        xa7Var.m = yd2Var3;
                                    }
                                    int i17 = xa7Var.b;
                                    if (i17 == 0 || i15 < i17) {
                                        xa7Var.b = i15;
                                    }
                                    int i18 = xa7Var.d;
                                    if (i18 == 0 || i16 > i18) {
                                        xa7Var.d = i16;
                                    }
                                    int i19 = xa7Var.a;
                                    if (i19 == 0 || backgroundDrawableLeft < i19) {
                                        xa7Var.a = backgroundDrawableLeft;
                                    }
                                    int i20 = xa7Var.c;
                                    if (i20 == 0 || backgroundDrawableRight > i20) {
                                        xa7Var.c = backgroundDrawableRight;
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
                    ya7 ya7Var5 = (ya7) arrayList.get(i21);
                    xa7 xa7Var2 = ya7Var5.m;
                    ArrayList arrayList2 = ya7Var5.d;
                    float T1 = xa7Var2.m.T1(true);
                    float f5 = xa7Var2.a + T1 + xa7Var2.e;
                    float f6 = xa7Var2.b + xa7Var2.f;
                    float f7 = xa7Var2.g + xa7Var2.c + T1;
                    float f8 = xa7Var2.d + xa7Var2.h;
                    if (!xa7Var2.j) {
                        f6 += xa7Var2.m.getTranslationY();
                        f8 += xa7Var2.m.getTranslationY();
                    }
                    float f9 = f6;
                    if (f8 > bm.M(20.0f) + gw1Var.A0.getMeasuredHeight()) {
                        f8 = bm.M(20.0f) + gw1Var.A0.getMeasuredHeight();
                    }
                    boolean z6 = (xa7Var2.m.getScaleX() == 1.0f && xa7Var2.m.getScaleY() == 1.0f) ? false : true;
                    if (z6) {
                        canvas2.save();
                        i4 = i21;
                        ya7Var = ya7Var5;
                        float f10 = f;
                        i5 = i12;
                        canvas2.scale(xa7Var2.m.getScaleX(), xa7Var2.m.getScaleY(), ds1.y(f7, f5, f10, f5), ds1.y(f8, f9, f10, f9));
                    } else {
                        i4 = i21;
                        ya7Var = ya7Var5;
                        i5 = i12;
                    }
                    int size = arrayList2.size();
                    int i22 = 0;
                    while (true) {
                        if (i22 >= size) {
                            z = true;
                            break;
                        }
                        db7 db7Var = (db7) arrayList2.get(i22);
                        int i23 = i22;
                        if (gw1Var.o6[db7.B0(db7Var.k) == gw1Var.l6 ? (char) 0 : (char) 1].indexOfKey(db7Var.f1()) < 0) {
                            z = false;
                            break;
                        }
                        i22 = i23 + 1;
                    }
                    float f11 = f8;
                    gw1 gw1Var2 = gw1Var;
                    ya7 ya7Var6 = ya7Var;
                    xa7Var2.m.J0(canvas, (int) f5, (int) f9, (int) f7, (int) f8, xa7Var2.k, xa7Var2.l, z, 0);
                    if (ya7Var6 != currentMessagesGroup3) {
                        xa7Var2.m = null;
                    }
                    xa7Var2.o = ya7Var6.c;
                    if (z6) {
                        canvas.restore();
                        for (int i24 = 0; i24 < childCount; i24++) {
                            View childAt4 = gw1Var2.A0.getChildAt(i24);
                            if (childAt4 instanceof yd2) {
                                yd2 yd2Var4 = (yd2) childAt4;
                                if (yd2Var4.getCurrentMessagesGroup() == ya7Var6) {
                                    int left = yd2Var4.getLeft();
                                    int top = yd2Var4.getTop();
                                    childAt4.setPivotX(((f7 - f5) / 2.0f) + (f5 - left));
                                    childAt4.setPivotY(((f11 - f9) / 2.0f) + (f9 - top));
                                }
                            }
                        }
                    }
                    i21 = i4 + 1;
                    canvas2 = canvas;
                    gw1Var = gw1Var2;
                    i12 = i5;
                    f = 2.0f;
                }
            } else {
                i3 = i;
            }
            i12++;
            es1Var = this;
            canvas2 = canvas;
            gw1Var = gw1Var;
            f = f;
            i2 = 2;
            i = i3;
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
        ArrayList arrayList3 = this.j3;
        int size = arrayList3.size();
        gw1 gw1Var = this.H3;
        boolean z = 1;
        boolean z2 = false;
        if (size > 0) {
            for (int i = 0; i < size; i++) {
                yd2 yd2Var = (yd2) arrayList3.get(i);
                if (!gw1Var.Ua(yd2Var, rectF)) {
                    canvas.save();
                    canvas.translate(yd2Var.T1(false) + yd2Var.getLeft(), yd2Var.getY() + yd2Var.getPaddingTop());
                    yd2Var.y1(yd2Var.a() ? yd2Var.getAlpha() : 1.0f, canvas, true);
                    canvas.restore();
                }
            }
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.k3;
        int size2 = arrayList4.size();
        if (size2 > 0) {
            for (int i2 = 0; i2 < size2; i2++) {
                yd2 yd2Var2 = (yd2) arrayList4.get(i2);
                if (!gw1Var.Ua(yd2Var2, rectF)) {
                    float T1 = yd2Var2.T1(false) + yd2Var2.getLeft();
                    float y = yd2Var2.getY() + yd2Var2.getPaddingTop();
                    float alpha = yd2Var2.a() ? yd2Var2.getAlpha() : 1.0f;
                    canvas.save();
                    canvas.translate(T1, y);
                    yd2Var2.setInvalidatesParent(true);
                    yd2Var2.g1(canvas, alpha);
                    yd2Var2.setInvalidatesParent(false);
                    canvas.restore();
                }
            }
            arrayList4.clear();
        }
        ArrayList arrayList5 = this.l3;
        int size3 = arrayList5.size();
        if (size3 > 0) {
            int i3 = 0;
            while (i3 < size3) {
                yd2 yd2Var3 = (yd2) arrayList5.get(i3);
                if (gw1Var.Ua(yd2Var3, rectF)) {
                    arrayList2 = arrayList5;
                } else {
                    boolean z3 = (yd2Var3.getCurrentPosition() == null || (yd2Var3.getCurrentPosition().l & z) != 0) ? z2 : z;
                    float alpha2 = yd2Var3.a() ? yd2Var3.getAlpha() : 1.0f;
                    float T12 = yd2Var3.T1(z2) + yd2Var3.getLeft();
                    float y2 = yd2Var3.getY() + yd2Var3.getPaddingTop();
                    canvas.save();
                    ya7 currentMessagesGroup = yd2Var3.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        xa7 xa7Var = currentMessagesGroup.m;
                        if (xa7Var.j) {
                            float T13 = yd2Var3.T1(z);
                            float f2 = xa7Var.a + T13 + xa7Var.e;
                            arrayList2 = arrayList5;
                            float f3 = xa7Var.b + xa7Var.f;
                            float f4 = xa7Var.c + T13 + xa7Var.g;
                            float f5 = xa7Var.d + xa7Var.h;
                            if (!xa7Var.j) {
                                f3 += yd2Var3.getTranslationY();
                                f5 += yd2Var3.getTranslationY();
                            }
                            canvas.clipRect(f2 + bm.M(8.0f), f3 + bm.M(8.0f), f4 - bm.M(8.0f), f5 - bm.M(8.0f));
                            if (yd2Var3.getTransitionParams().w0) {
                                canvas.translate(T12, y2);
                                yd2Var3.setInvalidatesParent(true);
                                yd2Var3.P0(alpha2, canvas, z3);
                                yd2Var3.setInvalidatesParent(false);
                            }
                            canvas.restore();
                        }
                    }
                    arrayList2 = arrayList5;
                    if (yd2Var3.getTransitionParams().w0) {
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
        ArrayList arrayList6 = this.m3;
        int size4 = arrayList6.size();
        if (size4 > 0) {
            int i4 = 0;
            while (i4 < size4) {
                yd2 yd2Var4 = (yd2) arrayList6.get(i4);
                if (gw1Var.Ua(yd2Var4, rectF)) {
                    arrayList = arrayList6;
                } else {
                    boolean z4 = yd2Var4.getCurrentPosition() != null && (yd2Var4.getCurrentPosition().l & 1) == 0;
                    float alpha3 = yd2Var4.a() ? yd2Var4.getAlpha() : 1.0f;
                    float T14 = yd2Var4.T1(false) + yd2Var4.getLeft();
                    float y3 = yd2Var4.getY() + yd2Var4.getPaddingTop();
                    canvas.save();
                    ya7 currentMessagesGroup2 = yd2Var4.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 != null) {
                        xa7 xa7Var2 = currentMessagesGroup2.m;
                        if (xa7Var2.j) {
                            float T15 = yd2Var4.T1(true);
                            float f6 = xa7Var2.a + T15 + xa7Var2.e;
                            float f7 = xa7Var2.b + xa7Var2.f;
                            float f8 = xa7Var2.c + T15 + xa7Var2.g;
                            arrayList = arrayList6;
                            float f9 = xa7Var2.d + xa7Var2.h;
                            if (!xa7Var2.j) {
                                f7 += yd2Var4.getTranslationY();
                                f9 += yd2Var4.getTranslationY();
                            }
                            canvas.clipRect(f6 + bm.M(f), f7 + bm.M(f), f8 - bm.M(f), f9 - bm.M(f));
                            if (!z4 && yd2Var4.getTransitionParams().w0) {
                                canvas.translate(T14, y3);
                                yd2Var4.setInvalidatesParent(true);
                                yd2Var4.p1(canvas, alpha3, null);
                                yd2Var4.U0(canvas, alpha3);
                                yd2Var4.setInvalidatesParent(false);
                            }
                            canvas.restore();
                        }
                    }
                    arrayList = arrayList6;
                    if (!z4) {
                        canvas.translate(T14, y3);
                        yd2Var4.setInvalidatesParent(true);
                        yd2Var4.p1(canvas, alpha3, null);
                        yd2Var4.U0(canvas, alpha3);
                        yd2Var4.setInvalidatesParent(false);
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
        gw1 gw1Var = this.H3;
        if (!z || (velocityTracker = gw1Var.D9) == null) {
            f = 0.0f;
        } else {
            velocityTracker.computeCurrentVelocity(1000);
            f = gw1Var.D9.getXVelocity();
        }
        VelocityTracker velocityTracker2 = gw1Var.D9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            gw1Var.D9 = null;
        }
        gw1Var.A9 = false;
        gw1Var.C0.R = true;
        wac wacVar = gw1Var.n0;
        if (wacVar != null) {
            wacVar.settle(f);
        }
    }

    public final void J1(MotionEvent motionEvent) {
        TLRPC.Chat chat;
        ya7 S6;
        db7 db7Var;
        boolean z;
        ArrayList arrayList;
        TLRPC.Chat chat2;
        boolean z2;
        gw1 gw1Var = this.H3;
        if (motionEvent != null) {
            gw1Var.R4 = true;
        }
        if (gw1Var.h8() && gw1Var.x9 == null) {
            if (motionEvent == null) {
                if (gw1Var.A9) {
                    I1(false);
                }
                gw1Var.z9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) gw1Var).inPreviewMode;
                    boolean z3 = (z2 || gw1Var.x7() || motionEvent.getX() < ((float) getMeasuredWidth()) * 0.55f) ? false : true;
                    gw1Var.z9 = z3;
                    if (z3) {
                        gw1Var.A9 = false;
                        gw1Var.B9 = motionEvent.getX();
                        gw1Var.C9 = motionEvent.getY();
                        VelocityTracker velocityTracker = gw1Var.D9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        gw1Var.D9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                    gw1Var.A9 = false;
                } else if (gw1Var.z9 || gw1Var.A9) {
                    if (actionMasked != 2) {
                        if (actionMasked == 1 || actionMasked == 3) {
                            if (gw1Var.A9) {
                                VelocityTracker velocityTracker2 = gw1Var.D9;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.addMovement(motionEvent);
                                }
                                I1(actionMasked == 1);
                            }
                            gw1Var.z9 = false;
                            return;
                        }
                        return;
                    }
                    VelocityTracker velocityTracker3 = gw1Var.D9;
                    if (velocityTracker3 != null) {
                        velocityTracker3.addMovement(motionEvent);
                    }
                    float x = motionEvent.getX() - gw1Var.B9;
                    float abs = Math.abs(motionEvent.getY() - gw1Var.C9);
                    if (!gw1Var.z9 || gw1Var.A9 || getScrollState() != 0 || x > (-bm.c1(true, 0.4f)) || Math.abs(x) / 3.0f <= abs || gw1Var.B6() == null) {
                        if (gw1Var.A9) {
                            gw1Var.n0.setProgress((-(motionEvent.getX() - gw1Var.B9)) / gw1Var.n0.getContentWidth());
                            return;
                        }
                        return;
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    super.onInterceptTouchEvent(obtain2);
                    obtain2.recycle();
                    gw1Var.C0.R = false;
                    gw1Var.z9 = false;
                    gw1Var.A9 = true;
                    gw1Var.B9 = motionEvent.getX();
                    wac wacVar = gw1Var.n0;
                    ValueAnimator valueAnimator = wacVar.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        wacVar.K = null;
                    }
                    bm.w1(gw1Var.m1);
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        return;
                    }
                    return;
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !gw1Var.E9 && !gw1Var.y9 && gw1Var.x9 == null) {
            z = ((e) gw1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof yd2)) {
                    if (!(pressedChildView instanceof li2)) {
                        return;
                    }
                    li2 li2Var = (li2) pressedChildView;
                    float x2 = motionEvent.getX() - pressedChildView.getX();
                    float y = motionEvent.getY() - pressedChildView.getY();
                    if (!li2Var.l0()) {
                        return;
                    }
                    qzc qzcVar = li2Var.E0;
                    float f = (x2 - li2Var.z0) - (li2Var.J / 2.0f);
                    float paddingTop = (y - li2Var.A0) - li2Var.getPaddingTop();
                    pzc pzcVar = qzcVar.m;
                    if (pzcVar != null && pzcVar.n && qzcVar.w.contains((int) f, (int) paddingTop)) {
                        return;
                    }
                }
                if (gw1Var.x9 != null) {
                    gw1Var.Ac(0.0f);
                }
                gw1Var.x9 = pressedChildView;
                db7 a = f7e.a(pressedChildView);
                boolean N4 = gw1Var.N4(a);
                int i = gw1Var.g4;
                if ((i != 0 && i != 5 && i != 8 && (i != 3 || gw1Var.s4 != gw1Var.getUserConfig().e())) || (((arrayList = gw1Var.p4) != null && arrayList.contains(a)) || ((gw1Var.Y6(a) == 1 && (db7.B0(a.k) == gw1Var.d7 || a.q5())) || ((gw1Var.h == null && a.f1() < 0) || (((chat2 = gw1Var.e) != null && bf2.c0(chat2) && !N4) || gw1Var.x7() || (db7.e3(a.k) && a.P3())))))) {
                    gw1Var.Ac(0.0f);
                    gw1Var.x9 = null;
                    return;
                } else {
                    this.q3 = motionEvent.getPointerId(0);
                    gw1Var.y9 = true;
                    this.o3 = (int) motionEvent.getX();
                    this.p3 = (int) motionEvent.getY();
                    return;
                }
            }
        }
        if (gw1Var.x9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.q3) {
            int max = Math.max(bm.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.o3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.p3);
            if (getScrollState() == 0 && gw1Var.y9 && !gw1Var.E9 && max <= (-bm.c1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                gw1Var.x9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                gw1Var.C0.R = false;
                gw1Var.y9 = false;
                gw1Var.E9 = true;
                this.o3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            }
            if (gw1Var.E9) {
                if (Math.abs(max) < bm.M(50.0f)) {
                    this.u3 = false;
                } else if (!this.u3) {
                    try {
                        performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    this.u3 = true;
                }
                float f2 = max;
                gw1Var.Ac(f2);
                db7 a2 = f7e.a(gw1Var.x9);
                if (a2 != null && (a2.i4() || db7.N4(a2.k))) {
                    gw1Var.wd(false, false);
                }
                View view = gw1Var.x9;
                if (view instanceof yd2) {
                    K1((yd2) view, f2);
                }
                invalidate();
                return;
            }
            return;
        }
        if (gw1Var.x9 != null) {
            if (motionEvent != null) {
                if (motionEvent.getPointerId(0) != this.q3) {
                    return;
                }
                if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1 && motionEvent.getAction() != 6) {
                    return;
                }
            }
            if (motionEvent != null && motionEvent.getAction() != 3) {
                View view2 = gw1Var.x9;
                if (Math.abs(view2 instanceof yd2 ? ((yd2) view2).T1(false) : view2 instanceof li2 ? ((li2) view2).getWalletSlidingOffset() : 0.0f) >= bm.M(50.0f)) {
                    db7 a3 = f7e.a(gw1Var.x9);
                    boolean N42 = gw1Var.N4(a3);
                    at1 at1Var = gw1Var.d1;
                    if ((at1Var == null || at1Var.getVisibility() != 0 || ((gw1Var.X0 && N42) || a3.X1)) && ((chat = gw1Var.e) == null || ((!bf2.r0(chat) || gw1Var.g8()) && ((!bf2.T(gw1Var.e) || bf2.w(5, gw1Var.e) || gw1Var.e.megagroup) && bf2.n(gw1Var.e))))) {
                        gw1Var.cc(f7e.a(gw1Var.x9));
                    } else {
                        if (a3.d1() != 0 && (S6 = gw1Var.S6(a3.d1())) != null && (db7Var = S6.h) != null) {
                            a3 = db7Var;
                        }
                        gw1Var.F5 = a3;
                        Bundle j = jo4.j(3, "onlySelect", "dialogsType", true);
                        j.putBoolean("quote", true);
                        j.putBoolean("reply_to", true);
                        gw1Var.Ta(j, a3);
                        j.putInt("messagesCount", 1);
                        j.putBoolean("canSelectTopics", true);
                        om3 om3Var = new om3(j);
                        om3Var.E2 = gw1Var;
                        gw1Var.presentFragment(om3Var);
                    }
                }
            }
            View view3 = gw1Var.x9;
            float slidingOffsetX = view3 instanceof yd2 ? ((yd2) view3).getSlidingOffsetX() : view3 instanceof li2 ? ((li2) view3).getWalletSlidingOffset() : 0.0f;
            this.t3 = slidingOffsetX;
            if (slidingOffsetX == 0.0f) {
                gw1Var.x9 = null;
            }
            this.r3 = System.currentTimeMillis();
            this.s3 = 0.0f;
            invalidate();
            gw1Var.y9 = false;
            gw1Var.E9 = false;
            gw1Var.C0.R = true;
        }
    }

    public final void K1(yd2 yd2Var, float f) {
        ya7 currentMessagesGroup = yd2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != yd2Var && (childAt instanceof yd2)) {
                yd2 yd2Var2 = (yd2) childAt;
                if (yd2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    yd2Var2.setSlidingOffset(f);
                    yd2Var2.invalidate();
                }
            }
        }
        invalidate();
    }

    @Override // gg9
    public final boolean L0(View view) {
        return (view.getVisibility() == 4 || view.getVisibility() == 8) ? false : true;
    }

    @Override // android.view.View
    public final AccessibilityNodeInfo createAccessibilityNodeInfo() {
        if (this.H3.h != null) {
            return null;
        }
        return super.createAccessibilityNodeInfo();
    }

    @Override // gg9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        gw1 gw1Var = this.H3;
        gw1Var.L8 = null;
        canvas.save();
        this.F1.setEmpty();
        if (gw1Var.pa != 0.0f) {
            int save = canvas.save();
            float measuredHeight = (-gw1Var.pa) - (gw1Var.wa != 0.0f ? (gw1Var.A0.getMeasuredHeight() - gw1Var.pa) * gw1Var.wa : 0.0f);
            gw1Var.bb = measuredHeight;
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
    public final void draw(android.graphics.Canvas r42) {
        /*
            Method dump skipped, instructions count: 1234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: es1.draw(android.graphics.Canvas):void");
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
    /* JADX WARN: Type inference failed for: r0v45, types: [br5] */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v53, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v54, types: [br5] */
    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yd2 yd2Var;
        boolean z;
        lm1 lm1Var;
        yd2 yd2Var2;
        int i;
        int i2;
        ya7 ya7Var;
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
        ya7 ya7Var2;
        ?? r0;
        int b2;
        int i3;
        float x;
        float y;
        byte b3;
        db7 db7Var;
        gw1 gw1Var = this.H3;
        if (gw1Var.d8()) {
            invalidate();
        }
        boolean z8 = view == gw1Var.b9;
        if (view instanceof yd2) {
            yd2Var = (yd2) view;
            z = yd2Var.Ab.x0;
        } else {
            yd2Var = null;
            z = false;
        }
        if (((view.getY() > getMeasuredHeight() || view.getY() + view.getMeasuredHeight() < 0.0f) && !z) || view.getVisibility() == 4 || view.getVisibility() == 8) {
            z8 = true;
        }
        if (view instanceof yd2) {
            yd2Var2 = (yd2) view;
            if (gw1Var.F6.contains(yd2Var2)) {
                z8 = true;
            }
            va7 currentPosition = yd2Var2.getCurrentPosition();
            ya7Var = yd2Var2.getCurrentMessagesGroup();
            if (currentPosition != null) {
                int i4 = currentPosition.e;
                int i5 = currentPosition.i;
                if (i4 != i5 && i5 == 1000 && currentPosition.m == null && ya7Var.b) {
                    i = yd2Var2.getBackgroundDrawableLeft();
                    i2 = 0;
                    b3 = yd2Var2.M1;
                    if (b3 != 7) {
                    }
                    gw1Var.L8 = yd2Var2;
                    if (!z8) {
                    }
                    if (z8) {
                    }
                    lm1Var = null;
                } else if (currentPosition.m != null) {
                    i2 = view.getBottom() - bm.M((yd2Var2.L2() ? 1 : 0) + 1);
                    i = 0;
                    b3 = yd2Var2.M1;
                    if ((b3 != 7 || b3 == 4) && (db7Var = yd2Var2.T5) != null && db7Var.D != 5 && MediaController.y().H(yd2Var2.T5)) {
                        gw1Var.L8 = yd2Var2;
                    }
                    if (!z8) {
                        View view2 = gw1Var.b9;
                        if (view2 instanceof yd2) {
                            yd2 yd2Var3 = (yd2) view2;
                            if (yd2Var3.getCurrentMessagesGroup() != null && yd2Var3.getCurrentMessagesGroup() == ya7Var) {
                                z8 = true;
                            }
                        }
                    }
                    if (z8) {
                        yd2Var2.getPhotoImage().getClass();
                    }
                    lm1Var = null;
                }
            }
            i = 0;
            i2 = 0;
            b3 = yd2Var2.M1;
            if (b3 != 7) {
            }
            gw1Var.L8 = yd2Var2;
            if (!z8) {
            }
            if (z8) {
            }
            lm1Var = null;
        } else {
            lm1Var = view instanceof lm1 ? (lm1) view : null;
            yd2Var2 = null;
            i = 0;
            i2 = 0;
            ya7Var = null;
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
            boolean z9 = (yd2Var2 == null || yd2Var2.Ab.w1 || ya7Var == null || !ya7Var.m.j) ? false : true;
            if (z9) {
                canvas.save();
                float T1 = yd2Var2.T1(true);
                xa7 xa7Var = ya7Var.m;
                z2 = true;
                float f6 = xa7Var.c + T1;
                f = 0.0f;
                canvas.clipRect(xa7Var.a + T1 + xa7Var.e + bm.M(4.0f), xa7Var.b + xa7Var.f + bm.M(4.0f), (f6 + xa7Var.g) - bm.M(4.0f), (xa7Var.d + xa7Var.h) - bm.M(4.0f));
            } else {
                z2 = true;
                f = 0.0f;
            }
            if (yd2Var2 != null) {
                fe2 fe2Var = yd2Var2.Ab;
                if (fe2Var.w1) {
                    canvas.save();
                    canvas.translate(yd2Var2.getX(), yd2Var2.getY());
                    yd2Var2.c1(canvas);
                    canvas.restore();
                    z3 = fe2Var.h;
                } else if (z9) {
                    z3 = super.drawChild(canvas, view, j);
                }
                if (z9) {
                    canvas.restore();
                }
                if (yd2Var2 == null && yd2Var2.m2()) {
                    canvas.save();
                    canvas.translate(yd2Var2.getX(), yd2Var2.getPaddingTopAnimated() + yd2Var2.getY());
                    yd2Var2.h1(canvas);
                    canvas.restore();
                } else if (lm1Var != null) {
                    canvas.save();
                    canvas.translate(lm1Var.getX(), lm1Var.getY());
                    lm1Var.L(canvas);
                    canvas.restore();
                }
            }
            z3 = super.drawChild(canvas, view, j);
            if (z9) {
            }
            if (yd2Var2 == null) {
            }
            if (lm1Var != null) {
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
        if (yd2Var2 != null) {
            yd2Var2.R0(canvas);
        }
        if (view.getTranslationY() != f2) {
            canvas.restore();
        }
        if (view.getTranslationY() != f2) {
            canvas.save();
            canvas.translate(f2, view.getTranslationY());
        }
        if (yd2Var2 != null) {
            db7 messageObject = yd2Var2.getMessageObject();
            va7 currentPosition2 = yd2Var2.getCurrentPosition();
            if (!z8) {
                if (currentPosition2 != null) {
                    if (!currentPosition2.h) {
                        if (currentPosition2.a == 0) {
                        }
                        if (currentPosition2 == null || yd2Var2.getTransitionParams().D0 || yd2Var2.getTransitionParams().x0) {
                            if (currentPosition2 != null || (currentPosition2.l & yd2Var2.B()) != 0) {
                                this.l3.add(yd2Var2);
                            }
                            if (currentPosition2 != null) {
                                int i6 = currentPosition2.l;
                                if ((i6 & 8) != 0) {
                                }
                            }
                            this.m3.add(yd2Var2);
                        }
                        if (gw1Var.K8 != null && ((messageObject.i4() || db7.N4(messageObject.k)) && !messageObject.V4() && MediaController.y().H(messageObject))) {
                            ImageReceiver photoImage = yd2Var2.getPhotoImage();
                            x = yd2Var2.getX() + photoImage.L0;
                            y = (gw1Var.A0.getY() + ((yd2Var2.getY() + yd2Var2.getPaddingTop()) + photoImage.M0)) - gw1Var.K8.getTop();
                            if (gw1Var.K8.getTranslationX() == x || gw1Var.K8.getTranslationY() != y) {
                                gw1Var.K8.setTranslationX(x);
                                gw1Var.K8.setTranslationY(y);
                                gw1Var.fragmentView.invalidate();
                                gw1Var.K8.invalidate();
                            }
                        }
                    }
                }
                if (currentPosition2 == null || currentPosition2.h) {
                    this.j3.add(yd2Var2);
                }
                if ((currentPosition2 == null || (currentPosition2.a == 0 && currentPosition2.c == 0)) && yd2Var2.l2()) {
                    this.k3.add(yd2Var2);
                }
                if (currentPosition2 == null) {
                }
                if (currentPosition2 != null) {
                }
                this.l3.add(yd2Var2);
                if (currentPosition2 != null) {
                }
                this.m3.add(yd2Var2);
                if (gw1Var.K8 != null) {
                    ImageReceiver photoImage2 = yd2Var2.getPhotoImage();
                    x = yd2Var2.getX() + photoImage2.L0;
                    y = (gw1Var.A0.getY() + ((yd2Var2.getY() + yd2Var2.getPaddingTop()) + photoImage2.M0)) - gw1Var.K8.getTop();
                    if (gw1Var.K8.getTranslationX() == x) {
                    }
                    gw1Var.K8.setTranslationX(x);
                    gw1Var.K8.setTranslationY(y);
                    gw1Var.fragmentView.invalidate();
                    gw1Var.K8.invalidate();
                }
            }
        }
        if (yd2Var != null) {
            db7 messageObject2 = yd2Var.getMessageObject();
            va7 currentPosition3 = yd2Var.getCurrentPosition();
            ImageReceiver avatarImage = yd2Var.getAvatarImage();
            if (avatarImage != null && gw1Var.k7() < 1.0f) {
                ya7 r7 = gw1Var.r7(messageObject2);
                if (!yd2Var.getMessageObject().Z) {
                    gw1Var.A0.getClass();
                    if (RecyclerView.T(view) != -1) {
                        z5 = z2;
                        z6 = (!gw1Var.A0.W1 || (r7 != null && r7.m.j)) ? z2 : false;
                        paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                        if (yd2Var.l()) {
                            if (yd2Var.Ra) {
                                b2 = ((SparseArray) gw1Var.q9.j).indexOfValue(view);
                                if (b2 >= 0) {
                                    b2 = ((SparseArray) gw1Var.q9.j).keyAt(b2);
                                }
                            } else {
                                b2 = gw1Var.A0.V(view).b();
                            }
                            if (b2 >= 0) {
                                if (r7 != null) {
                                    ArrayList arrayList = r7.e;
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
                                                if (((va7) arrayList.get(i7)).c > currentPosition3.d) {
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
                                        if (yd2Var.Ra) {
                                            if (gw1Var.A0.M(i3) != null) {
                                                if (view.getTranslationY() != 0.0f) {
                                                    canvas.restore();
                                                }
                                                avatarImage.v0(false, false);
                                                return z4;
                                            }
                                        } else if (((View) ((SparseArray) gw1Var.q9.j).get(i3)) != null) {
                                            if (view.getTranslationY() != 0.0f) {
                                                canvas.restore();
                                            }
                                            avatarImage.v0(false, false);
                                            return z4;
                                        }
                                        checkBoxTranslation = yd2Var.getCheckBoxTranslation() + yd2Var.getSlidingOffsetX();
                                        layoutHeight = (int) (yd2Var2.getLayoutHeight() + yd2Var2.getTransitionParams().j0 + ((int) (yd2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                        int measuredHeight = gw1Var.A0.getMeasuredHeight() - gw1Var.A0.getPaddingBottom();
                                        boolean z10 = ((!yd2Var.n1 || yd2Var.o1) && checkBoxTranslation == 0.0f) ? z2 : false;
                                        if (!yd2Var.N2() || yd2Var.getTransitionParams().l2) {
                                            if (yd2Var.getTransitionParams().l2) {
                                                float f7 = yd2Var.getTransitionParams().L1;
                                                if (!yd2Var.N2()) {
                                                    f7 = f4 - f7;
                                                }
                                                layoutHeight = (int) jo4.z(f4, f7, Math.min(layoutHeight, measuredHeight), layoutHeight * f7);
                                            }
                                        } else if (layoutHeight > measuredHeight) {
                                            layoutHeight = measuredHeight;
                                        }
                                        if (!z6 && view.getTranslationY() != 0.0f) {
                                            canvas.restore();
                                        }
                                        if (yd2Var.g()) {
                                            if (yd2Var.Ra) {
                                                b = ((SparseArray) gw1Var.q9.j).indexOfValue(view);
                                                if (b >= 0) {
                                                    b = ((SparseArray) gw1Var.q9.j).keyAt(b);
                                                }
                                            } else {
                                                b = gw1Var.A0.V(view).b();
                                            }
                                            if (b >= 0) {
                                                int i8 = b;
                                                float f8 = checkBoxTranslation;
                                                yd2 yd2Var4 = yd2Var;
                                                int i9 = 0;
                                                while (i9 < 20) {
                                                    i9++;
                                                    if (r7 != null) {
                                                        ArrayList arrayList2 = r7.e;
                                                        if (currentPosition3 != null) {
                                                            int indexOf2 = arrayList2.indexOf(currentPosition3);
                                                            if (indexOf2 < 0) {
                                                                break;
                                                            }
                                                            arrayList2.size();
                                                            ya7Var2 = r7;
                                                            if ((currentPosition3.l & 4) != 0) {
                                                                i8 = i8 + indexOf2 + 1;
                                                            } else {
                                                                i8++;
                                                                for (int i10 = indexOf2 - 1; i10 >= 0 && ((va7) arrayList2.get(i10)).d >= currentPosition3.c; i10--) {
                                                                    i8++;
                                                                }
                                                            }
                                                            if (!yd2Var4.k()) {
                                                                ?? r02 = (View) ((SparseArray) gw1Var.q9.j).get(i8);
                                                                if (r02 == 0) {
                                                                    break;
                                                                }
                                                                paddingTop = r02.getPaddingTop() + r02.getTop();
                                                                if (!(r02 instanceof br5)) {
                                                                    break;
                                                                }
                                                                r0 = (br5) r02;
                                                                checkBoxTranslation = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation <= 0.0f) {
                                                                    checkBoxTranslation = f8;
                                                                }
                                                                if (!r0.g()) {
                                                                    yd2Var = r0;
                                                                    break;
                                                                }
                                                                f8 = checkBoxTranslation;
                                                                yd2Var4 = r0;
                                                                r7 = ya7Var2;
                                                            } else {
                                                                hh9 M = gw1Var.A0.M(i8);
                                                                if (M == null) {
                                                                    break;
                                                                }
                                                                ?? r03 = M.a;
                                                                paddingTop = r03.getPaddingTop() + r03.getTop();
                                                                if (!(r03 instanceof yd2)) {
                                                                    break;
                                                                }
                                                                r0 = (br5) r03;
                                                                checkBoxTranslation = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation <= 0.0f) {
                                                                    checkBoxTranslation = f8;
                                                                }
                                                                if (!r0.g()) {
                                                                    yd2Var = r0;
                                                                    break;
                                                                }
                                                                f8 = checkBoxTranslation;
                                                                yd2Var4 = r0;
                                                                r7 = ya7Var2;
                                                            }
                                                        }
                                                    }
                                                    ya7Var2 = r7;
                                                    i8++;
                                                    if (!yd2Var4.k()) {
                                                    }
                                                }
                                                yd2Var = yd2Var4;
                                                checkBoxTranslation = f8;
                                            }
                                        }
                                        if (layoutHeight - bm.M(48.0f) < paddingTop) {
                                            layoutHeight = bm.M(48.0f) + paddingTop;
                                        }
                                        if (!yd2Var.l()) {
                                            int bottom = z6 ? view.getBottom() : (int) (yd2Var.getDeltaBottom() + yd2Var.getY() + yd2Var.getMeasuredHeight());
                                            if (layoutHeight > bottom) {
                                                layoutHeight = bottom;
                                            }
                                        }
                                        canvas.save();
                                        if (checkBoxTranslation != 0.0f) {
                                            canvas.translate(checkBoxTranslation, 0.0f);
                                        }
                                        if (yd2Var instanceof yd2) {
                                            yd2 yd2Var5 = yd2Var;
                                            if (yd2Var5.getCurrentMessagesGroup() != null && yd2Var5.getCurrentMessagesGroup().m.j) {
                                                layoutHeight = (int) (layoutHeight - yd2Var5.getTranslationY());
                                            }
                                        }
                                        if (z7) {
                                            avatarImage.M0 = layoutHeight - bm.M(44.0f);
                                        }
                                        if (yd2Var.a()) {
                                            f5 = 1.0f;
                                            avatarImage.setAlpha(1.0f - gw1Var.k7());
                                        } else {
                                            avatarImage.setAlpha(yd2Var.getAlpha() * (1.0f - gw1Var.k7()));
                                            canvas.scale(yd2Var.getScaleX(), yd2Var.getScaleY(), yd2Var.getPivotX() + yd2Var.getX(), yd2Var.getY() + (yd2Var.getHeight() >> 1));
                                            f5 = 1.0f;
                                        }
                                        if (z7) {
                                            avatarImage.v0(z2, false);
                                        }
                                        if (gw1Var.k7() <= 0.0f) {
                                            canvas.scale(f5 - gw1Var.k7(), f5 - gw1Var.k7(), avatarImage.w(), avatarImage.x());
                                            f3 = 0.0f;
                                            canvas.translate(gw1Var.k7() * bm.M(24.0f), 0.0f);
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
                                if (yd2Var.Ra) {
                                }
                                checkBoxTranslation = yd2Var.getCheckBoxTranslation() + yd2Var.getSlidingOffsetX();
                                layoutHeight = (int) (yd2Var2.getLayoutHeight() + yd2Var2.getTransitionParams().j0 + ((int) (yd2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                int measuredHeight2 = gw1Var.A0.getMeasuredHeight() - gw1Var.A0.getPaddingBottom();
                                if (yd2Var.n1) {
                                }
                                if (yd2Var.N2()) {
                                }
                                if (yd2Var.getTransitionParams().l2) {
                                }
                                if (!z6) {
                                    canvas.restore();
                                }
                                if (yd2Var.g()) {
                                }
                                if (layoutHeight - bm.M(48.0f) < paddingTop) {
                                }
                                if (!yd2Var.l()) {
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                }
                                if (yd2Var instanceof yd2) {
                                }
                                if (z7) {
                                }
                                if (yd2Var.a()) {
                                }
                                if (z7) {
                                }
                                if (gw1Var.k7() <= 0.0f) {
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
                        checkBoxTranslation = yd2Var.getCheckBoxTranslation() + yd2Var.getSlidingOffsetX();
                        layoutHeight = (int) (yd2Var2.getLayoutHeight() + yd2Var2.getTransitionParams().j0 + ((int) (yd2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                        int measuredHeight22 = gw1Var.A0.getMeasuredHeight() - gw1Var.A0.getPaddingBottom();
                        if (yd2Var.n1) {
                        }
                        if (yd2Var.N2()) {
                        }
                        if (yd2Var.getTransitionParams().l2) {
                        }
                        if (!z6) {
                        }
                        if (yd2Var.g()) {
                        }
                        if (layoutHeight - bm.M(48.0f) < paddingTop) {
                        }
                        if (!yd2Var.l()) {
                        }
                        canvas.save();
                        if (checkBoxTranslation != 0.0f) {
                        }
                        if (yd2Var instanceof yd2) {
                        }
                        if (z7) {
                        }
                        if (yd2Var.a()) {
                        }
                        if (z7) {
                        }
                        if (gw1Var.k7() <= 0.0f) {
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
                if (gw1Var.A0.W1) {
                }
                paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                if (yd2Var.l()) {
                }
                z4 = z3;
                z7 = z5;
                f4 = 1.0f;
                checkBoxTranslation = yd2Var.getCheckBoxTranslation() + yd2Var.getSlidingOffsetX();
                layoutHeight = (int) (yd2Var2.getLayoutHeight() + yd2Var2.getTransitionParams().j0 + ((int) (yd2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                int measuredHeight222 = gw1Var.A0.getMeasuredHeight() - gw1Var.A0.getPaddingBottom();
                if (yd2Var.n1) {
                }
                if (yd2Var.N2()) {
                }
                if (yd2Var.getTransitionParams().l2) {
                }
                if (!z6) {
                }
                if (yd2Var.g()) {
                }
                if (layoutHeight - bm.M(48.0f) < paddingTop) {
                }
                if (!yd2Var.l()) {
                }
                canvas.save();
                if (checkBoxTranslation != 0.0f) {
                }
                if (yd2Var instanceof yd2) {
                }
                if (z7) {
                }
                if (yd2Var.a()) {
                }
                if (z7) {
                }
                if (gw1Var.k7() <= 0.0f) {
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

    /* JADX WARN: Removed duplicated region for block: B:156:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x057a  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x06fd  */
    /* JADX WARN: Removed duplicated region for block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02ef  */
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
        hf2 hf2Var;
        int i2;
        float f5;
        int i3;
        String M0;
        String M02;
        String M03;
        int i4;
        TLRPC.TL_forumTopic tL_forumTopic;
        int i5;
        es1 es1Var;
        gw1 gw1Var;
        float f6;
        float f7;
        float f8;
        float f9;
        aia aiaVar;
        float f10;
        Paint paint;
        int i6;
        int i7;
        float f11;
        Drawable drawable;
        float f12;
        super.onDraw(canvas);
        gw1 gw1Var2 = this.H3;
        View view = gw1Var2.x9;
        if (view != null) {
            float slidingOffsetX = view instanceof yd2 ? ((yd2) view).getSlidingOffsetX() : view instanceof li2 ? ((li2) view).getWalletSlidingOffset() : 0.0f;
            if (!gw1Var2.y9 && !gw1Var2.E9 && this.t3 != 0.0f && slidingOffsetX != 0.0f) {
                long currentTimeMillis = System.currentTimeMillis();
                float f13 = ((currentTimeMillis - this.r3) / 180.0f) + this.s3;
                this.s3 = f13;
                if (f13 > 1.0f) {
                    this.s3 = 1.0f;
                    f13 = 1.0f;
                }
                this.r3 = currentTimeMillis;
                float interpolation = (1.0f - bm.F.getInterpolation(f13)) * this.t3;
                if (interpolation == 0.0f) {
                    this.t3 = 0.0f;
                }
                View view2 = gw1Var2.x9;
                if (view2 instanceof yd2) {
                    K1((yd2) view2, interpolation);
                }
                gw1Var2.Ac(interpolation);
                db7 a = f7e.a(gw1Var2.x9);
                if (a != null && (a.i4() || db7.N4(a.k))) {
                    gw1Var2.wd(false, false);
                }
                float f14 = this.s3;
                if (f14 == 1.0f || f14 == 0.0f) {
                    gw1Var2.Ac(0.0f);
                    gw1Var2.x9 = null;
                }
                invalidate();
            }
            if (gw1Var2.x9 != null && Thread.currentThread() == Looper.getMainLooper().getThread()) {
                vo4 vo4Var = this.z3;
                float f15 = vo4Var.a;
                float f16 = this.v3;
                float f17 = f15 / f16;
                if (f17 > 1.0f) {
                    this.D3 = true;
                }
                View view3 = gw1Var2.x9;
                float T1 = view3 instanceof yd2 ? ((yd2) view3).T1(false) : view3 instanceof li2 ? ((li2) view3).getWalletSlidingOffset() : 0.0f;
                vo4 vo4Var2 = this.x3;
                float f18 = vo4Var2.a;
                f3 = 255.0f;
                vo4 vo4Var3 = this.B3;
                f4 = 2.0f;
                pza pzaVar = this.C3;
                pza pzaVar2 = this.A3;
                if (f18 == 0.0f) {
                    pzaVar2.d();
                    gw1Var = gw1Var2;
                    i = 2;
                    pzaVar2.m.i = 0.0d;
                    vo4Var.a = 0.0f;
                    pzaVar.d();
                    pzaVar.m.i = 0.0d;
                    vo4Var3.a = 0.0f;
                    this.D3 = false;
                } else {
                    gw1Var = gw1Var2;
                    i = 2;
                }
                float a2 = ((float) pzaVar2.m.i) != f16 ? q4f.a(((-T1) - bm.M(20.0f)) / bm.M(30.0f), 0.0f, 1.0f) : 1.0f;
                if (a2 == 1.0f) {
                    qza qzaVar = pzaVar2.m;
                    f6 = 20.0f;
                    f7 = a2;
                    if (((float) qzaVar.i) != f16) {
                        double d = f16;
                        qzaVar.i = d;
                        pzaVar2.h();
                        pzaVar.m.i = d;
                        pzaVar.h();
                    }
                } else {
                    f6 = 20.0f;
                    f7 = a2;
                }
                float f19 = T1 <= ((float) (-bm.M(f6))) ? f16 : 0.0f;
                pza pzaVar3 = this.y3;
                qza qzaVar2 = pzaVar3.m;
                if (f19 != ((float) qzaVar2.i)) {
                    qzaVar2.i = f19;
                    if (!pzaVar3.f) {
                        pzaVar3.h();
                    }
                }
                float f20 = vo4Var2.a / f16;
                gw1Var2 = gw1Var;
                db7 a3 = f7e.a(gw1Var2.x9);
                float measuredWidth = (T1 * ((a3 == null || !a3.P3()) ? 1.0f : 0.5f)) + getMeasuredWidth();
                float measuredHeight = (gw1Var2.x9.getMeasuredHeight() / 2.0f) + gw1Var2.x9.getTop();
                if (this.D3) {
                    f9 = f17;
                    f8 = 0.0f;
                } else {
                    f8 = 1.0f - f17;
                    f9 = f20;
                }
                float measuredWidth2 = getMeasuredWidth();
                float backgroundSizeY = gw1Var2.m1.getBackgroundSizeY();
                float j7 = gw1Var2.j7(0.0f);
                aia aiaVar2 = this.h3;
                aiaVar2.c(measuredWidth2, backgroundSizeY, 0.0f, j7);
                Paint paint2 = this.w3;
                if (f20 != 0.0f) {
                    RectF rectF = bm.P;
                    f = 1.0f;
                    f2 = 0.0f;
                    rectF.set((int) ((paint2.getStrokeWidth() / 2.0f) + (measuredWidth - (bm.M(16.0f) * f9))), (int) ((paint2.getStrokeWidth() / 2.0f) + (measuredHeight - (bm.M(16.0f) * f9))), (int) (((bm.M(16.0f) * f9) + measuredWidth) - (paint2.getStrokeWidth() / 2.0f)), (int) (((bm.M(16.0f) * f9) + measuredHeight) - (paint2.getStrokeWidth() / 2.0f)));
                    if (f17 == 0.0f) {
                        aiaVar2.a(paint2, f20);
                        f10 = f16;
                        aiaVar = aiaVar2;
                        paint = paint2;
                        canvas2 = canvas;
                        canvas2.drawArc(rectF, -90.0f, 360.0f * f7, false, paint);
                        RectF rectF2 = bm.P;
                        rectF2.set((int) (measuredWidth - (bm.M(16.0f) * f9)), (int) (measuredHeight - (bm.M(16.0f) * f9)), (int) ((bm.M(16.0f) * f9) + measuredWidth), (int) ((bm.M(16.0f) * f9) + measuredHeight));
                        this.E3.rewind();
                        Path.Direction direction = Path.Direction.CW;
                        this.E3.addRoundRect(rectF2, bm.M(16.0f) * f9, bm.M(16.0f) * f9, direction);
                        canvas2.drawPath(this.E3, aiaVar.b(0.6f * f20 * f7, 1));
                        i6 = (f8 > f2 ? 1 : (f8 == f2 ? 0 : -1));
                        if (i6 == 0) {
                            i7 = i6;
                            rectF2.set((int) (measuredWidth - (bm.M(16.0f) * f8)), (int) (measuredHeight - (bm.M(16.0f) * f8)), (int) ((bm.M(16.0f) * f8) + measuredWidth), (int) ((bm.M(16.0f) * f8) + measuredHeight));
                            this.E3.rewind();
                            this.E3.addRoundRect(rectF2, bm.M(16.0f), bm.M(16.0f), direction);
                            canvas2.save();
                            canvas2.clipPath(this.E3, Region.Op.DIFFERENCE);
                        } else {
                            i7 = i6;
                        }
                        rectF2.set((int) (measuredWidth - (bm.M(16.0f) * f9)), (int) (measuredHeight - (bm.M(16.0f) * f9)), (int) ((bm.M(16.0f) * f9) + measuredWidth), (int) ((bm.M(16.0f) * f9) + measuredHeight));
                        this.E3.rewind();
                        this.E3.addRoundRect(rectF2, bm.M(16.0f) * f9, bm.M(16.0f) * f9, direction);
                        canvas2.drawPath(this.E3, aiaVar.b(0.4f * f20, 1));
                        if (i7 != 0) {
                            canvas2.restore();
                        }
                        f11 = vo4Var3.a / f10;
                        if (f11 != f2 && f11 != f) {
                            float f21 = f11 + f;
                            float strokeWidth = paint.getStrokeWidth();
                            f12 = (f - f11) * strokeWidth;
                            if (f12 != f2) {
                                rectF2.set((int) ((measuredWidth - (bm.M(16.0f) * f21)) + f12), (int) ((measuredHeight - (bm.M(16.0f) * f21)) + f12), (int) (((bm.M(16.0f) * f21) + measuredWidth) - f12), (int) (((bm.M(16.0f) * f21) + measuredHeight) - f12));
                                aiaVar.a(paint, f20);
                                paint.setStrokeWidth(f12);
                                canvas2.drawRoundRect(rectF2, bm.M(16.0f) * f21, bm.M(16.0f) * f21, paint);
                                paint.setStrokeWidth(strokeWidth);
                            }
                        }
                        int i8 = (int) (f20 * 255.0f);
                        cyb cybVar = this.o2;
                        drawable = cybVar == null ? cybVar.getDrawable("drawableReplyIcon") : null;
                        if (drawable == null) {
                            drawable = gyb.P0("drawableReplyIcon");
                        }
                        drawable.setAlpha(i8);
                        drawable.setBounds((int) (measuredWidth - ((drawable.getIntrinsicWidth() / 2) * f9)), (int) (measuredHeight - ((drawable.getIntrinsicHeight() / 2) * f9)), (int) (((drawable.getIntrinsicWidth() / 2) * f9) + measuredWidth), (int) (((drawable.getIntrinsicHeight() / 2) * f9) + measuredHeight));
                        drawable.draw(canvas2);
                        drawable.setAlpha(uv7.d4);
                        if (gw1Var2.pa != f2 || gw1Var2.isInPreviewMode() || gw1Var2.rb || (i2 = gw1Var2.g4) == 3 || i2 == 1) {
                            hf2Var = gw1Var2.ra;
                            if (hf2Var != null) {
                                hf2Var.P = 0.0f;
                                hf2Var.O = false;
                                return;
                            }
                            return;
                        }
                        canvas2.save();
                        if (gw1Var2.wa != f2) {
                            float measuredHeight2 = gw1Var2.A0.getMeasuredHeight() - gw1Var2.pa;
                            gw1 gw1Var3 = gw1Var2.va;
                            f5 = (measuredHeight2 + (gw1Var3 == null ? f2 : gw1Var3.qa)) * gw1Var2.wa;
                        } else {
                            f5 = f2;
                        }
                        canvas2.translate(f2, (getMeasuredHeight() - gw1Var2.db) - f5);
                        if (gw1Var2.ra == null) {
                            i5 = ((e) gw1Var2).currentAccount;
                            hf2 hf2Var2 = new hf2(i5, gw1Var2.fragmentView, gw1Var2.l6, gw1Var2.Wa, gw1Var2.Xa, gw1Var2.c(), gw1Var2.Ga);
                            gw1Var2.ra = hf2Var2;
                            hf2Var2.T = gw1Var2.Cd.e;
                            ArrayList arrayList = gw1Var2.cc;
                            if (arrayList == null || arrayList.isEmpty()) {
                                boolean z = gw1Var2.x4;
                                hf2 hf2Var3 = gw1Var2.ra;
                                if (z) {
                                    hf2Var3.g();
                                } else {
                                    hf2Var3.e();
                                }
                            } else {
                                gw1Var2.ra.f((TLRPC.Chat) gw1Var2.cc.get(0));
                            }
                            hf2 hf2Var4 = gw1Var2.ra;
                            hf2Var4.G.I();
                            qm qmVar = hf2Var4.m0;
                            if (qmVar != null && (es1Var = hf2Var4.b0) != null) {
                                qmVar.b(es1Var);
                            }
                            uv7.f(hf2Var4.f0).b(hf2Var4, i);
                        }
                        hf2 hf2Var5 = gw1Var2.ra;
                        int measuredWidth3 = getMeasuredWidth() - (gw1Var2.b8() ? bm.M(71.0f) : 0);
                        ImageReceiver imageReceiver = hf2Var5.G;
                        TextPaint textPaint = hf2Var5.f;
                        TextPaint textPaint2 = hf2Var5.h;
                        boolean z2 = hf2Var5.Y;
                        if (measuredWidth3 != hf2Var5.c || (z2 && (tL_forumTopic = hf2Var5.I) != null && hf2Var5.J != tL_forumTopic.id)) {
                            hf2Var5.d = bm.M(56.0f) / f4;
                            hf2Var5.c = measuredWidth3;
                            TLRPC.Chat chat = hf2Var5.H;
                            if (chat != null) {
                                M0 = chat.title;
                            } else {
                                TLRPC.TL_forumTopic tL_forumTopic2 = hf2Var5.I;
                                if (tL_forumTopic2 != null) {
                                    M0 = tL_forumTopic2.title;
                                } else {
                                    if (z2) {
                                        i3 = 0;
                                        M0 = ki6.a0(null, null, 2131743864, oj7.s1(hf2Var5.f0).M0(Long.valueOf(-hf2Var5.j0)).title);
                                    } else {
                                        i3 = 0;
                                        M0 = ki6.M0(2131743867, null);
                                    }
                                    int measureText = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                                    hf2Var5.y = measureText;
                                    int z3 = o40.z(60.0f, hf2Var5.c, measureText);
                                    hf2Var5.y = z3;
                                    hf2Var5.s = nab.c(M0, textPaint, z3, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, z3, 1, true);
                                    if (!hf2Var5.W) {
                                        M02 = ki6.M0(2131743865, null);
                                        M03 = ki6.M0(2131745969, null);
                                    } else if (z2) {
                                        M02 = ki6.M0(2131743863, null);
                                        M03 = ki6.M0(2131745968, null);
                                    } else {
                                        boolean z4 = hf2Var5.X;
                                        if (z4 && (i4 = hf2Var5.a) != hf2Var5.g0 && i4 != 0) {
                                            M02 = ki6.M0(2131743869, null);
                                            M03 = ki6.M0(2131745972, null);
                                        } else if (z4) {
                                            M02 = ki6.M0(2131743866, null);
                                            M03 = ki6.M0(2131745970, null);
                                        } else {
                                            M02 = ki6.M0(2131743868, null);
                                            M03 = ki6.M0(2131745971, null);
                                        }
                                    }
                                    int measureText2 = (int) textPaint2.measureText(M02);
                                    hf2Var5.E = measureText2;
                                    hf2Var5.E = o40.z(60.0f, hf2Var5.c, measureText2);
                                    int i9 = hf2Var5.E;
                                    Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                                    hf2Var5.w = new StaticLayout(M02, textPaint2, i9, alignment, 1.0f, 0.0f, false);
                                    int measureText3 = (int) textPaint2.measureText(M03);
                                    hf2Var5.F = measureText3;
                                    hf2Var5.F = o40.z(60.0f, hf2Var5.c, measureText3);
                                    hf2Var5.x = new StaticLayout(M03, textPaint2, hf2Var5.F, alignment, 1.0f, 0.0f, false);
                                    imageReceiver.i0((hf2Var5.c / f4) - (bm.M(40.0f) / f4), (bm.M(12.0f) + hf2Var5.d) - (bm.M(40.0f) / f4), bm.M(40.0f), bm.M(40.0f));
                                    imageReceiver.q0((int) (bm.M(40.0f) / f4));
                                    hf2Var5.d0.d(bm.M(28.0f), bm.M(100.0f));
                                    if (z2) {
                                        hf2Var5.J = hf2Var5.I == null ? 0L : r3.id;
                                    }
                                }
                            }
                            i3 = 0;
                            int measureText4 = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                            hf2Var5.y = measureText4;
                            int z32 = o40.z(60.0f, hf2Var5.c, measureText4);
                            hf2Var5.y = z32;
                            hf2Var5.s = nab.c(M0, textPaint, z32, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, z32, 1, true);
                            if (!hf2Var5.W) {
                            }
                            int measureText22 = (int) textPaint2.measureText(M02);
                            hf2Var5.E = measureText22;
                            hf2Var5.E = o40.z(60.0f, hf2Var5.c, measureText22);
                            int i92 = hf2Var5.E;
                            Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                            hf2Var5.w = new StaticLayout(M02, textPaint2, i92, alignment2, 1.0f, 0.0f, false);
                            int measureText32 = (int) textPaint2.measureText(M03);
                            hf2Var5.F = measureText32;
                            hf2Var5.F = o40.z(60.0f, hf2Var5.c, measureText32);
                            hf2Var5.x = new StaticLayout(M03, textPaint2, hf2Var5.F, alignment2, 1.0f, 0.0f, false);
                            imageReceiver.i0((hf2Var5.c / f4) - (bm.M(40.0f) / f4), (bm.M(12.0f) + hf2Var5.d) - (bm.M(40.0f) / f4), bm.M(40.0f), bm.M(40.0f));
                            imageReceiver.q0((int) (bm.M(40.0f) / f4));
                            hf2Var5.d0.d(bm.M(28.0f), bm.M(100.0f));
                            if (z2) {
                            }
                        }
                        float min = Math.min(f, gw1Var2.pa / bm.M(110.0f));
                        canvas2.translate(gw1Var2.b8() ? bm.X1(gw1Var2.k7(), bm.M(32.0f), bm.M(71.0f)) : 0.0f, -(gw1Var2.q7(rbc.c) + gw1Var2.U.getInputBubbleHeight() + gw1Var2.w.d() + bm.M(10.0f)));
                        gw1Var2.ra.a(canvas2, gw1Var2.A0, min, 1.0f - gw1Var2.wa);
                        canvas2.restore();
                        if (gw1Var2.va != null) {
                            canvas2.saveLayerAlpha(0.0f, 0.0f, r2.A0.getMeasuredWidth(), gw1Var2.va.A0.getMeasuredHeight(), (int) (gw1Var2.wa * f3), 31);
                            canvas2.translate(0.0f, (getMeasuredHeight() - gw1Var2.pa) - f5);
                            gw1Var2.va.A0.draw(canvas2);
                            canvas2.restore();
                            return;
                        }
                        return;
                    }
                    canvas2 = canvas;
                    f10 = f16;
                    aiaVar = aiaVar2;
                } else {
                    canvas2 = canvas;
                    aiaVar = aiaVar2;
                    f = 1.0f;
                    f2 = 0.0f;
                    f10 = f16;
                }
                paint = paint2;
                RectF rectF22 = bm.P;
                rectF22.set((int) (measuredWidth - (bm.M(16.0f) * f9)), (int) (measuredHeight - (bm.M(16.0f) * f9)), (int) ((bm.M(16.0f) * f9) + measuredWidth), (int) ((bm.M(16.0f) * f9) + measuredHeight));
                this.E3.rewind();
                Path.Direction direction2 = Path.Direction.CW;
                this.E3.addRoundRect(rectF22, bm.M(16.0f) * f9, bm.M(16.0f) * f9, direction2);
                canvas2.drawPath(this.E3, aiaVar.b(0.6f * f20 * f7, 1));
                i6 = (f8 > f2 ? 1 : (f8 == f2 ? 0 : -1));
                if (i6 == 0) {
                }
                rectF22.set((int) (measuredWidth - (bm.M(16.0f) * f9)), (int) (measuredHeight - (bm.M(16.0f) * f9)), (int) ((bm.M(16.0f) * f9) + measuredWidth), (int) ((bm.M(16.0f) * f9) + measuredHeight));
                this.E3.rewind();
                this.E3.addRoundRect(rectF22, bm.M(16.0f) * f9, bm.M(16.0f) * f9, direction2);
                canvas2.drawPath(this.E3, aiaVar.b(0.4f * f20, 1));
                if (i7 != 0) {
                }
                f11 = vo4Var3.a / f10;
                if (f11 != f2) {
                    float f212 = f11 + f;
                    float strokeWidth2 = paint.getStrokeWidth();
                    f12 = (f - f11) * strokeWidth2;
                    if (f12 != f2) {
                    }
                }
                int i82 = (int) (f20 * 255.0f);
                cyb cybVar2 = this.o2;
                if (cybVar2 == null) {
                }
                if (drawable == null) {
                }
                drawable.setAlpha(i82);
                drawable.setBounds((int) (measuredWidth - ((drawable.getIntrinsicWidth() / 2) * f9)), (int) (measuredHeight - ((drawable.getIntrinsicHeight() / 2) * f9)), (int) (((drawable.getIntrinsicWidth() / 2) * f9) + measuredWidth), (int) (((drawable.getIntrinsicHeight() / 2) * f9) + measuredHeight));
                drawable.draw(canvas2);
                drawable.setAlpha(uv7.d4);
                if (gw1Var2.pa != f2) {
                }
                hf2Var = gw1Var2.ra;
                if (hf2Var != null) {
                }
            }
        }
        canvas2 = canvas;
        f = 1.0f;
        f2 = 0.0f;
        f3 = 255.0f;
        f4 = 2.0f;
        i = 2;
        if (gw1Var2.pa != f2) {
        }
        hf2Var = gw1Var2.ra;
        if (hf2Var != null) {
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

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        oa9 oa9Var;
        a aVar;
        gw1 gw1Var = this.H3;
        vu1 vu1Var = gw1Var.w9;
        vu1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            bm.r(vu1Var.f0);
            vu1Var.z = false;
        }
        if (!this.W1 && ((oa9Var = gw1Var.za) == null || !oa9Var.a())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) gw1Var).actionBar;
            if (aVar.C() || gw1Var.Y7()) {
                return onInterceptTouchEvent;
            }
            J1(motionEvent);
            if (onInterceptTouchEvent || gw1Var.A9) {
                return true;
            }
        }
        return false;
    }

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        es1 es1Var;
        pu1 pu1Var;
        View view;
        db7 messageObject;
        gw1 gw1Var = this.H3;
        if (gw1Var.Fb && gw1Var.Eb && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            gw1Var.fa = true;
            gw1Var.Qc();
        }
        if (gw1Var.Fb && gw1Var.Eb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && gw1Var.D0 != null) {
            gw1Var.Fb = false;
            gw1Var.C0.G = false;
            db7 db7Var = (db7) gw1Var.G6[0].get(gw1Var.Gb);
            int indexOf = db7Var != null ? gw1Var.M6.indexOf(db7Var) : -1;
            if (indexOf >= 0) {
                int i5 = gw1Var.D0.K + indexOf;
                int M = bm.M(gw1Var.Jb ? 47.0f : 102.0f);
                int measuredHeight = ((getMeasuredHeight() - getPaddingBottom()) - ((int) gw1Var.R9)) - M;
                int U6 = gw1Var.U6(db7Var, false);
                hs1 hs1Var = gw1Var.C0;
                if (U6 <= measuredHeight) {
                    hs1Var.h1(i5, 0, true);
                } else {
                    hs1Var.h1(i5, Math.max(bm.M(50.0f) + gw1Var.f7(db7Var), M), false);
                }
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (gw1Var.Gb != 0 && (es1Var = gw1Var.A0) != null && (pu1Var = gw1Var.D0) != null && !pu1Var.O && !es1Var.W1) {
            int childCount = es1Var.getChildCount();
            int i6 = 0;
            while (true) {
                if (i6 >= childCount) {
                    view = null;
                    break;
                }
                view = gw1Var.A0.getChildAt(i6);
                if ((view instanceof yd2) && (messageObject = ((yd2) view).getMessageObject()) != null && messageObject.f1() == gw1Var.Gb && db7.B0(messageObject.k) == gw1Var.l6) {
                    break;
                } else {
                    i6++;
                }
            }
            int i7 = gw1Var.Hb;
            if (view == null) {
                if (i7 != Integer.MIN_VALUE) {
                    gw1Var.Va();
                }
            } else if (i7 != Integer.MIN_VALUE) {
                int top = view.getTop() - i7;
                if (top != 0) {
                    gw1Var.A0.scrollBy(0, top);
                }
            } else if (gw1Var.A0.getPaddingTop() > 0 && !gw1Var.Fb) {
                gw1Var.Hb = view.getTop();
            }
        }
        int i8 = this.i3;
        int i9 = i3 - i;
        if (i8 != i9) {
            if (i8 != 0) {
                gw1Var.D7(false);
            }
            this.i3 = i9;
        }
        int measuredHeight2 = getMeasuredHeight();
        if (this.G3 != measuredHeight2) {
            this.F3 = true;
            gs1 gs1Var = gw1Var.B0;
            if (gs1Var != null) {
                gs1Var.g();
            }
            gw1Var.q9.a();
            this.F3 = false;
            this.G3 = measuredHeight2;
        }
        gw1Var.j6 = false;
        vu1 vu1Var = gw1Var.w9;
        if (vu1Var != null && vu1Var.w()) {
            gw1Var.w9.v();
        }
        gw1Var.L7();
        gw1Var.d8();
    }

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        hf2 hf2Var;
        gw1 gw1Var = this.H3;
        on0 on0Var = gw1Var.Cd;
        vu1 vu1Var = gw1Var.w9;
        vu1Var.getClass();
        final byte b = 3;
        final byte b2 = 0;
        final byte b3 = 1;
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            bm.r(vu1Var.f0);
            vu1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            gw1Var.Ua = true;
        }
        if (gw1Var.pa != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, gw1Var.pa / bm.M(110.0f));
            final byte b4 = 2;
            if (motionEvent.getAction() != 1 || min != 1.0f || (hf2Var = gw1Var.ra) == null || hf2Var.S) {
                hf2 hf2Var2 = gw1Var.ra;
                if (hf2Var2 != null && hf2Var2.S) {
                    long currentTimeMillis = System.currentTimeMillis();
                    hf2 hf2Var3 = gw1Var.ra;
                    if (currentTimeMillis - hf2Var3.V < 500 && hf2Var3.N) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        gw1Var.sa = animatorSet;
                        if (gw1Var.ra != null) {
                            on0Var.a(false, true);
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(gw1Var.pa, bm.M(111.0f));
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: bs1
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
                                        gw1 gw1Var2 = es1Var.H3;
                                        gw1Var2.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var2.A0.invalidate();
                                        break;
                                    case 1:
                                        gw1 gw1Var3 = es1Var.H3;
                                        gw1Var3.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var3.A0.invalidate();
                                        break;
                                    case 2:
                                        gw1 gw1Var4 = es1Var.H3;
                                        gw1Var4.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var4.A0.invalidate();
                                        break;
                                    default:
                                        gw1 gw1Var5 = es1Var.H3;
                                        gw1Var5.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var5.A0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat.setDuration(400L);
                        ofFloat.setInterpolator(f73.f);
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(bm.M(111.0f), 0.0f);
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: bs1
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
                                        gw1 gw1Var2 = es1Var.H3;
                                        gw1Var2.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var2.A0.invalidate();
                                        break;
                                    case 1:
                                        gw1 gw1Var3 = es1Var.H3;
                                        gw1Var3.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var3.A0.invalidate();
                                        break;
                                    case 2:
                                        gw1 gw1Var4 = es1Var.H3;
                                        gw1Var4.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var4.A0.invalidate();
                                        break;
                                    default:
                                        gw1 gw1Var5 = es1Var.H3;
                                        gw1Var5.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var5.A0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat2.setStartDelay(600L);
                        ofFloat2.setDuration(250L);
                        ofFloat2.setInterpolator(cd2.V);
                        animatorSet.playSequentially(ofFloat, ofFloat2);
                        animatorSet.start();
                    }
                }
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(gw1Var.pa, 0.0f);
                gw1Var.sa = ofFloat3;
                if (gw1Var.ra != null) {
                    on0Var.a(false, true);
                }
                ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: bs1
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
                                gw1 gw1Var2 = es1Var.H3;
                                gw1Var2.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                gw1Var2.A0.invalidate();
                                break;
                            case 1:
                                gw1 gw1Var3 = es1Var.H3;
                                gw1Var3.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                gw1Var3.A0.invalidate();
                                break;
                            case 2:
                                gw1 gw1Var4 = es1Var.H3;
                                gw1Var4.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                gw1Var4.A0.invalidate();
                                break;
                            default:
                                gw1 gw1Var5 = es1Var.H3;
                                gw1Var5.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                gw1Var5.A0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat3.setDuration(250L);
                ofFloat3.setInterpolator(cd2.V);
                ofFloat3.start();
            } else if (hf2Var.L != 1.0f) {
                float f = gw1Var.pa;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, bm.M(8.0f) + f);
                gw1Var.sa = ofFloat4;
                ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: bs1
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
                                gw1 gw1Var2 = es1Var.H3;
                                gw1Var2.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                gw1Var2.A0.invalidate();
                                break;
                            case 1:
                                gw1 gw1Var3 = es1Var.H3;
                                gw1Var3.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                gw1Var3.A0.invalidate();
                                break;
                            case 2:
                                gw1 gw1Var4 = es1Var.H3;
                                gw1Var4.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                gw1Var4.A0.invalidate();
                                break;
                            default:
                                gw1 gw1Var5 = es1Var.H3;
                                gw1Var5.pa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                gw1Var5.A0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat4.setDuration(200L);
                f73 f73Var = f73.f;
                ofFloat4.setInterpolator(f73Var);
                ofFloat4.start();
                final hf2 hf2Var4 = gw1Var.ra;
                hp1 hp1Var = new hp1(this, (byte) 6);
                AnimatorSet animatorSet2 = hf2Var4.K;
                if (animatorSet2 != null) {
                    animatorSet2.removeAllListeners();
                    hf2Var4.K.cancel();
                }
                hf2Var4.Z = hp1Var;
                hf2Var4.K = new AnimatorSet();
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(hf2Var4.L, 1.0f);
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ff2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        hf2 hf2Var5 = hf2Var4;
                        hf2Var5.getClass();
                        switch (b5) {
                            case 0:
                                hf2Var5.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                hf2Var5.U.invalidate();
                                es1 es1Var = hf2Var5.b0;
                                if (es1Var != null) {
                                    es1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                hf2Var5.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                es1 es1Var2 = hf2Var5.b0;
                                if (es1Var2 != null) {
                                    es1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(hf2Var4.M, 0.0f);
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ff2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b3;
                        hf2 hf2Var5 = hf2Var4;
                        hf2Var5.getClass();
                        switch (b5) {
                            case 0:
                                hf2Var5.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                hf2Var5.U.invalidate();
                                es1 es1Var = hf2Var5.b0;
                                if (es1Var != null) {
                                    es1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                hf2Var5.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                es1 es1Var2 = hf2Var5.b0;
                                if (es1Var2 != null) {
                                    es1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                hf2Var4.K.addListener(new o91((Object) hf2Var4, (byte) 24));
                hf2Var4.K.playTogether(ofFloat5, ofFloat6);
                hf2Var4.K.setDuration(120L);
                hf2Var4.K.setInterpolator(f73Var);
                hf2Var4.K.start();
            } else {
                gw1Var.F4();
            }
        }
        if (!this.W1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) gw1Var).actionBar;
            if (aVar.C() || gw1Var.Y7()) {
                return onTouchEvent;
            }
            J1(motionEvent);
            if (gw1Var.E9 || gw1Var.A9 || onTouchEvent) {
                return true;
            }
        }
        return false;
    }

    @Override // gg9
    public final void r1(View view, float f, float f2, boolean z) {
        ya7 currentMessagesGroup;
        super.r1(view, f, f2, z);
        if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            db7 messageObject = yd2Var.getMessageObject();
            if (messageObject.K3() || messageObject.W2() || (currentMessagesGroup = yd2Var.getCurrentMessagesGroup()) == null) {
                return;
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (childAt != view && (childAt instanceof yd2)) {
                    yd2 yd2Var2 = (yd2) childAt;
                    if (yd2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                        yd2Var2.setPressed(z);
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
        mv9 k4;
        ccd ccdVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.H3.x9;
        if (view != null) {
            if ((view instanceof yd2) && (k4 = ((yd2) view).k4()) != null && (ccdVar = k4.g0) != null && k4.h0 && ccdVar.w && !ccdVar.E) {
                if (!ccdVar.x) {
                    return;
                }
                if (!ccdVar.y && (ccdVar.L & 3) != 1) {
                    return;
                }
            }
            J1(null);
        }
    }

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.F3) {
            return;
        }
        qw1 qw1Var = this.H3.Rc;
        if (qw1Var.b != 0) {
            int childCount = qw1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                qw1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override // gg9, androidx.recyclerview.widget.RecyclerView
    public final void setItemAnimator(qg9 qg9Var) {
        if (this.W1) {
            return;
        }
        super.setItemAnimator(qg9Var);
    }

    @Override // gg9, android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            gw1 gw1Var = this.H3;
            gw1Var.K7();
            gw1Var.M7();
        }
    }
}
