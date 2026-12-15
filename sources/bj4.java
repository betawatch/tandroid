// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bj4 extends na {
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

    public static bj4 b(int i, String str, boolean z) {
        bj4 bj4Var = new bj4(4, false);
        bj4Var.k = i;
        bj4Var.d = str;
        bj4Var.l = z;
        return bj4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static bj4 c(int i, String str, String str2, boolean z) {
        bj4 bj4Var = new bj4(1, false);
        bj4Var.g = z;
        bj4Var.d = str;
        bj4Var.i = str2;
        bj4Var.j = i;
        return bj4Var;
    }

    public static bj4 d(String str) {
        bj4 bj4Var = new bj4(TextUtils.isEmpty(str) ? 3 : 6, false);
        bj4Var.d = str;
        return bj4Var;
    }

    public final boolean equals(Object obj) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2;
        if (this != obj) {
            if (obj == null || bj4.class != obj.getClass()) {
                return false;
            }
            bj4 bj4Var = (bj4) obj;
            int i = this.a;
            if (i != bj4Var.a) {
                return false;
            }
            if (i == 11) {
                if (!TextUtils.equals(this.d, bj4Var.d) || !TextUtils.equals(this.e, bj4Var.e)) {
                    return false;
                }
            } else {
                if ((i == 0 || i == 1 || i == 3 || i == 4) && !TextUtils.equals(this.d, bj4Var.d)) {
                    return false;
                }
                int i2 = this.a;
                if (i2 == 0) {
                    if (this.f != bj4Var.f) {
                        return false;
                    }
                } else if (i2 == 1) {
                    if (this.h != bj4Var.h || !TextUtils.equals(this.i, bj4Var.i) || this.j != bj4Var.j) {
                        return false;
                    }
                } else if (i2 == 7 && (tL_exportedChatlistInvite = this.m) != (tL_exportedChatlistInvite2 = bj4Var.m)) {
                    if (!TextUtils.equals(tL_exportedChatlistInvite.url, tL_exportedChatlistInvite2.url)) {
                        return false;
                    }
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite3 = this.m;
                    boolean z = tL_exportedChatlistInvite3.revoked;
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite4 = bj4Var.m;
                    if (z != tL_exportedChatlistInvite4.revoked || !TextUtils.equals(tL_exportedChatlistInvite3.title, tL_exportedChatlistInvite4.title) || this.m.peers.size() != bj4Var.m.peers.size()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
