// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class u47 extends a89 {
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final ArrayList l3;
    public final ArrayList m3;
    public final /* synthetic */ j08 n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u47(j08 j08Var, Context context, x47 x47Var) {
        super(context, x47Var);
        this.n3 = j08Var;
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
    @Override // a89, android.view.ViewGroup, android.view.View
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
        i57 currentMessagesGroup;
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
        i57 i57Var = null;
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
                if (childAt instanceof nb2) {
                    nb2 nb2Var = (nb2) childAt;
                    i57 currentMessagesGroup2 = nb2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 == null || currentMessagesGroup2 != i57Var) {
                        f57 currentPosition = nb2Var.getCurrentPosition();
                        l47 backgroundDrawable = nb2Var.getBackgroundDrawable();
                        if ((backgroundDrawable.f || nb2Var.N2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                            int y = (int) nb2Var.getY();
                            canvas.save();
                            if (currentPosition == null) {
                                i10 = nb2Var.getMeasuredHeight();
                            } else {
                                int measuredHeight = nb2Var.getMeasuredHeight() + y;
                                long j = 0;
                                float f4 = 0.0f;
                                for (int i12 = 0; i12 < childCount; i12++) {
                                    View childAt2 = getChildAt(i12);
                                    if (childAt2 instanceof nb2) {
                                        nb2 nb2Var2 = (nb2) childAt2;
                                        if (nb2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                            l47 backgroundDrawable2 = nb2Var2.getBackgroundDrawable();
                                            int min = Math.min(y, (int) nb2Var2.getY());
                                            int max = Math.max(measuredHeight, nb2Var2.getMeasuredHeight() + ((int) nb2Var2.getY()));
                                            long j2 = backgroundDrawable2.l;
                                            if (j2 > j) {
                                                float x = nb2Var2.getX() + backgroundDrawable2.h;
                                                f4 = nb2Var2.getY() + backgroundDrawable2.i;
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
                            backgroundDrawable.a.setColor(eve.u0(eve.sd, this.r2));
                            backgroundDrawable.setBounds(0, y, getMeasuredWidth(), i13);
                            backgroundDrawable.draw(canvas);
                            canvas.restore();
                        }
                        i57Var = currentMessagesGroup2;
                    }
                } else if (childAt instanceof pl1) {
                    pl1 pl1Var = (pl1) childAt;
                    if (pl1Var.R()) {
                        canvas.save();
                        canvas.translate(pl1Var.getX(), pl1Var.getY() + pl1Var.getPaddingTop());
                        canvas.scale(pl1Var.getScaleX(), pl1Var.getScaleY(), pl1Var.getMeasuredWidth() / 2.0f, pl1Var.getMeasuredHeight() / 2.0f);
                        pl1Var.B(canvas, true);
                        pl1Var.H(canvas, true);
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
                    if (childAt3 instanceof nb2) {
                        nb2 nb2Var3 = (nb2) childAt3;
                        if (childAt3.getY() <= getHeight() && childAt3.getY() + childAt3.getHeight() >= f && nb2Var3.getVisibility() != i && nb2Var3.getVisibility() != 8 && (currentMessagesGroup = nb2Var3.getCurrentMessagesGroup()) != null) {
                            h57 h57Var = currentMessagesGroup.m;
                            if ((i14 != 0 || currentMessagesGroup.d.size() != z) && ((i14 != z || h57Var.i) && ((i14 != 0 || !nb2Var3.getMessageObject().Z) && (i14 != z || nb2Var3.getMessageObject().Z)))) {
                                boolean z2 = nb2Var3.lb;
                                if (i14 == i2) {
                                    if (!z2) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                        h57Var.a = 0;
                                        h57Var.b = 0;
                                        h57Var.c = 0;
                                        h57Var.d = 0;
                                        h57Var.l = false;
                                        h57Var.k = false;
                                        h57Var.m = nb2Var3;
                                        arrayList2.add(currentMessagesGroup);
                                    }
                                    h57Var.k = nb2Var3.Y2();
                                    h57Var.l = nb2Var3.X2();
                                    backgroundDrawableLeft = nb2Var3.getBackgroundDrawableLeft() + nb2Var3.getLeft();
                                    backgroundDrawableRight = nb2Var3.getBackgroundDrawableRight() + nb2Var3.getLeft();
                                    int backgroundDrawableTop = nb2Var3.getBackgroundDrawableTop() + nb2Var3.getPaddingTop() + nb2Var3.getTop();
                                    int backgroundDrawableBottom = nb2Var3.getBackgroundDrawableBottom() + nb2Var3.getPaddingTop() + nb2Var3.getTop();
                                    if ((nb2Var3.getCurrentPosition().l & i) == 0) {
                                        backgroundDrawableTop -= pm.M(10.0f);
                                    }
                                    i4 = backgroundDrawableTop;
                                    if ((nb2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = pm.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    i5 = backgroundDrawableBottom;
                                    if (nb2Var3.lb) {
                                        h57Var.m = nb2Var3;
                                    }
                                    i6 = h57Var.b;
                                    if (i6 != 0 || i4 < i6) {
                                        h57Var.b = i4;
                                    }
                                    i7 = h57Var.d;
                                    if (i7 != 0 || i5 > i7) {
                                        h57Var.d = i5;
                                    }
                                    i8 = h57Var.a;
                                    if (i8 != 0 || backgroundDrawableLeft < i8) {
                                        h57Var.a = backgroundDrawableLeft;
                                    }
                                    i9 = h57Var.c;
                                    if (i9 != 0 || backgroundDrawableRight > i9) {
                                        h57Var.c = backgroundDrawableRight;
                                    }
                                } else {
                                    if (z2) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                    }
                                    h57Var.k = nb2Var3.Y2();
                                    h57Var.l = nb2Var3.X2();
                                    backgroundDrawableLeft = nb2Var3.getBackgroundDrawableLeft() + nb2Var3.getLeft();
                                    backgroundDrawableRight = nb2Var3.getBackgroundDrawableRight() + nb2Var3.getLeft();
                                    int backgroundDrawableTop2 = nb2Var3.getBackgroundDrawableTop() + nb2Var3.getPaddingTop() + nb2Var3.getTop();
                                    int backgroundDrawableBottom2 = nb2Var3.getBackgroundDrawableBottom() + nb2Var3.getPaddingTop() + nb2Var3.getTop();
                                    if ((nb2Var3.getCurrentPosition().l & i) == 0) {
                                    }
                                    i4 = backgroundDrawableTop2;
                                    if ((nb2Var3.getCurrentPosition().l & 8) == 0) {
                                    }
                                    i5 = backgroundDrawableBottom2;
                                    if (nb2Var3.lb) {
                                    }
                                    i6 = h57Var.b;
                                    if (i6 != 0) {
                                    }
                                    h57Var.b = i4;
                                    i7 = h57Var.d;
                                    if (i7 != 0) {
                                    }
                                    h57Var.d = i5;
                                    i8 = h57Var.a;
                                    if (i8 != 0) {
                                    }
                                    h57Var.a = backgroundDrawableLeft;
                                    i9 = h57Var.c;
                                    if (i9 != 0) {
                                    }
                                    h57Var.c = backgroundDrawableRight;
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
                    i57 i57Var2 = (i57) arrayList2.get(i16);
                    h57 h57Var2 = i57Var2.m;
                    float a2 = h57Var2.m.a2(z);
                    float f5 = h57Var2.a + a2 + h57Var2.e;
                    float f6 = h57Var2.b + h57Var2.f;
                    float f7 = h57Var2.g + h57Var2.c + a2;
                    float f8 = h57Var2.d + h57Var2.h;
                    if (!h57Var2.j) {
                        f6 += h57Var2.m.getTranslationY();
                        f8 += h57Var2.m.getTranslationY();
                    }
                    boolean z3 = (h57Var2.m.getScaleX() == 1.0f && h57Var2.m.getScaleY() == 1.0f) ? false : z;
                    if (z3) {
                        canvas.save();
                        arrayList = arrayList2;
                        canvas.scale(h57Var2.m.getScaleX(), h57Var2.m.getScaleY(), op1.x(f7, f5, f2, f5), op1.x(f8, f6, f2, f6));
                    } else {
                        arrayList = arrayList2;
                    }
                    float f9 = f2;
                    float f10 = f6;
                    float f11 = f8;
                    h57Var2.m.K0(canvas, (int) f5, (int) f6, (int) f7, (int) f8, h57Var2.k, h57Var2.l, false, 0);
                    h57Var2.m = null;
                    h57Var2.o = i57Var2.c;
                    if (z3) {
                        canvas.restore();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt4 = getChildAt(i17);
                            if (childAt4 instanceof nb2) {
                                nb2 nb2Var4 = (nb2) childAt4;
                                if (nb2Var4.getCurrentMessagesGroup() == i57Var2) {
                                    int left = nb2Var4.getLeft();
                                    int top = nb2Var4.getTop();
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
                nb2 nb2Var5 = (nb2) arrayList3.get(i18);
                canvas.save();
                canvas.translate(nb2Var5.a2(false) + nb2Var5.getLeft(), nb2Var5.getY());
                nb2Var5.D1(nb2Var5.a() ? nb2Var5.getAlpha() : 1.0f, canvas, true);
                canvas.restore();
            }
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.j3;
        int size2 = arrayList4.size();
        if (size2 > 0) {
            for (int i19 = 0; i19 < size2; i19++) {
                nb2 nb2Var6 = (nb2) arrayList4.get(i19);
                float a22 = nb2Var6.a2(false) + nb2Var6.getLeft();
                float y2 = nb2Var6.getY();
                float alpha = nb2Var6.a() ? nb2Var6.getAlpha() : 1.0f;
                canvas.save();
                canvas.translate(a22, y2);
                nb2Var6.setInvalidatesParent(true);
                nb2Var6.j1(canvas, alpha);
                nb2Var6.setInvalidatesParent(false);
                canvas.restore();
            }
            arrayList4.clear();
        }
        ArrayList arrayList5 = this.k3;
        int size3 = arrayList5.size();
        if (size3 > 0) {
            for (int i20 = 0; i20 < size3; i20++) {
                nb2 nb2Var7 = (nb2) arrayList5.get(i20);
                boolean z4 = nb2Var7.getCurrentPosition() != null && (nb2Var7.getCurrentPosition().l & 1) == 0;
                float alpha2 = nb2Var7.a() ? nb2Var7.getAlpha() : 1.0f;
                float a23 = nb2Var7.a2(false) + nb2Var7.getLeft();
                float y3 = nb2Var7.getY();
                canvas.save();
                i57 currentMessagesGroup3 = nb2Var7.getCurrentMessagesGroup();
                if (currentMessagesGroup3 != null) {
                    h57 h57Var3 = currentMessagesGroup3.m;
                    if (h57Var3.j) {
                        float a24 = nb2Var7.a2(true);
                        float f12 = h57Var3.a + a24 + h57Var3.e;
                        float f13 = h57Var3.b + h57Var3.f;
                        float f14 = h57Var3.c + a24 + h57Var3.g;
                        float f15 = h57Var3.d + h57Var3.h;
                        if (!h57Var3.j) {
                            f13 += nb2Var7.getTranslationY();
                            f15 += nb2Var7.getTranslationY();
                        }
                        canvas.clipRect(f12 + pm.M(8.0f), f13 + pm.M(8.0f), f14 - pm.M(8.0f), f15 - pm.M(8.0f));
                    }
                }
                if (nb2Var7.getTransitionParams().w0) {
                    canvas.translate(a23, y3);
                    nb2Var7.setInvalidatesParent(true);
                    nb2Var7.R0(alpha2, canvas, z4);
                    nb2Var7.setInvalidatesParent(false);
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
                nb2 nb2Var8 = (nb2) arrayList6.get(i21);
                if (nb2Var8.getCurrentPosition() == null || (nb2Var8.getCurrentPosition().l & 1) != 0) {
                    float alpha3 = nb2Var8.a() ? nb2Var8.getAlpha() : 1.0f;
                    float a25 = nb2Var8.a2(false) + nb2Var8.getLeft();
                    float y4 = nb2Var8.getY();
                    canvas.save();
                    i57 currentMessagesGroup4 = nb2Var8.getCurrentMessagesGroup();
                    if (currentMessagesGroup4 != null) {
                        h57 h57Var4 = currentMessagesGroup4.m;
                        if (h57Var4.j) {
                            float a26 = nb2Var8.a2(true);
                            float f16 = h57Var4.a + a26 + h57Var4.e;
                            float f17 = h57Var4.b + h57Var4.f;
                            float f18 = h57Var4.c + a26 + h57Var4.g;
                            float f19 = h57Var4.d + h57Var4.h;
                            if (!h57Var4.j) {
                                f17 += nb2Var8.getTranslationY();
                                f19 += nb2Var8.getTranslationY();
                            }
                            canvas.clipRect(f16 + pm.M(f3), f17 + pm.M(f3), f18 - pm.M(f3), f19 - pm.M(f3));
                        }
                    }
                    if (nb2Var8.getTransitionParams().w0) {
                        canvas.translate(a25, y4);
                        nb2Var8.setInvalidatesParent(true);
                        nb2Var8.s1(canvas, alpha3, null);
                        nb2Var8.W0(canvas, alpha3);
                        nb2Var8.setInvalidatesParent(false);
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
    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        pl1 pl1Var;
        float f;
        ImageReceiver avatarImage;
        float f2;
        boolean z;
        int i;
        int b;
        int b2;
        int i2;
        j08 j08Var = this.n3;
        i57 i57Var = j08Var.y0;
        nb2 nb2Var = null;
        if (view instanceof nb2) {
            nb2Var = (nb2) view;
            pl1Var = null;
        } else {
            pl1Var = view instanceof pl1 ? (pl1) view : null;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (nb2Var != null && nb2Var.v2()) {
            canvas.save();
            canvas.translate(nb2Var.getX(), nb2Var.getY() + nb2Var.getPaddingTop());
            nb2Var.k1(canvas);
            canvas.restore();
        } else if (pl1Var != null) {
            canvas.save();
            canvas.translate(pl1Var.getX(), pl1Var.getY());
            pl1Var.G(canvas);
            canvas.restore();
        }
        float f3 = 0.0f;
        if (view.getTranslationY() != 0.0f) {
            canvas.save();
            canvas.translate(0.0f, view.getTranslationY());
        }
        if (nb2Var != null) {
            nb2Var.T0(canvas);
        }
        if (view.getTranslationY() != 0.0f) {
            canvas.restore();
        }
        if (view.getTranslationY() != 0.0f) {
            canvas.save();
            canvas.translate(0.0f, view.getTranslationY());
        }
        if (nb2Var != null) {
            nb2Var.getMessageObject();
            f57 currentPosition = nb2Var.getCurrentPosition();
            if (currentPosition != null) {
                if (!currentPosition.h) {
                    if (currentPosition.a == 0) {
                    }
                    if (currentPosition == null || nb2Var.getTransitionParams().D0 || nb2Var.getTransitionParams().x0) {
                        if (currentPosition != null || (currentPosition.l & nb2Var.y()) != 0) {
                            this.k3.add(nb2Var);
                        }
                        if (currentPosition != null) {
                            int i3 = currentPosition.l;
                            if ((i3 & 8) != 0) {
                            }
                        }
                        this.l3.add(nb2Var);
                    }
                    avatarImage = nb2Var.getAvatarImage();
                    if (avatarImage != null) {
                        boolean z2 = this.Z1 || (i57Var != null && i57Var.m.j);
                        int top = z2 ? view.getTop() : (int) view.getY();
                        if (!nb2Var.k() || (b2 = j08Var.w0.W(view).b()) < 0) {
                            f2 = 0.0f;
                            z = true;
                        } else {
                            if (i57Var == null || currentPosition == null) {
                                f2 = 0.0f;
                                z = true;
                                i2 = b2 - 1;
                            } else {
                                int indexOf = i57Var.e.indexOf(currentPosition);
                                int size = i57Var.e.size();
                                z = true;
                                if ((currentPosition.l & 8) == 0) {
                                    i2 = b2 - 1;
                                    int i4 = indexOf + 1;
                                    while (i4 < size) {
                                        f2 = f3;
                                        if (((f57) i57Var.e.get(i4)).c > currentPosition.d) {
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
                        float checkBoxTranslation = nb2Var.getCheckBoxTranslation() + nb2Var.getSlidingOffsetX();
                        int top2 = (int) ((z2 ? view.getTop() : view.getY()) + nb2Var.getLayoutHeight() + nb2Var.getTransitionParams().j0);
                        int measuredHeight = getMeasuredHeight() - getPaddingBottom();
                        boolean z3 = ((nb2Var.q1 || nb2Var.r1) && checkBoxTranslation == f2) ? z : false;
                        if (nb2Var.Z2() || nb2Var.getTransitionParams().n2) {
                            if (nb2Var.getTransitionParams().n2) {
                                float f4 = nb2Var.getTransitionParams().N1;
                                if (!nb2Var.Z2()) {
                                    f4 = 1.0f - f4;
                                }
                                top2 = (int) vd4.A(1.0f, f4, Math.min(top2, measuredHeight), top2 * f4);
                            }
                        } else if (top2 > measuredHeight) {
                            top2 = measuredHeight;
                        }
                        if (!z2 && view.getTranslationY() != f2) {
                            canvas.restore();
                        }
                        if (nb2Var.g() && (b = W(view).b()) >= 0) {
                            int i5 = 0;
                            while (i5 < 20) {
                                i5++;
                                if (i57Var != null && currentPosition != null) {
                                    int indexOf2 = i57Var.e.indexOf(currentPosition);
                                    if (indexOf2 < 0) {
                                        break;
                                    }
                                    i57Var.e.size();
                                    if ((currentPosition.l & 4) == 0) {
                                        b++;
                                        int i6 = indexOf2 - 1;
                                        while (i6 >= 0) {
                                            i = top2;
                                            if (((f57) i57Var.e.get(i6)).d < currentPosition.c) {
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
                                z89 N = N(b);
                                if (N == null) {
                                    break;
                                }
                                View view2 = N.a;
                                top = view2.getTop();
                                if (!(view2 instanceof nb2)) {
                                    break;
                                }
                                nb2Var = (nb2) view2;
                                float checkBoxTranslation2 = nb2Var.getCheckBoxTranslation() + nb2Var.getSlidingOffsetX();
                                if (z3 && checkBoxTranslation2 > f2) {
                                    checkBoxTranslation = checkBoxTranslation2;
                                }
                                if (!nb2Var.g()) {
                                    break;
                                }
                                top2 = i;
                            }
                        }
                        i = top2;
                        int M = i - pm.M(42.0f) < top ? pm.M(42.0f) + top : i;
                        if (!nb2Var.k()) {
                            int bottom = z2 ? nb2Var.getBottom() : (int) (nb2Var.getY() + nb2Var.getMeasuredHeight() + nb2Var.getTransitionParams().j0);
                            if (M > bottom) {
                                M = bottom;
                            }
                        }
                        canvas.save();
                        if (checkBoxTranslation != f2) {
                            canvas.translate(checkBoxTranslation, f2);
                        }
                        if (nb2Var.getCurrentMessagesGroup() != null && nb2Var.getCurrentMessagesGroup().m.j) {
                            M = (int) (M - nb2Var.getTranslationY());
                        }
                        avatarImage.P0 = M - pm.M(40.0f);
                        if (nb2Var.a()) {
                            avatarImage.setAlpha(nb2Var.getAlpha());
                            canvas.scale(nb2Var.getScaleX(), nb2Var.getScaleY(), nb2Var.getPivotX() + nb2Var.getX(), nb2Var.getY() + (nb2Var.getHeight() >> 1));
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
                this.i3.add(nb2Var);
            }
            if ((currentPosition == null || (currentPosition.a == 0 && currentPosition.c == 0)) && nb2Var.u2()) {
                this.j3.add(nb2Var);
            }
            if (currentPosition == null) {
            }
            if (currentPosition != null) {
            }
            this.k3.add(nb2Var);
            if (currentPosition != null) {
            }
            this.l3.add(nb2Var);
            avatarImage = nb2Var.getAvatarImage();
            if (avatarImage != null) {
            }
        }
        f = 0.0f;
        if (view.getTranslationY() != f) {
        }
        return drawChild;
    }
}
