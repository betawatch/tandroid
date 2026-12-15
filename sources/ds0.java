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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ds0 extends ftc {
    public final /* synthetic */ byte W;
    public Object a0;
    public final /* synthetic */ FrameLayout b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ds0(FrameLayout frameLayout, Context context, ayb aybVar, Object obj, byte b) {
        super(context, aybVar);
        this.W = b;
        this.b0 = frameLayout;
        this.a0 = obj;
    }

    @Override // ftc
    public final void A(int i) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                lpa lpaVar = (lpa) frameLayout;
                String currentLang = lpaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    lpaVar.H.W0();
                    break;
                }
                break;
            case 1:
                ((mpa) frameLayout).o();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    break;
                }
                break;
            default:
                ppa ppaVar = (ppa) this.a0;
                ((qpa) frameLayout).b.c0.get(i, -1);
                ppaVar.d.T0(1.0f);
                break;
        }
    }

    @Override // ftc
    public final void c() {
        switch (this.W) {
            case 1:
                mpa mpaVar = (mpa) this.b0;
                etc etcVar = mpaVar.n;
                if (mpaVar.b() && etcVar != null) {
                    SpannableStringBuilder spannableStringBuilder = mpaVar.L;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(ii6.M0(2131750047, null)));
                        ip2 ip2Var = new ip2(R.drawable.poll_add_plus, 0);
                        ip2Var.H = 0.8f;
                        spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
                        mpaVar.L = spannableStringBuilder;
                    }
                    etcVar.a(-1, spannableStringBuilder);
                    break;
                }
                break;
        }
    }

    @Override // ftc
    public final boolean d(MotionEvent motionEvent) {
        boolean z;
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                z = ((lpa) frameLayout).H.F1;
                break;
            case 1:
                z = ((mpa) frameLayout).h();
                break;
            default:
                return super.d(motionEvent);
        }
        return !z;
    }

    @Override // ftc
    public final void w(boolean z) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                lpa lpaVar = (lpa) frameLayout;
                String currentLang = lpaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    lpaVar.H.W0();
                    break;
                }
                break;
            case 1:
                mpa mpaVar = (mpa) frameLayout;
                mpaVar.o();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                mpaVar.s();
                break;
            default:
                ppa ppaVar = (ppa) this.a0;
                ppaVar.d.T0(((qpa) frameLayout).b.getAnimatingIndicatorProgress());
                break;
        }
    }

    @Override // ftc
    public final void y(int i) {
        switch (this.W) {
            case 0:
                lpa lpaVar = (lpa) this.b0;
                String currentLang = lpaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    lpaVar.H.W0();
                    break;
                }
                break;
        }
    }

    @Override // ftc
    public final void z(int i, boolean z) {
        switch (this.W) {
            case 2:
                ppa ppaVar = (ppa) this.a0;
                int i2 = ((qpa) this.b0).b.c0.get(i, -1);
                rsa rsaVar = ppaVar.d;
                if (i2 > 0) {
                    rsaVar.b1(rsaVar.y1(i2).a, z);
                    break;
                } else {
                    rsaVar.b1(8, z);
                    break;
                }
            default:
                super.z(i, z);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ds0(lpa lpaVar, Context context) {
        super(context, null);
        this.W = (byte) 0;
        this.b0 = lpaVar;
    }
}
