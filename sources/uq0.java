// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class uq0 extends umc {
    public final /* synthetic */ byte W;
    public Object a0;
    public final /* synthetic */ FrameLayout b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uq0(FrameLayout frameLayout, Context context, Object obj, byte b) {
        super(context, null);
        this.W = b;
        this.b0 = frameLayout;
        this.a0 = obj;
    }

    @Override // umc
    public final void A(int i, boolean z) {
        switch (this.W) {
            case 2:
                yja yjaVar = (yja) this.a0;
                int i2 = ((zja) this.b0).b.c0.get(i, -1);
                yma ymaVar = yjaVar.d;
                if (i2 > 0) {
                    ymaVar.X0(ymaVar.t1(i2).a, z);
                    break;
                } else {
                    ymaVar.X0(8, z);
                    break;
                }
            default:
                super.A(i, z);
                break;
        }
    }

    @Override // umc
    public final void B(int i) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                vja vjaVar = (vja) frameLayout;
                String currentLang = vjaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    vjaVar.H.S0();
                    break;
                }
                break;
            case 1:
                ((wja) frameLayout).l();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).U();
                    break;
                }
                break;
            default:
                yja yjaVar = (yja) this.a0;
                ((zja) frameLayout).b.c0.get(i, -1);
                yjaVar.d.P0(1.0f);
                break;
        }
    }

    @Override // umc
    public final void b() {
        switch (this.W) {
            case 1:
                wja wjaVar = (wja) this.b0;
                tmc tmcVar = wjaVar.n;
                if (wjaVar.b() && tmcVar != null) {
                    SpannableStringBuilder spannableStringBuilder = wjaVar.K;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(xd6.M0(2131750049, null)));
                        gn2 gn2Var = new gn2(R.drawable.poll_add_plus, 0);
                        gn2Var.H = 0.8f;
                        spannableStringBuilder.setSpan(gn2Var, 0, 1, 33);
                        wjaVar.K = spannableStringBuilder;
                    }
                    tmcVar.a(-1, spannableStringBuilder);
                    break;
                }
                break;
        }
    }

    @Override // umc
    public final boolean c(MotionEvent motionEvent) {
        boolean z;
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                z = ((vja) frameLayout).H.F1;
                break;
            case 1:
                z = ((wja) frameLayout).g();
                break;
            default:
                return super.c(motionEvent);
        }
        return !z;
    }

    @Override // umc
    public final void x(boolean z) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                vja vjaVar = (vja) frameLayout;
                String currentLang = vjaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    vjaVar.H.S0();
                    break;
                }
                break;
            case 1:
                wja wjaVar = (wja) frameLayout;
                wjaVar.l();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).U();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                wjaVar.p();
                break;
            default:
                yja yjaVar = (yja) this.a0;
                yjaVar.d.P0(((zja) frameLayout).b.getAnimatingIndicatorProgress());
                break;
        }
    }

    @Override // umc
    public final void z(int i) {
        switch (this.W) {
            case 0:
                vja vjaVar = (vja) this.b0;
                String currentLang = vjaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    vjaVar.H.S0();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uq0(vja vjaVar, Context context) {
        super(context, null);
        this.W = (byte) 0;
        this.b0 = vjaVar;
    }
}
