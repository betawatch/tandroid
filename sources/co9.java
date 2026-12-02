// default package

import android.animation.ValueAnimator;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class co9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fo9 b;

    public /* synthetic */ co9(fo9 fo9Var, byte b) {
        this.a = b;
        this.b = fo9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        int i2;
        xk0 xk0Var;
        xk0 xk0Var2;
        TL_iv.pageBlockSlideshow pageblockslideshow;
        byte b = this.a;
        final byte b2 = 1;
        final fo9 fo9Var = this.b;
        final byte b3 = 0;
        switch (b) {
            case 0:
                ArrayList arrayList = fo9Var.F;
                int indexOf = arrayList.indexOf(view);
                if (fo9Var.O != null && fo9Var.a != null) {
                    List o = fo9Var.o();
                    if (indexOf >= 0 && indexOf < o.size() && indexOf < arrayList.size()) {
                        final t37 t37Var = (t37) o.get(indexOf);
                        hx5 A = fo9Var.O.a.p3.A((View) arrayList.get(indexOf));
                        if (t37Var.n) {
                            i = R.drawable.msg_spoiler_off;
                            i2 = 2131751387;
                        } else {
                            i = R.drawable.msg_spoiler;
                            i2 = 2131751111;
                        }
                        A.b(i, ue6.M0(i2, null), new Runnable() { // from class: do9
                            @Override // java.lang.Runnable
                            public final void run() {
                                xk0 xk0Var3;
                                xk0 xk0Var4;
                                byte b4 = b3;
                                t37 t37Var2 = t37Var;
                                fo9 fo9Var2 = fo9Var;
                                switch (b4) {
                                    case 0:
                                        bn9 bn9Var = fo9Var2.O;
                                        if (bn9Var != null && (xk0Var3 = fo9Var2.a) != null) {
                                            in9 in9Var = bn9Var.a;
                                            vl9 vl9Var = in9Var.R3;
                                            if (vl9Var != null) {
                                                vl9Var.d();
                                            }
                                            t37Var2.n = !t37Var2.n;
                                            TL_iv.PageBlock P3 = in9.P3(xk0Var3, t37Var2);
                                            if (P3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) P3).spoiler = t37Var2.n;
                                            } else if (P3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) P3).spoiler = t37Var2.n;
                                            }
                                            in9Var.u4(xk0Var3);
                                            vl9 vl9Var2 = in9Var.R3;
                                            if (vl9Var2 != null) {
                                                vl9Var2.h();
                                            }
                                            in9Var.p3.onContentChanged();
                                            break;
                                        }
                                        break;
                                    default:
                                        bn9 bn9Var2 = fo9Var2.O;
                                        if (bn9Var2 != null && (xk0Var4 = fo9Var2.a) != null) {
                                            bn9Var2.a.t2(xk0Var4, t37Var2);
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, false);
                        A.b(R.drawable.msg_delete, ue6.M0(2131751555, null), new Runnable() { // from class: do9
                            @Override // java.lang.Runnable
                            public final void run() {
                                xk0 xk0Var3;
                                xk0 xk0Var4;
                                byte b4 = b2;
                                t37 t37Var2 = t37Var;
                                fo9 fo9Var2 = fo9Var;
                                switch (b4) {
                                    case 0:
                                        bn9 bn9Var = fo9Var2.O;
                                        if (bn9Var != null && (xk0Var3 = fo9Var2.a) != null) {
                                            in9 in9Var = bn9Var.a;
                                            vl9 vl9Var = in9Var.R3;
                                            if (vl9Var != null) {
                                                vl9Var.d();
                                            }
                                            t37Var2.n = !t37Var2.n;
                                            TL_iv.PageBlock P3 = in9.P3(xk0Var3, t37Var2);
                                            if (P3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) P3).spoiler = t37Var2.n;
                                            } else if (P3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) P3).spoiler = t37Var2.n;
                                            }
                                            in9Var.u4(xk0Var3);
                                            vl9 vl9Var2 = in9Var.R3;
                                            if (vl9Var2 != null) {
                                                vl9Var2.h();
                                            }
                                            in9Var.p3.onContentChanged();
                                            break;
                                        }
                                        break;
                                    default:
                                        bn9 bn9Var2 = fo9Var2.O;
                                        if (bn9Var2 != null && (xk0Var4 = fo9Var2.a) != null) {
                                            bn9Var2.a.t2(xk0Var4, t37Var2);
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, true);
                        A.d0(0.0f, -gl.M(38.0f));
                        if (fo9Var.I) {
                            A.u = false;
                            A.v = true;
                            A.s = (short) 0;
                        }
                        A.c0();
                        break;
                    }
                }
                break;
            case 1:
                bn9 bn9Var = fo9Var.O;
                if (bn9Var != null && (xk0Var = fo9Var.a) != null) {
                    in9 in9Var = bn9Var.a;
                    in9Var.j4 = xk0Var;
                    in9Var.p3.c(0);
                    break;
                }
                break;
            default:
                bn9 bn9Var2 = fo9Var.O;
                if (bn9Var2 != null && (xk0Var2 = fo9Var.a) != null) {
                    in9 in9Var2 = bn9Var2.a;
                    if (in9.D3(xk0Var2.b)) {
                        vl9 vl9Var = in9Var2.R3;
                        if (vl9Var != null) {
                            vl9Var.d();
                        }
                        ArrayList<TL_iv.PageBlock> i3 = in9.i3(xk0Var2.b);
                        TL_iv.PageBlock pageBlock = xk0Var2.b;
                        TL_iv.PageCaption pageCaption = pageBlock.caption;
                        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                            TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                            if (i3 == null) {
                                i3 = new ArrayList<>();
                            }
                            pageblockcollage.items = i3;
                            pageblockcollage.caption = pageCaption;
                            pageblockslideshow = pageblockcollage;
                        } else {
                            TL_iv.pageBlockSlideshow pageblockslideshow2 = new TL_iv.pageBlockSlideshow();
                            if (i3 == null) {
                                i3 = new ArrayList<>();
                            }
                            pageblockslideshow2.items = i3;
                            pageblockslideshow2.caption = pageCaption;
                            pageblockslideshow = pageblockslideshow2;
                        }
                        xk0Var2.b = pageblockslideshow;
                        vl9 vl9Var2 = in9Var2.R3;
                        if (vl9Var2 != null) {
                            vl9Var2.h();
                        }
                        View I1 = in9Var2.I1(xk0Var2);
                        if (I1 instanceof fo9) {
                            fo9 fo9Var2 = (fo9) I1;
                            ValueAnimator valueAnimator = fo9Var2.j0;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                fo9Var2.j0 = null;
                            }
                            if (fo9Var2.getParent() != null) {
                                fo9Var2.getParent().requestDisallowInterceptTouchEvent(false);
                            }
                            VelocityTracker velocityTracker = fo9Var2.i0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                fo9Var2.i0 = null;
                            }
                            fo9Var2.a0 = 0;
                            fo9Var2.b0 = 0.0f;
                            fo9Var2.q(true);
                            fo9Var2.requestLayout();
                            fo9Var2.invalidate();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
