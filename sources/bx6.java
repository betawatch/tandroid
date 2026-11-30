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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class bx6 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ HashMap a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ hx6 c;

    public bx6(hx6 hx6Var, HashMap hashMap, HashMap hashMap2) {
        this.c = hx6Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        px7 px7Var;
        oy6 oy6Var;
        hx6 hx6Var = this.c;
        hx6Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = hx6Var.Y;
        if (hashSet == null || hx6Var.Z == null) {
            return;
        }
        int size = hashSet.size() - hx6Var.Z.size();
        boolean z = true;
        xw6 xw6Var = new xw6(hx6Var, 1 == true ? 1 : 0);
        int firstVisiblePosition = hx6Var.V.getFirstVisiblePosition();
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = hx6Var.V.getChildCount();
            hashMap = this.a;
            hashMap2 = this.b;
            if (i >= childCount) {
                break;
            }
            View childAt = hx6Var.V.getChildAt(i);
            oy6 oy6Var2 = (oy6) hx6Var.W.getItem(firstVisiblePosition + i);
            Rect rect = (Rect) hashMap.get(oy6Var2);
            int top = childAt.getTop();
            int i2 = rect != null ? rect.top : (hx6Var.f0 * size) + top;
            AnimationSet animationSet = new AnimationSet(z);
            HashSet hashSet2 = hx6Var.Y;
            if (hashSet2 == null || !hashSet2.contains(oy6Var2)) {
                oy6Var = oy6Var2;
            } else {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                oy6Var = oy6Var2;
                alphaAnimation.setDuration(hx6Var.z0);
                animationSet.addAnimation(alphaAnimation);
                i2 = top;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i2 - top, 0.0f);
            translateAnimation.setDuration(hx6Var.y0);
            animationSet.addAnimation(translateAnimation);
            z = true;
            animationSet.setFillAfter(true);
            animationSet.setFillEnabled(true);
            animationSet.setInterpolator(hx6Var.B0);
            if (!z2) {
                animationSet.setAnimationListener(xw6Var);
                z2 = true;
            }
            childAt.clearAnimation();
            childAt.startAnimation(animationSet);
            oy6 oy6Var3 = oy6Var;
            hashMap.remove(oy6Var3);
            hashMap2.remove(oy6Var3);
            i++;
        }
        for (Map.Entry entry : hashMap2.entrySet()) {
            oy6 oy6Var4 = (oy6) entry.getKey();
            BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
            Rect rect2 = (Rect) hashMap.get(oy6Var4);
            if (hx6Var.Z.contains(oy6Var4)) {
                px7Var = new px7(bitmapDrawable, rect2);
                px7Var.h = 0.0f;
                px7Var.e = hx6Var.A0;
                px7Var.d = hx6Var.B0;
            } else {
                int i3 = hx6Var.f0 * size;
                px7 px7Var2 = new px7(bitmapDrawable, rect2);
                px7Var2.g = i3;
                px7Var2.e = hx6Var.y0;
                px7Var2.d = hx6Var.B0;
                px7Var2.l = new wn4(hx6Var, oy6Var4, false, (byte) 10);
                hx6Var.a0.add(oy6Var4);
                px7Var = px7Var2;
            }
            hx6Var.V.a.add(px7Var);
        }
    }
}
