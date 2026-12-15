// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class kcd implements View.OnApplyWindowInsetsListener {
    public final ccd a;
    public edd b;

    public kcd(FrameLayout frameLayout, ccd ccdVar) {
        edd eddVar;
        this.a = ccdVar;
        WeakHashMap weakHashMap = jrc.a;
        edd a = crc.a(frameLayout);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            eddVar = (i >= 34 ? new tcd(a) : i >= 30 ? new scd(a) : i >= 29 ? new rcd(a) : new qcd(a)).b();
        } else {
            eddVar = null;
        }
        this.b = eddVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        int[] iArr;
        boolean z;
        if (!view.isLaidOut()) {
            this.b = edd.h(view, windowInsets);
            return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }
        edd h = edd.h(view, windowInsets);
        bdd bddVar = h.a;
        edd eddVar = this.b;
        if (eddVar == null) {
            WeakHashMap weakHashMap = jrc.a;
            eddVar = crc.a(view);
            this.b = eddVar;
        }
        if (eddVar == null) {
            this.b = h;
            if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            ccd i = lcd.i(view);
            if (i == null || !Objects.equals(i.a, h)) {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                edd eddVar2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    sw5 f = bddVar.f(i2);
                    sw5 f2 = eddVar2.a.f(i2);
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
                    edd eddVar3 = this.b;
                    pcd pcdVar = new pcd(i13, (i11 & 8) != 0 ? lcd.e : (i12 & 8) != 0 ? lcd.f : (i11 & 519) != 0 ? lcd.g : (i12 & 519) != 0 ? lcd.h : null, (i13 & 8) != 0 ? 160L : 250L);
                    pcdVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(pcdVar.a.a());
                    sw5 f3 = bddVar.f(i13);
                    sw5 f4 = eddVar3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    jgc jgcVar = new jgc(sw5.b(min, min2, min3, Math.min(i18, i19)), sw5.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), (byte) 6);
                    lcd.f(view, pcdVar, h, false);
                    duration.addUpdateListener(new jcd(pcdVar, h, eddVar3, i13, view));
                    duration.addListener(new w88((Object) pcdVar, view, (byte) 27));
                    re1 re1Var = new re1(view, pcdVar, jgcVar, duration, (byte) 1);
                    if (view != null) {
                        z18 z18Var = new z18(view, re1Var);
                        view.getViewTreeObserver().addOnPreDrawListener(z18Var);
                        view.addOnAttachStateChangeListener(z18Var);
                    } else {
                        oad.f("view == null");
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
