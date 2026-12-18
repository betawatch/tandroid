// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qz7 {
    public final long a;
    public final TLRPC.TL_sponsoredMessage b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public String i;
    public boolean j;
    public boolean k;

    public qz7(TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        long j = w1e.b;
        w1e.b = 1 + j;
        this.a = j;
        this.b = tL_sponsoredMessage;
        String str = tL_sponsoredMessage.title;
        this.c = str == null ? "" : str;
        String str2 = tL_sponsoredMessage.message;
        this.d = str2 == null ? "" : str2;
        String str3 = tL_sponsoredMessage.button_text;
        this.e = str3 != null ? str3 : "";
        this.f = tL_sponsoredMessage.url;
        this.g = tL_sponsoredMessage.sponsor_info;
        this.h = tL_sponsoredMessage.additional_info;
    }
}
