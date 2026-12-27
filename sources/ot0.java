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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ot0 extends qne {
    public final /* synthetic */ byte c0;
    public Object d0;
    public final /* synthetic */ FrameLayout e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ot0(FrameLayout frameLayout, Context context, bqd bqdVar, Object obj, byte b) {
        super(context, bqdVar);
        this.c0 = b;
        this.e0 = frameLayout;
        this.d0 = obj;
    }

    @Override // qne
    public final void A(int i) {
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                uxa uxaVar = (uxa) frameLayout;
                String currentLang = uxaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    uxaVar.L.Y0();
                    break;
                }
                break;
            case 1:
                ((vxa) frameLayout).o();
                e eVar = (e) this.d0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).c0();
                    break;
                }
                break;
            default:
                xxa xxaVar = (xxa) this.d0;
                ((yxa) frameLayout).b.f0.get(i, -1);
                xxaVar.d.V0(1.0f);
                break;
        }
    }

    @Override // qne
    public final void d() {
        switch (this.c0) {
            case 1:
                vxa vxaVar = (vxa) this.e0;
                pne pneVar = vxaVar.n;
                if (vxaVar.b() && pneVar != null) {
                    SpannableStringBuilder spannableStringBuilder = vxaVar.O;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(oo6.M0(2131749976, null)));
                        gr2 gr2Var = new gr2(R.drawable.poll_add_plus, 0);
                        gr2Var.K = 0.8f;
                        spannableStringBuilder.setSpan(gr2Var, 0, 1, 33);
                        vxaVar.O = spannableStringBuilder;
                    }
                    pneVar.a(-1, spannableStringBuilder);
                    break;
                }
                break;
        }
    }

    @Override // qne
    public final boolean f(MotionEvent motionEvent) {
        boolean z;
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                z = ((uxa) frameLayout).L.r1;
                break;
            case 1:
                z = ((vxa) frameLayout).h();
                break;
            default:
                return super.f(motionEvent);
        }
        return !z;
    }

    @Override // qne
    public final void v(boolean z) {
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                uxa uxaVar = (uxa) frameLayout;
                String currentLang = uxaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    uxaVar.L.Y0();
                    break;
                }
                break;
            case 1:
                vxa vxaVar = (vxa) frameLayout;
                vxaVar.o();
                e eVar = (e) this.d0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).c0();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                vxaVar.s();
                break;
            default:
                xxa xxaVar = (xxa) this.d0;
                xxaVar.d.V0(((yxa) frameLayout).b.getAnimatingIndicatorProgress());
                break;
        }
    }

    @Override // qne
    public final void x(int i) {
        switch (this.c0) {
            case 0:
                uxa uxaVar = (uxa) this.e0;
                String currentLang = uxaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    uxaVar.L.Y0();
                    break;
                }
                break;
        }
    }

    @Override // qne
    public final void y(int i, boolean z) {
        switch (this.c0) {
            case 2:
                xxa xxaVar = (xxa) this.d0;
                int i2 = ((yxa) this.e0).b.f0.get(i, -1);
                t0b t0bVar = xxaVar.d;
                if (i2 > 0) {
                    t0bVar.d1(t0bVar.z1(i2).a, z);
                    break;
                } else {
                    t0bVar.d1(8, z);
                    break;
                }
            default:
                super.y(i, z);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ot0(uxa uxaVar, Context context) {
        super(context, null);
        this.c0 = (byte) 0;
        this.e0 = uxaVar;
    }
}
