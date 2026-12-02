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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ru extends mc9 {
    public final /* synthetic */ byte f3;
    public final /* synthetic */ Object g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ru(r44 r44Var, Context context, p44 p44Var) {
        super(context, null);
        this.f3 = (byte) 16;
        this.g3 = r44Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(ol.M(4.0f));
        vub.l(this, 20, xtb.i6, this.o2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        ls lsVar = new ls((byte) 6);
        lsVar.i1(0);
        setLayoutManager(lsVar);
        setAdapter(p44Var);
    }

    @Override // mc9
    public final boolean B1(View view) {
        switch (this.f3) {
            case 21:
                return !(view instanceof zj4) || ((zj4) view).getDraggingProgress() <= 0.0f;
            default:
                return super.B1(view);
        }
    }

    @Override // mc9
    public final boolean I0(float f) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 8:
                w22 w22Var = ((j42) obj).d;
                return f >= ((float) ((ol.M(30.0f) + w22Var.f3.b[0]) + (!w22Var.l1 ? w22Var.T.c : 0)));
            case 11:
                w22 w22Var2 = ((t82) obj).d;
                return f >= ((float) ((ol.M(30.0f) + w22Var2.f3.b[0]) + (!w22Var2.l1 ? w22Var2.T.c : 0)));
            default:
                return super.I0(f);
        }
    }

    @Override // mc9
    public final boolean J0(View view) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 3:
                return view != ((x71) obj).X;
            case 18:
                aj4 aj4Var = (aj4) obj;
                return aj4Var.isEnabled() && aj4Var.K.b();
            default:
                return super.J0(view);
        }
    }

    @Override // mc9
    public final boolean L0(View view, float f, float f2) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 2:
                return ((lz0) obj).z0(view, f, f2);
            case 18:
                if (((aj4) obj).n) {
                    int M = ol.M(6.0f);
                    RectF rectF = ((yi4) view).f;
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

    @Override // mc9
    public final Integer a1(int i) {
        int i2;
        byte b = this.f3;
        Object obj = this.g3;
        stb stbVar = this.o2;
        switch (b) {
            case 14:
                i2 = ((DataSettingsActivity) obj).resetDownloadRow;
                return i == i2 ? Integer.valueOf(xtb.p1(0.1f, xtb.v0(xtb.p7, stbVar))) : Integer.valueOf(xtb.v0(xtb.i6, stbVar));
            case 17:
                ArrayList arrayList = ((hi4) obj).Q;
                xh4 xh4Var = (i < 0 || i >= arrayList.size()) ? null : (xh4) arrayList.get(i);
                return (xh4Var == null || !xh4Var.l) ? Integer.valueOf(xtb.v0(xtb.i6, stbVar)) : Integer.valueOf(xtb.p1(0.12f, xtb.v0(xtb.p7, stbVar)));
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
    @Override // mc9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        nd6 nd6Var;
        p97 p97Var;
        int i;
        int i2;
        ArrayList arrayList;
        int i3;
        float f;
        int i4;
        ru ruVar;
        o87 currentMessagesGroup;
        int i5;
        int backgroundDrawableLeft;
        int backgroundDrawableRight;
        int backgroundDrawableTop;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        o87 currentMessagesGroup2;
        View view;
        byte b = this.f3;
        float f2 = 0.0f;
        float f3 = 2.0f;
        boolean z = false;
        Object obj = this.g3;
        switch (b) {
            case 1:
                sy1 sy1Var = (sy1) obj;
                ru ruVar2 = sy1Var.c;
                if (ruVar2.getLayoutManager() != null && ruVar2.getAdapter() != null && ruVar2.getAdapter().b() != 0) {
                    float M = sy1Var.h - ol.M(8.0f);
                    sy1Var.e = M - ol.M(16.0f);
                    gm0 gm0Var = sy1Var.r;
                    if (gm0Var != null) {
                        gm0Var.draw(canvas);
                    }
                    RectF rectF = ol.P;
                    rectF.set((getMeasuredWidth() / 2.0f) - ol.M(12.0f), M - ol.M(4.0f), (getMeasuredWidth() / 2.0f) + ol.M(12.0f), M);
                    canvas.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), sy1Var.d);
                    super.dispatchDraw(canvas);
                    break;
                } else {
                    super.dispatchDraw(canvas);
                    break;
                }
                break;
            case 4:
                super.dispatchDraw(canvas);
                ((j91) obj).G = false;
                break;
            case 19:
                if (getAdapter() == ((uj4) obj).V) {
                    for (int i11 = 0; i11 < getChildCount(); i11++) {
                        if (U(getChildAt(i11)).f == 1) {
                            canvas.save();
                            canvas.translate(getChildAt(i11).getX(), (getChildAt(i11).getY() - getChildAt(i11).getMeasuredHeight()) + ol.M(2.0f));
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
                yf5 yf5Var = (yf5) obj;
                if (yf5Var.A0 != null && yf5Var.B0 >= 1.0f) {
                    canvas.save();
                    int measuredHeight = yf5Var.A0.getMeasuredHeight();
                    aVar = ((e) yf5Var).actionBar;
                    canvas.translate(0.0f, -(measuredHeight - aVar.getMeasuredHeight()));
                    yf5Var.A0.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            case 24:
                ba8 ba8Var = (ba8) obj;
                int i12 = -1;
                if (!ba8Var.g0) {
                    int i13 = 0;
                    while (true) {
                        if (i13 < getChildCount()) {
                            View childAt = getChildAt(i13);
                            if (!(childAt instanceof id6) || (nd6Var = ((id6) childAt).L) == null) {
                                i13++;
                            } else {
                                i12 = nd6Var.a;
                            }
                        }
                    }
                }
                if (i12 > ba8Var.G) {
                    ba8Var.G = i12;
                    so2 so2Var = ba8Var.j0.R1;
                    if (so2Var != null) {
                        so2Var.setCount(ba8Var.getUnreadMessagesCount());
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 25:
                vg6 vg6Var = (vg6) obj;
                RectF rectF2 = vg6Var.a0;
                if (vg6Var.Z != null) {
                    int M2 = ol.M(12.0f);
                    vg6Var.Z.setBounds(-M2, vg6Var.b0 - M2, getWidth() + M2, getHeight() + M2);
                    vg6Var.Z.draw(canvas);
                    byte b2 = vg6Var.N0;
                    if (b2 == 0 || b2 == 1) {
                        int M3 = ol.M(36.0f);
                        rectF2.set((getWidth() - M3) / 2.0f, ol.M(10.0f) + vg6Var.b0, (getWidth() + M3) / 2.0f, ol.M(4.0f) + r7);
                        xtb.s0.setColor(vg6Var.getThemedColor(xtb.zj));
                        canvas.drawRoundRect(rectF2, ol.M(2.0f), ol.M(2.0f), xtb.s0);
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 26:
                int i14 = 1;
                p97 p97Var2 = (p97) obj;
                w91 w91Var = p97Var2.b;
                for (int i15 = 0; i15 < getChildCount(); i15++) {
                    View childAt2 = getChildAt(i15);
                    if (childAt2 instanceof ld2) {
                        ((ld2) childAt2).B3(w91Var.getMeasuredWidth(), w91Var.getBackgroundSizeY());
                    }
                }
                int childCount = getChildCount();
                o87 o87Var = null;
                for (int i16 = 0; i16 < childCount; i16++) {
                    View childAt3 = getChildAt(i16);
                    if ((childAt3 instanceof ld2) && ((currentMessagesGroup2 = ((ld2) childAt3).getCurrentMessagesGroup()) == null || currentMessagesGroup2 != o87Var)) {
                        o87Var = currentMessagesGroup2;
                    }
                }
                int i17 = 0;
                while (i17 < 3) {
                    v97 v97Var = p97Var2.d0;
                    ArrayList arrayList2 = v97Var.F;
                    ru ruVar3 = p97Var2.f;
                    v97Var.F.clear();
                    int i18 = 2;
                    if (i17 != 2 || ruVar3.W1) {
                        int i19 = z ? 1 : 0;
                        ?? r15 = z;
                        while (i19 < childCount) {
                            View childAt4 = ruVar3.getChildAt(i19);
                            if (childAt4 instanceof ld2) {
                                ld2 ld2Var = (ld2) childAt4;
                                if (childAt4.getY() <= ruVar3.getHeight() && childAt4.getY() + childAt4.getHeight() >= f2 && (currentMessagesGroup = ld2Var.getCurrentMessagesGroup()) != null) {
                                    n87 n87Var = currentMessagesGroup.m;
                                    if (i17 == 0) {
                                        i5 = i14;
                                        if (currentMessagesGroup.d.size() == i5) {
                                        }
                                    } else {
                                        i5 = i14;
                                    }
                                    if ((i17 != i5 || n87Var.i) && ((i17 != 0 || !ld2Var.getMessageObject().Z) && (i17 != 1 || ld2Var.getMessageObject().Z))) {
                                        boolean z2 = ld2Var.Pa;
                                        if (i17 == i18) {
                                            if (!z2) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                                n87Var.a = r15;
                                                n87Var.b = r15;
                                                n87Var.c = r15;
                                                n87Var.d = r15;
                                                n87Var.l = r15;
                                                n87Var.k = r15;
                                                n87Var.m = ld2Var;
                                                arrayList2.add(currentMessagesGroup);
                                            }
                                            n87Var.k = ld2Var.L2();
                                            n87Var.l = ld2Var.K2();
                                            backgroundDrawableLeft = ld2Var.getBackgroundDrawableLeft() + ld2Var.getLeft();
                                            backgroundDrawableRight = ld2Var.getBackgroundDrawableRight() + ld2Var.getLeft();
                                            backgroundDrawableTop = ld2Var.getBackgroundDrawableTop() + ld2Var.getPaddingTop() + ld2Var.getTop();
                                            int backgroundDrawableBottom = ld2Var.getBackgroundDrawableBottom() + ld2Var.getPaddingTop() + ld2Var.getTop();
                                            if ((ld2Var.getCurrentPosition().l & 4) == 0) {
                                                backgroundDrawableTop -= ol.M(10.0f);
                                            }
                                            if ((ld2Var.getCurrentPosition().l & 8) == 0) {
                                                backgroundDrawableBottom = ol.M(10.0f) + backgroundDrawableBottom;
                                            }
                                            i6 = backgroundDrawableBottom;
                                            if (ld2Var.Pa) {
                                                n87Var.m = ld2Var;
                                            }
                                            i7 = n87Var.b;
                                            if (i7 != 0 || backgroundDrawableTop < i7) {
                                                n87Var.b = backgroundDrawableTop;
                                            }
                                            i8 = n87Var.d;
                                            if (i8 != 0 || i6 > i8) {
                                                n87Var.d = i6;
                                            }
                                            i9 = n87Var.a;
                                            if (i9 != 0 || backgroundDrawableLeft < i9) {
                                                n87Var.a = backgroundDrawableLeft;
                                            }
                                            i10 = n87Var.c;
                                            if (i10 != 0 || backgroundDrawableRight > i10) {
                                                n87Var.c = backgroundDrawableRight;
                                            }
                                        } else {
                                            if (z2) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                            }
                                            n87Var.k = ld2Var.L2();
                                            n87Var.l = ld2Var.K2();
                                            backgroundDrawableLeft = ld2Var.getBackgroundDrawableLeft() + ld2Var.getLeft();
                                            backgroundDrawableRight = ld2Var.getBackgroundDrawableRight() + ld2Var.getLeft();
                                            backgroundDrawableTop = ld2Var.getBackgroundDrawableTop() + ld2Var.getPaddingTop() + ld2Var.getTop();
                                            int backgroundDrawableBottom2 = ld2Var.getBackgroundDrawableBottom() + ld2Var.getPaddingTop() + ld2Var.getTop();
                                            if ((ld2Var.getCurrentPosition().l & 4) == 0) {
                                            }
                                            if ((ld2Var.getCurrentPosition().l & 8) == 0) {
                                            }
                                            i6 = backgroundDrawableBottom2;
                                            if (ld2Var.Pa) {
                                            }
                                            i7 = n87Var.b;
                                            if (i7 != 0) {
                                            }
                                            n87Var.b = backgroundDrawableTop;
                                            i8 = n87Var.d;
                                            if (i8 != 0) {
                                            }
                                            n87Var.d = i6;
                                            i9 = n87Var.a;
                                            if (i9 != 0) {
                                            }
                                            n87Var.a = backgroundDrawableLeft;
                                            i10 = n87Var.c;
                                            if (i10 != 0) {
                                            }
                                            n87Var.c = backgroundDrawableRight;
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
                            o87 o87Var2 = (o87) arrayList3.get(i20);
                            if (o87Var2 == null) {
                                p97Var = p97Var2;
                                i2 = i17;
                                arrayList = arrayList3;
                                i3 = i20;
                                f = f3;
                                i4 = childCount;
                                ruVar = ruVar3;
                            } else {
                                n87 n87Var2 = o87Var2.m;
                                float U1 = n87Var2.m.U1(true);
                                float f4 = n87Var2.a + U1 + n87Var2.e;
                                float f5 = n87Var2.b + n87Var2.f;
                                float f6 = n87Var2.g + n87Var2.c + U1;
                                float f7 = n87Var2.d + n87Var2.h;
                                if (!n87Var2.j) {
                                    f5 += n87Var2.m.getTranslationY();
                                    f7 += n87Var2.m.getTranslationY();
                                }
                                if (f5 < (-ol.M(20.0f))) {
                                    f5 = -ol.M(20.0f);
                                }
                                float f8 = f5;
                                if (f7 > ol.M(20.0f) + ruVar3.getMeasuredHeight()) {
                                    f7 = ol.M(20.0f) + ruVar3.getMeasuredHeight();
                                }
                                float f9 = f7;
                                boolean z3 = (n87Var2.m.getScaleX() == 1.0f && n87Var2.m.getScaleY() == 1.0f) ? false : true;
                                if (z3) {
                                    canvas.save();
                                    p97Var = p97Var2;
                                    i = childCount;
                                    i2 = i17;
                                    canvas.scale(n87Var2.m.getScaleX(), n87Var2.m.getScaleY(), cq1.z(f6, f4, f3, f4), cq1.z(f9, f8, f3, f8));
                                } else {
                                    p97Var = p97Var2;
                                    i = childCount;
                                    i2 = i17;
                                }
                                arrayList = arrayList3;
                                i3 = i20;
                                f = f3;
                                i4 = i;
                                ruVar = ruVar3;
                                n87Var2.m.K0(canvas, (int) f4, (int) f8, (int) f6, (int) f9, n87Var2.k, n87Var2.l, false, 0);
                                n87Var2.m = null;
                                n87Var2.o = o87Var2.c;
                                if (z3) {
                                    canvas.restore();
                                    for (int i21 = 0; i21 < i4; i21++) {
                                        View childAt5 = ruVar.getChildAt(i21);
                                        if (childAt5 instanceof ld2) {
                                            ld2 ld2Var2 = (ld2) childAt5;
                                            if (ld2Var2.getCurrentMessagesGroup() == o87Var2) {
                                                int left = ld2Var2.getLeft();
                                                int top = ld2Var2.getTop();
                                                childAt5.setPivotX(((f6 - f4) / f) + (f4 - left));
                                                childAt5.setPivotY(((f9 - f8) / f) + (f8 - top));
                                            }
                                        }
                                    }
                                }
                            }
                            ruVar3 = ruVar;
                            childCount = i4;
                            f3 = f;
                            i17 = i2;
                            arrayList3 = arrayList;
                            i20 = i3 + 1;
                            p97Var2 = p97Var;
                        }
                    }
                    i17++;
                    childCount = childCount;
                    f3 = f3;
                    p97Var2 = p97Var2;
                    f2 = 0.0f;
                    z = false;
                    i14 = 1;
                }
                super.dispatchDraw(canvas);
                break;
            case 27:
                g98 g98Var = (g98) obj;
                Paint paint = g98Var.x;
                RectF rectF3 = g98Var.s;
                RectF rectF4 = g98Var.r;
                RectF rectF5 = g98Var.n;
                v86 v86Var = g98Var.b;
                if (!g98Var.f.isEmpty()) {
                    float e = g98Var.e.e(false, g98Var.d);
                    double d = e;
                    int j = Utilities.j((int) Math.floor(d), r9.size() - 1, 0);
                    int j2 = Utilities.j((int) Math.ceil(d), r9.size() - 1, 0);
                    View m = v86Var.m(j);
                    View m2 = v86Var.m(j2);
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
                    ol.W1(e - j, rectF5, rectF4, rectF3);
                    paint.setColor(g98Var.y);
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

    @Override // mc9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        gd gdVar;
        pd9 L;
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    c62 c62Var = (c62) obj;
                    if (motionEvent.getY() < c62Var.K0 && (gdVar = c62Var.e0) != null && gdVar.getVisibility() == 0 && (L = L(0)) != null && motionEvent.getY() >= ol.M(32.0f) + Math.max(0, L.a.getTop())) {
                    }
                }
                break;
            case 22:
                if (!((sw4) obj).L) {
                    break;
                }
                break;
            case 24:
                if (!((ba8) obj).g0) {
                    break;
                }
                break;
            case 25:
                if (motionEvent.getActionMasked() != 0 || motionEvent.getY() >= ((vg6) obj).b0) {
                    break;
                }
                break;
            case 28:
                r99 r99Var = (r99) obj;
                byte b2 = 1;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && r99Var.getPullingLeftProgress() > 0.95f) {
                        r99Var.o();
                    } else if (r99Var.C0 != 0.0f) {
                        ValueAnimator valueAnimator = r99Var.z0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(r99Var.C0, 0.0f);
                        r99Var.z0 = ofFloat;
                        ofFloat.addUpdateListener(new p89(r99Var, b2));
                        r99Var.z0.setDuration(150L);
                        r99Var.z0.start();
                    }
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0162  */
    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ld2 ld2Var;
        ImageReceiver avatarImage;
        boolean z;
        int y;
        int b;
        byte b2 = this.f3;
        Object obj = this.g3;
        switch (b2) {
            case 5:
                xg1 xg1Var = (xg1) obj;
                if (view instanceof td2) {
                    canvas.save();
                    canvas.translate(view.getX(), view.getY());
                    ((td2) view).a(canvas);
                    canvas.restore();
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if ((view instanceof ld2) && (avatarImage = (ld2Var = (ld2) view).getAvatarImage()) != null) {
                    if (!ld2Var.getMessageObject().Z) {
                        xg1Var.w.getClass();
                        if (RecyclerView.S(ld2Var) != -1) {
                            z = true;
                            if (!ld2Var.getMessageObject().Z) {
                                avatarImage.v0(false, false);
                                break;
                            } else {
                                int y2 = (int) view.getY();
                                if (ld2Var.n() && (b = xg1Var.w.U(view).b()) >= 0) {
                                    if (xg1Var.w.L(b + 1) != null) {
                                        avatarImage.v0(false, false);
                                        break;
                                    }
                                }
                                float checkBoxTranslation = ld2Var.getCheckBoxTranslation() + ld2Var.getSlidingOffsetX();
                                int layoutHeight = ld2Var.getLayoutHeight() + ((int) view.getY());
                                int measuredHeight = xg1Var.w.getMeasuredHeight() - xg1Var.w.getPaddingBottom();
                                if (layoutHeight > measuredHeight) {
                                    layoutHeight = measuredHeight;
                                }
                                if (ld2Var.j() && (r13 = xg1Var.w.U(view).b()) >= 0) {
                                    int i = 0;
                                    while (i < 20) {
                                        i++;
                                        int b3 = b3 - 1;
                                        pd9 L = xg1Var.w.L(b3);
                                        if (L != null) {
                                            View view2 = L.a;
                                            int top = view2.getTop();
                                            if (view2 instanceof ld2) {
                                                ld2Var = (ld2) view2;
                                                if (ld2Var.j()) {
                                                    y2 = top;
                                                }
                                            }
                                            y2 = top;
                                        }
                                    }
                                }
                                if (layoutHeight - ol.M(48.0f) < y2) {
                                    layoutHeight = ol.M(48.0f) + y2;
                                }
                                if (!ld2Var.n() && layoutHeight > (y = (int) (ld2Var.getY() + ld2Var.getMeasuredHeight()))) {
                                    layoutHeight = y;
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                    canvas.translate(checkBoxTranslation, 0.0f);
                                }
                                if (ld2Var.getCurrentMessagesGroup() != null && ld2Var.getCurrentMessagesGroup().m.j) {
                                    layoutHeight = (int) (layoutHeight - ld2Var.getTranslationY());
                                }
                                if (z) {
                                    avatarImage.M0 = layoutHeight - ol.M(44.0f);
                                }
                                if (ld2Var.a()) {
                                    avatarImage.setAlpha(ld2Var.getAlpha());
                                    canvas.scale(ld2Var.getScaleX(), ld2Var.getScaleY(), ld2Var.getPivotX() + ld2Var.getX(), ld2Var.getY() + (ld2Var.getHeight() >> 1));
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
                    if (!ld2Var.getMessageObject().Z) {
                    }
                }
                break;
            case 19:
                if (getAdapter() != ((uj4) obj).V || U(view).f != 1) {
                    break;
                }
                break;
            case 26:
                if (!(view instanceof ld2)) {
                    break;
                } else {
                    ld2 ld2Var2 = (ld2) view;
                    boolean drawChild2 = super.drawChild(canvas, view, j);
                    ld2Var2.S0(canvas);
                    canvas.save();
                    canvas.translate(ld2Var2.getX(), ld2Var2.getY());
                    canvas.save();
                    canvas.scale(ld2Var2.getScaleX(), ld2Var2.getScaleY(), ld2Var2.getPivotX(), ld2Var2.getPivotY());
                    ld2Var2.c1(canvas, true);
                    ld2Var2.V2(true);
                    ld2Var2.g1(canvas);
                    if (ld2Var2.getCurrentMessagesGroup() == null || ((ld2Var2.getCurrentPosition() != null && (((ld2Var2.getCurrentPosition().l & ld2Var2.F()) != 0 && (ld2Var2.getCurrentPosition().l & 1) != 0) || (ld2Var2.getCurrentMessagesGroup() != null && ld2Var2.getCurrentMessagesGroup().i))) || ld2Var2.getTransitionParams().x0)) {
                        ld2Var2.Q0(ld2Var2.getAlpha(), canvas, false);
                        ld2Var2.q1(canvas, ld2Var2.getAlpha(), null);
                        ld2Var2.V0(canvas, ld2Var2.getAlpha());
                    }
                    if (ld2Var2.getCurrentMessagesGroup() != null || ld2Var2.getTransitionParams().x0) {
                        ld2Var2.h1(canvas, ld2Var2.getAlpha());
                    }
                    if ((ld2Var2.getCurrentPosition() != null && ld2Var2.getCurrentPosition().h) || ld2Var2.getTransitionParams().x0) {
                        ld2Var2.A1(ld2Var2.getAlpha(), canvas, true);
                    }
                    ld2Var2.j1(canvas);
                    canvas.restore();
                    ld2Var2.getTransitionParams().d();
                    canvas.restore();
                    break;
                }
                break;
            case 28:
                fa9 fa9Var = ((r99) obj).m0;
                if (fa9Var == null || !(view instanceof p99) || !((p99) view).e.equals(fa9Var)) {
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
                View view = ((rh2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 24:
                super.invalidate();
                ((ba8) obj).invalidate();
                break;
            case 27:
                super.invalidate();
                p88 p88Var = ((g98) obj).G;
                if (p88Var != null) {
                    p88Var.run();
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
                    ((p97) this.g3).e.U();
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
                p72 p72Var = (p72) obj;
                p72Var.invalidate();
                p72Var.d.q1(p72Var, i);
                o72 o72Var = p72Var.M;
                boolean z = true;
                int i2 = 0;
                boolean z2 = o72Var.y == null;
                if (z2) {
                    o72Var.y = o72Var.d();
                } else {
                    boolean[] d = o72Var.d();
                    if (d.length == o72Var.y.length) {
                        while (true) {
                            if (i2 >= d.length) {
                                z = z2;
                            } else if (d[i2] == o72Var.y[i2]) {
                                i2++;
                            }
                        }
                    }
                    z2 = z;
                }
                if (z2) {
                    o72Var.invalidate();
                    break;
                }
                break;
            case 11:
                break;
            case 26:
                ((p97) obj).e.F();
                break;
        }
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.f3) {
            case 6:
                super.onAttachedToWindow();
                dh7 dh7Var = ((bw1) this.g3).b4;
                if (dh7Var != null) {
                    es7.f(dh7Var.r).b(dh7Var, es7.A5);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.f3) {
            case 6:
                super.onDetachedFromWindow();
                dh7 dh7Var = ((bw1) this.g3).b4;
                if (dh7Var != null) {
                    ol.r(dh7Var.F);
                    es7.f(dh7Var.r).n(dh7Var, es7.A5);
                    break;
                }
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((u32) obj).d.f3.b[0] - ol.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((p72) obj).V == null) {
                    break;
                }
                break;
            case 12:
                if (!((gf2) obj).I) {
                    break;
                }
                break;
            case 15:
                ly3 ly3Var = (ly3) obj;
                boolean h = oy2.e().h(motionEvent, ly3Var.b, ly3Var.f, this.o2);
                if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                    break;
                }
                break;
            case 16:
                if (getParent() != null && getParent().getParent() != null) {
                    getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1) || canScrollHorizontally(1));
                    ((r44) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                break;
            case 22:
                if (!((sw4) obj).L) {
                    break;
                }
                break;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        t87 t87Var;
        byte b = this.f3;
        int i6 = 0;
        Object[] objArr = 0;
        Object obj = this.g3;
        switch (b) {
            case 2:
                ((lz0) obj).y0();
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 5:
                xg1 xg1Var = (xg1) obj;
                if (xg1Var.w != null && xg1Var.y != null && (i5 = xg1Var.O0) >= 0) {
                    if (xg1Var.N0 != 0) {
                        while (true) {
                            ug1 ug1Var = xg1Var.F;
                            if (i6 < ug1Var.d) {
                                if (i6 < ug1Var.f || i6 >= ug1Var.h) {
                                    t87Var = null;
                                } else {
                                    ArrayList arrayList = ug1Var.n.q0;
                                    t87Var = (t87) arrayList.get((arrayList.size() - (i6 - ug1Var.f)) - 1);
                                }
                                if (t87Var == null || t87Var.T != xg1Var.N0) {
                                    i6++;
                                } else {
                                    i5 = i6;
                                }
                            }
                        }
                    }
                    xg1Var.y.h1(i5, xg1Var.P0, true);
                    xg1Var.O0 = -1;
                    xg1Var.N0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.r0().r();
                break;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                c62 c62Var = (c62) obj;
                c62Var.z0();
                c62Var.w0();
                break;
            case 26:
                p97 p97Var = (p97) obj;
                int i7 = p97Var.a;
                if (p97Var.L) {
                    if (i7 != 0) {
                        z0(0);
                    }
                    p97Var.L = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                p97Var.j();
                ru ruVar = p97Var.f;
                if (p97Var.V) {
                    if (ruVar.computeVerticalScrollRange() > ruVar.computeVerticalScrollExtent()) {
                        p97Var.postDelayed(new g97(p97Var, objArr == true ? 1 : 0), 0L);
                    }
                    p97Var.V = false;
                }
                if (p97Var.O && i7 == 0) {
                    int i8 = p97Var.M;
                    int i9 = p97Var.N;
                    p97Var.O = false;
                    post(new nt((Object) this, i8, i9, (byte) 12));
                    break;
                }
                break;
            case 29:
                super.onLayout(z, i, i2, i3, i4);
                ((l1a) obj).a();
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.View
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

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((u32) obj).d.f3.b[0] - ol.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((p72) obj).V == null) {
                    break;
                }
                break;
            case 12:
                if (!((gf2) obj).I) {
                    break;
                }
                break;
            case 21:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    ol.e3(new xx3((Object) this, (byte) 27), 250L);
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

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 0:
                if (!((yu) obj).r) {
                    super.requestLayout();
                    break;
                }
                break;
            case 20:
                if (!((wj4) obj).o1) {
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
                ((aj4) this.g3).invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    private final void G1(int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ru(Object obj, Context context, stb stbVar, byte b) {
        super(context, stbVar);
        this.f3 = b;
        this.g3 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ru(byte b, Context context, Object obj) {
        super(context, null);
        this.f3 = b;
        this.g3 = obj;
    }
}
