// default package

import android.animation.ObjectAnimator;
import android.graphics.drawable.AnimationDrawable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ko extends zzg {
    public final ObjectAnimator a;
    public final boolean b;

    public ko(AnimationDrawable animationDrawable, boolean z, boolean z2) {
        int i;
        int numberOfFrames = animationDrawable.getNumberOfFrames() - 1;
        if (z) {
            i = numberOfFrames;
            numberOfFrames = 0;
        } else {
            i = 0;
        }
        lo loVar = new lo();
        int numberOfFrames2 = animationDrawable.getNumberOfFrames();
        loVar.b = numberOfFrames2;
        int[] iArr = loVar.a;
        if (iArr == null || iArr.length < numberOfFrames2) {
            iArr = new int[numberOfFrames2];
            loVar.a = iArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < numberOfFrames2; i3++) {
            int duration = animationDrawable.getDuration(z ? (numberOfFrames2 - i3) - 1 : i3);
            iArr[i3] = duration;
            i2 += duration;
        }
        loVar.c = i2;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, numberOfFrames);
        zp2.a(ofInt, true);
        ofInt.setDuration(loVar.c);
        ofInt.setInterpolator(loVar);
        this.b = z2;
        this.a = ofInt;
    }

    @Override // zzg
    public final boolean a() {
        return this.b;
    }

    @Override // zzg
    public final void b() {
        this.a.reverse();
    }

    @Override // zzg
    public final void c() {
        this.a.start();
    }

    @Override // zzg
    public final void d() {
        this.a.cancel();
    }
}
