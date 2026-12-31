// default package

import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class il7 {
    public final e8f a;
    public final n8f b;
    public final m8f c;
    public final hdf d;
    public final boolean e;
    public final boolean f;
    public int g;
    public qq4 h;

    public il7(e8f e8fVar, n8f n8fVar, m8f m8fVar) {
        this.a = e8fVar;
        this.b = n8fVar;
        this.c = m8fVar;
        int i = e8fVar.b;
        qq4 qq4Var = e8fVar.g;
        this.e = i == 2;
        this.f = Objects.equals(qq4Var.t, "application/x-itut-t35");
        this.d = "audio/true-hd".equals(qq4Var.t) ? new hdf() : null;
    }
}
