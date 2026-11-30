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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class h20 extends k99 {
    public final Activity c;
    public ArrayList d = new ArrayList();
    public String e;
    public f20 f;
    public boolean h;
    public final /* synthetic */ i20 n;

    public h20(i20 i20Var, Activity activity) {
        this.n = i20Var;
        this.c = activity;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return (this.n.o2 && na9Var.b() == 0) ? false : true;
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
            dp3 dp3Var = Utilities.g;
            f20 f20Var = new f20(this, str, (byte) 0);
            this.f = f20Var;
            dp3Var.d(f20Var, 300L);
        }
    }

    @Override // r99
    public final int b() {
        int size;
        i20 i20Var = this.n;
        boolean z = i20Var.o2;
        if (i20Var.p1) {
            size = this.d.size();
        } else {
            if (i20Var.q2.size() <= 1) {
                return 0;
            }
            size = i20Var.q2.size();
        }
        return size + (z ? 1 : 0);
    }

    @Override // r99
    public final int d(int i) {
        return (this.n.o2 && i == 0) ? 1 : 0;
    }

    @Override // r99
    public final void f() {
        super.f();
        i20 i20Var = this.n;
        View view = i20Var.o1;
        p10 p10Var = i20Var.r1;
        final byte b = 1;
        if ((i20Var.q2.size() > 1) != this.h) {
            boolean z = i20Var.q2.size() > 1;
            this.h = z;
            if (z) {
                p10Var.setVisibility(0);
                p10Var.setTranslationY(gl.q.y);
                p10Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: e20
                    public final /* synthetic */ h20 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = r2;
                        h20 h20Var = this.b;
                        switch (b2) {
                            case 0:
                                h20Var.n.b.invalidate();
                                break;
                            default:
                                h20Var.n.b.invalidate();
                                break;
                        }
                    }
                }).setDuration(420L).setInterpolator(t43.h).start();
            } else {
                p10Var.animate().translationY(gl.q.y).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: e20
                    public final /* synthetic */ h20 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = b;
                        h20 h20Var = this.b;
                        switch (b2) {
                            case 0:
                                h20Var.n.b.invalidate();
                                break;
                            default:
                                h20Var.n.b.invalidate();
                                break;
                        }
                    }
                }).setDuration(420L).setInterpolator(t43.h).withEndAction(new oz(this, (byte) 2)).start();
            }
        }
        int size = i20Var.q2.size();
        k10 k10Var = i20Var.x1;
        if (size > 1) {
            nrb.h(pqb.Ij, i20Var.J0, k10Var);
            view.setVisibility(0);
            p10Var.setPadding(0, p10Var.getPaddingTop(), 0, gl.M(231.0f));
        } else {
            nrb.h(pqb.Ij, i20Var.J0, k10Var);
            view.setVisibility(0);
            p10Var.setPadding(0, p10Var.getPaddingTop(), 0, 0);
        }
        i20Var.u1.setVisibility((i20Var.q1 && i20Var.t1.b() == 0) ? (byte) 0 : (byte) 8);
        i20Var.U0();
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
    
        if (((r0.q2.size() - r11) - 2) >= 0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0043, code lost:
    
        if ((r11 + 1) < r0.q2.size()) goto L24;
     */
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
        y57 y57Var;
        boolean z;
        i20 i20Var = this.n;
        if (i20Var.o2) {
            if (i == 0) {
                return;
            } else {
                i--;
            }
        }
        j20 j20Var = (j20) na9Var.a;
        byte b = 1;
        if (i20Var.p1) {
            y57Var = (y57) this.d.get(i);
        } else if (i20Var.p2 == null ? !kha.K0 : kha.K0) {
            ArrayList arrayList = i20Var.q2;
            y57Var = (y57) arrayList.get((arrayList.size() - i) - 1);
        } else {
            y57Var = (y57) i20Var.q2.get(i);
        }
        if (y57Var != null) {
            y57Var.J5(this.e, true);
        }
        f8 f8Var = i20Var.J0() ? new f8(this, j20Var, b) : null;
        nrb.h(pqb.h5, i20Var.J0, j20Var);
        boolean J0 = i20Var.J0();
        c0 c0Var = (i20Var.J0() || i20Var.s2 || y57Var.e1() <= 0) ? null : new c0(this, j20Var, y57Var, (byte) 10);
        RadialProgress2 radialProgress2 = j20Var.I;
        ImageView imageView = j20Var.w;
        j20Var.x = y57Var;
        if (j20Var.y != z) {
            j20Var.invalidate();
        }
        j20Var.y = z;
        imageView.setImageResource(J0 ? R.drawable.list_reorder : R.drawable.ic_ab_other);
        imageView.setVisibility((J0 || c0Var != null) ? 0 : 8);
        imageView.setOnClickListener(c0Var);
        imageView.setOnTouchListener(f8Var);
        TLRPC.Document F0 = y57Var.F0();
        TLRPC.PhotoSize x = F0 != null ? tc4.x(F0.thumbs, 90, false, null, false) : null;
        if ((x instanceof TLRPC.TL_photoSize) || (x instanceof TLRPC.TL_photoSizeProgressive)) {
            radialProgress2.i(x, F0, y57Var);
        } else {
            String u0 = y57Var.u0(true);
            if (TextUtils.isEmpty(u0)) {
                radialProgress2.i(null, null, null);
            } else {
                radialProgress2.h(u0);
            }
        }
        j20Var.requestLayout();
        j20Var.b(false, false);
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        Activity activity = this.c;
        if (i != 1) {
            return new v89(new j20(MediaController.z().D0 == null ? 0 : 1, this.n.J0, activity));
        }
        z62 z62Var = new z62(activity, (byte) 3);
        z62Var.setTag(-33024);
        return new v89(z62Var);
    }
}
