// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class rn3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ rn3(eq3 eq3Var, int i, long j, TLRPC.Chat chat, boolean z, boolean z2) {
        this.f = eq3Var;
        this.e = i;
        this.b = j;
        this.h = chat;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((eq3) this.f).R4(this.e, this.b, (TLRPC.Chat) this.h, this.c, this.d);
                return;
            default:
                k3b k3bVar = (k3b) this.f;
                long j = this.b;
                boolean z = this.c;
                boolean z2 = this.d;
                String str = (String) this.h;
                int i = this.e;
                synchronized (k3bVar) {
                    if (j > k3bVar.e) {
                        k3bVar.e = j;
                        k3bVar.z().edit().putLong("simb_seq", k3bVar.e).commit();
                    }
                }
                k3bVar.R.i = k3bVar.j("login");
                if (z) {
                    if (z2 || k3bVar.q(k3bVar.a())) {
                        if (!TextUtils.equals(str, k3bVar.a())) {
                            i = -1;
                        }
                        k3bVar.Q = i;
                        k3bVar.M = z2;
                        k3bVar.u(null);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ rn3(k3b k3bVar, long j, boolean z, boolean z2, String str, int i) {
        this.f = k3bVar;
        this.b = j;
        this.c = z;
        this.d = z2;
        this.h = str;
        this.e = i;
    }
}
