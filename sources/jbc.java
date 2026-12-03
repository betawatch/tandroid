// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jbc extends ed9 {
    public final /* synthetic */ byte a = 0;
    public int b;
    public final /* synthetic */ Object c;

    public jbc(yn0 yn0Var, int i) {
        this.c = yn0Var;
        this.b = i;
    }

    @Override // ed9
    public final void a(RecyclerView recyclerView, int i) {
        szc szcVar;
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b = 0;
                    break;
                }
                break;
            default:
                if (i == 1 && (szcVar = ((xwc) ((yn0) this.c).c).o0) != null) {
                    szcVar.a();
                    break;
                }
                break;
        }
    }

    @Override // ed9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                mbc mbcVar = (mbc) obj;
                acc accVar = mbcVar.j1;
                this.b += i2;
                if (recyclerView.getScrollState() == 1 && Math.abs(this.b) > ol.M(96.0f)) {
                    View findFocus = accVar.findFocus();
                    if (findFocus == null) {
                        findFocus = accVar;
                    }
                    ol.u1(findFocus);
                }
                if (i2 != 0 && accVar.c()) {
                    mbcVar.k1 = accVar.getContentTopOffset();
                    mbcVar.b.invalidate();
                    break;
                }
                break;
            default:
                int i3 = this.b;
                xwc xwcVar = (xwc) ((yn0) obj).c;
                if (i3 != 0) {
                    recyclerView.post(new fvc(xwcVar, (byte) 9));
                    break;
                } else {
                    xwcVar.I0();
                    break;
                }
        }
    }

    public jbc(mbc mbcVar) {
        this.c = mbcVar;
    }
}
