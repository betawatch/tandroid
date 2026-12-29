// default package

import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class h27 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ HashMap a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ n27 c;

    public h27(n27 n27Var, HashMap hashMap, HashMap hashMap2) {
        this.c = n27Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        y48 y48Var;
        v37 v37Var;
        n27 n27Var = this.c;
        n27Var.Y.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = n27Var.b0;
        if (hashSet == null || n27Var.c0 == null) {
            return;
        }
        int size = hashSet.size() - n27Var.c0.size();
        boolean z = true;
        e27 e27Var = new e27(n27Var, 1 == true ? 1 : 0);
        int firstVisiblePosition = n27Var.Y.getFirstVisiblePosition();
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = n27Var.Y.getChildCount();
            hashMap = this.a;
            hashMap2 = this.b;
            if (i >= childCount) {
                break;
            }
            View childAt = n27Var.Y.getChildAt(i);
            v37 v37Var2 = (v37) n27Var.Z.getItem(firstVisiblePosition + i);
            Rect rect = (Rect) hashMap.get(v37Var2);
            int top = childAt.getTop();
            int i2 = rect != null ? rect.top : (n27Var.i0 * size) + top;
            AnimationSet animationSet = new AnimationSet(z);
            HashSet hashSet2 = n27Var.b0;
            if (hashSet2 == null || !hashSet2.contains(v37Var2)) {
                v37Var = v37Var2;
            } else {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                v37Var = v37Var2;
                alphaAnimation.setDuration(n27Var.C0);
                animationSet.addAnimation(alphaAnimation);
                i2 = top;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i2 - top, 0.0f);
            translateAnimation.setDuration(n27Var.B0);
            animationSet.addAnimation(translateAnimation);
            z = true;
            animationSet.setFillAfter(true);
            animationSet.setFillEnabled(true);
            animationSet.setInterpolator(n27Var.E0);
            if (!z2) {
                animationSet.setAnimationListener(e27Var);
                z2 = true;
            }
            childAt.clearAnimation();
            childAt.startAnimation(animationSet);
            v37 v37Var3 = v37Var;
            hashMap.remove(v37Var3);
            hashMap2.remove(v37Var3);
            i++;
        }
        for (Map.Entry entry : hashMap2.entrySet()) {
            v37 v37Var4 = (v37) entry.getKey();
            BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
            Rect rect2 = (Rect) hashMap.get(v37Var4);
            if (n27Var.c0.contains(v37Var4)) {
                y48Var = new y48(bitmapDrawable, rect2);
                y48Var.h = 0.0f;
                y48Var.e = n27Var.D0;
                y48Var.d = n27Var.E0;
            } else {
                int i3 = n27Var.i0 * size;
                y48 y48Var2 = new y48(bitmapDrawable, rect2);
                y48Var2.g = i3;
                y48Var2.e = n27Var.B0;
                y48Var2.d = n27Var.E0;
                y48Var2.l = new kf4(n27Var, v37Var4, false, (byte) 14);
                n27Var.d0.add(v37Var4);
                y48Var = y48Var2;
            }
            n27Var.Y.a.add(y48Var);
        }
    }
}
