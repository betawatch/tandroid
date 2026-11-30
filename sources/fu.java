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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fu extends l99 {
    public final /* synthetic */ byte f3;
    public final /* synthetic */ Object g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu(x24 x24Var, Context context, v24 v24Var) {
        super(context, null);
        this.f3 = (byte) 16;
        this.g3 = x24Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(gl.M(4.0f));
        nrb.l(this, 20, pqb.i6, this.o2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        zr zrVar = new zr((byte) 6);
        zrVar.i1(0);
        setLayoutManager(zrVar);
        setAdapter(v24Var);
    }

    @Override // l99
    public final boolean H0(float f) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 8:
                s12 s12Var = ((g32) obj).b;
                return f >= ((float) ((gl.M(30.0f) + s12Var.Y3[0]) + (!s12Var.a2 ? gl.m : 0)));
            case 11:
                s12 s12Var2 = ((l72) obj).b;
                return f >= ((float) ((gl.M(30.0f) + s12Var2.Y3[0]) + (!s12Var2.a2 ? gl.m : 0)));
            default:
                return super.H0(f);
        }
    }

    @Override // l99
    public final boolean I0(View view) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 3:
                return view != ((a71) obj).X;
            case 18:
                ch4 ch4Var = (ch4) obj;
                return ch4Var.isEnabled() && ch4Var.K.b();
            default:
                return super.I0(view);
        }
    }

    @Override // l99
    public final boolean K0(View view, float f, float f2) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 2:
                return ((oy0) obj).F0(view, f, f2);
            case 18:
                if (((ch4) obj).n) {
                    int M = gl.M(6.0f);
                    RectF rectF = ((ah4) view).f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        return false;
                    }
                }
                return true;
            default:
                return super.K0(view, f, f2);
        }
    }

    @Override // l99
    public final Integer Z0(int i) {
        int i2;
        byte b = this.f3;
        Object obj = this.g3;
        kqb kqbVar = this.o2;
        switch (b) {
            case 14:
                i2 = ((DataSettingsActivity) obj).resetDownloadRow;
                return i == i2 ? Integer.valueOf(pqb.p1(0.1f, pqb.v0(pqb.p7, kqbVar))) : Integer.valueOf(pqb.v0(pqb.i6, kqbVar));
            case 17:
                ArrayList arrayList = ((kg4) obj).Q;
                bg4 bg4Var = (i < 0 || i >= arrayList.size()) ? null : (bg4) arrayList.get(i);
                return (bg4Var == null || !bg4Var.l) ? Integer.valueOf(pqb.v0(pqb.i6, kqbVar)) : Integer.valueOf(pqb.p1(0.12f, pqb.v0(pqb.p7, kqbVar)));
            case 24:
                return 0;
            default:
                return super.Z0(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ea  */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v8, types: [boolean, int] */
    @Override // l99, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        qa6 qa6Var;
        t67 t67Var;
        int i;
        int i2;
        ArrayList arrayList;
        int i3;
        float f;
        int i4;
        fu fuVar;
        t57 currentMessagesGroup;
        int i5;
        int backgroundDrawableLeft;
        int backgroundDrawableRight;
        int backgroundDrawableTop;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        t57 currentMessagesGroup2;
        View view;
        byte b = this.f3;
        float f2 = 0.0f;
        float f3 = 2.0f;
        boolean z = false;
        Object obj = this.g3;
        switch (b) {
            case 1:
                tx1 tx1Var = (tx1) obj;
                fu fuVar2 = tx1Var.c;
                if (fuVar2.getLayoutManager() != null && fuVar2.getAdapter() != null && fuVar2.getAdapter().b() != 0) {
                    float M = tx1Var.h - gl.M(8.0f);
                    tx1Var.e = M - gl.M(16.0f);
                    jl0 jl0Var = tx1Var.r;
                    if (jl0Var != null) {
                        jl0Var.draw(canvas);
                    }
                    RectF rectF = gl.P;
                    rectF.set((getMeasuredWidth() / 2.0f) - gl.M(12.0f), M - gl.M(4.0f), (getMeasuredWidth() / 2.0f) + gl.M(12.0f), M);
                    canvas.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), tx1Var.d);
                    super.dispatchDraw(canvas);
                    break;
                } else {
                    super.dispatchDraw(canvas);
                    break;
                }
                break;
            case 4:
                super.dispatchDraw(canvas);
                ((l81) obj).G = false;
                break;
            case 19:
                if (getAdapter() == ((vh4) obj).V) {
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
                bd5 bd5Var = (bd5) obj;
                if (bd5Var.A0 != null && bd5Var.B0 >= 1.0f) {
                    canvas.save();
                    int measuredHeight = bd5Var.A0.getMeasuredHeight();
                    aVar = ((e) bd5Var).actionBar;
                    canvas.translate(0.0f, -(measuredHeight - aVar.getMeasuredHeight()));
                    bd5Var.A0.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            case 24:
                a78 a78Var = (a78) obj;
                int i12 = -1;
                if (!a78Var.g0) {
                    int i13 = 0;
                    while (true) {
                        if (i13 < getChildCount()) {
                            View childAt = getChildAt(i13);
                            if (!(childAt instanceof la6) || (qa6Var = ((la6) childAt).L) == null) {
                                i13++;
                            } else {
                                i12 = qa6Var.a;
                            }
                        }
                    }
                }
                if (i12 > a78Var.G) {
                    a78Var.G = i12;
                    mn2 mn2Var = a78Var.j0.H1;
                    if (mn2Var != null) {
                        mn2Var.setCount(a78Var.getUnreadMessagesCount());
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 25:
                yd6 yd6Var = (yd6) obj;
                RectF rectF2 = yd6Var.a0;
                if (yd6Var.Z != null) {
                    int M2 = gl.M(12.0f);
                    yd6Var.Z.setBounds(-M2, yd6Var.b0 - M2, getWidth() + M2, getHeight() + M2);
                    yd6Var.Z.draw(canvas);
                    byte b2 = yd6Var.N0;
                    if (b2 == 0 || b2 == 1) {
                        int M3 = gl.M(36.0f);
                        rectF2.set((getWidth() - M3) / 2.0f, gl.M(10.0f) + yd6Var.b0, (getWidth() + M3) / 2.0f, gl.M(4.0f) + r7);
                        pqb.s0.setColor(yd6Var.getThemedColor(pqb.zj));
                        canvas.drawRoundRect(rectF2, gl.M(2.0f), gl.M(2.0f), pqb.s0);
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 26:
                int i14 = 1;
                t67 t67Var2 = (t67) obj;
                y81 y81Var = t67Var2.b;
                for (int i15 = 0; i15 < getChildCount(); i15++) {
                    View childAt2 = getChildAt(i15);
                    if (childAt2 instanceof ec2) {
                        ((ec2) childAt2).B3(y81Var.getMeasuredWidth(), y81Var.getBackgroundSizeY());
                    }
                }
                int childCount = getChildCount();
                t57 t57Var = null;
                for (int i16 = 0; i16 < childCount; i16++) {
                    View childAt3 = getChildAt(i16);
                    if ((childAt3 instanceof ec2) && ((currentMessagesGroup2 = ((ec2) childAt3).getCurrentMessagesGroup()) == null || currentMessagesGroup2 != t57Var)) {
                        t57Var = currentMessagesGroup2;
                    }
                }
                int i17 = 0;
                while (i17 < 3) {
                    z67 z67Var = t67Var2.d0;
                    ArrayList arrayList2 = z67Var.F;
                    fu fuVar3 = t67Var2.f;
                    z67Var.F.clear();
                    int i18 = 2;
                    if (i17 != 2 || fuVar3.W1) {
                        int i19 = z ? 1 : 0;
                        ?? r15 = z;
                        while (i19 < childCount) {
                            View childAt4 = fuVar3.getChildAt(i19);
                            if (childAt4 instanceof ec2) {
                                ec2 ec2Var = (ec2) childAt4;
                                if (childAt4.getY() <= fuVar3.getHeight() && childAt4.getY() + childAt4.getHeight() >= f2 && (currentMessagesGroup = ec2Var.getCurrentMessagesGroup()) != null) {
                                    s57 s57Var = currentMessagesGroup.m;
                                    if (i17 == 0) {
                                        i5 = i14;
                                        if (currentMessagesGroup.d.size() == i5) {
                                        }
                                    } else {
                                        i5 = i14;
                                    }
                                    if ((i17 != i5 || s57Var.i) && ((i17 != 0 || !ec2Var.getMessageObject().Z) && (i17 != 1 || ec2Var.getMessageObject().Z))) {
                                        boolean z2 = ec2Var.Ma;
                                        if (i17 == i18) {
                                            if (!z2) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                                s57Var.a = r15;
                                                s57Var.b = r15;
                                                s57Var.c = r15;
                                                s57Var.d = r15;
                                                s57Var.l = r15;
                                                s57Var.k = r15;
                                                s57Var.m = ec2Var;
                                                arrayList2.add(currentMessagesGroup);
                                            }
                                            s57Var.k = ec2Var.L2();
                                            s57Var.l = ec2Var.K2();
                                            backgroundDrawableLeft = ec2Var.getBackgroundDrawableLeft() + ec2Var.getLeft();
                                            backgroundDrawableRight = ec2Var.getBackgroundDrawableRight() + ec2Var.getLeft();
                                            backgroundDrawableTop = ec2Var.getBackgroundDrawableTop() + ec2Var.getPaddingTop() + ec2Var.getTop();
                                            int backgroundDrawableBottom = ec2Var.getBackgroundDrawableBottom() + ec2Var.getPaddingTop() + ec2Var.getTop();
                                            if ((ec2Var.getCurrentPosition().l & 4) == 0) {
                                                backgroundDrawableTop -= gl.M(10.0f);
                                            }
                                            if ((ec2Var.getCurrentPosition().l & 8) == 0) {
                                                backgroundDrawableBottom = gl.M(10.0f) + backgroundDrawableBottom;
                                            }
                                            i6 = backgroundDrawableBottom;
                                            if (ec2Var.Ma) {
                                                s57Var.m = ec2Var;
                                            }
                                            i7 = s57Var.b;
                                            if (i7 != 0 || backgroundDrawableTop < i7) {
                                                s57Var.b = backgroundDrawableTop;
                                            }
                                            i8 = s57Var.d;
                                            if (i8 != 0 || i6 > i8) {
                                                s57Var.d = i6;
                                            }
                                            i9 = s57Var.a;
                                            if (i9 != 0 || backgroundDrawableLeft < i9) {
                                                s57Var.a = backgroundDrawableLeft;
                                            }
                                            i10 = s57Var.c;
                                            if (i10 != 0 || backgroundDrawableRight > i10) {
                                                s57Var.c = backgroundDrawableRight;
                                            }
                                        } else {
                                            if (z2) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                            }
                                            s57Var.k = ec2Var.L2();
                                            s57Var.l = ec2Var.K2();
                                            backgroundDrawableLeft = ec2Var.getBackgroundDrawableLeft() + ec2Var.getLeft();
                                            backgroundDrawableRight = ec2Var.getBackgroundDrawableRight() + ec2Var.getLeft();
                                            backgroundDrawableTop = ec2Var.getBackgroundDrawableTop() + ec2Var.getPaddingTop() + ec2Var.getTop();
                                            int backgroundDrawableBottom2 = ec2Var.getBackgroundDrawableBottom() + ec2Var.getPaddingTop() + ec2Var.getTop();
                                            if ((ec2Var.getCurrentPosition().l & 4) == 0) {
                                            }
                                            if ((ec2Var.getCurrentPosition().l & 8) == 0) {
                                            }
                                            i6 = backgroundDrawableBottom2;
                                            if (ec2Var.Ma) {
                                            }
                                            i7 = s57Var.b;
                                            if (i7 != 0) {
                                            }
                                            s57Var.b = backgroundDrawableTop;
                                            i8 = s57Var.d;
                                            if (i8 != 0) {
                                            }
                                            s57Var.d = i6;
                                            i9 = s57Var.a;
                                            if (i9 != 0) {
                                            }
                                            s57Var.a = backgroundDrawableLeft;
                                            i10 = s57Var.c;
                                            if (i10 != 0) {
                                            }
                                            s57Var.c = backgroundDrawableRight;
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
                            t57 t57Var2 = (t57) arrayList3.get(i20);
                            if (t57Var2 == null) {
                                t67Var = t67Var2;
                                i2 = i17;
                                arrayList = arrayList3;
                                i3 = i20;
                                f = f3;
                                i4 = childCount;
                                fuVar = fuVar3;
                            } else {
                                s57 s57Var2 = t57Var2.m;
                                float U1 = s57Var2.m.U1(true);
                                float f4 = s57Var2.a + U1 + s57Var2.e;
                                float f5 = s57Var2.b + s57Var2.f;
                                float f6 = s57Var2.g + s57Var2.c + U1;
                                float f7 = s57Var2.d + s57Var2.h;
                                if (!s57Var2.j) {
                                    f5 += s57Var2.m.getTranslationY();
                                    f7 += s57Var2.m.getTranslationY();
                                }
                                if (f5 < (-gl.M(20.0f))) {
                                    f5 = -gl.M(20.0f);
                                }
                                float f8 = f5;
                                if (f7 > gl.M(20.0f) + fuVar3.getMeasuredHeight()) {
                                    f7 = gl.M(20.0f) + fuVar3.getMeasuredHeight();
                                }
                                float f9 = f7;
                                boolean z3 = (s57Var2.m.getScaleX() == 1.0f && s57Var2.m.getScaleY() == 1.0f) ? false : true;
                                if (z3) {
                                    canvas.save();
                                    t67Var = t67Var2;
                                    i = childCount;
                                    i2 = i17;
                                    canvas.scale(s57Var2.m.getScaleX(), s57Var2.m.getScaleY(), dp1.z(f6, f4, f3, f4), dp1.z(f9, f8, f3, f8));
                                } else {
                                    t67Var = t67Var2;
                                    i = childCount;
                                    i2 = i17;
                                }
                                arrayList = arrayList3;
                                i3 = i20;
                                f = f3;
                                i4 = i;
                                fuVar = fuVar3;
                                s57Var2.m.K0(canvas, (int) f4, (int) f8, (int) f6, (int) f9, s57Var2.k, s57Var2.l, false, 0);
                                s57Var2.m = null;
                                s57Var2.o = t57Var2.c;
                                if (z3) {
                                    canvas.restore();
                                    for (int i21 = 0; i21 < i4; i21++) {
                                        View childAt5 = fuVar.getChildAt(i21);
                                        if (childAt5 instanceof ec2) {
                                            ec2 ec2Var2 = (ec2) childAt5;
                                            if (ec2Var2.getCurrentMessagesGroup() == t57Var2) {
                                                int left = ec2Var2.getLeft();
                                                int top = ec2Var2.getTop();
                                                childAt5.setPivotX(((f6 - f4) / f) + (f4 - left));
                                                childAt5.setPivotY(((f9 - f8) / f) + (f8 - top));
                                            }
                                        }
                                    }
                                }
                            }
                            fuVar3 = fuVar;
                            childCount = i4;
                            f3 = f;
                            i17 = i2;
                            arrayList3 = arrayList;
                            i20 = i3 + 1;
                            t67Var2 = t67Var;
                        }
                    }
                    i17++;
                    childCount = childCount;
                    f3 = f3;
                    t67Var2 = t67Var2;
                    f2 = 0.0f;
                    z = false;
                    i14 = 1;
                }
                super.dispatchDraw(canvas);
                break;
            case 27:
                f68 f68Var = (f68) obj;
                Paint paint = f68Var.x;
                RectF rectF3 = f68Var.s;
                RectF rectF4 = f68Var.r;
                RectF rectF5 = f68Var.n;
                a66 a66Var = f68Var.b;
                if (!f68Var.f.isEmpty()) {
                    float e = f68Var.e.e(false, f68Var.d);
                    double d = e;
                    int j = Utilities.j((int) Math.floor(d), r9.size() - 1, 0);
                    int j2 = Utilities.j((int) Math.ceil(d), r9.size() - 1, 0);
                    View m = a66Var.m(j);
                    View m2 = a66Var.m(j2);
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
                    paint.setColor(f68Var.y);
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

    @Override // l99, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        yc ycVar;
        na9 L;
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    x42 x42Var = (x42) obj;
                    if (motionEvent.getY() < x42Var.t0 && (ycVar = x42Var.K) != null && ycVar.getVisibility() == 0 && (L = L(0)) != null && motionEvent.getY() >= gl.M(32.0f) + Math.max(0, L.a.getTop())) {
                    }
                }
                break;
            case 22:
                if (!((tu4) obj).L) {
                    break;
                }
                break;
            case 24:
                if (!((a78) obj).g0) {
                    break;
                }
                break;
            case 25:
                if (motionEvent.getActionMasked() != 0 || motionEvent.getY() >= ((yd6) obj).b0) {
                    break;
                }
                break;
            case 28:
                q69 q69Var = (q69) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && q69Var.getPullingLeftProgress() > 0.95f) {
                        q69Var.o();
                    } else if (q69Var.C0 != 0.0f) {
                        ValueAnimator valueAnimator = q69Var.z0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(q69Var.C0, 0.0f);
                        q69Var.z0 = ofFloat;
                        ofFloat.addUpdateListener(new i08(q69Var, (byte) 27));
                        q69Var.z0.setDuration(150L);
                        q69Var.z0.start();
                    }
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0162  */
    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ec2 ec2Var;
        ImageReceiver avatarImage;
        boolean z;
        int y;
        int b;
        byte b2 = this.f3;
        Object obj = this.g3;
        switch (b2) {
            case 5:
                yf1 yf1Var = (yf1) obj;
                if (view instanceof mc2) {
                    canvas.save();
                    canvas.translate(view.getX(), view.getY());
                    ((mc2) view).a(canvas);
                    canvas.restore();
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if ((view instanceof ec2) && (avatarImage = (ec2Var = (ec2) view).getAvatarImage()) != null) {
                    if (!ec2Var.getMessageObject().Z) {
                        yf1Var.w.getClass();
                        if (RecyclerView.S(ec2Var) != -1) {
                            z = true;
                            if (!ec2Var.getMessageObject().Z) {
                                avatarImage.v0(false, false);
                                break;
                            } else {
                                int y2 = (int) view.getY();
                                if (ec2Var.n() && (b = yf1Var.w.U(view).b()) >= 0) {
                                    if (yf1Var.w.L(b + 1) != null) {
                                        avatarImage.v0(false, false);
                                        break;
                                    }
                                }
                                float checkBoxTranslation = ec2Var.getCheckBoxTranslation() + ec2Var.getSlidingOffsetX();
                                int layoutHeight = ec2Var.getLayoutHeight() + ((int) view.getY());
                                int measuredHeight = yf1Var.w.getMeasuredHeight() - yf1Var.w.getPaddingBottom();
                                if (layoutHeight > measuredHeight) {
                                    layoutHeight = measuredHeight;
                                }
                                if (ec2Var.j() && (r13 = yf1Var.w.U(view).b()) >= 0) {
                                    int i = 0;
                                    while (i < 20) {
                                        i++;
                                        int b3 = b3 - 1;
                                        na9 L = yf1Var.w.L(b3);
                                        if (L != null) {
                                            View view2 = L.a;
                                            int top = view2.getTop();
                                            if (view2 instanceof ec2) {
                                                ec2Var = (ec2) view2;
                                                if (ec2Var.j()) {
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
                                if (!ec2Var.n() && layoutHeight > (y = (int) (ec2Var.getY() + ec2Var.getMeasuredHeight()))) {
                                    layoutHeight = y;
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                    canvas.translate(checkBoxTranslation, 0.0f);
                                }
                                if (ec2Var.getCurrentMessagesGroup() != null && ec2Var.getCurrentMessagesGroup().m.j) {
                                    layoutHeight = (int) (layoutHeight - ec2Var.getTranslationY());
                                }
                                if (z) {
                                    avatarImage.M0 = layoutHeight - gl.M(44.0f);
                                }
                                if (ec2Var.a()) {
                                    avatarImage.setAlpha(ec2Var.getAlpha());
                                    canvas.scale(ec2Var.getScaleX(), ec2Var.getScaleY(), ec2Var.getPivotX() + ec2Var.getX(), ec2Var.getY() + (ec2Var.getHeight() >> 1));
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
                    if (!ec2Var.getMessageObject().Z) {
                    }
                }
                break;
            case 19:
                if (getAdapter() != ((vh4) obj).V || U(view).f != 1) {
                    break;
                }
                break;
            case 26:
                if (!(view instanceof ec2)) {
                    break;
                } else {
                    ec2 ec2Var2 = (ec2) view;
                    boolean drawChild2 = super.drawChild(canvas, view, j);
                    ec2Var2.S0(canvas);
                    canvas.save();
                    canvas.translate(ec2Var2.getX(), ec2Var2.getY());
                    canvas.save();
                    canvas.scale(ec2Var2.getScaleX(), ec2Var2.getScaleY(), ec2Var2.getPivotX(), ec2Var2.getPivotY());
                    ec2Var2.c1(canvas, true);
                    ec2Var2.V2(true);
                    ec2Var2.g1(canvas);
                    if (ec2Var2.getCurrentMessagesGroup() == null || ((ec2Var2.getCurrentPosition() != null && (((ec2Var2.getCurrentPosition().l & ec2Var2.G()) != 0 && (ec2Var2.getCurrentPosition().l & 1) != 0) || (ec2Var2.getCurrentMessagesGroup() != null && ec2Var2.getCurrentMessagesGroup().i))) || ec2Var2.getTransitionParams().x0)) {
                        ec2Var2.Q0(ec2Var2.getAlpha(), canvas, false);
                        ec2Var2.q1(canvas, ec2Var2.getAlpha(), null);
                        ec2Var2.V0(canvas, ec2Var2.getAlpha());
                    }
                    if (ec2Var2.getCurrentMessagesGroup() != null || ec2Var2.getTransitionParams().x0) {
                        ec2Var2.h1(canvas, ec2Var2.getAlpha());
                    }
                    if ((ec2Var2.getCurrentPosition() != null && ec2Var2.getCurrentPosition().h) || ec2Var2.getTransitionParams().x0) {
                        ec2Var2.A1(ec2Var2.getAlpha(), canvas, true);
                    }
                    ec2Var2.j1(canvas);
                    canvas.restore();
                    ec2Var2.getTransitionParams().d();
                    canvas.restore();
                    break;
                }
                break;
            case 28:
                e79 e79Var = ((q69) obj).m0;
                if (e79Var == null || !(view instanceof o69) || !((o69) view).e.equals(e79Var)) {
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
                View view = ((kg2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 24:
                super.invalidate();
                ((a78) obj).invalidate();
                break;
            case 27:
                super.invalidate();
                o58 o58Var = ((f68) obj).G;
                if (o58Var != null) {
                    o58Var.run();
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
                    ((t67) this.g3).e.U();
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
                i62 i62Var = (i62) obj;
                i62Var.invalidate();
                i62Var.b.I1(i62Var, i);
                h62 h62Var = i62Var.w;
                boolean z = true;
                int i2 = 0;
                boolean z2 = h62Var.y == null;
                if (z2) {
                    h62Var.y = h62Var.d();
                } else {
                    boolean[] d = h62Var.d();
                    if (d.length == h62Var.y.length) {
                        while (true) {
                            if (i2 >= d.length) {
                                z = z2;
                            } else if (d[i2] == h62Var.y[i2]) {
                                i2++;
                            }
                        }
                    }
                    z2 = z;
                }
                if (z2) {
                    h62Var.invalidate();
                    break;
                }
                break;
            case 11:
                break;
            case 26:
                ((t67) obj).e.F();
                break;
        }
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.f3) {
            case 6:
                super.onAttachedToWindow();
                ge7 ge7Var = ((cv1) this.g3).b4;
                if (ge7Var != null) {
                    ep7.f(ge7Var.r).b(ge7Var, ep7.A5);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.f3) {
            case 6:
                super.onDetachedFromWindow();
                ge7 ge7Var = ((cv1) this.g3).b4;
                if (ge7Var != null) {
                    gl.r(ge7Var.F);
                    ep7.f(ge7Var.r).n(ge7Var, ep7.A5);
                    break;
                }
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((r22) obj).b.Y3[0] - gl.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((i62) obj).K == null) {
                    break;
                }
                break;
            case 12:
                if (!((yd2) obj).I) {
                    break;
                }
                break;
            case 15:
                qw3 qw3Var = (qw3) obj;
                boolean h = ax2.e().h(motionEvent, qw3Var.b, qw3Var.f, this.o2);
                if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                    break;
                }
                break;
            case 16:
                if (getParent() != null && getParent().getParent() != null) {
                    getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1) || canScrollHorizontally(1));
                    ((x24) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                break;
            case 22:
                if (!((tu4) obj).L) {
                    break;
                }
                break;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        y57 y57Var;
        byte b = this.f3;
        int i6 = 0;
        Object[] objArr = 0;
        Object obj = this.g3;
        switch (b) {
            case 2:
                ((oy0) obj).E0();
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 5:
                yf1 yf1Var = (yf1) obj;
                if (yf1Var.w != null && yf1Var.y != null && (i5 = yf1Var.O0) >= 0) {
                    if (yf1Var.N0 != 0) {
                        while (true) {
                            vf1 vf1Var = yf1Var.F;
                            if (i6 < vf1Var.d) {
                                if (i6 < vf1Var.f || i6 >= vf1Var.h) {
                                    y57Var = null;
                                } else {
                                    ArrayList arrayList = vf1Var.n.q0;
                                    y57Var = (y57) arrayList.get((arrayList.size() - (i6 - vf1Var.f)) - 1);
                                }
                                if (y57Var == null || y57Var.T != yf1Var.N0) {
                                    i6++;
                                } else {
                                    i5 = i6;
                                }
                            }
                        }
                    }
                    yf1Var.y.h1(i5, yf1Var.P0, true);
                    yf1Var.O0 = -1;
                    yf1Var.N0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.q0().r();
                break;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                x42 x42Var = (x42) obj;
                x42Var.i0();
                x42Var.g0();
                break;
            case 26:
                t67 t67Var = (t67) obj;
                int i7 = t67Var.a;
                if (t67Var.L) {
                    if (i7 != 0) {
                        y0(0);
                    }
                    t67Var.L = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                t67Var.j();
                fu fuVar = t67Var.f;
                if (t67Var.V) {
                    if (fuVar.computeVerticalScrollRange() > fuVar.computeVerticalScrollExtent()) {
                        t67Var.postDelayed(new k67(t67Var, objArr == true ? 1 : 0), 0L);
                    }
                    t67Var.V = false;
                }
                if (t67Var.O && i7 == 0) {
                    int i8 = t67Var.M;
                    int i9 = t67Var.N;
                    t67Var.O = false;
                    post(new at((Object) this, i8, i9, (byte) 12));
                    break;
                }
                break;
            case 29:
                super.onLayout(z, i, i2, i3, i4);
                ((ky9) obj).a();
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.View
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

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((r22) obj).b.Y3[0] - gl.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((i62) obj).K == null) {
                    break;
                }
                break;
            case 12:
                if (!((yd2) obj).I) {
                    break;
                }
                break;
            case 21:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    gl.e3(new uw3((Object) this, (byte) 25), 250L);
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

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 0:
                if (!((mu) obj).r) {
                    super.requestLayout();
                    break;
                }
                break;
            case 20:
                if (!((xh4) obj).s1) {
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
                ((ch4) this.g3).invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // l99
    public final boolean x1(View view) {
        switch (this.f3) {
            case 21:
                return !(view instanceof bi4) || ((bi4) view).getDraggingProgress() <= 0.0f;
            default:
                return super.x1(view);
        }
    }

    private final void C1(int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fu(Object obj, Context context, kqb kqbVar, byte b) {
        super(context, kqbVar);
        this.f3 = b;
        this.g3 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fu(byte b, Context context, Object obj) {
        super(context, null);
        this.f3 = b;
        this.g3 = obj;
    }
}
