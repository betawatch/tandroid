// default package

import android.animation.ObjectAnimator;
import android.graphics.drawable.AnimationDrawable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ko extends szg {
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
        dp2.a(ofInt, true);
        ofInt.setDuration(loVar.c);
        ofInt.setInterpolator(loVar);
        this.b = z2;
        this.a = ofInt;
    }

    @Override // szg
    public final boolean a() {
        return this.b;
    }

    @Override // szg
    public final void b() {
        this.a.reverse();
    }

    @Override // szg
    public final void c() {
        this.a.start();
    }

    @Override // szg
    public final void d() {
        this.a.cancel();
    }
}
