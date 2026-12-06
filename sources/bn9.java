// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class bn9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ en9 b;

    public /* synthetic */ bn9(en9 en9Var, byte b) {
        this.a = b;
        this.b = en9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        en9 en9Var = this.b;
        switch (b) {
            case 0:
                if (en9Var.A2 >= 0) {
                    long uptimeMillis = (en9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && en9Var.isFocused()) {
                        en9Var.postDelayed(this, uptimeMillis);
                        break;
                    } else {
                        int i = en9Var.A2;
                        en9Var.A2 = -1;
                        en9Var.setInputType(i);
                        break;
                    }
                }
                break;
            default:
                if (!svb.h1()) {
                    en9Var.K();
                    break;
                } else {
                    en9Var.postDelayed(this, 100L);
                    break;
                }
        }
    }
}
