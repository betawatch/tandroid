// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ba7 extends kf9 {
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final ArrayList l3;
    public final ArrayList m3;
    public final /* synthetic */ q58 n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba7(q58 q58Var, Context context, fa7 fa7Var) {
        super(context, fa7Var);
        this.n3 = q58Var;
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
    @Override // kf9, android.view.ViewGroup, android.view.View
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
        ra7 currentMessagesGroup;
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
        ra7 ra7Var = null;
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
                if (childAt instanceof od2) {
                    od2 od2Var = (od2) childAt;
                    ra7 currentMessagesGroup2 = od2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 == null || currentMessagesGroup2 != ra7Var) {
                        oa7 currentPosition = od2Var.getCurrentPosition();
                        q97 backgroundDrawable = od2Var.getBackgroundDrawable();
                        if ((backgroundDrawable.f || od2Var.L2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                            int y = (int) od2Var.getY();
                            canvas.save();
                            if (currentPosition == null) {
                                i10 = od2Var.getMeasuredHeight();
                            } else {
                                int measuredHeight = od2Var.getMeasuredHeight() + y;
                                long j = 0;
                                float f4 = 0.0f;
                                for (int i12 = 0; i12 < childCount; i12++) {
                                    View childAt2 = getChildAt(i12);
                                    if (childAt2 instanceof od2) {
                                        od2 od2Var2 = (od2) childAt2;
                                        if (od2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                            q97 backgroundDrawable2 = od2Var2.getBackgroundDrawable();
                                            int min = Math.min(y, (int) od2Var2.getY());
                                            int max = Math.max(measuredHeight, od2Var2.getMeasuredHeight() + ((int) od2Var2.getY()));
                                            long j2 = backgroundDrawable2.l;
                                            if (j2 > j) {
                                                float x = od2Var2.getX() + backgroundDrawable2.h;
                                                f4 = od2Var2.getY() + backgroundDrawable2.i;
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
                            backgroundDrawable.a.setColor(aje.u0(aje.sd, this.r2));
                            backgroundDrawable.setBounds(0, y, getMeasuredWidth(), i13);
                            backgroundDrawable.draw(canvas);
                            canvas.restore();
                        }
                        ra7Var = currentMessagesGroup2;
                    }
                } else if (childAt instanceof om1) {
                    om1 om1Var = (om1) childAt;
                    if (om1Var.V()) {
                        canvas.save();
                        canvas.translate(om1Var.getX(), om1Var.getY() + om1Var.getPaddingTop());
                        canvas.scale(om1Var.getScaleX(), om1Var.getScaleY(), om1Var.getMeasuredWidth() / 2.0f, om1Var.getMeasuredHeight() / 2.0f);
                        om1Var.D(canvas, true);
                        om1Var.L(canvas, true);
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
                    if (childAt3 instanceof od2) {
                        od2 od2Var3 = (od2) childAt3;
                        if (childAt3.getY() <= getHeight() && childAt3.getY() + childAt3.getHeight() >= f && od2Var3.getVisibility() != i && od2Var3.getVisibility() != 8 && (currentMessagesGroup = od2Var3.getCurrentMessagesGroup()) != null) {
                            qa7 qa7Var = currentMessagesGroup.m;
                            if ((i14 != 0 || currentMessagesGroup.d.size() != z) && ((i14 != z || qa7Var.i) && ((i14 != 0 || !od2Var3.getMessageObject().Z) && (i14 != z || od2Var3.getMessageObject().Z)))) {
                                boolean z2 = od2Var3.Ya;
                                if (i14 == i2) {
                                    if (!z2) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                        qa7Var.a = 0;
                                        qa7Var.b = 0;
                                        qa7Var.c = 0;
                                        qa7Var.d = 0;
                                        qa7Var.l = false;
                                        qa7Var.k = false;
                                        qa7Var.m = od2Var3;
                                        arrayList2.add(currentMessagesGroup);
                                    }
                                    qa7Var.k = od2Var3.W2();
                                    qa7Var.l = od2Var3.V2();
                                    backgroundDrawableLeft = od2Var3.getBackgroundDrawableLeft() + od2Var3.getLeft();
                                    backgroundDrawableRight = od2Var3.getBackgroundDrawableRight() + od2Var3.getLeft();
                                    int backgroundDrawableTop = od2Var3.getBackgroundDrawableTop() + od2Var3.getPaddingTop() + od2Var3.getTop();
                                    int backgroundDrawableBottom = od2Var3.getBackgroundDrawableBottom() + od2Var3.getPaddingTop() + od2Var3.getTop();
                                    if ((od2Var3.getCurrentPosition().l & i) == 0) {
                                        backgroundDrawableTop -= nm.M(10.0f);
                                    }
                                    i4 = backgroundDrawableTop;
                                    if ((od2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = nm.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    i5 = backgroundDrawableBottom;
                                    if (od2Var3.Ya) {
                                        qa7Var.m = od2Var3;
                                    }
                                    i6 = qa7Var.b;
                                    if (i6 != 0 || i4 < i6) {
                                        qa7Var.b = i4;
                                    }
                                    i7 = qa7Var.d;
                                    if (i7 != 0 || i5 > i7) {
                                        qa7Var.d = i5;
                                    }
                                    i8 = qa7Var.a;
                                    if (i8 != 0 || backgroundDrawableLeft < i8) {
                                        qa7Var.a = backgroundDrawableLeft;
                                    }
                                    i9 = qa7Var.c;
                                    if (i9 != 0 || backgroundDrawableRight > i9) {
                                        qa7Var.c = backgroundDrawableRight;
                                    }
                                } else {
                                    if (z2) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                    }
                                    qa7Var.k = od2Var3.W2();
                                    qa7Var.l = od2Var3.V2();
                                    backgroundDrawableLeft = od2Var3.getBackgroundDrawableLeft() + od2Var3.getLeft();
                                    backgroundDrawableRight = od2Var3.getBackgroundDrawableRight() + od2Var3.getLeft();
                                    int backgroundDrawableTop2 = od2Var3.getBackgroundDrawableTop() + od2Var3.getPaddingTop() + od2Var3.getTop();
                                    int backgroundDrawableBottom2 = od2Var3.getBackgroundDrawableBottom() + od2Var3.getPaddingTop() + od2Var3.getTop();
                                    if ((od2Var3.getCurrentPosition().l & i) == 0) {
                                    }
                                    i4 = backgroundDrawableTop2;
                                    if ((od2Var3.getCurrentPosition().l & 8) == 0) {
                                    }
                                    i5 = backgroundDrawableBottom2;
                                    if (od2Var3.Ya) {
                                    }
                                    i6 = qa7Var.b;
                                    if (i6 != 0) {
                                    }
                                    qa7Var.b = i4;
                                    i7 = qa7Var.d;
                                    if (i7 != 0) {
                                    }
                                    qa7Var.d = i5;
                                    i8 = qa7Var.a;
                                    if (i8 != 0) {
                                    }
                                    qa7Var.a = backgroundDrawableLeft;
                                    i9 = qa7Var.c;
                                    if (i9 != 0) {
                                    }
                                    qa7Var.c = backgroundDrawableRight;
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
                    ra7 ra7Var2 = (ra7) arrayList2.get(i16);
                    qa7 qa7Var2 = ra7Var2.m;
                    float Y1 = qa7Var2.m.Y1(z);
                    float f5 = qa7Var2.a + Y1 + qa7Var2.e;
                    float f6 = qa7Var2.b + qa7Var2.f;
                    float f7 = qa7Var2.g + qa7Var2.c + Y1;
                    float f8 = qa7Var2.d + qa7Var2.h;
                    if (!qa7Var2.j) {
                        f6 += qa7Var2.m.getTranslationY();
                        f8 += qa7Var2.m.getTranslationY();
                    }
                    boolean z3 = (qa7Var2.m.getScaleX() == 1.0f && qa7Var2.m.getScaleY() == 1.0f) ? false : z;
                    if (z3) {
                        canvas.save();
                        arrayList = arrayList2;
                        canvas.scale(qa7Var2.m.getScaleX(), qa7Var2.m.getScaleY(), mq1.x(f7, f5, f2, f5), mq1.x(f8, f6, f2, f6));
                    } else {
                        arrayList = arrayList2;
                    }
                    float f9 = f2;
                    float f10 = f6;
                    float f11 = f8;
                    qa7Var2.m.L0(canvas, (int) f5, (int) f6, (int) f7, (int) f8, qa7Var2.k, qa7Var2.l, false, 0);
                    qa7Var2.m = null;
                    qa7Var2.o = ra7Var2.c;
                    if (z3) {
                        canvas.restore();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt4 = getChildAt(i17);
                            if (childAt4 instanceof od2) {
                                od2 od2Var4 = (od2) childAt4;
                                if (od2Var4.getCurrentMessagesGroup() == ra7Var2) {
                                    int left = od2Var4.getLeft();
                                    int top = od2Var4.getTop();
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
                od2 od2Var5 = (od2) arrayList3.get(i18);
                canvas.save();
                canvas.translate(od2Var5.Y1(false) + od2Var5.getLeft(), od2Var5.getY());
                od2Var5.C1(od2Var5.a() ? od2Var5.getAlpha() : 1.0f, canvas, true);
                canvas.restore();
            }
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.j3;
        int size2 = arrayList4.size();
        if (size2 > 0) {
            for (int i19 = 0; i19 < size2; i19++) {
                od2 od2Var6 = (od2) arrayList4.get(i19);
                float Y12 = od2Var6.Y1(false) + od2Var6.getLeft();
                float y2 = od2Var6.getY();
                float alpha = od2Var6.a() ? od2Var6.getAlpha() : 1.0f;
                canvas.save();
                canvas.translate(Y12, y2);
                od2Var6.setInvalidatesParent(true);
                od2Var6.j1(canvas, alpha);
                od2Var6.setInvalidatesParent(false);
                canvas.restore();
            }
            arrayList4.clear();
        }
        ArrayList arrayList5 = this.k3;
        int size3 = arrayList5.size();
        if (size3 > 0) {
            for (int i20 = 0; i20 < size3; i20++) {
                od2 od2Var7 = (od2) arrayList5.get(i20);
                boolean z4 = od2Var7.getCurrentPosition() != null && (od2Var7.getCurrentPosition().l & 1) == 0;
                float alpha2 = od2Var7.a() ? od2Var7.getAlpha() : 1.0f;
                float Y13 = od2Var7.Y1(false) + od2Var7.getLeft();
                float y3 = od2Var7.getY();
                canvas.save();
                ra7 currentMessagesGroup3 = od2Var7.getCurrentMessagesGroup();
                if (currentMessagesGroup3 != null) {
                    qa7 qa7Var3 = currentMessagesGroup3.m;
                    if (qa7Var3.j) {
                        float Y14 = od2Var7.Y1(true);
                        float f12 = qa7Var3.a + Y14 + qa7Var3.e;
                        float f13 = qa7Var3.b + qa7Var3.f;
                        float f14 = qa7Var3.c + Y14 + qa7Var3.g;
                        float f15 = qa7Var3.d + qa7Var3.h;
                        if (!qa7Var3.j) {
                            f13 += od2Var7.getTranslationY();
                            f15 += od2Var7.getTranslationY();
                        }
                        canvas.clipRect(f12 + nm.M(8.0f), f13 + nm.M(8.0f), f14 - nm.M(8.0f), f15 - nm.M(8.0f));
                    }
                }
                if (od2Var7.getTransitionParams().w0) {
                    canvas.translate(Y13, y3);
                    od2Var7.setInvalidatesParent(true);
                    od2Var7.R0(alpha2, canvas, z4);
                    od2Var7.setInvalidatesParent(false);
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
                od2 od2Var8 = (od2) arrayList6.get(i21);
                if (od2Var8.getCurrentPosition() == null || (od2Var8.getCurrentPosition().l & 1) != 0) {
                    float alpha3 = od2Var8.a() ? od2Var8.getAlpha() : 1.0f;
                    float Y15 = od2Var8.Y1(false) + od2Var8.getLeft();
                    float y4 = od2Var8.getY();
                    canvas.save();
                    ra7 currentMessagesGroup4 = od2Var8.getCurrentMessagesGroup();
                    if (currentMessagesGroup4 != null) {
                        qa7 qa7Var4 = currentMessagesGroup4.m;
                        if (qa7Var4.j) {
                            float Y16 = od2Var8.Y1(true);
                            float f16 = qa7Var4.a + Y16 + qa7Var4.e;
                            float f17 = qa7Var4.b + qa7Var4.f;
                            float f18 = qa7Var4.c + Y16 + qa7Var4.g;
                            float f19 = qa7Var4.d + qa7Var4.h;
                            if (!qa7Var4.j) {
                                f17 += od2Var8.getTranslationY();
                                f19 += od2Var8.getTranslationY();
                            }
                            canvas.clipRect(f16 + nm.M(f3), f17 + nm.M(f3), f18 - nm.M(f3), f19 - nm.M(f3));
                        }
                    }
                    if (od2Var8.getTransitionParams().w0) {
                        canvas.translate(Y15, y4);
                        od2Var8.setInvalidatesParent(true);
                        od2Var8.s1(canvas, alpha3, null);
                        od2Var8.W0(canvas, alpha3);
                        od2Var8.setInvalidatesParent(false);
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
    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        om1 om1Var;
        float f;
        ImageReceiver avatarImage;
        float f2;
        boolean z;
        int i;
        int b;
        int b2;
        int i2;
        q58 q58Var = this.n3;
        ra7 ra7Var = q58Var.y0;
        od2 od2Var = null;
        if (view instanceof od2) {
            od2Var = (od2) view;
            om1Var = null;
        } else {
            om1Var = view instanceof om1 ? (om1) view : null;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (od2Var != null && od2Var.t2()) {
            canvas.save();
            canvas.translate(od2Var.getX(), od2Var.getY() + od2Var.getPaddingTop());
            od2Var.k1(canvas);
            canvas.restore();
        } else if (om1Var != null) {
            canvas.save();
            canvas.translate(om1Var.getX(), om1Var.getY());
            om1Var.K(canvas);
            canvas.restore();
        }
        float f3 = 0.0f;
        if (view.getTranslationY() != 0.0f) {
            canvas.save();
            canvas.translate(0.0f, view.getTranslationY());
        }
        if (od2Var != null) {
            od2Var.T0(canvas);
        }
        if (view.getTranslationY() != 0.0f) {
            canvas.restore();
        }
        if (view.getTranslationY() != 0.0f) {
            canvas.save();
            canvas.translate(0.0f, view.getTranslationY());
        }
        if (od2Var != null) {
            od2Var.getMessageObject();
            oa7 currentPosition = od2Var.getCurrentPosition();
            if (currentPosition != null) {
                if (!currentPosition.h) {
                    if (currentPosition.a == 0) {
                    }
                    if (currentPosition == null || od2Var.getTransitionParams().D0 || od2Var.getTransitionParams().x0) {
                        if (currentPosition != null || (currentPosition.l & od2Var.z()) != 0) {
                            this.k3.add(od2Var);
                        }
                        if (currentPosition != null) {
                            int i3 = currentPosition.l;
                            if ((i3 & 8) != 0) {
                            }
                        }
                        this.l3.add(od2Var);
                    }
                    avatarImage = od2Var.getAvatarImage();
                    if (avatarImage != null) {
                        boolean z2 = this.Z1 || (ra7Var != null && ra7Var.m.j);
                        int top = z2 ? view.getTop() : (int) view.getY();
                        if (!od2Var.l() || (b2 = q58Var.w0.W(view).b()) < 0) {
                            f2 = 0.0f;
                            z = true;
                        } else {
                            if (ra7Var == null || currentPosition == null) {
                                f2 = 0.0f;
                                z = true;
                                i2 = b2 - 1;
                            } else {
                                int indexOf = ra7Var.e.indexOf(currentPosition);
                                int size = ra7Var.e.size();
                                z = true;
                                if ((currentPosition.l & 8) == 0) {
                                    i2 = b2 - 1;
                                    int i4 = indexOf + 1;
                                    while (i4 < size) {
                                        f2 = f3;
                                        if (((oa7) ra7Var.e.get(i4)).c > currentPosition.d) {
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
                        float checkBoxTranslation = od2Var.getCheckBoxTranslation() + od2Var.getSlidingOffsetX();
                        int top2 = (int) ((z2 ? view.getTop() : view.getY()) + od2Var.getLayoutHeight() + od2Var.getTransitionParams().j0);
                        int measuredHeight = getMeasuredHeight() - getPaddingBottom();
                        boolean z3 = ((od2Var.q1 || od2Var.r1) && checkBoxTranslation == f2) ? z : false;
                        if (od2Var.X2() || od2Var.getTransitionParams().n2) {
                            if (od2Var.getTransitionParams().n2) {
                                float f4 = od2Var.getTransitionParams().N1;
                                if (!od2Var.X2()) {
                                    f4 = 1.0f - f4;
                                }
                                top2 = (int) rh4.z(1.0f, f4, Math.min(top2, measuredHeight), top2 * f4);
                            }
                        } else if (top2 > measuredHeight) {
                            top2 = measuredHeight;
                        }
                        if (!z2 && view.getTranslationY() != f2) {
                            canvas.restore();
                        }
                        if (od2Var.f() && (b = W(view).b()) >= 0) {
                            int i5 = 0;
                            while (i5 < 20) {
                                i5++;
                                if (ra7Var != null && currentPosition != null) {
                                    int indexOf2 = ra7Var.e.indexOf(currentPosition);
                                    if (indexOf2 < 0) {
                                        break;
                                    }
                                    ra7Var.e.size();
                                    if ((currentPosition.l & 4) == 0) {
                                        b++;
                                        int i6 = indexOf2 - 1;
                                        while (i6 >= 0) {
                                            i = top2;
                                            if (((oa7) ra7Var.e.get(i6)).d < currentPosition.c) {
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
                                kg9 N = N(b);
                                if (N == null) {
                                    break;
                                }
                                View view2 = N.a;
                                top = view2.getTop();
                                if (!(view2 instanceof od2)) {
                                    break;
                                }
                                od2Var = (od2) view2;
                                float checkBoxTranslation2 = od2Var.getCheckBoxTranslation() + od2Var.getSlidingOffsetX();
                                if (z3 && checkBoxTranslation2 > f2) {
                                    checkBoxTranslation = checkBoxTranslation2;
                                }
                                if (!od2Var.f()) {
                                    break;
                                }
                                top2 = i;
                            }
                        }
                        i = top2;
                        int M = i - nm.M(42.0f) < top ? nm.M(42.0f) + top : i;
                        if (!od2Var.l()) {
                            int bottom = z2 ? od2Var.getBottom() : (int) (od2Var.getY() + od2Var.getMeasuredHeight() + od2Var.getTransitionParams().j0);
                            if (M > bottom) {
                                M = bottom;
                            }
                        }
                        canvas.save();
                        if (checkBoxTranslation != f2) {
                            canvas.translate(checkBoxTranslation, f2);
                        }
                        if (od2Var.getCurrentMessagesGroup() != null && od2Var.getCurrentMessagesGroup().m.j) {
                            M = (int) (M - od2Var.getTranslationY());
                        }
                        avatarImage.P0 = M - nm.M(40.0f);
                        if (od2Var.a()) {
                            avatarImage.setAlpha(od2Var.getAlpha());
                            canvas.scale(od2Var.getScaleX(), od2Var.getScaleY(), od2Var.getPivotX() + od2Var.getX(), od2Var.getY() + (od2Var.getHeight() >> 1));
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
                this.i3.add(od2Var);
            }
            if ((currentPosition == null || (currentPosition.a == 0 && currentPosition.c == 0)) && od2Var.s2()) {
                this.j3.add(od2Var);
            }
            if (currentPosition == null) {
            }
            if (currentPosition != null) {
            }
            this.k3.add(od2Var);
            if (currentPosition != null) {
            }
            this.l3.add(od2Var);
            avatarImage = od2Var.getAvatarImage();
            if (avatarImage != null) {
            }
        }
        f = 0.0f;
        if (view.getTranslationY() != f) {
        }
        return drawChild;
    }
}
