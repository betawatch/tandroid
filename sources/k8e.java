// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class k8e extends go9 {
    public final /* synthetic */ byte a = 0;
    public int b;
    public final /* synthetic */ Object c;

    public k8e(wp0 wp0Var, int i) {
        this.c = wp0Var;
        this.b = i;
    }

    @Override // go9
    public final void a(RecyclerView recyclerView, int i) {
        wye wyeVar;
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b = 0;
                    break;
                }
                break;
            default:
                if (i == 1 && (wyeVar = ((bwe) ((wp0) this.c).c).r0) != null) {
                    wyeVar.a();
                    break;
                }
                break;
        }
    }

    @Override // go9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                n8e n8eVar = (n8e) obj;
                b9e b9eVar = n8eVar.m1;
                this.b += i2;
                if (recyclerView.getScrollState() == 1 && Math.abs(this.b) > an.M(96.0f)) {
                    View findFocus = b9eVar.findFocus();
                    if (findFocus == null) {
                        findFocus = b9eVar;
                    }
                    an.x1(findFocus);
                }
                if (i2 != 0 && b9eVar.c()) {
                    n8eVar.n1 = b9eVar.getContentTopOffset();
                    n8eVar.b.invalidate();
                    break;
                }
                break;
            default:
                int i3 = this.b;
                bwe bweVar = (bwe) ((wp0) obj).c;
                if (i3 != 0) {
                    recyclerView.post(new jue(bweVar, (byte) 9));
                    break;
                } else {
                    bweVar.S0();
                    break;
                }
        }
    }

    public k8e(n8e n8eVar) {
        this.c = n8eVar;
    }
}
