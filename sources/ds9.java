// default package

import android.animation.ValueAnimator;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ds9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gs9 b;

    public /* synthetic */ ds9(gs9 gs9Var, byte b) {
        this.a = b;
        this.b = gs9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        int i2;
        wl0 wl0Var;
        wl0 wl0Var2;
        TL_iv.pageBlockSlideshow pageblockslideshow;
        byte b = this.a;
        final byte b2 = 1;
        final gs9 gs9Var = this.b;
        final byte b3 = 0;
        switch (b) {
            case 0:
                ArrayList arrayList = gs9Var.F;
                int indexOf = arrayList.indexOf(view);
                if (gs9Var.O != null && gs9Var.a != null) {
                    List o = gs9Var.o();
                    if (indexOf >= 0 && indexOf < o.size() && indexOf < arrayList.size()) {
                        final u67 u67Var = (u67) o.get(indexOf);
                        s06 G = gs9Var.O.a.q3.G((View) arrayList.get(indexOf));
                        if (u67Var.n) {
                            i = R.drawable.msg_spoiler_off;
                            i2 = 2131751389;
                        } else {
                            i = R.drawable.msg_spoiler;
                            i2 = 2131751113;
                        }
                        G.b(i, hi6.M0(i2, null), new Runnable() { // from class: es9
                            @Override // java.lang.Runnable
                            public final void run() {
                                wl0 wl0Var3;
                                wl0 wl0Var4;
                                byte b4 = b3;
                                u67 u67Var2 = u67Var;
                                gs9 gs9Var2 = gs9Var;
                                switch (b4) {
                                    case 0:
                                        cr9 cr9Var = gs9Var2.O;
                                        if (cr9Var != null && (wl0Var3 = gs9Var2.a) != null) {
                                            jr9 jr9Var = cr9Var.a;
                                            xp9 xp9Var = jr9Var.S3;
                                            if (xp9Var != null) {
                                                xp9Var.d();
                                            }
                                            u67Var2.n = !u67Var2.n;
                                            TL_iv.PageBlock Q3 = jr9.Q3(wl0Var3, u67Var2);
                                            if (Q3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) Q3).spoiler = u67Var2.n;
                                            } else if (Q3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) Q3).spoiler = u67Var2.n;
                                            }
                                            jr9Var.v4(wl0Var3);
                                            xp9 xp9Var2 = jr9Var.S3;
                                            if (xp9Var2 != null) {
                                                xp9Var2.h();
                                            }
                                            jr9Var.q3.onContentChanged();
                                            break;
                                        }
                                        break;
                                    default:
                                        cr9 cr9Var2 = gs9Var2.O;
                                        if (cr9Var2 != null && (wl0Var4 = gs9Var2.a) != null) {
                                            cr9Var2.a.u2(wl0Var4, u67Var2);
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, false);
                        G.b(R.drawable.msg_delete, hi6.M0(2131751557, null), new Runnable() { // from class: es9
                            @Override // java.lang.Runnable
                            public final void run() {
                                wl0 wl0Var3;
                                wl0 wl0Var4;
                                byte b4 = b2;
                                u67 u67Var2 = u67Var;
                                gs9 gs9Var2 = gs9Var;
                                switch (b4) {
                                    case 0:
                                        cr9 cr9Var = gs9Var2.O;
                                        if (cr9Var != null && (wl0Var3 = gs9Var2.a) != null) {
                                            jr9 jr9Var = cr9Var.a;
                                            xp9 xp9Var = jr9Var.S3;
                                            if (xp9Var != null) {
                                                xp9Var.d();
                                            }
                                            u67Var2.n = !u67Var2.n;
                                            TL_iv.PageBlock Q3 = jr9.Q3(wl0Var3, u67Var2);
                                            if (Q3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) Q3).spoiler = u67Var2.n;
                                            } else if (Q3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) Q3).spoiler = u67Var2.n;
                                            }
                                            jr9Var.v4(wl0Var3);
                                            xp9 xp9Var2 = jr9Var.S3;
                                            if (xp9Var2 != null) {
                                                xp9Var2.h();
                                            }
                                            jr9Var.q3.onContentChanged();
                                            break;
                                        }
                                        break;
                                    default:
                                        cr9 cr9Var2 = gs9Var2.O;
                                        if (cr9Var2 != null && (wl0Var4 = gs9Var2.a) != null) {
                                            cr9Var2.a.u2(wl0Var4, u67Var2);
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, true);
                        G.d0(0.0f, -bm.M(38.0f));
                        if (gs9Var.I) {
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
                cr9 cr9Var = gs9Var.O;
                if (cr9Var != null && (wl0Var = gs9Var.a) != null) {
                    jr9 jr9Var = cr9Var.a;
                    jr9Var.k4 = wl0Var;
                    jr9Var.q3.i(0);
                    break;
                }
                break;
            default:
                cr9 cr9Var2 = gs9Var.O;
                if (cr9Var2 != null && (wl0Var2 = gs9Var.a) != null) {
                    jr9 jr9Var2 = cr9Var2.a;
                    if (jr9.E3(wl0Var2.b)) {
                        xp9 xp9Var = jr9Var2.S3;
                        if (xp9Var != null) {
                            xp9Var.d();
                        }
                        ArrayList<TL_iv.PageBlock> j3 = jr9.j3(wl0Var2.b);
                        TL_iv.PageBlock pageBlock = wl0Var2.b;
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
                        wl0Var2.b = pageblockslideshow;
                        xp9 xp9Var2 = jr9Var2.S3;
                        if (xp9Var2 != null) {
                            xp9Var2.h();
                        }
                        View J1 = jr9Var2.J1(wl0Var2);
                        if (J1 instanceof gs9) {
                            gs9 gs9Var2 = (gs9) J1;
                            ValueAnimator valueAnimator = gs9Var2.j0;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                gs9Var2.j0 = null;
                            }
                            if (gs9Var2.getParent() != null) {
                                gs9Var2.getParent().requestDisallowInterceptTouchEvent(false);
                            }
                            VelocityTracker velocityTracker = gs9Var2.i0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                gs9Var2.i0 = null;
                            }
                            gs9Var2.a0 = 0;
                            gs9Var2.b0 = 0.0f;
                            gs9Var2.q(true);
                            gs9Var2.requestLayout();
                            gs9Var2.invalidate();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
