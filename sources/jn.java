// default package

import android.animation.ObjectAnimator;
import android.graphics.drawable.AnimationDrawable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class jn extends kxd {
    public final ObjectAnimator a;
    public final boolean b;

    public jn(AnimationDrawable animationDrawable, boolean z, boolean z2) {
        int i;
        int numberOfFrames = animationDrawable.getNumberOfFrames() - 1;
        if (z) {
            i = numberOfFrames;
            numberOfFrames = 0;
        } else {
            i = 0;
        }
        kn knVar = new kn();
        int numberOfFrames2 = animationDrawable.getNumberOfFrames();
        knVar.b = numberOfFrames2;
        int[] iArr = knVar.a;
        if (iArr == null || iArr.length < numberOfFrames2) {
            iArr = new int[numberOfFrames2];
            knVar.a = iArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < numberOfFrames2; i3++) {
            int duration = animationDrawable.getDuration(z ? (numberOfFrames2 - i3) - 1 : i3);
            iArr[i3] = duration;
            i2 += duration;
        }
        knVar.c = i2;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, numberOfFrames);
        jr2.a(ofInt, true);
        ofInt.setDuration(knVar.c);
        ofInt.setInterpolator(knVar);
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
