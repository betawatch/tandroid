// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class kbi {
    public static boolean a(lzb lzbVar, lzb lzbVar2) {
        if (lzbVar == null) {
            if (lzbVar2 == null) {
                return true;
            }
        } else if (lzbVar2 != null) {
            if (lzbVar instanceof mzb) {
                return (lzbVar2 instanceof mzb) && TextUtils.equals(((mzb) lzbVar).tone, ((mzb) lzbVar2).tone);
            }
            if (!(lzbVar instanceof nzb)) {
                return lzbVar instanceof pzb ? (lzbVar2 instanceof pzb) && TextUtils.equals(((pzb) lzbVar).slug, ((pzb) lzbVar2).slug) : (lzbVar instanceof ozb) && (lzbVar2 instanceof ozb) && TextUtils.equals(((ozb) lzbVar).custom_prompt, ((ozb) lzbVar2).custom_prompt);
            }
            if (lzbVar2 instanceof nzb) {
                nzb nzbVar = (nzb) lzbVar;
                nzb nzbVar2 = (nzb) lzbVar2;
                if (nzbVar.id == nzbVar2.id && nzbVar.access_hash == nzbVar2.access_hash) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static lzb b(ikb ikbVar) {
        if (ikbVar instanceof kkb) {
            nzb nzbVar = new nzb();
            kkb kkbVar = (kkb) ikbVar;
            nzbVar.id = kkbVar.id;
            nzbVar.access_hash = kkbVar.access_hash;
            return nzbVar;
        }
        if (!(ikbVar instanceof lkb)) {
            return null;
        }
        mzb mzbVar = new mzb();
        mzbVar.tone = ((lkb) ikbVar).tone;
        return mzbVar;
    }
}
