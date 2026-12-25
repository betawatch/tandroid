// default package

import java.util.Iterator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class cqa implements tpa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cqa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // tpa
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                xpa xpaVar = new xpa();
                xpaVar.c = ((o86) obj).create(xpaVar, xpaVar);
                return xpaVar;
            default:
                return (Iterator) obj;
        }
    }
}
