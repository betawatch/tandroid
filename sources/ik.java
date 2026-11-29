// default package

import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class ik extends EditTextBoldCursor implements tqb {
    public boolean N1;
    public int O1;
    public wqb P1;
    public int Q1;

    public final void A(int i, wqb wqbVar) {
        this.N1 = true;
        this.O1 = i;
        this.P1 = wqbVar;
        int v0 = brb.v0(i, wqbVar);
        this.Q1 = v0;
        setCursorColor(v0);
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        if (this.N1) {
            hashSet.add(Integer.valueOf(this.O1));
        }
    }

    @Override // tqb
    public final void updateColors() {
        int v0;
        try {
            if (!this.N1 || (v0 = brb.v0(this.O1, this.P1)) == this.Q1) {
                return;
            }
            this.Q1 = v0;
            setCursorColor(v0);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
