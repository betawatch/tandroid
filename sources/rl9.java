// default package

import android.animation.ValueAnimator;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rl9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ul9 b;

    public /* synthetic */ rl9(ul9 ul9Var, byte b) {
        this.a = b;
        this.b = ul9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        int i2;
        mk0 mk0Var;
        mk0 mk0Var2;
        TL_iv.pageBlockSlideshow pageblockslideshow;
        byte b = this.a;
        final byte b2 = 1;
        final ul9 ul9Var = this.b;
        final byte b3 = 0;
        switch (b) {
            case 0:
                ArrayList arrayList = ul9Var.F;
                int indexOf = arrayList.indexOf(view);
                if (ul9Var.O != null && ul9Var.a != null) {
                    List o = ul9Var.o();
                    if (indexOf >= 0 && indexOf < o.size() && indexOf < arrayList.size()) {
                        final t17 t17Var = (t17) o.get(indexOf);
                        gv5 O = ul9Var.O.a.p3.O((View) arrayList.get(indexOf));
                        if (t17Var.n) {
                            i = R.drawable.msg_spoiler_off;
                            i2 = 2131751387;
                        } else {
                            i = R.drawable.msg_spoiler;
                            i2 = 2131751111;
                        }
                        O.b(i, sc6.M0(i2, null), new Runnable() { // from class: sl9
                            @Override // java.lang.Runnable
                            public final void run() {
                                mk0 mk0Var3;
                                mk0 mk0Var4;
                                byte b4 = b3;
                                t17 t17Var2 = t17Var;
                                ul9 ul9Var2 = ul9Var;
                                switch (b4) {
                                    case 0:
                                        qk9 qk9Var = ul9Var2.O;
                                        if (qk9Var != null && (mk0Var3 = ul9Var2.a) != null) {
                                            xk9 xk9Var = qk9Var.a;
                                            kj9 kj9Var = xk9Var.R3;
                                            if (kj9Var != null) {
                                                kj9Var.d();
                                            }
                                            t17Var2.n = !t17Var2.n;
                                            TL_iv.PageBlock M3 = xk9.M3(mk0Var3, t17Var2);
                                            if (M3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) M3).spoiler = t17Var2.n;
                                            } else if (M3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) M3).spoiler = t17Var2.n;
                                            }
                                            xk9Var.r4(mk0Var3);
                                            kj9 kj9Var2 = xk9Var.R3;
                                            if (kj9Var2 != null) {
                                                kj9Var2.h();
                                            }
                                            xk9Var.p3.onContentChanged();
                                            break;
                                        }
                                        break;
                                    default:
                                        qk9 qk9Var2 = ul9Var2.O;
                                        if (qk9Var2 != null && (mk0Var4 = ul9Var2.a) != null) {
                                            qk9Var2.a.q2(mk0Var4, t17Var2);
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, false);
                        O.b(R.drawable.msg_delete, sc6.M0(2131751555, null), new Runnable() { // from class: sl9
                            @Override // java.lang.Runnable
                            public final void run() {
                                mk0 mk0Var3;
                                mk0 mk0Var4;
                                byte b4 = b2;
                                t17 t17Var2 = t17Var;
                                ul9 ul9Var2 = ul9Var;
                                switch (b4) {
                                    case 0:
                                        qk9 qk9Var = ul9Var2.O;
                                        if (qk9Var != null && (mk0Var3 = ul9Var2.a) != null) {
                                            xk9 xk9Var = qk9Var.a;
                                            kj9 kj9Var = xk9Var.R3;
                                            if (kj9Var != null) {
                                                kj9Var.d();
                                            }
                                            t17Var2.n = !t17Var2.n;
                                            TL_iv.PageBlock M3 = xk9.M3(mk0Var3, t17Var2);
                                            if (M3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) M3).spoiler = t17Var2.n;
                                            } else if (M3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) M3).spoiler = t17Var2.n;
                                            }
                                            xk9Var.r4(mk0Var3);
                                            kj9 kj9Var2 = xk9Var.R3;
                                            if (kj9Var2 != null) {
                                                kj9Var2.h();
                                            }
                                            xk9Var.p3.onContentChanged();
                                            break;
                                        }
                                        break;
                                    default:
                                        qk9 qk9Var2 = ul9Var2.O;
                                        if (qk9Var2 != null && (mk0Var4 = ul9Var2.a) != null) {
                                            qk9Var2.a.q2(mk0Var4, t17Var2);
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, true);
                        O.d0(0.0f, -gl.M(38.0f));
                        if (ul9Var.I) {
                            O.u = false;
                            O.v = true;
                            O.s = (short) 0;
                        }
                        O.c0();
                        break;
                    }
                }
                break;
            case 1:
                qk9 qk9Var = ul9Var.O;
                if (qk9Var != null && (mk0Var = ul9Var.a) != null) {
                    xk9 xk9Var = qk9Var.a;
                    xk9Var.j4 = mk0Var;
                    xk9Var.p3.d(0);
                    break;
                }
                break;
            default:
                qk9 qk9Var2 = ul9Var.O;
                if (qk9Var2 != null && (mk0Var2 = ul9Var.a) != null) {
                    xk9 xk9Var2 = qk9Var2.a;
                    if (xk9.A3(mk0Var2.b)) {
                        kj9 kj9Var = xk9Var2.R3;
                        if (kj9Var != null) {
                            kj9Var.d();
                        }
                        ArrayList<TL_iv.PageBlock> f3 = xk9.f3(mk0Var2.b);
                        TL_iv.PageBlock pageBlock = mk0Var2.b;
                        TL_iv.PageCaption pageCaption = pageBlock.caption;
                        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                            TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                            if (f3 == null) {
                                f3 = new ArrayList<>();
                            }
                            pageblockcollage.items = f3;
                            pageblockcollage.caption = pageCaption;
                            pageblockslideshow = pageblockcollage;
                        } else {
                            TL_iv.pageBlockSlideshow pageblockslideshow2 = new TL_iv.pageBlockSlideshow();
                            if (f3 == null) {
                                f3 = new ArrayList<>();
                            }
                            pageblockslideshow2.items = f3;
                            pageblockslideshow2.caption = pageCaption;
                            pageblockslideshow = pageblockslideshow2;
                        }
                        mk0Var2.b = pageblockslideshow;
                        kj9 kj9Var2 = xk9Var2.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.h();
                        }
                        View F1 = xk9Var2.F1(mk0Var2);
                        if (F1 instanceof ul9) {
                            ul9 ul9Var2 = (ul9) F1;
                            ValueAnimator valueAnimator = ul9Var2.j0;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                ul9Var2.j0 = null;
                            }
                            if (ul9Var2.getParent() != null) {
                                ul9Var2.getParent().requestDisallowInterceptTouchEvent(false);
                            }
                            VelocityTracker velocityTracker = ul9Var2.i0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                ul9Var2.i0 = null;
                            }
                            ul9Var2.a0 = 0;
                            ul9Var2.b0 = 0.0f;
                            ul9Var2.q(true);
                            ul9Var2.requestLayout();
                            ul9Var2.invalidate();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
