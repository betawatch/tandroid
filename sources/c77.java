// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class c77 extends ub9 {
    public final ArrayList f3;
    public final ArrayList g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final /* synthetic */ d18 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c77(d18 d18Var, Context context, h77 h77Var) {
        super(context, h77Var);
        this.k3 = d18Var;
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
    @Override // ub9, android.view.ViewGroup, android.view.View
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
        this.F1.setEmpty();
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
                if (childAt instanceof yc2) {
                    yc2 yc2Var = (yc2) childAt;
                    u77 currentMessagesGroup2 = yc2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 == null || currentMessagesGroup2 != u77Var) {
                        r77 currentPosition = yc2Var.getCurrentPosition();
                        q67 backgroundDrawable = yc2Var.getBackgroundDrawable();
                        if ((backgroundDrawable.f || yc2Var.B2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                            int y = (int) yc2Var.getY();
                            canvas.save();
                            if (currentPosition == null) {
                                i10 = yc2Var.getMeasuredHeight();
                            } else {
                                int measuredHeight = yc2Var.getMeasuredHeight() + y;
                                long j = 0;
                                float f4 = 0.0f;
                                for (int i12 = 0; i12 < childCount; i12++) {
                                    View childAt2 = getChildAt(i12);
                                    if (childAt2 instanceof yc2) {
                                        yc2 yc2Var2 = (yc2) childAt2;
                                        if (yc2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                            q67 backgroundDrawable2 = yc2Var2.getBackgroundDrawable();
                                            int min = Math.min(y, (int) yc2Var2.getY());
                                            int max = Math.max(measuredHeight, yc2Var2.getMeasuredHeight() + ((int) yc2Var2.getY()));
                                            long j2 = backgroundDrawable2.l;
                                            if (j2 > j) {
                                                float x = yc2Var2.getX() + backgroundDrawable2.h;
                                                f4 = yc2Var2.getY() + backgroundDrawable2.i;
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
                            backgroundDrawable.a.setColor(etb.v0(etb.yd, this.o2));
                            backgroundDrawable.setBounds(0, y, getMeasuredWidth(), i13);
                            backgroundDrawable.draw(canvas);
                            canvas.restore();
                        }
                        u77Var = currentMessagesGroup2;
                    }
                } else if (childAt instanceof rl1) {
                    rl1 rl1Var = (rl1) childAt;
                    if (rl1Var.R()) {
                        canvas.save();
                        canvas.translate(rl1Var.getX(), rl1Var.getY() + rl1Var.getPaddingTop());
                        canvas.scale(rl1Var.getScaleX(), rl1Var.getScaleY(), rl1Var.getMeasuredWidth() / 2.0f, rl1Var.getMeasuredHeight() / 2.0f);
                        rl1Var.G(canvas, true);
                        rl1Var.J(canvas, true);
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
                    if (childAt3 instanceof yc2) {
                        yc2 yc2Var3 = (yc2) childAt3;
                        if (childAt3.getY() <= getHeight() && childAt3.getY() + childAt3.getHeight() >= f && yc2Var3.getVisibility() != i && yc2Var3.getVisibility() != 8 && (currentMessagesGroup = yc2Var3.getCurrentMessagesGroup()) != null) {
                            t77 t77Var = currentMessagesGroup.m;
                            if ((i14 != 0 || currentMessagesGroup.d.size() != z) && ((i14 != z || t77Var.i) && ((i14 != 0 || !yc2Var3.getMessageObject().Z) && (i14 != z || yc2Var3.getMessageObject().Z)))) {
                                boolean z2 = yc2Var3.Ma;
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
                                        t77Var.m = yc2Var3;
                                        arrayList2.add(currentMessagesGroup);
                                    }
                                    t77Var.k = yc2Var3.L2();
                                    t77Var.l = yc2Var3.K2();
                                    backgroundDrawableLeft = yc2Var3.getBackgroundDrawableLeft() + yc2Var3.getLeft();
                                    backgroundDrawableRight = yc2Var3.getBackgroundDrawableRight() + yc2Var3.getLeft();
                                    int backgroundDrawableTop = yc2Var3.getBackgroundDrawableTop() + yc2Var3.getPaddingTop() + yc2Var3.getTop();
                                    int backgroundDrawableBottom = yc2Var3.getBackgroundDrawableBottom() + yc2Var3.getPaddingTop() + yc2Var3.getTop();
                                    if ((yc2Var3.getCurrentPosition().l & i) == 0) {
                                        backgroundDrawableTop -= gl.M(10.0f);
                                    }
                                    i4 = backgroundDrawableTop;
                                    if ((yc2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = gl.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    i5 = backgroundDrawableBottom;
                                    if (yc2Var3.Ma) {
                                        t77Var.m = yc2Var3;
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
                                    t77Var.k = yc2Var3.L2();
                                    t77Var.l = yc2Var3.K2();
                                    backgroundDrawableLeft = yc2Var3.getBackgroundDrawableLeft() + yc2Var3.getLeft();
                                    backgroundDrawableRight = yc2Var3.getBackgroundDrawableRight() + yc2Var3.getLeft();
                                    int backgroundDrawableTop2 = yc2Var3.getBackgroundDrawableTop() + yc2Var3.getPaddingTop() + yc2Var3.getTop();
                                    int backgroundDrawableBottom2 = yc2Var3.getBackgroundDrawableBottom() + yc2Var3.getPaddingTop() + yc2Var3.getTop();
                                    if ((yc2Var3.getCurrentPosition().l & i) == 0) {
                                    }
                                    i4 = backgroundDrawableTop2;
                                    if ((yc2Var3.getCurrentPosition().l & 8) == 0) {
                                    }
                                    i5 = backgroundDrawableBottom2;
                                    if (yc2Var3.Ma) {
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
                    float U1 = t77Var2.m.U1(z);
                    float f5 = t77Var2.a + U1 + t77Var2.e;
                    float f6 = t77Var2.b + t77Var2.f;
                    float f7 = t77Var2.g + t77Var2.c + U1;
                    float f8 = t77Var2.d + t77Var2.h;
                    if (!t77Var2.j) {
                        f6 += t77Var2.m.getTranslationY();
                        f8 += t77Var2.m.getTranslationY();
                    }
                    boolean z3 = (t77Var2.m.getScaleX() == 1.0f && t77Var2.m.getScaleY() == 1.0f) ? false : z;
                    if (z3) {
                        canvas.save();
                        arrayList = arrayList2;
                        canvas.scale(t77Var2.m.getScaleX(), t77Var2.m.getScaleY(), pp1.z(f7, f5, f2, f5), pp1.z(f8, f6, f2, f6));
                    } else {
                        arrayList = arrayList2;
                    }
                    float f9 = f2;
                    float f10 = f6;
                    float f11 = f8;
                    t77Var2.m.K0(canvas, (int) f5, (int) f6, (int) f7, (int) f8, t77Var2.k, t77Var2.l, false, 0);
                    t77Var2.m = null;
                    t77Var2.o = u77Var2.c;
                    if (z3) {
                        canvas.restore();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt4 = getChildAt(i17);
                            if (childAt4 instanceof yc2) {
                                yc2 yc2Var4 = (yc2) childAt4;
                                if (yc2Var4.getCurrentMessagesGroup() == u77Var2) {
                                    int left = yc2Var4.getLeft();
                                    int top = yc2Var4.getTop();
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
                yc2 yc2Var5 = (yc2) arrayList3.get(i18);
                canvas.save();
                canvas.translate(yc2Var5.U1(false) + yc2Var5.getLeft(), yc2Var5.getY());
                yc2Var5.A1(yc2Var5.a() ? yc2Var5.getAlpha() : 1.0f, canvas, true);
                canvas.restore();
            }
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.g3;
        int size2 = arrayList4.size();
        if (size2 > 0) {
            for (int i19 = 0; i19 < size2; i19++) {
                yc2 yc2Var6 = (yc2) arrayList4.get(i19);
                float U12 = yc2Var6.U1(false) + yc2Var6.getLeft();
                float y2 = yc2Var6.getY();
                float alpha = yc2Var6.a() ? yc2Var6.getAlpha() : 1.0f;
                canvas.save();
                canvas.translate(U12, y2);
                yc2Var6.setInvalidatesParent(true);
                yc2Var6.h1(canvas, alpha);
                yc2Var6.setInvalidatesParent(false);
                canvas.restore();
            }
            arrayList4.clear();
        }
        ArrayList arrayList5 = this.h3;
        int size3 = arrayList5.size();
        if (size3 > 0) {
            for (int i20 = 0; i20 < size3; i20++) {
                yc2 yc2Var7 = (yc2) arrayList5.get(i20);
                boolean z4 = yc2Var7.getCurrentPosition() != null && (yc2Var7.getCurrentPosition().l & 1) == 0;
                float alpha2 = yc2Var7.a() ? yc2Var7.getAlpha() : 1.0f;
                float U13 = yc2Var7.U1(false) + yc2Var7.getLeft();
                float y3 = yc2Var7.getY();
                canvas.save();
                u77 currentMessagesGroup3 = yc2Var7.getCurrentMessagesGroup();
                if (currentMessagesGroup3 != null) {
                    t77 t77Var3 = currentMessagesGroup3.m;
                    if (t77Var3.j) {
                        float U14 = yc2Var7.U1(true);
                        float f12 = t77Var3.a + U14 + t77Var3.e;
                        float f13 = t77Var3.b + t77Var3.f;
                        float f14 = t77Var3.c + U14 + t77Var3.g;
                        float f15 = t77Var3.d + t77Var3.h;
                        if (!t77Var3.j) {
                            f13 += yc2Var7.getTranslationY();
                            f15 += yc2Var7.getTranslationY();
                        }
                        canvas.clipRect(f12 + gl.M(8.0f), f13 + gl.M(8.0f), f14 - gl.M(8.0f), f15 - gl.M(8.0f));
                    }
                }
                if (yc2Var7.getTransitionParams().w0) {
                    canvas.translate(U13, y3);
                    yc2Var7.setInvalidatesParent(true);
                    yc2Var7.Q0(alpha2, canvas, z4);
                    yc2Var7.setInvalidatesParent(false);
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
                yc2 yc2Var8 = (yc2) arrayList6.get(i21);
                if (yc2Var8.getCurrentPosition() == null || (yc2Var8.getCurrentPosition().l & 1) != 0) {
                    float alpha3 = yc2Var8.a() ? yc2Var8.getAlpha() : 1.0f;
                    float U15 = yc2Var8.U1(false) + yc2Var8.getLeft();
                    float y4 = yc2Var8.getY();
                    canvas.save();
                    u77 currentMessagesGroup4 = yc2Var8.getCurrentMessagesGroup();
                    if (currentMessagesGroup4 != null) {
                        t77 t77Var4 = currentMessagesGroup4.m;
                        if (t77Var4.j) {
                            float U16 = yc2Var8.U1(true);
                            float f16 = t77Var4.a + U16 + t77Var4.e;
                            float f17 = t77Var4.b + t77Var4.f;
                            float f18 = t77Var4.c + U16 + t77Var4.g;
                            float f19 = t77Var4.d + t77Var4.h;
                            if (!t77Var4.j) {
                                f17 += yc2Var8.getTranslationY();
                                f19 += yc2Var8.getTranslationY();
                            }
                            canvas.clipRect(f16 + gl.M(f3), f17 + gl.M(f3), f18 - gl.M(f3), f19 - gl.M(f3));
                        }
                    }
                    if (yc2Var8.getTransitionParams().w0) {
                        canvas.translate(U15, y4);
                        yc2Var8.setInvalidatesParent(true);
                        yc2Var8.q1(canvas, alpha3, null);
                        yc2Var8.V0(canvas, alpha3);
                        yc2Var8.setInvalidatesParent(false);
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
    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yc2 yc2Var;
        rl1 rl1Var;
        float f;
        ImageReceiver avatarImage;
        float f2;
        boolean z;
        int i;
        int b;
        int b2;
        int i2;
        d18 d18Var = this.k3;
        u77 u77Var = d18Var.v0;
        if (view instanceof yc2) {
            yc2Var = (yc2) view;
        } else {
            if (view instanceof rl1) {
                rl1Var = (rl1) view;
                yc2Var = null;
                boolean drawChild = super.drawChild(canvas, view, j);
                if (yc2Var == null && yc2Var.l2()) {
                    canvas.save();
                    canvas.translate(yc2Var.getX(), yc2Var.getY() + yc2Var.getPaddingTop());
                    yc2Var.i1(canvas);
                    canvas.restore();
                } else if (rl1Var != null) {
                    canvas.save();
                    canvas.translate(rl1Var.getX(), rl1Var.getY());
                    rl1Var.I(canvas);
                    canvas.restore();
                }
                float f3 = 0.0f;
                if (view.getTranslationY() != 0.0f) {
                    canvas.save();
                    canvas.translate(0.0f, view.getTranslationY());
                }
                if (yc2Var != null) {
                    yc2Var.S0(canvas);
                }
                if (view.getTranslationY() != 0.0f) {
                    canvas.restore();
                }
                if (view.getTranslationY() != 0.0f) {
                    canvas.save();
                    canvas.translate(0.0f, view.getTranslationY());
                }
                if (yc2Var != null) {
                    yc2Var.getMessageObject();
                    r77 currentPosition = yc2Var.getCurrentPosition();
                    if (currentPosition != null) {
                        if (!currentPosition.h) {
                            if (currentPosition.a == 0) {
                            }
                            if (currentPosition == null || yc2Var.getTransitionParams().D0 || yc2Var.getTransitionParams().x0) {
                                if (currentPosition != null || (currentPosition.l & yc2Var.E()) != 0) {
                                    this.h3.add(yc2Var);
                                }
                                if (currentPosition != null) {
                                    int i3 = currentPosition.l;
                                    if ((i3 & 8) != 0) {
                                    }
                                }
                                this.i3.add(yc2Var);
                            }
                            avatarImage = yc2Var.getAvatarImage();
                            if (avatarImage != null) {
                                boolean z2 = this.W1 || (u77Var != null && u77Var.m.j);
                                int top = z2 ? view.getTop() : (int) view.getY();
                                if (!yc2Var.n() || (b2 = d18Var.t0.U(view).b()) < 0) {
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
                                    if (L(i2) != null) {
                                        if (view.getTranslationY() != f2) {
                                            canvas.restore();
                                        }
                                        avatarImage.v0(false, false);
                                        return drawChild;
                                    }
                                }
                                float checkBoxTranslation = yc2Var.getCheckBoxTranslation() + yc2Var.getSlidingOffsetX();
                                int top2 = (int) ((z2 ? view.getTop() : view.getY()) + yc2Var.getLayoutHeight() + yc2Var.getTransitionParams().j0);
                                int measuredHeight = getMeasuredHeight() - getPaddingBottom();
                                boolean z3 = ((yc2Var.n1 || yc2Var.o1) && checkBoxTranslation == f2) ? z : false;
                                if (yc2Var.M2() || yc2Var.getTransitionParams().l2) {
                                    if (yc2Var.getTransitionParams().l2) {
                                        float f4 = yc2Var.getTransitionParams().L1;
                                        if (!yc2Var.M2()) {
                                            f4 = 1.0f - f4;
                                        }
                                        top2 = (int) nf4.A(1.0f, f4, Math.min(top2, measuredHeight), top2 * f4);
                                    }
                                } else if (top2 > measuredHeight) {
                                    top2 = measuredHeight;
                                }
                                if (!z2 && view.getTranslationY() != f2) {
                                    canvas.restore();
                                }
                                if (yc2Var.j() && (b = U(view).b()) >= 0) {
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
                                        zc9 L = L(b);
                                        if (L == null) {
                                            break;
                                        }
                                        View view2 = L.a;
                                        top = view2.getTop();
                                        if (!(view2 instanceof yc2)) {
                                            break;
                                        }
                                        yc2Var = (yc2) view2;
                                        float checkBoxTranslation2 = yc2Var.getCheckBoxTranslation() + yc2Var.getSlidingOffsetX();
                                        if (z3 && checkBoxTranslation2 > f2) {
                                            checkBoxTranslation = checkBoxTranslation2;
                                        }
                                        if (!yc2Var.j()) {
                                            break;
                                        }
                                        top2 = i;
                                    }
                                }
                                i = top2;
                                int M = i - gl.M(42.0f) < top ? gl.M(42.0f) + top : i;
                                if (!yc2Var.n()) {
                                    int bottom = z2 ? yc2Var.getBottom() : (int) (yc2Var.getY() + yc2Var.getMeasuredHeight() + yc2Var.getTransitionParams().j0);
                                    if (M > bottom) {
                                        M = bottom;
                                    }
                                }
                                canvas.save();
                                if (checkBoxTranslation != f2) {
                                    canvas.translate(checkBoxTranslation, f2);
                                }
                                if (yc2Var.getCurrentMessagesGroup() != null && yc2Var.getCurrentMessagesGroup().m.j) {
                                    M = (int) (M - yc2Var.getTranslationY());
                                }
                                avatarImage.M0 = M - gl.M(40.0f);
                                if (yc2Var.a()) {
                                    avatarImage.setAlpha(yc2Var.getAlpha());
                                    canvas.scale(yc2Var.getScaleX(), yc2Var.getScaleY(), yc2Var.getPivotX() + yc2Var.getX(), yc2Var.getY() + (yc2Var.getHeight() >> 1));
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
                        this.f3.add(yc2Var);
                    }
                    if ((currentPosition == null || (currentPosition.a == 0 && currentPosition.c == 0)) && yc2Var.k2()) {
                        this.g3.add(yc2Var);
                    }
                    if (currentPosition == null) {
                    }
                    if (currentPosition != null) {
                    }
                    this.h3.add(yc2Var);
                    if (currentPosition != null) {
                    }
                    this.i3.add(yc2Var);
                    avatarImage = yc2Var.getAvatarImage();
                    if (avatarImage != null) {
                    }
                }
                f = 0.0f;
                if (view.getTranslationY() != f) {
                }
                return drawChild;
            }
            yc2Var = null;
        }
        rl1Var = null;
        boolean drawChild2 = super.drawChild(canvas, view, j);
        if (yc2Var == null) {
        }
        if (rl1Var != null) {
        }
        float f32 = 0.0f;
        if (view.getTranslationY() != 0.0f) {
        }
        if (yc2Var != null) {
        }
        if (view.getTranslationY() != 0.0f) {
        }
        if (view.getTranslationY() != 0.0f) {
        }
        if (yc2Var != null) {
        }
        f = 0.0f;
        if (view.getTranslationY() != f) {
        }
        return drawChild2;
    }
}
