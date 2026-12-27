// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class n7f implements View.OnApplyWindowInsetsListener {
    public final f7f a;
    public h8f b;

    public n7f(FrameLayout frameLayout, f7f f7fVar) {
        h8f h8fVar;
        this.a = f7fVar;
        WeakHashMap weakHashMap = dme.a;
        h8f a = wle.a(frameLayout);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            h8fVar = (i >= 34 ? new w7f(a) : i >= 30 ? new v7f(a) : i >= 29 ? new u7f(a) : new t7f(a)).b();
        } else {
            h8fVar = null;
        }
        this.b = h8fVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        int[] iArr;
        boolean z;
        if (!view.isLaidOut()) {
            this.b = h8f.h(view, windowInsets);
            return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }
        h8f h = h8f.h(view, windowInsets);
        e8f e8fVar = h.a;
        h8f h8fVar = this.b;
        if (h8fVar == null) {
            WeakHashMap weakHashMap = dme.a;
            h8fVar = wle.a(view);
            this.b = h8fVar;
        }
        if (h8fVar == null) {
            this.b = h;
            if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            f7f i = o7f.i(view);
            if (i == null || !Objects.equals(i.a, h)) {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                h8f h8fVar2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    r26 f = e8fVar.f(i2);
                    r26 f2 = h8fVar2.a.f(i2);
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
                    h8f h8fVar3 = this.b;
                    s7f s7fVar = new s7f(i13, (i11 & 8) != 0 ? o7f.e : (i12 & 8) != 0 ? o7f.f : (i11 & 519) != 0 ? o7f.g : (i12 & 519) != 0 ? o7f.h : null, (i13 & 8) != 0 ? 160L : 250L);
                    s7fVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(s7fVar.a.a());
                    r26 f3 = e8fVar.f(i13);
                    r26 f4 = h8fVar3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    y4b y4bVar = new y4b(r26.b(min, min2, min3, Math.min(i18, i19)), r26.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), (byte) 9);
                    o7f.f(view, s7fVar, h, false);
                    duration.addUpdateListener(new m7f(s7fVar, h, h8fVar3, i13, view));
                    duration.addListener(new ag8((Object) s7fVar, view, (byte) 27));
                    bg1 bg1Var = new bg1(view, s7fVar, y4bVar, duration, (byte) 1);
                    if (view != null) {
                        d98 d98Var = new d98(view, bg1Var);
                        view.getViewTreeObserver().addOnPreDrawListener(d98Var);
                        view.addOnAttachStateChangeListener(d98Var);
                    } else {
                        j9f.i("view == null");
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
