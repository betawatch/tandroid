// default package

import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public class hj extends EditTextBoldCursor implements xsb {
    public boolean N1;
    public int O1;
    public atb P1;
    public int Q1;

    public final void A(int i, atb atbVar) {
        this.N1 = true;
        this.O1 = i;
        this.P1 = atbVar;
        int v0 = etb.v0(i, atbVar);
        this.Q1 = v0;
        setCursorColor(v0);
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        if (this.N1) {
            hashSet.add(Integer.valueOf(this.O1));
        }
    }

    @Override // xsb
    public final void updateColors() {
        int v0;
        try {
            if (!this.N1 || (v0 = etb.v0(this.O1, this.P1)) == this.Q1) {
                return;
            }
            this.Q1 = v0;
            setCursorColor(v0);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
