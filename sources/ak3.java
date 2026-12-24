// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ak3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ ak3(om3 om3Var, int i, long j, TLRPC.Chat chat, boolean z, boolean z2) {
        this.f = om3Var;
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
                ((om3) this.f).K4(this.e, this.b, (TLRPC.Chat) this.h, this.c, this.d);
                return;
            default:
                swa swaVar = (swa) this.f;
                long j = this.b;
                boolean z = this.c;
                boolean z2 = this.d;
                String str = (String) this.h;
                int i = this.e;
                synchronized (swaVar) {
                    if (j > swaVar.e) {
                        swaVar.e = j;
                        swaVar.z().edit().putLong("simb_seq", swaVar.e).commit();
                    }
                }
                swaVar.O.i = swaVar.j("login");
                if (z) {
                    if (z2 || swaVar.q(swaVar.a())) {
                        if (!TextUtils.equals(str, swaVar.a())) {
                            i = -1;
                        }
                        swaVar.N = i;
                        swaVar.J = z2;
                        swaVar.u(null);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ak3(swa swaVar, long j, boolean z, boolean z2, String str, int i) {
        this.f = swaVar;
        this.b = j;
        this.c = z;
        this.d = z2;
        this.h = str;
        this.e = i;
    }
}
