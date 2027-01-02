// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m6a implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ m6a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                pm.h3(new mr8((Object) this, tLObject, obj, bvbVar, (byte) 18));
                break;
            case 1:
                pm.h3(new iy9((Object) this, obj, (byte) 7));
                break;
            case 2:
                pm.h3(new qv8(this, bvbVar, (vfe) obj, (byte) 27));
                break;
            case 3:
                pm.h3(new qv8(this, tLObject, (Runnable) obj, (byte) 28));
                break;
            default:
                pm.h3(new mr8(this, bvbVar, (zle) obj, tLObject));
                break;
        }
    }
}
