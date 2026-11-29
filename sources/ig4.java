// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ig4 extends ka {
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

    public static ig4 b(int i, String str, boolean z) {
        ig4 ig4Var = new ig4(4, false);
        ig4Var.k = i;
        ig4Var.d = str;
        ig4Var.l = z;
        return ig4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ig4 c(int i, String str, String str2, boolean z) {
        ig4 ig4Var = new ig4(1, false);
        ig4Var.g = z;
        ig4Var.d = str;
        ig4Var.i = str2;
        ig4Var.j = i;
        return ig4Var;
    }

    public static ig4 d(String str) {
        ig4 ig4Var = new ig4(TextUtils.isEmpty(str) ? 3 : 6, false);
        ig4Var.d = str;
        return ig4Var;
    }

    public final boolean equals(Object obj) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2;
        if (this != obj) {
            if (obj == null || ig4.class != obj.getClass()) {
                return false;
            }
            ig4 ig4Var = (ig4) obj;
            int i = this.a;
            if (i != ig4Var.a) {
                return false;
            }
            if (i == 11) {
                if (!TextUtils.equals(this.d, ig4Var.d) || !TextUtils.equals(this.e, ig4Var.e)) {
                    return false;
                }
            } else {
                if ((i == 0 || i == 1 || i == 3 || i == 4) && !TextUtils.equals(this.d, ig4Var.d)) {
                    return false;
                }
                int i2 = this.a;
                if (i2 == 0) {
                    if (this.f != ig4Var.f) {
                        return false;
                    }
                } else if (i2 == 1) {
                    if (this.h != ig4Var.h || !TextUtils.equals(this.i, ig4Var.i) || this.j != ig4Var.j) {
                        return false;
                    }
                } else if (i2 == 7 && (tL_exportedChatlistInvite = this.m) != (tL_exportedChatlistInvite2 = ig4Var.m)) {
                    if (!TextUtils.equals(tL_exportedChatlistInvite.url, tL_exportedChatlistInvite2.url)) {
                        return false;
                    }
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite3 = this.m;
                    boolean z = tL_exportedChatlistInvite3.revoked;
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite4 = ig4Var.m;
                    if (z != tL_exportedChatlistInvite4.revoked || !TextUtils.equals(tL_exportedChatlistInvite3.title, tL_exportedChatlistInvite4.title) || this.m.peers.size() != ig4Var.m.peers.size()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
