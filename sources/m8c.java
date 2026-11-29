// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class m8c extends na9 {
    public final /* synthetic */ byte a = 1;
    public int b;
    public final /* synthetic */ Object c;

    public m8c(bo0 bo0Var, int i) {
        this.c = bo0Var;
        this.b = i;
    }

    @Override // na9
    public final void a(RecyclerView recyclerView, int i) {
        twc twcVar;
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b = 0;
                    break;
                }
                break;
            default:
                if (i == 1 && (twcVar = ((ytc) ((bo0) this.c).c).j0) != null) {
                    twcVar.a();
                    break;
                }
                break;
        }
    }

    @Override // na9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                p8c p8cVar = (p8c) obj;
                e9c e9cVar = p8cVar.n1;
                this.b += i2;
                if (recyclerView.getScrollState() == 1 && Math.abs(this.b) > hm.L(96.0f)) {
                    View findFocus = e9cVar.findFocus();
                    if (findFocus == null) {
                        findFocus = e9cVar;
                    }
                    hm.t1(findFocus);
                }
                if (i2 != 0 && e9cVar.c()) {
                    p8cVar.o1 = e9cVar.getContentTopOffset();
                    p8cVar.b.invalidate();
                    break;
                }
                break;
            default:
                int i3 = this.b;
                ytc ytcVar = (ytc) ((bo0) obj).c;
                if (i3 != 0) {
                    recyclerView.post(new gsc(ytcVar, (byte) 3));
                    break;
                } else {
                    ytcVar.G0();
                    break;
                }
        }
    }

    public m8c(p8c p8cVar) {
        this.c = p8cVar;
    }
}
