// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class e08 implements xkc {
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.TL_textWithEntities d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ ewb f;
    public final /* synthetic */ zza g;
    public final /* synthetic */ m41 h;
    public final /* synthetic */ a0b i;
    public final /* synthetic */ b0b j;

    public /* synthetic */ e08(Context context, int i, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, ewb ewbVar, zza zzaVar, m41 m41Var, a0b a0bVar, b0b b0bVar) {
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = ewbVar;
        this.g = zzaVar;
        this.h = m41Var;
        this.i = a0bVar;
        this.j = b0bVar;
    }

    @Override // xkc
    public final void a(Object obj) {
        b0b b0bVar = this.j;
        q08.d(this.a, this.b, (TL_stars.TL_starGiftUnique) obj, this.c, this.d, this.e, this.f, this.g, this.h, this.i, b0bVar);
    }
}
