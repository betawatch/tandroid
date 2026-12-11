// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class f97 extends ye9 {
    public final ArrayList g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final /* synthetic */ c48 l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f97(c48 c48Var, Context context, k97 k97Var) {
        super(context, k97Var);
        this.l3 = c48Var;
        this.g3 = new ArrayList();
        this.h3 = new ArrayList();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.k3 = new ArrayList(10);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ac  */
    @Override // ye9, android.view.ViewGroup, android.view.View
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
        x97 currentMessagesGroup;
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
        this.F1.setEmpty();
        int childCount = getChildCount();
        int i11 = 0;
        x97 x97Var = null;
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
                if (childAt instanceof td2) {
                    td2 td2Var = (td2) childAt;
                    x97 currentMessagesGroup2 = td2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 == null || currentMessagesGroup2 != x97Var) {
                        u97 currentPosition = td2Var.getCurrentPosition();
                        t87 backgroundDrawable = td2Var.getBackgroundDrawable();
                        if ((backgroundDrawable.f || td2Var.C2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                            int y = (int) td2Var.getY();
                            canvas.save();
                            if (currentPosition == null) {
                                i10 = td2Var.getMeasuredHeight();
                            } else {
                                int measuredHeight = td2Var.getMeasuredHeight() + y;
                                long j = 0;
                                float f4 = 0.0f;
                                for (int i12 = 0; i12 < childCount; i12++) {
                                    View childAt2 = getChildAt(i12);
                                    if (childAt2 instanceof td2) {
                                        td2 td2Var2 = (td2) childAt2;
                                        if (td2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                            t87 backgroundDrawable2 = td2Var2.getBackgroundDrawable();
                                            int min = Math.min(y, (int) td2Var2.getY());
                                            int max = Math.max(measuredHeight, td2Var2.getMeasuredHeight() + ((int) td2Var2.getY()));
                                            long j2 = backgroundDrawable2.l;
                                            if (j2 > j) {
                                                float x = td2Var2.getX() + backgroundDrawable2.h;
                                                f4 = td2Var2.getY() + backgroundDrawable2.i;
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
                            backgroundDrawable.a.setColor(jwb.w0(jwb.yd, this.o2));
                            backgroundDrawable.setBounds(0, y, getMeasuredWidth(), i13);
                            backgroundDrawable.draw(canvas);
                            canvas.restore();
                        }
                        x97Var = currentMessagesGroup2;
                    }
                } else if (childAt instanceof mm1) {
                    mm1 mm1Var = (mm1) childAt;
                    if (mm1Var.Q()) {
                        canvas.save();
                        canvas.translate(mm1Var.getX(), mm1Var.getY() + mm1Var.getPaddingTop());
                        canvas.scale(mm1Var.getScaleX(), mm1Var.getScaleY(), mm1Var.getMeasuredWidth() / 2.0f, mm1Var.getMeasuredHeight() / 2.0f);
                        mm1Var.E(canvas, true);
                        mm1Var.H(canvas, true);
                        canvas.restore();
                    }
                }
            }
            i11++;
        }
        int i14 = 0;
        while (i14 < 3) {
            ArrayList arrayList2 = this.k3;
            arrayList2.clear();
            if (i14 != i2 || this.W1) {
                int i15 = 0;
                while (i15 < childCount) {
                    View childAt3 = getChildAt(i15);
                    if (childAt3 instanceof td2) {
                        td2 td2Var3 = (td2) childAt3;
                        if (childAt3.getY() <= getHeight() && childAt3.getY() + childAt3.getHeight() >= f && td2Var3.getVisibility() != i && td2Var3.getVisibility() != 8 && (currentMessagesGroup = td2Var3.getCurrentMessagesGroup()) != null) {
                            w97 w97Var = currentMessagesGroup.m;
                            if ((i14 != 0 || currentMessagesGroup.d.size() != z) && ((i14 != z || w97Var.i) && ((i14 != 0 || !td2Var3.getMessageObject().Z) && (i14 != z || td2Var3.getMessageObject().Z)))) {
                                boolean z2 = td2Var3.Oa;
                                if (i14 == i2) {
                                    if (!z2) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                        w97Var.a = 0;
                                        w97Var.b = 0;
                                        w97Var.c = 0;
                                        w97Var.d = 0;
                                        w97Var.l = false;
                                        w97Var.k = false;
                                        w97Var.m = td2Var3;
                                        arrayList2.add(currentMessagesGroup);
                                    }
                                    w97Var.k = td2Var3.N2();
                                    w97Var.l = td2Var3.M2();
                                    backgroundDrawableLeft = td2Var3.getBackgroundDrawableLeft() + td2Var3.getLeft();
                                    backgroundDrawableRight = td2Var3.getBackgroundDrawableRight() + td2Var3.getLeft();
                                    int backgroundDrawableTop = td2Var3.getBackgroundDrawableTop() + td2Var3.getPaddingTop() + td2Var3.getTop();
                                    int backgroundDrawableBottom = td2Var3.getBackgroundDrawableBottom() + td2Var3.getPaddingTop() + td2Var3.getTop();
                                    if ((td2Var3.getCurrentPosition().l & i) == 0) {
                                        backgroundDrawableTop -= am.M(10.0f);
                                    }
                                    i4 = backgroundDrawableTop;
                                    if ((td2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = am.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    i5 = backgroundDrawableBottom;
                                    if (td2Var3.Oa) {
                                        w97Var.m = td2Var3;
                                    }
                                    i6 = w97Var.b;
                                    if (i6 != 0 || i4 < i6) {
                                        w97Var.b = i4;
                                    }
                                    i7 = w97Var.d;
                                    if (i7 != 0 || i5 > i7) {
                                        w97Var.d = i5;
                                    }
                                    i8 = w97Var.a;
                                    if (i8 != 0 || backgroundDrawableLeft < i8) {
                                        w97Var.a = backgroundDrawableLeft;
                                    }
                                    i9 = w97Var.c;
                                    if (i9 != 0 || backgroundDrawableRight > i9) {
                                        w97Var.c = backgroundDrawableRight;
                                    }
                                } else {
                                    if (z2) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                    }
                                    w97Var.k = td2Var3.N2();
                                    w97Var.l = td2Var3.M2();
                                    backgroundDrawableLeft = td2Var3.getBackgroundDrawableLeft() + td2Var3.getLeft();
                                    backgroundDrawableRight = td2Var3.getBackgroundDrawableRight() + td2Var3.getLeft();
                                    int backgroundDrawableTop2 = td2Var3.getBackgroundDrawableTop() + td2Var3.getPaddingTop() + td2Var3.getTop();
                                    int backgroundDrawableBottom2 = td2Var3.getBackgroundDrawableBottom() + td2Var3.getPaddingTop() + td2Var3.getTop();
                                    if ((td2Var3.getCurrentPosition().l & i) == 0) {
                                    }
                                    i4 = backgroundDrawableTop2;
                                    if ((td2Var3.getCurrentPosition().l & 8) == 0) {
                                    }
                                    i5 = backgroundDrawableBottom2;
                                    if (td2Var3.Oa) {
                                    }
                                    i6 = w97Var.b;
                                    if (i6 != 0) {
                                    }
                                    w97Var.b = i4;
                                    i7 = w97Var.d;
                                    if (i7 != 0) {
                                    }
                                    w97Var.d = i5;
                                    i8 = w97Var.a;
                                    if (i8 != 0) {
                                    }
                                    w97Var.a = backgroundDrawableLeft;
                                    i9 = w97Var.c;
                                    if (i9 != 0) {
                                    }
                                    w97Var.c = backgroundDrawableRight;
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
                    x97 x97Var2 = (x97) arrayList2.get(i16);
                    w97 w97Var2 = x97Var2.m;
                    float W1 = w97Var2.m.W1(z);
                    float f5 = w97Var2.a + W1 + w97Var2.e;
                    float f6 = w97Var2.b + w97Var2.f;
                    float f7 = w97Var2.g + w97Var2.c + W1;
                    float f8 = w97Var2.d + w97Var2.h;
                    if (!w97Var2.j) {
                        f6 += w97Var2.m.getTranslationY();
                        f8 += w97Var2.m.getTranslationY();
                    }
                    boolean z3 = (w97Var2.m.getScaleX() == 1.0f && w97Var2.m.getScaleY() == 1.0f) ? false : z;
                    if (z3) {
                        canvas.save();
                        arrayList = arrayList2;
                        canvas.scale(w97Var2.m.getScaleX(), w97Var2.m.getScaleY(), kq1.y(f7, f5, f2, f5), kq1.y(f8, f6, f2, f6));
                    } else {
                        arrayList = arrayList2;
                    }
                    float f9 = f2;
                    float f10 = f6;
                    float f11 = f8;
                    w97Var2.m.L0(canvas, (int) f5, (int) f6, (int) f7, (int) f8, w97Var2.k, w97Var2.l, false, 0);
                    w97Var2.m = null;
                    w97Var2.o = x97Var2.c;
                    if (z3) {
                        canvas.restore();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt4 = getChildAt(i17);
                            if (childAt4 instanceof td2) {
                                td2 td2Var4 = (td2) childAt4;
                                if (td2Var4.getCurrentMessagesGroup() == x97Var2) {
                                    int left = td2Var4.getLeft();
                                    int top = td2Var4.getTop();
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
        ArrayList arrayList3 = this.g3;
        int size = arrayList3.size();
        if (size > 0) {
            for (int i18 = 0; i18 < size; i18++) {
                td2 td2Var5 = (td2) arrayList3.get(i18);
                canvas.save();
                canvas.translate(td2Var5.W1(false) + td2Var5.getLeft(), td2Var5.getY());
                td2Var5.B1(td2Var5.a() ? td2Var5.getAlpha() : 1.0f, canvas, true);
                canvas.restore();
            }
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.h3;
        int size2 = arrayList4.size();
        if (size2 > 0) {
            for (int i19 = 0; i19 < size2; i19++) {
                td2 td2Var6 = (td2) arrayList4.get(i19);
                float W12 = td2Var6.W1(false) + td2Var6.getLeft();
                float y2 = td2Var6.getY();
                float alpha = td2Var6.a() ? td2Var6.getAlpha() : 1.0f;
                canvas.save();
                canvas.translate(W12, y2);
                td2Var6.setInvalidatesParent(true);
                td2Var6.i1(canvas, alpha);
                td2Var6.setInvalidatesParent(false);
                canvas.restore();
            }
            arrayList4.clear();
        }
        ArrayList arrayList5 = this.i3;
        int size3 = arrayList5.size();
        if (size3 > 0) {
            for (int i20 = 0; i20 < size3; i20++) {
                td2 td2Var7 = (td2) arrayList5.get(i20);
                boolean z4 = td2Var7.getCurrentPosition() != null && (td2Var7.getCurrentPosition().l & 1) == 0;
                float alpha2 = td2Var7.a() ? td2Var7.getAlpha() : 1.0f;
                float W13 = td2Var7.W1(false) + td2Var7.getLeft();
                float y3 = td2Var7.getY();
                canvas.save();
                x97 currentMessagesGroup3 = td2Var7.getCurrentMessagesGroup();
                if (currentMessagesGroup3 != null) {
                    w97 w97Var3 = currentMessagesGroup3.m;
                    if (w97Var3.j) {
                        float W14 = td2Var7.W1(true);
                        float f12 = w97Var3.a + W14 + w97Var3.e;
                        float f13 = w97Var3.b + w97Var3.f;
                        float f14 = w97Var3.c + W14 + w97Var3.g;
                        float f15 = w97Var3.d + w97Var3.h;
                        if (!w97Var3.j) {
                            f13 += td2Var7.getTranslationY();
                            f15 += td2Var7.getTranslationY();
                        }
                        canvas.clipRect(f12 + am.M(8.0f), f13 + am.M(8.0f), f14 - am.M(8.0f), f15 - am.M(8.0f));
                    }
                }
                if (td2Var7.getTransitionParams().w0) {
                    canvas.translate(W13, y3);
                    td2Var7.setInvalidatesParent(true);
                    td2Var7.R0(alpha2, canvas, z4);
                    td2Var7.setInvalidatesParent(false);
                    canvas.restore();
                }
            }
            f3 = 8.0f;
            arrayList5.clear();
        } else {
            f3 = 8.0f;
        }
        ArrayList arrayList6 = this.j3;
        int size4 = arrayList6.size();
        if (size4 > 0) {
            for (int i21 = 0; i21 < size4; i21++) {
                td2 td2Var8 = (td2) arrayList6.get(i21);
                if (td2Var8.getCurrentPosition() == null || (td2Var8.getCurrentPosition().l & 1) != 0) {
                    float alpha3 = td2Var8.a() ? td2Var8.getAlpha() : 1.0f;
                    float W15 = td2Var8.W1(false) + td2Var8.getLeft();
                    float y4 = td2Var8.getY();
                    canvas.save();
                    x97 currentMessagesGroup4 = td2Var8.getCurrentMessagesGroup();
                    if (currentMessagesGroup4 != null) {
                        w97 w97Var4 = currentMessagesGroup4.m;
                        if (w97Var4.j) {
                            float W16 = td2Var8.W1(true);
                            float f16 = w97Var4.a + W16 + w97Var4.e;
                            float f17 = w97Var4.b + w97Var4.f;
                            float f18 = w97Var4.c + W16 + w97Var4.g;
                            float f19 = w97Var4.d + w97Var4.h;
                            if (!w97Var4.j) {
                                f17 += td2Var8.getTranslationY();
                                f19 += td2Var8.getTranslationY();
                            }
                            canvas.clipRect(f16 + am.M(f3), f17 + am.M(f3), f18 - am.M(f3), f19 - am.M(f3));
                        }
                    }
                    if (td2Var8.getTransitionParams().w0) {
                        canvas.translate(W15, y4);
                        td2Var8.setInvalidatesParent(true);
                        td2Var8.r1(canvas, alpha3, null);
                        td2Var8.W0(canvas, alpha3);
                        td2Var8.setInvalidatesParent(false);
                        canvas.restore();
                    }
                }
            }
            arrayList6.clear();
        }
        canvas.restore();
    }

    /* JADX WARN: Code restructure failed: missing block: B:189:0x00fd, code lost:
    
        if ((r11 & 1) != 0) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x00b0, code lost:
    
        if (r7.c != 0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a3, code lost:
    
        if (r5.getTransitionParams().x0 != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x010a  */
    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        td2 td2Var;
        mm1 mm1Var;
        float f;
        ImageReceiver avatarImage;
        float f2;
        boolean z;
        int i;
        int b;
        int b2;
        int i2;
        c48 c48Var = this.l3;
        x97 x97Var = c48Var.v0;
        if (view instanceof td2) {
            td2Var = (td2) view;
        } else {
            if (view instanceof mm1) {
                mm1Var = (mm1) view;
                td2Var = null;
                boolean drawChild = super.drawChild(canvas, view, j);
                if (td2Var == null && td2Var.n2()) {
                    canvas.save();
                    canvas.translate(td2Var.getX(), td2Var.getY() + td2Var.getPaddingTop());
                    td2Var.j1(canvas);
                    canvas.restore();
                } else if (mm1Var != null) {
                    canvas.save();
                    canvas.translate(mm1Var.getX(), mm1Var.getY());
                    mm1Var.G(canvas);
                    canvas.restore();
                }
                float f3 = 0.0f;
                if (view.getTranslationY() != 0.0f) {
                    canvas.save();
                    canvas.translate(0.0f, view.getTranslationY());
                }
                if (td2Var != null) {
                    td2Var.T0(canvas);
                }
                if (view.getTranslationY() != 0.0f) {
                    canvas.restore();
                }
                if (view.getTranslationY() != 0.0f) {
                    canvas.save();
                    canvas.translate(0.0f, view.getTranslationY());
                }
                if (td2Var != null) {
                    td2Var.getMessageObject();
                    u97 currentPosition = td2Var.getCurrentPosition();
                    if (currentPosition != null) {
                        if (!currentPosition.h) {
                            if (currentPosition.a == 0) {
                            }
                            if (currentPosition == null || td2Var.getTransitionParams().D0 || td2Var.getTransitionParams().x0) {
                                if (currentPosition != null || (currentPosition.l & td2Var.B()) != 0) {
                                    this.i3.add(td2Var);
                                }
                                if (currentPosition != null) {
                                    int i3 = currentPosition.l;
                                    if ((i3 & 8) != 0) {
                                    }
                                }
                                this.j3.add(td2Var);
                            }
                            avatarImage = td2Var.getAvatarImage();
                            if (avatarImage != null) {
                                boolean z2 = this.W1 || (x97Var != null && x97Var.m.j);
                                int top = z2 ? view.getTop() : (int) view.getY();
                                if (!td2Var.l() || (b2 = c48Var.t0.U(view).b()) < 0) {
                                    f2 = 0.0f;
                                    z = true;
                                } else {
                                    if (x97Var == null || currentPosition == null) {
                                        f2 = 0.0f;
                                        z = true;
                                        i2 = b2 - 1;
                                    } else {
                                        int indexOf = x97Var.e.indexOf(currentPosition);
                                        int size = x97Var.e.size();
                                        z = true;
                                        if ((currentPosition.l & 8) == 0) {
                                            i2 = b2 - 1;
                                            int i4 = indexOf + 1;
                                            while (i4 < size) {
                                                f2 = f3;
                                                if (((u97) x97Var.e.get(i4)).c > currentPosition.d) {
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
                                    if (L(i2) != null) {
                                        if (view.getTranslationY() != f2) {
                                            canvas.restore();
                                        }
                                        avatarImage.v0(false, false);
                                        return drawChild;
                                    }
                                }
                                float checkBoxTranslation = td2Var.getCheckBoxTranslation() + td2Var.getSlidingOffsetX();
                                int top2 = (int) ((z2 ? view.getTop() : view.getY()) + td2Var.getLayoutHeight() + td2Var.getTransitionParams().j0);
                                int measuredHeight = getMeasuredHeight() - getPaddingBottom();
                                boolean z3 = ((td2Var.m1 || td2Var.n1) && checkBoxTranslation == f2) ? z : false;
                                if (td2Var.O2() || td2Var.getTransitionParams().l2) {
                                    if (td2Var.getTransitionParams().l2) {
                                        float f4 = td2Var.getTransitionParams().L1;
                                        if (!td2Var.O2()) {
                                            f4 = 1.0f - f4;
                                        }
                                        top2 = (int) ah4.A(1.0f, f4, Math.min(top2, measuredHeight), top2 * f4);
                                    }
                                } else if (top2 > measuredHeight) {
                                    top2 = measuredHeight;
                                }
                                if (!z2 && view.getTranslationY() != f2) {
                                    canvas.restore();
                                }
                                if (td2Var.i() && (b = U(view).b()) >= 0) {
                                    int i5 = 0;
                                    while (i5 < 20) {
                                        i5++;
                                        if (x97Var != null && currentPosition != null) {
                                            int indexOf2 = x97Var.e.indexOf(currentPosition);
                                            if (indexOf2 < 0) {
                                                break;
                                            }
                                            x97Var.e.size();
                                            if ((currentPosition.l & 4) == 0) {
                                                b++;
                                                int i6 = indexOf2 - 1;
                                                while (i6 >= 0) {
                                                    i = top2;
                                                    if (((u97) x97Var.e.get(i6)).d < currentPosition.c) {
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
                                        zf9 L = L(b);
                                        if (L == null) {
                                            break;
                                        }
                                        View view2 = L.a;
                                        top = view2.getTop();
                                        if (!(view2 instanceof td2)) {
                                            break;
                                        }
                                        td2Var = (td2) view2;
                                        float checkBoxTranslation2 = td2Var.getCheckBoxTranslation() + td2Var.getSlidingOffsetX();
                                        if (z3 && checkBoxTranslation2 > f2) {
                                            checkBoxTranslation = checkBoxTranslation2;
                                        }
                                        if (!td2Var.i()) {
                                            break;
                                        }
                                        top2 = i;
                                    }
                                }
                                i = top2;
                                int M = i - am.M(42.0f) < top ? am.M(42.0f) + top : i;
                                if (!td2Var.l()) {
                                    int bottom = z2 ? td2Var.getBottom() : (int) (td2Var.getY() + td2Var.getMeasuredHeight() + td2Var.getTransitionParams().j0);
                                    if (M > bottom) {
                                        M = bottom;
                                    }
                                }
                                canvas.save();
                                if (checkBoxTranslation != f2) {
                                    canvas.translate(checkBoxTranslation, f2);
                                }
                                if (td2Var.getCurrentMessagesGroup() != null && td2Var.getCurrentMessagesGroup().m.j) {
                                    M = (int) (M - td2Var.getTranslationY());
                                }
                                avatarImage.M0 = M - am.M(40.0f);
                                if (td2Var.a()) {
                                    avatarImage.setAlpha(td2Var.getAlpha());
                                    canvas.scale(td2Var.getScaleX(), td2Var.getScaleY(), td2Var.getPivotX() + td2Var.getX(), td2Var.getY() + (td2Var.getHeight() >> 1));
                                } else {
                                    avatarImage.setAlpha(1.0f);
                                }
                                avatarImage.v0(z, false);
                                avatarImage.h(canvas, null);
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
                        this.g3.add(td2Var);
                    }
                    if ((currentPosition == null || (currentPosition.a == 0 && currentPosition.c == 0)) && td2Var.m2()) {
                        this.h3.add(td2Var);
                    }
                    if (currentPosition == null) {
                    }
                    if (currentPosition != null) {
                    }
                    this.i3.add(td2Var);
                    if (currentPosition != null) {
                    }
                    this.j3.add(td2Var);
                    avatarImage = td2Var.getAvatarImage();
                    if (avatarImage != null) {
                    }
                }
                f = 0.0f;
                if (view.getTranslationY() != f) {
                }
                return drawChild;
            }
            td2Var = null;
        }
        mm1Var = null;
        boolean drawChild2 = super.drawChild(canvas, view, j);
        if (td2Var == null) {
        }
        if (mm1Var != null) {
        }
        float f32 = 0.0f;
        if (view.getTranslationY() != 0.0f) {
        }
        if (td2Var != null) {
        }
        if (view.getTranslationY() != 0.0f) {
        }
        if (view.getTranslationY() != 0.0f) {
        }
        if (td2Var != null) {
        }
        f = 0.0f;
        if (view.getTranslationY() != f) {
        }
        return drawChild2;
    }
}
