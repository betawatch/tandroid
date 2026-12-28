// default package

import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class pk extends EditTextBoldCursor implements tie {
    public boolean Q1;
    public int R1;
    public wie S1;
    public int T1;

    public final void B(int i, wie wieVar) {
        this.Q1 = true;
        this.R1 = i;
        this.S1 = wieVar;
        int u0 = aje.u0(i, wieVar);
        this.T1 = u0;
        setCursorColor(u0);
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        if (this.Q1) {
            hashSet.add(Integer.valueOf(this.R1));
        }
    }

    @Override // tie
    public final void updateColors() {
        int u0;
        try {
            if (!this.Q1 || (u0 = aje.u0(this.R1, this.S1)) == this.T1) {
                return;
            }
            this.T1 = u0;
            setCursorColor(u0);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
