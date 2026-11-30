// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class g6d implements View.OnApplyWindowInsetsListener {
    public final y5d a;
    public a7d b;

    public g6d(FrameLayout frameLayout, y5d y5dVar) {
        a7d a7dVar;
        this.a = y5dVar;
        WeakHashMap weakHashMap = hlc.a;
        a7d a = alc.a(frameLayout);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            a7dVar = (i >= 34 ? new p6d(a) : i >= 30 ? new o6d(a) : i >= 29 ? new n6d(a) : new m6d(a)).b();
        } else {
            a7dVar = null;
        }
        this.b = a7dVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        int[] iArr;
        boolean z;
        if (!view.isLaidOut()) {
            this.b = a7d.h(view, windowInsets);
            return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }
        a7d h = a7d.h(view, windowInsets);
        x6d x6dVar = h.a;
        a7d a7dVar = this.b;
        if (a7dVar == null) {
            WeakHashMap weakHashMap = hlc.a;
            a7dVar = alc.a(view);
            this.b = a7dVar;
        }
        if (a7dVar == null) {
            this.b = h;
            if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            y5d i = h6d.i(view);
            if (i == null || !Objects.equals(i.a, h)) {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                a7d a7dVar2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    os5 f = x6dVar.f(i2);
                    os5 f2 = a7dVar2.a.f(i2);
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
                    a7d a7dVar3 = this.b;
                    l6d l6dVar = new l6d(i13, (i11 & 8) != 0 ? h6d.e : (i12 & 8) != 0 ? h6d.f : (i11 & 519) != 0 ? h6d.g : (i12 & 519) != 0 ? h6d.h : null, (i13 & 8) != 0 ? 160L : 250L);
                    l6dVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(l6dVar.a.a());
                    os5 f3 = x6dVar.f(i13);
                    os5 f4 = a7dVar3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    gbb gbbVar = new gbb(os5.b(min, min2, min3, Math.min(i18, i19)), os5.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), (byte) 8);
                    h6d.f(view, h, false);
                    duration.addUpdateListener(new f6d(l6dVar, h, a7dVar3, i13, view));
                    duration.addListener(new fh8((Object) l6dVar, view, (byte) 25));
                    xy1 xy1Var = new xy1(view, l6dVar, gbbVar, duration);
                    if (view != null) {
                        tw7 tw7Var = new tw7(view, xy1Var);
                        view.getViewTreeObserver().addOnPreDrawListener(tw7Var);
                        view.addOnAttachStateChangeListener(tw7Var);
                    } else {
                        p4d.j("view == null");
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
