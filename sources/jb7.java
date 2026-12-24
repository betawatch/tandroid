// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class jb7 extends bi9 {
    public final ArrayList f3;
    public final ArrayList g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final /* synthetic */ c78 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb7(c78 c78Var, Context context, nb7 nb7Var) {
        super(context, nb7Var);
        this.k3 = c78Var;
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
    @Override // bi9, android.view.ViewGroup, android.view.View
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
        ac7 currentMessagesGroup;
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
        ac7 ac7Var = null;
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
                if (childAt instanceof yd2) {
                    yd2 yd2Var = (yd2) childAt;
                    ac7 currentMessagesGroup2 = yd2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 == null || currentMessagesGroup2 != ac7Var) {
                        xb7 currentPosition = yd2Var.getCurrentPosition();
                        wa7 backgroundDrawable = yd2Var.getBackgroundDrawable();
                        if ((backgroundDrawable.f || yd2Var.K2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                            int y = (int) yd2Var.getY();
                            canvas.save();
                            if (currentPosition == null) {
                                i10 = yd2Var.getMeasuredHeight();
                            } else {
                                int measuredHeight = yd2Var.getMeasuredHeight() + y;
                                long j = 0;
                                float f4 = 0.0f;
                                for (int i12 = 0; i12 < childCount; i12++) {
                                    View childAt2 = getChildAt(i12);
                                    if (childAt2 instanceof yd2) {
                                        yd2 yd2Var2 = (yd2) childAt2;
                                        if (yd2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                            wa7 backgroundDrawable2 = yd2Var2.getBackgroundDrawable();
                                            int min = Math.min(y, (int) yd2Var2.getY());
                                            int max = Math.max(measuredHeight, yd2Var2.getMeasuredHeight() + ((int) yd2Var2.getY()));
                                            long j2 = backgroundDrawable2.l;
                                            if (j2 > j) {
                                                float x = yd2Var2.getX() + backgroundDrawable2.h;
                                                f4 = yd2Var2.getY() + backgroundDrawable2.i;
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
                            backgroundDrawable.a.setColor(p0c.u0(p0c.sd, this.o2));
                            backgroundDrawable.setBounds(0, y, getMeasuredWidth(), i13);
                            backgroundDrawable.draw(canvas);
                            canvas.restore();
                        }
                        ac7Var = currentMessagesGroup2;
                    }
                } else if (childAt instanceof im1) {
                    im1 im1Var = (im1) childAt;
                    if (im1Var.V()) {
                        canvas.save();
                        canvas.translate(im1Var.getX(), im1Var.getY() + im1Var.getPaddingTop());
                        canvas.scale(im1Var.getScaleX(), im1Var.getScaleY(), im1Var.getMeasuredWidth() / 2.0f, im1Var.getMeasuredHeight() / 2.0f);
                        im1Var.F(canvas, true);
                        im1Var.L(canvas, true);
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
                    if (childAt3 instanceof yd2) {
                        yd2 yd2Var3 = (yd2) childAt3;
                        if (childAt3.getY() <= getHeight() && childAt3.getY() + childAt3.getHeight() >= f && yd2Var3.getVisibility() != i && yd2Var3.getVisibility() != 8 && (currentMessagesGroup = yd2Var3.getCurrentMessagesGroup()) != null) {
                            zb7 zb7Var = currentMessagesGroup.m;
                            if ((i14 != 0 || currentMessagesGroup.d.size() != z) && ((i14 != z || zb7Var.i) && ((i14 != 0 || !yd2Var3.getMessageObject().Z) && (i14 != z || yd2Var3.getMessageObject().Z)))) {
                                boolean z2 = yd2Var3.Ra;
                                if (i14 == i2) {
                                    if (!z2) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                        zb7Var.a = 0;
                                        zb7Var.b = 0;
                                        zb7Var.c = 0;
                                        zb7Var.d = 0;
                                        zb7Var.l = false;
                                        zb7Var.k = false;
                                        zb7Var.m = yd2Var3;
                                        arrayList2.add(currentMessagesGroup);
                                    }
                                    zb7Var.k = yd2Var3.V2();
                                    zb7Var.l = yd2Var3.U2();
                                    backgroundDrawableLeft = yd2Var3.getBackgroundDrawableLeft() + yd2Var3.getLeft();
                                    backgroundDrawableRight = yd2Var3.getBackgroundDrawableRight() + yd2Var3.getLeft();
                                    int backgroundDrawableTop = yd2Var3.getBackgroundDrawableTop() + yd2Var3.getPaddingTop() + yd2Var3.getTop();
                                    int backgroundDrawableBottom = yd2Var3.getBackgroundDrawableBottom() + yd2Var3.getPaddingTop() + yd2Var3.getTop();
                                    if ((yd2Var3.getCurrentPosition().l & i) == 0) {
                                        backgroundDrawableTop -= bm.M(10.0f);
                                    }
                                    i4 = backgroundDrawableTop;
                                    if ((yd2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = bm.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    i5 = backgroundDrawableBottom;
                                    if (yd2Var3.Ra) {
                                        zb7Var.m = yd2Var3;
                                    }
                                    i6 = zb7Var.b;
                                    if (i6 != 0 || i4 < i6) {
                                        zb7Var.b = i4;
                                    }
                                    i7 = zb7Var.d;
                                    if (i7 != 0 || i5 > i7) {
                                        zb7Var.d = i5;
                                    }
                                    i8 = zb7Var.a;
                                    if (i8 != 0 || backgroundDrawableLeft < i8) {
                                        zb7Var.a = backgroundDrawableLeft;
                                    }
                                    i9 = zb7Var.c;
                                    if (i9 != 0 || backgroundDrawableRight > i9) {
                                        zb7Var.c = backgroundDrawableRight;
                                    }
                                } else {
                                    if (z2) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                    }
                                    zb7Var.k = yd2Var3.V2();
                                    zb7Var.l = yd2Var3.U2();
                                    backgroundDrawableLeft = yd2Var3.getBackgroundDrawableLeft() + yd2Var3.getLeft();
                                    backgroundDrawableRight = yd2Var3.getBackgroundDrawableRight() + yd2Var3.getLeft();
                                    int backgroundDrawableTop2 = yd2Var3.getBackgroundDrawableTop() + yd2Var3.getPaddingTop() + yd2Var3.getTop();
                                    int backgroundDrawableBottom2 = yd2Var3.getBackgroundDrawableBottom() + yd2Var3.getPaddingTop() + yd2Var3.getTop();
                                    if ((yd2Var3.getCurrentPosition().l & i) == 0) {
                                    }
                                    i4 = backgroundDrawableTop2;
                                    if ((yd2Var3.getCurrentPosition().l & 8) == 0) {
                                    }
                                    i5 = backgroundDrawableBottom2;
                                    if (yd2Var3.Ra) {
                                    }
                                    i6 = zb7Var.b;
                                    if (i6 != 0) {
                                    }
                                    zb7Var.b = i4;
                                    i7 = zb7Var.d;
                                    if (i7 != 0) {
                                    }
                                    zb7Var.d = i5;
                                    i8 = zb7Var.a;
                                    if (i8 != 0) {
                                    }
                                    zb7Var.a = backgroundDrawableLeft;
                                    i9 = zb7Var.c;
                                    if (i9 != 0) {
                                    }
                                    zb7Var.c = backgroundDrawableRight;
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
                    ac7 ac7Var2 = (ac7) arrayList2.get(i16);
                    zb7 zb7Var2 = ac7Var2.m;
                    float W1 = zb7Var2.m.W1(z);
                    float f5 = zb7Var2.a + W1 + zb7Var2.e;
                    float f6 = zb7Var2.b + zb7Var2.f;
                    float f7 = zb7Var2.g + zb7Var2.c + W1;
                    float f8 = zb7Var2.d + zb7Var2.h;
                    if (!zb7Var2.j) {
                        f6 += zb7Var2.m.getTranslationY();
                        f8 += zb7Var2.m.getTranslationY();
                    }
                    boolean z3 = (zb7Var2.m.getScaleX() == 1.0f && zb7Var2.m.getScaleY() == 1.0f) ? false : z;
                    if (z3) {
                        canvas.save();
                        arrayList = arrayList2;
                        canvas.scale(zb7Var2.m.getScaleX(), zb7Var2.m.getScaleY(), xr1.y(f7, f5, f2, f5), xr1.y(f8, f6, f2, f6));
                    } else {
                        arrayList = arrayList2;
                    }
                    float f9 = f2;
                    float f10 = f6;
                    float f11 = f8;
                    zb7Var2.m.K0(canvas, (int) f5, (int) f6, (int) f7, (int) f8, zb7Var2.k, zb7Var2.l, false, 0);
                    zb7Var2.m = null;
                    zb7Var2.o = ac7Var2.c;
                    if (z3) {
                        canvas.restore();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt4 = getChildAt(i17);
                            if (childAt4 instanceof yd2) {
                                yd2 yd2Var4 = (yd2) childAt4;
                                if (yd2Var4.getCurrentMessagesGroup() == ac7Var2) {
                                    int left = yd2Var4.getLeft();
                                    int top = yd2Var4.getTop();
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
                yd2 yd2Var5 = (yd2) arrayList3.get(i18);
                canvas.save();
                canvas.translate(yd2Var5.W1(false) + yd2Var5.getLeft(), yd2Var5.getY());
                yd2Var5.z1(yd2Var5.a() ? yd2Var5.getAlpha() : 1.0f, canvas, true);
                canvas.restore();
            }
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.g3;
        int size2 = arrayList4.size();
        if (size2 > 0) {
            for (int i19 = 0; i19 < size2; i19++) {
                yd2 yd2Var6 = (yd2) arrayList4.get(i19);
                float W12 = yd2Var6.W1(false) + yd2Var6.getLeft();
                float y2 = yd2Var6.getY();
                float alpha = yd2Var6.a() ? yd2Var6.getAlpha() : 1.0f;
                canvas.save();
                canvas.translate(W12, y2);
                yd2Var6.setInvalidatesParent(true);
                yd2Var6.h1(canvas, alpha);
                yd2Var6.setInvalidatesParent(false);
                canvas.restore();
            }
            arrayList4.clear();
        }
        ArrayList arrayList5 = this.h3;
        int size3 = arrayList5.size();
        if (size3 > 0) {
            for (int i20 = 0; i20 < size3; i20++) {
                yd2 yd2Var7 = (yd2) arrayList5.get(i20);
                boolean z4 = yd2Var7.getCurrentPosition() != null && (yd2Var7.getCurrentPosition().l & 1) == 0;
                float alpha2 = yd2Var7.a() ? yd2Var7.getAlpha() : 1.0f;
                float W13 = yd2Var7.W1(false) + yd2Var7.getLeft();
                float y3 = yd2Var7.getY();
                canvas.save();
                ac7 currentMessagesGroup3 = yd2Var7.getCurrentMessagesGroup();
                if (currentMessagesGroup3 != null) {
                    zb7 zb7Var3 = currentMessagesGroup3.m;
                    if (zb7Var3.j) {
                        float W14 = yd2Var7.W1(true);
                        float f12 = zb7Var3.a + W14 + zb7Var3.e;
                        float f13 = zb7Var3.b + zb7Var3.f;
                        float f14 = zb7Var3.c + W14 + zb7Var3.g;
                        float f15 = zb7Var3.d + zb7Var3.h;
                        if (!zb7Var3.j) {
                            f13 += yd2Var7.getTranslationY();
                            f15 += yd2Var7.getTranslationY();
                        }
                        canvas.clipRect(f12 + bm.M(8.0f), f13 + bm.M(8.0f), f14 - bm.M(8.0f), f15 - bm.M(8.0f));
                    }
                }
                if (yd2Var7.getTransitionParams().w0) {
                    canvas.translate(W13, y3);
                    yd2Var7.setInvalidatesParent(true);
                    yd2Var7.Q0(alpha2, canvas, z4);
                    yd2Var7.setInvalidatesParent(false);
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
                yd2 yd2Var8 = (yd2) arrayList6.get(i21);
                if (yd2Var8.getCurrentPosition() == null || (yd2Var8.getCurrentPosition().l & 1) != 0) {
                    float alpha3 = yd2Var8.a() ? yd2Var8.getAlpha() : 1.0f;
                    float W15 = yd2Var8.W1(false) + yd2Var8.getLeft();
                    float y4 = yd2Var8.getY();
                    canvas.save();
                    ac7 currentMessagesGroup4 = yd2Var8.getCurrentMessagesGroup();
                    if (currentMessagesGroup4 != null) {
                        zb7 zb7Var4 = currentMessagesGroup4.m;
                        if (zb7Var4.j) {
                            float W16 = yd2Var8.W1(true);
                            float f16 = zb7Var4.a + W16 + zb7Var4.e;
                            float f17 = zb7Var4.b + zb7Var4.f;
                            float f18 = zb7Var4.c + W16 + zb7Var4.g;
                            float f19 = zb7Var4.d + zb7Var4.h;
                            if (!zb7Var4.j) {
                                f17 += yd2Var8.getTranslationY();
                                f19 += yd2Var8.getTranslationY();
                            }
                            canvas.clipRect(f16 + bm.M(f3), f17 + bm.M(f3), f18 - bm.M(f3), f19 - bm.M(f3));
                        }
                    }
                    if (yd2Var8.getTransitionParams().w0) {
                        canvas.translate(W15, y4);
                        yd2Var8.setInvalidatesParent(true);
                        yd2Var8.q1(canvas, alpha3, null);
                        yd2Var8.V0(canvas, alpha3);
                        yd2Var8.setInvalidatesParent(false);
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
    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        im1 im1Var;
        float f;
        ImageReceiver avatarImage;
        float f2;
        boolean z;
        int i;
        int b;
        int b2;
        int i2;
        c78 c78Var = this.k3;
        ac7 ac7Var = c78Var.v0;
        yd2 yd2Var = null;
        if (view instanceof yd2) {
            yd2Var = (yd2) view;
            im1Var = null;
        } else {
            im1Var = view instanceof im1 ? (im1) view : null;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (yd2Var != null && yd2Var.s2()) {
            canvas.save();
            canvas.translate(yd2Var.getX(), yd2Var.getY() + yd2Var.getPaddingTop());
            yd2Var.i1(canvas);
            canvas.restore();
        } else if (im1Var != null) {
            canvas.save();
            canvas.translate(im1Var.getX(), im1Var.getY());
            im1Var.K(canvas);
            canvas.restore();
        }
        float f3 = 0.0f;
        if (view.getTranslationY() != 0.0f) {
            canvas.save();
            canvas.translate(0.0f, view.getTranslationY());
        }
        if (yd2Var != null) {
            yd2Var.S0(canvas);
        }
        if (view.getTranslationY() != 0.0f) {
            canvas.restore();
        }
        if (view.getTranslationY() != 0.0f) {
            canvas.save();
            canvas.translate(0.0f, view.getTranslationY());
        }
        if (yd2Var != null) {
            yd2Var.getMessageObject();
            xb7 currentPosition = yd2Var.getCurrentPosition();
            if (currentPosition != null) {
                if (!currentPosition.h) {
                    if (currentPosition.a == 0) {
                    }
                    if (currentPosition == null || yd2Var.getTransitionParams().D0 || yd2Var.getTransitionParams().x0) {
                        if (currentPosition != null || (currentPosition.l & yd2Var.B()) != 0) {
                            this.h3.add(yd2Var);
                        }
                        if (currentPosition != null) {
                            int i3 = currentPosition.l;
                            if ((i3 & 8) != 0) {
                            }
                        }
                        this.i3.add(yd2Var);
                    }
                    avatarImage = yd2Var.getAvatarImage();
                    if (avatarImage != null) {
                        boolean z2 = this.W1 || (ac7Var != null && ac7Var.m.j);
                        int top = z2 ? view.getTop() : (int) view.getY();
                        if (!yd2Var.l() || (b2 = c78Var.t0.W(view).b()) < 0) {
                            f2 = 0.0f;
                            z = true;
                        } else {
                            if (ac7Var == null || currentPosition == null) {
                                f2 = 0.0f;
                                z = true;
                                i2 = b2 - 1;
                            } else {
                                int indexOf = ac7Var.e.indexOf(currentPosition);
                                int size = ac7Var.e.size();
                                z = true;
                                if ((currentPosition.l & 8) == 0) {
                                    i2 = b2 - 1;
                                    int i4 = indexOf + 1;
                                    while (i4 < size) {
                                        f2 = f3;
                                        if (((xb7) ac7Var.e.get(i4)).c > currentPosition.d) {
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
                        float checkBoxTranslation = yd2Var.getCheckBoxTranslation() + yd2Var.getSlidingOffsetX();
                        int top2 = (int) ((z2 ? view.getTop() : view.getY()) + yd2Var.getLayoutHeight() + yd2Var.getTransitionParams().j0);
                        int measuredHeight = getMeasuredHeight() - getPaddingBottom();
                        boolean z3 = ((yd2Var.n1 || yd2Var.o1) && checkBoxTranslation == f2) ? z : false;
                        if (yd2Var.W2() || yd2Var.getTransitionParams().l2) {
                            if (yd2Var.getTransitionParams().l2) {
                                float f4 = yd2Var.getTransitionParams().L1;
                                if (!yd2Var.W2()) {
                                    f4 = 1.0f - f4;
                                }
                                top2 = (int) ho4.z(1.0f, f4, Math.min(top2, measuredHeight), top2 * f4);
                            }
                        } else if (top2 > measuredHeight) {
                            top2 = measuredHeight;
                        }
                        if (!z2 && view.getTranslationY() != f2) {
                            canvas.restore();
                        }
                        if (yd2Var.i() && (b = W(view).b()) >= 0) {
                            int i5 = 0;
                            while (i5 < 20) {
                                i5++;
                                if (ac7Var != null && currentPosition != null) {
                                    int indexOf2 = ac7Var.e.indexOf(currentPosition);
                                    if (indexOf2 < 0) {
                                        break;
                                    }
                                    ac7Var.e.size();
                                    if ((currentPosition.l & 4) == 0) {
                                        b++;
                                        int i6 = indexOf2 - 1;
                                        while (i6 >= 0) {
                                            i = top2;
                                            if (((xb7) ac7Var.e.get(i6)).d < currentPosition.c) {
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
                                cj9 N = N(b);
                                if (N == null) {
                                    break;
                                }
                                View view2 = N.a;
                                top = view2.getTop();
                                if (!(view2 instanceof yd2)) {
                                    break;
                                }
                                yd2Var = (yd2) view2;
                                float checkBoxTranslation2 = yd2Var.getCheckBoxTranslation() + yd2Var.getSlidingOffsetX();
                                if (z3 && checkBoxTranslation2 > f2) {
                                    checkBoxTranslation = checkBoxTranslation2;
                                }
                                if (!yd2Var.i()) {
                                    break;
                                }
                                top2 = i;
                            }
                        }
                        i = top2;
                        int M = i - bm.M(42.0f) < top ? bm.M(42.0f) + top : i;
                        if (!yd2Var.l()) {
                            int bottom = z2 ? yd2Var.getBottom() : (int) (yd2Var.getY() + yd2Var.getMeasuredHeight() + yd2Var.getTransitionParams().j0);
                            if (M > bottom) {
                                M = bottom;
                            }
                        }
                        canvas.save();
                        if (checkBoxTranslation != f2) {
                            canvas.translate(checkBoxTranslation, f2);
                        }
                        if (yd2Var.getCurrentMessagesGroup() != null && yd2Var.getCurrentMessagesGroup().m.j) {
                            M = (int) (M - yd2Var.getTranslationY());
                        }
                        avatarImage.M0 = M - bm.M(40.0f);
                        if (yd2Var.a()) {
                            avatarImage.setAlpha(yd2Var.getAlpha());
                            canvas.scale(yd2Var.getScaleX(), yd2Var.getScaleY(), yd2Var.getPivotX() + yd2Var.getX(), yd2Var.getY() + (yd2Var.getHeight() >> 1));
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
                this.f3.add(yd2Var);
            }
            if ((currentPosition == null || (currentPosition.a == 0 && currentPosition.c == 0)) && yd2Var.r2()) {
                this.g3.add(yd2Var);
            }
            if (currentPosition == null) {
            }
            if (currentPosition != null) {
            }
            this.h3.add(yd2Var);
            if (currentPosition != null) {
            }
            this.i3.add(yd2Var);
            avatarImage = yd2Var.getAvatarImage();
            if (avatarImage != null) {
            }
        }
        f = 0.0f;
        if (view.getTranslationY() != f) {
        }
        return drawChild;
    }
}
