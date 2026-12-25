// default package

import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class dl extends EditTextBoldCursor implements w6c {
    public boolean Q1;
    public int R1;
    public z6c S1;
    public int T1;

    public final void B(int i, z6c z6cVar) {
        this.Q1 = true;
        this.R1 = i;
        this.S1 = z6cVar;
        int u0 = d7c.u0(i, z6cVar);
        this.T1 = u0;
        setCursorColor(u0);
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        if (this.Q1) {
            hashSet.add(Integer.valueOf(this.R1));
        }
    }

    @Override // w6c
    public final void updateColors() {
        int u0;
        try {
            if (!this.Q1 || (u0 = d7c.u0(this.R1, this.S1)) == this.T1) {
                return;
            }
            this.T1 = u0;
            setCursorColor(u0);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
