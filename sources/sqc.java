// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sqc extends lp9 {
    public final /* synthetic */ byte a = 1;
    public int b;
    public final /* synthetic */ Object c;

    public sqc(aq0 aq0Var, int i) {
        this.c = aq0Var;
        this.b = i;
    }

    @Override // lp9
    public final void a(RecyclerView recyclerView, int i) {
        chd chdVar;
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b = 0;
                    break;
                }
                break;
            default:
                if (i == 1 && (chdVar = ((ied) ((aq0) this.c).c).r0) != null) {
                    chdVar.a();
                    break;
                }
                break;
        }
    }

    @Override // lp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                vqc vqcVar = (vqc) obj;
                jrc jrcVar = vqcVar.m1;
                this.b += i2;
                if (recyclerView.getScrollState() == 1 && Math.abs(this.b) > cn.M(96.0f)) {
                    View findFocus = jrcVar.findFocus();
                    if (findFocus == null) {
                        findFocus = jrcVar;
                    }
                    cn.x1(findFocus);
                }
                if (i2 != 0 && jrcVar.c()) {
                    vqcVar.n1 = jrcVar.getContentTopOffset();
                    vqcVar.b.invalidate();
                    break;
                }
                break;
            default:
                int i3 = this.b;
                ied iedVar = (ied) ((aq0) obj).c;
                if (i3 != 0) {
                    recyclerView.post(new pcd(iedVar, (byte) 9));
                    break;
                } else {
                    iedVar.Q0();
                    break;
                }
        }
    }

    public sqc(vqc vqcVar) {
        this.c = vqcVar;
    }
}
