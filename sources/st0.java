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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class st0 extends o4d {
    public final /* synthetic */ byte c0;
    public Object d0;
    public final /* synthetic */ FrameLayout e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ st0(FrameLayout frameLayout, Context context, z6c z6cVar, Object obj, byte b) {
        super(context, z6cVar);
        this.c0 = b;
        this.e0 = frameLayout;
        this.d0 = obj;
    }

    @Override // o4d
    public final void A(int i) {
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                cya cyaVar = (cya) frameLayout;
                String currentLang = cyaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    cyaVar.L.Y0();
                    break;
                }
                break;
            case 1:
                ((dya) frameLayout).o();
                e eVar = (e) this.d0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).c0();
                    break;
                }
                break;
            default:
                fya fyaVar = (fya) this.d0;
                ((gya) frameLayout).b.f0.get(i, -1);
                fyaVar.d.V0(1.0f);
                break;
        }
    }

    @Override // o4d
    public final void d() {
        switch (this.c0) {
            case 1:
                dya dyaVar = (dya) this.e0;
                n4d n4dVar = dyaVar.n;
                if (dyaVar.b() && n4dVar != null) {
                    SpannableStringBuilder spannableStringBuilder = dyaVar.O;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(uo6.M0(2131749976, null)));
                        nr2 nr2Var = new nr2(R.drawable.poll_add_plus, 0);
                        nr2Var.K = 0.8f;
                        spannableStringBuilder.setSpan(nr2Var, 0, 1, 33);
                        dyaVar.O = spannableStringBuilder;
                    }
                    n4dVar.a(-1, spannableStringBuilder);
                    break;
                }
                break;
        }
    }

    @Override // o4d
    public final boolean f(MotionEvent motionEvent) {
        boolean z;
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                z = ((cya) frameLayout).L.r1;
                break;
            case 1:
                z = ((dya) frameLayout).h();
                break;
            default:
                return super.f(motionEvent);
        }
        return !z;
    }

    @Override // o4d
    public final void w(boolean z) {
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                cya cyaVar = (cya) frameLayout;
                String currentLang = cyaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    cyaVar.L.Y0();
                    break;
                }
                break;
            case 1:
                dya dyaVar = (dya) frameLayout;
                dyaVar.o();
                e eVar = (e) this.d0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).c0();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                dyaVar.s();
                break;
            default:
                fya fyaVar = (fya) this.d0;
                fyaVar.d.V0(((gya) frameLayout).b.getAnimatingIndicatorProgress());
                break;
        }
    }

    @Override // o4d
    public final void y(int i) {
        switch (this.c0) {
            case 0:
                cya cyaVar = (cya) this.e0;
                String currentLang = cyaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    cyaVar.L.Y0();
                    break;
                }
                break;
        }
    }

    @Override // o4d
    public final void z(int i, boolean z) {
        switch (this.c0) {
            case 2:
                fya fyaVar = (fya) this.d0;
                int i2 = ((gya) this.e0).b.f0.get(i, -1);
                a1b a1bVar = fyaVar.d;
                if (i2 > 0) {
                    a1bVar.d1(a1bVar.z1(i2).a, z);
                    break;
                } else {
                    a1bVar.d1(8, z);
                    break;
                }
            default:
                super.z(i, z);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public st0(cya cyaVar, Context context) {
        super(context, null);
        this.c0 = (byte) 0;
        this.e0 = cyaVar;
    }
}
