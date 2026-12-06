// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class fad implements View.OnApplyWindowInsetsListener {
    public final x9d a;
    public zad b;

    public fad(FrameLayout frameLayout, x9d x9dVar) {
        zad zadVar;
        this.a = x9dVar;
        WeakHashMap weakHashMap = gpc.a;
        zad a = zoc.a(frameLayout);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            zadVar = (i >= 34 ? new oad(a) : i >= 30 ? new nad(a) : i >= 29 ? new mad(a) : new lad(a)).b();
        } else {
            zadVar = null;
        }
        this.b = zadVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        int[] iArr;
        boolean z;
        if (!view.isLaidOut()) {
            this.b = zad.h(view, windowInsets);
            return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }
        zad h = zad.h(view, windowInsets);
        wad wadVar = h.a;
        zad zadVar = this.b;
        if (zadVar == null) {
            WeakHashMap weakHashMap = gpc.a;
            zadVar = zoc.a(view);
            this.b = zadVar;
        }
        if (zadVar == null) {
            this.b = h;
            if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            x9d i = gad.i(view);
            if (i == null || !Objects.equals(i.a, h)) {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                zad zadVar2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    uu5 f = wadVar.f(i2);
                    uu5 f2 = zadVar2.a.f(i2);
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
                int i11 = iArr2[0];
                int i12 = iArr3[0];
                int i13 = i11 | i12;
                if (i13 == 0) {
                    this.b = h;
                    if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                } else {
                    zad zadVar3 = this.b;
                    kad kadVar = new kad(i13, (i11 & 8) != 0 ? gad.e : (i12 & 8) != 0 ? gad.f : (i11 & 519) != 0 ? gad.g : (i12 & 519) != 0 ? gad.h : null, (i13 & 8) != 0 ? 160L : 250L);
                    kadVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(kadVar.a.a());
                    uu5 f3 = wadVar.f(i13);
                    uu5 f4 = zadVar3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    cxa cxaVar = new cxa(uu5.b(min, min2, min3, Math.min(i18, i19)), uu5.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), (byte) 8);
                    gad.f(view, kadVar, h, false);
                    duration.addUpdateListener(new ead(kadVar, h, zadVar3, i13, view));
                    duration.addListener(new li8((Object) kadVar, view, (byte) 26));
                    je1 je1Var = new je1(view, kadVar, cxaVar, duration, (byte) 1);
                    if (view != null) {
                        d08 d08Var = new d08(view, je1Var);
                        view.getViewTreeObserver().addOnPreDrawListener(d08Var);
                        view.addOnAttachStateChangeListener(d08Var);
                    } else {
                        i8d.i("view == null");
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
