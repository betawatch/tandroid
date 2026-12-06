// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cs1 extends yu1 {
    public final jxa A3;
    public final ao4 B3;
    public final jxa C3;
    public boolean D3;
    private Path E3;
    public boolean F3;
    public int G3;
    public final /* synthetic */ gw1 H3;
    public int h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final ArrayList l3;
    public final ArrayList m3;
    public int n3;
    public int o3;
    public int p3;
    public long q3;
    public float r3;
    public float s3;
    public boolean t3;
    public final float u3;
    public final Paint v3;
    public final Paint w3;
    public final ao4 x3;
    public final jxa y3;
    public final ao4 z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cs1(gw1 gw1Var, Context context, ew1 ew1Var) {
        super(gw1Var, context, ew1Var);
        this.H3 = gw1Var;
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = new ArrayList();
        this.m3 = new ArrayList(10);
        this.u3 = 2000.0f;
        final byte b = 1;
        Paint paint = new Paint(1);
        this.v3 = paint;
        Paint paint2 = new Paint(1);
        this.w3 = paint2;
        ao4 ao4Var = new ao4(0.0f);
        this.x3 = ao4Var;
        jxa jxaVar = new jxa(ao4Var);
        jxaVar.h = 0.0f;
        jxaVar.g = 2000.0f;
        jxaVar.m = iq1.l(0.0f, 1500.0f, 1.0f);
        final byte b2 = 0;
        jxaVar.b(new yu3(this) { // from class: bs1
            public final /* synthetic */ cs1 b;

            {
                this.b = this;
            }

            @Override // yu3
            public final void a(jxa jxaVar2, float f, float f2) {
                byte b3 = b2;
                cs1 cs1Var = this.b;
                switch (b3) {
                    case 0:
                        cs1Var.invalidate();
                        break;
                    case 1:
                        cs1Var.invalidate();
                        break;
                    default:
                        cs1Var.invalidate();
                        break;
                }
            }
        });
        this.y3 = jxaVar;
        ao4 ao4Var2 = new ao4(0.0f);
        this.z3 = ao4Var2;
        jxa jxaVar2 = new jxa(ao4Var2);
        jxaVar2.h = 0.0f;
        jxaVar2.m = iq1.l(0.0f, 400.0f, 0.5f);
        jxaVar2.b(new yu3(this) { // from class: bs1
            public final /* synthetic */ cs1 b;

            {
                this.b = this;
            }

            @Override // yu3
            public final void a(jxa jxaVar22, float f, float f2) {
                byte b3 = b;
                cs1 cs1Var = this.b;
                switch (b3) {
                    case 0:
                        cs1Var.invalidate();
                        break;
                    case 1:
                        cs1Var.invalidate();
                        break;
                    default:
                        cs1Var.invalidate();
                        break;
                }
            }
        });
        this.A3 = jxaVar2;
        ao4 ao4Var3 = new ao4(0.0f);
        this.B3 = ao4Var3;
        jxa jxaVar3 = new jxa(ao4Var3);
        jxaVar3.h = 0.0f;
        jxaVar3.m = iq1.l(0.0f, 200.0f, 1.0f);
        final byte b3 = 2;
        jxaVar3.b(new yu3(this) { // from class: bs1
            public final /* synthetic */ cs1 b;

            {
                this.b = this;
            }

            @Override // yu3
            public final void a(jxa jxaVar22, float f, float f2) {
                byte b32 = b3;
                cs1 cs1Var = this.b;
                switch (b32) {
                    case 0:
                        cs1Var.invalidate();
                        break;
                    case 1:
                        cs1Var.invalidate();
                        break;
                    default:
                        cs1Var.invalidate();
                        break;
                }
            }
        });
        this.C3 = jxaVar3;
        this.E3 = new Path();
        this.G3 = 0;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(ul.M(2.0f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(ul.M(2.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0459  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G1(Canvas canvas, RectF rectF) {
        int i;
        int i2;
        float f;
        gw1 gw1Var;
        float f2;
        int i3;
        float f3;
        int i4;
        f97 f97Var;
        int i5;
        ArrayList arrayList;
        e97 e97Var;
        boolean z;
        int i6;
        f97 currentMessagesGroup;
        int i7;
        int backgroundDrawableLeft;
        int backgroundDrawableRight;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z2;
        a aVar;
        int measuredHeight;
        int i15;
        int i16;
        a aVar2;
        int measuredHeight2;
        cs1 cs1Var = this;
        Canvas canvas2 = canvas;
        int childCount = cs1Var.getChildCount();
        f97 f97Var2 = null;
        int i17 = 0;
        while (true) {
            i = 8;
            i2 = 2;
            f = 0.0f;
            gw1Var = cs1Var.H3;
            if (i17 >= childCount) {
                f2 = 1.0f;
                break;
            }
            View childAt = cs1Var.getChildAt(i17);
            f2 = 1.0f;
            if (childAt.getVisibility() != 4 && childAt.getVisibility() != 8 && !gw1Var.Xa(childAt, rectF)) {
                if (childAt instanceof yd2) {
                    canvas2.save();
                    canvas2.translate(childAt.getX(), childAt.getY());
                    ((yd2) childAt).a(canvas2);
                    canvas2.restore();
                } else if (gw1Var.D0.n && (childAt instanceof hr0)) {
                    float measuredHeight3 = ((((cs1Var.getMeasuredHeight() - gw1Var.R9) - gw1Var.ab) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + gw1Var.R9;
                    if (!((hr0) childAt).J && !gw1Var.A0.W1) {
                        if (childAt.getTop() > measuredHeight3) {
                            childAt.setTranslationY(measuredHeight3 - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else if (childAt instanceof cjc) {
                    float measuredHeight4 = ((((cs1Var.getMeasuredHeight() - gw1Var.R9) - gw1Var.ab) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + gw1Var.R9;
                    if (!((cjc) childAt).P && !gw1Var.A0.W1) {
                        if (childAt.getTop() > measuredHeight4) {
                            childAt.setTranslationY(measuredHeight4 - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else {
                    if (childAt instanceof qd2) {
                        qd2 qd2Var = (qd2) childAt;
                        f97 currentMessagesGroup2 = qd2Var.getCurrentMessagesGroup();
                        if (currentMessagesGroup2 == null || currentMessagesGroup2 != f97Var2) {
                            c97 currentPosition = qd2Var.getCurrentPosition();
                            b87 backgroundDrawable = qd2Var.getBackgroundDrawable();
                            if ((backgroundDrawable.f || qd2Var.z2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                                boolean z3 = qd2Var.z6;
                                nvb nvbVar = cs1Var.o2;
                                z2 = true;
                                if (z3 || qd2Var.A6) {
                                    i14 = i17;
                                    if (currentPosition == null) {
                                        Paint c1 = cs1Var.c1("paintChatMessageBackgroundSelected");
                                        ew1 ew1Var = gw1Var.Da;
                                        if ((ew1Var == null || !ew1Var.q) && c1 != null) {
                                            if (gw1Var.X7()) {
                                                measuredHeight = gw1Var.A0.getTop();
                                            } else {
                                                aVar = ((e) gw1Var).actionBar;
                                                measuredHeight = aVar.getMeasuredHeight();
                                            }
                                            float backgroundTranslationY = measuredHeight - gw1Var.m1.getBackgroundTranslationY();
                                            int backgroundSizeY = gw1Var.m1.getBackgroundSizeY();
                                            ew1 ew1Var2 = gw1Var.Da;
                                            if (ew1Var2 != null) {
                                                ew1Var2.c(qd2Var.getX(), backgroundTranslationY, cs1Var.getMeasuredWidth(), backgroundSizeY);
                                            } else {
                                                svb.q(qd2Var.getX(), backgroundTranslationY, cs1Var.getMeasuredWidth(), backgroundSizeY);
                                            }
                                        } else {
                                            c1 = svb.a2;
                                            c1.setColor(svb.w0(svb.yd, nvbVar));
                                        }
                                        Paint paint = c1;
                                        canvas2.save();
                                        canvas2.translate(0.0f, qd2Var.getTranslationY());
                                        int alpha = paint.getAlpha();
                                        paint.setAlpha((int) (qd2Var.getAlpha() * qd2Var.getHighlightAlpha() * alpha));
                                        canvas2.drawRect(0.0f, qd2Var.getTop(), cs1Var.getMeasuredWidth(), qd2Var.getBottom(), paint);
                                        paint.setAlpha(alpha);
                                        canvas2.restore();
                                    }
                                } else {
                                    int y = (int) qd2Var.getY();
                                    canvas2.save();
                                    if (currentPosition == null) {
                                        i15 = qd2Var.getMeasuredHeight();
                                        i14 = i17;
                                    } else {
                                        int measuredHeight5 = qd2Var.getMeasuredHeight() + y;
                                        long j = 0;
                                        float f4 = 0.0f;
                                        int i18 = 0;
                                        while (i18 < childCount) {
                                            View childAt2 = cs1Var.getChildAt(i18);
                                            int i19 = i17;
                                            if (childAt2 instanceof qd2) {
                                                qd2 qd2Var2 = (qd2) childAt2;
                                                if (qd2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                                    b87 backgroundDrawable2 = qd2Var2.getBackgroundDrawable();
                                                    i16 = i18;
                                                    y = Math.min(y, (int) qd2Var2.getY());
                                                    measuredHeight5 = Math.max(measuredHeight5, qd2Var2.getMeasuredHeight() + ((int) qd2Var2.getY()));
                                                    long j2 = backgroundDrawable2.l;
                                                    if (j2 > j) {
                                                        j = j2;
                                                        f = qd2Var2.getX() + backgroundDrawable2.h;
                                                        f4 = qd2Var2.getY() + backgroundDrawable2.i;
                                                    }
                                                    i18 = i16 + 1;
                                                    i17 = i19;
                                                }
                                            }
                                            i16 = i18;
                                            i18 = i16 + 1;
                                            i17 = i19;
                                        }
                                        i14 = i17;
                                        backgroundDrawable.j = f;
                                        backgroundDrawable.k = f4 - y;
                                        i15 = measuredHeight5 - y;
                                    }
                                    int i20 = i15 + y;
                                    canvas2.clipRect(0, y, cs1Var.getMeasuredWidth(), i20);
                                    Paint c12 = cs1Var.c1("paintChatMessageBackgroundSelected");
                                    ew1 ew1Var3 = gw1Var.Da;
                                    if (ew1Var3 == null || ew1Var3.q || c12 == null) {
                                        backgroundDrawable.b = null;
                                        backgroundDrawable.a.setColor(svb.w0(svb.yd, nvbVar));
                                    } else {
                                        backgroundDrawable.b = c12;
                                        if (gw1Var.X7()) {
                                            measuredHeight2 = gw1Var.A0.getTop();
                                        } else {
                                            aVar2 = ((e) gw1Var).actionBar;
                                            measuredHeight2 = aVar2.getMeasuredHeight();
                                        }
                                        float backgroundTranslationY2 = measuredHeight2 - gw1Var.m1.getBackgroundTranslationY();
                                        int backgroundSizeY2 = gw1Var.m1.getBackgroundSizeY();
                                        ew1 ew1Var4 = gw1Var.Da;
                                        if (ew1Var4 != null) {
                                            ew1Var4.c(qd2Var.getX(), backgroundTranslationY2, cs1Var.getMeasuredWidth(), backgroundSizeY2);
                                        } else {
                                            svb.q(qd2Var.getX(), backgroundTranslationY2, cs1Var.getMeasuredWidth(), backgroundSizeY2);
                                        }
                                    }
                                    backgroundDrawable.setBounds(0, y, cs1Var.getMeasuredWidth(), i20);
                                    backgroundDrawable.draw(canvas2);
                                    canvas2.restore();
                                }
                            } else {
                                i14 = i17;
                                z2 = true;
                            }
                            f97Var2 = currentMessagesGroup2;
                        } else {
                            i14 = i17;
                            z2 = true;
                        }
                        if (gw1Var.b9 != qd2Var && currentMessagesGroup2 == null && qd2Var.K0()) {
                            canvas2.save();
                            canvas2.translate(qd2Var.getX(), qd2Var.getY() + qd2Var.getPaddingTop());
                            if (qd2Var.getScaleX() != 1.0f) {
                                canvas2.scale(qd2Var.getScaleX(), qd2Var.getScaleY(), qd2Var.getPivotX(), qd2Var.getHeight() >> 1);
                            }
                            qd2Var.L0(canvas2, z2, false);
                            canvas2.restore();
                        }
                    } else {
                        i14 = i17;
                        if (childAt instanceof km1) {
                            km1 km1Var = (km1) childAt;
                            if (km1Var.S()) {
                                canvas2.save();
                                canvas2.translate(km1Var.getX(), km1Var.getY() + km1Var.getPaddingTop());
                                canvas2.scale(km1Var.getScaleX(), km1Var.getScaleY(), km1Var.getMeasuredWidth() / 2.0f, km1Var.getMeasuredHeight() / 2.0f);
                                canvas2.translate(gw1Var.n7() / 2.0f, 0.0f);
                                km1Var.H(canvas2, true);
                                km1Var.L(canvas2, true);
                                canvas2.restore();
                            }
                        }
                    }
                    i17 = i14 + 1;
                }
            }
            i14 = i17;
            i17 = i14 + 1;
        }
        View view = gw1Var.b9;
        f97 currentMessagesGroup3 = view instanceof qd2 ? ((qd2) view).getCurrentMessagesGroup() : null;
        int i21 = 0;
        while (i21 < 3) {
            ArrayList arrayList2 = cs1Var.m3;
            arrayList2.clear();
            if (i21 != i2 || gw1Var.A0.W1) {
                int i22 = 0;
                while (i22 < childCount) {
                    View childAt3 = gw1Var.A0.getChildAt(i22);
                    if (childAt3 instanceof qd2) {
                        qd2 qd2Var3 = (qd2) childAt3;
                        if (childAt3.getY() <= gw1Var.A0.getHeight() && childAt3.getY() + childAt3.getHeight() >= f && qd2Var3.getVisibility() != i && (currentMessagesGroup = qd2Var3.getCurrentMessagesGroup()) != null) {
                            e97 e97Var2 = currentMessagesGroup.m;
                            if (i21 == 0) {
                                i6 = i;
                                i7 = 1;
                                if (currentMessagesGroup.d.size() == 1) {
                                    i22++;
                                    i = i6;
                                    i2 = 2;
                                    f = 0.0f;
                                }
                            } else {
                                i6 = i;
                                i7 = 1;
                            }
                            if ((i21 != i7 || e97Var2.i) && ((i21 != 0 || !qd2Var3.getMessageObject().Z) && (i21 != 1 || qd2Var3.getMessageObject().Z))) {
                                boolean z4 = qd2Var3.Oa;
                                if (i21 == i2) {
                                    if (!z4) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                        e97Var2.a = 0;
                                        e97Var2.b = 0;
                                        e97Var2.c = 0;
                                        e97Var2.d = 0;
                                        e97Var2.l = false;
                                        e97Var2.k = false;
                                        e97Var2.m = qd2Var3;
                                        arrayList2.add(currentMessagesGroup);
                                    }
                                    e97Var2.k = qd2Var3.J2();
                                    e97Var2.l = qd2Var3.I2();
                                    backgroundDrawableLeft = qd2Var3.getBackgroundDrawableLeft() + qd2Var3.getLeft();
                                    backgroundDrawableRight = qd2Var3.getBackgroundDrawableRight() + qd2Var3.getLeft();
                                    int backgroundDrawableTop = qd2Var3.getBackgroundDrawableTop() + qd2Var3.getPaddingTop() + qd2Var3.getTop();
                                    int backgroundDrawableBottom = qd2Var3.getBackgroundDrawableBottom() + qd2Var3.getPaddingTop() + qd2Var3.getTop();
                                    if ((qd2Var3.getCurrentPosition().l & 4) == 0) {
                                        backgroundDrawableTop -= ul.M(10.0f);
                                    }
                                    i8 = backgroundDrawableTop;
                                    if ((qd2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = ul.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    i9 = backgroundDrawableBottom;
                                    if (qd2Var3.Oa) {
                                        e97Var2.m = qd2Var3;
                                    }
                                    i10 = e97Var2.b;
                                    if (i10 != 0 || i8 < i10) {
                                        e97Var2.b = i8;
                                    }
                                    i11 = e97Var2.d;
                                    if (i11 != 0 || i9 > i11) {
                                        e97Var2.d = i9;
                                    }
                                    i12 = e97Var2.a;
                                    if (i12 != 0 || backgroundDrawableLeft < i12) {
                                        e97Var2.a = backgroundDrawableLeft;
                                    }
                                    i13 = e97Var2.c;
                                    if (i13 != 0 || backgroundDrawableRight > i13) {
                                        e97Var2.c = backgroundDrawableRight;
                                    }
                                } else {
                                    if (z4) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                    }
                                    e97Var2.k = qd2Var3.J2();
                                    e97Var2.l = qd2Var3.I2();
                                    backgroundDrawableLeft = qd2Var3.getBackgroundDrawableLeft() + qd2Var3.getLeft();
                                    backgroundDrawableRight = qd2Var3.getBackgroundDrawableRight() + qd2Var3.getLeft();
                                    int backgroundDrawableTop2 = qd2Var3.getBackgroundDrawableTop() + qd2Var3.getPaddingTop() + qd2Var3.getTop();
                                    int backgroundDrawableBottom2 = qd2Var3.getBackgroundDrawableBottom() + qd2Var3.getPaddingTop() + qd2Var3.getTop();
                                    if ((qd2Var3.getCurrentPosition().l & 4) == 0) {
                                    }
                                    i8 = backgroundDrawableTop2;
                                    if ((qd2Var3.getCurrentPosition().l & 8) == 0) {
                                    }
                                    i9 = backgroundDrawableBottom2;
                                    if (qd2Var3.Oa) {
                                    }
                                    i10 = e97Var2.b;
                                    if (i10 != 0) {
                                    }
                                    e97Var2.b = i8;
                                    i11 = e97Var2.d;
                                    if (i11 != 0) {
                                    }
                                    e97Var2.d = i9;
                                    i12 = e97Var2.a;
                                    if (i12 != 0) {
                                    }
                                    e97Var2.a = backgroundDrawableLeft;
                                    i13 = e97Var2.c;
                                    if (i13 != 0) {
                                    }
                                    e97Var2.c = backgroundDrawableRight;
                                }
                            }
                            i22++;
                            i = i6;
                            i2 = 2;
                            f = 0.0f;
                        }
                    }
                    i6 = i;
                    i22++;
                    i = i6;
                    i2 = 2;
                    f = 0.0f;
                }
                i3 = i;
                int i23 = 0;
                while (i23 < arrayList2.size()) {
                    f97 f97Var3 = (f97) arrayList2.get(i23);
                    e97 e97Var3 = f97Var3.m;
                    ArrayList arrayList3 = f97Var3.d;
                    float T1 = e97Var3.m.T1(true);
                    float f5 = e97Var3.a + T1 + e97Var3.e;
                    float f6 = e97Var3.b + e97Var3.f;
                    float f7 = e97Var3.g + e97Var3.c + T1;
                    float f8 = e97Var3.d + e97Var3.h;
                    if (!e97Var3.j) {
                        f6 += e97Var3.m.getTranslationY();
                        f8 += e97Var3.m.getTranslationY();
                    }
                    float f9 = f6;
                    if (f8 > ul.M(20.0f) + gw1Var.A0.getMeasuredHeight()) {
                        f8 = ul.M(20.0f) + gw1Var.A0.getMeasuredHeight();
                    }
                    boolean z5 = (e97Var3.m.getScaleX() == f2 && e97Var3.m.getScaleY() == f2) ? false : true;
                    if (z5) {
                        canvas2.save();
                        f97Var = f97Var3;
                        i5 = i21;
                        arrayList = arrayList2;
                        canvas2.scale(e97Var3.m.getScaleX(), e97Var3.m.getScaleY(), iq1.y(f7, f5, 2.0f, f5), iq1.y(f8, f9, 2.0f, f9));
                    } else {
                        f97Var = f97Var3;
                        i5 = i21;
                        arrayList = arrayList2;
                    }
                    int size = arrayList3.size();
                    int i24 = 0;
                    while (true) {
                        if (i24 >= size) {
                            e97Var = e97Var3;
                            z = true;
                            break;
                        }
                        k97 k97Var = (k97) arrayList3.get(i24);
                        e97Var = e97Var3;
                        if (gw1Var.o6[k97.B0(k97Var.k) == gw1Var.l6 ? (char) 0 : (char) 1].indexOfKey(k97Var.f1()) < 0) {
                            z = false;
                            break;
                        } else {
                            i24++;
                            e97Var3 = e97Var;
                        }
                    }
                    float f10 = f8;
                    gw1 gw1Var2 = gw1Var;
                    boolean z6 = z;
                    f97 f97Var4 = f97Var;
                    e97Var.m.J0(canvas, (int) f5, (int) f9, (int) f7, (int) f8, e97Var.k, e97Var.l, z6, 0);
                    if (f97Var4 != currentMessagesGroup3) {
                        e97Var.m = null;
                    }
                    e97Var.o = f97Var4.c;
                    if (z5) {
                        canvas.restore();
                        for (int i25 = 0; i25 < childCount; i25++) {
                            View childAt4 = gw1Var2.A0.getChildAt(i25);
                            if (childAt4 instanceof qd2) {
                                qd2 qd2Var4 = (qd2) childAt4;
                                if (qd2Var4.getCurrentMessagesGroup() == f97Var4) {
                                    int left = qd2Var4.getLeft();
                                    int top = qd2Var4.getTop();
                                    childAt4.setPivotX(((f7 - f5) / 2.0f) + (f5 - left));
                                    childAt4.setPivotY(((f10 - f9) / 2.0f) + (f9 - top));
                                }
                            }
                        }
                    }
                    i23++;
                    canvas2 = canvas;
                    gw1Var = gw1Var2;
                    i21 = i5;
                    arrayList2 = arrayList;
                }
                f3 = 0.0f;
                i4 = 2;
            } else {
                i3 = i;
                i4 = i2;
                f3 = f;
            }
            canvas2 = canvas;
            gw1Var = gw1Var;
            i = i3;
            f = f3;
            i2 = i4;
            i21++;
            cs1Var = this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H1(Canvas canvas, RectF rectF) {
        float f;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = this.i3;
        int size = arrayList3.size();
        gw1 gw1Var = this.H3;
        boolean z = 1;
        boolean z2 = false;
        if (size > 0) {
            for (int i = 0; i < size; i++) {
                qd2 qd2Var = (qd2) arrayList3.get(i);
                if (!gw1Var.Xa(qd2Var, rectF)) {
                    canvas.save();
                    canvas.translate(qd2Var.T1(false) + qd2Var.getLeft(), qd2Var.getY() + qd2Var.getPaddingTop());
                    qd2Var.z1(qd2Var.a() ? qd2Var.getAlpha() : 1.0f, canvas, true);
                    canvas.restore();
                }
            }
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.j3;
        int size2 = arrayList4.size();
        if (size2 > 0) {
            for (int i2 = 0; i2 < size2; i2++) {
                qd2 qd2Var2 = (qd2) arrayList4.get(i2);
                if (!gw1Var.Xa(qd2Var2, rectF)) {
                    float T1 = qd2Var2.T1(false) + qd2Var2.getLeft();
                    float y = qd2Var2.getY() + qd2Var2.getPaddingTop();
                    float alpha = qd2Var2.a() ? qd2Var2.getAlpha() : 1.0f;
                    canvas.save();
                    canvas.translate(T1, y);
                    qd2Var2.setInvalidatesParent(true);
                    qd2Var2.g1(canvas, alpha);
                    qd2Var2.setInvalidatesParent(false);
                    canvas.restore();
                }
            }
            arrayList4.clear();
        }
        ArrayList arrayList5 = this.k3;
        int size3 = arrayList5.size();
        if (size3 > 0) {
            int i3 = 0;
            while (i3 < size3) {
                qd2 qd2Var3 = (qd2) arrayList5.get(i3);
                if (gw1Var.Xa(qd2Var3, rectF)) {
                    arrayList2 = arrayList5;
                } else {
                    boolean z3 = (qd2Var3.getCurrentPosition() == null || (qd2Var3.getCurrentPosition().l & z) != 0) ? z2 : z;
                    float alpha2 = qd2Var3.a() ? qd2Var3.getAlpha() : 1.0f;
                    float T12 = qd2Var3.T1(z2) + qd2Var3.getLeft();
                    float y2 = qd2Var3.getY() + qd2Var3.getPaddingTop();
                    canvas.save();
                    f97 currentMessagesGroup = qd2Var3.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        e97 e97Var = currentMessagesGroup.m;
                        if (e97Var.j) {
                            float T13 = qd2Var3.T1(z);
                            float f2 = e97Var.a + T13 + e97Var.e;
                            arrayList2 = arrayList5;
                            float f3 = e97Var.b + e97Var.f;
                            float f4 = e97Var.c + T13 + e97Var.g;
                            float f5 = e97Var.d + e97Var.h;
                            if (!e97Var.j) {
                                f3 += qd2Var3.getTranslationY();
                                f5 += qd2Var3.getTranslationY();
                            }
                            canvas.clipRect(f2 + ul.M(8.0f), f3 + ul.M(8.0f), f4 - ul.M(8.0f), f5 - ul.M(8.0f));
                            if (qd2Var3.getTransitionParams().w0) {
                                canvas.translate(T12, y2);
                                qd2Var3.setInvalidatesParent(true);
                                qd2Var3.P0(alpha2, canvas, z3);
                                qd2Var3.setInvalidatesParent(false);
                            }
                            canvas.restore();
                        }
                    }
                    arrayList2 = arrayList5;
                    if (qd2Var3.getTransitionParams().w0) {
                    }
                    canvas.restore();
                }
                i3++;
                arrayList5 = arrayList2;
                z = 1;
                z2 = false;
            }
            f = 8.0f;
            arrayList5.clear();
        } else {
            f = 8.0f;
        }
        ArrayList arrayList6 = this.l3;
        int size4 = arrayList6.size();
        if (size4 > 0) {
            int i4 = 0;
            while (i4 < size4) {
                qd2 qd2Var4 = (qd2) arrayList6.get(i4);
                if (gw1Var.Xa(qd2Var4, rectF)) {
                    arrayList = arrayList6;
                } else {
                    boolean z4 = qd2Var4.getCurrentPosition() != null && (qd2Var4.getCurrentPosition().l & 1) == 0;
                    float alpha3 = qd2Var4.a() ? qd2Var4.getAlpha() : 1.0f;
                    float T14 = qd2Var4.T1(false) + qd2Var4.getLeft();
                    float y3 = qd2Var4.getY() + qd2Var4.getPaddingTop();
                    canvas.save();
                    f97 currentMessagesGroup2 = qd2Var4.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 != null) {
                        e97 e97Var2 = currentMessagesGroup2.m;
                        if (e97Var2.j) {
                            float T15 = qd2Var4.T1(true);
                            float f6 = e97Var2.a + T15 + e97Var2.e;
                            float f7 = e97Var2.b + e97Var2.f;
                            float f8 = e97Var2.c + T15 + e97Var2.g;
                            arrayList = arrayList6;
                            float f9 = e97Var2.d + e97Var2.h;
                            if (!e97Var2.j) {
                                f7 += qd2Var4.getTranslationY();
                                f9 += qd2Var4.getTranslationY();
                            }
                            canvas.clipRect(f6 + ul.M(f), f7 + ul.M(f), f8 - ul.M(f), f9 - ul.M(f));
                            if (!z4 && qd2Var4.getTransitionParams().w0) {
                                canvas.translate(T14, y3);
                                qd2Var4.setInvalidatesParent(true);
                                qd2Var4.p1(canvas, alpha3, null);
                                qd2Var4.U0(canvas, alpha3);
                                qd2Var4.setInvalidatesParent(false);
                            }
                            canvas.restore();
                        }
                    }
                    arrayList = arrayList6;
                    if (!z4) {
                        canvas.translate(T14, y3);
                        qd2Var4.setInvalidatesParent(true);
                        qd2Var4.p1(canvas, alpha3, null);
                        qd2Var4.U0(canvas, alpha3);
                        qd2Var4.setInvalidatesParent(false);
                    }
                    canvas.restore();
                }
                i4++;
                arrayList6 = arrayList;
            }
            arrayList6.clear();
        }
    }

    public final void I1(boolean z) {
        float f;
        VelocityTracker velocityTracker;
        gw1 gw1Var = this.H3;
        if (!z || (velocityTracker = gw1Var.D9) == null) {
            f = 0.0f;
        } else {
            velocityTracker.computeCurrentVelocity(1000);
            f = gw1Var.D9.getXVelocity();
        }
        VelocityTracker velocityTracker2 = gw1Var.D9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            gw1Var.D9 = null;
        }
        gw1Var.A9 = false;
        gw1Var.C0.R = true;
        f8c f8cVar = gw1Var.n0;
        if (f8cVar != null) {
            f8cVar.settle(f);
        }
    }

    public final void J1(MotionEvent motionEvent) {
        TLRPC.Chat chat;
        f97 T6;
        k97 k97Var;
        boolean z;
        ArrayList arrayList;
        TLRPC.Chat chat2;
        boolean z2;
        gw1 gw1Var = this.H3;
        if (motionEvent != null) {
            gw1Var.R4 = true;
        }
        if (gw1Var.k8() && gw1Var.x9 == null) {
            if (motionEvent == null) {
                if (gw1Var.A9) {
                    I1(false);
                }
                gw1Var.z9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) gw1Var).inPreviewMode;
                    boolean z3 = (z2 || gw1Var.A7() || motionEvent.getX() < ((float) getMeasuredWidth()) * 0.55f) ? false : true;
                    gw1Var.z9 = z3;
                    if (z3) {
                        gw1Var.A9 = false;
                        gw1Var.B9 = motionEvent.getX();
                        gw1Var.C9 = motionEvent.getY();
                        VelocityTracker velocityTracker = gw1Var.D9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        gw1Var.D9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                    gw1Var.A9 = false;
                } else if (gw1Var.z9 || gw1Var.A9) {
                    if (actionMasked != 2) {
                        if (actionMasked == 1 || actionMasked == 3) {
                            if (gw1Var.A9) {
                                VelocityTracker velocityTracker2 = gw1Var.D9;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.addMovement(motionEvent);
                                }
                                I1(actionMasked == 1);
                            }
                            gw1Var.z9 = false;
                            return;
                        }
                        return;
                    }
                    VelocityTracker velocityTracker3 = gw1Var.D9;
                    if (velocityTracker3 != null) {
                        velocityTracker3.addMovement(motionEvent);
                    }
                    float x = motionEvent.getX() - gw1Var.B9;
                    float abs = Math.abs(motionEvent.getY() - gw1Var.C9);
                    if (!gw1Var.z9 || gw1Var.A9 || getScrollState() != 0 || x > (-ul.b1(true, 0.4f)) || Math.abs(x) / 3.0f <= abs || gw1Var.C6() == null) {
                        if (gw1Var.A9) {
                            gw1Var.n0.setProgress((-(motionEvent.getX() - gw1Var.B9)) / gw1Var.n0.getContentWidth());
                            return;
                        }
                        return;
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    super.onInterceptTouchEvent(obtain2);
                    obtain2.recycle();
                    gw1Var.C0.R = false;
                    gw1Var.z9 = false;
                    gw1Var.A9 = true;
                    gw1Var.B9 = motionEvent.getX();
                    f8c f8cVar = gw1Var.n0;
                    ValueAnimator valueAnimator = f8cVar.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        f8cVar.K = null;
                    }
                    ul.v1(gw1Var.m1);
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        return;
                    }
                    return;
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !gw1Var.E9 && !gw1Var.y9 && gw1Var.x9 == null) {
            z = ((e) gw1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof qd2)) {
                    if (!(pressedChildView instanceof km1)) {
                        return;
                    }
                    km1 km1Var = (km1) pressedChildView;
                    float x2 = motionEvent.getX() - pressedChildView.getX();
                    float y = motionEvent.getY() - pressedChildView.getY();
                    if (!km1Var.U()) {
                        return;
                    }
                    axc axcVar = km1Var.I0;
                    float f = (x2 - km1Var.K0) - (km1Var.j0 / 2.0f);
                    float paddingTop = (y - km1Var.L0) - km1Var.getPaddingTop();
                    zwc zwcVar = axcVar.m;
                    if (zwcVar != null && zwcVar.n && axcVar.w.contains((int) f, (int) paddingTop)) {
                        return;
                    }
                }
                if (gw1Var.x9 != null) {
                    gw1Var.Cc(0.0f);
                }
                gw1Var.x9 = pressedChildView;
                k97 p7 = gw1Var.p7();
                boolean O4 = gw1Var.O4(p7);
                int i = gw1Var.g4;
                if ((i != 0 && i != 5 && i != 8 && (i != 3 || gw1Var.s4 != gw1Var.getUserConfig().e())) || (((arrayList = gw1Var.p4) != null && arrayList.contains(p7)) || ((gw1Var.Z6(p7) == 1 && (k97.B0(p7.k) == gw1Var.d7 || p7.n5())) || ((gw1Var.h == null && p7.f1() < 0) || (((chat2 = gw1Var.e) != null && se2.c0(chat2) && !O4) || gw1Var.A7() || (k97.d3(p7.k) && p7.O3())))))) {
                    gw1Var.Cc(0.0f);
                    gw1Var.x9 = null;
                    return;
                } else {
                    this.p3 = motionEvent.getPointerId(0);
                    gw1Var.y9 = true;
                    this.n3 = (int) motionEvent.getX();
                    this.o3 = (int) motionEvent.getY();
                    return;
                }
            }
        }
        if (gw1Var.x9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.p3) {
            int max = Math.max(ul.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.n3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.o3);
            if (getScrollState() == 0 && gw1Var.y9 && !gw1Var.E9 && max <= (-ul.b1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                gw1Var.x9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                gw1Var.C0.R = false;
                gw1Var.y9 = false;
                gw1Var.E9 = true;
                this.n3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            }
            if (gw1Var.E9) {
                if (Math.abs(max) < ul.M(50.0f)) {
                    this.t3 = false;
                } else if (!this.t3) {
                    try {
                        performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    this.t3 = true;
                }
                float f2 = max;
                gw1Var.Cc(f2);
                k97 p72 = gw1Var.p7();
                if (p72 != null && (p72.h4() || k97.L4(p72.k))) {
                    gw1Var.xd(false, false);
                }
                View view = gw1Var.x9;
                if (view instanceof qd2) {
                    K1((qd2) view, f2);
                }
                invalidate();
                return;
            }
            return;
        }
        if (gw1Var.x9 != null) {
            if (motionEvent != null) {
                if (motionEvent.getPointerId(0) != this.p3) {
                    return;
                }
                if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1 && motionEvent.getAction() != 6) {
                    return;
                }
            }
            if (motionEvent != null && motionEvent.getAction() != 3) {
                View view2 = gw1Var.x9;
                if (Math.abs(view2 instanceof qd2 ? ((qd2) view2).T1(false) : view2 instanceof km1 ? ((km1) view2).getWalletSlidingOffset() : 0.0f) >= ul.M(50.0f)) {
                    k97 p73 = gw1Var.p7();
                    boolean O42 = gw1Var.O4(p73);
                    xs1 xs1Var = gw1Var.d1;
                    if ((xs1Var == null || xs1Var.getVisibility() != 0 || ((gw1Var.X0 && O42) || p73.X1)) && ((chat = gw1Var.e) == null || ((!se2.r0(chat) || gw1Var.j8()) && ((!se2.T(gw1Var.e) || se2.w(5, gw1Var.e) || gw1Var.e.megagroup) && se2.n(gw1Var.e))))) {
                        gw1Var.ec(gw1Var.p7());
                    } else {
                        if (p73.d1() != 0 && (T6 = gw1Var.T6(p73.d1())) != null && (k97Var = T6.h) != null) {
                            p73 = k97Var;
                        }
                        gw1Var.F5 = p73;
                        Bundle j = xg4.j(3, "onlySelect", "dialogsType", true);
                        j.putBoolean("quote", true);
                        j.putBoolean("reply_to", true);
                        gw1Var.Wa(j, p73);
                        j.putInt("messagesCount", 1);
                        j.putBoolean("canSelectTopics", true);
                        xl3 xl3Var = new xl3(j);
                        xl3Var.E2 = gw1Var;
                        gw1Var.presentFragment(xl3Var);
                    }
                }
            }
            View view3 = gw1Var.x9;
            float slidingOffsetX = view3 instanceof qd2 ? ((qd2) view3).getSlidingOffsetX() : view3 instanceof km1 ? ((km1) view3).getWalletSlidingOffset() : 0.0f;
            this.s3 = slidingOffsetX;
            if (slidingOffsetX == 0.0f) {
                gw1Var.x9 = null;
            }
            this.q3 = System.currentTimeMillis();
            this.r3 = 0.0f;
            invalidate();
            gw1Var.y9 = false;
            gw1Var.E9 = false;
            gw1Var.C0.R = true;
        }
    }

    @Override // ce9
    public final boolean K0(View view) {
        return (view.getVisibility() == 4 || view.getVisibility() == 8) ? false : true;
    }

    public final void K1(qd2 qd2Var, float f) {
        f97 currentMessagesGroup = qd2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != qd2Var && (childAt instanceof qd2)) {
                qd2 qd2Var2 = (qd2) childAt;
                if (qd2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    qd2Var2.setSlidingOffset(f);
                    qd2Var2.invalidate();
                }
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final AccessibilityNodeInfo createAccessibilityNodeInfo() {
        if (this.H3.h != null) {
            return null;
        }
        return super.createAccessibilityNodeInfo();
    }

    @Override // ce9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        gw1 gw1Var = this.H3;
        gw1Var.L8 = null;
        canvas.save();
        this.F1.setEmpty();
        if (gw1Var.ma != 0.0f) {
            int save = canvas.save();
            float measuredHeight = (-gw1Var.ma) - (gw1Var.ta != 0.0f ? (gw1Var.A0.getMeasuredHeight() - gw1Var.ma) * gw1Var.ta : 0.0f);
            gw1Var.Ya = measuredHeight;
            canvas.translate(0.0f, measuredHeight);
            G1(canvas, null);
            super.dispatchDraw(canvas);
            H1(canvas, null);
            canvas.restoreToCount(save);
        } else {
            G1(canvas, null);
            super.dispatchDraw(canvas);
            H1(canvas, null);
        }
        canvas.restore();
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:493)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:496)
        */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x002b, code lost:
    
        if ((java.lang.System.currentTimeMillis() - r2.f7) <= 200) goto L8;
     */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(android.graphics.Canvas r44) {
        /*
            Method dump skipped, instructions count: 1398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cs1.draw(android.graphics.Canvas):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:127:0x0285, code lost:
    
        if ((r4 & 1) != 0) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0237, code lost:
    
        if (r8.c != 0) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x022a, code lost:
    
        if (r9.getTransitionParams().x0 != false) goto L133;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x05b9  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x05ec  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x063c  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0686  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0665  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x061f  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0193  */
    /* JADX WARN: Type inference failed for: r0v44, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v45, types: [yo5] */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v53, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v54, types: [yo5] */
    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        qd2 qd2Var;
        boolean z;
        km1 km1Var;
        qd2 qd2Var2;
        int i;
        int i2;
        f97 f97Var;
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
        f97 f97Var2;
        ?? r0;
        int b2;
        int i3;
        float x;
        float y;
        byte b3;
        k97 k97Var;
        gw1 gw1Var = this.H3;
        if (gw1Var.g8()) {
            invalidate();
        }
        boolean z8 = view == gw1Var.b9;
        if (view instanceof qd2) {
            qd2Var = (qd2) view;
            z = qd2Var.xb.x0;
        } else {
            qd2Var = null;
            z = false;
        }
        if (((view.getY() > getMeasuredHeight() || view.getY() + view.getMeasuredHeight() < 0.0f) && !z) || view.getVisibility() == 4 || view.getVisibility() == 8) {
            z8 = true;
        }
        if (view instanceof qd2) {
            qd2Var2 = (qd2) view;
            if (gw1Var.F6.contains(qd2Var2)) {
                z8 = true;
            }
            c97 currentPosition = qd2Var2.getCurrentPosition();
            f97Var = qd2Var2.getCurrentMessagesGroup();
            if (currentPosition != null) {
                int i4 = currentPosition.e;
                int i5 = currentPosition.i;
                if (i4 != i5 && i5 == 1000 && currentPosition.m == null && f97Var.b) {
                    i = qd2Var2.getBackgroundDrawableLeft();
                    i2 = 0;
                    b3 = qd2Var2.L1;
                    if (b3 != 7) {
                    }
                    gw1Var.L8 = qd2Var2;
                    if (!z8) {
                    }
                    if (z8) {
                    }
                    km1Var = null;
                } else if (currentPosition.m != null) {
                    i2 = view.getBottom() - ul.M((qd2Var2.I2() ? 1 : 0) + 1);
                    i = 0;
                    b3 = qd2Var2.L1;
                    if ((b3 != 7 || b3 == 4) && (k97Var = qd2Var2.S5) != null && k97Var.D != 5 && MediaController.z().H(qd2Var2.S5)) {
                        gw1Var.L8 = qd2Var2;
                    }
                    if (!z8) {
                        View view2 = gw1Var.b9;
                        if (view2 instanceof qd2) {
                            qd2 qd2Var3 = (qd2) view2;
                            if (qd2Var3.getCurrentMessagesGroup() != null && qd2Var3.getCurrentMessagesGroup() == f97Var) {
                                z8 = true;
                            }
                        }
                    }
                    if (z8) {
                        qd2Var2.getPhotoImage().getClass();
                    }
                    km1Var = null;
                }
            }
            i = 0;
            i2 = 0;
            b3 = qd2Var2.L1;
            if (b3 != 7) {
            }
            gw1Var.L8 = qd2Var2;
            if (!z8) {
            }
            if (z8) {
            }
            km1Var = null;
        } else {
            km1Var = view instanceof km1 ? (km1) view : null;
            qd2Var2 = null;
            i = 0;
            i2 = 0;
            f97Var = null;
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
            boolean z9 = (qd2Var2 == null || qd2Var2.xb.w1 || f97Var == null || !f97Var.m.j) ? false : true;
            if (z9) {
                canvas.save();
                float T1 = qd2Var2.T1(true);
                e97 e97Var = f97Var.m;
                z2 = true;
                float f6 = e97Var.c + T1;
                f = 0.0f;
                canvas.clipRect(e97Var.a + T1 + e97Var.e + ul.M(4.0f), e97Var.b + e97Var.f + ul.M(4.0f), (f6 + e97Var.g) - ul.M(4.0f), (e97Var.d + e97Var.h) - ul.M(4.0f));
            } else {
                z2 = true;
                f = 0.0f;
            }
            if (qd2Var2 != null) {
                xd2 xd2Var = qd2Var2.xb;
                if (xd2Var.w1) {
                    canvas.save();
                    canvas.translate(qd2Var2.getX(), qd2Var2.getY());
                    qd2Var2.c1(canvas);
                    canvas.restore();
                    z3 = xd2Var.h;
                } else if (z9) {
                    z3 = super.drawChild(canvas, view, j);
                }
                if (z9) {
                    canvas.restore();
                }
                if (qd2Var2 == null && qd2Var2.k2()) {
                    canvas.save();
                    canvas.translate(qd2Var2.getX(), qd2Var2.getPaddingTopAnimated() + qd2Var2.getY());
                    qd2Var2.h1(canvas);
                    canvas.restore();
                } else if (km1Var != null) {
                    canvas.save();
                    canvas.translate(km1Var.getX(), km1Var.getY());
                    km1Var.K(canvas);
                    canvas.restore();
                }
            }
            z3 = super.drawChild(canvas, view, j);
            if (z9) {
            }
            if (qd2Var2 == null) {
            }
            if (km1Var != null) {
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
        if (qd2Var2 != null) {
            qd2Var2.R0(canvas);
        }
        if (view.getTranslationY() != f2) {
            canvas.restore();
        }
        if (view.getTranslationY() != f2) {
            canvas.save();
            canvas.translate(f2, view.getTranslationY());
        }
        if (qd2Var2 != null) {
            k97 messageObject = qd2Var2.getMessageObject();
            c97 currentPosition2 = qd2Var2.getCurrentPosition();
            if (!z8) {
                if (currentPosition2 != null) {
                    if (!currentPosition2.h) {
                        if (currentPosition2.a == 0) {
                        }
                        if (currentPosition2 == null || qd2Var2.getTransitionParams().D0 || qd2Var2.getTransitionParams().x0) {
                            if (currentPosition2 != null || (currentPosition2.l & qd2Var2.F()) != 0) {
                                this.k3.add(qd2Var2);
                            }
                            if (currentPosition2 != null) {
                                int i6 = currentPosition2.l;
                                if ((i6 & 8) != 0) {
                                }
                            }
                            this.l3.add(qd2Var2);
                        }
                        if (gw1Var.K8 != null && ((messageObject.h4() || k97.L4(messageObject.k)) && !messageObject.T4() && MediaController.z().H(messageObject))) {
                            ImageReceiver photoImage = qd2Var2.getPhotoImage();
                            x = qd2Var2.getX() + photoImage.L0;
                            y = (gw1Var.A0.getY() + ((qd2Var2.getY() + qd2Var2.getPaddingTop()) + photoImage.M0)) - gw1Var.K8.getTop();
                            if (gw1Var.K8.getTranslationX() == x || gw1Var.K8.getTranslationY() != y) {
                                gw1Var.K8.setTranslationX(x);
                                gw1Var.K8.setTranslationY(y);
                                gw1Var.fragmentView.invalidate();
                                gw1Var.K8.invalidate();
                            }
                        }
                    }
                }
                if (currentPosition2 == null || currentPosition2.h) {
                    this.i3.add(qd2Var2);
                }
                if ((currentPosition2 == null || (currentPosition2.a == 0 && currentPosition2.c == 0)) && qd2Var2.j2()) {
                    this.j3.add(qd2Var2);
                }
                if (currentPosition2 == null) {
                }
                if (currentPosition2 != null) {
                }
                this.k3.add(qd2Var2);
                if (currentPosition2 != null) {
                }
                this.l3.add(qd2Var2);
                if (gw1Var.K8 != null) {
                    ImageReceiver photoImage2 = qd2Var2.getPhotoImage();
                    x = qd2Var2.getX() + photoImage2.L0;
                    y = (gw1Var.A0.getY() + ((qd2Var2.getY() + qd2Var2.getPaddingTop()) + photoImage2.M0)) - gw1Var.K8.getTop();
                    if (gw1Var.K8.getTranslationX() == x) {
                    }
                    gw1Var.K8.setTranslationX(x);
                    gw1Var.K8.setTranslationY(y);
                    gw1Var.fragmentView.invalidate();
                    gw1Var.K8.invalidate();
                }
            }
        }
        if (qd2Var != null) {
            k97 messageObject2 = qd2Var.getMessageObject();
            c97 currentPosition3 = qd2Var.getCurrentPosition();
            ImageReceiver avatarImage = qd2Var.getAvatarImage();
            if (avatarImage != null && gw1Var.m7() < 1.0f) {
                f97 u7 = gw1Var.u7(messageObject2);
                if (!qd2Var.getMessageObject().Z) {
                    gw1Var.A0.getClass();
                    if (RecyclerView.S(view) != -1) {
                        z5 = z2;
                        z6 = (!gw1Var.A0.W1 || (u7 != null && u7.m.j)) ? z2 : false;
                        paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                        if (qd2Var.l()) {
                            if (qd2Var.Oa) {
                                b2 = ((SparseArray) gw1Var.q9.s).indexOfValue(view);
                                if (b2 >= 0) {
                                    b2 = ((SparseArray) gw1Var.q9.s).keyAt(b2);
                                }
                            } else {
                                b2 = gw1Var.A0.U(view).b();
                            }
                            if (b2 >= 0) {
                                if (u7 != null) {
                                    ArrayList arrayList = u7.e;
                                    if (currentPosition3 != null) {
                                        int indexOf = arrayList.indexOf(currentPosition3);
                                        f4 = 1.0f;
                                        int size = arrayList.size();
                                        z4 = z3;
                                        if ((currentPosition3.l & 8) == 0) {
                                            i3 = b2 - 1;
                                            int i7 = indexOf + 1;
                                            while (i7 < size) {
                                                z7 = z5;
                                                if (((c97) arrayList.get(i7)).c > currentPosition3.d) {
                                                    break;
                                                }
                                                i3--;
                                                i7++;
                                                z5 = z7;
                                            }
                                        } else {
                                            i3 = (b2 - size) + indexOf;
                                        }
                                        z7 = z5;
                                        if (qd2Var.Oa) {
                                            if (gw1Var.A0.L(i3) != null) {
                                                if (view.getTranslationY() != 0.0f) {
                                                    canvas.restore();
                                                }
                                                avatarImage.v0(false, false);
                                                return z4;
                                            }
                                        } else if (((View) ((SparseArray) gw1Var.q9.s).get(i3)) != null) {
                                            if (view.getTranslationY() != 0.0f) {
                                                canvas.restore();
                                            }
                                            avatarImage.v0(false, false);
                                            return z4;
                                        }
                                        checkBoxTranslation = qd2Var.getCheckBoxTranslation() + qd2Var.getSlidingOffsetX();
                                        layoutHeight = (int) (qd2Var2.getLayoutHeight() + qd2Var2.getTransitionParams().j0 + ((int) (qd2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                        int measuredHeight = gw1Var.A0.getMeasuredHeight() - gw1Var.A0.getPaddingBottom();
                                        boolean z10 = ((!qd2Var.m1 || qd2Var.n1) && checkBoxTranslation == 0.0f) ? z2 : false;
                                        if (!qd2Var.K2() || qd2Var.getTransitionParams().l2) {
                                            if (qd2Var.getTransitionParams().l2) {
                                                float f7 = qd2Var.getTransitionParams().L1;
                                                if (!qd2Var.K2()) {
                                                    f7 = f4 - f7;
                                                }
                                                layoutHeight = (int) xg4.A(f4, f7, Math.min(layoutHeight, measuredHeight), layoutHeight * f7);
                                            }
                                        } else if (layoutHeight > measuredHeight) {
                                            layoutHeight = measuredHeight;
                                        }
                                        if (!z6 && view.getTranslationY() != 0.0f) {
                                            canvas.restore();
                                        }
                                        if (qd2Var.i()) {
                                            if (qd2Var.Oa) {
                                                b = ((SparseArray) gw1Var.q9.s).indexOfValue(view);
                                                if (b >= 0) {
                                                    b = ((SparseArray) gw1Var.q9.s).keyAt(b);
                                                }
                                            } else {
                                                b = gw1Var.A0.U(view).b();
                                            }
                                            if (b >= 0) {
                                                int i8 = b;
                                                float f8 = checkBoxTranslation;
                                                qd2 qd2Var4 = qd2Var;
                                                int i9 = 0;
                                                while (i9 < 20) {
                                                    i9++;
                                                    if (u7 != null) {
                                                        ArrayList arrayList2 = u7.e;
                                                        if (currentPosition3 != null) {
                                                            int indexOf2 = arrayList2.indexOf(currentPosition3);
                                                            if (indexOf2 < 0) {
                                                                break;
                                                            }
                                                            arrayList2.size();
                                                            f97Var2 = u7;
                                                            if ((currentPosition3.l & 4) != 0) {
                                                                i8 = i8 + indexOf2 + 1;
                                                            } else {
                                                                i8++;
                                                                for (int i10 = indexOf2 - 1; i10 >= 0 && ((c97) arrayList2.get(i10)).d >= currentPosition3.c; i10--) {
                                                                    i8++;
                                                                }
                                                            }
                                                            if (!qd2Var4.k()) {
                                                                ?? r02 = (View) ((SparseArray) gw1Var.q9.s).get(i8);
                                                                if (r02 == 0) {
                                                                    break;
                                                                }
                                                                paddingTop = r02.getPaddingTop() + r02.getTop();
                                                                if (!(r02 instanceof yo5)) {
                                                                    break;
                                                                }
                                                                r0 = (yo5) r02;
                                                                checkBoxTranslation = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation <= 0.0f) {
                                                                    checkBoxTranslation = f8;
                                                                }
                                                                if (!r0.i()) {
                                                                    qd2Var = r0;
                                                                    break;
                                                                }
                                                                f8 = checkBoxTranslation;
                                                                qd2Var4 = r0;
                                                                u7 = f97Var2;
                                                            } else {
                                                                ef9 L = gw1Var.A0.L(i8);
                                                                if (L == null) {
                                                                    break;
                                                                }
                                                                ?? r03 = L.a;
                                                                paddingTop = r03.getPaddingTop() + r03.getTop();
                                                                if (!(r03 instanceof qd2)) {
                                                                    break;
                                                                }
                                                                r0 = (yo5) r03;
                                                                checkBoxTranslation = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation <= 0.0f) {
                                                                    checkBoxTranslation = f8;
                                                                }
                                                                if (!r0.i()) {
                                                                    qd2Var = r0;
                                                                    break;
                                                                }
                                                                f8 = checkBoxTranslation;
                                                                qd2Var4 = r0;
                                                                u7 = f97Var2;
                                                            }
                                                        }
                                                    }
                                                    f97Var2 = u7;
                                                    i8++;
                                                    if (!qd2Var4.k()) {
                                                    }
                                                }
                                                qd2Var = qd2Var4;
                                                checkBoxTranslation = f8;
                                            }
                                        }
                                        if (layoutHeight - ul.M(48.0f) < paddingTop) {
                                            layoutHeight = ul.M(48.0f) + paddingTop;
                                        }
                                        if (!qd2Var.l()) {
                                            int bottom = z6 ? view.getBottom() : (int) (qd2Var.getDeltaBottom() + qd2Var.getY() + qd2Var.getMeasuredHeight());
                                            if (layoutHeight > bottom) {
                                                layoutHeight = bottom;
                                            }
                                        }
                                        canvas.save();
                                        if (checkBoxTranslation != 0.0f) {
                                            canvas.translate(checkBoxTranslation, 0.0f);
                                        }
                                        if (qd2Var instanceof qd2) {
                                            qd2 qd2Var5 = qd2Var;
                                            if (qd2Var5.getCurrentMessagesGroup() != null && qd2Var5.getCurrentMessagesGroup().m.j) {
                                                layoutHeight = (int) (layoutHeight - qd2Var5.getTranslationY());
                                            }
                                        }
                                        if (z7) {
                                            avatarImage.M0 = layoutHeight - ul.M(44.0f);
                                        }
                                        if (qd2Var.a()) {
                                            f5 = 1.0f;
                                            avatarImage.setAlpha(1.0f - gw1Var.m7());
                                        } else {
                                            avatarImage.setAlpha(qd2Var.getAlpha() * (1.0f - gw1Var.m7()));
                                            canvas.scale(qd2Var.getScaleX(), qd2Var.getScaleY(), qd2Var.getPivotX() + qd2Var.getX(), qd2Var.getY() + (qd2Var.getHeight() >> 1));
                                            f5 = 1.0f;
                                        }
                                        if (z7) {
                                            avatarImage.v0(z2, false);
                                        }
                                        if (gw1Var.m7() <= 0.0f) {
                                            canvas.scale(f5 - gw1Var.m7(), f5 - gw1Var.m7(), avatarImage.w(), avatarImage.x());
                                            f3 = 0.0f;
                                            canvas.translate(gw1Var.m7() * ul.M(24.0f), 0.0f);
                                        } else {
                                            f3 = 0.0f;
                                        }
                                        avatarImage.h(canvas, null);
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
                                if (qd2Var.Oa) {
                                }
                                checkBoxTranslation = qd2Var.getCheckBoxTranslation() + qd2Var.getSlidingOffsetX();
                                layoutHeight = (int) (qd2Var2.getLayoutHeight() + qd2Var2.getTransitionParams().j0 + ((int) (qd2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                int measuredHeight2 = gw1Var.A0.getMeasuredHeight() - gw1Var.A0.getPaddingBottom();
                                if (qd2Var.m1) {
                                }
                                if (qd2Var.K2()) {
                                }
                                if (qd2Var.getTransitionParams().l2) {
                                }
                                if (!z6) {
                                    canvas.restore();
                                }
                                if (qd2Var.i()) {
                                }
                                if (layoutHeight - ul.M(48.0f) < paddingTop) {
                                }
                                if (!qd2Var.l()) {
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                }
                                if (qd2Var instanceof qd2) {
                                }
                                if (z7) {
                                }
                                if (qd2Var.a()) {
                                }
                                if (z7) {
                                }
                                if (gw1Var.m7() <= 0.0f) {
                                }
                                avatarImage.h(canvas, null);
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
                        checkBoxTranslation = qd2Var.getCheckBoxTranslation() + qd2Var.getSlidingOffsetX();
                        layoutHeight = (int) (qd2Var2.getLayoutHeight() + qd2Var2.getTransitionParams().j0 + ((int) (qd2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                        int measuredHeight22 = gw1Var.A0.getMeasuredHeight() - gw1Var.A0.getPaddingBottom();
                        if (qd2Var.m1) {
                        }
                        if (qd2Var.K2()) {
                        }
                        if (qd2Var.getTransitionParams().l2) {
                        }
                        if (!z6) {
                        }
                        if (qd2Var.i()) {
                        }
                        if (layoutHeight - ul.M(48.0f) < paddingTop) {
                        }
                        if (!qd2Var.l()) {
                        }
                        canvas.save();
                        if (checkBoxTranslation != 0.0f) {
                        }
                        if (qd2Var instanceof qd2) {
                        }
                        if (z7) {
                        }
                        if (qd2Var.a()) {
                        }
                        if (z7) {
                        }
                        if (gw1Var.m7() <= 0.0f) {
                        }
                        avatarImage.h(canvas, null);
                        canvas.restore();
                        if (!z6) {
                        }
                        if (view.getTranslationY() != f3) {
                        }
                        return z4;
                    }
                }
                z5 = false;
                if (gw1Var.A0.W1) {
                }
                paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                if (qd2Var.l()) {
                }
                z4 = z3;
                z7 = z5;
                f4 = 1.0f;
                checkBoxTranslation = qd2Var.getCheckBoxTranslation() + qd2Var.getSlidingOffsetX();
                layoutHeight = (int) (qd2Var2.getLayoutHeight() + qd2Var2.getTransitionParams().j0 + ((int) (qd2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                int measuredHeight222 = gw1Var.A0.getMeasuredHeight() - gw1Var.A0.getPaddingBottom();
                if (qd2Var.m1) {
                }
                if (qd2Var.K2()) {
                }
                if (qd2Var.getTransitionParams().l2) {
                }
                if (!z6) {
                }
                if (qd2Var.i()) {
                }
                if (layoutHeight - ul.M(48.0f) < paddingTop) {
                }
                if (!qd2Var.l()) {
                }
                canvas.save();
                if (checkBoxTranslation != 0.0f) {
                }
                if (qd2Var instanceof qd2) {
                }
                if (z7) {
                }
                if (qd2Var.a()) {
                }
                if (z7) {
                }
                if (gw1Var.m7() <= 0.0f) {
                }
                avatarImage.h(canvas, null);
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

    /* JADX WARN: Removed duplicated region for block: B:193:0x072f  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x081f  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x073f  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x08c2  */
    /* JADX WARN: Removed duplicated region for block: B:226:? A[RETURN, SYNTHETIC] */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f2;
        int i;
        ve2 ve2Var;
        int i2;
        float f3;
        int i3;
        String M0;
        String M02;
        String M03;
        int i4;
        TLRPC.TL_forumTopic tL_forumTopic;
        int i5;
        cs1 cs1Var;
        Paint paint;
        Paint paint2;
        float f4;
        float f5;
        float f6;
        ao4 ao4Var;
        float f7;
        float f8;
        Paint paint3;
        float f9;
        Paint paint4;
        Paint paint5;
        float f10;
        float f11;
        Paint paint6;
        nvb nvbVar;
        float f12;
        ao4 ao4Var2;
        float f13;
        int i6;
        Paint paint7;
        super.onDraw(canvas);
        gw1 gw1Var = this.H3;
        View view = gw1Var.x9;
        if (view != null) {
            float slidingOffsetX = view instanceof qd2 ? ((qd2) view).getSlidingOffsetX() : view instanceof km1 ? ((km1) view).getWalletSlidingOffset() : 0.0f;
            if (!gw1Var.y9 && !gw1Var.E9 && this.s3 != 0.0f && slidingOffsetX != 0.0f) {
                long currentTimeMillis = System.currentTimeMillis();
                float f14 = ((currentTimeMillis - this.q3) / 180.0f) + this.r3;
                this.r3 = f14;
                if (f14 > 1.0f) {
                    this.r3 = 1.0f;
                    f14 = 1.0f;
                }
                this.q3 = currentTimeMillis;
                float interpolation = (1.0f - ul.F.getInterpolation(f14)) * this.s3;
                if (interpolation == 0.0f) {
                    this.s3 = 0.0f;
                }
                View view2 = gw1Var.x9;
                if (view2 instanceof qd2) {
                    K1((qd2) view2, interpolation);
                }
                gw1Var.Cc(interpolation);
                k97 p7 = gw1Var.p7();
                if (p7 != null && (p7.h4() || k97.L4(p7.k))) {
                    gw1Var.xd(false, false);
                }
                float f15 = this.r3;
                if (f15 == 1.0f || f15 == 0.0f) {
                    gw1Var.Cc(0.0f);
                    gw1Var.x9 = null;
                }
                invalidate();
            }
            if (gw1Var.x9 != null && Thread.currentThread() == Looper.getMainLooper().getThread()) {
                Paint c1 = c1("paintChatActionBackground");
                Paint paint8 = svb.h2;
                Paint paint9 = this.v3;
                if (paint9.getColor() != c1.getColor()) {
                    paint9.setColor(c1.getColor());
                }
                Paint paint10 = this.w3;
                if (paint10.getColor() != paint8.getColor()) {
                    paint10.setColor(paint8.getColor());
                }
                if (paint9.getShader() != c1.getShader()) {
                    paint9.setShader(c1.getShader());
                }
                if (paint10.getShader() != paint8.getShader()) {
                    paint10.setShader(paint8.getShader());
                }
                ao4 ao4Var3 = this.z3;
                float f16 = ao4Var3.a;
                f = 255.0f;
                float f17 = this.u3;
                float f18 = f16 / f17;
                f2 = 2.0f;
                int color = paint10.getColor();
                if (f18 > 1.0f) {
                    this.D3 = true;
                }
                View view3 = gw1Var.x9;
                i = 2;
                float T1 = view3 instanceof qd2 ? ((qd2) view3).T1(false) : view3 instanceof km1 ? ((km1) view3).getWalletSlidingOffset() : 0.0f;
                ao4 ao4Var4 = this.x3;
                float f19 = ao4Var4.a;
                ao4 ao4Var5 = this.B3;
                jxa jxaVar = this.C3;
                jxa jxaVar2 = this.A3;
                if (f19 == 0.0f) {
                    jxaVar2.d();
                    paint = c1;
                    paint2 = paint8;
                    jxaVar2.m.i = 0.0d;
                    ao4Var3.a = 0.0f;
                    jxaVar.d();
                    jxaVar.m.i = 0.0d;
                    ao4Var5.a = 0.0f;
                    this.D3 = false;
                } else {
                    paint = c1;
                    paint2 = paint8;
                }
                if (((float) jxaVar2.m.i) != f17) {
                    f4 = 1.0f;
                    f5 = t1f.a(((-T1) - ul.M(20.0f)) / ul.M(30.0f), 0.0f, 1.0f);
                } else {
                    f4 = 1.0f;
                    f5 = 1.0f;
                }
                if (f5 == f4) {
                    kxa kxaVar = jxaVar2.m;
                    f6 = 20.0f;
                    ao4Var = ao4Var5;
                    if (((float) kxaVar.i) != f17) {
                        double d = f17;
                        kxaVar.i = d;
                        jxaVar2.h();
                        jxaVar.m.i = d;
                        jxaVar.h();
                    }
                } else {
                    f6 = 20.0f;
                    ao4Var = ao4Var5;
                }
                float f20 = T1 <= ((float) (-ul.M(f6))) ? f17 : 0.0f;
                jxa jxaVar3 = this.y3;
                kxa kxaVar2 = jxaVar3.m;
                if (f20 != ((float) kxaVar2.i)) {
                    kxaVar2.i = f20;
                    if (!jxaVar3.f) {
                        jxaVar3.h();
                    }
                }
                float f21 = ao4Var4.a / f17;
                k97 p72 = gw1Var.p7();
                float measuredWidth = (T1 * ((p72 == null || !p72.O3()) ? 1.0f : 0.5f)) + getMeasuredWidth();
                float measuredHeight = (gw1Var.x9.getMeasuredHeight() / 2.0f) + gw1Var.x9.getTop();
                if (this.D3) {
                    f8 = f18;
                    f7 = 0.0f;
                } else {
                    f7 = 1.0f - f18;
                    f8 = f21;
                }
                int i7 = svb.d6;
                nvb nvbVar2 = this.o2;
                boolean z = qo2.h(svb.w0(i7, nvbVar2)) <= 0.5d;
                if (f21 != 0.0f) {
                    RectF rectF = ul.P;
                    ao4 ao4Var6 = ao4Var;
                    rectF.set((int) ((paint9.getStrokeWidth() / 2.0f) + (measuredWidth - (ul.M(16.0f) * f8))), (int) ((paint9.getStrokeWidth() / 2.0f) + (measuredHeight - (ul.M(16.0f) * f8))), (int) (((ul.M(16.0f) * f8) + measuredWidth) - (paint9.getStrokeWidth() / 2.0f)), (int) (((ul.M(16.0f) * f8) + measuredHeight) - (paint9.getStrokeWidth() / 2.0f)));
                    svb.q(0.0f, getY() + rectF.top, getMeasuredWidth(), ul.q.y);
                    if (f18 == 0.0f) {
                        int alpha = paint9.getAlpha();
                        paint9.setAlpha((int) (alpha * f21));
                        float f22 = f5 * 360.0f;
                        f9 = f21;
                        paint5 = paint;
                        f11 = f17;
                        nvbVar = nvbVar2;
                        f10 = measuredWidth;
                        paint6 = paint2;
                        f12 = f5;
                        ao4Var2 = ao4Var6;
                        canvas.drawArc(rectF, -90.0f, f22, false, paint9);
                        paint9.setAlpha(alpha);
                        if (gw1Var.Da.h()) {
                            int alpha2 = paint10.getAlpha();
                            paint4 = paint10;
                            if (z) {
                                paint4.setColor(-1);
                            }
                            paint4.setAlpha((int) (alpha2 * f9));
                            paint3 = paint9;
                            canvas2 = canvas;
                            canvas2.drawArc(rectF, -90.0f, f22, false, paint4);
                        } else {
                            paint3 = paint9;
                            paint4 = paint10;
                            canvas2 = canvas;
                        }
                    } else {
                        canvas2 = canvas;
                        paint3 = paint9;
                        f9 = f21;
                        paint4 = paint10;
                        paint5 = paint;
                        f10 = measuredWidth;
                        f11 = f17;
                        paint6 = paint2;
                        nvbVar = nvbVar2;
                        f12 = f5;
                        ao4Var2 = ao4Var6;
                    }
                } else {
                    canvas2 = canvas;
                    paint3 = paint9;
                    f9 = f21;
                    paint4 = paint10;
                    paint5 = paint;
                    f10 = measuredWidth;
                    f11 = f17;
                    paint6 = paint2;
                    nvbVar = nvbVar2;
                    f12 = f5;
                    ao4Var2 = ao4Var;
                }
                RectF rectF2 = ul.P;
                rectF2.set((int) (f10 - (ul.M(16.0f) * f8)), (int) (measuredHeight - (ul.M(16.0f) * f8)), (int) ((ul.M(16.0f) * f8) + f10), (int) ((ul.M(16.0f) * f8) + measuredHeight));
                int measuredWidth2 = getMeasuredWidth();
                Point point = ul.q;
                svb.q(0.0f, getY() + rectF2.top, measuredWidth2, point.y);
                this.E3.rewind();
                Path.Direction direction = Path.Direction.CW;
                this.E3.addRoundRect(rectF2, ul.M(16.0f) * f8, ul.M(16.0f) * f8, direction);
                int alpha3 = paint5.getAlpha();
                float f23 = f9 * 0.6f * f12;
                int i8 = (int) (alpha3 * f23);
                Paint paint11 = paint5;
                paint11.setAlpha(i8);
                canvas2.drawPath(this.E3, paint11);
                paint11.setAlpha(alpha3);
                if (gw1Var.Da.h()) {
                    int alpha4 = svb.h2.getAlpha();
                    if (z) {
                        f13 = f7;
                        svb.h2.setColor(-1);
                    } else {
                        f13 = f7;
                    }
                    svb.h2.setAlpha((int) (alpha4 * f23));
                    canvas2.drawPath(this.E3, svb.h2);
                    svb.h2.setAlpha(alpha4);
                } else {
                    f13 = f7;
                }
                int i9 = (f13 > 0.0f ? 1 : (f13 == 0.0f ? 0 : -1));
                if (i9 != 0) {
                    i6 = i9;
                    paint7 = paint6;
                    rectF2.set((int) (f10 - (ul.M(16.0f) * f13)), (int) (measuredHeight - (ul.M(16.0f) * f13)), (int) ((ul.M(16.0f) * f13) + f10), (int) ((ul.M(16.0f) * f13) + measuredHeight));
                    this.E3.rewind();
                    this.E3.addRoundRect(rectF2, ul.M(16.0f), ul.M(16.0f), direction);
                    canvas2.save();
                    canvas2.clipPath(this.E3, Region.Op.DIFFERENCE);
                } else {
                    i6 = i9;
                    paint7 = paint6;
                }
                rectF2.set((int) (f10 - (ul.M(16.0f) * f8)), (int) (measuredHeight - (ul.M(16.0f) * f8)), (int) ((ul.M(16.0f) * f8) + f10), (int) ((ul.M(16.0f) * f8) + measuredHeight));
                svb.q(0.0f, getY() + rectF2.top, getMeasuredWidth(), point.y);
                this.E3.rewind();
                this.E3.addRoundRect(rectF2, ul.M(16.0f) * f8, ul.M(16.0f) * f8, direction);
                int alpha5 = paint11.getAlpha();
                float f24 = 0.4f * f9;
                paint11.setAlpha((int) (alpha5 * f24));
                canvas2.drawPath(this.E3, paint11);
                paint11.setAlpha(alpha5);
                if (gw1Var.Da.h()) {
                    int alpha6 = svb.h2.getAlpha();
                    if (z) {
                        svb.h2.setColor(-1);
                    }
                    svb.h2.setAlpha((int) (f24 * alpha6));
                    canvas2.drawPath(this.E3, svb.h2);
                    svb.h2.setAlpha(alpha6);
                }
                if (i6 != 0) {
                    canvas2.restore();
                }
                float f25 = ao4Var2.a / f11;
                if (f25 != 0.0f && f25 != 1.0f) {
                    float f26 = f25 + 1.0f;
                    float strokeWidth = paint3.getStrokeWidth();
                    float f27 = (1.0f - f25) * strokeWidth;
                    if (f27 != 0.0f) {
                        rectF2.set((int) ((f10 - (ul.M(16.0f) * f26)) + f27), (int) ((measuredHeight - (ul.M(16.0f) * f26)) + f27), (int) (((ul.M(16.0f) * f26) + f10) - f27), (int) (((ul.M(16.0f) * f26) + measuredHeight) - f27));
                        svb.q(0.0f, getY() + rectF2.top, getMeasuredWidth(), point.y);
                        int alpha7 = paint3.getAlpha();
                        paint3.setAlpha((int) (alpha7 * f9));
                        paint3.setStrokeWidth(f27);
                        canvas2.drawRoundRect(rectF2, ul.M(16.0f) * f26, ul.M(16.0f) * f26, paint3);
                        paint3.setStrokeWidth(strokeWidth);
                        paint3.setAlpha(alpha7);
                        if (gw1Var.Da.h()) {
                            int alpha8 = paint4.getAlpha();
                            if (z) {
                                paint4.setColor(-1);
                            }
                            paint4.setAlpha((int) (alpha8 * f9));
                            paint4.setStrokeWidth(f27);
                            canvas2.drawRoundRect(rectF2, ul.M(16.0f) * f26, ul.M(16.0f) * f26, paint4);
                            paint4.setStrokeWidth(strokeWidth);
                        }
                    }
                }
                int i10 = (int) (f9 * 255.0f);
                Drawable drawable = nvbVar != null ? nvbVar.getDrawable("drawableReplyIcon") : null;
                if (drawable == null) {
                    drawable = svb.Q0("drawableReplyIcon");
                }
                drawable.setAlpha(i10);
                drawable.setBounds((int) (f10 - ((drawable.getIntrinsicWidth() / 2) * f8)), (int) (measuredHeight - ((drawable.getIntrinsicHeight() / 2) * f8)), (int) (((drawable.getIntrinsicWidth() / 2) * f8) + f10), (int) (((drawable.getIntrinsicHeight() / 2) * f8) + measuredHeight));
                drawable.draw(canvas2);
                drawable.setAlpha(yt7.d4);
                paint4.setColor(color);
                paint7.setColor(color);
                if (gw1Var.ma != 0.0f || gw1Var.isInPreviewMode() || gw1Var.ob || (i2 = gw1Var.g4) == 3 || i2 == 1) {
                    ve2Var = gw1Var.oa;
                    if (ve2Var == null) {
                        ve2Var.P = 0.0f;
                        ve2Var.O = false;
                        return;
                    }
                    return;
                }
                canvas2.save();
                if (gw1Var.ta != 0.0f) {
                    float measuredHeight2 = gw1Var.A0.getMeasuredHeight() - gw1Var.ma;
                    gw1 gw1Var2 = gw1Var.sa;
                    f3 = (measuredHeight2 + (gw1Var2 == null ? 0.0f : gw1Var2.na)) * gw1Var.ta;
                } else {
                    f3 = 0.0f;
                }
                canvas2.translate(0.0f, (getMeasuredHeight() - gw1Var.ab) - f3);
                if (gw1Var.oa == null) {
                    i5 = ((e) gw1Var).currentAccount;
                    ve2 ve2Var2 = new ve2(i5, gw1Var.fragmentView, gw1Var.l6, gw1Var.Ta, gw1Var.Ua, gw1Var.c(), gw1Var.Da);
                    gw1Var.oa = ve2Var2;
                    ve2Var2.T = gw1Var.zd.e;
                    ArrayList arrayList = gw1Var.Zb;
                    if (arrayList == null || arrayList.isEmpty()) {
                        boolean z2 = gw1Var.x4;
                        ve2 ve2Var3 = gw1Var.oa;
                        if (z2) {
                            ve2Var3.h();
                        } else {
                            ve2Var3.f();
                        }
                    } else {
                        gw1Var.oa.g((TLRPC.Chat) gw1Var.Zb.get(0));
                    }
                    ve2 ve2Var4 = gw1Var.oa;
                    ve2Var4.G.I();
                    jm jmVar = ve2Var4.l0;
                    if (jmVar != null && (cs1Var = ve2Var4.b0) != null) {
                        jmVar.b(cs1Var);
                    }
                    yt7.f(ve2Var4.f0).b(ve2Var4, i);
                }
                ve2 ve2Var5 = gw1Var.oa;
                int measuredWidth3 = getMeasuredWidth() - (gw1Var.e8() ? ul.M(71.0f) : 0);
                ImageReceiver imageReceiver = ve2Var5.G;
                TextPaint textPaint = ve2Var5.f;
                TextPaint textPaint2 = ve2Var5.h;
                boolean z3 = ve2Var5.Y;
                if (measuredWidth3 != ve2Var5.c || (z3 && (tL_forumTopic = ve2Var5.I) != null && ve2Var5.J != tL_forumTopic.id)) {
                    ve2Var5.d = ul.M(56.0f) / f2;
                    ve2Var5.c = measuredWidth3;
                    TLRPC.Chat chat = ve2Var5.H;
                    if (chat != null) {
                        M0 = chat.title;
                    } else {
                        TLRPC.TL_forumTopic tL_forumTopic2 = ve2Var5.I;
                        if (tL_forumTopic2 != null) {
                            M0 = tL_forumTopic2.title;
                        } else {
                            if (z3) {
                                i3 = 0;
                                M0 = fg6.a0(null, null, 2131743903, qh7.s1(ve2Var5.f0).M0(Long.valueOf(-ve2Var5.j0)).title);
                            } else {
                                i3 = 0;
                                M0 = fg6.M0(2131743906, null);
                            }
                            int measureText = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                            ve2Var5.y = measureText;
                            int y = f10.y(60.0f, ve2Var5.c, measureText);
                            ve2Var5.y = y;
                            ve2Var5.s = d8b.c(M0, textPaint, y, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, y, 1, true);
                            if (!ve2Var5.W) {
                                M02 = fg6.M0(2131743904, null);
                                M03 = fg6.M0(2131746002, null);
                            } else if (z3) {
                                M02 = fg6.M0(2131743902, null);
                                M03 = fg6.M0(2131746001, null);
                            } else {
                                boolean z4 = ve2Var5.X;
                                if (z4 && (i4 = ve2Var5.a) != ve2Var5.g0 && i4 != 0) {
                                    M02 = fg6.M0(2131743908, null);
                                    M03 = fg6.M0(2131746005, null);
                                } else if (z4) {
                                    M02 = fg6.M0(2131743905, null);
                                    M03 = fg6.M0(2131746003, null);
                                } else {
                                    M02 = fg6.M0(2131743907, null);
                                    M03 = fg6.M0(2131746004, null);
                                }
                            }
                            int measureText2 = (int) textPaint2.measureText(M02);
                            ve2Var5.E = measureText2;
                            ve2Var5.E = f10.y(60.0f, ve2Var5.c, measureText2);
                            int i11 = ve2Var5.E;
                            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                            ve2Var5.w = new StaticLayout(M02, textPaint2, i11, alignment, 1.0f, 0.0f, false);
                            int measureText3 = (int) textPaint2.measureText(M03);
                            ve2Var5.F = measureText3;
                            ve2Var5.F = f10.y(60.0f, ve2Var5.c, measureText3);
                            ve2Var5.x = new StaticLayout(M03, textPaint2, ve2Var5.F, alignment, 1.0f, 0.0f, false);
                            imageReceiver.i0((ve2Var5.c / f2) - (ul.M(40.0f) / f2), (ul.M(12.0f) + ve2Var5.d) - (ul.M(40.0f) / f2), ul.M(40.0f), ul.M(40.0f));
                            imageReceiver.q0((int) (ul.M(40.0f) / f2));
                            ve2Var5.d0.d(ul.M(28.0f), ul.M(100.0f));
                            if (z3) {
                                ve2Var5.J = ve2Var5.I == null ? 0L : r3.id;
                            }
                        }
                    }
                    i3 = 0;
                    int measureText4 = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                    ve2Var5.y = measureText4;
                    int y2 = f10.y(60.0f, ve2Var5.c, measureText4);
                    ve2Var5.y = y2;
                    ve2Var5.s = d8b.c(M0, textPaint, y2, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, y2, 1, true);
                    if (!ve2Var5.W) {
                    }
                    int measureText22 = (int) textPaint2.measureText(M02);
                    ve2Var5.E = measureText22;
                    ve2Var5.E = f10.y(60.0f, ve2Var5.c, measureText22);
                    int i112 = ve2Var5.E;
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                    ve2Var5.w = new StaticLayout(M02, textPaint2, i112, alignment2, 1.0f, 0.0f, false);
                    int measureText32 = (int) textPaint2.measureText(M03);
                    ve2Var5.F = measureText32;
                    ve2Var5.F = f10.y(60.0f, ve2Var5.c, measureText32);
                    ve2Var5.x = new StaticLayout(M03, textPaint2, ve2Var5.F, alignment2, 1.0f, 0.0f, false);
                    imageReceiver.i0((ve2Var5.c / f2) - (ul.M(40.0f) / f2), (ul.M(12.0f) + ve2Var5.d) - (ul.M(40.0f) / f2), ul.M(40.0f), ul.M(40.0f));
                    imageReceiver.q0((int) (ul.M(40.0f) / f2));
                    ve2Var5.d0.d(ul.M(28.0f), ul.M(100.0f));
                    if (z3) {
                    }
                }
                float min = Math.min(1.0f, gw1Var.ma / ul.M(110.0f));
                canvas2.translate(gw1Var.e8() ? ul.W1(gw1Var.m7(), ul.M(32.0f), ul.M(71.0f)) : 0.0f, -(gw1Var.t7(z8c.c) + gw1Var.U.getInputBubbleHeight() + gw1Var.w.d() + ul.M(10.0f)));
                gw1Var.oa.a(canvas2, gw1Var.A0, min, 1.0f - gw1Var.ta);
                canvas2.restore();
                if (gw1Var.sa != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, r2.A0.getMeasuredWidth(), gw1Var.sa.A0.getMeasuredHeight(), (int) (gw1Var.ta * f), 31);
                    canvas2.translate(0.0f, (getMeasuredHeight() - gw1Var.ma) - f3);
                    gw1Var.sa.A0.draw(canvas2);
                    canvas2.restore();
                    return;
                }
                return;
            }
        }
        canvas2 = canvas;
        f = 255.0f;
        f2 = 2.0f;
        i = 2;
        if (gw1Var.ma != 0.0f) {
        }
        ve2Var = gw1Var.oa;
        if (ve2Var == null) {
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (this.H3.h == null) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            AccessibilityNodeInfo.CollectionInfo collectionInfo = accessibilityNodeInfo.getCollectionInfo();
            if (collectionInfo != null) {
                accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(collectionInfo.getRowCount(), 1, false));
            }
        }
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        l89 l89Var;
        a aVar;
        gw1 gw1Var = this.H3;
        vu1 vu1Var = gw1Var.w9;
        vu1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            ul.r(vu1Var.f0);
            vu1Var.z = false;
        }
        if (!this.W1 && ((l89Var = gw1Var.wa) == null || !l89Var.a())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) gw1Var).actionBar;
            if (aVar.C() || gw1Var.b8()) {
                return onInterceptTouchEvent;
            }
            J1(motionEvent);
            if (onInterceptTouchEvent || gw1Var.A9) {
                return true;
            }
        }
        return false;
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        cs1 cs1Var;
        pu1 pu1Var;
        View view;
        k97 messageObject;
        gw1 gw1Var = this.H3;
        if (gw1Var.Cb && gw1Var.Bb && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            gw1Var.ca = true;
            gw1Var.Sc();
        }
        if (gw1Var.Cb && gw1Var.Bb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && gw1Var.D0 != null) {
            gw1Var.Cb = false;
            gw1Var.C0.G = false;
            k97 k97Var = (k97) gw1Var.G6[0].get(gw1Var.Db);
            int indexOf = k97Var != null ? gw1Var.M6.indexOf(k97Var) : -1;
            if (indexOf >= 0) {
                int i5 = gw1Var.D0.K + indexOf;
                int M = ul.M(gw1Var.Gb ? 47.0f : 102.0f);
                int measuredHeight = ((getMeasuredHeight() - getPaddingBottom()) - ((int) gw1Var.R9)) - M;
                int V6 = gw1Var.V6(k97Var, false);
                fs1 fs1Var = gw1Var.C0;
                if (V6 <= measuredHeight) {
                    fs1Var.h1(i5, 0, true);
                } else {
                    fs1Var.h1(i5, Math.max(ul.M(50.0f) + gw1Var.g7(k97Var), M), false);
                }
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (gw1Var.Db != 0 && (cs1Var = gw1Var.A0) != null && (pu1Var = gw1Var.D0) != null && !pu1Var.O && !cs1Var.W1) {
            int childCount = cs1Var.getChildCount();
            int i6 = 0;
            while (true) {
                if (i6 >= childCount) {
                    view = null;
                    break;
                }
                view = gw1Var.A0.getChildAt(i6);
                if ((view instanceof qd2) && (messageObject = ((qd2) view).getMessageObject()) != null && messageObject.f1() == gw1Var.Db && k97.B0(messageObject.k) == gw1Var.l6) {
                    break;
                } else {
                    i6++;
                }
            }
            int i7 = gw1Var.Eb;
            if (view == null) {
                if (i7 != Integer.MIN_VALUE) {
                    gw1Var.Ya();
                }
            } else if (i7 != Integer.MIN_VALUE) {
                int top = view.getTop() - i7;
                if (top != 0) {
                    gw1Var.A0.scrollBy(0, top);
                }
            } else if (gw1Var.A0.getPaddingTop() > 0 && !gw1Var.Cb) {
                gw1Var.Eb = view.getTop();
            }
        }
        int i8 = this.h3;
        int i9 = i3 - i;
        if (i8 != i9) {
            if (i8 != 0) {
                gw1Var.G7(false);
            }
            this.h3 = i9;
        }
        int measuredHeight2 = getMeasuredHeight();
        if (this.G3 != measuredHeight2) {
            this.F3 = true;
            es1 es1Var = gw1Var.B0;
            if (es1Var != null) {
                es1Var.g();
            }
            gw1Var.q9.f();
            this.F3 = false;
            this.G3 = measuredHeight2;
        }
        gw1Var.j6 = false;
        vu1 vu1Var = gw1Var.w9;
        if (vu1Var != null && vu1Var.w()) {
            gw1Var.w9.v();
        }
        gw1Var.O7();
        gw1Var.g8();
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        ve2 ve2Var;
        gw1 gw1Var = this.H3;
        in0 in0Var = gw1Var.zd;
        vu1 vu1Var = gw1Var.w9;
        vu1Var.getClass();
        final byte b = 3;
        final byte b2 = 0;
        final byte b3 = 1;
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            ul.r(vu1Var.f0);
            vu1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            gw1Var.Ra = true;
        }
        if (gw1Var.ma != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, gw1Var.ma / ul.M(110.0f));
            final byte b4 = 2;
            if (motionEvent.getAction() != 1 || min != 1.0f || (ve2Var = gw1Var.oa) == null || ve2Var.S) {
                ve2 ve2Var2 = gw1Var.oa;
                if (ve2Var2 != null && ve2Var2.S) {
                    long currentTimeMillis = System.currentTimeMillis();
                    ve2 ve2Var3 = gw1Var.oa;
                    if (currentTimeMillis - ve2Var3.V < 500 && ve2Var3.N) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        gw1Var.pa = animatorSet;
                        if (gw1Var.oa != null) {
                            in0Var.a(false, true);
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(gw1Var.ma, ul.M(111.0f));
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: as1
                            public final /* synthetic */ cs1 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b3;
                                cs1 cs1Var = this.b;
                                switch (b5) {
                                    case 0:
                                        gw1 gw1Var2 = cs1Var.H3;
                                        gw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var2.A0.invalidate();
                                        break;
                                    case 1:
                                        gw1 gw1Var3 = cs1Var.H3;
                                        gw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var3.A0.invalidate();
                                        break;
                                    case 2:
                                        gw1 gw1Var4 = cs1Var.H3;
                                        gw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var4.A0.invalidate();
                                        break;
                                    default:
                                        gw1 gw1Var5 = cs1Var.H3;
                                        gw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var5.A0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat.setDuration(400L);
                        ofFloat.setInterpolator(n63.f);
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(ul.M(111.0f), 0.0f);
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: as1
                            public final /* synthetic */ cs1 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b4;
                                cs1 cs1Var = this.b;
                                switch (b5) {
                                    case 0:
                                        gw1 gw1Var2 = cs1Var.H3;
                                        gw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var2.A0.invalidate();
                                        break;
                                    case 1:
                                        gw1 gw1Var3 = cs1Var.H3;
                                        gw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var3.A0.invalidate();
                                        break;
                                    case 2:
                                        gw1 gw1Var4 = cs1Var.H3;
                                        gw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var4.A0.invalidate();
                                        break;
                                    default:
                                        gw1 gw1Var5 = cs1Var.H3;
                                        gw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        gw1Var5.A0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat2.setStartDelay(600L);
                        ofFloat2.setDuration(250L);
                        ofFloat2.setInterpolator(uc2.V);
                        animatorSet.playSequentially(ofFloat, ofFloat2);
                        animatorSet.start();
                    }
                }
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(gw1Var.ma, 0.0f);
                gw1Var.pa = ofFloat3;
                if (gw1Var.oa != null) {
                    in0Var.a(false, true);
                }
                ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: as1
                    public final /* synthetic */ cs1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b;
                        cs1 cs1Var = this.b;
                        switch (b5) {
                            case 0:
                                gw1 gw1Var2 = cs1Var.H3;
                                gw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                gw1Var2.A0.invalidate();
                                break;
                            case 1:
                                gw1 gw1Var3 = cs1Var.H3;
                                gw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                gw1Var3.A0.invalidate();
                                break;
                            case 2:
                                gw1 gw1Var4 = cs1Var.H3;
                                gw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                gw1Var4.A0.invalidate();
                                break;
                            default:
                                gw1 gw1Var5 = cs1Var.H3;
                                gw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                gw1Var5.A0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat3.setDuration(250L);
                ofFloat3.setInterpolator(uc2.V);
                ofFloat3.start();
            } else if (ve2Var.L != 1.0f) {
                float f = gw1Var.ma;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, ul.M(8.0f) + f);
                gw1Var.pa = ofFloat4;
                ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: as1
                    public final /* synthetic */ cs1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        cs1 cs1Var = this.b;
                        switch (b5) {
                            case 0:
                                gw1 gw1Var2 = cs1Var.H3;
                                gw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                gw1Var2.A0.invalidate();
                                break;
                            case 1:
                                gw1 gw1Var3 = cs1Var.H3;
                                gw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                gw1Var3.A0.invalidate();
                                break;
                            case 2:
                                gw1 gw1Var4 = cs1Var.H3;
                                gw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                gw1Var4.A0.invalidate();
                                break;
                            default:
                                gw1 gw1Var5 = cs1Var.H3;
                                gw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                gw1Var5.A0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat4.setDuration(200L);
                n63 n63Var = n63.f;
                ofFloat4.setInterpolator(n63Var);
                ofFloat4.start();
                final ve2 ve2Var4 = gw1Var.oa;
                hp1 hp1Var = new hp1(this, (byte) 6);
                AnimatorSet animatorSet2 = ve2Var4.K;
                if (animatorSet2 != null) {
                    animatorSet2.removeAllListeners();
                    ve2Var4.K.cancel();
                }
                ve2Var4.Z = hp1Var;
                ve2Var4.K = new AnimatorSet();
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(ve2Var4.L, 1.0f);
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: te2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        ve2 ve2Var5 = ve2Var4;
                        ve2Var5.getClass();
                        switch (b5) {
                            case 0:
                                ve2Var5.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ve2Var5.U.invalidate();
                                cs1 cs1Var = ve2Var5.b0;
                                if (cs1Var != null) {
                                    cs1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                ve2Var5.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cs1 cs1Var2 = ve2Var5.b0;
                                if (cs1Var2 != null) {
                                    cs1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(ve2Var4.M, 0.0f);
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: te2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b3;
                        ve2 ve2Var5 = ve2Var4;
                        ve2Var5.getClass();
                        switch (b5) {
                            case 0:
                                ve2Var5.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ve2Var5.U.invalidate();
                                cs1 cs1Var = ve2Var5.b0;
                                if (cs1Var != null) {
                                    cs1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                ve2Var5.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cs1 cs1Var2 = ve2Var5.b0;
                                if (cs1Var2 != null) {
                                    cs1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ve2Var4.K.addListener(new f91((Object) ve2Var4, (byte) 24));
                ve2Var4.K.playTogether(ofFloat5, ofFloat6);
                ve2Var4.K.setDuration(120L);
                ve2Var4.K.setInterpolator(n63Var);
                ve2Var4.K.start();
            } else {
                gw1Var.G4();
            }
        }
        if (!this.W1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) gw1Var).actionBar;
            if (aVar.C() || gw1Var.b8()) {
                return onTouchEvent;
            }
            J1(motionEvent);
            if (gw1Var.E9 || gw1Var.A9 || onTouchEvent) {
                return true;
            }
        }
        return false;
    }

    @Override // ce9
    public final void r1(View view, float f, float f2, boolean z) {
        f97 currentMessagesGroup;
        super.r1(view, f, f2, z);
        if (view instanceof qd2) {
            qd2 qd2Var = (qd2) view;
            k97 messageObject = qd2Var.getMessageObject();
            if (messageObject.J3() || messageObject.V2() || (currentMessagesGroup = qd2Var.getCurrentMessagesGroup()) == null) {
                return;
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (childAt != view && (childAt instanceof qd2)) {
                    qd2 qd2Var2 = (qd2) childAt;
                    if (qd2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                        qd2Var2.setPressed(z);
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.H3.i9 != null) {
            return false;
        }
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        nt9 d4;
        k9d k9dVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.H3.x9;
        if (view != null) {
            if ((view instanceof qd2) && (d4 = ((qd2) view).d4()) != null && (k9dVar = d4.g0) != null && d4.h0 && k9dVar.w && !k9dVar.E) {
                if (!k9dVar.x) {
                    return;
                }
                if (!k9dVar.y && (k9dVar.L & 3) != 1) {
                    return;
                }
            }
            J1(null);
        }
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.F3) {
            return;
        }
        pw1 pw1Var = this.H3.Oc;
        if (pw1Var.b != 0) {
            int childCount = pw1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                pw1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView
    public final void setItemAnimator(ne9 ne9Var) {
        if (this.W1) {
            return;
        }
        super.setItemAnimator(ne9Var);
    }

    @Override // ce9, android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            gw1 gw1Var = this.H3;
            gw1Var.N7();
            gw1Var.P7();
        }
    }
}
