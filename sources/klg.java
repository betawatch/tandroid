// default package

import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class klg implements lw7 {
    public static final /* synthetic */ klg b = new klg(0);
    public static final /* synthetic */ klg c = new klg(1);
    public static final /* synthetic */ klg d = new klg(2);
    public static final /* synthetic */ klg e = new klg(3);
    public static final /* synthetic */ klg f = new klg(4);
    public static final /* synthetic */ klg g = new klg(5);
    public static final /* synthetic */ klg h = new klg(6);
    public static final /* synthetic */ klg i = new klg(7);
    public final /* synthetic */ byte a;

    public /* synthetic */ klg(byte b2) {
        this.a = b2;
    }

    @Override // u44
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                mw7 mw7Var = (mw7) obj2;
                mw7Var.a(qlg.f, entry.getKey());
                mw7Var.a(qlg.g, entry.getValue());
                return;
            case 1:
                throw new z44("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                mw7 mw7Var2 = (mw7) obj2;
                mw7Var2.a(hmg.f, entry2.getKey());
                mw7Var2.a(hmg.g, entry2.getValue());
                return;
            case 3:
                throw new z44("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                mw7 mw7Var3 = (mw7) obj2;
                mw7Var3.a(ewg.f, entry3.getKey());
                mw7Var3.a(ewg.g, entry3.getValue());
                return;
            case 5:
                throw new z44("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                mw7 mw7Var4 = (mw7) obj2;
                mw7Var4.a(hyg.f, entry4.getKey());
                mw7Var4.a(hyg.g, entry4.getValue());
                return;
            default:
                throw new z44("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
