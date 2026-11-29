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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ur0 extends xlc {
    public final /* synthetic */ byte W;
    public Object a0;
    public final /* synthetic */ FrameLayout b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ur0(FrameLayout frameLayout, Context context, Object obj, byte b) {
        super(context, null);
        this.W = b;
        this.b0 = frameLayout;
        this.a0 = obj;
    }

    @Override // xlc
    public final void A(int i, boolean z) {
        switch (this.W) {
            case 2:
                zia ziaVar = (zia) this.a0;
                int i2 = ((aja) this.b0).b.c0.get(i, -1);
                zla zlaVar = ziaVar.d;
                if (i2 > 0) {
                    zlaVar.X0(zlaVar.t1(i2).a, z);
                    break;
                } else {
                    zlaVar.X0(8, z);
                    break;
                }
            default:
                super.A(i, z);
                break;
        }
    }

    @Override // xlc
    public final void B(int i) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                wia wiaVar = (wia) frameLayout;
                String currentLang = wiaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    wiaVar.H.S0();
                    break;
                }
                break;
            case 1:
                ((xia) frameLayout).l();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).V();
                    break;
                }
                break;
            default:
                zia ziaVar = (zia) this.a0;
                ((aja) frameLayout).b.c0.get(i, -1);
                ziaVar.d.P0(1.0f);
                break;
        }
    }

    @Override // xlc
    public final void b() {
        switch (this.W) {
            case 1:
                xia xiaVar = (xia) this.b0;
                wlc wlcVar = xiaVar.n;
                if (xiaVar.b() && wlcVar != null) {
                    SpannableStringBuilder spannableStringBuilder = xiaVar.K;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(nd6.M0(2131750025, null)));
                        do2 do2Var = new do2(R.drawable.poll_add_plus, 0);
                        do2Var.H = 0.8f;
                        spannableStringBuilder.setSpan(do2Var, 0, 1, 33);
                        xiaVar.K = spannableStringBuilder;
                    }
                    wlcVar.a(-1, spannableStringBuilder);
                    break;
                }
                break;
        }
    }

    @Override // xlc
    public final boolean c(MotionEvent motionEvent) {
        boolean z;
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                z = ((wia) frameLayout).H.F1;
                break;
            case 1:
                z = ((xia) frameLayout).g();
                break;
            default:
                return super.c(motionEvent);
        }
        return !z;
    }

    @Override // xlc
    public final void x(boolean z) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                wia wiaVar = (wia) frameLayout;
                String currentLang = wiaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    wiaVar.H.S0();
                    break;
                }
                break;
            case 1:
                xia xiaVar = (xia) frameLayout;
                xiaVar.l();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).V();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                xiaVar.p();
                break;
            default:
                zia ziaVar = (zia) this.a0;
                ziaVar.d.P0(((aja) frameLayout).b.getAnimatingIndicatorProgress());
                break;
        }
    }

    @Override // xlc
    public final void z(int i) {
        switch (this.W) {
            case 0:
                wia wiaVar = (wia) this.b0;
                String currentLang = wiaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    wiaVar.H.S0();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ur0(wia wiaVar, Context context) {
        super(context, null);
        this.W = (byte) 0;
        this.b0 = wiaVar;
    }
}
