// default package

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.c0;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class nje extends t01 implements tie {
    public int e;
    public final /* synthetic */ c0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nje(c0 c0Var, Context context) {
        super(context);
        this.f = c0Var;
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.Ej));
    }

    @Override // tie
    public final void updateColors() {
        s01 s01Var = this.d;
        if (s01Var != null) {
            try {
                int v0 = aje.v0(null, aje.Ej, false);
                if (v0 != this.e) {
                    this.e = v0;
                    s01Var.setOuterColor(v0);
                    s01Var.invalidate();
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }
}
