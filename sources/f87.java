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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class f87 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ HashMap a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ l87 c;

    public f87(l87 l87Var, HashMap hashMap, HashMap hashMap2) {
        this.c = l87Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        cb8 cb8Var;
        t97 t97Var;
        l87 l87Var = this.c;
        l87Var.Y.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = l87Var.b0;
        if (hashSet == null || l87Var.c0 == null) {
            return;
        }
        int size = hashSet.size() - l87Var.c0.size();
        boolean z = true;
        b87 b87Var = new b87(l87Var, 1 == true ? 1 : 0);
        int firstVisiblePosition = l87Var.Y.getFirstVisiblePosition();
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = l87Var.Y.getChildCount();
            hashMap = this.a;
            hashMap2 = this.b;
            if (i >= childCount) {
                break;
            }
            View childAt = l87Var.Y.getChildAt(i);
            t97 t97Var2 = (t97) l87Var.Z.getItem(firstVisiblePosition + i);
            Rect rect = (Rect) hashMap.get(t97Var2);
            int top = childAt.getTop();
            int i2 = rect != null ? rect.top : (l87Var.i0 * size) + top;
            AnimationSet animationSet = new AnimationSet(z);
            HashSet hashSet2 = l87Var.b0;
            if (hashSet2 == null || !hashSet2.contains(t97Var2)) {
                t97Var = t97Var2;
            } else {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                t97Var = t97Var2;
                alphaAnimation.setDuration(l87Var.C0);
                animationSet.addAnimation(alphaAnimation);
                i2 = top;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i2 - top, 0.0f);
            translateAnimation.setDuration(l87Var.B0);
            animationSet.addAnimation(translateAnimation);
            z = true;
            animationSet.setFillAfter(true);
            animationSet.setFillEnabled(true);
            animationSet.setInterpolator(l87Var.E0);
            if (!z2) {
                animationSet.setAnimationListener(b87Var);
                z2 = true;
            }
            childAt.clearAnimation();
            childAt.startAnimation(animationSet);
            t97 t97Var3 = t97Var;
            hashMap.remove(t97Var3);
            hashMap2.remove(t97Var3);
            i++;
        }
        for (Map.Entry entry : hashMap2.entrySet()) {
            t97 t97Var4 = (t97) entry.getKey();
            BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
            Rect rect2 = (Rect) hashMap.get(t97Var4);
            if (l87Var.c0.contains(t97Var4)) {
                cb8Var = new cb8(bitmapDrawable, rect2);
                cb8Var.h = 0.0f;
                cb8Var.e = l87Var.D0;
                cb8Var.d = l87Var.E0;
            } else {
                int i3 = l87Var.i0 * size;
                cb8 cb8Var2 = new cb8(bitmapDrawable, rect2);
                cb8Var2.g = i3;
                cb8Var2.e = l87Var.B0;
                cb8Var2.d = l87Var.E0;
                cb8Var2.l = new aj4(l87Var, t97Var4, false, (byte) 12);
                l87Var.d0.add(t97Var4);
                cb8Var = cb8Var2;
            }
            l87Var.Y.a.add(cb8Var);
        }
    }
}
