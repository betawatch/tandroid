// default package

import j$.util.Objects;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hq3 extends na {
    public final TLRPC.Dialog c;
    public final TLRPC.RecentMeUrl d;
    public final TLRPC.TL_contact e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final nhc i;
    public final int j;
    public final int k;
    public final String l;
    public final TLRPC.Chat m;
    public final TLRPC.User n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hq3(jq3 jq3Var, int i, TLRPC.Dialog dialog) {
        super(i, true);
        LongSparseIntArray longSparseIntArray = jq3Var.b0;
        this.c = dialog;
        if (dialog != null) {
            int i2 = longSparseIntArray.get(dialog.id, -1);
            if (i2 >= 0) {
                this.k = i2;
            } else {
                int i3 = jq3Var.a0;
                jq3Var.a0 = i3 + 1;
                this.k = i3;
                longSparseIntArray.put(dialog.id, i3);
            }
        } else if (i == 19) {
            this.k = 5;
        } else {
            int i4 = jq3Var.a0;
            jq3Var.a0 = i4 + 1;
            this.k = i4;
        }
        if (dialog != null) {
            int i5 = jq3Var.h;
            int i6 = jq3Var.J;
            if (i5 == 7 || i5 == 8) {
                cp7 cp7Var = wp7.w1(i6).Q[jq3Var.h == 8 ? (char) 1 : (char) 0];
                this.g = cp7Var != null && cp7Var.j.indexOfKey(dialog.id) >= 0;
            } else {
                this.g = dialog.pinned;
            }
            this.h = dialog.isFolder;
            this.f = wp7.w1(i6).z2(dialog.id);
        }
    }

    public final int hashCode() {
        return Objects.hash(this.c, this.m, this.d, this.e, this.l);
    }

    public hq3(jq3 jq3Var, String str) {
        super(22, false);
        HashMap hashMap = jq3Var.c0;
        Integer num = (Integer) hashMap.get(str);
        if (num != null) {
            this.k = num.intValue();
        } else {
            int i = jq3Var.a0;
            jq3Var.a0 = i + 1;
            this.k = i;
            hashMap.put(str, Integer.valueOf(i));
        }
        this.l = str;
    }

    public hq3(jq3 jq3Var, TLRPC.User user) {
        super(23, false);
        this.n = user;
        long j = user.id;
        LongSparseIntArray longSparseIntArray = jq3Var.b0;
        int i = longSparseIntArray.get(j, -1);
        if (i >= 0) {
            this.k = i;
            return;
        }
        int i2 = jq3Var.a0;
        jq3Var.a0 = i2 + 1;
        this.k = i2;
        longSparseIntArray.put(user.id, i2);
    }

    public hq3(jq3 jq3Var, TLRPC.Chat chat) {
        super(23, false);
        this.m = chat;
        long j = chat.id;
        LongSparseIntArray longSparseIntArray = jq3Var.b0;
        int i = longSparseIntArray.get(-j, -1);
        if (i >= 0) {
            this.k = i;
            return;
        }
        int i2 = jq3Var.a0;
        jq3Var.a0 = i2 + 1;
        this.k = i2;
        longSparseIntArray.put(-chat.id, i2);
    }

    public hq3(jq3 jq3Var, nhc nhcVar) {
        super(17, true);
        this.i = nhcVar;
        int i = jq3Var.a0;
        jq3Var.a0 = i + 1;
        this.k = i;
    }

    public hq3(jq3 jq3Var, TLRPC.RecentMeUrl recentMeUrl) {
        super(4, true);
        this.d = recentMeUrl;
        int i = jq3Var.a0;
        jq3Var.a0 = i + 1;
        this.k = i;
    }

    public hq3(jq3 jq3Var, int i) {
        super(i, true);
        this.j = i;
        if (i == 10) {
            this.k = 1;
        } else {
            if (i == 19) {
                this.k = 5;
                return;
            }
            int i2 = jq3Var.a0;
            jq3Var.a0 = i2 + 1;
            this.k = i2;
        }
    }

    public hq3(jq3 jq3Var, int i, int i2) {
        super(5, true);
        this.j = i;
        int i3 = jq3Var.a0;
        jq3Var.a0 = i3 + 1;
        this.k = i3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hq3(jq3 jq3Var, TLRPC.TL_contact tL_contact) {
        super(6, true);
        LongSparseIntArray longSparseIntArray = jq3Var.b0;
        this.e = tL_contact;
        if (tL_contact != null) {
            int i = longSparseIntArray.get(tL_contact.user_id, -1);
            if (i > 0) {
                this.k = i;
                return;
            }
            int i2 = jq3Var.a0;
            jq3Var.a0 = i2 + 1;
            this.k = i2;
            longSparseIntArray.put(tL_contact.user_id, i2);
            return;
        }
        int i3 = jq3Var.a0;
        jq3Var.a0 = i3 + 1;
        this.k = i3;
    }
}
