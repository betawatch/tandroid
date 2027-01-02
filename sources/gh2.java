// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class gh2 extends g2 {
    public static final /* synthetic */ ya3 e;

    static {
        u84 u84Var = new u84(gh2.class, "ChunkOffsetBox.java");
        e = u84Var.e(u84Var.d("toString", "com.coremedia.iso.boxes.ChunkOffsetBox", "", "", "java.lang.String"));
    }

    public final String toString() {
        m7g b = u84.b(e, this, this);
        uc9.a().getClass();
        uc9.b(b);
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[entryCount=");
        oya oyaVar = (oya) this;
        op1.q(u84.b(oya.h, oyaVar, oyaVar));
        return dja.k(sb, oyaVar.f.length, "]");
    }
}
