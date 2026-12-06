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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jz6 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ HashMap a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ pz6 c;

    public jz6(pz6 pz6Var, HashMap hashMap, HashMap hashMap2) {
        this.c = pz6Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        z08 z08Var;
        x07 x07Var;
        pz6 pz6Var = this.c;
        pz6Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = pz6Var.Y;
        if (hashSet == null || pz6Var.Z == null) {
            return;
        }
        int size = hashSet.size() - pz6Var.Z.size();
        boolean z = true;
        fz6 fz6Var = new fz6(pz6Var, 1 == true ? 1 : 0);
        int firstVisiblePosition = pz6Var.V.getFirstVisiblePosition();
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = pz6Var.V.getChildCount();
            hashMap = this.a;
            hashMap2 = this.b;
            if (i >= childCount) {
                break;
            }
            View childAt = pz6Var.V.getChildAt(i);
            x07 x07Var2 = (x07) pz6Var.W.getItem(firstVisiblePosition + i);
            Rect rect = (Rect) hashMap.get(x07Var2);
            int top = childAt.getTop();
            int i2 = rect != null ? rect.top : (pz6Var.f0 * size) + top;
            AnimationSet animationSet = new AnimationSet(z);
            HashSet hashSet2 = pz6Var.Y;
            if (hashSet2 == null || !hashSet2.contains(x07Var2)) {
                x07Var = x07Var2;
            } else {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                x07Var = x07Var2;
                alphaAnimation.setDuration(pz6Var.z0);
                animationSet.addAnimation(alphaAnimation);
                i2 = top;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i2 - top, 0.0f);
            translateAnimation.setDuration(pz6Var.y0);
            animationSet.addAnimation(translateAnimation);
            z = true;
            animationSet.setFillAfter(true);
            animationSet.setFillEnabled(true);
            animationSet.setInterpolator(pz6Var.B0);
            if (!z2) {
                animationSet.setAnimationListener(fz6Var);
                z2 = true;
            }
            childAt.clearAnimation();
            childAt.startAnimation(animationSet);
            x07 x07Var3 = x07Var;
            hashMap.remove(x07Var3);
            hashMap2.remove(x07Var3);
            i++;
        }
        for (Map.Entry entry : hashMap2.entrySet()) {
            x07 x07Var4 = (x07) entry.getKey();
            BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
            Rect rect2 = (Rect) hashMap.get(x07Var4);
            if (pz6Var.Z.contains(x07Var4)) {
                z08Var = new z08(bitmapDrawable, rect2);
                z08Var.h = 0.0f;
                z08Var.e = pz6Var.A0;
                z08Var.d = pz6Var.B0;
            } else {
                int i3 = pz6Var.f0 * size;
                z08 z08Var2 = new z08(bitmapDrawable, rect2);
                z08Var2.g = i3;
                z08Var2.e = pz6Var.y0;
                z08Var2.d = pz6Var.B0;
                z08Var2.l = new et4(pz6Var, x07Var4, false, (byte) 8);
                pz6Var.a0.add(x07Var4);
                z08Var = z08Var2;
            }
            pz6Var.V.a.add(z08Var);
        }
    }
}
