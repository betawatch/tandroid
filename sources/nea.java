// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class nea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ CharSequence b;
    public final /* synthetic */ k5 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ int h;
    public final /* synthetic */ int n;

    public /* synthetic */ nea(CharSequence charSequence, k5 k5Var, long j, long j2, boolean z, int i, int i2, byte b) {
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
        db7 db7Var;
        TLRPC.TL_forumTopic f;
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
                CharSequence G = tga.G(charSequence);
                int i3 = k5Var.a;
                int t1 = oj7.s1(i3).t1();
                if (G != null && G.length() != 0) {
                    int ceil = (int) Math.ceil(G.length() / t1);
                    char c = 0;
                    int i4 = 1;
                    if (j == 0 || (f = oj7.s1(i3).j4.f(-j2, j)) == null || (message = f.topicStartMessage) == null) {
                        db7Var = null;
                    } else {
                        db7Var = new db7(i3, message, false, false);
                        db7Var.p = true;
                    }
                    int i5 = 0;
                    while (i5 < ceil) {
                        int i6 = i5 + 1;
                        CharSequence[] charSequenceArr = new CharSequence[i4];
                        charSequenceArr[c] = G.subSequence(i5 * t1, Math.min(i6 * t1, G.length()));
                        ArrayList Y = sy6.d0(i3).Y(charSequenceArr, i4, i4);
                        int i7 = i;
                        char c2 = c;
                        boolean z2 = i4;
                        int i8 = ceil;
                        CharSequence charSequence2 = G;
                        int i9 = i2;
                        int i10 = t1;
                        db7 db7Var2 = db7Var;
                        rga b = rga.b(charSequenceArr[c].toString(), j2, db7Var2, db7Var, null, true, null, null, null, z, i7, i9, null, false);
                        b.w = Y;
                        if (i5 == 0) {
                            b.Q = 0L;
                        }
                        tga.B(i3).q0(b);
                        G = charSequence2;
                        db7Var = db7Var2;
                        i = i7;
                        i2 = i9;
                        i5 = i6;
                        t1 = i10;
                        c = c2;
                        i4 = z2;
                        ceil = i8;
                    }
                    break;
                }
                break;
            case 1:
                Utilities.d.b(new nea(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 2));
                break;
            default:
                bm.f3(new nea(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
                break;
        }
    }
}
