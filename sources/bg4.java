// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bg4 extends ja {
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

    public static bg4 b(int i, String str, boolean z) {
        bg4 bg4Var = new bg4(4, false);
        bg4Var.k = i;
        bg4Var.d = str;
        bg4Var.l = z;
        return bg4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static bg4 c(int i, String str, String str2, boolean z) {
        bg4 bg4Var = new bg4(1, false);
        bg4Var.g = z;
        bg4Var.d = str;
        bg4Var.i = str2;
        bg4Var.j = i;
        return bg4Var;
    }

    public static bg4 d(String str) {
        bg4 bg4Var = new bg4(TextUtils.isEmpty(str) ? 3 : 6, false);
        bg4Var.d = str;
        return bg4Var;
    }

    public final boolean equals(Object obj) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2;
        if (this != obj) {
            if (obj == null || bg4.class != obj.getClass()) {
                return false;
            }
            bg4 bg4Var = (bg4) obj;
            int i = this.a;
            if (i != bg4Var.a) {
                return false;
            }
            if (i == 11) {
                if (!TextUtils.equals(this.d, bg4Var.d) || !TextUtils.equals(this.e, bg4Var.e)) {
                    return false;
                }
            } else {
                if ((i == 0 || i == 1 || i == 3 || i == 4) && !TextUtils.equals(this.d, bg4Var.d)) {
                    return false;
                }
                int i2 = this.a;
                if (i2 == 0) {
                    if (this.f != bg4Var.f) {
                        return false;
                    }
                } else if (i2 == 1) {
                    if (this.h != bg4Var.h || !TextUtils.equals(this.i, bg4Var.i) || this.j != bg4Var.j) {
                        return false;
                    }
                } else if (i2 == 7 && (tL_exportedChatlistInvite = this.m) != (tL_exportedChatlistInvite2 = bg4Var.m)) {
                    if (!TextUtils.equals(tL_exportedChatlistInvite.url, tL_exportedChatlistInvite2.url)) {
                        return false;
                    }
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite3 = this.m;
                    boolean z = tL_exportedChatlistInvite3.revoked;
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite4 = bg4Var.m;
                    if (z != tL_exportedChatlistInvite4.revoked || !TextUtils.equals(tL_exportedChatlistInvite3.title, tL_exportedChatlistInvite4.title) || this.m.peers.size() != bg4Var.m.peers.size()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
