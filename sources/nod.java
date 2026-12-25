// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class nod implements View.OnApplyWindowInsetsListener {
    public final fod a;
    public ipd b;

    public nod(FrameLayout frameLayout, fod fodVar) {
        ipd ipdVar;
        this.a = fodVar;
        WeakHashMap weakHashMap = b3d.a;
        ipd a = u2d.a(frameLayout);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            ipdVar = (i >= 34 ? new xod(a) : i >= 30 ? new wod(a) : i >= 29 ? new vod(a) : new uod(a)).b();
        } else {
            ipdVar = null;
        }
        this.b = ipdVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        int[] iArr;
        boolean z;
        if (!view.isLaidOut()) {
            this.b = ipd.h(view, windowInsets);
            return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }
        ipd h = ipd.h(view, windowInsets);
        fpd fpdVar = h.a;
        ipd ipdVar = this.b;
        if (ipdVar == null) {
            WeakHashMap weakHashMap = b3d.a;
            ipdVar = u2d.a(view);
            this.b = ipdVar;
        }
        if (ipdVar == null) {
            this.b = h;
            if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            fod i = ood.i(view);
            if (i == null || !Objects.equals(i.a, h)) {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                ipd ipdVar2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    x26 f = fpdVar.f(i2);
                    x26 f2 = ipdVar2.a.f(i2);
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
                    ipd ipdVar3 = this.b;
                    tod todVar = new tod(i13, (i11 & 8) != 0 ? ood.e : (i12 & 8) != 0 ? ood.f : (i11 & 519) != 0 ? ood.g : (i12 & 519) != 0 ? ood.h : null, (i13 & 8) != 0 ? 160L : 250L);
                    todVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(todVar.a.a());
                    x26 f3 = fpdVar.f(i13);
                    x26 f4 = ipdVar3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    f5b f5bVar = new f5b(x26.b(min, min2, min3, Math.min(i18, i19)), x26.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), (byte) 9);
                    ood.f(view, todVar, h, false);
                    duration.addUpdateListener(new mod(todVar, h, ipdVar3, i13, view));
                    duration.addListener(new fg8((Object) todVar, view, (byte) 27));
                    gg1 gg1Var = new gg1(view, todVar, f5bVar, duration, (byte) 1);
                    if (view != null) {
                        i98 i98Var = new i98(view, gg1Var);
                        view.getViewTreeObserver().addOnPreDrawListener(i98Var);
                        view.addOnAttachStateChangeListener(i98Var);
                    } else {
                        pod.j("view == null");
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
