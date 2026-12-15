// default package

import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class ck extends EditTextBoldCursor implements zxb {
    public boolean N1;
    public int O1;
    public cyb P1;
    public int Q1;

    public final void B(int i, cyb cybVar) {
        this.N1 = true;
        this.O1 = i;
        this.P1 = cybVar;
        int u0 = gyb.u0(i, cybVar);
        this.Q1 = u0;
        setCursorColor(u0);
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
        if (this.N1) {
            hashSet.add(Integer.valueOf(this.O1));
        }
    }

    @Override // zxb
    public final void updateColors() {
        int u0;
        try {
            if (!this.N1 || (u0 = gyb.u0(this.O1, this.P1)) == this.Q1) {
                return;
            }
            this.Q1 = u0;
            setCursorColor(u0);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
