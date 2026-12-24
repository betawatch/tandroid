// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class jua {
    public final int a;
    public final int b;
    public final iua c;
    public final /* synthetic */ kua d;

    public jua(kua kuaVar, Context context, int i) {
        this.d = kuaVar;
        this.b = i;
        int i2 = kuaVar.a2;
        kuaVar.a2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new iua(this, context, i);
    }
}
