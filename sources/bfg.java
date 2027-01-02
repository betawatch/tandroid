// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bfg extends ugi {
    public final WeakReference a;

    public bfg(cfg cfgVar) {
        this.a = new WeakReference(cfgVar);
    }

    @Override // ugi
    public final void a() {
        cfg cfgVar = (cfg) this.a.get();
        if (cfgVar == null) {
            return;
        }
        cfgVar.g();
    }
}
