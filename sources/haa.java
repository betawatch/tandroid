// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class haa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jaa b;

    public /* synthetic */ haa(jaa jaaVar, byte b) {
        this.a = b;
        this.b = jaaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jaa jaaVar = this.b;
        switch (b) {
            case 0:
                jaaVar.o = false;
                jaaVar.l = false;
                break;
            case 1:
                jaaVar.o = false;
                break;
            case 2:
                jaaVar.k();
                break;
            case 3:
                jaaVar.g(false);
                break;
            default:
                if (!jaaVar.o) {
                    jaaVar.o = true;
                    ArrayList arrayList = new ArrayList(jaaVar.j);
                    ms7 b0 = ms7.b0(jaaVar.a);
                    b0.a.b(new dg9((Object) jaaVar, (Object) b0, (Object) arrayList, (byte) 18));
                    break;
                }
                break;
        }
    }
}
