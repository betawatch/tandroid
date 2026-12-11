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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class bv extends ye9 {
    public final /* synthetic */ byte g3;
    public final /* synthetic */ Object h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bv(y44 y44Var, Context context, w44 w44Var) {
        super(context, null);
        this.g3 = (byte) 16;
        this.h3 = y44Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(am.M(4.0f));
        hxb.l(this, 20, jwb.i6, this.o2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        xs xsVar = new xs((byte) 6);
        xsVar.i1(0);
        setLayoutManager(xsVar);
        setAdapter(w44Var);
    }

    @Override // ye9
    public final boolean B1(View view) {
        switch (this.g3) {
            case 21:
                return !(view instanceof pk4) || ((pk4) view).getDraggingProgress() <= 0.0f;
            default:
                return super.B1(view);
        }
    }

    @Override // ye9
    public final boolean J0(float f) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 8:
                b32 b32Var = ((o42) obj).d;
                return f >= ((float) ((am.M(30.0f) + b32Var.f3.b[0]) + (!b32Var.l1 ? b32Var.T.c : 0)));
            case 11:
                b32 b32Var2 = ((a92) obj).d;
                return f >= ((float) ((am.M(30.0f) + b32Var2.f3.b[0]) + (!b32Var2.l1 ? b32Var2.T.c : 0)));
            default:
                return super.J0(f);
        }
    }

    @Override // ye9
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

    @Override // ye9
    public final boolean M0(View view, float f, float f2) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 2:
                return ((wz0) obj).z0(view, f, f2);
            case 18:
                if (((rj4) obj).n) {
                    int M = am.M(6.0f);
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

    @Override // ye9
    public final Integer b1(int i) {
        int i2;
        byte b = this.g3;
        Object obj = this.h3;
        ewb ewbVar = this.o2;
        switch (b) {
            case 14:
                i2 = ((DataSettingsActivity) obj).resetDownloadRow;
                return i == i2 ? Integer.valueOf(jwb.r1(0.1f, jwb.w0(jwb.p7, ewbVar))) : Integer.valueOf(jwb.w0(jwb.i6, ewbVar));
            case 17:
                ArrayList arrayList = ((yi4) obj).Q;
                oi4 oi4Var = (i < 0 || i >= arrayList.size()) ? null : (oi4) arrayList.get(i);
                return (oi4Var == null || !oi4Var.l) ? Integer.valueOf(jwb.w0(jwb.i6, ewbVar)) : Integer.valueOf(jwb.r1(0.12f, jwb.w0(jwb.p7, ewbVar)));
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
    @Override // ye9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        hf6 hf6Var;
        ya7 ya7Var;
        int i;
        int i2;
        ArrayList arrayList;
        int i3;
        float f;
        int i4;
        bv bvVar;
        x97 currentMessagesGroup;
        int i5;
        int backgroundDrawableLeft;
        int backgroundDrawableRight;
        int backgroundDrawableTop;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        x97 currentMessagesGroup2;
        View view;
        byte b = this.g3;
        float f2 = 0.0f;
        float f3 = 2.0f;
        boolean z = false;
        Object obj = this.h3;
        switch (b) {
            case 1:
                yy1 yy1Var = (yy1) obj;
                bv bvVar2 = yy1Var.c;
                if (bvVar2.getLayoutManager() != null && bvVar2.getAdapter() != null && bvVar2.getAdapter().b() != 0) {
                    float M = yy1Var.h - am.M(8.0f);
                    yy1Var.e = M - am.M(16.0f);
                    rm0 rm0Var = yy1Var.r;
                    if (rm0Var != null) {
                        rm0Var.draw(canvas);
                    }
                    RectF rectF = am.P;
                    rectF.set((getMeasuredWidth() / 2.0f) - am.M(12.0f), M - am.M(4.0f), (getMeasuredWidth() / 2.0f) + am.M(12.0f), M);
                    canvas.drawRoundRect(rectF, am.M(4.0f), am.M(4.0f), yy1Var.d);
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
                            canvas.translate(getChildAt(i11).getX(), (getChildAt(i11).getY() - getChildAt(i11).getMeasuredHeight()) + am.M(2.0f));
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
                nc8 nc8Var = (nc8) obj;
                int i12 = -1;
                if (!nc8Var.g0) {
                    int i13 = 0;
                    while (true) {
                        if (i13 < getChildCount()) {
                            View childAt = getChildAt(i13);
                            if (!(childAt instanceof cf6) || (hf6Var = ((cf6) childAt).L) == null) {
                                i13++;
                            } else {
                                i12 = hf6Var.a;
                            }
                        }
                    }
                }
                if (i12 > nc8Var.G) {
                    nc8Var.G = i12;
                    cp2 cp2Var = nc8Var.j0.x1;
                    if (cp2Var != null) {
                        cp2Var.setCount(nc8Var.getUnreadMessagesCount());
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 26:
                pi6 pi6Var = (pi6) obj;
                RectF rectF2 = pi6Var.a0;
                if (pi6Var.Z != null) {
                    int M2 = am.M(12.0f);
                    pi6Var.Z.setBounds(-M2, pi6Var.b0 - M2, getWidth() + M2, getHeight() + M2);
                    pi6Var.Z.draw(canvas);
                    byte b2 = pi6Var.N0;
                    if (b2 == 0 || b2 == 1) {
                        int M3 = am.M(36.0f);
                        rectF2.set((getWidth() - M3) / 2.0f, am.M(10.0f) + pi6Var.b0, (getWidth() + M3) / 2.0f, am.M(4.0f) + r7);
                        jwb.s0.setColor(pi6Var.getThemedColor(jwb.xj));
                        canvas.drawRoundRect(rectF2, am.M(2.0f), am.M(2.0f), jwb.s0);
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 27:
                int i14 = 1;
                ya7 ya7Var2 = (ya7) obj;
                ha1 ha1Var = ya7Var2.b;
                for (int i15 = 0; i15 < getChildCount(); i15++) {
                    View childAt2 = getChildAt(i15);
                    if (childAt2 instanceof td2) {
                        ((td2) childAt2).C3(ha1Var.getMeasuredWidth(), ha1Var.getBackgroundSizeY());
                    }
                }
                int childCount = getChildCount();
                x97 x97Var = null;
                for (int i16 = 0; i16 < childCount; i16++) {
                    View childAt3 = getChildAt(i16);
                    if ((childAt3 instanceof td2) && ((currentMessagesGroup2 = ((td2) childAt3).getCurrentMessagesGroup()) == null || currentMessagesGroup2 != x97Var)) {
                        x97Var = currentMessagesGroup2;
                    }
                }
                int i17 = 0;
                while (i17 < 3) {
                    eb7 eb7Var = ya7Var2.d0;
                    ArrayList arrayList2 = eb7Var.F;
                    bv bvVar3 = ya7Var2.f;
                    eb7Var.F.clear();
                    int i18 = 2;
                    if (i17 != 2 || bvVar3.W1) {
                        int i19 = z ? 1 : 0;
                        ?? r15 = z;
                        while (i19 < childCount) {
                            View childAt4 = bvVar3.getChildAt(i19);
                            if (childAt4 instanceof td2) {
                                td2 td2Var = (td2) childAt4;
                                if (childAt4.getY() <= bvVar3.getHeight() && childAt4.getY() + childAt4.getHeight() >= f2 && (currentMessagesGroup = td2Var.getCurrentMessagesGroup()) != null) {
                                    w97 w97Var = currentMessagesGroup.m;
                                    if (i17 == 0) {
                                        i5 = i14;
                                        if (currentMessagesGroup.d.size() == i5) {
                                        }
                                    } else {
                                        i5 = i14;
                                    }
                                    if ((i17 != i5 || w97Var.i) && ((i17 != 0 || !td2Var.getMessageObject().Z) && (i17 != 1 || td2Var.getMessageObject().Z))) {
                                        boolean z2 = td2Var.Oa;
                                        if (i17 == i18) {
                                            if (!z2) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                                w97Var.a = r15;
                                                w97Var.b = r15;
                                                w97Var.c = r15;
                                                w97Var.d = r15;
                                                w97Var.l = r15;
                                                w97Var.k = r15;
                                                w97Var.m = td2Var;
                                                arrayList2.add(currentMessagesGroup);
                                            }
                                            w97Var.k = td2Var.N2();
                                            w97Var.l = td2Var.M2();
                                            backgroundDrawableLeft = td2Var.getBackgroundDrawableLeft() + td2Var.getLeft();
                                            backgroundDrawableRight = td2Var.getBackgroundDrawableRight() + td2Var.getLeft();
                                            backgroundDrawableTop = td2Var.getBackgroundDrawableTop() + td2Var.getPaddingTop() + td2Var.getTop();
                                            int backgroundDrawableBottom = td2Var.getBackgroundDrawableBottom() + td2Var.getPaddingTop() + td2Var.getTop();
                                            if ((td2Var.getCurrentPosition().l & 4) == 0) {
                                                backgroundDrawableTop -= am.M(10.0f);
                                            }
                                            if ((td2Var.getCurrentPosition().l & 8) == 0) {
                                                backgroundDrawableBottom = am.M(10.0f) + backgroundDrawableBottom;
                                            }
                                            i6 = backgroundDrawableBottom;
                                            if (td2Var.Oa) {
                                                w97Var.m = td2Var;
                                            }
                                            i7 = w97Var.b;
                                            if (i7 != 0 || backgroundDrawableTop < i7) {
                                                w97Var.b = backgroundDrawableTop;
                                            }
                                            i8 = w97Var.d;
                                            if (i8 != 0 || i6 > i8) {
                                                w97Var.d = i6;
                                            }
                                            i9 = w97Var.a;
                                            if (i9 != 0 || backgroundDrawableLeft < i9) {
                                                w97Var.a = backgroundDrawableLeft;
                                            }
                                            i10 = w97Var.c;
                                            if (i10 != 0 || backgroundDrawableRight > i10) {
                                                w97Var.c = backgroundDrawableRight;
                                            }
                                        } else {
                                            if (z2) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                            }
                                            w97Var.k = td2Var.N2();
                                            w97Var.l = td2Var.M2();
                                            backgroundDrawableLeft = td2Var.getBackgroundDrawableLeft() + td2Var.getLeft();
                                            backgroundDrawableRight = td2Var.getBackgroundDrawableRight() + td2Var.getLeft();
                                            backgroundDrawableTop = td2Var.getBackgroundDrawableTop() + td2Var.getPaddingTop() + td2Var.getTop();
                                            int backgroundDrawableBottom2 = td2Var.getBackgroundDrawableBottom() + td2Var.getPaddingTop() + td2Var.getTop();
                                            if ((td2Var.getCurrentPosition().l & 4) == 0) {
                                            }
                                            if ((td2Var.getCurrentPosition().l & 8) == 0) {
                                            }
                                            i6 = backgroundDrawableBottom2;
                                            if (td2Var.Oa) {
                                            }
                                            i7 = w97Var.b;
                                            if (i7 != 0) {
                                            }
                                            w97Var.b = backgroundDrawableTop;
                                            i8 = w97Var.d;
                                            if (i8 != 0) {
                                            }
                                            w97Var.d = i6;
                                            i9 = w97Var.a;
                                            if (i9 != 0) {
                                            }
                                            w97Var.a = backgroundDrawableLeft;
                                            i10 = w97Var.c;
                                            if (i10 != 0) {
                                            }
                                            w97Var.c = backgroundDrawableRight;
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
                            x97 x97Var2 = (x97) arrayList3.get(i20);
                            if (x97Var2 == null) {
                                ya7Var = ya7Var2;
                                i2 = i17;
                                arrayList = arrayList3;
                                i3 = i20;
                                f = f3;
                                i4 = childCount;
                                bvVar = bvVar3;
                            } else {
                                w97 w97Var2 = x97Var2.m;
                                float W1 = w97Var2.m.W1(true);
                                float f4 = w97Var2.a + W1 + w97Var2.e;
                                float f5 = w97Var2.b + w97Var2.f;
                                float f6 = w97Var2.g + w97Var2.c + W1;
                                float f7 = w97Var2.d + w97Var2.h;
                                if (!w97Var2.j) {
                                    f5 += w97Var2.m.getTranslationY();
                                    f7 += w97Var2.m.getTranslationY();
                                }
                                if (f5 < (-am.M(20.0f))) {
                                    f5 = -am.M(20.0f);
                                }
                                float f8 = f5;
                                if (f7 > am.M(20.0f) + bvVar3.getMeasuredHeight()) {
                                    f7 = am.M(20.0f) + bvVar3.getMeasuredHeight();
                                }
                                float f9 = f7;
                                boolean z3 = (w97Var2.m.getScaleX() == 1.0f && w97Var2.m.getScaleY() == 1.0f) ? false : true;
                                if (z3) {
                                    canvas.save();
                                    ya7Var = ya7Var2;
                                    i = childCount;
                                    i2 = i17;
                                    canvas.scale(w97Var2.m.getScaleX(), w97Var2.m.getScaleY(), kq1.y(f6, f4, f3, f4), kq1.y(f9, f8, f3, f8));
                                } else {
                                    ya7Var = ya7Var2;
                                    i = childCount;
                                    i2 = i17;
                                }
                                arrayList = arrayList3;
                                i3 = i20;
                                f = f3;
                                i4 = i;
                                bvVar = bvVar3;
                                w97Var2.m.L0(canvas, (int) f4, (int) f8, (int) f6, (int) f9, w97Var2.k, w97Var2.l, false, 0);
                                w97Var2.m = null;
                                w97Var2.o = x97Var2.c;
                                if (z3) {
                                    canvas.restore();
                                    for (int i21 = 0; i21 < i4; i21++) {
                                        View childAt5 = bvVar.getChildAt(i21);
                                        if (childAt5 instanceof td2) {
                                            td2 td2Var2 = (td2) childAt5;
                                            if (td2Var2.getCurrentMessagesGroup() == x97Var2) {
                                                int left = td2Var2.getLeft();
                                                int top = td2Var2.getTop();
                                                childAt5.setPivotX(((f6 - f4) / f) + (f4 - left));
                                                childAt5.setPivotY(((f9 - f8) / f) + (f8 - top));
                                            }
                                        }
                                    }
                                }
                            }
                            bvVar3 = bvVar;
                            childCount = i4;
                            f3 = f;
                            i17 = i2;
                            arrayList3 = arrayList;
                            i20 = i3 + 1;
                            ya7Var2 = ya7Var;
                        }
                    }
                    i17++;
                    childCount = childCount;
                    f3 = f3;
                    ya7Var2 = ya7Var2;
                    f2 = 0.0f;
                    z = false;
                    i14 = 1;
                }
                super.dispatchDraw(canvas);
                break;
            case 28:
                rb8 rb8Var = (rb8) obj;
                Paint paint = rb8Var.x;
                RectF rectF3 = rb8Var.s;
                RectF rectF4 = rb8Var.r;
                RectF rectF5 = rb8Var.n;
                pa6 pa6Var = rb8Var.b;
                if (!rb8Var.f.isEmpty()) {
                    float e = rb8Var.e.e(false, rb8Var.d);
                    double d = e;
                    int j = Utilities.j((int) Math.floor(d), r9.size() - 1, 0);
                    int j2 = Utilities.j((int) Math.ceil(d), r9.size() - 1, 0);
                    View m = pa6Var.m(j);
                    View m2 = pa6Var.m(j2);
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
                    am.Y1(e - j, rectF5, rectF4, rectF3);
                    paint.setColor(rb8Var.y);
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

    @Override // ye9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        jd jdVar;
        zf9 L;
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    i62 i62Var = (i62) obj;
                    if (motionEvent.getY() < i62Var.K0 && (jdVar = i62Var.e0) != null && jdVar.getVisibility() == 0 && (L = L(0)) != null && motionEvent.getY() >= am.M(32.0f) + Math.max(0, L.a.getTop())) {
                    }
                }
                break;
            case 22:
                if (!((kx4) obj).L) {
                    break;
                }
                break;
            case 23:
                g05 g05Var = (g05) obj;
                if (motionEvent.getActionMasked() == 0) {
                    g05Var.K1 = motionEvent.getY() < ((float) (g05Var.I1 + g05Var.D1));
                    ValueAnimator valueAnimator = g05Var.M1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                }
                break;
            case 25:
                if (!((nc8) obj).g0) {
                    break;
                }
                break;
            case 26:
                if (motionEvent.getActionMasked() != 0 || motionEvent.getY() >= ((pi6) obj).b0) {
                    break;
                }
                break;
            case 29:
                ec9 ec9Var = (ec9) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && ec9Var.getPullingLeftProgress() > 0.95f) {
                        ec9Var.o();
                    } else if (ec9Var.C0 != 0.0f) {
                        ValueAnimator valueAnimator2 = ec9Var.z0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(ec9Var.C0, 0.0f);
                        ec9Var.z0 = ofFloat;
                        ofFloat.addUpdateListener(new e39(ec9Var, (byte) 7));
                        ec9Var.z0.setDuration(150L);
                        ec9Var.z0.start();
                    }
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0162  */
    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        td2 td2Var;
        ImageReceiver avatarImage;
        boolean z;
        int y;
        int b;
        byte b2 = this.g3;
        Object obj = this.h3;
        switch (b2) {
            case 5:
                fh1 fh1Var = (fh1) obj;
                if (view instanceof be2) {
                    canvas.save();
                    canvas.translate(view.getX(), view.getY());
                    ((be2) view).a(canvas);
                    canvas.restore();
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if ((view instanceof td2) && (avatarImage = (td2Var = (td2) view).getAvatarImage()) != null) {
                    if (!td2Var.getMessageObject().Z) {
                        fh1Var.w.getClass();
                        if (RecyclerView.S(td2Var) != -1) {
                            z = true;
                            if (!td2Var.getMessageObject().Z) {
                                avatarImage.v0(false, false);
                                break;
                            } else {
                                int y2 = (int) view.getY();
                                if (td2Var.l() && (b = fh1Var.w.U(view).b()) >= 0) {
                                    if (fh1Var.w.L(b + 1) != null) {
                                        avatarImage.v0(false, false);
                                        break;
                                    }
                                }
                                float checkBoxTranslation = td2Var.getCheckBoxTranslation() + td2Var.getSlidingOffsetX();
                                int layoutHeight = td2Var.getLayoutHeight() + ((int) view.getY());
                                int measuredHeight = fh1Var.w.getMeasuredHeight() - fh1Var.w.getPaddingBottom();
                                if (layoutHeight > measuredHeight) {
                                    layoutHeight = measuredHeight;
                                }
                                if (td2Var.i() && (r13 = fh1Var.w.U(view).b()) >= 0) {
                                    int i = 0;
                                    while (i < 20) {
                                        i++;
                                        int b3 = b3 - 1;
                                        zf9 L = fh1Var.w.L(b3);
                                        if (L != null) {
                                            View view2 = L.a;
                                            int top = view2.getTop();
                                            if (view2 instanceof td2) {
                                                td2Var = (td2) view2;
                                                if (td2Var.i()) {
                                                    y2 = top;
                                                }
                                            }
                                            y2 = top;
                                        }
                                    }
                                }
                                if (layoutHeight - am.M(48.0f) < y2) {
                                    layoutHeight = am.M(48.0f) + y2;
                                }
                                if (!td2Var.l() && layoutHeight > (y = (int) (td2Var.getY() + td2Var.getMeasuredHeight()))) {
                                    layoutHeight = y;
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                    canvas.translate(checkBoxTranslation, 0.0f);
                                }
                                if (td2Var.getCurrentMessagesGroup() != null && td2Var.getCurrentMessagesGroup().m.j) {
                                    layoutHeight = (int) (layoutHeight - td2Var.getTranslationY());
                                }
                                if (z) {
                                    avatarImage.M0 = layoutHeight - am.M(44.0f);
                                }
                                if (td2Var.a()) {
                                    avatarImage.setAlpha(td2Var.getAlpha());
                                    canvas.scale(td2Var.getScaleX(), td2Var.getScaleY(), td2Var.getPivotX() + td2Var.getX(), td2Var.getY() + (td2Var.getHeight() >> 1));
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
                    if (!td2Var.getMessageObject().Z) {
                    }
                }
                break;
            case 19:
                if (getAdapter() != ((kk4) obj).V || U(view).f != 1) {
                    break;
                }
                break;
            case 27:
                if (!(view instanceof td2)) {
                    break;
                } else {
                    td2 td2Var2 = (td2) view;
                    boolean drawChild2 = super.drawChild(canvas, view, j);
                    td2Var2.T0(canvas);
                    canvas.save();
                    canvas.translate(td2Var2.getX(), td2Var2.getY());
                    canvas.save();
                    canvas.scale(td2Var2.getScaleX(), td2Var2.getScaleY(), td2Var2.getPivotX(), td2Var2.getPivotY());
                    td2Var2.d1(canvas, true);
                    td2Var2.X2(true);
                    td2Var2.h1(canvas);
                    if (td2Var2.getCurrentMessagesGroup() == null || ((td2Var2.getCurrentPosition() != null && (((td2Var2.getCurrentPosition().l & td2Var2.B()) != 0 && (td2Var2.getCurrentPosition().l & 1) != 0) || (td2Var2.getCurrentMessagesGroup() != null && td2Var2.getCurrentMessagesGroup().i))) || td2Var2.getTransitionParams().x0)) {
                        td2Var2.R0(td2Var2.getAlpha(), canvas, false);
                        td2Var2.r1(canvas, td2Var2.getAlpha(), null);
                        td2Var2.W0(canvas, td2Var2.getAlpha());
                    }
                    if (td2Var2.getCurrentMessagesGroup() != null || td2Var2.getTransitionParams().x0) {
                        td2Var2.i1(canvas, td2Var2.getAlpha());
                    }
                    if ((td2Var2.getCurrentPosition() != null && td2Var2.getCurrentPosition().h) || td2Var2.getTransitionParams().x0) {
                        td2Var2.B1(td2Var2.getAlpha(), canvas, true);
                    }
                    td2Var2.k1(canvas);
                    canvas.restore();
                    td2Var2.getTransitionParams().d();
                    canvas.restore();
                    break;
                }
                break;
            case 29:
                sc9 sc9Var = ((ec9) obj).m0;
                if (sc9Var == null || !(view instanceof cc9) || !((cc9) view).e.equals(sc9Var)) {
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
                View view = ((zh2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 25:
                super.invalidate();
                ((nc8) obj).invalidate();
                break;
            case 28:
                super.invalidate();
                ab8 ab8Var = ((rb8) obj).G;
                if (ab8Var != null) {
                    ab8Var.run();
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
                    ((ya7) this.h3).e.U();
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
            case 11:
                break;
            case 27:
                ((ya7) obj).e.F();
                break;
        }
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.g3) {
            case 6:
                super.onAttachedToWindow();
                pi7 pi7Var = ((hw1) this.h3).b4;
                if (pi7Var != null) {
                    ru7.f(pi7Var.r).b(pi7Var, ru7.C5);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.g3) {
            case 6:
                super.onDetachedFromWindow();
                pi7 pi7Var = ((hw1) this.h3).b4;
                if (pi7Var != null) {
                    am.r(pi7Var.F);
                    ru7.f(pi7Var.r).n(pi7Var, ru7.C5);
                    break;
                }
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((z32) obj).d.f3.b[0] - am.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((v72) obj).V == null) {
                    break;
                }
                break;
            case 12:
                if (!((of2) obj).I) {
                    break;
                }
                break;
            case 15:
                ty3 ty3Var = (ty3) obj;
                boolean h = vy2.e().h(motionEvent, ty3Var.b, ty3Var.f, this.o2);
                if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                    break;
                }
                break;
            case 16:
                if (getParent() != null && getParent().getParent() != null) {
                    getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1) || canScrollHorizontally(1));
                    ((y44) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                break;
            case 22:
                if (!((kx4) obj).L) {
                    break;
                }
                break;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        ca7 ca7Var;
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
                fh1 fh1Var = (fh1) obj;
                if (fh1Var.w != null && fh1Var.y != null && (i5 = fh1Var.O0) >= 0) {
                    if (fh1Var.N0 != 0) {
                        while (true) {
                            ch1 ch1Var = fh1Var.F;
                            if (i6 < ch1Var.d) {
                                if (i6 < ch1Var.f || i6 >= ch1Var.h) {
                                    ca7Var = null;
                                } else {
                                    ArrayList arrayList = ch1Var.n.q0;
                                    ca7Var = (ca7) arrayList.get((arrayList.size() - (i6 - ch1Var.f)) - 1);
                                }
                                if (ca7Var == null || ca7Var.T != fh1Var.N0) {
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
                PhotoViewer.r0().s();
                break;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                i62 i62Var = (i62) obj;
                i62Var.z0();
                i62Var.w0();
                break;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                ((g05) obj).G0();
                break;
            case 27:
                ya7 ya7Var = (ya7) obj;
                int i7 = ya7Var.a;
                if (ya7Var.L) {
                    if (i7 != 0) {
                        z0(0);
                    }
                    ya7Var.L = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                ya7Var.j();
                bv bvVar = ya7Var.f;
                if (ya7Var.V) {
                    if (bvVar.computeVerticalScrollRange() > bvVar.computeVerticalScrollExtent()) {
                        ya7Var.postDelayed(new oa7(ya7Var, objArr == true ? 1 : 0), 0L);
                    }
                    ya7Var.V = false;
                }
                if (ya7Var.O && i7 == 0) {
                    int i8 = ya7Var.M;
                    int i9 = ya7Var.N;
                    ya7Var.O = false;
                    post(new zt((Object) this, i8, i9, (byte) 12));
                    break;
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View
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

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View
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

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((z32) obj).d.f3.b[0] - am.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((v72) obj).V == null) {
                    break;
                }
                break;
            case 12:
                if (!((of2) obj).I) {
                    break;
                }
                break;
            case 21:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    am.g3(new fy3((Object) this, (byte) 28), 250L);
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

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 0:
                if (!((iv) obj).r) {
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
    public /* synthetic */ bv(Object obj, Context context, ewb ewbVar, byte b) {
        super(context, ewbVar);
        this.g3 = b;
        this.h3 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bv(byte b, Context context, Object obj) {
        super(context, null);
        this.g3 = b;
        this.h3 = obj;
    }
}
