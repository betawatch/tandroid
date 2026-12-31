// default package

import java.io.File;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class hy {
    public static TLRPC.Document a(trc trcVar, long j) {
        if (trcVar == null) {
            return null;
        }
        for (int i = 0; i < trcVar.documents.size(); i++) {
            TLRPC.Document document = trcVar.documents.get(i);
            if (document.id == j) {
                return document;
            }
        }
        return null;
    }

    public static TLRPC.Document b(tcd tcdVar, long j) {
        if (tcdVar != null && tcdVar.cached_page != null) {
            TLRPC.Document document = tcdVar.document;
            if (document != null && document.id == j) {
                return document;
            }
            for (int i = 0; i < tcdVar.cached_page.documents.size(); i++) {
                TLRPC.Document document2 = tcdVar.cached_page.documents.get(i);
                if (document2.id == j) {
                    return document2;
                }
            }
        }
        return null;
    }

    public static File c(TLObject tLObject) {
        le4.I(zhf.w0);
        File M = le4.M(tLObject, null, false, true);
        if (M != null && M.exists()) {
            return M;
        }
        File M2 = le4.M(tLObject, null, true, true);
        return (M2 == null || !M2.exists()) ? M != null ? M : M2 : M2;
    }

    public static TLRPC.Photo d(long j, TLObject tLObject) {
        if (tLObject instanceof trc) {
            return e((trc) tLObject, j);
        }
        if (!(tLObject instanceof vjc)) {
            if (tLObject instanceof tcd) {
                return f((tcd) tLObject, j);
            }
            return null;
        }
        vjc vjcVar = (vjc) tLObject;
        for (int i = 0; i < vjcVar.photos.size(); i++) {
            TLRPC.Photo photo = vjcVar.photos.get(i);
            if (photo.id == j) {
                return photo;
            }
        }
        return null;
    }

    public static TLRPC.Photo e(trc trcVar, long j) {
        if (trcVar == null) {
            return null;
        }
        for (int i = 0; i < trcVar.photos.size(); i++) {
            TLRPC.Photo photo = trcVar.photos.get(i);
            if (photo.id == j) {
                return photo;
            }
        }
        return null;
    }

    public static TLRPC.Photo f(tcd tcdVar, long j) {
        if (tcdVar != null && tcdVar.cached_page != null) {
            TLRPC.Photo photo = tcdVar.photo;
            if (photo != null && photo.id == j) {
                return photo;
            }
            for (int i = 0; i < tcdVar.cached_page.photos.size(); i++) {
                TLRPC.Photo photo2 = tcdVar.cached_page.photos.get(i);
                if (photo2.id == j) {
                    return photo2;
                }
            }
        }
        return null;
    }

    public static boolean g(tcd tcdVar, wjc wjcVar) {
        TLRPC.Document b;
        if (!(wjcVar instanceof wlc) || (b = b(tcdVar, ((wlc) wjcVar).video_id)) == null) {
            return false;
        }
        return z77.Y4(b);
    }
}
