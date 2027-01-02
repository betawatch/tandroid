// default package

import android.util.SparseIntArray;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class d53 extends e53 {
    public final /* synthetic */ byte g;

    public d53() {
        this.g = (byte) 0;
        this.b.put(eve.X5, -14537933);
        this.b.put(eve.b5, -14537933);
        this.b.put(eve.U6, -13616313);
        this.b.put(eve.Y6, -14142917);
        this.b.put(eve.Z6, -8090220);
        this.b.put(eve.Li, -14142917);
        this.b.put(eve.A8, -13616313);
        this.b.put(eve.B8, -14733761);
        this.b.put(eve.z8, -1);
        this.b.put(eve.y8, -1);
        this.b.put(eve.oj, -231982259);
        this.b.put(eve.p6, -11683585);
        this.b.put(eve.o6, -10637330);
        this.b.put(eve.Q6, -12692893);
        this.b.put(eve.c7, -15033089);
    }

    @Override // e53
    public final void k() {
        byte b = this.g;
        SparseIntArray sparseIntArray = this.b;
        switch (b) {
            case 1:
                sparseIntArray.put(eve.X6, 352321535);
                break;
            case 2:
                sparseIntArray.append(eve.b5, -14671840);
                break;
            case 3:
                int i = eve.U6;
                int i2 = eve.b5;
                sparseIntArray.put(i, h(i2));
                sparseIntArray.put(eve.X6, -15264235);
                sparseIntArray.put(eve.Ie, eve.q1(0.45f, -1));
                sparseIntArray.put(eve.c5, 352321535);
                sparseIntArray.put(eve.tf, h(i2));
                break;
        }
    }

    public /* synthetic */ d53(byte b) {
        this.g = b;
    }
}
