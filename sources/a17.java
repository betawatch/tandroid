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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
        h38 h38Var;
        o27 o27Var;
        g17 g17Var = this.c;
        g17Var.Y.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = g17Var.b0;
        if (hashSet == null || g17Var.c0 == null) {
            return;
        }
        int size = hashSet.size() - g17Var.c0.size();
        boolean z = true;
        x07 x07Var = new x07(g17Var, 1 == true ? 1 : 0);
        int firstVisiblePosition = g17Var.Y.getFirstVisiblePosition();
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = g17Var.Y.getChildCount();
            hashMap = this.a;
            hashMap2 = this.b;
            if (i >= childCount) {
                break;
            }
            View childAt = g17Var.Y.getChildAt(i);
            o27 o27Var2 = (o27) g17Var.Z.getItem(firstVisiblePosition + i);
            Rect rect = (Rect) hashMap.get(o27Var2);
            int top = childAt.getTop();
            int i2 = rect != null ? rect.top : (g17Var.i0 * size) + top;
            AnimationSet animationSet = new AnimationSet(z);
            HashSet hashSet2 = g17Var.b0;
            if (hashSet2 == null || !hashSet2.contains(o27Var2)) {
                o27Var = o27Var2;
            } else {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                o27Var = o27Var2;
                alphaAnimation.setDuration(g17Var.C0);
                animationSet.addAnimation(alphaAnimation);
                i2 = top;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i2 - top, 0.0f);
            translateAnimation.setDuration(g17Var.B0);
            animationSet.addAnimation(translateAnimation);
            z = true;
            animationSet.setFillAfter(true);
            animationSet.setFillEnabled(true);
            animationSet.setInterpolator(g17Var.E0);
            if (!z2) {
                animationSet.setAnimationListener(x07Var);
                z2 = true;
            }
            childAt.clearAnimation();
            childAt.startAnimation(animationSet);
            o27 o27Var3 = o27Var;
            hashMap.remove(o27Var3);
            hashMap2.remove(o27Var3);
            i++;
        }
        for (Map.Entry entry : hashMap2.entrySet()) {
            o27 o27Var4 = (o27) entry.getKey();
            BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
            Rect rect2 = (Rect) hashMap.get(o27Var4);
            if (g17Var.c0.contains(o27Var4)) {
                h38Var = new h38(bitmapDrawable, rect2);
                h38Var.h = 0.0f;
                h38Var.e = g17Var.D0;
                h38Var.d = g17Var.E0;
            } else {
                int i3 = g17Var.i0 * size;
                h38 h38Var2 = new h38(bitmapDrawable, rect2);
                h38Var2.g = i3;
                h38Var2.e = g17Var.B0;
                h38Var2.d = g17Var.E0;
                h38Var2.l = new jf4(g17Var, o27Var4, false, (byte) 14);
                g17Var.d0.add(o27Var4);
                h38Var = h38Var2;
            }
            g17Var.Y.a.add(h38Var);
        }
    }
}
