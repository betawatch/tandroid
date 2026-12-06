// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mi4 extends ma {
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

    public static mi4 b(int i, String str, boolean z) {
        mi4 mi4Var = new mi4(4, false);
        mi4Var.k = i;
        mi4Var.d = str;
        mi4Var.l = z;
        return mi4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static mi4 c(int i, String str, String str2, boolean z) {
        mi4 mi4Var = new mi4(1, false);
        mi4Var.g = z;
        mi4Var.d = str;
        mi4Var.i = str2;
        mi4Var.j = i;
        return mi4Var;
    }

    public static mi4 d(String str) {
        mi4 mi4Var = new mi4(TextUtils.isEmpty(str) ? 3 : 6, false);
        mi4Var.d = str;
        return mi4Var;
    }

    public final boolean equals(Object obj) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2;
        if (this != obj) {
            if (obj == null || mi4.class != obj.getClass()) {
                return false;
            }
            mi4 mi4Var = (mi4) obj;
            int i = this.a;
            if (i != mi4Var.a) {
                return false;
            }
            if (i == 11) {
                if (!TextUtils.equals(this.d, mi4Var.d) || !TextUtils.equals(this.e, mi4Var.e)) {
                    return false;
                }
            } else {
                if ((i == 0 || i == 1 || i == 3 || i == 4) && !TextUtils.equals(this.d, mi4Var.d)) {
                    return false;
                }
                int i2 = this.a;
                if (i2 == 0) {
                    if (this.f != mi4Var.f) {
                        return false;
                    }
                } else if (i2 == 1) {
                    if (this.h != mi4Var.h || !TextUtils.equals(this.i, mi4Var.i) || this.j != mi4Var.j) {
                        return false;
                    }
                } else if (i2 == 7 && (tL_exportedChatlistInvite = this.m) != (tL_exportedChatlistInvite2 = mi4Var.m)) {
                    if (!TextUtils.equals(tL_exportedChatlistInvite.url, tL_exportedChatlistInvite2.url)) {
                        return false;
                    }
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite3 = this.m;
                    boolean z = tL_exportedChatlistInvite3.revoked;
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite4 = mi4Var.m;
                    if (z != tL_exportedChatlistInvite4.revoked || !TextUtils.equals(tL_exportedChatlistInvite3.title, tL_exportedChatlistInvite4.title) || this.m.peers.size() != mi4Var.m.peers.size()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
