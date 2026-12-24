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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class bs0 extends owc {
    public final /* synthetic */ byte W;
    public Object a0;
    public final /* synthetic */ FrameLayout b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bs0(FrameLayout frameLayout, Context context, k0c k0cVar, Object obj, byte b) {
        super(context, k0cVar);
        this.W = b;
        this.b0 = frameLayout;
        this.a0 = obj;
    }

    @Override // owc
    public final void A(int i) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                lra lraVar = (lra) frameLayout;
                String currentLang = lraVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    lraVar.I.Y0();
                    break;
                }
                break;
            case 1:
                ((mra) frameLayout).o();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).V();
                    break;
                }
                break;
            default:
                ora oraVar = (ora) this.a0;
                ((pra) frameLayout).b.c0.get(i, -1);
                oraVar.d.V0(1.0f);
                break;
        }
    }

    @Override // owc
    public final void d() {
        switch (this.W) {
            case 1:
                mra mraVar = (mra) this.b0;
                nwc nwcVar = mraVar.n;
                if (mraVar.b() && nwcVar != null) {
                    SpannableStringBuilder spannableStringBuilder = mraVar.L;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(wi6.M0(2131750010, null)));
                        gp2 gp2Var = new gp2(R.drawable.poll_add_plus, 0);
                        gp2Var.H = 0.8f;
                        spannableStringBuilder.setSpan(gp2Var, 0, 1, 33);
                        mraVar.L = spannableStringBuilder;
                    }
                    nwcVar.a(-1, spannableStringBuilder);
                    break;
                }
                break;
        }
    }

    @Override // owc
    public final boolean g(MotionEvent motionEvent) {
        boolean z;
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                z = ((lra) frameLayout).I.o1;
                break;
            case 1:
                z = ((mra) frameLayout).h();
                break;
            default:
                return super.g(motionEvent);
        }
        return !z;
    }

    @Override // owc
    public final void w(boolean z) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                lra lraVar = (lra) frameLayout;
                String currentLang = lraVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    lraVar.I.Y0();
                    break;
                }
                break;
            case 1:
                mra mraVar = (mra) frameLayout;
                mraVar.o();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).V();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                mraVar.s();
                break;
            default:
                ora oraVar = (ora) this.a0;
                oraVar.d.V0(((pra) frameLayout).b.getAnimatingIndicatorProgress());
                break;
        }
    }

    @Override // owc
    public final void y(int i) {
        switch (this.W) {
            case 0:
                lra lraVar = (lra) this.b0;
                String currentLang = lraVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    lraVar.I.Y0();
                    break;
                }
                break;
        }
    }

    @Override // owc
    public final void z(int i, boolean z) {
        switch (this.W) {
            case 2:
                ora oraVar = (ora) this.a0;
                int i2 = ((pra) this.b0).b.c0.get(i, -1);
                kua kuaVar = oraVar.d;
                if (i2 > 0) {
                    kuaVar.d1(kuaVar.z1(i2).a, z);
                    break;
                } else {
                    kuaVar.d1(8, z);
                    break;
                }
            default:
                super.z(i, z);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs0(lra lraVar, Context context) {
        super(context, null);
        this.W = (byte) 0;
        this.b0 = lraVar;
    }
}
