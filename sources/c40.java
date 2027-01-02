// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c40 extends z79 {
    public final /* synthetic */ byte c;
    public ArrayList d;
    public boolean e;
    public final Context f;
    public Serializable h;
    public Object n;
    public final /* synthetic */ fq7 r;

    public c40(zt5 zt5Var, Context context) {
        this.c = (byte) 1;
        this.r = zt5Var;
        this.d = new ArrayList();
        this.h = new ArrayList();
        this.f = context;
    }

    @Override // d89
    public final void A(z89 z89Var) {
        switch (this.c) {
            case 1:
                View view = z89Var.a;
                if (view instanceof yu5) {
                    ((yu5) view).a.getImageReceiver().c();
                    break;
                }
                break;
        }
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        switch (this.c) {
            case 0:
                if (!((d40) this.r).n2 || z89Var.b() != 0) {
                    break;
                }
                break;
            default:
                if (z89Var.f != 2) {
                    break;
                }
                break;
        }
        return true;
    }

    public final void E(String str) {
        if (((a40) this.n) != null) {
            Utilities.g.a((a40) this.n);
            this.n = null;
        }
        if (str == null) {
            this.h = null;
            this.d.clear();
            f();
        } else {
            kp3 kp3Var = Utilities.g;
            a40 a40Var = new a40(this, str, (byte) 0);
            this.n = a40Var;
            kp3Var.c(a40Var, 300L);
        }
    }

    public final void F(String str) {
        byte b = 1;
        try {
            Timer timer = (Timer) this.n;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            ((ArrayList) this.h).clear();
            f();
        } else {
            Timer timer2 = new Timer();
            this.n = timer2;
            timer2.schedule(new qx2(this, str, b), 200L, 300L);
        }
    }

    @Override // d89
    public final int b() {
        int size;
        byte b = this.c;
        fq7 fq7Var = this.r;
        switch (b) {
            case 0:
                d40 d40Var = (d40) fq7Var;
                boolean z = d40Var.n2;
                if (d40Var.o1) {
                    size = this.d.size();
                } else {
                    if (d40Var.p2.size() <= 1) {
                        return 0;
                    }
                    size = d40Var.p2.size();
                }
                return size + (z ? 1 : 0);
            default:
                return this.e ? this.d.size() : ((zt5) fq7Var).w.size() + 2;
        }
    }

    @Override // d89
    public final int d(int i) {
        switch (this.c) {
            case 0:
                return (((d40) this.r).n2 && i == 0) ? 1 : 0;
            default:
                if (this.e) {
                    return 0;
                }
                if (i == 0) {
                    return 1;
                }
                return i == 1 ? 2 : 0;
        }
    }

    @Override // d89
    public final void f() {
        byte b = this.c;
        fq7 fq7Var = this.r;
        switch (b) {
            case 0:
                super.f();
                d40 d40Var = (d40) fq7Var;
                View view = d40Var.n1;
                l30 l30Var = d40Var.q1;
                final byte b2 = 1;
                if ((d40Var.p2.size() > 1) != this.e) {
                    boolean z = d40Var.p2.size() > 1;
                    this.e = z;
                    if (z) {
                        l30Var.setVisibility(0);
                        l30Var.setTranslationY(pm.q.y);
                        l30Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: z30
                            public final /* synthetic */ c40 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b3 = r2;
                                c40 c40Var = this.b;
                                switch (b3) {
                                    case 0:
                                        ((d40) c40Var.r).b.invalidate();
                                        break;
                                    default:
                                        ((d40) c40Var.r).b.invalidate();
                                        break;
                                }
                            }
                        }).setDuration(420L).setInterpolator(q33.h).start();
                    } else {
                        l30Var.animate().translationY(pm.q.y).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: z30
                            public final /* synthetic */ c40 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b3 = b2;
                                c40 c40Var = this.b;
                                switch (b3) {
                                    case 0:
                                        ((d40) c40Var.r).b.invalidate();
                                        break;
                                    default:
                                        ((d40) c40Var.r).b.invalidate();
                                        break;
                                }
                            }
                        }).setDuration(420L).setInterpolator(q33.h).withEndAction(new lz(this, (byte) 7)).start();
                    }
                }
                int size = d40Var.p2.size();
                g30 g30Var = d40Var.w1;
                if (size > 1) {
                    fwe.h(eve.Aj, d40Var.K0, g30Var);
                    view.setVisibility(0);
                    l30Var.setPadding(0, l30Var.getPaddingTop(), 0, pm.M(231.0f));
                } else {
                    fwe.h(eve.Aj, d40Var.K0, g30Var);
                    view.setVisibility(0);
                    l30Var.setPadding(0, l30Var.getPaddingTop(), 0, 0);
                }
                d40Var.t1.setVisibility((d40Var.p1 && d40Var.s1.b() == 0) ? (byte) 0 : (byte) 8);
                d40Var.P0();
                break;
            default:
                super.f();
                zt5 zt5Var = (zt5) fq7Var;
                c40 c40Var = zt5Var.s;
                if (c40Var != null && !zt5Var.y) {
                    zt5Var.r.setVisibility(c40Var.b() != 2 ? (byte) 4 : (byte) 0);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006b, code lost:
    
        if ((r11 + 1) < r9.d.size()) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a8, code lost:
    
        r11 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00a6, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00a4, code lost:
    
        if (((r3.p2.size() - r11) - 2) >= 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x008a, code lost:
    
        if ((r11 + 1) < r3.p2.size()) goto L35;
     */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(z89 z89Var, int i) {
        n57 n57Var;
        boolean z;
        tu2 tu2Var;
        byte b = this.c;
        CharSequence charSequence = null;
        fq7 fq7Var = this.r;
        switch (b) {
            case 0:
                d40 d40Var = (d40) fq7Var;
                if (d40Var.n2) {
                    if (i != 0) {
                        i--;
                    }
                }
                e40 e40Var = (e40) z89Var.a;
                byte b2 = 1;
                if (!d40Var.o1) {
                    if (d40Var.o2 == null ? yda.K0 : !yda.K0) {
                        n57Var = (n57) d40Var.p2.get(i);
                        break;
                    } else {
                        ArrayList arrayList = d40Var.p2;
                        n57Var = (n57) arrayList.get((arrayList.size() - i) - 1);
                        break;
                    }
                } else {
                    n57Var = (n57) this.d.get(i);
                    break;
                }
                if (n57Var != null) {
                    n57Var.a6((String) this.h, true);
                }
                h8 h8Var = d40Var.E0() ? new h8(this, e40Var, b2) : null;
                fwe.h(eve.b5, d40Var.K0, e40Var);
                boolean E0 = d40Var.E0();
                b0 b0Var = (d40Var.E0() || d40Var.r2 || n57Var.j1() <= 0) ? null : new b0(this, e40Var, n57Var, (byte) 10);
                RadialProgress2 radialProgress2 = e40Var.L;
                ImageView imageView = e40Var.w;
                e40Var.x = n57Var;
                if (e40Var.y != z) {
                    e40Var.invalidate();
                }
                e40Var.y = z;
                imageView.setImageResource(E0 ? R.drawable.list_reorder : R.drawable.ic_ab_other);
                imageView.setVisibility((E0 || b0Var != null) ? 0 : 8);
                imageView.setOnClickListener(b0Var);
                imageView.setOnTouchListener(h8Var);
                dsb I0 = n57Var.I0();
                qnc y = I0 != null ? sc4.y(I0.thumbs, 90, false, null, false) : null;
                if ((y instanceof unc) || (y instanceof wnc)) {
                    radialProgress2.g(y, I0, n57Var);
                } else {
                    String v0 = n57Var.v0(true);
                    if (TextUtils.isEmpty(v0)) {
                        radialProgress2.g(null, null, null);
                    } else {
                        radialProgress2.i(v0);
                    }
                }
                e40Var.requestLayout();
                e40Var.b(false, false);
                break;
            default:
                zt5 zt5Var = (zt5) fq7Var;
                if (z89Var.f == 0) {
                    yu5 yu5Var = (yu5) z89Var.a;
                    if (this.e) {
                        tu2Var = (tu2) this.d.get(i);
                        charSequence = (CharSequence) ((ArrayList) this.h).get(i);
                    } else {
                        tu2Var = (tu2) zt5Var.w.get(i - 2);
                    }
                    yu5Var.a(tu2Var, charSequence);
                    boolean containsKey = zt5Var.H.containsKey(tu2Var.b);
                    cg2 cg2Var = yu5Var.e;
                    if (cg2Var != null) {
                        cg2Var.a(containsKey, false);
                        break;
                    }
                }
                break;
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View view;
        byte b = this.c;
        Context context = this.f;
        switch (b) {
            case 0:
                Activity activity = (Activity) context;
                if (i != 1) {
                    return new k79(new e40(MediaController.x().G0 == null ? 0 : 1, ((d40) this.r).K0, activity));
                }
                m62 m62Var = new m62(activity, (byte) 3);
                m62Var.setTag(-33024);
                return new k79(m62Var);
            default:
                if (i == 1) {
                    wre wreVar = new wre(context);
                    int i2 = eve.A6;
                    wreVar.g(i2, i2);
                    wreVar.u(md6.M0(2131744950, null), "", false, R.drawable.msg_shareout, false);
                    view = wreVar;
                } else {
                    view = i == 2 ? new uba(context, (s98) null) : new yu5(context, true);
                }
                return new k79(view);
        }
    }

    public c40(d40 d40Var, Activity activity) {
        this.c = (byte) 0;
        this.r = d40Var;
        this.d = new ArrayList();
        this.f = activity;
    }
}
