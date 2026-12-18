// default package

import android.content.Context;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uo1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ uo1(zw1 zw1Var, int i, int i2, CharacterStyle characterStyle, bf2 bf2Var) {
        this.d = zw1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = bf2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.f;
        byte b2 = this.c;
        int i = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                zw1 zw1Var = (zw1) obj3;
                zw1Var.Bc = i;
                zw1Var.Cc = b2;
                zw1Var.Dc = (CharacterStyle) obj2;
                ((bf2) obj).invalidate();
                break;
            default:
                ybd ybdVar = (ybd) obj;
                cm.f3(new i4d((bcd) obj3, new xbd(((Context) obj2).getApplicationContext(), i, b2, ybdVar), ybdVar, (byte) 8));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ uo1(bcd bcdVar, Context context, int i, int i2, ybd ybdVar) {
        this.d = bcdVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = ybdVar;
    }
}
