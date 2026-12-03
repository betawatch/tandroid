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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class su extends mc9 {
    public final /* synthetic */ byte f3;
    public final /* synthetic */ Object g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public su(s44 s44Var, Context context, q44 q44Var) {
        super(context, null);
        this.f3 = (byte) 16;
        this.g3 = s44Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(pl.M(4.0f));
        uub.l(this, 20, wtb.i6, this.o2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        ms msVar = new ms((byte) 6);
        msVar.i1(0);
        setLayoutManager(msVar);
        setAdapter(q44Var);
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
                x22 x22Var = ((k42) obj).d;
                return f >= ((float) ((pl.M(30.0f) + x22Var.f3.b[0]) + (!x22Var.l1 ? x22Var.T.c : 0)));
            case 11:
                x22 x22Var2 = ((u82) obj).d;
                return f >= ((float) ((pl.M(30.0f) + x22Var2.f3.b[0]) + (!x22Var2.l1 ? x22Var2.T.c : 0)));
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
                return view != ((y71) obj).X;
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
                return ((mz0) obj).z0(view, f, f2);
            case 18:
                if (((aj4) obj).n) {
                    int M = pl.M(6.0f);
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
                return i == i2 ? Integer.valueOf(wtb.p1(0.1f, wtb.v0(wtb.p7, stbVar))) : Integer.valueOf(wtb.v0(wtb.i6, stbVar));
            case 17:
                ArrayList arrayList = ((hi4) obj).Q;
                xh4 xh4Var = (i < 0 || i >= arrayList.size()) ? null : (xh4) arrayList.get(i);
                return (xh4Var == null || !xh4Var.l) ? Integer.valueOf(wtb.v0(wtb.i6, stbVar)) : Integer.valueOf(wtb.p1(0.12f, wtb.v0(wtb.p7, stbVar)));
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
        od6 od6Var;
        q97 q97Var;
        int i;
        int i2;
        ArrayList arrayList;
        int i3;
        float f;
        int i4;
        su suVar;
        p87 currentMessagesGroup;
        int i5;
        int backgroundDrawableLeft;
        int backgroundDrawableRight;
        int backgroundDrawableTop;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        p87 currentMessagesGroup2;
        View view;
        byte b = this.f3;
        float f2 = 0.0f;
        float f3 = 2.0f;
        boolean z = false;
        Object obj = this.g3;
        switch (b) {
            case 1:
                ty1 ty1Var = (ty1) obj;
                su suVar2 = ty1Var.c;
                if (suVar2.getLayoutManager() != null && suVar2.getAdapter() != null && suVar2.getAdapter().b() != 0) {
                    float M = ty1Var.h - pl.M(8.0f);
                    ty1Var.e = M - pl.M(16.0f);
                    hm0 hm0Var = ty1Var.r;
                    if (hm0Var != null) {
                        hm0Var.draw(canvas);
                    }
                    RectF rectF = pl.P;
                    rectF.set((getMeasuredWidth() / 2.0f) - pl.M(12.0f), M - pl.M(4.0f), (getMeasuredWidth() / 2.0f) + pl.M(12.0f), M);
                    canvas.drawRoundRect(rectF, pl.M(4.0f), pl.M(4.0f), ty1Var.d);
                    super.dispatchDraw(canvas);
                    break;
                } else {
                    super.dispatchDraw(canvas);
                    break;
                }
                break;
            case 4:
                super.dispatchDraw(canvas);
                ((k91) obj).G = false;
                break;
            case 19:
                if (getAdapter() == ((uj4) obj).V) {
                    for (int i11 = 0; i11 < getChildCount(); i11++) {
                        if (U(getChildAt(i11)).f == 1) {
                            canvas.save();
                            canvas.translate(getChildAt(i11).getX(), (getChildAt(i11).getY() - getChildAt(i11).getMeasuredHeight()) + pl.M(2.0f));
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
                zf5 zf5Var = (zf5) obj;
                if (zf5Var.A0 != null && zf5Var.B0 >= 1.0f) {
                    canvas.save();
                    int measuredHeight = zf5Var.A0.getMeasuredHeight();
                    aVar = ((e) zf5Var).actionBar;
                    canvas.translate(0.0f, -(measuredHeight - aVar.getMeasuredHeight()));
                    zf5Var.A0.draw(canvas);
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
                            if (!(childAt instanceof jd6) || (od6Var = ((jd6) childAt).L) == null) {
                                i13++;
                            } else {
                                i12 = od6Var.a;
                            }
                        }
                    }
                }
                if (i12 > ba8Var.G) {
                    ba8Var.G = i12;
                    to2 to2Var = ba8Var.j0.R1;
                    if (to2Var != null) {
                        to2Var.setCount(ba8Var.getUnreadMessagesCount());
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 25:
                wg6 wg6Var = (wg6) obj;
                RectF rectF2 = wg6Var.a0;
                if (wg6Var.Z != null) {
                    int M2 = pl.M(12.0f);
                    wg6Var.Z.setBounds(-M2, wg6Var.b0 - M2, getWidth() + M2, getHeight() + M2);
                    wg6Var.Z.draw(canvas);
                    byte b2 = wg6Var.N0;
                    if (b2 == 0 || b2 == 1) {
                        int M3 = pl.M(36.0f);
                        rectF2.set((getWidth() - M3) / 2.0f, pl.M(10.0f) + wg6Var.b0, (getWidth() + M3) / 2.0f, pl.M(4.0f) + r7);
                        wtb.s0.setColor(wg6Var.getThemedColor(wtb.zj));
                        canvas.drawRoundRect(rectF2, pl.M(2.0f), pl.M(2.0f), wtb.s0);
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 26:
                int i14 = 1;
                q97 q97Var2 = (q97) obj;
                x91 x91Var = q97Var2.b;
                for (int i15 = 0; i15 < getChildCount(); i15++) {
                    View childAt2 = getChildAt(i15);
                    if (childAt2 instanceof md2) {
                        ((md2) childAt2).B3(x91Var.getMeasuredWidth(), x91Var.getBackgroundSizeY());
                    }
                }
                int childCount = getChildCount();
                p87 p87Var = null;
                for (int i16 = 0; i16 < childCount; i16++) {
                    View childAt3 = getChildAt(i16);
                    if ((childAt3 instanceof md2) && ((currentMessagesGroup2 = ((md2) childAt3).getCurrentMessagesGroup()) == null || currentMessagesGroup2 != p87Var)) {
                        p87Var = currentMessagesGroup2;
                    }
                }
                int i17 = 0;
                while (i17 < 3) {
                    w97 w97Var = q97Var2.d0;
                    ArrayList arrayList2 = w97Var.F;
                    su suVar3 = q97Var2.f;
                    w97Var.F.clear();
                    int i18 = 2;
                    if (i17 != 2 || suVar3.W1) {
                        int i19 = z ? 1 : 0;
                        ?? r15 = z;
                        while (i19 < childCount) {
                            View childAt4 = suVar3.getChildAt(i19);
                            if (childAt4 instanceof md2) {
                                md2 md2Var = (md2) childAt4;
                                if (childAt4.getY() <= suVar3.getHeight() && childAt4.getY() + childAt4.getHeight() >= f2 && (currentMessagesGroup = md2Var.getCurrentMessagesGroup()) != null) {
                                    o87 o87Var = currentMessagesGroup.m;
                                    if (i17 == 0) {
                                        i5 = i14;
                                        if (currentMessagesGroup.d.size() == i5) {
                                        }
                                    } else {
                                        i5 = i14;
                                    }
                                    if ((i17 != i5 || o87Var.i) && ((i17 != 0 || !md2Var.getMessageObject().Z) && (i17 != 1 || md2Var.getMessageObject().Z))) {
                                        boolean z2 = md2Var.Pa;
                                        if (i17 == i18) {
                                            if (!z2) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                                o87Var.a = r15;
                                                o87Var.b = r15;
                                                o87Var.c = r15;
                                                o87Var.d = r15;
                                                o87Var.l = r15;
                                                o87Var.k = r15;
                                                o87Var.m = md2Var;
                                                arrayList2.add(currentMessagesGroup);
                                            }
                                            o87Var.k = md2Var.L2();
                                            o87Var.l = md2Var.K2();
                                            backgroundDrawableLeft = md2Var.getBackgroundDrawableLeft() + md2Var.getLeft();
                                            backgroundDrawableRight = md2Var.getBackgroundDrawableRight() + md2Var.getLeft();
                                            backgroundDrawableTop = md2Var.getBackgroundDrawableTop() + md2Var.getPaddingTop() + md2Var.getTop();
                                            int backgroundDrawableBottom = md2Var.getBackgroundDrawableBottom() + md2Var.getPaddingTop() + md2Var.getTop();
                                            if ((md2Var.getCurrentPosition().l & 4) == 0) {
                                                backgroundDrawableTop -= pl.M(10.0f);
                                            }
                                            if ((md2Var.getCurrentPosition().l & 8) == 0) {
                                                backgroundDrawableBottom = pl.M(10.0f) + backgroundDrawableBottom;
                                            }
                                            i6 = backgroundDrawableBottom;
                                            if (md2Var.Pa) {
                                                o87Var.m = md2Var;
                                            }
                                            i7 = o87Var.b;
                                            if (i7 != 0 || backgroundDrawableTop < i7) {
                                                o87Var.b = backgroundDrawableTop;
                                            }
                                            i8 = o87Var.d;
                                            if (i8 != 0 || i6 > i8) {
                                                o87Var.d = i6;
                                            }
                                            i9 = o87Var.a;
                                            if (i9 != 0 || backgroundDrawableLeft < i9) {
                                                o87Var.a = backgroundDrawableLeft;
                                            }
                                            i10 = o87Var.c;
                                            if (i10 != 0 || backgroundDrawableRight > i10) {
                                                o87Var.c = backgroundDrawableRight;
                                            }
                                        } else {
                                            if (z2) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                            }
                                            o87Var.k = md2Var.L2();
                                            o87Var.l = md2Var.K2();
                                            backgroundDrawableLeft = md2Var.getBackgroundDrawableLeft() + md2Var.getLeft();
                                            backgroundDrawableRight = md2Var.getBackgroundDrawableRight() + md2Var.getLeft();
                                            backgroundDrawableTop = md2Var.getBackgroundDrawableTop() + md2Var.getPaddingTop() + md2Var.getTop();
                                            int backgroundDrawableBottom2 = md2Var.getBackgroundDrawableBottom() + md2Var.getPaddingTop() + md2Var.getTop();
                                            if ((md2Var.getCurrentPosition().l & 4) == 0) {
                                            }
                                            if ((md2Var.getCurrentPosition().l & 8) == 0) {
                                            }
                                            i6 = backgroundDrawableBottom2;
                                            if (md2Var.Pa) {
                                            }
                                            i7 = o87Var.b;
                                            if (i7 != 0) {
                                            }
                                            o87Var.b = backgroundDrawableTop;
                                            i8 = o87Var.d;
                                            if (i8 != 0) {
                                            }
                                            o87Var.d = i6;
                                            i9 = o87Var.a;
                                            if (i9 != 0) {
                                            }
                                            o87Var.a = backgroundDrawableLeft;
                                            i10 = o87Var.c;
                                            if (i10 != 0) {
                                            }
                                            o87Var.c = backgroundDrawableRight;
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
                            p87 p87Var2 = (p87) arrayList3.get(i20);
                            if (p87Var2 == null) {
                                q97Var = q97Var2;
                                i2 = i17;
                                arrayList = arrayList3;
                                i3 = i20;
                                f = f3;
                                i4 = childCount;
                                suVar = suVar3;
                            } else {
                                o87 o87Var2 = p87Var2.m;
                                float U1 = o87Var2.m.U1(true);
                                float f4 = o87Var2.a + U1 + o87Var2.e;
                                float f5 = o87Var2.b + o87Var2.f;
                                float f6 = o87Var2.g + o87Var2.c + U1;
                                float f7 = o87Var2.d + o87Var2.h;
                                if (!o87Var2.j) {
                                    f5 += o87Var2.m.getTranslationY();
                                    f7 += o87Var2.m.getTranslationY();
                                }
                                if (f5 < (-pl.M(20.0f))) {
                                    f5 = -pl.M(20.0f);
                                }
                                float f8 = f5;
                                if (f7 > pl.M(20.0f) + suVar3.getMeasuredHeight()) {
                                    f7 = pl.M(20.0f) + suVar3.getMeasuredHeight();
                                }
                                float f9 = f7;
                                boolean z3 = (o87Var2.m.getScaleX() == 1.0f && o87Var2.m.getScaleY() == 1.0f) ? false : true;
                                if (z3) {
                                    canvas.save();
                                    q97Var = q97Var2;
                                    i = childCount;
                                    i2 = i17;
                                    canvas.scale(o87Var2.m.getScaleX(), o87Var2.m.getScaleY(), dq1.z(f6, f4, f3, f4), dq1.z(f9, f8, f3, f8));
                                } else {
                                    q97Var = q97Var2;
                                    i = childCount;
                                    i2 = i17;
                                }
                                arrayList = arrayList3;
                                i3 = i20;
                                f = f3;
                                i4 = i;
                                suVar = suVar3;
                                o87Var2.m.K0(canvas, (int) f4, (int) f8, (int) f6, (int) f9, o87Var2.k, o87Var2.l, false, 0);
                                o87Var2.m = null;
                                o87Var2.o = p87Var2.c;
                                if (z3) {
                                    canvas.restore();
                                    for (int i21 = 0; i21 < i4; i21++) {
                                        View childAt5 = suVar.getChildAt(i21);
                                        if (childAt5 instanceof md2) {
                                            md2 md2Var2 = (md2) childAt5;
                                            if (md2Var2.getCurrentMessagesGroup() == p87Var2) {
                                                int left = md2Var2.getLeft();
                                                int top = md2Var2.getTop();
                                                childAt5.setPivotX(((f6 - f4) / f) + (f4 - left));
                                                childAt5.setPivotY(((f9 - f8) / f) + (f8 - top));
                                            }
                                        }
                                    }
                                }
                            }
                            suVar3 = suVar;
                            childCount = i4;
                            f3 = f;
                            i17 = i2;
                            arrayList3 = arrayList;
                            i20 = i3 + 1;
                            q97Var2 = q97Var;
                        }
                    }
                    i17++;
                    childCount = childCount;
                    f3 = f3;
                    q97Var2 = q97Var2;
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
                w86 w86Var = g98Var.b;
                if (!g98Var.f.isEmpty()) {
                    float e = g98Var.e.e(false, g98Var.d);
                    double d = e;
                    int j = Utilities.j((int) Math.floor(d), r9.size() - 1, 0);
                    int j2 = Utilities.j((int) Math.ceil(d), r9.size() - 1, 0);
                    View m = w86Var.m(j);
                    View m2 = w86Var.m(j2);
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
                    pl.X1(e - j, rectF5, rectF4, rectF3);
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
        hd hdVar;
        pd9 L;
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    d62 d62Var = (d62) obj;
                    if (motionEvent.getY() < d62Var.K0 && (hdVar = d62Var.e0) != null && hdVar.getVisibility() == 0 && (L = L(0)) != null && motionEvent.getY() >= pl.M(32.0f) + Math.max(0, L.a.getTop())) {
                    }
                }
                break;
            case 22:
                if (!((tw4) obj).L) {
                    break;
                }
                break;
            case 24:
                if (!((ba8) obj).g0) {
                    break;
                }
                break;
            case 25:
                if (motionEvent.getActionMasked() != 0 || motionEvent.getY() >= ((wg6) obj).b0) {
                    break;
                }
                break;
            case 28:
                s99 s99Var = (s99) obj;
                byte b2 = 1;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && s99Var.getPullingLeftProgress() > 0.95f) {
                        s99Var.o();
                    } else if (s99Var.C0 != 0.0f) {
                        ValueAnimator valueAnimator = s99Var.z0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(s99Var.C0, 0.0f);
                        s99Var.z0 = ofFloat;
                        ofFloat.addUpdateListener(new p89(s99Var, b2));
                        s99Var.z0.setDuration(150L);
                        s99Var.z0.start();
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
        md2 md2Var;
        ImageReceiver avatarImage;
        boolean z;
        int y;
        int b;
        byte b2 = this.f3;
        Object obj = this.g3;
        switch (b2) {
            case 5:
                yg1 yg1Var = (yg1) obj;
                if (view instanceof ud2) {
                    canvas.save();
                    canvas.translate(view.getX(), view.getY());
                    ((ud2) view).a(canvas);
                    canvas.restore();
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if ((view instanceof md2) && (avatarImage = (md2Var = (md2) view).getAvatarImage()) != null) {
                    if (!md2Var.getMessageObject().Z) {
                        yg1Var.w.getClass();
                        if (RecyclerView.S(md2Var) != -1) {
                            z = true;
                            if (!md2Var.getMessageObject().Z) {
                                avatarImage.v0(false, false);
                                break;
                            } else {
                                int y2 = (int) view.getY();
                                if (md2Var.n() && (b = yg1Var.w.U(view).b()) >= 0) {
                                    if (yg1Var.w.L(b + 1) != null) {
                                        avatarImage.v0(false, false);
                                        break;
                                    }
                                }
                                float checkBoxTranslation = md2Var.getCheckBoxTranslation() + md2Var.getSlidingOffsetX();
                                int layoutHeight = md2Var.getLayoutHeight() + ((int) view.getY());
                                int measuredHeight = yg1Var.w.getMeasuredHeight() - yg1Var.w.getPaddingBottom();
                                if (layoutHeight > measuredHeight) {
                                    layoutHeight = measuredHeight;
                                }
                                if (md2Var.j() && (r13 = yg1Var.w.U(view).b()) >= 0) {
                                    int i = 0;
                                    while (i < 20) {
                                        i++;
                                        int b3 = b3 - 1;
                                        pd9 L = yg1Var.w.L(b3);
                                        if (L != null) {
                                            View view2 = L.a;
                                            int top = view2.getTop();
                                            if (view2 instanceof md2) {
                                                md2Var = (md2) view2;
                                                if (md2Var.j()) {
                                                    y2 = top;
                                                }
                                            }
                                            y2 = top;
                                        }
                                    }
                                }
                                if (layoutHeight - pl.M(48.0f) < y2) {
                                    layoutHeight = pl.M(48.0f) + y2;
                                }
                                if (!md2Var.n() && layoutHeight > (y = (int) (md2Var.getY() + md2Var.getMeasuredHeight()))) {
                                    layoutHeight = y;
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                    canvas.translate(checkBoxTranslation, 0.0f);
                                }
                                if (md2Var.getCurrentMessagesGroup() != null && md2Var.getCurrentMessagesGroup().m.j) {
                                    layoutHeight = (int) (layoutHeight - md2Var.getTranslationY());
                                }
                                if (z) {
                                    avatarImage.M0 = layoutHeight - pl.M(44.0f);
                                }
                                if (md2Var.a()) {
                                    avatarImage.setAlpha(md2Var.getAlpha());
                                    canvas.scale(md2Var.getScaleX(), md2Var.getScaleY(), md2Var.getPivotX() + md2Var.getX(), md2Var.getY() + (md2Var.getHeight() >> 1));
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
                    if (!md2Var.getMessageObject().Z) {
                    }
                }
                break;
            case 19:
                if (getAdapter() != ((uj4) obj).V || U(view).f != 1) {
                    break;
                }
                break;
            case 26:
                if (!(view instanceof md2)) {
                    break;
                } else {
                    md2 md2Var2 = (md2) view;
                    boolean drawChild2 = super.drawChild(canvas, view, j);
                    md2Var2.S0(canvas);
                    canvas.save();
                    canvas.translate(md2Var2.getX(), md2Var2.getY());
                    canvas.save();
                    canvas.scale(md2Var2.getScaleX(), md2Var2.getScaleY(), md2Var2.getPivotX(), md2Var2.getPivotY());
                    md2Var2.c1(canvas, true);
                    md2Var2.V2(true);
                    md2Var2.g1(canvas);
                    if (md2Var2.getCurrentMessagesGroup() == null || ((md2Var2.getCurrentPosition() != null && (((md2Var2.getCurrentPosition().l & md2Var2.F()) != 0 && (md2Var2.getCurrentPosition().l & 1) != 0) || (md2Var2.getCurrentMessagesGroup() != null && md2Var2.getCurrentMessagesGroup().i))) || md2Var2.getTransitionParams().x0)) {
                        md2Var2.Q0(md2Var2.getAlpha(), canvas, false);
                        md2Var2.q1(canvas, md2Var2.getAlpha(), null);
                        md2Var2.V0(canvas, md2Var2.getAlpha());
                    }
                    if (md2Var2.getCurrentMessagesGroup() != null || md2Var2.getTransitionParams().x0) {
                        md2Var2.h1(canvas, md2Var2.getAlpha());
                    }
                    if ((md2Var2.getCurrentPosition() != null && md2Var2.getCurrentPosition().h) || md2Var2.getTransitionParams().x0) {
                        md2Var2.A1(md2Var2.getAlpha(), canvas, true);
                    }
                    md2Var2.j1(canvas);
                    canvas.restore();
                    md2Var2.getTransitionParams().d();
                    canvas.restore();
                    break;
                }
                break;
            case 28:
                ga9 ga9Var = ((s99) obj).m0;
                if (ga9Var == null || !(view instanceof q99) || !((q99) view).e.equals(ga9Var)) {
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
                View view = ((sh2) obj).fragmentView;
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
                    ((q97) this.g3).e.U();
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
            case 26:
                ((q97) obj).e.F();
                break;
        }
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.f3) {
            case 6:
                super.onAttachedToWindow();
                eh7 eh7Var = ((cw1) this.g3).b4;
                if (eh7Var != null) {
                    es7.f(eh7Var.r).b(eh7Var, es7.A5);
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
                eh7 eh7Var = ((cw1) this.g3).b4;
                if (eh7Var != null) {
                    pl.r(eh7Var.F);
                    es7.f(eh7Var.r).n(eh7Var, es7.A5);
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
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((v32) obj).d.f3.b[0] - pl.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((q72) obj).V == null) {
                    break;
                }
                break;
            case 12:
                if (!((hf2) obj).I) {
                    break;
                }
                break;
            case 15:
                my3 my3Var = (my3) obj;
                boolean h = py2.e().h(motionEvent, my3Var.b, my3Var.f, this.o2);
                if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                    break;
                }
                break;
            case 16:
                if (getParent() != null && getParent().getParent() != null) {
                    getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1) || canScrollHorizontally(1));
                    ((s44) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                break;
            case 22:
                if (!((tw4) obj).L) {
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
        u87 u87Var;
        byte b = this.f3;
        int i6 = 0;
        Object[] objArr = 0;
        Object obj = this.g3;
        switch (b) {
            case 2:
                ((mz0) obj).y0();
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 5:
                yg1 yg1Var = (yg1) obj;
                if (yg1Var.w != null && yg1Var.y != null && (i5 = yg1Var.O0) >= 0) {
                    if (yg1Var.N0 != 0) {
                        while (true) {
                            vg1 vg1Var = yg1Var.F;
                            if (i6 < vg1Var.d) {
                                if (i6 < vg1Var.f || i6 >= vg1Var.h) {
                                    u87Var = null;
                                } else {
                                    ArrayList arrayList = vg1Var.n.q0;
                                    u87Var = (u87) arrayList.get((arrayList.size() - (i6 - vg1Var.f)) - 1);
                                }
                                if (u87Var == null || u87Var.T != yg1Var.N0) {
                                    i6++;
                                } else {
                                    i5 = i6;
                                }
                            }
                        }
                    }
                    yg1Var.y.h1(i5, yg1Var.P0, true);
                    yg1Var.O0 = -1;
                    yg1Var.N0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.r0().r();
                break;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                d62 d62Var = (d62) obj;
                d62Var.z0();
                d62Var.w0();
                break;
            case 26:
                q97 q97Var = (q97) obj;
                int i7 = q97Var.a;
                if (q97Var.L) {
                    if (i7 != 0) {
                        z0(0);
                    }
                    q97Var.L = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                q97Var.j();
                su suVar = q97Var.f;
                if (q97Var.V) {
                    if (suVar.computeVerticalScrollRange() > suVar.computeVerticalScrollExtent()) {
                        q97Var.postDelayed(new h97(q97Var, objArr == true ? 1 : 0), 0L);
                    }
                    q97Var.V = false;
                }
                if (q97Var.O && i7 == 0) {
                    int i8 = q97Var.M;
                    int i9 = q97Var.N;
                    q97Var.O = false;
                    post(new ot((Object) this, i8, i9, (byte) 12));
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
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((v32) obj).d.f3.b[0] - pl.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((q72) obj).V == null) {
                    break;
                }
                break;
            case 12:
                if (!((hf2) obj).I) {
                    break;
                }
                break;
            case 21:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    pl.f3(new yx3((Object) this, (byte) 27), 250L);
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
                if (!((zu) obj).r) {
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
    public /* synthetic */ su(Object obj, Context context, stb stbVar, byte b) {
        super(context, stbVar);
        this.f3 = b;
        this.g3 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ su(byte b, Context context, Object obj) {
        super(context, null);
        this.f3 = b;
        this.g3 = obj;
    }
}
