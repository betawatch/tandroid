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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rr0 extends voc {
    public final /* synthetic */ byte W;
    public Object a0;
    public final /* synthetic */ FrameLayout b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rr0(FrameLayout frameLayout, Context context, Object obj, byte b) {
        super(context, null);
        this.W = b;
        this.b0 = frameLayout;
        this.a0 = obj;
    }

    @Override // voc
    public final void b() {
        switch (this.W) {
            case 1:
                qla qlaVar = (qla) this.b0;
                uoc uocVar = qlaVar.n;
                if (qlaVar.b() && uocVar != null) {
                    SpannableStringBuilder spannableStringBuilder = qlaVar.K;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(of6.M0(2131750049, null)));
                        mo2 mo2Var = new mo2(R.drawable.poll_add_plus, 0);
                        mo2Var.H = 0.8f;
                        spannableStringBuilder.setSpan(mo2Var, 0, 1, 33);
                        qlaVar.K = spannableStringBuilder;
                    }
                    uocVar.a(-1, spannableStringBuilder);
                    break;
                }
                break;
        }
    }

    @Override // voc
    public final boolean c(MotionEvent motionEvent) {
        boolean z;
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                z = ((pla) frameLayout).H.F1;
                break;
            case 1:
                z = ((qla) frameLayout).g();
                break;
            default:
                return super.c(motionEvent);
        }
        return !z;
    }

    @Override // voc
    public final void v(boolean z) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                pla plaVar = (pla) frameLayout;
                String currentLang = plaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    plaVar.H.S0();
                    break;
                }
                break;
            case 1:
                qla qlaVar = (qla) frameLayout;
                qlaVar.l();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                qlaVar.p();
                break;
            default:
                sla slaVar = (sla) this.a0;
                slaVar.d.P0(((tla) frameLayout).b.getAnimatingIndicatorProgress());
                break;
        }
    }

    @Override // voc
    public final void x(int i) {
        switch (this.W) {
            case 0:
                pla plaVar = (pla) this.b0;
                String currentLang = plaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    plaVar.H.S0();
                    break;
                }
                break;
        }
    }

    @Override // voc
    public final void y(int i, boolean z) {
        switch (this.W) {
            case 2:
                sla slaVar = (sla) this.a0;
                int i2 = ((tla) this.b0).b.c0.get(i, -1);
                toa toaVar = slaVar.d;
                if (i2 > 0) {
                    toaVar.X0(toaVar.t1(i2).a, z);
                    break;
                } else {
                    toaVar.X0(8, z);
                    break;
                }
            default:
                super.y(i, z);
                break;
        }
    }

    @Override // voc
    public final void z(int i) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                pla plaVar = (pla) frameLayout;
                String currentLang = plaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    plaVar.H.S0();
                    break;
                }
                break;
            case 1:
                ((qla) frameLayout).l();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    break;
                }
                break;
            default:
                sla slaVar = (sla) this.a0;
                ((tla) frameLayout).b.c0.get(i, -1);
                slaVar.d.P0(1.0f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rr0(pla plaVar, Context context) {
        super(context, null);
        this.W = (byte) 0;
        this.b0 = plaVar;
    }
}
