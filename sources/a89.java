// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class a89 {
    public final TLObject a;
    public final long b;
    public int c;

    public a89(int i, TLObject tLObject) {
        this.a = tLObject;
        this.c = i;
        if (tLObject instanceof s8d) {
            this.b = ((s8d) tLObject).id;
        } else if (tLObject instanceof iqb) {
            this.b = -((iqb) tLObject).id;
        }
    }
}
