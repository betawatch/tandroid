// default package

import android.animation.ObjectAnimator;
import android.graphics.drawable.AnimationDrawable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class un extends qzd {
    public final ObjectAnimator a;
    public final boolean b;

    public un(AnimationDrawable animationDrawable, boolean z, boolean z2) {
        int i;
        int numberOfFrames = animationDrawable.getNumberOfFrames() - 1;
        if (z) {
            i = numberOfFrames;
            numberOfFrames = 0;
        } else {
            i = 0;
        }
        vn vnVar = new vn();
        int numberOfFrames2 = animationDrawable.getNumberOfFrames();
        vnVar.b = numberOfFrames2;
        int[] iArr = vnVar.a;
        if (iArr == null || iArr.length < numberOfFrames2) {
            iArr = new int[numberOfFrames2];
            vnVar.a = iArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < numberOfFrames2; i3++) {
            int duration = animationDrawable.getDuration(z ? (numberOfFrames2 - i3) - 1 : i3);
            iArr[i3] = duration;
            i2 += duration;
        }
        vnVar.c = i2;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, numberOfFrames);
        rr2.a(ofInt, true);
        ofInt.setDuration(vnVar.c);
        ofInt.setInterpolator(vnVar);
        this.b = z2;
        this.a = ofInt;
    }

    @Override // qzd
    public final boolean a() {
        return this.b;
    }

    @Override // qzd
    public final void b() {
        this.a.reverse();
    }

    @Override // qzd
    public final void c() {
        this.a.start();
    }

    @Override // qzd
    public final void d() {
        this.a.cancel();
    }
}
