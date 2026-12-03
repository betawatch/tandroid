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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class f30 extends lc9 {
    public final Activity c;
    public ArrayList d = new ArrayList();
    public String e;
    public d30 f;
    public boolean h;
    public final /* synthetic */ g30 n;

    public f30(g30 g30Var, Activity activity) {
        this.n = g30Var;
        this.c = activity;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return (this.n.k2 && pd9Var.b() == 0) ? false : true;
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
            vq3 vq3Var = Utilities.g;
            d30 d30Var = new d30(this, str, (byte) 0);
            this.f = d30Var;
            vq3Var.c(d30Var, 300L);
        }
    }

    @Override // sc9
    public final int b() {
        int size;
        g30 g30Var = this.n;
        boolean z = g30Var.k2;
        if (g30Var.l1) {
            size = this.d.size();
        } else {
            if (g30Var.m2.size() <= 1) {
                return 0;
            }
            size = g30Var.m2.size();
        }
        return size + (z ? 1 : 0);
    }

    @Override // sc9
    public final int d(int i) {
        return (this.n.k2 && i == 0) ? 1 : 0;
    }

    @Override // sc9
    public final void f() {
        super.f();
        g30 g30Var = this.n;
        View view = g30Var.k1;
        o20 o20Var = g30Var.n1;
        final byte b = 1;
        if ((g30Var.m2.size() > 1) != this.h) {
            boolean z = g30Var.m2.size() > 1;
            this.h = z;
            if (z) {
                o20Var.setVisibility(0);
                o20Var.setTranslationY(pl.q.y);
                o20Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: c30
                    public final /* synthetic */ f30 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = r2;
                        f30 f30Var = this.b;
                        switch (b2) {
                            case 0:
                                f30Var.n.b.invalidate();
                                break;
                            default:
                                f30Var.n.b.invalidate();
                                break;
                        }
                    }
                }).setDuration(420L).setInterpolator(k63.h).start();
            } else {
                o20Var.animate().translationY(pl.q.y).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: c30
                    public final /* synthetic */ f30 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = b;
                        f30 f30Var = this.b;
                        switch (b2) {
                            case 0:
                                f30Var.n.b.invalidate();
                                break;
                            default:
                                f30Var.n.b.invalidate();
                                break;
                        }
                    }
                }).setDuration(420L).setInterpolator(k63.h).withEndAction(new f00(this, (byte) 4)).start();
            }
        }
        int size = g30Var.m2.size();
        j20 j20Var = g30Var.t1;
        if (size > 1) {
            uub.h(wtb.Ij, g30Var.H0, j20Var);
            view.setVisibility(0);
            o20Var.setPadding(0, o20Var.getPaddingTop(), 0, pl.M(231.0f));
        } else {
            uub.h(wtb.Ij, g30Var.H0, j20Var);
            view.setVisibility(0);
            o20Var.setPadding(0, o20Var.getPaddingTop(), 0, 0);
        }
        g30Var.q1.setVisibility((g30Var.m1 && g30Var.p1.b() == 0) ? (byte) 0 : (byte) 8);
        g30Var.O0();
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
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
        u87 u87Var;
        boolean z;
        g30 g30Var = this.n;
        if (g30Var.k2) {
            if (i == 0) {
                return;
            } else {
                i--;
            }
        }
        h30 h30Var = (h30) pd9Var.a;
        byte b = 1;
        if (g30Var.l1) {
            u87Var = (u87) this.d.get(i);
        } else if (g30Var.l2 == null ? !mka.J0 : mka.J0) {
            ArrayList arrayList = g30Var.m2;
            u87Var = (u87) arrayList.get((arrayList.size() - i) - 1);
        } else {
            u87Var = (u87) g30Var.m2.get(i);
        }
        if (u87Var != null) {
            u87Var.L5(this.e, true);
        }
        f8 f8Var = g30Var.D0() ? new f8(this, h30Var, b) : null;
        uub.h(wtb.h5, g30Var.H0, h30Var);
        boolean D0 = g30Var.D0();
        c0 c0Var = (g30Var.D0() || g30Var.o2 || u87Var.f1() <= 0) ? null : new c0(this, h30Var, u87Var, (byte) 10);
        RadialProgress2 radialProgress2 = h30Var.I;
        ImageView imageView = h30Var.w;
        h30Var.x = u87Var;
        if (h30Var.y != z) {
            h30Var.invalidate();
        }
        h30Var.y = z;
        imageView.setImageResource(D0 ? R.drawable.list_reorder : R.drawable.ic_ab_other);
        imageView.setVisibility((D0 || c0Var != null) ? 0 : 8);
        imageView.setOnClickListener(c0Var);
        imageView.setOnTouchListener(f8Var);
        TLRPC.Document F0 = u87Var.F0();
        TLRPC.PhotoSize x = F0 != null ? qe4.x(F0.thumbs, 90, false, null, false) : null;
        if ((x instanceof TLRPC.TL_photoSize) || (x instanceof TLRPC.TL_photoSizeProgressive)) {
            radialProgress2.i(x, F0, u87Var);
        } else {
            String u0 = u87Var.u0(true);
            if (TextUtils.isEmpty(u0)) {
                radialProgress2.i(null, null, null);
            } else {
                radialProgress2.h(u0);
            }
        }
        h30Var.requestLayout();
        h30Var.b(false, false);
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        Activity activity = this.c;
        if (i != 1) {
            return new wb9(new h30(MediaController.z().D0 == null ? 0 : 1, this.n.H0, activity));
        }
        i82 i82Var = new i82(activity, (byte) 3);
        i82Var.setTag(-33024);
        return new wb9(i82Var);
    }
}
