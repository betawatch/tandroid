// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class lk3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ lk3(an3 an3Var, int i, long j, bxb bxbVar, boolean z, boolean z2) {
        this.f = an3Var;
        this.e = i;
        this.b = j;
        this.h = bxbVar;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((an3) this.f).R4(this.e, this.b, (bxb) this.h, this.c, this.d);
                return;
            default:
                yua yuaVar = (yua) this.f;
                long j = this.b;
                boolean z = this.c;
                boolean z2 = this.d;
                String str = (String) this.h;
                int i = this.e;
                synchronized (yuaVar) {
                    if (j > yuaVar.e) {
                        yuaVar.e = j;
                        yuaVar.z().edit().putLong("simb_seq", yuaVar.e).commit();
                    }
                }
                yuaVar.R.i = yuaVar.j("login");
                if (z) {
                    if (z2 || yuaVar.q(yuaVar.a())) {
                        if (!TextUtils.equals(str, yuaVar.a())) {
                            i = -1;
                        }
                        yuaVar.Q = i;
                        yuaVar.M = z2;
                        yuaVar.u(null);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ lk3(yua yuaVar, long j, boolean z, boolean z2, String str, int i) {
        this.f = yuaVar;
        this.b = j;
        this.c = z;
        this.d = z2;
        this.h = str;
        this.e = i;
    }
}
