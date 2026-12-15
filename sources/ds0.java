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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ds0 extends dtc {
    public final /* synthetic */ byte W;
    public Object a0;
    public final /* synthetic */ FrameLayout b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ds0(FrameLayout frameLayout, Context context, yxb yxbVar, Object obj, byte b) {
        super(context, yxbVar);
        this.W = b;
        this.b0 = frameLayout;
        this.a0 = obj;
    }

    @Override // dtc
    public final void A(int i) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                kpa kpaVar = (kpa) frameLayout;
                String currentLang = kpaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    kpaVar.H.W0();
                    break;
                }
                break;
            case 1:
                ((lpa) frameLayout).o();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    break;
                }
                break;
            default:
                opa opaVar = (opa) this.a0;
                ((ppa) frameLayout).b.c0.get(i, -1);
                opaVar.d.T0(1.0f);
                break;
        }
    }

    @Override // dtc
    public final void c() {
        switch (this.W) {
            case 1:
                lpa lpaVar = (lpa) this.b0;
                ctc ctcVar = lpaVar.n;
                if (lpaVar.b() && ctcVar != null) {
                    SpannableStringBuilder spannableStringBuilder = lpaVar.L;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(hi6.M0(2131750047, null)));
                        ip2 ip2Var = new ip2(R.drawable.poll_add_plus, 0);
                        ip2Var.H = 0.8f;
                        spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
                        lpaVar.L = spannableStringBuilder;
                    }
                    ctcVar.a(-1, spannableStringBuilder);
                    break;
                }
                break;
        }
    }

    @Override // dtc
    public final boolean d(MotionEvent motionEvent) {
        boolean z;
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                z = ((kpa) frameLayout).H.F1;
                break;
            case 1:
                z = ((lpa) frameLayout).h();
                break;
            default:
                return super.d(motionEvent);
        }
        return !z;
    }

    @Override // dtc
    public final void w(boolean z) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                kpa kpaVar = (kpa) frameLayout;
                String currentLang = kpaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    kpaVar.H.W0();
                    break;
                }
                break;
            case 1:
                lpa lpaVar = (lpa) frameLayout;
                lpaVar.o();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                lpaVar.s();
                break;
            default:
                opa opaVar = (opa) this.a0;
                opaVar.d.T0(((ppa) frameLayout).b.getAnimatingIndicatorProgress());
                break;
        }
    }

    @Override // dtc
    public final void y(int i) {
        switch (this.W) {
            case 0:
                kpa kpaVar = (kpa) this.b0;
                String currentLang = kpaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    kpaVar.H.W0();
                    break;
                }
                break;
        }
    }

    @Override // dtc
    public final void z(int i, boolean z) {
        switch (this.W) {
            case 2:
                opa opaVar = (opa) this.a0;
                int i2 = ((ppa) this.b0).b.c0.get(i, -1);
                qsa qsaVar = opaVar.d;
                if (i2 > 0) {
                    qsaVar.b1(qsaVar.y1(i2).a, z);
                    break;
                } else {
                    qsaVar.b1(8, z);
                    break;
                }
            default:
                super.z(i, z);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ds0(kpa kpaVar, Context context) {
        super(context, null);
        this.W = (byte) 0;
        this.b0 = kpaVar;
    }
}
