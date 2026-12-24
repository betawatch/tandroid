// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tn3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ tn3(gq3 gq3Var, int i, long j, TLRPC.Chat chat, boolean z, boolean z2) {
        this.f = gq3Var;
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
                ((gq3) this.f).R4(this.e, this.b, (TLRPC.Chat) this.h, this.c, this.d);
                return;
            default:
                k4b k4bVar = (k4b) this.f;
                long j = this.b;
                boolean z = this.c;
                boolean z2 = this.d;
                String str = (String) this.h;
                int i = this.e;
                synchronized (k4bVar) {
                    if (j > k4bVar.e) {
                        k4bVar.e = j;
                        k4bVar.z().edit().putLong("simb_seq", k4bVar.e).commit();
                    }
                }
                k4bVar.R.i = k4bVar.j("login");
                if (z) {
                    if (z2 || k4bVar.q(k4bVar.a())) {
                        if (!TextUtils.equals(str, k4bVar.a())) {
                            i = -1;
                        }
                        k4bVar.Q = i;
                        k4bVar.M = z2;
                        k4bVar.u(null);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ tn3(k4b k4bVar, long j, boolean z, boolean z2, String str, int i) {
        this.f = k4bVar;
        this.b = j;
        this.c = z;
        this.d = z2;
        this.h = str;
        this.e = i;
    }
}
