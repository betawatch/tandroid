// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class hcd extends TLObject {
    public String address;
    public String domain;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
    
        if (android.text.TextUtils.equals(r7.address, r8.address) != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x009e, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
    
        if (android.text.TextUtils.equals(r7.address, r8.address) != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005b, code lost:
    
        if (android.text.TextUtils.equals(r7.address, r8.address) != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006e, code lost:
    
        if (((ncd) r7).own_profile == ((ncd) r8).own_profile) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0085, code lost:
    
        if (j$.util.Objects.equals(((kcd) r7).action, ((kcd) r8).action) != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009c, code lost:
    
        if (j$.util.Objects.equals(((mcd) r7).action, ((mcd) r8).action) != false) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean z;
        if (obj instanceof hcd) {
            hcd hcdVar = (hcd) obj;
            if (hcdVar instanceof pcd) {
                if (this instanceof pcd) {
                    if (((pcd) this).user_id == ((pcd) hcdVar).user_id) {
                    }
                }
                z = false;
            } else if (hcdVar instanceof jcd) {
                if (this instanceof jcd) {
                    if (((jcd) this).channel_id == ((jcd) hcdVar).channel_id) {
                    }
                }
                z = false;
            } else if (hcdVar instanceof icd) {
                if (this instanceof icd) {
                }
                z = false;
            } else if (hcdVar instanceof ncd) {
                if (this instanceof ncd) {
                }
                z = false;
            } else if (hcdVar instanceof kcd) {
                if (this instanceof kcd) {
                }
                z = false;
            } else {
                if (hcdVar instanceof mcd) {
                    if (this instanceof mcd) {
                    }
                } else if (hcdVar instanceof ocd) {
                    z = this instanceof ocd;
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
