// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class iqe {
    public static final iqe e = new iqe(false, new fqe(TLObject.FLAG_31, -2147483647), kqe.a0, 0.0f);
    public final boolean a;
    public final fqe b;
    public final xpe c;
    public final float d;

    public iqe(boolean z, fqe fqeVar, xpe xpeVar, float f) {
        this.a = z;
        this.b = fqeVar;
        this.c = xpeVar;
        this.d = f;
    }

    public final xpe a(boolean z) {
        xpe xpeVar = kqe.a0;
        xpe xpeVar2 = this.c;
        return xpeVar2 != xpeVar ? xpeVar2 : this.d == 0.0f ? z ? kqe.b0 : kqe.c0 : kqe.d0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || iqe.class != obj.getClass()) {
            return false;
        }
        iqe iqeVar = (iqe) obj;
        return this.c.equals(iqeVar.c) && this.b.equals(iqeVar.b);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
