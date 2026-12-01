// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class k7d implements View.OnApplyWindowInsetsListener {
    public final c7d a;
    public e8d b;

    public k7d(FrameLayout frameLayout, c7d c7dVar) {
        e8d e8dVar;
        this.a = c7dVar;
        WeakHashMap weakHashMap = lmc.a;
        e8d a = emc.a(frameLayout);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            e8dVar = (i >= 34 ? new t7d(a) : i >= 30 ? new s7d(a) : i >= 29 ? new r7d(a) : new q7d(a)).b();
        } else {
            e8dVar = null;
        }
        this.b = e8dVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        int[] iArr;
        boolean z;
        if (!view.isLaidOut()) {
            this.b = e8d.h(view, windowInsets);
            return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }
        e8d h = e8d.h(view, windowInsets);
        b8d b8dVar = h.a;
        e8d e8dVar = this.b;
        if (e8dVar == null) {
            WeakHashMap weakHashMap = lmc.a;
            e8dVar = emc.a(view);
            this.b = e8dVar;
        }
        if (e8dVar == null) {
            this.b = h;
            if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            c7d i = l7d.i(view);
            if (i == null || !Objects.equals(i.a, h)) {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                e8d e8dVar2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    lt5 f = b8dVar.f(i2);
                    lt5 f2 = e8dVar2.a.f(i2);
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
                    e8d e8dVar3 = this.b;
                    p7d p7dVar = new p7d(i13, (i11 & 8) != 0 ? l7d.e : (i12 & 8) != 0 ? l7d.f : (i11 & 519) != 0 ? l7d.g : (i12 & 519) != 0 ? l7d.h : null, (i13 & 8) != 0 ? 160L : 250L);
                    p7dVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(p7dVar.a.a());
                    lt5 f3 = b8dVar.f(i13);
                    lt5 f4 = e8dVar3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    whb whbVar = new whb(lt5.b(min, min2, min3, Math.min(i18, i19)), lt5.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), z2, (byte) 7);
                    l7d.f(view, p7dVar, h, false);
                    duration.addUpdateListener(new j7d(p7dVar, h, e8dVar3, i13, view));
                    duration.addListener(new ji8((Object) p7dVar, view, (byte) 25));
                    rd1 rd1Var = new rd1(view, p7dVar, whbVar, duration, (byte) 1);
                    if (view != null) {
                        xx7 xx7Var = new xx7(view, rd1Var);
                        view.getViewTreeObserver().addOnPreDrawListener(xx7Var);
                        view.addOnAttachStateChangeListener(xx7Var);
                    } else {
                        s5d.j("view == null");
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
