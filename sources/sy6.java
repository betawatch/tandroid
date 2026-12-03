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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class sy6 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ HashMap a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ yy6 c;

    public sy6(yy6 yy6Var, HashMap hashMap, HashMap hashMap2) {
        this.c = yy6Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        kz7 kz7Var;
        g07 g07Var;
        yy6 yy6Var = this.c;
        yy6Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = yy6Var.Y;
        if (hashSet == null || yy6Var.Z == null) {
            return;
        }
        int size = hashSet.size() - yy6Var.Z.size();
        boolean z = true;
        oy6 oy6Var = new oy6(yy6Var, 1 == true ? 1 : 0);
        int firstVisiblePosition = yy6Var.V.getFirstVisiblePosition();
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = yy6Var.V.getChildCount();
            hashMap = this.a;
            hashMap2 = this.b;
            if (i >= childCount) {
                break;
            }
            View childAt = yy6Var.V.getChildAt(i);
            g07 g07Var2 = (g07) yy6Var.W.getItem(firstVisiblePosition + i);
            Rect rect = (Rect) hashMap.get(g07Var2);
            int top = childAt.getTop();
            int i2 = rect != null ? rect.top : (yy6Var.f0 * size) + top;
            AnimationSet animationSet = new AnimationSet(z);
            HashSet hashSet2 = yy6Var.Y;
            if (hashSet2 == null || !hashSet2.contains(g07Var2)) {
                g07Var = g07Var2;
            } else {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                g07Var = g07Var2;
                alphaAnimation.setDuration(yy6Var.z0);
                animationSet.addAnimation(alphaAnimation);
                i2 = top;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i2 - top, 0.0f);
            translateAnimation.setDuration(yy6Var.y0);
            animationSet.addAnimation(translateAnimation);
            z = true;
            animationSet.setFillAfter(true);
            animationSet.setFillEnabled(true);
            animationSet.setInterpolator(yy6Var.B0);
            if (!z2) {
                animationSet.setAnimationListener(oy6Var);
                z2 = true;
            }
            childAt.clearAnimation();
            childAt.startAnimation(animationSet);
            g07 g07Var3 = g07Var;
            hashMap.remove(g07Var3);
            hashMap2.remove(g07Var3);
            i++;
        }
        for (Map.Entry entry : hashMap2.entrySet()) {
            g07 g07Var4 = (g07) entry.getKey();
            BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
            Rect rect2 = (Rect) hashMap.get(g07Var4);
            if (yy6Var.Z.contains(g07Var4)) {
                kz7Var = new kz7(bitmapDrawable, rect2);
                kz7Var.h = 0.0f;
                kz7Var.e = yy6Var.A0;
                kz7Var.d = yy6Var.B0;
            } else {
                int i3 = yy6Var.f0 * size;
                kz7 kz7Var2 = new kz7(bitmapDrawable, rect2);
                kz7Var2.g = i3;
                kz7Var2.e = yy6Var.y0;
                kz7Var2.d = yy6Var.B0;
                kz7Var2.l = new up4(yy6Var, g07Var4, false, (byte) 9);
                yy6Var.a0.add(g07Var4);
                kz7Var = kz7Var2;
            }
            yy6Var.V.a.add(kz7Var);
        }
    }
}
