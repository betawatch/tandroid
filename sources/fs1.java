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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fs1 extends zu1 {
    public final zxa A3;
    public final eo4 B3;
    public final zxa C3;
    public boolean D3;
    private Path E3;
    public boolean F3;
    public int G3;
    public final /* synthetic */ hw1 H3;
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
    public final eo4 x3;
    public final zxa y3;
    public final eo4 z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fs1(hw1 hw1Var, Context context, fw1 fw1Var) {
        super(hw1Var, context, fw1Var);
        this.H3 = hw1Var;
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
        eo4 eo4Var = new eo4(0.0f);
        this.x3 = eo4Var;
        zxa zxaVar = new zxa(eo4Var);
        zxaVar.h = 0.0f;
        zxaVar.g = 2000.0f;
        zxaVar.m = kq1.l(0.0f, 1500.0f, 1.0f);
        final byte b2 = 0;
        zxaVar.b(new av3(this) { // from class: es1
            public final /* synthetic */ fs1 b;

            {
                this.b = this;
            }

            @Override // av3
            public final void a(zxa zxaVar2, float f, float f2) {
                byte b3 = b2;
                fs1 fs1Var = this.b;
                switch (b3) {
                    case 0:
                        fs1Var.invalidate();
                        break;
                    case 1:
                        fs1Var.invalidate();
                        break;
                    default:
                        fs1Var.invalidate();
                        break;
                }
            }
        });
        this.y3 = zxaVar;
        eo4 eo4Var2 = new eo4(0.0f);
        this.z3 = eo4Var2;
        zxa zxaVar2 = new zxa(eo4Var2);
        zxaVar2.h = 0.0f;
        zxaVar2.m = kq1.l(0.0f, 400.0f, 0.5f);
        zxaVar2.b(new av3(this) { // from class: es1
            public final /* synthetic */ fs1 b;

            {
                this.b = this;
            }

            @Override // av3
            public final void a(zxa zxaVar22, float f, float f2) {
                byte b3 = b;
                fs1 fs1Var = this.b;
                switch (b3) {
                    case 0:
                        fs1Var.invalidate();
                        break;
                    case 1:
                        fs1Var.invalidate();
                        break;
                    default:
                        fs1Var.invalidate();
                        break;
                }
            }
        });
        this.A3 = zxaVar2;
        eo4 eo4Var3 = new eo4(0.0f);
        this.B3 = eo4Var3;
        zxa zxaVar3 = new zxa(eo4Var3);
        zxaVar3.h = 0.0f;
        zxaVar3.m = kq1.l(0.0f, 200.0f, 1.0f);
        final byte b3 = 2;
        zxaVar3.b(new av3(this) { // from class: es1
            public final /* synthetic */ fs1 b;

            {
                this.b = this;
            }

            @Override // av3
            public final void a(zxa zxaVar22, float f, float f2) {
                byte b32 = b3;
                fs1 fs1Var = this.b;
                switch (b32) {
                    case 0:
                        fs1Var.invalidate();
                        break;
                    case 1:
                        fs1Var.invalidate();
                        break;
                    default:
                        fs1Var.invalidate();
                        break;
                }
            }
        });
        this.C3 = zxaVar3;
        this.E3 = new Path();
        this.G3 = 0;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(am.M(2.0f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(am.M(2.0f));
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
        hw1 hw1Var;
        float f2;
        int i3;
        float f3;
        int i4;
        x97 x97Var;
        int i5;
        ArrayList arrayList;
        w97 w97Var;
        boolean z;
        int i6;
        x97 currentMessagesGroup;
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
        fs1 fs1Var = this;
        Canvas canvas2 = canvas;
        int childCount = fs1Var.getChildCount();
        x97 x97Var2 = null;
        int i17 = 0;
        while (true) {
            i = 8;
            i2 = 2;
            f = 0.0f;
            hw1Var = fs1Var.H3;
            if (i17 >= childCount) {
                f2 = 1.0f;
                break;
            }
            View childAt = fs1Var.getChildAt(i17);
            f2 = 1.0f;
            if (childAt.getVisibility() != 4 && childAt.getVisibility() != 8 && !hw1Var.Ya(childAt, rectF)) {
                if (childAt instanceof be2) {
                    canvas2.save();
                    canvas2.translate(childAt.getX(), childAt.getY());
                    ((be2) childAt).a(canvas2);
                    canvas2.restore();
                } else if (hw1Var.D0.n && (childAt instanceof nr0)) {
                    float measuredHeight3 = ((((fs1Var.getMeasuredHeight() - hw1Var.R9) - hw1Var.eb) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + hw1Var.R9;
                    if (!((nr0) childAt).J && !hw1Var.A0.W1) {
                        if (childAt.getTop() > measuredHeight3) {
                            childAt.setTranslationY(measuredHeight3 - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else if (childAt instanceof mjc) {
                    float measuredHeight4 = ((((fs1Var.getMeasuredHeight() - hw1Var.R9) - hw1Var.eb) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + hw1Var.R9;
                    if (!((mjc) childAt).P && !hw1Var.A0.W1) {
                        if (childAt.getTop() > measuredHeight4) {
                            childAt.setTranslationY(measuredHeight4 - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else {
                    if (childAt instanceof td2) {
                        td2 td2Var = (td2) childAt;
                        x97 currentMessagesGroup2 = td2Var.getCurrentMessagesGroup();
                        if (currentMessagesGroup2 == null || currentMessagesGroup2 != x97Var2) {
                            u97 currentPosition = td2Var.getCurrentPosition();
                            t87 backgroundDrawable = td2Var.getBackgroundDrawable();
                            if ((backgroundDrawable.f || td2Var.C2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                                boolean z3 = td2Var.z6;
                                ewb ewbVar = fs1Var.o2;
                                z2 = true;
                                if (z3 || td2Var.A6) {
                                    i14 = i17;
                                    if (currentPosition == null) {
                                        Paint c1 = fs1Var.c1("paintChatMessageBackgroundSelected");
                                        fw1 fw1Var = hw1Var.Ha;
                                        if ((fw1Var == null || !fw1Var.q) && c1 != null) {
                                            if (hw1Var.Y7()) {
                                                measuredHeight = hw1Var.A0.getTop();
                                            } else {
                                                aVar = ((e) hw1Var).actionBar;
                                                measuredHeight = aVar.getMeasuredHeight();
                                            }
                                            float backgroundTranslationY = measuredHeight - hw1Var.m1.getBackgroundTranslationY();
                                            int backgroundSizeY = hw1Var.m1.getBackgroundSizeY();
                                            fw1 fw1Var2 = hw1Var.Ha;
                                            if (fw1Var2 != null) {
                                                fw1Var2.c(td2Var.getX(), backgroundTranslationY, fs1Var.getMeasuredWidth(), backgroundSizeY);
                                            } else {
                                                jwb.q(td2Var.getX(), backgroundTranslationY, fs1Var.getMeasuredWidth(), backgroundSizeY);
                                            }
                                        } else {
                                            c1 = jwb.a2;
                                            c1.setColor(jwb.w0(jwb.yd, ewbVar));
                                        }
                                        Paint paint = c1;
                                        canvas2.save();
                                        canvas2.translate(0.0f, td2Var.getTranslationY());
                                        int alpha = paint.getAlpha();
                                        paint.setAlpha((int) (td2Var.getAlpha() * td2Var.getHighlightAlpha() * alpha));
                                        canvas2.drawRect(0.0f, td2Var.getTop(), fs1Var.getMeasuredWidth(), td2Var.getBottom(), paint);
                                        paint.setAlpha(alpha);
                                        canvas2.restore();
                                    }
                                } else {
                                    int y = (int) td2Var.getY();
                                    canvas2.save();
                                    if (currentPosition == null) {
                                        i15 = td2Var.getMeasuredHeight();
                                        i14 = i17;
                                    } else {
                                        int measuredHeight5 = td2Var.getMeasuredHeight() + y;
                                        long j = 0;
                                        float f4 = 0.0f;
                                        int i18 = 0;
                                        while (i18 < childCount) {
                                            View childAt2 = fs1Var.getChildAt(i18);
                                            int i19 = i17;
                                            if (childAt2 instanceof td2) {
                                                td2 td2Var2 = (td2) childAt2;
                                                if (td2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                                    t87 backgroundDrawable2 = td2Var2.getBackgroundDrawable();
                                                    i16 = i18;
                                                    y = Math.min(y, (int) td2Var2.getY());
                                                    measuredHeight5 = Math.max(measuredHeight5, td2Var2.getMeasuredHeight() + ((int) td2Var2.getY()));
                                                    long j2 = backgroundDrawable2.l;
                                                    if (j2 > j) {
                                                        j = j2;
                                                        f = td2Var2.getX() + backgroundDrawable2.h;
                                                        f4 = td2Var2.getY() + backgroundDrawable2.i;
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
                                    canvas2.clipRect(0, y, fs1Var.getMeasuredWidth(), i20);
                                    Paint c12 = fs1Var.c1("paintChatMessageBackgroundSelected");
                                    fw1 fw1Var3 = hw1Var.Ha;
                                    if (fw1Var3 == null || fw1Var3.q || c12 == null) {
                                        backgroundDrawable.b = null;
                                        backgroundDrawable.a.setColor(jwb.w0(jwb.yd, ewbVar));
                                    } else {
                                        backgroundDrawable.b = c12;
                                        if (hw1Var.Y7()) {
                                            measuredHeight2 = hw1Var.A0.getTop();
                                        } else {
                                            aVar2 = ((e) hw1Var).actionBar;
                                            measuredHeight2 = aVar2.getMeasuredHeight();
                                        }
                                        float backgroundTranslationY2 = measuredHeight2 - hw1Var.m1.getBackgroundTranslationY();
                                        int backgroundSizeY2 = hw1Var.m1.getBackgroundSizeY();
                                        fw1 fw1Var4 = hw1Var.Ha;
                                        if (fw1Var4 != null) {
                                            fw1Var4.c(td2Var.getX(), backgroundTranslationY2, fs1Var.getMeasuredWidth(), backgroundSizeY2);
                                        } else {
                                            jwb.q(td2Var.getX(), backgroundTranslationY2, fs1Var.getMeasuredWidth(), backgroundSizeY2);
                                        }
                                    }
                                    backgroundDrawable.setBounds(0, y, fs1Var.getMeasuredWidth(), i20);
                                    backgroundDrawable.draw(canvas2);
                                    canvas2.restore();
                                }
                            } else {
                                i14 = i17;
                                z2 = true;
                            }
                            x97Var2 = currentMessagesGroup2;
                        } else {
                            i14 = i17;
                            z2 = true;
                        }
                        if (hw1Var.b9 != td2Var && currentMessagesGroup2 == null && td2Var.M0()) {
                            canvas2.save();
                            canvas2.translate(td2Var.getX(), td2Var.getY() + td2Var.getPaddingTop());
                            if (td2Var.getScaleX() != 1.0f) {
                                canvas2.scale(td2Var.getScaleX(), td2Var.getScaleY(), td2Var.getPivotX(), td2Var.getHeight() >> 1);
                            }
                            td2Var.N0(canvas2, z2, false);
                            canvas2.restore();
                        }
                    } else {
                        i14 = i17;
                        if (childAt instanceof mm1) {
                            mm1 mm1Var = (mm1) childAt;
                            if (mm1Var.Q()) {
                                canvas2.save();
                                canvas2.translate(mm1Var.getX(), mm1Var.getY() + mm1Var.getPaddingTop());
                                canvas2.scale(mm1Var.getScaleX(), mm1Var.getScaleY(), mm1Var.getMeasuredWidth() / 2.0f, mm1Var.getMeasuredHeight() / 2.0f);
                                canvas2.translate(hw1Var.o7() / 2.0f, 0.0f);
                                mm1Var.E(canvas2, true);
                                mm1Var.H(canvas2, true);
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
        View view = hw1Var.b9;
        x97 currentMessagesGroup3 = view instanceof td2 ? ((td2) view).getCurrentMessagesGroup() : null;
        int i21 = 0;
        while (i21 < 3) {
            ArrayList arrayList2 = fs1Var.m3;
            arrayList2.clear();
            if (i21 != i2 || hw1Var.A0.W1) {
                int i22 = 0;
                while (i22 < childCount) {
                    View childAt3 = hw1Var.A0.getChildAt(i22);
                    if (childAt3 instanceof td2) {
                        td2 td2Var3 = (td2) childAt3;
                        if (childAt3.getY() <= hw1Var.A0.getHeight() && childAt3.getY() + childAt3.getHeight() >= f && td2Var3.getVisibility() != i && (currentMessagesGroup = td2Var3.getCurrentMessagesGroup()) != null) {
                            w97 w97Var2 = currentMessagesGroup.m;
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
                            if ((i21 != i7 || w97Var2.i) && ((i21 != 0 || !td2Var3.getMessageObject().Z) && (i21 != 1 || td2Var3.getMessageObject().Z))) {
                                boolean z4 = td2Var3.Oa;
                                if (i21 == i2) {
                                    if (!z4) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                        w97Var2.a = 0;
                                        w97Var2.b = 0;
                                        w97Var2.c = 0;
                                        w97Var2.d = 0;
                                        w97Var2.l = false;
                                        w97Var2.k = false;
                                        w97Var2.m = td2Var3;
                                        arrayList2.add(currentMessagesGroup);
                                    }
                                    w97Var2.k = td2Var3.N2();
                                    w97Var2.l = td2Var3.M2();
                                    backgroundDrawableLeft = td2Var3.getBackgroundDrawableLeft() + td2Var3.getLeft();
                                    backgroundDrawableRight = td2Var3.getBackgroundDrawableRight() + td2Var3.getLeft();
                                    int backgroundDrawableTop = td2Var3.getBackgroundDrawableTop() + td2Var3.getPaddingTop() + td2Var3.getTop();
                                    int backgroundDrawableBottom = td2Var3.getBackgroundDrawableBottom() + td2Var3.getPaddingTop() + td2Var3.getTop();
                                    if ((td2Var3.getCurrentPosition().l & 4) == 0) {
                                        backgroundDrawableTop -= am.M(10.0f);
                                    }
                                    i8 = backgroundDrawableTop;
                                    if ((td2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = am.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    i9 = backgroundDrawableBottom;
                                    if (td2Var3.Oa) {
                                        w97Var2.m = td2Var3;
                                    }
                                    i10 = w97Var2.b;
                                    if (i10 != 0 || i8 < i10) {
                                        w97Var2.b = i8;
                                    }
                                    i11 = w97Var2.d;
                                    if (i11 != 0 || i9 > i11) {
                                        w97Var2.d = i9;
                                    }
                                    i12 = w97Var2.a;
                                    if (i12 != 0 || backgroundDrawableLeft < i12) {
                                        w97Var2.a = backgroundDrawableLeft;
                                    }
                                    i13 = w97Var2.c;
                                    if (i13 != 0 || backgroundDrawableRight > i13) {
                                        w97Var2.c = backgroundDrawableRight;
                                    }
                                } else {
                                    if (z4) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                    }
                                    w97Var2.k = td2Var3.N2();
                                    w97Var2.l = td2Var3.M2();
                                    backgroundDrawableLeft = td2Var3.getBackgroundDrawableLeft() + td2Var3.getLeft();
                                    backgroundDrawableRight = td2Var3.getBackgroundDrawableRight() + td2Var3.getLeft();
                                    int backgroundDrawableTop2 = td2Var3.getBackgroundDrawableTop() + td2Var3.getPaddingTop() + td2Var3.getTop();
                                    int backgroundDrawableBottom2 = td2Var3.getBackgroundDrawableBottom() + td2Var3.getPaddingTop() + td2Var3.getTop();
                                    if ((td2Var3.getCurrentPosition().l & 4) == 0) {
                                    }
                                    i8 = backgroundDrawableTop2;
                                    if ((td2Var3.getCurrentPosition().l & 8) == 0) {
                                    }
                                    i9 = backgroundDrawableBottom2;
                                    if (td2Var3.Oa) {
                                    }
                                    i10 = w97Var2.b;
                                    if (i10 != 0) {
                                    }
                                    w97Var2.b = i8;
                                    i11 = w97Var2.d;
                                    if (i11 != 0) {
                                    }
                                    w97Var2.d = i9;
                                    i12 = w97Var2.a;
                                    if (i12 != 0) {
                                    }
                                    w97Var2.a = backgroundDrawableLeft;
                                    i13 = w97Var2.c;
                                    if (i13 != 0) {
                                    }
                                    w97Var2.c = backgroundDrawableRight;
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
                    x97 x97Var3 = (x97) arrayList2.get(i23);
                    w97 w97Var3 = x97Var3.m;
                    ArrayList arrayList3 = x97Var3.d;
                    float W1 = w97Var3.m.W1(true);
                    float f5 = w97Var3.a + W1 + w97Var3.e;
                    float f6 = w97Var3.b + w97Var3.f;
                    float f7 = w97Var3.g + w97Var3.c + W1;
                    float f8 = w97Var3.d + w97Var3.h;
                    if (!w97Var3.j) {
                        f6 += w97Var3.m.getTranslationY();
                        f8 += w97Var3.m.getTranslationY();
                    }
                    float f9 = f6;
                    if (f8 > am.M(20.0f) + hw1Var.A0.getMeasuredHeight()) {
                        f8 = am.M(20.0f) + hw1Var.A0.getMeasuredHeight();
                    }
                    boolean z5 = (w97Var3.m.getScaleX() == f2 && w97Var3.m.getScaleY() == f2) ? false : true;
                    if (z5) {
                        canvas2.save();
                        x97Var = x97Var3;
                        i5 = i21;
                        arrayList = arrayList2;
                        canvas2.scale(w97Var3.m.getScaleX(), w97Var3.m.getScaleY(), kq1.y(f7, f5, 2.0f, f5), kq1.y(f8, f9, 2.0f, f9));
                    } else {
                        x97Var = x97Var3;
                        i5 = i21;
                        arrayList = arrayList2;
                    }
                    int size = arrayList3.size();
                    int i24 = 0;
                    while (true) {
                        if (i24 >= size) {
                            w97Var = w97Var3;
                            z = true;
                            break;
                        }
                        ca7 ca7Var = (ca7) arrayList3.get(i24);
                        w97Var = w97Var3;
                        if (hw1Var.o6[ca7.B0(ca7Var.k) == hw1Var.l6 ? (char) 0 : (char) 1].indexOfKey(ca7Var.f1()) < 0) {
                            z = false;
                            break;
                        } else {
                            i24++;
                            w97Var3 = w97Var;
                        }
                    }
                    float f10 = f8;
                    hw1 hw1Var2 = hw1Var;
                    boolean z6 = z;
                    x97 x97Var4 = x97Var;
                    w97Var.m.L0(canvas, (int) f5, (int) f9, (int) f7, (int) f8, w97Var.k, w97Var.l, z6, 0);
                    if (x97Var4 != currentMessagesGroup3) {
                        w97Var.m = null;
                    }
                    w97Var.o = x97Var4.c;
                    if (z5) {
                        canvas.restore();
                        for (int i25 = 0; i25 < childCount; i25++) {
                            View childAt4 = hw1Var2.A0.getChildAt(i25);
                            if (childAt4 instanceof td2) {
                                td2 td2Var4 = (td2) childAt4;
                                if (td2Var4.getCurrentMessagesGroup() == x97Var4) {
                                    int left = td2Var4.getLeft();
                                    int top = td2Var4.getTop();
                                    childAt4.setPivotX(((f7 - f5) / 2.0f) + (f5 - left));
                                    childAt4.setPivotY(((f10 - f9) / 2.0f) + (f9 - top));
                                }
                            }
                        }
                    }
                    i23++;
                    canvas2 = canvas;
                    hw1Var = hw1Var2;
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
            hw1Var = hw1Var;
            i = i3;
            f = f3;
            i2 = i4;
            i21++;
            fs1Var = this;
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
        hw1 hw1Var = this.H3;
        boolean z = 1;
        boolean z2 = false;
        if (size > 0) {
            for (int i = 0; i < size; i++) {
                td2 td2Var = (td2) arrayList3.get(i);
                if (!hw1Var.Ya(td2Var, rectF)) {
                    canvas.save();
                    canvas.translate(td2Var.W1(false) + td2Var.getLeft(), td2Var.getY() + td2Var.getPaddingTop());
                    td2Var.B1(td2Var.a() ? td2Var.getAlpha() : 1.0f, canvas, true);
                    canvas.restore();
                }
            }
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.j3;
        int size2 = arrayList4.size();
        if (size2 > 0) {
            for (int i2 = 0; i2 < size2; i2++) {
                td2 td2Var2 = (td2) arrayList4.get(i2);
                if (!hw1Var.Ya(td2Var2, rectF)) {
                    float W1 = td2Var2.W1(false) + td2Var2.getLeft();
                    float y = td2Var2.getY() + td2Var2.getPaddingTop();
                    float alpha = td2Var2.a() ? td2Var2.getAlpha() : 1.0f;
                    canvas.save();
                    canvas.translate(W1, y);
                    td2Var2.setInvalidatesParent(true);
                    td2Var2.i1(canvas, alpha);
                    td2Var2.setInvalidatesParent(false);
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
                td2 td2Var3 = (td2) arrayList5.get(i3);
                if (hw1Var.Ya(td2Var3, rectF)) {
                    arrayList2 = arrayList5;
                } else {
                    boolean z3 = (td2Var3.getCurrentPosition() == null || (td2Var3.getCurrentPosition().l & z) != 0) ? z2 : z;
                    float alpha2 = td2Var3.a() ? td2Var3.getAlpha() : 1.0f;
                    float W12 = td2Var3.W1(z2) + td2Var3.getLeft();
                    float y2 = td2Var3.getY() + td2Var3.getPaddingTop();
                    canvas.save();
                    x97 currentMessagesGroup = td2Var3.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        w97 w97Var = currentMessagesGroup.m;
                        if (w97Var.j) {
                            float W13 = td2Var3.W1(z);
                            float f2 = w97Var.a + W13 + w97Var.e;
                            arrayList2 = arrayList5;
                            float f3 = w97Var.b + w97Var.f;
                            float f4 = w97Var.c + W13 + w97Var.g;
                            float f5 = w97Var.d + w97Var.h;
                            if (!w97Var.j) {
                                f3 += td2Var3.getTranslationY();
                                f5 += td2Var3.getTranslationY();
                            }
                            canvas.clipRect(f2 + am.M(8.0f), f3 + am.M(8.0f), f4 - am.M(8.0f), f5 - am.M(8.0f));
                            if (td2Var3.getTransitionParams().w0) {
                                canvas.translate(W12, y2);
                                td2Var3.setInvalidatesParent(true);
                                td2Var3.R0(alpha2, canvas, z3);
                                td2Var3.setInvalidatesParent(false);
                            }
                            canvas.restore();
                        }
                    }
                    arrayList2 = arrayList5;
                    if (td2Var3.getTransitionParams().w0) {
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
                td2 td2Var4 = (td2) arrayList6.get(i4);
                if (hw1Var.Ya(td2Var4, rectF)) {
                    arrayList = arrayList6;
                } else {
                    boolean z4 = td2Var4.getCurrentPosition() != null && (td2Var4.getCurrentPosition().l & 1) == 0;
                    float alpha3 = td2Var4.a() ? td2Var4.getAlpha() : 1.0f;
                    float W14 = td2Var4.W1(false) + td2Var4.getLeft();
                    float y3 = td2Var4.getY() + td2Var4.getPaddingTop();
                    canvas.save();
                    x97 currentMessagesGroup2 = td2Var4.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 != null) {
                        w97 w97Var2 = currentMessagesGroup2.m;
                        if (w97Var2.j) {
                            float W15 = td2Var4.W1(true);
                            float f6 = w97Var2.a + W15 + w97Var2.e;
                            float f7 = w97Var2.b + w97Var2.f;
                            float f8 = w97Var2.c + W15 + w97Var2.g;
                            arrayList = arrayList6;
                            float f9 = w97Var2.d + w97Var2.h;
                            if (!w97Var2.j) {
                                f7 += td2Var4.getTranslationY();
                                f9 += td2Var4.getTranslationY();
                            }
                            canvas.clipRect(f6 + am.M(f), f7 + am.M(f), f8 - am.M(f), f9 - am.M(f));
                            if (!z4 && td2Var4.getTransitionParams().w0) {
                                canvas.translate(W14, y3);
                                td2Var4.setInvalidatesParent(true);
                                td2Var4.r1(canvas, alpha3, null);
                                td2Var4.W0(canvas, alpha3);
                                td2Var4.setInvalidatesParent(false);
                            }
                            canvas.restore();
                        }
                    }
                    arrayList = arrayList6;
                    if (!z4) {
                        canvas.translate(W14, y3);
                        td2Var4.setInvalidatesParent(true);
                        td2Var4.r1(canvas, alpha3, null);
                        td2Var4.W0(canvas, alpha3);
                        td2Var4.setInvalidatesParent(false);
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
        hw1 hw1Var = this.H3;
        if (!z || (velocityTracker = hw1Var.D9) == null) {
            f = 0.0f;
        } else {
            velocityTracker.computeCurrentVelocity(1000);
            f = hw1Var.D9.getXVelocity();
        }
        VelocityTracker velocityTracker2 = hw1Var.D9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            hw1Var.D9 = null;
        }
        hw1Var.A9 = false;
        hw1Var.C0.R = true;
        s8c s8cVar = hw1Var.n0;
        if (s8cVar != null) {
            s8cVar.settle(f);
        }
    }

    public final void J1(MotionEvent motionEvent) {
        TLRPC.Chat chat;
        x97 U6;
        ca7 ca7Var;
        boolean z;
        ArrayList arrayList;
        TLRPC.Chat chat2;
        boolean z2;
        hw1 hw1Var = this.H3;
        if (motionEvent != null) {
            hw1Var.R4 = true;
        }
        if (hw1Var.l8() && hw1Var.x9 == null) {
            if (motionEvent == null) {
                if (hw1Var.A9) {
                    I1(false);
                }
                hw1Var.z9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) hw1Var).inPreviewMode;
                    boolean z3 = (z2 || hw1Var.B7() || motionEvent.getX() < ((float) getMeasuredWidth()) * 0.55f) ? false : true;
                    hw1Var.z9 = z3;
                    if (z3) {
                        hw1Var.A9 = false;
                        hw1Var.B9 = motionEvent.getX();
                        hw1Var.C9 = motionEvent.getY();
                        VelocityTracker velocityTracker = hw1Var.D9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        hw1Var.D9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                    hw1Var.A9 = false;
                } else if (hw1Var.z9 || hw1Var.A9) {
                    if (actionMasked != 2) {
                        if (actionMasked == 1 || actionMasked == 3) {
                            if (hw1Var.A9) {
                                VelocityTracker velocityTracker2 = hw1Var.D9;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.addMovement(motionEvent);
                                }
                                I1(actionMasked == 1);
                            }
                            hw1Var.z9 = false;
                            return;
                        }
                        return;
                    }
                    VelocityTracker velocityTracker3 = hw1Var.D9;
                    if (velocityTracker3 != null) {
                        velocityTracker3.addMovement(motionEvent);
                    }
                    float x = motionEvent.getX() - hw1Var.B9;
                    float abs = Math.abs(motionEvent.getY() - hw1Var.C9);
                    if (!hw1Var.z9 || hw1Var.A9 || getScrollState() != 0 || x > (-am.c1(true, 0.4f)) || Math.abs(x) / 3.0f <= abs || hw1Var.D6() == null) {
                        if (hw1Var.A9) {
                            hw1Var.n0.setProgress((-(motionEvent.getX() - hw1Var.B9)) / hw1Var.n0.getContentWidth());
                            return;
                        }
                        return;
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    super.onInterceptTouchEvent(obtain2);
                    obtain2.recycle();
                    hw1Var.C0.R = false;
                    hw1Var.z9 = false;
                    hw1Var.A9 = true;
                    hw1Var.B9 = motionEvent.getX();
                    s8c s8cVar = hw1Var.n0;
                    ValueAnimator valueAnimator = s8cVar.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        s8cVar.K = null;
                    }
                    am.w1(hw1Var.m1);
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        return;
                    }
                    return;
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !hw1Var.E9 && !hw1Var.y9 && hw1Var.x9 == null) {
            z = ((e) hw1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof td2)) {
                    if (!(pressedChildView instanceof mm1)) {
                        return;
                    }
                    mm1 mm1Var = (mm1) pressedChildView;
                    float x2 = motionEvent.getX() - pressedChildView.getX();
                    float y = motionEvent.getY() - pressedChildView.getY();
                    if (!mm1Var.S()) {
                        return;
                    }
                    kxc kxcVar = mm1Var.I0;
                    float f = (x2 - mm1Var.K0) - (mm1Var.j0 / 2.0f);
                    float paddingTop = (y - mm1Var.L0) - mm1Var.getPaddingTop();
                    jxc jxcVar = kxcVar.m;
                    if (jxcVar != null && jxcVar.n && kxcVar.w.contains((int) f, (int) paddingTop)) {
                        return;
                    }
                }
                if (hw1Var.x9 != null) {
                    hw1Var.Dc(0.0f);
                }
                hw1Var.x9 = pressedChildView;
                ca7 q7 = hw1Var.q7();
                boolean P4 = hw1Var.P4(q7);
                int i = hw1Var.g4;
                if ((i != 0 && i != 5 && i != 8 && (i != 3 || hw1Var.s4 != hw1Var.getUserConfig().e())) || (((arrayList = hw1Var.p4) != null && arrayList.contains(q7)) || ((hw1Var.a7(q7) == 1 && (ca7.B0(q7.k) == hw1Var.d7 || q7.o5())) || ((hw1Var.h == null && q7.f1() < 0) || (((chat2 = hw1Var.e) != null && ve2.c0(chat2) && !P4) || hw1Var.B7() || (ca7.d3(q7.k) && q7.O3())))))) {
                    hw1Var.Dc(0.0f);
                    hw1Var.x9 = null;
                    return;
                } else {
                    this.p3 = motionEvent.getPointerId(0);
                    hw1Var.y9 = true;
                    this.n3 = (int) motionEvent.getX();
                    this.o3 = (int) motionEvent.getY();
                    return;
                }
            }
        }
        if (hw1Var.x9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.p3) {
            int max = Math.max(am.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.n3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.o3);
            if (getScrollState() == 0 && hw1Var.y9 && !hw1Var.E9 && max <= (-am.c1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                hw1Var.x9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                hw1Var.C0.R = false;
                hw1Var.y9 = false;
                hw1Var.E9 = true;
                this.n3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            }
            if (hw1Var.E9) {
                if (Math.abs(max) < am.M(50.0f)) {
                    this.t3 = false;
                } else if (!this.t3) {
                    try {
                        performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    this.t3 = true;
                }
                float f2 = max;
                hw1Var.Dc(f2);
                ca7 q72 = hw1Var.q7();
                if (q72 != null && (q72.h4() || ca7.L4(q72.k))) {
                    hw1Var.yd(false, false);
                }
                View view = hw1Var.x9;
                if (view instanceof td2) {
                    K1((td2) view, f2);
                }
                invalidate();
                return;
            }
            return;
        }
        if (hw1Var.x9 != null) {
            if (motionEvent != null) {
                if (motionEvent.getPointerId(0) != this.p3) {
                    return;
                }
                if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1 && motionEvent.getAction() != 6) {
                    return;
                }
            }
            if (motionEvent != null && motionEvent.getAction() != 3) {
                View view2 = hw1Var.x9;
                if (Math.abs(view2 instanceof td2 ? ((td2) view2).W1(false) : view2 instanceof mm1 ? ((mm1) view2).getWalletSlidingOffset() : 0.0f) >= am.M(50.0f)) {
                    ca7 q73 = hw1Var.q7();
                    boolean P42 = hw1Var.P4(q73);
                    at1 at1Var = hw1Var.d1;
                    if ((at1Var == null || at1Var.getVisibility() != 0 || ((hw1Var.X0 && P42) || q73.X1)) && ((chat = hw1Var.e) == null || ((!ve2.r0(chat) || hw1Var.k8()) && ((!ve2.T(hw1Var.e) || ve2.w(5, hw1Var.e) || hw1Var.e.megagroup) && ve2.n(hw1Var.e))))) {
                        hw1Var.fc(hw1Var.q7());
                    } else {
                        if (q73.d1() != 0 && (U6 = hw1Var.U6(q73.d1())) != null && (ca7Var = U6.h) != null) {
                            q73 = ca7Var;
                        }
                        hw1Var.F5 = q73;
                        Bundle j = ah4.j(3, "onlySelect", "dialogsType", true);
                        j.putBoolean("quote", true);
                        j.putBoolean("reply_to", true);
                        hw1Var.Xa(j, q73);
                        j.putInt("messagesCount", 1);
                        j.putBoolean("canSelectTopics", true);
                        am3 am3Var = new am3(j);
                        am3Var.E2 = hw1Var;
                        hw1Var.presentFragment(am3Var);
                    }
                }
            }
            View view3 = hw1Var.x9;
            float slidingOffsetX = view3 instanceof td2 ? ((td2) view3).getSlidingOffsetX() : view3 instanceof mm1 ? ((mm1) view3).getWalletSlidingOffset() : 0.0f;
            this.s3 = slidingOffsetX;
            if (slidingOffsetX == 0.0f) {
                hw1Var.x9 = null;
            }
            this.q3 = System.currentTimeMillis();
            this.r3 = 0.0f;
            invalidate();
            hw1Var.y9 = false;
            hw1Var.E9 = false;
            hw1Var.C0.R = true;
        }
    }

    @Override // ye9
    public final boolean K0(View view) {
        return (view.getVisibility() == 4 || view.getVisibility() == 8) ? false : true;
    }

    public final void K1(td2 td2Var, float f) {
        x97 currentMessagesGroup = td2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != td2Var && (childAt instanceof td2)) {
                td2 td2Var2 = (td2) childAt;
                if (td2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    td2Var2.setSlidingOffset(f);
                    td2Var2.invalidate();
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

    @Override // ye9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        hw1 hw1Var = this.H3;
        hw1Var.L8 = null;
        canvas.save();
        this.F1.setEmpty();
        if (hw1Var.qa != 0.0f) {
            int save = canvas.save();
            float measuredHeight = (-hw1Var.qa) - (hw1Var.xa != 0.0f ? (hw1Var.A0.getMeasuredHeight() - hw1Var.qa) * hw1Var.xa : 0.0f);
            hw1Var.cb = measuredHeight;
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
        throw new UnsupportedOperationException("Method not decompiled: fs1.draw(android.graphics.Canvas):void");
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
    /* JADX WARN: Type inference failed for: r0v45, types: [bq5] */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v53, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v54, types: [bq5] */
    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        td2 td2Var;
        boolean z;
        mm1 mm1Var;
        td2 td2Var2;
        int i;
        int i2;
        x97 x97Var;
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
        x97 x97Var2;
        ?? r0;
        int b2;
        int i3;
        float x;
        float y;
        byte b3;
        ca7 ca7Var;
        hw1 hw1Var = this.H3;
        if (hw1Var.h8()) {
            invalidate();
        }
        boolean z8 = view == hw1Var.b9;
        if (view instanceof td2) {
            td2Var = (td2) view;
            z = td2Var.xb.x0;
        } else {
            td2Var = null;
            z = false;
        }
        if (((view.getY() > getMeasuredHeight() || view.getY() + view.getMeasuredHeight() < 0.0f) && !z) || view.getVisibility() == 4 || view.getVisibility() == 8) {
            z8 = true;
        }
        if (view instanceof td2) {
            td2Var2 = (td2) view;
            if (hw1Var.F6.contains(td2Var2)) {
                z8 = true;
            }
            u97 currentPosition = td2Var2.getCurrentPosition();
            x97Var = td2Var2.getCurrentMessagesGroup();
            if (currentPosition != null) {
                int i4 = currentPosition.e;
                int i5 = currentPosition.i;
                if (i4 != i5 && i5 == 1000 && currentPosition.m == null && x97Var.b) {
                    i = td2Var2.getBackgroundDrawableLeft();
                    i2 = 0;
                    b3 = td2Var2.L1;
                    if (b3 != 7) {
                    }
                    hw1Var.L8 = td2Var2;
                    if (!z8) {
                    }
                    if (z8) {
                    }
                    mm1Var = null;
                } else if (currentPosition.m != null) {
                    i2 = view.getBottom() - am.M((td2Var2.M2() ? 1 : 0) + 1);
                    i = 0;
                    b3 = td2Var2.L1;
                    if ((b3 != 7 || b3 == 4) && (ca7Var = td2Var2.S5) != null && ca7Var.D != 5 && MediaController.y().I(td2Var2.S5)) {
                        hw1Var.L8 = td2Var2;
                    }
                    if (!z8) {
                        View view2 = hw1Var.b9;
                        if (view2 instanceof td2) {
                            td2 td2Var3 = (td2) view2;
                            if (td2Var3.getCurrentMessagesGroup() != null && td2Var3.getCurrentMessagesGroup() == x97Var) {
                                z8 = true;
                            }
                        }
                    }
                    if (z8) {
                        td2Var2.getPhotoImage().getClass();
                    }
                    mm1Var = null;
                }
            }
            i = 0;
            i2 = 0;
            b3 = td2Var2.L1;
            if (b3 != 7) {
            }
            hw1Var.L8 = td2Var2;
            if (!z8) {
            }
            if (z8) {
            }
            mm1Var = null;
        } else {
            mm1Var = view instanceof mm1 ? (mm1) view : null;
            td2Var2 = null;
            i = 0;
            i2 = 0;
            x97Var = null;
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
            boolean z9 = (td2Var2 == null || td2Var2.xb.w1 || x97Var == null || !x97Var.m.j) ? false : true;
            if (z9) {
                canvas.save();
                float W1 = td2Var2.W1(true);
                w97 w97Var = x97Var.m;
                z2 = true;
                float f6 = w97Var.c + W1;
                f = 0.0f;
                canvas.clipRect(w97Var.a + W1 + w97Var.e + am.M(4.0f), w97Var.b + w97Var.f + am.M(4.0f), (f6 + w97Var.g) - am.M(4.0f), (w97Var.d + w97Var.h) - am.M(4.0f));
            } else {
                z2 = true;
                f = 0.0f;
            }
            if (td2Var2 != null) {
                ae2 ae2Var = td2Var2.xb;
                if (ae2Var.w1) {
                    canvas.save();
                    canvas.translate(td2Var2.getX(), td2Var2.getY());
                    td2Var2.e1(canvas);
                    canvas.restore();
                    z3 = ae2Var.h;
                } else if (z9) {
                    z3 = super.drawChild(canvas, view, j);
                }
                if (z9) {
                    canvas.restore();
                }
                if (td2Var2 == null && td2Var2.n2()) {
                    canvas.save();
                    canvas.translate(td2Var2.getX(), td2Var2.getPaddingTopAnimated() + td2Var2.getY());
                    td2Var2.j1(canvas);
                    canvas.restore();
                } else if (mm1Var != null) {
                    canvas.save();
                    canvas.translate(mm1Var.getX(), mm1Var.getY());
                    mm1Var.G(canvas);
                    canvas.restore();
                }
            }
            z3 = super.drawChild(canvas, view, j);
            if (z9) {
            }
            if (td2Var2 == null) {
            }
            if (mm1Var != null) {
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
        if (td2Var2 != null) {
            td2Var2.T0(canvas);
        }
        if (view.getTranslationY() != f2) {
            canvas.restore();
        }
        if (view.getTranslationY() != f2) {
            canvas.save();
            canvas.translate(f2, view.getTranslationY());
        }
        if (td2Var2 != null) {
            ca7 messageObject = td2Var2.getMessageObject();
            u97 currentPosition2 = td2Var2.getCurrentPosition();
            if (!z8) {
                if (currentPosition2 != null) {
                    if (!currentPosition2.h) {
                        if (currentPosition2.a == 0) {
                        }
                        if (currentPosition2 == null || td2Var2.getTransitionParams().D0 || td2Var2.getTransitionParams().x0) {
                            if (currentPosition2 != null || (currentPosition2.l & td2Var2.B()) != 0) {
                                this.k3.add(td2Var2);
                            }
                            if (currentPosition2 != null) {
                                int i6 = currentPosition2.l;
                                if ((i6 & 8) != 0) {
                                }
                            }
                            this.l3.add(td2Var2);
                        }
                        if (hw1Var.K8 != null && ((messageObject.h4() || ca7.L4(messageObject.k)) && !messageObject.T4() && MediaController.y().I(messageObject))) {
                            ImageReceiver photoImage = td2Var2.getPhotoImage();
                            x = td2Var2.getX() + photoImage.L0;
                            y = (hw1Var.A0.getY() + ((td2Var2.getY() + td2Var2.getPaddingTop()) + photoImage.M0)) - hw1Var.K8.getTop();
                            if (hw1Var.K8.getTranslationX() == x || hw1Var.K8.getTranslationY() != y) {
                                hw1Var.K8.setTranslationX(x);
                                hw1Var.K8.setTranslationY(y);
                                hw1Var.fragmentView.invalidate();
                                hw1Var.K8.invalidate();
                            }
                        }
                    }
                }
                if (currentPosition2 == null || currentPosition2.h) {
                    this.i3.add(td2Var2);
                }
                if ((currentPosition2 == null || (currentPosition2.a == 0 && currentPosition2.c == 0)) && td2Var2.m2()) {
                    this.j3.add(td2Var2);
                }
                if (currentPosition2 == null) {
                }
                if (currentPosition2 != null) {
                }
                this.k3.add(td2Var2);
                if (currentPosition2 != null) {
                }
                this.l3.add(td2Var2);
                if (hw1Var.K8 != null) {
                    ImageReceiver photoImage2 = td2Var2.getPhotoImage();
                    x = td2Var2.getX() + photoImage2.L0;
                    y = (hw1Var.A0.getY() + ((td2Var2.getY() + td2Var2.getPaddingTop()) + photoImage2.M0)) - hw1Var.K8.getTop();
                    if (hw1Var.K8.getTranslationX() == x) {
                    }
                    hw1Var.K8.setTranslationX(x);
                    hw1Var.K8.setTranslationY(y);
                    hw1Var.fragmentView.invalidate();
                    hw1Var.K8.invalidate();
                }
            }
        }
        if (td2Var != null) {
            ca7 messageObject2 = td2Var.getMessageObject();
            u97 currentPosition3 = td2Var.getCurrentPosition();
            ImageReceiver avatarImage = td2Var.getAvatarImage();
            if (avatarImage != null && hw1Var.n7() < 1.0f) {
                x97 v7 = hw1Var.v7(messageObject2);
                if (!td2Var.getMessageObject().Z) {
                    hw1Var.A0.getClass();
                    if (RecyclerView.S(view) != -1) {
                        z5 = z2;
                        z6 = (!hw1Var.A0.W1 || (v7 != null && v7.m.j)) ? z2 : false;
                        paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                        if (td2Var.l()) {
                            if (td2Var.Oa) {
                                b2 = ((SparseArray) hw1Var.q9.j).indexOfValue(view);
                                if (b2 >= 0) {
                                    b2 = ((SparseArray) hw1Var.q9.j).keyAt(b2);
                                }
                            } else {
                                b2 = hw1Var.A0.U(view).b();
                            }
                            if (b2 >= 0) {
                                if (v7 != null) {
                                    ArrayList arrayList = v7.e;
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
                                                if (((u97) arrayList.get(i7)).c > currentPosition3.d) {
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
                                        if (td2Var.Oa) {
                                            if (hw1Var.A0.L(i3) != null) {
                                                if (view.getTranslationY() != 0.0f) {
                                                    canvas.restore();
                                                }
                                                avatarImage.v0(false, false);
                                                return z4;
                                            }
                                        } else if (((View) ((SparseArray) hw1Var.q9.j).get(i3)) != null) {
                                            if (view.getTranslationY() != 0.0f) {
                                                canvas.restore();
                                            }
                                            avatarImage.v0(false, false);
                                            return z4;
                                        }
                                        checkBoxTranslation = td2Var.getCheckBoxTranslation() + td2Var.getSlidingOffsetX();
                                        layoutHeight = (int) (td2Var2.getLayoutHeight() + td2Var2.getTransitionParams().j0 + ((int) (td2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                        int measuredHeight = hw1Var.A0.getMeasuredHeight() - hw1Var.A0.getPaddingBottom();
                                        boolean z10 = ((!td2Var.m1 || td2Var.n1) && checkBoxTranslation == 0.0f) ? z2 : false;
                                        if (!td2Var.O2() || td2Var.getTransitionParams().l2) {
                                            if (td2Var.getTransitionParams().l2) {
                                                float f7 = td2Var.getTransitionParams().L1;
                                                if (!td2Var.O2()) {
                                                    f7 = f4 - f7;
                                                }
                                                layoutHeight = (int) ah4.A(f4, f7, Math.min(layoutHeight, measuredHeight), layoutHeight * f7);
                                            }
                                        } else if (layoutHeight > measuredHeight) {
                                            layoutHeight = measuredHeight;
                                        }
                                        if (!z6 && view.getTranslationY() != 0.0f) {
                                            canvas.restore();
                                        }
                                        if (td2Var.i()) {
                                            if (td2Var.Oa) {
                                                b = ((SparseArray) hw1Var.q9.j).indexOfValue(view);
                                                if (b >= 0) {
                                                    b = ((SparseArray) hw1Var.q9.j).keyAt(b);
                                                }
                                            } else {
                                                b = hw1Var.A0.U(view).b();
                                            }
                                            if (b >= 0) {
                                                int i8 = b;
                                                float f8 = checkBoxTranslation;
                                                td2 td2Var4 = td2Var;
                                                int i9 = 0;
                                                while (i9 < 20) {
                                                    i9++;
                                                    if (v7 != null) {
                                                        ArrayList arrayList2 = v7.e;
                                                        if (currentPosition3 != null) {
                                                            int indexOf2 = arrayList2.indexOf(currentPosition3);
                                                            if (indexOf2 < 0) {
                                                                break;
                                                            }
                                                            arrayList2.size();
                                                            x97Var2 = v7;
                                                            if ((currentPosition3.l & 4) != 0) {
                                                                i8 = i8 + indexOf2 + 1;
                                                            } else {
                                                                i8++;
                                                                for (int i10 = indexOf2 - 1; i10 >= 0 && ((u97) arrayList2.get(i10)).d >= currentPosition3.c; i10--) {
                                                                    i8++;
                                                                }
                                                            }
                                                            if (!td2Var4.k()) {
                                                                ?? r02 = (View) ((SparseArray) hw1Var.q9.j).get(i8);
                                                                if (r02 == 0) {
                                                                    break;
                                                                }
                                                                paddingTop = r02.getPaddingTop() + r02.getTop();
                                                                if (!(r02 instanceof bq5)) {
                                                                    break;
                                                                }
                                                                r0 = (bq5) r02;
                                                                checkBoxTranslation = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation <= 0.0f) {
                                                                    checkBoxTranslation = f8;
                                                                }
                                                                if (!r0.i()) {
                                                                    td2Var = r0;
                                                                    break;
                                                                }
                                                                f8 = checkBoxTranslation;
                                                                td2Var4 = r0;
                                                                v7 = x97Var2;
                                                            } else {
                                                                zf9 L = hw1Var.A0.L(i8);
                                                                if (L == null) {
                                                                    break;
                                                                }
                                                                ?? r03 = L.a;
                                                                paddingTop = r03.getPaddingTop() + r03.getTop();
                                                                if (!(r03 instanceof td2)) {
                                                                    break;
                                                                }
                                                                r0 = (bq5) r03;
                                                                checkBoxTranslation = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation <= 0.0f) {
                                                                    checkBoxTranslation = f8;
                                                                }
                                                                if (!r0.i()) {
                                                                    td2Var = r0;
                                                                    break;
                                                                }
                                                                f8 = checkBoxTranslation;
                                                                td2Var4 = r0;
                                                                v7 = x97Var2;
                                                            }
                                                        }
                                                    }
                                                    x97Var2 = v7;
                                                    i8++;
                                                    if (!td2Var4.k()) {
                                                    }
                                                }
                                                td2Var = td2Var4;
                                                checkBoxTranslation = f8;
                                            }
                                        }
                                        if (layoutHeight - am.M(48.0f) < paddingTop) {
                                            layoutHeight = am.M(48.0f) + paddingTop;
                                        }
                                        if (!td2Var.l()) {
                                            int bottom = z6 ? view.getBottom() : (int) (td2Var.getDeltaBottom() + td2Var.getY() + td2Var.getMeasuredHeight());
                                            if (layoutHeight > bottom) {
                                                layoutHeight = bottom;
                                            }
                                        }
                                        canvas.save();
                                        if (checkBoxTranslation != 0.0f) {
                                            canvas.translate(checkBoxTranslation, 0.0f);
                                        }
                                        if (td2Var instanceof td2) {
                                            td2 td2Var5 = td2Var;
                                            if (td2Var5.getCurrentMessagesGroup() != null && td2Var5.getCurrentMessagesGroup().m.j) {
                                                layoutHeight = (int) (layoutHeight - td2Var5.getTranslationY());
                                            }
                                        }
                                        if (z7) {
                                            avatarImage.M0 = layoutHeight - am.M(44.0f);
                                        }
                                        if (td2Var.a()) {
                                            f5 = 1.0f;
                                            avatarImage.setAlpha(1.0f - hw1Var.n7());
                                        } else {
                                            avatarImage.setAlpha(td2Var.getAlpha() * (1.0f - hw1Var.n7()));
                                            canvas.scale(td2Var.getScaleX(), td2Var.getScaleY(), td2Var.getPivotX() + td2Var.getX(), td2Var.getY() + (td2Var.getHeight() >> 1));
                                            f5 = 1.0f;
                                        }
                                        if (z7) {
                                            avatarImage.v0(z2, false);
                                        }
                                        if (hw1Var.n7() <= 0.0f) {
                                            canvas.scale(f5 - hw1Var.n7(), f5 - hw1Var.n7(), avatarImage.w(), avatarImage.x());
                                            f3 = 0.0f;
                                            canvas.translate(hw1Var.n7() * am.M(24.0f), 0.0f);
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
                                if (td2Var.Oa) {
                                }
                                checkBoxTranslation = td2Var.getCheckBoxTranslation() + td2Var.getSlidingOffsetX();
                                layoutHeight = (int) (td2Var2.getLayoutHeight() + td2Var2.getTransitionParams().j0 + ((int) (td2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                int measuredHeight2 = hw1Var.A0.getMeasuredHeight() - hw1Var.A0.getPaddingBottom();
                                if (td2Var.m1) {
                                }
                                if (td2Var.O2()) {
                                }
                                if (td2Var.getTransitionParams().l2) {
                                }
                                if (!z6) {
                                    canvas.restore();
                                }
                                if (td2Var.i()) {
                                }
                                if (layoutHeight - am.M(48.0f) < paddingTop) {
                                }
                                if (!td2Var.l()) {
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                }
                                if (td2Var instanceof td2) {
                                }
                                if (z7) {
                                }
                                if (td2Var.a()) {
                                }
                                if (z7) {
                                }
                                if (hw1Var.n7() <= 0.0f) {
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
                        checkBoxTranslation = td2Var.getCheckBoxTranslation() + td2Var.getSlidingOffsetX();
                        layoutHeight = (int) (td2Var2.getLayoutHeight() + td2Var2.getTransitionParams().j0 + ((int) (td2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                        int measuredHeight22 = hw1Var.A0.getMeasuredHeight() - hw1Var.A0.getPaddingBottom();
                        if (td2Var.m1) {
                        }
                        if (td2Var.O2()) {
                        }
                        if (td2Var.getTransitionParams().l2) {
                        }
                        if (!z6) {
                        }
                        if (td2Var.i()) {
                        }
                        if (layoutHeight - am.M(48.0f) < paddingTop) {
                        }
                        if (!td2Var.l()) {
                        }
                        canvas.save();
                        if (checkBoxTranslation != 0.0f) {
                        }
                        if (td2Var instanceof td2) {
                        }
                        if (z7) {
                        }
                        if (td2Var.a()) {
                        }
                        if (z7) {
                        }
                        if (hw1Var.n7() <= 0.0f) {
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
                if (hw1Var.A0.W1) {
                }
                paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                if (td2Var.l()) {
                }
                z4 = z3;
                z7 = z5;
                f4 = 1.0f;
                checkBoxTranslation = td2Var.getCheckBoxTranslation() + td2Var.getSlidingOffsetX();
                layoutHeight = (int) (td2Var2.getLayoutHeight() + td2Var2.getTransitionParams().j0 + ((int) (td2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                int measuredHeight222 = hw1Var.A0.getMeasuredHeight() - hw1Var.A0.getPaddingBottom();
                if (td2Var.m1) {
                }
                if (td2Var.O2()) {
                }
                if (td2Var.getTransitionParams().l2) {
                }
                if (!z6) {
                }
                if (td2Var.i()) {
                }
                if (layoutHeight - am.M(48.0f) < paddingTop) {
                }
                if (!td2Var.l()) {
                }
                canvas.save();
                if (checkBoxTranslation != 0.0f) {
                }
                if (td2Var instanceof td2) {
                }
                if (z7) {
                }
                if (td2Var.a()) {
                }
                if (z7) {
                }
                if (hw1Var.n7() <= 0.0f) {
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
        ye2 ye2Var;
        int i2;
        float f3;
        int i3;
        String M0;
        String M02;
        String M03;
        int i4;
        TLRPC.TL_forumTopic tL_forumTopic;
        int i5;
        fs1 fs1Var;
        Paint paint;
        Paint paint2;
        float f4;
        float f5;
        float f6;
        eo4 eo4Var;
        float f7;
        float f8;
        Paint paint3;
        float f9;
        Paint paint4;
        Paint paint5;
        float f10;
        float f11;
        Paint paint6;
        ewb ewbVar;
        float f12;
        eo4 eo4Var2;
        float f13;
        int i6;
        Paint paint7;
        super.onDraw(canvas);
        hw1 hw1Var = this.H3;
        View view = hw1Var.x9;
        if (view != null) {
            float slidingOffsetX = view instanceof td2 ? ((td2) view).getSlidingOffsetX() : view instanceof mm1 ? ((mm1) view).getWalletSlidingOffset() : 0.0f;
            if (!hw1Var.y9 && !hw1Var.E9 && this.s3 != 0.0f && slidingOffsetX != 0.0f) {
                long currentTimeMillis = System.currentTimeMillis();
                float f14 = ((currentTimeMillis - this.q3) / 180.0f) + this.r3;
                this.r3 = f14;
                if (f14 > 1.0f) {
                    this.r3 = 1.0f;
                    f14 = 1.0f;
                }
                this.q3 = currentTimeMillis;
                float interpolation = (1.0f - am.F.getInterpolation(f14)) * this.s3;
                if (interpolation == 0.0f) {
                    this.s3 = 0.0f;
                }
                View view2 = hw1Var.x9;
                if (view2 instanceof td2) {
                    K1((td2) view2, interpolation);
                }
                hw1Var.Dc(interpolation);
                ca7 q7 = hw1Var.q7();
                if (q7 != null && (q7.h4() || ca7.L4(q7.k))) {
                    hw1Var.yd(false, false);
                }
                float f15 = this.r3;
                if (f15 == 1.0f || f15 == 0.0f) {
                    hw1Var.Dc(0.0f);
                    hw1Var.x9 = null;
                }
                invalidate();
            }
            if (hw1Var.x9 != null && Thread.currentThread() == Looper.getMainLooper().getThread()) {
                Paint c1 = c1("paintChatActionBackground");
                Paint paint8 = jwb.h2;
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
                eo4 eo4Var3 = this.z3;
                float f16 = eo4Var3.a;
                f = 255.0f;
                float f17 = this.u3;
                float f18 = f16 / f17;
                f2 = 2.0f;
                int color = paint10.getColor();
                if (f18 > 1.0f) {
                    this.D3 = true;
                }
                View view3 = hw1Var.x9;
                i = 2;
                float W1 = view3 instanceof td2 ? ((td2) view3).W1(false) : view3 instanceof mm1 ? ((mm1) view3).getWalletSlidingOffset() : 0.0f;
                eo4 eo4Var4 = this.x3;
                float f19 = eo4Var4.a;
                eo4 eo4Var5 = this.B3;
                zxa zxaVar = this.C3;
                zxa zxaVar2 = this.A3;
                if (f19 == 0.0f) {
                    zxaVar2.d();
                    paint = c1;
                    paint2 = paint8;
                    zxaVar2.m.i = 0.0d;
                    eo4Var3.a = 0.0f;
                    zxaVar.d();
                    zxaVar.m.i = 0.0d;
                    eo4Var5.a = 0.0f;
                    this.D3 = false;
                } else {
                    paint = c1;
                    paint2 = paint8;
                }
                if (((float) zxaVar2.m.i) != f17) {
                    f4 = 1.0f;
                    f5 = i2f.a(((-W1) - am.M(20.0f)) / am.M(30.0f), 0.0f, 1.0f);
                } else {
                    f4 = 1.0f;
                    f5 = 1.0f;
                }
                if (f5 == f4) {
                    aya ayaVar = zxaVar2.m;
                    f6 = 20.0f;
                    eo4Var = eo4Var5;
                    if (((float) ayaVar.i) != f17) {
                        double d = f17;
                        ayaVar.i = d;
                        zxaVar2.h();
                        zxaVar.m.i = d;
                        zxaVar.h();
                    }
                } else {
                    f6 = 20.0f;
                    eo4Var = eo4Var5;
                }
                float f20 = W1 <= ((float) (-am.M(f6))) ? f17 : 0.0f;
                zxa zxaVar3 = this.y3;
                aya ayaVar2 = zxaVar3.m;
                if (f20 != ((float) ayaVar2.i)) {
                    ayaVar2.i = f20;
                    if (!zxaVar3.f) {
                        zxaVar3.h();
                    }
                }
                float f21 = eo4Var4.a / f17;
                ca7 q72 = hw1Var.q7();
                float measuredWidth = (W1 * ((q72 == null || !q72.O3()) ? 1.0f : 0.5f)) + getMeasuredWidth();
                float measuredHeight = (hw1Var.x9.getMeasuredHeight() / 2.0f) + hw1Var.x9.getTop();
                if (this.D3) {
                    f8 = f18;
                    f7 = 0.0f;
                } else {
                    f7 = 1.0f - f18;
                    f8 = f21;
                }
                int i7 = jwb.d6;
                ewb ewbVar2 = this.o2;
                boolean z = vo2.h(jwb.w0(i7, ewbVar2)) <= 0.5d;
                if (f21 != 0.0f) {
                    RectF rectF = am.P;
                    eo4 eo4Var6 = eo4Var;
                    rectF.set((int) ((paint9.getStrokeWidth() / 2.0f) + (measuredWidth - (am.M(16.0f) * f8))), (int) ((paint9.getStrokeWidth() / 2.0f) + (measuredHeight - (am.M(16.0f) * f8))), (int) (((am.M(16.0f) * f8) + measuredWidth) - (paint9.getStrokeWidth() / 2.0f)), (int) (((am.M(16.0f) * f8) + measuredHeight) - (paint9.getStrokeWidth() / 2.0f)));
                    jwb.q(0.0f, getY() + rectF.top, getMeasuredWidth(), am.q.y);
                    if (f18 == 0.0f) {
                        int alpha = paint9.getAlpha();
                        paint9.setAlpha((int) (alpha * f21));
                        float f22 = f5 * 360.0f;
                        f9 = f21;
                        paint5 = paint;
                        f11 = f17;
                        ewbVar = ewbVar2;
                        f10 = measuredWidth;
                        paint6 = paint2;
                        f12 = f5;
                        eo4Var2 = eo4Var6;
                        canvas.drawArc(rectF, -90.0f, f22, false, paint9);
                        paint9.setAlpha(alpha);
                        if (hw1Var.Ha.h()) {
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
                        ewbVar = ewbVar2;
                        f12 = f5;
                        eo4Var2 = eo4Var6;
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
                    ewbVar = ewbVar2;
                    f12 = f5;
                    eo4Var2 = eo4Var;
                }
                RectF rectF2 = am.P;
                rectF2.set((int) (f10 - (am.M(16.0f) * f8)), (int) (measuredHeight - (am.M(16.0f) * f8)), (int) ((am.M(16.0f) * f8) + f10), (int) ((am.M(16.0f) * f8) + measuredHeight));
                int measuredWidth2 = getMeasuredWidth();
                Point point = am.q;
                jwb.q(0.0f, getY() + rectF2.top, measuredWidth2, point.y);
                this.E3.rewind();
                Path.Direction direction = Path.Direction.CW;
                this.E3.addRoundRect(rectF2, am.M(16.0f) * f8, am.M(16.0f) * f8, direction);
                int alpha3 = paint5.getAlpha();
                float f23 = f9 * 0.6f * f12;
                int i8 = (int) (alpha3 * f23);
                Paint paint11 = paint5;
                paint11.setAlpha(i8);
                canvas2.drawPath(this.E3, paint11);
                paint11.setAlpha(alpha3);
                if (hw1Var.Ha.h()) {
                    int alpha4 = jwb.h2.getAlpha();
                    if (z) {
                        f13 = f7;
                        jwb.h2.setColor(-1);
                    } else {
                        f13 = f7;
                    }
                    jwb.h2.setAlpha((int) (alpha4 * f23));
                    canvas2.drawPath(this.E3, jwb.h2);
                    jwb.h2.setAlpha(alpha4);
                } else {
                    f13 = f7;
                }
                int i9 = (f13 > 0.0f ? 1 : (f13 == 0.0f ? 0 : -1));
                if (i9 != 0) {
                    i6 = i9;
                    paint7 = paint6;
                    rectF2.set((int) (f10 - (am.M(16.0f) * f13)), (int) (measuredHeight - (am.M(16.0f) * f13)), (int) ((am.M(16.0f) * f13) + f10), (int) ((am.M(16.0f) * f13) + measuredHeight));
                    this.E3.rewind();
                    this.E3.addRoundRect(rectF2, am.M(16.0f), am.M(16.0f), direction);
                    canvas2.save();
                    canvas2.clipPath(this.E3, Region.Op.DIFFERENCE);
                } else {
                    i6 = i9;
                    paint7 = paint6;
                }
                rectF2.set((int) (f10 - (am.M(16.0f) * f8)), (int) (measuredHeight - (am.M(16.0f) * f8)), (int) ((am.M(16.0f) * f8) + f10), (int) ((am.M(16.0f) * f8) + measuredHeight));
                jwb.q(0.0f, getY() + rectF2.top, getMeasuredWidth(), point.y);
                this.E3.rewind();
                this.E3.addRoundRect(rectF2, am.M(16.0f) * f8, am.M(16.0f) * f8, direction);
                int alpha5 = paint11.getAlpha();
                float f24 = 0.4f * f9;
                paint11.setAlpha((int) (alpha5 * f24));
                canvas2.drawPath(this.E3, paint11);
                paint11.setAlpha(alpha5);
                if (hw1Var.Ha.h()) {
                    int alpha6 = jwb.h2.getAlpha();
                    if (z) {
                        jwb.h2.setColor(-1);
                    }
                    jwb.h2.setAlpha((int) (f24 * alpha6));
                    canvas2.drawPath(this.E3, jwb.h2);
                    jwb.h2.setAlpha(alpha6);
                }
                if (i6 != 0) {
                    canvas2.restore();
                }
                float f25 = eo4Var2.a / f11;
                if (f25 != 0.0f && f25 != 1.0f) {
                    float f26 = f25 + 1.0f;
                    float strokeWidth = paint3.getStrokeWidth();
                    float f27 = (1.0f - f25) * strokeWidth;
                    if (f27 != 0.0f) {
                        rectF2.set((int) ((f10 - (am.M(16.0f) * f26)) + f27), (int) ((measuredHeight - (am.M(16.0f) * f26)) + f27), (int) (((am.M(16.0f) * f26) + f10) - f27), (int) (((am.M(16.0f) * f26) + measuredHeight) - f27));
                        jwb.q(0.0f, getY() + rectF2.top, getMeasuredWidth(), point.y);
                        int alpha7 = paint3.getAlpha();
                        paint3.setAlpha((int) (alpha7 * f9));
                        paint3.setStrokeWidth(f27);
                        canvas2.drawRoundRect(rectF2, am.M(16.0f) * f26, am.M(16.0f) * f26, paint3);
                        paint3.setStrokeWidth(strokeWidth);
                        paint3.setAlpha(alpha7);
                        if (hw1Var.Ha.h()) {
                            int alpha8 = paint4.getAlpha();
                            if (z) {
                                paint4.setColor(-1);
                            }
                            paint4.setAlpha((int) (alpha8 * f9));
                            paint4.setStrokeWidth(f27);
                            canvas2.drawRoundRect(rectF2, am.M(16.0f) * f26, am.M(16.0f) * f26, paint4);
                            paint4.setStrokeWidth(strokeWidth);
                        }
                    }
                }
                int i10 = (int) (f9 * 255.0f);
                Drawable drawable = ewbVar != null ? ewbVar.getDrawable("drawableReplyIcon") : null;
                if (drawable == null) {
                    drawable = jwb.Q0("drawableReplyIcon");
                }
                drawable.setAlpha(i10);
                drawable.setBounds((int) (f10 - ((drawable.getIntrinsicWidth() / 2) * f8)), (int) (measuredHeight - ((drawable.getIntrinsicHeight() / 2) * f8)), (int) (((drawable.getIntrinsicWidth() / 2) * f8) + f10), (int) (((drawable.getIntrinsicHeight() / 2) * f8) + measuredHeight));
                drawable.draw(canvas2);
                drawable.setAlpha(ru7.d4);
                paint4.setColor(color);
                paint7.setColor(color);
                if (hw1Var.qa != 0.0f || hw1Var.isInPreviewMode() || hw1Var.sb || (i2 = hw1Var.g4) == 3 || i2 == 1) {
                    ye2Var = hw1Var.sa;
                    if (ye2Var == null) {
                        ye2Var.P = 0.0f;
                        ye2Var.O = false;
                        return;
                    }
                    return;
                }
                canvas2.save();
                if (hw1Var.xa != 0.0f) {
                    float measuredHeight2 = hw1Var.A0.getMeasuredHeight() - hw1Var.qa;
                    hw1 hw1Var2 = hw1Var.wa;
                    f3 = (measuredHeight2 + (hw1Var2 == null ? 0.0f : hw1Var2.ra)) * hw1Var.xa;
                } else {
                    f3 = 0.0f;
                }
                canvas2.translate(0.0f, (getMeasuredHeight() - hw1Var.eb) - f3);
                if (hw1Var.sa == null) {
                    i5 = ((e) hw1Var).currentAccount;
                    ye2 ye2Var2 = new ye2(i5, hw1Var.fragmentView, hw1Var.l6, hw1Var.Xa, hw1Var.Ya, hw1Var.c(), hw1Var.Ha);
                    hw1Var.sa = ye2Var2;
                    ye2Var2.T = hw1Var.Dd.e;
                    ArrayList arrayList = hw1Var.dc;
                    if (arrayList == null || arrayList.isEmpty()) {
                        boolean z2 = hw1Var.x4;
                        ye2 ye2Var3 = hw1Var.sa;
                        if (z2) {
                            ye2Var3.h();
                        } else {
                            ye2Var3.f();
                        }
                    } else {
                        hw1Var.sa.g((TLRPC.Chat) hw1Var.dc.get(0));
                    }
                    ye2 ye2Var4 = hw1Var.sa;
                    ye2Var4.G.I();
                    pm pmVar = ye2Var4.l0;
                    if (pmVar != null && (fs1Var = ye2Var4.b0) != null) {
                        pmVar.b(fs1Var);
                    }
                    ru7.f(ye2Var4.f0).b(ye2Var4, i);
                }
                ye2 ye2Var5 = hw1Var.sa;
                int measuredWidth3 = getMeasuredWidth() - (hw1Var.f8() ? am.M(71.0f) : 0);
                ImageReceiver imageReceiver = ye2Var5.G;
                TextPaint textPaint = ye2Var5.f;
                TextPaint textPaint2 = ye2Var5.h;
                boolean z3 = ye2Var5.Y;
                if (measuredWidth3 != ye2Var5.c || (z3 && (tL_forumTopic = ye2Var5.I) != null && ye2Var5.J != tL_forumTopic.id)) {
                    ye2Var5.d = am.M(56.0f) / f2;
                    ye2Var5.c = measuredWidth3;
                    TLRPC.Chat chat = ye2Var5.H;
                    if (chat != null) {
                        M0 = chat.title;
                    } else {
                        TLRPC.TL_forumTopic tL_forumTopic2 = ye2Var5.I;
                        if (tL_forumTopic2 != null) {
                            M0 = tL_forumTopic2.title;
                        } else {
                            if (z3) {
                                i3 = 0;
                                M0 = jh6.a0(null, null, 2131743880, li7.s1(ye2Var5.f0).M0(Long.valueOf(-ye2Var5.j0)).title);
                            } else {
                                i3 = 0;
                                M0 = jh6.M0(2131743883, null);
                            }
                            int measureText = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                            ye2Var5.y = measureText;
                            int y = j10.y(60.0f, ye2Var5.c, measureText);
                            ye2Var5.y = y;
                            ye2Var5.s = u8b.c(M0, textPaint, y, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, y, 1, true);
                            if (!ye2Var5.W) {
                                M02 = jh6.M0(2131743881, null);
                                M03 = jh6.M0(2131745985, null);
                            } else if (z3) {
                                M02 = jh6.M0(2131743879, null);
                                M03 = jh6.M0(2131745984, null);
                            } else {
                                boolean z4 = ye2Var5.X;
                                if (z4 && (i4 = ye2Var5.a) != ye2Var5.g0 && i4 != 0) {
                                    M02 = jh6.M0(2131743885, null);
                                    M03 = jh6.M0(2131745988, null);
                                } else if (z4) {
                                    M02 = jh6.M0(2131743882, null);
                                    M03 = jh6.M0(2131745986, null);
                                } else {
                                    M02 = jh6.M0(2131743884, null);
                                    M03 = jh6.M0(2131745987, null);
                                }
                            }
                            int measureText2 = (int) textPaint2.measureText(M02);
                            ye2Var5.E = measureText2;
                            ye2Var5.E = j10.y(60.0f, ye2Var5.c, measureText2);
                            int i11 = ye2Var5.E;
                            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                            ye2Var5.w = new StaticLayout(M02, textPaint2, i11, alignment, 1.0f, 0.0f, false);
                            int measureText3 = (int) textPaint2.measureText(M03);
                            ye2Var5.F = measureText3;
                            ye2Var5.F = j10.y(60.0f, ye2Var5.c, measureText3);
                            ye2Var5.x = new StaticLayout(M03, textPaint2, ye2Var5.F, alignment, 1.0f, 0.0f, false);
                            imageReceiver.i0((ye2Var5.c / f2) - (am.M(40.0f) / f2), (am.M(12.0f) + ye2Var5.d) - (am.M(40.0f) / f2), am.M(40.0f), am.M(40.0f));
                            imageReceiver.q0((int) (am.M(40.0f) / f2));
                            ye2Var5.d0.d(am.M(28.0f), am.M(100.0f));
                            if (z3) {
                                ye2Var5.J = ye2Var5.I == null ? 0L : r3.id;
                            }
                        }
                    }
                    i3 = 0;
                    int measureText4 = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                    ye2Var5.y = measureText4;
                    int y2 = j10.y(60.0f, ye2Var5.c, measureText4);
                    ye2Var5.y = y2;
                    ye2Var5.s = u8b.c(M0, textPaint, y2, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, y2, 1, true);
                    if (!ye2Var5.W) {
                    }
                    int measureText22 = (int) textPaint2.measureText(M02);
                    ye2Var5.E = measureText22;
                    ye2Var5.E = j10.y(60.0f, ye2Var5.c, measureText22);
                    int i112 = ye2Var5.E;
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                    ye2Var5.w = new StaticLayout(M02, textPaint2, i112, alignment2, 1.0f, 0.0f, false);
                    int measureText32 = (int) textPaint2.measureText(M03);
                    ye2Var5.F = measureText32;
                    ye2Var5.F = j10.y(60.0f, ye2Var5.c, measureText32);
                    ye2Var5.x = new StaticLayout(M03, textPaint2, ye2Var5.F, alignment2, 1.0f, 0.0f, false);
                    imageReceiver.i0((ye2Var5.c / f2) - (am.M(40.0f) / f2), (am.M(12.0f) + ye2Var5.d) - (am.M(40.0f) / f2), am.M(40.0f), am.M(40.0f));
                    imageReceiver.q0((int) (am.M(40.0f) / f2));
                    ye2Var5.d0.d(am.M(28.0f), am.M(100.0f));
                    if (z3) {
                    }
                }
                float min = Math.min(1.0f, hw1Var.qa / am.M(110.0f));
                canvas2.translate(hw1Var.f8() ? am.X1(hw1Var.n7(), am.M(32.0f), am.M(71.0f)) : 0.0f, -(hw1Var.u7(n9c.c) + hw1Var.U.getInputBubbleHeight() + hw1Var.w.d() + am.M(10.0f)));
                hw1Var.sa.a(canvas2, hw1Var.A0, min, 1.0f - hw1Var.xa);
                canvas2.restore();
                if (hw1Var.wa != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, r2.A0.getMeasuredWidth(), hw1Var.wa.A0.getMeasuredHeight(), (int) (hw1Var.xa * f), 31);
                    canvas2.translate(0.0f, (getMeasuredHeight() - hw1Var.qa) - f3);
                    hw1Var.wa.A0.draw(canvas2);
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
        if (hw1Var.qa != 0.0f) {
        }
        ye2Var = hw1Var.sa;
        if (ye2Var == null) {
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

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        h99 h99Var;
        a aVar;
        hw1 hw1Var = this.H3;
        wu1 wu1Var = hw1Var.w9;
        wu1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            am.r(wu1Var.f0);
            wu1Var.z = false;
        }
        if (!this.W1 && ((h99Var = hw1Var.Aa) == null || !h99Var.a())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) hw1Var).actionBar;
            if (aVar.C() || hw1Var.c8()) {
                return onInterceptTouchEvent;
            }
            J1(motionEvent);
            if (onInterceptTouchEvent || hw1Var.A9) {
                return true;
            }
        }
        return false;
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        fs1 fs1Var;
        qu1 qu1Var;
        View view;
        ca7 messageObject;
        hw1 hw1Var = this.H3;
        if (hw1Var.Gb && hw1Var.Fb && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            hw1Var.ga = true;
            hw1Var.Tc();
        }
        if (hw1Var.Gb && hw1Var.Fb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && hw1Var.D0 != null) {
            hw1Var.Gb = false;
            hw1Var.C0.G = false;
            ca7 ca7Var = (ca7) hw1Var.G6[0].get(hw1Var.Hb);
            int indexOf = ca7Var != null ? hw1Var.M6.indexOf(ca7Var) : -1;
            if (indexOf >= 0) {
                int i5 = hw1Var.D0.K + indexOf;
                int M = am.M(hw1Var.Kb ? 47.0f : 102.0f);
                int measuredHeight = ((getMeasuredHeight() - getPaddingBottom()) - ((int) hw1Var.R9)) - M;
                int W6 = hw1Var.W6(ca7Var, false);
                is1 is1Var = hw1Var.C0;
                if (W6 <= measuredHeight) {
                    is1Var.h1(i5, 0, true);
                } else {
                    is1Var.h1(i5, Math.max(am.M(50.0f) + hw1Var.h7(ca7Var), M), false);
                }
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (hw1Var.Hb != 0 && (fs1Var = hw1Var.A0) != null && (qu1Var = hw1Var.D0) != null && !qu1Var.O && !fs1Var.W1) {
            int childCount = fs1Var.getChildCount();
            int i6 = 0;
            while (true) {
                if (i6 >= childCount) {
                    view = null;
                    break;
                }
                view = hw1Var.A0.getChildAt(i6);
                if ((view instanceof td2) && (messageObject = ((td2) view).getMessageObject()) != null && messageObject.f1() == hw1Var.Hb && ca7.B0(messageObject.k) == hw1Var.l6) {
                    break;
                } else {
                    i6++;
                }
            }
            int i7 = hw1Var.Ib;
            if (view == null) {
                if (i7 != Integer.MIN_VALUE) {
                    hw1Var.Za();
                }
            } else if (i7 != Integer.MIN_VALUE) {
                int top = view.getTop() - i7;
                if (top != 0) {
                    hw1Var.A0.scrollBy(0, top);
                }
            } else if (hw1Var.A0.getPaddingTop() > 0 && !hw1Var.Gb) {
                hw1Var.Ib = view.getTop();
            }
        }
        int i8 = this.h3;
        int i9 = i3 - i;
        if (i8 != i9) {
            if (i8 != 0) {
                hw1Var.H7(false);
            }
            this.h3 = i9;
        }
        int measuredHeight2 = getMeasuredHeight();
        if (this.G3 != measuredHeight2) {
            this.F3 = true;
            hs1 hs1Var = hw1Var.B0;
            if (hs1Var != null) {
                hs1Var.g();
            }
            hw1Var.q9.a();
            this.F3 = false;
            this.G3 = measuredHeight2;
        }
        hw1Var.j6 = false;
        wu1 wu1Var = hw1Var.w9;
        if (wu1Var != null && wu1Var.w()) {
            hw1Var.w9.v();
        }
        hw1Var.P7();
        hw1Var.h8();
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        ye2 ye2Var;
        hw1 hw1Var = this.H3;
        on0 on0Var = hw1Var.Dd;
        wu1 wu1Var = hw1Var.w9;
        wu1Var.getClass();
        final byte b = 3;
        final byte b2 = 0;
        final byte b3 = 1;
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            am.r(wu1Var.f0);
            wu1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            hw1Var.Va = true;
        }
        if (hw1Var.qa != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, hw1Var.qa / am.M(110.0f));
            final byte b4 = 2;
            if (motionEvent.getAction() != 1 || min != 1.0f || (ye2Var = hw1Var.sa) == null || ye2Var.S) {
                ye2 ye2Var2 = hw1Var.sa;
                if (ye2Var2 != null && ye2Var2.S) {
                    long currentTimeMillis = System.currentTimeMillis();
                    ye2 ye2Var3 = hw1Var.sa;
                    if (currentTimeMillis - ye2Var3.V < 500 && ye2Var3.N) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        hw1Var.ta = animatorSet;
                        if (hw1Var.sa != null) {
                            on0Var.a(false, true);
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(hw1Var.qa, am.M(111.0f));
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ds1
                            public final /* synthetic */ fs1 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b3;
                                fs1 fs1Var = this.b;
                                switch (b5) {
                                    case 0:
                                        hw1 hw1Var2 = fs1Var.H3;
                                        hw1Var2.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        hw1Var2.A0.invalidate();
                                        break;
                                    case 1:
                                        hw1 hw1Var3 = fs1Var.H3;
                                        hw1Var3.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        hw1Var3.A0.invalidate();
                                        break;
                                    case 2:
                                        hw1 hw1Var4 = fs1Var.H3;
                                        hw1Var4.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        hw1Var4.A0.invalidate();
                                        break;
                                    default:
                                        hw1 hw1Var5 = fs1Var.H3;
                                        hw1Var5.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        hw1Var5.A0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat.setDuration(400L);
                        ofFloat.setInterpolator(r63.f);
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(am.M(111.0f), 0.0f);
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ds1
                            public final /* synthetic */ fs1 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b4;
                                fs1 fs1Var = this.b;
                                switch (b5) {
                                    case 0:
                                        hw1 hw1Var2 = fs1Var.H3;
                                        hw1Var2.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        hw1Var2.A0.invalidate();
                                        break;
                                    case 1:
                                        hw1 hw1Var3 = fs1Var.H3;
                                        hw1Var3.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        hw1Var3.A0.invalidate();
                                        break;
                                    case 2:
                                        hw1 hw1Var4 = fs1Var.H3;
                                        hw1Var4.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        hw1Var4.A0.invalidate();
                                        break;
                                    default:
                                        hw1 hw1Var5 = fs1Var.H3;
                                        hw1Var5.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        hw1Var5.A0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat2.setStartDelay(600L);
                        ofFloat2.setDuration(250L);
                        ofFloat2.setInterpolator(xc2.V);
                        animatorSet.playSequentially(ofFloat, ofFloat2);
                        animatorSet.start();
                    }
                }
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(hw1Var.qa, 0.0f);
                hw1Var.ta = ofFloat3;
                if (hw1Var.sa != null) {
                    on0Var.a(false, true);
                }
                ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ds1
                    public final /* synthetic */ fs1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b;
                        fs1 fs1Var = this.b;
                        switch (b5) {
                            case 0:
                                hw1 hw1Var2 = fs1Var.H3;
                                hw1Var2.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                hw1Var2.A0.invalidate();
                                break;
                            case 1:
                                hw1 hw1Var3 = fs1Var.H3;
                                hw1Var3.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                hw1Var3.A0.invalidate();
                                break;
                            case 2:
                                hw1 hw1Var4 = fs1Var.H3;
                                hw1Var4.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                hw1Var4.A0.invalidate();
                                break;
                            default:
                                hw1 hw1Var5 = fs1Var.H3;
                                hw1Var5.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                hw1Var5.A0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat3.setDuration(250L);
                ofFloat3.setInterpolator(xc2.V);
                ofFloat3.start();
            } else if (ye2Var.L != 1.0f) {
                float f = hw1Var.qa;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, am.M(8.0f) + f);
                hw1Var.ta = ofFloat4;
                ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ds1
                    public final /* synthetic */ fs1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        fs1 fs1Var = this.b;
                        switch (b5) {
                            case 0:
                                hw1 hw1Var2 = fs1Var.H3;
                                hw1Var2.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                hw1Var2.A0.invalidate();
                                break;
                            case 1:
                                hw1 hw1Var3 = fs1Var.H3;
                                hw1Var3.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                hw1Var3.A0.invalidate();
                                break;
                            case 2:
                                hw1 hw1Var4 = fs1Var.H3;
                                hw1Var4.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                hw1Var4.A0.invalidate();
                                break;
                            default:
                                hw1 hw1Var5 = fs1Var.H3;
                                hw1Var5.qa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                hw1Var5.A0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat4.setDuration(200L);
                r63 r63Var = r63.f;
                ofFloat4.setInterpolator(r63Var);
                ofFloat4.start();
                final ye2 ye2Var4 = hw1Var.sa;
                jp1 jp1Var = new jp1(this, (byte) 6);
                AnimatorSet animatorSet2 = ye2Var4.K;
                if (animatorSet2 != null) {
                    animatorSet2.removeAllListeners();
                    ye2Var4.K.cancel();
                }
                ye2Var4.Z = jp1Var;
                ye2Var4.K = new AnimatorSet();
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(ye2Var4.L, 1.0f);
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: we2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        ye2 ye2Var5 = ye2Var4;
                        ye2Var5.getClass();
                        switch (b5) {
                            case 0:
                                ye2Var5.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ye2Var5.U.invalidate();
                                fs1 fs1Var = ye2Var5.b0;
                                if (fs1Var != null) {
                                    fs1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                ye2Var5.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                fs1 fs1Var2 = ye2Var5.b0;
                                if (fs1Var2 != null) {
                                    fs1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(ye2Var4.M, 0.0f);
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: we2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b3;
                        ye2 ye2Var5 = ye2Var4;
                        ye2Var5.getClass();
                        switch (b5) {
                            case 0:
                                ye2Var5.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ye2Var5.U.invalidate();
                                fs1 fs1Var = ye2Var5.b0;
                                if (fs1Var != null) {
                                    fs1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                ye2Var5.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                fs1 fs1Var2 = ye2Var5.b0;
                                if (fs1Var2 != null) {
                                    fs1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ye2Var4.K.addListener(new l91((Object) ye2Var4, (byte) 24));
                ye2Var4.K.playTogether(ofFloat5, ofFloat6);
                ye2Var4.K.setDuration(120L);
                ye2Var4.K.setInterpolator(r63Var);
                ye2Var4.K.start();
            } else {
                hw1Var.H4();
            }
        }
        if (!this.W1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) hw1Var).actionBar;
            if (aVar.C() || hw1Var.c8()) {
                return onTouchEvent;
            }
            J1(motionEvent);
            if (hw1Var.E9 || hw1Var.A9 || onTouchEvent) {
                return true;
            }
        }
        return false;
    }

    @Override // ye9
    public final void r1(View view, float f, float f2, boolean z) {
        x97 currentMessagesGroup;
        super.r1(view, f, f2, z);
        if (view instanceof td2) {
            td2 td2Var = (td2) view;
            ca7 messageObject = td2Var.getMessageObject();
            if (messageObject.J3() || messageObject.V2() || (currentMessagesGroup = td2Var.getCurrentMessagesGroup()) == null) {
                return;
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (childAt != view && (childAt instanceof td2)) {
                    td2 td2Var2 = (td2) childAt;
                    if (td2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                        td2Var2.setPressed(z);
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
        au9 h4;
        v9d v9dVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.H3.x9;
        if (view != null) {
            if ((view instanceof td2) && (h4 = ((td2) view).h4()) != null && (v9dVar = h4.g0) != null && h4.h0 && v9dVar.w && !v9dVar.E) {
                if (!v9dVar.x) {
                    return;
                }
                if (!v9dVar.y && (v9dVar.L & 3) != 1) {
                    return;
                }
            }
            J1(null);
        }
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.F3) {
            return;
        }
        qw1 qw1Var = this.H3.Sc;
        if (qw1Var.b != 0) {
            int childCount = qw1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                qw1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView
    public final void setItemAnimator(if9 if9Var) {
        if (this.W1) {
            return;
        }
        super.setItemAnimator(if9Var);
    }

    @Override // ye9, android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            hw1 hw1Var = this.H3;
            hw1Var.O7();
            hw1Var.Q7();
        }
    }
}
