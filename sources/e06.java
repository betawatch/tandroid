// default package

import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class e06 implements lw7 {
    public final /* synthetic */ byte a;

    @Override // u44
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new z44("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                mw7 mw7Var = (mw7) obj2;
                mw7Var.a(s19.f, entry.getKey());
                mw7Var.a(s19.g, entry.getValue());
                return;
            default:
                throw new z44("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
