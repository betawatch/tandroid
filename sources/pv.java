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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pv extends rb9 {
    public final /* synthetic */ byte i3;
    public final /* synthetic */ Object j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv(w34 w34Var, Context context, u34 u34Var) {
        super(context, null);
        this.i3 = (byte) 16;
        this.j3 = w34Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(pm.M(4.0f));
        bwe.l(this, 20, ave.c6, this.r2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        nt ntVar = new nt((byte) 6);
        ntVar.i1(0);
        setLayoutManager(ntVar);
        setAdapter(u34Var);
    }

    @Override // rb9
    public final boolean C1(View view) {
        switch (this.i3) {
            case 21:
                return !(view instanceof nj4) || ((nj4) view).getDraggingProgress() <= 0.0f;
            default:
                return super.C1(view);
        }
    }

    @Override // rb9
    public final boolean L0(float f) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 8:
                s12 s12Var = ((f32) obj).d;
                return f >= ((float) ((pm.M(30.0f) + s12Var.i3.b[0]) + (!s12Var.o1 ? s12Var.W.c : 0)));
            case 11:
                s12 s12Var2 = ((n72) obj).d;
                return f >= ((float) ((pm.M(30.0f) + s12Var2.i3.b[0]) + (!s12Var2.o1 ? s12Var2.W.c : 0)));
            default:
                return super.L0(f);
        }
    }

    @Override // rb9
    public final boolean M0(View view) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 3:
                return view != ((h81) obj).a0;
            case 18:
                qi4 qi4Var = (qi4) obj;
                return qi4Var.isEnabled() && qi4Var.N.c();
            default:
                return super.M0(view);
        }
    }

    @Override // rb9
    public final boolean O0(View view, float f, float f2) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 2:
                return ((sz0) obj).z0(view, f, f2);
            case 18:
                if (((qi4) obj).n) {
                    int M = pm.M(6.0f);
                    RectF rectF = ((oi4) view).f;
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

    @Override // rb9
    public final Integer d1(int i) {
        int i2;
        byte b = this.i3;
        Object obj = this.j3;
        wue wueVar = this.r2;
        switch (b) {
            case 14:
                i2 = ((DataSettingsActivity) obj).resetDownloadRow;
                return i == i2 ? Integer.valueOf(ave.q1(0.1f, ave.u0(ave.j7, wueVar))) : Integer.valueOf(ave.u0(ave.c6, wueVar));
            case 17:
                ArrayList arrayList = ((yh4) obj).T;
                th4 th4Var = (i < 0 || i >= arrayList.size()) ? null : (th4) arrayList.get(i);
                return (th4Var == null || !th4Var.l) ? Integer.valueOf(ave.u0(ave.c6, wueVar)) : Integer.valueOf(ave.q1(0.12f, ave.u0(ave.j7, wueVar)));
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
    @Override // rb9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        yc6 yc6Var;
        s87 s87Var;
        int i;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        pv pvVar;
        u77 currentMessagesGroup;
        int backgroundDrawableLeft;
        int backgroundDrawableRight;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        u77 currentMessagesGroup2;
        byte b = this.i3;
        float f = 0.0f;
        boolean z = false;
        boolean z2 = true;
        Object obj = this.j3;
        switch (b) {
            case 1:
                sx1 sx1Var = (sx1) obj;
                pv pvVar2 = sx1Var.c;
                if (pvVar2.getLayoutManager() != null && pvVar2.getAdapter() != null && pvVar2.getAdapter().b() != 0) {
                    float M = sx1Var.h - pm.M(8.0f);
                    sx1Var.e = M - pm.M(16.0f);
                    cn0 cn0Var = sx1Var.r;
                    if (cn0Var != null) {
                        cn0Var.draw(canvas);
                    }
                    RectF rectF = pm.P;
                    rectF.set((getMeasuredWidth() / 2.0f) - pm.M(12.0f), M - pm.M(4.0f), (getMeasuredWidth() / 2.0f) + pm.M(12.0f), M);
                    canvas.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), sx1Var.d);
                    super.dispatchDraw(canvas);
                    break;
                } else {
                    super.dispatchDraw(canvas);
                    break;
                }
            case 4:
                super.dispatchDraw(canvas);
                ((q91) obj).J = false;
                break;
            case 19:
                if (getAdapter() == ((hj4) obj).b0) {
                    for (int i11 = 0; i11 < getChildCount(); i11++) {
                        if (W(getChildAt(i11)).f == 1) {
                            canvas.save();
                            canvas.translate(getChildAt(i11).getX(), (getChildAt(i11).getY() - getChildAt(i11).getMeasuredHeight()) + pm.M(2.0f));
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
                zf5 zf5Var = (zf5) obj;
                if (zf5Var.D0 != null && zf5Var.E0 >= 1.0f) {
                    canvas.save();
                    int measuredHeight = zf5Var.D0.getMeasuredHeight();
                    aVar = ((e) zf5Var).actionBar;
                    canvas.translate(0.0f, -(measuredHeight - aVar.getMeasuredHeight()));
                    zf5Var.D0.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            case 27:
                ra8 ra8Var = (ra8) obj;
                int i12 = -1;
                if (!ra8Var.j0) {
                    int i13 = 0;
                    while (true) {
                        if (i13 < getChildCount()) {
                            View childAt = getChildAt(i13);
                            if (!(childAt instanceof tc6) || (yc6Var = ((tc6) childAt).O) == null) {
                                i13++;
                            } else {
                                i12 = yc6Var.a;
                            }
                        }
                    }
                }
                if (i12 > ra8Var.J) {
                    ra8Var.J = i12;
                    ln2 ln2Var = ra8Var.m0.B1;
                    if (ln2Var != null) {
                        ln2Var.setCount(ra8Var.getUnreadMessagesCount());
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 28:
                vg6 vg6Var = (vg6) obj;
                RectF rectF2 = vg6Var.d0;
                if (vg6Var.c0 != null) {
                    int M2 = pm.M(12.0f);
                    vg6Var.c0.setBounds(-M2, vg6Var.e0 - M2, getWidth() + M2, getHeight() + M2);
                    vg6Var.c0.draw(canvas);
                    byte b2 = vg6Var.Q0;
                    if (b2 == 0 || b2 == 1) {
                        int M3 = pm.M(36.0f);
                        rectF2.set((getWidth() - M3) / 2.0f, pm.M(10.0f) + vg6Var.e0, (getWidth() + M3) / 2.0f, pm.M(4.0f) + r7);
                        ave.q0.setColor(vg6Var.getThemedColor(ave.rj));
                        canvas.drawRoundRect(rectF2, pm.M(2.0f), pm.M(2.0f), ave.q0);
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 29:
                s87 s87Var2 = (s87) obj;
                ca1 ca1Var = s87Var2.b;
                for (int i14 = 0; i14 < getChildCount(); i14++) {
                    View childAt2 = getChildAt(i14);
                    if (childAt2 instanceof hc2) {
                        ((hc2) childAt2).R3(ca1Var.getMeasuredWidth(), ca1Var.getBackgroundSizeY());
                    }
                }
                int childCount = getChildCount();
                u77 u77Var = null;
                for (int i15 = 0; i15 < childCount; i15++) {
                    View childAt3 = getChildAt(i15);
                    if ((childAt3 instanceof hc2) && ((currentMessagesGroup2 = ((hc2) childAt3).getCurrentMessagesGroup()) == null || currentMessagesGroup2 != u77Var)) {
                        u77Var = currentMessagesGroup2;
                    }
                }
                int i16 = 0;
                while (i16 < 3) {
                    y87 y87Var = s87Var2.g0;
                    ArrayList arrayList2 = y87Var.I;
                    pv pvVar3 = s87Var2.f;
                    y87Var.I.clear();
                    int i17 = 2;
                    if (i16 != 2 || pvVar3.Z1) {
                        int i18 = z ? 1 : 0;
                        ?? r15 = z;
                        while (i18 < childCount) {
                            View childAt4 = pvVar3.getChildAt(i18);
                            if (childAt4 instanceof hc2) {
                                hc2 hc2Var = (hc2) childAt4;
                                if (childAt4.getY() <= pvVar3.getHeight() && childAt4.getY() + childAt4.getHeight() >= f && (currentMessagesGroup = hc2Var.getCurrentMessagesGroup()) != null) {
                                    t77 t77Var = currentMessagesGroup.m;
                                    if ((i16 != 0 || currentMessagesGroup.d.size() != z2) && ((i16 != z2 || t77Var.i) && ((i16 != 0 || !hc2Var.getMessageObject().Z) && (i16 != z2 || hc2Var.getMessageObject().Z)))) {
                                        boolean z3 = hc2Var.lb;
                                        if (i16 == i17) {
                                            if (!z3) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                                t77Var.a = r15;
                                                t77Var.b = r15;
                                                t77Var.c = r15;
                                                t77Var.d = r15;
                                                t77Var.l = r15;
                                                t77Var.k = r15;
                                                t77Var.m = hc2Var;
                                                arrayList2.add(currentMessagesGroup);
                                            }
                                            t77Var.k = hc2Var.Y2();
                                            t77Var.l = hc2Var.X2();
                                            backgroundDrawableLeft = hc2Var.getBackgroundDrawableLeft() + hc2Var.getLeft();
                                            backgroundDrawableRight = hc2Var.getBackgroundDrawableRight() + hc2Var.getLeft();
                                            int backgroundDrawableTop = hc2Var.getBackgroundDrawableTop() + hc2Var.getPaddingTop() + hc2Var.getTop();
                                            int backgroundDrawableBottom = hc2Var.getBackgroundDrawableBottom() + hc2Var.getPaddingTop() + hc2Var.getTop();
                                            if ((hc2Var.getCurrentPosition().l & 4) == 0) {
                                                backgroundDrawableTop -= pm.M(10.0f);
                                            }
                                            i5 = backgroundDrawableTop;
                                            if ((hc2Var.getCurrentPosition().l & 8) == 0) {
                                                backgroundDrawableBottom = pm.M(10.0f) + backgroundDrawableBottom;
                                            }
                                            i6 = backgroundDrawableBottom;
                                            if (hc2Var.lb) {
                                                t77Var.m = hc2Var;
                                            }
                                            i7 = t77Var.b;
                                            if (i7 != 0 || i5 < i7) {
                                                t77Var.b = i5;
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
                                            if (z3) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                            }
                                            t77Var.k = hc2Var.Y2();
                                            t77Var.l = hc2Var.X2();
                                            backgroundDrawableLeft = hc2Var.getBackgroundDrawableLeft() + hc2Var.getLeft();
                                            backgroundDrawableRight = hc2Var.getBackgroundDrawableRight() + hc2Var.getLeft();
                                            int backgroundDrawableTop2 = hc2Var.getBackgroundDrawableTop() + hc2Var.getPaddingTop() + hc2Var.getTop();
                                            int backgroundDrawableBottom2 = hc2Var.getBackgroundDrawableBottom() + hc2Var.getPaddingTop() + hc2Var.getTop();
                                            if ((hc2Var.getCurrentPosition().l & 4) == 0) {
                                            }
                                            i5 = backgroundDrawableTop2;
                                            if ((hc2Var.getCurrentPosition().l & 8) == 0) {
                                            }
                                            i6 = backgroundDrawableBottom2;
                                            if (hc2Var.lb) {
                                            }
                                            i7 = t77Var.b;
                                            if (i7 != 0) {
                                            }
                                            t77Var.b = i5;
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
                            i18++;
                            i17 = 2;
                            f = 0.0f;
                            r15 = 0;
                        }
                        int i19 = 0;
                        ArrayList arrayList3 = arrayList2;
                        while (i19 < arrayList3.size()) {
                            u77 u77Var2 = (u77) arrayList3.get(i19);
                            if (u77Var2 == null) {
                                s87Var = s87Var2;
                                i2 = i16;
                                arrayList = arrayList3;
                                pvVar = pvVar3;
                                i3 = i19;
                                i4 = childCount;
                            } else {
                                t77 t77Var2 = u77Var2.m;
                                float a2 = t77Var2.m.a2(z2);
                                float f2 = t77Var2.a + a2 + t77Var2.e;
                                float f3 = t77Var2.b + t77Var2.f;
                                float f4 = t77Var2.c + a2 + t77Var2.g;
                                float f5 = t77Var2.d + t77Var2.h;
                                if (!t77Var2.j) {
                                    f3 += t77Var2.m.getTranslationY();
                                    f5 += t77Var2.m.getTranslationY();
                                }
                                if (f3 < (-pm.M(20.0f))) {
                                    f3 = -pm.M(20.0f);
                                }
                                float f6 = f3;
                                if (f5 > pm.M(20.0f) + pvVar3.getMeasuredHeight()) {
                                    f5 = pm.M(20.0f) + pvVar3.getMeasuredHeight();
                                }
                                boolean z4 = (t77Var2.m.getScaleX() == 1.0f && t77Var2.m.getScaleY() == 1.0f) ? false : true;
                                if (z4) {
                                    canvas.save();
                                    s87Var = s87Var2;
                                    i = childCount;
                                    i2 = i16;
                                    canvas.scale(t77Var2.m.getScaleX(), t77Var2.m.getScaleY(), vp1.x(f4, f2, 2.0f, f2), vp1.x(f5, f6, 2.0f, f6));
                                } else {
                                    s87Var = s87Var2;
                                    i = childCount;
                                    i2 = i16;
                                }
                                arrayList = arrayList3;
                                float f7 = f5;
                                i3 = i19;
                                i4 = i;
                                pvVar = pvVar3;
                                t77Var2.m.L0(canvas, (int) f2, (int) f6, (int) f4, (int) f5, t77Var2.k, t77Var2.l, false, 0);
                                t77Var2.m = null;
                                t77Var2.o = u77Var2.c;
                                if (z4) {
                                    canvas.restore();
                                    for (int i20 = 0; i20 < i4; i20++) {
                                        View childAt5 = pvVar.getChildAt(i20);
                                        if (childAt5 instanceof hc2) {
                                            hc2 hc2Var2 = (hc2) childAt5;
                                            if (hc2Var2.getCurrentMessagesGroup() == u77Var2) {
                                                int left = hc2Var2.getLeft();
                                                int top = hc2Var2.getTop();
                                                childAt5.setPivotX(((f4 - f2) / 2.0f) + (f2 - left));
                                                childAt5.setPivotY(((f7 - f6) / 2.0f) + (f6 - top));
                                            }
                                        }
                                    }
                                }
                            }
                            childCount = i4;
                            pvVar3 = pvVar;
                            i16 = i2;
                            arrayList3 = arrayList;
                            z2 = true;
                            i19 = i3 + 1;
                            s87Var2 = s87Var;
                        }
                    }
                    i16++;
                    childCount = childCount;
                    s87Var2 = s87Var2;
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

    @Override // rb9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ke keVar;
        rc9 N;
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    x42 x42Var = (x42) obj;
                    if (motionEvent.getY() < x42Var.N0 && (keVar = x42Var.h0) != null && keVar.getVisibility() == 0 && (N = N(0)) != null) {
                        if (motionEvent.getY() >= pm.M(32.0f) + Math.max(0, N.a.getTop())) {
                        }
                    }
                }
                break;
            case 22:
                if (!((nw4) obj).O) {
                    break;
                }
                break;
            case 23:
                nz4 nz4Var = (nz4) obj;
                if (motionEvent.getActionMasked() == 0) {
                    nz4Var.Q1 = motionEvent.getY() < ((float) (nz4Var.A0() + nz4Var.O1));
                    ValueAnimator valueAnimator = nz4Var.S1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                }
                break;
            case 27:
                if (!((ra8) obj).j0) {
                    break;
                }
                break;
            case 28:
                if (motionEvent.getActionMasked() != 0 || motionEvent.getY() >= ((vg6) obj).e0) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01cd  */
    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        hc2 hc2Var;
        ImageReceiver avatarImage;
        boolean z;
        int y;
        int b;
        byte b2 = this.i3;
        Object obj = this.j3;
        switch (b2) {
            case 5:
                vg1 vg1Var = (vg1) obj;
                if (view instanceof oc2) {
                    canvas.save();
                    canvas.translate(view.getX(), view.getY());
                    ((oc2) view).a(canvas);
                    canvas.restore();
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if ((view instanceof hc2) && (avatarImage = (hc2Var = (hc2) view).getAvatarImage()) != null) {
                    if (!hc2Var.getMessageObject().Z) {
                        vg1Var.w.getClass();
                        if (RecyclerView.U(hc2Var) != -1) {
                            z = true;
                            if (!hc2Var.getMessageObject().Z) {
                                avatarImage.t0(false, false);
                                break;
                            } else {
                                int y2 = (int) view.getY();
                                if (hc2Var.k() && (b = vg1Var.w.W(view).b()) >= 0) {
                                    if (vg1Var.w.N(b + 1) != null) {
                                        avatarImage.t0(false, false);
                                        break;
                                    }
                                }
                                float checkBoxTranslation = hc2Var.getCheckBoxTranslation() + hc2Var.getSlidingOffsetX();
                                int layoutHeight = hc2Var.getLayoutHeight() + ((int) view.getY());
                                int measuredHeight = vg1Var.w.getMeasuredHeight() - vg1Var.w.getPaddingBottom();
                                if (layoutHeight > measuredHeight) {
                                    layoutHeight = measuredHeight;
                                }
                                if (hc2Var.e() && (r2 = vg1Var.w.W(view).b()) >= 0) {
                                    int i = 0;
                                    while (i < 20) {
                                        i++;
                                        int b3 = b3 - 1;
                                        rc9 N = vg1Var.w.N(b3);
                                        if (N != null) {
                                            View view2 = N.a;
                                            int top = view2.getTop();
                                            if (view2 instanceof hc2) {
                                                hc2Var = (hc2) view2;
                                                if (hc2Var.e()) {
                                                    y2 = top;
                                                }
                                            }
                                            y2 = top;
                                        }
                                    }
                                }
                                if (layoutHeight - pm.M(48.0f) < y2) {
                                    layoutHeight = pm.M(48.0f) + y2;
                                }
                                if (!hc2Var.k() && layoutHeight > (y = (int) (hc2Var.getY() + hc2Var.getMeasuredHeight()))) {
                                    layoutHeight = y;
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                    canvas.translate(checkBoxTranslation, 0.0f);
                                }
                                if (hc2Var.getCurrentMessagesGroup() != null && hc2Var.getCurrentMessagesGroup().m.j) {
                                    layoutHeight = (int) (layoutHeight - hc2Var.getTranslationY());
                                }
                                if (z) {
                                    avatarImage.P0 = layoutHeight - pm.M(44.0f);
                                }
                                if (hc2Var.a()) {
                                    avatarImage.setAlpha(hc2Var.getAlpha());
                                    canvas.scale(hc2Var.getScaleX(), hc2Var.getScaleY(), hc2Var.getPivotX() + hc2Var.getX(), hc2Var.getY() + (hc2Var.getHeight() >> 1));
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
                    if (!hc2Var.getMessageObject().Z) {
                    }
                }
                break;
            case 19:
                if (getAdapter() != ((hj4) obj).b0 || W(view).f != 1) {
                    break;
                }
                break;
            case 24:
                vd5 vd5Var = (vd5) view;
                rd5 rd5Var = (rd5) obj;
                mx mxVar = rd5Var.I1;
                dc5 dc5Var = rd5Var.S3;
                if (dc5Var.r == null && !rd5Var.C4.k()) {
                    vd5Var.setAlpha(1.0f);
                    vd5Var.setTranslationX(0.0f);
                    vd5Var.setTranslationY(0.0f);
                }
                pv pvVar = rd5Var.d4;
                vd5Var.getClass();
                pvVar.getClass();
                if (RecyclerView.U(vd5Var) != -1 || vd5Var.getRenderer() == null) {
                    if (vd5Var.getTranslationY() != 0.0f && vd5Var.getRenderer() != null && vd5Var.getRenderer().c != null) {
                        float top2 = mxVar.getTop() - getTop();
                        float measuredHeight2 = mxVar.getMeasuredHeight() + top2;
                        float f = dc5Var.c;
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
                if (!(view instanceof hc2)) {
                    break;
                } else {
                    hc2 hc2Var2 = (hc2) view;
                    boolean drawChild3 = super.drawChild(canvas, view, j);
                    hc2Var2.T0(canvas);
                    canvas.save();
                    canvas.translate(hc2Var2.getX(), hc2Var2.getY());
                    canvas.save();
                    canvas.scale(hc2Var2.getScaleX(), hc2Var2.getScaleY(), hc2Var2.getPivotX(), hc2Var2.getPivotY());
                    hc2Var2.e1(canvas, true);
                    hc2Var2.j3(true);
                    hc2Var2.i1(canvas);
                    if (hc2Var2.getCurrentMessagesGroup() == null || ((hc2Var2.getCurrentPosition() != null && (((hc2Var2.getCurrentPosition().l & hc2Var2.y()) != 0 && (hc2Var2.getCurrentPosition().l & 1) != 0) || (hc2Var2.getCurrentMessagesGroup() != null && hc2Var2.getCurrentMessagesGroup().i))) || hc2Var2.getTransitionParams().x0)) {
                        hc2Var2.R0(hc2Var2.getAlpha(), canvas, false);
                        hc2Var2.s1(canvas, hc2Var2.getAlpha(), null);
                        hc2Var2.W0(canvas, hc2Var2.getAlpha());
                    }
                    if (hc2Var2.getCurrentMessagesGroup() != null || hc2Var2.getTransitionParams().x0) {
                        hc2Var2.j1(canvas, hc2Var2.getAlpha());
                    }
                    if ((hc2Var2.getCurrentPosition() != null && hc2Var2.getCurrentPosition().h) || hc2Var2.getTransitionParams().x0) {
                        hc2Var2.D1(hc2Var2.getAlpha(), canvas, true);
                    }
                    hc2Var2.l1(canvas);
                    canvas.restore();
                    hc2Var2.getTransitionParams().d();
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
                View view = ((ig2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 27:
                super.invalidate();
                ((ra8) obj).invalidate();
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.i3) {
            case 6:
                super.onAttachedToWindow();
                kg7 kg7Var = ((wu1) this.j3).f4;
                if (kg7Var != null) {
                    ws7.f(kg7Var.r).b(kg7Var, ws7.G5);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.i3) {
            case 6:
                super.onDetachedFromWindow();
                kg7 kg7Var = ((wu1) this.j3).f4;
                if (kg7Var != null) {
                    pm.r(kg7Var.I);
                    ws7.f(kg7Var.r).n(kg7Var, ws7.G5);
                    break;
                }
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((q22) obj).d.i3.b[0] - pm.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((k62) obj).b0 == null) {
                    break;
                }
                break;
            case 12:
                if (!((ce2) obj).L) {
                    break;
                }
                break;
            case 15:
                oy3 oy3Var = (oy3) obj;
                boolean h = zw2.e().h(motionEvent, oy3Var.b, oy3Var.f, this.r2);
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
                if (!((nw4) obj).O) {
                    break;
                }
                break;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        z77 z77Var;
        byte b = this.i3;
        int i6 = 0;
        Object[] objArr = 0;
        Object obj = this.j3;
        switch (b) {
            case 2:
                ((sz0) obj).y0();
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 5:
                vg1 vg1Var = (vg1) obj;
                if (vg1Var.w != null && vg1Var.y != null && (i5 = vg1Var.R0) >= 0) {
                    if (vg1Var.Q0 != 0) {
                        while (true) {
                            tg1 tg1Var = vg1Var.I;
                            if (i6 < tg1Var.d) {
                                if (i6 < tg1Var.f || i6 >= tg1Var.h) {
                                    z77Var = null;
                                } else {
                                    ArrayList arrayList = tg1Var.n.t0;
                                    z77Var = (z77) arrayList.get((arrayList.size() - (i6 - tg1Var.f)) - 1);
                                }
                                if (z77Var == null || z77Var.T != vg1Var.Q0) {
                                    i6++;
                                } else {
                                    i5 = i6;
                                }
                            }
                        }
                    }
                    vg1Var.y.h1(i5, vg1Var.S0, true);
                    vg1Var.R0 = -1;
                    vg1Var.Q0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.q0().s();
                break;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                x42 x42Var = (x42) obj;
                x42Var.z0();
                x42Var.w0();
                break;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                nz4 nz4Var = (nz4) obj;
                ValueAnimator valueAnimator = nz4Var.J1;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    G1();
                }
                nz4Var.F0();
                break;
            case 29:
                s87 s87Var = (s87) obj;
                int i7 = s87Var.a;
                if (s87Var.O) {
                    if (i7 != 0) {
                        B0(0);
                    }
                    s87Var.O = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                s87Var.j();
                pv pvVar = s87Var.f;
                if (s87Var.b0) {
                    if (pvVar.computeVerticalScrollRange() > pvVar.computeVerticalScrollExtent()) {
                        s87Var.postDelayed(new k87(s87Var, objArr == true ? 1 : 0), 0L);
                    }
                    s87Var.b0 = false;
                }
                if (s87Var.R && i7 == 0) {
                    int i8 = s87Var.P;
                    int i9 = s87Var.Q;
                    s87Var.R = false;
                    post(new nu((Object) this, i8, i9, (byte) 11));
                    break;
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.View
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

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.i3) {
            case 23:
                super.onSizeChanged(i, i2, i3, i4);
                for (int i5 = 0; i5 < getChildCount(); i5++) {
                    if (getChildAt(i5) instanceof jz4) {
                        getChildAt(i5).forceLayout();
                    }
                }
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.i3;
        Object obj = this.j3;
        byte b2 = 0;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((q22) obj).d.i3.b[0] - pm.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((k62) obj).b0 == null) {
                    break;
                }
                break;
            case 12:
                if (!((ce2) obj).L) {
                    break;
                }
                break;
            case 21:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    pm.i3(new lj4(this, b2), 250L);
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
                    ((s87) this.j3).e.U();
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
                k62 k62Var = (k62) obj;
                k62Var.invalidate();
                k62Var.d.q1(k62Var, i);
                j62 j62Var = k62Var.P;
                boolean z = true;
                int i2 = 0;
                boolean z2 = j62Var.y == null;
                if (z2) {
                    j62Var.y = j62Var.d();
                } else {
                    boolean[] d = j62Var.d();
                    if (d.length == j62Var.y.length) {
                        while (true) {
                            if (i2 >= d.length) {
                                z = z2;
                            } else if (d[i2] == j62Var.y[i2]) {
                                i2++;
                            }
                        }
                    }
                    z2 = z;
                }
                if (z2) {
                    j62Var.invalidate();
                    break;
                }
                break;
            case 11:
                break;
            case 29:
                ((s87) obj).e.F();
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

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 0:
                if (!((uv) obj).r) {
                    super.requestLayout();
                    break;
                }
                break;
            case 20:
                if (!((jj4) obj).r1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 26:
                if (!((oz5) obj).s1) {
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
                ((qi4) this.j3).invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    private final void I1(int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pv(Object obj, Context context, wue wueVar, byte b) {
        super(context, wueVar);
        this.i3 = b;
        this.j3 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pv(byte b, Context context, Object obj) {
        super(context, null);
        this.i3 = b;
        this.j3 = obj;
    }
}
