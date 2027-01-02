// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class o4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ CharSequence b;
    public final /* synthetic */ l5 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ int h;
    public final /* synthetic */ int n;

    public /* synthetic */ o4a(CharSequence charSequence, l5 l5Var, long j, long j2, boolean z, int i, int i2, byte b) {
        this.a = b;
        this.b = charSequence;
        this.c = l5Var;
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
        n57 n57Var;
        xvb g;
        a9c a9cVar;
        switch (this.a) {
            case 0:
                CharSequence charSequence = this.b;
                l5 l5Var = this.c;
                long j = this.d;
                long j2 = this.e;
                boolean z = this.f;
                int i = this.h;
                int i2 = this.n;
                CharSequence G = u6a.G(charSequence);
                int i3 = l5Var.a;
                int x1 = rd7.w1(i3).x1();
                if (G != null && G.length() != 0) {
                    int ceil = (int) Math.ceil(G.length() / x1);
                    char c = 0;
                    int i4 = 1;
                    if (j == 0 || (g = rd7.w1(i3).m4.g(-j2, j)) == null || (a9cVar = g.topicStartMessage) == null) {
                        n57Var = null;
                    } else {
                        n57Var = new n57(i3, a9cVar, false, false);
                        n57Var.p = true;
                    }
                    int i5 = 0;
                    while (i5 < ceil) {
                        int i6 = i5 + 1;
                        CharSequence[] charSequenceArr = new CharSequence[i4];
                        charSequenceArr[c] = G.subSequence(i5 * x1, Math.min(i6 * x1, G.length()));
                        ArrayList Z = ut6.e0(i3).Z(charSequenceArr, i4, i4);
                        int i7 = i;
                        char c2 = c;
                        boolean z2 = i4;
                        int i8 = ceil;
                        CharSequence charSequence2 = G;
                        int i9 = i2;
                        int i10 = x1;
                        n57 n57Var2 = n57Var;
                        s6a f = s6a.f(charSequenceArr[c].toString(), j2, n57Var2, n57Var, null, true, null, null, null, z, i7, i9, null, false);
                        f.w = Z;
                        if (i5 == 0) {
                            f.Q = 0L;
                        }
                        u6a.B(i3).q0(f);
                        G = charSequence2;
                        n57Var = n57Var2;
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
                Utilities.d.b(new o4a(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 2));
                break;
            default:
                pm.h3(new o4a(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
                break;
        }
    }
}
