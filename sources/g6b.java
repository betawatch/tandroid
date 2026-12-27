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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class g6b extends FrameLayout implements hrd {
    public final krd a;
    public final ip b;
    public final ip c;
    public final ip d;
    public final u11 e;
    public int f;
    public int h;
    public qhe n;
    public f6b r;
    public CharSequence s;
    public float w;
    public float x;
    public ValueAnimator y;

    public g6b(Context context, krd krdVar) {
        super(context);
        this.h = TLObject.FLAG_31;
        this.x = -1.0f;
        this.a = krdVar;
        ip ipVar = new ip(context, true, true, true);
        this.b = ipVar;
        d93 d93Var = d93.h;
        ipVar.b(0.3f, 220L, d93Var);
        ipVar.setTextSize(an.M(13.0f));
        int i = ord.s6;
        qsd.U(ipVar, i, krdVar);
        ipVar.setGravity(3);
        ipVar.setEmojiCacheType(19);
        ipVar.setEmojiColor(-1);
        ipVar.setImportantForAccessibility(2);
        addView(ipVar, tzg.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        ip ipVar2 = new ip(context, false, true, true);
        this.c = ipVar2;
        ipVar2.b(0.3f, 220L, d93Var);
        ipVar2.setTextSize(an.M(13.0f));
        ipVar2.setGravity(17);
        qsd.U(ipVar2, ord.C6, krdVar);
        ipVar2.setEmojiColor(-1);
        ipVar2.setEmojiCacheType(19);
        ipVar2.setImportantForAccessibility(2);
        addView(ipVar2, tzg.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        ip ipVar3 = new ip(context, true, true, true);
        this.d = ipVar3;
        ipVar3.b(0.3f, 220L, d93Var);
        ipVar3.setTextSize(an.M(13.0f));
        ipVar3.setGravity(5);
        ipVar3.setTextColor(ord.u0(i, krdVar));
        ipVar3.setEmojiColor(-1);
        ipVar3.setEmojiCacheType(19);
        ipVar3.setImportantForAccessibility(2);
        addView(ipVar3, tzg.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        u11 u11Var = new u11(context, false, krdVar, (byte) 2);
        this.e = u11Var;
        u11Var.setReportChanges(true);
        u11Var.setDelegate(new zl8(this, (byte) 22));
        addView(u11Var, tzg.d(-1, 38.0f, 55, 6.0f, 30.0f, 6.0f, 0.0f));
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
        f6b f6bVar = this.r;
        if (f6bVar.c != null) {
            int i2 = 1;
            while (true) {
                f6b f6bVar2 = this.r;
                int[] iArr = f6bVar2.c;
                if (i2 >= iArr.length) {
                    f6bVar = f6bVar2;
                    break;
                }
                int i3 = iArr[i2 - 1];
                int i4 = iArr[i2];
                if (i >= i3 && i <= i4) {
                    return (1.0f / (iArr.length - 1)) * ((Math.round(((i - i3) / (i4 - i3)) * f6bVar2.d) / this.r.d) + r4);
                }
                i2++;
            }
        }
        return Utilities.l((i - f6bVar.b()) / (this.r.a() - this.r.b()));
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

    public final void d(int i, f6b f6bVar, qhe qheVar) {
        this.f = i;
        this.r = f6bVar;
        this.n = qheVar;
        this.e.e(false, b(i));
        e(i, false);
    }

    public final void e(int i, boolean z) {
        f6b f6bVar = this.r;
        if (f6bVar == null || f6bVar.e == null) {
            return;
        }
        ip ipVar = this.b;
        ipVar.a();
        ip ipVar2 = this.d;
        ipVar2.a();
        ip ipVar3 = this.c;
        ipVar3.a();
        ipVar3.c((CharSequence) this.r.e.h(0, Integer.valueOf(i)), z, true);
        ipVar.c((CharSequence) this.r.e.h(-1, Integer.valueOf(this.r.b())), z, true);
        ipVar2.c((CharSequence) this.r.e.h(1, Integer.valueOf(this.r.a())), z, true);
        ipVar2.c.v(ord.u0(i >= this.r.a() ? ord.C6 : ord.s6, this.a), z);
        ipVar2.invalidate();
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
                ofFloat.addUpdateListener(new fga(this, (byte) 15));
                this.y.addListener(new v7(this, f, (byte) 7));
                this.y.setDuration(240L);
                this.y.start();
                return;
            }
            ColorMatrix colorMatrix = new ColorMatrix();
            this.w = f;
            colorMatrix.setSaturation(f);
            if (ord.I.o()) {
                an.h(colorMatrix, (1.0f - this.w) * (-0.3f));
            }
            ipVar2.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(75.0f), TLObject.FLAG_30));
        if (Build.VERSION.SDK_INT >= 29) {
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, 0, an.M(80.0f), getMeasuredHeight()), new Rect(getMeasuredWidth() - an.M(80.0f), 0, getMeasuredWidth(), getMeasuredHeight())));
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

    @Override // hrd
    public final void updateColors() {
        ip ipVar;
        try {
            f6b f6bVar = this.r;
            if (f6bVar == null || (ipVar = this.d) == null) {
                return;
            }
            ipVar.c.v(ord.u0(this.f >= f6bVar.a() ? ord.C6 : ord.s6, this.a), false);
            ipVar.invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
