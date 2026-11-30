// default package

import java.io.File;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class cx {
    public static TLRPC.Document a(TLRPC.WebPage webPage, long j) {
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

    public static TLRPC.Document b(TL_iv.RichMessage richMessage, long j) {
        if (richMessage == null) {
            return null;
        }
        for (int i = 0; i < richMessage.documents.size(); i++) {
            TLRPC.Document document = richMessage.documents.get(i);
            if (document.id == j) {
                return document;
            }
        }
        return null;
    }

    public static File c(TLObject tLObject) {
        tc4.H(pdc.t0);
        File K = tc4.K(tLObject, null, false, true);
        if (K != null && K.exists()) {
            return K;
        }
        File K2 = tc4.K(tLObject, null, true, true);
        return (K2 == null || !K2.exists()) ? K != null ? K : K2 : K2;
    }

    public static TLRPC.Photo d(long j, TLObject tLObject) {
        if (tLObject instanceof TL_iv.RichMessage) {
            return f((TL_iv.RichMessage) tLObject, j);
        }
        if (!(tLObject instanceof TL_iv.Page)) {
            if (tLObject instanceof TLRPC.WebPage) {
                return e((TLRPC.WebPage) tLObject, j);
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

    public static TLRPC.Photo e(TLRPC.WebPage webPage, long j) {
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

    public static TLRPC.Photo f(TL_iv.RichMessage richMessage, long j) {
        if (richMessage == null) {
            return null;
        }
        for (int i = 0; i < richMessage.photos.size(); i++) {
            TLRPC.Photo photo = richMessage.photos.get(i);
            if (photo.id == j) {
                return photo;
            }
        }
        return null;
    }

    public static boolean g(TLRPC.WebPage webPage, TL_iv.PageBlock pageBlock) {
        TLRPC.Document a;
        if (!(pageBlock instanceof TL_iv.pageBlockVideo) || (a = a(webPage, ((TL_iv.pageBlockVideo) pageBlock).video_id)) == null) {
            return false;
        }
        return y57.J4(a);
    }
}
