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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class h5b extends FrameLayout implements ypd {
    public final bqd a;
    public final ip b;
    public final ip c;
    public final ip d;
    public final t11 e;
    public int f;
    public int h;
    public ege n;
    public g5b r;
    public CharSequence s;
    public float w;
    public float x;
    public ValueAnimator y;

    public h5b(Context context, bqd bqdVar) {
        super(context);
        this.h = TLObject.FLAG_31;
        this.x = -1.0f;
        this.a = bqdVar;
        ip ipVar = new ip(context, true, true, true);
        this.b = ipVar;
        c93 c93Var = c93.h;
        ipVar.b(0.3f, 220L, c93Var);
        ipVar.setTextSize(an.M(13.0f));
        int i = fqd.s6;
        hrd.U(ipVar, i, bqdVar);
        ipVar.setGravity(3);
        ipVar.setEmojiCacheType(19);
        ipVar.setEmojiColor(-1);
        ipVar.setImportantForAccessibility(2);
        addView(ipVar, hyg.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        ip ipVar2 = new ip(context, false, true, true);
        this.c = ipVar2;
        ipVar2.b(0.3f, 220L, c93Var);
        ipVar2.setTextSize(an.M(13.0f));
        ipVar2.setGravity(17);
        hrd.U(ipVar2, fqd.C6, bqdVar);
        ipVar2.setEmojiColor(-1);
        ipVar2.setEmojiCacheType(19);
        ipVar2.setImportantForAccessibility(2);
        addView(ipVar2, hyg.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        ip ipVar3 = new ip(context, true, true, true);
        this.d = ipVar3;
        ipVar3.b(0.3f, 220L, c93Var);
        ipVar3.setTextSize(an.M(13.0f));
        ipVar3.setGravity(5);
        ipVar3.setTextColor(fqd.u0(i, bqdVar));
        ipVar3.setEmojiColor(-1);
        ipVar3.setEmojiCacheType(19);
        ipVar3.setImportantForAccessibility(2);
        addView(ipVar3, hyg.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        t11 t11Var = new t11(context, false, bqdVar, (byte) 2);
        this.e = t11Var;
        t11Var.setReportChanges(true);
        t11Var.setDelegate(new zk8(this, (byte) 22));
        addView(t11Var, hyg.d(-1, 38.0f, 55, 6.0f, 30.0f, 6.0f, 0.0f));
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
        g5b g5bVar = this.r;
        if (g5bVar.c != null) {
            int i2 = 1;
            while (true) {
                g5b g5bVar2 = this.r;
                int[] iArr = g5bVar2.c;
                if (i2 >= iArr.length) {
                    g5bVar = g5bVar2;
                    break;
                }
                int i3 = iArr[i2 - 1];
                int i4 = iArr[i2];
                if (i >= i3 && i <= i4) {
                    return (1.0f / (iArr.length - 1)) * ((Math.round(((i - i3) / (i4 - i3)) * g5bVar2.d) / this.r.d) + r4);
                }
                i2++;
            }
        }
        return Utilities.l((i - g5bVar.b()) / (this.r.a() - this.r.b()));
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

    public final void d(int i, g5b g5bVar, ege egeVar) {
        this.f = i;
        this.r = g5bVar;
        this.n = egeVar;
        this.e.e(false, b(i));
        e(i, false);
    }

    public final void e(int i, boolean z) {
        g5b g5bVar = this.r;
        if (g5bVar == null || g5bVar.e == null) {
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
        ipVar2.c.v(fqd.u0(i >= this.r.a() ? fqd.C6 : fqd.s6, this.a), z);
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
                ofFloat.addUpdateListener(new gfa(this, (byte) 15));
                this.y.addListener(new v7(this, f, (byte) 7));
                this.y.setDuration(240L);
                this.y.start();
                return;
            }
            ColorMatrix colorMatrix = new ColorMatrix();
            this.w = f;
            colorMatrix.setSaturation(f);
            if (fqd.I.o()) {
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

    @Override // ypd
    public final void updateColors() {
        ip ipVar;
        try {
            g5b g5bVar = this.r;
            if (g5bVar == null || (ipVar = this.d) == null) {
                return;
            }
            ipVar.c.v(fqd.u0(this.f >= g5bVar.a() ? fqd.C6 : fqd.s6, this.a), false);
            ipVar.invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
