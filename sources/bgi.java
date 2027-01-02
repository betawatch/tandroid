// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class bgi {
    public static final u7a a(u7a u7aVar, hjh hjhVar) {
        u7aVar.getClass();
        hjhVar.getClass();
        if (!mt5.a(u7aVar.e(), w7a.b)) {
            return u7aVar.isInline() ? a(u7aVar.i(0), hjhVar) : u7aVar;
        }
        cqh.a(u7aVar);
        return u7aVar;
    }

    public static final kcg b(ay5 ay5Var, u7a u7aVar) {
        u7aVar.getClass();
        lai e = u7aVar.e();
        if (e instanceof fl8) {
            return kcg.f;
        }
        if (mt5.a(e, hbb.c)) {
            return kcg.d;
        }
        if (!mt5.a(e, hbb.d)) {
            return kcg.c;
        }
        u7a a = a(u7aVar.i(0), ay5Var.b);
        lai e2 = a.e();
        if ((e2 instanceof so8) || mt5.a(e2, w7a.c)) {
            return kcg.e;
        }
        throw new gy5("Value of type '" + a.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + a.e() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }
}
