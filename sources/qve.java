// default package

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.c0;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qve extends e01 implements xue {
    public int e;
    public final /* synthetic */ c0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qve(c0 c0Var, Context context) {
        super(context);
        this.f = c0Var;
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.Ej));
    }

    @Override // xue
    public final void updateColors() {
        d01 d01Var = this.d;
        if (d01Var != null) {
            try {
                int v0 = eve.v0(null, eve.Ej, false);
                if (v0 != this.e) {
                    this.e = v0;
                    d01Var.setOuterColor(v0);
                    d01Var.invalidate();
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }
}
