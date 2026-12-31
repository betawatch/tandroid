// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class g77 extends rb9 {
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final ArrayList l3;
    public final ArrayList m3;
    public final /* synthetic */ y28 n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g77(y28 y28Var, Context context, j77 j77Var) {
        super(context, j77Var);
        this.n3 = y28Var;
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
    @Override // rb9, android.view.ViewGroup, android.view.View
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
        u77 currentMessagesGroup;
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
        u77 u77Var = null;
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
                if (childAt instanceof hc2) {
                    hc2 hc2Var = (hc2) childAt;
                    u77 currentMessagesGroup2 = hc2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 == null || currentMessagesGroup2 != u77Var) {
                        r77 currentPosition = hc2Var.getCurrentPosition();
                        v67 backgroundDrawable = hc2Var.getBackgroundDrawable();
                        if ((backgroundDrawable.f || hc2Var.N2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                            int y = (int) hc2Var.getY();
                            canvas.save();
                            if (currentPosition == null) {
                                i10 = hc2Var.getMeasuredHeight();
                            } else {
                                int measuredHeight = hc2Var.getMeasuredHeight() + y;
                                long j = 0;
                                float f4 = 0.0f;
                                for (int i12 = 0; i12 < childCount; i12++) {
                                    View childAt2 = getChildAt(i12);
                                    if (childAt2 instanceof hc2) {
                                        hc2 hc2Var2 = (hc2) childAt2;
                                        if (hc2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                            v67 backgroundDrawable2 = hc2Var2.getBackgroundDrawable();
                                            int min = Math.min(y, (int) hc2Var2.getY());
                                            int max = Math.max(measuredHeight, hc2Var2.getMeasuredHeight() + ((int) hc2Var2.getY()));
                                            long j2 = backgroundDrawable2.l;
                                            if (j2 > j) {
                                                float x = hc2Var2.getX() + backgroundDrawable2.h;
                                                f4 = hc2Var2.getY() + backgroundDrawable2.i;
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
                            backgroundDrawable.a.setColor(ave.u0(ave.sd, this.r2));
                            backgroundDrawable.setBounds(0, y, getMeasuredWidth(), i13);
                            backgroundDrawable.draw(canvas);
                            canvas.restore();
                        }
                        u77Var = currentMessagesGroup2;
                    }
                } else if (childAt instanceof wl1) {
                    wl1 wl1Var = (wl1) childAt;
                    if (wl1Var.U()) {
                        canvas.save();
                        canvas.translate(wl1Var.getX(), wl1Var.getY() + wl1Var.getPaddingTop());
                        canvas.scale(wl1Var.getScaleX(), wl1Var.getScaleY(), wl1Var.getMeasuredWidth() / 2.0f, wl1Var.getMeasuredHeight() / 2.0f);
                        wl1Var.B(canvas, true);
                        wl1Var.H(canvas, true);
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
                    if (childAt3 instanceof hc2) {
                        hc2 hc2Var3 = (hc2) childAt3;
                        if (childAt3.getY() <= getHeight() && childAt3.getY() + childAt3.getHeight() >= f && hc2Var3.getVisibility() != i && hc2Var3.getVisibility() != 8 && (currentMessagesGroup = hc2Var3.getCurrentMessagesGroup()) != null) {
                            t77 t77Var = currentMessagesGroup.m;
                            if ((i14 != 0 || currentMessagesGroup.d.size() != z) && ((i14 != z || t77Var.i) && ((i14 != 0 || !hc2Var3.getMessageObject().Z) && (i14 != z || hc2Var3.getMessageObject().Z)))) {
                                boolean z2 = hc2Var3.lb;
                                if (i14 == i2) {
                                    if (!z2) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                        t77Var.a = 0;
                                        t77Var.b = 0;
                                        t77Var.c = 0;
                                        t77Var.d = 0;
                                        t77Var.l = false;
                                        t77Var.k = false;
                                        t77Var.m = hc2Var3;
                                        arrayList2.add(currentMessagesGroup);
                                    }
                                    t77Var.k = hc2Var3.Y2();
                                    t77Var.l = hc2Var3.X2();
                                    backgroundDrawableLeft = hc2Var3.getBackgroundDrawableLeft() + hc2Var3.getLeft();
                                    backgroundDrawableRight = hc2Var3.getBackgroundDrawableRight() + hc2Var3.getLeft();
                                    int backgroundDrawableTop = hc2Var3.getBackgroundDrawableTop() + hc2Var3.getPaddingTop() + hc2Var3.getTop();
                                    int backgroundDrawableBottom = hc2Var3.getBackgroundDrawableBottom() + hc2Var3.getPaddingTop() + hc2Var3.getTop();
                                    if ((hc2Var3.getCurrentPosition().l & i) == 0) {
                                        backgroundDrawableTop -= pm.M(10.0f);
                                    }
                                    i4 = backgroundDrawableTop;
                                    if ((hc2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = pm.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    i5 = backgroundDrawableBottom;
                                    if (hc2Var3.lb) {
                                        t77Var.m = hc2Var3;
                                    }
                                    i6 = t77Var.b;
                                    if (i6 != 0 || i4 < i6) {
                                        t77Var.b = i4;
                                    }
                                    i7 = t77Var.d;
                                    if (i7 != 0 || i5 > i7) {
                                        t77Var.d = i5;
                                    }
                                    i8 = t77Var.a;
                                    if (i8 != 0 || backgroundDrawableLeft < i8) {
                                        t77Var.a = backgroundDrawableLeft;
                                    }
                                    i9 = t77Var.c;
                                    if (i9 != 0 || backgroundDrawableRight > i9) {
                                        t77Var.c = backgroundDrawableRight;
                                    }
                                } else {
                                    if (z2) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                    }
                                    t77Var.k = hc2Var3.Y2();
                                    t77Var.l = hc2Var3.X2();
                                    backgroundDrawableLeft = hc2Var3.getBackgroundDrawableLeft() + hc2Var3.getLeft();
                                    backgroundDrawableRight = hc2Var3.getBackgroundDrawableRight() + hc2Var3.getLeft();
                                    int backgroundDrawableTop2 = hc2Var3.getBackgroundDrawableTop() + hc2Var3.getPaddingTop() + hc2Var3.getTop();
                                    int backgroundDrawableBottom2 = hc2Var3.getBackgroundDrawableBottom() + hc2Var3.getPaddingTop() + hc2Var3.getTop();
                                    if ((hc2Var3.getCurrentPosition().l & i) == 0) {
                                    }
                                    i4 = backgroundDrawableTop2;
                                    if ((hc2Var3.getCurrentPosition().l & 8) == 0) {
                                    }
                                    i5 = backgroundDrawableBottom2;
                                    if (hc2Var3.lb) {
                                    }
                                    i6 = t77Var.b;
                                    if (i6 != 0) {
                                    }
                                    t77Var.b = i4;
                                    i7 = t77Var.d;
                                    if (i7 != 0) {
                                    }
                                    t77Var.d = i5;
                                    i8 = t77Var.a;
                                    if (i8 != 0) {
                                    }
                                    t77Var.a = backgroundDrawableLeft;
                                    i9 = t77Var.c;
                                    if (i9 != 0) {
                                    }
                                    t77Var.c = backgroundDrawableRight;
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
                    u77 u77Var2 = (u77) arrayList2.get(i16);
                    t77 t77Var2 = u77Var2.m;
                    float a2 = t77Var2.m.a2(z);
                    float f5 = t77Var2.a + a2 + t77Var2.e;
                    float f6 = t77Var2.b + t77Var2.f;
                    float f7 = t77Var2.g + t77Var2.c + a2;
                    float f8 = t77Var2.d + t77Var2.h;
                    if (!t77Var2.j) {
                        f6 += t77Var2.m.getTranslationY();
                        f8 += t77Var2.m.getTranslationY();
                    }
                    boolean z3 = (t77Var2.m.getScaleX() == 1.0f && t77Var2.m.getScaleY() == 1.0f) ? false : z;
                    if (z3) {
                        canvas.save();
                        arrayList = arrayList2;
                        canvas.scale(t77Var2.m.getScaleX(), t77Var2.m.getScaleY(), vp1.x(f7, f5, f2, f5), vp1.x(f8, f6, f2, f6));
                    } else {
                        arrayList = arrayList2;
                    }
                    float f9 = f2;
                    float f10 = f6;
                    float f11 = f8;
                    t77Var2.m.L0(canvas, (int) f5, (int) f6, (int) f7, (int) f8, t77Var2.k, t77Var2.l, false, 0);
                    t77Var2.m = null;
                    t77Var2.o = u77Var2.c;
                    if (z3) {
                        canvas.restore();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt4 = getChildAt(i17);
                            if (childAt4 instanceof hc2) {
                                hc2 hc2Var4 = (hc2) childAt4;
                                if (hc2Var4.getCurrentMessagesGroup() == u77Var2) {
                                    int left = hc2Var4.getLeft();
                                    int top = hc2Var4.getTop();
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
                hc2 hc2Var5 = (hc2) arrayList3.get(i18);
                canvas.save();
                canvas.translate(hc2Var5.a2(false) + hc2Var5.getLeft(), hc2Var5.getY());
                hc2Var5.D1(hc2Var5.a() ? hc2Var5.getAlpha() : 1.0f, canvas, true);
                canvas.restore();
            }
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.j3;
        int size2 = arrayList4.size();
        if (size2 > 0) {
            for (int i19 = 0; i19 < size2; i19++) {
                hc2 hc2Var6 = (hc2) arrayList4.get(i19);
                float a22 = hc2Var6.a2(false) + hc2Var6.getLeft();
                float y2 = hc2Var6.getY();
                float alpha = hc2Var6.a() ? hc2Var6.getAlpha() : 1.0f;
                canvas.save();
                canvas.translate(a22, y2);
                hc2Var6.setInvalidatesParent(true);
                hc2Var6.j1(canvas, alpha);
                hc2Var6.setInvalidatesParent(false);
                canvas.restore();
            }
            arrayList4.clear();
        }
        ArrayList arrayList5 = this.k3;
        int size3 = arrayList5.size();
        if (size3 > 0) {
            for (int i20 = 0; i20 < size3; i20++) {
                hc2 hc2Var7 = (hc2) arrayList5.get(i20);
                boolean z4 = hc2Var7.getCurrentPosition() != null && (hc2Var7.getCurrentPosition().l & 1) == 0;
                float alpha2 = hc2Var7.a() ? hc2Var7.getAlpha() : 1.0f;
                float a23 = hc2Var7.a2(false) + hc2Var7.getLeft();
                float y3 = hc2Var7.getY();
                canvas.save();
                u77 currentMessagesGroup3 = hc2Var7.getCurrentMessagesGroup();
                if (currentMessagesGroup3 != null) {
                    t77 t77Var3 = currentMessagesGroup3.m;
                    if (t77Var3.j) {
                        float a24 = hc2Var7.a2(true);
                        float f12 = t77Var3.a + a24 + t77Var3.e;
                        float f13 = t77Var3.b + t77Var3.f;
                        float f14 = t77Var3.c + a24 + t77Var3.g;
                        float f15 = t77Var3.d + t77Var3.h;
                        if (!t77Var3.j) {
                            f13 += hc2Var7.getTranslationY();
                            f15 += hc2Var7.getTranslationY();
                        }
                        canvas.clipRect(f12 + pm.M(8.0f), f13 + pm.M(8.0f), f14 - pm.M(8.0f), f15 - pm.M(8.0f));
                    }
                }
                if (hc2Var7.getTransitionParams().w0) {
                    canvas.translate(a23, y3);
                    hc2Var7.setInvalidatesParent(true);
                    hc2Var7.R0(alpha2, canvas, z4);
                    hc2Var7.setInvalidatesParent(false);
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
                hc2 hc2Var8 = (hc2) arrayList6.get(i21);
                if (hc2Var8.getCurrentPosition() == null || (hc2Var8.getCurrentPosition().l & 1) != 0) {
                    float alpha3 = hc2Var8.a() ? hc2Var8.getAlpha() : 1.0f;
                    float a25 = hc2Var8.a2(false) + hc2Var8.getLeft();
                    float y4 = hc2Var8.getY();
                    canvas.save();
                    u77 currentMessagesGroup4 = hc2Var8.getCurrentMessagesGroup();
                    if (currentMessagesGroup4 != null) {
                        t77 t77Var4 = currentMessagesGroup4.m;
                        if (t77Var4.j) {
                            float a26 = hc2Var8.a2(true);
                            float f16 = t77Var4.a + a26 + t77Var4.e;
                            float f17 = t77Var4.b + t77Var4.f;
                            float f18 = t77Var4.c + a26 + t77Var4.g;
                            float f19 = t77Var4.d + t77Var4.h;
                            if (!t77Var4.j) {
                                f17 += hc2Var8.getTranslationY();
                                f19 += hc2Var8.getTranslationY();
                            }
                            canvas.clipRect(f16 + pm.M(f3), f17 + pm.M(f3), f18 - pm.M(f3), f19 - pm.M(f3));
                        }
                    }
                    if (hc2Var8.getTransitionParams().w0) {
                        canvas.translate(a25, y4);
                        hc2Var8.setInvalidatesParent(true);
                        hc2Var8.s1(canvas, alpha3, null);
                        hc2Var8.W0(canvas, alpha3);
                        hc2Var8.setInvalidatesParent(false);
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
    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        wl1 wl1Var;
        float f;
        ImageReceiver avatarImage;
        float f2;
        boolean z;
        int i;
        int b;
        int b2;
        int i2;
        y28 y28Var = this.n3;
        u77 u77Var = y28Var.y0;
        hc2 hc2Var = null;
        if (view instanceof hc2) {
            hc2Var = (hc2) view;
            wl1Var = null;
        } else {
            wl1Var = view instanceof wl1 ? (wl1) view : null;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (hc2Var != null && hc2Var.v2()) {
            canvas.save();
            canvas.translate(hc2Var.getX(), hc2Var.getY() + hc2Var.getPaddingTop());
            hc2Var.k1(canvas);
            canvas.restore();
        } else if (wl1Var != null) {
            canvas.save();
            canvas.translate(wl1Var.getX(), wl1Var.getY());
            wl1Var.F(canvas);
            canvas.restore();
        }
        float f3 = 0.0f;
        if (view.getTranslationY() != 0.0f) {
            canvas.save();
            canvas.translate(0.0f, view.getTranslationY());
        }
        if (hc2Var != null) {
            hc2Var.T0(canvas);
        }
        if (view.getTranslationY() != 0.0f) {
            canvas.restore();
        }
        if (view.getTranslationY() != 0.0f) {
            canvas.save();
            canvas.translate(0.0f, view.getTranslationY());
        }
        if (hc2Var != null) {
            hc2Var.getMessageObject();
            r77 currentPosition = hc2Var.getCurrentPosition();
            if (currentPosition != null) {
                if (!currentPosition.h) {
                    if (currentPosition.a == 0) {
                    }
                    if (currentPosition == null || hc2Var.getTransitionParams().D0 || hc2Var.getTransitionParams().x0) {
                        if (currentPosition != null || (currentPosition.l & hc2Var.y()) != 0) {
                            this.k3.add(hc2Var);
                        }
                        if (currentPosition != null) {
                            int i3 = currentPosition.l;
                            if ((i3 & 8) != 0) {
                            }
                        }
                        this.l3.add(hc2Var);
                    }
                    avatarImage = hc2Var.getAvatarImage();
                    if (avatarImage != null) {
                        boolean z2 = this.Z1 || (u77Var != null && u77Var.m.j);
                        int top = z2 ? view.getTop() : (int) view.getY();
                        if (!hc2Var.k() || (b2 = y28Var.w0.W(view).b()) < 0) {
                            f2 = 0.0f;
                            z = true;
                        } else {
                            if (u77Var == null || currentPosition == null) {
                                f2 = 0.0f;
                                z = true;
                                i2 = b2 - 1;
                            } else {
                                int indexOf = u77Var.e.indexOf(currentPosition);
                                int size = u77Var.e.size();
                                z = true;
                                if ((currentPosition.l & 8) == 0) {
                                    i2 = b2 - 1;
                                    int i4 = indexOf + 1;
                                    while (i4 < size) {
                                        f2 = f3;
                                        if (((r77) u77Var.e.get(i4)).c > currentPosition.d) {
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
                                avatarImage.t0(false, false);
                                return drawChild;
                            }
                        }
                        float checkBoxTranslation = hc2Var.getCheckBoxTranslation() + hc2Var.getSlidingOffsetX();
                        int top2 = (int) ((z2 ? view.getTop() : view.getY()) + hc2Var.getLayoutHeight() + hc2Var.getTransitionParams().j0);
                        int measuredHeight = getMeasuredHeight() - getPaddingBottom();
                        boolean z3 = ((hc2Var.q1 || hc2Var.r1) && checkBoxTranslation == f2) ? z : false;
                        if (hc2Var.Z2() || hc2Var.getTransitionParams().n2) {
                            if (hc2Var.getTransitionParams().n2) {
                                float f4 = hc2Var.getTransitionParams().N1;
                                if (!hc2Var.Z2()) {
                                    f4 = 1.0f - f4;
                                }
                                top2 = (int) of4.A(1.0f, f4, Math.min(top2, measuredHeight), top2 * f4);
                            }
                        } else if (top2 > measuredHeight) {
                            top2 = measuredHeight;
                        }
                        if (!z2 && view.getTranslationY() != f2) {
                            canvas.restore();
                        }
                        if (hc2Var.e() && (b = W(view).b()) >= 0) {
                            int i5 = 0;
                            while (i5 < 20) {
                                i5++;
                                if (u77Var != null && currentPosition != null) {
                                    int indexOf2 = u77Var.e.indexOf(currentPosition);
                                    if (indexOf2 < 0) {
                                        break;
                                    }
                                    u77Var.e.size();
                                    if ((currentPosition.l & 4) == 0) {
                                        b++;
                                        int i6 = indexOf2 - 1;
                                        while (i6 >= 0) {
                                            i = top2;
                                            if (((r77) u77Var.e.get(i6)).d < currentPosition.c) {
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
                                rc9 N = N(b);
                                if (N == null) {
                                    break;
                                }
                                View view2 = N.a;
                                top = view2.getTop();
                                if (!(view2 instanceof hc2)) {
                                    break;
                                }
                                hc2Var = (hc2) view2;
                                float checkBoxTranslation2 = hc2Var.getCheckBoxTranslation() + hc2Var.getSlidingOffsetX();
                                if (z3 && checkBoxTranslation2 > f2) {
                                    checkBoxTranslation = checkBoxTranslation2;
                                }
                                if (!hc2Var.e()) {
                                    break;
                                }
                                top2 = i;
                            }
                        }
                        i = top2;
                        int M = i - pm.M(42.0f) < top ? pm.M(42.0f) + top : i;
                        if (!hc2Var.k()) {
                            int bottom = z2 ? hc2Var.getBottom() : (int) (hc2Var.getY() + hc2Var.getMeasuredHeight() + hc2Var.getTransitionParams().j0);
                            if (M > bottom) {
                                M = bottom;
                            }
                        }
                        canvas.save();
                        if (checkBoxTranslation != f2) {
                            canvas.translate(checkBoxTranslation, f2);
                        }
                        if (hc2Var.getCurrentMessagesGroup() != null && hc2Var.getCurrentMessagesGroup().m.j) {
                            M = (int) (M - hc2Var.getTranslationY());
                        }
                        avatarImage.P0 = M - pm.M(40.0f);
                        if (hc2Var.a()) {
                            avatarImage.setAlpha(hc2Var.getAlpha());
                            canvas.scale(hc2Var.getScaleX(), hc2Var.getScaleY(), hc2Var.getPivotX() + hc2Var.getX(), hc2Var.getY() + (hc2Var.getHeight() >> 1));
                        } else {
                            avatarImage.setAlpha(1.0f);
                        }
                        avatarImage.t0(z, false);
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
                this.i3.add(hc2Var);
            }
            if ((currentPosition == null || (currentPosition.a == 0 && currentPosition.c == 0)) && hc2Var.u2()) {
                this.j3.add(hc2Var);
            }
            if (currentPosition == null) {
            }
            if (currentPosition != null) {
            }
            this.k3.add(hc2Var);
            if (currentPosition != null) {
            }
            this.l3.add(hc2Var);
            avatarImage = hc2Var.getAvatarImage();
            if (avatarImage != null) {
            }
        }
        f = 0.0f;
        if (view.getTranslationY() != f) {
        }
        return drawChild;
    }
}
