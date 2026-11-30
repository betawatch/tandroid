// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class hg4 extends ka {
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

    public static hg4 b(int i, String str, boolean z) {
        hg4 hg4Var = new hg4(4, false);
        hg4Var.k = i;
        hg4Var.d = str;
        hg4Var.l = z;
        return hg4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static hg4 c(int i, String str, String str2, boolean z) {
        hg4 hg4Var = new hg4(1, false);
        hg4Var.g = z;
        hg4Var.d = str;
        hg4Var.i = str2;
        hg4Var.j = i;
        return hg4Var;
    }

    public static hg4 d(String str) {
        hg4 hg4Var = new hg4(TextUtils.isEmpty(str) ? 3 : 6, false);
        hg4Var.d = str;
        return hg4Var;
    }

    public final boolean equals(Object obj) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2;
        if (this != obj) {
            if (obj == null || hg4.class != obj.getClass()) {
                return false;
            }
            hg4 hg4Var = (hg4) obj;
            int i = this.a;
            if (i != hg4Var.a) {
                return false;
            }
            if (i == 11) {
                if (!TextUtils.equals(this.d, hg4Var.d) || !TextUtils.equals(this.e, hg4Var.e)) {
                    return false;
                }
            } else {
                if ((i == 0 || i == 1 || i == 3 || i == 4) && !TextUtils.equals(this.d, hg4Var.d)) {
                    return false;
                }
                int i2 = this.a;
                if (i2 == 0) {
                    if (this.f != hg4Var.f) {
                        return false;
                    }
                } else if (i2 == 1) {
                    if (this.h != hg4Var.h || !TextUtils.equals(this.i, hg4Var.i) || this.j != hg4Var.j) {
                        return false;
                    }
                } else if (i2 == 7 && (tL_exportedChatlistInvite = this.m) != (tL_exportedChatlistInvite2 = hg4Var.m)) {
                    if (!TextUtils.equals(tL_exportedChatlistInvite.url, tL_exportedChatlistInvite2.url)) {
                        return false;
                    }
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite3 = this.m;
                    boolean z = tL_exportedChatlistInvite3.revoked;
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite4 = hg4Var.m;
                    if (z != tL_exportedChatlistInvite4.revoked || !TextUtils.equals(tL_exportedChatlistInvite3.title, tL_exportedChatlistInvite4.title) || this.m.peers.size() != hg4Var.m.peers.size()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
