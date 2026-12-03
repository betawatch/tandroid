// default package

import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class qj extends EditTextBoldCursor implements ptb {
    public boolean N1;
    public int O1;
    public stb P1;
    public int Q1;

    public final void B(int i, stb stbVar) {
        this.N1 = true;
        this.O1 = i;
        this.P1 = stbVar;
        int v0 = wtb.v0(i, stbVar);
        this.Q1 = v0;
        setCursorColor(v0);
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        if (this.N1) {
            hashSet.add(Integer.valueOf(this.O1));
        }
    }

    @Override // ptb
    public final void updateColors() {
        int v0;
        try {
            if (!this.N1 || (v0 = wtb.v0(this.O1, this.P1)) == this.Q1) {
                return;
            }
            this.Q1 = v0;
            setCursorColor(v0);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
