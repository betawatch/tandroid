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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pt1 extends iw1 {
    public final z8b A3;
    public final mt4 B3;
    public final z8b C3;
    public final mt4 D3;
    public final z8b E3;
    public boolean F3;
    private Path G3;
    public boolean H3;
    public int I3;
    public final /* synthetic */ rx1 J3;
    public final gra j3;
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
    public final mt4 z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pt1(rx1 rx1Var, Context context, px1 px1Var) {
        super(rx1Var, context, px1Var);
        this.J3 = rx1Var;
        this.j3 = new gra(rx1Var.Na);
        this.l3 = new ArrayList();
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new ArrayList();
        this.p3 = new ArrayList(10);
        this.x3 = 2000.0f;
        final byte b = 1;
        Paint paint = new Paint(1);
        this.y3 = paint;
        mt4 mt4Var = new mt4(0.0f);
        this.z3 = mt4Var;
        z8b z8bVar = new z8b(mt4Var);
        z8bVar.h = 0.0f;
        z8bVar.g = 2000.0f;
        z8bVar.m = xr1.k(0.0f, 1500.0f, 1.0f);
        final byte b2 = 0;
        z8bVar.b(new gz3(this) { // from class: nt1
            public final /* synthetic */ pt1 b;

            {
                this.b = this;
            }

            @Override // gz3
            public final void a(z8b z8bVar2, float f, float f2) {
                byte b3 = b2;
                pt1 pt1Var = this.b;
                switch (b3) {
                    case 0:
                        pt1Var.invalidate();
                        break;
                    case 1:
                        pt1Var.invalidate();
                        break;
                    default:
                        pt1Var.invalidate();
                        break;
                }
            }
        });
        this.A3 = z8bVar;
        mt4 mt4Var2 = new mt4(0.0f);
        this.B3 = mt4Var2;
        z8b z8bVar2 = new z8b(mt4Var2);
        z8bVar2.h = 0.0f;
        z8bVar2.m = xr1.k(0.0f, 400.0f, 0.5f);
        z8bVar2.b(new gz3(this) { // from class: nt1
            public final /* synthetic */ pt1 b;

            {
                this.b = this;
            }

            @Override // gz3
            public final void a(z8b z8bVar22, float f, float f2) {
                byte b3 = b;
                pt1 pt1Var = this.b;
                switch (b3) {
                    case 0:
                        pt1Var.invalidate();
                        break;
                    case 1:
                        pt1Var.invalidate();
                        break;
                    default:
                        pt1Var.invalidate();
                        break;
                }
            }
        });
        this.C3 = z8bVar2;
        mt4 mt4Var3 = new mt4(0.0f);
        this.D3 = mt4Var3;
        z8b z8bVar3 = new z8b(mt4Var3);
        z8bVar3.h = 0.0f;
        z8bVar3.m = xr1.k(0.0f, 200.0f, 1.0f);
        final byte b3 = 2;
        z8bVar3.b(new gz3(this) { // from class: nt1
            public final /* synthetic */ pt1 b;

            {
                this.b = this;
            }

            @Override // gz3
            public final void a(z8b z8bVar22, float f, float f2) {
                byte b32 = b3;
                pt1 pt1Var = this.b;
                switch (b32) {
                    case 0:
                        pt1Var.invalidate();
                        break;
                    case 1:
                        pt1Var.invalidate();
                        break;
                    default:
                        pt1Var.invalidate();
                        break;
                }
            }
        });
        this.E3 = z8bVar3;
        this.G3 = new Path();
        this.I3 = 0;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(an.M(2.0f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x03f6, code lost:
    
        if (r2.d.size() != 1) goto L167;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I1(Canvas canvas, RectF rectF) {
        int i;
        rx1 rx1Var;
        float f;
        int i2;
        int i3;
        int i4;
        qh7 qh7Var;
        int i5;
        boolean z;
        int i6;
        qh7 currentMessagesGroup;
        boolean z2;
        qh7 qh7Var2;
        float f2;
        int i7;
        qh7 qh7Var3;
        pt1 pt1Var = this;
        Canvas canvas2 = canvas;
        int childCount = pt1Var.getChildCount();
        qh7 qh7Var4 = null;
        int i8 = 0;
        while (true) {
            i = 8;
            rx1Var = pt1Var.J3;
            if (i8 >= childCount) {
                f = 2.0f;
                i2 = 2;
                break;
            }
            f = 2.0f;
            View childAt = pt1Var.getChildAt(i8);
            i2 = 2;
            if (childAt.getVisibility() != 4 && childAt.getVisibility() != 8 && !rx1Var.ib(childAt, rectF)) {
                if (childAt instanceof eg2) {
                    canvas2.save();
                    canvas2.translate(childAt.getX(), childAt.getY());
                    ((eg2) childAt).a(canvas2);
                    canvas2.restore();
                } else if (rx1Var.H0.n && (childAt instanceof ys0)) {
                    float measuredHeight = ((((pt1Var.getMeasuredHeight() - rx1Var.Y9) - rx1Var.kb) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + rx1Var.Y9;
                    if (!((ys0) childAt).M && !rx1Var.E0.Z1) {
                        if (childAt.getTop() > measuredHeight) {
                            childAt.setTranslationY(measuredHeight - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else if (childAt instanceof ufe) {
                    float measuredHeight2 = ((((pt1Var.getMeasuredHeight() - rx1Var.Y9) - rx1Var.kb) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + rx1Var.Y9;
                    if (!((ufe) childAt).T && !rx1Var.E0.Z1) {
                        if (childAt.getTop() > measuredHeight2) {
                            childAt.setTranslationY(measuredHeight2 - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else if (childAt instanceof wf2) {
                    wf2 wf2Var = (wf2) childAt;
                    qh7 currentMessagesGroup2 = wf2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 == null || currentMessagesGroup2 != qh7Var4) {
                        nh7 currentPosition = wf2Var.getCurrentPosition();
                        og7 backgroundDrawable = wf2Var.getBackgroundDrawable();
                        z2 = true;
                        if ((backgroundDrawable.f || wf2Var.L2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                            boolean z3 = wf2Var.D6;
                            krd krdVar = pt1Var.r2;
                            gra graVar = pt1Var.j3;
                            if (z3 || wf2Var.E6) {
                                qh7Var2 = currentMessagesGroup2;
                                if (currentPosition == null) {
                                    Paint c = krdVar != null ? krdVar.c("paintChatMessageBackgroundSelected") : null;
                                    if (c == null) {
                                        c = ord.W0("paintChatMessageBackgroundSelected");
                                    }
                                    px1 px1Var = rx1Var.Na;
                                    boolean z4 = ((px1Var != null && px1Var.j) || c == null || pxa.B0) ? false : true;
                                    if (z4) {
                                        f2 = 0.0f;
                                        graVar.c(pt1Var.getMeasuredWidth(), rx1Var.q1.getBackgroundSizeY(), 0.0f, rx1Var.u7(wf2Var.getTranslationY()));
                                    } else {
                                        c = ord.Y1;
                                        c.setColor(pxa.B0 ? ord.q1(0.83f, ord.u0(ord.sd, px1Var)) : ord.u0(ord.sd, krdVar));
                                        f2 = 0.0f;
                                    }
                                    Paint paint = c;
                                    canvas2.save();
                                    canvas2.translate(f2, wf2Var.getTranslationY());
                                    if (z4) {
                                        RectF rectF2 = an.P;
                                        rectF2.set(f2, wf2Var.getTop(), pt1Var.getMeasuredWidth(), wf2Var.getBottom());
                                        canvas2.drawRect(rectF2, graVar.b(wf2Var.getAlpha() * wf2Var.getHighlightAlpha(), 3));
                                    } else {
                                        int alpha = paint.getAlpha();
                                        paint.setAlpha((int) (wf2Var.getAlpha() * wf2Var.getHighlightAlpha() * alpha));
                                        canvas2.drawRect(0.0f, wf2Var.getTop() - wf2Var.getCompactMessageSpacing(), pt1Var.getMeasuredWidth(), wf2Var.getBottom(), paint);
                                        paint.setAlpha(alpha);
                                    }
                                    canvas2.restore();
                                }
                            } else {
                                int y = (int) wf2Var.getY();
                                canvas2.save();
                                if (currentPosition == null) {
                                    y -= wf2Var.getCompactMessageSpacing();
                                    i7 = wf2Var.getCompactMessageSpacing() + wf2Var.getMeasuredHeight();
                                    qh7Var2 = currentMessagesGroup2;
                                } else {
                                    int measuredHeight3 = wf2Var.getMeasuredHeight() + y;
                                    long j = 0;
                                    float f3 = 0.0f;
                                    float f4 = 0.0f;
                                    int i9 = 0;
                                    while (i9 < childCount) {
                                        View childAt2 = pt1Var.getChildAt(i9);
                                        int i10 = i9;
                                        if (childAt2 instanceof wf2) {
                                            wf2 wf2Var2 = (wf2) childAt2;
                                            if (wf2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                                og7 backgroundDrawable2 = wf2Var2.getBackgroundDrawable();
                                                qh7Var3 = currentMessagesGroup2;
                                                int min = Math.min(y, (int) wf2Var2.getY());
                                                int max = Math.max(measuredHeight3, wf2Var2.getMeasuredHeight() + ((int) wf2Var2.getY()));
                                                y = min;
                                                long j2 = backgroundDrawable2.l;
                                                if (j2 > j) {
                                                    float x = wf2Var2.getX() + backgroundDrawable2.h;
                                                    f4 = wf2Var2.getY() + backgroundDrawable2.i;
                                                    f3 = x;
                                                    j = j2;
                                                }
                                                measuredHeight3 = max;
                                                i9 = i10 + 1;
                                                currentMessagesGroup2 = qh7Var3;
                                            }
                                        }
                                        qh7Var3 = currentMessagesGroup2;
                                        i9 = i10 + 1;
                                        currentMessagesGroup2 = qh7Var3;
                                    }
                                    qh7Var2 = currentMessagesGroup2;
                                    backgroundDrawable.j = f3;
                                    backgroundDrawable.k = f4 - y;
                                    i7 = measuredHeight3 - y;
                                }
                                int i11 = y + i7;
                                canvas2.clipRect(0, y, pt1Var.getMeasuredWidth(), i11);
                                Paint c2 = krdVar != null ? krdVar.c("paintChatMessageBackgroundSelected") : null;
                                if (c2 == null) {
                                    c2 = ord.W0("paintChatMessageBackgroundSelected");
                                }
                                px1 px1Var2 = rx1Var.Na;
                                if (px1Var2 == null || px1Var2.j || c2 == null || pxa.B0) {
                                    backgroundDrawable.b = null;
                                    backgroundDrawable.a.setColor(pxa.B0 ? ord.q1(0.83f, ord.u0(ord.sd, px1Var2)) : ord.u0(ord.sd, krdVar));
                                } else {
                                    graVar.c(pt1Var.getMeasuredWidth(), rx1Var.q1.getBackgroundSizeY(), 0.0f, rx1Var.u7(0.0f));
                                    backgroundDrawable.b = graVar.b(1.0f, 3);
                                }
                                backgroundDrawable.setBounds(0, y, pt1Var.getMeasuredWidth(), i11);
                                backgroundDrawable.draw(canvas2);
                                canvas2.restore();
                            }
                        } else {
                            qh7Var2 = currentMessagesGroup2;
                        }
                        qh7Var4 = qh7Var2;
                    } else {
                        qh7Var2 = currentMessagesGroup2;
                        z2 = true;
                    }
                    if (rx1Var.i9 != wf2Var && qh7Var2 == null && wf2Var.M0()) {
                        canvas2.save();
                        canvas2.translate(wf2Var.getX(), wf2Var.getY() + wf2Var.getPaddingTop());
                        if (wf2Var.getScaleX() != 1.0f) {
                            canvas2.scale(wf2Var.getScaleX(), wf2Var.getScaleY(), wf2Var.getPivotX(), wf2Var.getHeight() >> 1);
                        }
                        wf2Var.N0(canvas2, z2, false);
                        canvas2.restore();
                    }
                } else if (childAt instanceof zn1) {
                    zn1 zn1Var = (zn1) childAt;
                    if (zn1Var.T()) {
                        canvas2.save();
                        canvas2.translate(zn1Var.getX(), zn1Var.getY() + zn1Var.getPaddingTop());
                        canvas2.scale(zn1Var.getScaleX(), zn1Var.getScaleY(), zn1Var.getMeasuredWidth() / 2.0f, zn1Var.getMeasuredHeight() / 2.0f);
                        canvas2.translate(rx1Var.x7() / 2.0f, 0.0f);
                        zn1Var.B(canvas2, true);
                        zn1Var.H(canvas2, true);
                        canvas2.restore();
                    }
                }
            }
            i8++;
        }
        View view = rx1Var.i9;
        qh7 currentMessagesGroup3 = view instanceof wf2 ? ((wf2) view).getCurrentMessagesGroup() : null;
        int i12 = 0;
        while (i12 < 3) {
            ArrayList arrayList = pt1Var.p3;
            arrayList.clear();
            if (i12 != i2 || rx1Var.E0.Z1) {
                int i13 = 0;
                while (i13 < childCount) {
                    View childAt3 = rx1Var.E0.getChildAt(i13);
                    if (childAt3 instanceof wf2) {
                        wf2 wf2Var3 = (wf2) childAt3;
                        if (childAt3.getY() <= rx1Var.E0.getHeight() && childAt3.getY() + childAt3.getHeight() >= 0.0f && wf2Var3.getVisibility() != i && (currentMessagesGroup = wf2Var3.getCurrentMessagesGroup()) != null) {
                            ph7 ph7Var = currentMessagesGroup.m;
                            int i14 = i12 == 0 ? 1 : 1;
                            if ((i12 != i14 || ph7Var.i) && ((i12 != 0 || !wf2Var3.getMessageObject().Z) && (i12 != 1 || wf2Var3.getMessageObject().Z))) {
                                boolean z5 = wf2Var3.Ya;
                                if (i12 != 2 ? !z5 : z5) {
                                    if (!arrayList.contains(currentMessagesGroup)) {
                                        ph7Var.a = 0;
                                        ph7Var.b = 0;
                                        ph7Var.c = 0;
                                        ph7Var.d = 0;
                                        ph7Var.l = false;
                                        ph7Var.k = false;
                                        ph7Var.m = wf2Var3;
                                        arrayList.add(currentMessagesGroup);
                                    }
                                    ph7Var.k = wf2Var3.W2();
                                    ph7Var.l = wf2Var3.V2();
                                    int backgroundDrawableLeft = wf2Var3.getBackgroundDrawableLeft() + wf2Var3.getLeft();
                                    int backgroundDrawableRight = wf2Var3.getBackgroundDrawableRight() + wf2Var3.getLeft();
                                    int backgroundDrawableTop = wf2Var3.getBackgroundDrawableTop() + wf2Var3.getPaddingTop() + wf2Var3.getTop();
                                    int backgroundDrawableBottom = wf2Var3.getBackgroundDrawableBottom() + wf2Var3.getPaddingTop() + wf2Var3.getTop();
                                    i6 = i;
                                    if ((wf2Var3.getCurrentPosition().l & 4) == 0) {
                                        backgroundDrawableTop -= an.M(10.0f);
                                    }
                                    int i15 = backgroundDrawableTop;
                                    if ((wf2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = an.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    int i16 = backgroundDrawableBottom;
                                    if (wf2Var3.Ya) {
                                        ph7Var.m = wf2Var3;
                                    }
                                    int i17 = ph7Var.b;
                                    if (i17 == 0 || i15 < i17) {
                                        ph7Var.b = i15;
                                    }
                                    int i18 = ph7Var.d;
                                    if (i18 == 0 || i16 > i18) {
                                        ph7Var.d = i16;
                                    }
                                    int i19 = ph7Var.a;
                                    if (i19 == 0 || backgroundDrawableLeft < i19) {
                                        ph7Var.a = backgroundDrawableLeft;
                                    }
                                    int i20 = ph7Var.c;
                                    if (i20 == 0 || backgroundDrawableRight > i20) {
                                        ph7Var.c = backgroundDrawableRight;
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
                    qh7 qh7Var5 = (qh7) arrayList.get(i21);
                    ph7 ph7Var2 = qh7Var5.m;
                    ArrayList arrayList2 = qh7Var5.d;
                    float Y1 = ph7Var2.m.Y1(true);
                    float f5 = ph7Var2.a + Y1 + ph7Var2.e;
                    float f6 = ph7Var2.b + ph7Var2.f;
                    float f7 = ph7Var2.g + ph7Var2.c + Y1;
                    float f8 = ph7Var2.d + ph7Var2.h;
                    if (!ph7Var2.j) {
                        f6 += ph7Var2.m.getTranslationY();
                        f8 += ph7Var2.m.getTranslationY();
                    }
                    float f9 = f6;
                    if (f8 > an.M(20.0f) + rx1Var.E0.getMeasuredHeight()) {
                        f8 = an.M(20.0f) + rx1Var.E0.getMeasuredHeight();
                    }
                    boolean z6 = (ph7Var2.m.getScaleX() == 1.0f && ph7Var2.m.getScaleY() == 1.0f) ? false : true;
                    if (z6) {
                        canvas2.save();
                        i4 = i21;
                        qh7Var = qh7Var5;
                        float f10 = f;
                        i5 = i12;
                        canvas2.scale(ph7Var2.m.getScaleX(), ph7Var2.m.getScaleY(), xr1.x(f7, f5, f10, f5), xr1.x(f8, f9, f10, f9));
                    } else {
                        i4 = i21;
                        qh7Var = qh7Var5;
                        i5 = i12;
                    }
                    int size = arrayList2.size();
                    int i22 = 0;
                    while (true) {
                        if (i22 >= size) {
                            z = true;
                            break;
                        }
                        vh7 vh7Var = (vh7) arrayList2.get(i22);
                        int i23 = i22;
                        if (rx1Var.t6[vh7.E0(vh7Var.k) == rx1Var.q6 ? (char) 0 : (char) 1].indexOfKey(vh7Var.i1()) < 0) {
                            z = false;
                            break;
                        }
                        i22 = i23 + 1;
                    }
                    float f11 = f8;
                    rx1 rx1Var2 = rx1Var;
                    qh7 qh7Var6 = qh7Var;
                    ph7Var2.m.L0(canvas, (int) f5, (int) f9, (int) f7, (int) f8, ph7Var2.k, ph7Var2.l, z, 0);
                    if (qh7Var6 != currentMessagesGroup3) {
                        ph7Var2.m = null;
                    }
                    ph7Var2.o = qh7Var6.c;
                    if (z6) {
                        canvas.restore();
                        for (int i24 = 0; i24 < childCount; i24++) {
                            View childAt4 = rx1Var2.E0.getChildAt(i24);
                            if (childAt4 instanceof wf2) {
                                wf2 wf2Var4 = (wf2) childAt4;
                                if (wf2Var4.getCurrentMessagesGroup() == qh7Var6) {
                                    int left = wf2Var4.getLeft();
                                    int top = wf2Var4.getTop();
                                    childAt4.setPivotX(((f7 - f5) / 2.0f) + (f5 - left));
                                    childAt4.setPivotY(((f11 - f9) / 2.0f) + (f9 - top));
                                }
                            }
                        }
                    }
                    canvas2 = canvas;
                    i21 = i4 + 1;
                    rx1Var = rx1Var2;
                    i12 = i5;
                    f = 2.0f;
                }
            } else {
                i3 = i;
            }
            i12++;
            pt1Var = this;
            canvas2 = canvas;
            rx1Var = rx1Var;
            f = f;
            i2 = 2;
            i = i3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016f  */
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
        rx1 rx1Var = this.J3;
        boolean z = 1;
        boolean z2 = false;
        if (size > 0) {
            for (int i = 0; i < size; i++) {
                wf2 wf2Var = (wf2) arrayList2.get(i);
                if (!rx1Var.ib(wf2Var, rectF)) {
                    canvas.save();
                    canvas.translate(wf2Var.Y1(false) + wf2Var.getLeft(), wf2Var.getY() + wf2Var.getPaddingTop());
                    wf2Var.C1(wf2Var.a() ? wf2Var.getAlpha() : 1.0f, canvas, true);
                    canvas.restore();
                }
            }
            arrayList2.clear();
        }
        ArrayList arrayList3 = this.m3;
        int size2 = arrayList3.size();
        if (size2 > 0) {
            for (int i2 = 0; i2 < size2; i2++) {
                wf2 wf2Var2 = (wf2) arrayList3.get(i2);
                if (!rx1Var.ib(wf2Var2, rectF)) {
                    float Y1 = wf2Var2.Y1(false) + wf2Var2.getLeft();
                    float y = wf2Var2.getY() + wf2Var2.getPaddingTop();
                    float alpha = wf2Var2.a() ? wf2Var2.getAlpha() : 1.0f;
                    canvas.save();
                    canvas.translate(Y1, y);
                    wf2Var2.setInvalidatesParent(true);
                    wf2Var2.j1(canvas, alpha);
                    wf2Var2.setInvalidatesParent(false);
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
                wf2 wf2Var3 = (wf2) arrayList4.get(i3);
                if (rx1Var.ib(wf2Var3, rectF)) {
                    arrayList = arrayList4;
                } else {
                    boolean z3 = (wf2Var3.getCurrentPosition() == null || (wf2Var3.getCurrentPosition().l & z) != 0) ? z2 : z;
                    float alpha2 = wf2Var3.a() ? wf2Var3.getAlpha() : 1.0f;
                    float Y12 = wf2Var3.Y1(z2) + wf2Var3.getLeft();
                    float y2 = wf2Var3.getY() + wf2Var3.getPaddingTop();
                    canvas.save();
                    qh7 currentMessagesGroup = wf2Var3.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        ph7 ph7Var = currentMessagesGroup.m;
                        if (ph7Var.j) {
                            float Y13 = wf2Var3.Y1(z);
                            float f4 = ph7Var.a + Y13 + ph7Var.e;
                            arrayList = arrayList4;
                            float f5 = ph7Var.b + ph7Var.f;
                            float f6 = ph7Var.c + Y13 + ph7Var.g;
                            float f7 = ph7Var.d + ph7Var.h;
                            if (rx1.c8(wf2Var3)) {
                                f3 = an.M(8.0f) + getMeasuredWidth();
                                f4 = 0.0f;
                            } else {
                                f3 = f6;
                            }
                            if (!ph7Var.j) {
                                f5 += wf2Var3.getTranslationY();
                                f7 += wf2Var3.getTranslationY();
                            }
                            canvas.clipRect(f4 + an.M(8.0f), f5 + an.M(8.0f), f3 - an.M(8.0f), f7 - an.M(8.0f));
                            if (wf2Var3.getTransitionParams().w0) {
                                canvas.translate(Y12, y2);
                                wf2Var3.setInvalidatesParent(true);
                                wf2Var3.R0(alpha2, canvas, z3);
                                wf2Var3.setInvalidatesParent(false);
                            }
                            canvas.restore();
                        }
                    }
                    arrayList = arrayList4;
                    if (wf2Var3.getTransitionParams().w0) {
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
                wf2 wf2Var4 = (wf2) arrayList5.get(i4);
                if (!rx1Var.ib(wf2Var4, rectF)) {
                    boolean z4 = wf2Var4.getCurrentPosition() != null && (wf2Var4.getCurrentPosition().l & 1) == 0;
                    float alpha3 = wf2Var4.a() ? wf2Var4.getAlpha() : 1.0f;
                    float Y14 = wf2Var4.Y1(false) + wf2Var4.getLeft();
                    float y3 = wf2Var4.getY() + wf2Var4.getPaddingTop();
                    canvas.save();
                    qh7 currentMessagesGroup2 = wf2Var4.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 != null) {
                        ph7 ph7Var2 = currentMessagesGroup2.m;
                        if (ph7Var2.j) {
                            float Y15 = wf2Var4.Y1(true);
                            float f8 = ph7Var2.a + Y15 + ph7Var2.e;
                            float f9 = ph7Var2.b + ph7Var2.f;
                            float f10 = ph7Var2.c + Y15 + ph7Var2.g;
                            float f11 = ph7Var2.d + ph7Var2.h;
                            if (rx1.c8(wf2Var4)) {
                                f2 = an.M(f) + getMeasuredWidth();
                                f8 = 0.0f;
                            } else {
                                f2 = f10;
                            }
                            if (!ph7Var2.j) {
                                f9 += wf2Var4.getTranslationY();
                                f11 += wf2Var4.getTranslationY();
                            }
                            canvas.clipRect(f8 + an.M(f), f9 + an.M(f), f2 - an.M(f), f11 - an.M(f));
                        }
                    }
                    if (!z4 && wf2Var4.getTransitionParams().w0) {
                        canvas.translate(Y14, y3);
                        wf2Var4.setInvalidatesParent(true);
                        wf2Var4.s1(canvas, alpha3, null);
                        wf2Var4.W0(canvas, alpha3);
                        wf2Var4.setInvalidatesParent(false);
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
        rx1 rx1Var = this.J3;
        if (!z || (velocityTracker = rx1Var.K9) == null) {
            f = 0.0f;
        } else {
            velocityTracker.computeCurrentVelocity(1000);
            f = rx1Var.K9.getXVelocity();
        }
        VelocityTracker velocityTracker2 = rx1Var.K9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            rx1Var.K9 = null;
        }
        rx1Var.H9 = false;
        rx1Var.G0.R = true;
        n4e n4eVar = rx1Var.r0;
        if (n4eVar != null) {
            n4eVar.settle(f);
        }
    }

    public final void L1(MotionEvent motionEvent) {
        TLRPC.Chat chat;
        qh7 d7;
        vh7 vh7Var;
        boolean z;
        ArrayList arrayList;
        TLRPC.Chat chat2;
        boolean z2;
        rx1 rx1Var = this.J3;
        if (motionEvent != null) {
            rx1Var.W4 = true;
        }
        if (rx1Var.v8() && rx1Var.E9 == null) {
            if (motionEvent == null) {
                if (rx1Var.H9) {
                    K1(false);
                }
                rx1Var.G9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) rx1Var).inPreviewMode;
                    boolean z3 = (z2 || rx1Var.J7() || motionEvent.getX() < ((float) getMeasuredWidth()) * 0.55f) ? false : true;
                    rx1Var.G9 = z3;
                    if (z3) {
                        rx1Var.H9 = false;
                        rx1Var.I9 = motionEvent.getX();
                        rx1Var.J9 = motionEvent.getY();
                        VelocityTracker velocityTracker = rx1Var.K9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        rx1Var.K9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                    rx1Var.H9 = false;
                } else if (rx1Var.G9 || rx1Var.H9) {
                    if (actionMasked != 2) {
                        if (actionMasked == 1 || actionMasked == 3) {
                            if (rx1Var.H9) {
                                VelocityTracker velocityTracker2 = rx1Var.K9;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.addMovement(motionEvent);
                                }
                                K1(actionMasked == 1);
                            }
                            rx1Var.G9 = false;
                            return;
                        }
                        return;
                    }
                    VelocityTracker velocityTracker3 = rx1Var.K9;
                    if (velocityTracker3 != null) {
                        velocityTracker3.addMovement(motionEvent);
                    }
                    float x = motionEvent.getX() - rx1Var.I9;
                    float abs = Math.abs(motionEvent.getY() - rx1Var.J9);
                    if (!rx1Var.G9 || rx1Var.H9 || getScrollState() != 0 || x > (-an.d1(true, 0.4f)) || Math.abs(x) / 3.0f <= abs || rx1Var.K6() == null) {
                        if (rx1Var.H9) {
                            rx1Var.r0.setProgress((-(motionEvent.getX() - rx1Var.I9)) / rx1Var.r0.getContentWidth());
                            return;
                        }
                        return;
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    super.onInterceptTouchEvent(obtain2);
                    obtain2.recycle();
                    rx1Var.G0.R = false;
                    rx1Var.G9 = false;
                    rx1Var.H9 = true;
                    rx1Var.I9 = motionEvent.getX();
                    n4e n4eVar = rx1Var.r0;
                    ValueAnimator valueAnimator = n4eVar.N;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        n4eVar.N = null;
                    }
                    an.x1(rx1Var.q1);
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        return;
                    }
                    return;
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !rx1Var.L9 && !rx1Var.F9 && rx1Var.E9 == null) {
            z = ((e) rx1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof wf2)) {
                    if (!(pressedChildView instanceof jk2)) {
                        return;
                    }
                    jk2 jk2Var = (jk2) pressedChildView;
                    float x2 = motionEvent.getX() - pressedChildView.getX();
                    float y = motionEvent.getY() - pressedChildView.getY();
                    if (!jk2Var.l0()) {
                        return;
                    }
                    tve tveVar = jk2Var.H0;
                    float f = (x2 - jk2Var.C0) - (jk2Var.M / 2.0f);
                    float paddingTop = (y - jk2Var.D0) - jk2Var.getPaddingTop();
                    sve sveVar = tveVar.m;
                    if (sveVar != null && sveVar.n && tveVar.w.contains((int) f, (int) paddingTop)) {
                        return;
                    }
                }
                if (rx1Var.E9 != null) {
                    rx1Var.Qc(0.0f);
                }
                rx1Var.E9 = pressedChildView;
                vh7 a = a4g.a(pressedChildView);
                boolean V4 = rx1Var.V4(a);
                int i = rx1Var.k4;
                if ((i != 0 && i != 5 && i != 8 && (i != 3 || rx1Var.w4 != rx1Var.getUserConfig().e())) || (((arrayList = rx1Var.t4) != null && arrayList.contains(a)) || ((rx1Var.j7(a) == 1 && (vh7.E0(a.k) == rx1Var.i7 || a.A5())) || ((rx1Var.h == null && a.i1() < 0) || (((chat2 = rx1Var.e) != null && yg2.c0(chat2) && !V4) || rx1Var.J7() || (vh7.o3(a.k) && a.Z3())))))) {
                    rx1Var.Qc(0.0f);
                    rx1Var.E9 = null;
                    return;
                } else {
                    this.s3 = motionEvent.getPointerId(0);
                    rx1Var.F9 = true;
                    this.q3 = (int) motionEvent.getX();
                    this.r3 = (int) motionEvent.getY();
                    return;
                }
            }
        }
        if (rx1Var.E9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.s3) {
            int max = Math.max(an.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.q3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.r3);
            if (getScrollState() == 0 && rx1Var.F9 && !rx1Var.L9 && max <= (-an.d1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                rx1Var.E9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                rx1Var.G0.R = false;
                rx1Var.F9 = false;
                rx1Var.L9 = true;
                this.q3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            }
            if (rx1Var.L9) {
                if (Math.abs(max) < an.M(50.0f)) {
                    this.w3 = false;
                } else if (!this.w3) {
                    try {
                        performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    this.w3 = true;
                }
                float f2 = max;
                rx1Var.Qc(f2);
                vh7 a2 = a4g.a(rx1Var.E9);
                if (a2 != null && (a2.s4() || vh7.X4(a2.k))) {
                    rx1Var.Od(false, false);
                }
                View view = rx1Var.E9;
                if (view instanceof wf2) {
                    M1((wf2) view, f2);
                }
                invalidate();
                return;
            }
            return;
        }
        if (rx1Var.E9 != null) {
            if (motionEvent != null) {
                if (motionEvent.getPointerId(0) != this.s3) {
                    return;
                }
                if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1 && motionEvent.getAction() != 6) {
                    return;
                }
            }
            if (motionEvent != null && motionEvent.getAction() != 3) {
                View view2 = rx1Var.E9;
                if (Math.abs(view2 instanceof wf2 ? ((wf2) view2).Y1(false) : view2 instanceof jk2 ? ((jk2) view2).getWalletSlidingOffset() : 0.0f) >= an.M(50.0f)) {
                    vh7 a3 = a4g.a(rx1Var.E9);
                    boolean V42 = rx1Var.V4(a3);
                    iu1 iu1Var = rx1Var.h1;
                    if ((iu1Var == null || iu1Var.getVisibility() != 0 || ((rx1Var.b1 && V42) || a3.Y1)) && ((chat = rx1Var.e) == null || ((!yg2.r0(chat) || rx1Var.u8()) && ((!yg2.T(rx1Var.e) || yg2.w(5, rx1Var.e) || rx1Var.e.megagroup) && yg2.n(rx1Var.e))))) {
                        rx1Var.sc(a4g.a(rx1Var.E9));
                    } else {
                        if (a3.g1() != 0 && (d7 = rx1Var.d7(a3.g1())) != null && (vh7Var = d7.h) != null) {
                            a3 = vh7Var;
                        }
                        rx1Var.K5 = a3;
                        Bundle k = kl4.k(3, "onlySelect", "dialogsType", true);
                        k.putBoolean("quote", true);
                        k.putBoolean("reply_to", true);
                        rx1Var.hb(k, a3);
                        k.putInt("messagesCount", 1);
                        k.putBoolean("canSelectTopics", true);
                        zp3 zp3Var = new zp3(k);
                        zp3Var.H2 = rx1Var;
                        rx1Var.presentFragment(zp3Var);
                    }
                }
            }
            View view3 = rx1Var.E9;
            float slidingOffsetX = view3 instanceof wf2 ? ((wf2) view3).getSlidingOffsetX() : view3 instanceof jk2 ? ((jk2) view3).getWalletSlidingOffset() : 0.0f;
            this.v3 = slidingOffsetX;
            if (slidingOffsetX == 0.0f) {
                rx1Var.E9 = null;
            }
            this.t3 = System.currentTimeMillis();
            this.u3 = 0.0f;
            invalidate();
            rx1Var.F9 = false;
            rx1Var.L9 = false;
            rx1Var.G0.R = true;
        }
    }

    @Override // oo9
    public final boolean M0(View view) {
        return (view.getVisibility() == 4 || view.getVisibility() == 8) ? false : true;
    }

    public final void M1(wf2 wf2Var, float f) {
        qh7 currentMessagesGroup = wf2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != wf2Var && (childAt instanceof wf2)) {
                wf2 wf2Var2 = (wf2) childAt;
                if (wf2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    wf2Var2.setSlidingOffset(f);
                    wf2Var2.invalidate();
                }
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final AccessibilityNodeInfo createAccessibilityNodeInfo() {
        if (this.J3.h != null) {
            return null;
        }
        return super.createAccessibilityNodeInfo();
    }

    @Override // oo9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        rx1 rx1Var = this.J3;
        rx1Var.R8 = null;
        canvas.save();
        this.I1.setEmpty();
        if (rx1Var.wa != 0.0f) {
            int save = canvas.save();
            float measuredHeight = (-rx1Var.wa) - (rx1Var.Da != 0.0f ? (rx1Var.E0.getMeasuredHeight() - rx1Var.wa) * rx1Var.Da : 0.0f);
            rx1Var.ib = measuredHeight;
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
        throw new UnsupportedOperationException("Method not decompiled: pt1.draw(android.graphics.Canvas):void");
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
    /* JADX WARN: Type inference failed for: r0v45, types: [rw5] */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v53, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v54, types: [rw5] */
    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        wf2 wf2Var;
        boolean z;
        int i;
        wf2 wf2Var2;
        zn1 zn1Var;
        int i2;
        qh7 qh7Var;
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
        qh7 qh7Var2;
        ?? r0;
        int b2;
        int i3;
        float x;
        float y;
        int i4;
        byte b3;
        vh7 vh7Var;
        rx1 rx1Var = this.J3;
        if (rx1Var.r8()) {
            invalidate();
        }
        boolean z8 = view == rx1Var.i9;
        if (view instanceof wf2) {
            wf2Var = (wf2) view;
            z = wf2Var.Hb.x0;
        } else {
            wf2Var = null;
            z = false;
        }
        if (((view.getY() > getMeasuredHeight() || view.getY() + view.getMeasuredHeight() < 0.0f) && !z) || view.getVisibility() == 4 || view.getVisibility() == 8) {
            z8 = true;
        }
        if (view instanceof wf2) {
            wf2Var2 = (wf2) view;
            if (rx1Var.K6.contains(wf2Var2)) {
                z8 = true;
            }
            nh7 currentPosition = wf2Var2.getCurrentPosition();
            qh7Var = wf2Var2.getCurrentMessagesGroup();
            if (currentPosition != null) {
                int i5 = currentPosition.e;
                int i6 = currentPosition.i;
                if (i5 != i6 && i6 == 1000 && currentPosition.m == null && qh7Var.b) {
                    i = wf2Var2.getBackgroundDrawableLeft();
                    i4 = 0;
                    b3 = wf2Var2.P1;
                    if (b3 != 7) {
                    }
                    rx1Var.R8 = wf2Var2;
                    if (!z8) {
                    }
                    if (z8) {
                    }
                    i2 = i4;
                    zn1Var = null;
                } else if (currentPosition.m != null) {
                    i4 = view.getBottom() - an.M((wf2Var2.V2() ? 1 : 0) + 1);
                    i = 0;
                    b3 = wf2Var2.P1;
                    if ((b3 != 7 || b3 == 4) && (vh7Var = wf2Var2.W5) != null && vh7Var.D != 5 && MediaController.x().H(wf2Var2.W5)) {
                        rx1Var.R8 = wf2Var2;
                    }
                    if (!z8) {
                        View view2 = rx1Var.i9;
                        if (view2 instanceof wf2) {
                            wf2 wf2Var3 = (wf2) view2;
                            if (wf2Var3.getCurrentMessagesGroup() != null && wf2Var3.getCurrentMessagesGroup() == qh7Var) {
                                z8 = true;
                            }
                        }
                    }
                    if (z8) {
                        wf2Var2.getPhotoImage().getClass();
                    }
                    i2 = i4;
                    zn1Var = null;
                }
            }
            i = 0;
            i4 = 0;
            b3 = wf2Var2.P1;
            if (b3 != 7) {
            }
            rx1Var.R8 = wf2Var2;
            if (!z8) {
            }
            if (z8) {
            }
            i2 = i4;
            zn1Var = null;
        } else {
            if (view instanceof zn1) {
                zn1Var = (zn1) view;
                i = 0;
                wf2Var2 = null;
            } else {
                i = 0;
                wf2Var2 = null;
                zn1Var = null;
            }
            i2 = 0;
            qh7Var = null;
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
            boolean z9 = (wf2Var2 == null || wf2Var2.Hb.y1 || qh7Var == null || !qh7Var.m.j) ? false : true;
            if (z9) {
                canvas.save();
                float Y1 = wf2Var2.Y1(true);
                ph7 ph7Var = qh7Var.m;
                z2 = true;
                float f6 = ph7Var.a + Y1 + ph7Var.e;
                float f7 = ph7Var.b + ph7Var.f;
                float f8 = ph7Var.c + Y1;
                f = 0.0f;
                float f9 = f8 + ph7Var.g;
                float f10 = ph7Var.d + ph7Var.h;
                if (rx1.c8(wf2Var2)) {
                    f9 = an.M(8.0f) + getMeasuredWidth();
                    f6 = 0.0f;
                }
                canvas.clipRect(f6 + an.M(4.0f), f7 + an.M(4.0f), f9 - an.M(4.0f), f10 - an.M(4.0f));
            } else {
                z2 = true;
                f = 0.0f;
            }
            if (wf2Var2 != null) {
                dg2 dg2Var = wf2Var2.Hb;
                if (dg2Var.y1) {
                    canvas.save();
                    canvas.translate(wf2Var2.getX(), wf2Var2.getY());
                    wf2Var2.f1(canvas);
                    canvas.restore();
                    z3 = dg2Var.h;
                } else if (z9) {
                    z3 = super.drawChild(canvas, view, j);
                }
                if (z9) {
                    canvas.restore();
                }
                if (wf2Var2 == null && wf2Var2.t2()) {
                    canvas.save();
                    canvas.translate(wf2Var2.getX(), wf2Var2.getPaddingTopAnimated() + wf2Var2.getY());
                    wf2Var2.k1(canvas);
                    canvas.restore();
                } else if (zn1Var != null) {
                    canvas.save();
                    canvas.translate(zn1Var.getX(), zn1Var.getY());
                    zn1Var.G(canvas);
                    canvas.restore();
                }
            }
            z3 = super.drawChild(canvas, view, j);
            if (z9) {
            }
            if (wf2Var2 == null) {
            }
            if (zn1Var != null) {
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
        if (wf2Var2 != null) {
            wf2Var2.T0(canvas);
        }
        if (view.getTranslationY() != f2) {
            canvas.restore();
        }
        if (view.getTranslationY() != f2) {
            canvas.save();
            canvas.translate(f2, view.getTranslationY());
        }
        if (wf2Var2 != null) {
            vh7 messageObject = wf2Var2.getMessageObject();
            nh7 currentPosition2 = wf2Var2.getCurrentPosition();
            if (!z8) {
                if (currentPosition2 != null) {
                    if (!currentPosition2.h) {
                        if (currentPosition2.a == 0) {
                        }
                        if (currentPosition2 == null || wf2Var2.getTransitionParams().D0 || wf2Var2.getTransitionParams().x0) {
                            if (currentPosition2 != null || (currentPosition2.l & wf2Var2.x()) != 0) {
                                this.n3.add(wf2Var2);
                            }
                            if (currentPosition2 != null) {
                                int i7 = currentPosition2.l;
                                if ((i7 & 8) != 0) {
                                }
                            }
                            this.o3.add(wf2Var2);
                        }
                        if (rx1Var.Q8 != null && ((messageObject.s4() || vh7.X4(messageObject.k)) && !messageObject.f5() && MediaController.x().H(messageObject))) {
                            ImageReceiver photoImage = wf2Var2.getPhotoImage();
                            x = wf2Var2.getX() + photoImage.O0;
                            y = (rx1Var.E0.getY() + ((wf2Var2.getY() + wf2Var2.getPaddingTop()) + photoImage.P0)) - rx1Var.Q8.getTop();
                            if (rx1Var.Q8.getTranslationX() == x || rx1Var.Q8.getTranslationY() != y) {
                                rx1Var.Q8.setTranslationX(x);
                                rx1Var.Q8.setTranslationY(y);
                                rx1Var.fragmentView.invalidate();
                                rx1Var.Q8.invalidate();
                            }
                        }
                    }
                }
                if (currentPosition2 == null || currentPosition2.h) {
                    this.l3.add(wf2Var2);
                }
                if ((currentPosition2 == null || (currentPosition2.a == 0 && currentPosition2.c == 0)) && wf2Var2.s2()) {
                    this.m3.add(wf2Var2);
                }
                if (currentPosition2 == null) {
                }
                if (currentPosition2 != null) {
                }
                this.n3.add(wf2Var2);
                if (currentPosition2 != null) {
                }
                this.o3.add(wf2Var2);
                if (rx1Var.Q8 != null) {
                    ImageReceiver photoImage2 = wf2Var2.getPhotoImage();
                    x = wf2Var2.getX() + photoImage2.O0;
                    y = (rx1Var.E0.getY() + ((wf2Var2.getY() + wf2Var2.getPaddingTop()) + photoImage2.P0)) - rx1Var.Q8.getTop();
                    if (rx1Var.Q8.getTranslationX() == x) {
                    }
                    rx1Var.Q8.setTranslationX(x);
                    rx1Var.Q8.setTranslationY(y);
                    rx1Var.fragmentView.invalidate();
                    rx1Var.Q8.invalidate();
                }
            }
        }
        if (wf2Var != null) {
            vh7 messageObject2 = wf2Var.getMessageObject();
            nh7 currentPosition3 = wf2Var.getCurrentPosition();
            ImageReceiver avatarImage = wf2Var.getAvatarImage();
            if (avatarImage != null && rx1Var.w7() < 1.0f) {
                qh7 D7 = rx1Var.D7(messageObject2);
                if (!wf2Var.getMessageObject().Z) {
                    rx1Var.E0.getClass();
                    if (RecyclerView.U(view) != -1) {
                        z5 = z2;
                        z6 = (!rx1Var.E0.Z1 || (D7 != null && D7.m.j)) ? z2 : false;
                        paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                        if (wf2Var.j()) {
                            if (wf2Var.Ya) {
                                b2 = ((SparseArray) rx1Var.x9.j).indexOfValue(view);
                                if (b2 >= 0) {
                                    b2 = ((SparseArray) rx1Var.x9.j).keyAt(b2);
                                }
                            } else {
                                b2 = rx1Var.E0.W(view).b();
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
                                                if (((nh7) arrayList.get(i8)).c > currentPosition3.d) {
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
                                        if (wf2Var.Ya) {
                                            if (rx1Var.E0.N(i3) != null) {
                                                if (view.getTranslationY() != 0.0f) {
                                                    canvas.restore();
                                                }
                                                avatarImage.u0(false, false);
                                                return z4;
                                            }
                                        } else if (((View) ((SparseArray) rx1Var.x9.j).get(i3)) != null) {
                                            if (view.getTranslationY() != 0.0f) {
                                                canvas.restore();
                                            }
                                            avatarImage.u0(false, false);
                                            return z4;
                                        }
                                        checkBoxTranslation = wf2Var.getCheckBoxTranslation() + wf2Var.getSlidingOffsetX();
                                        layoutHeight = (int) (wf2Var2.getLayoutHeight() + wf2Var2.getTransitionParams().j0 + ((int) (wf2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                        int measuredHeight = rx1Var.E0.getMeasuredHeight() - rx1Var.E0.getPaddingBottom();
                                        boolean z10 = ((!wf2Var.q1 || wf2Var.r1) && checkBoxTranslation == 0.0f) ? z2 : false;
                                        if (!wf2Var.X2() || wf2Var.getTransitionParams().n2) {
                                            if (wf2Var.getTransitionParams().n2) {
                                                float f11 = wf2Var.getTransitionParams().N1;
                                                if (!wf2Var.X2()) {
                                                    f11 = f4 - f11;
                                                }
                                                layoutHeight = (int) kl4.z(f4, f11, Math.min(layoutHeight, measuredHeight), layoutHeight * f11);
                                            }
                                        } else if (layoutHeight > measuredHeight) {
                                            layoutHeight = measuredHeight;
                                        }
                                        if (!z6 && view.getTranslationY() != 0.0f) {
                                            canvas.restore();
                                        }
                                        if (wf2Var.f()) {
                                            if (wf2Var.Ya) {
                                                b = ((SparseArray) rx1Var.x9.j).indexOfValue(view);
                                                if (b >= 0) {
                                                    b = ((SparseArray) rx1Var.x9.j).keyAt(b);
                                                }
                                            } else {
                                                b = rx1Var.E0.W(view).b();
                                            }
                                            if (b >= 0) {
                                                int i9 = b;
                                                float f12 = checkBoxTranslation;
                                                wf2 wf2Var4 = wf2Var;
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
                                                            qh7Var2 = D7;
                                                            if ((currentPosition3.l & 4) != 0) {
                                                                i9 = i9 + indexOf2 + 1;
                                                            } else {
                                                                i9++;
                                                                for (int i11 = indexOf2 - 1; i11 >= 0 && ((nh7) arrayList2.get(i11)).d >= currentPosition3.c; i11--) {
                                                                    i9++;
                                                                }
                                                            }
                                                            if (!wf2Var4.h()) {
                                                                ?? r02 = (View) ((SparseArray) rx1Var.x9.j).get(i9);
                                                                if (r02 == 0) {
                                                                    break;
                                                                }
                                                                paddingTop = r02.getPaddingTop() + r02.getTop();
                                                                if (!(r02 instanceof rw5)) {
                                                                    break;
                                                                }
                                                                r0 = (rw5) r02;
                                                                checkBoxTranslation = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation <= 0.0f) {
                                                                    checkBoxTranslation = f12;
                                                                }
                                                                if (!r0.f()) {
                                                                    wf2Var = r0;
                                                                    break;
                                                                }
                                                                f12 = checkBoxTranslation;
                                                                wf2Var4 = r0;
                                                                D7 = qh7Var2;
                                                            } else {
                                                                pp9 N = rx1Var.E0.N(i9);
                                                                if (N == null) {
                                                                    break;
                                                                }
                                                                ?? r03 = N.a;
                                                                paddingTop = r03.getPaddingTop() + r03.getTop();
                                                                if (!(r03 instanceof wf2)) {
                                                                    break;
                                                                }
                                                                r0 = (rw5) r03;
                                                                checkBoxTranslation = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation <= 0.0f) {
                                                                    checkBoxTranslation = f12;
                                                                }
                                                                if (!r0.f()) {
                                                                    wf2Var = r0;
                                                                    break;
                                                                }
                                                                f12 = checkBoxTranslation;
                                                                wf2Var4 = r0;
                                                                D7 = qh7Var2;
                                                            }
                                                        }
                                                    }
                                                    qh7Var2 = D7;
                                                    i9++;
                                                    if (!wf2Var4.h()) {
                                                    }
                                                }
                                                wf2Var = wf2Var4;
                                                checkBoxTranslation = f12;
                                            }
                                        }
                                        if (layoutHeight - an.M(48.0f) < paddingTop) {
                                            layoutHeight = an.M(48.0f) + paddingTop;
                                        }
                                        if (!wf2Var.j()) {
                                            int bottom = z6 ? view.getBottom() : (int) (wf2Var.getDeltaBottom() + wf2Var.getY() + wf2Var.getMeasuredHeight());
                                            if (layoutHeight > bottom) {
                                                layoutHeight = bottom;
                                            }
                                        }
                                        canvas.save();
                                        if (checkBoxTranslation != 0.0f) {
                                            canvas.translate(checkBoxTranslation, 0.0f);
                                        }
                                        if (wf2Var instanceof wf2) {
                                            wf2 wf2Var5 = wf2Var;
                                            if (wf2Var5.getCurrentMessagesGroup() != null && wf2Var5.getCurrentMessagesGroup().m.j) {
                                                layoutHeight = (int) (layoutHeight - wf2Var5.getTranslationY());
                                            }
                                        }
                                        if (z7) {
                                            avatarImage.P0 = layoutHeight - an.M(44.0f);
                                        }
                                        if (wf2Var.a()) {
                                            f5 = 1.0f;
                                            avatarImage.setAlpha(1.0f - rx1Var.w7());
                                        } else {
                                            avatarImage.setAlpha(wf2Var.getAlpha() * (1.0f - rx1Var.w7()));
                                            canvas.scale(wf2Var.getScaleX(), wf2Var.getScaleY(), wf2Var.getPivotX() + wf2Var.getX(), wf2Var.getY() + (wf2Var.getHeight() >> 1));
                                            f5 = 1.0f;
                                        }
                                        if (z7) {
                                            avatarImage.u0(z2, false);
                                        }
                                        if (rx1Var.w7() <= 0.0f) {
                                            canvas.scale(f5 - rx1Var.w7(), f5 - rx1Var.w7(), avatarImage.v(), avatarImage.w());
                                            f3 = 0.0f;
                                            canvas.translate(rx1Var.w7() * an.M(24.0f), 0.0f);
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
                                if (wf2Var.Ya) {
                                }
                                checkBoxTranslation = wf2Var.getCheckBoxTranslation() + wf2Var.getSlidingOffsetX();
                                layoutHeight = (int) (wf2Var2.getLayoutHeight() + wf2Var2.getTransitionParams().j0 + ((int) (wf2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                int measuredHeight2 = rx1Var.E0.getMeasuredHeight() - rx1Var.E0.getPaddingBottom();
                                if (wf2Var.q1) {
                                }
                                if (wf2Var.X2()) {
                                }
                                if (wf2Var.getTransitionParams().n2) {
                                }
                                if (!z6) {
                                    canvas.restore();
                                }
                                if (wf2Var.f()) {
                                }
                                if (layoutHeight - an.M(48.0f) < paddingTop) {
                                }
                                if (!wf2Var.j()) {
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                }
                                if (wf2Var instanceof wf2) {
                                }
                                if (z7) {
                                }
                                if (wf2Var.a()) {
                                }
                                if (z7) {
                                }
                                if (rx1Var.w7() <= 0.0f) {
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
                        checkBoxTranslation = wf2Var.getCheckBoxTranslation() + wf2Var.getSlidingOffsetX();
                        layoutHeight = (int) (wf2Var2.getLayoutHeight() + wf2Var2.getTransitionParams().j0 + ((int) (wf2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                        int measuredHeight22 = rx1Var.E0.getMeasuredHeight() - rx1Var.E0.getPaddingBottom();
                        if (wf2Var.q1) {
                        }
                        if (wf2Var.X2()) {
                        }
                        if (wf2Var.getTransitionParams().n2) {
                        }
                        if (!z6) {
                        }
                        if (wf2Var.f()) {
                        }
                        if (layoutHeight - an.M(48.0f) < paddingTop) {
                        }
                        if (!wf2Var.j()) {
                        }
                        canvas.save();
                        if (checkBoxTranslation != 0.0f) {
                        }
                        if (wf2Var instanceof wf2) {
                        }
                        if (z7) {
                        }
                        if (wf2Var.a()) {
                        }
                        if (z7) {
                        }
                        if (rx1Var.w7() <= 0.0f) {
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
                if (rx1Var.E0.Z1) {
                }
                paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                if (wf2Var.j()) {
                }
                z4 = z3;
                z7 = z5;
                f4 = 1.0f;
                checkBoxTranslation = wf2Var.getCheckBoxTranslation() + wf2Var.getSlidingOffsetX();
                layoutHeight = (int) (wf2Var2.getLayoutHeight() + wf2Var2.getTransitionParams().j0 + ((int) (wf2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                int measuredHeight222 = rx1Var.E0.getMeasuredHeight() - rx1Var.E0.getPaddingBottom();
                if (wf2Var.q1) {
                }
                if (wf2Var.X2()) {
                }
                if (wf2Var.getTransitionParams().n2) {
                }
                if (!z6) {
                }
                if (wf2Var.f()) {
                }
                if (layoutHeight - an.M(48.0f) < paddingTop) {
                }
                if (!wf2Var.j()) {
                }
                canvas.save();
                if (checkBoxTranslation != 0.0f) {
                }
                if (wf2Var instanceof wf2) {
                }
                if (z7) {
                }
                if (wf2Var.a()) {
                }
                if (z7) {
                }
                if (rx1Var.w7() <= 0.0f) {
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
        eh2 eh2Var;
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
        pt1 pt1Var;
        rx1 rx1Var;
        float f7;
        float f8;
        float f9;
        float f10;
        gra graVar;
        float f11;
        Paint paint;
        int i6;
        int i7;
        float f12;
        Drawable drawable;
        float f13;
        super.onDraw(canvas);
        rx1 rx1Var2 = this.J3;
        View view = rx1Var2.E9;
        if (view != null) {
            float slidingOffsetX = view instanceof wf2 ? ((wf2) view).getSlidingOffsetX() : view instanceof jk2 ? ((jk2) view).getWalletSlidingOffset() : 0.0f;
            if (!rx1Var2.F9 && !rx1Var2.L9 && this.v3 != 0.0f && slidingOffsetX != 0.0f) {
                long currentTimeMillis = System.currentTimeMillis();
                float f14 = ((currentTimeMillis - this.t3) / 180.0f) + this.u3;
                this.u3 = f14;
                if (f14 > 1.0f) {
                    this.u3 = 1.0f;
                    f14 = 1.0f;
                }
                this.t3 = currentTimeMillis;
                float interpolation = (1.0f - an.F.getInterpolation(f14)) * this.v3;
                if (interpolation == 0.0f) {
                    this.v3 = 0.0f;
                }
                View view2 = rx1Var2.E9;
                if (view2 instanceof wf2) {
                    M1((wf2) view2, interpolation);
                }
                rx1Var2.Qc(interpolation);
                vh7 a = a4g.a(rx1Var2.E9);
                if (a != null && (a.s4() || vh7.X4(a.k))) {
                    rx1Var2.Od(false, false);
                }
                float f15 = this.u3;
                if (f15 == 1.0f || f15 == 0.0f) {
                    rx1Var2.Qc(0.0f);
                    rx1Var2.E9 = null;
                }
                invalidate();
            }
            if (rx1Var2.E9 != null && Thread.currentThread() == Looper.getMainLooper().getThread()) {
                mt4 mt4Var = this.B3;
                float f16 = mt4Var.a;
                float f17 = this.x3;
                float f18 = f16 / f17;
                if (f18 > 1.0f) {
                    this.F3 = true;
                }
                View view3 = rx1Var2.E9;
                float Y1 = view3 instanceof wf2 ? ((wf2) view3).Y1(false) : view3 instanceof jk2 ? ((jk2) view3).getWalletSlidingOffset() : 0.0f;
                mt4 mt4Var2 = this.z3;
                float f19 = mt4Var2.a;
                f3 = 255.0f;
                mt4 mt4Var3 = this.D3;
                f4 = 2.0f;
                z8b z8bVar = this.E3;
                z8b z8bVar2 = this.C3;
                if (f19 == 0.0f) {
                    z8bVar2.d();
                    rx1Var = rx1Var2;
                    i = 2;
                    z8bVar2.m.i = 0.0d;
                    mt4Var.a = 0.0f;
                    z8bVar.d();
                    z8bVar.m.i = 0.0d;
                    mt4Var3.a = 0.0f;
                    this.F3 = false;
                } else {
                    rx1Var = rx1Var2;
                    i = 2;
                }
                float a2 = ((float) z8bVar2.m.i) != f17 ? x0h.a(((-Y1) - an.M(20.0f)) / an.M(30.0f), 0.0f, 1.0f) : 1.0f;
                if (a2 == 1.0f) {
                    a9b a9bVar = z8bVar2.m;
                    f7 = 20.0f;
                    f8 = a2;
                    if (((float) a9bVar.i) != f17) {
                        double d = f17;
                        a9bVar.i = d;
                        z8bVar2.h();
                        z8bVar.m.i = d;
                        z8bVar.h();
                    }
                } else {
                    f7 = 20.0f;
                    f8 = a2;
                }
                float f20 = Y1 <= ((float) (-an.M(f7))) ? f17 : 0.0f;
                z8b z8bVar3 = this.A3;
                a9b a9bVar2 = z8bVar3.m;
                if (f20 != ((float) a9bVar2.i)) {
                    a9bVar2.i = f20;
                    if (!z8bVar3.f) {
                        z8bVar3.h();
                    }
                }
                float f21 = mt4Var2.a / f17;
                rx1Var2 = rx1Var;
                vh7 a3 = a4g.a(rx1Var2.E9);
                float measuredWidth = (Y1 * ((a3 == null || !a3.Z3()) ? 1.0f : 0.5f)) + getMeasuredWidth();
                float measuredHeight = (rx1Var2.E9.getMeasuredHeight() / 2.0f) + rx1Var2.E9.getTop();
                if (this.F3) {
                    f10 = f18;
                    f9 = 0.0f;
                } else {
                    f9 = 1.0f - f18;
                    f10 = f21;
                }
                float measuredWidth2 = getMeasuredWidth();
                float backgroundSizeY = rx1Var2.q1.getBackgroundSizeY();
                float u7 = rx1Var2.u7(0.0f);
                gra graVar2 = this.j3;
                graVar2.c(measuredWidth2, backgroundSizeY, 0.0f, u7);
                Paint paint2 = this.y3;
                if (f21 != 0.0f) {
                    RectF rectF = an.P;
                    f = 1.0f;
                    f2 = 0.0f;
                    rectF.set((int) ((paint2.getStrokeWidth() / 2.0f) + (measuredWidth - (an.M(16.0f) * f10))), (int) ((paint2.getStrokeWidth() / 2.0f) + (measuredHeight - (an.M(16.0f) * f10))), (int) (((an.M(16.0f) * f10) + measuredWidth) - (paint2.getStrokeWidth() / 2.0f)), (int) (((an.M(16.0f) * f10) + measuredHeight) - (paint2.getStrokeWidth() / 2.0f)));
                    if (f18 == 0.0f) {
                        graVar2.a(paint2, f21);
                        f11 = f17;
                        graVar = graVar2;
                        paint = paint2;
                        canvas2 = canvas;
                        canvas2.drawArc(rectF, -90.0f, 360.0f * f8, false, paint);
                        RectF rectF2 = an.P;
                        rectF2.set((int) (measuredWidth - (an.M(16.0f) * f10)), (int) (measuredHeight - (an.M(16.0f) * f10)), (int) ((an.M(16.0f) * f10) + measuredWidth), (int) ((an.M(16.0f) * f10) + measuredHeight));
                        this.G3.rewind();
                        Path.Direction direction = Path.Direction.CW;
                        this.G3.addRoundRect(rectF2, an.M(16.0f) * f10, an.M(16.0f) * f10, direction);
                        canvas2.drawPath(this.G3, graVar.b(0.6f * f21 * f8, 1));
                        i6 = (f9 > f2 ? 1 : (f9 == f2 ? 0 : -1));
                        if (i6 == 0) {
                            i7 = i6;
                            rectF2.set((int) (measuredWidth - (an.M(16.0f) * f9)), (int) (measuredHeight - (an.M(16.0f) * f9)), (int) ((an.M(16.0f) * f9) + measuredWidth), (int) ((an.M(16.0f) * f9) + measuredHeight));
                            this.G3.rewind();
                            this.G3.addRoundRect(rectF2, an.M(16.0f), an.M(16.0f), direction);
                            canvas2.save();
                            canvas2.clipPath(this.G3, Region.Op.DIFFERENCE);
                        } else {
                            i7 = i6;
                        }
                        rectF2.set((int) (measuredWidth - (an.M(16.0f) * f10)), (int) (measuredHeight - (an.M(16.0f) * f10)), (int) ((an.M(16.0f) * f10) + measuredWidth), (int) ((an.M(16.0f) * f10) + measuredHeight));
                        this.G3.rewind();
                        this.G3.addRoundRect(rectF2, an.M(16.0f) * f10, an.M(16.0f) * f10, direction);
                        canvas2.drawPath(this.G3, graVar.b(0.4f * f21, 1));
                        if (i7 != 0) {
                            canvas2.restore();
                        }
                        f12 = mt4Var3.a / f11;
                        if (f12 != f2 && f12 != f) {
                            float f22 = f12 + f;
                            float strokeWidth = paint.getStrokeWidth();
                            f13 = (f - f12) * strokeWidth;
                            if (f13 != f2) {
                                rectF2.set((int) ((measuredWidth - (an.M(16.0f) * f22)) + f13), (int) ((measuredHeight - (an.M(16.0f) * f22)) + f13), (int) (((an.M(16.0f) * f22) + measuredWidth) - f13), (int) (((an.M(16.0f) * f22) + measuredHeight) - f13));
                                graVar.a(paint, f21);
                                paint.setStrokeWidth(f13);
                                canvas2.drawRoundRect(rectF2, an.M(16.0f) * f22, an.M(16.0f) * f22, paint);
                                paint.setStrokeWidth(strokeWidth);
                            }
                        }
                        int i8 = (int) (f21 * 255.0f);
                        krd krdVar = this.r2;
                        drawable = krdVar == null ? krdVar.getDrawable("drawableReplyIcon") : null;
                        if (drawable == null) {
                            drawable = ord.R0("drawableReplyIcon");
                        }
                        drawable.setAlpha(i8);
                        drawable.setBounds((int) (measuredWidth - ((drawable.getIntrinsicWidth() / 2) * f10)), (int) (measuredHeight - ((drawable.getIntrinsicHeight() / 2) * f10)), (int) (((drawable.getIntrinsicWidth() / 2) * f10) + measuredWidth), (int) (((drawable.getIntrinsicHeight() / 2) * f10) + measuredHeight));
                        drawable.draw(canvas2);
                        drawable.setAlpha(e38.d4);
                        if (rx1Var2.wa != f2 || rx1Var2.isInPreviewMode() || rx1Var2.yb || (i2 = rx1Var2.k4) == 3 || i2 == 1) {
                            eh2Var = rx1Var2.ya;
                            if (eh2Var != null) {
                                eh2Var.S = 0.0f;
                                eh2Var.R = false;
                                return;
                            }
                            return;
                        }
                        canvas2.save();
                        if (rx1Var2.Da != f2) {
                            float measuredHeight2 = rx1Var2.E0.getMeasuredHeight() - rx1Var2.wa;
                            rx1 rx1Var3 = rx1Var2.Ca;
                            f5 = (measuredHeight2 + (rx1Var3 == null ? f2 : rx1Var3.xa)) * rx1Var2.Da;
                        } else {
                            f5 = f2;
                        }
                        float measuredHeight3 = (getMeasuredHeight() - rx1Var2.kb) - f5;
                        canvas2.translate(f2, measuredHeight3);
                        if (rx1Var2.ya == null) {
                            i5 = ((e) rx1Var2).currentAccount;
                            eh2 eh2Var2 = new eh2(i5, rx1Var2.fragmentView, rx1Var2.q6, rx1Var2.db, rx1Var2.eb, rx1Var2.c(), rx1Var2.Na);
                            rx1Var2.ya = eh2Var2;
                            eh2Var2.W = rx1Var2.Ld.e;
                            ArrayList arrayList = rx1Var2.jc;
                            if (arrayList == null || arrayList.isEmpty()) {
                                boolean z = rx1Var2.B4;
                                eh2 eh2Var3 = rx1Var2.ya;
                                if (z) {
                                    eh2Var3.g();
                                } else {
                                    eh2Var3.e();
                                }
                            } else {
                                rx1Var2.ya.f((TLRPC.Chat) rx1Var2.jc.get(0));
                            }
                            eh2 eh2Var4 = rx1Var2.ya;
                            eh2Var4.J.H();
                            pn pnVar = eh2Var4.p0;
                            if (pnVar != null && (pt1Var = eh2Var4.e0) != null) {
                                pnVar.b(pt1Var);
                            }
                            e38.f(eh2Var4.i0).b(eh2Var4, i);
                        }
                        eh2 eh2Var5 = rx1Var2.ya;
                        int measuredWidth3 = getMeasuredWidth() - (rx1Var2.p8() ? an.M(71.0f) : 0);
                        ImageReceiver imageReceiver = eh2Var5.J;
                        TextPaint textPaint2 = eh2Var5.f;
                        TextPaint textPaint3 = eh2Var5.h;
                        boolean z2 = eh2Var5.b0;
                        if (measuredWidth3 == eh2Var5.c) {
                            if (!z2 || (r12 = eh2Var5.L) == null) {
                                f6 = 71.0f;
                            } else {
                                f6 = 71.0f;
                                textPaint = textPaint2;
                            }
                            float min = Math.min(f, rx1Var2.wa / an.M(110.0f));
                            float Y12 = rx1Var2.p8() ? an.Y1(rx1Var2.w7(), an.M(32.0f), an.M(f6)) : 0.0f;
                            float f23 = -(rx1Var2.C7(i5e.c) + rx1Var2.Y.getInputBubbleHeight() + rx1Var2.w.d() + an.M(10.0f));
                            canvas2.translate(Y12, f23);
                            rx1Var2.ya.o0.c(getMeasuredWidth(), rx1Var2.q1.getBackgroundSizeY(), Y12, rx1Var2.u7(measuredHeight3 + f23));
                            rx1Var2.ya.a(canvas2, rx1Var2.E0, min, 1.0f - rx1Var2.Da);
                            canvas2.restore();
                            if (rx1Var2.Ca != null) {
                                canvas2.saveLayerAlpha(0.0f, 0.0f, r2.E0.getMeasuredWidth(), rx1Var2.Ca.E0.getMeasuredHeight(), (int) (rx1Var2.Da * f3), 31);
                                canvas2.translate(0.0f, (getMeasuredHeight() - rx1Var2.wa) - f5);
                                rx1Var2.Ca.E0.draw(canvas2);
                                canvas2.restore();
                                return;
                            }
                            return;
                        }
                        f6 = 71.0f;
                        textPaint = textPaint2;
                        eh2Var5.d = an.M(56.0f) / f4;
                        eh2Var5.c = measuredWidth3;
                        TLRPC.Chat chat = eh2Var5.K;
                        if (chat != null) {
                            M0 = chat.title;
                        } else {
                            TLRPC.TL_forumTopic tL_forumTopic = eh2Var5.L;
                            if (tL_forumTopic != null) {
                                M0 = tL_forumTopic.title;
                            } else {
                                if (z2) {
                                    i3 = 0;
                                    M0 = qo6.a0(null, null, 2131743757, kq7.w1(eh2Var5.i0).O0(Long.valueOf(-eh2Var5.m0)).title);
                                } else {
                                    i3 = 0;
                                    M0 = qo6.M0(2131743760, null);
                                }
                                int measureText = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                                eh2Var5.y = measureText;
                                int z3 = w50.z(60.0f, eh2Var5.c, measureText);
                                eh2Var5.y = z3;
                                eh2Var5.s = xjb.c(M0, textPaint, z3, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, z3, 1, true);
                                if (!eh2Var5.Z) {
                                    M02 = qo6.M0(2131743758, null);
                                    M03 = qo6.M0(2131745891, null);
                                } else if (z2) {
                                    M02 = qo6.M0(2131743756, null);
                                    M03 = qo6.M0(2131745890, null);
                                } else {
                                    boolean z4 = eh2Var5.a0;
                                    if (z4 && (i4 = eh2Var5.a) != eh2Var5.j0 && i4 != 0) {
                                        M02 = qo6.M0(2131743762, null);
                                        M03 = qo6.M0(2131745894, null);
                                    } else if (z4) {
                                        M02 = qo6.M0(2131743759, null);
                                        M03 = qo6.M0(2131745892, null);
                                    } else {
                                        M02 = qo6.M0(2131743761, null);
                                        M03 = qo6.M0(2131745893, null);
                                    }
                                }
                                int measureText2 = (int) textPaint3.measureText(M02);
                                eh2Var5.H = measureText2;
                                eh2Var5.H = w50.z(60.0f, eh2Var5.c, measureText2);
                                int i9 = eh2Var5.H;
                                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                                eh2Var5.w = new StaticLayout(M02, textPaint3, i9, alignment, 1.0f, 0.0f, false);
                                int measureText3 = (int) textPaint3.measureText(M03);
                                eh2Var5.I = measureText3;
                                eh2Var5.I = w50.z(60.0f, eh2Var5.c, measureText3);
                                eh2Var5.x = new StaticLayout(M03, textPaint3, eh2Var5.I, alignment, 1.0f, 0.0f, false);
                                imageReceiver.h0((eh2Var5.c / f4) - (an.M(40.0f) / f4), (an.M(12.0f) + eh2Var5.d) - (an.M(40.0f) / f4), an.M(40.0f), an.M(40.0f));
                                imageReceiver.p0((int) (an.M(40.0f) / f4));
                                eh2Var5.g0.d(an.M(28.0f), an.M(100.0f));
                                if (z2) {
                                    eh2Var5.M = eh2Var5.L == null ? 0L : r4.id;
                                }
                                float min2 = Math.min(f, rx1Var2.wa / an.M(110.0f));
                                if (rx1Var2.p8()) {
                                }
                                float f232 = -(rx1Var2.C7(i5e.c) + rx1Var2.Y.getInputBubbleHeight() + rx1Var2.w.d() + an.M(10.0f));
                                canvas2.translate(Y12, f232);
                                rx1Var2.ya.o0.c(getMeasuredWidth(), rx1Var2.q1.getBackgroundSizeY(), Y12, rx1Var2.u7(measuredHeight3 + f232));
                                rx1Var2.ya.a(canvas2, rx1Var2.E0, min2, 1.0f - rx1Var2.Da);
                                canvas2.restore();
                                if (rx1Var2.Ca != null) {
                                }
                            }
                        }
                        i3 = 0;
                        int measureText4 = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                        eh2Var5.y = measureText4;
                        int z32 = w50.z(60.0f, eh2Var5.c, measureText4);
                        eh2Var5.y = z32;
                        eh2Var5.s = xjb.c(M0, textPaint, z32, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, z32, 1, true);
                        if (!eh2Var5.Z) {
                        }
                        int measureText22 = (int) textPaint3.measureText(M02);
                        eh2Var5.H = measureText22;
                        eh2Var5.H = w50.z(60.0f, eh2Var5.c, measureText22);
                        int i92 = eh2Var5.H;
                        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                        eh2Var5.w = new StaticLayout(M02, textPaint3, i92, alignment2, 1.0f, 0.0f, false);
                        int measureText32 = (int) textPaint3.measureText(M03);
                        eh2Var5.I = measureText32;
                        eh2Var5.I = w50.z(60.0f, eh2Var5.c, measureText32);
                        eh2Var5.x = new StaticLayout(M03, textPaint3, eh2Var5.I, alignment2, 1.0f, 0.0f, false);
                        imageReceiver.h0((eh2Var5.c / f4) - (an.M(40.0f) / f4), (an.M(12.0f) + eh2Var5.d) - (an.M(40.0f) / f4), an.M(40.0f), an.M(40.0f));
                        imageReceiver.p0((int) (an.M(40.0f) / f4));
                        eh2Var5.g0.d(an.M(28.0f), an.M(100.0f));
                        if (z2) {
                        }
                        float min22 = Math.min(f, rx1Var2.wa / an.M(110.0f));
                        if (rx1Var2.p8()) {
                        }
                        float f2322 = -(rx1Var2.C7(i5e.c) + rx1Var2.Y.getInputBubbleHeight() + rx1Var2.w.d() + an.M(10.0f));
                        canvas2.translate(Y12, f2322);
                        rx1Var2.ya.o0.c(getMeasuredWidth(), rx1Var2.q1.getBackgroundSizeY(), Y12, rx1Var2.u7(measuredHeight3 + f2322));
                        rx1Var2.ya.a(canvas2, rx1Var2.E0, min22, 1.0f - rx1Var2.Da);
                        canvas2.restore();
                        if (rx1Var2.Ca != null) {
                        }
                    } else {
                        canvas2 = canvas;
                        f11 = f17;
                        graVar = graVar2;
                    }
                } else {
                    canvas2 = canvas;
                    graVar = graVar2;
                    f = 1.0f;
                    f2 = 0.0f;
                    f11 = f17;
                }
                paint = paint2;
                RectF rectF22 = an.P;
                rectF22.set((int) (measuredWidth - (an.M(16.0f) * f10)), (int) (measuredHeight - (an.M(16.0f) * f10)), (int) ((an.M(16.0f) * f10) + measuredWidth), (int) ((an.M(16.0f) * f10) + measuredHeight));
                this.G3.rewind();
                Path.Direction direction2 = Path.Direction.CW;
                this.G3.addRoundRect(rectF22, an.M(16.0f) * f10, an.M(16.0f) * f10, direction2);
                canvas2.drawPath(this.G3, graVar.b(0.6f * f21 * f8, 1));
                i6 = (f9 > f2 ? 1 : (f9 == f2 ? 0 : -1));
                if (i6 == 0) {
                }
                rectF22.set((int) (measuredWidth - (an.M(16.0f) * f10)), (int) (measuredHeight - (an.M(16.0f) * f10)), (int) ((an.M(16.0f) * f10) + measuredWidth), (int) ((an.M(16.0f) * f10) + measuredHeight));
                this.G3.rewind();
                this.G3.addRoundRect(rectF22, an.M(16.0f) * f10, an.M(16.0f) * f10, direction2);
                canvas2.drawPath(this.G3, graVar.b(0.4f * f21, 1));
                if (i7 != 0) {
                }
                f12 = mt4Var3.a / f11;
                if (f12 != f2) {
                    float f222 = f12 + f;
                    float strokeWidth2 = paint.getStrokeWidth();
                    f13 = (f - f12) * strokeWidth2;
                    if (f13 != f2) {
                    }
                }
                int i82 = (int) (f21 * 255.0f);
                krd krdVar2 = this.r2;
                if (krdVar2 == null) {
                }
                if (drawable == null) {
                }
                drawable.setAlpha(i82);
                drawable.setBounds((int) (measuredWidth - ((drawable.getIntrinsicWidth() / 2) * f10)), (int) (measuredHeight - ((drawable.getIntrinsicHeight() / 2) * f10)), (int) (((drawable.getIntrinsicWidth() / 2) * f10) + measuredWidth), (int) (((drawable.getIntrinsicHeight() / 2) * f10) + measuredHeight));
                drawable.draw(canvas2);
                drawable.setAlpha(e38.d4);
                if (rx1Var2.wa != f2) {
                }
                eh2Var = rx1Var2.ya;
                if (eh2Var != null) {
                }
            }
        }
        canvas2 = canvas;
        f = 1.0f;
        f2 = 0.0f;
        f3 = 255.0f;
        f4 = 2.0f;
        i = 2;
        if (rx1Var2.wa != f2) {
        }
        eh2Var = rx1Var2.ya;
        if (eh2Var != null) {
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

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        yi9 yi9Var;
        a aVar;
        rx1 rx1Var = this.J3;
        fw1 fw1Var = rx1Var.D9;
        fw1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            an.r(fw1Var.f0);
            fw1Var.z = false;
        }
        if (!this.Z1 && ((yi9Var = rx1Var.Ga) == null || !yi9Var.a())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) rx1Var).actionBar;
            if (aVar.D() || rx1Var.m8()) {
                return onInterceptTouchEvent;
            }
            L1(motionEvent);
            if (onInterceptTouchEvent || rx1Var.H9) {
                return true;
            }
        }
        return false;
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        pt1 pt1Var;
        zv1 zv1Var;
        rx1 rx1Var = this.J3;
        if (rx1Var.Mb && rx1Var.Lb && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            rx1Var.ma = true;
            rx1Var.hd();
        }
        if (rx1Var.Mb && rx1Var.Lb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && rx1Var.H0 != null) {
            rx1Var.Mb = false;
            rx1Var.G0.G = false;
            vh7 vh7Var = (vh7) rx1Var.L6[0].get(rx1Var.Nb);
            int indexOf = vh7Var != null ? rx1Var.R6.indexOf(vh7Var) : -1;
            if (indexOf >= 0) {
                int i5 = rx1Var.H0.N + indexOf;
                int M = an.M(rx1Var.Qb ? 47.0f : 102.0f);
                int measuredHeight = ((getMeasuredHeight() - getPaddingBottom()) - ((int) rx1Var.Y9)) - M;
                int f7 = rx1Var.f7(vh7Var, false);
                st1 st1Var = rx1Var.G0;
                if (f7 <= measuredHeight) {
                    st1Var.h1(i5, 0, true);
                } else {
                    st1Var.h1(i5, Math.max(an.M(50.0f) + rx1Var.q7(vh7Var), M), false);
                }
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (rx1Var.Nb != 0 && (pt1Var = rx1Var.E0) != null && (zv1Var = rx1Var.H0) != null && !zv1Var.R && !pt1Var.Z1) {
            wf2 V6 = rx1Var.V6();
            int i6 = rx1Var.Ob;
            if (V6 == null) {
                if (i6 != Integer.MIN_VALUE) {
                    rx1Var.jb();
                }
            } else if (i6 != Integer.MIN_VALUE) {
                int top = V6.getTop() - i6;
                if (top != 0) {
                    rx1Var.E0.scrollBy(0, top);
                }
            } else if (rx1Var.E0.getPaddingTop() > 0 && !rx1Var.Mb) {
                rx1Var.Ob = V6.getTop();
            }
        }
        int i7 = this.k3;
        int i8 = i3 - i;
        if (i7 != i8) {
            if (i7 != 0) {
                rx1Var.P7(false);
            }
            this.k3 = i8;
        }
        int measuredHeight2 = getMeasuredHeight();
        if (this.I3 != measuredHeight2) {
            this.H3 = true;
            rt1 rt1Var = rx1Var.F0;
            if (rt1Var != null) {
                rt1Var.g();
            }
            rx1Var.x9.a();
            this.H3 = false;
            this.I3 = measuredHeight2;
        }
        rx1Var.o6 = false;
        fw1 fw1Var = rx1Var.D9;
        if (fw1Var != null && fw1Var.w()) {
            rx1Var.D9.v();
        }
        rx1Var.X7();
        rx1Var.r8();
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        eh2 eh2Var;
        rx1 rx1Var = this.J3;
        bp0 bp0Var = rx1Var.Ld;
        fw1 fw1Var = rx1Var.D9;
        fw1Var.getClass();
        final byte b = 3;
        final byte b2 = 0;
        final byte b3 = 1;
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            an.r(fw1Var.f0);
            fw1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            rx1Var.bb = true;
        }
        if (rx1Var.wa != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, rx1Var.wa / an.M(110.0f));
            final byte b4 = 2;
            if (motionEvent.getAction() != 1 || min != 1.0f || (eh2Var = rx1Var.ya) == null || eh2Var.V) {
                eh2 eh2Var2 = rx1Var.ya;
                if (eh2Var2 != null && eh2Var2.V) {
                    long currentTimeMillis = System.currentTimeMillis();
                    eh2 eh2Var3 = rx1Var.ya;
                    if (currentTimeMillis - eh2Var3.Y < 500 && eh2Var3.Q) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        rx1Var.za = animatorSet;
                        if (rx1Var.ya != null) {
                            bp0Var.a(false, true);
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(rx1Var.wa, an.M(111.0f));
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ot1
                            public final /* synthetic */ pt1 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b3;
                                pt1 pt1Var = this.b;
                                switch (b5) {
                                    case 0:
                                        rx1 rx1Var2 = pt1Var.J3;
                                        rx1Var2.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        rx1Var2.E0.invalidate();
                                        break;
                                    case 1:
                                        rx1 rx1Var3 = pt1Var.J3;
                                        rx1Var3.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        rx1Var3.E0.invalidate();
                                        break;
                                    case 2:
                                        rx1 rx1Var4 = pt1Var.J3;
                                        rx1Var4.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        rx1Var4.E0.invalidate();
                                        break;
                                    default:
                                        rx1 rx1Var5 = pt1Var.J3;
                                        rx1Var5.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        rx1Var5.E0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat.setDuration(400L);
                        ofFloat.setInterpolator(d93.f);
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(an.M(111.0f), 0.0f);
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ot1
                            public final /* synthetic */ pt1 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b4;
                                pt1 pt1Var = this.b;
                                switch (b5) {
                                    case 0:
                                        rx1 rx1Var2 = pt1Var.J3;
                                        rx1Var2.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        rx1Var2.E0.invalidate();
                                        break;
                                    case 1:
                                        rx1 rx1Var3 = pt1Var.J3;
                                        rx1Var3.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        rx1Var3.E0.invalidate();
                                        break;
                                    case 2:
                                        rx1 rx1Var4 = pt1Var.J3;
                                        rx1Var4.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        rx1Var4.E0.invalidate();
                                        break;
                                    default:
                                        rx1 rx1Var5 = pt1Var.J3;
                                        rx1Var5.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        rx1Var5.E0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat2.setStartDelay(600L);
                        ofFloat2.setDuration(250L);
                        ofFloat2.setInterpolator(ye2.V);
                        animatorSet.playSequentially(ofFloat, ofFloat2);
                        animatorSet.start();
                    }
                }
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(rx1Var.wa, 0.0f);
                rx1Var.za = ofFloat3;
                if (rx1Var.ya != null) {
                    bp0Var.a(false, true);
                }
                ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ot1
                    public final /* synthetic */ pt1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b;
                        pt1 pt1Var = this.b;
                        switch (b5) {
                            case 0:
                                rx1 rx1Var2 = pt1Var.J3;
                                rx1Var2.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                rx1Var2.E0.invalidate();
                                break;
                            case 1:
                                rx1 rx1Var3 = pt1Var.J3;
                                rx1Var3.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                rx1Var3.E0.invalidate();
                                break;
                            case 2:
                                rx1 rx1Var4 = pt1Var.J3;
                                rx1Var4.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                rx1Var4.E0.invalidate();
                                break;
                            default:
                                rx1 rx1Var5 = pt1Var.J3;
                                rx1Var5.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                rx1Var5.E0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat3.setDuration(250L);
                ofFloat3.setInterpolator(ye2.V);
                ofFloat3.start();
            } else if (eh2Var.O != 1.0f) {
                float f = rx1Var.wa;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, an.M(8.0f) + f);
                rx1Var.za = ofFloat4;
                ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ot1
                    public final /* synthetic */ pt1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        pt1 pt1Var = this.b;
                        switch (b5) {
                            case 0:
                                rx1 rx1Var2 = pt1Var.J3;
                                rx1Var2.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                rx1Var2.E0.invalidate();
                                break;
                            case 1:
                                rx1 rx1Var3 = pt1Var.J3;
                                rx1Var3.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                rx1Var3.E0.invalidate();
                                break;
                            case 2:
                                rx1 rx1Var4 = pt1Var.J3;
                                rx1Var4.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                rx1Var4.E0.invalidate();
                                break;
                            default:
                                rx1 rx1Var5 = pt1Var.J3;
                                rx1Var5.wa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                rx1Var5.E0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat4.setDuration(200L);
                d93 d93Var = d93.f;
                ofFloat4.setInterpolator(d93Var);
                ofFloat4.start();
                final eh2 eh2Var4 = rx1Var.ya;
                tq1 tq1Var = new tq1(this, (byte) 7);
                AnimatorSet animatorSet2 = eh2Var4.N;
                if (animatorSet2 != null) {
                    animatorSet2.removeAllListeners();
                    eh2Var4.N.cancel();
                }
                eh2Var4.c0 = tq1Var;
                eh2Var4.N = new AnimatorSet();
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(eh2Var4.O, 1.0f);
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ch2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        eh2 eh2Var5 = eh2Var4;
                        eh2Var5.getClass();
                        switch (b5) {
                            case 0:
                                eh2Var5.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                eh2Var5.X.invalidate();
                                pt1 pt1Var = eh2Var5.e0;
                                if (pt1Var != null) {
                                    pt1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                eh2Var5.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                pt1 pt1Var2 = eh2Var5.e0;
                                if (pt1Var2 != null) {
                                    pt1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(eh2Var4.P, 0.0f);
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ch2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b3;
                        eh2 eh2Var5 = eh2Var4;
                        eh2Var5.getClass();
                        switch (b5) {
                            case 0:
                                eh2Var5.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                eh2Var5.X.invalidate();
                                pt1 pt1Var = eh2Var5.e0;
                                if (pt1Var != null) {
                                    pt1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                eh2Var5.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                pt1 pt1Var2 = eh2Var5.e0;
                                if (pt1Var2 != null) {
                                    pt1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                eh2Var4.N.addListener(new k01(eh2Var4, (byte) 27));
                eh2Var4.N.playTogether(ofFloat5, ofFloat6);
                eh2Var4.N.setDuration(120L);
                eh2Var4.N.setInterpolator(d93Var);
                eh2Var4.N.start();
            } else {
                rx1Var.M4();
            }
        }
        if (!this.Z1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) rx1Var).actionBar;
            if (aVar.D() || rx1Var.m8()) {
                return onTouchEvent;
            }
            L1(motionEvent);
            if (rx1Var.L9 || rx1Var.H9 || onTouchEvent) {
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
        s3a y4;
        g8f g8fVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.J3.E9;
        if (view != null) {
            if ((view instanceof wf2) && (y4 = ((wf2) view).y4()) != null && (g8fVar = y4.j0) != null && y4.k0 && g8fVar.w && !g8fVar.E) {
                if (!g8fVar.x) {
                    return;
                }
                if (!g8fVar.y && (g8fVar.L & 3) != 1) {
                    return;
                }
            }
            L1(null);
        }
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.H3) {
            return;
        }
        by1 by1Var = this.J3.ad;
        if (by1Var.b != 0) {
            int childCount = by1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                by1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override // oo9
    public final void s1(View view, float f, float f2, boolean z) {
        qh7 currentMessagesGroup;
        super.s1(view, f, f2, z);
        if (view instanceof wf2) {
            wf2 wf2Var = (wf2) view;
            vh7 messageObject = wf2Var.getMessageObject();
            if (messageObject.U3() || messageObject.g3() || (currentMessagesGroup = wf2Var.getCurrentMessagesGroup()) == null) {
                return;
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (childAt != view && (childAt instanceof wf2)) {
                    wf2 wf2Var2 = (wf2) childAt;
                    if (wf2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                        wf2Var2.setPressed(z);
                    }
                }
            }
        }
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView
    public final void setItemAnimator(yo9 yo9Var) {
        if (this.Z1) {
            return;
        }
        super.setItemAnimator(yo9Var);
    }

    @Override // oo9, android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            rx1 rx1Var = this.J3;
            rx1Var.W7();
            rx1Var.Y7();
        }
    }
}
