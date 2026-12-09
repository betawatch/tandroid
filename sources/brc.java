// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class brc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mrc b;

    public /* synthetic */ brc(mrc mrcVar, byte b) {
        this.a = b;
        this.b = mrcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mrc mrcVar = this.b;
        switch (b) {
            case 0:
                View[] viewArr = mrcVar.e;
                View[] viewArr2 = mrcVar.e;
                if (viewArr[1] != null) {
                    mrcVar.G();
                    mrcVar.h.put(mrcVar.f[1], viewArr2[1]);
                    mrcVar.removeView(viewArr2[1]);
                    mrcVar.F(viewArr2[0], 0.0f);
                    viewArr2[1] = null;
                }
                mrcVar.T = null;
                mrcVar.w(true);
                crc crcVar = mrcVar.N;
                if (crcVar != null) {
                    crcVar.w.invalidate();
                    mrcVar.N.w.m1();
                    mrcVar.N.invalidate();
                }
                mrcVar.t();
                mrcVar.K.e();
                break;
            case 1:
                mrcVar.x = null;
                View[] viewArr3 = mrcVar.e;
                if (viewArr3[1] != null) {
                    if (!mrcVar.G) {
                        mrcVar.G();
                    }
                    mrcVar.h.put(mrcVar.f[1], viewArr3[1]);
                    mrcVar.removeView(viewArr3[1]);
                    viewArr3[1].setVisibility(8);
                    viewArr3[1] = null;
                }
                mrcVar.y = false;
                mrcVar.J = false;
                crc crcVar2 = mrcVar.N;
                if (crcVar2 != null) {
                    crcVar2.setEnabled(true);
                }
                mrcVar.w(false);
                mrcVar.t();
                mrcVar.K.e();
                break;
            case 2:
                mrcVar.x = null;
                View[] viewArr4 = mrcVar.e;
                View view = viewArr4[1];
                if (view != null) {
                    mrcVar.removeView(view);
                    viewArr4[1] = null;
                }
                mrcVar.y = false;
                crc crcVar3 = mrcVar.N;
                if (crcVar3 != null) {
                    crcVar3.setEnabled(true);
                    crc crcVar4 = mrcVar.N;
                    crcVar4.K = false;
                    crcVar4.a = 1.0f;
                    crcVar4.w.m1();
                    mrcVar.N.invalidate();
                    break;
                }
                break;
            default:
                mrcVar.x = null;
                View[] viewArr5 = mrcVar.e;
                if (viewArr5[1] != null) {
                    if (!mrcVar.G) {
                        mrcVar.G();
                    }
                    mrcVar.h.put(mrcVar.f[1], viewArr5[1]);
                    mrcVar.removeView(viewArr5[1]);
                    viewArr5[1].setVisibility(8);
                    viewArr5[1] = null;
                }
                mrcVar.y = false;
                mrcVar.J = false;
                crc crcVar5 = mrcVar.N;
                if (crcVar5 != null) {
                    crcVar5.setEnabled(true);
                }
                mrcVar.w(false);
                mrcVar.t();
                mrcVar.K.e();
                break;
        }
    }
}
