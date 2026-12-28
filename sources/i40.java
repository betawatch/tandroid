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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class i40 extends jf9 {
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

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return (this.n.n2 && kg9Var.b() == 0) ? false : true;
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
            is3 is3Var = Utilities.g;
            g40 g40Var = new g40(this, str, (byte) 0);
            this.f = g40Var;
            is3Var.c(g40Var, 300L);
        }
    }

    @Override // of9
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

    @Override // of9
    public final int d(int i) {
        return (this.n.n2 && i == 0) ? 1 : 0;
    }

    @Override // of9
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
                }).setDuration(420L).setInterpolator(h63.h).start();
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
                }).setDuration(420L).setInterpolator(h63.h).withEndAction(new qz(this, (byte) 7)).start();
            }
        }
        int size = j40Var.p2.size();
        m30 m30Var = j40Var.w1;
        if (size > 1) {
            cke.h(aje.Aj, j40Var.K0, m30Var);
            view.setVisibility(0);
            r30Var.setPadding(0, r30Var.getPaddingTop(), 0, nm.M(231.0f));
        } else {
            cke.h(aje.Aj, j40Var.K0, m30Var);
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
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg9 kg9Var, int i) {
        xa7 xa7Var;
        boolean z;
        j40 j40Var = this.n;
        if (j40Var.n2) {
            if (i == 0) {
                return;
            } else {
                i--;
            }
        }
        k40 k40Var = (k40) kg9Var.a;
        byte b = 1;
        if (j40Var.o1) {
            xa7Var = (xa7) this.d.get(i);
        } else if (j40Var.o2 == null ? !fna.K0 : fna.K0) {
            ArrayList arrayList = j40Var.p2;
            xa7Var = (xa7) arrayList.get((arrayList.size() - i) - 1);
        } else {
            xa7Var = (xa7) j40Var.p2.get(i);
        }
        if (xa7Var != null) {
            xa7Var.Z5(this.e, true);
        }
        f8 f8Var = j40Var.E0() ? new f8(this, k40Var, b) : null;
        cke.h(aje.b5, j40Var.K0, k40Var);
        boolean E0 = j40Var.E0();
        b0 b0Var = (j40Var.E0() || j40Var.r2 || xa7Var.j1() <= 0) ? null : new b0(this, k40Var, xa7Var, (byte) 10);
        RadialProgress2 radialProgress2 = k40Var.L;
        ImageView imageView = k40Var.w;
        k40Var.x = xa7Var;
        if (k40Var.y != z) {
            k40Var.invalidate();
        }
        k40Var.y = z;
        imageView.setImageResource(E0 ? R.drawable.list_reorder : R.drawable.ic_ab_other);
        imageView.setVisibility((E0 || b0Var != null) ? 0 : 8);
        imageView.setOnClickListener(b0Var);
        imageView.setOnTouchListener(f8Var);
        TLRPC.Document I0 = xa7Var.I0();
        TLRPC.PhotoSize y = I0 != null ? og4.y(I0.thumbs, 90, false, null, false) : null;
        if ((y instanceof TLRPC.TL_photoSize) || (y instanceof TLRPC.TL_photoSizeProgressive)) {
            radialProgress2.h(y, I0, xa7Var);
        } else {
            String v0 = xa7Var.v0(true);
            if (TextUtils.isEmpty(v0)) {
                radialProgress2.h(null, null, null);
            } else {
                radialProgress2.g(v0);
            }
        }
        k40Var.requestLayout();
        k40Var.b(false, false);
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        Activity activity = this.c;
        if (i != 1) {
            return new ue9(new k40(MediaController.x().G0 == null ? 0 : 1, this.n.K0, activity));
        }
        g82 g82Var = new g82(activity, (byte) 3);
        g82Var.setTag(-33024);
        return new ue9(g82Var);
    }
}
