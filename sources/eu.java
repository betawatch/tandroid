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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class eu extends ub9 {
    public final /* synthetic */ byte f3;
    public final /* synthetic */ Object g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eu(w34 w34Var, Context context, u34 u34Var) {
        super(context, null);
        this.f3 = (byte) 16;
        this.g3 = w34Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(gl.M(4.0f));
        cub.l(this, 20, etb.i6, this.o2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        yr yrVar = new yr((byte) 6);
        yrVar.i1(0);
        setLayoutManager(yrVar);
        setAdapter(u34Var);
    }

    @Override // ub9
    public final boolean A1(View view) {
        switch (this.f3) {
            case 21:
                return !(view instanceof ej4) || ((ej4) view).getDraggingProgress() <= 0.0f;
            default:
                return super.A1(view);
        }
    }

    @Override // ub9
    public final boolean I0(float f) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 8:
                j22 j22Var = ((w32) obj).d;
                return f >= ((float) ((gl.M(30.0f) + j22Var.f3.b[0]) + (!j22Var.l1 ? j22Var.T.c : 0)));
            case 11:
                j22 j22Var2 = ((g82) obj).d;
                return f >= ((float) ((gl.M(30.0f) + j22Var2.f3.b[0]) + (!j22Var2.l1 ? j22Var2.T.c : 0)));
            default:
                return super.I0(f);
        }
    }

    @Override // ub9
    public final boolean J0(View view) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 3:
                return view != ((l71) obj).X;
            case 18:
                fi4 fi4Var = (fi4) obj;
                return fi4Var.isEnabled() && fi4Var.K.b();
            default:
                return super.J0(view);
        }
    }

    @Override // ub9
    public final boolean L0(View view, float f, float f2) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 2:
                return ((zy0) obj).z0(view, f, f2);
            case 18:
                if (((fi4) obj).n) {
                    int M = gl.M(6.0f);
                    RectF rectF = ((di4) view).f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        return false;
                    }
                }
                return true;
            default:
                return super.L0(view, f, f2);
        }
    }

    @Override // ub9
    public final Integer a1(int i) {
        int i2;
        byte b = this.f3;
        Object obj = this.g3;
        atb atbVar = this.o2;
        switch (b) {
            case 14:
                i2 = ((DataSettingsActivity) obj).resetDownloadRow;
                return i == i2 ? Integer.valueOf(etb.p1(0.1f, etb.v0(etb.p7, atbVar))) : Integer.valueOf(etb.v0(etb.i6, atbVar));
            case 17:
                ArrayList arrayList = ((lh4) obj).Q;
                bh4 bh4Var = (i < 0 || i >= arrayList.size()) ? null : (bh4) arrayList.get(i);
                return (bh4Var == null || !bh4Var.l) ? Integer.valueOf(etb.v0(etb.i6, atbVar)) : Integer.valueOf(etb.p1(0.12f, etb.v0(etb.p7, atbVar)));
            case 24:
                return 0;
            default:
                return super.a1(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ea  */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v8, types: [boolean, int] */
    @Override // ub9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        sc6 sc6Var;
        v87 v87Var;
        int i;
        int i2;
        ArrayList arrayList;
        int i3;
        float f;
        int i4;
        eu euVar;
        u77 currentMessagesGroup;
        int i5;
        int backgroundDrawableLeft;
        int backgroundDrawableRight;
        int backgroundDrawableTop;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        u77 currentMessagesGroup2;
        View view;
        byte b = this.f3;
        float f2 = 0.0f;
        float f3 = 2.0f;
        boolean z = false;
        Object obj = this.g3;
        switch (b) {
            case 1:
                fy1 fy1Var = (fy1) obj;
                eu euVar2 = fy1Var.c;
                if (euVar2.getLayoutManager() != null && euVar2.getAdapter() != null && euVar2.getAdapter().b() != 0) {
                    float M = fy1Var.h - gl.M(8.0f);
                    fy1Var.e = M - gl.M(16.0f);
                    ul0 ul0Var = fy1Var.r;
                    if (ul0Var != null) {
                        ul0Var.draw(canvas);
                    }
                    RectF rectF = gl.P;
                    rectF.set((getMeasuredWidth() / 2.0f) - gl.M(12.0f), M - gl.M(4.0f), (getMeasuredWidth() / 2.0f) + gl.M(12.0f), M);
                    canvas.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), fy1Var.d);
                    super.dispatchDraw(canvas);
                    break;
                } else {
                    super.dispatchDraw(canvas);
                    break;
                }
                break;
            case 4:
                super.dispatchDraw(canvas);
                ((x81) obj).G = false;
                break;
            case 19:
                if (getAdapter() == ((zi4) obj).V) {
                    for (int i11 = 0; i11 < getChildCount(); i11++) {
                        if (U(getChildAt(i11)).f == 1) {
                            canvas.save();
                            canvas.translate(getChildAt(i11).getX(), (getChildAt(i11).getY() - getChildAt(i11).getMeasuredHeight()) + gl.M(2.0f));
                            getChildAt(i11).draw(canvas);
                            canvas.restore();
                            invalidate();
                        }
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 23:
                super.dispatchDraw(canvas);
                df5 df5Var = (df5) obj;
                if (df5Var.A0 != null && df5Var.B0 >= 1.0f) {
                    canvas.save();
                    int measuredHeight = df5Var.A0.getMeasuredHeight();
                    aVar = ((e) df5Var).actionBar;
                    canvas.translate(0.0f, -(measuredHeight - aVar.getMeasuredHeight()));
                    df5Var.A0.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            case 24:
                l98 l98Var = (l98) obj;
                int i12 = -1;
                if (!l98Var.g0) {
                    int i13 = 0;
                    while (true) {
                        if (i13 < getChildCount()) {
                            View childAt = getChildAt(i13);
                            if (!(childAt instanceof nc6) || (sc6Var = ((nc6) childAt).L) == null) {
                                i13++;
                            } else {
                                i12 = sc6Var.a;
                            }
                        }
                    }
                }
                if (i12 > l98Var.G) {
                    l98Var.G = i12;
                    fo2 fo2Var = l98Var.j0.N1;
                    if (fo2Var != null) {
                        fo2Var.setCount(l98Var.getUnreadMessagesCount());
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 25:
                ag6 ag6Var = (ag6) obj;
                RectF rectF2 = ag6Var.a0;
                if (ag6Var.Z != null) {
                    int M2 = gl.M(12.0f);
                    ag6Var.Z.setBounds(-M2, ag6Var.b0 - M2, getWidth() + M2, getHeight() + M2);
                    ag6Var.Z.draw(canvas);
                    byte b2 = ag6Var.N0;
                    if (b2 == 0 || b2 == 1) {
                        int M3 = gl.M(36.0f);
                        rectF2.set((getWidth() - M3) / 2.0f, gl.M(10.0f) + ag6Var.b0, (getWidth() + M3) / 2.0f, gl.M(4.0f) + r7);
                        etb.s0.setColor(ag6Var.getThemedColor(etb.zj));
                        canvas.drawRoundRect(rectF2, gl.M(2.0f), gl.M(2.0f), etb.s0);
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 26:
                int i14 = 1;
                v87 v87Var2 = (v87) obj;
                k91 k91Var = v87Var2.b;
                for (int i15 = 0; i15 < getChildCount(); i15++) {
                    View childAt2 = getChildAt(i15);
                    if (childAt2 instanceof yc2) {
                        ((yc2) childAt2).B3(k91Var.getMeasuredWidth(), k91Var.getBackgroundSizeY());
                    }
                }
                int childCount = getChildCount();
                u77 u77Var = null;
                for (int i16 = 0; i16 < childCount; i16++) {
                    View childAt3 = getChildAt(i16);
                    if ((childAt3 instanceof yc2) && ((currentMessagesGroup2 = ((yc2) childAt3).getCurrentMessagesGroup()) == null || currentMessagesGroup2 != u77Var)) {
                        u77Var = currentMessagesGroup2;
                    }
                }
                int i17 = 0;
                while (i17 < 3) {
                    b97 b97Var = v87Var2.d0;
                    ArrayList arrayList2 = b97Var.F;
                    eu euVar3 = v87Var2.f;
                    b97Var.F.clear();
                    int i18 = 2;
                    if (i17 != 2 || euVar3.W1) {
                        int i19 = z ? 1 : 0;
                        ?? r15 = z;
                        while (i19 < childCount) {
                            View childAt4 = euVar3.getChildAt(i19);
                            if (childAt4 instanceof yc2) {
                                yc2 yc2Var = (yc2) childAt4;
                                if (childAt4.getY() <= euVar3.getHeight() && childAt4.getY() + childAt4.getHeight() >= f2 && (currentMessagesGroup = yc2Var.getCurrentMessagesGroup()) != null) {
                                    t77 t77Var = currentMessagesGroup.m;
                                    if (i17 == 0) {
                                        i5 = i14;
                                        if (currentMessagesGroup.d.size() == i5) {
                                        }
                                    } else {
                                        i5 = i14;
                                    }
                                    if ((i17 != i5 || t77Var.i) && ((i17 != 0 || !yc2Var.getMessageObject().Z) && (i17 != 1 || yc2Var.getMessageObject().Z))) {
                                        boolean z2 = yc2Var.Ma;
                                        if (i17 == i18) {
                                            if (!z2) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                                t77Var.a = r15;
                                                t77Var.b = r15;
                                                t77Var.c = r15;
                                                t77Var.d = r15;
                                                t77Var.l = r15;
                                                t77Var.k = r15;
                                                t77Var.m = yc2Var;
                                                arrayList2.add(currentMessagesGroup);
                                            }
                                            t77Var.k = yc2Var.L2();
                                            t77Var.l = yc2Var.K2();
                                            backgroundDrawableLeft = yc2Var.getBackgroundDrawableLeft() + yc2Var.getLeft();
                                            backgroundDrawableRight = yc2Var.getBackgroundDrawableRight() + yc2Var.getLeft();
                                            backgroundDrawableTop = yc2Var.getBackgroundDrawableTop() + yc2Var.getPaddingTop() + yc2Var.getTop();
                                            int backgroundDrawableBottom = yc2Var.getBackgroundDrawableBottom() + yc2Var.getPaddingTop() + yc2Var.getTop();
                                            if ((yc2Var.getCurrentPosition().l & 4) == 0) {
                                                backgroundDrawableTop -= gl.M(10.0f);
                                            }
                                            if ((yc2Var.getCurrentPosition().l & 8) == 0) {
                                                backgroundDrawableBottom = gl.M(10.0f) + backgroundDrawableBottom;
                                            }
                                            i6 = backgroundDrawableBottom;
                                            if (yc2Var.Ma) {
                                                t77Var.m = yc2Var;
                                            }
                                            i7 = t77Var.b;
                                            if (i7 != 0 || backgroundDrawableTop < i7) {
                                                t77Var.b = backgroundDrawableTop;
                                            }
                                            i8 = t77Var.d;
                                            if (i8 != 0 || i6 > i8) {
                                                t77Var.d = i6;
                                            }
                                            i9 = t77Var.a;
                                            if (i9 != 0 || backgroundDrawableLeft < i9) {
                                                t77Var.a = backgroundDrawableLeft;
                                            }
                                            i10 = t77Var.c;
                                            if (i10 != 0 || backgroundDrawableRight > i10) {
                                                t77Var.c = backgroundDrawableRight;
                                            }
                                        } else {
                                            if (z2) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                            }
                                            t77Var.k = yc2Var.L2();
                                            t77Var.l = yc2Var.K2();
                                            backgroundDrawableLeft = yc2Var.getBackgroundDrawableLeft() + yc2Var.getLeft();
                                            backgroundDrawableRight = yc2Var.getBackgroundDrawableRight() + yc2Var.getLeft();
                                            backgroundDrawableTop = yc2Var.getBackgroundDrawableTop() + yc2Var.getPaddingTop() + yc2Var.getTop();
                                            int backgroundDrawableBottom2 = yc2Var.getBackgroundDrawableBottom() + yc2Var.getPaddingTop() + yc2Var.getTop();
                                            if ((yc2Var.getCurrentPosition().l & 4) == 0) {
                                            }
                                            if ((yc2Var.getCurrentPosition().l & 8) == 0) {
                                            }
                                            i6 = backgroundDrawableBottom2;
                                            if (yc2Var.Ma) {
                                            }
                                            i7 = t77Var.b;
                                            if (i7 != 0) {
                                            }
                                            t77Var.b = backgroundDrawableTop;
                                            i8 = t77Var.d;
                                            if (i8 != 0) {
                                            }
                                            t77Var.d = i6;
                                            i9 = t77Var.a;
                                            if (i9 != 0) {
                                            }
                                            t77Var.a = backgroundDrawableLeft;
                                            i10 = t77Var.c;
                                            if (i10 != 0) {
                                            }
                                            t77Var.c = backgroundDrawableRight;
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
                            u77 u77Var2 = (u77) arrayList3.get(i20);
                            if (u77Var2 == null) {
                                v87Var = v87Var2;
                                i2 = i17;
                                arrayList = arrayList3;
                                i3 = i20;
                                f = f3;
                                i4 = childCount;
                                euVar = euVar3;
                            } else {
                                t77 t77Var2 = u77Var2.m;
                                float U1 = t77Var2.m.U1(true);
                                float f4 = t77Var2.a + U1 + t77Var2.e;
                                float f5 = t77Var2.b + t77Var2.f;
                                float f6 = t77Var2.g + t77Var2.c + U1;
                                float f7 = t77Var2.d + t77Var2.h;
                                if (!t77Var2.j) {
                                    f5 += t77Var2.m.getTranslationY();
                                    f7 += t77Var2.m.getTranslationY();
                                }
                                if (f5 < (-gl.M(20.0f))) {
                                    f5 = -gl.M(20.0f);
                                }
                                float f8 = f5;
                                if (f7 > gl.M(20.0f) + euVar3.getMeasuredHeight()) {
                                    f7 = gl.M(20.0f) + euVar3.getMeasuredHeight();
                                }
                                float f9 = f7;
                                boolean z3 = (t77Var2.m.getScaleX() == 1.0f && t77Var2.m.getScaleY() == 1.0f) ? false : true;
                                if (z3) {
                                    canvas.save();
                                    v87Var = v87Var2;
                                    i = childCount;
                                    i2 = i17;
                                    canvas.scale(t77Var2.m.getScaleX(), t77Var2.m.getScaleY(), pp1.z(f6, f4, f3, f4), pp1.z(f9, f8, f3, f8));
                                } else {
                                    v87Var = v87Var2;
                                    i = childCount;
                                    i2 = i17;
                                }
                                arrayList = arrayList3;
                                i3 = i20;
                                f = f3;
                                i4 = i;
                                euVar = euVar3;
                                t77Var2.m.K0(canvas, (int) f4, (int) f8, (int) f6, (int) f9, t77Var2.k, t77Var2.l, false, 0);
                                t77Var2.m = null;
                                t77Var2.o = u77Var2.c;
                                if (z3) {
                                    canvas.restore();
                                    for (int i21 = 0; i21 < i4; i21++) {
                                        View childAt5 = euVar.getChildAt(i21);
                                        if (childAt5 instanceof yc2) {
                                            yc2 yc2Var2 = (yc2) childAt5;
                                            if (yc2Var2.getCurrentMessagesGroup() == u77Var2) {
                                                int left = yc2Var2.getLeft();
                                                int top = yc2Var2.getTop();
                                                childAt5.setPivotX(((f6 - f4) / f) + (f4 - left));
                                                childAt5.setPivotY(((f9 - f8) / f) + (f8 - top));
                                            }
                                        }
                                    }
                                }
                            }
                            euVar3 = euVar;
                            childCount = i4;
                            f3 = f;
                            i17 = i2;
                            arrayList3 = arrayList;
                            i20 = i3 + 1;
                            v87Var2 = v87Var;
                        }
                    }
                    i17++;
                    childCount = childCount;
                    f3 = f3;
                    v87Var2 = v87Var2;
                    f2 = 0.0f;
                    z = false;
                    i14 = 1;
                }
                super.dispatchDraw(canvas);
                break;
            case 27:
                q88 q88Var = (q88) obj;
                Paint paint = q88Var.x;
                RectF rectF3 = q88Var.s;
                RectF rectF4 = q88Var.r;
                RectF rectF5 = q88Var.n;
                a86 a86Var = q88Var.b;
                if (!q88Var.f.isEmpty()) {
                    float e = q88Var.e.e(false, q88Var.d);
                    double d = e;
                    int j = Utilities.j((int) Math.floor(d), r9.size() - 1, 0);
                    int j2 = Utilities.j((int) Math.ceil(d), r9.size() - 1, 0);
                    View m = a86Var.m(j);
                    View m2 = a86Var.m(j2);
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
                    gl.W1(e - j, rectF5, rectF4, rectF3);
                    paint.setColor(q88Var.y);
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

    @Override // ub9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        yc ycVar;
        zc9 L;
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    p52 p52Var = (p52) obj;
                    if (motionEvent.getY() < p52Var.K0 && (ycVar = p52Var.e0) != null && ycVar.getVisibility() == 0 && (L = L(0)) != null && motionEvent.getY() >= gl.M(32.0f) + Math.max(0, L.a.getTop())) {
                    }
                }
                break;
            case 22:
                if (!((yv4) obj).L) {
                    break;
                }
                break;
            case 24:
                if (!((l98) obj).g0) {
                    break;
                }
                break;
            case 25:
                if (motionEvent.getActionMasked() != 0 || motionEvent.getY() >= ((ag6) obj).b0) {
                    break;
                }
                break;
            case 28:
                a99 a99Var = (a99) obj;
                byte b2 = 1;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && a99Var.getPullingLeftProgress() > 0.95f) {
                        a99Var.o();
                    } else if (a99Var.C0 != 0.0f) {
                        ValueAnimator valueAnimator = a99Var.z0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(a99Var.C0, 0.0f);
                        a99Var.z0 = ofFloat;
                        ofFloat.addUpdateListener(new x79(a99Var, b2));
                        a99Var.z0.setDuration(150L);
                        a99Var.z0.start();
                    }
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0162  */
    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yc2 yc2Var;
        ImageReceiver avatarImage;
        boolean z;
        int y;
        int b;
        byte b2 = this.f3;
        Object obj = this.g3;
        switch (b2) {
            case 5:
                kg1 kg1Var = (kg1) obj;
                if (view instanceof gd2) {
                    canvas.save();
                    canvas.translate(view.getX(), view.getY());
                    ((gd2) view).a(canvas);
                    canvas.restore();
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if ((view instanceof yc2) && (avatarImage = (yc2Var = (yc2) view).getAvatarImage()) != null) {
                    if (!yc2Var.getMessageObject().Z) {
                        kg1Var.w.getClass();
                        if (RecyclerView.S(yc2Var) != -1) {
                            z = true;
                            if (!yc2Var.getMessageObject().Z) {
                                avatarImage.v0(false, false);
                                break;
                            } else {
                                int y2 = (int) view.getY();
                                if (yc2Var.n() && (b = kg1Var.w.U(view).b()) >= 0) {
                                    if (kg1Var.w.L(b + 1) != null) {
                                        avatarImage.v0(false, false);
                                        break;
                                    }
                                }
                                float checkBoxTranslation = yc2Var.getCheckBoxTranslation() + yc2Var.getSlidingOffsetX();
                                int layoutHeight = yc2Var.getLayoutHeight() + ((int) view.getY());
                                int measuredHeight = kg1Var.w.getMeasuredHeight() - kg1Var.w.getPaddingBottom();
                                if (layoutHeight > measuredHeight) {
                                    layoutHeight = measuredHeight;
                                }
                                if (yc2Var.j() && (r13 = kg1Var.w.U(view).b()) >= 0) {
                                    int i = 0;
                                    while (i < 20) {
                                        i++;
                                        int b3 = b3 - 1;
                                        zc9 L = kg1Var.w.L(b3);
                                        if (L != null) {
                                            View view2 = L.a;
                                            int top = view2.getTop();
                                            if (view2 instanceof yc2) {
                                                yc2Var = (yc2) view2;
                                                if (yc2Var.j()) {
                                                    y2 = top;
                                                }
                                            }
                                            y2 = top;
                                        }
                                    }
                                }
                                if (layoutHeight - gl.M(48.0f) < y2) {
                                    layoutHeight = gl.M(48.0f) + y2;
                                }
                                if (!yc2Var.n() && layoutHeight > (y = (int) (yc2Var.getY() + yc2Var.getMeasuredHeight()))) {
                                    layoutHeight = y;
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                    canvas.translate(checkBoxTranslation, 0.0f);
                                }
                                if (yc2Var.getCurrentMessagesGroup() != null && yc2Var.getCurrentMessagesGroup().m.j) {
                                    layoutHeight = (int) (layoutHeight - yc2Var.getTranslationY());
                                }
                                if (z) {
                                    avatarImage.M0 = layoutHeight - gl.M(44.0f);
                                }
                                if (yc2Var.a()) {
                                    avatarImage.setAlpha(yc2Var.getAlpha());
                                    canvas.scale(yc2Var.getScaleX(), yc2Var.getScaleY(), yc2Var.getPivotX() + yc2Var.getX(), yc2Var.getY() + (yc2Var.getHeight() >> 1));
                                } else {
                                    avatarImage.setAlpha(1.0f);
                                }
                                if (z) {
                                    avatarImage.v0(true, false);
                                }
                                avatarImage.h(canvas, null);
                                canvas.restore();
                                break;
                            }
                        }
                    }
                    z = false;
                    if (!yc2Var.getMessageObject().Z) {
                    }
                }
                break;
            case 19:
                if (getAdapter() != ((zi4) obj).V || U(view).f != 1) {
                    break;
                }
                break;
            case 26:
                if (!(view instanceof yc2)) {
                    break;
                } else {
                    yc2 yc2Var2 = (yc2) view;
                    boolean drawChild2 = super.drawChild(canvas, view, j);
                    yc2Var2.S0(canvas);
                    canvas.save();
                    canvas.translate(yc2Var2.getX(), yc2Var2.getY());
                    canvas.save();
                    canvas.scale(yc2Var2.getScaleX(), yc2Var2.getScaleY(), yc2Var2.getPivotX(), yc2Var2.getPivotY());
                    yc2Var2.c1(canvas, true);
                    yc2Var2.V2(true);
                    yc2Var2.g1(canvas);
                    if (yc2Var2.getCurrentMessagesGroup() == null || ((yc2Var2.getCurrentPosition() != null && (((yc2Var2.getCurrentPosition().l & yc2Var2.E()) != 0 && (yc2Var2.getCurrentPosition().l & 1) != 0) || (yc2Var2.getCurrentMessagesGroup() != null && yc2Var2.getCurrentMessagesGroup().i))) || yc2Var2.getTransitionParams().x0)) {
                        yc2Var2.Q0(yc2Var2.getAlpha(), canvas, false);
                        yc2Var2.q1(canvas, yc2Var2.getAlpha(), null);
                        yc2Var2.V0(canvas, yc2Var2.getAlpha());
                    }
                    if (yc2Var2.getCurrentMessagesGroup() != null || yc2Var2.getTransitionParams().x0) {
                        yc2Var2.h1(canvas, yc2Var2.getAlpha());
                    }
                    if ((yc2Var2.getCurrentPosition() != null && yc2Var2.getCurrentPosition().h) || yc2Var2.getTransitionParams().x0) {
                        yc2Var2.A1(yc2Var2.getAlpha(), canvas, true);
                    }
                    yc2Var2.j1(canvas);
                    canvas.restore();
                    yc2Var2.getTransitionParams().d();
                    canvas.restore();
                    break;
                }
                break;
            case 28:
                o99 o99Var = ((a99) obj).m0;
                if (o99Var == null || !(view instanceof y89) || !((y89) view).e.equals(o99Var)) {
                    break;
                }
                break;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 13:
                super.invalidate();
                View view = ((eh2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 24:
                super.invalidate();
                ((l98) obj).invalidate();
                break;
            case 27:
                super.invalidate();
                z78 z78Var = ((q88) obj).G;
                if (z78Var != null) {
                    z78Var.run();
                    break;
                }
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void n0(int i) {
        switch (this.f3) {
            case 26:
                if (i == 0) {
                    ((v87) this.g3).e.U();
                    break;
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 10:
                c72 c72Var = (c72) obj;
                c72Var.invalidate();
                c72Var.d.q1(c72Var, i);
                b72 b72Var = c72Var.M;
                boolean z = true;
                int i2 = 0;
                boolean z2 = b72Var.y == null;
                if (z2) {
                    b72Var.y = b72Var.d();
                } else {
                    boolean[] d = b72Var.d();
                    if (d.length == b72Var.y.length) {
                        while (true) {
                            if (i2 >= d.length) {
                                z = z2;
                            } else if (d[i2] == b72Var.y[i2]) {
                                i2++;
                            }
                        }
                    }
                    z2 = z;
                }
                if (z2) {
                    b72Var.invalidate();
                    break;
                }
                break;
            case 11:
                break;
            case 26:
                ((v87) obj).e.F();
                break;
        }
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.f3) {
            case 6:
                super.onAttachedToWindow();
                jg7 jg7Var = ((ov1) this.g3).b4;
                if (jg7Var != null) {
                    or7.f(jg7Var.r).b(jg7Var, or7.A5);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.f3) {
            case 6:
                super.onDetachedFromWindow();
                jg7 jg7Var = ((ov1) this.g3).b4;
                if (jg7Var != null) {
                    gl.r(jg7Var.F);
                    or7.f(jg7Var.r).n(jg7Var, or7.A5);
                    break;
                }
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((h32) obj).d.f3.b[0] - gl.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((c72) obj).V == null) {
                    break;
                }
                break;
            case 12:
                if (!((te2) obj).I) {
                    break;
                }
                break;
            case 15:
                rx3 rx3Var = (rx3) obj;
                boolean h = vx2.e().h(motionEvent, rx3Var.b, rx3Var.f, this.o2);
                if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                    break;
                }
                break;
            case 16:
                if (getParent() != null && getParent().getParent() != null) {
                    getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1) || canScrollHorizontally(1));
                    ((w34) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                break;
            case 22:
                if (!((yv4) obj).L) {
                    break;
                }
                break;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        z77 z77Var;
        byte b = this.f3;
        int i6 = 0;
        Object[] objArr = 0;
        Object obj = this.g3;
        switch (b) {
            case 2:
                ((zy0) obj).y0();
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 5:
                kg1 kg1Var = (kg1) obj;
                if (kg1Var.w != null && kg1Var.y != null && (i5 = kg1Var.O0) >= 0) {
                    if (kg1Var.N0 != 0) {
                        while (true) {
                            hg1 hg1Var = kg1Var.F;
                            if (i6 < hg1Var.d) {
                                if (i6 < hg1Var.f || i6 >= hg1Var.h) {
                                    z77Var = null;
                                } else {
                                    ArrayList arrayList = hg1Var.n.q0;
                                    z77Var = (z77) arrayList.get((arrayList.size() - (i6 - hg1Var.f)) - 1);
                                }
                                if (z77Var == null || z77Var.T != kg1Var.N0) {
                                    i6++;
                                } else {
                                    i5 = i6;
                                }
                            }
                        }
                    }
                    kg1Var.y.h1(i5, kg1Var.P0, true);
                    kg1Var.O0 = -1;
                    kg1Var.N0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.r0().r();
                break;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                p52 p52Var = (p52) obj;
                p52Var.z0();
                p52Var.w0();
                break;
            case 26:
                v87 v87Var = (v87) obj;
                int i7 = v87Var.a;
                if (v87Var.L) {
                    if (i7 != 0) {
                        z0(0);
                    }
                    v87Var.L = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                v87Var.j();
                eu euVar = v87Var.f;
                if (v87Var.V) {
                    if (euVar.computeVerticalScrollRange() > euVar.computeVerticalScrollExtent()) {
                        v87Var.postDelayed(new m87(v87Var, objArr == true ? 1 : 0), 0L);
                    }
                    v87Var.V = false;
                }
                if (v87Var.O && i7 == 0) {
                    int i8 = v87Var.M;
                    int i9 = v87Var.N;
                    v87Var.O = false;
                    post(new zs((Object) this, i8, i9, (byte) 12));
                    break;
                }
                break;
            case 29:
                super.onLayout(z, i, i2, i3, i4);
                ((v0a) obj).a();
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.f3) {
            case 24:
                int size = View.MeasureSpec.getSize(i);
                View.MeasureSpec.getSize(i2);
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, View.MeasureSpec.getMode(i2)));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((h32) obj).d.f3.b[0] - gl.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((c72) obj).V == null) {
                    break;
                }
                break;
            case 12:
                if (!((te2) obj).I) {
                    break;
                }
                break;
            case 21:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    gl.e3(new zw3((Object) this, (byte) 28), 250L);
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        switch (this.f3) {
            case 17:
                return false;
            default:
                return super.requestFocus(i, rect);
        }
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 0:
                if (!((lu) obj).r) {
                    super.requestLayout();
                    break;
                }
                break;
            case 20:
                if (!((bj4) obj).o1) {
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
        switch (this.f3) {
            case 18:
                super.setAlpha(f);
                ((fi4) this.g3).invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    private final void F1(int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eu(Object obj, Context context, atb atbVar, byte b) {
        super(context, atbVar);
        this.f3 = b;
        this.g3 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eu(byte b, Context context, Object obj) {
        super(context, null);
        this.f3 = b;
        this.g3 = obj;
    }
}
