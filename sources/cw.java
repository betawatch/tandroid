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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class cw extends oo9 {
    public final /* synthetic */ byte i3;
    public final /* synthetic */ Object j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cw(j94 j94Var, Context context, h94 h94Var) {
        super(context, null);
        this.i3 = (byte) 16;
        this.j3 = j94Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(an.M(4.0f));
        qsd.l(this, 20, ord.c6, this.r2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        yt ytVar = new yt((byte) 6);
        ytVar.i1(0);
        setLayoutManager(ytVar);
        setAdapter(h94Var);
    }

    @Override // oo9
    public final boolean C1(View view) {
        switch (this.i3) {
            case 21:
                return !(view instanceof tp4) || ((tp4) view).getDraggingProgress() <= 0.0f;
            default:
                return super.C1(view);
        }
    }

    @Override // oo9
    public final boolean L0(float f) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 8:
                t42 t42Var = ((g62) obj).d;
                return f >= ((float) ((an.M(30.0f) + t42Var.i3.b[0]) + (!t42Var.o1 ? t42Var.W.c : 0)));
            case 11:
                t42 t42Var2 = ((ta2) obj).d;
                return f >= ((float) ((an.M(30.0f) + t42Var2.i3.b[0]) + (!t42Var2.o1 ? t42Var2.W.c : 0)));
            default:
                return super.L0(f);
        }
    }

    @Override // oo9
    public final boolean M0(View view) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 3:
                return view != ((x91) obj).a0;
            case 18:
                so4 so4Var = (so4) obj;
                return so4Var.isEnabled() && so4Var.N.b();
            default:
                return super.M0(view);
        }
    }

    @Override // oo9
    public final boolean O0(View view, float f, float f2) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 2:
                return ((e11) obj).A0(view, f, f2);
            case 18:
                if (((so4) obj).n) {
                    int M = an.M(6.0f);
                    RectF rectF = ((qo4) view).f;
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

    @Override // oo9
    public final Integer d1(int i) {
        int i2;
        byte b = this.i3;
        Object obj = this.j3;
        krd krdVar = this.r2;
        switch (b) {
            case 14:
                i2 = ((DataSettingsActivity) obj).resetDownloadRow;
                return i == i2 ? Integer.valueOf(ord.q1(0.1f, ord.u0(ord.j7, krdVar))) : Integer.valueOf(ord.u0(ord.c6, krdVar));
            case 17:
                ArrayList arrayList = ((zn4) obj).T;
                rn4 rn4Var = (i < 0 || i >= arrayList.size()) ? null : (rn4) arrayList.get(i);
                return (rn4Var == null || !rn4Var.l) ? Integer.valueOf(ord.u0(ord.c6, krdVar)) : Integer.valueOf(ord.q1(0.12f, ord.u0(ord.j7, krdVar)));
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
    @Override // oo9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        om6 om6Var;
        ri7 ri7Var;
        int i;
        int i2;
        ArrayList arrayList;
        int i3;
        float f;
        int i4;
        cw cwVar;
        qh7 currentMessagesGroup;
        int i5;
        int backgroundDrawableLeft;
        int backgroundDrawableRight;
        int backgroundDrawableTop;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        qh7 currentMessagesGroup2;
        View view;
        byte b = this.i3;
        float f2 = 0.0f;
        float f3 = 2.0f;
        boolean z = false;
        Object obj = this.j3;
        switch (b) {
            case 1:
                n02 n02Var = (n02) obj;
                cw cwVar2 = n02Var.c;
                if (cwVar2.getLayoutManager() != null && cwVar2.getAdapter() != null && cwVar2.getAdapter().b() != 0) {
                    float M = n02Var.h - an.M(8.0f);
                    n02Var.e = M - an.M(16.0f);
                    eo0 eo0Var = n02Var.r;
                    if (eo0Var != null) {
                        eo0Var.draw(canvas);
                    }
                    RectF rectF = an.P;
                    rectF.set((getMeasuredWidth() / 2.0f) - an.M(12.0f), M - an.M(4.0f), (getMeasuredWidth() / 2.0f) + an.M(12.0f), M);
                    canvas.drawRoundRect(rectF, an.M(4.0f), an.M(4.0f), n02Var.d);
                    super.dispatchDraw(canvas);
                    break;
                } else {
                    super.dispatchDraw(canvas);
                    break;
                }
                break;
            case 4:
                super.dispatchDraw(canvas);
                ((ib1) obj).J = false;
                break;
            case 19:
                if (getAdapter() == ((op4) obj).b0) {
                    for (int i11 = 0; i11 < getChildCount(); i11++) {
                        if (W(getChildAt(i11)).f == 1) {
                            canvas.save();
                            canvas.translate(getChildAt(i11).getX(), (getChildAt(i11).getY() - getChildAt(i11).getMeasuredHeight()) + an.M(2.0f));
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
                ho5 ho5Var = (ho5) obj;
                if (ho5Var.D0 != null && ho5Var.E0 >= 1.0f) {
                    canvas.save();
                    int measuredHeight = ho5Var.D0.getMeasuredHeight();
                    aVar = ((e) ho5Var).actionBar;
                    canvas.translate(0.0f, -(measuredHeight - aVar.getMeasuredHeight()));
                    ho5Var.D0.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            case 25:
                tl8 tl8Var = (tl8) obj;
                int i12 = -1;
                if (!tl8Var.j0) {
                    int i13 = 0;
                    while (true) {
                        if (i13 < getChildCount()) {
                            View childAt = getChildAt(i13);
                            if (!(childAt instanceof jm6) || (om6Var = ((jm6) childAt).O) == null) {
                                i13++;
                            } else {
                                i12 = om6Var.a;
                            }
                        }
                    }
                }
                if (i12 > tl8Var.J) {
                    tl8Var.J = i12;
                    nr2 nr2Var = tl8Var.m0.B1;
                    if (nr2Var != null) {
                        nr2Var.setCount(tl8Var.getUnreadMessagesCount());
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 26:
                xp6 xp6Var = (xp6) obj;
                RectF rectF2 = xp6Var.d0;
                if (xp6Var.c0 != null) {
                    int M2 = an.M(12.0f);
                    xp6Var.c0.setBounds(-M2, xp6Var.e0 - M2, getWidth() + M2, getHeight() + M2);
                    xp6Var.c0.draw(canvas);
                    byte b2 = xp6Var.Q0;
                    if (b2 == 0 || b2 == 1) {
                        int M3 = an.M(36.0f);
                        rectF2.set((getWidth() - M3) / 2.0f, an.M(10.0f) + xp6Var.e0, (getWidth() + M3) / 2.0f, an.M(4.0f) + r7);
                        ord.q0.setColor(xp6Var.getThemedColor(ord.rj));
                        canvas.drawRoundRect(rectF2, an.M(2.0f), an.M(2.0f), ord.q0);
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 27:
                int i14 = 1;
                ri7 ri7Var2 = (ri7) obj;
                ub1 ub1Var = ri7Var2.b;
                for (int i15 = 0; i15 < getChildCount(); i15++) {
                    View childAt2 = getChildAt(i15);
                    if (childAt2 instanceof wf2) {
                        ((wf2) childAt2).P3(ub1Var.getMeasuredWidth(), ub1Var.getBackgroundSizeY());
                    }
                }
                int childCount = getChildCount();
                qh7 qh7Var = null;
                for (int i16 = 0; i16 < childCount; i16++) {
                    View childAt3 = getChildAt(i16);
                    if ((childAt3 instanceof wf2) && ((currentMessagesGroup2 = ((wf2) childAt3).getCurrentMessagesGroup()) == null || currentMessagesGroup2 != qh7Var)) {
                        qh7Var = currentMessagesGroup2;
                    }
                }
                int i17 = 0;
                while (i17 < 3) {
                    xi7 xi7Var = ri7Var2.g0;
                    ArrayList arrayList2 = xi7Var.I;
                    cw cwVar3 = ri7Var2.f;
                    xi7Var.I.clear();
                    int i18 = 2;
                    if (i17 != 2 || cwVar3.Z1) {
                        int i19 = z ? 1 : 0;
                        ?? r15 = z;
                        while (i19 < childCount) {
                            View childAt4 = cwVar3.getChildAt(i19);
                            if (childAt4 instanceof wf2) {
                                wf2 wf2Var = (wf2) childAt4;
                                if (childAt4.getY() <= cwVar3.getHeight() && childAt4.getY() + childAt4.getHeight() >= f2 && (currentMessagesGroup = wf2Var.getCurrentMessagesGroup()) != null) {
                                    ph7 ph7Var = currentMessagesGroup.m;
                                    if (i17 == 0) {
                                        i5 = i14;
                                        if (currentMessagesGroup.d.size() == i5) {
                                        }
                                    } else {
                                        i5 = i14;
                                    }
                                    if ((i17 != i5 || ph7Var.i) && ((i17 != 0 || !wf2Var.getMessageObject().Z) && (i17 != 1 || wf2Var.getMessageObject().Z))) {
                                        boolean z2 = wf2Var.Ya;
                                        if (i17 == i18) {
                                            if (!z2) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                                ph7Var.a = r15;
                                                ph7Var.b = r15;
                                                ph7Var.c = r15;
                                                ph7Var.d = r15;
                                                ph7Var.l = r15;
                                                ph7Var.k = r15;
                                                ph7Var.m = wf2Var;
                                                arrayList2.add(currentMessagesGroup);
                                            }
                                            ph7Var.k = wf2Var.W2();
                                            ph7Var.l = wf2Var.V2();
                                            backgroundDrawableLeft = wf2Var.getBackgroundDrawableLeft() + wf2Var.getLeft();
                                            backgroundDrawableRight = wf2Var.getBackgroundDrawableRight() + wf2Var.getLeft();
                                            backgroundDrawableTop = wf2Var.getBackgroundDrawableTop() + wf2Var.getPaddingTop() + wf2Var.getTop();
                                            int backgroundDrawableBottom = wf2Var.getBackgroundDrawableBottom() + wf2Var.getPaddingTop() + wf2Var.getTop();
                                            if ((wf2Var.getCurrentPosition().l & 4) == 0) {
                                                backgroundDrawableTop -= an.M(10.0f);
                                            }
                                            if ((wf2Var.getCurrentPosition().l & 8) == 0) {
                                                backgroundDrawableBottom = an.M(10.0f) + backgroundDrawableBottom;
                                            }
                                            i6 = backgroundDrawableBottom;
                                            if (wf2Var.Ya) {
                                                ph7Var.m = wf2Var;
                                            }
                                            i7 = ph7Var.b;
                                            if (i7 != 0 || backgroundDrawableTop < i7) {
                                                ph7Var.b = backgroundDrawableTop;
                                            }
                                            i8 = ph7Var.d;
                                            if (i8 != 0 || i6 > i8) {
                                                ph7Var.d = i6;
                                            }
                                            i9 = ph7Var.a;
                                            if (i9 != 0 || backgroundDrawableLeft < i9) {
                                                ph7Var.a = backgroundDrawableLeft;
                                            }
                                            i10 = ph7Var.c;
                                            if (i10 != 0 || backgroundDrawableRight > i10) {
                                                ph7Var.c = backgroundDrawableRight;
                                            }
                                        } else {
                                            if (z2) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                            }
                                            ph7Var.k = wf2Var.W2();
                                            ph7Var.l = wf2Var.V2();
                                            backgroundDrawableLeft = wf2Var.getBackgroundDrawableLeft() + wf2Var.getLeft();
                                            backgroundDrawableRight = wf2Var.getBackgroundDrawableRight() + wf2Var.getLeft();
                                            backgroundDrawableTop = wf2Var.getBackgroundDrawableTop() + wf2Var.getPaddingTop() + wf2Var.getTop();
                                            int backgroundDrawableBottom2 = wf2Var.getBackgroundDrawableBottom() + wf2Var.getPaddingTop() + wf2Var.getTop();
                                            if ((wf2Var.getCurrentPosition().l & 4) == 0) {
                                            }
                                            if ((wf2Var.getCurrentPosition().l & 8) == 0) {
                                            }
                                            i6 = backgroundDrawableBottom2;
                                            if (wf2Var.Ya) {
                                            }
                                            i7 = ph7Var.b;
                                            if (i7 != 0) {
                                            }
                                            ph7Var.b = backgroundDrawableTop;
                                            i8 = ph7Var.d;
                                            if (i8 != 0) {
                                            }
                                            ph7Var.d = i6;
                                            i9 = ph7Var.a;
                                            if (i9 != 0) {
                                            }
                                            ph7Var.a = backgroundDrawableLeft;
                                            i10 = ph7Var.c;
                                            if (i10 != 0) {
                                            }
                                            ph7Var.c = backgroundDrawableRight;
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
                            qh7 qh7Var2 = (qh7) arrayList3.get(i20);
                            if (qh7Var2 == null) {
                                ri7Var = ri7Var2;
                                i2 = i17;
                                arrayList = arrayList3;
                                i3 = i20;
                                f = f3;
                                i4 = childCount;
                                cwVar = cwVar3;
                            } else {
                                ph7 ph7Var2 = qh7Var2.m;
                                float Y1 = ph7Var2.m.Y1(true);
                                float f4 = ph7Var2.a + Y1 + ph7Var2.e;
                                float f5 = ph7Var2.b + ph7Var2.f;
                                float f6 = ph7Var2.g + ph7Var2.c + Y1;
                                float f7 = ph7Var2.d + ph7Var2.h;
                                if (!ph7Var2.j) {
                                    f5 += ph7Var2.m.getTranslationY();
                                    f7 += ph7Var2.m.getTranslationY();
                                }
                                if (f5 < (-an.M(20.0f))) {
                                    f5 = -an.M(20.0f);
                                }
                                float f8 = f5;
                                if (f7 > an.M(20.0f) + cwVar3.getMeasuredHeight()) {
                                    f7 = an.M(20.0f) + cwVar3.getMeasuredHeight();
                                }
                                float f9 = f7;
                                boolean z3 = (ph7Var2.m.getScaleX() == 1.0f && ph7Var2.m.getScaleY() == 1.0f) ? false : true;
                                if (z3) {
                                    canvas.save();
                                    ri7Var = ri7Var2;
                                    i = childCount;
                                    i2 = i17;
                                    canvas.scale(ph7Var2.m.getScaleX(), ph7Var2.m.getScaleY(), xr1.x(f6, f4, f3, f4), xr1.x(f9, f8, f3, f8));
                                } else {
                                    ri7Var = ri7Var2;
                                    i = childCount;
                                    i2 = i17;
                                }
                                arrayList = arrayList3;
                                i3 = i20;
                                f = f3;
                                i4 = i;
                                cwVar = cwVar3;
                                ph7Var2.m.L0(canvas, (int) f4, (int) f8, (int) f6, (int) f9, ph7Var2.k, ph7Var2.l, false, 0);
                                ph7Var2.m = null;
                                ph7Var2.o = qh7Var2.c;
                                if (z3) {
                                    canvas.restore();
                                    for (int i21 = 0; i21 < i4; i21++) {
                                        View childAt5 = cwVar.getChildAt(i21);
                                        if (childAt5 instanceof wf2) {
                                            wf2 wf2Var2 = (wf2) childAt5;
                                            if (wf2Var2.getCurrentMessagesGroup() == qh7Var2) {
                                                int left = wf2Var2.getLeft();
                                                int top = wf2Var2.getTop();
                                                childAt5.setPivotX(((f6 - f4) / f) + (f4 - left));
                                                childAt5.setPivotY(((f9 - f8) / f) + (f8 - top));
                                            }
                                        }
                                    }
                                }
                            }
                            cwVar3 = cwVar;
                            childCount = i4;
                            f3 = f;
                            i17 = i2;
                            arrayList3 = arrayList;
                            i20 = i3 + 1;
                            ri7Var2 = ri7Var;
                        }
                    }
                    i17++;
                    childCount = childCount;
                    f3 = f3;
                    ri7Var2 = ri7Var2;
                    f2 = 0.0f;
                    z = false;
                    i14 = 1;
                }
                super.dispatchDraw(canvas);
                break;
            case 28:
                xk8 xk8Var = (xk8) obj;
                Paint paint = xk8Var.x;
                RectF rectF3 = xk8Var.s;
                RectF rectF4 = xk8Var.r;
                RectF rectF5 = xk8Var.n;
                xh6 xh6Var = xk8Var.b;
                if (!xk8Var.f.isEmpty()) {
                    float f10 = xk8Var.e.f(false, xk8Var.d);
                    double d = f10;
                    int j = Utilities.j((int) Math.floor(d), r9.size() - 1, 0);
                    int j2 = Utilities.j((int) Math.ceil(d), r9.size() - 1, 0);
                    View m = xh6Var.m(j);
                    View m2 = xh6Var.m(j2);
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
                    an.Z1(f10 - j, rectF5, rectF4, rectF3);
                    paint.setColor(xk8Var.y);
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

    @Override // oo9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        me meVar;
        pp9 N;
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    a82 a82Var = (a82) obj;
                    if (motionEvent.getY() < a82Var.N0 && (meVar = a82Var.h0) != null && meVar.getVisibility() == 0 && (N = N(0)) != null && motionEvent.getY() >= an.M(32.0f) + Math.max(0, N.a.getTop())) {
                    }
                }
                break;
            case 22:
                if (!((c35) obj).O) {
                    break;
                }
                break;
            case 23:
                d65 d65Var = (d65) obj;
                if (motionEvent.getActionMasked() == 0) {
                    d65Var.Q1 = motionEvent.getY() < ((float) (d65Var.B0() + d65Var.O1));
                    ValueAnimator valueAnimator = d65Var.S1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                }
                break;
            case 25:
                if (!((tl8) obj).j0) {
                    break;
                }
                break;
            case 26:
                if (motionEvent.getActionMasked() != 0 || motionEvent.getY() >= ((xp6) obj).e0) {
                    break;
                }
                break;
            case 29:
                vl9 vl9Var = (vl9) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && vl9Var.getPullingLeftProgress() > 0.95f) {
                        vl9Var.o();
                    } else if (vl9Var.F0 != 0.0f) {
                        ValueAnimator valueAnimator2 = vl9Var.C0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(vl9Var.F0, 0.0f);
                        vl9Var.C0 = ofFloat;
                        ofFloat.addUpdateListener(new d79(vl9Var, (byte) 11));
                        vl9Var.C0.setDuration(150L);
                        vl9Var.C0.start();
                    }
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0162  */
    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        wf2 wf2Var;
        ImageReceiver avatarImage;
        boolean z;
        int y;
        int b;
        byte b2 = this.i3;
        Object obj = this.j3;
        switch (b2) {
            case 5:
                ui1 ui1Var = (ui1) obj;
                if (view instanceof eg2) {
                    canvas.save();
                    canvas.translate(view.getX(), view.getY());
                    ((eg2) view).a(canvas);
                    canvas.restore();
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if ((view instanceof wf2) && (avatarImage = (wf2Var = (wf2) view).getAvatarImage()) != null) {
                    if (!wf2Var.getMessageObject().Z) {
                        ui1Var.w.getClass();
                        if (RecyclerView.U(wf2Var) != -1) {
                            z = true;
                            if (!wf2Var.getMessageObject().Z) {
                                avatarImage.u0(false, false);
                                break;
                            } else {
                                int y2 = (int) view.getY();
                                if (wf2Var.j() && (b = ui1Var.w.W(view).b()) >= 0) {
                                    if (ui1Var.w.N(b + 1) != null) {
                                        avatarImage.u0(false, false);
                                        break;
                                    }
                                }
                                float checkBoxTranslation = wf2Var.getCheckBoxTranslation() + wf2Var.getSlidingOffsetX();
                                int layoutHeight = wf2Var.getLayoutHeight() + ((int) view.getY());
                                int measuredHeight = ui1Var.w.getMeasuredHeight() - ui1Var.w.getPaddingBottom();
                                if (layoutHeight > measuredHeight) {
                                    layoutHeight = measuredHeight;
                                }
                                if (wf2Var.f() && (r12 = ui1Var.w.W(view).b()) >= 0) {
                                    int i = 0;
                                    while (i < 20) {
                                        i++;
                                        int b3 = b3 - 1;
                                        pp9 N = ui1Var.w.N(b3);
                                        if (N != null) {
                                            View view2 = N.a;
                                            int top = view2.getTop();
                                            if (view2 instanceof wf2) {
                                                wf2Var = (wf2) view2;
                                                if (wf2Var.f()) {
                                                    y2 = top;
                                                }
                                            }
                                            y2 = top;
                                        }
                                    }
                                }
                                if (layoutHeight - an.M(48.0f) < y2) {
                                    layoutHeight = an.M(48.0f) + y2;
                                }
                                if (!wf2Var.j() && layoutHeight > (y = (int) (wf2Var.getY() + wf2Var.getMeasuredHeight()))) {
                                    layoutHeight = y;
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                    canvas.translate(checkBoxTranslation, 0.0f);
                                }
                                if (wf2Var.getCurrentMessagesGroup() != null && wf2Var.getCurrentMessagesGroup().m.j) {
                                    layoutHeight = (int) (layoutHeight - wf2Var.getTranslationY());
                                }
                                if (z) {
                                    avatarImage.P0 = layoutHeight - an.M(44.0f);
                                }
                                if (wf2Var.a()) {
                                    avatarImage.setAlpha(wf2Var.getAlpha());
                                    canvas.scale(wf2Var.getScaleX(), wf2Var.getScaleY(), wf2Var.getPivotX() + wf2Var.getX(), wf2Var.getY() + (wf2Var.getHeight() >> 1));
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
                    if (!wf2Var.getMessageObject().Z) {
                    }
                }
                break;
            case 19:
                if (getAdapter() != ((op4) obj).b0 || W(view).f != 1) {
                    break;
                }
                break;
            case 27:
                if (!(view instanceof wf2)) {
                    break;
                } else {
                    wf2 wf2Var2 = (wf2) view;
                    boolean drawChild2 = super.drawChild(canvas, view, j);
                    wf2Var2.T0(canvas);
                    canvas.save();
                    canvas.translate(wf2Var2.getX(), wf2Var2.getY());
                    canvas.save();
                    canvas.scale(wf2Var2.getScaleX(), wf2Var2.getScaleY(), wf2Var2.getPivotX(), wf2Var2.getPivotY());
                    wf2Var2.e1(canvas, true);
                    wf2Var2.h3(true);
                    wf2Var2.i1(canvas);
                    if (wf2Var2.getCurrentMessagesGroup() == null || ((wf2Var2.getCurrentPosition() != null && (((wf2Var2.getCurrentPosition().l & wf2Var2.x()) != 0 && (wf2Var2.getCurrentPosition().l & 1) != 0) || (wf2Var2.getCurrentMessagesGroup() != null && wf2Var2.getCurrentMessagesGroup().i))) || wf2Var2.getTransitionParams().x0)) {
                        wf2Var2.R0(wf2Var2.getAlpha(), canvas, false);
                        wf2Var2.s1(canvas, wf2Var2.getAlpha(), null);
                        wf2Var2.W0(canvas, wf2Var2.getAlpha());
                    }
                    if (wf2Var2.getCurrentMessagesGroup() != null || wf2Var2.getTransitionParams().x0) {
                        wf2Var2.j1(canvas, wf2Var2.getAlpha());
                    }
                    if ((wf2Var2.getCurrentPosition() != null && wf2Var2.getCurrentPosition().h) || wf2Var2.getTransitionParams().x0) {
                        wf2Var2.C1(wf2Var2.getAlpha(), canvas, true);
                    }
                    wf2Var2.l1(canvas);
                    canvas.restore();
                    wf2Var2.getTransitionParams().d();
                    canvas.restore();
                    break;
                }
                break;
            case 29:
                jm9 jm9Var = ((vl9) obj).p0;
                if (jm9Var == null || !(view instanceof tl9) || !((tl9) view).e.equals(jm9Var)) {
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
                View view = ((hk2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 25:
                super.invalidate();
                ((tl8) obj).invalidate();
                break;
            case 28:
                super.invalidate();
                hk8 hk8Var = ((xk8) obj).J;
                if (hk8Var != null) {
                    hk8Var.run();
                    break;
                }
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.i3) {
            case 6:
                super.onAttachedToWindow();
                oq7 oq7Var = ((rx1) this.j3).f4;
                if (oq7Var != null) {
                    e38.f(oq7Var.r).b(oq7Var, e38.G5);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.i3) {
            case 6:
                super.onDetachedFromWindow();
                oq7 oq7Var = ((rx1) this.j3).f4;
                if (oq7Var != null) {
                    an.r(oq7Var.I);
                    e38.f(oq7Var.r).n(oq7Var, e38.G5);
                    break;
                }
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((r52) obj).d.i3.b[0] - an.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((o92) obj).b0 == null) {
                    break;
                }
                break;
            case 12:
                if (!((uh2) obj).L) {
                    break;
                }
                break;
            case 15:
                h34 h34Var = (h34) obj;
                boolean h = h13.e().h(motionEvent, h34Var.b, h34Var.f, this.r2);
                if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                    break;
                }
                break;
            case 16:
                if (getParent() != null && getParent().getParent() != null) {
                    getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1) || canScrollHorizontally(1));
                    ((j94) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                break;
            case 22:
                if (!((c35) obj).O) {
                    break;
                }
                break;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        vh7 vh7Var;
        byte b = this.i3;
        int i6 = 0;
        Object[] objArr = 0;
        Object obj = this.j3;
        switch (b) {
            case 2:
                ((e11) obj).z0();
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 5:
                ui1 ui1Var = (ui1) obj;
                if (ui1Var.w != null && ui1Var.y != null && (i5 = ui1Var.R0) >= 0) {
                    if (ui1Var.Q0 != 0) {
                        while (true) {
                            ri1 ri1Var = ui1Var.I;
                            if (i6 < ri1Var.d) {
                                if (i6 < ri1Var.f || i6 >= ri1Var.h) {
                                    vh7Var = null;
                                } else {
                                    ArrayList arrayList = ri1Var.n.t0;
                                    vh7Var = (vh7) arrayList.get((arrayList.size() - (i6 - ri1Var.f)) - 1);
                                }
                                if (vh7Var == null || vh7Var.T != ui1Var.Q0) {
                                    i6++;
                                } else {
                                    i5 = i6;
                                }
                            }
                        }
                    }
                    ui1Var.y.h1(i5, ui1Var.S0, true);
                    ui1Var.R0 = -1;
                    ui1Var.Q0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.s0().s();
                break;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                a82 a82Var = (a82) obj;
                a82Var.A0();
                a82Var.x0();
                break;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                d65 d65Var = (d65) obj;
                ValueAnimator valueAnimator = d65Var.J1;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    G1();
                }
                d65Var.G0();
                break;
            case 27:
                ri7 ri7Var = (ri7) obj;
                int i7 = ri7Var.a;
                if (ri7Var.O) {
                    if (i7 != 0) {
                        B0(0);
                    }
                    ri7Var.O = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                ri7Var.j();
                cw cwVar = ri7Var.f;
                if (ri7Var.b0) {
                    if (cwVar.computeVerticalScrollRange() > cwVar.computeVerticalScrollExtent()) {
                        ri7Var.postDelayed(new ii7(ri7Var, objArr == true ? 1 : 0), 0L);
                    }
                    ri7Var.b0 = false;
                }
                if (ri7Var.R && i7 == 0) {
                    int i8 = ri7Var.P;
                    int i9 = ri7Var.Q;
                    ri7Var.R = false;
                    post(new av((Object) this, i8, i9, (byte) 11));
                    break;
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.View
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

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.i3) {
            case 23:
                super.onSizeChanged(i, i2, i3, i4);
                for (int i5 = 0; i5 < getChildCount(); i5++) {
                    if (getChildAt(i5) instanceof y55) {
                        getChildAt(i5).forceLayout();
                    }
                }
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((r52) obj).d.i3.b[0] - an.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((o92) obj).b0 == null) {
                    break;
                }
                break;
            case 12:
                if (!((uh2) obj).L) {
                    break;
                }
                break;
            case 21:
                byte b2 = 1;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    an.i3(new bp4(this, b2), 250L);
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
                    ((ri7) this.j3).e.U();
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
                o92 o92Var = (o92) obj;
                o92Var.invalidate();
                o92Var.d.q1(o92Var, i);
                n92 n92Var = o92Var.P;
                boolean z = true;
                int i2 = 0;
                boolean z2 = n92Var.y == null;
                if (z2) {
                    n92Var.y = n92Var.d();
                } else {
                    boolean[] d = n92Var.d();
                    if (d.length == n92Var.y.length) {
                        while (true) {
                            if (i2 >= d.length) {
                                z = z2;
                            } else if (d[i2] == n92Var.y[i2]) {
                                i2++;
                            }
                        }
                    }
                    z2 = z;
                }
                if (z2) {
                    n92Var.invalidate();
                    break;
                }
                break;
            case 11:
                break;
            case 27:
                ((ri7) obj).e.F();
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

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 0:
                if (!((jw) obj).r) {
                    super.requestLayout();
                    break;
                }
                break;
            case 20:
                if (!((qp4) obj).r1) {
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
                ((so4) this.j3).invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    private final void I1(int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cw(Object obj, Context context, krd krdVar, byte b) {
        super(context, krdVar);
        this.i3 = b;
        this.j3 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cw(byte b, Context context, Object obj) {
        super(context, null);
        this.i3 = b;
        this.j3 = obj;
    }
}
