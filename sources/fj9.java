// default package

import android.animation.ValueAnimator;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class fj9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij9 b;

    public /* synthetic */ fj9(ij9 ij9Var, byte b) {
        this.a = b;
        this.b = ij9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        int i2;
        em0 em0Var;
        em0 em0Var2;
        gkc gkcVar;
        byte b = this.a;
        final byte b2 = 1;
        final ij9 ij9Var = this.b;
        final byte b3 = 0;
        switch (b) {
            case 0:
                ArrayList arrayList = ij9Var.I;
                int indexOf = arrayList.indexOf(view);
                if (ij9Var.R != null && ij9Var.a != null) {
                    List n = ij9Var.n();
                    if (indexOf >= 0 && indexOf < n.size() && indexOf < arrayList.size()) {
                        final x17 x17Var = (x17) n.get(indexOf);
                        uv5 G = ij9Var.R.a.s3.G((View) arrayList.get(indexOf));
                        if (x17Var.n) {
                            i = R.drawable.msg_spoiler_off;
                            i2 = 2131751353;
                        } else {
                            i = R.drawable.msg_spoiler;
                            i2 = 2131751077;
                        }
                        G.b(i, md6.M0(i2, null), new Runnable() { // from class: gj9
                            @Override // java.lang.Runnable
                            public final void run() {
                                em0 em0Var3;
                                em0 em0Var4;
                                byte b4 = b3;
                                x17 x17Var2 = x17Var;
                                ij9 ij9Var2 = ij9Var;
                                switch (b4) {
                                    case 0:
                                        ii9 ii9Var = ij9Var2.R;
                                        if (ii9Var != null && (em0Var3 = ij9Var2.a) != null) {
                                            ni9 ni9Var = ii9Var.a;
                                            gh9 gh9Var = ni9Var.U3;
                                            if (gh9Var != null) {
                                                gh9Var.d();
                                            }
                                            x17Var2.n = !x17Var2.n;
                                            oic S3 = ni9.S3(em0Var3, x17Var2);
                                            if (S3 instanceof bkc) {
                                                ((bkc) S3).spoiler = x17Var2.n;
                                            } else if (S3 instanceof okc) {
                                                ((okc) S3).spoiler = x17Var2.n;
                                            }
                                            ni9Var.x4(em0Var3);
                                            gh9 gh9Var2 = ni9Var.U3;
                                            if (gh9Var2 != null) {
                                                gh9Var2.h();
                                            }
                                            ni9Var.s3.onContentChanged();
                                            break;
                                        }
                                        break;
                                    default:
                                        ii9 ii9Var2 = ij9Var2.R;
                                        if (ii9Var2 != null && (em0Var4 = ij9Var2.a) != null) {
                                            ii9Var2.a.w2(em0Var4, x17Var2);
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, false);
                        G.b(R.drawable.msg_delete, md6.M0(2131751521, null), new Runnable() { // from class: gj9
                            @Override // java.lang.Runnable
                            public final void run() {
                                em0 em0Var3;
                                em0 em0Var4;
                                byte b4 = b2;
                                x17 x17Var2 = x17Var;
                                ij9 ij9Var2 = ij9Var;
                                switch (b4) {
                                    case 0:
                                        ii9 ii9Var = ij9Var2.R;
                                        if (ii9Var != null && (em0Var3 = ij9Var2.a) != null) {
                                            ni9 ni9Var = ii9Var.a;
                                            gh9 gh9Var = ni9Var.U3;
                                            if (gh9Var != null) {
                                                gh9Var.d();
                                            }
                                            x17Var2.n = !x17Var2.n;
                                            oic S3 = ni9.S3(em0Var3, x17Var2);
                                            if (S3 instanceof bkc) {
                                                ((bkc) S3).spoiler = x17Var2.n;
                                            } else if (S3 instanceof okc) {
                                                ((okc) S3).spoiler = x17Var2.n;
                                            }
                                            ni9Var.x4(em0Var3);
                                            gh9 gh9Var2 = ni9Var.U3;
                                            if (gh9Var2 != null) {
                                                gh9Var2.h();
                                            }
                                            ni9Var.s3.onContentChanged();
                                            break;
                                        }
                                        break;
                                    default:
                                        ii9 ii9Var2 = ij9Var2.R;
                                        if (ii9Var2 != null && (em0Var4 = ij9Var2.a) != null) {
                                            ii9Var2.a.w2(em0Var4, x17Var2);
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, true);
                        G.d0(0.0f, -pm.M(38.0f));
                        if (ij9Var.L) {
                            G.u = false;
                            G.v = true;
                            G.s = (short) 0;
                        }
                        G.c0();
                        break;
                    }
                }
                break;
            case 1:
                ii9 ii9Var = ij9Var.R;
                if (ii9Var != null && (em0Var = ij9Var.a) != null) {
                    ni9 ni9Var = ii9Var.a;
                    ni9Var.m4 = em0Var;
                    ni9Var.s3.i(0);
                    break;
                }
                break;
            default:
                ii9 ii9Var2 = ij9Var.R;
                if (ii9Var2 != null && (em0Var2 = ij9Var.a) != null) {
                    ni9 ni9Var2 = ii9Var2.a;
                    if (ni9.G3(em0Var2.b)) {
                        gh9 gh9Var = ni9Var2.U3;
                        if (gh9Var != null) {
                            gh9Var.d();
                        }
                        ArrayList<oic> l3 = ni9.l3(em0Var2.b);
                        oic oicVar = em0Var2.b;
                        rkc rkcVar = oicVar.caption;
                        if (oicVar instanceof gkc) {
                            bjc bjcVar = new bjc();
                            if (l3 == null) {
                                l3 = new ArrayList<>();
                            }
                            bjcVar.items = l3;
                            bjcVar.caption = rkcVar;
                            gkcVar = bjcVar;
                        } else {
                            gkc gkcVar2 = new gkc();
                            if (l3 == null) {
                                l3 = new ArrayList<>();
                            }
                            gkcVar2.items = l3;
                            gkcVar2.caption = rkcVar;
                            gkcVar = gkcVar2;
                        }
                        em0Var2.b = gkcVar;
                        gh9 gh9Var2 = ni9Var2.U3;
                        if (gh9Var2 != null) {
                            gh9Var2.h();
                        }
                        View L1 = ni9Var2.L1(em0Var2);
                        if (L1 instanceof ij9) {
                            ij9 ij9Var2 = (ij9) L1;
                            ValueAnimator valueAnimator = ij9Var2.m0;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                ij9Var2.m0 = null;
                            }
                            if (ij9Var2.getParent() != null) {
                                ij9Var2.getParent().requestDisallowInterceptTouchEvent(false);
                            }
                            VelocityTracker velocityTracker = ij9Var2.l0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                ij9Var2.l0 = null;
                            }
                            ij9Var2.d0 = 0;
                            ij9Var2.e0 = 0.0f;
                            ij9Var2.q(true);
                            ij9Var2.requestLayout();
                            ij9Var2.invalidate();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
