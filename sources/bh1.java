// default package

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bh1 extends ku1 {
    public final /* synthetic */ byte je = 0;
    public final /* synthetic */ KeyEvent.Callback ke;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh1(g06 g06Var) {
        super(null);
        this.ke = g06Var;
    }

    @Override // ku1, yy1
    public final long a() {
        switch (this.je) {
            case 2:
                return 0L;
            default:
                return super.a();
        }
    }

    @Override // ku1
    public final boolean g8() {
        switch (this.je) {
            case 2:
                return false;
            default:
                return super.g8();
        }
    }

    @Override // org.telegram.ui.ActionBar.e, qs5
    public final Activity getParentActivity() {
        switch (this.je) {
            case 2:
                return pm.X(((g06) this.ke).getContext());
            default:
                return super.getParentActivity();
        }
    }

    @Override // ku1, org.telegram.ui.ActionBar.e
    public final ave getResourceProvider() {
        switch (this.je) {
            case 2:
                return ((g06) this.ke).v1;
            default:
                return super.getResourceProvider();
        }
    }

    @Override // ku1, org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        switch (this.je) {
            case 2:
                return false;
            default:
                return super.isLightStatusBar();
        }
    }

    @Override // ku1, yy1
    public final w8d l() {
        switch (this.je) {
            case 2:
                return yhf.h(this.currentAccount).f();
            default:
                return super.l();
        }
    }

    @Override // ku1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        switch (this.je) {
            case 0:
                super.onFragmentDestroy();
                ny0 ny0Var = (ny0) this.ke;
                ny0Var.U(null);
                ny0Var.show();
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

    @Override // ku1
    public final void va(boolean z) {
        switch (this.je) {
            case 1:
                ((su1) this.ke).b(z);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh1(Bundle bundle, ny0 ny0Var) {
        super(bundle);
        this.ke = ny0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh1(su1 su1Var, Bundle bundle) {
        super(bundle);
        this.ke = su1Var;
    }

    private final void ce(int i) {
    }
}
