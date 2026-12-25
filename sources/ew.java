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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ew extends un9 {
    public final /* synthetic */ byte i3;
    public final /* synthetic */ Object j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ew(n94 n94Var, Context context, l94 l94Var) {
        super(context, null);
        this.i3 = (byte) 16;
        this.j3 = n94Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(cn.M(4.0f));
        f8c.l(this, 20, d7c.c6, this.r2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        au auVar = new au((byte) 6);
        auVar.i1(0);
        setLayoutManager(auVar);
        setAdapter(l94Var);
    }

    @Override // un9
    public final boolean C1(View view) {
        switch (this.i3) {
            case 21:
                return !(view instanceof aq4) || ((aq4) view).getDraggingProgress() <= 0.0f;
            default:
                return super.C1(view);
        }
    }

    @Override // un9
    public final boolean L0(float f) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 8:
                y42 y42Var = ((l62) obj).d;
                return f >= ((float) ((cn.M(30.0f) + y42Var.i3.b[0]) + (!y42Var.o1 ? y42Var.W.c : 0)));
            case 11:
                y42 y42Var2 = ((ya2) obj).d;
                return f >= ((float) ((cn.M(30.0f) + y42Var2.i3.b[0]) + (!y42Var2.o1 ? y42Var2.W.c : 0)));
            default:
                return super.L0(f);
        }
    }

    @Override // un9
    public final boolean M0(View view) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 3:
                return view != ((ba1) obj).a0;
            case 18:
                ap4 ap4Var = (ap4) obj;
                return ap4Var.isEnabled() && ap4Var.N.b();
            default:
                return super.M0(view);
        }
    }

    @Override // un9
    public final boolean O0(View view, float f, float f2) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 2:
                return ((j11) obj).A0(view, f, f2);
            case 18:
                if (((ap4) obj).n) {
                    int M = cn.M(6.0f);
                    RectF rectF = ((xo4) view).f;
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

    @Override // un9
    public final Integer d1(int i) {
        int i2;
        byte b = this.i3;
        Object obj = this.j3;
        z6c z6cVar = this.r2;
        switch (b) {
            case 14:
                i2 = ((DataSettingsActivity) obj).resetDownloadRow;
                return i == i2 ? Integer.valueOf(d7c.q1(0.1f, d7c.u0(d7c.j7, z6cVar))) : Integer.valueOf(d7c.u0(d7c.c6, z6cVar));
            case 17:
                ArrayList arrayList = ((eo4) obj).T;
                wn4 wn4Var = (i < 0 || i >= arrayList.size()) ? null : (wn4) arrayList.get(i);
                return (wn4Var == null || !wn4Var.l) ? Integer.valueOf(d7c.u0(d7c.c6, z6cVar)) : Integer.valueOf(d7c.q1(0.12f, d7c.u0(d7c.j7, z6cVar)));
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
    @Override // un9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        sm6 sm6Var;
        mi7 mi7Var;
        int i;
        int i2;
        ArrayList arrayList;
        int i3;
        float f;
        int i4;
        ew ewVar;
        lh7 currentMessagesGroup;
        int i5;
        int backgroundDrawableLeft;
        int backgroundDrawableRight;
        int backgroundDrawableTop;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        lh7 currentMessagesGroup2;
        View view;
        byte b = this.i3;
        float f2 = 0.0f;
        float f3 = 2.0f;
        boolean z = false;
        Object obj = this.j3;
        switch (b) {
            case 1:
                s02 s02Var = (s02) obj;
                ew ewVar2 = s02Var.c;
                if (ewVar2.getLayoutManager() != null && ewVar2.getAdapter() != null && ewVar2.getAdapter().b() != 0) {
                    float M = s02Var.h - cn.M(8.0f);
                    s02Var.e = M - cn.M(16.0f);
                    ho0 ho0Var = s02Var.r;
                    if (ho0Var != null) {
                        ho0Var.draw(canvas);
                    }
                    RectF rectF = cn.P;
                    rectF.set((getMeasuredWidth() / 2.0f) - cn.M(12.0f), M - cn.M(4.0f), (getMeasuredWidth() / 2.0f) + cn.M(12.0f), M);
                    canvas.drawRoundRect(rectF, cn.M(4.0f), cn.M(4.0f), s02Var.d);
                    super.dispatchDraw(canvas);
                    break;
                } else {
                    super.dispatchDraw(canvas);
                    break;
                }
                break;
            case 4:
                super.dispatchDraw(canvas);
                ((mb1) obj).J = false;
                break;
            case 19:
                if (getAdapter() == ((vp4) obj).b0) {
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
                mo5 mo5Var = (mo5) obj;
                if (mo5Var.D0 != null && mo5Var.E0 >= 1.0f) {
                    canvas.save();
                    int measuredHeight = mo5Var.D0.getMeasuredHeight();
                    aVar = ((e) mo5Var).actionBar;
                    canvas.translate(0.0f, -(measuredHeight - aVar.getMeasuredHeight()));
                    mo5Var.D0.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            case 25:
                yk8 yk8Var = (yk8) obj;
                int i12 = -1;
                if (!yk8Var.j0) {
                    int i13 = 0;
                    while (true) {
                        if (i13 < getChildCount()) {
                            View childAt = getChildAt(i13);
                            if (!(childAt instanceof nm6) || (sm6Var = ((nm6) childAt).O) == null) {
                                i13++;
                            } else {
                                i12 = sm6Var.a;
                            }
                        }
                    }
                }
                if (i12 > yk8Var.J) {
                    yk8Var.J = i12;
                    tr2 tr2Var = yk8Var.m0.B1;
                    if (tr2Var != null) {
                        tr2Var.setCount(yk8Var.getUnreadMessagesCount());
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 26:
                bq6 bq6Var = (bq6) obj;
                RectF rectF2 = bq6Var.d0;
                if (bq6Var.c0 != null) {
                    int M2 = cn.M(12.0f);
                    bq6Var.c0.setBounds(-M2, bq6Var.e0 - M2, getWidth() + M2, getHeight() + M2);
                    bq6Var.c0.draw(canvas);
                    byte b2 = bq6Var.Q0;
                    if (b2 == 0 || b2 == 1) {
                        int M3 = cn.M(36.0f);
                        rectF2.set((getWidth() - M3) / 2.0f, cn.M(10.0f) + bq6Var.e0, (getWidth() + M3) / 2.0f, cn.M(4.0f) + r7);
                        d7c.q0.setColor(bq6Var.getThemedColor(d7c.rj));
                        canvas.drawRoundRect(rectF2, cn.M(2.0f), cn.M(2.0f), d7c.q0);
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 27:
                int i14 = 1;
                mi7 mi7Var2 = (mi7) obj;
                yb1 yb1Var = mi7Var2.b;
                for (int i15 = 0; i15 < getChildCount(); i15++) {
                    View childAt2 = getChildAt(i15);
                    if (childAt2 instanceof dg2) {
                        ((dg2) childAt2).O3(yb1Var.getMeasuredWidth(), yb1Var.getBackgroundSizeY());
                    }
                }
                int childCount = getChildCount();
                lh7 lh7Var = null;
                for (int i16 = 0; i16 < childCount; i16++) {
                    View childAt3 = getChildAt(i16);
                    if ((childAt3 instanceof dg2) && ((currentMessagesGroup2 = ((dg2) childAt3).getCurrentMessagesGroup()) == null || currentMessagesGroup2 != lh7Var)) {
                        lh7Var = currentMessagesGroup2;
                    }
                }
                int i17 = 0;
                while (i17 < 3) {
                    si7 si7Var = mi7Var2.g0;
                    ArrayList arrayList2 = si7Var.I;
                    ew ewVar3 = mi7Var2.f;
                    si7Var.I.clear();
                    int i18 = 2;
                    if (i17 != 2 || ewVar3.Z1) {
                        int i19 = z ? 1 : 0;
                        ?? r15 = z;
                        while (i19 < childCount) {
                            View childAt4 = ewVar3.getChildAt(i19);
                            if (childAt4 instanceof dg2) {
                                dg2 dg2Var = (dg2) childAt4;
                                if (childAt4.getY() <= ewVar3.getHeight() && childAt4.getY() + childAt4.getHeight() >= f2 && (currentMessagesGroup = dg2Var.getCurrentMessagesGroup()) != null) {
                                    kh7 kh7Var = currentMessagesGroup.m;
                                    if (i17 == 0) {
                                        i5 = i14;
                                        if (currentMessagesGroup.d.size() == i5) {
                                        }
                                    } else {
                                        i5 = i14;
                                    }
                                    if ((i17 != i5 || kh7Var.i) && ((i17 != 0 || !dg2Var.getMessageObject().Z) && (i17 != 1 || dg2Var.getMessageObject().Z))) {
                                        boolean z2 = dg2Var.Ya;
                                        if (i17 == i18) {
                                            if (!z2) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                                kh7Var.a = r15;
                                                kh7Var.b = r15;
                                                kh7Var.c = r15;
                                                kh7Var.d = r15;
                                                kh7Var.l = r15;
                                                kh7Var.k = r15;
                                                kh7Var.m = dg2Var;
                                                arrayList2.add(currentMessagesGroup);
                                            }
                                            kh7Var.k = dg2Var.V2();
                                            kh7Var.l = dg2Var.U2();
                                            backgroundDrawableLeft = dg2Var.getBackgroundDrawableLeft() + dg2Var.getLeft();
                                            backgroundDrawableRight = dg2Var.getBackgroundDrawableRight() + dg2Var.getLeft();
                                            backgroundDrawableTop = dg2Var.getBackgroundDrawableTop() + dg2Var.getPaddingTop() + dg2Var.getTop();
                                            int backgroundDrawableBottom = dg2Var.getBackgroundDrawableBottom() + dg2Var.getPaddingTop() + dg2Var.getTop();
                                            if ((dg2Var.getCurrentPosition().l & 4) == 0) {
                                                backgroundDrawableTop -= cn.M(10.0f);
                                            }
                                            if ((dg2Var.getCurrentPosition().l & 8) == 0) {
                                                backgroundDrawableBottom = cn.M(10.0f) + backgroundDrawableBottom;
                                            }
                                            i6 = backgroundDrawableBottom;
                                            if (dg2Var.Ya) {
                                                kh7Var.m = dg2Var;
                                            }
                                            i7 = kh7Var.b;
                                            if (i7 != 0 || backgroundDrawableTop < i7) {
                                                kh7Var.b = backgroundDrawableTop;
                                            }
                                            i8 = kh7Var.d;
                                            if (i8 != 0 || i6 > i8) {
                                                kh7Var.d = i6;
                                            }
                                            i9 = kh7Var.a;
                                            if (i9 != 0 || backgroundDrawableLeft < i9) {
                                                kh7Var.a = backgroundDrawableLeft;
                                            }
                                            i10 = kh7Var.c;
                                            if (i10 != 0 || backgroundDrawableRight > i10) {
                                                kh7Var.c = backgroundDrawableRight;
                                            }
                                        } else {
                                            if (z2) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                            }
                                            kh7Var.k = dg2Var.V2();
                                            kh7Var.l = dg2Var.U2();
                                            backgroundDrawableLeft = dg2Var.getBackgroundDrawableLeft() + dg2Var.getLeft();
                                            backgroundDrawableRight = dg2Var.getBackgroundDrawableRight() + dg2Var.getLeft();
                                            backgroundDrawableTop = dg2Var.getBackgroundDrawableTop() + dg2Var.getPaddingTop() + dg2Var.getTop();
                                            int backgroundDrawableBottom2 = dg2Var.getBackgroundDrawableBottom() + dg2Var.getPaddingTop() + dg2Var.getTop();
                                            if ((dg2Var.getCurrentPosition().l & 4) == 0) {
                                            }
                                            if ((dg2Var.getCurrentPosition().l & 8) == 0) {
                                            }
                                            i6 = backgroundDrawableBottom2;
                                            if (dg2Var.Ya) {
                                            }
                                            i7 = kh7Var.b;
                                            if (i7 != 0) {
                                            }
                                            kh7Var.b = backgroundDrawableTop;
                                            i8 = kh7Var.d;
                                            if (i8 != 0) {
                                            }
                                            kh7Var.d = i6;
                                            i9 = kh7Var.a;
                                            if (i9 != 0) {
                                            }
                                            kh7Var.a = backgroundDrawableLeft;
                                            i10 = kh7Var.c;
                                            if (i10 != 0) {
                                            }
                                            kh7Var.c = backgroundDrawableRight;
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
                            lh7 lh7Var2 = (lh7) arrayList3.get(i20);
                            if (lh7Var2 == null) {
                                mi7Var = mi7Var2;
                                i2 = i17;
                                arrayList = arrayList3;
                                i3 = i20;
                                f = f3;
                                i4 = childCount;
                                ewVar = ewVar3;
                            } else {
                                kh7 kh7Var2 = lh7Var2.m;
                                float X1 = kh7Var2.m.X1(true);
                                float f4 = kh7Var2.a + X1 + kh7Var2.e;
                                float f5 = kh7Var2.b + kh7Var2.f;
                                float f6 = kh7Var2.g + kh7Var2.c + X1;
                                float f7 = kh7Var2.d + kh7Var2.h;
                                if (!kh7Var2.j) {
                                    f5 += kh7Var2.m.getTranslationY();
                                    f7 += kh7Var2.m.getTranslationY();
                                }
                                if (f5 < (-cn.M(20.0f))) {
                                    f5 = -cn.M(20.0f);
                                }
                                float f8 = f5;
                                if (f7 > cn.M(20.0f) + ewVar3.getMeasuredHeight()) {
                                    f7 = cn.M(20.0f) + ewVar3.getMeasuredHeight();
                                }
                                float f9 = f7;
                                boolean z3 = (kh7Var2.m.getScaleX() == 1.0f && kh7Var2.m.getScaleY() == 1.0f) ? false : true;
                                if (z3) {
                                    canvas.save();
                                    mi7Var = mi7Var2;
                                    i = childCount;
                                    i2 = i17;
                                    canvas.scale(kh7Var2.m.getScaleX(), kh7Var2.m.getScaleY(), bs1.x(f6, f4, f3, f4), bs1.x(f9, f8, f3, f8));
                                } else {
                                    mi7Var = mi7Var2;
                                    i = childCount;
                                    i2 = i17;
                                }
                                arrayList = arrayList3;
                                i3 = i20;
                                f = f3;
                                i4 = i;
                                ewVar = ewVar3;
                                kh7Var2.m.L0(canvas, (int) f4, (int) f8, (int) f6, (int) f9, kh7Var2.k, kh7Var2.l, false, 0);
                                kh7Var2.m = null;
                                kh7Var2.o = lh7Var2.c;
                                if (z3) {
                                    canvas.restore();
                                    for (int i21 = 0; i21 < i4; i21++) {
                                        View childAt5 = ewVar.getChildAt(i21);
                                        if (childAt5 instanceof dg2) {
                                            dg2 dg2Var2 = (dg2) childAt5;
                                            if (dg2Var2.getCurrentMessagesGroup() == lh7Var2) {
                                                int left = dg2Var2.getLeft();
                                                int top = dg2Var2.getTop();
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
                            mi7Var2 = mi7Var;
                        }
                    }
                    i17++;
                    childCount = childCount;
                    f3 = f3;
                    mi7Var2 = mi7Var2;
                    f2 = 0.0f;
                    z = false;
                    i14 = 1;
                }
                super.dispatchDraw(canvas);
                break;
            case 28:
                bk8 bk8Var = (bk8) obj;
                Paint paint = bk8Var.x;
                RectF rectF3 = bk8Var.s;
                RectF rectF4 = bk8Var.r;
                RectF rectF5 = bk8Var.n;
                bi6 bi6Var = bk8Var.b;
                if (!bk8Var.f.isEmpty()) {
                    float f10 = bk8Var.e.f(false, bk8Var.d);
                    double d = f10;
                    int j = Utilities.j((int) Math.floor(d), r9.size() - 1, 0);
                    int j2 = Utilities.j((int) Math.ceil(d), r9.size() - 1, 0);
                    View m = bi6Var.m(j);
                    View m2 = bi6Var.m(j2);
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
                    paint.setColor(bk8Var.y);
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

    @Override // un9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        me meVar;
        vo9 N;
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    f82 f82Var = (f82) obj;
                    if (motionEvent.getY() < f82Var.N0 && (meVar = f82Var.h0) != null && meVar.getVisibility() == 0 && (N = N(0)) != null && motionEvent.getY() >= cn.M(32.0f) + Math.max(0, N.a.getTop())) {
                    }
                }
                break;
            case 22:
                if (!((g35) obj).O) {
                    break;
                }
                break;
            case 23:
                g65 g65Var = (g65) obj;
                if (motionEvent.getActionMasked() == 0) {
                    g65Var.S1 = motionEvent.getY() < ((float) (g65Var.D0() + g65Var.Q1));
                    ValueAnimator valueAnimator = g65Var.U1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                }
                break;
            case 25:
                if (!((yk8) obj).j0) {
                    break;
                }
                break;
            case 26:
                if (motionEvent.getActionMasked() != 0 || motionEvent.getY() >= ((bq6) obj).e0) {
                    break;
                }
                break;
            case 29:
                bl9 bl9Var = (bl9) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && bl9Var.getPullingLeftProgress() > 0.95f) {
                        bl9Var.o();
                    } else if (bl9Var.F0 != 0.0f) {
                        ValueAnimator valueAnimator2 = bl9Var.C0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(bl9Var.F0, 0.0f);
                        bl9Var.C0 = ofFloat;
                        ofFloat.addUpdateListener(new j69(bl9Var, (byte) 11));
                        bl9Var.C0.setDuration(150L);
                        bl9Var.C0.start();
                    }
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0162  */
    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        dg2 dg2Var;
        ImageReceiver avatarImage;
        boolean z;
        int y;
        int b;
        byte b2 = this.i3;
        Object obj = this.j3;
        switch (b2) {
            case 5:
                yi1 yi1Var = (yi1) obj;
                if (view instanceof lg2) {
                    canvas.save();
                    canvas.translate(view.getX(), view.getY());
                    ((lg2) view).a(canvas);
                    canvas.restore();
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if ((view instanceof dg2) && (avatarImage = (dg2Var = (dg2) view).getAvatarImage()) != null) {
                    if (!dg2Var.getMessageObject().Z) {
                        yi1Var.w.getClass();
                        if (RecyclerView.U(dg2Var) != -1) {
                            z = true;
                            if (!dg2Var.getMessageObject().Z) {
                                avatarImage.u0(false, false);
                                break;
                            } else {
                                int y2 = (int) view.getY();
                                if (dg2Var.j() && (b = yi1Var.w.W(view).b()) >= 0) {
                                    if (yi1Var.w.N(b + 1) != null) {
                                        avatarImage.u0(false, false);
                                        break;
                                    }
                                }
                                float checkBoxTranslation = dg2Var.getCheckBoxTranslation() + dg2Var.getSlidingOffsetX();
                                int layoutHeight = dg2Var.getLayoutHeight() + ((int) view.getY());
                                int measuredHeight = yi1Var.w.getMeasuredHeight() - yi1Var.w.getPaddingBottom();
                                if (layoutHeight > measuredHeight) {
                                    layoutHeight = measuredHeight;
                                }
                                if (dg2Var.f() && (r12 = yi1Var.w.W(view).b()) >= 0) {
                                    int i = 0;
                                    while (i < 20) {
                                        i++;
                                        int b3 = b3 - 1;
                                        vo9 N = yi1Var.w.N(b3);
                                        if (N != null) {
                                            View view2 = N.a;
                                            int top = view2.getTop();
                                            if (view2 instanceof dg2) {
                                                dg2Var = (dg2) view2;
                                                if (dg2Var.f()) {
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
                                if (!dg2Var.j() && layoutHeight > (y = (int) (dg2Var.getY() + dg2Var.getMeasuredHeight()))) {
                                    layoutHeight = y;
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                    canvas.translate(checkBoxTranslation, 0.0f);
                                }
                                if (dg2Var.getCurrentMessagesGroup() != null && dg2Var.getCurrentMessagesGroup().m.j) {
                                    layoutHeight = (int) (layoutHeight - dg2Var.getTranslationY());
                                }
                                if (z) {
                                    avatarImage.P0 = layoutHeight - cn.M(44.0f);
                                }
                                if (dg2Var.a()) {
                                    avatarImage.setAlpha(dg2Var.getAlpha());
                                    canvas.scale(dg2Var.getScaleX(), dg2Var.getScaleY(), dg2Var.getPivotX() + dg2Var.getX(), dg2Var.getY() + (dg2Var.getHeight() >> 1));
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
                    if (!dg2Var.getMessageObject().Z) {
                    }
                }
                break;
            case 19:
                if (getAdapter() != ((vp4) obj).b0 || W(view).f != 1) {
                    break;
                }
                break;
            case 27:
                if (!(view instanceof dg2)) {
                    break;
                } else {
                    dg2 dg2Var2 = (dg2) view;
                    boolean drawChild2 = super.drawChild(canvas, view, j);
                    dg2Var2.T0(canvas);
                    canvas.save();
                    canvas.translate(dg2Var2.getX(), dg2Var2.getY());
                    canvas.save();
                    canvas.scale(dg2Var2.getScaleX(), dg2Var2.getScaleY(), dg2Var2.getPivotX(), dg2Var2.getPivotY());
                    dg2Var2.d1(canvas, true);
                    dg2Var2.g3(true);
                    dg2Var2.h1(canvas);
                    if (dg2Var2.getCurrentMessagesGroup() == null || ((dg2Var2.getCurrentPosition() != null && (((dg2Var2.getCurrentPosition().l & dg2Var2.z()) != 0 && (dg2Var2.getCurrentPosition().l & 1) != 0) || (dg2Var2.getCurrentMessagesGroup() != null && dg2Var2.getCurrentMessagesGroup().i))) || dg2Var2.getTransitionParams().x0)) {
                        dg2Var2.R0(dg2Var2.getAlpha(), canvas, false);
                        dg2Var2.r1(canvas, dg2Var2.getAlpha(), null);
                        dg2Var2.W0(canvas, dg2Var2.getAlpha());
                    }
                    if (dg2Var2.getCurrentMessagesGroup() != null || dg2Var2.getTransitionParams().x0) {
                        dg2Var2.i1(canvas, dg2Var2.getAlpha());
                    }
                    if ((dg2Var2.getCurrentPosition() != null && dg2Var2.getCurrentPosition().h) || dg2Var2.getTransitionParams().x0) {
                        dg2Var2.B1(dg2Var2.getAlpha(), canvas, true);
                    }
                    dg2Var2.k1(canvas);
                    canvas.restore();
                    dg2Var2.getTransitionParams().d();
                    canvas.restore();
                    break;
                }
                break;
            case 29:
                pl9 pl9Var = ((bl9) obj).p0;
                if (pl9Var == null || !(view instanceof zk9) || !((zk9) view).e.equals(pl9Var)) {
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
                View view = ((ok2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 25:
                super.invalidate();
                ((yk8) obj).invalidate();
                break;
            case 28:
                super.invalidate();
                kj8 kj8Var = ((bk8) obj).J;
                if (kj8Var != null) {
                    kj8Var.run();
                    break;
                }
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.i3) {
            case 6:
                super.onAttachedToWindow();
                gq7 gq7Var = ((wx1) this.j3).f4;
                if (gq7Var != null) {
                    v28.f(gq7Var.r).b(gq7Var, v28.G5);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.i3) {
            case 6:
                super.onDetachedFromWindow();
                gq7 gq7Var = ((wx1) this.j3).f4;
                if (gq7Var != null) {
                    cn.r(gq7Var.I);
                    v28.f(gq7Var.r).n(gq7Var, v28.G5);
                    break;
                }
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((w52) obj).d.i3.b[0] - cn.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((t92) obj).b0 == null) {
                    break;
                }
                break;
            case 12:
                if (!((bi2) obj).L) {
                    break;
                }
                break;
            case 15:
                k34 k34Var = (k34) obj;
                boolean h = n13.e().h(motionEvent, k34Var.b, k34Var.f, this.r2);
                if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                    break;
                }
                break;
            case 16:
                if (getParent() != null && getParent().getParent() != null) {
                    getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1) || canScrollHorizontally(1));
                    ((n94) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                break;
            case 22:
                if (!((g35) obj).O) {
                    break;
                }
                break;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        qh7 qh7Var;
        byte b = this.i3;
        int i6 = 0;
        Object[] objArr = 0;
        Object obj = this.j3;
        switch (b) {
            case 2:
                ((j11) obj).z0();
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 5:
                yi1 yi1Var = (yi1) obj;
                if (yi1Var.w != null && yi1Var.y != null && (i5 = yi1Var.R0) >= 0) {
                    if (yi1Var.Q0 != 0) {
                        while (true) {
                            vi1 vi1Var = yi1Var.I;
                            if (i6 < vi1Var.d) {
                                if (i6 < vi1Var.f || i6 >= vi1Var.h) {
                                    qh7Var = null;
                                } else {
                                    ArrayList arrayList = vi1Var.n.t0;
                                    qh7Var = (qh7) arrayList.get((arrayList.size() - (i6 - vi1Var.f)) - 1);
                                }
                                if (qh7Var == null || qh7Var.T != yi1Var.Q0) {
                                    i6++;
                                } else {
                                    i5 = i6;
                                }
                            }
                        }
                    }
                    yi1Var.y.h1(i5, yi1Var.S0, true);
                    yi1Var.R0 = -1;
                    yi1Var.Q0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.r0().t();
                break;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                f82 f82Var = (f82) obj;
                f82Var.A0();
                f82Var.x0();
                break;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                g65 g65Var = (g65) obj;
                ValueAnimator valueAnimator = g65Var.L1;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    G1();
                }
                g65Var.I0();
                break;
            case 27:
                mi7 mi7Var = (mi7) obj;
                int i7 = mi7Var.a;
                if (mi7Var.O) {
                    if (i7 != 0) {
                        B0(0);
                    }
                    mi7Var.O = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                mi7Var.j();
                ew ewVar = mi7Var.f;
                if (mi7Var.b0) {
                    if (ewVar.computeVerticalScrollRange() > ewVar.computeVerticalScrollExtent()) {
                        mi7Var.postDelayed(new di7(mi7Var, objArr == true ? 1 : 0), 0L);
                    }
                    mi7Var.b0 = false;
                }
                if (mi7Var.R && i7 == 0) {
                    int i8 = mi7Var.P;
                    int i9 = mi7Var.Q;
                    mi7Var.R = false;
                    post(new cv((Object) this, i8, i9, (byte) 12));
                    break;
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.View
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

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.i3) {
            case 23:
                super.onSizeChanged(i, i2, i3, i4);
                for (int i5 = 0; i5 < getChildCount(); i5++) {
                    if (getChildAt(i5) instanceof b65) {
                        getChildAt(i5).forceLayout();
                    }
                }
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((w52) obj).d.i3.b[0] - cn.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((t92) obj).b0 == null) {
                    break;
                }
                break;
            case 12:
                if (!((bi2) obj).L) {
                    break;
                }
                break;
            case 21:
                byte b2 = 3;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    cn.h3(new yo4(this, b2), 250L);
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
                    ((mi7) this.j3).e.U();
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
                t92 t92Var = (t92) obj;
                t92Var.invalidate();
                t92Var.d.q1(t92Var, i);
                s92 s92Var = t92Var.P;
                boolean z = true;
                int i2 = 0;
                boolean z2 = s92Var.y == null;
                if (z2) {
                    s92Var.y = s92Var.d();
                } else {
                    boolean[] d = s92Var.d();
                    if (d.length == s92Var.y.length) {
                        while (true) {
                            if (i2 >= d.length) {
                                z = z2;
                            } else if (d[i2] == s92Var.y[i2]) {
                                i2++;
                            }
                        }
                    }
                    z2 = z;
                }
                if (z2) {
                    s92Var.invalidate();
                    break;
                }
                break;
            case 11:
                break;
            case 27:
                ((mi7) obj).e.F();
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

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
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
                if (!((xp4) obj).r1) {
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
                ((ap4) this.j3).invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    private final void I1(int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ew(Object obj, Context context, z6c z6cVar, byte b) {
        super(context, z6cVar);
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
