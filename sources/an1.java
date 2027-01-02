// default package

import android.content.Context;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class an1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ an1(ku1 ku1Var, int i, int i2, CharacterStyle characterStyle, nb2 nb2Var) {
        this.d = ku1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = nb2Var;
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
                ku1 ku1Var = (ku1) obj3;
                ku1Var.Gc = i;
                ku1Var.Hc = b2;
                ku1Var.Ic = (CharacterStyle) obj2;
                ((nb2) obj).invalidate();
                break;
            default:
                vzf vzfVar = (vzf) obj;
                pm.h3(new gmf((yzf) obj3, new uzf(((Context) obj2).getApplicationContext(), i, b2, vzfVar), vzfVar, (byte) 15));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ an1(yzf yzfVar, Context context, int i, int i2, vzf vzfVar) {
        this.d = yzfVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = vzfVar;
    }
}
