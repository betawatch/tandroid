// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rag implements View.OnApplyWindowInsetsListener {
    public final jag a;
    public mbg b;

    public rag(FrameLayout frameLayout, jag jagVar) {
        mbg mbgVar;
        this.a = jagVar;
        WeakHashMap weakHashMap = eqf.a;
        mbg a = xpf.a(frameLayout);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            mbgVar = (i >= 34 ? new bbg(a) : i >= 30 ? new abg(a) : i >= 29 ? new zag(a) : new yag(a)).b();
        } else {
            mbgVar = null;
        }
        this.b = mbgVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        int[] iArr;
        boolean z;
        if (!view.isLaidOut()) {
            this.b = mbg.h(view, windowInsets);
            return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }
        mbg h = mbg.h(view, windowInsets);
        jbg jbgVar = h.a;
        mbg mbgVar = this.b;
        if (mbgVar == null) {
            WeakHashMap weakHashMap = eqf.a;
            mbgVar = xpf.a(view);
            this.b = mbgVar;
        }
        if (mbgVar == null) {
            this.b = h;
            if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            jag i = sag.i(view);
            if (i == null || !Objects.equals(i.a, h)) {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                mbg mbgVar2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    wr5 f = jbgVar.f(i2);
                    wr5 f2 = mbgVar2.a.f(i2);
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
                    mbg mbgVar3 = this.b;
                    xag xagVar = new xag(i13, (i11 & 8) != 0 ? sag.e : (i12 & 8) != 0 ? sag.f : (i11 & 519) != 0 ? sag.g : (i12 & 519) != 0 ? sag.h : null, (i13 & 8) != 0 ? 160L : 250L);
                    xagVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(xagVar.a.a());
                    wr5 f3 = jbgVar.f(i13);
                    wr5 f4 = mbgVar3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    lq8 lq8Var = new lq8(wr5.b(min, min2, min3, Math.min(i18, i19)), wr5.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), (byte) 24);
                    sag.f(view, xagVar, h, false);
                    duration.addUpdateListener(new qag(xagVar, h, mbgVar3, i13, view));
                    duration.addListener(new t38((Object) xagVar, view, (byte) 28));
                    zd1 zd1Var = new zd1(view, xagVar, lq8Var, duration, (byte) 1);
                    if (view != null) {
                        cx7 cx7Var = new cx7(view, zd1Var);
                        view.getViewTreeObserver().addOnPreDrawListener(cx7Var);
                        view.addOnAttachStateChangeListener(cx7Var);
                    } else {
                        tag.j("view == null");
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
