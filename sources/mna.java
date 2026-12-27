// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class mna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ CharSequence b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ int h;
    public final /* synthetic */ int n;

    public /* synthetic */ mna(CharSequence charSequence, k5 k5Var, long j, long j2, boolean z, int i, int i2, byte b) {
        this.a = b;
        this.b = charSequence;
        this.c = k5Var;
        this.d = j;
        this.e = j2;
        this.f = z;
        this.h = i;
        this.n = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v3 */
    @Override // java.lang.Runnable
    public final void run() {
        vh7 vh7Var;
        TLRPC.TL_forumTopic g;
        TLRPC.Message message;
        switch (this.a) {
            case 0:
                CharSequence charSequence = this.b;
                k5 k5Var = this.c;
                long j = this.d;
                long j2 = this.e;
                boolean z = this.f;
                int i = this.h;
                int i2 = this.n;
                CharSequence G = wpa.G(charSequence);
                int i3 = k5Var.a;
                int x1 = kq7.w1(i3).x1();
                if (G != null && G.length() != 0) {
                    int ceil = (int) Math.ceil(G.length() / x1);
                    char c = 0;
                    int i4 = 1;
                    if (j == 0 || (g = kq7.w1(i3).m4.g(-j2, j)) == null || (message = g.topicStartMessage) == null) {
                        vh7Var = null;
                    } else {
                        vh7Var = new vh7(i3, message, false, false);
                        vh7Var.p = true;
                    }
                    int i5 = 0;
                    while (i5 < ceil) {
                        int i6 = i5 + 1;
                        CharSequence[] charSequenceArr = new CharSequence[i4];
                        charSequenceArr[c] = G.subSequence(i5 * x1, Math.min(i6 * x1, G.length()));
                        ArrayList Z = q57.e0(i3).Z(charSequenceArr, i4, i4);
                        int i7 = i;
                        char c2 = c;
                        boolean z2 = i4;
                        int i8 = ceil;
                        CharSequence charSequence2 = G;
                        int i9 = i2;
                        int i10 = x1;
                        vh7 vh7Var2 = vh7Var;
                        upa b = upa.b(charSequenceArr[c].toString(), j2, vh7Var2, vh7Var, null, true, null, null, null, z, i7, i9, null, false);
                        b.w = Z;
                        if (i5 == 0) {
                            b.Q = 0L;
                        }
                        wpa.B(i3).q0(b);
                        G = charSequence2;
                        vh7Var = vh7Var2;
                        i = i7;
                        i2 = i9;
                        i5 = i6;
                        x1 = i10;
                        c = c2;
                        i4 = z2;
                        ceil = i8;
                    }
                    break;
                }
                break;
            case 1:
                Utilities.d.b(new mna(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 2));
                break;
            default:
                an.h3(new mna(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
                break;
        }
    }
}
