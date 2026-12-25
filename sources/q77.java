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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class q77 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ HashMap a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ w77 c;

    public q77(w77 w77Var, HashMap hashMap, HashMap hashMap2) {
        this.c = w77Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        fa8 fa8Var;
        e97 e97Var;
        w77 w77Var = this.c;
        w77Var.Y.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = w77Var.b0;
        if (hashSet == null || w77Var.c0 == null) {
            return;
        }
        int size = hashSet.size() - w77Var.c0.size();
        boolean z = true;
        m77 m77Var = new m77(w77Var, 1 == true ? 1 : 0);
        int firstVisiblePosition = w77Var.Y.getFirstVisiblePosition();
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = w77Var.Y.getChildCount();
            hashMap = this.a;
            hashMap2 = this.b;
            if (i >= childCount) {
                break;
            }
            View childAt = w77Var.Y.getChildAt(i);
            e97 e97Var2 = (e97) w77Var.Z.getItem(firstVisiblePosition + i);
            Rect rect = (Rect) hashMap.get(e97Var2);
            int top = childAt.getTop();
            int i2 = rect != null ? rect.top : (w77Var.i0 * size) + top;
            AnimationSet animationSet = new AnimationSet(z);
            HashSet hashSet2 = w77Var.b0;
            if (hashSet2 == null || !hashSet2.contains(e97Var2)) {
                e97Var = e97Var2;
            } else {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                e97Var = e97Var2;
                alphaAnimation.setDuration(w77Var.C0);
                animationSet.addAnimation(alphaAnimation);
                i2 = top;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i2 - top, 0.0f);
            translateAnimation.setDuration(w77Var.B0);
            animationSet.addAnimation(translateAnimation);
            z = true;
            animationSet.setFillAfter(true);
            animationSet.setFillEnabled(true);
            animationSet.setInterpolator(w77Var.E0);
            if (!z2) {
                animationSet.setAnimationListener(m77Var);
                z2 = true;
            }
            childAt.clearAnimation();
            childAt.startAnimation(animationSet);
            e97 e97Var3 = e97Var;
            hashMap.remove(e97Var3);
            hashMap2.remove(e97Var3);
            i++;
        }
        for (Map.Entry entry : hashMap2.entrySet()) {
            e97 e97Var4 = (e97) entry.getKey();
            BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
            Rect rect2 = (Rect) hashMap.get(e97Var4);
            if (w77Var.c0.contains(e97Var4)) {
                fa8Var = new fa8(bitmapDrawable, rect2);
                fa8Var.h = 0.0f;
                fa8Var.e = w77Var.D0;
                fa8Var.d = w77Var.E0;
            } else {
                int i3 = w77Var.i0 * size;
                fa8 fa8Var2 = new fa8(bitmapDrawable, rect2);
                fa8Var2.g = i3;
                fa8Var2.e = w77Var.B0;
                fa8Var2.d = w77Var.E0;
                fa8Var2.l = new yi4(w77Var, e97Var4, false, (byte) 12);
                w77Var.d0.add(e97Var4);
                fa8Var = fa8Var2;
            }
            w77Var.Y.a.add(fa8Var);
        }
    }
}
