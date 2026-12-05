// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ii4 extends ka {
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

    public static ii4 b(int i, String str, boolean z) {
        ii4 ii4Var = new ii4(4, false);
        ii4Var.k = i;
        ii4Var.d = str;
        ii4Var.l = z;
        return ii4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ii4 c(int i, String str, String str2, boolean z) {
        ii4 ii4Var = new ii4(1, false);
        ii4Var.g = z;
        ii4Var.d = str;
        ii4Var.i = str2;
        ii4Var.j = i;
        return ii4Var;
    }

    public static ii4 d(String str) {
        ii4 ii4Var = new ii4(TextUtils.isEmpty(str) ? 3 : 6, false);
        ii4Var.d = str;
        return ii4Var;
    }

    public final boolean equals(Object obj) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2;
        if (this != obj) {
            if (obj == null || ii4.class != obj.getClass()) {
                return false;
            }
            ii4 ii4Var = (ii4) obj;
            int i = this.a;
            if (i != ii4Var.a) {
                return false;
            }
            if (i == 11) {
                if (!TextUtils.equals(this.d, ii4Var.d) || !TextUtils.equals(this.e, ii4Var.e)) {
                    return false;
                }
            } else {
                if ((i == 0 || i == 1 || i == 3 || i == 4) && !TextUtils.equals(this.d, ii4Var.d)) {
                    return false;
                }
                int i2 = this.a;
                if (i2 == 0) {
                    if (this.f != ii4Var.f) {
                        return false;
                    }
                } else if (i2 == 1) {
                    if (this.h != ii4Var.h || !TextUtils.equals(this.i, ii4Var.i) || this.j != ii4Var.j) {
                        return false;
                    }
                } else if (i2 == 7 && (tL_exportedChatlistInvite = this.m) != (tL_exportedChatlistInvite2 = ii4Var.m)) {
                    if (!TextUtils.equals(tL_exportedChatlistInvite.url, tL_exportedChatlistInvite2.url)) {
                        return false;
                    }
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite3 = this.m;
                    boolean z = tL_exportedChatlistInvite3.revoked;
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite4 = ii4Var.m;
                    if (z != tL_exportedChatlistInvite4.revoked || !TextUtils.equals(tL_exportedChatlistInvite3.title, tL_exportedChatlistInvite4.title) || this.m.peers.size() != ii4Var.m.peers.size()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
