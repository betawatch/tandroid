// default package

import java.io.Serializable;
import org.json.JSONArray;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class d75 implements qjf {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ e85 b;
    public final /* synthetic */ y1d c;
    public final /* synthetic */ String d;
    public final /* synthetic */ byte[] e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ d75(e85 e85Var, de2 de2Var, y1d y1dVar, String str, byte[] bArr, JSONArray jSONArray, v8d v8dVar) {
        this.b = e85Var;
        this.f = de2Var;
        this.c = y1dVar;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = v8dVar;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        e85 e85Var = this.b;
        switch (b) {
            case 0:
                m55 m55Var = (m55) this.f;
                z55 z55Var = (z55) this.g;
                y1d y1dVar = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                a85 a85Var = (a85) this.h;
                jvd jvdVar = (jvd) obj;
                bvb bvbVar = (bvb) obj2;
                e85Var.getClass();
                if (bvbVar == null && jvdVar != null) {
                    Utilities.e.b(new bp0((Object) e85Var, (Object) z55Var, (Object) y1dVar, (Serializable) str, (Object) bArr, (Object) a85Var, (Object) jvdVar, (Object) m55Var, (byte) 4));
                    break;
                } else {
                    m55Var.a(e85.z(bvbVar, "registerKey"));
                    break;
                }
            default:
                de2 de2Var = (de2) this.f;
                y1d y1dVar2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                v8d v8dVar = (v8d) this.h;
                z55 z55Var2 = (z55) obj;
                String str3 = (String) obj2;
                e85Var.getClass();
                if (str3 == null && z55Var2 != null) {
                    z55 b2 = z55Var2.b();
                    Utilities.e.b(new bp0((Object) e85Var, (Object) b2, (Object) y1dVar2, (Serializable) str2, (Object) bArr2, (Object) jSONArray, (Object) v8dVar, (Object) new de2(b2, de2Var, (byte) 24), (byte) 5));
                    break;
                } else {
                    if (str3 == null) {
                        str3 = "Recovery phrase is unavailable";
                    }
                    de2Var.a(null, str3);
                    break;
                }
        }
    }

    public /* synthetic */ d75(e85 e85Var, m55 m55Var, z55 z55Var, y1d y1dVar, String str, byte[] bArr, a85 a85Var) {
        this.b = e85Var;
        this.f = m55Var;
        this.g = z55Var;
        this.c = y1dVar;
        this.d = str;
        this.e = bArr;
        this.h = a85Var;
    }
}
