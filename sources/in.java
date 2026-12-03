// default package

import android.animation.ObjectAnimator;
import android.graphics.drawable.AnimationDrawable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class in extends kxd {
    public final ObjectAnimator a;
    public final boolean b;

    public in(AnimationDrawable animationDrawable, boolean z, boolean z2) {
        int i;
        int numberOfFrames = animationDrawable.getNumberOfFrames() - 1;
        if (z) {
            i = numberOfFrames;
            numberOfFrames = 0;
        } else {
            i = 0;
        }
        jn jnVar = new jn();
        int numberOfFrames2 = animationDrawable.getNumberOfFrames();
        jnVar.b = numberOfFrames2;
        int[] iArr = jnVar.a;
        if (iArr == null || iArr.length < numberOfFrames2) {
            iArr = new int[numberOfFrames2];
            jnVar.a = iArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < numberOfFrames2; i3++) {
            int duration = animationDrawable.getDuration(z ? (numberOfFrames2 - i3) - 1 : i3);
            iArr[i3] = duration;
            i2 += duration;
        }
        jnVar.c = i2;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, numberOfFrames);
        ir2.a(ofInt, true);
        ofInt.setDuration(jnVar.c);
        ofInt.setInterpolator(jnVar);
        this.b = z2;
        this.a = ofInt;
    }

    @Override // kxd
    public final boolean a() {
        return this.b;
    }

    @Override // kxd
    public final void b() {
        this.a.reverse();
    }

    @Override // kxd
    public final void c() {
        this.a.start();
    }

    @Override // kxd
    public final void d() {
        this.a.cancel();
    }
}
