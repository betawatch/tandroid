// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ch4 extends ja {
    public View.OnClickListener c;
    public String d;
    public String e;
    public boolean f;
    public boolean g;
    public long h;
    public String i;
    public short j;
    public int k;
    public boolean l;
    public TL_chatlists.TL_exportedChatlistInvite m;

    public static ch4 b(int i, String str, boolean z) {
        ch4 ch4Var = new ch4(4, false);
        ch4Var.k = i;
        ch4Var.d = str;
        ch4Var.l = z;
        return ch4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ch4 c(int i, String str, String str2, boolean z) {
        ch4 ch4Var = new ch4(1, false);
        ch4Var.g = z;
        ch4Var.d = str;
        ch4Var.i = str2;
        ch4Var.j = i;
        return ch4Var;
    }

    public static ch4 d(String str) {
        ch4 ch4Var = new ch4(TextUtils.isEmpty(str) ? 3 : 6, false);
        ch4Var.d = str;
        return ch4Var;
    }

    public final boolean equals(Object obj) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2;
        if (this != obj) {
            if (obj == null || ch4.class != obj.getClass()) {
                return false;
            }
            ch4 ch4Var = (ch4) obj;
            int i = this.a;
            if (i != ch4Var.a) {
                return false;
            }
            if (i == 11) {
                if (!TextUtils.equals(this.d, ch4Var.d) || !TextUtils.equals(this.e, ch4Var.e)) {
                    return false;
                }
            } else {
                if ((i == 0 || i == 1 || i == 3 || i == 4) && !TextUtils.equals(this.d, ch4Var.d)) {
                    return false;
                }
                int i2 = this.a;
                if (i2 == 0) {
                    if (this.f != ch4Var.f) {
                        return false;
                    }
                } else if (i2 == 1) {
                    if (this.h != ch4Var.h || !TextUtils.equals(this.i, ch4Var.i) || this.j != ch4Var.j) {
                        return false;
                    }
                } else if (i2 == 7 && (tL_exportedChatlistInvite = this.m) != (tL_exportedChatlistInvite2 = ch4Var.m)) {
                    if (!TextUtils.equals(tL_exportedChatlistInvite.url, tL_exportedChatlistInvite2.url)) {
                        return false;
                    }
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite3 = this.m;
                    boolean z = tL_exportedChatlistInvite3.revoked;
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite4 = ch4Var.m;
                    if (z != tL_exportedChatlistInvite4.revoked || !TextUtils.equals(tL_exportedChatlistInvite3.title, tL_exportedChatlistInvite4.title) || this.m.peers.size() != ch4Var.m.peers.size()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
