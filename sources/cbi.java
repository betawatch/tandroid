// default package

import java.io.Serializable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class cbi {
    public static nib a(nib nibVar) {
        return !(nibVar instanceof pib) ? nibVar instanceof oib ? nibVar : nibVar instanceof Serializable ? new oib(nibVar) : new pib(nibVar) : nibVar;
    }
}
