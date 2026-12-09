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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class p30 extends gf9 {
    public final Activity c;
    public ArrayList d = new ArrayList();
    public String e;
    public n30 f;
    public boolean h;
    public final /* synthetic */ q30 n;

    public p30(q30 q30Var, Activity activity) {
        this.n = q30Var;
        this.c = activity;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return (this.n.k2 && ig9Var.b() == 0) ? false : true;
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
            dr3 dr3Var = Utilities.g;
            n30 n30Var = new n30(this, str, (byte) 0);
            this.f = n30Var;
            dr3Var.c(n30Var, 300L);
        }
    }

    @Override // mf9
    public final int b() {
        int size;
        q30 q30Var = this.n;
        boolean z = q30Var.k2;
        if (q30Var.l1) {
            size = this.d.size();
        } else {
            if (q30Var.m2.size() <= 1) {
                return 0;
            }
            size = q30Var.m2.size();
        }
        return size + (z ? 1 : 0);
    }

    @Override // mf9
    public final int d(int i) {
        return (this.n.k2 && i == 0) ? 1 : 0;
    }

    @Override // mf9
    public final void f() {
        super.f();
        q30 q30Var = this.n;
        View view = q30Var.k1;
        y20 y20Var = q30Var.n1;
        final byte b = 1;
        if ((q30Var.m2.size() > 1) != this.h) {
            boolean z = q30Var.m2.size() > 1;
            this.h = z;
            if (z) {
                y20Var.setVisibility(0);
                y20Var.setTranslationY(bm.q.y);
                y20Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: m30
                    public final /* synthetic */ p30 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = r2;
                        p30 p30Var = this.b;
                        switch (b2) {
                            case 0:
                                p30Var.n.b.invalidate();
                                break;
                            default:
                                p30Var.n.b.invalidate();
                                break;
                        }
                    }
                }).setDuration(420L).setInterpolator(t63.h).start();
            } else {
                y20Var.animate().translationY(bm.q.y).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: m30
                    public final /* synthetic */ p30 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = b;
                        p30 p30Var = this.b;
                        switch (b2) {
                            case 0:
                                p30Var.n.b.invalidate();
                                break;
                            default:
                                p30Var.n.b.invalidate();
                                break;
                        }
                    }
                }).setDuration(420L).setInterpolator(t63.h).withEndAction(new bz(this, (byte) 6)).start();
            }
        }
        int size = q30Var.m2.size();
        t20 t20Var = q30Var.t1;
        if (size > 1) {
            lxb.h(nwb.Gj, q30Var.H0, t20Var);
            view.setVisibility(0);
            y20Var.setPadding(0, y20Var.getPaddingTop(), 0, bm.M(231.0f));
        } else {
            lxb.h(nwb.Gj, q30Var.H0, t20Var);
            view.setVisibility(0);
            y20Var.setPadding(0, y20Var.getPaddingTop(), 0, 0);
        }
        q30Var.q1.setVisibility((q30Var.m1 && q30Var.p1.b() == 0) ? (byte) 0 : (byte) 8);
        q30Var.O0();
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
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
        pa7 pa7Var;
        boolean z;
        q30 q30Var = this.n;
        if (q30Var.k2) {
            if (i == 0) {
                return;
            } else {
                i--;
            }
        }
        r30 r30Var = (r30) ig9Var.a;
        byte b = 1;
        if (q30Var.l1) {
            pa7Var = (pa7) this.d.get(i);
        } else if (q30Var.l2 == null ? !bna.J0 : bna.J0) {
            ArrayList arrayList = q30Var.m2;
            pa7Var = (pa7) arrayList.get((arrayList.size() - i) - 1);
        } else {
            pa7Var = (pa7) q30Var.m2.get(i);
        }
        if (pa7Var != null) {
            pa7Var.L5(this.e, true);
        }
        h8 h8Var = q30Var.D0() ? new h8(this, r30Var, b) : null;
        lxb.h(nwb.h5, q30Var.H0, r30Var);
        boolean D0 = q30Var.D0();
        c0 c0Var = (q30Var.D0() || q30Var.o2 || pa7Var.f1() <= 0) ? null : new c0(this, r30Var, pa7Var, (byte) 10);
        RadialProgress2 radialProgress2 = r30Var.I;
        ImageView imageView = r30Var.w;
        r30Var.x = pa7Var;
        if (r30Var.y != z) {
            r30Var.invalidate();
        }
        r30Var.y = z;
        imageView.setImageResource(D0 ? R.drawable.list_reorder : R.drawable.ic_ab_other);
        imageView.setVisibility((D0 || c0Var != null) ? 0 : 8);
        imageView.setOnClickListener(c0Var);
        imageView.setOnTouchListener(h8Var);
        TLRPC.Document F0 = pa7Var.F0();
        TLRPC.PhotoSize x = F0 != null ? hf4.x(F0.thumbs, 90, false, null, false) : null;
        if ((x instanceof TLRPC.TL_photoSize) || (x instanceof TLRPC.TL_photoSizeProgressive)) {
            radialProgress2.i(x, F0, pa7Var);
        } else {
            String u0 = pa7Var.u0(true);
            if (TextUtils.isEmpty(u0)) {
                radialProgress2.i(null, null, null);
            } else {
                radialProgress2.h(u0);
            }
        }
        r30Var.requestLayout();
        r30Var.b(false, false);
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        Activity activity = this.c;
        if (i != 1) {
            return new re9(new r30(MediaController.z().D0 == null ? 0 : 1, this.n.H0, activity));
        }
        q82 q82Var = new q82(activity, (byte) 3);
        q82Var.setTag(-33024);
        return new re9(q82Var);
    }
}
