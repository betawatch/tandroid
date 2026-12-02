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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class fr0 extends boc {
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

    @Override // boc
    public final void A(int i) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                bla blaVar = (bla) frameLayout;
                String currentLang = blaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    blaVar.H.S0();
                    break;
                }
                break;
            case 1:
                ((cla) frameLayout).l();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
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

    @Override // boc
    public final void b() {
        switch (this.W) {
            case 1:
                cla claVar = (cla) this.b0;
                aoc aocVar = claVar.n;
                if (claVar.b() && aocVar != null) {
                    SpannableStringBuilder spannableStringBuilder = claVar.K;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(ue6.M0(2131750049, null)));
                        zn2 zn2Var = new zn2(R.drawable.poll_add_plus, 0);
                        zn2Var.H = 0.8f;
                        spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
                        claVar.K = spannableStringBuilder;
                    }
                    aocVar.a(-1, spannableStringBuilder);
                    break;
                }
                break;
        }
    }

    @Override // boc
    public final boolean c(MotionEvent motionEvent) {
        boolean z;
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                z = ((bla) frameLayout).H.F1;
                break;
            case 1:
                z = ((cla) frameLayout).g();
                break;
            default:
                return super.c(motionEvent);
        }
        return !z;
    }

    @Override // boc
    public final void v(boolean z) {
        byte b = this.W;
        FrameLayout frameLayout = this.b0;
        switch (b) {
            case 0:
                bla blaVar = (bla) frameLayout;
                String currentLang = blaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    blaVar.H.S0();
                    break;
                }
                break;
            case 1:
                cla claVar = (cla) frameLayout;
                claVar.l();
                e eVar = (e) this.a0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).W();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                claVar.p();
                break;
            default:
                ela elaVar = (ela) this.a0;
                elaVar.d.P0(((fla) frameLayout).b.getAnimatingIndicatorProgress());
                break;
        }
    }

    @Override // boc
    public final void y(int i) {
        switch (this.W) {
            case 0:
                bla blaVar = (bla) this.b0;
                String currentLang = blaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.a0, currentLang)) {
                    this.a0 = currentLang;
                    blaVar.H.S0();
                    break;
                }
                break;
        }
    }

    @Override // boc
    public final void z(int i, boolean z) {
        switch (this.W) {
            case 2:
                ela elaVar = (ela) this.a0;
                int i2 = ((fla) this.b0).b.c0.get(i, -1);
                foa foaVar = elaVar.d;
                if (i2 > 0) {
                    foaVar.X0(foaVar.t1(i2).a, z);
                    break;
                } else {
                    foaVar.X0(8, z);
                    break;
                }
            default:
                super.z(i, z);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fr0(bla blaVar, Context context) {
        super(context, null);
        this.W = (byte) 0;
        this.b0 = blaVar;
    }
}
