// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class j9c extends kb9 {
    public final /* synthetic */ byte a = 1;
    public int b;
    public final /* synthetic */ Object c;

    public j9c(bn0 bn0Var, int i) {
        this.c = bn0Var;
        this.b = i;
    }

    @Override // kb9
    public final void a(RecyclerView recyclerView, int i) {
        sxc sxcVar;
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b = 0;
                    break;
                }
                break;
            default:
                if (i == 1 && (sxcVar = ((zuc) ((bn0) this.c).c).o0) != null) {
                    sxcVar.a();
                    break;
                }
                break;
        }
    }

    @Override // kb9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                m9c m9cVar = (m9c) obj;
                aac aacVar = m9cVar.n1;
                this.b += i2;
                if (recyclerView.getScrollState() == 1 && Math.abs(this.b) > hl.M(96.0f)) {
                    View findFocus = aacVar.findFocus();
                    if (findFocus == null) {
                        findFocus = aacVar;
                    }
                    hl.u1(findFocus);
                }
                if (i2 != 0 && aacVar.c()) {
                    m9cVar.o1 = aacVar.getContentTopOffset();
                    m9cVar.b.invalidate();
                    break;
                }
                break;
            default:
                int i3 = this.b;
                zuc zucVar = (zuc) ((bn0) obj).c;
                if (i3 != 0) {
                    recyclerView.post(new gtc(zucVar, (byte) 9));
                    break;
                } else {
                    zucVar.H0();
                    break;
                }
        }
    }

    public j9c(m9c m9cVar) {
        this.c = m9cVar;
    }
}
