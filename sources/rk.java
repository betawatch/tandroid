// default package

import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class rk extends EditTextBoldCursor implements xue {
    public boolean Q1;
    public int R1;
    public ave S1;
    public int T1;

    public final void B(int i, ave aveVar) {
        this.Q1 = true;
        this.R1 = i;
        this.S1 = aveVar;
        int u0 = eve.u0(i, aveVar);
        this.T1 = u0;
        setCursorColor(u0);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        if (this.Q1) {
            hashSet.add(Integer.valueOf(this.R1));
        }
    }

    @Override // xue
    public final void updateColors() {
        int u0;
        try {
            if (!this.Q1 || (u0 = eve.u0(this.R1, this.S1)) == this.T1) {
                return;
            }
            this.T1 = u0;
            setCursorColor(u0);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
