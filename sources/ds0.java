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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ds0 extends vsc {
    public final /* synthetic */ byte W;
    public Object a0;
    public final /* synthetic */ FrameLayout b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ds0(FrameLayout frameLayout, Context context, rxb rxbVar, Object obj, byte b) {
        super(context, rxbVar);
        this.W = b;
        this.b0 = frameLayout;
        this.a0 = obj;
    }

    @Override // vsc
    public final void A(int i) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                hpa hpaVar = (hpa) frameLayout;
                String currentLang = hpaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    hpaVar.H.W0();
                    break;
                }
                break;
            case 1:
                ((ipa) frameLayout).o();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    break;
                }
                break;
            default:
                lpa lpaVar = (lpa) this.a0;
                ((mpa) frameLayout).b.c0.get(i, -1);
                lpaVar.d.T0(1.0f);
                break;
        }
    }

    @Override // vsc
    public final void c() {
        switch (this.W) {
            case 1:
                ipa ipaVar = (ipa) this.b0;
                usc uscVar = ipaVar.n;
                if (ipaVar.b() && uscVar != null) {
                    SpannableStringBuilder spannableStringBuilder = ipaVar.L;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(fi6.M0(2131750047, null)));
                        ip2 ip2Var = new ip2(R.drawable.poll_add_plus, 0);
                        ip2Var.H = 0.8f;
                        spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
                        ipaVar.L = spannableStringBuilder;
                    }
                    uscVar.a(-1, spannableStringBuilder);
                    break;
                }
                break;
        }
    }

    @Override // vsc
    public final boolean d(MotionEvent motionEvent) {
        boolean z;
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                z = ((hpa) frameLayout).H.F1;
                break;
            case 1:
                z = ((ipa) frameLayout).h();
                break;
            default:
                return super.d(motionEvent);
        }
        return !z;
    }

    @Override // vsc
    public final void w(boolean z) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                hpa hpaVar = (hpa) frameLayout;
                String currentLang = hpaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    hpaVar.H.W0();
                    break;
                }
                break;
            case 1:
                ipa ipaVar = (ipa) frameLayout;
                ipaVar.o();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                ipaVar.s();
                break;
            default:
                lpa lpaVar = (lpa) this.a0;
                lpaVar.d.T0(((mpa) frameLayout).b.getAnimatingIndicatorProgress());
                break;
        }
    }

    @Override // vsc
    public final void y(int i) {
        switch (this.W) {
            case 0:
                hpa hpaVar = (hpa) this.b0;
                String currentLang = hpaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    hpaVar.H.W0();
                    break;
                }
                break;
        }
    }

    @Override // vsc
    public final void z(int i, boolean z) {
        switch (this.W) {
            case 2:
                lpa lpaVar = (lpa) this.a0;
                int i2 = ((mpa) this.b0).b.c0.get(i, -1);
                nsa nsaVar = lpaVar.d;
                if (i2 > 0) {
                    nsaVar.b1(nsaVar.y1(i2).a, z);
                    break;
                } else {
                    nsaVar.b1(8, z);
                    break;
                }
            default:
                super.z(i, z);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ds0(hpa hpaVar, Context context) {
        super(context, null);
        this.W = (byte) 0;
        this.b0 = hpaVar;
    }
}
