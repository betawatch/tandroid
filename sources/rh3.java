// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ rh3(dk3 dk3Var, int i, long j, jlb jlbVar, boolean z, boolean z2) {
        this.f = dk3Var;
        this.e = i;
        this.b = j;
        this.h = jlbVar;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((dk3) this.f).R4(this.e, this.b, (jlb) this.h, this.c, this.d);
                return;
            default:
                lja ljaVar = (lja) this.f;
                long j = this.b;
                boolean z = this.c;
                boolean z2 = this.d;
                String str = (String) this.h;
                int i = this.e;
                synchronized (ljaVar) {
                    if (j > ljaVar.e) {
                        ljaVar.e = j;
                        ljaVar.z().edit().putLong("simb_seq", ljaVar.e).commit();
                    }
                }
                ljaVar.R.i = ljaVar.j("login");
                if (z) {
                    if (z2 || ljaVar.q(ljaVar.a())) {
                        if (!TextUtils.equals(str, ljaVar.a())) {
                            i = -1;
                        }
                        ljaVar.Q = i;
                        ljaVar.M = z2;
                        ljaVar.u(null);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ rh3(lja ljaVar, long j, boolean z, boolean z2, String str, int i) {
        this.f = ljaVar;
        this.b = j;
        this.c = z;
        this.d = z2;
        this.h = str;
        this.e = i;
    }
}
