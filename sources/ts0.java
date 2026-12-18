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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ts0 extends p3d {
    public final /* synthetic */ byte c0;
    public Object d0;
    public final /* synthetic */ FrameLayout e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ts0(FrameLayout frameLayout, Context context, f6c f6cVar, Object obj, byte b) {
        super(context, f6cVar);
        this.c0 = b;
        this.e0 = frameLayout;
        this.d0 = obj;
    }

    @Override // p3d
    public final void A(int i) {
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                lxa lxaVar = (lxa) frameLayout;
                String currentLang = lxaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    lxaVar.L.X0();
                    break;
                }
                break;
            case 1:
                ((mxa) frameLayout).o();
                e eVar = (e) this.d0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).c0();
                    break;
                }
                break;
            default:
                oxa oxaVar = (oxa) this.d0;
                ((pxa) frameLayout).b.f0.get(i, -1);
                oxaVar.d.U0(1.0f);
                break;
        }
    }

    @Override // p3d
    public final void d() {
        switch (this.c0) {
            case 1:
                mxa mxaVar = (mxa) this.e0;
                o3d o3dVar = mxaVar.n;
                if (mxaVar.b() && o3dVar != null) {
                    SpannableStringBuilder spannableStringBuilder = mxaVar.O;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder("+ ".concat(on6.M0(2131750023, null)));
                        mq2 mq2Var = new mq2(R.drawable.poll_add_plus, 0);
                        mq2Var.K = 0.8f;
                        spannableStringBuilder.setSpan(mq2Var, 0, 1, 33);
                        mxaVar.O = spannableStringBuilder;
                    }
                    o3dVar.a(-1, spannableStringBuilder);
                    break;
                }
                break;
        }
    }

    @Override // p3d
    public final boolean f(MotionEvent motionEvent) {
        boolean z;
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                z = ((lxa) frameLayout).L.p1;
                break;
            case 1:
                z = ((mxa) frameLayout).h();
                break;
            default:
                return super.f(motionEvent);
        }
        return !z;
    }

    @Override // p3d
    public final void w(boolean z) {
        byte b = this.c0;
        FrameLayout frameLayout = this.e0;
        switch (b) {
            case 0:
                lxa lxaVar = (lxa) frameLayout;
                String currentLang = lxaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    lxaVar.L.X0();
                    break;
                }
                break;
            case 1:
                mxa mxaVar = (mxa) frameLayout;
                mxaVar.o();
                e eVar = (e) this.d0;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).c0();
                    View fragmentView = eVar.getFragmentView();
                    if (fragmentView != null) {
                        fragmentView.invalidate();
                    }
                }
                mxaVar.s();
                break;
            default:
                oxa oxaVar = (oxa) this.d0;
                oxaVar.d.U0(((pxa) frameLayout).b.getAnimatingIndicatorProgress());
                break;
        }
    }

    @Override // p3d
    public final void y(int i) {
        switch (this.c0) {
            case 0:
                lxa lxaVar = (lxa) this.e0;
                String currentLang = lxaVar.getCurrentLang();
                if (!TextUtils.equals((String) this.d0, currentLang)) {
                    this.d0 = currentLang;
                    lxaVar.L.X0();
                    break;
                }
                break;
        }
    }

    @Override // p3d
    public final void z(int i, boolean z) {
        switch (this.c0) {
            case 2:
                oxa oxaVar = (oxa) this.d0;
                int i2 = ((pxa) this.e0).b.f0.get(i, -1);
                m0b m0bVar = oxaVar.d;
                if (i2 > 0) {
                    m0bVar.c1(m0bVar.y1(i2).a, z);
                    break;
                } else {
                    m0bVar.c1(8, z);
                    break;
                }
            default:
                super.z(i, z);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ts0(lxa lxaVar, Context context) {
        super(context, null);
        this.c0 = (byte) 0;
        this.e0 = lxaVar;
    }
}
