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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hs0 extends urf {
    public final /* synthetic */ byte c0;
    public Object d0;
    public final /* synthetic */ FrameLayout e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hs0(FrameLayout frameLayout, Context context, wue wueVar, Object obj, byte b) {
        super(context, wueVar);
        this.c0 = b;
        this.e0 = frameLayout;
        this.d0 = obj;
    }

    @Override // urf
    public final void b() {
        switch (this.c0) {
            case 1:
                sja sjaVar = (sja) this.e0;
                trf trfVar = sjaVar.n;
                if (sjaVar.b() && trfVar != null) {
                    SpannableStringBuilder spannableStringBuilder = sjaVar.O;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(rf6.M0(2131749976, null)));
                        fn2 fn2Var = new fn2(R.drawable.poll_add_plus, 0);
                        fn2Var.K = 0.8f;
                        spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
                        sjaVar.O = spannableStringBuilder;
                    }
                    trfVar.a(-1, spannableStringBuilder);
                    break;
                }
                break;
        }
    }

    @Override // urf
    public final boolean c(MotionEvent motionEvent) {
        boolean z;
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                z = ((rja) frameLayout).L.r1;
                break;
            case 1:
                z = ((sja) frameLayout).h();
                break;
            default:
                return super.c(motionEvent);
        }
        return !z;
    }

    @Override // urf
    public final void u(boolean z) {
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                rja rjaVar = (rja) frameLayout;
                String currentLang = rjaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    rjaVar.L.Z0();
                    break;
                }
                break;
            case 1:
                sja sjaVar = (sja) frameLayout;
                sjaVar.o();
                e eVar = (e) this.d0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).g0();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                sjaVar.s();
                break;
            default:
                sca scaVar = (sca) this.d0;
                ((tla) scaVar.e).W0(((uja) frameLayout).b.getAnimatingIndicatorProgress());
                break;
        }
    }

    @Override // urf
    public final void w(int i) {
        switch (this.c0) {
            case 0:
                rja rjaVar = (rja) this.e0;
                String currentLang = rjaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    rjaVar.L.Z0();
                    break;
                }
                break;
        }
    }

    @Override // urf
    public final void x(int i, boolean z) {
        switch (this.c0) {
            case 2:
                sca scaVar = (sca) this.d0;
                int i2 = ((uja) this.e0).b.f0.get(i, -1);
                tla tlaVar = (tla) scaVar.e;
                if (i2 > 0) {
                    tlaVar.e1(tlaVar.A1(i2).a, z);
                    break;
                } else {
                    tlaVar.e1(8, z);
                    break;
                }
            default:
                super.x(i, z);
                break;
        }
    }

    @Override // urf
    public final void y(int i) {
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                rja rjaVar = (rja) frameLayout;
                String currentLang = rjaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    rjaVar.L.Z0();
                    break;
                }
                break;
            case 1:
                ((sja) frameLayout).o();
                e eVar = (e) this.d0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).g0();
                    break;
                }
                break;
            default:
                sca scaVar = (sca) this.d0;
                ((uja) frameLayout).b.f0.get(i, -1);
                ((tla) scaVar.e).W0(1.0f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs0(rja rjaVar, Context context) {
        super(context, null);
        this.c0 = (byte) 0;
        this.e0 = rjaVar;
    }
}
