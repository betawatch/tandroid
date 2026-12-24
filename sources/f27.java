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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class f27 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ HashMap a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ l27 c;

    public f27(l27 l27Var, HashMap hashMap, HashMap hashMap2) {
        this.c = l27Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        p48 p48Var;
        s37 s37Var;
        l27 l27Var = this.c;
        l27Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = l27Var.Y;
        if (hashSet == null || l27Var.Z == null) {
            return;
        }
        int size = hashSet.size() - l27Var.Z.size();
        boolean z = true;
        b27 b27Var = new b27(l27Var, 1 == true ? 1 : 0);
        int firstVisiblePosition = l27Var.V.getFirstVisiblePosition();
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = l27Var.V.getChildCount();
            hashMap = this.a;
            hashMap2 = this.b;
            if (i >= childCount) {
                break;
            }
            View childAt = l27Var.V.getChildAt(i);
            s37 s37Var2 = (s37) l27Var.W.getItem(firstVisiblePosition + i);
            Rect rect = (Rect) hashMap.get(s37Var2);
            int top = childAt.getTop();
            int i2 = rect != null ? rect.top : (l27Var.f0 * size) + top;
            AnimationSet animationSet = new AnimationSet(z);
            HashSet hashSet2 = l27Var.Y;
            if (hashSet2 == null || !hashSet2.contains(s37Var2)) {
                s37Var = s37Var2;
            } else {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                s37Var = s37Var2;
                alphaAnimation.setDuration(l27Var.z0);
                animationSet.addAnimation(alphaAnimation);
                i2 = top;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i2 - top, 0.0f);
            translateAnimation.setDuration(l27Var.y0);
            animationSet.addAnimation(translateAnimation);
            z = true;
            animationSet.setFillAfter(true);
            animationSet.setFillEnabled(true);
            animationSet.setInterpolator(l27Var.B0);
            if (!z2) {
                animationSet.setAnimationListener(b27Var);
                z2 = true;
            }
            childAt.clearAnimation();
            childAt.startAnimation(animationSet);
            s37 s37Var3 = s37Var;
            hashMap.remove(s37Var3);
            hashMap2.remove(s37Var3);
            i++;
        }
        for (Map.Entry entry : hashMap2.entrySet()) {
            s37 s37Var4 = (s37) entry.getKey();
            BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
            Rect rect2 = (Rect) hashMap.get(s37Var4);
            if (l27Var.Z.contains(s37Var4)) {
                p48Var = new p48(bitmapDrawable, rect2);
                p48Var.h = 0.0f;
                p48Var.e = l27Var.A0;
                p48Var.d = l27Var.B0;
            } else {
                int i3 = l27Var.f0 * size;
                p48 p48Var2 = new p48(bitmapDrawable, rect2);
                p48Var2.g = i3;
                p48Var2.e = l27Var.y0;
                p48Var2.d = l27Var.B0;
                p48Var2.l = new xq4(l27Var, s37Var4, false, (byte) 9);
                l27Var.a0.add(s37Var4);
                p48Var = p48Var2;
            }
            l27Var.V.a.add(p48Var);
        }
    }
}
