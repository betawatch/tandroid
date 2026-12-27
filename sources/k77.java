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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class k77 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ HashMap a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ q77 c;

    public k77(q77 q77Var, HashMap hashMap, HashMap hashMap2) {
        this.c = q77Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        aa8 aa8Var;
        x87 x87Var;
        q77 q77Var = this.c;
        q77Var.Y.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = q77Var.b0;
        if (hashSet == null || q77Var.c0 == null) {
            return;
        }
        int size = hashSet.size() - q77Var.c0.size();
        boolean z = true;
        g77 g77Var = new g77(q77Var, 1 == true ? 1 : 0);
        int firstVisiblePosition = q77Var.Y.getFirstVisiblePosition();
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = q77Var.Y.getChildCount();
            hashMap = this.a;
            hashMap2 = this.b;
            if (i >= childCount) {
                break;
            }
            View childAt = q77Var.Y.getChildAt(i);
            x87 x87Var2 = (x87) q77Var.Z.getItem(firstVisiblePosition + i);
            Rect rect = (Rect) hashMap.get(x87Var2);
            int top = childAt.getTop();
            int i2 = rect != null ? rect.top : (q77Var.i0 * size) + top;
            AnimationSet animationSet = new AnimationSet(z);
            HashSet hashSet2 = q77Var.b0;
            if (hashSet2 == null || !hashSet2.contains(x87Var2)) {
                x87Var = x87Var2;
            } else {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                x87Var = x87Var2;
                alphaAnimation.setDuration(q77Var.C0);
                animationSet.addAnimation(alphaAnimation);
                i2 = top;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i2 - top, 0.0f);
            translateAnimation.setDuration(q77Var.B0);
            animationSet.addAnimation(translateAnimation);
            z = true;
            animationSet.setFillAfter(true);
            animationSet.setFillEnabled(true);
            animationSet.setInterpolator(q77Var.E0);
            if (!z2) {
                animationSet.setAnimationListener(g77Var);
                z2 = true;
            }
            childAt.clearAnimation();
            childAt.startAnimation(animationSet);
            x87 x87Var3 = x87Var;
            hashMap.remove(x87Var3);
            hashMap2.remove(x87Var3);
            i++;
        }
        for (Map.Entry entry : hashMap2.entrySet()) {
            x87 x87Var4 = (x87) entry.getKey();
            BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
            Rect rect2 = (Rect) hashMap.get(x87Var4);
            if (q77Var.c0.contains(x87Var4)) {
                aa8Var = new aa8(bitmapDrawable, rect2);
                aa8Var.h = 0.0f;
                aa8Var.e = q77Var.D0;
                aa8Var.d = q77Var.E0;
            } else {
                int i3 = q77Var.i0 * size;
                aa8 aa8Var2 = new aa8(bitmapDrawable, rect2);
                aa8Var2.g = i3;
                aa8Var2.e = q77Var.B0;
                aa8Var2.d = q77Var.E0;
                aa8Var2.l = new si4(q77Var, x87Var4, false, (byte) 12);
                q77Var.d0.add(x87Var4);
                aa8Var = aa8Var2;
            }
            q77Var.Y.a.add(aa8Var);
        }
    }
}
