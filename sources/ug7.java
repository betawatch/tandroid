// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ug7 extends un9 {
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final ArrayList l3;
    public final ArrayList m3;
    public final /* synthetic */ pc8 n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ug7(pc8 pc8Var, Context context, yg7 yg7Var) {
        super(context, yg7Var);
        this.n3 = pc8Var;
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = new ArrayList();
        this.m3 = new ArrayList(10);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ac  */
    @Override // un9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        int i2;
        float f2;
        boolean z;
        float f3;
        int i3;
        ArrayList arrayList;
        lh7 currentMessagesGroup;
        int backgroundDrawableLeft;
        int backgroundDrawableRight;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        canvas.save();
        this.I1.setEmpty();
        int childCount = getChildCount();
        int i11 = 0;
        lh7 lh7Var = null;
        while (true) {
            f = 0.0f;
            i = 4;
            i2 = 2;
            f2 = 2.0f;
            z = true;
            if (i11 >= childCount) {
                break;
            }
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 4) {
                if (childAt instanceof dg2) {
                    dg2 dg2Var = (dg2) childAt;
                    lh7 currentMessagesGroup2 = dg2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 == null || currentMessagesGroup2 != lh7Var) {
                        ih7 currentPosition = dg2Var.getCurrentPosition();
                        ig7 backgroundDrawable = dg2Var.getBackgroundDrawable();
                        if ((backgroundDrawable.f || dg2Var.K2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                            int y = (int) dg2Var.getY();
                            canvas.save();
                            if (currentPosition == null) {
                                i10 = dg2Var.getMeasuredHeight();
                            } else {
                                int measuredHeight = dg2Var.getMeasuredHeight() + y;
                                long j = 0;
                                float f4 = 0.0f;
                                for (int i12 = 0; i12 < childCount; i12++) {
                                    View childAt2 = getChildAt(i12);
                                    if (childAt2 instanceof dg2) {
                                        dg2 dg2Var2 = (dg2) childAt2;
                                        if (dg2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                            ig7 backgroundDrawable2 = dg2Var2.getBackgroundDrawable();
                                            int min = Math.min(y, (int) dg2Var2.getY());
                                            int max = Math.max(measuredHeight, dg2Var2.getMeasuredHeight() + ((int) dg2Var2.getY()));
                                            long j2 = backgroundDrawable2.l;
                                            if (j2 > j) {
                                                float x = dg2Var2.getX() + backgroundDrawable2.h;
                                                f4 = dg2Var2.getY() + backgroundDrawable2.i;
                                                f = x;
                                                j = j2;
                                            }
                                            y = min;
                                            measuredHeight = max;
                                        }
                                    }
                                }
                                backgroundDrawable.j = f;
                                backgroundDrawable.k = f4 - y;
                                i10 = measuredHeight - y;
                            }
                            int i13 = i10 + y;
                            canvas.clipRect(0, y, getMeasuredWidth(), i13);
                            backgroundDrawable.b = null;
                            backgroundDrawable.a.setColor(d7c.u0(d7c.sd, this.r2));
                            backgroundDrawable.setBounds(0, y, getMeasuredWidth(), i13);
                            backgroundDrawable.draw(canvas);
                            canvas.restore();
                        }
                        lh7Var = currentMessagesGroup2;
                    }
                } else if (childAt instanceof do1) {
                    do1 do1Var = (do1) childAt;
                    if (do1Var.T()) {
                        canvas.save();
                        canvas.translate(do1Var.getX(), do1Var.getY() + do1Var.getPaddingTop());
                        canvas.scale(do1Var.getScaleX(), do1Var.getScaleY(), do1Var.getMeasuredWidth() / 2.0f, do1Var.getMeasuredHeight() / 2.0f);
                        do1Var.D(canvas, true);
                        do1Var.J(canvas, true);
                        canvas.restore();
                    }
                }
            }
            i11++;
        }
        int i14 = 0;
        while (i14 < 3) {
            ArrayList arrayList2 = this.m3;
            arrayList2.clear();
            if (i14 != i2 || this.Z1) {
                int i15 = 0;
                while (i15 < childCount) {
                    View childAt3 = getChildAt(i15);
                    if (childAt3 instanceof dg2) {
                        dg2 dg2Var3 = (dg2) childAt3;
                        if (childAt3.getY() <= getHeight() && childAt3.getY() + childAt3.getHeight() >= f && dg2Var3.getVisibility() != i && dg2Var3.getVisibility() != 8 && (currentMessagesGroup = dg2Var3.getCurrentMessagesGroup()) != null) {
                            kh7 kh7Var = currentMessagesGroup.m;
                            if ((i14 != 0 || currentMessagesGroup.d.size() != z) && ((i14 != z || kh7Var.i) && ((i14 != 0 || !dg2Var3.getMessageObject().Z) && (i14 != z || dg2Var3.getMessageObject().Z)))) {
                                boolean z2 = dg2Var3.Ya;
                                if (i14 == i2) {
                                    if (!z2) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                        kh7Var.a = 0;
                                        kh7Var.b = 0;
                                        kh7Var.c = 0;
                                        kh7Var.d = 0;
                                        kh7Var.l = false;
                                        kh7Var.k = false;
                                        kh7Var.m = dg2Var3;
                                        arrayList2.add(currentMessagesGroup);
                                    }
                                    kh7Var.k = dg2Var3.V2();
                                    kh7Var.l = dg2Var3.U2();
                                    backgroundDrawableLeft = dg2Var3.getBackgroundDrawableLeft() + dg2Var3.getLeft();
                                    backgroundDrawableRight = dg2Var3.getBackgroundDrawableRight() + dg2Var3.getLeft();
                                    int backgroundDrawableTop = dg2Var3.getBackgroundDrawableTop() + dg2Var3.getPaddingTop() + dg2Var3.getTop();
                                    int backgroundDrawableBottom = dg2Var3.getBackgroundDrawableBottom() + dg2Var3.getPaddingTop() + dg2Var3.getTop();
                                    if ((dg2Var3.getCurrentPosition().l & i) == 0) {
                                        backgroundDrawableTop -= cn.M(10.0f);
                                    }
                                    i4 = backgroundDrawableTop;
                                    if ((dg2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = cn.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    i5 = backgroundDrawableBottom;
                                    if (dg2Var3.Ya) {
                                        kh7Var.m = dg2Var3;
                                    }
                                    i6 = kh7Var.b;
                                    if (i6 != 0 || i4 < i6) {
                                        kh7Var.b = i4;
                                    }
                                    i7 = kh7Var.d;
                                    if (i7 != 0 || i5 > i7) {
                                        kh7Var.d = i5;
                                    }
                                    i8 = kh7Var.a;
                                    if (i8 != 0 || backgroundDrawableLeft < i8) {
                                        kh7Var.a = backgroundDrawableLeft;
                                    }
                                    i9 = kh7Var.c;
                                    if (i9 != 0 || backgroundDrawableRight > i9) {
                                        kh7Var.c = backgroundDrawableRight;
                                    }
                                } else {
                                    if (z2) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                    }
                                    kh7Var.k = dg2Var3.V2();
                                    kh7Var.l = dg2Var3.U2();
                                    backgroundDrawableLeft = dg2Var3.getBackgroundDrawableLeft() + dg2Var3.getLeft();
                                    backgroundDrawableRight = dg2Var3.getBackgroundDrawableRight() + dg2Var3.getLeft();
                                    int backgroundDrawableTop2 = dg2Var3.getBackgroundDrawableTop() + dg2Var3.getPaddingTop() + dg2Var3.getTop();
                                    int backgroundDrawableBottom2 = dg2Var3.getBackgroundDrawableBottom() + dg2Var3.getPaddingTop() + dg2Var3.getTop();
                                    if ((dg2Var3.getCurrentPosition().l & i) == 0) {
                                    }
                                    i4 = backgroundDrawableTop2;
                                    if ((dg2Var3.getCurrentPosition().l & 8) == 0) {
                                    }
                                    i5 = backgroundDrawableBottom2;
                                    if (dg2Var3.Ya) {
                                    }
                                    i6 = kh7Var.b;
                                    if (i6 != 0) {
                                    }
                                    kh7Var.b = i4;
                                    i7 = kh7Var.d;
                                    if (i7 != 0) {
                                    }
                                    kh7Var.d = i5;
                                    i8 = kh7Var.a;
                                    if (i8 != 0) {
                                    }
                                    kh7Var.a = backgroundDrawableLeft;
                                    i9 = kh7Var.c;
                                    if (i9 != 0) {
                                    }
                                    kh7Var.c = backgroundDrawableRight;
                                }
                            }
                        }
                    }
                    i15++;
                    i2 = 2;
                    f = 0.0f;
                }
                int i16 = 0;
                while (i16 < arrayList2.size()) {
                    lh7 lh7Var2 = (lh7) arrayList2.get(i16);
                    kh7 kh7Var2 = lh7Var2.m;
                    float X1 = kh7Var2.m.X1(z);
                    float f5 = kh7Var2.a + X1 + kh7Var2.e;
                    float f6 = kh7Var2.b + kh7Var2.f;
                    float f7 = kh7Var2.g + kh7Var2.c + X1;
                    float f8 = kh7Var2.d + kh7Var2.h;
                    if (!kh7Var2.j) {
                        f6 += kh7Var2.m.getTranslationY();
                        f8 += kh7Var2.m.getTranslationY();
                    }
                    boolean z3 = (kh7Var2.m.getScaleX() == 1.0f && kh7Var2.m.getScaleY() == 1.0f) ? false : z;
                    if (z3) {
                        canvas.save();
                        arrayList = arrayList2;
                        canvas.scale(kh7Var2.m.getScaleX(), kh7Var2.m.getScaleY(), bs1.x(f7, f5, f2, f5), bs1.x(f8, f6, f2, f6));
                    } else {
                        arrayList = arrayList2;
                    }
                    float f9 = f2;
                    float f10 = f6;
                    float f11 = f8;
                    kh7Var2.m.L0(canvas, (int) f5, (int) f6, (int) f7, (int) f8, kh7Var2.k, kh7Var2.l, false, 0);
                    kh7Var2.m = null;
                    kh7Var2.o = lh7Var2.c;
                    if (z3) {
                        canvas.restore();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt4 = getChildAt(i17);
                            if (childAt4 instanceof dg2) {
                                dg2 dg2Var4 = (dg2) childAt4;
                                if (dg2Var4.getCurrentMessagesGroup() == lh7Var2) {
                                    int left = dg2Var4.getLeft();
                                    int top = dg2Var4.getTop();
                                    childAt4.setPivotX(((f7 - f5) / f9) + (f5 - left));
                                    childAt4.setPivotY(((f11 - f10) / f9) + (f10 - top));
                                }
                            }
                        }
                    }
                    i16++;
                    arrayList2 = arrayList;
                    f2 = f9;
                    z = true;
                }
                i3 = 2;
            } else {
                i3 = i2;
            }
            i14++;
            i2 = i3;
            f2 = f2;
            z = true;
            f = 0.0f;
            i = 4;
        }
        super.dispatchDraw(canvas);
        ArrayList arrayList3 = this.i3;
        int size = arrayList3.size();
        if (size > 0) {
            for (int i18 = 0; i18 < size; i18++) {
                dg2 dg2Var5 = (dg2) arrayList3.get(i18);
                canvas.save();
                canvas.translate(dg2Var5.X1(false) + dg2Var5.getLeft(), dg2Var5.getY());
                dg2Var5.B1(dg2Var5.a() ? dg2Var5.getAlpha() : 1.0f, canvas, true);
                canvas.restore();
            }
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.j3;
        int size2 = arrayList4.size();
        if (size2 > 0) {
            for (int i19 = 0; i19 < size2; i19++) {
                dg2 dg2Var6 = (dg2) arrayList4.get(i19);
                float X12 = dg2Var6.X1(false) + dg2Var6.getLeft();
                float y2 = dg2Var6.getY();
                float alpha = dg2Var6.a() ? dg2Var6.getAlpha() : 1.0f;
                canvas.save();
                canvas.translate(X12, y2);
                dg2Var6.setInvalidatesParent(true);
                dg2Var6.i1(canvas, alpha);
                dg2Var6.setInvalidatesParent(false);
                canvas.restore();
            }
            arrayList4.clear();
        }
        ArrayList arrayList5 = this.k3;
        int size3 = arrayList5.size();
        if (size3 > 0) {
            for (int i20 = 0; i20 < size3; i20++) {
                dg2 dg2Var7 = (dg2) arrayList5.get(i20);
                boolean z4 = dg2Var7.getCurrentPosition() != null && (dg2Var7.getCurrentPosition().l & 1) == 0;
                float alpha2 = dg2Var7.a() ? dg2Var7.getAlpha() : 1.0f;
                float X13 = dg2Var7.X1(false) + dg2Var7.getLeft();
                float y3 = dg2Var7.getY();
                canvas.save();
                lh7 currentMessagesGroup3 = dg2Var7.getCurrentMessagesGroup();
                if (currentMessagesGroup3 != null) {
                    kh7 kh7Var3 = currentMessagesGroup3.m;
                    if (kh7Var3.j) {
                        float X14 = dg2Var7.X1(true);
                        float f12 = kh7Var3.a + X14 + kh7Var3.e;
                        float f13 = kh7Var3.b + kh7Var3.f;
                        float f14 = kh7Var3.c + X14 + kh7Var3.g;
                        float f15 = kh7Var3.d + kh7Var3.h;
                        if (!kh7Var3.j) {
                            f13 += dg2Var7.getTranslationY();
                            f15 += dg2Var7.getTranslationY();
                        }
                        canvas.clipRect(f12 + cn.M(8.0f), f13 + cn.M(8.0f), f14 - cn.M(8.0f), f15 - cn.M(8.0f));
                    }
                }
                if (dg2Var7.getTransitionParams().w0) {
                    canvas.translate(X13, y3);
                    dg2Var7.setInvalidatesParent(true);
                    dg2Var7.R0(alpha2, canvas, z4);
                    dg2Var7.setInvalidatesParent(false);
                    canvas.restore();
                }
            }
            f3 = 8.0f;
            arrayList5.clear();
        } else {
            f3 = 8.0f;
        }
        ArrayList arrayList6 = this.l3;
        int size4 = arrayList6.size();
        if (size4 > 0) {
            for (int i21 = 0; i21 < size4; i21++) {
                dg2 dg2Var8 = (dg2) arrayList6.get(i21);
                if (dg2Var8.getCurrentPosition() == null || (dg2Var8.getCurrentPosition().l & 1) != 0) {
                    float alpha3 = dg2Var8.a() ? dg2Var8.getAlpha() : 1.0f;
                    float X15 = dg2Var8.X1(false) + dg2Var8.getLeft();
                    float y4 = dg2Var8.getY();
                    canvas.save();
                    lh7 currentMessagesGroup4 = dg2Var8.getCurrentMessagesGroup();
                    if (currentMessagesGroup4 != null) {
                        kh7 kh7Var4 = currentMessagesGroup4.m;
                        if (kh7Var4.j) {
                            float X16 = dg2Var8.X1(true);
                            float f16 = kh7Var4.a + X16 + kh7Var4.e;
                            float f17 = kh7Var4.b + kh7Var4.f;
                            float f18 = kh7Var4.c + X16 + kh7Var4.g;
                            float f19 = kh7Var4.d + kh7Var4.h;
                            if (!kh7Var4.j) {
                                f17 += dg2Var8.getTranslationY();
                                f19 += dg2Var8.getTranslationY();
                            }
                            canvas.clipRect(f16 + cn.M(f3), f17 + cn.M(f3), f18 - cn.M(f3), f19 - cn.M(f3));
                        }
                    }
                    if (dg2Var8.getTransitionParams().w0) {
                        canvas.translate(X15, y4);
                        dg2Var8.setInvalidatesParent(true);
                        dg2Var8.r1(canvas, alpha3, null);
                        dg2Var8.W0(canvas, alpha3);
                        dg2Var8.setInvalidatesParent(false);
                        canvas.restore();
                    }
                }
            }
            arrayList6.clear();
        }
        canvas.restore();
    }

    /* JADX WARN: Code restructure failed: missing block: B:188:0x00ff, code lost:
    
        if ((r10 & 1) != 0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x00b2, code lost:
    
        if (r5.c != 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a5, code lost:
    
        if (r6.getTransitionParams().x0 != false) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x010c  */
    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        do1 do1Var;
        float f;
        ImageReceiver avatarImage;
        float f2;
        boolean z;
        int i;
        int b;
        int b2;
        int i2;
        pc8 pc8Var = this.n3;
        lh7 lh7Var = pc8Var.y0;
        dg2 dg2Var = null;
        if (view instanceof dg2) {
            dg2Var = (dg2) view;
            do1Var = null;
        } else {
            do1Var = view instanceof do1 ? (do1) view : null;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (dg2Var != null && dg2Var.s2()) {
            canvas.save();
            canvas.translate(dg2Var.getX(), dg2Var.getY() + dg2Var.getPaddingTop());
            dg2Var.j1(canvas);
            canvas.restore();
        } else if (do1Var != null) {
            canvas.save();
            canvas.translate(do1Var.getX(), do1Var.getY());
            do1Var.I(canvas);
            canvas.restore();
        }
        float f3 = 0.0f;
        if (view.getTranslationY() != 0.0f) {
            canvas.save();
            canvas.translate(0.0f, view.getTranslationY());
        }
        if (dg2Var != null) {
            dg2Var.T0(canvas);
        }
        if (view.getTranslationY() != 0.0f) {
            canvas.restore();
        }
        if (view.getTranslationY() != 0.0f) {
            canvas.save();
            canvas.translate(0.0f, view.getTranslationY());
        }
        if (dg2Var != null) {
            dg2Var.getMessageObject();
            ih7 currentPosition = dg2Var.getCurrentPosition();
            if (currentPosition != null) {
                if (!currentPosition.h) {
                    if (currentPosition.a == 0) {
                    }
                    if (currentPosition == null || dg2Var.getTransitionParams().D0 || dg2Var.getTransitionParams().x0) {
                        if (currentPosition != null || (currentPosition.l & dg2Var.z()) != 0) {
                            this.k3.add(dg2Var);
                        }
                        if (currentPosition != null) {
                            int i3 = currentPosition.l;
                            if ((i3 & 8) != 0) {
                            }
                        }
                        this.l3.add(dg2Var);
                    }
                    avatarImage = dg2Var.getAvatarImage();
                    if (avatarImage != null) {
                        boolean z2 = this.Z1 || (lh7Var != null && lh7Var.m.j);
                        int top = z2 ? view.getTop() : (int) view.getY();
                        if (!dg2Var.j() || (b2 = pc8Var.w0.W(view).b()) < 0) {
                            f2 = 0.0f;
                            z = true;
                        } else {
                            if (lh7Var == null || currentPosition == null) {
                                f2 = 0.0f;
                                z = true;
                                i2 = b2 - 1;
                            } else {
                                int indexOf = lh7Var.e.indexOf(currentPosition);
                                int size = lh7Var.e.size();
                                z = true;
                                if ((currentPosition.l & 8) == 0) {
                                    i2 = b2 - 1;
                                    int i4 = indexOf + 1;
                                    while (i4 < size) {
                                        f2 = f3;
                                        if (((ih7) lh7Var.e.get(i4)).c > currentPosition.d) {
                                            break;
                                        }
                                        i2--;
                                        i4++;
                                        f3 = f2;
                                    }
                                } else {
                                    i2 = (b2 - size) + indexOf;
                                }
                                f2 = f3;
                            }
                            if (N(i2) != null) {
                                if (view.getTranslationY() != f2) {
                                    canvas.restore();
                                }
                                avatarImage.u0(false, false);
                                return drawChild;
                            }
                        }
                        float checkBoxTranslation = dg2Var.getCheckBoxTranslation() + dg2Var.getSlidingOffsetX();
                        int top2 = (int) ((z2 ? view.getTop() : view.getY()) + dg2Var.getLayoutHeight() + dg2Var.getTransitionParams().j0);
                        int measuredHeight = getMeasuredHeight() - getPaddingBottom();
                        boolean z3 = ((dg2Var.q1 || dg2Var.r1) && checkBoxTranslation == f2) ? z : false;
                        if (dg2Var.W2() || dg2Var.getTransitionParams().n2) {
                            if (dg2Var.getTransitionParams().n2) {
                                float f4 = dg2Var.getTransitionParams().N1;
                                if (!dg2Var.W2()) {
                                    f4 = 1.0f - f4;
                                }
                                top2 = (int) pl4.z(1.0f, f4, Math.min(top2, measuredHeight), top2 * f4);
                            }
                        } else if (top2 > measuredHeight) {
                            top2 = measuredHeight;
                        }
                        if (!z2 && view.getTranslationY() != f2) {
                            canvas.restore();
                        }
                        if (dg2Var.f() && (b = W(view).b()) >= 0) {
                            int i5 = 0;
                            while (i5 < 20) {
                                i5++;
                                if (lh7Var != null && currentPosition != null) {
                                    int indexOf2 = lh7Var.e.indexOf(currentPosition);
                                    if (indexOf2 < 0) {
                                        break;
                                    }
                                    lh7Var.e.size();
                                    if ((currentPosition.l & 4) == 0) {
                                        b++;
                                        int i6 = indexOf2 - 1;
                                        while (i6 >= 0) {
                                            i = top2;
                                            if (((ih7) lh7Var.e.get(i6)).d < currentPosition.c) {
                                                break;
                                            }
                                            b++;
                                            i6--;
                                            top2 = i;
                                        }
                                    } else {
                                        b = b + indexOf2 + 1;
                                    }
                                    i = top2;
                                } else {
                                    i = top2;
                                    b++;
                                }
                                vo9 N = N(b);
                                if (N == null) {
                                    break;
                                }
                                View view2 = N.a;
                                top = view2.getTop();
                                if (!(view2 instanceof dg2)) {
                                    break;
                                }
                                dg2Var = (dg2) view2;
                                float checkBoxTranslation2 = dg2Var.getCheckBoxTranslation() + dg2Var.getSlidingOffsetX();
                                if (z3 && checkBoxTranslation2 > f2) {
                                    checkBoxTranslation = checkBoxTranslation2;
                                }
                                if (!dg2Var.f()) {
                                    break;
                                }
                                top2 = i;
                            }
                        }
                        i = top2;
                        int M = i - cn.M(42.0f) < top ? cn.M(42.0f) + top : i;
                        if (!dg2Var.j()) {
                            int bottom = z2 ? dg2Var.getBottom() : (int) (dg2Var.getY() + dg2Var.getMeasuredHeight() + dg2Var.getTransitionParams().j0);
                            if (M > bottom) {
                                M = bottom;
                            }
                        }
                        canvas.save();
                        if (checkBoxTranslation != f2) {
                            canvas.translate(checkBoxTranslation, f2);
                        }
                        if (dg2Var.getCurrentMessagesGroup() != null && dg2Var.getCurrentMessagesGroup().m.j) {
                            M = (int) (M - dg2Var.getTranslationY());
                        }
                        avatarImage.P0 = M - cn.M(40.0f);
                        if (dg2Var.a()) {
                            avatarImage.setAlpha(dg2Var.getAlpha());
                            canvas.scale(dg2Var.getScaleX(), dg2Var.getScaleY(), dg2Var.getPivotX() + dg2Var.getX(), dg2Var.getY() + (dg2Var.getHeight() >> 1));
                        } else {
                            avatarImage.setAlpha(1.0f);
                        }
                        avatarImage.u0(z, false);
                        avatarImage.g(canvas);
                        canvas.restore();
                        if (z2) {
                            f = 0.0f;
                        } else {
                            f = 0.0f;
                            if (view.getTranslationY() != 0.0f) {
                                canvas.save();
                            }
                        }
                        if (view.getTranslationY() != f) {
                            canvas.restore();
                        }
                        return drawChild;
                    }
                }
            }
            if (currentPosition == null || currentPosition.h) {
                this.i3.add(dg2Var);
            }
            if ((currentPosition == null || (currentPosition.a == 0 && currentPosition.c == 0)) && dg2Var.r2()) {
                this.j3.add(dg2Var);
            }
            if (currentPosition == null) {
            }
            if (currentPosition != null) {
            }
            this.k3.add(dg2Var);
            if (currentPosition != null) {
            }
            this.l3.add(dg2Var);
            avatarImage = dg2Var.getAvatarImage();
            if (avatarImage != null) {
            }
        }
        f = 0.0f;
        if (view.getTranslationY() != f) {
        }
        return drawChild;
    }
}
