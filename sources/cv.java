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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class cv extends bi9 {
    public final /* synthetic */ byte f3;
    public final /* synthetic */ Object g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cv(n54 n54Var, Context context, l54 l54Var) {
        super(context, null);
        this.f3 = (byte) 16;
        this.g3 = n54Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(bm.M(4.0f));
        r1c.l(this, 20, p0c.c6, this.o2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        ys ysVar = new ys((byte) 6);
        ysVar.i1(0);
        setLayoutManager(ysVar);
        setAdapter(l54Var);
    }

    @Override // bi9
    public final boolean C1(View view) {
        switch (this.f3) {
            case 21:
                return !(view instanceof bl4) || ((bl4) view).getDraggingProgress() <= 0.0f;
            default:
                return super.C1(view);
        }
    }

    @Override // bi9
    public final boolean L0(float f) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 8:
                u22 u22Var = ((i42) obj).d;
                return f >= ((float) ((bm.M(30.0f) + u22Var.f3.b[0]) + (!u22Var.l1 ? u22Var.T.c : 0)));
            case 11:
                u22 u22Var2 = ((v82) obj).d;
                return f >= ((float) ((bm.M(30.0f) + u22Var2.f3.b[0]) + (!u22Var2.l1 ? u22Var2.T.c : 0)));
            default:
                return super.L0(f);
        }
    }

    @Override // bi9
    public final boolean M0(View view) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 3:
                return view != ((i81) obj).X;
            case 18:
                ck4 ck4Var = (ck4) obj;
                return ck4Var.isEnabled() && ck4Var.K.b();
            default:
                return super.M0(view);
        }
    }

    @Override // bi9
    public final boolean O0(View view, float f, float f2) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 2:
                return ((sz0) obj).A0(view, f, f2);
            case 18:
                if (((ck4) obj).n) {
                    int M = bm.M(6.0f);
                    RectF rectF = ((ak4) view).f;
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

    @Override // bi9
    public final Integer d1(int i) {
        int i2;
        byte b = this.f3;
        Object obj = this.g3;
        k0c k0cVar = this.o2;
        switch (b) {
            case 14:
                i2 = ((DataSettingsActivity) obj).resetDownloadRow;
                return i == i2 ? Integer.valueOf(p0c.p1(0.1f, p0c.u0(p0c.j7, k0cVar))) : Integer.valueOf(p0c.u0(p0c.c6, k0cVar));
            case 17:
                ArrayList arrayList = ((kj4) obj).Q;
                cj4 cj4Var = (i < 0 || i >= arrayList.size()) ? null : (cj4) arrayList.get(i);
                return (cj4Var == null || !cj4Var.l) ? Integer.valueOf(p0c.u0(p0c.c6, k0cVar)) : Integer.valueOf(p0c.p1(0.12f, p0c.u0(p0c.j7, k0cVar)));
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
    @Override // bi9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        ug6 ug6Var;
        bd7 bd7Var;
        int i;
        int i2;
        ArrayList arrayList;
        int i3;
        float f;
        int i4;
        cv cvVar;
        ac7 currentMessagesGroup;
        int i5;
        int backgroundDrawableLeft;
        int backgroundDrawableRight;
        int backgroundDrawableTop;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        ac7 currentMessagesGroup2;
        View view;
        byte b = this.f3;
        float f2 = 0.0f;
        float f3 = 2.0f;
        boolean z = false;
        Object obj = this.g3;
        switch (b) {
            case 1:
                ry1 ry1Var = (ry1) obj;
                cv cvVar2 = ry1Var.c;
                if (cvVar2.getLayoutManager() != null && cvVar2.getAdapter() != null && cvVar2.getAdapter().b() != 0) {
                    float M = ry1Var.h - bm.M(8.0f);
                    ry1Var.e = M - bm.M(16.0f);
                    qm0 qm0Var = ry1Var.r;
                    if (qm0Var != null) {
                        qm0Var.draw(canvas);
                    }
                    RectF rectF = bm.P;
                    rectF.set((getMeasuredWidth() / 2.0f) - bm.M(12.0f), M - bm.M(4.0f), (getMeasuredWidth() / 2.0f) + bm.M(12.0f), M);
                    canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), ry1Var.d);
                    super.dispatchDraw(canvas);
                    break;
                } else {
                    super.dispatchDraw(canvas);
                    break;
                }
                break;
            case 4:
                super.dispatchDraw(canvas);
                ((v91) obj).G = false;
                break;
            case 19:
                if (getAdapter() == ((vk4) obj).V) {
                    for (int i11 = 0; i11 < getChildCount(); i11++) {
                        if (W(getChildAt(i11)).f == 1) {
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
            case 24:
                super.dispatchDraw(canvas);
                bj5 bj5Var = (bj5) obj;
                if (bj5Var.A0 != null && bj5Var.B0 >= 1.0f) {
                    canvas.save();
                    int measuredHeight = bj5Var.A0.getMeasuredHeight();
                    aVar = ((e) bj5Var).actionBar;
                    canvas.translate(0.0f, -(measuredHeight - aVar.getMeasuredHeight()));
                    bj5Var.A0.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            case 25:
                kf8 kf8Var = (kf8) obj;
                int i12 = -1;
                if (!kf8Var.g0) {
                    int i13 = 0;
                    while (true) {
                        if (i13 < getChildCount()) {
                            View childAt = getChildAt(i13);
                            if (!(childAt instanceof pg6) || (ug6Var = ((pg6) childAt).L) == null) {
                                i13++;
                            } else {
                                i12 = ug6Var.a;
                            }
                        }
                    }
                }
                if (i12 > kf8Var.G) {
                    kf8Var.G = i12;
                    mp2 mp2Var = kf8Var.j0.y1;
                    if (mp2Var != null) {
                        mp2Var.setCount(kf8Var.getUnreadMessagesCount());
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 26:
                ck6 ck6Var = (ck6) obj;
                RectF rectF2 = ck6Var.a0;
                if (ck6Var.Z != null) {
                    int M2 = bm.M(12.0f);
                    ck6Var.Z.setBounds(-M2, ck6Var.b0 - M2, getWidth() + M2, getHeight() + M2);
                    ck6Var.Z.draw(canvas);
                    byte b2 = ck6Var.N0;
                    if (b2 == 0 || b2 == 1) {
                        int M3 = bm.M(36.0f);
                        rectF2.set((getWidth() - M3) / 2.0f, bm.M(10.0f) + ck6Var.b0, (getWidth() + M3) / 2.0f, bm.M(4.0f) + r7);
                        p0c.q0.setColor(ck6Var.getThemedColor(p0c.rj));
                        canvas.drawRoundRect(rectF2, bm.M(2.0f), bm.M(2.0f), p0c.q0);
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 27:
                int i14 = 1;
                bd7 bd7Var2 = (bd7) obj;
                ha1 ha1Var = bd7Var2.b;
                for (int i15 = 0; i15 < getChildCount(); i15++) {
                    View childAt2 = getChildAt(i15);
                    if (childAt2 instanceof yd2) {
                        ((yd2) childAt2).N3(ha1Var.getMeasuredWidth(), ha1Var.getBackgroundSizeY());
                    }
                }
                int childCount = getChildCount();
                ac7 ac7Var = null;
                for (int i16 = 0; i16 < childCount; i16++) {
                    View childAt3 = getChildAt(i16);
                    if ((childAt3 instanceof yd2) && ((currentMessagesGroup2 = ((yd2) childAt3).getCurrentMessagesGroup()) == null || currentMessagesGroup2 != ac7Var)) {
                        ac7Var = currentMessagesGroup2;
                    }
                }
                int i17 = 0;
                while (i17 < 3) {
                    hd7 hd7Var = bd7Var2.d0;
                    ArrayList arrayList2 = hd7Var.F;
                    cv cvVar3 = bd7Var2.f;
                    hd7Var.F.clear();
                    int i18 = 2;
                    if (i17 != 2 || cvVar3.W1) {
                        int i19 = z ? 1 : 0;
                        ?? r15 = z;
                        while (i19 < childCount) {
                            View childAt4 = cvVar3.getChildAt(i19);
                            if (childAt4 instanceof yd2) {
                                yd2 yd2Var = (yd2) childAt4;
                                if (childAt4.getY() <= cvVar3.getHeight() && childAt4.getY() + childAt4.getHeight() >= f2 && (currentMessagesGroup = yd2Var.getCurrentMessagesGroup()) != null) {
                                    zb7 zb7Var = currentMessagesGroup.m;
                                    if (i17 == 0) {
                                        i5 = i14;
                                        if (currentMessagesGroup.d.size() == i5) {
                                        }
                                    } else {
                                        i5 = i14;
                                    }
                                    if ((i17 != i5 || zb7Var.i) && ((i17 != 0 || !yd2Var.getMessageObject().Z) && (i17 != 1 || yd2Var.getMessageObject().Z))) {
                                        boolean z2 = yd2Var.Ra;
                                        if (i17 == i18) {
                                            if (!z2) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                                zb7Var.a = r15;
                                                zb7Var.b = r15;
                                                zb7Var.c = r15;
                                                zb7Var.d = r15;
                                                zb7Var.l = r15;
                                                zb7Var.k = r15;
                                                zb7Var.m = yd2Var;
                                                arrayList2.add(currentMessagesGroup);
                                            }
                                            zb7Var.k = yd2Var.V2();
                                            zb7Var.l = yd2Var.U2();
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
                                                zb7Var.m = yd2Var;
                                            }
                                            i7 = zb7Var.b;
                                            if (i7 != 0 || backgroundDrawableTop < i7) {
                                                zb7Var.b = backgroundDrawableTop;
                                            }
                                            i8 = zb7Var.d;
                                            if (i8 != 0 || i6 > i8) {
                                                zb7Var.d = i6;
                                            }
                                            i9 = zb7Var.a;
                                            if (i9 != 0 || backgroundDrawableLeft < i9) {
                                                zb7Var.a = backgroundDrawableLeft;
                                            }
                                            i10 = zb7Var.c;
                                            if (i10 != 0 || backgroundDrawableRight > i10) {
                                                zb7Var.c = backgroundDrawableRight;
                                            }
                                        } else {
                                            if (z2) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                            }
                                            zb7Var.k = yd2Var.V2();
                                            zb7Var.l = yd2Var.U2();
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
                                            i7 = zb7Var.b;
                                            if (i7 != 0) {
                                            }
                                            zb7Var.b = backgroundDrawableTop;
                                            i8 = zb7Var.d;
                                            if (i8 != 0) {
                                            }
                                            zb7Var.d = i6;
                                            i9 = zb7Var.a;
                                            if (i9 != 0) {
                                            }
                                            zb7Var.a = backgroundDrawableLeft;
                                            i10 = zb7Var.c;
                                            if (i10 != 0) {
                                            }
                                            zb7Var.c = backgroundDrawableRight;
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
                            ac7 ac7Var2 = (ac7) arrayList3.get(i20);
                            if (ac7Var2 == null) {
                                bd7Var = bd7Var2;
                                i2 = i17;
                                arrayList = arrayList3;
                                i3 = i20;
                                f = f3;
                                i4 = childCount;
                                cvVar = cvVar3;
                            } else {
                                zb7 zb7Var2 = ac7Var2.m;
                                float W1 = zb7Var2.m.W1(true);
                                float f4 = zb7Var2.a + W1 + zb7Var2.e;
                                float f5 = zb7Var2.b + zb7Var2.f;
                                float f6 = zb7Var2.g + zb7Var2.c + W1;
                                float f7 = zb7Var2.d + zb7Var2.h;
                                if (!zb7Var2.j) {
                                    f5 += zb7Var2.m.getTranslationY();
                                    f7 += zb7Var2.m.getTranslationY();
                                }
                                if (f5 < (-bm.M(20.0f))) {
                                    f5 = -bm.M(20.0f);
                                }
                                float f8 = f5;
                                if (f7 > bm.M(20.0f) + cvVar3.getMeasuredHeight()) {
                                    f7 = bm.M(20.0f) + cvVar3.getMeasuredHeight();
                                }
                                float f9 = f7;
                                boolean z3 = (zb7Var2.m.getScaleX() == 1.0f && zb7Var2.m.getScaleY() == 1.0f) ? false : true;
                                if (z3) {
                                    canvas.save();
                                    bd7Var = bd7Var2;
                                    i = childCount;
                                    i2 = i17;
                                    canvas.scale(zb7Var2.m.getScaleX(), zb7Var2.m.getScaleY(), xr1.y(f6, f4, f3, f4), xr1.y(f9, f8, f3, f8));
                                } else {
                                    bd7Var = bd7Var2;
                                    i = childCount;
                                    i2 = i17;
                                }
                                arrayList = arrayList3;
                                i3 = i20;
                                f = f3;
                                i4 = i;
                                cvVar = cvVar3;
                                zb7Var2.m.K0(canvas, (int) f4, (int) f8, (int) f6, (int) f9, zb7Var2.k, zb7Var2.l, false, 0);
                                zb7Var2.m = null;
                                zb7Var2.o = ac7Var2.c;
                                if (z3) {
                                    canvas.restore();
                                    for (int i21 = 0; i21 < i4; i21++) {
                                        View childAt5 = cvVar.getChildAt(i21);
                                        if (childAt5 instanceof yd2) {
                                            yd2 yd2Var2 = (yd2) childAt5;
                                            if (yd2Var2.getCurrentMessagesGroup() == ac7Var2) {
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
                            bd7Var2 = bd7Var;
                        }
                    }
                    i17++;
                    childCount = childCount;
                    f3 = f3;
                    bd7Var2 = bd7Var2;
                    f2 = 0.0f;
                    z = false;
                    i14 = 1;
                }
                super.dispatchDraw(canvas);
                break;
            case 28:
                ne8 ne8Var = (ne8) obj;
                Paint paint = ne8Var.x;
                RectF rectF3 = ne8Var.s;
                RectF rectF4 = ne8Var.r;
                RectF rectF5 = ne8Var.n;
                cc6 cc6Var = ne8Var.b;
                if (!ne8Var.f.isEmpty()) {
                    float f10 = ne8Var.e.f(false, ne8Var.d);
                    double d = f10;
                    int j = Utilities.j((int) Math.floor(d), r9.size() - 1, 0);
                    int j2 = Utilities.j((int) Math.ceil(d), r9.size() - 1, 0);
                    View m = cc6Var.m(j);
                    View m2 = cc6Var.m(j2);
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
                    bm.Z1(f10 - j, rectF5, rectF4, rectF3);
                    paint.setColor(ne8Var.y);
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

    @Override // bi9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        kd kdVar;
        cj9 N;
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    c62 c62Var = (c62) obj;
                    if (motionEvent.getY() < c62Var.K0 && (kdVar = c62Var.e0) != null && kdVar.getVisibility() == 0 && (N = N(0)) != null && motionEvent.getY() >= bm.M(32.0f) + Math.max(0, N.a.getTop())) {
                    }
                }
                break;
            case 22:
                if (!((hy4) obj).L) {
                    break;
                }
                break;
            case 23:
                i15 i15Var = (i15) obj;
                if (motionEvent.getActionMasked() == 0) {
                    i15Var.K1 = motionEvent.getY() < ((float) (i15Var.I1 + i15Var.D1));
                    ValueAnimator valueAnimator = i15Var.M1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                }
                break;
            case 25:
                if (!((kf8) obj).g0) {
                    break;
                }
                break;
            case 26:
                if (motionEvent.getActionMasked() != 0 || motionEvent.getY() >= ((ck6) obj).b0) {
                    break;
                }
                break;
            case 29:
                hf9 hf9Var = (hf9) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && hf9Var.getPullingLeftProgress() > 0.95f) {
                        hf9Var.o();
                    } else if (hf9Var.C0 != 0.0f) {
                        ValueAnimator valueAnimator2 = hf9Var.z0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(hf9Var.C0, 0.0f);
                        hf9Var.z0 = ofFloat;
                        ofFloat.addUpdateListener(new s39(hf9Var, (byte) 8));
                        hf9Var.z0.setDuration(150L);
                        hf9Var.z0.start();
                    }
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0162  */
    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yd2 yd2Var;
        ImageReceiver avatarImage;
        boolean z;
        int y;
        int b;
        byte b2 = this.f3;
        Object obj = this.g3;
        switch (b2) {
            case 5:
                fh1 fh1Var = (fh1) obj;
                if (view instanceof ge2) {
                    canvas.save();
                    canvas.translate(view.getX(), view.getY());
                    ((ge2) view).a(canvas);
                    canvas.restore();
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if ((view instanceof yd2) && (avatarImage = (yd2Var = (yd2) view).getAvatarImage()) != null) {
                    if (!yd2Var.getMessageObject().Z) {
                        fh1Var.w.getClass();
                        if (RecyclerView.U(yd2Var) != -1) {
                            z = true;
                            if (!yd2Var.getMessageObject().Z) {
                                avatarImage.t0(false, false);
                                break;
                            } else {
                                int y2 = (int) view.getY();
                                if (yd2Var.l() && (b = fh1Var.w.W(view).b()) >= 0) {
                                    if (fh1Var.w.N(b + 1) != null) {
                                        avatarImage.t0(false, false);
                                        break;
                                    }
                                }
                                float checkBoxTranslation = yd2Var.getCheckBoxTranslation() + yd2Var.getSlidingOffsetX();
                                int layoutHeight = yd2Var.getLayoutHeight() + ((int) view.getY());
                                int measuredHeight = fh1Var.w.getMeasuredHeight() - fh1Var.w.getPaddingBottom();
                                if (layoutHeight > measuredHeight) {
                                    layoutHeight = measuredHeight;
                                }
                                if (yd2Var.i() && (r12 = fh1Var.w.W(view).b()) >= 0) {
                                    int i = 0;
                                    while (i < 20) {
                                        i++;
                                        int b3 = b3 - 1;
                                        cj9 N = fh1Var.w.N(b3);
                                        if (N != null) {
                                            View view2 = N.a;
                                            int top = view2.getTop();
                                            if (view2 instanceof yd2) {
                                                yd2Var = (yd2) view2;
                                                if (yd2Var.i()) {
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
                                    avatarImage.t0(true, false);
                                }
                                avatarImage.g(canvas);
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
            case 19:
                if (getAdapter() != ((vk4) obj).V || W(view).f != 1) {
                    break;
                }
                break;
            case 27:
                if (!(view instanceof yd2)) {
                    break;
                } else {
                    yd2 yd2Var2 = (yd2) view;
                    boolean drawChild2 = super.drawChild(canvas, view, j);
                    yd2Var2.S0(canvas);
                    canvas.save();
                    canvas.translate(yd2Var2.getX(), yd2Var2.getY());
                    canvas.save();
                    canvas.scale(yd2Var2.getScaleX(), yd2Var2.getScaleY(), yd2Var2.getPivotX(), yd2Var2.getPivotY());
                    yd2Var2.c1(canvas, true);
                    yd2Var2.f3(true);
                    yd2Var2.g1(canvas);
                    if (yd2Var2.getCurrentMessagesGroup() == null || ((yd2Var2.getCurrentPosition() != null && (((yd2Var2.getCurrentPosition().l & yd2Var2.B()) != 0 && (yd2Var2.getCurrentPosition().l & 1) != 0) || (yd2Var2.getCurrentMessagesGroup() != null && yd2Var2.getCurrentMessagesGroup().i))) || yd2Var2.getTransitionParams().x0)) {
                        yd2Var2.Q0(yd2Var2.getAlpha(), canvas, false);
                        yd2Var2.q1(canvas, yd2Var2.getAlpha(), null);
                        yd2Var2.V0(canvas, yd2Var2.getAlpha());
                    }
                    if (yd2Var2.getCurrentMessagesGroup() != null || yd2Var2.getTransitionParams().x0) {
                        yd2Var2.h1(canvas, yd2Var2.getAlpha());
                    }
                    if ((yd2Var2.getCurrentPosition() != null && yd2Var2.getCurrentPosition().h) || yd2Var2.getTransitionParams().x0) {
                        yd2Var2.z1(yd2Var2.getAlpha(), canvas, true);
                    }
                    yd2Var2.j1(canvas);
                    canvas.restore();
                    yd2Var2.getTransitionParams().d();
                    canvas.restore();
                    break;
                }
                break;
            case 29:
                vf9 vf9Var = ((hf9) obj).m0;
                if (vf9Var == null || !(view instanceof ff9) || !((ff9) view).e.equals(vf9Var)) {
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
                View view = ((ji2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 25:
                super.invalidate();
                ((kf8) obj).invalidate();
                break;
            case 28:
                super.invalidate();
                xd8 xd8Var = ((ne8) obj).G;
                if (xd8Var != null) {
                    xd8Var.run();
                    break;
                }
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.f3) {
            case 6:
                super.onAttachedToWindow();
                tk7 tk7Var = ((zv1) this.g3).c4;
                if (tk7Var != null) {
                    xw7.f(tk7Var.r).b(tk7Var, xw7.F5);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.f3) {
            case 6:
                super.onDetachedFromWindow();
                tk7 tk7Var = ((zv1) this.g3).c4;
                if (tk7Var != null) {
                    bm.r(tk7Var.F);
                    xw7.f(tk7Var.r).n(tk7Var, xw7.F5);
                    break;
                }
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((t32) obj).d.f3.b[0] - bm.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((q72) obj).V == null) {
                    break;
                }
                break;
            case 12:
                if (!((xf2) obj).I) {
                    break;
                }
                break;
            case 15:
                jz3 jz3Var = (jz3) obj;
                boolean h = fz2.e().h(motionEvent, jz3Var.b, jz3Var.f, this.o2);
                if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                    break;
                }
                break;
            case 16:
                if (getParent() != null && getParent().getParent() != null) {
                    getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1) || canScrollHorizontally(1));
                    ((n54) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                break;
            case 22:
                if (!((hy4) obj).L) {
                    break;
                }
                break;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        fc7 fc7Var;
        byte b = this.f3;
        int i6 = 0;
        Object[] objArr = 0;
        Object obj = this.g3;
        switch (b) {
            case 2:
                ((sz0) obj).z0();
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 5:
                fh1 fh1Var = (fh1) obj;
                if (fh1Var.w != null && fh1Var.y != null && (i5 = fh1Var.O0) >= 0) {
                    if (fh1Var.N0 != 0) {
                        while (true) {
                            ch1 ch1Var = fh1Var.F;
                            if (i6 < ch1Var.d) {
                                if (i6 < ch1Var.f || i6 >= ch1Var.h) {
                                    fc7Var = null;
                                } else {
                                    ArrayList arrayList = ch1Var.n.q0;
                                    fc7Var = (fc7) arrayList.get((arrayList.size() - (i6 - ch1Var.f)) - 1);
                                }
                                if (fc7Var == null || fc7Var.T != fh1Var.N0) {
                                    i6++;
                                } else {
                                    i5 = i6;
                                }
                            }
                        }
                    }
                    fh1Var.y.h1(i5, fh1Var.P0, true);
                    fh1Var.O0 = -1;
                    fh1Var.N0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.s0().s();
                break;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                c62 c62Var = (c62) obj;
                c62Var.A0();
                c62Var.x0();
                break;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                ((i15) obj).H0();
                break;
            case 27:
                bd7 bd7Var = (bd7) obj;
                int i7 = bd7Var.a;
                if (bd7Var.L) {
                    if (i7 != 0) {
                        B0(0);
                    }
                    bd7Var.L = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                bd7Var.j();
                cv cvVar = bd7Var.f;
                if (bd7Var.V) {
                    if (cvVar.computeVerticalScrollRange() > cvVar.computeVerticalScrollExtent()) {
                        bd7Var.postDelayed(new sc7(bd7Var, objArr == true ? 1 : 0), 0L);
                    }
                    bd7Var.V = false;
                }
                if (bd7Var.O && i7 == 0) {
                    int i8 = bd7Var.M;
                    int i9 = bd7Var.N;
                    bd7Var.O = false;
                    post(new au((Object) this, i8, i9, (byte) 12));
                    break;
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.f3) {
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

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.f3) {
            case 23:
                super.onSizeChanged(i, i2, i3, i4);
                for (int i5 = 0; i5 < getChildCount(); i5++) {
                    if (getChildAt(i5) instanceof d15) {
                        getChildAt(i5).forceLayout();
                    }
                }
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((t32) obj).d.f3.b[0] - bm.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((q72) obj).V == null) {
                    break;
                }
                break;
            case 12:
                if (!((xf2) obj).I) {
                    break;
                }
                break;
            case 21:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    bm.h3(new nz3((Object) this, (byte) 26), 250L);
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        switch (this.f3) {
            case 27:
                if (i == 0) {
                    ((bd7) this.g3).e.U();
                    break;
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 10:
                q72 q72Var = (q72) obj;
                q72Var.invalidate();
                q72Var.d.q1(q72Var, i);
                p72 p72Var = q72Var.M;
                boolean z = true;
                int i2 = 0;
                boolean z2 = p72Var.y == null;
                if (z2) {
                    p72Var.y = p72Var.d();
                } else {
                    boolean[] d = p72Var.d();
                    if (d.length == p72Var.y.length) {
                        while (true) {
                            if (i2 >= d.length) {
                                z = z2;
                            } else if (d[i2] == p72Var.y[i2]) {
                                i2++;
                            }
                        }
                    }
                    z2 = z;
                }
                if (z2) {
                    p72Var.invalidate();
                    break;
                }
                break;
            case 11:
                break;
            case 27:
                ((bd7) obj).e.F();
                break;
        }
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

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 0:
                if (!((jv) obj).r) {
                    super.requestLayout();
                    break;
                }
                break;
            case 20:
                if (!((yk4) obj).o1) {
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
                ((ck4) this.g3).invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    private final void H1(int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cv(Object obj, Context context, k0c k0cVar, byte b) {
        super(context, k0cVar);
        this.f3 = b;
        this.g3 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cv(byte b, Context context, Object obj) {
        super(context, null);
        this.f3 = b;
        this.g3 = obj;
    }
}
