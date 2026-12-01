// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class bh4 extends ja {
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

    public static bh4 b(int i, String str, boolean z) {
        bh4 bh4Var = new bh4(4, false);
        bh4Var.k = i;
        bh4Var.d = str;
        bh4Var.l = z;
        return bh4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static bh4 c(int i, String str, String str2, boolean z) {
        bh4 bh4Var = new bh4(1, false);
        bh4Var.g = z;
        bh4Var.d = str;
        bh4Var.i = str2;
        bh4Var.j = i;
        return bh4Var;
    }

    public static bh4 d(String str) {
        bh4 bh4Var = new bh4(TextUtils.isEmpty(str) ? 3 : 6, false);
        bh4Var.d = str;
        return bh4Var;
    }

    public final boolean equals(Object obj) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2;
        if (this != obj) {
            if (obj == null || bh4.class != obj.getClass()) {
                return false;
            }
            bh4 bh4Var = (bh4) obj;
            int i = this.a;
            if (i != bh4Var.a) {
                return false;
            }
            if (i == 11) {
                if (!TextUtils.equals(this.d, bh4Var.d) || !TextUtils.equals(this.e, bh4Var.e)) {
                    return false;
                }
            } else {
                if ((i == 0 || i == 1 || i == 3 || i == 4) && !TextUtils.equals(this.d, bh4Var.d)) {
                    return false;
                }
                int i2 = this.a;
                if (i2 == 0) {
                    if (this.f != bh4Var.f) {
                        return false;
                    }
                } else if (i2 == 1) {
                    if (this.h != bh4Var.h || !TextUtils.equals(this.i, bh4Var.i) || this.j != bh4Var.j) {
                        return false;
                    }
                } else if (i2 == 7 && (tL_exportedChatlistInvite = this.m) != (tL_exportedChatlistInvite2 = bh4Var.m)) {
                    if (!TextUtils.equals(tL_exportedChatlistInvite.url, tL_exportedChatlistInvite2.url)) {
                        return false;
                    }
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite3 = this.m;
                    boolean z = tL_exportedChatlistInvite3.revoked;
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite4 = bh4Var.m;
                    if (z != tL_exportedChatlistInvite4.revoked || !TextUtils.equals(tL_exportedChatlistInvite3.title, tL_exportedChatlistInvite4.title) || this.m.peers.size() != bh4Var.m.peers.size()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
