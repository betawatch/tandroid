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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class fr0 extends xnc {
    public final /* synthetic */ byte W;
    public Object a0;
    public final /* synthetic */ FrameLayout b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fr0(FrameLayout frameLayout, Context context, Object obj, byte b) {
        super(context, null);
        this.W = b;
        this.b0 = frameLayout;
        this.a0 = obj;
    }

    @Override // xnc
    public final void A(int i) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                ala alaVar = (ala) frameLayout;
                String currentLang = alaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    alaVar.H.S0();
                    break;
                }
                break;
            case 1:
                ((bla) frameLayout).l();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).V();
                    break;
                }
                break;
            default:
                ela elaVar = (ela) this.a0;
                ((fla) frameLayout).b.c0.get(i, -1);
                elaVar.d.P0(1.0f);
                break;
        }
    }

    @Override // xnc
    public final void b() {
        switch (this.W) {
            case 1:
                bla blaVar = (bla) this.b0;
                wnc wncVar = blaVar.n;
                if (blaVar.b() && wncVar != null) {
                    SpannableStringBuilder spannableStringBuilder = blaVar.K;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(ve6.M0(2131750049, null)));
                        zn2 zn2Var = new zn2(R.drawable.poll_add_plus, 0);
                        zn2Var.H = 0.8f;
                        spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
                        blaVar.K = spannableStringBuilder;
                    }
                    wncVar.a(-1, spannableStringBuilder);
                    break;
                }
                break;
        }
    }

    @Override // xnc
    public final boolean c(MotionEvent motionEvent) {
        boolean z;
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                z = ((ala) frameLayout).H.F1;
                break;
            case 1:
                z = ((bla) frameLayout).g();
                break;
            default:
                return super.c(motionEvent);
        }
        return !z;
    }

    @Override // xnc
    public final void v(boolean z) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                ala alaVar = (ala) frameLayout;
                String currentLang = alaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    alaVar.H.S0();
                    break;
                }
                break;
            case 1:
                bla blaVar = (bla) frameLayout;
                blaVar.l();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).V();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                blaVar.p();
                break;
            default:
                ela elaVar = (ela) this.a0;
                elaVar.d.P0(((fla) frameLayout).b.getAnimatingIndicatorProgress());
                break;
        }
    }

    @Override // xnc
    public final void y(int i) {
        switch (this.W) {
            case 0:
                ala alaVar = (ala) this.b0;
                String currentLang = alaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    alaVar.H.S0();
                    break;
                }
                break;
        }
    }

    @Override // xnc
    public final void z(int i, boolean z) {
        switch (this.W) {
            case 2:
                ela elaVar = (ela) this.a0;
                int i2 = ((fla) this.b0).b.c0.get(i, -1);
                eoa eoaVar = elaVar.d;
                if (i2 > 0) {
                    eoaVar.X0(eoaVar.t1(i2).a, z);
                    break;
                } else {
                    eoaVar.X0(8, z);
                    break;
                }
            default:
                super.z(i, z);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fr0(ala alaVar, Context context) {
        super(context, null);
        this.W = (byte) 0;
        this.b0 = alaVar;
    }
}
