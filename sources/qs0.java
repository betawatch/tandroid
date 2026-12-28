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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qs0 extends tff {
    public final /* synthetic */ byte c0;
    public Object d0;
    public final /* synthetic */ FrameLayout e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qs0(FrameLayout frameLayout, Context context, wie wieVar, Object obj, byte b) {
        super(context, wieVar);
        this.c0 = b;
        this.e0 = frameLayout;
        this.d0 = obj;
    }

    @Override // tff
    public final void A(int i) {
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                koa koaVar = (koa) frameLayout;
                String currentLang = koaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    koaVar.L.Z0();
                    break;
                }
                break;
            case 1:
                ((loa) frameLayout).o();
                e eVar = (e) this.d0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).d0();
                    break;
                }
                break;
            default:
                ewf ewfVar = (ewf) this.d0;
                ((noa) frameLayout).b.f0.get(i, -1);
                ((uqa) ewfVar.e).W0(1.0f);
                break;
        }
    }

    @Override // tff
    public final void c() {
        switch (this.c0) {
            case 1:
                loa loaVar = (loa) this.e0;
                sff sffVar = loaVar.n;
                if (loaVar.b() && sffVar != null) {
                    SpannableStringBuilder spannableStringBuilder = loaVar.O;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(ki6.M0(2131749976, null)));
                        so2 so2Var = new so2(R.drawable.poll_add_plus, 0);
                        so2Var.K = 0.8f;
                        spannableStringBuilder.setSpan(so2Var, 0, 1, 33);
                        loaVar.O = spannableStringBuilder;
                    }
                    sffVar.a(-1, spannableStringBuilder);
                    break;
                }
                break;
        }
    }

    @Override // tff
    public final boolean d(MotionEvent motionEvent) {
        boolean z;
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                z = ((koa) frameLayout).L.r1;
                break;
            case 1:
                z = ((loa) frameLayout).h();
                break;
            default:
                return super.d(motionEvent);
        }
        return !z;
    }

    @Override // tff
    public final void w(boolean z) {
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                koa koaVar = (koa) frameLayout;
                String currentLang = koaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    koaVar.L.Z0();
                    break;
                }
                break;
            case 1:
                loa loaVar = (loa) frameLayout;
                loaVar.o();
                e eVar = (e) this.d0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).d0();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                loaVar.s();
                break;
            default:
                ewf ewfVar = (ewf) this.d0;
                ((uqa) ewfVar.e).W0(((noa) frameLayout).b.getAnimatingIndicatorProgress());
                break;
        }
    }

    @Override // tff
    public final void y(int i) {
        switch (this.c0) {
            case 0:
                koa koaVar = (koa) this.e0;
                String currentLang = koaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    koaVar.L.Z0();
                    break;
                }
                break;
        }
    }

    @Override // tff
    public final void z(int i, boolean z) {
        switch (this.c0) {
            case 2:
                ewf ewfVar = (ewf) this.d0;
                int i2 = ((noa) this.e0).b.f0.get(i, -1);
                uqa uqaVar = (uqa) ewfVar.e;
                if (i2 > 0) {
                    uqaVar.e1(uqaVar.A1(i2).a, z);
                    break;
                } else {
                    uqaVar.e1(8, z);
                    break;
                }
            default:
                super.z(i, z);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qs0(koa koaVar, Context context) {
        super(context, null);
        this.c0 = (byte) 0;
        this.e0 = koaVar;
    }
}
