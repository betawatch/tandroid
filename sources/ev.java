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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ev extends bn9 {
    public final /* synthetic */ byte j3;
    public final /* synthetic */ Object k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ev(i84 i84Var, Context context, g84 g84Var) {
        super(context, null);
        this.j3 = (byte) 16;
        this.k3 = i84Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(cm.M(4.0f));
        m7c.l(this, 20, j6c.c6, this.r2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        zs zsVar = new zs((byte) 6);
        zsVar.i1(0);
        setLayoutManager(zsVar);
        setAdapter(g84Var);
    }

    @Override // bn9
    public final boolean B1(View view) {
        switch (this.j3) {
            case 21:
                return !(view instanceof vo4) || ((vo4) view).getDraggingProgress() <= 0.0f;
            default:
                return super.B1(view);
        }
    }

    @Override // bn9
    public final boolean K0(float f) {
        byte b = this.j3;
        Object obj = this.k3;
        switch (b) {
            case 8:
                d42 d42Var = ((q52) obj).d;
                return f >= ((float) ((cm.M(30.0f) + d42Var.i3.b[0]) + (!d42Var.o1 ? d42Var.W.c : 0)));
            case 11:
                d42 d42Var2 = ((da2) obj).d;
                return f >= ((float) ((cm.M(30.0f) + d42Var2.i3.b[0]) + (!d42Var2.o1 ? d42Var2.W.c : 0)));
            default:
                return super.K0(f);
        }
    }

    @Override // bn9
    public final boolean L0(View view) {
        byte b = this.j3;
        Object obj = this.k3;
        switch (b) {
            case 3:
                return view != ((c91) obj).a0;
            case 18:
                wn4 wn4Var = (wn4) obj;
                return wn4Var.isEnabled() && wn4Var.N.b();
            default:
                return super.L0(view);
        }
    }

    @Override // bn9
    public final boolean N0(View view, float f, float f2) {
        byte b = this.j3;
        Object obj = this.k3;
        switch (b) {
            case 2:
                return ((k01) obj).y0(view, f, f2);
            case 18:
                if (((wn4) obj).n) {
                    int M = cm.M(6.0f);
                    RectF rectF = ((un4) view).f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        return false;
                    }
                }
                return true;
            default:
                return super.N0(view, f, f2);
        }
    }

    @Override // bn9
    public final Integer c1(int i) {
        int i2;
        byte b = this.j3;
        Object obj = this.k3;
        f6c f6cVar = this.r2;
        switch (b) {
            case 14:
                i2 = ((DataSettingsActivity) obj).resetDownloadRow;
                return i == i2 ? Integer.valueOf(j6c.p1(0.1f, j6c.u0(j6c.j7, f6cVar))) : Integer.valueOf(j6c.u0(j6c.c6, f6cVar));
            case 17:
                ArrayList arrayList = ((bn4) obj).T;
                tm4 tm4Var = (i < 0 || i >= arrayList.size()) ? null : (tm4) arrayList.get(i);
                return (tm4Var == null || !tm4Var.l) ? Integer.valueOf(j6c.u0(j6c.c6, f6cVar)) : Integer.valueOf(j6c.p1(0.12f, j6c.u0(j6c.j7, f6cVar)));
            case 25:
                return 0;
            default:
                return super.c1(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ea  */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v8, types: [boolean, int] */
    @Override // bn9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        ml6 ml6Var;
        ph7 ph7Var;
        int i;
        int i2;
        ArrayList arrayList;
        int i3;
        float f;
        int i4;
        ev evVar;
        pg7 currentMessagesGroup;
        int i5;
        int backgroundDrawableLeft;
        int backgroundDrawableRight;
        int backgroundDrawableTop;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        pg7 currentMessagesGroup2;
        View view;
        byte b = this.j3;
        float f2 = 0.0f;
        float f3 = 2.0f;
        boolean z = false;
        Object obj = this.k3;
        switch (b) {
            case 1:
                wz1 wz1Var = (wz1) obj;
                ev evVar2 = wz1Var.c;
                if (evVar2.getLayoutManager() != null && evVar2.getAdapter() != null && evVar2.getAdapter().b() != 0) {
                    float M = wz1Var.h - cm.M(8.0f);
                    wz1Var.e = M - cm.M(16.0f);
                    hn0 hn0Var = wz1Var.r;
                    if (hn0Var != null) {
                        hn0Var.draw(canvas);
                    }
                    RectF rectF = cm.P;
                    rectF.set((getMeasuredWidth() / 2.0f) - cm.M(12.0f), M - cm.M(4.0f), (getMeasuredWidth() / 2.0f) + cm.M(12.0f), M);
                    canvas.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), wz1Var.d);
                    super.dispatchDraw(canvas);
                    break;
                } else {
                    super.dispatchDraw(canvas);
                    break;
                }
                break;
            case 4:
                super.dispatchDraw(canvas);
                ((pa1) obj).J = false;
                break;
            case 19:
                if (getAdapter() == ((po4) obj).b0) {
                    for (int i11 = 0; i11 < getChildCount(); i11++) {
                        if (W(getChildAt(i11)).f == 1) {
                            canvas.save();
                            canvas.translate(getChildAt(i11).getX(), (getChildAt(i11).getY() - getChildAt(i11).getMeasuredHeight()) + cm.M(2.0f));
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
                jn5 jn5Var = (jn5) obj;
                if (jn5Var.D0 != null && jn5Var.E0 >= 1.0f) {
                    canvas.save();
                    int measuredHeight = jn5Var.D0.getMeasuredHeight();
                    aVar = ((e) jn5Var).actionBar;
                    canvas.translate(0.0f, -(measuredHeight - aVar.getMeasuredHeight()));
                    jn5Var.D0.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            case 25:
                mk8 mk8Var = (mk8) obj;
                int i12 = -1;
                if (!mk8Var.j0) {
                    int i13 = 0;
                    while (true) {
                        if (i13 < getChildCount()) {
                            View childAt = getChildAt(i13);
                            if (!(childAt instanceof hl6) || (ml6Var = ((hl6) childAt).O) == null) {
                                i13++;
                            } else {
                                i12 = ml6Var.a;
                            }
                        }
                    }
                }
                if (i12 > mk8Var.J) {
                    mk8Var.J = i12;
                    sq2 sq2Var = mk8Var.m0.B1;
                    if (sq2Var != null) {
                        sq2Var.setCount(mk8Var.getUnreadMessagesCount());
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 26:
                vo6 vo6Var = (vo6) obj;
                RectF rectF2 = vo6Var.d0;
                if (vo6Var.c0 != null) {
                    int M2 = cm.M(12.0f);
                    vo6Var.c0.setBounds(-M2, vo6Var.e0 - M2, getWidth() + M2, getHeight() + M2);
                    vo6Var.c0.draw(canvas);
                    byte b2 = vo6Var.Q0;
                    if (b2 == 0 || b2 == 1) {
                        int M3 = cm.M(36.0f);
                        rectF2.set((getWidth() - M3) / 2.0f, cm.M(10.0f) + vo6Var.e0, (getWidth() + M3) / 2.0f, cm.M(4.0f) + r7);
                        j6c.q0.setColor(vo6Var.getThemedColor(j6c.rj));
                        canvas.drawRoundRect(rectF2, cm.M(2.0f), cm.M(2.0f), j6c.q0);
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 27:
                int i14 = 1;
                ph7 ph7Var2 = (ph7) obj;
                bb1 bb1Var = ph7Var2.b;
                for (int i15 = 0; i15 < getChildCount(); i15++) {
                    View childAt2 = getChildAt(i15);
                    if (childAt2 instanceof bf2) {
                        ((bf2) childAt2).F3(bb1Var.getMeasuredWidth(), bb1Var.getBackgroundSizeY());
                    }
                }
                int childCount = getChildCount();
                pg7 pg7Var = null;
                for (int i16 = 0; i16 < childCount; i16++) {
                    View childAt3 = getChildAt(i16);
                    if ((childAt3 instanceof bf2) && ((currentMessagesGroup2 = ((bf2) childAt3).getCurrentMessagesGroup()) == null || currentMessagesGroup2 != pg7Var)) {
                        pg7Var = currentMessagesGroup2;
                    }
                }
                int i17 = 0;
                while (i17 < 3) {
                    vh7 vh7Var = ph7Var2.g0;
                    ArrayList arrayList2 = vh7Var.I;
                    ev evVar3 = ph7Var2.f;
                    vh7Var.I.clear();
                    int i18 = 2;
                    if (i17 != 2 || evVar3.Z1) {
                        int i19 = z ? 1 : 0;
                        ?? r15 = z;
                        while (i19 < childCount) {
                            View childAt4 = evVar3.getChildAt(i19);
                            if (childAt4 instanceof bf2) {
                                bf2 bf2Var = (bf2) childAt4;
                                if (childAt4.getY() <= evVar3.getHeight() && childAt4.getY() + childAt4.getHeight() >= f2 && (currentMessagesGroup = bf2Var.getCurrentMessagesGroup()) != null) {
                                    og7 og7Var = currentMessagesGroup.m;
                                    if (i17 == 0) {
                                        i5 = i14;
                                        if (currentMessagesGroup.d.size() == i5) {
                                        }
                                    } else {
                                        i5 = i14;
                                    }
                                    if ((i17 != i5 || og7Var.i) && ((i17 != 0 || !bf2Var.getMessageObject().Z) && (i17 != 1 || bf2Var.getMessageObject().Z))) {
                                        boolean z2 = bf2Var.Ya;
                                        if (i17 == i18) {
                                            if (!z2) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                                og7Var.a = r15;
                                                og7Var.b = r15;
                                                og7Var.c = r15;
                                                og7Var.d = r15;
                                                og7Var.l = r15;
                                                og7Var.k = r15;
                                                og7Var.m = bf2Var;
                                                arrayList2.add(currentMessagesGroup);
                                            }
                                            og7Var.k = bf2Var.N2();
                                            og7Var.l = bf2Var.M2();
                                            backgroundDrawableLeft = bf2Var.getBackgroundDrawableLeft() + bf2Var.getLeft();
                                            backgroundDrawableRight = bf2Var.getBackgroundDrawableRight() + bf2Var.getLeft();
                                            backgroundDrawableTop = bf2Var.getBackgroundDrawableTop() + bf2Var.getPaddingTop() + bf2Var.getTop();
                                            int backgroundDrawableBottom = bf2Var.getBackgroundDrawableBottom() + bf2Var.getPaddingTop() + bf2Var.getTop();
                                            if ((bf2Var.getCurrentPosition().l & 4) == 0) {
                                                backgroundDrawableTop -= cm.M(10.0f);
                                            }
                                            if ((bf2Var.getCurrentPosition().l & 8) == 0) {
                                                backgroundDrawableBottom = cm.M(10.0f) + backgroundDrawableBottom;
                                            }
                                            i6 = backgroundDrawableBottom;
                                            if (bf2Var.Ya) {
                                                og7Var.m = bf2Var;
                                            }
                                            i7 = og7Var.b;
                                            if (i7 != 0 || backgroundDrawableTop < i7) {
                                                og7Var.b = backgroundDrawableTop;
                                            }
                                            i8 = og7Var.d;
                                            if (i8 != 0 || i6 > i8) {
                                                og7Var.d = i6;
                                            }
                                            i9 = og7Var.a;
                                            if (i9 != 0 || backgroundDrawableLeft < i9) {
                                                og7Var.a = backgroundDrawableLeft;
                                            }
                                            i10 = og7Var.c;
                                            if (i10 != 0 || backgroundDrawableRight > i10) {
                                                og7Var.c = backgroundDrawableRight;
                                            }
                                        } else {
                                            if (z2) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                            }
                                            og7Var.k = bf2Var.N2();
                                            og7Var.l = bf2Var.M2();
                                            backgroundDrawableLeft = bf2Var.getBackgroundDrawableLeft() + bf2Var.getLeft();
                                            backgroundDrawableRight = bf2Var.getBackgroundDrawableRight() + bf2Var.getLeft();
                                            backgroundDrawableTop = bf2Var.getBackgroundDrawableTop() + bf2Var.getPaddingTop() + bf2Var.getTop();
                                            int backgroundDrawableBottom2 = bf2Var.getBackgroundDrawableBottom() + bf2Var.getPaddingTop() + bf2Var.getTop();
                                            if ((bf2Var.getCurrentPosition().l & 4) == 0) {
                                            }
                                            if ((bf2Var.getCurrentPosition().l & 8) == 0) {
                                            }
                                            i6 = backgroundDrawableBottom2;
                                            if (bf2Var.Ya) {
                                            }
                                            i7 = og7Var.b;
                                            if (i7 != 0) {
                                            }
                                            og7Var.b = backgroundDrawableTop;
                                            i8 = og7Var.d;
                                            if (i8 != 0) {
                                            }
                                            og7Var.d = i6;
                                            i9 = og7Var.a;
                                            if (i9 != 0) {
                                            }
                                            og7Var.a = backgroundDrawableLeft;
                                            i10 = og7Var.c;
                                            if (i10 != 0) {
                                            }
                                            og7Var.c = backgroundDrawableRight;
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
                            pg7 pg7Var2 = (pg7) arrayList3.get(i20);
                            if (pg7Var2 == null) {
                                ph7Var = ph7Var2;
                                i2 = i17;
                                arrayList = arrayList3;
                                i3 = i20;
                                f = f3;
                                i4 = childCount;
                                evVar = evVar3;
                            } else {
                                og7 og7Var2 = pg7Var2.m;
                                float U1 = og7Var2.m.U1(true);
                                float f4 = og7Var2.a + U1 + og7Var2.e;
                                float f5 = og7Var2.b + og7Var2.f;
                                float f6 = og7Var2.g + og7Var2.c + U1;
                                float f7 = og7Var2.d + og7Var2.h;
                                if (!og7Var2.j) {
                                    f5 += og7Var2.m.getTranslationY();
                                    f7 += og7Var2.m.getTranslationY();
                                }
                                if (f5 < (-cm.M(20.0f))) {
                                    f5 = -cm.M(20.0f);
                                }
                                float f8 = f5;
                                if (f7 > cm.M(20.0f) + evVar3.getMeasuredHeight()) {
                                    f7 = cm.M(20.0f) + evVar3.getMeasuredHeight();
                                }
                                float f9 = f7;
                                boolean z3 = (og7Var2.m.getScaleX() == 1.0f && og7Var2.m.getScaleY() == 1.0f) ? false : true;
                                if (z3) {
                                    canvas.save();
                                    ph7Var = ph7Var2;
                                    i = childCount;
                                    i2 = i17;
                                    canvas.scale(og7Var2.m.getScaleX(), og7Var2.m.getScaleY(), fr1.x(f6, f4, f3, f4), fr1.x(f9, f8, f3, f8));
                                } else {
                                    ph7Var = ph7Var2;
                                    i = childCount;
                                    i2 = i17;
                                }
                                arrayList = arrayList3;
                                i3 = i20;
                                f = f3;
                                i4 = i;
                                evVar = evVar3;
                                og7Var2.m.J0(canvas, (int) f4, (int) f8, (int) f6, (int) f9, og7Var2.k, og7Var2.l, false, 0);
                                og7Var2.m = null;
                                og7Var2.o = pg7Var2.c;
                                if (z3) {
                                    canvas.restore();
                                    for (int i21 = 0; i21 < i4; i21++) {
                                        View childAt5 = evVar.getChildAt(i21);
                                        if (childAt5 instanceof bf2) {
                                            bf2 bf2Var2 = (bf2) childAt5;
                                            if (bf2Var2.getCurrentMessagesGroup() == pg7Var2) {
                                                int left = bf2Var2.getLeft();
                                                int top = bf2Var2.getTop();
                                                childAt5.setPivotX(((f6 - f4) / f) + (f4 - left));
                                                childAt5.setPivotY(((f9 - f8) / f) + (f8 - top));
                                            }
                                        }
                                    }
                                }
                            }
                            evVar3 = evVar;
                            childCount = i4;
                            f3 = f;
                            i17 = i2;
                            arrayList3 = arrayList;
                            i20 = i3 + 1;
                            ph7Var2 = ph7Var;
                        }
                    }
                    i17++;
                    childCount = childCount;
                    f3 = f3;
                    ph7Var2 = ph7Var2;
                    f2 = 0.0f;
                    z = false;
                    i14 = 1;
                }
                super.dispatchDraw(canvas);
                break;
            case 28:
                pj8 pj8Var = (pj8) obj;
                Paint paint = pj8Var.x;
                RectF rectF3 = pj8Var.s;
                RectF rectF4 = pj8Var.r;
                RectF rectF5 = pj8Var.n;
                ug6 ug6Var = pj8Var.b;
                if (!pj8Var.f.isEmpty()) {
                    float e = pj8Var.e.e(false, pj8Var.d);
                    double d = e;
                    int j = Utilities.j((int) Math.floor(d), r9.size() - 1, 0);
                    int j2 = Utilities.j((int) Math.ceil(d), r9.size() - 1, 0);
                    View m = ug6Var.m(j);
                    View m2 = ug6Var.m(j2);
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
                    cm.Y1(e - j, rectF5, rectF4, rectF3);
                    paint.setColor(pj8Var.y);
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

    @Override // bn9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ld ldVar;
        co9 N;
        byte b = this.j3;
        Object obj = this.k3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    k72 k72Var = (k72) obj;
                    if (motionEvent.getY() < k72Var.N0 && (ldVar = k72Var.h0) != null && ldVar.getVisibility() == 0 && (N = N(0)) != null && motionEvent.getY() >= cm.M(32.0f) + Math.max(0, N.a.getTop())) {
                    }
                }
                break;
            case 22:
                if (!((e25) obj).O) {
                    break;
                }
                break;
            case 23:
                c55 c55Var = (c55) obj;
                if (motionEvent.getActionMasked() == 0) {
                    c55Var.N1 = motionEvent.getY() < ((float) (c55Var.L1 + c55Var.G1));
                    ValueAnimator valueAnimator = c55Var.P1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                }
                break;
            case 25:
                if (!((mk8) obj).j0) {
                    break;
                }
                break;
            case 26:
                if (motionEvent.getActionMasked() != 0 || motionEvent.getY() >= ((vo6) obj).e0) {
                    break;
                }
                break;
            case 29:
                hk9 hk9Var = (hk9) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && hk9Var.getPullingLeftProgress() > 0.95f) {
                        hk9Var.o();
                    } else if (hk9Var.F0 != 0.0f) {
                        ValueAnimator valueAnimator2 = hk9Var.C0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(hk9Var.F0, 0.0f);
                        hk9Var.C0 = ofFloat;
                        ofFloat.addUpdateListener(new v79(hk9Var, (byte) 9));
                        hk9Var.C0.setDuration(150L);
                        hk9Var.C0.start();
                    }
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0162  */
    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        bf2 bf2Var;
        ImageReceiver avatarImage;
        boolean z;
        int y;
        int b;
        byte b2 = this.j3;
        Object obj = this.k3;
        switch (b2) {
            case 5:
                ci1 ci1Var = (ci1) obj;
                if (view instanceof jf2) {
                    canvas.save();
                    canvas.translate(view.getX(), view.getY());
                    ((jf2) view).a(canvas);
                    canvas.restore();
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if ((view instanceof bf2) && (avatarImage = (bf2Var = (bf2) view).getAvatarImage()) != null) {
                    if (!bf2Var.getMessageObject().Z) {
                        ci1Var.w.getClass();
                        if (RecyclerView.U(bf2Var) != -1) {
                            z = true;
                            if (!bf2Var.getMessageObject().Z) {
                                avatarImage.u0(false, false);
                                break;
                            } else {
                                int y2 = (int) view.getY();
                                if (bf2Var.m() && (b = ci1Var.w.W(view).b()) >= 0) {
                                    if (ci1Var.w.N(b + 1) != null) {
                                        avatarImage.u0(false, false);
                                        break;
                                    }
                                }
                                float checkBoxTranslation = bf2Var.getCheckBoxTranslation() + bf2Var.getSlidingOffsetX();
                                int layoutHeight = bf2Var.getLayoutHeight() + ((int) view.getY());
                                int measuredHeight = ci1Var.w.getMeasuredHeight() - ci1Var.w.getPaddingBottom();
                                if (layoutHeight > measuredHeight) {
                                    layoutHeight = measuredHeight;
                                }
                                if (bf2Var.h() && (r12 = ci1Var.w.W(view).b()) >= 0) {
                                    int i = 0;
                                    while (i < 20) {
                                        i++;
                                        int b3 = b3 - 1;
                                        co9 N = ci1Var.w.N(b3);
                                        if (N != null) {
                                            View view2 = N.a;
                                            int top = view2.getTop();
                                            if (view2 instanceof bf2) {
                                                bf2Var = (bf2) view2;
                                                if (bf2Var.h()) {
                                                    y2 = top;
                                                }
                                            }
                                            y2 = top;
                                        }
                                    }
                                }
                                if (layoutHeight - cm.M(48.0f) < y2) {
                                    layoutHeight = cm.M(48.0f) + y2;
                                }
                                if (!bf2Var.m() && layoutHeight > (y = (int) (bf2Var.getY() + bf2Var.getMeasuredHeight()))) {
                                    layoutHeight = y;
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                    canvas.translate(checkBoxTranslation, 0.0f);
                                }
                                if (bf2Var.getCurrentMessagesGroup() != null && bf2Var.getCurrentMessagesGroup().m.j) {
                                    layoutHeight = (int) (layoutHeight - bf2Var.getTranslationY());
                                }
                                if (z) {
                                    avatarImage.P0 = layoutHeight - cm.M(44.0f);
                                }
                                if (bf2Var.a()) {
                                    avatarImage.setAlpha(bf2Var.getAlpha());
                                    canvas.scale(bf2Var.getScaleX(), bf2Var.getScaleY(), bf2Var.getPivotX() + bf2Var.getX(), bf2Var.getY() + (bf2Var.getHeight() >> 1));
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
                    if (!bf2Var.getMessageObject().Z) {
                    }
                }
                break;
            case 19:
                if (getAdapter() != ((po4) obj).b0 || W(view).f != 1) {
                    break;
                }
                break;
            case 27:
                if (!(view instanceof bf2)) {
                    break;
                } else {
                    bf2 bf2Var2 = (bf2) view;
                    boolean drawChild2 = super.drawChild(canvas, view, j);
                    bf2Var2.R0(canvas);
                    canvas.save();
                    canvas.translate(bf2Var2.getX(), bf2Var2.getY());
                    canvas.save();
                    canvas.scale(bf2Var2.getScaleX(), bf2Var2.getScaleY(), bf2Var2.getPivotX(), bf2Var2.getPivotY());
                    bf2Var2.b1(canvas, true);
                    bf2Var2.Y2(true);
                    bf2Var2.f1(canvas);
                    if (bf2Var2.getCurrentMessagesGroup() == null || ((bf2Var2.getCurrentPosition() != null && (((bf2Var2.getCurrentPosition().l & bf2Var2.z()) != 0 && (bf2Var2.getCurrentPosition().l & 1) != 0) || (bf2Var2.getCurrentMessagesGroup() != null && bf2Var2.getCurrentMessagesGroup().i))) || bf2Var2.getTransitionParams().x0)) {
                        bf2Var2.P0(bf2Var2.getAlpha(), canvas, false);
                        bf2Var2.p1(canvas, bf2Var2.getAlpha(), null);
                        bf2Var2.U0(canvas, bf2Var2.getAlpha());
                    }
                    if (bf2Var2.getCurrentMessagesGroup() != null || bf2Var2.getTransitionParams().x0) {
                        bf2Var2.g1(canvas, bf2Var2.getAlpha());
                    }
                    if ((bf2Var2.getCurrentPosition() != null && bf2Var2.getCurrentPosition().h) || bf2Var2.getTransitionParams().x0) {
                        bf2Var2.z1(bf2Var2.getAlpha(), canvas, true);
                    }
                    bf2Var2.i1(canvas);
                    canvas.restore();
                    bf2Var2.getTransitionParams().d();
                    canvas.restore();
                    break;
                }
                break;
            case 29:
                vk9 vk9Var = ((hk9) obj).p0;
                if (vk9Var == null || !(view instanceof fk9) || !((fk9) view).e.equals(vk9Var)) {
                    break;
                }
                break;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b = this.j3;
        Object obj = this.k3;
        switch (b) {
            case 13:
                super.invalidate();
                View view = ((mj2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 25:
                super.invalidate();
                ((mk8) obj).invalidate();
                break;
            case 28:
                super.invalidate();
                zi8 zi8Var = ((pj8) obj).J;
                if (zi8Var != null) {
                    zi8Var.run();
                    break;
                }
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.j3) {
            case 6:
                super.onAttachedToWindow();
                ip7 ip7Var = ((zw1) this.k3).e4;
                if (ip7Var != null) {
                    v18.f(ip7Var.r).b(ip7Var, v18.C5);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.j3) {
            case 6:
                super.onDetachedFromWindow();
                ip7 ip7Var = ((zw1) this.k3).e4;
                if (ip7Var != null) {
                    cm.r(ip7Var.I);
                    v18.f(ip7Var.r).n(ip7Var, v18.C5);
                    break;
                }
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.j3;
        Object obj = this.k3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((b52) obj).d.i3.b[0] - cm.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((y82) obj).b0 == null) {
                    break;
                }
                break;
            case 12:
                if (!((ah2) obj).L) {
                    break;
                }
                break;
            case 15:
                e24 e24Var = (e24) obj;
                boolean h = n03.e().h(motionEvent, e24Var.b, e24Var.f, this.r2);
                if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                    break;
                }
                break;
            case 16:
                if (getParent() != null && getParent().getParent() != null) {
                    getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1) || canScrollHorizontally(1));
                    ((i84) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                break;
            case 22:
                if (!((e25) obj).O) {
                    break;
                }
                break;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        ug7 ug7Var;
        byte b = this.j3;
        int i6 = 0;
        Object[] objArr = 0;
        Object obj = this.k3;
        switch (b) {
            case 2:
                ((k01) obj).x0();
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 5:
                ci1 ci1Var = (ci1) obj;
                if (ci1Var.w != null && ci1Var.y != null && (i5 = ci1Var.R0) >= 0) {
                    if (ci1Var.Q0 != 0) {
                        while (true) {
                            zh1 zh1Var = ci1Var.I;
                            if (i6 < zh1Var.d) {
                                if (i6 < zh1Var.f || i6 >= zh1Var.h) {
                                    ug7Var = null;
                                } else {
                                    ArrayList arrayList = zh1Var.n.t0;
                                    ug7Var = (ug7) arrayList.get((arrayList.size() - (i6 - zh1Var.f)) - 1);
                                }
                                if (ug7Var == null || ug7Var.T != ci1Var.Q0) {
                                    i6++;
                                } else {
                                    i5 = i6;
                                }
                            }
                        }
                    }
                    ci1Var.y.h1(i5, ci1Var.S0, true);
                    ci1Var.R0 = -1;
                    ci1Var.Q0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.q0().r();
                break;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                k72 k72Var = (k72) obj;
                k72Var.A0();
                k72Var.w0();
                break;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                ((c55) obj).G0();
                break;
            case 27:
                ph7 ph7Var = (ph7) obj;
                int i7 = ph7Var.a;
                if (ph7Var.O) {
                    if (i7 != 0) {
                        B0(0);
                    }
                    ph7Var.O = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                ph7Var.j();
                ev evVar = ph7Var.f;
                if (ph7Var.b0) {
                    if (evVar.computeVerticalScrollRange() > evVar.computeVerticalScrollExtent()) {
                        ph7Var.postDelayed(new gh7(ph7Var, objArr == true ? 1 : 0), 0L);
                    }
                    ph7Var.b0 = false;
                }
                if (ph7Var.R && i7 == 0) {
                    int i8 = ph7Var.P;
                    int i9 = ph7Var.Q;
                    ph7Var.R = false;
                    post(new cu((Object) this, i8, i9, (byte) 12));
                    break;
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.j3) {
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

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.j3) {
            case 23:
                super.onSizeChanged(i, i2, i3, i4);
                for (int i5 = 0; i5 < getChildCount(); i5++) {
                    if (getChildAt(i5) instanceof x45) {
                        getChildAt(i5).forceLayout();
                    }
                }
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.j3;
        Object obj = this.k3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((b52) obj).d.i3.b[0] - cm.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((y82) obj).b0 == null) {
                    break;
                }
                break;
            case 12:
                if (!((ah2) obj).L) {
                    break;
                }
                break;
            case 21:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    cm.g3(new b24((Object) this, (byte) 28), 250L);
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        switch (this.j3) {
            case 27:
                if (i == 0) {
                    ((ph7) this.k3).e.U();
                    break;
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        byte b = this.j3;
        Object obj = this.k3;
        switch (b) {
            case 10:
                y82 y82Var = (y82) obj;
                y82Var.invalidate();
                y82Var.d.q1(y82Var, i);
                x82 x82Var = y82Var.P;
                boolean z = true;
                int i2 = 0;
                boolean z2 = x82Var.y == null;
                if (z2) {
                    x82Var.y = x82Var.d();
                } else {
                    boolean[] d = x82Var.d();
                    if (d.length == x82Var.y.length) {
                        while (true) {
                            if (i2 >= d.length) {
                                z = z2;
                            } else if (d[i2] == x82Var.y[i2]) {
                                i2++;
                            }
                        }
                    }
                    z2 = z;
                }
                if (z2) {
                    x82Var.invalidate();
                    break;
                }
                break;
            case 11:
                break;
            case 27:
                ((ph7) obj).e.F();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        switch (this.j3) {
            case 17:
                return false;
            default:
                return super.requestFocus(i, rect);
        }
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        byte b = this.j3;
        Object obj = this.k3;
        switch (b) {
            case 0:
                if (!((lv) obj).r) {
                    super.requestLayout();
                    break;
                }
                break;
            case 20:
                if (!((so4) obj).r1) {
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
        switch (this.j3) {
            case 18:
                super.setAlpha(f);
                ((wn4) this.k3).invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    private final void G1(int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ev(Object obj, Context context, f6c f6cVar, byte b) {
        super(context, f6cVar);
        this.j3 = b;
        this.k3 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ev(byte b, Context context, Object obj) {
        super(context, null);
        this.j3 = b;
        this.k3 = obj;
    }
}
