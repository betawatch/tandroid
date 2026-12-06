// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ked extends ced {
    public final WeakReference c;

    public ked(med medVar) {
        super((byte) 1);
        this.c = new WeakReference(medVar);
    }

    @Override // ced
    public final void U(fgd fgdVar) {
        med medVar = (med) this.c.get();
        if (medVar == null) {
            return;
        }
        ied iedVar = new ied(this, medVar, medVar, fgdVar);
        ned nedVar = medVar.a.e;
        nedVar.sendMessage(nedVar.obtainMessage(1, iedVar));
    }
}
