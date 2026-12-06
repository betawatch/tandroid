// default package

import android.animation.ValueAnimator;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class iq9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lq9 b;

    public /* synthetic */ iq9(lq9 lq9Var, byte b) {
        this.a = b;
        this.b = lq9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        int i2;
        ql0 ql0Var;
        ql0 ql0Var2;
        TL_iv.pageBlockSlideshow pageblockslideshow;
        byte b = this.a;
        final byte b2 = 1;
        final lq9 lq9Var = this.b;
        final byte b3 = 0;
        switch (b) {
            case 0:
                ArrayList arrayList = lq9Var.F;
                int indexOf = arrayList.indexOf(view);
                if (lq9Var.O != null && lq9Var.a != null) {
                    List o = lq9Var.o();
                    if (indexOf >= 0 && indexOf < o.size() && indexOf < arrayList.size()) {
                        final e57 e57Var = (e57) o.get(indexOf);
                        sy5 H = lq9Var.O.a.q3.H((View) arrayList.get(indexOf));
                        if (e57Var.n) {
                            i = R.drawable.msg_spoiler_off;
                            i2 = 2131751388;
                        } else {
                            i = R.drawable.msg_spoiler;
                            i2 = 2131751112;
                        }
                        H.b(i, fg6.M0(i2, null), new Runnable() { // from class: jq9
                            @Override // java.lang.Runnable
                            public final void run() {
                                ql0 ql0Var3;
                                ql0 ql0Var4;
                                byte b4 = b3;
                                e57 e57Var2 = e57Var;
                                lq9 lq9Var2 = lq9Var;
                                switch (b4) {
                                    case 0:
                                        hp9 hp9Var = lq9Var2.O;
                                        if (hp9Var != null && (ql0Var3 = lq9Var2.a) != null) {
                                            op9 op9Var = hp9Var.a;
                                            co9 co9Var = op9Var.S3;
                                            if (co9Var != null) {
                                                co9Var.d();
                                            }
                                            e57Var2.n = !e57Var2.n;
                                            TL_iv.PageBlock Q3 = op9.Q3(ql0Var3, e57Var2);
                                            if (Q3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) Q3).spoiler = e57Var2.n;
                                            } else if (Q3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) Q3).spoiler = e57Var2.n;
                                            }
                                            op9Var.v4(ql0Var3);
                                            co9 co9Var2 = op9Var.S3;
                                            if (co9Var2 != null) {
                                                co9Var2.h();
                                            }
                                            op9Var.q3.onContentChanged();
                                            break;
                                        }
                                        break;
                                    default:
                                        hp9 hp9Var2 = lq9Var2.O;
                                        if (hp9Var2 != null && (ql0Var4 = lq9Var2.a) != null) {
                                            hp9Var2.a.u2(ql0Var4, e57Var2);
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, false);
                        H.b(R.drawable.msg_delete, fg6.M0(2131751556, null), new Runnable() { // from class: jq9
                            @Override // java.lang.Runnable
                            public final void run() {
                                ql0 ql0Var3;
                                ql0 ql0Var4;
                                byte b4 = b2;
                                e57 e57Var2 = e57Var;
                                lq9 lq9Var2 = lq9Var;
                                switch (b4) {
                                    case 0:
                                        hp9 hp9Var = lq9Var2.O;
                                        if (hp9Var != null && (ql0Var3 = lq9Var2.a) != null) {
                                            op9 op9Var = hp9Var.a;
                                            co9 co9Var = op9Var.S3;
                                            if (co9Var != null) {
                                                co9Var.d();
                                            }
                                            e57Var2.n = !e57Var2.n;
                                            TL_iv.PageBlock Q3 = op9.Q3(ql0Var3, e57Var2);
                                            if (Q3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) Q3).spoiler = e57Var2.n;
                                            } else if (Q3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) Q3).spoiler = e57Var2.n;
                                            }
                                            op9Var.v4(ql0Var3);
                                            co9 co9Var2 = op9Var.S3;
                                            if (co9Var2 != null) {
                                                co9Var2.h();
                                            }
                                            op9Var.q3.onContentChanged();
                                            break;
                                        }
                                        break;
                                    default:
                                        hp9 hp9Var2 = lq9Var2.O;
                                        if (hp9Var2 != null && (ql0Var4 = lq9Var2.a) != null) {
                                            hp9Var2.a.u2(ql0Var4, e57Var2);
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, true);
                        H.d0(0.0f, -ul.M(38.0f));
                        if (lq9Var.I) {
                            H.u = false;
                            H.v = true;
                            H.s = (short) 0;
                        }
                        H.c0();
                        break;
                    }
                }
                break;
            case 1:
                hp9 hp9Var = lq9Var.O;
                if (hp9Var != null && (ql0Var = lq9Var.a) != null) {
                    op9 op9Var = hp9Var.a;
                    op9Var.k4 = ql0Var;
                    op9Var.q3.c(0);
                    break;
                }
                break;
            default:
                hp9 hp9Var2 = lq9Var.O;
                if (hp9Var2 != null && (ql0Var2 = lq9Var.a) != null) {
                    op9 op9Var2 = hp9Var2.a;
                    if (op9.E3(ql0Var2.b)) {
                        co9 co9Var = op9Var2.S3;
                        if (co9Var != null) {
                            co9Var.d();
                        }
                        ArrayList<TL_iv.PageBlock> j3 = op9.j3(ql0Var2.b);
                        TL_iv.PageBlock pageBlock = ql0Var2.b;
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
                        ql0Var2.b = pageblockslideshow;
                        co9 co9Var2 = op9Var2.S3;
                        if (co9Var2 != null) {
                            co9Var2.h();
                        }
                        View J1 = op9Var2.J1(ql0Var2);
                        if (J1 instanceof lq9) {
                            lq9 lq9Var2 = (lq9) J1;
                            ValueAnimator valueAnimator = lq9Var2.j0;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                lq9Var2.j0 = null;
                            }
                            if (lq9Var2.getParent() != null) {
                                lq9Var2.getParent().requestDisallowInterceptTouchEvent(false);
                            }
                            VelocityTracker velocityTracker = lq9Var2.i0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                lq9Var2.i0 = null;
                            }
                            lq9Var2.a0 = 0;
                            lq9Var2.b0 = 0.0f;
                            lq9Var2.q(true);
                            lq9Var2.requestLayout();
                            lq9Var2.invalidate();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
