// default package

import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class cl extends EditTextBoldCursor implements ypd {
    public boolean Q1;
    public int R1;
    public bqd S1;
    public int T1;

    public final void B(int i, bqd bqdVar) {
        this.Q1 = true;
        this.R1 = i;
        this.S1 = bqdVar;
        int u0 = fqd.u0(i, bqdVar);
        this.T1 = u0;
        setCursorColor(u0);
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        if (this.Q1) {
            hashSet.add(Integer.valueOf(this.R1));
        }
    }

    @Override // ypd
    public final void updateColors() {
        int u0;
        try {
            if (!this.Q1 || (u0 = fqd.u0(this.R1, this.S1)) == this.T1) {
                return;
            }
            this.T1 = u0;
            setCursorColor(u0);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
