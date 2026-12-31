// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class g57 extends h94 {
    public final xpa X;
    public final /* synthetic */ l57 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g57(l57 l57Var) {
        super(100, false);
        this.Y = l57Var;
        this.X = new xpa();
    }

    @Override // h94
    public final xpa B1(int i) {
        TLRPC.PhotoSize y;
        d57 d57Var = this.Y.f;
        xpa xpaVar = this.X;
        int i2 = 0;
        xpaVar.c = false;
        if (i == 0) {
            xpaVar.a = this.m;
            xpaVar.b = r0.e.h;
            xpaVar.c = true;
            return xpaVar;
        }
        int i3 = i - 1;
        if (d57Var.I() == null && d57Var.Y == null) {
            i = i3;
        }
        xpaVar.a = 0.0f;
        xpaVar.b = 0.0f;
        Object J = d57Var.J(i);
        if (J instanceof pmb) {
            pmb pmbVar = (pmb) J;
            TLRPC.Document document = pmbVar.document;
            if (document != null) {
                TLRPC.PhotoSize y2 = le4.y(document.thumbs, 90, false, null, false);
                xpaVar.a = y2 != null ? y2.w : 100.0f;
                xpaVar.b = y2 != null ? y2.h : 100.0f;
                while (i2 < pmbVar.document.attributes.size()) {
                    jvb jvbVar = pmbVar.document.attributes.get(i2);
                    if ((jvbVar instanceof ovb) || (jvbVar instanceof qvb)) {
                        xpaVar.a = jvbVar.w;
                        xpaVar.b = jvbVar.h;
                        return xpaVar;
                    }
                    i2++;
                }
            } else if (pmbVar.content != null) {
                while (i2 < pmbVar.content.attributes.size()) {
                    jvb jvbVar2 = pmbVar.content.attributes.get(i2);
                    if ((jvbVar2 instanceof ovb) || (jvbVar2 instanceof qvb)) {
                        xpaVar.a = jvbVar2.w;
                        xpaVar.b = jvbVar2.h;
                        return xpaVar;
                    }
                    i2++;
                }
            } else if (pmbVar.thumb != null) {
                while (i2 < pmbVar.thumb.attributes.size()) {
                    jvb jvbVar3 = pmbVar.thumb.attributes.get(i2);
                    if ((jvbVar3 instanceof ovb) || (jvbVar3 instanceof qvb)) {
                        xpaVar.a = jvbVar3.w;
                        xpaVar.b = jvbVar3.h;
                        return xpaVar;
                    }
                    i2++;
                }
            } else {
                TLRPC.Photo photo = pmbVar.photo;
                if (photo != null && (y = le4.y(photo.sizes, pm.b1(false), false, null, false)) != null) {
                    xpaVar.a = y.w;
                    xpaVar.b = y.h;
                }
            }
        }
        return xpaVar;
    }

    @Override // cc9
    public final int z() {
        d57 d57Var = this.Y.f;
        return (d57Var.I() == null && d57Var.Y == null) ? A() : A() - 1;
    }
}
