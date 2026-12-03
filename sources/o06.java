// default package

import java.util.Map;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
