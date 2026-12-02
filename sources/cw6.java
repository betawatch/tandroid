// default package

import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class cw6 {
    public String a;
    public long b;
    public int c;
    public long d;
    public long e;
    public short[] f;
    public boolean g;
    public float h = 0.0f;
    public float i = 1.0f;

    public static cw6 a(MediaController mediaController, String str, boolean z) {
        TLRPC.TL_document tL_document = mediaController.g1;
        if (tL_document == null) {
            return null;
        }
        cw6 cw6Var = new cw6();
        cw6Var.a = str;
        cw6Var.b = mediaController.w1;
        cw6Var.c = mediaController.m1;
        cw6Var.d = mediaController.l1;
        cw6Var.e = tL_document.id;
        cw6Var.f = mediaController.v1;
        cw6Var.g = z;
        cw6Var.h = 0.0f;
        cw6Var.i = 1.0f;
        return cw6Var;
    }

    public final String toString() {
        char[] cArr = new char[this.f.length];
        int i = 0;
        while (true) {
            short[] sArr = this.f;
            if (i >= sArr.length) {
                return "@" + this.a + "\n" + this.b + "\n" + this.c + "\n" + this.d + "\n" + (this.g ? 1 : 0) + ";" + this.h + ";" + this.i + "\n" + new String(cArr);
            }
            cArr[i] = (char) sArr[i];
            i++;
        }
    }
}
