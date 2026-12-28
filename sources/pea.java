// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class pea implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vfa b;
    public final /* synthetic */ TLRPC.InputMedia c;
    public final /* synthetic */ hfa d;

    public /* synthetic */ pea(vfa vfaVar, TLRPC.InputMedia inputMedia, hfa hfaVar, byte b) {
        this.a = b;
        this.b = vfaVar;
        this.c = inputMedia;
        this.d = hfaVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final vfa vfaVar = this.b;
                final TLRPC.InputMedia inputMedia = this.c;
                final hfa hfaVar = this.d;
                nm.h3(new Runnable() { // from class: vea
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x009c  */
                    /* JADX WARN: Removed duplicated region for block: B:66:0x0145  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        TLRPC.PhotoSize photoSize;
                        xa7 xa7Var;
                        daf dafVar;
                        TLRPC.TL_inputMediaDocument tL_inputMediaDocument;
                        h3c h3cVar;
                        byte b2 = b;
                        TLRPC.InputMedia inputMedia2 = inputMedia;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                boolean z = tLObject2 instanceof TLRPC.TL_messageMediaPhoto;
                                hfa hfaVar2 = hfaVar;
                                if (!z) {
                                    hfaVar2.c();
                                    break;
                                } else {
                                    TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) tLObject2).photo;
                                    f6c f6cVar = new f6c((byte) 0);
                                    f6cVar.id = photo.id;
                                    f6cVar.access_hash = photo.access_hash;
                                    f6cVar.file_reference = photo.file_reference;
                                    if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                                        inputMedia2.flags |= 64;
                                        inputMedia2.video_cover = f6cVar;
                                    } else if (inputMedia2 instanceof TLRPC.TL_inputMediaDocument) {
                                        inputMedia2.flags |= 8;
                                        inputMedia2.video_cover = f6cVar;
                                    }
                                    TLRPC.InputMedia inputMedia3 = hfaVar2.t;
                                    if (inputMedia3 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                                        inputMedia3.flags |= 64;
                                        inputMedia3.video_cover = f6cVar;
                                    }
                                    boolean z2 = hfaVar2.p;
                                    vfa vfaVar2 = vfaVar;
                                    if (!z2 || inputMedia2.thumb != null || (photoSize = hfaVar2.g) == null || photoSize.location == null || ((xa7Var = hfaVar2.m) != null && (dafVar = xa7Var.r0) != null && dafVar.O)) {
                                        vfaVar2.M(hfaVar2.c, hfaVar2.m, hfaVar2.f, hfaVar2, hfaVar2.K, null, hfaVar2.H);
                                        break;
                                    } else {
                                        vfaVar2.L(hfaVar2, -1);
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
                                        f6c f6cVar2 = new f6c((byte) 0);
                                        tL_inputMediaPhoto.id = f6cVar2;
                                        TLRPC.Photo photo2 = messageMedia.photo;
                                        f6cVar2.id = photo2.id;
                                        f6cVar2.access_hash = photo2.access_hash;
                                        f6cVar2.file_reference = photo2.file_reference;
                                        tL_inputMediaPhoto.spoiler = inputMedia2.spoiler;
                                        if (tL_inputMediaUploadedPhoto.live_photo && (h3cVar = tL_inputMediaUploadedPhoto.video) != null) {
                                            tL_inputMediaPhoto.live_photo = true;
                                            tL_inputMediaPhoto.video = h3cVar;
                                        }
                                        boolean z3 = y21.a;
                                        tg4.b("set uploaded photo");
                                        tL_inputMediaDocument = tL_inputMediaPhoto;
                                    } else if ((inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) && (messageMedia instanceof TLRPC.TL_messageMediaDocument)) {
                                        TLRPC.TL_inputMediaDocument tL_inputMediaDocument2 = new TLRPC.TL_inputMediaDocument();
                                        i3c i3cVar = new i3c((byte) 0);
                                        tL_inputMediaDocument2.id = i3cVar;
                                        TLRPC.Document document = messageMedia.document;
                                        i3cVar.id = document.id;
                                        i3cVar.access_hash = document.access_hash;
                                        i3cVar.file_reference = document.file_reference;
                                        tL_inputMediaDocument2.spoiler = inputMedia2.spoiler;
                                        TLRPC.Photo photo3 = messageMedia.video_cover;
                                        if (photo3 != null) {
                                            f6c f6cVar3 = new f6c((byte) 0);
                                            f6cVar3.id = photo3.id;
                                            f6cVar3.access_hash = photo3.access_hash;
                                            f6cVar3.file_reference = photo3.file_reference;
                                            tL_inputMediaDocument2.flags |= 8;
                                            tL_inputMediaDocument2.video_cover = f6cVar3;
                                        }
                                        boolean z4 = y21.a;
                                        tg4.b("set uploaded document");
                                        tL_inputMediaDocument = tL_inputMediaDocument2;
                                    }
                                    hfa hfaVar3 = hfaVar;
                                    if (tL_inputMediaDocument != null) {
                                        hfaVar3.c();
                                        break;
                                    } else {
                                        int i = inputMedia2.ttl_seconds;
                                        if (i != 0) {
                                            tL_inputMediaDocument.ttl_seconds = i;
                                            tL_inputMediaDocument.flags |= 1;
                                        }
                                        TLMethod tLMethod = hfaVar3.c;
                                        if (tLMethod instanceof y2e) {
                                            y2e y2eVar = (y2e) tLMethod;
                                            int i2 = 0;
                                            while (true) {
                                                if (i2 < y2eVar.multi_media.size()) {
                                                    if (y2eVar.multi_media.get(i2).media == inputMedia2) {
                                                        y2eVar.multi_media.get(i2).media = tL_inputMediaDocument;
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
                                                    up8.k(tL_inputMediaPoll, up8.a(tL_inputMediaPoll, inputMedia2), tL_inputMediaDocument);
                                                }
                                            }
                                            if (tLMethod instanceof bud) {
                                                TLRPC.InputMedia inputMedia5 = ((bud) tLMethod).media;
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
                                                    up8.k(tL_inputMediaPoll2, up8.a(tL_inputMediaPoll2, inputMedia2), tL_inputMediaDocument);
                                                }
                                            }
                                        }
                                        vfaVar.s0(hfaVar3, false);
                                        break;
                                    }
                                }
                                tL_inputMediaDocument = null;
                                hfa hfaVar32 = hfaVar;
                                if (tL_inputMediaDocument != null) {
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final vfa vfaVar2 = this.b;
                final TLRPC.InputMedia inputMedia2 = this.c;
                final hfa hfaVar2 = this.d;
                nm.h3(new Runnable() { // from class: vea
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x009c  */
                    /* JADX WARN: Removed duplicated region for block: B:66:0x0145  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        TLRPC.PhotoSize photoSize;
                        xa7 xa7Var;
                        daf dafVar;
                        TLRPC.TL_inputMediaDocument tL_inputMediaDocument;
                        h3c h3cVar;
                        byte b22 = b2;
                        TLRPC.InputMedia inputMedia22 = inputMedia2;
                        TLObject tLObject2 = tLObject;
                        switch (b22) {
                            case 0:
                                boolean z = tLObject2 instanceof TLRPC.TL_messageMediaPhoto;
                                hfa hfaVar22 = hfaVar2;
                                if (!z) {
                                    hfaVar22.c();
                                    break;
                                } else {
                                    TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) tLObject2).photo;
                                    f6c f6cVar = new f6c((byte) 0);
                                    f6cVar.id = photo.id;
                                    f6cVar.access_hash = photo.access_hash;
                                    f6cVar.file_reference = photo.file_reference;
                                    if (inputMedia22 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                                        inputMedia22.flags |= 64;
                                        inputMedia22.video_cover = f6cVar;
                                    } else if (inputMedia22 instanceof TLRPC.TL_inputMediaDocument) {
                                        inputMedia22.flags |= 8;
                                        inputMedia22.video_cover = f6cVar;
                                    }
                                    TLRPC.InputMedia inputMedia3 = hfaVar22.t;
                                    if (inputMedia3 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                                        inputMedia3.flags |= 64;
                                        inputMedia3.video_cover = f6cVar;
                                    }
                                    boolean z2 = hfaVar22.p;
                                    vfa vfaVar22 = vfaVar2;
                                    if (!z2 || inputMedia22.thumb != null || (photoSize = hfaVar22.g) == null || photoSize.location == null || ((xa7Var = hfaVar22.m) != null && (dafVar = xa7Var.r0) != null && dafVar.O)) {
                                        vfaVar22.M(hfaVar22.c, hfaVar22.m, hfaVar22.f, hfaVar22, hfaVar22.K, null, hfaVar22.H);
                                        break;
                                    } else {
                                        vfaVar22.L(hfaVar22, -1);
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
                                        f6c f6cVar2 = new f6c((byte) 0);
                                        tL_inputMediaPhoto.id = f6cVar2;
                                        TLRPC.Photo photo2 = messageMedia.photo;
                                        f6cVar2.id = photo2.id;
                                        f6cVar2.access_hash = photo2.access_hash;
                                        f6cVar2.file_reference = photo2.file_reference;
                                        tL_inputMediaPhoto.spoiler = inputMedia22.spoiler;
                                        if (tL_inputMediaUploadedPhoto.live_photo && (h3cVar = tL_inputMediaUploadedPhoto.video) != null) {
                                            tL_inputMediaPhoto.live_photo = true;
                                            tL_inputMediaPhoto.video = h3cVar;
                                        }
                                        boolean z3 = y21.a;
                                        tg4.b("set uploaded photo");
                                        tL_inputMediaDocument = tL_inputMediaPhoto;
                                    } else if ((inputMedia22 instanceof TLRPC.TL_inputMediaUploadedDocument) && (messageMedia instanceof TLRPC.TL_messageMediaDocument)) {
                                        TLRPC.TL_inputMediaDocument tL_inputMediaDocument2 = new TLRPC.TL_inputMediaDocument();
                                        i3c i3cVar = new i3c((byte) 0);
                                        tL_inputMediaDocument2.id = i3cVar;
                                        TLRPC.Document document = messageMedia.document;
                                        i3cVar.id = document.id;
                                        i3cVar.access_hash = document.access_hash;
                                        i3cVar.file_reference = document.file_reference;
                                        tL_inputMediaDocument2.spoiler = inputMedia22.spoiler;
                                        TLRPC.Photo photo3 = messageMedia.video_cover;
                                        if (photo3 != null) {
                                            f6c f6cVar3 = new f6c((byte) 0);
                                            f6cVar3.id = photo3.id;
                                            f6cVar3.access_hash = photo3.access_hash;
                                            f6cVar3.file_reference = photo3.file_reference;
                                            tL_inputMediaDocument2.flags |= 8;
                                            tL_inputMediaDocument2.video_cover = f6cVar3;
                                        }
                                        boolean z4 = y21.a;
                                        tg4.b("set uploaded document");
                                        tL_inputMediaDocument = tL_inputMediaDocument2;
                                    }
                                    hfa hfaVar32 = hfaVar2;
                                    if (tL_inputMediaDocument != null) {
                                        hfaVar32.c();
                                        break;
                                    } else {
                                        int i = inputMedia22.ttl_seconds;
                                        if (i != 0) {
                                            tL_inputMediaDocument.ttl_seconds = i;
                                            tL_inputMediaDocument.flags |= 1;
                                        }
                                        TLMethod tLMethod = hfaVar32.c;
                                        if (tLMethod instanceof y2e) {
                                            y2e y2eVar = (y2e) tLMethod;
                                            int i2 = 0;
                                            while (true) {
                                                if (i2 < y2eVar.multi_media.size()) {
                                                    if (y2eVar.multi_media.get(i2).media == inputMedia22) {
                                                        y2eVar.multi_media.get(i2).media = tL_inputMediaDocument;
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
                                                    up8.k(tL_inputMediaPoll, up8.a(tL_inputMediaPoll, inputMedia22), tL_inputMediaDocument);
                                                }
                                            }
                                            if (tLMethod instanceof bud) {
                                                TLRPC.InputMedia inputMedia5 = ((bud) tLMethod).media;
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
                                                    up8.k(tL_inputMediaPoll2, up8.a(tL_inputMediaPoll2, inputMedia22), tL_inputMediaDocument);
                                                }
                                            }
                                        }
                                        vfaVar2.s0(hfaVar32, false);
                                        break;
                                    }
                                }
                                tL_inputMediaDocument = null;
                                hfa hfaVar322 = hfaVar2;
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
