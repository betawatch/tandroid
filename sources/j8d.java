// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class j8d implements View.OnApplyWindowInsetsListener {
    public final b8d a;
    public d9d b;

    public j8d(FrameLayout frameLayout, b8d b8dVar) {
        d9d d9dVar;
        this.a = b8dVar;
        WeakHashMap weakHashMap = jnc.a;
        d9d a = cnc.a(frameLayout);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            d9dVar = (i >= 34 ? new s8d(a) : i >= 30 ? new r8d(a) : i >= 29 ? new q8d(a) : new p8d(a)).b();
        } else {
            d9dVar = null;
        }
        this.b = d9dVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        int[] iArr;
        boolean z;
        if (!view.isLaidOut()) {
            this.b = d9d.h(view, windowInsets);
            return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }
        d9d h = d9d.h(view, windowInsets);
        a9d a9dVar = h.a;
        d9d d9dVar = this.b;
        if (d9dVar == null) {
            WeakHashMap weakHashMap = jnc.a;
            d9dVar = cnc.a(view);
            this.b = d9dVar;
        }
        if (d9dVar == null) {
            this.b = h;
            if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            b8d i = k8d.i(view);
            if (i == null || !Objects.equals(i.a, h)) {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                d9d d9dVar2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    eu5 f = a9dVar.f(i2);
                    eu5 f2 = d9dVar2.a.f(i2);
                    int i3 = f.a;
                    int i4 = f.d;
                    int i5 = f.c;
                    int i6 = f.b;
                    int i7 = f2.a;
                    int i8 = f2.d;
                    int i9 = f2.c;
                    int i10 = f2.b;
                    if (i3 > i7 || i6 > i10 || i5 > i9 || i4 > i8) {
                        iArr = iArr2;
                        z = true;
                    } else {
                        iArr = iArr2;
                        z = false;
                    }
                    if (z != (i3 < i7 || i6 < i10 || i5 < i9 || i4 < i8)) {
                        if (z) {
                            iArr[0] = iArr[0] | i2;
                        } else {
                            iArr3[0] = iArr3[0] | i2;
                        }
                    }
                    i2 <<= 1;
                    iArr2 = iArr;
                }
                boolean z2 = false;
                int i11 = iArr2[0];
                int i12 = iArr3[0];
                int i13 = i11 | i12;
                if (i13 == 0) {
                    this.b = h;
                    if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                } else {
                    d9d d9dVar3 = this.b;
                    o8d o8dVar = new o8d(i13, (i11 & 8) != 0 ? k8d.e : (i12 & 8) != 0 ? k8d.f : (i11 & 519) != 0 ? k8d.g : (i12 & 519) != 0 ? k8d.h : null, (i13 & 8) != 0 ? 160L : 250L);
                    o8dVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(o8dVar.a.a());
                    eu5 f3 = a9dVar.f(i13);
                    eu5 f4 = d9dVar3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    ipb ipbVar = new ipb(eu5.b(min, min2, min3, Math.min(i18, i19)), eu5.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), z2, (byte) 5);
                    k8d.f(view, o8dVar, h, false);
                    duration.addUpdateListener(new i8d(o8dVar, h, d9dVar3, i13, view));
                    duration.addListener(new zi8((Object) o8dVar, view, (byte) 25));
                    de1 de1Var = new de1(view, o8dVar, ipbVar, duration, (byte) 1);
                    if (view != null) {
                        ny7 ny7Var = new ny7(view, de1Var);
                        view.getViewTreeObserver().addOnPreDrawListener(ny7Var);
                        view.addOnAttachStateChangeListener(ny7Var);
                    } else {
                        g7d.j("view == null");
                    }
                    this.b = h;
                    if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                }
            } else if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        }
        return windowInsets;
    }
}
