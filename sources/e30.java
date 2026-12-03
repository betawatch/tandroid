// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class e30 extends kc9 {
    public final Activity c;
    public ArrayList d = new ArrayList();
    public String e;
    public c30 f;
    public boolean h;
    public final /* synthetic */ f30 n;

    public e30(f30 f30Var, Activity activity) {
        this.n = f30Var;
        this.c = activity;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return (this.n.k2 && od9Var.b() == 0) ? false : true;
    }

    public final void E(String str) {
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        if (str == null) {
            this.e = null;
            this.d.clear();
            f();
        } else {
            uq3 uq3Var = Utilities.g;
            c30 c30Var = new c30(this, str, (byte) 0);
            this.f = c30Var;
            uq3Var.d(c30Var, 300L);
        }
    }

    @Override // rc9
    public final int b() {
        int size;
        f30 f30Var = this.n;
        boolean z = f30Var.k2;
        if (f30Var.l1) {
            size = this.d.size();
        } else {
            if (f30Var.m2.size() <= 1) {
                return 0;
            }
            size = f30Var.m2.size();
        }
        return size + (z ? 1 : 0);
    }

    @Override // rc9
    public final int d(int i) {
        return (this.n.k2 && i == 0) ? 1 : 0;
    }

    @Override // rc9
    public final void f() {
        super.f();
        f30 f30Var = this.n;
        View view = f30Var.k1;
        n20 n20Var = f30Var.n1;
        final byte b = 1;
        if ((f30Var.m2.size() > 1) != this.h) {
            boolean z = f30Var.m2.size() > 1;
            this.h = z;
            if (z) {
                n20Var.setVisibility(0);
                n20Var.setTranslationY(ol.q.y);
                n20Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: b30
                    public final /* synthetic */ e30 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = r2;
                        e30 e30Var = this.b;
                        switch (b2) {
                            case 0:
                                e30Var.n.b.invalidate();
                                break;
                            default:
                                e30Var.n.b.invalidate();
                                break;
                        }
                    }
                }).setDuration(420L).setInterpolator(j63.h).start();
            } else {
                n20Var.animate().translationY(ol.q.y).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: b30
                    public final /* synthetic */ e30 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = b;
                        e30 e30Var = this.b;
                        switch (b2) {
                            case 0:
                                e30Var.n.b.invalidate();
                                break;
                            default:
                                e30Var.n.b.invalidate();
                                break;
                        }
                    }
                }).setDuration(420L).setInterpolator(j63.h).withEndAction(new e00(this, (byte) 4)).start();
            }
        }
        int size = f30Var.m2.size();
        i20 i20Var = f30Var.t1;
        if (size > 1) {
            uub.h(wtb.Ij, f30Var.H0, i20Var);
            view.setVisibility(0);
            n20Var.setPadding(0, n20Var.getPaddingTop(), 0, ol.M(231.0f));
        } else {
            uub.h(wtb.Ij, f30Var.H0, i20Var);
            view.setVisibility(0);
            n20Var.setPadding(0, n20Var.getPaddingTop(), 0, 0);
        }
        f30Var.q1.setVisibility((f30Var.m1 && f30Var.p1.b() == 0) ? (byte) 0 : (byte) 8);
        f30Var.O0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0024, code lost:
    
        if ((r11 + 1) < r9.d.size()) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0061, code lost:
    
        r11 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x005f, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x005d, code lost:
    
        if (((r0.m2.size() - r11) - 2) >= 0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0043, code lost:
    
        if ((r11 + 1) < r0.m2.size()) goto L24;
     */
    @Override // rc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(od9 od9Var, int i) {
        s87 s87Var;
        boolean z;
        f30 f30Var = this.n;
        if (f30Var.k2) {
            if (i == 0) {
                return;
            } else {
                i--;
            }
        }
        g30 g30Var = (g30) od9Var.a;
        byte b = 1;
        if (f30Var.l1) {
            s87Var = (s87) this.d.get(i);
        } else if (f30Var.l2 == null ? !lka.J0 : lka.J0) {
            ArrayList arrayList = f30Var.m2;
            s87Var = (s87) arrayList.get((arrayList.size() - i) - 1);
        } else {
            s87Var = (s87) f30Var.m2.get(i);
        }
        if (s87Var != null) {
            s87Var.K5(this.e, true);
        }
        f8 f8Var = f30Var.D0() ? new f8(this, g30Var, b) : null;
        uub.h(wtb.h5, f30Var.H0, g30Var);
        boolean D0 = f30Var.D0();
        c0 c0Var = (f30Var.D0() || f30Var.o2 || s87Var.e1() <= 0) ? null : new c0(this, g30Var, s87Var, (byte) 10);
        RadialProgress2 radialProgress2 = g30Var.I;
        ImageView imageView = g30Var.w;
        g30Var.x = s87Var;
        if (g30Var.y != z) {
            g30Var.invalidate();
        }
        g30Var.y = z;
        imageView.setImageResource(D0 ? R.drawable.list_reorder : R.drawable.ic_ab_other);
        imageView.setVisibility((D0 || c0Var != null) ? 0 : 8);
        imageView.setOnClickListener(c0Var);
        imageView.setOnTouchListener(f8Var);
        TLRPC.Document F0 = s87Var.F0();
        TLRPC.PhotoSize x = F0 != null ? pe4.x(F0.thumbs, 90, false, null, false) : null;
        if ((x instanceof TLRPC.TL_photoSize) || (x instanceof TLRPC.TL_photoSizeProgressive)) {
            radialProgress2.i(x, F0, s87Var);
        } else {
            String u0 = s87Var.u0(true);
            if (TextUtils.isEmpty(u0)) {
                radialProgress2.i(null, null, null);
            } else {
                radialProgress2.h(u0);
            }
        }
        g30Var.requestLayout();
        g30Var.b(false, false);
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        Activity activity = this.c;
        if (i != 1) {
            return new vb9(new g30(MediaController.y().D0 == null ? 0 : 1, this.n.H0, activity));
        }
        h82 h82Var = new h82(activity, (byte) 3);
        h82Var.setTag(-33024);
        return new vb9(h82Var);
    }
}
