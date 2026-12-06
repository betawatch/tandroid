// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class n87 extends ce9 {
    public final ArrayList g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final /* synthetic */ h38 l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n87(h38 h38Var, Context context, s87 s87Var) {
        super(context, s87Var);
        this.l3 = h38Var;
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
    @Override // ce9, android.view.ViewGroup, android.view.View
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
        f97 currentMessagesGroup;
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
        f97 f97Var = null;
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
                if (childAt instanceof qd2) {
                    qd2 qd2Var = (qd2) childAt;
                    f97 currentMessagesGroup2 = qd2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 == null || currentMessagesGroup2 != f97Var) {
                        c97 currentPosition = qd2Var.getCurrentPosition();
                        b87 backgroundDrawable = qd2Var.getBackgroundDrawable();
                        if ((backgroundDrawable.f || qd2Var.z2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                            int y = (int) qd2Var.getY();
                            canvas.save();
                            if (currentPosition == null) {
                                i10 = qd2Var.getMeasuredHeight();
                            } else {
                                int measuredHeight = qd2Var.getMeasuredHeight() + y;
                                long j = 0;
                                float f4 = 0.0f;
                                for (int i12 = 0; i12 < childCount; i12++) {
                                    View childAt2 = getChildAt(i12);
                                    if (childAt2 instanceof qd2) {
                                        qd2 qd2Var2 = (qd2) childAt2;
                                        if (qd2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                            b87 backgroundDrawable2 = qd2Var2.getBackgroundDrawable();
                                            int min = Math.min(y, (int) qd2Var2.getY());
                                            int max = Math.max(measuredHeight, qd2Var2.getMeasuredHeight() + ((int) qd2Var2.getY()));
                                            long j2 = backgroundDrawable2.l;
                                            if (j2 > j) {
                                                float x = qd2Var2.getX() + backgroundDrawable2.h;
                                                f4 = qd2Var2.getY() + backgroundDrawable2.i;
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
                            backgroundDrawable.a.setColor(svb.w0(svb.yd, this.o2));
                            backgroundDrawable.setBounds(0, y, getMeasuredWidth(), i13);
                            backgroundDrawable.draw(canvas);
                            canvas.restore();
                        }
                        f97Var = currentMessagesGroup2;
                    }
                } else if (childAt instanceof km1) {
                    km1 km1Var = (km1) childAt;
                    if (km1Var.S()) {
                        canvas.save();
                        canvas.translate(km1Var.getX(), km1Var.getY() + km1Var.getPaddingTop());
                        canvas.scale(km1Var.getScaleX(), km1Var.getScaleY(), km1Var.getMeasuredWidth() / 2.0f, km1Var.getMeasuredHeight() / 2.0f);
                        km1Var.H(canvas, true);
                        km1Var.L(canvas, true);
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
                    if (childAt3 instanceof qd2) {
                        qd2 qd2Var3 = (qd2) childAt3;
                        if (childAt3.getY() <= getHeight() && childAt3.getY() + childAt3.getHeight() >= f && qd2Var3.getVisibility() != i && qd2Var3.getVisibility() != 8 && (currentMessagesGroup = qd2Var3.getCurrentMessagesGroup()) != null) {
                            e97 e97Var = currentMessagesGroup.m;
                            if ((i14 != 0 || currentMessagesGroup.d.size() != z) && ((i14 != z || e97Var.i) && ((i14 != 0 || !qd2Var3.getMessageObject().Z) && (i14 != z || qd2Var3.getMessageObject().Z)))) {
                                boolean z2 = qd2Var3.Oa;
                                if (i14 == i2) {
                                    if (!z2) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                        e97Var.a = 0;
                                        e97Var.b = 0;
                                        e97Var.c = 0;
                                        e97Var.d = 0;
                                        e97Var.l = false;
                                        e97Var.k = false;
                                        e97Var.m = qd2Var3;
                                        arrayList2.add(currentMessagesGroup);
                                    }
                                    e97Var.k = qd2Var3.J2();
                                    e97Var.l = qd2Var3.I2();
                                    backgroundDrawableLeft = qd2Var3.getBackgroundDrawableLeft() + qd2Var3.getLeft();
                                    backgroundDrawableRight = qd2Var3.getBackgroundDrawableRight() + qd2Var3.getLeft();
                                    int backgroundDrawableTop = qd2Var3.getBackgroundDrawableTop() + qd2Var3.getPaddingTop() + qd2Var3.getTop();
                                    int backgroundDrawableBottom = qd2Var3.getBackgroundDrawableBottom() + qd2Var3.getPaddingTop() + qd2Var3.getTop();
                                    if ((qd2Var3.getCurrentPosition().l & i) == 0) {
                                        backgroundDrawableTop -= ul.M(10.0f);
                                    }
                                    i4 = backgroundDrawableTop;
                                    if ((qd2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = ul.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    i5 = backgroundDrawableBottom;
                                    if (qd2Var3.Oa) {
                                        e97Var.m = qd2Var3;
                                    }
                                    i6 = e97Var.b;
                                    if (i6 != 0 || i4 < i6) {
                                        e97Var.b = i4;
                                    }
                                    i7 = e97Var.d;
                                    if (i7 != 0 || i5 > i7) {
                                        e97Var.d = i5;
                                    }
                                    i8 = e97Var.a;
                                    if (i8 != 0 || backgroundDrawableLeft < i8) {
                                        e97Var.a = backgroundDrawableLeft;
                                    }
                                    i9 = e97Var.c;
                                    if (i9 != 0 || backgroundDrawableRight > i9) {
                                        e97Var.c = backgroundDrawableRight;
                                    }
                                } else {
                                    if (z2) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                    }
                                    e97Var.k = qd2Var3.J2();
                                    e97Var.l = qd2Var3.I2();
                                    backgroundDrawableLeft = qd2Var3.getBackgroundDrawableLeft() + qd2Var3.getLeft();
                                    backgroundDrawableRight = qd2Var3.getBackgroundDrawableRight() + qd2Var3.getLeft();
                                    int backgroundDrawableTop2 = qd2Var3.getBackgroundDrawableTop() + qd2Var3.getPaddingTop() + qd2Var3.getTop();
                                    int backgroundDrawableBottom2 = qd2Var3.getBackgroundDrawableBottom() + qd2Var3.getPaddingTop() + qd2Var3.getTop();
                                    if ((qd2Var3.getCurrentPosition().l & i) == 0) {
                                    }
                                    i4 = backgroundDrawableTop2;
                                    if ((qd2Var3.getCurrentPosition().l & 8) == 0) {
                                    }
                                    i5 = backgroundDrawableBottom2;
                                    if (qd2Var3.Oa) {
                                    }
                                    i6 = e97Var.b;
                                    if (i6 != 0) {
                                    }
                                    e97Var.b = i4;
                                    i7 = e97Var.d;
                                    if (i7 != 0) {
                                    }
                                    e97Var.d = i5;
                                    i8 = e97Var.a;
                                    if (i8 != 0) {
                                    }
                                    e97Var.a = backgroundDrawableLeft;
                                    i9 = e97Var.c;
                                    if (i9 != 0) {
                                    }
                                    e97Var.c = backgroundDrawableRight;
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
                    f97 f97Var2 = (f97) arrayList2.get(i16);
                    e97 e97Var2 = f97Var2.m;
                    float T1 = e97Var2.m.T1(z);
                    float f5 = e97Var2.a + T1 + e97Var2.e;
                    float f6 = e97Var2.b + e97Var2.f;
                    float f7 = e97Var2.g + e97Var2.c + T1;
                    float f8 = e97Var2.d + e97Var2.h;
                    if (!e97Var2.j) {
                        f6 += e97Var2.m.getTranslationY();
                        f8 += e97Var2.m.getTranslationY();
                    }
                    boolean z3 = (e97Var2.m.getScaleX() == 1.0f && e97Var2.m.getScaleY() == 1.0f) ? false : z;
                    if (z3) {
                        canvas.save();
                        arrayList = arrayList2;
                        canvas.scale(e97Var2.m.getScaleX(), e97Var2.m.getScaleY(), iq1.y(f7, f5, f2, f5), iq1.y(f8, f6, f2, f6));
                    } else {
                        arrayList = arrayList2;
                    }
                    float f9 = f2;
                    float f10 = f6;
                    float f11 = f8;
                    e97Var2.m.J0(canvas, (int) f5, (int) f6, (int) f7, (int) f8, e97Var2.k, e97Var2.l, false, 0);
                    e97Var2.m = null;
                    e97Var2.o = f97Var2.c;
                    if (z3) {
                        canvas.restore();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt4 = getChildAt(i17);
                            if (childAt4 instanceof qd2) {
                                qd2 qd2Var4 = (qd2) childAt4;
                                if (qd2Var4.getCurrentMessagesGroup() == f97Var2) {
                                    int left = qd2Var4.getLeft();
                                    int top = qd2Var4.getTop();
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
                qd2 qd2Var5 = (qd2) arrayList3.get(i18);
                canvas.save();
                canvas.translate(qd2Var5.T1(false) + qd2Var5.getLeft(), qd2Var5.getY());
                qd2Var5.z1(qd2Var5.a() ? qd2Var5.getAlpha() : 1.0f, canvas, true);
                canvas.restore();
            }
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.h3;
        int size2 = arrayList4.size();
        if (size2 > 0) {
            for (int i19 = 0; i19 < size2; i19++) {
                qd2 qd2Var6 = (qd2) arrayList4.get(i19);
                float T12 = qd2Var6.T1(false) + qd2Var6.getLeft();
                float y2 = qd2Var6.getY();
                float alpha = qd2Var6.a() ? qd2Var6.getAlpha() : 1.0f;
                canvas.save();
                canvas.translate(T12, y2);
                qd2Var6.setInvalidatesParent(true);
                qd2Var6.g1(canvas, alpha);
                qd2Var6.setInvalidatesParent(false);
                canvas.restore();
            }
            arrayList4.clear();
        }
        ArrayList arrayList5 = this.i3;
        int size3 = arrayList5.size();
        if (size3 > 0) {
            for (int i20 = 0; i20 < size3; i20++) {
                qd2 qd2Var7 = (qd2) arrayList5.get(i20);
                boolean z4 = qd2Var7.getCurrentPosition() != null && (qd2Var7.getCurrentPosition().l & 1) == 0;
                float alpha2 = qd2Var7.a() ? qd2Var7.getAlpha() : 1.0f;
                float T13 = qd2Var7.T1(false) + qd2Var7.getLeft();
                float y3 = qd2Var7.getY();
                canvas.save();
                f97 currentMessagesGroup3 = qd2Var7.getCurrentMessagesGroup();
                if (currentMessagesGroup3 != null) {
                    e97 e97Var3 = currentMessagesGroup3.m;
                    if (e97Var3.j) {
                        float T14 = qd2Var7.T1(true);
                        float f12 = e97Var3.a + T14 + e97Var3.e;
                        float f13 = e97Var3.b + e97Var3.f;
                        float f14 = e97Var3.c + T14 + e97Var3.g;
                        float f15 = e97Var3.d + e97Var3.h;
                        if (!e97Var3.j) {
                            f13 += qd2Var7.getTranslationY();
                            f15 += qd2Var7.getTranslationY();
                        }
                        canvas.clipRect(f12 + ul.M(8.0f), f13 + ul.M(8.0f), f14 - ul.M(8.0f), f15 - ul.M(8.0f));
                    }
                }
                if (qd2Var7.getTransitionParams().w0) {
                    canvas.translate(T13, y3);
                    qd2Var7.setInvalidatesParent(true);
                    qd2Var7.P0(alpha2, canvas, z4);
                    qd2Var7.setInvalidatesParent(false);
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
                qd2 qd2Var8 = (qd2) arrayList6.get(i21);
                if (qd2Var8.getCurrentPosition() == null || (qd2Var8.getCurrentPosition().l & 1) != 0) {
                    float alpha3 = qd2Var8.a() ? qd2Var8.getAlpha() : 1.0f;
                    float T15 = qd2Var8.T1(false) + qd2Var8.getLeft();
                    float y4 = qd2Var8.getY();
                    canvas.save();
                    f97 currentMessagesGroup4 = qd2Var8.getCurrentMessagesGroup();
                    if (currentMessagesGroup4 != null) {
                        e97 e97Var4 = currentMessagesGroup4.m;
                        if (e97Var4.j) {
                            float T16 = qd2Var8.T1(true);
                            float f16 = e97Var4.a + T16 + e97Var4.e;
                            float f17 = e97Var4.b + e97Var4.f;
                            float f18 = e97Var4.c + T16 + e97Var4.g;
                            float f19 = e97Var4.d + e97Var4.h;
                            if (!e97Var4.j) {
                                f17 += qd2Var8.getTranslationY();
                                f19 += qd2Var8.getTranslationY();
                            }
                            canvas.clipRect(f16 + ul.M(f3), f17 + ul.M(f3), f18 - ul.M(f3), f19 - ul.M(f3));
                        }
                    }
                    if (qd2Var8.getTransitionParams().w0) {
                        canvas.translate(T15, y4);
                        qd2Var8.setInvalidatesParent(true);
                        qd2Var8.p1(canvas, alpha3, null);
                        qd2Var8.U0(canvas, alpha3);
                        qd2Var8.setInvalidatesParent(false);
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
    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        qd2 qd2Var;
        km1 km1Var;
        float f;
        ImageReceiver avatarImage;
        float f2;
        boolean z;
        int i;
        int b;
        int b2;
        int i2;
        h38 h38Var = this.l3;
        f97 f97Var = h38Var.v0;
        if (view instanceof qd2) {
            qd2Var = (qd2) view;
        } else {
            if (view instanceof km1) {
                km1Var = (km1) view;
                qd2Var = null;
                boolean drawChild = super.drawChild(canvas, view, j);
                if (qd2Var == null && qd2Var.k2()) {
                    canvas.save();
                    canvas.translate(qd2Var.getX(), qd2Var.getY() + qd2Var.getPaddingTop());
                    qd2Var.h1(canvas);
                    canvas.restore();
                } else if (km1Var != null) {
                    canvas.save();
                    canvas.translate(km1Var.getX(), km1Var.getY());
                    km1Var.K(canvas);
                    canvas.restore();
                }
                float f3 = 0.0f;
                if (view.getTranslationY() != 0.0f) {
                    canvas.save();
                    canvas.translate(0.0f, view.getTranslationY());
                }
                if (qd2Var != null) {
                    qd2Var.R0(canvas);
                }
                if (view.getTranslationY() != 0.0f) {
                    canvas.restore();
                }
                if (view.getTranslationY() != 0.0f) {
                    canvas.save();
                    canvas.translate(0.0f, view.getTranslationY());
                }
                if (qd2Var != null) {
                    qd2Var.getMessageObject();
                    c97 currentPosition = qd2Var.getCurrentPosition();
                    if (currentPosition != null) {
                        if (!currentPosition.h) {
                            if (currentPosition.a == 0) {
                            }
                            if (currentPosition == null || qd2Var.getTransitionParams().D0 || qd2Var.getTransitionParams().x0) {
                                if (currentPosition != null || (currentPosition.l & qd2Var.F()) != 0) {
                                    this.i3.add(qd2Var);
                                }
                                if (currentPosition != null) {
                                    int i3 = currentPosition.l;
                                    if ((i3 & 8) != 0) {
                                    }
                                }
                                this.j3.add(qd2Var);
                            }
                            avatarImage = qd2Var.getAvatarImage();
                            if (avatarImage != null) {
                                boolean z2 = this.W1 || (f97Var != null && f97Var.m.j);
                                int top = z2 ? view.getTop() : (int) view.getY();
                                if (!qd2Var.l() || (b2 = h38Var.t0.U(view).b()) < 0) {
                                    f2 = 0.0f;
                                    z = true;
                                } else {
                                    if (f97Var == null || currentPosition == null) {
                                        f2 = 0.0f;
                                        z = true;
                                        i2 = b2 - 1;
                                    } else {
                                        int indexOf = f97Var.e.indexOf(currentPosition);
                                        int size = f97Var.e.size();
                                        z = true;
                                        if ((currentPosition.l & 8) == 0) {
                                            i2 = b2 - 1;
                                            int i4 = indexOf + 1;
                                            while (i4 < size) {
                                                f2 = f3;
                                                if (((c97) f97Var.e.get(i4)).c > currentPosition.d) {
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
                                float checkBoxTranslation = qd2Var.getCheckBoxTranslation() + qd2Var.getSlidingOffsetX();
                                int top2 = (int) ((z2 ? view.getTop() : view.getY()) + qd2Var.getLayoutHeight() + qd2Var.getTransitionParams().j0);
                                int measuredHeight = getMeasuredHeight() - getPaddingBottom();
                                boolean z3 = ((qd2Var.m1 || qd2Var.n1) && checkBoxTranslation == f2) ? z : false;
                                if (qd2Var.K2() || qd2Var.getTransitionParams().l2) {
                                    if (qd2Var.getTransitionParams().l2) {
                                        float f4 = qd2Var.getTransitionParams().L1;
                                        if (!qd2Var.K2()) {
                                            f4 = 1.0f - f4;
                                        }
                                        top2 = (int) xg4.A(1.0f, f4, Math.min(top2, measuredHeight), top2 * f4);
                                    }
                                } else if (top2 > measuredHeight) {
                                    top2 = measuredHeight;
                                }
                                if (!z2 && view.getTranslationY() != f2) {
                                    canvas.restore();
                                }
                                if (qd2Var.i() && (b = U(view).b()) >= 0) {
                                    int i5 = 0;
                                    while (i5 < 20) {
                                        i5++;
                                        if (f97Var != null && currentPosition != null) {
                                            int indexOf2 = f97Var.e.indexOf(currentPosition);
                                            if (indexOf2 < 0) {
                                                break;
                                            }
                                            f97Var.e.size();
                                            if ((currentPosition.l & 4) == 0) {
                                                b++;
                                                int i6 = indexOf2 - 1;
                                                while (i6 >= 0) {
                                                    i = top2;
                                                    if (((c97) f97Var.e.get(i6)).d < currentPosition.c) {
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
                                        ef9 L = L(b);
                                        if (L == null) {
                                            break;
                                        }
                                        View view2 = L.a;
                                        top = view2.getTop();
                                        if (!(view2 instanceof qd2)) {
                                            break;
                                        }
                                        qd2Var = (qd2) view2;
                                        float checkBoxTranslation2 = qd2Var.getCheckBoxTranslation() + qd2Var.getSlidingOffsetX();
                                        if (z3 && checkBoxTranslation2 > f2) {
                                            checkBoxTranslation = checkBoxTranslation2;
                                        }
                                        if (!qd2Var.i()) {
                                            break;
                                        }
                                        top2 = i;
                                    }
                                }
                                i = top2;
                                int M = i - ul.M(42.0f) < top ? ul.M(42.0f) + top : i;
                                if (!qd2Var.l()) {
                                    int bottom = z2 ? qd2Var.getBottom() : (int) (qd2Var.getY() + qd2Var.getMeasuredHeight() + qd2Var.getTransitionParams().j0);
                                    if (M > bottom) {
                                        M = bottom;
                                    }
                                }
                                canvas.save();
                                if (checkBoxTranslation != f2) {
                                    canvas.translate(checkBoxTranslation, f2);
                                }
                                if (qd2Var.getCurrentMessagesGroup() != null && qd2Var.getCurrentMessagesGroup().m.j) {
                                    M = (int) (M - qd2Var.getTranslationY());
                                }
                                avatarImage.M0 = M - ul.M(40.0f);
                                if (qd2Var.a()) {
                                    avatarImage.setAlpha(qd2Var.getAlpha());
                                    canvas.scale(qd2Var.getScaleX(), qd2Var.getScaleY(), qd2Var.getPivotX() + qd2Var.getX(), qd2Var.getY() + (qd2Var.getHeight() >> 1));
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
                        this.g3.add(qd2Var);
                    }
                    if ((currentPosition == null || (currentPosition.a == 0 && currentPosition.c == 0)) && qd2Var.j2()) {
                        this.h3.add(qd2Var);
                    }
                    if (currentPosition == null) {
                    }
                    if (currentPosition != null) {
                    }
                    this.i3.add(qd2Var);
                    if (currentPosition != null) {
                    }
                    this.j3.add(qd2Var);
                    avatarImage = qd2Var.getAvatarImage();
                    if (avatarImage != null) {
                    }
                }
                f = 0.0f;
                if (view.getTranslationY() != f) {
                }
                return drawChild;
            }
            qd2Var = null;
        }
        km1Var = null;
        boolean drawChild2 = super.drawChild(canvas, view, j);
        if (qd2Var == null) {
        }
        if (km1Var != null) {
        }
        float f32 = 0.0f;
        if (view.getTranslationY() != 0.0f) {
        }
        if (qd2Var != null) {
        }
        if (view.getTranslationY() != 0.0f) {
        }
        if (view.getTranslationY() != 0.0f) {
        }
        if (qd2Var != null) {
        }
        f = 0.0f;
        if (view.getTranslationY() != f) {
        }
        return drawChild2;
    }
}
