// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class tfc extends ug9 {
    public final /* synthetic */ byte a = 1;
    public int b;
    public final /* synthetic */ Object c;

    public tfc(ko0 ko0Var, int i) {
        this.c = ko0Var;
        this.b = i;
    }

    @Override // ug9
    public final void a(RecyclerView recyclerView, int i) {
        c4d c4dVar;
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b = 0;
                    break;
                }
                break;
            default:
                if (i == 1 && (c4dVar = ((i1d) ((ko0) this.c).c).o0) != null) {
                    c4dVar.a();
                    break;
                }
                break;
        }
    }

    @Override // ug9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                wfc wfcVar = (wfc) obj;
                kgc kgcVar = wfcVar.j1;
                this.b += i2;
                if (recyclerView.getScrollState() == 1 && Math.abs(this.b) > bm.M(96.0f)) {
                    View findFocus = kgcVar.findFocus();
                    if (findFocus == null) {
                        findFocus = kgcVar;
                    }
                    bm.w1(findFocus);
                }
                if (i2 != 0 && kgcVar.c()) {
                    wfcVar.k1 = kgcVar.getContentTopOffset();
                    wfcVar.b.invalidate();
                    break;
                }
                break;
            default:
                int i3 = this.b;
                i1d i1dVar = (i1d) ((ko0) obj).c;
                if (i3 != 0) {
                    recyclerView.post(new pzc(i1dVar, (byte) 9));
                    break;
                } else {
                    i1dVar.J0();
                    break;
                }
        }
    }

    public tfc(wfc wfcVar) {
        this.c = wfcVar;
    }
}
