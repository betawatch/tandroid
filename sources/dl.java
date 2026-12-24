// default package

import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class dl extends EditTextBoldCursor implements e8c {
    public boolean Q1;
    public int R1;
    public h8c S1;
    public int T1;

    public final void B(int i, h8c h8cVar) {
        this.Q1 = true;
        this.R1 = i;
        this.S1 = h8cVar;
        int u0 = l8c.u0(i, h8cVar);
        this.T1 = u0;
        setCursorColor(u0);
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        if (this.Q1) {
            hashSet.add(Integer.valueOf(this.R1));
        }
    }

    @Override // e8c
    public final void updateColors() {
        int u0;
        try {
            if (!this.Q1 || (u0 = l8c.u0(this.R1, this.S1)) == this.T1) {
                return;
            }
            this.T1 = u0;
            setCursorColor(u0);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
