// default package

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class r47 extends c57 {
    public final /* synthetic */ byte E = 1;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r47(ov0 ov0Var, ov0 ov0Var2, FrameLayout frameLayout, long j) {
        super(ov0Var2, frameLayout, j, true);
        this.F = ov0Var;
    }

    @Override // c57
    public final void f(String str, boolean z, boolean z2) {
        a aVar;
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                if (!z2) {
                    super.f(str, z, z2);
                    break;
                } else {
                    aVar = ((e) ((ov0) obj)).actionBar;
                    aVar.setSearchFieldText("");
                    break;
                }
            default:
                o02 o02Var = (o02) obj;
                t8b t8bVar = o02Var.M1;
                if (!this.e.isEmpty()) {
                    if (!z2) {
                        super.f(str, z, z2);
                        break;
                    } else {
                        o02Var.r1.L.setText("");
                        break;
                    }
                } else if (t8bVar.getVisibility() != 4) {
                    t8bVar.setVisibility(4);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r47(o02 o02Var, e eVar, by0 by0Var, long j) {
        super(eVar, by0Var, j, false);
        this.F = o02Var;
    }
}
