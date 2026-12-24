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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class tt0 extends z5d {
    public final /* synthetic */ byte c0;
    public Object d0;
    public final /* synthetic */ FrameLayout e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tt0(FrameLayout frameLayout, Context context, h8c h8cVar, Object obj, byte b) {
        super(context, h8cVar);
        this.c0 = b;
        this.e0 = frameLayout;
        this.d0 = obj;
    }

    @Override // z5d
    public final void A(int i) {
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                cza czaVar = (cza) frameLayout;
                String currentLang = czaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    czaVar.L.Y0();
                    break;
                }
                break;
            case 1:
                ((dza) frameLayout).o();
                e eVar = (e) this.d0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).c0();
                    break;
                }
                break;
            default:
                fza fzaVar = (fza) this.d0;
                ((gza) frameLayout).b.f0.get(i, -1);
                fzaVar.d.V0(1.0f);
                break;
        }
    }

    @Override // z5d
    public final void d() {
        switch (this.c0) {
            case 1:
                dza dzaVar = (dza) this.e0;
                y5d y5dVar = dzaVar.n;
                if (dzaVar.b() && y5dVar != null) {
                    SpannableStringBuilder spannableStringBuilder = dzaVar.O;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(xo6.M0(2131749977, null)));
                        pr2 pr2Var = new pr2(R.drawable.poll_add_plus, 0);
                        pr2Var.K = 0.8f;
                        spannableStringBuilder.setSpan(pr2Var, 0, 1, 33);
                        dzaVar.O = spannableStringBuilder;
                    }
                    y5dVar.a(-1, spannableStringBuilder);
                    break;
                }
                break;
        }
    }

    @Override // z5d
    public final boolean f(MotionEvent motionEvent) {
        boolean z;
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                z = ((cza) frameLayout).L.r1;
                break;
            case 1:
                z = ((dza) frameLayout).h();
                break;
            default:
                return super.f(motionEvent);
        }
        return !z;
    }

    @Override // z5d
    public final void w(boolean z) {
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                cza czaVar = (cza) frameLayout;
                String currentLang = czaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    czaVar.L.Y0();
                    break;
                }
                break;
            case 1:
                dza dzaVar = (dza) frameLayout;
                dzaVar.o();
                e eVar = (e) this.d0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).c0();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                dzaVar.s();
                break;
            default:
                fza fzaVar = (fza) this.d0;
                fzaVar.d.V0(((gza) frameLayout).b.getAnimatingIndicatorProgress());
                break;
        }
    }

    @Override // z5d
    public final void y(int i) {
        switch (this.c0) {
            case 0:
                cza czaVar = (cza) this.e0;
                String currentLang = czaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    czaVar.L.Y0();
                    break;
                }
                break;
        }
    }

    @Override // z5d
    public final void z(int i, boolean z) {
        switch (this.c0) {
            case 2:
                fza fzaVar = (fza) this.d0;
                int i2 = ((gza) this.e0).b.f0.get(i, -1);
                a2b a2bVar = fzaVar.d;
                if (i2 > 0) {
                    a2bVar.d1(a2bVar.z1(i2).a, z);
                    break;
                } else {
                    a2bVar.d1(8, z);
                    break;
                }
            default:
                super.z(i, z);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tt0(cza czaVar, Context context) {
        super(context, null);
        this.c0 = (byte) 0;
        this.e0 = czaVar;
    }
}
