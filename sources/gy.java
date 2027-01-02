// default package

import java.io.File;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class gy {
    public static dsb a(prc prcVar, long j) {
        if (prcVar == null) {
            return null;
        }
        for (int i = 0; i < prcVar.documents.size(); i++) {
            dsb dsbVar = prcVar.documents.get(i);
            if (dsbVar.id == j) {
                return dsbVar;
            }
        }
        return null;
    }

    public static dsb b(xcd xcdVar, long j) {
        if (xcdVar != null && xcdVar.cached_page != null) {
            dsb dsbVar = xcdVar.document;
            if (dsbVar != null && dsbVar.id == j) {
                return dsbVar;
            }
            for (int i = 0; i < xcdVar.cached_page.documents.size(); i++) {
                dsb dsbVar2 = xcdVar.cached_page.documents.get(i);
                if (dsbVar2.id == j) {
                    return dsbVar2;
                }
            }
        }
        return null;
    }

    public static File c(TLObject tLObject) {
        sc4.I(yhf.w0);
        File M = sc4.M(tLObject, null, false, true);
        if (M != null && M.exists()) {
            return M;
        }
        File M2 = sc4.M(tLObject, null, true, true);
        return (M2 == null || !M2.exists()) ? M != null ? M : M2 : M2;
    }

    public static TLRPC.Photo d(long j, TLObject tLObject) {
        if (tLObject instanceof prc) {
            return e((prc) tLObject, j);
        }
        if (!(tLObject instanceof nic)) {
            if (tLObject instanceof xcd) {
                return f((xcd) tLObject, j);
            }
            return null;
        }
        nic nicVar = (nic) tLObject;
        for (int i = 0; i < nicVar.photos.size(); i++) {
            TLRPC.Photo photo = nicVar.photos.get(i);
            if (photo.id == j) {
                return photo;
            }
        }
        return null;
    }

    public static TLRPC.Photo e(prc prcVar, long j) {
        if (prcVar == null) {
            return null;
        }
        for (int i = 0; i < prcVar.photos.size(); i++) {
            TLRPC.Photo photo = prcVar.photos.get(i);
            if (photo.id == j) {
                return photo;
            }
        }
        return null;
    }

    public static TLRPC.Photo f(xcd xcdVar, long j) {
        if (xcdVar != null && xcdVar.cached_page != null) {
            TLRPC.Photo photo = xcdVar.photo;
            if (photo != null && photo.id == j) {
                return photo;
            }
            for (int i = 0; i < xcdVar.cached_page.photos.size(); i++) {
                TLRPC.Photo photo2 = xcdVar.cached_page.photos.get(i);
                if (photo2.id == j) {
                    return photo2;
                }
            }
        }
        return null;
    }

    public static boolean g(xcd xcdVar, oic oicVar) {
        dsb b;
        if (!(oicVar instanceof okc) || (b = b(xcdVar, ((okc) oicVar).video_id)) == null) {
            return false;
        }
        return n57.Y4(b);
    }
}
