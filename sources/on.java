// default package

import android.animation.ObjectAnimator;
import android.graphics.drawable.AnimationDrawable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class on extends ezd {
    public final ObjectAnimator a;
    public final boolean b;

    public on(AnimationDrawable animationDrawable, boolean z, boolean z2) {
        int i;
        int numberOfFrames = animationDrawable.getNumberOfFrames() - 1;
        if (z) {
            i = numberOfFrames;
            numberOfFrames = 0;
        } else {
            i = 0;
        }
        pn pnVar = new pn();
        int numberOfFrames2 = animationDrawable.getNumberOfFrames();
        pnVar.b = numberOfFrames2;
        int[] iArr = pnVar.a;
        if (iArr == null || iArr.length < numberOfFrames2) {
            iArr = new int[numberOfFrames2];
            pnVar.a = iArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < numberOfFrames2; i3++) {
            int duration = animationDrawable.getDuration(z ? (numberOfFrames2 - i3) - 1 : i3);
            iArr[i3] = duration;
            i2 += duration;
        }
        pnVar.c = i2;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, numberOfFrames);
        nr2.a(ofInt, true);
        ofInt.setDuration(pnVar.c);
        ofInt.setInterpolator(pnVar);
        this.b = z2;
        this.a = ofInt;
    }

    @Override // ezd
    public final boolean a() {
        return this.b;
    }

    @Override // ezd
    public final void b() {
        this.a.reverse();
    }

    @Override // ezd
    public final void c() {
        this.a.start();
    }

    @Override // ezd
    public final void d() {
        this.a.cancel();
    }
}
