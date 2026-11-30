// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class b57 extends l99 {
    public final ArrayList f3;
    public final ArrayList g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final /* synthetic */ ry7 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b57(ry7 ry7Var, Context context, g57 g57Var) {
        super(context, g57Var);
        this.k3 = ry7Var;
        this.f3 = new ArrayList();
        this.g3 = new ArrayList();
        this.h3 = new ArrayList();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList(10);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ac  */
    @Override // l99, android.view.ViewGroup, android.view.View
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
        t57 currentMessagesGroup;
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
        t57 t57Var = null;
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
                if (childAt instanceof ec2) {
                    ec2 ec2Var = (ec2) childAt;
                    t57 currentMessagesGroup2 = ec2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 == null || currentMessagesGroup2 != t57Var) {
                        q57 currentPosition = ec2Var.getCurrentPosition();
                        q47 backgroundDrawable = ec2Var.getBackgroundDrawable();
                        if ((backgroundDrawable.f || ec2Var.B2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                            int y = (int) ec2Var.getY();
                            canvas.save();
                            if (currentPosition == null) {
                                i10 = ec2Var.getMeasuredHeight();
                            } else {
                                int measuredHeight = ec2Var.getMeasuredHeight() + y;
                                long j = 0;
                                float f4 = 0.0f;
                                for (int i12 = 0; i12 < childCount; i12++) {
                                    View childAt2 = getChildAt(i12);
                                    if (childAt2 instanceof ec2) {
                                        ec2 ec2Var2 = (ec2) childAt2;
                                        if (ec2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                            q47 backgroundDrawable2 = ec2Var2.getBackgroundDrawable();
                                            int min = Math.min(y, (int) ec2Var2.getY());
                                            int max = Math.max(measuredHeight, ec2Var2.getMeasuredHeight() + ((int) ec2Var2.getY()));
                                            long j2 = backgroundDrawable2.l;
                                            if (j2 > j) {
                                                float x = ec2Var2.getX() + backgroundDrawable2.h;
                                                f4 = ec2Var2.getY() + backgroundDrawable2.i;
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
                            backgroundDrawable.a.setColor(pqb.v0(pqb.yd, this.o2));
                            backgroundDrawable.setBounds(0, y, getMeasuredWidth(), i13);
                            backgroundDrawable.draw(canvas);
                            canvas.restore();
                        }
                        t57Var = currentMessagesGroup2;
                    }
                } else if (childAt instanceof fl1) {
                    fl1 fl1Var = (fl1) childAt;
                    if (fl1Var.S()) {
                        canvas.save();
                        canvas.translate(fl1Var.getX(), fl1Var.getY() + fl1Var.getPaddingTop());
                        canvas.scale(fl1Var.getScaleX(), fl1Var.getScaleY(), fl1Var.getMeasuredWidth() / 2.0f, fl1Var.getMeasuredHeight() / 2.0f);
                        fl1Var.I(canvas, true);
                        fl1Var.L(canvas, true);
                        canvas.restore();
                    }
                }
            }
            i11++;
        }
        int i14 = 0;
        while (i14 < 3) {
            ArrayList arrayList2 = this.j3;
            arrayList2.clear();
            if (i14 != i2 || this.W1) {
                int i15 = 0;
                while (i15 < childCount) {
                    View childAt3 = getChildAt(i15);
                    if (childAt3 instanceof ec2) {
                        ec2 ec2Var3 = (ec2) childAt3;
                        if (childAt3.getY() <= getHeight() && childAt3.getY() + childAt3.getHeight() >= f && ec2Var3.getVisibility() != i && ec2Var3.getVisibility() != 8 && (currentMessagesGroup = ec2Var3.getCurrentMessagesGroup()) != null) {
                            s57 s57Var = currentMessagesGroup.m;
                            if ((i14 != 0 || currentMessagesGroup.d.size() != z) && ((i14 != z || s57Var.i) && ((i14 != 0 || !ec2Var3.getMessageObject().Z) && (i14 != z || ec2Var3.getMessageObject().Z)))) {
                                boolean z2 = ec2Var3.Ma;
                                if (i14 == i2) {
                                    if (!z2) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                        s57Var.a = 0;
                                        s57Var.b = 0;
                                        s57Var.c = 0;
                                        s57Var.d = 0;
                                        s57Var.l = false;
                                        s57Var.k = false;
                                        s57Var.m = ec2Var3;
                                        arrayList2.add(currentMessagesGroup);
                                    }
                                    s57Var.k = ec2Var3.L2();
                                    s57Var.l = ec2Var3.K2();
                                    backgroundDrawableLeft = ec2Var3.getBackgroundDrawableLeft() + ec2Var3.getLeft();
                                    backgroundDrawableRight = ec2Var3.getBackgroundDrawableRight() + ec2Var3.getLeft();
                                    int backgroundDrawableTop = ec2Var3.getBackgroundDrawableTop() + ec2Var3.getPaddingTop() + ec2Var3.getTop();
                                    int backgroundDrawableBottom = ec2Var3.getBackgroundDrawableBottom() + ec2Var3.getPaddingTop() + ec2Var3.getTop();
                                    if ((ec2Var3.getCurrentPosition().l & i) == 0) {
                                        backgroundDrawableTop -= gl.M(10.0f);
                                    }
                                    i4 = backgroundDrawableTop;
                                    if ((ec2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = gl.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    i5 = backgroundDrawableBottom;
                                    if (ec2Var3.Ma) {
                                        s57Var.m = ec2Var3;
                                    }
                                    i6 = s57Var.b;
                                    if (i6 != 0 || i4 < i6) {
                                        s57Var.b = i4;
                                    }
                                    i7 = s57Var.d;
                                    if (i7 != 0 || i5 > i7) {
                                        s57Var.d = i5;
                                    }
                                    i8 = s57Var.a;
                                    if (i8 != 0 || backgroundDrawableLeft < i8) {
                                        s57Var.a = backgroundDrawableLeft;
                                    }
                                    i9 = s57Var.c;
                                    if (i9 != 0 || backgroundDrawableRight > i9) {
                                        s57Var.c = backgroundDrawableRight;
                                    }
                                } else {
                                    if (z2) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                    }
                                    s57Var.k = ec2Var3.L2();
                                    s57Var.l = ec2Var3.K2();
                                    backgroundDrawableLeft = ec2Var3.getBackgroundDrawableLeft() + ec2Var3.getLeft();
                                    backgroundDrawableRight = ec2Var3.getBackgroundDrawableRight() + ec2Var3.getLeft();
                                    int backgroundDrawableTop2 = ec2Var3.getBackgroundDrawableTop() + ec2Var3.getPaddingTop() + ec2Var3.getTop();
                                    int backgroundDrawableBottom2 = ec2Var3.getBackgroundDrawableBottom() + ec2Var3.getPaddingTop() + ec2Var3.getTop();
                                    if ((ec2Var3.getCurrentPosition().l & i) == 0) {
                                    }
                                    i4 = backgroundDrawableTop2;
                                    if ((ec2Var3.getCurrentPosition().l & 8) == 0) {
                                    }
                                    i5 = backgroundDrawableBottom2;
                                    if (ec2Var3.Ma) {
                                    }
                                    i6 = s57Var.b;
                                    if (i6 != 0) {
                                    }
                                    s57Var.b = i4;
                                    i7 = s57Var.d;
                                    if (i7 != 0) {
                                    }
                                    s57Var.d = i5;
                                    i8 = s57Var.a;
                                    if (i8 != 0) {
                                    }
                                    s57Var.a = backgroundDrawableLeft;
                                    i9 = s57Var.c;
                                    if (i9 != 0) {
                                    }
                                    s57Var.c = backgroundDrawableRight;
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
                    t57 t57Var2 = (t57) arrayList2.get(i16);
                    s57 s57Var2 = t57Var2.m;
                    float U1 = s57Var2.m.U1(z);
                    float f5 = s57Var2.a + U1 + s57Var2.e;
                    float f6 = s57Var2.b + s57Var2.f;
                    float f7 = s57Var2.g + s57Var2.c + U1;
                    float f8 = s57Var2.d + s57Var2.h;
                    if (!s57Var2.j) {
                        f6 += s57Var2.m.getTranslationY();
                        f8 += s57Var2.m.getTranslationY();
                    }
                    boolean z3 = (s57Var2.m.getScaleX() == 1.0f && s57Var2.m.getScaleY() == 1.0f) ? false : z;
                    if (z3) {
                        canvas.save();
                        arrayList = arrayList2;
                        canvas.scale(s57Var2.m.getScaleX(), s57Var2.m.getScaleY(), dp1.z(f7, f5, f2, f5), dp1.z(f8, f6, f2, f6));
                    } else {
                        arrayList = arrayList2;
                    }
                    float f9 = f2;
                    float f10 = f6;
                    float f11 = f8;
                    s57Var2.m.K0(canvas, (int) f5, (int) f6, (int) f7, (int) f8, s57Var2.k, s57Var2.l, false, 0);
                    s57Var2.m = null;
                    s57Var2.o = t57Var2.c;
                    if (z3) {
                        canvas.restore();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt4 = getChildAt(i17);
                            if (childAt4 instanceof ec2) {
                                ec2 ec2Var4 = (ec2) childAt4;
                                if (ec2Var4.getCurrentMessagesGroup() == t57Var2) {
                                    int left = ec2Var4.getLeft();
                                    int top = ec2Var4.getTop();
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
        ArrayList arrayList3 = this.f3;
        int size = arrayList3.size();
        if (size > 0) {
            for (int i18 = 0; i18 < size; i18++) {
                ec2 ec2Var5 = (ec2) arrayList3.get(i18);
                canvas.save();
                canvas.translate(ec2Var5.U1(false) + ec2Var5.getLeft(), ec2Var5.getY());
                ec2Var5.A1(ec2Var5.a() ? ec2Var5.getAlpha() : 1.0f, canvas, true);
                canvas.restore();
            }
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.g3;
        int size2 = arrayList4.size();
        if (size2 > 0) {
            for (int i19 = 0; i19 < size2; i19++) {
                ec2 ec2Var6 = (ec2) arrayList4.get(i19);
                float U12 = ec2Var6.U1(false) + ec2Var6.getLeft();
                float y2 = ec2Var6.getY();
                float alpha = ec2Var6.a() ? ec2Var6.getAlpha() : 1.0f;
                canvas.save();
                canvas.translate(U12, y2);
                ec2Var6.setInvalidatesParent(true);
                ec2Var6.h1(canvas, alpha);
                ec2Var6.setInvalidatesParent(false);
                canvas.restore();
            }
            arrayList4.clear();
        }
        ArrayList arrayList5 = this.h3;
        int size3 = arrayList5.size();
        if (size3 > 0) {
            for (int i20 = 0; i20 < size3; i20++) {
                ec2 ec2Var7 = (ec2) arrayList5.get(i20);
                boolean z4 = ec2Var7.getCurrentPosition() != null && (ec2Var7.getCurrentPosition().l & 1) == 0;
                float alpha2 = ec2Var7.a() ? ec2Var7.getAlpha() : 1.0f;
                float U13 = ec2Var7.U1(false) + ec2Var7.getLeft();
                float y3 = ec2Var7.getY();
                canvas.save();
                t57 currentMessagesGroup3 = ec2Var7.getCurrentMessagesGroup();
                if (currentMessagesGroup3 != null) {
                    s57 s57Var3 = currentMessagesGroup3.m;
                    if (s57Var3.j) {
                        float U14 = ec2Var7.U1(true);
                        float f12 = s57Var3.a + U14 + s57Var3.e;
                        float f13 = s57Var3.b + s57Var3.f;
                        float f14 = s57Var3.c + U14 + s57Var3.g;
                        float f15 = s57Var3.d + s57Var3.h;
                        if (!s57Var3.j) {
                            f13 += ec2Var7.getTranslationY();
                            f15 += ec2Var7.getTranslationY();
                        }
                        canvas.clipRect(f12 + gl.M(8.0f), f13 + gl.M(8.0f), f14 - gl.M(8.0f), f15 - gl.M(8.0f));
                    }
                }
                if (ec2Var7.getTransitionParams().w0) {
                    canvas.translate(U13, y3);
                    ec2Var7.setInvalidatesParent(true);
                    ec2Var7.Q0(alpha2, canvas, z4);
                    ec2Var7.setInvalidatesParent(false);
                    canvas.restore();
                }
            }
            f3 = 8.0f;
            arrayList5.clear();
        } else {
            f3 = 8.0f;
        }
        ArrayList arrayList6 = this.i3;
        int size4 = arrayList6.size();
        if (size4 > 0) {
            for (int i21 = 0; i21 < size4; i21++) {
                ec2 ec2Var8 = (ec2) arrayList6.get(i21);
                if (ec2Var8.getCurrentPosition() == null || (ec2Var8.getCurrentPosition().l & 1) != 0) {
                    float alpha3 = ec2Var8.a() ? ec2Var8.getAlpha() : 1.0f;
                    float U15 = ec2Var8.U1(false) + ec2Var8.getLeft();
                    float y4 = ec2Var8.getY();
                    canvas.save();
                    t57 currentMessagesGroup4 = ec2Var8.getCurrentMessagesGroup();
                    if (currentMessagesGroup4 != null) {
                        s57 s57Var4 = currentMessagesGroup4.m;
                        if (s57Var4.j) {
                            float U16 = ec2Var8.U1(true);
                            float f16 = s57Var4.a + U16 + s57Var4.e;
                            float f17 = s57Var4.b + s57Var4.f;
                            float f18 = s57Var4.c + U16 + s57Var4.g;
                            float f19 = s57Var4.d + s57Var4.h;
                            if (!s57Var4.j) {
                                f17 += ec2Var8.getTranslationY();
                                f19 += ec2Var8.getTranslationY();
                            }
                            canvas.clipRect(f16 + gl.M(f3), f17 + gl.M(f3), f18 - gl.M(f3), f19 - gl.M(f3));
                        }
                    }
                    if (ec2Var8.getTransitionParams().w0) {
                        canvas.translate(U15, y4);
                        ec2Var8.setInvalidatesParent(true);
                        ec2Var8.q1(canvas, alpha3, null);
                        ec2Var8.V0(canvas, alpha3);
                        ec2Var8.setInvalidatesParent(false);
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
    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ec2 ec2Var;
        fl1 fl1Var;
        float f;
        ImageReceiver avatarImage;
        float f2;
        boolean z;
        int i;
        int b;
        int b2;
        int i2;
        ry7 ry7Var = this.k3;
        t57 t57Var = ry7Var.v0;
        if (view instanceof ec2) {
            ec2Var = (ec2) view;
        } else {
            if (view instanceof fl1) {
                fl1Var = (fl1) view;
                ec2Var = null;
                boolean drawChild = super.drawChild(canvas, view, j);
                if (ec2Var == null && ec2Var.l2()) {
                    canvas.save();
                    canvas.translate(ec2Var.getX(), ec2Var.getY() + ec2Var.getPaddingTop());
                    ec2Var.i1(canvas);
                    canvas.restore();
                } else if (fl1Var != null) {
                    canvas.save();
                    canvas.translate(fl1Var.getX(), fl1Var.getY());
                    fl1Var.K(canvas);
                    canvas.restore();
                }
                float f3 = 0.0f;
                if (view.getTranslationY() != 0.0f) {
                    canvas.save();
                    canvas.translate(0.0f, view.getTranslationY());
                }
                if (ec2Var != null) {
                    ec2Var.S0(canvas);
                }
                if (view.getTranslationY() != 0.0f) {
                    canvas.restore();
                }
                if (view.getTranslationY() != 0.0f) {
                    canvas.save();
                    canvas.translate(0.0f, view.getTranslationY());
                }
                if (ec2Var != null) {
                    ec2Var.getMessageObject();
                    q57 currentPosition = ec2Var.getCurrentPosition();
                    if (currentPosition != null) {
                        if (!currentPosition.h) {
                            if (currentPosition.a == 0) {
                            }
                            if (currentPosition == null || ec2Var.getTransitionParams().D0 || ec2Var.getTransitionParams().x0) {
                                if (currentPosition != null || (currentPosition.l & ec2Var.G()) != 0) {
                                    this.h3.add(ec2Var);
                                }
                                if (currentPosition != null) {
                                    int i3 = currentPosition.l;
                                    if ((i3 & 8) != 0) {
                                    }
                                }
                                this.i3.add(ec2Var);
                            }
                            avatarImage = ec2Var.getAvatarImage();
                            if (avatarImage != null) {
                                boolean z2 = this.W1 || (t57Var != null && t57Var.m.j);
                                int top = z2 ? view.getTop() : (int) view.getY();
                                if (!ec2Var.n() || (b2 = ry7Var.t0.U(view).b()) < 0) {
                                    f2 = 0.0f;
                                    z = true;
                                } else {
                                    if (t57Var == null || currentPosition == null) {
                                        f2 = 0.0f;
                                        z = true;
                                        i2 = b2 - 1;
                                    } else {
                                        int indexOf = t57Var.e.indexOf(currentPosition);
                                        int size = t57Var.e.size();
                                        z = true;
                                        if ((currentPosition.l & 8) == 0) {
                                            i2 = b2 - 1;
                                            int i4 = indexOf + 1;
                                            while (i4 < size) {
                                                f2 = f3;
                                                if (((q57) t57Var.e.get(i4)).c > currentPosition.d) {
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
                                float checkBoxTranslation = ec2Var.getCheckBoxTranslation() + ec2Var.getSlidingOffsetX();
                                int top2 = (int) ((z2 ? view.getTop() : view.getY()) + ec2Var.getLayoutHeight() + ec2Var.getTransitionParams().j0);
                                int measuredHeight = getMeasuredHeight() - getPaddingBottom();
                                boolean z3 = ((ec2Var.n1 || ec2Var.o1) && checkBoxTranslation == f2) ? z : false;
                                if (ec2Var.M2() || ec2Var.getTransitionParams().l2) {
                                    if (ec2Var.getTransitionParams().l2) {
                                        float f4 = ec2Var.getTransitionParams().L1;
                                        if (!ec2Var.M2()) {
                                            f4 = 1.0f - f4;
                                        }
                                        top2 = (int) me4.A(1.0f, f4, Math.min(top2, measuredHeight), top2 * f4);
                                    }
                                } else if (top2 > measuredHeight) {
                                    top2 = measuredHeight;
                                }
                                if (!z2 && view.getTranslationY() != f2) {
                                    canvas.restore();
                                }
                                if (ec2Var.j() && (b = U(view).b()) >= 0) {
                                    int i5 = 0;
                                    while (i5 < 20) {
                                        i5++;
                                        if (t57Var != null && currentPosition != null) {
                                            int indexOf2 = t57Var.e.indexOf(currentPosition);
                                            if (indexOf2 < 0) {
                                                break;
                                            }
                                            t57Var.e.size();
                                            if ((currentPosition.l & 4) == 0) {
                                                b++;
                                                int i6 = indexOf2 - 1;
                                                while (i6 >= 0) {
                                                    i = top2;
                                                    if (((q57) t57Var.e.get(i6)).d < currentPosition.c) {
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
                                        na9 L = L(b);
                                        if (L == null) {
                                            break;
                                        }
                                        View view2 = L.a;
                                        top = view2.getTop();
                                        if (!(view2 instanceof ec2)) {
                                            break;
                                        }
                                        ec2Var = (ec2) view2;
                                        float checkBoxTranslation2 = ec2Var.getCheckBoxTranslation() + ec2Var.getSlidingOffsetX();
                                        if (z3 && checkBoxTranslation2 > f2) {
                                            checkBoxTranslation = checkBoxTranslation2;
                                        }
                                        if (!ec2Var.j()) {
                                            break;
                                        }
                                        top2 = i;
                                    }
                                }
                                i = top2;
                                int M = i - gl.M(42.0f) < top ? gl.M(42.0f) + top : i;
                                if (!ec2Var.n()) {
                                    int bottom = z2 ? ec2Var.getBottom() : (int) (ec2Var.getY() + ec2Var.getMeasuredHeight() + ec2Var.getTransitionParams().j0);
                                    if (M > bottom) {
                                        M = bottom;
                                    }
                                }
                                canvas.save();
                                if (checkBoxTranslation != f2) {
                                    canvas.translate(checkBoxTranslation, f2);
                                }
                                if (ec2Var.getCurrentMessagesGroup() != null && ec2Var.getCurrentMessagesGroup().m.j) {
                                    M = (int) (M - ec2Var.getTranslationY());
                                }
                                avatarImage.M0 = M - gl.M(40.0f);
                                if (ec2Var.a()) {
                                    avatarImage.setAlpha(ec2Var.getAlpha());
                                    canvas.scale(ec2Var.getScaleX(), ec2Var.getScaleY(), ec2Var.getPivotX() + ec2Var.getX(), ec2Var.getY() + (ec2Var.getHeight() >> 1));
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
                        this.f3.add(ec2Var);
                    }
                    if ((currentPosition == null || (currentPosition.a == 0 && currentPosition.c == 0)) && ec2Var.k2()) {
                        this.g3.add(ec2Var);
                    }
                    if (currentPosition == null) {
                    }
                    if (currentPosition != null) {
                    }
                    this.h3.add(ec2Var);
                    if (currentPosition != null) {
                    }
                    this.i3.add(ec2Var);
                    avatarImage = ec2Var.getAvatarImage();
                    if (avatarImage != null) {
                    }
                }
                f = 0.0f;
                if (view.getTranslationY() != f) {
                }
                return drawChild;
            }
            ec2Var = null;
        }
        fl1Var = null;
        boolean drawChild2 = super.drawChild(canvas, view, j);
        if (ec2Var == null) {
        }
        if (fl1Var != null) {
        }
        float f32 = 0.0f;
        if (view.getTranslationY() != 0.0f) {
        }
        if (ec2Var != null) {
        }
        if (view.getTranslationY() != 0.0f) {
        }
        if (view.getTranslationY() != 0.0f) {
        }
        if (ec2Var != null) {
        }
        f = 0.0f;
        if (view.getTranslationY() != f) {
        }
        return drawChild2;
    }
}
