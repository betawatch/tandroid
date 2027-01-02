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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cw6 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ HashMap a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ iw6 c;

    public cw6(iw6 iw6Var, HashMap hashMap, HashMap hashMap2) {
        this.c = iw6Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        yx7 yx7Var;
        qx6 qx6Var;
        iw6 iw6Var = this.c;
        iw6Var.Y.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = iw6Var.b0;
        if (hashSet == null || iw6Var.c0 == null) {
            return;
        }
        int size = hashSet.size() - iw6Var.c0.size();
        boolean z = true;
        zv6 zv6Var = new zv6(iw6Var, true ? 1 : 0);
        int firstVisiblePosition = iw6Var.Y.getFirstVisiblePosition();
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = iw6Var.Y.getChildCount();
            hashMap = this.a;
            hashMap2 = this.b;
            if (i >= childCount) {
                break;
            }
            View childAt = iw6Var.Y.getChildAt(i);
            qx6 qx6Var2 = (qx6) iw6Var.Z.getItem(firstVisiblePosition + i);
            Rect rect = (Rect) hashMap.get(qx6Var2);
            int top = childAt.getTop();
            int i2 = rect != null ? rect.top : (iw6Var.i0 * size) + top;
            AnimationSet animationSet = new AnimationSet(z);
            HashSet hashSet2 = iw6Var.b0;
            if (hashSet2 == null || !hashSet2.contains(qx6Var2)) {
                qx6Var = qx6Var2;
            } else {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                qx6Var = qx6Var2;
                alphaAnimation.setDuration(iw6Var.C0);
                animationSet.addAnimation(alphaAnimation);
                i2 = top;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i2 - top, 0.0f);
            translateAnimation.setDuration(iw6Var.B0);
            animationSet.addAnimation(translateAnimation);
            z = true;
            animationSet.setFillAfter(true);
            animationSet.setFillEnabled(true);
            animationSet.setInterpolator(iw6Var.E0);
            if (!z2) {
                animationSet.setAnimationListener(zv6Var);
                z2 = true;
            }
            childAt.clearAnimation();
            childAt.startAnimation(animationSet);
            qx6 qx6Var3 = qx6Var;
            hashMap.remove(qx6Var3);
            hashMap2.remove(qx6Var3);
            i++;
            z2 = z2;
        }
        for (Map.Entry entry : hashMap2.entrySet()) {
            qx6 qx6Var4 = (qx6) entry.getKey();
            BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
            Rect rect2 = (Rect) hashMap.get(qx6Var4);
            if (iw6Var.c0.contains(qx6Var4)) {
                yx7Var = new yx7(bitmapDrawable, rect2);
                yx7Var.h = 0.0f;
                yx7Var.e = iw6Var.D0;
                yx7Var.d = iw6Var.E0;
            } else {
                int i3 = iw6Var.i0 * size;
                yx7 yx7Var2 = new yx7(bitmapDrawable, rect2);
                yx7Var2.g = i3;
                yx7Var2.e = iw6Var.B0;
                yx7Var2.d = iw6Var.E0;
                yx7Var2.l = new cu3(iw6Var, qx6Var4, (byte) 19);
                iw6Var.d0.add(qx6Var4);
                yx7Var = yx7Var2;
            }
            iw6Var.Y.a.add(yx7Var);
        }
    }
}
