// default package

import java.io.File;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class az {
    public static TLRPC.Document a(j6c j6cVar, long j) {
        if (j6cVar == null) {
            return null;
        }
        for (int i = 0; i < j6cVar.documents.size(); i++) {
            TLRPC.Document document = j6cVar.documents.get(i);
            if (document.id == j) {
                return document;
            }
        }
        return null;
    }

    public static TLRPC.Document b(TLRPC.WebPage webPage, long j) {
        if (webPage != null && webPage.cached_page != null) {
            TLRPC.Document document = webPage.document;
            if (document != null && document.id == j) {
                return document;
            }
            for (int i = 0; i < webPage.cached_page.documents.size(); i++) {
                TLRPC.Document document2 = webPage.cached_page.documents.get(i);
                if (document2.id == j) {
                    return document2;
                }
            }
        }
        return null;
    }

    public static File c(TLObject tLObject) {
        gk4.I(aee.w0);
        File M = gk4.M(tLObject, null, false, true);
        if (M != null && M.exists()) {
            return M;
        }
        File M2 = gk4.M(tLObject, null, true, true);
        return (M2 == null || !M2.exists()) ? M != null ? M : M2 : M2;
    }

    public static TLRPC.Photo d(long j, TLObject tLObject) {
        if (tLObject instanceof j6c) {
            return e((j6c) tLObject, j);
        }
        if (!(tLObject instanceof TL_iv.Page)) {
            if (tLObject instanceof TLRPC.WebPage) {
                return f((TLRPC.WebPage) tLObject, j);
            }
            return null;
        }
        TL_iv.Page page = (TL_iv.Page) tLObject;
        for (int i = 0; i < page.photos.size(); i++) {
            TLRPC.Photo photo = page.photos.get(i);
            if (photo.id == j) {
                return photo;
            }
        }
        return null;
    }

    public static TLRPC.Photo e(j6c j6cVar, long j) {
        if (j6cVar == null) {
            return null;
        }
        for (int i = 0; i < j6cVar.photos.size(); i++) {
            TLRPC.Photo photo = j6cVar.photos.get(i);
            if (photo.id == j) {
                return photo;
            }
        }
        return null;
    }

    public static TLRPC.Photo f(TLRPC.WebPage webPage, long j) {
        if (webPage != null && webPage.cached_page != null) {
            TLRPC.Photo photo = webPage.photo;
            if (photo != null && photo.id == j) {
                return photo;
            }
            for (int i = 0; i < webPage.cached_page.photos.size(); i++) {
                TLRPC.Photo photo2 = webPage.cached_page.photos.get(i);
                if (photo2.id == j) {
                    return photo2;
                }
            }
        }
        return null;
    }

    public static boolean g(TLRPC.WebPage webPage, TL_iv.PageBlock pageBlock) {
        TLRPC.Document b;
        if (!(pageBlock instanceof TL_iv.pageBlockVideo) || (b = b(webPage, ((TL_iv.pageBlockVideo) pageBlock).video_id)) == null) {
            return false;
        }
        return hh7.W4(b);
    }
}
