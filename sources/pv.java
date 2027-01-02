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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pv extends a89 {
    public final /* synthetic */ byte i3;
    public final /* synthetic */ Object j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv(d24 d24Var, Context context, b24 b24Var) {
        super(context, null);
        this.i3 = (byte) 16;
        this.j3 = d24Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(pm.M(4.0f));
        fwe.l(this, 20, eve.c6, this.r2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        nt ntVar = new nt((byte) 6);
        ntVar.i1(0);
        setLayoutManager(ntVar);
        setAdapter(b24Var);
    }

    @Override // a89
    public final boolean C1(View view) {
        switch (this.i3) {
            case 21:
                return !(view instanceof uh4) || ((uh4) view).getDraggingProgress() <= 0.0f;
            default:
                return super.C1(view);
        }
    }

    @Override // a89
    public final boolean L0(float f) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 8:
                f12 f12Var = ((s22) obj).d;
                return f >= ((float) ((pm.M(30.0f) + f12Var.i3.b[0]) + (!f12Var.o1 ? f12Var.W.c : 0)));
            case 11:
                f12 f12Var2 = ((x62) obj).d;
                return f >= ((float) ((pm.M(30.0f) + f12Var2.i3.b[0]) + (!f12Var2.o1 ? f12Var2.W.c : 0)));
            default:
                return super.L0(f);
        }
    }

    @Override // a89
    public final boolean M0(View view) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 3:
                return view != ((b81) obj).a0;
            case 18:
                yg4 yg4Var = (yg4) obj;
                return yg4Var.isEnabled() && yg4Var.N.c();
            default:
                return super.M0(view);
        }
    }

    @Override // a89
    public final boolean O0(View view, float f, float f2) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 2:
                return ((nz0) obj).A0(view, f, f2);
            case 18:
                if (((yg4) obj).n) {
                    int M = pm.M(6.0f);
                    RectF rectF = ((wg4) view).f;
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

    @Override // a89
    public final Integer d1(int i) {
        int i2;
        byte b = this.i3;
        Object obj = this.j3;
        ave aveVar = this.r2;
        switch (b) {
            case 14:
                i2 = ((DataSettingsActivity) obj).resetDownloadRow;
                return i == i2 ? Integer.valueOf(eve.q1(0.1f, eve.u0(eve.j7, aveVar))) : Integer.valueOf(eve.u0(eve.c6, aveVar));
            case 17:
                ArrayList arrayList = ((fg4) obj).T;
                ag4 ag4Var = (i < 0 || i >= arrayList.size()) ? null : (ag4) arrayList.get(i);
                return (ag4Var == null || !ag4Var.l) ? Integer.valueOf(eve.u0(eve.c6, aveVar)) : Integer.valueOf(eve.q1(0.12f, eve.u0(eve.j7, aveVar)));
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
    @Override // a89, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        wa6 wa6Var;
        f67 f67Var;
        int i;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        pv pvVar;
        i57 currentMessagesGroup;
        int backgroundDrawableLeft;
        int backgroundDrawableRight;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        i57 currentMessagesGroup2;
        byte b = this.i3;
        float f = 0.0f;
        boolean z = false;
        boolean z2 = true;
        Object obj = this.j3;
        switch (b) {
            case 1:
                gx1 gx1Var = (gx1) obj;
                pv pvVar2 = gx1Var.c;
                if (pvVar2.getLayoutManager() != null && pvVar2.getAdapter() != null && pvVar2.getAdapter().b() != 0) {
                    float M = gx1Var.h - pm.M(8.0f);
                    gx1Var.e = M - pm.M(16.0f);
                    zm0 zm0Var = gx1Var.r;
                    if (zm0Var != null) {
                        zm0Var.draw(canvas);
                    }
                    RectF rectF = pm.P;
                    rectF.set((getMeasuredWidth() / 2.0f) - pm.M(12.0f), M - pm.M(4.0f), (getMeasuredWidth() / 2.0f) + pm.M(12.0f), M);
                    canvas.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), gx1Var.d);
                    super.dispatchDraw(canvas);
                    break;
                } else {
                    super.dispatchDraw(canvas);
                    break;
                }
            case 4:
                super.dispatchDraw(canvas);
                ((k91) obj).J = false;
                break;
            case 19:
                if (getAdapter() == ((oh4) obj).b0) {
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
                de5 de5Var = (de5) obj;
                if (de5Var.D0 != null && de5Var.E0 >= 1.0f) {
                    canvas.save();
                    int measuredHeight = de5Var.D0.getMeasuredHeight();
                    aVar = ((e) de5Var).actionBar;
                    canvas.translate(0.0f, -(measuredHeight - aVar.getMeasuredHeight()));
                    de5Var.D0.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            case 27:
                y78 y78Var = (y78) obj;
                int i12 = -1;
                if (!y78Var.j0) {
                    int i13 = 0;
                    while (true) {
                        if (i13 < getChildCount()) {
                            View childAt = getChildAt(i13);
                            if (!(childAt instanceof ra6) || (wa6Var = ((ra6) childAt).O) == null) {
                                i13++;
                            } else {
                                i12 = wa6Var.a;
                            }
                        }
                    }
                }
                if (i12 > y78Var.J) {
                    y78Var.J = i12;
                    pm2 pm2Var = y78Var.m0.B1;
                    if (pm2Var != null) {
                        pm2Var.setCount(y78Var.getUnreadMessagesCount());
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 28:
                qe6 qe6Var = (qe6) obj;
                RectF rectF2 = qe6Var.d0;
                if (qe6Var.c0 != null) {
                    int M2 = pm.M(12.0f);
                    qe6Var.c0.setBounds(-M2, qe6Var.e0 - M2, getWidth() + M2, getHeight() + M2);
                    qe6Var.c0.draw(canvas);
                    byte b2 = qe6Var.Q0;
                    if (b2 == 0 || b2 == 1) {
                        int M3 = pm.M(36.0f);
                        rectF2.set((getWidth() - M3) / 2.0f, pm.M(10.0f) + qe6Var.e0, (getWidth() + M3) / 2.0f, pm.M(4.0f) + r7);
                        eve.q0.setColor(qe6Var.getThemedColor(eve.rj));
                        canvas.drawRoundRect(rectF2, pm.M(2.0f), pm.M(2.0f), eve.q0);
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 29:
                f67 f67Var2 = (f67) obj;
                w91 w91Var = f67Var2.b;
                for (int i14 = 0; i14 < getChildCount(); i14++) {
                    View childAt2 = getChildAt(i14);
                    if (childAt2 instanceof nb2) {
                        ((nb2) childAt2).R3(w91Var.getMeasuredWidth(), w91Var.getBackgroundSizeY());
                    }
                }
                int childCount = getChildCount();
                i57 i57Var = null;
                for (int i15 = 0; i15 < childCount; i15++) {
                    View childAt3 = getChildAt(i15);
                    if ((childAt3 instanceof nb2) && ((currentMessagesGroup2 = ((nb2) childAt3).getCurrentMessagesGroup()) == null || currentMessagesGroup2 != i57Var)) {
                        i57Var = currentMessagesGroup2;
                    }
                }
                int i16 = 0;
                while (i16 < 3) {
                    k67 k67Var = f67Var2.g0;
                    ArrayList arrayList2 = k67Var.I;
                    pv pvVar3 = f67Var2.f;
                    k67Var.I.clear();
                    int i17 = 2;
                    if (i16 != 2 || pvVar3.Z1) {
                        int i18 = z ? 1 : 0;
                        ?? r15 = z;
                        while (i18 < childCount) {
                            View childAt4 = pvVar3.getChildAt(i18);
                            if (childAt4 instanceof nb2) {
                                nb2 nb2Var = (nb2) childAt4;
                                if (childAt4.getY() <= pvVar3.getHeight() && childAt4.getY() + childAt4.getHeight() >= f && (currentMessagesGroup = nb2Var.getCurrentMessagesGroup()) != null) {
                                    h57 h57Var = currentMessagesGroup.m;
                                    if ((i16 != 0 || currentMessagesGroup.d.size() != z2) && ((i16 != z2 || h57Var.i) && ((i16 != 0 || !nb2Var.getMessageObject().Z) && (i16 != z2 || nb2Var.getMessageObject().Z)))) {
                                        boolean z3 = nb2Var.lb;
                                        if (i16 == i17) {
                                            if (!z3) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                                h57Var.a = r15;
                                                h57Var.b = r15;
                                                h57Var.c = r15;
                                                h57Var.d = r15;
                                                h57Var.l = r15;
                                                h57Var.k = r15;
                                                h57Var.m = nb2Var;
                                                arrayList2.add(currentMessagesGroup);
                                            }
                                            h57Var.k = nb2Var.Y2();
                                            h57Var.l = nb2Var.X2();
                                            backgroundDrawableLeft = nb2Var.getBackgroundDrawableLeft() + nb2Var.getLeft();
                                            backgroundDrawableRight = nb2Var.getBackgroundDrawableRight() + nb2Var.getLeft();
                                            int backgroundDrawableTop = nb2Var.getBackgroundDrawableTop() + nb2Var.getPaddingTop() + nb2Var.getTop();
                                            int backgroundDrawableBottom = nb2Var.getBackgroundDrawableBottom() + nb2Var.getPaddingTop() + nb2Var.getTop();
                                            if ((nb2Var.getCurrentPosition().l & 4) == 0) {
                                                backgroundDrawableTop -= pm.M(10.0f);
                                            }
                                            i5 = backgroundDrawableTop;
                                            if ((nb2Var.getCurrentPosition().l & 8) == 0) {
                                                backgroundDrawableBottom = pm.M(10.0f) + backgroundDrawableBottom;
                                            }
                                            i6 = backgroundDrawableBottom;
                                            if (nb2Var.lb) {
                                                h57Var.m = nb2Var;
                                            }
                                            i7 = h57Var.b;
                                            if (i7 != 0 || i5 < i7) {
                                                h57Var.b = i5;
                                            }
                                            i8 = h57Var.d;
                                            if (i8 != 0 || i6 > i8) {
                                                h57Var.d = i6;
                                            }
                                            i9 = h57Var.a;
                                            if (i9 != 0 || backgroundDrawableLeft < i9) {
                                                h57Var.a = backgroundDrawableLeft;
                                            }
                                            i10 = h57Var.c;
                                            if (i10 != 0 || backgroundDrawableRight > i10) {
                                                h57Var.c = backgroundDrawableRight;
                                            }
                                        } else {
                                            if (z3) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                            }
                                            h57Var.k = nb2Var.Y2();
                                            h57Var.l = nb2Var.X2();
                                            backgroundDrawableLeft = nb2Var.getBackgroundDrawableLeft() + nb2Var.getLeft();
                                            backgroundDrawableRight = nb2Var.getBackgroundDrawableRight() + nb2Var.getLeft();
                                            int backgroundDrawableTop2 = nb2Var.getBackgroundDrawableTop() + nb2Var.getPaddingTop() + nb2Var.getTop();
                                            int backgroundDrawableBottom2 = nb2Var.getBackgroundDrawableBottom() + nb2Var.getPaddingTop() + nb2Var.getTop();
                                            if ((nb2Var.getCurrentPosition().l & 4) == 0) {
                                            }
                                            i5 = backgroundDrawableTop2;
                                            if ((nb2Var.getCurrentPosition().l & 8) == 0) {
                                            }
                                            i6 = backgroundDrawableBottom2;
                                            if (nb2Var.lb) {
                                            }
                                            i7 = h57Var.b;
                                            if (i7 != 0) {
                                            }
                                            h57Var.b = i5;
                                            i8 = h57Var.d;
                                            if (i8 != 0) {
                                            }
                                            h57Var.d = i6;
                                            i9 = h57Var.a;
                                            if (i9 != 0) {
                                            }
                                            h57Var.a = backgroundDrawableLeft;
                                            i10 = h57Var.c;
                                            if (i10 != 0) {
                                            }
                                            h57Var.c = backgroundDrawableRight;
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
                            i57 i57Var2 = (i57) arrayList3.get(i19);
                            if (i57Var2 == null) {
                                f67Var = f67Var2;
                                i2 = i16;
                                arrayList = arrayList3;
                                pvVar = pvVar3;
                                i3 = i19;
                                i4 = childCount;
                            } else {
                                h57 h57Var2 = i57Var2.m;
                                float a2 = h57Var2.m.a2(z2);
                                float f2 = h57Var2.a + a2 + h57Var2.e;
                                float f3 = h57Var2.b + h57Var2.f;
                                float f4 = h57Var2.c + a2 + h57Var2.g;
                                float f5 = h57Var2.d + h57Var2.h;
                                if (!h57Var2.j) {
                                    f3 += h57Var2.m.getTranslationY();
                                    f5 += h57Var2.m.getTranslationY();
                                }
                                if (f3 < (-pm.M(20.0f))) {
                                    f3 = -pm.M(20.0f);
                                }
                                float f6 = f3;
                                if (f5 > pm.M(20.0f) + pvVar3.getMeasuredHeight()) {
                                    f5 = pm.M(20.0f) + pvVar3.getMeasuredHeight();
                                }
                                boolean z4 = (h57Var2.m.getScaleX() == 1.0f && h57Var2.m.getScaleY() == 1.0f) ? false : true;
                                if (z4) {
                                    canvas.save();
                                    f67Var = f67Var2;
                                    i = childCount;
                                    i2 = i16;
                                    canvas.scale(h57Var2.m.getScaleX(), h57Var2.m.getScaleY(), op1.x(f4, f2, 2.0f, f2), op1.x(f5, f6, 2.0f, f6));
                                } else {
                                    f67Var = f67Var2;
                                    i = childCount;
                                    i2 = i16;
                                }
                                arrayList = arrayList3;
                                float f7 = f5;
                                i3 = i19;
                                i4 = i;
                                pvVar = pvVar3;
                                h57Var2.m.K0(canvas, (int) f2, (int) f6, (int) f4, (int) f5, h57Var2.k, h57Var2.l, false, 0);
                                h57Var2.m = null;
                                h57Var2.o = i57Var2.c;
                                if (z4) {
                                    canvas.restore();
                                    for (int i20 = 0; i20 < i4; i20++) {
                                        View childAt5 = pvVar.getChildAt(i20);
                                        if (childAt5 instanceof nb2) {
                                            nb2 nb2Var2 = (nb2) childAt5;
                                            if (nb2Var2.getCurrentMessagesGroup() == i57Var2) {
                                                int left = nb2Var2.getLeft();
                                                int top = nb2Var2.getTop();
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
                            f67Var2 = f67Var;
                        }
                    }
                    i16++;
                    childCount = childCount;
                    f67Var2 = f67Var2;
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

    @Override // a89, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ke keVar;
        z89 N;
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    k42 k42Var = (k42) obj;
                    if (motionEvent.getY() < k42Var.N0 && (keVar = k42Var.h0) != null && keVar.getVisibility() == 0 && (N = N(0)) != null) {
                        if (motionEvent.getY() >= pm.M(32.0f) + Math.max(0, N.a.getTop())) {
                        }
                    }
                }
                break;
            case 22:
                if (!((tu4) obj).O) {
                    break;
                }
                break;
            case 23:
                sx4 sx4Var = (sx4) obj;
                if (motionEvent.getActionMasked() == 0) {
                    sx4Var.Q1 = motionEvent.getY() < ((float) (sx4Var.B0() + sx4Var.O1));
                    ValueAnimator valueAnimator = sx4Var.S1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                }
                break;
            case 27:
                if (!((y78) obj).j0) {
                    break;
                }
                break;
            case 28:
                if (motionEvent.getActionMasked() != 0 || motionEvent.getY() >= ((qe6) obj).e0) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01cd  */
    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        nb2 nb2Var;
        ImageReceiver avatarImage;
        boolean z;
        int y;
        int b;
        byte b2 = this.i3;
        Object obj = this.j3;
        switch (b2) {
            case 5:
                pg1 pg1Var = (pg1) obj;
                if (view instanceof ub2) {
                    canvas.save();
                    canvas.translate(view.getX(), view.getY());
                    ((ub2) view).a(canvas);
                    canvas.restore();
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if ((view instanceof nb2) && (avatarImage = (nb2Var = (nb2) view).getAvatarImage()) != null) {
                    if (!nb2Var.getMessageObject().Z) {
                        pg1Var.w.getClass();
                        if (RecyclerView.U(nb2Var) != -1) {
                            z = true;
                            if (!nb2Var.getMessageObject().Z) {
                                avatarImage.t0(false, false);
                                break;
                            } else {
                                int y2 = (int) view.getY();
                                if (nb2Var.k() && (b = pg1Var.w.W(view).b()) >= 0) {
                                    if (pg1Var.w.N(b + 1) != null) {
                                        avatarImage.t0(false, false);
                                        break;
                                    }
                                }
                                float checkBoxTranslation = nb2Var.getCheckBoxTranslation() + nb2Var.getSlidingOffsetX();
                                int layoutHeight = nb2Var.getLayoutHeight() + ((int) view.getY());
                                int measuredHeight = pg1Var.w.getMeasuredHeight() - pg1Var.w.getPaddingBottom();
                                if (layoutHeight > measuredHeight) {
                                    layoutHeight = measuredHeight;
                                }
                                if (nb2Var.g() && (r2 = pg1Var.w.W(view).b()) >= 0) {
                                    int i = 0;
                                    while (i < 20) {
                                        i++;
                                        int b3 = b3 - 1;
                                        z89 N = pg1Var.w.N(b3);
                                        if (N != null) {
                                            View view2 = N.a;
                                            int top = view2.getTop();
                                            if (view2 instanceof nb2) {
                                                nb2Var = (nb2) view2;
                                                if (nb2Var.g()) {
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
                                if (!nb2Var.k() && layoutHeight > (y = (int) (nb2Var.getY() + nb2Var.getMeasuredHeight()))) {
                                    layoutHeight = y;
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                    canvas.translate(checkBoxTranslation, 0.0f);
                                }
                                if (nb2Var.getCurrentMessagesGroup() != null && nb2Var.getCurrentMessagesGroup().m.j) {
                                    layoutHeight = (int) (layoutHeight - nb2Var.getTranslationY());
                                }
                                if (z) {
                                    avatarImage.P0 = layoutHeight - pm.M(44.0f);
                                }
                                if (nb2Var.a()) {
                                    avatarImage.setAlpha(nb2Var.getAlpha());
                                    canvas.scale(nb2Var.getScaleX(), nb2Var.getScaleY(), nb2Var.getPivotX() + nb2Var.getX(), nb2Var.getY() + (nb2Var.getHeight() >> 1));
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
                    if (!nb2Var.getMessageObject().Z) {
                    }
                }
                break;
            case 19:
                if (getAdapter() != ((oh4) obj).b0 || W(view).f != 1) {
                    break;
                }
                break;
            case 24:
                zb5 zb5Var = (zb5) view;
                vb5 vb5Var = (vb5) obj;
                mx mxVar = vb5Var.I1;
                ha5 ha5Var = vb5Var.S3;
                if (ha5Var.r == null && !vb5Var.C4.k()) {
                    zb5Var.setAlpha(1.0f);
                    zb5Var.setTranslationX(0.0f);
                    zb5Var.setTranslationY(0.0f);
                }
                pv pvVar = vb5Var.d4;
                zb5Var.getClass();
                pvVar.getClass();
                if (RecyclerView.U(zb5Var) != -1 || zb5Var.getRenderer() == null) {
                    if (zb5Var.getTranslationY() != 0.0f && zb5Var.getRenderer() != null && zb5Var.getRenderer().c != null) {
                        float top2 = mxVar.getTop() - getTop();
                        float measuredHeight2 = mxVar.getMeasuredHeight() + top2;
                        float f = ha5Var.c;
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
                if (!(view instanceof nb2)) {
                    break;
                } else {
                    nb2 nb2Var2 = (nb2) view;
                    boolean drawChild3 = super.drawChild(canvas, view, j);
                    nb2Var2.T0(canvas);
                    canvas.save();
                    canvas.translate(nb2Var2.getX(), nb2Var2.getY());
                    canvas.save();
                    canvas.scale(nb2Var2.getScaleX(), nb2Var2.getScaleY(), nb2Var2.getPivotX(), nb2Var2.getPivotY());
                    nb2Var2.e1(canvas, true);
                    nb2Var2.j3(true);
                    nb2Var2.i1(canvas);
                    if (nb2Var2.getCurrentMessagesGroup() == null || ((nb2Var2.getCurrentPosition() != null && (((nb2Var2.getCurrentPosition().l & nb2Var2.y()) != 0 && (nb2Var2.getCurrentPosition().l & 1) != 0) || (nb2Var2.getCurrentMessagesGroup() != null && nb2Var2.getCurrentMessagesGroup().i))) || nb2Var2.getTransitionParams().x0)) {
                        nb2Var2.R0(nb2Var2.getAlpha(), canvas, false);
                        nb2Var2.s1(canvas, nb2Var2.getAlpha(), null);
                        nb2Var2.W0(canvas, nb2Var2.getAlpha());
                    }
                    if (nb2Var2.getCurrentMessagesGroup() != null || nb2Var2.getTransitionParams().x0) {
                        nb2Var2.j1(canvas, nb2Var2.getAlpha());
                    }
                    if ((nb2Var2.getCurrentPosition() != null && nb2Var2.getCurrentPosition().h) || nb2Var2.getTransitionParams().x0) {
                        nb2Var2.D1(nb2Var2.getAlpha(), canvas, true);
                    }
                    nb2Var2.l1(canvas);
                    canvas.restore();
                    nb2Var2.getTransitionParams().d();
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
                View view = ((nf2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 27:
                super.invalidate();
                ((y78) obj).invalidate();
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.i3) {
            case 6:
                super.onAttachedToWindow();
                vd7 vd7Var = ((ku1) this.j3).f4;
                if (vd7Var != null) {
                    jq7.f(vd7Var.r).b(vd7Var, jq7.G5);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.i3) {
            case 6:
                super.onDetachedFromWindow();
                vd7 vd7Var = ((ku1) this.j3).f4;
                if (vd7Var != null) {
                    pm.r(vd7Var.I);
                    jq7.f(vd7Var.r).n(vd7Var, jq7.G5);
                    break;
                }
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((d22) obj).d.i3.b[0] - pm.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((x52) obj).b0 == null) {
                    break;
                }
                break;
            case 12:
                if (!((hd2) obj).L) {
                    break;
                }
                break;
            case 15:
                bx3 bx3Var = (bx3) obj;
                boolean h = aw2.e().h(motionEvent, bx3Var.b, bx3Var.f, this.r2);
                if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                    break;
                }
                break;
            case 16:
                if (getParent() != null && getParent().getParent() != null) {
                    getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1) || canScrollHorizontally(1));
                    ((d24) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                break;
            case 22:
                if (!((tu4) obj).O) {
                    break;
                }
                break;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        n57 n57Var;
        byte b = this.i3;
        int i6 = 0;
        Object[] objArr = 0;
        Object obj = this.j3;
        switch (b) {
            case 2:
                ((nz0) obj).z0();
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 5:
                pg1 pg1Var = (pg1) obj;
                if (pg1Var.w != null && pg1Var.y != null && (i5 = pg1Var.R0) >= 0) {
                    if (pg1Var.Q0 != 0) {
                        while (true) {
                            ng1 ng1Var = pg1Var.I;
                            if (i6 < ng1Var.d) {
                                if (i6 < ng1Var.f || i6 >= ng1Var.h) {
                                    n57Var = null;
                                } else {
                                    ArrayList arrayList = ng1Var.n.t0;
                                    n57Var = (n57) arrayList.get((arrayList.size() - (i6 - ng1Var.f)) - 1);
                                }
                                if (n57Var == null || n57Var.T != pg1Var.Q0) {
                                    i6++;
                                } else {
                                    i5 = i6;
                                }
                            }
                        }
                    }
                    pg1Var.y.h1(i5, pg1Var.S0, true);
                    pg1Var.R0 = -1;
                    pg1Var.Q0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.s0().s();
                break;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                k42 k42Var = (k42) obj;
                k42Var.A0();
                k42Var.x0();
                break;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                sx4 sx4Var = (sx4) obj;
                ValueAnimator valueAnimator = sx4Var.J1;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    G1();
                }
                sx4Var.G0();
                break;
            case 29:
                f67 f67Var = (f67) obj;
                int i7 = f67Var.a;
                if (f67Var.O) {
                    if (i7 != 0) {
                        B0(0);
                    }
                    f67Var.O = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                f67Var.j();
                pv pvVar = f67Var.f;
                if (f67Var.b0) {
                    if (pvVar.computeVerticalScrollRange() > pvVar.computeVerticalScrollExtent()) {
                        f67Var.postDelayed(new y57(f67Var, objArr == true ? 1 : 0), 0L);
                    }
                    f67Var.b0 = false;
                }
                if (f67Var.R && i7 == 0) {
                    int i8 = f67Var.P;
                    int i9 = f67Var.Q;
                    f67Var.R = false;
                    post(new nu((Object) this, i8, i9, (byte) 11));
                    break;
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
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

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.i3) {
            case 23:
                super.onSizeChanged(i, i2, i3, i4);
                for (int i5 = 0; i5 < getChildCount(); i5++) {
                    if (getChildAt(i5) instanceof ox4) {
                        getChildAt(i5).forceLayout();
                    }
                }
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.i3;
        Object obj = this.j3;
        byte b2 = 0;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((d22) obj).d.i3.b[0] - pm.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((x52) obj).b0 == null) {
                    break;
                }
                break;
            case 12:
                if (!((hd2) obj).L) {
                    break;
                }
                break;
            case 21:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    pm.i3(new sh4(this, b2), 250L);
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
                    ((f67) this.j3).e.U();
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
                x52 x52Var = (x52) obj;
                x52Var.invalidate();
                x52Var.d.q1(x52Var, i);
                w52 w52Var = x52Var.P;
                boolean z = true;
                int i2 = 0;
                boolean z2 = w52Var.y == null;
                if (z2) {
                    w52Var.y = w52Var.d();
                } else {
                    boolean[] d = w52Var.d();
                    if (d.length == w52Var.y.length) {
                        while (true) {
                            if (i2 >= d.length) {
                                z = z2;
                            } else if (d[i2] == w52Var.y[i2]) {
                                i2++;
                            }
                        }
                    }
                    z2 = z;
                }
                if (z2) {
                    w52Var.invalidate();
                    break;
                }
                break;
            case 11:
                break;
            case 29:
                ((f67) obj).e.F();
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

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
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
                if (!((qh4) obj).r1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 26:
                if (!((mx5) obj).s1) {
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
                ((yg4) this.j3).invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    private final void I1(int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pv(Object obj, Context context, ave aveVar, byte b) {
        super(context, aveVar);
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
