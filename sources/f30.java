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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class f30 extends sd9 {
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

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return (this.n.k2 && ue9Var.b() == 0) ? false : true;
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

    @Override // yd9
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

    @Override // yd9
    public final int d(int i) {
        return (this.n.k2 && i == 0) ? 1 : 0;
    }

    @Override // yd9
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
                }).setDuration(420L).setInterpolator(j63.h).start();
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
                }).setDuration(420L).setInterpolator(j63.h).withEndAction(new f00(this, (byte) 4)).start();
            }
        }
        int size = g30Var.m2.size();
        j20 j20Var = g30Var.t1;
        if (size > 1) {
            jwb.h(lvb.Ij, g30Var.H0, j20Var);
            view.setVisibility(0);
            o20Var.setPadding(0, o20Var.getPaddingTop(), 0, pl.M(231.0f));
        } else {
            jwb.h(lvb.Ij, g30Var.H0, j20Var);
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
    @Override // yd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ue9 ue9Var, int i) {
        e97 e97Var;
        boolean z;
        g30 g30Var = this.n;
        if (g30Var.k2) {
            if (i == 0) {
                return;
            } else {
                i--;
            }
        }
        h30 h30Var = (h30) ue9Var.a;
        byte b = 1;
        if (g30Var.l1) {
            e97Var = (e97) this.d.get(i);
        } else if (g30Var.l2 == null ? !tla.J0 : tla.J0) {
            ArrayList arrayList = g30Var.m2;
            e97Var = (e97) arrayList.get((arrayList.size() - i) - 1);
        } else {
            e97Var = (e97) g30Var.m2.get(i);
        }
        if (e97Var != null) {
            e97Var.L5(this.e, true);
        }
        g8 g8Var = g30Var.D0() ? new g8(this, h30Var, b) : null;
        jwb.h(lvb.h5, g30Var.H0, h30Var);
        boolean D0 = g30Var.D0();
        c0 c0Var = (g30Var.D0() || g30Var.o2 || e97Var.f1() <= 0) ? null : new c0(this, h30Var, e97Var, (byte) 10);
        RadialProgress2 radialProgress2 = h30Var.I;
        ImageView imageView = h30Var.w;
        h30Var.x = e97Var;
        if (h30Var.y != z) {
            h30Var.invalidate();
        }
        h30Var.y = z;
        imageView.setImageResource(D0 ? R.drawable.list_reorder : R.drawable.ic_ab_other);
        imageView.setVisibility((D0 || c0Var != null) ? 0 : 8);
        imageView.setOnClickListener(c0Var);
        imageView.setOnTouchListener(g8Var);
        TLRPC.Document F0 = e97Var.F0();
        TLRPC.PhotoSize x = F0 != null ? ze4.x(F0.thumbs, 90, false, null, false) : null;
        if ((x instanceof TLRPC.TL_photoSize) || (x instanceof TLRPC.TL_photoSizeProgressive)) {
            radialProgress2.i(x, F0, e97Var);
        } else {
            String u0 = e97Var.u0(true);
            if (TextUtils.isEmpty(u0)) {
                radialProgress2.i(null, null, null);
            } else {
                radialProgress2.h(u0);
            }
        }
        h30Var.requestLayout();
        h30Var.b(false, false);
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        Activity activity = this.c;
        if (i != 1) {
            return new dd9(new h30(MediaController.z().D0 == null ? 0 : 1, this.n.H0, activity));
        }
        h82 h82Var = new h82(activity, (byte) 3);
        h82Var.setTag(-33024);
        return new dd9(h82Var);
    }
}
