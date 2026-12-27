// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class rn4 extends na {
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

    public static rn4 b(int i, String str, boolean z) {
        rn4 rn4Var = new rn4(4, false);
        rn4Var.k = i;
        rn4Var.d = str;
        rn4Var.l = z;
        return rn4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static rn4 c(int i, String str, String str2, boolean z) {
        rn4 rn4Var = new rn4(1, false);
        rn4Var.g = z;
        rn4Var.d = str;
        rn4Var.i = str2;
        rn4Var.j = i;
        return rn4Var;
    }

    public static rn4 d(String str) {
        rn4 rn4Var = new rn4(TextUtils.isEmpty(str) ? 3 : 6, false);
        rn4Var.d = str;
        return rn4Var;
    }

    public final boolean equals(Object obj) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2;
        if (this != obj) {
            if (obj == null || rn4.class != obj.getClass()) {
                return false;
            }
            rn4 rn4Var = (rn4) obj;
            int i = this.a;
            if (i != rn4Var.a) {
                return false;
            }
            if (i == 11) {
                if (!TextUtils.equals(this.d, rn4Var.d) || !TextUtils.equals(this.e, rn4Var.e)) {
                    return false;
                }
            } else {
                if ((i == 0 || i == 1 || i == 3 || i == 4) && !TextUtils.equals(this.d, rn4Var.d)) {
                    return false;
                }
                int i2 = this.a;
                if (i2 == 0) {
                    if (this.f != rn4Var.f) {
                        return false;
                    }
                } else if (i2 == 1) {
                    if (this.h != rn4Var.h || !TextUtils.equals(this.i, rn4Var.i) || this.j != rn4Var.j) {
                        return false;
                    }
                } else if (i2 == 7 && (tL_exportedChatlistInvite = this.m) != (tL_exportedChatlistInvite2 = rn4Var.m)) {
                    if (!TextUtils.equals(tL_exportedChatlistInvite.url, tL_exportedChatlistInvite2.url)) {
                        return false;
                    }
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite3 = this.m;
                    boolean z = tL_exportedChatlistInvite3.revoked;
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite4 = rn4Var.m;
                    if (z != tL_exportedChatlistInvite4.revoked || !TextUtils.equals(tL_exportedChatlistInvite3.title, tL_exportedChatlistInvite4.title) || this.m.peers.size() != rn4Var.m.peers.size()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
