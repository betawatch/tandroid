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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class k30 extends be9 {
    public final Activity c;
    public ArrayList d = new ArrayList();
    public String e;
    public i30 f;
    public boolean h;
    public final /* synthetic */ l30 n;

    public k30(l30 l30Var, Activity activity) {
        this.n = l30Var;
        this.c = activity;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return (this.n.k2 && ef9Var.b() == 0) ? false : true;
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
            ar3 ar3Var = Utilities.g;
            i30 i30Var = new i30(this, str, (byte) 0);
            this.f = i30Var;
            ar3Var.c(i30Var, 300L);
        }
    }

    @Override // ie9
    public final int b() {
        int size;
        l30 l30Var = this.n;
        boolean z = l30Var.k2;
        if (l30Var.l1) {
            size = this.d.size();
        } else {
            if (l30Var.m2.size() <= 1) {
                return 0;
            }
            size = l30Var.m2.size();
        }
        return size + (z ? 1 : 0);
    }

    @Override // ie9
    public final int d(int i) {
        return (this.n.k2 && i == 0) ? 1 : 0;
    }

    @Override // ie9
    public final void f() {
        super.f();
        l30 l30Var = this.n;
        View view = l30Var.k1;
        t20 t20Var = l30Var.n1;
        final byte b = 1;
        if ((l30Var.m2.size() > 1) != this.h) {
            boolean z = l30Var.m2.size() > 1;
            this.h = z;
            if (z) {
                t20Var.setVisibility(0);
                t20Var.setTranslationY(ul.q.y);
                t20Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: h30
                    public final /* synthetic */ k30 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = r2;
                        k30 k30Var = this.b;
                        switch (b2) {
                            case 0:
                                k30Var.n.b.invalidate();
                                break;
                            default:
                                k30Var.n.b.invalidate();
                                break;
                        }
                    }
                }).setDuration(420L).setInterpolator(n63.h).start();
            } else {
                t20Var.animate().translationY(ul.q.y).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: h30
                    public final /* synthetic */ k30 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = b;
                        k30 k30Var = this.b;
                        switch (b2) {
                            case 0:
                                k30Var.n.b.invalidate();
                                break;
                            default:
                                k30Var.n.b.invalidate();
                                break;
                        }
                    }
                }).setDuration(420L).setInterpolator(n63.h).withEndAction(new k00(this, (byte) 4)).start();
            }
        }
        int size = l30Var.m2.size();
        o20 o20Var = l30Var.t1;
        if (size > 1) {
            qwb.h(svb.Gj, l30Var.H0, o20Var);
            view.setVisibility(0);
            t20Var.setPadding(0, t20Var.getPaddingTop(), 0, ul.M(231.0f));
        } else {
            qwb.h(svb.Gj, l30Var.H0, o20Var);
            view.setVisibility(0);
            t20Var.setPadding(0, t20Var.getPaddingTop(), 0, 0);
        }
        l30Var.q1.setVisibility((l30Var.m1 && l30Var.p1.b() == 0) ? (byte) 0 : (byte) 8);
        l30Var.O0();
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
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
        k97 k97Var;
        boolean z;
        l30 l30Var = this.n;
        if (l30Var.k2) {
            if (i == 0) {
                return;
            } else {
                i--;
            }
        }
        m30 m30Var = (m30) ef9Var.a;
        byte b = 1;
        if (l30Var.l1) {
            k97Var = (k97) this.d.get(i);
        } else if (l30Var.l2 == null ? !fma.J0 : fma.J0) {
            ArrayList arrayList = l30Var.m2;
            k97Var = (k97) arrayList.get((arrayList.size() - i) - 1);
        } else {
            k97Var = (k97) l30Var.m2.get(i);
        }
        if (k97Var != null) {
            k97Var.L5(this.e, true);
        }
        h8 h8Var = l30Var.D0() ? new h8(this, m30Var, b) : null;
        qwb.h(svb.h5, l30Var.H0, m30Var);
        boolean D0 = l30Var.D0();
        c0 c0Var = (l30Var.D0() || l30Var.o2 || k97Var.f1() <= 0) ? null : new c0(this, m30Var, k97Var, (byte) 10);
        RadialProgress2 radialProgress2 = m30Var.I;
        ImageView imageView = m30Var.w;
        m30Var.x = k97Var;
        if (m30Var.y != z) {
            m30Var.invalidate();
        }
        m30Var.y = z;
        imageView.setImageResource(D0 ? R.drawable.list_reorder : R.drawable.ic_ab_other);
        imageView.setVisibility((D0 || c0Var != null) ? 0 : 8);
        imageView.setOnClickListener(c0Var);
        imageView.setOnTouchListener(h8Var);
        TLRPC.Document F0 = k97Var.F0();
        TLRPC.PhotoSize x = F0 != null ? df4.x(F0.thumbs, 90, false, null, false) : null;
        if ((x instanceof TLRPC.TL_photoSize) || (x instanceof TLRPC.TL_photoSizeProgressive)) {
            radialProgress2.i(x, F0, k97Var);
        } else {
            String u0 = k97Var.u0(true);
            if (TextUtils.isEmpty(u0)) {
                radialProgress2.i(null, null, null);
            } else {
                radialProgress2.h(u0);
            }
        }
        m30Var.requestLayout();
        m30Var.b(false, false);
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        Activity activity = this.c;
        if (i != 1) {
            return new md9(new m30(MediaController.z().D0 == null ? 0 : 1, this.n.H0, activity));
        }
        m82 m82Var = new m82(activity, (byte) 3);
        m82Var.setTag(-33024);
        return new md9(m82Var);
    }
}
