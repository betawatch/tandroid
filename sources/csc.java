// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class csc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ msc b;

    public /* synthetic */ csc(msc mscVar, byte b) {
        this.a = b;
        this.b = mscVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        am amVar;
        am amVar2;
        byte b = this.a;
        msc mscVar = this.b;
        switch (b) {
            case 0:
                mscVar.i1 = null;
                mscVar.f1 = 1.0f;
                mscVar.Y0 = 0.0f;
                mscVar.Z0 = 0.0f;
                mscVar.s.invalidate();
                break;
            case 1:
                dtc.d().a.setAlpha(1.0f);
                ul.f3(new unc(this, (byte) 6), 200L);
                break;
            case 2:
                mscVar.L0.e();
                mscVar.Z.setCornerRadius(-1.0f);
                mscVar.E0 = false;
                mscVar.Z.c0 = false;
                mscVar.q0 = mscVar.p0;
                mscVar.y();
                break;
            case 3:
                for (gf0 gf0Var : mscVar.W) {
                    jm jmVar = gf0Var.e;
                    if (jmVar != null && (amVar = jmVar.k) != null) {
                        amVar.u0 = true;
                        amVar.w0(false);
                    }
                }
                break;
            case 4:
                mscVar.s();
                for (gf0 gf0Var2 : mscVar.W) {
                    jm jmVar2 = gf0Var2.e;
                    if (jmVar2 != null && (amVar2 = jmVar2.k) != null) {
                        amVar2.u0 = false;
                        amVar2.x0();
                    }
                }
                mscVar.S.setVisibility(8);
                break;
            case 5:
                mscVar.F.setText(fg6.M0(2131743084, null));
                mscVar.F.animate().alpha(1.0f).setDuration(70L).setListener(null).start();
                break;
            case 6:
                if (mscVar.a0.getTag() == null) {
                    mscVar.a0.setVisibility(8);
                    break;
                }
                break;
            case 7:
                mscVar.Z.setTranslationX(0.0f);
                mscVar.Z.setTranslationY(0.0f);
                mscVar.Z.setScaleY(1.0f);
                mscVar.Z.setScaleX(1.0f);
                mscVar.Z.setVisibility(8);
                break;
            case 8:
                mscVar.E.setVisibility(8);
                break;
            default:
                mscVar.f0.setVisibility(8);
                break;
        }
    }
}
