// default package

import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class rk extends EditTextBoldCursor implements tue {
    public boolean Q1;
    public int R1;
    public wue S1;
    public int T1;

    public final void B(int i, wue wueVar) {
        this.Q1 = true;
        this.R1 = i;
        this.S1 = wueVar;
        int u0 = ave.u0(i, wueVar);
        this.T1 = u0;
        setCursorColor(u0);
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        if (this.Q1) {
            hashSet.add(Integer.valueOf(this.R1));
        }
    }

    @Override // tue
    public final void updateColors() {
        int u0;
        try {
            if (!this.Q1 || (u0 = ave.u0(this.R1, this.S1)) == this.T1) {
                return;
            }
            this.T1 = u0;
            setCursorColor(u0);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
