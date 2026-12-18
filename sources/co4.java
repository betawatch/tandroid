// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class co4 extends js4 {
    public final /* synthetic */ byte b0;
    public final /* synthetic */ Object c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ co4(byte b, Context context, Object obj) {
        super(context, null);
        this.b0 = b;
        this.c0 = obj;
    }

    @Override // js4
    public final int getColumnsCount() {
        byte b = this.b0;
        Object obj = this.c0;
        switch (b) {
            case 0:
                return ((po4) obj).s;
            default:
                return ((no4) obj).d.s;
        }
    }
}
