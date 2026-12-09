// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qi4 extends na {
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

    public static qi4 b(int i, String str, boolean z) {
        qi4 qi4Var = new qi4(4, false);
        qi4Var.k = i;
        qi4Var.d = str;
        qi4Var.l = z;
        return qi4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static qi4 c(int i, String str, String str2, boolean z) {
        qi4 qi4Var = new qi4(1, false);
        qi4Var.g = z;
        qi4Var.d = str;
        qi4Var.i = str2;
        qi4Var.j = i;
        return qi4Var;
    }

    public static qi4 d(String str) {
        qi4 qi4Var = new qi4(TextUtils.isEmpty(str) ? 3 : 6, false);
        qi4Var.d = str;
        return qi4Var;
    }

    public final boolean equals(Object obj) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2;
        if (this != obj) {
            if (obj == null || qi4.class != obj.getClass()) {
                return false;
            }
            qi4 qi4Var = (qi4) obj;
            int i = this.a;
            if (i != qi4Var.a) {
                return false;
            }
            if (i == 11) {
                if (!TextUtils.equals(this.d, qi4Var.d) || !TextUtils.equals(this.e, qi4Var.e)) {
                    return false;
                }
            } else {
                if ((i == 0 || i == 1 || i == 3 || i == 4) && !TextUtils.equals(this.d, qi4Var.d)) {
                    return false;
                }
                int i2 = this.a;
                if (i2 == 0) {
                    if (this.f != qi4Var.f) {
                        return false;
                    }
                } else if (i2 == 1) {
                    if (this.h != qi4Var.h || !TextUtils.equals(this.i, qi4Var.i) || this.j != qi4Var.j) {
                        return false;
                    }
                } else if (i2 == 7 && (tL_exportedChatlistInvite = this.m) != (tL_exportedChatlistInvite2 = qi4Var.m)) {
                    if (!TextUtils.equals(tL_exportedChatlistInvite.url, tL_exportedChatlistInvite2.url)) {
                        return false;
                    }
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite3 = this.m;
                    boolean z = tL_exportedChatlistInvite3.revoked;
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite4 = qi4Var.m;
                    if (z != tL_exportedChatlistInvite4.revoked || !TextUtils.equals(tL_exportedChatlistInvite3.title, tL_exportedChatlistInvite4.title) || this.m.peers.size() != qi4Var.m.peers.size()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
