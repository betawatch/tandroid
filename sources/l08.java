// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class l08 {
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

    public l08(TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        long j = hmf.b;
        hmf.b = 1 + j;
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
