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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class u67 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ HashMap a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ a77 c;

    public u67(a77 a77Var, HashMap hashMap, HashMap hashMap2) {
        this.c = a77Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        n98 n98Var;
        h87 h87Var;
        a77 a77Var = this.c;
        a77Var.Y.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = a77Var.b0;
        if (hashSet == null || a77Var.c0 == null) {
            return;
        }
        int size = hashSet.size() - a77Var.c0.size();
        boolean z = true;
        q67 q67Var = new q67(a77Var, 1 == true ? 1 : 0);
        int firstVisiblePosition = a77Var.Y.getFirstVisiblePosition();
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = a77Var.Y.getChildCount();
            hashMap = this.a;
            hashMap2 = this.b;
            if (i >= childCount) {
                break;
            }
            View childAt = a77Var.Y.getChildAt(i);
            h87 h87Var2 = (h87) a77Var.Z.getItem(firstVisiblePosition + i);
            Rect rect = (Rect) hashMap.get(h87Var2);
            int top = childAt.getTop();
            int i2 = rect != null ? rect.top : (a77Var.i0 * size) + top;
            AnimationSet animationSet = new AnimationSet(z);
            HashSet hashSet2 = a77Var.b0;
            if (hashSet2 == null || !hashSet2.contains(h87Var2)) {
                h87Var = h87Var2;
            } else {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                h87Var = h87Var2;
                alphaAnimation.setDuration(a77Var.C0);
                animationSet.addAnimation(alphaAnimation);
                i2 = top;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i2 - top, 0.0f);
            translateAnimation.setDuration(a77Var.B0);
            animationSet.addAnimation(translateAnimation);
            z = true;
            animationSet.setFillAfter(true);
            animationSet.setFillEnabled(true);
            animationSet.setInterpolator(a77Var.E0);
            if (!z2) {
                animationSet.setAnimationListener(q67Var);
                z2 = true;
            }
            childAt.clearAnimation();
            childAt.startAnimation(animationSet);
            h87 h87Var3 = h87Var;
            hashMap.remove(h87Var3);
            hashMap2.remove(h87Var3);
            i++;
        }
        for (Map.Entry entry : hashMap2.entrySet()) {
            h87 h87Var4 = (h87) entry.getKey();
            BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
            Rect rect2 = (Rect) hashMap.get(h87Var4);
            if (a77Var.c0.contains(h87Var4)) {
                n98Var = new n98(bitmapDrawable, rect2);
                n98Var.h = 0.0f;
                n98Var.e = a77Var.D0;
                n98Var.d = a77Var.E0;
            } else {
                int i3 = a77Var.i0 * size;
                n98 n98Var2 = new n98(bitmapDrawable, rect2);
                n98Var2.g = i3;
                n98Var2.e = a77Var.B0;
                n98Var2.d = a77Var.E0;
                n98Var2.l = new bb4(a77Var, h87Var4, false, (byte) 13);
                a77Var.d0.add(h87Var4);
                n98Var = n98Var2;
            }
            a77Var.Y.a.add(n98Var);
        }
    }
}
