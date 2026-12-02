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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class jr1 extends gu1 {
    public final vm4 A3;
    public final uua B3;
    public boolean C3;
    private Path D3;
    public boolean E3;
    public int F3;
    public final /* synthetic */ ov1 G3;
    public int g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final ArrayList l3;
    public int m3;
    public int n3;
    public int o3;
    public long p3;
    public float q3;
    public float r3;
    public boolean s3;
    public final float t3;
    public final Paint u3;
    public final Paint v3;
    public final vm4 w3;
    public final uua x3;
    public final vm4 y3;
    public final uua z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jr1(ov1 ov1Var, Context context, mv1 mv1Var) {
        super(ov1Var, context, mv1Var);
        this.G3 = ov1Var;
        this.h3 = new ArrayList();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = new ArrayList(10);
        this.t3 = 2000.0f;
        final byte b = 1;
        Paint paint = new Paint(1);
        this.u3 = paint;
        Paint paint2 = new Paint(1);
        this.v3 = paint2;
        vm4 vm4Var = new vm4(0.0f);
        this.w3 = vm4Var;
        uua uuaVar = new uua(vm4Var);
        uuaVar.h = 0.0f;
        uuaVar.g = 2000.0f;
        uuaVar.m = pp1.j(0.0f, 1500.0f, 1.0f);
        final byte b2 = 0;
        uuaVar.b(new yt3(this) { // from class: ir1
            public final /* synthetic */ jr1 b;

            {
                this.b = this;
            }

            @Override // yt3
            public final void a(uua uuaVar2, float f, float f2) {
                byte b3 = b2;
                jr1 jr1Var = this.b;
                switch (b3) {
                    case 0:
                        jr1Var.invalidate();
                        break;
                    case 1:
                        jr1Var.invalidate();
                        break;
                    default:
                        jr1Var.invalidate();
                        break;
                }
            }
        });
        this.x3 = uuaVar;
        vm4 vm4Var2 = new vm4(0.0f);
        this.y3 = vm4Var2;
        uua uuaVar2 = new uua(vm4Var2);
        uuaVar2.h = 0.0f;
        uuaVar2.m = pp1.j(0.0f, 400.0f, 0.5f);
        uuaVar2.b(new yt3(this) { // from class: ir1
            public final /* synthetic */ jr1 b;

            {
                this.b = this;
            }

            @Override // yt3
            public final void a(uua uuaVar22, float f, float f2) {
                byte b3 = b;
                jr1 jr1Var = this.b;
                switch (b3) {
                    case 0:
                        jr1Var.invalidate();
                        break;
                    case 1:
                        jr1Var.invalidate();
                        break;
                    default:
                        jr1Var.invalidate();
                        break;
                }
            }
        });
        this.z3 = uuaVar2;
        vm4 vm4Var3 = new vm4(0.0f);
        this.A3 = vm4Var3;
        uua uuaVar3 = new uua(vm4Var3);
        uuaVar3.h = 0.0f;
        uuaVar3.m = pp1.j(0.0f, 200.0f, 1.0f);
        final byte b3 = 2;
        uuaVar3.b(new yt3(this) { // from class: ir1
            public final /* synthetic */ jr1 b;

            {
                this.b = this;
            }

            @Override // yt3
            public final void a(uua uuaVar22, float f, float f2) {
                byte b32 = b3;
                jr1 jr1Var = this.b;
                switch (b32) {
                    case 0:
                        jr1Var.invalidate();
                        break;
                    case 1:
                        jr1Var.invalidate();
                        break;
                    default:
                        jr1Var.invalidate();
                        break;
                }
            }
        });
        this.B3 = uuaVar3;
        this.D3 = new Path();
        this.F3 = 0;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(gl.M(2.0f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(gl.M(2.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0459  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F1(Canvas canvas, RectF rectF) {
        int i;
        int i2;
        float f;
        ov1 ov1Var;
        float f2;
        int i3;
        float f3;
        int i4;
        u77 u77Var;
        int i5;
        ArrayList arrayList;
        t77 t77Var;
        boolean z;
        int i6;
        u77 currentMessagesGroup;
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
        jr1 jr1Var = this;
        Canvas canvas2 = canvas;
        int childCount = jr1Var.getChildCount();
        u77 u77Var2 = null;
        int i17 = 0;
        while (true) {
            i = 8;
            i2 = 2;
            f = 0.0f;
            ov1Var = jr1Var.G3;
            if (i17 >= childCount) {
                f2 = 1.0f;
                break;
            }
            View childAt = jr1Var.getChildAt(i17);
            f2 = 1.0f;
            if (childAt.getVisibility() != 4 && childAt.getVisibility() != 8 && !ov1Var.Xa(childAt, rectF)) {
                if (childAt instanceof gd2) {
                    canvas2.save();
                    canvas2.translate(childAt.getX(), childAt.getY());
                    ((gd2) childAt).a(canvas2);
                    canvas2.restore();
                } else if (ov1Var.D0.n && (childAt instanceof pq0)) {
                    float measuredHeight3 = ((((jr1Var.getMeasuredHeight() - ov1Var.R9) - ov1Var.ab) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + ov1Var.R9;
                    if (!((pq0) childAt).J && !ov1Var.A0.W1) {
                        if (childAt.getTop() > measuredHeight3) {
                            childAt.setTranslationY(measuredHeight3 - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else if (childAt instanceof lgc) {
                    float measuredHeight4 = ((((jr1Var.getMeasuredHeight() - ov1Var.R9) - ov1Var.ab) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + ov1Var.R9;
                    if (!((lgc) childAt).P && !ov1Var.A0.W1) {
                        if (childAt.getTop() > measuredHeight4) {
                            childAt.setTranslationY(measuredHeight4 - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else {
                    if (childAt instanceof yc2) {
                        yc2 yc2Var = (yc2) childAt;
                        u77 currentMessagesGroup2 = yc2Var.getCurrentMessagesGroup();
                        if (currentMessagesGroup2 == null || currentMessagesGroup2 != u77Var2) {
                            r77 currentPosition = yc2Var.getCurrentPosition();
                            q67 backgroundDrawable = yc2Var.getBackgroundDrawable();
                            if ((backgroundDrawable.f || yc2Var.B2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                                boolean z3 = yc2Var.x6;
                                atb atbVar = jr1Var.o2;
                                z2 = true;
                                if (z3 || yc2Var.y6) {
                                    i14 = i17;
                                    if (currentPosition == null) {
                                        Paint b1 = jr1Var.b1("paintChatMessageBackgroundSelected");
                                        mv1 mv1Var = ov1Var.Da;
                                        if ((mv1Var == null || !mv1Var.q) && b1 != null) {
                                            if (ov1Var.X7()) {
                                                measuredHeight = ov1Var.A0.getTop();
                                            } else {
                                                aVar = ((e) ov1Var).actionBar;
                                                measuredHeight = aVar.getMeasuredHeight();
                                            }
                                            float backgroundTranslationY = measuredHeight - ov1Var.m1.getBackgroundTranslationY();
                                            int backgroundSizeY = ov1Var.m1.getBackgroundSizeY();
                                            mv1 mv1Var2 = ov1Var.Da;
                                            if (mv1Var2 != null) {
                                                mv1Var2.c(yc2Var.getX(), backgroundTranslationY, jr1Var.getMeasuredWidth(), backgroundSizeY);
                                            } else {
                                                etb.q(yc2Var.getX(), backgroundTranslationY, jr1Var.getMeasuredWidth(), backgroundSizeY);
                                            }
                                        } else {
                                            b1 = etb.a2;
                                            b1.setColor(etb.v0(etb.yd, atbVar));
                                        }
                                        Paint paint = b1;
                                        canvas2.save();
                                        canvas2.translate(0.0f, yc2Var.getTranslationY());
                                        int alpha = paint.getAlpha();
                                        paint.setAlpha((int) (yc2Var.getAlpha() * yc2Var.getHighlightAlpha() * alpha));
                                        canvas2.drawRect(0.0f, yc2Var.getTop(), jr1Var.getMeasuredWidth(), yc2Var.getBottom(), paint);
                                        paint.setAlpha(alpha);
                                        canvas2.restore();
                                    }
                                } else {
                                    int y = (int) yc2Var.getY();
                                    canvas2.save();
                                    if (currentPosition == null) {
                                        i15 = yc2Var.getMeasuredHeight();
                                        i14 = i17;
                                    } else {
                                        int measuredHeight5 = yc2Var.getMeasuredHeight() + y;
                                        long j = 0;
                                        float f4 = 0.0f;
                                        int i18 = 0;
                                        while (i18 < childCount) {
                                            View childAt2 = jr1Var.getChildAt(i18);
                                            int i19 = i17;
                                            if (childAt2 instanceof yc2) {
                                                yc2 yc2Var2 = (yc2) childAt2;
                                                if (yc2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                                    q67 backgroundDrawable2 = yc2Var2.getBackgroundDrawable();
                                                    i16 = i18;
                                                    y = Math.min(y, (int) yc2Var2.getY());
                                                    measuredHeight5 = Math.max(measuredHeight5, yc2Var2.getMeasuredHeight() + ((int) yc2Var2.getY()));
                                                    long j2 = backgroundDrawable2.l;
                                                    if (j2 > j) {
                                                        j = j2;
                                                        f = yc2Var2.getX() + backgroundDrawable2.h;
                                                        f4 = yc2Var2.getY() + backgroundDrawable2.i;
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
                                    canvas2.clipRect(0, y, jr1Var.getMeasuredWidth(), i20);
                                    Paint b12 = jr1Var.b1("paintChatMessageBackgroundSelected");
                                    mv1 mv1Var3 = ov1Var.Da;
                                    if (mv1Var3 == null || mv1Var3.q || b12 == null) {
                                        backgroundDrawable.b = null;
                                        backgroundDrawable.a.setColor(etb.v0(etb.yd, atbVar));
                                    } else {
                                        backgroundDrawable.b = b12;
                                        if (ov1Var.X7()) {
                                            measuredHeight2 = ov1Var.A0.getTop();
                                        } else {
                                            aVar2 = ((e) ov1Var).actionBar;
                                            measuredHeight2 = aVar2.getMeasuredHeight();
                                        }
                                        float backgroundTranslationY2 = measuredHeight2 - ov1Var.m1.getBackgroundTranslationY();
                                        int backgroundSizeY2 = ov1Var.m1.getBackgroundSizeY();
                                        mv1 mv1Var4 = ov1Var.Da;
                                        if (mv1Var4 != null) {
                                            mv1Var4.c(yc2Var.getX(), backgroundTranslationY2, jr1Var.getMeasuredWidth(), backgroundSizeY2);
                                        } else {
                                            etb.q(yc2Var.getX(), backgroundTranslationY2, jr1Var.getMeasuredWidth(), backgroundSizeY2);
                                        }
                                    }
                                    backgroundDrawable.setBounds(0, y, jr1Var.getMeasuredWidth(), i20);
                                    backgroundDrawable.draw(canvas2);
                                    canvas2.restore();
                                }
                            } else {
                                i14 = i17;
                                z2 = true;
                            }
                            u77Var2 = currentMessagesGroup2;
                        } else {
                            i14 = i17;
                            z2 = true;
                        }
                        if (ov1Var.b9 != yc2Var && currentMessagesGroup2 == null && yc2Var.L0()) {
                            canvas2.save();
                            canvas2.translate(yc2Var.getX(), yc2Var.getY() + yc2Var.getPaddingTop());
                            if (yc2Var.getScaleX() != 1.0f) {
                                canvas2.scale(yc2Var.getScaleX(), yc2Var.getScaleY(), yc2Var.getPivotX(), yc2Var.getHeight() >> 1);
                            }
                            yc2Var.M0(canvas2, z2, false);
                            canvas2.restore();
                        }
                    } else {
                        i14 = i17;
                        if (childAt instanceof rl1) {
                            rl1 rl1Var = (rl1) childAt;
                            if (rl1Var.R()) {
                                canvas2.save();
                                canvas2.translate(rl1Var.getX(), rl1Var.getY() + rl1Var.getPaddingTop());
                                canvas2.scale(rl1Var.getScaleX(), rl1Var.getScaleY(), rl1Var.getMeasuredWidth() / 2.0f, rl1Var.getMeasuredHeight() / 2.0f);
                                canvas2.translate(ov1Var.n7() / 2.0f, 0.0f);
                                rl1Var.G(canvas2, true);
                                rl1Var.J(canvas2, true);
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
        View view = ov1Var.b9;
        u77 currentMessagesGroup3 = view instanceof yc2 ? ((yc2) view).getCurrentMessagesGroup() : null;
        int i21 = 0;
        while (i21 < 3) {
            ArrayList arrayList2 = jr1Var.l3;
            arrayList2.clear();
            if (i21 != i2 || ov1Var.A0.W1) {
                int i22 = 0;
                while (i22 < childCount) {
                    View childAt3 = ov1Var.A0.getChildAt(i22);
                    if (childAt3 instanceof yc2) {
                        yc2 yc2Var3 = (yc2) childAt3;
                        if (childAt3.getY() <= ov1Var.A0.getHeight() && childAt3.getY() + childAt3.getHeight() >= f && yc2Var3.getVisibility() != i && (currentMessagesGroup = yc2Var3.getCurrentMessagesGroup()) != null) {
                            t77 t77Var2 = currentMessagesGroup.m;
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
                            if ((i21 != i7 || t77Var2.i) && ((i21 != 0 || !yc2Var3.getMessageObject().Z) && (i21 != 1 || yc2Var3.getMessageObject().Z))) {
                                boolean z4 = yc2Var3.Ma;
                                if (i21 == i2) {
                                    if (!z4) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                        t77Var2.a = 0;
                                        t77Var2.b = 0;
                                        t77Var2.c = 0;
                                        t77Var2.d = 0;
                                        t77Var2.l = false;
                                        t77Var2.k = false;
                                        t77Var2.m = yc2Var3;
                                        arrayList2.add(currentMessagesGroup);
                                    }
                                    t77Var2.k = yc2Var3.L2();
                                    t77Var2.l = yc2Var3.K2();
                                    backgroundDrawableLeft = yc2Var3.getBackgroundDrawableLeft() + yc2Var3.getLeft();
                                    backgroundDrawableRight = yc2Var3.getBackgroundDrawableRight() + yc2Var3.getLeft();
                                    int backgroundDrawableTop = yc2Var3.getBackgroundDrawableTop() + yc2Var3.getPaddingTop() + yc2Var3.getTop();
                                    int backgroundDrawableBottom = yc2Var3.getBackgroundDrawableBottom() + yc2Var3.getPaddingTop() + yc2Var3.getTop();
                                    if ((yc2Var3.getCurrentPosition().l & 4) == 0) {
                                        backgroundDrawableTop -= gl.M(10.0f);
                                    }
                                    i8 = backgroundDrawableTop;
                                    if ((yc2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = gl.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    i9 = backgroundDrawableBottom;
                                    if (yc2Var3.Ma) {
                                        t77Var2.m = yc2Var3;
                                    }
                                    i10 = t77Var2.b;
                                    if (i10 != 0 || i8 < i10) {
                                        t77Var2.b = i8;
                                    }
                                    i11 = t77Var2.d;
                                    if (i11 != 0 || i9 > i11) {
                                        t77Var2.d = i9;
                                    }
                                    i12 = t77Var2.a;
                                    if (i12 != 0 || backgroundDrawableLeft < i12) {
                                        t77Var2.a = backgroundDrawableLeft;
                                    }
                                    i13 = t77Var2.c;
                                    if (i13 != 0 || backgroundDrawableRight > i13) {
                                        t77Var2.c = backgroundDrawableRight;
                                    }
                                } else {
                                    if (z4) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                    }
                                    t77Var2.k = yc2Var3.L2();
                                    t77Var2.l = yc2Var3.K2();
                                    backgroundDrawableLeft = yc2Var3.getBackgroundDrawableLeft() + yc2Var3.getLeft();
                                    backgroundDrawableRight = yc2Var3.getBackgroundDrawableRight() + yc2Var3.getLeft();
                                    int backgroundDrawableTop2 = yc2Var3.getBackgroundDrawableTop() + yc2Var3.getPaddingTop() + yc2Var3.getTop();
                                    int backgroundDrawableBottom2 = yc2Var3.getBackgroundDrawableBottom() + yc2Var3.getPaddingTop() + yc2Var3.getTop();
                                    if ((yc2Var3.getCurrentPosition().l & 4) == 0) {
                                    }
                                    i8 = backgroundDrawableTop2;
                                    if ((yc2Var3.getCurrentPosition().l & 8) == 0) {
                                    }
                                    i9 = backgroundDrawableBottom2;
                                    if (yc2Var3.Ma) {
                                    }
                                    i10 = t77Var2.b;
                                    if (i10 != 0) {
                                    }
                                    t77Var2.b = i8;
                                    i11 = t77Var2.d;
                                    if (i11 != 0) {
                                    }
                                    t77Var2.d = i9;
                                    i12 = t77Var2.a;
                                    if (i12 != 0) {
                                    }
                                    t77Var2.a = backgroundDrawableLeft;
                                    i13 = t77Var2.c;
                                    if (i13 != 0) {
                                    }
                                    t77Var2.c = backgroundDrawableRight;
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
                    u77 u77Var3 = (u77) arrayList2.get(i23);
                    t77 t77Var3 = u77Var3.m;
                    ArrayList arrayList3 = u77Var3.d;
                    float U1 = t77Var3.m.U1(true);
                    float f5 = t77Var3.a + U1 + t77Var3.e;
                    float f6 = t77Var3.b + t77Var3.f;
                    float f7 = t77Var3.g + t77Var3.c + U1;
                    float f8 = t77Var3.d + t77Var3.h;
                    if (!t77Var3.j) {
                        f6 += t77Var3.m.getTranslationY();
                        f8 += t77Var3.m.getTranslationY();
                    }
                    float f9 = f6;
                    if (f8 > gl.M(20.0f) + ov1Var.A0.getMeasuredHeight()) {
                        f8 = gl.M(20.0f) + ov1Var.A0.getMeasuredHeight();
                    }
                    boolean z5 = (t77Var3.m.getScaleX() == f2 && t77Var3.m.getScaleY() == f2) ? false : true;
                    if (z5) {
                        canvas2.save();
                        u77Var = u77Var3;
                        i5 = i21;
                        arrayList = arrayList2;
                        canvas2.scale(t77Var3.m.getScaleX(), t77Var3.m.getScaleY(), pp1.z(f7, f5, 2.0f, f5), pp1.z(f8, f9, 2.0f, f9));
                    } else {
                        u77Var = u77Var3;
                        i5 = i21;
                        arrayList = arrayList2;
                    }
                    int size = arrayList3.size();
                    int i24 = 0;
                    while (true) {
                        if (i24 >= size) {
                            t77Var = t77Var3;
                            z = true;
                            break;
                        }
                        z77 z77Var = (z77) arrayList3.get(i24);
                        t77Var = t77Var3;
                        if (ov1Var.o6[z77.B0(z77Var.k) == ov1Var.l6 ? (char) 0 : (char) 1].indexOfKey(z77Var.e1()) < 0) {
                            z = false;
                            break;
                        } else {
                            i24++;
                            t77Var3 = t77Var;
                        }
                    }
                    float f10 = f8;
                    ov1 ov1Var2 = ov1Var;
                    boolean z6 = z;
                    u77 u77Var4 = u77Var;
                    t77Var.m.K0(canvas, (int) f5, (int) f9, (int) f7, (int) f8, t77Var.k, t77Var.l, z6, 0);
                    if (u77Var4 != currentMessagesGroup3) {
                        t77Var.m = null;
                    }
                    t77Var.o = u77Var4.c;
                    if (z5) {
                        canvas.restore();
                        for (int i25 = 0; i25 < childCount; i25++) {
                            View childAt4 = ov1Var2.A0.getChildAt(i25);
                            if (childAt4 instanceof yc2) {
                                yc2 yc2Var4 = (yc2) childAt4;
                                if (yc2Var4.getCurrentMessagesGroup() == u77Var4) {
                                    int left = yc2Var4.getLeft();
                                    int top = yc2Var4.getTop();
                                    childAt4.setPivotX(((f7 - f5) / 2.0f) + (f5 - left));
                                    childAt4.setPivotY(((f10 - f9) / 2.0f) + (f9 - top));
                                }
                            }
                        }
                    }
                    i23++;
                    canvas2 = canvas;
                    ov1Var = ov1Var2;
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
            ov1Var = ov1Var;
            i = i3;
            f = f3;
            i2 = i4;
            i21++;
            jr1Var = this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G1(Canvas canvas, RectF rectF) {
        float f;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = this.h3;
        int size = arrayList3.size();
        ov1 ov1Var = this.G3;
        boolean z = 1;
        boolean z2 = false;
        if (size > 0) {
            for (int i = 0; i < size; i++) {
                yc2 yc2Var = (yc2) arrayList3.get(i);
                if (!ov1Var.Xa(yc2Var, rectF)) {
                    canvas.save();
                    canvas.translate(yc2Var.U1(false) + yc2Var.getLeft(), yc2Var.getY() + yc2Var.getPaddingTop());
                    yc2Var.A1(yc2Var.a() ? yc2Var.getAlpha() : 1.0f, canvas, true);
                    canvas.restore();
                }
            }
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.i3;
        int size2 = arrayList4.size();
        if (size2 > 0) {
            for (int i2 = 0; i2 < size2; i2++) {
                yc2 yc2Var2 = (yc2) arrayList4.get(i2);
                if (!ov1Var.Xa(yc2Var2, rectF)) {
                    float U1 = yc2Var2.U1(false) + yc2Var2.getLeft();
                    float y = yc2Var2.getY() + yc2Var2.getPaddingTop();
                    float alpha = yc2Var2.a() ? yc2Var2.getAlpha() : 1.0f;
                    canvas.save();
                    canvas.translate(U1, y);
                    yc2Var2.setInvalidatesParent(true);
                    yc2Var2.h1(canvas, alpha);
                    yc2Var2.setInvalidatesParent(false);
                    canvas.restore();
                }
            }
            arrayList4.clear();
        }
        ArrayList arrayList5 = this.j3;
        int size3 = arrayList5.size();
        if (size3 > 0) {
            int i3 = 0;
            while (i3 < size3) {
                yc2 yc2Var3 = (yc2) arrayList5.get(i3);
                if (ov1Var.Xa(yc2Var3, rectF)) {
                    arrayList2 = arrayList5;
                } else {
                    boolean z3 = (yc2Var3.getCurrentPosition() == null || (yc2Var3.getCurrentPosition().l & z) != 0) ? z2 : z;
                    float alpha2 = yc2Var3.a() ? yc2Var3.getAlpha() : 1.0f;
                    float U12 = yc2Var3.U1(z2) + yc2Var3.getLeft();
                    float y2 = yc2Var3.getY() + yc2Var3.getPaddingTop();
                    canvas.save();
                    u77 currentMessagesGroup = yc2Var3.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        t77 t77Var = currentMessagesGroup.m;
                        if (t77Var.j) {
                            float U13 = yc2Var3.U1(z);
                            float f2 = t77Var.a + U13 + t77Var.e;
                            arrayList2 = arrayList5;
                            float f3 = t77Var.b + t77Var.f;
                            float f4 = t77Var.c + U13 + t77Var.g;
                            float f5 = t77Var.d + t77Var.h;
                            if (!t77Var.j) {
                                f3 += yc2Var3.getTranslationY();
                                f5 += yc2Var3.getTranslationY();
                            }
                            canvas.clipRect(f2 + gl.M(8.0f), f3 + gl.M(8.0f), f4 - gl.M(8.0f), f5 - gl.M(8.0f));
                            if (yc2Var3.getTransitionParams().w0) {
                                canvas.translate(U12, y2);
                                yc2Var3.setInvalidatesParent(true);
                                yc2Var3.Q0(alpha2, canvas, z3);
                                yc2Var3.setInvalidatesParent(false);
                            }
                            canvas.restore();
                        }
                    }
                    arrayList2 = arrayList5;
                    if (yc2Var3.getTransitionParams().w0) {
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
        ArrayList arrayList6 = this.k3;
        int size4 = arrayList6.size();
        if (size4 > 0) {
            int i4 = 0;
            while (i4 < size4) {
                yc2 yc2Var4 = (yc2) arrayList6.get(i4);
                if (ov1Var.Xa(yc2Var4, rectF)) {
                    arrayList = arrayList6;
                } else {
                    boolean z4 = yc2Var4.getCurrentPosition() != null && (yc2Var4.getCurrentPosition().l & 1) == 0;
                    float alpha3 = yc2Var4.a() ? yc2Var4.getAlpha() : 1.0f;
                    float U14 = yc2Var4.U1(false) + yc2Var4.getLeft();
                    float y3 = yc2Var4.getY() + yc2Var4.getPaddingTop();
                    canvas.save();
                    u77 currentMessagesGroup2 = yc2Var4.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 != null) {
                        t77 t77Var2 = currentMessagesGroup2.m;
                        if (t77Var2.j) {
                            float U15 = yc2Var4.U1(true);
                            float f6 = t77Var2.a + U15 + t77Var2.e;
                            float f7 = t77Var2.b + t77Var2.f;
                            float f8 = t77Var2.c + U15 + t77Var2.g;
                            arrayList = arrayList6;
                            float f9 = t77Var2.d + t77Var2.h;
                            if (!t77Var2.j) {
                                f7 += yc2Var4.getTranslationY();
                                f9 += yc2Var4.getTranslationY();
                            }
                            canvas.clipRect(f6 + gl.M(f), f7 + gl.M(f), f8 - gl.M(f), f9 - gl.M(f));
                            if (!z4 && yc2Var4.getTransitionParams().w0) {
                                canvas.translate(U14, y3);
                                yc2Var4.setInvalidatesParent(true);
                                yc2Var4.q1(canvas, alpha3, null);
                                yc2Var4.V0(canvas, alpha3);
                                yc2Var4.setInvalidatesParent(false);
                            }
                            canvas.restore();
                        }
                    }
                    arrayList = arrayList6;
                    if (!z4) {
                        canvas.translate(U14, y3);
                        yc2Var4.setInvalidatesParent(true);
                        yc2Var4.q1(canvas, alpha3, null);
                        yc2Var4.V0(canvas, alpha3);
                        yc2Var4.setInvalidatesParent(false);
                    }
                    canvas.restore();
                }
                i4++;
                arrayList6 = arrayList;
            }
            arrayList6.clear();
        }
    }

    public final void H1(boolean z) {
        float f;
        VelocityTracker velocityTracker;
        ov1 ov1Var = this.G3;
        if (!z || (velocityTracker = ov1Var.D9) == null) {
            f = 0.0f;
        } else {
            velocityTracker.computeCurrentVelocity(1000);
            f = ov1Var.D9.getXVelocity();
        }
        VelocityTracker velocityTracker2 = ov1Var.D9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            ov1Var.D9 = null;
        }
        ov1Var.A9 = false;
        ov1Var.C0.R = true;
        s5c s5cVar = ov1Var.n0;
        if (s5cVar != null) {
            s5cVar.settle(f);
        }
    }

    public final void I1(MotionEvent motionEvent) {
        TLRPC.Chat chat;
        u77 T6;
        z77 z77Var;
        boolean z;
        ArrayList arrayList;
        TLRPC.Chat chat2;
        boolean z2;
        ov1 ov1Var = this.G3;
        if (motionEvent != null) {
            ov1Var.R4 = true;
        }
        if (ov1Var.k8() && ov1Var.x9 == null) {
            if (motionEvent == null) {
                if (ov1Var.A9) {
                    H1(false);
                }
                ov1Var.z9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) ov1Var).inPreviewMode;
                    boolean z3 = (z2 || ov1Var.A7() || motionEvent.getX() < ((float) getMeasuredWidth()) * 0.55f) ? false : true;
                    ov1Var.z9 = z3;
                    if (z3) {
                        ov1Var.A9 = false;
                        ov1Var.B9 = motionEvent.getX();
                        ov1Var.C9 = motionEvent.getY();
                        VelocityTracker velocityTracker = ov1Var.D9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        ov1Var.D9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                    ov1Var.A9 = false;
                } else if (ov1Var.z9 || ov1Var.A9) {
                    if (actionMasked != 2) {
                        if (actionMasked == 1 || actionMasked == 3) {
                            if (ov1Var.A9) {
                                VelocityTracker velocityTracker2 = ov1Var.D9;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.addMovement(motionEvent);
                                }
                                H1(actionMasked == 1);
                            }
                            ov1Var.z9 = false;
                            return;
                        }
                        return;
                    }
                    VelocityTracker velocityTracker3 = ov1Var.D9;
                    if (velocityTracker3 != null) {
                        velocityTracker3.addMovement(motionEvent);
                    }
                    float x = motionEvent.getX() - ov1Var.B9;
                    float abs = Math.abs(motionEvent.getY() - ov1Var.C9);
                    if (!ov1Var.z9 || ov1Var.A9 || getScrollState() != 0 || x > (-gl.a1(true, 0.4f)) || Math.abs(x) / 3.0f <= abs || ov1Var.C6() == null) {
                        if (ov1Var.A9) {
                            ov1Var.n0.setProgress((-(motionEvent.getX() - ov1Var.B9)) / ov1Var.n0.getContentWidth());
                            return;
                        }
                        return;
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    super.onInterceptTouchEvent(obtain2);
                    obtain2.recycle();
                    ov1Var.C0.R = false;
                    ov1Var.z9 = false;
                    ov1Var.A9 = true;
                    ov1Var.B9 = motionEvent.getX();
                    s5c s5cVar = ov1Var.n0;
                    ValueAnimator valueAnimator = s5cVar.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        s5cVar.K = null;
                    }
                    gl.u1(ov1Var.m1);
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        return;
                    }
                    return;
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !ov1Var.E9 && !ov1Var.y9 && ov1Var.x9 == null) {
            z = ((e) ov1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof yc2)) {
                    if (!(pressedChildView instanceof rl1)) {
                        return;
                    }
                    rl1 rl1Var = (rl1) pressedChildView;
                    float x2 = motionEvent.getX() - pressedChildView.getX();
                    float y = motionEvent.getY() - pressedChildView.getY();
                    if (!rl1Var.T()) {
                        return;
                    }
                    iuc iucVar = rl1Var.J0;
                    float f = (x2 - rl1Var.L0) - (rl1Var.k0 / 2.0f);
                    float paddingTop = (y - rl1Var.M0) - rl1Var.getPaddingTop();
                    huc hucVar = iucVar.m;
                    if (hucVar != null && hucVar.n && iucVar.w.contains((int) f, (int) paddingTop)) {
                        return;
                    }
                }
                if (ov1Var.x9 != null) {
                    ov1Var.Ac(0.0f);
                }
                ov1Var.x9 = pressedChildView;
                z77 p7 = ov1Var.p7();
                boolean O4 = ov1Var.O4(p7);
                int i = ov1Var.g4;
                if ((i != 0 && i != 5 && i != 8 && (i != 3 || ov1Var.s4 != ov1Var.getUserConfig().e())) || (((arrayList = ov1Var.p4) != null && arrayList.contains(p7)) || ((ov1Var.Z6(p7) == 1 && (z77.B0(p7.k) == ov1Var.d7 || p7.l5())) || ((ov1Var.h == null && p7.e1() < 0) || (((chat2 = ov1Var.e) != null && ae2.c0(chat2) && !O4) || ov1Var.A7() || (z77.c3(p7.k) && p7.N3())))))) {
                    ov1Var.Ac(0.0f);
                    ov1Var.x9 = null;
                    return;
                } else {
                    this.o3 = motionEvent.getPointerId(0);
                    ov1Var.y9 = true;
                    this.m3 = (int) motionEvent.getX();
                    this.n3 = (int) motionEvent.getY();
                    return;
                }
            }
        }
        if (ov1Var.x9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.o3) {
            int max = Math.max(gl.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.m3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.n3);
            if (getScrollState() == 0 && ov1Var.y9 && !ov1Var.E9 && max <= (-gl.a1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                ov1Var.x9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                ov1Var.C0.R = false;
                ov1Var.y9 = false;
                ov1Var.E9 = true;
                this.m3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            }
            if (ov1Var.E9) {
                if (Math.abs(max) < gl.M(50.0f)) {
                    this.s3 = false;
                } else if (!this.s3) {
                    try {
                        performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    this.s3 = true;
                }
                float f2 = max;
                ov1Var.Ac(f2);
                z77 p72 = ov1Var.p7();
                if (p72 != null && (p72.g4() || z77.K4(p72.k))) {
                    ov1Var.ud(false, false);
                }
                View view = ov1Var.x9;
                if (view instanceof yc2) {
                    J1((yc2) view, f2);
                }
                invalidate();
                return;
            }
            return;
        }
        if (ov1Var.x9 != null) {
            if (motionEvent != null) {
                if (motionEvent.getPointerId(0) != this.o3) {
                    return;
                }
                if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1 && motionEvent.getAction() != 6) {
                    return;
                }
            }
            if (motionEvent != null && motionEvent.getAction() != 3) {
                View view2 = ov1Var.x9;
                if (Math.abs(view2 instanceof yc2 ? ((yc2) view2).U1(false) : view2 instanceof rl1 ? ((rl1) view2).getWalletSlidingOffset() : 0.0f) >= gl.M(50.0f)) {
                    z77 p73 = ov1Var.p7();
                    boolean O42 = ov1Var.O4(p73);
                    es1 es1Var = ov1Var.d1;
                    if ((es1Var == null || es1Var.getVisibility() != 0 || ((ov1Var.X0 && O42) || p73.X1)) && ((chat = ov1Var.e) == null || ((!ae2.r0(chat) || ov1Var.j8()) && ((!ae2.T(ov1Var.e) || ae2.w(5, ov1Var.e) || ov1Var.e.megagroup) && ae2.n(ov1Var.e))))) {
                        ov1Var.cc(ov1Var.p7());
                    } else {
                        if (p73.c1() != 0 && (T6 = ov1Var.T6(p73.c1())) != null && (z77Var = T6.h) != null) {
                            p73 = z77Var;
                        }
                        ov1Var.F5 = p73;
                        Bundle j = nf4.j(3, "onlySelect", "dialogsType", true);
                        j.putBoolean("quote", true);
                        j.putBoolean("reply_to", true);
                        ov1Var.Wa(j, p73);
                        j.putInt("messagesCount", 1);
                        j.putBoolean("canSelectTopics", true);
                        yk3 yk3Var = new yk3(j);
                        yk3Var.E2 = ov1Var;
                        ov1Var.presentFragment(yk3Var);
                    }
                }
            }
            View view3 = ov1Var.x9;
            float slidingOffsetX = view3 instanceof yc2 ? ((yc2) view3).getSlidingOffsetX() : view3 instanceof rl1 ? ((rl1) view3).getWalletSlidingOffset() : 0.0f;
            this.r3 = slidingOffsetX;
            if (slidingOffsetX == 0.0f) {
                ov1Var.x9 = null;
            }
            this.p3 = System.currentTimeMillis();
            this.q3 = 0.0f;
            invalidate();
            ov1Var.y9 = false;
            ov1Var.E9 = false;
            ov1Var.C0.R = true;
        }
    }

    @Override // ub9
    public final boolean J0(View view) {
        return (view.getVisibility() == 4 || view.getVisibility() == 8) ? false : true;
    }

    public final void J1(yc2 yc2Var, float f) {
        u77 currentMessagesGroup = yc2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != yc2Var && (childAt instanceof yc2)) {
                yc2 yc2Var2 = (yc2) childAt;
                if (yc2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    yc2Var2.setSlidingOffset(f);
                    yc2Var2.invalidate();
                }
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final AccessibilityNodeInfo createAccessibilityNodeInfo() {
        if (this.G3.h != null) {
            return null;
        }
        return super.createAccessibilityNodeInfo();
    }

    @Override // ub9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ov1 ov1Var = this.G3;
        ov1Var.L8 = null;
        canvas.save();
        this.F1.setEmpty();
        if (ov1Var.ma != 0.0f) {
            int save = canvas.save();
            float measuredHeight = (-ov1Var.ma) - (ov1Var.ta != 0.0f ? (ov1Var.A0.getMeasuredHeight() - ov1Var.ma) * ov1Var.ta : 0.0f);
            ov1Var.Ya = measuredHeight;
            canvas.translate(0.0f, measuredHeight);
            F1(canvas, null);
            super.dispatchDraw(canvas);
            G1(canvas, null);
            canvas.restoreToCount(save);
        } else {
            F1(canvas, null);
            super.dispatchDraw(canvas);
            G1(canvas, null);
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
        throw new UnsupportedOperationException("Method not decompiled: jr1.draw(android.graphics.Canvas):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x0289, code lost:
    
        if ((r4 & 1) != 0) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x023b, code lost:
    
        if (r8.c != 0) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x022e, code lost:
    
        if (r7.getTransitionParams().x0 != false) goto L134;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0600  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0640  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0650  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00aa A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0197  */
    /* JADX WARN: Type inference failed for: r0v44, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v45, types: [pn5] */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v53, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v54, types: [pn5] */
    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yc2 yc2Var;
        boolean z;
        yc2 yc2Var2;
        rl1 rl1Var;
        int i;
        u77 u77Var;
        int i2;
        boolean z2;
        float f;
        boolean z3;
        float f2;
        boolean z4;
        float f3;
        boolean z5;
        boolean z6;
        int paddingTop;
        yc2 yc2Var3;
        float f4;
        float checkBoxTranslation;
        int layoutHeight;
        float f5;
        int b;
        u77 u77Var2;
        int top;
        ?? r0;
        float checkBoxTranslation2;
        int b2;
        int i3;
        float x;
        float y;
        byte b3;
        z77 z77Var;
        ov1 ov1Var = this.G3;
        if (ov1Var.g8()) {
            invalidate();
        }
        boolean z7 = view == ov1Var.b9;
        boolean z8 = view instanceof yc2;
        if (z8) {
            yc2Var = (yc2) view;
            z = yc2Var.vb.x0;
        } else {
            yc2Var = null;
            z = false;
        }
        if ((!wra.l0 && ((view.getY() > getMeasuredHeight() || view.getY() + view.getMeasuredHeight() < 0.0f) && !z)) || view.getVisibility() == 4 || view.getVisibility() == 8) {
            z7 = true;
        }
        if (z8) {
            yc2Var2 = (yc2) view;
            if (ov1Var.F6.contains(yc2Var2)) {
                z7 = true;
            }
            r77 currentPosition = yc2Var2.getCurrentPosition();
            u77Var = yc2Var2.getCurrentMessagesGroup();
            if (currentPosition != null) {
                int i4 = currentPosition.e;
                int i5 = currentPosition.i;
                if (i4 != i5 && i5 == 1000 && currentPosition.m == null && u77Var.b) {
                    i = yc2Var2.getBackgroundDrawableLeft();
                    i2 = 0;
                    b3 = yc2Var2.M1;
                    if (b3 != 7) {
                    }
                    ov1Var.L8 = yc2Var2;
                    if (!z7) {
                    }
                    if (z7) {
                    }
                    rl1Var = null;
                } else if (currentPosition.m != null) {
                    i2 = view.getBottom() - gl.M((yc2Var2.K2() ? 1 : 0) + 1);
                    i = 0;
                    b3 = yc2Var2.M1;
                    if ((b3 != 7 || b3 == 4) && (z77Var = yc2Var2.Q5) != null && z77Var.D != 5 && MediaController.z().H(yc2Var2.Q5)) {
                        ov1Var.L8 = yc2Var2;
                    }
                    if (!z7) {
                        View view2 = ov1Var.b9;
                        if (view2 instanceof yc2) {
                            yc2 yc2Var4 = (yc2) view2;
                            if (yc2Var4.getCurrentMessagesGroup() != null && yc2Var4.getCurrentMessagesGroup() == u77Var) {
                                z7 = true;
                            }
                        }
                    }
                    if (z7) {
                        yc2Var2.getPhotoImage().getClass();
                    }
                    rl1Var = null;
                }
            }
            i = 0;
            i2 = 0;
            b3 = yc2Var2.M1;
            if (b3 != 7) {
            }
            ov1Var.L8 = yc2Var2;
            if (!z7) {
            }
            if (z7) {
            }
            rl1Var = null;
        } else {
            if (view instanceof rl1) {
                rl1Var = (rl1) view;
                yc2Var2 = null;
            } else {
                yc2Var2 = null;
                rl1Var = null;
            }
            i = 0;
            u77Var = null;
            i2 = 0;
        }
        if (i != 0) {
            canvas.save();
        } else if (i2 != 0) {
            canvas.save();
        }
        if (z7) {
            z7 = false;
        }
        if (z7) {
            z2 = true;
            f = 0.0f;
            z3 = false;
        } else {
            boolean z9 = (yc2Var2 == null || yc2Var2.vb.w1 || u77Var == null || !u77Var.m.j) ? false : true;
            if (z9) {
                canvas.save();
                float U1 = yc2Var2.U1(true);
                t77 t77Var = u77Var.m;
                z2 = true;
                float f6 = t77Var.c + U1;
                f = 0.0f;
                canvas.clipRect(t77Var.a + U1 + t77Var.e + gl.M(4.0f), t77Var.b + t77Var.f + gl.M(4.0f), (f6 + t77Var.g) - gl.M(4.0f), (t77Var.d + t77Var.h) - gl.M(4.0f));
            } else {
                z2 = true;
                f = 0.0f;
            }
            if (yc2Var2 != null) {
                fd2 fd2Var = yc2Var2.vb;
                if (fd2Var.w1) {
                    canvas.save();
                    canvas.translate(yc2Var2.getX(), yc2Var2.getY());
                    yc2Var2.d1(canvas);
                    canvas.restore();
                    z3 = fd2Var.h;
                } else if (z9) {
                    z3 = super.drawChild(canvas, view, j);
                }
                if (z9) {
                    canvas.restore();
                }
                if (yc2Var2 == null && yc2Var2.l2()) {
                    canvas.save();
                    canvas.translate(yc2Var2.getX(), yc2Var2.getPaddingTopAnimated() + yc2Var2.getY());
                    yc2Var2.i1(canvas);
                    canvas.restore();
                } else if (rl1Var != null) {
                    canvas.save();
                    canvas.translate(rl1Var.getX(), rl1Var.getY());
                    rl1Var.I(canvas);
                    canvas.restore();
                }
            }
            z3 = super.drawChild(canvas, view, j);
            if (z9) {
            }
            if (yc2Var2 == null) {
            }
            if (rl1Var != null) {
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
        if (yc2Var2 != null) {
            yc2Var2.S0(canvas);
        }
        if (view.getTranslationY() != f2) {
            canvas.restore();
        }
        if (view.getTranslationY() != f2) {
            canvas.save();
            canvas.translate(f2, view.getTranslationY());
        }
        if (yc2Var2 != null) {
            z77 messageObject = yc2Var2.getMessageObject();
            r77 currentPosition2 = yc2Var2.getCurrentPosition();
            if (!z7) {
                if (currentPosition2 != null) {
                    if (!currentPosition2.h) {
                        if (currentPosition2.a == 0) {
                        }
                        if (currentPosition2 == null || yc2Var2.getTransitionParams().D0 || yc2Var2.getTransitionParams().x0) {
                            if (currentPosition2 != null || (currentPosition2.l & yc2Var2.E()) != 0) {
                                this.j3.add(yc2Var2);
                            }
                            if (currentPosition2 != null) {
                                int i6 = currentPosition2.l;
                                if ((i6 & 8) != 0) {
                                }
                            }
                            this.k3.add(yc2Var2);
                        }
                        if (ov1Var.K8 != null && ((messageObject.g4() || z77.K4(messageObject.k)) && !messageObject.S4() && MediaController.z().H(messageObject))) {
                            ImageReceiver photoImage = yc2Var2.getPhotoImage();
                            x = yc2Var2.getX() + photoImage.L0;
                            y = (ov1Var.A0.getY() + ((yc2Var2.getY() + yc2Var2.getPaddingTop()) + photoImage.M0)) - ov1Var.K8.getTop();
                            if (ov1Var.K8.getTranslationX() == x || ov1Var.K8.getTranslationY() != y) {
                                ov1Var.K8.setTranslationX(x);
                                ov1Var.K8.setTranslationY(y);
                                ov1Var.fragmentView.invalidate();
                                ov1Var.K8.invalidate();
                            }
                        }
                    }
                }
                if (currentPosition2 == null || currentPosition2.h) {
                    this.h3.add(yc2Var2);
                }
                if ((currentPosition2 == null || (currentPosition2.a == 0 && currentPosition2.c == 0)) && yc2Var2.k2()) {
                    this.i3.add(yc2Var2);
                }
                if (currentPosition2 == null) {
                }
                if (currentPosition2 != null) {
                }
                this.j3.add(yc2Var2);
                if (currentPosition2 != null) {
                }
                this.k3.add(yc2Var2);
                if (ov1Var.K8 != null) {
                    ImageReceiver photoImage2 = yc2Var2.getPhotoImage();
                    x = yc2Var2.getX() + photoImage2.L0;
                    y = (ov1Var.A0.getY() + ((yc2Var2.getY() + yc2Var2.getPaddingTop()) + photoImage2.M0)) - ov1Var.K8.getTop();
                    if (ov1Var.K8.getTranslationX() == x) {
                    }
                    ov1Var.K8.setTranslationX(x);
                    ov1Var.K8.setTranslationY(y);
                    ov1Var.fragmentView.invalidate();
                    ov1Var.K8.invalidate();
                }
            }
        }
        if (yc2Var != null) {
            z77 messageObject2 = yc2Var.getMessageObject();
            r77 currentPosition3 = yc2Var.getCurrentPosition();
            ImageReceiver avatarImage = yc2Var.getAvatarImage();
            if (avatarImage != null && ov1Var.m7() < 1.0f) {
                u77 u7 = ov1Var.u7(messageObject2);
                if (!yc2Var.getMessageObject().Z) {
                    ov1Var.A0.getClass();
                    if (RecyclerView.S(view) != -1) {
                        z5 = z2;
                        z6 = (!ov1Var.A0.W1 || (u7 != null && u7.m.j)) ? z2 : false;
                        paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                        if (yc2Var.n()) {
                            if (yc2Var.Ma) {
                                b2 = ((SparseArray) ov1Var.q9.s).indexOfValue(view);
                                if (b2 >= 0) {
                                    b2 = ((SparseArray) ov1Var.q9.s).keyAt(b2);
                                }
                            } else {
                                b2 = ov1Var.A0.U(view).b();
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
                                                yc2Var3 = yc2Var2;
                                                if (((r77) arrayList.get(i7)).c > currentPosition3.d) {
                                                    break;
                                                }
                                                i3--;
                                                i7++;
                                                yc2Var2 = yc2Var3;
                                            }
                                        } else {
                                            i3 = (b2 - size) + indexOf;
                                        }
                                        yc2Var3 = yc2Var2;
                                        if (yc2Var.Ma) {
                                            if (ov1Var.A0.L(i3) != null) {
                                                if (view.getTranslationY() != 0.0f) {
                                                    canvas.restore();
                                                }
                                                avatarImage.v0(false, false);
                                                return z4;
                                            }
                                        } else if (((View) ((SparseArray) ov1Var.q9.s).get(i3)) != null) {
                                            if (view.getTranslationY() != 0.0f) {
                                                canvas.restore();
                                            }
                                            avatarImage.v0(false, false);
                                            return z4;
                                        }
                                        checkBoxTranslation = yc2Var.getCheckBoxTranslation() + yc2Var.getSlidingOffsetX();
                                        layoutHeight = (int) (yc2Var3.getLayoutHeight() + yc2Var3.getTransitionParams().j0 + ((int) (yc2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                        int measuredHeight = ov1Var.A0.getMeasuredHeight() - ov1Var.A0.getPaddingBottom();
                                        boolean z10 = ((!yc2Var.n1 || yc2Var.o1) && checkBoxTranslation == 0.0f) ? z2 : false;
                                        if (!yc2Var.M2() || yc2Var.getTransitionParams().l2) {
                                            if (yc2Var.getTransitionParams().l2) {
                                                float f7 = yc2Var.getTransitionParams().L1;
                                                if (!yc2Var.M2()) {
                                                    f7 = f4 - f7;
                                                }
                                                layoutHeight = (int) nf4.A(f4, f7, Math.min(layoutHeight, measuredHeight), layoutHeight * f7);
                                            }
                                        } else if (layoutHeight > measuredHeight) {
                                            layoutHeight = measuredHeight;
                                        }
                                        if (!z6 && view.getTranslationY() != 0.0f) {
                                            canvas.restore();
                                        }
                                        if (yc2Var.j()) {
                                            if (yc2Var.Ma) {
                                                b = ((SparseArray) ov1Var.q9.s).indexOfValue(view);
                                                if (b >= 0) {
                                                    b = ((SparseArray) ov1Var.q9.s).keyAt(b);
                                                }
                                            } else {
                                                b = ov1Var.A0.U(view).b();
                                            }
                                            if (b >= 0) {
                                                int i8 = paddingTop;
                                                int i9 = b;
                                                yc2 yc2Var5 = yc2Var;
                                                float f8 = checkBoxTranslation;
                                                int i10 = 0;
                                                while (i10 < 20) {
                                                    i10++;
                                                    if (u7 != null) {
                                                        ArrayList arrayList2 = u7.e;
                                                        if (currentPosition3 != null) {
                                                            int indexOf2 = arrayList2.indexOf(currentPosition3);
                                                            if (indexOf2 < 0) {
                                                                break;
                                                            }
                                                            arrayList2.size();
                                                            u77Var2 = u7;
                                                            if ((currentPosition3.l & 4) == 0) {
                                                                i9++;
                                                                int i11 = indexOf2 - 1;
                                                                while (i11 >= 0) {
                                                                    int i12 = i11;
                                                                    if (((r77) arrayList2.get(i11)).d < currentPosition3.c) {
                                                                        break;
                                                                    }
                                                                    i9++;
                                                                    i11 = i12 - 1;
                                                                }
                                                            } else {
                                                                i9 = i9 + indexOf2 + 1;
                                                            }
                                                            if (!yc2Var5.m()) {
                                                                ?? r02 = (View) ((SparseArray) ov1Var.q9.s).get(i9);
                                                                if (r02 == 0) {
                                                                    break;
                                                                }
                                                                top = r02.getTop() + r02.getPaddingTop();
                                                                if (!(r02 instanceof pn5)) {
                                                                    paddingTop = top;
                                                                    checkBoxTranslation = f8;
                                                                    yc2Var = yc2Var5;
                                                                    break;
                                                                }
                                                                r0 = (pn5) r02;
                                                                checkBoxTranslation2 = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation2 <= 0.0f) {
                                                                    checkBoxTranslation2 = f8;
                                                                }
                                                                if (!r0.j()) {
                                                                    yc2Var = r0;
                                                                    paddingTop = top;
                                                                    checkBoxTranslation = checkBoxTranslation2;
                                                                    break;
                                                                }
                                                                yc2Var5 = r0;
                                                                f8 = checkBoxTranslation2;
                                                                i8 = top;
                                                                u7 = u77Var2;
                                                            } else {
                                                                zc9 L = ov1Var.A0.L(i9);
                                                                if (L == null) {
                                                                    break;
                                                                }
                                                                ?? r03 = L.a;
                                                                top = r03.getTop() + r03.getPaddingTop();
                                                                if (!(r03 instanceof yc2)) {
                                                                    paddingTop = top;
                                                                    checkBoxTranslation = f8;
                                                                    yc2Var = yc2Var5;
                                                                    break;
                                                                }
                                                                r0 = (pn5) r03;
                                                                checkBoxTranslation2 = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation2 <= 0.0f) {
                                                                    checkBoxTranslation2 = f8;
                                                                }
                                                                if (!r0.j()) {
                                                                    yc2Var = r0;
                                                                    paddingTop = top;
                                                                    checkBoxTranslation = checkBoxTranslation2;
                                                                    break;
                                                                }
                                                                yc2Var5 = r0;
                                                                f8 = checkBoxTranslation2;
                                                                i8 = top;
                                                                u7 = u77Var2;
                                                            }
                                                        }
                                                    }
                                                    u77Var2 = u7;
                                                    i9++;
                                                    if (!yc2Var5.m()) {
                                                    }
                                                }
                                                checkBoxTranslation = f8;
                                                yc2Var = yc2Var5;
                                                paddingTop = i8;
                                            }
                                        }
                                        if (layoutHeight - gl.M(48.0f) < paddingTop) {
                                            layoutHeight = gl.M(48.0f) + paddingTop;
                                        }
                                        if (!yc2Var.n()) {
                                            int bottom = z6 ? view.getBottom() : (int) (yc2Var.getDeltaBottom() + yc2Var.getY() + yc2Var.getMeasuredHeight());
                                            if (layoutHeight > bottom) {
                                                layoutHeight = bottom;
                                            }
                                        }
                                        canvas.save();
                                        if (checkBoxTranslation != 0.0f) {
                                            canvas.translate(checkBoxTranslation, 0.0f);
                                        }
                                        if (yc2Var instanceof yc2) {
                                            yc2 yc2Var6 = yc2Var;
                                            if (yc2Var6.getCurrentMessagesGroup() != null && yc2Var6.getCurrentMessagesGroup().m.j) {
                                                layoutHeight = (int) (layoutHeight - yc2Var6.getTranslationY());
                                            }
                                        }
                                        if (z5) {
                                            avatarImage.M0 = layoutHeight - gl.M(44.0f);
                                        }
                                        if (yc2Var.a()) {
                                            f5 = 1.0f;
                                            avatarImage.setAlpha(1.0f - ov1Var.m7());
                                        } else {
                                            avatarImage.setAlpha(yc2Var.getAlpha() * (1.0f - ov1Var.m7()));
                                            canvas.scale(yc2Var.getScaleX(), yc2Var.getScaleY(), yc2Var.getPivotX() + yc2Var.getX(), yc2Var.getY() + (yc2Var.getHeight() >> 1));
                                            f5 = 1.0f;
                                        }
                                        if (z5) {
                                            avatarImage.v0(z2, false);
                                        }
                                        if (ov1Var.m7() <= 0.0f) {
                                            canvas.scale(f5 - ov1Var.m7(), f5 - ov1Var.m7(), avatarImage.w(), avatarImage.x());
                                            f3 = 0.0f;
                                            canvas.translate(ov1Var.m7() * gl.M(24.0f), 0.0f);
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
                                yc2Var3 = yc2Var2;
                                f4 = 1.0f;
                                i3 = b2 - 1;
                                if (yc2Var.Ma) {
                                }
                                checkBoxTranslation = yc2Var.getCheckBoxTranslation() + yc2Var.getSlidingOffsetX();
                                layoutHeight = (int) (yc2Var3.getLayoutHeight() + yc2Var3.getTransitionParams().j0 + ((int) (yc2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                int measuredHeight2 = ov1Var.A0.getMeasuredHeight() - ov1Var.A0.getPaddingBottom();
                                if (yc2Var.n1) {
                                }
                                if (yc2Var.M2()) {
                                }
                                if (yc2Var.getTransitionParams().l2) {
                                }
                                if (!z6) {
                                    canvas.restore();
                                }
                                if (yc2Var.j()) {
                                }
                                if (layoutHeight - gl.M(48.0f) < paddingTop) {
                                }
                                if (!yc2Var.n()) {
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                }
                                if (yc2Var instanceof yc2) {
                                }
                                if (z5) {
                                }
                                if (yc2Var.a()) {
                                }
                                if (z5) {
                                }
                                if (ov1Var.m7() <= 0.0f) {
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
                        yc2Var3 = yc2Var2;
                        f4 = 1.0f;
                        checkBoxTranslation = yc2Var.getCheckBoxTranslation() + yc2Var.getSlidingOffsetX();
                        layoutHeight = (int) (yc2Var3.getLayoutHeight() + yc2Var3.getTransitionParams().j0 + ((int) (yc2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                        int measuredHeight22 = ov1Var.A0.getMeasuredHeight() - ov1Var.A0.getPaddingBottom();
                        if (yc2Var.n1) {
                        }
                        if (yc2Var.M2()) {
                        }
                        if (yc2Var.getTransitionParams().l2) {
                        }
                        if (!z6) {
                        }
                        if (yc2Var.j()) {
                        }
                        if (layoutHeight - gl.M(48.0f) < paddingTop) {
                        }
                        if (!yc2Var.n()) {
                        }
                        canvas.save();
                        if (checkBoxTranslation != 0.0f) {
                        }
                        if (yc2Var instanceof yc2) {
                        }
                        if (z5) {
                        }
                        if (yc2Var.a()) {
                        }
                        if (z5) {
                        }
                        if (ov1Var.m7() <= 0.0f) {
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
                if (ov1Var.A0.W1) {
                }
                paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                if (yc2Var.n()) {
                }
                z4 = z3;
                yc2Var3 = yc2Var2;
                f4 = 1.0f;
                checkBoxTranslation = yc2Var.getCheckBoxTranslation() + yc2Var.getSlidingOffsetX();
                layoutHeight = (int) (yc2Var3.getLayoutHeight() + yc2Var3.getTransitionParams().j0 + ((int) (yc2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                int measuredHeight222 = ov1Var.A0.getMeasuredHeight() - ov1Var.A0.getPaddingBottom();
                if (yc2Var.n1) {
                }
                if (yc2Var.M2()) {
                }
                if (yc2Var.getTransitionParams().l2) {
                }
                if (!z6) {
                }
                if (yc2Var.j()) {
                }
                if (layoutHeight - gl.M(48.0f) < paddingTop) {
                }
                if (!yc2Var.n()) {
                }
                canvas.save();
                if (checkBoxTranslation != 0.0f) {
                }
                if (yc2Var instanceof yc2) {
                }
                if (z5) {
                }
                if (yc2Var.a()) {
                }
                if (z5) {
                }
                if (ov1Var.m7() <= 0.0f) {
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
        de2 de2Var;
        int i2;
        float f3;
        int i3;
        String M0;
        String M02;
        String M03;
        int i4;
        TLRPC.TL_forumTopic tL_forumTopic;
        int i5;
        jr1 jr1Var;
        Paint paint;
        Paint paint2;
        float f4;
        float f5;
        float f6;
        vm4 vm4Var;
        float f7;
        float f8;
        Paint paint3;
        float f9;
        Paint paint4;
        Paint paint5;
        float f10;
        float f11;
        Paint paint6;
        atb atbVar;
        float f12;
        vm4 vm4Var2;
        float f13;
        int i6;
        Paint paint7;
        super.onDraw(canvas);
        ov1 ov1Var = this.G3;
        View view = ov1Var.x9;
        if (view != null) {
            float slidingOffsetX = view instanceof yc2 ? ((yc2) view).getSlidingOffsetX() : view instanceof rl1 ? ((rl1) view).getWalletSlidingOffset() : 0.0f;
            if (!ov1Var.y9 && !ov1Var.E9 && this.r3 != 0.0f && slidingOffsetX != 0.0f) {
                long currentTimeMillis = System.currentTimeMillis();
                float f14 = ((currentTimeMillis - this.p3) / 180.0f) + this.q3;
                this.q3 = f14;
                if (f14 > 1.0f) {
                    this.q3 = 1.0f;
                    f14 = 1.0f;
                }
                this.p3 = currentTimeMillis;
                float interpolation = (1.0f - gl.F.getInterpolation(f14)) * this.r3;
                if (interpolation == 0.0f) {
                    this.r3 = 0.0f;
                }
                View view2 = ov1Var.x9;
                if (view2 instanceof yc2) {
                    J1((yc2) view2, interpolation);
                }
                ov1Var.Ac(interpolation);
                z77 p7 = ov1Var.p7();
                if (p7 != null && (p7.g4() || z77.K4(p7.k))) {
                    ov1Var.ud(false, false);
                }
                float f15 = this.q3;
                if (f15 == 1.0f || f15 == 0.0f) {
                    ov1Var.Ac(0.0f);
                    ov1Var.x9 = null;
                }
                invalidate();
            }
            if (ov1Var.x9 != null && Thread.currentThread() == Looper.getMainLooper().getThread()) {
                Paint b1 = b1("paintChatActionBackground");
                Paint paint8 = etb.h2;
                Paint paint9 = this.u3;
                if (paint9.getColor() != b1.getColor()) {
                    paint9.setColor(b1.getColor());
                }
                Paint paint10 = this.v3;
                if (paint10.getColor() != paint8.getColor()) {
                    paint10.setColor(paint8.getColor());
                }
                if (paint9.getShader() != b1.getShader()) {
                    paint9.setShader(b1.getShader());
                }
                if (paint10.getShader() != paint8.getShader()) {
                    paint10.setShader(paint8.getShader());
                }
                vm4 vm4Var3 = this.y3;
                float f16 = vm4Var3.a;
                f = 255.0f;
                float f17 = this.t3;
                float f18 = f16 / f17;
                f2 = 2.0f;
                int color = paint10.getColor();
                if (f18 > 1.0f) {
                    this.C3 = true;
                }
                View view3 = ov1Var.x9;
                i = 2;
                float U1 = view3 instanceof yc2 ? ((yc2) view3).U1(false) : view3 instanceof rl1 ? ((rl1) view3).getWalletSlidingOffset() : 0.0f;
                vm4 vm4Var4 = this.w3;
                float f19 = vm4Var4.a;
                vm4 vm4Var5 = this.A3;
                uua uuaVar = this.B3;
                uua uuaVar2 = this.z3;
                if (f19 == 0.0f) {
                    uuaVar2.d();
                    paint = b1;
                    paint2 = paint8;
                    uuaVar2.m.i = 0.0d;
                    vm4Var3.a = 0.0f;
                    uuaVar.d();
                    uuaVar.m.i = 0.0d;
                    vm4Var5.a = 0.0f;
                    this.C3 = false;
                } else {
                    paint = b1;
                    paint2 = paint8;
                }
                if (((float) uuaVar2.m.i) != f17) {
                    f4 = 1.0f;
                    f5 = bze.a(((-U1) - gl.M(20.0f)) / gl.M(30.0f), 0.0f, 1.0f);
                } else {
                    f4 = 1.0f;
                    f5 = 1.0f;
                }
                if (f5 == f4) {
                    vua vuaVar = uuaVar2.m;
                    f6 = 20.0f;
                    vm4Var = vm4Var5;
                    if (((float) vuaVar.i) != f17) {
                        double d = f17;
                        vuaVar.i = d;
                        uuaVar2.h();
                        uuaVar.m.i = d;
                        uuaVar.h();
                    }
                } else {
                    f6 = 20.0f;
                    vm4Var = vm4Var5;
                }
                float f20 = U1 <= ((float) (-gl.M(f6))) ? f17 : 0.0f;
                uua uuaVar3 = this.x3;
                vua vuaVar2 = uuaVar3.m;
                if (f20 != ((float) vuaVar2.i)) {
                    vuaVar2.i = f20;
                    if (!uuaVar3.f) {
                        uuaVar3.h();
                    }
                }
                float f21 = vm4Var4.a / f17;
                z77 p72 = ov1Var.p7();
                float measuredWidth = (U1 * ((p72 == null || !p72.N3()) ? 1.0f : 0.5f)) + getMeasuredWidth();
                float measuredHeight = (ov1Var.x9.getMeasuredHeight() / 2.0f) + ov1Var.x9.getTop();
                if (this.C3) {
                    f8 = f18;
                    f7 = 0.0f;
                } else {
                    f7 = 1.0f - f18;
                    f8 = f21;
                }
                int i7 = etb.d6;
                atb atbVar2 = this.o2;
                boolean z = yn2.h(etb.v0(i7, atbVar2)) <= 0.5d;
                if (f21 != 0.0f) {
                    RectF rectF = gl.P;
                    vm4 vm4Var6 = vm4Var;
                    rectF.set((int) ((paint9.getStrokeWidth() / 2.0f) + (measuredWidth - (gl.M(16.0f) * f8))), (int) ((paint9.getStrokeWidth() / 2.0f) + (measuredHeight - (gl.M(16.0f) * f8))), (int) (((gl.M(16.0f) * f8) + measuredWidth) - (paint9.getStrokeWidth() / 2.0f)), (int) (((gl.M(16.0f) * f8) + measuredHeight) - (paint9.getStrokeWidth() / 2.0f)));
                    etb.q(0.0f, getY() + rectF.top, getMeasuredWidth(), gl.q.y);
                    if (f18 == 0.0f) {
                        int alpha = paint9.getAlpha();
                        paint9.setAlpha((int) (alpha * f21));
                        float f22 = f5 * 360.0f;
                        f9 = f21;
                        paint5 = paint;
                        f11 = f17;
                        atbVar = atbVar2;
                        f10 = measuredWidth;
                        paint6 = paint2;
                        f12 = f5;
                        vm4Var2 = vm4Var6;
                        canvas.drawArc(rectF, -90.0f, f22, false, paint9);
                        paint9.setAlpha(alpha);
                        if (ov1Var.Da.h()) {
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
                        atbVar = atbVar2;
                        f12 = f5;
                        vm4Var2 = vm4Var6;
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
                    atbVar = atbVar2;
                    f12 = f5;
                    vm4Var2 = vm4Var;
                }
                RectF rectF2 = gl.P;
                rectF2.set((int) (f10 - (gl.M(16.0f) * f8)), (int) (measuredHeight - (gl.M(16.0f) * f8)), (int) ((gl.M(16.0f) * f8) + f10), (int) ((gl.M(16.0f) * f8) + measuredHeight));
                int measuredWidth2 = getMeasuredWidth();
                Point point = gl.q;
                etb.q(0.0f, getY() + rectF2.top, measuredWidth2, point.y);
                this.D3.rewind();
                Path.Direction direction = Path.Direction.CW;
                this.D3.addRoundRect(rectF2, gl.M(16.0f) * f8, gl.M(16.0f) * f8, direction);
                int alpha3 = paint5.getAlpha();
                float f23 = f9 * 0.6f * f12;
                int i8 = (int) (alpha3 * f23);
                Paint paint11 = paint5;
                paint11.setAlpha(i8);
                canvas2.drawPath(this.D3, paint11);
                paint11.setAlpha(alpha3);
                if (ov1Var.Da.h()) {
                    int alpha4 = etb.h2.getAlpha();
                    if (z) {
                        f13 = f7;
                        etb.h2.setColor(-1);
                    } else {
                        f13 = f7;
                    }
                    etb.h2.setAlpha((int) (alpha4 * f23));
                    canvas2.drawPath(this.D3, etb.h2);
                    etb.h2.setAlpha(alpha4);
                } else {
                    f13 = f7;
                }
                int i9 = (f13 > 0.0f ? 1 : (f13 == 0.0f ? 0 : -1));
                if (i9 != 0) {
                    i6 = i9;
                    paint7 = paint6;
                    rectF2.set((int) (f10 - (gl.M(16.0f) * f13)), (int) (measuredHeight - (gl.M(16.0f) * f13)), (int) ((gl.M(16.0f) * f13) + f10), (int) ((gl.M(16.0f) * f13) + measuredHeight));
                    this.D3.rewind();
                    this.D3.addRoundRect(rectF2, gl.M(16.0f), gl.M(16.0f), direction);
                    canvas2.save();
                    canvas2.clipPath(this.D3, Region.Op.DIFFERENCE);
                } else {
                    i6 = i9;
                    paint7 = paint6;
                }
                rectF2.set((int) (f10 - (gl.M(16.0f) * f8)), (int) (measuredHeight - (gl.M(16.0f) * f8)), (int) ((gl.M(16.0f) * f8) + f10), (int) ((gl.M(16.0f) * f8) + measuredHeight));
                etb.q(0.0f, getY() + rectF2.top, getMeasuredWidth(), point.y);
                this.D3.rewind();
                this.D3.addRoundRect(rectF2, gl.M(16.0f) * f8, gl.M(16.0f) * f8, direction);
                int alpha5 = paint11.getAlpha();
                float f24 = 0.4f * f9;
                paint11.setAlpha((int) (alpha5 * f24));
                canvas2.drawPath(this.D3, paint11);
                paint11.setAlpha(alpha5);
                if (ov1Var.Da.h()) {
                    int alpha6 = etb.h2.getAlpha();
                    if (z) {
                        etb.h2.setColor(-1);
                    }
                    etb.h2.setAlpha((int) (f24 * alpha6));
                    canvas2.drawPath(this.D3, etb.h2);
                    etb.h2.setAlpha(alpha6);
                }
                if (i6 != 0) {
                    canvas2.restore();
                }
                float f25 = vm4Var2.a / f11;
                if (f25 != 0.0f && f25 != 1.0f) {
                    float f26 = f25 + 1.0f;
                    float strokeWidth = paint3.getStrokeWidth();
                    float f27 = (1.0f - f25) * strokeWidth;
                    if (f27 != 0.0f) {
                        rectF2.set((int) ((f10 - (gl.M(16.0f) * f26)) + f27), (int) ((measuredHeight - (gl.M(16.0f) * f26)) + f27), (int) (((gl.M(16.0f) * f26) + f10) - f27), (int) (((gl.M(16.0f) * f26) + measuredHeight) - f27));
                        etb.q(0.0f, getY() + rectF2.top, getMeasuredWidth(), point.y);
                        int alpha7 = paint3.getAlpha();
                        paint3.setAlpha((int) (alpha7 * f9));
                        paint3.setStrokeWidth(f27);
                        canvas2.drawRoundRect(rectF2, gl.M(16.0f) * f26, gl.M(16.0f) * f26, paint3);
                        paint3.setStrokeWidth(strokeWidth);
                        paint3.setAlpha(alpha7);
                        if (ov1Var.Da.h()) {
                            int alpha8 = paint4.getAlpha();
                            if (z) {
                                paint4.setColor(-1);
                            }
                            paint4.setAlpha((int) (alpha8 * f9));
                            paint4.setStrokeWidth(f27);
                            canvas2.drawRoundRect(rectF2, gl.M(16.0f) * f26, gl.M(16.0f) * f26, paint4);
                            paint4.setStrokeWidth(strokeWidth);
                        }
                    }
                }
                int i10 = (int) (f9 * 255.0f);
                Drawable drawable = atbVar != null ? atbVar.getDrawable("drawableReplyIcon") : null;
                if (drawable == null) {
                    drawable = etb.P0("drawableReplyIcon");
                }
                drawable.setAlpha(i10);
                drawable.setBounds((int) (f10 - ((drawable.getIntrinsicWidth() / 2) * f8)), (int) (measuredHeight - ((drawable.getIntrinsicHeight() / 2) * f8)), (int) (((drawable.getIntrinsicWidth() / 2) * f8) + f10), (int) (((drawable.getIntrinsicHeight() / 2) * f8) + measuredHeight));
                drawable.draw(canvas2);
                drawable.setAlpha(or7.d4);
                paint4.setColor(color);
                paint7.setColor(color);
                if (ov1Var.ma != 0.0f || ov1Var.isInPreviewMode() || ov1Var.ob || (i2 = ov1Var.g4) == 3 || i2 == 1) {
                    de2Var = ov1Var.oa;
                    if (de2Var == null) {
                        de2Var.P = 0.0f;
                        de2Var.O = false;
                        return;
                    }
                    return;
                }
                canvas2.save();
                if (ov1Var.ta != 0.0f) {
                    float measuredHeight2 = ov1Var.A0.getMeasuredHeight() - ov1Var.ma;
                    ov1 ov1Var2 = ov1Var.sa;
                    f3 = (measuredHeight2 + (ov1Var2 == null ? 0.0f : ov1Var2.na)) * ov1Var.ta;
                } else {
                    f3 = 0.0f;
                }
                canvas2.translate(0.0f, (getMeasuredHeight() - ov1Var.ab) - f3);
                if (ov1Var.oa == null) {
                    i5 = ((e) ov1Var).currentAccount;
                    de2 de2Var2 = new de2(i5, ov1Var.fragmentView, ov1Var.l6, ov1Var.Ta, ov1Var.Ua, ov1Var.c(), ov1Var.Da);
                    ov1Var.oa = de2Var2;
                    de2Var2.T = ov1Var.ud.e;
                    ArrayList arrayList = ov1Var.Ub;
                    if (arrayList == null || arrayList.isEmpty()) {
                        boolean z2 = ov1Var.x4;
                        de2 de2Var3 = ov1Var.oa;
                        if (z2) {
                            de2Var3.h();
                        } else {
                            de2Var3.f();
                        }
                    } else {
                        ov1Var.oa.g((TLRPC.Chat) ov1Var.Ub.get(0));
                    }
                    de2 de2Var4 = ov1Var.oa;
                    de2Var4.G.I();
                    vl vlVar = de2Var4.l0;
                    if (vlVar != null && (jr1Var = de2Var4.b0) != null) {
                        vlVar.b(jr1Var);
                    }
                    or7.f(de2Var4.f0).b(de2Var4, i);
                }
                de2 de2Var5 = ov1Var.oa;
                int measuredWidth3 = getMeasuredWidth() - (ov1Var.e8() ? gl.M(71.0f) : 0);
                ImageReceiver imageReceiver = de2Var5.G;
                TextPaint textPaint = de2Var5.f;
                TextPaint textPaint2 = de2Var5.h;
                boolean z3 = de2Var5.Y;
                if (measuredWidth3 != de2Var5.c || (z3 && (tL_forumTopic = de2Var5.I) != null && de2Var5.J != tL_forumTopic.id)) {
                    de2Var5.d = gl.M(56.0f) / f2;
                    de2Var5.c = measuredWidth3;
                    TLRPC.Chat chat = de2Var5.H;
                    if (chat != null) {
                        M0 = chat.title;
                    } else {
                        TLRPC.TL_forumTopic tL_forumTopic2 = de2Var5.I;
                        if (tL_forumTopic2 != null) {
                            M0 = tL_forumTopic2.title;
                        } else {
                            if (z3) {
                                i3 = 0;
                                M0 = ue6.a0(null, null, 2131743948, fg7.s1(de2Var5.f0).M0(Long.valueOf(-de2Var5.j0)).title);
                            } else {
                                i3 = 0;
                                M0 = ue6.M0(2131743951, null);
                            }
                            int measureText = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                            de2Var5.y = measureText;
                            int y = m00.y(60.0f, de2Var5.c, measureText);
                            de2Var5.y = y;
                            de2Var5.s = n5b.c(M0, textPaint, y, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, y, 1, true);
                            if (!de2Var5.W) {
                                M02 = ue6.M0(2131743949, null);
                                M03 = ue6.M0(2131746041, null);
                            } else if (z3) {
                                M02 = ue6.M0(2131743947, null);
                                M03 = ue6.M0(2131746040, null);
                            } else {
                                boolean z4 = de2Var5.X;
                                if (z4 && (i4 = de2Var5.a) != de2Var5.g0 && i4 != 0) {
                                    M02 = ue6.M0(2131743953, null);
                                    M03 = ue6.M0(2131746044, null);
                                } else if (z4) {
                                    M02 = ue6.M0(2131743950, null);
                                    M03 = ue6.M0(2131746042, null);
                                } else {
                                    M02 = ue6.M0(2131743952, null);
                                    M03 = ue6.M0(2131746043, null);
                                }
                            }
                            int measureText2 = (int) textPaint2.measureText(M02);
                            de2Var5.E = measureText2;
                            de2Var5.E = m00.y(60.0f, de2Var5.c, measureText2);
                            int i11 = de2Var5.E;
                            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                            de2Var5.w = new StaticLayout(M02, textPaint2, i11, alignment, 1.0f, 0.0f, false);
                            int measureText3 = (int) textPaint2.measureText(M03);
                            de2Var5.F = measureText3;
                            de2Var5.F = m00.y(60.0f, de2Var5.c, measureText3);
                            de2Var5.x = new StaticLayout(M03, textPaint2, de2Var5.F, alignment, 1.0f, 0.0f, false);
                            imageReceiver.i0((de2Var5.c / f2) - (gl.M(40.0f) / f2), (gl.M(12.0f) + de2Var5.d) - (gl.M(40.0f) / f2), gl.M(40.0f), gl.M(40.0f));
                            imageReceiver.q0((int) (gl.M(40.0f) / f2));
                            de2Var5.d0.d(gl.M(28.0f), gl.M(100.0f));
                            if (z3) {
                                de2Var5.J = de2Var5.I == null ? 0L : r3.id;
                            }
                        }
                    }
                    i3 = 0;
                    int measureText4 = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                    de2Var5.y = measureText4;
                    int y2 = m00.y(60.0f, de2Var5.c, measureText4);
                    de2Var5.y = y2;
                    de2Var5.s = n5b.c(M0, textPaint, y2, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, y2, 1, true);
                    if (!de2Var5.W) {
                    }
                    int measureText22 = (int) textPaint2.measureText(M02);
                    de2Var5.E = measureText22;
                    de2Var5.E = m00.y(60.0f, de2Var5.c, measureText22);
                    int i112 = de2Var5.E;
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                    de2Var5.w = new StaticLayout(M02, textPaint2, i112, alignment2, 1.0f, 0.0f, false);
                    int measureText32 = (int) textPaint2.measureText(M03);
                    de2Var5.F = measureText32;
                    de2Var5.F = m00.y(60.0f, de2Var5.c, measureText32);
                    de2Var5.x = new StaticLayout(M03, textPaint2, de2Var5.F, alignment2, 1.0f, 0.0f, false);
                    imageReceiver.i0((de2Var5.c / f2) - (gl.M(40.0f) / f2), (gl.M(12.0f) + de2Var5.d) - (gl.M(40.0f) / f2), gl.M(40.0f), gl.M(40.0f));
                    imageReceiver.q0((int) (gl.M(40.0f) / f2));
                    de2Var5.d0.d(gl.M(28.0f), gl.M(100.0f));
                    if (z3) {
                    }
                }
                float min = Math.min(1.0f, ov1Var.ma / gl.M(110.0f));
                canvas2.translate(ov1Var.e8() ? gl.V1(ov1Var.m7(), gl.M(32.0f), gl.M(71.0f)) : 0.0f, -(ov1Var.t7(m6c.c) + ov1Var.U.getInputBubbleHeight() + ov1Var.w.d() + gl.M(10.0f)));
                ov1Var.oa.a(canvas2, ov1Var.A0, min, 1.0f - ov1Var.ta);
                canvas2.restore();
                if (ov1Var.sa != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, r2.A0.getMeasuredWidth(), ov1Var.sa.A0.getMeasuredHeight(), (int) (ov1Var.ta * f), 31);
                    canvas2.translate(0.0f, (getMeasuredHeight() - ov1Var.ma) - f3);
                    ov1Var.sa.A0.draw(canvas2);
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
        if (ov1Var.ma != 0.0f) {
        }
        de2Var = ov1Var.oa;
        if (de2Var == null) {
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (this.G3.h == null) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            AccessibilityNodeInfo.CollectionInfo collectionInfo = accessibilityNodeInfo.getCollectionInfo();
            if (collectionInfo != null) {
                accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(collectionInfo.getRowCount(), 1, false));
            }
        }
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        b69 b69Var;
        a aVar;
        ov1 ov1Var = this.G3;
        du1 du1Var = ov1Var.w9;
        du1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            gl.r(du1Var.f0);
            du1Var.z = false;
        }
        if (!this.W1 && ((b69Var = ov1Var.wa) == null || !b69Var.a())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) ov1Var).actionBar;
            if (aVar.C() || ov1Var.b8()) {
                return onInterceptTouchEvent;
            }
            I1(motionEvent);
            if (onInterceptTouchEvent || ov1Var.A9) {
                return true;
            }
        }
        return false;
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        jr1 jr1Var;
        xt1 xt1Var;
        View view;
        z77 messageObject;
        ov1 ov1Var = this.G3;
        if (ov1Var.xb && ov1Var.wb && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            ov1Var.ca = true;
            ov1Var.Qc();
        }
        if (ov1Var.xb && ov1Var.wb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && ov1Var.D0 != null) {
            ov1Var.xb = false;
            ov1Var.C0.G = false;
            z77 z77Var = (z77) ov1Var.G6[0].get(ov1Var.yb);
            int indexOf = z77Var != null ? ov1Var.M6.indexOf(z77Var) : -1;
            if (indexOf >= 0) {
                ov1Var.C0.h1(ov1Var.D0.K + indexOf, Math.max(gl.M(50.0f) + ov1Var.g7(z77Var), gl.M(ov1Var.Bb ? 47.0f : 102.0f)), false);
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (ov1Var.yb != 0 && (jr1Var = ov1Var.A0) != null && (xt1Var = ov1Var.D0) != null && !xt1Var.O && !jr1Var.W1) {
            int childCount = jr1Var.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount) {
                    view = null;
                    break;
                }
                view = ov1Var.A0.getChildAt(i5);
                if ((view instanceof yc2) && (messageObject = ((yc2) view).getMessageObject()) != null && messageObject.e1() == ov1Var.yb && z77.B0(messageObject.k) == ov1Var.l6) {
                    break;
                } else {
                    i5++;
                }
            }
            int i6 = ov1Var.zb;
            if (view == null) {
                if (i6 != Integer.MIN_VALUE) {
                    ov1Var.Ya();
                }
            } else if (i6 != Integer.MIN_VALUE) {
                int top = view.getTop() - i6;
                if (top != 0) {
                    ov1Var.A0.scrollBy(0, top);
                }
            } else if (ov1Var.A0.getPaddingTop() > 0 && !ov1Var.xb) {
                ov1Var.zb = view.getTop();
            }
        }
        int i7 = this.g3;
        int i8 = i3 - i;
        if (i7 != i8) {
            if (i7 != 0) {
                ov1Var.G7(false);
            }
            this.g3 = i8;
        }
        int measuredHeight = getMeasuredHeight();
        if (this.F3 != measuredHeight) {
            this.E3 = true;
            lr1 lr1Var = ov1Var.B0;
            if (lr1Var != null) {
                lr1Var.g();
            }
            ov1Var.q9.f();
            this.E3 = false;
            this.F3 = measuredHeight;
        }
        ov1Var.j6 = false;
        du1 du1Var = ov1Var.w9;
        if (du1Var != null && du1Var.w()) {
            ov1Var.w9.v();
        }
        ov1Var.O7();
        ov1Var.g8();
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        de2 de2Var;
        ov1 ov1Var = this.G3;
        qm0 qm0Var = ov1Var.ud;
        du1 du1Var = ov1Var.w9;
        du1Var.getClass();
        final byte b = 3;
        final byte b2 = 0;
        final byte b3 = 1;
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            gl.r(du1Var.f0);
            du1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            ov1Var.Ra = true;
        }
        if (ov1Var.ma != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, ov1Var.ma / gl.M(110.0f));
            final byte b4 = 2;
            if (motionEvent.getAction() != 1 || min != 1.0f || (de2Var = ov1Var.oa) == null || de2Var.S) {
                de2 de2Var2 = ov1Var.oa;
                if (de2Var2 != null && de2Var2.S) {
                    long currentTimeMillis = System.currentTimeMillis();
                    de2 de2Var3 = ov1Var.oa;
                    if (currentTimeMillis - de2Var3.V < 500 && de2Var3.N) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        ov1Var.pa = animatorSet;
                        if (ov1Var.oa != null) {
                            qm0Var.a(false, true);
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(ov1Var.ma, gl.M(111.0f));
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: hr1
                            public final /* synthetic */ jr1 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b3;
                                jr1 jr1Var = this.b;
                                switch (b5) {
                                    case 0:
                                        ov1 ov1Var2 = jr1Var.G3;
                                        ov1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ov1Var2.A0.invalidate();
                                        break;
                                    case 1:
                                        ov1 ov1Var3 = jr1Var.G3;
                                        ov1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ov1Var3.A0.invalidate();
                                        break;
                                    case 2:
                                        ov1 ov1Var4 = jr1Var.G3;
                                        ov1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ov1Var4.A0.invalidate();
                                        break;
                                    default:
                                        ov1 ov1Var5 = jr1Var.G3;
                                        ov1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ov1Var5.A0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat.setDuration(400L);
                        ofFloat.setInterpolator(q53.f);
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(gl.M(111.0f), 0.0f);
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: hr1
                            public final /* synthetic */ jr1 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b4;
                                jr1 jr1Var = this.b;
                                switch (b5) {
                                    case 0:
                                        ov1 ov1Var2 = jr1Var.G3;
                                        ov1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ov1Var2.A0.invalidate();
                                        break;
                                    case 1:
                                        ov1 ov1Var3 = jr1Var.G3;
                                        ov1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ov1Var3.A0.invalidate();
                                        break;
                                    case 2:
                                        ov1 ov1Var4 = jr1Var.G3;
                                        ov1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ov1Var4.A0.invalidate();
                                        break;
                                    default:
                                        ov1 ov1Var5 = jr1Var.G3;
                                        ov1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        ov1Var5.A0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat2.setStartDelay(600L);
                        ofFloat2.setDuration(250L);
                        ofFloat2.setInterpolator(cc2.V);
                        animatorSet.playSequentially(ofFloat, ofFloat2);
                        animatorSet.start();
                    }
                }
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(ov1Var.ma, 0.0f);
                ov1Var.pa = ofFloat3;
                if (ov1Var.oa != null) {
                    qm0Var.a(false, true);
                }
                ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: hr1
                    public final /* synthetic */ jr1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b;
                        jr1 jr1Var = this.b;
                        switch (b5) {
                            case 0:
                                ov1 ov1Var2 = jr1Var.G3;
                                ov1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ov1Var2.A0.invalidate();
                                break;
                            case 1:
                                ov1 ov1Var3 = jr1Var.G3;
                                ov1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ov1Var3.A0.invalidate();
                                break;
                            case 2:
                                ov1 ov1Var4 = jr1Var.G3;
                                ov1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ov1Var4.A0.invalidate();
                                break;
                            default:
                                ov1 ov1Var5 = jr1Var.G3;
                                ov1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ov1Var5.A0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat3.setDuration(250L);
                ofFloat3.setInterpolator(cc2.V);
                ofFloat3.start();
            } else if (de2Var.L != 1.0f) {
                float f = ov1Var.ma;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, gl.M(8.0f) + f);
                ov1Var.pa = ofFloat4;
                ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: hr1
                    public final /* synthetic */ jr1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        jr1 jr1Var = this.b;
                        switch (b5) {
                            case 0:
                                ov1 ov1Var2 = jr1Var.G3;
                                ov1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ov1Var2.A0.invalidate();
                                break;
                            case 1:
                                ov1 ov1Var3 = jr1Var.G3;
                                ov1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ov1Var3.A0.invalidate();
                                break;
                            case 2:
                                ov1 ov1Var4 = jr1Var.G3;
                                ov1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ov1Var4.A0.invalidate();
                                break;
                            default:
                                ov1 ov1Var5 = jr1Var.G3;
                                ov1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ov1Var5.A0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat4.setDuration(200L);
                q53 q53Var = q53.f;
                ofFloat4.setInterpolator(q53Var);
                ofFloat4.start();
                final de2 de2Var4 = ov1Var.oa;
                no1 no1Var = new no1(this, (byte) 6);
                AnimatorSet animatorSet2 = de2Var4.K;
                if (animatorSet2 != null) {
                    animatorSet2.removeAllListeners();
                    de2Var4.K.cancel();
                }
                de2Var4.Z = no1Var;
                de2Var4.K = new AnimatorSet();
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(de2Var4.L, 1.0f);
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: be2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        de2 de2Var5 = de2Var4;
                        de2Var5.getClass();
                        switch (b5) {
                            case 0:
                                de2Var5.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                de2Var5.U.invalidate();
                                jr1 jr1Var = de2Var5.b0;
                                if (jr1Var != null) {
                                    jr1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                de2Var5.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                jr1 jr1Var2 = de2Var5.b0;
                                if (jr1Var2 != null) {
                                    jr1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(de2Var4.M, 0.0f);
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: be2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b3;
                        de2 de2Var5 = de2Var4;
                        de2Var5.getClass();
                        switch (b5) {
                            case 0:
                                de2Var5.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                de2Var5.U.invalidate();
                                jr1 jr1Var = de2Var5.b0;
                                if (jr1Var != null) {
                                    jr1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                de2Var5.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                jr1 jr1Var2 = de2Var5.b0;
                                if (jr1Var2 != null) {
                                    jr1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                de2Var4.K.addListener(new n81((Object) de2Var4, (byte) 24));
                de2Var4.K.playTogether(ofFloat5, ofFloat6);
                de2Var4.K.setDuration(120L);
                de2Var4.K.setInterpolator(q53Var);
                de2Var4.K.start();
            } else {
                ov1Var.G4();
            }
        }
        if (!this.W1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) ov1Var).actionBar;
            if (aVar.C() || ov1Var.b8()) {
                return onTouchEvent;
            }
            I1(motionEvent);
            if (ov1Var.E9 || ov1Var.A9 || onTouchEvent) {
                return true;
            }
        }
        return false;
    }

    @Override // ub9
    public final void q1(View view, float f, float f2, boolean z) {
        u77 currentMessagesGroup;
        super.q1(view, f, f2, z);
        if (view instanceof yc2) {
            yc2 yc2Var = (yc2) view;
            z77 messageObject = yc2Var.getMessageObject();
            if (messageObject.I3() || messageObject.U2() || (currentMessagesGroup = yc2Var.getCurrentMessagesGroup()) == null) {
                return;
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (childAt != view && (childAt instanceof yc2)) {
                    yc2 yc2Var2 = (yc2) childAt;
                    if (yc2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                        yc2Var2.setPressed(z);
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.G3.i9 != null) {
            return false;
        }
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        hr9 f4;
        p6d p6dVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.G3.x9;
        if (view != null) {
            if ((view instanceof yc2) && (f4 = ((yc2) view).f4()) != null && (p6dVar = f4.g0) != null && f4.h0 && p6dVar.w && !p6dVar.E) {
                if (!p6dVar.x) {
                    return;
                }
                if (!p6dVar.y && (p6dVar.L & 3) != 1) {
                    return;
                }
            }
            I1(null);
        }
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.E3) {
            return;
        }
        xv1 xv1Var = this.G3.Jc;
        if (xv1Var.b != 0) {
            int childCount = xv1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                xv1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView
    public final void setItemAnimator(hc9 hc9Var) {
        if (this.W1) {
            return;
        }
        super.setItemAnimator(hc9Var);
    }

    @Override // ub9, android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            ov1 ov1Var = this.G3;
            ov1Var.N7();
            ov1Var.P7();
        }
    }
}
