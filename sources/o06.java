// default package

import java.util.Map;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class o06 implements xv7 {
    public final /* synthetic */ byte a;

    @Override // o54
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new r54("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                yv7 yv7Var = (yv7) obj2;
                yv7Var.a(a29.f, entry.getKey());
                yv7Var.a(a29.g, entry.getValue());
                return;
            default:
                throw new r54("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
