// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class h87 extends td9 {
    public final ArrayList f3;
    public final ArrayList g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final /* synthetic */ a38 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h87(a38 a38Var, Context context, m87 m87Var) {
        super(context, m87Var);
        this.k3 = a38Var;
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
    @Override // td9, android.view.ViewGroup, android.view.View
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
        z87 currentMessagesGroup;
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
        z87 z87Var = null;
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
                if (childAt instanceof ld2) {
                    ld2 ld2Var = (ld2) childAt;
                    z87 currentMessagesGroup2 = ld2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 == null || currentMessagesGroup2 != z87Var) {
                        w87 currentPosition = ld2Var.getCurrentPosition();
                        v77 backgroundDrawable = ld2Var.getBackgroundDrawable();
                        if ((backgroundDrawable.f || ld2Var.B2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                            int y = (int) ld2Var.getY();
                            canvas.save();
                            if (currentPosition == null) {
                                i10 = ld2Var.getMeasuredHeight();
                            } else {
                                int measuredHeight = ld2Var.getMeasuredHeight() + y;
                                long j = 0;
                                float f4 = 0.0f;
                                for (int i12 = 0; i12 < childCount; i12++) {
                                    View childAt2 = getChildAt(i12);
                                    if (childAt2 instanceof ld2) {
                                        ld2 ld2Var2 = (ld2) childAt2;
                                        if (ld2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                            v77 backgroundDrawable2 = ld2Var2.getBackgroundDrawable();
                                            int min = Math.min(y, (int) ld2Var2.getY());
                                            int max = Math.max(measuredHeight, ld2Var2.getMeasuredHeight() + ((int) ld2Var2.getY()));
                                            long j2 = backgroundDrawable2.l;
                                            if (j2 > j) {
                                                float x = ld2Var2.getX() + backgroundDrawable2.h;
                                                f4 = ld2Var2.getY() + backgroundDrawable2.i;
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
                            backgroundDrawable.a.setColor(lvb.v0(lvb.yd, this.o2));
                            backgroundDrawable.setBounds(0, y, getMeasuredWidth(), i13);
                            backgroundDrawable.draw(canvas);
                            canvas.restore();
                        }
                        z87Var = currentMessagesGroup2;
                    }
                } else if (childAt instanceof em1) {
                    em1 em1Var = (em1) childAt;
                    if (em1Var.R()) {
                        canvas.save();
                        canvas.translate(em1Var.getX(), em1Var.getY() + em1Var.getPaddingTop());
                        canvas.scale(em1Var.getScaleX(), em1Var.getScaleY(), em1Var.getMeasuredWidth() / 2.0f, em1Var.getMeasuredHeight() / 2.0f);
                        em1Var.F(canvas, true);
                        em1Var.I(canvas, true);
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
                    if (childAt3 instanceof ld2) {
                        ld2 ld2Var3 = (ld2) childAt3;
                        if (childAt3.getY() <= getHeight() && childAt3.getY() + childAt3.getHeight() >= f && ld2Var3.getVisibility() != i && ld2Var3.getVisibility() != 8 && (currentMessagesGroup = ld2Var3.getCurrentMessagesGroup()) != null) {
                            y87 y87Var = currentMessagesGroup.m;
                            if ((i14 != 0 || currentMessagesGroup.d.size() != z) && ((i14 != z || y87Var.i) && ((i14 != 0 || !ld2Var3.getMessageObject().Z) && (i14 != z || ld2Var3.getMessageObject().Z)))) {
                                boolean z2 = ld2Var3.Pa;
                                if (i14 == i2) {
                                    if (!z2) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                        y87Var.a = 0;
                                        y87Var.b = 0;
                                        y87Var.c = 0;
                                        y87Var.d = 0;
                                        y87Var.l = false;
                                        y87Var.k = false;
                                        y87Var.m = ld2Var3;
                                        arrayList2.add(currentMessagesGroup);
                                    }
                                    y87Var.k = ld2Var3.L2();
                                    y87Var.l = ld2Var3.K2();
                                    backgroundDrawableLeft = ld2Var3.getBackgroundDrawableLeft() + ld2Var3.getLeft();
                                    backgroundDrawableRight = ld2Var3.getBackgroundDrawableRight() + ld2Var3.getLeft();
                                    int backgroundDrawableTop = ld2Var3.getBackgroundDrawableTop() + ld2Var3.getPaddingTop() + ld2Var3.getTop();
                                    int backgroundDrawableBottom = ld2Var3.getBackgroundDrawableBottom() + ld2Var3.getPaddingTop() + ld2Var3.getTop();
                                    if ((ld2Var3.getCurrentPosition().l & i) == 0) {
                                        backgroundDrawableTop -= pl.M(10.0f);
                                    }
                                    i4 = backgroundDrawableTop;
                                    if ((ld2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = pl.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    i5 = backgroundDrawableBottom;
                                    if (ld2Var3.Pa) {
                                        y87Var.m = ld2Var3;
                                    }
                                    i6 = y87Var.b;
                                    if (i6 != 0 || i4 < i6) {
                                        y87Var.b = i4;
                                    }
                                    i7 = y87Var.d;
                                    if (i7 != 0 || i5 > i7) {
                                        y87Var.d = i5;
                                    }
                                    i8 = y87Var.a;
                                    if (i8 != 0 || backgroundDrawableLeft < i8) {
                                        y87Var.a = backgroundDrawableLeft;
                                    }
                                    i9 = y87Var.c;
                                    if (i9 != 0 || backgroundDrawableRight > i9) {
                                        y87Var.c = backgroundDrawableRight;
                                    }
                                } else {
                                    if (z2) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                    }
                                    y87Var.k = ld2Var3.L2();
                                    y87Var.l = ld2Var3.K2();
                                    backgroundDrawableLeft = ld2Var3.getBackgroundDrawableLeft() + ld2Var3.getLeft();
                                    backgroundDrawableRight = ld2Var3.getBackgroundDrawableRight() + ld2Var3.getLeft();
                                    int backgroundDrawableTop2 = ld2Var3.getBackgroundDrawableTop() + ld2Var3.getPaddingTop() + ld2Var3.getTop();
                                    int backgroundDrawableBottom2 = ld2Var3.getBackgroundDrawableBottom() + ld2Var3.getPaddingTop() + ld2Var3.getTop();
                                    if ((ld2Var3.getCurrentPosition().l & i) == 0) {
                                    }
                                    i4 = backgroundDrawableTop2;
                                    if ((ld2Var3.getCurrentPosition().l & 8) == 0) {
                                    }
                                    i5 = backgroundDrawableBottom2;
                                    if (ld2Var3.Pa) {
                                    }
                                    i6 = y87Var.b;
                                    if (i6 != 0) {
                                    }
                                    y87Var.b = i4;
                                    i7 = y87Var.d;
                                    if (i7 != 0) {
                                    }
                                    y87Var.d = i5;
                                    i8 = y87Var.a;
                                    if (i8 != 0) {
                                    }
                                    y87Var.a = backgroundDrawableLeft;
                                    i9 = y87Var.c;
                                    if (i9 != 0) {
                                    }
                                    y87Var.c = backgroundDrawableRight;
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
                    z87 z87Var2 = (z87) arrayList2.get(i16);
                    y87 y87Var2 = z87Var2.m;
                    float U1 = y87Var2.m.U1(z);
                    float f5 = y87Var2.a + U1 + y87Var2.e;
                    float f6 = y87Var2.b + y87Var2.f;
                    float f7 = y87Var2.g + y87Var2.c + U1;
                    float f8 = y87Var2.d + y87Var2.h;
                    if (!y87Var2.j) {
                        f6 += y87Var2.m.getTranslationY();
                        f8 += y87Var2.m.getTranslationY();
                    }
                    boolean z3 = (y87Var2.m.getScaleX() == 1.0f && y87Var2.m.getScaleY() == 1.0f) ? false : z;
                    if (z3) {
                        canvas.save();
                        arrayList = arrayList2;
                        canvas.scale(y87Var2.m.getScaleX(), y87Var2.m.getScaleY(), cq1.y(f7, f5, f2, f5), cq1.y(f8, f6, f2, f6));
                    } else {
                        arrayList = arrayList2;
                    }
                    float f9 = f2;
                    float f10 = f6;
                    float f11 = f8;
                    y87Var2.m.K0(canvas, (int) f5, (int) f6, (int) f7, (int) f8, y87Var2.k, y87Var2.l, false, 0);
                    y87Var2.m = null;
                    y87Var2.o = z87Var2.c;
                    if (z3) {
                        canvas.restore();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt4 = getChildAt(i17);
                            if (childAt4 instanceof ld2) {
                                ld2 ld2Var4 = (ld2) childAt4;
                                if (ld2Var4.getCurrentMessagesGroup() == z87Var2) {
                                    int left = ld2Var4.getLeft();
                                    int top = ld2Var4.getTop();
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
                ld2 ld2Var5 = (ld2) arrayList3.get(i18);
                canvas.save();
                canvas.translate(ld2Var5.U1(false) + ld2Var5.getLeft(), ld2Var5.getY());
                ld2Var5.A1(ld2Var5.a() ? ld2Var5.getAlpha() : 1.0f, canvas, true);
                canvas.restore();
            }
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.g3;
        int size2 = arrayList4.size();
        if (size2 > 0) {
            for (int i19 = 0; i19 < size2; i19++) {
                ld2 ld2Var6 = (ld2) arrayList4.get(i19);
                float U12 = ld2Var6.U1(false) + ld2Var6.getLeft();
                float y2 = ld2Var6.getY();
                float alpha = ld2Var6.a() ? ld2Var6.getAlpha() : 1.0f;
                canvas.save();
                canvas.translate(U12, y2);
                ld2Var6.setInvalidatesParent(true);
                ld2Var6.h1(canvas, alpha);
                ld2Var6.setInvalidatesParent(false);
                canvas.restore();
            }
            arrayList4.clear();
        }
        ArrayList arrayList5 = this.h3;
        int size3 = arrayList5.size();
        if (size3 > 0) {
            for (int i20 = 0; i20 < size3; i20++) {
                ld2 ld2Var7 = (ld2) arrayList5.get(i20);
                boolean z4 = ld2Var7.getCurrentPosition() != null && (ld2Var7.getCurrentPosition().l & 1) == 0;
                float alpha2 = ld2Var7.a() ? ld2Var7.getAlpha() : 1.0f;
                float U13 = ld2Var7.U1(false) + ld2Var7.getLeft();
                float y3 = ld2Var7.getY();
                canvas.save();
                z87 currentMessagesGroup3 = ld2Var7.getCurrentMessagesGroup();
                if (currentMessagesGroup3 != null) {
                    y87 y87Var3 = currentMessagesGroup3.m;
                    if (y87Var3.j) {
                        float U14 = ld2Var7.U1(true);
                        float f12 = y87Var3.a + U14 + y87Var3.e;
                        float f13 = y87Var3.b + y87Var3.f;
                        float f14 = y87Var3.c + U14 + y87Var3.g;
                        float f15 = y87Var3.d + y87Var3.h;
                        if (!y87Var3.j) {
                            f13 += ld2Var7.getTranslationY();
                            f15 += ld2Var7.getTranslationY();
                        }
                        canvas.clipRect(f12 + pl.M(8.0f), f13 + pl.M(8.0f), f14 - pl.M(8.0f), f15 - pl.M(8.0f));
                    }
                }
                if (ld2Var7.getTransitionParams().w0) {
                    canvas.translate(U13, y3);
                    ld2Var7.setInvalidatesParent(true);
                    ld2Var7.Q0(alpha2, canvas, z4);
                    ld2Var7.setInvalidatesParent(false);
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
                ld2 ld2Var8 = (ld2) arrayList6.get(i21);
                if (ld2Var8.getCurrentPosition() == null || (ld2Var8.getCurrentPosition().l & 1) != 0) {
                    float alpha3 = ld2Var8.a() ? ld2Var8.getAlpha() : 1.0f;
                    float U15 = ld2Var8.U1(false) + ld2Var8.getLeft();
                    float y4 = ld2Var8.getY();
                    canvas.save();
                    z87 currentMessagesGroup4 = ld2Var8.getCurrentMessagesGroup();
                    if (currentMessagesGroup4 != null) {
                        y87 y87Var4 = currentMessagesGroup4.m;
                        if (y87Var4.j) {
                            float U16 = ld2Var8.U1(true);
                            float f16 = y87Var4.a + U16 + y87Var4.e;
                            float f17 = y87Var4.b + y87Var4.f;
                            float f18 = y87Var4.c + U16 + y87Var4.g;
                            float f19 = y87Var4.d + y87Var4.h;
                            if (!y87Var4.j) {
                                f17 += ld2Var8.getTranslationY();
                                f19 += ld2Var8.getTranslationY();
                            }
                            canvas.clipRect(f16 + pl.M(f3), f17 + pl.M(f3), f18 - pl.M(f3), f19 - pl.M(f3));
                        }
                    }
                    if (ld2Var8.getTransitionParams().w0) {
                        canvas.translate(U15, y4);
                        ld2Var8.setInvalidatesParent(true);
                        ld2Var8.q1(canvas, alpha3, null);
                        ld2Var8.V0(canvas, alpha3);
                        ld2Var8.setInvalidatesParent(false);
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
    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ld2 ld2Var;
        em1 em1Var;
        float f;
        ImageReceiver avatarImage;
        float f2;
        boolean z;
        int i;
        int b;
        int b2;
        int i2;
        a38 a38Var = this.k3;
        z87 z87Var = a38Var.v0;
        if (view instanceof ld2) {
            ld2Var = (ld2) view;
        } else {
            if (view instanceof em1) {
                em1Var = (em1) view;
                ld2Var = null;
                boolean drawChild = super.drawChild(canvas, view, j);
                if (ld2Var == null && ld2Var.l2()) {
                    canvas.save();
                    canvas.translate(ld2Var.getX(), ld2Var.getY() + ld2Var.getPaddingTop());
                    ld2Var.i1(canvas);
                    canvas.restore();
                } else if (em1Var != null) {
                    canvas.save();
                    canvas.translate(em1Var.getX(), em1Var.getY());
                    em1Var.H(canvas);
                    canvas.restore();
                }
                float f3 = 0.0f;
                if (view.getTranslationY() != 0.0f) {
                    canvas.save();
                    canvas.translate(0.0f, view.getTranslationY());
                }
                if (ld2Var != null) {
                    ld2Var.S0(canvas);
                }
                if (view.getTranslationY() != 0.0f) {
                    canvas.restore();
                }
                if (view.getTranslationY() != 0.0f) {
                    canvas.save();
                    canvas.translate(0.0f, view.getTranslationY());
                }
                if (ld2Var != null) {
                    ld2Var.getMessageObject();
                    w87 currentPosition = ld2Var.getCurrentPosition();
                    if (currentPosition != null) {
                        if (!currentPosition.h) {
                            if (currentPosition.a == 0) {
                            }
                            if (currentPosition == null || ld2Var.getTransitionParams().D0 || ld2Var.getTransitionParams().x0) {
                                if (currentPosition != null || (currentPosition.l & ld2Var.D()) != 0) {
                                    this.h3.add(ld2Var);
                                }
                                if (currentPosition != null) {
                                    int i3 = currentPosition.l;
                                    if ((i3 & 8) != 0) {
                                    }
                                }
                                this.i3.add(ld2Var);
                            }
                            avatarImage = ld2Var.getAvatarImage();
                            if (avatarImage != null) {
                                boolean z2 = this.W1 || (z87Var != null && z87Var.m.j);
                                int top = z2 ? view.getTop() : (int) view.getY();
                                if (!ld2Var.n() || (b2 = a38Var.t0.U(view).b()) < 0) {
                                    f2 = 0.0f;
                                    z = true;
                                } else {
                                    if (z87Var == null || currentPosition == null) {
                                        f2 = 0.0f;
                                        z = true;
                                        i2 = b2 - 1;
                                    } else {
                                        int indexOf = z87Var.e.indexOf(currentPosition);
                                        int size = z87Var.e.size();
                                        z = true;
                                        if ((currentPosition.l & 8) == 0) {
                                            i2 = b2 - 1;
                                            int i4 = indexOf + 1;
                                            while (i4 < size) {
                                                f2 = f3;
                                                if (((w87) z87Var.e.get(i4)).c > currentPosition.d) {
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
                                float checkBoxTranslation = ld2Var.getCheckBoxTranslation() + ld2Var.getSlidingOffsetX();
                                int top2 = (int) ((z2 ? view.getTop() : view.getY()) + ld2Var.getLayoutHeight() + ld2Var.getTransitionParams().j0);
                                int measuredHeight = getMeasuredHeight() - getPaddingBottom();
                                boolean z3 = ((ld2Var.n1 || ld2Var.o1) && checkBoxTranslation == f2) ? z : false;
                                if (ld2Var.M2() || ld2Var.getTransitionParams().l2) {
                                    if (ld2Var.getTransitionParams().l2) {
                                        float f4 = ld2Var.getTransitionParams().L1;
                                        if (!ld2Var.M2()) {
                                            f4 = 1.0f - f4;
                                        }
                                        top2 = (int) tg4.A(1.0f, f4, Math.min(top2, measuredHeight), top2 * f4);
                                    }
                                } else if (top2 > measuredHeight) {
                                    top2 = measuredHeight;
                                }
                                if (!z2 && view.getTranslationY() != f2) {
                                    canvas.restore();
                                }
                                if (ld2Var.j() && (b = U(view).b()) >= 0) {
                                    int i5 = 0;
                                    while (i5 < 20) {
                                        i5++;
                                        if (z87Var != null && currentPosition != null) {
                                            int indexOf2 = z87Var.e.indexOf(currentPosition);
                                            if (indexOf2 < 0) {
                                                break;
                                            }
                                            z87Var.e.size();
                                            if ((currentPosition.l & 4) == 0) {
                                                b++;
                                                int i6 = indexOf2 - 1;
                                                while (i6 >= 0) {
                                                    i = top2;
                                                    if (((w87) z87Var.e.get(i6)).d < currentPosition.c) {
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
                                        ue9 L = L(b);
                                        if (L == null) {
                                            break;
                                        }
                                        View view2 = L.a;
                                        top = view2.getTop();
                                        if (!(view2 instanceof ld2)) {
                                            break;
                                        }
                                        ld2Var = (ld2) view2;
                                        float checkBoxTranslation2 = ld2Var.getCheckBoxTranslation() + ld2Var.getSlidingOffsetX();
                                        if (z3 && checkBoxTranslation2 > f2) {
                                            checkBoxTranslation = checkBoxTranslation2;
                                        }
                                        if (!ld2Var.j()) {
                                            break;
                                        }
                                        top2 = i;
                                    }
                                }
                                i = top2;
                                int M = i - pl.M(42.0f) < top ? pl.M(42.0f) + top : i;
                                if (!ld2Var.n()) {
                                    int bottom = z2 ? ld2Var.getBottom() : (int) (ld2Var.getY() + ld2Var.getMeasuredHeight() + ld2Var.getTransitionParams().j0);
                                    if (M > bottom) {
                                        M = bottom;
                                    }
                                }
                                canvas.save();
                                if (checkBoxTranslation != f2) {
                                    canvas.translate(checkBoxTranslation, f2);
                                }
                                if (ld2Var.getCurrentMessagesGroup() != null && ld2Var.getCurrentMessagesGroup().m.j) {
                                    M = (int) (M - ld2Var.getTranslationY());
                                }
                                avatarImage.M0 = M - pl.M(40.0f);
                                if (ld2Var.a()) {
                                    avatarImage.setAlpha(ld2Var.getAlpha());
                                    canvas.scale(ld2Var.getScaleX(), ld2Var.getScaleY(), ld2Var.getPivotX() + ld2Var.getX(), ld2Var.getY() + (ld2Var.getHeight() >> 1));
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
                        this.f3.add(ld2Var);
                    }
                    if ((currentPosition == null || (currentPosition.a == 0 && currentPosition.c == 0)) && ld2Var.k2()) {
                        this.g3.add(ld2Var);
                    }
                    if (currentPosition == null) {
                    }
                    if (currentPosition != null) {
                    }
                    this.h3.add(ld2Var);
                    if (currentPosition != null) {
                    }
                    this.i3.add(ld2Var);
                    avatarImage = ld2Var.getAvatarImage();
                    if (avatarImage != null) {
                    }
                }
                f = 0.0f;
                if (view.getTranslationY() != f) {
                }
                return drawChild;
            }
            ld2Var = null;
        }
        em1Var = null;
        boolean drawChild2 = super.drawChild(canvas, view, j);
        if (ld2Var == null) {
        }
        if (em1Var != null) {
        }
        float f32 = 0.0f;
        if (view.getTranslationY() != 0.0f) {
        }
        if (ld2Var != null) {
        }
        if (view.getTranslationY() != 0.0f) {
        }
        if (view.getTranslationY() != 0.0f) {
        }
        if (ld2Var != null) {
        }
        f = 0.0f;
        if (view.getTranslationY() != f) {
        }
        return drawChild2;
    }
}
