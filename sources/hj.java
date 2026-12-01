// default package

import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class hj extends EditTextBoldCursor implements vsb {
    public boolean N1;
    public int O1;
    public ysb P1;
    public int Q1;

    public final void A(int i, ysb ysbVar) {
        this.N1 = true;
        this.O1 = i;
        this.P1 = ysbVar;
        int v0 = ctb.v0(i, ysbVar);
        this.Q1 = v0;
        setCursorColor(v0);
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
        if (this.N1) {
            hashSet.add(Integer.valueOf(this.O1));
        }
    }

    @Override // vsb
    public final void updateColors() {
        int v0;
        try {
            if (!this.N1 || (v0 = ctb.v0(this.O1, this.P1)) == this.Q1) {
                return;
            }
            this.Q1 = v0;
            setCursorColor(v0);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
