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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ov extends kf9 {
    public final /* synthetic */ byte i3;
    public final /* synthetic */ Object j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov(t54 t54Var, Context context, r54 r54Var) {
        super(context, null);
        this.i3 = (byte) 16;
        this.j3 = t54Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(nm.M(4.0f));
        cke.l(this, 20, aje.c6, this.r2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        lt ltVar = new lt((byte) 6);
        ltVar.i1(0);
        setLayoutManager(ltVar);
        setAdapter(r54Var);
    }

    @Override // kf9
    public final boolean C1(View view) {
        switch (this.i3) {
            case 21:
                return !(view instanceof zl4) || ((zl4) view).getDraggingProgress() <= 0.0f;
            default:
                return super.C1(view);
        }
    }

    @Override // kf9
    public final boolean L0(float f) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 8:
                v22 v22Var = ((i42) obj).d;
                return f >= ((float) ((nm.M(30.0f) + v22Var.i3.b[0]) + (!v22Var.o1 ? v22Var.W.c : 0)));
            case 11:
                v22 v22Var2 = ((t82) obj).d;
                return f >= ((float) ((nm.M(30.0f) + v22Var2.i3.b[0]) + (!v22Var2.o1 ? v22Var2.W.c : 0)));
            default:
                return super.L0(f);
        }
    }

    @Override // kf9
    public final boolean M0(View view) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 3:
                return view != ((s81) obj).a0;
            case 18:
                bl4 bl4Var = (bl4) obj;
                return bl4Var.isEnabled() && bl4Var.N.c();
            default:
                return super.M0(view);
        }
    }

    @Override // kf9
    public final boolean O0(View view, float f, float f2) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 2:
                return ((d01) obj).A0(view, f, f2);
            case 18:
                if (((bl4) obj).n) {
                    int M = nm.M(6.0f);
                    RectF rectF = ((yk4) view).f;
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

    @Override // kf9
    public final Integer d1(int i) {
        int i2;
        byte b = this.i3;
        Object obj = this.j3;
        wie wieVar = this.r2;
        switch (b) {
            case 14:
                i2 = ((DataSettingsActivity) obj).resetDownloadRow;
                return i == i2 ? Integer.valueOf(aje.q1(0.1f, aje.u0(aje.j7, wieVar))) : Integer.valueOf(aje.u0(aje.c6, wieVar));
            case 17:
                ArrayList arrayList = ((hk4) obj).T;
                zj4 zj4Var = (i < 0 || i >= arrayList.size()) ? null : (zj4) arrayList.get(i);
                return (zj4Var == null || !zj4Var.l) ? Integer.valueOf(aje.u0(aje.c6, wieVar)) : Integer.valueOf(aje.q1(0.12f, aje.u0(aje.j7, wieVar)));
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
    @Override // kf9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        ig6 ig6Var;
        qb7 qb7Var;
        int i;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        ov ovVar;
        ra7 currentMessagesGroup;
        int backgroundDrawableLeft;
        int backgroundDrawableRight;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        ra7 currentMessagesGroup2;
        byte b = this.i3;
        float f = 0.0f;
        boolean z = false;
        boolean z2 = true;
        Object obj = this.j3;
        switch (b) {
            case 1:
                sy1 sy1Var = (sy1) obj;
                ov ovVar2 = sy1Var.c;
                if (ovVar2.getLayoutManager() != null && ovVar2.getAdapter() != null && ovVar2.getAdapter().b() != 0) {
                    float M = sy1Var.h - nm.M(8.0f);
                    sy1Var.e = M - nm.M(16.0f);
                    in0 in0Var = sy1Var.r;
                    if (in0Var != null) {
                        in0Var.draw(canvas);
                    }
                    RectF rectF = nm.P;
                    rectF.set((getMeasuredWidth() / 2.0f) - nm.M(12.0f), M - nm.M(4.0f), (getMeasuredWidth() / 2.0f) + nm.M(12.0f), M);
                    canvas.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), sy1Var.d);
                    super.dispatchDraw(canvas);
                    break;
                } else {
                    super.dispatchDraw(canvas);
                    break;
                }
            case 4:
                super.dispatchDraw(canvas);
                ((da1) obj).J = false;
                break;
            case 19:
                if (getAdapter() == ((ul4) obj).b0) {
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
                wi5 wi5Var = (wi5) obj;
                if (wi5Var.D0 != null && wi5Var.E0 >= 1.0f) {
                    canvas.save();
                    int measuredHeight = wi5Var.D0.getMeasuredHeight();
                    aVar = ((e) wi5Var).actionBar;
                    canvas.translate(0.0f, -(measuredHeight - aVar.getMeasuredHeight()));
                    wi5Var.D0.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            case 27:
                qd8 qd8Var = (qd8) obj;
                int i12 = -1;
                if (!qd8Var.j0) {
                    int i13 = 0;
                    while (true) {
                        if (i13 < getChildCount()) {
                            View childAt = getChildAt(i13);
                            if (!(childAt instanceof dg6) || (ig6Var = ((dg6) childAt).O) == null) {
                                i13++;
                            } else {
                                i12 = ig6Var.a;
                            }
                        }
                    }
                }
                if (i12 > qd8Var.J) {
                    qd8Var.J = i12;
                    yo2 yo2Var = qd8Var.m0.B1;
                    if (yo2Var != null) {
                        yo2Var.setCount(qd8Var.getUnreadMessagesCount());
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 28:
                qj6 qj6Var = (qj6) obj;
                RectF rectF2 = qj6Var.d0;
                if (qj6Var.c0 != null) {
                    int M2 = nm.M(12.0f);
                    qj6Var.c0.setBounds(-M2, qj6Var.e0 - M2, getWidth() + M2, getHeight() + M2);
                    qj6Var.c0.draw(canvas);
                    byte b2 = qj6Var.Q0;
                    if (b2 == 0 || b2 == 1) {
                        int M3 = nm.M(36.0f);
                        rectF2.set((getWidth() - M3) / 2.0f, nm.M(10.0f) + qj6Var.e0, (getWidth() + M3) / 2.0f, nm.M(4.0f) + r7);
                        aje.q0.setColor(qj6Var.getThemedColor(aje.rj));
                        canvas.drawRoundRect(rectF2, nm.M(2.0f), nm.M(2.0f), aje.q0);
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 29:
                qb7 qb7Var2 = (qb7) obj;
                pa1 pa1Var = qb7Var2.b;
                for (int i14 = 0; i14 < getChildCount(); i14++) {
                    View childAt2 = getChildAt(i14);
                    if (childAt2 instanceof od2) {
                        ((od2) childAt2).P3(pa1Var.getMeasuredWidth(), pa1Var.getBackgroundSizeY());
                    }
                }
                int childCount = getChildCount();
                ra7 ra7Var = null;
                for (int i15 = 0; i15 < childCount; i15++) {
                    View childAt3 = getChildAt(i15);
                    if ((childAt3 instanceof od2) && ((currentMessagesGroup2 = ((od2) childAt3).getCurrentMessagesGroup()) == null || currentMessagesGroup2 != ra7Var)) {
                        ra7Var = currentMessagesGroup2;
                    }
                }
                int i16 = 0;
                while (i16 < 3) {
                    wb7 wb7Var = qb7Var2.g0;
                    ArrayList arrayList2 = wb7Var.I;
                    ov ovVar3 = qb7Var2.f;
                    wb7Var.I.clear();
                    int i17 = 2;
                    if (i16 != 2 || ovVar3.Z1) {
                        int i18 = z ? 1 : 0;
                        ?? r15 = z;
                        while (i18 < childCount) {
                            View childAt4 = ovVar3.getChildAt(i18);
                            if (childAt4 instanceof od2) {
                                od2 od2Var = (od2) childAt4;
                                if (childAt4.getY() <= ovVar3.getHeight() && childAt4.getY() + childAt4.getHeight() >= f && (currentMessagesGroup = od2Var.getCurrentMessagesGroup()) != null) {
                                    qa7 qa7Var = currentMessagesGroup.m;
                                    if ((i16 != 0 || currentMessagesGroup.d.size() != z2) && ((i16 != z2 || qa7Var.i) && ((i16 != 0 || !od2Var.getMessageObject().Z) && (i16 != z2 || od2Var.getMessageObject().Z)))) {
                                        boolean z3 = od2Var.Ya;
                                        if (i16 == i17) {
                                            if (!z3) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                                qa7Var.a = r15;
                                                qa7Var.b = r15;
                                                qa7Var.c = r15;
                                                qa7Var.d = r15;
                                                qa7Var.l = r15;
                                                qa7Var.k = r15;
                                                qa7Var.m = od2Var;
                                                arrayList2.add(currentMessagesGroup);
                                            }
                                            qa7Var.k = od2Var.W2();
                                            qa7Var.l = od2Var.V2();
                                            backgroundDrawableLeft = od2Var.getBackgroundDrawableLeft() + od2Var.getLeft();
                                            backgroundDrawableRight = od2Var.getBackgroundDrawableRight() + od2Var.getLeft();
                                            int backgroundDrawableTop = od2Var.getBackgroundDrawableTop() + od2Var.getPaddingTop() + od2Var.getTop();
                                            int backgroundDrawableBottom = od2Var.getBackgroundDrawableBottom() + od2Var.getPaddingTop() + od2Var.getTop();
                                            if ((od2Var.getCurrentPosition().l & 4) == 0) {
                                                backgroundDrawableTop -= nm.M(10.0f);
                                            }
                                            i5 = backgroundDrawableTop;
                                            if ((od2Var.getCurrentPosition().l & 8) == 0) {
                                                backgroundDrawableBottom = nm.M(10.0f) + backgroundDrawableBottom;
                                            }
                                            i6 = backgroundDrawableBottom;
                                            if (od2Var.Ya) {
                                                qa7Var.m = od2Var;
                                            }
                                            i7 = qa7Var.b;
                                            if (i7 != 0 || i5 < i7) {
                                                qa7Var.b = i5;
                                            }
                                            i8 = qa7Var.d;
                                            if (i8 != 0 || i6 > i8) {
                                                qa7Var.d = i6;
                                            }
                                            i9 = qa7Var.a;
                                            if (i9 != 0 || backgroundDrawableLeft < i9) {
                                                qa7Var.a = backgroundDrawableLeft;
                                            }
                                            i10 = qa7Var.c;
                                            if (i10 != 0 || backgroundDrawableRight > i10) {
                                                qa7Var.c = backgroundDrawableRight;
                                            }
                                        } else {
                                            if (z3) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                            }
                                            qa7Var.k = od2Var.W2();
                                            qa7Var.l = od2Var.V2();
                                            backgroundDrawableLeft = od2Var.getBackgroundDrawableLeft() + od2Var.getLeft();
                                            backgroundDrawableRight = od2Var.getBackgroundDrawableRight() + od2Var.getLeft();
                                            int backgroundDrawableTop2 = od2Var.getBackgroundDrawableTop() + od2Var.getPaddingTop() + od2Var.getTop();
                                            int backgroundDrawableBottom2 = od2Var.getBackgroundDrawableBottom() + od2Var.getPaddingTop() + od2Var.getTop();
                                            if ((od2Var.getCurrentPosition().l & 4) == 0) {
                                            }
                                            i5 = backgroundDrawableTop2;
                                            if ((od2Var.getCurrentPosition().l & 8) == 0) {
                                            }
                                            i6 = backgroundDrawableBottom2;
                                            if (od2Var.Ya) {
                                            }
                                            i7 = qa7Var.b;
                                            if (i7 != 0) {
                                            }
                                            qa7Var.b = i5;
                                            i8 = qa7Var.d;
                                            if (i8 != 0) {
                                            }
                                            qa7Var.d = i6;
                                            i9 = qa7Var.a;
                                            if (i9 != 0) {
                                            }
                                            qa7Var.a = backgroundDrawableLeft;
                                            i10 = qa7Var.c;
                                            if (i10 != 0) {
                                            }
                                            qa7Var.c = backgroundDrawableRight;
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
                            ra7 ra7Var2 = (ra7) arrayList3.get(i19);
                            if (ra7Var2 == null) {
                                qb7Var = qb7Var2;
                                i2 = i16;
                                arrayList = arrayList3;
                                ovVar = ovVar3;
                                i3 = i19;
                                i4 = childCount;
                            } else {
                                qa7 qa7Var2 = ra7Var2.m;
                                float Y1 = qa7Var2.m.Y1(z2);
                                float f2 = qa7Var2.a + Y1 + qa7Var2.e;
                                float f3 = qa7Var2.b + qa7Var2.f;
                                float f4 = qa7Var2.c + Y1 + qa7Var2.g;
                                float f5 = qa7Var2.d + qa7Var2.h;
                                if (!qa7Var2.j) {
                                    f3 += qa7Var2.m.getTranslationY();
                                    f5 += qa7Var2.m.getTranslationY();
                                }
                                if (f3 < (-nm.M(20.0f))) {
                                    f3 = -nm.M(20.0f);
                                }
                                float f6 = f3;
                                if (f5 > nm.M(20.0f) + ovVar3.getMeasuredHeight()) {
                                    f5 = nm.M(20.0f) + ovVar3.getMeasuredHeight();
                                }
                                boolean z4 = (qa7Var2.m.getScaleX() == 1.0f && qa7Var2.m.getScaleY() == 1.0f) ? false : true;
                                if (z4) {
                                    canvas.save();
                                    qb7Var = qb7Var2;
                                    i = childCount;
                                    i2 = i16;
                                    canvas.scale(qa7Var2.m.getScaleX(), qa7Var2.m.getScaleY(), mq1.x(f4, f2, 2.0f, f2), mq1.x(f5, f6, 2.0f, f6));
                                } else {
                                    qb7Var = qb7Var2;
                                    i = childCount;
                                    i2 = i16;
                                }
                                arrayList = arrayList3;
                                float f7 = f5;
                                i3 = i19;
                                i4 = i;
                                ovVar = ovVar3;
                                qa7Var2.m.L0(canvas, (int) f2, (int) f6, (int) f4, (int) f5, qa7Var2.k, qa7Var2.l, false, 0);
                                qa7Var2.m = null;
                                qa7Var2.o = ra7Var2.c;
                                if (z4) {
                                    canvas.restore();
                                    for (int i20 = 0; i20 < i4; i20++) {
                                        View childAt5 = ovVar.getChildAt(i20);
                                        if (childAt5 instanceof od2) {
                                            od2 od2Var2 = (od2) childAt5;
                                            if (od2Var2.getCurrentMessagesGroup() == ra7Var2) {
                                                int left = od2Var2.getLeft();
                                                int top = od2Var2.getTop();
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
                            qb7Var2 = qb7Var;
                        }
                    }
                    i16++;
                    childCount = childCount;
                    qb7Var2 = qb7Var2;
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

    @Override // kf9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ie ieVar;
        kg9 N;
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    a62 a62Var = (a62) obj;
                    if (motionEvent.getY() < a62Var.N0 && (ieVar = a62Var.h0) != null && ieVar.getVisibility() == 0 && (N = N(0)) != null) {
                        if (motionEvent.getY() >= nm.M(32.0f) + Math.max(0, N.a.getTop())) {
                        }
                    }
                }
                break;
            case 22:
                if (!((cz4) obj).O) {
                    break;
                }
                break;
            case 23:
                b25 b25Var = (b25) obj;
                if (motionEvent.getActionMasked() == 0) {
                    b25Var.Q1 = motionEvent.getY() < ((float) (b25Var.B0() + b25Var.O1));
                    ValueAnimator valueAnimator = b25Var.S1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                }
                break;
            case 27:
                if (!((qd8) obj).j0) {
                    break;
                }
                break;
            case 28:
                if (motionEvent.getActionMasked() != 0 || motionEvent.getY() >= ((qj6) obj).e0) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01cd  */
    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        od2 od2Var;
        ImageReceiver avatarImage;
        boolean z;
        int y;
        int b;
        byte b2 = this.i3;
        Object obj = this.j3;
        switch (b2) {
            case 5:
                jh1 jh1Var = (jh1) obj;
                if (view instanceof wd2) {
                    canvas.save();
                    canvas.translate(view.getX(), view.getY());
                    ((wd2) view).a(canvas);
                    canvas.restore();
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if ((view instanceof od2) && (avatarImage = (od2Var = (od2) view).getAvatarImage()) != null) {
                    if (!od2Var.getMessageObject().Z) {
                        jh1Var.w.getClass();
                        if (RecyclerView.U(od2Var) != -1) {
                            z = true;
                            if (!od2Var.getMessageObject().Z) {
                                avatarImage.t0(false, false);
                                break;
                            } else {
                                int y2 = (int) view.getY();
                                if (od2Var.l() && (b = jh1Var.w.W(view).b()) >= 0) {
                                    if (jh1Var.w.N(b + 1) != null) {
                                        avatarImage.t0(false, false);
                                        break;
                                    }
                                }
                                float checkBoxTranslation = od2Var.getCheckBoxTranslation() + od2Var.getSlidingOffsetX();
                                int layoutHeight = od2Var.getLayoutHeight() + ((int) view.getY());
                                int measuredHeight = jh1Var.w.getMeasuredHeight() - jh1Var.w.getPaddingBottom();
                                if (layoutHeight > measuredHeight) {
                                    layoutHeight = measuredHeight;
                                }
                                if (od2Var.f() && (r2 = jh1Var.w.W(view).b()) >= 0) {
                                    int i = 0;
                                    while (i < 20) {
                                        i++;
                                        int b3 = b3 - 1;
                                        kg9 N = jh1Var.w.N(b3);
                                        if (N != null) {
                                            View view2 = N.a;
                                            int top = view2.getTop();
                                            if (view2 instanceof od2) {
                                                od2Var = (od2) view2;
                                                if (od2Var.f()) {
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
                                if (!od2Var.l() && layoutHeight > (y = (int) (od2Var.getY() + od2Var.getMeasuredHeight()))) {
                                    layoutHeight = y;
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                    canvas.translate(checkBoxTranslation, 0.0f);
                                }
                                if (od2Var.getCurrentMessagesGroup() != null && od2Var.getCurrentMessagesGroup().m.j) {
                                    layoutHeight = (int) (layoutHeight - od2Var.getTranslationY());
                                }
                                if (z) {
                                    avatarImage.P0 = layoutHeight - nm.M(44.0f);
                                }
                                if (od2Var.a()) {
                                    avatarImage.setAlpha(od2Var.getAlpha());
                                    canvas.scale(od2Var.getScaleX(), od2Var.getScaleY(), od2Var.getPivotX() + od2Var.getX(), od2Var.getY() + (od2Var.getHeight() >> 1));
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
                    if (!od2Var.getMessageObject().Z) {
                    }
                }
                break;
            case 19:
                if (getAdapter() != ((ul4) obj).b0 || W(view).f != 1) {
                    break;
                }
                break;
            case 24:
                qg5 qg5Var = (qg5) view;
                mg5 mg5Var = (mg5) obj;
                qx qxVar = mg5Var.I1;
                we5 we5Var = mg5Var.S3;
                if (we5Var.r == null && !mg5Var.C4.k()) {
                    qg5Var.setAlpha(1.0f);
                    qg5Var.setTranslationX(0.0f);
                    qg5Var.setTranslationY(0.0f);
                }
                ov ovVar = mg5Var.d4;
                qg5Var.getClass();
                ovVar.getClass();
                if (RecyclerView.U(qg5Var) != -1 || qg5Var.getRenderer() == null) {
                    if (qg5Var.getTranslationY() != 0.0f && qg5Var.getRenderer() != null && qg5Var.getRenderer().c != null) {
                        float top2 = qxVar.getTop() - getTop();
                        float measuredHeight2 = qxVar.getMeasuredHeight() + top2;
                        float f = we5Var.c;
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
                if (!(view instanceof od2)) {
                    break;
                } else {
                    od2 od2Var2 = (od2) view;
                    boolean drawChild3 = super.drawChild(canvas, view, j);
                    od2Var2.T0(canvas);
                    canvas.save();
                    canvas.translate(od2Var2.getX(), od2Var2.getY());
                    canvas.save();
                    canvas.scale(od2Var2.getScaleX(), od2Var2.getScaleY(), od2Var2.getPivotX(), od2Var2.getPivotY());
                    od2Var2.e1(canvas, true);
                    od2Var2.h3(true);
                    od2Var2.i1(canvas);
                    if (od2Var2.getCurrentMessagesGroup() == null || ((od2Var2.getCurrentPosition() != null && (((od2Var2.getCurrentPosition().l & od2Var2.z()) != 0 && (od2Var2.getCurrentPosition().l & 1) != 0) || (od2Var2.getCurrentMessagesGroup() != null && od2Var2.getCurrentMessagesGroup().i))) || od2Var2.getTransitionParams().x0)) {
                        od2Var2.R0(od2Var2.getAlpha(), canvas, false);
                        od2Var2.s1(canvas, od2Var2.getAlpha(), null);
                        od2Var2.W0(canvas, od2Var2.getAlpha());
                    }
                    if (od2Var2.getCurrentMessagesGroup() != null || od2Var2.getTransitionParams().x0) {
                        od2Var2.j1(canvas, od2Var2.getAlpha());
                    }
                    if ((od2Var2.getCurrentPosition() != null && od2Var2.getCurrentPosition().h) || od2Var2.getTransitionParams().x0) {
                        od2Var2.C1(od2Var2.getAlpha(), canvas, true);
                    }
                    od2Var2.l1(canvas);
                    canvas.restore();
                    od2Var2.getTransitionParams().d();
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
                View view = ((uh2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 27:
                super.invalidate();
                ((qd8) obj).invalidate();
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.i3) {
            case 6:
                super.onAttachedToWindow();
                kj7 kj7Var = ((yv1) this.j3).f4;
                if (kj7Var != null) {
                    yv7.f(kj7Var.r).b(kj7Var, yv7.G5);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.i3) {
            case 6:
                super.onDetachedFromWindow();
                kj7 kj7Var = ((yv1) this.j3).f4;
                if (kj7Var != null) {
                    nm.r(kj7Var.I);
                    yv7.f(kj7Var.r).n(kj7Var, yv7.G5);
                    break;
                }
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((t32) obj).d.i3.b[0] - nm.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((o72) obj).b0 == null) {
                    break;
                }
                break;
            case 12:
                if (!((lf2) obj).L) {
                    break;
                }
                break;
            case 15:
                e04 e04Var = (e04) obj;
                boolean h = my2.e().h(motionEvent, e04Var.b, e04Var.f, this.r2);
                if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                    break;
                }
                break;
            case 16:
                if (getParent() != null && getParent().getParent() != null) {
                    getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1) || canScrollHorizontally(1));
                    ((t54) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                break;
            case 22:
                if (!((cz4) obj).O) {
                    break;
                }
                break;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        xa7 xa7Var;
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
                jh1 jh1Var = (jh1) obj;
                if (jh1Var.w != null && jh1Var.y != null && (i5 = jh1Var.R0) >= 0) {
                    if (jh1Var.Q0 != 0) {
                        while (true) {
                            hh1 hh1Var = jh1Var.I;
                            if (i6 < hh1Var.d) {
                                if (i6 < hh1Var.f || i6 >= hh1Var.h) {
                                    xa7Var = null;
                                } else {
                                    ArrayList arrayList = hh1Var.n.t0;
                                    xa7Var = (xa7) arrayList.get((arrayList.size() - (i6 - hh1Var.f)) - 1);
                                }
                                if (xa7Var == null || xa7Var.T != jh1Var.Q0) {
                                    i6++;
                                } else {
                                    i5 = i6;
                                }
                            }
                        }
                    }
                    jh1Var.y.h1(i5, jh1Var.S0, true);
                    jh1Var.R0 = -1;
                    jh1Var.Q0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.s0().s();
                break;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                a62 a62Var = (a62) obj;
                a62Var.A0();
                a62Var.x0();
                break;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                b25 b25Var = (b25) obj;
                ValueAnimator valueAnimator = b25Var.J1;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    G1();
                }
                b25Var.G0();
                break;
            case 29:
                qb7 qb7Var = (qb7) obj;
                int i7 = qb7Var.a;
                if (qb7Var.O) {
                    if (i7 != 0) {
                        B0(0);
                    }
                    qb7Var.O = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                qb7Var.j();
                ov ovVar = qb7Var.f;
                if (qb7Var.b0) {
                    if (ovVar.computeVerticalScrollRange() > ovVar.computeVerticalScrollExtent()) {
                        qb7Var.postDelayed(new ib7(qb7Var, objArr == true ? 1 : 0), 0L);
                    }
                    qb7Var.b0 = false;
                }
                if (qb7Var.R && i7 == 0) {
                    int i8 = qb7Var.P;
                    int i9 = qb7Var.Q;
                    qb7Var.R = false;
                    post(new mu((Object) this, i8, i9, (byte) 11));
                    break;
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.View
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

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.i3) {
            case 23:
                super.onSizeChanged(i, i2, i3, i4);
                for (int i5 = 0; i5 < getChildCount(); i5++) {
                    if (getChildAt(i5) instanceof x15) {
                        getChildAt(i5).forceLayout();
                    }
                }
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((t32) obj).d.i3.b[0] - nm.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((o72) obj).b0 == null) {
                    break;
                }
                break;
            case 12:
                if (!((lf2) obj).L) {
                    break;
                }
                break;
            case 21:
                byte b2 = 3;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    nm.i3(new zk4(this, b2), 250L);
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
                    ((qb7) this.j3).e.U();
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
                o72 o72Var = (o72) obj;
                o72Var.invalidate();
                o72Var.d.q1(o72Var, i);
                n72 n72Var = o72Var.P;
                boolean z = true;
                int i2 = 0;
                boolean z2 = n72Var.y == null;
                if (z2) {
                    n72Var.y = n72Var.d();
                } else {
                    boolean[] d = n72Var.d();
                    if (d.length == n72Var.y.length) {
                        while (true) {
                            if (i2 >= d.length) {
                                z = z2;
                            } else if (d[i2] == n72Var.y[i2]) {
                                i2++;
                            }
                        }
                    }
                    z2 = z;
                }
                if (z2) {
                    n72Var.invalidate();
                    break;
                }
                break;
            case 11:
                break;
            case 29:
                ((qb7) obj).e.F();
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

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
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
                if (!((wl4) obj).r1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 26:
                if (!((y26) obj).s1) {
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
                ((bl4) this.j3).invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    private final void I1(int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ov(Object obj, Context context, wie wieVar, byte b) {
        super(context, wieVar);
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
