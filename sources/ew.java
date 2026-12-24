// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ew extends uo9 {
    public final /* synthetic */ byte i3;
    public final /* synthetic */ Object j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ew(p94 p94Var, Context context, n94 n94Var) {
        super(context, null);
        this.i3 = (byte) 16;
        this.j3 = p94Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(cn.M(4.0f));
        n9c.l(this, 20, l8c.c6, this.r2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        au auVar = new au((byte) 6);
        auVar.i1(0);
        setLayoutManager(auVar);
        setAdapter(n94Var);
    }

    @Override // uo9
    public final boolean C1(View view) {
        switch (this.i3) {
            case 21:
                return !(view instanceof cq4) || ((cq4) view).getDraggingProgress() <= 0.0f;
            default:
                return super.C1(view);
        }
    }

    @Override // uo9
    public final boolean L0(float f) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 8:
                a52 a52Var = ((n62) obj).d;
                return f >= ((float) ((cn.M(30.0f) + a52Var.i3.b[0]) + (!a52Var.o1 ? a52Var.W.c : 0)));
            case 11:
                a52 a52Var2 = ((ab2) obj).d;
                return f >= ((float) ((cn.M(30.0f) + a52Var2.i3.b[0]) + (!a52Var2.o1 ? a52Var2.W.c : 0)));
            default:
                return super.L0(f);
        }
    }

    @Override // uo9
    public final boolean M0(View view) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 3:
                return view != ((da1) obj).a0;
            case 18:
                bp4 bp4Var = (bp4) obj;
                return bp4Var.isEnabled() && bp4Var.N.b();
            default:
                return super.M0(view);
        }
    }

    @Override // uo9
    public final boolean O0(View view, float f, float f2) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 2:
                return ((k11) obj).A0(view, f, f2);
            case 18:
                if (((bp4) obj).n) {
                    int M = cn.M(6.0f);
                    RectF rectF = ((zo4) view).f;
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

    @Override // uo9
    public final Integer d1(int i) {
        int i2;
        byte b = this.i3;
        Object obj = this.j3;
        h8c h8cVar = this.r2;
        switch (b) {
            case 14:
                i2 = ((DataSettingsActivity) obj).resetDownloadRow;
                return i == i2 ? Integer.valueOf(l8c.q1(0.1f, l8c.u0(l8c.j7, h8cVar))) : Integer.valueOf(l8c.u0(l8c.c6, h8cVar));
            case 17:
                ArrayList arrayList = ((go4) obj).T;
                yn4 yn4Var = (i < 0 || i >= arrayList.size()) ? null : (yn4) arrayList.get(i);
                return (yn4Var == null || !yn4Var.l) ? Integer.valueOf(l8c.u0(l8c.c6, h8cVar)) : Integer.valueOf(l8c.q1(0.12f, l8c.u0(l8c.j7, h8cVar)));
            case 25:
                return 0;
            default:
                return super.d1(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ea  */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v8, types: [boolean, int] */
    @Override // uo9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        vm6 vm6Var;
        aj7 aj7Var;
        int i;
        int i2;
        ArrayList arrayList;
        int i3;
        float f;
        int i4;
        ew ewVar;
        ai7 currentMessagesGroup;
        int i5;
        int backgroundDrawableLeft;
        int backgroundDrawableRight;
        int backgroundDrawableTop;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        ai7 currentMessagesGroup2;
        View view;
        byte b = this.i3;
        float f2 = 0.0f;
        float f3 = 2.0f;
        boolean z = false;
        Object obj = this.j3;
        switch (b) {
            case 1:
                u02 u02Var = (u02) obj;
                ew ewVar2 = u02Var.c;
                if (ewVar2.getLayoutManager() != null && ewVar2.getAdapter() != null && ewVar2.getAdapter().b() != 0) {
                    float M = u02Var.h - cn.M(8.0f);
                    u02Var.e = M - cn.M(16.0f);
                    io0 io0Var = u02Var.r;
                    if (io0Var != null) {
                        io0Var.draw(canvas);
                    }
                    RectF rectF = cn.P;
                    rectF.set((getMeasuredWidth() / 2.0f) - cn.M(12.0f), M - cn.M(4.0f), (getMeasuredWidth() / 2.0f) + cn.M(12.0f), M);
                    canvas.drawRoundRect(rectF, cn.M(4.0f), cn.M(4.0f), u02Var.d);
                    super.dispatchDraw(canvas);
                    break;
                } else {
                    super.dispatchDraw(canvas);
                    break;
                }
                break;
            case 4:
                super.dispatchDraw(canvas);
                ((ob1) obj).J = false;
                break;
            case 19:
                if (getAdapter() == ((xp4) obj).b0) {
                    for (int i11 = 0; i11 < getChildCount(); i11++) {
                        if (W(getChildAt(i11)).f == 1) {
                            canvas.save();
                            canvas.translate(getChildAt(i11).getX(), (getChildAt(i11).getY() - getChildAt(i11).getMeasuredHeight()) + cn.M(2.0f));
                            getChildAt(i11).draw(canvas);
                            canvas.restore();
                            invalidate();
                        }
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 24:
                super.dispatchDraw(canvas);
                qo5 qo5Var = (qo5) obj;
                if (qo5Var.D0 != null && qo5Var.E0 >= 1.0f) {
                    canvas.save();
                    int measuredHeight = qo5Var.D0.getMeasuredHeight();
                    aVar = ((e) qo5Var).actionBar;
                    canvas.translate(0.0f, -(measuredHeight - aVar.getMeasuredHeight()));
                    qo5Var.D0.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            case 25:
                yl8 yl8Var = (yl8) obj;
                int i12 = -1;
                if (!yl8Var.j0) {
                    int i13 = 0;
                    while (true) {
                        if (i13 < getChildCount()) {
                            View childAt = getChildAt(i13);
                            if (!(childAt instanceof qm6) || (vm6Var = ((qm6) childAt).O) == null) {
                                i13++;
                            } else {
                                i12 = vm6Var.a;
                            }
                        }
                    }
                }
                if (i12 > yl8Var.J) {
                    yl8Var.J = i12;
                    vr2 vr2Var = yl8Var.m0.B1;
                    if (vr2Var != null) {
                        vr2Var.setCount(yl8Var.getUnreadMessagesCount());
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 26:
                eq6 eq6Var = (eq6) obj;
                RectF rectF2 = eq6Var.d0;
                if (eq6Var.c0 != null) {
                    int M2 = cn.M(12.0f);
                    eq6Var.c0.setBounds(-M2, eq6Var.e0 - M2, getWidth() + M2, getHeight() + M2);
                    eq6Var.c0.draw(canvas);
                    byte b2 = eq6Var.Q0;
                    if (b2 == 0 || b2 == 1) {
                        int M3 = cn.M(36.0f);
                        rectF2.set((getWidth() - M3) / 2.0f, cn.M(10.0f) + eq6Var.e0, (getWidth() + M3) / 2.0f, cn.M(4.0f) + r7);
                        l8c.q0.setColor(eq6Var.getThemedColor(l8c.rj));
                        canvas.drawRoundRect(rectF2, cn.M(2.0f), cn.M(2.0f), l8c.q0);
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 27:
                int i14 = 1;
                aj7 aj7Var2 = (aj7) obj;
                ac1 ac1Var = aj7Var2.b;
                for (int i15 = 0; i15 < getChildCount(); i15++) {
                    View childAt2 = getChildAt(i15);
                    if (childAt2 instanceof eg2) {
                        ((eg2) childAt2).O3(ac1Var.getMeasuredWidth(), ac1Var.getBackgroundSizeY());
                    }
                }
                int childCount = getChildCount();
                ai7 ai7Var = null;
                for (int i16 = 0; i16 < childCount; i16++) {
                    View childAt3 = getChildAt(i16);
                    if ((childAt3 instanceof eg2) && ((currentMessagesGroup2 = ((eg2) childAt3).getCurrentMessagesGroup()) == null || currentMessagesGroup2 != ai7Var)) {
                        ai7Var = currentMessagesGroup2;
                    }
                }
                int i17 = 0;
                while (i17 < 3) {
                    gj7 gj7Var = aj7Var2.g0;
                    ArrayList arrayList2 = gj7Var.I;
                    ew ewVar3 = aj7Var2.f;
                    gj7Var.I.clear();
                    int i18 = 2;
                    if (i17 != 2 || ewVar3.Z1) {
                        int i19 = z ? 1 : 0;
                        ?? r15 = z;
                        while (i19 < childCount) {
                            View childAt4 = ewVar3.getChildAt(i19);
                            if (childAt4 instanceof eg2) {
                                eg2 eg2Var = (eg2) childAt4;
                                if (childAt4.getY() <= ewVar3.getHeight() && childAt4.getY() + childAt4.getHeight() >= f2 && (currentMessagesGroup = eg2Var.getCurrentMessagesGroup()) != null) {
                                    zh7 zh7Var = currentMessagesGroup.m;
                                    if (i17 == 0) {
                                        i5 = i14;
                                        if (currentMessagesGroup.d.size() == i5) {
                                        }
                                    } else {
                                        i5 = i14;
                                    }
                                    if ((i17 != i5 || zh7Var.i) && ((i17 != 0 || !eg2Var.getMessageObject().Z) && (i17 != 1 || eg2Var.getMessageObject().Z))) {
                                        boolean z2 = eg2Var.Ya;
                                        if (i17 == i18) {
                                            if (!z2) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                                zh7Var.a = r15;
                                                zh7Var.b = r15;
                                                zh7Var.c = r15;
                                                zh7Var.d = r15;
                                                zh7Var.l = r15;
                                                zh7Var.k = r15;
                                                zh7Var.m = eg2Var;
                                                arrayList2.add(currentMessagesGroup);
                                            }
                                            zh7Var.k = eg2Var.V2();
                                            zh7Var.l = eg2Var.U2();
                                            backgroundDrawableLeft = eg2Var.getBackgroundDrawableLeft() + eg2Var.getLeft();
                                            backgroundDrawableRight = eg2Var.getBackgroundDrawableRight() + eg2Var.getLeft();
                                            backgroundDrawableTop = eg2Var.getBackgroundDrawableTop() + eg2Var.getPaddingTop() + eg2Var.getTop();
                                            int backgroundDrawableBottom = eg2Var.getBackgroundDrawableBottom() + eg2Var.getPaddingTop() + eg2Var.getTop();
                                            if ((eg2Var.getCurrentPosition().l & 4) == 0) {
                                                backgroundDrawableTop -= cn.M(10.0f);
                                            }
                                            if ((eg2Var.getCurrentPosition().l & 8) == 0) {
                                                backgroundDrawableBottom = cn.M(10.0f) + backgroundDrawableBottom;
                                            }
                                            i6 = backgroundDrawableBottom;
                                            if (eg2Var.Ya) {
                                                zh7Var.m = eg2Var;
                                            }
                                            i7 = zh7Var.b;
                                            if (i7 != 0 || backgroundDrawableTop < i7) {
                                                zh7Var.b = backgroundDrawableTop;
                                            }
                                            i8 = zh7Var.d;
                                            if (i8 != 0 || i6 > i8) {
                                                zh7Var.d = i6;
                                            }
                                            i9 = zh7Var.a;
                                            if (i9 != 0 || backgroundDrawableLeft < i9) {
                                                zh7Var.a = backgroundDrawableLeft;
                                            }
                                            i10 = zh7Var.c;
                                            if (i10 != 0 || backgroundDrawableRight > i10) {
                                                zh7Var.c = backgroundDrawableRight;
                                            }
                                        } else {
                                            if (z2) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                            }
                                            zh7Var.k = eg2Var.V2();
                                            zh7Var.l = eg2Var.U2();
                                            backgroundDrawableLeft = eg2Var.getBackgroundDrawableLeft() + eg2Var.getLeft();
                                            backgroundDrawableRight = eg2Var.getBackgroundDrawableRight() + eg2Var.getLeft();
                                            backgroundDrawableTop = eg2Var.getBackgroundDrawableTop() + eg2Var.getPaddingTop() + eg2Var.getTop();
                                            int backgroundDrawableBottom2 = eg2Var.getBackgroundDrawableBottom() + eg2Var.getPaddingTop() + eg2Var.getTop();
                                            if ((eg2Var.getCurrentPosition().l & 4) == 0) {
                                            }
                                            if ((eg2Var.getCurrentPosition().l & 8) == 0) {
                                            }
                                            i6 = backgroundDrawableBottom2;
                                            if (eg2Var.Ya) {
                                            }
                                            i7 = zh7Var.b;
                                            if (i7 != 0) {
                                            }
                                            zh7Var.b = backgroundDrawableTop;
                                            i8 = zh7Var.d;
                                            if (i8 != 0) {
                                            }
                                            zh7Var.d = i6;
                                            i9 = zh7Var.a;
                                            if (i9 != 0) {
                                            }
                                            zh7Var.a = backgroundDrawableLeft;
                                            i10 = zh7Var.c;
                                            if (i10 != 0) {
                                            }
                                            zh7Var.c = backgroundDrawableRight;
                                        }
                                    }
                                }
                            }
                            i19++;
                            i18 = 2;
                            f2 = 0.0f;
                            r15 = 0;
                            i14 = 1;
                        }
                        int i20 = 0;
                        ArrayList arrayList3 = arrayList2;
                        while (i20 < arrayList3.size()) {
                            ai7 ai7Var2 = (ai7) arrayList3.get(i20);
                            if (ai7Var2 == null) {
                                aj7Var = aj7Var2;
                                i2 = i17;
                                arrayList = arrayList3;
                                i3 = i20;
                                f = f3;
                                i4 = childCount;
                                ewVar = ewVar3;
                            } else {
                                zh7 zh7Var2 = ai7Var2.m;
                                float X1 = zh7Var2.m.X1(true);
                                float f4 = zh7Var2.a + X1 + zh7Var2.e;
                                float f5 = zh7Var2.b + zh7Var2.f;
                                float f6 = zh7Var2.g + zh7Var2.c + X1;
                                float f7 = zh7Var2.d + zh7Var2.h;
                                if (!zh7Var2.j) {
                                    f5 += zh7Var2.m.getTranslationY();
                                    f7 += zh7Var2.m.getTranslationY();
                                }
                                if (f5 < (-cn.M(20.0f))) {
                                    f5 = -cn.M(20.0f);
                                }
                                float f8 = f5;
                                if (f7 > cn.M(20.0f) + ewVar3.getMeasuredHeight()) {
                                    f7 = cn.M(20.0f) + ewVar3.getMeasuredHeight();
                                }
                                float f9 = f7;
                                boolean z3 = (zh7Var2.m.getScaleX() == 1.0f && zh7Var2.m.getScaleY() == 1.0f) ? false : true;
                                if (z3) {
                                    canvas.save();
                                    aj7Var = aj7Var2;
                                    i = childCount;
                                    i2 = i17;
                                    canvas.scale(zh7Var2.m.getScaleX(), zh7Var2.m.getScaleY(), ds1.x(f6, f4, f3, f4), ds1.x(f9, f8, f3, f8));
                                } else {
                                    aj7Var = aj7Var2;
                                    i = childCount;
                                    i2 = i17;
                                }
                                arrayList = arrayList3;
                                i3 = i20;
                                f = f3;
                                i4 = i;
                                ewVar = ewVar3;
                                zh7Var2.m.L0(canvas, (int) f4, (int) f8, (int) f6, (int) f9, zh7Var2.k, zh7Var2.l, false, 0);
                                zh7Var2.m = null;
                                zh7Var2.o = ai7Var2.c;
                                if (z3) {
                                    canvas.restore();
                                    for (int i21 = 0; i21 < i4; i21++) {
                                        View childAt5 = ewVar.getChildAt(i21);
                                        if (childAt5 instanceof eg2) {
                                            eg2 eg2Var2 = (eg2) childAt5;
                                            if (eg2Var2.getCurrentMessagesGroup() == ai7Var2) {
                                                int left = eg2Var2.getLeft();
                                                int top = eg2Var2.getTop();
                                                childAt5.setPivotX(((f6 - f4) / f) + (f4 - left));
                                                childAt5.setPivotY(((f9 - f8) / f) + (f8 - top));
                                            }
                                        }
                                    }
                                }
                            }
                            ewVar3 = ewVar;
                            childCount = i4;
                            f3 = f;
                            i17 = i2;
                            arrayList3 = arrayList;
                            i20 = i3 + 1;
                            aj7Var2 = aj7Var;
                        }
                    }
                    i17++;
                    childCount = childCount;
                    f3 = f3;
                    aj7Var2 = aj7Var2;
                    f2 = 0.0f;
                    z = false;
                    i14 = 1;
                }
                super.dispatchDraw(canvas);
                break;
            case 28:
                cl8 cl8Var = (cl8) obj;
                Paint paint = cl8Var.x;
                RectF rectF3 = cl8Var.s;
                RectF rectF4 = cl8Var.r;
                RectF rectF5 = cl8Var.n;
                di6 di6Var = cl8Var.b;
                if (!cl8Var.f.isEmpty()) {
                    float f10 = cl8Var.e.f(false, cl8Var.d);
                    double d = f10;
                    int j = Utilities.j((int) Math.floor(d), r9.size() - 1, 0);
                    int j2 = Utilities.j((int) Math.ceil(d), r9.size() - 1, 0);
                    View m = di6Var.m(j);
                    View m2 = di6Var.m(j2);
                    if (m != null) {
                        view = m;
                    } else if (m2 != null) {
                        view = m2;
                    }
                    rectF5.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                    if (m2 != null) {
                        m = m2;
                    }
                    rectF4.set(m.getLeft(), m.getTop(), m.getRight(), m.getBottom());
                    cn.Z1(f10 - j, rectF5, rectF4, rectF3);
                    paint.setColor(cl8Var.y);
                    float height = rectF3.height() / 2.0f;
                    canvas.drawRoundRect(rectF3, height, height, paint);
                    super.dispatchDraw(canvas);
                    break;
                }
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // uo9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        me meVar;
        vp9 N;
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    h82 h82Var = (h82) obj;
                    if (motionEvent.getY() < h82Var.N0 && (meVar = h82Var.h0) != null && meVar.getVisibility() == 0 && (N = N(0)) != null && motionEvent.getY() >= cn.M(32.0f) + Math.max(0, N.a.getTop())) {
                    }
                }
                break;
            case 22:
                if (!((i35) obj).O) {
                    break;
                }
                break;
            case 23:
                j65 j65Var = (j65) obj;
                if (motionEvent.getActionMasked() == 0) {
                    j65Var.N1 = motionEvent.getY() < ((float) (j65Var.L1 + j65Var.G1));
                    ValueAnimator valueAnimator = j65Var.P1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                }
                break;
            case 25:
                if (!((yl8) obj).j0) {
                    break;
                }
                break;
            case 26:
                if (motionEvent.getActionMasked() != 0 || motionEvent.getY() >= ((eq6) obj).e0) {
                    break;
                }
                break;
            case 29:
                bm9 bm9Var = (bm9) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && bm9Var.getPullingLeftProgress() > 0.95f) {
                        bm9Var.o();
                    } else if (bm9Var.F0 != 0.0f) {
                        ValueAnimator valueAnimator2 = bm9Var.C0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(bm9Var.F0, 0.0f);
                        bm9Var.C0 = ofFloat;
                        ofFloat.addUpdateListener(new f99(bm9Var, (byte) 10));
                        bm9Var.C0.setDuration(150L);
                        bm9Var.C0.start();
                    }
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0162  */
    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        eg2 eg2Var;
        ImageReceiver avatarImage;
        boolean z;
        int y;
        int b;
        byte b2 = this.i3;
        Object obj = this.j3;
        switch (b2) {
            case 5:
                aj1 aj1Var = (aj1) obj;
                if (view instanceof ng2) {
                    canvas.save();
                    canvas.translate(view.getX(), view.getY());
                    ((ng2) view).a(canvas);
                    canvas.restore();
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if ((view instanceof eg2) && (avatarImage = (eg2Var = (eg2) view).getAvatarImage()) != null) {
                    if (!eg2Var.getMessageObject().Z) {
                        aj1Var.w.getClass();
                        if (RecyclerView.U(eg2Var) != -1) {
                            z = true;
                            if (!eg2Var.getMessageObject().Z) {
                                avatarImage.u0(false, false);
                                break;
                            } else {
                                int y2 = (int) view.getY();
                                if (eg2Var.j() && (b = aj1Var.w.W(view).b()) >= 0) {
                                    if (aj1Var.w.N(b + 1) != null) {
                                        avatarImage.u0(false, false);
                                        break;
                                    }
                                }
                                float checkBoxTranslation = eg2Var.getCheckBoxTranslation() + eg2Var.getSlidingOffsetX();
                                int layoutHeight = eg2Var.getLayoutHeight() + ((int) view.getY());
                                int measuredHeight = aj1Var.w.getMeasuredHeight() - aj1Var.w.getPaddingBottom();
                                if (layoutHeight > measuredHeight) {
                                    layoutHeight = measuredHeight;
                                }
                                if (eg2Var.f() && (r12 = aj1Var.w.W(view).b()) >= 0) {
                                    int i = 0;
                                    while (i < 20) {
                                        i++;
                                        int b3 = b3 - 1;
                                        vp9 N = aj1Var.w.N(b3);
                                        if (N != null) {
                                            View view2 = N.a;
                                            int top = view2.getTop();
                                            if (view2 instanceof eg2) {
                                                eg2Var = (eg2) view2;
                                                if (eg2Var.f()) {
                                                    y2 = top;
                                                }
                                            }
                                            y2 = top;
                                        }
                                    }
                                }
                                if (layoutHeight - cn.M(48.0f) < y2) {
                                    layoutHeight = cn.M(48.0f) + y2;
                                }
                                if (!eg2Var.j() && layoutHeight > (y = (int) (eg2Var.getY() + eg2Var.getMeasuredHeight()))) {
                                    layoutHeight = y;
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                    canvas.translate(checkBoxTranslation, 0.0f);
                                }
                                if (eg2Var.getCurrentMessagesGroup() != null && eg2Var.getCurrentMessagesGroup().m.j) {
                                    layoutHeight = (int) (layoutHeight - eg2Var.getTranslationY());
                                }
                                if (z) {
                                    avatarImage.P0 = layoutHeight - cn.M(44.0f);
                                }
                                if (eg2Var.a()) {
                                    avatarImage.setAlpha(eg2Var.getAlpha());
                                    canvas.scale(eg2Var.getScaleX(), eg2Var.getScaleY(), eg2Var.getPivotX() + eg2Var.getX(), eg2Var.getY() + (eg2Var.getHeight() >> 1));
                                } else {
                                    avatarImage.setAlpha(1.0f);
                                }
                                if (z) {
                                    avatarImage.u0(true, false);
                                }
                                avatarImage.g(canvas);
                                canvas.restore();
                                break;
                            }
                        }
                    }
                    z = false;
                    if (!eg2Var.getMessageObject().Z) {
                    }
                }
                break;
            case 19:
                if (getAdapter() != ((xp4) obj).b0 || W(view).f != 1) {
                    break;
                }
                break;
            case 27:
                if (!(view instanceof eg2)) {
                    break;
                } else {
                    eg2 eg2Var2 = (eg2) view;
                    boolean drawChild2 = super.drawChild(canvas, view, j);
                    eg2Var2.T0(canvas);
                    canvas.save();
                    canvas.translate(eg2Var2.getX(), eg2Var2.getY());
                    canvas.save();
                    canvas.scale(eg2Var2.getScaleX(), eg2Var2.getScaleY(), eg2Var2.getPivotX(), eg2Var2.getPivotY());
                    eg2Var2.d1(canvas, true);
                    eg2Var2.g3(true);
                    eg2Var2.h1(canvas);
                    if (eg2Var2.getCurrentMessagesGroup() == null || ((eg2Var2.getCurrentPosition() != null && (((eg2Var2.getCurrentPosition().l & eg2Var2.z()) != 0 && (eg2Var2.getCurrentPosition().l & 1) != 0) || (eg2Var2.getCurrentMessagesGroup() != null && eg2Var2.getCurrentMessagesGroup().i))) || eg2Var2.getTransitionParams().x0)) {
                        eg2Var2.R0(eg2Var2.getAlpha(), canvas, false);
                        eg2Var2.r1(canvas, eg2Var2.getAlpha(), null);
                        eg2Var2.W0(canvas, eg2Var2.getAlpha());
                    }
                    if (eg2Var2.getCurrentMessagesGroup() != null || eg2Var2.getTransitionParams().x0) {
                        eg2Var2.i1(canvas, eg2Var2.getAlpha());
                    }
                    if ((eg2Var2.getCurrentPosition() != null && eg2Var2.getCurrentPosition().h) || eg2Var2.getTransitionParams().x0) {
                        eg2Var2.B1(eg2Var2.getAlpha(), canvas, true);
                    }
                    eg2Var2.k1(canvas);
                    canvas.restore();
                    eg2Var2.getTransitionParams().d();
                    canvas.restore();
                    break;
                }
                break;
            case 29:
                pm9 pm9Var = ((bm9) obj).p0;
                if (pm9Var == null || !(view instanceof zl9) || !((zl9) view).e.equals(pm9Var)) {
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
                View view = ((qk2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 25:
                super.invalidate();
                ((yl8) obj).invalidate();
                break;
            case 28:
                super.invalidate();
                mk8 mk8Var = ((cl8) obj).J;
                if (mk8Var != null) {
                    mk8Var.run();
                    break;
                }
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.i3) {
            case 6:
                super.onAttachedToWindow();
                tq7 tq7Var = ((yx1) this.j3).f4;
                if (tq7Var != null) {
                    j38.f(tq7Var.r).b(tq7Var, j38.G5);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.i3) {
            case 6:
                super.onDetachedFromWindow();
                tq7 tq7Var = ((yx1) this.j3).f4;
                if (tq7Var != null) {
                    cn.r(tq7Var.I);
                    j38.f(tq7Var.r).n(tq7Var, j38.G5);
                    break;
                }
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((y52) obj).d.i3.b[0] - cn.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((v92) obj).b0 == null) {
                    break;
                }
                break;
            case 12:
                if (!((di2) obj).L) {
                    break;
                }
                break;
            case 15:
                m34 m34Var = (m34) obj;
                boolean h = p13.e().h(motionEvent, m34Var.b, m34Var.f, this.r2);
                if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                    break;
                }
                break;
            case 16:
                if (getParent() != null && getParent().getParent() != null) {
                    getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1) || canScrollHorizontally(1));
                    ((p94) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                break;
            case 22:
                if (!((i35) obj).O) {
                    break;
                }
                break;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        fi7 fi7Var;
        byte b = this.i3;
        int i6 = 0;
        Object[] objArr = 0;
        Object obj = this.j3;
        switch (b) {
            case 2:
                ((k11) obj).z0();
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 5:
                aj1 aj1Var = (aj1) obj;
                if (aj1Var.w != null && aj1Var.y != null && (i5 = aj1Var.R0) >= 0) {
                    if (aj1Var.Q0 != 0) {
                        while (true) {
                            xi1 xi1Var = aj1Var.I;
                            if (i6 < xi1Var.d) {
                                if (i6 < xi1Var.f || i6 >= xi1Var.h) {
                                    fi7Var = null;
                                } else {
                                    ArrayList arrayList = xi1Var.n.t0;
                                    fi7Var = (fi7) arrayList.get((arrayList.size() - (i6 - xi1Var.f)) - 1);
                                }
                                if (fi7Var == null || fi7Var.T != aj1Var.Q0) {
                                    i6++;
                                } else {
                                    i5 = i6;
                                }
                            }
                        }
                    }
                    aj1Var.y.h1(i5, aj1Var.S0, true);
                    aj1Var.R0 = -1;
                    aj1Var.Q0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.r0().t();
                break;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                h82 h82Var = (h82) obj;
                h82Var.A0();
                h82Var.x0();
                break;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                ((j65) obj).H0();
                break;
            case 27:
                aj7 aj7Var = (aj7) obj;
                int i7 = aj7Var.a;
                if (aj7Var.O) {
                    if (i7 != 0) {
                        B0(0);
                    }
                    aj7Var.O = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                aj7Var.j();
                ew ewVar = aj7Var.f;
                if (aj7Var.b0) {
                    if (ewVar.computeVerticalScrollRange() > ewVar.computeVerticalScrollExtent()) {
                        aj7Var.postDelayed(new ri7(aj7Var, objArr == true ? 1 : 0), 0L);
                    }
                    aj7Var.b0 = false;
                }
                if (aj7Var.R && i7 == 0) {
                    int i8 = aj7Var.P;
                    int i9 = aj7Var.Q;
                    aj7Var.R = false;
                    post(new cv((Object) this, i8, i9, (byte) 12));
                    break;
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.i3) {
            case 25:
                int size = View.MeasureSpec.getSize(i);
                View.MeasureSpec.getSize(i2);
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, View.MeasureSpec.getMode(i2)));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.i3) {
            case 23:
                super.onSizeChanged(i, i2, i3, i4);
                for (int i5 = 0; i5 < getChildCount(); i5++) {
                    if (getChildAt(i5) instanceof e65) {
                        getChildAt(i5).forceLayout();
                    }
                }
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((y52) obj).d.i3.b[0] - cn.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((v92) obj).b0 == null) {
                    break;
                }
                break;
            case 12:
                if (!((di2) obj).L) {
                    break;
                }
                break;
            case 21:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    cn.h3(new dp4(this, (byte) 2), 250L);
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        switch (this.i3) {
            case 27:
                if (i == 0) {
                    ((aj7) this.j3).e.U();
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
                v92 v92Var = (v92) obj;
                v92Var.invalidate();
                v92Var.d.q1(v92Var, i);
                u92 u92Var = v92Var.P;
                boolean z = true;
                int i2 = 0;
                boolean z2 = u92Var.y == null;
                if (z2) {
                    u92Var.y = u92Var.d();
                } else {
                    boolean[] d = u92Var.d();
                    if (d.length == u92Var.y.length) {
                        while (true) {
                            if (i2 >= d.length) {
                                z = z2;
                            } else if (d[i2] == u92Var.y[i2]) {
                                i2++;
                            }
                        }
                    }
                    z2 = z;
                }
                if (z2) {
                    u92Var.invalidate();
                    break;
                }
                break;
            case 11:
                break;
            case 27:
                ((aj7) obj).e.F();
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

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 0:
                if (!((lw) obj).r) {
                    super.requestLayout();
                    break;
                }
                break;
            case 20:
                if (!((zp4) obj).r1) {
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
                ((bp4) this.j3).invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    private final void H1(int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ew(Object obj, Context context, h8c h8cVar, byte b) {
        super(context, h8cVar);
        this.i3 = b;
        this.j3 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ew(byte b, Context context, Object obj) {
        super(context, null);
        this.i3 = b;
        this.j3 = obj;
    }
}
