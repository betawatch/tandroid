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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class a17 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ HashMap a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ g17 c;

    public a17(g17 g17Var, HashMap hashMap, HashMap hashMap2) {
        this.c = g17Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        a38 a38Var;
        n27 n27Var;
        g17 g17Var = this.c;
        g17Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = g17Var.Y;
        if (hashSet == null || g17Var.Z == null) {
            return;
        }
        int size = hashSet.size() - g17Var.Z.size();
        boolean z = true;
        w07 w07Var = new w07(g17Var, 1 == true ? 1 : 0);
        int firstVisiblePosition = g17Var.V.getFirstVisiblePosition();
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = g17Var.V.getChildCount();
            hashMap = this.a;
            hashMap2 = this.b;
            if (i >= childCount) {
                break;
            }
            View childAt = g17Var.V.getChildAt(i);
            n27 n27Var2 = (n27) g17Var.W.getItem(firstVisiblePosition + i);
            Rect rect = (Rect) hashMap.get(n27Var2);
            int top = childAt.getTop();
            int i2 = rect != null ? rect.top : (g17Var.f0 * size) + top;
            AnimationSet animationSet = new AnimationSet(z);
            HashSet hashSet2 = g17Var.Y;
            if (hashSet2 == null || !hashSet2.contains(n27Var2)) {
                n27Var = n27Var2;
            } else {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                n27Var = n27Var2;
                alphaAnimation.setDuration(g17Var.z0);
                animationSet.addAnimation(alphaAnimation);
                i2 = top;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i2 - top, 0.0f);
            translateAnimation.setDuration(g17Var.y0);
            animationSet.addAnimation(translateAnimation);
            z = true;
            animationSet.setFillAfter(true);
            animationSet.setFillEnabled(true);
            animationSet.setInterpolator(g17Var.B0);
            if (!z2) {
                animationSet.setAnimationListener(w07Var);
                z2 = true;
            }
            childAt.clearAnimation();
            childAt.startAnimation(animationSet);
            n27 n27Var3 = n27Var;
            hashMap.remove(n27Var3);
            hashMap2.remove(n27Var3);
            i++;
        }
        for (Map.Entry entry : hashMap2.entrySet()) {
            n27 n27Var4 = (n27) entry.getKey();
            BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
            Rect rect2 = (Rect) hashMap.get(n27Var4);
            if (g17Var.Z.contains(n27Var4)) {
                a38Var = new a38(bitmapDrawable, rect2);
                a38Var.h = 0.0f;
                a38Var.e = g17Var.A0;
                a38Var.d = g17Var.B0;
            } else {
                int i3 = g17Var.f0 * size;
                a38 a38Var2 = new a38(bitmapDrawable, rect2);
                a38Var2.g = i3;
                a38Var2.e = g17Var.y0;
                a38Var2.d = g17Var.B0;
                a38Var2.l = new yt4(g17Var, n27Var4, false, (byte) 8);
                g17Var.a0.add(n27Var4);
                a38Var = a38Var2;
            }
            g17Var.V.a.add(a38Var);
        }
    }
}
