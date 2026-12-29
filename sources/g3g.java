// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class g3g implements View.OnApplyWindowInsetsListener {
    public final y2g a;
    public b4g b;

    public g3g(FrameLayout frameLayout, y2g y2gVar) {
        b4g b4gVar;
        this.a = y2gVar;
        WeakHashMap weakHashMap = cif.a;
        b4g a = vhf.a(frameLayout);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            b4gVar = (i >= 34 ? new q3g(a) : i >= 30 ? new p3g(a) : i >= 29 ? new o3g(a) : new n3g(a)).b();
        } else {
            b4gVar = null;
        }
        this.b = b4gVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        int[] iArr;
        boolean z;
        if (!view.isLaidOut()) {
            this.b = b4g.h(view, windowInsets);
            return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }
        b4g h = b4g.h(view, windowInsets);
        y3g y3gVar = h.a;
        b4g b4gVar = this.b;
        if (b4gVar == null) {
            WeakHashMap weakHashMap = cif.a;
            b4gVar = vhf.a(view);
            this.b = b4gVar;
        }
        if (b4gVar == null) {
            this.b = h;
            if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            y2g i = h3g.i(view);
            if (i == null || !Objects.equals(i.a, h)) {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                b4g b4gVar2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    ex5 f = y3gVar.f(i2);
                    ex5 f2 = b4gVar2.a.f(i2);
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
                    b4g b4gVar3 = this.b;
                    m3g m3gVar = new m3g(i13, (i11 & 8) != 0 ? h3g.e : (i12 & 8) != 0 ? h3g.f : (i11 & 519) != 0 ? h3g.g : (i12 & 519) != 0 ? h3g.h : null, (i13 & 8) != 0 ? 160L : 250L);
                    m3gVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(m3gVar.a.a());
                    ex5 f3 = y3gVar.f(i13);
                    ex5 f4 = b4gVar3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    ul9 ul9Var = new ul9(ex5.b(min, min2, min3, Math.min(i18, i19)), ex5.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), z2, (byte) 15);
                    h3g.f(view, m3gVar, h, false);
                    duration.addUpdateListener(new f3g(m3gVar, h, b4gVar3, i13, view));
                    duration.addListener(new wa8((Object) m3gVar, view, (byte) 28));
                    ue1 ue1Var = new ue1(view, m3gVar, ul9Var, duration, (byte) 1);
                    if (view != null) {
                        c48 c48Var = new c48(view, ue1Var);
                        view.getViewTreeObserver().addOnPreDrawListener(c48Var);
                        view.addOnAttachStateChangeListener(c48Var);
                    } else {
                        i3g.j("view == null");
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
