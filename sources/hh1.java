// default package

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hh1 extends wu1 {
    public final /* synthetic */ byte je = 0;
    public final /* synthetic */ KeyEvent.Callback ke;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hh1(j26 j26Var) {
        super(null);
        this.ke = j26Var;
    }

    @Override // wu1, lz1
    public final long a() {
        switch (this.je) {
            case 2:
                return 0L;
            default:
                return super.a();
        }
    }

    @Override // wu1
    public final boolean g8() {
        switch (this.je) {
            case 2:
                return false;
            default:
                return super.g8();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Activity getParentActivity() {
        switch (this.je) {
            case 2:
                return pm.X(((j26) this.ke).getContext());
            default:
                return super.getParentActivity();
        }
    }

    @Override // wu1, org.telegram.ui.ActionBar.e
    public final wue getResourceProvider() {
        switch (this.je) {
            case 2:
                return ((j26) this.ke).v1;
            default:
                return super.getResourceProvider();
        }
    }

    @Override // wu1, lz1
    public final s8d h() {
        switch (this.je) {
            case 2:
                return zhf.h(this.currentAccount).f();
            default:
                return super.h();
        }
    }

    @Override // wu1, org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        switch (this.je) {
            case 2:
                return false;
            default:
                return super.isLightStatusBar();
        }
    }

    @Override // wu1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        switch (this.je) {
            case 0:
                super.onFragmentDestroy();
                sy0 sy0Var = (sy0) this.ke;
                sy0Var.U(null);
                sy0Var.show();
                break;
            default:
                super.onFragmentDestroy();
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setNavigationBarColor(int i) {
        switch (this.je) {
            case 1:
                break;
            default:
                super.setNavigationBarColor(i);
                break;
        }
    }

    @Override // wu1
    public final void va(boolean z) {
        switch (this.je) {
            case 1:
                ((ev1) this.ke).b(z);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hh1(Bundle bundle, sy0 sy0Var) {
        super(bundle);
        this.ke = sy0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hh1(ev1 ev1Var, Bundle bundle) {
        super(bundle);
        this.ke = ev1Var;
    }

    private final void ce(int i) {
    }
}
