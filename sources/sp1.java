// default package

import android.content.Context;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sp1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ sp1(yx1 yx1Var, int i, int i2, CharacterStyle characterStyle, eg2 eg2Var) {
        this.d = yx1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = eg2Var;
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
                yx1 yx1Var = (yx1) obj3;
                yx1Var.Fc = i;
                yx1Var.Gc = b2;
                yx1Var.Hc = (CharacterStyle) obj2;
                ((eg2) obj).invalidate();
                break;
            default:
                led ledVar = (led) obj;
                cn.g3(new d0d((oed) obj3, new ked(((Context) obj2).getApplicationContext(), i, b2, ledVar), ledVar, (byte) 16));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ sp1(oed oedVar, Context context, int i, int i2, led ledVar) {
        this.d = oedVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = ledVar;
    }
}
