// default package

import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class pj extends EditTextBoldCursor implements otb {
    public boolean N1;
    public int O1;
    public rtb P1;
    public int Q1;

    public final void B(int i, rtb rtbVar) {
        this.N1 = true;
        this.O1 = i;
        this.P1 = rtbVar;
        int v0 = wtb.v0(i, rtbVar);
        this.Q1 = v0;
        setCursorColor(v0);
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        if (this.N1) {
            hashSet.add(Integer.valueOf(this.O1));
        }
    }

    @Override // otb
    public final void updateColors() {
        int v0;
        try {
            if (!this.N1 || (v0 = wtb.v0(this.O1, this.P1)) == this.Q1) {
                return;
            }
            this.Q1 = v0;
            setCursorColor(v0);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
