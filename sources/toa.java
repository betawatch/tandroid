// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class toa {
    public final int a;
    public final int b;
    public final soa c;
    public final roa d;
    public final /* synthetic */ uoa e;

    public toa(uoa uoaVar, Context context, int i) {
        this.e = uoaVar;
        this.b = i;
        int i2 = uoaVar.o2;
        uoaVar.o2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new soa(this, context, i);
        this.d = new roa(uoaVar, context, i, false);
    }
}
