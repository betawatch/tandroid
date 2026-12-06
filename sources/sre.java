// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class sre {
    public static Exception a(i1 i1Var, String str, Exception exc) {
        if (exc instanceof u33) {
            return new u33(i1Var, str);
        }
        if (exc instanceof cz4) {
            return new cz4(i1Var, str);
        }
        throw new su4();
    }
}
