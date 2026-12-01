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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class r20 extends sb9 {
    public final Activity c;
    public ArrayList d = new ArrayList();
    public String e;
    public p20 f;
    public boolean h;
    public final /* synthetic */ s20 n;

    public r20(s20 s20Var, Activity activity) {
        this.n = s20Var;
        this.c = activity;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return (this.n.k2 && yc9Var.b() == 0) ? false : true;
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
            aq3 aq3Var = Utilities.g;
            p20 p20Var = new p20(this, str, (byte) 0);
            this.f = p20Var;
            aq3Var.d(p20Var, 300L);
        }
    }

    @Override // bc9
    public final int b() {
        int size;
        s20 s20Var = this.n;
        boolean z = s20Var.k2;
        if (s20Var.l1) {
            size = this.d.size();
        } else {
            if (s20Var.m2.size() <= 1) {
                return 0;
            }
            size = s20Var.m2.size();
        }
        return size + (z ? 1 : 0);
    }

    @Override // bc9
    public final int d(int i) {
        return (this.n.k2 && i == 0) ? 1 : 0;
    }

    @Override // bc9
    public final void f() {
        super.f();
        s20 s20Var = this.n;
        View view = s20Var.k1;
        a20 a20Var = s20Var.n1;
        final byte b = 1;
        if ((s20Var.m2.size() > 1) != this.h) {
            boolean z = s20Var.m2.size() > 1;
            this.h = z;
            if (z) {
                a20Var.setVisibility(0);
                a20Var.setTranslationY(gl.q.y);
                a20Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: o20
                    public final /* synthetic */ r20 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = r2;
                        r20 r20Var = this.b;
                        switch (b2) {
                            case 0:
                                r20Var.n.b.invalidate();
                                break;
                            default:
                                r20Var.n.b.invalidate();
                                break;
                        }
                    }
                }).setDuration(420L).setInterpolator(q53.h).start();
            } else {
                a20Var.animate().translationY(gl.q.y).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: o20
                    public final /* synthetic */ r20 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = b;
                        r20 r20Var = this.b;
                        switch (b2) {
                            case 0:
                                r20Var.n.b.invalidate();
                                break;
                            default:
                                r20Var.n.b.invalidate();
                                break;
                        }
                    }
                }).setDuration(420L).setInterpolator(q53.h).withEndAction(new rz(this, (byte) 4)).start();
            }
        }
        int size = s20Var.m2.size();
        v10 v10Var = s20Var.t1;
        if (size > 1) {
            aub.h(ctb.Ij, s20Var.H0, v10Var);
            view.setVisibility(0);
            a20Var.setPadding(0, a20Var.getPaddingTop(), 0, gl.M(231.0f));
        } else {
            aub.h(ctb.Ij, s20Var.H0, v10Var);
            view.setVisibility(0);
            a20Var.setPadding(0, a20Var.getPaddingTop(), 0, 0);
        }
        s20Var.q1.setVisibility((s20Var.m1 && s20Var.p1.b() == 0) ? (byte) 0 : (byte) 8);
        s20Var.O0();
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
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
        a87 a87Var;
        boolean z;
        s20 s20Var = this.n;
        if (s20Var.k2) {
            if (i == 0) {
                return;
            } else {
                i--;
            }
        }
        t20 t20Var = (t20) yc9Var.a;
        byte b = 1;
        if (s20Var.l1) {
            a87Var = (a87) this.d.get(i);
        } else if (s20Var.l2 == null ? !vja.K0 : vja.K0) {
            ArrayList arrayList = s20Var.m2;
            a87Var = (a87) arrayList.get((arrayList.size() - i) - 1);
        } else {
            a87Var = (a87) s20Var.m2.get(i);
        }
        if (a87Var != null) {
            a87Var.J5(this.e, true);
        }
        f8 f8Var = s20Var.D0() ? new f8(this, t20Var, b) : null;
        aub.h(ctb.h5, s20Var.H0, t20Var);
        boolean D0 = s20Var.D0();
        c0 c0Var = (s20Var.D0() || s20Var.o2 || a87Var.e1() <= 0) ? null : new c0(this, t20Var, a87Var, (byte) 10);
        RadialProgress2 radialProgress2 = t20Var.I;
        ImageView imageView = t20Var.w;
        t20Var.x = a87Var;
        if (t20Var.y != z) {
            t20Var.invalidate();
        }
        t20Var.y = z;
        imageView.setImageResource(D0 ? R.drawable.list_reorder : R.drawable.ic_ab_other);
        imageView.setVisibility((D0 || c0Var != null) ? 0 : 8);
        imageView.setOnClickListener(c0Var);
        imageView.setOnTouchListener(f8Var);
        TLRPC.Document F0 = a87Var.F0();
        TLRPC.PhotoSize x = F0 != null ? vd4.x(F0.thumbs, 90, false, null, false) : null;
        if ((x instanceof TLRPC.TL_photoSize) || (x instanceof TLRPC.TL_photoSizeProgressive)) {
            radialProgress2.i(x, F0, a87Var);
        } else {
            String u0 = a87Var.u0(true);
            if (TextUtils.isEmpty(u0)) {
                radialProgress2.i(null, null, null);
            } else {
                radialProgress2.h(u0);
            }
        }
        t20Var.requestLayout();
        t20Var.b(false, false);
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        Activity activity = this.c;
        if (i != 1) {
            return new db9(new t20(MediaController.z().D0 == null ? 0 : 1, this.n.H0, activity));
        }
        u72 u72Var = new u72(activity, (byte) 3);
        u72Var.setTag(-33024);
        return new db9(u72Var);
    }
}
