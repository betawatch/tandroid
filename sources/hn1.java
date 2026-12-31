// default package

import android.content.Context;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class hn1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ hn1(wu1 wu1Var, int i, int i2, CharacterStyle characterStyle, hc2 hc2Var) {
        this.d = wu1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = hc2Var;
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
                wu1 wu1Var = (wu1) obj3;
                wu1Var.Gc = i;
                wu1Var.Hc = b2;
                wu1Var.Ic = (CharacterStyle) obj2;
                ((hc2) obj).invalidate();
                break;
            default:
                zzf zzfVar = (zzf) obj;
                pm.h3(new gmf((c0g) obj3, new yzf(((Context) obj2).getApplicationContext(), i, b2, zzfVar), zzfVar, (byte) 15));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ hn1(c0g c0gVar, Context context, int i, int i2, zzf zzfVar) {
        this.d = c0gVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = zzfVar;
    }
}
