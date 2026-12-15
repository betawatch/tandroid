// default package

import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class ck extends EditTextBoldCursor implements xxb {
    public boolean N1;
    public int O1;
    public ayb P1;
    public int Q1;

    public final void B(int i, ayb aybVar) {
        this.N1 = true;
        this.O1 = i;
        this.P1 = aybVar;
        int u0 = eyb.u0(i, aybVar);
        this.Q1 = u0;
        setCursorColor(u0);
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
        if (this.N1) {
            hashSet.add(Integer.valueOf(this.O1));
        }
    }

    @Override // xxb
    public final void updateColors() {
        int u0;
        try {
            if (!this.N1 || (u0 = eyb.u0(this.O1, this.P1)) == this.Q1) {
                return;
            }
            this.Q1 = u0;
            setCursorColor(u0);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
