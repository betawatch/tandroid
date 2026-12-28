// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class a5b implements d8f {
    public final /* synthetic */ o5b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ w7f e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ wie g;
    public final /* synthetic */ dwb h;
    public final /* synthetic */ String i;

    public /* synthetic */ a5b(o5b o5bVar, long j, int i, boolean[] zArr, w7f w7fVar, Context context, wie wieVar, dwb dwbVar, String str) {
        this.a = o5bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = w7fVar;
        this.f = context;
        this.g = wieVar;
        this.h = dwbVar;
        this.i = str;
    }

    @Override // d8f
    public final void a(Object obj) {
        d8f d8fVar = (d8f) obj;
        o5b o5bVar = this.a;
        long j = o5bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.d;
        w7f w7fVar = this.e;
        dwb dwbVar = this.h;
        String str = this.i;
        if (j >= j2) {
            o5bVar.Z(str, dwbVar, new s3b(d8fVar, zArr, w7fVar));
            return;
        }
        boolean p5 = gj7.w1(this.c).p5();
        Context context = this.f;
        wie wieVar = this.g;
        if (p5) {
            boolean[] zArr2 = {false};
            h7b h7bVar = new h7b(context, wieVar, j2, 1, dwbVar.title, new xg7((Object) o5bVar, (Object) zArr2, (Object) str, (Object) dwbVar, (Object) zArr, (Object) w7fVar, (Object) d8fVar, (byte) 18), 0L);
            h7bVar.setOnDismissListener(new dw0(o5bVar, d8fVar, zArr2, zArr, w7fVar, (byte) 3));
            h7bVar.show();
            return;
        }
        if (d8fVar != null) {
            d8fVar.a(Boolean.FALSE);
        }
        if (!zArr[0]) {
            w7fVar.a("cancelled", 0L);
            zArr[0] = true;
        }
        o5b.d0(context, wieVar);
    }
}
