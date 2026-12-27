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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cw extends pn9 {
    public final /* synthetic */ byte i3;
    public final /* synthetic */ Object j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cw(i94 i94Var, Context context, g94 g94Var) {
        super(context, null);
        this.i3 = (byte) 16;
        this.j3 = i94Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(an.M(4.0f));
        hrd.l(this, 20, fqd.c6, this.r2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        yt ytVar = new yt((byte) 6);
        ytVar.i1(0);
        setLayoutManager(ytVar);
        setAdapter(g94Var);
    }

    @Override // pn9
    public final boolean C1(View view) {
        switch (this.i3) {
            case 21:
                return !(view instanceof sp4) || ((sp4) view).getDraggingProgress() <= 0.0f;
            default:
                return super.C1(view);
        }
    }

    @Override // pn9
    public final boolean L0(float f) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 8:
                s42 s42Var = ((f62) obj).d;
                return f >= ((float) ((an.M(30.0f) + s42Var.i3.b[0]) + (!s42Var.o1 ? s42Var.W.c : 0)));
            case 11:
                s42 s42Var2 = ((sa2) obj).d;
                return f >= ((float) ((an.M(30.0f) + s42Var2.i3.b[0]) + (!s42Var2.o1 ? s42Var2.W.c : 0)));
            default:
                return super.L0(f);
        }
    }

    @Override // pn9
    public final boolean M0(View view) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 3:
                return view != ((w91) obj).a0;
            case 18:
                ro4 ro4Var = (ro4) obj;
                return ro4Var.isEnabled() && ro4Var.N.b();
            default:
                return super.M0(view);
        }
    }

    @Override // pn9
    public final boolean O0(View view, float f, float f2) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 2:
                return ((e11) obj).A0(view, f, f2);
            case 18:
                if (((ro4) obj).n) {
                    int M = an.M(6.0f);
                    RectF rectF = ((po4) view).f;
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

    @Override // pn9
    public final Integer d1(int i) {
        int i2;
        byte b = this.i3;
        Object obj = this.j3;
        bqd bqdVar = this.r2;
        switch (b) {
            case 14:
                i2 = ((DataSettingsActivity) obj).resetDownloadRow;
                return i == i2 ? Integer.valueOf(fqd.q1(0.1f, fqd.u0(fqd.j7, bqdVar))) : Integer.valueOf(fqd.u0(fqd.c6, bqdVar));
            case 17:
                ArrayList arrayList = ((yn4) obj).T;
                qn4 qn4Var = (i < 0 || i >= arrayList.size()) ? null : (qn4) arrayList.get(i);
                return (qn4Var == null || !qn4Var.l) ? Integer.valueOf(fqd.u0(fqd.c6, bqdVar)) : Integer.valueOf(fqd.q1(0.12f, fqd.u0(fqd.j7, bqdVar)));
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
    @Override // pn9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        mm6 mm6Var;
        di7 di7Var;
        int i;
        int i2;
        ArrayList arrayList;
        int i3;
        float f;
        int i4;
        cw cwVar;
        ch7 currentMessagesGroup;
        int i5;
        int backgroundDrawableLeft;
        int backgroundDrawableRight;
        int backgroundDrawableTop;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        ch7 currentMessagesGroup2;
        View view;
        byte b = this.i3;
        float f2 = 0.0f;
        float f3 = 2.0f;
        boolean z = false;
        Object obj = this.j3;
        switch (b) {
            case 1:
                m02 m02Var = (m02) obj;
                cw cwVar2 = m02Var.c;
                if (cwVar2.getLayoutManager() != null && cwVar2.getAdapter() != null && cwVar2.getAdapter().b() != 0) {
                    float M = m02Var.h - an.M(8.0f);
                    m02Var.e = M - an.M(16.0f);
                    eo0 eo0Var = m02Var.r;
                    if (eo0Var != null) {
                        eo0Var.draw(canvas);
                    }
                    RectF rectF = an.P;
                    rectF.set((getMeasuredWidth() / 2.0f) - an.M(12.0f), M - an.M(4.0f), (getMeasuredWidth() / 2.0f) + an.M(12.0f), M);
                    canvas.drawRoundRect(rectF, an.M(4.0f), an.M(4.0f), m02Var.d);
                    super.dispatchDraw(canvas);
                    break;
                } else {
                    super.dispatchDraw(canvas);
                    break;
                }
                break;
            case 4:
                super.dispatchDraw(canvas);
                ((hb1) obj).J = false;
                break;
            case 19:
                if (getAdapter() == ((np4) obj).b0) {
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
                fo5 fo5Var = (fo5) obj;
                if (fo5Var.D0 != null && fo5Var.E0 >= 1.0f) {
                    canvas.save();
                    int measuredHeight = fo5Var.D0.getMeasuredHeight();
                    aVar = ((e) fo5Var).actionBar;
                    canvas.translate(0.0f, -(measuredHeight - aVar.getMeasuredHeight()));
                    fo5Var.D0.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            case 25:
                tk8 tk8Var = (tk8) obj;
                int i12 = -1;
                if (!tk8Var.j0) {
                    int i13 = 0;
                    while (true) {
                        if (i13 < getChildCount()) {
                            View childAt = getChildAt(i13);
                            if (!(childAt instanceof hm6) || (mm6Var = ((hm6) childAt).O) == null) {
                                i13++;
                            } else {
                                i12 = mm6Var.a;
                            }
                        }
                    }
                }
                if (i12 > tk8Var.J) {
                    tk8Var.J = i12;
                    mr2 mr2Var = tk8Var.m0.B1;
                    if (mr2Var != null) {
                        mr2Var.setCount(tk8Var.getUnreadMessagesCount());
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 26:
                vp6 vp6Var = (vp6) obj;
                RectF rectF2 = vp6Var.d0;
                if (vp6Var.c0 != null) {
                    int M2 = an.M(12.0f);
                    vp6Var.c0.setBounds(-M2, vp6Var.e0 - M2, getWidth() + M2, getHeight() + M2);
                    vp6Var.c0.draw(canvas);
                    byte b2 = vp6Var.Q0;
                    if (b2 == 0 || b2 == 1) {
                        int M3 = an.M(36.0f);
                        rectF2.set((getWidth() - M3) / 2.0f, an.M(10.0f) + vp6Var.e0, (getWidth() + M3) / 2.0f, an.M(4.0f) + r7);
                        fqd.q0.setColor(vp6Var.getThemedColor(fqd.rj));
                        canvas.drawRoundRect(rectF2, an.M(2.0f), an.M(2.0f), fqd.q0);
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 27:
                int i14 = 1;
                di7 di7Var2 = (di7) obj;
                tb1 tb1Var = di7Var2.b;
                for (int i15 = 0; i15 < getChildCount(); i15++) {
                    View childAt2 = getChildAt(i15);
                    if (childAt2 instanceof vf2) {
                        ((vf2) childAt2).P3(tb1Var.getMeasuredWidth(), tb1Var.getBackgroundSizeY());
                    }
                }
                int childCount = getChildCount();
                ch7 ch7Var = null;
                for (int i16 = 0; i16 < childCount; i16++) {
                    View childAt3 = getChildAt(i16);
                    if ((childAt3 instanceof vf2) && ((currentMessagesGroup2 = ((vf2) childAt3).getCurrentMessagesGroup()) == null || currentMessagesGroup2 != ch7Var)) {
                        ch7Var = currentMessagesGroup2;
                    }
                }
                int i17 = 0;
                while (i17 < 3) {
                    ji7 ji7Var = di7Var2.g0;
                    ArrayList arrayList2 = ji7Var.I;
                    cw cwVar3 = di7Var2.f;
                    ji7Var.I.clear();
                    int i18 = 2;
                    if (i17 != 2 || cwVar3.Z1) {
                        int i19 = z ? 1 : 0;
                        ?? r15 = z;
                        while (i19 < childCount) {
                            View childAt4 = cwVar3.getChildAt(i19);
                            if (childAt4 instanceof vf2) {
                                vf2 vf2Var = (vf2) childAt4;
                                if (childAt4.getY() <= cwVar3.getHeight() && childAt4.getY() + childAt4.getHeight() >= f2 && (currentMessagesGroup = vf2Var.getCurrentMessagesGroup()) != null) {
                                    bh7 bh7Var = currentMessagesGroup.m;
                                    if (i17 == 0) {
                                        i5 = i14;
                                        if (currentMessagesGroup.d.size() == i5) {
                                        }
                                    } else {
                                        i5 = i14;
                                    }
                                    if ((i17 != i5 || bh7Var.i) && ((i17 != 0 || !vf2Var.getMessageObject().Z) && (i17 != 1 || vf2Var.getMessageObject().Z))) {
                                        boolean z2 = vf2Var.Ya;
                                        if (i17 == i18) {
                                            if (!z2) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                                bh7Var.a = r15;
                                                bh7Var.b = r15;
                                                bh7Var.c = r15;
                                                bh7Var.d = r15;
                                                bh7Var.l = r15;
                                                bh7Var.k = r15;
                                                bh7Var.m = vf2Var;
                                                arrayList2.add(currentMessagesGroup);
                                            }
                                            bh7Var.k = vf2Var.W2();
                                            bh7Var.l = vf2Var.V2();
                                            backgroundDrawableLeft = vf2Var.getBackgroundDrawableLeft() + vf2Var.getLeft();
                                            backgroundDrawableRight = vf2Var.getBackgroundDrawableRight() + vf2Var.getLeft();
                                            backgroundDrawableTop = vf2Var.getBackgroundDrawableTop() + vf2Var.getPaddingTop() + vf2Var.getTop();
                                            int backgroundDrawableBottom = vf2Var.getBackgroundDrawableBottom() + vf2Var.getPaddingTop() + vf2Var.getTop();
                                            if ((vf2Var.getCurrentPosition().l & 4) == 0) {
                                                backgroundDrawableTop -= an.M(10.0f);
                                            }
                                            if ((vf2Var.getCurrentPosition().l & 8) == 0) {
                                                backgroundDrawableBottom = an.M(10.0f) + backgroundDrawableBottom;
                                            }
                                            i6 = backgroundDrawableBottom;
                                            if (vf2Var.Ya) {
                                                bh7Var.m = vf2Var;
                                            }
                                            i7 = bh7Var.b;
                                            if (i7 != 0 || backgroundDrawableTop < i7) {
                                                bh7Var.b = backgroundDrawableTop;
                                            }
                                            i8 = bh7Var.d;
                                            if (i8 != 0 || i6 > i8) {
                                                bh7Var.d = i6;
                                            }
                                            i9 = bh7Var.a;
                                            if (i9 != 0 || backgroundDrawableLeft < i9) {
                                                bh7Var.a = backgroundDrawableLeft;
                                            }
                                            i10 = bh7Var.c;
                                            if (i10 != 0 || backgroundDrawableRight > i10) {
                                                bh7Var.c = backgroundDrawableRight;
                                            }
                                        } else {
                                            if (z2) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                            }
                                            bh7Var.k = vf2Var.W2();
                                            bh7Var.l = vf2Var.V2();
                                            backgroundDrawableLeft = vf2Var.getBackgroundDrawableLeft() + vf2Var.getLeft();
                                            backgroundDrawableRight = vf2Var.getBackgroundDrawableRight() + vf2Var.getLeft();
                                            backgroundDrawableTop = vf2Var.getBackgroundDrawableTop() + vf2Var.getPaddingTop() + vf2Var.getTop();
                                            int backgroundDrawableBottom2 = vf2Var.getBackgroundDrawableBottom() + vf2Var.getPaddingTop() + vf2Var.getTop();
                                            if ((vf2Var.getCurrentPosition().l & 4) == 0) {
                                            }
                                            if ((vf2Var.getCurrentPosition().l & 8) == 0) {
                                            }
                                            i6 = backgroundDrawableBottom2;
                                            if (vf2Var.Ya) {
                                            }
                                            i7 = bh7Var.b;
                                            if (i7 != 0) {
                                            }
                                            bh7Var.b = backgroundDrawableTop;
                                            i8 = bh7Var.d;
                                            if (i8 != 0) {
                                            }
                                            bh7Var.d = i6;
                                            i9 = bh7Var.a;
                                            if (i9 != 0) {
                                            }
                                            bh7Var.a = backgroundDrawableLeft;
                                            i10 = bh7Var.c;
                                            if (i10 != 0) {
                                            }
                                            bh7Var.c = backgroundDrawableRight;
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
                            ch7 ch7Var2 = (ch7) arrayList3.get(i20);
                            if (ch7Var2 == null) {
                                di7Var = di7Var2;
                                i2 = i17;
                                arrayList = arrayList3;
                                i3 = i20;
                                f = f3;
                                i4 = childCount;
                                cwVar = cwVar3;
                            } else {
                                bh7 bh7Var2 = ch7Var2.m;
                                float Y1 = bh7Var2.m.Y1(true);
                                float f4 = bh7Var2.a + Y1 + bh7Var2.e;
                                float f5 = bh7Var2.b + bh7Var2.f;
                                float f6 = bh7Var2.g + bh7Var2.c + Y1;
                                float f7 = bh7Var2.d + bh7Var2.h;
                                if (!bh7Var2.j) {
                                    f5 += bh7Var2.m.getTranslationY();
                                    f7 += bh7Var2.m.getTranslationY();
                                }
                                if (f5 < (-an.M(20.0f))) {
                                    f5 = -an.M(20.0f);
                                }
                                float f8 = f5;
                                if (f7 > an.M(20.0f) + cwVar3.getMeasuredHeight()) {
                                    f7 = an.M(20.0f) + cwVar3.getMeasuredHeight();
                                }
                                float f9 = f7;
                                boolean z3 = (bh7Var2.m.getScaleX() == 1.0f && bh7Var2.m.getScaleY() == 1.0f) ? false : true;
                                if (z3) {
                                    canvas.save();
                                    di7Var = di7Var2;
                                    i = childCount;
                                    i2 = i17;
                                    canvas.scale(bh7Var2.m.getScaleX(), bh7Var2.m.getScaleY(), wr1.x(f6, f4, f3, f4), wr1.x(f9, f8, f3, f8));
                                } else {
                                    di7Var = di7Var2;
                                    i = childCount;
                                    i2 = i17;
                                }
                                arrayList = arrayList3;
                                i3 = i20;
                                f = f3;
                                i4 = i;
                                cwVar = cwVar3;
                                bh7Var2.m.L0(canvas, (int) f4, (int) f8, (int) f6, (int) f9, bh7Var2.k, bh7Var2.l, false, 0);
                                bh7Var2.m = null;
                                bh7Var2.o = ch7Var2.c;
                                if (z3) {
                                    canvas.restore();
                                    for (int i21 = 0; i21 < i4; i21++) {
                                        View childAt5 = cwVar.getChildAt(i21);
                                        if (childAt5 instanceof vf2) {
                                            vf2 vf2Var2 = (vf2) childAt5;
                                            if (vf2Var2.getCurrentMessagesGroup() == ch7Var2) {
                                                int left = vf2Var2.getLeft();
                                                int top = vf2Var2.getTop();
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
                            di7Var2 = di7Var;
                        }
                    }
                    i17++;
                    childCount = childCount;
                    f3 = f3;
                    di7Var2 = di7Var2;
                    f2 = 0.0f;
                    z = false;
                    i14 = 1;
                }
                super.dispatchDraw(canvas);
                break;
            case 28:
                wj8 wj8Var = (wj8) obj;
                Paint paint = wj8Var.x;
                RectF rectF3 = wj8Var.s;
                RectF rectF4 = wj8Var.r;
                RectF rectF5 = wj8Var.n;
                vh6 vh6Var = wj8Var.b;
                if (!wj8Var.f.isEmpty()) {
                    float f10 = wj8Var.e.f(false, wj8Var.d);
                    double d = f10;
                    int j = Utilities.j((int) Math.floor(d), r9.size() - 1, 0);
                    int j2 = Utilities.j((int) Math.ceil(d), r9.size() - 1, 0);
                    View m = vh6Var.m(j);
                    View m2 = vh6Var.m(j2);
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
                    paint.setColor(wj8Var.y);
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

    @Override // pn9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        me meVar;
        qo9 N;
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    z72 z72Var = (z72) obj;
                    if (motionEvent.getY() < z72Var.N0 && (meVar = z72Var.h0) != null && meVar.getVisibility() == 0 && (N = N(0)) != null && motionEvent.getY() >= an.M(32.0f) + Math.max(0, N.a.getTop())) {
                    }
                }
                break;
            case 22:
                if (!((b35) obj).O) {
                    break;
                }
                break;
            case 23:
                c65 c65Var = (c65) obj;
                if (motionEvent.getActionMasked() == 0) {
                    c65Var.Q1 = motionEvent.getY() < ((float) (c65Var.B0() + c65Var.O1));
                    ValueAnimator valueAnimator = c65Var.S1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                }
                break;
            case 25:
                if (!((tk8) obj).j0) {
                    break;
                }
                break;
            case 26:
                if (motionEvent.getActionMasked() != 0 || motionEvent.getY() >= ((vp6) obj).e0) {
                    break;
                }
                break;
            case 29:
                wk9 wk9Var = (wk9) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && wk9Var.getPullingLeftProgress() > 0.95f) {
                        wk9Var.o();
                    } else if (wk9Var.F0 != 0.0f) {
                        ValueAnimator valueAnimator2 = wk9Var.C0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(wk9Var.F0, 0.0f);
                        wk9Var.C0 = ofFloat;
                        ofFloat.addUpdateListener(new e69(wk9Var, (byte) 11));
                        wk9Var.C0.setDuration(150L);
                        wk9Var.C0.start();
                    }
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0162  */
    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        vf2 vf2Var;
        ImageReceiver avatarImage;
        boolean z;
        int y;
        int b;
        byte b2 = this.i3;
        Object obj = this.j3;
        switch (b2) {
            case 5:
                ti1 ti1Var = (ti1) obj;
                if (view instanceof dg2) {
                    canvas.save();
                    canvas.translate(view.getX(), view.getY());
                    ((dg2) view).a(canvas);
                    canvas.restore();
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if ((view instanceof vf2) && (avatarImage = (vf2Var = (vf2) view).getAvatarImage()) != null) {
                    if (!vf2Var.getMessageObject().Z) {
                        ti1Var.w.getClass();
                        if (RecyclerView.U(vf2Var) != -1) {
                            z = true;
                            if (!vf2Var.getMessageObject().Z) {
                                avatarImage.u0(false, false);
                                break;
                            } else {
                                int y2 = (int) view.getY();
                                if (vf2Var.j() && (b = ti1Var.w.W(view).b()) >= 0) {
                                    if (ti1Var.w.N(b + 1) != null) {
                                        avatarImage.u0(false, false);
                                        break;
                                    }
                                }
                                float checkBoxTranslation = vf2Var.getCheckBoxTranslation() + vf2Var.getSlidingOffsetX();
                                int layoutHeight = vf2Var.getLayoutHeight() + ((int) view.getY());
                                int measuredHeight = ti1Var.w.getMeasuredHeight() - ti1Var.w.getPaddingBottom();
                                if (layoutHeight > measuredHeight) {
                                    layoutHeight = measuredHeight;
                                }
                                if (vf2Var.f() && (r12 = ti1Var.w.W(view).b()) >= 0) {
                                    int i = 0;
                                    while (i < 20) {
                                        i++;
                                        int b3 = b3 - 1;
                                        qo9 N = ti1Var.w.N(b3);
                                        if (N != null) {
                                            View view2 = N.a;
                                            int top = view2.getTop();
                                            if (view2 instanceof vf2) {
                                                vf2Var = (vf2) view2;
                                                if (vf2Var.f()) {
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
                                if (!vf2Var.j() && layoutHeight > (y = (int) (vf2Var.getY() + vf2Var.getMeasuredHeight()))) {
                                    layoutHeight = y;
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                    canvas.translate(checkBoxTranslation, 0.0f);
                                }
                                if (vf2Var.getCurrentMessagesGroup() != null && vf2Var.getCurrentMessagesGroup().m.j) {
                                    layoutHeight = (int) (layoutHeight - vf2Var.getTranslationY());
                                }
                                if (z) {
                                    avatarImage.P0 = layoutHeight - an.M(44.0f);
                                }
                                if (vf2Var.a()) {
                                    avatarImage.setAlpha(vf2Var.getAlpha());
                                    canvas.scale(vf2Var.getScaleX(), vf2Var.getScaleY(), vf2Var.getPivotX() + vf2Var.getX(), vf2Var.getY() + (vf2Var.getHeight() >> 1));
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
                    if (!vf2Var.getMessageObject().Z) {
                    }
                }
                break;
            case 19:
                if (getAdapter() != ((np4) obj).b0 || W(view).f != 1) {
                    break;
                }
                break;
            case 27:
                if (!(view instanceof vf2)) {
                    break;
                } else {
                    vf2 vf2Var2 = (vf2) view;
                    boolean drawChild2 = super.drawChild(canvas, view, j);
                    vf2Var2.T0(canvas);
                    canvas.save();
                    canvas.translate(vf2Var2.getX(), vf2Var2.getY());
                    canvas.save();
                    canvas.scale(vf2Var2.getScaleX(), vf2Var2.getScaleY(), vf2Var2.getPivotX(), vf2Var2.getPivotY());
                    vf2Var2.e1(canvas, true);
                    vf2Var2.h3(true);
                    vf2Var2.i1(canvas);
                    if (vf2Var2.getCurrentMessagesGroup() == null || ((vf2Var2.getCurrentPosition() != null && (((vf2Var2.getCurrentPosition().l & vf2Var2.x()) != 0 && (vf2Var2.getCurrentPosition().l & 1) != 0) || (vf2Var2.getCurrentMessagesGroup() != null && vf2Var2.getCurrentMessagesGroup().i))) || vf2Var2.getTransitionParams().x0)) {
                        vf2Var2.R0(vf2Var2.getAlpha(), canvas, false);
                        vf2Var2.s1(canvas, vf2Var2.getAlpha(), null);
                        vf2Var2.W0(canvas, vf2Var2.getAlpha());
                    }
                    if (vf2Var2.getCurrentMessagesGroup() != null || vf2Var2.getTransitionParams().x0) {
                        vf2Var2.j1(canvas, vf2Var2.getAlpha());
                    }
                    if ((vf2Var2.getCurrentPosition() != null && vf2Var2.getCurrentPosition().h) || vf2Var2.getTransitionParams().x0) {
                        vf2Var2.C1(vf2Var2.getAlpha(), canvas, true);
                    }
                    vf2Var2.l1(canvas);
                    canvas.restore();
                    vf2Var2.getTransitionParams().d();
                    canvas.restore();
                    break;
                }
                break;
            case 29:
                kl9 kl9Var = ((wk9) obj).p0;
                if (kl9Var == null || !(view instanceof uk9) || !((uk9) view).e.equals(kl9Var)) {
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
                View view = ((gk2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 25:
                super.invalidate();
                ((tk8) obj).invalidate();
                break;
            case 28:
                super.invalidate();
                fj8 fj8Var = ((wj8) obj).J;
                if (fj8Var != null) {
                    fj8Var.run();
                    break;
                }
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.i3) {
            case 6:
                super.onAttachedToWindow();
                aq7 aq7Var = ((qx1) this.j3).f4;
                if (aq7Var != null) {
                    q28.f(aq7Var.r).b(aq7Var, q28.G5);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.i3) {
            case 6:
                super.onDetachedFromWindow();
                aq7 aq7Var = ((qx1) this.j3).f4;
                if (aq7Var != null) {
                    an.r(aq7Var.I);
                    q28.f(aq7Var.r).n(aq7Var, q28.G5);
                    break;
                }
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((q52) obj).d.i3.b[0] - an.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((n92) obj).b0 == null) {
                    break;
                }
                break;
            case 12:
                if (!((th2) obj).L) {
                    break;
                }
                break;
            case 15:
                g34 g34Var = (g34) obj;
                boolean h = g13.e().h(motionEvent, g34Var.b, g34Var.f, this.r2);
                if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                    break;
                }
                break;
            case 16:
                if (getParent() != null && getParent().getParent() != null) {
                    getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1) || canScrollHorizontally(1));
                    ((i94) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                break;
            case 22:
                if (!((b35) obj).O) {
                    break;
                }
                break;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        hh7 hh7Var;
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
                ti1 ti1Var = (ti1) obj;
                if (ti1Var.w != null && ti1Var.y != null && (i5 = ti1Var.R0) >= 0) {
                    if (ti1Var.Q0 != 0) {
                        while (true) {
                            qi1 qi1Var = ti1Var.I;
                            if (i6 < qi1Var.d) {
                                if (i6 < qi1Var.f || i6 >= qi1Var.h) {
                                    hh7Var = null;
                                } else {
                                    ArrayList arrayList = qi1Var.n.t0;
                                    hh7Var = (hh7) arrayList.get((arrayList.size() - (i6 - qi1Var.f)) - 1);
                                }
                                if (hh7Var == null || hh7Var.T != ti1Var.Q0) {
                                    i6++;
                                } else {
                                    i5 = i6;
                                }
                            }
                        }
                    }
                    ti1Var.y.h1(i5, ti1Var.S0, true);
                    ti1Var.R0 = -1;
                    ti1Var.Q0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.s0().s();
                break;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                z72 z72Var = (z72) obj;
                z72Var.A0();
                z72Var.x0();
                break;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                c65 c65Var = (c65) obj;
                ValueAnimator valueAnimator = c65Var.J1;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    G1();
                }
                c65Var.G0();
                break;
            case 27:
                di7 di7Var = (di7) obj;
                int i7 = di7Var.a;
                if (di7Var.O) {
                    if (i7 != 0) {
                        B0(0);
                    }
                    di7Var.O = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                di7Var.j();
                cw cwVar = di7Var.f;
                if (di7Var.b0) {
                    if (cwVar.computeVerticalScrollRange() > cwVar.computeVerticalScrollExtent()) {
                        di7Var.postDelayed(new uh7(di7Var, objArr == true ? 1 : 0), 0L);
                    }
                    di7Var.b0 = false;
                }
                if (di7Var.R && i7 == 0) {
                    int i8 = di7Var.P;
                    int i9 = di7Var.Q;
                    di7Var.R = false;
                    post(new av((Object) this, i8, i9, (byte) 11));
                    break;
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View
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

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.i3) {
            case 23:
                super.onSizeChanged(i, i2, i3, i4);
                for (int i5 = 0; i5 < getChildCount(); i5++) {
                    if (getChildAt(i5) instanceof x55) {
                        getChildAt(i5).forceLayout();
                    }
                }
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((q52) obj).d.i3.b[0] - an.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((n92) obj).b0 == null) {
                    break;
                }
                break;
            case 12:
                if (!((th2) obj).L) {
                    break;
                }
                break;
            case 21:
                byte b2 = 1;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    an.i3(new ap4(this, b2), 250L);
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
                    ((di7) this.j3).e.U();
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
                n92 n92Var = (n92) obj;
                n92Var.invalidate();
                n92Var.d.q1(n92Var, i);
                m92 m92Var = n92Var.P;
                boolean z = true;
                int i2 = 0;
                boolean z2 = m92Var.y == null;
                if (z2) {
                    m92Var.y = m92Var.d();
                } else {
                    boolean[] d = m92Var.d();
                    if (d.length == m92Var.y.length) {
                        while (true) {
                            if (i2 >= d.length) {
                                z = z2;
                            } else if (d[i2] == m92Var.y[i2]) {
                                i2++;
                            }
                        }
                    }
                    z2 = z;
                }
                if (z2) {
                    m92Var.invalidate();
                    break;
                }
                break;
            case 11:
                break;
            case 27:
                ((di7) obj).e.F();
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

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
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
                if (!((pp4) obj).r1) {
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
                ((ro4) this.j3).invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    private final void I1(int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cw(Object obj, Context context, bqd bqdVar, byte b) {
        super(context, bqdVar);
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
