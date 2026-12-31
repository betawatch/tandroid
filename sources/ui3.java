// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ui3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ ui3(jl3 jl3Var, int i, long j, iqb iqbVar, boolean z, boolean z2) {
        this.f = jl3Var;
        this.e = i;
        this.b = j;
        this.h = iqbVar;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((jl3) this.f).R4(this.e, this.b, (iqb) this.h, this.c, this.d);
                return;
            default:
                hoa hoaVar = (hoa) this.f;
                long j = this.b;
                boolean z = this.c;
                boolean z2 = this.d;
                String str = (String) this.h;
                int i = this.e;
                synchronized (hoaVar) {
                    if (j > hoaVar.e) {
                        hoaVar.e = j;
                        hoaVar.z().edit().putLong("simb_seq", hoaVar.e).commit();
                    }
                }
                hoaVar.R.i = hoaVar.j("login");
                if (z) {
                    if (z2 || hoaVar.q(hoaVar.a())) {
                        if (!TextUtils.equals(str, hoaVar.a())) {
                            i = -1;
                        }
                        hoaVar.Q = i;
                        hoaVar.M = z2;
                        hoaVar.u(null);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ui3(hoa hoaVar, long j, boolean z, boolean z2, String str, int i) {
        this.f = hoaVar;
        this.b = j;
        this.c = z;
        this.d = z2;
        this.h = str;
        this.e = i;
    }
}
