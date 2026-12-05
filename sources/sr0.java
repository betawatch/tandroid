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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class sr0 extends mqc {
    public final /* synthetic */ byte W;
    public Object a0;
    public final /* synthetic */ FrameLayout b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sr0(FrameLayout frameLayout, Context context, Object obj, byte b) {
        super(context, null);
        this.W = b;
        this.b0 = frameLayout;
        this.a0 = obj;
    }

    @Override // mqc
    public final void b() {
        switch (this.W) {
            case 1:
                ana anaVar = (ana) this.b0;
                lqc lqcVar = anaVar.n;
                if (anaVar.b() && lqcVar != null) {
                    SpannableStringBuilder spannableStringBuilder = anaVar.K;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(ag6.M0(2131750049, null)));
                        no2 no2Var = new no2(R.drawable.poll_add_plus, 0);
                        no2Var.H = 0.8f;
                        spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
                        anaVar.K = spannableStringBuilder;
                    }
                    lqcVar.a(-1, spannableStringBuilder);
                    break;
                }
                break;
        }
    }

    @Override // mqc
    public final boolean c(MotionEvent motionEvent) {
        boolean z;
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                z = ((zma) frameLayout).H.F1;
                break;
            case 1:
                z = ((ana) frameLayout).h();
                break;
            default:
                return super.c(motionEvent);
        }
        return !z;
    }

    @Override // mqc
    public final void v(boolean z) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                zma zmaVar = (zma) frameLayout;
                String currentLang = zmaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    zmaVar.H.W0();
                    break;
                }
                break;
            case 1:
                ana anaVar = (ana) frameLayout;
                anaVar.n();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                anaVar.r();
                break;
            default:
                cna cnaVar = (cna) this.a0;
                cnaVar.d.T0(((dna) frameLayout).b.getAnimatingIndicatorProgress());
                break;
        }
    }

    @Override // mqc
    public final void x(int i) {
        switch (this.W) {
            case 0:
                zma zmaVar = (zma) this.b0;
                String currentLang = zmaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    zmaVar.H.W0();
                    break;
                }
                break;
        }
    }

    @Override // mqc
    public final void y(int i, boolean z) {
        switch (this.W) {
            case 2:
                cna cnaVar = (cna) this.a0;
                int i2 = ((dna) this.b0).b.c0.get(i, -1);
                bqa bqaVar = cnaVar.d;
                if (i2 > 0) {
                    bqaVar.b1(bqaVar.y1(i2).a, z);
                    break;
                } else {
                    bqaVar.b1(8, z);
                    break;
                }
            default:
                super.y(i, z);
                break;
        }
    }

    @Override // mqc
    public final void z(int i) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                zma zmaVar = (zma) frameLayout;
                String currentLang = zmaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    zmaVar.H.W0();
                    break;
                }
                break;
            case 1:
                ((ana) frameLayout).n();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    break;
                }
                break;
            default:
                cna cnaVar = (cna) this.a0;
                ((dna) frameLayout).b.c0.get(i, -1);
                cnaVar.d.T0(1.0f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sr0(zma zmaVar, Context context) {
        super(context, null);
        this.W = (byte) 0;
        this.b0 = zmaVar;
    }
}
