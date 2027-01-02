// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class hg9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kg9 b;

    public /* synthetic */ hg9(kg9 kg9Var, byte b) {
        this.a = b;
        this.b = kg9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kg9 kg9Var = this.b;
        switch (b) {
            case 0:
                if (kg9Var.D2 >= 0) {
                    long uptimeMillis = (kg9Var.C2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && kg9Var.isFocused()) {
                        kg9Var.postDelayed(this, uptimeMillis);
                        break;
                    } else {
                        int i = kg9Var.D2;
                        kg9Var.D2 = -1;
                        kg9Var.setInputType(i);
                        break;
                    }
                }
                break;
            default:
                if (!eve.g1()) {
                    kg9Var.K();
                    break;
                } else {
                    kg9Var.postDelayed(this, 100L);
                    break;
                }
        }
    }
}
