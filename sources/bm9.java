// default package

import android.animation.ValueAnimator;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bm9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ em9 b;

    public /* synthetic */ bm9(em9 em9Var, byte b) {
        this.a = b;
        this.b = em9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        int i2;
        ml0 ml0Var;
        ml0 ml0Var2;
        TL_iv.pageBlockSlideshow pageblockslideshow;
        byte b = this.a;
        final byte b2 = 1;
        final em9 em9Var = this.b;
        final byte b3 = 0;
        switch (b) {
            case 0:
                ArrayList arrayList = em9Var.F;
                int indexOf = arrayList.indexOf(view);
                if (em9Var.O != null && em9Var.a != null) {
                    List o = em9Var.o();
                    if (indexOf >= 0 && indexOf < o.size() && indexOf < arrayList.size()) {
                        final n27 n27Var = (n27) o.get(indexOf);
                        bw5 L = em9Var.O.a.p3.L((View) arrayList.get(indexOf));
                        if (n27Var.n) {
                            i = R.drawable.msg_spoiler_off;
                            i2 = 2131751363;
                        } else {
                            i = R.drawable.msg_spoiler;
                            i2 = 2131751087;
                        }
                        L.b(i, nd6.M0(i2, null), new Runnable() { // from class: cm9
                            @Override // java.lang.Runnable
                            public final void run() {
                                ml0 ml0Var3;
                                ml0 ml0Var4;
                                byte b4 = b3;
                                n27 n27Var2 = n27Var;
                                em9 em9Var2 = em9Var;
                                switch (b4) {
                                    case 0:
                                        al9 al9Var = em9Var2.O;
                                        if (al9Var != null && (ml0Var3 = em9Var2.a) != null) {
                                            hl9 hl9Var = al9Var.a;
                                            uj9 uj9Var = hl9Var.R3;
                                            if (uj9Var != null) {
                                                uj9Var.d();
                                            }
                                            n27Var2.n = !n27Var2.n;
                                            TL_iv.PageBlock L3 = hl9.L3(ml0Var3, n27Var2);
                                            if (L3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) L3).spoiler = n27Var2.n;
                                            } else if (L3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) L3).spoiler = n27Var2.n;
                                            }
                                            hl9Var.q4(ml0Var3);
                                            uj9 uj9Var2 = hl9Var.R3;
                                            if (uj9Var2 != null) {
                                                uj9Var2.h();
                                            }
                                            hl9Var.p3.onContentChanged();
                                            break;
                                        }
                                        break;
                                    default:
                                        al9 al9Var2 = em9Var2.O;
                                        if (al9Var2 != null && (ml0Var4 = em9Var2.a) != null) {
                                            al9Var2.a.p2(ml0Var4, n27Var2);
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, false);
                        L.b(R.drawable.msg_delete, nd6.M0(2131751531, null), new Runnable() { // from class: cm9
                            @Override // java.lang.Runnable
                            public final void run() {
                                ml0 ml0Var3;
                                ml0 ml0Var4;
                                byte b4 = b2;
                                n27 n27Var2 = n27Var;
                                em9 em9Var2 = em9Var;
                                switch (b4) {
                                    case 0:
                                        al9 al9Var = em9Var2.O;
                                        if (al9Var != null && (ml0Var3 = em9Var2.a) != null) {
                                            hl9 hl9Var = al9Var.a;
                                            uj9 uj9Var = hl9Var.R3;
                                            if (uj9Var != null) {
                                                uj9Var.d();
                                            }
                                            n27Var2.n = !n27Var2.n;
                                            TL_iv.PageBlock L3 = hl9.L3(ml0Var3, n27Var2);
                                            if (L3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) L3).spoiler = n27Var2.n;
                                            } else if (L3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) L3).spoiler = n27Var2.n;
                                            }
                                            hl9Var.q4(ml0Var3);
                                            uj9 uj9Var2 = hl9Var.R3;
                                            if (uj9Var2 != null) {
                                                uj9Var2.h();
                                            }
                                            hl9Var.p3.onContentChanged();
                                            break;
                                        }
                                        break;
                                    default:
                                        al9 al9Var2 = em9Var2.O;
                                        if (al9Var2 != null && (ml0Var4 = em9Var2.a) != null) {
                                            al9Var2.a.p2(ml0Var4, n27Var2);
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, true);
                        L.b0(0.0f, -hm.L(38.0f));
                        if (em9Var.I) {
                            L.u = false;
                            L.v = true;
                            L.s = (short) 0;
                        }
                        L.a0();
                        break;
                    }
                }
                break;
            case 1:
                al9 al9Var = em9Var.O;
                if (al9Var != null && (ml0Var = em9Var.a) != null) {
                    hl9 hl9Var = al9Var.a;
                    hl9Var.j4 = ml0Var;
                    hl9Var.p3.d(0);
                    break;
                }
                break;
            default:
                al9 al9Var2 = em9Var.O;
                if (al9Var2 != null && (ml0Var2 = em9Var.a) != null) {
                    hl9 hl9Var2 = al9Var2.a;
                    if (hl9.z3(ml0Var2.b)) {
                        uj9 uj9Var = hl9Var2.R3;
                        if (uj9Var != null) {
                            uj9Var.d();
                        }
                        ArrayList<TL_iv.PageBlock> e3 = hl9.e3(ml0Var2.b);
                        TL_iv.PageBlock pageBlock = ml0Var2.b;
                        TL_iv.PageCaption pageCaption = pageBlock.caption;
                        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                            TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                            if (e3 == null) {
                                e3 = new ArrayList<>();
                            }
                            pageblockcollage.items = e3;
                            pageblockcollage.caption = pageCaption;
                            pageblockslideshow = pageblockcollage;
                        } else {
                            TL_iv.pageBlockSlideshow pageblockslideshow2 = new TL_iv.pageBlockSlideshow();
                            if (e3 == null) {
                                e3 = new ArrayList<>();
                            }
                            pageblockslideshow2.items = e3;
                            pageblockslideshow2.caption = pageCaption;
                            pageblockslideshow = pageblockslideshow2;
                        }
                        ml0Var2.b = pageblockslideshow;
                        uj9 uj9Var2 = hl9Var2.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.h();
                        }
                        View E1 = hl9Var2.E1(ml0Var2);
                        if (E1 instanceof em9) {
                            em9 em9Var2 = (em9) E1;
                            ValueAnimator valueAnimator = em9Var2.j0;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                em9Var2.j0 = null;
                            }
                            if (em9Var2.getParent() != null) {
                                em9Var2.getParent().requestDisallowInterceptTouchEvent(false);
                            }
                            VelocityTracker velocityTracker = em9Var2.i0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                em9Var2.i0 = null;
                            }
                            em9Var2.a0 = 0;
                            em9Var2.b0 = 0.0f;
                            em9Var2.q(true);
                            em9Var2.requestLayout();
                            em9Var2.invalidate();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
