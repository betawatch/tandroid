// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class s97 extends hf9 {
    public final ArrayList g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final /* synthetic */ o48 l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s97(o48 o48Var, Context context, x97 x97Var) {
        super(context, x97Var);
        this.l3 = o48Var;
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
    @Override // hf9, android.view.ViewGroup, android.view.View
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
        ka7 currentMessagesGroup;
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
        ka7 ka7Var = null;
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
                if (childAt instanceof vd2) {
                    vd2 vd2Var = (vd2) childAt;
                    ka7 currentMessagesGroup2 = vd2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 == null || currentMessagesGroup2 != ka7Var) {
                        ha7 currentPosition = vd2Var.getCurrentPosition();
                        f97 backgroundDrawable = vd2Var.getBackgroundDrawable();
                        if ((backgroundDrawable.f || vd2Var.z2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                            int y = (int) vd2Var.getY();
                            canvas.save();
                            if (currentPosition == null) {
                                i10 = vd2Var.getMeasuredHeight();
                            } else {
                                int measuredHeight = vd2Var.getMeasuredHeight() + y;
                                long j = 0;
                                float f4 = 0.0f;
                                for (int i12 = 0; i12 < childCount; i12++) {
                                    View childAt2 = getChildAt(i12);
                                    if (childAt2 instanceof vd2) {
                                        vd2 vd2Var2 = (vd2) childAt2;
                                        if (vd2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                            f97 backgroundDrawable2 = vd2Var2.getBackgroundDrawable();
                                            int min = Math.min(y, (int) vd2Var2.getY());
                                            int max = Math.max(measuredHeight, vd2Var2.getMeasuredHeight() + ((int) vd2Var2.getY()));
                                            long j2 = backgroundDrawable2.l;
                                            if (j2 > j) {
                                                float x = vd2Var2.getX() + backgroundDrawable2.h;
                                                f4 = vd2Var2.getY() + backgroundDrawable2.i;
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
                            backgroundDrawable.a.setColor(nwb.w0(nwb.yd, this.o2));
                            backgroundDrawable.setBounds(0, y, getMeasuredWidth(), i13);
                            backgroundDrawable.draw(canvas);
                            canvas.restore();
                        }
                        ka7Var = currentMessagesGroup2;
                    }
                } else if (childAt instanceof pm1) {
                    pm1 pm1Var = (pm1) childAt;
                    if (pm1Var.Q()) {
                        canvas.save();
                        canvas.translate(pm1Var.getX(), pm1Var.getY() + pm1Var.getPaddingTop());
                        canvas.scale(pm1Var.getScaleX(), pm1Var.getScaleY(), pm1Var.getMeasuredWidth() / 2.0f, pm1Var.getMeasuredHeight() / 2.0f);
                        pm1Var.F(canvas, true);
                        pm1Var.I(canvas, true);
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
                    if (childAt3 instanceof vd2) {
                        vd2 vd2Var3 = (vd2) childAt3;
                        if (childAt3.getY() <= getHeight() && childAt3.getY() + childAt3.getHeight() >= f && vd2Var3.getVisibility() != i && vd2Var3.getVisibility() != 8 && (currentMessagesGroup = vd2Var3.getCurrentMessagesGroup()) != null) {
                            ja7 ja7Var = currentMessagesGroup.m;
                            if ((i14 != 0 || currentMessagesGroup.d.size() != z) && ((i14 != z || ja7Var.i) && ((i14 != 0 || !vd2Var3.getMessageObject().Z) && (i14 != z || vd2Var3.getMessageObject().Z)))) {
                                boolean z2 = vd2Var3.Oa;
                                if (i14 == i2) {
                                    if (!z2) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                        ja7Var.a = 0;
                                        ja7Var.b = 0;
                                        ja7Var.c = 0;
                                        ja7Var.d = 0;
                                        ja7Var.l = false;
                                        ja7Var.k = false;
                                        ja7Var.m = vd2Var3;
                                        arrayList2.add(currentMessagesGroup);
                                    }
                                    ja7Var.k = vd2Var3.J2();
                                    ja7Var.l = vd2Var3.I2();
                                    backgroundDrawableLeft = vd2Var3.getBackgroundDrawableLeft() + vd2Var3.getLeft();
                                    backgroundDrawableRight = vd2Var3.getBackgroundDrawableRight() + vd2Var3.getLeft();
                                    int backgroundDrawableTop = vd2Var3.getBackgroundDrawableTop() + vd2Var3.getPaddingTop() + vd2Var3.getTop();
                                    int backgroundDrawableBottom = vd2Var3.getBackgroundDrawableBottom() + vd2Var3.getPaddingTop() + vd2Var3.getTop();
                                    if ((vd2Var3.getCurrentPosition().l & i) == 0) {
                                        backgroundDrawableTop -= bm.M(10.0f);
                                    }
                                    i4 = backgroundDrawableTop;
                                    if ((vd2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = bm.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    i5 = backgroundDrawableBottom;
                                    if (vd2Var3.Oa) {
                                        ja7Var.m = vd2Var3;
                                    }
                                    i6 = ja7Var.b;
                                    if (i6 != 0 || i4 < i6) {
                                        ja7Var.b = i4;
                                    }
                                    i7 = ja7Var.d;
                                    if (i7 != 0 || i5 > i7) {
                                        ja7Var.d = i5;
                                    }
                                    i8 = ja7Var.a;
                                    if (i8 != 0 || backgroundDrawableLeft < i8) {
                                        ja7Var.a = backgroundDrawableLeft;
                                    }
                                    i9 = ja7Var.c;
                                    if (i9 != 0 || backgroundDrawableRight > i9) {
                                        ja7Var.c = backgroundDrawableRight;
                                    }
                                } else {
                                    if (z2) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                    }
                                    ja7Var.k = vd2Var3.J2();
                                    ja7Var.l = vd2Var3.I2();
                                    backgroundDrawableLeft = vd2Var3.getBackgroundDrawableLeft() + vd2Var3.getLeft();
                                    backgroundDrawableRight = vd2Var3.getBackgroundDrawableRight() + vd2Var3.getLeft();
                                    int backgroundDrawableTop2 = vd2Var3.getBackgroundDrawableTop() + vd2Var3.getPaddingTop() + vd2Var3.getTop();
                                    int backgroundDrawableBottom2 = vd2Var3.getBackgroundDrawableBottom() + vd2Var3.getPaddingTop() + vd2Var3.getTop();
                                    if ((vd2Var3.getCurrentPosition().l & i) == 0) {
                                    }
                                    i4 = backgroundDrawableTop2;
                                    if ((vd2Var3.getCurrentPosition().l & 8) == 0) {
                                    }
                                    i5 = backgroundDrawableBottom2;
                                    if (vd2Var3.Oa) {
                                    }
                                    i6 = ja7Var.b;
                                    if (i6 != 0) {
                                    }
                                    ja7Var.b = i4;
                                    i7 = ja7Var.d;
                                    if (i7 != 0) {
                                    }
                                    ja7Var.d = i5;
                                    i8 = ja7Var.a;
                                    if (i8 != 0) {
                                    }
                                    ja7Var.a = backgroundDrawableLeft;
                                    i9 = ja7Var.c;
                                    if (i9 != 0) {
                                    }
                                    ja7Var.c = backgroundDrawableRight;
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
                    ka7 ka7Var2 = (ka7) arrayList2.get(i16);
                    ja7 ja7Var2 = ka7Var2.m;
                    float T1 = ja7Var2.m.T1(z);
                    float f5 = ja7Var2.a + T1 + ja7Var2.e;
                    float f6 = ja7Var2.b + ja7Var2.f;
                    float f7 = ja7Var2.g + ja7Var2.c + T1;
                    float f8 = ja7Var2.d + ja7Var2.h;
                    if (!ja7Var2.j) {
                        f6 += ja7Var2.m.getTranslationY();
                        f8 += ja7Var2.m.getTranslationY();
                    }
                    boolean z3 = (ja7Var2.m.getScaleX() == 1.0f && ja7Var2.m.getScaleY() == 1.0f) ? false : z;
                    if (z3) {
                        canvas.save();
                        arrayList = arrayList2;
                        canvas.scale(ja7Var2.m.getScaleX(), ja7Var2.m.getScaleY(), nq1.y(f7, f5, f2, f5), nq1.y(f8, f6, f2, f6));
                    } else {
                        arrayList = arrayList2;
                    }
                    float f9 = f2;
                    float f10 = f6;
                    float f11 = f8;
                    ja7Var2.m.J0(canvas, (int) f5, (int) f6, (int) f7, (int) f8, ja7Var2.k, ja7Var2.l, false, 0);
                    ja7Var2.m = null;
                    ja7Var2.o = ka7Var2.c;
                    if (z3) {
                        canvas.restore();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt4 = getChildAt(i17);
                            if (childAt4 instanceof vd2) {
                                vd2 vd2Var4 = (vd2) childAt4;
                                if (vd2Var4.getCurrentMessagesGroup() == ka7Var2) {
                                    int left = vd2Var4.getLeft();
                                    int top = vd2Var4.getTop();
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
                vd2 vd2Var5 = (vd2) arrayList3.get(i18);
                canvas.save();
                canvas.translate(vd2Var5.T1(false) + vd2Var5.getLeft(), vd2Var5.getY());
                vd2Var5.z1(vd2Var5.a() ? vd2Var5.getAlpha() : 1.0f, canvas, true);
                canvas.restore();
            }
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.h3;
        int size2 = arrayList4.size();
        if (size2 > 0) {
            for (int i19 = 0; i19 < size2; i19++) {
                vd2 vd2Var6 = (vd2) arrayList4.get(i19);
                float T12 = vd2Var6.T1(false) + vd2Var6.getLeft();
                float y2 = vd2Var6.getY();
                float alpha = vd2Var6.a() ? vd2Var6.getAlpha() : 1.0f;
                canvas.save();
                canvas.translate(T12, y2);
                vd2Var6.setInvalidatesParent(true);
                vd2Var6.g1(canvas, alpha);
                vd2Var6.setInvalidatesParent(false);
                canvas.restore();
            }
            arrayList4.clear();
        }
        ArrayList arrayList5 = this.i3;
        int size3 = arrayList5.size();
        if (size3 > 0) {
            for (int i20 = 0; i20 < size3; i20++) {
                vd2 vd2Var7 = (vd2) arrayList5.get(i20);
                boolean z4 = vd2Var7.getCurrentPosition() != null && (vd2Var7.getCurrentPosition().l & 1) == 0;
                float alpha2 = vd2Var7.a() ? vd2Var7.getAlpha() : 1.0f;
                float T13 = vd2Var7.T1(false) + vd2Var7.getLeft();
                float y3 = vd2Var7.getY();
                canvas.save();
                ka7 currentMessagesGroup3 = vd2Var7.getCurrentMessagesGroup();
                if (currentMessagesGroup3 != null) {
                    ja7 ja7Var3 = currentMessagesGroup3.m;
                    if (ja7Var3.j) {
                        float T14 = vd2Var7.T1(true);
                        float f12 = ja7Var3.a + T14 + ja7Var3.e;
                        float f13 = ja7Var3.b + ja7Var3.f;
                        float f14 = ja7Var3.c + T14 + ja7Var3.g;
                        float f15 = ja7Var3.d + ja7Var3.h;
                        if (!ja7Var3.j) {
                            f13 += vd2Var7.getTranslationY();
                            f15 += vd2Var7.getTranslationY();
                        }
                        canvas.clipRect(f12 + bm.M(8.0f), f13 + bm.M(8.0f), f14 - bm.M(8.0f), f15 - bm.M(8.0f));
                    }
                }
                if (vd2Var7.getTransitionParams().w0) {
                    canvas.translate(T13, y3);
                    vd2Var7.setInvalidatesParent(true);
                    vd2Var7.P0(alpha2, canvas, z4);
                    vd2Var7.setInvalidatesParent(false);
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
                vd2 vd2Var8 = (vd2) arrayList6.get(i21);
                if (vd2Var8.getCurrentPosition() == null || (vd2Var8.getCurrentPosition().l & 1) != 0) {
                    float alpha3 = vd2Var8.a() ? vd2Var8.getAlpha() : 1.0f;
                    float T15 = vd2Var8.T1(false) + vd2Var8.getLeft();
                    float y4 = vd2Var8.getY();
                    canvas.save();
                    ka7 currentMessagesGroup4 = vd2Var8.getCurrentMessagesGroup();
                    if (currentMessagesGroup4 != null) {
                        ja7 ja7Var4 = currentMessagesGroup4.m;
                        if (ja7Var4.j) {
                            float T16 = vd2Var8.T1(true);
                            float f16 = ja7Var4.a + T16 + ja7Var4.e;
                            float f17 = ja7Var4.b + ja7Var4.f;
                            float f18 = ja7Var4.c + T16 + ja7Var4.g;
                            float f19 = ja7Var4.d + ja7Var4.h;
                            if (!ja7Var4.j) {
                                f17 += vd2Var8.getTranslationY();
                                f19 += vd2Var8.getTranslationY();
                            }
                            canvas.clipRect(f16 + bm.M(f3), f17 + bm.M(f3), f18 - bm.M(f3), f19 - bm.M(f3));
                        }
                    }
                    if (vd2Var8.getTransitionParams().w0) {
                        canvas.translate(T15, y4);
                        vd2Var8.setInvalidatesParent(true);
                        vd2Var8.p1(canvas, alpha3, null);
                        vd2Var8.U0(canvas, alpha3);
                        vd2Var8.setInvalidatesParent(false);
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
    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        vd2 vd2Var;
        pm1 pm1Var;
        float f;
        ImageReceiver avatarImage;
        float f2;
        boolean z;
        int i;
        int b;
        int b2;
        int i2;
        o48 o48Var = this.l3;
        ka7 ka7Var = o48Var.v0;
        if (view instanceof vd2) {
            vd2Var = (vd2) view;
        } else {
            if (view instanceof pm1) {
                pm1Var = (pm1) view;
                vd2Var = null;
                boolean drawChild = super.drawChild(canvas, view, j);
                if (vd2Var == null && vd2Var.k2()) {
                    canvas.save();
                    canvas.translate(vd2Var.getX(), vd2Var.getY() + vd2Var.getPaddingTop());
                    vd2Var.h1(canvas);
                    canvas.restore();
                } else if (pm1Var != null) {
                    canvas.save();
                    canvas.translate(pm1Var.getX(), pm1Var.getY());
                    pm1Var.H(canvas);
                    canvas.restore();
                }
                float f3 = 0.0f;
                if (view.getTranslationY() != 0.0f) {
                    canvas.save();
                    canvas.translate(0.0f, view.getTranslationY());
                }
                if (vd2Var != null) {
                    vd2Var.R0(canvas);
                }
                if (view.getTranslationY() != 0.0f) {
                    canvas.restore();
                }
                if (view.getTranslationY() != 0.0f) {
                    canvas.save();
                    canvas.translate(0.0f, view.getTranslationY());
                }
                if (vd2Var != null) {
                    vd2Var.getMessageObject();
                    ha7 currentPosition = vd2Var.getCurrentPosition();
                    if (currentPosition != null) {
                        if (!currentPosition.h) {
                            if (currentPosition.a == 0) {
                            }
                            if (currentPosition == null || vd2Var.getTransitionParams().D0 || vd2Var.getTransitionParams().x0) {
                                if (currentPosition != null || (currentPosition.l & vd2Var.B()) != 0) {
                                    this.i3.add(vd2Var);
                                }
                                if (currentPosition != null) {
                                    int i3 = currentPosition.l;
                                    if ((i3 & 8) != 0) {
                                    }
                                }
                                this.j3.add(vd2Var);
                            }
                            avatarImage = vd2Var.getAvatarImage();
                            if (avatarImage != null) {
                                boolean z2 = this.W1 || (ka7Var != null && ka7Var.m.j);
                                int top = z2 ? view.getTop() : (int) view.getY();
                                if (!vd2Var.l() || (b2 = o48Var.t0.U(view).b()) < 0) {
                                    f2 = 0.0f;
                                    z = true;
                                } else {
                                    if (ka7Var == null || currentPosition == null) {
                                        f2 = 0.0f;
                                        z = true;
                                        i2 = b2 - 1;
                                    } else {
                                        int indexOf = ka7Var.e.indexOf(currentPosition);
                                        int size = ka7Var.e.size();
                                        z = true;
                                        if ((currentPosition.l & 8) == 0) {
                                            i2 = b2 - 1;
                                            int i4 = indexOf + 1;
                                            while (i4 < size) {
                                                f2 = f3;
                                                if (((ha7) ka7Var.e.get(i4)).c > currentPosition.d) {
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
                                float checkBoxTranslation = vd2Var.getCheckBoxTranslation() + vd2Var.getSlidingOffsetX();
                                int top2 = (int) ((z2 ? view.getTop() : view.getY()) + vd2Var.getLayoutHeight() + vd2Var.getTransitionParams().j0);
                                int measuredHeight = getMeasuredHeight() - getPaddingBottom();
                                boolean z3 = ((vd2Var.m1 || vd2Var.n1) && checkBoxTranslation == f2) ? z : false;
                                if (vd2Var.K2() || vd2Var.getTransitionParams().l2) {
                                    if (vd2Var.getTransitionParams().l2) {
                                        float f4 = vd2Var.getTransitionParams().L1;
                                        if (!vd2Var.K2()) {
                                            f4 = 1.0f - f4;
                                        }
                                        top2 = (int) bh4.A(1.0f, f4, Math.min(top2, measuredHeight), top2 * f4);
                                    }
                                } else if (top2 > measuredHeight) {
                                    top2 = measuredHeight;
                                }
                                if (!z2 && view.getTranslationY() != f2) {
                                    canvas.restore();
                                }
                                if (vd2Var.i() && (b = U(view).b()) >= 0) {
                                    int i5 = 0;
                                    while (i5 < 20) {
                                        i5++;
                                        if (ka7Var != null && currentPosition != null) {
                                            int indexOf2 = ka7Var.e.indexOf(currentPosition);
                                            if (indexOf2 < 0) {
                                                break;
                                            }
                                            ka7Var.e.size();
                                            if ((currentPosition.l & 4) == 0) {
                                                b++;
                                                int i6 = indexOf2 - 1;
                                                while (i6 >= 0) {
                                                    i = top2;
                                                    if (((ha7) ka7Var.e.get(i6)).d < currentPosition.c) {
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
                                        ig9 L = L(b);
                                        if (L == null) {
                                            break;
                                        }
                                        View view2 = L.a;
                                        top = view2.getTop();
                                        if (!(view2 instanceof vd2)) {
                                            break;
                                        }
                                        vd2Var = (vd2) view2;
                                        float checkBoxTranslation2 = vd2Var.getCheckBoxTranslation() + vd2Var.getSlidingOffsetX();
                                        if (z3 && checkBoxTranslation2 > f2) {
                                            checkBoxTranslation = checkBoxTranslation2;
                                        }
                                        if (!vd2Var.i()) {
                                            break;
                                        }
                                        top2 = i;
                                    }
                                }
                                i = top2;
                                int M = i - bm.M(42.0f) < top ? bm.M(42.0f) + top : i;
                                if (!vd2Var.l()) {
                                    int bottom = z2 ? vd2Var.getBottom() : (int) (vd2Var.getY() + vd2Var.getMeasuredHeight() + vd2Var.getTransitionParams().j0);
                                    if (M > bottom) {
                                        M = bottom;
                                    }
                                }
                                canvas.save();
                                if (checkBoxTranslation != f2) {
                                    canvas.translate(checkBoxTranslation, f2);
                                }
                                if (vd2Var.getCurrentMessagesGroup() != null && vd2Var.getCurrentMessagesGroup().m.j) {
                                    M = (int) (M - vd2Var.getTranslationY());
                                }
                                avatarImage.M0 = M - bm.M(40.0f);
                                if (vd2Var.a()) {
                                    avatarImage.setAlpha(vd2Var.getAlpha());
                                    canvas.scale(vd2Var.getScaleX(), vd2Var.getScaleY(), vd2Var.getPivotX() + vd2Var.getX(), vd2Var.getY() + (vd2Var.getHeight() >> 1));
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
                        this.g3.add(vd2Var);
                    }
                    if ((currentPosition == null || (currentPosition.a == 0 && currentPosition.c == 0)) && vd2Var.j2()) {
                        this.h3.add(vd2Var);
                    }
                    if (currentPosition == null) {
                    }
                    if (currentPosition != null) {
                    }
                    this.i3.add(vd2Var);
                    if (currentPosition != null) {
                    }
                    this.j3.add(vd2Var);
                    avatarImage = vd2Var.getAvatarImage();
                    if (avatarImage != null) {
                    }
                }
                f = 0.0f;
                if (view.getTranslationY() != f) {
                }
                return drawChild;
            }
            vd2Var = null;
        }
        pm1Var = null;
        boolean drawChild2 = super.drawChild(canvas, view, j);
        if (vd2Var == null) {
        }
        if (pm1Var != null) {
        }
        float f32 = 0.0f;
        if (view.getTranslationY() != 0.0f) {
        }
        if (vd2Var != null) {
        }
        if (view.getTranslationY() != 0.0f) {
        }
        if (view.getTranslationY() != 0.0f) {
        }
        if (vd2Var != null) {
        }
        f = 0.0f;
        if (view.getTranslationY() != f) {
        }
        return drawChild2;
    }
}
