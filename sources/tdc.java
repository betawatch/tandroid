// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tdc extends pf9 {
    public final /* synthetic */ byte a = 1;
    public int b;
    public final /* synthetic */ Object c;

    public tdc(ko0 ko0Var, int i) {
        this.c = ko0Var;
        this.b = i;
    }

    @Override // pf9
    public final void a(RecyclerView recyclerView, int i) {
        y1d y1dVar;
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b = 0;
                    break;
                }
                break;
            default:
                if (i == 1 && (y1dVar = ((hzc) ((ko0) this.c).c).o0) != null) {
                    y1dVar.a();
                    break;
                }
                break;
        }
    }

    @Override // pf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                wdc wdcVar = (wdc) obj;
                kec kecVar = wdcVar.j1;
                this.b += i2;
                if (recyclerView.getScrollState() == 1 && Math.abs(this.b) > am.M(96.0f)) {
                    View findFocus = kecVar.findFocus();
                    if (findFocus == null) {
                        findFocus = kecVar;
                    }
                    am.w1(findFocus);
                }
                if (i2 != 0 && kecVar.c()) {
                    wdcVar.k1 = kecVar.getContentTopOffset();
                    wdcVar.b.invalidate();
                    break;
                }
                break;
            default:
                int i3 = this.b;
                hzc hzcVar = (hzc) ((ko0) obj).c;
                if (i3 != 0) {
                    recyclerView.post(new nxc(hzcVar, (byte) 9));
                    break;
                } else {
                    hzcVar.J0();
                    break;
                }
        }
    }

    public tdc(wdc wdcVar) {
        this.c = wdcVar;
    }
}
