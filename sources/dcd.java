// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public abstract class dcd extends TLObject {
    public String address;
    public long channel_id;
    public String domain;
    public long user_id;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0020, code lost:
    
        if (android.text.TextUtils.equals(r7.address, r8.address) != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0092, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003c, code lost:
    
        if (android.text.TextUtils.equals(r7.address, r8.address) != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x004f, code lost:
    
        if (android.text.TextUtils.equals(r7.address, r8.address) != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0062, code lost:
    
        if (((jcd) r7).own_profile == ((jcd) r8).own_profile) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0079, code lost:
    
        if (j$.util.Objects.equals(((gcd) r7).action, ((gcd) r8).action) != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0090, code lost:
    
        if (j$.util.Objects.equals(((icd) r7).action, ((icd) r8).action) != false) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean z;
        if (obj instanceof dcd) {
            dcd dcdVar = (dcd) obj;
            if (dcdVar instanceof lcd) {
                if (this instanceof lcd) {
                    if (this.user_id == dcdVar.user_id) {
                    }
                }
                z = false;
            } else if (dcdVar instanceof fcd) {
                if (this instanceof fcd) {
                    if (this.channel_id == dcdVar.channel_id) {
                    }
                }
                z = false;
            } else if (dcdVar instanceof ecd) {
                if (this instanceof ecd) {
                }
                z = false;
            } else if (dcdVar instanceof jcd) {
                if (this instanceof jcd) {
                }
                z = false;
            } else if (dcdVar instanceof gcd) {
                if (this instanceof gcd) {
                }
                z = false;
            } else {
                if (dcdVar instanceof icd) {
                    if (this instanceof icd) {
                    }
                } else if (dcdVar instanceof kcd) {
                    z = this instanceof kcd;
                }
                z = false;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }
}
