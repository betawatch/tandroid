// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ov extends ch9 {
    public final /* synthetic */ byte i3;
    public final /* synthetic */ Object j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov(u54 u54Var, Context context, s54 s54Var) {
        super(context, null);
        this.i3 = (byte) 16;
        this.j3 = u54Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(nm.M(4.0f));
        ane.l(this, 20, yle.c6, this.r2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        lt ltVar = new lt((byte) 6);
        ltVar.i1(0);
        setLayoutManager(ltVar);
        setAdapter(s54Var);
    }

    @Override // ch9
    public final boolean C1(View view) {
        switch (this.i3) {
            case 21:
                return !(view instanceof am4) || ((am4) view).getDraggingProgress() <= 0.0f;
            default:
                return super.C1(view);
        }
    }

    @Override // ch9
    public final boolean L0(float f) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 8:
                w22 w22Var = ((j42) obj).d;
                return f >= ((float) ((nm.M(30.0f) + w22Var.i3.b[0]) + (!w22Var.o1 ? w22Var.W.c : 0)));
            case 11:
                w22 w22Var2 = ((u82) obj).d;
                return f >= ((float) ((nm.M(30.0f) + w22Var2.i3.b[0]) + (!w22Var2.o1 ? w22Var2.W.c : 0)));
            default:
                return super.L0(f);
        }
    }

    @Override // ch9
    public final boolean M0(View view) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 3:
                return view != ((t81) obj).a0;
            case 18:
                cl4 cl4Var = (cl4) obj;
                return cl4Var.isEnabled() && cl4Var.N.c();
            default:
                return super.M0(view);
        }
    }

    @Override // ch9
    public final boolean O0(View view, float f, float f2) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 2:
                return ((d01) obj).A0(view, f, f2);
            case 18:
                if (((cl4) obj).n) {
                    int M = nm.M(6.0f);
                    RectF rectF = ((zk4) view).f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        return false;
                    }
                }
                return true;
            default:
                return super.O0(view, f, f2);
        }
    }

    @Override // ch9
    public final Integer d1(int i) {
        int i2;
        byte b = this.i3;
        Object obj = this.j3;
        ule uleVar = this.r2;
        switch (b) {
            case 14:
                i2 = ((DataSettingsActivity) obj).resetDownloadRow;
                return i == i2 ? Integer.valueOf(yle.q1(0.1f, yle.u0(yle.j7, uleVar))) : Integer.valueOf(yle.u0(yle.c6, uleVar));
            case 17:
                ArrayList arrayList = ((ik4) obj).T;
                ak4 ak4Var = (i < 0 || i >= arrayList.size()) ? null : (ak4) arrayList.get(i);
                return (ak4Var == null || !ak4Var.l) ? Integer.valueOf(yle.u0(yle.c6, uleVar)) : Integer.valueOf(yle.q1(0.12f, yle.u0(yle.j7, uleVar)));
            case 27:
                return 0;
            default:
                return super.d1(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x014c  */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v8, types: [boolean, int] */
    @Override // ch9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        mg6 mg6Var;
        wc7 wc7Var;
        int i;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        ov ovVar;
        xb7 currentMessagesGroup;
        int backgroundDrawableLeft;
        int backgroundDrawableRight;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        xb7 currentMessagesGroup2;
        byte b = this.i3;
        float f = 0.0f;
        boolean z = false;
        boolean z2 = true;
        Object obj = this.j3;
        switch (b) {
            case 1:
                ty1 ty1Var = (ty1) obj;
                ov ovVar2 = ty1Var.c;
                if (ovVar2.getLayoutManager() != null && ovVar2.getAdapter() != null && ovVar2.getAdapter().b() != 0) {
                    float M = ty1Var.h - nm.M(8.0f);
                    ty1Var.e = M - nm.M(16.0f);
                    in0 in0Var = ty1Var.r;
                    if (in0Var != null) {
                        in0Var.draw(canvas);
                    }
                    RectF rectF = nm.P;
                    rectF.set((getMeasuredWidth() / 2.0f) - nm.M(12.0f), M - nm.M(4.0f), (getMeasuredWidth() / 2.0f) + nm.M(12.0f), M);
                    canvas.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), ty1Var.d);
                    super.dispatchDraw(canvas);
                    break;
                } else {
                    super.dispatchDraw(canvas);
                    break;
                }
            case 4:
                super.dispatchDraw(canvas);
                ((ea1) obj).J = false;
                break;
            case 19:
                if (getAdapter() == ((vl4) obj).b0) {
                    for (int i11 = 0; i11 < getChildCount(); i11++) {
                        if (W(getChildAt(i11)).f == 1) {
                            canvas.save();
                            canvas.translate(getChildAt(i11).getX(), (getChildAt(i11).getY() - getChildAt(i11).getMeasuredHeight()) + nm.M(2.0f));
                            getChildAt(i11).draw(canvas);
                            canvas.restore();
                            invalidate();
                        }
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 25:
                super.dispatchDraw(canvas);
                yi5 yi5Var = (yi5) obj;
                if (yi5Var.D0 != null && yi5Var.E0 >= 1.0f) {
                    canvas.save();
                    int measuredHeight = yi5Var.D0.getMeasuredHeight();
                    aVar = ((e) yi5Var).actionBar;
                    canvas.translate(0.0f, -(measuredHeight - aVar.getMeasuredHeight()));
                    yi5Var.D0.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            case 27:
                if8 if8Var = (if8) obj;
                int i12 = -1;
                if (!if8Var.j0) {
                    int i13 = 0;
                    while (true) {
                        if (i13 < getChildCount()) {
                            View childAt = getChildAt(i13);
                            if (!(childAt instanceof hg6) || (mg6Var = ((hg6) childAt).O) == null) {
                                i13++;
                            } else {
                                i12 = mg6Var.a;
                            }
                        }
                    }
                }
                if (i12 > if8Var.J) {
                    if8Var.J = i12;
                    zo2 zo2Var = if8Var.m0.B1;
                    if (zo2Var != null) {
                        zo2Var.setCount(if8Var.getUnreadMessagesCount());
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 28:
                lk6 lk6Var = (lk6) obj;
                RectF rectF2 = lk6Var.d0;
                if (lk6Var.c0 != null) {
                    int M2 = nm.M(12.0f);
                    lk6Var.c0.setBounds(-M2, lk6Var.e0 - M2, getWidth() + M2, getHeight() + M2);
                    lk6Var.c0.draw(canvas);
                    byte b2 = lk6Var.Q0;
                    if (b2 == 0 || b2 == 1) {
                        int M3 = nm.M(36.0f);
                        rectF2.set((getWidth() - M3) / 2.0f, nm.M(10.0f) + lk6Var.e0, (getWidth() + M3) / 2.0f, nm.M(4.0f) + r7);
                        yle.q0.setColor(lk6Var.getThemedColor(yle.rj));
                        canvas.drawRoundRect(rectF2, nm.M(2.0f), nm.M(2.0f), yle.q0);
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 29:
                wc7 wc7Var2 = (wc7) obj;
                qa1 qa1Var = wc7Var2.b;
                for (int i14 = 0; i14 < getChildCount(); i14++) {
                    View childAt2 = getChildAt(i14);
                    if (childAt2 instanceof pd2) {
                        ((pd2) childAt2).R3(qa1Var.getMeasuredWidth(), qa1Var.getBackgroundSizeY());
                    }
                }
                int childCount = getChildCount();
                xb7 xb7Var = null;
                for (int i15 = 0; i15 < childCount; i15++) {
                    View childAt3 = getChildAt(i15);
                    if ((childAt3 instanceof pd2) && ((currentMessagesGroup2 = ((pd2) childAt3).getCurrentMessagesGroup()) == null || currentMessagesGroup2 != xb7Var)) {
                        xb7Var = currentMessagesGroup2;
                    }
                }
                int i16 = 0;
                while (i16 < 3) {
                    cd7 cd7Var = wc7Var2.g0;
                    ArrayList arrayList2 = cd7Var.I;
                    ov ovVar3 = wc7Var2.f;
                    cd7Var.I.clear();
                    int i17 = 2;
                    if (i16 != 2 || ovVar3.Z1) {
                        int i18 = z ? 1 : 0;
                        ?? r15 = z;
                        while (i18 < childCount) {
                            View childAt4 = ovVar3.getChildAt(i18);
                            if (childAt4 instanceof pd2) {
                                pd2 pd2Var = (pd2) childAt4;
                                if (childAt4.getY() <= ovVar3.getHeight() && childAt4.getY() + childAt4.getHeight() >= f && (currentMessagesGroup = pd2Var.getCurrentMessagesGroup()) != null) {
                                    wb7 wb7Var = currentMessagesGroup.m;
                                    if ((i16 != 0 || currentMessagesGroup.d.size() != z2) && ((i16 != z2 || wb7Var.i) && ((i16 != 0 || !pd2Var.getMessageObject().Z) && (i16 != z2 || pd2Var.getMessageObject().Z)))) {
                                        boolean z3 = pd2Var.lb;
                                        if (i16 == i17) {
                                            if (!z3) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                                wb7Var.a = r15;
                                                wb7Var.b = r15;
                                                wb7Var.c = r15;
                                                wb7Var.d = r15;
                                                wb7Var.l = r15;
                                                wb7Var.k = r15;
                                                wb7Var.m = pd2Var;
                                                arrayList2.add(currentMessagesGroup);
                                            }
                                            wb7Var.k = pd2Var.Y2();
                                            wb7Var.l = pd2Var.X2();
                                            backgroundDrawableLeft = pd2Var.getBackgroundDrawableLeft() + pd2Var.getLeft();
                                            backgroundDrawableRight = pd2Var.getBackgroundDrawableRight() + pd2Var.getLeft();
                                            int backgroundDrawableTop = pd2Var.getBackgroundDrawableTop() + pd2Var.getPaddingTop() + pd2Var.getTop();
                                            int backgroundDrawableBottom = pd2Var.getBackgroundDrawableBottom() + pd2Var.getPaddingTop() + pd2Var.getTop();
                                            if ((pd2Var.getCurrentPosition().l & 4) == 0) {
                                                backgroundDrawableTop -= nm.M(10.0f);
                                            }
                                            i5 = backgroundDrawableTop;
                                            if ((pd2Var.getCurrentPosition().l & 8) == 0) {
                                                backgroundDrawableBottom = nm.M(10.0f) + backgroundDrawableBottom;
                                            }
                                            i6 = backgroundDrawableBottom;
                                            if (pd2Var.lb) {
                                                wb7Var.m = pd2Var;
                                            }
                                            i7 = wb7Var.b;
                                            if (i7 != 0 || i5 < i7) {
                                                wb7Var.b = i5;
                                            }
                                            i8 = wb7Var.d;
                                            if (i8 != 0 || i6 > i8) {
                                                wb7Var.d = i6;
                                            }
                                            i9 = wb7Var.a;
                                            if (i9 != 0 || backgroundDrawableLeft < i9) {
                                                wb7Var.a = backgroundDrawableLeft;
                                            }
                                            i10 = wb7Var.c;
                                            if (i10 != 0 || backgroundDrawableRight > i10) {
                                                wb7Var.c = backgroundDrawableRight;
                                            }
                                        } else {
                                            if (z3) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                            }
                                            wb7Var.k = pd2Var.Y2();
                                            wb7Var.l = pd2Var.X2();
                                            backgroundDrawableLeft = pd2Var.getBackgroundDrawableLeft() + pd2Var.getLeft();
                                            backgroundDrawableRight = pd2Var.getBackgroundDrawableRight() + pd2Var.getLeft();
                                            int backgroundDrawableTop2 = pd2Var.getBackgroundDrawableTop() + pd2Var.getPaddingTop() + pd2Var.getTop();
                                            int backgroundDrawableBottom2 = pd2Var.getBackgroundDrawableBottom() + pd2Var.getPaddingTop() + pd2Var.getTop();
                                            if ((pd2Var.getCurrentPosition().l & 4) == 0) {
                                            }
                                            i5 = backgroundDrawableTop2;
                                            if ((pd2Var.getCurrentPosition().l & 8) == 0) {
                                            }
                                            i6 = backgroundDrawableBottom2;
                                            if (pd2Var.lb) {
                                            }
                                            i7 = wb7Var.b;
                                            if (i7 != 0) {
                                            }
                                            wb7Var.b = i5;
                                            i8 = wb7Var.d;
                                            if (i8 != 0) {
                                            }
                                            wb7Var.d = i6;
                                            i9 = wb7Var.a;
                                            if (i9 != 0) {
                                            }
                                            wb7Var.a = backgroundDrawableLeft;
                                            i10 = wb7Var.c;
                                            if (i10 != 0) {
                                            }
                                            wb7Var.c = backgroundDrawableRight;
                                        }
                                    }
                                }
                            }
                            i18++;
                            i17 = 2;
                            f = 0.0f;
                            r15 = 0;
                        }
                        int i19 = 0;
                        ArrayList arrayList3 = arrayList2;
                        while (i19 < arrayList3.size()) {
                            xb7 xb7Var2 = (xb7) arrayList3.get(i19);
                            if (xb7Var2 == null) {
                                wc7Var = wc7Var2;
                                i2 = i16;
                                arrayList = arrayList3;
                                ovVar = ovVar3;
                                i3 = i19;
                                i4 = childCount;
                            } else {
                                wb7 wb7Var2 = xb7Var2.m;
                                float a2 = wb7Var2.m.a2(z2);
                                float f2 = wb7Var2.a + a2 + wb7Var2.e;
                                float f3 = wb7Var2.b + wb7Var2.f;
                                float f4 = wb7Var2.c + a2 + wb7Var2.g;
                                float f5 = wb7Var2.d + wb7Var2.h;
                                if (!wb7Var2.j) {
                                    f3 += wb7Var2.m.getTranslationY();
                                    f5 += wb7Var2.m.getTranslationY();
                                }
                                if (f3 < (-nm.M(20.0f))) {
                                    f3 = -nm.M(20.0f);
                                }
                                float f6 = f3;
                                if (f5 > nm.M(20.0f) + ovVar3.getMeasuredHeight()) {
                                    f5 = nm.M(20.0f) + ovVar3.getMeasuredHeight();
                                }
                                boolean z4 = (wb7Var2.m.getScaleX() == 1.0f && wb7Var2.m.getScaleY() == 1.0f) ? false : true;
                                if (z4) {
                                    canvas.save();
                                    wc7Var = wc7Var2;
                                    i = childCount;
                                    i2 = i16;
                                    canvas.scale(wb7Var2.m.getScaleX(), wb7Var2.m.getScaleY(), oq1.x(f4, f2, 2.0f, f2), oq1.x(f5, f6, 2.0f, f6));
                                } else {
                                    wc7Var = wc7Var2;
                                    i = childCount;
                                    i2 = i16;
                                }
                                arrayList = arrayList3;
                                float f7 = f5;
                                i3 = i19;
                                i4 = i;
                                ovVar = ovVar3;
                                wb7Var2.m.L0(canvas, (int) f2, (int) f6, (int) f4, (int) f5, wb7Var2.k, wb7Var2.l, false, 0);
                                wb7Var2.m = null;
                                wb7Var2.o = xb7Var2.c;
                                if (z4) {
                                    canvas.restore();
                                    for (int i20 = 0; i20 < i4; i20++) {
                                        View childAt5 = ovVar.getChildAt(i20);
                                        if (childAt5 instanceof pd2) {
                                            pd2 pd2Var2 = (pd2) childAt5;
                                            if (pd2Var2.getCurrentMessagesGroup() == xb7Var2) {
                                                int left = pd2Var2.getLeft();
                                                int top = pd2Var2.getTop();
                                                childAt5.setPivotX(((f4 - f2) / 2.0f) + (f2 - left));
                                                childAt5.setPivotY(((f7 - f6) / 2.0f) + (f6 - top));
                                            }
                                        }
                                    }
                                }
                            }
                            childCount = i4;
                            ovVar3 = ovVar;
                            i16 = i2;
                            arrayList3 = arrayList;
                            z2 = true;
                            i19 = i3 + 1;
                            wc7Var2 = wc7Var;
                        }
                    }
                    i16++;
                    childCount = childCount;
                    wc7Var2 = wc7Var2;
                    z2 = true;
                    f = 0.0f;
                    z = false;
                }
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // ch9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ie ieVar;
        ci9 N;
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    b62 b62Var = (b62) obj;
                    if (motionEvent.getY() < b62Var.N0 && (ieVar = b62Var.h0) != null && ieVar.getVisibility() == 0 && (N = N(0)) != null) {
                        if (motionEvent.getY() >= nm.M(32.0f) + Math.max(0, N.a.getTop())) {
                        }
                    }
                }
                break;
            case 22:
                if (!((dz4) obj).O) {
                    break;
                }
                break;
            case 23:
                c25 c25Var = (c25) obj;
                if (motionEvent.getActionMasked() == 0) {
                    c25Var.Q1 = motionEvent.getY() < ((float) (c25Var.B0() + c25Var.O1));
                    ValueAnimator valueAnimator = c25Var.S1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                }
                break;
            case 27:
                if (!((if8) obj).j0) {
                    break;
                }
                break;
            case 28:
                if (motionEvent.getActionMasked() != 0 || motionEvent.getY() >= ((lk6) obj).e0) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01cd  */
    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        pd2 pd2Var;
        ImageReceiver avatarImage;
        boolean z;
        int y;
        int b;
        byte b2 = this.i3;
        Object obj = this.j3;
        switch (b2) {
            case 5:
                kh1 kh1Var = (kh1) obj;
                if (view instanceof xd2) {
                    canvas.save();
                    canvas.translate(view.getX(), view.getY());
                    ((xd2) view).a(canvas);
                    canvas.restore();
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if ((view instanceof pd2) && (avatarImage = (pd2Var = (pd2) view).getAvatarImage()) != null) {
                    if (!pd2Var.getMessageObject().Z) {
                        kh1Var.w.getClass();
                        if (RecyclerView.U(pd2Var) != -1) {
                            z = true;
                            if (!pd2Var.getMessageObject().Z) {
                                avatarImage.t0(false, false);
                                break;
                            } else {
                                int y2 = (int) view.getY();
                                if (pd2Var.l() && (b = kh1Var.w.W(view).b()) >= 0) {
                                    if (kh1Var.w.N(b + 1) != null) {
                                        avatarImage.t0(false, false);
                                        break;
                                    }
                                }
                                float checkBoxTranslation = pd2Var.getCheckBoxTranslation() + pd2Var.getSlidingOffsetX();
                                int layoutHeight = pd2Var.getLayoutHeight() + ((int) view.getY());
                                int measuredHeight = kh1Var.w.getMeasuredHeight() - kh1Var.w.getPaddingBottom();
                                if (layoutHeight > measuredHeight) {
                                    layoutHeight = measuredHeight;
                                }
                                if (pd2Var.f() && (r2 = kh1Var.w.W(view).b()) >= 0) {
                                    int i = 0;
                                    while (i < 20) {
                                        i++;
                                        int b3 = b3 - 1;
                                        ci9 N = kh1Var.w.N(b3);
                                        if (N != null) {
                                            View view2 = N.a;
                                            int top = view2.getTop();
                                            if (view2 instanceof pd2) {
                                                pd2Var = (pd2) view2;
                                                if (pd2Var.f()) {
                                                    y2 = top;
                                                }
                                            }
                                            y2 = top;
                                        }
                                    }
                                }
                                if (layoutHeight - nm.M(48.0f) < y2) {
                                    layoutHeight = nm.M(48.0f) + y2;
                                }
                                if (!pd2Var.l() && layoutHeight > (y = (int) (pd2Var.getY() + pd2Var.getMeasuredHeight()))) {
                                    layoutHeight = y;
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                    canvas.translate(checkBoxTranslation, 0.0f);
                                }
                                if (pd2Var.getCurrentMessagesGroup() != null && pd2Var.getCurrentMessagesGroup().m.j) {
                                    layoutHeight = (int) (layoutHeight - pd2Var.getTranslationY());
                                }
                                if (z) {
                                    avatarImage.P0 = layoutHeight - nm.M(44.0f);
                                }
                                if (pd2Var.a()) {
                                    avatarImage.setAlpha(pd2Var.getAlpha());
                                    canvas.scale(pd2Var.getScaleX(), pd2Var.getScaleY(), pd2Var.getPivotX() + pd2Var.getX(), pd2Var.getY() + (pd2Var.getHeight() >> 1));
                                } else {
                                    avatarImage.setAlpha(1.0f);
                                }
                                if (z) {
                                    avatarImage.t0(true, false);
                                }
                                avatarImage.g(canvas);
                                canvas.restore();
                                break;
                            }
                        }
                    }
                    z = false;
                    if (!pd2Var.getMessageObject().Z) {
                    }
                }
                break;
            case 19:
                if (getAdapter() != ((vl4) obj).b0 || W(view).f != 1) {
                    break;
                }
                break;
            case 24:
                sg5 sg5Var = (sg5) view;
                og5 og5Var = (og5) obj;
                qx qxVar = og5Var.I1;
                ye5 ye5Var = og5Var.S3;
                if (ye5Var.r == null && !og5Var.C4.k()) {
                    sg5Var.setAlpha(1.0f);
                    sg5Var.setTranslationX(0.0f);
                    sg5Var.setTranslationY(0.0f);
                }
                ov ovVar = og5Var.d4;
                sg5Var.getClass();
                ovVar.getClass();
                if (RecyclerView.U(sg5Var) != -1 || sg5Var.getRenderer() == null) {
                    if (sg5Var.getTranslationY() != 0.0f && sg5Var.getRenderer() != null && sg5Var.getRenderer().c != null) {
                        float top2 = qxVar.getTop() - getTop();
                        float measuredHeight2 = qxVar.getMeasuredHeight() + top2;
                        float f = ye5Var.c;
                        canvas.save();
                        float f2 = 1.0f - f;
                        canvas.clipRect(0.0f, top2 * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight2 * f2));
                        boolean drawChild2 = super.drawChild(canvas, view, j);
                        canvas.restore();
                        break;
                    } else {
                        break;
                    }
                }
                break;
            case 29:
                if (!(view instanceof pd2)) {
                    break;
                } else {
                    pd2 pd2Var2 = (pd2) view;
                    boolean drawChild3 = super.drawChild(canvas, view, j);
                    pd2Var2.T0(canvas);
                    canvas.save();
                    canvas.translate(pd2Var2.getX(), pd2Var2.getY());
                    canvas.save();
                    canvas.scale(pd2Var2.getScaleX(), pd2Var2.getScaleY(), pd2Var2.getPivotX(), pd2Var2.getPivotY());
                    pd2Var2.e1(canvas, true);
                    pd2Var2.j3(true);
                    pd2Var2.i1(canvas);
                    if (pd2Var2.getCurrentMessagesGroup() == null || ((pd2Var2.getCurrentPosition() != null && (((pd2Var2.getCurrentPosition().l & pd2Var2.z()) != 0 && (pd2Var2.getCurrentPosition().l & 1) != 0) || (pd2Var2.getCurrentMessagesGroup() != null && pd2Var2.getCurrentMessagesGroup().i))) || pd2Var2.getTransitionParams().x0)) {
                        pd2Var2.R0(pd2Var2.getAlpha(), canvas, false);
                        pd2Var2.s1(canvas, pd2Var2.getAlpha(), null);
                        pd2Var2.W0(canvas, pd2Var2.getAlpha());
                    }
                    if (pd2Var2.getCurrentMessagesGroup() != null || pd2Var2.getTransitionParams().x0) {
                        pd2Var2.j1(canvas, pd2Var2.getAlpha());
                    }
                    if ((pd2Var2.getCurrentPosition() != null && pd2Var2.getCurrentPosition().h) || pd2Var2.getTransitionParams().x0) {
                        pd2Var2.D1(pd2Var2.getAlpha(), canvas, true);
                    }
                    pd2Var2.l1(canvas);
                    canvas.restore();
                    pd2Var2.getTransitionParams().d();
                    canvas.restore();
                    break;
                }
                break;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 13:
                super.invalidate();
                View view = ((vh2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 27:
                super.invalidate();
                ((if8) obj).invalidate();
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.i3) {
            case 6:
                super.onAttachedToWindow();
                qk7 qk7Var = ((yv1) this.j3).f4;
                if (qk7Var != null) {
                    ex7.f(qk7Var.r).b(qk7Var, ex7.G5);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.i3) {
            case 6:
                super.onDetachedFromWindow();
                qk7 qk7Var = ((yv1) this.j3).f4;
                if (qk7Var != null) {
                    nm.r(qk7Var.I);
                    ex7.f(qk7Var.r).n(qk7Var, ex7.G5);
                    break;
                }
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((u32) obj).d.i3.b[0] - nm.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((p72) obj).b0 == null) {
                    break;
                }
                break;
            case 12:
                if (!((mf2) obj).L) {
                    break;
                }
                break;
            case 15:
                f04 f04Var = (f04) obj;
                boolean h = oy2.e().h(motionEvent, f04Var.b, f04Var.f, this.r2);
                if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                    break;
                }
                break;
            case 16:
                if (getParent() != null && getParent().getParent() != null) {
                    getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1) || canScrollHorizontally(1));
                    ((u54) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                break;
            case 22:
                if (!((dz4) obj).O) {
                    break;
                }
                break;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        dc7 dc7Var;
        byte b = this.i3;
        int i6 = 0;
        Object[] objArr = 0;
        Object obj = this.j3;
        switch (b) {
            case 2:
                ((d01) obj).z0();
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 5:
                kh1 kh1Var = (kh1) obj;
                if (kh1Var.w != null && kh1Var.y != null && (i5 = kh1Var.R0) >= 0) {
                    if (kh1Var.Q0 != 0) {
                        while (true) {
                            ih1 ih1Var = kh1Var.I;
                            if (i6 < ih1Var.d) {
                                if (i6 < ih1Var.f || i6 >= ih1Var.h) {
                                    dc7Var = null;
                                } else {
                                    ArrayList arrayList = ih1Var.n.t0;
                                    dc7Var = (dc7) arrayList.get((arrayList.size() - (i6 - ih1Var.f)) - 1);
                                }
                                if (dc7Var == null || dc7Var.T != kh1Var.Q0) {
                                    i6++;
                                } else {
                                    i5 = i6;
                                }
                            }
                        }
                    }
                    kh1Var.y.h1(i5, kh1Var.S0, true);
                    kh1Var.R0 = -1;
                    kh1Var.Q0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.s0().s();
                break;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                b62 b62Var = (b62) obj;
                b62Var.A0();
                b62Var.x0();
                break;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                c25 c25Var = (c25) obj;
                ValueAnimator valueAnimator = c25Var.J1;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    G1();
                }
                c25Var.G0();
                break;
            case 29:
                wc7 wc7Var = (wc7) obj;
                int i7 = wc7Var.a;
                if (wc7Var.O) {
                    if (i7 != 0) {
                        B0(0);
                    }
                    wc7Var.O = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                wc7Var.j();
                ov ovVar = wc7Var.f;
                if (wc7Var.b0) {
                    if (ovVar.computeVerticalScrollRange() > ovVar.computeVerticalScrollExtent()) {
                        wc7Var.postDelayed(new oc7(wc7Var, objArr == true ? 1 : 0), 0L);
                    }
                    wc7Var.b0 = false;
                }
                if (wc7Var.R && i7 == 0) {
                    int i8 = wc7Var.P;
                    int i9 = wc7Var.Q;
                    wc7Var.R = false;
                    post(new mu((Object) this, i8, i9, (byte) 11));
                    break;
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.i3) {
            case 27:
                int size = View.MeasureSpec.getSize(i);
                View.MeasureSpec.getSize(i2);
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, View.MeasureSpec.getMode(i2)));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.i3) {
            case 23:
                super.onSizeChanged(i, i2, i3, i4);
                for (int i5 = 0; i5 < getChildCount(); i5++) {
                    if (getChildAt(i5) instanceof y15) {
                        getChildAt(i5).forceLayout();
                    }
                }
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((u32) obj).d.i3.b[0] - nm.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((p72) obj).b0 == null) {
                    break;
                }
                break;
            case 12:
                if (!((mf2) obj).L) {
                    break;
                }
                break;
            case 21:
                byte b2 = 3;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    nm.i3(new al4(this, b2), 250L);
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        switch (this.i3) {
            case 29:
                if (i == 0) {
                    ((wc7) this.j3).e.U();
                    break;
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 10:
                p72 p72Var = (p72) obj;
                p72Var.invalidate();
                p72Var.d.q1(p72Var, i);
                o72 o72Var = p72Var.P;
                boolean z = true;
                int i2 = 0;
                boolean z2 = o72Var.y == null;
                if (z2) {
                    o72Var.y = o72Var.d();
                } else {
                    boolean[] d = o72Var.d();
                    if (d.length == o72Var.y.length) {
                        while (true) {
                            if (i2 >= d.length) {
                                z = z2;
                            } else if (d[i2] == o72Var.y[i2]) {
                                i2++;
                            }
                        }
                    }
                    z2 = z;
                }
                if (z2) {
                    o72Var.invalidate();
                    break;
                }
                break;
            case 11:
                break;
            case 29:
                ((wc7) obj).e.F();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        switch (this.i3) {
            case 17:
                return false;
            default:
                return super.requestFocus(i, rect);
        }
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 0:
                if (!((vv) obj).r) {
                    super.requestLayout();
                    break;
                }
                break;
            case 20:
                if (!((xl4) obj).r1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 26:
                if (!((z26) obj).s1) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.i3) {
            case 18:
                super.setAlpha(f);
                ((cl4) this.j3).invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    private final void I1(int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ov(Object obj, Context context, ule uleVar, byte b) {
        super(context, uleVar);
        this.i3 = b;
        this.j3 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ov(byte b, Context context, Object obj) {
        super(context, null);
        this.i3 = b;
        this.j3 = obj;
    }
}
