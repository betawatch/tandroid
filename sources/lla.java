// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Arrays;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lla extends FrameLayout implements xue {
    public final ave a;
    public final xo b;
    public final xo c;
    public final xo d;
    public final d01 e;
    public int f;
    public int h;
    public xjf n;
    public kla r;
    public CharSequence s;
    public float w;
    public float x;
    public ValueAnimator y;

    public lla(Context context, ave aveVar) {
        super(context);
        this.h = TLObject.FLAG_31;
        this.x = -1.0f;
        this.a = aveVar;
        xo xoVar = new xo(context, true, true, true);
        this.b = xoVar;
        q33 q33Var = q33.h;
        xoVar.b(0.3f, 220L, q33Var);
        xoVar.setTextSize(pm.M(13.0f));
        int i = eve.s6;
        fwe.U(xoVar, i, aveVar);
        xoVar.setGravity(3);
        xoVar.setEmojiCacheType(19);
        xoVar.setEmojiColor(-1);
        xoVar.setImportantForAccessibility(2);
        addView(xoVar, f2i.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        xo xoVar2 = new xo(context, false, true, true);
        this.c = xoVar2;
        xoVar2.b(0.3f, 220L, q33Var);
        xoVar2.setTextSize(pm.M(13.0f));
        xoVar2.setGravity(17);
        fwe.U(xoVar2, eve.C6, aveVar);
        xoVar2.setEmojiColor(-1);
        xoVar2.setEmojiCacheType(19);
        xoVar2.setImportantForAccessibility(2);
        addView(xoVar2, f2i.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        xo xoVar3 = new xo(context, true, true, true);
        this.d = xoVar3;
        xoVar3.b(0.3f, 220L, q33Var);
        xoVar3.setTextSize(pm.M(13.0f));
        xoVar3.setGravity(5);
        xoVar3.setTextColor(eve.u0(i, aveVar));
        xoVar3.setEmojiColor(-1);
        xoVar3.setEmojiCacheType(19);
        xoVar3.setImportantForAccessibility(2);
        addView(xoVar3, f2i.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        d01 d01Var = new d01(context, false, aveVar, (byte) 2);
        this.e = d01Var;
        d01Var.setReportChanges(true);
        d01Var.setDelegate(new i88(this, (byte) 26));
        addView(d01Var, f2i.d(-1, 38.0f, 55, 6.0f, 30.0f, 6.0f, 0.0f));
    }

    public static int[] a(int[] iArr, int i) {
        boolean z = false;
        int i2 = 0;
        for (int i3 : iArr) {
            if (i3 <= i) {
                i2++;
                if (i3 == i) {
                    z = true;
                }
            }
        }
        if (!z) {
            i2++;
        }
        if (i2 == iArr.length) {
            return iArr;
        }
        int[] iArr2 = new int[i2];
        int i4 = 0;
        for (int i5 : iArr) {
            if (i5 <= i) {
                iArr2[i4] = i5;
                i4++;
            }
        }
        if (!z) {
            iArr2[i4] = i;
        }
        return iArr2;
    }

    public final float b(int i) {
        kla klaVar = this.r;
        if (klaVar.c != null) {
            int i2 = 1;
            while (true) {
                kla klaVar2 = this.r;
                int[] iArr = klaVar2.c;
                if (i2 >= iArr.length) {
                    klaVar = klaVar2;
                    break;
                }
                int i3 = iArr[i2 - 1];
                int i4 = iArr[i2];
                if (i >= i3 && i <= i4) {
                    return (1.0f / (iArr.length - 1)) * ((Math.round(((i - i3) / (i4 - i3)) * klaVar2.d) / this.r.d) + r4);
                }
                i2++;
            }
        }
        return Utilities.l((i - klaVar.b()) / (this.r.a() - this.r.b()));
    }

    public final int c(int i) {
        if (this.r.c != null) {
            int i2 = 1;
            while (true) {
                int[] iArr = this.r.c;
                if (i2 >= iArr.length) {
                    break;
                }
                int i3 = i2 - 1;
                int i4 = iArr[i3];
                int i5 = iArr[i2];
                if (i >= i4 && i <= i5) {
                    return i3;
                }
                i2++;
            }
        }
        return i;
    }

    public final void d(int i, kla klaVar, xjf xjfVar) {
        this.f = i;
        this.r = klaVar;
        this.n = xjfVar;
        this.e.e(false, b(i));
        e(i, false);
    }

    public final void e(int i, boolean z) {
        kla klaVar = this.r;
        if (klaVar == null || klaVar.e == null) {
            return;
        }
        xo xoVar = this.b;
        xoVar.a();
        xo xoVar2 = this.d;
        xoVar2.a();
        xo xoVar3 = this.c;
        xoVar3.a();
        xoVar3.c((CharSequence) this.r.e.h(0, Integer.valueOf(i)), z, true);
        xoVar.c((CharSequence) this.r.e.h(-1, Integer.valueOf(this.r.b())), z, true);
        xoVar2.c((CharSequence) this.r.e.h(1, Integer.valueOf(this.r.a())), z, true);
        xoVar2.c.v(eve.u0(i >= this.r.a() ? eve.C6 : eve.s6, this.a), z);
        xoVar2.invalidate();
        float f = i >= this.r.a() ? 1.0f : 0.0f;
        if (Math.abs(this.x - f) >= 0.01f) {
            ValueAnimator valueAnimator = this.y;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.y = null;
            }
            this.x = f;
            if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w, f);
                this.y = ofFloat;
                ofFloat.addUpdateListener(new vx9(this, (byte) 15));
                this.y.addListener(new v7(this, f, (byte) 7));
                this.y.setDuration(240L);
                this.y.start();
                return;
            }
            ColorMatrix colorMatrix = new ColorMatrix();
            this.w = f;
            colorMatrix.setSaturation(f);
            if (eve.I.o()) {
                pm.h(colorMatrix, (1.0f - this.w) * (-0.3f));
            }
            xoVar2.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(75.0f), TLObject.FLAG_30));
        if (Build.VERSION.SDK_INT >= 29) {
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, 0, pm.M(80.0f), getMeasuredHeight()), new Rect(getMeasuredWidth() - pm.M(80.0f), 0, getMeasuredWidth(), getMeasuredHeight())));
        }
    }

    public void setLabel(CharSequence charSequence) {
        this.s = charSequence;
    }

    public void setMinValueAllowed(int i) {
        this.h = i;
        if (this.f < i) {
            this.f = i;
        }
        if (this.r == null) {
            return;
        }
        this.e.setMinProgress(b(i));
        e(this.f, false);
        invalidate();
    }

    @Override // xue
    public final void updateColors() {
        xo xoVar;
        try {
            kla klaVar = this.r;
            if (klaVar == null || (xoVar = this.d) == null) {
                return;
            }
            xoVar.c.v(eve.u0(this.f >= klaVar.a() ? eve.C6 : eve.s6, this.a), false);
            xoVar.invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
