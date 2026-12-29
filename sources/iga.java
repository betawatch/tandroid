// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class iga implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oha b;
    public final /* synthetic */ TLRPC.InputMedia c;
    public final /* synthetic */ aha d;

    public /* synthetic */ iga(oha ohaVar, TLRPC.InputMedia inputMedia, aha ahaVar, byte b) {
        this.a = b;
        this.b = ohaVar;
        this.c = inputMedia;
        this.d = ahaVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final oha ohaVar = this.b;
                final TLRPC.InputMedia inputMedia = this.c;
                final aha ahaVar = this.d;
                nm.h3(new Runnable() { // from class: oga
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x009c  */
                    /* JADX WARN: Removed duplicated region for block: B:66:0x0145  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        TLRPC.PhotoSize photoSize;
                        dc7 dc7Var;
                        ydf ydfVar;
                        TLRPC.TL_inputMediaDocument tL_inputMediaDocument;
                        y5c y5cVar;
                        byte b2 = b;
                        TLRPC.InputMedia inputMedia2 = inputMedia;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                boolean z = tLObject2 instanceof TLRPC.TL_messageMediaPhoto;
                                aha ahaVar2 = ahaVar;
                                if (!z) {
                                    ahaVar2.c();
                                    break;
                                } else {
                                    TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) tLObject2).photo;
                                    w8c w8cVar = new w8c((byte) 0);
                                    w8cVar.id = photo.id;
                                    w8cVar.access_hash = photo.access_hash;
                                    w8cVar.file_reference = photo.file_reference;
                                    if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                                        inputMedia2.flags |= 64;
                                        inputMedia2.video_cover = w8cVar;
                                    } else if (inputMedia2 instanceof TLRPC.TL_inputMediaDocument) {
                                        inputMedia2.flags |= 8;
                                        inputMedia2.video_cover = w8cVar;
                                    }
                                    TLRPC.InputMedia inputMedia3 = ahaVar2.t;
                                    if (inputMedia3 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                                        inputMedia3.flags |= 64;
                                        inputMedia3.video_cover = w8cVar;
                                    }
                                    boolean z2 = ahaVar2.p;
                                    oha ohaVar2 = ohaVar;
                                    if (!z2 || inputMedia2.thumb != null || (photoSize = ahaVar2.g) == null || photoSize.location == null || ((dc7Var = ahaVar2.m) != null && (ydfVar = dc7Var.r0) != null && ydfVar.O)) {
                                        ohaVar2.M(ahaVar2.c, ahaVar2.m, ahaVar2.f, ahaVar2, ahaVar2.K, null, ahaVar2.H);
                                        break;
                                    } else {
                                        ohaVar2.L(ahaVar2, -1);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (tLObject2 != null) {
                                    TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) tLObject2;
                                    if ((inputMedia2 instanceof TLRPC.TL_inputMediaUploadedPhoto) && (messageMedia instanceof TLRPC.TL_messageMediaPhoto)) {
                                        TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = (TLRPC.TL_inputMediaUploadedPhoto) inputMedia2;
                                        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
                                        w8c w8cVar2 = new w8c((byte) 0);
                                        tL_inputMediaPhoto.id = w8cVar2;
                                        TLRPC.Photo photo2 = messageMedia.photo;
                                        w8cVar2.id = photo2.id;
                                        w8cVar2.access_hash = photo2.access_hash;
                                        w8cVar2.file_reference = photo2.file_reference;
                                        tL_inputMediaPhoto.spoiler = inputMedia2.spoiler;
                                        if (tL_inputMediaUploadedPhoto.live_photo && (y5cVar = tL_inputMediaUploadedPhoto.video) != null) {
                                            tL_inputMediaPhoto.live_photo = true;
                                            tL_inputMediaPhoto.video = y5cVar;
                                        }
                                        boolean z3 = z21.a;
                                        ug4.b("set uploaded photo");
                                        tL_inputMediaDocument = tL_inputMediaPhoto;
                                    } else if ((inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) && (messageMedia instanceof TLRPC.TL_messageMediaDocument)) {
                                        TLRPC.TL_inputMediaDocument tL_inputMediaDocument2 = new TLRPC.TL_inputMediaDocument();
                                        z5c z5cVar = new z5c((byte) 0);
                                        tL_inputMediaDocument2.id = z5cVar;
                                        TLRPC.Document document = messageMedia.document;
                                        z5cVar.id = document.id;
                                        z5cVar.access_hash = document.access_hash;
                                        z5cVar.file_reference = document.file_reference;
                                        tL_inputMediaDocument2.spoiler = inputMedia2.spoiler;
                                        TLRPC.Photo photo3 = messageMedia.video_cover;
                                        if (photo3 != null) {
                                            w8c w8cVar3 = new w8c((byte) 0);
                                            w8cVar3.id = photo3.id;
                                            w8cVar3.access_hash = photo3.access_hash;
                                            w8cVar3.file_reference = photo3.file_reference;
                                            tL_inputMediaDocument2.flags |= 8;
                                            tL_inputMediaDocument2.video_cover = w8cVar3;
                                        }
                                        boolean z4 = z21.a;
                                        ug4.b("set uploaded document");
                                        tL_inputMediaDocument = tL_inputMediaDocument2;
                                    }
                                    aha ahaVar3 = ahaVar;
                                    if (tL_inputMediaDocument != null) {
                                        ahaVar3.c();
                                        break;
                                    } else {
                                        int i = inputMedia2.ttl_seconds;
                                        if (i != 0) {
                                            tL_inputMediaDocument.ttl_seconds = i;
                                            tL_inputMediaDocument.flags |= 1;
                                        }
                                        TLMethod tLMethod = ahaVar3.c;
                                        if (tLMethod instanceof v5e) {
                                            v5e v5eVar = (v5e) tLMethod;
                                            int i2 = 0;
                                            while (true) {
                                                if (i2 < v5eVar.multi_media.size()) {
                                                    if (v5eVar.multi_media.get(i2).media == inputMedia2) {
                                                        v5eVar.multi_media.get(i2).media = tL_inputMediaDocument;
                                                    } else {
                                                        i2++;
                                                    }
                                                }
                                            }
                                        } else {
                                            if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                                                TLRPC.InputMedia inputMedia4 = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                                                if (inputMedia4 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) inputMedia4;
                                                    int i3 = 0;
                                                    while (true) {
                                                        if (i3 < tL_inputMediaPaidMedia.extended_media.size()) {
                                                            if (tL_inputMediaPaidMedia.extended_media.get(i3) == inputMedia2) {
                                                                tL_inputMediaPaidMedia.extended_media.set(i3, tL_inputMediaDocument);
                                                            } else {
                                                                i3++;
                                                            }
                                                        }
                                                    }
                                                } else if (inputMedia4 instanceof TLRPC.TL_inputMediaPoll) {
                                                    TLRPC.TL_inputMediaPoll tL_inputMediaPoll = (TLRPC.TL_inputMediaPoll) inputMedia4;
                                                    mr8.k(tL_inputMediaPoll, mr8.a(tL_inputMediaPoll, inputMedia2), tL_inputMediaDocument);
                                                }
                                            }
                                            if (tLMethod instanceof wwd) {
                                                TLRPC.InputMedia inputMedia5 = ((wwd) tLMethod).media;
                                                if (inputMedia5 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia2 = (TLRPC.TL_inputMediaPaidMedia) inputMedia5;
                                                    int i4 = 0;
                                                    while (true) {
                                                        if (i4 < tL_inputMediaPaidMedia2.extended_media.size()) {
                                                            if (tL_inputMediaPaidMedia2.extended_media.get(i4) == inputMedia2) {
                                                                tL_inputMediaPaidMedia2.extended_media.set(i4, tL_inputMediaDocument);
                                                            } else {
                                                                i4++;
                                                            }
                                                        }
                                                    }
                                                } else if (inputMedia5 instanceof TLRPC.TL_inputMediaPoll) {
                                                    TLRPC.TL_inputMediaPoll tL_inputMediaPoll2 = (TLRPC.TL_inputMediaPoll) inputMedia5;
                                                    mr8.k(tL_inputMediaPoll2, mr8.a(tL_inputMediaPoll2, inputMedia2), tL_inputMediaDocument);
                                                }
                                            }
                                        }
                                        ohaVar.s0(ahaVar3, false);
                                        break;
                                    }
                                }
                                tL_inputMediaDocument = null;
                                aha ahaVar32 = ahaVar;
                                if (tL_inputMediaDocument != null) {
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final oha ohaVar2 = this.b;
                final TLRPC.InputMedia inputMedia2 = this.c;
                final aha ahaVar2 = this.d;
                nm.h3(new Runnable() { // from class: oga
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x009c  */
                    /* JADX WARN: Removed duplicated region for block: B:66:0x0145  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        TLRPC.PhotoSize photoSize;
                        dc7 dc7Var;
                        ydf ydfVar;
                        TLRPC.TL_inputMediaDocument tL_inputMediaDocument;
                        y5c y5cVar;
                        byte b22 = b2;
                        TLRPC.InputMedia inputMedia22 = inputMedia2;
                        TLObject tLObject2 = tLObject;
                        switch (b22) {
                            case 0:
                                boolean z = tLObject2 instanceof TLRPC.TL_messageMediaPhoto;
                                aha ahaVar22 = ahaVar2;
                                if (!z) {
                                    ahaVar22.c();
                                    break;
                                } else {
                                    TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) tLObject2).photo;
                                    w8c w8cVar = new w8c((byte) 0);
                                    w8cVar.id = photo.id;
                                    w8cVar.access_hash = photo.access_hash;
                                    w8cVar.file_reference = photo.file_reference;
                                    if (inputMedia22 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                                        inputMedia22.flags |= 64;
                                        inputMedia22.video_cover = w8cVar;
                                    } else if (inputMedia22 instanceof TLRPC.TL_inputMediaDocument) {
                                        inputMedia22.flags |= 8;
                                        inputMedia22.video_cover = w8cVar;
                                    }
                                    TLRPC.InputMedia inputMedia3 = ahaVar22.t;
                                    if (inputMedia3 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                                        inputMedia3.flags |= 64;
                                        inputMedia3.video_cover = w8cVar;
                                    }
                                    boolean z2 = ahaVar22.p;
                                    oha ohaVar22 = ohaVar2;
                                    if (!z2 || inputMedia22.thumb != null || (photoSize = ahaVar22.g) == null || photoSize.location == null || ((dc7Var = ahaVar22.m) != null && (ydfVar = dc7Var.r0) != null && ydfVar.O)) {
                                        ohaVar22.M(ahaVar22.c, ahaVar22.m, ahaVar22.f, ahaVar22, ahaVar22.K, null, ahaVar22.H);
                                        break;
                                    } else {
                                        ohaVar22.L(ahaVar22, -1);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (tLObject2 != null) {
                                    TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) tLObject2;
                                    if ((inputMedia22 instanceof TLRPC.TL_inputMediaUploadedPhoto) && (messageMedia instanceof TLRPC.TL_messageMediaPhoto)) {
                                        TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = (TLRPC.TL_inputMediaUploadedPhoto) inputMedia22;
                                        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
                                        w8c w8cVar2 = new w8c((byte) 0);
                                        tL_inputMediaPhoto.id = w8cVar2;
                                        TLRPC.Photo photo2 = messageMedia.photo;
                                        w8cVar2.id = photo2.id;
                                        w8cVar2.access_hash = photo2.access_hash;
                                        w8cVar2.file_reference = photo2.file_reference;
                                        tL_inputMediaPhoto.spoiler = inputMedia22.spoiler;
                                        if (tL_inputMediaUploadedPhoto.live_photo && (y5cVar = tL_inputMediaUploadedPhoto.video) != null) {
                                            tL_inputMediaPhoto.live_photo = true;
                                            tL_inputMediaPhoto.video = y5cVar;
                                        }
                                        boolean z3 = z21.a;
                                        ug4.b("set uploaded photo");
                                        tL_inputMediaDocument = tL_inputMediaPhoto;
                                    } else if ((inputMedia22 instanceof TLRPC.TL_inputMediaUploadedDocument) && (messageMedia instanceof TLRPC.TL_messageMediaDocument)) {
                                        TLRPC.TL_inputMediaDocument tL_inputMediaDocument2 = new TLRPC.TL_inputMediaDocument();
                                        z5c z5cVar = new z5c((byte) 0);
                                        tL_inputMediaDocument2.id = z5cVar;
                                        TLRPC.Document document = messageMedia.document;
                                        z5cVar.id = document.id;
                                        z5cVar.access_hash = document.access_hash;
                                        z5cVar.file_reference = document.file_reference;
                                        tL_inputMediaDocument2.spoiler = inputMedia22.spoiler;
                                        TLRPC.Photo photo3 = messageMedia.video_cover;
                                        if (photo3 != null) {
                                            w8c w8cVar3 = new w8c((byte) 0);
                                            w8cVar3.id = photo3.id;
                                            w8cVar3.access_hash = photo3.access_hash;
                                            w8cVar3.file_reference = photo3.file_reference;
                                            tL_inputMediaDocument2.flags |= 8;
                                            tL_inputMediaDocument2.video_cover = w8cVar3;
                                        }
                                        boolean z4 = z21.a;
                                        ug4.b("set uploaded document");
                                        tL_inputMediaDocument = tL_inputMediaDocument2;
                                    }
                                    aha ahaVar32 = ahaVar2;
                                    if (tL_inputMediaDocument != null) {
                                        ahaVar32.c();
                                        break;
                                    } else {
                                        int i = inputMedia22.ttl_seconds;
                                        if (i != 0) {
                                            tL_inputMediaDocument.ttl_seconds = i;
                                            tL_inputMediaDocument.flags |= 1;
                                        }
                                        TLMethod tLMethod = ahaVar32.c;
                                        if (tLMethod instanceof v5e) {
                                            v5e v5eVar = (v5e) tLMethod;
                                            int i2 = 0;
                                            while (true) {
                                                if (i2 < v5eVar.multi_media.size()) {
                                                    if (v5eVar.multi_media.get(i2).media == inputMedia22) {
                                                        v5eVar.multi_media.get(i2).media = tL_inputMediaDocument;
                                                    } else {
                                                        i2++;
                                                    }
                                                }
                                            }
                                        } else {
                                            if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                                                TLRPC.InputMedia inputMedia4 = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                                                if (inputMedia4 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) inputMedia4;
                                                    int i3 = 0;
                                                    while (true) {
                                                        if (i3 < tL_inputMediaPaidMedia.extended_media.size()) {
                                                            if (tL_inputMediaPaidMedia.extended_media.get(i3) == inputMedia22) {
                                                                tL_inputMediaPaidMedia.extended_media.set(i3, tL_inputMediaDocument);
                                                            } else {
                                                                i3++;
                                                            }
                                                        }
                                                    }
                                                } else if (inputMedia4 instanceof TLRPC.TL_inputMediaPoll) {
                                                    TLRPC.TL_inputMediaPoll tL_inputMediaPoll = (TLRPC.TL_inputMediaPoll) inputMedia4;
                                                    mr8.k(tL_inputMediaPoll, mr8.a(tL_inputMediaPoll, inputMedia22), tL_inputMediaDocument);
                                                }
                                            }
                                            if (tLMethod instanceof wwd) {
                                                TLRPC.InputMedia inputMedia5 = ((wwd) tLMethod).media;
                                                if (inputMedia5 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia2 = (TLRPC.TL_inputMediaPaidMedia) inputMedia5;
                                                    int i4 = 0;
                                                    while (true) {
                                                        if (i4 < tL_inputMediaPaidMedia2.extended_media.size()) {
                                                            if (tL_inputMediaPaidMedia2.extended_media.get(i4) == inputMedia22) {
                                                                tL_inputMediaPaidMedia2.extended_media.set(i4, tL_inputMediaDocument);
                                                            } else {
                                                                i4++;
                                                            }
                                                        }
                                                    }
                                                } else if (inputMedia5 instanceof TLRPC.TL_inputMediaPoll) {
                                                    TLRPC.TL_inputMediaPoll tL_inputMediaPoll2 = (TLRPC.TL_inputMediaPoll) inputMedia5;
                                                    mr8.k(tL_inputMediaPoll2, mr8.a(tL_inputMediaPoll2, inputMedia22), tL_inputMediaDocument);
                                                }
                                            }
                                        }
                                        ohaVar2.s0(ahaVar32, false);
                                        break;
                                    }
                                }
                                tL_inputMediaDocument = null;
                                aha ahaVar322 = ahaVar2;
                                if (tL_inputMediaDocument != null) {
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
