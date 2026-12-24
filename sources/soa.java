// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_ephemeral_sendMessage;
import org.telegram.tlgen.TLMethod_messages_sendMultiMedia;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class soa implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eqa b;
    public final /* synthetic */ TLRPC.InputMedia c;
    public final /* synthetic */ qpa d;

    public /* synthetic */ soa(eqa eqaVar, TLRPC.InputMedia inputMedia, qpa qpaVar, byte b) {
        this.a = b;
        this.b = eqaVar;
        this.c = inputMedia;
        this.d = qpaVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 1;
                final eqa eqaVar = this.b;
                final TLRPC.InputMedia inputMedia = this.c;
                final qpa qpaVar = this.d;
                cn.g3(new Runnable() { // from class: fpa
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x009b  */
                    /* JADX WARN: Removed duplicated region for block: B:66:0x0145  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        TLRPC.PhotoSize photoSize;
                        fi7 fi7Var;
                        n0d n0dVar;
                        TLRPC.TL_inputMediaDocument tL_inputMediaDocument;
                        TLRPC.InputDocument inputDocument;
                        byte b2 = b;
                        TLRPC.InputMedia inputMedia2 = inputMedia;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                boolean z = tLObject2 instanceof TLRPC.TL_messageMediaPhoto;
                                qpa qpaVar2 = qpaVar;
                                if (!z) {
                                    qpaVar2.c();
                                    break;
                                } else {
                                    TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) tLObject2).photo;
                                    TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                    tL_inputPhoto.id = photo.id;
                                    tL_inputPhoto.access_hash = photo.access_hash;
                                    tL_inputPhoto.file_reference = photo.file_reference;
                                    if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                                        inputMedia2.flags |= 64;
                                        inputMedia2.video_cover = tL_inputPhoto;
                                    } else if (inputMedia2 instanceof TLRPC.TL_inputMediaDocument) {
                                        inputMedia2.flags |= 8;
                                        inputMedia2.video_cover = tL_inputPhoto;
                                    }
                                    TLRPC.InputMedia inputMedia3 = qpaVar2.t;
                                    if (inputMedia3 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                                        inputMedia3.flags |= 64;
                                        inputMedia3.video_cover = tL_inputPhoto;
                                    }
                                    boolean z2 = qpaVar2.p;
                                    eqa eqaVar2 = eqaVar;
                                    if (!z2 || inputMedia2.thumb != null || (photoSize = qpaVar2.g) == null || photoSize.location == null || ((fi7Var = qpaVar2.m) != null && (n0dVar = fi7Var.r0) != null && n0dVar.O)) {
                                        eqaVar2.M(qpaVar2.c, qpaVar2.m, qpaVar2.f, qpaVar2, qpaVar2.K, null, qpaVar2.H);
                                        break;
                                    } else {
                                        eqaVar2.L(qpaVar2, -1);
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
                                        TLRPC.TL_inputPhoto tL_inputPhoto2 = new TLRPC.TL_inputPhoto();
                                        tL_inputMediaPhoto.id = tL_inputPhoto2;
                                        TLRPC.Photo photo2 = messageMedia.photo;
                                        tL_inputPhoto2.id = photo2.id;
                                        tL_inputPhoto2.access_hash = photo2.access_hash;
                                        tL_inputPhoto2.file_reference = photo2.file_reference;
                                        tL_inputMediaPhoto.spoiler = inputMedia2.spoiler;
                                        if (tL_inputMediaUploadedPhoto.live_photo && (inputDocument = tL_inputMediaUploadedPhoto.video) != null) {
                                            tL_inputMediaPhoto.live_photo = true;
                                            tL_inputMediaPhoto.video = inputDocument;
                                        }
                                        boolean z3 = g41.a;
                                        tk4.b("set uploaded photo");
                                        tL_inputMediaDocument = tL_inputMediaPhoto;
                                    } else if ((inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) && (messageMedia instanceof TLRPC.TL_messageMediaDocument)) {
                                        TLRPC.TL_inputMediaDocument tL_inputMediaDocument2 = new TLRPC.TL_inputMediaDocument();
                                        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                                        tL_inputMediaDocument2.id = tL_inputDocument;
                                        TLRPC.Document document = messageMedia.document;
                                        tL_inputDocument.id = document.id;
                                        tL_inputDocument.access_hash = document.access_hash;
                                        tL_inputDocument.file_reference = document.file_reference;
                                        tL_inputMediaDocument2.spoiler = inputMedia2.spoiler;
                                        TLRPC.Photo photo3 = messageMedia.video_cover;
                                        if (photo3 != null) {
                                            TLRPC.TL_inputPhoto tL_inputPhoto3 = new TLRPC.TL_inputPhoto();
                                            tL_inputPhoto3.id = photo3.id;
                                            tL_inputPhoto3.access_hash = photo3.access_hash;
                                            tL_inputPhoto3.file_reference = photo3.file_reference;
                                            tL_inputMediaDocument2.flags |= 8;
                                            tL_inputMediaDocument2.video_cover = tL_inputPhoto3;
                                        }
                                        boolean z4 = g41.a;
                                        tk4.b("set uploaded document");
                                        tL_inputMediaDocument = tL_inputMediaDocument2;
                                    }
                                    qpa qpaVar3 = qpaVar;
                                    if (tL_inputMediaDocument != null) {
                                        qpaVar3.c();
                                        break;
                                    } else {
                                        int i = inputMedia2.ttl_seconds;
                                        if (i != 0) {
                                            tL_inputMediaDocument.ttl_seconds = i;
                                            tL_inputMediaDocument.flags |= 1;
                                        }
                                        TLMethod tLMethod = qpaVar3.c;
                                        if (tLMethod instanceof TLMethod_messages_sendMultiMedia) {
                                            TLMethod_messages_sendMultiMedia tLMethod_messages_sendMultiMedia = (TLMethod_messages_sendMultiMedia) tLMethod;
                                            int i2 = 0;
                                            while (true) {
                                                if (i2 < tLMethod_messages_sendMultiMedia.multi_media.size()) {
                                                    if (tLMethod_messages_sendMultiMedia.multi_media.get(i2).media == inputMedia2) {
                                                        tLMethod_messages_sendMultiMedia.multi_media.get(i2).media = tL_inputMediaDocument;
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
                                                    jy8.k(tL_inputMediaPoll, jy8.a(tL_inputMediaPoll, inputMedia2), tL_inputMediaDocument);
                                                }
                                            }
                                            if (tLMethod instanceof TLMethod_ephemeral_sendMessage) {
                                                TLRPC.InputMedia inputMedia5 = ((TLMethod_ephemeral_sendMessage) tLMethod).media;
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
                                                    jy8.k(tL_inputMediaPoll2, jy8.a(tL_inputMediaPoll2, inputMedia2), tL_inputMediaDocument);
                                                }
                                            }
                                        }
                                        eqaVar.s0(qpaVar3, false);
                                        break;
                                    }
                                }
                                tL_inputMediaDocument = null;
                                qpa qpaVar32 = qpaVar;
                                if (tL_inputMediaDocument != null) {
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 0;
                final eqa eqaVar2 = this.b;
                final TLRPC.InputMedia inputMedia2 = this.c;
                final qpa qpaVar2 = this.d;
                cn.g3(new Runnable() { // from class: fpa
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x009b  */
                    /* JADX WARN: Removed duplicated region for block: B:66:0x0145  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        TLRPC.PhotoSize photoSize;
                        fi7 fi7Var;
                        n0d n0dVar;
                        TLRPC.TL_inputMediaDocument tL_inputMediaDocument;
                        TLRPC.InputDocument inputDocument;
                        byte b22 = b2;
                        TLRPC.InputMedia inputMedia22 = inputMedia2;
                        TLObject tLObject2 = tLObject;
                        switch (b22) {
                            case 0:
                                boolean z = tLObject2 instanceof TLRPC.TL_messageMediaPhoto;
                                qpa qpaVar22 = qpaVar2;
                                if (!z) {
                                    qpaVar22.c();
                                    break;
                                } else {
                                    TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) tLObject2).photo;
                                    TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                    tL_inputPhoto.id = photo.id;
                                    tL_inputPhoto.access_hash = photo.access_hash;
                                    tL_inputPhoto.file_reference = photo.file_reference;
                                    if (inputMedia22 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                                        inputMedia22.flags |= 64;
                                        inputMedia22.video_cover = tL_inputPhoto;
                                    } else if (inputMedia22 instanceof TLRPC.TL_inputMediaDocument) {
                                        inputMedia22.flags |= 8;
                                        inputMedia22.video_cover = tL_inputPhoto;
                                    }
                                    TLRPC.InputMedia inputMedia3 = qpaVar22.t;
                                    if (inputMedia3 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                                        inputMedia3.flags |= 64;
                                        inputMedia3.video_cover = tL_inputPhoto;
                                    }
                                    boolean z2 = qpaVar22.p;
                                    eqa eqaVar22 = eqaVar2;
                                    if (!z2 || inputMedia22.thumb != null || (photoSize = qpaVar22.g) == null || photoSize.location == null || ((fi7Var = qpaVar22.m) != null && (n0dVar = fi7Var.r0) != null && n0dVar.O)) {
                                        eqaVar22.M(qpaVar22.c, qpaVar22.m, qpaVar22.f, qpaVar22, qpaVar22.K, null, qpaVar22.H);
                                        break;
                                    } else {
                                        eqaVar22.L(qpaVar22, -1);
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
                                        TLRPC.TL_inputPhoto tL_inputPhoto2 = new TLRPC.TL_inputPhoto();
                                        tL_inputMediaPhoto.id = tL_inputPhoto2;
                                        TLRPC.Photo photo2 = messageMedia.photo;
                                        tL_inputPhoto2.id = photo2.id;
                                        tL_inputPhoto2.access_hash = photo2.access_hash;
                                        tL_inputPhoto2.file_reference = photo2.file_reference;
                                        tL_inputMediaPhoto.spoiler = inputMedia22.spoiler;
                                        if (tL_inputMediaUploadedPhoto.live_photo && (inputDocument = tL_inputMediaUploadedPhoto.video) != null) {
                                            tL_inputMediaPhoto.live_photo = true;
                                            tL_inputMediaPhoto.video = inputDocument;
                                        }
                                        boolean z3 = g41.a;
                                        tk4.b("set uploaded photo");
                                        tL_inputMediaDocument = tL_inputMediaPhoto;
                                    } else if ((inputMedia22 instanceof TLRPC.TL_inputMediaUploadedDocument) && (messageMedia instanceof TLRPC.TL_messageMediaDocument)) {
                                        TLRPC.TL_inputMediaDocument tL_inputMediaDocument2 = new TLRPC.TL_inputMediaDocument();
                                        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                                        tL_inputMediaDocument2.id = tL_inputDocument;
                                        TLRPC.Document document = messageMedia.document;
                                        tL_inputDocument.id = document.id;
                                        tL_inputDocument.access_hash = document.access_hash;
                                        tL_inputDocument.file_reference = document.file_reference;
                                        tL_inputMediaDocument2.spoiler = inputMedia22.spoiler;
                                        TLRPC.Photo photo3 = messageMedia.video_cover;
                                        if (photo3 != null) {
                                            TLRPC.TL_inputPhoto tL_inputPhoto3 = new TLRPC.TL_inputPhoto();
                                            tL_inputPhoto3.id = photo3.id;
                                            tL_inputPhoto3.access_hash = photo3.access_hash;
                                            tL_inputPhoto3.file_reference = photo3.file_reference;
                                            tL_inputMediaDocument2.flags |= 8;
                                            tL_inputMediaDocument2.video_cover = tL_inputPhoto3;
                                        }
                                        boolean z4 = g41.a;
                                        tk4.b("set uploaded document");
                                        tL_inputMediaDocument = tL_inputMediaDocument2;
                                    }
                                    qpa qpaVar32 = qpaVar2;
                                    if (tL_inputMediaDocument != null) {
                                        qpaVar32.c();
                                        break;
                                    } else {
                                        int i = inputMedia22.ttl_seconds;
                                        if (i != 0) {
                                            tL_inputMediaDocument.ttl_seconds = i;
                                            tL_inputMediaDocument.flags |= 1;
                                        }
                                        TLMethod tLMethod = qpaVar32.c;
                                        if (tLMethod instanceof TLMethod_messages_sendMultiMedia) {
                                            TLMethod_messages_sendMultiMedia tLMethod_messages_sendMultiMedia = (TLMethod_messages_sendMultiMedia) tLMethod;
                                            int i2 = 0;
                                            while (true) {
                                                if (i2 < tLMethod_messages_sendMultiMedia.multi_media.size()) {
                                                    if (tLMethod_messages_sendMultiMedia.multi_media.get(i2).media == inputMedia22) {
                                                        tLMethod_messages_sendMultiMedia.multi_media.get(i2).media = tL_inputMediaDocument;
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
                                                    jy8.k(tL_inputMediaPoll, jy8.a(tL_inputMediaPoll, inputMedia22), tL_inputMediaDocument);
                                                }
                                            }
                                            if (tLMethod instanceof TLMethod_ephemeral_sendMessage) {
                                                TLRPC.InputMedia inputMedia5 = ((TLMethod_ephemeral_sendMessage) tLMethod).media;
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
                                                    jy8.k(tL_inputMediaPoll2, jy8.a(tL_inputMediaPoll2, inputMedia22), tL_inputMediaDocument);
                                                }
                                            }
                                        }
                                        eqaVar2.s0(qpaVar32, false);
                                        break;
                                    }
                                }
                                tL_inputMediaDocument = null;
                                qpa qpaVar322 = qpaVar2;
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
