// default package

import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class dk extends EditTextBoldCursor implements c6c {
    public boolean Q1;
    public int R1;
    public f6c S1;
    public int T1;

    public final void B(int i, f6c f6cVar) {
        this.Q1 = true;
        this.R1 = i;
        this.S1 = f6cVar;
        int u0 = j6c.u0(i, f6cVar);
        this.T1 = u0;
        setCursorColor(u0);
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        if (this.Q1) {
            hashSet.add(Integer.valueOf(this.R1));
        }
    }

    @Override // c6c
    public final void updateColors() {
        int u0;
        try {
            if (!this.Q1 || (u0 = j6c.u0(this.R1, this.S1)) == this.T1) {
                return;
            }
            this.T1 = u0;
            setCursorColor(u0);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
