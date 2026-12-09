// default package

import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class ck extends EditTextBoldCursor implements fwb {
    public boolean N1;
    public int O1;
    public iwb P1;
    public int Q1;

    public final void B(int i, iwb iwbVar) {
        this.N1 = true;
        this.O1 = i;
        this.P1 = iwbVar;
        int w0 = nwb.w0(i, iwbVar);
        this.Q1 = w0;
        setCursorColor(w0);
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        if (this.N1) {
            hashSet.add(Integer.valueOf(this.O1));
        }
    }

    @Override // fwb
    public final void updateColors() {
        int w0;
        try {
            if (!this.N1 || (w0 = nwb.w0(this.O1, this.P1)) == this.Q1) {
                return;
            }
            this.Q1 = w0;
            setCursorColor(w0);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
