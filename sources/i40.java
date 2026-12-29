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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class i40 extends bh9 {
    public final Activity c;
    public ArrayList d = new ArrayList();
    public String e;
    public g40 f;
    public boolean h;
    public final /* synthetic */ j40 n;

    public i40(j40 j40Var, Activity activity) {
        this.n = j40Var;
        this.c = activity;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return (this.n.n2 && ci9Var.b() == 0) ? false : true;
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
            js3 js3Var = Utilities.g;
            g40 g40Var = new g40(this, str, (byte) 0);
            this.f = g40Var;
            js3Var.c(g40Var, 300L);
        }
    }

    @Override // gh9
    public final int b() {
        int size;
        j40 j40Var = this.n;
        boolean z = j40Var.n2;
        if (j40Var.o1) {
            size = this.d.size();
        } else {
            if (j40Var.p2.size() <= 1) {
                return 0;
            }
            size = j40Var.p2.size();
        }
        return size + (z ? 1 : 0);
    }

    @Override // gh9
    public final int d(int i) {
        return (this.n.n2 && i == 0) ? 1 : 0;
    }

    @Override // gh9
    public final void f() {
        super.f();
        j40 j40Var = this.n;
        View view = j40Var.n1;
        r30 r30Var = j40Var.q1;
        final byte b = 1;
        if ((j40Var.p2.size() > 1) != this.h) {
            boolean z = j40Var.p2.size() > 1;
            this.h = z;
            if (z) {
                r30Var.setVisibility(0);
                r30Var.setTranslationY(nm.q.y);
                r30Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: f40
                    public final /* synthetic */ i40 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = r2;
                        i40 i40Var = this.b;
                        switch (b2) {
                            case 0:
                                i40Var.n.b.invalidate();
                                break;
                            default:
                                i40Var.n.b.invalidate();
                                break;
                        }
                    }
                }).setDuration(420L).setInterpolator(i63.h).start();
            } else {
                r30Var.animate().translationY(nm.q.y).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: f40
                    public final /* synthetic */ i40 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = b;
                        i40 i40Var = this.b;
                        switch (b2) {
                            case 0:
                                i40Var.n.b.invalidate();
                                break;
                            default:
                                i40Var.n.b.invalidate();
                                break;
                        }
                    }
                }).setDuration(420L).setInterpolator(i63.h).withEndAction(new qz(this, (byte) 7)).start();
            }
        }
        int size = j40Var.p2.size();
        m30 m30Var = j40Var.w1;
        if (size > 1) {
            ane.h(yle.Aj, j40Var.K0, m30Var);
            view.setVisibility(0);
            r30Var.setPadding(0, r30Var.getPaddingTop(), 0, nm.M(231.0f));
        } else {
            ane.h(yle.Aj, j40Var.K0, m30Var);
            view.setVisibility(0);
            r30Var.setPadding(0, r30Var.getPaddingTop(), 0, 0);
        }
        j40Var.t1.setVisibility((j40Var.p1 && j40Var.s1.b() == 0) ? (byte) 0 : (byte) 8);
        j40Var.P0();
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
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        dc7 dc7Var;
        boolean z;
        j40 j40Var = this.n;
        if (j40Var.n2) {
            if (i == 0) {
                return;
            } else {
                i--;
            }
        }
        k40 k40Var = (k40) ci9Var.a;
        byte b = 1;
        if (j40Var.o1) {
            dc7Var = (dc7) this.d.get(i);
        } else if (j40Var.o2 == null ? !apa.K0 : apa.K0) {
            ArrayList arrayList = j40Var.p2;
            dc7Var = (dc7) arrayList.get((arrayList.size() - i) - 1);
        } else {
            dc7Var = (dc7) j40Var.p2.get(i);
        }
        if (dc7Var != null) {
            dc7Var.a6(this.e, true);
        }
        f8 f8Var = j40Var.E0() ? new f8(this, k40Var, b) : null;
        ane.h(yle.b5, j40Var.K0, k40Var);
        boolean E0 = j40Var.E0();
        b0 b0Var = (j40Var.E0() || j40Var.r2 || dc7Var.j1() <= 0) ? null : new b0(this, k40Var, dc7Var, (byte) 10);
        RadialProgress2 radialProgress2 = k40Var.L;
        ImageView imageView = k40Var.w;
        k40Var.x = dc7Var;
        if (k40Var.y != z) {
            k40Var.invalidate();
        }
        k40Var.y = z;
        imageView.setImageResource(E0 ? R.drawable.list_reorder : R.drawable.ic_ab_other);
        imageView.setVisibility((E0 || b0Var != null) ? 0 : 8);
        imageView.setOnClickListener(b0Var);
        imageView.setOnTouchListener(f8Var);
        TLRPC.Document I0 = dc7Var.I0();
        TLRPC.PhotoSize y = I0 != null ? pg4.y(I0.thumbs, 90, false, null, false) : null;
        if ((y instanceof TLRPC.TL_photoSize) || (y instanceof TLRPC.TL_photoSizeProgressive)) {
            radialProgress2.h(y, I0, dc7Var);
        } else {
            String v0 = dc7Var.v0(true);
            if (TextUtils.isEmpty(v0)) {
                radialProgress2.h(null, null, null);
            } else {
                radialProgress2.g(v0);
            }
        }
        k40Var.requestLayout();
        k40Var.b(false, false);
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        Activity activity = this.c;
        if (i != 1) {
            return new mg9(new k40(MediaController.x().G0 == null ? 0 : 1, this.n.K0, activity));
        }
        h82 h82Var = new h82(activity, (byte) 3);
        h82Var.setTag(-33024);
        return new mg9(h82Var);
    }
}
