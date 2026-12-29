// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hb7 extends ch9 {
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final ArrayList l3;
    public final ArrayList m3;
    public final /* synthetic */ i78 n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hb7(i78 i78Var, Context context, lb7 lb7Var) {
        super(context, lb7Var);
        this.n3 = i78Var;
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
    @Override // ch9, android.view.ViewGroup, android.view.View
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
        xb7 currentMessagesGroup;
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
        xb7 xb7Var = null;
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
                if (childAt instanceof pd2) {
                    pd2 pd2Var = (pd2) childAt;
                    xb7 currentMessagesGroup2 = pd2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 == null || currentMessagesGroup2 != xb7Var) {
                        ub7 currentPosition = pd2Var.getCurrentPosition();
                        wa7 backgroundDrawable = pd2Var.getBackgroundDrawable();
                        if ((backgroundDrawable.f || pd2Var.N2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                            int y = (int) pd2Var.getY();
                            canvas.save();
                            if (currentPosition == null) {
                                i10 = pd2Var.getMeasuredHeight();
                            } else {
                                int measuredHeight = pd2Var.getMeasuredHeight() + y;
                                long j = 0;
                                float f4 = 0.0f;
                                for (int i12 = 0; i12 < childCount; i12++) {
                                    View childAt2 = getChildAt(i12);
                                    if (childAt2 instanceof pd2) {
                                        pd2 pd2Var2 = (pd2) childAt2;
                                        if (pd2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                            wa7 backgroundDrawable2 = pd2Var2.getBackgroundDrawable();
                                            int min = Math.min(y, (int) pd2Var2.getY());
                                            int max = Math.max(measuredHeight, pd2Var2.getMeasuredHeight() + ((int) pd2Var2.getY()));
                                            long j2 = backgroundDrawable2.l;
                                            if (j2 > j) {
                                                float x = pd2Var2.getX() + backgroundDrawable2.h;
                                                f4 = pd2Var2.getY() + backgroundDrawable2.i;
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
                            backgroundDrawable.a.setColor(yle.u0(yle.sd, this.r2));
                            backgroundDrawable.setBounds(0, y, getMeasuredWidth(), i13);
                            backgroundDrawable.draw(canvas);
                            canvas.restore();
                        }
                        xb7Var = currentMessagesGroup2;
                    }
                } else if (childAt instanceof pm1) {
                    pm1 pm1Var = (pm1) childAt;
                    if (pm1Var.W()) {
                        canvas.save();
                        canvas.translate(pm1Var.getX(), pm1Var.getY() + pm1Var.getPaddingTop());
                        canvas.scale(pm1Var.getScaleX(), pm1Var.getScaleY(), pm1Var.getMeasuredWidth() / 2.0f, pm1Var.getMeasuredHeight() / 2.0f);
                        pm1Var.D(canvas, true);
                        pm1Var.L(canvas, true);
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
                    if (childAt3 instanceof pd2) {
                        pd2 pd2Var3 = (pd2) childAt3;
                        if (childAt3.getY() <= getHeight() && childAt3.getY() + childAt3.getHeight() >= f && pd2Var3.getVisibility() != i && pd2Var3.getVisibility() != 8 && (currentMessagesGroup = pd2Var3.getCurrentMessagesGroup()) != null) {
                            wb7 wb7Var = currentMessagesGroup.m;
                            if ((i14 != 0 || currentMessagesGroup.d.size() != z) && ((i14 != z || wb7Var.i) && ((i14 != 0 || !pd2Var3.getMessageObject().Z) && (i14 != z || pd2Var3.getMessageObject().Z)))) {
                                boolean z2 = pd2Var3.lb;
                                if (i14 == i2) {
                                    if (!z2) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                        wb7Var.a = 0;
                                        wb7Var.b = 0;
                                        wb7Var.c = 0;
                                        wb7Var.d = 0;
                                        wb7Var.l = false;
                                        wb7Var.k = false;
                                        wb7Var.m = pd2Var3;
                                        arrayList2.add(currentMessagesGroup);
                                    }
                                    wb7Var.k = pd2Var3.Y2();
                                    wb7Var.l = pd2Var3.X2();
                                    backgroundDrawableLeft = pd2Var3.getBackgroundDrawableLeft() + pd2Var3.getLeft();
                                    backgroundDrawableRight = pd2Var3.getBackgroundDrawableRight() + pd2Var3.getLeft();
                                    int backgroundDrawableTop = pd2Var3.getBackgroundDrawableTop() + pd2Var3.getPaddingTop() + pd2Var3.getTop();
                                    int backgroundDrawableBottom = pd2Var3.getBackgroundDrawableBottom() + pd2Var3.getPaddingTop() + pd2Var3.getTop();
                                    if ((pd2Var3.getCurrentPosition().l & i) == 0) {
                                        backgroundDrawableTop -= nm.M(10.0f);
                                    }
                                    i4 = backgroundDrawableTop;
                                    if ((pd2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = nm.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    i5 = backgroundDrawableBottom;
                                    if (pd2Var3.lb) {
                                        wb7Var.m = pd2Var3;
                                    }
                                    i6 = wb7Var.b;
                                    if (i6 != 0 || i4 < i6) {
                                        wb7Var.b = i4;
                                    }
                                    i7 = wb7Var.d;
                                    if (i7 != 0 || i5 > i7) {
                                        wb7Var.d = i5;
                                    }
                                    i8 = wb7Var.a;
                                    if (i8 != 0 || backgroundDrawableLeft < i8) {
                                        wb7Var.a = backgroundDrawableLeft;
                                    }
                                    i9 = wb7Var.c;
                                    if (i9 != 0 || backgroundDrawableRight > i9) {
                                        wb7Var.c = backgroundDrawableRight;
                                    }
                                } else {
                                    if (z2) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                    }
                                    wb7Var.k = pd2Var3.Y2();
                                    wb7Var.l = pd2Var3.X2();
                                    backgroundDrawableLeft = pd2Var3.getBackgroundDrawableLeft() + pd2Var3.getLeft();
                                    backgroundDrawableRight = pd2Var3.getBackgroundDrawableRight() + pd2Var3.getLeft();
                                    int backgroundDrawableTop2 = pd2Var3.getBackgroundDrawableTop() + pd2Var3.getPaddingTop() + pd2Var3.getTop();
                                    int backgroundDrawableBottom2 = pd2Var3.getBackgroundDrawableBottom() + pd2Var3.getPaddingTop() + pd2Var3.getTop();
                                    if ((pd2Var3.getCurrentPosition().l & i) == 0) {
                                    }
                                    i4 = backgroundDrawableTop2;
                                    if ((pd2Var3.getCurrentPosition().l & 8) == 0) {
                                    }
                                    i5 = backgroundDrawableBottom2;
                                    if (pd2Var3.lb) {
                                    }
                                    i6 = wb7Var.b;
                                    if (i6 != 0) {
                                    }
                                    wb7Var.b = i4;
                                    i7 = wb7Var.d;
                                    if (i7 != 0) {
                                    }
                                    wb7Var.d = i5;
                                    i8 = wb7Var.a;
                                    if (i8 != 0) {
                                    }
                                    wb7Var.a = backgroundDrawableLeft;
                                    i9 = wb7Var.c;
                                    if (i9 != 0) {
                                    }
                                    wb7Var.c = backgroundDrawableRight;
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
                    xb7 xb7Var2 = (xb7) arrayList2.get(i16);
                    wb7 wb7Var2 = xb7Var2.m;
                    float a2 = wb7Var2.m.a2(z);
                    float f5 = wb7Var2.a + a2 + wb7Var2.e;
                    float f6 = wb7Var2.b + wb7Var2.f;
                    float f7 = wb7Var2.g + wb7Var2.c + a2;
                    float f8 = wb7Var2.d + wb7Var2.h;
                    if (!wb7Var2.j) {
                        f6 += wb7Var2.m.getTranslationY();
                        f8 += wb7Var2.m.getTranslationY();
                    }
                    boolean z3 = (wb7Var2.m.getScaleX() == 1.0f && wb7Var2.m.getScaleY() == 1.0f) ? false : z;
                    if (z3) {
                        canvas.save();
                        arrayList = arrayList2;
                        canvas.scale(wb7Var2.m.getScaleX(), wb7Var2.m.getScaleY(), oq1.x(f7, f5, f2, f5), oq1.x(f8, f6, f2, f6));
                    } else {
                        arrayList = arrayList2;
                    }
                    float f9 = f2;
                    float f10 = f6;
                    float f11 = f8;
                    wb7Var2.m.L0(canvas, (int) f5, (int) f6, (int) f7, (int) f8, wb7Var2.k, wb7Var2.l, false, 0);
                    wb7Var2.m = null;
                    wb7Var2.o = xb7Var2.c;
                    if (z3) {
                        canvas.restore();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt4 = getChildAt(i17);
                            if (childAt4 instanceof pd2) {
                                pd2 pd2Var4 = (pd2) childAt4;
                                if (pd2Var4.getCurrentMessagesGroup() == xb7Var2) {
                                    int left = pd2Var4.getLeft();
                                    int top = pd2Var4.getTop();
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
                pd2 pd2Var5 = (pd2) arrayList3.get(i18);
                canvas.save();
                canvas.translate(pd2Var5.a2(false) + pd2Var5.getLeft(), pd2Var5.getY());
                pd2Var5.D1(pd2Var5.a() ? pd2Var5.getAlpha() : 1.0f, canvas, true);
                canvas.restore();
            }
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.j3;
        int size2 = arrayList4.size();
        if (size2 > 0) {
            for (int i19 = 0; i19 < size2; i19++) {
                pd2 pd2Var6 = (pd2) arrayList4.get(i19);
                float a22 = pd2Var6.a2(false) + pd2Var6.getLeft();
                float y2 = pd2Var6.getY();
                float alpha = pd2Var6.a() ? pd2Var6.getAlpha() : 1.0f;
                canvas.save();
                canvas.translate(a22, y2);
                pd2Var6.setInvalidatesParent(true);
                pd2Var6.j1(canvas, alpha);
                pd2Var6.setInvalidatesParent(false);
                canvas.restore();
            }
            arrayList4.clear();
        }
        ArrayList arrayList5 = this.k3;
        int size3 = arrayList5.size();
        if (size3 > 0) {
            for (int i20 = 0; i20 < size3; i20++) {
                pd2 pd2Var7 = (pd2) arrayList5.get(i20);
                boolean z4 = pd2Var7.getCurrentPosition() != null && (pd2Var7.getCurrentPosition().l & 1) == 0;
                float alpha2 = pd2Var7.a() ? pd2Var7.getAlpha() : 1.0f;
                float a23 = pd2Var7.a2(false) + pd2Var7.getLeft();
                float y3 = pd2Var7.getY();
                canvas.save();
                xb7 currentMessagesGroup3 = pd2Var7.getCurrentMessagesGroup();
                if (currentMessagesGroup3 != null) {
                    wb7 wb7Var3 = currentMessagesGroup3.m;
                    if (wb7Var3.j) {
                        float a24 = pd2Var7.a2(true);
                        float f12 = wb7Var3.a + a24 + wb7Var3.e;
                        float f13 = wb7Var3.b + wb7Var3.f;
                        float f14 = wb7Var3.c + a24 + wb7Var3.g;
                        float f15 = wb7Var3.d + wb7Var3.h;
                        if (!wb7Var3.j) {
                            f13 += pd2Var7.getTranslationY();
                            f15 += pd2Var7.getTranslationY();
                        }
                        canvas.clipRect(f12 + nm.M(8.0f), f13 + nm.M(8.0f), f14 - nm.M(8.0f), f15 - nm.M(8.0f));
                    }
                }
                if (pd2Var7.getTransitionParams().w0) {
                    canvas.translate(a23, y3);
                    pd2Var7.setInvalidatesParent(true);
                    pd2Var7.R0(alpha2, canvas, z4);
                    pd2Var7.setInvalidatesParent(false);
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
                pd2 pd2Var8 = (pd2) arrayList6.get(i21);
                if (pd2Var8.getCurrentPosition() == null || (pd2Var8.getCurrentPosition().l & 1) != 0) {
                    float alpha3 = pd2Var8.a() ? pd2Var8.getAlpha() : 1.0f;
                    float a25 = pd2Var8.a2(false) + pd2Var8.getLeft();
                    float y4 = pd2Var8.getY();
                    canvas.save();
                    xb7 currentMessagesGroup4 = pd2Var8.getCurrentMessagesGroup();
                    if (currentMessagesGroup4 != null) {
                        wb7 wb7Var4 = currentMessagesGroup4.m;
                        if (wb7Var4.j) {
                            float a26 = pd2Var8.a2(true);
                            float f16 = wb7Var4.a + a26 + wb7Var4.e;
                            float f17 = wb7Var4.b + wb7Var4.f;
                            float f18 = wb7Var4.c + a26 + wb7Var4.g;
                            float f19 = wb7Var4.d + wb7Var4.h;
                            if (!wb7Var4.j) {
                                f17 += pd2Var8.getTranslationY();
                                f19 += pd2Var8.getTranslationY();
                            }
                            canvas.clipRect(f16 + nm.M(f3), f17 + nm.M(f3), f18 - nm.M(f3), f19 - nm.M(f3));
                        }
                    }
                    if (pd2Var8.getTransitionParams().w0) {
                        canvas.translate(a25, y4);
                        pd2Var8.setInvalidatesParent(true);
                        pd2Var8.s1(canvas, alpha3, null);
                        pd2Var8.W0(canvas, alpha3);
                        pd2Var8.setInvalidatesParent(false);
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
    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        pm1 pm1Var;
        float f;
        ImageReceiver avatarImage;
        float f2;
        boolean z;
        int i;
        int b;
        int b2;
        int i2;
        i78 i78Var = this.n3;
        xb7 xb7Var = i78Var.y0;
        pd2 pd2Var = null;
        if (view instanceof pd2) {
            pd2Var = (pd2) view;
            pm1Var = null;
        } else {
            pm1Var = view instanceof pm1 ? (pm1) view : null;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (pd2Var != null && pd2Var.v2()) {
            canvas.save();
            canvas.translate(pd2Var.getX(), pd2Var.getY() + pd2Var.getPaddingTop());
            pd2Var.k1(canvas);
            canvas.restore();
        } else if (pm1Var != null) {
            canvas.save();
            canvas.translate(pm1Var.getX(), pm1Var.getY());
            pm1Var.K(canvas);
            canvas.restore();
        }
        float f3 = 0.0f;
        if (view.getTranslationY() != 0.0f) {
            canvas.save();
            canvas.translate(0.0f, view.getTranslationY());
        }
        if (pd2Var != null) {
            pd2Var.T0(canvas);
        }
        if (view.getTranslationY() != 0.0f) {
            canvas.restore();
        }
        if (view.getTranslationY() != 0.0f) {
            canvas.save();
            canvas.translate(0.0f, view.getTranslationY());
        }
        if (pd2Var != null) {
            pd2Var.getMessageObject();
            ub7 currentPosition = pd2Var.getCurrentPosition();
            if (currentPosition != null) {
                if (!currentPosition.h) {
                    if (currentPosition.a == 0) {
                    }
                    if (currentPosition == null || pd2Var.getTransitionParams().D0 || pd2Var.getTransitionParams().x0) {
                        if (currentPosition != null || (currentPosition.l & pd2Var.z()) != 0) {
                            this.k3.add(pd2Var);
                        }
                        if (currentPosition != null) {
                            int i3 = currentPosition.l;
                            if ((i3 & 8) != 0) {
                            }
                        }
                        this.l3.add(pd2Var);
                    }
                    avatarImage = pd2Var.getAvatarImage();
                    if (avatarImage != null) {
                        boolean z2 = this.Z1 || (xb7Var != null && xb7Var.m.j);
                        int top = z2 ? view.getTop() : (int) view.getY();
                        if (!pd2Var.l() || (b2 = i78Var.w0.W(view).b()) < 0) {
                            f2 = 0.0f;
                            z = true;
                        } else {
                            if (xb7Var == null || currentPosition == null) {
                                f2 = 0.0f;
                                z = true;
                                i2 = b2 - 1;
                            } else {
                                int indexOf = xb7Var.e.indexOf(currentPosition);
                                int size = xb7Var.e.size();
                                z = true;
                                if ((currentPosition.l & 8) == 0) {
                                    i2 = b2 - 1;
                                    int i4 = indexOf + 1;
                                    while (i4 < size) {
                                        f2 = f3;
                                        if (((ub7) xb7Var.e.get(i4)).c > currentPosition.d) {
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
                        float checkBoxTranslation = pd2Var.getCheckBoxTranslation() + pd2Var.getSlidingOffsetX();
                        int top2 = (int) ((z2 ? view.getTop() : view.getY()) + pd2Var.getLayoutHeight() + pd2Var.getTransitionParams().j0);
                        int measuredHeight = getMeasuredHeight() - getPaddingBottom();
                        boolean z3 = ((pd2Var.q1 || pd2Var.r1) && checkBoxTranslation == f2) ? z : false;
                        if (pd2Var.Z2() || pd2Var.getTransitionParams().n2) {
                            if (pd2Var.getTransitionParams().n2) {
                                float f4 = pd2Var.getTransitionParams().N1;
                                if (!pd2Var.Z2()) {
                                    f4 = 1.0f - f4;
                                }
                                top2 = (int) sh4.z(1.0f, f4, Math.min(top2, measuredHeight), top2 * f4);
                            }
                        } else if (top2 > measuredHeight) {
                            top2 = measuredHeight;
                        }
                        if (!z2 && view.getTranslationY() != f2) {
                            canvas.restore();
                        }
                        if (pd2Var.f() && (b = W(view).b()) >= 0) {
                            int i5 = 0;
                            while (i5 < 20) {
                                i5++;
                                if (xb7Var != null && currentPosition != null) {
                                    int indexOf2 = xb7Var.e.indexOf(currentPosition);
                                    if (indexOf2 < 0) {
                                        break;
                                    }
                                    xb7Var.e.size();
                                    if ((currentPosition.l & 4) == 0) {
                                        b++;
                                        int i6 = indexOf2 - 1;
                                        while (i6 >= 0) {
                                            i = top2;
                                            if (((ub7) xb7Var.e.get(i6)).d < currentPosition.c) {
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
                                ci9 N = N(b);
                                if (N == null) {
                                    break;
                                }
                                View view2 = N.a;
                                top = view2.getTop();
                                if (!(view2 instanceof pd2)) {
                                    break;
                                }
                                pd2Var = (pd2) view2;
                                float checkBoxTranslation2 = pd2Var.getCheckBoxTranslation() + pd2Var.getSlidingOffsetX();
                                if (z3 && checkBoxTranslation2 > f2) {
                                    checkBoxTranslation = checkBoxTranslation2;
                                }
                                if (!pd2Var.f()) {
                                    break;
                                }
                                top2 = i;
                            }
                        }
                        i = top2;
                        int M = i - nm.M(42.0f) < top ? nm.M(42.0f) + top : i;
                        if (!pd2Var.l()) {
                            int bottom = z2 ? pd2Var.getBottom() : (int) (pd2Var.getY() + pd2Var.getMeasuredHeight() + pd2Var.getTransitionParams().j0);
                            if (M > bottom) {
                                M = bottom;
                            }
                        }
                        canvas.save();
                        if (checkBoxTranslation != f2) {
                            canvas.translate(checkBoxTranslation, f2);
                        }
                        if (pd2Var.getCurrentMessagesGroup() != null && pd2Var.getCurrentMessagesGroup().m.j) {
                            M = (int) (M - pd2Var.getTranslationY());
                        }
                        avatarImage.P0 = M - nm.M(40.0f);
                        if (pd2Var.a()) {
                            avatarImage.setAlpha(pd2Var.getAlpha());
                            canvas.scale(pd2Var.getScaleX(), pd2Var.getScaleY(), pd2Var.getPivotX() + pd2Var.getX(), pd2Var.getY() + (pd2Var.getHeight() >> 1));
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
                this.i3.add(pd2Var);
            }
            if ((currentPosition == null || (currentPosition.a == 0 && currentPosition.c == 0)) && pd2Var.u2()) {
                this.j3.add(pd2Var);
            }
            if (currentPosition == null) {
            }
            if (currentPosition != null) {
            }
            this.k3.add(pd2Var);
            if (currentPosition != null) {
            }
            this.l3.add(pd2Var);
            avatarImage = pd2Var.getAvatarImage();
            if (avatarImage != null) {
            }
        }
        f = 0.0f;
        if (view.getTranslationY() != f) {
        }
        return drawChild;
    }
}
