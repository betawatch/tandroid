// default package

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ibb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ibb(n24 n24Var, int i) {
        this.a = (byte) 10;
        this.b = n24Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((jbb) obj).invalidate();
                break;
            case 1:
                ((nbb) obj).invalidateSelf();
                break;
            case 2:
                lcb lcbVar = (lcb) obj;
                ibb ibbVar = lcbVar.t0;
                xf0[] xf0VarArr = lcbVar.d;
                if (!xf0VarArr[2 - lcbVar.C0].getImageReceiver().B()) {
                    cm.r(ibbVar);
                    cm.g3(ibbVar, 150L);
                    break;
                } else {
                    rbb rbbVar = lcbVar.f0;
                    if (rbbVar != null && rbbVar.b == 1 && lcbVar.isAttachedToWindow()) {
                        cm.r(ibbVar);
                        ValueAnimator valueAnimator = lcbVar.s0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            lcbVar.s0 = null;
                        }
                        int i = 1 - lcbVar.C0;
                        lcbVar.C0 = i;
                        bi9 x = xf0VarArr[2 - i].getImageReceiver().x();
                        bi9 x2 = xf0VarArr[lcbVar.C0 + 1].getImageReceiver().x();
                        if (x2 != null && x != null) {
                            x2.P(false, x.p());
                        }
                        lcbVar.h0.e();
                        int i2 = lcbVar.C0 + 1;
                        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = lcbVar.g0;
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) lcbVar.j0.e();
                        stargiftattributebackdropArr[i2] = stargiftattributebackdrop;
                        lcbVar.e(i2, stargiftattributebackdrop);
                        lcbVar.g(1, (TL_stars.starGiftAttributePattern) lcbVar.i0.e(), true);
                        lcbVar.a();
                        float f = lcbVar.C0;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f, f);
                        lcbVar.s0 = ofFloat;
                        ofFloat.addUpdateListener(new icb(lcbVar, (byte) 2));
                        lcbVar.s0.addListener(new kcb(lcbVar));
                        lcbVar.s0.setDuration(320L);
                        lcbVar.s0.setInterpolator(i83.h);
                        lcbVar.s0.start();
                        break;
                    }
                }
                break;
            case 3:
                fhb fhbVar = (fhb) obj;
                if (fhbVar.Y != null && fhbVar.e0 != -1) {
                    fhbVar.w1("POSTED_ALIGN");
                    fhbVar.Y.a();
                    break;
                }
                break;
            case 4:
                ((m15) obj).setPaused(true);
                break;
            case 5:
                ((dla[]) obj)[0].dismiss();
                break;
            case 6:
                l21.u(((ugb) obj).getContext(), on6.M0(2131744490, null));
                break;
            case 7:
                l21.u(((vgb) obj).getContext(), on6.M0(2131744490, null));
                break;
            case 8:
                njb njbVar = (njb) obj;
                njbVar.q0.a(njbVar.n0.i0, njbVar.o0.isAttachedToWindow());
                break;
            case 9:
                xjb xjbVar = (xjb) obj;
                if (xjbVar.isShowing()) {
                    xjbVar.y0(true);
                    break;
                }
                break;
            case 10:
                ((n24) obj).q0(0);
                break;
            case 11:
                hkb hkbVar = (hkb) obj;
                if (!hkbVar.x) {
                    hkbVar.H = 0.0f;
                    break;
                }
                break;
            case 12:
                l47.d0(ztc.w0).d(2, null, ((blb) obj).f.document, (int) (System.currentTimeMillis() / 1000), false);
                break;
            case 13:
                ((vmb) obj).b();
                break;
            case 14:
                qw3 qw3Var = (qw3) obj;
                qw3Var.c(qw3Var.b);
                qw3Var.c = false;
                break;
            case 15:
                ((frb) obj).run();
                break;
            case 16:
                nu9 nu9Var = (nu9) obj;
                nu9Var.c();
                nu9Var.a(true);
                break;
            case 17:
                ((bnb) obj).a(null);
                break;
            case 18:
                ((iob) obj).J();
                break;
            case 19:
                pob pobVar = (pob) obj;
                ArrayList arrayList = pobVar.c;
                if (arrayList != null) {
                    pobVar.a.d1 = arrayList;
                }
                xl8 xl8Var = pobVar.a;
                long j = pobVar.b;
                if (xl8Var.f1 != j || xl8Var.d1 != null) {
                    xl8Var.f1 = j;
                    xl8Var.b1();
                    xl8Var.Z0();
                    xl8Var.W0(true);
                    TL_stories.PeerStories peerStories = xl8Var.n0.T0;
                    vnb vnbVar = xl8Var.w1;
                    if (peerStories == null) {
                        TL_stories.PeerStories x3 = vnbVar.x(j);
                        if (x3 == null) {
                            x3 = vnbVar.y(j);
                            z = true;
                        }
                        vnbVar.U(x3, z);
                        break;
                    } else {
                        vnbVar.U(peerStories, true);
                        break;
                    }
                }
                break;
            case 20:
                ((ji6) obj).e(true);
                break;
            case 21:
                ((spb) obj).requestLayout();
                break;
            case 22:
                rqb rqbVar = (rqb) obj;
                pr5 pr5Var = rqbVar.c;
                if (pr5Var != null) {
                    pr5Var.f(true);
                    rqbVar.c = null;
                }
                rqbVar.b(false);
                break;
            case 23:
                pqb pqbVar = (pqb) obj;
                if (pqbVar.w) {
                    pqbVar.I = true;
                    pqbVar.J = System.currentTimeMillis();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    pqbVar.e = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 771751935, 771751935, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    pqbVar.f = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 553648127, 553648127, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    pqbVar.invalidate();
                    break;
                }
                break;
            case 24:
                f71 f71Var = (f71) obj;
                if (f71Var != null) {
                    f71Var.setLoading(false);
                    break;
                }
                break;
            case 25:
                ((rrb) ((uja) obj).n).fullScroll(v18.N1);
                break;
            case 26:
                ptb ptbVar = (ptb) obj;
                ptbVar.b0.onTouchEvent(cm.S());
                ptbVar.a0.u(cm.S());
                break;
            case 27:
                qtb qtbVar = (qtb) ((l25) obj).r0;
                qtbVar.u(true);
                qtbVar.E0.setCameraThumb(qtbVar.z());
                break;
            case 28:
                wsb wsbVar = (wsb) obj;
                qtb qtbVar2 = wsbVar.f0;
                if (!qtbVar2.U1 && !qtbVar2.T1 && qtbVar2.F0 != null && qtbVar2.j0 == 0 && qtbVar2.q1 != null) {
                    String M0 = on6.M0(wsbVar.isFrontface() ? 2131744234 : 2131744233, null);
                    pr5 pr5Var2 = qtbVar2.q1;
                    pr5Var2.h = pr5.a(M0, pr5Var2.getTextPaint());
                    qtbVar2.q1.v(M0);
                    qtbVar2.q1.x();
                    ep7.e1().edit().putInt("storysvddualhint", ep7.e1().getInt("storysvddualhint", 0) + 1).apply();
                    break;
                }
                break;
            default:
                ((xf0) obj).setVisibility(8);
                break;
        }
    }

    public /* synthetic */ ibb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
