// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
