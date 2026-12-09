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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class cv extends hf9 {
    public final /* synthetic */ byte g3;
    public final /* synthetic */ Object h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cv(a54 a54Var, Context context, y44 y44Var) {
        super(context, null);
        this.g3 = (byte) 16;
        this.h3 = a54Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(bm.M(4.0f));
        lxb.l(this, 20, nwb.i6, this.o2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        xs xsVar = new xs((byte) 6);
        xsVar.i1(0);
        setLayoutManager(xsVar);
        setAdapter(y44Var);
    }

    @Override // hf9
    public final boolean B1(View view) {
        switch (this.g3) {
            case 21:
                return !(view instanceof qk4) || ((qk4) view).getDraggingProgress() <= 0.0f;
            default:
                return super.B1(view);
        }
    }

    @Override // hf9
    public final boolean J0(float f) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 8:
                f32 f32Var = ((s42) obj).d;
                return f >= ((float) ((bm.M(30.0f) + f32Var.f3.b[0]) + (!f32Var.l1 ? f32Var.T.c : 0)));
            case 11:
                f32 f32Var2 = ((c92) obj).d;
                return f >= ((float) ((bm.M(30.0f) + f32Var2.f3.b[0]) + (!f32Var2.l1 ? f32Var2.T.c : 0)));
            default:
                return super.J0(f);
        }
    }

    @Override // hf9
    public final boolean K0(View view) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 3:
                return view != ((i81) obj).X;
            case 18:
                rj4 rj4Var = (rj4) obj;
                return rj4Var.isEnabled() && rj4Var.K.b();
            default:
                return super.K0(view);
        }
    }

    @Override // hf9
    public final boolean M0(View view, float f, float f2) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 2:
                return ((wz0) obj).z0(view, f, f2);
            case 18:
                if (((rj4) obj).n) {
                    int M = bm.M(6.0f);
                    RectF rectF = ((pj4) view).f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        return false;
                    }
                }
                return true;
            default:
                return super.M0(view, f, f2);
        }
    }

    @Override // hf9
    public final Integer b1(int i) {
        int i2;
        byte b = this.g3;
        Object obj = this.h3;
        iwb iwbVar = this.o2;
        switch (b) {
            case 14:
                i2 = ((DataSettingsActivity) obj).resetDownloadRow;
                return i == i2 ? Integer.valueOf(nwb.r1(0.1f, nwb.w0(nwb.p7, iwbVar))) : Integer.valueOf(nwb.w0(nwb.i6, iwbVar));
            case 17:
                ArrayList arrayList = ((zi4) obj).Q;
                qi4 qi4Var = (i < 0 || i >= arrayList.size()) ? null : (qi4) arrayList.get(i);
                return (qi4Var == null || !qi4Var.l) ? Integer.valueOf(nwb.w0(nwb.i6, iwbVar)) : Integer.valueOf(nwb.r1(0.12f, nwb.w0(nwb.p7, iwbVar)));
            case 25:
                return 0;
            default:
                return super.b1(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ea  */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v8, types: [boolean, int] */
    @Override // hf9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        if6 if6Var;
        lb7 lb7Var;
        int i;
        int i2;
        ArrayList arrayList;
        int i3;
        float f;
        int i4;
        cv cvVar;
        ka7 currentMessagesGroup;
        int i5;
        int backgroundDrawableLeft;
        int backgroundDrawableRight;
        int backgroundDrawableTop;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        ka7 currentMessagesGroup2;
        View view;
        byte b = this.g3;
        float f2 = 0.0f;
        float f3 = 2.0f;
        boolean z = false;
        Object obj = this.h3;
        switch (b) {
            case 1:
                cz1 cz1Var = (cz1) obj;
                cv cvVar2 = cz1Var.c;
                if (cvVar2.getLayoutManager() != null && cvVar2.getAdapter() != null && cvVar2.getAdapter().b() != 0) {
                    float M = cz1Var.h - bm.M(8.0f);
                    cz1Var.e = M - bm.M(16.0f);
                    qm0 qm0Var = cz1Var.r;
                    if (qm0Var != null) {
                        qm0Var.draw(canvas);
                    }
                    RectF rectF = bm.P;
                    rectF.set((getMeasuredWidth() / 2.0f) - bm.M(12.0f), M - bm.M(4.0f), (getMeasuredWidth() / 2.0f) + bm.M(12.0f), M);
                    canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), cz1Var.d);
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
                if (getAdapter() == ((kk4) obj).V) {
                    for (int i11 = 0; i11 < getChildCount(); i11++) {
                        if (U(getChildAt(i11)).f == 1) {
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
                qh5 qh5Var = (qh5) obj;
                if (qh5Var.A0 != null && qh5Var.B0 >= 1.0f) {
                    canvas.save();
                    int measuredHeight = qh5Var.A0.getMeasuredHeight();
                    aVar = ((e) qh5Var).actionBar;
                    canvas.translate(0.0f, -(measuredHeight - aVar.getMeasuredHeight()));
                    qh5Var.A0.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            case 25:
                wc8 wc8Var = (wc8) obj;
                int i12 = -1;
                if (!wc8Var.g0) {
                    int i13 = 0;
                    while (true) {
                        if (i13 < getChildCount()) {
                            View childAt = getChildAt(i13);
                            if (!(childAt instanceof df6) || (if6Var = ((df6) childAt).L) == null) {
                                i13++;
                            } else {
                                i12 = if6Var.a;
                            }
                        }
                    }
                }
                if (i12 > wc8Var.G) {
                    wc8Var.G = i12;
                    cp2 cp2Var = wc8Var.j0.x1;
                    if (cp2Var != null) {
                        cp2Var.setCount(wc8Var.getUnreadMessagesCount());
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 26:
                qi6 qi6Var = (qi6) obj;
                RectF rectF2 = qi6Var.a0;
                if (qi6Var.Z != null) {
                    int M2 = bm.M(12.0f);
                    qi6Var.Z.setBounds(-M2, qi6Var.b0 - M2, getWidth() + M2, getHeight() + M2);
                    qi6Var.Z.draw(canvas);
                    byte b2 = qi6Var.N0;
                    if (b2 == 0 || b2 == 1) {
                        int M3 = bm.M(36.0f);
                        rectF2.set((getWidth() - M3) / 2.0f, bm.M(10.0f) + qi6Var.b0, (getWidth() + M3) / 2.0f, bm.M(4.0f) + r7);
                        nwb.s0.setColor(qi6Var.getThemedColor(nwb.xj));
                        canvas.drawRoundRect(rectF2, bm.M(2.0f), bm.M(2.0f), nwb.s0);
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 27:
                int i14 = 1;
                lb7 lb7Var2 = (lb7) obj;
                ha1 ha1Var = lb7Var2.b;
                for (int i15 = 0; i15 < getChildCount(); i15++) {
                    View childAt2 = getChildAt(i15);
                    if (childAt2 instanceof vd2) {
                        ((vd2) childAt2).y3(ha1Var.getMeasuredWidth(), ha1Var.getBackgroundSizeY());
                    }
                }
                int childCount = getChildCount();
                ka7 ka7Var = null;
                for (int i16 = 0; i16 < childCount; i16++) {
                    View childAt3 = getChildAt(i16);
                    if ((childAt3 instanceof vd2) && ((currentMessagesGroup2 = ((vd2) childAt3).getCurrentMessagesGroup()) == null || currentMessagesGroup2 != ka7Var)) {
                        ka7Var = currentMessagesGroup2;
                    }
                }
                int i17 = 0;
                while (i17 < 3) {
                    rb7 rb7Var = lb7Var2.d0;
                    ArrayList arrayList2 = rb7Var.F;
                    cv cvVar3 = lb7Var2.f;
                    rb7Var.F.clear();
                    int i18 = 2;
                    if (i17 != 2 || cvVar3.W1) {
                        int i19 = z ? 1 : 0;
                        ?? r15 = z;
                        while (i19 < childCount) {
                            View childAt4 = cvVar3.getChildAt(i19);
                            if (childAt4 instanceof vd2) {
                                vd2 vd2Var = (vd2) childAt4;
                                if (childAt4.getY() <= cvVar3.getHeight() && childAt4.getY() + childAt4.getHeight() >= f2 && (currentMessagesGroup = vd2Var.getCurrentMessagesGroup()) != null) {
                                    ja7 ja7Var = currentMessagesGroup.m;
                                    if (i17 == 0) {
                                        i5 = i14;
                                        if (currentMessagesGroup.d.size() == i5) {
                                        }
                                    } else {
                                        i5 = i14;
                                    }
                                    if ((i17 != i5 || ja7Var.i) && ((i17 != 0 || !vd2Var.getMessageObject().Z) && (i17 != 1 || vd2Var.getMessageObject().Z))) {
                                        boolean z2 = vd2Var.Oa;
                                        if (i17 == i18) {
                                            if (!z2) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                                ja7Var.a = r15;
                                                ja7Var.b = r15;
                                                ja7Var.c = r15;
                                                ja7Var.d = r15;
                                                ja7Var.l = r15;
                                                ja7Var.k = r15;
                                                ja7Var.m = vd2Var;
                                                arrayList2.add(currentMessagesGroup);
                                            }
                                            ja7Var.k = vd2Var.J2();
                                            ja7Var.l = vd2Var.I2();
                                            backgroundDrawableLeft = vd2Var.getBackgroundDrawableLeft() + vd2Var.getLeft();
                                            backgroundDrawableRight = vd2Var.getBackgroundDrawableRight() + vd2Var.getLeft();
                                            backgroundDrawableTop = vd2Var.getBackgroundDrawableTop() + vd2Var.getPaddingTop() + vd2Var.getTop();
                                            int backgroundDrawableBottom = vd2Var.getBackgroundDrawableBottom() + vd2Var.getPaddingTop() + vd2Var.getTop();
                                            if ((vd2Var.getCurrentPosition().l & 4) == 0) {
                                                backgroundDrawableTop -= bm.M(10.0f);
                                            }
                                            if ((vd2Var.getCurrentPosition().l & 8) == 0) {
                                                backgroundDrawableBottom = bm.M(10.0f) + backgroundDrawableBottom;
                                            }
                                            i6 = backgroundDrawableBottom;
                                            if (vd2Var.Oa) {
                                                ja7Var.m = vd2Var;
                                            }
                                            i7 = ja7Var.b;
                                            if (i7 != 0 || backgroundDrawableTop < i7) {
                                                ja7Var.b = backgroundDrawableTop;
                                            }
                                            i8 = ja7Var.d;
                                            if (i8 != 0 || i6 > i8) {
                                                ja7Var.d = i6;
                                            }
                                            i9 = ja7Var.a;
                                            if (i9 != 0 || backgroundDrawableLeft < i9) {
                                                ja7Var.a = backgroundDrawableLeft;
                                            }
                                            i10 = ja7Var.c;
                                            if (i10 != 0 || backgroundDrawableRight > i10) {
                                                ja7Var.c = backgroundDrawableRight;
                                            }
                                        } else {
                                            if (z2) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                            }
                                            ja7Var.k = vd2Var.J2();
                                            ja7Var.l = vd2Var.I2();
                                            backgroundDrawableLeft = vd2Var.getBackgroundDrawableLeft() + vd2Var.getLeft();
                                            backgroundDrawableRight = vd2Var.getBackgroundDrawableRight() + vd2Var.getLeft();
                                            backgroundDrawableTop = vd2Var.getBackgroundDrawableTop() + vd2Var.getPaddingTop() + vd2Var.getTop();
                                            int backgroundDrawableBottom2 = vd2Var.getBackgroundDrawableBottom() + vd2Var.getPaddingTop() + vd2Var.getTop();
                                            if ((vd2Var.getCurrentPosition().l & 4) == 0) {
                                            }
                                            if ((vd2Var.getCurrentPosition().l & 8) == 0) {
                                            }
                                            i6 = backgroundDrawableBottom2;
                                            if (vd2Var.Oa) {
                                            }
                                            i7 = ja7Var.b;
                                            if (i7 != 0) {
                                            }
                                            ja7Var.b = backgroundDrawableTop;
                                            i8 = ja7Var.d;
                                            if (i8 != 0) {
                                            }
                                            ja7Var.d = i6;
                                            i9 = ja7Var.a;
                                            if (i9 != 0) {
                                            }
                                            ja7Var.a = backgroundDrawableLeft;
                                            i10 = ja7Var.c;
                                            if (i10 != 0) {
                                            }
                                            ja7Var.c = backgroundDrawableRight;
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
                            ka7 ka7Var2 = (ka7) arrayList3.get(i20);
                            if (ka7Var2 == null) {
                                lb7Var = lb7Var2;
                                i2 = i17;
                                arrayList = arrayList3;
                                i3 = i20;
                                f = f3;
                                i4 = childCount;
                                cvVar = cvVar3;
                            } else {
                                ja7 ja7Var2 = ka7Var2.m;
                                float T1 = ja7Var2.m.T1(true);
                                float f4 = ja7Var2.a + T1 + ja7Var2.e;
                                float f5 = ja7Var2.b + ja7Var2.f;
                                float f6 = ja7Var2.g + ja7Var2.c + T1;
                                float f7 = ja7Var2.d + ja7Var2.h;
                                if (!ja7Var2.j) {
                                    f5 += ja7Var2.m.getTranslationY();
                                    f7 += ja7Var2.m.getTranslationY();
                                }
                                if (f5 < (-bm.M(20.0f))) {
                                    f5 = -bm.M(20.0f);
                                }
                                float f8 = f5;
                                if (f7 > bm.M(20.0f) + cvVar3.getMeasuredHeight()) {
                                    f7 = bm.M(20.0f) + cvVar3.getMeasuredHeight();
                                }
                                float f9 = f7;
                                boolean z3 = (ja7Var2.m.getScaleX() == 1.0f && ja7Var2.m.getScaleY() == 1.0f) ? false : true;
                                if (z3) {
                                    canvas.save();
                                    lb7Var = lb7Var2;
                                    i = childCount;
                                    i2 = i17;
                                    canvas.scale(ja7Var2.m.getScaleX(), ja7Var2.m.getScaleY(), nq1.y(f6, f4, f3, f4), nq1.y(f9, f8, f3, f8));
                                } else {
                                    lb7Var = lb7Var2;
                                    i = childCount;
                                    i2 = i17;
                                }
                                arrayList = arrayList3;
                                i3 = i20;
                                f = f3;
                                i4 = i;
                                cvVar = cvVar3;
                                ja7Var2.m.J0(canvas, (int) f4, (int) f8, (int) f6, (int) f9, ja7Var2.k, ja7Var2.l, false, 0);
                                ja7Var2.m = null;
                                ja7Var2.o = ka7Var2.c;
                                if (z3) {
                                    canvas.restore();
                                    for (int i21 = 0; i21 < i4; i21++) {
                                        View childAt5 = cvVar.getChildAt(i21);
                                        if (childAt5 instanceof vd2) {
                                            vd2 vd2Var2 = (vd2) childAt5;
                                            if (vd2Var2.getCurrentMessagesGroup() == ka7Var2) {
                                                int left = vd2Var2.getLeft();
                                                int top = vd2Var2.getTop();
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
                            lb7Var2 = lb7Var;
                        }
                    }
                    i17++;
                    childCount = childCount;
                    f3 = f3;
                    lb7Var2 = lb7Var2;
                    f2 = 0.0f;
                    z = false;
                    i14 = 1;
                }
                super.dispatchDraw(canvas);
                break;
            case 28:
                ac8 ac8Var = (ac8) obj;
                Paint paint = ac8Var.x;
                RectF rectF3 = ac8Var.s;
                RectF rectF4 = ac8Var.r;
                RectF rectF5 = ac8Var.n;
                ra6 ra6Var = ac8Var.b;
                if (!ac8Var.f.isEmpty()) {
                    float e = ac8Var.e.e(false, ac8Var.d);
                    double d = e;
                    int j = Utilities.j((int) Math.floor(d), r9.size() - 1, 0);
                    int j2 = Utilities.j((int) Math.ceil(d), r9.size() - 1, 0);
                    View m = ra6Var.m(j);
                    View m2 = ra6Var.m(j2);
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
                    paint.setColor(ac8Var.y);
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

    @Override // hf9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        kd kdVar;
        ig9 L;
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    l62 l62Var = (l62) obj;
                    if (motionEvent.getY() < l62Var.K0 && (kdVar = l62Var.e0) != null && kdVar.getVisibility() == 0 && (L = L(0)) != null && motionEvent.getY() >= bm.M(32.0f) + Math.max(0, L.a.getTop())) {
                    }
                }
                break;
            case 22:
                if (!((mx4) obj).L) {
                    break;
                }
                break;
            case 23:
                g05 g05Var = (g05) obj;
                if (motionEvent.getActionMasked() == 0) {
                    g05Var.J1 = motionEvent.getY() < ((float) (g05Var.H1 + g05Var.C1));
                    ValueAnimator valueAnimator = g05Var.L1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                }
                break;
            case 25:
                if (!((wc8) obj).g0) {
                    break;
                }
                break;
            case 26:
                if (motionEvent.getActionMasked() != 0 || motionEvent.getY() >= ((qi6) obj).b0) {
                    break;
                }
                break;
            case 29:
                nc9 nc9Var = (nc9) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && nc9Var.getPullingLeftProgress() > 0.95f) {
                        nc9Var.o();
                    } else if (nc9Var.C0 != 0.0f) {
                        ValueAnimator valueAnimator2 = nc9Var.z0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(nc9Var.C0, 0.0f);
                        nc9Var.z0 = ofFloat;
                        ofFloat.addUpdateListener(new f09(nc9Var, (byte) 9));
                        nc9Var.z0.setDuration(150L);
                        nc9Var.z0.start();
                    }
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0162  */
    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        vd2 vd2Var;
        ImageReceiver avatarImage;
        boolean z;
        int y;
        int b;
        byte b2 = this.g3;
        Object obj = this.h3;
        switch (b2) {
            case 5:
                hh1 hh1Var = (hh1) obj;
                if (view instanceof de2) {
                    canvas.save();
                    canvas.translate(view.getX(), view.getY());
                    ((de2) view).a(canvas);
                    canvas.restore();
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if ((view instanceof vd2) && (avatarImage = (vd2Var = (vd2) view).getAvatarImage()) != null) {
                    if (!vd2Var.getMessageObject().Z) {
                        hh1Var.w.getClass();
                        if (RecyclerView.S(vd2Var) != -1) {
                            z = true;
                            if (!vd2Var.getMessageObject().Z) {
                                avatarImage.v0(false, false);
                                break;
                            } else {
                                int y2 = (int) view.getY();
                                if (vd2Var.l() && (b = hh1Var.w.U(view).b()) >= 0) {
                                    if (hh1Var.w.L(b + 1) != null) {
                                        avatarImage.v0(false, false);
                                        break;
                                    }
                                }
                                float checkBoxTranslation = vd2Var.getCheckBoxTranslation() + vd2Var.getSlidingOffsetX();
                                int layoutHeight = vd2Var.getLayoutHeight() + ((int) view.getY());
                                int measuredHeight = hh1Var.w.getMeasuredHeight() - hh1Var.w.getPaddingBottom();
                                if (layoutHeight > measuredHeight) {
                                    layoutHeight = measuredHeight;
                                }
                                if (vd2Var.i() && (r13 = hh1Var.w.U(view).b()) >= 0) {
                                    int i = 0;
                                    while (i < 20) {
                                        i++;
                                        int b3 = b3 - 1;
                                        ig9 L = hh1Var.w.L(b3);
                                        if (L != null) {
                                            View view2 = L.a;
                                            int top = view2.getTop();
                                            if (view2 instanceof vd2) {
                                                vd2Var = (vd2) view2;
                                                if (vd2Var.i()) {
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
                                if (!vd2Var.l() && layoutHeight > (y = (int) (vd2Var.getY() + vd2Var.getMeasuredHeight()))) {
                                    layoutHeight = y;
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                    canvas.translate(checkBoxTranslation, 0.0f);
                                }
                                if (vd2Var.getCurrentMessagesGroup() != null && vd2Var.getCurrentMessagesGroup().m.j) {
                                    layoutHeight = (int) (layoutHeight - vd2Var.getTranslationY());
                                }
                                if (z) {
                                    avatarImage.M0 = layoutHeight - bm.M(44.0f);
                                }
                                if (vd2Var.a()) {
                                    avatarImage.setAlpha(vd2Var.getAlpha());
                                    canvas.scale(vd2Var.getScaleX(), vd2Var.getScaleY(), vd2Var.getPivotX() + vd2Var.getX(), vd2Var.getY() + (vd2Var.getHeight() >> 1));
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
                    if (!vd2Var.getMessageObject().Z) {
                    }
                }
                break;
            case 19:
                if (getAdapter() != ((kk4) obj).V || U(view).f != 1) {
                    break;
                }
                break;
            case 27:
                if (!(view instanceof vd2)) {
                    break;
                } else {
                    vd2 vd2Var2 = (vd2) view;
                    boolean drawChild2 = super.drawChild(canvas, view, j);
                    vd2Var2.R0(canvas);
                    canvas.save();
                    canvas.translate(vd2Var2.getX(), vd2Var2.getY());
                    canvas.save();
                    canvas.scale(vd2Var2.getScaleX(), vd2Var2.getScaleY(), vd2Var2.getPivotX(), vd2Var2.getPivotY());
                    vd2Var2.b1(canvas, true);
                    vd2Var2.T2(true);
                    vd2Var2.f1(canvas);
                    if (vd2Var2.getCurrentMessagesGroup() == null || ((vd2Var2.getCurrentPosition() != null && (((vd2Var2.getCurrentPosition().l & vd2Var2.B()) != 0 && (vd2Var2.getCurrentPosition().l & 1) != 0) || (vd2Var2.getCurrentMessagesGroup() != null && vd2Var2.getCurrentMessagesGroup().i))) || vd2Var2.getTransitionParams().x0)) {
                        vd2Var2.P0(vd2Var2.getAlpha(), canvas, false);
                        vd2Var2.p1(canvas, vd2Var2.getAlpha(), null);
                        vd2Var2.U0(canvas, vd2Var2.getAlpha());
                    }
                    if (vd2Var2.getCurrentMessagesGroup() != null || vd2Var2.getTransitionParams().x0) {
                        vd2Var2.g1(canvas, vd2Var2.getAlpha());
                    }
                    if ((vd2Var2.getCurrentPosition() != null && vd2Var2.getCurrentPosition().h) || vd2Var2.getTransitionParams().x0) {
                        vd2Var2.z1(vd2Var2.getAlpha(), canvas, true);
                    }
                    vd2Var2.i1(canvas);
                    canvas.restore();
                    vd2Var2.getTransitionParams().d();
                    canvas.restore();
                    break;
                }
                break;
            case 29:
                bd9 bd9Var = ((nc9) obj).m0;
                if (bd9Var == null || !(view instanceof lc9) || !((lc9) view).e.equals(bd9Var)) {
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
            case 13:
                super.invalidate();
                View view = ((ai2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 25:
                super.invalidate();
                ((wc8) obj).invalidate();
                break;
            case 28:
                super.invalidate();
                jb8 jb8Var = ((ac8) obj).G;
                if (jb8Var != null) {
                    jb8Var.run();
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
        switch (this.g3) {
            case 27:
                if (i == 0) {
                    ((lb7) this.h3).e.U();
                    break;
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 10:
                y72 y72Var = (y72) obj;
                y72Var.invalidate();
                y72Var.d.q1(y72Var, i);
                x72 x72Var = y72Var.M;
                boolean z = true;
                int i2 = 0;
                boolean z2 = x72Var.y == null;
                if (z2) {
                    x72Var.y = x72Var.d();
                } else {
                    boolean[] d = x72Var.d();
                    if (d.length == x72Var.y.length) {
                        while (true) {
                            if (i2 >= d.length) {
                                z = z2;
                            } else if (d[i2] == x72Var.y[i2]) {
                                i2++;
                            }
                        }
                    }
                    z2 = z;
                }
                if (z2) {
                    x72Var.invalidate();
                    break;
                }
                break;
            case 11:
                break;
            case 27:
                ((lb7) obj).e.F();
                break;
        }
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.g3) {
            case 6:
                super.onAttachedToWindow();
                bj7 bj7Var = ((kw1) this.h3).b4;
                if (bj7Var != null) {
                    dv7.f(bj7Var.r).b(bj7Var, dv7.C5);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.g3) {
            case 6:
                super.onDetachedFromWindow();
                bj7 bj7Var = ((kw1) this.h3).b4;
                if (bj7Var != null) {
                    bm.r(bj7Var.F);
                    dv7.f(bj7Var.r).n(bj7Var, dv7.C5);
                    break;
                }
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((d42) obj).d.f3.b[0] - bm.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((y72) obj).V == null) {
                    break;
                }
                break;
            case 12:
                if (!((pf2) obj).I) {
                    break;
                }
                break;
            case 15:
                vy3 vy3Var = (vy3) obj;
                boolean h = yy2.e().h(motionEvent, vy3Var.b, vy3Var.f, this.o2);
                if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                    break;
                }
                break;
            case 16:
                if (getParent() != null && getParent().getParent() != null) {
                    getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1) || canScrollHorizontally(1));
                    ((a54) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                break;
            case 22:
                if (!((mx4) obj).L) {
                    break;
                }
                break;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        pa7 pa7Var;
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
                hh1 hh1Var = (hh1) obj;
                if (hh1Var.w != null && hh1Var.y != null && (i5 = hh1Var.O0) >= 0) {
                    if (hh1Var.N0 != 0) {
                        while (true) {
                            eh1 eh1Var = hh1Var.F;
                            if (i6 < eh1Var.d) {
                                if (i6 < eh1Var.f || i6 >= eh1Var.h) {
                                    pa7Var = null;
                                } else {
                                    ArrayList arrayList = eh1Var.n.q0;
                                    pa7Var = (pa7) arrayList.get((arrayList.size() - (i6 - eh1Var.f)) - 1);
                                }
                                if (pa7Var == null || pa7Var.T != hh1Var.N0) {
                                    i6++;
                                } else {
                                    i5 = i6;
                                }
                            }
                        }
                    }
                    hh1Var.y.h1(i5, hh1Var.P0, true);
                    hh1Var.O0 = -1;
                    hh1Var.N0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.r0().s();
                break;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                l62 l62Var = (l62) obj;
                l62Var.z0();
                l62Var.w0();
                break;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                ((g05) obj).E0();
                break;
            case 27:
                lb7 lb7Var = (lb7) obj;
                int i7 = lb7Var.a;
                if (lb7Var.L) {
                    if (i7 != 0) {
                        z0(0);
                    }
                    lb7Var.L = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                lb7Var.j();
                cv cvVar = lb7Var.f;
                if (lb7Var.V) {
                    if (cvVar.computeVerticalScrollRange() > cvVar.computeVerticalScrollExtent()) {
                        lb7Var.postDelayed(new cb7(lb7Var, objArr == true ? 1 : 0), 0L);
                    }
                    lb7Var.V = false;
                }
                if (lb7Var.O && i7 == 0) {
                    int i8 = lb7Var.M;
                    int i9 = lb7Var.N;
                    lb7Var.O = false;
                    post(new zt((Object) this, i8, i9, (byte) 12));
                    break;
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.g3) {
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

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.g3) {
            case 23:
                super.onSizeChanged(i, i2, i3, i4);
                for (int i5 = 0; i5 < getChildCount(); i5++) {
                    if (getChildAt(i5) instanceof b05) {
                        getChildAt(i5).forceLayout();
                    }
                }
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.g3;
        Object obj = this.h3;
        byte b2 = 0;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((d42) obj).d.f3.b[0] - bm.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((y72) obj).V == null) {
                    break;
                }
                break;
            case 12:
                if (!((pf2) obj).I) {
                    break;
                }
                break;
            case 21:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    bm.g3(new ok4(this, b2), 250L);
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        switch (this.g3) {
            case 17:
                return false;
            default:
                return super.requestFocus(i, rect);
        }
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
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
            case 20:
                if (!((mk4) obj).o1) {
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
            case 18:
                super.setAlpha(f);
                ((rj4) this.h3).invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    private final void G1(int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cv(Object obj, Context context, iwb iwbVar, byte b) {
        super(context, iwbVar);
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
