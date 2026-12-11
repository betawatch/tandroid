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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class o30 extends xe9 {
    public final Activity c;
    public ArrayList d = new ArrayList();
    public String e;
    public m30 f;
    public boolean h;
    public final /* synthetic */ p30 n;

    public o30(p30 p30Var, Activity activity) {
        this.n = p30Var;
        this.c = activity;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return (this.n.k2 && zf9Var.b() == 0) ? false : true;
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
            cr3 cr3Var = Utilities.g;
            m30 m30Var = new m30(this, str, (byte) 0);
            this.f = m30Var;
            cr3Var.c(m30Var, 300L);
        }
    }

    @Override // df9
    public final int b() {
        int size;
        p30 p30Var = this.n;
        boolean z = p30Var.k2;
        if (p30Var.l1) {
            size = this.d.size();
        } else {
            if (p30Var.m2.size() <= 1) {
                return 0;
            }
            size = p30Var.m2.size();
        }
        return size + (z ? 1 : 0);
    }

    @Override // df9
    public final int d(int i) {
        return (this.n.k2 && i == 0) ? 1 : 0;
    }

    @Override // df9
    public final void f() {
        super.f();
        p30 p30Var = this.n;
        View view = p30Var.k1;
        x20 x20Var = p30Var.n1;
        final byte b = 1;
        if ((p30Var.m2.size() > 1) != this.h) {
            boolean z = p30Var.m2.size() > 1;
            this.h = z;
            if (z) {
                x20Var.setVisibility(0);
                x20Var.setTranslationY(am.q.y);
                x20Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: l30
                    public final /* synthetic */ o30 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = r2;
                        o30 o30Var = this.b;
                        switch (b2) {
                            case 0:
                                o30Var.n.b.invalidate();
                                break;
                            default:
                                o30Var.n.b.invalidate();
                                break;
                        }
                    }
                }).setDuration(420L).setInterpolator(r63.h).start();
            } else {
                x20Var.animate().translationY(am.q.y).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: l30
                    public final /* synthetic */ o30 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = b;
                        o30 o30Var = this.b;
                        switch (b2) {
                            case 0:
                                o30Var.n.b.invalidate();
                                break;
                            default:
                                o30Var.n.b.invalidate();
                                break;
                        }
                    }
                }).setDuration(420L).setInterpolator(r63.h).withEndAction(new tz(this, (byte) 5)).start();
            }
        }
        int size = p30Var.m2.size();
        s20 s20Var = p30Var.t1;
        if (size > 1) {
            hxb.h(jwb.Gj, p30Var.H0, s20Var);
            view.setVisibility(0);
            x20Var.setPadding(0, x20Var.getPaddingTop(), 0, am.M(231.0f));
        } else {
            hxb.h(jwb.Gj, p30Var.H0, s20Var);
            view.setVisibility(0);
            x20Var.setPadding(0, x20Var.getPaddingTop(), 0, 0);
        }
        p30Var.q1.setVisibility((p30Var.m1 && p30Var.p1.b() == 0) ? (byte) 0 : (byte) 8);
        p30Var.O0();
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
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
        ca7 ca7Var;
        boolean z;
        p30 p30Var = this.n;
        if (p30Var.k2) {
            if (i == 0) {
                return;
            } else {
                i--;
            }
        }
        q30 q30Var = (q30) zf9Var.a;
        byte b = 1;
        if (p30Var.l1) {
            ca7Var = (ca7) this.d.get(i);
        } else if (p30Var.l2 == null ? !uma.J0 : uma.J0) {
            ArrayList arrayList = p30Var.m2;
            ca7Var = (ca7) arrayList.get((arrayList.size() - i) - 1);
        } else {
            ca7Var = (ca7) p30Var.m2.get(i);
        }
        if (ca7Var != null) {
            ca7Var.M5(this.e, true);
        }
        h8 h8Var = p30Var.D0() ? new h8(this, q30Var, b) : null;
        hxb.h(jwb.h5, p30Var.H0, q30Var);
        boolean D0 = p30Var.D0();
        c0 c0Var = (p30Var.D0() || p30Var.o2 || ca7Var.f1() <= 0) ? null : new c0(this, q30Var, ca7Var, (byte) 10);
        RadialProgress2 radialProgress2 = q30Var.I;
        ImageView imageView = q30Var.w;
        q30Var.x = ca7Var;
        if (q30Var.y != z) {
            q30Var.invalidate();
        }
        q30Var.y = z;
        imageView.setImageResource(D0 ? R.drawable.list_reorder : R.drawable.ic_ab_other);
        imageView.setVisibility((D0 || c0Var != null) ? 0 : 8);
        imageView.setOnClickListener(c0Var);
        imageView.setOnTouchListener(h8Var);
        TLRPC.Document F0 = ca7Var.F0();
        TLRPC.PhotoSize x = F0 != null ? gf4.x(F0.thumbs, 90, false, null, false) : null;
        if ((x instanceof TLRPC.TL_photoSize) || (x instanceof TLRPC.TL_photoSizeProgressive)) {
            radialProgress2.i(x, F0, ca7Var);
        } else {
            String u0 = ca7Var.u0(true);
            if (TextUtils.isEmpty(u0)) {
                radialProgress2.i(null, null, null);
            } else {
                radialProgress2.h(u0);
            }
        }
        q30Var.requestLayout();
        q30Var.b(false, false);
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        Activity activity = this.c;
        if (i != 1) {
            return new ie9(new q30(MediaController.y().D0 == null ? 0 : 1, this.n.H0, activity));
        }
        n82 n82Var = new n82(activity, (byte) 3);
        n82Var.setTag(-33024);
        return new ie9(n82Var);
    }
}
