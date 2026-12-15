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
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class cv extends dg9 {
    public final /* synthetic */ byte g3;
    public final /* synthetic */ Object h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cv(o54 o54Var, Context context, m54 m54Var) {
        super(context, null);
        this.g3 = (byte) 17;
        this.h3 = o54Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(bm.M(4.0f));
        ezb.l(this, 20, cyb.c6, this.o2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        ys ysVar = new ys((byte) 6);
        ysVar.i1(0);
        setLayoutManager(ysVar);
        setAdapter(m54Var);
    }

    @Override // dg9
    public final boolean B1(View view) {
        switch (this.g3) {
            case 22:
                return !(view instanceof dl4) || ((dl4) view).getDraggingProgress() <= 0.0f;
            default:
                return super.B1(view);
        }
    }

    @Override // dg9
    public final boolean K0(float f) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 8:
                b32 b32Var = ((o42) obj).d;
                return f >= ((float) ((bm.M(30.0f) + b32Var.f3.b[0]) + (!b32Var.l1 ? b32Var.T.c : 0)));
            case 12:
                b32 b32Var2 = ((a92) obj).d;
                return f >= ((float) ((bm.M(30.0f) + b32Var2.f3.b[0]) + (!b32Var2.l1 ? b32Var2.T.c : 0)));
            default:
                return super.K0(f);
        }
    }

    @Override // dg9
    public final boolean L0(View view) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 3:
                return view != ((l81) obj).X;
            case 19:
                fk4 fk4Var = (fk4) obj;
                return fk4Var.isEnabled() && fk4Var.K.b();
            default:
                return super.L0(view);
        }
    }

    @Override // dg9
    public final boolean N0(View view, float f, float f2) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 2:
                return ((wz0) obj).z0(view, f, f2);
            case 19:
                if (((fk4) obj).n) {
                    int M = bm.M(6.0f);
                    RectF rectF = ((dk4) view).f;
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

    @Override // dg9
    public final Integer c1(int i) {
        int i2;
        byte b = this.g3;
        Object obj = this.h3;
        yxb yxbVar = this.o2;
        switch (b) {
            case 15:
                i2 = ((DataSettingsActivity) obj).resetDownloadRow;
                return i == i2 ? Integer.valueOf(cyb.p1(0.1f, cyb.u0(cyb.j7, yxbVar))) : Integer.valueOf(cyb.u0(cyb.c6, yxbVar));
            case 18:
                ArrayList arrayList = ((mj4) obj).Q;
                dj4 dj4Var = (i < 0 || i >= arrayList.size()) ? null : (dj4) arrayList.get(i);
                return (dj4Var == null || !dj4Var.l) ? Integer.valueOf(cyb.u0(cyb.c6, yxbVar)) : Integer.valueOf(cyb.p1(0.12f, cyb.u0(cyb.j7, yxbVar)));
            case 26:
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
    @Override // dg9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        fg6 fg6Var;
        wb7 wb7Var;
        int i;
        int i2;
        ArrayList arrayList;
        int i3;
        float f;
        int i4;
        cv cvVar;
        va7 currentMessagesGroup;
        int i5;
        int backgroundDrawableLeft;
        int backgroundDrawableRight;
        int backgroundDrawableTop;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        va7 currentMessagesGroup2;
        View view;
        byte b = this.g3;
        float f2 = 0.0f;
        float f3 = 2.0f;
        boolean z = false;
        Object obj = this.h3;
        switch (b) {
            case 1:
                yy1 yy1Var = (yy1) obj;
                cv cvVar2 = yy1Var.c;
                if (cvVar2.getLayoutManager() != null && cvVar2.getAdapter() != null && cvVar2.getAdapter().b() != 0) {
                    float M = yy1Var.h - bm.M(8.0f);
                    yy1Var.e = M - bm.M(16.0f);
                    rm0 rm0Var = yy1Var.r;
                    if (rm0Var != null) {
                        rm0Var.draw(canvas);
                    }
                    RectF rectF = bm.P;
                    rectF.set((getMeasuredWidth() / 2.0f) - bm.M(12.0f), M - bm.M(4.0f), (getMeasuredWidth() / 2.0f) + bm.M(12.0f), M);
                    canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), yy1Var.d);
                    super.dispatchDraw(canvas);
                    break;
                } else {
                    super.dispatchDraw(canvas);
                    break;
                }
                break;
            case 4:
                super.dispatchDraw(canvas);
                ((y91) obj).G = false;
                break;
            case 20:
                if (getAdapter() == ((yk4) obj).V) {
                    for (int i11 = 0; i11 < getChildCount(); i11++) {
                        if (V(getChildAt(i11)).f == 1) {
                            canvas.save();
                            canvas.translate(getChildAt(i11).getX(), (getChildAt(i11).getY() - getChildAt(i11).getMeasuredHeight()) + bm.M(2.0f));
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
                ni5 ni5Var = (ni5) obj;
                if (ni5Var.A0 != null && ni5Var.B0 >= 1.0f) {
                    canvas.save();
                    int measuredHeight = ni5Var.A0.getMeasuredHeight();
                    aVar = ((e) ni5Var).actionBar;
                    canvas.translate(0.0f, -(measuredHeight - aVar.getMeasuredHeight()));
                    ni5Var.A0.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            case 26:
                sd8 sd8Var = (sd8) obj;
                int i12 = -1;
                if (!sd8Var.g0) {
                    int i13 = 0;
                    while (true) {
                        if (i13 < getChildCount()) {
                            View childAt = getChildAt(i13);
                            if (!(childAt instanceof ag6) || (fg6Var = ((ag6) childAt).L) == null) {
                                i13++;
                            } else {
                                i12 = fg6Var.a;
                            }
                        }
                    }
                }
                if (i12 > sd8Var.G) {
                    sd8Var.G = i12;
                    op2 op2Var = sd8Var.j0.y1;
                    if (op2Var != null) {
                        op2Var.setCount(sd8Var.getUnreadMessagesCount());
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 27:
                nj6 nj6Var = (nj6) obj;
                RectF rectF2 = nj6Var.a0;
                if (nj6Var.Z != null) {
                    int M2 = bm.M(12.0f);
                    nj6Var.Z.setBounds(-M2, nj6Var.b0 - M2, getWidth() + M2, getHeight() + M2);
                    nj6Var.Z.draw(canvas);
                    byte b2 = nj6Var.N0;
                    if (b2 == 0 || b2 == 1) {
                        int M3 = bm.M(36.0f);
                        rectF2.set((getWidth() - M3) / 2.0f, bm.M(10.0f) + nj6Var.b0, (getWidth() + M3) / 2.0f, bm.M(4.0f) + r7);
                        cyb.q0.setColor(nj6Var.getThemedColor(cyb.rj));
                        canvas.drawRoundRect(rectF2, bm.M(2.0f), bm.M(2.0f), cyb.q0);
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 28:
                int i14 = 1;
                wb7 wb7Var2 = (wb7) obj;
                ka1 ka1Var = wb7Var2.b;
                for (int i15 = 0; i15 < getChildCount(); i15++) {
                    View childAt2 = getChildAt(i15);
                    if (childAt2 instanceof yd2) {
                        ((yd2) childAt2).D3(ka1Var.getMeasuredWidth(), ka1Var.getBackgroundSizeY());
                    }
                }
                int childCount = getChildCount();
                va7 va7Var = null;
                for (int i16 = 0; i16 < childCount; i16++) {
                    View childAt3 = getChildAt(i16);
                    if ((childAt3 instanceof yd2) && ((currentMessagesGroup2 = ((yd2) childAt3).getCurrentMessagesGroup()) == null || currentMessagesGroup2 != va7Var)) {
                        va7Var = currentMessagesGroup2;
                    }
                }
                int i17 = 0;
                while (i17 < 3) {
                    cc7 cc7Var = wb7Var2.d0;
                    ArrayList arrayList2 = cc7Var.F;
                    cv cvVar3 = wb7Var2.f;
                    cc7Var.F.clear();
                    int i18 = 2;
                    if (i17 != 2 || cvVar3.W1) {
                        int i19 = z ? 1 : 0;
                        ?? r15 = z;
                        while (i19 < childCount) {
                            View childAt4 = cvVar3.getChildAt(i19);
                            if (childAt4 instanceof yd2) {
                                yd2 yd2Var = (yd2) childAt4;
                                if (childAt4.getY() <= cvVar3.getHeight() && childAt4.getY() + childAt4.getHeight() >= f2 && (currentMessagesGroup = yd2Var.getCurrentMessagesGroup()) != null) {
                                    ua7 ua7Var = currentMessagesGroup.m;
                                    if (i17 == 0) {
                                        i5 = i14;
                                        if (currentMessagesGroup.d.size() == i5) {
                                        }
                                    } else {
                                        i5 = i14;
                                    }
                                    if ((i17 != i5 || ua7Var.i) && ((i17 != 0 || !yd2Var.getMessageObject().Z) && (i17 != 1 || yd2Var.getMessageObject().Z))) {
                                        boolean z2 = yd2Var.Ra;
                                        if (i17 == i18) {
                                            if (!z2) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                                ua7Var.a = r15;
                                                ua7Var.b = r15;
                                                ua7Var.c = r15;
                                                ua7Var.d = r15;
                                                ua7Var.l = r15;
                                                ua7Var.k = r15;
                                                ua7Var.m = yd2Var;
                                                arrayList2.add(currentMessagesGroup);
                                            }
                                            ua7Var.k = yd2Var.M2();
                                            ua7Var.l = yd2Var.L2();
                                            backgroundDrawableLeft = yd2Var.getBackgroundDrawableLeft() + yd2Var.getLeft();
                                            backgroundDrawableRight = yd2Var.getBackgroundDrawableRight() + yd2Var.getLeft();
                                            backgroundDrawableTop = yd2Var.getBackgroundDrawableTop() + yd2Var.getPaddingTop() + yd2Var.getTop();
                                            int backgroundDrawableBottom = yd2Var.getBackgroundDrawableBottom() + yd2Var.getPaddingTop() + yd2Var.getTop();
                                            if ((yd2Var.getCurrentPosition().l & 4) == 0) {
                                                backgroundDrawableTop -= bm.M(10.0f);
                                            }
                                            if ((yd2Var.getCurrentPosition().l & 8) == 0) {
                                                backgroundDrawableBottom = bm.M(10.0f) + backgroundDrawableBottom;
                                            }
                                            i6 = backgroundDrawableBottom;
                                            if (yd2Var.Ra) {
                                                ua7Var.m = yd2Var;
                                            }
                                            i7 = ua7Var.b;
                                            if (i7 != 0 || backgroundDrawableTop < i7) {
                                                ua7Var.b = backgroundDrawableTop;
                                            }
                                            i8 = ua7Var.d;
                                            if (i8 != 0 || i6 > i8) {
                                                ua7Var.d = i6;
                                            }
                                            i9 = ua7Var.a;
                                            if (i9 != 0 || backgroundDrawableLeft < i9) {
                                                ua7Var.a = backgroundDrawableLeft;
                                            }
                                            i10 = ua7Var.c;
                                            if (i10 != 0 || backgroundDrawableRight > i10) {
                                                ua7Var.c = backgroundDrawableRight;
                                            }
                                        } else {
                                            if (z2) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                            }
                                            ua7Var.k = yd2Var.M2();
                                            ua7Var.l = yd2Var.L2();
                                            backgroundDrawableLeft = yd2Var.getBackgroundDrawableLeft() + yd2Var.getLeft();
                                            backgroundDrawableRight = yd2Var.getBackgroundDrawableRight() + yd2Var.getLeft();
                                            backgroundDrawableTop = yd2Var.getBackgroundDrawableTop() + yd2Var.getPaddingTop() + yd2Var.getTop();
                                            int backgroundDrawableBottom2 = yd2Var.getBackgroundDrawableBottom() + yd2Var.getPaddingTop() + yd2Var.getTop();
                                            if ((yd2Var.getCurrentPosition().l & 4) == 0) {
                                            }
                                            if ((yd2Var.getCurrentPosition().l & 8) == 0) {
                                            }
                                            i6 = backgroundDrawableBottom2;
                                            if (yd2Var.Ra) {
                                            }
                                            i7 = ua7Var.b;
                                            if (i7 != 0) {
                                            }
                                            ua7Var.b = backgroundDrawableTop;
                                            i8 = ua7Var.d;
                                            if (i8 != 0) {
                                            }
                                            ua7Var.d = i6;
                                            i9 = ua7Var.a;
                                            if (i9 != 0) {
                                            }
                                            ua7Var.a = backgroundDrawableLeft;
                                            i10 = ua7Var.c;
                                            if (i10 != 0) {
                                            }
                                            ua7Var.c = backgroundDrawableRight;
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
                            va7 va7Var2 = (va7) arrayList3.get(i20);
                            if (va7Var2 == null) {
                                wb7Var = wb7Var2;
                                i2 = i17;
                                arrayList = arrayList3;
                                i3 = i20;
                                f = f3;
                                i4 = childCount;
                                cvVar = cvVar3;
                            } else {
                                ua7 ua7Var2 = va7Var2.m;
                                float T1 = ua7Var2.m.T1(true);
                                float f4 = ua7Var2.a + T1 + ua7Var2.e;
                                float f5 = ua7Var2.b + ua7Var2.f;
                                float f6 = ua7Var2.g + ua7Var2.c + T1;
                                float f7 = ua7Var2.d + ua7Var2.h;
                                if (!ua7Var2.j) {
                                    f5 += ua7Var2.m.getTranslationY();
                                    f7 += ua7Var2.m.getTranslationY();
                                }
                                if (f5 < (-bm.M(20.0f))) {
                                    f5 = -bm.M(20.0f);
                                }
                                float f8 = f5;
                                if (f7 > bm.M(20.0f) + cvVar3.getMeasuredHeight()) {
                                    f7 = bm.M(20.0f) + cvVar3.getMeasuredHeight();
                                }
                                float f9 = f7;
                                boolean z3 = (ua7Var2.m.getScaleX() == 1.0f && ua7Var2.m.getScaleY() == 1.0f) ? false : true;
                                if (z3) {
                                    canvas.save();
                                    wb7Var = wb7Var2;
                                    i = childCount;
                                    i2 = i17;
                                    canvas.scale(ua7Var2.m.getScaleX(), ua7Var2.m.getScaleY(), ds1.y(f6, f4, f3, f4), ds1.y(f9, f8, f3, f8));
                                } else {
                                    wb7Var = wb7Var2;
                                    i = childCount;
                                    i2 = i17;
                                }
                                arrayList = arrayList3;
                                i3 = i20;
                                f = f3;
                                i4 = i;
                                cvVar = cvVar3;
                                ua7Var2.m.J0(canvas, (int) f4, (int) f8, (int) f6, (int) f9, ua7Var2.k, ua7Var2.l, false, 0);
                                ua7Var2.m = null;
                                ua7Var2.o = va7Var2.c;
                                if (z3) {
                                    canvas.restore();
                                    for (int i21 = 0; i21 < i4; i21++) {
                                        View childAt5 = cvVar.getChildAt(i21);
                                        if (childAt5 instanceof yd2) {
                                            yd2 yd2Var2 = (yd2) childAt5;
                                            if (yd2Var2.getCurrentMessagesGroup() == va7Var2) {
                                                int left = yd2Var2.getLeft();
                                                int top = yd2Var2.getTop();
                                                childAt5.setPivotX(((f6 - f4) / f) + (f4 - left));
                                                childAt5.setPivotY(((f9 - f8) / f) + (f8 - top));
                                            }
                                        }
                                    }
                                }
                            }
                            cvVar3 = cvVar;
                            childCount = i4;
                            f3 = f;
                            i17 = i2;
                            arrayList3 = arrayList;
                            i20 = i3 + 1;
                            wb7Var2 = wb7Var;
                        }
                    }
                    i17++;
                    childCount = childCount;
                    f3 = f3;
                    wb7Var2 = wb7Var2;
                    f2 = 0.0f;
                    z = false;
                    i14 = 1;
                }
                super.dispatchDraw(canvas);
                break;
            case 29:
                wc8 wc8Var = (wc8) obj;
                Paint paint = wc8Var.x;
                RectF rectF3 = wc8Var.s;
                RectF rectF4 = wc8Var.r;
                RectF rectF5 = wc8Var.n;
                nb6 nb6Var = wc8Var.b;
                if (!wc8Var.f.isEmpty()) {
                    float e = wc8Var.e.e(false, wc8Var.d);
                    double d = e;
                    int j = Utilities.j((int) Math.floor(d), r9.size() - 1, 0);
                    int j2 = Utilities.j((int) Math.ceil(d), r9.size() - 1, 0);
                    View m = nb6Var.m(j);
                    View m2 = nb6Var.m(j2);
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
                    bm.Y1(e - j, rectF5, rectF4, rectF3);
                    paint.setColor(wc8Var.y);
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

    @Override // dg9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        kd kdVar;
        eh9 M;
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    i62 i62Var = (i62) obj;
                    if (motionEvent.getY() < i62Var.K0 && (kdVar = i62Var.e0) != null && kdVar.getVisibility() == 0 && (M = M(0)) != null) {
                        if (motionEvent.getY() >= bm.M(32.0f) + Math.max(0, M.a.getTop())) {
                        }
                    }
                }
                break;
            case 23:
                if (!((ay4) obj).L) {
                    break;
                }
                break;
            case 24:
                y05 y05Var = (y05) obj;
                if (motionEvent.getActionMasked() == 0) {
                    y05Var.K1 = motionEvent.getY() < ((float) (y05Var.I1 + y05Var.D1));
                    ValueAnimator valueAnimator = y05Var.M1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                }
                break;
            case 26:
                if (!((sd8) obj).g0) {
                    break;
                }
                break;
            case 27:
                if (motionEvent.getActionMasked() != 0 || motionEvent.getY() >= ((nj6) obj).b0) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0148  */
    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yd2 yd2Var;
        ImageReceiver avatarImage;
        boolean z;
        int y;
        int b;
        byte b2 = this.g3;
        Object obj = this.h3;
        switch (b2) {
            case 5:
                ih1 ih1Var = (ih1) obj;
                if (view instanceof ge2) {
                    canvas.save();
                    canvas.translate(view.getX(), view.getY());
                    ((ge2) view).a(canvas);
                    canvas.restore();
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if ((view instanceof yd2) && (avatarImage = (yd2Var = (yd2) view).getAvatarImage()) != null) {
                    if (!yd2Var.getMessageObject().Z) {
                        ih1Var.w.getClass();
                        if (RecyclerView.T(yd2Var) != -1) {
                            z = true;
                            if (!yd2Var.getMessageObject().Z) {
                                avatarImage.v0(false, false);
                                break;
                            } else {
                                int y2 = (int) view.getY();
                                if (yd2Var.l() && (b = ih1Var.w.V(view).b()) >= 0) {
                                    if (ih1Var.w.M(b + 1) != null) {
                                        avatarImage.v0(false, false);
                                        break;
                                    }
                                }
                                float checkBoxTranslation = yd2Var.getCheckBoxTranslation() + yd2Var.getSlidingOffsetX();
                                int layoutHeight = yd2Var.getLayoutHeight() + ((int) view.getY());
                                int measuredHeight = ih1Var.w.getMeasuredHeight() - ih1Var.w.getPaddingBottom();
                                if (layoutHeight > measuredHeight) {
                                    layoutHeight = measuredHeight;
                                }
                                if (yd2Var.g() && (r13 = ih1Var.w.V(view).b()) >= 0) {
                                    int i = 0;
                                    while (i < 20) {
                                        i++;
                                        int b3 = b3 - 1;
                                        eh9 M = ih1Var.w.M(b3);
                                        if (M != null) {
                                            View view2 = M.a;
                                            int top = view2.getTop();
                                            if (view2 instanceof yd2) {
                                                yd2Var = (yd2) view2;
                                                if (yd2Var.g()) {
                                                    y2 = top;
                                                }
                                            }
                                            y2 = top;
                                        }
                                    }
                                }
                                if (layoutHeight - bm.M(48.0f) < y2) {
                                    layoutHeight = bm.M(48.0f) + y2;
                                }
                                if (!yd2Var.l() && layoutHeight > (y = (int) (yd2Var.getY() + yd2Var.getMeasuredHeight()))) {
                                    layoutHeight = y;
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                    canvas.translate(checkBoxTranslation, 0.0f);
                                }
                                if (yd2Var.getCurrentMessagesGroup() != null && yd2Var.getCurrentMessagesGroup().m.j) {
                                    layoutHeight = (int) (layoutHeight - yd2Var.getTranslationY());
                                }
                                if (z) {
                                    avatarImage.M0 = layoutHeight - bm.M(44.0f);
                                }
                                if (yd2Var.a()) {
                                    avatarImage.setAlpha(yd2Var.getAlpha());
                                    canvas.scale(yd2Var.getScaleX(), yd2Var.getScaleY(), yd2Var.getPivotX() + yd2Var.getX(), yd2Var.getY() + (yd2Var.getHeight() >> 1));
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
                    if (!yd2Var.getMessageObject().Z) {
                    }
                }
                break;
            case 20:
                if (getAdapter() != ((yk4) obj).V || V(view).f != 1) {
                    break;
                }
                break;
            case 28:
                if (!(view instanceof yd2)) {
                    break;
                } else {
                    yd2 yd2Var2 = (yd2) view;
                    boolean drawChild2 = super.drawChild(canvas, view, j);
                    yd2Var2.R0(canvas);
                    canvas.save();
                    canvas.translate(yd2Var2.getX(), yd2Var2.getY());
                    canvas.save();
                    canvas.scale(yd2Var2.getScaleX(), yd2Var2.getScaleY(), yd2Var2.getPivotX(), yd2Var2.getPivotY());
                    yd2Var2.b1(canvas, true);
                    yd2Var2.W2(true);
                    yd2Var2.f1(canvas);
                    if (yd2Var2.getCurrentMessagesGroup() == null || ((yd2Var2.getCurrentPosition() != null && (((yd2Var2.getCurrentPosition().l & yd2Var2.B()) != 0 && (yd2Var2.getCurrentPosition().l & 1) != 0) || (yd2Var2.getCurrentMessagesGroup() != null && yd2Var2.getCurrentMessagesGroup().i))) || yd2Var2.getTransitionParams().x0)) {
                        yd2Var2.P0(yd2Var2.getAlpha(), canvas, false);
                        yd2Var2.p1(canvas, yd2Var2.getAlpha(), null);
                        yd2Var2.U0(canvas, yd2Var2.getAlpha());
                    }
                    if (yd2Var2.getCurrentMessagesGroup() != null || yd2Var2.getTransitionParams().x0) {
                        yd2Var2.g1(canvas, yd2Var2.getAlpha());
                    }
                    if ((yd2Var2.getCurrentPosition() != null && yd2Var2.getCurrentPosition().h) || yd2Var2.getTransitionParams().x0) {
                        yd2Var2.y1(yd2Var2.getAlpha(), canvas, true);
                    }
                    yd2Var2.i1(canvas);
                    canvas.restore();
                    yd2Var2.getTransitionParams().d();
                    canvas.restore();
                    break;
                }
                break;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 14:
                super.invalidate();
                View view = ((ji2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 26:
                super.invalidate();
                ((sd8) obj).invalidate();
                break;
            case 29:
                super.invalidate();
                fc8 fc8Var = ((wc8) obj).G;
                if (fc8Var != null) {
                    fc8Var.run();
                    break;
                }
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        switch (this.g3) {
            case 28:
                if (i == 0) {
                    ((wb7) this.h3).e.U();
                    break;
                }
                break;
        }
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.g3) {
            case 6:
                super.onAttachedToWindow();
                pj7 pj7Var = ((gw1) this.h3).b4;
                if (pj7Var != null) {
                    rv7.f(pj7Var.r).b(pj7Var, rv7.C5);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.g3) {
            case 6:
                super.onDetachedFromWindow();
                pj7 pj7Var = ((gw1) this.h3).b4;
                if (pj7Var != null) {
                    bm.r(pj7Var.F);
                    rv7.f(pj7Var.r).n(pj7Var, rv7.C5);
                    break;
                }
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((z32) obj).d.f3.b[0] - bm.M(80.0f)) {
                    break;
                }
                break;
            case 11:
                if (((v72) obj).V == null) {
                    break;
                }
                break;
            case 13:
                if (!((xf2) obj).I) {
                    break;
                }
                break;
            case 16:
                jz3 jz3Var = (jz3) obj;
                boolean h = iz2.e().h(motionEvent, jz3Var.b, jz3Var.f, this.o2);
                if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                    break;
                }
                break;
            case 17:
                if (getParent() != null && getParent().getParent() != null) {
                    getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1) || canScrollHorizontally(1));
                    ((o54) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                break;
            case 23:
                if (!((ay4) obj).L) {
                    break;
                }
                break;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        ab7 ab7Var;
        byte b = this.g3;
        int i6 = 0;
        Object[] objArr = 0;
        Object obj = this.h3;
        switch (b) {
            case 2:
                ((wz0) obj).y0();
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 5:
                ih1 ih1Var = (ih1) obj;
                if (ih1Var.w != null && ih1Var.y != null && (i5 = ih1Var.O0) >= 0) {
                    if (ih1Var.N0 != 0) {
                        while (true) {
                            fh1 fh1Var = ih1Var.F;
                            if (i6 < fh1Var.d) {
                                if (i6 < fh1Var.f || i6 >= fh1Var.h) {
                                    ab7Var = null;
                                } else {
                                    ArrayList arrayList = fh1Var.n.q0;
                                    ab7Var = (ab7) arrayList.get((arrayList.size() - (i6 - fh1Var.f)) - 1);
                                }
                                if (ab7Var == null || ab7Var.T != ih1Var.N0) {
                                    i6++;
                                } else {
                                    i5 = i6;
                                }
                            }
                        }
                    }
                    ih1Var.y.h1(i5, ih1Var.P0, true);
                    ih1Var.O0 = -1;
                    ih1Var.N0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.r0().r();
                break;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                i62 i62Var = (i62) obj;
                i62Var.A0();
                i62Var.x0();
                break;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((y05) obj).G0();
                break;
            case 28:
                wb7 wb7Var = (wb7) obj;
                int i7 = wb7Var.a;
                if (wb7Var.L) {
                    if (i7 != 0) {
                        A0(0);
                    }
                    wb7Var.L = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                wb7Var.j();
                cv cvVar = wb7Var.f;
                if (wb7Var.V) {
                    if (cvVar.computeVerticalScrollRange() > cvVar.computeVerticalScrollExtent()) {
                        wb7Var.postDelayed(new nb7(wb7Var, objArr == true ? 1 : 0), 0L);
                    }
                    wb7Var.V = false;
                }
                if (wb7Var.O && i7 == 0) {
                    int i8 = wb7Var.M;
                    int i9 = wb7Var.N;
                    wb7Var.O = false;
                    post(new au((Object) this, i8, i9, (byte) 12));
                    break;
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.g3) {
            case 26:
                int size = View.MeasureSpec.getSize(i);
                View.MeasureSpec.getSize(i2);
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, View.MeasureSpec.getMode(i2)));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.g3) {
            case 24:
                super.onSizeChanged(i, i2, i3, i4);
                for (int i5 = 0; i5 < getChildCount(); i5++) {
                    if (getChildAt(i5) instanceof t05) {
                        getChildAt(i5).forceLayout();
                    }
                }
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((z32) obj).d.f3.b[0] - bm.M(80.0f)) {
                    break;
                }
                break;
            case 11:
                if (((v72) obj).V == null) {
                    break;
                }
                break;
            case 13:
                if (!((xf2) obj).I) {
                    break;
                }
                break;
            case 22:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    bm.g3(new vy3((Object) this, (byte) 28), 250L);
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 11:
                v72 v72Var = (v72) obj;
                v72Var.invalidate();
                v72Var.d.q1(v72Var, i);
                u72 u72Var = v72Var.M;
                boolean z = true;
                int i2 = 0;
                boolean z2 = u72Var.y == null;
                if (z2) {
                    u72Var.y = u72Var.d();
                } else {
                    boolean[] d = u72Var.d();
                    if (d.length == u72Var.y.length) {
                        while (true) {
                            if (i2 >= d.length) {
                                z = z2;
                            } else if (d[i2] == u72Var.y[i2]) {
                                i2++;
                            }
                        }
                    }
                    z2 = z;
                }
                if (z2) {
                    u72Var.invalidate();
                    break;
                }
                break;
            case 12:
                break;
            case 28:
                ((wb7) obj).e.F();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        switch (this.g3) {
            case 18:
                return false;
            default:
                return super.requestFocus(i, rect);
        }
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 0:
                if (!((jv) obj).r) {
                    super.requestLayout();
                    break;
                }
                break;
            case 10:
                if (!((ChatAttachAlertPhotoLayout) obj).V0) {
                    super.requestLayout();
                    break;
                }
                break;
            case 21:
                if (!((al4) obj).o1) {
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
        switch (this.g3) {
            case 19:
                super.setAlpha(f);
                ((fk4) this.h3).invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    private final void G1(int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cv(Object obj, Context context, yxb yxbVar, byte b) {
        super(context, yxbVar);
        this.g3 = b;
        this.h3 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cv(byte b, Context context, Object obj) {
        super(context, null);
        this.g3 = b;
        this.h3 = obj;
    }
}
