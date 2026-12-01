// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class oac extends oc9 {
    public final /* synthetic */ byte a = 1;
    public int b;
    public final /* synthetic */ Object c;

    public oac(mn0 mn0Var, int i) {
        this.c = mn0Var;
        this.b = i;
    }

    @Override // oc9
    public final void a(RecyclerView recyclerView, int i) {
        wyc wycVar;
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b = 0;
                    break;
                }
                break;
            default:
                if (i == 1 && (wycVar = ((cwc) ((mn0) this.c).c).o0) != null) {
                    wycVar.a();
                    break;
                }
                break;
        }
    }

    @Override // oc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                rac racVar = (rac) obj;
                fbc fbcVar = racVar.j1;
                this.b += i2;
                if (recyclerView.getScrollState() == 1 && Math.abs(this.b) > gl.M(96.0f)) {
                    View findFocus = fbcVar.findFocus();
                    if (findFocus == null) {
                        findFocus = fbcVar;
                    }
                    gl.u1(findFocus);
                }
                if (i2 != 0 && fbcVar.c()) {
                    racVar.k1 = fbcVar.getContentTopOffset();
                    racVar.b.invalidate();
                    break;
                }
                break;
            default:
                int i3 = this.b;
                cwc cwcVar = (cwc) ((mn0) obj).c;
                if (i3 != 0) {
                    recyclerView.post(new juc(cwcVar, (byte) 9));
                    break;
                } else {
                    cwcVar.H0();
                    break;
                }
        }
    }

    public oac(rac racVar) {
        this.c = racVar;
    }
}
