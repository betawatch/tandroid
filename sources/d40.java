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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class d40 extends qb9 {
    public final Activity c;
    public ArrayList d = new ArrayList();
    public String e;
    public b40 f;
    public boolean h;
    public final /* synthetic */ e40 n;

    public d40(e40 e40Var, Activity activity) {
        this.n = e40Var;
        this.c = activity;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return (this.n.n2 && rc9Var.b() == 0) ? false : true;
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
            tq3 tq3Var = Utilities.g;
            b40 b40Var = new b40(this, str, (byte) 0);
            this.f = b40Var;
            tq3Var.c(b40Var, 300L);
        }
    }

    @Override // vb9
    public final int b() {
        int size;
        e40 e40Var = this.n;
        boolean z = e40Var.n2;
        if (e40Var.o1) {
            size = this.d.size();
        } else {
            if (e40Var.p2.size() <= 1) {
                return 0;
            }
            size = e40Var.p2.size();
        }
        return size + (z ? 1 : 0);
    }

    @Override // vb9
    public final int d(int i) {
        return (this.n.n2 && i == 0) ? 1 : 0;
    }

    @Override // vb9
    public final void f() {
        super.f();
        e40 e40Var = this.n;
        View view = e40Var.n1;
        m30 m30Var = e40Var.q1;
        final byte b = 1;
        if ((e40Var.p2.size() > 1) != this.h) {
            boolean z = e40Var.p2.size() > 1;
            this.h = z;
            if (z) {
                m30Var.setVisibility(0);
                m30Var.setTranslationY(pm.q.y);
                m30Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: a40
                    public final /* synthetic */ d40 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = r2;
                        d40 d40Var = this.b;
                        switch (b2) {
                            case 0:
                                d40Var.n.b.invalidate();
                                break;
                            default:
                                d40Var.n.b.invalidate();
                                break;
                        }
                    }
                }).setDuration(420L).setInterpolator(t43.h).start();
            } else {
                m30Var.animate().translationY(pm.q.y).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: a40
                    public final /* synthetic */ d40 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = b;
                        d40 d40Var = this.b;
                        switch (b2) {
                            case 0:
                                d40Var.n.b.invalidate();
                                break;
                            default:
                                d40Var.n.b.invalidate();
                                break;
                        }
                    }
                }).setDuration(420L).setInterpolator(t43.h).withEndAction(new mz(this, (byte) 7)).start();
            }
        }
        int size = e40Var.p2.size();
        h30 h30Var = e40Var.w1;
        if (size > 1) {
            bwe.h(ave.Aj, e40Var.K0, h30Var);
            view.setVisibility(0);
            m30Var.setPadding(0, m30Var.getPaddingTop(), 0, pm.M(231.0f));
        } else {
            bwe.h(ave.Aj, e40Var.K0, h30Var);
            view.setVisibility(0);
            m30Var.setPadding(0, m30Var.getPaddingTop(), 0, 0);
        }
        e40Var.t1.setVisibility((e40Var.p1 && e40Var.s1.b() == 0) ? (byte) 0 : (byte) 8);
        e40Var.P0();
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
    
        if (((r0.p2.size() - r11) - 2) >= 0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0043, code lost:
    
        if ((r11 + 1) < r0.p2.size()) goto L24;
     */
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(rc9 rc9Var, int i) {
        z77 z77Var;
        boolean z;
        e40 e40Var = this.n;
        if (e40Var.n2) {
            if (i == 0) {
                return;
            } else {
                i--;
            }
        }
        f40 f40Var = (f40) rc9Var.a;
        byte b = 1;
        if (e40Var.o1) {
            z77Var = (z77) this.d.get(i);
        } else if (e40Var.o2 == null ? !oia.K0 : oia.K0) {
            ArrayList arrayList = e40Var.p2;
            z77Var = (z77) arrayList.get((arrayList.size() - i) - 1);
        } else {
            z77Var = (z77) e40Var.p2.get(i);
        }
        if (z77Var != null) {
            z77Var.a6(this.e, true);
        }
        h8 h8Var = e40Var.D0() ? new h8(this, f40Var, b) : null;
        bwe.h(ave.b5, e40Var.K0, f40Var);
        boolean D0 = e40Var.D0();
        b0 b0Var = (e40Var.D0() || e40Var.r2 || z77Var.j1() <= 0) ? null : new b0(this, f40Var, z77Var, (byte) 10);
        RadialProgress2 radialProgress2 = f40Var.L;
        ImageView imageView = f40Var.w;
        f40Var.x = z77Var;
        if (f40Var.y != z) {
            f40Var.invalidate();
        }
        f40Var.y = z;
        imageView.setImageResource(D0 ? R.drawable.list_reorder : R.drawable.ic_ab_other);
        imageView.setVisibility((D0 || b0Var != null) ? 0 : 8);
        imageView.setOnClickListener(b0Var);
        imageView.setOnTouchListener(h8Var);
        TLRPC.Document I0 = z77Var.I0();
        TLRPC.PhotoSize y = I0 != null ? le4.y(I0.thumbs, 90, false, null, false) : null;
        if ((y instanceof TLRPC.TL_photoSize) || (y instanceof TLRPC.TL_photoSizeProgressive)) {
            radialProgress2.h(y, I0, z77Var);
        } else {
            String v0 = z77Var.v0(true);
            if (TextUtils.isEmpty(v0)) {
                radialProgress2.h(null, null, null);
            } else {
                radialProgress2.g(v0);
            }
        }
        f40Var.requestLayout();
        f40Var.b(false, false);
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        Activity activity = this.c;
        if (i != 1) {
            return new bb9(new f40(MediaController.x().G0 == null ? 0 : 1, this.n.K0, activity));
        }
        b72 b72Var = new b72(activity, (byte) 3);
        b72Var.setTag(-33024);
        return new bb9(b72Var);
    }
}
