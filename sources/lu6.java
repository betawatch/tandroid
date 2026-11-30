// default package

import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class lu6 {
    public String a;
    public long b;
    public int c;
    public long d;
    public long e;
    public short[] f;
    public boolean g;
    public float h = 0.0f;
    public float i = 1.0f;

    public static lu6 a(MediaController mediaController, String str, boolean z) {
        TLRPC.TL_document tL_document = mediaController.g1;
        if (tL_document == null) {
            return null;
        }
        lu6 lu6Var = new lu6();
        lu6Var.a = str;
        lu6Var.b = mediaController.w1;
        lu6Var.c = mediaController.m1;
        lu6Var.d = mediaController.l1;
        lu6Var.e = tL_document.id;
        lu6Var.f = mediaController.v1;
        lu6Var.g = z;
        lu6Var.h = 0.0f;
        lu6Var.i = 1.0f;
        return lu6Var;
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
