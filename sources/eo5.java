// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class eo5 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ eo5(int i, String str, boolean z) {
        this.c = i;
        this.b = str;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        int i = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                jq7.f(i).k(jq7.X1, str, Boolean.valueOf(z));
                break;
            default:
                i9g i9gVar = (i9g) l9g.a.get(str);
                if (i9gVar != null && i9gVar.v != null) {
                    if (!l9g.g.contains(i9gVar)) {
                        i9gVar.M = i;
                        i9gVar.N = z;
                        ArrayList arrayList = l9g.f;
                        arrayList.remove(i9gVar);
                        arrayList.add(i9gVar);
                        l9g.o();
                        break;
                    } else {
                        i9gVar.M = i;
                        i9gVar.v.m(i);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ eo5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
