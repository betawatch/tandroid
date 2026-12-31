// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class bfg extends teg {
    public final WeakReference c;

    public bfg(dfg dfgVar) {
        super((byte) 1);
        this.c = new WeakReference(dfgVar);
    }

    @Override // teg
    public final void U(xgg xggVar) {
        dfg dfgVar = (dfg) this.c.get();
        if (dfgVar == null) {
            return;
        }
        zeg zegVar = new zeg(this, dfgVar, dfgVar, xggVar);
        efg efgVar = dfgVar.a.e;
        efgVar.sendMessage(efgVar.obtainMessage(1, zegVar));
    }
}
