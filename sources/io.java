// default package

import android.animation.ObjectAnimator;
import android.graphics.drawable.AnimationDrawable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class io extends rog {
    public final ObjectAnimator a;
    public final boolean b;

    public io(AnimationDrawable animationDrawable, boolean z, boolean z2) {
        int i;
        int numberOfFrames = animationDrawable.getNumberOfFrames() - 1;
        if (z) {
            i = numberOfFrames;
            numberOfFrames = 0;
        } else {
            i = 0;
        }
        jo joVar = new jo();
        int numberOfFrames2 = animationDrawable.getNumberOfFrames();
        joVar.b = numberOfFrames2;
        int[] iArr = joVar.a;
        if (iArr == null || iArr.length < numberOfFrames2) {
            iArr = new int[numberOfFrames2];
            joVar.a = iArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < numberOfFrames2; i3++) {
            int duration = animationDrawable.getDuration(z ? (numberOfFrames2 - i3) - 1 : i3);
            iArr[i3] = duration;
            i2 += duration;
        }
        joVar.c = i2;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, numberOfFrames);
        or2.a(ofInt, true);
        ofInt.setDuration(joVar.c);
        ofInt.setInterpolator(joVar);
        this.b = z2;
        this.a = ofInt;
    }

    @Override // rog
    public final boolean a() {
        return this.b;
    }

    @Override // rog
    public final void b() {
        this.a.reverse();
    }

    @Override // rog
    public final void c() {
        this.a.start();
    }

    @Override // rog
    public final void d() {
        this.a.cancel();
    }
}
