// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cr1 extends a89 implements u3b {
    public final eoa A3;
    public final jl4 B3;
    public final eoa C3;
    public final jl4 D3;
    public final eoa E3;
    public boolean F3;
    private Path G3;
    public boolean H3;
    public int I3;
    public final /* synthetic */ ku1 J3;
    public final /* synthetic */ ku1 i3;
    public final d8a j3;
    public int k3;
    public final ArrayList l3;
    public final ArrayList m3;
    public final ArrayList n3;
    public final ArrayList o3;
    public final ArrayList p3;
    public int q3;
    public int r3;
    public int s3;
    public long t3;
    public float u3;
    public float v3;
    public boolean w3;
    public final float x3;
    public final Paint y3;
    public final jl4 z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cr1(ku1 ku1Var, Context context, iu1 iu1Var) {
        super(context, iu1Var);
        this.J3 = ku1Var;
        this.i3 = ku1Var;
        this.j3 = new d8a(ku1Var.Na);
        this.l3 = new ArrayList();
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new ArrayList();
        this.p3 = new ArrayList(10);
        this.x3 = 2000.0f;
        final byte b = 1;
        Paint paint = new Paint(1);
        this.y3 = paint;
        jl4 jl4Var = new jl4(0.0f);
        this.z3 = jl4Var;
        eoa eoaVar = new eoa(jl4Var);
        eoaVar.h = 0.0f;
        eoaVar.g = 2000.0f;
        eoaVar.m = op1.k(0.0f, 1500.0f, 1.0f);
        final byte b2 = 0;
        eoaVar.b(new gt3(this) { // from class: ar1
            public final /* synthetic */ cr1 b;

            {
                this.b = this;
            }

            @Override // gt3
            public final void a(eoa eoaVar2, float f, float f2) {
                byte b3 = b2;
                cr1 cr1Var = this.b;
                switch (b3) {
                    case 0:
                        cr1Var.invalidate();
                        break;
                    case 1:
                        cr1Var.invalidate();
                        break;
                    default:
                        cr1Var.invalidate();
                        break;
                }
            }
        });
        this.A3 = eoaVar;
        jl4 jl4Var2 = new jl4(0.0f);
        this.B3 = jl4Var2;
        eoa eoaVar2 = new eoa(jl4Var2);
        eoaVar2.h = 0.0f;
        eoaVar2.m = op1.k(0.0f, 400.0f, 0.5f);
        eoaVar2.b(new gt3(this) { // from class: ar1
            public final /* synthetic */ cr1 b;

            {
                this.b = this;
            }

            @Override // gt3
            public final void a(eoa eoaVar22, float f, float f2) {
                byte b3 = b;
                cr1 cr1Var = this.b;
                switch (b3) {
                    case 0:
                        cr1Var.invalidate();
                        break;
                    case 1:
                        cr1Var.invalidate();
                        break;
                    default:
                        cr1Var.invalidate();
                        break;
                }
            }
        });
        this.C3 = eoaVar2;
        jl4 jl4Var3 = new jl4(0.0f);
        this.D3 = jl4Var3;
        eoa eoaVar3 = new eoa(jl4Var3);
        eoaVar3.h = 0.0f;
        eoaVar3.m = op1.k(0.0f, 200.0f, 1.0f);
        final byte b3 = 2;
        eoaVar3.b(new gt3(this) { // from class: ar1
            public final /* synthetic */ cr1 b;

            {
                this.b = this;
            }

            @Override // gt3
            public final void a(eoa eoaVar22, float f, float f2) {
                byte b32 = b3;
                cr1 cr1Var = this.b;
                switch (b32) {
                    case 0:
                        cr1Var.invalidate();
                        break;
                    case 1:
                        cr1Var.invalidate();
                        break;
                    default:
                        cr1Var.invalidate();
                        break;
                }
            }
        });
        this.E3 = eoaVar3;
        this.G3 = new Path();
        this.I3 = 0;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(pm.M(2.0f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x03f6, code lost:
    
        if (r2.d.size() != 1) goto L167;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I1(Canvas canvas, RectF rectF) {
        int i;
        ku1 ku1Var;
        float f;
        int i2;
        int i3;
        int i4;
        i57 i57Var;
        int i5;
        boolean z;
        int i6;
        i57 currentMessagesGroup;
        boolean z2;
        i57 i57Var2;
        float f2;
        int i7;
        i57 i57Var3;
        cr1 cr1Var = this;
        Canvas canvas2 = canvas;
        int childCount = cr1Var.getChildCount();
        i57 i57Var4 = null;
        int i8 = 0;
        while (true) {
            i = 8;
            ku1Var = cr1Var.J3;
            if (i8 >= childCount) {
                f = 2.0f;
                i2 = 2;
                break;
            }
            f = 2.0f;
            View childAt = cr1Var.getChildAt(i8);
            i2 = 2;
            if (childAt.getVisibility() != 4 && childAt.getVisibility() != 8 && !ku1Var.ib(childAt, rectF)) {
                if (childAt instanceof ub2) {
                    canvas2.save();
                    canvas2.translate(childAt.getX(), childAt.getY());
                    ((ub2) childAt).a(canvas2);
                    canvas2.restore();
                } else if (ku1Var.H0.n && (childAt instanceof pr0)) {
                    float measuredHeight = ((((cr1Var.getMeasuredHeight() - ku1Var.Y9) - ku1Var.kb) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + ku1Var.Y9;
                    if (!((pr0) childAt).M && !ku1Var.E0.Z1) {
                        if (childAt.getTop() > measuredHeight) {
                            childAt.setTranslationY(measuredHeight - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else if (childAt instanceof fif) {
                    float measuredHeight2 = ((((cr1Var.getMeasuredHeight() - ku1Var.Y9) - ku1Var.kb) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + ku1Var.Y9;
                    if (!((fif) childAt).T && !ku1Var.E0.Z1) {
                        if (childAt.getTop() > measuredHeight2) {
                            childAt.setTranslationY(measuredHeight2 - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else if (childAt instanceof nb2) {
                    nb2 nb2Var = (nb2) childAt;
                    i57 currentMessagesGroup2 = nb2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 == null || currentMessagesGroup2 != i57Var4) {
                        f57 currentPosition = nb2Var.getCurrentPosition();
                        l47 backgroundDrawable = nb2Var.getBackgroundDrawable();
                        z2 = true;
                        if ((backgroundDrawable.f || nb2Var.N2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                            boolean z3 = nb2Var.D6;
                            ave aveVar = cr1Var.r2;
                            d8a d8aVar = cr1Var.j3;
                            if (z3 || nb2Var.E6) {
                                i57Var2 = currentMessagesGroup2;
                                if (currentPosition == null) {
                                    Paint c = aveVar != null ? aveVar.c("paintChatMessageBackgroundSelected") : null;
                                    if (c == null) {
                                        c = eve.W0("paintChatMessageBackgroundSelected");
                                    }
                                    iu1 iu1Var = ku1Var.Na;
                                    boolean z4 = ((iu1Var != null && iu1Var.j) || c == null || yda.B0) ? false : true;
                                    if (z4) {
                                        f2 = 0.0f;
                                        d8aVar.c(cr1Var.getMeasuredWidth(), ku1Var.q1.getBackgroundSizeY(), 0.0f, ku1Var.u7(nb2Var.getTranslationY()));
                                    } else {
                                        c = eve.Y1;
                                        c.setColor(yda.B0 ? eve.q1(0.83f, eve.u0(eve.sd, iu1Var)) : eve.u0(eve.sd, aveVar));
                                        f2 = 0.0f;
                                    }
                                    Paint paint = c;
                                    canvas2.save();
                                    canvas2.translate(f2, nb2Var.getTranslationY());
                                    if (z4) {
                                        RectF rectF2 = pm.P;
                                        rectF2.set(f2, nb2Var.getTop(), cr1Var.getMeasuredWidth(), nb2Var.getBottom());
                                        canvas2.drawRect(rectF2, d8aVar.b(nb2Var.getAlpha() * nb2Var.getHighlightAlpha(), 3));
                                    } else {
                                        int alpha = paint.getAlpha();
                                        paint.setAlpha((int) (nb2Var.getAlpha() * nb2Var.getHighlightAlpha() * alpha));
                                        canvas2.drawRect(0.0f, nb2Var.getTop() - nb2Var.getCompactMessageSpacing(), cr1Var.getMeasuredWidth(), nb2Var.getBottom(), paint);
                                        paint.setAlpha(alpha);
                                    }
                                    canvas2.restore();
                                }
                            } else {
                                int y = (int) nb2Var.getY();
                                canvas2.save();
                                if (currentPosition == null) {
                                    y -= nb2Var.getCompactMessageSpacing();
                                    i7 = nb2Var.getCompactMessageSpacing() + nb2Var.getMeasuredHeight();
                                    i57Var2 = currentMessagesGroup2;
                                } else {
                                    int measuredHeight3 = nb2Var.getMeasuredHeight() + y;
                                    long j = 0;
                                    float f3 = 0.0f;
                                    float f4 = 0.0f;
                                    int i9 = 0;
                                    while (i9 < childCount) {
                                        View childAt2 = cr1Var.getChildAt(i9);
                                        int i10 = i9;
                                        if (childAt2 instanceof nb2) {
                                            nb2 nb2Var2 = (nb2) childAt2;
                                            if (nb2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                                l47 backgroundDrawable2 = nb2Var2.getBackgroundDrawable();
                                                i57Var3 = currentMessagesGroup2;
                                                int min = Math.min(y, (int) nb2Var2.getY());
                                                int max = Math.max(measuredHeight3, nb2Var2.getMeasuredHeight() + ((int) nb2Var2.getY()));
                                                y = min;
                                                long j2 = backgroundDrawable2.l;
                                                if (j2 > j) {
                                                    float x = nb2Var2.getX() + backgroundDrawable2.h;
                                                    f4 = nb2Var2.getY() + backgroundDrawable2.i;
                                                    f3 = x;
                                                    j = j2;
                                                }
                                                measuredHeight3 = max;
                                                i9 = i10 + 1;
                                                currentMessagesGroup2 = i57Var3;
                                            }
                                        }
                                        i57Var3 = currentMessagesGroup2;
                                        i9 = i10 + 1;
                                        currentMessagesGroup2 = i57Var3;
                                    }
                                    i57Var2 = currentMessagesGroup2;
                                    backgroundDrawable.j = f3;
                                    backgroundDrawable.k = f4 - y;
                                    i7 = measuredHeight3 - y;
                                }
                                int i11 = y + i7;
                                canvas2.clipRect(0, y, cr1Var.getMeasuredWidth(), i11);
                                Paint c2 = aveVar != null ? aveVar.c("paintChatMessageBackgroundSelected") : null;
                                if (c2 == null) {
                                    c2 = eve.W0("paintChatMessageBackgroundSelected");
                                }
                                iu1 iu1Var2 = ku1Var.Na;
                                if (iu1Var2 == null || iu1Var2.j || c2 == null || yda.B0) {
                                    backgroundDrawable.b = null;
                                    backgroundDrawable.a.setColor(yda.B0 ? eve.q1(0.83f, eve.u0(eve.sd, iu1Var2)) : eve.u0(eve.sd, aveVar));
                                } else {
                                    d8aVar.c(cr1Var.getMeasuredWidth(), ku1Var.q1.getBackgroundSizeY(), 0.0f, ku1Var.u7(0.0f));
                                    backgroundDrawable.b = d8aVar.b(1.0f, 3);
                                }
                                backgroundDrawable.setBounds(0, y, cr1Var.getMeasuredWidth(), i11);
                                backgroundDrawable.draw(canvas2);
                                canvas2.restore();
                            }
                        } else {
                            i57Var2 = currentMessagesGroup2;
                        }
                        i57Var4 = i57Var2;
                    } else {
                        i57Var2 = currentMessagesGroup2;
                        z2 = true;
                    }
                    if (ku1Var.i9 != nb2Var && i57Var2 == null && nb2Var.L0()) {
                        canvas2.save();
                        canvas2.translate(nb2Var.getX(), nb2Var.getY() + nb2Var.getPaddingTop());
                        if (nb2Var.getScaleX() != 1.0f) {
                            canvas2.scale(nb2Var.getScaleX(), nb2Var.getScaleY(), nb2Var.getPivotX(), nb2Var.getHeight() >> 1);
                        }
                        nb2Var.M0(canvas2, z2, false);
                        canvas2.restore();
                    }
                } else if (childAt instanceof pl1) {
                    pl1 pl1Var = (pl1) childAt;
                    if (pl1Var.R()) {
                        canvas2.save();
                        canvas2.translate(pl1Var.getX(), pl1Var.getY() + pl1Var.getPaddingTop());
                        canvas2.scale(pl1Var.getScaleX(), pl1Var.getScaleY(), pl1Var.getMeasuredWidth() / 2.0f, pl1Var.getMeasuredHeight() / 2.0f);
                        canvas2.translate(ku1Var.x7() / 2.0f, 0.0f);
                        pl1Var.B(canvas2, true);
                        pl1Var.H(canvas2, true);
                        canvas2.restore();
                    }
                }
            }
            i8++;
        }
        View view = ku1Var.i9;
        i57 currentMessagesGroup3 = view instanceof nb2 ? ((nb2) view).getCurrentMessagesGroup() : null;
        int i12 = 0;
        while (i12 < 3) {
            ArrayList arrayList = cr1Var.p3;
            arrayList.clear();
            if (i12 != i2 || ku1Var.E0.Z1) {
                int i13 = 0;
                while (i13 < childCount) {
                    View childAt3 = ku1Var.E0.getChildAt(i13);
                    if (childAt3 instanceof nb2) {
                        nb2 nb2Var3 = (nb2) childAt3;
                        if (childAt3.getY() <= ku1Var.E0.getHeight() && childAt3.getY() + childAt3.getHeight() >= 0.0f && nb2Var3.getVisibility() != i && (currentMessagesGroup = nb2Var3.getCurrentMessagesGroup()) != null) {
                            h57 h57Var = currentMessagesGroup.m;
                            int i14 = i12 == 0 ? 1 : 1;
                            if ((i12 != i14 || h57Var.i) && ((i12 != 0 || !nb2Var3.getMessageObject().Z) && (i12 != 1 || nb2Var3.getMessageObject().Z))) {
                                boolean z5 = nb2Var3.lb;
                                if (i12 != 2 ? !z5 : z5) {
                                    if (!arrayList.contains(currentMessagesGroup)) {
                                        h57Var.a = 0;
                                        h57Var.b = 0;
                                        h57Var.c = 0;
                                        h57Var.d = 0;
                                        h57Var.l = false;
                                        h57Var.k = false;
                                        h57Var.m = nb2Var3;
                                        arrayList.add(currentMessagesGroup);
                                    }
                                    h57Var.k = nb2Var3.Y2();
                                    h57Var.l = nb2Var3.X2();
                                    int backgroundDrawableLeft = nb2Var3.getBackgroundDrawableLeft() + nb2Var3.getLeft();
                                    int backgroundDrawableRight = nb2Var3.getBackgroundDrawableRight() + nb2Var3.getLeft();
                                    int backgroundDrawableTop = nb2Var3.getBackgroundDrawableTop() + nb2Var3.getPaddingTop() + nb2Var3.getTop();
                                    int backgroundDrawableBottom = nb2Var3.getBackgroundDrawableBottom() + nb2Var3.getPaddingTop() + nb2Var3.getTop();
                                    i6 = i;
                                    if ((nb2Var3.getCurrentPosition().l & 4) == 0) {
                                        backgroundDrawableTop -= pm.M(10.0f);
                                    }
                                    int i15 = backgroundDrawableTop;
                                    if ((nb2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = pm.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    int i16 = backgroundDrawableBottom;
                                    if (nb2Var3.lb) {
                                        h57Var.m = nb2Var3;
                                    }
                                    int i17 = h57Var.b;
                                    if (i17 == 0 || i15 < i17) {
                                        h57Var.b = i15;
                                    }
                                    int i18 = h57Var.d;
                                    if (i18 == 0 || i16 > i18) {
                                        h57Var.d = i16;
                                    }
                                    int i19 = h57Var.a;
                                    if (i19 == 0 || backgroundDrawableLeft < i19) {
                                        h57Var.a = backgroundDrawableLeft;
                                    }
                                    int i20 = h57Var.c;
                                    if (i20 == 0 || backgroundDrawableRight > i20) {
                                        h57Var.c = backgroundDrawableRight;
                                    }
                                    i13++;
                                    i = i6;
                                }
                            }
                        }
                    }
                    i6 = i;
                    i13++;
                    i = i6;
                }
                i3 = i;
                int i21 = 0;
                while (i21 < arrayList.size()) {
                    i57 i57Var5 = (i57) arrayList.get(i21);
                    h57 h57Var2 = i57Var5.m;
                    ArrayList arrayList2 = i57Var5.d;
                    float a2 = h57Var2.m.a2(true);
                    float f5 = h57Var2.a + a2 + h57Var2.e;
                    float f6 = h57Var2.b + h57Var2.f;
                    float f7 = h57Var2.g + h57Var2.c + a2;
                    float f8 = h57Var2.d + h57Var2.h;
                    if (!h57Var2.j) {
                        f6 += h57Var2.m.getTranslationY();
                        f8 += h57Var2.m.getTranslationY();
                    }
                    float f9 = f6;
                    if (f8 > pm.M(20.0f) + ku1Var.E0.getMeasuredHeight()) {
                        f8 = pm.M(20.0f) + ku1Var.E0.getMeasuredHeight();
                    }
                    boolean z6 = (h57Var2.m.getScaleX() == 1.0f && h57Var2.m.getScaleY() == 1.0f) ? false : true;
                    if (z6) {
                        canvas2.save();
                        i4 = i21;
                        i57Var = i57Var5;
                        float f10 = f;
                        i5 = i12;
                        canvas2.scale(h57Var2.m.getScaleX(), h57Var2.m.getScaleY(), op1.x(f7, f5, f10, f5), op1.x(f8, f9, f10, f9));
                    } else {
                        i4 = i21;
                        i57Var = i57Var5;
                        i5 = i12;
                    }
                    int size = arrayList2.size();
                    int i22 = 0;
                    while (true) {
                        if (i22 >= size) {
                            z = true;
                            break;
                        }
                        n57 n57Var = (n57) arrayList2.get(i22);
                        int i23 = i22;
                        if (ku1Var.t6[n57.E0(n57Var.k) == ku1Var.q6 ? (char) 0 : (char) 1].indexOfKey(n57Var.j1()) < 0) {
                            z = false;
                            break;
                        }
                        i22 = i23 + 1;
                    }
                    float f11 = f8;
                    ku1 ku1Var2 = ku1Var;
                    i57 i57Var6 = i57Var;
                    h57Var2.m.K0(canvas, (int) f5, (int) f9, (int) f7, (int) f8, h57Var2.k, h57Var2.l, z, 0);
                    if (i57Var6 != currentMessagesGroup3) {
                        h57Var2.m = null;
                    }
                    h57Var2.o = i57Var6.c;
                    if (z6) {
                        canvas.restore();
                        for (int i24 = 0; i24 < childCount; i24++) {
                            View childAt4 = ku1Var2.E0.getChildAt(i24);
                            if (childAt4 instanceof nb2) {
                                nb2 nb2Var4 = (nb2) childAt4;
                                if (nb2Var4.getCurrentMessagesGroup() == i57Var6) {
                                    int left = nb2Var4.getLeft();
                                    int top = nb2Var4.getTop();
                                    childAt4.setPivotX(((f7 - f5) / 2.0f) + (f5 - left));
                                    childAt4.setPivotY(((f11 - f9) / 2.0f) + (f9 - top));
                                }
                            }
                        }
                    }
                    canvas2 = canvas;
                    i21 = i4 + 1;
                    ku1Var = ku1Var2;
                    i12 = i5;
                    f = 2.0f;
                }
            } else {
                i3 = i;
            }
            i12++;
            cr1Var = this;
            canvas2 = canvas;
            ku1Var = ku1Var;
            f = f;
            i2 = 2;
            i = i3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x018b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J1(Canvas canvas, RectF rectF) {
        float f;
        float f2;
        ArrayList arrayList;
        float f3;
        ArrayList arrayList2 = this.l3;
        int size = arrayList2.size();
        ku1 ku1Var = this.J3;
        boolean z = 1;
        boolean z2 = false;
        if (size > 0) {
            for (int i = 0; i < size; i++) {
                nb2 nb2Var = (nb2) arrayList2.get(i);
                if (!ku1Var.ib(nb2Var, rectF)) {
                    canvas.save();
                    canvas.translate(nb2Var.a2(false) + nb2Var.getLeft(), nb2Var.getY() + nb2Var.getPaddingTop());
                    nb2Var.D1(nb2Var.a() ? nb2Var.getAlpha() : 1.0f, canvas, true);
                    canvas.restore();
                }
            }
            arrayList2.clear();
        }
        ArrayList arrayList3 = this.m3;
        int size2 = arrayList3.size();
        if (size2 > 0) {
            for (int i2 = 0; i2 < size2; i2++) {
                nb2 nb2Var2 = (nb2) arrayList3.get(i2);
                if (!ku1Var.ib(nb2Var2, rectF)) {
                    float a2 = nb2Var2.a2(false) + nb2Var2.getLeft();
                    float y = nb2Var2.getY() + nb2Var2.getPaddingTop();
                    float alpha = nb2Var2.a() ? nb2Var2.getAlpha() : 1.0f;
                    canvas.save();
                    canvas.translate(a2, y);
                    nb2Var2.setInvalidatesParent(true);
                    nb2Var2.j1(canvas, alpha);
                    nb2Var2.setInvalidatesParent(false);
                    canvas.restore();
                }
            }
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.n3;
        int size3 = arrayList4.size();
        if (size3 > 0) {
            int i3 = 0;
            while (i3 < size3) {
                nb2 nb2Var3 = (nb2) arrayList4.get(i3);
                if (ku1Var.ib(nb2Var3, rectF)) {
                    arrayList = arrayList4;
                } else {
                    boolean z3 = (nb2Var3.getCurrentPosition() == null || (nb2Var3.getCurrentPosition().l & z) != 0) ? z2 : z;
                    float alpha2 = nb2Var3.a() ? nb2Var3.getAlpha() : 1.0f;
                    float a22 = nb2Var3.a2(z2) + nb2Var3.getLeft();
                    float y2 = nb2Var3.getY() + nb2Var3.getPaddingTop();
                    canvas.save();
                    i57 currentMessagesGroup = nb2Var3.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        h57 h57Var = currentMessagesGroup.m;
                        if (h57Var.j) {
                            float a23 = nb2Var3.a2(z);
                            float f4 = h57Var.a + a23 + h57Var.e;
                            arrayList = arrayList4;
                            float f5 = h57Var.b + h57Var.f;
                            float f6 = h57Var.c + a23 + h57Var.g;
                            float f7 = h57Var.d + h57Var.h;
                            if (ku1.c8(nb2Var3)) {
                                f3 = pm.M(8.0f) + getMeasuredWidth();
                                f4 = 0.0f;
                            } else {
                                f3 = f6;
                            }
                            if (!h57Var.j) {
                                f5 += nb2Var3.getTranslationY();
                                f7 += nb2Var3.getTranslationY();
                            }
                            if (nb2Var3.E2()) {
                                canvas.clipRect(0.0f, f5 + pm.M(8.0f), getMeasuredWidth(), f7 - pm.M(8.0f));
                            } else {
                                canvas.clipRect(f4 + pm.M(8.0f), f5 + pm.M(8.0f), f3 - pm.M(8.0f), f7 - pm.M(8.0f));
                            }
                            if (nb2Var3.getTransitionParams().w0) {
                                canvas.translate(a22, y2);
                                nb2Var3.setInvalidatesParent(true);
                                nb2Var3.R0(alpha2, canvas, z3);
                                nb2Var3.setInvalidatesParent(false);
                            }
                            canvas.restore();
                        }
                    }
                    arrayList = arrayList4;
                    if (nb2Var3.getTransitionParams().w0) {
                    }
                    canvas.restore();
                }
                i3++;
                arrayList4 = arrayList;
                z = 1;
                z2 = false;
            }
            f = 8.0f;
            arrayList4.clear();
        } else {
            f = 8.0f;
        }
        ArrayList arrayList5 = this.o3;
        int size4 = arrayList5.size();
        if (size4 > 0) {
            for (int i4 = 0; i4 < size4; i4++) {
                nb2 nb2Var4 = (nb2) arrayList5.get(i4);
                if (!ku1Var.ib(nb2Var4, rectF)) {
                    boolean z4 = nb2Var4.getCurrentPosition() != null && (nb2Var4.getCurrentPosition().l & 1) == 0;
                    float alpha3 = nb2Var4.a() ? nb2Var4.getAlpha() : 1.0f;
                    float a24 = nb2Var4.a2(false) + nb2Var4.getLeft();
                    float y3 = nb2Var4.getY() + nb2Var4.getPaddingTop();
                    canvas.save();
                    i57 currentMessagesGroup2 = nb2Var4.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 != null) {
                        h57 h57Var2 = currentMessagesGroup2.m;
                        if (h57Var2.j) {
                            float a25 = nb2Var4.a2(true);
                            float f8 = h57Var2.a + a25 + h57Var2.e;
                            float f9 = h57Var2.b + h57Var2.f;
                            float f10 = h57Var2.c + a25 + h57Var2.g;
                            float f11 = h57Var2.d + h57Var2.h;
                            if (ku1.c8(nb2Var4)) {
                                f2 = pm.M(f) + getMeasuredWidth();
                                f8 = 0.0f;
                            } else {
                                f2 = f10;
                            }
                            if (!h57Var2.j) {
                                f9 += nb2Var4.getTranslationY();
                                f11 += nb2Var4.getTranslationY();
                            }
                            if (nb2Var4.E2()) {
                                canvas.clipRect(0.0f, f9 + pm.M(f), getMeasuredWidth(), f11 - pm.M(f));
                            } else {
                                canvas.clipRect(f8 + pm.M(f), f9 + pm.M(f), f2 - pm.M(f), f11 - pm.M(f));
                            }
                        }
                    }
                    if (!z4 && nb2Var4.getTransitionParams().w0) {
                        canvas.translate(a24, y3);
                        nb2Var4.setInvalidatesParent(true);
                        nb2Var4.s1(canvas, alpha3, null);
                        nb2Var4.W0(canvas, alpha3);
                        nb2Var4.setInvalidatesParent(false);
                    }
                    canvas.restore();
                }
            }
            arrayList5.clear();
        }
    }

    public final void K1(boolean z) {
        float f;
        VelocityTracker velocityTracker;
        ku1 ku1Var = this.J3;
        if (!z || (velocityTracker = ku1Var.K9) == null) {
            f = 0.0f;
        } else {
            velocityTracker.computeCurrentVelocity(1000);
            f = ku1Var.K9.getXVelocity();
        }
        VelocityTracker velocityTracker2 = ku1Var.K9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            ku1Var.K9 = null;
        }
        ku1Var.H9 = false;
        ku1Var.G0.R = true;
        d7f d7fVar = ku1Var.r0;
        if (d7fVar != null) {
            d7fVar.settle(f);
        }
    }

    public final void L1(MotionEvent motionEvent) {
        jlb jlbVar;
        i57 d7;
        n57 n57Var;
        boolean z;
        ArrayList arrayList;
        jlb jlbVar2;
        boolean z2;
        ku1 ku1Var = this.J3;
        if (motionEvent != null) {
            ku1Var.W4 = true;
        }
        if (ku1Var.v8() && ku1Var.E9 == null) {
            if (motionEvent == null) {
                if (ku1Var.H9) {
                    K1(false);
                }
                ku1Var.G9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) ku1Var).inPreviewMode;
                    boolean z3 = (z2 || ku1Var.J7() || motionEvent.getX() < ((float) getMeasuredWidth()) * 0.55f) ? false : true;
                    ku1Var.G9 = z3;
                    if (z3) {
                        ku1Var.H9 = false;
                        ku1Var.I9 = motionEvent.getX();
                        ku1Var.J9 = motionEvent.getY();
                        VelocityTracker velocityTracker = ku1Var.K9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        ku1Var.K9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                    ku1Var.H9 = false;
                } else if (ku1Var.G9 || ku1Var.H9) {
                    if (actionMasked != 2) {
                        if (actionMasked == 1 || actionMasked == 3) {
                            if (ku1Var.H9) {
                                VelocityTracker velocityTracker2 = ku1Var.K9;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.addMovement(motionEvent);
                                }
                                K1(actionMasked == 1);
                            }
                            ku1Var.G9 = false;
                            return;
                        }
                        return;
                    }
                    VelocityTracker velocityTracker3 = ku1Var.K9;
                    if (velocityTracker3 != null) {
                        velocityTracker3.addMovement(motionEvent);
                    }
                    float x = motionEvent.getX() - ku1Var.I9;
                    float abs = Math.abs(motionEvent.getY() - ku1Var.J9);
                    if (!ku1Var.G9 || ku1Var.H9 || getScrollState() != 0 || x > (-pm.d1(true, 0.4f)) || Math.abs(x) / 3.0f <= abs || ku1Var.K6() == null) {
                        if (ku1Var.H9) {
                            ku1Var.r0.setProgress((-(motionEvent.getX() - ku1Var.I9)) / ku1Var.r0.getContentWidth());
                            return;
                        }
                        return;
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    super.onInterceptTouchEvent(obtain2);
                    obtain2.recycle();
                    ku1Var.G0.R = false;
                    ku1Var.G9 = false;
                    ku1Var.H9 = true;
                    ku1Var.I9 = motionEvent.getX();
                    d7f d7fVar = ku1Var.r0;
                    ValueAnimator valueAnimator = d7fVar.N;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        d7fVar.N = null;
                    }
                    pm.x1(ku1Var.q1);
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        return;
                    }
                    return;
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !ku1Var.L9 && !ku1Var.F9 && ku1Var.E9 == null) {
            z = ((e) ku1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof nb2)) {
                    if (!(pressedChildView instanceof pf2)) {
                        return;
                    }
                    pf2 pf2Var = (pf2) pressedChildView;
                    float x2 = motionEvent.getX() - pressedChildView.getX();
                    float y = motionEvent.getY() - pressedChildView.getY();
                    if (!pf2Var.k0()) {
                        return;
                    }
                    byf byfVar = pf2Var.H0;
                    float f = (x2 - pf2Var.C0) - (pf2Var.M / 2.0f);
                    float paddingTop = (y - pf2Var.D0) - pf2Var.getPaddingTop();
                    ayf ayfVar = byfVar.m;
                    if (ayfVar != null && ayfVar.n && byfVar.w.contains((int) f, (int) paddingTop)) {
                        return;
                    }
                }
                if (ku1Var.E9 != null) {
                    ku1Var.Sc(0.0f);
                }
                ku1Var.E9 = pressedChildView;
                n57 a = kmh.a(pressedChildView);
                boolean V4 = ku1Var.V4(a);
                int i = ku1Var.k4;
                if ((i != 0 && i != 5 && i != 8 && (i != 3 || ku1Var.w4 != ku1Var.getUserConfig().e())) || (((arrayList = ku1Var.t4) != null && arrayList.contains(a)) || ((ku1Var.j7(a) == 1 && (n57.E0(a.k) == ku1Var.i7 || a.C5())) || ((ku1Var.h == null && a.j1() < 0) || (((jlbVar2 = ku1Var.e) != null && lc2.c0(jlbVar2) && !V4) || ku1Var.J7() || (n57.q3(a.k) && a.b4())))))) {
                    ku1Var.Sc(0.0f);
                    ku1Var.E9 = null;
                    return;
                } else {
                    this.s3 = motionEvent.getPointerId(0);
                    ku1Var.F9 = true;
                    this.q3 = (int) motionEvent.getX();
                    this.r3 = (int) motionEvent.getY();
                    return;
                }
            }
        }
        if (ku1Var.E9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.s3) {
            int max = Math.max(pm.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.q3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.r3);
            if (getScrollState() == 0 && ku1Var.F9 && !ku1Var.L9 && max <= (-pm.d1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                ku1Var.E9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                ku1Var.G0.R = false;
                ku1Var.F9 = false;
                ku1Var.L9 = true;
                this.q3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            }
            if (ku1Var.L9) {
                if (Math.abs(max) < pm.M(50.0f)) {
                    this.w3 = false;
                } else if (!this.w3) {
                    try {
                        performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    this.w3 = true;
                }
                float f2 = max;
                ku1Var.Sc(f2);
                n57 a2 = kmh.a(ku1Var.E9);
                if (a2 != null && (a2.u4() || n57.Z4(a2.k))) {
                    ku1Var.Qd(false, false);
                }
                View view = ku1Var.E9;
                if (view instanceof nb2) {
                    M1((nb2) view, f2);
                }
                invalidate();
                return;
            }
            return;
        }
        if (ku1Var.E9 != null) {
            if (motionEvent != null) {
                if (motionEvent.getPointerId(0) != this.s3) {
                    return;
                }
                if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1 && motionEvent.getAction() != 6) {
                    return;
                }
            }
            if (motionEvent != null && motionEvent.getAction() != 3) {
                View view2 = ku1Var.E9;
                if (Math.abs(view2 instanceof nb2 ? ((nb2) view2).a2(false) : view2 instanceof pf2 ? ((pf2) view2).getWalletSlidingOffset() : 0.0f) >= pm.M(50.0f)) {
                    n57 a3 = kmh.a(ku1Var.E9);
                    boolean V42 = ku1Var.V4(a3);
                    sr1 sr1Var = ku1Var.h1;
                    if ((sr1Var == null || sr1Var.getVisibility() != 0 || ((ku1Var.b1 && V42) || a3.Y1)) && ((jlbVar = ku1Var.e) == null || ((!lc2.r0(jlbVar) || ku1Var.u8()) && ((!lc2.T(ku1Var.e) || lc2.w(5, ku1Var.e) || ku1Var.e.megagroup) && lc2.n(ku1Var.e))))) {
                        ku1Var.uc(kmh.a(ku1Var.E9));
                    } else {
                        if (a3.h1() != 0 && (d7 = ku1Var.d7(a3.h1())) != null && (n57Var = d7.h) != null) {
                            a3 = n57Var;
                        }
                        ku1Var.K5 = a3;
                        Bundle l = vd4.l(3, "onlySelect", "dialogsType", true);
                        l.putBoolean("quote", true);
                        l.putBoolean("reply_to", true);
                        ku1Var.hb(l, a3);
                        l.putInt("messagesCount", 1);
                        l.putBoolean("canSelectTopics", true);
                        dk3 dk3Var = new dk3(l);
                        dk3Var.H2 = ku1Var;
                        ku1Var.presentFragment(dk3Var);
                    }
                }
            }
            View view3 = ku1Var.E9;
            float slidingOffsetX = view3 instanceof nb2 ? ((nb2) view3).getSlidingOffsetX() : view3 instanceof pf2 ? ((pf2) view3).getWalletSlidingOffset() : 0.0f;
            this.v3 = slidingOffsetX;
            if (slidingOffsetX == 0.0f) {
                ku1Var.E9 = null;
            }
            this.t3 = System.currentTimeMillis();
            this.u3 = 0.0f;
            invalidate();
            ku1Var.F9 = false;
            ku1Var.L9 = false;
            ku1Var.G0.R = true;
        }
    }

    @Override // a89
    public final boolean M0(View view) {
        return (view.getVisibility() == 4 || view.getVisibility() == 8) ? false : true;
    }

    public final void M1(nb2 nb2Var, float f) {
        i57 currentMessagesGroup = nb2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != nb2Var && (childAt instanceof nb2)) {
                nb2 nb2Var2 = (nb2) childAt;
                if (nb2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    nb2Var2.setSlidingOffset(f);
                    nb2Var2.invalidate();
                }
            }
        }
        invalidate();
    }

    @Override // u3b
    public final void a(int[] iArr) {
        ku1 ku1Var = this.i3;
        iArr[0] = ((int) ku1Var.Y9) - pm.M(4.0f);
        iArr[1] = s98.e(3.0f, ku1Var.E0.getPaddingBottom(), ku1Var.E0.getMeasuredHeight());
    }

    @Override // android.view.View
    public final AccessibilityNodeInfo createAccessibilityNodeInfo() {
        if (this.J3.h != null) {
            return null;
        }
        return super.createAccessibilityNodeInfo();
    }

    @Override // a89, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ku1 ku1Var = this.J3;
        ku1Var.R8 = null;
        canvas.save();
        this.I1.setEmpty();
        if (ku1Var.wa != 0.0f) {
            int save = canvas.save();
            float measuredHeight = (-ku1Var.wa) - (ku1Var.Da != 0.0f ? (ku1Var.E0.getMeasuredHeight() - ku1Var.wa) * ku1Var.Da : 0.0f);
            ku1Var.ib = measuredHeight;
            canvas.translate(0.0f, measuredHeight);
            I1(canvas, null);
            super.dispatchDraw(canvas);
            J1(canvas, null);
            canvas.restoreToCount(save);
        } else {
            I1(canvas, null);
            super.dispatchDraw(canvas);
            J1(canvas, null);
        }
        canvas.restore();
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:493)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:496)
        */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x002b, code lost:
    
        if ((java.lang.System.currentTimeMillis() - r1.k7) <= 200) goto L8;
     */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(android.graphics.Canvas r43) {
        /*
            Method dump skipped, instructions count: 1674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cr1.draw(android.graphics.Canvas):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x029b, code lost:
    
        if ((r4 & 1) != 0) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x024d, code lost:
    
        if (r8.c != 0) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0240, code lost:
    
        if (r9.getTransitionParams().x0 != false) goto L135;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x05ad  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0602  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0652  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0635  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a9  */
    /* JADX WARN: Type inference failed for: r0v44, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v45, types: [am5] */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v53, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v54, types: [am5] */
    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        nb2 nb2Var;
        boolean z;
        int i;
        nb2 nb2Var2;
        pl1 pl1Var;
        int i2;
        i57 i57Var;
        boolean z2;
        float f;
        boolean z3;
        float f2;
        boolean z4;
        float f3;
        boolean z5;
        boolean z6;
        int paddingTop;
        boolean z7;
        float f4;
        float checkBoxTranslation;
        int layoutHeight;
        float f5;
        int b;
        i57 i57Var2;
        ?? r0;
        int b2;
        int i3;
        float x;
        float y;
        int i4;
        byte b3;
        n57 n57Var;
        ku1 ku1Var = this.J3;
        if (ku1Var.r8()) {
            invalidate();
        }
        boolean z8 = view == ku1Var.i9;
        if (view instanceof nb2) {
            nb2Var = (nb2) view;
            z = nb2Var.Vb.x0;
        } else {
            nb2Var = null;
            z = false;
        }
        if (((view.getY() > getMeasuredHeight() || view.getY() + view.getMeasuredHeight() < 0.0f) && !z) || view.getVisibility() == 4 || view.getVisibility() == 8) {
            z8 = true;
        }
        if (view instanceof nb2) {
            nb2Var2 = (nb2) view;
            if (ku1Var.K6.contains(nb2Var2)) {
                z8 = true;
            }
            f57 currentPosition = nb2Var2.getCurrentPosition();
            i57Var = nb2Var2.getCurrentMessagesGroup();
            if (currentPosition != null) {
                int i5 = currentPosition.e;
                int i6 = currentPosition.i;
                if (i5 != i6 && i6 == 1000 && currentPosition.m == null && i57Var.b) {
                    i = nb2Var2.getBackgroundDrawableLeft();
                    i4 = 0;
                    b3 = nb2Var2.P1;
                    if (b3 != 7) {
                    }
                    ku1Var.R8 = nb2Var2;
                    if (!z8) {
                    }
                    if (z8) {
                    }
                    i2 = i4;
                    pl1Var = null;
                } else if (currentPosition.m != null) {
                    i4 = view.getBottom() - pm.M((nb2Var2.X2() ? 1 : 0) + 1);
                    i = 0;
                    b3 = nb2Var2.P1;
                    if ((b3 != 7 || b3 == 4) && (n57Var = nb2Var2.W5) != null && n57Var.D != 5 && MediaController.x().H(nb2Var2.W5)) {
                        ku1Var.R8 = nb2Var2;
                    }
                    if (!z8) {
                        View view2 = ku1Var.i9;
                        if (view2 instanceof nb2) {
                            nb2 nb2Var3 = (nb2) view2;
                            if (nb2Var3.getCurrentMessagesGroup() != null && nb2Var3.getCurrentMessagesGroup() == i57Var) {
                                z8 = true;
                            }
                        }
                    }
                    if (z8) {
                        nb2Var2.getPhotoImage().getClass();
                    }
                    i2 = i4;
                    pl1Var = null;
                }
            }
            i = 0;
            i4 = 0;
            b3 = nb2Var2.P1;
            if (b3 != 7) {
            }
            ku1Var.R8 = nb2Var2;
            if (!z8) {
            }
            if (z8) {
            }
            i2 = i4;
            pl1Var = null;
        } else {
            if (view instanceof pl1) {
                pl1Var = (pl1) view;
                i = 0;
                nb2Var2 = null;
            } else {
                i = 0;
                nb2Var2 = null;
                pl1Var = null;
            }
            i2 = 0;
            i57Var = null;
        }
        if (i != 0) {
            canvas.save();
        } else if (i2 != 0) {
            canvas.save();
        }
        if (z8) {
            z8 = false;
        }
        if (z8) {
            z2 = true;
            f = 0.0f;
            z3 = false;
        } else {
            boolean z9 = (nb2Var2 == null || nb2Var2.Vb.y1 || i57Var == null || !i57Var.m.j) ? false : true;
            if (z9) {
                canvas.save();
                float a2 = nb2Var2.a2(true);
                h57 h57Var = i57Var.m;
                z2 = true;
                float f6 = h57Var.a + a2 + h57Var.e;
                float f7 = h57Var.b + h57Var.f;
                float f8 = h57Var.c + a2;
                f = 0.0f;
                float f9 = f8 + h57Var.g;
                float f10 = h57Var.d + h57Var.h;
                if (ku1.c8(nb2Var2)) {
                    f9 = pm.M(8.0f) + getMeasuredWidth();
                    f6 = 0.0f;
                }
                canvas.clipRect(f6 + pm.M(4.0f), f7 + pm.M(4.0f), f9 - pm.M(4.0f), f10 - pm.M(4.0f));
            } else {
                z2 = true;
                f = 0.0f;
            }
            if (nb2Var2 != null) {
                tb2 tb2Var = nb2Var2.Vb;
                if (tb2Var.y1) {
                    canvas.save();
                    canvas.translate(nb2Var2.getX(), nb2Var2.getY());
                    nb2Var2.f1(canvas);
                    canvas.restore();
                    z3 = tb2Var.h;
                } else if (z9) {
                    z3 = super.drawChild(canvas, view, j);
                }
                if (z9) {
                    canvas.restore();
                }
                if (nb2Var2 == null && nb2Var2.v2()) {
                    canvas.save();
                    canvas.translate(nb2Var2.getX(), nb2Var2.getPaddingTopAnimated() + nb2Var2.getY());
                    nb2Var2.k1(canvas);
                    canvas.restore();
                } else if (pl1Var != null) {
                    canvas.save();
                    canvas.translate(pl1Var.getX(), pl1Var.getY());
                    pl1Var.G(canvas);
                    canvas.restore();
                }
            }
            z3 = super.drawChild(canvas, view, j);
            if (z9) {
            }
            if (nb2Var2 == null) {
            }
            if (pl1Var != null) {
            }
        }
        if (i != 0 || i2 != 0) {
            canvas.restore();
        }
        if (view.getTranslationY() != f) {
            canvas.save();
            f2 = f;
            canvas.translate(f2, view.getTranslationY());
        } else {
            f2 = f;
        }
        if (nb2Var2 != null) {
            nb2Var2.T0(canvas);
        }
        if (view.getTranslationY() != f2) {
            canvas.restore();
        }
        if (view.getTranslationY() != f2) {
            canvas.save();
            canvas.translate(f2, view.getTranslationY());
        }
        if (nb2Var2 != null) {
            n57 messageObject = nb2Var2.getMessageObject();
            f57 currentPosition2 = nb2Var2.getCurrentPosition();
            if (!z8) {
                if (currentPosition2 != null) {
                    if (!currentPosition2.h) {
                        if (currentPosition2.a == 0) {
                        }
                        if (currentPosition2 == null || nb2Var2.getTransitionParams().D0 || nb2Var2.getTransitionParams().x0) {
                            if (currentPosition2 != null || (currentPosition2.l & nb2Var2.y()) != 0) {
                                this.n3.add(nb2Var2);
                            }
                            if (currentPosition2 != null) {
                                int i7 = currentPosition2.l;
                                if ((i7 & 8) != 0) {
                                }
                            }
                            this.o3.add(nb2Var2);
                        }
                        if (ku1Var.Q8 != null && ((messageObject.u4() || n57.Z4(messageObject.k)) && !messageObject.h5() && MediaController.x().H(messageObject))) {
                            ImageReceiver photoImage = nb2Var2.getPhotoImage();
                            x = nb2Var2.getX() + photoImage.O0;
                            y = (ku1Var.E0.getY() + ((nb2Var2.getY() + nb2Var2.getPaddingTop()) + photoImage.P0)) - ku1Var.Q8.getTop();
                            if (ku1Var.Q8.getTranslationX() == x || ku1Var.Q8.getTranslationY() != y) {
                                ku1Var.Q8.setTranslationX(x);
                                ku1Var.Q8.setTranslationY(y);
                                ku1Var.fragmentView.invalidate();
                                ku1Var.Q8.invalidate();
                            }
                        }
                    }
                }
                if (currentPosition2 == null || currentPosition2.h) {
                    this.l3.add(nb2Var2);
                }
                if ((currentPosition2 == null || (currentPosition2.a == 0 && currentPosition2.c == 0)) && nb2Var2.u2()) {
                    this.m3.add(nb2Var2);
                }
                if (currentPosition2 == null) {
                }
                if (currentPosition2 != null) {
                }
                this.n3.add(nb2Var2);
                if (currentPosition2 != null) {
                }
                this.o3.add(nb2Var2);
                if (ku1Var.Q8 != null) {
                    ImageReceiver photoImage2 = nb2Var2.getPhotoImage();
                    x = nb2Var2.getX() + photoImage2.O0;
                    y = (ku1Var.E0.getY() + ((nb2Var2.getY() + nb2Var2.getPaddingTop()) + photoImage2.P0)) - ku1Var.Q8.getTop();
                    if (ku1Var.Q8.getTranslationX() == x) {
                    }
                    ku1Var.Q8.setTranslationX(x);
                    ku1Var.Q8.setTranslationY(y);
                    ku1Var.fragmentView.invalidate();
                    ku1Var.Q8.invalidate();
                }
            }
        }
        if (nb2Var != null) {
            n57 messageObject2 = nb2Var.getMessageObject();
            f57 currentPosition3 = nb2Var.getCurrentPosition();
            ImageReceiver avatarImage = nb2Var.getAvatarImage();
            if (avatarImage != null && ku1Var.w7() < 1.0f) {
                i57 D7 = ku1Var.D7(messageObject2);
                if (!nb2Var.getMessageObject().Z) {
                    ku1Var.E0.getClass();
                    if (RecyclerView.U(view) != -1) {
                        z5 = z2;
                        z6 = (!ku1Var.E0.Z1 || (D7 != null && D7.m.j)) ? z2 : false;
                        paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                        if (nb2Var.k()) {
                            if (nb2Var.lb) {
                                b2 = ((SparseArray) ku1Var.x9.j).indexOfValue(view);
                                if (b2 >= 0) {
                                    b2 = ((SparseArray) ku1Var.x9.j).keyAt(b2);
                                }
                            } else {
                                b2 = ku1Var.E0.W(view).b();
                            }
                            if (b2 >= 0) {
                                if (D7 != null) {
                                    ArrayList arrayList = D7.e;
                                    if (currentPosition3 != null) {
                                        int indexOf = arrayList.indexOf(currentPosition3);
                                        f4 = 1.0f;
                                        int size = arrayList.size();
                                        z4 = z3;
                                        if ((currentPosition3.l & 8) == 0) {
                                            i3 = b2 - 1;
                                            int i8 = indexOf + 1;
                                            while (i8 < size) {
                                                z7 = z5;
                                                if (((f57) arrayList.get(i8)).c > currentPosition3.d) {
                                                    break;
                                                }
                                                i3--;
                                                i8++;
                                                z5 = z7;
                                            }
                                        } else {
                                            i3 = (b2 - size) + indexOf;
                                        }
                                        z7 = z5;
                                        if (nb2Var.lb) {
                                            if (ku1Var.E0.N(i3) != null) {
                                                if (view.getTranslationY() != 0.0f) {
                                                    canvas.restore();
                                                }
                                                avatarImage.t0(false, false);
                                                return z4;
                                            }
                                        } else if (((View) ((SparseArray) ku1Var.x9.j).get(i3)) != null) {
                                            if (view.getTranslationY() != 0.0f) {
                                                canvas.restore();
                                            }
                                            avatarImage.t0(false, false);
                                            return z4;
                                        }
                                        checkBoxTranslation = nb2Var.getCheckBoxTranslation() + nb2Var.getSlidingOffsetX();
                                        layoutHeight = (int) (nb2Var2.getLayoutHeight() + nb2Var2.getTransitionParams().j0 + ((int) (nb2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                        int measuredHeight = ku1Var.E0.getMeasuredHeight() - ku1Var.E0.getPaddingBottom();
                                        boolean z10 = ((!nb2Var.q1 || nb2Var.r1) && checkBoxTranslation == 0.0f) ? z2 : false;
                                        if (!nb2Var.Z2() || nb2Var.getTransitionParams().n2) {
                                            if (nb2Var.getTransitionParams().n2) {
                                                float f11 = nb2Var.getTransitionParams().N1;
                                                if (!nb2Var.Z2()) {
                                                    f11 = f4 - f11;
                                                }
                                                layoutHeight = (int) vd4.A(f4, f11, Math.min(layoutHeight, measuredHeight), layoutHeight * f11);
                                            }
                                        } else if (layoutHeight > measuredHeight) {
                                            layoutHeight = measuredHeight;
                                        }
                                        if (!z6 && view.getTranslationY() != 0.0f) {
                                            canvas.restore();
                                        }
                                        if (nb2Var.g()) {
                                            if (nb2Var.lb) {
                                                b = ((SparseArray) ku1Var.x9.j).indexOfValue(view);
                                                if (b >= 0) {
                                                    b = ((SparseArray) ku1Var.x9.j).keyAt(b);
                                                }
                                            } else {
                                                b = ku1Var.E0.W(view).b();
                                            }
                                            if (b >= 0) {
                                                int i9 = b;
                                                float f12 = checkBoxTranslation;
                                                nb2 nb2Var4 = nb2Var;
                                                int i10 = 0;
                                                while (i10 < 20) {
                                                    i10++;
                                                    if (D7 != null) {
                                                        ArrayList arrayList2 = D7.e;
                                                        if (currentPosition3 != null) {
                                                            int indexOf2 = arrayList2.indexOf(currentPosition3);
                                                            if (indexOf2 < 0) {
                                                                break;
                                                            }
                                                            arrayList2.size();
                                                            i57Var2 = D7;
                                                            if ((currentPosition3.l & 4) != 0) {
                                                                i9 = i9 + indexOf2 + 1;
                                                            } else {
                                                                i9++;
                                                                for (int i11 = indexOf2 - 1; i11 >= 0 && ((f57) arrayList2.get(i11)).d >= currentPosition3.c; i11--) {
                                                                    i9++;
                                                                }
                                                            }
                                                            if (!nb2Var4.j()) {
                                                                ?? r02 = (View) ((SparseArray) ku1Var.x9.j).get(i9);
                                                                if (r02 == 0) {
                                                                    break;
                                                                }
                                                                paddingTop = r02.getPaddingTop() + r02.getTop();
                                                                if (!(r02 instanceof am5)) {
                                                                    break;
                                                                }
                                                                r0 = (am5) r02;
                                                                checkBoxTranslation = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation <= 0.0f) {
                                                                    checkBoxTranslation = f12;
                                                                }
                                                                if (!r0.g()) {
                                                                    nb2Var = r0;
                                                                    break;
                                                                }
                                                                f12 = checkBoxTranslation;
                                                                nb2Var4 = r0;
                                                                D7 = i57Var2;
                                                            } else {
                                                                z89 N = ku1Var.E0.N(i9);
                                                                if (N == null) {
                                                                    break;
                                                                }
                                                                ?? r03 = N.a;
                                                                paddingTop = r03.getPaddingTop() + r03.getTop();
                                                                if (!(r03 instanceof nb2)) {
                                                                    break;
                                                                }
                                                                r0 = (am5) r03;
                                                                checkBoxTranslation = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation <= 0.0f) {
                                                                    checkBoxTranslation = f12;
                                                                }
                                                                if (!r0.g()) {
                                                                    nb2Var = r0;
                                                                    break;
                                                                }
                                                                f12 = checkBoxTranslation;
                                                                nb2Var4 = r0;
                                                                D7 = i57Var2;
                                                            }
                                                        }
                                                    }
                                                    i57Var2 = D7;
                                                    i9++;
                                                    if (!nb2Var4.j()) {
                                                    }
                                                }
                                                nb2Var = nb2Var4;
                                                checkBoxTranslation = f12;
                                            }
                                        }
                                        if (layoutHeight - pm.M(48.0f) < paddingTop) {
                                            layoutHeight = pm.M(48.0f) + paddingTop;
                                        }
                                        if (!nb2Var.k()) {
                                            int bottom = z6 ? view.getBottom() : (int) (nb2Var.getDeltaBottom() + nb2Var.getY() + nb2Var.getMeasuredHeight());
                                            if (layoutHeight > bottom) {
                                                layoutHeight = bottom;
                                            }
                                        }
                                        canvas.save();
                                        if (checkBoxTranslation != 0.0f) {
                                            canvas.translate(checkBoxTranslation, 0.0f);
                                        }
                                        if (nb2Var instanceof nb2) {
                                            nb2 nb2Var5 = nb2Var;
                                            if (nb2Var5.getCurrentMessagesGroup() != null && nb2Var5.getCurrentMessagesGroup().m.j) {
                                                layoutHeight = (int) (layoutHeight - nb2Var5.getTranslationY());
                                            }
                                        }
                                        if (z7) {
                                            avatarImage.P0 = layoutHeight - pm.M(44.0f);
                                        }
                                        if (nb2Var.a()) {
                                            f5 = 1.0f;
                                            avatarImage.setAlpha(1.0f - ku1Var.w7());
                                        } else {
                                            avatarImage.setAlpha(nb2Var.getAlpha() * (1.0f - ku1Var.w7()));
                                            canvas.scale(nb2Var.getScaleX(), nb2Var.getScaleY(), nb2Var.getPivotX() + nb2Var.getX(), nb2Var.getY() + (nb2Var.getHeight() >> 1));
                                            f5 = 1.0f;
                                        }
                                        if (z7) {
                                            avatarImage.t0(z2, false);
                                        }
                                        if (ku1Var.w7() <= 0.0f) {
                                            canvas.scale(f5 - ku1Var.w7(), f5 - ku1Var.w7(), avatarImage.v(), avatarImage.w());
                                            f3 = 0.0f;
                                            canvas.translate(ku1Var.w7() * pm.M(24.0f), 0.0f);
                                        } else {
                                            f3 = 0.0f;
                                        }
                                        avatarImage.g(canvas);
                                        canvas.restore();
                                        if (!z6 && view.getTranslationY() != f3) {
                                            canvas.save();
                                        }
                                        if (view.getTranslationY() != f3) {
                                            canvas.restore();
                                        }
                                        return z4;
                                    }
                                }
                                z4 = z3;
                                z7 = z5;
                                f4 = 1.0f;
                                i3 = b2 - 1;
                                if (nb2Var.lb) {
                                }
                                checkBoxTranslation = nb2Var.getCheckBoxTranslation() + nb2Var.getSlidingOffsetX();
                                layoutHeight = (int) (nb2Var2.getLayoutHeight() + nb2Var2.getTransitionParams().j0 + ((int) (nb2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                int measuredHeight2 = ku1Var.E0.getMeasuredHeight() - ku1Var.E0.getPaddingBottom();
                                if (nb2Var.q1) {
                                }
                                if (nb2Var.Z2()) {
                                }
                                if (nb2Var.getTransitionParams().n2) {
                                }
                                if (!z6) {
                                    canvas.restore();
                                }
                                if (nb2Var.g()) {
                                }
                                if (layoutHeight - pm.M(48.0f) < paddingTop) {
                                }
                                if (!nb2Var.k()) {
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                }
                                if (nb2Var instanceof nb2) {
                                }
                                if (z7) {
                                }
                                if (nb2Var.a()) {
                                }
                                if (z7) {
                                }
                                if (ku1Var.w7() <= 0.0f) {
                                }
                                avatarImage.g(canvas);
                                canvas.restore();
                                if (!z6) {
                                    canvas.save();
                                }
                                if (view.getTranslationY() != f3) {
                                }
                                return z4;
                            }
                        }
                        z4 = z3;
                        z7 = z5;
                        f4 = 1.0f;
                        checkBoxTranslation = nb2Var.getCheckBoxTranslation() + nb2Var.getSlidingOffsetX();
                        layoutHeight = (int) (nb2Var2.getLayoutHeight() + nb2Var2.getTransitionParams().j0 + ((int) (nb2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                        int measuredHeight22 = ku1Var.E0.getMeasuredHeight() - ku1Var.E0.getPaddingBottom();
                        if (nb2Var.q1) {
                        }
                        if (nb2Var.Z2()) {
                        }
                        if (nb2Var.getTransitionParams().n2) {
                        }
                        if (!z6) {
                        }
                        if (nb2Var.g()) {
                        }
                        if (layoutHeight - pm.M(48.0f) < paddingTop) {
                        }
                        if (!nb2Var.k()) {
                        }
                        canvas.save();
                        if (checkBoxTranslation != 0.0f) {
                        }
                        if (nb2Var instanceof nb2) {
                        }
                        if (z7) {
                        }
                        if (nb2Var.a()) {
                        }
                        if (z7) {
                        }
                        if (ku1Var.w7() <= 0.0f) {
                        }
                        avatarImage.g(canvas);
                        canvas.restore();
                        if (!z6) {
                        }
                        if (view.getTranslationY() != f3) {
                        }
                        return z4;
                    }
                }
                z5 = false;
                if (ku1Var.E0.Z1) {
                }
                paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                if (nb2Var.k()) {
                }
                z4 = z3;
                z7 = z5;
                f4 = 1.0f;
                checkBoxTranslation = nb2Var.getCheckBoxTranslation() + nb2Var.getSlidingOffsetX();
                layoutHeight = (int) (nb2Var2.getLayoutHeight() + nb2Var2.getTransitionParams().j0 + ((int) (nb2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                int measuredHeight222 = ku1Var.E0.getMeasuredHeight() - ku1Var.E0.getPaddingBottom();
                if (nb2Var.q1) {
                }
                if (nb2Var.Z2()) {
                }
                if (nb2Var.getTransitionParams().n2) {
                }
                if (!z6) {
                }
                if (nb2Var.g()) {
                }
                if (layoutHeight - pm.M(48.0f) < paddingTop) {
                }
                if (!nb2Var.k()) {
                }
                canvas.save();
                if (checkBoxTranslation != 0.0f) {
                }
                if (nb2Var instanceof nb2) {
                }
                if (z7) {
                }
                if (nb2Var.a()) {
                }
                if (z7) {
                }
                if (ku1Var.w7() <= 0.0f) {
                }
                avatarImage.g(canvas);
                canvas.restore();
                if (!z6) {
                }
                if (view.getTranslationY() != f3) {
                }
                return z4;
            }
        }
        z4 = z3;
        f3 = 0.0f;
        if (view.getTranslationY() != f3) {
        }
        return z4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x04f1, code lost:
    
        if (r3.M != r12.id) goto L167;
     */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0686  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x071f  */
    /* JADX WARN: Removed duplicated region for block: B:191:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x040a  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f2;
        float f3;
        float f4;
        int i;
        rc2 rc2Var;
        int i2;
        float f5;
        float f6;
        TextPaint textPaint;
        int i3;
        String M0;
        String M02;
        String M03;
        int i4;
        int i5;
        View view;
        ku1 ku1Var;
        float f7;
        float f8;
        float f9;
        float f10;
        d8a d8aVar;
        float f11;
        Paint paint;
        int i6;
        int i7;
        float f12;
        Drawable drawable;
        float f13;
        super.onDraw(canvas);
        ku1 ku1Var2 = this.J3;
        View view2 = ku1Var2.E9;
        if (view2 != null) {
            float slidingOffsetX = view2 instanceof nb2 ? ((nb2) view2).getSlidingOffsetX() : view2 instanceof pf2 ? ((pf2) view2).getWalletSlidingOffset() : 0.0f;
            if (!ku1Var2.F9 && !ku1Var2.L9 && this.v3 != 0.0f && slidingOffsetX != 0.0f) {
                long currentTimeMillis = System.currentTimeMillis();
                float f14 = ((currentTimeMillis - this.t3) / 180.0f) + this.u3;
                this.u3 = f14;
                if (f14 > 1.0f) {
                    this.u3 = 1.0f;
                    f14 = 1.0f;
                }
                this.t3 = currentTimeMillis;
                float interpolation = (1.0f - pm.F.getInterpolation(f14)) * this.v3;
                if (interpolation == 0.0f) {
                    this.v3 = 0.0f;
                }
                View view3 = ku1Var2.E9;
                if (view3 instanceof nb2) {
                    M1((nb2) view3, interpolation);
                }
                ku1Var2.Sc(interpolation);
                n57 a = kmh.a(ku1Var2.E9);
                if (a != null && (a.u4() || n57.Z4(a.k))) {
                    ku1Var2.Qd(false, false);
                }
                float f15 = this.u3;
                if (f15 == 1.0f || f15 == 0.0f) {
                    ku1Var2.Sc(0.0f);
                    ku1Var2.E9 = null;
                }
                invalidate();
            }
            if (ku1Var2.E9 != null && Thread.currentThread() == Looper.getMainLooper().getThread()) {
                jl4 jl4Var = this.B3;
                float f16 = jl4Var.a;
                float f17 = this.x3;
                float f18 = f16 / f17;
                if (f18 > 1.0f) {
                    this.F3 = true;
                }
                View view4 = ku1Var2.E9;
                float a2 = view4 instanceof nb2 ? ((nb2) view4).a2(false) : view4 instanceof pf2 ? ((pf2) view4).getWalletSlidingOffset() : 0.0f;
                jl4 jl4Var2 = this.z3;
                float f19 = jl4Var2.a;
                f3 = 255.0f;
                jl4 jl4Var3 = this.D3;
                f4 = 2.0f;
                eoa eoaVar = this.E3;
                eoa eoaVar2 = this.C3;
                if (f19 == 0.0f) {
                    eoaVar2.d();
                    ku1Var = ku1Var2;
                    i = 2;
                    eoaVar2.m.i = 0.0d;
                    jl4Var.a = 0.0f;
                    eoaVar.d();
                    eoaVar.m.i = 0.0d;
                    jl4Var3.a = 0.0f;
                    this.F3 = false;
                } else {
                    ku1Var = ku1Var2;
                    i = 2;
                }
                float a3 = ((float) eoaVar2.m.i) != f17 ? s3i.a(((-a2) - pm.M(20.0f)) / pm.M(30.0f), 0.0f, 1.0f) : 1.0f;
                if (a3 == 1.0f) {
                    foa foaVar = eoaVar2.m;
                    f7 = 20.0f;
                    f8 = a3;
                    if (((float) foaVar.i) != f17) {
                        double d = f17;
                        foaVar.i = d;
                        eoaVar2.h();
                        eoaVar.m.i = d;
                        eoaVar.h();
                    }
                } else {
                    f7 = 20.0f;
                    f8 = a3;
                }
                float f20 = a2 <= ((float) (-pm.M(f7))) ? f17 : 0.0f;
                eoa eoaVar3 = this.A3;
                foa foaVar2 = eoaVar3.m;
                if (f20 != ((float) foaVar2.i)) {
                    foaVar2.i = f20;
                    if (!eoaVar3.f) {
                        eoaVar3.h();
                    }
                }
                float f21 = jl4Var2.a / f17;
                ku1Var2 = ku1Var;
                n57 a4 = kmh.a(ku1Var2.E9);
                float measuredWidth = (a2 * ((a4 == null || !a4.b4()) ? 1.0f : 0.5f)) + getMeasuredWidth();
                float measuredHeight = (ku1Var2.E9.getMeasuredHeight() / 2.0f) + ku1Var2.E9.getTop();
                if (this.F3) {
                    f10 = f18;
                    f9 = 0.0f;
                } else {
                    f9 = 1.0f - f18;
                    f10 = f21;
                }
                float measuredWidth2 = getMeasuredWidth();
                float backgroundSizeY = ku1Var2.q1.getBackgroundSizeY();
                float u7 = ku1Var2.u7(0.0f);
                d8a d8aVar2 = this.j3;
                d8aVar2.c(measuredWidth2, backgroundSizeY, 0.0f, u7);
                Paint paint2 = this.y3;
                if (f21 != 0.0f) {
                    RectF rectF = pm.P;
                    f = 1.0f;
                    f2 = 0.0f;
                    rectF.set((int) ((paint2.getStrokeWidth() / 2.0f) + (measuredWidth - (pm.M(16.0f) * f10))), (int) ((paint2.getStrokeWidth() / 2.0f) + (measuredHeight - (pm.M(16.0f) * f10))), (int) (((pm.M(16.0f) * f10) + measuredWidth) - (paint2.getStrokeWidth() / 2.0f)), (int) (((pm.M(16.0f) * f10) + measuredHeight) - (paint2.getStrokeWidth() / 2.0f)));
                    if (f18 == 0.0f) {
                        d8aVar2.a(paint2, f21);
                        f11 = f17;
                        d8aVar = d8aVar2;
                        paint = paint2;
                        canvas2 = canvas;
                        canvas2.drawArc(rectF, -90.0f, 360.0f * f8, false, paint);
                        RectF rectF2 = pm.P;
                        rectF2.set((int) (measuredWidth - (pm.M(16.0f) * f10)), (int) (measuredHeight - (pm.M(16.0f) * f10)), (int) ((pm.M(16.0f) * f10) + measuredWidth), (int) ((pm.M(16.0f) * f10) + measuredHeight));
                        this.G3.rewind();
                        Path.Direction direction = Path.Direction.CW;
                        this.G3.addRoundRect(rectF2, pm.M(16.0f) * f10, pm.M(16.0f) * f10, direction);
                        canvas2.drawPath(this.G3, d8aVar.b(0.6f * f21 * f8, 1));
                        i6 = (f9 > f2 ? 1 : (f9 == f2 ? 0 : -1));
                        if (i6 == 0) {
                            i7 = i6;
                            rectF2.set((int) (measuredWidth - (pm.M(16.0f) * f9)), (int) (measuredHeight - (pm.M(16.0f) * f9)), (int) ((pm.M(16.0f) * f9) + measuredWidth), (int) ((pm.M(16.0f) * f9) + measuredHeight));
                            this.G3.rewind();
                            this.G3.addRoundRect(rectF2, pm.M(16.0f), pm.M(16.0f), direction);
                            canvas2.save();
                            canvas2.clipPath(this.G3, Region.Op.DIFFERENCE);
                        } else {
                            i7 = i6;
                        }
                        rectF2.set((int) (measuredWidth - (pm.M(16.0f) * f10)), (int) (measuredHeight - (pm.M(16.0f) * f10)), (int) ((pm.M(16.0f) * f10) + measuredWidth), (int) ((pm.M(16.0f) * f10) + measuredHeight));
                        this.G3.rewind();
                        this.G3.addRoundRect(rectF2, pm.M(16.0f) * f10, pm.M(16.0f) * f10, direction);
                        canvas2.drawPath(this.G3, d8aVar.b(0.4f * f21, 1));
                        if (i7 != 0) {
                            canvas2.restore();
                        }
                        f12 = jl4Var3.a / f11;
                        if (f12 != f2 && f12 != f) {
                            float f22 = f12 + f;
                            float strokeWidth = paint.getStrokeWidth();
                            f13 = (f - f12) * strokeWidth;
                            if (f13 != f2) {
                                rectF2.set((int) ((measuredWidth - (pm.M(16.0f) * f22)) + f13), (int) ((measuredHeight - (pm.M(16.0f) * f22)) + f13), (int) (((pm.M(16.0f) * f22) + measuredWidth) - f13), (int) (((pm.M(16.0f) * f22) + measuredHeight) - f13));
                                d8aVar.a(paint, f21);
                                paint.setStrokeWidth(f13);
                                canvas2.drawRoundRect(rectF2, pm.M(16.0f) * f22, pm.M(16.0f) * f22, paint);
                                paint.setStrokeWidth(strokeWidth);
                            }
                        }
                        int i8 = (int) (f21 * 255.0f);
                        ave aveVar = this.r2;
                        drawable = aveVar == null ? aveVar.getDrawable("drawableReplyIcon") : null;
                        if (drawable == null) {
                            drawable = eve.R0("drawableReplyIcon");
                        }
                        drawable.setAlpha(i8);
                        drawable.setBounds((int) (measuredWidth - ((drawable.getIntrinsicWidth() / 2) * f10)), (int) (measuredHeight - ((drawable.getIntrinsicHeight() / 2) * f10)), (int) (((drawable.getIntrinsicWidth() / 2) * f10) + measuredWidth), (int) (((drawable.getIntrinsicHeight() / 2) * f10) + measuredHeight));
                        drawable.draw(canvas2);
                        drawable.setAlpha(jq7.d4);
                        if (ku1Var2.wa != f2 || ku1Var2.isInPreviewMode() || ku1Var2.yb || (i2 = ku1Var2.k4) == 3 || i2 == 1) {
                            rc2Var = ku1Var2.ya;
                            if (rc2Var != null) {
                                rc2Var.S = 0.0f;
                                rc2Var.R = false;
                                return;
                            }
                            return;
                        }
                        canvas2.save();
                        if (ku1Var2.Da != f2) {
                            float measuredHeight2 = ku1Var2.E0.getMeasuredHeight() - ku1Var2.wa;
                            ku1 ku1Var3 = ku1Var2.Ca;
                            f5 = (measuredHeight2 + (ku1Var3 == null ? f2 : ku1Var3.xa)) * ku1Var2.Da;
                        } else {
                            f5 = f2;
                        }
                        float measuredHeight3 = (getMeasuredHeight() - ku1Var2.kb) - f5;
                        canvas2.translate(f2, measuredHeight3);
                        if (ku1Var2.ya == null) {
                            i5 = ((e) ku1Var2).currentAccount;
                            rc2 rc2Var2 = new rc2(i5, ku1Var2.fragmentView, ku1Var2.q6, ku1Var2.db, ku1Var2.eb, ku1Var2.b(), ku1Var2.Na);
                            ku1Var2.ya = rc2Var2;
                            rc2Var2.W = ku1Var2.Ld.e;
                            ArrayList arrayList = ku1Var2.jc;
                            if (arrayList == null || arrayList.isEmpty()) {
                                boolean z = ku1Var2.B4;
                                rc2 rc2Var3 = ku1Var2.ya;
                                if (z) {
                                    rc2Var3.g();
                                } else {
                                    rc2Var3.e();
                                }
                            } else {
                                ku1Var2.ya.f((jlb) ku1Var2.jc.get(0));
                            }
                            rc2 rc2Var4 = ku1Var2.ya;
                            rc2Var4.J.H();
                            en enVar = rc2Var4.p0;
                            if (enVar != null && (view = rc2Var4.e0) != null) {
                                enVar.b(view);
                            }
                            jq7.f(rc2Var4.i0).b(rc2Var4, i);
                        }
                        rc2 rc2Var5 = ku1Var2.ya;
                        int measuredWidth3 = getMeasuredWidth() - (ku1Var2.p8() ? pm.M(71.0f) : 0);
                        ImageReceiver imageReceiver = rc2Var5.J;
                        TextPaint textPaint2 = rc2Var5.f;
                        TextPaint textPaint3 = rc2Var5.h;
                        boolean z2 = rc2Var5.b0;
                        if (measuredWidth3 == rc2Var5.c) {
                            if (!z2 || (r12 = rc2Var5.L) == null) {
                                f6 = 71.0f;
                            } else {
                                f6 = 71.0f;
                                textPaint = textPaint2;
                            }
                            float min = Math.min(f, ku1Var2.wa / pm.M(110.0f));
                            float Y1 = ku1Var2.p8() ? pm.Y1(ku1Var2.w7(), pm.M(32.0f), pm.M(f6)) : 0.0f;
                            float f23 = -(ku1Var2.C7(y7f.c) + ku1Var2.Y.getInputBubbleHeight() + ku1Var2.w.d() + pm.M(10.0f));
                            canvas2.translate(Y1, f23);
                            ku1Var2.ya.o0.c(getMeasuredWidth(), ku1Var2.q1.getBackgroundSizeY(), Y1, ku1Var2.u7(measuredHeight3 + f23));
                            ku1Var2.ya.a(min, 1.0f - ku1Var2.Da, canvas2, ku1Var2.E0);
                            canvas2.restore();
                            if (ku1Var2.Ca != null) {
                                canvas2.saveLayerAlpha(0.0f, 0.0f, r2.E0.getMeasuredWidth(), ku1Var2.Ca.E0.getMeasuredHeight(), (int) (ku1Var2.Da * f3), 31);
                                canvas2.translate(0.0f, (getMeasuredHeight() - ku1Var2.wa) - f5);
                                ku1Var2.Ca.E0.draw(canvas2);
                                canvas2.restore();
                                return;
                            }
                            return;
                        }
                        f6 = 71.0f;
                        textPaint = textPaint2;
                        rc2Var5.d = pm.M(56.0f) / f4;
                        rc2Var5.c = measuredWidth3;
                        jlb jlbVar = rc2Var5.K;
                        if (jlbVar != null) {
                            M0 = jlbVar.title;
                        } else {
                            xvb xvbVar = rc2Var5.L;
                            if (xvbVar != null) {
                                M0 = xvbVar.title;
                            } else {
                                if (z2) {
                                    i3 = 0;
                                    M0 = md6.a0(null, null, 2131743659, rd7.w1(rc2Var5.i0).O0(Long.valueOf(-rc2Var5.m0)).title);
                                } else {
                                    i3 = 0;
                                    M0 = md6.M0(2131743662, null);
                                }
                                int measureText = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                                rc2Var5.y = measureText;
                                int z3 = b50.z(60.0f, rc2Var5.c, measureText);
                                rc2Var5.y = z3;
                                rc2Var5.s = pya.c(M0, textPaint, z3, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, z3, 1, true);
                                if (!rc2Var5.Z) {
                                    M02 = md6.M0(2131743660, null);
                                    M03 = md6.M0(2131745858, null);
                                } else if (z2) {
                                    M02 = md6.M0(2131743658, null);
                                    M03 = md6.M0(2131745857, null);
                                } else {
                                    boolean z4 = rc2Var5.a0;
                                    if (z4 && (i4 = rc2Var5.a) != rc2Var5.j0 && i4 != 0) {
                                        M02 = md6.M0(2131743664, null);
                                        M03 = md6.M0(2131745861, null);
                                    } else if (z4) {
                                        M02 = md6.M0(2131743661, null);
                                        M03 = md6.M0(2131745859, null);
                                    } else {
                                        M02 = md6.M0(2131743663, null);
                                        M03 = md6.M0(2131745860, null);
                                    }
                                }
                                int measureText2 = (int) textPaint3.measureText(M02);
                                rc2Var5.H = measureText2;
                                rc2Var5.H = b50.z(60.0f, rc2Var5.c, measureText2);
                                int i9 = rc2Var5.H;
                                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                                rc2Var5.w = new StaticLayout(M02, textPaint3, i9, alignment, 1.0f, 0.0f, false);
                                int measureText3 = (int) textPaint3.measureText(M03);
                                rc2Var5.I = measureText3;
                                rc2Var5.I = b50.z(60.0f, rc2Var5.c, measureText3);
                                rc2Var5.x = new StaticLayout(M03, textPaint3, rc2Var5.I, alignment, 1.0f, 0.0f, false);
                                imageReceiver.g0((rc2Var5.c / f4) - (pm.M(40.0f) / f4), (pm.M(12.0f) + rc2Var5.d) - (pm.M(40.0f) / f4), pm.M(40.0f), pm.M(40.0f));
                                imageReceiver.o0((int) (pm.M(40.0f) / f4));
                                rc2Var5.g0.d(pm.M(28.0f), pm.M(100.0f));
                                if (z2) {
                                    rc2Var5.M = rc2Var5.L == null ? 0L : r4.id;
                                }
                                float min2 = Math.min(f, ku1Var2.wa / pm.M(110.0f));
                                if (ku1Var2.p8()) {
                                }
                                float f232 = -(ku1Var2.C7(y7f.c) + ku1Var2.Y.getInputBubbleHeight() + ku1Var2.w.d() + pm.M(10.0f));
                                canvas2.translate(Y1, f232);
                                ku1Var2.ya.o0.c(getMeasuredWidth(), ku1Var2.q1.getBackgroundSizeY(), Y1, ku1Var2.u7(measuredHeight3 + f232));
                                ku1Var2.ya.a(min2, 1.0f - ku1Var2.Da, canvas2, ku1Var2.E0);
                                canvas2.restore();
                                if (ku1Var2.Ca != null) {
                                }
                            }
                        }
                        i3 = 0;
                        int measureText4 = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                        rc2Var5.y = measureText4;
                        int z32 = b50.z(60.0f, rc2Var5.c, measureText4);
                        rc2Var5.y = z32;
                        rc2Var5.s = pya.c(M0, textPaint, z32, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, z32, 1, true);
                        if (!rc2Var5.Z) {
                        }
                        int measureText22 = (int) textPaint3.measureText(M02);
                        rc2Var5.H = measureText22;
                        rc2Var5.H = b50.z(60.0f, rc2Var5.c, measureText22);
                        int i92 = rc2Var5.H;
                        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                        rc2Var5.w = new StaticLayout(M02, textPaint3, i92, alignment2, 1.0f, 0.0f, false);
                        int measureText32 = (int) textPaint3.measureText(M03);
                        rc2Var5.I = measureText32;
                        rc2Var5.I = b50.z(60.0f, rc2Var5.c, measureText32);
                        rc2Var5.x = new StaticLayout(M03, textPaint3, rc2Var5.I, alignment2, 1.0f, 0.0f, false);
                        imageReceiver.g0((rc2Var5.c / f4) - (pm.M(40.0f) / f4), (pm.M(12.0f) + rc2Var5.d) - (pm.M(40.0f) / f4), pm.M(40.0f), pm.M(40.0f));
                        imageReceiver.o0((int) (pm.M(40.0f) / f4));
                        rc2Var5.g0.d(pm.M(28.0f), pm.M(100.0f));
                        if (z2) {
                        }
                        float min22 = Math.min(f, ku1Var2.wa / pm.M(110.0f));
                        if (ku1Var2.p8()) {
                        }
                        float f2322 = -(ku1Var2.C7(y7f.c) + ku1Var2.Y.getInputBubbleHeight() + ku1Var2.w.d() + pm.M(10.0f));
                        canvas2.translate(Y1, f2322);
                        ku1Var2.ya.o0.c(getMeasuredWidth(), ku1Var2.q1.getBackgroundSizeY(), Y1, ku1Var2.u7(measuredHeight3 + f2322));
                        ku1Var2.ya.a(min22, 1.0f - ku1Var2.Da, canvas2, ku1Var2.E0);
                        canvas2.restore();
                        if (ku1Var2.Ca != null) {
                        }
                    } else {
                        canvas2 = canvas;
                        f11 = f17;
                        d8aVar = d8aVar2;
                    }
                } else {
                    canvas2 = canvas;
                    d8aVar = d8aVar2;
                    f = 1.0f;
                    f2 = 0.0f;
                    f11 = f17;
                }
                paint = paint2;
                RectF rectF22 = pm.P;
                rectF22.set((int) (measuredWidth - (pm.M(16.0f) * f10)), (int) (measuredHeight - (pm.M(16.0f) * f10)), (int) ((pm.M(16.0f) * f10) + measuredWidth), (int) ((pm.M(16.0f) * f10) + measuredHeight));
                this.G3.rewind();
                Path.Direction direction2 = Path.Direction.CW;
                this.G3.addRoundRect(rectF22, pm.M(16.0f) * f10, pm.M(16.0f) * f10, direction2);
                canvas2.drawPath(this.G3, d8aVar.b(0.6f * f21 * f8, 1));
                i6 = (f9 > f2 ? 1 : (f9 == f2 ? 0 : -1));
                if (i6 == 0) {
                }
                rectF22.set((int) (measuredWidth - (pm.M(16.0f) * f10)), (int) (measuredHeight - (pm.M(16.0f) * f10)), (int) ((pm.M(16.0f) * f10) + measuredWidth), (int) ((pm.M(16.0f) * f10) + measuredHeight));
                this.G3.rewind();
                this.G3.addRoundRect(rectF22, pm.M(16.0f) * f10, pm.M(16.0f) * f10, direction2);
                canvas2.drawPath(this.G3, d8aVar.b(0.4f * f21, 1));
                if (i7 != 0) {
                }
                f12 = jl4Var3.a / f11;
                if (f12 != f2) {
                    float f222 = f12 + f;
                    float strokeWidth2 = paint.getStrokeWidth();
                    f13 = (f - f12) * strokeWidth2;
                    if (f13 != f2) {
                    }
                }
                int i82 = (int) (f21 * 255.0f);
                ave aveVar2 = this.r2;
                if (aveVar2 == null) {
                }
                if (drawable == null) {
                }
                drawable.setAlpha(i82);
                drawable.setBounds((int) (measuredWidth - ((drawable.getIntrinsicWidth() / 2) * f10)), (int) (measuredHeight - ((drawable.getIntrinsicHeight() / 2) * f10)), (int) (((drawable.getIntrinsicWidth() / 2) * f10) + measuredWidth), (int) (((drawable.getIntrinsicHeight() / 2) * f10) + measuredHeight));
                drawable.draw(canvas2);
                drawable.setAlpha(jq7.d4);
                if (ku1Var2.wa != f2) {
                }
                rc2Var = ku1Var2.ya;
                if (rc2Var != null) {
                }
            }
        }
        canvas2 = canvas;
        f = 1.0f;
        f2 = 0.0f;
        f3 = 255.0f;
        f4 = 2.0f;
        i = 2;
        if (ku1Var2.wa != f2) {
        }
        rc2Var = ku1Var2.ya;
        if (rc2Var != null) {
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (this.J3.h == null) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            AccessibilityNodeInfo.CollectionInfo collectionInfo = accessibilityNodeInfo.getCollectionInfo();
            if (collectionInfo != null) {
                accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(collectionInfo.getRowCount(), 1, false));
            }
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        s47 s47Var;
        a aVar;
        ku1 ku1Var = this.J3;
        jt1 jt1Var = ku1Var.D9;
        jt1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            pm.r(jt1Var.f0);
            jt1Var.z = false;
        }
        if (!this.Z1 && ((s47Var = ku1Var.Ga) == null || !s47Var.b())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) ku1Var).actionBar;
            if (aVar.D() || ku1Var.m8()) {
                return onInterceptTouchEvent;
            }
            L1(motionEvent);
            if (onInterceptTouchEvent || ku1Var.H9) {
                return true;
            }
        }
        return false;
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        cr1 cr1Var;
        et1 et1Var;
        ku1 ku1Var = this.J3;
        if (ku1Var.Mb && ku1Var.Lb && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            ku1Var.ma = true;
            ku1Var.jd();
        }
        if (ku1Var.Mb && ku1Var.Lb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && ku1Var.H0 != null) {
            ku1Var.Mb = false;
            ku1Var.G0.G = false;
            n57 n57Var = (n57) ku1Var.L6[0].get(ku1Var.Nb);
            int indexOf = n57Var != null ? ku1Var.R6.indexOf(n57Var) : -1;
            if (indexOf >= 0) {
                int i5 = ku1Var.H0.N + indexOf;
                int M = pm.M(ku1Var.Qb ? 47.0f : 102.0f);
                int measuredHeight = ((getMeasuredHeight() - getPaddingBottom()) - ((int) ku1Var.Y9)) - M;
                int f7 = ku1Var.f7(n57Var, false);
                fr1 fr1Var = ku1Var.G0;
                if (f7 <= measuredHeight) {
                    fr1Var.h1(i5, 0, true);
                } else {
                    fr1Var.h1(i5, Math.max(pm.M(50.0f) + ku1Var.q7(n57Var), M), false);
                }
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (ku1Var.Nb != 0 && (cr1Var = ku1Var.E0) != null && (et1Var = ku1Var.H0) != null && !et1Var.R && !cr1Var.Z1) {
            nb2 V6 = ku1Var.V6();
            int i6 = ku1Var.Ob;
            if (V6 == null) {
                if (i6 != Integer.MIN_VALUE) {
                    ku1Var.jb();
                }
            } else if (i6 != Integer.MIN_VALUE) {
                int top = V6.getTop() - i6;
                if (top != 0) {
                    ku1Var.E0.scrollBy(0, top);
                }
            } else if (ku1Var.E0.getPaddingTop() > 0 && !ku1Var.Mb) {
                ku1Var.Ob = V6.getTop();
            }
        }
        int i7 = this.k3;
        int i8 = i3 - i;
        if (i7 != i8) {
            if (i7 != 0) {
                ku1Var.P7(false);
            }
            this.k3 = i8;
        }
        int measuredHeight2 = getMeasuredHeight();
        if (this.I3 != measuredHeight2) {
            this.H3 = true;
            er1 er1Var = ku1Var.F0;
            if (er1Var != null) {
                er1Var.g();
            }
            ku1Var.x9.a();
            this.H3 = false;
            this.I3 = measuredHeight2;
        }
        ku1Var.o6 = false;
        jt1 jt1Var = ku1Var.D9;
        if (jt1Var != null && jt1Var.w()) {
            ku1Var.D9.v();
        }
        ku1Var.X7();
        ku1Var.r8();
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        rc2 rc2Var;
        ku1 ku1Var = this.J3;
        wn0 wn0Var = ku1Var.Ld;
        jt1 jt1Var = ku1Var.D9;
        jt1Var.getClass();
        final byte b = 3;
        final byte b2 = 0;
        final byte b3 = 1;
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            pm.r(jt1Var.f0);
            jt1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            ku1Var.bb = true;
        }
        if (ku1Var.wa != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, ku1Var.wa / pm.M(110.0f));
            final byte b4 = 2;
            if (motionEvent.getAction() != 1 || min != 1.0f || (rc2Var = ku1Var.ya) == null || rc2Var.V) {
                rc2 rc2Var2 = ku1Var.ya;
                if (rc2Var2 != null && rc2Var2.V) {
                    long currentTimeMillis = System.currentTimeMillis();
                    rc2 rc2Var3 = ku1Var.ya;
                    if (currentTimeMillis - rc2Var3.Y < 500 && rc2Var3.Q) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        ku1Var.za = animatorSet;
                        if (ku1Var.ya != null) {
                            wn0Var.a(false, true);
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(ku1Var.wa, pm.M(111.0f));
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: br1
                            public final /* synthetic */ cr1 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b3;
                                cr1 cr1Var = this.b;
                                switch (b5) {
                                    case 0:
                                        ku1 ku1Var2 = cr1Var.J3;
                                        ku1Var2.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ku1Var2.E0.invalidate();
                                        break;
                                    case 1:
                                        ku1 ku1Var3 = cr1Var.J3;
                                        ku1Var3.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ku1Var3.E0.invalidate();
                                        break;
                                    case 2:
                                        ku1 ku1Var4 = cr1Var.J3;
                                        ku1Var4.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ku1Var4.E0.invalidate();
                                        break;
                                    default:
                                        ku1 ku1Var5 = cr1Var.J3;
                                        ku1Var5.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ku1Var5.E0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat.setDuration(400L);
                        ofFloat.setInterpolator(q33.f);
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(pm.M(111.0f), 0.0f);
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: br1
                            public final /* synthetic */ cr1 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b4;
                                cr1 cr1Var = this.b;
                                switch (b5) {
                                    case 0:
                                        ku1 ku1Var2 = cr1Var.J3;
                                        ku1Var2.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ku1Var2.E0.invalidate();
                                        break;
                                    case 1:
                                        ku1 ku1Var3 = cr1Var.J3;
                                        ku1Var3.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ku1Var3.E0.invalidate();
                                        break;
                                    case 2:
                                        ku1 ku1Var4 = cr1Var.J3;
                                        ku1Var4.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ku1Var4.E0.invalidate();
                                        break;
                                    default:
                                        ku1 ku1Var5 = cr1Var.J3;
                                        ku1Var5.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ku1Var5.E0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat2.setStartDelay(600L);
                        ofFloat2.setDuration(250L);
                        ofFloat2.setInterpolator(oa2.V);
                        animatorSet.playSequentially(ofFloat, ofFloat2);
                        animatorSet.start();
                    }
                }
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(ku1Var.wa, 0.0f);
                ku1Var.za = ofFloat3;
                if (ku1Var.ya != null) {
                    wn0Var.a(false, true);
                }
                ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: br1
                    public final /* synthetic */ cr1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b;
                        cr1 cr1Var = this.b;
                        switch (b5) {
                            case 0:
                                ku1 ku1Var2 = cr1Var.J3;
                                ku1Var2.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ku1Var2.E0.invalidate();
                                break;
                            case 1:
                                ku1 ku1Var3 = cr1Var.J3;
                                ku1Var3.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ku1Var3.E0.invalidate();
                                break;
                            case 2:
                                ku1 ku1Var4 = cr1Var.J3;
                                ku1Var4.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ku1Var4.E0.invalidate();
                                break;
                            default:
                                ku1 ku1Var5 = cr1Var.J3;
                                ku1Var5.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ku1Var5.E0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat3.setDuration(250L);
                ofFloat3.setInterpolator(oa2.V);
                ofFloat3.start();
            } else if (rc2Var.O != 1.0f) {
                float f = ku1Var.wa;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, pm.M(8.0f) + f);
                ku1Var.za = ofFloat4;
                ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: br1
                    public final /* synthetic */ cr1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        cr1 cr1Var = this.b;
                        switch (b5) {
                            case 0:
                                ku1 ku1Var2 = cr1Var.J3;
                                ku1Var2.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ku1Var2.E0.invalidate();
                                break;
                            case 1:
                                ku1 ku1Var3 = cr1Var.J3;
                                ku1Var3.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ku1Var3.E0.invalidate();
                                break;
                            case 2:
                                ku1 ku1Var4 = cr1Var.J3;
                                ku1Var4.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ku1Var4.E0.invalidate();
                                break;
                            default:
                                ku1 ku1Var5 = cr1Var.J3;
                                ku1Var5.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ku1Var5.E0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat4.setDuration(200L);
                q33 q33Var = q33.f;
                ofFloat4.setInterpolator(q33Var);
                ofFloat4.start();
                final rc2 rc2Var4 = ku1Var.ya;
                ko1 ko1Var = new ko1(this, (byte) 7);
                AnimatorSet animatorSet2 = rc2Var4.N;
                if (animatorSet2 != null) {
                    animatorSet2.removeAllListeners();
                    rc2Var4.N.cancel();
                }
                rc2Var4.c0 = ko1Var;
                rc2Var4.N = new AnimatorSet();
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(rc2Var4.O, 1.0f);
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: pc2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        rc2 rc2Var5 = rc2Var4;
                        rc2Var5.getClass();
                        switch (b5) {
                            case 0:
                                rc2Var5.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                rc2Var5.X.invalidate();
                                View view = rc2Var5.e0;
                                if (view != null) {
                                    view.invalidate();
                                    break;
                                }
                                break;
                            default:
                                rc2Var5.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                View view2 = rc2Var5.e0;
                                if (view2 != null) {
                                    view2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(rc2Var4.P, 0.0f);
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: pc2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b3;
                        rc2 rc2Var5 = rc2Var4;
                        rc2Var5.getClass();
                        switch (b5) {
                            case 0:
                                rc2Var5.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                rc2Var5.X.invalidate();
                                View view = rc2Var5.e0;
                                if (view != null) {
                                    view.invalidate();
                                    break;
                                }
                                break;
                            default:
                                rc2Var5.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                View view2 = rc2Var5.e0;
                                if (view2 != null) {
                                    view2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                rc2Var4.N.addListener(new cz0(rc2Var4, (byte) 26));
                rc2Var4.N.playTogether(ofFloat5, ofFloat6);
                rc2Var4.N.setDuration(120L);
                rc2Var4.N.setInterpolator(q33Var);
                rc2Var4.N.start();
            } else {
                ku1Var.M4();
            }
        }
        if (!this.Z1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) ku1Var).actionBar;
            if (aVar.D() || ku1Var.m8()) {
                return onTouchEvent;
            }
            L1(motionEvent);
            if (ku1Var.L9 || ku1Var.H9 || onTouchEvent) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.J3.p9 != null) {
            return false;
        }
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        yl9 C4;
        w9g w9gVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.J3.E9;
        if (view != null) {
            if ((view instanceof nb2) && (C4 = ((nb2) view).C4()) != null && (w9gVar = C4.j0) != null && C4.k0 && w9gVar.w && !w9gVar.E) {
                if (!w9gVar.x) {
                    return;
                }
                if (!w9gVar.y && (w9gVar.L & 3) != 1) {
                    return;
                }
            }
            L1(null);
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.H3) {
            return;
        }
        tu1 tu1Var = this.J3.ad;
        if (tu1Var.b != 0) {
            int childCount = tu1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                tu1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override // a89
    public final void s1(View view, float f, float f2, boolean z) {
        i57 currentMessagesGroup;
        super.s1(view, f, f2, z);
        if (view instanceof nb2) {
            nb2 nb2Var = (nb2) view;
            n57 messageObject = nb2Var.getMessageObject();
            if (messageObject.W3() || messageObject.i3() || (currentMessagesGroup = nb2Var.getCurrentMessagesGroup()) == null) {
                return;
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (childAt != view && (childAt instanceof nb2)) {
                    nb2 nb2Var2 = (nb2) childAt;
                    if (nb2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                        nb2Var2.setPressed(z);
                    }
                }
            }
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView
    public final void setItemAnimator(i89 i89Var) {
        if (this.Z1) {
            return;
        }
        super.setItemAnimator(i89Var);
    }

    @Override // a89, android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            ku1 ku1Var = this.J3;
            ku1Var.W7();
            ku1Var.Y7();
        }
    }
}
