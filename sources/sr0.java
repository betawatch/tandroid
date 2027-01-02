// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sr0 extends rr0 {
    public final v7c a;

    public sr0(v7c v7cVar) {
        this.a = v7cVar;
    }

    @Override // rr0
    public final int a() {
        s7c s7cVar = this.a.style;
        if (s7cVar == null) {
            return 1;
        }
        if (s7cVar.bg_success) {
            return 3;
        }
        if (s7cVar.bg_danger) {
            return 4;
        }
        return s7cVar.bg_primary ? 2 : 1;
    }

    @Override // rr0
    public final long b() {
        s7c s7cVar = this.a.style;
        if (s7cVar != null) {
            return s7cVar.icon;
        }
        return 0L;
    }

    @Override // rr0
    public final String d() {
        return this.a.text;
    }
}
