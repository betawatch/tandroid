// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ln3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ ln3(yp3 yp3Var, int i, long j, TLRPC.Chat chat, boolean z, boolean z2) {
        this.f = yp3Var;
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
                ((yp3) this.f).R4(this.e, this.b, (TLRPC.Chat) this.h, this.c, this.d);
                return;
            default:
                d3b d3bVar = (d3b) this.f;
                long j = this.b;
                boolean z = this.c;
                boolean z2 = this.d;
                String str = (String) this.h;
                int i = this.e;
                synchronized (d3bVar) {
                    if (j > d3bVar.e) {
                        d3bVar.e = j;
                        d3bVar.z().edit().putLong("simb_seq", d3bVar.e).commit();
                    }
                }
                d3bVar.R.i = d3bVar.j("login");
                if (z) {
                    if (z2 || d3bVar.q(d3bVar.a())) {
                        if (!TextUtils.equals(str, d3bVar.a())) {
                            i = -1;
                        }
                        d3bVar.Q = i;
                        d3bVar.M = z2;
                        d3bVar.u(null);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ln3(d3b d3bVar, long j, boolean z, boolean z2, String str, int i) {
        this.f = d3bVar;
        this.b = j;
        this.c = z;
        this.d = z2;
        this.h = str;
        this.e = i;
    }
}
