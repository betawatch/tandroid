// default package

import android.animation.ValueAnimator;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ro9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uo9 b;

    public /* synthetic */ ro9(uo9 uo9Var, byte b) {
        this.a = b;
        this.b = uo9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        int i2;
        kl0 kl0Var;
        kl0 kl0Var2;
        TL_iv.pageBlockSlideshow pageblockslideshow;
        byte b = this.a;
        final byte b2 = 1;
        final uo9 uo9Var = this.b;
        final byte b3 = 0;
        switch (b) {
            case 0:
                ArrayList arrayList = uo9Var.F;
                int indexOf = arrayList.indexOf(view);
                if (uo9Var.O != null && uo9Var.a != null) {
                    List o = uo9Var.o();
                    if (indexOf >= 0 && indexOf < o.size() && indexOf < arrayList.size()) {
                        final o47 o47Var = (o47) o.get(indexOf);
                        dy5 J = uo9Var.O.a.p3.J((View) arrayList.get(indexOf));
                        if (o47Var.n) {
                            i = R.drawable.msg_spoiler_off;
                            i2 = 2131751387;
                        } else {
                            i = R.drawable.msg_spoiler;
                            i2 = 2131751111;
                        }
                        J.b(i, qf6.M0(i2, null), new Runnable() { // from class: so9
                            @Override // java.lang.Runnable
                            public final void run() {
                                kl0 kl0Var3;
                                kl0 kl0Var4;
                                byte b4 = b3;
                                o47 o47Var2 = o47Var;
                                uo9 uo9Var2 = uo9Var;
                                switch (b4) {
                                    case 0:
                                        qn9 qn9Var = uo9Var2.O;
                                        if (qn9Var != null && (kl0Var3 = uo9Var2.a) != null) {
                                            xn9 xn9Var = qn9Var.a;
                                            lm9 lm9Var = xn9Var.R3;
                                            if (lm9Var != null) {
                                                lm9Var.d();
                                            }
                                            o47Var2.n = !o47Var2.n;
                                            TL_iv.PageBlock Q3 = xn9.Q3(kl0Var3, o47Var2);
                                            if (Q3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) Q3).spoiler = o47Var2.n;
                                            } else if (Q3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) Q3).spoiler = o47Var2.n;
                                            }
                                            xn9Var.v4(kl0Var3);
                                            lm9 lm9Var2 = xn9Var.R3;
                                            if (lm9Var2 != null) {
                                                lm9Var2.h();
                                            }
                                            xn9Var.p3.onContentChanged();
                                            break;
                                        }
                                        break;
                                    default:
                                        qn9 qn9Var2 = uo9Var2.O;
                                        if (qn9Var2 != null && (kl0Var4 = uo9Var2.a) != null) {
                                            qn9Var2.a.u2(kl0Var4, o47Var2);
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, false);
                        J.b(R.drawable.msg_delete, qf6.M0(2131751555, null), new Runnable() { // from class: so9
                            @Override // java.lang.Runnable
                            public final void run() {
                                kl0 kl0Var3;
                                kl0 kl0Var4;
                                byte b4 = b2;
                                o47 o47Var2 = o47Var;
                                uo9 uo9Var2 = uo9Var;
                                switch (b4) {
                                    case 0:
                                        qn9 qn9Var = uo9Var2.O;
                                        if (qn9Var != null && (kl0Var3 = uo9Var2.a) != null) {
                                            xn9 xn9Var = qn9Var.a;
                                            lm9 lm9Var = xn9Var.R3;
                                            if (lm9Var != null) {
                                                lm9Var.d();
                                            }
                                            o47Var2.n = !o47Var2.n;
                                            TL_iv.PageBlock Q3 = xn9.Q3(kl0Var3, o47Var2);
                                            if (Q3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) Q3).spoiler = o47Var2.n;
                                            } else if (Q3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) Q3).spoiler = o47Var2.n;
                                            }
                                            xn9Var.v4(kl0Var3);
                                            lm9 lm9Var2 = xn9Var.R3;
                                            if (lm9Var2 != null) {
                                                lm9Var2.h();
                                            }
                                            xn9Var.p3.onContentChanged();
                                            break;
                                        }
                                        break;
                                    default:
                                        qn9 qn9Var2 = uo9Var2.O;
                                        if (qn9Var2 != null && (kl0Var4 = uo9Var2.a) != null) {
                                            qn9Var2.a.u2(kl0Var4, o47Var2);
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, true);
                        J.d0(0.0f, -pl.M(38.0f));
                        if (uo9Var.I) {
                            J.u = false;
                            J.v = true;
                            J.s = (short) 0;
                        }
                        J.c0();
                        break;
                    }
                }
                break;
            case 1:
                qn9 qn9Var = uo9Var.O;
                if (qn9Var != null && (kl0Var = uo9Var.a) != null) {
                    xn9 xn9Var = qn9Var.a;
                    xn9Var.j4 = kl0Var;
                    xn9Var.p3.c(0);
                    break;
                }
                break;
            default:
                qn9 qn9Var2 = uo9Var.O;
                if (qn9Var2 != null && (kl0Var2 = uo9Var.a) != null) {
                    xn9 xn9Var2 = qn9Var2.a;
                    if (xn9.E3(kl0Var2.b)) {
                        lm9 lm9Var = xn9Var2.R3;
                        if (lm9Var != null) {
                            lm9Var.d();
                        }
                        ArrayList<TL_iv.PageBlock> j3 = xn9.j3(kl0Var2.b);
                        TL_iv.PageBlock pageBlock = kl0Var2.b;
                        TL_iv.PageCaption pageCaption = pageBlock.caption;
                        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                            TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                            if (j3 == null) {
                                j3 = new ArrayList<>();
                            }
                            pageblockcollage.items = j3;
                            pageblockcollage.caption = pageCaption;
                            pageblockslideshow = pageblockcollage;
                        } else {
                            TL_iv.pageBlockSlideshow pageblockslideshow2 = new TL_iv.pageBlockSlideshow();
                            if (j3 == null) {
                                j3 = new ArrayList<>();
                            }
                            pageblockslideshow2.items = j3;
                            pageblockslideshow2.caption = pageCaption;
                            pageblockslideshow = pageblockslideshow2;
                        }
                        kl0Var2.b = pageblockslideshow;
                        lm9 lm9Var2 = xn9Var2.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.h();
                        }
                        View J1 = xn9Var2.J1(kl0Var2);
                        if (J1 instanceof uo9) {
                            uo9 uo9Var2 = (uo9) J1;
                            ValueAnimator valueAnimator = uo9Var2.j0;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                uo9Var2.j0 = null;
                            }
                            if (uo9Var2.getParent() != null) {
                                uo9Var2.getParent().requestDisallowInterceptTouchEvent(false);
                            }
                            VelocityTracker velocityTracker = uo9Var2.i0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                uo9Var2.i0 = null;
                            }
                            uo9Var2.a0 = 0;
                            uo9Var2.b0 = 0.0f;
                            uo9Var2.q(true);
                            uo9Var2.requestLayout();
                            uo9Var2.invalidate();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
