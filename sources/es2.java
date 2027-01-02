// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class es2 extends x7g {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ es2(String str, r7g r7gVar, int i, byte b) {
        super(str, r7gVar, i);
        this.b = b;
    }

    @Override // x7g
    public final void a() {
        byte b = this.b;
        r7g r7gVar = this.a;
        switch (b) {
            case 0:
                try {
                    r7gVar.b();
                    break;
                } catch (s7g e) {
                    mi4 mi4Var = r7gVar.d;
                    mi4Var.i(e);
                    ArrayList arrayList = (ArrayList) mi4Var.I();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        y65 y65Var = (y65) obj;
                        try {
                            try {
                                pm.h3(new er6((Object) y65Var.c, mi4Var.c, y65Var.a, (Object) "connect error: ".concat(z65.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            y65Var.getClass();
                        }
                    }
                    return;
                }
            default:
                r7gVar.d();
                break;
        }
    }
}
