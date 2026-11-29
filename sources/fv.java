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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fv extends u99 {
    public final /* synthetic */ byte f3;
    public final /* synthetic */ Object g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fv(t34 t34Var, Context context, r34 r34Var) {
        super(context, null);
        this.f3 = (byte) 16;
        this.g3 = t34Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(hm.L(4.0f));
        asb.l(this, 20, brb.i6, this.o2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        zs zsVar = new zs((byte) 6);
        zsVar.i1(0);
        setLayoutManager(zsVar);
        setAdapter(r34Var);
    }

    @Override // u99
    public final boolean G0(float f) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 8:
                o22 o22Var = ((c42) obj).b;
                return f >= ((float) ((hm.L(30.0f) + o22Var.Y3[0]) + (!o22Var.a2 ? hm.m : 0)));
            case 11:
                o22 o22Var2 = ((i82) obj).b;
                return f >= ((float) ((hm.L(30.0f) + o22Var2.Y3[0]) + (!o22Var2.a2 ? hm.m : 0)));
            default:
                return super.G0(f);
        }
    }

    @Override // u99
    public final boolean H0(View view) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 3:
                return view != ((z71) obj).X;
            case 18:
                kh4 kh4Var = (kh4) obj;
                return kh4Var.isEnabled() && kh4Var.K.b();
            default:
                return super.H0(view);
        }
    }

    @Override // u99
    public final boolean J0(View view, float f, float f2) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 2:
                return ((nz0) obj).F0(view, f, f2);
            case 18:
                if (((kh4) obj).n) {
                    int L = hm.L(6.0f);
                    RectF rectF = ((ih4) view).f;
                    float f3 = L;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        return false;
                    }
                }
                return true;
            default:
                return super.J0(view, f, f2);
        }
    }

    @Override // u99
    public final Integer Y0(int i) {
        int i2;
        byte b = this.f3;
        Object obj = this.g3;
        wqb wqbVar = this.o2;
        switch (b) {
            case 14:
                i2 = ((DataSettingsActivity) obj).resetDownloadRow;
                return i == i2 ? Integer.valueOf(brb.p1(0.1f, brb.v0(brb.p7, wqbVar))) : Integer.valueOf(brb.v0(brb.i6, wqbVar));
            case 17:
                ArrayList arrayList = ((rg4) obj).Q;
                ig4 ig4Var = (i < 0 || i >= arrayList.size()) ? null : (ig4) arrayList.get(i);
                return (ig4Var == null || !ig4Var.l) ? Integer.valueOf(brb.v0(brb.i6, wqbVar)) : Integer.valueOf(brb.p1(0.12f, brb.v0(brb.p7, wqbVar)));
            case 24:
                return 0;
            default:
                return super.Y0(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ea  */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v8, types: [boolean, int] */
    @Override // u99, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        mb6 mb6Var;
        n77 n77Var;
        int i;
        int i2;
        ArrayList arrayList;
        int i3;
        float f;
        int i4;
        fv fvVar;
        n67 currentMessagesGroup;
        int i5;
        int backgroundDrawableLeft;
        int backgroundDrawableRight;
        int backgroundDrawableTop;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        n67 currentMessagesGroup2;
        View view;
        byte b = this.f3;
        float f2 = 0.0f;
        float f3 = 2.0f;
        boolean z = false;
        Object obj = this.g3;
        switch (b) {
            case 1:
                ry1 ry1Var = (ry1) obj;
                fv fvVar2 = ry1Var.c;
                if (fvVar2.getLayoutManager() != null && fvVar2.getAdapter() != null && fvVar2.getAdapter().b() != 0) {
                    float L = ry1Var.h - hm.L(8.0f);
                    ry1Var.e = L - hm.L(16.0f);
                    jm0 jm0Var = ry1Var.r;
                    if (jm0Var != null) {
                        jm0Var.draw(canvas);
                    }
                    RectF rectF = hm.P;
                    rectF.set((getMeasuredWidth() / 2.0f) - hm.L(12.0f), L - hm.L(4.0f), (getMeasuredWidth() / 2.0f) + hm.L(12.0f), L);
                    canvas.drawRoundRect(rectF, hm.L(4.0f), hm.L(4.0f), ry1Var.d);
                    super.dispatchDraw(canvas);
                    break;
                } else {
                    super.dispatchDraw(canvas);
                    break;
                }
                break;
            case 4:
                super.dispatchDraw(canvas);
                ((m91) obj).G = false;
                break;
            case 19:
                if (getAdapter() == ((fi4) obj).V) {
                    for (int i11 = 0; i11 < getChildCount(); i11++) {
                        if (U(getChildAt(i11)).f == 1) {
                            canvas.save();
                            canvas.translate(getChildAt(i11).getX(), (getChildAt(i11).getY() - getChildAt(i11).getMeasuredHeight()) + hm.L(2.0f));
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
                xd5 xd5Var = (xd5) obj;
                if (xd5Var.A0 != null && xd5Var.B0 >= 1.0f) {
                    canvas.save();
                    int measuredHeight = xd5Var.A0.getMeasuredHeight();
                    aVar = ((e) xd5Var).actionBar;
                    canvas.translate(0.0f, -(measuredHeight - aVar.getMeasuredHeight()));
                    xd5Var.A0.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            case 24:
                k78 k78Var = (k78) obj;
                int i12 = -1;
                if (!k78Var.g0) {
                    int i13 = 0;
                    while (true) {
                        if (i13 < getChildCount()) {
                            View childAt = getChildAt(i13);
                            if (!(childAt instanceof hb6) || (mb6Var = ((hb6) childAt).L) == null) {
                                i13++;
                            } else {
                                i12 = mb6Var.a;
                            }
                        }
                    }
                }
                if (i12 > k78Var.G) {
                    k78Var.G = i12;
                    jo2 jo2Var = k78Var.j0.N1;
                    if (jo2Var != null) {
                        jo2Var.setCount(k78Var.getUnreadMessagesCount());
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 25:
                te6 te6Var = (te6) obj;
                RectF rectF2 = te6Var.a0;
                if (te6Var.Z != null) {
                    int L2 = hm.L(12.0f);
                    te6Var.Z.setBounds(-L2, te6Var.b0 - L2, getWidth() + L2, getHeight() + L2);
                    te6Var.Z.draw(canvas);
                    byte b2 = te6Var.N0;
                    if (b2 == 0 || b2 == 1) {
                        int L3 = hm.L(36.0f);
                        rectF2.set((getWidth() - L3) / 2.0f, hm.L(10.0f) + te6Var.b0, (getWidth() + L3) / 2.0f, hm.L(4.0f) + r7);
                        brb.s0.setColor(te6Var.getThemedColor(brb.zj));
                        canvas.drawRoundRect(rectF2, hm.L(2.0f), hm.L(2.0f), brb.s0);
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 26:
                int i14 = 1;
                n77 n77Var2 = (n77) obj;
                y91 y91Var = n77Var2.b;
                for (int i15 = 0; i15 < getChildCount(); i15++) {
                    View childAt2 = getChildAt(i15);
                    if (childAt2 instanceof bd2) {
                        ((bd2) childAt2).B3(y91Var.getMeasuredWidth(), y91Var.getBackgroundSizeY());
                    }
                }
                int childCount = getChildCount();
                n67 n67Var = null;
                for (int i16 = 0; i16 < childCount; i16++) {
                    View childAt3 = getChildAt(i16);
                    if ((childAt3 instanceof bd2) && ((currentMessagesGroup2 = ((bd2) childAt3).getCurrentMessagesGroup()) == null || currentMessagesGroup2 != n67Var)) {
                        n67Var = currentMessagesGroup2;
                    }
                }
                int i17 = 0;
                while (i17 < 3) {
                    t77 t77Var = n77Var2.d0;
                    ArrayList arrayList2 = t77Var.F;
                    fv fvVar3 = n77Var2.f;
                    t77Var.F.clear();
                    int i18 = 2;
                    if (i17 != 2 || fvVar3.W1) {
                        int i19 = z ? 1 : 0;
                        ?? r15 = z;
                        while (i19 < childCount) {
                            View childAt4 = fvVar3.getChildAt(i19);
                            if (childAt4 instanceof bd2) {
                                bd2 bd2Var = (bd2) childAt4;
                                if (childAt4.getY() <= fvVar3.getHeight() && childAt4.getY() + childAt4.getHeight() >= f2 && (currentMessagesGroup = bd2Var.getCurrentMessagesGroup()) != null) {
                                    m67 m67Var = currentMessagesGroup.m;
                                    if (i17 == 0) {
                                        i5 = i14;
                                        if (currentMessagesGroup.d.size() == i5) {
                                        }
                                    } else {
                                        i5 = i14;
                                    }
                                    if ((i17 != i5 || m67Var.i) && ((i17 != 0 || !bd2Var.getMessageObject().Z) && (i17 != 1 || bd2Var.getMessageObject().Z))) {
                                        boolean z2 = bd2Var.Ma;
                                        if (i17 == i18) {
                                            if (!z2) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                                m67Var.a = r15;
                                                m67Var.b = r15;
                                                m67Var.c = r15;
                                                m67Var.d = r15;
                                                m67Var.l = r15;
                                                m67Var.k = r15;
                                                m67Var.m = bd2Var;
                                                arrayList2.add(currentMessagesGroup);
                                            }
                                            m67Var.k = bd2Var.L2();
                                            m67Var.l = bd2Var.K2();
                                            backgroundDrawableLeft = bd2Var.getBackgroundDrawableLeft() + bd2Var.getLeft();
                                            backgroundDrawableRight = bd2Var.getBackgroundDrawableRight() + bd2Var.getLeft();
                                            backgroundDrawableTop = bd2Var.getBackgroundDrawableTop() + bd2Var.getPaddingTop() + bd2Var.getTop();
                                            int backgroundDrawableBottom = bd2Var.getBackgroundDrawableBottom() + bd2Var.getPaddingTop() + bd2Var.getTop();
                                            if ((bd2Var.getCurrentPosition().l & 4) == 0) {
                                                backgroundDrawableTop -= hm.L(10.0f);
                                            }
                                            if ((bd2Var.getCurrentPosition().l & 8) == 0) {
                                                backgroundDrawableBottom = hm.L(10.0f) + backgroundDrawableBottom;
                                            }
                                            i6 = backgroundDrawableBottom;
                                            if (bd2Var.Ma) {
                                                m67Var.m = bd2Var;
                                            }
                                            i7 = m67Var.b;
                                            if (i7 != 0 || backgroundDrawableTop < i7) {
                                                m67Var.b = backgroundDrawableTop;
                                            }
                                            i8 = m67Var.d;
                                            if (i8 != 0 || i6 > i8) {
                                                m67Var.d = i6;
                                            }
                                            i9 = m67Var.a;
                                            if (i9 != 0 || backgroundDrawableLeft < i9) {
                                                m67Var.a = backgroundDrawableLeft;
                                            }
                                            i10 = m67Var.c;
                                            if (i10 != 0 || backgroundDrawableRight > i10) {
                                                m67Var.c = backgroundDrawableRight;
                                            }
                                        } else {
                                            if (z2) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                            }
                                            m67Var.k = bd2Var.L2();
                                            m67Var.l = bd2Var.K2();
                                            backgroundDrawableLeft = bd2Var.getBackgroundDrawableLeft() + bd2Var.getLeft();
                                            backgroundDrawableRight = bd2Var.getBackgroundDrawableRight() + bd2Var.getLeft();
                                            backgroundDrawableTop = bd2Var.getBackgroundDrawableTop() + bd2Var.getPaddingTop() + bd2Var.getTop();
                                            int backgroundDrawableBottom2 = bd2Var.getBackgroundDrawableBottom() + bd2Var.getPaddingTop() + bd2Var.getTop();
                                            if ((bd2Var.getCurrentPosition().l & 4) == 0) {
                                            }
                                            if ((bd2Var.getCurrentPosition().l & 8) == 0) {
                                            }
                                            i6 = backgroundDrawableBottom2;
                                            if (bd2Var.Ma) {
                                            }
                                            i7 = m67Var.b;
                                            if (i7 != 0) {
                                            }
                                            m67Var.b = backgroundDrawableTop;
                                            i8 = m67Var.d;
                                            if (i8 != 0) {
                                            }
                                            m67Var.d = i6;
                                            i9 = m67Var.a;
                                            if (i9 != 0) {
                                            }
                                            m67Var.a = backgroundDrawableLeft;
                                            i10 = m67Var.c;
                                            if (i10 != 0) {
                                            }
                                            m67Var.c = backgroundDrawableRight;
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
                            n67 n67Var2 = (n67) arrayList3.get(i20);
                            if (n67Var2 == null) {
                                n77Var = n77Var2;
                                i2 = i17;
                                arrayList = arrayList3;
                                i3 = i20;
                                f = f3;
                                i4 = childCount;
                                fvVar = fvVar3;
                            } else {
                                m67 m67Var2 = n67Var2.m;
                                float U1 = m67Var2.m.U1(true);
                                float f4 = m67Var2.a + U1 + m67Var2.e;
                                float f5 = m67Var2.b + m67Var2.f;
                                float f6 = m67Var2.g + m67Var2.c + U1;
                                float f7 = m67Var2.d + m67Var2.h;
                                if (!m67Var2.j) {
                                    f5 += m67Var2.m.getTranslationY();
                                    f7 += m67Var2.m.getTranslationY();
                                }
                                if (f5 < (-hm.L(20.0f))) {
                                    f5 = -hm.L(20.0f);
                                }
                                float f8 = f5;
                                if (f7 > hm.L(20.0f) + fvVar3.getMeasuredHeight()) {
                                    f7 = hm.L(20.0f) + fvVar3.getMeasuredHeight();
                                }
                                float f9 = f7;
                                boolean z3 = (m67Var2.m.getScaleX() == 1.0f && m67Var2.m.getScaleY() == 1.0f) ? false : true;
                                if (z3) {
                                    canvas.save();
                                    n77Var = n77Var2;
                                    i = childCount;
                                    i2 = i17;
                                    canvas.scale(m67Var2.m.getScaleX(), m67Var2.m.getScaleY(), bq1.z(f6, f4, f3, f4), bq1.z(f9, f8, f3, f8));
                                } else {
                                    n77Var = n77Var2;
                                    i = childCount;
                                    i2 = i17;
                                }
                                arrayList = arrayList3;
                                i3 = i20;
                                f = f3;
                                i4 = i;
                                fvVar = fvVar3;
                                m67Var2.m.K0(canvas, (int) f4, (int) f8, (int) f6, (int) f9, m67Var2.k, m67Var2.l, false, 0);
                                m67Var2.m = null;
                                m67Var2.o = n67Var2.c;
                                if (z3) {
                                    canvas.restore();
                                    for (int i21 = 0; i21 < i4; i21++) {
                                        View childAt5 = fvVar.getChildAt(i21);
                                        if (childAt5 instanceof bd2) {
                                            bd2 bd2Var2 = (bd2) childAt5;
                                            if (bd2Var2.getCurrentMessagesGroup() == n67Var2) {
                                                int left = bd2Var2.getLeft();
                                                int top = bd2Var2.getTop();
                                                childAt5.setPivotX(((f6 - f4) / f) + (f4 - left));
                                                childAt5.setPivotY(((f9 - f8) / f) + (f8 - top));
                                            }
                                        }
                                    }
                                }
                            }
                            fvVar3 = fvVar;
                            childCount = i4;
                            f3 = f;
                            i17 = i2;
                            arrayList3 = arrayList;
                            i20 = i3 + 1;
                            n77Var2 = n77Var;
                        }
                    }
                    i17++;
                    childCount = childCount;
                    f3 = f3;
                    n77Var2 = n77Var2;
                    f2 = 0.0f;
                    z = false;
                    i14 = 1;
                }
                super.dispatchDraw(canvas);
                break;
            case 27:
                o68 o68Var = (o68) obj;
                Paint paint = o68Var.x;
                RectF rectF3 = o68Var.s;
                RectF rectF4 = o68Var.r;
                RectF rectF5 = o68Var.n;
                v66 v66Var = o68Var.b;
                if (!o68Var.f.isEmpty()) {
                    float e = o68Var.e.e(false, o68Var.d);
                    double d = e;
                    int j = Utilities.j((int) Math.floor(d), r9.size() - 1, 0);
                    int j2 = Utilities.j((int) Math.ceil(d), r9.size() - 1, 0);
                    View m = v66Var.m(j);
                    View m2 = v66Var.m(j2);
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
                    hm.X1(rectF5, rectF4, e - j, rectF3);
                    paint.setColor(o68Var.y);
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

    @Override // u99, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        zd zdVar;
        xa9 L;
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    t52 t52Var = (t52) obj;
                    if (motionEvent.getY() < t52Var.t0 && (zdVar = t52Var.K) != null && zdVar.getVisibility() == 0 && (L = L(0)) != null && motionEvent.getY() >= hm.L(32.0f) + Math.max(0, L.a.getTop())) {
                    }
                }
                break;
            case 22:
                if (!((cv4) obj).L) {
                    break;
                }
                break;
            case 24:
                if (!((k78) obj).g0) {
                    break;
                }
                break;
            case 25:
                if (motionEvent.getActionMasked() != 0 || motionEvent.getY() >= ((te6) obj).b0) {
                    break;
                }
                break;
            case 28:
                x69 x69Var = (x69) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && x69Var.getPullingLeftProgress() > 0.95f) {
                        x69Var.o();
                    } else if (x69Var.C0 != 0.0f) {
                        ValueAnimator valueAnimator = x69Var.z0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(x69Var.C0, 0.0f);
                        x69Var.z0 = ofFloat;
                        ofFloat.addUpdateListener(new fx7(x69Var, (byte) 29));
                        x69Var.z0.setDuration(150L);
                        x69Var.z0.start();
                    }
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0162  */
    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        bd2 bd2Var;
        ImageReceiver avatarImage;
        boolean z;
        int y;
        int b;
        byte b2 = this.f3;
        Object obj = this.g3;
        switch (b2) {
            case 5:
                wg1 wg1Var = (wg1) obj;
                if (view instanceof jd2) {
                    canvas.save();
                    canvas.translate(view.getX(), view.getY());
                    ((jd2) view).a(canvas);
                    canvas.restore();
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if ((view instanceof bd2) && (avatarImage = (bd2Var = (bd2) view).getAvatarImage()) != null) {
                    if (!bd2Var.getMessageObject().Z) {
                        wg1Var.w.getClass();
                        if (RecyclerView.S(bd2Var) != -1) {
                            z = true;
                            if (!bd2Var.getMessageObject().Z) {
                                avatarImage.v0(false, false);
                                break;
                            } else {
                                int y2 = (int) view.getY();
                                if (bd2Var.n() && (b = wg1Var.w.U(view).b()) >= 0) {
                                    if (wg1Var.w.L(b + 1) != null) {
                                        avatarImage.v0(false, false);
                                        break;
                                    }
                                }
                                float checkBoxTranslation = bd2Var.getCheckBoxTranslation() + bd2Var.getSlidingOffsetX();
                                int layoutHeight = bd2Var.getLayoutHeight() + ((int) view.getY());
                                int measuredHeight = wg1Var.w.getMeasuredHeight() - wg1Var.w.getPaddingBottom();
                                if (layoutHeight > measuredHeight) {
                                    layoutHeight = measuredHeight;
                                }
                                if (bd2Var.j() && (r13 = wg1Var.w.U(view).b()) >= 0) {
                                    int i = 0;
                                    while (i < 20) {
                                        i++;
                                        int b3 = b3 - 1;
                                        xa9 L = wg1Var.w.L(b3);
                                        if (L != null) {
                                            View view2 = L.a;
                                            int top = view2.getTop();
                                            if (view2 instanceof bd2) {
                                                bd2Var = (bd2) view2;
                                                if (bd2Var.j()) {
                                                    y2 = top;
                                                }
                                            }
                                            y2 = top;
                                        }
                                    }
                                }
                                if (layoutHeight - hm.L(48.0f) < y2) {
                                    layoutHeight = hm.L(48.0f) + y2;
                                }
                                if (!bd2Var.n() && layoutHeight > (y = (int) (bd2Var.getY() + bd2Var.getMeasuredHeight()))) {
                                    layoutHeight = y;
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                    canvas.translate(checkBoxTranslation, 0.0f);
                                }
                                if (bd2Var.getCurrentMessagesGroup() != null && bd2Var.getCurrentMessagesGroup().m.j) {
                                    layoutHeight = (int) (layoutHeight - bd2Var.getTranslationY());
                                }
                                if (z) {
                                    avatarImage.M0 = layoutHeight - hm.L(44.0f);
                                }
                                if (bd2Var.a()) {
                                    avatarImage.setAlpha(bd2Var.getAlpha());
                                    canvas.scale(bd2Var.getScaleX(), bd2Var.getScaleY(), bd2Var.getPivotX() + bd2Var.getX(), bd2Var.getY() + (bd2Var.getHeight() >> 1));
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
                    if (!bd2Var.getMessageObject().Z) {
                    }
                }
                break;
            case 19:
                if (getAdapter() != ((fi4) obj).V || U(view).f != 1) {
                    break;
                }
                break;
            case 26:
                if (!(view instanceof bd2)) {
                    break;
                } else {
                    bd2 bd2Var2 = (bd2) view;
                    boolean drawChild2 = super.drawChild(canvas, view, j);
                    bd2Var2.S0(canvas);
                    canvas.save();
                    canvas.translate(bd2Var2.getX(), bd2Var2.getY());
                    canvas.save();
                    canvas.scale(bd2Var2.getScaleX(), bd2Var2.getScaleY(), bd2Var2.getPivotX(), bd2Var2.getPivotY());
                    bd2Var2.c1(canvas, true);
                    bd2Var2.V2(true);
                    bd2Var2.g1(canvas);
                    if (bd2Var2.getCurrentMessagesGroup() == null || ((bd2Var2.getCurrentPosition() != null && (((bd2Var2.getCurrentPosition().l & bd2Var2.F()) != 0 && (bd2Var2.getCurrentPosition().l & 1) != 0) || (bd2Var2.getCurrentMessagesGroup() != null && bd2Var2.getCurrentMessagesGroup().i))) || bd2Var2.getTransitionParams().x0)) {
                        bd2Var2.Q0(bd2Var2.getAlpha(), canvas, false);
                        bd2Var2.q1(canvas, bd2Var2.getAlpha(), null);
                        bd2Var2.V0(canvas, bd2Var2.getAlpha());
                    }
                    if (bd2Var2.getCurrentMessagesGroup() != null || bd2Var2.getTransitionParams().x0) {
                        bd2Var2.h1(canvas, bd2Var2.getAlpha());
                    }
                    if ((bd2Var2.getCurrentPosition() != null && bd2Var2.getCurrentPosition().h) || bd2Var2.getTransitionParams().x0) {
                        bd2Var2.A1(bd2Var2.getAlpha(), canvas, true);
                    }
                    bd2Var2.j1(canvas);
                    canvas.restore();
                    bd2Var2.getTransitionParams().d();
                    canvas.restore();
                    break;
                }
                break;
            case 28:
                l79 l79Var = ((x69) obj).m0;
                if (l79Var == null || !(view instanceof v69) || !((v69) view).e.equals(l79Var)) {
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
                View view = ((hh2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 24:
                super.invalidate();
                ((k78) obj).invalidate();
                break;
            case 27:
                super.invalidate();
                x58 x58Var = ((o68) obj).G;
                if (x58Var != null) {
                    x58Var.run();
                    break;
                }
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void m0(int i) {
        switch (this.f3) {
            case 26:
                if (i == 0) {
                    ((n77) this.g3).e.U();
                    break;
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void n0(int i) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 10:
                f72 f72Var = (f72) obj;
                f72Var.invalidate();
                f72Var.b.I1(f72Var, i);
                e72 e72Var = f72Var.w;
                boolean z = true;
                int i2 = 0;
                boolean z2 = e72Var.y == null;
                if (z2) {
                    e72Var.y = e72Var.d();
                } else {
                    boolean[] d = e72Var.d();
                    if (d.length == e72Var.y.length) {
                        while (true) {
                            if (i2 >= d.length) {
                                z = z2;
                            } else if (d[i2] == e72Var.y[i2]) {
                                i2++;
                            }
                        }
                    }
                    z2 = z;
                }
                if (z2) {
                    e72Var.invalidate();
                    break;
                }
                break;
            case 11:
                break;
            case 26:
                ((n77) obj).e.F();
                break;
        }
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.f3) {
            case 6:
                super.onAttachedToWindow();
                cf7 cf7Var = ((zv1) this.g3).b4;
                if (cf7Var != null) {
                    op7.f(cf7Var.r).b(cf7Var, op7.A5);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.f3) {
            case 6:
                super.onDetachedFromWindow();
                cf7 cf7Var = ((zv1) this.g3).b4;
                if (cf7Var != null) {
                    hm.r(cf7Var.F);
                    op7.f(cf7Var.r).n(cf7Var, op7.A5);
                    break;
                }
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((n32) obj).b.Y3[0] - hm.L(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((f72) obj).K == null) {
                    break;
                }
                break;
            case 12:
                if (!((we2) obj).I) {
                    break;
                }
                break;
            case 15:
                ox3 ox3Var = (ox3) obj;
                boolean h = xx2.e().h(motionEvent, ox3Var.b, ox3Var.f, this.o2);
                if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                    break;
                }
                break;
            case 16:
                if (getParent() != null && getParent().getParent() != null) {
                    getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1) || canScrollHorizontally(1));
                    ((t34) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                break;
            case 22:
                if (!((cv4) obj).L) {
                    break;
                }
                break;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        s67 s67Var;
        byte b = this.f3;
        int i6 = 0;
        Object[] objArr = 0;
        Object obj = this.g3;
        switch (b) {
            case 2:
                ((nz0) obj).E0();
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 5:
                wg1 wg1Var = (wg1) obj;
                if (wg1Var.w != null && wg1Var.y != null && (i5 = wg1Var.O0) >= 0) {
                    if (wg1Var.N0 != 0) {
                        while (true) {
                            tg1 tg1Var = wg1Var.F;
                            if (i6 < tg1Var.d) {
                                if (i6 < tg1Var.f || i6 >= tg1Var.h) {
                                    s67Var = null;
                                } else {
                                    ArrayList arrayList = tg1Var.n.q0;
                                    s67Var = (s67) arrayList.get((arrayList.size() - (i6 - tg1Var.f)) - 1);
                                }
                                if (s67Var == null || s67Var.T != wg1Var.N0) {
                                    i6++;
                                } else {
                                    i5 = i6;
                                }
                            }
                        }
                    }
                    wg1Var.y.h1(i5, wg1Var.P0, true);
                    wg1Var.O0 = -1;
                    wg1Var.N0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.r0().r();
                break;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                t52 t52Var = (t52) obj;
                t52Var.j0();
                t52Var.h0();
                break;
            case 26:
                n77 n77Var = (n77) obj;
                int i7 = n77Var.a;
                if (n77Var.L) {
                    if (i7 != 0) {
                        x0(0);
                    }
                    n77Var.L = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                n77Var.j();
                fv fvVar = n77Var.f;
                if (n77Var.V) {
                    if (fvVar.computeVerticalScrollRange() > fvVar.computeVerticalScrollExtent()) {
                        n77Var.postDelayed(new e77(n77Var, objArr == true ? 1 : 0), 0L);
                    }
                    n77Var.V = false;
                }
                if (n77Var.O && i7 == 0) {
                    int i8 = n77Var.M;
                    int i9 = n77Var.N;
                    n77Var.O = false;
                    post(new bu((Object) this, i8, i9, (byte) 12));
                    break;
                }
                break;
            case 29:
                super.onLayout(z, i, i2, i3, i4);
                ((sy9) obj).a();
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.View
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

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((n32) obj).b.Y3[0] - hm.L(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((f72) obj).K == null) {
                    break;
                }
                break;
            case 12:
                if (!((we2) obj).I) {
                    break;
                }
                break;
            case 21:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    hm.d3(new zw3((Object) this, (byte) 28), 250L);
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

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 0:
                if (!((mv) obj).r) {
                    super.requestLayout();
                    break;
                }
                break;
            case 20:
                if (!((gi4) obj).s1) {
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
                ((kh4) this.g3).invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // u99
    public final boolean w1(View view) {
        switch (this.f3) {
            case 21:
                return !(view instanceof ji4) || ((ji4) view).getDraggingProgress() <= 0.0f;
            default:
                return super.w1(view);
        }
    }

    private final void B1(int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fv(Object obj, Context context, wqb wqbVar, byte b) {
        super(context, wqbVar);
        this.f3 = b;
        this.g3 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fv(byte b, Context context, Object obj) {
        super(context, null);
        this.f3 = b;
        this.g3 = obj;
    }
}
