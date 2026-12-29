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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qs0 extends qjf {
    public final /* synthetic */ byte c0;
    public Object d0;
    public final /* synthetic */ FrameLayout e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qs0(FrameLayout frameLayout, Context context, ule uleVar, Object obj, byte b) {
        super(context, uleVar);
        this.c0 = b;
        this.e0 = frameLayout;
        this.d0 = obj;
    }

    @Override // qjf
    public final void A(int i) {
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                dqa dqaVar = (dqa) frameLayout;
                String currentLang = dqaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    dqaVar.L.Z0();
                    break;
                }
                break;
            case 1:
                ((eqa) frameLayout).o();
                e eVar = (e) this.d0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).d0();
                    break;
                }
                break;
            default:
                zzf zzfVar = (zzf) this.d0;
                ((gqa) frameLayout).b.f0.get(i, -1);
                ((nsa) zzfVar.e).W0(1.0f);
                break;
        }
    }

    @Override // qjf
    public final void c() {
        switch (this.c0) {
            case 1:
                eqa eqaVar = (eqa) this.e0;
                pjf pjfVar = eqaVar.n;
                if (eqaVar.b() && pjfVar != null) {
                    SpannableStringBuilder spannableStringBuilder = eqaVar.O;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(fj6.M0(2131749976, null)));
                        to2 to2Var = new to2(R.drawable.poll_add_plus, 0);
                        to2Var.K = 0.8f;
                        spannableStringBuilder.setSpan(to2Var, 0, 1, 33);
                        eqaVar.O = spannableStringBuilder;
                    }
                    pjfVar.a(-1, spannableStringBuilder);
                    break;
                }
                break;
        }
    }

    @Override // qjf
    public final boolean d(MotionEvent motionEvent) {
        boolean z;
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                z = ((dqa) frameLayout).L.r1;
                break;
            case 1:
                z = ((eqa) frameLayout).h();
                break;
            default:
                return super.d(motionEvent);
        }
        return !z;
    }

    @Override // qjf
    public final void w(boolean z) {
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                dqa dqaVar = (dqa) frameLayout;
                String currentLang = dqaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    dqaVar.L.Z0();
                    break;
                }
                break;
            case 1:
                eqa eqaVar = (eqa) frameLayout;
                eqaVar.o();
                e eVar = (e) this.d0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).d0();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                eqaVar.s();
                break;
            default:
                zzf zzfVar = (zzf) this.d0;
                ((nsa) zzfVar.e).W0(((gqa) frameLayout).b.getAnimatingIndicatorProgress());
                break;
        }
    }

    @Override // qjf
    public final void y(int i) {
        switch (this.c0) {
            case 0:
                dqa dqaVar = (dqa) this.e0;
                String currentLang = dqaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    dqaVar.L.Z0();
                    break;
                }
                break;
        }
    }

    @Override // qjf
    public final void z(int i, boolean z) {
        switch (this.c0) {
            case 2:
                zzf zzfVar = (zzf) this.d0;
                int i2 = ((gqa) this.e0).b.f0.get(i, -1);
                nsa nsaVar = (nsa) zzfVar.e;
                if (i2 > 0) {
                    nsaVar.e1(nsaVar.A1(i2).a, z);
                    break;
                } else {
                    nsaVar.e1(8, z);
                    break;
                }
            default:
                super.z(i, z);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qs0(dqa dqaVar, Context context) {
        super(context, null);
        this.c0 = (byte) 0;
        this.e0 = dqaVar;
    }
}
