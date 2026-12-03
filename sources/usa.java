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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class usa extends FrameLayout implements ptb {
    public final stb a;
    public final vn b;
    public final vn c;
    public final vn d;
    public final a01 e;
    public int f;
    public int h;
    public qic n;
    public tsa r;
    public CharSequence s;
    public float w;
    public float x;
    public ValueAnimator y;

    public usa(Context context, stb stbVar) {
        super(context);
        this.h = TLObject.FLAG_31;
        this.x = -1.0f;
        this.a = stbVar;
        vn vnVar = new vn(context, true, true, true);
        this.b = vnVar;
        k63 k63Var = k63.h;
        vnVar.b(0.3f, 220L, k63Var);
        vnVar.setTextSize(pl.M(13.0f));
        int i = wtb.y6;
        uub.U(vnVar, i, stbVar);
        vnVar.setGravity(3);
        vnVar.setEmojiCacheType(19);
        vnVar.setEmojiColor(-1);
        vnVar.setImportantForAccessibility(2);
        addView(vnVar, sye.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        vn vnVar2 = new vn(context, false, true, true);
        this.c = vnVar2;
        vnVar2.b(0.3f, 220L, k63Var);
        vnVar2.setTextSize(pl.M(13.0f));
        vnVar2.setGravity(17);
        uub.U(vnVar2, wtb.I6, stbVar);
        vnVar2.setEmojiColor(-1);
        vnVar2.setEmojiCacheType(19);
        vnVar2.setImportantForAccessibility(2);
        addView(vnVar2, sye.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        vn vnVar3 = new vn(context, true, true, true);
        this.d = vnVar3;
        vnVar3.b(0.3f, 220L, k63Var);
        vnVar3.setTextSize(pl.M(13.0f));
        vnVar3.setGravity(5);
        vnVar3.setTextColor(wtb.v0(i, stbVar));
        vnVar3.setEmojiColor(-1);
        vnVar3.setEmojiCacheType(19);
        vnVar3.setImportantForAccessibility(2);
        addView(vnVar3, sye.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        a01 a01Var = new a01(context, false, stbVar, (byte) 2);
        this.e = a01Var;
        a01Var.setReportChanges(true);
        a01Var.setDelegate(new gw8((Object) this, (byte) 15));
        addView(a01Var, sye.d(-1, 38.0f, 55, 6.0f, 30.0f, 6.0f, 0.0f));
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
        tsa tsaVar = this.r;
        if (tsaVar.c != null) {
            int i2 = 1;
            while (true) {
                tsa tsaVar2 = this.r;
                int[] iArr = tsaVar2.c;
                if (i2 >= iArr.length) {
                    tsaVar = tsaVar2;
                    break;
                }
                int i3 = iArr[i2 - 1];
                int i4 = iArr[i2];
                if (i >= i3 && i <= i4) {
                    return (1.0f / (iArr.length - 1)) * ((Math.round(((i - i3) / (i4 - i3)) * tsaVar2.d) / this.r.d) + r4);
                }
                i2++;
            }
        }
        return Utilities.l((i - tsaVar.b()) / (this.r.a() - this.r.b()));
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

    public final void d(int i, tsa tsaVar, qic qicVar) {
        this.f = i;
        this.r = tsaVar;
        this.n = qicVar;
        this.e.e(false, b(i));
        e(i, false);
    }

    public final void e(int i, boolean z) {
        tsa tsaVar = this.r;
        if (tsaVar == null || tsaVar.e == null) {
            return;
        }
        vn vnVar = this.b;
        vnVar.a();
        vn vnVar2 = this.d;
        vnVar2.a();
        vn vnVar3 = this.c;
        vnVar3.a();
        vnVar3.c((CharSequence) this.r.e.g(0, Integer.valueOf(i)), z, true);
        vnVar.c((CharSequence) this.r.e.g(-1, Integer.valueOf(this.r.b())), z, true);
        vnVar2.c((CharSequence) this.r.e.g(1, Integer.valueOf(this.r.a())), z, true);
        vnVar2.c.v(wtb.v0(i >= this.r.a() ? wtb.I6 : wtb.y6, this.a), z);
        vnVar2.invalidate();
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
                ofFloat.addUpdateListener(new dja(this, (byte) 5));
                this.y.addListener(new t7(this, f, (byte) 7));
                this.y.setDuration(240L);
                this.y.start();
                return;
            }
            ColorMatrix colorMatrix = new ColorMatrix();
            this.w = f;
            colorMatrix.setSaturation(f);
            if (wtb.I.o()) {
                pl.h(colorMatrix, (1.0f - this.w) * (-0.3f));
            }
            vnVar2.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(75.0f), TLObject.FLAG_30));
        if (Build.VERSION.SDK_INT >= 29) {
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, 0, pl.M(80.0f), getMeasuredHeight()), new Rect(getMeasuredWidth() - pl.M(80.0f), 0, getMeasuredWidth(), getMeasuredHeight())));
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

    @Override // ptb
    public final void updateColors() {
        vn vnVar;
        try {
            tsa tsaVar = this.r;
            if (tsaVar == null || (vnVar = this.d) == null) {
                return;
            }
            vnVar.c.v(wtb.v0(this.f >= tsaVar.a() ? wtb.I6 : wtb.y6, this.a), false);
            vnVar.invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
