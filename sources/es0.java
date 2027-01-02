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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class es0 extends srf {
    public final /* synthetic */ byte c0;
    public Object d0;
    public final /* synthetic */ FrameLayout e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ es0(FrameLayout frameLayout, Context context, ave aveVar, Object obj, byte b) {
        super(context, aveVar);
        this.c0 = b;
        this.e0 = frameLayout;
        this.d0 = obj;
    }

    @Override // srf
    public final void A(int i) {
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                bfa bfaVar = (bfa) frameLayout;
                String currentLang = bfaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    bfaVar.L.Z0();
                    break;
                }
                break;
            case 1:
                ((cfa) frameLayout).o();
                e eVar = (e) this.d0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).o0();
                    break;
                }
                break;
            default:
                f8a f8aVar = (f8a) this.d0;
                ((efa) frameLayout).b.f0.get(i, -1);
                ((yga) f8aVar.d).W0(1.0f);
                break;
        }
    }

    @Override // srf
    public final void c() {
        switch (this.c0) {
            case 1:
                cfa cfaVar = (cfa) this.e0;
                rrf rrfVar = cfaVar.n;
                if (cfaVar.b() && rrfVar != null) {
                    SpannableStringBuilder spannableStringBuilder = cfaVar.O;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(md6.M0(2131749976, null)));
                        jm2 jm2Var = new jm2(R.drawable.poll_add_plus, 0);
                        jm2Var.K = 0.8f;
                        spannableStringBuilder.setSpan(jm2Var, 0, 1, 33);
                        cfaVar.O = spannableStringBuilder;
                    }
                    rrfVar.a(-1, spannableStringBuilder);
                    break;
                }
                break;
        }
    }

    @Override // srf
    public final boolean d(MotionEvent motionEvent) {
        boolean z;
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                z = ((bfa) frameLayout).L.r1;
                break;
            case 1:
                z = ((cfa) frameLayout).h();
                break;
            default:
                return super.d(motionEvent);
        }
        return !z;
    }

    @Override // srf
    public final void w(boolean z) {
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                bfa bfaVar = (bfa) frameLayout;
                String currentLang = bfaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    bfaVar.L.Z0();
                    break;
                }
                break;
            case 1:
                cfa cfaVar = (cfa) frameLayout;
                cfaVar.o();
                e eVar = (e) this.d0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).o0();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                cfaVar.s();
                break;
            default:
                f8a f8aVar = (f8a) this.d0;
                ((yga) f8aVar.d).W0(((efa) frameLayout).b.getAnimatingIndicatorProgress());
                break;
        }
    }

    @Override // srf
    public final void y(int i) {
        switch (this.c0) {
            case 0:
                bfa bfaVar = (bfa) this.e0;
                String currentLang = bfaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    bfaVar.L.Z0();
                    break;
                }
                break;
        }
    }

    @Override // srf
    public final void z(int i, boolean z) {
        switch (this.c0) {
            case 2:
                f8a f8aVar = (f8a) this.d0;
                int i2 = ((efa) this.e0).b.f0.get(i, -1);
                yga ygaVar = (yga) f8aVar.d;
                if (i2 > 0) {
                    ygaVar.e1(ygaVar.A1(i2).a, z);
                    break;
                } else {
                    ygaVar.e1(8, z);
                    break;
                }
            default:
                super.z(i, z);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public es0(bfa bfaVar, Context context) {
        super(context, null);
        this.c0 = (byte) 0;
        this.e0 = bfaVar;
    }
}
